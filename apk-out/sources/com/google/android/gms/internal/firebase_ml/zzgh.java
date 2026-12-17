package com.google.android.gms.internal.firebase_ml;

import io.ktor.sse.ServerSentEventKt;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
/* JADX INFO: loaded from: classes7.dex */
final class zzgh {
    private static final zzgh zzabh = new zzgh();
    private final String zzabi;

    /* JADX WARN: Illegal instructions before constructor call */
    zzgh() {
        String property = System.getProperty("java.version");
        this(property.startsWith("9") ? "9.0.0" : zzp(property), zzmt.OS_NAME.value(), zzmt.OS_VERSION.value(), zzgc.VERSION);
    }

    private zzgh(String str, String str2, String str3, String str4) {
        StringBuilder sb = new StringBuilder("java/");
        sb.append(zzp(str));
        sb.append(" http-google-%s/");
        sb.append(zzp(str4));
        if (str2 != null && str3 != null) {
            sb.append(ServerSentEventKt.SPACE);
            sb.append(zzo(str2));
            sb.append("/");
            sb.append(zzp(str3));
        }
        this.zzabi = sb.toString();
    }

    final String zzn(String str) {
        return String.format(this.zzabi, zzo(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static zzgh zzfn() {
        return zzabh;
    }

    private static String zzo(String str) {
        return str.toLowerCase().replaceAll("[^\\w\\d\\-]", "-");
    }

    private static String zzp(String str) {
        if (str == null) {
            return null;
        }
        Matcher matcher = Pattern.compile("(\\d+\\.\\d+\\.\\d+).*").matcher(str);
        return matcher.find() ? matcher.group(1) : str;
    }
}
