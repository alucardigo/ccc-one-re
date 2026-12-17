package com.cccis.cccone.services.workfile;

import androidx.core.app.NotificationCompat;
import com.cccis.cccone.p002domainobjects.Estimate;
import com.cccis.framework.core.common.tools.ConcurrencyUtilKt;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* JADX INFO: compiled from: EstimateController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\n\u0010 \u001a\u0004\u0018\u00010\u001aH\u0016J\b\u0010!\u001a\u00020\u0012H\u0016J\b\u0010&\u001a\u00020'H\u0016J\u000e\u0010\u001c\u001a\u00020%H\u0096@¢\u0006\u0002\u0010(J\u0010\u0010)\u001a\u00020%2\u0006\u0010*\u001a\u00020%H\u0002J\u0010\u0010+\u001a\u00020%2\u0006\u0010*\u001a\u00020%H\u0002J\u0010\u0010,\u001a\u00020-2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002J\u0010\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u000200H\u0002J\b\u00101\u001a\u00020'H\u0016J\b\u00102\u001a\u00020-H\u0017R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0013\u001a\u0004\u0018\u00010\u001a8B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0$0#X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/cccis/cccone/services/workfile/EstimateController;", "Lcom/cccis/cccone/services/workfile/IEstimateController;", "Lkotlinx/coroutines/CoroutineScope;", "workfileId", "", NotificationCompat.CATEGORY_SERVICE, "Lcom/cccis/cccone/services/workfile/IWorkfileService;", "<init>", "(JLcom/cccis/cccone/services/workfile/IWorkfileService;)V", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "controllerLogicContext", "disposed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "_state", "Ljava/util/concurrent/atomic/AtomicReference;", "Lcom/cccis/cccone/services/workfile/EstimateState;", "value", RemoteConfigConstants.ResponseFieldKey.STATE, "getState", "()Lcom/cccis/cccone/services/workfile/EstimateState;", "setState", "(Lcom/cccis/cccone/services/workfile/EstimateState;)V", "_estimate", "Lcom/cccis/cccone/domainobjects/Estimate;", "estimate", "getEstimate", "()Lcom/cccis/cccone/domainobjects/Estimate;", "setEstimate", "(Lcom/cccis/cccone/domainobjects/Estimate;)V", "currentEstimate", "currentEstimateState", "continuationQueue", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "Lkotlinx/coroutines/CancellableContinuation;", "Lcom/cccis/cccone/services/workfile/EstimateResult;", "resetState", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleServiceResult", "result", "executeContinuations", "updateEstimate", "", "updateErrorState", "workfileEstimateError", "Lcom/cccis/cccone/services/workfile/EstimateError;", "isDisposed", "dispose", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EstimateController implements IEstimateController, CoroutineScope {
    public static final int $stable = 8;
    private AtomicReference<Estimate> _estimate;
    private AtomicReference<EstimateState> _state;
    private final ConcurrentLinkedQueue<CancellableContinuation<EstimateResult>> continuationQueue;
    private final CoroutineContext controllerLogicContext;
    private final CoroutineContext coroutineContext;
    private AtomicBoolean disposed;
    private final IWorkfileService service;
    private final long workfileId;

    public EstimateController(long j, IWorkfileService service) {
        Intrinsics.checkNotNullParameter(service, "service");
        this.workfileId = j;
        this.service = service;
        this.coroutineContext = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
        this.controllerLogicContext = ConcurrencyUtilKt.singleThreadDispatcher();
        this.disposed = new AtomicBoolean(false);
        this._state = new AtomicReference<>(EstimateState.NotLoaded.INSTANCE);
        this._estimate = new AtomicReference<>();
        this.continuationQueue = new ConcurrentLinkedQueue<>();
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final EstimateState getState() {
        EstimateState estimateState = this._state.get();
        Intrinsics.checkNotNullExpressionValue(estimateState, "get(...)");
        return estimateState;
    }

    private final void setState(EstimateState estimateState) {
        this._state.set(estimateState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Estimate getEstimate() {
        return this._estimate.get();
    }

    private final void setEstimate(Estimate estimate) {
        this._estimate.set(estimate);
    }

    @Override // com.cccis.cccone.services.workfile.IEstimateController
    public Estimate currentEstimate() {
        return getEstimate();
    }

    @Override // com.cccis.cccone.services.workfile.IEstimateController
    public EstimateState currentEstimateState() {
        return getState();
    }

    @Override // com.cccis.cccone.services.workfile.IEstimateController
    public boolean resetState() {
        setState(EstimateState.NotLoaded.INSTANCE);
        return !getDisposed();
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.workfile.EstimateController$getEstimate$2, reason: invalid class name */
    /* JADX INFO: compiled from: EstimateController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/services/workfile/EstimateResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.workfile.EstimateController$getEstimate$2", f = "EstimateController.kt", i = {0, 0}, l = {138}, m = "invokeSuspend", n = {"$this$coroutineScope", "$i$f$suspendCancellableCoroutine"}, nl = {138}, s = {"L$0", "I$0"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super EstimateResult>, Object> {
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = EstimateController.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super EstimateResult> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            EstimateController estimateController = EstimateController.this;
            this.L$0 = coroutineScope;
            this.L$1 = estimateController;
            this.I$0 = 0;
            this.label = 1;
            AnonymousClass2 anonymousClass2 = this;
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(anonymousClass2), 1);
            cancellableContinuationImpl.initCancellability();
            CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
            EstimateState state = estimateController.getState();
            if (state instanceof EstimateState.Loaded) {
                CancellableContinuationImpl cancellableContinuationImpl3 = cancellableContinuationImpl2;
                Estimate estimate = estimateController.getEstimate();
                if (estimate == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                EstimateResult estimateResult = new EstimateResult(estimate, null, 2, null);
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuationImpl3.resumeWith(Result.m12054constructorimpl(estimateResult));
            } else if (state instanceof EstimateState.LoadedWithError) {
                Result.Companion companion2 = Result.INSTANCE;
                cancellableContinuationImpl2.resumeWith(Result.m12054constructorimpl(new EstimateResult(null, ((EstimateState.LoadedWithError) state).getError(), 1, null)));
            } else if (state instanceof EstimateState.NotLoaded) {
                estimateController.continuationQueue.add(cancellableContinuationImpl2);
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, estimateController.controllerLogicContext, null, new EstimateController$getEstimate$2$1$1(estimateController, null), 2, null);
            } else {
                throw new NoWhenBranchMatchedException();
            }
            Object result = cancellableContinuationImpl.getResult();
            if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(anonymousClass2);
            }
            return result == coroutine_suspended ? coroutine_suspended : result;
        }
    }

    @Override // com.cccis.cccone.services.workfile.IEstimateController
    public Object getEstimate(Continuation<? super EstimateResult> continuation) {
        return CoroutineScopeKt.coroutineScope(new AnonymousClass2(null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final EstimateResult handleServiceResult(EstimateResult result) {
        Estimate result2 = result.getResult();
        EstimateError error = result.getError();
        if (error != null && (error.getType() == EstimateErrorType.NoEstimate || error.getType() == EstimateErrorType.TotalLoss)) {
            updateErrorState(error);
            return result;
        }
        if (result2 != null) {
            updateEstimate(result2);
        }
        return result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final EstimateResult executeContinuations(EstimateResult result) {
        ConcurrentLinkedQueue<CancellableContinuation<EstimateResult>> concurrentLinkedQueue = this.continuationQueue;
        ArrayList<CancellableContinuation> arrayList = new ArrayList();
        for (Object obj : concurrentLinkedQueue) {
            if (((CancellableContinuation) obj).isActive()) {
                arrayList.add(obj);
            }
        }
        for (CancellableContinuation cancellableContinuation : arrayList) {
            Intrinsics.checkNotNull(cancellableContinuation);
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuation.resumeWith(Result.m12054constructorimpl(result));
            this.continuationQueue.remove(cancellableContinuation);
        }
        return result;
    }

    private final void updateEstimate(Estimate estimate) {
        setEstimate(estimate);
        setState(EstimateState.Loaded.INSTANCE);
    }

    private final void updateErrorState(EstimateError workfileEstimateError) {
        setState(new EstimateState.LoadedWithError(workfileEstimateError));
    }

    @Override // com.cccis.framework.core.android.objectModel.IDisposable
    /* JADX INFO: renamed from: isDisposed */
    public boolean getDisposed() {
        return this.disposed.get();
    }

    @Override // com.cccis.framework.core.android.objectModel.IDisposable
    public void dispose() {
        if (getDisposed()) {
            return;
        }
        this.continuationQueue.clear();
        setEstimate(null);
        JobKt__JobKt.cancel$default(this.controllerLogicContext, (CancellationException) null, 1, (Object) null);
        JobKt__JobKt.cancel$default(getCoroutineContext(), (CancellationException) null, 1, (Object) null);
        this.disposed.getAndSet(true);
    }
}
