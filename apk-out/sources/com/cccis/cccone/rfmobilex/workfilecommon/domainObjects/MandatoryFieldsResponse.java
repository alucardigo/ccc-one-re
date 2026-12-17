package com.cccis.cccone.rfmobilex.workfilecommon.domainObjects;

import java.util.ArrayList;
import java.util.Iterator;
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

/* JADX INFO: compiled from: MandatoryFieldsResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0002$%B'\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007B;\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J)\u0010\u0016\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0004HÖ\u0081\u0004J%\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0001¢\u0006\u0002\b#R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006&"}, d2 = {"Lcom/cccis/cccone/rfmobilex/workfilecommon/domainObjects/MandatoryFieldsResponse;", "", "fieldsRequiredForLock", "", "", "fieldsRequiredForValuation", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getFieldsRequiredForLock", "()Ljava/util/List;", "getFieldsRequiredForValuation", "valuationMandatoryFields", "Lcom/cccis/cccone/rfmobilex/workfilecommon/domainObjects/MandatoryFields;", "getValuationMandatoryFields", "()Lcom/cccis/cccone/rfmobilex/workfilecommon/domainObjects/MandatoryFields;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$workfileCommon", "$serializer", "Companion", "workfileCommon"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class MandatoryFieldsResponse {
    private final List<String> fieldsRequiredForLock;
    private final List<String> fieldsRequiredForValuation;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.workfilecommon.domainObjects.MandatoryFieldsResponse$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MandatoryFieldsResponse._childSerializers$_anonymous_();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.workfilecommon.domainObjects.MandatoryFieldsResponse$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MandatoryFieldsResponse._childSerializers$_anonymous_$0();
        }
    })};

    /* JADX WARN: Multi-variable type inference failed */
    public MandatoryFieldsResponse() {
        this((List) null, (List) (0 == true ? 1 : 0), 3, (DefaultConstructorMarker) (0 == true ? 1 : 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(StringSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ArrayListSerializer(StringSerializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MandatoryFieldsResponse copy$default(MandatoryFieldsResponse mandatoryFieldsResponse, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = mandatoryFieldsResponse.fieldsRequiredForLock;
        }
        if ((i & 2) != 0) {
            list2 = mandatoryFieldsResponse.fieldsRequiredForValuation;
        }
        return mandatoryFieldsResponse.copy(list, list2);
    }

    public final List<String> component1() {
        return this.fieldsRequiredForLock;
    }

    public final List<String> component2() {
        return this.fieldsRequiredForValuation;
    }

    public final MandatoryFieldsResponse copy(List<String> fieldsRequiredForLock, List<String> fieldsRequiredForValuation) {
        Intrinsics.checkNotNullParameter(fieldsRequiredForLock, "fieldsRequiredForLock");
        Intrinsics.checkNotNullParameter(fieldsRequiredForValuation, "fieldsRequiredForValuation");
        return new MandatoryFieldsResponse(fieldsRequiredForLock, fieldsRequiredForValuation);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MandatoryFieldsResponse)) {
            return false;
        }
        MandatoryFieldsResponse mandatoryFieldsResponse = (MandatoryFieldsResponse) other;
        return Intrinsics.areEqual(this.fieldsRequiredForLock, mandatoryFieldsResponse.fieldsRequiredForLock) && Intrinsics.areEqual(this.fieldsRequiredForValuation, mandatoryFieldsResponse.fieldsRequiredForValuation);
    }

    public int hashCode() {
        return (this.fieldsRequiredForLock.hashCode() * 31) + this.fieldsRequiredForValuation.hashCode();
    }

    public String toString() {
        return "MandatoryFieldsResponse(fieldsRequiredForLock=" + this.fieldsRequiredForLock + ", fieldsRequiredForValuation=" + this.fieldsRequiredForValuation + ")";
    }

    /* JADX INFO: compiled from: MandatoryFieldsResponse.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/workfilecommon/domainObjects/MandatoryFieldsResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/workfilecommon/domainObjects/MandatoryFieldsResponse;", "workfileCommon"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<MandatoryFieldsResponse> serializer() {
            return MandatoryFieldsResponse$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ MandatoryFieldsResponse(int i, List list, List list2, SerializationConstructorMarker serializationConstructorMarker) {
        this.fieldsRequiredForLock = (i & 1) == 0 ? CollectionsKt.emptyList() : list;
        if ((i & 2) == 0) {
            this.fieldsRequiredForValuation = CollectionsKt.emptyList();
        } else {
            this.fieldsRequiredForValuation = list2;
        }
    }

    public MandatoryFieldsResponse(List<String> fieldsRequiredForLock, List<String> fieldsRequiredForValuation) {
        Intrinsics.checkNotNullParameter(fieldsRequiredForLock, "fieldsRequiredForLock");
        Intrinsics.checkNotNullParameter(fieldsRequiredForValuation, "fieldsRequiredForValuation");
        this.fieldsRequiredForLock = fieldsRequiredForLock;
        this.fieldsRequiredForValuation = fieldsRequiredForValuation;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$workfileCommon(MandatoryFieldsResponse self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.fieldsRequiredForLock, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.fieldsRequiredForLock);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 1) && Intrinsics.areEqual(self.fieldsRequiredForValuation, CollectionsKt.emptyList())) {
            return;
        }
        output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.fieldsRequiredForValuation);
    }

    public /* synthetic */ MandatoryFieldsResponse(List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? CollectionsKt.emptyList() : list2);
    }

    public final List<String> getFieldsRequiredForLock() {
        return this.fieldsRequiredForLock;
    }

    public final List<String> getFieldsRequiredForValuation() {
        return this.fieldsRequiredForValuation;
    }

    public final MandatoryFields getValuationMandatoryFields() {
        List<String> list = this.fieldsRequiredForValuation;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            MandatoryField mandatoryFieldFromString = MandatoryField.INSTANCE.fromString((String) it.next());
            if (mandatoryFieldFromString != null) {
                arrayList.add(mandatoryFieldFromString);
            }
        }
        return new MandatoryFields(CollectionsKt.distinct(arrayList));
    }
}
