package com.google.android.gms.tagmanager;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;
import com.google.firebase.perf.util.Constants;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tagmanager-v4-impl@@17.0.1 */
/* JADX INFO: loaded from: classes7.dex */
final class zzdw implements zzcd {
    private static final String zza = String.format("CREATE TABLE IF NOT EXISTS %s ( '%s' INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, '%s' INTEGER NOT NULL, '%s' TEXT NOT NULL,'%s' INTEGER NOT NULL);", "gtm_hits", "hit_id", "hit_time", "hit_url", "hit_first_send_time");
    private final zzdv zzb;
    private volatile zzbk zzc;
    private final Context zzd;
    private final String zze;
    private long zzf;
    private final Clock zzg;
    private final int zzh;
    private final zzez zzi;

    zzdw(zzez zzezVar, Context context, byte[] bArr) {
        Context applicationContext = context.getApplicationContext();
        this.zzd = applicationContext;
        this.zze = "gtm_urls.db";
        this.zzi = zzezVar;
        this.zzg = DefaultClock.getInstance();
        this.zzb = new zzdv(this, applicationContext, "gtm_urls.db");
        this.zzc = new zzfj(applicationContext, new zzdu(this));
        this.zzf = 0L;
        this.zzh = Constants.MAX_URL_LENGTH;
    }

    static /* bridge */ /* synthetic */ void zzi(zzdw zzdwVar, long j, long j2) {
        SQLiteDatabase sQLiteDatabaseZzk = zzdwVar.zzk("Error opening database for getNumStoredHits.");
        if (sQLiteDatabaseZzk == null) {
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("hit_first_send_time", Long.valueOf(j2));
        try {
            sQLiteDatabaseZzk.update("gtm_hits", contentValues, "hit_id=?", new String[]{String.valueOf(j)});
        } catch (SQLiteException unused) {
            StringBuilder sb = new StringBuilder(69);
            sb.append("Error setting HIT_FIRST_DISPATCH_TIME for hitId: ");
            sb.append(j);
            zzdh.zzc(sb.toString());
            zzdwVar.zzl(j);
        }
    }

    private final SQLiteDatabase zzk(String str) {
        try {
            return this.zzb.getWritableDatabase();
        } catch (SQLiteException unused) {
            zzdh.zzc(str);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzl(long j) {
        zzj(new String[]{String.valueOf(j)});
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:106:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:115:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:120:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:125:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:151:0x01be A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x014a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:161:0x014c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:162:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:163:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x011b A[Catch: all -> 0x00ed, TryCatch #4 {all -> 0x00ed, blocks: (B:24:0x00a1, B:27:0x00a8, B:29:0x00b5, B:31:0x00de, B:30:0x00c3, B:53:0x010b, B:55:0x011b, B:57:0x0125, B:58:0x0132, B:60:0x0138, B:65:0x014c, B:56:0x0120), top: B:133:0x007b }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0120 A[Catch: all -> 0x00ed, TryCatch #4 {all -> 0x00ed, blocks: (B:24:0x00a1, B:27:0x00a8, B:29:0x00b5, B:31:0x00de, B:30:0x00c3, B:53:0x010b, B:55:0x011b, B:57:0x0125, B:58:0x0132, B:60:0x0138, B:65:0x014c, B:56:0x0120), top: B:133:0x007b }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0138 A[Catch: all -> 0x00ed, TryCatch #4 {all -> 0x00ed, blocks: (B:24:0x00a1, B:27:0x00a8, B:29:0x00b5, B:31:0x00de, B:30:0x00c3, B:53:0x010b, B:55:0x011b, B:57:0x0125, B:58:0x0132, B:60:0x0138, B:65:0x014c, B:56:0x0120), top: B:133:0x007b }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0148 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x014b  */
    /* JADX WARN: Code duplicated, block: B:68:0x0152  */
    /* JADX WARN: Code duplicated, block: B:71:0x0159  */
    /* JADX WARN: Code duplicated, block: B:91:0x018b A[Catch: all -> 0x01f9, TryCatch #15 {all -> 0x01f9, blocks: (B:89:0x017b, B:91:0x018b, B:93:0x0195, B:92:0x0190), top: B:142:0x017b }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0190 A[Catch: all -> 0x01f9, TryCatch #15 {all -> 0x01f9, blocks: (B:89:0x017b, B:91:0x018b, B:93:0x0195, B:92:0x0190), top: B:142:0x017b }] */
    /* JADX WARN: Code duplicated, block: B:95:0x019a  */
    /* JADX WARN: Code duplicated, block: B:98:0x01a3  */
    @Override // com.google.android.gms.tagmanager.zzcd
    public final void zza() throws Throwable {
        Cursor cursor;
        String str;
        Cursor cursor2;
        String strValueOf;
        String str2;
        Cursor cursor3;
        Cursor cursorQuery;
        String strValueOf2;
        String str3;
        ArrayList arrayList;
        boolean z;
        SQLiteDatabase sQLiteDatabaseZzk;
        Cursor cursorQuery2;
        zzdh.zzb.zzd("GTM Dispatch running...");
        if (this.zzc.zzb()) {
            ArrayList<zzca> arrayList2 = new ArrayList();
            SQLiteDatabase sQLiteDatabaseZzk2 = zzk("Error opening database for peekHits");
            int count = 0;
            if (sQLiteDatabaseZzk2 == null) {
                str = "hit_id";
            } else {
                try {
                    try {
                        try {
                            str = "hit_id";
                            try {
                                Cursor cursorQuery3 = sQLiteDatabaseZzk2.query("gtm_hits", new String[]{"hit_id", "hit_time", "hit_first_send_time"}, null, null, null, null, String.format("%s ASC", "hit_id"), Integer.toString(40));
                                try {
                                    try {
                                        ArrayList arrayList3 = new ArrayList();
                                        try {
                                            if (cursorQuery3.moveToFirst()) {
                                                do {
                                                    arrayList3.add(new zzca(cursorQuery3.getLong(0), cursorQuery3.getLong(1), cursorQuery3.getLong(2)));
                                                } while (cursorQuery3.moveToNext());
                                            }
                                            if (cursorQuery3 != null) {
                                                cursorQuery3.close();
                                            }
                                            try {
                                                try {
                                                    try {
                                                        cursor3 = cursorQuery3;
                                                        arrayList2 = arrayList3;
                                                        try {
                                                            cursorQuery = sQLiteDatabaseZzk2.query("gtm_hits", new String[]{str, "hit_url"}, null, null, null, null, String.format("%s ASC", str), Integer.toString(40));
                                                            try {
                                                                if (cursorQuery.moveToFirst()) {
                                                                    int i = 0;
                                                                    do {
                                                                        if (((SQLiteCursor) cursorQuery).getWindow().getNumRows() > 0) {
                                                                            ((zzca) arrayList2.get(i)).zzd(cursorQuery.getString(1));
                                                                        } else {
                                                                            zzdh.zzc(String.format("HitString for hitId %d too large.  Hit will be deleted.", Long.valueOf(((zzca) arrayList2.get(i)).zzb())));
                                                                        }
                                                                        i++;
                                                                    } while (cursorQuery.moveToNext());
                                                                }
                                                                if (cursorQuery != null) {
                                                                    cursorQuery.close();
                                                                }
                                                            } catch (SQLiteException e) {
                                                                e = e;
                                                                strValueOf2 = String.valueOf(e.getMessage());
                                                                if (strValueOf2.length() != 0) {
                                                                    str3 = "Error in peekHits fetching hit url: ".concat(strValueOf2);
                                                                } else {
                                                                    str3 = new String("Error in peekHits fetching hit url: ");
                                                                }
                                                                zzdh.zzc(str3);
                                                                arrayList = new ArrayList();
                                                                z = false;
                                                                for (zzca zzcaVar : arrayList2) {
                                                                    if (!TextUtils.isEmpty(zzcaVar.zzc())) {
                                                                        if (z) {
                                                                            break;
                                                                        } else {
                                                                            z = true;
                                                                        }
                                                                    }
                                                                    arrayList.add(zzcaVar);
                                                                }
                                                                if (cursorQuery != null) {
                                                                    cursorQuery.close();
                                                                }
                                                                arrayList2 = arrayList;
                                                            }
                                                        } catch (SQLiteException e2) {
                                                            e = e2;
                                                            cursorQuery = cursor3;
                                                            strValueOf2 = String.valueOf(e.getMessage());
                                                            if (strValueOf2.length() != 0) {
                                                                str3 = "Error in peekHits fetching hit url: ".concat(strValueOf2);
                                                            } else {
                                                                str3 = new String("Error in peekHits fetching hit url: ");
                                                            }
                                                            zzdh.zzc(str3);
                                                            arrayList = new ArrayList();
                                                            z = false;
                                                            while (r2.hasNext()) {
                                                                if (!TextUtils.isEmpty(zzcaVar.zzc())) {
                                                                    if (z) {
                                                                        break;
                                                                        break;
                                                                    }
                                                                    z = true;
                                                                }
                                                                arrayList.add(zzcaVar);
                                                            }
                                                            if (cursorQuery != null) {
                                                                cursorQuery.close();
                                                            }
                                                            arrayList2 = arrayList;
                                                            if (arrayList2.isEmpty()) {
                                                                zzdh.zzb.zzd("...nothing to dispatch");
                                                                this.zzi.zza(true);
                                                                return;
                                                            }
                                                            this.zzc.zza(arrayList2);
                                                            sQLiteDatabaseZzk = zzk("Error opening database for getNumStoredHits.");
                                                            if (sQLiteDatabaseZzk == null) {
                                                                return;
                                                            }
                                                            try {
                                                                cursorQuery2 = sQLiteDatabaseZzk.query("gtm_hits", new String[]{str, "hit_first_send_time"}, "hit_first_send_time=0", null, null, null, null);
                                                                try {
                                                                    try {
                                                                        count = cursorQuery2.getCount();
                                                                        if (cursorQuery2 != null) {
                                                                            cursorQuery2.close();
                                                                        }
                                                                    } catch (SQLiteException unused) {
                                                                        zzdh.zzc("Error getting num untried hits");
                                                                        if (cursorQuery2 != null) {
                                                                            cursorQuery2.close();
                                                                            return;
                                                                        }
                                                                    }
                                                                } catch (Throwable th) {
                                                                    th = th;
                                                                    if (cursorQuery2 != null) {
                                                                        cursorQuery2.close();
                                                                    }
                                                                    throw th;
                                                                }
                                                            } catch (SQLiteException unused2) {
                                                                cursorQuery2 = null;
                                                            } catch (Throwable th2) {
                                                                th = th2;
                                                                cursorQuery2 = null;
                                                                if (cursorQuery2 != null) {
                                                                    cursorQuery2.close();
                                                                }
                                                                throw th;
                                                            }
                                                            if (count > 0) {
                                                                zzff.zzg().zza();
                                                            }
                                                        } catch (Throwable th3) {
                                                            th = th3;
                                                            cursorQuery3 = cursor3;
                                                            if (cursorQuery3 != null) {
                                                                cursorQuery3.close();
                                                            }
                                                            throw th;
                                                        }
                                                    } catch (SQLiteException e3) {
                                                        e = e3;
                                                        arrayList2 = arrayList3;
                                                        cursor3 = cursorQuery3;
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        cursor3 = cursorQuery3;
                                                    }
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    if (cursorQuery3 != null) {
                                                        cursorQuery3.close();
                                                    }
                                                    throw th;
                                                }
                                            } catch (SQLiteException e4) {
                                                e = e4;
                                                cursor3 = cursorQuery3;
                                                arrayList2 = arrayList3;
                                            } catch (Throwable th6) {
                                                th = th6;
                                                cursor3 = cursorQuery3;
                                            }
                                        } catch (SQLiteException e5) {
                                            e = e5;
                                            arrayList2 = arrayList3;
                                            cursor2 = cursorQuery3;
                                            try {
                                                strValueOf = String.valueOf(e.getMessage());
                                                if (strValueOf.length() != 0) {
                                                    str2 = "Error in peekHits fetching hitIds: ".concat(strValueOf);
                                                } else {
                                                    str2 = new String("Error in peekHits fetching hitIds: ");
                                                }
                                                zzdh.zzc(str2);
                                                if (cursor2 != null) {
                                                    cursor2.close();
                                                }
                                            } catch (Throwable th7) {
                                                th = th7;
                                                cursor = cursor2;
                                                if (cursor != null) {
                                                    cursor.close();
                                                }
                                                throw th;
                                            }
                                        }
                                    } catch (Throwable th8) {
                                        th = th8;
                                        cursor = cursorQuery3;
                                        if (cursor != null) {
                                            cursor.close();
                                        }
                                        throw th;
                                    }
                                } catch (SQLiteException e6) {
                                    e = e6;
                                }
                            } catch (SQLiteException e7) {
                                e = e7;
                                cursor2 = null;
                                strValueOf = String.valueOf(e.getMessage());
                                if (strValueOf.length() != 0) {
                                    str2 = "Error in peekHits fetching hitIds: ".concat(strValueOf);
                                } else {
                                    str2 = new String("Error in peekHits fetching hitIds: ");
                                }
                                zzdh.zzc(str2);
                                if (cursor2 != null) {
                                    cursor2.close();
                                }
                                if (arrayList2.isEmpty()) {
                                    zzdh.zzb.zzd("...nothing to dispatch");
                                    this.zzi.zza(true);
                                    return;
                                }
                                this.zzc.zza(arrayList2);
                                sQLiteDatabaseZzk = zzk("Error opening database for getNumStoredHits.");
                                if (sQLiteDatabaseZzk == null) {
                                    return;
                                }
                                cursorQuery2 = sQLiteDatabaseZzk.query("gtm_hits", new String[]{str, "hit_first_send_time"}, "hit_first_send_time=0", null, null, null, null);
                                count = cursorQuery2.getCount();
                                if (cursorQuery2 != null) {
                                    cursorQuery2.close();
                                }
                                if (count > 0) {
                                    zzff.zzg().zza();
                                }
                            }
                        } catch (SQLiteException e8) {
                            e = e8;
                            str = "hit_id";
                        }
                    } catch (SQLiteException e9) {
                        e = e9;
                        str = "hit_id";
                    }
                } catch (Throwable th9) {
                    th = th9;
                    cursor = null;
                }
            }
            if (arrayList2.isEmpty()) {
                zzdh.zzb.zzd("...nothing to dispatch");
                this.zzi.zza(true);
                return;
            }
            this.zzc.zza(arrayList2);
            sQLiteDatabaseZzk = zzk("Error opening database for getNumStoredHits.");
            if (sQLiteDatabaseZzk == null) {
                return;
            }
            cursorQuery2 = sQLiteDatabaseZzk.query("gtm_hits", new String[]{str, "hit_first_send_time"}, "hit_first_send_time=0", null, null, null, null);
            count = cursorQuery2.getCount();
            if (cursorQuery2 != null) {
                cursorQuery2.close();
            }
            if (count > 0) {
                zzff.zzg().zza();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00be A[PHI: r2
  0x00be: PHI (r2v9 android.database.Cursor) = (r2v8 android.database.Cursor), (r2v10 android.database.Cursor) binds: [B:35:0x00bc, B:22:0x0096] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:41:0x00f2  */
    @Override // com.google.android.gms.tagmanager.zzcd
    public final void zzb(long j, String str) throws Throwable {
        Cursor cursorQuery;
        long jCurrentTimeMillis = this.zzg.currentTimeMillis();
        if (jCurrentTimeMillis > this.zzf + 86400000) {
            this.zzf = jCurrentTimeMillis;
            SQLiteDatabase sQLiteDatabaseZzk = zzk("Error opening database for deleteStaleHits.");
            if (sQLiteDatabaseZzk != null) {
                sQLiteDatabaseZzk.delete("gtm_hits", "HIT_TIME < ?", new String[]{Long.toString(this.zzg.currentTimeMillis() - 2592000000L)});
                this.zzi.zza(zzc() == 0);
            }
        }
        int iZzc = (zzc() - this.zzh) + 1;
        Cursor cursor = null;
        if (iZzc > 0) {
            ArrayList arrayList = new ArrayList();
            SQLiteDatabase sQLiteDatabaseZzk2 = zzk("Error opening database for peekHitIds.");
            if (sQLiteDatabaseZzk2 != null) {
                try {
                    cursorQuery = sQLiteDatabaseZzk2.query("gtm_hits", new String[]{"hit_id"}, null, null, null, null, String.format("%s ASC", "hit_id"), Integer.toString(iZzc));
                    try {
                        try {
                            if (cursorQuery.moveToFirst()) {
                                do {
                                    arrayList.add(String.valueOf(cursorQuery.getLong(0)));
                                } while (cursorQuery.moveToNext());
                            }
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                        } catch (SQLiteException e) {
                            e = e;
                            String strValueOf = String.valueOf(e.getMessage());
                            zzdh.zzc(strValueOf.length() != 0 ? "Error in peekHits fetching hitIds: ".concat(strValueOf) : new String("Error in peekHits fetching hitIds: "));
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        cursor = cursorQuery;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                } catch (SQLiteException e2) {
                    e = e2;
                    cursorQuery = null;
                } catch (Throwable th2) {
                    th = th2;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            }
            int size = arrayList.size();
            StringBuilder sb = new StringBuilder(51);
            sb.append("Store full, deleting ");
            sb.append(size);
            sb.append(" hits to make room.");
            zzdh.zzb.zzd(sb.toString());
            zzj((String[]) arrayList.toArray(new String[0]));
        }
        SQLiteDatabase sQLiteDatabaseZzk3 = zzk("Error opening database for putHit");
        if (sQLiteDatabaseZzk3 == null) {
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("hit_time", Long.valueOf(j));
        contentValues.put("hit_url", str);
        contentValues.put("hit_first_send_time", (Integer) 0);
        try {
            sQLiteDatabaseZzk3.insert("gtm_hits", null, contentValues);
            this.zzi.zza(false);
        } catch (SQLiteException unused) {
            zzdh.zzc("Error storing hit");
        }
    }

    final int zzc() {
        SQLiteDatabase sQLiteDatabaseZzk = zzk("Error opening database for getNumStoredHits.");
        if (sQLiteDatabaseZzk == null) {
            return 0;
        }
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = sQLiteDatabaseZzk.rawQuery("SELECT COUNT(*) from gtm_hits", null);
                int i = cursorRawQuery.moveToFirst() ? (int) cursorRawQuery.getLong(0) : 0;
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                return i;
            } catch (SQLiteException unused) {
                zzdh.zzc("Error getting numStoredHits");
                if (cursorRawQuery == null) {
                    return 0;
                }
                cursorRawQuery.close();
                return 0;
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    final void zzj(String[] strArr) {
        int length;
        SQLiteDatabase sQLiteDatabaseZzk;
        if (strArr == null || (length = strArr.length) == 0 || (sQLiteDatabaseZzk = zzk("Error opening database for deleteHits.")) == null) {
            return;
        }
        try {
            sQLiteDatabaseZzk.delete("gtm_hits", String.format("HIT_ID in (%s)", TextUtils.join(",", Collections.nCopies(length, "?"))), strArr);
            this.zzi.zza(zzc() == 0);
        } catch (SQLiteException unused) {
            zzdh.zzc("Error deleting hits");
        }
    }
}
