package com.cccis.cccone.app.ml;

import android.os.Looper;
import com.cccis.cccone.p002domainobjects.Vehicle$$ExternalSyntheticBackport0;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.tensorflow.lite.Delegate;
import org.tensorflow.lite.Interpreter;
import org.tensorflow.lite.gpu.GpuDelegate;
import org.tensorflow.lite.gpu.GpuDelegateFactory;
import org.tensorflow.lite.nnapi.NnApiDelegate;
import org.tensorflow.lite.schema.BuiltinOptions;

/* JADX INFO: compiled from: MLAcceleratorEvaluator.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/cccis/cccone/app/ml/MLAcceleratorEvaluator;", "", "<init>", "()V", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MLAcceleratorEvaluator {
    public static final int $stable = 0;
    private static final String GPU_PROBE_GUARD_KEY = "probe#gpu";
    private static final boolean PROBE_NNAPI = false;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final byte[] minimalModelBytes = {28, 0, 0, 0, BuiltinOptions.CosOptions, BuiltinOptions.BidirectionalSequenceRNNOptions, BuiltinOptions.SquaredDifferenceOptions, BuiltinOptions.TileOptions, 20, 0, 32, 0, 28, 0, 24, 0, 20, 0, 16, 0, 12, 0, 0, 0, 8, 0, 4, 0, 20, 0, 0, 0, 28, 0, 0, 0, 28, 0, 0, 0, BuiltinOptions.GeluOptions, 0, 0, 0, 28, 1, 0, 0, BuiltinOptions.GreaterOptions, 1, 0, 0, -52, 1, 0, 0, 3, 0, 0, 0, 0, 0, 0, 0, 2, 0, 0, 0, BuiltinOptions.ExpandDimsOptions, 0, 0, 0, 4, 0, 0, 0, -36, -1, -1, -1, 3, 0, 0, 0, 4, 0, 0, 0, 19, 0, 0, 0, BuiltinOptions.ZerosLikeOptions, BuiltinOptions.SplitVOptions, BuiltinOptions.AbsOptions, BuiltinOptions.RankOptions, BuiltinOptions.BidirectionalSequenceLSTMOptions, BuiltinOptions.AddNOptions, BuiltinOptions.GatherNdOptions, BuiltinOptions.RangeOptions, BuiltinOptions.SplitVOptions, BuiltinOptions.AbsOptions, BuiltinOptions.NonMaxSuppressionV4Options, BuiltinOptions.MirrorPadOptions, BuiltinOptions.BidirectionalSequenceLSTMOptions, BuiltinOptions.CosOptions, BuiltinOptions.FloorDivOptions, BuiltinOptions.FillOptions, BuiltinOptions.FloorDivOptions, BuiltinOptions.CosOptions, BuiltinOptions.FloorDivOptions, 0, 8, 0, 12, 0, 8, 0, 4, 0, 8, 0, 0, 0, 2, 0, 0, 0, 4, 0, 0, 0, 19, 0, 0, 0, BuiltinOptions.HashtableImportOptions, BuiltinOptions.Rfft2dOptions, BuiltinOptions.HashtableSizeOptions, BuiltinOptions.NonMaxSuppressionV4Options, BuiltinOptions.RandomOptions, BuiltinOptions.DynamicUpdateSliceOptions, BuiltinOptions.HashtableSizeOptions, BuiltinOptions.GeluOptions, BuiltinOptions.Rfft2dOptions, BuiltinOptions.HashtableImportOptions, BuiltinOptions.BatchMatMulOptions, BuiltinOptions.NonMaxSuppressionV4Options, BuiltinOptions.UnsortedSegmentProdOptions, BuiltinOptions.BatchMatMulOptions, BuiltinOptions.RandomOptions, BuiltinOptions.BucketizeOptions, BuiltinOptions.Rfft2dOptions, BuiltinOptions.VarHandleOptions, BuiltinOptions.HashtableSizeOptions, 0, 4, 0, 0, 0, -92, 0, 0, 0, -100, 0, 0, 0, BuiltinOptions.BitcastOptions, 0, 0, 0, 4, 0, 0, 0, -110, -1, -1, -1, 4, 0, 0, 0, BuiltinOptions.NonMaxSuppressionV5Options, 0, 0, 0, 16, 0, 0, 0, 0, 0, 0, 0, 8, 0, 14, 0, 8, 0, 4, 0, 8, 0, 0, 0, 16, 0, 0, 0, BuiltinOptions.LogSoftmaxOptions, 0, 0, 0, 0, 0, 6, 0, 8, 0, 4, 0, 6, 0, 0, 0, 4, 0, 0, 0, 0, 0, 0, 0, 12, 0, 24, 0, 20, 0, 16, 0, 12, 0, 4, 0, 12, 0, 0, 0, BuiltinOptions.SparseToDenseOptions, -50, BuiltinOptions.PadV2Options, 26, BuiltinOptions.UnidirectionalSequenceLSTMOptions, -119, BuiltinOptions.MatrixDiagOptions, BuiltinOptions.MaximumMinimumOptions, 3, 0, 0, 0, 2, 0, 0, 0, 4, 0, 0, 0, 6, 0, 0, 0, BuiltinOptions.SparseToDenseOptions, BuiltinOptions.LessEqualOptions, BuiltinOptions.SparseToDenseOptions, BuiltinOptions.SliceOptions, BuiltinOptions.LessEqualOptions, BuiltinOptions.SliceOptions, 0, 0, 0, 0, 6, 0, 8, 0, 4, 0, 6, 0, 0, 0, 4, 0, 0, 0, 16, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, BuiltinOptions.IfOptions, -1, -1, -1, BuiltinOptions.NonMaxSuppressionV5Options, -1, -1, -1, 15, 0, 0, 0, BuiltinOptions.MirrorPadOptions, BuiltinOptions.SquaredDifferenceOptions, BuiltinOptions.RangeOptions, BuiltinOptions.AddNOptions, 32, BuiltinOptions.ZerosLikeOptions, BuiltinOptions.VarHandleOptions, BuiltinOptions.HashtableSizeOptions, BuiltinOptions.UnsortedSegmentProdOptions, BuiltinOptions.BatchMatMulOptions, BuiltinOptions.RandomOptions, BuiltinOptions.GeluOptions, BuiltinOptions.BatchMatMulOptions, BuiltinOptions.SegmentSumOptions, BuiltinOptions.LessEqualOptions, 0, 1, 0, 0, 0, 20, 0, 0, 0, 0, 0, 14, 0, 24, 0, 20, 0, 16, 0, 12, 0, 8, 0, 4, 0, 14, 0, 0, 0, 20, 0, 0, 0, 28, 0, 0, 0, 28, 0, 0, 0, 32, 0, 0, 0, BuiltinOptions.LogSoftmaxOptions, 0, 0, 0, 4, 0, 0, 0, BuiltinOptions.HashtableImportOptions, BuiltinOptions.ScatterNdOptions, BuiltinOptions.Rfft2dOptions, BuiltinOptions.HashtableSizeOptions, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 28, 0, 0, 0, 0, 0, 22, 0, 24, 0, 20, 0, 0, 0, 16, 0, 12, 0, 8, 0, 0, 0, 0, 0, 0, 0, 7, 0, 22, 0, 0, 0, 0, 0, 0, 1, 20, 0, 0, 0, 20, 0, 0, 0, 1, 0, 0, 0, 20, 0, 0, 0, 4, 0, 4, 0, 4, 0, 0, 0, 1, 0, 0, 0, BuiltinOptions.UnsortedSegmentMinOptions, 0, 0, 0, 2, 0, 0, 0, 1, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0};
    private static final List<ComputeUnit> cpuOnly = CollectionsKt.listOf(ComputeUnit.CPU);
    private static final Lazy<List<ComputeUnit>> probeResult$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, new Function0() { // from class: com.cccis.cccone.app.ml.MLAcceleratorEvaluator$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MLAcceleratorEvaluator.INSTANCE.runProbe();
        }
    });

    /* JADX INFO: compiled from: MLAcceleratorEvaluator.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\u000e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\b\u0010\u001a\u001a\u00020\u0007H\u0002J\b\u0010\u001b\u001a\u00020\u0007H\u0002J\b\u0010\u001c\u001a\u00020\u0007H\u0002J\u0018\u0010\u001d\u001a\u00020\u00172\u000e\u0010\u001e\u001a\n\u0018\u00010\u001fj\u0004\u0018\u0001` H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000f¨\u0006!"}, d2 = {"Lcom/cccis/cccone/app/ml/MLAcceleratorEvaluator$Companion;", "", "<init>", "()V", "minimalModelBytes", "", "PROBE_NNAPI", "", "GPU_PROBE_GUARD_KEY", "", "cpuOnly", "", "Lcom/cccis/cccone/app/ml/ComputeUnit;", "probeResult", "getProbeResult", "()Ljava/util/List;", "probeResult$delegate", "Lkotlin/Lazy;", "probedBackends", "runProbe", "newDummyModelBuffer", "Ljava/nio/ByteBuffer;", "runDummyInference", "", "interpreter", "Lorg/tensorflow/lite/Interpreter;", "probeNnapi", "probeGpuGuarded", "probeGpu", "closeQuietly", "closeable", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        private final List<ComputeUnit> getProbeResult() {
            return (List) MLAcceleratorEvaluator.probeResult$delegate.getValue();
        }

        public final List<ComputeUnit> probedBackends() {
            Looper mainLooper = Looper.getMainLooper();
            if ((mainLooper != null ? mainLooper.getThread() : null) == Thread.currentThread()) {
                TracerKt.getTracerX().traceInfo("Accelerator probe skipped on main thread; assuming CPU only");
                return MLAcceleratorEvaluator.cpuOnly;
            }
            return getProbeResult();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final List<ComputeUnit> runProbe() {
            try {
                ArrayList arrayList = new ArrayList();
                if (probeGpuGuarded()) {
                    arrayList.add(ComputeUnit.GPU);
                }
                arrayList.add(ComputeUnit.CPU);
                TracerKt.getTracerX().traceInfo("Accelerator probe result: " + arrayList);
                return arrayList;
            } catch (Throwable th) {
                TracerKt.getTracerX().traceInfo("Accelerator probe failed unexpectedly: " + th.getMessage());
                return MLAcceleratorEvaluator.cpuOnly;
            }
        }

        private final ByteBuffer newDummyModelBuffer() {
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(MLAcceleratorEvaluator.minimalModelBytes.length);
            byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
            byteBufferAllocateDirect.put(MLAcceleratorEvaluator.minimalModelBytes);
            byteBufferAllocateDirect.rewind();
            Intrinsics.checkNotNullExpressionValue(byteBufferAllocateDirect, "apply(...)");
            return byteBufferAllocateDirect;
        }

        private final void runDummyInference(Interpreter interpreter) {
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(4);
            byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
            byteBufferAllocateDirect.putFloat(1.0f);
            byteBufferAllocateDirect.rewind();
            ByteBuffer byteBufferAllocateDirect2 = ByteBuffer.allocateDirect(4);
            byteBufferAllocateDirect2.order(ByteOrder.nativeOrder());
            interpreter.run(byteBufferAllocateDirect, byteBufferAllocateDirect2);
        }

        private final boolean probeNnapi() {
            Interpreter interpreter;
            NnApiDelegate nnApiDelegate = null;
            try {
                NnApiDelegate nnApiDelegate2 = new NnApiDelegate(new NnApiDelegate.Options().setExecutionPreference(2).setUseNnapiCpu(false));
                try {
                    interpreter = new Interpreter(newDummyModelBuffer(), new Interpreter.Options().addDelegate((Delegate) nnApiDelegate2));
                    try {
                        runDummyInference(interpreter);
                        if (!nnApiDelegate2.hasErrors()) {
                            TracerKt.getTracerX().traceInfo("Verified hardware acceleration via NNAPI");
                            closeQuietly(interpreter);
                            closeQuietly(nnApiDelegate2);
                            return true;
                        }
                        TracerKt.getTracerX().traceInfo("NNAPI probe reported errors (errno=" + nnApiDelegate2.getNnapiErrno() + ")");
                        closeQuietly(interpreter);
                        closeQuietly(nnApiDelegate2);
                        return false;
                    } catch (Throwable th) {
                        th = th;
                        nnApiDelegate = nnApiDelegate2;
                        try {
                            TracerKt.getTracerX().traceInfo("NNAPI probe failed: " + th.getMessage());
                            return false;
                        } finally {
                            closeQuietly(interpreter);
                            closeQuietly(nnApiDelegate);
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    interpreter = null;
                }
            } catch (Throwable th3) {
                th = th3;
                interpreter = null;
            }
        }

        private final boolean probeGpuGuarded() {
            boolean z = false;
            if (!DelegateCrashGuard.INSTANCE.shouldAttempt(MLAcceleratorEvaluator.GPU_PROBE_GUARD_KEY)) {
                TracerKt.getTracerX().traceInfo("GPU probe skipped: crash guard blocks it");
                return z;
            }
            DelegateCrashGuard.INSTANCE.attemptStarted(MLAcceleratorEvaluator.GPU_PROBE_GUARD_KEY);
            try {
                z = true;
                return probeGpu();
            } finally {
                DelegateCrashGuard.INSTANCE.attemptFinished(MLAcceleratorEvaluator.GPU_PROBE_GUARD_KEY, z);
            }
        }

        private final boolean probeGpu() {
            GpuDelegate gpuDelegate;
            Throwable th;
            Interpreter interpreter;
            try {
                gpuDelegate = new GpuDelegate(new GpuDelegateFactory.Options().setPrecisionLossAllowed(true));
                try {
                    interpreter = new Interpreter(newDummyModelBuffer(), new Interpreter.Options().addDelegate((Delegate) gpuDelegate));
                    try {
                        runDummyInference(interpreter);
                        TracerKt.getTracerX().traceInfo("GPU acceleration validated on this device");
                        closeQuietly(interpreter);
                        closeQuietly(gpuDelegate);
                        return true;
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            TracerKt.getTracerX().traceInfo("GPU probe failed: " + th.getMessage());
                            return false;
                        } finally {
                            closeQuietly(interpreter);
                            closeQuietly(gpuDelegate);
                        }
                    }
                } catch (Throwable th3) {
                    interpreter = null;
                    th = th3;
                }
            } catch (Throwable th4) {
                gpuDelegate = null;
                th = th4;
                interpreter = null;
            }
        }

        private final void closeQuietly(AutoCloseable closeable) {
            if (closeable != null) {
                try {
                    Vehicle$$ExternalSyntheticBackport0.m10823m((Object) closeable);
                } catch (Throwable th) {
                    TracerKt.getTracerX().traceInfo("Probe cleanup failed: " + th.getMessage());
                }
            }
        }
    }
}
