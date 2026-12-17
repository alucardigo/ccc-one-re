package com.cccis.cccone.app;

import android.app.Activity;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.compose.Context_ExtKt;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoiceNotificationReceivedEvent;
import com.cccis.cccone.rfmobilex.parts.invoicing.notification.InvoiceScanNotificationError;
import com.cccis.cccone.services.notification.InvoiceScanNotification;
import com.cccis.cccone.services.notification.Notification;
import com.cccis.cccone.services.notification.TaskNotification;
import com.cccis.cccone.views.authentication.pinCode.PinLoginActivity;
import com.cccis.cccone.views.home.HomeViewController;
import com.cccis.cccone.views.main.MainActivity;
import com.cccis.cccone.xrfmobile.core.messaging.EventBus;
import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import com.cccis.framework.core.android.net.DeviceOfflineException;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.exceptions.CCCException;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.RuntimeExecutionException;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.FirebaseMessaging;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: CCCOneApplication+Ext.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001a@\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0014\u0010\u0005\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\u00010\u00062\u0016\u0010\b\u001a\u0012\u0012\b\u0012\u00060\tj\u0002`\n\u0012\u0004\u0012\u00020\u00010\u0006\u001a\n\u0010\u000b\u001a\u00020\u0001*\u00020\u0002\u001a\u0012\u0010\f\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\r\u001a\u00020\u000e\u001a\u001e\u0010\u000f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0082@¢\u0006\u0002\u0010\u0012\u001a\u0012\u0010\u0013\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0015¨\u0006\u0016"}, d2 = {"fetchFCMRegistrationTokenAsync", "", "Lcom/cccis/cccone/app/CCCOneApplication;", "context", "Landroid/content/Context;", "onSuccess", "Lkotlin/Function1;", "", "onError", "Ljava/lang/Exception;", "Lkotlin/Exception;", "createNotificationChannel", "listenForNotifications", "eventBus", "Lcom/cccis/cccone/xrfmobile/core/messaging/EventBus;", "onInvoiceScanNotificationReceived", "notification", "Lcom/cccis/cccone/services/notification/InvoiceScanNotification;", "(Lcom/cccis/cccone/xrfmobile/core/messaging/EventBus;Lcom/cccis/cccone/services/notification/InvoiceScanNotification;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onTaskNotificationReceived", "task", "Lcom/cccis/cccone/services/notification/Notification;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class CCCOneApplication_ExtKt {
    public static final void fetchFCMRegistrationTokenAsync(CCCOneApplication cCCOneApplication, Context context, final Function1<? super String, Unit> onSuccess, final Function1<? super Exception, Unit> onError) {
        Intrinsics.checkNotNullParameter(cCCOneApplication, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        if (GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(context) != 0) {
            onError.invoke(new CCCException("Unable to get FCM Registration token as GooglePlayServices is not available on this device", null, 2, null));
        } else if (!cCCOneApplication.getNetworkConnectivityService().isDeviceOnline()) {
            onError.invoke(new DeviceOfflineException());
        } else {
            FirebaseMessaging.getInstance().getToken().addOnCompleteListener(new OnCompleteListener() { // from class: com.cccis.cccone.app.CCCOneApplication_ExtKt$$ExternalSyntheticLambda4
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    CCCOneApplication_ExtKt.fetchFCMRegistrationTokenAsync$lambda$0(onSuccess, onError, task);
                }
            });
        }
    }

    static final void fetchFCMRegistrationTokenAsync$lambda$0(Function1 function1, Function1 function2, Task task) {
        Exception exception;
        Intrinsics.checkNotNullParameter(task, "task");
        if (!task.isSuccessful() && (exception = task.getException()) != null) {
            function2.invoke(exception);
        }
        try {
            function1.invoke(task.getResult());
        } catch (RuntimeExecutionException e) {
            Tracer.traceError(e, "Failed to get FCM token result from the onCompleteListener", new Object[0]);
        }
    }

    public static final void createNotificationChannel(CCCOneApplication cCCOneApplication) {
        Intrinsics.checkNotNullParameter(cCCOneApplication, "<this>");
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        String string = cCCOneApplication.getString(R.string.default_notification_channel_id);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        CCCOneApplication_ExtKt$$ExternalSyntheticApiModelOutline0.m10587m();
        NotificationChannel notificationChannelM = CCCOneApplication_ExtKt$$ExternalSyntheticApiModelOutline0.m(string, "Status Updates", 3);
        notificationChannelM.setDescription("CCC ONE notification channel for updates to Tasks");
        Object systemService = cCCOneApplication.getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        ((NotificationManager) systemService).createNotificationChannel(notificationChannelM);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.app.CCCOneApplication_ExtKt$listenForNotifications$1, reason: invalid class name */
    /* JADX INFO: compiled from: CCCOneApplication+Ext.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.CCCOneApplication_ExtKt$listenForNotifications$1", f = "CCCOneApplication+Ext.kt", i = {}, l = {91}, m = "invokeSuspend", n = {}, nl = {104}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ EventBus $eventBus;
        final /* synthetic */ CCCOneApplication $this_listenForNotifications;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(CCCOneApplication cCCOneApplication, EventBus eventBus, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$this_listenForNotifications = cCCOneApplication;
            this.$eventBus = eventBus;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$this_listenForNotifications, this.$eventBus, continuation);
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
                Flow<Notification> notifications = this.$this_listenForNotifications.getPushNotificationService().getNotifications();
                final CCCOneApplication cCCOneApplication = this.$this_listenForNotifications;
                final EventBus eventBus = this.$eventBus;
                this.label = 1;
                if (notifications.collect(new FlowCollector() { // from class: com.cccis.cccone.app.CCCOneApplication_ExtKt.listenForNotifications.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((Notification) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(Notification notification, Continuation<? super Unit> continuation) {
                        if (notification instanceof TaskNotification) {
                            Tracer.traceDebug("New Task Notification received: TaskId = " + ((TaskNotification) notification).getTaskId(), new Object[0]);
                            CCCOneApplication_ExtKt.onTaskNotificationReceived(cCCOneApplication, notification);
                        } else if (notification instanceof InvoiceScanNotification) {
                            InvoiceScanNotification invoiceScanNotification = (InvoiceScanNotification) notification;
                            Tracer.traceDebug("New InvoiceScan Notification received: InvoiceExtractId = " + invoiceScanNotification.getInvoiceExtractId(), new Object[0]);
                            Object objOnInvoiceScanNotificationReceived = CCCOneApplication_ExtKt.onInvoiceScanNotificationReceived(eventBus, invoiceScanNotification, continuation);
                            return objOnInvoiceScanNotificationReceived == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOnInvoiceScanNotificationReceived : Unit.INSTANCE;
                        }
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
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

    public static final void listenForNotifications(CCCOneApplication cCCOneApplication, EventBus eventBus) {
        Intrinsics.checkNotNullParameter(cCCOneApplication, "<this>");
        Intrinsics.checkNotNullParameter(eventBus, "eventBus");
        BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getDefaultThreadScope(), null, null, new AnonymousClass1(cCCOneApplication, eventBus, null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.app.CCCOneApplication_ExtKt$onInvoiceScanNotificationReceived$2, reason: invalid class name */
    /* JADX INFO: compiled from: CCCOneApplication+Ext.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.CCCOneApplication_ExtKt$onInvoiceScanNotificationReceived$2", f = "CCCOneApplication+Ext.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {123}, m = "invokeSuspend", n = {"foregroundActivity", "opt1$iv", "opt2$iv", "appDialog", "context", "$this$invokeSuspend_u24lambda_u240_u240", "$i$f$unwrapAll", "$i$a$-unwrapAll-CCCOneApplication_ExtKt$onInvoiceScanNotificationReceived$2$1", "$i$a$-run-CCCOneApplication_ExtKt$onInvoiceScanNotificationReceived$2$1$1"}, nl = {124}, s = {"L$0", "L$1", "L$2", "L$5", "L$6", "L$7", "I$0", "I$1", "I$2"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ EventBus $eventBus;
        final /* synthetic */ InvoiceScanNotification $notification;
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(InvoiceScanNotification invoiceScanNotification, EventBus eventBus, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$notification = invoiceScanNotification;
            this.$eventBus = eventBus;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$notification, this.$eventBus, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            InvoiceScanNotification invoiceScanNotification;
            EventBus eventBus;
            LoadingViewController loadingViewController;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Context foregroundActivity = CCCOneApplication.INSTANCE.getInstance().getForegroundActivity();
                ApplicationDialog applicationDialogAppDialog = foregroundActivity != null ? Context_ExtKt.appDialog(foregroundActivity) : null;
                InvoiceScanNotification invoiceScanNotification2 = this.$notification;
                EventBus eventBus2 = this.$eventBus;
                if (foregroundActivity != null && applicationDialogAppDialog != null) {
                    if (invoiceScanNotification2.isSuccess()) {
                        LoadingViewController loadingViewControllerCreate = LoadingViewController.INSTANCE.create((Activity) foregroundActivity, "Invoice Ready", "Completed processing for one or more invoices.", false);
                        loadingViewControllerCreate.show();
                        this.L$0 = SpillingKt.nullOutSpilledVariable(foregroundActivity);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(foregroundActivity);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(applicationDialogAppDialog);
                        this.L$3 = invoiceScanNotification2;
                        this.L$4 = eventBus2;
                        this.L$5 = SpillingKt.nullOutSpilledVariable(applicationDialogAppDialog);
                        this.L$6 = SpillingKt.nullOutSpilledVariable(foregroundActivity);
                        this.L$7 = loadingViewControllerCreate;
                        this.I$0 = 0;
                        this.I$1 = 0;
                        this.I$2 = 0;
                        this.label = 1;
                        if (DelayKt.delay(5000L, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        invoiceScanNotification = invoiceScanNotification2;
                        eventBus = eventBus2;
                        loadingViewController = loadingViewControllerCreate;
                    } else {
                        long invoiceExtractId = invoiceScanNotification2.getInvoiceExtractId();
                        String errorMessage = invoiceScanNotification2.getErrorMessage();
                        if (errorMessage == null) {
                            errorMessage = "<empty>";
                        }
                        applicationDialogAppDialog.displayError(new InvoiceScanNotificationError(invoiceExtractId, errorMessage), "An error occurred processing invoice");
                        eventBus2.publish(new InvoiceNotificationReceivedEvent(invoiceScanNotification2.getInvoiceExtractId(), invoiceScanNotification2.isSuccess()));
                    }
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            loadingViewController = (LoadingViewController) this.L$7;
            eventBus = (EventBus) this.L$4;
            invoiceScanNotification = (InvoiceScanNotification) this.L$3;
            ResultKt.throwOnFailure(obj);
            LoadingViewController.hide$default(loadingViewController, false, null, 3, null);
            eventBus.publish(new InvoiceNotificationReceivedEvent(invoiceScanNotification.getInvoiceExtractId(), invoiceScanNotification.isSuccess()));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object onInvoiceScanNotificationReceived(EventBus eventBus, InvoiceScanNotification invoiceScanNotification, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass2(invoiceScanNotification, eventBus, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    private static final void onTaskNotificationReceived$trackAnalytic(CCCOneApplication cCCOneApplication) {
        Tracer.traceInfo("Task notification recieved but not on home VC", new Object[0]);
        cCCOneApplication.getAnalyticsService().mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_PUSH_NOTIFICATION, EventNames.EVENT_NAME_PUSH_NOTIFICATION_CLICK_OUTSIDE_HOME, EventNames.Categories.EVENT_CATEGORY_NAME_WORKFILE_TASKS);
    }

    public static final void onTaskNotificationReceived(CCCOneApplication cCCOneApplication, Notification task) {
        Intrinsics.checkNotNullParameter(cCCOneApplication, "<this>");
        Intrinsics.checkNotNullParameter(task, "task");
        Context foregroundActivity = cCCOneApplication.getForegroundActivity();
        if (foregroundActivity != null) {
            if (foregroundActivity instanceof MainActivity) {
                if (((MainActivity) foregroundActivity).getMainLayoutViewController().requireTopViewController() instanceof HomeViewController) {
                    return;
                }
                task.setHandled(true);
                onTaskNotificationReceived$trackAnalytic(cCCOneApplication);
                return;
            }
            if (foregroundActivity instanceof PinLoginActivity) {
                onTaskNotificationReceived$trackAnalytic(cCCOneApplication);
            } else {
                task.setHandled(true);
                onTaskNotificationReceived$trackAnalytic(cCCOneApplication);
            }
        }
    }
}
