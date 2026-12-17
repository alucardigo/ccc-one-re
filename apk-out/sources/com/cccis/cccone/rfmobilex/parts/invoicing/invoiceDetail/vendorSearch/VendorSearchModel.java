package com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.vendorSearch;

import com.cccis.cccone.xrfmobile.common.vendor.VendorModel;
import com.cccis.cccone.xrfmobile.common.vendor.VendorModel$$serializer;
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
import kotlinx.serialization.json.Json;

/* JADX INFO: compiled from: VendorSearchModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0002)*BC\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\b\u0010\tBU\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000eJ\u0006\u0010\u0015\u001a\u00020\u0016J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003JE\u0010\u001b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020\u000bHÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0016HÖ\u0081\u0004J%\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00002\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0001¢\u0006\u0002\b(R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010¨\u0006+"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/vendorSearch/VendorSearchModel;", "", "vendors", "", "Lcom/cccis/cccone/xrfmobile/common/vendor/VendorModel;", "repairOrderVendors", "selectedVendor", "searchResults", "<init>", "(Ljava/util/List;Ljava/util/List;Lcom/cccis/cccone/xrfmobile/common/vendor/VendorModel;Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;Ljava/util/List;Lcom/cccis/cccone/xrfmobile/common/vendor/VendorModel;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getVendors", "()Ljava/util/List;", "getRepairOrderVendors", "getSelectedVendor", "()Lcom/cccis/cccone/xrfmobile/common/vendor/VendorModel;", "getSearchResults", "toJson", "", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$parts", "Companion", "$serializer", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class VendorSearchModel {
    private final List<VendorModel> repairOrderVendors;
    private final List<VendorModel> searchResults;
    private final VendorModel selectedVendor;
    private final List<VendorModel> vendors;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.vendorSearch.VendorSearchModel$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return VendorSearchModel._childSerializers$_anonymous_();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.vendorSearch.VendorSearchModel$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return VendorSearchModel._childSerializers$_anonymous_$0();
        }
    }), null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.vendorSearch.VendorSearchModel$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return VendorSearchModel._childSerializers$_anonymous_$1();
        }
    })};

    public VendorSearchModel() {
        this((List) null, (List) null, (VendorModel) null, (List) null, 15, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(VendorModel$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ArrayListSerializer(VendorModel$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return new ArrayListSerializer(VendorModel$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VendorSearchModel copy$default(VendorSearchModel vendorSearchModel, List list, List list2, VendorModel vendorModel, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            list = vendorSearchModel.vendors;
        }
        if ((i & 2) != 0) {
            list2 = vendorSearchModel.repairOrderVendors;
        }
        if ((i & 4) != 0) {
            vendorModel = vendorSearchModel.selectedVendor;
        }
        if ((i & 8) != 0) {
            list3 = vendorSearchModel.searchResults;
        }
        return vendorSearchModel.copy(list, list2, vendorModel, list3);
    }

    public final List<VendorModel> component1() {
        return this.vendors;
    }

    public final List<VendorModel> component2() {
        return this.repairOrderVendors;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final VendorModel getSelectedVendor() {
        return this.selectedVendor;
    }

    public final List<VendorModel> component4() {
        return this.searchResults;
    }

    public final VendorSearchModel copy(List<VendorModel> vendors, List<VendorModel> repairOrderVendors, VendorModel selectedVendor, List<VendorModel> searchResults) {
        Intrinsics.checkNotNullParameter(vendors, "vendors");
        Intrinsics.checkNotNullParameter(repairOrderVendors, "repairOrderVendors");
        Intrinsics.checkNotNullParameter(searchResults, "searchResults");
        return new VendorSearchModel(vendors, repairOrderVendors, selectedVendor, searchResults);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VendorSearchModel)) {
            return false;
        }
        VendorSearchModel vendorSearchModel = (VendorSearchModel) other;
        return Intrinsics.areEqual(this.vendors, vendorSearchModel.vendors) && Intrinsics.areEqual(this.repairOrderVendors, vendorSearchModel.repairOrderVendors) && Intrinsics.areEqual(this.selectedVendor, vendorSearchModel.selectedVendor) && Intrinsics.areEqual(this.searchResults, vendorSearchModel.searchResults);
    }

    public int hashCode() {
        int iHashCode = ((this.vendors.hashCode() * 31) + this.repairOrderVendors.hashCode()) * 31;
        VendorModel vendorModel = this.selectedVendor;
        return ((iHashCode + (vendorModel == null ? 0 : vendorModel.hashCode())) * 31) + this.searchResults.hashCode();
    }

    public String toString() {
        return "VendorSearchModel(vendors=" + this.vendors + ", repairOrderVendors=" + this.repairOrderVendors + ", selectedVendor=" + this.selectedVendor + ", searchResults=" + this.searchResults + ")";
    }

    public /* synthetic */ VendorSearchModel(int i, List list, List list2, VendorModel vendorModel, List list3, SerializationConstructorMarker serializationConstructorMarker) {
        this.vendors = (i & 1) == 0 ? CollectionsKt.emptyList() : list;
        if ((i & 2) == 0) {
            this.repairOrderVendors = CollectionsKt.emptyList();
        } else {
            this.repairOrderVendors = list2;
        }
        if ((i & 4) == 0) {
            this.selectedVendor = null;
        } else {
            this.selectedVendor = vendorModel;
        }
        if ((i & 8) == 0) {
            this.searchResults = CollectionsKt.emptyList();
        } else {
            this.searchResults = list3;
        }
    }

    public VendorSearchModel(List<VendorModel> vendors, List<VendorModel> repairOrderVendors, VendorModel vendorModel, List<VendorModel> searchResults) {
        Intrinsics.checkNotNullParameter(vendors, "vendors");
        Intrinsics.checkNotNullParameter(repairOrderVendors, "repairOrderVendors");
        Intrinsics.checkNotNullParameter(searchResults, "searchResults");
        this.vendors = vendors;
        this.repairOrderVendors = repairOrderVendors;
        this.selectedVendor = vendorModel;
        this.searchResults = searchResults;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$parts(VendorSearchModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.vendors, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.vendors);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.repairOrderVendors, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.repairOrderVendors);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.selectedVendor != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, VendorModel$$serializer.INSTANCE, self.selectedVendor);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 3) && Intrinsics.areEqual(self.searchResults, CollectionsKt.emptyList())) {
            return;
        }
        output.encodeSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.searchResults);
    }

    public /* synthetic */ VendorSearchModel(List list, List list2, VendorModel vendorModel, List list3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? CollectionsKt.emptyList() : list2, (i & 4) != 0 ? null : vendorModel, (i & 8) != 0 ? CollectionsKt.emptyList() : list3);
    }

    public final List<VendorModel> getVendors() {
        return this.vendors;
    }

    public final List<VendorModel> getRepairOrderVendors() {
        return this.repairOrderVendors;
    }

    public final VendorModel getSelectedVendor() {
        return this.selectedVendor;
    }

    public final List<VendorModel> getSearchResults() {
        return this.searchResults;
    }

    public final String toJson() {
        Json.Companion companion = Json.INSTANCE;
        companion.getSerializersModule();
        return companion.encodeToString(INSTANCE.serializer(), this);
    }

    /* JADX INFO: compiled from: VendorSearchModel.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/vendorSearch/VendorSearchModel$Companion;", "", "<init>", "()V", "fromJson", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/vendorSearch/VendorSearchModel;", "json", "", "serializer", "Lkotlinx/serialization/KSerializer;", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<VendorSearchModel> serializer() {
            return VendorSearchModel$$serializer.INSTANCE;
        }

        public final VendorSearchModel fromJson(String json) {
            Intrinsics.checkNotNullParameter(json, "json");
            Json.Companion companion = Json.INSTANCE;
            companion.getSerializersModule();
            return (VendorSearchModel) companion.decodeFromString(VendorSearchModel.INSTANCE.serializer(), json);
        }
    }
}
