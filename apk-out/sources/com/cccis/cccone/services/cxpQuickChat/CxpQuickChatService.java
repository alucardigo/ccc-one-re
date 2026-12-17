package com.cccis.cccone.services.cxpQuickChat;

import com.cccis.cccone.p002domainobjects.CxpQuickChatResponse;
import com.cccis.cccone.services.workfile.GlobalErrors;
import com.cccis.cccone.services.workfile.QuickChatError;
import com.cccis.cccone.services.workfile.QuickChatErrorType;
import com.cccis.framework.core.common.exceptions.CCCBusinessLogicException;
import com.cccis.framework.core.common.tools.ExceptionUtilExtensions;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.hildan.krossbow.stomp.headers.HeaderNames;

/* JADX INFO: compiled from: CxpQuickChatService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J>\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/cccis/cccone/services/cxpQuickChat/CxpQuickChatService;", "", "quickChatApi", "Lcom/cccis/cccone/services/cxpQuickChat/CxpQuickChatApi;", "<init>", "(Lcom/cccis/cccone/services/cxpQuickChat/CxpQuickChatApi;)V", "getChatLink", "Lcom/cccis/cccone/services/cxpQuickChat/QuickChatResult;", "carrierCode", "", "claimNumber", "userName", HeaderNames.SESSION, "fullName", "shopLicense", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "interpretException", "Lcom/cccis/cccone/services/workfile/QuickChatError;", "throwable", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CxpQuickChatService {
    public static final int $stable = 8;
    private final CxpQuickChatApi quickChatApi;

    public CxpQuickChatService(CxpQuickChatApi quickChatApi) {
        Intrinsics.checkNotNullParameter(quickChatApi, "quickChatApi");
        this.quickChatApi = quickChatApi;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.cxpQuickChat.CxpQuickChatService$getChatLink$2, reason: invalid class name */
    /* JADX INFO: compiled from: CxpQuickChatService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/services/cxpQuickChat/QuickChatResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.cxpQuickChat.CxpQuickChatService$getChatLink$2", f = "CxpQuickChatService.kt", i = {}, l = {43}, m = "invokeSuspend", n = {}, nl = {52}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super QuickChatResult>, Object> {
        final /* synthetic */ String $carrierCode;
        final /* synthetic */ String $claimNumber;
        final /* synthetic */ String $fullName;
        final /* synthetic */ String $session;
        final /* synthetic */ String $shopLicense;
        final /* synthetic */ String $userName;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, String str2, String str3, String str4, String str5, String str6, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$carrierCode = str;
            this.$claimNumber = str2;
            this.$userName = str3;
            this.$session = str4;
            this.$shopLicense = str5;
            this.$fullName = str6;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CxpQuickChatService.this.new AnonymousClass2(this.$carrierCode, this.$claimNumber, this.$userName, this.$session, this.$shopLicense, this.$fullName, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super QuickChatResult> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object cxpQuickChatLinkAsync$default;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    cxpQuickChatLinkAsync$default = CxpQuickChatApi.getCxpQuickChatLinkAsync$default(CxpQuickChatService.this.quickChatApi, 0, this.$carrierCode, this.$claimNumber, this.$userName, this.$session, 0, this.$shopLicense, this.$fullName, this, 33, null);
                    if (cxpQuickChatLinkAsync$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    cxpQuickChatLinkAsync$default = obj;
                }
                CxpQuickChatResponse cxpQuickChatResponse = (CxpQuickChatResponse) cxpQuickChatLinkAsync$default;
                if (cxpQuickChatResponse.getMessage() != null) {
                    return new QuickChatResult(null, new QuickChatError(QuickChatErrorType.Generic, new CCCBusinessLogicException(cxpQuickChatResponse.getMessage(), null, 0, 6, null), "getQuickChat-API fails to provide a domain object. Object type is " + cxpQuickChatResponse), 1, null);
                }
                return new QuickChatResult(cxpQuickChatResponse.getApplicationLink(), null, 2, null);
            } catch (Throwable th) {
                return new QuickChatResult(null, CxpQuickChatService.this.interpretException(th), 1, null);
            }
        }
    }

    public final Object getChatLink(String str, String str2, String str3, String str4, String str5, String str6, Continuation<? super QuickChatResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(str, str2, str3, str4, str6, str5, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final QuickChatError interpretException(Throwable throwable) {
        if (ExceptionUtilExtensions.INSTANCE.isDeviceOfflineNetworkError(throwable)) {
            return new QuickChatError(GlobalErrors.NetworkError, throwable, null, 4, null);
        }
        return ExceptionUtilExtensions.INSTANCE.isUnauthorizedError(throwable) ? new QuickChatError(GlobalErrors.Unauthed, throwable, null, 4, null) : new QuickChatError(QuickChatErrorType.Generic, throwable, null, 4, null);
    }
}
