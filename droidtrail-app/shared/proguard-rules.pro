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

# BroadcastPackage
-keep class com.droidtrail.classic.shared.io.socket.LocalNetworkBroadcastService$BroadcastPackage { *; }
-keep enum com.droidtrail.classic.shared.io.socket.enums.BroadcastCommandEnum { *; }

#PrepareWorker
-keep interface com.droidtrail.classic.shared.node.utils.prepare.PrepareWorker { *; }
-keep @com.droidtrail.classic.shared.node.utils.prepare.PrepareWorker$PrepareTool class * implements com.droidtrail.classic.shared.node.utils.prepare.PrepareWorker { *; }

# greeendao
-keep class com.droidtrail.classic.shared.io.bean.** {*;}
-keep class com.droidtrail.classic.shared.io.db.** {*;}
### greenDAO 3
-keepclassmembers class * extends org.greenrobot.greendao.AbstractDao {
public static java.lang.String TABLENAME;
}
-keep class **$Properties

# If you do not use SQLCipher:
-dontwarn org.greenrobot.greendao.database.**
# If you do not use RxJava:
-dontwarn rx.**

-keep class com.droidtrail.classic.shared.node.tree.export.bean.** {*;}
-keep class com.droidtrail.classic.shared.node.action.OperationMethod {*;}
-keep class com.droidtrail.classic.shared.node.tree.OperationNode {*;}
-keep class com.droidtrail.classic.shared.node.tree.OperationNode$AssistantNode {*;}
-keep class com.droidtrail.classic.shared.node.tree.AbstractNodeTree { *; }
-keep class com.droidtrail.classic.shared.node.tree.FakeNodeTree { *; }
-keep class com.droidtrail.classic.shared.node.tree.accessibility.tree.AccessibilityNodeTree { *; }
-keep class * extends com.droidtrail.classic.shared.node.tree.AbstractNodeTree { *; }

-keep class ** implements com.droidtrail.classic.shared.display.items.base.Displayable {
public void clear();
}
