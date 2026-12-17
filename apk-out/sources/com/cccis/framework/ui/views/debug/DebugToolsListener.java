package com.cccis.framework.ui.views.debug;

import android.view.GestureDetector;
import android.view.MotionEvent;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.ui.android.BaseActivity;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DebugToolsListener.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u001c\u0010\u0006\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00030\u00030\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/cccis/framework/ui/views/debug/DebugToolsListener;", "Landroid/view/GestureDetector$SimpleOnGestureListener;", "activity", "Lcom/cccis/framework/ui/android/BaseActivity;", "<init>", "(Lcom/cccis/framework/ui/android/BaseActivity;)V", "activityRef", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "onLongPress", "", "e", "Landroid/view/MotionEvent;", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DebugToolsListener extends GestureDetector.SimpleOnGestureListener {
    private final WeakReference<BaseActivity> activityRef;

    public DebugToolsListener(BaseActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activityRef = new WeakReference<>(activity);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        BaseActivity baseActivity = this.activityRef.get();
        if (baseActivity == null || baseActivity.isDestroyed()) {
            return;
        }
        try {
            new DebugToolsFragment().show(baseActivity.getSupportFragmentManager(), "debugTools");
        } catch (Exception e2) {
            Tracer.traceError(e2, "Failed to launch debug tools dialog", new Object[0]);
        }
    }
}
