package com.cccis.cccone.views.home;

import android.app.Activity;
import android.content.res.AssetManager;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.TranslateAnimation;
import android.widget.EditText;
import android.widget.LinearLayout;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.cccis.cccone.R;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.beamer.BeamerAnnouncementsViewController;
import com.cccis.cccone.app.beamer.BeamerFeedViewModel;
import com.cccis.cccone.app.extensions.CoroutineScope_ReauthKt;
import com.cccis.cccone.app.preferences.IRFSharedPreferences;
import com.cccis.cccone.app.ui.edgeToEdge.EdgeToEdgeUtil;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.constants.ScreenNames;
import com.cccis.cccone.events.HideWorkfileSearchEvent;
import com.cccis.cccone.events.LocationChangedCompleted;
import com.cccis.cccone.services.location.LocationBasedDataUpdatedEvent;
import com.cccis.cccone.services.workfile.events.NewWorkfileCreatedEvent;
import com.cccis.cccone.services.workfile.events.WorkfileSearchResultUpdatedEvent;
import com.cccis.cccone.views.AuthenticatedViewControllerComponent;
import com.cccis.cccone.views.feedback.FeedbackExtensionsKt;
import com.cccis.cccone.views.home.home_main.quickNav.DiagnosticQuickNavLaunchDelegate;
import com.cccis.cccone.views.home.home_main.quickNav.QuickNavNewViewController;
import com.cccis.cccone.views.home.home_main.quickSearch.QuickSearchViewModel;
import com.cccis.cccone.views.home.viewModels.HomeViewModel;
import com.cccis.cccone.views.home.viewModels.HomeViewModelDelegate;
import com.cccis.cccone.views.home.viewModels.TileViewModel;
import com.cccis.cccone.views.home.workfileSearch.WorkfileSearchViewController;
import com.cccis.cccone.views.home.workfileSearch.viewModels.WorkfileSearchViewModel;
import com.cccis.cccone.views.main.MainActivity;
import com.cccis.cccone.views.main.MainLayoutViewController;
import com.cccis.cccone.views.main.navigation.RootNavigator;
import com.cccis.cccone.views.workFile.WorkfileDismissed;
import com.cccis.cccone.views.workFile.WorkfileLaunchedEvent;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import com.cccis.framework.core.android.tools.ViewUtil;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.dependencyInjection.IDaggerComponent;
import com.cccis.framework.core.common.dependencyInjection.IInjector;
import com.cccis.framework.core.common.tools.DateExtensionsKt;
import com.cccis.framework.core.common.tools.ExceptionUtilExtensions;
import com.cccis.framework.ui.android.BaseActivity;
import com.cccis.framework.ui.android.INavigationController;
import com.cccis.framework.ui.android.IViewController;
import com.cccis.framework.ui.android.UINavigator;
import com.cccis.framework.ui.widget.IDrawerController;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.squareup.otto.Bus;
import com.squareup.otto.Subscribe;
import external.sdk.pendo.io.mozilla.javascript.Token;
import java.lang.ref.WeakReference;
import java.util.Date;
import java.util.Iterator;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.threeten.bp.Duration;
import org.threeten.bp.LocalDateTime;

/* JADX INFO: compiled from: HomeViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0094\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n2\u00020\u000bB?\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u000e\u0010\u0012\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0001\u0012\u0006\u0010\u0013\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010X\u001a\u00020Y2\u0006\u0010Z\u001a\u00020[2\b\u0010\\\u001a\u0004\u0018\u00010]H\u0016J\u0014\u0010^\u001a\u0004\u0018\u00010]2\b\u0010_\u001a\u0004\u0018\u00010]H\u0016J\b\u0010`\u001a\u00020YH\u0014J\b\u0010a\u001a\u00020YH\u0002J\b\u0010b\u001a\u00020YH\u0002J\b\u0010c\u001a\u00020RH\u0002J\b\u0010d\u001a\u00020YH\u0002J\b\u0010e\u001a\u00020YH\u0014J\u0006\u0010f\u001a\u00020YJ\u0010\u0010g\u001a\u00020Y2\u0006\u0010\f\u001a\u00020hH\u0016J\b\u0010i\u001a\u00020YH\u0016J\b\u0010j\u001a\u00020YH\u0016J\u0010\u0010k\u001a\u00020Y2\u0006\u0010l\u001a\u00020mH\u0007J\b\u0010n\u001a\u00020YH\u0016J\b\u0010q\u001a\u00020YH\u0014J\u0010\u0010r\u001a\u00020Y2\u0006\u0010l\u001a\u00020sH\u0007J\u0010\u0010t\u001a\u00020Y2\u0006\u0010u\u001a\u00020vH\u0016J\u0012\u0010w\u001a\u00020Y2\b\u0010x\u001a\u0004\u0018\u00010vH\u0016J\b\u0010y\u001a\u00020YH\u0014J\u0010\u0010z\u001a\u00020Y2\u0006\u0010l\u001a\u00020{H\u0007J\u0010\u0010|\u001a\u00020Y2\u0006\u0010l\u001a\u00020}H\u0007J\b\u0010~\u001a\u00020YH\u0016J\u0012\u0010\u007f\u001a\u00020Y2\b\u0010\u0080\u0001\u001a\u00030\u0081\u0001H\u0002J\t\u0010\u0082\u0001\u001a\u00020YH\u0002J\u0014\u0010\u0083\u0001\u001a\u00020Y2\t\b\u0002\u0010\u0084\u0001\u001a\u00020TH\u0002J\t\u0010\u0085\u0001\u001a\u00020YH\u0002J\t\u0010\u0086\u0001\u001a\u00020YH\u0002J\u0012\u0010\u0087\u0001\u001a\u00020Y2\u0007\u0010\u0088\u0001\u001a\u00020TH\u0016J\t\u0010\u0089\u0001\u001a\u00020YH\u0016J\t\u0010\u008a\u0001\u001a\u00020YH\u0016J\u0013\u0010\u008b\u0001\u001a\u00020Y2\b\u0010\u0080\u0001\u001a\u00030\u0081\u0001H\u0016J\t\u0010\u008c\u0001\u001a\u00020YH\u0016J\u001d\u0010\u008d\u0001\u001a\u00020Y2\b\u0010\u008e\u0001\u001a\u00030\u008f\u00012\b\u0010\u0090\u0001\u001a\u00030\u0091\u0001H\u0016J\u0013\u0010\u0092\u0001\u001a\u00020Y2\b\u0010\u008e\u0001\u001a\u00030\u008f\u0001H\u0016J\u0013\u0010\u0093\u0001\u001a\u00020Y2\b\u0010\u008e\u0001\u001a\u00030\u008f\u0001H\u0016J\u0013\u0010\u0094\u0001\u001a\u00020Y2\b\u0010\u0095\u0001\u001a\u00030\u0096\u0001H\u0016R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\u00020\u0014X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001e\u0010\u0019\u001a\u00020\u001a8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001e\u0010\u001f\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001e\u0010%\u001a\u00020&8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001e\u0010+\u001a\u00020,8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001e\u00101\u001a\u0002028\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001e\u00107\u001a\u0002088\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001e\u0010=\u001a\u00020>8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u001e\u0010C\u001a\u00020D8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\u001e\u0010I\u001a\u00020J8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\u0010\u0010O\u001a\u0004\u0018\u00010PX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020RX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020TX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010U\u001a\n\u0012\u0004\u0012\u00020W\u0018\u00010VX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010o\u001a\u0004\u0018\u00010pX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0097\u0001"}, d2 = {"Lcom/cccis/cccone/views/home/HomeViewController;", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "Lcom/cccis/framework/ui/android/BaseActivity;", "Lcom/cccis/cccone/views/home/HomeView;", "Lcom/cccis/cccone/views/home/viewModels/HomeViewModelDelegate;", "Lcom/cccis/cccone/views/home/ActionBarViewController$Delegate;", "Lcom/cccis/cccone/views/home/home_main/quickNav/DiagnosticQuickNavLaunchDelegate;", "Landroidx/drawerlayout/widget/DrawerLayout$DrawerListener;", "Lorg/koin/core/component/KoinComponent;", "Lkotlinx/coroutines/CoroutineScope;", "Lcom/cccis/cccone/views/home/ActionBarViewController$AnalyticsDelegate;", "Lcom/cccis/cccone/views/home/ActionBarActionsDelegate;", "activity", Promotion.ACTION_VIEW, "navigator", "Lcom/cccis/framework/ui/android/INavigationController;", "rootNavigator", "Lcom/cccis/cccone/views/main/navigation/RootNavigator;", "parent", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "<init>", "(Lcom/cccis/framework/ui/android/BaseActivity;Lcom/cccis/cccone/views/home/HomeView;Lcom/cccis/framework/ui/android/INavigationController;Lcom/cccis/cccone/views/main/navigation/RootNavigator;Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;Lkotlin/coroutines/CoroutineContext;)V", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "viewModel", "Lcom/cccis/cccone/views/home/viewModels/HomeViewModel;", "getViewModel", "()Lcom/cccis/cccone/views/home/viewModels/HomeViewModel;", "setViewModel", "(Lcom/cccis/cccone/views/home/viewModels/HomeViewModel;)V", "beamerFeedVM", "Lcom/cccis/cccone/app/beamer/BeamerFeedViewModel;", "getBeamerFeedVM", "()Lcom/cccis/cccone/app/beamer/BeamerFeedViewModel;", "setBeamerFeedVM", "(Lcom/cccis/cccone/app/beamer/BeamerFeedViewModel;)V", "tileViewControllerFactory", "Lcom/cccis/cccone/views/home/TileViewControllerFactory;", "getTileViewControllerFactory", "()Lcom/cccis/cccone/views/home/TileViewControllerFactory;", "setTileViewControllerFactory", "(Lcom/cccis/cccone/views/home/TileViewControllerFactory;)V", "uiNavigator", "Lcom/cccis/framework/ui/android/UINavigator;", "getUiNavigator", "()Lcom/cccis/framework/ui/android/UINavigator;", "setUiNavigator", "(Lcom/cccis/framework/ui/android/UINavigator;)V", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "getAppViewModel", "()Lcom/cccis/cccone/app/AppViewModel;", "setAppViewModel", "(Lcom/cccis/cccone/app/AppViewModel;)V", "userSettingsService", "Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "getUserSettingsService", "()Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "setUserSettingsService", "(Lcom/cccis/framework/core/android/configuration/UserSettingsService;)V", "searchViewModel", "Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkfileSearchViewModel;", "getSearchViewModel", "()Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkfileSearchViewModel;", "setSearchViewModel", "(Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkfileSearchViewModel;)V", "sharedPref", "Lcom/cccis/cccone/app/preferences/IRFSharedPreferences;", "getSharedPref", "()Lcom/cccis/cccone/app/preferences/IRFSharedPreferences;", "setSharedPref", "(Lcom/cccis/cccone/app/preferences/IRFSharedPreferences;)V", "assetManager", "Landroid/content/res/AssetManager;", "getAssetManager", "()Landroid/content/res/AssetManager;", "setAssetManager", "(Landroid/content/res/AssetManager;)V", "workFileSearchViewController", "Lcom/cccis/cccone/views/home/workfileSearch/WorkfileSearchViewController;", "actionBarViewController", "Lcom/cccis/cccone/views/home/ActionBarViewController;", "isLaunchingQuickNav", "", "quickNavViewController", "Ljava/lang/ref/WeakReference;", "Lcom/cccis/cccone/views/home/home_main/quickNav/QuickNavNewViewController;", "inject", "", "instance", "", "component", "Lcom/cccis/framework/core/common/dependencyInjection/IDaggerComponent;", "createComponent", "parentComponent", "run", "retryRefreshContentAsync", "setupStatusBar", "createActionBarViewController", "createTiles", "onActivated", "refreshQuickNavView", "onActivityResumed", "Landroid/app/Activity;", "viewAnnouncements", "showAnnouncementsError", "onWorkfileLaunched", "event", "Lcom/cccis/cccone/views/workFile/WorkfileLaunchedEvent;", "trackHelpSelected", "viewAppearedTime", "Ljava/util/Date;", "onViewFinishedLayout", "onWorkfileClosed", "Lcom/cccis/cccone/views/workFile/WorkfileDismissed;", "onSaveInstanceState", "outBundle", "Landroid/os/Bundle;", "onRestoreInstanceState", "savedInstanceState", "onDispose", "onLocationBasedDataUpdated", "Lcom/cccis/cccone/services/location/LocationBasedDataUpdatedEvent;", "onWorkfileSearchResultsUpdated", "Lcom/cccis/cccone/services/workfile/events/WorkfileSearchResultUpdatedEvent;", "onSearchTextChanged", "onSearchChangedByQuickSearch", "text", "", "updateQuickSearchUI", "displayWorkfileSearch", "showKeyboardAndFocusText", "hideWorkfileSearch", "animateSearchBarToTop", "onSearchTextFocusChanged", "hasFocus", "onSearchTextTap", "onHamburgerButtonClicked", "updateSearchText", "onLaunchingQuickNav", "onDrawerSlide", "drawerView", "Landroid/view/View;", "slideOffset", "", "onDrawerOpened", "onDrawerClosed", "onDrawerStateChanged", "newState", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class HomeViewController extends ActivityViewController<BaseActivity, HomeView> implements HomeViewModelDelegate, ActionBarViewController.Delegate, DiagnosticQuickNavLaunchDelegate, DrawerLayout.DrawerListener, KoinComponent, CoroutineScope, ActionBarViewController.AnalyticsDelegate, ActionBarActionsDelegate {
    public static final int $stable = 8;
    private ActionBarViewController actionBarViewController;

    @Inject
    public AppViewModel appViewModel;

    @Inject
    public AssetManager assetManager;

    @Inject
    public BeamerFeedViewModel beamerFeedVM;
    private final CoroutineContext coroutineContext;
    private volatile boolean isLaunchingQuickNav;
    private WeakReference<QuickNavNewViewController> quickNavViewController;
    private final RootNavigator rootNavigator;

    @Inject
    public WorkfileSearchViewModel searchViewModel;

    @Inject
    public IRFSharedPreferences sharedPref;

    @Inject
    public TileViewControllerFactory tileViewControllerFactory;

    @Inject
    public UINavigator uiNavigator;

    @Inject
    public UserSettingsService userSettingsService;
    private Date viewAppearedTime;

    @Inject
    public HomeViewModel viewModel;
    private WorkfileSearchViewController workFileSearchViewController;

    @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
    public void onDrawerOpened(View drawerView) {
        Intrinsics.checkNotNullParameter(drawerView, "drawerView");
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
    public void onDrawerSlide(View drawerView, float slideOffset) {
        Intrinsics.checkNotNullParameter(drawerView, "drawerView");
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
    public void onDrawerStateChanged(int newState) {
    }

    @Override // org.koin.core.component.KoinComponent
    public /* bridge */ Koin getKoin() {
        return super.getKoin();
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeViewController(BaseActivity activity, HomeView view, INavigationController navigator, RootNavigator rootNavigator, ActivityViewController<?, ?> parent, CoroutineContext coroutineContext) {
        super(activity, view, navigator, parent);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(rootNavigator, "rootNavigator");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        this.rootNavigator = rootNavigator;
        this.coroutineContext = coroutineContext;
    }

    public final HomeViewModel getViewModel() {
        HomeViewModel homeViewModel = this.viewModel;
        if (homeViewModel != null) {
            return homeViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    public final void setViewModel(HomeViewModel homeViewModel) {
        Intrinsics.checkNotNullParameter(homeViewModel, "<set-?>");
        this.viewModel = homeViewModel;
    }

    public final BeamerFeedViewModel getBeamerFeedVM() {
        BeamerFeedViewModel beamerFeedViewModel = this.beamerFeedVM;
        if (beamerFeedViewModel != null) {
            return beamerFeedViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("beamerFeedVM");
        return null;
    }

    public final void setBeamerFeedVM(BeamerFeedViewModel beamerFeedViewModel) {
        Intrinsics.checkNotNullParameter(beamerFeedViewModel, "<set-?>");
        this.beamerFeedVM = beamerFeedViewModel;
    }

    public final TileViewControllerFactory getTileViewControllerFactory() {
        TileViewControllerFactory tileViewControllerFactory = this.tileViewControllerFactory;
        if (tileViewControllerFactory != null) {
            return tileViewControllerFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tileViewControllerFactory");
        return null;
    }

    public final void setTileViewControllerFactory(TileViewControllerFactory tileViewControllerFactory) {
        Intrinsics.checkNotNullParameter(tileViewControllerFactory, "<set-?>");
        this.tileViewControllerFactory = tileViewControllerFactory;
    }

    public final UINavigator getUiNavigator() {
        UINavigator uINavigator = this.uiNavigator;
        if (uINavigator != null) {
            return uINavigator;
        }
        Intrinsics.throwUninitializedPropertyAccessException("uiNavigator");
        return null;
    }

    public final void setUiNavigator(UINavigator uINavigator) {
        Intrinsics.checkNotNullParameter(uINavigator, "<set-?>");
        this.uiNavigator = uINavigator;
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

    public final UserSettingsService getUserSettingsService() {
        UserSettingsService userSettingsService = this.userSettingsService;
        if (userSettingsService != null) {
            return userSettingsService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("userSettingsService");
        return null;
    }

    public final void setUserSettingsService(UserSettingsService userSettingsService) {
        Intrinsics.checkNotNullParameter(userSettingsService, "<set-?>");
        this.userSettingsService = userSettingsService;
    }

    public final WorkfileSearchViewModel getSearchViewModel() {
        WorkfileSearchViewModel workfileSearchViewModel = this.searchViewModel;
        if (workfileSearchViewModel != null) {
            return workfileSearchViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("searchViewModel");
        return null;
    }

    public final void setSearchViewModel(WorkfileSearchViewModel workfileSearchViewModel) {
        Intrinsics.checkNotNullParameter(workfileSearchViewModel, "<set-?>");
        this.searchViewModel = workfileSearchViewModel;
    }

    public final IRFSharedPreferences getSharedPref() {
        IRFSharedPreferences iRFSharedPreferences = this.sharedPref;
        if (iRFSharedPreferences != null) {
            return iRFSharedPreferences;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sharedPref");
        return null;
    }

    public final void setSharedPref(IRFSharedPreferences iRFSharedPreferences) {
        Intrinsics.checkNotNullParameter(iRFSharedPreferences, "<set-?>");
        this.sharedPref = iRFSharedPreferences;
    }

    public final AssetManager getAssetManager() {
        AssetManager assetManager = this.assetManager;
        if (assetManager != null) {
            return assetManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("assetManager");
        return null;
    }

    public final void setAssetManager(AssetManager assetManager) {
        Intrinsics.checkNotNullParameter(assetManager, "<set-?>");
        this.assetManager = assetManager;
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.core.common.dependencyInjection.IInjector
    public void inject(Object instance, IDaggerComponent component) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        super.inject(instance, component);
        if (component instanceof HomeComponent) {
            HomeComponent.INSTANCE.inject(instance, (HomeComponent) component);
        }
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.core.common.dependencyInjection.IInjector
    public IDaggerComponent createComponent(IDaggerComponent parentComponent) {
        if (parentComponent instanceof AuthenticatedViewControllerComponent) {
            return ((AuthenticatedViewControllerComponent) parentComponent).getHomeComponentFactory().create(this);
        }
        return super.createComponent(parentComponent);
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() {
        setupStatusBar();
        setScreenName(ScreenNames.SCREEN_NAME_HOME);
        getViewModel().setDelegate(this);
        createTiles();
        this.actionBarViewController = createActionBarViewController();
        ((HomeView) this.view).getActionBarView().getHomeActionBarSearch().setHint(getViewModel().searchPlaceHolderText);
        ((HomeView) this.view).getSwipeRefreshLayout().setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: com.cccis.cccone.views.home.HomeViewController$$ExternalSyntheticLambda2
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                HomeViewController.run$lambda$0(this.f$0);
            }
        });
        IDrawerController drawerNavigator = getDrawerNavigator();
        if (drawerNavigator != null) {
            drawerNavigator.addDrawerListener(this);
        }
    }

    static final void run$lambda$0(HomeViewController homeViewController) {
        homeViewController.getViewModel().setReauthed(false);
        Bus eventBus = homeViewController.eventBus;
        Intrinsics.checkNotNullExpressionValue(eventBus, "eventBus");
        CoroutineScope_ReauthKt.launchWithRetryOnReauth(homeViewController, eventBus, new HomeViewController$run$1$1(homeViewController, null), new HomeViewController$run$1$2(homeViewController, null));
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.home.HomeViewController$retryRefreshContentAsync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HomeViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.home.HomeViewController$retryRefreshContentAsync$1", f = "HomeViewController.kt", i = {}, l = {157}, m = "invokeSuspend", n = {}, nl = {Token.COMMENT}, s = {}, v = 2)
    static final class C10671 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C10671(Continuation<? super C10671> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HomeViewController.this.new C10671(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C10671) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (HomeViewController.this.getViewModel().refreshContentAsync(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            } catch (Throwable th) {
                try {
                    if (!ExceptionUtilExtensions.INSTANCE.isCancellationError(th)) {
                        HomeViewController.this.appDialog.displayError(th, "Failed to refresh search results.");
                    } else {
                        Tracer.traceWarning("retryRefreshContentAsync was cancelled.  " + th.getLocalizedMessage(), new Object[0]);
                        return Unit.INSTANCE;
                    }
                } finally {
                    ((HomeView) HomeViewController.this.view).getSwipeRefreshLayout().setRefreshing(false);
                    HomeViewController.this.getViewModel().setReauthed(false);
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void retryRefreshContentAsync() {
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new C10671(null), 3, null);
    }

    private final void setupStatusBar() {
        int i = this.workFileSearchViewController != null ? R.color.grey68 : R.color.primaryBlue;
        EdgeToEdgeUtil edgeToEdgeUtil = EdgeToEdgeUtil.INSTANCE;
        Activity activity = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity, "activity");
        edgeToEdgeUtil.configureSystemBarsColor(activity, i, true);
    }

    private final ActionBarViewController createActionBarViewController() {
        ((ComposeView) ((HomeView) this.view).findViewById(R.id.compose_action_bar)).setContent(ComposableLambdaKt.composableLambdaInstance(-838089366, true, new Function2() { // from class: com.cccis.cccone.views.home.HomeViewController$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return HomeViewController.createActionBarViewController$lambda$0(this.f$0, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
        TActivity activity = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity, "activity");
        ActionBarViewController actionBarViewController = new ActionBarViewController(activity, ((HomeView) this.view).getActionBarView(), this);
        actionBarViewController.setDelegate(this);
        actionBarViewController.execute(this.savedInstanceState);
        addViewController(actionBarViewController);
        return actionBarViewController;
    }

    static final Unit createActionBarViewController$lambda$0(HomeViewController homeViewController, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C179@7841L138:HomeViewController.kt#14h98k");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-838089366, i, -1, "com.cccis.cccone.views.home.HomeViewController.createActionBarViewController.<anonymous> (HomeViewController.kt:179)");
            }
            ActionBarComposeViewKt.ActionBarComposeView(homeViewController.rootNavigator, homeViewController, homeViewController, homeViewController.getBeamerFeedVM(), homeViewController, composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [android.view.View] */
    private final void createTiles() {
        ((HomeView) this.view).getScrollContentView().removeAllViews();
        Iterator<TileViewModel> it = getViewModel().getTiles().iterator();
        while (it.hasNext()) {
            ActivityViewController<?, ?> activityViewControllerCreateViewController = getTileViewControllerFactory().createViewController(it.next(), this, this.rootNavigator);
            if (activityViewControllerCreateViewController.execute(this.savedInstanceState)) {
                addViewController(activityViewControllerCreateViewController);
                ((HomeView) this.view).getScrollContentView().addView(activityViewControllerCreateViewController.getView());
                if (activityViewControllerCreateViewController instanceof QuickNavNewViewController) {
                    this.quickNavViewController = new WeakReference<>(activityViewControllerCreateViewController);
                }
            }
        }
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onActivated() {
        super.onActivated();
        ((HomeView) this.view).setVisibility(0);
        setupStatusBar();
        refreshQuickNavView();
        this.isLaunchingQuickNav = false;
    }

    public final void refreshQuickNavView() {
        QuickNavNewViewController quickNavNewViewController;
        WeakReference<QuickNavNewViewController> weakReference = this.quickNavViewController;
        if (weakReference == null || (quickNavNewViewController = weakReference.get()) == null) {
            return;
        }
        quickNavNewViewController.refreshViewContent();
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity instanceof MainActivity) {
            this.isLaunchingQuickNav = false;
            IViewController iViewController = this.parentViewController;
            MainLayoutViewController mainLayoutViewController = iViewController instanceof MainLayoutViewController ? (MainLayoutViewController) iViewController : null;
            if (mainLayoutViewController != null && mainLayoutViewController.isActiveAsCenter(this)) {
                setupStatusBar();
            }
            if (getSharedPref().isNewWorkFileJustCreated()) {
                BuildersKt__Builders_commonKt.launch$default(this, null, null, new AnonymousClass2(null), 3, null);
            }
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.home.HomeViewController$onActivityResumed$2, reason: invalid class name */
    /* JADX INFO: compiled from: HomeViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.home.HomeViewController$onActivityResumed$2", f = "HomeViewController.kt", i = {}, l = {230}, m = "invokeSuspend", n = {}, nl = {231}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HomeViewController.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (HomeViewController.this.getViewModel().refreshContentAsync(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                HomeViewController.this.getSharedPref().clearNewWorkFileCreatedFlag();
            } catch (Throwable th) {
                try {
                    Tracer.traceWarning("refreshContentAsync failed after a new workfile created.  " + th.getLocalizedMessage(), new Object[0]);
                } finally {
                    HomeViewController.this.eventBus.post(NewWorkfileCreatedEvent.INSTANCE);
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.cccis.cccone.views.home.ActionBarActionsDelegate
    public void viewAnnouncements() {
        String value = getBeamerFeedVM().getUrl().getValue();
        if (value != null && value.length() == 0) {
            this.appDialog.displayAlertBar(null);
            return;
        }
        TActivity activity = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity, "activity");
        INavigationController iNavigationControllerRequireNavigator = requireNavigator();
        Intrinsics.checkNotNullExpressionValue(iNavigationControllerRequireNavigator, "requireNavigator(...)");
        BeamerAnnouncementsViewController beamerAnnouncementsViewController = new BeamerAnnouncementsViewController((BaseActivity) activity, iNavigationControllerRequireNavigator, this, getCoroutineContext());
        beamerAnnouncementsViewController.setAssetManager(getAssetManager());
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new C10681(beamerAnnouncementsViewController, null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.home.HomeViewController$viewAnnouncements$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HomeViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.home.HomeViewController$viewAnnouncements$1", f = "HomeViewController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C10681 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ BeamerAnnouncementsViewController $beamerVC;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C10681(BeamerAnnouncementsViewController beamerAnnouncementsViewController, Continuation<? super C10681> continuation) {
            super(2, continuation);
            this.$beamerVC = beamerAnnouncementsViewController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HomeViewController.this.new C10681(this.$beamerVC, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C10681) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            IViewController iViewController = HomeViewController.this.parentViewController;
            MainLayoutViewController mainLayoutViewController = iViewController instanceof MainLayoutViewController ? (MainLayoutViewController) iViewController : null;
            if (mainLayoutViewController != null) {
                IInjector.inject$default(mainLayoutViewController, this.$beamerVC, null, 2, null);
            }
            HomeViewController.this.addViewController(this.$beamerVC);
            INavigationController navigator = HomeViewController.this.getNavigator();
            if (navigator != null) {
                Boxing.boxBoolean(navigator.pushViewController(this.$beamerVC));
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.cccis.cccone.views.home.ActionBarActionsDelegate
    public void showAnnouncementsError() {
        this.appDialog.displayAlertBar(null);
    }

    @Subscribe
    public final void onWorkfileLaunched(WorkfileLaunchedEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        hideWorkfileSearch();
    }

    @Override // com.cccis.cccone.views.home.ActionBarViewController.AnalyticsDelegate
    public void trackHelpSelected() {
        this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_NAME_HOME, EventNames.EVENT_NAME_MENU_HELP_SELECTED, "");
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void onViewFinishedLayout() {
        if (this.viewAppearedTime == null) {
            this.viewAppearedTime = new Date();
        }
    }

    @Subscribe
    public final void onWorkfileClosed(WorkfileDismissed event) {
        Date date;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!getViewModel().isAppReviewEnabled() || (date = this.viewAppearedTime) == null) {
            return;
        }
        HomeViewModel viewModel = getViewModel();
        Duration durationBetween = Duration.between(DateExtensionsKt.toLocalDateTime(date), LocalDateTime.now());
        Intrinsics.checkNotNullExpressionValue(durationBetween, "between(...)");
        if (viewModel.shouldShowAppReview(durationBetween)) {
            FeedbackExtensionsKt.startSatisfactionActivity(getUiNavigator());
        }
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public void onSaveInstanceState(Bundle outBundle) {
        Intrinsics.checkNotNullParameter(outBundle, "outBundle");
        super.onSaveInstanceState(outBundle);
        Date date = this.viewAppearedTime;
        if (date != null) {
            outBundle.putLong(HomeViewControllerKt.VIEW_APPEARED_KEY, date.getTime());
        }
        if (this.viewModel != null) {
            getViewModel().saveInstanceState(outBundle);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public void onRestoreInstanceState(Bundle savedInstanceState) throws Exception {
        ActionBarViewController actionBarViewController;
        super.onRestoreInstanceState(savedInstanceState);
        if (this.viewModel != null) {
            getViewModel().restoreInstanceState(savedInstanceState);
            if (savedInstanceState != null) {
                long j = savedInstanceState.getLong(HomeViewControllerKt.VIEW_APPEARED_KEY, -1L);
                if (j != -1) {
                    this.viewAppearedTime = new Date(j);
                }
            }
            if (getViewModel().searchText.length() > 0 && (actionBarViewController = this.actionBarViewController) != null) {
                if (actionBarViewController == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("actionBarViewController");
                    actionBarViewController = null;
                }
                EditText homeActionBarSearch = ((ActionBarView) actionBarViewController.getView()).getHomeActionBarSearch();
                if (homeActionBarSearch != null) {
                    homeActionBarSearch.setText(getViewModel().searchText);
                }
            }
            if (getViewModel().isSearchResultsDisplayed) {
                displayWorkfileSearch$default(this, false, 1, null);
            }
        }
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onDispose() {
        IDrawerController drawerNavigator = getDrawerNavigator();
        if (drawerNavigator != null) {
            drawerNavigator.removeDrawerListener(this);
        }
        ActionBarViewController actionBarViewController = this.actionBarViewController;
        if (actionBarViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("actionBarViewController");
            actionBarViewController = null;
        }
        actionBarViewController.setDelegate(null);
        if (this.viewModel != null) {
            getViewModel().dispose();
        }
        if (this.searchViewModel != null) {
            getSearchViewModel().dispose();
        }
        super.onDispose();
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.home.HomeViewController$onLocationBasedDataUpdated$1, reason: invalid class name */
    /* JADX INFO: compiled from: HomeViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.home.HomeViewController$onLocationBasedDataUpdated$1", f = "HomeViewController.kt", i = {}, l = {334}, m = "invokeSuspend", n = {}, nl = {335}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ LocationBasedDataUpdatedEvent $event;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(LocationBasedDataUpdatedEvent locationBasedDataUpdatedEvent, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$event = locationBasedDataUpdatedEvent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HomeViewController.this.new AnonymousClass1(this.$event, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(10L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            HomeViewController.this.updateQuickSearchUI();
            BuildersKt__Builders_commonKt.launch$default(HomeViewController.this, null, null, new C01181(HomeViewController.this, this.$event, null), 3, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.cccis.cccone.views.home.HomeViewController$onLocationBasedDataUpdated$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: HomeViewController.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.cccis.cccone.views.home.HomeViewController$onLocationBasedDataUpdated$1$1", f = "HomeViewController.kt", i = {}, l = {339}, m = "invokeSuspend", n = {}, nl = {341}, s = {}, v = 2)
        static final class C01181 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ LocationBasedDataUpdatedEvent $event;
            int label;
            final /* synthetic */ HomeViewController this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01181(HomeViewController homeViewController, LocationBasedDataUpdatedEvent locationBasedDataUpdatedEvent, Continuation<? super C01181> continuation) {
                super(2, continuation);
                this.this$0 = homeViewController;
                this.$event = locationBasedDataUpdatedEvent;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C01181(this.this$0, this.$event, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C01181) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (DelayKt.delay(10L, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                IDrawerController drawerNavigator = this.this$0.getDrawerNavigator();
                if (drawerNavigator != null) {
                    drawerNavigator.closeDrawer(GravityCompat.START);
                }
                this.this$0.eventBus.post(new LocationChangedCompleted(this.$event.getRepairFacility(), this.$event.getOldLocationId()));
                return Unit.INSTANCE;
            }
        }
    }

    @Subscribe
    public final void onLocationBasedDataUpdated(LocationBasedDataUpdatedEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new AnonymousClass1(event, null), 3, null);
    }

    @Subscribe
    public final void onWorkfileSearchResultsUpdated(WorkfileSearchResultUpdatedEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        updateQuickSearchUI();
    }

    @Override // com.cccis.cccone.views.home.ActionBarViewController.Delegate
    public void onSearchTextChanged() {
        String string = ((HomeView) this.view).getActionBarView().getHomeActionBarSearch().getText().toString();
        WorkfileSearchViewController workfileSearchViewController = this.workFileSearchViewController;
        getViewModel().searchText = string;
        if (workfileSearchViewController != null) {
            workfileSearchViewController.getViewModel().updateSearchCriteria(string, true);
        } else if (getViewModel().searchText.length() > 0) {
            displayWorkfileSearch$default(this, false, 1, null);
        }
    }

    private final void onSearchChangedByQuickSearch(String text) {
        getViewModel().searchText = text;
        WorkfileSearchViewController workfileSearchViewController = this.workFileSearchViewController;
        if (workfileSearchViewController == null) {
            animateSearchBarToTop();
        }
        if (workfileSearchViewController != null) {
            workfileSearchViewController.getViewModel().updateSearchCriteria(text, true);
        } else if (getViewModel().searchText.length() > 0) {
            displayWorkfileSearch(false);
        }
        ((HomeView) this.view).getActionBarView().getHomeActionBarSearch().setText(text);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateQuickSearchUI() {
        QuickSearchViewModel quickSearchViewModel = (QuickSearchViewModel) getViewModel().getTile(QuickSearchViewModel.class);
        if (quickSearchViewModel != null) {
            quickSearchViewModel.updateItems();
        }
    }

    static /* synthetic */ void displayWorkfileSearch$default(HomeViewController homeViewController, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        homeViewController.displayWorkfileSearch(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.view.View] */
    private final void displayWorkfileSearch(boolean showKeyboardAndFocusText) {
        if (this.isLaunchingQuickNav || this.workFileSearchViewController != null) {
            return;
        }
        TActivity activity = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity, "activity");
        BaseActivity baseActivity = (BaseActivity) activity;
        View viewInflate = LayoutInflater.from(this.activity).inflate(R.layout.workfile_search_view, (ViewGroup) this.view, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        INavigationController iNavigationControllerRequireNavigator = requireNavigator();
        Intrinsics.checkNotNullExpressionValue(iNavigationControllerRequireNavigator, "requireNavigator(...)");
        INavigationController iNavigationControllerRequireNavigator2 = requireNavigator();
        Intrinsics.checkNotNull(iNavigationControllerRequireNavigator2, "null cannot be cast to non-null type com.cccis.cccone.views.main.navigation.RootNavigator");
        WorkfileSearchViewController workfileSearchViewController = new WorkfileSearchViewController(baseActivity, viewInflate, iNavigationControllerRequireNavigator, (RootNavigator) iNavigationControllerRequireNavigator2, getSearchViewModel(), this, getAppViewModel().isUserTechnician());
        ((HomeView) this.view).getSwipeRefreshLayout().setLayoutParams(new LinearLayout.LayoutParams(-1, (int) TypedValue.applyDimension(1, 69.0f, this.context.getResources().getDisplayMetrics())));
        ((HomeView) this.view).getContentFrame().setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        ((HomeView) this.view).getScrollView().scrollTo(0, 0);
        ((HomeView) this.view).setScrollable(false);
        this.workFileSearchViewController = workfileSearchViewController;
        workfileSearchViewController.execute(this.savedInstanceState);
        workfileSearchViewController.getViewModel().setQuickSearchDelegate(getViewModel());
        workfileSearchViewController.getViewModel().setDelegate(workfileSearchViewController);
        workfileSearchViewController.getViewModel().updateSearchCriteria(getViewModel().searchText, false);
        addViewController(workfileSearchViewController);
        ((HomeView) this.view).getActionBarView().getActionBarToggleBtn().animateHamburgerToArrow();
        ((HomeView) this.view).getContentFrame().addView(workfileSearchViewController.getView());
        ((HomeView) this.view).getActionBarView().showBackButtonForNewDesign();
        if (showKeyboardAndFocusText) {
            TActivity activity2 = this.activity;
            Intrinsics.checkNotNullExpressionValue(activity2, "activity");
            BuildersKt__Builders_commonKt.launch$default((CoroutineScope) activity2, null, null, new HomeViewController$displayWorkfileSearch$1$1(this, null), 3, null);
        }
        getViewModel().isSearchResultsDisplayed = true;
        setupStatusBar();
    }

    /* JADX WARN: Type inference failed for: r1v8, types: [android.view.View] */
    private final void hideWorkfileSearch() {
        WorkfileSearchViewController workfileSearchViewController = this.workFileSearchViewController;
        if (workfileSearchViewController != null) {
            ((HomeView) this.view).getContentFrame().setLayoutParams(new LinearLayout.LayoutParams(-1, 1));
            ((HomeView) this.view).getSwipeRefreshLayout().setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            ((HomeView) this.view).setScrollable(true);
            ViewUtil.removeFromParent(workfileSearchViewController.getView());
            removeViewController(workfileSearchViewController);
            Tracer.traceInfo("Disposing WorkfileSearchVC after hiding it...", new Object[0]);
            workfileSearchViewController.dispose();
            this.workFileSearchViewController = null;
            this.keyboardManager.hideKeyboard(((HomeView) this.view).getActionBarView().getHomeActionBarSearch());
            ((HomeView) this.view).getActionBarView().getHomeActionBarSearch().setHint(getViewModel().searchPlaceHolderText);
            ((HomeView) this.view).getActionBarView().getHomeActionBarSearch().setText("");
            ((HomeView) this.view).getActionBarView().getActionBarToggleBtn().animateArrowToHamburger();
            ((HomeView) this.view).getActionBarView().initForNewDesign();
            ((HomeView) this.view).getComposeBar().setVisibility(0);
            getViewModel().isSearchResultsDisplayed = false;
            IAnalyticsService iAnalyticsService = this.analyticsService;
            Activity activity = this.activity;
            Intrinsics.checkNotNullExpressionValue(activity, "activity");
            iAnalyticsService.mo11322trackScreen(ScreenNames.SCREEN_NAME_HOME, activity);
            setupStatusBar();
        }
        this.eventBus.post(new HideWorkfileSearchEvent());
    }

    private final void animateSearchBarToTop() {
        ((HomeView) this.view).getUnderBarContent().post(new Runnable() { // from class: com.cccis.cccone.views.home.HomeViewController$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                HomeViewController.animateSearchBarToTop$lambda$0(this.f$0);
            }
        });
    }

    static final void animateSearchBarToTop$lambda$0(HomeViewController homeViewController) {
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, ((HomeView) homeViewController.view).getComposeBar().getHeight(), 0.0f);
        translateAnimation.setDuration(400L);
        ((HomeView) homeViewController.view).getUnderBarContent().startAnimation(translateAnimation);
        ((HomeView) homeViewController.view).getComposeBar().setVisibility(8);
    }

    @Override // com.cccis.cccone.views.home.ActionBarViewController.Delegate
    public void onSearchTextFocusChanged(boolean hasFocus) {
        if (hasFocus) {
            if (this.workFileSearchViewController == null) {
                this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_NAME_HOME, EventNames.EVENT_NAME_SEARCH_TEXT_BOX, "");
            }
            if (this.workFileSearchViewController == null) {
                animateSearchBarToTop();
            }
            displayWorkfileSearch$default(this, false, 1, null);
        }
    }

    @Override // com.cccis.cccone.views.home.ActionBarViewController.Delegate
    public void onSearchTextTap() {
        displayWorkfileSearch$default(this, false, 1, null);
    }

    @Override // com.cccis.cccone.views.home.ActionBarViewController.Delegate
    public void onHamburgerButtonClicked() {
        if (this.workFileSearchViewController != null) {
            hideWorkfileSearch();
            return;
        }
        IDrawerController drawerNavigator = getDrawerNavigator();
        if (drawerNavigator != null) {
            drawerNavigator.openDrawer(GravityCompat.START);
            IAnalyticsService iAnalyticsService = this.analyticsService;
            Activity activity = this.activity;
            Intrinsics.checkNotNullExpressionValue(activity, "activity");
            iAnalyticsService.mo11322trackScreen(ScreenNames.SCREEN_NAME_NAVIGATION_MENU, activity);
        }
    }

    @Override // com.cccis.cccone.views.home.viewModels.HomeViewModelDelegate
    public void updateSearchText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        onSearchChangedByQuickSearch(text);
    }

    @Override // com.cccis.cccone.views.home.home_main.quickNav.DiagnosticQuickNavLaunchDelegate
    public void onLaunchingQuickNav() {
        this.isLaunchingQuickNav = true;
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
    public void onDrawerClosed(View drawerView) {
        Intrinsics.checkNotNullParameter(drawerView, "drawerView");
        IAnalyticsService iAnalyticsService = this.analyticsService;
        Activity activity = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity, "activity");
        iAnalyticsService.mo11322trackScreen(ScreenNames.SCREEN_NAME_HOME, activity);
    }
}
