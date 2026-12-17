package com.cccis.cccone.xrfmobile.services.estimating;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: IEaasService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003H¦@¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\u0004J\u001e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\fJ\u000e\u0010\r\u001a\u00020\bH¦@¢\u0006\u0002\u0010\u0004J\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000b\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\u0010¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/estimating/IEaasService;", "", "getSessionId", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isSessionOpen", "", "openSession", "", "repairFacilityId", "", "overrideLock", "(IZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "closeSession", "saveSession", "", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "services"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IEaasService {
    Object closeSession(Continuation<? super Unit> continuation) throws Exception;

    Object getSessionId(Continuation<? super String> continuation) throws Exception;

    Object isSessionOpen(Continuation<? super Boolean> continuation) throws Exception;

    Object openSession(int i, boolean z, Continuation<? super Unit> continuation) throws Exception;

    Object saveSession(boolean z, Continuation<? super Long> continuation) throws Exception;
}
