package com.cccis.cccone.views.navigationHub.user_profile;

import com.cccis.cccone.app.UserSessionScope;
import com.cccis.cccone.modules.authentication.AuthenticationResponseProvider;
import com.cccis.cccone.p002domainobjects.AttachmentType;
import com.cccis.cccone.p002domainobjects.AttachmentUploadRequest;
import com.cccis.cccone.p002domainobjects.AuthenticationResponse;
import com.cccis.cccone.p002domainobjects.ServiceWriterPhotoUpsertRequest;
import com.cccis.cccone.services.attachment.AttachmentService;
import com.cccis.cccone.services.user_profile_service.UserProfileService;
import com.cccis.cccone.views.myAccount.viewmodel.MyAccountError;
import com.cccis.framework.core.common.api.Tracer;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: UserProfileViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@UserSessionScope
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u0000 (2\u00020\u0001:\u0001(B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\"J\u000e\u0010#\u001a\u00020 H\u0086@¢\u0006\u0002\u0010$J\u0016\u0010%\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u000bH\u0082@¢\u0006\u0002\u0010\"J\u0012\u0010&\u001a\u00020 2\b\u0010'\u001a\u0004\u0018\u00010\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\r\"\u0004\b\u0017\u0010\u000fR\u001a\u0010\u0018\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\r\"\u0004\b\u001a\u0010\u000fR\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001d\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0012\"\u0004\b\u001e\u0010\u0014¨\u0006)"}, d2 = {"Lcom/cccis/cccone/views/navigationHub/user_profile/UserProfileViewModel;", "", "attachmentService", "Lcom/cccis/cccone/services/attachment/AttachmentService;", "userProfileService", "Lcom/cccis/cccone/services/user_profile_service/UserProfileService;", "authenticationResponseProvider", "Lcom/cccis/cccone/modules/authentication/AuthenticationResponseProvider;", "<init>", "(Lcom/cccis/cccone/services/attachment/AttachmentService;Lcom/cccis/cccone/services/user_profile_service/UserProfileService;Lcom/cccis/cccone/modules/authentication/AuthenticationResponseProvider;)V", "profileGuid", "", "getProfileGuid", "()Ljava/lang/String;", "setProfileGuid", "(Ljava/lang/String;)V", "isProfileImageSet", "", "()Z", "setProfileImageSet", "(Z)V", "displayName", "getDisplayName", "setDisplayName", "repairerName", "getRepairerName", "setRepairerName", "workerID", "", "isRetake", "setRetake", "saveImageAsync", "", "guid", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeImageAsync", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uploadNewImageAsync", "updateCachedAuthenticationResponse", "attachmentGuid", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UserProfileViewModel {
    public static final int DELETE_RESULT = 913;
    public static final int PHOTO_VIEWER_REQUEST = 909;
    public static final int RETAKE_RESULT = 911;
    public static final String USER_PROFILE_VM_KEY = "UserProfileViewModel";
    private final AttachmentService attachmentService;
    private final AuthenticationResponseProvider authenticationResponseProvider;
    private String displayName;
    private boolean isProfileImageSet;
    private boolean isRetake;
    private String profileGuid;
    private String repairerName;
    private final UserProfileService userProfileService;
    private final int workerID;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.cccis.cccone.views.navigationHub.user_profile.UserProfileViewModel$saveImageAsync$1, reason: invalid class name */
    /* JADX INFO: compiled from: UserProfileViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.navigationHub.user_profile.UserProfileViewModel", f = "UserProfileViewModel.kt", i = {0, 0, 0, 1, 1, 1}, l = {57, 61}, m = "saveImageAsync", n = {"guid", "bitmap", "requestWorkerId", "guid", "bitmap", "requestWorkerId"}, nl = {58, 62}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "I$0"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserProfileViewModel.this.saveImageAsync(null, this);
        }
    }

    @Inject
    public UserProfileViewModel(AttachmentService attachmentService, UserProfileService userProfileService, AuthenticationResponseProvider authenticationResponseProvider) {
        Intrinsics.checkNotNullParameter(attachmentService, "attachmentService");
        Intrinsics.checkNotNullParameter(userProfileService, "userProfileService");
        Intrinsics.checkNotNullParameter(authenticationResponseProvider, "authenticationResponseProvider");
        this.attachmentService = attachmentService;
        this.userProfileService = userProfileService;
        this.authenticationResponseProvider = authenticationResponseProvider;
        AuthenticationResponse authenticationResponseRequireAuthenticationResponse = authenticationResponseProvider.requireAuthenticationResponse();
        Intrinsics.checkNotNullExpressionValue(authenticationResponseRequireAuthenticationResponse, "requireAuthenticationResponse(...)");
        this.workerID = authenticationResponseRequireAuthenticationResponse.workerID;
        this.profileGuid = authenticationResponseRequireAuthenticationResponse.workerAttachmentGuid;
        String displayName = authenticationResponseRequireAuthenticationResponse.displayName;
        Intrinsics.checkNotNullExpressionValue(displayName, "displayName");
        this.displayName = displayName;
        String name = authenticationResponseRequireAuthenticationResponse.repairer.name;
        Intrinsics.checkNotNullExpressionValue(name, "name");
        this.repairerName = name;
    }

    public final String getProfileGuid() {
        return this.profileGuid;
    }

    public final void setProfileGuid(String str) {
        this.profileGuid = str;
    }

    /* JADX INFO: renamed from: isProfileImageSet, reason: from getter */
    public final boolean getIsProfileImageSet() {
        return this.isProfileImageSet;
    }

    public final void setProfileImageSet(boolean z) {
        this.isProfileImageSet = z;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final void setDisplayName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.displayName = str;
    }

    public final String getRepairerName() {
        return this.repairerName;
    }

    public final void setRepairerName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.repairerName = str;
    }

    /* JADX INFO: renamed from: isRetake, reason: from getter */
    public final boolean getIsRetake() {
        return this.isRetake;
    }

    public final void setRetake(boolean z) {
        this.isRetake = z;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00ae, code lost:
    
        if (uploadNewImageAsync(r10, r0) == r1) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object saveImageAsync(java.lang.String r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) throws com.cccis.framework.core.common.exceptions.CCCException {
        /*
            Method dump skipped, instruction units count: 221
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.navigationHub.user_profile.UserProfileViewModel.saveImageAsync(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.navigationHub.user_profile.UserProfileViewModel$removeImageAsync$2, reason: invalid class name */
    /* JADX INFO: compiled from: UserProfileViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.navigationHub.user_profile.UserProfileViewModel$removeImageAsync$2", f = "UserProfileViewModel.kt", i = {0}, l = {71}, m = "invokeSuspend", n = {"requestWorkerId"}, nl = {74}, s = {"I$0"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int I$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UserProfileViewModel.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws MyAccountError.DeletePhotoError {
            int i;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                Tracer.traceInfo("removing profile image", new Object[0]);
                int i3 = UserProfileViewModel.this.workerID;
                try {
                    this.I$0 = i3;
                    this.label = 1;
                    if (UserProfileViewModel.this.userProfileService.upsertImageAsync(new ServiceWriterPhotoUpsertRequest(null, i3), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    i = i3;
                } catch (Exception e) {
                    e = e;
                    i = i3;
                    Exception exc = e;
                    Tracer.traceError(exc, "Failed to delete service writer photo for worker-id=" + i, new Object[0]);
                    throw new MyAccountError.DeletePhotoError(exc);
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i = this.I$0;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Exception e2) {
                    e = e2;
                    Exception exc2 = e;
                    Tracer.traceError(exc2, "Failed to delete service writer photo for worker-id=" + i, new Object[0]);
                    throw new MyAccountError.DeletePhotoError(exc2);
                }
            }
            Tracer.traceDebug("successfully completed service-writer-photo-upsert-request to clear profile image for worker-id=" + i, new Object[0]);
            if (UserProfileViewModel.this.getProfileGuid() != null) {
                AttachmentService attachmentService = UserProfileViewModel.this.attachmentService;
                String profileGuid = UserProfileViewModel.this.getProfileGuid();
                Intrinsics.checkNotNull(profileGuid);
                if (attachmentService.removeCachedBitmap(profileGuid, false)) {
                    Tracer.traceDebug("removed profile  image from bitmap-cache", new Object[0]);
                }
            }
            UserProfileViewModel.this.setProfileGuid(null);
            UserProfileViewModel.this.setProfileImageSet(false);
            UserProfileViewModel.this.updateCachedAuthenticationResponse(null);
            return Unit.INSTANCE;
        }
    }

    public final Object removeImageAsync(Continuation<? super Unit> continuation) throws MyAccountError.DeletePhotoError {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.navigationHub.user_profile.UserProfileViewModel$uploadNewImageAsync$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserProfileViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.navigationHub.user_profile.UserProfileViewModel$uploadNewImageAsync$2", f = "UserProfileViewModel.kt", i = {}, l = {97}, m = "invokeSuspend", n = {}, nl = {103}, s = {}, v = 2)
    static final class C11082 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ String $guid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11082(String str, Continuation<? super C11082> continuation) {
            super(2, continuation);
            this.$guid = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UserProfileViewModel.this.new C11082(this.$guid, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((C11082) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            Tracer.traceDebug("uploading new profile image for worker-id=%s with guid=%s", Boxing.boxInt(UserProfileViewModel.this.workerID), this.$guid);
            this.label = 1;
            Object objUploadAttachmentAsync = UserProfileViewModel.this.attachmentService.uploadAttachmentAsync(new AttachmentUploadRequest(this.$guid, "jpeg", AttachmentType.Photo, null, 8, null), this);
            return objUploadAttachmentAsync == coroutine_suspended ? coroutine_suspended : objUploadAttachmentAsync;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object uploadNewImageAsync(String str, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C11082(str, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateCachedAuthenticationResponse(String attachmentGuid) {
        AuthenticationResponse authenticationResponseRequireAuthenticationResponse = this.authenticationResponseProvider.requireAuthenticationResponse();
        Intrinsics.checkNotNullExpressionValue(authenticationResponseRequireAuthenticationResponse, "requireAuthenticationResponse(...)");
        authenticationResponseRequireAuthenticationResponse.workerAttachmentGuid = attachmentGuid;
        this.authenticationResponseProvider.clear();
        this.authenticationResponseProvider.setAuthenticationResponse(authenticationResponseRequireAuthenticationResponse);
    }
}
