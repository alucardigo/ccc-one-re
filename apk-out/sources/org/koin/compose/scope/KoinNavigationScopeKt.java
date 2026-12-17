package org.koin.compose.scope;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.navigation.NavBackStackEntry;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.compose.ComposeContextWrapper;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.Koin;
import org.koin.core.annotation.KoinExperimentalAPI;
import org.koin.core.qualifier.TypeQualifier;
import org.koin.core.scope.Scope;
import org.koin.mp.KoinPlatform;

/* JADX INFO: compiled from: KoinNavigationScope.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a(\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u0006H\u0007¢\u0006\u0002\u0010\u0007\u001a\u0015\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"KoinNavigationScope", "", "backStackEntry", "Landroidx/navigation/NavBackStackEntry;", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Landroidx/navigation/NavBackStackEntry;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "rememberKoinNavigationScope", "Lorg/koin/core/scope/Scope;", "scope", "(Lorg/koin/core/scope/Scope;Landroidx/compose/runtime/Composer;I)Lorg/koin/core/scope/Scope;", "koin-compose-viewmodel-navigation_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class KoinNavigationScopeKt {
    static final Unit KoinNavigationScope$lambda$2(NavBackStackEntry navBackStackEntry, Function2 function2, int i, Composer composer, int i2) {
        KoinNavigationScope(navBackStackEntry, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @FunctionKeyMeta(endOffset = 1683, key = 1117611798, startOffset = 1273)
    @KoinExperimentalAPI
    public static final void KoinNavigationScope(final NavBackStackEntry backStackEntry, final Function2<? super Composer, ? super Integer, Unit> content, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(1117611798);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(KoinNavigationScope)N(backStackEntry,content)36@1393L118,39@1516L34,42@1656L25,40@1555L126:KoinNavigationScope.kt#4cyfz7");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(backStackEntry) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(content) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1117611798, i2, -1, "org.koin.compose.scope.KoinNavigationScope (KoinNavigationScope.kt:35)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 283117836, "CC(remember):KoinNavigationScope.kt#9igjgp");
            boolean zChanged = composerStartRestartGroup.changed(backStackEntry);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                Koin koin = KoinPlatform.INSTANCE.getKoin();
                String id = backStackEntry.getId();
                TypeQualifier typeQualifier = new TypeQualifier(Reflection.getOrCreateKotlinClass(NavBackStackEntry.class));
                objRememberedValue = koin.getScopeRegistry().getScopeOrNull(id);
                if (objRememberedValue == null) {
                    objRememberedValue = Koin.createScope$default(koin, id, typeQualifier, null, null, 12, null);
                }
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Scope scope = (Scope) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            rememberKoinNavigationScope(scope, composerStartRestartGroup, 0);
            CompositionLocalKt.CompositionLocalProvider(KoinApplicationKt.getLocalKoinScopeContext().provides(new ComposeContextWrapper<>(scope, null, 2, null)), ComposableLambdaKt.rememberComposableLambda(1607359446, true, new Function2() { // from class: org.koin.compose.scope.KoinNavigationScopeKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return KoinNavigationScopeKt.KoinNavigationScope$lambda$1(content, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ProvidedValue.$stable | 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: org.koin.compose.scope.KoinNavigationScopeKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return KoinNavigationScopeKt.KoinNavigationScope$lambda$2(backStackEntry, content, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @FunctionKeyMeta(endOffset = 1681, key = 1607359446, startOffset = 1656)
    static final Unit KoinNavigationScope$lambda$1(Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C43@1666L9:KoinNavigationScope.kt#4cyfz7");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1607359446, i, -1, "org.koin.compose.scope.KoinNavigationScope.<anonymous> (KoinNavigationScope.kt:43)");
            }
            function2.invoke(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @FunctionKeyMeta(endOffset = 2474, key = 1903573180, startOffset = 2299)
    @KoinExperimentalAPI
    public static final Scope rememberKoinNavigationScope(Scope scope, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        ComposerKt.sourceInformationMarkerStart(composer, 1903573180, "C(rememberKoinNavigationScope)N(scope)63@2372L75:KoinNavigationScope.kt#4cyfz7");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1903573180, i, -1, "org.koin.compose.scope.rememberKoinNavigationScope (KoinNavigationScope.kt:62)");
        }
        ComposerKt.sourceInformationMarkerStart(composer, -322239705, "CC(remember):KoinNavigationScope.kt#9igjgp");
        boolean zChanged = composer.changed(scope);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new CompositionKoinNavigationScopeLoader(scope);
            composer.updateRememberedValue(objRememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        Scope scope2 = ((CompositionKoinNavigationScopeLoader) objRememberedValue).getScope();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return scope2;
    }
}
