package com.cccis.cccone.views.error;

import android.app.Activity;
import android.view.View;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.cccone.rfmobilex.error.ErrorReport;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.ui.android.Overlay;
import com.google.android.gms.analytics.ecommerce.Promotion;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ErrorReportDialogViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0012\u001a\u00020\u0013H\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/cccis/cccone/views/error/ErrorReportDialogViewController;", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "Landroid/app/Activity;", "Lcom/cccis/cccone/views/error/ErrorReportDialogView;", "activity", Promotion.ACTION_VIEW, "errorReport", "Lcom/cccis/cccone/rfmobilex/error/ErrorReport;", "<init>", "(Landroid/app/Activity;Lcom/cccis/cccone/views/error/ErrorReportDialogView;Lcom/cccis/cccone/rfmobilex/error/ErrorReport;)V", "getErrorReport", "()Lcom/cccis/cccone/rfmobilex/error/ErrorReport;", "overlay", "Lcom/cccis/framework/ui/android/Overlay;", "getOverlay", "()Lcom/cccis/framework/ui/android/Overlay;", "setOverlay", "(Lcom/cccis/framework/ui/android/Overlay;)V", "run", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ErrorReportDialogViewController extends ActivityViewController<Activity, ErrorReportDialogView> {
    public static final int $stable = 8;
    private final ErrorReport errorReport;
    private Overlay overlay;

    public final ErrorReport getErrorReport() {
        return this.errorReport;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ErrorReportDialogViewController(Activity activity, ErrorReportDialogView view, ErrorReport errorReport) {
        super(activity, view);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(errorReport, "errorReport");
        this.errorReport = errorReport;
    }

    public final Overlay getOverlay() {
        return this.overlay;
    }

    public final void setOverlay(Overlay overlay) {
        this.overlay = overlay;
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() throws IOException {
        Tracer.traceDebug("displaying crash report...", new Object[0]);
        ((ErrorReportDialogView) this.view).bindErrorReport(this.errorReport);
        ((ErrorReportDialogView) this.view).getOkButton().setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.error.ErrorReportDialogViewController$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ErrorReportDialogViewController.run$lambda$0(this.f$0, view);
            }
        });
    }

    static final void run$lambda$0(ErrorReportDialogViewController errorReportDialogViewController, View view) {
        Overlay overlay = errorReportDialogViewController.overlay;
        if (overlay != null) {
            overlay.dismiss();
        }
    }
}
