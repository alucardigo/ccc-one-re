package com.cccis.cccone.views.workFile.areas.checklistTab.phases;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import com.cccis.cccone.databinding.WorkFileChecklistSopphaseListViewItemBinding;
import com.cccis.cccone.views.workFile.areas.checklistTab.phases.viewModels.ChecklistItemsViewModelBase;
import com.cccis.framework.ui.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileChecklistSopPhaseCell.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\f\u001a\u00020\r2\u000e\u0010\u000e\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000fJ\u0018\u0010\u0010\u001a\u00020\r2\u0010\u0010\u000e\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u000fJ\u0018\u0010\u0011\u001a\u00020\r2\u000e\u0010\u000e\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000fH\u0002J\u000e\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0014R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/phases/WorkfileChecklistSopPhaseCell;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/cccis/cccone/databinding/WorkFileChecklistSopphaseListViewItemBinding;", "setDatasource", "", "viewModel", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/phases/viewModels/ChecklistItemsViewModelBase;", "resetView", "bindData", "setExpanded", "isExpanded", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileChecklistSopPhaseCell extends LinearLayout {
    public static final int $stable = 8;
    private final WorkFileChecklistSopphaseListViewItemBinding binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WorkfileChecklistSopPhaseCell(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WorkfileChecklistSopPhaseCell(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkfileChecklistSopPhaseCell(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        WorkFileChecklistSopphaseListViewItemBinding workFileChecklistSopphaseListViewItemBindingInflate = WorkFileChecklistSopphaseListViewItemBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(workFileChecklistSopphaseListViewItemBindingInflate, "inflate(...)");
        this.binding = workFileChecklistSopphaseListViewItemBindingInflate;
    }

    public /* synthetic */ WorkfileChecklistSopPhaseCell(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final void setDatasource(ChecklistItemsViewModelBase<?, ?> viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        resetView(viewModel);
        bindData(viewModel);
    }

    public final void resetView(ChecklistItemsViewModelBase<?, ?> viewModel) {
        this.binding.filteredCountLabel.setText("");
        this.binding.nameLabel.setText("");
        if (viewModel != null && !viewModel.isViewEmpty()) {
            setVisibility(0);
            this.binding.filteredCountLabel.setVisibility(0);
        } else {
            setVisibility(8);
            this.binding.filteredCountLabel.setVisibility(4);
        }
    }

    private final void bindData(ChecklistItemsViewModelBase<?, ?> viewModel) {
        this.binding.nameLabel.setText(viewModel.getName());
        this.binding.filteredCountLabel.setText(String.valueOf(viewModel.getFilteredItems().size()));
    }

    public final void setExpanded(boolean isExpanded) {
        this.binding.divider.setVisibility(isExpanded ? 0 : 4);
        this.binding.groupHandle.setRotation(isExpanded ? 90 : external.sdk.pendo.io.mozilla.javascript.Context.VERSION_1_8);
        WorkFileChecklistSopphaseListViewItemBinding workFileChecklistSopphaseListViewItemBinding = this.binding;
        if (isExpanded) {
            workFileChecklistSopphaseListViewItemBinding.dropShadow.setBackgroundResource(R.drawable.sopphase_item_round_bkgd);
            this.binding.groupContainer.setPadding(this.binding.groupContainer.getPaddingLeft(), this.binding.groupContainer.getPaddingTop(), this.binding.groupContainer.getPaddingRight(), 0);
        } else {
            workFileChecklistSopphaseListViewItemBinding.dropShadow.setBackgroundResource(R.drawable.sopphase_item_round_bkgd);
            this.binding.groupContainer.setPadding(this.binding.groupContainer.getPaddingLeft(), this.binding.groupContainer.getPaddingTop(), this.binding.groupContainer.getPaddingRight(), getResources().getDimensionPixelSize(com.cccis.cccone.R.dimen.sopphase_item_bottom_padding));
        }
    }
}
