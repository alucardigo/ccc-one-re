package com.cccis.cccone.rfmobilex.parts.partScanner.viewModel;

import com.cccis.cccone.rfmobilex.parts.invoicing.service.IPartsService;
import com.cccis.cccone.rfmobilex.parts.invoicing.service.PartSearchError;
import com.cccis.cccone.rfmobilex.parts.partScanner.domainObjects.InvoicePartScanSearchResponse;
import com.cccis.cccone.rfmobilex.parts.partScanner.domainObjects.InvoicePartScanSearchResult;
import com.cccis.cccone.rfmobilex.parts.partScanner.model.PartScannerModel;
import com.cccis.cccone.rfmobilex.parts.partScanner.model.ScannedPartInfo;
import com.cccis.cccone.rfmobilex.parts.partScanner.model.ScannedPartModel;
import com.cccis.cccone.rfmobilex.parts.partScanner.searchResult.PartScanSearchResultListViewModel;
import com.cccis.cccone.rfmobilex.parts.partScanner.searchResult.PartScanSearchResultViewModel;
import com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase;
import com.cccis.cccone.xrfmobile.core.configuration.BuildConfigKt;
import com.cccis.cccone.xrfmobile.core.exceptions.CCCBusinessLogicException;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import io.ktor.http.ContentType;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.mp.KoinPlatformTools;

/* JADX INFO: compiled from: PartScannerViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u001e\u001a\u00020\u001fH\u0094@¢\u0006\u0002\u0010 J\b\u0010!\u001a\u00020\u001fH\u0014J\u0016\u0010\"\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&J\u0016\u0010'\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020$H\u0086@¢\u0006\u0002\u0010(J\b\u0010)\u001a\u00020\u001fH\u0002J\u0012\u0010*\u001a\u00020\u001f2\b\b\u0002\u0010+\u001a\u00020,H\u0002J\u000e\u0010-\u001a\u00020\u001f2\u0006\u0010.\u001a\u00020/J\u0006\u00100\u001a\u00020\u001fJ\u0006\u00101\u001a\u00020\u001fJ\u0006\u00102\u001a\u00020\u001fJ\u0006\u00103\u001a\u00020\u001fJ\u000e\u00104\u001a\u00020\u001fH\u0086@¢\u0006\u0002\u0010 R\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\bR\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\bR\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\bR\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u0018\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001a\u0010\u001b¨\u00065"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/partScanner/viewModel/PartScannerViewModel;", "Lcom/cccis/cccone/xrfmobile/common/CCCSharedViewModelBase;", "invoiceId", "", "invoiceExtractId", "repairOrderId", "<init>", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)V", "Ljava/lang/Long;", "_model", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/cccis/cccone/rfmobilex/parts/partScanner/model/PartScannerModel;", "model", "Lkotlinx/coroutines/flow/StateFlow;", "getModel", "()Lkotlinx/coroutines/flow/StateFlow;", "scannedPartsViewModel", "Lcom/cccis/cccone/rfmobilex/parts/partScanner/viewModel/ScannedPartsViewModel;", "getScannedPartsViewModel", "()Lcom/cccis/cccone/rfmobilex/parts/partScanner/viewModel/ScannedPartsViewModel;", "partScanSearchResultsViewModel", "Lcom/cccis/cccone/rfmobilex/parts/partScanner/searchResult/PartScanSearchResultListViewModel;", "getPartScanSearchResultsViewModel", "()Lcom/cccis/cccone/rfmobilex/parts/partScanner/searchResult/PartScanSearchResultListViewModel;", "partsService", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/service/IPartsService;", "getPartsService", "()Lcom/cccis/cccone/rfmobilex/parts/invoicing/service/IPartsService;", "partsService$delegate", "Lkotlin/Lazy;", "onActivated", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onDeactivated", "onPartInfoDetected", "scannedPartInfo", "Lcom/cccis/cccone/rfmobilex/parts/partScanner/model/ScannedPartInfo;", ContentType.Image.TYPE, "", "searchForInvoicePart", "(Lcom/cccis/cccone/rfmobilex/parts/partScanner/model/ScannedPartInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showRepairOrderPartPicker", "restartScanner", "isRightToolbarButtonEnabled", "", "addScannedPart", "item", "Lcom/cccis/cccone/rfmobilex/parts/partScanner/model/ScannedPartModel;", "onRescanPressed", "onNoPartsFoundErrorDismissed", "onScannedPartInfoViewDismissed", "onRepairOrderPickerDismissed", "onPartScannerFinished", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PartScannerViewModel extends CCCSharedViewModelBase {
    private final MutableStateFlow<PartScannerModel> _model;
    private final Long invoiceExtractId;
    private final Long invoiceId;
    private final StateFlow<PartScannerModel> model;
    private final PartScanSearchResultListViewModel partScanSearchResultsViewModel;

    /* JADX INFO: renamed from: partsService$delegate, reason: from kotlin metadata */
    private final Lazy partsService;
    private final Long repairOrderId;
    private final ScannedPartsViewModel scannedPartsViewModel;

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.parts.partScanner.viewModel.PartScannerViewModel$onActivated$1, reason: invalid class name */
    /* JADX INFO: compiled from: PartScannerViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.parts.partScanner.viewModel.PartScannerViewModel", f = "PartScannerViewModel.kt", i = {}, l = {35}, m = "onActivated", n = {}, nl = {37}, s = {}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PartScannerViewModel.this.onActivated(this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.parts.partScanner.viewModel.PartScannerViewModel$searchForInvoicePart$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PartScannerViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.parts.partScanner.viewModel.PartScannerViewModel", f = "PartScannerViewModel.kt", i = {0}, l = {69}, m = "searchForInvoicePart", n = {"scannedPartInfo"}, nl = {77}, s = {"L$0"}, v = 2)
    static final class C08971 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C08971(Continuation<? super C08971> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PartScannerViewModel.this.searchForInvoicePart(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PartScannerViewModel(Long l, Long l2, Long l3) {
        this.invoiceId = l;
        this.invoiceExtractId = l2;
        this.repairOrderId = l3;
        MutableStateFlow<PartScannerModel> MutableStateFlow = StateFlowKt.MutableStateFlow(new PartScannerModel(false, false, false, false, false, false, null, null, 255, null));
        this._model = MutableStateFlow;
        this.model = FlowKt.asStateFlow(MutableStateFlow);
        this.scannedPartsViewModel = new ScannedPartsViewModel();
        this.partScanSearchResultsViewModel = new PartScanSearchResultListViewModel(CollectionsKt.emptyList());
        final PartScannerViewModel partScannerViewModel = this;
        LazyThreadSafetyMode lazyThreadSafetyModeDefaultLazyMode = KoinPlatformTools.INSTANCE.defaultLazyMode();
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.partsService = LazyKt.lazy(lazyThreadSafetyModeDefaultLazyMode, (Function0) new Function0<IPartsService>() { // from class: com.cccis.cccone.rfmobilex.parts.partScanner.viewModel.PartScannerViewModel$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r3v2, types: [com.cccis.cccone.rfmobilex.parts.invoicing.service.IPartsService, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final IPartsService invoke() {
                Scope rootScope;
                KoinComponent koinComponent = partScannerViewModel;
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
    }

    public final StateFlow<PartScannerModel> getModel() {
        return this.model;
    }

    public final ScannedPartsViewModel getScannedPartsViewModel() {
        return this.scannedPartsViewModel;
    }

    public final PartScanSearchResultListViewModel getPartScanSearchResultsViewModel() {
        return this.partScanSearchResultsViewModel;
    }

    private final IPartsService getPartsService() {
        return (IPartsService) this.partsService.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase
    protected Object onActivated(Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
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
            anonymousClass1.label = 1;
            if (super.onActivated(anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (!this.model.getValue().getShowROPicker()) {
            this._model.setValue(PartScannerModel.copy$default(this.model.getValue(), false, true, false, false, false, false, null, null, 249, null));
        }
        return Unit.INSTANCE;
    }

    @Override // com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase
    protected void onDeactivated() {
        super.onDeactivated();
        this._model.setValue(PartScannerModel.copy$default(this.model.getValue(), false, false, false, false, false, false, null, null, 249, null));
    }

    public final void onPartInfoDetected(ScannedPartInfo scannedPartInfo, Object image) {
        Intrinsics.checkNotNullParameter(scannedPartInfo, "scannedPartInfo");
        Intrinsics.checkNotNullParameter(image, "image");
        TracerKt.getTracerX().traceDebug("onPartInfoDetected: " + scannedPartInfo, "PartScanner");
        this._model.setValue(PartScannerModel.copy$default(this.model.getValue(), false, false, false, false, false, false, null, image, 121, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object searchForInvoicePart(ScannedPartInfo scannedPartInfo, Continuation<? super Unit> continuation) throws Exception {
        C08971 c08971;
        if (continuation instanceof C08971) {
            c08971 = (C08971) continuation;
            if ((c08971.label & Integer.MIN_VALUE) != 0) {
                c08971.label -= Integer.MIN_VALUE;
            } else {
                c08971 = new C08971(continuation);
            }
        } else {
            c08971 = new C08971(continuation);
        }
        C08971 c08972 = c08971;
        Object objSearchPartInfo = c08972.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c08972.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objSearchPartInfo);
            TracerKt.getTracerX().traceDebug("Searching for invoice part using barcode = [" + scannedPartInfo + "]", "PartScanner");
            IPartsService partsService = getPartsService();
            List<String> barcodeData = scannedPartInfo.getBarcodeData();
            List<String> ocrData = scannedPartInfo.getOcrData();
            Long l = this.invoiceId;
            Long l2 = this.invoiceExtractId;
            Long l3 = this.repairOrderId;
            c08972.L$0 = scannedPartInfo;
            c08972.label = 1;
            objSearchPartInfo = partsService.searchPartInfo(l, l2, l3, ocrData, barcodeData, c08972);
            if (objSearchPartInfo == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            scannedPartInfo = (ScannedPartInfo) c08972.L$0;
            ResultKt.throwOnFailure(objSearchPartInfo);
        }
        InvoicePartScanSearchResponse invoicePartScanSearchResponse = (InvoicePartScanSearchResponse) objSearchPartInfo;
        int size = invoicePartScanSearchResponse.getSearchResults().size();
        if (size == 0) {
            PartSearchError.NoPartsMatchError noPartsMatchError = new PartSearchError.NoPartsMatchError("No parts matched", scannedPartInfo.toString());
            if (!BuildConfigKt.getBuildConfig().isProd()) {
                TracerKt.getTracerX().traceError("No parts matched", noPartsMatchError);
            }
            restartScanner$default(this, false, 1, null);
            throw noPartsMatchError;
        }
        if (size == 1) {
            this.scannedPartsViewModel.addScannedPart$parts(ScannedPartModel.INSTANCE.fromInvoicePartScanSearchResult(PartScanSearchResultViewModel.INSTANCE.fromModel((InvoicePartScanSearchResult) CollectionsKt.first((List) invoicePartScanSearchResponse.getSearchResults()))));
            restartScanner$default(this, false, 1, null);
        } else {
            this.partScanSearchResultsViewModel.setResults(invoicePartScanSearchResponse.getSearchResults());
            if (!invoicePartScanSearchResponse.getSearchResults().isEmpty()) {
                showRepairOrderPartPicker();
            }
        }
        return Unit.INSTANCE;
    }

    private final void showRepairOrderPartPicker() {
        this._model.setValue(PartScannerModel.copy$default(this.model.getValue(), false, false, false, true, false, true, null, null, 208, null));
    }

    static /* synthetic */ void restartScanner$default(PartScannerViewModel partScannerViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = partScannerViewModel.model.getValue().isRightToolbarButtonEnabled();
        }
        partScannerViewModel.restartScanner(z);
    }

    private final void restartScanner(boolean isRightToolbarButtonEnabled) {
        this._model.setValue(PartScannerModel.copy$default(this.model.getValue(), true, true, false, false, false, isRightToolbarButtonEnabled, this.scannedPartsViewModel.getTitle().getValue(), null, 16, null));
    }

    public final void addScannedPart(ScannedPartModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.scannedPartsViewModel.addScannedPart$parts(item);
        restartScanner(true);
    }

    public final void onRescanPressed() {
        restartScanner$default(this, false, 1, null);
    }

    public final void onNoPartsFoundErrorDismissed() {
        restartScanner$default(this, false, 1, null);
    }

    public final void onScannedPartInfoViewDismissed() {
        restartScanner$default(this, false, 1, null);
    }

    public final void onRepairOrderPickerDismissed() {
        restartScanner(!this.scannedPartsViewModel.getScannedParts().getValue().isEmpty());
    }

    public final Object onPartScannerFinished(Continuation<? super Unit> continuation) throws Exception {
        if (this.scannedPartsViewModel.getScannedParts().getValue().isEmpty()) {
            throw new CCCBusinessLogicException("No parts scanned", 0, null, 6, null);
        }
        TracerKt.getTracerX().traceDebug("Receiving Parts...", "PartScanner");
        return Unit.INSTANCE;
    }
}
