package com.cccis.cccone.views.workFile.areas.overview;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.FragmentActivity;
import com.cccis.cccone.databinding.OverviewContactDetailsViewBinding;
import com.cccis.cccone.views.workFile.areas.overview.viewModels.OverviewContactDetailsViewModel;
import com.cccis.framework.core.android.tools.AndroidResourceResolver;
import com.cccis.framework.core.android.tools.AndroidUtilKt;
import com.cccis.framework.ui.R;
import com.cccis.framework.ui.android.base.ActivityFinishListener;
import com.cccis.framework.ui.android.base.BindingViewControllerFragment;
import com.cccis.framework.ui.android.base.ParcelableObservable;
import com.cccis.framework.ui.android.base.SingleFragmentActivity;
import com.cccis.framework.ui.android.base.TraitToolbarViewController;
import com.google.android.gms.analytics.ecommerce.Promotion;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OverviewContactDetailsViewController.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001 \b\u0007\u0018\u0000 %2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0001%B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u001a\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0010\u0010\"\u001a\u00020\u00132\u0006\u0010#\u001a\u00020$H\u0016R\u0014\u0010\u0007\u001a\u00020\bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00130\u0012X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0010\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0004\n\u0002\u0010!¨\u0006&"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/overview/OverviewContactDetailsViewController;", "Lcom/cccis/framework/ui/android/base/BindingViewControllerFragment;", "Lcom/cccis/cccone/views/workFile/areas/overview/viewModels/OverviewContactDetailsViewModel;", "Lcom/cccis/cccone/databinding/OverviewContactDetailsViewBinding;", "Lcom/cccis/framework/ui/android/base/TraitToolbarViewController;", "<init>", "()V", "argumentBundleKey", "", "getArgumentBundleKey", "()Ljava/lang/String;", "viewModelProvider", "Lkotlin/Function0;", "getViewModelProvider", "()Lkotlin/jvm/functions/Function0;", "layoutResourceId", "", "onBind", "Lkotlin/Function1;", "", "getOnBind", "()Lkotlin/jvm/functions/Function1;", "onViewCreated", Promotion.ACTION_VIEW, "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "onOptionsItemSelected", "", "item", "Landroid/view/MenuItem;", "activityFinishListener", "com/cccis/cccone/views/workFile/areas/overview/OverviewContactDetailsViewController$activityFinishListener$1", "Lcom/cccis/cccone/views/workFile/areas/overview/OverviewContactDetailsViewController$activityFinishListener$1;", "onAttach", "context", "Landroid/content/Context;", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class OverviewContactDetailsViewController extends BindingViewControllerFragment<OverviewContactDetailsViewModel, OverviewContactDetailsViewBinding> implements TraitToolbarViewController {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private final String argumentBundleKey = "key-overview-contact-details";
    private final Function0<OverviewContactDetailsViewModel> viewModelProvider = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.overview.OverviewContactDetailsViewController$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return OverviewContactDetailsViewController.viewModelProvider$lambda$0(this.f$0);
        }
    };
    private final Function1<OverviewContactDetailsViewBinding, Unit> onBind = new Function1() { // from class: com.cccis.cccone.views.workFile.areas.overview.OverviewContactDetailsViewController$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return OverviewContactDetailsViewController.onBind$lambda$0(this.f$0, (OverviewContactDetailsViewBinding) obj);
        }
    };
    private final OverviewContactDetailsViewController$activityFinishListener$1 activityFinishListener = new ActivityFinishListener() { // from class: com.cccis.cccone.views.workFile.areas.overview.OverviewContactDetailsViewController$activityFinishListener$1
        @Override // com.cccis.framework.ui.android.base.ActivityFinishListener
        public void onActivityFinishing() {
            FragmentActivity activity = this.this$0.getActivity();
            if (activity != null) {
                activity.overridePendingTransition(R.anim.hold, R.anim.slide_out_right);
            }
        }
    };

    @Override // com.cccis.framework.ui.android.base.TraitToolbarViewController
    public /* bridge */ void configureToolbar(Toolbar toolbar, String str) {
        super.configureToolbar(toolbar, str);
    }

    @Override // com.cccis.framework.ui.android.base.TraitToolbarViewController
    public /* bridge */ void configureToolbar(Toolbar toolbar, String str, int i, float f) {
        super.configureToolbar(toolbar, str, i, f);
    }

    @Override // com.cccis.framework.ui.android.base.TraitToolbarViewController
    public /* bridge */ boolean handleOptionsItemSelected(MenuItem menuItem) {
        return super.handleOptionsItemSelected(menuItem);
    }

    @Override // com.cccis.framework.ui.android.base.BindingViewControllerFragment
    public String getArgumentBundleKey() {
        return this.argumentBundleKey;
    }

    static final OverviewContactDetailsViewModel viewModelProvider$lambda$0(OverviewContactDetailsViewController overviewContactDetailsViewController) {
        ParcelableObservable parcelableObservableViewModelBundleArgumentProvider = overviewContactDetailsViewController.viewModelBundleArgumentProvider();
        Intrinsics.checkNotNull(parcelableObservableViewModelBundleArgumentProvider);
        return (OverviewContactDetailsViewModel) parcelableObservableViewModelBundleArgumentProvider;
    }

    @Override // com.cccis.framework.ui.android.base.BindingViewControllerFragment
    public Function0<OverviewContactDetailsViewModel> getViewModelProvider() {
        return this.viewModelProvider;
    }

    @Override // com.cccis.framework.ui.android.base.BindingViewControllerFragment
    public int layoutResourceId() {
        return com.cccis.cccone.R.layout.overview_contact_details_view;
    }

    @Override // com.cccis.framework.ui.android.base.BindingViewControllerFragment
    public Function1<OverviewContactDetailsViewBinding, Unit> getOnBind() {
        return this.onBind;
    }

    static final Unit onBind$lambda$0(OverviewContactDetailsViewController overviewContactDetailsViewController, OverviewContactDetailsViewBinding viewBinding) {
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.setViewModel(overviewContactDetailsViewController.getViewModel());
        Application application = overviewContactDetailsViewController.requireActivity().getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        viewBinding.setResolver(new AndroidResourceResolver(application));
        return Unit.INSTANCE;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Toolbar toolbar = getBinding().toolbarBinding.toolbar;
        Intrinsics.checkNotNullExpressionValue(toolbar, "toolbar");
        TraitToolbarViewController.configureToolbar$default(this, toolbar, getViewModel().getTitle(), WorkfileOverviewViewControllerKt.getOVERVIEW_DETAILS_TITLE_COLOR(), 0.0f, 8, null);
        AndroidUtilKt androidUtilKt = AndroidUtilKt.INSTANCE;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        androidUtilKt.configureStatusBarWithResources(fragmentActivityRequireActivity, false, android.R.color.white);
    }

    @Override // androidx.fragment.app.Fragment
    public boolean onOptionsItemSelected(MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (handleOptionsItemSelected(item)) {
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        SingleFragmentActivity singleFragmentActivity = context instanceof SingleFragmentActivity ? (SingleFragmentActivity) context : null;
        if (singleFragmentActivity != null) {
            singleFragmentActivity.setListener(this.activityFinishListener);
        }
    }

    /* JADX INFO: compiled from: OverviewContactDetailsViewController.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/overview/OverviewContactDetailsViewController$Companion;", "", "<init>", "()V", "createArgsBundle", "Landroid/os/Bundle;", "viewModel", "Lcom/cccis/cccone/views/workFile/areas/overview/viewModels/OverviewContactDetailsViewModel;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Bundle createArgsBundle(OverviewContactDetailsViewModel viewModel) {
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            Bundle bundle = new Bundle();
            bundle.putParcelable("key-overview-contact-details", viewModel);
            return bundle;
        }
    }
}
