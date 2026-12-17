package com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto;

import android.graphics.Bitmap;
import androidx.autofill.HintConstants;
import com.cccis.cccone.services.attachment.AttachmentService;
import com.cccis.cccone.views.myAccount.viewmodel.MyAccountError;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: IMyAccountPhotoViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u0016\u001a\u00020\u0017H\u0096@¢\u0006\u0002\u0010\u0018J\u0018\u0010\u0019\u001a\u0004\u0018\u00010\r2\u0006\u0010\u001a\u001a\u00020\u0003H\u0086@¢\u0006\u0002\u0010\u001bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\"\u0010\u0013\u001a\u0004\u0018\u00010\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\r@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b\u0014\u0010\u0015¨\u0006\u001c"}, d2 = {"Lcom/cccis/cccone/views/navigationHub/user_profile/userProfilePhoto/MyAccountPhotoViewModel;", "Lcom/cccis/cccone/views/navigationHub/user_profile/userProfilePhoto/IMyAccountPhotoViewModel;", HintConstants.AUTOFILL_HINT_USERNAME, "", "profileGuid", "attachmentService", "Lcom/cccis/cccone/services/attachment/AttachmentService;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/services/attachment/AttachmentService;)V", "getUsername", "()Ljava/lang/String;", "_photoFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Landroid/graphics/Bitmap;", "photoFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getPhotoFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "value", "photo", "setPhoto", "(Landroid/graphics/Bitmap;)V", "loadUserProfilePhoto", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "downloadPhoto", "attachmentGuid", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MyAccountPhotoViewModel implements IMyAccountPhotoViewModel {
    public static final int $stable = 8;
    private MutableStateFlow<Bitmap> _photoFlow;
    private final AttachmentService attachmentService;
    private Bitmap photo;
    private final String profileGuid;
    private final String username;

    /* JADX INFO: renamed from: com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto.MyAccountPhotoViewModel$downloadPhoto$1, reason: invalid class name */
    /* JADX INFO: compiled from: IMyAccountPhotoViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto.MyAccountPhotoViewModel", f = "IMyAccountPhotoViewModel.kt", i = {0, 1}, l = {43, 43}, m = "downloadPhoto", n = {"attachmentGuid", "attachmentGuid"}, nl = {43, 44}, s = {"L$0", "L$0"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MyAccountPhotoViewModel.this.downloadPhoto(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto.MyAccountPhotoViewModel$loadUserProfilePhoto$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: IMyAccountPhotoViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto.MyAccountPhotoViewModel", f = "IMyAccountPhotoViewModel.kt", i = {}, l = {36}, m = "loadUserProfilePhoto", n = {}, nl = {37}, s = {}, v = 2)
    static final class C11121 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C11121(Continuation<? super C11121> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MyAccountPhotoViewModel.this.loadUserProfilePhoto(this);
        }
    }

    public MyAccountPhotoViewModel(String username, String profileGuid, AttachmentService attachmentService) {
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(profileGuid, "profileGuid");
        Intrinsics.checkNotNullParameter(attachmentService, "attachmentService");
        this.username = username;
        this.profileGuid = profileGuid;
        this.attachmentService = attachmentService;
        this._photoFlow = StateFlowKt.MutableStateFlow(null);
    }

    @Override // com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto.IMyAccountPhotoViewModel
    public String getUsername() {
        return this.username;
    }

    @Override // com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto.IMyAccountPhotoViewModel
    public StateFlow<Bitmap> getPhotoFlow() {
        return this._photoFlow;
    }

    private final void setPhoto(Bitmap bitmap) {
        this.photo = bitmap;
        this._photoFlow.setValue(bitmap);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto.IMyAccountPhotoViewModel
    public Object loadUserProfilePhoto(Continuation<? super Unit> continuation) throws MyAccountError.DownloadPhotoError {
        C11121 c11121;
        if (continuation instanceof C11121) {
            c11121 = (C11121) continuation;
            if ((c11121.label & Integer.MIN_VALUE) != 0) {
                c11121.label -= Integer.MIN_VALUE;
            } else {
                c11121 = new C11121(continuation);
            }
        } else {
            c11121 = new C11121(continuation);
        }
        Object objDownloadPhoto = c11121.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c11121.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objDownloadPhoto);
            String str = this.profileGuid;
            c11121.L$0 = this;
            c11121.label = 1;
            objDownloadPhoto = downloadPhoto(str, c11121);
            if (objDownloadPhoto == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (MyAccountPhotoViewModel) c11121.L$0;
            ResultKt.throwOnFailure(objDownloadPhoto);
        }
        this.setPhoto((Bitmap) objDownloadPhoto);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006d, code lost:
    
        if (r7 == r1) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object downloadPhoto(java.lang.String r6, kotlin.coroutines.Continuation<? super android.graphics.Bitmap> r7) throws com.cccis.cccone.views.myAccount.viewmodel.MyAccountError.DownloadPhotoError {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto.MyAccountPhotoViewModel.AnonymousClass1
            if (r0 == 0) goto L14
            r0 = r7
            com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto.MyAccountPhotoViewModel$downloadPhoto$1 r0 = (com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto.MyAccountPhotoViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto.MyAccountPhotoViewModel$downloadPhoto$1 r0 = new com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto.MyAccountPhotoViewModel$downloadPhoto$1
            r0.<init>(r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L42
            if (r2 == r4) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r5 = r0.L$0
            java.lang.String r5 = (java.lang.String) r5
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L73
            goto L70
        L31:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L39:
            java.lang.Object r5 = r0.L$0
            r6 = r5
            java.lang.String r6 = (java.lang.String) r6
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L73
            goto L5f
        L42:
            kotlin.ResultKt.throwOnFailure(r7)
            r7 = r6
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7
            boolean r7 = kotlin.text.StringsKt.isBlank(r7)
            if (r7 != 0) goto L7c
            com.cccis.cccone.services.attachment.AttachmentService r5 = r5.attachmentService     // Catch: java.lang.Exception -> L73
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)     // Catch: java.lang.Exception -> L73
            r0.L$0 = r7     // Catch: java.lang.Exception -> L73
            r0.label = r4     // Catch: java.lang.Exception -> L73
            java.lang.Object r7 = r5.downloadBitmapAsync(r6, r0)     // Catch: java.lang.Exception -> L73
            if (r7 != r1) goto L5f
            goto L6f
        L5f:
            kotlinx.coroutines.Deferred r7 = (kotlinx.coroutines.Deferred) r7     // Catch: java.lang.Exception -> L73
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)     // Catch: java.lang.Exception -> L73
            r0.L$0 = r5     // Catch: java.lang.Exception -> L73
            r0.label = r3     // Catch: java.lang.Exception -> L73
            java.lang.Object r7 = r7.await(r0)     // Catch: java.lang.Exception -> L73
            if (r7 != r1) goto L70
        L6f:
            return r1
        L70:
            android.graphics.Bitmap r7 = (android.graphics.Bitmap) r7     // Catch: java.lang.Exception -> L73
            return r7
        L73:
            r5 = move-exception
            com.cccis.cccone.views.myAccount.viewmodel.MyAccountError$DownloadPhotoError r6 = new com.cccis.cccone.views.myAccount.viewmodel.MyAccountError$DownloadPhotoError
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            r6.<init>(r5)
            throw r6
        L7c:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.navigationHub.user_profile.userProfilePhoto.MyAccountPhotoViewModel.downloadPhoto(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
