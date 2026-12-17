package com.cccis.cccone.app.camera;

import android.content.DialogInterface;
import android.content.Intent;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.cccis.cccone.R;
import com.cccis.cccone.constants.SettingKeys;
import com.cccis.cccone.p002domainobjects.AttachmentClassificationType;
import com.cccis.framework.camera.CameraActivity;
import com.cccis.framework.camera.CameraActivityKt;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import com.cccis.framework.core.common.serialization.JsonSerializer;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import io.ktor.http.LinkHeader;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: RFCameraActivity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010$\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020&H\u0002J\b\u0010'\u001a\u00020(H\u0014J\b\u0010)\u001a\u00020(H\u0014J\b\u0010*\u001a\u00020(H\u0002J\b\u0010+\u001a\u00020(H\u0014J\b\u0010,\u001a\u00020(H\u0016J\u000e\u0010-\u001a\u00020(H\u0082@¢\u0006\u0002\u0010.J\u0016\u0010/\u001a\u00020(2\f\u00100\u001a\b\u0012\u0004\u0012\u00020&01H\u0002J\b\u00102\u001a\u00020(H\u0016J\u0016\u00103\u001a\u00020(2\u0006\u0010%\u001a\u00020&2\u0006\u00104\u001a\u00020\u001dR\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001e\u0010\u000e\u001a\u00020\u000f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u001d8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020!X\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#¨\u00065"}, d2 = {"Lcom/cccis/cccone/app/camera/RFCameraActivity;", "Lcom/cccis/framework/camera/CameraActivity;", "Lcom/cccis/cccone/app/camera/RFCameraFragment;", "Lcom/cccis/cccone/app/camera/BottomSheetCameraHelpView$Delegate;", "<init>", "()V", "cameraHelpView", "Lcom/cccis/cccone/app/camera/BottomSheetCameraHelpView;", "cameraHelpBottomSheet", "Lcom/google/android/material/bottomsheet/BottomSheetDialog;", "getCameraHelpBottomSheet", "()Lcom/google/android/material/bottomsheet/BottomSheetDialog;", "setCameraHelpBottomSheet", "(Lcom/google/android/material/bottomsheet/BottomSheetDialog;)V", "userSettingsService", "Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "getUserSettingsService", "()Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "setUserSettingsService", "(Lcom/cccis/framework/core/android/configuration/UserSettingsService;)V", "backArrow", "Landroid/widget/ImageView;", "getBackArrow", "()Landroid/widget/ImageView;", "toolbarTitle", "Landroid/widget/TextView;", "getToolbarTitle", "()Landroid/widget/TextView;", "shouldShowOverlay", "", "getShouldShowOverlay", "()Z", "layoutResourceID", "", "getLayoutResourceID", "()I", "isDamagePhoto", LinkHeader.Parameters.Title, "", "onStart", "", "onResume", "plusOneOverlayShown", "onPause", "onDonePressed", "onBackPressedInternal", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateActivityResult", "capturedImageGuids", "", "onGotItButtonClicked", "updateTopBar", "useOverlayFlash", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RFCameraActivity extends CameraActivity<RFCameraFragment> implements BottomSheetCameraHelpView.Delegate {
    public static final int $stable = 8;
    private BottomSheetDialog cameraHelpBottomSheet;
    private BottomSheetCameraHelpView cameraHelpView;
    private final int layoutResourceID = R.layout.activity_rf_camera;

    @Inject
    public UserSettingsService userSettingsService;

    public static final /* synthetic */ RFCameraFragment access$getCamFragment(RFCameraActivity rFCameraActivity) {
        return rFCameraActivity.getCamFragment();
    }

    public final BottomSheetDialog getCameraHelpBottomSheet() {
        return this.cameraHelpBottomSheet;
    }

    public final void setCameraHelpBottomSheet(BottomSheetDialog bottomSheetDialog) {
        this.cameraHelpBottomSheet = bottomSheetDialog;
    }

    public final UserSettingsService getUserSettingsService() {
        UserSettingsService userSettingsService = this.userSettingsService;
        if (userSettingsService != null) {
            return userSettingsService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("userSettingsService");
        return null;
    }

    public final void setUserSettingsService(UserSettingsService userSettingsService) {
        Intrinsics.checkNotNullParameter(userSettingsService, "<set-?>");
        this.userSettingsService = userSettingsService;
    }

    private final ImageView getBackArrow() {
        return (ImageView) findViewById(R.id.backArrow);
    }

    private final TextView getToolbarTitle() {
        return (TextView) findViewById(R.id.toolbarTitle);
    }

    private final boolean getShouldShowOverlay() {
        return ((Number) getUserSettingsService().getSetting(SettingKeys.User.timesDamageCameraOverlayShown, 0)).intValue() < 3;
    }

    @Override // com.cccis.framework.camera.CameraActivity
    protected int getLayoutResourceID() {
        return this.layoutResourceID;
    }

    private final boolean isDamagePhoto(String title) {
        return AttachmentClassificationType.INSTANCE.getClassificationTypeByLabel(title) == AttachmentClassificationType.DamageLeft || AttachmentClassificationType.INSTANCE.getClassificationTypeByLabel(title) == AttachmentClassificationType.DamageCenter || AttachmentClassificationType.INSTANCE.getClassificationTypeByLabel(title) == AttachmentClassificationType.DamageRight;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        String photoTitle;
        super.onStart();
        RFCameraFragment camFragment = getCamFragment();
        if (camFragment == null || (photoTitle = camFragment.getPhotoTitle()) == null) {
            photoTitle = "";
        }
        if (isDamagePhoto(photoTitle)) {
            RFCameraActivity rFCameraActivity = this;
            BottomSheetCameraHelpView bottomSheetCameraHelpView = new BottomSheetCameraHelpView(rFCameraActivity, photoTitle);
            bottomSheetCameraHelpView.setDelegate(this);
            bottomSheetCameraHelpView.setLayoutParams(new FrameLayout.LayoutParams(-1, getResources().getDisplayMetrics().heightPixels - 200));
            this.cameraHelpView = bottomSheetCameraHelpView;
            BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(rFCameraActivity, R.style.DamageBottomSheetDialogTheme);
            BottomSheetCameraHelpView bottomSheetCameraHelpView2 = this.cameraHelpView;
            Intrinsics.checkNotNull(bottomSheetCameraHelpView2);
            bottomSheetDialog.setContentView(bottomSheetCameraHelpView2);
            bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.cccis.cccone.app.camera.RFCameraActivity$$ExternalSyntheticLambda0
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    RFCameraActivity.onStart$lambda$1$0(this.f$0, dialogInterface);
                }
            });
            this.cameraHelpBottomSheet = bottomSheetDialog;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onStart$lambda$1$0(RFCameraActivity rFCameraActivity, DialogInterface dialogInterface) {
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        View viewFindViewById = ((BottomSheetDialog) dialogInterface).findViewById(com.google.android.material.R.id.design_bottom_sheet);
        if (viewFindViewById != null) {
            BottomSheetBehavior.from(viewFindViewById).setPeekHeight(rFCameraActivity.getResources().getDisplayMetrics().heightPixels - 200);
            BottomSheetBehavior.from(viewFindViewById).setState(3);
        }
    }

    @Override // com.cccis.framework.camera.CameraActivity, com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        BottomSheetDialog bottomSheetDialog = this.cameraHelpBottomSheet;
        if (bottomSheetDialog == null || !getShouldShowOverlay() || bottomSheetDialog.isShowing()) {
            return;
        }
        bottomSheetDialog.show();
        plusOneOverlayShown();
    }

    private final void plusOneOverlayShown() {
        Object setting = getUserSettingsService().getSetting(SettingKeys.User.timesDamageCameraOverlayShown, 0);
        Intrinsics.checkNotNullExpressionValue(setting, "getSetting(...)");
        getUserSettingsService().setSetting(SettingKeys.User.timesDamageCameraOverlayShown, Integer.valueOf(((Number) setting).intValue() + 1));
    }

    @Override // com.cccis.framework.camera.CameraActivity, com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        BottomSheetDialog bottomSheetDialog;
        BottomSheetDialog bottomSheetDialog2 = this.cameraHelpBottomSheet;
        if (bottomSheetDialog2 != null && bottomSheetDialog2.isShowing() && (bottomSheetDialog = this.cameraHelpBottomSheet) != null) {
            bottomSheetDialog.dismiss();
        }
        super.onPause();
    }

    /* JADX INFO: renamed from: com.cccis.cccone.app.camera.RFCameraActivity$onDonePressed$1, reason: invalid class name */
    /* JADX INFO: compiled from: RFCameraActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.camera.RFCameraActivity$onDonePressed$1", f = "RFCameraActivity.kt", i = {}, l = {112}, m = "invokeSuspend", n = {}, nl = {113}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RFCameraActivity.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (RFCameraActivity.this.onBackPressedInternal(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.cccis.framework.camera.CameraActivity
    public void onDonePressed() {
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new AnonymousClass1(null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.app.camera.RFCameraActivity$onBackPressedInternal$2, reason: invalid class name */
    /* JADX INFO: compiled from: RFCameraActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.camera.RFCameraActivity$onBackPressedInternal$2", f = "RFCameraActivity.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {122, 127, 146}, m = "invokeSuspend", n = {"fragment", "takePhotoStatus", "$i$a$-let-RFCameraActivity$onBackPressedInternal$2$1", "fragment", "takePhotoStatus", "pendingSaveItems", "$i$a$-let-RFCameraActivity$onBackPressedInternal$2$1"}, nl = {125, 141, 149}, s = {"L$1", "L$2", "I$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RFCameraActivity.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:25:0x008f  */
        /* JADX WARN: Code duplicated, block: B:28:0x00b7  */
        /* JADX WARN: Code duplicated, block: B:30:0x00b9 A[PHI: r1 r7
  0x00b9: PHI (r1v9 com.cccis.cccone.app.camera.RFCameraFragment) = (r1v5 com.cccis.cccone.app.camera.RFCameraFragment), (r1v10 com.cccis.cccone.app.camera.RFCameraFragment) binds: [B:24:0x008d, B:29:0x00b8] A[DONT_GENERATE, DONT_INLINE]
  0x00b9: PHI (r7v3 com.cccis.cccone.app.camera.RFCameraActivity) = (r7v1 com.cccis.cccone.app.camera.RFCameraActivity), (r7v4 com.cccis.cccone.app.camera.RFCameraActivity) binds: [B:24:0x008d, B:29:0x00b8] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:32:0x00bf  */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x00e6, code lost:
        
            if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.cccis.cccone.app.camera.RFCameraActivity.AnonymousClass2.C01092(r10.this$0, null), r10) == r0) goto L35;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                Method dump skipped, instruction units count: 236
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.app.camera.RFCameraActivity.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: renamed from: com.cccis.cccone.app.camera.RFCameraActivity$onBackPressedInternal$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: RFCameraActivity.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.cccis.cccone.app.camera.RFCameraActivity$onBackPressedInternal$2$2", f = "RFCameraActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        static final class C01092 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ RFCameraActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01092(RFCameraActivity rFCameraActivity, Continuation<? super C01092> continuation) {
                super(2, continuation);
                this.this$0 = rFCameraActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C01092(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C01092) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.finishAfterTransition();
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object onBackPressedInternal(Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getDefault(), new AnonymousClass2(null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateActivityResult(List<String> capturedImageGuids) {
        String strSerialize = new JsonSerializer().serialize(capturedImageGuids);
        Intent intent = new Intent();
        intent.putExtra(RFCameraActivityKt.RF_CAMERA_MULTI_SHOT_ACTIVITY_RESULT, strSerialize);
        intent.putExtra(CameraActivityKt.EXTRA_CUSTOM_CAMERA_FLAG, true);
        setResult(-1, intent);
    }

    @Override // com.cccis.cccone.app.camera.BottomSheetCameraHelpView.Delegate
    public void onGotItButtonClicked() {
        BottomSheetDialog bottomSheetDialog = this.cameraHelpBottomSheet;
        if (bottomSheetDialog != null) {
            bottomSheetDialog.dismiss();
        }
    }

    public final void updateTopBar(String title, boolean useOverlayFlash) {
        int color;
        TextView toolbarTitle;
        Intrinsics.checkNotNullParameter(title, "title");
        String str = title;
        if (str.length() > 0 && (toolbarTitle = getToolbarTitle()) != null) {
            toolbarTitle.setText(str);
        }
        ImageView backArrow = getBackArrow();
        if (backArrow != null) {
            backArrow.setVisibility(useOverlayFlash ? 0 : 8);
        }
        Button doneButton = getDoneButton();
        if (doneButton != null) {
            doneButton.setText(useOverlayFlash ? "BACK" : "Done");
        }
        Button doneButton2 = getDoneButton();
        if (doneButton2 != null) {
            if (useOverlayFlash) {
                color = getResources().getColor(R.color.primaryBlue, null);
            } else {
                color = getResources().getColor(R.color.primaryText, null);
            }
            doneButton2.setTextColor(color);
        }
    }
}
