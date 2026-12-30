# Add project specific ProGuard rules here.
# You can control the set of applied configuration files using the
# proguardFiles setting in build.gradle.
#
# For more details, see
#   http://developer.android.com/guide/developing/tools/proguard.html

# If your project uses WebView with JS, uncomment the following
# and specify the fully qualified class name to the JavaScript interface
# class:
#-keepclassmembers class fqcn.of.javascript.interface.for.webview {
#   public *;
#}

# Uncomment this to preserve the line number information for
# debugging stack traces.
#-keepattributes SourceFile,LineNumberTable

# If you keep the line number information, uncomment this to
# hide the original source file name.
#-renamesourcefileattribute SourceFile

-keep class com.droidtrail.classic.common.utils.ClassUtil$PatchVersionInfo { *; }
-keep class com.droidtrail.classic.common.utils.patch.PatchDescription {*;}

-keep class com.droidtrail.classic.common.utils.DeviceInfoUtil {*;}
-keep class com.droidtrail.classic.common.utils.Callback {*;}
-keep class com.droidtrail.classic.common.utils.LogUtil {*;}
# injector
-keepclassmembers class ** {
@com.droidtrail.classic.common.injector.param.Subscriber <methods>;
}
-keepclassmembers class ** {
@com.droidtrail.classic.common.injector.provider.Provider <methods>;
}
# ActionProvider
-keep @com.droidtrail.classic.common.annotation.Enable class *

# SchemeResolver
-keep interface com.droidtrail.classic.common.scheme.SchemeActionResolver { *; }
-keep @com.droidtrail.classic.common.scheme.SchemeResolver class * implements com.droidtrail.classic.common.scheme.SchemeActionResolver { *; }

-keep class com.droidtrail.classic.common.bean.** {*;}

-keep interface com.droidtrail.classic.common.tools.AbstCmdLine {*;}

-keep class com.droidtrail.classic.common.utils.patch.PatchContext {*;}

# Glide
-keep class com.droidtrail.classic.common.utils.Glide* { *; }

-keep public class * implements com.bumptech.glide.module.GlideModule
-keep public class * extends com.bumptech.glide.module.AppGlideModule
-keep public enum com.bumptech.glide.load.ImageHeaderParser$** {
  **[] $VALUES;
  public *;
}

-keep @interface com.droidtrail.classic.common.trigger.Trigger { *; }
-keep @com.droidtrail.classic.common.trigger.Trigger class ** implements java.lang.Runnable {
public void run();
}

-keep interface com.droidtrail.classic.common.service.base.ExportService { *; }
-keep @interface com.droidtrail.classic.common.service.base.LocalService {*;}
-keep class com.droidtrail.classic.common.utils.patch.PatchClassLoader {
public com.droidtrail.classic.common.utils.patch.PatchContext getContext();
}
-keep class ** implements com.droidtrail.classic.common.service.base.ExportService { *; }

-keep interface ** extends com.droidtrail.classic.common.service.base.ExportService { *; }

-keep interface com.droidtrail.classic.common.service.base.AppGuardian { *; }
-keep @interface com.droidtrail.classic.common.service.base.AppGuardian$AppGuardianEnable { *; }
-keep enum com.droidtrail.classic.common.service.base.AppGuardian$ReceiveSystemEvent { *; }
-keep @interface com.droidtrail.classic.common.service.base.LocalService {*;}