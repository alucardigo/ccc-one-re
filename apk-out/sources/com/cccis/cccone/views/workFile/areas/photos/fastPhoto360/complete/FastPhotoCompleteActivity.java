package com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.complete;

import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.ProgressBar;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.ViewModelProvider;
import com.cccis.cccone.R;
import com.cccis.cccone.app.BaseRFActivity;
import com.cccis.cccone.databinding.ActivityFastPhotoCompleteBinding;
import com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.intro.FastPhotoIntroActivityKt;
import com.cccis.framework.core.android.tools.AndroidUtil;
import external.sdk.pendo.io.mozilla.javascript.ES6Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FastPhotoCompleteActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0014J\u0006\u0010\u001c\u001a\u00020\u0005J\u000e\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001fJ\b\u0010 \u001a\u00020\u0019H\u0014J\b\u0010!\u001a\u00020\u0019H\u0016J\b\u0010\"\u001a\u00020\u0019H\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0015\u0010\u0016¨\u0006#"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/complete/FastPhotoCompleteActivity;", "Lcom/cccis/cccone/app/BaseRFActivity;", "<init>", "()V", "binding", "Lcom/cccis/cccone/databinding/ActivityFastPhotoCompleteBinding;", "completeExtra", "Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/complete/FastPhotoCompleteExtra;", "vmFactory", "Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/complete/FastPhotoCompleteViewModelFactory;", "getVmFactory", "()Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/complete/FastPhotoCompleteViewModelFactory;", "vmFactory$delegate", "Lkotlin/Lazy;", "viewModel", "Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/complete/FastPhotoCompleteViewModel;", "getViewModel", "()Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/complete/FastPhotoCompleteViewModel;", "viewModel$delegate", "timer", "Landroid/os/CountDownTimer;", "getTimer", "()Landroid/os/CountDownTimer;", "timer$delegate", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "bindData", ES6Iterator.DONE_PROPERTY, "v", "Landroid/view/View;", "onResume", "finishAfterTransition", "onDestroy", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FastPhotoCompleteActivity extends BaseRFActivity {
    public static final int $stable = 8;
    private ActivityFastPhotoCompleteBinding binding;
    private FastPhotoCompleteExtra completeExtra;

    /* JADX INFO: renamed from: vmFactory$delegate, reason: from kotlin metadata */
    private final Lazy vmFactory = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.complete.FastPhotoCompleteActivity$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FastPhotoCompleteActivity.vmFactory_delegate$lambda$0(this.f$0);
        }
    });

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.complete.FastPhotoCompleteActivity$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FastPhotoCompleteActivity.viewModel_delegate$lambda$0(this.f$0);
        }
    });

    /* JADX INFO: renamed from: timer$delegate, reason: from kotlin metadata */
    private final Lazy timer = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.complete.FastPhotoCompleteActivity$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FastPhotoCompleteActivity.timer_delegate$lambda$0(this.f$0);
        }
    });

    private final FastPhotoCompleteViewModelFactory getVmFactory() {
        return (FastPhotoCompleteViewModelFactory) this.vmFactory.getValue();
    }

    static final FastPhotoCompleteViewModelFactory vmFactory_delegate$lambda$0(FastPhotoCompleteActivity fastPhotoCompleteActivity) {
        FastPhotoCompleteExtra fastPhotoCompleteExtra = fastPhotoCompleteActivity.completeExtra;
        if (fastPhotoCompleteExtra == null) {
            Intrinsics.throwUninitializedPropertyAccessException("completeExtra");
            fastPhotoCompleteExtra = null;
        }
        return new FastPhotoCompleteViewModelFactory(fastPhotoCompleteExtra);
    }

    private final FastPhotoCompleteViewModel getViewModel() {
        return (FastPhotoCompleteViewModel) this.viewModel.getValue();
    }

    static final FastPhotoCompleteViewModel viewModel_delegate$lambda$0(FastPhotoCompleteActivity fastPhotoCompleteActivity) {
        return (FastPhotoCompleteViewModel) new ViewModelProvider(fastPhotoCompleteActivity, fastPhotoCompleteActivity.getVmFactory()).get(FastPhotoCompleteViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CountDownTimer getTimer() {
        return (CountDownTimer) this.timer.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.complete.FastPhotoCompleteActivity$timer$2$1] */
    static final FastPhotoCompleteActivity$timer$2$1 timer_delegate$lambda$0(final FastPhotoCompleteActivity fastPhotoCompleteActivity) {
        return new CountDownTimer() { // from class: com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.complete.FastPhotoCompleteActivity$timer$2$1
            {
                super(5000L, 50L);
            }

            @Override // android.os.CountDownTimer
            public void onTick(long millisUntilFinished) {
                long j = millisUntilFinished / 50;
                ActivityFastPhotoCompleteBinding activityFastPhotoCompleteBinding = this.this$0.binding;
                ActivityFastPhotoCompleteBinding activityFastPhotoCompleteBinding2 = null;
                if (activityFastPhotoCompleteBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityFastPhotoCompleteBinding = null;
                }
                ProgressBar progressBar = activityFastPhotoCompleteBinding.progress5Sec;
                ActivityFastPhotoCompleteBinding activityFastPhotoCompleteBinding3 = this.this$0.binding;
                if (activityFastPhotoCompleteBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityFastPhotoCompleteBinding2 = activityFastPhotoCompleteBinding3;
                }
                progressBar.setProgress(activityFastPhotoCompleteBinding2.progress5Sec.getMax() - ((int) j));
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                this.this$0.getTimer().cancel();
                this.this$0.finishAfterTransition();
            }
        };
    }

    @Override // com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        FastPhotoCompleteActivity fastPhotoCompleteActivity = this;
        ViewDataBinding contentView = DataBindingUtil.setContentView(fastPhotoCompleteActivity, R.layout.activity_fast_photo_complete);
        Intrinsics.checkNotNullExpressionValue(contentView, "setContentView(...)");
        this.binding = (ActivityFastPhotoCompleteBinding) contentView;
        AndroidUtil.setSystemBarTheme(fastPhotoCompleteActivity, false);
        overridePendingTransition(com.cccis.framework.ui.R.anim.slide_in_bottom, com.cccis.framework.ui.R.anim.hold);
        Intent intent = getIntent();
        Intrinsics.checkNotNull(intent);
        this.completeExtra = new FastPhotoCompleteExtra(intent.getIntExtra(FastPhotoCompleteActivityKt.FAST_PHOTOS_TIME_SECONDS, 0), intent.getIntExtra(FastPhotoCompleteActivityKt.FAST_PHOTOS_COUNT, 0), intent.getLongExtra(FastPhotoIntroActivityKt.FAST_PHOTOS_WORK_FILE_ID, 0L));
        inject(getViewModel(), getDaggerComponent());
        bindData();
    }

    public final ActivityFastPhotoCompleteBinding bindData() {
        ActivityFastPhotoCompleteBinding activityFastPhotoCompleteBinding = this.binding;
        if (activityFastPhotoCompleteBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFastPhotoCompleteBinding = null;
        }
        activityFastPhotoCompleteBinding.setViewModel(getViewModel());
        activityFastPhotoCompleteBinding.setImageLoader(getViewModel().getImageLoader());
        activityFastPhotoCompleteBinding.setResolver(getViewModel().getResolver());
        return activityFastPhotoCompleteBinding;
    }

    public final void done(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        getTimer().cancel();
        finishAfterTransition();
    }

    @Override // com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        getTimer().start();
    }

    @Override // android.app.Activity
    public void finishAfterTransition() {
        super.finishAfterTransition();
        overridePendingTransition(com.cccis.framework.ui.R.anim.hold, com.cccis.framework.ui.R.anim.slide_out_bottom);
    }

    @Override // com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        getTimer().cancel();
        super.onDestroy();
    }
}
