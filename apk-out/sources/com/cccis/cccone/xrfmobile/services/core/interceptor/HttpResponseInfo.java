package com.cccis.cccone.xrfmobile.services.core.interceptor;

import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;

/* JADX INFO: compiled from: InterceptorCommands.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 &2\u00020\u0001:\u0002&'B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tBA\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\rJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J5\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00002\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0001¢\u0006\u0002\b%R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000f¨\u0006("}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/core/interceptor/HttpResponseInfo;", "", "responseBody", "", "statusCode", "", "mimeType", "clientIpAddress", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getResponseBody", "()Ljava/lang/String;", "getStatusCode", "()I", "getMimeType", "getClientIpAddress", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$services", "Companion", "$serializer", "services"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class HttpResponseInfo {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String clientIpAddress;
    private final String mimeType;
    private final String responseBody;
    private final int statusCode;

    public static /* synthetic */ HttpResponseInfo copy$default(HttpResponseInfo httpResponseInfo, String str, int i, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = httpResponseInfo.responseBody;
        }
        if ((i2 & 2) != 0) {
            i = httpResponseInfo.statusCode;
        }
        if ((i2 & 4) != 0) {
            str2 = httpResponseInfo.mimeType;
        }
        if ((i2 & 8) != 0) {
            str3 = httpResponseInfo.clientIpAddress;
        }
        return httpResponseInfo.copy(str, i, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getResponseBody() {
        return this.responseBody;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getStatusCode() {
        return this.statusCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMimeType() {
        return this.mimeType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getClientIpAddress() {
        return this.clientIpAddress;
    }

    public final HttpResponseInfo copy(String responseBody, int statusCode, String mimeType, String clientIpAddress) {
        Intrinsics.checkNotNullParameter(responseBody, "responseBody");
        return new HttpResponseInfo(responseBody, statusCode, mimeType, clientIpAddress);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HttpResponseInfo)) {
            return false;
        }
        HttpResponseInfo httpResponseInfo = (HttpResponseInfo) other;
        return Intrinsics.areEqual(this.responseBody, httpResponseInfo.responseBody) && this.statusCode == httpResponseInfo.statusCode && Intrinsics.areEqual(this.mimeType, httpResponseInfo.mimeType) && Intrinsics.areEqual(this.clientIpAddress, httpResponseInfo.clientIpAddress);
    }

    public int hashCode() {
        int iHashCode = ((this.responseBody.hashCode() * 31) + Integer.hashCode(this.statusCode)) * 31;
        String str = this.mimeType;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.clientIpAddress;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "HttpResponseInfo(responseBody=" + this.responseBody + ", statusCode=" + this.statusCode + ", mimeType=" + this.mimeType + ", clientIpAddress=" + this.clientIpAddress + ")";
    }

    public /* synthetic */ HttpResponseInfo(int i, String str, int i2, String str2, String str3, SerializationConstructorMarker serializationConstructorMarker) {
        if (15 != (i & 15)) {
            PluginExceptionsKt.throwMissingFieldException(i, 15, HttpResponseInfo$$serializer.INSTANCE.getDescriptor());
        }
        this.responseBody = str;
        this.statusCode = i2;
        this.mimeType = str2;
        this.clientIpAddress = str3;
    }

    public HttpResponseInfo(String responseBody, int i, String str, String str2) {
        Intrinsics.checkNotNullParameter(responseBody, "responseBody");
        this.responseBody = responseBody;
        this.statusCode = i;
        this.mimeType = str;
        this.clientIpAddress = str2;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$services(HttpResponseInfo self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.responseBody);
        output.encodeIntElement(serialDesc, 1, self.statusCode);
        output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.mimeType);
        output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.clientIpAddress);
    }

    public final String getResponseBody() {
        return this.responseBody;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getMimeType() {
        return this.mimeType;
    }

    /* JADX INFO: compiled from: InterceptorCommands.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/core/interceptor/HttpResponseInfo$Companion;", "", "<init>", "()V", "fromJson", "Lcom/cccis/cccone/xrfmobile/services/core/interceptor/HttpResponseInfo;", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "", "serializer", "Lkotlinx/serialization/KSerializer;", "services"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<HttpResponseInfo> serializer() {
            return HttpResponseInfo$$serializer.INSTANCE;
        }

        public final HttpResponseInfo fromJson(String data) throws Exception {
            Intrinsics.checkNotNullParameter(data, "data");
            Json.Companion companion = Json.INSTANCE;
            companion.getSerializersModule();
            return (HttpResponseInfo) companion.decodeFromString(HttpResponseInfo.INSTANCE.serializer(), data);
        }
    }

    public final String getClientIpAddress() {
        return this.clientIpAddress;
    }
}
