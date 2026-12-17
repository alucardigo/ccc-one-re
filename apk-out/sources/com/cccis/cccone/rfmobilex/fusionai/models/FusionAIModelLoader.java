package com.cccis.cccone.rfmobilex.fusionai.models;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.cccis.cccone.xrfmobile.core.analytics.IAnalyticsService;
import com.cccis.cccone.xrfmobile.core.io.FileSystemCache;
import com.cccis.cccone.xrfmobile.core.io.IFileSystemCache;
import com.cccis.cccone.xrfmobile.core.io.IFileSystemPaths;
import com.cccis.cccone.xrfmobile.core.io.IZipExtractor;
import com.cccis.cccone.xrfmobile.core.tracing.ITracer;
import com.cccis.cccone.xrfmobile.core.tracing.Tracer;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.cccis.cccone.xrfmobile.services.aiModelPackage.IModelPackageService;
import com.cccis.cccone.xrfmobile.services.aiModelPackage.ModelPackageAttachmentResponse;
import com.cccis.cccone.xrfmobile.services.keyVault.IKeyVaultService;
import external.sdk.pendo.io.mozilla.javascript.Token;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.io.CoreKt;
import kotlinx.io.Sink;
import kotlinx.io.SourcesKt;
import kotlinx.io.files.FileMetadata;
import kotlinx.io.files.FileSystem;
import kotlinx.io.files.FileSystemJvmKt;
import kotlinx.io.files.Path;
import kotlinx.io.files.PathsKt;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: FusionAIModelLoader.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0012\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010$\u001a\u00020%H\u0086@¢\u0006\u0002\u0010&J\u000e\u0010'\u001a\u00020%H\u0086@¢\u0006\u0002\u0010&J.\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u00162\n\b\u0002\u0010+\u001a\u0004\u0018\u00010,2\b\b\u0002\u0010-\u001a\u00020\u001fH\u0080@¢\u0006\u0004\b.\u0010/J(\u00100\u001a\u00020%2\u0006\u00101\u001a\u00020,2\u0006\u00102\u001a\u00020,2\b\b\u0002\u00103\u001a\u00020\u001fH\u0082@¢\u0006\u0002\u00104J\u0010\u00105\u001a\u00020%2\u0006\u00106\u001a\u00020,H\u0002J4\u00107\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010,\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0016082\u0006\u0010*\u001a\u00020\u00162\b\b\u0002\u00109\u001a\u00020\u001fH\u0082@¢\u0006\u0002\u0010:J\u0016\u0010;\u001a\u00020\u00172\u0006\u0010*\u001a\u00020\u0016H\u0082@¢\u0006\u0002\u0010<J(\u0010=\u001a\u00020,2\u0006\u0010>\u001a\u00020,2\u0006\u0010*\u001a\u00020\u00162\u0006\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020\u0016H\u0002J\u0010\u0010B\u001a\u00020\u001f2\u0006\u00106\u001a\u00020,H\u0002J\u0010\u0010C\u001a\u00020%2\u0006\u00106\u001a\u00020,H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0006\u001a\u00020\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u001e\u001a\u00020\u001f8F¢\u0006\u0006\u001a\u0004\b \u0010!R\u0011\u0010\"\u001a\u00020\u001f8F¢\u0006\u0006\u001a\u0004\b#\u0010!¨\u0006D"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/models/FusionAIModelLoader;", "Lorg/koin/core/component/KoinComponent;", "zipExtractor", "Lcom/cccis/cccone/xrfmobile/core/io/IZipExtractor;", "modelPackageService", "Lcom/cccis/cccone/xrfmobile/services/aiModelPackage/IModelPackageService;", "keyVaultService", "Lcom/cccis/cccone/xrfmobile/services/keyVault/IKeyVaultService;", "fileSystemPaths", "Lcom/cccis/cccone/xrfmobile/core/io/IFileSystemPaths;", "<init>", "(Lcom/cccis/cccone/xrfmobile/core/io/IZipExtractor;Lcom/cccis/cccone/xrfmobile/services/aiModelPackage/IModelPackageService;Lcom/cccis/cccone/xrfmobile/services/keyVault/IKeyVaultService;Lcom/cccis/cccone/xrfmobile/core/io/IFileSystemPaths;)V", "getModelPackageService$fusionai", "()Lcom/cccis/cccone/xrfmobile/services/aiModelPackage/IModelPackageService;", "getKeyVaultService$fusionai", "()Lcom/cccis/cccone/xrfmobile/services/keyVault/IKeyVaultService;", "fileSystemCache", "Lcom/cccis/cccone/xrfmobile/core/io/IFileSystemCache;", "analyticsService", "Lcom/cccis/cccone/xrfmobile/core/analytics/IAnalyticsService;", "packageLoadMutexes", "", "", "Lkotlinx/coroutines/sync/Mutex;", "packageLoadMutexesGuard", "models", "", "Lcom/cccis/cccone/rfmobilex/fusionai/models/IAIModel;", "getModels", "()Ljava/util/List;", "allModelsDownloaded", "", "getAllModelsDownloaded", "()Z", "allModelsLoaded", "getAllModelsLoaded", "loadCachedModels", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "downloadPendingModels", "loadModel", "Lcom/cccis/cccone/rfmobilex/fusionai/models/AIModelLoadResult;", "packageId", "localFilePath", "Lkotlinx/io/files/Path;", "deleteLocalFileAfterDecrypt", "loadModel$fusionai", "(Ljava/lang/String;Lkotlinx/io/files/Path;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cacheLocalModel", "localModel", "outputPath", "overwrite", "(Lkotlinx/io/files/Path;Lkotlinx/io/files/Path;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "invalidateCachedModel", "path", "downloadModel", "Lkotlin/Triple;", "skipDownload", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "packageLoadMutexFor", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "writeToTemp", "modelsRoot", "bytes", "", "ext", "isDirectoryNonEmpty", "deleteRecursive", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FusionAIModelLoader implements KoinComponent {
    private final IAnalyticsService analyticsService;
    private final IFileSystemCache fileSystemCache;
    private final IKeyVaultService keyVaultService;
    private final IModelPackageService modelPackageService;
    private final Map<String, Mutex> packageLoadMutexes;
    private final Mutex packageLoadMutexesGuard;
    private final IZipExtractor zipExtractor;

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.fusionai.models.FusionAIModelLoader$downloadModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: FusionAIModelLoader.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.fusionai.models.FusionAIModelLoader", f = "FusionAIModelLoader.kt", i = {0, 0, 1, 1, 1}, l = {349, 351}, m = "downloadModel", n = {"packageId", "skipDownload", "packageId", "response", "skipDownload"}, nl = {350, 356}, s = {"L$0", "Z$0", "L$0", "L$1", "Z$0"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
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
            return FusionAIModelLoader.this.downloadModel(null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.fusionai.models.FusionAIModelLoader$downloadPendingModels$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FusionAIModelLoader.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.fusionai.models.FusionAIModelLoader", f = "FusionAIModelLoader.kt", i = {0, 0}, l = {136}, m = "downloadPendingModels", n = {"all", "pending"}, nl = {Token.WITHEXPR}, s = {"L$0", "L$1"}, v = 2)
    static final class C08541 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C08541(Continuation<? super C08541> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FusionAIModelLoader.this.downloadPendingModels(this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.fusionai.models.FusionAIModelLoader$loadCachedModels$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FusionAIModelLoader.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.fusionai.models.FusionAIModelLoader", f = "FusionAIModelLoader.kt", i = {0, 0, 0, 0, 0, 0}, l = {100}, m = "loadCachedModels", n = {"failedTasks", "$this$forEach$iv", "element$iv", "it", "$i$f$forEach", "$i$a$-forEach-FusionAIModelLoader$loadCachedModels$2"}, nl = {101}, s = {"L$0", "L$1", "L$3", "L$4", "I$0", "I$1"}, v = 2)
    static final class C08551 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C08551(Continuation<? super C08551> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FusionAIModelLoader.this.loadCachedModels(this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.fusionai.models.FusionAIModelLoader$packageLoadMutexFor$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FusionAIModelLoader.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.fusionai.models.FusionAIModelLoader", f = "FusionAIModelLoader.kt", i = {0, 0, 0}, l = {TypedValues.CycleType.TYPE_VISIBILITY}, m = "packageLoadMutexFor", n = {"packageId", "$this$withLock_u24default$iv", "$i$f$withLock"}, nl = {TypedValues.CycleType.TYPE_ALPHA}, s = {"L$0", "L$1", "I$0"}, v = 2)
    static final class C08561 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C08561(Continuation<? super C08561> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FusionAIModelLoader.this.packageLoadMutexFor(null, this);
        }
    }

    public FusionAIModelLoader(IZipExtractor zipExtractor, IModelPackageService modelPackageService, IKeyVaultService keyVaultService, IFileSystemPaths fileSystemPaths) {
        Scope rootScope;
        Intrinsics.checkNotNullParameter(zipExtractor, "zipExtractor");
        Intrinsics.checkNotNullParameter(modelPackageService, "modelPackageService");
        Intrinsics.checkNotNullParameter(keyVaultService, "keyVaultService");
        Intrinsics.checkNotNullParameter(fileSystemPaths, "fileSystemPaths");
        this.zipExtractor = zipExtractor;
        this.modelPackageService = modelPackageService;
        this.keyVaultService = keyVaultService;
        FileSystemCache fileSystemCache = new FileSystemCache();
        fileSystemCache.configure(fileSystemPaths.getPrivateCacheDirectory(), "aiModelPackages");
        this.fileSystemCache = fileSystemCache;
        FusionAIModelLoader fusionAIModelLoader = this;
        if (fusionAIModelLoader instanceof KoinScopeComponent) {
            rootScope = ((KoinScopeComponent) fusionAIModelLoader).getScope();
        } else {
            rootScope = fusionAIModelLoader.getKoin().getScopeRegistry().getRootScope();
        }
        this.analyticsService = (IAnalyticsService) rootScope.get(Reflection.getOrCreateKotlinClass(IAnalyticsService.class), null, null);
        this.packageLoadMutexes = new LinkedHashMap();
        this.packageLoadMutexesGuard = MutexKt.Mutex$default(false, 1, null);
    }

    @Override // org.koin.core.component.KoinComponent
    public /* bridge */ Koin getKoin() {
        return super.getKoin();
    }

    /* JADX INFO: renamed from: getModelPackageService$fusionai, reason: from getter */
    public final IModelPackageService getModelPackageService() {
        return this.modelPackageService;
    }

    /* JADX INFO: renamed from: getKeyVaultService$fusionai, reason: from getter */
    public final IKeyVaultService getKeyVaultService() {
        return this.keyVaultService;
    }

    private final List<IAIModel> getModels() {
        return AIModelRegistry.INSTANCE.getFusionAIModels();
    }

    public final boolean getAllModelsDownloaded() {
        List<IAIModel> models = getModels();
        if ((models instanceof Collection) && models.isEmpty()) {
            return true;
        }
        Iterator<T> it = models.iterator();
        while (it.hasNext()) {
            if (!((IAIModel) it.next()).isDownloaded()) {
                return false;
            }
        }
        return true;
    }

    public final boolean getAllModelsLoaded() {
        List<IAIModel> models = getModels();
        if ((models instanceof Collection) && models.isEmpty()) {
            return true;
        }
        Iterator<T> it = models.iterator();
        while (it.hasNext()) {
            if (!((IAIModel) it.next()).isLoadedIntoMemory()) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x008c  */
    /* JADX WARN: Code duplicated, block: B:23:0x0099  */
    /* JADX WARN: Code duplicated, block: B:31:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00e6 -> B:28:0x00e9). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object loadCachedModels(kotlin.coroutines.Continuation<? super kotlin.Unit> r17) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.rfmobilex.fusionai.models.FusionAIModelLoader.loadCachedModels(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object downloadPendingModels(Continuation<? super Unit> continuation) throws Exception {
        C08541 c08541;
        if (continuation instanceof C08541) {
            c08541 = (C08541) continuation;
            if ((c08541.label & Integer.MIN_VALUE) != 0) {
                c08541.label -= Integer.MIN_VALUE;
            } else {
                c08541 = new C08541(continuation);
            }
        } else {
            c08541 = new C08541(continuation);
        }
        Object obj = c08541.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c08541.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                List<IAIModel> models = getModels();
                Tracer tracerX = TracerKt.getTracerX();
                int size = models.size();
                List<IAIModel> list = models;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((IAIModel) it.next()).getModelPackageId());
                }
                tracerX.traceDebug("downloadPendingModels called — registry has " + size + " model(s): " + arrayList, "FusionAIModelLoader");
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list) {
                    if (!((IAIModel) obj2).isLoadedIntoMemory()) {
                        arrayList2.add(obj2);
                    }
                }
                ArrayList arrayList3 = arrayList2;
                if (arrayList3.isEmpty()) {
                    ITracer.traceDebug$default(TracerKt.getTracerX(), "FusionAIModelLoader: all models already loaded, skipping", null, 2, null);
                    return Unit.INSTANCE;
                }
                Tracer tracerX2 = TracerKt.getTracerX();
                int size2 = arrayList3.size();
                ArrayList arrayList4 = arrayList3;
                ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
                Iterator it2 = arrayList4.iterator();
                while (it2.hasNext()) {
                    arrayList5.add(((IAIModel) it2.next()).getModelPackageId());
                }
                ITracer.traceDebug$default(tracerX2, "FusionAIModelLoader: launching downloads for " + size2 + " pending model(s): " + arrayList5, null, 2, null);
                AnonymousClass4 anonymousClass4 = new AnonymousClass4(arrayList3, this, null);
                c08541.L$0 = SpillingKt.nullOutSpilledVariable(models);
                c08541.L$1 = SpillingKt.nullOutSpilledVariable(arrayList3);
                c08541.label = 1;
                if (SupervisorKt.supervisorScope(anonymousClass4, c08541) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ITracer.traceDebug$default(TracerKt.getTracerX(), "FusionAIModelLoader: All models downloaded successfully.", null, 2, null);
            return Unit.INSTANCE;
        } catch (Exception e) {
            TracerKt.getTracerX().traceError("FusionAIModelLoader: One or more models failed to download: " + e.getMessage(), e);
            throw e;
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.fusionai.models.FusionAIModelLoader$downloadPendingModels$4, reason: invalid class name */
    /* JADX INFO: compiled from: FusionAIModelLoader.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.fusionai.models.FusionAIModelLoader$downloadPendingModels$4", f = "FusionAIModelLoader.kt", i = {0, 0, 0, 0, 0}, l = {147}, m = "invokeSuspend", n = {"$this$supervisorScope", "downloadTasks", "failedTasks", "model", "task"}, nl = {148}, s = {"L$0", "L$1", "L$2", "L$4", "L$5"}, v = 2)
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<IAIModel> $pending;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        final /* synthetic */ FusionAIModelLoader this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass4(List<? extends IAIModel> list, FusionAIModelLoader fusionAIModelLoader, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$pending = list;
            this.this$0 = fusionAIModelLoader;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(this.$pending, this.this$0, continuation);
            anonymousClass4.L$0 = obj;
            return anonymousClass4;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x008c  */
        /* JADX WARN: Code duplicated, block: B:22:0x00c2 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:25:0x00c9  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x00c0 -> B:23:0x00c3). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                Method dump skipped, instruction units count: 264
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.rfmobilex.fusionai.models.FusionAIModelLoader.AnonymousClass4.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static /* synthetic */ Object loadModel$fusionai$default(FusionAIModelLoader fusionAIModelLoader, String str, Path path, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            path = null;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        return fusionAIModelLoader.loadModel$fusionai(str, path, z, continuation);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:130|286|131|132|284|133|134|340|135|136|(6:290|201|202|203|204|(7:348|205|206|334|207|208|(2:210|355)(6:211|316|212|213|249|(4:251|(2:254|(1:356)(2:257|258))|259|260)(2:261|(4:263|(1:272)(1:271)|273|274)(1:275)))))) */
    /* JADX WARN: Can't wrap try/catch for region: R(16:130|286|131|132|284|133|134|340|135|136|290|201|202|203|204|(7:348|205|206|334|207|208|(2:210|355)(6:211|316|212|213|249|(4:251|(2:254|(1:356)(2:257|258))|259|260)(2:261|(4:263|(1:272)(1:271)|273|274)(1:275))))) */
    /* JADX WARN: Can't wrap try/catch for region: R(21:288|85|(1:87)(1:88)|(1:(1:111)(3:324|112|113))(1:116)|117|282|118|119|276|120|121|350|122|123|336|124|125|322|126|127|(2:129|354)(22:130|286|131|132|284|133|134|340|135|136|290|201|202|203|204|348|205|206|334|207|208|(2:210|355)(6:211|316|212|213|249|(4:251|(2:254|(1:356)(2:257|258))|259|260)(2:261|(4:263|(1:272)(1:271)|273|274)(1:275))))) */
    /* JADX WARN: Code duplicated, block: B:103:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:104:0x0502  */
    /* JADX WARN: Code duplicated, block: B:110:0x0571 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:111:0x0573  */
    /* JADX WARN: Code duplicated, block: B:116:0x05a4  */
    /* JADX WARN: Code duplicated, block: B:129:0x0602  */
    /* JADX WARN: Code duplicated, block: B:130:0x0605  */
    /* JADX WARN: Code duplicated, block: B:161:0x06cb A[Catch: all -> 0x071c, TryCatch #35 {all -> 0x071c, blocks: (B:159:0x06c5, B:161:0x06cb, B:164:0x06d5), top: B:346:0x06c5 }] */
    /* JADX WARN: Code duplicated, block: B:200:0x0781  */
    /* JADX WARN: Code duplicated, block: B:210:0x082a  */
    /* JADX WARN: Code duplicated, block: B:211:0x082d  */
    /* JADX WARN: Code duplicated, block: B:251:0x08e0  */
    /* JADX WARN: Code duplicated, block: B:253:0x0911 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:257:0x0968  */
    /* JADX WARN: Code duplicated, block: B:261:0x0974  */
    /* JADX WARN: Code duplicated, block: B:263:0x097a  */
    /* JADX WARN: Code duplicated, block: B:265:0x097e A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:266:0x0981  */
    /* JADX WARN: Code duplicated, block: B:275:0x09b9  */
    /* JADX WARN: Code duplicated, block: B:288:0x0427 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:296:0x03d3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:324:0x0578 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:346:0x06c5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:356:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x0302  */
    /* JADX WARN: Code duplicated, block: B:74:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    /* JADX WARN: Code duplicated, block: B:87:0x042b  */
    /* JADX WARN: Code duplicated, block: B:88:0x042c A[Catch: all -> 0x046c, TryCatch #6 {all -> 0x046c, blocks: (B:85:0x0427, B:88:0x042c, B:93:0x047e), top: B:288:0x0427 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x047e A[Catch: all -> 0x046c, TRY_LEAVE, TryCatch #6 {all -> 0x046c, blocks: (B:85:0x0427, B:88:0x042c, B:93:0x047e), top: B:288:0x0427 }] */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x0658, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0659, code lost:
    
        r13 = r19;
        r27 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x0669, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x066b, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x066c, code lost:
    
        r32 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x066e, code lost:
    
        r13 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x067d, code lost:
    
        r1 = r21;
        r21 = r22;
        r9 = r24;
        r10 = r6;
        r24 = r16;
        r6 = r25;
        r16 = r15;
        r15 = r14;
        r14 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x068e, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x068f, code lost:
    
        r5 = r33;
        r19 = r34;
        r14 = r13;
        r9 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0697, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x069f, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x06a0, code lost:
    
        r34 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x06a3, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x06a4, code lost:
    
        r28 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x06a7, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x06a8, code lost:
    
        r21 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x06aa, code lost:
    
        r1 = r26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x06b2, code lost:
    
        r5 = r33;
        r19 = r34;
        r14 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x06b7, code lost:
    
        r13 = r10;
        r24 = r16;
        r16 = r25;
        r10 = r7;
        r7 = r6;
        r6 = r2;
        r2 = r1;
        r1 = r15;
        r15 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x06d5, code lost:
    
        r15 = com.cccis.cccone.xrfmobile.core.tracing.TracerKt.getTracerX();
        r33 = r2;
        r2 = new java.lang.StringBuilder();
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x06e0, code lost:
    
        r22 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x06e2, code lost:
    
        r2.append("Cached model for packageId ");
        r2.append(r4);
        r2.append(" is corrupt or incomplete; invalidating cache and retrying once.");
        r15.traceError(r2.toString(), r0);
        r3.invalidateCachedModel(r1);
        r14.element = false;
        r13.element = false;
        r0 = r33 + 1;
        r5 = r4;
        r2 = r8;
        r15 = r21;
        r21 = r24;
        r20 = r27;
        r8 = r7;
        r7 = r18;
        r29 = r14;
        r14 = r1;
        r1 = r3;
        r3 = r11;
        r12 = r13;
        r13 = r29;
        r11 = r23;
        r23 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x0736, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:352:0x06c3, code lost:
    
        r13 = r10;
        r24 = r16;
        r16 = r25;
        r10 = r7;
        r7 = r6;
        r6 = r2;
        r2 = r1;
        r1 = r15;
        r15 = r5;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:251:0x08e0, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:88:0x042c, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:93:0x047e, please report this as an issue */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:130:0x0605 -> B:286:0x0623). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object loadModel$fusionai(java.lang.String r32, kotlinx.io.files.Path r33, boolean r34, kotlin.coroutines.Continuation<? super com.cccis.cccone.rfmobilex.fusionai.models.AIModelLoadResult> r35) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2508
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.rfmobilex.fusionai.models.FusionAIModelLoader.loadModel$fusionai(java.lang.String, kotlinx.io.files.Path, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static /* synthetic */ Object cacheLocalModel$default(FusionAIModelLoader fusionAIModelLoader, Path path, Path path2, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return fusionAIModelLoader.cacheLocalModel(path, path2, z, continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.fusionai.models.FusionAIModelLoader$cacheLocalModel$2, reason: invalid class name */
    /* JADX INFO: compiled from: FusionAIModelLoader.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.fusionai.models.FusionAIModelLoader$cacheLocalModel$2", f = "FusionAIModelLoader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Path $localModel;
        final /* synthetic */ Path $outputPath;
        final /* synthetic */ boolean $overwrite;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Path path, boolean z, Path path2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$outputPath = path;
            this.$overwrite = z;
            this.$localModel = path2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$outputPath, this.$overwrite, this.$localModel, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (FileSystemJvmKt.SystemFileSystem.exists(this.$outputPath) && !this.$overwrite) {
                ITracer.traceDebug$default(TracerKt.getTracerX(), "Skipping Caching of local model as the file already exists at " + this.$outputPath, null, 2, null);
                return Unit.INSTANCE;
            }
            ITracer.traceDebug$default(TracerKt.getTracerX(), "Caching local model bytes to " + this.$outputPath, null, 2, null);
            byte[] byteArray = SourcesKt.readByteArray(CoreKt.buffered(FileSystemJvmKt.SystemFileSystem.source(this.$localModel)));
            Sink sinkBuffered = CoreKt.buffered(FileSystem.sink$default(FileSystemJvmKt.SystemFileSystem, this.$outputPath, false, 2, null));
            try {
                Sink.write$default(sinkBuffered, byteArray, 0, 0, 6, null);
                Unit unit = Unit.INSTANCE;
                AutoCloseableKt.closeFinally(sinkBuffered, null);
                ITracer.traceDebug$default(TracerKt.getTracerX(), "Successfully Cached local model bytes to " + this.$outputPath, null, 2, null);
                return Unit.INSTANCE;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AutoCloseableKt.closeFinally(sinkBuffered, th);
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object cacheLocalModel(Path path, Path path2, boolean z, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(path2, z, path, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    private final void invalidateCachedModel(Path path) {
        if (FileSystemJvmKt.SystemFileSystem.exists(path)) {
            TracerKt.getTracerX().traceDebug("Invalidating stale/corrupt cached model at " + path, "FusionAIModelLoader");
            FileSystemJvmKt.SystemFileSystem.delete(path, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object downloadModel(String str, boolean z, Continuation<? super Triple<Path, String, String>> continuation) throws Exception {
        AnonymousClass1 anonymousClass1;
        ModelPackageAttachmentResponse modelPackageAttachmentResponse;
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
        Object objDownloadModelPackage = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objDownloadModelPackage);
            IModelPackageService iModelPackageService = this.modelPackageService;
            anonymousClass1.L$0 = str;
            anonymousClass1.Z$0 = z;
            anonymousClass1.label = 1;
            objDownloadModelPackage = iModelPackageService.downloadModelPackage(str, anonymousClass1);
            if (objDownloadModelPackage != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            z = anonymousClass1.Z$0;
            str = (String) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objDownloadModelPackage);
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            boolean z2 = anonymousClass1.Z$0;
            modelPackageAttachmentResponse = (ModelPackageAttachmentResponse) anonymousClass1.L$1;
            ResultKt.throwOnFailure(objDownloadModelPackage);
        }
        return new Triple((Path) objDownloadModelPackage, modelPackageAttachmentResponse.getAttachmentUrl(), modelPackageAttachmentResponse.getModelPackageKey());
        ModelPackageAttachmentResponse modelPackageAttachmentResponse2 = (ModelPackageAttachmentResponse) objDownloadModelPackage;
        IModelPackageService iModelPackageService2 = this.modelPackageService;
        if (!z) {
            String attachmentUrl = modelPackageAttachmentResponse2.getAttachmentUrl();
            String modelPackageKey = modelPackageAttachmentResponse2.getModelPackageKey();
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            anonymousClass1.L$1 = modelPackageAttachmentResponse2;
            anonymousClass1.Z$0 = z;
            anonymousClass1.label = 2;
            Object objDownloadModelBytes = iModelPackageService2.downloadModelBytes(attachmentUrl, modelPackageKey, str, anonymousClass1);
            if (objDownloadModelBytes != coroutine_suspended) {
                objDownloadModelPackage = objDownloadModelBytes;
                modelPackageAttachmentResponse = modelPackageAttachmentResponse2;
                return new Triple((Path) objDownloadModelPackage, modelPackageAttachmentResponse.getAttachmentUrl(), modelPackageAttachmentResponse.getModelPackageKey());
            }
            return coroutine_suspended;
        }
        return new Triple(PathsKt.Path(iModelPackageService2.ensureModelsRoot(), str + ".download.bin"), modelPackageAttachmentResponse2.getAttachmentUrl(), modelPackageAttachmentResponse2.getModelPackageKey());
    }

    static /* synthetic */ Object downloadModel$default(FusionAIModelLoader fusionAIModelLoader, String str, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return fusionAIModelLoader.downloadModel(str, z, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object packageLoadMutexFor(String str, Continuation<? super Mutex> continuation) {
        C08561 c08561;
        Mutex mutex;
        if (continuation instanceof C08561) {
            c08561 = (C08561) continuation;
            if ((c08561.label & Integer.MIN_VALUE) != 0) {
                c08561.label -= Integer.MIN_VALUE;
            } else {
                c08561 = new C08561(continuation);
            }
        } else {
            c08561 = new C08561(continuation);
        }
        Object obj = c08561.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c08561.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mutex = this.packageLoadMutexesGuard;
            c08561.L$0 = str;
            c08561.L$1 = mutex;
            c08561.I$0 = 0;
            c08561.label = 1;
            if (mutex.lock(null, c08561) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i2 = c08561.I$0;
            Mutex mutex2 = (Mutex) c08561.L$1;
            String str2 = (String) c08561.L$0;
            ResultKt.throwOnFailure(obj);
            mutex = mutex2;
            str = str2;
        }
        try {
            Map<String, Mutex> map = this.packageLoadMutexes;
            Mutex mutexMutex$default = map.get(str);
            if (mutexMutex$default == null) {
                mutexMutex$default = MutexKt.Mutex$default(false, 1, null);
                map.put(str, mutexMutex$default);
            }
            return mutexMutex$default;
        } finally {
            mutex.unlock(null);
        }
    }

    private final Path writeToTemp(Path modelsRoot, String packageId, byte[] bytes, String ext) throws Exception {
        String str;
        if (ext.length() > 0) {
            str = "." + ext;
        } else {
            str = ".bin";
        }
        Path Path = PathsKt.Path(modelsRoot, packageId + ".download" + str);
        Sink sinkBuffered = CoreKt.buffered(FileSystem.sink$default(FileSystemJvmKt.SystemFileSystem, Path, false, 2, null));
        try {
            Sink.write$default(sinkBuffered, bytes, 0, 0, 6, null);
            Unit unit = Unit.INSTANCE;
            AutoCloseableKt.closeFinally(sinkBuffered, null);
            return Path;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AutoCloseableKt.closeFinally(sinkBuffered, th);
                throw th2;
            }
        }
    }

    private final boolean isDirectoryNonEmpty(Path path) {
        FileMetadata fileMetadataMetadataOrNull = FileSystemJvmKt.SystemFileSystem.metadataOrNull(path);
        if (fileMetadataMetadataOrNull != null && fileMetadataMetadataOrNull.getIsDirectory()) {
            return !FileSystemJvmKt.SystemFileSystem.list(path).isEmpty();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void deleteRecursive(Path path) {
        FileMetadata fileMetadataMetadataOrNull = FileSystemJvmKt.SystemFileSystem.metadataOrNull(path);
        if (fileMetadataMetadataOrNull == null) {
            return;
        }
        if (fileMetadataMetadataOrNull.getIsDirectory()) {
            Iterator<T> it = FileSystemJvmKt.SystemFileSystem.list(path).iterator();
            while (it.hasNext()) {
                deleteRecursive((Path) it.next());
            }
        }
        FileSystemJvmKt.SystemFileSystem.delete(path, false);
    }
}
