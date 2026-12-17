package com.cccis.cccone.app.ui.compose.component;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.gestures.snapping.LazyListSnapLayoutInfoProviderKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.profileinstaller.ProfileVerifier;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.google.logging.type.LogSeverity;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: WheelPicker.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000Z\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u009d\u0001\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00010\r21\u0010\u0011\u001a-\u0012\u0004\u0012\u00020\u0013\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00010\u0012¢\u0006\u0002\b\u0014¢\u0006\u0002\b\u0015H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001aW\u0010\u0018\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\rH\u0001¢\u0006\u0004\b\u001f\u0010 \u001a\u0016\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u0005¨\u0006%²\u0006%\u0010&\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00010\rX\u008a\u0084\u0002²\u0006\n\u0010#\u001a\u00020\u0005X\u008a\u008e\u0002"}, d2 = {"VerticalWheelPicker", "", "modifier", "Landroidx/compose/ui/Modifier;", "count", "", RemoteConfigConstants.ResponseFieldKey.STATE, "Landroidx/compose/foundation/lazy/LazyListState;", "itemHeight", "Landroidx/compose/ui/unit/Dp;", "visibleItemCount", "selectedIndex", "onScrollFinish", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", FirebaseAnalytics.Param.INDEX, "content", "Lkotlin/Function2;", "Landroidx/compose/foundation/layout/BoxScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "VerticalWheelPicker-aA_HZ9I", "(Landroidx/compose/ui/Modifier;ILandroidx/compose/foundation/lazy/LazyListState;FILjava/lang/Integer;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;II)V", "NumberPicker", "range", "Lkotlin/ranges/IntRange;", "currentNumber", "pickerContentAlignment", "Landroidx/compose/ui/Alignment;", "onCurrentNumberChange", "NumberPicker--b7W0Lw", "(Landroidx/compose/ui/Modifier;Lkotlin/ranges/IntRange;IFLandroidx/compose/ui/Alignment;Landroidx/compose/foundation/lazy/LazyListState;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "getNumberPickerTextStyle5", "Landroidx/compose/ui/text/TextStyle;", "currentIndex", "itemIndex", "androidApp", "currentOnScrollFinish"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class WheelPickerKt {
    static final Unit NumberPicker__b7W0Lw$lambda$5(Modifier modifier, IntRange intRange, int i, float f, Alignment alignment, LazyListState lazyListState, Function1 function1, int i2, int i3, Composer composer, int i4) {
        m10716NumberPickerb7W0Lw(modifier, intRange, i, f, alignment, lazyListState, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    static final Unit VerticalWheelPicker_aA_HZ9I$lambda$4(Modifier modifier, int i, LazyListState lazyListState, float f, int i2, Integer num, Function1 function1, Function4 function4, int i3, int i4, Composer composer, int i5) {
        m10717VerticalWheelPickeraA_HZ9I(modifier, i, lazyListState, f, i2, num, function1, function4, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x014f  */
    /* JADX WARN: Code duplicated, block: B:112:0x0197  */
    /* JADX WARN: Code duplicated, block: B:126:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:129:0x0221  */
    /* JADX WARN: Code duplicated, block: B:130:0x0223  */
    /* JADX WARN: Code duplicated, block: B:133:0x022a  */
    /* JADX WARN: Code duplicated, block: B:134:0x022c  */
    /* JADX WARN: Code duplicated, block: B:138:0x0236  */
    /* JADX WARN: Code duplicated, block: B:143:0x0246  */
    /* JADX WARN: Code duplicated, block: B:146:0x0271  */
    /* JADX WARN: Code duplicated, block: B:96:0x012b  */
    /* JADX WARN: Code duplicated, block: B:99:0x0140  */
    /* JADX INFO: renamed from: VerticalWheelPicker-aA_HZ9I, reason: not valid java name */
    public static final void m10717VerticalWheelPickeraA_HZ9I(Modifier modifier, final int i, LazyListState lazyListState, final float f, final int i2, Integer num, final Function1<? super Integer, Unit> onScrollFinish, final Function4<? super BoxScope, ? super Integer, ? super Composer, ? super Integer, Unit> content, Composer composer, final int i3, final int i4) {
        Modifier modifier2;
        int i5;
        LazyListState lazyListState2;
        Integer num2;
        Composer composer2;
        final Modifier modifier3;
        final LazyListState lazyListState3;
        final Integer num3;
        LazyListState lazyListStateRememberLazyListState;
        Modifier modifier4;
        int i6;
        LazyListState lazyListState4;
        Integer num4;
        State stateRememberUpdatedState;
        int iIntValue;
        boolean zChanged;
        WheelPickerKt$VerticalWheelPicker$1$1$1 wheelPickerKt$VerticalWheelPicker$1$1$1RememberedValue;
        boolean z;
        boolean zChanged2;
        WheelPickerKt$VerticalWheelPicker$2$1 wheelPickerKt$VerticalWheelPicker$2$1RememberedValue;
        boolean z2;
        boolean z3;
        boolean z4;
        Object objRememberedValue;
        Intrinsics.checkNotNullParameter(onScrollFinish, "onScrollFinish");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(-790606558);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(VerticalWheelPicker)N(modifier,count,state,itemHeight:c#ui.unit.Dp,visibleItemCount,selectedIndex,onScrollFinish,content)36@1386L36,44@1571L225,44@1549L247,55@2016L48,56@2071L278,51@1802L547:WheelPicker.kt#odpykx");
        int i7 = i4 & 1;
        if (i7 != 0) {
            i5 = i3 | 6;
            modifier2 = modifier;
        } else if ((i3 & 6) == 0) {
            modifier2 = modifier;
            i5 = (composerStartRestartGroup.changed(modifier2) ? 4 : 2) | i3;
        } else {
            modifier2 = modifier;
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= composerStartRestartGroup.changed(i) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            if ((i4 & 4) == 0) {
                lazyListState2 = lazyListState;
                int i8 = composerStartRestartGroup.changed(lazyListState2) ? 256 : 128;
                i5 |= i8;
            } else {
                lazyListState2 = lazyListState;
            }
            i5 |= i8;
        } else {
            lazyListState2 = lazyListState;
        }
        if ((i3 & 3072) == 0) {
            i5 |= composerStartRestartGroup.changed(f) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i5 |= composerStartRestartGroup.changed(i2) ? 16384 : 8192;
        }
        int i9 = i4 & 32;
        if (i9 != 0) {
            i5 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            num2 = num;
        } else {
            num2 = num;
            if ((i3 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                i5 |= composerStartRestartGroup.changed(num2) ? 131072 : 65536;
            }
        }
        if ((i3 & 1572864) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(onScrollFinish) ? 1048576 : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(content) ? 8388608 : 4194304;
        }
        if (composerStartRestartGroup.shouldExecute((i5 & 4793491) != 4793490, i5 & 1)) {
            composerStartRestartGroup.startDefaults();
            ComposerKt.sourceInformation(composerStartRestartGroup, "29@1148L23");
            if ((i3 & 1) == 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                if (i7 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i4 & 4) != 0) {
                    lazyListStateRememberLazyListState = LazyListStateKt.rememberLazyListState(0, 0, composerStartRestartGroup, 0, 3);
                    i5 &= -897;
                } else {
                    lazyListStateRememberLazyListState = lazyListState2;
                }
                modifier4 = modifier2;
                i6 = i5;
                lazyListState4 = lazyListStateRememberLazyListState;
                if (i9 != 0) {
                    num4 = null;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-790606558, i6, -1, "com.cccis.cccone.app.ui.compose.component.VerticalWheelPicker (WheelPicker.kt:35)");
                }
                stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(onScrollFinish, composerStartRestartGroup, (i6 >> 18) & 14);
                if (num4 == null) {
                    composerStartRestartGroup.startReplaceGroup(641079804);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*39@1488L49,39@1466L71");
                    iIntValue = num4.intValue();
                    Integer numValueOf = Integer.valueOf(iIntValue);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -147566615, "CC(remember):WheelPicker.kt#9igjgp");
                    zChanged = ((((i6 & 896) ^ 384) <= 256 && composerStartRestartGroup.changed(lazyListState4)) || (i6 & 384) == 256) | composerStartRestartGroup.changed(iIntValue);
                    wheelPickerKt$VerticalWheelPicker$1$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged || wheelPickerKt$VerticalWheelPicker$1$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        wheelPickerKt$VerticalWheelPicker$1$1$1RememberedValue = new WheelPickerKt$VerticalWheelPicker$1$1$1(lazyListState4, iIntValue, null);
                        composerStartRestartGroup.updateRememberedValue(wheelPickerKt$VerticalWheelPicker$1$1$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    z = false;
                    EffectsKt.LaunchedEffect(numValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) wheelPickerKt$VerticalWheelPicker$1$1$1RememberedValue, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(641079803);
                    composerStartRestartGroup.endReplaceGroup();
                    z = false;
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 436326211, "CC(remember):WheelPicker.kt#9igjgp");
                zChanged2 = (((((i6 & 896) ^ 384) > 256 || !composerStartRestartGroup.changed(lazyListState4)) && (i6 & 384) != 256) ? z : true) | composerStartRestartGroup.changed(stateRememberUpdatedState);
                wheelPickerKt$VerticalWheelPicker$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged2 || wheelPickerKt$VerticalWheelPicker$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    wheelPickerKt$VerticalWheelPicker$2$1RememberedValue = new WheelPickerKt$VerticalWheelPicker$2$1(lazyListState4, stateRememberUpdatedState, null);
                    composerStartRestartGroup.updateRememberedValue(wheelPickerKt$VerticalWheelPicker$2$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                int i10 = (i6 >> 6) & 14;
                EffectsKt.LaunchedEffect(lazyListState4, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) wheelPickerKt$VerticalWheelPicker$2$1RememberedValue, composerStartRestartGroup, i10);
                Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(modifier4, Dp.m9424constructorimpl(i2 * f));
                Modifier modifier5 = modifier4;
                PaddingValues paddingValuesM2039PaddingValuesYgX7TsA$default = PaddingKt.m2039PaddingValuesYgX7TsA$default(0.0f, Dp.m9424constructorimpl((i2 / 2) * f), 1, null);
                FlingBehavior flingBehaviorRememberSnapFlingBehavior = LazyListSnapLayoutInfoProviderKt.rememberSnapFlingBehavior(lazyListState4, null, composerStartRestartGroup, i10, 2);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 436342264, "CC(remember):WheelPicker.kt#9igjgp");
                if ((i6 & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if ((i6 & 7168) == 2048) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = ((29360128 & i6) == 8388608) | z2 | z3;
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z4 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.WheelPickerKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return WheelPickerKt.VerticalWheelPicker_aA_HZ9I$lambda$3$0(i, f, content, (LazyListScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composer2 = composerStartRestartGroup;
                LazyDslKt.LazyColumn(modifierM2076height3ABfNKs, lazyListState4, paddingValuesM2039PaddingValuesYgX7TsA$default, false, null, null, flingBehaviorRememberSnapFlingBehavior, false, null, (Function1) objRememberedValue, composer2, (i6 >> 3) & 112, 440);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                num3 = num4;
                lazyListState3 = lazyListState4;
                modifier3 = modifier5;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                if ((i4 & 4) != 0) {
                    i5 &= -897;
                }
                modifier4 = modifier2;
                i6 = i5;
                lazyListState4 = lazyListState2;
            }
            num4 = num2;
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-790606558, i6, -1, "com.cccis.cccone.app.ui.compose.component.VerticalWheelPicker (WheelPicker.kt:35)");
            }
            stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(onScrollFinish, composerStartRestartGroup, (i6 >> 18) & 14);
            if (num4 == null) {
                composerStartRestartGroup.startReplaceGroup(641079804);
                ComposerKt.sourceInformation(composerStartRestartGroup, "*39@1488L49,39@1466L71");
                iIntValue = num4.intValue();
                Integer numValueOf2 = Integer.valueOf(iIntValue);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -147566615, "CC(remember):WheelPicker.kt#9igjgp");
                zChanged = ((((i6 & 896) ^ 384) <= 256 && composerStartRestartGroup.changed(lazyListState4)) || (i6 & 384) == 256) | composerStartRestartGroup.changed(iIntValue);
                wheelPickerKt$VerticalWheelPicker$1$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    wheelPickerKt$VerticalWheelPicker$1$1$1RememberedValue = new WheelPickerKt$VerticalWheelPicker$1$1$1(lazyListState4, iIntValue, null);
                    composerStartRestartGroup.updateRememberedValue(wheelPickerKt$VerticalWheelPicker$1$1$1RememberedValue);
                } else {
                    wheelPickerKt$VerticalWheelPicker$1$1$1RememberedValue = new WheelPickerKt$VerticalWheelPicker$1$1$1(lazyListState4, iIntValue, null);
                    composerStartRestartGroup.updateRememberedValue(wheelPickerKt$VerticalWheelPicker$1$1$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                z = false;
                EffectsKt.LaunchedEffect(numValueOf2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) wheelPickerKt$VerticalWheelPicker$1$1$1RememberedValue, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(641079803);
                composerStartRestartGroup.endReplaceGroup();
                z = false;
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 436326211, "CC(remember):WheelPicker.kt#9igjgp");
            zChanged2 = (((((i6 & 896) ^ 384) > 256 || !composerStartRestartGroup.changed(lazyListState4)) && (i6 & 384) != 256) ? z : true) | composerStartRestartGroup.changed(stateRememberUpdatedState);
            wheelPickerKt$VerticalWheelPicker$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChanged2) {
                wheelPickerKt$VerticalWheelPicker$2$1RememberedValue = new WheelPickerKt$VerticalWheelPicker$2$1(lazyListState4, stateRememberUpdatedState, null);
                composerStartRestartGroup.updateRememberedValue(wheelPickerKt$VerticalWheelPicker$2$1RememberedValue);
            } else {
                wheelPickerKt$VerticalWheelPicker$2$1RememberedValue = new WheelPickerKt$VerticalWheelPicker$2$1(lazyListState4, stateRememberUpdatedState, null);
                composerStartRestartGroup.updateRememberedValue(wheelPickerKt$VerticalWheelPicker$2$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            int i11 = (i6 >> 6) & 14;
            EffectsKt.LaunchedEffect(lazyListState4, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) wheelPickerKt$VerticalWheelPicker$2$1RememberedValue, composerStartRestartGroup, i11);
            Modifier modifierM2076height3ABfNKs2 = SizeKt.m2076height3ABfNKs(modifier4, Dp.m9424constructorimpl(i2 * f));
            Modifier modifier6 = modifier4;
            PaddingValues paddingValuesM2039PaddingValuesYgX7TsA$default2 = PaddingKt.m2039PaddingValuesYgX7TsA$default(0.0f, Dp.m9424constructorimpl((i2 / 2) * f), 1, null);
            FlingBehavior flingBehaviorRememberSnapFlingBehavior2 = LazyListSnapLayoutInfoProviderKt.rememberSnapFlingBehavior(lazyListState4, null, composerStartRestartGroup, i11, 2);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 436342264, "CC(remember):WheelPicker.kt#9igjgp");
            if ((i6 & 112) == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            if ((i6 & 7168) == 2048) {
                z3 = true;
            } else {
                z3 = false;
            }
            z4 = ((29360128 & i6) == 8388608) | z2 | z3;
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!z4) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.WheelPickerKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return WheelPickerKt.VerticalWheelPicker_aA_HZ9I$lambda$3$0(i, f, content, (LazyListScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.WheelPickerKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return WheelPickerKt.VerticalWheelPicker_aA_HZ9I$lambda$3$0(i, f, content, (LazyListScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composer2 = composerStartRestartGroup;
            LazyDslKt.LazyColumn(modifierM2076height3ABfNKs2, lazyListState4, paddingValuesM2039PaddingValuesYgX7TsA$default2, false, null, null, flingBehaviorRememberSnapFlingBehavior2, false, null, (Function1) objRememberedValue, composer2, (i6 >> 3) & 112, 440);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            num3 = num4;
            lazyListState3 = lazyListState4;
            modifier3 = modifier6;
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            modifier3 = modifier2;
            lazyListState3 = lazyListState2;
            num3 = num2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.WheelPickerKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WheelPickerKt.VerticalWheelPicker_aA_HZ9I$lambda$4(modifier3, i, lazyListState3, f, i2, num3, onScrollFinish, content, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VerticalWheelPicker_aA_HZ9I$lambda$3$0(int i, final float f, final Function4 function4, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.items$default(LazyColumn, i, new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.WheelPickerKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(((Integer) obj).intValue());
            }
        }, null, ComposableLambdaKt.composableLambdaInstance(-182683196, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.WheelPickerKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return WheelPickerKt.VerticalWheelPicker_aA_HZ9I$lambda$3$0$1(f, function4, (LazyItemScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
            }
        }), 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VerticalWheelPicker_aA_HZ9I$lambda$3$0$1(float f, Function4 function4, LazyItemScope items, int i, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(items, "$this$items");
        ComposerKt.sourceInformation(composer, "CN(index)58@2139L194:WheelPicker.kt#odpykx");
        if ((i2 & 48) == 0) {
            i2 |= composer.changed(i) ? 32 : 16;
        }
        if (!composer.shouldExecute((i2 & 145) != 144, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-182683196, i2, -1, "com.cccis.cccone.app.ui.compose.component.VerticalWheelPicker.<anonymous>.<anonymous>.<anonymous> (WheelPicker.kt:58)");
            }
            Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, f);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM2076height3ABfNKs);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer composerM5689constructorimpl = Updater.m5689constructorimpl(composer);
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 2048834999, "C63@2305L14:WheelPicker.kt#odpykx");
            function4.invoke(boxScopeInstance, Integer.valueOf(i), composer, Integer.valueOf((i2 & 112) | 6));
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:81:0x0109  */
    /* JADX INFO: renamed from: NumberPicker--b7W0Lw, reason: not valid java name */
    public static final void m10716NumberPickerb7W0Lw(Modifier modifier, final IntRange range, final int i, final float f, final Alignment pickerContentAlignment, LazyListState lazyListState, final Function1<? super Integer, Unit> onCurrentNumberChange, Composer composer, final int i2, final int i3) {
        Modifier modifier2;
        int i4;
        LazyListState lazyListState2;
        final Modifier modifier3;
        final LazyListState lazyListState3;
        Modifier modifier4;
        int i5;
        LazyListState lazyListStateRememberLazyListState;
        Intrinsics.checkNotNullParameter(range, "range");
        Intrinsics.checkNotNullParameter(pickerContentAlignment, "pickerContentAlignment");
        Intrinsics.checkNotNullParameter(onCurrentNumberChange, "onCurrentNumberChange");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1212933486);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(NumberPicker)N(modifier,range,currentNumber,itemHeight:c#ui.unit.Dp,pickerContentAlignment,state,onCurrentNumberChange)83@2800L24,84@2849L42,93@3117L113,97@3250L703,86@2897L1062:WheelPicker.kt#odpykx");
        int i6 = i3 & 1;
        if (i6 != 0) {
            i4 = i2 | 6;
            modifier2 = modifier;
        } else if ((i2 & 6) == 0) {
            modifier2 = modifier;
            i4 = (composerStartRestartGroup.changed(modifier2) ? 4 : 2) | i2;
        } else {
            modifier2 = modifier;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(range) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= composerStartRestartGroup.changed(i) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= composerStartRestartGroup.changed(f) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= composerStartRestartGroup.changed(pickerContentAlignment) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            if ((i3 & 32) == 0) {
                lazyListState2 = lazyListState;
                int i7 = composerStartRestartGroup.changed(lazyListState2) ? 131072 : 65536;
                i4 |= i7;
            } else {
                lazyListState2 = lazyListState;
            }
            i4 |= i7;
        } else {
            lazyListState2 = lazyListState;
        }
        if ((1572864 & i2) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(onCurrentNumberChange) ? 1048576 : 524288;
        }
        if (composerStartRestartGroup.shouldExecute((599187 & i4) != 599186, i4 & 1)) {
            composerStartRestartGroup.startDefaults();
            ComposerKt.sourceInformation(composerStartRestartGroup, "76@2558L23");
            if ((i2 & 1) == 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                if (i6 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i3 & 32) != 0) {
                    modifier4 = modifier2;
                    i5 = i4 & (-458753);
                    lazyListStateRememberLazyListState = LazyListStateKt.rememberLazyListState(0, 0, composerStartRestartGroup, 0, 3);
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1212933486, i5, -1, "com.cccis.cccone.app.ui.compose.component.NumberPicker (WheelPicker.kt:78)");
                }
                int first = range.getFirst();
                if (i <= range.getLast() || first > i) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                final List list = CollectionsKt.toList(range);
                int iIndexOf = list.indexOf(Integer.valueOf(i));
                final int size = list.size();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                final CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1692927588, "CC(remember):WheelPicker.kt#9igjgp");
                Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotIntStateKt.mutableIntStateOf(iIndexOf);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                final MutableIntState mutableIntState = (MutableIntState) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Integer numValueOf = Integer.valueOf(iIndexOf);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1692918941, "CC(remember):WheelPicker.kt#9igjgp");
                boolean zChangedInstance = ((3670016 & i5) == 1048576) | composerStartRestartGroup.changedInstance(list) | composerStartRestartGroup.changed(size);
                Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.WheelPickerKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return WheelPickerKt.NumberPicker__b7W0Lw$lambda$3$0(onCurrentNumberChange, list, size, mutableIntState, ((Integer) obj).intValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final LazyListState lazyListState4 = lazyListStateRememberLazyListState;
                Modifier modifier5 = modifier4;
                m10717VerticalWheelPickeraA_HZ9I(modifier5, size, lazyListState4, f, 5, numValueOf, (Function1) objRememberedValue3, ComposableLambdaKt.rememberComposableLambda(-87208255, true, new Function4() { // from class: com.cccis.cccone.app.ui.compose.component.WheelPickerKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function4
                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                        return WheelPickerKt.NumberPicker__b7W0Lw$lambda$4(list, size, coroutineScope, lazyListState4, pickerContentAlignment, (BoxScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 14) | 12607488 | ((i5 >> 9) & 896) | (i5 & 7168), 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier5;
                lazyListState3 = lazyListState4;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                if ((i3 & 32) != 0) {
                    i4 &= -458753;
                }
            }
            modifier4 = modifier2;
            i5 = i4;
            lazyListStateRememberLazyListState = lazyListState2;
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1212933486, i5, -1, "com.cccis.cccone.app.ui.compose.component.NumberPicker (WheelPicker.kt:78)");
            }
            int first2 = range.getFirst();
            if (i <= range.getLast()) {
            }
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        composerStartRestartGroup.skipToGroupEnd();
        modifier3 = modifier2;
        lazyListState3 = lazyListState2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.WheelPickerKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WheelPickerKt.NumberPicker__b7W0Lw$lambda$5(modifier3, range, i, f, pickerContentAlignment, lazyListState3, onCurrentNumberChange, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NumberPicker__b7W0Lw$lambda$3$0(Function1 function1, List list, int i, MutableIntState mutableIntState, int i2) {
        mutableIntState.setIntValue(i2);
        function1.invoke(list.get(i2 % i));
        return Unit.INSTANCE;
    }

    static final Unit NumberPicker__b7W0Lw$lambda$4(List list, int i, final CoroutineScope coroutineScope, final LazyListState lazyListState, Alignment alignment, BoxScope VerticalWheelPicker, final int i2, Composer composer, int i3) {
        int i4;
        Intrinsics.checkNotNullParameter(VerticalWheelPicker, "$this$VerticalWheelPicker");
        ComposerKt.sourceInformation(composer, "CN(index)103@3475L39,105@3593L53,99@3323L620:WheelPicker.kt#odpykx");
        if ((i3 & 48) == 0) {
            i4 = i3 | (composer.changed(i2) ? 32 : 16);
        } else {
            i4 = i3;
        }
        if (!composer.shouldExecute((i4 & 145) != 144, i4 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-87208255, i4, -1, "com.cccis.cccone.app.ui.compose.component.NumberPicker.<anonymous> (WheelPicker.kt:98)");
            }
            ((Number) list.get(i2 % i)).intValue();
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, 2092220104, "CC(remember):WheelPicker.kt#9igjgp");
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                composer.updateRememberedValue(objRememberedValue);
            }
            MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 2092223894, "CC(remember):WheelPicker.kt#9igjgp");
            boolean zChangedInstance = ((i4 & 112) == 32) | composer.changedInstance(coroutineScope) | composer.changed(lazyListState);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.WheelPickerKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WheelPickerKt.NumberPicker__b7W0Lw$lambda$4$1$0(coroutineScope, lazyListState, i2);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier modifierM1486clickableO2vRcR0$default = ClickableKt.m1486clickableO2vRcR0$default(modifierFillMaxSize$default, mutableInteractionSource, null, false, null, null, (Function0) objRememberedValue2, 28, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(alignment, false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM1486clickableO2vRcR0$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer composerM5689constructorimpl = Updater.m5689constructorimpl(composer);
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1923712877, "C109@3760L169:WheelPicker.kt#odpykx");
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("%2d", Arrays.copyOf(new Object[]{Integer.valueOf(i2)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            TextKt.m3238Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, getNumberPickerTextStyle5(lazyListState.getFirstVisibleItemIndex(), i2), composer, 0, 0, 65534);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NumberPicker__b7W0Lw$lambda$4$1$0(CoroutineScope coroutineScope, LazyListState lazyListState, int i) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new WheelPickerKt$NumberPicker$2$2$1$1(lazyListState, i, null), 3, null);
        return Unit.INSTANCE;
    }

    public static final TextStyle getNumberPickerTextStyle5(int i, int i2) {
        int i3 = i - 2;
        int i4 = i - 1;
        int i5 = i + 1;
        int i6 = i + 2;
        MapsKt.hashMapOf(TuplesKt.to(Integer.valueOf(i3), 16), TuplesKt.to(Integer.valueOf(i4), 20), TuplesKt.to(Integer.valueOf(i), 25), TuplesKt.to(Integer.valueOf(i5), 20), TuplesKt.to(Integer.valueOf(i6), 16));
        Integer numValueOf = Integer.valueOf(i4);
        Integer numValueOf2 = Integer.valueOf(LogSeverity.WARNING_VALUE);
        MapsKt.hashMapOf(TuplesKt.to(Integer.valueOf(i3), 375), TuplesKt.to(numValueOf, numValueOf2), TuplesKt.to(Integer.valueOf(i), 500), TuplesKt.to(Integer.valueOf(i5), numValueOf2), TuplesKt.to(Integer.valueOf(i6), 375));
        MapsKt.hashMapOf(TuplesKt.to(Integer.valueOf(i3), Color.m6577boximpl(ColorKt.getGrey74())), TuplesKt.to(Integer.valueOf(i4), Color.m6577boximpl(ColorKt.getGrey68())), TuplesKt.to(Integer.valueOf(i), Color.m6577boximpl(ColorKt.getPrimaryText())), TuplesKt.to(Integer.valueOf(i5), Color.m6577boximpl(ColorKt.getGrey68())), TuplesKt.to(Integer.valueOf(i6), Color.m6577boximpl(ColorKt.getGrey74())));
        if (i2 > i6 || i2 < i3) {
            return new TextStyle(ColorKt.getPrimaryText(), TextUnitKt.getSp(20), new FontWeight(LogSeverity.WARNING_VALUE), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null);
        }
        return new TextStyle(ColorKt.getPrimaryText(), TextUnitKt.getSp(20), new FontWeight(LogSeverity.WARNING_VALUE), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function1<Integer, Unit> VerticalWheelPicker_aA_HZ9I$lambda$0(State<? extends Function1<? super Integer, Unit>> state) {
        return (Function1) state.getValue();
    }
}
