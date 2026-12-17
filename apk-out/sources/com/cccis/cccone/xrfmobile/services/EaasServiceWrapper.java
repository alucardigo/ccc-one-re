package com.cccis.cccone.xrfmobile.services;

import com.cccis.cccone.services.estimating.IEstimatingService;
import com.cccis.cccone.xrfmobile.services.estimating.IEaasService;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EaasServiceWrapper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\f\u001a\u0004\u0018\u00010\rH\u0096@¢\u0006\u0002\u0010\u000eJ\u000e\u0010\u000f\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010\u000eJ\u001e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010\u0016J\u000e\u0010\u0017\u001a\u00020\u0012H\u0096@¢\u0006\u0002\u0010\u000eJ\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0015\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010\u0019R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/EaasServiceWrapper;", "Lcom/cccis/cccone/xrfmobile/services/estimating/IEaasService;", "wrappedValue", "Lcom/cccis/cccone/services/estimating/IEstimatingService;", "workfileId", "", "<init>", "(Lcom/cccis/cccone/services/estimating/IEstimatingService;J)V", "getWrappedValue", "()Lcom/cccis/cccone/services/estimating/IEstimatingService;", "getWorkfileId", "()J", "getSessionId", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isSessionOpen", "", "openSession", "", "repairFacilityId", "", "overrideLock", "(IZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "closeSession", "saveSession", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EaasServiceWrapper implements IEaasService {
    public static final int $stable = 8;
    private final long workfileId;
    private final IEstimatingService wrappedValue;

    public EaasServiceWrapper(IEstimatingService wrappedValue, long j) {
        Intrinsics.checkNotNullParameter(wrappedValue, "wrappedValue");
        this.wrappedValue = wrappedValue;
        this.workfileId = j;
    }

    public final IEstimatingService getWrappedValue() {
        return this.wrappedValue;
    }

    public final long getWorkfileId() {
        return this.workfileId;
    }

    @Override // com.cccis.cccone.xrfmobile.services.estimating.IEaasService
    public Object getSessionId(Continuation<? super String> continuation) {
        return this.wrappedValue.getSessionManager().getSessionID(this.workfileId);
    }

    @Override // com.cccis.cccone.xrfmobile.services.estimating.IEaasService
    public Object isSessionOpen(Continuation<? super Boolean> continuation) {
        return Boxing.boxBoolean(this.wrappedValue.isSessionOpen());
    }

    @Override // com.cccis.cccone.xrfmobile.services.estimating.IEaasService
    public Object openSession(int i, boolean z, Continuation<? super Unit> continuation) {
        Object objOpenSession = this.wrappedValue.openSession(true, true, continuation);
        return objOpenSession == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOpenSession : Unit.INSTANCE;
    }

    @Override // com.cccis.cccone.xrfmobile.services.estimating.IEaasService
    public Object closeSession(Continuation<? super Unit> continuation) {
        Object objCloseSession = this.wrappedValue.closeSession(continuation);
        return objCloseSession == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCloseSession : Unit.INSTANCE;
    }

    @Override // com.cccis.cccone.xrfmobile.services.estimating.IEaasService
    public Object saveSession(boolean z, Continuation<? super Long> continuation) {
        return this.wrappedValue.saveSession(z, continuation);
    }
}
