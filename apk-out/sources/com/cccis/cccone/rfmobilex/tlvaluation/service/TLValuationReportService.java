package com.cccis.cccone.rfmobilex.tlvaluation.service;

import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.ValuationOutputReport;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.ValuationReportType;
import com.cccis.cccone.rfmobilex.workfilecommon.events.WorkfileDismissedEvent;
import com.cccis.cccone.xrfmobile.core.encoding.Base64;
import com.cccis.cccone.xrfmobile.core.exceptions.CCCException;
import com.cccis.cccone.xrfmobile.core.io.ISecureFileSystemCache;
import com.cccis.cccone.xrfmobile.core.messaging.EventBus;
import com.cccis.cccone.xrfmobile.core.tracing.ITracer;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: ITLValuationReportService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u000e\u001a\u00020\u000fH\u0002J\u0018\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u001e\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010\u0017J \u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u0013H\u0096@¢\u0006\u0002\u0010\u001bJ\u0018\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u0013H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/service/TLValuationReportService;", "Lcom/cccis/cccone/rfmobilex/tlvaluation/service/ITLValuationReportService;", "fileSystemCache", "Lcom/cccis/cccone/xrfmobile/core/io/ISecureFileSystemCache;", "tlValuationService", "Lcom/cccis/cccone/rfmobilex/tlvaluation/service/ITLValuationService;", "eventBus", "Lcom/cccis/cccone/xrfmobile/core/messaging/EventBus;", "<init>", "(Lcom/cccis/cccone/xrfmobile/core/io/ISecureFileSystemCache;Lcom/cccis/cccone/rfmobilex/tlvaluation/service/ITLValuationService;Lcom/cccis/cccone/xrfmobile/core/messaging/EventBus;)V", "currentVRNumber", "", "isEventBusRegistered", "", "unregisterFromEventBus", "", "generateReportCacheKey", "vrNumber", "reportType", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/ValuationReportType;", "cacheReport", "report", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/ValuationOutputReport;", "(Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/ValuationOutputReport;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCachedReport", "", "type", "(Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/ValuationReportType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearCachedReport", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TLValuationReportService implements ITLValuationReportService {
    private String currentVRNumber;
    private final EventBus eventBus;
    private final ISecureFileSystemCache fileSystemCache;
    private boolean isEventBusRegistered;
    private final ITLValuationService tlValuationService;

    public TLValuationReportService(ISecureFileSystemCache fileSystemCache, ITLValuationService tlValuationService, EventBus eventBus) {
        Intrinsics.checkNotNullParameter(fileSystemCache, "fileSystemCache");
        Intrinsics.checkNotNullParameter(tlValuationService, "tlValuationService");
        Intrinsics.checkNotNullParameter(eventBus, "eventBus");
        this.fileSystemCache = fileSystemCache;
        this.tlValuationService = tlValuationService;
        this.eventBus = eventBus;
        eventBus.register(this);
        this.isEventBusRegistered = true;
        eventBus.subscribe(this, Reflection.getOrCreateKotlinClass(WorkfileDismissedEvent.class), new Function1() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.service.TLValuationReportService$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TLValuationReportService._init_$lambda$0(this.f$0, (WorkfileDismissedEvent) obj);
            }
        });
    }

    static final Unit _init_$lambda$0(TLValuationReportService tLValuationReportService, WorkfileDismissedEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String str = tLValuationReportService.currentVRNumber;
        if (str != null) {
            tLValuationReportService.clearCachedReport(str, ValuationReportType.MarketValuationReport);
            tLValuationReportService.clearCachedReport(str, ValuationReportType.MarketValuationSummary);
        }
        tLValuationReportService.unregisterFromEventBus();
        return Unit.INSTANCE;
    }

    private final void unregisterFromEventBus() {
        if (this.isEventBusRegistered) {
            this.eventBus.unregister(this);
            this.isEventBusRegistered = false;
        }
    }

    @Override // com.cccis.cccone.rfmobilex.tlvaluation.service.ITLValuationReportService
    public String generateReportCacheKey(String vrNumber, ValuationReportType reportType) {
        Intrinsics.checkNotNullParameter(vrNumber, "vrNumber");
        Intrinsics.checkNotNullParameter(reportType, "reportType");
        return vrNumber + "_" + reportType.getType();
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.tlvaluation.service.TLValuationReportService$cacheReport$2, reason: invalid class name */
    /* JADX INFO: compiled from: ITLValuationReportService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.tlvaluation.service.TLValuationReportService$cacheReport$2", f = "ITLValuationReportService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ValuationOutputReport $report;
        final /* synthetic */ String $vrNumber;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, ValuationOutputReport valuationOutputReport, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$vrNumber = str;
            this.$report = valuationOutputReport;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TLValuationReportService.this.new AnonymousClass2(this.$vrNumber, this.$report, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws CCCException {
            byte[] bArrDecodeFromBase64;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                TLValuationReportService.this.currentVRNumber = this.$vrNumber;
                ValuationReportType valuationReportTypeFromType = ValuationReportType.INSTANCE.fromType(this.$report.getReportType());
                if (valuationReportTypeFromType == null) {
                    throw new CCCException("Valuation report type cannot be null when caching report.", null, 2, null);
                }
                String reportData = this.$report.getReportData();
                if (reportData != null && (bArrDecodeFromBase64 = Base64.INSTANCE.decodeFromBase64(reportData)) != null) {
                    TLValuationReportService.this.fileSystemCache.setBytes(TLValuationReportService.this.generateReportCacheKey(this.$vrNumber, valuationReportTypeFromType), bArrDecodeFromBase64);
                    ITracer.traceDebug$default(TracerKt.getTracerX(), valuationReportTypeFromType.getDisplayName() + " report for vrNumber: " + this.$vrNumber + " has been cached successfully.", null, 2, null);
                    return Unit.INSTANCE;
                }
                throw new CCCException("Valuation report data cannot be null when caching report.", null, 2, null);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.cccis.cccone.rfmobilex.tlvaluation.service.ITLValuationReportService
    public Object cacheReport(ValuationOutputReport valuationOutputReport, String str, Continuation<? super Unit> continuation) throws Exception {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(str, valuationOutputReport, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.tlvaluation.service.TLValuationReportService$getCachedReport$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ITLValuationReportService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0012\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.tlvaluation.service.TLValuationReportService$getCachedReport$2", f = "ITLValuationReportService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C09272 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super byte[]>, Object> {
        final /* synthetic */ ValuationReportType $type;
        final /* synthetic */ String $vrNumber;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09272(String str, ValuationReportType valuationReportType, Continuation<? super C09272> continuation) {
            super(2, continuation);
            this.$vrNumber = str;
            this.$type = valuationReportType;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TLValuationReportService.this.new C09272(this.$vrNumber, this.$type, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super byte[]> continuation) {
            return ((C09272) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return TLValuationReportService.this.fileSystemCache.getBytes(TLValuationReportService.this.generateReportCacheKey(this.$vrNumber, this.$type));
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.cccis.cccone.rfmobilex.tlvaluation.service.ITLValuationReportService
    public Object getCachedReport(String str, ValuationReportType valuationReportType, Continuation<? super byte[]> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C09272(str, valuationReportType, null), continuation);
    }

    @Override // com.cccis.cccone.rfmobilex.tlvaluation.service.ITLValuationReportService
    public boolean clearCachedReport(String vrNumber, ValuationReportType type) {
        Intrinsics.checkNotNullParameter(vrNumber, "vrNumber");
        Intrinsics.checkNotNullParameter(type, "type");
        return this.fileSystemCache.remove(generateReportCacheKey(vrNumber, type));
    }
}
