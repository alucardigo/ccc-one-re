package com.cccis.cccone.views.home;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.compose.ui.platform.ComposeView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.cccis.cccone.R;
import com.cccis.cccone.databinding.HomeViewNewBinding;
import com.cccis.framework.ui.widget.CCCFrameLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HomeView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\f\"\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u001b\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u001f\u001a\u00020 ¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010#\u001a\u00020$¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010'\u001a\u00020(¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010+\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001e¨\u0006-"}, d2 = {"Lcom/cccis/cccone/views/home/HomeView;", "Lcom/cccis/framework/ui/widget/CCCFrameLayout;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "isScrollable", "", "()Z", "setScrollable", "(Z)V", "binding", "Lcom/cccis/cccone/databinding/HomeViewNewBinding;", "getBinding", "()Lcom/cccis/cccone/databinding/HomeViewNewBinding;", "swipeRefreshLayout", "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;", "getSwipeRefreshLayout", "()Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;", "scrollView", "Landroid/widget/ScrollView;", "getScrollView", "()Landroid/widget/ScrollView;", "scrollContentView", "Landroid/widget/LinearLayout;", "getScrollContentView", "()Landroid/widget/LinearLayout;", "actionBarView", "Lcom/cccis/cccone/views/home/ActionBarView;", "getActionBarView", "()Lcom/cccis/cccone/views/home/ActionBarView;", "contentFrame", "Landroid/widget/FrameLayout;", "getContentFrame", "()Landroid/widget/FrameLayout;", "composeBar", "Landroidx/compose/ui/platform/ComposeView;", "getComposeBar", "()Landroidx/compose/ui/platform/ComposeView;", "underBarContent", "getUnderBarContent", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class HomeView extends CCCFrameLayout {
    public static final int $stable = 8;
    private final ActionBarView actionBarView;
    private final HomeViewNewBinding binding;
    private final ComposeView composeBar;
    private final FrameLayout contentFrame;
    private boolean isScrollable;
    private final LinearLayout scrollContentView;
    private final ScrollView scrollView;
    private final SwipeRefreshLayout swipeRefreshLayout;
    private final LinearLayout underBarContent;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HomeView(Context ctx) {
        this(ctx, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HomeView(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeView(Context ctx, AttributeSet attributeSet, int i) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.isScrollable = true;
        HomeViewNewBinding homeViewNewBindingInflate = HomeViewNewBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(homeViewNewBindingInflate, "inflate(...)");
        this.binding = homeViewNewBindingInflate;
        SwipeRefreshLayout swipeRefreshLayout = homeViewNewBindingInflate.swipeRefreshLayout;
        Intrinsics.checkNotNullExpressionValue(swipeRefreshLayout, "swipeRefreshLayout");
        this.swipeRefreshLayout = swipeRefreshLayout;
        ScrollView scrollView = homeViewNewBindingInflate.scrollView;
        Intrinsics.checkNotNullExpressionValue(scrollView, "scrollView");
        this.scrollView = scrollView;
        LinearLayout scrollContent = homeViewNewBindingInflate.scrollContent;
        Intrinsics.checkNotNullExpressionValue(scrollContent, "scrollContent");
        this.scrollContentView = scrollContent;
        ActionBarView actionBarView = homeViewNewBindingInflate.homeActionBar;
        actionBarView.initForNewDesign();
        Intrinsics.checkNotNullExpressionValue(actionBarView, "also(...)");
        this.actionBarView = actionBarView;
        FrameLayout contentFrame = homeViewNewBindingInflate.contentFrame;
        Intrinsics.checkNotNullExpressionValue(contentFrame, "contentFrame");
        this.contentFrame = contentFrame;
        ComposeView composeActionBar = homeViewNewBindingInflate.composeActionBar;
        Intrinsics.checkNotNullExpressionValue(composeActionBar, "composeActionBar");
        this.composeBar = composeActionBar;
        LinearLayout underBarContainer = homeViewNewBindingInflate.underBarContainer;
        Intrinsics.checkNotNullExpressionValue(underBarContainer, "underBarContainer");
        this.underBarContent = underBarContainer;
        swipeRefreshLayout.setColorSchemeResources(R.color.primaryBlue, R.color.primaryBlue, R.color.primaryBlue);
        scrollView.setOnTouchListener(new View.OnTouchListener() { // from class: com.cccis.cccone.views.home.HomeView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return HomeView._init_$lambda$0(this.f$0, view, motionEvent);
            }
        });
    }

    public /* synthetic */ HomeView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX INFO: renamed from: isScrollable, reason: from getter */
    public final boolean getIsScrollable() {
        return this.isScrollable;
    }

    public final void setScrollable(boolean z) {
        this.isScrollable = z;
    }

    public final HomeViewNewBinding getBinding() {
        return this.binding;
    }

    public final SwipeRefreshLayout getSwipeRefreshLayout() {
        return this.swipeRefreshLayout;
    }

    public final ScrollView getScrollView() {
        return this.scrollView;
    }

    public final LinearLayout getScrollContentView() {
        return this.scrollContentView;
    }

    public final ActionBarView getActionBarView() {
        return this.actionBarView;
    }

    public final FrameLayout getContentFrame() {
        return this.contentFrame;
    }

    public final ComposeView getComposeBar() {
        return this.composeBar;
    }

    public final LinearLayout getUnderBarContent() {
        return this.underBarContent;
    }

    static final boolean _init_$lambda$0(HomeView homeView, View view, MotionEvent motionEvent) {
        return !homeView.isScrollable;
    }
}
