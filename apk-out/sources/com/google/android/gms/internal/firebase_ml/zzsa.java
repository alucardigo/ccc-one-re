package com.google.android.gms.internal.firebase_ml;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
/* JADX INFO: loaded from: classes7.dex */
public final class zzsa {
    public static int zzbw(int i) {
        if (i == 1) {
            return 0;
        }
        if (i == 2) {
            return 1;
        }
        StringBuilder sb = new StringBuilder(34);
        sb.append("Invalid landmark type: ");
        sb.append(i);
        throw new IllegalArgumentException(sb.toString());
    }

    public static int zzbx(int i) {
        if (i == 1) {
            return 0;
        }
        if (i == 2) {
            return 1;
        }
        StringBuilder sb = new StringBuilder(30);
        sb.append("Invalid mode type: ");
        sb.append(i);
        throw new IllegalArgumentException(sb.toString());
    }

    public static int zzby(int i) {
        if (i == 1) {
            return 0;
        }
        if (i == 2) {
            return 1;
        }
        StringBuilder sb = new StringBuilder(40);
        sb.append("Invalid classification type: ");
        sb.append(i);
        throw new IllegalArgumentException(sb.toString());
    }

    public static zzns.zzae zzc(zzsf zzsfVar) {
        zzns.zzae.zzb zzbVar;
        int iCapacity;
        if (zzsfVar.zzbrv.getBitmap() != null) {
            zzbVar = zzns.zzae.zzb.BITMAP;
            iCapacity = zzsfVar.zzbrv.getBitmap().getAllocationByteCount();
        } else {
            int format = zzsfVar.zzbrv.getMetadata().getFormat();
            if (format == 16) {
                zzbVar = zzns.zzae.zzb.NV16;
            } else if (format == 17) {
                zzbVar = zzns.zzae.zzb.NV21;
            } else if (format == 842094169) {
                zzbVar = zzns.zzae.zzb.YV12;
            } else {
                zzbVar = zzns.zzae.zzb.UNKNOWN_FORMAT;
            }
            iCapacity = zzsfVar.zzbrv.getGrayscaleImageData().capacity();
        }
        return (zzns.zzae) ((zzwz) zzns.zzae.zzmc().zza(zzbVar).zzbb(iCapacity).zzvb());
    }
}
