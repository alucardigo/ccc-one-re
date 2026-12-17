package com.cccis.cccone.app;

import android.R;
import android.os.Build;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.core.view.GestureDetectorCompat;
import com.cccis.cccone.app.ui.edgeToEdge.EdgeToEdgeUtil;
import com.cccis.cccone.xrfmobile.services.geoLocation.ForegroundLocationPermissionRequester;
import com.cccis.cccone.xrfmobile.services.geoLocation.GeoLocationPermissionHelper;
import com.cccis.cccone.xrfmobile.services.location.LocationPermissionStatus;
import com.cccis.framework.ui.android.BaseActivity;
import com.google.android.gms.analytics.ecommerce.Promotion;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;

/* JADX INFO: compiled from: BaseRFActivity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b'\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0014J\b\u0010\u0015\u001a\u00020\u0012H\u0014J\b\u0010\u0016\u001a\u00020\u0012H\u0014J\u0012\u0010\u0017\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u0012\u0010\u001a\u001a\u00020\u00122\b\u0010\u001b\u001a\u0004\u0018\u00010\fH\u0016J\u0010\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u0012H\u0014R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\bX\u0094D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/cccis/cccone/app/BaseRFActivity;", "Lcom/cccis/framework/ui/android/BaseActivity;", "Lorg/koin/core/component/KoinComponent;", "<init>", "()V", "locationPermissionHelper", "Lcom/cccis/cccone/xrfmobile/services/geoLocation/GeoLocationPermissionHelper;", "publishesLocationPermissionRequests", "", "getPublishesLocationPermissionRequests", "()Z", "rootView", "Landroid/view/View;", "gestureDetector", "Landroidx/core/view/GestureDetectorCompat;", "updateWindowListener", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "onPause", "dispatchTouchEvent", "ev", "Landroid/view/MotionEvent;", "setContentView", Promotion.ACTION_VIEW, "layoutResourceId", "", "onDestroy", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class BaseRFActivity extends BaseActivity implements KoinComponent {
    public static final int $stable = 8;
    private GestureDetectorCompat gestureDetector;
    private View rootView;
    private final GeoLocationPermissionHelper locationPermissionHelper = new GeoLocationPermissionHelper();
    private final boolean publishesLocationPermissionRequests = true;
    private ViewTreeObserver.OnGlobalLayoutListener updateWindowListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.cccis.cccone.app.BaseRFActivity$$ExternalSyntheticLambda0
        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            BaseRFActivity.updateWindowListener$lambda$0(this.f$0);
        }
    };

    @Override // org.koin.core.component.KoinComponent
    public /* bridge */ Koin getKoin() {
        return super.getKoin();
    }

    protected boolean getPublishesLocationPermissionRequests() {
        return this.publishesLocationPermissionRequests;
    }

    static final void updateWindowListener$lambda$0(BaseRFActivity baseRFActivity) {
        View view = baseRFActivity.rootView;
        if (view != null) {
            EdgeToEdgeUtil.INSTANCE.updateSystemMarginUsingInsets(view, view.getRootWindowInsets());
        }
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        GeoLocationPermissionHelper geoLocationPermissionHelper = this.locationPermissionHelper;
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type androidx.activity.ComponentActivity");
        geoLocationPermissionHelper.register(this);
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (getPublishesLocationPermissionRequests()) {
            ForegroundLocationPermissionRequester.INSTANCE.publish(this, new AnonymousClass1(null));
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.app.BaseRFActivity$onResume$1, reason: invalid class name */
    /* JADX INFO: compiled from: BaseRFActivity.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/xrfmobile/services/location/LocationPermissionStatus;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.BaseRFActivity$onResume$1", f = "BaseRFActivity.kt", i = {}, l = {47}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super LocationPermissionStatus>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return BaseRFActivity.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super LocationPermissionStatus> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
            this.label = 1;
            Object objRequestPermission = BaseRFActivity.this.locationPermissionHelper.requestPermission(this);
            return objRequestPermission == coroutine_suspended ? coroutine_suspended : objRequestPermission;
        }
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        ForegroundLocationPermissionRequester.INSTANCE.clear(this);
        super.onPause();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent ev) {
        return super.dispatchTouchEvent(ev);
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view) {
        ViewTreeObserver viewTreeObserver;
        super.setContentView(view);
        if (Build.VERSION.SDK_INT >= 35) {
            this.rootView = view;
            if (view != null) {
                EdgeToEdgeUtil.INSTANCE.applyEdgeToEdgeFix(view);
            }
            View view2 = this.rootView;
            if (view2 == null || (viewTreeObserver = view2.getViewTreeObserver()) == null) {
                return;
            }
            viewTreeObserver.addOnGlobalLayoutListener(this.updateWindowListener);
        }
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(int layoutResourceId) {
        ViewTreeObserver viewTreeObserver;
        super.setContentView(layoutResourceId);
        if (Build.VERSION.SDK_INT >= 35) {
            View viewFindViewById = findViewById(R.id.content);
            this.rootView = viewFindViewById;
            if (viewFindViewById != null) {
                EdgeToEdgeUtil.INSTANCE.applyEdgeToEdgeFix(viewFindViewById);
            }
            View view = this.rootView;
            if (view == null || (viewTreeObserver = view.getViewTreeObserver()) == null) {
                return;
            }
            viewTreeObserver.addOnGlobalLayoutListener(this.updateWindowListener);
        }
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        View view;
        ViewTreeObserver viewTreeObserver;
        ForegroundLocationPermissionRequester.INSTANCE.clear(this);
        this.locationPermissionHelper.unregister();
        if (Build.VERSION.SDK_INT >= 35 && (view = this.rootView) != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnGlobalLayoutListener(this.updateWindowListener);
        }
        super.onDestroy();
    }
}
