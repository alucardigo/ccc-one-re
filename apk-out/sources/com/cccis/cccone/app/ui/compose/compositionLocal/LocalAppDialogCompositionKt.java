package com.cccis.cccone.app.ui.compose.compositionLocal;

import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import com.cccis.framework.ui.android.ApplicationDialog;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: LocalAppDialogComposition.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"LocalAppDialog", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Lcom/cccis/framework/ui/android/ApplicationDialog;", "getLocalAppDialog", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class LocalAppDialogCompositionKt {
    private static final ProvidableCompositionLocal<ApplicationDialog> LocalAppDialog = CompositionLocalKt.compositionLocalOf$default(null, new Function0() { // from class: com.cccis.cccone.app.ui.compose.compositionLocal.LocalAppDialogCompositionKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LocalAppDialogCompositionKt.LocalAppDialog$lambda$0();
        }
    }, 1, null);

    public static final ProvidableCompositionLocal<ApplicationDialog> getLocalAppDialog() {
        return LocalAppDialog;
    }

    static final ApplicationDialog LocalAppDialog$lambda$0() {
        throw new IllegalStateException("No AppDialog provided".toString());
    }
}
