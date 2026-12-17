package com.cccis.framework.core.android.tools;

import android.app.Activity;
import android.content.Context;

/* JADX INFO: loaded from: classes7.dex */
public final class ContextUtil {
    public static boolean isContextValid(Context context) {
        if (!(context instanceof Activity)) {
            return true;
        }
        Activity activity = (Activity) context;
        return (activity.isFinishing() || activity.isDestroyed()) ? false : true;
    }
}
