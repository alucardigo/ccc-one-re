package com.cccis.cccone.app.camera.fusionai.models;

import com.cccis.cccone.app.ml.ComputeUnit;
import com.cccis.cccone.rfmobilex.fusionai.analytics.FusionPhotoCaptureAnalytics;
import com.cccis.cccone.rfmobilex.fusionai.models.AutoLabelModel;
import com.cccis.cccone.xrfmobile.core.analytics.IAnalyticsService;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.cccis.framework.core.android.tools.DeviceUtil;
import java.io.IOException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_concurrentKt;
import kotlinx.coroutines.CoroutineScope;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.mp.KoinPlatformTools;
import org.tensorflow.lite.Interpreter;

/* JADX INFO: compiled from: AndroidAutoLabelAIModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010\u0011J\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013J\u0006\u0010\u0014\u001a\u00020\u000eR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/cccis/cccone/app/camera/fusionai/models/AndroidAutoLabelAIModel;", "Lcom/cccis/cccone/rfmobilex/fusionai/models/AutoLabelModel;", "Lorg/koin/core/component/KoinComponent;", "<init>", "()V", "holder", "Lcom/cccis/cccone/app/camera/fusionai/models/TFLiteModelHolder;", "analyticsService", "Lcom/cccis/cccone/xrfmobile/core/analytics/IAnalyticsService;", "getAnalyticsService", "()Lcom/cccis/cccone/xrfmobile/core/analytics/IAnalyticsService;", "analyticsService$delegate", "Lkotlin/Lazy;", "loadModel", "", "modelDirectoryPath", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getInterpreter", "Lorg/tensorflow/lite/Interpreter;", "unloadModel", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AndroidAutoLabelAIModel extends AutoLabelModel implements KoinComponent {
    public static final int $stable;
    public static final AndroidAutoLabelAIModel INSTANCE;

    /* JADX INFO: renamed from: analyticsService$delegate, reason: from kotlin metadata */
    private static final Lazy analyticsService;
    private static final TFLiteModelHolder holder;

    /* JADX INFO: renamed from: com.cccis.cccone.app.camera.fusionai.models.AndroidAutoLabelAIModel$loadModel$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidAutoLabelAIModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.camera.fusionai.models.AndroidAutoLabelAIModel", f = "AndroidAutoLabelAIModel.kt", i = {0, 1}, l = {54, 57}, m = "loadModel", n = {"modelDirectoryPath", "modelDirectoryPath"}, nl = {57, 72}, s = {"L$0", "L$0"}, v = 2)
    static final class C08421 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C08421(Continuation<? super C08421> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidAutoLabelAIModel.this.loadModel(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.app.camera.fusionai.models.AndroidAutoLabelAIModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidAutoLabelAIModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.camera.fusionai.models.AndroidAutoLabelAIModel$1", f = "AndroidAutoLabelAIModel.kt", i = {}, l = {47}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws IOException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            Object objProcessBundledModel = ModelFileHelper.INSTANCE.processBundledModel(this);
            return objProcessBundledModel == coroutine_suspended ? coroutine_suspended : objProcessBundledModel;
        }
    }

    private AndroidAutoLabelAIModel() {
        super((String) BuildersKt__Builders_concurrentKt.runBlockingK$default(null, new AnonymousClass1(null), 1, null), false, "C8597B56-E4C7-4EFE-A6AA-4A666367C46C", 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        AndroidAutoLabelAIModel androidAutoLabelAIModel = new AndroidAutoLabelAIModel();
        INSTANCE = androidAutoLabelAIModel;
        holder = new TFLiteModelHolder("autolabel_v_2.0.0_nhwc_float16.tflite", "AndroidAutoLabelAIModel", 0, false, null, 28, null);
        final AndroidAutoLabelAIModel androidAutoLabelAIModel2 = androidAutoLabelAIModel;
        LazyThreadSafetyMode lazyThreadSafetyModeDefaultLazyMode = KoinPlatformTools.INSTANCE.defaultLazyMode();
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        analyticsService = LazyKt.lazy(lazyThreadSafetyModeDefaultLazyMode, (Function0) new Function0<IAnalyticsService>() { // from class: com.cccis.cccone.app.camera.fusionai.models.AndroidAutoLabelAIModel$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r3v2, types: [com.cccis.cccone.xrfmobile.core.analytics.IAnalyticsService, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final IAnalyticsService invoke() {
                Scope rootScope;
                KoinComponent koinComponent = androidAutoLabelAIModel2;
                Qualifier qualifier2 = qualifier;
                Function0<? extends ParametersHolder> function0 = objArr;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(IAnalyticsService.class), qualifier2, function0);
            }
        });
        $stable = 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final IAnalyticsService getAnalyticsService() {
        return (IAnalyticsService) analyticsService.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006f, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r4, r1, r0) == r6) goto L21;
     */
    @Override // com.cccis.cccone.rfmobilex.fusionai.models.BaseAIModel, com.cccis.cccone.rfmobilex.fusionai.models.IAIModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object loadModel(java.lang.String r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.cccis.cccone.app.camera.fusionai.models.AndroidAutoLabelAIModel.C08421
            if (r0 == 0) goto L14
            r0 = r6
            com.cccis.cccone.app.camera.fusionai.models.AndroidAutoLabelAIModel$loadModel$1 r0 = (com.cccis.cccone.app.camera.fusionai.models.AndroidAutoLabelAIModel.C08421) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r4 = r0.label
            int r4 = r4 - r2
            r0.label = r4
            goto L19
        L14:
            com.cccis.cccone.app.camera.fusionai.models.AndroidAutoLabelAIModel$loadModel$1 r0 = new com.cccis.cccone.app.camera.fusionai.models.AndroidAutoLabelAIModel$loadModel$1
            r0.<init>(r6)
        L19:
            java.lang.Object r4 = r0.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r0.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L41
            if (r1 == r3) goto L39
            if (r1 != r2) goto L31
            java.lang.Object r5 = r0.L$0
            java.lang.String r5 = (java.lang.String) r5
            kotlin.ResultKt.throwOnFailure(r4)
            goto L72
        L31:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L39:
            java.lang.Object r5 = r0.L$0
            java.lang.String r5 = (java.lang.String) r5
            kotlin.ResultKt.throwOnFailure(r4)
            goto L55
        L41:
            kotlin.ResultKt.throwOnFailure(r4)
            com.cccis.cccone.app.camera.fusionai.models.TFLiteModelHolder r4 = com.cccis.cccone.app.camera.fusionai.models.AndroidAutoLabelAIModel.holder
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r0.L$0 = r1
            r0.label = r3
            java.lang.Object r4 = r4.load(r5, r0)
            if (r4 != r6) goto L55
            goto L71
        L55:
            kotlinx.coroutines.CoroutineDispatcher r4 = kotlinx.coroutines.Dispatchers.getIO()
            kotlin.coroutines.CoroutineContext r4 = (kotlin.coroutines.CoroutineContext) r4
            com.cccis.cccone.app.camera.fusionai.models.AndroidAutoLabelAIModel$loadModel$2 r1 = new com.cccis.cccone.app.camera.fusionai.models.AndroidAutoLabelAIModel$loadModel$2
            r3 = 0
            r1.<init>(r3)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r0.L$0 = r5
            r0.label = r2
            java.lang.Object r4 = kotlinx.coroutines.BuildersKt.withContext(r4, r1, r0)
            if (r4 != r6) goto L72
        L71:
            return r6
        L72:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.app.camera.fusionai.models.AndroidAutoLabelAIModel.loadModel(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.cccis.cccone.app.camera.fusionai.models.AndroidAutoLabelAIModel$loadModel$2, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidAutoLabelAIModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.camera.fusionai.models.AndroidAutoLabelAIModel$loadModel$2", f = "AndroidAutoLabelAIModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                try {
                    ComputeUnit backend = AndroidAutoLabelAIModel.holder.getBackend();
                    if (backend != null) {
                        IAnalyticsService analyticsService = AndroidAutoLabelAIModel.INSTANCE.getAnalyticsService();
                        FusionPhotoCaptureAnalytics fusionPhotoCaptureAnalytics = FusionPhotoCaptureAnalytics.INSTANCE;
                        String model = DeviceUtil.getModel();
                        Intrinsics.checkNotNullExpressionValue(model, "getModel(...)");
                        analyticsService.trackEvent(fusionPhotoCaptureAnalytics.aiBestDeviceComputeUnit(model, backend.name()));
                    } else {
                        TracerKt.getTracerX().traceInfo("AndroidAutoLabelAIModel: no backend after load; skipping compute unit analytics");
                    }
                } catch (Exception e) {
                    TracerKt.getTracerX().traceError("AndroidAutoLabelAIModel: failed to evaluate system capabilities", e);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Interpreter getInterpreter() {
        return holder.getInterpreter();
    }

    public final void unloadModel() {
        holder.unload();
    }
}
