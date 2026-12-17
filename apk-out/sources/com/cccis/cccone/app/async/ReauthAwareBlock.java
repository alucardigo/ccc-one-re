package com.cccis.cccone.app.async;

import com.cccis.cccone.services.authentication.ReauthRetryManager;
import com.cccis.framework.core.android.async.Dispatcher;
import com.cccis.framework.core.android.objectModel.IDisposable;
import com.cccis.framework.core.common.exceptions.InvalidServerSessionException;
import com.cccis.framework.core.common.objectmodel.Action;
import com.cccis.framework.core.common.tools.ExceptionUtilKt;
import com.google.firebase.messaging.Constants;
import com.squareup.otto.Bus;
import java.io.Closeable;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* JADX INFO: compiled from: ReauthAwareBlock.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\u00020\u00032\u00020\u0004B'\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\n¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00170\u0016H¦@¢\u0006\u0002\u0010\u0018J\u001a\u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000+0\u0016H\u0096@¢\u0006\u0002\u0010\u0018J\u0010\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/H\u0004J\u0010\u00100\u001a\u0002012\u0006\u00102\u001a\u00020/H\u0002J\u0010\u00103\u001a\u00020-2\u0006\u0010.\u001a\u00020/H\u0004J\b\u00104\u001a\u00020-H\u0016J\b\u00105\u001a\u000201H\u0017J\b\u00106\u001a\u000201H\u0016J\b\u00107\u001a\u000201H\u0005R\u0014\u0010\u0007\u001a\u00020\bX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\nX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u0012X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R(\u0010\u0019\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0017\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\u001f\u001a\u00020 X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0014\u0010%\u001a\b\u0012\u0004\u0012\u00020'0&X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Lcom/cccis/cccone/app/async/ReauthAwareBlock;", "T", "Lcom/cccis/framework/core/android/objectModel/IDisposable;", "Ljava/io/Closeable;", "Lkotlinx/coroutines/CoroutineScope;", "eventBus", "Lcom/squareup/otto/Bus;", "dispatcher", "Lcom/cccis/framework/core/android/async/Dispatcher;", "innerBlock", "Lkotlin/Function0;", "<init>", "(Lcom/squareup/otto/Bus;Lcom/cccis/framework/core/android/async/Dispatcher;Lkotlin/jvm/functions/Function0;)V", "getDispatcher", "()Lcom/cccis/framework/core/android/async/Dispatcher;", "getInnerBlock", "()Lkotlin/jvm/functions/Function0;", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "onReauthAsync", "Lkotlinx/coroutines/Deferred;", "Lcom/cccis/cccone/app/async/IResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reauthDeferred", "Lkotlinx/coroutines/CompletableDeferred;", "getReauthDeferred", "()Lkotlinx/coroutines/CompletableDeferred;", "setReauthDeferred", "(Lkotlinx/coroutines/CompletableDeferred;)V", "disposed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "getDisposed", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "setDisposed", "(Ljava/util/concurrent/atomic/AtomicBoolean;)V", "handledThrowables", "", "", "retryManager", "Lcom/cccis/cccone/services/authentication/ReauthRetryManager;", "execute", "Lcom/cccis/cccone/app/async/ReauthResult;", "onFailure", "", "throwable", "", "handleError", "", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "isErrorHandled", "isDisposed", "dispose", "close", "onDispose", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ReauthAwareBlock<T> implements IDisposable, Closeable, CoroutineScope {
    public static final int $stable = 8;
    private final CoroutineContext coroutineContext;
    private final Dispatcher dispatcher;
    private AtomicBoolean disposed;
    private final Set<Integer> handledThrowables;
    private final Function0<T> innerBlock;
    private CompletableDeferred<IResult<T>> reauthDeferred;
    private final ReauthRetryManager retryManager;

    public Object execute(Continuation<? super Deferred<? extends ReauthResult<? extends T>>> continuation) {
        return execute$suspendImpl(this, continuation);
    }

    public abstract Object onReauthAsync(Continuation<? super Deferred<? extends IResult<? extends T>>> continuation);

    /* JADX WARN: Multi-variable type inference failed */
    public ReauthAwareBlock(Bus eventBus, Dispatcher dispatcher, Function0<? extends T> innerBlock) {
        Intrinsics.checkNotNullParameter(eventBus, "eventBus");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(innerBlock, "innerBlock");
        this.dispatcher = dispatcher;
        this.innerBlock = innerBlock;
        this.coroutineContext = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
        this.disposed = new AtomicBoolean(false);
        this.handledThrowables = new HashSet();
        this.retryManager = new ReauthRetryManager(eventBus, new Action() { // from class: com.cccis.cccone.app.async.ReauthAwareBlock$$ExternalSyntheticLambda0
            @Override // com.cccis.framework.core.common.objectmodel.Action
            public final void invoke() {
                ReauthAwareBlock reauthAwareBlock = this.f$0;
                BuildersKt__Builders_commonKt.launch$default(reauthAwareBlock, reauthAwareBlock.dispatcher.mo11513default(), null, new ReauthAwareBlock$retryManager$1$1(reauthAwareBlock, null), 2, null);
            }
        });
    }

    protected final Dispatcher getDispatcher() {
        return this.dispatcher;
    }

    protected final Function0<T> getInnerBlock() {
        return this.innerBlock;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    public final CompletableDeferred<IResult<T>> getReauthDeferred() {
        return this.reauthDeferred;
    }

    public final void setReauthDeferred(CompletableDeferred<IResult<T>> completableDeferred) {
        this.reauthDeferred = completableDeferred;
    }

    protected final AtomicBoolean getDisposed() {
        return this.disposed;
    }

    protected final void setDisposed(AtomicBoolean atomicBoolean) {
        Intrinsics.checkNotNullParameter(atomicBoolean, "<set-?>");
        this.disposed = atomicBoolean;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.app.async.ReauthAwareBlock$execute$2, reason: invalid class name */
    /* JADX INFO: compiled from: ReauthAwareBlock.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\b\u00028\u00000\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/app/async/ReauthResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.async.ReauthAwareBlock$execute$2", f = "ReauthAwareBlock.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ReauthResult<? extends T>>, Object> {
        int label;
        final /* synthetic */ ReauthAwareBlock<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(ReauthAwareBlock<T> reauthAwareBlock, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = reauthAwareBlock;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ReauthResult<? extends T>> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!this.this$0.getDisposed()) {
                try {
                    ReauthResult reauthResult = new ReauthResult(this.this$0.getInnerBlock().invoke(), null, false, 6, null);
                    CompletableDeferred<IResult<T>> reauthDeferred = this.this$0.getReauthDeferred();
                    if (reauthDeferred == null) {
                        return reauthResult;
                    }
                    Boxing.boxBoolean(reauthDeferred.complete(reauthResult));
                    return reauthResult;
                } catch (Throwable th) {
                    if (this.this$0.onFailure(th)) {
                        z = true;
                        this.this$0.setReauthDeferred(CompletableDeferredKt.CompletableDeferred$default(null, 1, null));
                    } else {
                        z = false;
                    }
                    return new ReauthResult(null, th, z);
                }
            }
            return new ReauthResult(null, null, false, 4, null);
        }
    }

    static /* synthetic */ <T> Object execute$suspendImpl(ReauthAwareBlock<T> reauthAwareBlock, Continuation<? super Deferred<? extends ReauthResult<? extends T>>> continuation) {
        return BuildersKt__Builders_commonKt.async$default(reauthAwareBlock, ((ReauthAwareBlock) reauthAwareBlock).dispatcher.mo11513default(), null, new AnonymousClass2(reauthAwareBlock, null), 2, null);
    }

    protected final boolean onFailure(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        if (!ExceptionUtilKt.isUnauthorizedError(ExceptionUtilKt.unwrapExceptionToTypes(throwable, (Class<?>) InvalidServerSessionException.class)) || isErrorHandled(throwable)) {
            return false;
        }
        handleError(throwable);
        return true;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.app.async.ReauthAwareBlock$handleError$1, reason: invalid class name */
    /* JADX INFO: compiled from: ReauthAwareBlock.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.async.ReauthAwareBlock$handleError$1", f = "ReauthAwareBlock.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ ReauthAwareBlock<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ReauthAwareBlock<T> reauthAwareBlock, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = reauthAwareBlock;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ((ReauthAwareBlock) this.this$0).retryManager.authFailed();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final void handleError(Throwable error) {
        BuildersKt__Builders_commonKt.launch$default(this, this.dispatcher.main(), null, new AnonymousClass1(this, null), 2, null);
        this.handledThrowables.add(Integer.valueOf(error.hashCode()));
    }

    protected final boolean isErrorHandled(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        return this.handledThrowables.contains(Integer.valueOf(throwable.hashCode()));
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
        onDispose();
        this.disposed.getAndSet(true);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        dispose();
    }

    protected final void onDispose() {
        this.retryManager.dispose();
        this.handledThrowables.clear();
        JobKt__JobKt.cancel$default(getCoroutineContext(), (CancellationException) null, 1, (Object) null);
    }
}
