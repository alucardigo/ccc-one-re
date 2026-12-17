package com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto;

import kotlin.Metadata;

/* JADX INFO: compiled from: IMyAccountPhotoViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/navigationHub/user_profile/userProfilePhoto/MyAccountPhotoDelegate;", "", "onRetakePhoto", "", "onDeletePhoto", "onBackPressed", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface MyAccountPhotoDelegate {
    default void onBackPressed() {
    }

    default void onDeletePhoto() {
    }

    default void onRetakePhoto() {
    }

    /* JADX INFO: compiled from: IMyAccountPhotoViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void onRetakePhoto(MyAccountPhotoDelegate myAccountPhotoDelegate) {
            MyAccountPhotoDelegate.super.onRetakePhoto();
        }

        @Deprecated
        public static void onDeletePhoto(MyAccountPhotoDelegate myAccountPhotoDelegate) {
            MyAccountPhotoDelegate.super.onDeletePhoto();
        }

        @Deprecated
        public static void onBackPressed(MyAccountPhotoDelegate myAccountPhotoDelegate) {
            MyAccountPhotoDelegate.super.onBackPressed();
        }
    }
}
