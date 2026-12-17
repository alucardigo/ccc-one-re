package com.google.android.gms.vision.clearcut;

import android.content.Context;
import android.content.pm.PackageManager;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.internal.vision.zzea;
import com.google.android.gms.internal.vision.zzgs;
import com.google.android.gms.vision.L;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
public class LogUtils {
    public static zzea.zza zza(Context context) {
        zzea.zza.C0159zza c0159zzaZzl = zzea.zza.zzcj().zzl(context.getPackageName());
        String strZzb = zzb(context);
        if (strZzb != null) {
            c0159zzaZzl.zzm(strZzb);
        }
        return (zzea.zza) ((zzgs) c0159zzaZzl.zzgc());
    }

    private static String zzb(Context context) {
        try {
            return Wrappers.packageManager(context).getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            L.e(e, "Unable to find calling package info for %s", context.getPackageName());
            return null;
        }
    }
}
