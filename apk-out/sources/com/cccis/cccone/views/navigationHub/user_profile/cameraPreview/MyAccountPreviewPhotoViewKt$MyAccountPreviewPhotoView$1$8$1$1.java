package com.cccis.cccone.views.navigationHub.user_profile.cameraPreview;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: MyAccountPreviewPhotoView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final class MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$8$1$1 implements Function0<Unit> {
    final /* synthetic */ MyAccountPreviewPhotoDelegate $delegate;

    MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$8$1$1(MyAccountPreviewPhotoDelegate myAccountPreviewPhotoDelegate) {
        this.$delegate = myAccountPreviewPhotoDelegate;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        this.$delegate.onCancel();
    }
}
