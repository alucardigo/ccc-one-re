package com.cccis.cccone.rfmobilex.parts.invoicing.domainObject;

import androidx.core.app.NotificationCompat;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;

/* JADX INFO: compiled from: PartsServiceErrorResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0002\"#B#\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bB5\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J%\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\nHÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0001¢\u0006\u0002\b!R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006$"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/PartsServiceDetailErrorResponse;", "", NotificationCompat.CATEGORY_STATUS, "", "errors", "", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/PartsServiceErrors;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getStatus", "()Ljava/lang/String;", "getErrors", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$parts", "Companion", "$serializer", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class PartsServiceDetailErrorResponse {
    private final List<PartsServiceErrors> errors;
    private final String status;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.PartsServiceDetailErrorResponse$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PartsServiceDetailErrorResponse._childSerializers$_anonymous_();
        }
    })};

    /* JADX WARN: Multi-variable type inference failed */
    public PartsServiceDetailErrorResponse() {
        this((String) null, (List) (0 == true ? 1 : 0), 3, (DefaultConstructorMarker) (0 == true ? 1 : 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(PartsServiceErrors$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PartsServiceDetailErrorResponse copy$default(PartsServiceDetailErrorResponse partsServiceDetailErrorResponse, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = partsServiceDetailErrorResponse.status;
        }
        if ((i & 2) != 0) {
            list = partsServiceDetailErrorResponse.errors;
        }
        return partsServiceDetailErrorResponse.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    public final List<PartsServiceErrors> component2() {
        return this.errors;
    }

    public final PartsServiceDetailErrorResponse copy(String status, List<PartsServiceErrors> errors) {
        Intrinsics.checkNotNullParameter(errors, "errors");
        return new PartsServiceDetailErrorResponse(status, errors);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PartsServiceDetailErrorResponse)) {
            return false;
        }
        PartsServiceDetailErrorResponse partsServiceDetailErrorResponse = (PartsServiceDetailErrorResponse) other;
        return Intrinsics.areEqual(this.status, partsServiceDetailErrorResponse.status) && Intrinsics.areEqual(this.errors, partsServiceDetailErrorResponse.errors);
    }

    public int hashCode() {
        String str = this.status;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.errors.hashCode();
    }

    public String toString() {
        return "PartsServiceDetailErrorResponse(status=" + this.status + ", errors=" + this.errors + ")";
    }

    public /* synthetic */ PartsServiceDetailErrorResponse(int i, String str, List list, SerializationConstructorMarker serializationConstructorMarker) {
        this.status = (i & 1) == 0 ? null : str;
        if ((i & 2) == 0) {
            this.errors = CollectionsKt.emptyList();
        } else {
            this.errors = list;
        }
    }

    public PartsServiceDetailErrorResponse(String str, List<PartsServiceErrors> errors) {
        Intrinsics.checkNotNullParameter(errors, "errors");
        this.status = str;
        this.errors = errors;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$parts(PartsServiceDetailErrorResponse self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.status != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.status);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 1) && Intrinsics.areEqual(self.errors, CollectionsKt.emptyList())) {
            return;
        }
        output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.errors);
    }

    public final String getStatus() {
        return this.status;
    }

    public /* synthetic */ PartsServiceDetailErrorResponse(String str, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final List<PartsServiceErrors> getErrors() {
        return this.errors;
    }

    /* JADX INFO: compiled from: PartsServiceErrorResponse.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/PartsServiceDetailErrorResponse$Companion;", "", "<init>", "()V", "fromJson", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/PartsServiceDetailErrorResponse;", "value", "", "serializer", "Lkotlinx/serialization/KSerializer;", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<PartsServiceDetailErrorResponse> serializer() {
            return PartsServiceDetailErrorResponse$$serializer.INSTANCE;
        }

        public final PartsServiceDetailErrorResponse fromJson(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            Json jsonJson$default = JsonKt.Json$default(null, new Function1() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.PartsServiceDetailErrorResponse$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PartsServiceDetailErrorResponse.Companion.fromJson$lambda$0((JsonBuilder) obj);
                }
            }, 1, null);
            try {
                jsonJson$default.getSerializersModule();
                return (PartsServiceDetailErrorResponse) jsonJson$default.decodeFromString(BuiltinSerializersKt.getNullable(PartsServiceDetailErrorResponse.INSTANCE.serializer()), value);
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
