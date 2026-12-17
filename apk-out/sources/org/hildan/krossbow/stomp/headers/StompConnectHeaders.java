package org.hildan.krossbow.stomp.headers;

import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import io.ktor.http.ContentDisposition;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.IgnorableReturnValue;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty;
import org.hildan.krossbow.stomp.config.HeartBeat;

/* JADX INFO: compiled from: StompHeaders.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0012\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010#\n\u0002\u0010'\n\u0002\b\u000b\n\u0002\u0010\u001f\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004B]\b\u0016\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000e¢\u0006\u0004\b\u0003\u0010\u000fJ\t\u0010\u001e\u001a\u00020\u0001HÂ\u0003J\u0013\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001HÆ\u0001J\n\u0010 \u001a\u00020!H\u0096\u0081\u0004J\u0012\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0006H\u0096\u0081\u0004J\u0012\u0010%\u001a\u00020#2\u0006\u0010&\u001a\u00020\u0006H\u0096\u0081\u0004J\u0014\u0010'\u001a\u00020#2\b\u0010(\u001a\u0004\u0018\u00010)HÖ\u0083\u0004J\u0014\u0010*\u001a\u0004\u0018\u00010\u00062\u0006\u0010$\u001a\u00020\u0006H\u0096\u0083\u0004J\n\u0010+\u001a\u00020,HÖ\u0081\u0004J\n\u0010-\u001a\u00020#H\u0096\u0081\u0004J\u001c\u0010.\u001a\u0004\u0018\u00010\u00062\u0006\u0010$\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u0006H\u0097\u0081\bJ \u0010/\u001a\u00020!2\u0014\u00100\u001a\u0010\u0012\u0006\b\u0001\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000eH\u0096\u0081\u0004J\u0014\u00101\u001a\u0004\u0018\u00010\u00062\u0006\u0010$\u001a\u00020\u0006H\u0097\u0081\bJ\n\u00102\u001a\u00020\u0006HÖ\u0081\u0004R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0005\u001a\u0004\u0018\u00010\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R!\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\t\u001a\u0004\u0018\u00010\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0017\u0010\u0011R\u001d\u0010\n\u001a\u0004\u0018\u00010\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0013\u001a\u0004\b\u0019\u0010\u0011R\u001d\u0010\u000b\u001a\u0004\u0018\u00010\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0013\u001a\u0004\b\u001b\u0010\u001cR\u001a\u00103\u001a\u0004\u0018\u00010,X\u0096\u000f¢\u0006\f\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u001a\u00108\u001a\u0004\u0018\u00010\u0006X\u0096\u000f¢\u0006\f\u001a\u0004\b9\u0010\u0011\"\u0004\b:\u0010;R%\u0010<\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060>0=X\u0096\u0085\b¢\u0006\u0006\u001a\u0004\b?\u0010@R\u0019\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00060=X\u0096\u0085\b¢\u0006\u0006\u001a\u0004\bB\u0010@R\u001a\u0010C\u001a\u0004\u0018\u00010\u0006X\u0096\u000f¢\u0006\f\u001a\u0004\bD\u0010\u0011\"\u0004\bE\u0010;R\u0013\u0010F\u001a\u00020,X\u0096\u0085\b¢\u0006\u0006\u001a\u0004\bG\u0010HR\u0019\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00060JX\u0096\u0085\b¢\u0006\u0006\u001a\u0004\bK\u0010L¨\u0006M"}, d2 = {"Lorg/hildan/krossbow/stomp/headers/StompConnectHeaders;", "Lorg/hildan/krossbow/stomp/headers/StompHeaders;", "rawHeaders", "<init>", "(Lorg/hildan/krossbow/stomp/headers/StompHeaders;)V", HeaderNames.HOST, "", "acceptVersion", "", "login", HeaderNames.PASSCODE, "heartBeat", "Lorg/hildan/krossbow/stomp/config/HeartBeat;", "customHeaders", "", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lorg/hildan/krossbow/stomp/config/HeartBeat;Ljava/util/Map;)V", "getHost", "()Ljava/lang/String;", "host$delegate", "Lorg/hildan/krossbow/stomp/headers/HeaderDelegate;", "getAcceptVersion", "()Ljava/util/List;", "acceptVersion$delegate", "getLogin", "login$delegate", "getPasscode", "passcode$delegate", "getHeartBeat", "()Lorg/hildan/krossbow/stomp/config/HeartBeat;", "heartBeat$delegate", "component1", "copy", "clear", "", "containsKey", "", "key", "containsValue", "value", "equals", "other", "", "get", "hashCode", "", "isEmpty", "put", "putAll", "from", ProductAction.ACTION_REMOVE, "toString", "contentLength", "getContentLength", "()Ljava/lang/Integer;", "setContentLength", "(Ljava/lang/Integer;)V", "contentType", "getContentType", "setContentType", "(Ljava/lang/String;)V", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "", "", "getEntries", "()Ljava/util/Set;", UserMetadata.KEYDATA_FILENAME, "getKeys", HeaderNames.RECEIPT, "getReceipt", "setReceipt", ContentDisposition.Parameters.Size, "getSize", "()I", "values", "", "getValues", "()Ljava/util/Collection;", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StompConnectHeaders implements StompHeaders {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {new PropertyReference1Impl(StompConnectHeaders.class, HeaderNames.HOST, "getHost()Ljava/lang/String;", 0), new PropertyReference1Impl(StompConnectHeaders.class, "acceptVersion", "getAcceptVersion()Ljava/util/List;", 0), new PropertyReference1Impl(StompConnectHeaders.class, "login", "getLogin()Ljava/lang/String;", 0), new PropertyReference1Impl(StompConnectHeaders.class, HeaderNames.PASSCODE, "getPasscode()Ljava/lang/String;", 0), new PropertyReference1Impl(StompConnectHeaders.class, "heartBeat", "getHeartBeat()Lorg/hildan/krossbow/stomp/config/HeartBeat;", 0)};

    /* JADX INFO: renamed from: acceptVersion$delegate, reason: from kotlin metadata */
    private final HeaderDelegate acceptVersion;

    /* JADX INFO: renamed from: heartBeat$delegate, reason: from kotlin metadata */
    private final HeaderDelegate heartBeat;

    /* JADX INFO: renamed from: host$delegate, reason: from kotlin metadata */
    private final HeaderDelegate host;

    /* JADX INFO: renamed from: login$delegate, reason: from kotlin metadata */
    private final HeaderDelegate login;

    /* JADX INFO: renamed from: passcode$delegate, reason: from kotlin metadata */
    private final HeaderDelegate passcode;
    private final StompHeaders rawHeaders;

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final StompHeaders getRawHeaders() {
        return this.rawHeaders;
    }

    public static /* synthetic */ StompConnectHeaders copy$default(StompConnectHeaders stompConnectHeaders, StompHeaders stompHeaders, int i, Object obj) {
        if ((i & 1) != 0) {
            stompHeaders = stompConnectHeaders.rawHeaders;
        }
        return stompConnectHeaders.copy(stompHeaders);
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

    public final StompConnectHeaders copy(StompHeaders rawHeaders) {
        Intrinsics.checkNotNullParameter(rawHeaders, "rawHeaders");
        return new StompConnectHeaders(rawHeaders);
    }

    @Override // java.util.Map
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof StompConnectHeaders) && Intrinsics.areEqual(this.rawHeaders, ((StompConnectHeaders) other).rawHeaders);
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
        return "StompConnectHeaders(rawHeaders=" + this.rawHeaders + ")";
    }

    public StompConnectHeaders(StompHeaders rawHeaders) {
        Intrinsics.checkNotNullParameter(rawHeaders, "rawHeaders");
        this.rawHeaders = rawHeaders;
        this.host = HeaderDelegatesKt.optionalHeader$default((String) null, (String) null, 3, (Object) null);
        this.acceptVersion = StompHeadersKt.acceptVersionHeader();
        this.login = HeaderDelegatesKt.optionalHeader$default((String) null, (String) null, 3, (Object) null);
        this.passcode = HeaderDelegatesKt.optionalHeader$default((String) null, (String) null, 3, (Object) null);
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

    public final String getHost() {
        return (String) this.host.getValue2((StompHeaders) this, $$delegatedProperties[0]);
    }

    public final List<String> getAcceptVersion() {
        return (List) this.acceptVersion.getValue2((StompHeaders) this, $$delegatedProperties[1]);
    }

    public final String getLogin() {
        return (String) this.login.getValue2((StompHeaders) this, $$delegatedProperties[2]);
    }

    public final String getPasscode() {
        return (String) this.passcode.getValue2((StompHeaders) this, $$delegatedProperties[3]);
    }

    public final HeartBeat getHeartBeat() {
        return (HeartBeat) this.heartBeat.getValue2((StompHeaders) this, $$delegatedProperties[4]);
    }

    public /* synthetic */ StompConnectHeaders(String str, List list, String str2, String str3, HeartBeat heartBeat, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? CollectionsKt.listOf("1.2") : list, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : heartBeat, (i & 32) != 0 ? MapsKt.emptyMap() : map);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public StompConnectHeaders(String str, List<String> acceptVersion, String str2, String str3, HeartBeat heartBeat, Map<String, String> customHeaders) {
        Intrinsics.checkNotNullParameter(acceptVersion, "acceptVersion");
        Intrinsics.checkNotNullParameter(customHeaders, "customHeaders");
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to(HeaderNames.HOST, str);
        pairArr[1] = TuplesKt.to(HeaderNames.ACCEPT_VERSION, CollectionsKt.joinToString$default(acceptVersion, ",", null, null, 0, null, null, 62, null));
        pairArr[2] = TuplesKt.to("login", str2);
        pairArr[3] = TuplesKt.to(HeaderNames.PASSCODE, str3);
        pairArr[4] = TuplesKt.to(HeaderNames.HEART_BEAT, heartBeat != null ? StompHeadersKt.formatAsHeaderValue(heartBeat) : null);
        this(StompHeadersKt.headersOf(pairArr, customHeaders));
    }
}
