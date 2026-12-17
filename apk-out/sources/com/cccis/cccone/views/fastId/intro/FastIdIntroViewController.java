package com.cccis.cccone.views.fastId.intro;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.constants.ScreenNames;
import com.cccis.cccone.views.fastId.scanner.FastIdScannerActivity;
import com.cccis.cccone.views.intro.BaseIntroductionViewController;
import com.cccis.framework.ui.android.BaseActivity;
import com.cccis.framework.ui.android.UINavigator;
import com.cccis.framework.ui.android.ViewController;
import com.google.android.gms.analytics.ecommerce.Promotion;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FastIdIntroViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u0000 \"2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\"B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u0015\u001a\u00020\u0016H\u0014J.\u0010\u0017\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00190\u00182\b\u0010\u0004\u001a\u0004\u0018\u00010\u001a2\u0010\u0010\u001b\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u001cH\u0002J\b\u0010\u001d\u001a\u00020\u0016H\u0016J\u0010\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020 H\u0016J\b\u0010!\u001a\u00020\u0016H\u0002R\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u000f\u001a\u00020\u00108\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006#"}, d2 = {"Lcom/cccis/cccone/views/fastId/intro/FastIdIntroViewController;", "Lcom/cccis/cccone/views/intro/BaseIntroductionViewController;", "Lcom/cccis/cccone/views/fastId/intro/FastIdIntroView;", "Lcom/cccis/cccone/views/fastId/intro/FastIdIntroScanViewController$Delegate;", "activity", "Lcom/cccis/framework/ui/android/BaseActivity;", Promotion.ACTION_VIEW, "<init>", "(Lcom/cccis/framework/ui/android/BaseActivity;Lcom/cccis/cccone/views/fastId/intro/FastIdIntroView;)V", "viewModel", "Lcom/cccis/cccone/views/fastId/intro/FastIdIntroViewModel;", "getViewModel", "()Lcom/cccis/cccone/views/fastId/intro/FastIdIntroViewModel;", "setViewModel", "(Lcom/cccis/cccone/views/fastId/intro/FastIdIntroViewModel;)V", "uiNavigator", "Lcom/cccis/framework/ui/android/UINavigator;", "getUiNavigator", "()Lcom/cccis/framework/ui/android/UINavigator;", "setUiNavigator", "(Lcom/cccis/framework/ui/android/UINavigator;)V", "run", "", "createViewControllers", "", "Lcom/cccis/framework/ui/android/ViewController;", "Landroid/app/Activity;", "parent", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "onGetStartedPressed", "onPageSelected", "position", "", "navToFastId", "Factory", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FastIdIntroViewController extends BaseIntroductionViewController<FastIdIntroView> implements FastIdIntroScanViewController.Delegate {

    @Inject
    public UINavigator uiNavigator;

    @Inject
    public FastIdIntroViewModel viewModel;

    /* JADX INFO: renamed from: Factory, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FastIdIntroViewController(BaseActivity activity, FastIdIntroView view) {
        super(activity, view);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.fastId.intro.FastIdIntroViewController$Factory, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FastIdIntroViewController.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/views/fastId/intro/FastIdIntroViewController$Factory;", "", "<init>", "()V", "createInstance", "Lcom/cccis/cccone/views/fastId/intro/FastIdIntroViewController;", "activity", "Lcom/cccis/framework/ui/android/BaseActivity;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final FastIdIntroViewController createInstance(BaseActivity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            return new FastIdIntroViewController(activity, new FastIdIntroView(activity, null, 0, 6, null));
        }
    }

    public final FastIdIntroViewModel getViewModel() {
        FastIdIntroViewModel fastIdIntroViewModel = this.viewModel;
        if (fastIdIntroViewModel != null) {
            return fastIdIntroViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    public final void setViewModel(FastIdIntroViewModel fastIdIntroViewModel) {
        Intrinsics.checkNotNullParameter(fastIdIntroViewModel, "<set-?>");
        this.viewModel = fastIdIntroViewModel;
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

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() {
        setScreenName(ScreenNames.SCREEN_NAME_FASTID_INTRO);
        getViewModel().setViewControllers(createViewControllers(this.activity, this));
    }

    private final List<ViewController<?>> createViewControllers(Activity activity, ActivityViewController<?, ?> parent) {
        ArrayList arrayList = new ArrayList();
        View viewInflate = LayoutInflater.from(this.context).inflate(R.layout.fastid_intro_cover, (ViewGroup) this.view, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        createViewControllers$setupViewControllers(arrayList, this, new FastIdIntroCoverViewController(activity, viewInflate, parent));
        View viewInflate2 = LayoutInflater.from(this.context).inflate(R.layout.fastid_intro_print, (ViewGroup) this.view, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate2, "inflate(...)");
        createViewControllers$setupViewControllers(arrayList, this, new FastIdIntroPrintViewController(activity, viewInflate2, parent));
        View viewInflate3 = LayoutInflater.from(this.context).inflate(R.layout.fastid_intro_tape, (ViewGroup) this.view, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate3, "inflate(...)");
        createViewControllers$setupViewControllers(arrayList, this, new FastIdIntroTapeViewController(activity, viewInflate3, parent));
        View viewInflate4 = LayoutInflater.from(this.context).inflate(R.layout.fastid_intro_scan, (ViewGroup) this.view, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate4, "inflate(...)");
        createViewControllers$setupViewControllers(arrayList, this, new FastIdIntroScanViewController(activity, viewInflate4, parent, this));
        ((FastIdIntroView) this.view).setupIcons(arrayList.size());
        return arrayList;
    }

    private static final void createViewControllers$setupViewControllers(ArrayList<ViewController<?>> arrayList, FastIdIntroViewController fastIdIntroViewController, ViewController<?> viewController) {
        arrayList.add(viewController);
        fastIdIntroViewController.addViewController(viewController);
    }

    @Override // com.cccis.cccone.views.fastId.intro.FastIdIntroScanViewController.Delegate
    public void onGetStartedPressed() {
        this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_FASTID, EventNames.EVENT_NAME_FASTID_INTRO_COMPLETED, "");
        ((BaseActivity) this.activity).finishAfterTransition();
        if (getViewModel().getIsFirstTime()) {
            getViewModel().onFastIdIntroWasShown();
            navToFastId();
        }
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.SlidingTabViewController, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int position) {
        if (this.selectedTabViewController != null) {
            this.selectedTabViewController.deactivate();
        }
        ViewController viewController = this.viewControllers.get(position);
        Intrinsics.checkNotNull(viewController, "null cannot be cast to non-null type com.cccis.cccone.app.ui.viewControllers.ActivityViewController<*, *>");
        this.selectedTabViewController = (ActivityViewController) viewController;
        this.selectedTabViewController.execute(this.savedInstanceState);
        ((FastIdIntroView) this.view).getPageIndicatorView().setSelectedIcon(position);
    }

    private final void navToFastId() {
        getUiNavigator().setNextUI(FastIdScannerActivity.class).setExitTransitionResourceId(com.cccis.framework.ui.R.anim.hold).setEnterTransitionResourceId(com.cccis.framework.ui.R.anim.slide_in_bottom).setSubsequentTransitions(com.cccis.framework.ui.R.anim.hold, com.cccis.framework.ui.R.anim.slide_out_bottom).setSubsequentTransitions(com.cccis.framework.ui.R.anim.hold, com.cccis.framework.ui.R.anim.slide_out_bottom).showNextUI();
    }
}
