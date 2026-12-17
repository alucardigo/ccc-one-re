package com.cccis.cccone.views.workFile;

import androidx.activity.OnBackPressedCallback;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/cccis/cccone/views/workFile/WorkfileActivity$backPressedCallback$1", "Landroidx/activity/OnBackPressedCallback;", "handleOnBackPressed", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileActivity$backPressedCallback$1 extends OnBackPressedCallback {
    final /* synthetic */ WorkfileActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WorkfileActivity$backPressedCallback$1(WorkfileActivity workfileActivity) {
        super(true);
        this.this$0 = workfileActivity;
    }

    @Override // androidx.activity.OnBackPressedCallback
    public void handleOnBackPressed() {
        WorkfileLayoutViewController workfileLayoutViewController = this.this$0.workfileLayoutViewController;
        if (workfileLayoutViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("workfileLayoutViewController");
            workfileLayoutViewController = null;
        }
        if (workfileLayoutViewController.onBackPressed()) {
            return;
        }
        setEnabled(false);
        this.this$0.getOnBackPressedDispatcher().onBackPressed();
        setEnabled(true);
    }
}
