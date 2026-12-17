package com.cccis.cccone.views.error;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.Button;
import android.widget.TextView;
import com.cccis.cccone.R;
import com.cccis.cccone.databinding.ErrorReportViewBinding;
import com.cccis.cccone.rfmobilex.error.ErrorReport;
import com.cccis.cccone.tools.ApplicationUtil;
import com.cccis.cccone.xrfmobile.core.date.LocalDateTime_ExtKt;
import com.cccis.framework.ui.widget.CCCLinearLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ErrorReportView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0018"}, d2 = {"Lcom/cccis/cccone/views/error/ErrorReportView;", "Lcom/cccis/framework/ui/widget/CCCLinearLayout;", "ctx", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/cccis/cccone/databinding/ErrorReportViewBinding;", "nameTextView", "Landroid/widget/TextView;", "getNameTextView", "()Landroid/widget/TextView;", "okButton", "Landroid/widget/Button;", "getOkButton", "()Landroid/widget/Button;", "bindErrorReport", "", "errorReport", "Lcom/cccis/cccone/rfmobilex/error/ErrorReport;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ErrorReportView extends CCCLinearLayout {
    public static final int $stable = 8;
    private final ErrorReportViewBinding binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ErrorReportView(Context ctx) {
        this(ctx, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ErrorReportView(Context ctx, AttributeSet attributeSet) {
        this(ctx, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ErrorReportView(Context ctx, AttributeSet attributeSet, int i) {
        super(ctx, attributeSet, i);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        ErrorReportViewBinding errorReportViewBindingInflate = ErrorReportViewBinding.inflate(LayoutInflater.from(ctx), this, true);
        Intrinsics.checkNotNullExpressionValue(errorReportViewBindingInflate, "inflate(...)");
        this.binding = errorReportViewBindingInflate;
    }

    public /* synthetic */ ErrorReportView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final TextView getNameTextView() {
        TextView reportNameLabel = this.binding.reportNameLabel;
        Intrinsics.checkNotNullExpressionValue(reportNameLabel, "reportNameLabel");
        return reportNameLabel;
    }

    public final Button getOkButton() {
        Button button1 = this.binding.button1;
        Intrinsics.checkNotNullExpressionValue(button1, "button1");
        return button1;
    }

    public final void bindErrorReport(ErrorReport errorReport) {
        Intrinsics.checkNotNullParameter(errorReport, "errorReport");
        String str = ApplicationUtil.getApplicationName(getContext()) + " Unexpectedly Quit at " + LocalDateTime_ExtKt.toStandardDateTimeString$default(errorReport.getCreatedDateTime(), false, 1, null);
        if (!errorReport.isCrash()) {
            str = ApplicationUtil.getApplicationName(getContext()) + " encountered an unexpected error at " + LocalDateTime_ExtKt.toStandardDateTimeString$default(errorReport.getCreatedDateTime(), false, 1, null);
            getNameTextView().setText(R.string.unexpected_report_title);
        } else {
            getNameTextView().setText(R.string.crash_report_found);
        }
        this.binding.reportDetailsLabel.setText(errorReport.getMessage());
        this.binding.reportMessageLabel.setText(str);
    }
}
