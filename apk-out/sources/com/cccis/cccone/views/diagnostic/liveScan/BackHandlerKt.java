package com.cccis.cccone.views.diagnostic.liveScan;

import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.OnBackPressedDispatcherOwner;
import androidx.activity.compose.LocalOnBackPressedDispatcherOwner;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.LifecycleOwner;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: BackHandler.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a-\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0007¢\u0006\u0002\u0010\t¨\u0006\n²\u0006\u0010\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u008a\u0084\u0002"}, d2 = {"addBackHandler", "Landroidx/activity/OnBackPressedCallback;", "enabled", "", "composableCoroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "onBack", "Lkotlin/Function0;", "", "(ZLkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)Landroidx/activity/OnBackPressedCallback;", "androidApp", "currentOnBack"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class BackHandlerKt {
    public static final OnBackPressedCallback addBackHandler(final boolean z, final CoroutineScope composableCoroutineScope, Function0<Unit> onBack, Composer composer, int i, int i2) {
        Intrinsics.checkNotNullParameter(composableCoroutineScope, "composableCoroutineScope");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        ComposerKt.sourceInformationMarkerStart(composer, -165664835, "C(addBackHandler)N(enabled,composableCoroutineScope,onBack)25@909L28,28@1036L176,37@1310L42,37@1299L53,41@1424L7,45@1596L7,46@1655L227,46@1606L276:BackHandler.kt#d50x0z");
        boolean z2 = true;
        if ((i2 & 1) != 0) {
            z = true;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-165664835, i, -1, "com.cccis.cccone.views.diagnostic.liveScan.addBackHandler (BackHandler.kt:23)");
        }
        final State stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(onBack, composer, (i >> 6) & 14);
        ComposerKt.sourceInformationMarkerStart(composer, -290104947, "CC(remember):BackHandler.kt#9igjgp");
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new OnBackPressedCallback(z) { // from class: com.cccis.cccone.views.diagnostic.liveScan.BackHandlerKt$addBackHandler$backCallback$1$1
                @Override // androidx.activity.OnBackPressedCallback
                public void handleOnBackPressed() {
                    BuildersKt__Builders_commonKt.launch$default(composableCoroutineScope, null, null, new BackHandlerKt$addBackHandler$backCallback$1$1$handleOnBackPressed$1(stateRememberUpdatedState, null), 3, null);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        final BackHandlerKt$addBackHandler$backCallback$1$1 backHandlerKt$addBackHandler$backCallback$1$1 = (BackHandlerKt$addBackHandler$backCallback$1$1) objRememberedValue;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, -290096313, "CC(remember):BackHandler.kt#9igjgp");
        boolean zChangedInstance = composer.changedInstance(backHandlerKt$addBackHandler$backCallback$1$1);
        if ((((i & 14) ^ 6) <= 4 || !composer.changed(z)) && (i & 6) != 4) {
            z2 = false;
        }
        boolean z3 = zChangedInstance | z2;
        Object objRememberedValue2 = composer.rememberedValue();
        if (z3 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.diagnostic.liveScan.BackHandlerKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BackHandlerKt.addBackHandler$lambda$2$0(backHandlerKt$addBackHandler$backCallback$1$1, z);
                }
            };
            composer.updateRememberedValue(objRememberedValue2);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        EffectsKt.SideEffect((Function0) objRememberedValue2, composer, 0);
        OnBackPressedDispatcherOwner current = LocalOnBackPressedDispatcherOwner.INSTANCE.getCurrent(composer, LocalOnBackPressedDispatcherOwner.$stable);
        if (current == null) {
            throw new IllegalStateException("No OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner".toString());
        }
        final OnBackPressedDispatcher onBackPressedDispatcher = current.getOnBackPressedDispatcher();
        ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner = AndroidCompositionLocals_androidKt.getLocalLifecycleOwner();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = composer.consume(localLifecycleOwner);
        ComposerKt.sourceInformationMarkerEnd(composer);
        final LifecycleOwner lifecycleOwner = (LifecycleOwner) objConsume;
        ComposerKt.sourceInformationMarkerStart(composer, -290085088, "CC(remember):BackHandler.kt#9igjgp");
        boolean zChangedInstance2 = composer.changedInstance(onBackPressedDispatcher) | composer.changedInstance(lifecycleOwner) | composer.changedInstance(backHandlerKt$addBackHandler$backCallback$1$1);
        Object objRememberedValue3 = composer.rememberedValue();
        if (zChangedInstance2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue3 = new Function1() { // from class: com.cccis.cccone.views.diagnostic.liveScan.BackHandlerKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BackHandlerKt.addBackHandler$lambda$4$0(onBackPressedDispatcher, lifecycleOwner, backHandlerKt$addBackHandler$backCallback$1$1, (DisposableEffectScope) obj);
                }
            };
            composer.updateRememberedValue(objRememberedValue3);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        EffectsKt.DisposableEffect(lifecycleOwner, onBackPressedDispatcher, (Function1) objRememberedValue3, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return backHandlerKt$addBackHandler$backCallback$1$1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addBackHandler$lambda$2$0(BackHandlerKt$addBackHandler$backCallback$1$1 backHandlerKt$addBackHandler$backCallback$1$1, boolean z) {
        backHandlerKt$addBackHandler$backCallback$1$1.setEnabled(z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult addBackHandler$lambda$4$0(OnBackPressedDispatcher onBackPressedDispatcher, LifecycleOwner lifecycleOwner, final BackHandlerKt$addBackHandler$backCallback$1$1 backHandlerKt$addBackHandler$backCallback$1$1, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        onBackPressedDispatcher.addCallback(lifecycleOwner, backHandlerKt$addBackHandler$backCallback$1$1);
        return new DisposableEffectResult() { // from class: com.cccis.cccone.views.diagnostic.liveScan.BackHandlerKt$addBackHandler$lambda$4$0$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                remove();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function0<Unit> addBackHandler$lambda$0(State<? extends Function0<Unit>> state) {
        return state.getValue();
    }
}
