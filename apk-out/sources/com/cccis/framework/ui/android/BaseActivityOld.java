package com.cccis.framework.ui.android;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

/* JADX INFO: loaded from: classes7.dex */
public abstract class BaseActivityOld extends AppCompatActivity {
    protected int defaultInputMode;
    protected int enterTransition = -1;
    protected int exitTransition = -1;

    protected boolean isImmersiveModeEnabled() {
        return false;
    }

    protected boolean isStickyImmersiveModeEnabled() {
        return false;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        configureImmersiveMode(z);
    }

    private void configureImmersiveMode(boolean z) {
        if (z && isImmersiveModeEnabled()) {
            getWindow().getDecorView().setSystemUiVisibility(isStickyImmersiveModeEnabled() ? 5894 : 1798);
        }
    }

    public void setExitTransitions(int i, int i2) {
        this.exitTransition = i;
        this.enterTransition = i2;
    }

    protected void setTransitionAnimations() {
        int i;
        int i2 = this.enterTransition;
        if (i2 == -1 || (i = this.exitTransition) == -1) {
            return;
        }
        overridePendingTransition(i2, i);
    }

    protected void setupExitTransitions(Bundle bundle) {
        this.enterTransition = bundle.get(UINavigator.SUBSQ_ENTER_TRANS_RES) != null ? ((Integer) bundle.get(UINavigator.SUBSQ_ENTER_TRANS_RES)).intValue() : -1;
        this.exitTransition = bundle.get(UINavigator.SUBSQ_EXIT_TRANS_RES) != null ? ((Integer) bundle.get(UINavigator.SUBSQ_EXIT_TRANS_RES)).intValue() : -1;
    }

    protected void saveExitTransitions(Bundle bundle) {
        int iIntValue = bundle.get(UINavigator.SUBSQ_ENTER_TRANS_RES) != null ? ((Integer) bundle.get(UINavigator.SUBSQ_ENTER_TRANS_RES)).intValue() : -1;
        int iIntValue2 = bundle.get(UINavigator.SUBSQ_EXIT_TRANS_RES) != null ? ((Integer) bundle.get(UINavigator.SUBSQ_EXIT_TRANS_RES)).intValue() : -1;
        if (iIntValue == -1 || iIntValue2 == -1) {
            return;
        }
        bundle.putInt(UINavigator.SUBSQ_ENTER_TRANS_RES, iIntValue);
        bundle.putInt(UINavigator.SUBSQ_EXIT_TRANS_RES, iIntValue2);
    }

    public int getDefaultInputMode() {
        return this.defaultInputMode;
    }

    public void setDefaultInputMode(int i) {
        this.defaultInputMode = i;
    }
}
