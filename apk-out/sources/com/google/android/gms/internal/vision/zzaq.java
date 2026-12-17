package com.google.android.gms.internal.vision;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.StrictMode;
import android.util.Log;
import androidx.collection.ArrayMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.0.2 */
/* JADX INFO: loaded from: classes7.dex */
public final class zzaq implements zzau {
    private static final Map<Uri, zzaq> zzfk = new ArrayMap();
    private static final String[] zzfq = {"key", "value"};
    private final Uri uri;
    private final ContentResolver zzfl;
    private final ContentObserver zzfm;
    private final Object zzfn;
    private volatile Map<String, String> zzfo;
    private final List<zzar> zzfp;

    private zzaq(ContentResolver contentResolver, Uri uri) {
        zzas zzasVar = new zzas(this, null);
        this.zzfm = zzasVar;
        this.zzfn = new Object();
        this.zzfp = new ArrayList();
        this.zzfl = contentResolver;
        this.uri = uri;
        contentResolver.registerContentObserver(uri, false, zzasVar);
    }

    public static zzaq zza(ContentResolver contentResolver, Uri uri) {
        zzaq zzaqVar;
        synchronized (zzaq.class) {
            Map<Uri, zzaq> map = zzfk;
            zzaqVar = map.get(uri);
            if (zzaqVar == null) {
                try {
                    zzaq zzaqVar2 = new zzaq(contentResolver, uri);
                    try {
                        map.put(uri, zzaqVar2);
                    } catch (SecurityException unused) {
                    }
                    zzaqVar = zzaqVar2;
                } catch (SecurityException unused2) {
                }
            }
        }
        return zzaqVar;
    }

    private final Map<String, String> zzu() {
        Map<String, String> mapZzw = this.zzfo;
        if (mapZzw == null) {
            synchronized (this.zzfn) {
                mapZzw = this.zzfo;
                if (mapZzw == null) {
                    mapZzw = zzw();
                    this.zzfo = mapZzw;
                }
            }
        }
        return mapZzw != null ? mapZzw : Collections.EMPTY_MAP;
    }

    public final void zzv() {
        synchronized (this.zzfn) {
            this.zzfo = null;
            zzbe.zzab();
        }
        synchronized (this) {
            Iterator<zzar> it = this.zzfp.iterator();
            while (it.hasNext()) {
                it.next().zzz();
            }
        }
    }

    private final Map<String, String> zzw() {
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            return (Map) zzat.zza(new zzaw(this) { // from class: com.google.android.gms.internal.vision.zzap
                private final zzaq zzfj;

                {
                    this.zzfj = this;
                }

                @Override // com.google.android.gms.internal.vision.zzaw
                public final Object zzt() {
                    return this.zzfj.zzy();
                }
            });
        } catch (SQLiteException | IllegalStateException | SecurityException unused) {
            Log.e("ConfigurationContentLoader", "PhenotypeFlag unable to load ContentProvider, using default values");
            return null;
        } finally {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        }
    }

    static synchronized void zzx() {
        for (zzaq zzaqVar : zzfk.values()) {
            zzaqVar.zzfl.unregisterContentObserver(zzaqVar.zzfm);
        }
        zzfk.clear();
    }

    @Override // com.google.android.gms.internal.vision.zzau
    public final /* synthetic */ Object zzb(String str) {
        return zzu().get(str);
    }

    final /* synthetic */ Map zzy() {
        Map map;
        Cursor cursorQuery = this.zzfl.query(this.uri, zzfq, null, null, null);
        if (cursorQuery == null) {
            return Collections.EMPTY_MAP;
        }
        try {
            int count = cursorQuery.getCount();
            if (count == 0) {
                return Collections.EMPTY_MAP;
            }
            if (count <= 256) {
                map = new ArrayMap(count);
            } else {
                map = new HashMap(count, 1.0f);
            }
            while (cursorQuery.moveToNext()) {
                map.put(cursorQuery.getString(0), cursorQuery.getString(1));
            }
            return map;
        } finally {
            cursorQuery.close();
        }
    }
}
