package com.google.android.gms.internal.firebase_ml;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
public class zzhg extends IOException {
    private final String content;
    private final int statusCode;
    private final transient zzgx zzack;
    private final String zznl;

    public zzhg(zzhd zzhdVar) {
        this(new zzhf(zzhdVar));
    }

    protected zzhg(zzhf zzhfVar) {
        super(zzhfVar.message);
        this.statusCode = zzhfVar.statusCode;
        this.zznl = zzhfVar.zznl;
        this.zzack = zzhfVar.zzack;
        this.content = zzhfVar.content;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public static StringBuilder zzc(zzhd zzhdVar) {
        StringBuilder sb = new StringBuilder();
        int statusCode = zzhdVar.getStatusCode();
        if (statusCode != 0) {
            sb.append(statusCode);
        }
        String statusMessage = zzhdVar.getStatusMessage();
        if (statusMessage != null) {
            if (statusCode != 0) {
                sb.append(' ');
            }
            sb.append(statusMessage);
        }
        return sb;
    }
}
