package com.google.firebase.ml.common.internal.modeldownload;

import android.os.ParcelFileDescriptor;
import com.google.android.gms.common.internal.GmsLogger;
import com.google.android.gms.internal.firebase_ml.zzne;
import com.google.android.gms.internal.firebase_ml.zzns;
import com.google.android.gms.internal.firebase_ml.zzoc;
import com.google.android.gms.internal.firebase_ml.zzpt;
import com.google.android.gms.internal.firebase_ml.zzqf;
import com.google.android.gms.internal.firebase_ml.zzqu;
import com.google.firebase.ml.common.FirebaseMLException;
import com.google.firebase.ml.common.modeldownload.FirebaseRemoteModel;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes8.dex */
public final class zzz {
    private static final GmsLogger zzbin = new GmsLogger("RemoteModelFileManager", "");
    private final zzqu zzbjl;
    private final zzqf zzbkb;
    private final String zzbkn;
    private final zzi zzbko;
    private final FirebaseRemoteModel zzblz;
    private final zzn zzbmh;
    private final zzah zzbmi;
    private final zzk zzbmj;

    public zzz(zzqf zzqfVar, FirebaseRemoteModel firebaseRemoteModel, zzp zzpVar, zzn zznVar, zzi zziVar) {
        this.zzbkb = zzqfVar;
        this.zzblz = firebaseRemoteModel;
        String modelNameForBackend = zznVar == zzn.TRANSLATE ? firebaseRemoteModel.getModelNameForBackend() : firebaseRemoteModel.getUniqueModelNameForPersist();
        this.zzbkn = modelNameForBackend;
        this.zzbmh = zznVar;
        this.zzbmi = new zzah(zzpVar);
        this.zzbjl = zzqu.zzb(zzqfVar);
        this.zzbko = zziVar;
        int i = zzac.zzbkv[zznVar.ordinal()];
        if (i == 1) {
            this.zzbmj = new zza(zzqfVar, modelNameForBackend);
            return;
        }
        if (i == 2) {
            this.zzbmj = new zzae(zzqfVar, modelNameForBackend);
        } else {
            if (i != 3 && i != 4) {
                throw new IllegalArgumentException("Unexpected model type");
            }
            this.zzbmj = new zzab(zzqfVar, modelNameForBackend);
        }
    }

    public final synchronized File zza(ParcelFileDescriptor parcelFileDescriptor, String str, zzw zzwVar) throws FirebaseMLException {
        File file;
        FirebaseMLException firebaseMLException;
        zzn zznVarZzbw = this.zzbjl.zzbw(str);
        zzn zznVar = this.zzbmh;
        boolean zIsValid = false;
        if (zznVar != zznVarZzbw) {
            zzwVar.zza(zzoc.MODEL_TYPE_MISUSE, false, zznVarZzbw, zzns.zzai.zza.DOWNLOADED);
            String strName = zznVarZzbw.name();
            String strName2 = this.zzbmh.name();
            StringBuilder sb = new StringBuilder(String.valueOf(strName).length() + 93 + String.valueOf(strName2).length());
            sb.append("You are trying to use a ");
            sb.append(strName);
            sb.append(" model as a ");
            sb.append(strName2);
            sb.append(" model. Please make sure you specified the correct model.");
            throw new FirebaseMLException(sb.toString(), 3);
        }
        file = new File(this.zzbko.zzd(this.zzbkn, zznVar), "to_be_validated_model.tmp");
        try {
            ParcelFileDescriptor.AutoCloseInputStream autoCloseInputStream = new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    byte[] bArr = new byte[4096];
                    while (true) {
                        int i = autoCloseInputStream.read(bArr);
                        if (i == -1) {
                            break;
                        }
                        fileOutputStream.write(bArr, 0, i);
                        try {
                            autoCloseInputStream.close();
                        } catch (Throwable th) {
                            zzne.zza(th, th);
                        }
                        throw th;
                    }
                    fileOutputStream.getFD().sync();
                    fileOutputStream.close();
                    autoCloseInputStream.close();
                    boolean zZza = zzah.zza(file, str);
                    if (zZza) {
                        zzs zzsVarZzb = this.zzbmi.zzb(file, zzwVar);
                        zIsValid = zzsVarZzb.isValid();
                        if (zzsVarZzb.zzoy().equals(zzr.TFLITE_VERSION_INCOMPATIBLE)) {
                            String strZzb = zzpt.zzb(this.zzbkb.getApplicationContext());
                            this.zzbjl.zza(this.zzblz, str, strZzb);
                            GmsLogger gmsLogger = zzbin;
                            String strValueOf = String.valueOf(str);
                            gmsLogger.d("RemoteModelFileManager", strValueOf.length() != 0 ? "Model is not compatible. Model hash: ".concat(strValueOf) : new String("Model is not compatible. Model hash: "));
                            String strValueOf2 = String.valueOf(strZzb);
                            gmsLogger.d("RemoteModelFileManager", strValueOf2.length() != 0 ? "The current app version is: ".concat(strValueOf2) : new String("The current app version is: "));
                        }
                    }
                    if (zZza && zIsValid) {
                    }
                    if (!zZza) {
                        GmsLogger gmsLogger2 = zzbin;
                        String strValueOf3 = String.valueOf(str);
                        gmsLogger2.d("RemoteModelFileManager", strValueOf3.length() != 0 ? "Hash does not match with expected: ".concat(strValueOf3) : new String("Hash does not match with expected: "));
                        zzwVar.zza(zzoc.MODEL_HASH_MISMATCH, true, this.zzbmh, zzns.zzai.zza.SUCCEEDED);
                        firebaseMLException = new FirebaseMLException("Hash does not match with expected", 102);
                    } else {
                        firebaseMLException = new FirebaseMLException("Model is not compatible with TFLite run time", 100);
                    }
                    if (!file.delete()) {
                        GmsLogger gmsLogger3 = zzbin;
                        String strValueOf4 = String.valueOf(file.getAbsolutePath());
                        gmsLogger3.d("RemoteModelFileManager", strValueOf4.length() != 0 ? "Failed to delete the temp file: ".concat(strValueOf4) : new String("Failed to delete the temp file: "));
                        throw firebaseMLException;
                    }
                    throw firebaseMLException;
                } catch (Throwable th2) {
                    try {
                        fileOutputStream.close();
                    } catch (Throwable th3) {
                        zzne.zza(th2, th3);
                    }
                    throw th2;
                }
            } catch (Throwable th4) {
                autoCloseInputStream.close();
                throw th4;
            }
        } catch (IOException e) {
            GmsLogger gmsLogger4 = zzbin;
            String strValueOf5 = String.valueOf(e);
            StringBuilder sb2 = new StringBuilder(String.valueOf(strValueOf5).length() + 56);
            sb2.append("Failed to copy downloaded model file to private folder: ");
            sb2.append(strValueOf5);
            gmsLogger4.e("RemoteModelFileManager", sb2.toString());
            return null;
        }
        return this.zzbmj.zza(file);
    }

    public final synchronized boolean zzd(File file) throws FirebaseMLException {
        File fileZzc = this.zzbko.zzc(this.zzbkn, this.zzbmh);
        if (!fileZzc.exists()) {
            return false;
        }
        boolean z = true;
        for (File file2 : fileZzc.listFiles()) {
            if (!file2.equals(file) && !this.zzbko.zzc(file2)) {
                z = false;
            }
        }
        return z;
    }

    public final synchronized void zze(File file) {
        File fileZzb = this.zzbko.zzb(this.zzbkn, this.zzbmh, false);
        if (fileZzb.exists()) {
            for (File file2 : fileZzb.listFiles()) {
                if (file2.equals(file)) {
                    this.zzbko.zzc(file);
                    return;
                }
            }
        }
    }

    public final synchronized File zzf(File file) throws FirebaseMLException {
        File file2 = new File(String.valueOf(this.zzbko.zzc(this.zzbkn, this.zzbmh).getAbsolutePath()).concat("/0"));
        if (file2.exists()) {
            return file;
        }
        return file.renameTo(file2) ? file2 : file;
    }

    public final synchronized String zzpk() throws FirebaseMLException {
        File fileZzc = this.zzbko.zzc(this.zzbkn, this.zzbmh);
        int iZzb = zzi.zzb(fileZzc);
        if (iZzb < 0) {
            return null;
        }
        String absolutePath = fileZzc.getAbsolutePath();
        StringBuilder sb = new StringBuilder(String.valueOf(absolutePath).length() + 12);
        sb.append(absolutePath);
        sb.append("/");
        sb.append(iZzb);
        return sb.toString();
    }
}
