package com.cccis.cccone.xrfmobile.services.keyVault;

import com.cccis.cccone.xrfmobile.services.data.base.DataServiceBase;
import com.cccis.cccone.xrfmobile.services.environment.IEnvironmentSettingsService;
import io.ktor.http.URLBuilder;
import io.ktor.http.URLBuilderKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: ModelAccessTokenService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010\rR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/keyVault/ModelAccessTokenService;", "Lcom/cccis/cccone/xrfmobile/services/data/base/DataServiceBase;", "Lcom/cccis/cccone/xrfmobile/services/keyVault/IModelAccessTokenService;", "environmentSettingsService", "Lcom/cccis/cccone/xrfmobile/services/environment/IEnvironmentSettingsService;", "<init>", "(Lcom/cccis/cccone/xrfmobile/services/environment/IEnvironmentSettingsService;)V", "oneCoreBaseUrl", "", "getModelAccessToken", "Lcom/cccis/cccone/xrfmobile/services/keyVault/ModelAccessTokenResponse;", "type", "Lcom/cccis/cccone/xrfmobile/services/keyVault/FusionAIModelType;", "(Lcom/cccis/cccone/xrfmobile/services/keyVault/FusionAIModelType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "services"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ModelAccessTokenService extends DataServiceBase implements IModelAccessTokenService {
    private final String oneCoreBaseUrl;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ModelAccessTokenService(IEnvironmentSettingsService environmentSettingsService) {
        super(environmentSettingsService);
        Intrinsics.checkNotNullParameter(environmentSettingsService, "environmentSettingsService");
        this.oneCoreBaseUrl = environmentSettingsService.getSelectedEnvironment().getOneCoreConfig().getBaseUrl();
    }

    /* JADX INFO: renamed from: com.cccis.cccone.xrfmobile.services.keyVault.ModelAccessTokenService$getModelAccessToken$2, reason: invalid class name */
    /* JADX INFO: compiled from: ModelAccessTokenService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/xrfmobile/services/keyVault/ModelAccessTokenResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.xrfmobile.services.keyVault.ModelAccessTokenService$getModelAccessToken$2", f = "ModelAccessTokenService.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {136, 137}, m = "invokeSuspend", n = {"appViewModel", "httpClient", "$this$use$iv", "client", "$this$post$iv", "urlString$iv", "$completion$iv", "$this$post$iv$iv", "builder$iv$iv", "$this$request$iv$iv$iv", "builder$iv$iv$iv", "repairFacilityId", "$i$f$use", "$i$a$-use-ModelAccessTokenService$getModelAccessToken$2$response$1", "$i$f$post", "$i$f$post", "$i$f$request", "appViewModel", "httpClient", "$this$use$iv", "client", "$this$body$iv", "$completion$iv", "repairFacilityId", "$i$f$use", "$i$a$-use-ModelAccessTokenService$getModelAccessToken$2$response$1", "$i$f$body"}, nl = {135, 71}, s = {"L$0", "L$1", "L$2", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "L$0", "L$1", "L$2", "L$4", "L$5", "L$6", "I$0", "I$1", "I$2", "I$3"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ModelAccessTokenResponse>, Object> {
        final /* synthetic */ FusionAIModelType $type;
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(FusionAIModelType fusionAIModelType, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$type = fusionAIModelType;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ModelAccessTokenService.this.new AnonymousClass2(this.$type, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ModelAccessTokenResponse> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:47:0x0219, code lost:
        
            if (r2 == r0) goto L48;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r17) throws com.cccis.cccone.xrfmobile.services.keyVault.ModelAccessTokenServiceError {
            /*
                Method dump skipped, instruction units count: 598
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.xrfmobile.services.keyVault.ModelAccessTokenService.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0$0$0(int i, URLBuilder uRLBuilder, URLBuilder uRLBuilder2) {
            URLBuilderKt.appendPathSegments$default(uRLBuilder, new String[]{"rf", String.valueOf(i)}, false, 2, (Object) null);
            return Unit.INSTANCE;
        }
    }

    @Override // com.cccis.cccone.xrfmobile.services.keyVault.IModelAccessTokenService
    public Object getModelAccessToken(FusionAIModelType fusionAIModelType, Continuation<? super ModelAccessTokenResponse> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(fusionAIModelType, null), continuation);
    }
}
