package com.cccis.cccone.views.workFile.areas.common.widget.swipe;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.cccis.framework.core.android.objectModel.IDisposable;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.xenione.libs.swipemaker.SwipeLayout;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SwipeLayoutEx.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\rJ\u0006\u0010\u0011\u001a\u00020\u000fJ\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0017J\b\u0010\u0016\u001a\u00020\u0013H\u0016J\b\u0010\u0017\u001a\u00020\u000fH\u0016R\u0018\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/common/widget/swipe/SwipeLayoutEx;", "Lcom/xenione/libs/swipemaker/SwipeLayout;", "Lcom/cccis/framework/core/android/objectModel/IDisposable;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "weakListener", "Ljava/lang/ref/WeakReference;", "Lcom/cccis/cccone/views/workFile/areas/common/widget/swipe/ISwipeLayoutListener;", "setListener", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "notifyOnTouchUpOrCancel", "onTouchEvent", "", "event", "Landroid/view/MotionEvent;", "isDisposed", "dispose", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SwipeLayoutEx extends SwipeLayout implements IDisposable {
    public static final int $stable = 8;
    private boolean isDisposed;
    private WeakReference<ISwipeLayoutListener> weakListener;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SwipeLayoutEx(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SwipeLayoutEx(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwipeLayoutEx(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ SwipeLayoutEx(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final void setListener(ISwipeLayoutListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.weakListener = new WeakReference<>(listener);
    }

    public final void notifyOnTouchUpOrCancel() {
        ISwipeLayoutListener iSwipeLayoutListener;
        WeakReference<ISwipeLayoutListener> weakReference = this.weakListener;
        if (weakReference == null || (iSwipeLayoutListener = weakReference.get()) == null) {
            return;
        }
        iSwipeLayoutListener.onTouchUpOrCancel();
    }

    @Override // com.xenione.libs.swipemaker.SwipeLayout, android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        if ((event != null && event.getAction() == 1) || (event != null && event.getAction() == 3)) {
            notifyOnTouchUpOrCancel();
        }
        return super.onTouchEvent(event);
    }

    @Override // com.cccis.framework.core.android.objectModel.IDisposable
    /* JADX INFO: renamed from: isDisposed, reason: from getter */
    public boolean getIsDisposed() {
        return this.isDisposed;
    }

    @Override // com.cccis.framework.core.android.objectModel.IDisposable
    public void dispose() {
        if (this.isDisposed) {
            return;
        }
        this.isDisposed = true;
        setOnTranslateChangeListener(null);
    }
}
