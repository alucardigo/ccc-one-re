package com.cccis.cccone.views.vinScan.vinCapture;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.net.EstimatingApiProvider;
import com.cccis.cccone.p002domainobjects.VinDecodeRequest;
import com.cccis.cccone.p002domainobjects.VinDecodeResponse;
import com.cccis.cccone.p002domainobjects.VinDecodeVehicle;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.services.estimating.EstimatingSessionManager;
import com.cccis.cccone.services.vinDecode.VinDecodeRestApi;
import com.cccis.cccone.views.common.ViewScope;
import com.cccis.cccone.views.vinScan.common.BaseVinScanStepViewModel;
import com.cccis.cccone.views.workFile.areas.vehicleOption.viewModels.BuildSheetUtil;
import com.cccis.cccone.views.workFile.common.IWorkfileLockPromptProvider;
import com.cccis.framework.barcodeScanner.VinCaptureInfo;
import com.cccis.framework.barcodeScanner.errors.VinDecodeError;
import com.cccis.framework.barcodeScanner.errors.VinScanValidationError;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.exceptions.CCCException;
import com.cccis.framework.core.common.objectmodel.ApiResult;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: VinScannerViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@ViewScope
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J \u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0096@¢\u0006\u0002\u0010$J&\u0010%\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010&\u001a\u00020'2\u0006\u0010\"\u001a\u00020#H\u0086@¢\u0006\u0002\u0010(J&\u0010)\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010&\u001a\u00020'2\u0006\u0010\"\u001a\u00020#H\u0082@¢\u0006\u0002\u0010(J\u0006\u0010*\u001a\u00020+R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006,"}, d2 = {"Lcom/cccis/cccone/views/vinScan/vinCapture/VinScannerViewModel;", "Lcom/cccis/cccone/views/vinScan/common/BaseVinScanStepViewModel;", "vinDecodeRestApi", "Lcom/cccis/cccone/services/vinDecode/VinDecodeRestApi;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "estimatingApiProvider", "Lcom/cccis/cccone/app/net/EstimatingApiProvider;", "estimatingSessionManager", "Lcom/cccis/cccone/services/estimating/EstimatingSessionManager;", "workfileLockPromptProvider", "Lcom/cccis/cccone/views/workFile/common/IWorkfileLockPromptProvider;", "buildSheetUtil", "Lcom/cccis/cccone/views/workFile/areas/vehicleOption/viewModels/BuildSheetUtil;", "<init>", "(Lcom/cccis/cccone/services/vinDecode/VinDecodeRestApi;Lcom/cccis/cccone/app/AppViewModel;Lcom/cccis/framework/core/common/analytics/IAnalyticsService;Lcom/cccis/cccone/app/net/EstimatingApiProvider;Lcom/cccis/cccone/services/estimating/EstimatingSessionManager;Lcom/cccis/cccone/views/workFile/common/IWorkfileLockPromptProvider;Lcom/cccis/cccone/views/workFile/areas/vehicleOption/viewModels/BuildSheetUtil;)V", "lastVINValidationError", "Lcom/cccis/framework/barcodeScanner/errors/VinScanValidationError;", "getLastVINValidationError", "()Lcom/cccis/framework/barcodeScanner/errors/VinScanValidationError;", "setLastVINValidationError", "(Lcom/cccis/framework/barcodeScanner/errors/VinScanValidationError;)V", "lastVINDecodeServerError", "", "getLastVINDecodeServerError", "()Ljava/lang/Throwable;", "setLastVINDecodeServerError", "(Ljava/lang/Throwable;)V", "decodeVinAsync", "Lcom/cccis/cccone/views/vinScan/vinCapture/VinDecodeResult;", "vin", "", "vinCaptureInfo", "Lcom/cccis/framework/barcodeScanner/VinCaptureInfo;", "(Ljava/lang/String;Lcom/cccis/framework/barcodeScanner/VinCaptureInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "decode18CharacterVinAsync", "repairFacilityId", "", "(Ljava/lang/String;JLcom/cccis/framework/barcodeScanner/VinCaptureInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "decodeAsync", "resetVinValidationError", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class VinScannerViewModel extends BaseVinScanStepViewModel {
    public static final int $stable = 8;
    private final AppViewModel appViewModel;
    private Throwable lastVINDecodeServerError;
    private VinScanValidationError lastVINValidationError;
    private final VinDecodeRestApi vinDecodeRestApi;

    /* JADX INFO: renamed from: com.cccis.cccone.views.vinScan.vinCapture.VinScannerViewModel$decodeAsync$1, reason: invalid class name */
    /* JADX INFO: compiled from: VinScannerViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.vinScan.vinCapture.VinScannerViewModel", f = "VinScannerViewModel.kt", i = {0, 0, 0, 0}, l = {73}, m = "decodeAsync", n = {"vin", "vinCaptureInfo", "request", "repairFacilityId"}, nl = {75}, s = {"L$0", "L$1", "L$2", "J$0"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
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
            return VinScannerViewModel.this.decodeAsync(null, 0L, null, this);
        }
    }

    public Object decodeVinAsync(String str, VinCaptureInfo vinCaptureInfo, Continuation<? super VinDecodeResult> continuation) {
        return decodeVinAsync$suspendImpl(this, str, vinCaptureInfo, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VinScannerViewModel(VinDecodeRestApi vinDecodeRestApi, AppViewModel appViewModel, IAnalyticsService analyticsService, EstimatingApiProvider estimatingApiProvider, EstimatingSessionManager estimatingSessionManager, IWorkfileLockPromptProvider workfileLockPromptProvider, BuildSheetUtil buildSheetUtil) {
        super(analyticsService, appViewModel, estimatingApiProvider, estimatingSessionManager, workfileLockPromptProvider, buildSheetUtil);
        Intrinsics.checkNotNullParameter(vinDecodeRestApi, "vinDecodeRestApi");
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(estimatingApiProvider, "estimatingApiProvider");
        Intrinsics.checkNotNullParameter(estimatingSessionManager, "estimatingSessionManager");
        Intrinsics.checkNotNullParameter(workfileLockPromptProvider, "workfileLockPromptProvider");
        Intrinsics.checkNotNullParameter(buildSheetUtil, "buildSheetUtil");
        this.vinDecodeRestApi = vinDecodeRestApi;
        this.appViewModel = appViewModel;
    }

    public final VinScanValidationError getLastVINValidationError() {
        return this.lastVINValidationError;
    }

    public final void setLastVINValidationError(VinScanValidationError vinScanValidationError) {
        this.lastVINValidationError = vinScanValidationError;
    }

    public final Throwable getLastVINDecodeServerError() {
        return this.lastVINDecodeServerError;
    }

    public final void setLastVINDecodeServerError(Throwable th) {
        this.lastVINDecodeServerError = th;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.vinScan.vinCapture.VinScannerViewModel$decodeVinAsync$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VinScannerViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/views/vinScan/vinCapture/VinDecodeResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.vinScan.vinCapture.VinScannerViewModel$decodeVinAsync$2", f = "VinScannerViewModel.kt", i = {0, 0, 1, 1}, l = {48, 50}, m = "invokeSuspend", n = {"repairFacility", "repairFacilityId", "repairFacility", "repairFacilityId"}, nl = {50, 51}, s = {"L$0", "J$0", "L$0", "J$0"}, v = 2)
    static final class C11372 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super VinDecodeResult>, Object> {
        final /* synthetic */ String $vin;
        final /* synthetic */ VinCaptureInfo $vinCaptureInfo;
        long J$0;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11372(String str, VinCaptureInfo vinCaptureInfo, Continuation<? super C11372> continuation) {
            super(2, continuation);
            this.$vin = str;
            this.$vinCaptureInfo = vinCaptureInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VinScannerViewModel.this.new C11372(this.$vin, this.$vinCaptureInfo, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super VinDecodeResult> continuation) {
            return ((C11372) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0059, code lost:
        
            if (r11 == r0) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0074, code lost:
        
            if (r11 == r0) goto L21;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) throws com.cccis.framework.barcodeScanner.errors.VinDecodeError {
            /*
                r10 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r10.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L26
                if (r1 == r3) goto L1e
                if (r1 != r2) goto L16
                java.lang.Object r10 = r10.L$0
                com.cccis.cccone.domainobjects.RepairFacility r10 = (com.cccis.cccone.p002domainobjects.RepairFacility) r10
                kotlin.ResultKt.throwOnFailure(r11)
                goto L77
            L16:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L1e:
                java.lang.Object r10 = r10.L$0
                com.cccis.cccone.domainobjects.RepairFacility r10 = (com.cccis.cccone.p002domainobjects.RepairFacility) r10
                kotlin.ResultKt.throwOnFailure(r11)
                goto L5c
            L26:
                kotlin.ResultKt.throwOnFailure(r11)
                com.cccis.cccone.views.vinScan.vinCapture.VinScannerViewModel r11 = com.cccis.cccone.views.vinScan.vinCapture.VinScannerViewModel.this
                com.cccis.cccone.app.AppViewModel r11 = com.cccis.cccone.views.vinScan.vinCapture.VinScannerViewModel.access$getAppViewModel$p(r11)
                com.cccis.cccone.domainobjects.RepairFacility r11 = r11.getSelectedRepairFacility()
                if (r11 == 0) goto L7a
                int r1 = r11.id
                long r6 = (long) r1
                java.lang.String r1 = r10.$vin
                int r1 = r1.length()
                com.cccis.cccone.views.vinScan.vinCapture.VinScannerViewModel r4 = com.cccis.cccone.views.vinScan.vinCapture.VinScannerViewModel.this
                r5 = 17
                if (r1 <= r5) goto L5f
                java.lang.String r5 = r10.$vin
                com.cccis.framework.barcodeScanner.VinCaptureInfo r8 = r10.$vinCaptureInfo
                r9 = r10
                kotlin.coroutines.Continuation r9 = (kotlin.coroutines.Continuation) r9
                java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
                r10.L$0 = r11
                r10.J$0 = r6
                r10.label = r3
                java.lang.Object r11 = r4.decode18CharacterVinAsync(r5, r6, r8, r9)
                if (r11 != r0) goto L5c
                goto L76
            L5c:
                com.cccis.cccone.views.vinScan.vinCapture.VinDecodeResult r11 = (com.cccis.cccone.views.vinScan.vinCapture.VinDecodeResult) r11
                return r11
            L5f:
                java.lang.String r5 = r10.$vin
                com.cccis.framework.barcodeScanner.VinCaptureInfo r8 = r10.$vinCaptureInfo
                r9 = r10
                kotlin.coroutines.Continuation r9 = (kotlin.coroutines.Continuation) r9
                java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
                r10.L$0 = r11
                r10.J$0 = r6
                r10.label = r2
                java.lang.Object r11 = com.cccis.cccone.views.vinScan.vinCapture.VinScannerViewModel.access$decodeAsync(r4, r5, r6, r8, r9)
                if (r11 != r0) goto L77
            L76:
                return r0
            L77:
                com.cccis.cccone.views.vinScan.vinCapture.VinDecodeResult r11 = (com.cccis.cccone.views.vinScan.vinCapture.VinDecodeResult) r11
                return r11
            L7a:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "Required value was null."
                java.lang.String r11 = r11.toString()
                r10.<init>(r11)
                throw r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.vinScan.vinCapture.VinScannerViewModel.C11372.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    static /* synthetic */ Object decodeVinAsync$suspendImpl(VinScannerViewModel vinScannerViewModel, String str, VinCaptureInfo vinCaptureInfo, Continuation<? super VinDecodeResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getDefault(), vinScannerViewModel.new C11372(str, vinCaptureInfo, null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.vinScan.vinCapture.VinScannerViewModel$decode18CharacterVinAsync$2, reason: invalid class name */
    /* JADX INFO: compiled from: VinScannerViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/views/vinScan/vinCapture/VinDecodeResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.vinScan.vinCapture.VinScannerViewModel$decode18CharacterVinAsync$2", f = "VinScannerViewModel.kt", i = {0, 1, 2, 2, 2}, l = {58, 61, 64}, m = "invokeSuspend", n = {"cleanVin", "cleanVin", "cleanVin", "ex", "tempVin"}, nl = {60, 62, 57}, s = {"L$0", "L$0", "L$0", "L$1", "L$2"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super VinDecodeResult>, Object> {
        final /* synthetic */ long $repairFacilityId;
        final /* synthetic */ String $vin;
        final /* synthetic */ VinCaptureInfo $vinCaptureInfo;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ VinScannerViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, VinScannerViewModel vinScannerViewModel, long j, VinCaptureInfo vinCaptureInfo, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$vin = str;
            this.this$0 = vinScannerViewModel;
            this.$repairFacilityId = j;
            this.$vinCaptureInfo = vinCaptureInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$vin, this.this$0, this.$repairFacilityId, this.$vinCaptureInfo, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super VinDecodeResult> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x007f, code lost:
        
            if (r0 == r2) goto L36;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x00d6, code lost:
        
            if (r0 == r2) goto L36;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r20) throws com.cccis.framework.barcodeScanner.errors.VinDecodeError {
            /*
                Method dump skipped, instruction units count: 220
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.vinScan.vinCapture.VinScannerViewModel.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final Object decode18CharacterVinAsync(String str, long j, VinCaptureInfo vinCaptureInfo, Continuation<? super VinDecodeResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getDefault(), new AnonymousClass2(str, this, j, vinCaptureInfo, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object decodeAsync(String str, long j, VinCaptureInfo vinCaptureInfo, Continuation<? super VinDecodeResult> continuation) throws VinDecodeError {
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
        Object objDecodeVinAsync = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objDecodeVinAsync);
                VinDecodeRequest vinDecodeRequest = new VinDecodeRequest(str, j);
                VinDecodeRestApi vinDecodeRestApi = this.vinDecodeRestApi;
                anonymousClass1.L$0 = str;
                anonymousClass1.L$1 = vinCaptureInfo;
                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(vinDecodeRequest);
                anonymousClass1.J$0 = j;
                anonymousClass1.label = 1;
                objDecodeVinAsync = vinDecodeRestApi.decodeVinAsync(vinDecodeRequest, anonymousClass1);
                if (objDecodeVinAsync == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                long j2 = anonymousClass1.J$0;
                vinCaptureInfo = (VinCaptureInfo) anonymousClass1.L$1;
                str = (String) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objDecodeVinAsync);
            }
            VinDecodeResponse vinDecodeResponse = (VinDecodeResponse) ((ApiResult) objDecodeVinAsync).response;
            if (vinDecodeResponse == null) {
                throw new CCCException("decodeVin returned null response", null, 2, null);
            }
            Tracer.traceDebug("error-code=" + vinDecodeResponse.errorCode + " vehicles=" + vinDecodeResponse.vehicles + " workfiles=" + vinDecodeResponse.workFiles + " vin=" + vinDecodeResponse.vinDecodeResult, new Object[0]);
            vinCaptureInfo.setVin(str);
            List<WorkFile> list = vinDecodeResponse.workFiles;
            List<VinDecodeVehicle> listEmptyList = vinDecodeResponse.vehicles;
            List<WorkFile> list2 = list;
            if (list2 != null && !list2.isEmpty()) {
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                return new VinDecodeResult.ExistingWorkfiles(list, listEmptyList);
            }
            List<VinDecodeVehicle> list3 = listEmptyList;
            if (list3 != null && !list3.isEmpty()) {
                if (listEmptyList.size() > 1) {
                    return new VinDecodeResult.MultipleVehicles(listEmptyList);
                }
                VinDecodeVehicle vinDecodeVehicle = listEmptyList.get(0);
                Intrinsics.checkNotNullExpressionValue(vinDecodeVehicle, "get(...)");
                return new VinDecodeResult.SingleVehicle(vinDecodeVehicle);
            }
            return VinDecodeResult.EmptyResult.INSTANCE;
        } catch (Exception e) {
            throw new VinDecodeError(e.getMessage(), str, vinCaptureInfo.getBarcodeData(), e);
        }
    }

    public final void resetVinValidationError() {
        this.lastVINValidationError = null;
    }
}
