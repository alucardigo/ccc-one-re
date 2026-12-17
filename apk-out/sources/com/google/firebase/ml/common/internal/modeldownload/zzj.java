package com.google.firebase.ml.common.internal.modeldownload;

import com.google.android.gms.common.internal.GmsLogger;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.firebase_ml.zzoc;
import com.google.firebase.ml.common.FirebaseMLException;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes8.dex */
public class zzj {
    private static final GmsLogger zzbin = new GmsLogger("ModelLoader", "");
    private final zzag zzbla;
    public final zzf zzblb;
    private final zzl zzblc;
    protected int zzbld = zzo.zzblk;

    public zzj(zzag zzagVar, zzf zzfVar, zzl zzlVar) {
        Preconditions.checkArgument((zzagVar == null && zzfVar == null) ? false : true, "At least one of RemoteModelLoader or LocalModelLoader must be non-null.");
        Preconditions.checkNotNull(zzlVar);
        this.zzbla = zzagVar;
        this.zzblb = zzfVar;
        this.zzblc = zzlVar;
    }

    public final synchronized void zza(zzm zzmVar) throws FirebaseMLException {
        Exception exc;
        boolean zZza;
        ArrayList arrayList = new ArrayList();
        boolean zZzb = false;
        Exception e = null;
        try {
            zZza = zza(zzmVar, arrayList);
            exc = null;
        } catch (Exception e2) {
            exc = e2;
            zZza = false;
        }
        if (zZza) {
            this.zzblc.zze(arrayList);
            this.zzbld = zzo.zzbll;
            return;
        }
        try {
            zZzb = zzb(zzmVar, arrayList);
        } catch (Exception e3) {
            e = e3;
        }
        if (zZzb) {
            this.zzblc.zze(arrayList);
            this.zzbld = zzo.zzblm;
            return;
        }
        arrayList.add(zzoc.NO_VALID_MODEL);
        this.zzblc.zze(arrayList);
        this.zzbld = zzo.zzblk;
        if (exc != null) {
            String strValueOf = String.valueOf(zzov());
            throw new FirebaseMLException(strValueOf.length() != 0 ? "Remote model load failed with the model options: ".concat(strValueOf) : new String("Remote model load failed with the model options: "), 14, exc);
        }
        if (e != null) {
            String strValueOf2 = String.valueOf(zzov());
            throw new FirebaseMLException(strValueOf2.length() != 0 ? "Local model load failed with the model options: ".concat(strValueOf2) : new String("Local model load failed with the model options: "), 14, e);
        }
        String strValueOf3 = String.valueOf(zzov());
        throw new FirebaseMLException(strValueOf3.length() != 0 ? "Cannot load any model with the model options: ".concat(strValueOf3) : new String("Cannot load any model with the model options: "), 14);
    }

    public final synchronized boolean zzou() {
        return this.zzbld == zzo.zzbll;
    }

    private final synchronized boolean zza(zzm zzmVar, List<zzoc> list) throws FirebaseMLException {
        zzag zzagVar = this.zzbla;
        if (zzagVar != null) {
            try {
                MappedByteBuffer mappedByteBufferLoad = zzagVar.load();
                if (mappedByteBufferLoad != null) {
                    try {
                        zzmVar.zza(mappedByteBufferLoad);
                        zzbin.d("ModelLoader", "Remote model source is loaded successfully");
                        return true;
                    } catch (RuntimeException e) {
                        list.add(zzoc.REMOTE_MODEL_INVALID);
                        throw e;
                    }
                }
                zzbin.d("ModelLoader", "Remote model source can NOT be loaded, try local model.");
                list.add(zzoc.REMOTE_MODEL_LOADER_LOADS_NO_MODEL);
            } catch (FirebaseMLException e2) {
                zzbin.d("ModelLoader", "Remote model source can NOT be loaded, try local model.");
                list.add(zzoc.REMOTE_MODEL_LOADER_ERROR);
                throw e2;
            }
        }
        return false;
    }

    private final synchronized boolean zzb(zzm zzmVar, List<zzoc> list) throws FirebaseMLException {
        MappedByteBuffer mappedByteBufferLoad;
        zzf zzfVar = this.zzblb;
        if (zzfVar == null || (mappedByteBufferLoad = zzfVar.load()) == null) {
            return false;
        }
        try {
            zzmVar.zza(mappedByteBufferLoad);
            zzbin.d("ModelLoader", "Local model source is loaded successfully");
            return true;
        } catch (RuntimeException e) {
            list.add(zzoc.LOCAL_MODEL_INVALID);
            throw e;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002e  */
    private final String zzov() {
        String filePath;
        String uniqueModelNameForPersist;
        zzf zzfVar = this.zzblb;
        if (zzfVar != null) {
            String assetFilePath = zzfVar.zzot().getAssetFilePath();
            zzf zzfVar2 = this.zzblb;
            if (assetFilePath != null) {
                filePath = zzfVar2.zzot().getAssetFilePath();
            } else if (zzfVar2.zzot().getFilePath() != null) {
                filePath = this.zzblb.zzot().getFilePath();
            } else {
                filePath = null;
            }
        } else {
            filePath = null;
        }
        zzag zzagVar = this.zzbla;
        if (zzagVar == null) {
            uniqueModelNameForPersist = "unspecified";
        } else {
            uniqueModelNameForPersist = zzagVar.zzpn().getUniqueModelNameForPersist();
        }
        return String.format("Local model path: %s. Remote model name: %s. ", filePath, uniqueModelNameForPersist);
    }
}
