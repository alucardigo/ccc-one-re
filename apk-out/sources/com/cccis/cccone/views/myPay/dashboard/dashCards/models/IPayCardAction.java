package com.cccis.cccone.views.myPay.dashboard.dashCards.models;

import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: PaysheetAction.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\bJ\u0010\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/myPay/dashboard/dashCards/models/IPayCardAction;", "", "actionDescription", "", "getActionDescription", "()Ljava/lang/String;", "onAction", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onError", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IPayCardAction {
    String getActionDescription();

    Object onAction(Continuation<? super Unit> continuation);

    void onError(Throwable error);
}
