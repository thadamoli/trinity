package io.github.ww421.trinity;

import android.os.Build;
import android.util.Log;

import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage.LoadPackageParam;

public class HookInit implements IXposedHookLoadPackage {
    private static final String TAG = HookInit.class.getSimpleName();
    private static final Set<String> TARGET_PACKAGES = new HashSet<>(Arrays.asList(
        "com.dts.freefiremax",
        "com.dts.freefireth"
    ));

    @Override
    public void handleLoadPackage(LoadPackageParam lpparam) {
        if (TARGET_PACKAGES.contains(lpparam.packageName)) {
            setBuildProp("BRAND", "realme");
            setBuildProp("MANUFACTURER", "realme");
            setBuildProp("DEVICE", "RMX5070");
            setBuildProp("MODEL", "RMX5070");
            setBuildProp("BOARD", "RMX5070");
        }
    }

    private static void setBuildProp(String key, String value) {
        try {
            Log.d(TAG, "Setting Build." + key + " to " + value);
            Field field = XposedHelpers.findField(Build.class, key);
            field.setAccessible(true);
            field.set(null, value);
            field.setAccessible(false);
            XposedBridge.log("Successfully set Build." + key + " to " + value);
        } catch (Exception e) {
            XposedBridge.log("Failed to set Build." + key + ": " + e.getMessage());
        }
    }
}