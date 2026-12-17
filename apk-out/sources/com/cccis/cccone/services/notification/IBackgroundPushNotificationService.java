package com.cccis.cccone.services.notification;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: IPushNotificationService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0004H¦@¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\bH&R\u001a\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u0004\u0018\u00010\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/services/notification/IBackgroundPushNotificationService;", "", "notifications", "Lkotlinx/coroutines/flow/Flow;", "Lcom/cccis/cccone/services/notification/Notification;", "getNotifications", "()Lkotlinx/coroutines/flow/Flow;", "notificationToken", "", "getNotificationToken", "()Ljava/lang/String;", "onNotificationReceived", "", "notification", "(Lcom/cccis/cccone/services/notification/Notification;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setNotificationToken", "token", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IBackgroundPushNotificationService {
    String getNotificationToken();

    Flow<Notification> getNotifications();

    Object onNotificationReceived(Notification notification, Continuation<? super Unit> continuation);

    void setNotificationToken(String token);
}
