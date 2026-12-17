package com.cccis.cccone.services.notification;

import android.os.Bundle;
import com.google.firebase.messaging.Constants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PushNotificationFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/cccis/cccone/services/notification/PushNotificationFactory;", "", "<init>", "()V", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PushNotificationFactory {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: PushNotificationFactory.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\u0010\b\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\t¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/services/notification/PushNotificationFactory$Companion;", "", "<init>", "()V", "createInstance", "Lcom/cccis/cccone/services/notification/Notification;", "bundle", "Landroid/os/Bundle;", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Notification createInstance(Bundle bundle) {
            InvoiceScanNotification invoiceScanNotificationFrom;
            String string;
            if (bundle != null && (string = bundle.getString("workerTaskId")) != null) {
                return new TaskNotification(Long.parseLong(string));
            }
            if (bundle == null || bundle.getString("invoiceExtractId") == null || (invoiceScanNotificationFrom = InvoiceScanNotification.INSTANCE.from(bundle)) == null) {
                return null;
            }
            return invoiceScanNotificationFrom;
        }

        public final Notification createInstance(Map<?, ?> data) {
            Intrinsics.checkNotNullParameter(data, "data");
            Object obj = data.get("workerTaskId");
            String str = obj instanceof String ? (String) obj : null;
            Long lValueOf = str != null ? Long.valueOf(Long.parseLong(str)) : null;
            if (lValueOf != null) {
                return new TaskNotification(lValueOf.longValue());
            }
            InvoiceScanNotification invoiceScanNotificationFrom = InvoiceScanNotification.INSTANCE.from(data);
            if (invoiceScanNotificationFrom != null) {
                return invoiceScanNotificationFrom;
            }
            return null;
        }
    }
}
