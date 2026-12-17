package org.hildan.krossbow.stomp.headers;

import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import io.ktor.http.ContentDisposition;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.IgnorableReturnValue;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty;
import org.hildan.krossbow.stomp.config.HeartBeat;

/* JADX INFO: compiled from: StompHeaders.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\f\n\u0002\u0010#\n\u0002\u0010'\n\u0002\b\u000b\n\u0002\u0010\u001f\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004B7\b\u0016\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0003\u0010\u000bJ\t\u0010\u0017\u001a\u00020\u0001HÂ\u0003J\u0013\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001HÆ\u0001J\n\u0010\u0019\u001a\u00020\u001aH\u0096\u0081\u0004J\u0012\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0006H\u0096\u0081\u0004J\u0012\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u0006H\u0096\u0081\u0004J\u0014\u0010 \u001a\u00020\u001c2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0083\u0004J\u0014\u0010#\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001d\u001a\u00020\u0006H\u0096\u0083\u0004J\n\u0010$\u001a\u00020%HÖ\u0081\u0004J\n\u0010&\u001a\u00020\u001cH\u0096\u0081\u0004J\u001c\u0010'\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u0006H\u0097\u0081\bJ \u0010(\u001a\u00020\u001a2\u0014\u0010)\u001a\u0010\u0012\u0006\b\u0001\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060*H\u0096\u0081\u0004J\u0014\u0010+\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001d\u001a\u00020\u0006H\u0097\u0081\bJ\n\u0010,\u001a\u00020\u0006HÖ\u0081\u0004R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001d\u0010\u0007\u001a\u0004\u0018\u00010\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u000f\u001a\u0004\b\u0010\u0010\rR\u001d\u0010\b\u001a\u0004\u0018\u00010\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u0012\u0010\rR\u001d\u0010\t\u001a\u0004\u0018\u00010\n8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u000f\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010-\u001a\u0004\u0018\u00010%X\u0096\u000f¢\u0006\f\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001a\u00102\u001a\u0004\u0018\u00010\u0006X\u0096\u000f¢\u0006\f\u001a\u0004\b3\u0010\r\"\u0004\b4\u00105R%\u00106\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060807X\u0096\u0085\b¢\u0006\u0006\u001a\u0004\b9\u0010:R\u0019\u0010;\u001a\b\u0012\u0004\u0012\u00020\u000607X\u0096\u0085\b¢\u0006\u0006\u001a\u0004\b<\u0010:R\u001a\u0010=\u001a\u0004\u0018\u00010\u0006X\u0096\u000f¢\u0006\f\u001a\u0004\b>\u0010\r\"\u0004\b?\u00105R\u0013\u0010@\u001a\u00020%X\u0096\u0085\b¢\u0006\u0006\u001a\u0004\bA\u0010BR\u0019\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00060DX\u0096\u0085\b¢\u0006\u0006\u001a\u0004\bE\u0010F¨\u0006G"}, d2 = {"Lorg/hildan/krossbow/stomp/headers/StompConnectedHeaders;", "Lorg/hildan/krossbow/stomp/headers/StompHeaders;", "rawHeaders", "<init>", "(Lorg/hildan/krossbow/stomp/headers/StompHeaders;)V", HeaderNames.VERSION, "", HeaderNames.SESSION, HeaderNames.SERVER, "heartBeat", "Lorg/hildan/krossbow/stomp/config/HeartBeat;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/hildan/krossbow/stomp/config/HeartBeat;)V", "getVersion", "()Ljava/lang/String;", "version$delegate", "Lorg/hildan/krossbow/stomp/headers/HeaderDelegate;", "getSession", "session$delegate", "getServer", "server$delegate", "getHeartBeat", "()Lorg/hildan/krossbow/stomp/config/HeartBeat;", "heartBeat$delegate", "component1", "copy", "clear", "", "containsKey", "", "key", "containsValue", "value", "equals", "other", "", "get", "hashCode", "", "isEmpty", "put", "putAll", "from", "", ProductAction.ACTION_REMOVE, "toString", "contentLength", "getContentLength", "()Ljava/lang/Integer;", "setContentLength", "(Ljava/lang/Integer;)V", "contentType", "getContentType", "setContentType", "(Ljava/lang/String;)V", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "", "", "getEntries", "()Ljava/util/Set;", UserMetadata.KEYDATA_FILENAME, "getKeys", HeaderNames.RECEIPT, "getReceipt", "setReceipt", ContentDisposition.Parameters.Size, "getSize", "()I", "values", "", "getValues", "()Ljava/util/Collection;", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StompConnectedHeaders implements StompHeaders {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {new PropertyReference1Impl(StompConnectedHeaders.class, HeaderNames.VERSION, "getVersion()Ljava/lang/String;", 0), new PropertyReference1Impl(StompConnectedHeaders.class, HeaderNames.SESSION, "getSession()Ljava/lang/String;", 0), new PropertyReference1Impl(StompConnectedHeaders.class, HeaderNames.SERVER, "getServer()Ljava/lang/String;", 0), new PropertyReference1Impl(StompConnectedHeaders.class, "heartBeat", "getHeartBeat()Lorg/hildan/krossbow/stomp/config/HeartBeat;", 0)};

    /* JADX INFO: renamed from: heartBeat$delegate, reason: from kotlin metadata */
    private final HeaderDelegate heartBeat;
    private final StompHeaders rawHeaders;

    /* JADX INFO: renamed from: server$delegate, reason: from kotlin metadata */
    private final HeaderDelegate server;

    /* JADX INFO: renamed from: session$delegate, reason: from kotlin metadata */
    private final HeaderDelegate session;

    /* JADX INFO: renamed from: version$delegate, reason: from kotlin metadata */
    private final HeaderDelegate version;

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final StompHeaders getRawHeaders() {
        return this.rawHeaders;
    }

    public static /* synthetic */ StompConnectedHeaders copy$default(StompConnectedHeaders stompConnectedHeaders, StompHeaders stompHeaders, int i, Object obj) {
        if ((i & 1) != 0) {
            stompHeaders = stompConnectedHeaders.rawHeaders;
        }
        return stompConnectedHeaders.copy(stompHeaders);
    }

    @Override // java.util.Map
    public void clear() {
        this.rawHeaders.clear();
    }

    public boolean containsKey(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.rawHeaders.containsKey(key);
    }

    public boolean containsValue(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return this.rawHeaders.containsValue(value);
    }

    public final StompConnectedHeaders copy(StompHeaders rawHeaders) {
        Intrinsics.checkNotNullParameter(rawHeaders, "rawHeaders");
        return new StompConnectedHeaders(rawHeaders);
    }

    @Override // java.util.Map
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof StompConnectedHeaders) && Intrinsics.areEqual(this.rawHeaders, ((StompConnectedHeaders) other).rawHeaders);
    }

    public String get(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.rawHeaders.get(key);
    }

    @Override // org.hildan.krossbow.stomp.headers.StompHeaders
    public Integer getContentLength() {
        return this.rawHeaders.getContentLength();
    }

    @Override // org.hildan.krossbow.stomp.headers.StompHeaders
    public String getContentType() {
        return this.rawHeaders.getContentType();
    }

    public Set<Map.Entry<String, String>> getEntries() {
        return this.rawHeaders.entrySet();
    }

    public Set<String> getKeys() {
        return this.rawHeaders.keySet();
    }

    @Override // org.hildan.krossbow.stomp.headers.StompHeaders
    public String getReceipt() {
        return this.rawHeaders.getReceipt();
    }

    public int getSize() {
        return this.rawHeaders.size();
    }

    public Collection<String> getValues() {
        return this.rawHeaders.values();
    }

    @Override // java.util.Map
    public int hashCode() {
        return this.rawHeaders.hashCode();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.rawHeaders.isEmpty();
    }

    @Override // java.util.Map
    @IgnorableReturnValue
    public String put(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        return this.rawHeaders.put(key, value);
    }

    @Override // java.util.Map
    public void putAll(Map<? extends String, ? extends String> from) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.rawHeaders.putAll(from);
    }

    @IgnorableReturnValue
    public String remove(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.rawHeaders.remove(key);
    }

    @Override // org.hildan.krossbow.stomp.headers.StompHeaders
    public void setContentLength(Integer num) {
        this.rawHeaders.setContentLength(num);
    }

    @Override // org.hildan.krossbow.stomp.headers.StompHeaders
    public void setContentType(String str) {
        this.rawHeaders.setContentType(str);
    }

    @Override // org.hildan.krossbow.stomp.headers.StompHeaders
    public void setReceipt(String str) {
        this.rawHeaders.setReceipt(str);
    }

    public String toString() {
        return "StompConnectedHeaders(rawHeaders=" + this.rawHeaders + ")";
    }

    public StompConnectedHeaders(StompHeaders rawHeaders) {
        Intrinsics.checkNotNullParameter(rawHeaders, "rawHeaders");
        this.rawHeaders = rawHeaders;
        this.version = HeaderDelegatesKt.header$default(null, 1, null);
        this.session = HeaderDelegatesKt.optionalHeader$default((String) null, (String) null, 3, (Object) null);
        this.server = HeaderDelegatesKt.optionalHeader$default((String) null, (String) null, 3, (Object) null);
        this.heartBeat = StompHeadersKt.heartBeatHeader();
    }

    @Override // java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof String) {
            return containsKey((String) obj);
        }
        return false;
    }

    @Override // java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof String) {
            return containsValue((String) obj);
        }
        return false;
    }

    @Override // java.util.Map
    public final /* bridge */ Set<Map.Entry<String, String>> entrySet() {
        return getEntries();
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ String get(Object obj) {
        if (obj instanceof String) {
            return get((String) obj);
        }
        return null;
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: get, reason: avoid collision after fix types in other method */
    public final /* bridge */ String get2(Object obj) {
        if (obj instanceof String) {
            return get((String) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ Set<String> keySet() {
        return getKeys();
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ String remove(Object obj) {
        if (obj instanceof String) {
            return remove((String) obj);
        }
        return null;
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: remove, reason: avoid collision after fix types in other method */
    public final /* bridge */ String remove2(Object obj) {
        if (obj instanceof String) {
            return remove((String) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.Map
    public final /* bridge */ Collection<String> values() {
        return getValues();
    }

    public final String getVersion() {
        return (String) this.version.getValue2((StompHeaders) this, $$delegatedProperties[0]);
    }

    public final String getSession() {
        return (String) this.session.getValue2((StompHeaders) this, $$delegatedProperties[1]);
    }

    public final String getServer() {
        return (String) this.server.getValue2((StompHeaders) this, $$delegatedProperties[2]);
    }

    public final HeartBeat getHeartBeat() {
        return (HeartBeat) this.heartBeat.getValue2((StompHeaders) this, $$delegatedProperties[3]);
    }

    public /* synthetic */ StompConnectedHeaders(String str, String str2, String str3, HeartBeat heartBeat, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "1.2" : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : heartBeat);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public StompConnectedHeaders(String version, String str, String str2, HeartBeat heartBeat) {
        Intrinsics.checkNotNullParameter(version, "version");
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to(HeaderNames.VERSION, version);
        pairArr[1] = TuplesKt.to(HeaderNames.SESSION, str);
        pairArr[2] = TuplesKt.to(HeaderNames.SERVER, str2);
        pairArr[3] = TuplesKt.to(HeaderNames.HEART_BEAT, heartBeat != null ? StompHeadersKt.formatAsHeaderValue(heartBeat) : null);
        this(StompHeadersKt.headersOf$default(pairArr, null, 2, null));
    }
}
