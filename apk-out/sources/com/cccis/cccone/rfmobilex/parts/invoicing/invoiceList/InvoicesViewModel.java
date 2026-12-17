package com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList;

import androidx.lifecycle.ViewModelKt;
import com.cccis.cccone.BuildConfig;
import com.cccis.cccone.rfmobilex.parts.analytics.InvoiceAnalyticsEvent;
import com.cccis.cccone.rfmobilex.parts.analytics.InvoiceAnalyticsEvents;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoice.GetInvoiceScanHeaderResponse;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoice.InvoiceScanHeader;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailModelFactory;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceScanDeletedEvent;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceScanFinalizedEvent;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceScanUpdatedEvent;
import com.cccis.cccone.rfmobilex.parts.invoicing.service.IPartsService;
import com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase;
import com.cccis.cccone.xrfmobile.common.notifications.LocationChangedEvent;
import com.cccis.cccone.xrfmobile.common.util.IPermissionsUtil;
import com.cccis.cccone.xrfmobile.core.analytics.IAnalyticsService;
import com.cccis.cccone.xrfmobile.core.analytics.SharedPerfTrace;
import com.cccis.cccone.xrfmobile.core.date.DateTime_ExtKt;
import com.cccis.cccone.xrfmobile.core.exceptions.ExceptionUtilKt;
import com.cccis.cccone.xrfmobile.core.tracing.ITracer;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import external.sdk.pendo.io.mozilla.javascript.Token;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.time.Clock;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlin.time.Instant;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.OverloadMarker;
import kotlinx.datetime.TimeZone;
import kotlinx.datetime.TimeZoneKt__TimeZoneJvmKt;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.mp.KoinPlatformTools;

/* JADX INFO: compiled from: InvoicesViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010!\u001a\u00020\"H\u0094@¢\u0006\u0002\u0010#J\b\u0010$\u001a\u00020\"H\u0002J2\u0010)\u001a\u00020\"2\u0006\u0010*\u001a\u00020+2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\"0-2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\"0-H\u0086@¢\u0006\u0002\u0010/J\u0006\u00100\u001a\u00020\"J\u0018\u00101\u001a\u00020\"2\b\b\u0002\u00102\u001a\u00020\u0014H\u0086@¢\u0006\u0002\u00103J\u0006\u00104\u001a\u00020\"J\u0010\u00105\u001a\u00020\"2\u0006\u00106\u001a\u00020'H\u0002J\u0010\u00107\u001a\u00020\"2\u0006\u00106\u001a\u00020'H\u0002J\u0010\u00108\u001a\u00020\"2\u0006\u00106\u001a\u00020'H\u0002J\u0010\u00109\u001a\u00020\"2\u0006\u00106\u001a\u00020'H\u0002J\u0010\u0010:\u001a\u00020\"2\u0006\u0010;\u001a\u00020<H\u0002J\u0012\u0010=\u001a\u00020\u00142\b\b\u0002\u0010>\u001a\u00020?H\u0002J\b\u0010@\u001a\u00020\"H\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0018\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010\u001b\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010%\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020(0&X\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010A\u001a\u0010\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020\"\u0018\u00010BX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010E\"\u0004\bF\u0010G¨\u0006H"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceList/InvoicesViewModel;", "Lcom/cccis/cccone/xrfmobile/common/CCCSharedViewModelBase;", "partsService", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/service/IPartsService;", "invoiceDetailModelFactory", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/InvoiceDetailModelFactory;", "<init>", "(Lcom/cccis/cccone/rfmobilex/parts/invoicing/service/IPartsService;Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/InvoiceDetailModelFactory;)V", "invoiceListViewModel", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceList/InvoiceListViewModel;", "getInvoiceListViewModel", "()Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceList/InvoiceListViewModel;", "_model", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceList/InvoicesModel;", "model", "Lkotlinx/coroutines/flow/StateFlow;", "getModel", "()Lkotlinx/coroutines/flow/StateFlow;", "_isRefreshing", "", "isRefreshing", "lastRefreshTimeStamp", "Lkotlinx/datetime/LocalDateTime;", "canRefresh", "getCanRefresh", "()Z", "permissionsUtil", "Lcom/cccis/cccone/xrfmobile/common/util/IPermissionsUtil;", "getPermissionsUtil", "()Lcom/cccis/cccone/xrfmobile/common/util/IPermissionsUtil;", "permissionsUtil$delegate", "Lkotlin/Lazy;", "onActivated", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "trackInitializeAnalytics", "invoiceProcessingTraces", "", "", "Lcom/cccis/cccone/xrfmobile/core/analytics/SharedPerfTrace;", "onInvoiceSelected", "item", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/viewModel/InvoiceSearchResultViewModel;", "onDownloadingInvoice", "Lkotlin/Function0;", "onLaunchInvoiceScan", "(Lcom/cccis/cccone/rfmobilex/parts/invoicing/viewModel/InvoiceSearchResultViewModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onInvoiceDetailClosed", "loadData", "isRefresh", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onScanInvoicePressed", "onInvoiceScanFinalized", "invoiceExtractId", "onInvoiceScanUpdated", "onInvoiceScanDeleted", "onInvoiceUploaded", "onInvoiceNotificationReceived", "event", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceList/InvoiceNotificationReceivedEvent;", "isInvoiceDataStale", "refreshThresholdSec", "", "onDeactivated", "locationChangedErrorHandler", "Lkotlin/Function1;", "", "getLocationChangedErrorHandler", "()Lkotlin/jvm/functions/Function1;", "setLocationChangedErrorHandler", "(Lkotlin/jvm/functions/Function1;)V", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InvoicesViewModel extends CCCSharedViewModelBase {
    private final MutableStateFlow<Boolean> _isRefreshing;
    private final MutableStateFlow<InvoicesModel> _model;
    private final InvoiceDetailModelFactory invoiceDetailModelFactory;
    private final InvoiceListViewModel invoiceListViewModel;
    private Map<Long, SharedPerfTrace> invoiceProcessingTraces;
    private final StateFlow<Boolean> isRefreshing;
    private LocalDateTime lastRefreshTimeStamp;
    private Function1<? super Throwable, Unit> locationChangedErrorHandler;
    private final StateFlow<InvoicesModel> model;
    private final IPartsService partsService;

    /* JADX INFO: renamed from: permissionsUtil$delegate, reason: from kotlin metadata */
    private final Lazy permissionsUtil;

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoicesViewModel$loadData$1, reason: invalid class name */
    /* JADX INFO: compiled from: InvoicesViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoicesViewModel", f = "InvoicesViewModel.kt", i = {0}, l = {184}, m = "loadData", n = {"isRefresh"}, nl = {186}, s = {"Z$0"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InvoicesViewModel.this.loadData(false, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoicesViewModel$onActivated$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: InvoicesViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoicesViewModel", f = "InvoicesViewModel.kt", i = {}, l = {67, 111}, m = "onActivated", n = {}, nl = {69, 112}, s = {}, v = 2)
    static final class C08811 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C08811(Continuation<? super C08811> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InvoicesViewModel.this.onActivated(this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoicesViewModel$onInvoiceSelected$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: InvoicesViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoicesViewModel", f = "InvoicesViewModel.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3}, l = {139, 152, 157, Token.LETEXPR}, m = "onInvoiceSelected", n = {"item", "onDownloadingInvoice", "onLaunchInvoiceScan", "item", "onDownloadingInvoice", "onLaunchInvoiceScan", "response", "item", "onDownloadingInvoice", "onLaunchInvoiceScan", "response", "item", "onDownloadingInvoice", "onLaunchInvoiceScan", "response"}, nl = {141, 153, 158, 161}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"}, v = 2)
    static final class C08851 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C08851(Continuation<? super C08851> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InvoicesViewModel.this.onInvoiceSelected(null, null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public InvoicesViewModel(IPartsService partsService, InvoiceDetailModelFactory invoiceDetailModelFactory) {
        Intrinsics.checkNotNullParameter(partsService, "partsService");
        Intrinsics.checkNotNullParameter(invoiceDetailModelFactory, "invoiceDetailModelFactory");
        this.partsService = partsService;
        this.invoiceDetailModelFactory = invoiceDetailModelFactory;
        this.invoiceListViewModel = new InvoiceListViewModel();
        final Qualifier qualifier = null;
        MutableStateFlow<InvoicesModel> MutableStateFlow = StateFlowKt.MutableStateFlow(new InvoicesModel(null, false, 0, 7, null));
        this._model = MutableStateFlow;
        this.model = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow<Boolean> MutableStateFlow2 = StateFlowKt.MutableStateFlow(false);
        this._isRefreshing = MutableStateFlow2;
        this.isRefreshing = FlowKt.asStateFlow(MutableStateFlow2);
        final InvoicesViewModel invoicesViewModel = this;
        LazyThreadSafetyMode lazyThreadSafetyModeDefaultLazyMode = KoinPlatformTools.INSTANCE.defaultLazyMode();
        final Object[] objArr = null == true ? 1 : 0;
        this.permissionsUtil = LazyKt.lazy(lazyThreadSafetyModeDefaultLazyMode, (Function0) new Function0<IPermissionsUtil>() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoicesViewModel$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r3v2, types: [com.cccis.cccone.xrfmobile.common.util.IPermissionsUtil, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final IPermissionsUtil invoke() {
                Scope rootScope;
                KoinComponent koinComponent = invoicesViewModel;
                Qualifier qualifier2 = qualifier;
                Function0<? extends ParametersHolder> function0 = objArr;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(IPermissionsUtil.class), qualifier2, function0);
            }
        });
        this.invoiceProcessingTraces = new LinkedHashMap();
    }

    public final InvoiceListViewModel getInvoiceListViewModel() {
        return this.invoiceListViewModel;
    }

    public final StateFlow<InvoicesModel> getModel() {
        return this.model;
    }

    public final StateFlow<Boolean> isRefreshing() {
        return this.isRefreshing;
    }

    public final boolean getCanRefresh() {
        return !this.isRefreshing.getValue().booleanValue() && isInvoiceDataStale$default(this, 0, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final IPermissionsUtil getPermissionsUtil() {
        return (IPermissionsUtil) this.permissionsUtil.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00ba, code lost:
    
        if (loadData$default(r6, false, r0, 1, null) == r1) goto L21;
     */
    @Override // com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected java.lang.Object onActivated(kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoicesViewModel.C08811
            if (r0 == 0) goto L14
            r0 = r7
            com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoicesViewModel$onActivated$1 r0 = (com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoicesViewModel.C08811) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoicesViewModel$onActivated$1 r0 = new com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoicesViewModel$onActivated$1
            r0.<init>(r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            kotlin.ResultKt.throwOnFailure(r7)
            goto Lbd
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L36:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L46
        L3a:
            kotlin.ResultKt.throwOnFailure(r7)
            r0.label = r4
            java.lang.Object r7 = super.onActivated(r0)
            if (r7 != r1) goto L46
            goto Lbc
        L46:
            com.cccis.cccone.xrfmobile.core.messaging.EventBus r7 = r6.getEventBus()
            java.lang.Class<com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoiceNotificationReceivedEvent> r2 = com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoiceNotificationReceivedEvent.class
            kotlin.reflect.KClass r2 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r2)
            com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoicesViewModel$$ExternalSyntheticLambda0 r5 = new com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoicesViewModel$$ExternalSyntheticLambda0
            r5.<init>()
            r7.subscribe(r6, r2, r5)
            com.cccis.cccone.xrfmobile.core.messaging.EventBus r7 = r6.getEventBus()
            java.lang.Class<com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoiceUploadedEvent> r2 = com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoiceUploadedEvent.class
            kotlin.reflect.KClass r2 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r2)
            com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoicesViewModel$$ExternalSyntheticLambda1 r5 = new com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoicesViewModel$$ExternalSyntheticLambda1
            r5.<init>()
            r7.subscribe(r6, r2, r5)
            com.cccis.cccone.xrfmobile.core.messaging.EventBus r7 = r6.getEventBus()
            java.lang.Class<com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceScanDeletedEvent> r2 = com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceScanDeletedEvent.class
            kotlin.reflect.KClass r2 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r2)
            com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoicesViewModel$$ExternalSyntheticLambda2 r5 = new com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoicesViewModel$$ExternalSyntheticLambda2
            r5.<init>()
            r7.subscribe(r6, r2, r5)
            com.cccis.cccone.xrfmobile.core.messaging.EventBus r7 = r6.getEventBus()
            java.lang.Class<com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceScanUpdatedEvent> r2 = com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceScanUpdatedEvent.class
            kotlin.reflect.KClass r2 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r2)
            com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoicesViewModel$$ExternalSyntheticLambda3 r5 = new com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoicesViewModel$$ExternalSyntheticLambda3
            r5.<init>()
            r7.subscribe(r6, r2, r5)
            com.cccis.cccone.xrfmobile.core.messaging.EventBus r7 = r6.getEventBus()
            java.lang.Class<com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceScanFinalizedEvent> r2 = com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceScanFinalizedEvent.class
            kotlin.reflect.KClass r2 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r2)
            com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoicesViewModel$$ExternalSyntheticLambda4 r5 = new com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoicesViewModel$$ExternalSyntheticLambda4
            r5.<init>()
            r7.subscribe(r6, r2, r5)
            com.cccis.cccone.xrfmobile.core.messaging.EventBus r7 = r6.getEventBus()
            java.lang.Class<com.cccis.cccone.xrfmobile.common.notifications.LocationChangedEvent> r2 = com.cccis.cccone.xrfmobile.common.notifications.LocationChangedEvent.class
            kotlin.reflect.KClass r2 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r2)
            com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoicesViewModel$$ExternalSyntheticLambda5 r5 = new com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoicesViewModel$$ExternalSyntheticLambda5
            r5.<init>()
            r7.subscribe(r6, r2, r5)
            r0.label = r3
            r7 = 0
            r2 = 0
            java.lang.Object r7 = loadData$default(r6, r7, r0, r4, r2)
            if (r7 != r1) goto Lbd
        Lbc:
            return r1
        Lbd:
            r6.trackInitializeAnalytics()
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoicesViewModel.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }

    static final Unit onActivated$lambda$0(InvoicesViewModel invoicesViewModel, InvoiceNotificationReceivedEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        invoicesViewModel.onInvoiceNotificationReceived(event);
        return Unit.INSTANCE;
    }

    static final Unit onActivated$lambda$1(InvoicesViewModel invoicesViewModel, InvoiceUploadedEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        invoicesViewModel.onInvoiceUploaded(event.getInvoiceExtractId());
        return Unit.INSTANCE;
    }

    static final Unit onActivated$lambda$2(InvoicesViewModel invoicesViewModel, InvoiceScanDeletedEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        invoicesViewModel.onInvoiceScanDeleted(event.getInvoiceExtractId());
        return Unit.INSTANCE;
    }

    static final Unit onActivated$lambda$3(InvoicesViewModel invoicesViewModel, InvoiceScanUpdatedEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        invoicesViewModel.onInvoiceScanUpdated(event.getInvoiceExtractId());
        return Unit.INSTANCE;
    }

    static final Unit onActivated$lambda$4(InvoicesViewModel invoicesViewModel, InvoiceScanFinalizedEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        invoicesViewModel.onInvoiceScanFinalized(event.getInvoiceExtractId());
        return Unit.INSTANCE;
    }

    static final Unit onActivated$lambda$5(InvoicesViewModel invoicesViewModel, LocationChangedEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(invoicesViewModel), null, null, new InvoicesViewModel$onActivated$7$1(invoicesViewModel, event, null), 3, null);
        return Unit.INSTANCE;
    }

    private final void trackInitializeAnalytics() {
        if (this.invoiceListViewModel.getInvoices().getValue().isEmpty()) {
            getAnalyticsService().trackEvent(InvoiceAnalyticsEvents.INSTANCE.getLaunchNoInvoices());
        } else {
            getAnalyticsService().trackEvent(InvoiceAnalyticsEvents.INSTANCE.getLaunch());
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x016e, code lost:
    
        if (loadData$default(r19, false, r2, 1, null) == r3) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x01a8, code lost:
    
        if (loadData$default(r19, false, r2, 1, null) == r3) goto L51;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object onInvoiceSelected(com.cccis.cccone.rfmobilex.parts.invoicing.viewModel.InvoiceSearchResultViewModel r20, kotlin.jvm.functions.Function0<kotlin.Unit> r21, kotlin.jvm.functions.Function0<kotlin.Unit> r22, kotlin.coroutines.Continuation<? super kotlin.Unit> r23) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 529
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoicesViewModel.onInvoiceSelected(com.cccis.cccone.rfmobilex.parts.invoicing.viewModel.InvoiceSearchResultViewModel, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void onInvoiceDetailClosed() {
        MutableStateFlow<InvoicesModel> mutableStateFlow = this._model;
        mutableStateFlow.setValue(InvoicesModel.copy$default(mutableStateFlow.getValue(), null, false, 0, 6, null));
    }

    public static /* synthetic */ Object loadData$default(InvoicesViewModel invoicesViewModel, boolean z, Continuation continuation, int i, Object obj) throws Exception {
        if ((i & 1) != 0) {
            z = false;
        }
        return invoicesViewModel.loadData(z, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object loadData(boolean z, Continuation<? super Unit> continuation) throws Exception {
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
        Object invoices = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(invoices);
                    this.invoiceListViewModel.setEmptyInvoicesViewModel(new EmptyInvoicesViewModel(null, null, 3, null));
                    this._isRefreshing.setValue(Boxing.boxBoolean(z));
                    IPartsService iPartsService = this.partsService;
                    Integer selectedRepairFacilityId = getAppViewModel().getSelectedRepairFacilityId();
                    Intrinsics.checkNotNull(selectedRepairFacilityId);
                    int iIntValue = selectedRepairFacilityId.intValue();
                    anonymousClass1.Z$0 = z;
                    anonymousClass1.label = 1;
                    invoices = iPartsService.getInvoices(iIntValue, anonymousClass1);
                    if (invoices == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z = anonymousClass1.Z$0;
                    ResultKt.throwOnFailure(invoices);
                }
                List<InvoiceScanHeader> invoiceScanHeaders = ((GetInvoiceScanHeaderResponse) invoices).getInvoiceScanHeaders();
                this.invoiceListViewModel.clear();
                this.invoiceListViewModel.setInvoiceHeaders$parts(invoiceScanHeaders);
                if (z) {
                    this.lastRefreshTimeStamp = DateTime_ExtKt.now(LocalDateTime.INSTANCE);
                }
            } catch (Exception e) {
                if (!ExceptionUtilKt.isCancellationError(e)) {
                    throw e;
                }
            }
            this._isRefreshing.setValue(Boxing.boxBoolean(false));
            return Unit.INSTANCE;
        } catch (Throwable th) {
            this._isRefreshing.setValue(Boxing.boxBoolean(false));
            throw th;
        }
    }

    public final void onScanInvoicePressed() {
        getAnalyticsService().trackEvent(InvoiceAnalyticsEvents.INSTANCE.getNewInvoiceScan());
    }

    private final void onInvoiceScanFinalized(long invoiceExtractId) {
        ITracer.traceDebug$default(TracerKt.getTracerX(), "Invoice scan finalized for invoiceExtractId: " + invoiceExtractId, null, 2, null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C08831(null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoicesViewModel$onInvoiceScanFinalized$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: InvoicesViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoicesViewModel$onInvoiceScanFinalized$1", f = "InvoicesViewModel.kt", i = {}, l = {212}, m = "invokeSuspend", n = {}, nl = {213}, s = {}, v = 2)
    static final class C08831 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C08831(Continuation<? super C08831> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return InvoicesViewModel.this.new C08831(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08831) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (InvoicesViewModel.this.loadData(false, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            } catch (Exception e) {
                TracerKt.getTracerX().traceError("Error re-loading invoice data", e);
            }
            return Unit.INSTANCE;
        }
    }

    private final void onInvoiceScanUpdated(long invoiceExtractId) {
        ITracer.traceDebug$default(TracerKt.getTracerX(), "Invoice scan updated for invoiceExtractId: " + invoiceExtractId, null, 2, null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C08841(null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoicesViewModel$onInvoiceScanUpdated$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: InvoicesViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoicesViewModel$onInvoiceScanUpdated$1", f = "InvoicesViewModel.kt", i = {}, l = {224}, m = "invokeSuspend", n = {}, nl = {BuildConfig.VERSION_CODE}, s = {}, v = 2)
    static final class C08841 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C08841(Continuation<? super C08841> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return InvoicesViewModel.this.new C08841(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08841) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (InvoicesViewModel.this.loadData(false, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            } catch (Exception e) {
                TracerKt.getTracerX().traceError("Error re-loading invoice data", e);
            }
            return Unit.INSTANCE;
        }
    }

    private final void onInvoiceScanDeleted(long invoiceExtractId) {
        ITracer.traceDebug$default(TracerKt.getTracerX(), "Invoice scan deleted for invoiceExtractId: " + invoiceExtractId, null, 2, null);
        this._model.setValue(InvoicesModel.copy$default(this.model.getValue(), null, false, 0, 6, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C08821(null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoicesViewModel$onInvoiceScanDeleted$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: InvoicesViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoicesViewModel$onInvoiceScanDeleted$1", f = "InvoicesViewModel.kt", i = {}, l = {239}, m = "invokeSuspend", n = {}, nl = {240}, s = {}, v = 2)
    static final class C08821 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C08821(Continuation<? super C08821> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return InvoicesViewModel.this.new C08821(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08821) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (InvoicesViewModel.this.loadData(false, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            } catch (Exception e) {
                TracerKt.getTracerX().traceError("Error re-loading invoice data", e);
            }
            return Unit.INSTANCE;
        }
    }

    private final void onInvoiceUploaded(long invoiceExtractId) {
        this.invoiceListViewModel.addProcessingInvoiceScan(invoiceExtractId, DateTime_ExtKt.now(LocalDateTime.INSTANCE));
        SharedPerfTrace sharedPerfTraceCreatePerfTrace$default = IAnalyticsService.createPerfTrace$default(getAnalyticsService(), "invoice_processing", "Invoice", null, 4, null);
        sharedPerfTraceCreatePerfTrace$default.start();
        this.invoiceProcessingTraces.put(Long.valueOf(invoiceExtractId), sharedPerfTraceCreatePerfTrace$default);
    }

    private final void onInvoiceNotificationReceived(InvoiceNotificationReceivedEvent event) {
        String strValueOf = String.valueOf(Clock.System.INSTANCE.now().toEpochMilliseconds());
        InvoiceAnalyticsEvent notificationReady = event.getIsSuccess() ? InvoiceAnalyticsEvents.INSTANCE.getNotificationReady() : InvoiceAnalyticsEvents.INSTANCE.getNotificationError();
        getAnalyticsService().trackEvent(notificationReady);
        getPendoService().track(notificationReady.getName(), MapsKt.mapOf(TuplesKt.to("timestamp", strValueOf), TuplesKt.to("invoice_extract_id", String.valueOf(event.getInvoiceExtractId()))));
        SharedPerfTrace sharedPerfTrace = this.invoiceProcessingTraces.get(Long.valueOf(event.getInvoiceExtractId()));
        if (sharedPerfTrace != null) {
            sharedPerfTrace.stop();
            this.invoiceProcessingTraces.remove(Long.valueOf(event.getInvoiceExtractId()));
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass2(event, this, null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoicesViewModel$onInvoiceNotificationReceived$2, reason: invalid class name */
    /* JADX INFO: compiled from: InvoicesViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoicesViewModel$onInvoiceNotificationReceived$2", f = "InvoicesViewModel.kt", i = {}, l = {280}, m = "invokeSuspend", n = {}, nl = {281}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ InvoiceNotificationReceivedEvent $event;
        int label;
        final /* synthetic */ InvoicesViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(InvoiceNotificationReceivedEvent invoiceNotificationReceivedEvent, InvoicesViewModel invoicesViewModel, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$event = invoiceNotificationReceivedEvent;
            this.this$0 = invoicesViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$event, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ITracer.traceDebug$default(TracerKt.getTracerX(), "Received invoice notification for invoiceExtractId: " + this.$event.getInvoiceExtractId(), null, 2, null);
                    this.label = 1;
                    if (this.this$0.loadData(false, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            } catch (Exception e) {
                TracerKt.getTracerX().traceError("Error re-loading invoice data", e);
            }
            return Unit.INSTANCE;
        }
    }

    static /* synthetic */ boolean isInvoiceDataStale$default(InvoicesViewModel invoicesViewModel, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 5;
        }
        return invoicesViewModel.isInvoiceDataStale(i);
    }

    private final boolean isInvoiceDataStale(int refreshThresholdSec) {
        if (this.lastRefreshTimeStamp == null) {
            return true;
        }
        Instant instant$default = TimeZoneKt__TimeZoneJvmKt.toInstant$default(DateTime_ExtKt.now(LocalDateTime.INSTANCE), TimeZone.INSTANCE.currentSystemDefault(), (OverloadMarker) null, 2, (Object) null);
        LocalDateTime localDateTime = this.lastRefreshTimeStamp;
        Intrinsics.checkNotNull(localDateTime);
        long jM13515minusUwyO8pc = instant$default.m13515minusUwyO8pc(TimeZoneKt__TimeZoneJvmKt.toInstant$default(localDateTime, TimeZone.INSTANCE.currentSystemDefault(), (OverloadMarker) null, 2, (Object) null));
        Duration.Companion companion = Duration.INSTANCE;
        return Duration.m13410compareToLRDsOJo(jM13515minusUwyO8pc, DurationKt.toDuration(refreshThresholdSec, DurationUnit.SECONDS)) > 0;
    }

    @Override // com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase
    protected void onDeactivated() {
        super.onDeactivated();
        this.locationChangedErrorHandler = null;
    }

    public final Function1<Throwable, Unit> getLocationChangedErrorHandler() {
        return this.locationChangedErrorHandler;
    }

    public final void setLocationChangedErrorHandler(Function1<? super Throwable, Unit> function1) {
        this.locationChangedErrorHandler = function1;
    }
}
