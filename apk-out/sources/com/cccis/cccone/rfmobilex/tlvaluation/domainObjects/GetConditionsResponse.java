package com.cccis.cccone.rfmobilex.tlvaluation.domainObjects;

import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.vehicle.ECA;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.vehicle.ECA$$serializer;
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
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: GetConditionsResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 *2\u00020\u0001:\u0002)*B9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bBG\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u000fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J;\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0014\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0005HÖ\u0081\u0004J%\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00002\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0001¢\u0006\u0002\b(R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006+"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/GetConditionsResponse;", "", "numberOfTiresRefurbed", "", "ecaRatingSystemIndex", "", "ecaCategoryGroupIndex", "ecaList", "", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/vehicle/ECA;", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILjava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getNumberOfTiresRefurbed", "()I", "getEcaRatingSystemIndex", "()Ljava/lang/String;", "getEcaCategoryGroupIndex", "getEcaList", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$tlvaluation", "$serializer", "Companion", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class GetConditionsResponse {
    private final String ecaCategoryGroupIndex;
    private final List<ECA> ecaList;
    private final String ecaRatingSystemIndex;
    private final int numberOfTiresRefurbed;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.GetConditionsResponse$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return GetConditionsResponse._childSerializers$_anonymous_();
        }
    })};

    public GetConditionsResponse() {
        this(0, (String) null, (String) null, (List) null, 15, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(ECA$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GetConditionsResponse copy$default(GetConditionsResponse getConditionsResponse, int i, String str, String str2, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = getConditionsResponse.numberOfTiresRefurbed;
        }
        if ((i2 & 2) != 0) {
            str = getConditionsResponse.ecaRatingSystemIndex;
        }
        if ((i2 & 4) != 0) {
            str2 = getConditionsResponse.ecaCategoryGroupIndex;
        }
        if ((i2 & 8) != 0) {
            list = getConditionsResponse.ecaList;
        }
        return getConditionsResponse.copy(i, str, str2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getNumberOfTiresRefurbed() {
        return this.numberOfTiresRefurbed;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEcaRatingSystemIndex() {
        return this.ecaRatingSystemIndex;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEcaCategoryGroupIndex() {
        return this.ecaCategoryGroupIndex;
    }

    public final List<ECA> component4() {
        return this.ecaList;
    }

    public final GetConditionsResponse copy(int numberOfTiresRefurbed, String ecaRatingSystemIndex, String ecaCategoryGroupIndex, List<ECA> ecaList) {
        Intrinsics.checkNotNullParameter(ecaList, "ecaList");
        return new GetConditionsResponse(numberOfTiresRefurbed, ecaRatingSystemIndex, ecaCategoryGroupIndex, ecaList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetConditionsResponse)) {
            return false;
        }
        GetConditionsResponse getConditionsResponse = (GetConditionsResponse) other;
        return this.numberOfTiresRefurbed == getConditionsResponse.numberOfTiresRefurbed && Intrinsics.areEqual(this.ecaRatingSystemIndex, getConditionsResponse.ecaRatingSystemIndex) && Intrinsics.areEqual(this.ecaCategoryGroupIndex, getConditionsResponse.ecaCategoryGroupIndex) && Intrinsics.areEqual(this.ecaList, getConditionsResponse.ecaList);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.numberOfTiresRefurbed) * 31;
        String str = this.ecaRatingSystemIndex;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.ecaCategoryGroupIndex;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.ecaList.hashCode();
    }

    public String toString() {
        return "GetConditionsResponse(numberOfTiresRefurbed=" + this.numberOfTiresRefurbed + ", ecaRatingSystemIndex=" + this.ecaRatingSystemIndex + ", ecaCategoryGroupIndex=" + this.ecaCategoryGroupIndex + ", ecaList=" + this.ecaList + ")";
    }

    /* JADX INFO: compiled from: GetConditionsResponse.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/GetConditionsResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/GetConditionsResponse;", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<GetConditionsResponse> serializer() {
            return GetConditionsResponse$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ GetConditionsResponse(int i, int i2, String str, String str2, List list, SerializationConstructorMarker serializationConstructorMarker) {
        this.numberOfTiresRefurbed = (i & 1) == 0 ? 0 : i2;
        if ((i & 2) == 0) {
            this.ecaRatingSystemIndex = null;
        } else {
            this.ecaRatingSystemIndex = str;
        }
        if ((i & 4) == 0) {
            this.ecaCategoryGroupIndex = null;
        } else {
            this.ecaCategoryGroupIndex = str2;
        }
        if ((i & 8) == 0) {
            this.ecaList = CollectionsKt.emptyList();
        } else {
            this.ecaList = list;
        }
    }

    public GetConditionsResponse(int i, String str, String str2, List<ECA> ecaList) {
        Intrinsics.checkNotNullParameter(ecaList, "ecaList");
        this.numberOfTiresRefurbed = i;
        this.ecaRatingSystemIndex = str;
        this.ecaCategoryGroupIndex = str2;
        this.ecaList = ecaList;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$tlvaluation(GetConditionsResponse self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.numberOfTiresRefurbed != 0) {
            output.encodeIntElement(serialDesc, 0, self.numberOfTiresRefurbed);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.ecaRatingSystemIndex != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.ecaRatingSystemIndex);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.ecaCategoryGroupIndex != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.ecaCategoryGroupIndex);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 3) && Intrinsics.areEqual(self.ecaList, CollectionsKt.emptyList())) {
            return;
        }
        output.encodeSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.ecaList);
    }

    public final int getNumberOfTiresRefurbed() {
        return this.numberOfTiresRefurbed;
    }

    public final String getEcaRatingSystemIndex() {
        return this.ecaRatingSystemIndex;
    }

    public final String getEcaCategoryGroupIndex() {
        return this.ecaCategoryGroupIndex;
    }

    public /* synthetic */ GetConditionsResponse(int i, String str, String str2, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final List<ECA> getEcaList() {
        return this.ecaList;
    }
}
