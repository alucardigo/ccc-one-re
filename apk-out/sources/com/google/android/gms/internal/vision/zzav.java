package com.google.android.gms.internal.vision;

import android.content.Context;
import android.database.ContentObserver;
import android.util.Log;
import androidx.core.content.PermissionChecker;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
final class zzav implements zzau {
    private static zzav zzfs;

    @Nullable
    private final Context zze;

    @Nullable
    private final ContentObserver zzfm;

    static zzav zze(Context context) {
        zzav zzavVar;
        synchronized (zzav.class) {
            if (zzfs == null) {
                zzfs = PermissionChecker.checkSelfPermission(context, "com.google.android.providers.gsf.permission.READ_GSERVICES") == 0 ? new zzav(context) : new zzav();
            }
            zzavVar = zzfs;
        }
        return zzavVar;
    }

    private zzav(Context context) {
        this.zze = context;
        zzax zzaxVar = new zzax(this, null);
        this.zzfm = zzaxVar;
        context.getContentResolver().registerContentObserver(zzal.CONTENT_URI, true, zzaxVar);
    }

    private zzav() {
        this.zze = null;
        this.zzfm = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.vision.zzau
    /* JADX INFO: renamed from: zzc, reason: merged with bridge method [inline-methods] */
    public final String zzb(final String str) {
        if (this.zze == null) {
            return null;
        }
        try {
            return (String) zzat.zza(new zzaw(this, str) { // from class: com.google.android.gms.internal.vision.zzay
                private final zzav zzft;
                private final String zzfu;

                {
                    this.zzft = this;
                    this.zzfu = str;
                }

                @Override // com.google.android.gms.internal.vision.zzaw
                public final Object zzt() {
                    return this.zzft.zzd(this.zzfu);
                }
            });
        } catch (IllegalStateException | SecurityException e) {
            String strValueOf = String.valueOf(str);
            Log.e("GservicesLoader", strValueOf.length() != 0 ? "Unable to read GServices for: ".concat(strValueOf) : new String("Unable to read GServices for: "), e);
            return null;
        }
    }

    static synchronized void zzaa() {
        Context context;
        zzav zzavVar = zzfs;
        if (zzavVar != null && (context = zzavVar.zze) != null && zzavVar.zzfm != null) {
            context.getContentResolver().unregisterContentObserver(zzfs.zzfm);
        }
        zzfs = null;
    }

    final /* synthetic */ String zzd(String str) {
        return zzal.zza(this.zze.getContentResolver(), str, (String) null);
    }
}
