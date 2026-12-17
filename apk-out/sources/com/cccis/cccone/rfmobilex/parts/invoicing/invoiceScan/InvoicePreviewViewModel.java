package com.cccis.cccone.rfmobilex.parts.invoicing.invoiceScan;

import com.cccis.cccone.rfmobilex.parts.analytics.InvoiceAnalyticsEvents;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceScanUploadRecord;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceUploadAsyncResponse;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceUploadRequest;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceUploadRequestVO;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoiceUploadedEvent;
import com.cccis.cccone.rfmobilex.parts.invoicing.service.IPartsService;
import com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase;
import com.cccis.cccone.xrfmobile.core.date.DateTime_ExtKt;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.ktor.http.ContentType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.time.Clock;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.datetime.LocalDateTime;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.mp.KoinPlatformTools;

/* JADX INFO: compiled from: InvoicePreviewViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020&2\u0006\u0010,\u001a\u00020\u0004J\u0006\u0010-\u001a\u00020*J\u0006\u0010.\u001a\u00020*J\u0006\u0010/\u001a\u00020*J\u0006\u00100\u001a\u00020*J\u0006\u00101\u001a\u00020*J\u000e\u00102\u001a\u00020*2\u0006\u0010+\u001a\u00020&J\u0016\u00103\u001a\u00020*2\u0006\u00104\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\u0004J\u000e\u00105\u001a\u00020*2\u0006\u0010+\u001a\u00020&J\u0006\u00106\u001a\u00020*J\u0010\u00107\u001a\u00020\u001b2\u0006\u00104\u001a\u00020\u0006H\u0002J\u001c\u00108\u001a\u0002092\f\u0010:\u001a\b\u0012\u0004\u0012\u00020;0\u0003H\u0086@¢\u0006\u0002\u0010<J\b\u0010=\u001a\u00020*H\u0002J\u0010\u0010>\u001a\u00020*2\u0006\u0010?\u001a\u000209H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\nX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\nX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0014\u0010\u000f\u001a\u00020\nX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0014\u0010\u0011\u001a\u00020\nX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\fR\u0014\u0010\u0013\u001a\u00020\nX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\fR\u0014\u0010\u0015\u001a\u00020\nX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\fR\u0014\u0010\u0017\u001a\u00020\nX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\fR\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001d¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001eR\u001b\u0010\u001f\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b!\u0010\"R\u001a\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0\u00030\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0\u00030\u001d¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001e¨\u0006@"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceScan/InvoicePreviewViewModel;", "Lcom/cccis/cccone/xrfmobile/common/CCCSharedViewModelBase;", "capturedImages", "", "", "maxPageCount", "", "<init>", "(Ljava/util/List;I)V", "navigationTitle", "", "getNavigationTitle", "()Ljava/lang/String;", "nextInvoiceButtonText", "getNextInvoiceButtonText", "instructionsText", "getInstructionsText", "uploadInvoiceScanTitle", "getUploadInvoiceScanTitle", "uploadInvoiceScanMessage", "getUploadInvoiceScanMessage", "confirmExitPromptTitle", "getConfirmExitPromptTitle", "confirmExitPromptMessage", "getConfirmExitPromptMessage", "_isUploadDisabled", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "isUploadDisabled", "Lkotlinx/coroutines/flow/StateFlow;", "()Lkotlinx/coroutines/flow/StateFlow;", "partsService", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/service/IPartsService;", "getPartsService", "()Lcom/cccis/cccone/rfmobilex/parts/invoicing/service/IPartsService;", "partsService$delegate", "Lkotlin/Lazy;", "_pages", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceScan/InvoicePageViewModel;", "pages", "getPages", "updatePage", "", "page", ContentType.Image.TYPE, "onDonePressed", "onNextInvoicePressed", "onInvoicePhotoCaptured", "onRetakeImagePressed", "onAddPagePressed", "onRemovePagePressed", "addPage", FirebaseAnalytics.Param.INDEX, "removePage", "clearPages", "isMaxPageCount", "uploadInvoice", "", "invoiceImages", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateUploadButtonState", "logInvoiceUploaded", "invoiceExtractId", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InvoicePreviewViewModel extends CCCSharedViewModelBase {
    private final MutableStateFlow<Boolean> _isUploadDisabled;
    private final MutableStateFlow<List<InvoicePageViewModel>> _pages;
    private final String confirmExitPromptMessage;
    private final String confirmExitPromptTitle;
    private final String instructionsText;
    private final StateFlow<Boolean> isUploadDisabled;
    private final int maxPageCount;
    private final String navigationTitle;
    private final String nextInvoiceButtonText;
    private final StateFlow<List<InvoicePageViewModel>> pages;

    /* JADX INFO: renamed from: partsService$delegate, reason: from kotlin metadata */
    private final Lazy partsService;
    private final String uploadInvoiceScanMessage;
    private final String uploadInvoiceScanTitle;

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceScan.InvoicePreviewViewModel$uploadInvoice$1, reason: invalid class name */
    /* JADX INFO: compiled from: InvoicePreviewViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.parts.invoicing.invoiceScan.InvoicePreviewViewModel", f = "InvoicePreviewViewModel.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {138, 147}, m = "uploadInvoice", n = {"invoiceImages", "requestVO", "request", "invoiceImages", "requestVO", "request", "response"}, nl = {140, 154}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InvoicePreviewViewModel.this.uploadInvoice(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public InvoicePreviewViewModel(List<? extends Object> capturedImages, int i) {
        Intrinsics.checkNotNullParameter(capturedImages, "capturedImages");
        this.maxPageCount = i;
        this.navigationTitle = "Scan Preview";
        this.nextInvoiceButtonText = "NEXT INVOICE";
        this.instructionsText = "Please review scanned pages. Delete, retake, or add pages as needed.";
        this.uploadInvoiceScanTitle = "Uploading invoice…";
        this.uploadInvoiceScanMessage = "You’ll be notified when invoice processing is complete. Please continue working.";
        this.confirmExitPromptTitle = "Upload invoice?";
        this.confirmExitPromptMessage = "Scanned invoice has not been uploaded yet.  Upload invoice before exiting the scanner?";
        MutableStateFlow<Boolean> MutableStateFlow = StateFlowKt.MutableStateFlow(true);
        this._isUploadDisabled = MutableStateFlow;
        this.isUploadDisabled = FlowKt.asStateFlow(MutableStateFlow);
        final InvoicePreviewViewModel invoicePreviewViewModel = this;
        LazyThreadSafetyMode lazyThreadSafetyModeDefaultLazyMode = KoinPlatformTools.INSTANCE.defaultLazyMode();
        final Qualifier qualifier = null;
        final Object[] objArr = null == true ? 1 : 0;
        this.partsService = LazyKt.lazy(lazyThreadSafetyModeDefaultLazyMode, (Function0) new Function0<IPartsService>() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceScan.InvoicePreviewViewModel$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r3v2, types: [com.cccis.cccone.rfmobilex.parts.invoicing.service.IPartsService, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final IPartsService invoke() {
                Scope rootScope;
                KoinComponent koinComponent = invoicePreviewViewModel;
                Qualifier qualifier2 = qualifier;
                Function0<? extends ParametersHolder> function0 = objArr;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(IPartsService.class), qualifier2, function0);
            }
        });
        MutableStateFlow<List<InvoicePageViewModel>> MutableStateFlow2 = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this._pages = MutableStateFlow2;
        this.pages = FlowKt.asStateFlow(MutableStateFlow2);
        List<? extends Object> list = capturedImages;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList.add(new InvoicePageViewModel(i2, obj, false));
            i2 = i3;
        }
        MutableStateFlow2.setValue(arrayList);
        updateUploadButtonState();
    }

    public final String getNavigationTitle() {
        return this.navigationTitle;
    }

    public final String getNextInvoiceButtonText() {
        return this.nextInvoiceButtonText;
    }

    public final String getInstructionsText() {
        return this.instructionsText;
    }

    public final String getUploadInvoiceScanTitle() {
        return this.uploadInvoiceScanTitle;
    }

    public final String getUploadInvoiceScanMessage() {
        return this.uploadInvoiceScanMessage;
    }

    public final String getConfirmExitPromptTitle() {
        return this.confirmExitPromptTitle;
    }

    public final String getConfirmExitPromptMessage() {
        return this.confirmExitPromptMessage;
    }

    public final StateFlow<Boolean> isUploadDisabled() {
        return this.isUploadDisabled;
    }

    private final IPartsService getPartsService() {
        return (IPartsService) this.partsService.getValue();
    }

    public final StateFlow<List<InvoicePageViewModel>> getPages() {
        return this.pages;
    }

    public final void updatePage(InvoicePageViewModel page, Object image) {
        InvoicePageViewModel invoicePageViewModel;
        Object obj;
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(image, "image");
        MutableStateFlow<List<InvoicePageViewModel>> mutableStateFlow = this._pages;
        List<InvoicePageViewModel> value = mutableStateFlow.getValue();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(value, 10));
        for (InvoicePageViewModel invoicePageViewModelCopy$default : value) {
            if (invoicePageViewModelCopy$default.getIndex() == page.getIndex()) {
                invoicePageViewModel = page;
                obj = image;
                invoicePageViewModelCopy$default = InvoicePageViewModel.copy$default(invoicePageViewModel, 0, obj, isMaxPageCount(invoicePageViewModelCopy$default.getIndex()), 1, null);
            } else {
                invoicePageViewModel = page;
                obj = image;
            }
            arrayList.add(invoicePageViewModelCopy$default);
            page = invoicePageViewModel;
            image = obj;
        }
        mutableStateFlow.setValue(arrayList);
        updateUploadButtonState();
    }

    public final void onDonePressed() {
        getAnalyticsService().trackEvent(InvoiceAnalyticsEvents.INSTANCE.getPreviewDone());
    }

    public final void onNextInvoicePressed() {
        getAnalyticsService().trackEvent(InvoiceAnalyticsEvents.INSTANCE.getNextInvoice());
    }

    public final void onInvoicePhotoCaptured() {
        getAnalyticsService().trackEvent(InvoiceAnalyticsEvents.INSTANCE.getPageCaptured());
    }

    public final void onRetakeImagePressed() {
        getAnalyticsService().trackEvent(InvoiceAnalyticsEvents.INSTANCE.getRetakePage());
    }

    public final void onAddPagePressed() {
        getAnalyticsService().trackEvent(InvoiceAnalyticsEvents.INSTANCE.getAddPage());
    }

    public final void onRemovePagePressed(InvoicePageViewModel page) {
        Intrinsics.checkNotNullParameter(page, "page");
        removePage(page);
        getAnalyticsService().trackEvent(InvoiceAnalyticsEvents.INSTANCE.getDeletePage());
    }

    public final void addPage(int index, Object image) {
        Intrinsics.checkNotNullParameter(image, "image");
        MutableStateFlow<List<InvoicePageViewModel>> mutableStateFlow = this._pages;
        mutableStateFlow.setValue(CollectionsKt.plus((Collection<? extends InvoicePageViewModel>) mutableStateFlow.getValue(), new InvoicePageViewModel(index, image, isMaxPageCount(index))));
        MutableStateFlow<List<InvoicePageViewModel>> mutableStateFlow2 = this._pages;
        List<InvoicePageViewModel> value = mutableStateFlow2.getValue();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(value, 10));
        int i = 0;
        for (Object obj : value) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList.add(InvoicePageViewModel.copy$default((InvoicePageViewModel) obj, i, null, isMaxPageCount(i), 2, null));
            i = i2;
        }
        mutableStateFlow2.setValue(arrayList);
        updateUploadButtonState();
    }

    public final void removePage(InvoicePageViewModel page) {
        Intrinsics.checkNotNullParameter(page, "page");
        MutableStateFlow<List<InvoicePageViewModel>> mutableStateFlow = this._pages;
        mutableStateFlow.setValue(CollectionsKt.minus(mutableStateFlow.getValue(), page));
        MutableStateFlow<List<InvoicePageViewModel>> mutableStateFlow2 = this._pages;
        List<InvoicePageViewModel> value = mutableStateFlow2.getValue();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(value, 10));
        int i = 0;
        for (Object obj : value) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList.add(InvoicePageViewModel.copy$default((InvoicePageViewModel) obj, i, null, isMaxPageCount(i), 2, null));
            i = i2;
        }
        mutableStateFlow2.setValue(arrayList);
        updateUploadButtonState();
    }

    public final void clearPages() {
        this._pages.setValue(CollectionsKt.emptyList());
        updateUploadButtonState();
    }

    private final boolean isMaxPageCount(int index) {
        return index + 1 >= this.maxPageCount;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object uploadInvoice(List<byte[]> list, Continuation<? super Long> continuation) throws Exception {
        AnonymousClass1 anonymousClass1;
        InvoiceUploadRequestVO invoiceUploadRequestVO;
        InvoiceUploadRequest invoiceUploadRequest;
        List<byte[]> list2;
        Object objUploadInvoice;
        InvoiceUploadAsyncResponse invoiceUploadAsyncResponse;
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
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Integer selectedRepairFacilityId = getAppViewModel().getSelectedRepairFacilityId();
                Intrinsics.checkNotNull(selectedRepairFacilityId);
                invoiceUploadRequestVO = new InvoiceUploadRequestVO(selectedRepairFacilityId.intValue(), (Integer) null, (String) null, getAppViewModel().getUserName(), "RFMobile", false, 6, (DefaultConstructorMarker) null);
                list2 = list;
                invoiceUploadRequest = new InvoiceUploadRequest(invoiceUploadRequestVO, list2);
                IPartsService partsService = getPartsService();
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(list2);
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(invoiceUploadRequestVO);
                anonymousClass1.L$2 = invoiceUploadRequest;
                anonymousClass1.label = 1;
                objUploadInvoice = partsService.uploadInvoice(invoiceUploadRequest, anonymousClass1);
                if (objUploadInvoice != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                invoiceUploadRequest = (InvoiceUploadRequest) anonymousClass1.L$2;
                InvoiceUploadRequestVO invoiceUploadRequestVO2 = (InvoiceUploadRequestVO) anonymousClass1.L$1;
                List<byte[]> list3 = (List) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                invoiceUploadRequestVO = invoiceUploadRequestVO2;
                objUploadInvoice = obj;
                list2 = list3;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                invoiceUploadAsyncResponse = (InvoiceUploadAsyncResponse) anonymousClass1.L$3;
                ResultKt.throwOnFailure(obj);
            }
            return Boxing.boxLong(invoiceUploadAsyncResponse.getInvoiceExtractId());
            InvoiceUploadAsyncResponse invoiceUploadAsyncResponse2 = (InvoiceUploadAsyncResponse) objUploadInvoice;
            logInvoiceUploaded(invoiceUploadAsyncResponse2.getInvoiceExtractId());
            getEventBus().publish(new InvoiceUploadedEvent(invoiceUploadAsyncResponse2.getInvoiceExtractId()));
            IPartsService partsService2 = getPartsService();
            InvoiceScanUploadRecord invoiceScanUploadRecord = new InvoiceScanUploadRecord(invoiceUploadAsyncResponse2.getInvoiceExtractId(), DateTime_ExtKt.now(LocalDateTime.INSTANCE), invoiceUploadRequest.getDetails().getRepairFacilityId());
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(list2);
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(invoiceUploadRequestVO);
            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(invoiceUploadRequest);
            anonymousClass1.L$3 = invoiceUploadAsyncResponse2;
            anonymousClass1.label = 2;
            if (partsService2.recordInvoiceScan(invoiceScanUploadRecord, anonymousClass1) != coroutine_suspended) {
                invoiceUploadAsyncResponse = invoiceUploadAsyncResponse2;
                return Boxing.boxLong(invoiceUploadAsyncResponse.getInvoiceExtractId());
            }
            return coroutine_suspended;
        } catch (Exception e) {
            throw new InvoiceError.UploadInvoiceScanFailedError(null, e, 1, null);
        }
    }

    private final void updateUploadButtonState() {
        this._isUploadDisabled.setValue(Boolean.valueOf(this._pages.getValue().isEmpty()));
    }

    private final void logInvoiceUploaded(long invoiceExtractId) {
        getPendoService().track(InvoiceAnalyticsEvents.INSTANCE.getPreviewDone().getName(), MapsKt.mapOf(TuplesKt.to("timestamp", String.valueOf(Clock.System.INSTANCE.now().toEpochMilliseconds())), TuplesKt.to("invoice_extract_id", String.valueOf(invoiceExtractId))));
    }
}
