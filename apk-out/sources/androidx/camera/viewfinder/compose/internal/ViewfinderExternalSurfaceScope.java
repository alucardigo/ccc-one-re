package androidx.camera.viewfinder.compose.internal;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: ViewfinderSurfaceScope.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001JK\u0010\u0002\u001a\u00020\u00032<\u0010\u0002\u001a8\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004¢\u0006\u0002\b\u000bH&¢\u0006\u0002\u0010\fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0001"}, d2 = {"Landroidx/camera/viewfinder/compose/internal/ViewfinderExternalSurfaceScope;", "", "onSurface", "", "Lkotlin/Function3;", "Landroidx/camera/viewfinder/compose/internal/ViewfinderSurfaceCoroutineScope;", "Landroidx/camera/viewfinder/compose/internal/ViewfinderSurfaceHolder;", "Lkotlin/ParameterName;", "name", "viewfinderSurfaceHolder", "Lkotlin/coroutines/Continuation;", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function3;)V", "viewfinder-compose"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ViewfinderExternalSurfaceScope {
    void onSurface(Function3<? super ViewfinderSurfaceCoroutineScope, ? super ViewfinderSurfaceHolder, ? super Continuation<? super Unit>, ? extends Object> onSurface);
}
