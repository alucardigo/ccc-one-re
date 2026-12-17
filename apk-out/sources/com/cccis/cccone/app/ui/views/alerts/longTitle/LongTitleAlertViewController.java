package com.cccis.cccone.app.ui.views.alerts.longTitle;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import androidx.compose.ui.autofill.AutofillUtils_androidKt;
import com.cccis.framework.core.android.async.UIThreadExecutor;
import com.cccis.framework.core.common.dependencyInjection.IInjector;
import com.cccis.framework.core.common.objectmodel.Action;
import com.cccis.framework.ui.android.ActivityViewController;
import com.cccis.framework.ui.android.appDialog.IDismissable;
import com.cccis.framework.ui.android.appDialog.ISupportDismissableDelegate;
import com.google.android.gms.analytics.ecommerce.Promotion;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LongTitleAlertViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u0005B\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u000f\u001a\u00020\u0010H\u0014J\b\u0010\u0011\u001a\u00020\u0010H\u0014J\b\u0010\u0012\u001a\u00020\u0010H\u0002J\b\u0010\u0013\u001a\u00020\u0010H\u0016J\u0012\u0010\u0013\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u001a\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u0012\u0010\u0017\u001a\u00020\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u0004H\u0016R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/cccis/cccone/app/ui/views/alerts/longTitle/LongTitleAlertViewController;", "Lcom/cccis/framework/ui/android/ActivityViewController;", "Landroid/app/Activity;", "Lcom/cccis/cccone/app/ui/views/alerts/longTitle/LongTitleAlertView;", "Lcom/cccis/framework/ui/android/appDialog/IDismissable;", "Lcom/cccis/framework/ui/android/appDialog/ISupportDismissableDelegate;", "activity", Promotion.ACTION_VIEW, "<init>", "(Landroid/app/Activity;Lcom/cccis/cccone/app/ui/views/alerts/longTitle/LongTitleAlertView;)V", "dismissDelegate", "autoDismissDuration", "", "shouldAutoDismiss", "", "buildObjectGraph", "", "run", "startAutoDismissTimer", "dismiss", "completion", "Lcom/cccis/framework/core/common/objectmodel/Action;", "animated", "setDismissableDelegate", "dismissable", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LongTitleAlertViewController extends ActivityViewController<Activity, LongTitleAlertView> implements IDismissable, ISupportDismissableDelegate {
    public static final int $stable = 8;
    private final int autoDismissDuration;
    private IDismissable dismissDelegate;
    private boolean shouldAutoDismiss;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LongTitleAlertViewController(Activity activity, LongTitleAlertView view) {
        super(activity, view, null, null, null, 28, null);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
        this.autoDismissDuration = AutofillUtils_androidKt.MAX_AUTOFILL_TEXT_LENGTH;
        this.shouldAutoDismiss = true;
    }

    @Override // com.cccis.framework.ui.android.ActivityViewController, com.cccis.framework.ui.android.ActivityViewControllerOld
    protected void buildObjectGraph() {
        ComponentCallbacks2 activity = getActivity();
        IInjector iInjector = activity instanceof IInjector ? (IInjector) activity : null;
        if (iInjector != null) {
            inject(this, iInjector.getDaggerComponent());
        }
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() {
        if (this.shouldAutoDismiss) {
            startAutoDismissTimer();
        }
    }

    private final void startAutoDismissTimer() {
        UIThreadExecutor.execute(new Runnable() { // from class: com.cccis.cccone.app.ui.views.alerts.longTitle.LongTitleAlertViewController$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.dismiss();
            }
        }, this.autoDismissDuration);
    }

    @Override // com.cccis.framework.ui.android.appDialog.IDismissable
    public void dismiss() {
        dismiss(null);
    }

    @Override // com.cccis.framework.ui.android.appDialog.IDismissable
    public void dismiss(Action completion) {
        dismiss(true, completion);
    }

    @Override // com.cccis.framework.ui.android.appDialog.IDismissable
    public void dismiss(boolean animated, Action completion) {
        IDismissable iDismissable = this.dismissDelegate;
        if (iDismissable != null) {
            Intrinsics.checkNotNull(iDismissable);
            iDismissable.dismiss(completion);
            this.dismissDelegate = null;
            dispose();
        }
    }

    @Override // com.cccis.framework.ui.android.appDialog.ISupportDismissableDelegate
    public void setDismissableDelegate(IDismissable dismissable) {
        this.dismissDelegate = dismissable;
    }
}
