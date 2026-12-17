package com.cccis.cccone.rfmobilex.parts.invoicing.service;

import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.domainObjects.rfcloud.account.Account;
import com.cccis.cccone.domainObjects.rfcloud.invoice.InvoicePaymentType;
import com.cccis.cccone.domainObjects.rfcloud.repairOrder.RepairOrderPartInfo;
import com.cccis.cccone.domainObjects.rfcloud.repairOrder.RepairPhaseKt;
import com.cccis.cccone.domainObjects.rfcloud.user.User;
import com.cccis.cccone.domainObjects.rfcloud.vehicle.Vehicle;
import com.cccis.cccone.domainObjects.rfcloud.vendor.Vendor;
import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentClassificationType;
import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeader;
import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeaderTagType;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoice.GetInvoiceResponse;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoice.GetInvoiceScanHeaderResponse;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoice.InvoiceScanHeader;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoice.InvoiceStatus;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoice.WorkfileInvoiceDetail;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoice.WorkfileInvoiceItem;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.GetInvoiceScanResponse;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceScan;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceScanItem;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceScanItemStatus;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceScanStatus;
import com.cccis.cccone.rfmobilex.parts.partScanner.domainObjects.InvoicePartScanSearchResponse;
import com.cccis.cccone.rfmobilex.parts.partScanner.domainObjects.InvoicePartScanSearchResult;
import com.cccis.cccone.xrfmobile.core.analytics.IAnalyticsService;
import com.cccis.cccone.xrfmobile.core.date.DateTime_ExtKt;
import com.cccis.cccone.xrfmobile.core.io.ISecureFileSystemCache;
import com.cccis.cccone.xrfmobile.core.pendo.IPendoService;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.cccis.cccone.xrfmobile.services.environment.IEnvironmentSettingsService;
import com.google.logging.type.LogSeverity;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.datetime.LocalDateTime;
import org.threeten.bp.chrono.HijrahDate;

/* JADX INFO: compiled from: MockPartsService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u0011J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0096@¢\u0006\u0002\u0010\u0016J\u001c\u0010\u0017\u001a\u00020\u00132\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0096@¢\u0006\u0002\u0010\u001bJL\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u001f\u001a\u0004\u0018\u00010\u00152\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\u00192\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\u0019H\u0096@¢\u0006\u0002\u0010#J\u0016\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0015H\u0096@¢\u0006\u0002\u0010\u0016J\u0016\u0010'\u001a\u00020(2\u0006\u0010\u0014\u001a\u00020\u0015H\u0096@¢\u0006\u0002\u0010\u0016J\b\u0010)\u001a\u00020*H\u0002J\b\u0010+\u001a\u00020%H\u0002J\u0012\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u001aH\u0002J\b\u0010/\u001a\u00020\u001aH\u0002J\b\u00100\u001a\u00020!H\u0002J\b\u00101\u001a\u000202H\u0002J\b\u00103\u001a\u00020!H\u0002J\b\u00104\u001a\u00020!H\u0002J\b\u00105\u001a\u00020!H\u0002J\b\u00106\u001a\u00020!H\u0002J\b\u00107\u001a\u00020!H\u0002J\u000e\u00108\u001a\b\u0012\u0004\u0012\u0002090\u0019H\u0002J\b\u0010:\u001a\u00020;H\u0002J\b\u0010<\u001a\u00020=H\u0002J\u001c\u0010>\u001a\u000e\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020A0?2\u0006\u0010B\u001a\u00020\u0015H\u0002J\b\u0010C\u001a\u00020!H\u0002J\b\u0010D\u001a\u00020EH\u0002J\b\u0010F\u001a\u00020\u0015H\u0002J\b\u0010G\u001a\u00020!H\u0002J\b\u0010H\u001a\u00020!H\u0002R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006I"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/service/MockPartsService;", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/service/PartsService;", "environmentSettingsService", "Lcom/cccis/cccone/xrfmobile/services/environment/IEnvironmentSettingsService;", "analyticsService", "Lcom/cccis/cccone/xrfmobile/core/analytics/IAnalyticsService;", "fileSystemCache", "Lcom/cccis/cccone/xrfmobile/core/io/ISecureFileSystemCache;", "pendoService", "Lcom/cccis/cccone/xrfmobile/core/pendo/IPendoService;", "<init>", "(Lcom/cccis/cccone/xrfmobile/services/environment/IEnvironmentSettingsService;Lcom/cccis/cccone/xrfmobile/core/analytics/IAnalyticsService;Lcom/cccis/cccone/xrfmobile/core/io/ISecureFileSystemCache;Lcom/cccis/cccone/xrfmobile/core/pendo/IPendoService;)V", "searchPartCounter", "", "getInvoices", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/GetInvoiceScanHeaderResponse;", "repairFacilityId", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "archiveInvoiceScan", "", "invoiceExtractId", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "confirmParts", "invoicePartItems", "", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/WorkfileInvoiceItem;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "searchPartInfo", "Lcom/cccis/cccone/rfmobilex/parts/partScanner/domainObjects/InvoicePartScanSearchResponse;", "invoiceID", "repairOrderId", "ocrData", "", "barcodeData", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getInvoice", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/GetInvoiceResponse;", "invoiceId", "getInvoiceScan", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/GetInvoiceScanResponse;", "createMockRepairOrderPartInfo", "Lcom/cccis/cccone/domainObjects/rfcloud/repairOrder/RepairOrderPartInfo;", "createMockGetInvoiceResponse", "createMockROInvoiceHeader", "Lcom/cccis/cccone/rfmobilex/parts/partScanner/domainObjects/InvoicePartScanSearchResult;", "invoiceItem", "createMockInvoiceItem", "generateRandomVIN", "createMockVehicle", "Lcom/cccis/cccone/domainObjects/rfcloud/vehicle/Vehicle;", "generateRandomCarMake", "generateRandomCarModel", "generateRandomCarColor", "generateRandomPartNumber", "generateRandomCarPartDescription", "createMockInvoiceSearchResults", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/InvoiceScanHeader;", "createMockAccount", "Lcom/cccis/cccone/domainObjects/rfcloud/account/Account;", "createMockVendor", "Lcom/cccis/cccone/domainObjects/rfcloud/vendor/Vendor;", "createMockInvoiceScan", "Lkotlin/Pair;", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScan;", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/WorkfileInvoiceDetail;", "procurementExtractId", "generateRandomInvoiceNumber", "generateRandomAmount", "", "generateRandomRepairOrderId", "generateRandomRepairOrderNumber", "generateRandomVendorName", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MockPartsService extends PartsService {
    private int searchPartCounter;

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.parts.invoicing.service.MockPartsService$getInvoiceScan$1, reason: invalid class name */
    /* JADX INFO: compiled from: MockPartsService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.parts.invoicing.service.MockPartsService", f = "MockPartsService.kt", i = {0, 0, 0}, l = {98}, m = "getInvoiceScan", n = {"mockInvoiceScan", "mockWorkfileInvoiceDetail", "invoiceExtractId"}, nl = {104}, s = {"L$0", "L$1", "J$0"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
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
            return MockPartsService.this.getInvoiceScan(0L, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.parts.invoicing.service.MockPartsService$getInvoices$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MockPartsService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.parts.invoicing.service.MockPartsService", f = "MockPartsService.kt", i = {0}, l = {47}, m = "getInvoices", n = {"repairFacilityId"}, nl = {49}, s = {"I$0"}, v = 2)
    static final class C08861 extends ContinuationImpl {
        int I$0;
        int label;
        /* synthetic */ Object result;

        C08861(Continuation<? super C08861> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MockPartsService.this.getInvoices(0, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.parts.invoicing.service.MockPartsService$searchPartInfo$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MockPartsService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.parts.invoicing.service.MockPartsService", f = "MockPartsService.kt", i = {0, 0, 0, 0, 0}, l = {74}, m = "searchPartInfo", n = {"invoiceID", "invoiceExtractId", "repairOrderId", "ocrData", "barcodeData"}, nl = {76}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"}, v = 2)
    static final class C08871 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C08871(Continuation<? super C08871> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MockPartsService.this.searchPartInfo(null, null, null, null, null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MockPartsService(IEnvironmentSettingsService environmentSettingsService, IAnalyticsService analyticsService, ISecureFileSystemCache fileSystemCache, IPendoService pendoService) {
        super(environmentSettingsService, analyticsService, fileSystemCache, pendoService);
        Intrinsics.checkNotNullParameter(environmentSettingsService, "environmentSettingsService");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(fileSystemCache, "fileSystemCache");
        Intrinsics.checkNotNullParameter(pendoService, "pendoService");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.cccis.cccone.rfmobilex.parts.invoicing.service.PartsService, com.cccis.cccone.rfmobilex.parts.invoicing.service.IPartsService
    public Object getInvoices(int i, Continuation<? super GetInvoiceScanHeaderResponse> continuation) {
        C08861 c08861;
        if (continuation instanceof C08861) {
            c08861 = (C08861) continuation;
            if ((c08861.label & Integer.MIN_VALUE) != 0) {
                c08861.label -= Integer.MIN_VALUE;
            } else {
                c08861 = new C08861(continuation);
            }
        } else {
            c08861 = new C08861(continuation);
        }
        Object obj = c08861.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c08861.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            c08861.I$0 = i;
            c08861.label = 1;
            if (DelayKt.delay(3000L, c08861) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i3 = c08861.I$0;
            ResultKt.throwOnFailure(obj);
        }
        List<InvoiceScanHeader> listCreateMockInvoiceSearchResults = createMockInvoiceSearchResults();
        return new GetInvoiceScanHeaderResponse(listCreateMockInvoiceSearchResults, listCreateMockInvoiceSearchResults.size());
    }

    @Override // com.cccis.cccone.rfmobilex.parts.invoicing.service.PartsService, com.cccis.cccone.rfmobilex.parts.invoicing.service.IPartsService
    public Object archiveInvoiceScan(long j, Continuation<? super Unit> continuation) {
        Object objDelay = DelayKt.delay(3000L, continuation);
        return objDelay == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDelay : Unit.INSTANCE;
    }

    @Override // com.cccis.cccone.rfmobilex.parts.invoicing.service.PartsService, com.cccis.cccone.rfmobilex.parts.invoicing.service.IPartsService
    public Object confirmParts(List<WorkfileInvoiceItem> list, Continuation<? super Unit> continuation) {
        Object objDelay = DelayKt.delay(3000L, continuation);
        return objDelay == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDelay : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.cccis.cccone.rfmobilex.parts.invoicing.service.PartsService, com.cccis.cccone.rfmobilex.parts.invoicing.service.IPartsService
    public Object searchPartInfo(Long l, Long l2, Long l3, List<String> list, List<String> list2, Continuation<? super InvoicePartScanSearchResponse> continuation) {
        C08871 c08871;
        if (continuation instanceof C08871) {
            c08871 = (C08871) continuation;
            if ((c08871.label & Integer.MIN_VALUE) != 0) {
                c08871.label -= Integer.MIN_VALUE;
            } else {
                c08871 = new C08871(continuation);
            }
        } else {
            c08871 = new C08871(continuation);
        }
        Object obj = c08871.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c08871.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            c08871.L$0 = l;
            c08871.L$1 = SpillingKt.nullOutSpilledVariable(l2);
            c08871.L$2 = SpillingKt.nullOutSpilledVariable(l3);
            c08871.L$3 = list;
            c08871.L$4 = list2;
            c08871.label = 1;
            if (DelayKt.delay(3000L, c08871) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list2 = (List) c08871.L$4;
            list = (List) c08871.L$3;
            l = (Long) c08871.L$0;
            ResultKt.throwOnFailure(obj);
        }
        TracerKt.getTracerX().traceDebug("Searching for part info with invoiceID: " + l + ", ocrData: " + list + ", barcodeData: " + list2, EventNames.Categories.EVENT_CATEGORY_NAME_WORKFILE_PARTS);
        int i2 = this.searchPartCounter % 3;
        WorkfileInvoiceItem workfileInvoiceItemCreateMockInvoiceItem = i2 > 1 ? createMockInvoiceItem() : null;
        this.searchPartCounter++;
        ArrayList arrayList = new ArrayList(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            arrayList.add(createMockROInvoiceHeader(workfileInvoiceItemCreateMockInvoiceItem));
        }
        return new InvoicePartScanSearchResponse(arrayList);
    }

    @Override // com.cccis.cccone.rfmobilex.parts.invoicing.service.PartsService, com.cccis.cccone.rfmobilex.parts.invoicing.service.IPartsService
    public Object getInvoice(long j, Continuation<? super GetInvoiceResponse> continuation) {
        return createMockGetInvoiceResponse();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.cccis.cccone.rfmobilex.parts.invoicing.service.PartsService, com.cccis.cccone.rfmobilex.parts.invoicing.service.IPartsService
    public Object getInvoiceScan(long j, Continuation<? super GetInvoiceScanResponse> continuation) {
        AnonymousClass1 anonymousClass1;
        InvoiceScan invoiceScan;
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
            Pair<InvoiceScan, WorkfileInvoiceDetail> pairCreateMockInvoiceScan = createMockInvoiceScan(j);
            InvoiceScan invoiceScanComponent1 = pairCreateMockInvoiceScan.component1();
            WorkfileInvoiceDetail workfileInvoiceDetailComponent2 = pairCreateMockInvoiceScan.component2();
            anonymousClass1.L$0 = invoiceScanComponent1;
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(workfileInvoiceDetailComponent2);
            anonymousClass1.J$0 = j;
            anonymousClass1.label = 1;
            if (DelayKt.delay(3000L, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            invoiceScan = invoiceScanComponent1;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = anonymousClass1.J$0;
            InvoiceScan invoiceScan2 = (InvoiceScan) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            invoiceScan = invoiceScan2;
        }
        long j2 = j;
        ArrayList arrayList = new ArrayList(5);
        for (int i2 = 0; i2 < 5; i2++) {
            arrayList.add(createMockRepairOrderPartInfo());
        }
        return new GetInvoiceScanResponse(j2, invoiceScan, null, arrayList);
    }

    private final RepairOrderPartInfo createMockRepairOrderPartInfo() {
        return new RepairOrderPartInfo(generateRandomPartNumber(), generateRandomCarPartDescription(), Random.INSTANCE.nextDouble(10.0d, 500.0d), Random.INSTANCE.nextDouble(5.0d, 400.0d), Integer.valueOf(Random.INSTANCE.nextInt(1, 1000)), createMockAccount(), Random.INSTANCE.nextLong(1000L, 9999L), (short) Random.INSTANCE.nextInt(1, 10), (short) Random.INSTANCE.nextInt(0, 10));
    }

    private final GetInvoiceResponse createMockGetInvoiceResponse() {
        InvoiceStatus invoiceStatus = InvoiceStatus.Draft;
        InvoicePaymentType invoicePaymentType = InvoicePaymentType.OnAccount;
        LocalDateTime localDateTime = LocalDateTime.Companion.parse$default(LocalDateTime.INSTANCE, "2023-10-01T12:00:00", null, 2, null);
        LocalDateTime localDateTime2 = LocalDateTime.Companion.parse$default(LocalDateTime.INSTANCE, "2023-10-02T12:00:00", null, 2, null);
        List listListOf = CollectionsKt.listOf(new AttachmentHeader(false, "MockPhase", "MockLabel", false, (AttachmentClassificationType) null, AttachmentHeaderTagType.IncludeWithWorkFile, "MockCode", (Long) 11111L, "MockMetadata", (Integer) null, (String) null, LocalDateTime.Companion.parse$default(LocalDateTime.INSTANCE, "2023-10-01T12:00:00", null, 2, null), "MockGUID", (Boolean) true, (Long) 12345L, (String) null, (String) null, (List) null, false, true, false, (String) null, false, 6784520, (DefaultConstructorMarker) null));
        int iRandom = RangesKt.random(new IntRange(10, 20), Random.INSTANCE);
        ArrayList arrayList = new ArrayList(iRandom);
        for (int i = 0; i < iRandom; i++) {
            arrayList.add(createMockInvoiceItem());
        }
        return new GetInvoiceResponse(12345L, new WorkfileInvoiceDetail(12345L, 67890L, new Vendor(1L, "Mock Vendor", "http://mockvendor.com", "contact@mockvendor.com", "ACC123", 30, 5, 10.0d, 2.0d, "Thank you for your business", 5.0d, 15.0d, InvoicePaymentType.CreditCard, true, true, false, false, false, false, false, true, false, false, null, null, true, "notify@mockvendor.com", null, null, "Preferred vendor", true, "Main Location", 1, 1, 1, false), 10.0d, invoiceStatus, invoicePaymentType, "CHK987654", "INV987654", false, 500.0d, 20.0d, 30.0d, localDateTime, localDateTime2, "Pending", 54321L, listListOf, arrayList));
    }

    private final InvoicePartScanSearchResult createMockROInvoiceHeader(WorkfileInvoiceItem invoiceItem) {
        return new InvoicePartScanSearchResult(RangesKt.random(new IntRange(1, 1000), Random.INSTANCE), Long.valueOf(RangesKt.random(new IntRange(1, 1000), Random.INSTANCE)), Long.valueOf(RangesKt.random(new IntRange(1, 1000), Random.INSTANCE)), Long.valueOf(RangesKt.random(new IntRange(1, 1000), Random.INSTANCE)), Long.valueOf(RangesKt.random(new IntRange(1, 1000), Random.INSTANCE)), "INV-" + RangesKt.random(new IntRange(1000, HijrahDate.MAX_VALUE_OF_ERA), Random.INSTANCE), "PN-" + RangesKt.random(new IntRange(1000, HijrahDate.MAX_VALUE_OF_ERA), Random.INSTANCE), "Mock Part Description " + RangesKt.random(new IntRange(1, 100), Random.INSTANCE), RangesKt.random(new IntRange(10, 500), Random.INSTANCE), RangesKt.random(new IntRange(5, LogSeverity.WARNING_VALUE), Random.INSTANCE), RangesKt.random(new IntRange(1, 1000), Random.INSTANCE), generateRandomRepairOrderNumber(), generateRandomVIN(), Short.valueOf((short) RangesKt.random(new IntRange(1990, 2023), Random.INSTANCE)), "MK-" + RangesKt.random(new IntRange(1000, HijrahDate.MAX_VALUE_OF_ERA), Random.INSTANCE), generateRandomCarMake(), generateRandomCarModel(), "Sedan", "V6", "b4132454-86be-4d50-91ef-7a4145d30309");
    }

    private final WorkfileInvoiceItem createMockInvoiceItem() {
        return new WorkfileInvoiceItem(Random.INSTANCE.nextLong(1000L, 9999L), 1L, Long.valueOf(Random.INSTANCE.nextLong(1000L, 9999L)), Long.valueOf(Random.INSTANCE.nextLong(1000L, 9999L)), Long.valueOf(Random.INSTANCE.nextLong(1000L, 9999L)), new Account("Type1", "Type Definition", true, 20.0d, "TypeName", "Full Name", 123, "ACC123", "Account Name", 1, true), generateRandomPartNumber(), generateRandomCarPartDescription(), Random.INSTANCE.nextInt(0, 10), Random.INSTANCE.nextDouble(10.0d, 500.0d), Random.INSTANCE.nextDouble(5.0d, 400.0d), Double.valueOf(Random.INSTANCE.nextDouble(100.0d, 1000.0d)), Double.valueOf(Random.INSTANCE.nextDouble(90.0d, 950.0d)), "Repair Order Item 1", Random.INSTANCE.nextDouble(0.0d, 10.0d), "GUID" + Random.INSTANCE.nextInt(1000, HijrahDate.MAX_VALUE_OF_ERA), 1);
    }

    private final String generateRandomVIN() {
        IntRange intRange = new IntRange(1, 17);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange, 10));
        Iterator<Integer> it = intRange.iterator();
        while (it.hasNext()) {
            ((IntIterator) it).nextInt();
            arrayList.add(Character.valueOf(StringsKt.random("ABCDEFGHJKLMNPRSTUVWXYZ0123456789", Random.INSTANCE)));
        }
        return CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, null, 62, null);
    }

    private final Vehicle createMockVehicle() {
        return new Vehicle("SUV", "VIN" + RangesKt.random(new IntRange(1000, HijrahDate.MAX_VALUE_OF_ERA), Random.INSTANCE), "CCC" + RangesKt.random(new IntRange(1000, HijrahDate.MAX_VALUE_OF_ERA), Random.INSTANCE), Integer.valueOf(RangesKt.random(new IntRange(1990, 2023), Random.INSTANCE)), generateRandomCarMake(), "MK" + RangesKt.random(new IntRange(1000, HijrahDate.MAX_VALUE_OF_ERA), Random.INSTANCE), generateRandomCarModel(), "MD" + RangesKt.random(new IntRange(1000, HijrahDate.MAX_VALUE_OF_ERA), Random.INSTANCE), "MN" + RangesKt.random(new IntRange(1000, HijrahDate.MAX_VALUE_OF_ERA), Random.INSTANCE), "Sedan", "BS" + RangesKt.random(new IntRange(1000, HijrahDate.MAX_VALUE_OF_ERA), Random.INSTANCE), "V6", "EN" + RangesKt.random(new IntRange(1000, HijrahDate.MAX_VALUE_OF_ERA), Random.INSTANCE), true, (Boolean) CollectionsKt.random(CollectionsKt.listOf((Object[]) new Boolean[]{true, false}), Random.INSTANCE), Integer.valueOf(RangesKt.random(new IntRange(1, 10), Random.INSTANCE)), Integer.valueOf(RangesKt.random(new IntRange(1, 10), Random.INSTANCE)), Integer.valueOf(RangesKt.random(new IntRange(1, 5), Random.INSTANCE)), Integer.valueOf(RangesKt.random(new IntRange(0, 5), Random.INSTANCE)), generateRandomCarColor(), generateRandomCarColor(), "TR" + RangesKt.random(new IntRange(1000, HijrahDate.MAX_VALUE_OF_ERA), Random.INSTANCE), "PC" + RangesKt.random(new IntRange(1000, HijrahDate.MAX_VALUE_OF_ERA), Random.INSTANCE), "CA", "PLATE " + RangesKt.random(new IntRange(1000, HijrahDate.MAX_VALUE_OF_ERA), Random.INSTANCE), Long.valueOf(RangesKt.random(new IntRange(0, 200000), Random.INSTANCE)), "CH" + RangesKt.random(new IntRange(1000, HijrahDate.MAX_VALUE_OF_ERA), Random.INSTANCE), "SUB" + RangesKt.random(new IntRange(1000, HijrahDate.MAX_VALUE_OF_ERA), Random.INSTANCE), "Option1,Option2", "OSC" + RangesKt.random(new IntRange(1000, HijrahDate.MAX_VALUE_OF_ERA), Random.INSTANCE), "Package1", "Package2", CollectionsKt.listOf((Object[]) new String[]{"Package1", "Package2"}), CollectionsKt.mutableListOf("Option1", "Option2"), CollectionsKt.listOf((Object[]) new String[]{"Option1", "Option2"}), CollectionsKt.listOf((Object[]) new String[]{"Package1", "Package2"}), "Minor impact on the rear bumper", LocalDateTime.Companion.parse$default(LocalDateTime.INSTANCE, "2023-01-01T00:00:00", null, 2, null), LocalDateTime.Companion.parse$default(LocalDateTime.INSTANCE, "2027-11-01T00:00:00", null, 2, null), "Scratch on the left door");
    }

    private final String generateRandomCarMake() {
        return (String) CollectionsKt.random(CollectionsKt.listOf((Object[]) new String[]{"Toyota", "Ford", "Chevrolet", "Honda", "Nissan", "BMW", "Mercedes", "Audi", "Volkswagen", "Hyundai"}), Random.INSTANCE);
    }

    private final String generateRandomCarModel() {
        return (String) CollectionsKt.random(CollectionsKt.listOf((Object[]) new String[]{"Corolla", "F-150", "Civic", "Altima", "Camry", "Accord", "Mustang", "Explorer", "RAV4", "CR-V"}), Random.INSTANCE);
    }

    private final String generateRandomCarColor() {
        return (String) CollectionsKt.random(CollectionsKt.listOf((Object[]) new String[]{"Red", "Blue", "Black", "White", "Silver", "Gray", "Green", "Yellow", "Orange", "Brown"}), Random.INSTANCE);
    }

    private final String generateRandomPartNumber() {
        IntRange intRange = new IntRange(1, Random.INSTANCE.nextInt(4, 13));
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange, 10));
        Iterator<Integer> it = intRange.iterator();
        while (it.hasNext()) {
            ((IntIterator) it).nextInt();
            arrayList.add(Character.valueOf("ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789".charAt(Random.INSTANCE.nextInt(36))));
        }
        return CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, null, 62, null);
    }

    private final String generateRandomCarPartDescription() {
        List listListOf = CollectionsKt.listOf((Object[]) new String[]{"Durable", "High-Quality", "Reliable", "Efficient", "Advanced", "Premium", "Heavy-Duty", "Lightweight", "Compact", "Versatile"});
        List listListOf2 = CollectionsKt.listOf((Object[]) new String[]{"Engine", "Brake Pad", "Suspension", "Alternator", "Radiator", "Battery", "Fuel Pump", "Exhaust", "Transmission", "Air Filter"});
        return ((String) listListOf.get(Random.INSTANCE.nextInt(listListOf.size()))) + ServerSentEventKt.SPACE + ((String) listListOf2.get(Random.INSTANCE.nextInt(listListOf2.size())));
    }

    private final List<InvoiceScanHeader> createMockInvoiceSearchResults() {
        InvoiceScanHeader invoiceScanHeader = new InvoiceScanHeader(null, null, 1L, DateTime_ExtKt.now(LocalDateTime.INSTANCE), null, null, null, null, "Processing", null, generateRandomVendorName(), null, Double.valueOf(generateRandomAmount()), 2803, null);
        String strGenerateRandomInvoiceNumber = generateRandomInvoiceNumber();
        return CollectionsKt.listOf((Object[]) new InvoiceScanHeader[]{invoiceScanHeader, new InvoiceScanHeader(null, 2L, null, LocalDateTime.Companion.parse$default(LocalDateTime.INSTANCE, "2025-03-01T12:00:00", null, 2, null), null, null, null, generateRandomRepairOrderNumber(), "ReadyForReview", null, generateRandomVendorName(), strGenerateRandomInvoiceNumber, Double.valueOf(generateRandomAmount()), 629, null), new InvoiceScanHeader(1L, 3L, 812384821L, LocalDateTime.Companion.parse$default(LocalDateTime.INSTANCE, "2025-04-03T12:00:00", null, 2, null), null, null, null, null, "ReadyForReview", null, generateRandomVendorName(), generateRandomInvoiceNumber(), Double.valueOf(generateRandomAmount()), 752, null), new InvoiceScanHeader(2L, null, 1234214124L, LocalDateTime.Companion.parse$default(LocalDateTime.INSTANCE, "2025-04-04T12:00:00", null, 2, null), null, null, null, null, "ReadyForReview", null, generateRandomVendorName(), generateRandomInvoiceNumber(), Double.valueOf(generateRandomAmount()), 754, null)});
    }

    private final Account createMockAccount() {
        return new Account("Type1", "Type Definition", true, 20.0d, "TypeName", "Full Name", 123, "ACC123", "Account Name", 1, true);
    }

    private final Vendor createMockVendor() {
        return new Vendor(1L, generateRandomVendorName(), "http://vendor1.com", "contact@vendor1.com", "ACC123", 30, 5, 10.0d, 2.0d, "Thank you for your business", 5.0d, 15.0d, InvoicePaymentType.CreditCard, true, true, false, false, false, false, false, true, false, false, null, null, true, "notify@vendor1.com", null, null, "Preferred vendor", true, "Main Location", 1, 1, 1, false);
    }

    private final Pair<InvoiceScan, WorkfileInvoiceDetail> createMockInvoiceScan(long procurementExtractId) {
        String strGenerateRandomRepairOrderNumber = generateRandomRepairOrderNumber();
        long jGenerateRandomRepairOrderId = generateRandomRepairOrderId();
        List listListOf = CollectionsKt.listOf(new AttachmentHeader(false, "Phase1", "Label1", false, (AttachmentClassificationType) null, AttachmentHeaderTagType.IncludeWithWorkFile, "Code1", (Long) 11111L, "Metadata1", (Integer) null, (String) null, LocalDateTime.Companion.parse$default(LocalDateTime.INSTANCE, "2023-10-01T12:00:00", null, 2, null), "GUID1", (Boolean) true, (Long) 22222L, (String) null, (String) null, (List) null, false, true, false, (String) null, false, 6784520, (DefaultConstructorMarker) null));
        Vendor vendorCreateMockVendor = createMockVendor();
        InvoiceScanStatus invoiceScanStatus = InvoiceScanStatus.ReadyForReview;
        InvoicePaymentType invoicePaymentType = InvoicePaymentType.COD;
        String strGenerateRandomInvoiceNumber = generateRandomInvoiceNumber();
        double dGenerateRandomAmount = generateRandomAmount();
        User user = new User(1L, "User1", "Worker User1", "User One");
        User user2 = new User(2L, "User2", "Worker User2", "User Two");
        User user3 = new User(3L, "User3", "Worker User3", "User Three");
        User user4 = new User(1L, "User1", "Worker User1", "User One");
        LocalDateTime localDateTime = LocalDateTime.Companion.parse$default(LocalDateTime.INSTANCE, "2025-10-01T12:00:00", null, 2, null);
        LocalDateTime localDateTimeNow = DateTime_ExtKt.now(LocalDateTime.INSTANCE);
        LocalDateTime localDateTime2 = LocalDateTime.Companion.parse$default(LocalDateTime.INSTANCE, "2025-10-02T12:00:00", null, 2, null);
        LocalDateTime localDateTime3 = LocalDateTime.Companion.parse$default(LocalDateTime.INSTANCE, "2025-10-03T12:00:00", null, 2, null);
        return new Pair<>(new InvoiceScan((Long) 12345L, procurementExtractId, (Long) 54321L, 123, (Long) null, strGenerateRandomRepairOrderNumber, Long.valueOf(jGenerateRandomRepairOrderId), (String) null, listListOf, CollectionsKt.listOf(new InvoiceScanItem(1L, 12345L, 23456L, 34567L, "PN123", "Part Description", "", (short) 10, 100.0d, 90.0d, 5.0d, 1234.22d, 0.0d, createMockAccount(), null, false, null, InvoiceScanItemStatus.Scan)), vendorCreateMockVendor, invoiceScanStatus, (String) null, invoicePaymentType, (String) null, Double.valueOf(5.0d), strGenerateRandomInvoiceNumber, Double.valueOf(dGenerateRandomAmount), Double.valueOf(10.0d), Double.valueOf(15.0d), "Source1", user, user4, user2, user3, localDateTime, localDateTimeNow, (LocalDateTime) null, localDateTime2, localDateTime3, 134238336, (DefaultConstructorMarker) null), new WorkfileInvoiceDetail(98765L, 45678L, createMockVendor(), 5.0d, InvoiceStatus.Draft, InvoicePaymentType.OnAccount, "CHK123456", "INV123456", true, 200.0d, 10.0d, 15.0d, LocalDateTime.Companion.parse$default(LocalDateTime.INSTANCE, "2023-10-01T12:00:00", null, 2, null), LocalDateTime.Companion.parse$default(LocalDateTime.INSTANCE, "2023-10-01T12:00:00", null, 2, null), RepairPhaseKt.CompletedPhaseName, 54321L, CollectionsKt.listOf(new AttachmentHeader(false, "Phase1", "Label1", false, (AttachmentClassificationType) null, AttachmentHeaderTagType.IncludeWithWorkFile, "Code1", (Long) 11111L, "Metadata1", (Integer) null, (String) null, LocalDateTime.Companion.parse$default(LocalDateTime.INSTANCE, "2023-10-01T12:00:00", null, 2, null), "GUID1", (Boolean) true, (Long) 22222L, (String) null, (String) null, (List) null, false, true, false, (String) null, false, 6784520, (DefaultConstructorMarker) null)), CollectionsKt.listOf(new WorkfileInvoiceItem(1L, 98765L, 23456L, 34567L, 45678L, createMockAccount(), "PN123", "Part Description", 10, 100.0d, 90.0d, Double.valueOf(1000.0d), Double.valueOf(950.0d), "Repair Order Item Description", 5.0d, "GUID123", 1))));
    }

    private final String generateRandomInvoiceNumber() {
        IntRange intRange = new IntRange(1, 7);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange, 10));
        Iterator<Integer> it = intRange.iterator();
        while (it.hasNext()) {
            ((IntIterator) it).nextInt();
            arrayList.add(Integer.valueOf(Random.INSTANCE.nextInt(0, 10)));
        }
        return "INV " + CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, null, 62, null);
    }

    private final double generateRandomAmount() {
        return Math.rint(Random.INSTANCE.nextDouble(50.0d, 5000.0d) * 100.0d) / 100.0d;
    }

    private final long generateRandomRepairOrderId() {
        return Random.INSTANCE.nextLong(100L, 1000001L);
    }

    private final String generateRandomRepairOrderNumber() {
        IntRange intRange = new IntRange(1, 8);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange, 10));
        Iterator<Integer> it = intRange.iterator();
        while (it.hasNext()) {
            ((IntIterator) it).nextInt();
            arrayList.add(Integer.valueOf(Random.INSTANCE.nextInt(1, 10)));
        }
        return "RO " + CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, null, 62, null);
    }

    private final String generateRandomVendorName() {
        List listListOf = CollectionsKt.listOf((Object[]) new String[]{"Quick", "Bright", "Shiny", "Fast", "Reliable", "Trusty", "Prime", "Elite", "Top", "Super"});
        List listListOf2 = CollectionsKt.listOf((Object[]) new String[]{"Car Parts", "Auto Parts", "Vehicle Parts", "Motor Parts", "Engine Parts", "Spare Parts", "Replacement Parts", "Performance Parts", "OEM Parts", "Aftermarket Parts"});
        return CollectionsKt.random(listListOf, Random.INSTANCE) + ServerSentEventKt.SPACE + CollectionsKt.random(listListOf2, Random.INSTANCE);
    }
}
