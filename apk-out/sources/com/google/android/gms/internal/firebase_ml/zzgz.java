package com.google.android.gms.internal.firebase_ml;

import io.ktor.http.ContentType;
import io.ktor.http.auth.HttpAuthHeader;
import java.nio.charset.Charset;
import java.util.Locale;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlinx.io.files.FileSystemKt;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
public final class zzgz {
    private static final Pattern zzabx = Pattern.compile("[\\w!#$&.+\\-\\^_]+|[*]");
    private static final Pattern zzaby = Pattern.compile("[\\p{ASCII}&&[^\\p{Cntrl} ;/=\\[\\]\\(\\)\\<\\>\\@\\,\\:\\\"\\?\\=]]+");
    private static final Pattern zzabz;
    private static final Pattern zzaca;
    private String type;
    private String zzacb;
    private final SortedMap<String, String> zzacc = new TreeMap();
    private String zzacd;

    public zzgz(String str) {
        this.type = ContentType.Application.TYPE;
        this.zzacb = "octet-stream";
        Matcher matcher = zzabz.matcher(str);
        zzml.checkArgument(matcher.matches(), "Type must be in the 'maintype/subtype; parameter=value' format");
        String strGroup = matcher.group(1);
        Pattern pattern = zzabx;
        zzml.checkArgument(pattern.matcher(strGroup).matches(), "Type contains reserved characters");
        this.type = strGroup;
        this.zzacd = null;
        String strGroup2 = matcher.group(2);
        zzml.checkArgument(pattern.matcher(strGroup2).matches(), "Subtype contains reserved characters");
        this.zzacb = strGroup2;
        this.zzacd = null;
        String strGroup3 = matcher.group(3);
        if (strGroup3 != null) {
            Matcher matcher2 = zzaca.matcher(strGroup3);
            while (matcher2.find()) {
                String strGroup4 = matcher2.group(1);
                String strGroup5 = matcher2.group(3);
                if (strGroup5 == null) {
                    strGroup5 = matcher2.group(2);
                }
                zza(strGroup4, strGroup5);
            }
        }
    }

    private final zzgz zza(String str, String str2) {
        if (str2 == null) {
            this.zzacd = null;
            this.zzacc.remove(str.toLowerCase(Locale.US));
            return this;
        }
        zzml.checkArgument(zzaby.matcher(str).matches(), "Name contains reserved characters");
        this.zzacd = null;
        this.zzacc.put(str.toLowerCase(Locale.US), str2);
        return this;
    }

    static boolean zzae(String str) {
        return zzaby.matcher(str).matches();
    }

    public final String zzft() {
        String str = this.zzacd;
        if (str != null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.type);
        sb.append(FileSystemKt.UnixPathSeparator);
        sb.append(this.zzacb);
        SortedMap<String, String> sortedMap = this.zzacc;
        if (sortedMap != null) {
            for (Map.Entry<String, String> entry : sortedMap.entrySet()) {
                String value = entry.getValue();
                sb.append("; ");
                sb.append(entry.getKey());
                sb.append("=");
                if (!zzae(value)) {
                    String strReplace = value.replace("\\", "\\\\").replace("\"", "\\\"");
                    StringBuilder sb2 = new StringBuilder(String.valueOf(strReplace).length() + 2);
                    sb2.append("\"");
                    sb2.append(strReplace);
                    sb2.append("\"");
                    value = sb2.toString();
                }
                sb.append(value);
            }
        }
        String string = sb.toString();
        this.zzacd = string;
        return string;
    }

    public final String toString() {
        return zzft();
    }

    private final boolean zza(zzgz zzgzVar) {
        return zzgzVar != null && this.type.equalsIgnoreCase(zzgzVar.type) && this.zzacb.equalsIgnoreCase(zzgzVar.zzacb);
    }

    public static boolean zzb(String str, String str2) {
        return str2 != null && new zzgz(str).zza(new zzgz(str2));
    }

    public final zzgz zza(Charset charset) {
        zza(HttpAuthHeader.Parameters.Charset, charset == null ? null : charset.name());
        return this;
    }

    public final Charset zzfu() {
        String str = this.zzacc.get(HttpAuthHeader.Parameters.Charset.toLowerCase(Locale.US));
        if (str == null) {
            return null;
        }
        return Charset.forName(str);
    }

    public final int hashCode() {
        return zzft().hashCode();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzgz)) {
            return false;
        }
        zzgz zzgzVar = (zzgz) obj;
        return zza(zzgzVar) && this.zzacc.equals(zzgzVar.zzacc);
    }

    static {
        StringBuilder sb = new StringBuilder(37);
        sb.append("\\s*([^\\s/=;\"]+)/([^\\s/=;\"]+)\\s*(;.*)?");
        zzabz = Pattern.compile(sb.toString(), 32);
        StringBuilder sb2 = new StringBuilder(18);
        sb2.append("\"([^\"]*)\"|[^\\s;\"]*");
        String string = sb2.toString();
        StringBuilder sb3 = new StringBuilder(22 + String.valueOf(string).length());
        sb3.append("\\s*;\\s*([^\\s/=;\"]+)=(");
        sb3.append(string);
        sb3.append(")");
        zzaca = Pattern.compile(sb3.toString());
    }
}
