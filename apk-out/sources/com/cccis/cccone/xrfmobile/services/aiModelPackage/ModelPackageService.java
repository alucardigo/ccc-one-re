package com.cccis.cccone.xrfmobile.services.aiModelPackage;

import com.cccis.cccone.views.workFile.areas.vehicle.EditColorViewControllerKt;
import com.cccis.cccone.xrfmobile.core.crypto.ICryptoService;
import com.cccis.cccone.xrfmobile.core.exceptions.CCCBusinessLogicException;
import com.cccis.cccone.xrfmobile.core.exceptions.CCCHttpException;
import com.cccis.cccone.xrfmobile.core.io.FileSystemCache;
import com.cccis.cccone.xrfmobile.core.io.IFileSystemCache;
import com.cccis.cccone.xrfmobile.core.io.IFileSystemPaths;
import com.cccis.cccone.xrfmobile.core.tracing.ITracer;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.cccis.cccone.xrfmobile.services.data.base.DataServiceBase;
import com.cccis.cccone.xrfmobile.services.environment.IEnvironmentSettingsService;
import external.sdk.pendo.io.mozilla.javascript.Token;
import io.ktor.client.HttpClient;
import io.ktor.client.HttpClientConfig;
import io.ktor.client.HttpClientJvmKt;
import io.ktor.client.content.ProgressListener;
import io.ktor.client.plugins.BodyProgressKt;
import io.ktor.client.plugins.ClientRequestException;
import io.ktor.client.plugins.HttpTimeoutConfig;
import io.ktor.client.plugins.HttpTimeoutKt;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseKt;
import io.ktor.client.statement.HttpStatement;
import io.ktor.http.HttpMethod;
import io.ktor.http.HttpStatusCodeKt;
import io.ktor.http.URLBuilder;
import io.ktor.http.URLBuilderKt;
import io.ktor.utils.io.ByteReadChannel;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.time.Clock;
import kotlin.time.Duration;
import kotlin.time.TimeSource;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.io.CoreKt;
import kotlinx.io.Source;
import kotlinx.io.SourcesKt;
import kotlinx.io.files.FileSystem;
import kotlinx.io.files.FileSystemJvmKt;
import kotlinx.io.files.Path;
import kotlinx.io.files.PathsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: ModelPackageService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 )2\u00020\u00012\u00020\u0002:\u0002()B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010\u000eJ\b\u0010\u0012\u001a\u00020\u0013H\u0016J&\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010\u0018J.\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001eH\u0096@¢\u0006\u0002\u0010\u001fJ&\u0010 \u001a\u00020!2\u0006\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001eH\u0096@¢\u0006\u0002\u0010\"J\u0018\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010%\u001a\u00020&H\u0082@¢\u0006\u0002\u0010'R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\nX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/aiModelPackage/ModelPackageService;", "Lcom/cccis/cccone/xrfmobile/services/data/base/DataServiceBase;", "Lcom/cccis/cccone/xrfmobile/services/aiModelPackage/IModelPackageService;", "environmentSettingsService", "Lcom/cccis/cccone/xrfmobile/services/environment/IEnvironmentSettingsService;", "cryptoService", "Lcom/cccis/cccone/xrfmobile/core/crypto/ICryptoService;", "<init>", "(Lcom/cccis/cccone/xrfmobile/services/environment/IEnvironmentSettingsService;Lcom/cccis/cccone/xrfmobile/core/crypto/ICryptoService;)V", "oneCoreBaseUrl", "", "downloadModelPackage", "Lcom/cccis/cccone/xrfmobile/services/aiModelPackage/ModelPackageAttachmentResponse;", "modelPackageGuid", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "MODELS_SUBDIR", "fileSystemCache", "Lcom/cccis/cccone/xrfmobile/core/io/IFileSystemCache;", "ensureModelsRoot", "Lkotlinx/io/files/Path;", "downloadModelBytes", "sasUrl", "modelPackageKey", "packageId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "decryptModelPackage", "", "inputPath", "outputPath", "deleteInputFile", "", "(Lkotlinx/io/files/Path;Lkotlinx/io/files/Path;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "decryptModelPackageInMemory", "", "(Lkotlinx/io/files/Path;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tryParseProblemDetails", "", "ex", "Lcom/cccis/cccone/xrfmobile/core/exceptions/CCCHttpException;", "(Lcom/cccis/cccone/xrfmobile/core/exceptions/CCCHttpException;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ProblemDetailsException", "Companion", "services"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ModelPackageService extends DataServiceBase implements IModelPackageService {
    private static final Companion Companion = new Companion(null);
    private static final Json problemDetailsJson = JsonKt.Json$default(null, new Function1() { // from class: com.cccis.cccone.xrfmobile.services.aiModelPackage.ModelPackageService$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ModelPackageService.problemDetailsJson$lambda$0((JsonBuilder) obj);
        }
    }, 1, null);
    private final String MODELS_SUBDIR;
    private final ICryptoService cryptoService;
    private final IFileSystemCache fileSystemCache;
    private final String oneCoreBaseUrl;

    /* JADX INFO: renamed from: com.cccis.cccone.xrfmobile.services.aiModelPackage.ModelPackageService$downloadModelBytes$1, reason: invalid class name */
    /* JADX INFO: compiled from: ModelPackageService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.xrfmobile.services.aiModelPackage.ModelPackageService", f = "ModelPackageService.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4}, l = {125, 285, 153, 155, 191}, m = "downloadModelBytes", n = {"sasUrl", "modelPackageKey", "packageId", "sasUrl", "modelPackageKey", "packageId", "modelsRoot", "finalPath", "tempPath", "downloadClient", "$this$get$iv", "urlString$iv", "$this$get$iv$iv", "$this$get$iv$iv$iv", "builder$iv$iv$iv", "$this$request$iv$iv$iv$iv", "builder$iv$iv$iv$iv", "$i$f$get", "$i$f$get", "$i$f$get", "$i$f$request", "sasUrl", "modelPackageKey", "packageId", "modelsRoot", "finalPath", "tempPath", "downloadClient", "response", "sasUrl", "modelPackageKey", "packageId", "modelsRoot", "finalPath", "tempPath", "downloadClient", "response", "channel", "sasUrl", "modelPackageKey", "packageId", "modelsRoot", "finalPath", "tempPath", "ex"}, nl = {126, EditColorViewControllerKt.EDIT_INTERIOR_COLOR_REQUEST_CODE, 155, 188, 196}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$13;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ModelPackageService.this.downloadModelBytes(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.xrfmobile.services.aiModelPackage.ModelPackageService$tryParseProblemDetails$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ModelPackageService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.xrfmobile.services.aiModelPackage.ModelPackageService", f = "ModelPackageService.kt", i = {0, 0, 0}, l = {258}, m = "tryParseProblemDetails", n = {"ex", "$this$tryParseProblemDetails_u24lambda_u240", "$i$a$-runCatching-ModelPackageService$tryParseProblemDetails$2"}, nl = {259}, s = {"L$0", "L$1", "I$0"}, v = 2)
    static final class C12331 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C12331(Continuation<? super C12331> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ModelPackageService.this.tryParseProblemDetails(null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ModelPackageService(IEnvironmentSettingsService environmentSettingsService, ICryptoService cryptoService) {
        Scope rootScope;
        super(environmentSettingsService);
        Intrinsics.checkNotNullParameter(environmentSettingsService, "environmentSettingsService");
        Intrinsics.checkNotNullParameter(cryptoService, "cryptoService");
        this.cryptoService = cryptoService;
        this.oneCoreBaseUrl = environmentSettingsService.getSelectedEnvironment().getOneCoreConfig().getBaseUrl();
        this.MODELS_SUBDIR = "aiModelPackages";
        FileSystemCache fileSystemCache = new FileSystemCache();
        ModelPackageService modelPackageService = this;
        if (modelPackageService instanceof KoinScopeComponent) {
            rootScope = ((KoinScopeComponent) modelPackageService).getScope();
        } else {
            rootScope = modelPackageService.getKoin().getScopeRegistry().getRootScope();
        }
        fileSystemCache.configure(((IFileSystemPaths) rootScope.get(Reflection.getOrCreateKotlinClass(IFileSystemPaths.class), null, null)).getPrivateCacheDirectory(), "aiModelPackages");
        this.fileSystemCache = fileSystemCache;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.xrfmobile.services.aiModelPackage.ModelPackageService$downloadModelPackage$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ModelPackageService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/xrfmobile/services/aiModelPackage/ModelPackageAttachmentResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.xrfmobile.services.aiModelPackage.ModelPackageService$downloadModelPackage$2", f = "ModelPackageService.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2}, l = {303, 304, 77}, m = "invokeSuspend", n = {"appViewModel", "httpClient", "client", "$this$get$iv", "urlString$iv", "$completion$iv", "$this$get$iv$iv", "$this$get$iv$iv$iv", "builder$iv$iv$iv", "$this$request$iv$iv$iv$iv", "builder$iv$iv$iv$iv", "repairFacilityId", "$i$a$-use-ModelPackageService$downloadModelPackage$2$1", "$i$f$get", "$i$f$get", "$i$f$get", "$i$f$request", "appViewModel", "httpClient", "client", "$this$body$iv", "$completion$iv", "repairFacilityId", "$i$a$-use-ModelPackageService$downloadModelPackage$2$1", "$i$f$body", "ex"}, nl = {302, 71, 78}, s = {"L$0", "L$1", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "L$0", "L$1", "L$3", "L$4", "L$5", "I$0", "I$1", "I$2", "L$0"}, v = 2)
    static final class C12322 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ModelPackageAttachmentResponse>, Object> {
        final /* synthetic */ String $modelPackageGuid;
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        final /* synthetic */ ModelPackageService this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12322(String str, ModelPackageService modelPackageService, Continuation<? super C12322> continuation) {
            super(2, continuation);
            this.$modelPackageGuid = str;
            this.this$0 = modelPackageService;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C12322(this.$modelPackageGuid, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ModelPackageAttachmentResponse> continuation) {
            return ((C12322) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:43:0x01fe  */
        /* JADX WARN: Code duplicated, block: B:45:0x0201 A[Catch: all -> 0x004e, TRY_ENTER, TRY_LEAVE, TryCatch #6 {all -> 0x004e, blocks: (B:11:0x0047, B:45:0x0201, B:48:0x0207, B:49:0x020e), top: B:80:0x0047 }] */
        /* JADX WARN: Code duplicated, block: B:48:0x0207 A[Catch: all -> 0x004e, TRY_ENTER, TryCatch #6 {all -> 0x004e, blocks: (B:11:0x0047, B:45:0x0201, B:48:0x0207, B:49:0x020e), top: B:80:0x0047 }] */
        /* JADX WARN: Code restructure failed: missing block: B:63:0x0265, code lost:
        
            if (r3 == r2) goto L64;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r17) throws com.cccis.cccone.xrfmobile.services.aiModelPackage.ModelPackageServiceError.GenericError {
            /*
                Method dump skipped, instruction units count: 675
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.xrfmobile.services.aiModelPackage.ModelPackageService.C12322.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0$0$0(int i, String str, URLBuilder uRLBuilder, URLBuilder uRLBuilder2) {
            URLBuilderKt.appendPathSegments$default(uRLBuilder, new String[]{"rf", String.valueOf(i), str}, false, 2, (Object) null);
            return Unit.INSTANCE;
        }
    }

    @Override // com.cccis.cccone.xrfmobile.services.aiModelPackage.IModelPackageService
    public Object downloadModelPackage(String str, Continuation<? super ModelPackageAttachmentResponse> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C12322(str, this, null), continuation);
    }

    @Override // com.cccis.cccone.xrfmobile.services.aiModelPackage.IModelPackageService
    public Path ensureModelsRoot() throws CCCBusinessLogicException {
        Scope rootScope;
        if (!this.fileSystemCache.get_isConfigured()) {
            throw new CCCBusinessLogicException("SecureFileSystemCache is not configured; cannot stage remote AI model packages.", 0, null, 6, null);
        }
        ModelPackageService modelPackageService = this;
        if (modelPackageService instanceof KoinScopeComponent) {
            rootScope = ((KoinScopeComponent) modelPackageService).getScope();
        } else {
            rootScope = modelPackageService.getKoin().getScopeRegistry().getRootScope();
        }
        IFileSystemPaths iFileSystemPaths = (IFileSystemPaths) rootScope.get(Reflection.getOrCreateKotlinClass(IFileSystemPaths.class), null, null);
        ITracer.traceDebug$default(TracerKt.getTracerX(), "ModelRoot path: " + this.fileSystemCache.getRootPath() + ", privateCacheDir: " + iFileSystemPaths.getPrivateCacheDirectory(), null, 2, null);
        Path Path = PathsKt.Path(this.fileSystemCache.getRootPath(), this.MODELS_SUBDIR);
        if (!FileSystemJvmKt.SystemFileSystem.exists(Path)) {
            FileSystem.createDirectories$default(FileSystemJvmKt.SystemFileSystem, Path, false, 2, null);
        }
        return Path;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0253 A[Catch: all -> 0x032c, TRY_LEAVE, TryCatch #6 {all -> 0x032c, blocks: (B:46:0x0246, B:48:0x0253, B:65:0x030a, B:66:0x032b), top: B:87:0x0246 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x028e  */
    /* JADX WARN: Code duplicated, block: B:57:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:65:0x030a A[Catch: all -> 0x032c, TRY_ENTER, TryCatch #6 {all -> 0x032c, blocks: (B:46:0x0246, B:48:0x0253, B:65:0x030a, B:66:0x032b), top: B:87:0x0246 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0383 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    /* JADX WARN: Code duplicated, block: B:88:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:65:0x030a, please report this as an issue */
    @Override // com.cccis.cccone.xrfmobile.services.aiModelPackage.IModelPackageService
    public Object downloadModelBytes(String str, String str2, String str3, Continuation<? super Path> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        String str4;
        Object obj;
        String str5;
        String str6;
        Path path;
        Path Path;
        Path Path2;
        String str7;
        Path path2;
        Path path3;
        String str8;
        String str9;
        Path path4;
        HttpClient HttpClient;
        String str10;
        String str11;
        HttpClient httpClient;
        HttpResponse httpResponse;
        Path path5;
        Path path6;
        Path path7;
        Path path8;
        CoroutineDispatcher io2;
        C12312 c12312;
        CoroutineDispatcher io3;
        AnonymousClass3 anonymousClass3;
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
        Object objBodyAsChannel = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objBodyAsChannel);
                ITracer.traceDebug$default(TracerKt.getTracerX(), "Downloading model package bytes for packageId: " + str3, null, 2, null);
                CoroutineDispatcher io4 = Dispatchers.getIO();
                ModelPackageService$downloadModelBytes$modelsRoot$1 modelPackageService$downloadModelBytes$modelsRoot$1 = new ModelPackageService$downloadModelBytes$modelsRoot$1(this, null);
                anonymousClass1.L$0 = str;
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                anonymousClass1.L$2 = str3;
                anonymousClass1.label = 1;
                Object objWithContext = BuildersKt.withContext(io4, modelPackageService$downloadModelBytes$modelsRoot$1, anonymousClass1);
                if (objWithContext != coroutine_suspended) {
                    str4 = str;
                    obj = objWithContext;
                    str5 = str3;
                    str6 = str2;
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i == 2) {
                    int i2 = anonymousClass1.I$3;
                    int i3 = anonymousClass1.I$2;
                    int i4 = anonymousClass1.I$1;
                    int i5 = anonymousClass1.I$0;
                    HttpClient = (HttpClient) anonymousClass1.L$6;
                    path2 = (Path) anonymousClass1.L$5;
                    Path path9 = (Path) anonymousClass1.L$4;
                    Path path10 = (Path) anonymousClass1.L$3;
                    str11 = (String) anonymousClass1.L$2;
                    String str12 = (String) anonymousClass1.L$1;
                    str10 = (String) anonymousClass1.L$0;
                    try {
                        ResultKt.throwOnFailure(objBodyAsChannel);
                        Path = path9;
                        path4 = path10;
                        Path2 = path2;
                        str7 = str12;
                        httpClient = HttpClient;
                        try {
                            httpResponse = (HttpResponse) objBodyAsChannel;
                            if (HttpStatusCodeKt.isSuccess(httpResponse.getStatus())) {
                                httpClient.close();
                                throw new ModelPackageServiceError.GenericError("Failed to download model package bytes (HTTP " + httpResponse.getStatus().getValue() + ")", null, 2, null);
                            }
                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str10);
                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(str7);
                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(str11);
                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(path4);
                            anonymousClass1.L$4 = Path;
                            anonymousClass1.L$5 = Path2;
                            anonymousClass1.L$6 = httpClient;
                            anonymousClass1.L$7 = SpillingKt.nullOutSpilledVariable(httpResponse);
                            anonymousClass1.L$8 = null;
                            anonymousClass1.L$9 = null;
                            anonymousClass1.L$10 = null;
                            anonymousClass1.L$11 = null;
                            anonymousClass1.L$12 = null;
                            anonymousClass1.L$13 = null;
                            anonymousClass1.label = 3;
                            objBodyAsChannel = HttpResponseKt.bodyAsChannel(httpResponse, anonymousClass1);
                            if (objBodyAsChannel != coroutine_suspended) {
                                path5 = Path2;
                                path6 = Path;
                                str8 = str11;
                                str9 = str10;
                                HttpClient httpClient2 = httpClient;
                                ByteReadChannel byteReadChannel = (ByteReadChannel) objBodyAsChannel;
                                io2 = Dispatchers.getIO();
                                path7 = path5;
                                path8 = path6;
                                c12312 = new C12312(path5, path6, httpClient2, byteReadChannel, null);
                                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str9);
                                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(str7);
                                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(str8);
                                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(path4);
                                anonymousClass1.L$4 = path8;
                                anonymousClass1.L$5 = path7;
                                anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(httpClient2);
                                anonymousClass1.L$7 = SpillingKt.nullOutSpilledVariable(httpResponse);
                                anonymousClass1.L$8 = SpillingKt.nullOutSpilledVariable(byteReadChannel);
                                anonymousClass1.label = 4;
                                if (BuildersKt.withContext(io2, c12312, anonymousClass1) != coroutine_suspended) {
                                    path2 = path7;
                                    path3 = path8;
                                    ITracer.traceDebug$default(TracerKt.getTracerX(), "DownloadModelBytes has returned output path: " + path3, null, 2, null);
                                    return path3;
                                }
                            }
                            return coroutine_suspended;
                        } catch (Throwable th) {
                            th = th;
                            path2 = Path2;
                            path3 = Path;
                            str8 = str11;
                            str9 = str10;
                            io3 = Dispatchers.getIO();
                            anonymousClass3 = new AnonymousClass3(path2, null);
                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str9);
                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(str7);
                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(str8);
                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(path4);
                            anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(path3);
                            anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(path2);
                            anonymousClass1.L$6 = th;
                            anonymousClass1.L$7 = null;
                            anonymousClass1.L$8 = null;
                            anonymousClass1.L$9 = null;
                            anonymousClass1.L$10 = null;
                            anonymousClass1.L$11 = null;
                            anonymousClass1.L$12 = null;
                            anonymousClass1.L$13 = null;
                            anonymousClass1.label = 5;
                            if (BuildersKt.withContext(io3, anonymousClass3, anonymousClass1) != coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        path3 = path9;
                        path4 = path10;
                        str8 = str11;
                        str7 = str12;
                        str9 = str10;
                        io3 = Dispatchers.getIO();
                        anonymousClass3 = new AnonymousClass3(path2, null);
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str9);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(str7);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(str8);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(path4);
                        anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(path3);
                        anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(path2);
                        anonymousClass1.L$6 = th;
                        anonymousClass1.L$7 = null;
                        anonymousClass1.L$8 = null;
                        anonymousClass1.L$9 = null;
                        anonymousClass1.L$10 = null;
                        anonymousClass1.L$11 = null;
                        anonymousClass1.L$12 = null;
                        anonymousClass1.L$13 = null;
                        anonymousClass1.label = 5;
                        if (BuildersKt.withContext(io3, anonymousClass3, anonymousClass1) != coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        throw th;
                    }
                }
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Throwable th3 = (Throwable) anonymousClass1.L$6;
                        ResultKt.throwOnFailure(objBodyAsChannel);
                        throw th3;
                    }
                    path2 = (Path) anonymousClass1.L$5;
                    path3 = (Path) anonymousClass1.L$4;
                    path4 = (Path) anonymousClass1.L$3;
                    str8 = (String) anonymousClass1.L$2;
                    str7 = (String) anonymousClass1.L$1;
                    str9 = (String) anonymousClass1.L$0;
                    try {
                        ResultKt.throwOnFailure(objBodyAsChannel);
                        ITracer.traceDebug$default(TracerKt.getTracerX(), "DownloadModelBytes has returned output path: " + path3, null, 2, null);
                        return path3;
                    } catch (Throwable th4) {
                        th = th4;
                        io3 = Dispatchers.getIO();
                        anonymousClass3 = new AnonymousClass3(path2, null);
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str9);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(str7);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(str8);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(path4);
                        anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(path3);
                        anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(path2);
                        anonymousClass1.L$6 = th;
                        anonymousClass1.L$7 = null;
                        anonymousClass1.L$8 = null;
                        anonymousClass1.L$9 = null;
                        anonymousClass1.L$10 = null;
                        anonymousClass1.L$11 = null;
                        anonymousClass1.L$12 = null;
                        anonymousClass1.L$13 = null;
                        anonymousClass1.label = 5;
                        if (BuildersKt.withContext(io3, anonymousClass3, anonymousClass1) != coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        throw th;
                    }
                }
                httpResponse = (HttpResponse) anonymousClass1.L$7;
                httpClient = (HttpClient) anonymousClass1.L$6;
                Path path11 = (Path) anonymousClass1.L$5;
                Path path12 = (Path) anonymousClass1.L$4;
                Path path13 = (Path) anonymousClass1.L$3;
                String str13 = (String) anonymousClass1.L$2;
                String str14 = (String) anonymousClass1.L$1;
                String str15 = (String) anonymousClass1.L$0;
                try {
                    ResultKt.throwOnFailure(objBodyAsChannel);
                    path5 = path11;
                    path6 = path12;
                    path4 = path13;
                    str8 = str13;
                    str7 = str14;
                    str9 = str15;
                    HttpClient httpClient3 = httpClient;
                    try {
                        ByteReadChannel byteReadChannel2 = (ByteReadChannel) objBodyAsChannel;
                        io2 = Dispatchers.getIO();
                        path7 = path5;
                        path8 = path6;
                        try {
                            c12312 = new C12312(path5, path6, httpClient3, byteReadChannel2, null);
                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str9);
                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(str7);
                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(str8);
                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(path4);
                            anonymousClass1.L$4 = path8;
                            anonymousClass1.L$5 = path7;
                            anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(httpClient3);
                            anonymousClass1.L$7 = SpillingKt.nullOutSpilledVariable(httpResponse);
                            anonymousClass1.L$8 = SpillingKt.nullOutSpilledVariable(byteReadChannel2);
                            anonymousClass1.label = 4;
                            if (BuildersKt.withContext(io2, c12312, anonymousClass1) != coroutine_suspended) {
                                path2 = path7;
                                path3 = path8;
                                ITracer.traceDebug$default(TracerKt.getTracerX(), "DownloadModelBytes has returned output path: " + path3, null, 2, null);
                                return path3;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            path2 = path7;
                            path3 = path8;
                            io3 = Dispatchers.getIO();
                            anonymousClass3 = new AnonymousClass3(path2, null);
                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str9);
                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(str7);
                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(str8);
                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(path4);
                            anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(path3);
                            anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(path2);
                            anonymousClass1.L$6 = th;
                            anonymousClass1.L$7 = null;
                            anonymousClass1.L$8 = null;
                            anonymousClass1.L$9 = null;
                            anonymousClass1.L$10 = null;
                            anonymousClass1.L$11 = null;
                            anonymousClass1.L$12 = null;
                            anonymousClass1.L$13 = null;
                            anonymousClass1.label = 5;
                            if (BuildersKt.withContext(io3, anonymousClass3, anonymousClass1) != coroutine_suspended) {
                                throw th;
                            }
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        path7 = path5;
                        path8 = path6;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    path2 = path11;
                    path3 = path12;
                    path4 = path13;
                    str8 = str13;
                    str7 = str14;
                    str9 = str15;
                    io3 = Dispatchers.getIO();
                    anonymousClass3 = new AnonymousClass3(path2, null);
                    anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str9);
                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(str7);
                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(str8);
                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(path4);
                    anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(path3);
                    anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(path2);
                    anonymousClass1.L$6 = th;
                    anonymousClass1.L$7 = null;
                    anonymousClass1.L$8 = null;
                    anonymousClass1.L$9 = null;
                    anonymousClass1.L$10 = null;
                    anonymousClass1.L$11 = null;
                    anonymousClass1.L$12 = null;
                    anonymousClass1.L$13 = null;
                    anonymousClass1.label = 5;
                    if (BuildersKt.withContext(io3, anonymousClass3, anonymousClass1) != coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    throw th;
                }
                return coroutine_suspended;
            }
            String str16 = (String) anonymousClass1.L$2;
            str6 = (String) anonymousClass1.L$1;
            str4 = (String) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objBodyAsChannel);
            str5 = str16;
            obj = objBodyAsChannel;
            HttpClient = HttpClientJvmKt.HttpClient(new Function1() { // from class: com.cccis.cccone.xrfmobile.services.aiModelPackage.ModelPackageService$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return ModelPackageService.downloadModelBytes$lambda$0((HttpClientConfig) obj2);
                }
            });
            HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
            HttpRequestKt.url(httpRequestBuilder, str4);
            BodyProgressKt.onDownload(httpRequestBuilder, new ProgressListener() { // from class: com.cccis.cccone.xrfmobile.services.aiModelPackage.ModelPackageService$downloadModelBytes$response$1$1
                @Override // io.ktor.client.content.ProgressListener
                public final Object onProgress(long j, Long l, Continuation<? super Unit> continuation2) {
                    long jLongValue = l != null ? l.longValue() : 0L;
                    if (jLongValue > 0) {
                        float f = (j / jLongValue) * 100.0f;
                        ITracer.traceDebug$default(TracerKt.getTracerX(), "Download progress: " + f, null, 2, null);
                    }
                    return Unit.INSTANCE;
                }
            });
            httpRequestBuilder.setMethod(HttpMethod.Get);
            HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, HttpClient);
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str4);
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(str6);
            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(str5);
            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(path);
            anonymousClass1.L$4 = Path;
            anonymousClass1.L$5 = Path2;
            anonymousClass1.L$6 = HttpClient;
            anonymousClass1.L$7 = SpillingKt.nullOutSpilledVariable(HttpClient);
            anonymousClass1.L$8 = SpillingKt.nullOutSpilledVariable(str4);
            anonymousClass1.L$9 = SpillingKt.nullOutSpilledVariable(HttpClient);
            anonymousClass1.L$10 = SpillingKt.nullOutSpilledVariable(HttpClient);
            anonymousClass1.L$11 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
            anonymousClass1.L$12 = SpillingKt.nullOutSpilledVariable(HttpClient);
            anonymousClass1.L$13 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
            anonymousClass1.I$0 = 0;
            anonymousClass1.I$1 = 0;
            anonymousClass1.I$2 = 0;
            anonymousClass1.I$3 = 0;
            anonymousClass1.label = 2;
            Object objExecute = httpStatement.execute(anonymousClass1);
            if (objExecute != coroutine_suspended) {
                str10 = str4;
                path4 = path;
                str11 = str5;
                objBodyAsChannel = objExecute;
                str7 = str6;
                httpClient = HttpClient;
                httpResponse = (HttpResponse) objBodyAsChannel;
                if (HttpStatusCodeKt.isSuccess(httpResponse.getStatus())) {
                    httpClient.close();
                    throw new ModelPackageServiceError.GenericError("Failed to download model package bytes (HTTP " + httpResponse.getStatus().getValue() + ")", null, 2, null);
                }
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str10);
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(str7);
                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(str11);
                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(path4);
                anonymousClass1.L$4 = Path;
                anonymousClass1.L$5 = Path2;
                anonymousClass1.L$6 = httpClient;
                anonymousClass1.L$7 = SpillingKt.nullOutSpilledVariable(httpResponse);
                anonymousClass1.L$8 = null;
                anonymousClass1.L$9 = null;
                anonymousClass1.L$10 = null;
                anonymousClass1.L$11 = null;
                anonymousClass1.L$12 = null;
                anonymousClass1.L$13 = null;
                anonymousClass1.label = 3;
                objBodyAsChannel = HttpResponseKt.bodyAsChannel(httpResponse, anonymousClass1);
                if (objBodyAsChannel != coroutine_suspended) {
                    path5 = Path2;
                    path6 = Path;
                    str8 = str11;
                    str9 = str10;
                    HttpClient httpClient4 = httpClient;
                    ByteReadChannel byteReadChannel3 = (ByteReadChannel) objBodyAsChannel;
                    io2 = Dispatchers.getIO();
                    path7 = path5;
                    path8 = path6;
                    c12312 = new C12312(path5, path6, httpClient4, byteReadChannel3, null);
                    anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str9);
                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(str7);
                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(str8);
                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(path4);
                    anonymousClass1.L$4 = path8;
                    anonymousClass1.L$5 = path7;
                    anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(httpClient4);
                    anonymousClass1.L$7 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    anonymousClass1.L$8 = SpillingKt.nullOutSpilledVariable(byteReadChannel3);
                    anonymousClass1.label = 4;
                    if (BuildersKt.withContext(io2, c12312, anonymousClass1) != coroutine_suspended) {
                        path2 = path7;
                        path3 = path8;
                        ITracer.traceDebug$default(TracerKt.getTracerX(), "DownloadModelBytes has returned output path: " + path3, null, 2, null);
                        return path3;
                    }
                }
            }
        } catch (Throwable th8) {
            th = th8;
            str7 = str6;
            path2 = Path2;
            path3 = Path;
            str8 = str5;
            str9 = str4;
            path4 = path;
            io3 = Dispatchers.getIO();
            anonymousClass3 = new AnonymousClass3(path2, null);
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str9);
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(str7);
            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(str8);
            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(path4);
            anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(path3);
            anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(path2);
            anonymousClass1.L$6 = th;
            anonymousClass1.L$7 = null;
            anonymousClass1.L$8 = null;
            anonymousClass1.L$9 = null;
            anonymousClass1.L$10 = null;
            anonymousClass1.L$11 = null;
            anonymousClass1.L$12 = null;
            anonymousClass1.L$13 = null;
            anonymousClass1.label = 5;
            if (BuildersKt.withContext(io3, anonymousClass3, anonymousClass1) != coroutine_suspended) {
                return coroutine_suspended;
            }
            throw th;
        }
        path = (Path) obj;
        Path = PathsKt.Path(path, str5 + ".download.bin");
        Path2 = PathsKt.Path(path, str5 + ".download." + Clock.System.INSTANCE.now().toEpochMilliseconds() + ".partial.bin");
        return coroutine_suspended;
    }

    static final Unit downloadModelBytes$lambda$0(HttpClientConfig HttpClient) {
        Intrinsics.checkNotNullParameter(HttpClient, "$this$HttpClient");
        HttpClient.install(HttpTimeoutKt.getHttpTimeout(), new Function1() { // from class: com.cccis.cccone.xrfmobile.services.aiModelPackage.ModelPackageService$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ModelPackageService.downloadModelBytes$lambda$0$0((HttpTimeoutConfig) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit downloadModelBytes$lambda$0$0(HttpTimeoutConfig install) {
        Intrinsics.checkNotNullParameter(install, "$this$install");
        install.setRequestTimeoutMillis(300000L);
        install.setConnectTimeoutMillis(300000L);
        install.setSocketTimeoutMillis(300000L);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.xrfmobile.services.aiModelPackage.ModelPackageService$downloadModelBytes$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ModelPackageService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.xrfmobile.services.aiModelPackage.ModelPackageService$downloadModelBytes$2", f = "ModelPackageService.kt", i = {0, 0, 0}, l = {161}, m = "invokeSuspend", n = {"sink", "buffer", "$i$a$-use-ModelPackageService$downloadModelBytes$2$1"}, nl = {Token.LETEXPR}, s = {"L$3", "L$4", "I$0"}, v = 2)
    static final class C12312 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ByteReadChannel $channel;
        final /* synthetic */ HttpClient $downloadClient;
        final /* synthetic */ Path $finalPath;
        final /* synthetic */ Path $tempPath;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12312(Path path, Path path2, HttpClient httpClient, ByteReadChannel byteReadChannel, Continuation<? super C12312> continuation) {
            super(2, continuation);
            this.$tempPath = path;
            this.$finalPath = path2;
            this.$downloadClient = httpClient;
            this.$channel = byteReadChannel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C12312(this.$tempPath, this.$finalPath, this.$downloadClient, this.$channel, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C12312) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x007b A[Catch: all -> 0x0032, TRY_LEAVE, TryCatch #1 {all -> 0x0032, blocks: (B:6:0x0026, B:15:0x0075, B:17:0x007b, B:27:0x00b0, B:14:0x0053), top: B:49:0x000c }] */
        /* JADX WARN: Code duplicated, block: B:19:0x0090 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:20:0x0091  */
        /* JADX WARN: Code duplicated, block: B:23:0x00a2 A[Catch: all -> 0x00ad, TRY_LEAVE, TryCatch #4 {all -> 0x00ad, blocks: (B:21:0x009a, B:23:0x00a2), top: B:53:0x009a }] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0091 -> B:53:0x009a). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                Method dump skipped, instruction units count: 318
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.xrfmobile.services.aiModelPackage.ModelPackageService.C12312.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.xrfmobile.services.aiModelPackage.ModelPackageService$downloadModelBytes$3, reason: invalid class name */
    /* JADX INFO: compiled from: ModelPackageService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.xrfmobile.services.aiModelPackage.ModelPackageService$downloadModelBytes$3", f = "ModelPackageService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Path $tempPath;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(Path path, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$tempPath = path;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$tempPath, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (FileSystemJvmKt.SystemFileSystem.exists(this.$tempPath)) {
                FileSystemJvmKt.SystemFileSystem.delete(this.$tempPath, false);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.xrfmobile.services.aiModelPackage.ModelPackageService$decryptModelPackage$2, reason: invalid class name */
    /* JADX INFO: compiled from: ModelPackageService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.xrfmobile.services.aiModelPackage.ModelPackageService$decryptModelPackage$2", f = "ModelPackageService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $deleteInputFile;
        final /* synthetic */ Path $inputPath;
        final /* synthetic */ String $modelPackageKey;
        final /* synthetic */ Path $outputPath;
        int label;
        final /* synthetic */ ModelPackageService this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Path path, Path path2, ModelPackageService modelPackageService, String str, boolean z, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$inputPath = path;
            this.$outputPath = path2;
            this.this$0 = modelPackageService;
            this.$modelPackageKey = str;
            this.$deleteInputFile = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$inputPath, this.$outputPath, this.this$0, this.$modelPackageKey, this.$deleteInputFile, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws ModelPackageServiceError.DecryptionFailed {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                ITracer.traceDebug$default(TracerKt.getTracerX(), "Decrypting model: inputPath: " + this.$inputPath + ", outputPath: " + this.$outputPath, null, 2, null);
                this.this$0.cryptoService.decryptFromDisk(this.$inputPath.toString(), this.$outputPath.toString(), this.$modelPackageKey);
                ITracer.traceDebug$default(TracerKt.getTracerX(), "Decrypted model successfully", null, 2, null);
                if (this.$deleteInputFile) {
                    ITracer.traceDebug$default(TracerKt.getTracerX(), "Removing encrypted model file: " + this.$inputPath, null, 2, null);
                    FileSystem.delete$default(FileSystemJvmKt.SystemFileSystem, this.$inputPath, false, 2, null);
                }
                return Unit.INSTANCE;
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                throw new ModelPackageServiceError.DecryptionFailed("Failed to decrypt model package", e2);
            }
        }
    }

    @Override // com.cccis.cccone.xrfmobile.services.aiModelPackage.IModelPackageService
    public Object decryptModelPackage(Path path, Path path2, String str, boolean z, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(path, path2, this, str, z, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.xrfmobile.services.aiModelPackage.ModelPackageService$decryptModelPackageInMemory$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ModelPackageService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0012\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.xrfmobile.services.aiModelPackage.ModelPackageService$decryptModelPackageInMemory$2", f = "ModelPackageService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C12302 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super byte[]>, Object> {
        final /* synthetic */ boolean $deleteInputFile;
        final /* synthetic */ Path $inputPath;
        final /* synthetic */ String $modelPackageKey;
        int label;
        final /* synthetic */ ModelPackageService this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12302(Path path, ModelPackageService modelPackageService, String str, boolean z, Continuation<? super C12302> continuation) {
            super(2, continuation);
            this.$inputPath = path;
            this.this$0 = modelPackageService;
            this.$modelPackageKey = str;
            this.$deleteInputFile = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C12302(this.$inputPath, this.this$0, this.$modelPackageKey, this.$deleteInputFile, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super byte[]> continuation) {
            return ((C12302) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws ModelPackageServiceError.DecryptionFailed {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                ITracer.traceDebug$default(TracerKt.getTracerX(), "Decrypting model: inputPath: " + this.$inputPath, null, 2, null);
                long jM13528markNowz9LOYto = TimeSource.Monotonic.INSTANCE.m13528markNowz9LOYto();
                Source sourceBuffered = CoreKt.buffered(FileSystemJvmKt.SystemFileSystem.source(PathsKt.Path(this.$inputPath, new String[0])));
                Path path = this.$inputPath;
                ModelPackageService modelPackageService = this.this$0;
                String str = this.$modelPackageKey;
                boolean z = this.$deleteInputFile;
                try {
                    byte[] byteArray = SourcesKt.readByteArray(sourceBuffered);
                    ITracer.traceDebug$default(TracerKt.getTracerX(), "Read encrypted model bytes from disk in " + Duration.m13422getInWholeMillisecondsimpl(TimeSource.Monotonic.ValueTimeMark.m13533elapsedNowUwyO8pc(jM13528markNowz9LOYto)) + "ms: inputPath: " + path + ", size=" + byteArray.length, null, 2, null);
                    byte[] bArrDecrypt = modelPackageService.cryptoService.decrypt(byteArray, str);
                    if (z) {
                        ITracer.traceDebug$default(TracerKt.getTracerX(), "Removing encrypted model file: " + path, null, 2, null);
                        FileSystem.delete$default(FileSystemJvmKt.SystemFileSystem, path, false, 2, null);
                    }
                    AutoCloseableKt.closeFinally(sourceBuffered, null);
                    return bArrDecrypt;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AutoCloseableKt.closeFinally(sourceBuffered, th);
                        throw th2;
                    }
                }
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                throw new ModelPackageServiceError.DecryptionFailed("Failed to decrypt model package", e2);
            }
        }
    }

    @Override // com.cccis.cccone.xrfmobile.services.aiModelPackage.IModelPackageService
    public Object decryptModelPackageInMemory(Path path, String str, boolean z, Continuation<? super byte[]> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C12302(path, this, str, z, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object tryParseProblemDetails(CCCHttpException cCCHttpException, Continuation<? super Throwable> continuation) {
        C12331 c12331;
        Object objM12054constructorimpl;
        HttpResponse response;
        if (continuation instanceof C12331) {
            c12331 = (C12331) continuation;
            if ((c12331.label & Integer.MIN_VALUE) != 0) {
                c12331.label -= Integer.MIN_VALUE;
            } else {
                c12331 = new C12331(continuation);
            }
        } else {
            c12331 = new C12331(continuation);
        }
        Object objBodyAsText$default = c12331.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c12331.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objBodyAsText$default);
                Result.Companion companion = Result.INSTANCE;
                ModelPackageService modelPackageService = this;
                Throwable cause = cCCHttpException.getCause();
                ClientRequestException clientRequestException = cause instanceof ClientRequestException ? (ClientRequestException) cause : null;
                if (clientRequestException != null && (response = clientRequestException.getResponse()) != null) {
                    c12331.L$0 = SpillingKt.nullOutSpilledVariable(cCCHttpException);
                    c12331.L$1 = SpillingKt.nullOutSpilledVariable(this);
                    c12331.I$0 = 0;
                    c12331.label = 1;
                    objBodyAsText$default = HttpResponseKt.bodyAsText$default(response, null, c12331, 1, null);
                    if (objBodyAsText$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return null;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i2 = c12331.I$0;
            ResultKt.throwOnFailure(objBodyAsText$default);
            String str = (String) objBodyAsText$default;
            if (str == null) {
                return null;
            }
            Json json = problemDetailsJson;
            json.getSerializersModule();
            objM12054constructorimpl = Result.m12054constructorimpl(new ProblemDetailsException((GetModelPackageAttachmentBadRequestProblemDetails) json.decodeFromString(GetModelPackageAttachmentBadRequestProblemDetails.INSTANCE.serializer(), str)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM12054constructorimpl = Result.m12054constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m12060isFailureimpl(objM12054constructorimpl)) {
            return null;
        }
        return objM12054constructorimpl;
    }

    /* JADX INFO: compiled from: ModelPackageService.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/aiModelPackage/ModelPackageService$ProblemDetailsException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "details", "Lcom/cccis/cccone/xrfmobile/services/aiModelPackage/GetModelPackageAttachmentBadRequestProblemDetails;", "<init>", "(Lcom/cccis/cccone/xrfmobile/services/aiModelPackage/GetModelPackageAttachmentBadRequestProblemDetails;)V", "services"}, k = 1, mv = {2, 3, 0}, xi = 48)
    private static final class ProblemDetailsException extends Exception {
        public ProblemDetailsException(GetModelPackageAttachmentBadRequestProblemDetails details) {
            Intrinsics.checkNotNullParameter(details, "details");
            StringBuilder sb = new StringBuilder("400 Bad Request");
            String title = details.getTitle();
            if (title != null) {
                sb.append(": " + title);
            }
            String detail = details.getDetail();
            if (detail != null) {
                sb.append(" — " + detail);
            }
            super(sb.toString());
        }
    }

    /* JADX INFO: compiled from: ModelPackageService.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/aiModelPackage/ModelPackageService$Companion;", "", "<init>", "()V", "problemDetailsJson", "Lkotlinx/serialization/json/Json;", "getProblemDetailsJson", "()Lkotlinx/serialization/json/Json;", "services"}, k = 1, mv = {2, 3, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Json getProblemDetailsJson() {
            return ModelPackageService.problemDetailsJson;
        }
    }

    static final Unit problemDetailsJson$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }
}
