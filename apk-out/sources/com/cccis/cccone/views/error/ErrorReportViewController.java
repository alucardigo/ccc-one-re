package com.cccis.cccone.views.error;

import android.app.Activity;
import android.view.View;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.cccone.rfmobilex.error.ErrorReport;
import com.cccis.framework.core.common.api.Tracer;
import com.google.android.gms.analytics.ecommerce.Promotion;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ErrorReportViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u000f\u001a\u00020\u0010H\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/cccis/cccone/views/error/ErrorReportViewController;", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "Landroid/app/Activity;", "Lcom/cccis/cccone/views/error/ErrorReportView;", "activity", Promotion.ACTION_VIEW, "errorReport", "Lcom/cccis/cccone/rfmobilex/error/ErrorReport;", "<init>", "(Landroid/app/Activity;Lcom/cccis/cccone/views/error/ErrorReportView;Lcom/cccis/cccone/rfmobilex/error/ErrorReport;)V", "getErrorReport", "()Lcom/cccis/cccone/rfmobilex/error/ErrorReport;", "errorReportView", "getErrorReportView", "()Lcom/cccis/cccone/views/error/ErrorReportView;", "run", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ErrorReportViewController extends ActivityViewController<Activity, ErrorReportView> {
    public static final int $stable = 8;
    private final ErrorReport errorReport;

    public final ErrorReport getErrorReport() {
        return this.errorReport;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ErrorReportViewController(Activity activity, ErrorReportView view, ErrorReport errorReport) {
        super(activity, view);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(errorReport, "errorReport");
        this.errorReport = errorReport;
    }

    private final ErrorReportView getErrorReportView() {
        TView tview = this.view;
        Intrinsics.checkNotNull(tview);
        return (ErrorReportView) tview;
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() {
        Tracer.traceDebug("displaying crash report...", new Object[0]);
        getErrorReportView().bindErrorReport(this.errorReport);
        getErrorReportView().getOkButton().setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.error.ErrorReportViewController$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.activity.finish();
            }
        });
    }
}
