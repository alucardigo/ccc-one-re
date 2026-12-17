package com.cccis.cccone.app.camera.fusionai.models;

import com.cccis.cccone.app.ml.ComputeUnit;
import com.cccis.cccone.app.ml.TFLiteInterpreterFactory;
import com.cccis.cccone.app.ml.TFLiteInterpreterHandle;
import com.cccis.cccone.app.ml.TFLiteParity;
import com.cccis.cccone.app.ml.TFLiteProbeImages;
import com.cccis.cccone.xrfmobile.core.tracing.ITracer;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_concurrentKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.io.CoreKt;
import kotlinx.io.Source;
import kotlinx.io.SourcesKt;
import kotlinx.io.files.FileSystemJvmKt;
import kotlinx.io.files.Path;
import kotlinx.io.files.PathsJvmKt;
import org.tensorflow.lite.Interpreter;

/* JADX INFO: compiled from: TFLiteModelHolder.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0003H\u0086@¢\u0006\u0002\u0010\u001eJ\u0006\u0010\u001f\u001a\u00020\u001cJ\u001c\u0010 \u001a\u00020\u001c2\b\u0010!\u001a\u0004\u0018\u00010\u000e2\b\u0010\"\u001a\u0004\u0018\u00010\u0010H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u00148F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u00188F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006#"}, d2 = {"Lcom/cccis/cccone/app/camera/fusionai/models/TFLiteModelHolder;", "", "modelFileName", "", "logTag", "numThreads", "", "allowAccelerators", "", "probeSet", "Lcom/cccis/cccone/app/ml/TFLiteParity$ProbeSet;", "<init>", "(Ljava/lang/String;Ljava/lang/String;IZLcom/cccis/cccone/app/ml/TFLiteParity$ProbeSet;)V", "handle", "Lcom/cccis/cccone/app/ml/TFLiteInterpreterHandle;", "modelBuffer", "Ljava/nio/ByteBuffer;", "unloadMutex", "Lkotlinx/coroutines/sync/Mutex;", "interpreter", "Lorg/tensorflow/lite/Interpreter;", "getInterpreter", "()Lorg/tensorflow/lite/Interpreter;", "backend", "Lcom/cccis/cccone/app/ml/ComputeUnit;", "getBackend", "()Lcom/cccis/cccone/app/ml/ComputeUnit;", "load", "", "modelDirectoryPath", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unload", "releaseLocked", "oldHandle", "oldBuffer", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TFLiteModelHolder {
    public static final int $stable = 8;
    private final boolean allowAccelerators;
    private volatile TFLiteInterpreterHandle handle;
    private final String logTag;
    private volatile ByteBuffer modelBuffer;
    private final String modelFileName;
    private final int numThreads;
    private final TFLiteParity.ProbeSet probeSet;
    private final Mutex unloadMutex;

    public TFLiteModelHolder(String modelFileName, String logTag, int i, boolean z, TFLiteParity.ProbeSet probeSet) {
        Intrinsics.checkNotNullParameter(modelFileName, "modelFileName");
        Intrinsics.checkNotNullParameter(logTag, "logTag");
        Intrinsics.checkNotNullParameter(probeSet, "probeSet");
        this.modelFileName = modelFileName;
        this.logTag = logTag;
        this.numThreads = i;
        this.allowAccelerators = z;
        this.probeSet = probeSet;
        this.unloadMutex = MutexKt.Mutex$default(false, 1, null);
    }

    public /* synthetic */ TFLiteModelHolder(String str, String str2, int i, boolean z, TFLiteParity.ProbeSet probeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? 4 : i, (i2 & 8) != 0 ? true : z, (i2 & 16) != 0 ? TFLiteProbeImages.INSTANCE.getDefault() : probeSet);
    }

    public final Interpreter getInterpreter() {
        TFLiteInterpreterHandle tFLiteInterpreterHandle = this.handle;
        if (tFLiteInterpreterHandle != null) {
            return tFLiteInterpreterHandle.getInterpreter();
        }
        return null;
    }

    public final ComputeUnit getBackend() {
        TFLiteInterpreterHandle tFLiteInterpreterHandle = this.handle;
        if (tFLiteInterpreterHandle != null) {
            return tFLiteInterpreterHandle.getBackend();
        }
        return null;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.app.camera.fusionai.models.TFLiteModelHolder$load$2, reason: invalid class name */
    /* JADX INFO: compiled from: TFLiteModelHolder.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.camera.fusionai.models.TFLiteModelHolder$load$2", f = "TFLiteModelHolder.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {127}, m = "invokeSuspend", n = {"$this$withContext", "filePath", "bytes", "buffer", "newHandle", "swapped", "oldHandle", "oldBuffer", "$this$withLock_u24default$iv", "$i$f$withLock"}, nl = {128}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "I$0"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $modelDirectoryPath;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        final /* synthetic */ TFLiteModelHolder this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, TFLiteModelHolder tFLiteModelHolder, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$modelDirectoryPath = str;
            this.this$0 = tFLiteModelHolder;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$modelDirectoryPath, this.this$0, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:58:0x01e7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:75:? A[SYNTHETIC] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r7v3, types: [T, com.cccis.cccone.app.ml.TFLiteInterpreterHandle] */
        /* JADX WARN: Type inference failed for: r7v4, types: [T, java.nio.ByteBuffer] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            TFLiteInterpreterHandle tFLiteInterpreterHandleCreateInstance$androidApp;
            Throwable th;
            Ref.BooleanRef booleanRef;
            ByteBuffer byteBuffer;
            Ref.ObjectRef objectRef;
            Ref.ObjectRef objectRef2;
            Mutex mutex;
            TFLiteModelHolder tFLiteModelHolder;
            Object objM12054constructorimpl;
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Path Path = PathsJvmKt.Path(this.$modelDirectoryPath + "/" + this.this$0.modelFileName);
                Source sourceBuffered = CoreKt.buffered(FileSystemJvmKt.SystemFileSystem.source(Path));
                try {
                    byte[] byteArray = SourcesKt.readByteArray(sourceBuffered);
                    AutoCloseableKt.closeFinally(sourceBuffered, null);
                    ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(byteArray.length).order(ByteOrder.nativeOrder());
                    byteBufferOrder.put(byteArray);
                    byteBufferOrder.rewind();
                    TFLiteInterpreterFactory tFLiteInterpreterFactory = TFLiteInterpreterFactory.INSTANCE;
                    Intrinsics.checkNotNull(byteBufferOrder);
                    tFLiteInterpreterHandleCreateInstance$androidApp = tFLiteInterpreterFactory.createInstance$androidApp(byteBufferOrder, this.this$0.numThreads, this.this$0.modelFileName, this.this$0.allowAccelerators, this.this$0.probeSet);
                    Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
                    try {
                        Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                        Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
                        Mutex mutex2 = this.this$0.unloadMutex;
                        TFLiteModelHolder tFLiteModelHolder2 = this.this$0;
                        this.L$0 = coroutineScope;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(Path);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(byteArray);
                        this.L$3 = byteBufferOrder;
                        this.L$4 = tFLiteInterpreterHandleCreateInstance$androidApp;
                        this.L$5 = booleanRef2;
                        this.L$6 = objectRef3;
                        this.L$7 = objectRef4;
                        this.L$8 = mutex2;
                        this.L$9 = tFLiteModelHolder2;
                        this.I$0 = 0;
                        this.label = 1;
                        if (mutex2.lock(null, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        booleanRef = booleanRef2;
                        objectRef = objectRef3;
                        byteBuffer = byteBufferOrder;
                        objectRef2 = objectRef4;
                        mutex = mutex2;
                        tFLiteModelHolder = tFLiteModelHolder2;
                    } catch (Throwable th2) {
                        th = th2;
                        booleanRef = booleanRef2;
                        byteBuffer = byteBufferOrder;
                        if (!booleanRef.element) {
                            Result.Companion companion = Result.INSTANCE;
                            tFLiteInterpreterHandleCreateInstance$androidApp.close();
                            Result.m12054constructorimpl(Unit.INSTANCE);
                            Result.Companion companion2 = Result.INSTANCE;
                            Intrinsics.checkNotNull(byteBuffer);
                            TFLiteModelHolderKt.zeroOut(byteBuffer);
                            Result.m12054constructorimpl(Unit.INSTANCE);
                            throw th;
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        AutoCloseableKt.closeFinally(sourceBuffered, th3);
                        throw th4;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                tFLiteModelHolder = (TFLiteModelHolder) this.L$9;
                mutex = (Mutex) this.L$8;
                objectRef2 = (Ref.ObjectRef) this.L$7;
                objectRef = (Ref.ObjectRef) this.L$6;
                booleanRef = (Ref.BooleanRef) this.L$5;
                tFLiteInterpreterHandleCreateInstance$androidApp = (TFLiteInterpreterHandle) this.L$4;
                byteBuffer = (ByteBuffer) this.L$3;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Throwable th5) {
                    th = th5;
                    if (!booleanRef.element) {
                        try {
                            Result.Companion companion3 = Result.INSTANCE;
                            tFLiteInterpreterHandleCreateInstance$androidApp.close();
                            Result.m12054constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th6) {
                            Result.Companion companion4 = Result.INSTANCE;
                            Result.m12054constructorimpl(ResultKt.createFailure(th6));
                        }
                        try {
                            Result.Companion companion5 = Result.INSTANCE;
                            Intrinsics.checkNotNull(byteBuffer);
                            TFLiteModelHolderKt.zeroOut(byteBuffer);
                            Result.m12054constructorimpl(Unit.INSTANCE);
                            throw th;
                        } catch (Throwable th7) {
                            Result.Companion companion6 = Result.INSTANCE;
                            Result.m12054constructorimpl(ResultKt.createFailure(th7));
                            throw th;
                        }
                    }
                    throw th;
                }
            }
            try {
                objectRef.element = tFLiteModelHolder.handle;
                objectRef2.element = tFLiteModelHolder.modelBuffer;
                tFLiteModelHolder.modelBuffer = byteBuffer;
                tFLiteModelHolder.handle = tFLiteInterpreterHandleCreateInstance$androidApp;
                booleanRef.element = true;
                tFLiteModelHolder.releaseLocked((TFLiteInterpreterHandle) objectRef.element, (ByteBuffer) objectRef2.element);
                Unit unit = Unit.INSTANCE;
                mutex.unlock(null);
                TFLiteModelHolder tFLiteModelHolder3 = this.this$0;
                try {
                    Result.Companion companion7 = Result.INSTANCE;
                    String string = Arrays.toString(tFLiteInterpreterHandleCreateInstance$androidApp.getInterpreter().getInputTensor(0).shape());
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    String string2 = Arrays.toString(tFLiteInterpreterHandleCreateInstance$androidApp.getInterpreter().getOutputTensor(0).shape());
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    ITracer.traceDebug$default(TracerKt.getTracerX(), tFLiteModelHolder3.logTag + ": TFLite interpreter loaded (backend: " + tFLiteInterpreterHandleCreateInstance$androidApp.getBackend() + ", input: " + string + ", output: " + string2 + ")", null, 2, null);
                    objM12054constructorimpl = Result.m12054constructorimpl(Unit.INSTANCE);
                } catch (Throwable th8) {
                    Result.Companion companion8 = Result.INSTANCE;
                    objM12054constructorimpl = Result.m12054constructorimpl(ResultKt.createFailure(th8));
                }
                TFLiteModelHolder tFLiteModelHolder4 = this.this$0;
                if (Result.m12057exceptionOrNullimpl(objM12054constructorimpl) != null) {
                    try {
                        Result.Companion companion9 = Result.INSTANCE;
                        ITracer.traceDebug$default(TracerKt.getTracerX(), tFLiteModelHolder4.logTag + ": TFLite interpreter loaded", null, 2, null);
                        Result.m12054constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th9) {
                        Result.Companion companion10 = Result.INSTANCE;
                        Result.m12054constructorimpl(ResultKt.createFailure(th9));
                    }
                }
                return Unit.INSTANCE;
            } catch (Throwable th10) {
                mutex.unlock(null);
                throw th10;
            }
        }
    }

    public final Object load(String str, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(str, this, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final void unload() {
        Object objM12054constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            TFLiteModelHolder tFLiteModelHolder = this;
            BuildersKt__Builders_concurrentKt.runBlockingK$default(null, new TFLiteModelHolder$unload$1$1(this, null), 1, null);
            objM12054constructorimpl = Result.m12054constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM12054constructorimpl = Result.m12054constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM12057exceptionOrNullimpl = Result.m12057exceptionOrNullimpl(objM12054constructorimpl);
        if (thM12057exceptionOrNullimpl != null) {
            TracerKt.getTracerX().traceError(this.logTag + ": failed to unload model", thM12057exceptionOrNullimpl);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void releaseLocked(TFLiteInterpreterHandle oldHandle, ByteBuffer oldBuffer) throws Throwable {
        if (oldHandle != null) {
            oldHandle.close();
        }
        if (oldBuffer != null) {
            TFLiteModelHolderKt.zeroOut(oldBuffer);
        }
    }
}
