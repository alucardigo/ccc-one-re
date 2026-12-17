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
import androidx.compose.ui.draw.RotateKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import com.cccis.cccone.app.camera.fusionai.dataDetectors.PaddleTextPredictor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: CircularArrow.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\r\u0010\n\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u000b\u001a\r\u0010\f\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u000b\u001a\r\u0010\r\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u000b¨\u0006\u000e²\u0006\n\u0010\u000f\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010\u000f\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010\u0002\u001a\u00020\u0003X\u008a\u008e\u0002"}, d2 = {"CircularArrow", "", "degreesTrim", "", "arrowColor", "Landroidx/compose/ui/graphics/Color;", "modifier", "Landroidx/compose/ui/Modifier;", "CircularArrow-iJQMabo", "(FJLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "Preview_CircularArrow_Static", "(Landroidx/compose/runtime/Composer;I)V", "Preview_CircularArrow_SimpleRotation", "Preview_CircularArrow_Full", "androidApp", "rotationDegrees"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class CircularArrowKt {
    static final Unit CircularArrow_iJQMabo$lambda$1(float f, long j, Modifier modifier, int i, Composer composer, int i2) {
        m11447CircularArrowiJQMabo(f, j, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit Preview_CircularArrow_Full$lambda$9(int i, Composer composer, int i2) {
        Preview_CircularArrow_Full(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit Preview_CircularArrow_SimpleRotation$lambda$5(int i, Composer composer, int i2) {
        Preview_CircularArrow_SimpleRotation(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit Preview_CircularArrow_Static$lambda$1(int i, Composer composer, int i2) {
        Preview_CircularArrow_Static(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: CircularArrow-iJQMabo, reason: not valid java name */
    public static final void m11447CircularArrowiJQMabo(final float f, final long j, final Modifier modifier, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Composer composerStartRestartGroup = composer.startRestartGroup(1749706393);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(CircularArrow)N(degreesTrim,arrowColor:c#ui.graphics.Color,modifier)39@1527L1428,39@1510L1445:CircularArrow.kt#n3wref");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(f) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(j) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 256 : 128;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1749706393, i2, -1, "com.cccis.cccone.views.workFile.areas.totalLoss.loading.CircularArrow (CircularArrow.kt:37)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2135635597, "CC(remember):CircularArrow.kt#9igjgp");
            boolean z = ((i2 & 14) == 4) | ((i2 & 112) == 32);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.loading.CircularArrowKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CircularArrowKt.CircularArrow_iJQMabo$lambda$0$0(f, j, (DrawScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CanvasKt.Canvas(modifier, (Function1) objRememberedValue, composerStartRestartGroup, (i2 >> 6) & 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.loading.CircularArrowKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CircularArrowKt.CircularArrow_iJQMabo$lambda$1(f, j, modifier, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CircularArrow_iJQMabo$lambda$0$0(float f, long j, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float fIntBitsToFloat = Float.intBitsToFloat((int) (Canvas.mo7161getSizeNHjbRc() >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (Canvas.mo7161getSizeNHjbRc() & 4294967295L));
        float f2 = fIntBitsToFloat / 2.0f;
        float f3 = Canvas.mo1631toPx0680j_4(Dp.m9424constructorimpl(20.0f));
        float f4 = 0.0f + f;
        Path Path = AndroidPath_androidKt.Path();
        Path.addArc(new Rect(0.0f, 0.0f, fIntBitsToFloat, fIntBitsToFloat2), f4, 270.0f - f4);
        float f5 = f2 - f3;
        double d = f5;
        double d2 = f3;
        double dAtan2 = (float) Math.atan2(0.0d, f5 - f2);
        double d3 = dAtan2 - 1.5707963267948966d;
        double dCos = d - (Math.cos(d3) * d2);
        double dSin = 0.0d - (Math.sin(d3) * d2);
        double d4 = dAtan2 + 1.5707963267948966d;
        double dCos2 = d - (Math.cos(d4) * d2);
        double dSin2 = 0.0d - (d2 * Math.sin(d4));
        Path.moveTo(f2, 0.0f);
        Path.lineTo((float) dCos, (float) dSin);
        Path.moveTo(f2, 0.0f);
        Path.lineTo((float) dCos2, (float) dSin2);
        DrawScope.m7151drawPathLG529CI$default(Canvas, Path, j, 0.0f, new Stroke(Canvas.mo1631toPx0680j_4(Dp.m9424constructorimpl(5.0f)), 0.0f, StrokeCap.INSTANCE.m6962getRoundKaPHkGw(), 0, null, 26, null), null, 0, 52, null);
        return Unit.INSTANCE;
    }

    private static final void Preview_CircularArrow_Static(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-594788299);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(Preview_CircularArrow_Static)98@3121L314:CircularArrow.kt#n3wref");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-594788299, i, -1, "com.cccis.cccone.views.workFile.areas.totalLoss.loading.Preview_CircularArrow_Static (CircularArrow.kt:97)");
            }
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
            Modifier modifierM1455backgroundbw27NRU$default = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(360.0f)), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 391626242, "C101@3299L130:CircularArrow.kt#n3wref");
            m11447CircularArrowiJQMabo(0.0f, Color.INSTANCE.m6614getBlue0d7_KjU(), SizeKt.m2092sizeVpY3zN4(BackgroundKt.m1455backgroundbw27NRU$default(Modifier.INSTANCE, Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null), Dp.m9424constructorimpl(200.0f), Dp.m9424constructorimpl(200.0f)), composerStartRestartGroup, PaddleTextPredictor.VOCAB_SIZE);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.loading.CircularArrowKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CircularArrowKt.Preview_CircularArrow_Static$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void Preview_CircularArrow_SimpleRotation(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1883089641);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(Preview_CircularArrow_SimpleRotation)112@3540L36,114@3582L339,124@3970L343,124@3927L386:CircularArrow.kt#n3wref");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1883089641, i, -1, "com.cccis.cccone.views.workFile.areas.totalLoss.loading.Preview_CircularArrow_SimpleRotation (CircularArrow.kt:111)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1467911045, "CC(remember):CircularArrow.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableFloatState mutableFloatState = (MutableFloatState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
            Modifier modifierM1455backgroundbw27NRU$default = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(360.0f)), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724355303, "C117@3760L155:CircularArrow.kt#n3wref");
            m11447CircularArrowiJQMabo(90.0f, Color.INSTANCE.m6614getBlue0d7_KjU(), RotateKt.rotate(SizeKt.m2092sizeVpY3zN4(BackgroundKt.m1455backgroundbw27NRU$default(Modifier.INSTANCE, Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null), Dp.m9424constructorimpl(200.0f), Dp.m9424constructorimpl(200.0f)), Preview_CircularArrow_SimpleRotation$lambda$1(mutableFloatState)), composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CircularArrowType circularArrowType = CircularArrowType.Rotation;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1467896978, "CC(remember):CircularArrow.kt#9igjgp");
            CircularArrowKt$Preview_CircularArrow_SimpleRotation$2$1 circularArrowKt$Preview_CircularArrow_SimpleRotation$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (circularArrowKt$Preview_CircularArrow_SimpleRotation$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                circularArrowKt$Preview_CircularArrow_SimpleRotation$2$1RememberedValue = new CircularArrowKt$Preview_CircularArrow_SimpleRotation$2$1(mutableFloatState, null);
                composerStartRestartGroup.updateRememberedValue(circularArrowKt$Preview_CircularArrow_SimpleRotation$2$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(circularArrowType, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) circularArrowKt$Preview_CircularArrow_SimpleRotation$2$1RememberedValue, composerStartRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.loading.CircularArrowKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CircularArrowKt.Preview_CircularArrow_SimpleRotation$lambda$5(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final float Preview_CircularArrow_SimpleRotation$lambda$1(MutableFloatState mutableFloatState) {
        return mutableFloatState.getFloatValue();
    }

    private static final void Preview_CircularArrow_Full(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(2024603606);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(Preview_CircularArrow_Full)140@4408L36,141@4468L38,143@4512L347,153@4908L343,153@4865L386,165@5296L339,165@5257L378:CircularArrow.kt#n3wref");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2024603606, i, -1, "com.cccis.cccone.views.workFile.areas.totalLoss.loading.Preview_CircularArrow_Full (CircularArrow.kt:139)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 23882298, "CC(remember):CircularArrow.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableFloatState mutableFloatState = (MutableFloatState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 23884220, "CC(remember):CircularArrow.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = PrimitiveSnapshotStateKt.mutableFloatStateOf(180.0f);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            MutableFloatState mutableFloatState2 = (MutableFloatState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
            Modifier modifierM1455backgroundbw27NRU$default = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(360.0f)), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -199600064, "C146@4690L163:CircularArrow.kt#n3wref");
            m11447CircularArrowiJQMabo(Preview_CircularArrow_Full$lambda$4(mutableFloatState2), Color.INSTANCE.m6614getBlue0d7_KjU(), RotateKt.rotate(SizeKt.m2092sizeVpY3zN4(BackgroundKt.m1455backgroundbw27NRU$default(Modifier.INSTANCE, Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null), Dp.m9424constructorimpl(200.0f), Dp.m9424constructorimpl(200.0f)), Preview_CircularArrow_Full$lambda$1(mutableFloatState)), composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CircularArrowType circularArrowType = CircularArrowType.Rotation;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 23898605, "CC(remember):CircularArrow.kt#9igjgp");
            CircularArrowKt$Preview_CircularArrow_Full$2$1 circularArrowKt$Preview_CircularArrow_Full$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (circularArrowKt$Preview_CircularArrow_Full$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                circularArrowKt$Preview_CircularArrow_Full$2$1RememberedValue = new CircularArrowKt$Preview_CircularArrow_Full$2$1(mutableFloatState, null);
                composerStartRestartGroup.updateRememberedValue(circularArrowKt$Preview_CircularArrow_Full$2$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(circularArrowType, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) circularArrowKt$Preview_CircularArrow_Full$2$1RememberedValue, composerStartRestartGroup, 6);
            CircularArrowType circularArrowType2 = CircularArrowType.Trim;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 23911017, "CC(remember):CircularArrow.kt#9igjgp");
            CircularArrowKt$Preview_CircularArrow_Full$3$1 circularArrowKt$Preview_CircularArrow_Full$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (circularArrowKt$Preview_CircularArrow_Full$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                circularArrowKt$Preview_CircularArrow_Full$3$1RememberedValue = new CircularArrowKt$Preview_CircularArrow_Full$3$1(mutableFloatState2, null);
                composerStartRestartGroup.updateRememberedValue(circularArrowKt$Preview_CircularArrow_Full$3$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(circularArrowType2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) circularArrowKt$Preview_CircularArrow_Full$3$1RememberedValue, composerStartRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.totalLoss.loading.CircularArrowKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CircularArrowKt.Preview_CircularArrow_Full$lambda$9(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final float Preview_CircularArrow_Full$lambda$1(MutableFloatState mutableFloatState) {
        return mutableFloatState.getFloatValue();
    }

    private static final float Preview_CircularArrow_Full$lambda$4(MutableFloatState mutableFloatState) {
        return mutableFloatState.getFloatValue();
    }
}
