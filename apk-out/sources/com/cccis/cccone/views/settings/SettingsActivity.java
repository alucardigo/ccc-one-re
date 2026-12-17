package com.cccis.cccone.views.settings;

import android.R;
import android.os.Bundle;
import android.transition.Slide;
import com.cccis.cccone.app.BaseRFActivity;
import com.cccis.cccone.app.ui.edgeToEdge.EdgeToEdgeUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SettingsActivity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0014J+\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016¢\u0006\u0002\u0010\u0012R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/cccis/cccone/views/settings/SettingsActivity;", "Lcom/cccis/cccone/app/BaseRFActivity;", "<init>", "()V", "settingsViewController", "Lcom/cccis/cccone/views/settings/SettingsViewController;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onRequestPermissionsResult", "requestCode", "", "permissions", "", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SettingsActivity extends BaseRFActivity {
    public static final int $stable = 8;
    private SettingsViewController settingsViewController;

    @Override // com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        SettingsViewController settingsViewController = new SettingsViewController(this, new SettingsView(this));
        this.settingsViewController = settingsViewController;
        Intrinsics.checkNotNull(settingsViewController);
        settingsViewController.execute();
        SettingsViewController settingsViewController2 = this.settingsViewController;
        Intrinsics.checkNotNull(settingsViewController2);
        addDisposable(settingsViewController2);
        SettingsViewController settingsViewController3 = this.settingsViewController;
        Intrinsics.checkNotNull(settingsViewController3);
        setContentView(settingsViewController3.getView());
        getWindow().setExitTransition(new Slide(5));
        EdgeToEdgeUtil.configureSystemBarsColor$default(EdgeToEdgeUtil.INSTANCE, this, R.color.white, false, 4, null);
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        SettingsViewController settingsViewController = this.settingsViewController;
        if (settingsViewController != null) {
            Intrinsics.checkNotNull(settingsViewController);
            settingsViewController.onRequestPermissionsResult(requestCode, permissions, grantResults);
        }
    }
}
