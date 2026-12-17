package com.google.android.gms.internal.vision;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.util.Log;
import com.cccis.framework.core.common.strings.MaskFormatter;
import java.util.concurrent.atomic.AtomicInteger;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class zzbe<T> {
    private static Context zze = null;
    private static boolean zzga = false;
    private static zzcu<zzcn<zzba>> zzgb;
    private final String name;
    private final zzbk zzgc;
    private final T zzgd;
    private volatile int zzgf;
    private volatile T zzgg;
    private static final Object zzfz = new Object();
    private static final AtomicInteger zzge = new AtomicInteger();

    public static void init(Context context) {
        synchronized (zzfz) {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            if (zze != context) {
                zzaq.zzx();
                zzbj.zzx();
                zzav.zzaa();
                zzge.incrementAndGet();
                zze = context;
                zzgb = zzcx.zza(zzbd.zzfy);
            }
        }
    }

    abstract T zza(Object obj);

    public static void maybeInit(Context context) {
        synchronized (zzfz) {
            if (zze == null) {
                init(context);
            }
        }
    }

    static void zzab() {
        zzge.incrementAndGet();
    }

    private zzbe(zzbk zzbkVar, String str, T t) {
        this.zzgf = -1;
        if (zzbkVar.zzgl == null && zzbkVar.zzgm == null) {
            throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
        }
        if (zzbkVar.zzgl != null && zzbkVar.zzgm != null) {
            throw new IllegalArgumentException("Must pass one of SharedPreferences file name or ContentProvider URI");
        }
        this.zzgc = zzbkVar;
        this.name = str;
        this.zzgd = t;
    }

    private final String zze(String str) {
        if (str != null && str.isEmpty()) {
            return this.name;
        }
        String strValueOf = String.valueOf(str);
        String strValueOf2 = String.valueOf(this.name);
        return strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf);
    }

    public final String zzac() {
        return zze(this.zzgc.zzgo);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0035 A[Catch: all -> 0x0075, TryCatch #0 {, blocks: (B:5:0x000b, B:7:0x000f, B:9:0x0013, B:11:0x0019, B:24:0x0037, B:26:0x0045, B:28:0x005f, B:29:0x0062, B:30:0x0066, B:14:0x0020, B:23:0x0035, B:17:0x0027, B:20:0x002e, B:31:0x006b, B:32:0x0072, B:33:0x0073), top: B:40:0x000b }] */
    public final T get() {
        T tZzad;
        int i = zzge.get();
        if (this.zzgf < i) {
            synchronized (this) {
                if (this.zzgf < i) {
                    if (zze == null) {
                        throw new IllegalStateException("Must call PhenotypeFlag.init() first");
                    }
                    if (this.zzgc.zzgq) {
                        tZzad = zzae();
                        if (tZzad == null && (tZzad = zzad()) == null) {
                            tZzad = this.zzgd;
                        }
                    } else {
                        tZzad = zzad();
                        if (tZzad == null && (tZzad = zzae()) == null) {
                            tZzad = this.zzgd;
                        }
                    }
                    zzcn<zzba> zzcnVar = zzgb.get();
                    if (zzcnVar.isPresent()) {
                        String strZza = zzcnVar.get().zza(this.zzgc.zzgm, this.zzgc.zzgl, this.zzgc.zzgo, this.name);
                        tZzad = strZza == null ? this.zzgd : zza(strZza);
                    }
                    this.zzgg = tZzad;
                    this.zzgf = i;
                }
            }
        }
        return this.zzgg;
    }

    @Nullable
    private final T zzad() {
        zzau zzauVarZzb;
        Object objZzb;
        String str;
        if (this.zzgc.zzgr || (str = (String) zzav.zze(zze).zzb("gms:phenotype:phenotype_flag:debug_bypass_phenotype")) == null || !zzal.zzev.matcher(str).matches()) {
            Uri uri = this.zzgc.zzgm;
            zzbk zzbkVar = this.zzgc;
            if (uri != null) {
                if (!zzbc.zza(zze, zzbkVar.zzgm)) {
                    zzauVarZzb = null;
                } else if (this.zzgc.zzgs) {
                    ContentResolver contentResolver = zze.getContentResolver();
                    String lastPathSegment = this.zzgc.zzgm.getLastPathSegment();
                    String packageName = zze.getPackageName();
                    StringBuilder sb = new StringBuilder(String.valueOf(lastPathSegment).length() + 1 + String.valueOf(packageName).length());
                    sb.append(lastPathSegment);
                    sb.append(MaskFormatter.MaskEntities.DigitMask);
                    sb.append(packageName);
                    zzauVarZzb = zzaq.zza(contentResolver, zzbb.getContentProviderUri(sb.toString()));
                } else {
                    zzauVarZzb = zzaq.zza(zze.getContentResolver(), this.zzgc.zzgm);
                }
            } else {
                zzauVarZzb = zzbj.zzb(zze, zzbkVar.zzgl);
            }
            if (zzauVarZzb != null && (objZzb = zzauVarZzb.zzb(zzac())) != null) {
                return zza(objZzb);
            }
        } else if (Log.isLoggable("PhenotypeFlag", 3)) {
            String strValueOf = String.valueOf(zzac());
            Log.d("PhenotypeFlag", strValueOf.length() != 0 ? "Bypass reading Phenotype values for flag: ".concat(strValueOf) : new String("Bypass reading Phenotype values for flag: "));
        }
        return null;
    }

    @Nullable
    private final T zzae() {
        if (!this.zzgc.zzgp && (this.zzgc.zzgt == null || this.zzgc.zzgt.apply(zze).booleanValue())) {
            Object objZzb = zzav.zze(zze).zzb(this.zzgc.zzgp ? null : zze(this.zzgc.zzgn));
            if (objZzb != null) {
                return zza(objZzb);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static zzbe<Long> zza(zzbk zzbkVar, String str, long j) {
        return new zzbg(zzbkVar, str, Long.valueOf(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static zzbe<Boolean> zza(zzbk zzbkVar, String str, boolean z) {
        return new zzbf(zzbkVar, str, Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T> zzbe<T> zza(zzbk zzbkVar, String str, T t, zzbh<T> zzbhVar) {
        return new zzbi(zzbkVar, str, t, zzbhVar);
    }

    static final /* synthetic */ zzcn zzaf() {
        new zzaz();
        return zzaz.zzf(zze);
    }

    /* synthetic */ zzbe(zzbk zzbkVar, String str, Object obj, zzbg zzbgVar) {
        this(zzbkVar, str, obj);
    }
}
