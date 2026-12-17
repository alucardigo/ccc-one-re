package com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.intro;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.ViewModelProvider;
import com.cccis.cccone.app.BaseRFActivity;
import com.cccis.cccone.databinding.ActivityFastPhotoIntroBinding;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import com.cccis.framework.core.android.tools.AndroidUtil;
import com.cccis.framework.ui.R;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FastPhotoIntroActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000?\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0018\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0014J\b\u0010\u001e\u001a\u00020\u001bH\u0002J\b\u0010\u001f\u001a\u00020\u001bH\u0016R\u001e\u0010\u0004\u001a\u00020\u00058\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0019¨\u0006 "}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/intro/FastPhotoIntroActivity;", "Lcom/cccis/cccone/app/BaseRFActivity;", "<init>", "()V", "userSettingsService", "Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "getUserSettingsService$androidApp", "()Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "setUserSettingsService$androidApp", "(Lcom/cccis/framework/core/android/configuration/UserSettingsService;)V", "vmFactory", "Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/intro/FastPhotoIntroViewModelFactory;", "getVmFactory", "()Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/intro/FastPhotoIntroViewModelFactory;", "vmFactory$delegate", "Lkotlin/Lazy;", "viewModel", "Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/intro/FastPhotoIntroViewModel;", "getViewModel", "()Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/intro/FastPhotoIntroViewModel;", "viewModel$delegate", "binding", "Lcom/cccis/cccone/databinding/ActivityFastPhotoIntroBinding;", "backPressedCallback", "com/cccis/cccone/views/workFile/areas/photos/fastPhoto360/intro/FastPhotoIntroActivity$backPressedCallback$1", "Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/intro/FastPhotoIntroActivity$backPressedCallback$1;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "start360PhotoCapture", "finishAfterTransition", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FastPhotoIntroActivity extends BaseRFActivity {
    public static final int $stable = 8;
    private ActivityFastPhotoIntroBinding binding;

    @Inject
    public UserSettingsService userSettingsService;

    /* JADX INFO: renamed from: vmFactory$delegate, reason: from kotlin metadata */
    private final Lazy vmFactory = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.intro.FastPhotoIntroActivity$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FastPhotoIntroActivity.vmFactory_delegate$lambda$0(this.f$0);
        }
    });

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.intro.FastPhotoIntroActivity$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FastPhotoIntroActivity.viewModel_delegate$lambda$0(this.f$0);
        }
    });
    private final FastPhotoIntroActivity$backPressedCallback$1 backPressedCallback = new FastPhotoIntroActivity$backPressedCallback$1(this);

    public final UserSettingsService getUserSettingsService$androidApp() {
        UserSettingsService userSettingsService = this.userSettingsService;
        if (userSettingsService != null) {
            return userSettingsService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("userSettingsService");
        return null;
    }

    public final void setUserSettingsService$androidApp(UserSettingsService userSettingsService) {
        Intrinsics.checkNotNullParameter(userSettingsService, "<set-?>");
        this.userSettingsService = userSettingsService;
    }

    private final FastPhotoIntroViewModelFactory getVmFactory() {
        return (FastPhotoIntroViewModelFactory) this.vmFactory.getValue();
    }

    static final FastPhotoIntroViewModelFactory vmFactory_delegate$lambda$0(FastPhotoIntroActivity fastPhotoIntroActivity) {
        return new FastPhotoIntroViewModelFactory(fastPhotoIntroActivity.getUserSettingsService$androidApp());
    }

    private final FastPhotoIntroViewModel getViewModel() {
        return (FastPhotoIntroViewModel) this.viewModel.getValue();
    }

    static final FastPhotoIntroViewModel viewModel_delegate$lambda$0(FastPhotoIntroActivity fastPhotoIntroActivity) {
        return (FastPhotoIntroViewModel) new ViewModelProvider(fastPhotoIntroActivity, fastPhotoIntroActivity.getVmFactory()).get(FastPhotoIntroViewModel.class);
    }

    @Override // com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getOnBackPressedDispatcher().addCallback(this, this.backPressedCallback);
        ActivityFastPhotoIntroBinding activityFastPhotoIntroBindingInflate = ActivityFastPhotoIntroBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityFastPhotoIntroBindingInflate, "inflate(...)");
        this.binding = activityFastPhotoIntroBindingInflate;
        ActivityFastPhotoIntroBinding activityFastPhotoIntroBinding = null;
        if (activityFastPhotoIntroBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFastPhotoIntroBindingInflate = null;
        }
        setContentView(activityFastPhotoIntroBindingInflate.getRoot());
        AndroidUtil.setSystemBarTheme(this, false);
        overridePendingTransition(R.anim.slide_in_bottom, R.anim.hold);
        getViewModel().setWorkFileId$androidApp(getIntent().getLongExtra(FastPhotoIntroActivityKt.FAST_PHOTOS_WORK_FILE_ID, 0L));
        ActivityFastPhotoIntroBinding activityFastPhotoIntroBinding2 = this.binding;
        if (activityFastPhotoIntroBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFastPhotoIntroBinding2 = null;
        }
        activityFastPhotoIntroBinding2.ivClose.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.intro.FastPhotoIntroActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.backPressedCallback.handleOnBackPressed();
            }
        });
        ActivityFastPhotoIntroBinding activityFastPhotoIntroBinding3 = this.binding;
        if (activityFastPhotoIntroBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityFastPhotoIntroBinding = activityFastPhotoIntroBinding3;
        }
        activityFastPhotoIntroBinding.btnStart.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.intro.FastPhotoIntroActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.start360PhotoCapture();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void start360PhotoCapture() {
        getViewModel().plusOneIntroShown();
        setResult(-1);
        finish();
    }

    @Override // android.app.Activity
    public void finishAfterTransition() {
        super.finishAfterTransition();
        overridePendingTransition(R.anim.hold, R.anim.slide_out_bottom);
    }
}
