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
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: StompHeaders.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\r\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010#\n\u0002\u0010'\n\u0002\b\n\n\u0002\u0010\u001f\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004BI\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\f¢\u0006\u0004\b\u0003\u0010\rJ\t\u0010\u0017\u001a\u00020\u0001HÂ\u0003J\u0013\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001HÆ\u0001J\n\u0010\u0019\u001a\u00020\u001aH\u0096\u0081\u0004J\u0012\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0006H\u0096\u0081\u0004J\u0012\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u0006H\u0096\u0081\u0004J\u0014\u0010 \u001a\u00020\u001c2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0083\u0004J\u0014\u0010#\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001d\u001a\u00020\u0006H\u0096\u0083\u0004J\n\u0010$\u001a\u00020%HÖ\u0081\u0004J\n\u0010&\u001a\u00020\u001cH\u0096\u0081\u0004J\u001c\u0010'\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u0006H\u0097\u0081\bJ \u0010(\u001a\u00020\u001a2\u0014\u0010)\u001a\u0010\u0012\u0006\b\u0001\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\fH\u0096\u0081\u0004J\u0014\u0010*\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001d\u001a\u00020\u0006H\u0097\u0081\bJ\n\u0010+\u001a\u00020\u0006HÖ\u0081\u0004R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0007\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0011\u001a\u0004\b\u0012\u0010\u000fR\u001b\u0010\b\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010,\u001a\u0004\u0018\u00010%X\u0096\u000f¢\u0006\f\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001a\u00101\u001a\u0004\u0018\u00010\u0006X\u0096\u000f¢\u0006\f\u001a\u0004\b2\u0010\u000f\"\u0004\b3\u00104R%\u00105\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060706X\u0096\u0085\b¢\u0006\u0006\u001a\u0004\b8\u00109R\u0019\u0010:\u001a\b\u0012\u0004\u0012\u00020\u000606X\u0096\u0085\b¢\u0006\u0006\u001a\u0004\b;\u00109R\u001a\u0010\n\u001a\u0004\u0018\u00010\u0006X\u0096\u000f¢\u0006\f\u001a\u0004\b<\u0010\u000f\"\u0004\b=\u00104R\u0013\u0010>\u001a\u00020%X\u0096\u0085\b¢\u0006\u0006\u001a\u0004\b?\u0010@R\u0019\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00060BX\u0096\u0085\b¢\u0006\u0006\u001a\u0004\bC\u0010D¨\u0006E"}, d2 = {"Lorg/hildan/krossbow/stomp/headers/StompSubscribeHeaders;", "Lorg/hildan/krossbow/stomp/headers/StompHeaders;", "rawHeaders", "<init>", "(Lorg/hildan/krossbow/stomp/headers/StompHeaders;)V", "destination", "", "id", HeaderNames.ACK, "Lorg/hildan/krossbow/stomp/headers/AckMode;", HeaderNames.RECEIPT, "customHeaders", "", "(Ljava/lang/String;Ljava/lang/String;Lorg/hildan/krossbow/stomp/headers/AckMode;Ljava/lang/String;Ljava/util/Map;)V", "getDestination", "()Ljava/lang/String;", "destination$delegate", "Lorg/hildan/krossbow/stomp/headers/HeaderDelegate;", "getId", "id$delegate", "getAck", "()Lorg/hildan/krossbow/stomp/headers/AckMode;", "ack$delegate", "component1", "copy", "clear", "", "containsKey", "", "key", "containsValue", "value", "equals", "other", "", "get", "hashCode", "", "isEmpty", "put", "putAll", "from", ProductAction.ACTION_REMOVE, "toString", "contentLength", "getContentLength", "()Ljava/lang/Integer;", "setContentLength", "(Ljava/lang/Integer;)V", "contentType", "getContentType", "setContentType", "(Ljava/lang/String;)V", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "", "", "getEntries", "()Ljava/util/Set;", UserMetadata.KEYDATA_FILENAME, "getKeys", "getReceipt", "setReceipt", ContentDisposition.Parameters.Size, "getSize", "()I", "values", "", "getValues", "()Ljava/util/Collection;", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StompSubscribeHeaders implements StompHeaders {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {new PropertyReference1Impl(StompSubscribeHeaders.class, "destination", "getDestination()Ljava/lang/String;", 0), new PropertyReference1Impl(StompSubscribeHeaders.class, "id", "getId()Ljava/lang/String;", 0), new PropertyReference1Impl(StompSubscribeHeaders.class, HeaderNames.ACK, "getAck()Lorg/hildan/krossbow/stomp/headers/AckMode;", 0)};

    /* JADX INFO: renamed from: ack$delegate, reason: from kotlin metadata */
    private final HeaderDelegate ack;

    /* JADX INFO: renamed from: destination$delegate, reason: from kotlin metadata */
    private final HeaderDelegate destination;

    /* JADX INFO: renamed from: id$delegate, reason: from kotlin metadata */
    private final HeaderDelegate id;
    private final StompHeaders rawHeaders;

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final StompHeaders getRawHeaders() {
        return this.rawHeaders;
    }

    public static /* synthetic */ StompSubscribeHeaders copy$default(StompSubscribeHeaders stompSubscribeHeaders, StompHeaders stompHeaders, int i, Object obj) {
        if ((i & 1) != 0) {
            stompHeaders = stompSubscribeHeaders.rawHeaders;
        }
        return stompSubscribeHeaders.copy(stompHeaders);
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

    public final StompSubscribeHeaders copy(StompHeaders rawHeaders) {
        Intrinsics.checkNotNullParameter(rawHeaders, "rawHeaders");
        return new StompSubscribeHeaders(rawHeaders);
    }

    @Override // java.util.Map
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof StompSubscribeHeaders) && Intrinsics.areEqual(this.rawHeaders, ((StompSubscribeHeaders) other).rawHeaders);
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
        return "StompSubscribeHeaders(rawHeaders=" + this.rawHeaders + ")";
    }

    public StompSubscribeHeaders(StompHeaders rawHeaders) {
        Intrinsics.checkNotNullParameter(rawHeaders, "rawHeaders");
        this.rawHeaders = rawHeaders;
        this.destination = HeaderDelegatesKt.header$default(null, 1, null);
        this.id = HeaderDelegatesKt.header$default(null, 1, null);
        final AckMode ackMode = AckMode.AUTO;
        this.ack = new HeaderDelegate(null, new Function2<String, String, AckMode>() { // from class: org.hildan.krossbow.stomp.headers.StompSubscribeHeaders$special$$inlined$optionalHeader$default$1
            /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, org.hildan.krossbow.stomp.headers.AckMode] */
            @Override // kotlin.jvm.functions.Function2
            public final AckMode invoke(String str, String str2) {
                AckMode ackModeFromHeader;
                Intrinsics.checkNotNullParameter(str2, "<unused var>");
                return (str == null || (ackModeFromHeader = AckMode.INSTANCE.fromHeader(str)) == null) ? ackMode : ackModeFromHeader;
            }
        });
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

    public final String getDestination() {
        return (String) this.destination.getValue2((StompHeaders) this, $$delegatedProperties[0]);
    }

    public final String getId() {
        return (String) this.id.getValue2((StompHeaders) this, $$delegatedProperties[1]);
    }

    public final AckMode getAck() {
        return (AckMode) this.ack.getValue2((StompHeaders) this, $$delegatedProperties[2]);
    }

    public /* synthetic */ StompSubscribeHeaders(String str, String str2, AckMode ackMode, String str3, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? AckMode.AUTO : ackMode, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? MapsKt.emptyMap() : map);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StompSubscribeHeaders(String destination, String str, AckMode ack, String str2, Map<String, String> customHeaders) {
        this(StompHeadersKt.headersOf(new Pair[]{TuplesKt.to("destination", destination), TuplesKt.to("id", str), TuplesKt.to(HeaderNames.ACK, ack.getHeaderValue()), TuplesKt.to(HeaderNames.RECEIPT, str2)}, customHeaders));
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(ack, "ack");
        Intrinsics.checkNotNullParameter(customHeaders, "customHeaders");
    }
}
