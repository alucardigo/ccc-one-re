package com.cccis.cccone.views.navigationHub.user_profile.cameraPreview;

import com.cccis.cccone.views.navigationHub.user_profile.UserProfileViewModel;
import com.cccis.framework.core.common.exceptions.CCCException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UserProfileCameraPreviewViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/cccis/cccone/views/navigationHub/user_profile/cameraPreview/UserProfileCameraPreviewViewModel;", "", "guid", "", "userProfileViewModel", "Lcom/cccis/cccone/views/navigationHub/user_profile/UserProfileViewModel;", "<init>", "(Ljava/lang/String;Lcom/cccis/cccone/views/navigationHub/user_profile/UserProfileViewModel;)V", "getGuid", "()Ljava/lang/String;", "getUserProfileViewModel", "()Lcom/cccis/cccone/views/navigationHub/user_profile/UserProfileViewModel;", "saveImageAsync", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UserProfileCameraPreviewViewModel {
    public static final String agreementText = "I agree to the Name, Image and Likeness Release, available here. I have the rights to publish these images and grant CCC the right to use and publish them as specifically described in the Name, Image, and Likeness Release.";
    public static final String clickableSubstring = "available here";
    private final String guid;
    private final UserProfileViewModel userProfileViewModel;
    public static final int $stable = 8;

    public UserProfileCameraPreviewViewModel(String guid, UserProfileViewModel userProfileViewModel) {
        Intrinsics.checkNotNullParameter(guid, "guid");
        Intrinsics.checkNotNullParameter(userProfileViewModel, "userProfileViewModel");
        this.guid = guid;
        this.userProfileViewModel = userProfileViewModel;
    }

    public final String getGuid() {
        return this.guid;
    }

    public final UserProfileViewModel getUserProfileViewModel() {
        return this.userProfileViewModel;
    }

    public final Object saveImageAsync(Continuation<? super Unit> continuation) throws CCCException {
        Object objSaveImageAsync = this.userProfileViewModel.saveImageAsync(this.guid, continuation);
        return objSaveImageAsync == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSaveImageAsync : Unit.INSTANCE;
    }
}
