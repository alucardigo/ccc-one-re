package com.cccis.cccone.views.myPay.paySheet;

import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: PaysheetActivity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"dashboardContextExtraKey", "", "LocalPaysheetContext", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Lcom/cccis/cccone/views/myPay/paySheet/PaysheetContext;", "getLocalPaysheetContext", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class PaysheetActivityKt {
    private static final ProvidableCompositionLocal<PaysheetContext> LocalPaysheetContext = CompositionLocalKt.compositionLocalOf$default(null, new Function0() { // from class: com.cccis.cccone.views.myPay.paySheet.PaysheetActivityKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PaysheetActivityKt.LocalPaysheetContext$lambda$0();
        }
    }, 1, null);
    public static final String dashboardContextExtraKey = "DASHBOARD_CONTEXT_EXTRA_KEY";

    public static final ProvidableCompositionLocal<PaysheetContext> getLocalPaysheetContext() {
        return LocalPaysheetContext;
    }

    static final PaysheetContext LocalPaysheetContext$lambda$0() {
        throw new IllegalStateException("No PaysheetContext provided".toString());
    }
}
