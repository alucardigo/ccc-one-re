package sdk.pendo.io.o5;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.view.ViewCompat;
import external.sdk.pendo.io.glide.request.target.CustomTarget;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import sdk.pendo.io.actions.VisualGuidesManager;
import sdk.pendo.io.listeners.glide.GlideListener;
import sdk.pendo.io.logging.PendoLogger;
import sdk.pendo.io.utilities.AndroidUtils;
import sdk.pendo.io.views.GuideViewHolder;
import sdk.pendo.io.views.custom.IBackgroundRenderView;
import sdk.pendo.io.views.custom.PendoFloatingVisualGuideView;
import sdk.pendo.io.views.custom.PendoLinearLayout;
import sdk.pendo.io.views.custom.PendoScrollView;
import sdk.pendo.io.views.utils.BackgroundRenderingUtils;
import sdk.pendo.io.w7.g1;
import sdk.pendo.io.w7.k0;
import sdk.pendo.io.w7.v;
import sdk.pendo.io.w7.y0;

/* JADX INFO: loaded from: classes10.dex */
public class e extends PendoFloatingVisualGuideView {
    private static final List<Integer> w = new ArrayList(PendoFloatingVisualGuideView.GRAVITY_LIST);
    private final int a;
    private final int[] b;
    private int[] c;
    private Rect d;
    private Rect e;
    private Rect f;
    private final boolean g;
    private final Point h;
    private final int i;
    private final int j;
    private int k;
    private int l;
    private int m;
    private sdk.pendo.io.o5.a n;
    private CustomTarget<Drawable> o;
    private boolean p;
    private final String q;
    private final Runnable r;
    protected ViewTreeObserver.OnGlobalLayoutListener s;
    private final ViewTreeObserver.OnPreDrawListener t;
    private final ViewTreeObserver.OnGlobalLayoutListener u;
    private final k0.a v;

    class a extends CustomTarget<Drawable> {
        final /* synthetic */ Point a;
        final /* synthetic */ sdk.pendo.io.h8.a b;

        a(Point point, sdk.pendo.io.h8.a aVar) {
            this.a = point;
            this.b = aVar;
        }

        @Override // external.sdk.pendo.io.glide.request.target.Target
        public void onLoadCleared(Drawable drawable) {
            if (((PendoFloatingVisualGuideView) e.this).mDrawable != null) {
                ((PendoFloatingVisualGuideView) e.this).mDrawable.a((Drawable) null);
            }
        }

        @Override // external.sdk.pendo.io.glide.request.target.CustomTarget, external.sdk.pendo.io.glide.request.target.Target
        public void onLoadFailed(Drawable drawable) {
            e eVar = e.this;
            eVar.o = null;
            sdk.pendo.io.w7.d.a(eVar.q, (List<String>) Collections.singletonList(this.b.getImageUrl()));
        }

        public void onResourceReady(Drawable drawable, external.sdk.pendo.io.glide.request.transition.a<? super Drawable> aVar) {
            if (!e.this.isAttached() || ((PendoFloatingVisualGuideView) e.this).mDrawable == null) {
                return;
            }
            Drawable drawableConstrainToSize = GlideListener.constrainToSize(drawable, e.this.getResources(), this.a);
            ((PendoFloatingVisualGuideView) e.this).mDrawable.a(e.this.a(drawableConstrainToSize, this.b));
            View viewD = e.this.d();
            BackgroundRenderingUtils.b(viewD);
            if (((PendoFloatingVisualGuideView) e.this).mGuideView == null || !BackgroundRenderingUtils.d(((PendoFloatingVisualGuideView) e.this).mGuideView)) {
                BackgroundRenderingUtils.a(((PendoFloatingVisualGuideView) e.this).mGuideView, drawableConstrainToSize, e.this.a(), viewD);
            }
        }

        @Override // external.sdk.pendo.io.glide.request.target.Target
        public /* bridge */ /* synthetic */ void onResourceReady(Object obj, external.sdk.pendo.io.glide.request.transition.a aVar) {
            onResourceReady((Drawable) obj, (external.sdk.pendo.io.glide.request.transition.a<? super Drawable>) aVar);
        }
    }

    public e(Context context, c.a aVar) {
        super(context, aVar);
        int[] iArr = new int[2];
        this.b = iArr;
        this.e = new Rect();
        this.f = new Rect();
        this.h = new Point();
        this.k = 4;
        this.r = new Runnable() { // from class: sdk.pendo.io.o5.e$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.h();
            }
        };
        this.t = new ViewTreeObserver.OnPreDrawListener() { // from class: sdk.pendo.io.o5.e$$ExternalSyntheticLambda8
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                return this.f$0.f();
            }
        };
        this.u = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: sdk.pendo.io.o5.e$$ExternalSyntheticLambda9
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                this.f$0.g();
            }
        };
        this.v = new k0.a() { // from class: sdk.pendo.io.o5.e$$ExternalSyntheticLambda10
            @Override // sdk.pendo.io.w7.k0.a
            public final void a(k0.b bVar) {
                this.f$0.a(bVar);
            }
        };
        this.i = aVar.caretWidthPx;
        this.j = aVar.caretHeightPx;
        this.q = aVar.getGuideId();
        this.g = aVar.getIsHideArrow();
        this.a = this.mGravity;
        ViewCompat.setAccessibilityPaneTitle(this, aVar.getPaneTitle());
        setClipChildren(false);
        setClipToPadding(false);
        final View anchorView = aVar.getAnchorView();
        if (anchorView != null) {
            this.d = new Rect();
            this.e = g1.a(anchorView);
            anchorView.getLocationInWindow(iArr);
            this.d.set(this.e);
            this.d.offsetTo(iArr[0], iArr[1]);
            this.mAnchorViewWeakRef = new WeakReference<>(anchorView);
            if (anchorView.getViewTreeObserver() == null || !anchorView.getViewTreeObserver().isAlive()) {
                return;
            }
            sdk.pendo.io.y7.a.a.a(new Runnable() { // from class: sdk.pendo.io.o5.e$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.a(anchorView);
                }
            });
        }
    }

    private List<Integer> getGravitiesOrderedAccordingToPreference() {
        ArrayList arrayList = new ArrayList(w);
        try {
            arrayList.remove(Integer.valueOf(this.a));
            arrayList.add(0, Integer.valueOf(this.a));
            return arrayList;
        } catch (Exception e) {
            PendoLogger.w(e, e.getMessage(), "PendoTooltipView getGravitiesOrderedAccordingToPreference");
            return arrayList;
        }
    }

    private void i() {
        sdk.pendo.io.o5.a aVar;
        View viewFindViewById = getRootView().findViewById(R.id.content);
        if (!(viewFindViewById instanceof ViewGroup) || (aVar = this.n) == null) {
            return;
        }
        ((ViewGroup) viewFindViewById).removeView(aVar);
        this.n = null;
    }

    private void j() {
        this.mScreenRect = g1.a(this.mRootView);
        updateScreenRectIgnoringMargins();
        Rect rect = this.f;
        int[] iArr = this.b;
        rect.offsetTo(iArr[0], iArr[1]);
        this.d.set(this.f);
        a(getGravitiesOrderedAccordingToPreference());
    }

    @Override // sdk.pendo.io.views.custom.PendoFloatingVisualGuideView
    public boolean consumeTouchEventIfOnPendoView(MotionEvent motionEvent) {
        View view;
        if (!isAttached() || !isShown()) {
            return false;
        }
        if (g1.a(motionEvent, this.mGuideView, this.mWindowMarginX, this.mWindowMarginY).booleanValue()) {
            return true;
        }
        if (this.n == null) {
            touchOutsideOfFloatingGuide();
            return !this.mTouchPassThrough;
        }
        if (!this.mSeeThrough || (view = this.mAnchorViewWeakRef.get()) == null || !g1.a(motionEvent, view, this.mWindowMarginX, this.mWindowMarginY).booleanValue()) {
            return true;
        }
        touchOutsideOfFloatingGuide();
        return false;
    }

    @Override // sdk.pendo.io.views.custom.PendoFloatingVisualGuideView
    public ViewGroup getViewGroupToTraverse() {
        return (ViewGroup) this.mGuideView;
    }

    void h() {
        if (this.p) {
            return;
        }
        KeyEvent.Callback callback = this.mGuideView;
        if (!(callback instanceof IBackgroundRenderView) || this.mDrawable == null) {
            return;
        }
        IBackgroundRenderView iBackgroundRenderView = (IBackgroundRenderView) callback;
        String mBackgroundImageUrl = iBackgroundRenderView.getMBackgroundImageUrl();
        String strTrim = mBackgroundImageUrl == null ? null : mBackgroundImageUrl.trim();
        if (TextUtils.isEmpty(strTrim)) {
            return;
        }
        if (v.a(strTrim)) {
            PendoLogger.w("PendoTooltipView refusing insecure bubble background URL", new Object[0]);
            this.p = true;
            return;
        }
        Point pointB = b();
        if (pointB == null) {
            return;
        }
        this.p = true;
        c();
        this.o = new a(pointB, new sdk.pendo.io.h8.a(strTrim, iBackgroundRenderView.getMImageFillType(), 0, 0, 0, null, pointB));
        external.sdk.pendo.io.glide.a.d(getContext().getApplicationContext()).asDrawable().m11804load(strTrim).override(pointB.x, pointB.y).disallowHardwareConfig().diskCacheStrategy(sdk.pendo.io.h.a.c).into(this.o);
    }

    @Override // sdk.pendo.io.views.custom.PendoFloatingVisualGuideView
    public boolean isAttached() {
        return this.mAttached;
    }

    @Override // sdk.pendo.io.views.custom.PendoFloatingVisualGuideView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        View view = this.mGuideView;
        if (view != null) {
            view.post(this.r);
        }
    }

    @Override // sdk.pendo.io.views.custom.PendoFloatingVisualGuideView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        View view = this.mGuideView;
        if (view != null) {
            view.removeCallbacks(this.r);
        }
        c();
        d dVar = this.mDrawable;
        if (dVar != null) {
            dVar.a((Drawable) null);
        }
        this.p = false;
        super.onDetachedFromWindow();
    }

    @Override // sdk.pendo.io.views.custom.PendoFloatingVisualGuideView, android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.mAttached) {
            super.onDraw(canvas);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        if (this.mAccessibilityManager.isTouchExplorationEnabled() && motionEvent.getPointerCount() == 1) {
            return onTouchEvent(sdk.pendo.io.w7.b.a(motionEvent));
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View view;
        View view2 = this.mGuideView;
        int measuredWidth = view2 != null ? view2.getMeasuredWidth() : 0;
        View view3 = this.mGuideView;
        int measuredHeight = view3 != null ? view3.getMeasuredHeight() : 0;
        View view4 = this.mGuideView;
        boolean z2 = (view4 == null || (measuredWidth == this.l && measuredHeight == this.m)) ? false : true;
        this.l = measuredWidth;
        this.m = measuredHeight;
        if (view4 != null) {
            view4.layout(view4.getLeft(), this.mGuideView.getTop(), this.mGuideView.getLeft() + measuredWidth, this.mGuideView.getTop() + measuredHeight);
        }
        if (!this.p && measuredWidth > 0 && measuredHeight > 0) {
            h();
        }
        if (z || z2) {
            WeakReference<View> weakReference = this.mAnchorViewWeakRef;
            if (weakReference != null && (view = weakReference.get()) != null) {
                this.f = g1.a(view);
                view.getLocationInWindow(this.b);
                Rect rect = this.f;
                int[] iArr = this.b;
                rect.offsetTo(iArr[0], iArr[1]);
                this.d.set(this.f);
            }
            Rect rect2 = this.mScreenRectWithoutMargins;
            float f = rect2.right - rect2.left;
            View view5 = this.mGuideView;
            if (view5 == null || view5.getWidth() > f) {
                a(getGravitiesOrderedAccordingToPreference(), (int) f);
            } else {
                a(getGravitiesOrderedAccordingToPreference());
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Object parent = getParent();
        if (!(parent instanceof View) || this.mGuideView == null) {
            return;
        }
        View view = (View) parent;
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        setMeasuredDimension(measuredWidth, measuredHeight);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int paddingTop = (measuredHeight - getPaddingTop()) - getPaddingBottom();
        this.mGuideView.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(paddingTop, Integer.MIN_VALUE));
    }

    @Override // sdk.pendo.io.views.custom.PendoFloatingVisualGuideView
    public void removeFromParent() {
        ViewParent parent = getParent();
        if (parent == null || !isAttached()) {
            return;
        }
        i();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this);
        }
    }

    @Override // sdk.pendo.io.views.custom.PendoFloatingVisualGuideView
    protected void removeViewListeners(View view) {
        e(view);
        d(view);
        super.removeViewListeners(view);
    }

    void setBackDrop(sdk.pendo.io.o5.a aVar) {
        this.n = aVar;
    }

    public void setTooltipPosition(int i) {
        this.k = i;
    }

    private Point b() {
        View view = this.mGuideView;
        if (view == null) {
            return null;
        }
        int width = view.getWidth();
        int height = view.getHeight();
        if (width <= 0 || height <= 0) {
            return null;
        }
        return new Point(width, height);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x004b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:16:0x004d A[Catch: Exception -> 0x0058, TryCatch #0 {Exception -> 0x0058, blocks: (B:3:0x0001, B:5:0x002c, B:7:0x0036, B:11:0x003e, B:12:0x0041, B:16:0x004d, B:18:0x0053, B:8:0x0038, B:10:0x003c), top: B:23:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x0053 A[Catch: Exception -> 0x0058, TRY_LEAVE, TryCatch #0 {Exception -> 0x0058, blocks: (B:3:0x0001, B:5:0x002c, B:7:0x0036, B:11:0x003e, B:12:0x0041, B:16:0x004d, B:18:0x0053, B:8:0x0038, B:10:0x003c), top: B:23:0x0001 }] */
    private boolean c(int i, int i2, int i3, int i4) {
        int i5;
        Rect rect;
        int i6;
        Rect rect2;
        int i7;
        int i8;
        try {
            Rect rect3 = this.mDrawRect;
            Rect rect4 = this.d;
            int i9 = rect4.right + i;
            int iCenterY = rect4.centerY() - (i4 / 2);
            Rect rect5 = this.d;
            rect3.set(i9, iCenterY, rect5.right + i3 + this.j + i, rect5.centerY() + (i4 / 2));
            if (!y0.a(this.mScreenRectWithoutMargins, this.mDrawRect)) {
                Rect rect6 = this.mDrawRect;
                int i10 = rect6.bottom;
                int i11 = this.mScreenRectWithoutMargins.bottom;
                if (i10 > i11) {
                    i5 = i11 - i10;
                } else {
                    int i12 = rect6.top;
                    if (i12 < i2) {
                        i5 = i2 - i12;
                    } else {
                        rect = this.mDrawRect;
                        i6 = rect.right;
                        rect2 = this.mScreenRectWithoutMargins;
                        if (i6 > rect2.right) {
                            return true;
                        }
                        i7 = rect.left;
                        i8 = rect2.left;
                        if (i7 < i8) {
                            rect.offset(i8 - i7, 0);
                        }
                    }
                }
                rect6.offset(0, i5);
                rect = this.mDrawRect;
                i6 = rect.right;
                rect2 = this.mScreenRectWithoutMargins;
                if (i6 > rect2.right) {
                    return true;
                }
                i7 = rect.left;
                i8 = rect2.left;
                if (i7 < i8) {
                    rect.offset(i8 - i7, 0);
                }
            }
        } catch (Exception e) {
            PendoLogger.w(e, e.getMessage(), "PendoTooltipView calculatePositionRight");
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x004b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:16:0x004d A[Catch: Exception -> 0x005a, TryCatch #0 {Exception -> 0x005a, blocks: (B:3:0x0001, B:5:0x002e, B:7:0x0038, B:11:0x0042, B:12:0x0045, B:16:0x004d, B:18:0x0055, B:8:0x003a, B:10:0x0040), top: B:23:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x0055 A[Catch: Exception -> 0x005a, TRY_LEAVE, TryCatch #0 {Exception -> 0x005a, blocks: (B:3:0x0001, B:5:0x002e, B:7:0x0038, B:11:0x0042, B:12:0x0045, B:16:0x004d, B:18:0x0055, B:8:0x003a, B:10:0x0040), top: B:23:0x0001 }] */
    private boolean d(int i, int i2, int i3, int i4) {
        int i5;
        Rect rect;
        int i6;
        int i7;
        try {
            Rect rect2 = this.mDrawRect;
            int iCenterX = this.d.centerX() - (i3 / 2);
            Rect rect3 = this.d;
            rect2.set(iCenterX, ((rect3.top - i4) - i) - this.j, rect3.centerX() + (i3 / 2), this.d.top - i);
            if (!y0.a(this.mScreenRectWithoutMargins, this.mDrawRect)) {
                Rect rect4 = this.mDrawRect;
                int i8 = rect4.right;
                Rect rect5 = this.mScreenRectWithoutMargins;
                int i9 = rect5.right;
                if (i8 > i9) {
                    i5 = i9 - i8;
                } else {
                    int i10 = rect4.left;
                    int i11 = rect5.left;
                    if (i10 < i11) {
                        i5 = i11 - i10;
                    } else {
                        rect = this.mDrawRect;
                        if (rect.top < i2) {
                            return true;
                        }
                        i6 = rect.bottom;
                        i7 = this.mScreenRectWithoutMargins.bottom;
                        if (i6 > i7) {
                            rect.offset(0, i7 - i6);
                        }
                    }
                }
                rect4.offset(i5, 0);
                rect = this.mDrawRect;
                if (rect.top < i2) {
                    return true;
                }
                i6 = rect.bottom;
                i7 = this.mScreenRectWithoutMargins.bottom;
                if (i6 > i7) {
                    rect.offset(0, i7 - i6);
                }
            }
        } catch (Exception e) {
            PendoLogger.w(e, e.getMessage(), "PendoTooltipView calculatePositionTop");
        }
        return false;
    }

    private boolean e() {
        View view = this.mGuideView;
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            if (viewGroup.getChildAt(i) instanceof PendoScrollView) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x004a A[PHI: r3
  0x004a: PHI (r3v5 sdk.pendo.io.views.custom.PendoFloatingVisualGuideView$OnFloatingGuideListener) = 
  (r3v4 sdk.pendo.io.views.custom.PendoFloatingVisualGuideView$OnFloatingGuideListener)
  (r3v11 sdk.pendo.io.views.custom.PendoFloatingVisualGuideView$OnFloatingGuideListener)
 binds: [B:19:0x0048, B:12:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:31:0x007b  */
    public /* synthetic */ boolean f() {
        PendoFloatingVisualGuideView.OnFloatingGuideListener onFloatingGuideListener;
        boolean z;
        sdk.pendo.io.o5.a aVar;
        if (this.mAttached) {
            WeakReference<View> weakReference = this.mAnchorViewWeakRef;
            if (weakReference != null && weakReference.get() != null) {
                View view = this.mAnchorViewWeakRef.get();
                sdk.pendo.io.w7.e.d().g();
                if (g1.a(view, 0)) {
                    AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain();
                    view.onInitializeAccessibilityNodeInfo(accessibilityNodeInfoObtain);
                    if (accessibilityNodeInfoObtain != null && !accessibilityNodeInfoObtain.isVisibleToUser() && (onFloatingGuideListener = this.mFloatingGuideListener) != null) {
                        onFloatingGuideListener.onShowFailed(this);
                    }
                } else {
                    onFloatingGuideListener = this.mFloatingGuideListener;
                    if (onFloatingGuideListener != null) {
                        onFloatingGuideListener.onShowFailed(this);
                    }
                }
                view.getLocationInWindow(this.b);
                if (this.c == null) {
                    int[] iArr = this.b;
                    this.c = new int[]{iArr[0], iArr[1]};
                }
                if (this.mGuideView != null) {
                    int[] iArr2 = this.b;
                    int i = iArr2[0];
                    int[] iArr3 = this.c;
                    if (i == iArr3[0] && iArr2[1] == iArr3[1]) {
                        z = false;
                    } else {
                        j();
                        z = true;
                    }
                } else {
                    z = false;
                }
                int[] iArr4 = this.c;
                int[] iArr5 = this.b;
                iArr4[0] = iArr5[0];
                iArr4[1] = iArr5[1];
                if (z && (aVar = this.n) != null) {
                    aVar.b();
                }
            }
        } else {
            PendoLogger.w("PendoTooltipView onPreDraw. not attached", new Object[0]);
            e((View) null);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g() {
        if (!this.mAttached) {
            d((View) null);
            return;
        }
        WeakReference<View> weakReference = this.mAnchorViewWeakRef;
        if (weakReference != null) {
            View view = weakReference.get();
            if (view == null) {
                PendoLogger.w("PendoTooltipView AnchorView is null", new Object[0]);
                return;
            }
            this.f = g1.a(view);
            view.getLocationInWindow(this.b);
            if (this.f.equals(this.e)) {
                return;
            }
            this.e.set(this.f);
            Rect rect = this.f;
            int[] iArr = this.b;
            rect.offsetTo(iArr[0], iArr[1]);
            this.d.set(this.f);
            a(getGravitiesOrderedAccordingToPreference());
        }
    }

    public void a(int i, int i2, int i3) {
        if (i3 == i) {
            return;
        }
        int paddingLeft = this.mGuideView.getPaddingLeft();
        int paddingTop = this.mGuideView.getPaddingTop();
        int paddingRight = this.mGuideView.getPaddingRight();
        int paddingBottom = this.mGuideView.getPaddingBottom();
        if (i3 == 0) {
            paddingRight -= i2;
        } else if (i3 == 1) {
            paddingLeft -= i2;
        } else if (i3 == 2) {
            paddingBottom -= i2;
        } else if (i3 == 3) {
            paddingTop -= i2;
        }
        if (i == 0) {
            paddingRight += i2;
            setTooltipPosition(0);
        } else if (i == 1) {
            paddingLeft += i2;
            setTooltipPosition(1);
        } else if (i == 2) {
            paddingBottom += i2;
            setTooltipPosition(2);
        } else if (i == 3) {
            paddingTop += i2;
            setTooltipPosition(3);
        } else if (i == 4) {
            setTooltipPosition(4);
        }
        this.mGuideView.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0053 A[Catch: Exception -> 0x0061, TryCatch #0 {Exception -> 0x0061, blocks: (B:2:0x0000, B:4:0x0033, B:6:0x003e, B:10:0x0046, B:11:0x0049, B:13:0x0053, B:17:0x005d, B:14:0x0055, B:16:0x005b, B:7:0x0040, B:9:0x0044), top: B:22:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:14:0x0055 A[Catch: Exception -> 0x0061, TryCatch #0 {Exception -> 0x0061, blocks: (B:2:0x0000, B:4:0x0033, B:6:0x003e, B:10:0x0046, B:11:0x0049, B:13:0x0053, B:17:0x005d, B:14:0x0055, B:16:0x005b, B:7:0x0040, B:9:0x0044), top: B:22:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:16:0x005b A[Catch: Exception -> 0x0061, TryCatch #0 {Exception -> 0x0061, blocks: (B:2:0x0000, B:4:0x0033, B:6:0x003e, B:10:0x0046, B:11:0x0049, B:13:0x0053, B:17:0x005d, B:14:0x0055, B:16:0x005b, B:7:0x0040, B:9:0x0044), top: B:22:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:25:? A[RETURN, SYNTHETIC] */
    private void b(int i, int i2, int i3) {
        int i4;
        Rect rect;
        int i5;
        Rect rect2;
        int i6;
        int i7;
        int i8;
        int i9;
        try {
            this.mDrawRect.set(this.d.centerX() - (i2 / 2), this.d.centerY() - (i3 / 2), this.d.centerX() + (i2 / 2), this.d.centerY() + (i3 / 2));
            if (y0.a(this.mScreenRectWithoutMargins, this.mDrawRect)) {
                return;
            }
            Rect rect3 = this.mDrawRect;
            int i10 = rect3.bottom;
            int i11 = this.mScreenRectWithoutMargins.bottom;
            if (i10 <= i11) {
                int i12 = rect3.top;
                if (i12 < i) {
                    i4 = i - i12;
                }
                rect = this.mDrawRect;
                i5 = rect.right;
                rect2 = this.mScreenRectWithoutMargins;
                i6 = rect2.right;
                if (i5 > i6) {
                    i9 = i6 - i5;
                } else {
                    i7 = rect.left;
                    i8 = rect2.left;
                    if (i7 < i8) {
                        return;
                    } else {
                        i9 = i8 - i7;
                    }
                }
                rect.offset(i9, 0);
            }
            i4 = i11 - i10;
            rect3.offset(0, i4);
            rect = this.mDrawRect;
            i5 = rect.right;
            rect2 = this.mScreenRectWithoutMargins;
            i6 = rect2.right;
            if (i5 > i6) {
                i9 = i6 - i5;
            } else {
                i7 = rect.left;
                i8 = rect2.left;
                if (i7 < i8) {
                    return;
                } else {
                    i9 = i8 - i7;
                }
            }
            rect.offset(i9, 0);
        } catch (Exception e) {
            PendoLogger.w(e, e.getMessage(), "PendoTooltipView calculatePositionCenter");
        }
    }

    private void c() {
        if (this.o == null) {
            return;
        }
        external.sdk.pendo.io.glide.a.d(getContext().getApplicationContext()).clear(this.o);
        this.o = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public View d() {
        View view = this.mGuideView;
        Object tag = view != null ? view.getTag() : null;
        if (tag instanceof GuideViewHolder) {
            return ((GuideViewHolder) tag).closeButton;
        }
        return null;
    }

    Drawable a(Drawable drawable, sdk.pendo.io.h8.a aVar) {
        return BackgroundRenderingUtils.a.a(drawable, aVar);
    }

    protected void e(final View view) {
        WeakReference<View> weakReference;
        if (view != null && (weakReference = this.mAnchorViewWeakRef) != null) {
            view = weakReference.get();
        }
        if (view == null || view.getViewTreeObserver() == null || !view.getViewTreeObserver().isAlive()) {
            PendoLogger.e("PendoTooltipView removePreDrawObserver failed", new Object[0]);
        } else {
            sdk.pendo.io.y7.a.a.a(new Runnable() { // from class: sdk.pendo.io.o5.e$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.c(view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int a() {
        Rect rect;
        Rect rect2 = this.d;
        return (rect2 == null || (rect = this.mScreenRectWithoutMargins) == null) ? AndroidUtils.h().y : y0.a(rect2, rect, this.mTopRule);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x004b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:16:0x004d A[Catch: Exception -> 0x0058, TryCatch #0 {Exception -> 0x0058, blocks: (B:3:0x0001, B:5:0x002c, B:7:0x0036, B:11:0x003e, B:12:0x0041, B:16:0x004d, B:18:0x0053, B:8:0x0038, B:10:0x003c), top: B:23:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x0053 A[Catch: Exception -> 0x0058, TRY_LEAVE, TryCatch #0 {Exception -> 0x0058, blocks: (B:3:0x0001, B:5:0x002c, B:7:0x0036, B:11:0x003e, B:12:0x0041, B:16:0x004d, B:18:0x0053, B:8:0x0038, B:10:0x003c), top: B:23:0x0001 }] */
    private boolean b(int i, int i2, int i3, int i4) {
        int i5;
        Rect rect;
        int i6;
        Rect rect2;
        int i7;
        int i8;
        try {
            Rect rect3 = this.mDrawRect;
            Rect rect4 = this.d;
            int i9 = ((rect4.left - i3) - i) - this.j;
            int iCenterY = rect4.centerY() - (i4 / 2);
            Rect rect5 = this.d;
            rect3.set(i9, iCenterY, rect5.left - i, rect5.centerY() + (i4 / 2));
            if (!y0.a(this.mScreenRectWithoutMargins, this.mDrawRect)) {
                Rect rect6 = this.mDrawRect;
                int i10 = rect6.bottom;
                int i11 = this.mScreenRectWithoutMargins.bottom;
                if (i10 > i11) {
                    i5 = i11 - i10;
                } else {
                    int i12 = rect6.top;
                    if (i12 < i2) {
                        i5 = i2 - i12;
                    } else {
                        rect = this.mDrawRect;
                        i6 = rect.left;
                        rect2 = this.mScreenRectWithoutMargins;
                        if (i6 < rect2.left) {
                            return true;
                        }
                        i7 = rect.right;
                        i8 = rect2.right;
                        if (i7 > i8) {
                            rect.offset(i8 - i7, 0);
                        }
                    }
                }
                rect6.offset(0, i5);
                rect = this.mDrawRect;
                i6 = rect.left;
                rect2 = this.mScreenRectWithoutMargins;
                if (i6 < rect2.left) {
                    return true;
                }
                i7 = rect.right;
                i8 = rect2.right;
                if (i7 > i8) {
                    rect.offset(i8 - i7, 0);
                }
            }
        } catch (Exception e) {
            PendoLogger.w(e, e.getMessage(), "PendoTooltipView calculatePositionLeft");
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(View view) {
        view.getViewTreeObserver().removeOnPreDrawListener(this.t);
    }

    protected void d(final View view) {
        WeakReference<View> weakReference;
        if (view != null && (weakReference = this.mAnchorViewWeakRef) != null) {
            view = weakReference.get();
        }
        if (view == null || view.getViewTreeObserver() == null || !view.getViewTreeObserver().isAlive()) {
            PendoLogger.e("PendoTooltipView removeGlobalLayoutObserver failed", new Object[0]);
        } else {
            sdk.pendo.io.y7.a.a.a(new Runnable() { // from class: sdk.pendo.io.o5.e$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.b(view);
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x004f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:16:0x0051 A[Catch: Exception -> 0x005a, TryCatch #0 {Exception -> 0x005a, blocks: (B:3:0x0001, B:5:0x002e, B:7:0x0038, B:11:0x0042, B:12:0x0045, B:16:0x0051, B:18:0x0055, B:8:0x003a, B:10:0x0040), top: B:23:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x0055 A[Catch: Exception -> 0x005a, TRY_LEAVE, TryCatch #0 {Exception -> 0x005a, blocks: (B:3:0x0001, B:5:0x002e, B:7:0x0038, B:11:0x0042, B:12:0x0045, B:16:0x0051, B:18:0x0055, B:8:0x003a, B:10:0x0040), top: B:23:0x0001 }] */
    private boolean a(int i, int i2, int i3, int i4) {
        int i5;
        Rect rect;
        int i6;
        try {
            Rect rect2 = this.mDrawRect;
            int iCenterX = this.d.centerX() - (i3 / 2);
            Rect rect3 = this.d;
            rect2.set(iCenterX, rect3.bottom + i, rect3.centerX() + (i3 / 2), this.d.bottom + i4 + i + this.j);
            if (!y0.a(this.mScreenRectWithoutMargins, this.mDrawRect)) {
                Rect rect4 = this.mDrawRect;
                int i7 = rect4.right;
                Rect rect5 = this.mScreenRectWithoutMargins;
                int i8 = rect5.right;
                if (i7 > i8) {
                    i5 = i8 - i7;
                } else {
                    int i9 = rect4.left;
                    int i10 = rect5.left;
                    if (i9 < i10) {
                        i5 = i10 - i9;
                    } else {
                        rect = this.mDrawRect;
                        if (rect.bottom > this.mScreenRectWithoutMargins.bottom) {
                            return true;
                        }
                        i6 = rect.top;
                        if (i6 < i2) {
                            rect.offset(0, i2 - i6);
                        }
                    }
                }
                rect4.offset(i5, 0);
                rect = this.mDrawRect;
                if (rect.bottom > this.mScreenRectWithoutMargins.bottom) {
                    return true;
                }
                i6 = rect.top;
                if (i6 < i2) {
                    rect.offset(0, i2 - i6);
                }
            }
        } catch (Exception e) {
            PendoLogger.w(e, e.getMessage(), "PendoTooltipView calculatePositionBottom");
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(View view) {
        view.getViewTreeObserver().removeOnGlobalLayoutListener(this.u);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(final List list) {
        sdk.pendo.io.y7.a.a.a(new Runnable() { // from class: sdk.pendo.io.o5.e$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.b(list);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(List list) {
        this.mGuideView.getViewTreeObserver().removeOnGlobalLayoutListener(this.s);
        a((List<Integer>) list);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x009d A[Catch: Exception -> 0x011e, TryCatch #0 {Exception -> 0x011e, blocks: (B:3:0x0002, B:7:0x000c, B:10:0x0014, B:12:0x0023, B:14:0x0032, B:17:0x0041, B:19:0x0051, B:21:0x0057, B:35:0x008f, B:40:0x0099, B:42:0x009d, B:43:0x00ba, B:45:0x00da, B:56:0x00fd, B:55:0x00fa, B:52:0x00f3, B:49:0x00ec, B:57:0x0100, B:59:0x0109, B:23:0x0061, B:25:0x0067, B:28:0x0072, B:30:0x0078, B:32:0x0082, B:34:0x0088, B:39:0x0096, B:61:0x0111, B:63:0x0115, B:64:0x0118), top: B:69:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00da A[Catch: Exception -> 0x011e, TryCatch #0 {Exception -> 0x011e, blocks: (B:3:0x0002, B:7:0x000c, B:10:0x0014, B:12:0x0023, B:14:0x0032, B:17:0x0041, B:19:0x0051, B:21:0x0057, B:35:0x008f, B:40:0x0099, B:42:0x009d, B:43:0x00ba, B:45:0x00da, B:56:0x00fd, B:55:0x00fa, B:52:0x00f3, B:49:0x00ec, B:57:0x0100, B:59:0x0109, B:23:0x0061, B:25:0x0067, B:28:0x0072, B:30:0x0078, B:32:0x0082, B:34:0x0088, B:39:0x0096, B:61:0x0111, B:63:0x0115, B:64:0x0118), top: B:69:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ec A[Catch: Exception -> 0x011e, TryCatch #0 {Exception -> 0x011e, blocks: (B:3:0x0002, B:7:0x000c, B:10:0x0014, B:12:0x0023, B:14:0x0032, B:17:0x0041, B:19:0x0051, B:21:0x0057, B:35:0x008f, B:40:0x0099, B:42:0x009d, B:43:0x00ba, B:45:0x00da, B:56:0x00fd, B:55:0x00fa, B:52:0x00f3, B:49:0x00ec, B:57:0x0100, B:59:0x0109, B:23:0x0061, B:25:0x0067, B:28:0x0072, B:30:0x0078, B:32:0x0082, B:34:0x0088, B:39:0x0096, B:61:0x0111, B:63:0x0115, B:64:0x0118), top: B:69:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f3 A[Catch: Exception -> 0x011e, TryCatch #0 {Exception -> 0x011e, blocks: (B:3:0x0002, B:7:0x000c, B:10:0x0014, B:12:0x0023, B:14:0x0032, B:17:0x0041, B:19:0x0051, B:21:0x0057, B:35:0x008f, B:40:0x0099, B:42:0x009d, B:43:0x00ba, B:45:0x00da, B:56:0x00fd, B:55:0x00fa, B:52:0x00f3, B:49:0x00ec, B:57:0x0100, B:59:0x0109, B:23:0x0061, B:25:0x0067, B:28:0x0072, B:30:0x0078, B:32:0x0082, B:34:0x0088, B:39:0x0096, B:61:0x0111, B:63:0x0115, B:64:0x0118), top: B:69:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00fa A[Catch: Exception -> 0x011e, TryCatch #0 {Exception -> 0x011e, blocks: (B:3:0x0002, B:7:0x000c, B:10:0x0014, B:12:0x0023, B:14:0x0032, B:17:0x0041, B:19:0x0051, B:21:0x0057, B:35:0x008f, B:40:0x0099, B:42:0x009d, B:43:0x00ba, B:45:0x00da, B:56:0x00fd, B:55:0x00fa, B:52:0x00f3, B:49:0x00ec, B:57:0x0100, B:59:0x0109, B:23:0x0061, B:25:0x0067, B:28:0x0072, B:30:0x0078, B:32:0x0082, B:34:0x0088, B:39:0x0096, B:61:0x0111, B:63:0x0115, B:64:0x0118), top: B:69:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0109 A[Catch: Exception -> 0x011e, TryCatch #0 {Exception -> 0x011e, blocks: (B:3:0x0002, B:7:0x000c, B:10:0x0014, B:12:0x0023, B:14:0x0032, B:17:0x0041, B:19:0x0051, B:21:0x0057, B:35:0x008f, B:40:0x0099, B:42:0x009d, B:43:0x00ba, B:45:0x00da, B:56:0x00fd, B:55:0x00fa, B:52:0x00f3, B:49:0x00ec, B:57:0x0100, B:59:0x0109, B:23:0x0061, B:25:0x0067, B:28:0x0072, B:30:0x0078, B:32:0x0082, B:34:0x0088, B:39:0x0096, B:61:0x0111, B:63:0x0115, B:64:0x0118), top: B:69:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:72:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:42:0x009d, please report this as an issue */
    protected void a(List<Integer> list) {
        int backDropPaddingTop;
        int backDropPaddingRight;
        int i;
        boolean z;
        Point point;
        int i2;
        try {
            if (isAttached()) {
                if (list != null && !list.isEmpty()) {
                    int iIntValue = list.remove(0).intValue();
                    sdk.pendo.io.o5.a aVar = this.n;
                    if (aVar != null) {
                        backDropPaddingTop = (int) aVar.getBackDropPaddingTop();
                        backDropPaddingRight = (int) this.n.getBackDropPaddingRight();
                    } else {
                        backDropPaddingTop = 0;
                        backDropPaddingRight = 0;
                    }
                    int i3 = this.mScreenRectWithoutMargins.top + this.mTopRule;
                    if (a(backDropPaddingTop)) {
                        return;
                    }
                    int width = this.mGuideView.getWidth();
                    int height = this.mGuideView.getHeight();
                    if (iIntValue == 3) {
                        if (a(backDropPaddingTop, i3, width, height)) {
                            PendoLogger.w("PendoTooltipView not enough space for BOTTOM", new Object[0]);
                            a(list);
                            return;
                        }
                        if (iIntValue != this.mGravity) {
                            PendoLogger.w("PendoTooltipView gravity changed from " + this.mGravity + " to " + iIntValue, new Object[0]);
                            this.mGravity = iIntValue;
                        }
                        this.mGuideView.setTranslationX(this.mDrawRect.left - this.mWindowMarginX);
                        this.mGuideView.setTranslationY(this.mDrawRect.top - this.mWindowMarginY);
                        if (this.mDrawable != null) {
                            a(iIntValue, this.h);
                            d dVar = this.mDrawable;
                            int i4 = this.mBorderPadding / 2;
                            z = this.g;
                            if (z) {
                                point = null;
                            } else {
                                point = this.h;
                            }
                            Point point2 = point;
                            if (z) {
                                i2 = 0;
                            } else {
                                i2 = this.j;
                            }
                            dVar.a(iIntValue, i4, point2, i2, z ? 0 : this.i);
                        }
                        Rect rect = this.mScreenRectWithoutMargins;
                        i = rect.right - rect.left;
                        if (i > 0) {
                            ((PendoLinearLayout) this.mGuideView).setLayoutMaxWidth(i);
                            return;
                        }
                        return;
                    }
                    if (iIntValue == 2) {
                        if (d(backDropPaddingTop, i3, width, height)) {
                            PendoLogger.w("PendoTooltipView not enough space for TOP", new Object[0]);
                            a(list);
                            return;
                        }
                        if (iIntValue != this.mGravity) {
                            PendoLogger.w("PendoTooltipView gravity changed from " + this.mGravity + " to " + iIntValue, new Object[0]);
                            this.mGravity = iIntValue;
                        }
                        this.mGuideView.setTranslationX(this.mDrawRect.left - this.mWindowMarginX);
                        this.mGuideView.setTranslationY(this.mDrawRect.top - this.mWindowMarginY);
                        if (this.mDrawable != null) {
                            a(iIntValue, this.h);
                            d dVar2 = this.mDrawable;
                            int i5 = this.mBorderPadding / 2;
                            z = this.g;
                            if (z) {
                                point = null;
                            } else {
                                point = this.h;
                            }
                            Point point3 = point;
                            if (z) {
                                i2 = 0;
                            } else {
                                i2 = this.j;
                            }
                            dVar2.a(iIntValue, i5, point3, i2, z ? 0 : this.i);
                        }
                        Rect rect2 = this.mScreenRectWithoutMargins;
                        i = rect2.right - rect2.left;
                        if (i > 0) {
                            ((PendoLinearLayout) this.mGuideView).setLayoutMaxWidth(i);
                            return;
                        }
                        return;
                    }
                    if (iIntValue == 1) {
                        if (c(backDropPaddingRight, i3, width, height)) {
                            PendoLogger.w("PendoTooltipView not enough space for RIGHT", new Object[0]);
                            a(list);
                            return;
                        }
                        if (iIntValue != this.mGravity) {
                            PendoLogger.w("PendoTooltipView gravity changed from " + this.mGravity + " to " + iIntValue, new Object[0]);
                            this.mGravity = iIntValue;
                        }
                        this.mGuideView.setTranslationX(this.mDrawRect.left - this.mWindowMarginX);
                        this.mGuideView.setTranslationY(this.mDrawRect.top - this.mWindowMarginY);
                        if (this.mDrawable != null) {
                            a(iIntValue, this.h);
                            d dVar3 = this.mDrawable;
                            int i6 = this.mBorderPadding / 2;
                            z = this.g;
                            if (z) {
                                point = null;
                            } else {
                                point = this.h;
                            }
                            Point point4 = point;
                            if (z) {
                                i2 = 0;
                            } else {
                                i2 = this.j;
                            }
                            dVar3.a(iIntValue, i6, point4, i2, z ? 0 : this.i);
                        }
                        Rect rect3 = this.mScreenRectWithoutMargins;
                        i = rect3.right - rect3.left;
                        if (i > 0) {
                            ((PendoLinearLayout) this.mGuideView).setLayoutMaxWidth(i);
                            return;
                        }
                        return;
                    }
                    if (iIntValue == 0) {
                        if (b(backDropPaddingRight, i3, width, height)) {
                            PendoLogger.w("PendoTooltipView not enough space for LEFT", new Object[0]);
                            a(list);
                            return;
                        }
                    } else if (iIntValue == 4) {
                        b(i3, width, height);
                    }
                    if (iIntValue != this.mGravity) {
                        PendoLogger.w("PendoTooltipView gravity changed from " + this.mGravity + " to " + iIntValue, new Object[0]);
                        this.mGravity = iIntValue;
                    }
                    this.mGuideView.setTranslationX(this.mDrawRect.left - this.mWindowMarginX);
                    this.mGuideView.setTranslationY(this.mDrawRect.top - this.mWindowMarginY);
                    if (this.mDrawable != null) {
                        a(iIntValue, this.h);
                        d dVar4 = this.mDrawable;
                        int i7 = this.mBorderPadding / 2;
                        z = this.g;
                        if (z) {
                            point = null;
                        } else {
                            point = this.h;
                        }
                        Point point5 = point;
                        if (z) {
                            i2 = 0;
                        } else {
                            i2 = this.j;
                        }
                        dVar4.a(iIntValue, i7, point5, i2, z ? 0 : this.i);
                    }
                    Rect rect4 = this.mScreenRectWithoutMargins;
                    i = rect4.right - rect4.left;
                    if (i > 0) {
                        ((PendoLinearLayout) this.mGuideView).setLayoutMaxWidth(i);
                        return;
                    }
                    return;
                }
                PendoFloatingVisualGuideView.OnFloatingGuideListener onFloatingGuideListener = this.mFloatingGuideListener;
                if (onFloatingGuideListener != null) {
                    onFloatingGuideListener.onShowFailed(this);
                }
                setVisibility(8);
            }
        } catch (Exception e) {
            PendoLogger.w(e, e.getMessage(), "PendoTooltipView calculatePositions");
        }
    }

    private boolean a(int i) {
        if ((this.mGuideView instanceof PendoLinearLayout) && e()) {
            int iMax = Math.max(0, (a() - i) - this.j);
            PendoLinearLayout pendoLinearLayout = (PendoLinearLayout) this.mGuideView;
            if (pendoLinearLayout.getLayoutMaxHeight() == iMax) {
                return false;
            }
            pendoLinearLayout.setLayoutMaxHeight(iMax);
            pendoLinearLayout.requestLayout();
            if (pendoLinearLayout.getHeight() > iMax) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(int i) {
        this.mGuideView.getViewTreeObserver().addOnGlobalLayoutListener(this.s);
        ((PendoLinearLayout) this.mGuideView).setLayoutMaxWidth(i);
        this.mGuideView.requestLayout();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005a  */
    /* JADX WARN: Code duplicated, block: B:25:0x006a A[Catch: Exception -> 0x0078, TryCatch #0 {Exception -> 0x0078, blocks: (B:4:0x0005, B:16:0x0044, B:17:0x0046, B:26:0x0070, B:24:0x0063, B:25:0x006a, B:6:0x0014, B:8:0x0023, B:9:0x0027, B:15:0x0040, B:11:0x002c, B:12:0x0031, B:14:0x0036), top: B:31:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:33:? A[RETURN, SYNTHETIC] */
    private void a(int i, Point point) {
        Rect rect;
        int i2;
        int iCenterY;
        int i3;
        try {
            if (i == 3) {
                point.x = this.d.centerX();
                iCenterY = this.d.bottom;
            } else if (i == 2) {
                point.x = this.d.centerX();
                iCenterY = this.d.top;
            } else {
                if (i != 1) {
                    if (i == 0) {
                        rect = this.d;
                        i2 = rect.left;
                    } else if (this.mGravity == 4) {
                        point.x = this.d.centerX();
                        rect = this.d;
                        iCenterY = rect.centerY();
                    }
                    int i4 = point.x;
                    Rect rect2 = this.mDrawRect;
                    int i5 = i4 - rect2.left;
                    point.x = i5;
                    i3 = point.y - rect2.top;
                    point.y = i3;
                    if (this.g) {
                    }
                    if (i != 0 || i == 1) {
                        point.y = i3 - (this.mBorderPadding / 2);
                    } else if (i == 2 || i == 3) {
                        point.x = i5 - (this.mBorderPadding / 2);
                    }
                    a(i, this.j, this.k);
                }
                rect = this.d;
                i2 = rect.right;
                point.x = i2;
                iCenterY = rect.centerY();
            }
            point.y = iCenterY;
            int i6 = point.x;
            Rect rect3 = this.mDrawRect;
            int i7 = i6 - rect3.left;
            point.x = i7;
            i3 = point.y - rect3.top;
            point.y = i3;
            if (this.g) {
                if (i != 0) {
                    point.y = i3 - (this.mBorderPadding / 2);
                } else {
                    point.y = i3 - (this.mBorderPadding / 2);
                }
                a(i, this.j, this.k);
            }
        } catch (Exception e) {
            PendoLogger.w(e, e.getMessage(), "PendoTooltipView getAnchorPoint");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(k0.b bVar) {
        View view;
        if (bVar == k0.b.DISABLED) {
            VisualGuidesManager.getInstance().removeShowingGuide();
            return;
        }
        if (bVar == k0.b.UPDATED) {
            WeakReference<View> weakReference = this.mAnchorViewWeakRef;
            if (weakReference != null && (view = weakReference.get()) != null) {
                view.getLocationInWindow(this.b);
            }
            j();
            final sdk.pendo.io.o5.a aVar = this.n;
            if (aVar != null) {
                Objects.requireNonNull(aVar);
                aVar.post(new Runnable() { // from class: sdk.pendo.io.o5.e$$ExternalSyntheticLambda3
                    @Override // java.lang.Runnable
                    public final void run() {
                        aVar.b();
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        view.getViewTreeObserver().addOnGlobalLayoutListener(this.u);
        view.getViewTreeObserver().addOnPreDrawListener(this.t);
        view.addOnAttachStateChangeListener(this.mAnchorViewAttachedStateListener);
        if (view instanceof k0) {
            ((k0) view).a(this.v);
        }
    }

    private void a(final List<Integer> list, final int i) {
        if (i <= 0) {
            return;
        }
        try {
            this.s = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: sdk.pendo.io.o5.e$$ExternalSyntheticLambda0
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    this.f$0.c(list);
                }
            };
            sdk.pendo.io.y7.a.a.a(new Runnable() { // from class: sdk.pendo.io.o5.e$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.b(i);
                }
            });
        } catch (Exception e) {
            PendoLogger.w(e, e.getMessage(), "PendoTooltipView resizeAndCalcPositions");
        }
    }
}
