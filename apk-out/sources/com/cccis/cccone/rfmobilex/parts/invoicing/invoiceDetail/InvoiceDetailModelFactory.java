package com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail;

import androidx.compose.runtime.ComposerKt;
import com.cccis.cccone.domainObjects.rfcloud.invoice.InvoicePaymentType;
import com.cccis.cccone.domainObjects.rfcloud.repairOrder.RepairOrderPartInfo;
import com.cccis.cccone.domainObjects.rfcloud.vendor.Vendor;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoice.WorkfileInvoiceDetail;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceScan;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceScanItem;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceFilterType;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemModelFactory;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.TabItemModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.TabModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.repairOrderItems.RepairOrderPartItemModel;
import com.cccis.cccone.rfmobilx.feature.common.pdf.PDFDocumentModel;
import com.cccis.cccone.rfmobilx.feature.common.pdf.PDFModel;
import com.cccis.cccone.xrfmobile.common.SharedAppViewModel;
import com.cccis.cccone.xrfmobile.common.repairOrder.RepairOrderDetails;
import com.cccis.cccone.xrfmobile.common.services.ISharedReferenceDataService;
import com.cccis.cccone.xrfmobile.common.services.IWorkfileSearchService;
import com.cccis.cccone.xrfmobile.common.vendor.VendorModel;
import com.cccis.cccone.xrfmobile.core.date.LocalDateTime_ExtKt;
import com.cccis.cccone.xrfmobile.core.number.DecimalFormatterUtil;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.CurrencyModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.DropDownFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldValidationError;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.PickerItem;
import com.cccis.cccone.xrfmobile.services.workfile.IWorkfileManagementService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDateTime;

/* JADX INFO: compiled from: InvoiceDetailModelFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\rH\u0086@¢\u0006\u0002\u0010\u0016J(\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\r2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u0019H\u0002J\u001a\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0082@¢\u0006\u0002\u0010 J\u0018\u0010!\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\"\u001a\u00020\u001fH\u0086@¢\u0006\u0002\u0010#R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/InvoiceDetailModelFactory;", "", "workfileManagementService", "Lcom/cccis/cccone/xrfmobile/services/workfile/IWorkfileManagementService;", "workfileSearchService", "Lcom/cccis/cccone/xrfmobile/common/services/IWorkfileSearchService;", "referenceDataService", "Lcom/cccis/cccone/xrfmobile/common/services/ISharedReferenceDataService;", "appViewModel", "Lcom/cccis/cccone/xrfmobile/common/SharedAppViewModel;", "<init>", "(Lcom/cccis/cccone/xrfmobile/services/workfile/IWorkfileManagementService;Lcom/cccis/cccone/xrfmobile/common/services/IWorkfileSearchService;Lcom/cccis/cccone/xrfmobile/common/services/ISharedReferenceDataService;Lcom/cccis/cccone/xrfmobile/common/SharedAppViewModel;)V", "tabs", "", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/TabItemModel;", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/InvoiceFilterType;", "createInstance", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/InvoiceDetailModel;", "invoiceScan", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScan;", "repairOrderParts", "Lcom/cccis/cccone/domainObjects/rfcloud/repairOrder/RepairOrderPartInfo;", "(Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScan;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getInvoicePaymentTypes", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/PickerItem;", "Lcom/cccis/cccone/domainObjects/rfcloud/invoice/InvoicePaymentType;", "selectedInvoicePaymentType", "defaultInvoicePaymentType", "getRepairOrderDetails", "Lcom/cccis/cccone/xrfmobile/common/repairOrder/RepairOrderDetails;", "repairOrderID", "", "(Ljava/lang/Long;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "searchRepairOrderById", "id", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InvoiceDetailModelFactory {
    private final SharedAppViewModel appViewModel;
    private final ISharedReferenceDataService referenceDataService;
    private final List<TabItemModel<InvoiceFilterType>> tabs;
    private final IWorkfileManagementService workfileManagementService;
    private final IWorkfileSearchService workfileSearchService;

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailModelFactory$createInstance$1, reason: invalid class name */
    /* JADX INFO: compiled from: InvoiceDetailModelFactory.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailModelFactory", f = "InvoiceDetailModelFactory.kt", i = {0, 0, 1, 1, 1, 1, 1}, l = {59, 67}, m = "createInstance", n = {"invoiceScan", "repairOrderParts", "invoiceScan", "repairOrderParts", "repairOrderDetails", "paymentTypes", "roNumber"}, nl = {60, 69}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$4"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InvoiceDetailModelFactory.this.createInstance(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailModelFactory$getRepairOrderDetails$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: InvoiceDetailModelFactory.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailModelFactory", f = "InvoiceDetailModelFactory.kt", i = {0, 1, 2}, l = {ComposerKt.reuseKey, 215, 223}, m = "getRepairOrderDetails", n = {"repairOrderID", "repairOrderID", "repairOrderID"}, nl = {286, 288, 224}, s = {"L$0", "L$0", "L$0"}, v = 2)
    static final class C08721 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C08721(Continuation<? super C08721> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InvoiceDetailModelFactory.this.getRepairOrderDetails(null, this);
        }
    }

    public InvoiceDetailModelFactory(IWorkfileManagementService workfileManagementService, IWorkfileSearchService workfileSearchService, ISharedReferenceDataService referenceDataService, SharedAppViewModel appViewModel) {
        Intrinsics.checkNotNullParameter(workfileManagementService, "workfileManagementService");
        Intrinsics.checkNotNullParameter(workfileSearchService, "workfileSearchService");
        Intrinsics.checkNotNullParameter(referenceDataService, "referenceDataService");
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        this.workfileManagementService = workfileManagementService;
        this.workfileSearchService = workfileSearchService;
        this.referenceDataService = referenceDataService;
        this.appViewModel = appViewModel;
        this.tabs = CollectionsKt.listOf((Object[]) new TabItemModel[]{new TabItemModel(InvoiceFilterType.Pending.toString(), InvoiceFilterType.Pending), new TabItemModel(InvoiceFilterType.Received.toString(), InvoiceFilterType.Received), new TabItemModel(InvoiceFilterType.Flagged.toString(), InvoiceFilterType.Flagged), new TabItemModel(InvoiceFilterType.All.toString(), InvoiceFilterType.All)});
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object createInstance$default(InvoiceDetailModelFactory invoiceDetailModelFactory, InvoiceScan invoiceScan, List list, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            list = null;
        }
        return invoiceDetailModelFactory.createInstance(invoiceScan, list, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x03af  */
    /* JADX WARN: Code duplicated, block: B:110:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:113:0x03db  */
    /* JADX WARN: Code duplicated, block: B:116:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:119:0x03fa A[LOOP:4: B:117:0x03f4->B:119:0x03fa, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:121:0x0411  */
    /* JADX WARN: Code duplicated, block: B:124:0x042c  */
    /* JADX WARN: Code duplicated, block: B:127:0x0437  */
    /* JADX WARN: Code duplicated, block: B:128:0x043d  */
    /* JADX WARN: Code duplicated, block: B:131:0x0445  */
    /* JADX WARN: Code duplicated, block: B:132:0x044c  */
    /* JADX WARN: Code duplicated, block: B:135:0x0454  */
    /* JADX WARN: Code duplicated, block: B:138:0x0477  */
    /* JADX WARN: Code duplicated, block: B:139:0x049a  */
    /* JADX WARN: Code duplicated, block: B:142:0x00f4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:148:0x0273 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:154:0x03cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x00da  */
    /* JADX WARN: Code duplicated, block: B:47:0x0107  */
    /* JADX WARN: Code duplicated, block: B:48:0x010a  */
    /* JADX WARN: Code duplicated, block: B:55:0x0146  */
    /* JADX WARN: Code duplicated, block: B:57:0x014a  */
    /* JADX WARN: Code duplicated, block: B:58:0x0153  */
    /* JADX WARN: Code duplicated, block: B:61:0x018a  */
    /* JADX WARN: Code duplicated, block: B:62:0x018d  */
    /* JADX WARN: Code duplicated, block: B:65:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:66:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:73:0x022b  */
    /* JADX WARN: Code duplicated, block: B:77:0x0265  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:83:0x029d  */
    /* JADX WARN: Code duplicated, block: B:84:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:87:0x02da  */
    /* JADX WARN: Code duplicated, block: B:88:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:91:0x0330  */
    /* JADX WARN: Code duplicated, block: B:94:0x0381  */
    /* JADX WARN: Code duplicated, block: B:97:0x0398  */
    /* JADX WARN: Code duplicated, block: B:99:0x03a2  */
    public final Object createInstance(InvoiceScan invoiceScan, List<RepairOrderPartInfo> list, Continuation<? super InvoiceDetailModel> continuation) {
        AnonymousClass1 anonymousClass1;
        InvoiceScan invoiceScan2;
        List<RepairOrderPartInfo> list2;
        RepairOrderDetails repairOrderDetails;
        List<PickerItem<InvoicePaymentType>> list3;
        String str;
        InvoiceScan invoiceScan3;
        String roNumber;
        Iterator it;
        Object next;
        Vendor vendor;
        String str2;
        Vendor vendor2;
        String str3;
        VendorModel vendorModelFromVendor;
        String invoiceNumber;
        String str4;
        String strDefaultFormat;
        LocalDateTime receivedDate;
        String str5;
        Iterator<T> it2;
        Object next2;
        String checkNumber;
        String str6;
        String strDefaultFormat2;
        List<InvoiceScanItem> items;
        ArrayList arrayListEmptyList;
        ArrayList arrayListEmptyList2;
        List<InvoiceScanItem> items2;
        Double totalAmount;
        double dDoubleValue;
        Double freightAmount;
        double dDoubleValue2;
        Pair<String, String> invoiceScanAttachmentInfo;
        PDFModel pDFModel;
        ArrayList arrayList;
        Iterator<T> it3;
        ArrayList arrayList2;
        RepairOrderPartInfo repairOrderPartInfo;
        Iterator<T> it4;
        Object next3;
        Long repairOrderItemID;
        String standardDateString$default;
        String name;
        Vendor vendor3;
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
        Object repairOrderDetails2 = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(repairOrderDetails2);
            Long repairOrderID = invoiceScan.getRepairOrderID();
            invoiceScan2 = invoiceScan;
            anonymousClass1.L$0 = invoiceScan2;
            list2 = list;
            anonymousClass1.L$1 = list2;
            anonymousClass1.label = 1;
            repairOrderDetails2 = getRepairOrderDetails(repairOrderID, anonymousClass1);
            if (repairOrderDetails2 != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            List<RepairOrderPartInfo> list4 = (List) anonymousClass1.L$1;
            InvoiceScan invoiceScan4 = (InvoiceScan) anonymousClass1.L$0;
            ResultKt.throwOnFailure(repairOrderDetails2);
            list2 = list4;
            invoiceScan2 = invoiceScan4;
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) anonymousClass1.L$4;
            List<PickerItem<InvoicePaymentType>> list5 = (List) anonymousClass1.L$3;
            RepairOrderDetails repairOrderDetails3 = (RepairOrderDetails) anonymousClass1.L$2;
            list2 = (List) anonymousClass1.L$1;
            InvoiceScan invoiceScan5 = (InvoiceScan) anonymousClass1.L$0;
            ResultKt.throwOnFailure(repairOrderDetails2);
            invoiceScan3 = invoiceScan5;
            list3 = list5;
            repairOrderDetails = repairOrderDetails3;
        }
        it = ((Iterable) repairOrderDetails2).iterator();
        while (true) {
            if (it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Vendor vendor4 = (Vendor) next;
            vendor3 = invoiceScan3.getVendor();
            if (vendor3 == null && vendor4.getId() == vendor3.getId()) {
                break;
            }
        }
        vendor = (Vendor) next;
        Long invoiceID = invoiceScan3.getInvoiceID();
        Long invoiceScanID = invoiceScan3.getInvoiceScanID();
        long invoiceExtractID = invoiceScan3.getInvoiceExtractID();
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        FormFieldProperty formFieldProperty = new FormFieldProperty("roDetails", "RO Number", (Object) repairOrderDetails, str2, (String) null, true, (Integer) null, (Object) null, (Object) null, false, false, false, false, (FormFieldValidationError) null, (LocalDateTime) null, false, (String) null, 131024, (DefaultConstructorMarker) null);
        vendor2 = invoiceScan3.getVendor();
        if (vendor2 != null || (name = vendor2.getName()) == null) {
            str3 = "";
        } else {
            str3 = name;
        }
        if (vendor != null) {
            vendorModelFromVendor = VendorModel.INSTANCE.fromVendor(vendor);
        } else {
            vendorModelFromVendor = null;
        }
        FormFieldProperty formFieldProperty2 = new FormFieldProperty("vendor", "Vendor", (Object) vendorModelFromVendor, str3, (String) null, true, (Integer) null, (Object) null, (Object) null, false, false, false, false, (FormFieldValidationError) null, (LocalDateTime) null, false, (String) null, 131024, (DefaultConstructorMarker) null);
        String invoiceNumber2 = invoiceScan3.getInvoiceNumber();
        invoiceNumber = invoiceScan3.getInvoiceNumber();
        if (invoiceNumber == null) {
            str4 = "";
        } else {
            str4 = invoiceNumber;
        }
        FormFieldProperty formFieldProperty3 = new FormFieldProperty("invoiceNumber", "Invoice Number", (Object) invoiceNumber2, str4, (String) null, true, Boxing.boxInt(20), (Object) null, (Object) null, false, false, false, false, (FormFieldValidationError) null, (LocalDateTime) null, false, (String) null, 130960, (DefaultConstructorMarker) null);
        Double totalAmount2 = invoiceScan3.getTotalAmount();
        if (invoiceScan3.getTotalAmount() != null) {
            strDefaultFormat = DecimalFormatterUtil.INSTANCE.defaultFormat(invoiceScan3.getTotalAmount().doubleValue());
        } else {
            strDefaultFormat = "";
        }
        FormFieldProperty formFieldProperty4 = new FormFieldProperty("invoiceTotal", "Invoice Total $", (Object) new CurrencyModel(totalAmount2, strDefaultFormat, Boxing.boxDouble(0.0d), Boxing.boxDouble(999999.99d)), (String) null, (String) null, true, (Integer) null, (Object) null, (Object) null, false, false, false, false, (FormFieldValidationError) null, (LocalDateTime) null, false, (String) null, 131032, (DefaultConstructorMarker) null);
        LocalDateTime receivedDate2 = invoiceScan3.getReceivedDate();
        receivedDate = invoiceScan3.getReceivedDate();
        if (receivedDate != null || (standardDateString$default = LocalDateTime_ExtKt.toStandardDateString$default(receivedDate, false, 1, null)) == null) {
            str5 = "";
        } else {
            str5 = standardDateString$default;
        }
        FormFieldProperty formFieldProperty5 = new FormFieldProperty("invoiceDate", "Invoice Date", (Object) receivedDate2, str5, (String) null, true, (Integer) null, (Object) null, (Object) null, false, false, false, false, (FormFieldValidationError) null, (LocalDateTime) null, false, (String) null, 131024, (DefaultConstructorMarker) null);
        it2 = list3.iterator();
        do {
            if (it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
        } while (!((PickerItem) next2).isSelected());
        DropDownFieldProperty dropDownFieldProperty = new DropDownFieldProperty("paymentType", "Payment Type", (PickerItem) next2, (String) null, (List) list3, true, false, false, false, false, (FormFieldValidationError) null, 1992, (DefaultConstructorMarker) null);
        String checkNumber2 = invoiceScan3.getCheckNumber();
        checkNumber = invoiceScan3.getCheckNumber();
        if (checkNumber == null) {
            str6 = "";
        } else {
            str6 = checkNumber;
        }
        FormFieldProperty formFieldProperty6 = new FormFieldProperty("checkNumber", "Check Number", (Object) checkNumber2, str6, (String) null, false, Boxing.boxInt(22), (Object) null, (Object) null, false, false, false, false, (FormFieldValidationError) null, (LocalDateTime) null, false, (String) null, 130960, (DefaultConstructorMarker) null);
        Double taxAmount = invoiceScan3.getTaxAmount();
        if (invoiceScan3.getTaxAmount() != null) {
            strDefaultFormat2 = DecimalFormatterUtil.INSTANCE.defaultFormat(invoiceScan3.getTaxAmount().doubleValue());
        } else {
            strDefaultFormat2 = "";
        }
        FormFieldProperty formFieldProperty7 = new FormFieldProperty("taxAmount", "Tax $", (Object) new CurrencyModel(taxAmount, strDefaultFormat2, Boxing.boxDouble(0.0d), Boxing.boxDouble(999999.99d)), (String) null, (String) null, true, (Integer) null, (Object) null, (Object) null, false, false, false, false, (FormFieldValidationError) null, (LocalDateTime) null, false, (String) null, 131032, (DefaultConstructorMarker) null);
        FormFieldProperty formFieldProperty8 = new FormFieldProperty("freightAmount", "Freight $", (Object) new CurrencyModel(invoiceScan3.getFreightAmount(), invoiceScan3.getFreightAmount() != null ? DecimalFormatterUtil.INSTANCE.defaultFormat(invoiceScan3.getFreightAmount().doubleValue()) : "", Boxing.boxDouble(0.0d), Boxing.boxDouble(999999.99d)), (String) null, (String) null, true, (Integer) null, (Object) null, (Object) null, false, false, false, false, (FormFieldValidationError) null, (LocalDateTime) null, false, (String) null, 131032, (DefaultConstructorMarker) null);
        items = invoiceScan3.getItems();
        if (items != null) {
            arrayListEmptyList = CollectionsKt.emptyList();
        } else {
            List<InvoiceScanItem> list6 = items;
            arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list6, 10));
            for (InvoiceScanItem invoiceScanItem : list6) {
                InvoiceItemModelFactory.Companion companion = InvoiceItemModelFactory.INSTANCE;
                if (list2 != null) {
                    it4 = list2.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            next3 = null;
                            break;
                        }
                        next3 = it4.next();
                        long repairOrderItemID2 = ((RepairOrderPartInfo) next3).getRepairOrderItemID();
                        repairOrderItemID = invoiceScanItem.getRepairOrderItemID();
                        if (repairOrderItemID != null && repairOrderItemID2 == repairOrderItemID.longValue()) {
                            break;
                        }
                    }
                    repairOrderPartInfo = (RepairOrderPartInfo) next3;
                } else {
                    repairOrderPartInfo = null;
                }
                arrayList2.add(companion.fromInvoiceScanItem$parts(invoiceScanItem, repairOrderPartInfo));
            }
            arrayListEmptyList = arrayList2;
        }
        List list7 = arrayListEmptyList;
        if (list2 != null) {
            List<RepairOrderPartInfo> list8 = list2;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list8, 10));
            it3 = list8.iterator();
            while (it3.hasNext()) {
                arrayList.add(RepairOrderPartItemModel.INSTANCE.fromRepairOrderPart((RepairOrderPartInfo) it3.next(), invoiceScan3.getVendor()));
            }
            arrayListEmptyList2 = arrayList;
        } else {
            arrayListEmptyList2 = CollectionsKt.emptyList();
        }
        List list9 = arrayListEmptyList2;
        List<TabItemModel<InvoiceFilterType>> list10 = this.tabs;
        TabModel tabModel = new TabModel(list10, (TabItemModel) CollectionsKt.first((List) list10));
        InvoiceItemsViewModel.Companion companion2 = InvoiceItemsViewModel.INSTANCE;
        items2 = invoiceScan3.getItems();
        if (items2 == null) {
            items2 = CollectionsKt.emptyList();
        }
        List<InvoiceScanItem> list11 = items2;
        totalAmount = invoiceScan3.getTotalAmount();
        if (totalAmount != null) {
            dDoubleValue = totalAmount.doubleValue();
        } else {
            dDoubleValue = 0.0d;
        }
        freightAmount = invoiceScan3.getFreightAmount();
        if (freightAmount != null) {
            dDoubleValue2 = freightAmount.doubleValue();
        } else {
            dDoubleValue2 = 0.0d;
        }
        Double taxAmount2 = invoiceScan3.getTaxAmount();
        InvoiceItemsModel invoiceItemsModel = new InvoiceItemsModel(list7, list9, (PartDetailModel) null, false, companion2.calculateTotals(list11, dDoubleValue, dDoubleValue2, taxAmount2 != null ? taxAmount2.doubleValue() : 0.0d), (List) null, tabModel, 44, (DefaultConstructorMarker) null);
        InvoiceDetailActionButtonType invoiceDetailActionButtonType = InvoiceDetailActionButtonType.DeleteInvoiceScan;
        invoiceScanAttachmentInfo = invoiceScan3.getInvoiceScanAttachmentInfo();
        if (invoiceScanAttachmentInfo != null) {
            pDFModel = new PDFModel(invoiceScanAttachmentInfo.getFirst(), invoiceScanAttachmentInfo.getSecond(), invoiceScanAttachmentInfo.getSecond(), (PDFDocumentModel) null, 8, (DefaultConstructorMarker) null);
        } else {
            pDFModel = null;
        }
        return new InvoiceDetailModel(invoiceScan3, (WorkfileInvoiceDetail) null, invoiceID, invoiceExtractID, invoiceScanID, formFieldProperty, formFieldProperty2, formFieldProperty3, formFieldProperty5, dropDownFieldProperty, formFieldProperty6, formFieldProperty7, formFieldProperty8, formFieldProperty4, invoiceItemsModel, invoiceDetailActionButtonType, pDFModel, 2, (DefaultConstructorMarker) null);
        RepairOrderDetails repairOrderDetails4 = (RepairOrderDetails) repairOrderDetails2;
        InvoicePaymentType paymentType = invoiceScan2.getPaymentType();
        Vendor vendor5 = invoiceScan2.getVendor();
        List<PickerItem<InvoicePaymentType>> invoicePaymentTypes = getInvoicePaymentTypes(paymentType, vendor5 != null ? vendor5.getDefaultInvoicePaymentType() : null);
        String repairOrderNumber = (repairOrderDetails4 == null || (roNumber = repairOrderDetails4.getRoNumber()) == null || roNumber.length() == 0) ? invoiceScan2.getRepairOrderNumber() : repairOrderDetails4.getRoNumber();
        ISharedReferenceDataService iSharedReferenceDataService = this.referenceDataService;
        int repairFacilityID = invoiceScan2.getRepairFacilityID();
        anonymousClass1.L$0 = invoiceScan2;
        anonymousClass1.L$1 = list2;
        anonymousClass1.L$2 = repairOrderDetails4;
        anonymousClass1.L$3 = invoicePaymentTypes;
        anonymousClass1.L$4 = repairOrderNumber;
        anonymousClass1.label = 2;
        Object vendors = iSharedReferenceDataService.getVendors(false, repairFacilityID, anonymousClass1);
        if (vendors != coroutine_suspended) {
            repairOrderDetails = repairOrderDetails4;
            repairOrderDetails2 = vendors;
            list3 = invoicePaymentTypes;
            str = repairOrderNumber;
            invoiceScan3 = invoiceScan2;
            it = ((Iterable) repairOrderDetails2).iterator();
            while (true) {
                if (it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                Vendor vendor6 = (Vendor) next;
                vendor3 = invoiceScan3.getVendor();
                if (vendor3 == null) {
                }
            }
            vendor = (Vendor) next;
            Long invoiceID2 = invoiceScan3.getInvoiceID();
            Long invoiceScanID2 = invoiceScan3.getInvoiceScanID();
            long invoiceExtractID2 = invoiceScan3.getInvoiceExtractID();
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
            FormFieldProperty formFieldProperty9 = new FormFieldProperty("roDetails", "RO Number", (Object) repairOrderDetails, str2, (String) null, true, (Integer) null, (Object) null, (Object) null, false, false, false, false, (FormFieldValidationError) null, (LocalDateTime) null, false, (String) null, 131024, (DefaultConstructorMarker) null);
            vendor2 = invoiceScan3.getVendor();
            if (vendor2 != null) {
                str3 = "";
            } else {
                str3 = "";
            }
            if (vendor != null) {
                vendorModelFromVendor = VendorModel.INSTANCE.fromVendor(vendor);
            } else {
                vendorModelFromVendor = null;
            }
            FormFieldProperty formFieldProperty10 = new FormFieldProperty("vendor", "Vendor", (Object) vendorModelFromVendor, str3, (String) null, true, (Integer) null, (Object) null, (Object) null, false, false, false, false, (FormFieldValidationError) null, (LocalDateTime) null, false, (String) null, 131024, (DefaultConstructorMarker) null);
            String invoiceNumber3 = invoiceScan3.getInvoiceNumber();
            invoiceNumber = invoiceScan3.getInvoiceNumber();
            if (invoiceNumber == null) {
                str4 = "";
            } else {
                str4 = invoiceNumber;
            }
            FormFieldProperty formFieldProperty11 = new FormFieldProperty("invoiceNumber", "Invoice Number", (Object) invoiceNumber3, str4, (String) null, true, Boxing.boxInt(20), (Object) null, (Object) null, false, false, false, false, (FormFieldValidationError) null, (LocalDateTime) null, false, (String) null, 130960, (DefaultConstructorMarker) null);
            Double totalAmount3 = invoiceScan3.getTotalAmount();
            if (invoiceScan3.getTotalAmount() != null) {
                strDefaultFormat = DecimalFormatterUtil.INSTANCE.defaultFormat(invoiceScan3.getTotalAmount().doubleValue());
            } else {
                strDefaultFormat = "";
            }
            FormFieldProperty formFieldProperty12 = new FormFieldProperty("invoiceTotal", "Invoice Total $", (Object) new CurrencyModel(totalAmount3, strDefaultFormat, Boxing.boxDouble(0.0d), Boxing.boxDouble(999999.99d)), (String) null, (String) null, true, (Integer) null, (Object) null, (Object) null, false, false, false, false, (FormFieldValidationError) null, (LocalDateTime) null, false, (String) null, 131032, (DefaultConstructorMarker) null);
            LocalDateTime receivedDate3 = invoiceScan3.getReceivedDate();
            receivedDate = invoiceScan3.getReceivedDate();
            if (receivedDate != null) {
                str5 = "";
            } else {
                str5 = "";
            }
            FormFieldProperty formFieldProperty13 = new FormFieldProperty("invoiceDate", "Invoice Date", (Object) receivedDate3, str5, (String) null, true, (Integer) null, (Object) null, (Object) null, false, false, false, false, (FormFieldValidationError) null, (LocalDateTime) null, false, (String) null, 131024, (DefaultConstructorMarker) null);
            it2 = list3.iterator();
            do {
                if (it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
            } while (!((PickerItem) next2).isSelected());
            DropDownFieldProperty dropDownFieldProperty2 = new DropDownFieldProperty("paymentType", "Payment Type", (PickerItem) next2, (String) null, (List) list3, true, false, false, false, false, (FormFieldValidationError) null, 1992, (DefaultConstructorMarker) null);
            String checkNumber3 = invoiceScan3.getCheckNumber();
            checkNumber = invoiceScan3.getCheckNumber();
            if (checkNumber == null) {
                str6 = "";
            } else {
                str6 = checkNumber;
            }
            FormFieldProperty formFieldProperty14 = new FormFieldProperty("checkNumber", "Check Number", (Object) checkNumber3, str6, (String) null, false, Boxing.boxInt(22), (Object) null, (Object) null, false, false, false, false, (FormFieldValidationError) null, (LocalDateTime) null, false, (String) null, 130960, (DefaultConstructorMarker) null);
            Double taxAmount3 = invoiceScan3.getTaxAmount();
            if (invoiceScan3.getTaxAmount() != null) {
                strDefaultFormat2 = DecimalFormatterUtil.INSTANCE.defaultFormat(invoiceScan3.getTaxAmount().doubleValue());
            } else {
                strDefaultFormat2 = "";
            }
            FormFieldProperty formFieldProperty15 = new FormFieldProperty("taxAmount", "Tax $", (Object) new CurrencyModel(taxAmount3, strDefaultFormat2, Boxing.boxDouble(0.0d), Boxing.boxDouble(999999.99d)), (String) null, (String) null, true, (Integer) null, (Object) null, (Object) null, false, false, false, false, (FormFieldValidationError) null, (LocalDateTime) null, false, (String) null, 131032, (DefaultConstructorMarker) null);
            FormFieldProperty formFieldProperty16 = new FormFieldProperty("freightAmount", "Freight $", (Object) new CurrencyModel(invoiceScan3.getFreightAmount(), invoiceScan3.getFreightAmount() != null ? DecimalFormatterUtil.INSTANCE.defaultFormat(invoiceScan3.getFreightAmount().doubleValue()) : "", Boxing.boxDouble(0.0d), Boxing.boxDouble(999999.99d)), (String) null, (String) null, true, (Integer) null, (Object) null, (Object) null, false, false, false, false, (FormFieldValidationError) null, (LocalDateTime) null, false, (String) null, 131032, (DefaultConstructorMarker) null);
            items = invoiceScan3.getItems();
            if (items != null) {
                arrayListEmptyList = CollectionsKt.emptyList();
            } else {
                List<InvoiceScanItem> list12 = items;
                arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list12, 10));
                while (r5.hasNext()) {
                    InvoiceItemModelFactory.Companion companion3 = InvoiceItemModelFactory.INSTANCE;
                    if (list2 != null) {
                        it4 = list2.iterator();
                        while (true) {
                            if (it4.hasNext()) {
                                next3 = null;
                                break;
                            }
                            next3 = it4.next();
                            long repairOrderItemID3 = ((RepairOrderPartInfo) next3).getRepairOrderItemID();
                            repairOrderItemID = invoiceScanItem.getRepairOrderItemID();
                            if (repairOrderItemID != null) {
                                break;
                                break;
                            }
                        }
                        repairOrderPartInfo = (RepairOrderPartInfo) next3;
                    } else {
                        repairOrderPartInfo = null;
                    }
                    arrayList2.add(companion3.fromInvoiceScanItem$parts(invoiceScanItem, repairOrderPartInfo));
                }
                arrayListEmptyList = arrayList2;
            }
            List list13 = arrayListEmptyList;
            if (list2 != null) {
                List<RepairOrderPartInfo> list14 = list2;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list14, 10));
                it3 = list14.iterator();
                while (it3.hasNext()) {
                    arrayList.add(RepairOrderPartItemModel.INSTANCE.fromRepairOrderPart((RepairOrderPartInfo) it3.next(), invoiceScan3.getVendor()));
                }
                arrayListEmptyList2 = arrayList;
            } else {
                arrayListEmptyList2 = CollectionsKt.emptyList();
            }
            List list15 = arrayListEmptyList2;
            List<TabItemModel<InvoiceFilterType>> list16 = this.tabs;
            TabModel tabModel2 = new TabModel(list16, (TabItemModel) CollectionsKt.first((List) list16));
            InvoiceItemsViewModel.Companion companion4 = InvoiceItemsViewModel.INSTANCE;
            items2 = invoiceScan3.getItems();
            if (items2 == null) {
                items2 = CollectionsKt.emptyList();
            }
            List<InvoiceScanItem> list17 = items2;
            totalAmount = invoiceScan3.getTotalAmount();
            if (totalAmount != null) {
                dDoubleValue = totalAmount.doubleValue();
            } else {
                dDoubleValue = 0.0d;
            }
            freightAmount = invoiceScan3.getFreightAmount();
            if (freightAmount != null) {
                dDoubleValue2 = freightAmount.doubleValue();
            } else {
                dDoubleValue2 = 0.0d;
            }
            Double taxAmount4 = invoiceScan3.getTaxAmount();
            InvoiceItemsModel invoiceItemsModel2 = new InvoiceItemsModel(list13, list15, (PartDetailModel) null, false, companion4.calculateTotals(list17, dDoubleValue, dDoubleValue2, taxAmount4 != null ? taxAmount4.doubleValue() : 0.0d), (List) null, tabModel2, 44, (DefaultConstructorMarker) null);
            InvoiceDetailActionButtonType invoiceDetailActionButtonType2 = InvoiceDetailActionButtonType.DeleteInvoiceScan;
            invoiceScanAttachmentInfo = invoiceScan3.getInvoiceScanAttachmentInfo();
            if (invoiceScanAttachmentInfo != null) {
                pDFModel = new PDFModel(invoiceScanAttachmentInfo.getFirst(), invoiceScanAttachmentInfo.getSecond(), invoiceScanAttachmentInfo.getSecond(), (PDFDocumentModel) null, 8, (DefaultConstructorMarker) null);
            } else {
                pDFModel = null;
            }
            return new InvoiceDetailModel(invoiceScan3, (WorkfileInvoiceDetail) null, invoiceID2, invoiceExtractID2, invoiceScanID2, formFieldProperty9, formFieldProperty10, formFieldProperty11, formFieldProperty13, dropDownFieldProperty2, formFieldProperty14, formFieldProperty15, formFieldProperty16, formFieldProperty12, invoiceItemsModel2, invoiceDetailActionButtonType2, pDFModel, 2, (DefaultConstructorMarker) null);
        }
        return coroutine_suspended;
    }

    private final List<PickerItem<InvoicePaymentType>> getInvoicePaymentTypes(InvoicePaymentType selectedInvoicePaymentType, InvoicePaymentType defaultInvoicePaymentType) {
        if (selectedInvoicePaymentType == null) {
            selectedInvoicePaymentType = defaultInvoicePaymentType == null ? InvoicePaymentType.OnAccount : defaultInvoicePaymentType;
        }
        EnumEntries<InvoicePaymentType> entries = InvoicePaymentType.getEntries();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));
        for (InvoicePaymentType invoicePaymentType : entries) {
            arrayList.add(new PickerItem(invoicePaymentType.name(), invoicePaymentType.getDisplayName(), invoicePaymentType, invoicePaymentType.getRawValue().intValue() == selectedInvoicePaymentType.getRawValue().intValue()));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:46:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:55:0x0103  */
    /* JADX WARN: Code duplicated, block: B:57:0x0123  */
    /* JADX WARN: Code duplicated, block: B:67:0x00fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0135, code lost:
    
        if (r13 == r1) goto L59;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:55:0x0103, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getRepairOrderDetails(java.lang.Long r12, kotlin.coroutines.Continuation<? super com.cccis.cccone.xrfmobile.common.repairOrder.RepairOrderDetails> r13) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 357
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailModelFactory.getRepairOrderDetails(java.lang.Long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object searchRepairOrderById(long j, Continuation<? super RepairOrderDetails> continuation) {
        return getRepairOrderDetails(Boxing.boxLong(j), continuation);
    }
}
