package com.cccis.cccone.views.workFile.areas.totalLoss.loading;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.PathEffect;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: CircleAnimation.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a1\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007¢\u0006\u0004\b\t\u0010\n\u001a\r\u0010\u000b\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\f\u001a\r\u0010\r\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\f\u001a\r\u0010\u000e\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\f¨\u0006\u000f²\u0006\n\u0010\u0004\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010\u0002\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010\u0004\u001a\u00020\u0003X\u008a\u008e\u0002"}, d2 = {"CircleAnimation", "", "startAngleDegrees", "", "sweepAngleDegrees", "dotsColor", "Landroidx/compose/ui/graphics/Color;", "modifier", "Landroidx/compose/ui/Modifier;", "CircleAnimation-cf5BqRc", "(FFJLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Preview_CircleAnimation_Static", "(Landroidx/compose/runtime/Composer;I)V", "Preview_CircleAnimation_Sweep", "Preview_CircleAnimation_Full", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class CircleAnimationKt {
    static final Unit CircleAnimation_cf5BqRc$lambda$1(float f, float f2, long j, Modifier modifier, int i, int i2, Composer composer, int i3) {
        m11446CircleAnimationcf5BqRc(f, f2, j, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit Preview_CircleAnimation_Full$lambda$9(int i, Composer composer, int i2) {
        Preview_CircleAnimation_Full(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit Preview_CircleAnimation_Static$lambda$1(int i, Composer composer, int i2) {
        Preview_CircleAnimation_Static(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit Preview_CircleAnimation_Sweep$lambda$5(int i, Composer composer, int i2) {
        Preview_CircleAnimation_Sweep(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x005e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0064  */
    /* JADX WARN: Code duplicated, block: B:33:0x0067  */
    /* JADX WARN: Code duplicated, block: B:37:0x0073  */
    /* JADX WARN: Code duplicated, block: B:38:0x0076  */
    /* JADX WARN: Code duplicated, block: B:41:0x007f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0081  */
    /* JADX WARN: Code duplicated, block: B:45:0x008d  */
    /* JADX WARN: Code duplicated, block: B:48:0x009f  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:53:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:64:0x00db  */
    /* JADX WARN: Code duplicated, block: B:65:0x00df  */
    /* JADX WARN: Code duplicated, block: B:68:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:70:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: CircleAnimation-cf5BqRc, reason: not valid java name */
    public static final void m11446CircleAnimationcf5BqRc(final float f, final float f2, long j, final Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        final long jM6624getWhite0d7_KjU;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        boolean z2;
        boolean z3;
        boolean z4;
        Object objRememberedValue;
        int i4;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Composer composerStartRestartGroup = composer.startRestartGroup(1905618793);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(CircleAnimation)N(startAngleDegrees,sweepAngleDegrees,dotsColor:c#ui.graphics.Color,modifier)35@1591L631,34@1546L682:CircleAnimation.kt#n3wref");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(f) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(f2) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 == 0) {
            if ((i & 384) == 0) {
                jM6624getWhite0d7_KjU = j;
                i3 |= composerStartRestartGroup.changed(jM6624getWhite0d7_KjU) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                if (composerStartRestartGroup.changed(modifier)) {
                    i4 = 2048;
                } else {
                    i4 = 1024;
                }
                i3 |= i4;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                composerStartRestartGroup.skipToGroupEnd();
            } else {
                if (i5 != 0) {
                    jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1905618793, i3, -1, "com.cccis.cccone.views.workFile.areas.totalLoss.loading.CircleAnimation (CircleAnimation.kt:33)");
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1643598208, "CC(remember):CircleAnimation.kt#9igjgp");
                if ((i3 & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if ((i3 & 112) == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = z2 | z3 | ((i3 & 896) == 256);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z4 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.loading.CircleAnimationKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CircleAnimationKt.CircleAnimation_cf5BqRc$lambda$0$0(jM6624getWhite0d7_KjU, f, f2, (DrawScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                CanvasKt.Canvas(modifier, (Function1) objRememberedValue, composerStartRestartGroup, (i3 >> 9) & 14);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final long j2 = jM6624getWhite0d7_KjU;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.loading.CircleAnimationKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CircleAnimationKt.CircleAnimation_cf5BqRc$lambda$1(f, f2, j2, modifier, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        jM6624getWhite0d7_KjU = j;
        if ((i & 3072) == 0) {
            if (composerStartRestartGroup.changed(modifier)) {
                i4 = 2048;
            } else {
                i4 = 1024;
            }
            i3 |= i4;
        }
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (i5 != 0) {
                jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1905618793, i3, -1, "com.cccis.cccone.views.workFile.areas.totalLoss.loading.CircleAnimation (CircleAnimation.kt:33)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1643598208, "CC(remember):CircleAnimation.kt#9igjgp");
            if ((i3 & 14) == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            if ((i3 & 112) == 32) {
                z3 = true;
            } else {
                z3 = false;
            }
            z4 = z2 | z3 | ((i3 & 896) == 256);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!z4) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.loading.CircleAnimationKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CircleAnimationKt.CircleAnimation_cf5BqRc$lambda$0$0(jM6624getWhite0d7_KjU, f, f2, (DrawScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.loading.CircleAnimationKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CircleAnimationKt.CircleAnimation_cf5BqRc$lambda$0$0(jM6624getWhite0d7_KjU, f, f2, (DrawScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CanvasKt.Canvas(modifier, (Function1) objRememberedValue, composerStartRestartGroup, (i3 >> 9) & 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final long j3 = jM6624getWhite0d7_KjU;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.loading.CircleAnimationKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CircleAnimationKt.CircleAnimation_cf5BqRc$lambda$1(f, f2, j3, modifier, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CircleAnimation_cf5BqRc$lambda$0$0(long j, float f, float f2, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        Path Path = AndroidPath_androidKt.Path();
        Path.addArc(new Rect(0.0f, 0.0f, Float.intBitsToFloat((int) (Canvas.mo7161getSizeNHjbRc() >> 32)), Float.intBitsToFloat((int) (Canvas.mo7161getSizeNHjbRc() & 4294967295L))), f, f2);
        DrawScope.m7151drawPathLG529CI$default(Canvas, Path, j, 0.0f, new Stroke(Canvas.mo1631toPx0680j_4(Dp.m9424constructorimpl(5.0f)), 0.0f, StrokeCap.INSTANCE.m6962getRoundKaPHkGw(), 0, PathEffect.Companion.dashPathEffect$default(PathEffect.INSTANCE, new float[]{1.0f, 64.0f}, 0.0f, 2, null), 10, null), null, 0, 52, null);
        return Unit.INSTANCE;
    }

    private static final void Preview_CircleAnimation_Static(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(2037382689);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(Preview_CircleAnimation_Static)64@2428L262:CircleAnimation.kt#n3wref");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2037382689, i, -1, "com.cccis.cccone.views.workFile.areas.totalLoss.loading.Preview_CircleAnimation_Static (CircleAnimation.kt:63)");
            }
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
            Modifier modifierM1455backgroundbw27NRU$default = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(360.0f)), ColorKt.getPrimaryBlue(), null, 2, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(center, centerHorizontally, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1455backgroundbw27NRU$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM5689constructorimpl = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1482214519, "C66@2605L79:CircleAnimation.kt#n3wref");
            m11446CircleAnimationcf5BqRc(270.0f, 90.0f, Color.INSTANCE.m6624getWhite0d7_KjU(), SizeKt.m2076height3ABfNKs(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(200.0f)), Dp.m9424constructorimpl(200.0f)), composerStartRestartGroup, 3510, 0);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.loading.CircleAnimationKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CircleAnimationKt.Preview_CircleAnimation_Static$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void Preview_CircleAnimation_Sweep(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1625695615);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(Preview_CircleAnimation_Sweep)73@2790L36,75@2832L274,81@3159L345,81@3112L392:CircleAnimation.kt#n3wref");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1625695615, i, -1, "com.cccis.cccone.views.workFile.areas.totalLoss.loading.Preview_CircleAnimation_Sweep (CircleAnimation.kt:72)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1074607549, "CC(remember):CircleAnimation.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableFloatState mutableFloatState = (MutableFloatState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
            Modifier modifierM1455backgroundbw27NRU$default = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(360.0f)), ColorKt.getPrimaryBlue(), null, 2, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(center, centerHorizontally, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1455backgroundbw27NRU$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM5689constructorimpl = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -914492428, "C78@3010L90:CircleAnimation.kt#n3wref");
            m11446CircleAnimationcf5BqRc(0.0f, Preview_CircleAnimation_Sweep$lambda$1(mutableFloatState), Color.INSTANCE.m6624getWhite0d7_KjU(), SizeKt.m2076height3ABfNKs(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(200.0f)), Dp.m9424constructorimpl(200.0f)), composerStartRestartGroup, 3462, 0);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CircleAnimationType circleAnimationType = CircleAnimationType.SweepAngle;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1074595432, "CC(remember):CircleAnimation.kt#9igjgp");
            CircleAnimationKt$Preview_CircleAnimation_Sweep$2$1 circleAnimationKt$Preview_CircleAnimation_Sweep$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (circleAnimationKt$Preview_CircleAnimation_Sweep$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                circleAnimationKt$Preview_CircleAnimation_Sweep$2$1RememberedValue = new CircleAnimationKt$Preview_CircleAnimation_Sweep$2$1(mutableFloatState, null);
                composerStartRestartGroup.updateRememberedValue(circleAnimationKt$Preview_CircleAnimation_Sweep$2$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(circleAnimationType, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) circleAnimationKt$Preview_CircleAnimation_Sweep$2$1RememberedValue, composerStartRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.loading.CircleAnimationKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CircleAnimationKt.Preview_CircleAnimation_Sweep$lambda$5(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final float Preview_CircleAnimation_Sweep$lambda$1(MutableFloatState mutableFloatState) {
        return mutableFloatState.getFloatValue();
    }

    private static final void Preview_CircleAnimation_Full(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1534302462);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(Preview_CircleAnimation_Full)97@3603L36,98@3669L36,100@3711L289,106@4053L345,106@4006L392,118@4451L345,118@4404L392:CircleAnimation.kt#n3wref");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1534302462, i, -1, "com.cccis.cccone.views.workFile.areas.totalLoss.loading.Preview_CircleAnimation_Full (CircleAnimation.kt:96)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1290881306, "CC(remember):CircleAnimation.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableFloatState mutableFloatState = (MutableFloatState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1290879194, "CC(remember):CircleAnimation.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            MutableFloatState mutableFloatState2 = (MutableFloatState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
            Modifier modifierM1455backgroundbw27NRU$default = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(360.0f)), ColorKt.getPrimaryBlue(), null, 2, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(center, centerHorizontally, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1455backgroundbw27NRU$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM5689constructorimpl = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1564483698, "C103@3889L105:CircleAnimation.kt#n3wref");
            m11446CircleAnimationcf5BqRc(Preview_CircleAnimation_Full$lambda$1(mutableFloatState), Preview_CircleAnimation_Full$lambda$4(mutableFloatState2), Color.INSTANCE.m6624getWhite0d7_KjU(), SizeKt.m2076height3ABfNKs(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(200.0f)), Dp.m9424constructorimpl(200.0f)), composerStartRestartGroup, 3456, 0);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CircleAnimationType circleAnimationType = CircleAnimationType.StartAngle;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1290866597, "CC(remember):CircleAnimation.kt#9igjgp");
            CircleAnimationKt$Preview_CircleAnimation_Full$2$1 circleAnimationKt$Preview_CircleAnimation_Full$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (circleAnimationKt$Preview_CircleAnimation_Full$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                circleAnimationKt$Preview_CircleAnimation_Full$2$1RememberedValue = new CircleAnimationKt$Preview_CircleAnimation_Full$2$1(mutableFloatState, null);
                composerStartRestartGroup.updateRememberedValue(circleAnimationKt$Preview_CircleAnimation_Full$2$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(circleAnimationType, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) circleAnimationKt$Preview_CircleAnimation_Full$2$1RememberedValue, composerStartRestartGroup, 6);
            CircleAnimationType circleAnimationType2 = CircleAnimationType.SweepAngle;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1290853861, "CC(remember):CircleAnimation.kt#9igjgp");
            CircleAnimationKt$Preview_CircleAnimation_Full$3$1 circleAnimationKt$Preview_CircleAnimation_Full$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (circleAnimationKt$Preview_CircleAnimation_Full$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                circleAnimationKt$Preview_CircleAnimation_Full$3$1RememberedValue = new CircleAnimationKt$Preview_CircleAnimation_Full$3$1(mutableFloatState2, null);
                composerStartRestartGroup.updateRememberedValue(circleAnimationKt$Preview_CircleAnimation_Full$3$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(circleAnimationType2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) circleAnimationKt$Preview_CircleAnimation_Full$3$1RememberedValue, composerStartRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.loading.CircleAnimationKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CircleAnimationKt.Preview_CircleAnimation_Full$lambda$9(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final float Preview_CircleAnimation_Full$lambda$1(MutableFloatState mutableFloatState) {
        return mutableFloatState.getFloatValue();
    }

    private static final float Preview_CircleAnimation_Full$lambda$4(MutableFloatState mutableFloatState) {
        return mutableFloatState.getFloatValue();
    }
}
