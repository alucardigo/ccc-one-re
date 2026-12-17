package com.cccis.cccone.app.firebase.messaging;

import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.media.RingtoneManager;
import androidx.core.app.NotificationCompat;
import com.cccis.cccone.R;
import com.cccis.cccone.app.AppComponent;
import com.cccis.cccone.app.CCCOneApplication;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.services.notification.IBackgroundPushNotificationService;
import com.cccis.cccone.services.notification.InvoiceScanNotification;
import com.cccis.cccone.services.notification.Notification;
import com.cccis.cccone.services.notification.PushNotificationFactory;
import com.cccis.cccone.services.notification.TaskNotification;
import com.cccis.cccone.views.main.MainActivity;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.dependencyInjection.IDaggerComponent;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* JADX INFO: compiled from: CCCOneFirebaseMessagingService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0013H\u0002J\b\u0010\u0016\u001a\u00020\rH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/cccis/cccone/app/firebase/messaging/CCCOneFirebaseMessagingService;", "Lcom/google/firebase/messaging/FirebaseMessagingService;", "<init>", "()V", "serviceJob", "Lkotlinx/coroutines/CompletableJob;", "serviceScope", "Lkotlinx/coroutines/CoroutineScope;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "pushNotificationService", "Lcom/cccis/cccone/services/notification/IBackgroundPushNotificationService;", "onCreate", "", "onMessageReceived", "remoteMessage", "Lcom/google/firebase/messaging/RemoteMessage;", "onNewToken", "token", "", "sendNotification", "messageBody", "onDestroy", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CCCOneFirebaseMessagingService extends FirebaseMessagingService {
    public static final int $stable = 8;
    private IAnalyticsService analyticsService;
    private IBackgroundPushNotificationService pushNotificationService;
    private final CompletableJob serviceJob;
    private final CoroutineScope serviceScope;

    public CCCOneFirebaseMessagingService() {
        CompletableJob completableJobJob$default = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
        this.serviceJob = completableJobJob$default;
        this.serviceScope = CoroutineScopeKt.CoroutineScope(completableJobJob$default.plus(Dispatchers.getMain()));
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        IDaggerComponent appComponent = CCCOneApplication.INSTANCE.getCCCOneApplication(this).getAppComponent();
        Intrinsics.checkNotNull(appComponent, "null cannot be cast to non-null type com.cccis.cccone.app.AppComponent");
        AppComponent appComponent2 = (AppComponent) appComponent;
        this.analyticsService = appComponent2.getAnalyticsService();
        this.pushNotificationService = appComponent2.getPushNotificationService();
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onMessageReceived(RemoteMessage remoteMessage) {
        Intrinsics.checkNotNullParameter(remoteMessage, "remoteMessage");
        Tracer.traceDebug("FCM message From: " + remoteMessage.getFrom(), new Object[0]);
        Map<String, String> data = remoteMessage.getData();
        Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
        if (!data.isEmpty()) {
            Tracer.traceDebug("FCM Message data payload: " + remoteMessage.getData(), new Object[0]);
            PushNotificationFactory.Companion companion = PushNotificationFactory.INSTANCE;
            Map<String, String> data2 = remoteMessage.getData();
            Intrinsics.checkNotNullExpressionValue(data2, "getData(...)");
            Notification notificationCreateInstance = companion.createInstance(data2);
            IAnalyticsService iAnalyticsService = null;
            if (notificationCreateInstance instanceof TaskNotification) {
                TaskNotification taskNotification = (TaskNotification) notificationCreateInstance;
                taskNotification.setHandled(true);
                Tracer.traceDebug("Received a Task push notification while app was running in foreground.  TaskId = " + taskNotification.getTaskId(), new Object[0]);
                IAnalyticsService iAnalyticsService2 = this.analyticsService;
                if (iAnalyticsService2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("analyticsService");
                } else {
                    iAnalyticsService = iAnalyticsService2;
                }
                iAnalyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_PUSH_NOTIFICATION, EventNames.EVENT_NAME_PUSH_NOTIFICATION_IN_APP, EventNames.Categories.EVENT_CATEGORY_NAME_WORKFILE_TASKS);
            } else if (notificationCreateInstance instanceof InvoiceScanNotification) {
                InvoiceScanNotification invoiceScanNotification = (InvoiceScanNotification) notificationCreateInstance;
                invoiceScanNotification.setHandled(false);
                Tracer.traceDebug("Received a Task push notification while app was running in foreground.  TaskId = " + invoiceScanNotification.getInvoiceExtractId(), new Object[0]);
                IAnalyticsService iAnalyticsService3 = this.analyticsService;
                if (iAnalyticsService3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("analyticsService");
                    iAnalyticsService3 = null;
                }
                iAnalyticsService3.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_PUSH_NOTIFICATION, EventNames.EVENT_NAME_PUSH_NOTIFICATION_IN_APP, "InvoiceScan");
                BuildersKt__Builders_commonKt.launch$default(this.serviceScope, null, null, new AnonymousClass1(notificationCreateInstance, null), 3, null);
            }
        }
        RemoteMessage.Notification notification = remoteMessage.getNotification();
        if (notification != null) {
            Tracer.traceDebug("FCM Message Notification Body: " + notification.getBody(), new Object[0]);
            notification.getBody();
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.app.firebase.messaging.CCCOneFirebaseMessagingService$onMessageReceived$1, reason: invalid class name */
    /* JADX INFO: compiled from: CCCOneFirebaseMessagingService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.firebase.messaging.CCCOneFirebaseMessagingService$onMessageReceived$1", f = "CCCOneFirebaseMessagingService.kt", i = {}, l = {63}, m = "invokeSuspend", n = {}, nl = {64}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Notification $notification;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Notification notification, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$notification = notification;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CCCOneFirebaseMessagingService.this.new AnonymousClass1(this.$notification, continuation);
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
                IBackgroundPushNotificationService iBackgroundPushNotificationService = CCCOneFirebaseMessagingService.this.pushNotificationService;
                if (iBackgroundPushNotificationService == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pushNotificationService");
                    iBackgroundPushNotificationService = null;
                }
                this.label = 1;
                if (iBackgroundPushNotificationService.onNotificationReceived(this.$notification, this) == coroutine_suspended) {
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

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onNewToken(String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        Tracer.traceDebug("FCM Refreshed token: " + token, new Object[0]);
        IBackgroundPushNotificationService iBackgroundPushNotificationService = this.pushNotificationService;
        if (iBackgroundPushNotificationService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pushNotificationService");
            iBackgroundPushNotificationService = null;
        }
        iBackgroundPushNotificationService.setNotificationToken(token);
    }

    private final void sendNotification(String messageBody) {
        Object systemService = getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        String string = getApplicationContext().getString(R.string.default_notification_channel_id);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (notificationManager.areNotificationsEnabled()) {
            CCCOneFirebaseMessagingService cCCOneFirebaseMessagingService = this;
            Intent intent = new Intent(cCCOneFirebaseMessagingService, (Class<?>) MainActivity.class);
            intent.addFlags(67108864);
            NotificationCompat.Builder contentIntent = new NotificationCompat.Builder(cCCOneFirebaseMessagingService, string).setContentTitle("FCM Message").setContentText(messageBody).setAutoCancel(true).setSound(RingtoneManager.getDefaultUri(2)).setContentIntent(PendingIntent.getActivity(cCCOneFirebaseMessagingService, 0, intent, 67108864));
            Intrinsics.checkNotNullExpressionValue(contentIntent, "setContentIntent(...)");
            notificationManager.notify(0, contentIntent.build());
        }
    }

    @Override // com.google.firebase.messaging.EnhancedIntentService, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        Job.cancel$default((Job) this.serviceJob, (CancellationException) null, 1, (Object) null);
    }
}
