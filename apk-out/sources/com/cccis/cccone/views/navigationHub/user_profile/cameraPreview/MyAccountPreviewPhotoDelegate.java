package com.cccis.cccone.views.navigationHub.user_profile.cameraPreview;

import kotlin.Metadata;

/* JADX INFO: compiled from: MyAccountPreviewPhotoViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/navigationHub/user_profile/cameraPreview/MyAccountPreviewPhotoDelegate;", "", "onCancel", "", "onAccept", "onCheckChanged", "onViewReleaseTerms", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface MyAccountPreviewPhotoDelegate {
    default void onAccept() {
    }

    default void onCancel() {
    }

    default void onCheckChanged() {
    }

    default void onViewReleaseTerms() {
    }

    /* JADX INFO: compiled from: MyAccountPreviewPhotoViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void onCancel(MyAccountPreviewPhotoDelegate myAccountPreviewPhotoDelegate) {
            MyAccountPreviewPhotoDelegate.super.onCancel();
        }

        @Deprecated
        public static void onAccept(MyAccountPreviewPhotoDelegate myAccountPreviewPhotoDelegate) {
            MyAccountPreviewPhotoDelegate.super.onAccept();
        }

        @Deprecated
        public static void onCheckChanged(MyAccountPreviewPhotoDelegate myAccountPreviewPhotoDelegate) {
            MyAccountPreviewPhotoDelegate.super.onCheckChanged();
        }

        @Deprecated
        public static void onViewReleaseTerms(MyAccountPreviewPhotoDelegate myAccountPreviewPhotoDelegate) {
            MyAccountPreviewPhotoDelegate.super.onViewReleaseTerms();
        }
    }
}
