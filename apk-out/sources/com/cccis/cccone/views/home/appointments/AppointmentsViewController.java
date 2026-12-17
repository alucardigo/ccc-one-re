package com.cccis.cccone.views.home.appointments;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.databinding.AppointmentsTileViewBinding;
import com.cccis.cccone.events.CloseDrawerEvent;
import com.cccis.cccone.events.HideWorkfileSearchEvent;
import com.cccis.cccone.events.LocationChangedCompleted;
import com.cccis.cccone.services.workfile.WorkfileErrorKt;
import com.cccis.cccone.views.home.appointments.item.AppointmentItemViewModel;
import com.cccis.cccone.views.home.appointments.item.CalendarEventType;
import com.cccis.cccone.views.home.appointments.item.IAppointmentItemViewModel;
import com.cccis.cccone.views.home.home_main.common.ExpandableCardArrowView;
import com.cccis.cccone.views.home.workfileSearch.domainObjects.OpenWorkfileSource;
import com.cccis.cccone.views.home.workfileSearch.viewModels.WorkFileSearchItemViewModel;
import com.cccis.cccone.views.main.MainActivity;
import com.cccis.framework.ui.AdjustableListView;
import com.cccis.framework.ui.ViewExtensions;
import com.cccis.framework.ui.android.BaseActivity;
import com.cccis.framework.ui.android.INavigationController;
import com.cccis.framework.ui.android.ListDataSource;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.squareup.otto.Subscribe;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* JADX INFO: compiled from: AppointmentsViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u00052\u00020\u0006B'\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u000e\u0010\n\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0001¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u001e\u001a\u00020\u001fH\u0014J\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0007J\u0010\u0010$\u001a\u00020!2\u0006\u0010\"\u001a\u00020%H\u0007J\u0010\u0010&\u001a\u00020!2\u0006\u0010\"\u001a\u00020'H\u0007J\u0016\u0010(\u001a\u00020\u001f2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020+0*H\u0002J\b\u0010,\u001a\u00020\u001fH\u0014J\u0010\u0010-\u001a\u00020\u001f2\u0006\u0010\u0007\u001a\u00020.H\u0016J\b\u0010/\u001a\u00020!H\u0002J\u0016\u00103\u001a\u00020\u001f2\f\u00104\u001a\b\u0012\u0004\u0012\u00020+0*H\u0002J\b\u00105\u001a\u00020\u001fH\u0016J0\u00106\u001a\u00020\u001f2\f\u0010\n\u001a\b\u0012\u0002\b\u0003\u0018\u0001072\b\u00108\u001a\u0004\u0018\u00010\u00032\u0006\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020<H\u0016J\u0010\u0010=\u001a\u00020\u001f2\u0006\u0010>\u001a\u00020?H\u0002J\b\u0010@\u001a\u00020\u001fH\u0002J\b\u0010A\u001a\u00020\u001fH\u0014J\u0010\u0010B\u001a\u00020\u001f2\u0006\u0010\u0007\u001a\u00020.H\u0016J\u0012\u0010D\u001a\u00020\u001f2\b\u0010E\u001a\u0004\u0018\u00010FH\u0016J\u0010\u0010G\u001a\u00020\u001f2\u0006\u0010H\u001a\u00020FH\u0016R\u0016\u0010\r\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0014\u001a\u00020\u00158\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u000e\u00100\u001a\u000201X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u000201X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u000201X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006I"}, d2 = {"Lcom/cccis/cccone/views/home/appointments/AppointmentsViewController;", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "Lcom/cccis/framework/ui/android/BaseActivity;", "Landroid/view/View;", "Lkotlinx/coroutines/CoroutineScope;", "Lcom/cccis/cccone/views/home/home_main/common/ExpandableCardArrowView$Delegate;", "Landroid/widget/AdapterView$OnItemClickListener;", "activity", "navigationController", "Lcom/cccis/framework/ui/android/INavigationController;", "parent", "<init>", "(Lcom/cccis/framework/ui/android/BaseActivity;Lcom/cccis/framework/ui/android/INavigationController;Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;)V", "binding", "Lcom/cccis/cccone/databinding/AppointmentsTileViewBinding;", "kotlin.jvm.PlatformType", "seeMoreView", "Lcom/cccis/cccone/views/home/home_main/common/ExpandableCardArrowView;", "listView", "Lcom/cccis/framework/ui/AdjustableListView;", "appointmentsVM", "Lcom/cccis/cccone/views/home/appointments/AppointmentsViewModel;", "getAppointmentsVM", "()Lcom/cccis/cccone/views/home/appointments/AppointmentsViewModel;", "setAppointmentsVM", "(Lcom/cccis/cccone/views/home/appointments/AppointmentsViewModel;)V", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "run", "", "onLocationChangedCompleted", "Lkotlinx/coroutines/Job;", "event", "Lcom/cccis/cccone/events/LocationChangedCompleted;", "onCloseDrawerEvent", "Lcom/cccis/cccone/events/CloseDrawerEvent;", "onHideWorkfileSearchEvent", "Lcom/cccis/cccone/events/HideWorkfileSearchEvent;", "refreshUI", "appointments", "", "Lcom/cccis/cccone/views/home/appointments/item/IAppointmentItemViewModel;", "onActivated", "onActivityResumed", "Landroid/app/Activity;", "loadAppointments", "isSeeMoreExpandable", "", "isSeeMoreExpanded", "configureSeeMoreView", FirebaseAnalytics.Param.ITEMS, "onExpandClicked", "onItemClick", "Landroid/widget/AdapterView;", Promotion.ACTION_VIEW, "position", "", "id", "", "onAppointmentItemSelected", "itemVM", "Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkFileSearchItemViewModel;", "onWorkfileLaunchedFromAppointment", "onDispose", "onActivityDestroyed", "restoreExpanded", "onRestoreInstanceState", "savedInstanceState", "Landroid/os/Bundle;", "onSaveInstanceState", "outBundle", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AppointmentsViewController extends ActivityViewController<BaseActivity, View> implements CoroutineScope, ExpandableCardArrowView.Delegate, AdapterView.OnItemClickListener {
    public static final int $stable = 8;

    @Inject
    public AppointmentsViewModel appointmentsVM;
    private final AppointmentsTileViewBinding binding;
    private boolean isSeeMoreExpandable;
    private boolean isSeeMoreExpanded;
    private final AdjustableListView listView;
    private boolean restoreExpanded;
    private final ExpandableCardArrowView seeMoreView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppointmentsViewController(BaseActivity activity, INavigationController navigationController, ActivityViewController<?, ?> parent) {
        super(activity, R.layout.appointments_tile_view, navigationController, parent);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(navigationController, "navigationController");
        Intrinsics.checkNotNullParameter(parent, "parent");
        ViewExtensions viewExtensions = ViewExtensions.INSTANCE;
        View view = this.view;
        Intrinsics.checkNotNullExpressionValue(view, "view");
        AppointmentsTileViewBinding appointmentsTileViewBindingBind = AppointmentsTileViewBinding.bind(viewExtensions.firstChild(view));
        this.binding = appointmentsTileViewBindingBind;
        ExpandableCardArrowView seeMoreView = appointmentsTileViewBindingBind.seeMoreView;
        Intrinsics.checkNotNullExpressionValue(seeMoreView, "seeMoreView");
        this.seeMoreView = seeMoreView;
        AdjustableListView listView = appointmentsTileViewBindingBind.listView;
        Intrinsics.checkNotNullExpressionValue(listView, "listView");
        this.listView = listView;
    }

    public final AppointmentsViewModel getAppointmentsVM() {
        AppointmentsViewModel appointmentsViewModel = this.appointmentsVM;
        if (appointmentsViewModel != null) {
            return appointmentsViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appointmentsVM");
        return null;
    }

    public final void setAppointmentsVM(AppointmentsViewModel appointmentsViewModel) {
        Intrinsics.checkNotNullParameter(appointmentsViewModel, "<set-?>");
        this.appointmentsVM = appointmentsViewModel;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return JobKt__JobKt.Job$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain());
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() {
        this.seeMoreView.setDelegate(this);
        loadAppointments();
        LiveData<List<IAppointmentItemViewModel>> appointments = getAppointmentsVM().getAppointments();
        TActivity tactivity = this.activity;
        Intrinsics.checkNotNull(tactivity, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        appointments.observe((LifecycleOwner) tactivity, new AppointmentsViewControllerKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.cccis.cccone.views.home.appointments.AppointmentsViewController$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AppointmentsViewController.run$lambda$0(this.f$0, (List) obj);
            }
        }));
    }

    static final Unit run$lambda$0(AppointmentsViewController appointmentsViewController, List list) {
        Intrinsics.checkNotNull(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            appointmentsViewController.inject((IAppointmentItemViewModel) it.next(), appointmentsViewController.getDaggerComponent());
        }
        appointmentsViewController.refreshUI(list);
        return Unit.INSTANCE;
    }

    @Subscribe
    public final Job onLocationChangedCompleted(LocationChangedCompleted event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return loadAppointments();
    }

    @Subscribe
    public final Job onCloseDrawerEvent(CloseDrawerEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return loadAppointments();
    }

    @Subscribe
    public final Job onHideWorkfileSearchEvent(HideWorkfileSearchEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return loadAppointments();
    }

    private final void refreshUI(List<? extends IAppointmentItemViewModel> appointments) {
        AdjustableListView adjustableListView = this.listView;
        Context context = this.view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        adjustableListView.setAdapter((ListAdapter) new AppointmentListAdapter(context, appointments));
        configureSeeMoreView(appointments);
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onActivated() {
        super.onActivated();
        this.listView.setOnItemClickListener(this);
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity instanceof MainActivity) {
            loadAppointments();
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.home.appointments.AppointmentsViewController$loadAppointments$1, reason: invalid class name */
    /* JADX INFO: compiled from: AppointmentsViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.home.appointments.AppointmentsViewController$loadAppointments$1", f = "AppointmentsViewController.kt", i = {}, l = {101}, m = "invokeSuspend", n = {}, nl = {102}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AppointmentsViewController.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v9 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    Object objLoadAppointments = AppointmentsViewController.this.getAppointmentsVM().loadAppointments(this);
                    this = objLoadAppointments;
                    if (objLoadAppointments == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this = this;
                }
            } catch (Exception e) {
                AppointmentsViewController.this.appDialog.displayError(e, "Failed to get appointments");
            }
            return Unit.INSTANCE;
        }
    }

    private final Job loadAppointments() {
        return BuildersKt__Builders_commonKt.launch$default(this, null, null, new AnonymousClass1(null), 3, null);
    }

    private final void configureSeeMoreView(List<? extends IAppointmentItemViewModel> items) {
        ListAdapter adapter = this.listView.getAdapter();
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.cccis.framework.ui.android.ListDataSource<com.cccis.cccone.views.home.appointments.item.IAppointmentItemViewModel>");
        Object syncRoot = ((ListDataSource) adapter).getSyncRoot();
        Intrinsics.checkNotNullExpressionValue(syncRoot, "getSyncRoot(...)");
        synchronized (syncRoot) {
            if (items.size() <= 3) {
                this.isSeeMoreExpandable = false;
                this.seeMoreView.configureInvisible();
                ((ListDataSource) adapter).updateItems(items);
            } else if (this.restoreExpanded) {
                this.restoreExpanded = false;
                this.isSeeMoreExpandable = true;
                this.isSeeMoreExpanded = true;
                this.seeMoreView.configureVisible();
                this.seeMoreView.expand();
                if (items.size() >= 6) {
                    ((ListDataSource) adapter).updateItems(items.subList(0, 6));
                } else {
                    ((ListDataSource) adapter).updateItems(items);
                }
            } else if (this.isSeeMoreExpanded) {
                this.isSeeMoreExpandable = true;
                this.seeMoreView.configureVisible();
                this.seeMoreView.expand();
                if (items.size() >= 6) {
                    ((ListDataSource) adapter).updateItems(items.subList(0, 6));
                } else {
                    ((ListDataSource) adapter).updateItems(items);
                }
            } else {
                this.isSeeMoreExpandable = true;
                this.seeMoreView.configureVisible();
                ((ListDataSource) adapter).updateItems(items.subList(0, 3));
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.cccis.cccone.views.home.home_main.common.ExpandableCardArrowView.Delegate
    public void onExpandClicked() {
        ListAdapter adapter = this.listView.getAdapter();
        List<IAppointmentItemViewModel> value = getAppointmentsVM().getAppointments().getValue();
        Intrinsics.checkNotNull(value);
        List<IAppointmentItemViewModel> list = value;
        if (this.isSeeMoreExpandable) {
            Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.cccis.framework.ui.android.ListDataSource<com.cccis.cccone.views.home.appointments.item.IAppointmentItemViewModel>");
            Object syncRoot = ((ListDataSource) adapter).getSyncRoot();
            Intrinsics.checkNotNullExpressionValue(syncRoot, "getSyncRoot(...)");
            synchronized (syncRoot) {
                if (this.isSeeMoreExpanded) {
                    ((ListDataSource) adapter).updateItems(list.subList(0, 3));
                    this.seeMoreView.collapse();
                } else {
                    if (list.size() >= 6) {
                        ((ListDataSource) adapter).updateItems(list.subList(0, 6));
                    } else {
                        ((ListDataSource) adapter).updateItems(list);
                    }
                    this.seeMoreView.expand();
                }
                Unit unit = Unit.INSTANCE;
            }
            this.isSeeMoreExpanded = !this.isSeeMoreExpanded;
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
        Object item = this.listView.getAdapter().getItem(position);
        Intrinsics.checkNotNull(item, "null cannot be cast to non-null type com.cccis.cccone.views.home.appointments.item.IAppointmentItemViewModel");
        IAppointmentItemViewModel iAppointmentItemViewModel = (IAppointmentItemViewModel) item;
        if (iAppointmentItemViewModel instanceof AppointmentItemViewModel) {
            AppointmentItemViewModel appointmentItemViewModel = (AppointmentItemViewModel) iAppointmentItemViewModel;
            if (appointmentItemViewModel.getType() == CalendarEventType.EstimatorTime) {
                return;
            }
            if (!appointmentItemViewModel.getCanLaunchWorkfile() || appointmentItemViewModel.getRoId() == null) {
                this.appDialog.displayAlertBar(WorkfileErrorKt.APPOINTMENT_WORKFILE_ERROR_MESSAGE, WorkfileErrorKt.WORKFILE_LAUNCH_ERROR_TITLE);
            } else {
                onAppointmentItemSelected(getAppointmentsVM().getWorkfileSearchResultItem(appointmentItemViewModel, appointmentItemViewModel.getRoId().longValue()));
            }
        }
    }

    private final void onAppointmentItemSelected(WorkFileSearchItemViewModel itemVM) {
        if (itemVM.isSelectable()) {
            this.listView.setOnItemClickListener(null);
            AppointmentsViewControllerKt.launchWorkfile(this, itemVM, new C10691(this));
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.home.appointments.AppointmentsViewController$onAppointmentItemSelected$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppointmentsViewController.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    static final /* synthetic */ class C10691 extends FunctionReferenceImpl implements Function0<Unit> {
        C10691(Object obj) {
            super(0, obj, AppointmentsViewController.class, "onWorkfileLaunchedFromAppointment", "onWorkfileLaunchedFromAppointment()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((AppointmentsViewController) this.receiver).onWorkfileLaunchedFromAppointment();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onWorkfileLaunchedFromAppointment() {
        this.analyticsService.mo11317trackEvent("Workfile", EventNames.EVENT_NAME_WORKFILE_LAUNCHED, OpenWorkfileSource.Appointment.toString());
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onDispose() {
        getAppointmentsVM().getAppointments().removeObservers((LifecycleOwner) this.activity);
        getAppointmentsVM().dispose();
        super.onDispose();
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity instanceof MainActivity) {
            JobKt__JobKt.cancel$default(getCoroutineContext(), (CancellationException) null, 1, (Object) null);
        }
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public void onRestoreInstanceState(Bundle savedInstanceState) throws Exception {
        super.onRestoreInstanceState(savedInstanceState);
        this.restoreExpanded = savedInstanceState != null ? savedInstanceState.getBoolean("appointment_expand_key") : false;
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public void onSaveInstanceState(Bundle outBundle) {
        Intrinsics.checkNotNullParameter(outBundle, "outBundle");
        super.onSaveInstanceState(outBundle);
        outBundle.putBoolean("appointment_expand_key", this.isSeeMoreExpanded);
    }
}
