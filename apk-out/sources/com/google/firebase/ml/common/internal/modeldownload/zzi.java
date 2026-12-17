package com.google.firebase.ml.common.internal.modeldownload;

import com.google.android.gms.common.internal.GmsLogger;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.firebase_ml.zzqf;
import com.google.firebase.ml.common.FirebaseMLException;
import java.io.File;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes8.dex */
public final class zzi {
    private static final GmsLogger zzbin = new GmsLogger("ModelFileHelper", "");
    private static final String zzbkw = String.format("com.google.firebase.ml.%s.models", "custom");
    private static final String zzbkx = String.format("com.google.firebase.ml.%s.models", "automl");
    private static final String zzbky = String.format("com.google.firebase.ml.%s.models", "base");
    private static final String zzbkz = String.format("com.google.firebase.ml.%s.models", "translate");
    private final zzqf zzbkb;

    public zzi(zzqf zzqfVar) {
        this.zzbkb = zzqfVar;
    }

    public final void zza(String str, zzn zznVar) throws FirebaseMLException {
        if (zznVar != zzn.AUTOML) {
            return;
        }
        File parentFile = zza.zza(this.zzbkb, str).getParentFile();
        if (zzc(parentFile)) {
            return;
        }
        GmsLogger gmsLogger = zzbin;
        String strValueOf = String.valueOf(parentFile != null ? parentFile.getAbsolutePath() : null);
        gmsLogger.e("ModelFileHelper", strValueOf.length() != 0 ? "Failed to delete the temp labels file directory: ".concat(strValueOf) : new String("Failed to delete the temp labels file directory: "));
    }

    public final boolean zzb(String str, zzn zznVar) throws FirebaseMLException {
        String string;
        if (zznVar == zzn.UNKNOWN) {
            return false;
        }
        File fileZza = zza(str, zznVar, false);
        int iZzb = zzb(fileZza);
        if (iZzb == -1) {
            string = null;
        } else {
            String absolutePath = fileZza.getAbsolutePath();
            StringBuilder sb = new StringBuilder(String.valueOf(absolutePath).length() + 12);
            sb.append(absolutePath);
            sb.append("/");
            sb.append(iZzb);
            string = sb.toString();
        }
        return string != null;
    }

    final File zzc(String str, zzn zznVar) throws FirebaseMLException {
        return zza(str, zznVar, false);
    }

    private final File zza(String str, zzn zznVar, boolean z) throws FirebaseMLException {
        File fileZzb = zzb(str, zznVar, z);
        if (!fileZzb.exists()) {
            GmsLogger gmsLogger = zzbin;
            String strValueOf = String.valueOf(fileZzb.getAbsolutePath());
            gmsLogger.d("ModelFileHelper", strValueOf.length() != 0 ? "model folder does not exist, creating one: ".concat(strValueOf) : new String("model folder does not exist, creating one: "));
            if (!fileZzb.mkdirs()) {
                String strValueOf2 = String.valueOf(fileZzb);
                StringBuilder sb = new StringBuilder(String.valueOf(strValueOf2).length() + 31);
                sb.append("Failed to create model folder: ");
                sb.append(strValueOf2);
                throw new FirebaseMLException(sb.toString(), 13);
            }
        } else if (!fileZzb.isDirectory()) {
            String strValueOf3 = String.valueOf(fileZzb);
            StringBuilder sb2 = new StringBuilder(String.valueOf(strValueOf3).length() + 71);
            sb2.append("Can not create model folder, since an existing file has the same name: ");
            sb2.append(strValueOf3);
            throw new FirebaseMLException(sb2.toString(), 6);
        }
        return fileZzb;
    }

    public final File zzb(String str, zzn zznVar, boolean z) {
        String str2;
        int i = zzh.zzbkv[zznVar.ordinal()];
        if (i == 1) {
            str2 = zzbkw;
        } else if (i == 2) {
            str2 = zzbky;
        } else if (i == 3) {
            str2 = zzbkx;
        } else if (i == 4) {
            str2 = zzbkz;
        } else {
            String strName = zznVar.name();
            StringBuilder sb = new StringBuilder(String.valueOf(strName).length() + 69);
            sb.append("Unknown model type ");
            sb.append(strName);
            sb.append(". Cannot find a dir to store the downloaded model.");
            throw new IllegalArgumentException(sb.toString());
        }
        File file = new File(this.zzbkb.getApplicationContext().getNoBackupFilesDir(), str2);
        if (z) {
            file = new File(file, "temp");
        }
        return new File(new File(file, this.zzbkb.getPersistenceKey()), str);
    }

    public final synchronized void zza(zzn zznVar, String str) {
        zzc(zzb(str, zznVar, false));
        zzc(zzb(str, zznVar, true));
    }

    final File zzd(String str, zzn zznVar) throws FirebaseMLException {
        return zza(str, zznVar, true);
    }

    static int zzb(File file) {
        File[] fileArrListFiles = file.listFiles();
        int iMax = -1;
        if (fileArrListFiles != null && fileArrListFiles.length != 0) {
            for (File file2 : fileArrListFiles) {
                try {
                    iMax = Math.max(iMax, Integer.parseInt(file2.getName()));
                } catch (NumberFormatException unused) {
                    GmsLogger gmsLogger = zzbin;
                    String strValueOf = String.valueOf(file2.getName());
                    gmsLogger.d("ModelFileHelper", strValueOf.length() != 0 ? "Contains non-integer file name ".concat(strValueOf) : new String("Contains non-integer file name "));
                }
            }
        }
        return iMax;
    }

    final boolean zzc(File file) {
        boolean z;
        if (file == null) {
            return false;
        }
        if (file.isDirectory()) {
            z = true;
            for (File file2 : (File[]) Preconditions.checkNotNull(file.listFiles())) {
                z = z && zzc(file2);
            }
        } else {
            z = true;
        }
        return z && file.delete();
    }
}
