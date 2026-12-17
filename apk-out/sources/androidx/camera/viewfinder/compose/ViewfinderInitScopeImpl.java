package androidx.camera.viewfinder.compose;

import android.view.Surface;
import androidx.camera.viewfinder.core.ViewfinderSurfaceRequest;
import androidx.camera.viewfinder.core.ViewfinderSurfaceSessionScope;
import androidx.camera.viewfinder.core.impl.RefCounted;
import androidx.camera.viewfinder.core.impl.ViewfinderSurfaceSessionImpl;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: compiled from: Viewfinder.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J6\u0010\b\u001a\u00020\f2'\u0010\u0010\u001a#\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\r0\t¢\u0006\u0002\b\u000eH\u0016¢\u0006\u0002\u0010\u0011J\u001c\u0010\u0012\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0086@¢\u0006\u0002\u0010\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R3\u0010\b\u001a%\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\t¢\u0006\u0002\b\u000eX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000f¨\u0006\u0017"}, d2 = {"Landroidx/camera/viewfinder/compose/ViewfinderInitScopeImpl;", "Landroidx/camera/viewfinder/compose/ViewfinderInitScope;", "viewfinderSurfaceRequest", "Landroidx/camera/viewfinder/core/ViewfinderSurfaceRequest;", "<init>", "(Landroidx/camera/viewfinder/core/ViewfinderSurfaceRequest;)V", "getViewfinderSurfaceRequest", "()Landroidx/camera/viewfinder/core/ViewfinderSurfaceRequest;", "onSurfaceSession", "Lkotlin/Function2;", "Landroidx/camera/viewfinder/core/ViewfinderSurfaceSessionScope;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "Lkotlin/jvm/functions/Function2;", "block", "(Lkotlin/jvm/functions/Function2;)V", "dispatchOnSurfaceSession", "refCountedSurface", "Landroidx/camera/viewfinder/core/impl/RefCounted;", "Landroid/view/Surface;", "(Landroidx/camera/viewfinder/core/impl/RefCounted;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "viewfinder-compose"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class ViewfinderInitScopeImpl implements ViewfinderInitScope {
    private Function2<? super ViewfinderSurfaceSessionScope, ? super Continuation<? super Unit>, ? extends Object> onSurfaceSession;
    private final ViewfinderSurfaceRequest viewfinderSurfaceRequest;

    /* JADX INFO: renamed from: androidx.camera.viewfinder.compose.ViewfinderInitScopeImpl$dispatchOnSurfaceSession$1, reason: invalid class name */
    /* JADX INFO: compiled from: Viewfinder.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.camera.viewfinder.compose.ViewfinderInitScopeImpl", f = "Viewfinder.kt", i = {}, l = {TypedValues.AttributesType.TYPE_EASING}, m = "dispatchOnSurfaceSession", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ViewfinderInitScopeImpl.this.dispatchOnSurfaceSession(null, this);
        }
    }

    public ViewfinderInitScopeImpl(ViewfinderSurfaceRequest viewfinderSurfaceRequest) {
        this.viewfinderSurfaceRequest = viewfinderSurfaceRequest;
    }

    public final ViewfinderSurfaceRequest getViewfinderSurfaceRequest() {
        return this.viewfinderSurfaceRequest;
    }

    @Override // androidx.camera.viewfinder.compose.ViewfinderInitScope
    public void onSurfaceSession(Function2<? super ViewfinderSurfaceSessionScope, ? super Continuation<? super Unit>, ? extends Object> block) {
        this.onSurfaceSession = block;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [androidx.camera.viewfinder.compose.ViewfinderInitScopeImpl] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.AutoCloseable] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.lang.AutoCloseable] */
    public final Object dispatchOnSurfaceSession(final RefCounted<Surface> refCounted, Continuation<? super Unit> continuation) throws Exception {
        AnonymousClass1 anonymousClass1;
        Surface surfaceAcquire;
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
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Function2<? super ViewfinderSurfaceSessionScope, ? super Continuation<? super Unit>, ? extends Object> function2 = this.onSurfaceSession;
                if (function2 != null && (surfaceAcquire = refCounted.acquire()) != null) {
                    ViewfinderSurfaceSessionImpl viewfinderSurfaceSessionImpl = new ViewfinderSurfaceSessionImpl(surfaceAcquire, this.viewfinderSurfaceRequest, new Function0() { // from class: androidx.camera.viewfinder.compose.ViewfinderInitScopeImpl$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ViewfinderInitScopeImpl.dispatchOnSurfaceSession$lambda$0$0$0(refCounted);
                        }
                    });
                    ViewfinderInitScopeImpl$dispatchOnSurfaceSession$2$1$2$1 viewfinderInitScopeImpl$dispatchOnSurfaceSession$2$1$2$1 = new ViewfinderInitScopeImpl$dispatchOnSurfaceSession$2$1$2$1(function2, viewfinderSurfaceSessionImpl, null);
                    anonymousClass1.L$0 = viewfinderSurfaceSessionImpl;
                    anonymousClass1.label = 1;
                    this = viewfinderSurfaceSessionImpl;
                    if (CoroutineScopeKt.coroutineScope(viewfinderInitScopeImpl$dispatchOnSurfaceSession$2$1$2$1, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AutoCloseable autoCloseable = (AutoCloseable) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            this = autoCloseable;
            Unit unit = Unit.INSTANCE;
            AutoCloseableKt.closeFinally(this, null);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AutoCloseableKt.closeFinally(this, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit dispatchOnSurfaceSession$lambda$0$0$0(RefCounted refCounted) {
        refCounted.release();
        return Unit.INSTANCE;
    }
}
