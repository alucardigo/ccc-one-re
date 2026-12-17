package com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.partDetail;

import com.cccis.cccone.domainObjects.rfcloud.account.Account;
import com.cccis.cccone.domainObjects.rfcloud.repairer.PartAccount;
import com.cccis.cccone.domainObjects.rfcloud.vendor.Vendor;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceScanFlagReason;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewModelKt;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.repairOrderItems.RepairOrderPartItemModel;
import com.cccis.cccone.xrfmobile.common.services.ISharedReferenceDataService;
import com.cccis.cccone.xrfmobile.common.vendor.VendorModel;
import com.cccis.cccone.xrfmobile.core.math.Double_ExtKt;
import com.cccis.cccone.xrfmobile.core.number.DecimalFormatter;
import com.cccis.cccone.xrfmobile.core.number.DecimalFormatterUtil;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.CurrencyModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.DropDownFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldValidationError;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.PickerItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDateTime;

/* JADX INFO: compiled from: PartDetailModelFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J*\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0086@¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/partDetail/PartDetailModelFactory;", "", "referenceDataService", "Lcom/cccis/cccone/xrfmobile/common/services/ISharedReferenceDataService;", "<init>", "(Lcom/cccis/cccone/xrfmobile/common/services/ISharedReferenceDataService;)V", "createInstance", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/partDetail/PartDetailModel;", "invoiceItem", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/InvoiceItemModel;", "roPartItem", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/repairOrderItems/RepairOrderPartItemModel;", "vendorModel", "Lcom/cccis/cccone/xrfmobile/common/vendor/VendorModel;", "(Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/InvoiceItemModel;Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/repairOrderItems/RepairOrderPartItemModel;Lcom/cccis/cccone/xrfmobile/common/vendor/VendorModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PartDetailModelFactory {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final ISharedReferenceDataService referenceDataService;

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailModelFactory$createInstance$1, reason: invalid class name */
    /* JADX INFO: compiled from: PartDetailModelFactory.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailModelFactory", f = "PartDetailModelFactory.kt", i = {0, 0, 0, 0, 0}, l = {28}, m = "createInstance", n = {"invoiceItem", "roPartItem", "vendorModel", "expectedDiscount", "actualDiscount"}, nl = {194}, s = {"L$0", "L$1", "L$2", "D$0", "D$1"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        double D$0;
        double D$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PartDetailModelFactory.this.createInstance(null, null, null, this);
        }
    }

    public PartDetailModelFactory(ISharedReferenceDataService referenceDataService) {
        Intrinsics.checkNotNullParameter(referenceDataService, "referenceDataService");
        this.referenceDataService = referenceDataService;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object createInstance(InvoiceItemModel invoiceItemModel, RepairOrderPartItemModel repairOrderPartItemModel, VendorModel vendorModel, Continuation<? super PartDetailModel> continuation) throws Exception {
        AnonymousClass1 anonymousClass1;
        double discountPercent;
        InvoiceItemModel invoiceItemModel2;
        Object partAccounts;
        RepairOrderPartItemModel repairOrderPartItemModel2;
        double d;
        Vendor vendor;
        String partDescription;
        Object next;
        Object next2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            discountPercent = (vendorModel == null || (vendor = vendorModel.getVendor()) == null) ? 0.0d : vendor.getDiscountPercent();
            double discountPercentage = invoiceItemModel.getDiscountPercentage();
            ISharedReferenceDataService iSharedReferenceDataService = this.referenceDataService;
            invoiceItemModel2 = invoiceItemModel;
            anonymousClass1.L$0 = invoiceItemModel2;
            anonymousClass1.L$1 = repairOrderPartItemModel;
            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(vendorModel);
            anonymousClass1.D$0 = discountPercent;
            anonymousClass1.D$1 = discountPercentage;
            anonymousClass1.label = 1;
            partAccounts = iSharedReferenceDataService.getPartAccounts(anonymousClass1);
            if (partAccounts == coroutine_suspended) {
                return coroutine_suspended;
            }
            repairOrderPartItemModel2 = repairOrderPartItemModel;
            d = discountPercentage;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            d = anonymousClass1.D$1;
            discountPercent = anonymousClass1.D$0;
            RepairOrderPartItemModel repairOrderPartItemModel3 = (RepairOrderPartItemModel) anonymousClass1.L$1;
            InvoiceItemModel invoiceItemModel3 = (InvoiceItemModel) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            repairOrderPartItemModel2 = repairOrderPartItemModel3;
            partAccounts = obj;
            invoiceItemModel2 = invoiceItemModel3;
        }
        Iterable<PartAccount> iterable = (Iterable) partAccounts;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        for (PartAccount partAccount : iterable) {
            String strValueOf = String.valueOf(partAccount.getAccountID());
            String name = partAccount.getName();
            Account account = InvoiceItemsViewModelKt.toAccount(partAccount);
            Account account2 = invoiceItemModel2.getAccount();
            arrayList.add(new PickerItem(strValueOf, name, account, Intrinsics.areEqual(account2 != null ? account2.getId() : null, InvoiceItemsViewModelKt.toAccount(partAccount).getId())));
        }
        ArrayList arrayList2 = arrayList;
        List<PickerItem<String>> flagReasons = INSTANCE.getFlagReasons(invoiceItemModel2.getFlagReason());
        double d2 = discountPercent;
        String id = invoiceItemModel2.getId();
        String partType = invoiceItemModel2.getPartType();
        FormFieldProperty formFieldProperty = new FormFieldProperty("partNumber", "Part Number", (Object) invoiceItemModel2.getPartNumber(), (String) null, (String) null, true, Boxing.boxInt(35), (Object) null, (Object) null, true, false, false, false, (FormFieldValidationError) null, (LocalDateTime) null, false, (String) null, 129432, (DefaultConstructorMarker) null);
        if (repairOrderPartItemModel2 == null || (partDescription = repairOrderPartItemModel2.getPartDescription()) == null) {
            partDescription = invoiceItemModel2.getPartDescription();
        }
        FormFieldProperty formFieldProperty2 = new FormFieldProperty("partDescription", "Description", (Object) partDescription, (String) null, (String) null, true, Boxing.boxInt(100), (Object) null, (Object) null, repairOrderPartItemModel2 == null, repairOrderPartItemModel2 != null, false, false, (FormFieldValidationError) null, (LocalDateTime) null, false, (String) null, 129432, (DefaultConstructorMarker) null);
        Iterator it = arrayList2.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((PickerItem) next).isSelected());
        String str = null;
        boolean z = true;
        DropDownFieldProperty dropDownFieldProperty = new DropDownFieldProperty("partType", "Part Type", (PickerItem) next, str, (List) arrayList2, z, true, false, false, false, (FormFieldValidationError) null, 1800, (DefaultConstructorMarker) null);
        DefaultConstructorMarker defaultConstructorMarker = null;
        String str2 = null;
        Integer num = null;
        Integer num2 = null;
        boolean z2 = true;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        FormFieldValidationError formFieldValidationError = null;
        boolean z6 = false;
        String str3 = null;
        FormFieldProperty formFieldProperty3 = new FormFieldProperty("receiveQuantity", (String) null, Boxing.boxShort(invoiceItemModel2.getReceiveQuantity()), str, str2, z, num, num2, Boxing.boxShort((short) 999), z2, z3, z4, z5, formFieldValidationError, (LocalDateTime) null, z6, str3, 130266, defaultConstructorMarker);
        InvoiceItemModel invoiceItemModel4 = invoiceItemModel2;
        Object obj2 = null;
        FormFieldProperty formFieldProperty4 = new FormFieldProperty("unitListPrice", (String) null, (Object) new CurrencyModel(Boxing.boxDouble(Double_ExtKt.roundTo(invoiceItemModel2.getUnitListPrice(), 3)), DecimalFormatterUtil.INSTANCE.defaultFormat(Double_ExtKt.roundTo(invoiceItemModel4.getUnitListPrice(), 3)), Boxing.boxDouble(0.0d), Boxing.boxDouble(999999.99d)), str, str2, z, num, (Object) num2, obj2, z2, z3, z4, z5, formFieldValidationError, (LocalDateTime) (0 == true ? 1 : 0), z6, str3, 130522, defaultConstructorMarker);
        DefaultConstructorMarker defaultConstructorMarker2 = null;
        String str4 = null;
        String str5 = null;
        boolean z7 = true;
        Object obj3 = null;
        boolean z8 = false;
        boolean z9 = false;
        String str6 = null;
        FormFieldProperty formFieldProperty5 = new FormFieldProperty("unitCost", str4, (Object) new CurrencyModel(Boxing.boxDouble(Double_ExtKt.roundTo(invoiceItemModel4.getUnitCost(), 3)), DecimalFormatterUtil.INSTANCE.defaultFormat(Double_ExtKt.roundTo(invoiceItemModel4.getUnitCost(), 3)), Boxing.boxDouble(0.0d), Boxing.boxDouble(999999.99d)), str2, str5, z7, num2, obj2, obj3, true, z4, z5, z8, (FormFieldValidationError) (0 == true ? 1 : 0), (LocalDateTime) null, z9, str6, 130522, defaultConstructorMarker2);
        FormFieldProperty formFieldProperty6 = new FormFieldProperty("extendedCost", str4, (Object) CurrencyModel.INSTANCE.fromDouble(Boxing.boxDouble(Double_ExtKt.roundTo(invoiceItemModel4.getExtendedCost(), 3))), str2, str5, z7, num2, obj2, obj3, false, true, z5, z8, (FormFieldValidationError) (0 == true ? 1 : 0), (LocalDateTime) (0 == true ? 1 : 0), z9, str6, 129498, defaultConstructorMarker2);
        String str7 = null;
        Integer num3 = null;
        Object obj4 = null;
        boolean z10 = false;
        FormFieldProperty formFieldProperty7 = new FormFieldProperty("discountPercentage", (String) null, (Object) Boxing.boxDouble(d), DecimalFormatter.format$default(new DecimalFormatter(), Double_ExtKt.roundTo(d * 100.0d, 3), 1, 1, false, 8, null), str7, true, (Integer) null, (Object) num3, obj4, false, true, z8, z10, (FormFieldValidationError) (0 == true ? 1 : 0), (LocalDateTime) null, false, (String) null, 129490, (DefaultConstructorMarker) null);
        FormFieldProperty formFieldProperty8 = new FormFieldProperty("marginCost", (String) null, (Object) CurrencyModel.INSTANCE.fromDouble(Boxing.boxDouble(Double_ExtKt.roundTo(invoiceItemModel4.getMarginCost(), 3))), str7, (String) null, true, num3, obj4, (Object) null, false, true, z10, false, (FormFieldValidationError) (0 == true ? 1 : 0), (LocalDateTime) null, false, (String) null, 129498, (DefaultConstructorMarker) null);
        Iterator<T> it2 = flagReasons.iterator();
        do {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
        } while (!((PickerItem) next2).isSelected());
        boolean z11 = false;
        return new PartDetailModel(id, partType, repairOrderPartItemModel2, formFieldProperty, formFieldProperty2, dropDownFieldProperty, formFieldProperty3, formFieldProperty4, formFieldProperty5, formFieldProperty6, formFieldProperty7, formFieldProperty8, new FormFieldProperty("expectedReceiveQuantity", (String) null, (Object) (repairOrderPartItemModel2 != null ? Boxing.boxShort(repairOrderPartItemModel2.getReceiveQuantity()) : null), (String) null, (String) null, true, (Integer) null, (Object) null, (Object) null, false, true, false, false, (FormFieldValidationError) null, (LocalDateTime) null, false, (String) null, 129498, (DefaultConstructorMarker) null), new FormFieldProperty("expectedUnitListPrice", (String) null, (Object) new CurrencyModel(repairOrderPartItemModel2 != null ? Boxing.boxDouble(Double_ExtKt.roundTo(repairOrderPartItemModel2.getUnitListPrice(), 3)) : null, (String) null, (Double) null, (Double) null, 14, (DefaultConstructorMarker) null), (String) null, (String) null, true, (Integer) null, (Object) null, (Object) null, false, true, false, false, (FormFieldValidationError) null, (LocalDateTime) null, false, (String) null, 129498, (DefaultConstructorMarker) null), new FormFieldProperty("expectedUnitCost", (String) null, (Object) new CurrencyModel(repairOrderPartItemModel2 != null ? Boxing.boxDouble(Double_ExtKt.roundTo(repairOrderPartItemModel2.getUnitCost(), 3)) : null, (String) null, (Double) null, (Double) null, 14, (DefaultConstructorMarker) null), (String) null, (String) null, true, (Integer) null, (Object) null, (Object) null, false, true, false, false, (FormFieldValidationError) null, (LocalDateTime) null, false, (String) null, 129498, (DefaultConstructorMarker) null), new FormFieldProperty("expectedExtendedCost", (String) null, (Object) new CurrencyModel(repairOrderPartItemModel2 != null ? Boxing.boxDouble(Double_ExtKt.roundTo(repairOrderPartItemModel2.getExtendedCost(), 3)) : null, (String) null, (Double) null, (Double) null, 14, (DefaultConstructorMarker) null), (String) null, (String) null, true, (Integer) null, (Object) null, (Object) null, false, true, false, z11, (FormFieldValidationError) null, (LocalDateTime) null, false, (String) null, 129498, (DefaultConstructorMarker) null), new FormFieldProperty("expectedDiscountPercentage", (String) null, (Object) Boxing.boxDouble(d2), DecimalFormatter.format$default(new DecimalFormatter(), Double_ExtKt.roundTo(100.0d * d2, 3), 1, 1, false, 8, null), (String) null, true, (Integer) null, (Object) null, (Object) null, false, true, z11, false, (FormFieldValidationError) (0 == true ? 1 : 0), (LocalDateTime) null, false, (String) null, 129490, (DefaultConstructorMarker) null), new FormFieldProperty("expectedMarginCost", (String) null, (Object) new CurrencyModel(repairOrderPartItemModel2 != null ? Boxing.boxDouble(Double_ExtKt.roundTo(repairOrderPartItemModel2.getMarginCost(), 3)) : null, (String) null, (Double) null, (Double) null, 14, (DefaultConstructorMarker) null), (String) null, (String) null, true, (Integer) null, (Object) null, (Object) null, false, true, false, false, (FormFieldValidationError) null, (LocalDateTime) null, false, (String) null, 129498, (DefaultConstructorMarker) null), new DropDownFieldProperty("flagReason", "Flag Part", (PickerItem) next2, (String) null, (List) flagReasons, false, true, false, false, false, (FormFieldValidationError) null, 1928, (DefaultConstructorMarker) null));
    }

    /* JADX INFO: compiled from: PartDetailModelFactory.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/partDetail/PartDetailModelFactory$Companion;", "", "<init>", "()V", "getFlagReasons", "", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/PickerItem;", "", "flagReason", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScanFlagReason;", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ List getFlagReasons$default(Companion companion, InvoiceScanFlagReason invoiceScanFlagReason, int i, Object obj) {
            if ((i & 1) != 0) {
                invoiceScanFlagReason = null;
            }
            return companion.getFlagReasons(invoiceScanFlagReason);
        }

        public final List<PickerItem<String>> getFlagReasons(InvoiceScanFlagReason flagReason) {
            List<InvoiceScanFlagReason> listListOf = CollectionsKt.listOf((Object[]) new InvoiceScanFlagReason[]{InvoiceScanFlagReason.MissingFromOrder, InvoiceScanFlagReason.ReceivedDamaged, InvoiceScanFlagReason.ReturnNotOrdered, InvoiceScanFlagReason.ReturnDamaged});
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListOf, 10));
            for (InvoiceScanFlagReason invoiceScanFlagReason : listListOf) {
                arrayList.add(new PickerItem(invoiceScanFlagReason.name(), invoiceScanFlagReason.getDescription(), invoiceScanFlagReason.name(), flagReason == invoiceScanFlagReason));
            }
            return arrayList;
        }
    }
}
