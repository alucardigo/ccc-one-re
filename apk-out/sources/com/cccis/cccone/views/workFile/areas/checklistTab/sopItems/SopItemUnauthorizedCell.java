package com.cccis.cccone.views.workFile.areas.checklistTab.sopItems;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.cccis.cccone.databinding.WorkFileChecklistSopitemUnauthorizedListViewItemBinding;
import com.cccis.cccone.p002domainobjects.WorkFileSopItemStatusType;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.swipe.SopItemCell;
import com.cccis.framework.core.android.tools.ColorResCache;
import com.cccis.framework.core.android.tools.ViewUtil;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.ui.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SopItemUnauthorizedCell.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0001&B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0007J\u000e\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001fJ\u0010\u0010 \u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\b\u0010!\u001a\u00020\u001bH\u0014J\b\u0010\"\u001a\u00020\u001bH\u0002J\b\u0010#\u001a\u00020\u001bH\u0002J\b\u0010$\u001a\u00020\u001bH\u0002J\b\u0010%\u001a\u00020\u001bH\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006'"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItems/SopItemUnauthorizedCell;", "Landroid/widget/FrameLayout;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/cccis/cccone/databinding/WorkFileChecklistSopitemUnauthorizedListViewItemBinding;", "dividerView", "Landroid/view/View;", "nameLabel", "Landroid/widget/TextView;", "statusIndicatorView", "unauthorizedReasonTextView", "isLockedImageView", "Landroid/widget/ImageView;", "dropShadowView", "isBottomShadowEnabled", "", "()Z", "setBottomShadowEnabled", "(Z)V", "setDividerVisibility", "", "visibility", "setDataSource", "viewModel", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItems/ChecklistSopItemModel;", "bindData", "onAttachedToWindow", "configureBottomShadow", "removeBottomShadow", "applyBottomShadow", "resetView", "Delegate", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SopItemUnauthorizedCell extends FrameLayout {
    public static final int $stable = 8;
    private final WorkFileChecklistSopitemUnauthorizedListViewItemBinding binding;
    private final View dividerView;
    private final FrameLayout dropShadowView;
    private boolean isBottomShadowEnabled;
    private final ImageView isLockedImageView;
    private final TextView nameLabel;
    private final View statusIndicatorView;
    private final TextView unauthorizedReasonTextView;

    /* JADX INFO: compiled from: SopItemUnauthorizedCell.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItems/SopItemUnauthorizedCell$Delegate;", "", "onUnauthedCellTapped", "", "cell", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItems/SopItemUnauthorizedCell;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Delegate {
        void onUnauthedCellTapped(SopItemUnauthorizedCell cell);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SopItemUnauthorizedCell(Context ctx) {
        this(ctx, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SopItemUnauthorizedCell(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SopItemUnauthorizedCell(Context ctx, AttributeSet attributeSet, int i) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        WorkFileChecklistSopitemUnauthorizedListViewItemBinding workFileChecklistSopitemUnauthorizedListViewItemBindingInflate = WorkFileChecklistSopitemUnauthorizedListViewItemBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(workFileChecklistSopitemUnauthorizedListViewItemBindingInflate, "inflate(...)");
        this.binding = workFileChecklistSopitemUnauthorizedListViewItemBindingInflate;
        View dividerView = workFileChecklistSopitemUnauthorizedListViewItemBindingInflate.dividerView;
        Intrinsics.checkNotNullExpressionValue(dividerView, "dividerView");
        this.dividerView = dividerView;
        TextView nameLabel = workFileChecklistSopitemUnauthorizedListViewItemBindingInflate.nameLabel;
        Intrinsics.checkNotNullExpressionValue(nameLabel, "nameLabel");
        this.nameLabel = nameLabel;
        View statusIndicatorView = workFileChecklistSopitemUnauthorizedListViewItemBindingInflate.statusIndicatorView;
        Intrinsics.checkNotNullExpressionValue(statusIndicatorView, "statusIndicatorView");
        this.statusIndicatorView = statusIndicatorView;
        TextView unauthorizedReasonTextView = workFileChecklistSopitemUnauthorizedListViewItemBindingInflate.unauthorizedReasonTextView;
        Intrinsics.checkNotNullExpressionValue(unauthorizedReasonTextView, "unauthorizedReasonTextView");
        this.unauthorizedReasonTextView = unauthorizedReasonTextView;
        ImageView isLockedImageView = workFileChecklistSopitemUnauthorizedListViewItemBindingInflate.isLockedImageView;
        Intrinsics.checkNotNullExpressionValue(isLockedImageView, "isLockedImageView");
        this.isLockedImageView = isLockedImageView;
        FrameLayout dropShadowView = workFileChecklistSopitemUnauthorizedListViewItemBindingInflate.dropShadowView;
        Intrinsics.checkNotNullExpressionValue(dropShadowView, "dropShadowView");
        this.dropShadowView = dropShadowView;
    }

    public /* synthetic */ SopItemUnauthorizedCell(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX INFO: renamed from: isBottomShadowEnabled, reason: from getter */
    public final boolean getIsBottomShadowEnabled() {
        return this.isBottomShadowEnabled;
    }

    public final void setBottomShadowEnabled(boolean z) {
        this.isBottomShadowEnabled = z;
    }

    public final void setDividerVisibility(int visibility) {
        this.dividerView.setVisibility(visibility);
    }

    public final void setDataSource(ChecklistSopItemModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        resetView();
        bindData(viewModel);
    }

    private final void bindData(ChecklistSopItemModel viewModel) {
        this.nameLabel.setText(viewModel.getName());
        this.statusIndicatorView.setVisibility(viewModel.isComplete() ? 0 : 4);
        this.unauthorizedReasonTextView.setText(viewModel.isLocked() ? viewModel.getLockedItemReason() : viewModel.getUnauthorizedItemReason());
        if (viewModel.isMandatory()) {
            this.isLockedImageView.setImageResource(R.drawable.ic_checklist_mandatory);
            ImageView imageView = this.isLockedImageView;
            ColorResCache.Companion companion = ColorResCache.INSTANCE;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            imageView.setImageTintList(companion.getColorStateList(context, com.cccis.cccone.R.color.midGrey));
        }
        if (viewModel.getStatus() == WorkFileSopItemStatusType.Negative) {
            boolean z = this.isBottomShadowEnabled;
            View view = this.statusIndicatorView;
            if (z) {
                view.setBackgroundResource(R.drawable.round_bottom_left_red);
                return;
            }
            ColorResCache.Companion companion2 = ColorResCache.INSTANCE;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            view.setBackgroundColor(companion2.getOrResolve(context2, com.cccis.cccone.R.color.indicator_red));
            return;
        }
        if (viewModel.getStatus() == WorkFileSopItemStatusType.Positive) {
            boolean z2 = this.isBottomShadowEnabled;
            View view2 = this.statusIndicatorView;
            if (z2) {
                view2.setBackgroundResource(R.drawable.round_bottom_left_green);
                return;
            }
            ColorResCache.Companion companion3 = ColorResCache.INSTANCE;
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            view2.setBackgroundColor(companion3.getOrResolve(context3, com.cccis.cccone.R.color.secondaryGreen));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        configureBottomShadow();
    }

    private final void configureBottomShadow() {
        boolean z = this.isBottomShadowEnabled;
        FrameLayout frameLayout = this.dropShadowView;
        if (z) {
            frameLayout.setBackgroundResource(R.drawable.checklist_item_round_bottom_bkgd);
            applyBottomShadow();
        } else {
            frameLayout.setBackgroundResource(R.drawable.checklist_item_rect_bkgd);
            removeBottomShadow();
        }
    }

    private final void removeBottomShadow() {
        try {
            ViewGroup innerLayout = ViewUtil.getInnerLayout(this);
            if (innerLayout != null) {
                ViewUtil.adjustLayoutForBottomShadow(innerLayout, 0);
            }
        } catch (Throwable th) {
            Tracer.traceError(th, "failed to remove bottom shadow", new Object[0]);
        }
    }

    private final void applyBottomShadow() {
        try {
            ViewGroup innerLayout = ViewUtil.getInnerLayout(this);
            if (innerLayout != null) {
                SopItemCell.Companion companion = SopItemCell.INSTANCE;
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                ViewUtil.adjustLayoutForBottomShadow(innerLayout, companion.getBottomShadowPadding(context));
            }
        } catch (Throwable th) {
            Tracer.traceError(th, "Failed to adjust layout for bottom shadow", new Object[0]);
        }
    }

    private final void resetView() {
        this.nameLabel.setText("");
    }
}
