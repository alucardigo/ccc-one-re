package com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList;

import androidx.compose.runtime.ComposerKt;
import androidx.core.app.NotificationCompat;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoice.InvoiceScanHeader;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceScanUploadRecord;
import com.cccis.cccone.rfmobilex.parts.invoicing.service.IPartsService;
import com.cccis.cccone.rfmobilex.parts.invoicing.viewModel.InvoiceSearchResultViewModel;
import com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase;
import com.cccis.cccone.xrfmobile.core.date.LocalDateTime_ExtKt;
import com.cccis.cccone.xrfmobile.core.exceptions.CCCBusinessLogicException;
import com.cccis.cccone.xrfmobile.core.exceptions.CCCException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.datetime.LocalDate;
import kotlinx.datetime.LocalDateTime;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: InvoiceListViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u0019\u001a\u0004\u0018\u00010\u0016H\u0002J\u0006\u0010\u001a\u001a\u00020\u001bJ\u0016\u0010\"\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&J\u0016\u0010'\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020$H\u0082@¢\u0006\u0002\u0010(J\u000e\u0010)\u001a\u00020\u001b2\u0006\u0010*\u001a\u00020+J$\u0010,\u001a\u00020\u001b2\u0006\u0010-\u001a\u00020\u00102\u0006\u0010.\u001a\u00020\u00052\n\b\u0002\u0010/\u001a\u0004\u0018\u000100H\u0002J;\u00101\u001a\u00020\u001b2\u0006\u00102\u001a\u00020$2\u0006\u00103\u001a\u00020\u00052\n\b\u0002\u00104\u001a\u0004\u0018\u00010$2\u0006\u00105\u001a\u00020\u00052\n\b\u0002\u00106\u001a\u0004\u0018\u000107¢\u0006\u0002\u00108J\u0016\u00109\u001a\u00020\u001b2\u0006\u0010:\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010;J\u001b\u0010<\u001a\u00020\u001b2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020+0\u000fH\u0000¢\u0006\u0002\b>J\u001b\u0010?\u001a\u00020\u001b2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020A0\u000fH\u0000¢\u0006\u0002\bBR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u001a\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u000f0\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u001a\u0010\u001c\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006C"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceList/InvoiceListViewModel;", "Lcom/cccis/cccone/xrfmobile/common/CCCSharedViewModelBase;", "<init>", "()V", "processingGroupTitle", "", "partsService", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/service/IPartsService;", "deleteProcessingInvoiceScanTitle", "getDeleteProcessingInvoiceScanTitle", "()Ljava/lang/String;", "deleteProcessingInvoiceScanMessage", "getDeleteProcessingInvoiceScanMessage", "_invoices", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/viewModel/InvoiceSearchResultViewModel;", "invoices", "Lkotlinx/coroutines/flow/StateFlow;", "getInvoices", "()Lkotlinx/coroutines/flow/StateFlow;", "_groupedInvoices", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceList/InvoiceGroup;", "groupedInvoices", "getGroupedInvoices", "getProcessingGroup", "clear", "", "emptyInvoicesViewModel", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceList/EmptyInvoicesViewModel;", "getEmptyInvoicesViewModel", "()Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceList/EmptyInvoicesViewModel;", "setEmptyInvoicesViewModel", "(Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceList/EmptyInvoicesViewModel;)V", "addProcessingInvoiceScan", "invoiceExtractId", "", "uploadDateTime", "Lkotlinx/datetime/LocalDateTime;", "removeProcessingInvoice", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addInvoiceScan", "scanResult", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/InvoiceScanHeader;", "addInvoiceToGroup", "invoiceViewModel", "groupTitle", "groupBy", "Lkotlinx/datetime/LocalDate;", "updateInvoiceScan", "invoiceScanId", NotificationCompat.CATEGORY_STATUS, "repairOrderId", "vendorName", "invoiceTotal", "", "(JLjava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Double;)V", "onDeleteInvoiceScan", "item", "(Lcom/cccis/cccone/rfmobilex/parts/invoicing/viewModel/InvoiceSearchResultViewModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setInvoiceHeaders", "headers", "setInvoiceHeaders$parts", "setProcessingInvoices", "invoiceScans", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScanUploadRecord;", "setProcessingInvoices$parts", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InvoiceListViewModel extends CCCSharedViewModelBase {
    private final MutableStateFlow<List<InvoiceGroup>> _groupedInvoices;
    private final MutableStateFlow<List<InvoiceSearchResultViewModel>> _invoices;
    private final String deleteProcessingInvoiceScanMessage;
    private final String deleteProcessingInvoiceScanTitle;
    private EmptyInvoicesViewModel emptyInvoicesViewModel;
    private final StateFlow<List<InvoiceGroup>> groupedInvoices;
    private final StateFlow<List<InvoiceSearchResultViewModel>> invoices;
    private final IPartsService partsService;
    private final String processingGroupTitle = "PROCESSING";

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoiceListViewModel$onDeleteInvoiceScan$1, reason: invalid class name */
    /* JADX INFO: compiled from: InvoiceListViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoiceListViewModel", f = "InvoiceListViewModel.kt", i = {0, 1, 1, 2}, l = {ComposerKt.referenceKey, 211, 216}, m = "onDeleteInvoiceScan", n = {"item", "item", "ex", "item"}, nl = {ComposerKt.reuseKey, 213, 217}, s = {"L$0", "L$0", "L$1", "L$0"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InvoiceListViewModel.this.onDeleteInvoiceScan(null, this);
        }
    }

    public InvoiceListViewModel() {
        Scope rootScope;
        InvoiceListViewModel invoiceListViewModel = this;
        if (invoiceListViewModel instanceof KoinScopeComponent) {
            rootScope = ((KoinScopeComponent) invoiceListViewModel).getScope();
        } else {
            rootScope = invoiceListViewModel.getKoin().getScopeRegistry().getRootScope();
        }
        this.partsService = (IPartsService) rootScope.get(Reflection.getOrCreateKotlinClass(IPartsService.class), null, null);
        this.deleteProcessingInvoiceScanTitle = "Invoice Processing";
        this.deleteProcessingInvoiceScanMessage = "Details for this invoice will be available when processing is complete.  Select \"Delete\" to remove this invoice from your list or select \"Cancel\" to wait for the invoice to process.";
        MutableStateFlow<List<InvoiceSearchResultViewModel>> MutableStateFlow = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this._invoices = MutableStateFlow;
        this.invoices = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow<List<InvoiceGroup>> MutableStateFlow2 = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this._groupedInvoices = MutableStateFlow2;
        this.groupedInvoices = FlowKt.asStateFlow(MutableStateFlow2);
        this.emptyInvoicesViewModel = new EmptyInvoicesViewModel(null, null, 3, null);
    }

    public final String getDeleteProcessingInvoiceScanTitle() {
        return this.deleteProcessingInvoiceScanTitle;
    }

    public final String getDeleteProcessingInvoiceScanMessage() {
        return this.deleteProcessingInvoiceScanMessage;
    }

    public final StateFlow<List<InvoiceSearchResultViewModel>> getInvoices() {
        return this.invoices;
    }

    public final StateFlow<List<InvoiceGroup>> getGroupedInvoices() {
        return this.groupedInvoices;
    }

    private final InvoiceGroup getProcessingGroup() {
        Object next;
        Iterator<T> it = this._groupedInvoices.getValue().iterator();
        while (it.hasNext()) {
            next = it.next();
            String upperCase = ((InvoiceGroup) next).getTitle().toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            if (Intrinsics.areEqual(upperCase, this.processingGroupTitle)) {
                return (InvoiceGroup) next;
            }
        }
        next = null;
        return (InvoiceGroup) next;
    }

    public final void clear() {
        this._invoices.setValue(CollectionsKt.emptyList());
        this._groupedInvoices.setValue(CollectionsKt.emptyList());
    }

    public final EmptyInvoicesViewModel getEmptyInvoicesViewModel() {
        return this.emptyInvoicesViewModel;
    }

    public final void setEmptyInvoicesViewModel(EmptyInvoicesViewModel emptyInvoicesViewModel) {
        Intrinsics.checkNotNullParameter(emptyInvoicesViewModel, "<set-?>");
        this.emptyInvoicesViewModel = emptyInvoicesViewModel;
    }

    public final void addProcessingInvoiceScan(long invoiceExtractId, LocalDateTime uploadDateTime) {
        List<InvoiceSearchResultViewModel> items;
        Intrinsics.checkNotNullParameter(uploadDateTime, "uploadDateTime");
        InvoiceGroup processingGroup = getProcessingGroup();
        Object obj = null;
        if (processingGroup != null && (items = processingGroup.getItems()) != null) {
            for (Object obj2 : items) {
                Long invoiceExtractId2 = ((InvoiceSearchResultViewModel) obj2).getInvoiceExtractId();
                if (invoiceExtractId2 != null && invoiceExtractId2.longValue() == invoiceExtractId) {
                    obj = obj2;
                    break;
                }
            }
            obj = (InvoiceSearchResultViewModel) obj;
        }
        if (obj != null) {
            return;
        }
        addInvoiceToGroup$default(this, new InvoiceSearchResultViewModel(null, null, Long.valueOf(invoiceExtractId), "processing", uploadDateTime, null, null, null, null, null, null, null, 4067, null), this.processingGroupTitle, null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object removeProcessingInvoice(long j, Continuation<? super Unit> continuation) {
        Object next;
        InvoiceGroup processingGroup = getProcessingGroup();
        if (processingGroup != null) {
            List mutableList = CollectionsKt.toMutableList((Collection) processingGroup.getItems());
            Iterator it = mutableList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                Long invoiceExtractId = ((InvoiceSearchResultViewModel) next).getInvoiceExtractId();
                if (invoiceExtractId != null && invoiceExtractId.longValue() == j) {
                    break;
                }
            }
            InvoiceSearchResultViewModel invoiceSearchResultViewModel = (InvoiceSearchResultViewModel) next;
            if (invoiceSearchResultViewModel != null) {
                mutableList.remove(invoiceSearchResultViewModel);
                boolean zIsEmpty = mutableList.isEmpty();
                MutableStateFlow<List<InvoiceGroup>> mutableStateFlow = this._groupedInvoices;
                if (zIsEmpty) {
                    List<InvoiceGroup> value = mutableStateFlow.getValue();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : value) {
                        if (!Intrinsics.areEqual((InvoiceGroup) obj, processingGroup)) {
                            arrayList.add(obj);
                        }
                    }
                    mutableStateFlow.setValue(arrayList);
                } else {
                    List<InvoiceGroup> value2 = mutableStateFlow.getValue();
                    ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(value2, 10));
                    for (InvoiceGroup invoiceGroupCopy$default : value2) {
                        if (Intrinsics.areEqual(invoiceGroupCopy$default, processingGroup)) {
                            invoiceGroupCopy$default = InvoiceGroup.copy$default(invoiceGroupCopy$default, mutableList, null, null, 6, null);
                        }
                        arrayList2.add(invoiceGroupCopy$default);
                    }
                    mutableStateFlow.setValue(arrayList2);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public final void addInvoiceScan(InvoiceScanHeader scanResult) throws Exception {
        String asRelativeDate;
        LocalDate date;
        Intrinsics.checkNotNullParameter(scanResult, "scanResult");
        if (scanResult.getIsProcessing()) {
            if (scanResult.getInvoiceExtractID() == null) {
                throw new CCCBusinessLogicException("ScanResult in processing state is missing invoiceExtractId", 0, null, 6, null);
            }
            addProcessingInvoiceScan(scanResult.getInvoiceExtractID().longValue(), scanResult.getCreatedDateTime());
            return;
        }
        InvoiceSearchResultViewModel invoiceSearchResultViewModel = new InvoiceSearchResultViewModel(scanResult.getInvoiceID(), scanResult.getInvoiceScanID(), scanResult.getInvoiceExtractID(), scanResult.getInvoiceStatus(), scanResult.getCreatedDateTime(), scanResult.getModifiedDateTime(), scanResult.getReceivedDate(), scanResult.getRepairOrderID(), scanResult.getRepairOrderNumber(), scanResult.getVendorName(), scanResult.getInvoiceNumber(), scanResult.getInvoiceAmount());
        List mutableList = CollectionsKt.toMutableList((Collection) this._invoices.getValue());
        mutableList.add(invoiceSearchResultViewModel);
        this._invoices.setValue(CollectionsKt.sortedWith(mutableList, new Comparator() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoiceListViewModel$addInvoiceScan$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                InvoiceSearchResultViewModel invoiceSearchResultViewModel2 = (InvoiceSearchResultViewModel) t2;
                LocalDateTime receivedDate = invoiceSearchResultViewModel2.getReceivedDate();
                if (receivedDate == null) {
                    receivedDate = invoiceSearchResultViewModel2.getCreatedDateTime();
                }
                LocalDateTime localDateTime = receivedDate;
                InvoiceSearchResultViewModel invoiceSearchResultViewModel3 = (InvoiceSearchResultViewModel) t;
                LocalDateTime receivedDate2 = invoiceSearchResultViewModel3.getReceivedDate();
                if (receivedDate2 == null) {
                    receivedDate2 = invoiceSearchResultViewModel3.getCreatedDateTime();
                }
                return ComparisonsKt.compareValues(localDateTime, receivedDate2);
            }
        }));
        LocalDateTime receivedDate = invoiceSearchResultViewModel.getReceivedDate();
        if (receivedDate == null || (asRelativeDate = LocalDateTime_ExtKt.formatAsRelativeDate(receivedDate)) == null) {
            asRelativeDate = LocalDateTime_ExtKt.formatAsRelativeDate(invoiceSearchResultViewModel.getCreatedDateTime());
        }
        LocalDateTime receivedDate2 = invoiceSearchResultViewModel.getReceivedDate();
        if (receivedDate2 == null || (date = receivedDate2.getDate()) == null) {
            date = invoiceSearchResultViewModel.getCreatedDateTime().getDate();
        }
        addInvoiceToGroup(invoiceSearchResultViewModel, asRelativeDate, date);
    }

    static /* synthetic */ void addInvoiceToGroup$default(InvoiceListViewModel invoiceListViewModel, InvoiceSearchResultViewModel invoiceSearchResultViewModel, String str, LocalDate localDate, int i, Object obj) {
        if ((i & 4) != 0) {
            localDate = null;
        }
        invoiceListViewModel.addInvoiceToGroup(invoiceSearchResultViewModel, str, localDate);
    }

    private final void addInvoiceToGroup(InvoiceSearchResultViewModel invoiceViewModel, String groupTitle, LocalDate groupBy) {
        Object next;
        InvoiceGroup invoiceGroupCopy$default;
        List<InvoiceGroup> mutableList = CollectionsKt.toMutableList((Collection) this._groupedInvoices.getValue());
        Iterator it = mutableList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            InvoiceGroup invoiceGroup = (InvoiceGroup) next;
            String upperCase = invoiceGroup.getTitle().toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            String upperCase2 = groupTitle.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
            if (Intrinsics.areEqual(upperCase, upperCase2) && Intrinsics.areEqual(invoiceGroup.getGroupBy(), groupBy)) {
                break;
            }
        }
        InvoiceGroup invoiceGroup2 = (InvoiceGroup) next;
        if (invoiceGroup2 != null) {
            List mutableList2 = CollectionsKt.toMutableList((Collection) invoiceGroup2.getItems());
            mutableList2.add(invoiceViewModel);
            mutableList.remove(invoiceGroup2);
            if (Intrinsics.areEqual(invoiceGroup2.getTitle(), this.processingGroupTitle)) {
                invoiceGroupCopy$default = InvoiceGroup.copy$default(invoiceGroup2, CollectionsKt.sortedWith(mutableList2, new Comparator() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoiceListViewModel$addInvoiceToGroup$$inlined$sortedByDescending$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues(((InvoiceSearchResultViewModel) t2).getCreatedDateTime(), ((InvoiceSearchResultViewModel) t).getCreatedDateTime());
                    }
                }), null, null, 6, null);
            } else {
                final Comparator comparator = new Comparator() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoiceListViewModel$addInvoiceToGroup$$inlined$compareBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues(((InvoiceSearchResultViewModel) t).getVendorName(), ((InvoiceSearchResultViewModel) t2).getVendorName());
                    }
                };
                invoiceGroupCopy$default = InvoiceGroup.copy$default(invoiceGroup2, CollectionsKt.sortedWith(mutableList2, ComparisonsKt.nullsFirst(new Comparator() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoiceListViewModel$addInvoiceToGroup$$inlined$thenBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        int iCompare = comparator.compare(t, t2);
                        return iCompare != 0 ? iCompare : ComparisonsKt.compareValues(((InvoiceSearchResultViewModel) t).getRepairOrderNumber(), ((InvoiceSearchResultViewModel) t2).getRepairOrderNumber());
                    }
                })), null, null, 6, null);
            }
            mutableList.add(invoiceGroupCopy$default);
        } else {
            List listListOf = CollectionsKt.listOf(invoiceViewModel);
            String upperCase3 = groupTitle.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase3, "toUpperCase(...)");
            mutableList.add(new InvoiceGroup(listListOf, upperCase3, groupBy));
        }
        final Comparator comparatorNullsLast = ComparisonsKt.nullsLast(ComparisonsKt.naturalOrder());
        CollectionsKt.sortWith(mutableList, new Comparator() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoiceListViewModel$addInvoiceToGroup$$inlined$compareByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return comparatorNullsLast.compare(((InvoiceGroup) t2).getGroupBy(), ((InvoiceGroup) t).getGroupBy());
            }
        });
        this._groupedInvoices.setValue(mutableList);
    }

    public static /* synthetic */ void updateInvoiceScan$default(InvoiceListViewModel invoiceListViewModel, long j, String str, Long l, String str2, Double d, int i, Object obj) throws Exception {
        if ((i & 4) != 0) {
            l = null;
        }
        if ((i & 16) != 0) {
            d = null;
        }
        invoiceListViewModel.updateInvoiceScan(j, str, l, str2, d);
    }

    public final void updateInvoiceScan(long invoiceScanId, String status, Long repairOrderId, String vendorName, Double invoiceTotal) throws Exception {
        Object next;
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(vendorName, "vendorName");
        Iterator<T> it = this._invoices.getValue().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Long invoiceScanId2 = ((InvoiceSearchResultViewModel) next).getInvoiceScanId();
            if (invoiceScanId2 != null && invoiceScanId2.longValue() == invoiceScanId) {
                break;
            }
        }
        InvoiceSearchResultViewModel invoiceSearchResultViewModel = (InvoiceSearchResultViewModel) next;
        if (invoiceSearchResultViewModel == null) {
            throw new CCCException("Invoice not found by id: " + invoiceScanId, null, 2, null);
        }
        InvoiceSearchResultViewModel invoiceSearchResultViewModelCopy$default = InvoiceSearchResultViewModel.copy$default(invoiceSearchResultViewModel, null, null, null, status, null, null, null, repairOrderId, null, vendorName, null, invoiceTotal, 1399, null);
        List<InvoiceSearchResultViewModel> mutableList = CollectionsKt.toMutableList((Collection) this._invoices.getValue());
        int iIndexOf = mutableList.indexOf(invoiceSearchResultViewModel);
        mutableList.remove(invoiceSearchResultViewModel);
        mutableList.add(iIndexOf, invoiceSearchResultViewModelCopy$default);
        this._invoices.setValue(mutableList);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a1, code lost:
    
        if (r8 == r1) goto L39;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v3, types: [long] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object onDeleteInvoiceScan(com.cccis.cccone.rfmobilex.parts.invoicing.viewModel.InvoiceSearchResultViewModel r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 222
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoiceListViewModel.onDeleteInvoiceScan(com.cccis.cccone.rfmobilex.parts.invoicing.viewModel.InvoiceSearchResultViewModel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void setInvoiceHeaders$parts(List<InvoiceScanHeader> headers) throws Exception {
        Intrinsics.checkNotNullParameter(headers, "headers");
        Iterator<T> it = headers.iterator();
        while (it.hasNext()) {
            addInvoiceScan((InvoiceScanHeader) it.next());
        }
    }

    public final void setProcessingInvoices$parts(List<InvoiceScanUploadRecord> invoiceScans) {
        Intrinsics.checkNotNullParameter(invoiceScans, "invoiceScans");
        for (InvoiceScanUploadRecord invoiceScanUploadRecord : invoiceScans) {
            addProcessingInvoiceScan(invoiceScanUploadRecord.getInvoiceExtractId(), invoiceScanUploadRecord.getUploadedDateTime());
        }
    }
}
