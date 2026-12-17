package com.google.android.gms.internal.firebase_ml;

import android.content.Context;
import android.content.res.Resources;
import android.os.SystemClock;
import androidx.core.os.ConfigurationCompat;
import androidx.core.os.LocaleListCompat;
import com.google.android.gms.common.internal.GmsLogger;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseApp;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.Dependency;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
public final class zzqg {
    private static List<String> zzbje;
    private final String zzbjf;
    private final String zzbjg;
    private final String zzbjh;
    private final String zzbji;
    private final String zzbjj;
    private final zzb zzbjk;
    private final zzqu zzbjl;
    private final Task<String> zzbjm;
    private final Task<String> zzbjn;
    private final Map<zzod, Long> zzbjo;
    private final Map<zzod, Object> zzbjp;
    private final int zzbjs;
    private static final GmsLogger zzbin = new GmsLogger("MlStatsLogger", "");
    private static boolean zzbjq = false;
    private static boolean zzbjr = false;
    public static final Component<?> zzbjt = Component.builder(zza.class).add(Dependency.required((Class<?>) zzqf.class)).add(Dependency.required((Class<?>) Context.class)).add(Dependency.required((Class<?>) zzqu.class)).add(Dependency.required((Class<?>) zzb.class)).factory(zzqk.zzbil).build();

    /* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
    public interface zzb {
        void zza(zzns.zzad zzadVar);
    }

    private zzqg(zzqf zzqfVar, Context context, zzqu zzquVar, zzb zzbVar, int i) {
        String projectId;
        String gcmSenderId;
        String apiKey;
        this.zzbjo = new HashMap();
        this.zzbjp = new HashMap();
        this.zzbjs = i;
        FirebaseApp firebaseAppZzoh = zzqfVar.zzoh();
        String str = "";
        this.zzbjh = (firebaseAppZzoh == null || (projectId = firebaseAppZzoh.getOptions().getProjectId()) == null) ? "" : projectId;
        FirebaseApp firebaseAppZzoh2 = zzqfVar.zzoh();
        this.zzbji = (firebaseAppZzoh2 == null || (gcmSenderId = firebaseAppZzoh2.getOptions().getGcmSenderId()) == null) ? "" : gcmSenderId;
        FirebaseApp firebaseAppZzoh3 = zzqfVar.zzoh();
        if (firebaseAppZzoh3 != null && (apiKey = firebaseAppZzoh3.getOptions().getApiKey()) != null) {
            str = apiKey;
        }
        this.zzbjj = str;
        this.zzbjf = context.getPackageName();
        this.zzbjg = zzpt.zzb(context);
        this.zzbjl = zzquVar;
        this.zzbjk = zzbVar;
        this.zzbjm = zzpx.zzof().zza(zzqj.zzbjx);
        zzpx zzpxVarZzof = zzpx.zzof();
        zzquVar.getClass();
        this.zzbjn = zzpxVarZzof.zza(zzqi.zza(zzquVar));
    }

    /* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
    public static class zza extends zzps<Integer, zzqg> {
        private final zzb zzbjk;
        private final zzqu zzbjl;
        private final zzqf zzbkb;
        private final Context zzbkc;

        private zza(zzqf zzqfVar, Context context, zzqu zzquVar, zzb zzbVar) {
            this.zzbkb = zzqfVar;
            this.zzbkc = context;
            this.zzbjl = zzquVar;
            this.zzbjk = zzbVar;
        }

        @Override // com.google.android.gms.internal.firebase_ml.zzps
        protected final /* synthetic */ zzqg create(Integer num) {
            return new zzqg(this.zzbkb, this.zzbkc, this.zzbjl, this.zzbjk, num.intValue());
        }
    }

    public static zzqg zza(zzqf zzqfVar, int i) {
        Preconditions.checkNotNull(zzqfVar);
        return ((zza) zzqfVar.get(zza.class)).get(Integer.valueOf(i));
    }

    public final void zza(final zzns.zzad.zza zzaVar, final zzod zzodVar) {
        zzpx.zzoe().execute(new Runnable(this, zzaVar, zzodVar) { // from class: com.google.android.gms.internal.firebase_ml.zzql
            private final zzqg zzbjy;
            private final zzns.zzad.zza zzbjz;
            private final zzod zzbka;

            {
                this.zzbjy = this;
                this.zzbjz = zzaVar;
                this.zzbka = zzodVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.zzbjy.zzb(this.zzbjz, this.zzbka);
            }
        });
    }

    public final void zza(zzqo zzqoVar, zzod zzodVar) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (zzfz()) {
            if (this.zzbjo.get(zzodVar) != null) {
                long jLongValue = jElapsedRealtime - this.zzbjo.get(zzodVar).longValue();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                if (jLongValue <= 30000) {
                    return;
                }
            }
            this.zzbjo.put(zzodVar, Long.valueOf(jElapsedRealtime));
            zza(zzqoVar.zzok(), zzodVar);
        }
    }

    public final <K> void zza(K k, long j, zzod zzodVar, zzqm<K> zzqmVar) {
        zzfz();
    }

    private final boolean zzfz() {
        int i = this.zzbjs;
        if (i == 1) {
            return this.zzbjl.zzop();
        }
        if (i != 2) {
            return i == 3 || i == 4 || i == 5;
        }
        return this.zzbjl.zzoq();
    }

    private static synchronized List<String> zzoi() {
        List<String> list = zzbje;
        if (list != null) {
            return list;
        }
        LocaleListCompat locales = ConfigurationCompat.getLocales(Resources.getSystem().getConfiguration());
        zzbje = new ArrayList(locales.size());
        for (int i = 0; i < locales.size(); i++) {
            zzbje.add(zzpt.zza(locales.get(i)));
        }
        return zzbje;
    }

    final /* synthetic */ void zzb(zzns.zzad.zza zzaVar, zzod zzodVar) {
        String version;
        if (!zzfz()) {
            zzbin.d("MlStatsLogger", "Logging is disabled.");
            return;
        }
        String strZznx = zzaVar.zzlz().zznx();
        if ("NA".equals(strZznx) || "".equals(strZznx)) {
            strZznx = "NA";
        }
        zzns.zzbc.zza zzaVarZzx = zzns.zzbc.zzny().zzbp(this.zzbjf).zzbq(this.zzbjg).zzbr(this.zzbjh).zzbu(this.zzbji).zzbv(this.zzbjj).zzbt(strZznx).zzx(zzoi());
        if (this.zzbjm.isSuccessful()) {
            version = this.zzbjm.getResult();
        } else {
            version = zzpv.zzod().getVersion("firebase-ml-common");
        }
        zzaVar.zza(zzodVar).zza(zzaVarZzx.zzbs(version));
        try {
            this.zzbjk.zza((zzns.zzad) ((zzwz) zzaVar.zzvb()));
        } catch (RuntimeException e) {
            zzbin.e("MlStatsLogger", "Exception thrown from the logging side", e);
        }
    }

    static final /* synthetic */ zza zzc(ComponentContainer componentContainer) {
        return new zza((zzqf) componentContainer.get(zzqf.class), (Context) componentContainer.get(Context.class), (zzqu) componentContainer.get(zzqu.class), (zzb) componentContainer.get(zzb.class));
    }
}
