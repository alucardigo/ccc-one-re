package com.cccis.cccone.views.error;

import android.os.Bundle;
import com.cccis.cccone.app.BaseRFActivity;
import com.cccis.cccone.constants.SharedStateKeys;
import com.cccis.cccone.rfmobilex.error.ErrorReport;
import kotlin.Metadata;

/* JADX INFO: compiled from: ErrorReportActivity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014J\b\u0010\b\u001a\u00020\u0005H\u0014¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/views/error/ErrorReportActivity;", "Lcom/cccis/cccone/app/BaseRFActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ErrorReportActivity extends BaseRFActivity {
    public static final int $stable = 8;

    @Override // com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ErrorReport errorReport = (ErrorReport) getSharedStateManager().getItem(SharedStateKeys.LastCrashReportStateKey);
        if (errorReport == null) {
            finish();
            return;
        }
        ErrorReportViewController errorReportViewController = new ErrorReportViewController(this, new ErrorReportView(this, null, 0, 6, null), errorReport);
        errorReportViewController.execute();
        addDisposable(errorReportViewController);
        setContentView(errorReportViewController.getView());
    }

    @Override // com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        getSharedStateManager().removeItem(SharedStateKeys.LastCrashReportStateKey);
    }
}
