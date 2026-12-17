package com.cccis.cccone.app.ui.compose.compositionLocal;

import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import com.cccis.framework.ui.widget.IDrawerController;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: LocalDrawerControllerComposition.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"LocalDrawerController", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Lcom/cccis/framework/ui/widget/IDrawerController;", "getLocalDrawerController", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class LocalDrawerControllerCompositionKt {
    private static final ProvidableCompositionLocal<IDrawerController> LocalDrawerController = CompositionLocalKt.compositionLocalOf$default(null, new Function0() { // from class: com.cccis.cccone.app.ui.compose.compositionLocal.LocalDrawerControllerCompositionKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LocalDrawerControllerCompositionKt.LocalDrawerController$lambda$0();
        }
    }, 1, null);

    public static final ProvidableCompositionLocal<IDrawerController> getLocalDrawerController() {
        return LocalDrawerController;
    }

    static final IDrawerController LocalDrawerController$lambda$0() {
        throw new IllegalStateException("No DrawerController provided".toString());
    }
}
