package com.cccis.cccone.views.navigationHub.user_profile.cameraPreview;

import android.graphics.Bitmap;
import androidx.compose.ui.text.AnnotatedString;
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

/* JADX INFO: compiled from: MyAccountPreviewPhotoViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\u000e\u0010\u001e\u001a\u00020\u001dH\u0096@¢\u0006\u0002\u0010\u001fJ\u0018\u0010 \u001a\u0004\u0018\u00010\n2\u0006\u0010!\u001a\u00020\u0003H\u0082@¢\u0006\u0002\u0010\"R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\"\u0010\u0010\u001a\u0004\u0018\u00010\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\n@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000eR$\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u0014@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006#"}, d2 = {"Lcom/cccis/cccone/views/navigationHub/user_profile/cameraPreview/MyAccountPreviewPhotoViewModel;", "Lcom/cccis/cccone/views/navigationHub/user_profile/cameraPreview/IMyAccountPreviewPhotoViewModel;", "previewGuid", "", "attachmentService", "Lcom/cccis/cccone/services/attachment/AttachmentService;", "<init>", "(Ljava/lang/String;Lcom/cccis/cccone/services/attachment/AttachmentService;)V", "_photoFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Landroid/graphics/Bitmap;", "photoFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getPhotoFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "value", "photo", "setPhoto", "(Landroid/graphics/Bitmap;)V", "_checkAcceptedFlow", "", "checkAcceptedFlow", "getCheckAcceptedFlow", "checkAccepted", "getCheckAccepted", "()Z", "setCheckAccepted", "(Z)V", "toggleCheckAccepted", "", "loadPreviewPhoto", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "downloadPhoto", "attachmentGuid", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MyAccountPreviewPhotoViewModel implements IMyAccountPreviewPhotoViewModel {
    public static final int $stable = 8;
    private MutableStateFlow<Boolean> _checkAcceptedFlow;
    private MutableStateFlow<Bitmap> _photoFlow;
    private final AttachmentService attachmentService;
    private boolean checkAccepted;
    private final StateFlow<Boolean> checkAcceptedFlow;
    private Bitmap photo;
    private final String previewGuid;

    /* JADX INFO: renamed from: com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoViewModel$downloadPhoto$1, reason: invalid class name */
    /* JADX INFO: compiled from: MyAccountPreviewPhotoViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoViewModel", f = "MyAccountPreviewPhotoViewModel.kt", i = {0, 1}, l = {82, 82}, m = "downloadPhoto", n = {"attachmentGuid", "attachmentGuid"}, nl = {82, 83}, s = {"L$0", "L$0"}, v = 2)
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
            return MyAccountPreviewPhotoViewModel.this.downloadPhoto(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoViewModel$loadPreviewPhoto$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MyAccountPreviewPhotoViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoViewModel", f = "MyAccountPreviewPhotoViewModel.kt", i = {}, l = {75}, m = "loadPreviewPhoto", n = {}, nl = {76}, s = {}, v = 2)
    static final class C11101 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C11101(Continuation<? super C11101> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MyAccountPreviewPhotoViewModel.this.loadPreviewPhoto(this);
        }
    }

    public MyAccountPreviewPhotoViewModel(String previewGuid, AttachmentService attachmentService) {
        Intrinsics.checkNotNullParameter(previewGuid, "previewGuid");
        Intrinsics.checkNotNullParameter(attachmentService, "attachmentService");
        this.previewGuid = previewGuid;
        this.attachmentService = attachmentService;
        this._photoFlow = StateFlowKt.MutableStateFlow(null);
        MutableStateFlow<Boolean> MutableStateFlow = StateFlowKt.MutableStateFlow(false);
        this._checkAcceptedFlow = MutableStateFlow;
        this.checkAcceptedFlow = MutableStateFlow;
    }

    @Override // com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.IMyAccountPreviewPhotoViewModel
    public /* bridge */ AnnotatedString getAnnotatedAgreementText() {
        return super.getAnnotatedAgreementText();
    }

    @Override // com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.IMyAccountPreviewPhotoViewModel
    public StateFlow<Bitmap> getPhotoFlow() {
        return this._photoFlow;
    }

    private final void setPhoto(Bitmap bitmap) {
        this.photo = bitmap;
        this._photoFlow.setValue(bitmap);
    }

    @Override // com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.IMyAccountPreviewPhotoViewModel
    public StateFlow<Boolean> getCheckAcceptedFlow() {
        return this.checkAcceptedFlow;
    }

    public final boolean getCheckAccepted() {
        return this.checkAccepted;
    }

    public final void setCheckAccepted(boolean z) {
        this.checkAccepted = z;
        this._checkAcceptedFlow.setValue(Boolean.valueOf(z));
    }

    @Override // com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.IMyAccountPreviewPhotoViewModel
    public void toggleCheckAccepted() {
        setCheckAccepted(!this.checkAccepted);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.IMyAccountPreviewPhotoViewModel
    public Object loadPreviewPhoto(Continuation<? super Unit> continuation) throws MyAccountError.DownloadPhotoError {
        C11101 c11101;
        if (continuation instanceof C11101) {
            c11101 = (C11101) continuation;
            if ((c11101.label & Integer.MIN_VALUE) != 0) {
                c11101.label -= Integer.MIN_VALUE;
            } else {
                c11101 = new C11101(continuation);
            }
        } else {
            c11101 = new C11101(continuation);
        }
        Object objDownloadPhoto = c11101.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c11101.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objDownloadPhoto);
            String str = this.previewGuid;
            c11101.L$0 = this;
            c11101.label = 1;
            objDownloadPhoto = downloadPhoto(str, c11101);
            if (objDownloadPhoto == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (MyAccountPreviewPhotoViewModel) c11101.L$0;
            ResultKt.throwOnFailure(objDownloadPhoto);
        }
        this.setPhoto((Bitmap) objDownloadPhoto);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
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
            boolean r0 = r7 instanceof com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoViewModel.AnonymousClass1
            if (r0 == 0) goto L14
            r0 = r7
            com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoViewModel$downloadPhoto$1 r0 = (com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoViewModel$downloadPhoto$1 r0 = new com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoViewModel$downloadPhoto$1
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
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.navigationHub.user_profile.cameraPreview.MyAccountPreviewPhotoViewModel.downloadPhoto(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
