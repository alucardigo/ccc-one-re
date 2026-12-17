package com.cccis.cccone.views.repairMethods;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import com.google.android.gms.common.internal.ImagesContract;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;

/* JADX INFO: compiled from: RepairMethodsSideNavView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a5\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0016\u0010\u0006\u001a\u0012\u0012\b\u0012\u00060\bj\u0002`\t\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"RepairMethodsSideNavView", "", ImagesContract.URL, "", "viewModel", "Lcom/cccis/cccone/views/repairMethods/RepairMethodsViewModel;", "onError", "Lkotlin/Function1;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "(Ljava/lang/String;Lcom/cccis/cccone/views/repairMethods/RepairMethodsViewModel;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class RepairMethodsSideNavViewKt {
    static final Unit RepairMethodsSideNavView$lambda$1(String str, RepairMethodsViewModel repairMethodsViewModel, Function1 function1, int i, Composer composer, int i2) {
        RepairMethodsSideNavView(str, repairMethodsViewModel, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void RepairMethodsSideNavView(String url, RepairMethodsViewModel viewModel, Function1<? super Exception, Unit> onError, Composer composer, final int i) {
        int i2;
        final String str;
        final RepairMethodsViewModel repairMethodsViewModel;
        final Function1<? super Exception, Unit> function1;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onError, "onError");
        Composer composerStartRestartGroup = composer.startRestartGroup(1160175173);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(RepairMethodsSideNavView)N(url,viewModel,onError)12@395L23,8@273L173:RepairMethodsSideNavView.kt#bj9xpk");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(url) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(viewModel) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onError) ? 256 : 128;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            str = url;
            repairMethodsViewModel = viewModel;
            function1 = onError;
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1160175173, i2, -1, "com.cccis.cccone.views.repairMethods.RepairMethodsSideNavView (RepairMethodsSideNavView.kt:7)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1763146308, "CC(remember):RepairMethodsSideNavView.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(viewModel);
            RepairMethodsSideNavViewKt$RepairMethodsSideNavView$1$1 repairMethodsSideNavViewKt$RepairMethodsSideNavView$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || repairMethodsSideNavViewKt$RepairMethodsSideNavView$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                repairMethodsSideNavViewKt$RepairMethodsSideNavView$1$1RememberedValue = new RepairMethodsSideNavViewKt$RepairMethodsSideNavView$1$1(viewModel);
                composerStartRestartGroup.updateRememberedValue(repairMethodsSideNavViewKt$RepairMethodsSideNavView$1$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            str = url;
            repairMethodsViewModel = viewModel;
            function1 = onError;
            RepairMethodsWebViewKt.RepairMethodsWebView(str, null, repairMethodsViewModel, true, (Function1) ((KFunction) repairMethodsSideNavViewKt$RepairMethodsSideNavView$1$1RememberedValue), function1, composerStartRestartGroup, (i2 & 14) | 3072 | ((i2 << 3) & 896) | ((i2 << 9) & 458752), 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.repairMethods.RepairMethodsSideNavViewKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RepairMethodsSideNavViewKt.RepairMethodsSideNavView$lambda$1(str, repairMethodsViewModel, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
