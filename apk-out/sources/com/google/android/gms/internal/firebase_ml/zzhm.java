package com.google.android.gms.internal.firebase_ml;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.ListIterator;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
public final class zzhm {
    static final Map<Character, zzhl> zzadx = new HashMap();

    private static Map<String, Object> zzb(Object obj) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, Object> entry : zzix.zzf(obj).entrySet()) {
            Object value = entry.getValue();
            if (value != null && !zzix.isNull(value)) {
                linkedHashMap.put(entry.getKey(), value);
            }
        }
        return linkedHashMap;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0069  */
    /* JADX WARN: Code duplicated, block: B:23:0x007b  */
    /* JADX WARN: Code duplicated, block: B:25:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:29:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:31:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:32:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:35:0x00de  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:40:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:43:0x0100  */
    /* JADX WARN: Code duplicated, block: B:44:0x0108  */
    /* JADX WARN: Code duplicated, block: B:84:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:90:0x0072 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x00ea A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x00ba A[SYNTHETIC] */
    public static String zza(String str, String str2, Object obj, boolean z) {
        String strConcat;
        Map<String, Object> mapZzb;
        StringBuilder sb;
        int length;
        int i;
        int iIndexOf;
        zzhl zzhlVar;
        ListIterator<String> listIterator;
        boolean z2;
        boolean zEndsWith;
        int iZzgq;
        int length2;
        String strSubstring;
        Object objRemove;
        Object objZza;
        String strZzgo;
        if (str2.startsWith("/")) {
            zzgu zzguVar = new zzgu(str);
            zzguVar.zzu(null);
            String strValueOf = String.valueOf(zzguVar.zzft());
            String strValueOf2 = String.valueOf(str2);
            if (strValueOf2.length() != 0) {
                strConcat = strValueOf.concat(strValueOf2);
            } else {
                str2 = new String(strValueOf);
            }
            mapZzb = zzb(obj);
            sb = new StringBuilder();
            length = strConcat.length();
            i = 0;
            while (i < length) {
                iIndexOf = strConcat.indexOf(123, i);
                if (iIndexOf == -1) {
                    sb.append(strConcat.substring(i));
                    break;
                }
                sb.append(strConcat.substring(i, iIndexOf));
                int iIndexOf2 = strConcat.indexOf(125, iIndexOf + 2);
                int i2 = iIndexOf2 + 1;
                String strSubstring2 = strConcat.substring(iIndexOf + 1, iIndexOf2);
                zzhlVar = zzadx.get(Character.valueOf(strSubstring2.charAt(0)));
                if (zzhlVar == null) {
                    zzhlVar = zzhl.SIMPLE;
                }
                listIterator = zzmm.zza(zzlw.zza(AbstractJsonLexerKt.COMMA)).zza(strSubstring2).listIterator();
                z2 = true;
                while (listIterator.hasNext()) {
                    String next = listIterator.next();
                    zEndsWith = next.endsWith("*");
                    if (listIterator.nextIndex() == 1) {
                        iZzgq = zzhlVar.zzgq();
                    } else {
                        iZzgq = 0;
                    }
                    length2 = next.length();
                    if (zEndsWith) {
                        length2--;
                    }
                    strSubstring = next.substring(iZzgq, length2);
                    objRemove = mapZzb.remove(strSubstring);
                    if (objRemove == null) {
                        if (!z2) {
                            sb.append(zzhlVar.zzgo());
                        } else {
                            sb.append(zzhlVar.zzgn());
                            z2 = false;
                        }
                        if (objRemove instanceof Iterator) {
                            objZza = zza(strSubstring, (Iterator<?>) objRemove, zEndsWith, zzhlVar);
                        } else if (!(objRemove instanceof Iterable) || objRemove.getClass().isArray()) {
                            objZza = zza(strSubstring, (Iterator<?>) zzjs.zzi(objRemove).iterator(), zEndsWith, zzhlVar);
                        } else if (objRemove.getClass().isEnum()) {
                            if (zzjd.zza((Enum<?>) objRemove).getName() != null) {
                                if (zzhlVar.zzgp()) {
                                    objRemove = String.format("%s=%s", strSubstring, objRemove);
                                }
                                objRemove = zzjw.zzas(objRemove.toString());
                            }
                            objZza = objRemove;
                        } else if (!zzix.zzg(objRemove)) {
                            Map<String, Object> mapZzb2 = zzb(objRemove);
                            if (mapZzb2.isEmpty()) {
                                objZza = "";
                            } else {
                                StringBuilder sb2 = new StringBuilder();
                                String str3 = "=";
                                if (zEndsWith) {
                                    strZzgo = zzhlVar.zzgo();
                                } else {
                                    if (zzhlVar.zzgp()) {
                                        sb2.append(zzjw.zzas(strSubstring));
                                        sb2.append("=");
                                    }
                                    str3 = ",";
                                    strZzgo = ",";
                                }
                                Iterator<Map.Entry<String, Object>> it = mapZzb2.entrySet().iterator();
                                while (it.hasNext()) {
                                    Map.Entry<String, Object> next2 = it.next();
                                    String strZzak = zzhlVar.zzak(next2.getKey());
                                    String strZzak2 = zzhlVar.zzak(next2.getValue().toString());
                                    sb2.append(strZzak);
                                    sb2.append(str3);
                                    sb2.append(strZzak2);
                                    if (it.hasNext()) {
                                        sb2.append(strZzgo);
                                    }
                                }
                                objZza = sb2.toString();
                            }
                        } else {
                            if (zzhlVar.zzgp()) {
                                objRemove = String.format("%s=%s", strSubstring, objRemove);
                            }
                            if (zzhlVar.zzgr()) {
                                objZza = zzjw.zzat(objRemove.toString());
                            } else {
                                objZza = zzjw.zzas(objRemove.toString());
                            }
                        }
                        sb.append(objZza);
                    }
                }
                i = i2;
            }
            zzgu.zza(mapZzb.entrySet(), sb);
            return sb.toString();
        }
        if (!str2.startsWith("http://") && !str2.startsWith("https://")) {
            String strValueOf3 = String.valueOf(str);
            String strValueOf4 = String.valueOf(str2);
            str2 = strValueOf4.length() != 0 ? strValueOf3.concat(strValueOf4) : new String(strValueOf3);
        }
        strConcat = str2;
        mapZzb = zzb(obj);
        sb = new StringBuilder();
        length = strConcat.length();
        i = 0;
        while (i < length) {
            iIndexOf = strConcat.indexOf(123, i);
            if (iIndexOf == -1) {
                sb.append(strConcat.substring(i));
                break;
            }
            sb.append(strConcat.substring(i, iIndexOf));
            int iIndexOf3 = strConcat.indexOf(125, iIndexOf + 2);
            int i3 = iIndexOf3 + 1;
            String strSubstring3 = strConcat.substring(iIndexOf + 1, iIndexOf3);
            zzhlVar = zzadx.get(Character.valueOf(strSubstring3.charAt(0)));
            if (zzhlVar == null) {
                zzhlVar = zzhl.SIMPLE;
            }
            listIterator = zzmm.zza(zzlw.zza(AbstractJsonLexerKt.COMMA)).zza(strSubstring3).listIterator();
            z2 = true;
            while (listIterator.hasNext()) {
                String next3 = listIterator.next();
                zEndsWith = next3.endsWith("*");
                if (listIterator.nextIndex() == 1) {
                    iZzgq = zzhlVar.zzgq();
                } else {
                    iZzgq = 0;
                }
                length2 = next3.length();
                if (zEndsWith) {
                    length2--;
                }
                strSubstring = next3.substring(iZzgq, length2);
                objRemove = mapZzb.remove(strSubstring);
                if (objRemove == null) {
                    if (!z2) {
                        sb.append(zzhlVar.zzgo());
                    } else {
                        sb.append(zzhlVar.zzgn());
                        z2 = false;
                    }
                    if (objRemove instanceof Iterator) {
                        objZza = zza(strSubstring, (Iterator<?>) objRemove, zEndsWith, zzhlVar);
                    } else if (!(objRemove instanceof Iterable)) {
                        objZza = zza(strSubstring, (Iterator<?>) zzjs.zzi(objRemove).iterator(), zEndsWith, zzhlVar);
                    } else {
                        objZza = zza(strSubstring, (Iterator<?>) zzjs.zzi(objRemove).iterator(), zEndsWith, zzhlVar);
                    }
                    sb.append(objZza);
                }
            }
            i = i3;
        }
        zzgu.zza(mapZzb.entrySet(), sb);
        return sb.toString();
    }

    private static String zza(String str, Iterator<?> it, boolean z, zzhl zzhlVar) {
        String strZzgo;
        if (!it.hasNext()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        if (z) {
            strZzgo = zzhlVar.zzgo();
        } else {
            if (zzhlVar.zzgp()) {
                sb.append(zzjw.zzas(str));
                sb.append("=");
            }
            strZzgo = ",";
        }
        while (it.hasNext()) {
            if (z && zzhlVar.zzgp()) {
                sb.append(zzjw.zzas(str));
                sb.append("=");
            }
            sb.append(zzhlVar.zzak(it.next().toString()));
            if (it.hasNext()) {
                sb.append(strZzgo);
            }
        }
        return sb.toString();
    }

    static {
        zzhl.values();
    }
}
