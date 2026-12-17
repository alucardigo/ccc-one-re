package com.cccis.cccone.app.startup;

import android.os.Bundle;
import com.cccis.cccone.R;
import com.cccis.cccone.app.BaseRFActivity;
import com.cccis.cccone.app.ui.edgeToEdge.EdgeToEdgeUtil;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.databinding.ActivityAppStartupLayoutBinding;
import com.cccis.cccone.services.notification.IBackgroundPushNotificationService;
import com.cccis.cccone.views.intro.IntroView;
import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import com.squareup.otto.Bus;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AppStartupActivity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0014J\b\u0010 \u001a\u00020\u001dH\u0002J\b\u0010!\u001a\u00020\u0005H\u0014J\b\u0010\"\u001a\u00020\u0005H\u0014R\u0014\u0010\u0004\u001a\u00020\u0005X\u0094D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001e\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001e\u0010\u000e\u001a\u00020\u000f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0014\u001a\u00020\u00158\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082.¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/cccis/cccone/app/startup/AppStartupActivity;", "Lcom/cccis/cccone/app/BaseRFActivity;", "<init>", "()V", "publishesLocationPermissionRequests", "", "getPublishesLocationPermissionRequests", "()Z", "pushNotificationService", "Lcom/cccis/cccone/services/notification/IBackgroundPushNotificationService;", "getPushNotificationService", "()Lcom/cccis/cccone/services/notification/IBackgroundPushNotificationService;", "setPushNotificationService", "(Lcom/cccis/cccone/services/notification/IBackgroundPushNotificationService;)V", "eventBus", "Lcom/squareup/otto/Bus;", "getEventBus", "()Lcom/squareup/otto/Bus;", "setEventBus", "(Lcom/squareup/otto/Bus;)V", "appStartupUtil", "Lcom/cccis/cccone/app/startup/AppStartupUtil;", "getAppStartupUtil", "()Lcom/cccis/cccone/app/startup/AppStartupUtil;", "setAppStartupUtil", "(Lcom/cccis/cccone/app/startup/AppStartupUtil;)V", "binding", "Lcom/cccis/cccone/databinding/ActivityAppStartupLayoutBinding;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "handleNotifications", "isImmersiveModeEnabled", "isStickyImmersiveModeEnabled", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AppStartupActivity extends BaseRFActivity {
    public static final int $stable = 8;

    @Inject
    public AppStartupUtil appStartupUtil;
    private ActivityAppStartupLayoutBinding binding;

    @Inject
    public Bus eventBus;
    private final boolean publishesLocationPermissionRequests;

    @Inject
    public IBackgroundPushNotificationService pushNotificationService;

    @Override // com.cccis.framework.ui.android.BaseActivityOld
    protected boolean isImmersiveModeEnabled() {
        return false;
    }

    @Override // com.cccis.framework.ui.android.BaseActivityOld
    protected boolean isStickyImmersiveModeEnabled() {
        return false;
    }

    @Override // com.cccis.cccone.app.BaseRFActivity
    protected boolean getPublishesLocationPermissionRequests() {
        return this.publishesLocationPermissionRequests;
    }

    public final IBackgroundPushNotificationService getPushNotificationService() {
        IBackgroundPushNotificationService iBackgroundPushNotificationService = this.pushNotificationService;
        if (iBackgroundPushNotificationService != null) {
            return iBackgroundPushNotificationService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("pushNotificationService");
        return null;
    }

    public final void setPushNotificationService(IBackgroundPushNotificationService iBackgroundPushNotificationService) {
        Intrinsics.checkNotNullParameter(iBackgroundPushNotificationService, "<set-?>");
        this.pushNotificationService = iBackgroundPushNotificationService;
    }

    public final Bus getEventBus() {
        Bus bus = this.eventBus;
        if (bus != null) {
            return bus;
        }
        Intrinsics.throwUninitializedPropertyAccessException("eventBus");
        return null;
    }

    public final void setEventBus(Bus bus) {
        Intrinsics.checkNotNullParameter(bus, "<set-?>");
        this.eventBus = bus;
    }

    public final AppStartupUtil getAppStartupUtil() {
        AppStartupUtil appStartupUtil = this.appStartupUtil;
        if (appStartupUtil != null) {
            return appStartupUtil;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appStartupUtil");
        return null;
    }

    public final void setAppStartupUtil(AppStartupUtil appStartupUtil) {
        Intrinsics.checkNotNullParameter(appStartupUtil, "<set-?>");
        this.appStartupUtil = appStartupUtil;
    }

    @Override // com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        handleNotifications();
        if (!isTaskRoot() && getIntent().hasCategory("android.intent.category.LAUNCHER") && Intrinsics.areEqual(getIntent().getAction(), "android.intent.action.MAIN")) {
            finish();
            return;
        }
        getWindow().setSoftInputMode(3);
        ActivityAppStartupLayoutBinding activityAppStartupLayoutBindingInflate = ActivityAppStartupLayoutBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityAppStartupLayoutBindingInflate, "inflate(...)");
        this.binding = activityAppStartupLayoutBindingInflate;
        ActivityAppStartupLayoutBinding activityAppStartupLayoutBinding = null;
        if (activityAppStartupLayoutBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityAppStartupLayoutBindingInflate = null;
        }
        setContentView(activityAppStartupLayoutBindingInflate.getRoot());
        ActivityAppStartupLayoutBinding activityAppStartupLayoutBinding2 = this.binding;
        if (activityAppStartupLayoutBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityAppStartupLayoutBinding = activityAppStartupLayoutBinding2;
        }
        IntroView root = activityAppStartupLayoutBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        AppStartupViewController appStartupViewController = new AppStartupViewController(this, root);
        appStartupViewController.setLogoutExtra(getIntent().getBooleanExtra(EventNames.EVENT_NAME_LOGOUT, false));
        appStartupViewController.execute(savedInstanceState);
        addDisposable(appStartupViewController);
        EdgeToEdgeUtil.INSTANCE.configureSystemBarsColor(this, R.color.grey68, true);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.app.startup.AppStartupActivity$handleNotifications$1, reason: invalid class name */
    /* JADX INFO: compiled from: AppStartupActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.startup.AppStartupActivity$handleNotifications$1", f = "AppStartupActivity.kt", i = {0, 0, 1, 1, 2, 2}, l = {79, 84, 89}, m = "invokeSuspend", n = {"notification", "$i$a$-let-AppStartupActivity$handleNotifications$1$1", "notification", "$i$a$-let-AppStartupActivity$handleNotifications$1$1", "notification", "$i$a$-let-AppStartupActivity$handleNotifications$1$1"}, nl = {83, 85, 91}, s = {"L$1", "I$0", "L$0", "I$0", "L$0", "I$0"}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int I$0;
        Object L$0;
        Object L$1;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AppStartupActivity.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:27:0x00a7, code lost:
        
            if (r9.onNotificationReceived(r3, r8) == r0) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x00c4, code lost:
        
            if (r1.onNotificationReceived(r9, r8) == r0) goto L32;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                Method dump skipped, instruction units count: 202
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.app.startup.AppStartupActivity.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    private final void handleNotifications() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getDefaultThreadScope(), null, null, new AnonymousClass1(null), 3, null);
    }
}
