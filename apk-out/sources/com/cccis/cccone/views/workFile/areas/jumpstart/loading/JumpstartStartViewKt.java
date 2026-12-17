package com.cccis.cccone.views.workFile.areas.jumpstart.loading;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.profileinstaller.ProfileVerifier;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: JumpstartStartView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aa\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\nH\u0007¢\u0006\u0002\u0010\f\u001a\r\u0010\r\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u000e¨\u0006\u000f"}, d2 = {"JumpstartStartView", "", "isJumpStartPermitted", "", "firstName", "", "shouldAnimate", "Lkotlinx/coroutines/flow/StateFlow;", "showTotalLossButton", "launchTotalLossCallback", "Lkotlin/Function0;", "launchJumpStartCallback", "(ZLjava/lang/String;Lkotlinx/coroutines/flow/StateFlow;Lkotlinx/coroutines/flow/StateFlow;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "Preview_JumpstartStartView", "(Landroidx/compose/runtime/Composer;I)V", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class JumpstartStartViewKt {
    static final Unit JumpstartStartView$lambda$3(boolean z, String str, StateFlow stateFlow, StateFlow stateFlow2, Function0 function0, Function0 function1, int i, int i2, Composer composer, int i3) {
        JumpstartStartView(z, str, stateFlow, stateFlow2, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit Preview_JumpstartStartView$lambda$0(int i, Composer composer, int i2) {
        Preview_JumpstartStartView(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:101:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:104:0x0278  */
    /* JADX WARN: Code duplicated, block: B:107:0x0284  */
    /* JADX WARN: Code duplicated, block: B:108:0x0288  */
    /* JADX WARN: Code duplicated, block: B:111:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:112:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:115:0x0387  */
    /* JADX WARN: Code duplicated, block: B:118:0x0396  */
    /* JADX WARN: Code duplicated, block: B:121:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:123:0x043f  */
    /* JADX WARN: Code duplicated, block: B:124:0x0441  */
    /* JADX WARN: Code duplicated, block: B:127:0x0448  */
    /* JADX WARN: Code duplicated, block: B:129:0x0450  */
    /* JADX WARN: Code duplicated, block: B:131:0x047d  */
    /* JADX WARN: Code duplicated, block: B:133:0x0488  */
    /* JADX WARN: Code duplicated, block: B:145:0x0550  */
    /* JADX WARN: Code duplicated, block: B:148:0x0583  */
    /* JADX WARN: Code duplicated, block: B:150:0x058d  */
    /* JADX WARN: Code duplicated, block: B:153:0x059b  */
    /* JADX WARN: Code duplicated, block: B:155:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0059  */
    /* JADX WARN: Code duplicated, block: B:31:0x005c  */
    /* JADX WARN: Code duplicated, block: B:33:0x0060  */
    /* JADX WARN: Code duplicated, block: B:35:0x0068  */
    /* JADX WARN: Code duplicated, block: B:36:0x006b  */
    /* JADX WARN: Code duplicated, block: B:41:0x0075  */
    /* JADX WARN: Code duplicated, block: B:42:0x0078  */
    /* JADX WARN: Code duplicated, block: B:44:0x007c  */
    /* JADX WARN: Code duplicated, block: B:46:0x0084  */
    /* JADX WARN: Code duplicated, block: B:47:0x0087  */
    /* JADX WARN: Code duplicated, block: B:52:0x0093  */
    /* JADX WARN: Code duplicated, block: B:53:0x0095  */
    /* JADX WARN: Code duplicated, block: B:55:0x0098  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:83:0x0105  */
    /* JADX WARN: Code duplicated, block: B:85:0x0113  */
    /* JADX WARN: Code duplicated, block: B:88:0x011a  */
    /* JADX WARN: Code duplicated, block: B:90:0x0122  */
    /* JADX WARN: Code duplicated, block: B:91:0x012d  */
    /* JADX WARN: Code duplicated, block: B:93:0x0145  */
    /* JADX WARN: Code duplicated, block: B:94:0x0151  */
    /* JADX WARN: Code duplicated, block: B:97:0x01d1  */
    public static final void JumpstartStartView(final boolean z, final String firstName, StateFlow<Boolean> stateFlow, StateFlow<Boolean> stateFlow2, Function0<Unit> function0, Function0<Unit> function1, Composer composer, final int i, final int i2) {
        int i3;
        StateFlow<Boolean> stateFlow3;
        int i4;
        StateFlow<Boolean> stateFlow4;
        int i5;
        int i6;
        int i7;
        int i8;
        Function0<Unit> function2;
        int i9;
        boolean z2;
        final StateFlow<Boolean> stateFlow5;
        final StateFlow<Boolean> stateFlow6;
        final Function0<Unit> function3;
        final Function0<Unit> function4;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        StateFlow<Boolean> stateFlow7;
        Function0<Unit> function5;
        Function0<Unit> function6;
        State stateCollectAsState;
        State state;
        State state2;
        Function0<ComposeUiNode> constructor;
        int i10;
        Function0<ComposeUiNode> constructor2;
        boolean zBooleanValue;
        final Function0<Unit> function7;
        String str;
        boolean z3;
        Object objRememberedValue;
        Object objRememberedValue2;
        Object objRememberedValue3;
        Intrinsics.checkNotNullParameter(firstName, "firstName");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1483373143);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(JumpstartStartView)N(isJumpStartPermitted,firstName,shouldAnimate,showTotalLossButton,launchTotalLossCallback,launchJumpStartCallback)34@1365L2,35@1411L2,40@1547L2619:JumpstartStartView.kt#embway");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(firstName) ? 32 : 16;
        }
        int i11 = i2 & 4;
        if (i11 == 0) {
            if ((i & 384) == 0) {
                stateFlow3 = stateFlow;
                i3 |= composerStartRestartGroup.changedInstance(stateFlow3) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    stateFlow4 = stateFlow2;
                    if (composerStartRestartGroup.changedInstance(stateFlow4)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 16;
                if (i6 != 0) {
                    if ((i & 24576) == 0) {
                        if (composerStartRestartGroup.changedInstance(function0)) {
                            i7 = 16384;
                        } else {
                            i7 = 8192;
                        }
                        i3 |= i7;
                    }
                    i8 = i2 & 32;
                    if (i8 != 0) {
                        if ((196608 & i) == 0) {
                            function2 = function1;
                            if (composerStartRestartGroup.changedInstance(function2)) {
                                i9 = 131072;
                            } else {
                                i9 = 65536;
                            }
                            i3 |= i9;
                        }
                        if ((i3 & 74899) != 74898) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (composerStartRestartGroup.shouldExecute(z2, i3 & 1)) {
                            composerStartRestartGroup.skipToGroupEnd();
                            stateFlow5 = stateFlow3;
                            stateFlow6 = stateFlow4;
                            function3 = function2;
                            function4 = function0;
                        } else {
                            if (i11 != 0) {
                                stateFlow3 = null;
                            }
                            if (i4 != 0) {
                                stateFlow7 = null;
                            } else {
                                stateFlow7 = stateFlow4;
                            }
                            if (i6 != 0) {
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 407559019, "CC(remember):JumpstartStartView.kt#9igjgp");
                                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return Unit.INSTANCE;
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                                }
                                function5 = (Function0) objRememberedValue3;
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            } else {
                                function5 = function0;
                            }
                            if (i8 != 0) {
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 407560491, "CC(remember):JumpstartStartView.kt#9igjgp");
                                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return Unit.INSTANCE;
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                }
                                function6 = (Function0) objRememberedValue2;
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            } else {
                                function6 = function2;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1483373143, i3, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartView (JumpstartStartView.kt:36)");
                            }
                            if (stateFlow3 == null) {
                                composerStartRestartGroup.startReplaceGroup(-250486552);
                                composerStartRestartGroup.endReplaceGroup();
                                stateCollectAsState = null;
                            } else {
                                composerStartRestartGroup.startReplaceGroup(407561785);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "37@1451L16");
                                stateCollectAsState = SnapshotStateKt.collectAsState(stateFlow3, null, composerStartRestartGroup, (i3 >> 6) & 14, 1);
                                composerStartRestartGroup.endReplaceGroup();
                            }
                            if (stateFlow7 == null) {
                                composerStartRestartGroup.startReplaceGroup(-250413144);
                                composerStartRestartGroup.endReplaceGroup();
                                state = null;
                            } else {
                                composerStartRestartGroup.startReplaceGroup(407564153);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "38@1525L16");
                                State stateCollectAsState2 = SnapshotStateKt.collectAsState(stateFlow7, null, composerStartRestartGroup, (i3 >> 9) & 14, 1);
                                composerStartRestartGroup.endReplaceGroup();
                                state = stateCollectAsState2;
                            }
                            Modifier modifierM1455backgroundbw27NRU$default = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ColorKt.getPrimaryBg(), null, 2, null);
                            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(center, centerHorizontally, composerStartRestartGroup, 54);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1455backgroundbw27NRU$default);
                            state2 = stateCollectAsState;
                            constructor = ComposeUiNode.INSTANCE.getConstructor();
                            i10 = i3;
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
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 574082191, "C47@1771L2389:JumpstartStartView.kt#embway");
                            Alignment.Horizontal centerHorizontally2 = Alignment.INSTANCE.getCenterHorizontally();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            Modifier.Companion companion = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally2, composerStartRestartGroup, 48);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composerStartRestartGroup.startReusableNode();
                            if (composerStartRestartGroup.getInserting()) {
                                composerStartRestartGroup.createNode(constructor2);
                            } else {
                                composerStartRestartGroup.useNode();
                            }
                            Composer composerM5689constructorimpl2 = Updater.m5689constructorimpl(composerStartRestartGroup);
                            Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1758606626, "C50@1866L52,52@1932L41,54@1987L240,62@2241L354:JumpstartStartView.kt#embway");
                            float fM9424constructorimpl = Dp.m9424constructorimpl(52.0f);
                            if (state2 != null) {
                                zBooleanValue = ((Boolean) state2.getValue()).booleanValue();
                            } else {
                                zBooleanValue = true;
                            }
                            function7 = function6;
                            StateFlow<Boolean> stateFlow8 = stateFlow7;
                            StateFlow<Boolean> stateFlow9 = stateFlow3;
                            final Function0<Unit> function8 = function5;
                            SmartIconKt.m11363SmartIconrwIm2Ao(fM9424constructorimpl, zBooleanValue, 0.0f, 0L, composerStartRestartGroup, 6, 12);
                            SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(20.0f)), composerStartRestartGroup, 6);
                            TextKt.m4297TextNvy7gAk("Hi " + firstName + "!", PaddingKt.m2046paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(10.0f), 1, null), ColorKt.getMidGrey(), null, TextUnitKt.getSp(20), null, FontWeight.INSTANCE.getNormal(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 1597872, 0, 262056);
                            Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m9424constructorimpl(33.0f), 7, null);
                            if (state == null && ((Boolean) state.getValue()).booleanValue()) {
                                str = "Where do you want to start?";
                            } else {
                                str = "Ready to start an estimate?";
                            }
                            TextKt.m4297TextNvy7gAk(str, modifierM2048paddingqDBjuR0$default, ColorKt.getMidGrey(), null, TextUnitKt.getSp(15), null, FontWeight.INSTANCE.getNormal(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 1597872, 0, 262056);
                            composerStartRestartGroup = composerStartRestartGroup;
                            if (z) {
                                composerStartRestartGroup.startReplaceGroup(1759335063);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "74@2749L135,78@2933L40,82@3124L29,72@2653L598");
                                Shape rectangleShape = RectangleShapeKt.getRectangleShape();
                                ButtonColors buttonColorsM3349buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m3349buttonColorsro_MJ88(ColorKt.getPurple(), Color.INSTANCE.m6624getWhite0d7_KjU(), 0L, 0L, composerStartRestartGroup, (ButtonDefaults.$stable << 12) | 54, 12);
                                ButtonElevation buttonElevationM3350buttonElevationR_JCAzs = ButtonDefaults.INSTANCE.m3350buttonElevationR_JCAzs(Dp.m9424constructorimpl(3.0f), 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, (ButtonDefaults.$stable << 15) | 6, 30);
                                Modifier modifierM2095width3ABfNKs = SizeKt.m2095width3ABfNKs(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(40.0f)), Dp.m9424constructorimpl(250.0f));
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -913064078, "CC(remember):JumpstartStartView.kt#9igjgp");
                                if ((i10 & 458752) == 131072) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (!z3 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda2
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return JumpstartStartViewKt.JumpstartStartView$lambda$2$0$0$0(function7);
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                ButtonKt.Button((Function0) objRememberedValue, modifierM2095width3ABfNKs, false, rectangleShape, buttonColorsM3349buttonColorsro_MJ88, buttonElevationM3350buttonElevationR_JCAzs, null, null, null, ComposableSingletons$JumpstartStartViewKt.INSTANCE.getLambda$1196894048$androidApp(), composerStartRestartGroup, 805309488, 452);
                                composerStartRestartGroup = composerStartRestartGroup;
                                composerStartRestartGroup.endReplaceGroup();
                            } else {
                                composerStartRestartGroup.startReplaceGroup(1759923629);
                                composerStartRestartGroup.endReplaceGroup();
                            }
                            if (state == null && ((Boolean) state.getValue()).booleanValue()) {
                                composerStartRestartGroup.startReplaceGroup(1760008724);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "88@3343L37,92@3562L141,90@3443L29,89@3397L739");
                                SpacerKt.Spacer(PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(27.0f), 0.0f, 0.0f, 13, null), composerStartRestartGroup, 6);
                                Shape rectangleShape2 = RectangleShapeKt.getRectangleShape();
                                Composer composer2 = composerStartRestartGroup;
                                ButtonColors buttonColorsM3359outlinedButtonColorsro_MJ88 = ButtonDefaults.INSTANCE.m3359outlinedButtonColorsro_MJ88(ColorKt.getPrimaryBg(), ColorKt.getPurple(), 0L, 0L, composer2, (ButtonDefaults.$stable << 12) | 54, 12);
                                BorderStroke borderStrokeM1481BorderStrokecXLIe8U = BorderStrokeKt.m1481BorderStrokecXLIe8U(Dp.m9424constructorimpl(1.0f), ColorKt.getPurple());
                                Modifier modifierM2095width3ABfNKs2 = SizeKt.m2095width3ABfNKs(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(40.0f)), Dp.m9424constructorimpl(250.0f));
                                ComposerKt.sourceInformationMarkerStart(composer2, -913053870, "CC(remember):JumpstartStartView.kt#9igjgp");
                                boolean z4 = (i10 & 57344) == 16384;
                                Object objRememberedValue4 = composer2.rememberedValue();
                                if (z4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue4 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda3
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return JumpstartStartViewKt.JumpstartStartView$lambda$2$0$1$0(function8);
                                        }
                                    };
                                    composer2.updateRememberedValue(objRememberedValue4);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                ButtonKt.OutlinedButton((Function0) objRememberedValue4, modifierM2095width3ABfNKs2, false, rectangleShape2, buttonColorsM3359outlinedButtonColorsro_MJ88, null, borderStrokeM1481BorderStrokecXLIe8U, null, null, ComposableSingletons$JumpstartStartViewKt.INSTANCE.m11356getLambda$1578516775$androidApp(), composer2, 806882352, TypedValues.CycleType.TYPE_EASING);
                                composerStartRestartGroup = composer2;
                                composerStartRestartGroup.endReplaceGroup();
                            } else {
                                composerStartRestartGroup.startReplaceGroup(1760801549);
                                composerStartRestartGroup.endReplaceGroup();
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            stateFlow6 = stateFlow8;
                            function3 = function7;
                            function4 = function8;
                            stateFlow5 = stateFlow9;
                        }
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return JumpstartStartViewKt.JumpstartStartView$lambda$3(z, firstName, stateFlow5, stateFlow6, function4, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    function2 = function1;
                    if ((i3 & 74899) != 74898) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z2, i3 & 1)) {
                        composerStartRestartGroup.skipToGroupEnd();
                        stateFlow5 = stateFlow3;
                        stateFlow6 = stateFlow4;
                        function3 = function2;
                        function4 = function0;
                    } else {
                        if (i11 != 0) {
                            stateFlow3 = null;
                        }
                        if (i4 != 0) {
                            stateFlow7 = null;
                        } else {
                            stateFlow7 = stateFlow4;
                        }
                        if (i6 != 0) {
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 407559019, "CC(remember):JumpstartStartView.kt#9igjgp");
                            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            }
                            function5 = (Function0) objRememberedValue3;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        } else {
                            function5 = function0;
                        }
                        if (i8 != 0) {
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 407560491, "CC(remember):JumpstartStartView.kt#9igjgp");
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            function6 = (Function0) objRememberedValue2;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        } else {
                            function6 = function2;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1483373143, i3, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartView (JumpstartStartView.kt:36)");
                        }
                        if (stateFlow3 == null) {
                            composerStartRestartGroup.startReplaceGroup(-250486552);
                            composerStartRestartGroup.endReplaceGroup();
                            stateCollectAsState = null;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(407561785);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "37@1451L16");
                            stateCollectAsState = SnapshotStateKt.collectAsState(stateFlow3, null, composerStartRestartGroup, (i3 >> 6) & 14, 1);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        if (stateFlow7 == null) {
                            composerStartRestartGroup.startReplaceGroup(-250413144);
                            composerStartRestartGroup.endReplaceGroup();
                            state = null;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(407564153);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "38@1525L16");
                            State stateCollectAsState3 = SnapshotStateKt.collectAsState(stateFlow7, null, composerStartRestartGroup, (i3 >> 9) & 14, 1);
                            composerStartRestartGroup.endReplaceGroup();
                            state = stateCollectAsState3;
                        }
                        Modifier modifierM1455backgroundbw27NRU$default2 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ColorKt.getPrimaryBg(), null, 2, null);
                        Arrangement.HorizontalOrVertical center2 = Arrangement.INSTANCE.getCenter();
                        Alignment.Horizontal centerHorizontally3 = Alignment.INSTANCE.getCenterHorizontally();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(center2, centerHorizontally3, composerStartRestartGroup, 54);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1455backgroundbw27NRU$default2);
                        state2 = stateCollectAsState;
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        i10 = i3;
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
                        Composer composerM5689constructorimpl3 = Updater.m5689constructorimpl(composerStartRestartGroup);
                        Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 574082191, "C47@1771L2389:JumpstartStartView.kt#embway");
                        Alignment.Horizontal centerHorizontally4 = Alignment.INSTANCE.getCenterHorizontally();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Modifier.Companion companion2 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally4, composerStartRestartGroup, 48);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion2);
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor2);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        Composer composerM5689constructorimpl4 = Updater.m5689constructorimpl(composerStartRestartGroup);
                        Updater.m5697setimpl(composerM5689constructorimpl4, measurePolicyColumnMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1758606626, "C50@1866L52,52@1932L41,54@1987L240,62@2241L354:JumpstartStartView.kt#embway");
                        float fM9424constructorimpl2 = Dp.m9424constructorimpl(52.0f);
                        if (state2 != null) {
                            zBooleanValue = ((Boolean) state2.getValue()).booleanValue();
                        } else {
                            zBooleanValue = true;
                        }
                        function7 = function6;
                        StateFlow<Boolean> stateFlow10 = stateFlow7;
                        StateFlow<Boolean> stateFlow11 = stateFlow3;
                        final Function0 function9 = function5;
                        SmartIconKt.m11363SmartIconrwIm2Ao(fM9424constructorimpl2, zBooleanValue, 0.0f, 0L, composerStartRestartGroup, 6, 12);
                        SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(20.0f)), composerStartRestartGroup, 6);
                        TextKt.m4297TextNvy7gAk("Hi " + firstName + "!", PaddingKt.m2046paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(10.0f), 1, null), ColorKt.getMidGrey(), null, TextUnitKt.getSp(20), null, FontWeight.INSTANCE.getNormal(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 1597872, 0, 262056);
                        Modifier modifierM2048paddingqDBjuR0$default2 = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m9424constructorimpl(33.0f), 7, null);
                        if (state == null) {
                            str = "Ready to start an estimate?";
                        } else {
                            str = "Ready to start an estimate?";
                        }
                        TextKt.m4297TextNvy7gAk(str, modifierM2048paddingqDBjuR0$default2, ColorKt.getMidGrey(), null, TextUnitKt.getSp(15), null, FontWeight.INSTANCE.getNormal(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 1597872, 0, 262056);
                        composerStartRestartGroup = composerStartRestartGroup;
                        if (z) {
                            composerStartRestartGroup.startReplaceGroup(1759335063);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "74@2749L135,78@2933L40,82@3124L29,72@2653L598");
                            Shape rectangleShape3 = RectangleShapeKt.getRectangleShape();
                            ButtonColors buttonColorsM3349buttonColorsro_MJ89 = ButtonDefaults.INSTANCE.m3349buttonColorsro_MJ88(ColorKt.getPurple(), Color.INSTANCE.m6624getWhite0d7_KjU(), 0L, 0L, composerStartRestartGroup, (ButtonDefaults.$stable << 12) | 54, 12);
                            ButtonElevation buttonElevationM3350buttonElevationR_JCAzs2 = ButtonDefaults.INSTANCE.m3350buttonElevationR_JCAzs(Dp.m9424constructorimpl(3.0f), 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, (ButtonDefaults.$stable << 15) | 6, 30);
                            Modifier modifierM2095width3ABfNKs3 = SizeKt.m2095width3ABfNKs(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(40.0f)), Dp.m9424constructorimpl(250.0f));
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -913064078, "CC(remember):JumpstartStartView.kt#9igjgp");
                            if ((i10 & 458752) == 131072) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!z3) {
                                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return JumpstartStartViewKt.JumpstartStartView$lambda$2$0$0$0(function7);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return JumpstartStartViewKt.JumpstartStartView$lambda$2$0$0$0(function7);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ButtonKt.Button((Function0) objRememberedValue, modifierM2095width3ABfNKs3, false, rectangleShape3, buttonColorsM3349buttonColorsro_MJ89, buttonElevationM3350buttonElevationR_JCAzs2, null, null, null, ComposableSingletons$JumpstartStartViewKt.INSTANCE.getLambda$1196894048$androidApp(), composerStartRestartGroup, 805309488, 452);
                            composerStartRestartGroup = composerStartRestartGroup;
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup.startReplaceGroup(1759923629);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        if (state == null) {
                            composerStartRestartGroup.startReplaceGroup(1760801549);
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup.startReplaceGroup(1760801549);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        stateFlow6 = stateFlow10;
                        function3 = function7;
                        function4 = function9;
                        stateFlow5 = stateFlow11;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return JumpstartStartViewKt.JumpstartStartView$lambda$3(z, firstName, stateFlow5, stateFlow6, function4, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 24576;
                i8 = i2 & 32;
                if (i8 != 0) {
                    if ((196608 & i) == 0) {
                        function2 = function1;
                        if (composerStartRestartGroup.changedInstance(function2)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i3 |= i9;
                    }
                    if ((i3 & 74899) != 74898) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z2, i3 & 1)) {
                        composerStartRestartGroup.skipToGroupEnd();
                        stateFlow5 = stateFlow3;
                        stateFlow6 = stateFlow4;
                        function3 = function2;
                        function4 = function0;
                    } else {
                        if (i11 != 0) {
                            stateFlow3 = null;
                        }
                        if (i4 != 0) {
                            stateFlow7 = null;
                        } else {
                            stateFlow7 = stateFlow4;
                        }
                        if (i6 != 0) {
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 407559019, "CC(remember):JumpstartStartView.kt#9igjgp");
                            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            }
                            function5 = (Function0) objRememberedValue3;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        } else {
                            function5 = function0;
                        }
                        if (i8 != 0) {
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 407560491, "CC(remember):JumpstartStartView.kt#9igjgp");
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            function6 = (Function0) objRememberedValue2;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        } else {
                            function6 = function2;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1483373143, i3, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartView (JumpstartStartView.kt:36)");
                        }
                        if (stateFlow3 == null) {
                            composerStartRestartGroup.startReplaceGroup(-250486552);
                            composerStartRestartGroup.endReplaceGroup();
                            stateCollectAsState = null;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(407561785);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "37@1451L16");
                            stateCollectAsState = SnapshotStateKt.collectAsState(stateFlow3, null, composerStartRestartGroup, (i3 >> 6) & 14, 1);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        if (stateFlow7 == null) {
                            composerStartRestartGroup.startReplaceGroup(-250413144);
                            composerStartRestartGroup.endReplaceGroup();
                            state = null;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(407564153);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "38@1525L16");
                            State stateCollectAsState4 = SnapshotStateKt.collectAsState(stateFlow7, null, composerStartRestartGroup, (i3 >> 9) & 14, 1);
                            composerStartRestartGroup.endReplaceGroup();
                            state = stateCollectAsState4;
                        }
                        Modifier modifierM1455backgroundbw27NRU$default3 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ColorKt.getPrimaryBg(), null, 2, null);
                        Arrangement.HorizontalOrVertical center3 = Arrangement.INSTANCE.getCenter();
                        Alignment.Horizontal centerHorizontally5 = Alignment.INSTANCE.getCenterHorizontally();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy5 = ColumnKt.columnMeasurePolicy(center3, centerHorizontally5, composerStartRestartGroup, 54);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1455backgroundbw27NRU$default3);
                        state2 = stateCollectAsState;
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        i10 = i3;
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
                        Composer composerM5689constructorimpl5 = Updater.m5689constructorimpl(composerStartRestartGroup);
                        Updater.m5697setimpl(composerM5689constructorimpl5, measurePolicyColumnMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl5, Integer.valueOf(iHashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 574082191, "C47@1771L2389:JumpstartStartView.kt#embway");
                        Alignment.Horizontal centerHorizontally6 = Alignment.INSTANCE.getCenterHorizontally();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Modifier.Companion companion3 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyColumnMeasurePolicy6 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally6, composerStartRestartGroup, 48);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap6 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion3);
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor2);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        Composer composerM5689constructorimpl6 = Updater.m5689constructorimpl(composerStartRestartGroup);
                        Updater.m5697setimpl(composerM5689constructorimpl6, measurePolicyColumnMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl6, Integer.valueOf(iHashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl6, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance6 = ColumnScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1758606626, "C50@1866L52,52@1932L41,54@1987L240,62@2241L354:JumpstartStartView.kt#embway");
                        float fM9424constructorimpl3 = Dp.m9424constructorimpl(52.0f);
                        if (state2 != null) {
                            zBooleanValue = ((Boolean) state2.getValue()).booleanValue();
                        } else {
                            zBooleanValue = true;
                        }
                        function7 = function6;
                        StateFlow<Boolean> stateFlow12 = stateFlow7;
                        StateFlow<Boolean> stateFlow13 = stateFlow3;
                        final Function0 function10 = function5;
                        SmartIconKt.m11363SmartIconrwIm2Ao(fM9424constructorimpl3, zBooleanValue, 0.0f, 0L, composerStartRestartGroup, 6, 12);
                        SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(20.0f)), composerStartRestartGroup, 6);
                        TextKt.m4297TextNvy7gAk("Hi " + firstName + "!", PaddingKt.m2046paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(10.0f), 1, null), ColorKt.getMidGrey(), null, TextUnitKt.getSp(20), null, FontWeight.INSTANCE.getNormal(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 1597872, 0, 262056);
                        Modifier modifierM2048paddingqDBjuR0$default3 = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m9424constructorimpl(33.0f), 7, null);
                        if (state == null) {
                            str = "Ready to start an estimate?";
                        } else {
                            str = "Ready to start an estimate?";
                        }
                        TextKt.m4297TextNvy7gAk(str, modifierM2048paddingqDBjuR0$default3, ColorKt.getMidGrey(), null, TextUnitKt.getSp(15), null, FontWeight.INSTANCE.getNormal(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 1597872, 0, 262056);
                        composerStartRestartGroup = composerStartRestartGroup;
                        if (z) {
                            composerStartRestartGroup.startReplaceGroup(1759335063);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "74@2749L135,78@2933L40,82@3124L29,72@2653L598");
                            Shape rectangleShape4 = RectangleShapeKt.getRectangleShape();
                            ButtonColors buttonColorsM3349buttonColorsro_MJ810 = ButtonDefaults.INSTANCE.m3349buttonColorsro_MJ88(ColorKt.getPurple(), Color.INSTANCE.m6624getWhite0d7_KjU(), 0L, 0L, composerStartRestartGroup, (ButtonDefaults.$stable << 12) | 54, 12);
                            ButtonElevation buttonElevationM3350buttonElevationR_JCAzs3 = ButtonDefaults.INSTANCE.m3350buttonElevationR_JCAzs(Dp.m9424constructorimpl(3.0f), 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, (ButtonDefaults.$stable << 15) | 6, 30);
                            Modifier modifierM2095width3ABfNKs4 = SizeKt.m2095width3ABfNKs(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(40.0f)), Dp.m9424constructorimpl(250.0f));
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -913064078, "CC(remember):JumpstartStartView.kt#9igjgp");
                            if ((i10 & 458752) == 131072) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!z3) {
                                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return JumpstartStartViewKt.JumpstartStartView$lambda$2$0$0$0(function7);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return JumpstartStartViewKt.JumpstartStartView$lambda$2$0$0$0(function7);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ButtonKt.Button((Function0) objRememberedValue, modifierM2095width3ABfNKs4, false, rectangleShape4, buttonColorsM3349buttonColorsro_MJ810, buttonElevationM3350buttonElevationR_JCAzs3, null, null, null, ComposableSingletons$JumpstartStartViewKt.INSTANCE.getLambda$1196894048$androidApp(), composerStartRestartGroup, 805309488, 452);
                            composerStartRestartGroup = composerStartRestartGroup;
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup.startReplaceGroup(1759923629);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        if (state == null) {
                            composerStartRestartGroup.startReplaceGroup(1760801549);
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup.startReplaceGroup(1760801549);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        stateFlow6 = stateFlow12;
                        function3 = function7;
                        function4 = function10;
                        stateFlow5 = stateFlow13;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return JumpstartStartViewKt.JumpstartStartView$lambda$3(z, firstName, stateFlow5, stateFlow6, function4, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                function2 = function1;
                if ((i3 & 74899) != 74898) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z2, i3 & 1)) {
                    composerStartRestartGroup.skipToGroupEnd();
                    stateFlow5 = stateFlow3;
                    stateFlow6 = stateFlow4;
                    function3 = function2;
                    function4 = function0;
                } else {
                    if (i11 != 0) {
                        stateFlow3 = null;
                    }
                    if (i4 != 0) {
                        stateFlow7 = null;
                    } else {
                        stateFlow7 = stateFlow4;
                    }
                    if (i6 != 0) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 407559019, "CC(remember):JumpstartStartView.kt#9igjgp");
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        function5 = (Function0) objRememberedValue3;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    } else {
                        function5 = function0;
                    }
                    if (i8 != 0) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 407560491, "CC(remember):JumpstartStartView.kt#9igjgp");
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        function6 = (Function0) objRememberedValue2;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    } else {
                        function6 = function2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1483373143, i3, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartView (JumpstartStartView.kt:36)");
                    }
                    if (stateFlow3 == null) {
                        composerStartRestartGroup.startReplaceGroup(-250486552);
                        composerStartRestartGroup.endReplaceGroup();
                        stateCollectAsState = null;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(407561785);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "37@1451L16");
                        stateCollectAsState = SnapshotStateKt.collectAsState(stateFlow3, null, composerStartRestartGroup, (i3 >> 6) & 14, 1);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    if (stateFlow7 == null) {
                        composerStartRestartGroup.startReplaceGroup(-250413144);
                        composerStartRestartGroup.endReplaceGroup();
                        state = null;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(407564153);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "38@1525L16");
                        State stateCollectAsState5 = SnapshotStateKt.collectAsState(stateFlow7, null, composerStartRestartGroup, (i3 >> 9) & 14, 1);
                        composerStartRestartGroup.endReplaceGroup();
                        state = stateCollectAsState5;
                    }
                    Modifier modifierM1455backgroundbw27NRU$default4 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ColorKt.getPrimaryBg(), null, 2, null);
                    Arrangement.HorizontalOrVertical center4 = Arrangement.INSTANCE.getCenter();
                    Alignment.Horizontal centerHorizontally7 = Alignment.INSTANCE.getCenterHorizontally();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy7 = ColumnKt.columnMeasurePolicy(center4, centerHorizontally7, composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap7 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1455backgroundbw27NRU$default4);
                    state2 = stateCollectAsState;
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    i10 = i3;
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
                    Composer composerM5689constructorimpl7 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl7, measurePolicyColumnMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl7, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl7, Integer.valueOf(iHashCode7), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl7, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl7, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance7 = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 574082191, "C47@1771L2389:JumpstartStartView.kt#embway");
                    Alignment.Horizontal centerHorizontally8 = Alignment.INSTANCE.getCenterHorizontally();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Modifier.Companion companion4 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyColumnMeasurePolicy8 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally8, composerStartRestartGroup, 48);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap8 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion4);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor2);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    Composer composerM5689constructorimpl8 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl8, measurePolicyColumnMeasurePolicy8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl8, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl8, Integer.valueOf(iHashCode8), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl8, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl8, modifierMaterializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance8 = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1758606626, "C50@1866L52,52@1932L41,54@1987L240,62@2241L354:JumpstartStartView.kt#embway");
                    float fM9424constructorimpl4 = Dp.m9424constructorimpl(52.0f);
                    if (state2 != null) {
                        zBooleanValue = ((Boolean) state2.getValue()).booleanValue();
                    } else {
                        zBooleanValue = true;
                    }
                    function7 = function6;
                    StateFlow<Boolean> stateFlow14 = stateFlow7;
                    StateFlow<Boolean> stateFlow15 = stateFlow3;
                    final Function0 function11 = function5;
                    SmartIconKt.m11363SmartIconrwIm2Ao(fM9424constructorimpl4, zBooleanValue, 0.0f, 0L, composerStartRestartGroup, 6, 12);
                    SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(20.0f)), composerStartRestartGroup, 6);
                    TextKt.m4297TextNvy7gAk("Hi " + firstName + "!", PaddingKt.m2046paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(10.0f), 1, null), ColorKt.getMidGrey(), null, TextUnitKt.getSp(20), null, FontWeight.INSTANCE.getNormal(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 1597872, 0, 262056);
                    Modifier modifierM2048paddingqDBjuR0$default4 = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m9424constructorimpl(33.0f), 7, null);
                    if (state == null) {
                        str = "Ready to start an estimate?";
                    } else {
                        str = "Ready to start an estimate?";
                    }
                    TextKt.m4297TextNvy7gAk(str, modifierM2048paddingqDBjuR0$default4, ColorKt.getMidGrey(), null, TextUnitKt.getSp(15), null, FontWeight.INSTANCE.getNormal(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 1597872, 0, 262056);
                    composerStartRestartGroup = composerStartRestartGroup;
                    if (z) {
                        composerStartRestartGroup.startReplaceGroup(1759335063);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "74@2749L135,78@2933L40,82@3124L29,72@2653L598");
                        Shape rectangleShape5 = RectangleShapeKt.getRectangleShape();
                        ButtonColors buttonColorsM3349buttonColorsro_MJ811 = ButtonDefaults.INSTANCE.m3349buttonColorsro_MJ88(ColorKt.getPurple(), Color.INSTANCE.m6624getWhite0d7_KjU(), 0L, 0L, composerStartRestartGroup, (ButtonDefaults.$stable << 12) | 54, 12);
                        ButtonElevation buttonElevationM3350buttonElevationR_JCAzs4 = ButtonDefaults.INSTANCE.m3350buttonElevationR_JCAzs(Dp.m9424constructorimpl(3.0f), 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, (ButtonDefaults.$stable << 15) | 6, 30);
                        Modifier modifierM2095width3ABfNKs5 = SizeKt.m2095width3ABfNKs(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(40.0f)), Dp.m9424constructorimpl(250.0f));
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -913064078, "CC(remember):JumpstartStartView.kt#9igjgp");
                        if ((i10 & 458752) == 131072) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z3) {
                            objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return JumpstartStartViewKt.JumpstartStartView$lambda$2$0$0$0(function7);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return JumpstartStartViewKt.JumpstartStartView$lambda$2$0$0$0(function7);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ButtonKt.Button((Function0) objRememberedValue, modifierM2095width3ABfNKs5, false, rectangleShape5, buttonColorsM3349buttonColorsro_MJ811, buttonElevationM3350buttonElevationR_JCAzs4, null, null, null, ComposableSingletons$JumpstartStartViewKt.INSTANCE.getLambda$1196894048$androidApp(), composerStartRestartGroup, 805309488, 452);
                        composerStartRestartGroup = composerStartRestartGroup;
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(1759923629);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    if (state == null) {
                        composerStartRestartGroup.startReplaceGroup(1760801549);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(1760801549);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    stateFlow6 = stateFlow14;
                    function3 = function7;
                    function4 = function11;
                    stateFlow5 = stateFlow15;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return JumpstartStartViewKt.JumpstartStartView$lambda$3(z, firstName, stateFlow5, stateFlow6, function4, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            stateFlow4 = stateFlow2;
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    if (composerStartRestartGroup.changedInstance(function0)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 32;
                if (i8 != 0) {
                    if ((196608 & i) == 0) {
                        function2 = function1;
                        if (composerStartRestartGroup.changedInstance(function2)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i3 |= i9;
                    }
                    if ((i3 & 74899) != 74898) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z2, i3 & 1)) {
                        composerStartRestartGroup.skipToGroupEnd();
                        stateFlow5 = stateFlow3;
                        stateFlow6 = stateFlow4;
                        function3 = function2;
                        function4 = function0;
                    } else {
                        if (i11 != 0) {
                            stateFlow3 = null;
                        }
                        if (i4 != 0) {
                            stateFlow7 = null;
                        } else {
                            stateFlow7 = stateFlow4;
                        }
                        if (i6 != 0) {
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 407559019, "CC(remember):JumpstartStartView.kt#9igjgp");
                            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            }
                            function5 = (Function0) objRememberedValue3;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        } else {
                            function5 = function0;
                        }
                        if (i8 != 0) {
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 407560491, "CC(remember):JumpstartStartView.kt#9igjgp");
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            function6 = (Function0) objRememberedValue2;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        } else {
                            function6 = function2;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1483373143, i3, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartView (JumpstartStartView.kt:36)");
                        }
                        if (stateFlow3 == null) {
                            composerStartRestartGroup.startReplaceGroup(-250486552);
                            composerStartRestartGroup.endReplaceGroup();
                            stateCollectAsState = null;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(407561785);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "37@1451L16");
                            stateCollectAsState = SnapshotStateKt.collectAsState(stateFlow3, null, composerStartRestartGroup, (i3 >> 6) & 14, 1);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        if (stateFlow7 == null) {
                            composerStartRestartGroup.startReplaceGroup(-250413144);
                            composerStartRestartGroup.endReplaceGroup();
                            state = null;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(407564153);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "38@1525L16");
                            State stateCollectAsState6 = SnapshotStateKt.collectAsState(stateFlow7, null, composerStartRestartGroup, (i3 >> 9) & 14, 1);
                            composerStartRestartGroup.endReplaceGroup();
                            state = stateCollectAsState6;
                        }
                        Modifier modifierM1455backgroundbw27NRU$default5 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ColorKt.getPrimaryBg(), null, 2, null);
                        Arrangement.HorizontalOrVertical center5 = Arrangement.INSTANCE.getCenter();
                        Alignment.Horizontal centerHorizontally9 = Alignment.INSTANCE.getCenterHorizontally();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy9 = ColumnKt.columnMeasurePolicy(center5, centerHorizontally9, composerStartRestartGroup, 54);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap9 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1455backgroundbw27NRU$default5);
                        state2 = stateCollectAsState;
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        i10 = i3;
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
                        Composer composerM5689constructorimpl9 = Updater.m5689constructorimpl(composerStartRestartGroup);
                        Updater.m5697setimpl(composerM5689constructorimpl9, measurePolicyColumnMeasurePolicy9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl9, currentCompositionLocalMap9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl9, Integer.valueOf(iHashCode9), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl9, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl9, modifierMaterializeModifier9, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance9 = ColumnScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 574082191, "C47@1771L2389:JumpstartStartView.kt#embway");
                        Alignment.Horizontal centerHorizontally10 = Alignment.INSTANCE.getCenterHorizontally();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Modifier.Companion companion5 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyColumnMeasurePolicy10 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally10, composerStartRestartGroup, 48);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap10 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier10 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion5);
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor2);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        Composer composerM5689constructorimpl10 = Updater.m5689constructorimpl(composerStartRestartGroup);
                        Updater.m5697setimpl(composerM5689constructorimpl10, measurePolicyColumnMeasurePolicy10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl10, currentCompositionLocalMap10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl10, Integer.valueOf(iHashCode10), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl10, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl10, modifierMaterializeModifier10, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance10 = ColumnScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1758606626, "C50@1866L52,52@1932L41,54@1987L240,62@2241L354:JumpstartStartView.kt#embway");
                        float fM9424constructorimpl5 = Dp.m9424constructorimpl(52.0f);
                        if (state2 != null) {
                            zBooleanValue = ((Boolean) state2.getValue()).booleanValue();
                        } else {
                            zBooleanValue = true;
                        }
                        function7 = function6;
                        StateFlow<Boolean> stateFlow16 = stateFlow7;
                        StateFlow<Boolean> stateFlow17 = stateFlow3;
                        final Function0 function12 = function5;
                        SmartIconKt.m11363SmartIconrwIm2Ao(fM9424constructorimpl5, zBooleanValue, 0.0f, 0L, composerStartRestartGroup, 6, 12);
                        SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(20.0f)), composerStartRestartGroup, 6);
                        TextKt.m4297TextNvy7gAk("Hi " + firstName + "!", PaddingKt.m2046paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(10.0f), 1, null), ColorKt.getMidGrey(), null, TextUnitKt.getSp(20), null, FontWeight.INSTANCE.getNormal(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 1597872, 0, 262056);
                        Modifier modifierM2048paddingqDBjuR0$default5 = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m9424constructorimpl(33.0f), 7, null);
                        if (state == null) {
                            str = "Ready to start an estimate?";
                        } else {
                            str = "Ready to start an estimate?";
                        }
                        TextKt.m4297TextNvy7gAk(str, modifierM2048paddingqDBjuR0$default5, ColorKt.getMidGrey(), null, TextUnitKt.getSp(15), null, FontWeight.INSTANCE.getNormal(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 1597872, 0, 262056);
                        composerStartRestartGroup = composerStartRestartGroup;
                        if (z) {
                            composerStartRestartGroup.startReplaceGroup(1759335063);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "74@2749L135,78@2933L40,82@3124L29,72@2653L598");
                            Shape rectangleShape6 = RectangleShapeKt.getRectangleShape();
                            ButtonColors buttonColorsM3349buttonColorsro_MJ812 = ButtonDefaults.INSTANCE.m3349buttonColorsro_MJ88(ColorKt.getPurple(), Color.INSTANCE.m6624getWhite0d7_KjU(), 0L, 0L, composerStartRestartGroup, (ButtonDefaults.$stable << 12) | 54, 12);
                            ButtonElevation buttonElevationM3350buttonElevationR_JCAzs5 = ButtonDefaults.INSTANCE.m3350buttonElevationR_JCAzs(Dp.m9424constructorimpl(3.0f), 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, (ButtonDefaults.$stable << 15) | 6, 30);
                            Modifier modifierM2095width3ABfNKs6 = SizeKt.m2095width3ABfNKs(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(40.0f)), Dp.m9424constructorimpl(250.0f));
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -913064078, "CC(remember):JumpstartStartView.kt#9igjgp");
                            if ((i10 & 458752) == 131072) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!z3) {
                                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return JumpstartStartViewKt.JumpstartStartView$lambda$2$0$0$0(function7);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return JumpstartStartViewKt.JumpstartStartView$lambda$2$0$0$0(function7);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ButtonKt.Button((Function0) objRememberedValue, modifierM2095width3ABfNKs6, false, rectangleShape6, buttonColorsM3349buttonColorsro_MJ812, buttonElevationM3350buttonElevationR_JCAzs5, null, null, null, ComposableSingletons$JumpstartStartViewKt.INSTANCE.getLambda$1196894048$androidApp(), composerStartRestartGroup, 805309488, 452);
                            composerStartRestartGroup = composerStartRestartGroup;
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup.startReplaceGroup(1759923629);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        if (state == null) {
                            composerStartRestartGroup.startReplaceGroup(1760801549);
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup.startReplaceGroup(1760801549);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        stateFlow6 = stateFlow16;
                        function3 = function7;
                        function4 = function12;
                        stateFlow5 = stateFlow17;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return JumpstartStartViewKt.JumpstartStartView$lambda$3(z, firstName, stateFlow5, stateFlow6, function4, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                function2 = function1;
                if ((i3 & 74899) != 74898) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z2, i3 & 1)) {
                    composerStartRestartGroup.skipToGroupEnd();
                    stateFlow5 = stateFlow3;
                    stateFlow6 = stateFlow4;
                    function3 = function2;
                    function4 = function0;
                } else {
                    if (i11 != 0) {
                        stateFlow3 = null;
                    }
                    if (i4 != 0) {
                        stateFlow7 = null;
                    } else {
                        stateFlow7 = stateFlow4;
                    }
                    if (i6 != 0) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 407559019, "CC(remember):JumpstartStartView.kt#9igjgp");
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        function5 = (Function0) objRememberedValue3;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    } else {
                        function5 = function0;
                    }
                    if (i8 != 0) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 407560491, "CC(remember):JumpstartStartView.kt#9igjgp");
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        function6 = (Function0) objRememberedValue2;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    } else {
                        function6 = function2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1483373143, i3, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartView (JumpstartStartView.kt:36)");
                    }
                    if (stateFlow3 == null) {
                        composerStartRestartGroup.startReplaceGroup(-250486552);
                        composerStartRestartGroup.endReplaceGroup();
                        stateCollectAsState = null;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(407561785);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "37@1451L16");
                        stateCollectAsState = SnapshotStateKt.collectAsState(stateFlow3, null, composerStartRestartGroup, (i3 >> 6) & 14, 1);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    if (stateFlow7 == null) {
                        composerStartRestartGroup.startReplaceGroup(-250413144);
                        composerStartRestartGroup.endReplaceGroup();
                        state = null;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(407564153);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "38@1525L16");
                        State stateCollectAsState7 = SnapshotStateKt.collectAsState(stateFlow7, null, composerStartRestartGroup, (i3 >> 9) & 14, 1);
                        composerStartRestartGroup.endReplaceGroup();
                        state = stateCollectAsState7;
                    }
                    Modifier modifierM1455backgroundbw27NRU$default6 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ColorKt.getPrimaryBg(), null, 2, null);
                    Arrangement.HorizontalOrVertical center6 = Arrangement.INSTANCE.getCenter();
                    Alignment.Horizontal centerHorizontally11 = Alignment.INSTANCE.getCenterHorizontally();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy11 = ColumnKt.columnMeasurePolicy(center6, centerHorizontally11, composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode11 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap11 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier11 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1455backgroundbw27NRU$default6);
                    state2 = stateCollectAsState;
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    i10 = i3;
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
                    Composer composerM5689constructorimpl11 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl11, measurePolicyColumnMeasurePolicy11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl11, currentCompositionLocalMap11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl11, Integer.valueOf(iHashCode11), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl11, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl11, modifierMaterializeModifier11, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance11 = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 574082191, "C47@1771L2389:JumpstartStartView.kt#embway");
                    Alignment.Horizontal centerHorizontally12 = Alignment.INSTANCE.getCenterHorizontally();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Modifier.Companion companion6 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyColumnMeasurePolicy12 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally12, composerStartRestartGroup, 48);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode12 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap12 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier12 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion6);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor2);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    Composer composerM5689constructorimpl12 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl12, measurePolicyColumnMeasurePolicy12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl12, currentCompositionLocalMap12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl12, Integer.valueOf(iHashCode12), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl12, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl12, modifierMaterializeModifier12, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance12 = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1758606626, "C50@1866L52,52@1932L41,54@1987L240,62@2241L354:JumpstartStartView.kt#embway");
                    float fM9424constructorimpl6 = Dp.m9424constructorimpl(52.0f);
                    if (state2 != null) {
                        zBooleanValue = ((Boolean) state2.getValue()).booleanValue();
                    } else {
                        zBooleanValue = true;
                    }
                    function7 = function6;
                    StateFlow<Boolean> stateFlow18 = stateFlow7;
                    StateFlow<Boolean> stateFlow19 = stateFlow3;
                    final Function0 function13 = function5;
                    SmartIconKt.m11363SmartIconrwIm2Ao(fM9424constructorimpl6, zBooleanValue, 0.0f, 0L, composerStartRestartGroup, 6, 12);
                    SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(20.0f)), composerStartRestartGroup, 6);
                    TextKt.m4297TextNvy7gAk("Hi " + firstName + "!", PaddingKt.m2046paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(10.0f), 1, null), ColorKt.getMidGrey(), null, TextUnitKt.getSp(20), null, FontWeight.INSTANCE.getNormal(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 1597872, 0, 262056);
                    Modifier modifierM2048paddingqDBjuR0$default6 = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m9424constructorimpl(33.0f), 7, null);
                    if (state == null) {
                        str = "Ready to start an estimate?";
                    } else {
                        str = "Ready to start an estimate?";
                    }
                    TextKt.m4297TextNvy7gAk(str, modifierM2048paddingqDBjuR0$default6, ColorKt.getMidGrey(), null, TextUnitKt.getSp(15), null, FontWeight.INSTANCE.getNormal(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 1597872, 0, 262056);
                    composerStartRestartGroup = composerStartRestartGroup;
                    if (z) {
                        composerStartRestartGroup.startReplaceGroup(1759335063);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "74@2749L135,78@2933L40,82@3124L29,72@2653L598");
                        Shape rectangleShape7 = RectangleShapeKt.getRectangleShape();
                        ButtonColors buttonColorsM3349buttonColorsro_MJ813 = ButtonDefaults.INSTANCE.m3349buttonColorsro_MJ88(ColorKt.getPurple(), Color.INSTANCE.m6624getWhite0d7_KjU(), 0L, 0L, composerStartRestartGroup, (ButtonDefaults.$stable << 12) | 54, 12);
                        ButtonElevation buttonElevationM3350buttonElevationR_JCAzs6 = ButtonDefaults.INSTANCE.m3350buttonElevationR_JCAzs(Dp.m9424constructorimpl(3.0f), 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, (ButtonDefaults.$stable << 15) | 6, 30);
                        Modifier modifierM2095width3ABfNKs7 = SizeKt.m2095width3ABfNKs(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(40.0f)), Dp.m9424constructorimpl(250.0f));
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -913064078, "CC(remember):JumpstartStartView.kt#9igjgp");
                        if ((i10 & 458752) == 131072) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z3) {
                            objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return JumpstartStartViewKt.JumpstartStartView$lambda$2$0$0$0(function7);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return JumpstartStartViewKt.JumpstartStartView$lambda$2$0$0$0(function7);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ButtonKt.Button((Function0) objRememberedValue, modifierM2095width3ABfNKs7, false, rectangleShape7, buttonColorsM3349buttonColorsro_MJ813, buttonElevationM3350buttonElevationR_JCAzs6, null, null, null, ComposableSingletons$JumpstartStartViewKt.INSTANCE.getLambda$1196894048$androidApp(), composerStartRestartGroup, 805309488, 452);
                        composerStartRestartGroup = composerStartRestartGroup;
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(1759923629);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    if (state == null) {
                        composerStartRestartGroup.startReplaceGroup(1760801549);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(1760801549);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    stateFlow6 = stateFlow18;
                    function3 = function7;
                    function4 = function13;
                    stateFlow5 = stateFlow19;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return JumpstartStartViewKt.JumpstartStartView$lambda$3(z, firstName, stateFlow5, stateFlow6, function4, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            i8 = i2 & 32;
            if (i8 != 0) {
                if ((196608 & i) == 0) {
                    function2 = function1;
                    if (composerStartRestartGroup.changedInstance(function2)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i3 |= i9;
                }
                if ((i3 & 74899) != 74898) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z2, i3 & 1)) {
                    composerStartRestartGroup.skipToGroupEnd();
                    stateFlow5 = stateFlow3;
                    stateFlow6 = stateFlow4;
                    function3 = function2;
                    function4 = function0;
                } else {
                    if (i11 != 0) {
                        stateFlow3 = null;
                    }
                    if (i4 != 0) {
                        stateFlow7 = null;
                    } else {
                        stateFlow7 = stateFlow4;
                    }
                    if (i6 != 0) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 407559019, "CC(remember):JumpstartStartView.kt#9igjgp");
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        function5 = (Function0) objRememberedValue3;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    } else {
                        function5 = function0;
                    }
                    if (i8 != 0) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 407560491, "CC(remember):JumpstartStartView.kt#9igjgp");
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        function6 = (Function0) objRememberedValue2;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    } else {
                        function6 = function2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1483373143, i3, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartView (JumpstartStartView.kt:36)");
                    }
                    if (stateFlow3 == null) {
                        composerStartRestartGroup.startReplaceGroup(-250486552);
                        composerStartRestartGroup.endReplaceGroup();
                        stateCollectAsState = null;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(407561785);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "37@1451L16");
                        stateCollectAsState = SnapshotStateKt.collectAsState(stateFlow3, null, composerStartRestartGroup, (i3 >> 6) & 14, 1);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    if (stateFlow7 == null) {
                        composerStartRestartGroup.startReplaceGroup(-250413144);
                        composerStartRestartGroup.endReplaceGroup();
                        state = null;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(407564153);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "38@1525L16");
                        State stateCollectAsState8 = SnapshotStateKt.collectAsState(stateFlow7, null, composerStartRestartGroup, (i3 >> 9) & 14, 1);
                        composerStartRestartGroup.endReplaceGroup();
                        state = stateCollectAsState8;
                    }
                    Modifier modifierM1455backgroundbw27NRU$default7 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ColorKt.getPrimaryBg(), null, 2, null);
                    Arrangement.HorizontalOrVertical center7 = Arrangement.INSTANCE.getCenter();
                    Alignment.Horizontal centerHorizontally13 = Alignment.INSTANCE.getCenterHorizontally();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy13 = ColumnKt.columnMeasurePolicy(center7, centerHorizontally13, composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode13 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap13 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier13 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1455backgroundbw27NRU$default7);
                    state2 = stateCollectAsState;
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    i10 = i3;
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
                    Composer composerM5689constructorimpl13 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl13, measurePolicyColumnMeasurePolicy13, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl13, currentCompositionLocalMap13, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl13, Integer.valueOf(iHashCode13), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl13, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl13, modifierMaterializeModifier13, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance13 = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 574082191, "C47@1771L2389:JumpstartStartView.kt#embway");
                    Alignment.Horizontal centerHorizontally14 = Alignment.INSTANCE.getCenterHorizontally();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Modifier.Companion companion7 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyColumnMeasurePolicy14 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally14, composerStartRestartGroup, 48);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode14 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap14 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier14 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion7);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor2);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    Composer composerM5689constructorimpl14 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl14, measurePolicyColumnMeasurePolicy14, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl14, currentCompositionLocalMap14, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl14, Integer.valueOf(iHashCode14), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl14, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl14, modifierMaterializeModifier14, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance14 = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1758606626, "C50@1866L52,52@1932L41,54@1987L240,62@2241L354:JumpstartStartView.kt#embway");
                    float fM9424constructorimpl7 = Dp.m9424constructorimpl(52.0f);
                    if (state2 != null) {
                        zBooleanValue = ((Boolean) state2.getValue()).booleanValue();
                    } else {
                        zBooleanValue = true;
                    }
                    function7 = function6;
                    StateFlow<Boolean> stateFlow110 = stateFlow7;
                    StateFlow<Boolean> stateFlow111 = stateFlow3;
                    final Function0 function14 = function5;
                    SmartIconKt.m11363SmartIconrwIm2Ao(fM9424constructorimpl7, zBooleanValue, 0.0f, 0L, composerStartRestartGroup, 6, 12);
                    SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(20.0f)), composerStartRestartGroup, 6);
                    TextKt.m4297TextNvy7gAk("Hi " + firstName + "!", PaddingKt.m2046paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(10.0f), 1, null), ColorKt.getMidGrey(), null, TextUnitKt.getSp(20), null, FontWeight.INSTANCE.getNormal(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 1597872, 0, 262056);
                    Modifier modifierM2048paddingqDBjuR0$default7 = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m9424constructorimpl(33.0f), 7, null);
                    if (state == null) {
                        str = "Ready to start an estimate?";
                    } else {
                        str = "Ready to start an estimate?";
                    }
                    TextKt.m4297TextNvy7gAk(str, modifierM2048paddingqDBjuR0$default7, ColorKt.getMidGrey(), null, TextUnitKt.getSp(15), null, FontWeight.INSTANCE.getNormal(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 1597872, 0, 262056);
                    composerStartRestartGroup = composerStartRestartGroup;
                    if (z) {
                        composerStartRestartGroup.startReplaceGroup(1759335063);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "74@2749L135,78@2933L40,82@3124L29,72@2653L598");
                        Shape rectangleShape8 = RectangleShapeKt.getRectangleShape();
                        ButtonColors buttonColorsM3349buttonColorsro_MJ814 = ButtonDefaults.INSTANCE.m3349buttonColorsro_MJ88(ColorKt.getPurple(), Color.INSTANCE.m6624getWhite0d7_KjU(), 0L, 0L, composerStartRestartGroup, (ButtonDefaults.$stable << 12) | 54, 12);
                        ButtonElevation buttonElevationM3350buttonElevationR_JCAzs7 = ButtonDefaults.INSTANCE.m3350buttonElevationR_JCAzs(Dp.m9424constructorimpl(3.0f), 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, (ButtonDefaults.$stable << 15) | 6, 30);
                        Modifier modifierM2095width3ABfNKs8 = SizeKt.m2095width3ABfNKs(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(40.0f)), Dp.m9424constructorimpl(250.0f));
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -913064078, "CC(remember):JumpstartStartView.kt#9igjgp");
                        if ((i10 & 458752) == 131072) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z3) {
                            objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return JumpstartStartViewKt.JumpstartStartView$lambda$2$0$0$0(function7);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return JumpstartStartViewKt.JumpstartStartView$lambda$2$0$0$0(function7);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ButtonKt.Button((Function0) objRememberedValue, modifierM2095width3ABfNKs8, false, rectangleShape8, buttonColorsM3349buttonColorsro_MJ814, buttonElevationM3350buttonElevationR_JCAzs7, null, null, null, ComposableSingletons$JumpstartStartViewKt.INSTANCE.getLambda$1196894048$androidApp(), composerStartRestartGroup, 805309488, 452);
                        composerStartRestartGroup = composerStartRestartGroup;
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(1759923629);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    if (state == null) {
                        composerStartRestartGroup.startReplaceGroup(1760801549);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(1760801549);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    stateFlow6 = stateFlow110;
                    function3 = function7;
                    function4 = function14;
                    stateFlow5 = stateFlow111;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return JumpstartStartViewKt.JumpstartStartView$lambda$3(z, firstName, stateFlow5, stateFlow6, function4, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            function2 = function1;
            if ((i3 & 74899) != 74898) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z2, i3 & 1)) {
                composerStartRestartGroup.skipToGroupEnd();
                stateFlow5 = stateFlow3;
                stateFlow6 = stateFlow4;
                function3 = function2;
                function4 = function0;
            } else {
                if (i11 != 0) {
                    stateFlow3 = null;
                }
                if (i4 != 0) {
                    stateFlow7 = null;
                } else {
                    stateFlow7 = stateFlow4;
                }
                if (i6 != 0) {
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 407559019, "CC(remember):JumpstartStartView.kt#9igjgp");
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    function5 = (Function0) objRememberedValue3;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                } else {
                    function5 = function0;
                }
                if (i8 != 0) {
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 407560491, "CC(remember):JumpstartStartView.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    function6 = (Function0) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                } else {
                    function6 = function2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1483373143, i3, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartView (JumpstartStartView.kt:36)");
                }
                if (stateFlow3 == null) {
                    composerStartRestartGroup.startReplaceGroup(-250486552);
                    composerStartRestartGroup.endReplaceGroup();
                    stateCollectAsState = null;
                } else {
                    composerStartRestartGroup.startReplaceGroup(407561785);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "37@1451L16");
                    stateCollectAsState = SnapshotStateKt.collectAsState(stateFlow3, null, composerStartRestartGroup, (i3 >> 6) & 14, 1);
                    composerStartRestartGroup.endReplaceGroup();
                }
                if (stateFlow7 == null) {
                    composerStartRestartGroup.startReplaceGroup(-250413144);
                    composerStartRestartGroup.endReplaceGroup();
                    state = null;
                } else {
                    composerStartRestartGroup.startReplaceGroup(407564153);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "38@1525L16");
                    State stateCollectAsState9 = SnapshotStateKt.collectAsState(stateFlow7, null, composerStartRestartGroup, (i3 >> 9) & 14, 1);
                    composerStartRestartGroup.endReplaceGroup();
                    state = stateCollectAsState9;
                }
                Modifier modifierM1455backgroundbw27NRU$default8 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ColorKt.getPrimaryBg(), null, 2, null);
                Arrangement.HorizontalOrVertical center8 = Arrangement.INSTANCE.getCenter();
                Alignment.Horizontal centerHorizontally15 = Alignment.INSTANCE.getCenterHorizontally();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy15 = ColumnKt.columnMeasurePolicy(center8, centerHorizontally15, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode15 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap15 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier15 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1455backgroundbw27NRU$default8);
                state2 = stateCollectAsState;
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                i10 = i3;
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
                Composer composerM5689constructorimpl15 = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl15, measurePolicyColumnMeasurePolicy15, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl15, currentCompositionLocalMap15, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl15, Integer.valueOf(iHashCode15), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl15, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl15, modifierMaterializeModifier15, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance15 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 574082191, "C47@1771L2389:JumpstartStartView.kt#embway");
                Alignment.Horizontal centerHorizontally16 = Alignment.INSTANCE.getCenterHorizontally();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Modifier.Companion companion8 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy16 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally16, composerStartRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode16 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap16 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier16 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion8);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM5689constructorimpl16 = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl16, measurePolicyColumnMeasurePolicy16, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl16, currentCompositionLocalMap16, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl16, Integer.valueOf(iHashCode16), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl16, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl16, modifierMaterializeModifier16, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance16 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1758606626, "C50@1866L52,52@1932L41,54@1987L240,62@2241L354:JumpstartStartView.kt#embway");
                float fM9424constructorimpl8 = Dp.m9424constructorimpl(52.0f);
                if (state2 != null) {
                    zBooleanValue = ((Boolean) state2.getValue()).booleanValue();
                } else {
                    zBooleanValue = true;
                }
                function7 = function6;
                StateFlow<Boolean> stateFlow112 = stateFlow7;
                StateFlow<Boolean> stateFlow113 = stateFlow3;
                final Function0 function15 = function5;
                SmartIconKt.m11363SmartIconrwIm2Ao(fM9424constructorimpl8, zBooleanValue, 0.0f, 0L, composerStartRestartGroup, 6, 12);
                SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(20.0f)), composerStartRestartGroup, 6);
                TextKt.m4297TextNvy7gAk("Hi " + firstName + "!", PaddingKt.m2046paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(10.0f), 1, null), ColorKt.getMidGrey(), null, TextUnitKt.getSp(20), null, FontWeight.INSTANCE.getNormal(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 1597872, 0, 262056);
                Modifier modifierM2048paddingqDBjuR0$default8 = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m9424constructorimpl(33.0f), 7, null);
                if (state == null) {
                    str = "Ready to start an estimate?";
                } else {
                    str = "Ready to start an estimate?";
                }
                TextKt.m4297TextNvy7gAk(str, modifierM2048paddingqDBjuR0$default8, ColorKt.getMidGrey(), null, TextUnitKt.getSp(15), null, FontWeight.INSTANCE.getNormal(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 1597872, 0, 262056);
                composerStartRestartGroup = composerStartRestartGroup;
                if (z) {
                    composerStartRestartGroup.startReplaceGroup(1759335063);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "74@2749L135,78@2933L40,82@3124L29,72@2653L598");
                    Shape rectangleShape9 = RectangleShapeKt.getRectangleShape();
                    ButtonColors buttonColorsM3349buttonColorsro_MJ815 = ButtonDefaults.INSTANCE.m3349buttonColorsro_MJ88(ColorKt.getPurple(), Color.INSTANCE.m6624getWhite0d7_KjU(), 0L, 0L, composerStartRestartGroup, (ButtonDefaults.$stable << 12) | 54, 12);
                    ButtonElevation buttonElevationM3350buttonElevationR_JCAzs8 = ButtonDefaults.INSTANCE.m3350buttonElevationR_JCAzs(Dp.m9424constructorimpl(3.0f), 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, (ButtonDefaults.$stable << 15) | 6, 30);
                    Modifier modifierM2095width3ABfNKs9 = SizeKt.m2095width3ABfNKs(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(40.0f)), Dp.m9424constructorimpl(250.0f));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -913064078, "CC(remember):JumpstartStartView.kt#9igjgp");
                    if ((i10 & 458752) == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z3) {
                        objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return JumpstartStartViewKt.JumpstartStartView$lambda$2$0$0$0(function7);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return JumpstartStartViewKt.JumpstartStartView$lambda$2$0$0$0(function7);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ButtonKt.Button((Function0) objRememberedValue, modifierM2095width3ABfNKs9, false, rectangleShape9, buttonColorsM3349buttonColorsro_MJ815, buttonElevationM3350buttonElevationR_JCAzs8, null, null, null, ComposableSingletons$JumpstartStartViewKt.INSTANCE.getLambda$1196894048$androidApp(), composerStartRestartGroup, 805309488, 452);
                    composerStartRestartGroup = composerStartRestartGroup;
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(1759923629);
                    composerStartRestartGroup.endReplaceGroup();
                }
                if (state == null) {
                    composerStartRestartGroup.startReplaceGroup(1760801549);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(1760801549);
                    composerStartRestartGroup.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                stateFlow6 = stateFlow112;
                function3 = function7;
                function4 = function15;
                stateFlow5 = stateFlow113;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return JumpstartStartViewKt.JumpstartStartView$lambda$3(z, firstName, stateFlow5, stateFlow6, function4, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        stateFlow3 = stateFlow;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                stateFlow4 = stateFlow2;
                if (composerStartRestartGroup.changedInstance(stateFlow4)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    if (composerStartRestartGroup.changedInstance(function0)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 32;
                if (i8 != 0) {
                    if ((196608 & i) == 0) {
                        function2 = function1;
                        if (composerStartRestartGroup.changedInstance(function2)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i3 |= i9;
                    }
                    if ((i3 & 74899) != 74898) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z2, i3 & 1)) {
                        composerStartRestartGroup.skipToGroupEnd();
                        stateFlow5 = stateFlow3;
                        stateFlow6 = stateFlow4;
                        function3 = function2;
                        function4 = function0;
                    } else {
                        if (i11 != 0) {
                            stateFlow3 = null;
                        }
                        if (i4 != 0) {
                            stateFlow7 = null;
                        } else {
                            stateFlow7 = stateFlow4;
                        }
                        if (i6 != 0) {
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 407559019, "CC(remember):JumpstartStartView.kt#9igjgp");
                            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            }
                            function5 = (Function0) objRememberedValue3;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        } else {
                            function5 = function0;
                        }
                        if (i8 != 0) {
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 407560491, "CC(remember):JumpstartStartView.kt#9igjgp");
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            function6 = (Function0) objRememberedValue2;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        } else {
                            function6 = function2;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1483373143, i3, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartView (JumpstartStartView.kt:36)");
                        }
                        if (stateFlow3 == null) {
                            composerStartRestartGroup.startReplaceGroup(-250486552);
                            composerStartRestartGroup.endReplaceGroup();
                            stateCollectAsState = null;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(407561785);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "37@1451L16");
                            stateCollectAsState = SnapshotStateKt.collectAsState(stateFlow3, null, composerStartRestartGroup, (i3 >> 6) & 14, 1);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        if (stateFlow7 == null) {
                            composerStartRestartGroup.startReplaceGroup(-250413144);
                            composerStartRestartGroup.endReplaceGroup();
                            state = null;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(407564153);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "38@1525L16");
                            State stateCollectAsState10 = SnapshotStateKt.collectAsState(stateFlow7, null, composerStartRestartGroup, (i3 >> 9) & 14, 1);
                            composerStartRestartGroup.endReplaceGroup();
                            state = stateCollectAsState10;
                        }
                        Modifier modifierM1455backgroundbw27NRU$default9 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ColorKt.getPrimaryBg(), null, 2, null);
                        Arrangement.HorizontalOrVertical center9 = Arrangement.INSTANCE.getCenter();
                        Alignment.Horizontal centerHorizontally17 = Alignment.INSTANCE.getCenterHorizontally();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy17 = ColumnKt.columnMeasurePolicy(center9, centerHorizontally17, composerStartRestartGroup, 54);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode17 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap17 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier17 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1455backgroundbw27NRU$default9);
                        state2 = stateCollectAsState;
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        i10 = i3;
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
                        Composer composerM5689constructorimpl17 = Updater.m5689constructorimpl(composerStartRestartGroup);
                        Updater.m5697setimpl(composerM5689constructorimpl17, measurePolicyColumnMeasurePolicy17, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl17, currentCompositionLocalMap17, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl17, Integer.valueOf(iHashCode17), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl17, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl17, modifierMaterializeModifier17, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance17 = ColumnScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 574082191, "C47@1771L2389:JumpstartStartView.kt#embway");
                        Alignment.Horizontal centerHorizontally18 = Alignment.INSTANCE.getCenterHorizontally();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Modifier.Companion companion9 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyColumnMeasurePolicy18 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally18, composerStartRestartGroup, 48);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode18 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap18 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier18 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion9);
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor2);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        Composer composerM5689constructorimpl18 = Updater.m5689constructorimpl(composerStartRestartGroup);
                        Updater.m5697setimpl(composerM5689constructorimpl18, measurePolicyColumnMeasurePolicy18, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl18, currentCompositionLocalMap18, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl18, Integer.valueOf(iHashCode18), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl18, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl18, modifierMaterializeModifier18, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance18 = ColumnScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1758606626, "C50@1866L52,52@1932L41,54@1987L240,62@2241L354:JumpstartStartView.kt#embway");
                        float fM9424constructorimpl9 = Dp.m9424constructorimpl(52.0f);
                        if (state2 != null) {
                            zBooleanValue = ((Boolean) state2.getValue()).booleanValue();
                        } else {
                            zBooleanValue = true;
                        }
                        function7 = function6;
                        StateFlow<Boolean> stateFlow114 = stateFlow7;
                        StateFlow<Boolean> stateFlow115 = stateFlow3;
                        final Function0 function16 = function5;
                        SmartIconKt.m11363SmartIconrwIm2Ao(fM9424constructorimpl9, zBooleanValue, 0.0f, 0L, composerStartRestartGroup, 6, 12);
                        SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(20.0f)), composerStartRestartGroup, 6);
                        TextKt.m4297TextNvy7gAk("Hi " + firstName + "!", PaddingKt.m2046paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(10.0f), 1, null), ColorKt.getMidGrey(), null, TextUnitKt.getSp(20), null, FontWeight.INSTANCE.getNormal(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 1597872, 0, 262056);
                        Modifier modifierM2048paddingqDBjuR0$default9 = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m9424constructorimpl(33.0f), 7, null);
                        if (state == null) {
                            str = "Ready to start an estimate?";
                        } else {
                            str = "Ready to start an estimate?";
                        }
                        TextKt.m4297TextNvy7gAk(str, modifierM2048paddingqDBjuR0$default9, ColorKt.getMidGrey(), null, TextUnitKt.getSp(15), null, FontWeight.INSTANCE.getNormal(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 1597872, 0, 262056);
                        composerStartRestartGroup = composerStartRestartGroup;
                        if (z) {
                            composerStartRestartGroup.startReplaceGroup(1759335063);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "74@2749L135,78@2933L40,82@3124L29,72@2653L598");
                            Shape rectangleShape10 = RectangleShapeKt.getRectangleShape();
                            ButtonColors buttonColorsM3349buttonColorsro_MJ816 = ButtonDefaults.INSTANCE.m3349buttonColorsro_MJ88(ColorKt.getPurple(), Color.INSTANCE.m6624getWhite0d7_KjU(), 0L, 0L, composerStartRestartGroup, (ButtonDefaults.$stable << 12) | 54, 12);
                            ButtonElevation buttonElevationM3350buttonElevationR_JCAzs9 = ButtonDefaults.INSTANCE.m3350buttonElevationR_JCAzs(Dp.m9424constructorimpl(3.0f), 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, (ButtonDefaults.$stable << 15) | 6, 30);
                            Modifier modifierM2095width3ABfNKs10 = SizeKt.m2095width3ABfNKs(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(40.0f)), Dp.m9424constructorimpl(250.0f));
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -913064078, "CC(remember):JumpstartStartView.kt#9igjgp");
                            if ((i10 & 458752) == 131072) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!z3) {
                                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return JumpstartStartViewKt.JumpstartStartView$lambda$2$0$0$0(function7);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return JumpstartStartViewKt.JumpstartStartView$lambda$2$0$0$0(function7);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ButtonKt.Button((Function0) objRememberedValue, modifierM2095width3ABfNKs10, false, rectangleShape10, buttonColorsM3349buttonColorsro_MJ816, buttonElevationM3350buttonElevationR_JCAzs9, null, null, null, ComposableSingletons$JumpstartStartViewKt.INSTANCE.getLambda$1196894048$androidApp(), composerStartRestartGroup, 805309488, 452);
                            composerStartRestartGroup = composerStartRestartGroup;
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup.startReplaceGroup(1759923629);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        if (state == null) {
                            composerStartRestartGroup.startReplaceGroup(1760801549);
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup.startReplaceGroup(1760801549);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        stateFlow6 = stateFlow114;
                        function3 = function7;
                        function4 = function16;
                        stateFlow5 = stateFlow115;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return JumpstartStartViewKt.JumpstartStartView$lambda$3(z, firstName, stateFlow5, stateFlow6, function4, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                function2 = function1;
                if ((i3 & 74899) != 74898) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z2, i3 & 1)) {
                    composerStartRestartGroup.skipToGroupEnd();
                    stateFlow5 = stateFlow3;
                    stateFlow6 = stateFlow4;
                    function3 = function2;
                    function4 = function0;
                } else {
                    if (i11 != 0) {
                        stateFlow3 = null;
                    }
                    if (i4 != 0) {
                        stateFlow7 = null;
                    } else {
                        stateFlow7 = stateFlow4;
                    }
                    if (i6 != 0) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 407559019, "CC(remember):JumpstartStartView.kt#9igjgp");
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        function5 = (Function0) objRememberedValue3;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    } else {
                        function5 = function0;
                    }
                    if (i8 != 0) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 407560491, "CC(remember):JumpstartStartView.kt#9igjgp");
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        function6 = (Function0) objRememberedValue2;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    } else {
                        function6 = function2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1483373143, i3, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartView (JumpstartStartView.kt:36)");
                    }
                    if (stateFlow3 == null) {
                        composerStartRestartGroup.startReplaceGroup(-250486552);
                        composerStartRestartGroup.endReplaceGroup();
                        stateCollectAsState = null;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(407561785);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "37@1451L16");
                        stateCollectAsState = SnapshotStateKt.collectAsState(stateFlow3, null, composerStartRestartGroup, (i3 >> 6) & 14, 1);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    if (stateFlow7 == null) {
                        composerStartRestartGroup.startReplaceGroup(-250413144);
                        composerStartRestartGroup.endReplaceGroup();
                        state = null;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(407564153);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "38@1525L16");
                        State stateCollectAsState11 = SnapshotStateKt.collectAsState(stateFlow7, null, composerStartRestartGroup, (i3 >> 9) & 14, 1);
                        composerStartRestartGroup.endReplaceGroup();
                        state = stateCollectAsState11;
                    }
                    Modifier modifierM1455backgroundbw27NRU$default10 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ColorKt.getPrimaryBg(), null, 2, null);
                    Arrangement.HorizontalOrVertical center10 = Arrangement.INSTANCE.getCenter();
                    Alignment.Horizontal centerHorizontally19 = Alignment.INSTANCE.getCenterHorizontally();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy19 = ColumnKt.columnMeasurePolicy(center10, centerHorizontally19, composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode19 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap19 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier19 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1455backgroundbw27NRU$default10);
                    state2 = stateCollectAsState;
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    i10 = i3;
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
                    Composer composerM5689constructorimpl19 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl19, measurePolicyColumnMeasurePolicy19, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl19, currentCompositionLocalMap19, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl19, Integer.valueOf(iHashCode19), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl19, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl19, modifierMaterializeModifier19, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance19 = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 574082191, "C47@1771L2389:JumpstartStartView.kt#embway");
                    Alignment.Horizontal centerHorizontally110 = Alignment.INSTANCE.getCenterHorizontally();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Modifier.Companion companion10 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyColumnMeasurePolicy110 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally110, composerStartRestartGroup, 48);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode110 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap110 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier110 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion10);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor2);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    Composer composerM5689constructorimpl110 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl110, measurePolicyColumnMeasurePolicy110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl110, currentCompositionLocalMap110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl110, Integer.valueOf(iHashCode110), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl110, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl110, modifierMaterializeModifier110, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance110 = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1758606626, "C50@1866L52,52@1932L41,54@1987L240,62@2241L354:JumpstartStartView.kt#embway");
                    float fM9424constructorimpl10 = Dp.m9424constructorimpl(52.0f);
                    if (state2 != null) {
                        zBooleanValue = ((Boolean) state2.getValue()).booleanValue();
                    } else {
                        zBooleanValue = true;
                    }
                    function7 = function6;
                    StateFlow<Boolean> stateFlow116 = stateFlow7;
                    StateFlow<Boolean> stateFlow117 = stateFlow3;
                    final Function0 function17 = function5;
                    SmartIconKt.m11363SmartIconrwIm2Ao(fM9424constructorimpl10, zBooleanValue, 0.0f, 0L, composerStartRestartGroup, 6, 12);
                    SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(20.0f)), composerStartRestartGroup, 6);
                    TextKt.m4297TextNvy7gAk("Hi " + firstName + "!", PaddingKt.m2046paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(10.0f), 1, null), ColorKt.getMidGrey(), null, TextUnitKt.getSp(20), null, FontWeight.INSTANCE.getNormal(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 1597872, 0, 262056);
                    Modifier modifierM2048paddingqDBjuR0$default10 = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m9424constructorimpl(33.0f), 7, null);
                    if (state == null) {
                        str = "Ready to start an estimate?";
                    } else {
                        str = "Ready to start an estimate?";
                    }
                    TextKt.m4297TextNvy7gAk(str, modifierM2048paddingqDBjuR0$default10, ColorKt.getMidGrey(), null, TextUnitKt.getSp(15), null, FontWeight.INSTANCE.getNormal(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 1597872, 0, 262056);
                    composerStartRestartGroup = composerStartRestartGroup;
                    if (z) {
                        composerStartRestartGroup.startReplaceGroup(1759335063);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "74@2749L135,78@2933L40,82@3124L29,72@2653L598");
                        Shape rectangleShape11 = RectangleShapeKt.getRectangleShape();
                        ButtonColors buttonColorsM3349buttonColorsro_MJ817 = ButtonDefaults.INSTANCE.m3349buttonColorsro_MJ88(ColorKt.getPurple(), Color.INSTANCE.m6624getWhite0d7_KjU(), 0L, 0L, composerStartRestartGroup, (ButtonDefaults.$stable << 12) | 54, 12);
                        ButtonElevation buttonElevationM3350buttonElevationR_JCAzs10 = ButtonDefaults.INSTANCE.m3350buttonElevationR_JCAzs(Dp.m9424constructorimpl(3.0f), 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, (ButtonDefaults.$stable << 15) | 6, 30);
                        Modifier modifierM2095width3ABfNKs11 = SizeKt.m2095width3ABfNKs(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(40.0f)), Dp.m9424constructorimpl(250.0f));
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -913064078, "CC(remember):JumpstartStartView.kt#9igjgp");
                        if ((i10 & 458752) == 131072) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z3) {
                            objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return JumpstartStartViewKt.JumpstartStartView$lambda$2$0$0$0(function7);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return JumpstartStartViewKt.JumpstartStartView$lambda$2$0$0$0(function7);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ButtonKt.Button((Function0) objRememberedValue, modifierM2095width3ABfNKs11, false, rectangleShape11, buttonColorsM3349buttonColorsro_MJ817, buttonElevationM3350buttonElevationR_JCAzs10, null, null, null, ComposableSingletons$JumpstartStartViewKt.INSTANCE.getLambda$1196894048$androidApp(), composerStartRestartGroup, 805309488, 452);
                        composerStartRestartGroup = composerStartRestartGroup;
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(1759923629);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    if (state == null) {
                        composerStartRestartGroup.startReplaceGroup(1760801549);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(1760801549);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    stateFlow6 = stateFlow116;
                    function3 = function7;
                    function4 = function17;
                    stateFlow5 = stateFlow117;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return JumpstartStartViewKt.JumpstartStartView$lambda$3(z, firstName, stateFlow5, stateFlow6, function4, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            i8 = i2 & 32;
            if (i8 != 0) {
                if ((196608 & i) == 0) {
                    function2 = function1;
                    if (composerStartRestartGroup.changedInstance(function2)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i3 |= i9;
                }
                if ((i3 & 74899) != 74898) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z2, i3 & 1)) {
                    composerStartRestartGroup.skipToGroupEnd();
                    stateFlow5 = stateFlow3;
                    stateFlow6 = stateFlow4;
                    function3 = function2;
                    function4 = function0;
                } else {
                    if (i11 != 0) {
                        stateFlow3 = null;
                    }
                    if (i4 != 0) {
                        stateFlow7 = null;
                    } else {
                        stateFlow7 = stateFlow4;
                    }
                    if (i6 != 0) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 407559019, "CC(remember):JumpstartStartView.kt#9igjgp");
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        function5 = (Function0) objRememberedValue3;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    } else {
                        function5 = function0;
                    }
                    if (i8 != 0) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 407560491, "CC(remember):JumpstartStartView.kt#9igjgp");
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        function6 = (Function0) objRememberedValue2;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    } else {
                        function6 = function2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1483373143, i3, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartView (JumpstartStartView.kt:36)");
                    }
                    if (stateFlow3 == null) {
                        composerStartRestartGroup.startReplaceGroup(-250486552);
                        composerStartRestartGroup.endReplaceGroup();
                        stateCollectAsState = null;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(407561785);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "37@1451L16");
                        stateCollectAsState = SnapshotStateKt.collectAsState(stateFlow3, null, composerStartRestartGroup, (i3 >> 6) & 14, 1);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    if (stateFlow7 == null) {
                        composerStartRestartGroup.startReplaceGroup(-250413144);
                        composerStartRestartGroup.endReplaceGroup();
                        state = null;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(407564153);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "38@1525L16");
                        State stateCollectAsState12 = SnapshotStateKt.collectAsState(stateFlow7, null, composerStartRestartGroup, (i3 >> 9) & 14, 1);
                        composerStartRestartGroup.endReplaceGroup();
                        state = stateCollectAsState12;
                    }
                    Modifier modifierM1455backgroundbw27NRU$default11 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ColorKt.getPrimaryBg(), null, 2, null);
                    Arrangement.HorizontalOrVertical center11 = Arrangement.INSTANCE.getCenter();
                    Alignment.Horizontal centerHorizontally111 = Alignment.INSTANCE.getCenterHorizontally();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy111 = ColumnKt.columnMeasurePolicy(center11, centerHorizontally111, composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode111 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap111 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier111 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1455backgroundbw27NRU$default11);
                    state2 = stateCollectAsState;
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    i10 = i3;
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
                    Composer composerM5689constructorimpl111 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl111, measurePolicyColumnMeasurePolicy111, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl111, currentCompositionLocalMap111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl111, Integer.valueOf(iHashCode111), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl111, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl111, modifierMaterializeModifier111, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance111 = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 574082191, "C47@1771L2389:JumpstartStartView.kt#embway");
                    Alignment.Horizontal centerHorizontally112 = Alignment.INSTANCE.getCenterHorizontally();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Modifier.Companion companion11 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyColumnMeasurePolicy112 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally112, composerStartRestartGroup, 48);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode112 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap112 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier112 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion11);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor2);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    Composer composerM5689constructorimpl112 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl112, measurePolicyColumnMeasurePolicy112, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl112, currentCompositionLocalMap112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl112, Integer.valueOf(iHashCode112), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl112, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl112, modifierMaterializeModifier112, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance112 = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1758606626, "C50@1866L52,52@1932L41,54@1987L240,62@2241L354:JumpstartStartView.kt#embway");
                    float fM9424constructorimpl11 = Dp.m9424constructorimpl(52.0f);
                    if (state2 != null) {
                        zBooleanValue = ((Boolean) state2.getValue()).booleanValue();
                    } else {
                        zBooleanValue = true;
                    }
                    function7 = function6;
                    StateFlow<Boolean> stateFlow118 = stateFlow7;
                    StateFlow<Boolean> stateFlow119 = stateFlow3;
                    final Function0 function18 = function5;
                    SmartIconKt.m11363SmartIconrwIm2Ao(fM9424constructorimpl11, zBooleanValue, 0.0f, 0L, composerStartRestartGroup, 6, 12);
                    SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(20.0f)), composerStartRestartGroup, 6);
                    TextKt.m4297TextNvy7gAk("Hi " + firstName + "!", PaddingKt.m2046paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(10.0f), 1, null), ColorKt.getMidGrey(), null, TextUnitKt.getSp(20), null, FontWeight.INSTANCE.getNormal(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 1597872, 0, 262056);
                    Modifier modifierM2048paddingqDBjuR0$default11 = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m9424constructorimpl(33.0f), 7, null);
                    if (state == null) {
                        str = "Ready to start an estimate?";
                    } else {
                        str = "Ready to start an estimate?";
                    }
                    TextKt.m4297TextNvy7gAk(str, modifierM2048paddingqDBjuR0$default11, ColorKt.getMidGrey(), null, TextUnitKt.getSp(15), null, FontWeight.INSTANCE.getNormal(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 1597872, 0, 262056);
                    composerStartRestartGroup = composerStartRestartGroup;
                    if (z) {
                        composerStartRestartGroup.startReplaceGroup(1759335063);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "74@2749L135,78@2933L40,82@3124L29,72@2653L598");
                        Shape rectangleShape12 = RectangleShapeKt.getRectangleShape();
                        ButtonColors buttonColorsM3349buttonColorsro_MJ818 = ButtonDefaults.INSTANCE.m3349buttonColorsro_MJ88(ColorKt.getPurple(), Color.INSTANCE.m6624getWhite0d7_KjU(), 0L, 0L, composerStartRestartGroup, (ButtonDefaults.$stable << 12) | 54, 12);
                        ButtonElevation buttonElevationM3350buttonElevationR_JCAzs11 = ButtonDefaults.INSTANCE.m3350buttonElevationR_JCAzs(Dp.m9424constructorimpl(3.0f), 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, (ButtonDefaults.$stable << 15) | 6, 30);
                        Modifier modifierM2095width3ABfNKs12 = SizeKt.m2095width3ABfNKs(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(40.0f)), Dp.m9424constructorimpl(250.0f));
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -913064078, "CC(remember):JumpstartStartView.kt#9igjgp");
                        if ((i10 & 458752) == 131072) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z3) {
                            objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return JumpstartStartViewKt.JumpstartStartView$lambda$2$0$0$0(function7);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return JumpstartStartViewKt.JumpstartStartView$lambda$2$0$0$0(function7);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ButtonKt.Button((Function0) objRememberedValue, modifierM2095width3ABfNKs12, false, rectangleShape12, buttonColorsM3349buttonColorsro_MJ818, buttonElevationM3350buttonElevationR_JCAzs11, null, null, null, ComposableSingletons$JumpstartStartViewKt.INSTANCE.getLambda$1196894048$androidApp(), composerStartRestartGroup, 805309488, 452);
                        composerStartRestartGroup = composerStartRestartGroup;
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(1759923629);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    if (state == null) {
                        composerStartRestartGroup.startReplaceGroup(1760801549);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(1760801549);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    stateFlow6 = stateFlow118;
                    function3 = function7;
                    function4 = function18;
                    stateFlow5 = stateFlow119;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return JumpstartStartViewKt.JumpstartStartView$lambda$3(z, firstName, stateFlow5, stateFlow6, function4, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            function2 = function1;
            if ((i3 & 74899) != 74898) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z2, i3 & 1)) {
                composerStartRestartGroup.skipToGroupEnd();
                stateFlow5 = stateFlow3;
                stateFlow6 = stateFlow4;
                function3 = function2;
                function4 = function0;
            } else {
                if (i11 != 0) {
                    stateFlow3 = null;
                }
                if (i4 != 0) {
                    stateFlow7 = null;
                } else {
                    stateFlow7 = stateFlow4;
                }
                if (i6 != 0) {
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 407559019, "CC(remember):JumpstartStartView.kt#9igjgp");
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    function5 = (Function0) objRememberedValue3;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                } else {
                    function5 = function0;
                }
                if (i8 != 0) {
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 407560491, "CC(remember):JumpstartStartView.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    function6 = (Function0) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                } else {
                    function6 = function2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1483373143, i3, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartView (JumpstartStartView.kt:36)");
                }
                if (stateFlow3 == null) {
                    composerStartRestartGroup.startReplaceGroup(-250486552);
                    composerStartRestartGroup.endReplaceGroup();
                    stateCollectAsState = null;
                } else {
                    composerStartRestartGroup.startReplaceGroup(407561785);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "37@1451L16");
                    stateCollectAsState = SnapshotStateKt.collectAsState(stateFlow3, null, composerStartRestartGroup, (i3 >> 6) & 14, 1);
                    composerStartRestartGroup.endReplaceGroup();
                }
                if (stateFlow7 == null) {
                    composerStartRestartGroup.startReplaceGroup(-250413144);
                    composerStartRestartGroup.endReplaceGroup();
                    state = null;
                } else {
                    composerStartRestartGroup.startReplaceGroup(407564153);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "38@1525L16");
                    State stateCollectAsState13 = SnapshotStateKt.collectAsState(stateFlow7, null, composerStartRestartGroup, (i3 >> 9) & 14, 1);
                    composerStartRestartGroup.endReplaceGroup();
                    state = stateCollectAsState13;
                }
                Modifier modifierM1455backgroundbw27NRU$default12 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ColorKt.getPrimaryBg(), null, 2, null);
                Arrangement.HorizontalOrVertical center12 = Arrangement.INSTANCE.getCenter();
                Alignment.Horizontal centerHorizontally113 = Alignment.INSTANCE.getCenterHorizontally();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy113 = ColumnKt.columnMeasurePolicy(center12, centerHorizontally113, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode113 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap113 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier113 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1455backgroundbw27NRU$default12);
                state2 = stateCollectAsState;
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                i10 = i3;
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
                Composer composerM5689constructorimpl113 = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl113, measurePolicyColumnMeasurePolicy113, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl113, currentCompositionLocalMap113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl113, Integer.valueOf(iHashCode113), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl113, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl113, modifierMaterializeModifier113, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance113 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 574082191, "C47@1771L2389:JumpstartStartView.kt#embway");
                Alignment.Horizontal centerHorizontally114 = Alignment.INSTANCE.getCenterHorizontally();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Modifier.Companion companion12 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy114 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally114, composerStartRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode114 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap114 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier114 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion12);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM5689constructorimpl114 = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl114, measurePolicyColumnMeasurePolicy114, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl114, currentCompositionLocalMap114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl114, Integer.valueOf(iHashCode114), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl114, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl114, modifierMaterializeModifier114, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance114 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1758606626, "C50@1866L52,52@1932L41,54@1987L240,62@2241L354:JumpstartStartView.kt#embway");
                float fM9424constructorimpl12 = Dp.m9424constructorimpl(52.0f);
                if (state2 != null) {
                    zBooleanValue = ((Boolean) state2.getValue()).booleanValue();
                } else {
                    zBooleanValue = true;
                }
                function7 = function6;
                StateFlow<Boolean> stateFlow1110 = stateFlow7;
                StateFlow<Boolean> stateFlow1111 = stateFlow3;
                final Function0 function19 = function5;
                SmartIconKt.m11363SmartIconrwIm2Ao(fM9424constructorimpl12, zBooleanValue, 0.0f, 0L, composerStartRestartGroup, 6, 12);
                SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(20.0f)), composerStartRestartGroup, 6);
                TextKt.m4297TextNvy7gAk("Hi " + firstName + "!", PaddingKt.m2046paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(10.0f), 1, null), ColorKt.getMidGrey(), null, TextUnitKt.getSp(20), null, FontWeight.INSTANCE.getNormal(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 1597872, 0, 262056);
                Modifier modifierM2048paddingqDBjuR0$default12 = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m9424constructorimpl(33.0f), 7, null);
                if (state == null) {
                    str = "Ready to start an estimate?";
                } else {
                    str = "Ready to start an estimate?";
                }
                TextKt.m4297TextNvy7gAk(str, modifierM2048paddingqDBjuR0$default12, ColorKt.getMidGrey(), null, TextUnitKt.getSp(15), null, FontWeight.INSTANCE.getNormal(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 1597872, 0, 262056);
                composerStartRestartGroup = composerStartRestartGroup;
                if (z) {
                    composerStartRestartGroup.startReplaceGroup(1759335063);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "74@2749L135,78@2933L40,82@3124L29,72@2653L598");
                    Shape rectangleShape13 = RectangleShapeKt.getRectangleShape();
                    ButtonColors buttonColorsM3349buttonColorsro_MJ819 = ButtonDefaults.INSTANCE.m3349buttonColorsro_MJ88(ColorKt.getPurple(), Color.INSTANCE.m6624getWhite0d7_KjU(), 0L, 0L, composerStartRestartGroup, (ButtonDefaults.$stable << 12) | 54, 12);
                    ButtonElevation buttonElevationM3350buttonElevationR_JCAzs12 = ButtonDefaults.INSTANCE.m3350buttonElevationR_JCAzs(Dp.m9424constructorimpl(3.0f), 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, (ButtonDefaults.$stable << 15) | 6, 30);
                    Modifier modifierM2095width3ABfNKs13 = SizeKt.m2095width3ABfNKs(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(40.0f)), Dp.m9424constructorimpl(250.0f));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -913064078, "CC(remember):JumpstartStartView.kt#9igjgp");
                    if ((i10 & 458752) == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z3) {
                        objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return JumpstartStartViewKt.JumpstartStartView$lambda$2$0$0$0(function7);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return JumpstartStartViewKt.JumpstartStartView$lambda$2$0$0$0(function7);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ButtonKt.Button((Function0) objRememberedValue, modifierM2095width3ABfNKs13, false, rectangleShape13, buttonColorsM3349buttonColorsro_MJ819, buttonElevationM3350buttonElevationR_JCAzs12, null, null, null, ComposableSingletons$JumpstartStartViewKt.INSTANCE.getLambda$1196894048$androidApp(), composerStartRestartGroup, 805309488, 452);
                    composerStartRestartGroup = composerStartRestartGroup;
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(1759923629);
                    composerStartRestartGroup.endReplaceGroup();
                }
                if (state == null) {
                    composerStartRestartGroup.startReplaceGroup(1760801549);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(1760801549);
                    composerStartRestartGroup.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                stateFlow6 = stateFlow1110;
                function3 = function7;
                function4 = function19;
                stateFlow5 = stateFlow1111;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return JumpstartStartViewKt.JumpstartStartView$lambda$3(z, firstName, stateFlow5, stateFlow6, function4, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        stateFlow4 = stateFlow2;
        i6 = i2 & 16;
        if (i6 != 0) {
            if ((i & 24576) == 0) {
                if (composerStartRestartGroup.changedInstance(function0)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i3 |= i7;
            }
            i8 = i2 & 32;
            if (i8 != 0) {
                if ((196608 & i) == 0) {
                    function2 = function1;
                    if (composerStartRestartGroup.changedInstance(function2)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i3 |= i9;
                }
                if ((i3 & 74899) != 74898) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z2, i3 & 1)) {
                    composerStartRestartGroup.skipToGroupEnd();
                    stateFlow5 = stateFlow3;
                    stateFlow6 = stateFlow4;
                    function3 = function2;
                    function4 = function0;
                } else {
                    if (i11 != 0) {
                        stateFlow3 = null;
                    }
                    if (i4 != 0) {
                        stateFlow7 = null;
                    } else {
                        stateFlow7 = stateFlow4;
                    }
                    if (i6 != 0) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 407559019, "CC(remember):JumpstartStartView.kt#9igjgp");
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        function5 = (Function0) objRememberedValue3;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    } else {
                        function5 = function0;
                    }
                    if (i8 != 0) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 407560491, "CC(remember):JumpstartStartView.kt#9igjgp");
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        function6 = (Function0) objRememberedValue2;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    } else {
                        function6 = function2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1483373143, i3, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartView (JumpstartStartView.kt:36)");
                    }
                    if (stateFlow3 == null) {
                        composerStartRestartGroup.startReplaceGroup(-250486552);
                        composerStartRestartGroup.endReplaceGroup();
                        stateCollectAsState = null;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(407561785);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "37@1451L16");
                        stateCollectAsState = SnapshotStateKt.collectAsState(stateFlow3, null, composerStartRestartGroup, (i3 >> 6) & 14, 1);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    if (stateFlow7 == null) {
                        composerStartRestartGroup.startReplaceGroup(-250413144);
                        composerStartRestartGroup.endReplaceGroup();
                        state = null;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(407564153);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "38@1525L16");
                        State stateCollectAsState14 = SnapshotStateKt.collectAsState(stateFlow7, null, composerStartRestartGroup, (i3 >> 9) & 14, 1);
                        composerStartRestartGroup.endReplaceGroup();
                        state = stateCollectAsState14;
                    }
                    Modifier modifierM1455backgroundbw27NRU$default13 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ColorKt.getPrimaryBg(), null, 2, null);
                    Arrangement.HorizontalOrVertical center13 = Arrangement.INSTANCE.getCenter();
                    Alignment.Horizontal centerHorizontally115 = Alignment.INSTANCE.getCenterHorizontally();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy115 = ColumnKt.columnMeasurePolicy(center13, centerHorizontally115, composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode115 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap115 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier115 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1455backgroundbw27NRU$default13);
                    state2 = stateCollectAsState;
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    i10 = i3;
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
                    Composer composerM5689constructorimpl115 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl115, measurePolicyColumnMeasurePolicy115, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl115, currentCompositionLocalMap115, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl115, Integer.valueOf(iHashCode115), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl115, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl115, modifierMaterializeModifier115, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance115 = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 574082191, "C47@1771L2389:JumpstartStartView.kt#embway");
                    Alignment.Horizontal centerHorizontally116 = Alignment.INSTANCE.getCenterHorizontally();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Modifier.Companion companion13 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyColumnMeasurePolicy116 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally116, composerStartRestartGroup, 48);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode116 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap116 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier116 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion13);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor2);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    Composer composerM5689constructorimpl116 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl116, measurePolicyColumnMeasurePolicy116, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl116, currentCompositionLocalMap116, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl116, Integer.valueOf(iHashCode116), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl116, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl116, modifierMaterializeModifier116, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance116 = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1758606626, "C50@1866L52,52@1932L41,54@1987L240,62@2241L354:JumpstartStartView.kt#embway");
                    float fM9424constructorimpl13 = Dp.m9424constructorimpl(52.0f);
                    if (state2 != null) {
                        zBooleanValue = ((Boolean) state2.getValue()).booleanValue();
                    } else {
                        zBooleanValue = true;
                    }
                    function7 = function6;
                    StateFlow<Boolean> stateFlow1112 = stateFlow7;
                    StateFlow<Boolean> stateFlow1113 = stateFlow3;
                    final Function0 function110 = function5;
                    SmartIconKt.m11363SmartIconrwIm2Ao(fM9424constructorimpl13, zBooleanValue, 0.0f, 0L, composerStartRestartGroup, 6, 12);
                    SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(20.0f)), composerStartRestartGroup, 6);
                    TextKt.m4297TextNvy7gAk("Hi " + firstName + "!", PaddingKt.m2046paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(10.0f), 1, null), ColorKt.getMidGrey(), null, TextUnitKt.getSp(20), null, FontWeight.INSTANCE.getNormal(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 1597872, 0, 262056);
                    Modifier modifierM2048paddingqDBjuR0$default13 = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m9424constructorimpl(33.0f), 7, null);
                    if (state == null) {
                        str = "Ready to start an estimate?";
                    } else {
                        str = "Ready to start an estimate?";
                    }
                    TextKt.m4297TextNvy7gAk(str, modifierM2048paddingqDBjuR0$default13, ColorKt.getMidGrey(), null, TextUnitKt.getSp(15), null, FontWeight.INSTANCE.getNormal(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 1597872, 0, 262056);
                    composerStartRestartGroup = composerStartRestartGroup;
                    if (z) {
                        composerStartRestartGroup.startReplaceGroup(1759335063);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "74@2749L135,78@2933L40,82@3124L29,72@2653L598");
                        Shape rectangleShape14 = RectangleShapeKt.getRectangleShape();
                        ButtonColors buttonColorsM3349buttonColorsro_MJ8110 = ButtonDefaults.INSTANCE.m3349buttonColorsro_MJ88(ColorKt.getPurple(), Color.INSTANCE.m6624getWhite0d7_KjU(), 0L, 0L, composerStartRestartGroup, (ButtonDefaults.$stable << 12) | 54, 12);
                        ButtonElevation buttonElevationM3350buttonElevationR_JCAzs13 = ButtonDefaults.INSTANCE.m3350buttonElevationR_JCAzs(Dp.m9424constructorimpl(3.0f), 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, (ButtonDefaults.$stable << 15) | 6, 30);
                        Modifier modifierM2095width3ABfNKs14 = SizeKt.m2095width3ABfNKs(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(40.0f)), Dp.m9424constructorimpl(250.0f));
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -913064078, "CC(remember):JumpstartStartView.kt#9igjgp");
                        if ((i10 & 458752) == 131072) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z3) {
                            objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return JumpstartStartViewKt.JumpstartStartView$lambda$2$0$0$0(function7);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return JumpstartStartViewKt.JumpstartStartView$lambda$2$0$0$0(function7);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ButtonKt.Button((Function0) objRememberedValue, modifierM2095width3ABfNKs14, false, rectangleShape14, buttonColorsM3349buttonColorsro_MJ8110, buttonElevationM3350buttonElevationR_JCAzs13, null, null, null, ComposableSingletons$JumpstartStartViewKt.INSTANCE.getLambda$1196894048$androidApp(), composerStartRestartGroup, 805309488, 452);
                        composerStartRestartGroup = composerStartRestartGroup;
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(1759923629);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    if (state == null) {
                        composerStartRestartGroup.startReplaceGroup(1760801549);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(1760801549);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    stateFlow6 = stateFlow1112;
                    function3 = function7;
                    function4 = function110;
                    stateFlow5 = stateFlow1113;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return JumpstartStartViewKt.JumpstartStartView$lambda$3(z, firstName, stateFlow5, stateFlow6, function4, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            function2 = function1;
            if ((i3 & 74899) != 74898) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z2, i3 & 1)) {
                composerStartRestartGroup.skipToGroupEnd();
                stateFlow5 = stateFlow3;
                stateFlow6 = stateFlow4;
                function3 = function2;
                function4 = function0;
            } else {
                if (i11 != 0) {
                    stateFlow3 = null;
                }
                if (i4 != 0) {
                    stateFlow7 = null;
                } else {
                    stateFlow7 = stateFlow4;
                }
                if (i6 != 0) {
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 407559019, "CC(remember):JumpstartStartView.kt#9igjgp");
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    function5 = (Function0) objRememberedValue3;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                } else {
                    function5 = function0;
                }
                if (i8 != 0) {
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 407560491, "CC(remember):JumpstartStartView.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    function6 = (Function0) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                } else {
                    function6 = function2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1483373143, i3, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartView (JumpstartStartView.kt:36)");
                }
                if (stateFlow3 == null) {
                    composerStartRestartGroup.startReplaceGroup(-250486552);
                    composerStartRestartGroup.endReplaceGroup();
                    stateCollectAsState = null;
                } else {
                    composerStartRestartGroup.startReplaceGroup(407561785);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "37@1451L16");
                    stateCollectAsState = SnapshotStateKt.collectAsState(stateFlow3, null, composerStartRestartGroup, (i3 >> 6) & 14, 1);
                    composerStartRestartGroup.endReplaceGroup();
                }
                if (stateFlow7 == null) {
                    composerStartRestartGroup.startReplaceGroup(-250413144);
                    composerStartRestartGroup.endReplaceGroup();
                    state = null;
                } else {
                    composerStartRestartGroup.startReplaceGroup(407564153);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "38@1525L16");
                    State stateCollectAsState15 = SnapshotStateKt.collectAsState(stateFlow7, null, composerStartRestartGroup, (i3 >> 9) & 14, 1);
                    composerStartRestartGroup.endReplaceGroup();
                    state = stateCollectAsState15;
                }
                Modifier modifierM1455backgroundbw27NRU$default14 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ColorKt.getPrimaryBg(), null, 2, null);
                Arrangement.HorizontalOrVertical center14 = Arrangement.INSTANCE.getCenter();
                Alignment.Horizontal centerHorizontally117 = Alignment.INSTANCE.getCenterHorizontally();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy117 = ColumnKt.columnMeasurePolicy(center14, centerHorizontally117, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode117 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap117 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier117 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1455backgroundbw27NRU$default14);
                state2 = stateCollectAsState;
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                i10 = i3;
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
                Composer composerM5689constructorimpl117 = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl117, measurePolicyColumnMeasurePolicy117, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl117, currentCompositionLocalMap117, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl117, Integer.valueOf(iHashCode117), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl117, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl117, modifierMaterializeModifier117, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance117 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 574082191, "C47@1771L2389:JumpstartStartView.kt#embway");
                Alignment.Horizontal centerHorizontally118 = Alignment.INSTANCE.getCenterHorizontally();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Modifier.Companion companion14 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy118 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally118, composerStartRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode118 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap118 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier118 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion14);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM5689constructorimpl118 = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl118, measurePolicyColumnMeasurePolicy118, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl118, currentCompositionLocalMap118, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl118, Integer.valueOf(iHashCode118), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl118, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl118, modifierMaterializeModifier118, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance118 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1758606626, "C50@1866L52,52@1932L41,54@1987L240,62@2241L354:JumpstartStartView.kt#embway");
                float fM9424constructorimpl14 = Dp.m9424constructorimpl(52.0f);
                if (state2 != null) {
                    zBooleanValue = ((Boolean) state2.getValue()).booleanValue();
                } else {
                    zBooleanValue = true;
                }
                function7 = function6;
                StateFlow<Boolean> stateFlow1114 = stateFlow7;
                StateFlow<Boolean> stateFlow1115 = stateFlow3;
                final Function0 function111 = function5;
                SmartIconKt.m11363SmartIconrwIm2Ao(fM9424constructorimpl14, zBooleanValue, 0.0f, 0L, composerStartRestartGroup, 6, 12);
                SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(20.0f)), composerStartRestartGroup, 6);
                TextKt.m4297TextNvy7gAk("Hi " + firstName + "!", PaddingKt.m2046paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(10.0f), 1, null), ColorKt.getMidGrey(), null, TextUnitKt.getSp(20), null, FontWeight.INSTANCE.getNormal(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 1597872, 0, 262056);
                Modifier modifierM2048paddingqDBjuR0$default14 = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m9424constructorimpl(33.0f), 7, null);
                if (state == null) {
                    str = "Ready to start an estimate?";
                } else {
                    str = "Ready to start an estimate?";
                }
                TextKt.m4297TextNvy7gAk(str, modifierM2048paddingqDBjuR0$default14, ColorKt.getMidGrey(), null, TextUnitKt.getSp(15), null, FontWeight.INSTANCE.getNormal(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 1597872, 0, 262056);
                composerStartRestartGroup = composerStartRestartGroup;
                if (z) {
                    composerStartRestartGroup.startReplaceGroup(1759335063);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "74@2749L135,78@2933L40,82@3124L29,72@2653L598");
                    Shape rectangleShape15 = RectangleShapeKt.getRectangleShape();
                    ButtonColors buttonColorsM3349buttonColorsro_MJ8111 = ButtonDefaults.INSTANCE.m3349buttonColorsro_MJ88(ColorKt.getPurple(), Color.INSTANCE.m6624getWhite0d7_KjU(), 0L, 0L, composerStartRestartGroup, (ButtonDefaults.$stable << 12) | 54, 12);
                    ButtonElevation buttonElevationM3350buttonElevationR_JCAzs14 = ButtonDefaults.INSTANCE.m3350buttonElevationR_JCAzs(Dp.m9424constructorimpl(3.0f), 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, (ButtonDefaults.$stable << 15) | 6, 30);
                    Modifier modifierM2095width3ABfNKs15 = SizeKt.m2095width3ABfNKs(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(40.0f)), Dp.m9424constructorimpl(250.0f));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -913064078, "CC(remember):JumpstartStartView.kt#9igjgp");
                    if ((i10 & 458752) == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z3) {
                        objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return JumpstartStartViewKt.JumpstartStartView$lambda$2$0$0$0(function7);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return JumpstartStartViewKt.JumpstartStartView$lambda$2$0$0$0(function7);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ButtonKt.Button((Function0) objRememberedValue, modifierM2095width3ABfNKs15, false, rectangleShape15, buttonColorsM3349buttonColorsro_MJ8111, buttonElevationM3350buttonElevationR_JCAzs14, null, null, null, ComposableSingletons$JumpstartStartViewKt.INSTANCE.getLambda$1196894048$androidApp(), composerStartRestartGroup, 805309488, 452);
                    composerStartRestartGroup = composerStartRestartGroup;
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(1759923629);
                    composerStartRestartGroup.endReplaceGroup();
                }
                if (state == null) {
                    composerStartRestartGroup.startReplaceGroup(1760801549);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(1760801549);
                    composerStartRestartGroup.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                stateFlow6 = stateFlow1114;
                function3 = function7;
                function4 = function111;
                stateFlow5 = stateFlow1115;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return JumpstartStartViewKt.JumpstartStartView$lambda$3(z, firstName, stateFlow5, stateFlow6, function4, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        i8 = i2 & 32;
        if (i8 != 0) {
            if ((196608 & i) == 0) {
                function2 = function1;
                if (composerStartRestartGroup.changedInstance(function2)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i3 |= i9;
            }
            if ((i3 & 74899) != 74898) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z2, i3 & 1)) {
                composerStartRestartGroup.skipToGroupEnd();
                stateFlow5 = stateFlow3;
                stateFlow6 = stateFlow4;
                function3 = function2;
                function4 = function0;
            } else {
                if (i11 != 0) {
                    stateFlow3 = null;
                }
                if (i4 != 0) {
                    stateFlow7 = null;
                } else {
                    stateFlow7 = stateFlow4;
                }
                if (i6 != 0) {
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 407559019, "CC(remember):JumpstartStartView.kt#9igjgp");
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    function5 = (Function0) objRememberedValue3;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                } else {
                    function5 = function0;
                }
                if (i8 != 0) {
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 407560491, "CC(remember):JumpstartStartView.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    function6 = (Function0) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                } else {
                    function6 = function2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1483373143, i3, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartView (JumpstartStartView.kt:36)");
                }
                if (stateFlow3 == null) {
                    composerStartRestartGroup.startReplaceGroup(-250486552);
                    composerStartRestartGroup.endReplaceGroup();
                    stateCollectAsState = null;
                } else {
                    composerStartRestartGroup.startReplaceGroup(407561785);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "37@1451L16");
                    stateCollectAsState = SnapshotStateKt.collectAsState(stateFlow3, null, composerStartRestartGroup, (i3 >> 6) & 14, 1);
                    composerStartRestartGroup.endReplaceGroup();
                }
                if (stateFlow7 == null) {
                    composerStartRestartGroup.startReplaceGroup(-250413144);
                    composerStartRestartGroup.endReplaceGroup();
                    state = null;
                } else {
                    composerStartRestartGroup.startReplaceGroup(407564153);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "38@1525L16");
                    State stateCollectAsState16 = SnapshotStateKt.collectAsState(stateFlow7, null, composerStartRestartGroup, (i3 >> 9) & 14, 1);
                    composerStartRestartGroup.endReplaceGroup();
                    state = stateCollectAsState16;
                }
                Modifier modifierM1455backgroundbw27NRU$default15 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ColorKt.getPrimaryBg(), null, 2, null);
                Arrangement.HorizontalOrVertical center15 = Arrangement.INSTANCE.getCenter();
                Alignment.Horizontal centerHorizontally119 = Alignment.INSTANCE.getCenterHorizontally();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy119 = ColumnKt.columnMeasurePolicy(center15, centerHorizontally119, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode119 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap119 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier119 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1455backgroundbw27NRU$default15);
                state2 = stateCollectAsState;
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                i10 = i3;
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
                Composer composerM5689constructorimpl119 = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl119, measurePolicyColumnMeasurePolicy119, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl119, currentCompositionLocalMap119, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl119, Integer.valueOf(iHashCode119), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl119, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl119, modifierMaterializeModifier119, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance119 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 574082191, "C47@1771L2389:JumpstartStartView.kt#embway");
                Alignment.Horizontal centerHorizontally1110 = Alignment.INSTANCE.getCenterHorizontally();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Modifier.Companion companion15 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy1110 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally1110, composerStartRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode1110 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap1110 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier1110 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion15);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM5689constructorimpl1110 = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl1110, measurePolicyColumnMeasurePolicy1110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl1110, currentCompositionLocalMap1110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl1110, Integer.valueOf(iHashCode1110), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl1110, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl1110, modifierMaterializeModifier1110, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance1110 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1758606626, "C50@1866L52,52@1932L41,54@1987L240,62@2241L354:JumpstartStartView.kt#embway");
                float fM9424constructorimpl15 = Dp.m9424constructorimpl(52.0f);
                if (state2 != null) {
                    zBooleanValue = ((Boolean) state2.getValue()).booleanValue();
                } else {
                    zBooleanValue = true;
                }
                function7 = function6;
                StateFlow<Boolean> stateFlow1116 = stateFlow7;
                StateFlow<Boolean> stateFlow1117 = stateFlow3;
                final Function0 function112 = function5;
                SmartIconKt.m11363SmartIconrwIm2Ao(fM9424constructorimpl15, zBooleanValue, 0.0f, 0L, composerStartRestartGroup, 6, 12);
                SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(20.0f)), composerStartRestartGroup, 6);
                TextKt.m4297TextNvy7gAk("Hi " + firstName + "!", PaddingKt.m2046paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(10.0f), 1, null), ColorKt.getMidGrey(), null, TextUnitKt.getSp(20), null, FontWeight.INSTANCE.getNormal(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 1597872, 0, 262056);
                Modifier modifierM2048paddingqDBjuR0$default15 = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m9424constructorimpl(33.0f), 7, null);
                if (state == null) {
                    str = "Ready to start an estimate?";
                } else {
                    str = "Ready to start an estimate?";
                }
                TextKt.m4297TextNvy7gAk(str, modifierM2048paddingqDBjuR0$default15, ColorKt.getMidGrey(), null, TextUnitKt.getSp(15), null, FontWeight.INSTANCE.getNormal(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 1597872, 0, 262056);
                composerStartRestartGroup = composerStartRestartGroup;
                if (z) {
                    composerStartRestartGroup.startReplaceGroup(1759335063);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "74@2749L135,78@2933L40,82@3124L29,72@2653L598");
                    Shape rectangleShape16 = RectangleShapeKt.getRectangleShape();
                    ButtonColors buttonColorsM3349buttonColorsro_MJ8112 = ButtonDefaults.INSTANCE.m3349buttonColorsro_MJ88(ColorKt.getPurple(), Color.INSTANCE.m6624getWhite0d7_KjU(), 0L, 0L, composerStartRestartGroup, (ButtonDefaults.$stable << 12) | 54, 12);
                    ButtonElevation buttonElevationM3350buttonElevationR_JCAzs15 = ButtonDefaults.INSTANCE.m3350buttonElevationR_JCAzs(Dp.m9424constructorimpl(3.0f), 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, (ButtonDefaults.$stable << 15) | 6, 30);
                    Modifier modifierM2095width3ABfNKs16 = SizeKt.m2095width3ABfNKs(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(40.0f)), Dp.m9424constructorimpl(250.0f));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -913064078, "CC(remember):JumpstartStartView.kt#9igjgp");
                    if ((i10 & 458752) == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z3) {
                        objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return JumpstartStartViewKt.JumpstartStartView$lambda$2$0$0$0(function7);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return JumpstartStartViewKt.JumpstartStartView$lambda$2$0$0$0(function7);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ButtonKt.Button((Function0) objRememberedValue, modifierM2095width3ABfNKs16, false, rectangleShape16, buttonColorsM3349buttonColorsro_MJ8112, buttonElevationM3350buttonElevationR_JCAzs15, null, null, null, ComposableSingletons$JumpstartStartViewKt.INSTANCE.getLambda$1196894048$androidApp(), composerStartRestartGroup, 805309488, 452);
                    composerStartRestartGroup = composerStartRestartGroup;
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(1759923629);
                    composerStartRestartGroup.endReplaceGroup();
                }
                if (state == null) {
                    composerStartRestartGroup.startReplaceGroup(1760801549);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(1760801549);
                    composerStartRestartGroup.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                stateFlow6 = stateFlow1116;
                function3 = function7;
                function4 = function112;
                stateFlow5 = stateFlow1117;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return JumpstartStartViewKt.JumpstartStartView$lambda$3(z, firstName, stateFlow5, stateFlow6, function4, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        function2 = function1;
        if ((i3 & 74899) != 74898) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (composerStartRestartGroup.shouldExecute(z2, i3 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
            stateFlow5 = stateFlow3;
            stateFlow6 = stateFlow4;
            function3 = function2;
            function4 = function0;
        } else {
            if (i11 != 0) {
                stateFlow3 = null;
            }
            if (i4 != 0) {
                stateFlow7 = null;
            } else {
                stateFlow7 = stateFlow4;
            }
            if (i6 != 0) {
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 407559019, "CC(remember):JumpstartStartView.kt#9igjgp");
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                function5 = (Function0) objRememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            } else {
                function5 = function0;
            }
            if (i8 != 0) {
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 407560491, "CC(remember):JumpstartStartView.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                function6 = (Function0) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            } else {
                function6 = function2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1483373143, i3, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartView (JumpstartStartView.kt:36)");
            }
            if (stateFlow3 == null) {
                composerStartRestartGroup.startReplaceGroup(-250486552);
                composerStartRestartGroup.endReplaceGroup();
                stateCollectAsState = null;
            } else {
                composerStartRestartGroup.startReplaceGroup(407561785);
                ComposerKt.sourceInformation(composerStartRestartGroup, "37@1451L16");
                stateCollectAsState = SnapshotStateKt.collectAsState(stateFlow3, null, composerStartRestartGroup, (i3 >> 6) & 14, 1);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (stateFlow7 == null) {
                composerStartRestartGroup.startReplaceGroup(-250413144);
                composerStartRestartGroup.endReplaceGroup();
                state = null;
            } else {
                composerStartRestartGroup.startReplaceGroup(407564153);
                ComposerKt.sourceInformation(composerStartRestartGroup, "38@1525L16");
                State stateCollectAsState17 = SnapshotStateKt.collectAsState(stateFlow7, null, composerStartRestartGroup, (i3 >> 9) & 14, 1);
                composerStartRestartGroup.endReplaceGroup();
                state = stateCollectAsState17;
            }
            Modifier modifierM1455backgroundbw27NRU$default16 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ColorKt.getPrimaryBg(), null, 2, null);
            Arrangement.HorizontalOrVertical center16 = Arrangement.INSTANCE.getCenter();
            Alignment.Horizontal centerHorizontally1111 = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy1111 = ColumnKt.columnMeasurePolicy(center16, centerHorizontally1111, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode1111 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap1111 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier1111 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1455backgroundbw27NRU$default16);
            state2 = stateCollectAsState;
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            i10 = i3;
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
            Composer composerM5689constructorimpl1111 = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl1111, measurePolicyColumnMeasurePolicy1111, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl1111, currentCompositionLocalMap1111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl1111, Integer.valueOf(iHashCode1111), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl1111, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl1111, modifierMaterializeModifier1111, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance1111 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 574082191, "C47@1771L2389:JumpstartStartView.kt#embway");
            Alignment.Horizontal centerHorizontally1112 = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion16 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy1112 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally1112, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode1112 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap1112 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier1112 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion16);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM5689constructorimpl1112 = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl1112, measurePolicyColumnMeasurePolicy1112, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl1112, currentCompositionLocalMap1112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl1112, Integer.valueOf(iHashCode1112), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl1112, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl1112, modifierMaterializeModifier1112, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance1112 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1758606626, "C50@1866L52,52@1932L41,54@1987L240,62@2241L354:JumpstartStartView.kt#embway");
            float fM9424constructorimpl16 = Dp.m9424constructorimpl(52.0f);
            if (state2 != null) {
                zBooleanValue = ((Boolean) state2.getValue()).booleanValue();
            } else {
                zBooleanValue = true;
            }
            function7 = function6;
            StateFlow<Boolean> stateFlow1118 = stateFlow7;
            StateFlow<Boolean> stateFlow1119 = stateFlow3;
            final Function0 function113 = function5;
            SmartIconKt.m11363SmartIconrwIm2Ao(fM9424constructorimpl16, zBooleanValue, 0.0f, 0L, composerStartRestartGroup, 6, 12);
            SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(20.0f)), composerStartRestartGroup, 6);
            TextKt.m4297TextNvy7gAk("Hi " + firstName + "!", PaddingKt.m2046paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(10.0f), 1, null), ColorKt.getMidGrey(), null, TextUnitKt.getSp(20), null, FontWeight.INSTANCE.getNormal(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 1597872, 0, 262056);
            Modifier modifierM2048paddingqDBjuR0$default16 = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m9424constructorimpl(33.0f), 7, null);
            if (state == null) {
                str = "Ready to start an estimate?";
            } else {
                str = "Ready to start an estimate?";
            }
            TextKt.m4297TextNvy7gAk(str, modifierM2048paddingqDBjuR0$default16, ColorKt.getMidGrey(), null, TextUnitKt.getSp(15), null, FontWeight.INSTANCE.getNormal(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 1597872, 0, 262056);
            composerStartRestartGroup = composerStartRestartGroup;
            if (z) {
                composerStartRestartGroup.startReplaceGroup(1759335063);
                ComposerKt.sourceInformation(composerStartRestartGroup, "74@2749L135,78@2933L40,82@3124L29,72@2653L598");
                Shape rectangleShape17 = RectangleShapeKt.getRectangleShape();
                ButtonColors buttonColorsM3349buttonColorsro_MJ8113 = ButtonDefaults.INSTANCE.m3349buttonColorsro_MJ88(ColorKt.getPurple(), Color.INSTANCE.m6624getWhite0d7_KjU(), 0L, 0L, composerStartRestartGroup, (ButtonDefaults.$stable << 12) | 54, 12);
                ButtonElevation buttonElevationM3350buttonElevationR_JCAzs16 = ButtonDefaults.INSTANCE.m3350buttonElevationR_JCAzs(Dp.m9424constructorimpl(3.0f), 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, (ButtonDefaults.$stable << 15) | 6, 30);
                Modifier modifierM2095width3ABfNKs17 = SizeKt.m2095width3ABfNKs(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(40.0f)), Dp.m9424constructorimpl(250.0f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -913064078, "CC(remember):JumpstartStartView.kt#9igjgp");
                if ((i10 & 458752) == 131072) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z3) {
                    objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return JumpstartStartViewKt.JumpstartStartView$lambda$2$0$0$0(function7);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return JumpstartStartViewKt.JumpstartStartView$lambda$2$0$0$0(function7);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ButtonKt.Button((Function0) objRememberedValue, modifierM2095width3ABfNKs17, false, rectangleShape17, buttonColorsM3349buttonColorsro_MJ8113, buttonElevationM3350buttonElevationR_JCAzs16, null, null, null, ComposableSingletons$JumpstartStartViewKt.INSTANCE.getLambda$1196894048$androidApp(), composerStartRestartGroup, 805309488, 452);
                composerStartRestartGroup = composerStartRestartGroup;
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(1759923629);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (state == null) {
                composerStartRestartGroup.startReplaceGroup(1760801549);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(1760801549);
                composerStartRestartGroup.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            stateFlow6 = stateFlow1118;
            function3 = function7;
            function4 = function113;
            stateFlow5 = stateFlow1119;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return JumpstartStartViewKt.JumpstartStartView$lambda$3(z, firstName, stateFlow5, stateFlow6, function4, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit JumpstartStartView$lambda$2$0$0$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit JumpstartStartView$lambda$2$0$1$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final void Preview_JumpstartStartView(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1633088767);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(Preview_JumpstartStartView)117@4231L78:JumpstartStartView.kt#embway");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1633088767, i, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.loading.Preview_JumpstartStartView (JumpstartStartView.kt:116)");
            }
            JumpstartStartView(true, "John", null, StateFlowKt.MutableStateFlow(true), null, null, composerStartRestartGroup, 54, 52);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartStartViewKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return JumpstartStartViewKt.Preview_JumpstartStartView$lambda$0(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
