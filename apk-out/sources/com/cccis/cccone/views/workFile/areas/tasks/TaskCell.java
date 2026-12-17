package com.cccis.cccone.views.workFile.areas.tasks;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.cccis.cccone.databinding.WorkFileTaskListViewItemBinding;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.swipe.SopItemCell;
import com.cccis.cccone.views.workFile.areas.tasks.viewModels.WorkfileTaskItemViewModel;
import com.cccis.framework.core.android.tools.ViewUtil;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.ui.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TaskCell.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\"B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0018J\u000e\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001eJ\u0010\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\b\u0010 \u001a\u00020\u001aH\u0014J\b\u0010!\u001a\u00020\u001aH\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/tasks/TaskCell;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "binding", "Lcom/cccis/cccone/databinding/WorkFileTaskListViewItemBinding;", "dividerView", "Landroid/view/View;", "nameLabel", "Landroid/widget/TextView;", "assignedToTextView", "iconView", "Landroid/widget/ImageView;", "statusIndicatorView", "dropShadowConstraintLayout", "Landroidx/constraintlayout/widget/ConstraintLayout;", "isBottomShadowEnabled", "", "()Z", "setBottomShadowEnabled", "(Z)V", "viewModel", "Lcom/cccis/cccone/views/workFile/areas/tasks/viewModels/WorkfileTaskItemViewModel;", "setDataSource", "", "dataSource", "setDividerVisibility", "visibility", "", "bindData", "onAttachedToWindow", "configureBottomShadow", "Delegate", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TaskCell extends FrameLayout {
    public static final int $stable = 8;
    private final TextView assignedToTextView;
    private final WorkFileTaskListViewItemBinding binding;
    private final View dividerView;
    private final ConstraintLayout dropShadowConstraintLayout;
    private final ImageView iconView;
    private boolean isBottomShadowEnabled;
    private final TextView nameLabel;
    private final View statusIndicatorView;
    private WorkfileTaskItemViewModel viewModel;

    /* JADX INFO: compiled from: TaskCell.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/tasks/TaskCell$Delegate;", "", "onTaskCellTapped", "", "viewModel", "Lcom/cccis/cccone/views/workFile/areas/tasks/viewModels/WorkfileTaskItemViewModel;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Delegate {
        void onTaskCellTapped(WorkfileTaskItemViewModel viewModel);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TaskCell(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        WorkFileTaskListViewItemBinding workFileTaskListViewItemBindingInflate = WorkFileTaskListViewItemBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(workFileTaskListViewItemBindingInflate, "inflate(...)");
        this.binding = workFileTaskListViewItemBindingInflate;
        View dividerView = workFileTaskListViewItemBindingInflate.dividerView;
        Intrinsics.checkNotNullExpressionValue(dividerView, "dividerView");
        this.dividerView = dividerView;
        TextView nameLabel = workFileTaskListViewItemBindingInflate.nameLabel;
        Intrinsics.checkNotNullExpressionValue(nameLabel, "nameLabel");
        this.nameLabel = nameLabel;
        TextView assignedToTextView = workFileTaskListViewItemBindingInflate.assignedToTextView;
        Intrinsics.checkNotNullExpressionValue(assignedToTextView, "assignedToTextView");
        this.assignedToTextView = assignedToTextView;
        ImageView iconView = workFileTaskListViewItemBindingInflate.iconView;
        Intrinsics.checkNotNullExpressionValue(iconView, "iconView");
        this.iconView = iconView;
        View statusIndicatorView = workFileTaskListViewItemBindingInflate.statusIndicatorView;
        Intrinsics.checkNotNullExpressionValue(statusIndicatorView, "statusIndicatorView");
        this.statusIndicatorView = statusIndicatorView;
        ConstraintLayout dropShadowConstraintLayout = workFileTaskListViewItemBindingInflate.dropShadowConstraintLayout;
        Intrinsics.checkNotNullExpressionValue(dropShadowConstraintLayout, "dropShadowConstraintLayout");
        this.dropShadowConstraintLayout = dropShadowConstraintLayout;
    }

    /* JADX INFO: renamed from: isBottomShadowEnabled, reason: from getter */
    public final boolean getIsBottomShadowEnabled() {
        return this.isBottomShadowEnabled;
    }

    public final void setBottomShadowEnabled(boolean z) {
        this.isBottomShadowEnabled = z;
    }

    public final void setDataSource(WorkfileTaskItemViewModel dataSource) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        bindData(dataSource);
        this.viewModel = dataSource;
    }

    public final void setDividerVisibility(int visibility) {
        this.dividerView.setVisibility(visibility);
    }

    private final void bindData(WorkfileTaskItemViewModel viewModel) {
        this.nameLabel.setText(viewModel.getTaskTypeName());
        boolean zIsEmpty = TextUtils.isEmpty(viewModel.getStatusOrAssignmentInfo());
        TextView textView = this.assignedToTextView;
        if (!zIsEmpty) {
            textView.setText(viewModel.getStatusOrAssignmentInfo());
            this.assignedToTextView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
        if (viewModel.getIsOverdue()) {
            this.iconView.setVisibility(0);
            this.iconView.setBackgroundResource(R.drawable.ic_clock);
        } else if (viewModel.getIsUnassigned()) {
            this.iconView.setVisibility(0);
            this.iconView.setBackgroundResource(R.drawable.ic_unassigned);
        }
        if (viewModel.getIsComplete()) {
            boolean z = this.isBottomShadowEnabled;
            View view = this.statusIndicatorView;
            if (z) {
                view.setBackgroundResource(R.drawable.round_bottom_left_green);
            } else {
                view.setBackgroundColor(ContextCompat.getColor(getContext(), com.cccis.cccone.R.color.secondaryGreen));
            }
            this.statusIndicatorView.setVisibility(0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        configureBottomShadow();
    }

    private final void configureBottomShadow() {
        if (this.isBottomShadowEnabled) {
            this.dropShadowConstraintLayout.setBackgroundResource(R.drawable.checklist_item_round_bottom_bkgd);
            try {
                ViewGroup innerLayout = ViewUtil.getInnerLayout(this);
                if (innerLayout != null) {
                    SopItemCell.Companion companion = SopItemCell.INSTANCE;
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    ViewUtil.adjustLayoutForBottomShadow(innerLayout, companion.getBottomShadowPadding(context));
                }
            } catch (Throwable th) {
                Tracer.traceError(th, "Failed to adjustLayoutForBottomShadow", new Object[0]);
            }
        }
    }
}
