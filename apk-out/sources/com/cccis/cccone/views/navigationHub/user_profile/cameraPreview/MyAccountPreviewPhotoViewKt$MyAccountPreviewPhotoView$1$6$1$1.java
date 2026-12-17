package com.cccis.cccone.views.navigationHub.user_profile.cameraPreview;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: MyAccountPreviewPhotoView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final class MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$6$1$1 implements Function1<Boolean, Unit> {
    final /* synthetic */ MyAccountPreviewPhotoDelegate $delegate;

    MyAccountPreviewPhotoViewKt$MyAccountPreviewPhotoView$1$6$1$1(MyAccountPreviewPhotoDelegate myAccountPreviewPhotoDelegate) {
        this.$delegate = myAccountPreviewPhotoDelegate;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        this.$delegate.onCheckChanged();
    }
}
