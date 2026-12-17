package com.cccis.cccone.app.ml;

import android.os.SystemClock;
import androidx.compose.animation.core.AnimationKt;
import com.cccis.cccone.p002domainobjects.Vehicle$$ExternalSyntheticBackport0;
import com.cccis.cccone.xrfmobile.core.tracing.ITracer;
import com.cccis.cccone.xrfmobile.core.tracing.Tracer;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import org.tensorflow.lite.DataType;
import org.tensorflow.lite.Delegate;
import org.tensorflow.lite.Interpreter;
import org.tensorflow.lite.Tensor;
import org.tensorflow.lite.gpu.GpuDelegate;
import org.tensorflow.lite.gpu.GpuDelegateFactory;
import org.tensorflow.lite.nnapi.NnApiDelegate;

/* JADX INFO: compiled from: TFLiteInterpreterFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001:\u00043456B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0000¢\u0006\u0002\b\u0010J\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002J*\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0015\u001a\u00020\rH\u0002J*\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J8\u0010\u0017\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00130\u00192\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J:\u0010\u001a\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\f\u0010\u001d\u001a\u00020\u001e*\u00020\u001eH\u0002J@\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u001e2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\r0(H\u0002J?\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010\"\u001a\u00020#2\b\u0010&\u001a\u0004\u0018\u00010\u001e2\u0006\u0010-\u001a\u00020\u001e2\u000e\b\u0002\u0010'\u001a\b\u0012\u0004\u0012\u00020\r0(H\u0002¢\u0006\u0002\u0010.J\u0012\u0010/\u001a\u0004\u0018\u00010#2\u0006\u0010+\u001a\u00020,H\u0002J\u0018\u00100\u001a\u0002012\u0006\u0010+\u001a\u00020,2\u0006\u0010\"\u001a\u00020#H\u0002J\"\u00102\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002¨\u00067"}, d2 = {"Lcom/cccis/cccone/app/ml/TFLiteInterpreterFactory;", "", "<init>", "()V", "createInstance", "Lcom/cccis/cccone/app/ml/TFLiteInterpreterHandle;", "modelBuffer", "Ljava/nio/ByteBuffer;", "numThreads", "", "modelKey", "", "allowAccelerators", "", "probeSet", "Lcom/cccis/cccone/app/ml/TFLiteParity$ProbeSet;", "createInstance$androidApp", "delegateGuardKey", "backend", "Lcom/cccis/cccone/app/ml/ComputeUnit;", "createCpuPinned", "clearSavedChoice", "select", "trySaved", "probed", "", "trySavedDelegate", "saved", "Lcom/cccis/cccone/app/ml/TFLiteBackendChoiceStore$SavedChoice;", "toMs", "", "evaluate", "Lcom/cccis/cccone/app/ml/TFLiteInterpreterFactory$Evaluation;", "c", "buffers", "Lcom/cccis/cccone/app/ml/TimingBuffers;", "parity", "Lcom/cccis/cccone/app/ml/ParityContext;", "bestNs", "overBudget", "Lkotlin/Function0;", "timedRuns", "Lcom/cccis/cccone/app/ml/TFLiteInterpreterFactory$TimedRuns;", "interpreter", "Lorg/tensorflow/lite/Interpreter;", "maxTotalMs", "(Lorg/tensorflow/lite/Interpreter;Lcom/cccis/cccone/app/ml/TimingBuffers;Ljava/lang/Long;JLkotlin/jvm/functions/Function0;)Lcom/cccis/cccone/app/ml/TFLiteInterpreterFactory$TimedRuns;", "buildTimingBuffers", "runOnce", "", "tryCreate", "Outcome", "Evaluation", "RunsOutcome", "TimedRuns", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TFLiteInterpreterFactory {
    public static final int $stable = 0;
    public static final TFLiteInterpreterFactory INSTANCE = new TFLiteInterpreterFactory();

    /* JADX INFO: compiled from: TFLiteInterpreterFactory.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/app/ml/TFLiteInterpreterFactory$Outcome;", "", "<init>", "(Ljava/lang/String;I)V", "TIMED", "ABORTED_EARLY", "BUDGET", "INCONCLUSIVE", "FAILED", "REJECTED", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    private enum Outcome {
        TIMED,
        ABORTED_EARLY,
        BUDGET,
        INCONCLUSIVE,
        FAILED,
        REJECTED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Outcome> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: TFLiteInterpreterFactory.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/app/ml/TFLiteInterpreterFactory$RunsOutcome;", "", "<init>", "(Ljava/lang/String;I)V", "COMPLETE", "ABORTED", "BUDGET", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    private enum RunsOutcome {
        COMPLETE,
        ABORTED,
        BUDGET;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<RunsOutcome> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: TFLiteInterpreterFactory.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[ComputeUnit.values().length];
            try {
                iArr[ComputeUnit.CPU.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ComputeUnit.GPU.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ComputeUnit.GPU_FP32.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ComputeUnit.NPU.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[RunsOutcome.values().length];
            try {
                iArr2[RunsOutcome.ABORTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[RunsOutcome.BUDGET.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[RunsOutcome.COMPLETE.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    static final boolean timedRuns$lambda$0() {
        return false;
    }

    private TFLiteInterpreterFactory() {
    }

    public static /* synthetic */ TFLiteInterpreterHandle createInstance$androidApp$default(TFLiteInterpreterFactory tFLiteInterpreterFactory, ByteBuffer byteBuffer, int i, String str, boolean z, TFLiteParity.ProbeSet probeSet, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 4;
        }
        int i3 = i;
        if ((i2 & 4) != 0) {
            str = null;
        }
        String str2 = str;
        if ((i2 & 8) != 0) {
            z = true;
        }
        boolean z2 = z;
        if ((i2 & 16) != 0) {
            probeSet = TFLiteProbeImages.INSTANCE.getDefault();
        }
        return tFLiteInterpreterFactory.createInstance$androidApp(byteBuffer, i3, str2, z2, probeSet);
    }

    public final TFLiteInterpreterHandle createInstance$androidApp(final ByteBuffer modelBuffer, final int numThreads, final String modelKey, boolean allowAccelerators, final TFLiteParity.ProbeSet probeSet) {
        TFLiteInterpreterHandle tFLiteInterpreterHandleCreateCpuPinned;
        Intrinsics.checkNotNullParameter(modelBuffer, "modelBuffer");
        Intrinsics.checkNotNullParameter(probeSet, "probeSet");
        synchronized (TFLiteInterpreterFactoryKt.SELECTION_LOCK) {
            if (!allowAccelerators) {
                tFLiteInterpreterHandleCreateCpuPinned = INSTANCE.createCpuPinned(modelBuffer, numThreads, modelKey, true);
            } else {
                try {
                    tFLiteInterpreterHandleCreateCpuPinned = (TFLiteInterpreterHandle) TFLiteGpuThread.INSTANCE.call(new Function0() { // from class: com.cccis.cccone.app.ml.TFLiteInterpreterFactory$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TFLiteInterpreterFactory.createInstance$lambda$0$0(modelBuffer, numThreads, modelKey, probeSet);
                        }
                    });
                } catch (Throwable th) {
                    TracerKt.getTracerX().traceInfo(modelKey + " TFLite backend selection failed, using " + ComputeUnit.CPU + ": " + th.getClass().getSimpleName() + ": " + th.getMessage());
                    tFLiteInterpreterHandleCreateCpuPinned = INSTANCE.createCpuPinned(modelBuffer, numThreads, modelKey, false);
                }
            }
        }
        return tFLiteInterpreterHandleCreateCpuPinned;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TFLiteInterpreterHandle createInstance$lambda$0$0(ByteBuffer byteBuffer, int i, String str, TFLiteParity.ProbeSet probeSet) {
        return INSTANCE.select(byteBuffer, i, str, probeSet);
    }

    private final String delegateGuardKey(ComputeUnit backend, String modelKey) {
        if (backend == ComputeUnit.NPU) {
            return modelKey;
        }
        if (!backend.getUsesGpuDelegate()) {
            return null;
        }
        if (modelKey == null) {
            modelKey = "model";
        }
        return modelKey + "#gpu";
    }

    private final TFLiteInterpreterHandle createCpuPinned(ByteBuffer modelBuffer, int numThreads, String modelKey, boolean clearSavedChoice) {
        if (clearSavedChoice && modelKey != null) {
            TFLiteBackendChoiceStore.INSTANCE.clear(modelKey);
        }
        modelBuffer.rewind();
        Interpreter.Options numThreads2 = new Interpreter.Options().setNumThreads(numThreads);
        TracerKt.getTracerX().traceInfo("TFLite backend pinned: " + ComputeUnit.CPU + " for " + modelKey);
        return new TFLiteInterpreterHandle(new Interpreter(modelBuffer, numThreads2), ComputeUnit.CPU, CollectionsKt.emptyList());
    }

    /* JADX WARN: Code duplicated, block: B:126:0x033d A[Catch: all -> 0x0344, TRY_LEAVE, TryCatch #3 {all -> 0x0344, blocks: (B:123:0x0333, B:124:0x0338, B:126:0x033d), top: B:186:0x0333 }] */
    /* JADX WARN: Code duplicated, block: B:164:0x0429 A[Catch: all -> 0x0434, TryCatch #10 {all -> 0x0434, blocks: (B:162:0x0422, B:164:0x0429, B:166:0x0430), top: B:199:0x0422 }] */
    /* JADX WARN: Code duplicated, block: B:165:0x042f  */
    /* JADX WARN: Code duplicated, block: B:172:0x0445 A[Catch: all -> 0x0456, TryCatch #11 {all -> 0x0456, blocks: (B:170:0x043e, B:172:0x0445, B:174:0x044b, B:176:0x0452), top: B:201:0x043e }] */
    /* JADX WARN: Code duplicated, block: B:175:0x0451  */
    /* JADX WARN: Code duplicated, block: B:186:0x0333 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Not initialized variable reg: 18, insn: 0x03e7: MOVE (r3 I:??[OBJECT, ARRAY]) = (r18 I:??[OBJECT, ARRAY]), block:B:149:0x03e6 */
    private final TFLiteInterpreterHandle select(ByteBuffer modelBuffer, int numThreads, String modelKey, TFLiteParity.ProbeSet probeSet) throws Throwable {
        TFLiteInterpreterFactory tFLiteInterpreterFactory;
        ByteBuffer byteBuffer;
        int i;
        String str;
        Throwable th;
        Best best;
        Unit unit;
        TFLiteInterpreterHandle handle;
        Unit unit2;
        Best best2;
        TFLiteInterpreterHandle tFLiteInterpreterHandle;
        ParityContext parityContext;
        String str2;
        TFLiteInterpreterHandle tFLiteInterpreterHandleTryCreate;
        boolean z;
        long j;
        String str3;
        Iterator it;
        long j2;
        String str4;
        boolean survived;
        TimingBuffers timingBuffers;
        ParityContext parityContext2;
        String str5 = " TFLite candidate ";
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        List<ComputeUnit> listProbedBackends = MLAcceleratorEvaluator.INSTANCE.probedBackends();
        TFLiteInterpreterHandle tFLiteInterpreterHandle2 = null;
        if (modelKey != null) {
            tFLiteInterpreterFactory = this;
            TFLiteInterpreterHandle tFLiteInterpreterHandleTrySaved = tFLiteInterpreterFactory.trySaved(modelBuffer, numThreads, modelKey, listProbedBackends, probeSet);
            byteBuffer = modelBuffer;
            i = numThreads;
            str = modelKey;
            if (tFLiteInterpreterHandleTrySaved != null) {
                return tFLiteInterpreterHandleTrySaved;
            }
        } else {
            tFLiteInterpreterFactory = this;
            byteBuffer = modelBuffer;
            i = numThreads;
            str = modelKey;
            ITracer.traceDebug$default(TracerKt.getTracerX(), "TFLite modelKey is null, saved backend choice skipped", null, 2, null);
        }
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        if (listProbedBackends.contains(ComputeUnit.GPU)) {
            listCreateListBuilder.add(ComputeUnit.GPU);
            listCreateListBuilder.add(ComputeUnit.GPU_FP32);
        }
        List listBuild = CollectionsKt.build(listCreateListBuilder);
        try {
            try {
                try {
                    byteBuffer.rewind();
                    TFLiteInterpreterHandle tFLiteInterpreterHandle3 = new TFLiteInterpreterHandle(new Interpreter(byteBuffer, new Interpreter.Options().setNumThreads(i)), ComputeUnit.CPU, CollectionsKt.emptyList());
                    best = new Best(tFLiteInterpreterHandle3, Long.MAX_VALUE);
                    try {
                        TimingBuffers timingBuffersBuildTimingBuffers = tFLiteInterpreterFactory.buildTimingBuffers(tFLiteInterpreterHandle3.getInterpreter());
                        try {
                            if (timingBuffersBuildTimingBuffers == null) {
                                try {
                                    TracerKt.getTracerX().traceInfo(str + " TFLite timing impossible (string/dynamic tensors), using " + ComputeUnit.CPU);
                                    return tFLiteInterpreterHandle3;
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                            } else {
                                try {
                                    String str6 = modelKey;
                                    long j3 = jElapsedRealtime;
                                    tFLiteInterpreterHandle = tFLiteInterpreterHandle3;
                                    try {
                                        List<Long> times = timedRuns$default(tFLiteInterpreterFactory, tFLiteInterpreterHandle3.getInterpreter(), timingBuffersBuildTimingBuffers, null, 1500L, null, 16, null).getTimes();
                                        long jLongValue = ((Number) (times.size() < 3 ? CollectionsKt.minOrThrow((Iterable<Double>) times) : CollectionsKt.sorted(times).get(times.size() / 2))).longValue();
                                        Best best3 = new Best(tFLiteInterpreterHandle, jLongValue);
                                        try {
                                            TimingBuffers timingBuffers2 = timingBuffersBuildTimingBuffers;
                                            long j4 = jLongValue;
                                            TracerKt.getTracerX().traceInfo(str6 + " TFLite candidate " + ComputeUnit.CPU + ": " + tFLiteInterpreterFactory.toMs(jLongValue) + " ms (" + times.size() + " samples)");
                                            if (!listBuild.isEmpty()) {
                                                TFLiteParity.Probes probesBuildProbes = TFLiteParity.INSTANCE.buildProbes(tFLiteInterpreterHandle.getInterpreter(), probeSet);
                                                if (probesBuildProbes == null) {
                                                    TracerKt.getTracerX().traceInfo(str6 + " TFLite output parity impossible (unsupported input type or probe image unavailable), using " + ComputeUnit.CPU);
                                                    return tFLiteInterpreterHandle;
                                                }
                                                try {
                                                    parityContext = new ParityContext(probesBuildProbes, TFLiteParity.fingerprint$default(TFLiteParity.INSTANCE, tFLiteInterpreterHandle.getInterpreter(), probesBuildProbes, timingBuffers2.getOutputs(), j4 > 1000000000 ? 1 : Integer.MAX_VALUE, null, 16, null));
                                                } catch (IllegalArgumentException e) {
                                                    TracerKt.getTracerX().traceInfo(str6 + " TFLite CPU parity reference inconclusive, using " + ComputeUnit.CPU + ": " + e.getMessage());
                                                    return tFLiteInterpreterHandle;
                                                }
                                                tFLiteInterpreterHandle2 = null;
                                                Result.Companion companion = Result.INSTANCE;
                                                if (tFLiteInterpreterHandle2 != null) {
                                                    tFLiteInterpreterHandle2.close();
                                                    unit2 = Unit.INSTANCE;
                                                } else {
                                                    unit2 = null;
                                                }
                                                Result.m12054constructorimpl(unit2);
                                                Result.Companion companion2 = Result.INSTANCE;
                                                if (best != null || (handle = best.getHandle()) == null) {
                                                    unit = null;
                                                } else {
                                                    handle.close();
                                                    unit = Unit.INSTANCE;
                                                }
                                                Result.m12054constructorimpl(unit);
                                                throw th;
                                            }
                                            parityContext = null;
                                            Iterator it2 = listBuild.iterator();
                                            best = best3;
                                            boolean z2 = false;
                                            boolean z3 = true;
                                            while (it2.hasNext()) {
                                                try {
                                                    ComputeUnit computeUnit = (ComputeUnit) it2.next();
                                                    if (computeUnit == ComputeUnit.GPU_FP32 && z2) {
                                                        TracerKt.getTracerX().traceInfo(str6 + str5 + computeUnit + " skipped: GPU already accepted or wrong by too much for precision to explain");
                                                    } else {
                                                        if (select$overBudget(j3)) {
                                                            TracerKt.getTracerX().traceInfo(str6 + str5 + computeUnit + " skipped: budget");
                                                        } else {
                                                            String strDelegateGuardKey = tFLiteInterpreterFactory.delegateGuardKey(computeUnit, str6);
                                                            if (strDelegateGuardKey == null || DelegateCrashGuard.INSTANCE.shouldAttempt(strDelegateGuardKey)) {
                                                                if (strDelegateGuardKey != null) {
                                                                    DelegateCrashGuard.INSTANCE.attemptStarted(strDelegateGuardKey);
                                                                }
                                                                try {
                                                                    tFLiteInterpreterHandleTryCreate = tFLiteInterpreterFactory.tryCreate(computeUnit, byteBuffer, numThreads);
                                                                    if (tFLiteInterpreterHandleTryCreate == null) {
                                                                        j = j3;
                                                                        survived = false;
                                                                        z3 = false;
                                                                        str3 = str5;
                                                                        it = it2;
                                                                        str2 = strDelegateGuardKey;
                                                                        str4 = str6;
                                                                        parityContext2 = parityContext;
                                                                        long j5 = j4;
                                                                        timingBuffers = timingBuffers2;
                                                                        j2 = j5;
                                                                    } else {
                                                                        try {
                                                                            Intrinsics.checkNotNull(parityContext);
                                                                            j = j3;
                                                                            String str7 = str6;
                                                                            str3 = str5;
                                                                            it = it2;
                                                                            str2 = strDelegateGuardKey;
                                                                            TimingBuffers timingBuffers3 = timingBuffers2;
                                                                            j2 = j4;
                                                                            try {
                                                                                Evaluation evaluationEvaluate = tFLiteInterpreterFactory.evaluate(tFLiteInterpreterHandleTryCreate, timingBuffers3, parityContext, best.getMedianNs(), str7, new TFLiteInterpreterFactory$select$result$1(j));
                                                                                ParityContext parityContext3 = parityContext;
                                                                                str4 = str7;
                                                                                survived = evaluationEvaluate.getSurvived();
                                                                                try {
                                                                                    if (computeUnit == ComputeUnit.GPU) {
                                                                                        boolean z4 = evaluationEvaluate.getOutcome() == Outcome.TIMED || evaluationEvaluate.getOutcome() == Outcome.ABORTED_EARLY;
                                                                                        timingBuffers = timingBuffers3;
                                                                                        boolean z5 = evaluationEvaluate.getOutcome() == Outcome.REJECTED && !evaluationEvaluate.getRetryableInFullPrecision();
                                                                                        if (z4 || z5) {
                                                                                            z2 = true;
                                                                                        }
                                                                                    } else {
                                                                                        timingBuffers = timingBuffers3;
                                                                                    }
                                                                                    if (evaluationEvaluate.getOutcome() != Outcome.TIMED && evaluationEvaluate.getOutcome() != Outcome.ABORTED_EARLY && evaluationEvaluate.getOutcome() != Outcome.REJECTED) {
                                                                                        z3 = false;
                                                                                    }
                                                                                    Long medianNs = evaluationEvaluate.getMedianNs();
                                                                                    if (medianNs == null || medianNs.longValue() >= best.getMedianNs() * 0.85d) {
                                                                                        parityContext2 = parityContext3;
                                                                                    } else {
                                                                                        parityContext2 = parityContext3;
                                                                                        best = new Best(tFLiteInterpreterHandleTryCreate, medianNs.longValue());
                                                                                        try {
                                                                                            best.getHandle().close();
                                                                                            best = best;
                                                                                            tFLiteInterpreterHandleTryCreate = null;
                                                                                        } catch (Throwable th3) {
                                                                                            th = th3;
                                                                                            z = survived;
                                                                                            tFLiteInterpreterHandleTryCreate = null;
                                                                                            if (str2 != null) {
                                                                                                try {
                                                                                                    DelegateCrashGuard.INSTANCE.attemptFinished(str2, z);
                                                                                                } catch (Throwable th4) {
                                                                                                    th = th4;
                                                                                                    tFLiteInterpreterHandle2 = tFLiteInterpreterHandleTryCreate;
                                                                                                }
                                                                                            }
                                                                                            TFLiteInterpreterHandle tFLiteInterpreterHandle4 = tFLiteInterpreterHandleTryCreate;
                                                                                            if (tFLiteInterpreterHandleTryCreate != null) {
                                                                                                tFLiteInterpreterHandleTryCreate.close();
                                                                                            }
                                                                                            try {
                                                                                                throw th;
                                                                                            } catch (Throwable th5) {
                                                                                                th = th5;
                                                                                                th = th;
                                                                                                tFLiteInterpreterHandle2 = null;
                                                                                                Result.Companion companion3 = Result.INSTANCE;
                                                                                                if (tFLiteInterpreterHandle2 != null) {
                                                                                                    tFLiteInterpreterHandle2.close();
                                                                                                    unit2 = Unit.INSTANCE;
                                                                                                } else {
                                                                                                    unit2 = null;
                                                                                                }
                                                                                                Result.m12054constructorimpl(unit2);
                                                                                                Result.Companion companion4 = Result.INSTANCE;
                                                                                                if (best != null) {
                                                                                                    unit = null;
                                                                                                } else {
                                                                                                    unit = null;
                                                                                                }
                                                                                                Result.m12054constructorimpl(unit);
                                                                                                throw th;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                } catch (Throwable th6) {
                                                                                    th = th6;
                                                                                    z = survived;
                                                                                    best = best;
                                                                                }
                                                                            } catch (Throwable th7) {
                                                                                th = th7;
                                                                                z = false;
                                                                                if (str2 != null) {
                                                                                    DelegateCrashGuard.INSTANCE.attemptFinished(str2, z);
                                                                                }
                                                                                TFLiteInterpreterHandle tFLiteInterpreterHandle5 = tFLiteInterpreterHandleTryCreate;
                                                                                if (tFLiteInterpreterHandleTryCreate != null) {
                                                                                    tFLiteInterpreterHandleTryCreate.close();
                                                                                }
                                                                                throw th;
                                                                            }
                                                                        } catch (Throwable th8) {
                                                                            th = th8;
                                                                            str2 = strDelegateGuardKey;
                                                                        }
                                                                    }
                                                                    if (str2 != null) {
                                                                        try {
                                                                            DelegateCrashGuard.INSTANCE.attemptFinished(str2, survived);
                                                                        } catch (Throwable th9) {
                                                                            th = th9;
                                                                            tFLiteInterpreterHandle2 = tFLiteInterpreterHandleTryCreate;
                                                                            best = best;
                                                                        }
                                                                    }
                                                                    if (tFLiteInterpreterHandleTryCreate != null) {
                                                                        tFLiteInterpreterHandleTryCreate.close();
                                                                    }
                                                                    long j6 = j2;
                                                                    timingBuffers2 = timingBuffers;
                                                                    j4 = j6;
                                                                    parityContext = parityContext2;
                                                                    str5 = str3;
                                                                    it2 = it;
                                                                    str6 = str4;
                                                                    j3 = j;
                                                                } catch (Throwable th10) {
                                                                    th = th10;
                                                                    str2 = strDelegateGuardKey;
                                                                    tFLiteInterpreterHandleTryCreate = null;
                                                                }
                                                            }
                                                        }
                                                        z3 = false;
                                                    }
                                                } catch (Throwable th11) {
                                                    th = th11;
                                                    best = best;
                                                }
                                            }
                                            String str8 = str6;
                                            long j7 = j3;
                                            long j8 = j4;
                                            ParityContext parityContext4 = parityContext;
                                            TracerKt.getTracerX().traceInfo("TFLite backend selected: " + best.getHandle().getBackend() + " (cpu=" + tFLiteInterpreterFactory.toMs(j8) + ", selected=" + tFLiteInterpreterFactory.toMs(best.getMedianNs()) + ") in " + (SystemClock.elapsedRealtime() - j7) + " ms for " + str8);
                                            if (str8 != null && z3) {
                                                TFLiteBackendChoiceStore.INSTANCE.save(str8, best.getHandle().getBackend(), byteBuffer, numThreads, tFLiteInterpreterFactory.toMs(best.getMedianNs()), (best.getHandle().getBackend() == ComputeUnit.CPU || parityContext4 == null) ? null : parityContext4.getReference());
                                            }
                                            return best.getHandle();
                                        } catch (Throwable th12) {
                                            th = th12;
                                            best = best3;
                                        }
                                    } catch (IllegalArgumentException e2) {
                                        e = e2;
                                        str = str6;
                                        TracerKt.getTracerX().traceInfo(str + " TFLite CPU baseline inconclusive (buffers disagree with model), using " + ComputeUnit.CPU + ": " + e.getMessage());
                                        return tFLiteInterpreterHandle;
                                    }
                                } catch (IllegalArgumentException e3) {
                                    e = e3;
                                    tFLiteInterpreterHandle = tFLiteInterpreterHandle3;
                                }
                            }
                            th = th;
                        } catch (Throwable th13) {
                            th = th13;
                            best = best2;
                        }
                    } catch (Throwable th14) {
                        th = th14;
                    }
                } catch (Throwable th15) {
                    th = th15;
                    best = null;
                }
                Result.Companion companion5 = Result.INSTANCE;
                if (best != null) {
                    unit = null;
                } else {
                    unit = null;
                }
                Result.m12054constructorimpl(unit);
                throw th;
            } catch (Throwable th16) {
                Result.Companion companion6 = Result.INSTANCE;
                Result.m12054constructorimpl(ResultKt.createFailure(th16));
                throw th;
            }
            Result.Companion companion7 = Result.INSTANCE;
            if (tFLiteInterpreterHandle2 != null) {
                tFLiteInterpreterHandle2.close();
                unit2 = Unit.INSTANCE;
            } else {
                unit2 = null;
            }
            Result.m12054constructorimpl(unit2);
        } catch (Throwable th17) {
            Result.Companion companion8 = Result.INSTANCE;
            Result.m12054constructorimpl(ResultKt.createFailure(th17));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean select$overBudget(long j) {
        return SystemClock.elapsedRealtime() - j >= 12000;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0031, code lost:
    
        if (r13.contains(com.cccis.cccone.app.ml.ComputeUnit.GPU) != false) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.cccis.cccone.app.ml.TFLiteInterpreterHandle trySaved(java.nio.ByteBuffer r10, int r11, java.lang.String r12, java.util.List<? extends com.cccis.cccone.app.ml.ComputeUnit> r13, com.cccis.cccone.app.ml.TFLiteParity.ProbeSet r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.app.ml.TFLiteInterpreterFactory.trySaved(java.nio.ByteBuffer, int, java.lang.String, java.util.List, com.cccis.cccone.app.ml.TFLiteParity$ProbeSet):com.cccis.cccone.app.ml.TFLiteInterpreterHandle");
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02e2 A[Catch: all -> 0x02ee, TryCatch #10 {all -> 0x02ee, blocks: (B:98:0x02db, B:100:0x02e2, B:102:0x02ea), top: B:142:0x02db }] */
    /* JADX WARN: Code duplicated, block: B:101:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:126:0x0358  */
    /* JADX WARN: Code duplicated, block: B:129:0x0364 A[Catch: all -> 0x0370, TryCatch #11 {all -> 0x0370, blocks: (B:127:0x035d, B:129:0x0364, B:131:0x036c), top: B:144:0x035d }] */
    /* JADX WARN: Code duplicated, block: B:130:0x036a  */
    /* JADX WARN: Code duplicated, block: B:97:0x02d6  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v16, types: [com.cccis.cccone.app.ml.DelegateCrashGuard] */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v22, types: [com.cccis.cccone.app.ml.DelegateCrashGuard] */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v36, types: [com.cccis.cccone.app.ml.DelegateCrashGuard] */
    /* JADX WARN: Type inference failed for: r0v56, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r0v58, types: [com.cccis.cccone.app.ml.DelegateCrashGuard] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [com.cccis.cccone.app.ml.TFLiteInterpreterHandle] */
    /* JADX WARN: Type inference failed for: r11v4, types: [com.cccis.cccone.app.ml.TFLiteInterpreterHandle] */
    /* JADX WARN: Type inference failed for: r11v5, types: [com.cccis.cccone.app.ml.TFLiteInterpreterHandle] */
    /* JADX WARN: Type inference failed for: r11v6, types: [com.cccis.cccone.app.ml.TFLiteInterpreterHandle] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r13v1, types: [com.cccis.cccone.app.ml.TFLiteParity] */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v10, types: [com.cccis.cccone.app.ml.TFLiteParity$ProbeSet] */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v18, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r15v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v20 */
    /* JADX WARN: Type inference failed for: r15v21 */
    /* JADX WARN: Type inference failed for: r15v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.cccis.cccone.app.ml.ComputeUnit, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v15, types: [com.cccis.cccone.app.ml.DelegateCrashGuard] */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r20v0, types: [com.cccis.cccone.app.ml.TFLiteInterpreterFactory] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r5v12, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.lang.String] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final TFLiteInterpreterHandle trySavedDelegate(ComputeUnit backend, TFLiteBackendChoiceStore.SavedChoice saved, ByteBuffer modelBuffer, int numThreads, String modelKey, TFLiteParity.ProbeSet probeSet) throws Throwable {
        ?? r15;
        ?? r11;
        ?? r16;
        ?? TryCreate;
        Throwable th;
        Object obj;
        ?? r17;
        ?? r12;
        Object obj2;
        ?? r1;
        Object obj3;
        Unit unit;
        long jNanoTime;
        long jMin;
        String str;
        Unit unit2;
        ?? r2 = backend;
        long winnerMedianMs = saved.getWinnerMedianMs();
        String strDelegateGuardKey = delegateGuardKey(r2, modelKey);
        if (strDelegateGuardKey != null) {
            DelegateCrashGuard.INSTANCE.attemptStarted(strDelegateGuardKey);
        }
        boolean z = true;
        TFLiteInterpreterHandle tFLiteInterpreterHandle = null;
        try {
            TryCreate = tryCreate(r2, modelBuffer, numThreads);
            try {
                try {
                    if (TryCreate == 0) {
                        try {
                            TracerKt.getTracerX().traceInfo(modelKey + " TFLite saved " + r2 + " not used: delegate creation failed");
                            TFLiteBackendChoiceStore.INSTANCE.clear(modelKey);
                            if (strDelegateGuardKey != null) {
                                DelegateCrashGuard.INSTANCE.attemptFinished(strDelegateGuardKey, false);
                            }
                            Result.Companion companion = Result.INSTANCE;
                            Result.m12054constructorimpl(null);
                            return null;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } else {
                        try {
                            TimingBuffers timingBuffersBuildTimingBuffers = buildTimingBuffers(TryCreate.getInterpreter());
                            try {
                                if (timingBuffersBuildTimingBuffers == null) {
                                    TracerKt.getTracerX().traceInfo(modelKey + " TFLite saved " + r2 + " not used: timing buffers unavailable");
                                    TFLiteBackendChoiceStore.INSTANCE.clear(modelKey);
                                    if (strDelegateGuardKey != null) {
                                        DelegateCrashGuard.INSTANCE.attemptFinished(strDelegateGuardKey, true);
                                    }
                                    Result.Companion companion2 = Result.INSTANCE;
                                    TryCreate.close();
                                    unit2 = Unit.INSTANCE;
                                    r2 = companion2;
                                } else {
                                    runOnce(TryCreate.getInterpreter(), timingBuffersBuildTimingBuffers);
                                    TFLiteParity.Fingerprint parity = saved.getParity();
                                    r16 = probeSet;
                                    TFLiteParity.Probes probesBuildProbes = TFLiteParity.INSTANCE.buildProbes(TryCreate.getInterpreter(), r16);
                                    try {
                                        try {
                                            if (parity != null && probesBuildProbes != null) {
                                                TFLiteParity.Mismatch mismatch = TFLiteParity.INSTANCE.mismatch(parity, TFLiteParity.INSTANCE.fingerprint(TryCreate.getInterpreter(), probesBuildProbes, timingBuffersBuildTimingBuffers.getOutputs(), parity.getValues().size(), parity));
                                                if (mismatch != null) {
                                                    TracerKt.getTracerX().traceInfo(modelKey + " TFLite saved " + r2 + " REJECTED, output differs from CPU reference (" + mismatch.getReason() + "), reselecting");
                                                    TFLiteBackendChoiceStore.INSTANCE.clear(modelKey);
                                                    if (strDelegateGuardKey != null) {
                                                        DelegateCrashGuard.INSTANCE.attemptFinished(strDelegateGuardKey, true);
                                                    }
                                                    Result.Companion companion3 = Result.INSTANCE;
                                                    TryCreate.close();
                                                    unit2 = Unit.INSTANCE;
                                                    r2 = companion3;
                                                } else {
                                                    long jNanoTime2 = System.nanoTime();
                                                    runOnce(TryCreate.getInterpreter(), timingBuffersBuildTimingBuffers);
                                                    long jNanoTime3 = System.nanoTime() - jNanoTime2;
                                                    tFLiteInterpreterHandle = null;
                                                    r16 = strDelegateGuardKey;
                                                    try {
                                                        long jMax = (long) (Math.max(winnerMedianMs * AnimationKt.MillisToNanos, 5000000L) * 3.0d);
                                                        if (jNanoTime3 > jMax) {
                                                            try {
                                                                long jNanoTime4 = System.nanoTime();
                                                                runOnce(TryCreate.getInterpreter(), timingBuffersBuildTimingBuffers);
                                                                jNanoTime = System.nanoTime() - jNanoTime4;
                                                                jMin = Math.min(jNanoTime3, jNanoTime);
                                                            } catch (IllegalArgumentException e) {
                                                                e = e;
                                                            } catch (Throwable th3) {
                                                                th = th3;
                                                                z = true;
                                                                r1 = r2;
                                                                r11 = TryCreate;
                                                                r15 = r16;
                                                                TracerKt.getTracerX().traceInfo(modelKey + " TFLite saved " + r1 + " failed, reselecting: " + th.getMessage());
                                                                TFLiteBackendChoiceStore.INSTANCE.clear(modelKey);
                                                                if (r15 != 0) {
                                                                    DelegateCrashGuard.INSTANCE.attemptFinished(r15, z);
                                                                }
                                                                try {
                                                                    Result.Companion companion4 = Result.INSTANCE;
                                                                    if (r11 != 0) {
                                                                        r11.close();
                                                                        obj3 = Unit.INSTANCE;
                                                                    } else {
                                                                        obj3 = tFLiteInterpreterHandle;
                                                                    }
                                                                    Result.m12054constructorimpl(obj3);
                                                                } catch (Throwable th4) {
                                                                    Result.Companion companion5 = Result.INSTANCE;
                                                                    Result.m12054constructorimpl(ResultKt.createFailure(th4));
                                                                }
                                                                return tFLiteInterpreterHandle;
                                                            }
                                                        } else {
                                                            jNanoTime = -1;
                                                            jMin = jNanoTime3;
                                                        }
                                                        if (jMin <= jMax) {
                                                            TracerKt.getTracerX().traceInfo("TFLite saved " + r2 + " ok (" + toMs(jMin) + " ms vs saved " + winnerMedianMs + " ms) for " + modelKey);
                                                            if (r16 != 0) {
                                                                DelegateCrashGuard.INSTANCE.attemptFinished(r16, true);
                                                            }
                                                            return TryCreate;
                                                        }
                                                        Tracer tracerX = TracerKt.getTracerX();
                                                        long ms = toMs(jNanoTime3);
                                                        if (jNanoTime < 0) {
                                                            str = "n/a";
                                                        } else {
                                                            str = toMs(jNanoTime) + " ms";
                                                        }
                                                        tracerX.traceInfo(modelKey + " TFLite saved " + r2 + " regressed (run1=" + ms + " ms, run2=" + str + ", limit=" + toMs(jMax) + " ms, factor=3.0, saved " + winnerMedianMs + " ms), reselecting");
                                                        TFLiteBackendChoiceStore.INSTANCE.clear(modelKey);
                                                        if (r16 != 0) {
                                                            DelegateCrashGuard.INSTANCE.attemptFinished(r16, true);
                                                        }
                                                        Result.Companion companion6 = Result.INSTANCE;
                                                        TryCreate.close();
                                                        unit = Unit.INSTANCE;
                                                    } catch (IllegalArgumentException e2) {
                                                        e = e2;
                                                    } catch (Throwable th5) {
                                                        th = th5;
                                                    }
                                                }
                                                try {
                                                    TracerKt.getTracerX().traceInfo(modelKey + " TFLite saved " + r2 + " inconclusive, reselecting: " + e.getMessage());
                                                    TFLiteBackendChoiceStore.INSTANCE.clear(modelKey);
                                                    if (r16 != 0) {
                                                        DelegateCrashGuard.INSTANCE.attemptFinished(r16, true);
                                                    }
                                                    try {
                                                        Result.Companion companion7 = Result.INSTANCE;
                                                        if (TryCreate != 0) {
                                                            TryCreate.close();
                                                            obj = Unit.INSTANCE;
                                                        } else {
                                                            obj = tFLiteInterpreterHandle;
                                                        }
                                                        Result.m12054constructorimpl(obj);
                                                    } catch (Throwable th6) {
                                                        Result.Companion companion8 = Result.INSTANCE;
                                                        Result.m12054constructorimpl(ResultKt.createFailure(th6));
                                                    }
                                                    return tFLiteInterpreterHandle;
                                                } catch (Throwable th7) {
                                                    th = th7;
                                                    z = true;
                                                    r12 = TryCreate;
                                                    r17 = r16;
                                                    if (r17 != 0) {
                                                        DelegateCrashGuard.INSTANCE.attemptFinished(r17, z);
                                                    }
                                                    try {
                                                        Result.Companion companion9 = Result.INSTANCE;
                                                        if (r12 != 0) {
                                                            r12.close();
                                                            obj2 = Unit.INSTANCE;
                                                        } else {
                                                            obj2 = tFLiteInterpreterHandle;
                                                        }
                                                        Result.m12054constructorimpl(obj2);
                                                        throw th;
                                                    } catch (Throwable th8) {
                                                        Result.Companion companion10 = Result.INSTANCE;
                                                        Result.m12054constructorimpl(ResultKt.createFailure(th8));
                                                        throw th;
                                                    }
                                                }
                                            }
                                            tFLiteInterpreterHandle = null;
                                            TracerKt.getTracerX().traceInfo(modelKey + " TFLite saved " + r2 + " not used: no parity reference, reselecting");
                                            TFLiteBackendChoiceStore.INSTANCE.clear(modelKey);
                                            if (strDelegateGuardKey != null) {
                                                DelegateCrashGuard.INSTANCE.attemptFinished(strDelegateGuardKey, true);
                                            }
                                            Result.Companion companion11 = Result.INSTANCE;
                                            TryCreate.close();
                                            unit = Unit.INSTANCE;
                                            Result.m12054constructorimpl(unit);
                                            return tFLiteInterpreterHandle;
                                        } catch (Throwable th9) {
                                            Result.Companion companion12 = Result.INSTANCE;
                                            Result.m12054constructorimpl(ResultKt.createFailure(th9));
                                            return tFLiteInterpreterHandle;
                                        }
                                    } catch (IllegalArgumentException e3) {
                                        e = e3;
                                        TryCreate = modelBuffer;
                                    } catch (Throwable th10) {
                                        th = th10;
                                        TryCreate = modelBuffer;
                                    }
                                }
                                Result.m12054constructorimpl(unit2);
                                return null;
                            } catch (Throwable th11) {
                                th = th11;
                                r15 = strDelegateGuardKey;
                                tFLiteInterpreterHandle = null;
                                r1 = r2;
                                r11 = TryCreate;
                            }
                        } catch (IllegalArgumentException e4) {
                            e = e4;
                            r16 = strDelegateGuardKey;
                            tFLiteInterpreterHandle = null;
                        } catch (Throwable th12) {
                            th = th12;
                            z = false;
                            r1 = r2;
                            r11 = TryCreate;
                            r15 = strDelegateGuardKey;
                        }
                    }
                    z = false;
                    r1 = r2;
                    r11 = TryCreate;
                    r15 = strDelegateGuardKey;
                } catch (Throwable th13) {
                    Result.Companion companion13 = Result.INSTANCE;
                    Result.m12054constructorimpl(ResultKt.createFailure(th13));
                    return null;
                }
            } catch (IllegalArgumentException e5) {
                e = e5;
                r16 = strDelegateGuardKey;
                tFLiteInterpreterHandle = null;
            }
        } catch (IllegalArgumentException e6) {
            e = e6;
            r16 = strDelegateGuardKey;
            tFLiteInterpreterHandle = null;
            TryCreate = 0;
        } catch (Throwable th14) {
            th = th14;
            r15 = strDelegateGuardKey;
            tFLiteInterpreterHandle = null;
            z = false;
            r11 = 0;
            r1 = r2;
        }
        try {
            TracerKt.getTracerX().traceInfo(modelKey + " TFLite saved " + r1 + " failed, reselecting: " + th.getMessage());
            TFLiteBackendChoiceStore.INSTANCE.clear(modelKey);
            if (r15 != 0) {
                DelegateCrashGuard.INSTANCE.attemptFinished(r15, z);
            }
            Result.Companion companion14 = Result.INSTANCE;
            if (r11 != 0) {
                r11.close();
                obj3 = Unit.INSTANCE;
            } else {
                obj3 = tFLiteInterpreterHandle;
            }
            Result.m12054constructorimpl(obj3);
            return tFLiteInterpreterHandle;
        } catch (Throwable th15) {
            th = th15;
            r12 = r11;
            r17 = r15;
            if (r17 != 0) {
                DelegateCrashGuard.INSTANCE.attemptFinished(r17, z);
            }
            Result.Companion companion15 = Result.INSTANCE;
            if (r12 != 0) {
                r12.close();
                obj2 = Unit.INSTANCE;
            } else {
                obj2 = tFLiteInterpreterHandle;
            }
            Result.m12054constructorimpl(obj2);
            throw th;
        }
    }

    private final long toMs(long j) {
        return j / AnimationKt.MillisToNanos;
    }

    /* JADX INFO: compiled from: TFLiteInterpreterFactory.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006\u0013"}, d2 = {"Lcom/cccis/cccone/app/ml/TFLiteInterpreterFactory$Evaluation;", "", "survived", "", "outcome", "Lcom/cccis/cccone/app/ml/TFLiteInterpreterFactory$Outcome;", "medianNs", "", "retryableInFullPrecision", "<init>", "(ZLcom/cccis/cccone/app/ml/TFLiteInterpreterFactory$Outcome;Ljava/lang/Long;Z)V", "getSurvived", "()Z", "getOutcome", "()Lcom/cccis/cccone/app/ml/TFLiteInterpreterFactory$Outcome;", "getMedianNs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getRetryableInFullPrecision", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    private static final class Evaluation {
        private final Long medianNs;
        private final Outcome outcome;
        private final boolean retryableInFullPrecision;
        private final boolean survived;

        public Evaluation(boolean z, Outcome outcome, Long l, boolean z2) {
            Intrinsics.checkNotNullParameter(outcome, "outcome");
            this.survived = z;
            this.outcome = outcome;
            this.medianNs = l;
            this.retryableInFullPrecision = z2;
        }

        public /* synthetic */ Evaluation(boolean z, Outcome outcome, Long l, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(z, outcome, (i & 4) != 0 ? null : l, (i & 8) != 0 ? true : z2);
        }

        public final boolean getSurvived() {
            return this.survived;
        }

        public final Outcome getOutcome() {
            return this.outcome;
        }

        public final Long getMedianNs() {
            return this.medianNs;
        }

        public final boolean getRetryableInFullPrecision() {
            return this.retryableInFullPrecision;
        }
    }

    private final Evaluation evaluate(TFLiteInterpreterHandle c, TimingBuffers buffers, ParityContext parity, long bestNs, String modelKey, Function0<Boolean> overBudget) {
        ComputeUnit backend = c.getBackend();
        try {
            runOnce(c.getInterpreter(), buffers);
            try {
                TFLiteParity.Mismatch mismatch = TFLiteParity.INSTANCE.mismatch(parity.getReference(), TFLiteParity.INSTANCE.fingerprint(c.getInterpreter(), parity.getProbes(), buffers.getOutputs(), parity.getReference().getValues().size(), parity.getReference()));
                if (mismatch != null) {
                    TracerKt.getTracerX().traceInfo(modelKey + " TFLite candidate " + backend + " REJECTED, output differs from CPU: " + mismatch.getReason());
                    return new Evaluation(true, Outcome.REJECTED, null, mismatch.getRetryableInFullPrecision(), 4, null);
                }
                try {
                    TimedRuns timedRuns = timedRuns(c.getInterpreter(), buffers, Long.valueOf(bestNs), 1500L, overBudget);
                    int i = WhenMappings.$EnumSwitchMapping$1[timedRuns.getOutcome().ordinal()];
                    if (i == 1) {
                        TracerKt.getTracerX().traceInfo(modelKey + " TFLite candidate " + backend + " aborted early");
                        return new Evaluation(true, Outcome.ABORTED_EARLY, null, false, 12, null);
                    }
                    if (i == 2) {
                        TracerKt.getTracerX().traceInfo(modelKey + " TFLite candidate " + backend + " skipped: budget");
                        return new Evaluation(true, Outcome.BUDGET, null, false, 12, null);
                    }
                    if (i != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    long jLongValue = ((Number) CollectionsKt.sorted(timedRuns.getTimes()).get(timedRuns.getTimes().size() / 2)).longValue();
                    TracerKt.getTracerX().traceInfo(modelKey + " TFLite candidate " + backend + ": " + toMs(jLongValue) + " ms (" + timedRuns.getTimes().size() + " samples)");
                    return new Evaluation(true, Outcome.TIMED, Long.valueOf(jLongValue), false, 8, null);
                } catch (Throwable th) {
                    TracerKt.getTracerX().traceInfo(modelKey + " TFLite candidate " + backend + " failed: " + th.getMessage());
                    return new Evaluation(false, Outcome.FAILED, null, false, 12, null);
                }
            } catch (IllegalArgumentException e) {
                TracerKt.getTracerX().traceInfo(modelKey + " TFLite candidate " + backend + " parity check inconclusive, discarded: " + e.getMessage());
                return new Evaluation(true, Outcome.INCONCLUSIVE, null, false, 12, null);
            } catch (Throwable th2) {
                TracerKt.getTracerX().traceInfo(modelKey + " TFLite candidate " + backend + " parity check failed: " + th2.getMessage());
                return new Evaluation(false, Outcome.FAILED, null, false, 12, null);
            }
        } catch (IllegalArgumentException e2) {
            TracerKt.getTracerX().traceInfo(modelKey + " TFLite candidate " + backend + " warm-up inconclusive, discarded: " + e2.getMessage());
            return new Evaluation(true, Outcome.INCONCLUSIVE, null, false, 12, null);
        } catch (Throwable th3) {
            TracerKt.getTracerX().traceInfo(modelKey + " TFLite candidate " + backend + " failed: " + th3.getMessage());
            return new Evaluation(false, Outcome.FAILED, null, false, 12, null);
        }
    }

    /* JADX INFO: compiled from: TFLiteInterpreterFactory.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/cccis/cccone/app/ml/TFLiteInterpreterFactory$TimedRuns;", "", "times", "", "", "outcome", "Lcom/cccis/cccone/app/ml/TFLiteInterpreterFactory$RunsOutcome;", "<init>", "(Ljava/util/List;Lcom/cccis/cccone/app/ml/TFLiteInterpreterFactory$RunsOutcome;)V", "getTimes", "()Ljava/util/List;", "getOutcome", "()Lcom/cccis/cccone/app/ml/TFLiteInterpreterFactory$RunsOutcome;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    private static final class TimedRuns {
        private final RunsOutcome outcome;
        private final List<Long> times;

        public TimedRuns(List<Long> times, RunsOutcome outcome) {
            Intrinsics.checkNotNullParameter(times, "times");
            Intrinsics.checkNotNullParameter(outcome, "outcome");
            this.times = times;
            this.outcome = outcome;
        }

        public final RunsOutcome getOutcome() {
            return this.outcome;
        }

        public final List<Long> getTimes() {
            return this.times;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ TimedRuns timedRuns$default(TFLiteInterpreterFactory tFLiteInterpreterFactory, Interpreter interpreter, TimingBuffers timingBuffers, Long l, long j, Function0 function0, int i, Object obj) {
        if ((i & 16) != 0) {
            function0 = new Function0() { // from class: com.cccis.cccone.app.ml.TFLiteInterpreterFactory$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(TFLiteInterpreterFactory.timedRuns$lambda$0());
                }
            };
        }
        return tFLiteInterpreterFactory.timedRuns(interpreter, timingBuffers, l, j, function0);
    }

    private final TimedRuns timedRuns(Interpreter interpreter, TimingBuffers buffers, Long bestNs, long maxTotalMs, Function0<Boolean> overBudget) {
        ArrayList arrayList = new ArrayList(3);
        long j = 0;
        for (int i = 0; i < 3; i++) {
            if (i > 0 && overBudget.invoke().booleanValue()) {
                return new TimedRuns(arrayList, RunsOutcome.BUDGET);
            }
            long jNanoTime = System.nanoTime();
            runOnce(interpreter, buffers);
            long jNanoTime2 = System.nanoTime() - jNanoTime;
            arrayList.add(Long.valueOf(jNanoTime2));
            j += jNanoTime2;
            if (i == 0 && bestNs != null && jNanoTime2 > bestNs.longValue() * 2.0d) {
                return new TimedRuns(arrayList, RunsOutcome.ABORTED);
            }
            if (j >= AnimationKt.MillisToNanos * maxTotalMs) {
                break;
            }
        }
        return new TimedRuns(arrayList, RunsOutcome.COMPLETE);
    }

    private final TimingBuffers buildTimingBuffers(Interpreter interpreter) {
        int i = 0;
        IntRange intRangeUntil = RangesKt.until(0, interpreter.getInputTensorCount());
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator<Integer> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            arrayList.add(interpreter.getInputTensor(((IntIterator) it).nextInt()));
        }
        ArrayList arrayList2 = arrayList;
        IntRange intRangeUntil2 = RangesKt.until(0, interpreter.getOutputTensorCount());
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil2, 10));
        Iterator<Integer> it2 = intRangeUntil2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(interpreter.getOutputTensor(((IntIterator) it2).nextInt()));
        }
        ArrayList arrayList4 = arrayList3;
        List<Tensor> listPlus = CollectionsKt.plus((Collection) arrayList2, (Iterable) arrayList4);
        if (!(listPlus instanceof Collection) || !listPlus.isEmpty()) {
            for (Tensor tensor : listPlus) {
                if (tensor.dataType() == DataType.STRING || tensor.numBytes() <= 0) {
                    return null;
                }
                int[] iArrShapeSignature = tensor.shapeSignature();
                Intrinsics.checkNotNullExpressionValue(iArrShapeSignature, "shapeSignature(...)");
                for (int i2 : iArrShapeSignature) {
                    if (i2 <= 0) {
                        return null;
                    }
                }
            }
        }
        int size = arrayList2.size();
        Object[] objArr = new Object[size];
        for (int i3 = 0; i3 < size; i3++) {
            objArr[i3] = buildTimingBuffers$newBuffer(((Tensor) arrayList2.get(i3)).numBytes());
        }
        HashMap map = new HashMap();
        for (Object obj : arrayList4) {
            int i4 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            map.put(Integer.valueOf(i), buildTimingBuffers$newBuffer(((Tensor) obj).numBytes()));
            i = i4;
        }
        return new TimingBuffers(objArr, map);
    }

    private static final ByteBuffer buildTimingBuffers$newBuffer(int i) {
        ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
        Intrinsics.checkNotNullExpressionValue(byteBufferOrder, "order(...)");
        return byteBufferOrder;
    }

    private final void runOnce(Interpreter interpreter, TimingBuffers buffers) {
        for (Object obj : buffers.getInputs()) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.nio.ByteBuffer");
            ((ByteBuffer) obj).rewind();
        }
        for (Object obj2 : buffers.getOutputs().values()) {
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type java.nio.ByteBuffer");
            ((ByteBuffer) obj2).clear();
        }
        interpreter.runForMultipleInputsOutputs(buffers.getInputs(), buffers.getOutputs());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object] */
    private final TFLiteInterpreterHandle tryCreate(ComputeUnit backend, ByteBuffer modelBuffer, int numThreads) {
        ?? r1;
        try {
            Interpreter.Options numThreads2 = new Interpreter.Options().setNumThreads(numThreads);
            int i = WhenMappings.$EnumSwitchMapping$0[backend.ordinal()];
            r1 = 1;
            boolean z = true;
            try {
                if (i == 1) {
                    Unit unit = Unit.INSTANCE;
                    r1 = 0;
                } else if (i == 2 || i == 3) {
                    GpuDelegateFactory.Options options = new GpuDelegateFactory.Options();
                    if (backend != ComputeUnit.GPU) {
                        z = false;
                    }
                    GpuDelegate gpuDelegate = new GpuDelegate(options.setPrecisionLossAllowed(z));
                    GpuDelegate gpuDelegate2 = gpuDelegate;
                    numThreads2.addDelegate((Delegate) gpuDelegate);
                    r1 = gpuDelegate2;
                } else {
                    if (i != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    NnApiDelegate nnApiDelegate = new NnApiDelegate(new NnApiDelegate.Options().setUseNnapiCpu(false));
                    NnApiDelegate nnApiDelegate2 = nnApiDelegate;
                    numThreads2.addDelegate((Delegate) nnApiDelegate);
                    r1 = nnApiDelegate2;
                }
                modelBuffer.rewind();
                return new TFLiteInterpreterHandle(new Interpreter(modelBuffer, numThreads2), backend, CollectionsKt.listOfNotNull(r1));
            } catch (Throwable th) {
                th = th;
                TracerKt.getTracerX().traceInfo("TFLite backend " + backend + " unavailable: " + th.getMessage());
                if (r1 != 0) {
                    try {
                        Vehicle$$ExternalSyntheticBackport0.m10823m((Object) r1);
                    } catch (Throwable th2) {
                        TracerKt.getTracerX().traceInfo("Failed to close " + backend + " delegate: " + th2.getMessage());
                    }
                }
                return null;
            }
        } catch (Throwable th3) {
            th = th3;
            r1 = 0;
        }
    }
}
