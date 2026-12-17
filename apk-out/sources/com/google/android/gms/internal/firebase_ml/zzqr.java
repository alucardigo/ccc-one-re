package com.google.android.gms.internal.firebase_ml;

import android.app.Application;
import android.content.Context;
import com.google.android.gms.common.api.internal.BackgroundDetector;
import com.google.android.gms.common.internal.GmsLogger;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.Dependency;
import com.google.firebase.ml.common.FirebaseMLException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
public final class zzqr {
    private static final GmsLogger zzbiy = new GmsLogger("ModelResourceManager", "");
    public static final Component<?> zzbja = Component.builder(zzqr.class).add(Dependency.required((Class<?>) Context.class)).factory(zzqs.zzbil).build();
    private final zzpx zzbke = zzpx.zzof();
    private final AtomicLong zzbkf;
    private final Set<zzqp> zzbkg;
    private final Set<zzqp> zzbkh;
    private final ConcurrentHashMap<zzqp, zza> zzbki;

    private zzqr(Context context) {
        AtomicLong atomicLong = new AtomicLong(300000L);
        this.zzbkf = atomicLong;
        this.zzbkg = new HashSet();
        this.zzbkh = new HashSet();
        this.zzbki = new ConcurrentHashMap<>();
        if (context instanceof Application) {
            BackgroundDetector.initialize((Application) context);
        } else {
            zzbiy.e("ModelResourceManager", "No valid Application available and auto-manage cannot work");
        }
        BackgroundDetector.getInstance().addListener(new BackgroundDetector.BackgroundStateChangeListener(this) { // from class: com.google.android.gms.internal.firebase_ml.zzqq
            private final zzqr zzbkd;

            {
                this.zzbkd = this;
            }

            @Override // com.google.android.gms.common.api.internal.BackgroundDetector.BackgroundStateChangeListener
            public final void onBackgroundStateChanged(boolean z) {
                this.zzbkd.zzaq(z);
            }
        });
        if (BackgroundDetector.getInstance().readCurrentStateIfPossible(true)) {
            atomicLong.set(2000L);
        }
    }

    /* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
    class zza implements Callable<Void> {
        private final zzqp zzbkj;
        private final String zzbkk;

        zza(zzqp zzqpVar, String str) {
            this.zzbkj = zzqpVar;
            this.zzbkk = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: zzoo, reason: merged with bridge method [inline-methods] */
        public final Void call() {
            String str = this.zzbkk;
            str.hashCode();
            if (str.equals("OPERATION_RELEASE")) {
                zzqp zzqpVar = this.zzbkj;
                zzqr.zzbiy.v("ModelResourceManager", "Releasing modelResource");
                zzqpVar.release();
                zzqr.this.zzbkh.remove(zzqpVar);
                return null;
            }
            if (!str.equals("OPERATION_LOAD")) {
                return null;
            }
            try {
                zzqr.this.zzf(this.zzbkj);
                return null;
            } catch (FirebaseMLException e) {
                zzqr.zzbiy.e("ModelResourceManager", "Error preloading model resource", e);
                return null;
            }
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof zza)) {
                return false;
            }
            zza zzaVar = (zza) obj;
            return Objects.equal(this.zzbkj, zzaVar.zzbkj) && Objects.equal(this.zzbkk, zzaVar.zzbkk);
        }

        public final int hashCode() {
            return Objects.hashCode(this.zzbkj, this.zzbkk);
        }
    }

    public final synchronized void zza(zzqp zzqpVar) {
        Preconditions.checkNotNull(zzqpVar, "Model source can not be null");
        GmsLogger gmsLogger = zzbiy;
        gmsLogger.d("ModelResourceManager", "Add auto-managed model resource");
        if (this.zzbkg.contains(zzqpVar)) {
            gmsLogger.i("ModelResourceManager", "The model resource is already registered.");
            return;
        }
        this.zzbkg.add(zzqpVar);
        if (zzqpVar != null) {
            this.zzbke.zza(new zza(zzqpVar, "OPERATION_LOAD"));
            zzb(zzqpVar);
        }
    }

    final synchronized void zzb(zzqp zzqpVar) {
        if (this.zzbkg.contains(zzqpVar)) {
            zzc(zzqpVar);
        }
    }

    private final synchronized void zzom() {
        Iterator<zzqp> it = this.zzbkg.iterator();
        while (it.hasNext()) {
            zzc(it.next());
        }
    }

    private final void zzc(zzqp zzqpVar) {
        zza zzaVarZze = zze(zzqpVar);
        this.zzbke.zzb(zzaVarZze);
        long j = this.zzbkf.get();
        GmsLogger gmsLogger = zzbiy;
        StringBuilder sb = new StringBuilder(62);
        sb.append("Rescheduling modelResource release after: ");
        sb.append(j);
        gmsLogger.v("ModelResourceManager", sb.toString());
        this.zzbke.zza(zzaVarZze, j);
    }

    public final synchronized void zzd(zzqp zzqpVar) {
        if (zzqpVar == null) {
            return;
        }
        zza zzaVarZze = zze(zzqpVar);
        this.zzbke.zzb(zzaVarZze);
        this.zzbke.zza(zzaVarZze, 0L);
    }

    private final zza zze(zzqp zzqpVar) {
        this.zzbki.putIfAbsent(zzqpVar, new zza(zzqpVar, "OPERATION_RELEASE"));
        return this.zzbki.get(zzqpVar);
    }

    final void zzf(zzqp zzqpVar) throws FirebaseMLException {
        if (this.zzbkh.contains(zzqpVar)) {
            return;
        }
        try {
            zzqpVar.zzol();
            this.zzbkh.add(zzqpVar);
        } catch (RuntimeException e) {
            throw new FirebaseMLException("The load task failed", 13, e);
        }
    }

    final /* synthetic */ void zzaq(boolean z) {
        GmsLogger gmsLogger = zzbiy;
        StringBuilder sb = new StringBuilder(34);
        sb.append("Background state changed to: ");
        sb.append(z);
        gmsLogger.v("ModelResourceManager", sb.toString());
        this.zzbkf.set(z ? 2000L : 300000L);
        zzom();
    }

    static final /* synthetic */ zzqr zzd(ComponentContainer componentContainer) {
        return new zzqr((Context) componentContainer.get(Context.class));
    }
}
