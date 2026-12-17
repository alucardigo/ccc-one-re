package com.cccis.framework.ui.android.base;

import android.app.Activity;
import android.os.Bundle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewControllerFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aW\u0010\u0002\u001a\u00020\u0003\"\n\b\u0000\u0010\u0004\u0018\u0001*\u00020\u0005*\u00020\u00062\u000e\b\n\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u000b\u001a\u00020\u00012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\bH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\r\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000e"}, d2 = {"NO_REQUEST_CODE", "", "startSingleFragmentActivity", "", "VC", "Lcom/cccis/framework/ui/android/base/ViewControllerFragment;", "Landroid/app/Activity;", "bundleArgProvider", "Lkotlin/Function0;", "Landroid/os/Bundle;", "theme", "requestCode", "callback", "(Landroid/app/Activity;Lkotlin/jvm/functions/Function0;Ljava/lang/Integer;ILkotlin/jvm/functions/Function0;)V", "FrameworkUI"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ViewControllerFragmentKt {
    public static final int NO_REQUEST_CODE = -1;

    public static /* synthetic */ void startSingleFragmentActivity$default(Activity activity, Function0 bundleArgProvider, Integer num, int i, Function0 callback, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            bundleArgProvider = new Function0<Bundle>() { // from class: com.cccis.framework.ui.android.base.ViewControllerFragmentKt.startSingleFragmentActivity.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final Bundle invoke() {
                    return new Bundle();
                }
            };
        }
        if ((i2 & 2) != 0) {
            num = null;
        }
        if ((i2 & 4) != 0) {
            i = -1;
        }
        if ((i2 & 8) != 0) {
            callback = new Function0<Unit>() { // from class: com.cccis.framework.ui.android.base.ViewControllerFragmentKt.startSingleFragmentActivity.2
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(bundleArgProvider, "bundleArgProvider");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.reifiedOperationMarker(4, "VC");
        activity.startActivityForResult(SingleFragmentActivityKt.createIntentForSingleFragmentActivity(activity, ViewControllerFragment.class, num, bundleArgProvider), i);
        callback.invoke();
    }

    public static final /* synthetic */ <VC extends ViewControllerFragment> void startSingleFragmentActivity(Activity activity, Function0<Bundle> bundleArgProvider, Integer num, int i, Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(bundleArgProvider, "bundleArgProvider");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.reifiedOperationMarker(4, "VC");
        activity.startActivityForResult(SingleFragmentActivityKt.createIntentForSingleFragmentActivity(activity, ViewControllerFragment.class, num, bundleArgProvider), i);
        callback.invoke();
    }
}
