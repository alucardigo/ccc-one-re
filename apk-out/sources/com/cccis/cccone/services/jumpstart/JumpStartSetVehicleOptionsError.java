package com.cccis.cccone.services.jumpstart;

import androidx.core.app.NotificationCompat;
import com.cccis.cccone.services.estimating.EaaSError;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JumpStartService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/services/jumpstart/JumpStartSetVehicleOptionsError;", "Lcom/cccis/cccone/services/estimating/EaaSError;", NotificationCompat.CATEGORY_MESSAGE, "", "innerEx", "Ljava/lang/Exception;", "<init>", "(Ljava/lang/String;Ljava/lang/Exception;)V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class JumpStartSetVehicleOptionsError extends EaaSError {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JumpStartSetVehicleOptionsError(String msg, Exception innerEx) {
        super(msg, innerEx, null, 4, null);
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(innerEx, "innerEx");
    }
}
