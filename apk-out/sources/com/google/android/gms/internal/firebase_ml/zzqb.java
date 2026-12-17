package com.google.android.gms.internal.firebase_ml;

import com.google.android.gms.common.internal.GmsLogger;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.Dependency;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
public class zzqb {
    private static final GmsLogger zzbiy = new GmsLogger("MLTaskManager", "");
    public static final Component<?> zzbja = Component.builder(zzqb.class).add(Dependency.required((Class<?>) zzqr.class)).factory(zzqc.zzbil).build();
    private final zzqr zzbiz;

    private zzqb(zzqr zzqrVar) {
        this.zzbiz = zzqrVar;
    }

    public static synchronized zzqb zza(zzqf zzqfVar) {
        return (zzqb) zzqfVar.get(zzqb.class);
    }

    public final <T, S extends zzpy> void zza(zzpu<T, S> zzpuVar) {
        zzqp zzqpVarZzoc = zzpuVar.zzoc();
        if (zzqpVarZzoc != null) {
            this.zzbiz.zza(zzqpVarZzoc);
        }
    }

    public final <T, S extends zzpy> void zzb(zzpu<T, S> zzpuVar) {
        zzqp zzqpVarZzoc = zzpuVar.zzoc();
        if (zzqpVarZzoc != null) {
            this.zzbiz.zzd(zzqpVarZzoc);
        }
    }

    public final synchronized <TResult> Task<TResult> zza(final zzqp zzqpVar, final Callable<TResult> callable) {
        Preconditions.checkNotNull(callable, "Operation can not be null");
        Preconditions.checkNotNull(zzqpVar, "Model resource can not be null");
        zzbiy.d("MLTaskManager", "Execute task");
        this.zzbiz.zzb(zzqpVar);
        return zzpx.zzof().zza(new Callable(this, zzqpVar, callable) { // from class: com.google.android.gms.internal.firebase_ml.zzqa
            private final zzqb zzbiv;
            private final zzqp zzbiw;
            private final Callable zzbix;

            {
                this.zzbiv = this;
                this.zzbiw = zzqpVar;
                this.zzbix = callable;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.zzbiv.zzb(this.zzbiw, this.zzbix);
            }
        });
    }

    public final synchronized <T, S extends zzpy> Task<T> zza(final zzpu<T, S> zzpuVar, final S s) {
        final zzqp zzqpVarZzoc;
        Preconditions.checkNotNull(zzpuVar, "Operation can not be null");
        Preconditions.checkNotNull(s, "Input can not be null");
        zzbiy.d("MLTaskManager", "Execute task");
        zzqpVarZzoc = zzpuVar.zzoc();
        if (zzqpVarZzoc != null) {
            this.zzbiz.zzb(zzqpVarZzoc);
        }
        return zzpx.zzof().zza(new Callable(this, zzqpVarZzoc, zzpuVar, s) { // from class: com.google.android.gms.internal.firebase_ml.zzqd
            private final zzqb zzbiv;
            private final zzqp zzbiw;
            private final zzpu zzbjb;
            private final zzpy zzbjc;

            {
                this.zzbiv = this;
                this.zzbiw = zzqpVarZzoc;
                this.zzbjb = zzpuVar;
                this.zzbjc = s;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.zzbiv.zza(this.zzbiw, this.zzbjb, this.zzbjc);
            }
        });
    }

    final /* synthetic */ Object zza(zzqp zzqpVar, zzpu zzpuVar, zzpy zzpyVar) throws Exception {
        if (zzqpVar != null) {
            this.zzbiz.zzf(zzqpVar);
        }
        return zzpuVar.zza(zzpyVar);
    }

    final /* synthetic */ Object zzb(zzqp zzqpVar, Callable callable) throws Exception {
        this.zzbiz.zzf(zzqpVar);
        return callable.call();
    }

    static final /* synthetic */ zzqb zza(ComponentContainer componentContainer) {
        return new zzqb((zzqr) componentContainer.get(zzqr.class));
    }
}
