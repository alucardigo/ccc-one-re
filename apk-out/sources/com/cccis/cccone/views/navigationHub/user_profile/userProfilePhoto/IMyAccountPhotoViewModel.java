package com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto;

import android.graphics.Bitmap;
import androidx.autofill.HintConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: IMyAccountPhotoViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u000b\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010\rR\u001a\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0012\u0010\u0007\u001a\u00020\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/navigationHub/user_profile/userProfilePhoto/IMyAccountPhotoViewModel;", "", "photoFlow", "Lkotlinx/coroutines/flow/StateFlow;", "Landroid/graphics/Bitmap;", "getPhotoFlow", "()Lkotlinx/coroutines/flow/StateFlow;", HintConstants.AUTOFILL_HINT_USERNAME, "", "getUsername", "()Ljava/lang/String;", "loadUserProfilePhoto", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IMyAccountPhotoViewModel {
    StateFlow<Bitmap> getPhotoFlow();

    String getUsername();

    default Object loadUserProfilePhoto(Continuation<? super Unit> continuation) {
        return loadUserProfilePhoto$suspendImpl(this, continuation);
    }

    /* JADX INFO: compiled from: IMyAccountPhotoViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static Object loadUserProfilePhoto(IMyAccountPhotoViewModel iMyAccountPhotoViewModel, Continuation<? super Unit> continuation) {
            return IMyAccountPhotoViewModel.super.loadUserProfilePhoto(continuation);
        }
    }

    static /* synthetic */ Object loadUserProfilePhoto$suspendImpl(IMyAccountPhotoViewModel iMyAccountPhotoViewModel, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }
}
