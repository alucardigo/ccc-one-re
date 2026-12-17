package com.google.android.gms.internal.firebase_ml;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
/* JADX INFO: loaded from: classes7.dex */
public class zzge {
    private static final Logger logger = Logger.getLogger(zzge.class.getName());
    private final zzhb zzaam;
    private final zzgj zzaan;
    private final String zzaao;
    private final String zzaap;
    private final String zzaaq;
    private final String zzaar;
    private final zzjm zzaas;
    private final boolean zzaat;
    private final boolean zzaau;

    protected zzge(zza zzaVar) {
        this.zzaan = zzaVar.zzaan;
        this.zzaao = zzh(zzaVar.zzaao);
        this.zzaap = zzi(zzaVar.zzaap);
        this.zzaaq = zzaVar.zzaaq;
        if (zzms.zzbc(zzaVar.zzaar)) {
            logger.logp(Level.WARNING, "com.google.api.client.googleapis.services.AbstractGoogleClient", "<init>", "Application name is not set. Call Builder#setApplicationName.");
        }
        this.zzaar = zzaVar.zzaar;
        this.zzaam = zzaVar.zzabg == null ? zzaVar.zzabf.zza(null) : zzaVar.zzabf.zza(zzaVar.zzabg);
        this.zzaas = zzaVar.zzaas;
        this.zzaat = false;
        this.zzaau = false;
    }

    /* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
    public static abstract class zza {
        zzgj zzaan;
        String zzaao;
        String zzaap;
        String zzaaq;
        String zzaar;
        final zzjm zzaas;
        final zzhh zzabf;
        zzhe zzabg;

        protected zza(zzhh zzhhVar, String str, String str2, zzjm zzjmVar, zzhe zzheVar) {
            this.zzabf = (zzhh) zzml.checkNotNull(zzhhVar);
            this.zzaas = zzjmVar;
            zzj(str);
            zzk(str2);
            this.zzabg = zzheVar;
        }

        public zza zzj(String str) {
            this.zzaao = zzge.zzh(str);
            return this;
        }

        public zza zzk(String str) {
            this.zzaap = zzge.zzi(str);
            return this;
        }

        public zza zzl(String str) {
            this.zzaaq = str;
            return this;
        }

        public zza zza(zzgj zzgjVar) {
            this.zzaan = zzgjVar;
            return this;
        }

        public zza zzm(String str) {
            this.zzaar = str;
            return this;
        }
    }

    public final String zzff() {
        String strValueOf = String.valueOf(this.zzaao);
        String strValueOf2 = String.valueOf(this.zzaap);
        return strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf);
    }

    public final String zzfg() {
        return this.zzaar;
    }

    public final zzhb zzfh() {
        return this.zzaam;
    }

    public zzjm zzfi() {
        return this.zzaas;
    }

    protected void zza(zzgg<?> zzggVar) throws IOException {
        zzgj zzgjVar = this.zzaan;
        if (zzgjVar != null) {
            zzgjVar.zza(zzggVar);
        }
    }

    static String zzh(String str) {
        zzml.checkNotNull(str, "root URL cannot be null.");
        return !str.endsWith("/") ? String.valueOf(str).concat("/") : str;
    }

    static String zzi(String str) {
        zzml.checkNotNull(str, "service path cannot be null");
        if (str.length() == 1) {
            zzml.checkArgument("/".equals(str), "service path must equal \"/\" if it is of length 1.");
            return "";
        }
        if (str.length() <= 0) {
            return str;
        }
        if (!str.endsWith("/")) {
            str = String.valueOf(str).concat("/");
        }
        return str.startsWith("/") ? str.substring(1) : str;
    }
}
