package com.cccis.cccone.views.fastId.intro;

import android.app.Activity;
import android.view.View;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.google.android.gms.analytics.ecommerce.Promotion;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FastIdIntroCoverViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B+\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0010\u0010\u0006\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0001¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\t\u001a\u00020\nH\u0014¨\u0006\u000b"}, d2 = {"Lcom/cccis/cccone/views/fastId/intro/FastIdIntroCoverViewController;", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "Landroid/app/Activity;", "Landroid/view/View;", "activity", Promotion.ACTION_VIEW, "parent", "<init>", "(Landroid/app/Activity;Landroid/view/View;Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;)V", "run", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FastIdIntroCoverViewController extends ActivityViewController<Activity, View> {
    public static final int $stable = 8;

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FastIdIntroCoverViewController(Activity activity, View view, ActivityViewController<?, ?> activityViewController) {
        super(activity, view, activityViewController);
        Intrinsics.checkNotNullParameter(view, "view");
        this.iconResourceId = Integer.valueOf(R.drawable.error_red_on_white);
    }
}
