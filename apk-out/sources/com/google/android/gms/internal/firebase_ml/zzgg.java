package com.google.android.gms.internal.firebase_ml;

import com.google.firebase.perf.FirebasePerformance;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
/* JADX INFO: loaded from: classes7.dex */
public class zzgg<T> extends zzjf {
    private final zzge zzaaw;
    private final String zzaax;
    private final String zzaay;
    private final zzgt zzaaz;
    private zzgx zzabb;
    private String zzabd;
    private Class<T> zzabe;
    private zzgx zzaba = new zzgx();
    private int zzabc = -1;

    protected zzgg(zzge zzgeVar, String str, String str2, zzgt zzgtVar, Class<T> cls) {
        this.zzabe = (Class) zzml.checkNotNull(cls);
        this.zzaaw = (zzge) zzml.checkNotNull(zzgeVar);
        this.zzaax = (String) zzml.checkNotNull(str);
        this.zzaay = (String) zzml.checkNotNull(str2);
        this.zzaaz = zzgtVar;
        String strZzfg = zzgeVar.zzfg();
        zzgx zzgxVar = this.zzaba;
        if (strZzfg != null) {
            StringBuilder sb = new StringBuilder(String.valueOf(strZzfg).length() + 23);
            sb.append(strZzfg);
            sb.append(" Google-API-Java-Client");
            zzgxVar.zzad(sb.toString());
        } else {
            zzgxVar.zzad("Google-API-Java-Client");
        }
    }

    public zzge zzfk() {
        return this.zzaaw;
    }

    public final zzgx zzfl() {
        return this.zzaba;
    }

    protected IOException zza(zzhd zzhdVar) {
        return new zzhg(zzhdVar);
    }

    public final T zzfm() throws IOException {
        zzml.checkArgument(true);
        zzml.checkArgument(true);
        zzhc zzhcVarZza = zzfk().zzfh().zza(this.zzaax, new zzgu(zzhm.zza(this.zzaaw.zzff(), this.zzaay, (Object) this, true)), this.zzaaz);
        new zzgb().zzb(zzhcVarZza);
        zzhcVarZza.zza(zzfk().zzfi());
        if (this.zzaaz == null && (this.zzaax.equals("POST") || this.zzaax.equals(FirebasePerformance.HttpMethod.PUT) || this.zzaax.equals(FirebasePerformance.HttpMethod.PATCH))) {
            zzhcVarZza.zza(new zzgp());
        }
        zzhcVarZza.zzga().putAll(this.zzaba);
        zzhcVarZza.zza(new zzgs());
        zzhcVarZza.zza(new zzgi(this, zzhcVarZza.zzgc(), zzhcVarZza));
        zzhd zzhdVarZzgf = zzhcVarZza.zzgf();
        this.zzabb = zzhdVarZzgf.zzga();
        this.zzabc = zzhdVarZzgf.getStatusCode();
        this.zzabd = zzhdVarZzgf.getStatusMessage();
        return (T) zzhdVarZzgf.zza(this.zzabe);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzjf
    /* JADX INFO: renamed from: zzc, reason: merged with bridge method [inline-methods] */
    public zzgg<T> zzb(String str, Object obj) {
        return (zzgg) super.zzb(str, obj);
    }
}
