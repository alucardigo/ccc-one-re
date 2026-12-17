package com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems;

import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceScanItemStatus;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailModel$$serializer;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailModelFactory;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.repairOrderItems.RepairOrderPartItemModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.repairOrderItems.RepairOrderPartItemModel$$serializer;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.PickerItem;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;

/* JADX INFO: compiled from: InvoiceItemsModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 ?2\u00020\u0001:\u0002?@B_\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0014\b\u0002\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013Bw\b\u0010\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0014\u0010\r\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0012\u0010\u0018J\u0006\u0010*\u001a\u00020\u000fJ\u000f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010.\u001a\u00020\nHÆ\u0003J\t\u0010/\u001a\u00020\fHÆ\u0003J\u0015\u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0011HÆ\u0003Ji\u00102\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u0011HÆ\u0001J\u0014\u00103\u001a\u00020\n2\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00105\u001a\u00020\u0015HÖ\u0081\u0004J\n\u00106\u001a\u00020\u000fHÖ\u0081\u0004J%\u00107\u001a\u0002082\u0006\u00109\u001a\u00020\u00002\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020=H\u0001¢\u0006\u0002\b>R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u001eR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u001d\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001aR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010$\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b%\u0010\u001eR\u0011\u0010&\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b'\u0010\u001eR\u0011\u0010(\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b)\u0010\u001e¨\u0006A"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/InvoiceItemsModel;", "", FirebaseAnalytics.Param.ITEMS, "", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/InvoiceItemModel;", "roItems", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/repairOrderItems/RepairOrderPartItemModel;", "selectedPart", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/partDetail/PartDetailModel;", "isNewPart", "", "totalsModel", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/InvoiceItemsTotalModel;", "flagReasons", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/PickerItem;", "", "tabs", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/TabModel;", "<init>", "(Ljava/util/List;Ljava/util/List;Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/partDetail/PartDetailModel;ZLcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/InvoiceItemsTotalModel;Ljava/util/List;Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/TabModel;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;Ljava/util/List;Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/partDetail/PartDetailModel;ZLcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/InvoiceItemsTotalModel;Ljava/util/List;Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/TabModel;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getItems", "()Ljava/util/List;", "getRoItems", "getSelectedPart", "()Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/partDetail/PartDetailModel;", "()Z", "getTotalsModel", "()Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/InvoiceItemsTotalModel;", "getFlagReasons", "getTabs", "()Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/TabModel;", "partsExist", "getPartsExist", "hasMissingParts", "getHasMissingParts", "hasPendingParts", "getHasPendingParts", "toJson", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$parts", "Companion", "$serializer", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class InvoiceItemsModel {
    private final List<PickerItem<String>> flagReasons;
    private final boolean isNewPart;
    private final List<InvoiceItemModel> items;
    private final List<RepairOrderPartItemModel> roItems;
    private final PartDetailModel selectedPart;
    private final TabModel tabs;
    private final InvoiceItemsTotalModel totalsModel;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsModel$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InvoiceItemsModel._childSerializers$_anonymous_();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsModel$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InvoiceItemsModel._childSerializers$_anonymous_$0();
        }
    }), null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsModel$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InvoiceItemsModel._childSerializers$_anonymous_$1();
        }
    }), null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(InvoiceItemModel$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ArrayListSerializer(RepairOrderPartItemModel$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return new ArrayListSerializer(PickerItem.INSTANCE.serializer(StringSerializer.INSTANCE));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InvoiceItemsModel copy$default(InvoiceItemsModel invoiceItemsModel, List list, List list2, PartDetailModel partDetailModel, boolean z, InvoiceItemsTotalModel invoiceItemsTotalModel, List list3, TabModel tabModel, int i, Object obj) {
        if ((i & 1) != 0) {
            list = invoiceItemsModel.items;
        }
        if ((i & 2) != 0) {
            list2 = invoiceItemsModel.roItems;
        }
        if ((i & 4) != 0) {
            partDetailModel = invoiceItemsModel.selectedPart;
        }
        if ((i & 8) != 0) {
            z = invoiceItemsModel.isNewPart;
        }
        if ((i & 16) != 0) {
            invoiceItemsTotalModel = invoiceItemsModel.totalsModel;
        }
        if ((i & 32) != 0) {
            list3 = invoiceItemsModel.flagReasons;
        }
        if ((i & 64) != 0) {
            tabModel = invoiceItemsModel.tabs;
        }
        List list4 = list3;
        TabModel tabModel2 = tabModel;
        InvoiceItemsTotalModel invoiceItemsTotalModel2 = invoiceItemsTotalModel;
        PartDetailModel partDetailModel2 = partDetailModel;
        return invoiceItemsModel.copy(list, list2, partDetailModel2, z, invoiceItemsTotalModel2, list4, tabModel2);
    }

    public final List<InvoiceItemModel> component1() {
        return this.items;
    }

    public final List<RepairOrderPartItemModel> component2() {
        return this.roItems;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PartDetailModel getSelectedPart() {
        return this.selectedPart;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsNewPart() {
        return this.isNewPart;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final InvoiceItemsTotalModel getTotalsModel() {
        return this.totalsModel;
    }

    public final List<PickerItem<String>> component6() {
        return this.flagReasons;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final TabModel getTabs() {
        return this.tabs;
    }

    public final InvoiceItemsModel copy(List<InvoiceItemModel> items, List<RepairOrderPartItemModel> roItems, PartDetailModel selectedPart, boolean isNewPart, InvoiceItemsTotalModel totalsModel, List<PickerItem<String>> flagReasons, TabModel tabs) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(roItems, "roItems");
        Intrinsics.checkNotNullParameter(totalsModel, "totalsModel");
        Intrinsics.checkNotNullParameter(flagReasons, "flagReasons");
        Intrinsics.checkNotNullParameter(tabs, "tabs");
        return new InvoiceItemsModel(items, roItems, selectedPart, isNewPart, totalsModel, flagReasons, tabs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InvoiceItemsModel)) {
            return false;
        }
        InvoiceItemsModel invoiceItemsModel = (InvoiceItemsModel) other;
        return Intrinsics.areEqual(this.items, invoiceItemsModel.items) && Intrinsics.areEqual(this.roItems, invoiceItemsModel.roItems) && Intrinsics.areEqual(this.selectedPart, invoiceItemsModel.selectedPart) && this.isNewPart == invoiceItemsModel.isNewPart && Intrinsics.areEqual(this.totalsModel, invoiceItemsModel.totalsModel) && Intrinsics.areEqual(this.flagReasons, invoiceItemsModel.flagReasons) && Intrinsics.areEqual(this.tabs, invoiceItemsModel.tabs);
    }

    public int hashCode() {
        int iHashCode = ((this.items.hashCode() * 31) + this.roItems.hashCode()) * 31;
        PartDetailModel partDetailModel = this.selectedPart;
        return ((((((((iHashCode + (partDetailModel == null ? 0 : partDetailModel.hashCode())) * 31) + Boolean.hashCode(this.isNewPart)) * 31) + this.totalsModel.hashCode()) * 31) + this.flagReasons.hashCode()) * 31) + this.tabs.hashCode();
    }

    public String toString() {
        return "InvoiceItemsModel(items=" + this.items + ", roItems=" + this.roItems + ", selectedPart=" + this.selectedPart + ", isNewPart=" + this.isNewPart + ", totalsModel=" + this.totalsModel + ", flagReasons=" + this.flagReasons + ", tabs=" + this.tabs + ")";
    }

    public /* synthetic */ InvoiceItemsModel(int i, List list, List list2, PartDetailModel partDetailModel, boolean z, InvoiceItemsTotalModel invoiceItemsTotalModel, List list3, TabModel tabModel, SerializationConstructorMarker serializationConstructorMarker) {
        if (83 != (i & 83)) {
            PluginExceptionsKt.throwMissingFieldException(i, 83, InvoiceItemsModel$$serializer.INSTANCE.getDescriptor());
        }
        this.items = list;
        this.roItems = list2;
        if ((i & 4) == 0) {
            this.selectedPart = null;
        } else {
            this.selectedPart = partDetailModel;
        }
        if ((i & 8) == 0) {
            this.isNewPart = false;
        } else {
            this.isNewPart = z;
        }
        this.totalsModel = invoiceItemsTotalModel;
        if ((i & 32) == 0) {
            this.flagReasons = PartDetailModelFactory.Companion.getFlagReasons$default(PartDetailModelFactory.INSTANCE, null, 1, null);
        } else {
            this.flagReasons = list3;
        }
        this.tabs = tabModel;
    }

    public InvoiceItemsModel(List<InvoiceItemModel> items, List<RepairOrderPartItemModel> roItems, PartDetailModel partDetailModel, boolean z, InvoiceItemsTotalModel totalsModel, List<PickerItem<String>> flagReasons, TabModel tabs) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(roItems, "roItems");
        Intrinsics.checkNotNullParameter(totalsModel, "totalsModel");
        Intrinsics.checkNotNullParameter(flagReasons, "flagReasons");
        Intrinsics.checkNotNullParameter(tabs, "tabs");
        this.items = items;
        this.roItems = roItems;
        this.selectedPart = partDetailModel;
        this.isNewPart = z;
        this.totalsModel = totalsModel;
        this.flagReasons = flagReasons;
        this.tabs = tabs;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$parts(InvoiceItemsModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.items);
        output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.roItems);
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.selectedPart != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, PartDetailModel$$serializer.INSTANCE, self.selectedPart);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.isNewPart) {
            output.encodeBooleanElement(serialDesc, 3, self.isNewPart);
        }
        output.encodeSerializableElement(serialDesc, 4, InvoiceItemsTotalModel$$serializer.INSTANCE, self.totalsModel);
        if (output.shouldEncodeElementDefault(serialDesc, 5) || !Intrinsics.areEqual(self.flagReasons, PartDetailModelFactory.Companion.getFlagReasons$default(PartDetailModelFactory.INSTANCE, null, 1, null))) {
            output.encodeSerializableElement(serialDesc, 5, lazyArr[5].getValue(), self.flagReasons);
        }
        output.encodeSerializableElement(serialDesc, 6, TabModel$$serializer.INSTANCE, self.tabs);
    }

    public final List<InvoiceItemModel> getItems() {
        return this.items;
    }

    public final List<RepairOrderPartItemModel> getRoItems() {
        return this.roItems;
    }

    public final PartDetailModel getSelectedPart() {
        return this.selectedPart;
    }

    public final boolean isNewPart() {
        return this.isNewPart;
    }

    public final InvoiceItemsTotalModel getTotalsModel() {
        return this.totalsModel;
    }

    public /* synthetic */ InvoiceItemsModel(List list, List list2, PartDetailModel partDetailModel, boolean z, InvoiceItemsTotalModel invoiceItemsTotalModel, List list3, TabModel tabModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, list2, (i & 4) != 0 ? null : partDetailModel, (i & 8) != 0 ? false : z, invoiceItemsTotalModel, (i & 32) != 0 ? PartDetailModelFactory.Companion.getFlagReasons$default(PartDetailModelFactory.INSTANCE, null, 1, null) : list3, tabModel);
    }

    public final List<PickerItem<String>> getFlagReasons() {
        return this.flagReasons;
    }

    public final TabModel getTabs() {
        return this.tabs;
    }

    public final boolean getPartsExist() {
        List<InvoiceItemModel> list = this.items;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((InvoiceItemModel) it.next()).getStatus() != InvoiceScanItemStatus.Delete) {
                return true;
            }
        }
        return false;
    }

    public final boolean getHasMissingParts() {
        List<InvoiceItemModel> list = this.items;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((InvoiceItemModel) it.next()).isFlaggedAsMissingFromOrder()) {
                return true;
            }
        }
        return false;
    }

    public final boolean getHasPendingParts() {
        List<InvoiceItemModel> list = this.items;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((InvoiceItemModel) obj).getStatus() != InvoiceScanItemStatus.Delete) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        if ((arrayList2 instanceof Collection) && arrayList2.isEmpty()) {
            return false;
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            if (((InvoiceItemModel) it.next()).isPending()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: compiled from: InvoiceItemsModel.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/InvoiceItemsModel$Companion;", "", "<init>", "()V", "fromJson", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/InvoiceItemsModel;", "jsonString", "", "serializer", "Lkotlinx/serialization/KSerializer;", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<InvoiceItemsModel> serializer() {
            return InvoiceItemsModel$$serializer.INSTANCE;
        }

        public final InvoiceItemsModel fromJson(String jsonString) {
            Intrinsics.checkNotNullParameter(jsonString, "jsonString");
            return (InvoiceItemsModel) JsonKt.Json$default(null, new Function1() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsModel$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return InvoiceItemsModel.Companion.fromJson$lambda$0((JsonBuilder) obj);
                }
            }, 1, null).decodeFromString(serializer(), jsonString);
        }

        static final Unit fromJson$lambda$0(JsonBuilder Json) {
            Intrinsics.checkNotNullParameter(Json, "$this$Json");
            Json.setIgnoreUnknownKeys(true);
            return Unit.INSTANCE;
        }
    }

    public final String toJson() {
        return JsonKt.Json$default(null, new Function1() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsModel$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return InvoiceItemsModel.toJson$lambda$0((JsonBuilder) obj);
            }
        }, 1, null).encodeToString(INSTANCE.serializer(), this);
    }

    static final Unit toJson$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }
}
