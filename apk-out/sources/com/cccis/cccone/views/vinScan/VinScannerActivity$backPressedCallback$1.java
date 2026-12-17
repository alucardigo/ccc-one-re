package com.cccis.cccone.views.vinScan;

import androidx.activity.OnBackPressedCallback;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VinScannerActivity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/cccis/cccone/views/vinScan/VinScannerActivity$backPressedCallback$1", "Landroidx/activity/OnBackPressedCallback;", "handleOnBackPressed", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VinScannerActivity$backPressedCallback$1 extends OnBackPressedCallback {
    final /* synthetic */ VinScannerActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VinScannerActivity$backPressedCallback$1(VinScannerActivity vinScannerActivity) {
        super(true);
        this.this$0 = vinScannerActivity;
    }

    @Override // androidx.activity.OnBackPressedCallback
    public void handleOnBackPressed() {
        VinScanNavigationViewController vinScanNavigationViewController = this.this$0.vinScanNavigationViewController;
        if (vinScanNavigationViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vinScanNavigationViewController");
            vinScanNavigationViewController = null;
        }
        if (vinScanNavigationViewController.onBackPressed()) {
            return;
        }
        setEnabled(false);
        this.this$0.getOnBackPressedDispatcher().onBackPressed();
        setEnabled(true);
    }
}
