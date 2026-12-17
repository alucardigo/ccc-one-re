package androidx.camera.viewfinder.compose.internal;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: BaseViewfinderExternalSurfaceState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b!\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005JK\u0010\b\u001a\u00020\u00102<\u0010\b\u001a8\b\u0001\u0012\u0004\u0012\u00020\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00110\t¢\u0006\u0002\b\u0012H\u0016¢\u0006\u0002\u0010\u0016J\u000e\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007RH\u0010\b\u001a:\b\u0001\u0012\u0004\u0012\u00020\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\t¢\u0006\u0002\b\u0012X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0013R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Landroidx/camera/viewfinder/compose/internal/BaseViewfinderExternalSurfaceState;", "Landroidx/camera/viewfinder/compose/internal/ViewfinderExternalSurfaceScope;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "(Lkotlinx/coroutines/CoroutineScope;)V", "getScope", "()Lkotlinx/coroutines/CoroutineScope;", "onSurface", "Lkotlin/Function3;", "Landroidx/camera/viewfinder/compose/internal/ViewfinderSurfaceCoroutineScope;", "Landroidx/camera/viewfinder/compose/internal/ViewfinderSurfaceHolder;", "Lkotlin/ParameterName;", "name", "viewfinderSurfaceHolder", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "Lkotlin/jvm/functions/Function3;", "job", "Lkotlinx/coroutines/Job;", "(Lkotlin/jvm/functions/Function3;)V", "dispatchSurfaceCreated", "holder", "viewfinder-compose"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class BaseViewfinderExternalSurfaceState implements ViewfinderExternalSurfaceScope {
    public static final int $stable = 8;
    private Job job;
    private Function3<? super ViewfinderSurfaceCoroutineScope, ? super ViewfinderSurfaceHolder, ? super Continuation<? super Unit>, ? extends Object> onSurface;
    private final CoroutineScope scope;

    public BaseViewfinderExternalSurfaceState(CoroutineScope coroutineScope) {
        this.scope = coroutineScope;
    }

    public final CoroutineScope getScope() {
        return this.scope;
    }

    @Override // androidx.camera.viewfinder.compose.internal.ViewfinderExternalSurfaceScope
    public void onSurface(Function3<? super ViewfinderSurfaceCoroutineScope, ? super ViewfinderSurfaceHolder, ? super Continuation<? super Unit>, ? extends Object> onSurface) {
        this.onSurface = onSurface;
    }

    public final void dispatchSurfaceCreated(ViewfinderSurfaceHolder holder) {
        if (this.onSurface != null) {
            this.job = BuildersKt__Builders_commonKt.launch$default(this.scope, null, CoroutineStart.UNDISPATCHED, new AnonymousClass1(holder, null), 1, null);
        }
    }

    /* JADX INFO: renamed from: androidx.camera.viewfinder.compose.internal.BaseViewfinderExternalSurfaceState$dispatchSurfaceCreated$1, reason: invalid class name */
    /* JADX INFO: compiled from: BaseViewfinderExternalSurfaceState.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.camera.viewfinder.compose.internal.BaseViewfinderExternalSurfaceState$dispatchSurfaceCreated$1", f = "BaseViewfinderExternalSurfaceState.kt", i = {0}, l = {57, 62}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ViewfinderSurfaceHolder $holder;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ViewfinderSurfaceHolder viewfinderSurfaceHolder, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$holder = viewfinderSurfaceHolder;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = BaseViewfinderExternalSurfaceState.this.new AnonymousClass1(this.$holder, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x006d, code lost:
        
            if (r1.invoke(r6, r3, r5) == r0) goto L21;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L26
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r6)
                goto L70
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1a:
                java.lang.Object r1 = r5.L$1
                kotlinx.coroutines.Job r1 = (kotlinx.coroutines.Job) r1
                java.lang.Object r1 = r5.L$0
                kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
                kotlin.ResultKt.throwOnFailure(r6)
                goto L4d
            L26:
                kotlin.ResultKt.throwOnFailure(r6)
                java.lang.Object r6 = r5.L$0
                r1 = r6
                kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
                androidx.camera.viewfinder.compose.internal.BaseViewfinderExternalSurfaceState r6 = androidx.camera.viewfinder.compose.internal.BaseViewfinderExternalSurfaceState.this
                kotlinx.coroutines.Job r6 = androidx.camera.viewfinder.compose.internal.BaseViewfinderExternalSurfaceState.access$getJob$p(r6)
                if (r6 == 0) goto L4d
                androidx.camera.viewfinder.compose.SurfaceReplacedCancellationException r4 = new androidx.camera.viewfinder.compose.SurfaceReplacedCancellationException
                r4.<init>()
                java.util.concurrent.CancellationException r4 = (java.util.concurrent.CancellationException) r4
                r6.cancel(r4)
                r5.L$0 = r1
                r5.L$1 = r6
                r5.label = r3
                java.lang.Object r6 = r6.join(r5)
                if (r6 != r0) goto L4d
                goto L6f
            L4d:
                boolean r6 = kotlinx.coroutines.CoroutineScopeKt.isActive(r1)
                if (r6 == 0) goto L70
                androidx.camera.viewfinder.compose.internal.BaseViewfinderExternalSurfaceState$dispatchSurfaceCreated$1$receiver$1 r6 = new androidx.camera.viewfinder.compose.internal.BaseViewfinderExternalSurfaceState$dispatchSurfaceCreated$1$receiver$1
                r6.<init>(r1)
                androidx.camera.viewfinder.compose.internal.BaseViewfinderExternalSurfaceState r1 = androidx.camera.viewfinder.compose.internal.BaseViewfinderExternalSurfaceState.this
                kotlin.jvm.functions.Function3 r1 = androidx.camera.viewfinder.compose.internal.BaseViewfinderExternalSurfaceState.access$getOnSurface$p(r1)
                if (r1 == 0) goto L70
                androidx.camera.viewfinder.compose.internal.ViewfinderSurfaceHolder r3 = r5.$holder
                r4 = 0
                r5.L$0 = r4
                r5.L$1 = r4
                r5.label = r2
                java.lang.Object r5 = r1.invoke(r6, r3, r5)
                if (r5 != r0) goto L70
            L6f:
                return r0
            L70:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.viewfinder.compose.internal.BaseViewfinderExternalSurfaceState.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }
}
