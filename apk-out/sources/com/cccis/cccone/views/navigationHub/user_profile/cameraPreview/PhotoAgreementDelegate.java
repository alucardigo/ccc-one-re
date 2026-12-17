package com.cccis.cccone.views.navigationHub.user_profile.cameraPreview;

import kotlin.Metadata;

/* JADX INFO: compiled from: MyAccountPhotoAgreementView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/navigationHub/user_profile/cameraPreview/PhotoAgreementDelegate;", "", "onNavBack", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PhotoAgreementDelegate {
    default void onNavBack() {
    }

    /* JADX INFO: compiled from: MyAccountPhotoAgreementView.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void onNavBack(PhotoAgreementDelegate photoAgreementDelegate) {
            PhotoAgreementDelegate.super.onNavBack();
        }
    }
}
