package com.cccis.cccone.services.interceptor;

import com.cccis.cccone.views.parts.invoicing.InvoicesUtil;
import com.cccis.cccone.xrfmobile.core.exceptions.CCCException;
import com.cccis.cccone.xrfmobile.services.core.HttpInterceptorConfig;
import com.cccis.cccone.xrfmobile.services.core.IHttpInterceptorClient;
import com.cccis.cccone.xrfmobile.services.core.interceptor.IInterceptorCommand;
import com.cccis.cccone.xrfmobile.services.core.interceptor.InterceptConnectedCommand;
import com.cccis.framework.core.android.tools.DeviceUtil;
import com.cccis.framework.core.android.tools.StringExtensionsKt;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.serialization.JsonSerializer;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.ThreadPoolDispatcherKt;
import okhttp3.internal._UtilCommonKt;

/* JADX INFO: compiled from: InterceptorClient.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010 \u001a\u00020!H\u0096@¢\u0006\u0002\u0010\"J\u000e\u0010#\u001a\u00020!H\u0096@¢\u0006\u0002\u0010\"J\u0018\u0010$\u001a\u0004\u0018\u00010%2\u0006\u0010&\u001a\u00020'H\u0096@¢\u0006\u0002\u0010(R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0015\u0010\b\u001a\u00060\tj\u0002`\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016R\u001a\u0010\u001a\u001a\u00020\u001bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006)"}, d2 = {"Lcom/cccis/cccone/services/interceptor/InterceptorClient;", "Lcom/cccis/cccone/xrfmobile/services/core/IHttpInterceptorClient;", "config", "Lcom/cccis/cccone/xrfmobile/services/core/HttpInterceptorConfig;", "<init>", "(Lcom/cccis/cccone/xrfmobile/services/core/HttpInterceptorConfig;)V", "getConfig", "()Lcom/cccis/cccone/xrfmobile/services/core/HttpInterceptorConfig;", "threadContext", "Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "Lkotlinx/coroutines/CloseableCoroutineDispatcher;", "getThreadContext", "()Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "clientIpAddress", "", "getClientIpAddress", "()Ljava/lang/String;", "connected", "", "getConnected", "()Z", "setConnected", "(Z)V", "connecting", "getConnecting", "setConnecting", "client", "Ljava/net/Socket;", "getClient", "()Ljava/net/Socket;", "setClient", "(Ljava/net/Socket;)V", "close", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "connect", "sendCommand", "", "command", "Lcom/cccis/cccone/xrfmobile/services/core/interceptor/IInterceptorCommand;", "(Lcom/cccis/cccone/xrfmobile/services/core/interceptor/IInterceptorCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InterceptorClient implements IHttpInterceptorClient {
    public static final int $stable = 8;
    public Socket client;
    private final HttpInterceptorConfig config;
    private boolean connected;
    private boolean connecting;
    private final ExecutorCoroutineDispatcher threadContext = ThreadPoolDispatcherKt.newSingleThreadContext("InterceptorClientThread");

    public InterceptorClient(HttpInterceptorConfig httpInterceptorConfig) {
        this.config = httpInterceptorConfig;
    }

    @Override // com.cccis.cccone.xrfmobile.services.core.IHttpInterceptorClient
    public HttpInterceptorConfig getConfig() {
        return this.config;
    }

    public final ExecutorCoroutineDispatcher getThreadContext() {
        return this.threadContext;
    }

    @Override // com.cccis.cccone.xrfmobile.services.core.IHttpInterceptorClient
    public String getClientIpAddress() {
        String hostAddress = getClient().getLocalAddress().getHostAddress();
        return hostAddress == null ? "" : hostAddress;
    }

    public final boolean getConnected() {
        return this.connected;
    }

    public final void setConnected(boolean z) {
        this.connected = z;
    }

    public final boolean getConnecting() {
        return this.connecting;
    }

    public final void setConnecting(boolean z) {
        this.connecting = z;
    }

    public final Socket getClient() {
        Socket socket = this.client;
        if (socket != null) {
            return socket;
        }
        Intrinsics.throwUninitializedPropertyAccessException("client");
        return null;
    }

    public final void setClient(Socket socket) {
        Intrinsics.checkNotNullParameter(socket, "<set-?>");
        this.client = socket;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.interceptor.InterceptorClient$close$2, reason: invalid class name */
    /* JADX INFO: compiled from: InterceptorClient.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.interceptor.InterceptorClient$close$2", f = "InterceptorClient.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return InterceptorClient.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!InterceptorClient.this.getConnected()) {
                return Unit.INSTANCE;
            }
            _UtilCommonKt.closeQuietly(InterceptorClient.this.getClient());
            InterceptorClient.this.setConnected(false);
            return Unit.INSTANCE;
        }
    }

    @Override // com.cccis.cccone.xrfmobile.services.core.IHttpInterceptorClient
    public Object close(Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(this.threadContext, new AnonymousClass2(null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.interceptor.InterceptorClient$connect$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: InterceptorClient.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.interceptor.InterceptorClient$connect$2", f = "InterceptorClient.kt", i = {}, l = {69}, m = "invokeSuspend", n = {}, nl = {77}, s = {}, v = 2)
    static final class C09852 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C09852(Continuation<? super C09852> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return InterceptorClient.this.new C09852(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C09852) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws CCCException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        if (InterceptorClient.this.getConnected() || InterceptorClient.this.getConnecting()) {
                            return Unit.INSTANCE;
                        }
                        if (InterceptorClient.this.getConfig() == null) {
                            throw new CCCException("InterceptorClient configuration is null", null, 2, null);
                        }
                        InterceptorClient.this.setConnecting(true);
                        InterceptorClient.this.setClient(new Socket());
                        InterceptorClient.this.getClient().setSendBufferSize(InvoicesUtil.MAX_PHOTO_ATTACHMENT_SIZE);
                        InterceptorClient.this.getClient().setReceiveBufferSize(InvoicesUtil.MAX_PHOTO_ATTACHMENT_SIZE);
                        InterceptorClient.this.getClient().setSoTimeout(15000);
                        InterceptorClient.this.getClient().setKeepAlive(true);
                        InterceptorClient.this.getClient().setTcpNoDelay(true);
                        InterceptorClient.this.getClient().connect(new InetSocketAddress(InterceptorClient.this.getConfig().getIpAddress(), InterceptorClient.this.getConfig().getPort()), InterceptorClient.this.getClient().getSoTimeout());
                        InterceptorClient.this.setConnected(true);
                        InterceptorClient.this.setConnecting(false);
                        InterceptorClient interceptorClient = InterceptorClient.this;
                        String clientIpAddress = interceptorClient.getClientIpAddress();
                        String deviceName = DeviceUtil.getDeviceName();
                        Intrinsics.checkNotNullExpressionValue(deviceName, "getDeviceName(...)");
                        this.label = 1;
                        obj = interceptorClient.sendCommand(new InterceptConnectedCommand(clientIpAddress, "Android", deviceName, "ConnectedCommand"), this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    InterceptorClient.this.setConnecting(false);
                    return Unit.INSTANCE;
                } catch (Exception e) {
                    throw e;
                }
            } catch (Throwable th) {
                InterceptorClient.this.setConnecting(false);
                throw th;
            }
        }
    }

    @Override // com.cccis.cccone.xrfmobile.services.core.IHttpInterceptorClient
    public Object connect(Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(this.threadContext, new C09852(null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.interceptor.InterceptorClient$sendCommand$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: InterceptorClient.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0012\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.interceptor.InterceptorClient$sendCommand$2", f = "InterceptorClient.kt", i = {1, 2}, l = {82, 127, 130}, m = "invokeSuspend", n = {"ex", "ex"}, nl = {84, 129, 133}, s = {"L$0", "L$0"}, v = 2)
    static final class C09862 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super byte[]>, Object> {
        final /* synthetic */ IInterceptorCommand $command;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09862(IInterceptorCommand iInterceptorCommand, Continuation<? super C09862> continuation) {
            super(2, continuation);
            this.$command = iInterceptorCommand;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return InterceptorClient.this.new C09862(this.$command, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super byte[]> continuation) {
            return ((C09862) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (InterceptorClient.this.connect(this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2 && i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return null;
            try {
                String strSerialize = new JsonSerializer().serialize(this.$command);
                OutputStream outputStream = InterceptorClient.this.getClient().getOutputStream();
                Intrinsics.checkNotNull(strSerialize);
                byte[] bytes = strSerialize.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
                byte[] bArr = new byte[InterceptorClient.this.getClient().getSendBufferSize()];
                while (true) {
                    int i2 = byteArrayInputStream.read(bArr);
                    if (i2 != -1) {
                        outputStream.write(bArr, 0, i2);
                        outputStream.flush();
                    } else {
                        try {
                            break;
                        } catch (IOException e) {
                            Tracer.traceError(e, "Exception while reading socket:" + e.getMessage(), new Object[0]);
                            if (Intrinsics.areEqual(e.getLocalizedMessage(), "Software caused connection abort")) {
                                InterceptorClient.this.setConnected(false);
                            }
                        }
                    }
                }
                InputStream inputStream = InterceptorClient.this.getClient().getInputStream();
                Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
                int receiveBufferSize = InterceptorClient.this.getClient().getReceiveBufferSize();
                if (receiveBufferSize > 0) {
                    byte[] bArr2 = new byte[receiveBufferSize];
                    if (inputStream.read(bArr2) != -1) {
                        return bArr2;
                    }
                }
                return null;
            } catch (Exception e2) {
                Tracer.traceError(e2, "Failed to serialize interceptor command", new Object[0]);
                if (Intrinsics.areEqual(e2.getLocalizedMessage(), "Software caused connection abort")) {
                    this.L$0 = SpillingKt.nullOutSpilledVariable(e2);
                    this.label = 2;
                    if (InterceptorClient.this.close(this) == coroutine_suspended) {
                    }
                } else if (StringExtensionsKt.equalsIgnoreCase(e2.getLocalizedMessage(), "Broke pipe")) {
                    this.L$0 = SpillingKt.nullOutSpilledVariable(e2);
                    this.label = 3;
                    if (InterceptorClient.this.close(this) == coroutine_suspended) {
                    }
                }
            }
        }
    }

    @Override // com.cccis.cccone.xrfmobile.services.core.IHttpInterceptorClient
    public Object sendCommand(IInterceptorCommand iInterceptorCommand, Continuation<? super byte[]> continuation) {
        return BuildersKt.withContext(this.threadContext, new C09862(iInterceptorCommand, null), continuation);
    }
}
