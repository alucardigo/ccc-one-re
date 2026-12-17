package com.cccis.framework.core.android.base;

import android.content.Intent;
import com.cccis.framework.core.common.api.Tracer;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LifecycleLogging.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u001a-\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\t\u001a$\u0010\n\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\r¨\u0006\u000e"}, d2 = {"onRequestPermissionsResult", "", "", "requestCode", "", "permissions", "", "grantResults", "", "(Ljava/lang/String;I[Ljava/lang/String;[I)V", "onActivityResult", "resultCode", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "Landroid/content/Intent;", "FrameworkCore"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class LifecycleLoggingKt {
    public static final void onRequestPermissionsResult(String str, int i, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        Tracer.traceDebug(str + "::" + LifecycleLogging.onRequestPermissionsResultString(i, permissions, grantResults), new Object[0]);
    }

    public static final void onActivityResult(String str, int i, int i2, Intent intent) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Tracer.traceDebug(str + "::" + LifecycleLogging.onActivityResultString(i, i2, intent), new Object[0]);
    }
}
