package com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto;

import android.content.DialogInterface;
import com.cccis.cccone.R;
import com.cccis.framework.ui.android.ApplicationDialog;
import kotlin.Metadata;

/* JADX INFO: compiled from: MyAccountPhotoViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016¨\u0006\u0006"}, d2 = {"com/cccis/cccone/views/navigationHub/user_profile/userProfilePhoto/MyAccountPhotoViewController$myAccountPhotoDelegate$1", "Lcom/cccis/cccone/views/navigationHub/user_profile/userProfilePhoto/MyAccountPhotoDelegate;", "onBackPressed", "", "onRetakePhoto", "onDeletePhoto", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MyAccountPhotoViewController$myAccountPhotoDelegate$1 implements MyAccountPhotoDelegate {
    final /* synthetic */ MyAccountPhotoViewController this$0;

    MyAccountPhotoViewController$myAccountPhotoDelegate$1(MyAccountPhotoViewController myAccountPhotoViewController) {
        this.this$0 = myAccountPhotoViewController;
    }

    @Override // com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto.MyAccountPhotoDelegate
    public void onBackPressed() {
        this.this$0.endForCancel();
    }

    @Override // com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto.MyAccountPhotoDelegate
    public void onRetakePhoto() {
        this.this$0.retakeProfileImage();
    }

    @Override // com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto.MyAccountPhotoDelegate
    public void onDeletePhoto() {
        ApplicationDialog applicationDialog = this.this$0.appDialog;
        int i = R.string.delete_photo;
        int i2 = R.string.cancel_all_caps;
        int i3 = R.string.delete_all_caps;
        final MyAccountPhotoViewController myAccountPhotoViewController = this.this$0;
        applicationDialog.displayNegativePositivePickerDialog(i, (CharSequence) null, i2, i3, new DialogInterface.OnClickListener() { // from class: com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto.MyAccountPhotoViewController$myAccountPhotoDelegate$1$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i4) {
                MyAccountPhotoViewController$myAccountPhotoDelegate$1.onDeletePhoto$lambda$0(myAccountPhotoViewController, dialogInterface, i4);
            }
        });
    }

    static final void onDeletePhoto$lambda$0(MyAccountPhotoViewController myAccountPhotoViewController, DialogInterface dialogInterface, int i) {
        if (i != -1) {
            return;
        }
        myAccountPhotoViewController.removeProfileImage();
    }
}
