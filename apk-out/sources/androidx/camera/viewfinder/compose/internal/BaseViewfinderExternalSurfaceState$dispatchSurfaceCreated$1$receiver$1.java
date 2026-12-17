package androidx.camera.viewfinder.compose.internal;

import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: BaseViewfinderExternalSurfaceState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002R\u0012\u0010\u0003\u001a\u00020\u0004X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"androidx/camera/viewfinder/compose/internal/BaseViewfinderExternalSurfaceState$dispatchSurfaceCreated$1$receiver$1", "Landroidx/camera/viewfinder/compose/internal/ViewfinderSurfaceCoroutineScope;", "Lkotlinx/coroutines/CoroutineScope;", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "viewfinder-compose"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BaseViewfinderExternalSurfaceState$dispatchSurfaceCreated$1$receiver$1 implements ViewfinderSurfaceCoroutineScope, CoroutineScope {
    private final /* synthetic */ CoroutineScope $$delegate_0;

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    BaseViewfinderExternalSurfaceState$dispatchSurfaceCreated$1$receiver$1(CoroutineScope coroutineScope) {
        this.$$delegate_0 = coroutineScope;
    }
}
