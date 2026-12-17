package com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.swipe;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.cccis.cccone.R;
import com.cccis.cccone.databinding.ChecklistCellOverlayViewBinding;
import com.cccis.cccone.databinding.WorkFileChecklistSopitemLeftRightListViewItemBinding;
import com.cccis.framework.core.android.tools.ColorResCache;
import com.cccis.framework.core.android.tools.ViewUtil;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.xenione.libs.swipemaker.SwipeLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SopItemLeftRightSwipeCell.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u00103\u001a\u000204H\u0016J \u00105\u001a\u0002042\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u00020\u00072\u0006\u00109\u001a\u000207H\u0016J\b\u0010A\u001a\u000204H\u0014J\b\u0010B\u001a\u000204H\u0014R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\u00020\u000f8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00138TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u000f8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0011R\u0014\u0010\u0018\u001a\u00020\u00138TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u001b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u001f8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010 R\u0014\u0010!\u001a\u00020\u000f8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\u0011R\u0014\u0010#\u001a\u00020$8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0014\u0010'\u001a\u00020\u001b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b(\u0010\u001dR\u0014\u0010)\u001a\u00020$8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b*\u0010&R\u0014\u0010+\u001a\u00020,8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.R\u0014\u0010/\u001a\u00020,8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b0\u0010.R\u000e\u00101\u001a\u000202X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010:\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0012\u0010;\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u001e\u0010<\u001a\u00020\u00078\u0000@\u0000X\u0081\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@¨\u0006C"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItems/swipe/SopItemLeftRightSwipeCell;", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItems/swipe/SopItemCell;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "overlayBinding", "Lcom/cccis/cccone/databinding/ChecklistCellOverlayViewBinding;", "binding", "Lcom/cccis/cccone/databinding/WorkFileChecklistSopitemLeftRightListViewItemBinding;", "overlayView", "Landroid/view/View;", "getOverlayView", "()Landroid/view/View;", "nameTextView", "Landroid/widget/TextView;", "getNameTextView", "()Landroid/widget/TextView;", "statusIndicatorView", "getStatusIndicatorView", "modifiedByTextView", "getModifiedByTextView", "modifiedByInfoLayout", "Landroid/widget/LinearLayout;", "getModifiedByInfoLayout", "()Landroid/widget/LinearLayout;", "isMandatoryImageView", "Landroid/widget/ImageView;", "()Landroid/widget/ImageView;", "dividerView", "getDividerView", "frameLayout", "Landroid/widget/FrameLayout;", "getFrameLayout", "()Landroid/widget/FrameLayout;", "textContainer", "getTextContainer", "shadowView", "getShadowView", "leftActionView", "Landroid/widget/Button;", "getLeftActionView", "()Landroid/widget/Button;", "rightActionView", "getRightActionView", "onClickListener", "Landroid/view/View$OnClickListener;", "doInitialViewsLocation", "", "onTranslateChange", "globalPercent", "", FirebaseAnalytics.Param.INDEX, "relativePercent", "rightCellBackgroundColor", "leftCellBackgroundColor", "homeRoundingRadiusPx", "getHomeRoundingRadiusPx$androidApp", "()I", "setHomeRoundingRadiusPx$androidApp", "(I)V", "setup", "configureCellActions", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SopItemLeftRightSwipeCell extends SopItemCell {
    public static final int $stable = 8;
    private final WorkFileChecklistSopitemLeftRightListViewItemBinding binding;
    private int homeRoundingRadiusPx;
    private int leftCellBackgroundColor;
    private final View.OnClickListener onClickListener;
    private final ChecklistCellOverlayViewBinding overlayBinding;
    private int rightCellBackgroundColor;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SopItemLeftRightSwipeCell(Context ctx) {
        this(ctx, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SopItemLeftRightSwipeCell(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SopItemLeftRightSwipeCell(Context ctx, AttributeSet attributeSet, int i) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        SopItemLeftRightSwipeCell sopItemLeftRightSwipeCell = this;
        ChecklistCellOverlayViewBinding checklistCellOverlayViewBindingInflate = ChecklistCellOverlayViewBinding.inflate(LayoutInflater.from(ctx), sopItemLeftRightSwipeCell, true);
        Intrinsics.checkNotNullExpressionValue(checklistCellOverlayViewBindingInflate, "inflate(...)");
        this.overlayBinding = checklistCellOverlayViewBindingInflate;
        WorkFileChecklistSopitemLeftRightListViewItemBinding workFileChecklistSopitemLeftRightListViewItemBindingInflate = WorkFileChecklistSopitemLeftRightListViewItemBinding.inflate(LayoutInflater.from(ctx), sopItemLeftRightSwipeCell, true);
        Intrinsics.checkNotNullExpressionValue(workFileChecklistSopitemLeftRightListViewItemBindingInflate, "inflate(...)");
        this.binding = workFileChecklistSopitemLeftRightListViewItemBindingInflate;
        setup();
        this.onClickListener = new View.OnClickListener() { // from class: com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.swipe.SopItemLeftRightSwipeCell$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SopItemLeftRightSwipeCell.onClickListener$lambda$0(this.f$0, view);
            }
        };
        this.rightCellBackgroundColor = -1;
        this.leftCellBackgroundColor = -1;
        this.homeRoundingRadiusPx = -1;
    }

    public /* synthetic */ SopItemLeftRightSwipeCell(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.swipe.SopItemCell
    protected View getOverlayView() {
        FrameLayout overlayView = this.overlayBinding.overlayView;
        Intrinsics.checkNotNullExpressionValue(overlayView, "overlayView");
        return overlayView;
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.swipe.SopItemCell
    protected TextView getNameTextView() {
        TextView nameLabel = this.binding.nameLabel;
        Intrinsics.checkNotNullExpressionValue(nameLabel, "nameLabel");
        return nameLabel;
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.swipe.SopItemCell
    protected View getStatusIndicatorView() {
        View statusIndicatorView = this.binding.statusIndicatorView;
        Intrinsics.checkNotNullExpressionValue(statusIndicatorView, "statusIndicatorView");
        return statusIndicatorView;
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.swipe.SopItemCell
    protected TextView getModifiedByTextView() {
        TextView modifiedByLabel = this.binding.modifiedByLabel;
        Intrinsics.checkNotNullExpressionValue(modifiedByLabel, "modifiedByLabel");
        return modifiedByLabel;
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.swipe.SopItemCell
    protected LinearLayout getModifiedByInfoLayout() {
        LinearLayout modifiedByInfoContainer = this.binding.modifiedByInfoContainer;
        Intrinsics.checkNotNullExpressionValue(modifiedByInfoContainer, "modifiedByInfoContainer");
        return modifiedByInfoContainer;
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.swipe.SopItemCell
    protected ImageView isMandatoryImageView() {
        ImageView isMandatoryImageview = this.binding.isMandatoryImageview;
        Intrinsics.checkNotNullExpressionValue(isMandatoryImageview, "isMandatoryImageview");
        return isMandatoryImageview;
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.swipe.SopItemCell
    protected View getDividerView() {
        View divider = this.binding.divider;
        Intrinsics.checkNotNullExpressionValue(divider, "divider");
        return divider;
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.swipe.SopItemCell
    protected FrameLayout getFrameLayout() {
        FrameLayout frame = this.binding.frame;
        Intrinsics.checkNotNullExpressionValue(frame, "frame");
        return frame;
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.swipe.SopItemCell
    protected LinearLayout getTextContainer() {
        LinearLayout textContainer = this.binding.textContainer;
        Intrinsics.checkNotNullExpressionValue(textContainer, "textContainer");
        return textContainer;
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.swipe.SopItemCell
    protected FrameLayout getShadowView() {
        FrameLayout dropShadow = this.binding.dropShadow;
        Intrinsics.checkNotNullExpressionValue(dropShadow, "dropShadow");
        return dropShadow;
    }

    private final Button getLeftActionView() {
        Button leftAction = this.binding.leftAction;
        Intrinsics.checkNotNullExpressionValue(leftAction, "leftAction");
        return leftAction;
    }

    private final Button getRightActionView() {
        Button rightAction = this.binding.rightAction;
        Intrinsics.checkNotNullExpressionValue(rightAction, "rightAction");
        return rightAction;
    }

    static final void onClickListener$lambda$0(SopItemLeftRightSwipeCell sopItemLeftRightSwipeCell, View view) {
        SopItemCell.Delegate delegate = sopItemLeftRightSwipeCell.getDelegate();
        CellActionInfo leftActionInfo = sopItemLeftRightSwipeCell.getLeftActionInfo();
        CellActionInfo rightActionInfo = sopItemLeftRightSwipeCell.getRightActionInfo();
        if (delegate == null || leftActionInfo == null || rightActionInfo == null) {
            return;
        }
        SopItemLeftRightSwipeCell sopItemLeftRightSwipeCell2 = sopItemLeftRightSwipeCell;
        if (view != sopItemLeftRightSwipeCell.getLeftActionView()) {
            leftActionInfo = rightActionInfo;
        }
        delegate.onCellActionTapped(sopItemLeftRightSwipeCell2, leftActionInfo);
    }

    @Override // com.xenione.libs.swipemaker.AbsCoordinatorLayout
    public void doInitialViewsLocation() {
        if (getSwipeLayout() != null) {
            return;
        }
        SwipeLayout foregroundView = this.binding.foregroundView;
        Intrinsics.checkNotNullExpressionValue(foregroundView, "foregroundView");
        foregroundView.setOnTranslateChangeListener(this);
        foregroundView.anchor(Integer.valueOf(-getWidth()), 0, Integer.valueOf(getRight()));
        setSwipeLayout(foregroundView);
    }

    @Override // com.xenione.libs.swipemaker.SwipeLayout.OnTranslateChangeListener
    public void onTranslateChange(float globalPercent, int index, float relativePercent) {
        ensureSingleOpenView();
        SwipeLayout swipeLayout = getSwipeLayout();
        Button leftActionView = getLeftActionView();
        Button rightActionView = getRightActionView();
        CellActionInfo leftActionInfo = getLeftActionInfo();
        CellActionInfo rightActionInfo = getRightActionInfo();
        if (swipeLayout == null || leftActionView == null || rightActionView == null || leftActionInfo == null || rightActionInfo == null) {
            return;
        }
        swipeLayout.anchor(Integer.valueOf(-getWidth()), Integer.valueOf(-rightActionView.getWidth()), 0, Integer.valueOf(leftActionView.getRight()), Integer.valueOf(getRight()));
        if (globalPercent == 1.0f || globalPercent == 0.0f) {
            if (globalPercent != 1.0f) {
                leftActionInfo = rightActionInfo;
            }
            fireOnCellSwipedCompletely(leftActionInfo);
            return;
        }
        leftActionView.setVisibility(0);
        rightActionView.setVisibility(0);
        leftActionView.setOnClickListener(this.onClickListener);
        rightActionView.setOnClickListener(this.onClickListener);
        if (globalPercent > 0.5f) {
            leftActionView.bringToFront();
            rightActionView.setVisibility(8);
            ViewParent parent = leftActionView.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent).setBackground(leftActionView.getBackground());
            leftActionView.setTranslationX((((((globalPercent - 0.5f) / 0.5f) * getShadowView().getWidth()) / leftActionView.getWidth()) - 1.0f) * leftActionView.getWidth());
            return;
        }
        rightActionView.bringToFront();
        leftActionView.setVisibility(8);
        if (getIsBottomShadowEnabled()) {
            ViewParent parent2 = rightActionView.getParent();
            Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent2).setBackground(ViewUtil.createRoundBottomShape(this.homeRoundingRadiusPx, this.rightCellBackgroundColor));
        } else {
            ViewParent parent3 = rightActionView.getParent();
            Intrinsics.checkNotNull(parent3, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent3).setBackground(rightActionView.getBackground());
        }
        rightActionView.setTranslationX(getShadowView().getWidth() * (globalPercent / 0.5f));
    }

    /* JADX INFO: renamed from: getHomeRoundingRadiusPx$androidApp, reason: from getter */
    public final int getHomeRoundingRadiusPx() {
        return this.homeRoundingRadiusPx;
    }

    public final void setHomeRoundingRadiusPx$androidApp(int i) {
        this.homeRoundingRadiusPx = i;
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.swipe.SopItemCell
    protected void setup() {
        this.homeRoundingRadiusPx = getContext().getResources().getDimensionPixelSize(R.dimen.homeRoundingRadius);
        CellActionInfo rightActionInfo = getRightActionInfo();
        if (rightActionInfo != null) {
            ColorResCache.Companion companion = ColorResCache.INSTANCE;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            this.rightCellBackgroundColor = companion.getOrResolve(context, rightActionInfo.backgroundColor);
        }
        CellActionInfo leftActionInfo = getLeftActionInfo();
        if (leftActionInfo != null) {
            ColorResCache.Companion companion2 = ColorResCache.INSTANCE;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            this.leftCellBackgroundColor = companion2.getOrResolve(context2, leftActionInfo.backgroundColor);
        }
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.swipe.SopItemCell
    protected void configureCellActions() {
        CellActionInfo rightActionInfo = getRightActionInfo();
        Button rightActionView = getRightActionView();
        if (rightActionInfo != null && rightActionView != null) {
            rightActionView.setText(rightActionInfo.name);
            if (getIsBottomShadowEnabled()) {
                rightActionView.setBackground(ViewUtil.createRoundBottomShape(this.homeRoundingRadiusPx, this.rightCellBackgroundColor));
            } else {
                rightActionView.setBackgroundColor(this.rightCellBackgroundColor);
            }
        }
        CellActionInfo leftActionInfo = getLeftActionInfo();
        Button leftActionView = getLeftActionView();
        if (leftActionInfo == null || leftActionView == null) {
            return;
        }
        leftActionView.setText(leftActionInfo.name);
        if (getIsBottomShadowEnabled()) {
            leftActionView.setBackground(ViewUtil.createRoundBottomShape(this.homeRoundingRadiusPx, this.leftCellBackgroundColor));
        } else {
            leftActionView.setBackgroundColor(this.leftCellBackgroundColor);
        }
    }
}
