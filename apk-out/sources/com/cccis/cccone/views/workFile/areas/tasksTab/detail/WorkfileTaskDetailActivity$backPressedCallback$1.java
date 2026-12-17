package com.cccis.cccone.views.workFile.areas.tasksTab.detail;

import androidx.activity.OnBackPressedCallback;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileTaskDetailActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/cccis/cccone/views/workFile/areas/tasksTab/detail/WorkfileTaskDetailActivity$backPressedCallback$1", "Landroidx/activity/OnBackPressedCallback;", "handleOnBackPressed", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileTaskDetailActivity$backPressedCallback$1 extends OnBackPressedCallback {
    final /* synthetic */ WorkfileTaskDetailActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WorkfileTaskDetailActivity$backPressedCallback$1(WorkfileTaskDetailActivity workfileTaskDetailActivity) {
        super(true);
        this.this$0 = workfileTaskDetailActivity;
    }

    @Override // androidx.activity.OnBackPressedCallback
    public void handleOnBackPressed() {
        this.this$0.backPressed = true;
        TaskEditMode value = this.this$0.getViewModel().getTaskEditModeObservable().getValue();
        Intrinsics.checkNotNull(value);
        TaskEditMode taskEditMode = TaskEditMode.New;
        WorkfileTaskDetailActivity workfileTaskDetailActivity = this.this$0;
        if (value == taskEditMode) {
            workfileTaskDetailActivity.modeNewBackPressed();
        } else {
            workfileTaskDetailActivity.modeEditBackPressed();
        }
    }
}
