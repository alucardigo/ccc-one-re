package com.cccis.cccone.app.camera.fusionai.dataDetectors;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import com.cccis.cccone.domainObjects.rfcloud.vehicle.Vehicle;
import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentClassificationType;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.DetectionContext;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.DetectorKind;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.IFusionAIDataDetectionEngine;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.PlatformDataDetectionEngineRegistry;
import com.cccis.cccone.xrfmobile.core.tracing.ITracer;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import java.io.ByteArrayOutputStream;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: AndroidFusionAIPlatformDataDetectionEngineRegistry.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000e\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0011\u001a\u00020\u0012H\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/cccis/cccone/app/camera/fusionai/dataDetectors/AndroidFusionAIPlatformDataDetectionEngineRegistry;", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/PlatformDataDetectionEngineRegistry;", "<init>", "()V", "fuelEngine", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/IFusionAIDataDetectionEngine;", "licensePlateEngine", "odometerEngine", "bboxPredictor", "Lcom/cccis/cccone/app/camera/fusionai/dataDetectors/BBoxPredictor;", "paddlePredictor", "Lcom/cccis/cccone/app/camera/fusionai/dataDetectors/PaddleTextPredictor;", "isPrewarmed", "", "buildEngines", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "aiEngine", "kind", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/DetectorKind;", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AndroidFusionAIPlatformDataDetectionEngineRegistry implements PlatformDataDetectionEngineRegistry {
    private BBoxPredictor bboxPredictor;
    private IFusionAIDataDetectionEngine fuelEngine;
    private boolean isPrewarmed;
    private IFusionAIDataDetectionEngine licensePlateEngine;
    private IFusionAIDataDetectionEngine odometerEngine;
    private PaddleTextPredictor paddlePredictor;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: AndroidFusionAIPlatformDataDetectionEngineRegistry.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DetectorKind.values().length];
            try {
                iArr[DetectorKind.FUEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DetectorKind.LICENSE_PLATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DetectorKind.ODOMETER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.app.camera.fusionai.dataDetectors.AndroidFusionAIPlatformDataDetectionEngineRegistry$buildEngines$1, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidFusionAIPlatformDataDetectionEngineRegistry.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.camera.fusionai.dataDetectors.AndroidFusionAIPlatformDataDetectionEngineRegistry", f = "AndroidFusionAIPlatformDataDetectionEngineRegistry.kt", i = {0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2}, l = {40, 70, 84}, m = "buildEngines", n = {"existingBbox", "existingPaddle", "existingBbox", "existingPaddle", "allModels", "yoloxInterpreter", "paddleInterpreter", "bbox", "paddle", "existingBbox", "existingPaddle", "allModels", "yoloxInterpreter", "paddleInterpreter", "bbox", "paddle", "fuelEngineLocal"}, nl = {41, 72, 101}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidFusionAIPlatformDataDetectionEngineRegistry.this.buildEngines(this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00bf, code lost:
    
        if (r1.prewarm(r14, r13, r2) == r3) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x026f, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r6, r8, r2) == r3) goto L83;
     */
    @Override // com.cccis.cccone.rfmobilex.fusionai.dataDetector.PlatformDataDetectionEngineRegistry
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object buildEngines(kotlin.coroutines.Continuation<? super java.lang.Boolean> r17) {
        /*
            Method dump skipped, instruction units count: 669
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.app.camera.fusionai.dataDetectors.AndroidFusionAIPlatformDataDetectionEngineRegistry.buildEngines(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.cccis.cccone.app.camera.fusionai.dataDetectors.AndroidFusionAIPlatformDataDetectionEngineRegistry$buildEngines$2, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidFusionAIPlatformDataDetectionEngineRegistry.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.camera.fusionai.dataDetectors.AndroidFusionAIPlatformDataDetectionEngineRegistry$buildEngines$2", f = "AndroidFusionAIPlatformDataDetectionEngineRegistry.kt", i = {0, 0}, l = {91}, m = "invokeSuspend", n = {"warmupBitmap", "stream"}, nl = {92}, s = {"L$0", "L$1"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ IFusionAIDataDetectionEngine $fuelEngineLocal;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(IFusionAIDataDetectionEngine iFusionAIDataDetectionEngine, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$fuelEngineLocal = iFusionAIDataDetectionEngine;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$fuelEngineLocal, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Throwable th;
            Bitmap bitmap;
            Exception exc;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(640, 640, Bitmap.Config.ARGB_8888);
                new Canvas(bitmapCreateBitmap).drawColor(-16777216);
                try {
                    ITracer.traceDebug$default(TracerKt.getTracerX(), "AndroidFusionAIPlatformDataDetectionEngineRegistry: fuel engine prewarm starting", null, 2, null);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
                    IFusionAIDataDetectionEngine iFusionAIDataDetectionEngine = this.$fuelEngineLocal;
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                    this.L$0 = bitmapCreateBitmap;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(byteArrayOutputStream);
                    this.label = 1;
                    if (iFusionAIDataDetectionEngine.detect(new DetectionContext(byteArray, AttachmentClassificationType.Fuel, (Vehicle) null, 4, (DefaultConstructorMarker) null), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    bitmap = bitmapCreateBitmap;
                } catch (Exception e) {
                    exc = e;
                    bitmap = bitmapCreateBitmap;
                    TracerKt.getTracerX().traceWarning("AndroidFusionAIPlatformDataDetectionEngineRegistry: fuel engine prewarm failed (non-fatal): " + exc.getMessage());
                } catch (Throwable th2) {
                    th = th2;
                    bitmap = bitmapCreateBitmap;
                    bitmap.recycle();
                    throw th;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bitmap = (Bitmap) this.L$0;
                try {
                    try {
                        ResultKt.throwOnFailure(obj);
                    } catch (Exception e2) {
                        exc = e2;
                        TracerKt.getTracerX().traceWarning("AndroidFusionAIPlatformDataDetectionEngineRegistry: fuel engine prewarm failed (non-fatal): " + exc.getMessage());
                    }
                } catch (Throwable th3) {
                    th = th3;
                    bitmap.recycle();
                    throw th;
                }
            }
            ITracer.traceDebug$default(TracerKt.getTracerX(), "AndroidFusionAIPlatformDataDetectionEngineRegistry: fuel engine prewarm completed", null, 2, null);
            bitmap.recycle();
            return Unit.INSTANCE;
        }
    }

    @Override // com.cccis.cccone.rfmobilex.fusionai.dataDetector.PlatformDataDetectionEngineRegistry
    public IFusionAIDataDetectionEngine aiEngine(DetectorKind kind) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        int i = WhenMappings.$EnumSwitchMapping$0[kind.ordinal()];
        if (i == 1) {
            return this.fuelEngine;
        }
        if (i == 2) {
            return this.licensePlateEngine;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return this.odometerEngine;
    }

    /* JADX INFO: compiled from: AndroidFusionAIPlatformDataDetectionEngineRegistry.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0082@¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/cccis/cccone/app/camera/fusionai/dataDetectors/AndroidFusionAIPlatformDataDetectionEngineRegistry$Companion;", "", "<init>", "()V", "prewarm", "", "bbox", "Lcom/cccis/cccone/app/camera/fusionai/dataDetectors/BBoxPredictor;", "paddle", "Lcom/cccis/cccone/app/camera/fusionai/dataDetectors/PaddleTextPredictor;", "(Lcom/cccis/cccone/app/camera/fusionai/dataDetectors/BBoxPredictor;Lcom/cccis/cccone/app/camera/fusionai/dataDetectors/PaddleTextPredictor;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Object prewarm(BBoxPredictor bBoxPredictor, PaddleTextPredictor paddleTextPredictor, Continuation<? super Unit> continuation) {
            Object objWithContext = BuildersKt.withContext(Dispatchers.getDefault(), new AndroidFusionAIPlatformDataDetectionEngineRegistry$Companion$prewarm$2(bBoxPredictor, paddleTextPredictor, null), continuation);
            return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
        }
    }
}
