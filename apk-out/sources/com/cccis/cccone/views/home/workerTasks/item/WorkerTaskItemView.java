package com.cccis.cccone.views.home.workerTasks.item;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.cccis.cccone.R;
import com.cccis.cccone.databinding.WorkerTaskItemViewBinding;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: WorkerTaskItemView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/cccis/cccone/views/home/workerTasks/item/WorkerTaskItemView;", "Landroid/widget/FrameLayout;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/cccis/cccone/databinding/WorkerTaskItemViewBinding;", "dueDateTime", "Landroid/widget/TextView;", "taskNameLabel", "vehicleLabel", "repairOrderIdLabel", "bindData", "", "vm", "Lcom/cccis/cccone/views/home/workerTasks/item/WorkerTaskItemViewModel;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkerTaskItemView extends FrameLayout {
    public static final int $stable = 8;
    private final WorkerTaskItemViewBinding binding;
    private final TextView dueDateTime;
    private final TextView repairOrderIdLabel;
    private final TextView taskNameLabel;
    private final TextView vehicleLabel;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WorkerTaskItemView(Context ctx) {
        this(ctx, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WorkerTaskItemView(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkerTaskItemView(Context ctx, AttributeSet attributeSet, int i) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        WorkerTaskItemViewBinding workerTaskItemViewBindingInflate = WorkerTaskItemViewBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(workerTaskItemViewBindingInflate, "inflate(...)");
        this.binding = workerTaskItemViewBindingInflate;
        TextView dueDateTime = workerTaskItemViewBindingInflate.dueDateTime;
        Intrinsics.checkNotNullExpressionValue(dueDateTime, "dueDateTime");
        this.dueDateTime = dueDateTime;
        TextView taskNameLabel = workerTaskItemViewBindingInflate.taskNameLabel;
        Intrinsics.checkNotNullExpressionValue(taskNameLabel, "taskNameLabel");
        this.taskNameLabel = taskNameLabel;
        TextView vehicleLabel = workerTaskItemViewBindingInflate.vehicleLabel;
        Intrinsics.checkNotNullExpressionValue(vehicleLabel, "vehicleLabel");
        this.vehicleLabel = vehicleLabel;
        TextView repairOrderIdLabel = workerTaskItemViewBindingInflate.repairOrderIdLabel;
        Intrinsics.checkNotNullExpressionValue(repairOrderIdLabel, "repairOrderIdLabel");
        this.repairOrderIdLabel = repairOrderIdLabel;
    }

    public /* synthetic */ WorkerTaskItemView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final void bindData(WorkerTaskItemViewModel vm) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        this.taskNameLabel.setText(vm.getDisplayName());
        this.repairOrderIdLabel.setText(vm.getRoJobNumber());
        this.vehicleLabel.setText(vm.getVehicleDetails());
        CharSequence text = this.vehicleLabel.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        boolean zContains = StringsKt.contains(text, (CharSequence) "No workfile", true);
        TextView textView = this.vehicleLabel;
        if (zContains) {
            textView.setTextColor(ContextCompat.getColor(getContext(), R.color.grey62));
        } else {
            textView.setTextColor(ContextCompat.getColor(getContext(), R.color.secondaryText));
        }
        this.dueDateTime.setText(vm.convertDueDateTime());
        if (vm.getTask().isOverdue()) {
            this.dueDateTime.setTextColor(ContextCompat.getColor(getContext(), R.color.indicator_red));
            return;
        }
        Date finalDueDateTime = vm.getTask().getFinalDueDateTime();
        TextView textView2 = this.dueDateTime;
        if (finalDueDateTime == null) {
            textView2.setTextColor(ContextCompat.getColor(getContext(), R.color.grey62));
        } else {
            textView2.setTextColor(ContextCompat.getColor(getContext(), R.color.secondaryText));
        }
    }
}
