package com.cccis.cccone.views.navigationHub.user_profile.cameraPreview;

import android.content.Intent;
import android.os.Bundle;
import com.cccis.cccone.app.BaseRFActivity;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.ui.R;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* JADX INFO: compiled from: MyAccountPreviewPhotoActivity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0014J\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\tH\u0002J\b\u0010\u0010\u001a\u00020\u000bH\u0016J\u0014\u0010\u0011\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0002J\u0010\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\rH\u0014J\u0010\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/cccis/cccone/views/navigationHub/user_profile/cameraPreview/MyAccountPreviewPhotoActivity;", "Lcom/cccis/cccone/app/BaseRFActivity;", "<init>", "()V", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "previewPhotoGuid", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "init", "guid", "finishAfterTransition", "getGuidParameter", "onSaveInstanceState", "outState", "onRestoreInstanceState", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MyAccountPreviewPhotoActivity extends BaseRFActivity {
    public static final String NO_GUID_ERROR = "no userProfileGuid passed in bundle to MyAccountPreviewPhotoActivity";
    public static final int USER_PROFILE_AGREEMENT_REQUEST = 7000;
    public static final String USER_PROFILE_GUID_KEY = "USER_PROFILE_GUID_KEY";
    private final CoroutineContext coroutineContext = JobKt__JobKt.Job$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain());
    private String previewPhotoGuid = "";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Override // com.cccis.framework.ui.android.BaseActivity, kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    @Override // com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        String guidParameter = getGuidParameter(savedInstanceState);
        if (guidParameter != null) {
            init(guidParameter);
        } else {
            Tracer.traceError(new Exception(NO_GUID_ERROR), NO_GUID_ERROR, new Object[0]);
            finishAfterTransition();
        }
    }

    private final void init(String guid) {
        this.previewPhotoGuid = guid;
        MyAccountPreviewPhotoViewController myAccountPreviewPhotoViewController = new MyAccountPreviewPhotoViewController(this, this.previewPhotoGuid, getCoroutineContext());
        addDisposable(myAccountPreviewPhotoViewController);
        myAccountPreviewPhotoViewController.execute();
        setContentView(myAccountPreviewPhotoViewController.getView());
    }

    @Override // android.app.Activity
    public void finishAfterTransition() {
        super.finishAfterTransition();
        overridePendingTransition(R.anim.hold, R.anim.slide_out_right);
    }

    private final String getGuidParameter(Bundle savedInstanceState) {
        Companion companion = INSTANCE;
        String guid = companion.getGuid(getIntent());
        return guid != null ? guid : companion.getGuid(savedInstanceState);
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        INSTANCE.setupGuidBundle(outState, this.previewPhotoGuid);
    }

    @Override // android.app.Activity
    public void onRestoreInstanceState(Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
        super.onRestoreInstanceState(savedInstanceState);
        Companion companion = INSTANCE;
        String guid = companion.getGuid(savedInstanceState);
        if (guid != null) {
            companion.setupGuidBundle(savedInstanceState, guid);
        }
    }

    /* JADX INFO: compiled from: MyAccountPreviewPhotoActivity.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005J\u0016\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\u0005J\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\nJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/cccis/cccone/views/navigationHub/user_profile/cameraPreview/MyAccountPreviewPhotoActivity$Companion;", "", "<init>", "()V", MyAccountPreviewPhotoActivity.USER_PROFILE_GUID_KEY, "", "USER_PROFILE_AGREEMENT_REQUEST", "", "NO_GUID_ERROR", "createGuidBundle", "Landroid/os/Bundle;", "guid", "setupGuidBundle", "bundle", "createGuidIntent", "Landroid/content/Intent;", "getGuid", "intent", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Bundle createGuidBundle(String guid) {
            Intrinsics.checkNotNullParameter(guid, "guid");
            return setupGuidBundle(new Bundle(), guid);
        }

        public final Bundle setupGuidBundle(Bundle bundle, String guid) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Intrinsics.checkNotNullParameter(guid, "guid");
            bundle.putString(MyAccountPreviewPhotoActivity.USER_PROFILE_GUID_KEY, guid);
            return bundle;
        }

        public final Intent createGuidIntent(String guid) {
            Intrinsics.checkNotNullParameter(guid, "guid");
            Intent intentPutExtras = new Intent().putExtras(createGuidBundle(guid));
            Intrinsics.checkNotNullExpressionValue(intentPutExtras, "putExtras(...)");
            return intentPutExtras;
        }

        public final String getGuid(Bundle bundle) {
            if (bundle != null) {
                return bundle.getString(MyAccountPreviewPhotoActivity.USER_PROFILE_GUID_KEY);
            }
            return null;
        }

        public final String getGuid(Intent intent) {
            if (intent == null) {
                return null;
            }
            String guid = getGuid(intent.getExtras());
            return guid != null ? guid : intent.getStringExtra(MyAccountPreviewPhotoActivity.USER_PROFILE_GUID_KEY);
        }
    }
}
