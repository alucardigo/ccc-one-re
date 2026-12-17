package com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: MyAccountPhotoView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final class MyAccountPhotoViewKt$MyAccountPhotoView$1$6$2$1 implements Function0<Unit> {
    final /* synthetic */ MyAccountPhotoDelegate $delegate;

    MyAccountPhotoViewKt$MyAccountPhotoView$1$6$2$1(MyAccountPhotoDelegate myAccountPhotoDelegate) {
        this.$delegate = myAccountPhotoDelegate;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        this.$delegate.onDeletePhoto();
    }
}
