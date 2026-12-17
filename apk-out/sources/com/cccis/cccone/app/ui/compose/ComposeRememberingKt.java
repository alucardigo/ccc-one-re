package com.cccis.cccone.app.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import com.cccis.framework.core.android.objectModel.IDisposable;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ComposeRemembering.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a%\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00010\u0004H\u0007¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"rememberDisposable", "T", "Lcom/cccis/framework/core/android/objectModel/IDisposable;", "factory", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)Lcom/cccis/framework/core/android/objectModel/IDisposable;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ComposeRememberingKt {
    public static final <T extends IDisposable> T rememberDisposable(Function0<? extends T> factory, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        ComposerKt.sourceInformationMarkerStart(composer, -938527158, "C(rememberDisposable)N(factory)9@335L34,13@404L70,13@375L99:ComposeRemembering.kt#yc0xj2");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-938527158, i, -1, "com.cccis.cccone.app.ui.compose.rememberDisposable (ComposeRemembering.kt:8)");
        }
        ComposerKt.sourceInformationMarkerStart(composer, 18536044, "CC(remember):ComposeRemembering.kt#9igjgp");
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = (IDisposable) factory.invoke();
            composer.updateRememberedValue(objRememberedValue);
        }
        final T t = (T) objRememberedValue;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, 18538288, "CC(remember):ComposeRemembering.kt#9igjgp");
        boolean zChangedInstance = composer.changedInstance(t);
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.app.ui.compose.ComposeRememberingKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ComposeRememberingKt.rememberDisposable$lambda$1$0(t, (DisposableEffectScope) obj);
                }
            };
            composer.updateRememberedValue(objRememberedValue2);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        EffectsKt.DisposableEffect(t, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue2, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return t;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult rememberDisposable$lambda$1$0(final IDisposable iDisposable, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.cccis.cccone.app.ui.compose.ComposeRememberingKt$rememberDisposable$lambda$1$0$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                iDisposable.dispose();
            }
        };
    }
}
