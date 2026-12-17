package com.google.android.gms.internal.vision;

import android.util.Base64;
import android.util.Log;
import java.io.IOException;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
final class zzbi<T> extends zzbe<T> {
    private final /* synthetic */ zzbh zzgh;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzbi(zzbk zzbkVar, String str, Object obj, zzbh zzbhVar) {
        super(zzbkVar, str, obj, null);
        this.zzgh = zzbhVar;
    }

    @Override // com.google.android.gms.internal.vision.zzbe
    final T zza(Object obj) {
        if (obj instanceof String) {
            try {
                return (T) this.zzgh.zzb(Base64.decode((String) obj, 3));
            } catch (IOException | IllegalArgumentException unused) {
            }
        }
        String strZzac = super.zzac();
        String strValueOf = String.valueOf(obj);
        StringBuilder sb = new StringBuilder(String.valueOf(strZzac).length() + 27 + String.valueOf(strValueOf).length());
        sb.append("Invalid byte[] value for ");
        sb.append(strZzac);
        sb.append(": ");
        sb.append(strValueOf);
        Log.e("PhenotypeFlag", sb.toString());
        return null;
    }
}
