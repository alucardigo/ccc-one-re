package com.cccis.cccone.views.workFile;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.res.AssetManager;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.FrameLayout;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.ui.viewControllers.NavigationViewController;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.services.clientFeature.IClientFeatureService;
import com.cccis.cccone.tools.Launcher;
import com.cccis.cccone.views.repairMethods.IRepairMethodsService;
import com.cccis.cccone.views.workFile.areas.overview.viewModels.OverviewPrimaryContactViewModel;
import com.cccis.cccone.views.workFile.common.WorkfileActivityBase;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import com.cccis.framework.core.android.tools.ResourceResolver;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.ui.android.BaseActivity;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.firebase.messaging.Constants;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* JADX INFO: compiled from: WorkfileLayoutViewController.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u001f\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010A\u001a\u00020BH\u0014J\u0010\u0010C\u001a\u00020B2\u0006\u0010D\u001a\u00020EH\u0002J\u0010\u0010F\u001a\u00020G2\u0006\u0010H\u001a\u00020IH\u0016J+\u0010J\u001a\u00020B2\u0006\u0010K\u001a\u00020L2\f\u0010M\u001a\b\u0012\u0004\u0012\u00020O0N2\u0006\u0010P\u001a\u00020QH\u0016¢\u0006\u0002\u0010RJ\u0010\u0010W\u001a\u00020B2\u0006\u0010X\u001a\u00020YH\u0016J\u0012\u0010Z\u001a\u00020B2\b\u0010[\u001a\u0004\u0018\u00010YH\u0016J\"\u0010\\\u001a\u00020B2\u0006\u0010K\u001a\u00020L2\u0006\u0010]\u001a\u00020L2\b\u0010^\u001a\u0004\u0018\u00010_H\u0016J\b\u0010f\u001a\u00020BH\u0002J\u0010\u0010k\u001a\u00020B2\u0006\u0010l\u001a\u00020GH\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\u00020\u0010X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0013\u001a\u00020\u00148\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\u0019\u001a\u00020\u001a8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001e\u0010\u001f\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001e\u0010%\u001a\u00020&8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001e\u0010+\u001a\u00020,8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001e\u00101\u001a\u0002028\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001e\u00107\u001a\u0002088\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u0014\u0010=\u001a\u00020>8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b?\u0010@R\u0011\u0010S\u001a\u00020T8F¢\u0006\u0006\u001a\u0004\bU\u0010VR\u001b\u0010`\u001a\u00020a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bd\u0010e\u001a\u0004\bb\u0010cR\u0014\u0010g\u001a\u00020h8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bi\u0010j¨\u0006m"}, d2 = {"Lcom/cccis/cccone/views/workFile/WorkfileLayoutViewController;", "Lcom/cccis/cccone/app/ui/viewControllers/NavigationViewController;", "Lcom/cccis/cccone/views/workFile/common/WorkfileActivityBase;", "Lcom/cccis/cccone/views/workFile/WorkfileLayoutView;", "Lkotlinx/coroutines/CoroutineScope;", "activity", Promotion.ACTION_VIEW, "workfileId", "", "<init>", "(Lcom/cccis/cccone/views/workFile/common/WorkfileActivityBase;Lcom/cccis/cccone/views/workFile/WorkfileLayoutView;J)V", "getWorkfileId", "()J", "workfileViewController", "Lcom/cccis/cccone/views/workFile/WorkfileViewController;", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "launcher", "Lcom/cccis/cccone/tools/Launcher;", "getLauncher", "()Lcom/cccis/cccone/tools/Launcher;", "setLauncher", "(Lcom/cccis/cccone/tools/Launcher;)V", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "getAppViewModel", "()Lcom/cccis/cccone/app/AppViewModel;", "setAppViewModel", "(Lcom/cccis/cccone/app/AppViewModel;)V", "resolver", "Lcom/cccis/framework/core/android/tools/ResourceResolver;", "getResolver", "()Lcom/cccis/framework/core/android/tools/ResourceResolver;", "setResolver", "(Lcom/cccis/framework/core/android/tools/ResourceResolver;)V", "clientFeatureService", "Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;", "getClientFeatureService", "()Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;", "setClientFeatureService", "(Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;)V", "userSettingsService", "Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "getUserSettingsService", "()Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "setUserSettingsService", "(Lcom/cccis/framework/core/android/configuration/UserSettingsService;)V", "assetManager", "Landroid/content/res/AssetManager;", "getAssetManager", "()Landroid/content/res/AssetManager;", "setAssetManager", "(Landroid/content/res/AssetManager;)V", "repairMethodsService", "Lcom/cccis/cccone/views/repairMethods/IRepairMethodsService;", "getRepairMethodsService", "()Lcom/cccis/cccone/views/repairMethods/IRepairMethodsService;", "setRepairMethodsService", "(Lcom/cccis/cccone/views/repairMethods/IRepairMethodsService;)V", "contentFrame", "Landroid/widget/FrameLayout;", "getContentFrame", "()Landroid/widget/FrameLayout;", "run", "", "startUI", "loadedWorkfile", "Lcom/cccis/cccone/domainobjects/WorkFile;", "onOptionsMenuItemSelected", "", "menuItem", "Landroid/view/MenuItem;", "onRequestPermissionsResult", "requestCode", "", "permissions", "", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "currentTabId", "Lcom/cccis/cccone/views/workFile/WorkfileTabItemIdentifier;", "getCurrentTabId", "()Lcom/cccis/cccone/views/workFile/WorkfileTabItemIdentifier;", "onSaveInstanceState", "outBundle", "Landroid/os/Bundle;", "onRestoreInstanceState", "savedInstanceState", "onActivityResult", "resultCode", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "Landroid/content/Intent;", "menuItemsFactory", "Lcom/cccis/cccone/views/workFile/WorkfileMenuItemFactory;", "getMenuItemsFactory", "()Lcom/cccis/cccone/views/workFile/WorkfileMenuItemFactory;", "menuItemsFactory$delegate", "Lkotlin/Lazy;", "launchGlobalMenu", "menuController", "Lcom/cccis/cccone/views/workFile/WorkfileMenuViewController;", "getMenuController", "()Lcom/cccis/cccone/views/workFile/WorkfileMenuViewController;", "setHasMenuOptions", "hasMenuOptions", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileLayoutViewController extends NavigationViewController<WorkfileActivityBase, WorkfileLayoutView> implements CoroutineScope {
    public static final int $stable = 8;

    @Inject
    public AppViewModel appViewModel;

    @Inject
    public AssetManager assetManager;

    @Inject
    public IClientFeatureService clientFeatureService;
    private final CoroutineContext coroutineContext;

    @Inject
    public Launcher launcher;

    /* JADX INFO: renamed from: menuItemsFactory$delegate, reason: from kotlin metadata */
    private final Lazy menuItemsFactory;

    @Inject
    public IRepairMethodsService repairMethodsService;

    @Inject
    public ResourceResolver resolver;

    @Inject
    public UserSettingsService userSettingsService;
    private final long workfileId;
    private WorkfileViewController workfileViewController;

    public final long getWorkfileId() {
        return this.workfileId;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkfileLayoutViewController(WorkfileActivityBase activity, WorkfileLayoutView view, long j) {
        super(activity, view);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
        this.workfileId = j;
        this.coroutineContext = JobKt__JobKt.Job$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain());
        this.title = "";
        this.menuItemsFactory = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.WorkfileLayoutViewController$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WorkfileLayoutViewController.menuItemsFactory_delegate$lambda$0(this.f$0);
            }
        });
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    public final Launcher getLauncher() {
        Launcher launcher = this.launcher;
        if (launcher != null) {
            return launcher;
        }
        Intrinsics.throwUninitializedPropertyAccessException("launcher");
        return null;
    }

    public final void setLauncher(Launcher launcher) {
        Intrinsics.checkNotNullParameter(launcher, "<set-?>");
        this.launcher = launcher;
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

    public final ResourceResolver getResolver() {
        ResourceResolver resourceResolver = this.resolver;
        if (resourceResolver != null) {
            return resourceResolver;
        }
        Intrinsics.throwUninitializedPropertyAccessException("resolver");
        return null;
    }

    public final void setResolver(ResourceResolver resourceResolver) {
        Intrinsics.checkNotNullParameter(resourceResolver, "<set-?>");
        this.resolver = resourceResolver;
    }

    public final IClientFeatureService getClientFeatureService() {
        IClientFeatureService iClientFeatureService = this.clientFeatureService;
        if (iClientFeatureService != null) {
            return iClientFeatureService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("clientFeatureService");
        return null;
    }

    public final void setClientFeatureService(IClientFeatureService iClientFeatureService) {
        Intrinsics.checkNotNullParameter(iClientFeatureService, "<set-?>");
        this.clientFeatureService = iClientFeatureService;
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

    public final IRepairMethodsService getRepairMethodsService() {
        IRepairMethodsService iRepairMethodsService = this.repairMethodsService;
        if (iRepairMethodsService != null) {
            return iRepairMethodsService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("repairMethodsService");
        return null;
    }

    public final void setRepairMethodsService(IRepairMethodsService iRepairMethodsService) {
        Intrinsics.checkNotNullParameter(iRepairMethodsService, "<set-?>");
        this.repairMethodsService = iRepairMethodsService;
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.NavigationViewController
    public FrameLayout getContentFrame() {
        return ((WorkfileLayoutView) this.view).getContentFrame();
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.NavigationViewController, com.cccis.framework.ui.android.ViewController
    protected void run() {
        WorkFile workfile = ((WorkfileActivityBase) this.activity).getWorkfile();
        if (workfile == null) {
            Tracer.traceError(new IllegalStateException("could not load workfile with id=" + this.workfileId), "Failed to load the workfile.  Try relaunching the workfile again.", new Object[0]);
            ((WorkfileActivityBase) this.activity).finishAfterTransition();
            return;
        }
        TActivity activity = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity, "activity");
        Context activity2 = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity2, "activity");
        this.workfileViewController = new WorkfileViewController((BaseActivity) activity, new WorkfileView(activity2, null, 0, 6, null), this, workfile, this);
        startUI(workfile);
    }

    private final void startUI(WorkFile loadedWorkfile) {
        loadedWorkfile.ensureSharingDefaults();
        WorkfileViewController workfileViewController = this.workfileViewController;
        WorkfileViewController workfileViewController2 = null;
        if (workfileViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("workfileViewController");
            workfileViewController = null;
        }
        setTopViewController(workfileViewController);
        WorkfileViewController workfileViewController3 = this.workfileViewController;
        if (workfileViewController3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("workfileViewController");
            workfileViewController3 = null;
        }
        addViewController(workfileViewController3);
        WorkfileViewController workfileViewController4 = this.workfileViewController;
        if (workfileViewController4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("workfileViewController");
            workfileViewController4 = null;
        }
        pushViewController(workfileViewController4);
        WorkfileViewController workfileViewController5 = this.workfileViewController;
        if (workfileViewController5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("workfileViewController");
            workfileViewController5 = null;
        }
        workfileViewController5.setHasMenuOptions(true);
        WorkfileViewController workfileViewController6 = this.workfileViewController;
        if (workfileViewController6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("workfileViewController");
        } else {
            workfileViewController2 = workfileViewController6;
        }
        workfileViewController2.setMenuResourceId(Integer.valueOf(WorkfileViewControllerKt.getWF_MENU_RES_ID()));
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.NavigationViewController, com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public boolean onOptionsMenuItemSelected(MenuItem menuItem) {
        Intrinsics.checkNotNullParameter(menuItem, "menuItem");
        if (menuItem.getItemId() == WorkfileViewControllerKt.getWF_MENU_ITEM_ID()) {
            launchGlobalMenu();
            return true;
        }
        return super.onOptionsMenuItemSelected(menuItem);
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.NavigationViewController, com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        WorkfileMenuViewController menuController = getMenuController();
        if (menuController.getShouldHandleActivityResult()) {
            menuController.onRequestPermissionsResult(requestCode, permissions, grantResults);
        } else {
            super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        }
    }

    public final WorkfileTabItemIdentifier getCurrentTabId() {
        WorkfileViewController workfileViewController = this.workfileViewController;
        if (workfileViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("workfileViewController");
            workfileViewController = null;
        }
        Application.ActivityLifecycleCallbacks selectedTabViewController = workfileViewController.getSelectedTabViewController();
        Intrinsics.checkNotNull(selectedTabViewController, "null cannot be cast to non-null type com.cccis.cccone.views.workFile.IWorkfileAreaViewController");
        return ((IWorkfileAreaViewController) selectedTabViewController).getTabId();
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.NavigationViewController, com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public void onSaveInstanceState(Bundle outBundle) {
        Intrinsics.checkNotNullParameter(outBundle, "outBundle");
        super.onSaveInstanceState(outBundle);
        getMenuController().onSaveInstanceState(outBundle);
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.NavigationViewController, com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public void onRestoreInstanceState(Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        if (savedInstanceState == null || this.workfileViewController == null) {
            return;
        }
        getMenuController().onRestoreInstanceState(savedInstanceState);
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.NavigationViewController, com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (getMenuController().getShouldHandleActivityResult()) {
            getMenuController().onActivityResult(requestCode, resultCode, data);
        } else {
            super.onActivityResult(requestCode, resultCode, data);
        }
    }

    private final WorkfileMenuItemFactory getMenuItemsFactory() {
        return (WorkfileMenuItemFactory) this.menuItemsFactory.getValue();
    }

    static final WorkfileMenuItemFactory menuItemsFactory_delegate$lambda$0(WorkfileLayoutViewController workfileLayoutViewController) {
        WorkfileMenuViewController menuController = workfileLayoutViewController.getMenuController();
        WorkfileMenuViewController menuController2 = workfileLayoutViewController.getMenuController();
        WorkfileMenuViewController menuController3 = workfileLayoutViewController.getMenuController();
        WorkfileViewController workfileViewController = workfileLayoutViewController.workfileViewController;
        if (workfileViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("workfileViewController");
            workfileViewController = null;
        }
        OverviewPrimaryContactViewModel primaryContact = workfileViewController.getViewModel().getOverviewViewModel().getPrimaryContact();
        IAnalyticsService analyticsService = workfileLayoutViewController.analyticsService;
        Intrinsics.checkNotNullExpressionValue(analyticsService, "analyticsService");
        IClientFeatureService clientFeatureService = workfileLayoutViewController.getClientFeatureService();
        WorkfileViewController workfileViewController2 = null;
        IRepairMethodsService repairMethodsService = workfileLayoutViewController.getRepairMethodsService();
        AppViewModel appViewModel = workfileLayoutViewController.getAppViewModel();
        WorkfileViewController workfileViewController3 = workfileLayoutViewController.workfileViewController;
        if (workfileViewController3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("workfileViewController");
        } else {
            workfileViewController2 = workfileViewController3;
        }
        return new WorkfileMenuItemFactory(menuController, menuController2, menuController3, primaryContact, analyticsService, clientFeatureService, repairMethodsService, appViewModel, workfileViewController2.getViewModel(), workfileLayoutViewController.getLauncher());
    }

    private final void launchGlobalMenu() {
        getMenuController().loadAndShowMenu(getMenuItemsFactory().createMenuItemsFor(getCurrentTabId()));
    }

    private final WorkfileMenuViewController getMenuController() {
        WorkfileViewController workfileViewController = this.workfileViewController;
        if (workfileViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("workfileViewController");
            workfileViewController = null;
        }
        return workfileViewController.getMenuController();
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public void setHasMenuOptions(boolean hasMenuOptions) {
        super.setHasMenuOptions(hasMenuOptions);
    }
}
