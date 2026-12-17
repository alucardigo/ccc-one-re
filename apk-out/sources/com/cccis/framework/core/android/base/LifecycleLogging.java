package com.cccis.framework.core.android.base;

import android.content.Intent;
import com.cccis.framework.core.android.tools.StringExtensionsKt;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LifecycleLogging.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0007J+\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007¢\u0006\u0002\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/cccis/framework/core/android/base/LifecycleLogging;", "", "<init>", "()V", "onActivityResultString", "", "requestCode", "", "resultCode", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "Landroid/content/Intent;", "onRequestPermissionsResultString", "permissions", "", "grantResults", "", "(I[Ljava/lang/String;[I)Ljava/lang/String;", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LifecycleLogging {
    public static final LifecycleLogging INSTANCE = new LifecycleLogging();

    private LifecycleLogging() {
    }

    @JvmStatic
    public static final String onActivityResultString(int requestCode, int resultCode, Intent data) {
        return "onActivityResult requestCode=" + requestCode + ", resultCode=" + resultCode + ", data=" + data;
    }

    @JvmStatic
    public static final String onRequestPermissionsResultString(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        return "onRequestPermissionsResult requestCode=" + requestCode + ", permissions=[" + StringExtensionsKt.stringify(permissions) + "], grantResults=[" + StringExtensionsKt.stringify(grantResults) + "]";
    }
}
