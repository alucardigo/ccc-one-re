package com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.swipe;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.cccis.cccone.databinding.ChecklistCellOverlayViewBinding;
import com.cccis.cccone.databinding.WorkFileChecklistSopitemListViewItemBinding;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.xenione.libs.swipemaker.SwipeLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SopItemNoSwipeCell.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010+\u001a\u00020,H\u0016J\b\u0010-\u001a\u00020,H\u0014J\b\u0010.\u001a\u00020,H\u0014J \u0010/\u001a\u00020,2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u00020\u00072\u0006\u00103\u001a\u000201H\u0016R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\u00020\u000f8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00138TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u000f8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0011R\u0014\u0010\u0018\u001a\u00020\u00138TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u001b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u001f8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010 R\u0014\u0010!\u001a\u00020\u000f8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\u0011R\u0014\u0010#\u001a\u00020$8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0014\u0010'\u001a\u00020\u001b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b(\u0010\u001dR\u0014\u0010)\u001a\u00020$8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b*\u0010&¨\u00064"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItems/swipe/SopItemNoSwipeCell;", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItems/swipe/SopItemCell;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "overlayBinding", "Lcom/cccis/cccone/databinding/ChecklistCellOverlayViewBinding;", "binding", "Lcom/cccis/cccone/databinding/WorkFileChecklistSopitemListViewItemBinding;", "overlayView", "Landroid/view/View;", "getOverlayView", "()Landroid/view/View;", "nameTextView", "Landroid/widget/TextView;", "getNameTextView", "()Landroid/widget/TextView;", "statusIndicatorView", "getStatusIndicatorView", "modifiedByTextView", "getModifiedByTextView", "modifiedByInfoLayout", "Landroid/widget/LinearLayout;", "getModifiedByInfoLayout", "()Landroid/widget/LinearLayout;", "isMandatoryImageView", "Landroid/widget/ImageView;", "()Landroid/widget/ImageView;", "dividerView", "getDividerView", "frameLayout", "Landroid/widget/FrameLayout;", "getFrameLayout", "()Landroid/widget/FrameLayout;", "textContainer", "getTextContainer", "shadowView", "getShadowView", "doInitialViewsLocation", "", "configureCellActions", "setup", "onTranslateChange", "globalPercent", "", FirebaseAnalytics.Param.INDEX, "relativePercent", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SopItemNoSwipeCell extends SopItemCell {
    public static final int $stable = 8;
    private final WorkFileChecklistSopitemListViewItemBinding binding;
    private final ChecklistCellOverlayViewBinding overlayBinding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SopItemNoSwipeCell(Context ctx) {
        this(ctx, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SopItemNoSwipeCell(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.swipe.SopItemCell
    protected void configureCellActions() {
    }

    @Override // com.xenione.libs.swipemaker.SwipeLayout.OnTranslateChangeListener
    public void onTranslateChange(float globalPercent, int index, float relativePercent) {
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.swipe.SopItemCell
    protected void setup() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SopItemNoSwipeCell(Context ctx, AttributeSet attributeSet, int i) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        SopItemNoSwipeCell sopItemNoSwipeCell = this;
        ChecklistCellOverlayViewBinding checklistCellOverlayViewBindingInflate = ChecklistCellOverlayViewBinding.inflate(LayoutInflater.from(ctx), sopItemNoSwipeCell, true);
        Intrinsics.checkNotNullExpressionValue(checklistCellOverlayViewBindingInflate, "inflate(...)");
        this.overlayBinding = checklistCellOverlayViewBindingInflate;
        WorkFileChecklistSopitemListViewItemBinding workFileChecklistSopitemListViewItemBindingInflate = WorkFileChecklistSopitemListViewItemBinding.inflate(LayoutInflater.from(ctx), sopItemNoSwipeCell, true);
        Intrinsics.checkNotNullExpressionValue(workFileChecklistSopitemListViewItemBindingInflate, "inflate(...)");
        this.binding = workFileChecklistSopitemListViewItemBindingInflate;
    }

    public /* synthetic */ SopItemNoSwipeCell(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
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

    @Override // com.xenione.libs.swipemaker.AbsCoordinatorLayout
    public void doInitialViewsLocation() {
        if (getSwipeLayout() == null) {
            SwipeLayout swipeLayout = this.binding.foregroundView;
            swipeLayout.anchor(0, 0);
            setSwipeLayout(swipeLayout);
        }
    }
}
