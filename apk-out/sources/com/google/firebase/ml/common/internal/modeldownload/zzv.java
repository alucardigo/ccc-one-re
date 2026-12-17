package com.google.firebase.ml.common.internal.modeldownload;

import android.app.DownloadManager;
import android.content.IntentFilter;
import android.database.Cursor;
import android.os.ParcelFileDescriptor;
import android.util.LongSparseArray;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.internal.GmsLogger;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.firebase_ml.zzne;
import com.google.android.gms.internal.firebase_ml.zzns;
import com.google.android.gms.internal.firebase_ml.zzoc;
import com.google.android.gms.internal.firebase_ml.zzpt;
import com.google.android.gms.internal.firebase_ml.zzpx;
import com.google.android.gms.internal.firebase_ml.zzqf;
import com.google.android.gms.internal.firebase_ml.zzqu;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.ml.common.FirebaseMLException;
import com.google.firebase.ml.common.modeldownload.FirebaseModelDownloadConditions;
import com.google.firebase.ml.common.modeldownload.FirebaseRemoteModel;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes8.dex */
public final class zzv {
    private static final GmsLogger zzbin = new GmsLogger("ModelDownloadManager", "");
    private static final Map<String, zzv> zzblv = new HashMap();
    private final zzqu zzbjl;
    private final zzqf zzbkb;
    private final LongSparseArray<zzx> zzblw = new LongSparseArray<>();
    private final LongSparseArray<TaskCompletionSource<Void>> zzblx = new LongSparseArray<>();
    private final DownloadManager zzbly;
    private final FirebaseRemoteModel zzblz;
    private final zzw zzbma;
    private final zzg zzbmb;
    private FirebaseModelDownloadConditions zzbmc;

    public static synchronized zzv zza(zzqf zzqfVar, FirebaseRemoteModel firebaseRemoteModel, zzg zzgVar, zzw zzwVar) {
        String uniqueModelNameForPersist;
        Map<String, zzv> map;
        uniqueModelNameForPersist = firebaseRemoteModel.getUniqueModelNameForPersist();
        map = zzblv;
        if (!map.containsKey(uniqueModelNameForPersist)) {
            map.put(uniqueModelNameForPersist, new zzv(zzqfVar, firebaseRemoteModel, zzgVar, zzwVar));
        }
        return map.get(uniqueModelNameForPersist);
    }

    public final void zza(FirebaseModelDownloadConditions firebaseModelDownloadConditions) {
        Preconditions.checkNotNull(firebaseModelDownloadConditions, "DownloadConditions can not be null");
        this.zzbmc = firebaseModelDownloadConditions;
    }

    private zzv(zzqf zzqfVar, FirebaseRemoteModel firebaseRemoteModel, zzg zzgVar, zzw zzwVar) {
        this.zzbkb = zzqfVar;
        this.zzblz = firebaseRemoteModel;
        DownloadManager downloadManager = (DownloadManager) zzqfVar.getApplicationContext().getSystemService("download");
        this.zzbly = downloadManager;
        if (downloadManager == null) {
            zzbin.d("ModelDownloadManager", "Download manager service is not available in the service.");
        }
        this.zzbmb = zzgVar;
        this.zzbma = zzwVar;
        this.zzbjl = zzqu.zzb(zzqfVar);
    }

    final synchronized Long zzoz() {
        return this.zzbjl.zza(this.zzblz);
    }

    final synchronized String zzpa() {
        return this.zzbjl.zzb(this.zzblz);
    }

    final synchronized void zzpb() throws FirebaseMLException {
        Long lZzoz = zzoz();
        if (this.zzbly != null && lZzoz != null) {
            GmsLogger gmsLogger = zzbin;
            String strValueOf = String.valueOf(lZzoz);
            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 44);
            sb.append("Cancel or remove existing downloading task: ");
            sb.append(strValueOf);
            gmsLogger.d("ModelDownloadManager", sb.toString());
            if (this.zzbly.remove(lZzoz.longValue()) > 0 || zzpc() == null) {
                this.zzbmb.zza(this.zzblz.getUniqueModelNameForPersist(), zzpi());
                this.zzbjl.zzh(this.zzblz);
            }
        }
    }

    private final synchronized Long zza(DownloadManager.Request request, zzaa zzaaVar) {
        DownloadManager downloadManager = this.zzbly;
        if (downloadManager == null) {
            return null;
        }
        long jEnqueue = downloadManager.enqueue(request);
        GmsLogger gmsLogger = zzbin;
        StringBuilder sb = new StringBuilder(53);
        sb.append("Schedule a new downloading task: ");
        sb.append(jEnqueue);
        gmsLogger.d("ModelDownloadManager", sb.toString());
        this.zzbjl.zza(jEnqueue, zzaaVar);
        this.zzbma.zza(zzoc.NO_ERROR, false, zzaaVar.zzpm(), zzns.zzai.zza.SCHEDULED);
        return Long.valueOf(jEnqueue);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003e  */
    /* JADX WARN: Code duplicated, block: B:17:0x0041 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0043 A[Catch: all -> 0x0082, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x000e, B:18:0x0043, B:35:0x0070, B:43:0x007f, B:42:0x007c, B:39:0x0077, B:9:0x0027, B:11:0x002d, B:21:0x0048, B:23:0x004f, B:25:0x0056, B:27:0x005c, B:29:0x0064), top: B:49:0x0001, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x0048 A[Catch: all -> 0x003c, TRY_ENTER, TryCatch #2 {all -> 0x003c, blocks: (B:9:0x0027, B:11:0x002d, B:21:0x0048, B:23:0x004f, B:25:0x0056, B:27:0x005c, B:29:0x0064), top: B:52:0x0027, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x006d  */
    /* JADX WARN: Code duplicated, block: B:35:0x0070 A[Catch: all -> 0x0082, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x000e, B:18:0x0043, B:35:0x0070, B:43:0x007f, B:42:0x007c, B:39:0x0077, B:9:0x0027, B:11:0x002d, B:21:0x0048, B:23:0x004f, B:25:0x0056, B:27:0x005c, B:29:0x0064), top: B:49:0x0001, inners: #1, #2 }] */
    final synchronized Integer zzpc() {
        Integer numValueOf;
        Long lZzoz = zzoz();
        DownloadManager downloadManager = this.zzbly;
        if (downloadManager != null && lZzoz != null) {
            Cursor cursorQuery = downloadManager.query(new DownloadManager.Query().setFilterById(lZzoz.longValue()));
            if (cursorQuery == null) {
                numValueOf = null;
                if (numValueOf == null) {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return null;
                }
                if (numValueOf.intValue() != 2) {
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return num;
            }
            try {
                if (cursorQuery.moveToFirst()) {
                    numValueOf = Integer.valueOf(cursorQuery.getInt(cursorQuery.getColumnIndex(NotificationCompat.CATEGORY_STATUS)));
                } else {
                    numValueOf = null;
                }
                if (numValueOf == null) {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return null;
                }
                Integer num = (numValueOf.intValue() != 2 || numValueOf.intValue() == 4 || numValueOf.intValue() == 1 || numValueOf.intValue() == 8 || numValueOf.intValue() == 16) ? numValueOf : null;
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return num;
            } catch (Throwable th) {
                if (cursorQuery != null) {
                    try {
                        cursorQuery.close();
                    } catch (Throwable th2) {
                        zzne.zza(th, th2);
                    }
                }
                throw th;
            }
            throw th;
        }
        return null;
    }

    final synchronized ParcelFileDescriptor zzpd() {
        Long lZzoz = zzoz();
        DownloadManager downloadManager = this.zzbly;
        ParcelFileDescriptor parcelFileDescriptorOpenDownloadedFile = null;
        if (downloadManager == null || lZzoz == null) {
            return null;
        }
        try {
            parcelFileDescriptorOpenDownloadedFile = downloadManager.openDownloadedFile(lZzoz.longValue());
        } catch (FileNotFoundException unused) {
            zzbin.e("ModelDownloadManager", "Downloaded file is not found");
        }
        return parcelFileDescriptorOpenDownloadedFile;
    }

    final synchronized void zze(String str, zzn zznVar) throws FirebaseMLException {
        this.zzbjl.zza(this.zzblz, str, zznVar);
        zzpb();
    }

    private final synchronized zzaa zzpe() throws FirebaseMLException {
        boolean zZzph = zzph();
        boolean z = false;
        if (zZzph) {
            this.zzbma.zza(zzoc.NO_ERROR, false, this.zzbjl.zzd(this.zzblz), zzns.zzai.zza.LIVE);
        }
        zzaa zzaaVarZza = zzad.zza(this.zzbkb, this.zzblz, this.zzbma);
        if (zzaaVarZza == null) {
            return null;
        }
        zzqf zzqfVar = this.zzbkb;
        FirebaseRemoteModel firebaseRemoteModel = this.zzblz;
        String str = zzaaVarZza.zzbmm;
        zzqu zzquVarZzb = zzqu.zzb(zzqfVar);
        if (str.equals(zzquVarZzb.zze(firebaseRemoteModel)) && zzpt.zzb(zzqfVar.getApplicationContext()).equals(zzquVarZzb.zzor())) {
            zzbin.e("ModelDownloadManager", "The model is incompatible with TFLite and the app is not upgraded, do not download");
        } else {
            z = true;
        }
        if (!zZzph) {
            this.zzbjl.zzi(this.zzblz);
        }
        boolean zEquals = zzaaVarZza.zzbmm.equals(zzqu.zzb(this.zzbkb).zzc(this.zzblz));
        boolean z2 = !zEquals;
        if (z && (!zZzph || !zEquals)) {
            return zzaaVarZza;
        }
        if (zZzph && (z2 ^ z)) {
            return null;
        }
        String modelName = this.zzblz.getModelName();
        StringBuilder sb = new StringBuilder(String.valueOf(modelName).length() + 46);
        sb.append("The model ");
        sb.append(modelName);
        sb.append(" is incompatible with TFLite runtime");
        throw new FirebaseMLException(sb.toString(), 100);
    }

    private final synchronized Long zza(zzaa zzaaVar, FirebaseModelDownloadConditions firebaseModelDownloadConditions) throws FirebaseMLException {
        Preconditions.checkNotNull(firebaseModelDownloadConditions, "DownloadConditions can not be null");
        String strZzb = this.zzbjl.zzb(this.zzblz);
        Integer numZzpc = zzpc();
        if (strZzb != null && strZzb.equals(zzaaVar.zzbmm) && numZzpc != null) {
            if (!zzb(zzpc())) {
                this.zzbma.zza(zzoc.NO_ERROR, false, zzpi(), zzns.zzai.zza.DOWNLOADING);
            }
            zzbin.d("ModelDownloadManager", "New model is already in downloading, do nothing.");
            return null;
        }
        GmsLogger gmsLogger = zzbin;
        gmsLogger.d("ModelDownloadManager", "Need to download a new model.");
        zzpb();
        DownloadManager.Request request = new DownloadManager.Request(zzaaVar.zzbml);
        request.setDestinationUri(null);
        if (this.zzbmb.zza(zzaaVar)) {
            gmsLogger.d("ModelDownloadManager", "Model update is enabled and have a previous downloaded model, use download condition");
            this.zzbma.zza(zzoc.NO_ERROR, false, zzaaVar.zzpm(), zzns.zzai.zza.UPDATE_AVAILABLE);
        }
        request.setRequiresCharging(firebaseModelDownloadConditions.isChargingRequired());
        request.setRequiresDeviceIdle(firebaseModelDownloadConditions.isDeviceIdleRequired());
        if (firebaseModelDownloadConditions.isWifiRequired()) {
            request.setAllowedNetworkTypes(2);
        }
        return zza(request, zzaaVar);
    }

    public final boolean zzpf() throws FirebaseMLException {
        try {
            return zzph() || Objects.equal(zzpc(), 8);
        } catch (FirebaseMLException e) {
            throw new FirebaseMLException("Failed to check if the model is downloaded.", 13, e);
        }
    }

    public final Task<Void> zzpg() {
        FirebaseMLException firebaseMLException;
        zzaa zzaaVarZzpe;
        this.zzbma.zza(zzoc.NO_ERROR, false, zzn.UNKNOWN, zzns.zzai.zza.EXPLICITLY_REQUESTED);
        Long lZza = null;
        try {
            zzaaVarZzpe = zzpe();
            firebaseMLException = null;
        } catch (FirebaseMLException e) {
            firebaseMLException = e;
            zzaaVarZzpe = null;
        }
        try {
            Integer numZzpc = zzpc();
            Long lZzoz = zzoz();
            if (!zzph() && !zzb(numZzpc)) {
                if (numZzpc != null && ((numZzpc.intValue() == 4 || numZzpc.intValue() == 2 || numZzpc.intValue() == 1) && lZzoz != null && zzpa() != null)) {
                    this.zzbma.zza(zzoc.NO_ERROR, false, zzpi(), zzns.zzai.zza.DOWNLOADING);
                    return zzt(lZzoz.longValue());
                }
                if (zzaaVarZzpe != null) {
                    lZza = zza(zzaaVarZzpe, this.zzbmc);
                }
                if (lZza == null) {
                    return Tasks.forException(new FirebaseMLException("Failed to schedule the download task", 13, firebaseMLException));
                }
                return zzt(lZza.longValue());
            }
            if (zzaaVarZzpe != null) {
                Long lZza2 = zza(zzaaVarZzpe, this.zzbmc);
                if (lZza2 != null) {
                    return zzt(lZza2.longValue());
                }
                zzbin.i("ModelDownloadManager", "Didn't schedule download for the updated model");
            }
            if (numZzpc != null && numZzpc.intValue() == 16) {
                FirebaseMLException firebaseMLExceptionZzb = zzb(lZzoz);
                zzpb();
                return Tasks.forException(firebaseMLExceptionZzb);
            }
            return Tasks.forResult(null);
        } catch (FirebaseMLException e2) {
            return Tasks.forException(new FirebaseMLException("Failed to ensure the model is downloaded.", 13, e2));
        }
    }

    final int zza(Long l) {
        int columnIndex;
        DownloadManager downloadManager = this.zzbly;
        Cursor cursorQuery = (downloadManager == null || l == null) ? null : downloadManager.query(new DownloadManager.Query().setFilterById(l.longValue()));
        if (cursorQuery == null || !cursorQuery.moveToFirst() || (columnIndex = cursorQuery.getColumnIndex("reason")) == -1) {
            return 0;
        }
        return cursorQuery.getInt(columnIndex);
    }

    private final boolean zzph() throws FirebaseMLException {
        return this.zzbmb.zzb(this.zzblz.getUniqueModelNameForPersist(), this.zzbjl.zzd(this.zzblz));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final zzn zzpi() {
        String strZzb = this.zzbjl.zzb(this.zzblz);
        if (strZzb == null) {
            return zzn.UNKNOWN;
        }
        return this.zzbjl.zzbw(strZzb);
    }

    private final synchronized zzx zzr(long j) throws Throwable {
        zzv zzvVar;
        try {
            try {
                zzx zzxVar = this.zzblw.get(j);
                if (zzxVar == null) {
                    zzvVar = this;
                    zzx zzxVar2 = new zzx(zzvVar, j, zzs(j));
                    zzvVar.zzblw.put(j, zzxVar2);
                    zzxVar = zzxVar2;
                } else {
                    zzvVar = this;
                }
                return zzxVar;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        throw th;
    }

    private final synchronized TaskCompletionSource<Void> zzs(long j) {
        TaskCompletionSource<Void> taskCompletionSource;
        taskCompletionSource = this.zzblx.get(j);
        if (taskCompletionSource == null) {
            taskCompletionSource = new TaskCompletionSource<>();
            this.zzblx.put(j, taskCompletionSource);
        }
        return taskCompletionSource;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FirebaseMLException zzb(Long l) {
        String string;
        DownloadManager downloadManager = this.zzbly;
        Cursor cursorQuery = (downloadManager == null || l == null) ? null : downloadManager.query(new DownloadManager.Query().setFilterById(l.longValue()));
        int i = 13;
        if (cursorQuery != null && cursorQuery.moveToFirst()) {
            int i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("reason"));
            if (i2 == 1006) {
                string = "Model downloading failed due to insufficient space on the device.";
                i = 101;
            } else {
                StringBuilder sb = new StringBuilder(84);
                sb.append("Model downloading failed due to error code: ");
                sb.append(i2);
                sb.append(" from Android DownloadManager");
                string = sb.toString();
            }
        } else {
            string = "Model downloading failed";
        }
        return new FirebaseMLException(string, i);
    }

    private static boolean zzb(Integer num) {
        if (num != null) {
            return num.intValue() == 8 || num.intValue() == 16;
        }
        return false;
    }

    private final Task<Void> zzt(long j) throws Throwable {
        this.zzbkb.getApplicationContext().registerReceiver(zzr(j), new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE"), null, zzpx.zzof().getHandler());
        return zzs(j).getTask();
    }
}
