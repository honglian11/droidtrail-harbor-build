/*
 * Copyright (C) 2015-present, Ant Financial Services Group
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * 	http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.droidtrail.classic.util;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;

import com.alibaba.fastjson.JSON;
import com.droidtrail.classic.activity.CaseEditActivity;
import com.droidtrail.classic.bean.CaseStepHolder;
import com.droidtrail.classic.common.application.LauncherApplication;
import com.droidtrail.classic.shared.io.OperationStepProcessor;
import com.droidtrail.classic.shared.io.bean.GeneralOperationLogBean;
import com.droidtrail.classic.shared.io.bean.RecordCaseInfo;
import com.droidtrail.classic.shared.io.util.OperationStepUtil;
import com.droidtrail.classic.shared.node.tree.export.bean.OperationStep;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by qiaoruikai on 2019-08-06 15:31.
 */
public class CaseAppendOperationProcessor implements OperationStepProcessor {
    private RecordCaseInfo originCase;
    private List<OperationStep> recordSteps;
    private List<OperationStep> subSteps;
    private int insertPosition = -1;

    public CaseAppendOperationProcessor(@NonNull RecordCaseInfo originCase) {
        this.originCase = originCase;

        // 加载步骤信息
        GeneralOperationLogBean operationLogBean = JSON.parseObject(originCase.getOperationLog(), GeneralOperationLogBean.class);
        OperationStepUtil.afterLoad(operationLogBean);
        if (operationLogBean != null) {
            recordSteps = operationLogBean.getSteps();
        }
        if (recordSteps == null) {
            recordSteps = new ArrayList<>();
        }
        subSteps = new ArrayList<>();
    }

    public void setInsertPosition(int position) {
        this.insertPosition = position;
    }

    @Override
    public void onStartRecord(RecordCaseInfo recordCaseInfo) {

    }

    @Override
    public boolean onStopRecord(final Context context) {
        GeneralOperationLogBean operationLogBean = new GeneralOperationLogBean();
        // 设置额外录制位置
        if (insertPosition > -1) {
            recordSteps.addAll(insertPosition, subSteps);
        } else {
            recordSteps.addAll(subSteps);
        }
        operationLogBean.setSteps(recordSteps);

        originCase.setOperationLog(JSON.toJSONString(operationLogBean));

        final int id = CaseStepHolder.storeCase(originCase);
        LauncherApplication.getInstance().runOnUiThread(new Runnable() {
            @Override
            public void run() {
                Intent intent = new Intent(context, CaseEditActivity.class);
                intent.putExtra(CaseEditActivity.RECORD_CASE_EXTRA, id);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                context.startActivity(intent);
            }
        });
        return true;
    }

    @Override
    public void onOperationStep(int operationIdx, OperationStep step) {
        subSteps.add(step);
    }
}
