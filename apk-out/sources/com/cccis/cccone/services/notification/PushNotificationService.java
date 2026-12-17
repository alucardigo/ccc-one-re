package com.cccis.cccone.services.notification;

import com.cccis.cccone.constants.EventNames;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: PushNotificationService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Singleton
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u000eH\u0016J\u0010\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0019"}, d2 = {"Lcom/cccis/cccone/services/notification/PushNotificationService;", "Lcom/cccis/cccone/services/notification/IBackgroundPushNotificationService;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "<init>", "(Lcom/cccis/framework/core/common/analytics/IAnalyticsService;)V", "notificationFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/cccis/cccone/services/notification/Notification;", "notifications", "Lkotlinx/coroutines/flow/Flow;", "getNotifications", "()Lkotlinx/coroutines/flow/Flow;", "_notificationToken", "", "notificationToken", "getNotificationToken", "()Ljava/lang/String;", "onNotificationReceived", "", "notification", "(Lcom/cccis/cccone/services/notification/Notification;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setNotificationToken", "token", "trackAnalytic", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PushNotificationService implements IBackgroundPushNotificationService {
    public static final int $stable = 8;
    private String _notificationToken;
    private final IAnalyticsService analyticsService;
    private final MutableStateFlow<Notification> notificationFlow;

    /* JADX INFO: renamed from: com.cccis.cccone.services.notification.PushNotificationService$onNotificationReceived$1, reason: invalid class name */
    /* JADX INFO: compiled from: PushNotificationService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.notification.PushNotificationService", f = "PushNotificationService.kt", i = {0}, l = {31}, m = "onNotificationReceived", n = {"notification"}, nl = {32}, s = {"L$0"}, v = 2)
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
            return PushNotificationService.this.onNotificationReceived(null, this);
        }
    }

    @Inject
    public PushNotificationService(IAnalyticsService analyticsService) {
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        this.analyticsService = analyticsService;
        this.notificationFlow = StateFlowKt.MutableStateFlow(null);
    }

    @Override // com.cccis.cccone.services.notification.IBackgroundPushNotificationService
    public Flow<Notification> getNotifications() {
        return FlowKt.asSharedFlow(this.notificationFlow);
    }

    @Override // com.cccis.cccone.services.notification.IBackgroundPushNotificationService
    /* JADX INFO: renamed from: getNotificationToken, reason: from getter */
    public String get_notificationToken() {
        return this._notificationToken;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.cccis.cccone.services.notification.IBackgroundPushNotificationService
    public Object onNotificationReceived(Notification notification, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MutableStateFlow<Notification> mutableStateFlow = this.notificationFlow;
            anonymousClass1.L$0 = notification;
            anonymousClass1.label = 1;
            if (mutableStateFlow.emit(notification, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            notification = (Notification) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        trackAnalytic(notification);
        return Unit.INSTANCE;
    }

    @Override // com.cccis.cccone.services.notification.IBackgroundPushNotificationService
    public void setNotificationToken(String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        this._notificationToken = token;
    }

    private final void trackAnalytic(Notification notification) {
        if (notification instanceof TaskNotification) {
            this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_PUSH_NOTIFICATION, EventNames.EVENT_NAME_PUSH_NOTIFICATION_CLICK, EventNames.Categories.EVENT_CATEGORY_NAME_WORKFILE_TASKS);
        } else if (notification instanceof InvoiceScanNotification) {
            this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_PUSH_NOTIFICATION, EventNames.EVENT_NAME_PUSH_NOTIFICATION_CLICK, "InvoiceScan");
        }
    }
}
