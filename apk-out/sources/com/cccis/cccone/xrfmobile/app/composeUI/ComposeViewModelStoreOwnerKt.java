package com.cccis.cccone.xrfmobile.app.composeUI;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ComposeViewModelStoreOwner.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a \u0010\u0000\u001a\u00020\u00012\u0011\u0010\u0002\u001a\r\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u0004H\u0007¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"ProvidesViewModelStoreOwner", "", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ComposeViewModelStoreOwnerKt {
    static final Unit ProvidesViewModelStoreOwner$lambda$2(Function2 function2, int i, Composer composer, int i2) {
        ProvidesViewModelStoreOwner(function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void ProvidesViewModelStoreOwner(final Function2<? super Composer, ? super Integer, Unit> content, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(-163968903);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(ProvidesViewModelStoreOwner)N(content)31@1154L41,32@1280L25,32@1200L105:ComposeViewModelStoreOwner.kt#o0p3b8");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(content) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-163968903, i2, -1, "com.cccis.cccone.xrfmobile.app.composeUI.ProvidesViewModelStoreOwner (ComposeViewModelStoreOwner.kt:30)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1339677314, "CC(remember):ComposeViewModelStoreOwner.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new ComposeViewModelStoreOwner();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CompositionLocalKt.CompositionLocalProvider(LocalViewModelStoreOwner.INSTANCE.provides((ComposeViewModelStoreOwner) objRememberedValue), ComposableLambdaKt.rememberComposableLambda(132709305, true, new Function2() { // from class: com.cccis.cccone.xrfmobile.app.composeUI.ComposeViewModelStoreOwnerKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ComposeViewModelStoreOwnerKt.ProvidesViewModelStoreOwner$lambda$1(content, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ProvidedValue.$stable | 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.xrfmobile.app.composeUI.ComposeViewModelStoreOwnerKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ComposeViewModelStoreOwnerKt.ProvidesViewModelStoreOwner$lambda$2(content, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit ProvidesViewModelStoreOwner$lambda$1(Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C33@1290L9:ComposeViewModelStoreOwner.kt#o0p3b8");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(132709305, i, -1, "com.cccis.cccone.xrfmobile.app.composeUI.ProvidesViewModelStoreOwner.<anonymous> (ComposeViewModelStoreOwner.kt:33)");
            }
            function2.invoke(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
