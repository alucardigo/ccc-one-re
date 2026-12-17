package com.cccis.cccone.views.home.home_main.common;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import com.cccis.cccone.databinding.NoResultsViewBinding;
import com.cccis.cccone.views.home.appointments.item.NoAppointmentViewModel;
import com.cccis.cccone.views.home.workerTasks.item.NoWorkerTaskItemViewModel;
import com.cccis.cccone.views.home.workfileSearch.viewModels.NoRecentResultsViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NoResultsView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0010H\u0002J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0011H\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/cccis/cccone/views/home/home_main/common/NoResultsView;", "Landroid/widget/FrameLayout;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/cccis/cccone/databinding/NoResultsViewBinding;", "bindData", "", "viewModel", "Lcom/cccis/cccone/views/home/workfileSearch/viewModels/NoRecentResultsViewModel;", "Lcom/cccis/cccone/views/home/appointments/item/NoAppointmentViewModel;", "Lcom/cccis/cccone/views/home/workerTasks/item/NoWorkerTaskItemViewModel;", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NoResultsView extends FrameLayout {
    private final NoResultsViewBinding binding;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NoResultsView(Context ctx) {
        this(ctx, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NoResultsView(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoResultsView(Context ctx, AttributeSet attributeSet, int i) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        NoResultsViewBinding noResultsViewBindingInflate = NoResultsViewBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(noResultsViewBindingInflate, "inflate(...)");
        this.binding = noResultsViewBindingInflate;
    }

    public /* synthetic */ NoResultsView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void bindData(NoRecentResultsViewModel viewModel) {
        this.binding.textView.setText(viewModel.getDisplayText());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void bindData(NoAppointmentViewModel viewModel) {
        this.binding.textView.setText(viewModel.getDisplayText());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void bindData(NoWorkerTaskItemViewModel viewModel) {
        this.binding.textView.setText(viewModel.getDisplayText());
    }

    /* JADX INFO: compiled from: NoResultsView.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\r¨\u0006\u000e"}, d2 = {"Lcom/cccis/cccone/views/home/home_main/common/NoResultsView$Companion;", "", "<init>", "()V", "createNoRecentWorkfiles", "Lcom/cccis/cccone/views/home/home_main/common/NoResultsView;", "context", "Landroid/content/Context;", "viewModel", "Lcom/cccis/cccone/views/home/workfileSearch/viewModels/NoRecentResultsViewModel;", "createNoAppointments", "Lcom/cccis/cccone/views/home/appointments/item/NoAppointmentViewModel;", "createNoWorkerTasks", "Lcom/cccis/cccone/views/home/workerTasks/item/NoWorkerTaskItemViewModel;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final NoResultsView createNoRecentWorkfiles(Context context, NoRecentResultsViewModel viewModel) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            NoResultsView noResultsView = new NoResultsView(context, null, 0, 6, null);
            noResultsView.bindData(viewModel);
            return noResultsView;
        }

        public final NoResultsView createNoAppointments(Context context, NoAppointmentViewModel viewModel) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            NoResultsView noResultsView = new NoResultsView(context, null, 0, 6, null);
            noResultsView.bindData(viewModel);
            return noResultsView;
        }

        public final NoResultsView createNoWorkerTasks(Context context, NoWorkerTaskItemViewModel viewModel) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            NoResultsView noResultsView = new NoResultsView(context, null, 0, 6, null);
            noResultsView.bindData(viewModel);
            return noResultsView;
        }
    }
}
