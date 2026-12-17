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
import com.cccis.cccone.databinding.WorkFileChecklistSopitemLeftListViewItemBinding;
import com.cccis.framework.core.android.tools.ColorResCache;
import com.cccis.framework.core.android.tools.ViewUtil;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.xenione.libs.swipemaker.SwipeLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SopItemLeftSwipeCell.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u00101\u001a\u000202H\u0016J \u00103\u001a\u0002022\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u00072\u0006\u00107\u001a\u000205H\u0016J\b\u0010@\u001a\u000202H\u0014J\b\u0010A\u001a\u000202H\u0014R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\u00020\u000f8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00138TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u000f8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0011R\u0014\u0010\u0018\u001a\u00020\u00138TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u001b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u001f8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010 R\u0014\u0010!\u001a\u00020\u000f8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\u0011R\u0014\u0010#\u001a\u00020$8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0014\u0010'\u001a\u00020\u001b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b(\u0010\u001dR\u0014\u0010)\u001a\u00020$8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b*\u0010&R\u0014\u0010+\u001a\u00020,8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.R\u000e\u0010/\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u00108\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001e\u0010=\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010:\"\u0004\b?\u0010<¨\u0006B"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItems/swipe/SopItemLeftSwipeCell;", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItems/swipe/SopItemCell;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "overlayBinding", "Lcom/cccis/cccone/databinding/ChecklistCellOverlayViewBinding;", "binding", "Lcom/cccis/cccone/databinding/WorkFileChecklistSopitemLeftListViewItemBinding;", "overlayView", "Landroid/view/View;", "getOverlayView", "()Landroid/view/View;", "nameTextView", "Landroid/widget/TextView;", "getNameTextView", "()Landroid/widget/TextView;", "statusIndicatorView", "getStatusIndicatorView", "modifiedByTextView", "getModifiedByTextView", "modifiedByInfoLayout", "Landroid/widget/LinearLayout;", "getModifiedByInfoLayout", "()Landroid/widget/LinearLayout;", "isMandatoryImageView", "Landroid/widget/ImageView;", "()Landroid/widget/ImageView;", "dividerView", "getDividerView", "frameLayout", "Landroid/widget/FrameLayout;", "getFrameLayout", "()Landroid/widget/FrameLayout;", "textContainer", "getTextContainer", "shadowView", "getShadowView", "actionView", "Landroid/widget/Button;", "getActionView", "()Landroid/widget/Button;", "onClickListener", "Landroid/view/View$OnClickListener;", "doInitialViewsLocation", "", "onTranslateChange", "globalPercent", "", FirebaseAnalytics.Param.INDEX, "relativePercent", "leftCellBackgroundColor", "getLeftCellBackgroundColor", "()I", "setLeftCellBackgroundColor", "(I)V", "homeRoundingRadiusPx", "getHomeRoundingRadiusPx", "setHomeRoundingRadiusPx", "setup", "configureCellActions", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SopItemLeftSwipeCell extends SopItemCell {
    public static final int $stable = 8;
    private final WorkFileChecklistSopitemLeftListViewItemBinding binding;
    private int homeRoundingRadiusPx;
    private int leftCellBackgroundColor;
    private final View.OnClickListener onClickListener;
    private final ChecklistCellOverlayViewBinding overlayBinding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SopItemLeftSwipeCell(Context ctx) {
        this(ctx, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SopItemLeftSwipeCell(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SopItemLeftSwipeCell(Context ctx, AttributeSet attributeSet, int i) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        SopItemLeftSwipeCell sopItemLeftSwipeCell = this;
        ChecklistCellOverlayViewBinding checklistCellOverlayViewBindingInflate = ChecklistCellOverlayViewBinding.inflate(LayoutInflater.from(ctx), sopItemLeftSwipeCell, true);
        Intrinsics.checkNotNullExpressionValue(checklistCellOverlayViewBindingInflate, "inflate(...)");
        this.overlayBinding = checklistCellOverlayViewBindingInflate;
        WorkFileChecklistSopitemLeftListViewItemBinding workFileChecklistSopitemLeftListViewItemBindingInflate = WorkFileChecklistSopitemLeftListViewItemBinding.inflate(LayoutInflater.from(ctx), sopItemLeftSwipeCell, true);
        Intrinsics.checkNotNullExpressionValue(workFileChecklistSopitemLeftListViewItemBindingInflate, "inflate(...)");
        this.binding = workFileChecklistSopitemLeftListViewItemBindingInflate;
        setup();
        this.onClickListener = new View.OnClickListener() { // from class: com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.swipe.SopItemLeftSwipeCell$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SopItemLeftSwipeCell.onClickListener$lambda$0(this.f$0, view);
            }
        };
        this.leftCellBackgroundColor = -1;
        this.homeRoundingRadiusPx = -1;
    }

    public /* synthetic */ SopItemLeftSwipeCell(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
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

    private final Button getActionView() {
        Button action = this.binding.action;
        Intrinsics.checkNotNullExpressionValue(action, "action");
        return action;
    }

    static final void onClickListener$lambda$0(SopItemLeftSwipeCell sopItemLeftSwipeCell, View view) {
        SopItemCell.Delegate delegate = sopItemLeftSwipeCell.getDelegate();
        CellActionInfo leftActionInfo = sopItemLeftSwipeCell.getLeftActionInfo();
        if (delegate == null || leftActionInfo == null) {
            return;
        }
        delegate.onCellActionTapped(sopItemLeftSwipeCell, leftActionInfo);
    }

    @Override // com.xenione.libs.swipemaker.AbsCoordinatorLayout
    public void doInitialViewsLocation() {
        if (getSwipeLayout() != null) {
            return;
        }
        SwipeLayout foregroundView = this.binding.foregroundView;
        Intrinsics.checkNotNullExpressionValue(foregroundView, "foregroundView");
        getActionView().setOnClickListener(this.onClickListener);
        if (getLeftActionInfo() != null) {
            foregroundView.setOnTranslateChangeListener(this);
            foregroundView.anchor(Integer.valueOf(getActionView().getRight()), 0, Integer.valueOf(getRight()));
        } else {
            foregroundView.anchor(0, 0);
        }
        setSwipeLayout(foregroundView);
    }

    @Override // com.xenione.libs.swipemaker.SwipeLayout.OnTranslateChangeListener
    public void onTranslateChange(float globalPercent, int index, float relativePercent) {
        ensureSingleOpenView();
        if (globalPercent == 1.0f && getLeftActionInfo() != null) {
            CellActionInfo leftActionInfo = getLeftActionInfo();
            Intrinsics.checkNotNull(leftActionInfo);
            fireOnCellSwipedCompletely(leftActionInfo);
        } else if (globalPercent > 0.1d) {
            ViewParent parent = getActionView().getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent).setBackground(getActionView().getBackground());
            getActionView().invalidate();
            getActionView().setTranslationX((((globalPercent * getShadowView().getWidth()) / getActionView().getWidth()) - 1.0f) * getActionView().getWidth());
        }
    }

    public final int getLeftCellBackgroundColor() {
        return this.leftCellBackgroundColor;
    }

    public final void setLeftCellBackgroundColor(int i) {
        this.leftCellBackgroundColor = i;
    }

    public final int getHomeRoundingRadiusPx() {
        return this.homeRoundingRadiusPx;
    }

    public final void setHomeRoundingRadiusPx(int i) {
        this.homeRoundingRadiusPx = i;
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.swipe.SopItemCell
    protected void setup() {
        this.homeRoundingRadiusPx = getContext().getResources().getDimensionPixelSize(R.dimen.homeRoundingRadius);
        CellActionInfo leftActionInfo = getLeftActionInfo();
        if (leftActionInfo != null) {
            ColorResCache.Companion companion = ColorResCache.INSTANCE;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            this.leftCellBackgroundColor = companion.getOrResolve(context, leftActionInfo.backgroundColor);
        }
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.swipe.SopItemCell
    protected void configureCellActions() {
        CellActionInfo leftActionInfo = getLeftActionInfo();
        Button actionView = getActionView();
        if (leftActionInfo == null || actionView == null) {
            return;
        }
        actionView.setText(leftActionInfo.name);
        if (getIsBottomShadowEnabled()) {
            actionView.setBackground(ViewUtil.createRoundBottomShape(this.homeRoundingRadiusPx, this.leftCellBackgroundColor));
        } else {
            actionView.setBackgroundColor(this.leftCellBackgroundColor);
        }
    }
}
