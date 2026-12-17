package com.google.firebase.ml.common.internal.modeldownload;

import android.os.ParcelFileDescriptor;
import com.google.android.gms.common.internal.GmsLogger;
import com.google.android.gms.internal.firebase_ml.zzns;
import com.google.android.gms.internal.firebase_ml.zzoc;
import com.google.android.gms.internal.firebase_ml.zzqf;
import com.google.android.gms.internal.firebase_ml.zzqu;
import com.google.firebase.ml.common.FirebaseMLException;
import com.google.firebase.ml.common.modeldownload.FirebaseRemoteModel;
import java.io.File;
import java.nio.MappedByteBuffer;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes8.dex */
public final class zzag {
    private static final GmsLogger zzbin = new GmsLogger("RemoteModelLoader", "");
    private static final Map<String, zzag> zzblv = new HashMap();
    private final zzqf zzbkb;
    private final FirebaseRemoteModel zzblz;
    private final zzw zzbma;
    private final zzn zzbmh;
    private final zzv zzbmn;
    private final zzz zzbmo;
    private final zzaf zzbmp;
    private boolean zzbmq = true;

    private zzag(zzqf zzqfVar, FirebaseRemoteModel firebaseRemoteModel, zzp zzpVar, zzaf zzafVar, zzn zznVar) {
        this.zzbmo = new zzz(zzqfVar, firebaseRemoteModel, zzpVar, zznVar, new zzi(zzqfVar));
        zzw zzwVar = new zzw(zzqfVar, firebaseRemoteModel);
        this.zzbma = zzwVar;
        this.zzbmn = zzv.zza(zzqfVar, firebaseRemoteModel, new zzg(zzqfVar), zzwVar);
        this.zzbmp = zzafVar;
        this.zzbkb = zzqfVar;
        this.zzblz = firebaseRemoteModel;
        this.zzbmh = zznVar;
    }

    public static synchronized zzag zza(zzqf zzqfVar, FirebaseRemoteModel firebaseRemoteModel, zzp zzpVar, zzaf zzafVar, zzn zznVar) {
        String uniqueModelNameForPersist;
        Map<String, zzag> map;
        uniqueModelNameForPersist = firebaseRemoteModel.getUniqueModelNameForPersist();
        map = zzblv;
        if (!map.containsKey(uniqueModelNameForPersist)) {
            map.put(uniqueModelNameForPersist, new zzag(zzqfVar, firebaseRemoteModel, zzpVar, zzafVar, zznVar));
        }
        return map.get(uniqueModelNameForPersist);
    }

    public final synchronized MappedByteBuffer load() throws FirebaseMLException {
        MappedByteBuffer mappedByteBufferZzat;
        GmsLogger gmsLogger = zzbin;
        gmsLogger.d("RemoteModelLoader", "Try to load newly downloaded model file.");
        mappedByteBufferZzat = zzat(this.zzbmq);
        if (mappedByteBufferZzat == null) {
            gmsLogger.d("RemoteModelLoader", "Loading existing model file.");
            mappedByteBufferZzat = zzpo();
        }
        return mappedByteBufferZzat;
    }

    public final FirebaseRemoteModel zzpn() {
        return this.zzblz;
    }

    private final MappedByteBuffer zzat(boolean z) throws FirebaseMLException {
        Long lZzoz = this.zzbmn.zzoz();
        String strZzpa = this.zzbmn.zzpa();
        if (lZzoz == null || strZzpa == null) {
            zzbin.d("RemoteModelLoader", "No new model is downloading.");
            this.zzbmn.zzpb();
            return null;
        }
        Integer numZzpc = this.zzbmn.zzpc();
        if (numZzpc == null) {
            this.zzbmn.zzpb();
            return null;
        }
        GmsLogger gmsLogger = zzbin;
        String strValueOf = String.valueOf(numZzpc);
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 22);
        sb.append("Download Status code: ");
        sb.append(strValueOf);
        gmsLogger.d("RemoteModelLoader", sb.toString());
        if (numZzpc.intValue() == 8) {
            gmsLogger.d("RemoteModelLoader", "Model downloaded successfully");
            this.zzbma.zza(zzoc.NO_ERROR, true, this.zzbmh, zzns.zzai.zza.SUCCEEDED);
            ParcelFileDescriptor parcelFileDescriptorZzpd = this.zzbmn.zzpd();
            if (parcelFileDescriptorZzpd != null) {
                gmsLogger.d("RemoteModelLoader", "moving downloaded model from external storage to private folder.");
                try {
                    File fileZza = this.zzbmo.zza(parcelFileDescriptorZzpd, strZzpa, this.zzbma);
                    this.zzbmn.zzpb();
                    if (fileZza == null) {
                        return null;
                    }
                    MappedByteBuffer mappedByteBufferZzg = zzg(fileZza);
                    String strValueOf2 = String.valueOf(fileZza.getParent());
                    gmsLogger.d("RemoteModelLoader", strValueOf2.length() != 0 ? "Moved the downloaded model to private folder successfully: ".concat(strValueOf2) : new String("Moved the downloaded model to private folder successfully: "));
                    this.zzbmn.zze(strZzpa, this.zzbmh);
                    if (!z || !this.zzbmo.zzd(fileZza)) {
                        return mappedByteBufferZzg;
                    }
                    gmsLogger.d("RemoteModelLoader", "All old models are deleted.");
                    return zzg(this.zzbmo.zzf(fileZza));
                } catch (Throwable th) {
                    this.zzbmn.zzpb();
                    throw th;
                }
            }
            this.zzbmn.zzpb();
            return null;
        }
        if (numZzpc.intValue() == 16) {
            this.zzbma.zza(false, this.zzbmh, this.zzbmn.zza(lZzoz));
            this.zzbmn.zzpb();
        }
        return null;
    }

    private final MappedByteBuffer zzg(File file) throws FirebaseMLException {
        try {
            return zzca(file.getAbsolutePath());
        } catch (Exception e) {
            this.zzbmo.zze(file);
            throw new FirebaseMLException("Failed to load newly downloaded model.", 14, e);
        }
    }

    private final MappedByteBuffer zzpo() throws FirebaseMLException {
        String strZzpk = this.zzbmo.zzpk();
        if (strZzpk == null) {
            zzbin.d("RemoteModelLoader", "No existing model file");
            return null;
        }
        try {
            return zzca(strZzpk);
        } catch (Exception e) {
            this.zzbmo.zze(new File(strZzpk));
            zzqu.zzb(this.zzbkb).zzi(this.zzblz);
            throw new FirebaseMLException("Failed to load an already downloaded model.", 14, e);
        }
    }

    private final MappedByteBuffer zzca(String str) throws FirebaseMLException {
        return this.zzbmp.zzbz(str);
    }
}
