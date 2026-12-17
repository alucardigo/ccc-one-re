package com.cccis.cccone.xrfmobile.services.attachment;

import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeader;
import com.cccis.cccone.xrfmobile.common.services.ISharedBitmapCacheProvider;
import com.cccis.cccone.xrfmobile.core.exceptions.CCCException;
import com.cccis.cccone.xrfmobile.services.data.base.DataServiceBase;
import com.cccis.cccone.xrfmobile.services.environment.IEnvironmentSettingsService;
import com.google.firebase.messaging.Constants;
import external.sdk.pendo.io.mozilla.javascript.Token;
import io.ktor.client.HttpClient;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpStatement;
import io.ktor.client.statement.ReadersKt;
import io.ktor.http.ContentType;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.HttpMethod;
import io.ktor.http.URLBuilder;
import io.ktor.http.URLBuilderKt;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.reflect.TypeInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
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
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: AttachmentService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u000eJ\u001e\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u000eJ\u0016\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010\u0011J&\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0096@¢\u0006\u0002\u0010\u0019J \u0010\u001a\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rH\u0082@¢\u0006\u0002\u0010\u000eJ&\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\rH\u0082@¢\u0006\u0002\u0010\u001dR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/attachment/AttachmentService;", "Lcom/cccis/cccone/xrfmobile/services/attachment/IAttachmentService;", "Lcom/cccis/cccone/xrfmobile/services/data/base/DataServiceBase;", "environmentSettingsService", "Lcom/cccis/cccone/xrfmobile/services/environment/IEnvironmentSettingsService;", "<init>", "(Lcom/cccis/cccone/xrfmobile/services/environment/IEnvironmentSettingsService;)V", "baseUrl", "", "downloadImage", "", "guid", "isThumbnail", "", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "downloadBitmap", "downloadPDFAttachment", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateAttachments", "", "workFileId", "", "attachments", "", "Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentHeader;", "(Ljava/lang/Long;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "downloadCachedBitmap", "writeToCache", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "(Ljava/lang/String;[BZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "services"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AttachmentService extends DataServiceBase implements IAttachmentService {
    private final String baseUrl;

    /* JADX INFO: renamed from: com.cccis.cccone.xrfmobile.services.attachment.AttachmentService$downloadCachedBitmap$1, reason: invalid class name */
    /* JADX INFO: compiled from: AttachmentService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.xrfmobile.services.attachment.AttachmentService", f = "AttachmentService.kt", i = {0, 0, 0}, l = {131}, m = "downloadCachedBitmap", n = {"guid", "cacheProvider", "isThumbnail"}, nl = {132}, s = {"L$0", "L$1", "Z$0"}, v = 2)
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
            return AttachmentService.this.downloadCachedBitmap(null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.xrfmobile.services.attachment.AttachmentService$writeToCache$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AttachmentService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.xrfmobile.services.attachment.AttachmentService", f = "AttachmentService.kt", i = {0, 0, 0, 0}, l = {141}, m = "writeToCache", n = {"guid", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "cacheProvider", "isThumbnail"}, nl = {142}, s = {"L$0", "L$1", "L$2", "Z$0"}, v = 2)
    static final class C12371 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C12371(Continuation<? super C12371> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AttachmentService.this.writeToCache(null, null, false, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AttachmentService(IEnvironmentSettingsService environmentSettingsService) {
        super(environmentSettingsService);
        Intrinsics.checkNotNullParameter(environmentSettingsService, "environmentSettingsService");
        this.baseUrl = environmentSettingsService.getSelectedEnvironment().getAttachmentDownloadUrl();
    }

    /* JADX INFO: renamed from: com.cccis.cccone.xrfmobile.services.attachment.AttachmentService$downloadImage$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AttachmentService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0012\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.xrfmobile.services.attachment.AttachmentService$downloadImage$2", f = "AttachmentService.kt", i = {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 3, 3, 3, 3}, l = {32, Token.DEBUGGER, 47, 50}, m = "invokeSuspend", n = {"urlString", "httpClient", "$this$use$iv", "httpClient", "$this$get$iv", "urlString$iv", "$completion$iv", "$this$get$iv$iv", "$this$get$iv$iv$iv", "builder$iv$iv$iv", "$this$request$iv$iv$iv$iv", "builder$iv$iv$iv$iv", "$i$f$use", "$i$a$-use-AttachmentService$downloadImage$2$response$1", "$i$f$get", "$i$f$get", "$i$f$get", "$i$f$request", "urlString", "httpClient", "response", "urlString", "httpClient", "response", Constants.ScionAnalytics.MessageType.DATA_MESSAGE}, nl = {33, Token.WITHEXPR, 50, 51}, s = {"L$0", "L$1", "L$2", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"}, v = 2)
    static final class C12342 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super byte[]>, Object> {
        final /* synthetic */ String $guid;
        final /* synthetic */ boolean $isThumbnail;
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
        Object L$12;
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
        C12342(String str, boolean z, Continuation<? super C12342> continuation) {
            super(2, continuation);
            this.$guid = str;
            this.$isThumbnail = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AttachmentService.this.new C12342(this.$guid, this.$isThumbnail, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super byte[]> continuation) {
            return ((C12342) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:47:0x01c6  */
        /* JADX WARN: Code duplicated, block: B:48:0x01c7  */
        /* JADX WARN: Code duplicated, block: B:52:0x01f4 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            String str;
            Scope rootScope;
            Class<HttpClient> cls;
            AutoCloseable autoCloseable;
            String str2;
            HttpClient httpClient;
            HttpResponse httpResponse;
            Object rawBytes;
            HttpResponse httpResponse2;
            HttpClient httpClient2;
            String str3;
            byte[] bArr;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = AttachmentService.this.downloadCachedBitmap(this.$guid, this.$isThumbnail, this);
                    if (obj != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i != 1) {
                    if (i == 2) {
                        autoCloseable = (AutoCloseable) this.L$3;
                        httpClient = (HttpClient) this.L$1;
                        str2 = (String) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            httpResponse = (HttpResponse) obj;
                            AutoCloseableKt.closeFinally(autoCloseable, null);
                            this.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(httpClient);
                            this.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                            this.L$3 = null;
                            this.L$4 = null;
                            this.L$5 = null;
                            this.L$6 = null;
                            this.L$7 = null;
                            this.L$8 = null;
                            this.L$9 = null;
                            this.L$10 = null;
                            this.L$11 = null;
                            this.L$12 = null;
                            this.label = 3;
                            rawBytes = ReadersKt.readRawBytes(httpResponse, this);
                            if (rawBytes == coroutine_suspended) {
                                httpResponse2 = httpResponse;
                                obj = rawBytes;
                                httpClient2 = httpClient;
                                str3 = str2;
                            }
                            return coroutine_suspended;
                        } catch (Throwable th) {
                            th = th;
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                AutoCloseableKt.closeFinally(autoCloseable, th);
                                throw th2;
                            }
                        }
                    }
                    if (i != 3) {
                        if (i != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        byte[] bArr2 = (byte[]) this.L$3;
                        ResultKt.throwOnFailure(obj);
                        return bArr2;
                    }
                    httpResponse2 = (HttpResponse) this.L$2;
                    httpClient2 = (HttpClient) this.L$1;
                    str3 = (String) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    bArr = (byte[]) obj;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(str3);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(httpClient2);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse2);
                    this.L$3 = bArr;
                    this.label = 4;
                    if (AttachmentService.this.writeToCache(this.$guid, bArr, this.$isThumbnail, this) != coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return bArr;
                }
                ResultKt.throwOnFailure(obj);
                byte[] bArr3 = (byte[]) obj;
                if (bArr3 != null) {
                    return bArr3;
                }
                boolean z = this.$isThumbnail;
                AttachmentService attachmentService = AttachmentService.this;
                if (z) {
                    str = attachmentService.baseUrl + "/api/rfmobile/attachment/thumbnail/";
                } else {
                    str = attachmentService.baseUrl + "/api/rfmobile/attachment/image/";
                }
                KoinComponent koinComponent = AttachmentService.this;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                    cls = HttpClient.class;
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                    cls = HttpClient.class;
                }
                HttpClient httpClient3 = (HttpClient) rootScope.get(Reflection.getOrCreateKotlinClass(cls), null, null);
                HttpClient httpClient4 = httpClient3;
                final String str4 = this.$guid;
                HttpClient httpClient5 = httpClient4;
                try {
                    HttpClient httpClient6 = httpClient5;
                    HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
                    HttpRequestKt.url(httpRequestBuilder, str);
                    HttpMessagePropertiesKt.contentType(httpRequestBuilder, ContentType.Application.INSTANCE.getJson());
                    httpRequestBuilder.url(new Function2() { // from class: com.cccis.cccone.xrfmobile.services.attachment.AttachmentService$downloadImage$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return AttachmentService.C12342.invokeSuspend$lambda$0$0$0(str4, (URLBuilder) obj2, (URLBuilder) obj3);
                        }
                    });
                    httpRequestBuilder.setMethod(HttpMethod.Get);
                    HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient6);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(httpClient3);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(httpClient4);
                    this.L$3 = httpClient5;
                    this.L$4 = SpillingKt.nullOutSpilledVariable(httpClient6);
                    this.L$5 = SpillingKt.nullOutSpilledVariable(httpClient6);
                    this.L$6 = SpillingKt.nullOutSpilledVariable(str);
                    this.L$7 = SpillingKt.nullOutSpilledVariable(this);
                    this.L$8 = SpillingKt.nullOutSpilledVariable(httpClient6);
                    this.L$9 = SpillingKt.nullOutSpilledVariable(httpClient6);
                    this.L$10 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                    this.L$11 = SpillingKt.nullOutSpilledVariable(httpClient6);
                    this.L$12 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                    this.I$0 = 0;
                    this.I$1 = 0;
                    this.I$2 = 0;
                    this.I$3 = 0;
                    this.I$4 = 0;
                    this.I$5 = 0;
                    this.label = 2;
                    Object objExecute = httpStatement.execute(this);
                    if (objExecute != coroutine_suspended) {
                        str2 = str;
                        obj = objExecute;
                        httpClient = httpClient3;
                        autoCloseable = httpClient5;
                        httpResponse = (HttpResponse) obj;
                        AutoCloseableKt.closeFinally(autoCloseable, null);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(httpClient);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse);
                        this.L$3 = null;
                        this.L$4 = null;
                        this.L$5 = null;
                        this.L$6 = null;
                        this.L$7 = null;
                        this.L$8 = null;
                        this.L$9 = null;
                        this.L$10 = null;
                        this.L$11 = null;
                        this.L$12 = null;
                        this.label = 3;
                        rawBytes = ReadersKt.readRawBytes(httpResponse, this);
                        if (rawBytes == coroutine_suspended) {
                            httpResponse2 = httpResponse;
                            obj = rawBytes;
                            httpClient2 = httpClient;
                            str3 = str2;
                            bArr = (byte[]) obj;
                            this.L$0 = SpillingKt.nullOutSpilledVariable(str3);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(httpClient2);
                            this.L$2 = SpillingKt.nullOutSpilledVariable(httpResponse2);
                            this.L$3 = bArr;
                            this.label = 4;
                            if (AttachmentService.this.writeToCache(this.$guid, bArr, this.$isThumbnail, this) != coroutine_suspended) {
                                return bArr;
                            }
                        }
                    }
                    return coroutine_suspended;
                } catch (Throwable th3) {
                    th = th3;
                    autoCloseable = httpClient5;
                    throw th;
                }
            } catch (Exception e) {
                throw new CCCException("Unable to download image for guid: " + this.$guid + ".", e);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0$0$0(String str, URLBuilder uRLBuilder, URLBuilder uRLBuilder2) {
            URLBuilderKt.appendPathSegments$default(uRLBuilder, new String[]{str}, false, 2, (Object) null);
            return Unit.INSTANCE;
        }
    }

    @Override // com.cccis.cccone.xrfmobile.services.attachment.IAttachmentService
    public Object downloadImage(String str, boolean z, Continuation<? super byte[]> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C12342(str, z, null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.xrfmobile.services.attachment.AttachmentService$downloadBitmap$2, reason: invalid class name */
    /* JADX INFO: compiled from: AttachmentService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0012\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.xrfmobile.services.attachment.AttachmentService$downloadBitmap$2", f = "AttachmentService.kt", i = {0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 3}, l = {62, Token.DEBUGGER, 72, 75}, m = "invokeSuspend", n = {"thumbnailUrl", "fullsizeUrl", "thumbnailUrl", "fullsizeUrl", "httpClient", "$this$use$iv", "httpClient", "$this$get$iv", "urlString$iv", "$completion$iv", "$this$get$iv$iv", "$this$get$iv$iv$iv", "builder$iv$iv$iv", "$this$request$iv$iv$iv$iv", "builder$iv$iv$iv$iv", "$i$f$use", "$i$a$-use-AttachmentService$downloadBitmap$2$response$1", "$i$f$get", "$i$f$get", "$i$f$get", "$i$f$request", "thumbnailUrl", "fullsizeUrl", "httpClient", "response", "thumbnailUrl", "fullsizeUrl", "httpClient", "response", Constants.ScionAnalytics.MessageType.DATA_MESSAGE}, nl = {63, Token.WITHEXPR, 75, 76}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super byte[]>, Object> {
        final /* synthetic */ String $guid;
        final /* synthetic */ boolean $isThumbnail;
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, boolean z, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$guid = str;
            this.$isThumbnail = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AttachmentService.this.new AnonymousClass2(this.$guid, this.$isThumbnail, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super byte[]> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:48:0x01fe  */
        /* JADX WARN: Code duplicated, block: B:49:0x01ff  */
        /* JADX WARN: Code duplicated, block: B:53:0x0231 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objDownloadCachedBitmap;
            String str;
            String str2;
            Scope rootScope;
            Class<HttpClient> cls;
            HttpClient httpClient;
            Object objExecute;
            HttpClient httpClient2;
            String str3;
            AutoCloseable autoCloseable;
            Throwable th;
            HttpResponse httpResponse;
            Object rawBytes;
            HttpClient httpClient3;
            String str4;
            String str5;
            byte[] bArr;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    String str6 = AttachmentService.this.baseUrl + "/api/rfmobile/attachment/thumbnail/";
                    String str7 = AttachmentService.this.baseUrl + "/api/rfmobile/attachment/image/";
                    this.L$0 = str6;
                    this.L$1 = str7;
                    this.label = 1;
                    objDownloadCachedBitmap = AttachmentService.this.downloadCachedBitmap(this.$guid, this.$isThumbnail, this);
                    if (objDownloadCachedBitmap != coroutine_suspended) {
                        str = str6;
                        str2 = str7;
                    }
                    return coroutine_suspended;
                }
                if (i != 1) {
                    if (i == 2) {
                        autoCloseable = (AutoCloseable) this.L$4;
                        httpClient2 = (HttpClient) this.L$2;
                        str3 = (String) this.L$1;
                        str = (String) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            objExecute = obj;
                            httpResponse = (HttpResponse) objExecute;
                            AutoCloseableKt.closeFinally(autoCloseable, null);
                            this.L$0 = SpillingKt.nullOutSpilledVariable(str);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                            this.L$2 = SpillingKt.nullOutSpilledVariable(httpClient2);
                            this.L$3 = SpillingKt.nullOutSpilledVariable(httpResponse);
                            this.L$4 = null;
                            this.L$5 = null;
                            this.L$6 = null;
                            this.L$7 = null;
                            this.L$8 = null;
                            this.L$9 = null;
                            this.L$10 = null;
                            this.L$11 = null;
                            this.L$12 = null;
                            this.L$13 = null;
                            this.label = 3;
                            rawBytes = ReadersKt.readRawBytes(httpResponse, this);
                            if (rawBytes == coroutine_suspended) {
                                httpClient3 = httpClient2;
                                str4 = str3;
                                str5 = str;
                            }
                            return coroutine_suspended;
                        } catch (Throwable th2) {
                            th = th2;
                            httpClient = autoCloseable;
                            th = th;
                            try {
                                throw th;
                            } catch (Throwable th3) {
                                AutoCloseableKt.closeFinally(httpClient, th);
                                throw th3;
                            }
                        }
                    }
                    if (i != 3) {
                        if (i != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        byte[] bArr2 = (byte[]) this.L$4;
                        ResultKt.throwOnFailure(obj);
                        return bArr2;
                    }
                    HttpResponse httpResponse2 = (HttpResponse) this.L$3;
                    httpClient3 = (HttpClient) this.L$2;
                    str4 = (String) this.L$1;
                    str5 = (String) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    httpResponse = httpResponse2;
                    rawBytes = obj;
                    bArr = (byte[]) rawBytes;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(str5);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(str4);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(httpClient3);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(httpResponse);
                    this.L$4 = bArr;
                    this.label = 4;
                    if (AttachmentService.this.writeToCache(this.$guid, bArr, this.$isThumbnail, this) != coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return bArr;
                }
                str2 = (String) this.L$1;
                String str8 = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
                str = str8;
                objDownloadCachedBitmap = obj;
                byte[] bArr3 = (byte[]) objDownloadCachedBitmap;
                if (bArr3 != null) {
                    return bArr3;
                }
                KoinComponent koinComponent = AttachmentService.this;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                    cls = HttpClient.class;
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                    cls = HttpClient.class;
                }
                HttpClient httpClient4 = (HttpClient) rootScope.get(Reflection.getOrCreateKotlinClass(cls), null, null);
                HttpClient httpClient5 = httpClient4;
                boolean z = this.$isThumbnail;
                final String str9 = this.$guid;
                httpClient = httpClient5;
                try {
                    HttpClient httpClient6 = httpClient;
                    String str10 = z ? str : str2;
                    HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
                    HttpRequestKt.url(httpRequestBuilder, str10);
                    HttpMessagePropertiesKt.contentType(httpRequestBuilder, ContentType.Application.INSTANCE.getJson());
                    httpRequestBuilder.url(new Function2() { // from class: com.cccis.cccone.xrfmobile.services.attachment.AttachmentService$downloadBitmap$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return AttachmentService.AnonymousClass2.invokeSuspend$lambda$0$0$0(str9, (URLBuilder) obj2, (URLBuilder) obj3);
                        }
                    });
                    httpRequestBuilder.setMethod(HttpMethod.Get);
                    HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient6);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(httpClient4);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(httpClient5);
                    this.L$4 = httpClient;
                    this.L$5 = SpillingKt.nullOutSpilledVariable(httpClient6);
                    this.L$6 = SpillingKt.nullOutSpilledVariable(httpClient6);
                    this.L$7 = SpillingKt.nullOutSpilledVariable(str10);
                    this.L$8 = SpillingKt.nullOutSpilledVariable(this);
                    this.L$9 = SpillingKt.nullOutSpilledVariable(httpClient6);
                    this.L$10 = SpillingKt.nullOutSpilledVariable(httpClient6);
                    this.L$11 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                    this.L$12 = SpillingKt.nullOutSpilledVariable(httpClient6);
                    this.L$13 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                    this.I$0 = 0;
                    this.I$1 = 0;
                    this.I$2 = 0;
                    this.I$3 = 0;
                    this.I$4 = 0;
                    this.I$5 = 0;
                    this.label = 2;
                    objExecute = httpStatement.execute(this);
                    if (objExecute != coroutine_suspended) {
                        httpClient2 = httpClient4;
                        str3 = str2;
                        autoCloseable = httpClient;
                        httpResponse = (HttpResponse) objExecute;
                        AutoCloseableKt.closeFinally(autoCloseable, null);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(str);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(httpClient2);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(httpResponse);
                        this.L$4 = null;
                        this.L$5 = null;
                        this.L$6 = null;
                        this.L$7 = null;
                        this.L$8 = null;
                        this.L$9 = null;
                        this.L$10 = null;
                        this.L$11 = null;
                        this.L$12 = null;
                        this.L$13 = null;
                        this.label = 3;
                        rawBytes = ReadersKt.readRawBytes(httpResponse, this);
                        if (rawBytes == coroutine_suspended) {
                            httpClient3 = httpClient2;
                            str4 = str3;
                            str5 = str;
                            bArr = (byte[]) rawBytes;
                            this.L$0 = SpillingKt.nullOutSpilledVariable(str5);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(str4);
                            this.L$2 = SpillingKt.nullOutSpilledVariable(httpClient3);
                            this.L$3 = SpillingKt.nullOutSpilledVariable(httpResponse);
                            this.L$4 = bArr;
                            this.label = 4;
                            if (AttachmentService.this.writeToCache(this.$guid, bArr, this.$isThumbnail, this) != coroutine_suspended) {
                                return bArr;
                            }
                        }
                    }
                    return coroutine_suspended;
                } catch (Throwable th4) {
                    th = th4;
                    th = th;
                    throw th;
                }
            } catch (Exception e) {
                throw new CCCException("Unable to download bitmap for guid: " + this.$guid + ".", e);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0$0$0(String str, URLBuilder uRLBuilder, URLBuilder uRLBuilder2) {
            URLBuilderKt.appendPathSegments$default(uRLBuilder, new String[]{str}, false, 2, (Object) null);
            return Unit.INSTANCE;
        }
    }

    @Override // com.cccis.cccone.xrfmobile.services.attachment.IAttachmentService
    public Object downloadBitmap(String str, boolean z, Continuation<? super byte[]> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(str, z, null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.xrfmobile.services.attachment.AttachmentService$downloadPDFAttachment$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AttachmentService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0012\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.xrfmobile.services.attachment.AttachmentService$downloadPDFAttachment$2", f = "AttachmentService.kt", i = {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 3, 3, 4, 4}, l = {84, Token.DEBUGGER, 96, 96, 97}, m = "invokeSuspend", n = {"httpClient", "$this$use$iv", "httpClient", "$this$get$iv", "urlString$iv", "$completion$iv", "$this$get$iv$iv", "$this$get$iv$iv$iv", "builder$iv$iv$iv", "$this$request$iv$iv$iv$iv", "builder$iv$iv$iv$iv", "$i$f$use", "$i$a$-use-AttachmentService$downloadPDFAttachment$2$response$1", "$i$f$get", "$i$f$get", "$i$f$get", "$i$f$request", "httpClient", "response", "httpClient", "response", "httpClient", "response"}, nl = {85, Token.WITHEXPR, 96, 97, 99}, s = {"L$0", "L$1", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1"}, v = 2)
    static final class C12352 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super byte[]>, Object> {
        final /* synthetic */ String $guid;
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
        C12352(String str, Continuation<? super C12352> continuation) {
            super(2, continuation);
            this.$guid = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AttachmentService.this.new C12352(this.$guid, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super byte[]> continuation) {
            return ((C12352) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:47:0x01b1  */
        /* JADX WARN: Code duplicated, block: B:48:0x01b2  */
        /* JADX WARN: Code duplicated, block: B:51:0x01d0  */
        /* JADX WARN: Code duplicated, block: B:52:0x01d1  */
        /* JADX WARN: Code duplicated, block: B:56:0x01ec A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objDownloadCachedBitmap;
            Scope rootScope;
            Class<HttpClient> cls;
            HttpClient httpClient;
            Object objExecute;
            HttpClient httpClient2;
            AutoCloseable autoCloseable;
            Throwable th;
            HttpResponse httpResponse;
            AttachmentService attachmentService;
            String str;
            Object rawBytes;
            AttachmentService attachmentService2;
            String str2;
            HttpResponse httpResponse2;
            HttpClient httpClient3;
            Object rawBytes2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    objDownloadCachedBitmap = AttachmentService.this.downloadCachedBitmap(this.$guid, false, this);
                    if (objDownloadCachedBitmap != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i != 1) {
                    if (i == 2) {
                        autoCloseable = (AutoCloseable) this.L$2;
                        httpClient2 = (HttpClient) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            objExecute = obj;
                            httpResponse = (HttpResponse) objExecute;
                            AutoCloseableKt.closeFinally(autoCloseable, null);
                            attachmentService = AttachmentService.this;
                            str = this.$guid;
                            this.L$0 = SpillingKt.nullOutSpilledVariable(httpClient2);
                            this.L$1 = httpResponse;
                            this.L$2 = attachmentService;
                            this.L$3 = str;
                            this.L$4 = null;
                            this.L$5 = null;
                            this.L$6 = null;
                            this.L$7 = null;
                            this.L$8 = null;
                            this.L$9 = null;
                            this.L$10 = null;
                            this.L$11 = null;
                            this.label = 3;
                            rawBytes = ReadersKt.readRawBytes(httpResponse, this);
                            if (rawBytes == coroutine_suspended) {
                                attachmentService2 = attachmentService;
                                str2 = str;
                                this.L$0 = SpillingKt.nullOutSpilledVariable(httpClient2);
                                this.L$1 = httpResponse;
                                this.L$2 = null;
                                this.L$3 = null;
                                this.label = 4;
                                if (attachmentService2.writeToCache(str2, (byte[]) rawBytes, false, this) != coroutine_suspended) {
                                    httpResponse2 = httpResponse;
                                    httpClient3 = httpClient2;
                                }
                            }
                            return coroutine_suspended;
                        } catch (Throwable th2) {
                            th = th2;
                            httpClient = autoCloseable;
                            th = th;
                            try {
                                throw th;
                            } catch (Throwable th3) {
                                AutoCloseableKt.closeFinally(httpClient, th);
                                throw th3;
                            }
                        }
                    }
                    if (i == 3) {
                        str2 = (String) this.L$3;
                        AttachmentService attachmentService3 = (AttachmentService) this.L$2;
                        HttpResponse httpResponse3 = (HttpResponse) this.L$1;
                        HttpClient httpClient4 = (HttpClient) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        httpResponse = httpResponse3;
                        httpClient2 = httpClient4;
                        attachmentService2 = attachmentService3;
                        rawBytes = obj;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(httpClient2);
                        this.L$1 = httpResponse;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 4;
                        if (attachmentService2.writeToCache(str2, (byte[]) rawBytes, false, this) != coroutine_suspended) {
                            httpResponse2 = httpResponse;
                            httpClient3 = httpClient2;
                        }
                        return coroutine_suspended;
                    }
                    if (i != 4) {
                        if (i != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    httpResponse2 = (HttpResponse) this.L$1;
                    httpClient3 = (HttpClient) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(httpClient3);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse2);
                    this.label = 5;
                    rawBytes2 = ReadersKt.readRawBytes(httpResponse2, this);
                    if (rawBytes2 != coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return rawBytes2;
                }
                ResultKt.throwOnFailure(obj);
                objDownloadCachedBitmap = obj;
                byte[] bArr = (byte[]) objDownloadCachedBitmap;
                if (bArr != null) {
                    return bArr;
                }
                KoinComponent koinComponent = AttachmentService.this;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                    cls = HttpClient.class;
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                    cls = HttpClient.class;
                }
                HttpClient httpClient5 = (HttpClient) rootScope.get(Reflection.getOrCreateKotlinClass(cls), null, null);
                HttpClient httpClient6 = httpClient5;
                AttachmentService attachmentService4 = AttachmentService.this;
                final String str3 = this.$guid;
                httpClient = httpClient6;
                try {
                    HttpClient httpClient7 = httpClient;
                    String str4 = attachmentService4.baseUrl + "/api/rfmobile/attachment/document/";
                    HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
                    HttpRequestKt.url(httpRequestBuilder, str4);
                    HttpMessagePropertiesKt.contentType(httpRequestBuilder, ContentType.Application.INSTANCE.getJson());
                    httpRequestBuilder.url(new Function2() { // from class: com.cccis.cccone.xrfmobile.services.attachment.AttachmentService$downloadPDFAttachment$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return AttachmentService.C12352.invokeSuspend$lambda$0$0$0(str3, (URLBuilder) obj2, (URLBuilder) obj3);
                        }
                    });
                    httpRequestBuilder.setMethod(HttpMethod.Get);
                    HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient7);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(httpClient5);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(httpClient6);
                    this.L$2 = httpClient;
                    this.L$3 = SpillingKt.nullOutSpilledVariable(httpClient7);
                    this.L$4 = SpillingKt.nullOutSpilledVariable(httpClient7);
                    this.L$5 = SpillingKt.nullOutSpilledVariable(str4);
                    this.L$6 = SpillingKt.nullOutSpilledVariable(this);
                    this.L$7 = SpillingKt.nullOutSpilledVariable(httpClient7);
                    this.L$8 = SpillingKt.nullOutSpilledVariable(httpClient7);
                    this.L$9 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                    this.L$10 = SpillingKt.nullOutSpilledVariable(httpClient7);
                    this.L$11 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                    this.I$0 = 0;
                    this.I$1 = 0;
                    this.I$2 = 0;
                    this.I$3 = 0;
                    this.I$4 = 0;
                    this.I$5 = 0;
                    this.label = 2;
                    objExecute = httpStatement.execute(this);
                    if (objExecute != coroutine_suspended) {
                        httpClient2 = httpClient5;
                        autoCloseable = httpClient;
                        httpResponse = (HttpResponse) objExecute;
                        AutoCloseableKt.closeFinally(autoCloseable, null);
                        attachmentService = AttachmentService.this;
                        str = this.$guid;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(httpClient2);
                        this.L$1 = httpResponse;
                        this.L$2 = attachmentService;
                        this.L$3 = str;
                        this.L$4 = null;
                        this.L$5 = null;
                        this.L$6 = null;
                        this.L$7 = null;
                        this.L$8 = null;
                        this.L$9 = null;
                        this.L$10 = null;
                        this.L$11 = null;
                        this.label = 3;
                        rawBytes = ReadersKt.readRawBytes(httpResponse, this);
                        if (rawBytes == coroutine_suspended) {
                            attachmentService2 = attachmentService;
                            str2 = str;
                            this.L$0 = SpillingKt.nullOutSpilledVariable(httpClient2);
                            this.L$1 = httpResponse;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.label = 4;
                            if (attachmentService2.writeToCache(str2, (byte[]) rawBytes, false, this) != coroutine_suspended) {
                                httpResponse2 = httpResponse;
                                httpClient3 = httpClient2;
                                this.L$0 = SpillingKt.nullOutSpilledVariable(httpClient3);
                                this.L$1 = SpillingKt.nullOutSpilledVariable(httpResponse2);
                                this.label = 5;
                                rawBytes2 = ReadersKt.readRawBytes(httpResponse2, this);
                                if (rawBytes2 != coroutine_suspended) {
                                    return rawBytes2;
                                }
                            }
                        }
                    }
                    return coroutine_suspended;
                } catch (Throwable th4) {
                    th = th4;
                    th = th;
                    throw th;
                }
            } catch (Exception e) {
                throw new CCCException("Unable to download pdf for guid: " + this.$guid + ".", e);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0$0$0(String str, URLBuilder uRLBuilder, URLBuilder uRLBuilder2) {
            URLBuilderKt.appendPathSegments$default(uRLBuilder, new String[]{str}, false, 2, (Object) null);
            return Unit.INSTANCE;
        }
    }

    @Override // com.cccis.cccone.xrfmobile.services.attachment.IAttachmentService
    public Object downloadPDFAttachment(String str, Continuation<? super byte[]> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C12352(str, null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.xrfmobile.services.attachment.AttachmentService$updateAttachments$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AttachmentService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.xrfmobile.services.attachment.AttachmentService$updateAttachments$2", f = "AttachmentService.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {191}, m = "invokeSuspend", n = {"httpClient", "$this$use$iv", "client", "$this$post$iv", "urlString$iv", "$completion$iv", "$this$post$iv$iv", "builder$iv$iv", "$this$request$iv$iv$iv", "builder$iv$iv$iv", "$i$f$use", "$i$a$-use-AttachmentService$updateAttachments$2$1", "$i$f$post", "$i$f$post", "$i$f$request"}, nl = {190}, s = {"L$0", "L$1", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0", "I$1", "I$2", "I$3", "I$4"}, v = 2)
    static final class C12362 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<AttachmentHeader> $attachments;
        final /* synthetic */ Long $workFileId;
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        Object L$0;
        Object L$1;
        Object L$10;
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
        C12362(Long l, List<AttachmentHeader> list, Continuation<? super C12362> continuation) {
            super(2, continuation);
            this.$workFileId = l;
            this.$attachments = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AttachmentService.this.new C12362(this.$workFileId, this.$attachments, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C12362) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws CCCException {
            Scope rootScope;
            Class<HttpClient> cls;
            AutoCloseable autoCloseable;
            KType kTypeTypeOf;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                try {
                    KoinComponent koinComponent = AttachmentService.this;
                    if (koinComponent instanceof KoinScopeComponent) {
                        rootScope = ((KoinScopeComponent) koinComponent).getScope();
                        cls = HttpClient.class;
                    } else {
                        rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                        cls = HttpClient.class;
                    }
                    HttpClient httpClient = (HttpClient) rootScope.get(Reflection.getOrCreateKotlinClass(cls), null, null);
                    HttpClient httpClient2 = httpClient;
                    AttachmentService attachmentService = AttachmentService.this;
                    Long l = this.$workFileId;
                    List<AttachmentHeader> list = this.$attachments;
                    HttpClient httpClient3 = httpClient2;
                    try {
                        HttpClient httpClient4 = httpClient3;
                        String str = attachmentService.baseUrl + "/RFMobileMvcAttachment/batchUpdateHeaders";
                        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
                        httpRequestBuilder.setMethod(HttpMethod.Post);
                        HttpRequestKt.url(httpRequestBuilder, str);
                        HttpMessagePropertiesKt.contentType(httpRequestBuilder, ContentType.Application.INSTANCE.getJson());
                        RFAppHeaderBatchUpdateHeadersRequest rFAppHeaderBatchUpdateHeadersRequest = new RFAppHeaderBatchUpdateHeadersRequest(l, list);
                        if (rFAppHeaderBatchUpdateHeadersRequest instanceof OutgoingContent) {
                            httpRequestBuilder.setBody(rFAppHeaderBatchUpdateHeadersRequest);
                            httpRequestBuilder.setBodyType(null);
                        } else {
                            httpRequestBuilder.setBody(rFAppHeaderBatchUpdateHeadersRequest);
                            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(RFAppHeaderBatchUpdateHeadersRequest.class);
                            try {
                                kTypeTypeOf = Reflection.typeOf(RFAppHeaderBatchUpdateHeadersRequest.class);
                            } catch (Throwable unused) {
                                kTypeTypeOf = null;
                            }
                            httpRequestBuilder.setBodyType(new TypeInfo(orCreateKotlinClass, kTypeTypeOf));
                        }
                        httpRequestBuilder.setMethod(HttpMethod.Post);
                        HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient4);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(httpClient);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(httpClient2);
                        this.L$2 = httpClient3;
                        this.L$3 = SpillingKt.nullOutSpilledVariable(httpClient4);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(httpClient4);
                        this.L$5 = SpillingKt.nullOutSpilledVariable(str);
                        this.L$6 = SpillingKt.nullOutSpilledVariable(this);
                        this.L$7 = SpillingKt.nullOutSpilledVariable(httpClient4);
                        this.L$8 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                        this.L$9 = SpillingKt.nullOutSpilledVariable(httpClient4);
                        this.L$10 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                        this.I$0 = 0;
                        this.I$1 = 0;
                        this.I$2 = 0;
                        this.I$3 = 0;
                        this.I$4 = 0;
                        this.label = 1;
                        obj = httpStatement.execute(this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        autoCloseable = httpClient3;
                    } catch (Throwable th) {
                        th = th;
                        autoCloseable = httpClient3;
                        throw th;
                    }
                } catch (Exception e) {
                    throw new CCCException("Unable to update attachment headers.", e);
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                autoCloseable = (AutoCloseable) this.L$2;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        AutoCloseableKt.closeFinally(autoCloseable, th);
                        throw th3;
                    }
                }
            }
            AutoCloseableKt.closeFinally(autoCloseable, null);
            return Unit.INSTANCE;
        }
    }

    @Override // com.cccis.cccone.xrfmobile.services.attachment.IAttachmentService
    public Object updateAttachments(Long l, List<AttachmentHeader> list, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C12362(l, list, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object downloadCachedBitmap(String str, boolean z, Continuation<? super byte[]> continuation) {
        AnonymousClass1 anonymousClass1;
        Scope rootScope;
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                boolean z2 = anonymousClass1.Z$0;
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            AttachmentService attachmentService = this;
            if (attachmentService instanceof KoinScopeComponent) {
                rootScope = ((KoinScopeComponent) attachmentService).getScope();
            } else {
                rootScope = attachmentService.getKoin().getScopeRegistry().getRootScope();
            }
            ISharedBitmapCacheProvider iSharedBitmapCacheProvider = (ISharedBitmapCacheProvider) rootScope.get(Reflection.getOrCreateKotlinClass(ISharedBitmapCacheProvider.class), null, null);
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str);
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(iSharedBitmapCacheProvider);
            anonymousClass1.Z$0 = z;
            anonymousClass1.label = 1;
            Object objDownloadBitmap = iSharedBitmapCacheProvider.downloadBitmap(str, z, anonymousClass1);
            return objDownloadBitmap == coroutine_suspended ? coroutine_suspended : objDownloadBitmap;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object writeToCache(String str, byte[] bArr, boolean z, Continuation<? super Unit> continuation) {
        C12371 c12371;
        Scope rootScope;
        if (continuation instanceof C12371) {
            c12371 = (C12371) continuation;
            if ((c12371.label & Integer.MIN_VALUE) != 0) {
                c12371.label -= Integer.MIN_VALUE;
            } else {
                c12371 = new C12371(continuation);
            }
        } else {
            c12371 = new C12371(continuation);
        }
        Object obj = c12371.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c12371.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AttachmentService attachmentService = this;
                if (attachmentService instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) attachmentService).getScope();
                } else {
                    rootScope = attachmentService.getKoin().getScopeRegistry().getRootScope();
                }
                ISharedBitmapCacheProvider iSharedBitmapCacheProvider = (ISharedBitmapCacheProvider) rootScope.get(Reflection.getOrCreateKotlinClass(ISharedBitmapCacheProvider.class), null, null);
                c12371.L$0 = SpillingKt.nullOutSpilledVariable(str);
                c12371.L$1 = SpillingKt.nullOutSpilledVariable(bArr);
                c12371.L$2 = SpillingKt.nullOutSpilledVariable(iSharedBitmapCacheProvider);
                c12371.Z$0 = z;
                c12371.label = 1;
                if (iSharedBitmapCacheProvider.writeToCache(str, bArr, z, c12371) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                boolean z2 = c12371.Z$0;
                ResultKt.throwOnFailure(obj);
            }
        } catch (Exception unused) {
        }
        return Unit.INSTANCE;
    }
}
