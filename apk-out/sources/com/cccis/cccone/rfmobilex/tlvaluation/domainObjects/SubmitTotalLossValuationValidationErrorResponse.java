package com.cccis.cccone.rfmobilex.tlvaluation.domainObjects;

import androidx.core.app.NotificationCompat;
import io.ktor.http.LinkHeader;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;

/* JADX INFO: compiled from: SubmitTotalLossValuationValidationErrorResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 12\u00020\u0001:\u000212BS\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u001a\b\u0002\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\t0\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fB_\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u001a\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\t\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u000b\u0010\u0010J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0015J\u001b\u0010 \u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\t0\bHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003JZ\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u001a\b\u0002\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\t0\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010#J\u0014\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010'\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010(\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u00002\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/H\u0001¢\u0006\u0002\b0R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R#\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\t8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u00063"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/SubmitTotalLossValuationValidationErrorResponse;", "", "type", "", LinkHeader.Parameters.Title, NotificationCompat.CATEGORY_STATUS, "", "errors", "", "", "traceId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/Map;Ljava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/Map;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getType", "()Ljava/lang/String;", "getTitle", "getStatus", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getErrors", "()Ljava/util/Map;", "getTraceId", "errorMessages", "getErrorMessages", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/Map;Ljava/lang/String;)Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/SubmitTotalLossValuationValidationErrorResponse;", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$tlvaluation", "Companion", "$serializer", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class SubmitTotalLossValuationValidationErrorResponse {
    private final Map<String, List<String>> errors;
    private final Integer status;
    private final String title;
    private final String traceId;
    private final String type;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.SubmitTotalLossValuationValidationErrorResponse$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SubmitTotalLossValuationValidationErrorResponse._childSerializers$_anonymous_();
        }
    }), null};

    public SubmitTotalLossValuationValidationErrorResponse() {
        this((String) null, (String) null, (Integer) null, (Map) null, (String) null, 31, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new LinkedHashMapSerializer(StringSerializer.INSTANCE, new ArrayListSerializer(StringSerializer.INSTANCE));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SubmitTotalLossValuationValidationErrorResponse copy$default(SubmitTotalLossValuationValidationErrorResponse submitTotalLossValuationValidationErrorResponse, String str, String str2, Integer num, Map map, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = submitTotalLossValuationValidationErrorResponse.type;
        }
        if ((i & 2) != 0) {
            str2 = submitTotalLossValuationValidationErrorResponse.title;
        }
        if ((i & 4) != 0) {
            num = submitTotalLossValuationValidationErrorResponse.status;
        }
        if ((i & 8) != 0) {
            map = submitTotalLossValuationValidationErrorResponse.errors;
        }
        if ((i & 16) != 0) {
            str3 = submitTotalLossValuationValidationErrorResponse.traceId;
        }
        String str4 = str3;
        Integer num2 = num;
        return submitTotalLossValuationValidationErrorResponse.copy(str, str2, num2, map, str4);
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
    public final Integer getStatus() {
        return this.status;
    }

    public final Map<String, List<String>> component4() {
        return this.errors;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTraceId() {
        return this.traceId;
    }

    public final SubmitTotalLossValuationValidationErrorResponse copy(String type, String title, Integer status, Map<String, ? extends List<String>> errors, String traceId) {
        Intrinsics.checkNotNullParameter(errors, "errors");
        return new SubmitTotalLossValuationValidationErrorResponse(type, title, status, errors, traceId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubmitTotalLossValuationValidationErrorResponse)) {
            return false;
        }
        SubmitTotalLossValuationValidationErrorResponse submitTotalLossValuationValidationErrorResponse = (SubmitTotalLossValuationValidationErrorResponse) other;
        return Intrinsics.areEqual(this.type, submitTotalLossValuationValidationErrorResponse.type) && Intrinsics.areEqual(this.title, submitTotalLossValuationValidationErrorResponse.title) && Intrinsics.areEqual(this.status, submitTotalLossValuationValidationErrorResponse.status) && Intrinsics.areEqual(this.errors, submitTotalLossValuationValidationErrorResponse.errors) && Intrinsics.areEqual(this.traceId, submitTotalLossValuationValidationErrorResponse.traceId);
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.status;
        int iHashCode3 = (((iHashCode2 + (num == null ? 0 : num.hashCode())) * 31) + this.errors.hashCode()) * 31;
        String str3 = this.traceId;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "SubmitTotalLossValuationValidationErrorResponse(type=" + this.type + ", title=" + this.title + ", status=" + this.status + ", errors=" + this.errors + ", traceId=" + this.traceId + ")";
    }

    public /* synthetic */ SubmitTotalLossValuationValidationErrorResponse(int i, String str, String str2, Integer num, Map map, String str3, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.type = null;
        } else {
            this.type = str;
        }
        if ((i & 2) == 0) {
            this.title = null;
        } else {
            this.title = str2;
        }
        if ((i & 4) == 0) {
            this.status = null;
        } else {
            this.status = num;
        }
        if ((i & 8) == 0) {
            this.errors = MapsKt.emptyMap();
        } else {
            this.errors = map;
        }
        if ((i & 16) == 0) {
            this.traceId = null;
        } else {
            this.traceId = str3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SubmitTotalLossValuationValidationErrorResponse(String str, String str2, Integer num, Map<String, ? extends List<String>> errors, String str3) {
        Intrinsics.checkNotNullParameter(errors, "errors");
        this.type = str;
        this.title = str2;
        this.status = num;
        this.errors = errors;
        this.traceId = str3;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$tlvaluation(SubmitTotalLossValuationValidationErrorResponse self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.type != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.type);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.title != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.title);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.status != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, IntSerializer.INSTANCE, self.status);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.errors, MapsKt.emptyMap())) {
            output.encodeSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.errors);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 4) && self.traceId == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.traceId);
    }

    public final String getType() {
        return this.type;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public /* synthetic */ SubmitTotalLossValuationValidationErrorResponse(String str, String str2, Integer num, Map map, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : num, (i & 8) != 0 ? MapsKt.emptyMap() : map, (i & 16) != 0 ? null : str3);
    }

    public final Map<String, List<String>> getErrors() {
        return this.errors;
    }

    public final String getTraceId() {
        return this.traceId;
    }

    public final List<String> getErrorMessages() {
        return CollectionsKt.flatten(this.errors.values());
    }

    /* JADX INFO: compiled from: SubmitTotalLossValuationValidationErrorResponse.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/SubmitTotalLossValuationValidationErrorResponse$Companion;", "", "<init>", "()V", "fromJson", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/SubmitTotalLossValuationValidationErrorResponse;", "value", "", "serializer", "Lkotlinx/serialization/KSerializer;", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<SubmitTotalLossValuationValidationErrorResponse> serializer() {
            return SubmitTotalLossValuationValidationErrorResponse$$serializer.INSTANCE;
        }

        public final SubmitTotalLossValuationValidationErrorResponse fromJson(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            Json jsonJson$default = JsonKt.Json$default(null, new Function1() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.SubmitTotalLossValuationValidationErrorResponse$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SubmitTotalLossValuationValidationErrorResponse.Companion.fromJson$lambda$0((JsonBuilder) obj);
                }
            }, 1, null);
            try {
                jsonJson$default.getSerializersModule();
                return (SubmitTotalLossValuationValidationErrorResponse) jsonJson$default.decodeFromString(BuiltinSerializersKt.getNullable(SubmitTotalLossValuationValidationErrorResponse.INSTANCE.serializer()), value);
            } catch (Exception unused) {
                return null;
            }
        }

        static final Unit fromJson$lambda$0(JsonBuilder Json) {
            Intrinsics.checkNotNullParameter(Json, "$this$Json");
            Json.setLenient(true);
            Json.setIgnoreUnknownKeys(true);
            return Unit.INSTANCE;
        }
    }
}
