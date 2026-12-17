package com.cccis.cccone.views.home.home_main.ccc_news;

import android.app.Activity;
import android.view.View;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.databinding.CccNewsViewBinding;
import com.cccis.cccone.tools.Launcher;
import com.cccis.framework.ui.ViewExtensions;
import com.cccis.framework.ui.android.BaseActivity;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CCCNewsViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B)\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0001¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0019\u001a\u00020\u001aH\u0014R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\r\u001a\u00020\u000e8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0013\u001a\u00020\u00148\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/cccis/cccone/views/home/home_main/ccc_news/CCCNewsViewController;", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "Landroid/app/Activity;", "Landroid/view/View;", "activity", "Lcom/cccis/framework/ui/android/BaseActivity;", "layoutResourceID", "", "parent", "<init>", "(Lcom/cccis/framework/ui/android/BaseActivity;ILcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;)V", "binding", "Lcom/cccis/cccone/databinding/CccNewsViewBinding;", "viewModel", "Lcom/cccis/cccone/views/home/home_main/ccc_news/CCCNewsViewModel;", "getViewModel", "()Lcom/cccis/cccone/views/home/home_main/ccc_news/CCCNewsViewModel;", "setViewModel", "(Lcom/cccis/cccone/views/home/home_main/ccc_news/CCCNewsViewModel;)V", "launcher", "Lcom/cccis/cccone/tools/Launcher;", "getLauncher", "()Lcom/cccis/cccone/tools/Launcher;", "setLauncher", "(Lcom/cccis/cccone/tools/Launcher;)V", "run", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CCCNewsViewController extends ActivityViewController<Activity, View> {
    public static final int $stable = 8;
    private final CccNewsViewBinding binding;

    @Inject
    public Launcher launcher;

    @Inject
    public CCCNewsViewModel viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CCCNewsViewController(BaseActivity activity, int i, ActivityViewController<?, ?> parent) {
        super(activity, i, parent);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(parent, "parent");
        ViewExtensions viewExtensions = ViewExtensions.INSTANCE;
        View view = this.view;
        Intrinsics.checkNotNullExpressionValue(view, "view");
        CccNewsViewBinding cccNewsViewBindingBind = CccNewsViewBinding.bind(viewExtensions.firstChild(view));
        Intrinsics.checkNotNullExpressionValue(cccNewsViewBindingBind, "bind(...)");
        this.binding = cccNewsViewBindingBind;
    }

    public final CCCNewsViewModel getViewModel() {
        CCCNewsViewModel cCCNewsViewModel = this.viewModel;
        if (cCCNewsViewModel != null) {
            return cCCNewsViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    public final void setViewModel(CCCNewsViewModel cCCNewsViewModel) {
        Intrinsics.checkNotNullParameter(cCCNewsViewModel, "<set-?>");
        this.viewModel = cCCNewsViewModel;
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

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() {
        this.binding.cccNewsText.setText(getViewModel().getText());
        this.binding.cccNewsView.setClickable(true);
        this.binding.cccNewsView.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.home.home_main.ccc_news.CCCNewsViewController$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CCCNewsViewController.run$lambda$0(this.f$0, view);
            }
        });
    }

    static final void run$lambda$0(CCCNewsViewController cCCNewsViewController, View view) {
        cCCNewsViewController.getLauncher().launchWebPage(cCCNewsViewController.getViewModel().getUrl(), "");
        cCCNewsViewController.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_NAME_HOME, EventNames.EVENT_NAME_CCCNEWS_LINK_SELECTED, "");
    }
}
