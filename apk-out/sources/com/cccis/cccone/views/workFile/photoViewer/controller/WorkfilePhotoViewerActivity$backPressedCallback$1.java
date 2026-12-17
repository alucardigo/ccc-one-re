package com.cccis.cccone.views.workFile.photoViewer.controller;

import androidx.activity.OnBackPressedCallback;
import com.cccis.cccone.views.workFile.photoViewer.presenter.IWorkfilePhotoViewerPresenter;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: WorkfilePhotoViewerActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/cccis/cccone/views/workFile/photoViewer/controller/WorkfilePhotoViewerActivity$backPressedCallback$1", "Landroidx/activity/OnBackPressedCallback;", "handleOnBackPressed", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfilePhotoViewerActivity$backPressedCallback$1 extends OnBackPressedCallback {
    final /* synthetic */ WorkfilePhotoViewerActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WorkfilePhotoViewerActivity$backPressedCallback$1(WorkfilePhotoViewerActivity workfilePhotoViewerActivity) {
        super(true);
        this.this$0 = workfilePhotoViewerActivity;
    }

    @Override // androidx.activity.OnBackPressedCallback
    public void handleOnBackPressed() {
        if (this.this$0.isFinishing() || this.this$0.isDestroyed()) {
            return;
        }
        IWorkfilePhotoViewerPresenter presenter = this.this$0.getPresenter();
        final WorkfilePhotoViewerActivity workfilePhotoViewerActivity = this.this$0;
        presenter.onBackPressed(new Function0() { // from class: com.cccis.cccone.views.workFile.photoViewer.controller.WorkfilePhotoViewerActivity$backPressedCallback$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WorkfilePhotoViewerActivity$backPressedCallback$1.handleOnBackPressed$lambda$0(workfilePhotoViewerActivity, this);
            }
        });
    }

    static final Unit handleOnBackPressed$lambda$0(WorkfilePhotoViewerActivity workfilePhotoViewerActivity, WorkfilePhotoViewerActivity$backPressedCallback$1 workfilePhotoViewerActivity$backPressedCallback$1) {
        workfilePhotoViewerActivity.updatePhotoViewerResult();
        workfilePhotoViewerActivity$backPressedCallback$1.setEnabled(false);
        workfilePhotoViewerActivity.getOnBackPressedDispatcher().onBackPressed();
        workfilePhotoViewerActivity$backPressedCallback$1.setEnabled(true);
        return Unit.INSTANCE;
    }
}
