package com.cccis.cccone.views.fastId.intro;

import android.app.Activity;
import android.view.View;
import android.widget.Button;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.cccone.databinding.FastidIntroScanBinding;
import com.google.android.gms.analytics.ecommerce.Promotion;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FastIdIntroScanViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0012B3\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0010\u0010\u0006\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0001\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\r\u001a\u00020\u000eH\u0014J\u000e\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/cccis/cccone/views/fastId/intro/FastIdIntroScanViewController;", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "Landroid/app/Activity;", "Landroid/view/View;", "activity", Promotion.ACTION_VIEW, "parent", "delegate", "Lcom/cccis/cccone/views/fastId/intro/FastIdIntroScanViewController$Delegate;", "<init>", "(Landroid/app/Activity;Landroid/view/View;Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;Lcom/cccis/cccone/views/fastId/intro/FastIdIntroScanViewController$Delegate;)V", "binding", "Lcom/cccis/cccone/databinding/FastidIntroScanBinding;", "run", "", "onGetStartedPressed", "sender", "Landroid/widget/Button;", "Delegate", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FastIdIntroScanViewController extends ActivityViewController<Activity, View> {
    public static final int $stable = 8;
    private final FastidIntroScanBinding binding;
    private final Delegate delegate;

    /* JADX INFO: compiled from: FastIdIntroScanViewController.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/fastId/intro/FastIdIntroScanViewController$Delegate;", "", "onGetStartedPressed", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Delegate {
        void onGetStartedPressed();
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FastIdIntroScanViewController(Activity activity, View view, ActivityViewController<?, ?> activityViewController, Delegate delegate) {
        super(activity, view, activityViewController);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.delegate = delegate;
        FastidIntroScanBinding fastidIntroScanBindingBind = FastidIntroScanBinding.bind(view);
        Intrinsics.checkNotNullExpressionValue(fastidIntroScanBindingBind, "bind(...)");
        this.binding = fastidIntroScanBindingBind;
        this.iconResourceId = Integer.valueOf(R.drawable.error_red_on_white);
        fastidIntroScanBindingBind.btnGetStarted.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.fastId.intro.FastIdIntroScanViewController$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                FastIdIntroScanViewController._init_$lambda$0(this.f$0, view2);
            }
        });
    }

    static final void _init_$lambda$0(FastIdIntroScanViewController fastIdIntroScanViewController, View view) {
        Button btnGetStarted = fastIdIntroScanViewController.binding.btnGetStarted;
        Intrinsics.checkNotNullExpressionValue(btnGetStarted, "btnGetStarted");
        fastIdIntroScanViewController.onGetStartedPressed(btnGetStarted);
    }

    public final void onGetStartedPressed(Button sender) {
        Intrinsics.checkNotNullParameter(sender, "sender");
        this.delegate.onGetStartedPressed();
    }
}
