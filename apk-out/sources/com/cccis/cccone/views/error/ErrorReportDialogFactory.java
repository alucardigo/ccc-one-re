package com.cccis.cccone.views.error;

import android.content.Context;
import com.cccis.cccone.app.BaseRFActivity;
import com.cccis.cccone.rfmobilex.error.ErrorReport;
import com.cccis.framework.core.android.tools.ContextUtil;
import com.cccis.framework.ui.android.Overlay;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ErrorReportDialogFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/cccis/cccone/views/error/ErrorReportDialogFactory;", "", "ctx", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "displayErrorReport", "Lcom/cccis/framework/ui/android/Overlay;", "errorReport", "Lcom/cccis/cccone/rfmobilex/error/ErrorReport;", "activity", "Lcom/cccis/cccone/app/BaseRFActivity;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ErrorReportDialogFactory {
    public static final int $stable = 8;
    private final Context ctx;

    public ErrorReportDialogFactory(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.ctx = ctx;
    }

    public final Overlay displayErrorReport(ErrorReport errorReport, BaseRFActivity activity) {
        Intrinsics.checkNotNullParameter(errorReport, "errorReport");
        Intrinsics.checkNotNullParameter(activity, "activity");
        ErrorReportDialogViewController errorReportDialogViewController = new ErrorReportDialogViewController(activity, new ErrorReportDialogView(activity, null, 0, 6, null), errorReport);
        Overlay overlay = new Overlay(this.ctx);
        overlay.setTapToDismiss(true);
        overlay.setContentView(errorReportDialogViewController.getView());
        errorReportDialogViewController.setOverlay(overlay);
        if (ContextUtil.isContextValid(this.ctx)) {
            errorReportDialogViewController.execute();
            overlay.show();
        }
        return overlay;
    }
}
