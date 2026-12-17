package com.cccis.cccone.xrfmobile.services.core;

import com.cccis.cccone.xrfmobile.services.core.interceptor.IInterceptorCommand;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: IHttpInterceptorClient.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000e\u0010\n\u001a\u00020\u000bH¦@¢\u0006\u0002\u0010\fJ\u000e\u0010\r\u001a\u00020\u000bH¦@¢\u0006\u0002\u0010\fJ\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H¦@¢\u0006\u0002\u0010\u0012R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/core/IHttpInterceptorClient;", "", "clientIpAddress", "", "getClientIpAddress", "()Ljava/lang/String;", "config", "Lcom/cccis/cccone/xrfmobile/services/core/HttpInterceptorConfig;", "getConfig", "()Lcom/cccis/cccone/xrfmobile/services/core/HttpInterceptorConfig;", "close", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "connect", "sendCommand", "", "command", "Lcom/cccis/cccone/xrfmobile/services/core/interceptor/IInterceptorCommand;", "(Lcom/cccis/cccone/xrfmobile/services/core/interceptor/IInterceptorCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "services"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IHttpInterceptorClient {
    Object close(Continuation<? super Unit> continuation);

    Object connect(Continuation<? super Unit> continuation);

    String getClientIpAddress();

    HttpInterceptorConfig getConfig();

    Object sendCommand(IInterceptorCommand iInterceptorCommand, Continuation<? super byte[]> continuation);
}
