package com.google.android.gms.internal.vision;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
public class zzal {
    private static HashMap<String, String> zzey;
    private static Object zzfd;
    private static boolean zzfe;
    public static final Uri CONTENT_URI = Uri.parse("content://com.google.android.gsf.gservices");
    private static final Uri zzeu = Uri.parse("content://com.google.android.gsf.gservices/prefix");
    public static final Pattern zzev = Pattern.compile("^(1|true|t|on|yes|y)$", 2);
    public static final Pattern zzew = Pattern.compile("^(0|false|f|off|no|n)$", 2);
    private static final AtomicBoolean zzex = new AtomicBoolean();
    private static final HashMap<String, Boolean> zzez = new HashMap<>();
    private static final HashMap<String, Integer> zzfa = new HashMap<>();
    private static final HashMap<String, Long> zzfb = new HashMap<>();
    private static final HashMap<String, Float> zzfc = new HashMap<>();
    private static String[] zzff = new String[0];

    public static String zza(ContentResolver contentResolver, String str, String str2) {
        synchronized (zzal.class) {
            if (zzey == null) {
                zzex.set(false);
                zzey = new HashMap<>();
                zzfd = new Object();
                zzfe = false;
                contentResolver.registerContentObserver(CONTENT_URI, true, new zzao(null));
            } else if (zzex.getAndSet(false)) {
                zzey.clear();
                zzez.clear();
                zzfa.clear();
                zzfb.clear();
                zzfc.clear();
                zzfd = new Object();
                zzfe = false;
            }
            Object obj = zzfd;
            if (zzey.containsKey(str)) {
                String str3 = zzey.get(str);
                return str3 != null ? str3 : null;
            }
            for (String str4 : zzff) {
                if (str.startsWith(str4)) {
                    if (!zzfe || zzey.isEmpty()) {
                        zzey.putAll(zza(contentResolver, zzff));
                        zzfe = true;
                        if (zzey.containsKey(str)) {
                            String str5 = zzey.get(str);
                            return str5 != null ? str5 : null;
                        }
                    }
                    return null;
                }
            }
            Cursor cursorQuery = contentResolver.query(CONTENT_URI, null, null, new String[]{str}, null);
            if (cursorQuery == null) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return null;
            }
            try {
                if (!cursorQuery.moveToFirst()) {
                    zza(obj, str, (String) null);
                    return null;
                }
                String string = cursorQuery.getString(1);
                if (string != null && string.equals(null)) {
                    string = null;
                }
                zza(obj, str, string);
                return string != null ? string : null;
            } finally {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            }
        }
    }

    private static void zza(Object obj, String str, String str2) {
        synchronized (zzal.class) {
            if (obj == zzfd) {
                zzey.put(str, str2);
            }
        }
    }

    private static Map<String, String> zza(ContentResolver contentResolver, String... strArr) {
        Cursor cursorQuery = contentResolver.query(zzeu, null, null, strArr, null);
        TreeMap treeMap = new TreeMap();
        if (cursorQuery == null) {
            return treeMap;
        }
        while (cursorQuery.moveToNext()) {
            try {
                treeMap.put(cursorQuery.getString(0), cursorQuery.getString(1));
            } catch (Throwable th) {
                cursorQuery.close();
                throw th;
            }
        }
        cursorQuery.close();
        return treeMap;
    }
}
