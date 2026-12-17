package com.cccis.cccone.domainObjects.rfcloud;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import sdk.pendo.io.network.responses.AuthTokenErrorResponse;

/* JADX INFO: compiled from: ApiResult.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 .*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0002-.B+\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\n\u0010\u000bB?\b\u0010\u0012\u0006\u0010\f\u001a\u00020\b\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00018\u0000\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u000fJ\t\u0010\u0019\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00018\u0000HÆ\u0003¢\u0006\u0002\u0010\u0017J@\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00018\u0000HÆ\u0001¢\u0006\u0002\u0010\u001eJ\u0014\u0010\u001f\u001a\u00020\u00042\b\u0010 \u001a\u0004\u0018\u00010\u0002HÖ\u0083\u0004J\n\u0010!\u001a\u00020\bHÖ\u0081\u0004J\n\u0010\"\u001a\u00020\u0006HÖ\u0081\u0004JE\u0010#\u001a\u00020$\"\n\b\u0001\u0010\u0001*\u0004\u0018\u00010\u00022\f\u0010%\u001a\b\u0012\u0004\u0012\u0002H\u00010\u00002\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\f\u0010*\u001a\b\u0012\u0004\u0012\u0002H\u00010+H\u0001¢\u0006\u0002\b,R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\t\u001a\u0004\u0018\u00018\u0000¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017¨\u0006/"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/ApiResult;", "T", "", "hasError", "", AuthTokenErrorResponse.AUTHTOKEN_ERROR_MESSAGE, "", "errorCode", "", "response", "<init>", "(ZLjava/lang/String;ILjava/lang/Object;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IZLjava/lang/String;ILjava/lang/Object;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getHasError", "()Z", "getErrorMessage", "()Ljava/lang/String;", "getErrorCode", "()I", "getResponse", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "component2", "component3", "component4", "copy", "(ZLjava/lang/String;ILjava/lang/Object;)Lcom/cccis/cccone/domainObjects/rfcloud/ApiResult;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "typeSerial0", "Lkotlinx/serialization/KSerializer;", "write$Self$domainObjects", "$serializer", "Companion", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class ApiResult<T> {
    private static final SerialDescriptor $cachedDescriptor;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int errorCode;
    private final String errorMessage;
    private final boolean hasError;
    private final T response;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ApiResult copy$default(ApiResult apiResult, boolean z, String str, int i, Object obj, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            z = apiResult.hasError;
        }
        if ((i2 & 2) != 0) {
            str = apiResult.errorMessage;
        }
        if ((i2 & 4) != 0) {
            i = apiResult.errorCode;
        }
        if ((i2 & 8) != 0) {
            obj = apiResult.response;
        }
        return apiResult.copy(z, str, i, obj);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getHasError() {
        return this.hasError;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getErrorCode() {
        return this.errorCode;
    }

    public final T component4() {
        return this.response;
    }

    public final ApiResult<T> copy(boolean hasError, String errorMessage, int errorCode, T response) {
        return new ApiResult<>(hasError, errorMessage, errorCode, response);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApiResult)) {
            return false;
        }
        ApiResult apiResult = (ApiResult) other;
        return this.hasError == apiResult.hasError && Intrinsics.areEqual(this.errorMessage, apiResult.errorMessage) && this.errorCode == apiResult.errorCode && Intrinsics.areEqual(this.response, apiResult.response);
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.hasError) * 31;
        String str = this.errorMessage;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.errorCode)) * 31;
        T t = this.response;
        return iHashCode2 + (t != null ? t.hashCode() : 0);
    }

    public String toString() {
        return "ApiResult(hasError=" + this.hasError + ", errorMessage=" + this.errorMessage + ", errorCode=" + this.errorCode + ", response=" + this.response + ")";
    }

    /* JADX INFO: compiled from: ApiResult.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00070\u00060\u0005\"\u0004\b\u0001\u0010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00070\u0005¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/ApiResult$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/domainObjects/rfcloud/ApiResult;", "T", "typeSerial0", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final <T> KSerializer<ApiResult<T>> serializer(KSerializer<T> typeSerial0) {
            Intrinsics.checkNotNullParameter(typeSerial0, "typeSerial0");
            return new ApiResult$$serializer(typeSerial0);
        }
    }

    static {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.cccis.cccone.domainObjects.rfcloud.ApiResult", null, 4);
        pluginGeneratedSerialDescriptor.addElement("hasError", false);
        pluginGeneratedSerialDescriptor.addElement(AuthTokenErrorResponse.AUTHTOKEN_ERROR_MESSAGE, false);
        pluginGeneratedSerialDescriptor.addElement("errorCode", false);
        pluginGeneratedSerialDescriptor.addElement("response", false);
        $cachedDescriptor = pluginGeneratedSerialDescriptor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ApiResult(int i, boolean z, String str, int i2, Object obj, SerializationConstructorMarker serializationConstructorMarker) {
        if (15 != (i & 15)) {
            PluginExceptionsKt.throwMissingFieldException(i, 15, $cachedDescriptor);
        }
        this.hasError = z;
        this.errorMessage = str;
        this.errorCode = i2;
        this.response = obj;
    }

    public ApiResult(boolean z, String str, int i, T t) {
        this.hasError = z;
        this.errorMessage = str;
        this.errorCode = i;
        this.response = t;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$domainObjects(ApiResult self, CompositeEncoder output, SerialDescriptor serialDesc, KSerializer typeSerial0) {
        output.encodeBooleanElement(serialDesc, 0, self.hasError);
        output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.errorMessage);
        output.encodeIntElement(serialDesc, 2, self.errorCode);
        output.encodeNullableSerializableElement(serialDesc, 3, typeSerial0, self.response);
    }

    public final boolean getHasError() {
        return this.hasError;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final T getResponse() {
        return this.response;
    }
}
