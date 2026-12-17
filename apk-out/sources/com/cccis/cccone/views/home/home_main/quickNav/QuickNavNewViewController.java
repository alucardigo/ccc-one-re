package com.cccis.cccone.views.home.home_main.quickNav;

import android.app.Activity;
import android.content.DialogInterface;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.ui.NavigationTarget;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.events.LocationChangedCompleted;
import com.cccis.cccone.views.kpi.PermissionsErrorText;
import com.cccis.cccone.views.main.navigation.RootNavigator;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.squareup.otto.Subscribe;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: QuickNavNewViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B7\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0001\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u001e\u001a\u00020\u001fH\u0014J\u0006\u0010 \u001a\u00020\u001fJ\u0010\u0010!\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020#H\u0007J\u0010\u0010&\u001a\u00020\u001f2\u0006\u0010'\u001a\u00020(H\u0016J\u0010\u0010)\u001a\u00020\u001f2\u0006\u0010*\u001a\u00020+H\u0016J\b\u0010,\u001a\u00020\u001fH\u0002J\b\u0010-\u001a\u00020\u001fH\u0002J\b\u0010.\u001a\u00020%H\u0002R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0012\u001a\u00020\u00138\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0018\u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u000e\u0010$\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/cccis/cccone/views/home/home_main/quickNav/QuickNavNewViewController;", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "Landroid/app/Activity;", "Lcom/cccis/cccone/views/home/home_main/quickNav/QuickNavNewView;", "Lcom/cccis/cccone/views/home/home_main/quickNav/QuickNavClickDelegate;", "act", Promotion.ACTION_VIEW, "parentVC", "delegate", "Lcom/cccis/cccone/views/home/home_main/quickNav/DiagnosticQuickNavLaunchDelegate;", "rootNavigator", "Lcom/cccis/cccone/views/main/navigation/RootNavigator;", "<init>", "(Landroid/app/Activity;Lcom/cccis/cccone/views/home/home_main/quickNav/QuickNavNewView;Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;Lcom/cccis/cccone/views/home/home_main/quickNav/DiagnosticQuickNavLaunchDelegate;Lcom/cccis/cccone/views/main/navigation/RootNavigator;)V", "getDelegate", "()Lcom/cccis/cccone/views/home/home_main/quickNav/DiagnosticQuickNavLaunchDelegate;", "getRootNavigator", "()Lcom/cccis/cccone/views/main/navigation/RootNavigator;", "viewModel", "Lcom/cccis/cccone/views/home/home_main/quickNav/QuickNavNewViewModel;", "getViewModel", "()Lcom/cccis/cccone/views/home/home_main/quickNav/QuickNavNewViewModel;", "setViewModel", "(Lcom/cccis/cccone/views/home/home_main/quickNav/QuickNavNewViewModel;)V", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "getAppViewModel", "()Lcom/cccis/cccone/app/AppViewModel;", "setAppViewModel", "(Lcom/cccis/cccone/app/AppViewModel;)V", "run", "", "refreshViewContent", "onLocationChangedCompleted", "event", "Lcom/cccis/cccone/events/LocationChangedCompleted;", "isNavigating", "", "navTo", "navigationTarget", "Lcom/cccis/cccone/app/ui/NavigationTarget;", "onDisabledItemSelection", "errorText", "Lcom/cccis/cccone/views/kpi/PermissionsErrorText;", "onVinScanLaunch", "vinScanPermissionErrorDialog", "userCanVinScan", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class QuickNavNewViewController extends ActivityViewController<Activity, QuickNavNewView> implements QuickNavClickDelegate {
    public static final int $stable = 8;

    @Inject
    public AppViewModel appViewModel;
    private final DiagnosticQuickNavLaunchDelegate delegate;
    private boolean isNavigating;
    private final RootNavigator rootNavigator;

    @Inject
    public QuickNavNewViewModel viewModel;

    /* JADX INFO: compiled from: QuickNavNewViewController.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NavigationTarget.values().length];
            try {
                iArr[NavigationTarget.KPIs.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NavigationTarget.FAST_ID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[NavigationTarget.VIN_SCAN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[NavigationTarget.CARWISE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[NavigationTarget.DIAGNOSTICS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[NavigationTarget.PAY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[NavigationTarget.INVOICES.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[NavigationTarget.EDIT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[NavigationTarget.HELP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final DiagnosticQuickNavLaunchDelegate getDelegate() {
        return this.delegate;
    }

    public final RootNavigator getRootNavigator() {
        return this.rootNavigator;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuickNavNewViewController(Activity act, QuickNavNewView view, ActivityViewController<?, ?> parentVC, DiagnosticQuickNavLaunchDelegate delegate, RootNavigator rootNavigator) {
        super(act, view, parentVC);
        Intrinsics.checkNotNullParameter(act, "act");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parentVC, "parentVC");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(rootNavigator, "rootNavigator");
        this.delegate = delegate;
        this.rootNavigator = rootNavigator;
    }

    public final QuickNavNewViewModel getViewModel() {
        QuickNavNewViewModel quickNavNewViewModel = this.viewModel;
        if (quickNavNewViewModel != null) {
            return quickNavNewViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    public final void setViewModel(QuickNavNewViewModel quickNavNewViewModel) {
        Intrinsics.checkNotNullParameter(quickNavNewViewModel, "<set-?>");
        this.viewModel = quickNavNewViewModel;
    }

    public final AppViewModel getAppViewModel() {
        AppViewModel appViewModel = this.appViewModel;
        if (appViewModel != null) {
            return appViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appViewModel");
        return null;
    }

    public final void setAppViewModel(AppViewModel appViewModel) {
        Intrinsics.checkNotNullParameter(appViewModel, "<set-?>");
        this.appViewModel = appViewModel;
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() {
        getViewModel().configureQuickNavSetting();
    }

    public final void refreshViewContent() {
        QuickNavNewViewModel viewModel = getViewModel();
        TView view = this.view;
        Intrinsics.checkNotNullExpressionValue(view, "view");
        viewModel.configureButtons((QuickNavNewView) view, this);
    }

    @Subscribe
    public final void onLocationChangedCompleted(LocationChangedCompleted event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.isActivated) {
            refreshViewContent();
        }
    }

    @Override // com.cccis.cccone.views.home.home_main.quickNav.QuickNavClickDelegate
    public void navTo(NavigationTarget navigationTarget) {
        Intrinsics.checkNotNullParameter(navigationTarget, "navigationTarget");
        if (this.isNavigating) {
            return;
        }
        this.isNavigating = true;
        switch (WhenMappings.$EnumSwitchMapping$0[navigationTarget.ordinal()]) {
            case 1:
                this.delegate.onLaunchingQuickNav();
                this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_NAME_HOME, EventNames.EVENT_NAME_QUICK_NAV_KPI_SELECTED, "");
                this.rootNavigator.navTo(NavigationTarget.KPIs);
                this.isNavigating = false;
                return;
            case 2:
                this.delegate.onLaunchingQuickNav();
                this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_NAME_HOME, EventNames.EVENT_NAME_FASTID_SELECTED, "");
                this.rootNavigator.navTo(NavigationTarget.FAST_ID);
                this.isNavigating = false;
                return;
            case 3:
                if (userCanVinScan()) {
                    this.delegate.onLaunchingQuickNav();
                    onVinScanLaunch();
                } else {
                    vinScanPermissionErrorDialog();
                }
                this.isNavigating = false;
                return;
            case 4:
                this.delegate.onLaunchingQuickNav();
                this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_NAME_HOME, EventNames.EVENT_NAME_MENU_CARWISE_SELECTED, "");
                this.rootNavigator.navTo(NavigationTarget.CARWISE);
                this.isNavigating = false;
                return;
            case 5:
                this.delegate.onLaunchingQuickNav();
                this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_NAME_HOME, EventNames.EVENT_NAME_MENU_DIAGNOSTICS_SELECTED, "");
                this.rootNavigator.navTo(NavigationTarget.DIAGNOSTICS);
                this.isNavigating = false;
                return;
            case 6:
                this.delegate.onLaunchingQuickNav();
                this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_NAME_HOME, EventNames.EVENT_NAME_MENU_MY_PAY_SELECTED, "");
                this.rootNavigator.navTo(NavigationTarget.PAY);
                this.isNavigating = false;
                return;
            case 7:
                this.delegate.onLaunchingQuickNav();
                this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_NAME_HOME, EventNames.EVENT_NAME_MENU_INVOICES_SELECTED, "");
                this.rootNavigator.navTo(NavigationTarget.INVOICES);
                this.isNavigating = false;
                return;
            case 8:
                this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_NAME_HOME, EventNames.EVENT_NAME_MENU_EDIT_SELECTED, "");
                this.rootNavigator.navTo(NavigationTarget.EDIT);
                this.isNavigating = false;
                return;
            case 9:
                this.delegate.onLaunchingQuickNav();
                this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_NAME_HOME, EventNames.EVENT_NAME_MENU_HELP_SELECTED, "");
                this.rootNavigator.navTo(NavigationTarget.HELP);
                this.isNavigating = false;
                return;
            default:
                this.isNavigating = false;
                throw new IllegalStateException("invalid navigation target " + navigationTarget);
        }
    }

    @Override // com.cccis.cccone.views.home.home_main.quickNav.QuickNavClickDelegate
    public void onDisabledItemSelection(PermissionsErrorText errorText) {
        Intrinsics.checkNotNullParameter(errorText, "errorText");
        if (StringsKt.contains$default((CharSequence) errorText.getMessage(), (CharSequence) "KPI", false, 2, (Object) null)) {
            this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_NAME_HOME, EventNames.EVENT_NAME_QUICK_NAV_KPI_SELECTED, "");
        }
        if (StringsKt.contains$default((CharSequence) errorText.getMessage(), (CharSequence) "Carwise", false, 2, (Object) null)) {
            this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_NAME_HOME, EventNames.EVENT_NAME_MENU_CARWISE_SELECTED, "");
        }
        this.appDialog.displayOkAlert(errorText.getMessage(), errorText.getTitle(), (DialogInterface.OnClickListener) null);
    }

    private final void onVinScanLaunch() {
        this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_NAME_HOME, EventNames.EVENT_NAME_QUICK_NAV_VIN_SCAN_SELECTED, "");
        this.rootNavigator.navTo(NavigationTarget.VIN_SCAN);
    }

    private final void vinScanPermissionErrorDialog() {
        this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_NAME_ERROR, EventNames.EVENT_NAME_TECH_USER_SCAN_SELECTED, "");
        this.appDialog.displayOkAlert("You don't have permission to scan VINs.", "Unable to Scan", (DialogInterface.OnClickListener) null);
    }

    private final boolean userCanVinScan() {
        return !getAppViewModel().isUserTechnician();
    }
}
