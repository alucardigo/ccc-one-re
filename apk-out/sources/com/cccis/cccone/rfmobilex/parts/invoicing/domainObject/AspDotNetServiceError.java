package com.cccis.cccone.rfmobilex.parts.invoicing.domainObject;

import androidx.core.app.NotificationCompat;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;

/* JADX INFO: compiled from: PartsServiceErrorResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 ,2\u00020\u0001:\u0002,-B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bBS\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u000fJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003JE\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\"\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010#\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00002\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0001¢\u0006\u0002\b+R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011¨\u0006."}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/AspDotNetServiceError;", "", "type", "", LinkHeader.Parameters.Title, NotificationCompat.CATEGORY_STATUS, "", ProductAction.ACTION_DETAIL, "errorCode", "traceId", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getType", "()Ljava/lang/String;", "getTitle", "getStatus", "()I", "getDetail", "getErrorCode", "getTraceId", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$parts", "Companion", "$serializer", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class AspDotNetServiceError {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String detail;
    private final int errorCode;
    private final int status;
    private final String title;
    private final String traceId;
    private final String type;

    public static /* synthetic */ AspDotNetServiceError copy$default(AspDotNetServiceError aspDotNetServiceError, String str, String str2, int i, String str3, int i2, String str4, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = aspDotNetServiceError.type;
        }
        if ((i3 & 2) != 0) {
            str2 = aspDotNetServiceError.title;
        }
        if ((i3 & 4) != 0) {
            i = aspDotNetServiceError.status;
        }
        if ((i3 & 8) != 0) {
            str3 = aspDotNetServiceError.detail;
        }
        if ((i3 & 16) != 0) {
            i2 = aspDotNetServiceError.errorCode;
        }
        if ((i3 & 32) != 0) {
            str4 = aspDotNetServiceError.traceId;
        }
        int i4 = i2;
        String str5 = str4;
        return aspDotNetServiceError.copy(str, str2, i, str3, i4, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDetail() {
        return this.detail;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getErrorCode() {
        return this.errorCode;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTraceId() {
        return this.traceId;
    }

    public final AspDotNetServiceError copy(String type, String title, int status, String detail, int errorCode, String traceId) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(detail, "detail");
        Intrinsics.checkNotNullParameter(traceId, "traceId");
        return new AspDotNetServiceError(type, title, status, detail, errorCode, traceId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AspDotNetServiceError)) {
            return false;
        }
        AspDotNetServiceError aspDotNetServiceError = (AspDotNetServiceError) other;
        return Intrinsics.areEqual(this.type, aspDotNetServiceError.type) && Intrinsics.areEqual(this.title, aspDotNetServiceError.title) && this.status == aspDotNetServiceError.status && Intrinsics.areEqual(this.detail, aspDotNetServiceError.detail) && this.errorCode == aspDotNetServiceError.errorCode && Intrinsics.areEqual(this.traceId, aspDotNetServiceError.traceId);
    }

    public int hashCode() {
        return (((((((((this.type.hashCode() * 31) + this.title.hashCode()) * 31) + Integer.hashCode(this.status)) * 31) + this.detail.hashCode()) * 31) + Integer.hashCode(this.errorCode)) * 31) + this.traceId.hashCode();
    }

    public String toString() {
        return "AspDotNetServiceError(type=" + this.type + ", title=" + this.title + ", status=" + this.status + ", detail=" + this.detail + ", errorCode=" + this.errorCode + ", traceId=" + this.traceId + ")";
    }

    public /* synthetic */ AspDotNetServiceError(int i, String str, String str2, int i2, String str3, int i3, String str4, SerializationConstructorMarker serializationConstructorMarker) {
        if (63 != (i & 63)) {
            PluginExceptionsKt.throwMissingFieldException(i, 63, AspDotNetServiceError$$serializer.INSTANCE.getDescriptor());
        }
        this.type = str;
        this.title = str2;
        this.status = i2;
        this.detail = str3;
        this.errorCode = i3;
        this.traceId = str4;
    }

    public AspDotNetServiceError(String type, String title, int i, String detail, int i2, String traceId) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(detail, "detail");
        Intrinsics.checkNotNullParameter(traceId, "traceId");
        this.type = type;
        this.title = title;
        this.status = i;
        this.detail = detail;
        this.errorCode = i2;
        this.traceId = traceId;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$parts(AspDotNetServiceError self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.type);
        output.encodeStringElement(serialDesc, 1, self.title);
        output.encodeIntElement(serialDesc, 2, self.status);
        output.encodeStringElement(serialDesc, 3, self.detail);
        output.encodeIntElement(serialDesc, 4, self.errorCode);
        output.encodeStringElement(serialDesc, 5, self.traceId);
    }

    public final String getType() {
        return this.type;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getDetail() {
        return this.detail;
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final String getTraceId() {
        return this.traceId;
    }

    /* JADX INFO: compiled from: PartsServiceErrorResponse.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/AspDotNetServiceError$Companion;", "", "<init>", "()V", "fromJson", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/AspDotNetServiceError;", "value", "", "serializer", "Lkotlinx/serialization/KSerializer;", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<AspDotNetServiceError> serializer() {
            return AspDotNetServiceError$$serializer.INSTANCE;
        }

        public final AspDotNetServiceError fromJson(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            Json jsonJson$default = JsonKt.Json$default(null, new Function1() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.AspDotNetServiceError$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AspDotNetServiceError.Companion.fromJson$lambda$0((JsonBuilder) obj);
                }
            }, 1, null);
            try {
                jsonJson$default.getSerializersModule();
                return (AspDotNetServiceError) jsonJson$default.decodeFromString(BuiltinSerializersKt.getNullable(AspDotNetServiceError.INSTANCE.serializer()), value);
            } catch (Exception unused) {
                return null;
            }
        }

        static final Unit fromJson$lambda$0(JsonBuilder Json) {
            Intrinsics.checkNotNullParameter(Json, "$this$Json");
            Json.setLenient(true);
            return Unit.INSTANCE;
        }
    }
}
