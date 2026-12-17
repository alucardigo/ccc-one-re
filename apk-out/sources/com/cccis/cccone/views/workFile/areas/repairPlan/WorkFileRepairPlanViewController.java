package com.cccis.cccone.views.workFile.areas.repairPlan;

import android.text.TextUtils;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import com.cccis.cccone.R;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.constants.ScreenNames;
import com.cccis.cccone.constants.Strings;
import com.cccis.cccone.p002domainobjects.RepairPhase;
import com.cccis.cccone.views.workFile.IWorkfileAreaViewController;
import com.cccis.cccone.views.workFile.WorkfileTabItemIdentifier;
import com.cccis.cccone.views.workFile.WorkfileViewController;
import com.cccis.cccone.views.workFile.areas.common.tab.WorkfileTabViewController;
import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import com.cccis.framework.core.android.objectModel.BaseModel;
import com.cccis.framework.core.android.objectModel.ModelListener;
import com.cccis.framework.ui.android.BaseActivity;
import com.cccis.framework.ui.android.INavigationController;
import com.cccis.framework.ui.widget.DateTimePickerDialog;
import com.google.android.gms.analytics.ecommerce.Promotion;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: compiled from: WorkFileRepairPlanViewController.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B!\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u0019H\u0014J\b\u0010\u001d\u001a\u00020\u0019H\u0002J\u0018\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0016J\u0010\u0010#\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010$\u001a\u00020\u0019H\u0014J\u0010\u0010%\u001a\u00020\u00192\u0006\u0010&\u001a\u00020\"H\u0002R\u001e\u0010\u000e\u001a\u00020\u000f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006'"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/repairPlan/WorkFileRepairPlanViewController;", "Lcom/cccis/cccone/views/workFile/areas/common/tab/WorkfileTabViewController;", "Lcom/cccis/framework/core/android/objectModel/ModelListener;", "Lcom/cccis/cccone/views/workFile/areas/repairPlan/RepairPlanItemDelegate;", "Lcom/cccis/cccone/views/workFile/areas/repairPlan/WorkFileRepairPlanViewModel$Delegate;", "Lcom/cccis/cccone/views/workFile/IWorkfileAreaViewController;", "activity", "Lcom/cccis/framework/ui/android/BaseActivity;", Promotion.ACTION_VIEW, "Lcom/cccis/cccone/views/workFile/areas/repairPlan/WorkFileRepairPhasesView;", "navigator", "Lcom/cccis/framework/ui/android/INavigationController;", "<init>", "(Lcom/cccis/framework/ui/android/BaseActivity;Lcom/cccis/cccone/views/workFile/areas/repairPlan/WorkFileRepairPhasesView;Lcom/cccis/framework/ui/android/INavigationController;)V", "viewModel", "Lcom/cccis/cccone/views/workFile/areas/repairPlan/WorkFileRepairPlanViewModel;", "getViewModel", "()Lcom/cccis/cccone/views/workFile/areas/repairPlan/WorkFileRepairPlanViewModel;", "setViewModel", "(Lcom/cccis/cccone/views/workFile/areas/repairPlan/WorkFileRepairPlanViewModel;)V", "tabId", "Lcom/cccis/cccone/views/workFile/WorkfileTabItemIdentifier;", "getTabId", "()Lcom/cccis/cccone/views/workFile/WorkfileTabItemIdentifier;", "onRepairPhaseUpdateCompleted", "", "repairPhaseViewModel", "Lcom/cccis/cccone/views/workFile/areas/repairPlan/RepairPhaseViewModel;", "run", "updateScheduledOutText", "onModelUpdated", "model", "Lcom/cccis/framework/core/android/objectModel/BaseModel;", "propertyName", "", "onEditRepairPhase", "onDispose", "trackRepairPhaseEvent", "phaseName", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkFileRepairPlanViewController extends WorkfileTabViewController implements ModelListener, RepairPlanItemDelegate, WorkFileRepairPlanViewModel.Delegate, IWorkfileAreaViewController {
    public static final int $stable = 8;

    @Inject
    public WorkFileRepairPlanViewModel viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkFileRepairPlanViewController(BaseActivity activity, WorkFileRepairPhasesView view, INavigationController iNavigationController) {
        super(activity, view, iNavigationController, (WorkfileViewController) null, 8, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
        this.title = "PHASES";
        setIconResourceId(Integer.valueOf(R.drawable.phases_tab_icon));
        setBackIndicatorDrawable(ResourcesCompat.getDrawable(activity.getResources(), com.cccis.framework.ui.R.drawable.ic_close_white_22dp, null));
    }

    public final WorkFileRepairPlanViewModel getViewModel() {
        WorkFileRepairPlanViewModel workFileRepairPlanViewModel = this.viewModel;
        if (workFileRepairPlanViewModel != null) {
            return workFileRepairPlanViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    public final void setViewModel(WorkFileRepairPlanViewModel workFileRepairPlanViewModel) {
        Intrinsics.checkNotNullParameter(workFileRepairPlanViewModel, "<set-?>");
        this.viewModel = workFileRepairPlanViewModel;
    }

    @Override // com.cccis.cccone.views.workFile.IWorkfileAreaViewController
    public WorkfileTabItemIdentifier getTabId() {
        return WorkfileTabItemIdentifier.RepairPlan;
    }

    @Override // com.cccis.cccone.views.workFile.areas.repairPlan.WorkFileRepairPlanViewModel.Delegate
    public void onRepairPhaseUpdateCompleted(RepairPhaseViewModel repairPhaseViewModel) {
        Intrinsics.checkNotNull(repairPhaseViewModel);
        String name = repairPhaseViewModel.name;
        Intrinsics.checkNotNullExpressionValue(name, "name");
        trackRepairPhaseEvent(name);
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() throws IOException {
        setScreenName(ScreenNames.SCREEN_NAME_WORKFILE_REPAIR_PLAN);
        getViewModel().setListener(this);
        getViewModel().setDelegate(this);
        TView tview = this.view;
        Intrinsics.checkNotNull(tview, "null cannot be cast to non-null type com.cccis.cccone.views.workFile.areas.repairPlan.WorkFileRepairPhasesView");
        ((WorkFileRepairPhasesView) tview).getRepairPlanListView().setRepairPlanItemDelegate(this);
        TView tview2 = this.view;
        Intrinsics.checkNotNull(tview2, "null cannot be cast to non-null type com.cccis.cccone.views.workFile.areas.repairPlan.WorkFileRepairPhasesView");
        ((WorkFileRepairPhasesView) tview2).getRepairPlanListView().setRepairPlanItemListener(getViewModel());
        updateScheduledOutText();
        if (getViewModel().getPhases().size() > 0) {
            TView tview3 = this.view;
            Intrinsics.checkNotNull(tview3, "null cannot be cast to non-null type com.cccis.cccone.views.workFile.areas.repairPlan.WorkFileRepairPhasesView");
            ((WorkFileRepairPhasesView) tview3).getRepairPlanListView().setDataSource(getViewModel().getPhases());
        } else {
            TView tview4 = this.view;
            Intrinsics.checkNotNull(tview4, "null cannot be cast to non-null type com.cccis.cccone.views.workFile.areas.repairPlan.WorkFileRepairPhasesView");
            ((WorkFileRepairPhasesView) tview4).setNoRepairPlanView();
        }
    }

    private final void updateScheduledOutText() {
        TView tview = this.view;
        Intrinsics.checkNotNull(tview, "null cannot be cast to non-null type com.cccis.cccone.views.workFile.areas.repairPlan.WorkFileRepairPhasesView");
        TextView vehicleOutDateTextView = ((WorkFileRepairPhasesView) tview).getVehicleOutDateTextView();
        if (getViewModel().getVehicleScheduledOutDateTime() != null) {
            vehicleOutDateTextView.setText(new SimpleDateFormat("E, MMM dd", Locale.US).format(getViewModel().getVehicleScheduledOutDateTime()));
        } else {
            vehicleOutDateTextView.setText(Strings.UNKNOWN_STRING);
        }
    }

    @Override // com.cccis.framework.core.android.objectModel.ModelListener
    public void onModelUpdated(BaseModel model, String propertyName) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(propertyName, "propertyName");
        if (StringsKt.equals(propertyName, "phases", true)) {
            updateScheduledOutText();
            TView tview = this.view;
            Intrinsics.checkNotNull(tview, "null cannot be cast to non-null type com.cccis.cccone.views.workFile.areas.repairPlan.WorkFileRepairPhasesView");
            ListAdapter adapter = ((WorkFileRepairPhasesView) tview).getRepairPlanListView().getListView().getAdapter();
            Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type android.widget.BaseAdapter");
            ((BaseAdapter) adapter).notifyDataSetChanged();
        }
    }

    @Override // com.cccis.cccone.views.workFile.areas.repairPlan.RepairPlanItemDelegate
    public void onEditRepairPhase(final RepairPhaseViewModel repairPhaseViewModel) {
        Intrinsics.checkNotNullParameter(repairPhaseViewModel, "repairPhaseViewModel");
        this.appDialog.displayDateTimePickerDialog(repairPhaseViewModel.scheduledCompleteDateTime, new DateTimePickerDialog.OnDateTimeSetListener() { // from class: com.cccis.cccone.views.workFile.areas.repairPlan.WorkFileRepairPlanViewController$$ExternalSyntheticLambda0
            @Override // com.cccis.framework.ui.widget.DateTimePickerDialog.OnDateTimeSetListener
            public final void onDateTimeSet(int i, int i2, int i3, int i4, int i5) {
                BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getDefaultThreadScope(), null, null, new WorkFileRepairPlanViewController$onEditRepairPhase$1$1(i, i2, i3, i4, i5, this.f$0, repairPhaseViewModel, null), 3, null);
            }
        });
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onDispose() {
        if (this.viewModel != null) {
            getViewModel().setDelegate(null);
        }
        super.onDispose();
    }

    private final void trackRepairPhaseEvent(String phaseName) {
        String str;
        if (Intrinsics.areEqual(RepairPhase.ArrivedPhaseName, phaseName)) {
            str = EventNames.EVENT_NAME_REPAIR_PLAN_VEHICLE_ARRIVED;
        } else if (Intrinsics.areEqual(RepairPhase.StartedPhaseName, phaseName)) {
            str = EventNames.EVENT_NAME_REPAIR_PLAN_REPAIRS_STARTED;
        } else if (Intrinsics.areEqual(RepairPhase.CompletedPhaseName, phaseName)) {
            str = EventNames.EVENT_NAME_REPAIR_PLAN_REPAIRS_COMPLETED;
        } else if (Intrinsics.areEqual(RepairPhase.DeliveredPhaseName, phaseName)) {
            str = EventNames.EVENT_NAME_REPAIR_PLAN_VEHICLE_DELIVERED;
        } else {
            str = EventNames.EVENT_NAME_REPAIR_PLAN_PHASE_COMPLETED;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_NAME_REPAIR_PLAN, str, null);
    }
}
