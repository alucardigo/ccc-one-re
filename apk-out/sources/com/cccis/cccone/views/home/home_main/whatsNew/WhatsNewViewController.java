package com.cccis.cccone.views.home.home_main.whatsNew;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.ListAdapter;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.cccone.app.ui.viewControllers.ViewBindingActivityViewController;
import com.cccis.cccone.databinding.WhatsNewBinding;
import com.cccis.framework.ui.AdjustableListView;
import com.cccis.framework.ui.BulletedListItem;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WhatsNewViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0014J\b\u0010\u0014\u001a\u00020\u0013H\u0016R\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0015"}, d2 = {"Lcom/cccis/cccone/views/home/home_main/whatsNew/WhatsNewViewController;", "Lcom/cccis/cccone/app/ui/viewControllers/ViewBindingActivityViewController;", "Landroid/app/Activity;", "Lcom/cccis/cccone/databinding/WhatsNewBinding;", "activity", "parent", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "<init>", "(Landroid/app/Activity;Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;)V", "viewModel", "Lcom/cccis/cccone/views/home/home_main/whatsNew/WhatsNewViewModel;", "getViewModel", "()Lcom/cccis/cccone/views/home/home_main/whatsNew/WhatsNewViewModel;", "setViewModel", "(Lcom/cccis/cccone/views/home/home_main/whatsNew/WhatsNewViewModel;)V", "bindView", "root", "Landroid/view/View;", "run", "", "dispose", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WhatsNewViewController extends ViewBindingActivityViewController<Activity, WhatsNewBinding> {
    public static final int $stable = 8;

    @Inject
    public WhatsNewViewModel viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WhatsNewViewController(Activity activity, ActivityViewController<?, ?> parent) {
        super(activity, parent, R.layout.whats_new);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(parent, "parent");
    }

    public final WhatsNewViewModel getViewModel() {
        WhatsNewViewModel whatsNewViewModel = this.viewModel;
        if (whatsNewViewModel != null) {
            return whatsNewViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    public final void setViewModel(WhatsNewViewModel whatsNewViewModel) {
        Intrinsics.checkNotNullParameter(whatsNewViewModel, "<set-?>");
        this.viewModel = whatsNewViewModel;
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ViewBindingActivityViewController
    public WhatsNewBinding bindView(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        WhatsNewBinding whatsNewBindingBind = WhatsNewBinding.bind(root);
        Intrinsics.checkNotNullExpressionValue(whatsNewBindingBind, "bind(...)");
        return whatsNewBindingBind;
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() {
        List<BulletedListItem> whatsNewItemModels = getViewModel().getWhatsNewItemModels();
        AdjustableListView adjustableListView = getBinding().listView;
        Context context = this.view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        adjustableListView.setAdapter((ListAdapter) new BulletedListDataSource(whatsNewItemModels, context));
    }

    @Override // com.cccis.framework.ui.android.ViewController, com.cccis.framework.core.android.objectModel.IDisposable
    public void dispose() {
        getBinding().listView.dispose();
        getBinding().listView.setAdapter((ListAdapter) null);
        super.dispose();
    }
}
