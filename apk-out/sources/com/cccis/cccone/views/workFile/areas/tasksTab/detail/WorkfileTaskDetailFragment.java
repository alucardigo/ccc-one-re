package com.cccis.cccone.views.workFile.areas.tasksTab.detail;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TimePicker;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.navigation.compose.DialogNavigator;
import com.cccis.cccone.R;
import com.cccis.cccone.databinding.WorkfileTaskDetailViewBinding;
import com.cccis.cccone.p002domainobjects.WorkerTask;
import com.cccis.cccone.p002domainobjects.WorkerTaskStatus;
import com.cccis.framework.core.android.tools.ColorResCache;
import com.cccis.framework.core.android.tools.KeyboardUtil;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.android.material.textfield.TextInputEditText;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* JADX INFO: compiled from: WorkfileTaskDetailFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 Q2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0001QB\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0016J$\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*2\b\u0010+\u001a\u0004\u0018\u00010,H\u0016J\u0012\u0010-\u001a\u00020\"2\b\u0010+\u001a\u0004\u0018\u00010,H\u0017J\b\u0010.\u001a\u00020\"H\u0003J\b\u0010/\u001a\u00020\"H\u0002J,\u00100\u001a\u00020\"2\u000e\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u000103022\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\"05H\u0002J\u0018\u00107\u001a\u00020\"2\u000e\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010302H\u0002J.\u00108\u001a\u00020\"2\u000e\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u000103022\u0014\u00104\u001a\u0010\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\"\u0018\u000105H\u0002J\b\u00109\u001a\u00020\"H\u0002J\b\u0010:\u001a\u00020\"H\u0002J\b\u0010;\u001a\u00020\"H\u0002J*\u0010<\u001a\u00020\"2\b\u0010=\u001a\u0004\u0018\u00010>2\u0006\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020@2\u0006\u0010B\u001a\u00020@H\u0016J\b\u0010C\u001a\u00020\"H\u0002J\"\u0010D\u001a\u00020\"2\b\u0010=\u001a\u0004\u0018\u00010E2\u0006\u0010F\u001a\u00020@2\u0006\u0010G\u001a\u00020@H\u0016J\u0010\u0010H\u001a\u00020\"2\u0006\u0010I\u001a\u00020JH\u0016J\b\u0010K\u001a\u00020\"H\u0002J\u0006\u0010L\u001a\u00020\"J\b\u0010M\u001a\u00020@H\u0007J\b\u0010N\u001a\u00020@H\u0007J\b\u0010O\u001a\u00020\"H\u0016J\b\u0010P\u001a\u00020\"H\u0016R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u001e\u0010\r\u001a\u00020\u000e8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\u00020\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006R"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/tasksTab/detail/WorkfileTaskDetailFragment;", "Landroidx/fragment/app/Fragment;", "Landroid/app/DatePickerDialog$OnDateSetListener;", "Landroid/content/DialogInterface$OnCancelListener;", "Landroid/app/TimePickerDialog$OnTimeSetListener;", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "()V", "_binding", "Lcom/cccis/cccone/databinding/WorkfileTaskDetailViewBinding;", "binding", "getBinding", "()Lcom/cccis/cccone/databinding/WorkfileTaskDetailViewBinding;", "analytics", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "getAnalytics", "()Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "setAnalytics", "(Lcom/cccis/framework/core/common/analytics/IAnalyticsService;)V", "viewModel", "Lcom/cccis/cccone/views/workFile/areas/tasksTab/detail/WorkfileTaskDetailViewModel;", "actionsListener", "Lcom/cccis/cccone/views/workFile/areas/tasksTab/detail/TaskDetailActionsListener;", "tempCalendar", "Ljava/util/Calendar;", "tempDate", "Ljava/util/Date;", "job", "Lkotlinx/coroutines/CompletableJob;", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "onAttach", "", "context", "Landroid/content/Context;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onActivityCreated", "observeData", "setupListeners", "updateTask", "updateFunction", "Lkotlin/Function0;", "Lcom/cccis/cccone/views/workFile/areas/tasksTab/detail/TaskSaveParameters;", "completion", "Lkotlin/Function1;", "Lcom/cccis/cccone/views/workFile/areas/tasksTab/detail/TaskSaveResultOrError;", "updateTaskAndExit", "execTaskUpdate", "tryCreateTask", "trySaveNewTask", "showDatePicker", "onDateSet", Promotion.ACTION_VIEW, "Landroid/widget/DatePicker;", "year", "", "month", "dayOfMonth", "showTimePicker", "onTimeSet", "Landroid/widget/TimePicker;", "hourOfDay", "minute", "onCancel", DialogNavigator.NAME, "Landroid/content/DialogInterface;", "setTaskTypeError", "clearTaskTypeError", "indicatorRed", "midGrey", "onDestroyView", "onDetach", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileTaskDetailFragment extends Fragment implements DatePickerDialog.OnDateSetListener, DialogInterface.OnCancelListener, TimePickerDialog.OnTimeSetListener, CoroutineScope {
    private WorkfileTaskDetailViewBinding _binding;
    private TaskDetailActionsListener actionsListener;

    @Inject
    public IAnalyticsService analytics;
    private Date tempDate;
    private WorkfileTaskDetailViewModel viewModel;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private final Calendar tempCalendar = new GregorianCalendar();
    private final CompletableJob job = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);

    /* JADX INFO: compiled from: WorkfileTaskDetailFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[WorkerTaskStatus.values().length];
            try {
                iArr[WorkerTaskStatus.Complete.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WorkerTaskStatus.Cancelled.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: compiled from: WorkfileTaskDetailFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/tasksTab/detail/WorkfileTaskDetailFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/cccis/cccone/views/workFile/areas/tasksTab/detail/WorkfileTaskDetailFragment;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final WorkfileTaskDetailFragment newInstance() {
            return new WorkfileTaskDetailFragment();
        }
    }

    private final WorkfileTaskDetailViewBinding getBinding() {
        WorkfileTaskDetailViewBinding workfileTaskDetailViewBinding = this._binding;
        Intrinsics.checkNotNull(workfileTaskDetailViewBinding);
        return workfileTaskDetailViewBinding;
    }

    public final IAnalyticsService getAnalytics() {
        IAnalyticsService iAnalyticsService = this.analytics;
        if (iAnalyticsService != null) {
            return iAnalyticsService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analytics");
        return null;
    }

    public final void setAnalytics(IAnalyticsService iAnalyticsService) {
        Intrinsics.checkNotNullParameter(iAnalyticsService, "<set-?>");
        this.analytics = iAnalyticsService;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.job.plus(Dispatchers.getMain());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (context instanceof TaskDetailActionsListener) {
            this.actionsListener = (TaskDetailActionsListener) context;
            return;
        }
        throw new IllegalArgumentException(context + " must implement TaskDetailBottomListener");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = WorkfileTaskDetailViewBinding.inflate(inflater, container, false);
        NestedScrollView root = getBinding().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    @Deprecated(message = "Deprecated in Java")
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailActivity");
        this.viewModel = ((WorkfileTaskDetailActivity) activity).getViewModel();
        observeData();
        setupListeners();
    }

    private final void observeData() {
        final WorkfileTaskDetailViewBinding binding = getBinding();
        WorkfileTaskDetailViewModel workfileTaskDetailViewModel = this.viewModel;
        WorkfileTaskDetailViewModel workfileTaskDetailViewModel2 = null;
        if (workfileTaskDetailViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            workfileTaskDetailViewModel = null;
        }
        workfileTaskDetailViewModel.getTaskEditModeObservable().observe(getViewLifecycleOwner(), new WorkfileTaskDetailFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailFragment$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WorkfileTaskDetailFragment.observeData$lambda$0(this.f$0, binding, (TaskEditMode) obj);
            }
        }));
        WorkfileTaskDetailViewModel workfileTaskDetailViewModel3 = this.viewModel;
        if (workfileTaskDetailViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            workfileTaskDetailViewModel3 = null;
        }
        workfileTaskDetailViewModel3.getTaskTypeDisplayObservable().observe(getViewLifecycleOwner(), new WorkfileTaskDetailFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailFragment$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WorkfileTaskDetailFragment.observeData$lambda$1(binding, this, (String) obj);
            }
        }));
        WorkfileTaskDetailViewModel workfileTaskDetailViewModel4 = this.viewModel;
        if (workfileTaskDetailViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            workfileTaskDetailViewModel4 = null;
        }
        workfileTaskDetailViewModel4.getAssignedToDisplayObservable().observe(getViewLifecycleOwner(), new WorkfileTaskDetailFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailFragment$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WorkfileTaskDetailFragment.observeData$lambda$2(binding, (String) obj);
            }
        }));
        WorkfileTaskDetailViewModel workfileTaskDetailViewModel5 = this.viewModel;
        if (workfileTaskDetailViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            workfileTaskDetailViewModel5 = null;
        }
        workfileTaskDetailViewModel5.getDueDateDisplayObservable().observe(getViewLifecycleOwner(), new WorkfileTaskDetailFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailFragment$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WorkfileTaskDetailFragment.observeData$lambda$3(binding, (String) obj);
            }
        }));
        WorkfileTaskDetailViewModel workfileTaskDetailViewModel6 = this.viewModel;
        if (workfileTaskDetailViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            workfileTaskDetailViewModel6 = null;
        }
        workfileTaskDetailViewModel6.getDueDateTimeDisplayObservable().observe(getViewLifecycleOwner(), new WorkfileTaskDetailFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailFragment$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WorkfileTaskDetailFragment.observeData$lambda$4(binding, this, (String) obj);
            }
        }));
        WorkfileTaskDetailViewModel workfileTaskDetailViewModel7 = this.viewModel;
        if (workfileTaskDetailViewModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            workfileTaskDetailViewModel7 = null;
        }
        workfileTaskDetailViewModel7.getCommentsObservable().observe(getViewLifecycleOwner(), new WorkfileTaskDetailFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailFragment$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WorkfileTaskDetailFragment.observeData$lambda$5(binding, (String) obj);
            }
        }));
        WorkfileTaskDetailViewModel workfileTaskDetailViewModel8 = this.viewModel;
        if (workfileTaskDetailViewModel8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            workfileTaskDetailViewModel8 = null;
        }
        workfileTaskDetailViewModel8.getClosedDateTimeObservable().observe(getViewLifecycleOwner(), new WorkfileTaskDetailFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailFragment$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WorkfileTaskDetailFragment.observeData$lambda$6(binding, (Date) obj);
            }
        }));
        WorkfileTaskDetailViewModel workfileTaskDetailViewModel9 = this.viewModel;
        if (workfileTaskDetailViewModel9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            workfileTaskDetailViewModel9 = null;
        }
        workfileTaskDetailViewModel9.getClosedDateDisplayObservable().observe(getViewLifecycleOwner(), new WorkfileTaskDetailFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailFragment$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WorkfileTaskDetailFragment.observeData$lambda$7(binding, (String) obj);
            }
        }));
        WorkfileTaskDetailViewModel workfileTaskDetailViewModel10 = this.viewModel;
        if (workfileTaskDetailViewModel10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            workfileTaskDetailViewModel2 = workfileTaskDetailViewModel10;
        }
        workfileTaskDetailViewModel2.getClosedDateTimeDisplayObservable().observe(getViewLifecycleOwner(), new WorkfileTaskDetailFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailFragment$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WorkfileTaskDetailFragment.observeData$lambda$8(binding, (String) obj);
            }
        }));
    }

    static final Unit observeData$lambda$0(WorkfileTaskDetailFragment workfileTaskDetailFragment, final WorkfileTaskDetailViewBinding workfileTaskDetailViewBinding, TaskEditMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        FragmentActivity activity = workfileTaskDetailFragment.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailActivity");
        ((WorkfileTaskDetailActivity) activity).configToolBarTitle(mode.getTitleRes());
        int i = 8;
        workfileTaskDetailViewBinding.containerBtn.setVisibility(mode != TaskEditMode.ReadOnly ? 0 : 8);
        workfileTaskDetailViewBinding.containerCompleteCancel.setVisibility(mode == TaskEditMode.Edit ? 0 : 8);
        workfileTaskDetailViewBinding.btnCreateTask.setVisibility(mode == TaskEditMode.New ? 0 : 8);
        workfileTaskDetailViewBinding.btnReOpen.setVisibility((mode == TaskEditMode.Completed || mode == TaskEditMode.Cancelled) ? 0 : 8);
        if (mode == TaskEditMode.Completed) {
            workfileTaskDetailViewBinding.ccctilClosedDate.setHint(workfileTaskDetailFragment.getString(R.string.completed_date));
            workfileTaskDetailViewBinding.ccctilClosedTime.setHint(workfileTaskDetailFragment.getString(R.string.completed_time));
        }
        if (mode == TaskEditMode.Cancelled) {
            workfileTaskDetailViewBinding.ccctilClosedDate.setHint(workfileTaskDetailFragment.getString(R.string.cancelled_date));
            workfileTaskDetailViewBinding.ccctilClosedTime.setHint(workfileTaskDetailFragment.getString(R.string.cancelled_time));
        }
        workfileTaskDetailViewBinding.ivTaskType.setVisibility(mode != TaskEditMode.New ? 8 : 0);
        workfileTaskDetailViewBinding.dimTaskType.setVisibility(mode != TaskEditMode.New ? 0 : 8);
        workfileTaskDetailViewBinding.ivAssignTo.setVisibility((mode == TaskEditMode.New || mode == TaskEditMode.Edit) ? 0 : 8);
        workfileTaskDetailViewBinding.dimAssignType.setVisibility((mode == TaskEditMode.New || mode == TaskEditMode.Edit) ? 8 : 0);
        workfileTaskDetailViewBinding.ivCalendar.setVisibility((mode == TaskEditMode.New || mode == TaskEditMode.Edit) ? 0 : 8);
        workfileTaskDetailViewBinding.dimDueDate.setVisibility((mode == TaskEditMode.New || mode == TaskEditMode.Edit) ? 8 : 0);
        workfileTaskDetailViewBinding.dimComment.setVisibility((mode == TaskEditMode.New || mode == TaskEditMode.Edit) ? 8 : 0);
        FrameLayout frameLayout = workfileTaskDetailViewBinding.dimClosedDateTime;
        if (mode != TaskEditMode.New && mode != TaskEditMode.Edit) {
            i = 0;
        }
        frameLayout.setVisibility(i);
        workfileTaskDetailViewBinding.tietTaskType.setEnabled(mode == TaskEditMode.New);
        workfileTaskDetailViewBinding.tietAssignType.setEnabled(mode == TaskEditMode.New || mode == TaskEditMode.Edit);
        workfileTaskDetailViewBinding.tietDueDate.setEnabled(mode == TaskEditMode.New || mode == TaskEditMode.Edit);
        if (mode == TaskEditMode.New || mode == TaskEditMode.Edit) {
            workfileTaskDetailViewBinding.etComment.setEnabled(true);
            workfileTaskDetailViewBinding.etComment.setOnTouchListener(new View.OnTouchListener() { // from class: com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailFragment$$ExternalSyntheticLambda17
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return WorkfileTaskDetailFragment.observeData$lambda$0$0(workfileTaskDetailViewBinding, view, motionEvent);
                }
            });
        } else {
            workfileTaskDetailViewBinding.etComment.setEnabled(false);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean observeData$lambda$0$0(WorkfileTaskDetailViewBinding workfileTaskDetailViewBinding, View view, MotionEvent motionEvent) {
        workfileTaskDetailViewBinding.nsvTask.requestDisallowInterceptTouchEvent((motionEvent.getAction() & 255) != 1);
        return false;
    }

    static final Unit observeData$lambda$1(WorkfileTaskDetailViewBinding workfileTaskDetailViewBinding, WorkfileTaskDetailFragment workfileTaskDetailFragment, String typeName) {
        Intrinsics.checkNotNullParameter(typeName, "typeName");
        workfileTaskDetailViewBinding.tilTaskType.setHint(workfileTaskDetailFragment.requireActivity().getResources().getString(R.string.task_type_asterisk));
        workfileTaskDetailViewBinding.tietTaskType.setText(typeName);
        return Unit.INSTANCE;
    }

    static final Unit observeData$lambda$2(WorkfileTaskDetailViewBinding workfileTaskDetailViewBinding, String workerName) {
        Intrinsics.checkNotNullParameter(workerName, "workerName");
        workfileTaskDetailViewBinding.tietAssignType.setText(workerName);
        return Unit.INSTANCE;
    }

    static final Unit observeData$lambda$3(WorkfileTaskDetailViewBinding workfileTaskDetailViewBinding, String date) {
        Intrinsics.checkNotNullParameter(date, "date");
        workfileTaskDetailViewBinding.tietDueDate.setText(date);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0037  */
    /* JADX WARN: Code duplicated, block: B:38:0x0084  */
    static final Unit observeData$lambda$4(WorkfileTaskDetailViewBinding workfileTaskDetailViewBinding, WorkfileTaskDetailFragment workfileTaskDetailFragment, String str) {
        int i;
        boolean z;
        String str2 = str;
        if (!TextUtils.isEmpty(str2)) {
            workfileTaskDetailViewBinding.tietTime.setText(str2);
            ImageView imageView = workfileTaskDetailViewBinding.ivClock;
            WorkfileTaskDetailViewModel workfileTaskDetailViewModel = workfileTaskDetailFragment.viewModel;
            WorkfileTaskDetailViewModel workfileTaskDetailViewModel2 = null;
            if (workfileTaskDetailViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                workfileTaskDetailViewModel = null;
            }
            int i2 = 8;
            if (workfileTaskDetailViewModel.getTaskEditMode() == TaskEditMode.New) {
                i = 0;
            } else {
                WorkfileTaskDetailViewModel workfileTaskDetailViewModel3 = workfileTaskDetailFragment.viewModel;
                if (workfileTaskDetailViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    workfileTaskDetailViewModel3 = null;
                }
                if (workfileTaskDetailViewModel3.getTaskEditMode() != TaskEditMode.Edit) {
                    i = 8;
                } else {
                    i = 0;
                }
            }
            imageView.setVisibility(i);
            FrameLayout frameLayout = workfileTaskDetailViewBinding.dimTime;
            WorkfileTaskDetailViewModel workfileTaskDetailViewModel4 = workfileTaskDetailFragment.viewModel;
            if (workfileTaskDetailViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                workfileTaskDetailViewModel4 = null;
            }
            if (workfileTaskDetailViewModel4.getTaskEditMode() != TaskEditMode.New) {
                WorkfileTaskDetailViewModel workfileTaskDetailViewModel5 = workfileTaskDetailFragment.viewModel;
                if (workfileTaskDetailViewModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    workfileTaskDetailViewModel5 = null;
                }
                if (workfileTaskDetailViewModel5.getTaskEditMode() != TaskEditMode.Edit) {
                    i2 = 0;
                }
            }
            frameLayout.setVisibility(i2);
            TextInputEditText textInputEditText = workfileTaskDetailViewBinding.tietTime;
            WorkfileTaskDetailViewModel workfileTaskDetailViewModel6 = workfileTaskDetailFragment.viewModel;
            if (workfileTaskDetailViewModel6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                workfileTaskDetailViewModel6 = null;
            }
            if (workfileTaskDetailViewModel6.getTaskEditMode() != TaskEditMode.New) {
                WorkfileTaskDetailViewModel workfileTaskDetailViewModel7 = workfileTaskDetailFragment.viewModel;
                if (workfileTaskDetailViewModel7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    workfileTaskDetailViewModel2 = workfileTaskDetailViewModel7;
                }
                z = workfileTaskDetailViewModel2.getTaskEditMode() == TaskEditMode.Edit;
            }
            textInputEditText.setEnabled(z);
        }
        return Unit.INSTANCE;
    }

    static final Unit observeData$lambda$5(WorkfileTaskDetailViewBinding workfileTaskDetailViewBinding, String str) {
        Editable text = workfileTaskDetailViewBinding.etComment.getText();
        String string = text != null ? text.toString() : null;
        if (str == null) {
            str = "";
        }
        if (!Intrinsics.areEqual(str, string)) {
            workfileTaskDetailViewBinding.etComment.setText(str);
        }
        return Unit.INSTANCE;
    }

    static final Unit observeData$lambda$6(WorkfileTaskDetailViewBinding workfileTaskDetailViewBinding, Date date) {
        workfileTaskDetailViewBinding.containerClosedDateTime.setVisibility(date != null ? 0 : 8);
        return Unit.INSTANCE;
    }

    static final Unit observeData$lambda$7(WorkfileTaskDetailViewBinding workfileTaskDetailViewBinding, String date) {
        Intrinsics.checkNotNullParameter(date, "date");
        workfileTaskDetailViewBinding.tietClosedDate.setText(date);
        return Unit.INSTANCE;
    }

    static final Unit observeData$lambda$8(WorkfileTaskDetailViewBinding workfileTaskDetailViewBinding, String time) {
        Intrinsics.checkNotNullParameter(time, "time");
        workfileTaskDetailViewBinding.tietClosedTime.setText(time);
        return Unit.INSTANCE;
    }

    private final void setupListeners() {
        WorkfileTaskDetailViewBinding binding = getBinding();
        binding.tietTaskType.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailFragment$$ExternalSyntheticLambda19
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WorkfileTaskDetailFragment.setupListeners$lambda$0(this.f$0, view);
            }
        });
        binding.tietAssignType.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailFragment$$ExternalSyntheticLambda20
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WorkfileTaskDetailFragment.setupListeners$lambda$1(this.f$0, view);
            }
        });
        binding.tietDueDate.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailFragment$$ExternalSyntheticLambda21
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.showDatePicker();
            }
        });
        binding.tietTime.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailFragment$$ExternalSyntheticLambda22
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.showTimePicker();
            }
        });
        binding.btnCreateTask.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.tryCreateTask();
            }
        });
        binding.btnReOpen.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WorkfileTaskDetailFragment workfileTaskDetailFragment = this.f$0;
                workfileTaskDetailFragment.updateTask(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailFragment$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WorkfileTaskDetailFragment.setupListeners$lambda$5$0(this.f$0);
                    }
                }, new Function1() { // from class: com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailFragment$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return WorkfileTaskDetailFragment.setupListeners$lambda$5$1(this.f$0, (TaskSaveResultOrError) obj);
                    }
                });
            }
        });
        binding.btnComplete.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WorkfileTaskDetailFragment workfileTaskDetailFragment = this.f$0;
                workfileTaskDetailFragment.updateTaskAndExit(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailFragment$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WorkfileTaskDetailFragment.setupListeners$lambda$6$0(this.f$0);
                    }
                });
            }
        });
        binding.btnCancel.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailFragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WorkfileTaskDetailFragment workfileTaskDetailFragment = this.f$0;
                workfileTaskDetailFragment.updateTaskAndExit(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailFragment$$ExternalSyntheticLambda18
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WorkfileTaskDetailFragment.setupListeners$lambda$7$0(this.f$0);
                    }
                });
            }
        });
        binding.etComment.addTextChangedListener(new TextWatcher() { // from class: com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailFragment.setupListeners.9
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                String string;
                WorkfileTaskDetailViewModel workfileTaskDetailViewModel = WorkfileTaskDetailFragment.this.viewModel;
                WorkfileTaskDetailViewModel workfileTaskDetailViewModel2 = null;
                if (workfileTaskDetailViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    workfileTaskDetailViewModel = null;
                }
                String value = workfileTaskDetailViewModel.getCommentsObservable().getValue();
                String str = "";
                if (value == null) {
                    value = "";
                }
                if (s != null && (string = s.toString()) != null) {
                    str = string;
                }
                if (Intrinsics.areEqual(value, str)) {
                    return;
                }
                WorkfileTaskDetailViewModel workfileTaskDetailViewModel3 = WorkfileTaskDetailFragment.this.viewModel;
                if (workfileTaskDetailViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    workfileTaskDetailViewModel2 = workfileTaskDetailViewModel3;
                }
                workfileTaskDetailViewModel2.getCommentsObservable().setValue(str);
            }
        });
    }

    static final void setupListeners$lambda$0(WorkfileTaskDetailFragment workfileTaskDetailFragment, View view) {
        TaskDetailActionsListener taskDetailActionsListener = workfileTaskDetailFragment.actionsListener;
        if (taskDetailActionsListener != null) {
            taskDetailActionsListener.onTaskTypeClick();
        }
    }

    static final void setupListeners$lambda$1(WorkfileTaskDetailFragment workfileTaskDetailFragment, View view) {
        TaskDetailActionsListener taskDetailActionsListener = workfileTaskDetailFragment.actionsListener;
        if (taskDetailActionsListener != null) {
            taskDetailActionsListener.onAssignToClick();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TaskSaveParameters setupListeners$lambda$5$0(WorkfileTaskDetailFragment workfileTaskDetailFragment) {
        WorkfileTaskDetailViewModel workfileTaskDetailViewModel = workfileTaskDetailFragment.viewModel;
        if (workfileTaskDetailViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            workfileTaskDetailViewModel = null;
        }
        return workfileTaskDetailViewModel.reOpenTask();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupListeners$lambda$5$1(WorkfileTaskDetailFragment workfileTaskDetailFragment, TaskSaveResultOrError resultOrError) {
        Intrinsics.checkNotNullParameter(resultOrError, "resultOrError");
        if (resultOrError.getResult() != null) {
            workfileTaskDetailFragment.getAnalytics().mo11315track(TaskReOpened.INSTANCE);
            WorkfileTaskDetailViewModel workfileTaskDetailViewModel = workfileTaskDetailFragment.viewModel;
            if (workfileTaskDetailViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                workfileTaskDetailViewModel = null;
            }
            workfileTaskDetailViewModel.onTaskReopened(resultOrError.getResult());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TaskSaveParameters setupListeners$lambda$6$0(WorkfileTaskDetailFragment workfileTaskDetailFragment) {
        WorkfileTaskDetailViewModel workfileTaskDetailViewModel = workfileTaskDetailFragment.viewModel;
        if (workfileTaskDetailViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            workfileTaskDetailViewModel = null;
        }
        return workfileTaskDetailViewModel.completeTask();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TaskSaveParameters setupListeners$lambda$7$0(WorkfileTaskDetailFragment workfileTaskDetailFragment) {
        WorkfileTaskDetailViewModel workfileTaskDetailViewModel = workfileTaskDetailFragment.viewModel;
        if (workfileTaskDetailViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            workfileTaskDetailViewModel = null;
        }
        return workfileTaskDetailViewModel.cancelTask();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateTask(Function0<TaskSaveParameters> updateFunction, Function1<? super TaskSaveResultOrError, Unit> completion) {
        execTaskUpdate(updateFunction, completion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateTaskAndExit(Function0<TaskSaveParameters> updateFunction) {
        execTaskUpdate(updateFunction, new Function1() { // from class: com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WorkfileTaskDetailFragment.updateTaskAndExit$lambda$0(this.f$0, (TaskSaveResultOrError) obj);
            }
        });
    }

    static final Unit updateTaskAndExit$lambda$0(WorkfileTaskDetailFragment workfileTaskDetailFragment, TaskSaveResultOrError resultOrError) {
        Intrinsics.checkNotNullParameter(resultOrError, "resultOrError");
        FragmentActivity activity = workfileTaskDetailFragment.getActivity();
        WorkfileTaskDetailActivity workfileTaskDetailActivity = activity instanceof WorkfileTaskDetailActivity ? (WorkfileTaskDetailActivity) activity : null;
        if (resultOrError.getResult() != null && workfileTaskDetailActivity != null) {
            WorkerTask task = resultOrError.getResult().getTask();
            WorkerTask originalTask = workfileTaskDetailActivity.getOriginalTask();
            Intrinsics.checkNotNull(originalTask);
            TaskDetailResultType taskDetailResultType = WorkerTaskDtoKt.tasksDiffer(task, originalTask) ? TaskDetailResultType.ChangedTask : TaskDetailResultType.NoChange;
            int i = WhenMappings.$EnumSwitchMapping$0[task.getStatus().ordinal()];
            if (i == 1) {
                workfileTaskDetailFragment.getAnalytics().mo11315track(new TaskCompleted(workfileTaskDetailActivity.getTaskEditLabel()));
            } else if (i == 2) {
                workfileTaskDetailFragment.getAnalytics().mo11315track(new TaskCancelled(workfileTaskDetailActivity.getTaskEditLabel()));
            }
            workfileTaskDetailActivity.endActivityWithTaskResult(new TaskDetailResultData(taskDetailResultType, WorkerTaskDtoKt.toDto(task)));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailFragment$execTaskUpdate$1, reason: invalid class name */
    /* JADX INFO: compiled from: WorkfileTaskDetailFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailFragment$execTaskUpdate$1", f = "WorkfileTaskDetailFragment.kt", i = {}, l = {224}, m = "invokeSuspend", n = {}, nl = {232}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<TaskSaveResultOrError, Unit> $completion;
        final /* synthetic */ Function0<TaskSaveParameters> $updateFunction;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(Function0<TaskSaveParameters> function0, Function1<? super TaskSaveResultOrError, Unit> function1, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$updateFunction = function0;
            this.$completion = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WorkfileTaskDetailFragment.this.new AnonymousClass1(this.$updateFunction, this.$completion, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailFragment$execTaskUpdate$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: WorkfileTaskDetailFragment.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailFragment$execTaskUpdate$1$1", f = "WorkfileTaskDetailFragment.kt", i = {0, 0}, l = {228}, m = "invokeSuspend", n = {"act", "params"}, nl = {229}, s = {"L$0", "L$1"}, v = 2)
        static final class C01301 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Function1<TaskSaveResultOrError, Unit> $completion;
            final /* synthetic */ Function0<TaskSaveParameters> $updateFunction;
            Object L$0;
            Object L$1;
            int label;
            final /* synthetic */ WorkfileTaskDetailFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C01301(WorkfileTaskDetailFragment workfileTaskDetailFragment, Function0<TaskSaveParameters> function0, Function1<? super TaskSaveResultOrError, Unit> function1, Continuation<? super C01301> continuation) {
                super(2, continuation);
                this.this$0 = workfileTaskDetailFragment;
                this.$updateFunction = function0;
                this.$completion = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C01301(this.this$0, this.$updateFunction, this.$completion, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C01301) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    FragmentActivity activity = this.this$0.getActivity();
                    Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailActivity");
                    WorkfileTaskDetailActivity workfileTaskDetailActivity = (WorkfileTaskDetailActivity) activity;
                    TaskSaveParameters taskSaveParametersInvoke = this.$updateFunction.invoke();
                    if (taskSaveParametersInvoke != null) {
                        this.L$0 = SpillingKt.nullOutSpilledVariable(workfileTaskDetailActivity);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(taskSaveParametersInvoke);
                        this.label = 1;
                        obj = workfileTaskDetailActivity.saveTask(taskSaveParametersInvoke, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                TaskSaveResultOrError taskSaveResultOrError = (TaskSaveResultOrError) obj;
                Function1<TaskSaveResultOrError, Unit> function1 = this.$completion;
                if (function1 != null) {
                    function1.invoke(taskSaveResultOrError);
                }
                return Unit.INSTANCE;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (BuildersKt.withContext(Dispatchers.getMain(), new C01301(WorkfileTaskDetailFragment.this, this.$updateFunction, this.$completion, null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    private final void execTaskUpdate(Function0<TaskSaveParameters> updateFunction, Function1<? super TaskSaveResultOrError, Unit> completion) {
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new AnonymousClass1(updateFunction, completion, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void tryCreateTask() {
        if (StringsKt.trim((CharSequence) String.valueOf(getBinding().tietTaskType.getText())).toString().length() == 0) {
            setTaskTypeError();
        } else {
            trySaveNewTask();
        }
    }

    private final void trySaveNewTask() {
        FragmentActivity activity = getActivity();
        WorkfileTaskDetailActivity workfileTaskDetailActivity = activity instanceof WorkfileTaskDetailActivity ? (WorkfileTaskDetailActivity) activity : null;
        if (workfileTaskDetailActivity != null) {
            WorkfileTaskDetailViewModel workfileTaskDetailViewModel = this.viewModel;
            if (workfileTaskDetailViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                workfileTaskDetailViewModel = null;
            }
            TaskSaveParameters taskSaveParametersCreateNewTaskParameters = workfileTaskDetailViewModel.createNewTaskParameters();
            if (taskSaveParametersCreateNewTaskParameters != null) {
                BuildersKt__Builders_commonKt.launch$default(this, null, null, new C11831(workfileTaskDetailActivity, taskSaveParametersCreateNewTaskParameters, this, null), 3, null);
            }
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailFragment$trySaveNewTask$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfileTaskDetailFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.tasksTab.detail.WorkfileTaskDetailFragment$trySaveNewTask$1", f = "WorkfileTaskDetailFragment.kt", i = {}, l = {249}, m = "invokeSuspend", n = {}, nl = {250}, s = {}, v = 2)
    static final class C11831 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WorkfileTaskDetailActivity $act;
        final /* synthetic */ TaskSaveParameters $params;
        int label;
        final /* synthetic */ WorkfileTaskDetailFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11831(WorkfileTaskDetailActivity workfileTaskDetailActivity, TaskSaveParameters taskSaveParameters, WorkfileTaskDetailFragment workfileTaskDetailFragment, Continuation<? super C11831> continuation) {
            super(2, continuation);
            this.$act = workfileTaskDetailActivity;
            this.$params = taskSaveParameters;
            this.this$0 = workfileTaskDetailFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11831(this.$act, this.$params, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11831) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = this.$act.saveTask(this.$params, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            TaskSaveResultOrError taskSaveResultOrError = (TaskSaveResultOrError) obj;
            if (taskSaveResultOrError.getResult() != null) {
                this.this$0.getAnalytics().mo11315track(new TaskCreated(this.$act.getOriginText()));
                this.$act.endActivityWithTaskResult(new TaskDetailResultData(TaskDetailResultType.CreatedTask, WorkerTaskDtoKt.toDto(taskSaveResultOrError.getResult().getTask())));
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showDatePicker() {
        KeyboardUtil.hide(requireActivity());
        WorkfileTaskDetailViewModel workfileTaskDetailViewModel = this.viewModel;
        if (workfileTaskDetailViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            workfileTaskDetailViewModel = null;
        }
        Date value = workfileTaskDetailViewModel.getDueDateTimeObservable().getValue();
        if (value == null) {
            value = new GregorianCalendar().getTime();
        }
        this.tempDate = value;
        this.tempCalendar.setTime(value);
        DatePickerDialog datePickerDialog = new DatePickerDialog(requireActivity(), R.style.DateTimePickerDialogTheme, this, this.tempCalendar.get(1), this.tempCalendar.get(2), this.tempCalendar.get(5));
        datePickerDialog.setOnCancelListener(this);
        datePickerDialog.show();
    }

    @Override // android.app.DatePickerDialog.OnDateSetListener
    public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
        this.tempCalendar.set(year, month, dayOfMonth);
        WorkfileTaskDetailViewModel workfileTaskDetailViewModel = this.viewModel;
        if (workfileTaskDetailViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            workfileTaskDetailViewModel = null;
        }
        workfileTaskDetailViewModel.getDueDateTimeObservable().setValue(this.tempCalendar.getTime());
        getBinding().tietDueDate.clearFocus();
        getBinding().tietTime.setEnabled(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showTimePicker() {
        KeyboardUtil.hide(requireActivity());
        WorkfileTaskDetailViewModel workfileTaskDetailViewModel = this.viewModel;
        if (workfileTaskDetailViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            workfileTaskDetailViewModel = null;
        }
        Date value = workfileTaskDetailViewModel.getDueDateTimeObservable().getValue();
        if (value != null) {
            this.tempDate = value;
            this.tempCalendar.setTime(value);
            TimePickerDialog timePickerDialog = new TimePickerDialog(getActivity(), R.style.DateTimePickerDialogTheme, this, this.tempCalendar.get(11), this.tempCalendar.get(12), false);
            timePickerDialog.setOnCancelListener(this);
            timePickerDialog.show();
        }
    }

    @Override // android.app.TimePickerDialog.OnTimeSetListener
    public void onTimeSet(TimePicker view, int hourOfDay, int minute) {
        Calendar calendar = this.tempCalendar;
        calendar.set(calendar.get(1), this.tempCalendar.get(2), this.tempCalendar.get(5), hourOfDay, minute, 0);
        getBinding().tietTime.clearFocus();
        WorkfileTaskDetailViewModel workfileTaskDetailViewModel = this.viewModel;
        if (workfileTaskDetailViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            workfileTaskDetailViewModel = null;
        }
        workfileTaskDetailViewModel.getDueDateTimeObservable().setValue(this.tempCalendar.getTime());
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if (getBinding().tietDueDate.hasFocus()) {
            getBinding().tietDueDate.clearFocus();
        }
        if (getBinding().tietTime.hasFocus()) {
            getBinding().tietTime.clearFocus();
        }
    }

    private final void setTaskTypeError() {
        Resources resources = requireActivity().getResources();
        String string = resources.getString(R.string.task_type_asterisk);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = resources.getString(R.string.task_type_required);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        getBinding().tilTaskType.setError(string2);
        getBinding().tilTaskType.setHint("");
        getBinding().tietTaskType.setHint(string);
        getBinding().tietTaskType.setHintTextColor(indicatorRed());
        getBinding().ivTaskType.setImageTintList(ColorStateList.valueOf(indicatorRed()));
    }

    public final void clearTaskTypeError() {
        getBinding().tilTaskType.setError(null);
        getBinding().tietTaskType.setHintTextColor(midGrey());
        getBinding().ivTaskType.setImageTintList(ColorStateList.valueOf(midGrey()));
    }

    public final int indicatorRed() {
        ColorResCache.Companion companion = ColorResCache.INSTANCE;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return companion.getOrResolve(fragmentActivityRequireActivity, R.color.indicator_red);
    }

    public final int midGrey() {
        ColorResCache.Companion companion = ColorResCache.INSTANCE;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return companion.getOrResolve(fragmentActivityRequireActivity, R.color.midGrey);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this._binding = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        this.actionsListener = null;
        super.onDetach();
    }
}
