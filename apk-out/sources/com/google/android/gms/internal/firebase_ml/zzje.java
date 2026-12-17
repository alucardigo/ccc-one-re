package com.google.android.gms.internal.firebase_ml;

import j$.util.DesugarTimeZone;
import java.io.Serializable;
import java.util.Arrays;
import java.util.GregorianCalendar;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
public final class zzje implements Serializable {
    private static final TimeZone GMT = DesugarTimeZone.getTimeZone("GMT");
    private static final Pattern zzahq = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})([Tt](\\d{2}):(\\d{2}):(\\d{2})(\\.\\d+)?)?([Zz]|([+-])(\\d{2}):(\\d{2}))?");
    private final long value;
    private final boolean zzahr;
    private final int zzahs;

    public zzje(long j) {
        this(false, 0L, null);
    }

    private zzje(boolean z, long j, Integer num) {
        int offset;
        this.zzahr = z;
        this.value = j;
        if (z) {
            offset = 0;
        } else {
            offset = num == null ? TimeZone.getDefault().getOffset(j) / 60000 : num.intValue();
        }
        this.zzahs = offset;
    }

    public final String zzid() {
        StringBuilder sb = new StringBuilder();
        GregorianCalendar gregorianCalendar = new GregorianCalendar(GMT);
        gregorianCalendar.setTimeInMillis(this.value + (((long) this.zzahs) * 60000));
        zza(sb, gregorianCalendar.get(1), 4);
        sb.append('-');
        zza(sb, gregorianCalendar.get(2) + 1, 2);
        sb.append('-');
        zza(sb, gregorianCalendar.get(5), 2);
        if (!this.zzahr) {
            sb.append('T');
            zza(sb, gregorianCalendar.get(11), 2);
            sb.append(AbstractJsonLexerKt.COLON);
            zza(sb, gregorianCalendar.get(12), 2);
            sb.append(AbstractJsonLexerKt.COLON);
            zza(sb, gregorianCalendar.get(13), 2);
            if (gregorianCalendar.isSet(14)) {
                sb.append('.');
                zza(sb, gregorianCalendar.get(14), 3);
            }
            int i = this.zzahs;
            if (i == 0) {
                sb.append('Z');
            } else {
                if (i > 0) {
                    sb.append('+');
                } else {
                    sb.append('-');
                    i = -i;
                }
                zza(sb, i / 60, 2);
                sb.append(AbstractJsonLexerKt.COLON);
                zza(sb, i % 60, 2);
            }
        }
        return sb.toString();
    }

    public final String toString() {
        return zzid();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzje)) {
            return false;
        }
        zzje zzjeVar = (zzje) obj;
        return this.zzahr == zzjeVar.zzahr && this.value == zzjeVar.value && this.zzahs == zzjeVar.zzahs;
    }

    public final int hashCode() {
        return Arrays.hashCode(new long[]{this.value, this.zzahr ? 1L : 0L, this.zzahs});
    }

    public static zzje zzap(String str) throws NumberFormatException {
        int i;
        int i2;
        int i3;
        int i4;
        Integer numValueOf;
        int i5;
        Matcher matcher = zzahq.matcher(str);
        if (!matcher.matches()) {
            String strValueOf = String.valueOf(str);
            throw new NumberFormatException(strValueOf.length() != 0 ? "Invalid date/time format: ".concat(strValueOf) : new String("Invalid date/time format: "));
        }
        int i6 = Integer.parseInt(matcher.group(1));
        int i7 = Integer.parseInt(matcher.group(2)) - 1;
        int i8 = Integer.parseInt(matcher.group(3));
        boolean z = matcher.group(4) != null;
        String strGroup = matcher.group(9);
        boolean z2 = strGroup != null;
        if (z2 && !z) {
            String strValueOf2 = String.valueOf(str);
            throw new NumberFormatException(strValueOf2.length() != 0 ? "Invalid date/time format, cannot specify time zone shift without specifying time: ".concat(strValueOf2) : new String("Invalid date/time format, cannot specify time zone shift without specifying time: "));
        }
        if (z) {
            int i9 = Integer.parseInt(matcher.group(5));
            i3 = Integer.parseInt(matcher.group(6));
            i4 = Integer.parseInt(matcher.group(7));
            if (matcher.group(8) != null) {
                i = (int) (((double) Integer.parseInt(matcher.group(8).substring(1))) / Math.pow(10.0d, matcher.group(8).substring(1).length() - 3));
            } else {
                i = 0;
            }
            i2 = i9;
        } else {
            z = z;
            i = 0;
            i2 = 0;
            i3 = 0;
            i4 = 0;
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar(GMT);
        gregorianCalendar.set(i6, i7, i8, i2, i3, i4);
        gregorianCalendar.set(14, i);
        long timeInMillis = gregorianCalendar.getTimeInMillis();
        if (z && z2) {
            if (Character.toUpperCase(strGroup.charAt(0)) == 'Z') {
                i5 = 0;
            } else {
                int i10 = (Integer.parseInt(matcher.group(11)) * 60) + Integer.parseInt(matcher.group(12));
                i5 = matcher.group(10).charAt(0) == '-' ? -i10 : i10;
                timeInMillis -= ((long) i5) * 60000;
            }
            numValueOf = Integer.valueOf(i5);
        } else {
            numValueOf = null;
        }
        return new zzje(!z, timeInMillis, numValueOf);
    }

    private static void zza(StringBuilder sb, int i, int i2) {
        if (i < 0) {
            sb.append('-');
            i = -i;
        }
        int i3 = i;
        while (i3 > 0) {
            i3 /= 10;
            i2--;
        }
        for (int i4 = 0; i4 < i2; i4++) {
            sb.append('0');
        }
        if (i != 0) {
            sb.append(i);
        }
    }
}
