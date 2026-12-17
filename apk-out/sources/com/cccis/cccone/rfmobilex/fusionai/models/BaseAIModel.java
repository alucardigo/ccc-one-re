package com.cccis.cccone.rfmobilex.fusionai.models;

import com.cccis.cccone.xrfmobile.core.exceptions.ExceptionUtilKt;
import com.cccis.cccone.xrfmobile.core.io.FileSystem_ExtKt;
import com.cccis.cccone.xrfmobile.core.tracing.ITracer;
import com.cccis.cccone.xrfmobile.core.tracing.Tracer;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import kotlin.ExceptionsKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.io.files.FileSystem;
import kotlinx.io.files.FileSystemJvmKt;
import kotlinx.io.files.Path;
import kotlinx.io.files.PathsJvmKt;
import kotlinx.io.files.PathsKt;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.mp.KoinPlatformTools;

/* JADX INFO: compiled from: BaseAIModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u00012\u00020\u0002B%\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u000e\u00100\u001a\u000201H\u0096@¢\u0006\u0002\u00102J\u0016\u00103\u001a\u0002012\u0006\u00104\u001a\u00020\u0004H\u0096@¢\u0006\u0002\u00105R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0017@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\u0014\u0010 \u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u001dR\u0014\u0010!\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u001dR\u0014\u0010\"\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\u001dR\u0016\u0010#\u001a\u0004\u0018\u00010$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0014\u0010'\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u000e\u0010*\u001a\u00020+X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010,\u001a\u0004\u0018\u00010\u00118VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u0013\"\u0004\b.\u0010\u0015R\u0010\u0010/\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00066"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/models/BaseAIModel;", "Lcom/cccis/cccone/rfmobilex/fusionai/models/IAIModel;", "Lorg/koin/core/component/KoinComponent;", "modelPath", "", "deleteEncryptedModel", "", "packageId", "<init>", "(Ljava/lang/String;ZLjava/lang/String;)V", "fusionAIModelLoader", "Lcom/cccis/cccone/rfmobilex/fusionai/models/FusionAIModelLoader;", "getFusionAIModelLoader", "()Lcom/cccis/cccone/rfmobilex/fusionai/models/FusionAIModelLoader;", "fusionAIModelLoader$delegate", "Lkotlin/Lazy;", "modelFilePath", "Lkotlinx/io/files/Path;", "getModelFilePath", "()Lkotlinx/io/files/Path;", "setModelFilePath", "(Lkotlinx/io/files/Path;)V", "value", "Lcom/cccis/cccone/rfmobilex/fusionai/models/AIModelState;", RemoteConfigConstants.ResponseFieldKey.STATE, "getState", "()Lcom/cccis/cccone/rfmobilex/fusionai/models/AIModelState;", "canLoadFromCache", "getCanLoadFromCache", "()Z", "deleteEncryptedModelFile", "getDeleteEncryptedModelFile", "isLoading", "isDownloaded", "isLoadedIntoMemory", "lastError", "", "getLastError", "()Ljava/lang/Throwable;", "modelPackageId", "getModelPackageId", "()Ljava/lang/String;", "downloadMutex", "Lkotlinx/coroutines/sync/Mutex;", "cachedModelPath", "getCachedModelPath", "setCachedModelPath", "_cachedModelPath", "download", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadModel", "modelDirectoryPath", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class BaseAIModel implements IAIModel, KoinComponent {
    private Path _cachedModelPath;
    private Path cachedModelPath;
    private final boolean deleteEncryptedModelFile;
    private final Mutex downloadMutex;

    /* JADX INFO: renamed from: fusionAIModelLoader$delegate, reason: from kotlin metadata */
    private final Lazy fusionAIModelLoader;
    private Path modelFilePath;
    private final String modelPackageId;
    private volatile AIModelState state;

    @Override // com.cccis.cccone.rfmobilex.fusionai.models.IAIModel
    public Object download(Continuation<? super Unit> continuation) {
        return download$suspendImpl(this, continuation);
    }

    @Override // com.cccis.cccone.rfmobilex.fusionai.models.IAIModel
    public Object loadModel(String str, Continuation<? super Unit> continuation) {
        return loadModel$suspendImpl(this, str, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BaseAIModel(String str, boolean z, String packageId) {
        Intrinsics.checkNotNullParameter(packageId, "packageId");
        final BaseAIModel baseAIModel = this;
        LazyThreadSafetyMode lazyThreadSafetyModeDefaultLazyMode = KoinPlatformTools.INSTANCE.defaultLazyMode();
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.fusionAIModelLoader = LazyKt.lazy(lazyThreadSafetyModeDefaultLazyMode, (Function0) new Function0<FusionAIModelLoader>() { // from class: com.cccis.cccone.rfmobilex.fusionai.models.BaseAIModel$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r3v2, types: [com.cccis.cccone.rfmobilex.fusionai.models.FusionAIModelLoader, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final FusionAIModelLoader invoke() {
                Scope rootScope;
                KoinComponent koinComponent = baseAIModel;
                Qualifier qualifier2 = qualifier;
                Function0<? extends ParametersHolder> function0 = objArr;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(FusionAIModelLoader.class), qualifier2, function0);
            }
        });
        this.modelFilePath = str != null ? PathsJvmKt.Path(str) : null;
        this.state = new AIModelState(false, false, false, null, 15, null);
        this.deleteEncryptedModelFile = z;
        this.modelPackageId = packageId;
        this.downloadMutex = MutexKt.Mutex$default(false, 1, null);
        Path Path = PathsKt.Path(getFusionAIModelLoader().getModelPackageService().ensureModelsRoot(), getModelPackageId() + ".download.bin");
        Path modelFilePath = getModelFilePath();
        this._cachedModelPath = modelFilePath == null ? Path : modelFilePath;
        ITracer.traceDebug$default(TracerKt.getTracerX(), "CachedModelPath: " + this._cachedModelPath + ", packageId: " + packageId, null, 2, null);
        if (FileSystemJvmKt.SystemFileSystem.exists(Path)) {
            this.state = AIModelState.copy$default(this.state, false, true, false, null, 13, null);
            return;
        }
        if (getModelFilePath() != null) {
            FileSystem fileSystem = FileSystemJvmKt.SystemFileSystem;
            Path modelFilePath2 = getModelFilePath();
            Intrinsics.checkNotNull(modelFilePath2);
            if (fileSystem.exists(modelFilePath2)) {
                this.state = AIModelState.copy$default(this.state, false, true, false, null, 13, null);
            }
        }
    }

    public /* synthetic */ BaseAIModel(String str, boolean z, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? false : z, str2);
    }

    @Override // org.koin.core.component.KoinComponent
    public /* bridge */ Koin getKoin() {
        return super.getKoin();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FusionAIModelLoader getFusionAIModelLoader() {
        return (FusionAIModelLoader) this.fusionAIModelLoader.getValue();
    }

    @Override // com.cccis.cccone.rfmobilex.fusionai.models.IAIModel
    public Path getModelFilePath() {
        return this.modelFilePath;
    }

    public void setModelFilePath(Path path) {
        this.modelFilePath = path;
    }

    public final AIModelState getState() {
        return this.state;
    }

    @Override // com.cccis.cccone.rfmobilex.fusionai.models.IAIModel
    public boolean getCanLoadFromCache() {
        return getFusionAIModelLoader().getKeyVaultService().readKey(getModelPackageId()) != null && isDownloaded();
    }

    @Override // com.cccis.cccone.rfmobilex.fusionai.models.IAIModel
    public boolean getDeleteEncryptedModelFile() {
        return this.deleteEncryptedModelFile;
    }

    @Override // com.cccis.cccone.rfmobilex.fusionai.models.IAIModel
    public boolean isLoading() {
        return this.state.isLoading();
    }

    @Override // com.cccis.cccone.rfmobilex.fusionai.models.IAIModel
    public boolean isDownloaded() {
        return this.state.isDownloaded();
    }

    @Override // com.cccis.cccone.rfmobilex.fusionai.models.IAIModel
    public boolean isLoadedIntoMemory() {
        return this.state.isLoadedIntoMemory();
    }

    @Override // com.cccis.cccone.rfmobilex.fusionai.models.IAIModel
    public Throwable getLastError() {
        return this.state.getLastError();
    }

    @Override // com.cccis.cccone.rfmobilex.fusionai.models.IAIModel
    public String getModelPackageId() {
        return this.modelPackageId;
    }

    @Override // com.cccis.cccone.rfmobilex.fusionai.models.IAIModel
    public void setCachedModelPath(Path path) {
        this.cachedModelPath = path;
    }

    @Override // com.cccis.cccone.rfmobilex.fusionai.models.IAIModel
    /* JADX INFO: renamed from: getCachedModelPath, reason: from getter */
    public Path get_cachedModelPath() {
        return this._cachedModelPath;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.fusionai.models.BaseAIModel$download$2, reason: invalid class name */
    /* JADX INFO: compiled from: BaseAIModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.fusionai.models.BaseAIModel$download$2", f = "BaseAIModel.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2}, l = {137, 79, 87}, m = "invokeSuspend", n = {"$this$withContext", "$this$withLock_u24default$iv", "$i$f$withLock", "$this$withContext", "$this$withLock_u24default$iv", "$i$f$withLock", "$i$a$-withLock$default-BaseAIModel$download$2$1", "$this$withContext", "$this$withLock_u24default$iv", "result", "$i$f$withLock", "$i$a$-withLock$default-BaseAIModel$download$2$1", "inMemory"}, nl = {138, 80, 88}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "I$0", "I$1", "L$0", "L$1", "L$3", "I$0", "I$1", "I$2"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int I$0;
        int I$1;
        int I$2;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = BaseAIModel.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:102:0x047a A[Catch: all -> 0x04f0, TRY_ENTER, TryCatch #6 {all -> 0x04f0, blocks: (B:36:0x01ae, B:38:0x01b4, B:102:0x047a, B:104:0x047e, B:110:0x04ea, B:111:0x04ef), top: B:129:0x01ae }] */
        /* JADX WARN: Code duplicated, block: B:104:0x047e A[Catch: all -> 0x04f0, TRY_LEAVE, TryCatch #6 {all -> 0x04f0, blocks: (B:36:0x01ae, B:38:0x01b4, B:102:0x047a, B:104:0x047e, B:110:0x04ea, B:111:0x04ef), top: B:129:0x01ae }] */
        /* JADX WARN: Code duplicated, block: B:110:0x04ea A[Catch: all -> 0x04f0, TRY_ENTER, TryCatch #6 {all -> 0x04f0, blocks: (B:36:0x01ae, B:38:0x01b4, B:102:0x047a, B:104:0x047e, B:110:0x04ea, B:111:0x04ef), top: B:129:0x01ae }] */
        /* JADX WARN: Code duplicated, block: B:139:0x02bd A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:38:0x01b4 A[Catch: all -> 0x04f0, TRY_LEAVE, TryCatch #6 {all -> 0x04f0, blocks: (B:36:0x01ae, B:38:0x01b4, B:102:0x047a, B:104:0x047e, B:110:0x04ea, B:111:0x04ef), top: B:129:0x01ae }] */
        /* JADX WARN: Code duplicated, block: B:44:0x021c  */
        /* JADX WARN: Code duplicated, block: B:74:0x038e  */
        /* JADX WARN: Code duplicated, block: B:75:0x0391  */
        /* JADX WARN: Code duplicated, block: B:78:0x03b8  */
        /* JADX WARN: Code duplicated, block: B:79:0x03ba  */
        /* JADX WARN: Code duplicated, block: B:88:0x03e2  */
        /* JADX WARN: Instruction removed from duplicated block: B:104:0x047e, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:38:0x01b4, please report this as an issue */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r13v1 */
        /* JADX WARN: Type inference failed for: r13v16, types: [com.cccis.cccone.rfmobilex.fusionai.models.BaseAIModel] */
        /* JADX WARN: Type inference failed for: r13v17, types: [com.cccis.cccone.rfmobilex.fusionai.models.BaseAIModel] */
        /* JADX WARN: Type inference failed for: r13v2, types: [com.cccis.cccone.rfmobilex.fusionai.models.BaseAIModel] */
        /* JADX WARN: Type inference failed for: r13v23 */
        /* JADX WARN: Type inference failed for: r13v24 */
        /* JADX WARN: Type inference failed for: r13v25 */
        /* JADX WARN: Type inference failed for: r13v26 */
        /* JADX WARN: Type inference failed for: r13v3 */
        /* JADX WARN: Type inference failed for: r13v9, types: [com.cccis.cccone.rfmobilex.fusionai.models.BaseAIModel, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r21v3 */
        /* JADX WARN: Type inference failed for: r21v4, types: [boolean] */
        /* JADX WARN: Type inference failed for: r21v5 */
        /* JADX WARN: Type inference failed for: r2v11, types: [java.lang.StringBuilder] */
        /* JADX WARN: Type inference failed for: r4v0 */
        /* JADX WARN: Type inference failed for: r4v1 */
        /* JADX WARN: Type inference failed for: r4v17 */
        /* JADX WARN: Type inference failed for: r4v19 */
        /* JADX WARN: Type inference failed for: r4v20, types: [com.cccis.cccone.rfmobilex.fusionai.models.BaseAIModel] */
        /* JADX WARN: Type inference failed for: r4v22 */
        /* JADX WARN: Type inference failed for: r4v23, types: [com.cccis.cccone.rfmobilex.fusionai.models.BaseAIModel] */
        /* JADX WARN: Type inference failed for: r4v27 */
        /* JADX WARN: Type inference failed for: r4v28 */
        /* JADX WARN: Type inference failed for: r4v29 */
        /* JADX WARN: Type inference failed for: r4v30 */
        /* JADX WARN: Type inference failed for: r7v13 */
        /* JADX WARN: Type inference failed for: r7v14, types: [boolean] */
        /* JADX WARN: Type inference failed for: r7v15 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Mutex mutex;
            ?? r13;
            Mutex mutex2;
            BaseAIModel baseAIModel;
            int i;
            Object objLoadModel$fusionai;
            int i2;
            int i3;
            AIModelLoadResult aIModelLoadResult;
            int i4;
            Throwable th;
            int i5;
            String modelDirectoryPath;
            Throwable th2;
            Throwable th3;
            int i6;
            ?? r14;
            ?? r4;
            ?? r21;
            ?? r7;
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i7 = this.label;
            ?? r5 = 3;
            try {
                try {
                    try {
                        if (i7 == 0) {
                            ResultKt.throwOnFailure(obj);
                            Mutex mutex3 = BaseAIModel.this.downloadMutex;
                            BaseAIModel baseAIModel2 = BaseAIModel.this;
                            this.L$0 = coroutineScope;
                            this.L$1 = mutex3;
                            this.L$2 = baseAIModel2;
                            this.I$0 = 0;
                            this.label = 1;
                            if (mutex3.lock(null, this) != coroutine_suspended) {
                                mutex2 = mutex3;
                                baseAIModel = baseAIModel2;
                                i = 0;
                            }
                            return coroutine_suspended;
                        }
                        if (i7 != 1) {
                            if (i7 != 2) {
                                if (i7 != 3) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                i5 = this.I$2;
                                aIModelLoadResult = (AIModelLoadResult) this.L$3;
                                BaseAIModel baseAIModel3 = (BaseAIModel) this.L$2;
                                mutex = (Mutex) this.L$1;
                                try {
                                    ResultKt.throwOnFailure(obj);
                                    i4 = 0;
                                    r5 = baseAIModel3;
                                    try {
                                        ITracer.traceDebug$default(TracerKt.getTracerX(), Reflection.getOrCreateKotlinClass(coroutineScope.getClass()).getSimpleName() + " [" + r5.getModelPackageId() + "].  Removing " + ((AIModelLoadResult.Success) aIModelLoadResult).getModelDirectoryPath(), null, 2, null);
                                        FileSystem_ExtKt.deleteRecursively(FileSystemJvmKt.SystemFileSystem, PathsJvmKt.Path(((AIModelLoadResult.Success) aIModelLoadResult).getModelDirectoryPath()), true);
                                        ITracer.traceDebug$default(TracerKt.getTracerX(), Reflection.getOrCreateKotlinClass(coroutineScope.getClass()).getSimpleName() + " [" + r5.getModelPackageId() + "].  Removed " + ((AIModelLoadResult.Success) aIModelLoadResult).getModelDirectoryPath(), null, 2, null);
                                        i6 = 1;
                                        r4 = r5;
                                    } catch (Throwable th4) {
                                        if (ExceptionUtilKt.isCancellationError(th4)) {
                                            throw th4;
                                        }
                                        throw th4;
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    i4 = 0;
                                    r5 = baseAIModel3;
                                    try {
                                        if (!ExceptionUtilKt.isCancellationError(th)) {
                                            throw th;
                                        }
                                        try {
                                            th3 = th;
                                            try {
                                                ((BaseAIModel) r5).state = AIModelState.copy$default(r5.getState(), false, false, false, th, 7, null);
                                                TracerKt.getTracerX().traceError(Reflection.getOrCreateKotlinClass(coroutineScope.getClass()).getSimpleName() + ": loadModel failed", th3);
                                                try {
                                                    ITracer.traceDebug$default(TracerKt.getTracerX(), Reflection.getOrCreateKotlinClass(coroutineScope.getClass()).getSimpleName() + " [" + r5.getModelPackageId() + "].  Removing " + ((AIModelLoadResult.Success) aIModelLoadResult).getModelDirectoryPath(), null, 2, null);
                                                    FileSystem_ExtKt.deleteRecursively(FileSystemJvmKt.SystemFileSystem, PathsJvmKt.Path(((AIModelLoadResult.Success) aIModelLoadResult).getModelDirectoryPath()), true);
                                                    ITracer.traceDebug$default(TracerKt.getTracerX(), Reflection.getOrCreateKotlinClass(coroutineScope.getClass()).getSimpleName() + " [" + r5.getModelPackageId() + "].  Removed " + ((AIModelLoadResult.Success) aIModelLoadResult).getModelDirectoryPath(), null, 2, null);
                                                } catch (Throwable th6) {
                                                    if (ExceptionUtilKt.isCancellationError(th6)) {
                                                        throw th6;
                                                    }
                                                    ExceptionsKt.addSuppressed(th3, th6);
                                                }
                                                i6 = i5;
                                                r4 = r5;
                                            } catch (Throwable th7) {
                                                th = th7;
                                                th2 = th;
                                                ITracer.traceDebug$default(TracerKt.getTracerX(), Reflection.getOrCreateKotlinClass(coroutineScope.getClass()).getSimpleName() + " [" + r5.getModelPackageId() + "].  Removing " + ((AIModelLoadResult.Success) aIModelLoadResult).getModelDirectoryPath(), null, 2, null);
                                                FileSystem_ExtKt.deleteRecursively(FileSystemJvmKt.SystemFileSystem, PathsJvmKt.Path(((AIModelLoadResult.Success) aIModelLoadResult).getModelDirectoryPath()), true);
                                                ITracer.traceDebug$default(TracerKt.getTracerX(), Reflection.getOrCreateKotlinClass(coroutineScope.getClass()).getSimpleName() + " [" + r5.getModelPackageId() + "].  Removed " + ((AIModelLoadResult.Success) aIModelLoadResult).getModelDirectoryPath(), null, 2, null);
                                                throw th2;
                                            }
                                        } catch (Throwable th8) {
                                            th = th8;
                                            th3 = th;
                                        }
                                    } catch (Throwable th9) {
                                        th2 = th9;
                                        th3 = null;
                                    }
                                    try {
                                        ITracer.traceDebug$default(TracerKt.getTracerX(), Reflection.getOrCreateKotlinClass(coroutineScope.getClass()).getSimpleName() + " [" + r5.getModelPackageId() + "].  Removing " + ((AIModelLoadResult.Success) aIModelLoadResult).getModelDirectoryPath(), null, 2, null);
                                        FileSystem_ExtKt.deleteRecursively(FileSystemJvmKt.SystemFileSystem, PathsJvmKt.Path(((AIModelLoadResult.Success) aIModelLoadResult).getModelDirectoryPath()), true);
                                        ITracer.traceDebug$default(TracerKt.getTracerX(), Reflection.getOrCreateKotlinClass(coroutineScope.getClass()).getSimpleName() + " [" + r5.getModelPackageId() + "].  Removed " + ((AIModelLoadResult.Success) aIModelLoadResult).getModelDirectoryPath(), null, 2, null);
                                        throw th2;
                                    } catch (Throwable th10) {
                                        if (ExceptionUtilKt.isCancellationError(th10) || th3 == null) {
                                            throw th10;
                                        }
                                        ExceptionsKt.addSuppressed(th3, th10);
                                        throw th2;
                                    }
                                }
                                r13 = r4;
                                mutex2 = mutex;
                                AIModelState state = r13.getState();
                                if (i6 != 0) {
                                    r21 = 1;
                                } else {
                                    r21 = i4;
                                }
                                ((BaseAIModel) r13).state = AIModelState.copy$default(state, false, false, r21, null, 11, null);
                                Tracer tracerX = TracerKt.getTracerX();
                                String simpleName = Reflection.getOrCreateKotlinClass(coroutineScope.getClass()).getSimpleName();
                                if (i6 != 0) {
                                    r7 = 1;
                                } else {
                                    r7 = i4;
                                }
                                ITracer.traceDebug$default(tracerX, simpleName + ": model load complete [inMemory=" + r7 + "]", null, 2, null);
                                r14 = r13;
                                ((BaseAIModel) r14).state = AIModelState.copy$default(r14.getState(), false, false, false, null, 14, null);
                                Unit unit = Unit.INSTANCE;
                                mutex2.unlock(null);
                                return Unit.INSTANCE;
                            }
                            int i8 = this.I$1;
                            i = this.I$0;
                            BaseAIModel baseAIModel4 = (BaseAIModel) this.L$2;
                            mutex2 = (Mutex) this.L$1;
                            ResultKt.throwOnFailure(obj);
                            i2 = i8;
                            objLoadModel$fusionai = obj;
                            r13 = baseAIModel4;
                            i3 = i;
                            mutex = mutex2;
                            try {
                                aIModelLoadResult = (AIModelLoadResult) objLoadModel$fusionai;
                                if (aIModelLoadResult instanceof AIModelLoadResult.Success) {
                                    ITracer.traceDebug$default(TracerKt.getTracerX(), Reflection.getOrCreateKotlinClass(coroutineScope.getClass()).getSimpleName() + " [" + r13.getModelPackageId() + "]: loaded successfully", null, 2, null);
                                    ((BaseAIModel) r13).state = AIModelState.copy$default(r13.getState(), false, true, false, null, 13, null);
                                    try {
                                        modelDirectoryPath = ((AIModelLoadResult.Success) aIModelLoadResult).getModelDirectoryPath();
                                        this.L$0 = coroutineScope;
                                        this.L$1 = mutex;
                                        this.L$2 = r13;
                                        this.L$3 = aIModelLoadResult;
                                        this.I$0 = i3;
                                        this.I$1 = i2;
                                        i4 = 0;
                                        try {
                                            this.I$2 = 0;
                                            this.label = 3;
                                            if (r13.loadModel(modelDirectoryPath, this) != coroutine_suspended) {
                                                r5 = r13;
                                                ITracer.traceDebug$default(TracerKt.getTracerX(), Reflection.getOrCreateKotlinClass(coroutineScope.getClass()).getSimpleName() + " [" + r5.getModelPackageId() + "].  Removing " + ((AIModelLoadResult.Success) aIModelLoadResult).getModelDirectoryPath(), null, 2, null);
                                                FileSystem_ExtKt.deleteRecursively(FileSystemJvmKt.SystemFileSystem, PathsJvmKt.Path(((AIModelLoadResult.Success) aIModelLoadResult).getModelDirectoryPath()), true);
                                                ITracer.traceDebug$default(TracerKt.getTracerX(), Reflection.getOrCreateKotlinClass(coroutineScope.getClass()).getSimpleName() + " [" + r5.getModelPackageId() + "].  Removed " + ((AIModelLoadResult.Success) aIModelLoadResult).getModelDirectoryPath(), null, 2, null);
                                                i6 = 1;
                                                r4 = r5;
                                                r13 = r4;
                                                mutex2 = mutex;
                                                AIModelState state2 = r13.getState();
                                                if (i6 != 0) {
                                                    r21 = 1;
                                                } else {
                                                    r21 = i4;
                                                }
                                                ((BaseAIModel) r13).state = AIModelState.copy$default(state2, false, false, r21, null, 11, null);
                                                Tracer tracerX2 = TracerKt.getTracerX();
                                                String simpleName2 = Reflection.getOrCreateKotlinClass(coroutineScope.getClass()).getSimpleName();
                                                if (i6 != 0) {
                                                    r7 = 1;
                                                } else {
                                                    r7 = i4;
                                                }
                                                ITracer.traceDebug$default(tracerX2, simpleName2 + ": model load complete [inMemory=" + r7 + "]", null, 2, null);
                                                r14 = r13;
                                            }
                                            return coroutine_suspended;
                                        } catch (Throwable th11) {
                                            th = th11;
                                            th = th;
                                            r5 = r13;
                                            i5 = i4;
                                            if (!ExceptionUtilKt.isCancellationError(th)) {
                                                throw th;
                                            }
                                            th3 = th;
                                            ((BaseAIModel) r5).state = AIModelState.copy$default(r5.getState(), false, false, false, th, 7, null);
                                            TracerKt.getTracerX().traceError(Reflection.getOrCreateKotlinClass(coroutineScope.getClass()).getSimpleName() + ": loadModel failed", th3);
                                            ITracer.traceDebug$default(TracerKt.getTracerX(), Reflection.getOrCreateKotlinClass(coroutineScope.getClass()).getSimpleName() + " [" + r5.getModelPackageId() + "].  Removing " + ((AIModelLoadResult.Success) aIModelLoadResult).getModelDirectoryPath(), null, 2, null);
                                            FileSystem_ExtKt.deleteRecursively(FileSystemJvmKt.SystemFileSystem, PathsJvmKt.Path(((AIModelLoadResult.Success) aIModelLoadResult).getModelDirectoryPath()), true);
                                            ITracer.traceDebug$default(TracerKt.getTracerX(), Reflection.getOrCreateKotlinClass(coroutineScope.getClass()).getSimpleName() + " [" + r5.getModelPackageId() + "].  Removed " + ((AIModelLoadResult.Success) aIModelLoadResult).getModelDirectoryPath(), null, 2, null);
                                            i6 = i5;
                                            r4 = r5;
                                            ITracer.traceDebug$default(TracerKt.getTracerX(), Reflection.getOrCreateKotlinClass(coroutineScope.getClass()).getSimpleName() + " [" + r5.getModelPackageId() + "].  Removing " + ((AIModelLoadResult.Success) aIModelLoadResult).getModelDirectoryPath(), null, 2, null);
                                            FileSystem_ExtKt.deleteRecursively(FileSystemJvmKt.SystemFileSystem, PathsJvmKt.Path(((AIModelLoadResult.Success) aIModelLoadResult).getModelDirectoryPath()), true);
                                            ITracer.traceDebug$default(TracerKt.getTracerX(), Reflection.getOrCreateKotlinClass(coroutineScope.getClass()).getSimpleName() + " [" + r5.getModelPackageId() + "].  Removed " + ((AIModelLoadResult.Success) aIModelLoadResult).getModelDirectoryPath(), null, 2, null);
                                            throw th2;
                                        }
                                    } catch (Throwable th12) {
                                        th = th12;
                                        i4 = 0;
                                    }
                                } else {
                                    if (aIModelLoadResult instanceof AIModelLoadResult.Failure) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    ITracer.traceDebug$default(TracerKt.getTracerX(), Reflection.getOrCreateKotlinClass(coroutineScope.getClass()).getSimpleName() + " [" + r13.getModelPackageId() + "]: loading failed.  ex: " + ((AIModelLoadResult.Failure) aIModelLoadResult).getError(), null, 2, null);
                                    ((BaseAIModel) r13).state = AIModelState.copy$default(r13.getState(), false, false, false, ((AIModelLoadResult.Failure) aIModelLoadResult).getError(), 7, null);
                                    mutex2 = mutex;
                                    r14 = r13;
                                }
                                ((BaseAIModel) r14).state = AIModelState.copy$default(r14.getState(), false, false, false, null, 14, null);
                                Unit unit2 = Unit.INSTANCE;
                                mutex2.unlock(null);
                                return Unit.INSTANCE;
                            } catch (Throwable th13) {
                                th = th13;
                                ((BaseAIModel) r13).state = AIModelState.copy$default(r13.getState(), false, false, false, null, 14, null);
                                throw th;
                            }
                        }
                        int i9 = this.I$0;
                        BaseAIModel baseAIModel5 = (BaseAIModel) this.L$2;
                        Mutex mutex4 = (Mutex) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        mutex2 = mutex4;
                        baseAIModel = baseAIModel5;
                        i = i9;
                        ITracer.traceDebug$default(TracerKt.getTracerX(), baseAIModel.getModelPackageId() + " State: downloaded = " + baseAIModel.getState().isDownloaded() + ",isLoadedIntoMemory =  " + baseAIModel.getState().isLoadedIntoMemory(), null, 2, null);
                        if (baseAIModel.getState().isLoadedIntoMemory()) {
                            ITracer.traceDebug$default(TracerKt.getTracerX(), Reflection.getOrCreateKotlinClass(coroutineScope.getClass()).getSimpleName() + " [" + baseAIModel.getModelPackageId() + "]: already loaded in memory, skipping", null, 2, null);
                        } else {
                            if (!baseAIModel.getState().isLoading()) {
                                baseAIModel.state = AIModelState.copy$default(baseAIModel.getState(), true, false, false, null, 6, null);
                                ITracer.traceDebug$default(TracerKt.getTracerX(), Reflection.getOrCreateKotlinClass(coroutineScope.getClass()).getSimpleName() + " [" + baseAIModel.getModelPackageId() + "]: loading starting", null, 2, null);
                                FusionAIModelLoader fusionAIModelLoader = baseAIModel.getFusionAIModelLoader();
                                String modelPackageId = baseAIModel.getModelPackageId();
                                Path modelFilePath = baseAIModel.getModelFilePath();
                                boolean deleteEncryptedModelFile = baseAIModel.getDeleteEncryptedModelFile();
                                this.L$0 = coroutineScope;
                                this.L$1 = mutex2;
                                this.L$2 = baseAIModel;
                                this.I$0 = i;
                                this.I$1 = 0;
                                this.label = 2;
                                objLoadModel$fusionai = fusionAIModelLoader.loadModel$fusionai(modelPackageId, modelFilePath, deleteEncryptedModelFile, this);
                                if (objLoadModel$fusionai != coroutine_suspended) {
                                    i2 = 0;
                                    r13 = baseAIModel;
                                    i3 = i;
                                    mutex = mutex2;
                                    aIModelLoadResult = (AIModelLoadResult) objLoadModel$fusionai;
                                    if (aIModelLoadResult instanceof AIModelLoadResult.Success) {
                                        ITracer.traceDebug$default(TracerKt.getTracerX(), Reflection.getOrCreateKotlinClass(coroutineScope.getClass()).getSimpleName() + " [" + r13.getModelPackageId() + "]: loaded successfully", null, 2, null);
                                        ((BaseAIModel) r13).state = AIModelState.copy$default(r13.getState(), false, true, false, null, 13, null);
                                        modelDirectoryPath = ((AIModelLoadResult.Success) aIModelLoadResult).getModelDirectoryPath();
                                        this.L$0 = coroutineScope;
                                        this.L$1 = mutex;
                                        this.L$2 = r13;
                                        this.L$3 = aIModelLoadResult;
                                        this.I$0 = i3;
                                        this.I$1 = i2;
                                        i4 = 0;
                                        this.I$2 = 0;
                                        this.label = 3;
                                        if (r13.loadModel(modelDirectoryPath, this) != coroutine_suspended) {
                                            r5 = r13;
                                            ITracer.traceDebug$default(TracerKt.getTracerX(), Reflection.getOrCreateKotlinClass(coroutineScope.getClass()).getSimpleName() + " [" + r5.getModelPackageId() + "].  Removing " + ((AIModelLoadResult.Success) aIModelLoadResult).getModelDirectoryPath(), null, 2, null);
                                            FileSystem_ExtKt.deleteRecursively(FileSystemJvmKt.SystemFileSystem, PathsJvmKt.Path(((AIModelLoadResult.Success) aIModelLoadResult).getModelDirectoryPath()), true);
                                            ITracer.traceDebug$default(TracerKt.getTracerX(), Reflection.getOrCreateKotlinClass(coroutineScope.getClass()).getSimpleName() + " [" + r5.getModelPackageId() + "].  Removed " + ((AIModelLoadResult.Success) aIModelLoadResult).getModelDirectoryPath(), null, 2, null);
                                            i6 = 1;
                                            r4 = r5;
                                            r13 = r4;
                                            mutex2 = mutex;
                                            AIModelState state3 = r13.getState();
                                            if (i6 != 0) {
                                                r21 = 1;
                                            } else {
                                                r21 = i4;
                                            }
                                            ((BaseAIModel) r13).state = AIModelState.copy$default(state3, false, false, r21, null, 11, null);
                                            Tracer tracerX3 = TracerKt.getTracerX();
                                            String simpleName3 = Reflection.getOrCreateKotlinClass(coroutineScope.getClass()).getSimpleName();
                                            if (i6 != 0) {
                                                r7 = 1;
                                            } else {
                                                r7 = i4;
                                            }
                                            ITracer.traceDebug$default(tracerX3, simpleName3 + ": model load complete [inMemory=" + r7 + "]", null, 2, null);
                                            r14 = r13;
                                        }
                                    } else {
                                        if (aIModelLoadResult instanceof AIModelLoadResult.Failure) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        ITracer.traceDebug$default(TracerKt.getTracerX(), Reflection.getOrCreateKotlinClass(coroutineScope.getClass()).getSimpleName() + " [" + r13.getModelPackageId() + "]: loading failed.  ex: " + ((AIModelLoadResult.Failure) aIModelLoadResult).getError(), null, 2, null);
                                        ((BaseAIModel) r13).state = AIModelState.copy$default(r13.getState(), false, false, false, ((AIModelLoadResult.Failure) aIModelLoadResult).getError(), 7, null);
                                        mutex2 = mutex;
                                        r14 = r13;
                                    }
                                    ((BaseAIModel) r14).state = AIModelState.copy$default(r14.getState(), false, false, false, null, 14, null);
                                }
                                return coroutine_suspended;
                            }
                            ITracer.traceDebug$default(TracerKt.getTracerX(), Reflection.getOrCreateKotlinClass(coroutineScope.getClass()).getSimpleName() + " [" + baseAIModel.getModelPackageId() + "]: is loading, skipping", null, 2, null);
                        }
                        Unit unit3 = Unit.INSTANCE;
                        mutex2.unlock(null);
                        return Unit.INSTANCE;
                    } catch (Throwable th14) {
                        mutex2.unlock(null);
                        throw th14;
                    }
                } catch (Throwable th15) {
                    th = th15;
                    r13 = r5;
                    ((BaseAIModel) r13).state = AIModelState.copy$default(r13.getState(), false, false, false, null, 14, null);
                    throw th;
                }
            } catch (Throwable th16) {
                th = th16;
                ((BaseAIModel) r13).state = AIModelState.copy$default(r13.getState(), false, false, false, null, 14, null);
                throw th;
            }
        }
    }

    static /* synthetic */ Object download$suspendImpl(BaseAIModel baseAIModel, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), baseAIModel.new AnonymousClass2(null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    static /* synthetic */ Object loadModel$suspendImpl(BaseAIModel baseAIModel, String str, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }
}
