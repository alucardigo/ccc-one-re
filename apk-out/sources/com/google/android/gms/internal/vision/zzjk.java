package com.google.android.gms.internal.vision;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
public final class zzjk extends RuntimeException {
    private final List<String> zzaao;

    public zzjk(zzic zzicVar) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        this.zzaao = null;
    }
}
