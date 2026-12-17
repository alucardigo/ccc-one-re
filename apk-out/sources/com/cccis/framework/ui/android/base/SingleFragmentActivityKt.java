package com.cccis.framework.ui.android.base;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SingleFragmentActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aC\u0010\u0004\u001a\u00020\u0005\"\b\b\u0000\u0010\u0006*\u00020\u0007*\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00060\n2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0002\u0010\u0010\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"KEY_CLASS", "", "KEY_ARGS", "KEY_THEME", "createIntentForSingleFragmentActivity", "Landroid/content/Intent;", "T", "Lcom/cccis/framework/ui/android/base/ViewControllerFragment;", "Landroid/content/Context;", "viewControllerFragmentClass", "Ljava/lang/Class;", "theme", "", "argProvider", "Lkotlin/Function0;", "Landroid/os/Bundle;", "(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/Integer;Lkotlin/jvm/functions/Function0;)Landroid/content/Intent;", "FrameworkUI"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class SingleFragmentActivityKt {
    private static final String KEY_ARGS = "key-view-controller-fragment-args";
    private static final String KEY_CLASS = "key-view-controller-fragment-class";
    private static final String KEY_THEME = "key-view-controller-fragment-theme";

    public static /* synthetic */ Intent createIntentForSingleFragmentActivity$default(Context context, Class cls, Integer num, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        if ((i & 4) != 0) {
            function0 = new Function0() { // from class: com.cccis.framework.ui.android.base.SingleFragmentActivityKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SingleFragmentActivityKt.createIntentForSingleFragmentActivity$lambda$0();
                }
            };
        }
        return createIntentForSingleFragmentActivity(context, cls, num, function0);
    }

    static final Bundle createIntentForSingleFragmentActivity$lambda$0() {
        return new Bundle();
    }

    public static final <T extends ViewControllerFragment> Intent createIntentForSingleFragmentActivity(Context context, Class<T> viewControllerFragmentClass, Integer num, Function0<Bundle> argProvider) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(viewControllerFragmentClass, "viewControllerFragmentClass");
        Intrinsics.checkNotNullParameter(argProvider, "argProvider");
        Intent intentPutExtra = new Intent(context, (Class<?>) SingleFragmentActivity.class).addFlags(67108864).putExtra(KEY_THEME, num).putExtra(KEY_CLASS, viewControllerFragmentClass).putExtra(KEY_ARGS, argProvider.invoke());
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
        return intentPutExtra;
    }
}
