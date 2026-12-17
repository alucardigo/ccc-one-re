package com.google.android.gms.internal.firebase_ml;

import java.util.Arrays;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
public final class zzmd {
    private final String className;
    private final zzmg zzajx;
    private zzmg zzajy;
    private boolean zzajz;

    private zzmd(String str) {
        zzmg zzmgVar = new zzmg();
        this.zzajx = zzmgVar;
        this.zzajy = zzmgVar;
        this.zzajz = false;
        this.className = (String) zzml.checkNotNull(str);
    }

    public final zzmd zzh(String str, @NullableDecl Object obj) {
        return zzi(str, obj);
    }

    public final zzmd zza(String str, boolean z) {
        return zzi(str, String.valueOf(z));
    }

    public final zzmd zza(String str, float f) {
        return zzi(str, String.valueOf(f));
    }

    public final zzmd zzb(String str, int i) {
        return zzi(str, String.valueOf(i));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(32);
        sb.append(this.className);
        sb.append(AbstractJsonLexerKt.BEGIN_OBJ);
        zzmg zzmgVar = this.zzajx.zzaka;
        String str = "";
        while (zzmgVar != null) {
            Object obj = zzmgVar.value;
            sb.append(str);
            if (zzmgVar.name != null) {
                sb.append(zzmgVar.name);
                sb.append('=');
            }
            if (obj != null && obj.getClass().isArray()) {
                String strDeepToString = Arrays.deepToString(new Object[]{obj});
                sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
            } else {
                sb.append(obj);
            }
            zzmgVar = zzmgVar.zzaka;
            str = ", ";
        }
        sb.append(AbstractJsonLexerKt.END_OBJ);
        return sb.toString();
    }

    private final zzmd zzi(String str, @NullableDecl Object obj) {
        zzmg zzmgVar = new zzmg();
        this.zzajy.zzaka = zzmgVar;
        this.zzajy = zzmgVar;
        zzmgVar.value = obj;
        zzmgVar.name = (String) zzml.checkNotNull(str);
        return this;
    }
}
