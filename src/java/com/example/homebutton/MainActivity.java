package com.example.homebutton;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.os.Process;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // 跳转应用列表（exported=true，无需 root）
        try {
            Intent intent = new Intent();
            intent.setComponent(new ComponentName(
                "com.oplus.wearable.sysui",
                "com.google.android.clockwork.sysui.experiences.globallauncher.AllAppsLauncherActivity"));
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
        } catch (Exception e) {
            // 备用：系统 ALL_APPS 动作
            try {
                Intent fallback = new Intent("android.intent.action.ALL_APPS");
                fallback.setPackage("com.oplus.wearable.sysui");
                fallback.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(fallback);
            } catch (Exception e2) {
                // 忽略
            }
        }
        // 结束自己
        finishAffinity();
        Process.killProcess(Process.myPid());
    }
}
