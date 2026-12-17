package com.cccis.cccone.rfmobilex.tlvaluation.domainObjects;

import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.vehicle.Refurb;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.vehicle.Refurb$$serializer;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: GetRefurbsResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0002$%B%\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB5\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J,\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0014\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\nHÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J%\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0001¢\u0006\u0002\b#R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006&"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/GetRefurbsResponse;", "", "refurbSubmissionStatus", "", "refurbList", "", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/vehicle/Refurb;", "<init>", "(Ljava/lang/Boolean;Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/Boolean;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getRefurbSubmissionStatus", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getRefurbList", "()Ljava/util/List;", "component1", "component2", "copy", "(Ljava/lang/Boolean;Ljava/util/List;)Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/GetRefurbsResponse;", "equals", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$tlvaluation", "$serializer", "Companion", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class GetRefurbsResponse {
    private final List<Refurb> refurbList;
    private final Boolean refurbSubmissionStatus;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.GetRefurbsResponse$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return GetRefurbsResponse._childSerializers$_anonymous_();
        }
    })};

    /* JADX WARN: Multi-variable type inference failed */
    public GetRefurbsResponse() {
        this((Boolean) null, (List) (0 == true ? 1 : 0), 3, (DefaultConstructorMarker) (0 == true ? 1 : 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(Refurb$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GetRefurbsResponse copy$default(GetRefurbsResponse getRefurbsResponse, Boolean bool, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = getRefurbsResponse.refurbSubmissionStatus;
        }
        if ((i & 2) != 0) {
            list = getRefurbsResponse.refurbList;
        }
        return getRefurbsResponse.copy(bool, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getRefurbSubmissionStatus() {
        return this.refurbSubmissionStatus;
    }

    public final List<Refurb> component2() {
        return this.refurbList;
    }

    public final GetRefurbsResponse copy(Boolean refurbSubmissionStatus, List<Refurb> refurbList) {
        return new GetRefurbsResponse(refurbSubmissionStatus, refurbList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetRefurbsResponse)) {
            return false;
        }
        GetRefurbsResponse getRefurbsResponse = (GetRefurbsResponse) other;
        return Intrinsics.areEqual(this.refurbSubmissionStatus, getRefurbsResponse.refurbSubmissionStatus) && Intrinsics.areEqual(this.refurbList, getRefurbsResponse.refurbList);
    }

    public int hashCode() {
        Boolean bool = this.refurbSubmissionStatus;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        List<Refurb> list = this.refurbList;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "GetRefurbsResponse(refurbSubmissionStatus=" + this.refurbSubmissionStatus + ", refurbList=" + this.refurbList + ")";
    }

    /* JADX INFO: compiled from: GetRefurbsResponse.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/GetRefurbsResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/GetRefurbsResponse;", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<GetRefurbsResponse> serializer() {
            return GetRefurbsResponse$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ GetRefurbsResponse(int i, Boolean bool, List list, SerializationConstructorMarker serializationConstructorMarker) {
        this.refurbSubmissionStatus = (i & 1) == 0 ? null : bool;
        if ((i & 2) == 0) {
            this.refurbList = CollectionsKt.emptyList();
        } else {
            this.refurbList = list;
        }
    }

    public GetRefurbsResponse(Boolean bool, List<Refurb> list) {
        this.refurbSubmissionStatus = bool;
        this.refurbList = list;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$tlvaluation(GetRefurbsResponse self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.refurbSubmissionStatus != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, BooleanSerializer.INSTANCE, self.refurbSubmissionStatus);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 1) && Intrinsics.areEqual(self.refurbList, CollectionsKt.emptyList())) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.refurbList);
    }

    public final Boolean getRefurbSubmissionStatus() {
        return this.refurbSubmissionStatus;
    }

    public /* synthetic */ GetRefurbsResponse(Boolean bool, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : bool, (i & 2) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final List<Refurb> getRefurbList() {
        return this.refurbList;
    }
}
