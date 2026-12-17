package sdk.pendo.io.r5;

import android.os.Handler;
import android.os.Looper;
import android.view.GestureDetector;
import android.view.MotionEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\bR\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000b¨\u0006\u000f"}, d2 = {"Lsdk/pendo/io/r5/l;", "Lsdk/pendo/io/s5/c;", "Landroid/view/MotionEvent;", "event", "", "b", "a", "Landroid/view/GestureDetector;", "Landroid/view/GestureDetector;", "gestureDetector", "Landroid/os/Handler;", "Landroid/os/Handler;", "mainHandler", "<init>", "(Landroid/view/GestureDetector;Landroid/os/Handler;)V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class l implements sdk.pendo.io.s5.c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final GestureDetector gestureDetector;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Handler mainHandler;

    public l(GestureDetector gestureDetector, Handler mainHandler) {
        Intrinsics.checkNotNullParameter(gestureDetector, "gestureDetector");
        Intrinsics.checkNotNullParameter(mainHandler, "mainHandler");
        this.gestureDetector = gestureDetector;
        this.mainHandler = mainHandler;
    }

    @Override // sdk.pendo.io.s5.c
    public void a(final MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        f fVar = f.a;
        if (fVar.b(event)) {
            fVar.c(event);
            if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                this.gestureDetector.onTouchEvent(event);
            } else {
                this.mainHandler.post(new Runnable() { // from class: sdk.pendo.io.r5.l$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        l.a(this.f$0, event);
                    }
                });
            }
        }
    }

    @Override // sdk.pendo.io.s5.c
    public void b(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        f.a.d(event);
    }

    public /* synthetic */ l(GestureDetector gestureDetector, Handler handler, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(gestureDetector, (i & 2) != 0 ? new Handler(Looper.getMainLooper()) : handler);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(l this$0, MotionEvent event) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(event, "$event");
        this$0.gestureDetector.onTouchEvent(event);
    }
}
