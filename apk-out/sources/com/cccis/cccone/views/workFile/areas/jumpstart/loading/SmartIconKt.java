package com.cccis.cccone.views.workFile.areas.jumpstart.loading;

import androidx.compose.animation.TransitionKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingFunctionsKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.InfiniteRepeatableSpec;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.InfiniteTransitionKt;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.animation.core.StartOffset;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.profileinstaller.ProfileVerifier;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.google.logging.type.LogSeverity;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: SmartIcon.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\u001a5\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0007¢\u0006\u0004\b\t\u0010\n\u001aC\u0010\u000b\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a\r\u0010\u0014\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0015¨\u0006\u0016²\u0006\n\u0010\u0017\u001a\u00020\bX\u008a\u0084\u0002²\u0006\n\u0010\u0018\u001a\u00020\u0010X\u008a\u0084\u0002"}, d2 = {"SmartIcon", "", "barHeight", "Landroidx/compose/ui/unit/Dp;", "animateWave", "", "barWidth", "background", "Landroidx/compose/ui/graphics/Color;", "SmartIcon-rwIm2Ao", "(FZFJLandroidx/compose/runtime/Composer;II)V", "BarComponent", "drawColor", "delayMillis", "", "initialValue", "", "animate", "BarComponent-8YUqYfo", "(FFJIFZLandroidx/compose/runtime/Composer;II)V", "Preview_SmartIcon", "(Landroidx/compose/runtime/Composer;I)V", "androidApp", TypedValues.Custom.S_COLOR, "heightScale"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class SmartIconKt {
    static final Unit BarComponent_8YUqYfo$lambda$3(float f, float f2, long j, int i, float f3, boolean z, int i2, int i3, Composer composer, int i4) {
        m11362BarComponent8YUqYfo(f, f2, j, i, f3, z, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    static final Unit Preview_SmartIcon$lambda$0(int i, Composer composer, int i2) {
        Preview_SmartIcon(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit SmartIcon_rwIm2Ao$lambda$2(float f, boolean z, float f2, long j, int i, int i2, Composer composer, int i3) {
        m11363SmartIconrwIm2Ao(f, z, f2, j, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0042  */
    /* JADX WARN: Code duplicated, block: B:24:0x0045  */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:28:0x0051  */
    /* JADX WARN: Code duplicated, block: B:29:0x0054  */
    /* JADX WARN: Code duplicated, block: B:34:0x005e  */
    /* JADX WARN: Code duplicated, block: B:35:0x0061  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x006d  */
    /* JADX WARN: Code duplicated, block: B:40:0x0070  */
    /* JADX WARN: Code duplicated, block: B:45:0x007d  */
    /* JADX WARN: Code duplicated, block: B:46:0x007f  */
    /* JADX WARN: Code duplicated, block: B:49:0x0088 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x008a  */
    /* JADX WARN: Code duplicated, block: B:53:0x008f  */
    /* JADX WARN: Code duplicated, block: B:54:0x0099  */
    /* JADX WARN: Code duplicated, block: B:56:0x009d  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:66:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:69:0x016b  */
    /* JADX WARN: Code duplicated, block: B:72:0x0177  */
    /* JADX WARN: Code duplicated, block: B:73:0x017b  */
    /* JADX WARN: Code duplicated, block: B:77:0x01de A[LOOP:0: B:75:0x01d8->B:77:0x01de, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:80:0x022a  */
    /* JADX WARN: Code duplicated, block: B:82:0x0230  */
    /* JADX WARN: Code duplicated, block: B:85:0x023c  */
    /* JADX WARN: Code duplicated, block: B:88:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: SmartIcon-rwIm2Ao, reason: not valid java name */
    public static final void m11363SmartIconrwIm2Ao(final float f, boolean z, float f2, long j, Composer composer, final int i, final int i2) {
        int i3;
        boolean z2;
        int i4;
        float f3;
        int i5;
        int i6;
        long primaryBg;
        int i7;
        boolean z3;
        final boolean z4;
        final float f4;
        final long j2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        int i8;
        float fM9424constructorimpl;
        Object objRememberedValue;
        MutableFloatState mutableFloatState;
        Function0<ComposeUiNode> constructor;
        Iterator it;
        Composer composerStartRestartGroup = composer.startRestartGroup(545402519);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(SmartIcon)N(barHeight:c#ui.unit.Dp,animateWave,barWidth:c#ui.unit.Dp,background:c#ui.graphics.Color)30@1086L39,41@1362L171:SmartIcon.kt#embway");
        float f5 = f;
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(f5) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i9 = i2 & 2;
        if (i9 == 0) {
            if ((i & 48) == 0) {
                z2 = z;
                i3 |= composerStartRestartGroup.changed(z2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    f3 = f2;
                    if (composerStartRestartGroup.changed(f3)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 8;
                if (i6 != 0) {
                    if ((i & 3072) == 0) {
                        primaryBg = j;
                        if (composerStartRestartGroup.changed(primaryBg)) {
                            i7 = 2048;
                        } else {
                            i7 = 1024;
                        }
                        i3 |= i7;
                    }
                    if ((i3 & 1171) != 1170) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
                        composerStartRestartGroup.skipToGroupEnd();
                        z4 = z2;
                        f4 = f3;
                    } else {
                        if (i9 != 0) {
                            z2 = false;
                        }
                        if (i4 != 0) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(3.0f);
                            i8 = i6;
                        } else {
                            i8 = i6;
                            fM9424constructorimpl = f3;
                        }
                        if (i8 != 0) {
                            primaryBg = ColorKt.getPrimaryBg();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(545402519, i3, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.loading.SmartIcon (SmartIcon.kt:29)");
                        }
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 145815614, "CC(remember):SmartIcon.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.25f);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableFloatState = (MutableFloatState) objRememberedValue;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        if (!z2) {
                            mutableFloatState.setValue(0.0f);
                        } else {
                            mutableFloatState.setValue(0.25f);
                        }
                        List listListOf = CollectionsKt.listOf((Object[]) new Integer[]{100, 250, Integer.valueOf(LogSeverity.WARNING_VALUE), 550, 700, 850, 1000, 1150, 1300});
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_4 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(3.0f));
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Modifier.Companion companion = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_4, Alignment.INSTANCE.getTop(), composerStartRestartGroup, 6);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                        Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 611723821, "C:SmartIcon.kt#embway");
                        composerStartRestartGroup.startReplaceGroup(-395908815);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*42@1443L82");
                        it = listListOf.iterator();
                        while (it.hasNext()) {
                            m11362BarComponent8YUqYfo(fM9424constructorimpl, f5, primaryBg, ((Number) it.next()).intValue(), mutableFloatState.getValue().floatValue(), z2, composerStartRestartGroup, ((i3 >> 6) & 14) | ((i3 << 3) & 112) | ((i3 >> 3) & 896) | ((i3 << 12) & 458752), 0);
                            f5 = f;
                        }
                        boolean z5 = z2;
                        composerStartRestartGroup.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        f4 = fM9424constructorimpl;
                        z4 = z5;
                    }
                    j2 = primaryBg;
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.SmartIconKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return SmartIconKt.SmartIcon_rwIm2Ao$lambda$2(f, z4, f4, j2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 3072;
                primaryBg = j;
                if ((i3 & 1171) != 1170) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
                    composerStartRestartGroup.skipToGroupEnd();
                    z4 = z2;
                    f4 = f3;
                } else {
                    if (i9 != 0) {
                        z2 = false;
                    }
                    if (i4 != 0) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(3.0f);
                        i8 = i6;
                    } else {
                        i8 = i6;
                        fM9424constructorimpl = f3;
                    }
                    if (i8 != 0) {
                        primaryBg = ColorKt.getPrimaryBg();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(545402519, i3, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.loading.SmartIcon (SmartIcon.kt:29)");
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 145815614, "CC(remember):SmartIcon.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.25f);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableFloatState = (MutableFloatState) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (!z2) {
                        mutableFloatState.setValue(0.0f);
                    } else {
                        mutableFloatState.setValue(0.25f);
                    }
                    List listListOf2 = CollectionsKt.listOf((Object[]) new Integer[]{100, 250, Integer.valueOf(LogSeverity.WARNING_VALUE), 550, 700, 850, 1000, 1150, 1300});
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_5 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(3.0f));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_5, Alignment.INSTANCE.getTop(), composerStartRestartGroup, 6);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion2);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                    Composer composerM5689constructorimpl2 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 611723821, "C:SmartIcon.kt#embway");
                    composerStartRestartGroup.startReplaceGroup(-395908815);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*42@1443L82");
                    it = listListOf2.iterator();
                    while (it.hasNext()) {
                        m11362BarComponent8YUqYfo(fM9424constructorimpl, f5, primaryBg, ((Number) it.next()).intValue(), mutableFloatState.getValue().floatValue(), z2, composerStartRestartGroup, ((i3 >> 6) & 14) | ((i3 << 3) & 112) | ((i3 >> 3) & 896) | ((i3 << 12) & 458752), 0);
                        f5 = f;
                    }
                    boolean z6 = z2;
                    composerStartRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    f4 = fM9424constructorimpl;
                    z4 = z6;
                }
                j2 = primaryBg;
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.SmartIconKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SmartIconKt.SmartIcon_rwIm2Ao$lambda$2(f, z4, f4, j2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 384;
            f3 = f2;
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    primaryBg = j;
                    if (composerStartRestartGroup.changed(primaryBg)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                if ((i3 & 1171) != 1170) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
                    composerStartRestartGroup.skipToGroupEnd();
                    z4 = z2;
                    f4 = f3;
                } else {
                    if (i9 != 0) {
                        z2 = false;
                    }
                    if (i4 != 0) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(3.0f);
                        i8 = i6;
                    } else {
                        i8 = i6;
                        fM9424constructorimpl = f3;
                    }
                    if (i8 != 0) {
                        primaryBg = ColorKt.getPrimaryBg();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(545402519, i3, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.loading.SmartIcon (SmartIcon.kt:29)");
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 145815614, "CC(remember):SmartIcon.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.25f);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableFloatState = (MutableFloatState) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (!z2) {
                        mutableFloatState.setValue(0.0f);
                    } else {
                        mutableFloatState.setValue(0.25f);
                    }
                    List listListOf3 = CollectionsKt.listOf((Object[]) new Integer[]{100, 250, Integer.valueOf(LogSeverity.WARNING_VALUE), 550, 700, 850, 1000, 1150, 1300});
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_6 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(3.0f));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Modifier.Companion companion3 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_6, Alignment.INSTANCE.getTop(), composerStartRestartGroup, 6);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion3);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                    Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 611723821, "C:SmartIcon.kt#embway");
                    composerStartRestartGroup.startReplaceGroup(-395908815);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*42@1443L82");
                    it = listListOf3.iterator();
                    while (it.hasNext()) {
                        m11362BarComponent8YUqYfo(fM9424constructorimpl, f5, primaryBg, ((Number) it.next()).intValue(), mutableFloatState.getValue().floatValue(), z2, composerStartRestartGroup, ((i3 >> 6) & 14) | ((i3 << 3) & 112) | ((i3 >> 3) & 896) | ((i3 << 12) & 458752), 0);
                        f5 = f;
                    }
                    boolean z7 = z2;
                    composerStartRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    f4 = fM9424constructorimpl;
                    z4 = z7;
                }
                j2 = primaryBg;
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.SmartIconKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SmartIconKt.SmartIcon_rwIm2Ao$lambda$2(f, z4, f4, j2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            primaryBg = j;
            if ((i3 & 1171) != 1170) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
                composerStartRestartGroup.skipToGroupEnd();
                z4 = z2;
                f4 = f3;
            } else {
                if (i9 != 0) {
                    z2 = false;
                }
                if (i4 != 0) {
                    fM9424constructorimpl = Dp.m9424constructorimpl(3.0f);
                    i8 = i6;
                } else {
                    i8 = i6;
                    fM9424constructorimpl = f3;
                }
                if (i8 != 0) {
                    primaryBg = ColorKt.getPrimaryBg();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(545402519, i3, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.loading.SmartIcon (SmartIcon.kt:29)");
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 145815614, "CC(remember):SmartIcon.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.25f);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableFloatState = (MutableFloatState) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (!z2) {
                    mutableFloatState.setValue(0.0f);
                } else {
                    mutableFloatState.setValue(0.25f);
                }
                List listListOf4 = CollectionsKt.listOf((Object[]) new Integer[]{100, 250, Integer.valueOf(LogSeverity.WARNING_VALUE), 550, 700, 850, 1000, 1150, 1300});
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_7 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(3.0f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier.Companion companion4 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_7, Alignment.INSTANCE.getTop(), composerStartRestartGroup, 6);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion4);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                Composer composerM5689constructorimpl4 = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl4, measurePolicyRowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 611723821, "C:SmartIcon.kt#embway");
                composerStartRestartGroup.startReplaceGroup(-395908815);
                ComposerKt.sourceInformation(composerStartRestartGroup, "*42@1443L82");
                it = listListOf4.iterator();
                while (it.hasNext()) {
                    m11362BarComponent8YUqYfo(fM9424constructorimpl, f5, primaryBg, ((Number) it.next()).intValue(), mutableFloatState.getValue().floatValue(), z2, composerStartRestartGroup, ((i3 >> 6) & 14) | ((i3 << 3) & 112) | ((i3 >> 3) & 896) | ((i3 << 12) & 458752), 0);
                    f5 = f;
                }
                boolean z8 = z2;
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                f4 = fM9424constructorimpl;
                z4 = z8;
            }
            j2 = primaryBg;
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.SmartIconKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SmartIconKt.SmartIcon_rwIm2Ao$lambda$2(f, z4, f4, j2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        z2 = z;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                f3 = f2;
                if (composerStartRestartGroup.changed(f3)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    primaryBg = j;
                    if (composerStartRestartGroup.changed(primaryBg)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                if ((i3 & 1171) != 1170) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
                    composerStartRestartGroup.skipToGroupEnd();
                    z4 = z2;
                    f4 = f3;
                } else {
                    if (i9 != 0) {
                        z2 = false;
                    }
                    if (i4 != 0) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(3.0f);
                        i8 = i6;
                    } else {
                        i8 = i6;
                        fM9424constructorimpl = f3;
                    }
                    if (i8 != 0) {
                        primaryBg = ColorKt.getPrimaryBg();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(545402519, i3, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.loading.SmartIcon (SmartIcon.kt:29)");
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 145815614, "CC(remember):SmartIcon.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.25f);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableFloatState = (MutableFloatState) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (!z2) {
                        mutableFloatState.setValue(0.0f);
                    } else {
                        mutableFloatState.setValue(0.25f);
                    }
                    List listListOf5 = CollectionsKt.listOf((Object[]) new Integer[]{100, 250, Integer.valueOf(LogSeverity.WARNING_VALUE), 550, 700, 850, 1000, 1150, 1300});
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_8 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(3.0f));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Modifier.Companion companion5 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyRowMeasurePolicy5 = RowKt.rowMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_8, Alignment.INSTANCE.getTop(), composerStartRestartGroup, 6);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion5);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                    Updater.m5697setimpl(composerM5689constructorimpl5, measurePolicyRowMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl5, Integer.valueOf(iHashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance5 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 611723821, "C:SmartIcon.kt#embway");
                    composerStartRestartGroup.startReplaceGroup(-395908815);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*42@1443L82");
                    it = listListOf5.iterator();
                    while (it.hasNext()) {
                        m11362BarComponent8YUqYfo(fM9424constructorimpl, f5, primaryBg, ((Number) it.next()).intValue(), mutableFloatState.getValue().floatValue(), z2, composerStartRestartGroup, ((i3 >> 6) & 14) | ((i3 << 3) & 112) | ((i3 >> 3) & 896) | ((i3 << 12) & 458752), 0);
                        f5 = f;
                    }
                    boolean z9 = z2;
                    composerStartRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    f4 = fM9424constructorimpl;
                    z4 = z9;
                }
                j2 = primaryBg;
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.SmartIconKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SmartIconKt.SmartIcon_rwIm2Ao$lambda$2(f, z4, f4, j2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            primaryBg = j;
            if ((i3 & 1171) != 1170) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
                composerStartRestartGroup.skipToGroupEnd();
                z4 = z2;
                f4 = f3;
            } else {
                if (i9 != 0) {
                    z2 = false;
                }
                if (i4 != 0) {
                    fM9424constructorimpl = Dp.m9424constructorimpl(3.0f);
                    i8 = i6;
                } else {
                    i8 = i6;
                    fM9424constructorimpl = f3;
                }
                if (i8 != 0) {
                    primaryBg = ColorKt.getPrimaryBg();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(545402519, i3, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.loading.SmartIcon (SmartIcon.kt:29)");
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 145815614, "CC(remember):SmartIcon.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.25f);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableFloatState = (MutableFloatState) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (!z2) {
                    mutableFloatState.setValue(0.0f);
                } else {
                    mutableFloatState.setValue(0.25f);
                }
                List listListOf6 = CollectionsKt.listOf((Object[]) new Integer[]{100, 250, Integer.valueOf(LogSeverity.WARNING_VALUE), 550, 700, 850, 1000, 1150, 1300});
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_9 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(3.0f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier.Companion companion6 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy6 = RowKt.rowMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_9, Alignment.INSTANCE.getTop(), composerStartRestartGroup, 6);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap6 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion6);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                Composer composerM5689constructorimpl6 = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl6, measurePolicyRowMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl6, Integer.valueOf(iHashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl6, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance6 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 611723821, "C:SmartIcon.kt#embway");
                composerStartRestartGroup.startReplaceGroup(-395908815);
                ComposerKt.sourceInformation(composerStartRestartGroup, "*42@1443L82");
                it = listListOf6.iterator();
                while (it.hasNext()) {
                    m11362BarComponent8YUqYfo(fM9424constructorimpl, f5, primaryBg, ((Number) it.next()).intValue(), mutableFloatState.getValue().floatValue(), z2, composerStartRestartGroup, ((i3 >> 6) & 14) | ((i3 << 3) & 112) | ((i3 >> 3) & 896) | ((i3 << 12) & 458752), 0);
                    f5 = f;
                }
                boolean z10 = z2;
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                f4 = fM9424constructorimpl;
                z4 = z10;
            }
            j2 = primaryBg;
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.SmartIconKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SmartIconKt.SmartIcon_rwIm2Ao$lambda$2(f, z4, f4, j2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        f3 = f2;
        i6 = i2 & 8;
        if (i6 != 0) {
            if ((i & 3072) == 0) {
                primaryBg = j;
                if (composerStartRestartGroup.changed(primaryBg)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i3 |= i7;
            }
            if ((i3 & 1171) != 1170) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
                composerStartRestartGroup.skipToGroupEnd();
                z4 = z2;
                f4 = f3;
            } else {
                if (i9 != 0) {
                    z2 = false;
                }
                if (i4 != 0) {
                    fM9424constructorimpl = Dp.m9424constructorimpl(3.0f);
                    i8 = i6;
                } else {
                    i8 = i6;
                    fM9424constructorimpl = f3;
                }
                if (i8 != 0) {
                    primaryBg = ColorKt.getPrimaryBg();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(545402519, i3, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.loading.SmartIcon (SmartIcon.kt:29)");
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 145815614, "CC(remember):SmartIcon.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.25f);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableFloatState = (MutableFloatState) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (!z2) {
                    mutableFloatState.setValue(0.0f);
                } else {
                    mutableFloatState.setValue(0.25f);
                }
                List listListOf7 = CollectionsKt.listOf((Object[]) new Integer[]{100, 250, Integer.valueOf(LogSeverity.WARNING_VALUE), 550, 700, 850, 1000, 1150, 1300});
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_10 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(3.0f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier.Companion companion7 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy7 = RowKt.rowMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_10, Alignment.INSTANCE.getTop(), composerStartRestartGroup, 6);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap7 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion7);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                Updater.m5697setimpl(composerM5689constructorimpl7, measurePolicyRowMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl7, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl7, Integer.valueOf(iHashCode7), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl7, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl7, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance7 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 611723821, "C:SmartIcon.kt#embway");
                composerStartRestartGroup.startReplaceGroup(-395908815);
                ComposerKt.sourceInformation(composerStartRestartGroup, "*42@1443L82");
                it = listListOf7.iterator();
                while (it.hasNext()) {
                    m11362BarComponent8YUqYfo(fM9424constructorimpl, f5, primaryBg, ((Number) it.next()).intValue(), mutableFloatState.getValue().floatValue(), z2, composerStartRestartGroup, ((i3 >> 6) & 14) | ((i3 << 3) & 112) | ((i3 >> 3) & 896) | ((i3 << 12) & 458752), 0);
                    f5 = f;
                }
                boolean z11 = z2;
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                f4 = fM9424constructorimpl;
                z4 = z11;
            }
            j2 = primaryBg;
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.SmartIconKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SmartIconKt.SmartIcon_rwIm2Ao$lambda$2(f, z4, f4, j2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        primaryBg = j;
        if ((i3 & 1171) != 1170) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
            z4 = z2;
            f4 = f3;
        } else {
            if (i9 != 0) {
                z2 = false;
            }
            if (i4 != 0) {
                fM9424constructorimpl = Dp.m9424constructorimpl(3.0f);
                i8 = i6;
            } else {
                i8 = i6;
                fM9424constructorimpl = f3;
            }
            if (i8 != 0) {
                primaryBg = ColorKt.getPrimaryBg();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(545402519, i3, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.loading.SmartIcon (SmartIcon.kt:29)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 145815614, "CC(remember):SmartIcon.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.25f);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            mutableFloatState = (MutableFloatState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (!z2) {
                mutableFloatState.setValue(0.0f);
            } else {
                mutableFloatState.setValue(0.25f);
            }
            List listListOf8 = CollectionsKt.listOf((Object[]) new Integer[]{100, 250, Integer.valueOf(LogSeverity.WARNING_VALUE), 550, 700, 850, 1000, 1150, 1300});
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_11 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(3.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion8 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy8 = RowKt.rowMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_11, Alignment.INSTANCE.getTop(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap8 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion8);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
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
            Composer composerM5689constructorimpl8 = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl8, measurePolicyRowMeasurePolicy8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl8, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl8, Integer.valueOf(iHashCode8), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl8, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl8, modifierMaterializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance8 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 611723821, "C:SmartIcon.kt#embway");
            composerStartRestartGroup.startReplaceGroup(-395908815);
            ComposerKt.sourceInformation(composerStartRestartGroup, "*42@1443L82");
            it = listListOf8.iterator();
            while (it.hasNext()) {
                m11362BarComponent8YUqYfo(fM9424constructorimpl, f5, primaryBg, ((Number) it.next()).intValue(), mutableFloatState.getValue().floatValue(), z2, composerStartRestartGroup, ((i3 >> 6) & 14) | ((i3 << 3) & 112) | ((i3 >> 3) & 896) | ((i3 << 12) & 458752), 0);
                f5 = f;
            }
            boolean z12 = z2;
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            f4 = fM9424constructorimpl;
            z4 = z12;
        }
        j2 = primaryBg;
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.SmartIconKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SmartIconKt.SmartIcon_rwIm2Ao$lambda$2(f, z4, f4, j2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x007d  */
    /* JADX WARN: Code duplicated, block: B:46:0x007f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0082  */
    /* JADX WARN: Code duplicated, block: B:50:0x008a  */
    /* JADX WARN: Code duplicated, block: B:51:0x008d  */
    /* JADX WARN: Code duplicated, block: B:56:0x009d  */
    /* JADX WARN: Code duplicated, block: B:57:0x009f  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:63:0x00af  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:69:0x00be  */
    /* JADX WARN: Code duplicated, block: B:72:0x0193  */
    /* JADX WARN: Code duplicated, block: B:75:0x019f  */
    /* JADX WARN: Code duplicated, block: B:76:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:79:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:80:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:83:0x020b  */
    /* JADX WARN: Code duplicated, block: B:84:0x0210  */
    /* JADX WARN: Code duplicated, block: B:87:0x023b  */
    /* JADX WARN: Code duplicated, block: B:89:0x0241  */
    /* JADX WARN: Code duplicated, block: B:92:0x024c  */
    /* JADX WARN: Code duplicated, block: B:94:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: BarComponent-8YUqYfo, reason: not valid java name */
    public static final void m11362BarComponent8YUqYfo(final float f, final float f2, final long j, final int i, float f3, boolean z, Composer composer, final int i2, final int i3) {
        int i4;
        float f4;
        int i5;
        boolean z2;
        int i6;
        boolean z3;
        final boolean z4;
        final float f5;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        float f6;
        boolean z5;
        State<Color> stateM1343animateColorDTcfvLk;
        State<Float> stateAnimateFloat;
        Function0<ComposeUiNode> constructor;
        float fBarComponent_8YUqYfo$lambda$1;
        long waveBlue;
        Composer composerStartRestartGroup = composer.startRestartGroup(1012848744);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(BarComponent)N(barWidth:c#ui.unit.Dp,barHeight:c#ui.unit.Dp,drawColor:c#ui.graphics.Color,delayMillis,initialValue,animate)58@1774L28,59@1839L380,71@2262L369,84@2637L385:SmartIcon.kt#embway");
        if ((i2 & 6) == 0) {
            i4 = (composerStartRestartGroup.changed(f) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(f2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= composerStartRestartGroup.changed(j) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= composerStartRestartGroup.changed(i) ? 2048 : 1024;
        }
        int i7 = i3 & 16;
        if (i7 == 0) {
            if ((i2 & 24576) == 0) {
                f4 = f3;
                i4 |= composerStartRestartGroup.changed(f4) ? 16384 : 8192;
            }
            i5 = i3 & 32;
            if (i5 != 0) {
                if ((196608 & i2) == 0) {
                    z2 = z;
                    if (composerStartRestartGroup.changed(z2)) {
                        i6 = 131072;
                    } else {
                        i6 = 65536;
                    }
                    i4 |= i6;
                }
                if ((74899 & i4) != 74898) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z3, i4 & 1)) {
                    composerStartRestartGroup.skipToGroupEnd();
                    z4 = z2;
                } else {
                    if (i7 != 0) {
                        f6 = 0.25f;
                    } else {
                        f6 = f4;
                    }
                    if (i5 != 0) {
                        z5 = false;
                    } else {
                        z5 = z2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1012848744, i4, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.loading.BarComponent (SmartIcon.kt:55)");
                    }
                    InfiniteTransition infiniteTransitionRememberInfiniteTransition = InfiniteTransitionKt.rememberInfiniteTransition(null, composerStartRestartGroup, 0, 1);
                    stateM1343animateColorDTcfvLk = TransitionKt.m1343animateColorDTcfvLk(infiniteTransitionRememberInfiniteTransition, ColorKt.getWaveBlue(), ColorKt.getWaveDarkPurple(), AnimationSpecKt.m1362infiniteRepeatable9IiC70o(AnimationSpecKt.tween$default(825, 0, EasingKt.getLinearEasing(), 2, null), RepeatMode.Reverse, StartOffset.m1395constructorimpl$default(i, 0, 2, null)), null, composerStartRestartGroup, InfiniteTransition.$stable | 432 | (InfiniteRepeatableSpec.$stable << 9), 8);
                    composerStartRestartGroup = composerStartRestartGroup;
                    f4 = f6;
                    stateAnimateFloat = InfiniteTransitionKt.animateFloat(infiniteTransitionRememberInfiniteTransition, f4, 1.0f, AnimationSpecKt.m1362infiniteRepeatable9IiC70o(AnimationSpecKt.tween$default(825, 0, EasingFunctionsKt.getEaseInOut(), 2, null), RepeatMode.Reverse, StartOffset.m1395constructorimpl$default(i, 0, 2, null)), null, composerStartRestartGroup, InfiniteTransition.$stable | 384 | ((i4 >> 9) & 112) | (InfiniteRepeatableSpec.$stable << 9), 8);
                    Modifier modifierM1455backgroundbw27NRU$default = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.m2076height3ABfNKs(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, f), f2), j, null, 2, null);
                    Arrangement.Vertical bottom = Arrangement.INSTANCE.getBottom();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(bottom, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1455backgroundbw27NRU$default);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1167136225, "C89@2820L196:SmartIcon.kt#embway");
                    Modifier modifierM2095width3ABfNKs = SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, f);
                    if (z5) {
                        fBarComponent_8YUqYfo$lambda$1 = BarComponent_8YUqYfo$lambda$1(stateAnimateFloat) * f2;
                    } else {
                        fBarComponent_8YUqYfo$lambda$1 = f2 * 0.25f;
                    }
                    Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(modifierM2095width3ABfNKs, Dp.m9424constructorimpl(fBarComponent_8YUqYfo$lambda$1));
                    if (z5) {
                        waveBlue = BarComponent_8YUqYfo$lambda$0(stateM1343animateColorDTcfvLk);
                    } else {
                        waveBlue = ColorKt.getWaveBlue();
                    }
                    BoxKt.Box(BackgroundKt.m1455backgroundbw27NRU$default(modifierM2076height3ABfNKs, waveBlue, null, 2, null), composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z4 = z5;
                }
                f5 = f4;
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.SmartIconKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SmartIconKt.BarComponent_8YUqYfo$lambda$3(f, f2, j, i, f5, z4, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            z2 = z;
            if ((74899 & i4) != 74898) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z3, i4 & 1)) {
                composerStartRestartGroup.skipToGroupEnd();
                z4 = z2;
            } else {
                if (i7 != 0) {
                    f6 = 0.25f;
                } else {
                    f6 = f4;
                }
                if (i5 != 0) {
                    z5 = false;
                } else {
                    z5 = z2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1012848744, i4, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.loading.BarComponent (SmartIcon.kt:55)");
                }
                InfiniteTransition infiniteTransitionRememberInfiniteTransition2 = InfiniteTransitionKt.rememberInfiniteTransition(null, composerStartRestartGroup, 0, 1);
                stateM1343animateColorDTcfvLk = TransitionKt.m1343animateColorDTcfvLk(infiniteTransitionRememberInfiniteTransition2, ColorKt.getWaveBlue(), ColorKt.getWaveDarkPurple(), AnimationSpecKt.m1362infiniteRepeatable9IiC70o(AnimationSpecKt.tween$default(825, 0, EasingKt.getLinearEasing(), 2, null), RepeatMode.Reverse, StartOffset.m1395constructorimpl$default(i, 0, 2, null)), null, composerStartRestartGroup, InfiniteTransition.$stable | 432 | (InfiniteRepeatableSpec.$stable << 9), 8);
                composerStartRestartGroup = composerStartRestartGroup;
                f4 = f6;
                stateAnimateFloat = InfiniteTransitionKt.animateFloat(infiniteTransitionRememberInfiniteTransition2, f4, 1.0f, AnimationSpecKt.m1362infiniteRepeatable9IiC70o(AnimationSpecKt.tween$default(825, 0, EasingFunctionsKt.getEaseInOut(), 2, null), RepeatMode.Reverse, StartOffset.m1395constructorimpl$default(i, 0, 2, null)), null, composerStartRestartGroup, InfiniteTransition.$stable | 384 | ((i4 >> 9) & 112) | (InfiniteRepeatableSpec.$stable << 9), 8);
                Modifier modifierM1455backgroundbw27NRU$default2 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.m2076height3ABfNKs(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, f), f2), j, null, 2, null);
                Arrangement.Vertical bottom2 = Arrangement.INSTANCE.getBottom();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(bottom2, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1455backgroundbw27NRU$default2);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                Composer composerM5689constructorimpl2 = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1167136225, "C89@2820L196:SmartIcon.kt#embway");
                Modifier modifierM2095width3ABfNKs2 = SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, f);
                if (z5) {
                    fBarComponent_8YUqYfo$lambda$1 = BarComponent_8YUqYfo$lambda$1(stateAnimateFloat) * f2;
                } else {
                    fBarComponent_8YUqYfo$lambda$1 = f2 * 0.25f;
                }
                Modifier modifierM2076height3ABfNKs2 = SizeKt.m2076height3ABfNKs(modifierM2095width3ABfNKs2, Dp.m9424constructorimpl(fBarComponent_8YUqYfo$lambda$1));
                if (z5) {
                    waveBlue = BarComponent_8YUqYfo$lambda$0(stateM1343animateColorDTcfvLk);
                } else {
                    waveBlue = ColorKt.getWaveBlue();
                }
                BoxKt.Box(BackgroundKt.m1455backgroundbw27NRU$default(modifierM2076height3ABfNKs2, waveBlue, null, 2, null), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z4 = z5;
            }
            f5 = f4;
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.SmartIconKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SmartIconKt.BarComponent_8YUqYfo$lambda$3(f, f2, j, i, f5, z4, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 24576;
        f4 = f3;
        i5 = i3 & 32;
        if (i5 != 0) {
            if ((196608 & i2) == 0) {
                z2 = z;
                if (composerStartRestartGroup.changed(z2)) {
                    i6 = 131072;
                } else {
                    i6 = 65536;
                }
                i4 |= i6;
            }
            if ((74899 & i4) != 74898) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z3, i4 & 1)) {
                composerStartRestartGroup.skipToGroupEnd();
                z4 = z2;
            } else {
                if (i7 != 0) {
                    f6 = 0.25f;
                } else {
                    f6 = f4;
                }
                if (i5 != 0) {
                    z5 = false;
                } else {
                    z5 = z2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1012848744, i4, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.loading.BarComponent (SmartIcon.kt:55)");
                }
                InfiniteTransition infiniteTransitionRememberInfiniteTransition3 = InfiniteTransitionKt.rememberInfiniteTransition(null, composerStartRestartGroup, 0, 1);
                stateM1343animateColorDTcfvLk = TransitionKt.m1343animateColorDTcfvLk(infiniteTransitionRememberInfiniteTransition3, ColorKt.getWaveBlue(), ColorKt.getWaveDarkPurple(), AnimationSpecKt.m1362infiniteRepeatable9IiC70o(AnimationSpecKt.tween$default(825, 0, EasingKt.getLinearEasing(), 2, null), RepeatMode.Reverse, StartOffset.m1395constructorimpl$default(i, 0, 2, null)), null, composerStartRestartGroup, InfiniteTransition.$stable | 432 | (InfiniteRepeatableSpec.$stable << 9), 8);
                composerStartRestartGroup = composerStartRestartGroup;
                f4 = f6;
                stateAnimateFloat = InfiniteTransitionKt.animateFloat(infiniteTransitionRememberInfiniteTransition3, f4, 1.0f, AnimationSpecKt.m1362infiniteRepeatable9IiC70o(AnimationSpecKt.tween$default(825, 0, EasingFunctionsKt.getEaseInOut(), 2, null), RepeatMode.Reverse, StartOffset.m1395constructorimpl$default(i, 0, 2, null)), null, composerStartRestartGroup, InfiniteTransition.$stable | 384 | ((i4 >> 9) & 112) | (InfiniteRepeatableSpec.$stable << 9), 8);
                Modifier modifierM1455backgroundbw27NRU$default3 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.m2076height3ABfNKs(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, f), f2), j, null, 2, null);
                Arrangement.Vertical bottom3 = Arrangement.INSTANCE.getBottom();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(bottom3, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1455backgroundbw27NRU$default3);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1167136225, "C89@2820L196:SmartIcon.kt#embway");
                Modifier modifierM2095width3ABfNKs3 = SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, f);
                if (z5) {
                    fBarComponent_8YUqYfo$lambda$1 = BarComponent_8YUqYfo$lambda$1(stateAnimateFloat) * f2;
                } else {
                    fBarComponent_8YUqYfo$lambda$1 = f2 * 0.25f;
                }
                Modifier modifierM2076height3ABfNKs3 = SizeKt.m2076height3ABfNKs(modifierM2095width3ABfNKs3, Dp.m9424constructorimpl(fBarComponent_8YUqYfo$lambda$1));
                if (z5) {
                    waveBlue = BarComponent_8YUqYfo$lambda$0(stateM1343animateColorDTcfvLk);
                } else {
                    waveBlue = ColorKt.getWaveBlue();
                }
                BoxKt.Box(BackgroundKt.m1455backgroundbw27NRU$default(modifierM2076height3ABfNKs3, waveBlue, null, 2, null), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z4 = z5;
            }
            f5 = f4;
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.SmartIconKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SmartIconKt.BarComponent_8YUqYfo$lambda$3(f, f2, j, i, f5, z4, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        z2 = z;
        if ((74899 & i4) != 74898) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (composerStartRestartGroup.shouldExecute(z3, i4 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
            z4 = z2;
        } else {
            if (i7 != 0) {
                f6 = 0.25f;
            } else {
                f6 = f4;
            }
            if (i5 != 0) {
                z5 = false;
            } else {
                z5 = z2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1012848744, i4, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.loading.BarComponent (SmartIcon.kt:55)");
            }
            InfiniteTransition infiniteTransitionRememberInfiniteTransition4 = InfiniteTransitionKt.rememberInfiniteTransition(null, composerStartRestartGroup, 0, 1);
            stateM1343animateColorDTcfvLk = TransitionKt.m1343animateColorDTcfvLk(infiniteTransitionRememberInfiniteTransition4, ColorKt.getWaveBlue(), ColorKt.getWaveDarkPurple(), AnimationSpecKt.m1362infiniteRepeatable9IiC70o(AnimationSpecKt.tween$default(825, 0, EasingKt.getLinearEasing(), 2, null), RepeatMode.Reverse, StartOffset.m1395constructorimpl$default(i, 0, 2, null)), null, composerStartRestartGroup, InfiniteTransition.$stable | 432 | (InfiniteRepeatableSpec.$stable << 9), 8);
            composerStartRestartGroup = composerStartRestartGroup;
            f4 = f6;
            stateAnimateFloat = InfiniteTransitionKt.animateFloat(infiniteTransitionRememberInfiniteTransition4, f4, 1.0f, AnimationSpecKt.m1362infiniteRepeatable9IiC70o(AnimationSpecKt.tween$default(825, 0, EasingFunctionsKt.getEaseInOut(), 2, null), RepeatMode.Reverse, StartOffset.m1395constructorimpl$default(i, 0, 2, null)), null, composerStartRestartGroup, InfiniteTransition.$stable | 384 | ((i4 >> 9) & 112) | (InfiniteRepeatableSpec.$stable << 9), 8);
            Modifier modifierM1455backgroundbw27NRU$default4 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.m2076height3ABfNKs(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, f), f2), j, null, 2, null);
            Arrangement.Vertical bottom4 = Arrangement.INSTANCE.getBottom();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(bottom4, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1455backgroundbw27NRU$default4);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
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
            Composer composerM5689constructorimpl4 = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl4, measurePolicyColumnMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1167136225, "C89@2820L196:SmartIcon.kt#embway");
            Modifier modifierM2095width3ABfNKs4 = SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, f);
            if (z5) {
                fBarComponent_8YUqYfo$lambda$1 = BarComponent_8YUqYfo$lambda$1(stateAnimateFloat) * f2;
            } else {
                fBarComponent_8YUqYfo$lambda$1 = f2 * 0.25f;
            }
            Modifier modifierM2076height3ABfNKs4 = SizeKt.m2076height3ABfNKs(modifierM2095width3ABfNKs4, Dp.m9424constructorimpl(fBarComponent_8YUqYfo$lambda$1));
            if (z5) {
                waveBlue = BarComponent_8YUqYfo$lambda$0(stateM1343animateColorDTcfvLk);
            } else {
                waveBlue = ColorKt.getWaveBlue();
            }
            BoxKt.Box(BackgroundKt.m1455backgroundbw27NRU$default(modifierM2076height3ABfNKs4, waveBlue, null, 2, null), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z4 = z5;
        }
        f5 = f4;
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.SmartIconKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SmartIconKt.BarComponent_8YUqYfo$lambda$3(f, f2, j, i, f5, z4, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void Preview_SmartIcon(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1647469281);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(Preview_SmartIcon)100@3078L22:SmartIcon.kt#embway");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1647469281, i, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.loading.Preview_SmartIcon (SmartIcon.kt:99)");
            }
            m11363SmartIconrwIm2Ao(Dp.m9424constructorimpl(60.0f), true, 0.0f, 0L, composerStartRestartGroup, 54, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.loading.SmartIconKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SmartIconKt.Preview_SmartIcon$lambda$0(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final long BarComponent_8YUqYfo$lambda$0(State<Color> state) {
        return state.getValue().m6597unboximpl();
    }

    private static final float BarComponent_8YUqYfo$lambda$1(State<Float> state) {
        return state.getValue().floatValue();
    }
}
