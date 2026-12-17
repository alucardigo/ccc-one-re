package com.google.android.gms.internal.vision;

import android.content.Context;
import android.os.Process;
import android.os.UserManager;
import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
public class zzan {
    private static UserManager zzfg;
    private static volatile boolean zzfh = !zzs();
    private static boolean zzfi = false;

    private zzan() {
    }

    public static boolean zzs() {
        return true;
    }

    public static boolean isUserUnlocked(Context context) {
        return !zzs() || zzd(context);
    }

    private static boolean zzc(Context context) {
        boolean z;
        boolean z2 = true;
        int i = 1;
        while (true) {
            z = false;
            if (i > 2) {
                break;
            }
            if (zzfg == null) {
                zzfg = (UserManager) context.getSystemService(UserManager.class);
            }
            UserManager userManager = zzfg;
            if (userManager == null) {
                return true;
            }
            try {
                if (!userManager.isUserUnlocked() && userManager.isUserRunning(Process.myUserHandle())) {
                    z2 = false;
                }
                z = z2;
                break;
            } catch (NullPointerException e) {
                Log.w("DirectBootUtils", "Failed to check if user is unlocked.", e);
                zzfg = null;
                i++;
            }
        }
        if (z) {
            zzfg = null;
        }
        return z;
    }

    private static boolean zzd(Context context) {
        if (zzfh) {
            return true;
        }
        synchronized (zzan.class) {
            if (zzfh) {
                return true;
            }
            boolean zZzc = zzc(context);
            if (zZzc) {
                zzfh = zZzc;
            }
            return zZzc;
        }
    }
}
