package com.google.android.gms.internal.firebase_ml;

import com.google.common.net.HttpHeaders;
import io.ktor.sse.ServerSentEventKt;
import java.io.IOException;
import java.io.Writer;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-common@@22.1.1 */
/* JADX INFO: loaded from: classes7.dex */
public final class zzgx extends zzjf {

    @zzjg("Accept")
    private List<String> accept;

    @zzjg("Accept-Encoding")
    private List<String> acceptEncoding;

    @zzjg("Age")
    private List<Long> age;

    @zzjg("WWW-Authenticate")
    private List<String> authenticate;

    @zzjg("Authorization")
    private List<String> authorization;

    @zzjg("Cache-Control")
    private List<String> cacheControl;

    @zzjg("Content-Encoding")
    private List<String> contentEncoding;

    @zzjg("Content-Length")
    private List<Long> contentLength;

    @zzjg(HttpHeaders.CONTENT_MD5)
    private List<String> contentMD5;

    @zzjg("Content-Range")
    private List<String> contentRange;

    @zzjg("Content-Type")
    private List<String> contentType;

    @zzjg("Cookie")
    private List<String> cookie;

    @zzjg("Date")
    private List<String> date;

    @zzjg("ETag")
    private List<String> etag;

    @zzjg("Expires")
    private List<String> expires;

    @zzjg("If-Match")
    private List<String> ifMatch;

    @zzjg("If-Modified-Since")
    private List<String> ifModifiedSince;

    @zzjg("If-None-Match")
    private List<String> ifNoneMatch;

    @zzjg("If-Range")
    private List<String> ifRange;

    @zzjg("If-Unmodified-Since")
    private List<String> ifUnmodifiedSince;

    @zzjg("Last-Modified")
    private List<String> lastModified;

    @zzjg("Location")
    private List<String> location;

    @zzjg(io.ktor.http.HttpHeaders.MIMEVersion)
    private List<String> mimeVersion;

    @zzjg("Range")
    private List<String> range;

    @zzjg("Retry-After")
    private List<String> retryAfter;

    @zzjg("User-Agent")
    private List<String> userAgent;

    public zzgx() {
        super(EnumSet.of(zzjf.zzb.IGNORE_CASE));
        this.acceptEncoding = new ArrayList(Collections.singleton("gzip"));
    }

    public final zzgx zzx(String str) {
        this.authorization = zza((Object) null);
        return this;
    }

    public final String getContentType() {
        return (String) zza((List) this.contentType);
    }

    public final zzgx zzy(String str) {
        this.ifModifiedSince = zza((Object) null);
        return this;
    }

    public final zzgx zzz(String str) {
        this.ifMatch = zza((Object) null);
        return this;
    }

    public final zzgx zzaa(String str) {
        this.ifNoneMatch = zza((Object) null);
        return this;
    }

    public final zzgx zzab(String str) {
        this.ifUnmodifiedSince = zza((Object) null);
        return this;
    }

    public final zzgx zzac(String str) {
        this.ifRange = zza((Object) null);
        return this;
    }

    public final String getLocation() {
        return (String) zza((List) this.location);
    }

    public final String getUserAgent() {
        return (String) zza((List) this.userAgent);
    }

    public final zzgx zzad(String str) {
        this.userAgent = zza(str);
        return this;
    }

    private static void zza(Logger logger, StringBuilder sb, StringBuilder sb2, zzhk zzhkVar, String str, Object obj, Writer writer) throws IOException {
        String string;
        if (obj == null || zzix.isNull(obj)) {
            return;
        }
        if (obj instanceof Enum) {
            string = zzjd.zza((Enum<?>) obj).getName();
        } else {
            string = obj.toString();
        }
        String str2 = (("Authorization".equalsIgnoreCase(str) || "Cookie".equalsIgnoreCase(str)) && (logger == null || !logger.isLoggable(Level.ALL))) ? "<Not Logged>" : string;
        if (sb != null) {
            sb.append(str);
            sb.append(": ");
            sb.append(str2);
            sb.append(zzjt.zzaig);
        }
        if (sb2 != null) {
            sb2.append(" -H '");
            sb2.append(str);
            sb2.append(": ");
            sb2.append(str2);
            sb2.append("'");
        }
        if (zzhkVar != null) {
            zzhkVar.addHeader(str, string);
        }
        if (writer != null) {
            writer.write(str);
            writer.write(": ");
            writer.write(string);
            writer.write(ServerSentEventKt.END_OF_LINE);
        }
    }

    static void zza(zzgx zzgxVar, StringBuilder sb, StringBuilder sb2, Logger logger, zzhk zzhkVar) throws IOException {
        HashSet hashSet = new HashSet();
        for (Map.Entry<String, Object> entry : zzgxVar.entrySet()) {
            String key = entry.getKey();
            Object[] objArr = {key};
            if (!hashSet.add(key)) {
                throw new IllegalArgumentException(zzms.zzb("multiple headers of the same name (headers are case insensitive): %s", objArr));
            }
            Object value = entry.getValue();
            if (value != null) {
                zzjd zzjdVarZzao = zzgxVar.zzie().zzao(key);
                if (zzjdVarZzao != null) {
                    key = zzjdVarZzao.getName();
                }
                String str = key;
                Class<?> cls = value.getClass();
                if ((value instanceof Iterable) || cls.isArray()) {
                    Iterator it = zzjs.zzi(value).iterator();
                    while (it.hasNext()) {
                        zza(logger, sb, sb2, zzhkVar, str, it.next(), null);
                    }
                } else {
                    zza(logger, sb, sb2, zzhkVar, str, value, null);
                }
            }
        }
    }

    public final void zza(zzhj zzhjVar, StringBuilder sb) throws IOException {
        clear();
        zzha zzhaVar = new zzha(this, sb);
        int iZzgk = zzhjVar.zzgk();
        for (int i = 0; i < iZzgk; i++) {
            String strZzaf = zzhjVar.zzaf(i);
            String strZzag = zzhjVar.zzag(i);
            List<Type> list = zzhaVar.zzach;
            zziv zzivVar = zzhaVar.zzacg;
            zzis zzisVar = zzhaVar.zzace;
            StringBuilder sb2 = zzhaVar.zzacf;
            if (sb2 != null) {
                StringBuilder sb3 = new StringBuilder(String.valueOf(strZzaf).length() + 2 + String.valueOf(strZzag).length());
                sb3.append(strZzaf);
                sb3.append(": ");
                sb3.append(strZzag);
                sb2.append(sb3.toString());
                sb2.append(zzjt.zzaig);
            }
            zzjd zzjdVarZzao = zzivVar.zzao(strZzaf);
            if (zzjdVarZzao != null) {
                Type typeZza = zzix.zza(list, zzjdVarZzao.getGenericType());
                if (zzjs.zzc(typeZza)) {
                    Class<?> clsZzb = zzjs.zzb(list, zzjs.zzd(typeZza));
                    zzisVar.zza(zzjdVarZzao.zzia(), clsZzb, zza(clsZzb, list, strZzag));
                } else if (zzjs.zza(zzjs.zzb(list, typeZza), (Class<?>) Iterable.class)) {
                    Collection<Object> collectionZzb = (Collection) zzjdVarZzao.zzh(this);
                    if (collectionZzb == null) {
                        collectionZzb = zzix.zzb(typeZza);
                        zzjdVarZzao.zzb(this, collectionZzb);
                    }
                    collectionZzb.add(zza(typeZza == Object.class ? null : zzjs.zze(typeZza), list, strZzag));
                } else {
                    zzjdVarZzao.zzb(this, zza(typeZza, list, strZzag));
                }
            } else {
                ArrayList arrayList = (ArrayList) get(strZzaf);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(strZzag);
            }
        }
        zzhaVar.zzace.zzhw();
    }

    private static <T> T zza(List<T> list) {
        if (list == null) {
            return null;
        }
        return list.get(0);
    }

    private static <T> List<T> zza(T t) {
        if (t == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(t);
        return arrayList;
    }

    private static Object zza(Type type, List<Type> list, String str) {
        return zzix.zza(zzix.zza(list, type), str);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzjf
    /* JADX INFO: renamed from: zzfd */
    public final /* synthetic */ zzjf clone() {
        return (zzgx) clone();
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzjf
    public final /* synthetic */ zzjf zzb(String str, Object obj) {
        return (zzgx) super.zzb(str, obj);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzjf, java.util.AbstractMap
    public final /* synthetic */ Object clone() throws CloneNotSupportedException {
        return (zzgx) super.clone();
    }
}
