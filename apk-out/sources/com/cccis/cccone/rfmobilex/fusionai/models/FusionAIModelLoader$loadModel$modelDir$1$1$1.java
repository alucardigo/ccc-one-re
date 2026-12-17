package com.cccis.cccone.rfmobilex.fusionai.models;

import com.cccis.cccone.xrfmobile.core.exceptions.ExceptionUtilKt;
import com.cccis.cccone.xrfmobile.core.tracing.ITracer;
import com.cccis.cccone.xrfmobile.core.tracing.Tracer;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.io.files.FileSystem;
import kotlinx.io.files.FileSystemJvmKt;
import kotlinx.io.files.Path;

/* JADX INFO: compiled from: FusionAIModelLoader.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.rfmobilex.fusionai.models.FusionAIModelLoader$loadModel$modelDir$1$1$1", f = "FusionAIModelLoader.kt", i = {0}, l = {260}, m = "invokeSuspend", n = {"$this$withContext"}, nl = {261}, s = {"L$0"}, v = 2)
final class FusionAIModelLoader$loadModel$modelDir$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Path $dir;
    final /* synthetic */ Path $outputFile;
    final /* synthetic */ String $outputFileExt;
    final /* synthetic */ String $packageId;
    final /* synthetic */ FusionAIModelLoader $this_runCatching;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FusionAIModelLoader$loadModel$modelDir$1$1$1(Path path, FusionAIModelLoader fusionAIModelLoader, String str, Path path2, String str2, Continuation<? super FusionAIModelLoader$loadModel$modelDir$1$1$1> continuation) {
        super(2, continuation);
        this.$dir = path;
        this.$this_runCatching = fusionAIModelLoader;
        this.$outputFileExt = str;
        this.$outputFile = path2;
        this.$packageId = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FusionAIModelLoader$loadModel$modelDir$1$1$1 fusionAIModelLoader$loadModel$modelDir$1$1$1 = new FusionAIModelLoader$loadModel$modelDir$1$1$1(this.$dir, this.$this_runCatching, this.$outputFileExt, this.$outputFile, this.$packageId, continuation);
        fusionAIModelLoader$loadModel$modelDir$1$1$1.L$0 = obj;
        return fusionAIModelLoader$loadModel$modelDir$1$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FusionAIModelLoader$loadModel$modelDir$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00f6 A[Catch: all -> 0x0101, TryCatch #0 {all -> 0x0101, blocks: (B:29:0x00ec, B:31:0x00f6, B:32:0x00fb), top: B:48:0x00ec }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.StringBuilder] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Path path;
        String sb = "Zip extraction failed for package ";
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            try {
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        if (FileSystemJvmKt.SystemFileSystem.exists(this.$dir)) {
                            this.$this_runCatching.deleteRecursive(this.$dir);
                        }
                        FileSystem.createDirectories$default(FileSystemJvmKt.SystemFileSystem, this.$dir, false, 2, null);
                        ITracer.traceDebug$default(TracerKt.getTracerX(), "File Extension of model is " + this.$outputFileExt, null, 2, null);
                        String lowerCase = this.$outputFileExt.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        if (Intrinsics.areEqual(lowerCase, "zip")) {
                            ITracer.traceDebug$default(TracerKt.getTracerX(), "Extracting Zip model...", null, 2, null);
                            this.L$0 = coroutineScope;
                            this.label = 1;
                            if (this.$this_runCatching.zipExtractor.extract(this.$outputFile, this.$dir, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            ITracer.traceDebug$default(TracerKt.getTracerX(), "Model is not a zip file", null, 2, null);
                        }
                        ITracer.traceDebug$default(TracerKt.getTracerX(), "Deleting zipped model file.  " + this.$outputFile, null, 2, null);
                        path = this.$outputFile;
                        Result.Companion companion = Result.INSTANCE;
                        if (FileSystemJvmKt.SystemFileSystem.exists(path)) {
                            FileSystemJvmKt.SystemFileSystem.delete(path, false);
                        }
                        Result.m12054constructorimpl(Unit.INSTANCE);
                        return Unit.INSTANCE;
                    }
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    Result.Companion companion2 = Result.INSTANCE;
                    if (FileSystemJvmKt.SystemFileSystem.exists(path)) {
                        FileSystemJvmKt.SystemFileSystem.delete(path, false);
                    }
                    Result.m12054constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion3 = Result.INSTANCE;
                    Result.m12054constructorimpl(ResultKt.createFailure(th));
                }
                Tracer tracerX = TracerKt.getTracerX();
                String str = this.$packageId;
                sb = new StringBuilder("FusionAIModelLoader: unzip completed for packageId: ");
                sb.append(str);
                tracerX.traceDebug(sb.toString(), "FusionAIModelLoader");
                ITracer.traceDebug$default(TracerKt.getTracerX(), "Deleting zipped model file.  " + this.$outputFile, null, 2, null);
                path = this.$outputFile;
                return Unit.INSTANCE;
            } catch (Throwable th2) {
                if (ExceptionUtilKt.isCancellationError(th2)) {
                    throw th2;
                }
                throw new FusionAIModelLoadError.ZipExtractionFailed(sb + this.$packageId, th2);
            }
        } catch (Throwable th3) {
            ITracer.traceDebug$default(TracerKt.getTracerX(), "Deleting zipped model file.  " + this.$outputFile, null, 2, null);
            Path path2 = this.$outputFile;
            try {
                Result.Companion companion4 = Result.INSTANCE;
                if (FileSystemJvmKt.SystemFileSystem.exists(path2)) {
                    FileSystemJvmKt.SystemFileSystem.delete(path2, false);
                }
                Result.m12054constructorimpl(Unit.INSTANCE);
            } catch (Throwable th4) {
                Result.Companion companion5 = Result.INSTANCE;
                Result.m12054constructorimpl(ResultKt.createFailure(th4));
            }
            throw th3;
        }
    }
}
