package com.google.android.gms.analytics;

import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.gtm.zzav;
import com.google.android.gms.internal.gtm.zzbi;
import com.google.android.gms.internal.gtm.zzbt;
import com.google.android.gms.internal.gtm.zzbx;
import com.google.android.gms.internal.gtm.zzex;
import com.google.android.gms.internal.gtm.zzfs;
import java.util.HashMap;
import java.util.Map;
import org.hildan.krossbow.stomp.headers.HeaderNames;

/* JADX INFO: compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
/* JADX INFO: loaded from: classes7.dex */
final class zzu implements Runnable {
    final /* synthetic */ Map zza;
    final /* synthetic */ boolean zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ boolean zze;
    final /* synthetic */ boolean zzf;
    final /* synthetic */ String zzg;
    final /* synthetic */ Tracker zzh;

    zzu(Tracker tracker, Map map, boolean z, String str, long j, boolean z2, boolean z3, String str2) {
        this.zzh = tracker;
        this.zza = map;
        this.zzb = z;
        this.zzc = str;
        this.zzd = j;
        this.zze = z2;
        this.zzf = z3;
        this.zzg = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        double d;
        if (this.zzh.zze.zzf()) {
            this.zza.put("sc", "start");
        }
        Map map = this.zza;
        GoogleAnalytics googleAnalyticsZzp = this.zzh.zzp();
        Preconditions.checkNotMainThread("getClientId can not be called from the main thread");
        String strZzb = googleAnalyticsZzp.zzb().zzi().zzb();
        if (strZzb != null && TextUtils.isEmpty((CharSequence) map.get("cid"))) {
            map.put("cid", strZzb);
        }
        String str = (String) this.zza.get("sf");
        if (str != null) {
            try {
                d = Double.parseDouble(str);
            } catch (NumberFormatException unused) {
                d = 100.0d;
            }
            if (zzfs.zzj(d, (String) this.zza.get("cid"))) {
                this.zzh.zzG("Sampling enabled. Hit sampled out. sample rate", Double.valueOf(d));
                return;
            }
        }
        zzbi zzbiVarZzr = this.zzh.zzr();
        boolean z = this.zzb;
        Map map2 = this.zza;
        if (z) {
            boolean zZzb = zzbiVarZzr.zzb();
            if (!map2.containsKey("ate")) {
                map2.put("ate", true != zZzb ? "0" : "1");
            }
            zzfs.zzg(this.zza, "adid", zzbiVarZzr.zza());
        } else {
            map2.remove("ate");
            this.zza.remove("adid");
        }
        zzav zzavVarZza = this.zzh.zzu().zza();
        zzfs.zzg(this.zza, "an", zzavVarZza.zzf());
        zzfs.zzg(this.zza, "av", zzavVarZza.zzg());
        zzfs.zzg(this.zza, "aid", zzavVarZza.zzd());
        zzfs.zzg(this.zza, "aiid", zzavVarZza.zze());
        this.zza.put("v", "1");
        this.zza.put("_v", zzbt.zzb);
        zzfs.zzg(this.zza, "ul", this.zzh.zzx().zza().zzd());
        zzfs.zzg(this.zza, "sr", this.zzh.zzx().zzb());
        if (!this.zzc.equals(HeaderNames.TRANSACTION) && !this.zzc.equals("item") && !this.zzh.zzd.zza()) {
            this.zzh.zzz().zzc(this.zza, "Too many hits sent too quickly, rate limiting invoked");
            return;
        }
        long jZza = zzfs.zza((String) this.zza.get("ht"));
        if (jZza == 0) {
            jZza = this.zzd;
        }
        long j = jZza;
        if (this.zze) {
            this.zzh.zzz().zzN("Dry run enabled. Would have sent hit", new zzex(this.zzh, this.zza, j, this.zzf));
            return;
        }
        String str2 = (String) this.zza.get("cid");
        HashMap map3 = new HashMap();
        zzfs.zzh(map3, "uid", this.zza);
        zzfs.zzh(map3, "an", this.zza);
        zzfs.zzh(map3, "aid", this.zza);
        zzfs.zzh(map3, "av", this.zza);
        zzfs.zzh(map3, "aiid", this.zza);
        Preconditions.checkNotNull(str2);
        this.zza.put("_s", String.valueOf(this.zzh.zzs().zza(new zzbx(0L, str2, this.zzg, !TextUtils.isEmpty((CharSequence) this.zza.get("adid")), 0L, map3))));
        this.zzh.zzs().zzh(new zzex(this.zzh, this.zza, j, this.zzf));
    }
}
