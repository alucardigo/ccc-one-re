package com.cccis.cccone.services.authentication;

import com.cccis.cccone.events.UserReauthenticatedEvent;
import com.cccis.framework.core.android.objectModel.IDisposable;
import com.squareup.otto.Bus;
import com.squareup.otto.Subscribe;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: AsyncReauthRetryManager.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0017\u0018\u0000 '2\u00020\u0001:\u0001'B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u001d\u001a\u00020\u001eH\u0086@¢\u0006\u0002\u0010\u001fJ\b\u0010\"\u001a\u00020\rH\u0016J\b\u0010#\u001a\u00020$H\u0016J\u000e\u0010%\u001a\u00020\u001eH\u0094@¢\u0006\u0002\u0010\u001fJ\b\u0010&\u001a\u00020$H\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0015X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u0015X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u001bX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001cR\u0011\u0010 \u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006("}, d2 = {"Lcom/cccis/cccone/services/authentication/AsyncReauthRetryManager;", "Lcom/cccis/framework/core/android/objectModel/IDisposable;", "eventBus", "Lcom/squareup/otto/Bus;", "maxRetries", "", "<init>", "(Lcom/squareup/otto/Bus;I)V", "getEventBus", "()Lcom/squareup/otto/Bus;", "getMaxRetries", "()I", "_isDisposed", "", "anonymousEventSubscriber", "", "getAnonymousEventSubscriber", "()Ljava/lang/Object;", "setAnonymousEventSubscriber", "(Ljava/lang/Object;)V", "retryAttempts", "Ljava/util/concurrent/atomic/AtomicInteger;", "getRetryAttempts", "()Ljava/util/concurrent/atomic/AtomicInteger;", "authFails", "getAuthFails", "isRegistered", "Ljava/util/concurrent/atomic/AtomicBoolean;", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "waitForReauthAsync", "Lcom/cccis/cccone/events/UserReauthenticatedEvent;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isExceededMaxRetry", "()Z", "isDisposed", "dispose", "", "registerSubscriberAsync", "unregisterSubscriber", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class AsyncReauthRetryManager implements IDisposable {
    public static final int MAX_RETRIES = 1;
    private boolean _isDisposed;
    private Object anonymousEventSubscriber;
    private final AtomicInteger authFails;
    private final Bus eventBus;
    private final AtomicBoolean isRegistered;
    private final int maxRetries;
    private final AtomicInteger retryAttempts;
    public static final int $stable = 8;

    protected Object registerSubscriberAsync(Continuation<? super UserReauthenticatedEvent> continuation) {
        return registerSubscriberAsync$suspendImpl(this, continuation);
    }

    public AsyncReauthRetryManager(Bus eventBus, int i) {
        Intrinsics.checkNotNullParameter(eventBus, "eventBus");
        this.eventBus = eventBus;
        this.maxRetries = i;
        this.retryAttempts = new AtomicInteger(0);
        this.authFails = new AtomicInteger(0);
        this.isRegistered = new AtomicBoolean(false);
    }

    protected final Bus getEventBus() {
        return this.eventBus;
    }

    protected final int getMaxRetries() {
        return this.maxRetries;
    }

    protected final Object getAnonymousEventSubscriber() {
        return this.anonymousEventSubscriber;
    }

    protected final void setAnonymousEventSubscriber(Object obj) {
        this.anonymousEventSubscriber = obj;
    }

    protected final AtomicInteger getRetryAttempts() {
        return this.retryAttempts;
    }

    protected final AtomicInteger getAuthFails() {
        return this.authFails;
    }

    /* JADX INFO: renamed from: isRegistered, reason: from getter */
    protected final AtomicBoolean getIsRegistered() {
        return this.isRegistered;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.authentication.AsyncReauthRetryManager$waitForReauthAsync$2, reason: invalid class name */
    /* JADX INFO: compiled from: AsyncReauthRetryManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/events/UserReauthenticatedEvent;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.authentication.AsyncReauthRetryManager$waitForReauthAsync$2", f = "AsyncReauthRetryManager.kt", i = {}, l = {35}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super UserReauthenticatedEvent>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AsyncReauthRetryManager.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super UserReauthenticatedEvent> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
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
            AsyncReauthRetryManager.this.getAuthFails().incrementAndGet();
            this.label = 1;
            Object objRegisterSubscriberAsync = AsyncReauthRetryManager.this.registerSubscriberAsync(this);
            return objRegisterSubscriberAsync == coroutine_suspended ? coroutine_suspended : objRegisterSubscriberAsync;
        }
    }

    public final Object waitForReauthAsync(Continuation<? super UserReauthenticatedEvent> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass2(null), continuation);
    }

    public final boolean isExceededMaxRetry() {
        return this.retryAttempts.get() >= this.maxRetries;
    }

    @Override // com.cccis.framework.core.android.objectModel.IDisposable
    /* JADX INFO: renamed from: isDisposed */
    public boolean getDisposed() {
        return getDisposed();
    }

    @Override // com.cccis.framework.core.android.objectModel.IDisposable
    public void dispose() {
        if (getDisposed()) {
            return;
        }
        unregisterSubscriber();
        this._isDisposed = true;
    }

    protected final void unregisterSubscriber() {
        if (this.anonymousEventSubscriber == null || this.isRegistered.get()) {
            return;
        }
        this.eventBus.unregister(this.anonymousEventSubscriber);
        this.isRegistered.set(false);
    }

    static /* synthetic */ Object registerSubscriberAsync$suspendImpl(final AsyncReauthRetryManager asyncReauthRetryManager, Continuation<? super UserReauthenticatedEvent> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        if (asyncReauthRetryManager.getAnonymousEventSubscriber() == null) {
            cancellableContinuationImpl2.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: com.cccis.cccone.services.authentication.AsyncReauthRetryManager$registerSubscriberAsync$2$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    invoke2(th);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Throwable th) {
                    this.this$0.unregisterSubscriber();
                }
            });
            asyncReauthRetryManager.setAnonymousEventSubscriber(new Object() { // from class: com.cccis.cccone.services.authentication.AsyncReauthRetryManager$registerSubscriberAsync$2$2
                @Subscribe
                public final void onUserReauthenticated(UserReauthenticatedEvent event) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (this.this$0.getRetryAttempts().incrementAndGet() <= this.this$0.getMaxRetries()) {
                        CancellableContinuation<UserReauthenticatedEvent> cancellableContinuation = cancellableContinuationImpl2;
                        Result.Companion companion = Result.INSTANCE;
                        cancellableContinuation.resumeWith(Result.m12054constructorimpl(event));
                    } else {
                        this.this$0.unregisterSubscriber();
                        cancellableContinuationImpl2.cancel(new Exception("Max retry attempts have been met."));
                    }
                }
            });
            asyncReauthRetryManager.getEventBus().register(asyncReauthRetryManager.getAnonymousEventSubscriber());
            asyncReauthRetryManager.getIsRegistered().set(true);
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
