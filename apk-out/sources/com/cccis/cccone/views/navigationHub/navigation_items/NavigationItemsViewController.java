package com.cccis.cccone.views.navigationHub.navigation_items;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleOwner;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.NavigationTarget;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.events.LocationChangedCompleted;
import com.cccis.cccone.tools.ApplicationUtil;
import com.cccis.cccone.views.kpi.IKPIPermissionsHelper;
import com.cccis.cccone.views.kpi.PermissionsErrorText;
import com.cccis.cccone.views.main.navigation.RootNavigator;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.logs.ITraceWatcher;
import com.cccis.framework.core.common.objectmodel.Action;
import com.cccis.framework.ui.ErrorTestTapListener;
import com.cccis.framework.ui.android.BaseActivity;
import com.cccis.framework.ui.views.logs.BadgeDrawable;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.squareup.otto.Subscribe;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: NavigationItemsViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 @2\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00012\u00020\u0004:\u0001@B\u001f\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u00101\u001a\u000202H\u0002J\b\u00103\u001a\u000202H\u0002J\b\u00104\u001a\u000202H\u0002J\b\u00105\u001a\u000202H\u0014J\b\u00106\u001a\u000202H\u0014J\u0010\u00107\u001a\u0002022\u0006\u00108\u001a\u000209H\u0007J\u0010\u0010:\u001a\u0002022\u0006\u0010;\u001a\u00020<H\u0016J\u0010\u0010=\u001a\u0002022\u0006\u0010>\u001a\u00020?H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0012R\u0014\u0010\u0019\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0012R\u0014\u0010\u001b\u001a\u00020\u001c8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u001e\u0010\u001f\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001e\u0010%\u001a\u00020&8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001e\u0010+\u001a\u00020,8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100¨\u0006A"}, d2 = {"Lcom/cccis/cccone/views/navigationHub/navigation_items/NavigationItemsViewController;", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "Lcom/cccis/framework/ui/android/BaseActivity;", "Lcom/cccis/cccone/views/navigationHub/navigation_items/NavigationItemsView;", "Lcom/cccis/cccone/views/navigationHub/navigation_items/NavigationItemView$NavigationItemDelegate;", "activity", Promotion.ACTION_VIEW, "rootNavigator", "Lcom/cccis/cccone/views/main/navigation/RootNavigator;", "<init>", "(Lcom/cccis/framework/ui/android/BaseActivity;Lcom/cccis/cccone/views/navigationHub/navigation_items/NavigationItemsView;Lcom/cccis/cccone/views/main/navigation/RootNavigator;)V", "buildVersionView", "Landroid/widget/TextView;", "getBuildVersionView", "()Landroid/widget/TextView;", "settingsView", "Lcom/cccis/cccone/views/navigationHub/navigation_items/NavigationItemView;", "getSettingsView", "()Lcom/cccis/cccone/views/navigationHub/navigation_items/NavigationItemView;", "feedbackView", "getFeedbackView", "legalView", "getLegalView", "logoutView", "getLogoutView", "errorLogItemView", "getErrorLogItemView", "errorLogDivider", "Landroid/view/View;", "getErrorLogDivider", "()Landroid/view/View;", "viewModel", "Lcom/cccis/cccone/views/navigationHub/navigation_items/NavigationItemsViewModel;", "getViewModel", "()Lcom/cccis/cccone/views/navigationHub/navigation_items/NavigationItemsViewModel;", "setViewModel", "(Lcom/cccis/cccone/views/navigationHub/navigation_items/NavigationItemsViewModel;)V", "kpiPermissionsHelper", "Lcom/cccis/cccone/views/kpi/IKPIPermissionsHelper;", "getKpiPermissionsHelper", "()Lcom/cccis/cccone/views/kpi/IKPIPermissionsHelper;", "setKpiPermissionsHelper", "(Lcom/cccis/cccone/views/kpi/IKPIPermissionsHelper;)V", "traceWatcher", "Lcom/cccis/framework/core/common/logs/ITraceWatcher;", "getTraceWatcher", "()Lcom/cccis/framework/core/common/logs/ITraceWatcher;", "setTraceWatcher", "(Lcom/cccis/framework/core/common/logs/ITraceWatcher;)V", "configureButtons", "", "configureErrorLogButton", "configureBuildVersionView", "run", "onActivated", "onLocationChangedCompleted", "event", "Lcom/cccis/cccone/events/LocationChangedCompleted;", "onNavItemClicked", TypedValues.AttributesType.S_TARGET, "Lcom/cccis/cccone/app/ui/NavigationTarget;", "onDisabledItemSelection", "errorText", "Lcom/cccis/cccone/views/kpi/PermissionsErrorText;", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NavigationItemsViewController extends ActivityViewController<BaseActivity, NavigationItemsView> implements NavigationItemView.NavigationItemDelegate {
    public static final String TestErrorMessage = "Test error triggered";
    public static final String TestErrorType = "TestError";

    @Inject
    public IKPIPermissionsHelper kpiPermissionsHelper;
    private final RootNavigator rootNavigator;

    @Inject
    public ITraceWatcher traceWatcher;

    @Inject
    public NavigationItemsViewModel viewModel;
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigationItemsViewController(BaseActivity activity, NavigationItemsView view, RootNavigator rootNavigator) {
        super(activity, view);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(rootNavigator, "rootNavigator");
        this.rootNavigator = rootNavigator;
    }

    private final TextView getBuildVersionView() {
        TView tview = this.view;
        Intrinsics.checkNotNull(tview);
        return ((NavigationItemsView) tview).getBuildVersionView();
    }

    private final NavigationItemView getSettingsView() {
        TView tview = this.view;
        Intrinsics.checkNotNull(tview);
        return ((NavigationItemsView) tview).getSettingsItemView();
    }

    private final NavigationItemView getFeedbackView() {
        TView tview = this.view;
        Intrinsics.checkNotNull(tview);
        return ((NavigationItemsView) tview).getFeedbackItemView();
    }

    private final NavigationItemView getLegalView() {
        TView tview = this.view;
        Intrinsics.checkNotNull(tview);
        return ((NavigationItemsView) tview).getLegalItemView();
    }

    private final NavigationItemView getLogoutView() {
        TView tview = this.view;
        Intrinsics.checkNotNull(tview);
        return ((NavigationItemsView) tview).getLogoutItemView();
    }

    private final NavigationItemView getErrorLogItemView() {
        TView tview = this.view;
        Intrinsics.checkNotNull(tview);
        return ((NavigationItemsView) tview).getErrorLogItemView();
    }

    private final View getErrorLogDivider() {
        TView tview = this.view;
        Intrinsics.checkNotNull(tview);
        return ((NavigationItemsView) tview).getErrorLogDivider();
    }

    public final NavigationItemsViewModel getViewModel() {
        NavigationItemsViewModel navigationItemsViewModel = this.viewModel;
        if (navigationItemsViewModel != null) {
            return navigationItemsViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    public final void setViewModel(NavigationItemsViewModel navigationItemsViewModel) {
        Intrinsics.checkNotNullParameter(navigationItemsViewModel, "<set-?>");
        this.viewModel = navigationItemsViewModel;
    }

    public final IKPIPermissionsHelper getKpiPermissionsHelper() {
        IKPIPermissionsHelper iKPIPermissionsHelper = this.kpiPermissionsHelper;
        if (iKPIPermissionsHelper != null) {
            return iKPIPermissionsHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("kpiPermissionsHelper");
        return null;
    }

    public final void setKpiPermissionsHelper(IKPIPermissionsHelper iKPIPermissionsHelper) {
        Intrinsics.checkNotNullParameter(iKPIPermissionsHelper, "<set-?>");
        this.kpiPermissionsHelper = iKPIPermissionsHelper;
    }

    public final ITraceWatcher getTraceWatcher() {
        ITraceWatcher iTraceWatcher = this.traceWatcher;
        if (iTraceWatcher != null) {
            return iTraceWatcher;
        }
        Intrinsics.throwUninitializedPropertyAccessException("traceWatcher");
        return null;
    }

    public final void setTraceWatcher(ITraceWatcher iTraceWatcher) {
        Intrinsics.checkNotNullParameter(iTraceWatcher, "<set-?>");
        this.traceWatcher = iTraceWatcher;
    }

    private final void configureButtons() {
        getSettingsView().getContent().setBackgroundColor(ContextCompat.getColor(this.activity, R.color.primaryBg));
        NavigationItemsViewController navigationItemsViewController = this;
        getSettingsView().injectFields(EventNames.Categories.EVENT_CATEGORY_NAME_SETTINGS, com.cccis.framework.ui.R.drawable.ic_settings, false, NavigationTarget.SETTINGS, navigationItemsViewController);
        getFeedbackView().getContent().setBackgroundColor(ContextCompat.getColor(this.activity, R.color.primaryBg));
        getFeedbackView().injectFields("Submit Feedback", com.cccis.framework.ui.R.drawable.ic_feedback, false, NavigationTarget.FEEDBACK, navigationItemsViewController);
        getLegalView().getContent().setBackgroundColor(ContextCompat.getColor(this.activity, R.color.primaryBg));
        getLegalView().injectFields("Legal", com.cccis.framework.ui.R.drawable.ic_copyright, false, NavigationTarget.LEGAL, navigationItemsViewController);
        getLogoutView().getContent().setBackgroundColor(ContextCompat.getColor(this.activity, R.color.primaryBg));
        getLogoutView().injectFields("Log Out", com.cccis.framework.ui.R.drawable.ic_logout, false, NavigationTarget.LOGOUT, navigationItemsViewController);
    }

    private final void configureErrorLogButton() {
        Resources resources = this.context.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        final BadgeDrawable badgeDrawable = new BadgeDrawable(resources, "0", null, 4, null);
        getTraceWatcher().getErrorCount().observe((LifecycleOwner) this.activity, new NavigationItemsViewController$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.cccis.cccone.views.navigationHub.navigation_items.NavigationItemsViewController$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NavigationItemsViewController.configureErrorLogButton$lambda$0(badgeDrawable, (Integer) obj);
            }
        }));
        getErrorLogItemView().getContent().setBackgroundColor(ContextCompat.getColor(this.activity, R.color.primaryBg));
        getErrorLogItemView().injectFields("Error Log", 0, false, NavigationTarget.ERROR_LOG, this);
        getErrorLogItemView().getNavItemIcon().setImageDrawable(badgeDrawable);
        getErrorLogItemView().setVisibility(0);
        getErrorLogDivider().setVisibility(0);
    }

    static final Unit configureErrorLogButton$lambda$0(BadgeDrawable badgeDrawable, Integer num) {
        badgeDrawable.setText(StringsKt.padStart(String.valueOf(num), 2, '0'));
        return Unit.INSTANCE;
    }

    private final void configureBuildVersionView() {
        getBuildVersionView().setText(ApplicationUtil.getBuildString());
        TextView buildVersionView = getBuildVersionView();
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        buildVersionView.setOnClickListener(new ErrorTestTapListener(context, false, 10, new Action() { // from class: com.cccis.cccone.views.navigationHub.navigation_items.NavigationItemsViewController$$ExternalSyntheticLambda1
            @Override // com.cccis.framework.core.common.objectmodel.Action
            public final void invoke() {
                NavigationItemsViewController.configureBuildVersionView$lambda$0(this.f$0);
            }
        }, 20, new Action() { // from class: com.cccis.cccone.views.navigationHub.navigation_items.NavigationItemsViewController$$ExternalSyntheticLambda2
            @Override // com.cccis.framework.core.common.objectmodel.Action
            public final void invoke() {
                NavigationItemsViewController.configureBuildVersionView$lambda$1();
            }
        }));
    }

    static final void configureBuildVersionView$lambda$0(NavigationItemsViewController navigationItemsViewController) {
        Tracer.traceError(new RuntimeException(TestErrorType), TestErrorMessage, new Object[0]);
        navigationItemsViewController.analyticsService.mo11317trackEvent(TestErrorType, TestErrorType, TestErrorMessage);
    }

    static final void configureBuildVersionView$lambda$1() {
        throw new RuntimeException("TestCrash");
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() throws Exception {
        configureButtons();
        configureBuildVersionView();
        TView tview = this.view;
        Intrinsics.checkNotNull(tview);
        Context activity = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity, "activity");
        ((NavigationItemsView) tview).setAdapter(new NavigationItemsAdapter(activity, getViewModel().getItems(), this, getKpiPermissionsHelper()));
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onActivated() {
        super.onActivated();
        TView tview = this.view;
        Intrinsics.checkNotNull(tview);
        Context activity = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity, "activity");
        ((NavigationItemsView) tview).setAdapter(new NavigationItemsAdapter(activity, getViewModel().getItems(), this, getKpiPermissionsHelper()));
    }

    @Subscribe
    public final void onLocationChangedCompleted(LocationChangedCompleted event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.isActivated) {
            TView tview = this.view;
            Intrinsics.checkNotNull(tview);
            Context activity = this.activity;
            Intrinsics.checkNotNullExpressionValue(activity, "activity");
            ((NavigationItemsView) tview).setAdapter(new NavigationItemsAdapter(activity, getViewModel().getItems(), this, getKpiPermissionsHelper()));
        }
    }

    @Override // com.cccis.cccone.views.navigationHub.navigation_items.NavigationItemView.NavigationItemDelegate
    public void onNavItemClicked(NavigationTarget target) {
        Intrinsics.checkNotNullParameter(target, "target");
        this.rootNavigator.navTo(target);
        IAnalyticsService iAnalyticsService = this.analyticsService;
        String analyticsEventName = target.toAnalyticsEventName();
        Intrinsics.checkNotNullExpressionValue(analyticsEventName, "toAnalyticsEventName(...)");
        iAnalyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_NAME_MENU, analyticsEventName, "");
    }

    @Override // com.cccis.cccone.views.navigationHub.navigation_items.NavigationItemView.NavigationItemDelegate
    public void onDisabledItemSelection(PermissionsErrorText errorText) {
        Intrinsics.checkNotNullParameter(errorText, "errorText");
        this.appDialog.displayOkAlert(errorText.getMessage(), errorText.getTitle(), (DialogInterface.OnClickListener) null);
    }
}
