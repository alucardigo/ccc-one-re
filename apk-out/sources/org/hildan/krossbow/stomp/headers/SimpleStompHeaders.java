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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.markers.KMutableMap;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: StompHeaders.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0010'\n\u0002\b\b\n\u0002\u0010\u001f\n\u0002\b\u0003\b\u0082\b\u0018\u00002\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002B\u001b\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002HÂ\u0003J\u001f\u0010\u001b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001J\n\u0010\u001c\u001a\u00020\u001dH\u0096\u0081\u0004J\u0012\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0003H\u0096\u0081\u0004J\u0012\u0010!\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\u0003H\u0096\u0081\u0004J\u0014\u0010#\u001a\u00020\u001f2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0083\u0004J\u0014\u0010&\u001a\u0004\u0018\u00010\u00032\u0006\u0010 \u001a\u00020\u0003H\u0096\u0083\u0004J\n\u0010'\u001a\u00020\bHÖ\u0081\u0004J\n\u0010(\u001a\u00020\u001fH\u0096\u0081\u0004J\u001c\u0010)\u001a\u0004\u0018\u00010\u00032\u0006\u0010 \u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u0003H\u0097\u0081\bJ \u0010*\u001a\u00020\u001d2\u0014\u0010+\u001a\u0010\u0012\u0006\b\u0001\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030,H\u0096\u0081\u0004J\u0014\u0010-\u001a\u0004\u0018\u00010\u00032\u0006\u0010 \u001a\u00020\u0003H\u0097\u0081\bJ\n\u0010.\u001a\u00020\u0003HÖ\u0081\u0004R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R/\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\b8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR/\u0010\u0010\u001a\u0004\u0018\u00010\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u00038V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\u000f\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R/\u0010\u0016\u001a\u0004\u0018\u00010\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u00038V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0019\u0010\u000f\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b\u0018\u0010\u0014R%\u0010/\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030100X\u0096\u0085\b¢\u0006\u0006\u001a\u0004\b2\u00103R\u0019\u00104\u001a\b\u0012\u0004\u0012\u00020\u000300X\u0096\u0085\b¢\u0006\u0006\u001a\u0004\b5\u00103R\u0013\u00106\u001a\u00020\bX\u0096\u0085\b¢\u0006\u0006\u001a\u0004\b7\u00108R\u0019\u00109\u001a\b\u0012\u0004\u0012\u00020\u00030:X\u0096\u0085\b¢\u0006\u0006\u001a\u0004\b;\u0010<¨\u0006="}, d2 = {"Lorg/hildan/krossbow/stomp/headers/SimpleStompHeaders;", "Lorg/hildan/krossbow/stomp/headers/StompHeaders;", "", "", "headers", "<init>", "(Ljava/util/Map;)V", "<set-?>", "", "contentLength", "getContentLength", "()Ljava/lang/Integer;", "setContentLength", "(Ljava/lang/Integer;)V", "contentLength$delegate", "Lorg/hildan/krossbow/stomp/headers/MutableHeaderDelegate;", "contentType", "getContentType", "()Ljava/lang/String;", "setContentType", "(Ljava/lang/String;)V", "contentType$delegate", HeaderNames.RECEIPT, "getReceipt", "setReceipt", "receipt$delegate", "component1", "copy", "clear", "", "containsKey", "", "key", "containsValue", "value", "equals", "other", "", "get", "hashCode", "isEmpty", "put", "putAll", "from", "", ProductAction.ACTION_REMOVE, "toString", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "", "", "getEntries", "()Ljava/util/Set;", UserMetadata.KEYDATA_FILENAME, "getKeys", ContentDisposition.Parameters.Size, "getSize", "()I", "values", "", "getValues", "()Ljava/util/Collection;", "FrameworkStompClient"}, k = 1, mv = {2, 3, 0}, xi = 48)
final /* data */ class SimpleStompHeaders implements StompHeaders, Map<String, String>, KMutableMap {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {new MutablePropertyReference1Impl(SimpleStompHeaders.class, "contentLength", "getContentLength()Ljava/lang/Integer;", 0), new MutablePropertyReference1Impl(SimpleStompHeaders.class, "contentType", "getContentType()Ljava/lang/String;", 0), new MutablePropertyReference1Impl(SimpleStompHeaders.class, HeaderNames.RECEIPT, "getReceipt()Ljava/lang/String;", 0)};

    /* JADX INFO: renamed from: contentLength$delegate, reason: from kotlin metadata */
    private final MutableHeaderDelegate contentLength;

    /* JADX INFO: renamed from: contentType$delegate, reason: from kotlin metadata */
    private final MutableHeaderDelegate contentType;
    private final Map<String, String> headers;

    /* JADX INFO: renamed from: receipt$delegate, reason: from kotlin metadata */
    private final MutableHeaderDelegate receipt;

    private final Map<String, String> component1() {
        return this.headers;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SimpleStompHeaders copy$default(SimpleStompHeaders simpleStompHeaders, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            map = simpleStompHeaders.headers;
        }
        return simpleStompHeaders.copy(map);
    }

    @Override // java.util.Map
    public void clear() {
        this.headers.clear();
    }

    public boolean containsKey(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.headers.containsKey(key);
    }

    public boolean containsValue(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return this.headers.containsValue(value);
    }

    public final SimpleStompHeaders copy(Map<String, String> headers) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        return new SimpleStompHeaders(headers);
    }

    @Override // java.util.Map
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SimpleStompHeaders) && Intrinsics.areEqual(this.headers, ((SimpleStompHeaders) other).headers);
    }

    public String get(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.headers.get(key);
    }

    public Set<Map.Entry<String, String>> getEntries() {
        return this.headers.entrySet();
    }

    public Set<String> getKeys() {
        return this.headers.keySet();
    }

    public int getSize() {
        return this.headers.size();
    }

    public Collection<String> getValues() {
        return this.headers.values();
    }

    @Override // java.util.Map
    public int hashCode() {
        return this.headers.hashCode();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.headers.isEmpty();
    }

    @Override // java.util.Map
    @IgnorableReturnValue
    public String put(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        return this.headers.put(key, value);
    }

    @Override // java.util.Map
    public void putAll(Map<? extends String, ? extends String> from) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.headers.putAll(from);
    }

    @IgnorableReturnValue
    public String remove(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.headers.remove(key);
    }

    public String toString() {
        return "SimpleStompHeaders(headers=" + this.headers + ")";
    }

    public SimpleStompHeaders(Map<String, String> headers) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.headers = headers;
        this.contentLength = HeaderDelegatesKt.mutableOptionalIntHeader$default(HeaderNames.CONTENT_LENGTH, null, 2, null);
        this.contentType = HeaderDelegatesKt.mutableOptionalHeader$default(HeaderNames.CONTENT_TYPE, null, 2, null);
        this.receipt = HeaderDelegatesKt.mutableOptionalHeader$default(HeaderNames.RECEIPT, null, 2, null);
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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.hildan.krossbow.stomp.headers.StompHeaders
    public Integer getContentLength() {
        return (Integer) this.contentLength.getValue2((StompHeaders) this, $$delegatedProperties[0]);
    }

    @Override // org.hildan.krossbow.stomp.headers.StompHeaders
    public void setContentLength(Integer num) {
        this.contentLength.setValue2((StompHeaders) this, $$delegatedProperties[0], num);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.hildan.krossbow.stomp.headers.StompHeaders
    public String getContentType() {
        return (String) this.contentType.getValue2((StompHeaders) this, $$delegatedProperties[1]);
    }

    @Override // org.hildan.krossbow.stomp.headers.StompHeaders
    public void setContentType(String str) {
        this.contentType.setValue2((StompHeaders) this, $$delegatedProperties[1], str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.hildan.krossbow.stomp.headers.StompHeaders
    public String getReceipt() {
        return (String) this.receipt.getValue2((StompHeaders) this, $$delegatedProperties[2]);
    }

    @Override // org.hildan.krossbow.stomp.headers.StompHeaders
    public void setReceipt(String str) {
        this.receipt.setValue2((StompHeaders) this, $$delegatedProperties[2], str);
    }
}
