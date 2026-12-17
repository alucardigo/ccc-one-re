package com.cccis.cccone.app.ui.compose;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import com.cccis.cccone.app.AppComponent;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.dependencyInjection.IAppComponentProvider;
import com.cccis.framework.core.common.dependencyInjection.IDaggerComponent;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BaseActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Context+Ext.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002\u001a\f\u0010\u0003\u001a\u0004\u0018\u00010\u0004*\u00020\u0002\u001a\f\u0010\u0005\u001a\u0004\u0018\u00010\u0006*\u00020\u0002¨\u0006\u0007"}, d2 = {"appDialog", "Lcom/cccis/framework/ui/android/ApplicationDialog;", "Landroid/content/Context;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "activity", "Landroid/app/Activity;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class Context_ExtKt {
    public static final ApplicationDialog appDialog(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Activity activity = activity(context);
        if (activity != null) {
            BaseActivity baseActivity = activity instanceof BaseActivity ? (BaseActivity) activity : null;
            if (baseActivity != null) {
                return baseActivity.getAppDialog();
            }
        }
        return null;
    }

    public static final IAnalyticsService analyticsService(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Object applicationContext = context.getApplicationContext();
        IAppComponentProvider iAppComponentProvider = applicationContext instanceof IAppComponentProvider ? (IAppComponentProvider) applicationContext : null;
        if (iAppComponentProvider != null) {
            IDaggerComponent appComponent = iAppComponentProvider.getAppComponent();
            AppComponent appComponent2 = appComponent instanceof AppComponent ? (AppComponent) appComponent : null;
            if (appComponent2 != null) {
                return appComponent2.getAnalyticsService();
            }
        }
        return null;
    }

    public static final Activity activity(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
            Intrinsics.checkNotNullExpressionValue(context, "getBaseContext(...)");
        }
        return null;
    }
}
