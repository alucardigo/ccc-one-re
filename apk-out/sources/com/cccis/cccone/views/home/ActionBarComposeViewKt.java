package com.cccis.cccone.views.home;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.IconKt;
import androidx.compose.material.SurfaceKt;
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
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.cccis.cccone.R;
import com.cccis.cccone.app.beamer.BeamerFeedViewModel;
import com.cccis.cccone.app.beamer.BeamerModelsKt;
import com.cccis.cccone.app.ui.NavigationTarget;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.views.main.navigation.RootNavigator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: ActionBarComposeView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aI\u0010\u0000\u001a\u00020\u00012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0002\u0010\f\u001a\r\u0010\r\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u000e¨\u0006\u000f"}, d2 = {"ActionBarComposeView", "", "rootNavigator", "Lcom/cccis/cccone/views/main/navigation/RootNavigator;", "delegate", "Lcom/cccis/cccone/views/home/ActionBarViewController$Delegate;", "analyticsDelegate", "Lcom/cccis/cccone/views/home/ActionBarViewController$AnalyticsDelegate;", "beamerFeedViewModel", "Lcom/cccis/cccone/app/beamer/BeamerFeedViewModel;", "actionsDelegate", "Lcom/cccis/cccone/views/home/ActionBarActionsDelegate;", "(Lcom/cccis/cccone/views/main/navigation/RootNavigator;Lcom/cccis/cccone/views/home/ActionBarViewController$Delegate;Lcom/cccis/cccone/views/home/ActionBarViewController$AnalyticsDelegate;Lcom/cccis/cccone/app/beamer/BeamerFeedViewModel;Lcom/cccis/cccone/views/home/ActionBarActionsDelegate;Landroidx/compose/runtime/Composer;II)V", "Preview_ActionBarComposeView", "(Landroidx/compose/runtime/Composer;I)V", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ActionBarComposeViewKt {
    static final Unit ActionBarComposeView$lambda$1(RootNavigator rootNavigator, ActionBarViewController.Delegate delegate, ActionBarViewController.AnalyticsDelegate analyticsDelegate, BeamerFeedViewModel beamerFeedViewModel, ActionBarActionsDelegate actionBarActionsDelegate, int i, int i2, Composer composer, int i3) {
        ActionBarComposeView(rootNavigator, delegate, analyticsDelegate, beamerFeedViewModel, actionBarActionsDelegate, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit Preview_ActionBarComposeView$lambda$2(int i, Composer composer, int i2) {
        Preview_ActionBarComposeView(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:105:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:108:0x028e  */
    /* JADX WARN: Code duplicated, block: B:109:0x0293  */
    /* JADX WARN: Code duplicated, block: B:111:0x0296  */
    /* JADX WARN: Code duplicated, block: B:112:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:114:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:115:0x02be  */
    /* JADX WARN: Code duplicated, block: B:117:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:118:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:120:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:121:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:124:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:125:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:128:0x0347  */
    /* JADX WARN: Code duplicated, block: B:131:0x0353  */
    /* JADX WARN: Code duplicated, block: B:132:0x0357  */
    /* JADX WARN: Code duplicated, block: B:141:0x03da  */
    /* JADX WARN: Code duplicated, block: B:146:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:149:0x0429  */
    /* JADX WARN: Code duplicated, block: B:150:0x047e  */
    /* JADX WARN: Code duplicated, block: B:159:0x04d6  */
    /* JADX WARN: Code duplicated, block: B:164:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:167:0x0539  */
    /* JADX WARN: Code duplicated, block: B:169:0x0541  */
    /* JADX WARN: Code duplicated, block: B:172:0x0550  */
    /* JADX WARN: Code duplicated, block: B:174:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x0099  */
    /* JADX WARN: Code duplicated, block: B:53:0x009c  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:60:0x00af  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:65:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:66:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:71:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:72:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:81:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:87:0x0160  */
    /* JADX WARN: Code duplicated, block: B:90:0x016c  */
    /* JADX WARN: Code duplicated, block: B:91:0x0170  */
    public static final void ActionBarComposeView(RootNavigator rootNavigator, ActionBarViewController.Delegate delegate, ActionBarViewController.AnalyticsDelegate analyticsDelegate, BeamerFeedViewModel beamerFeedViewModel, ActionBarActionsDelegate actionBarActionsDelegate, Composer composer, final int i, final int i2) {
        RootNavigator rootNavigator2;
        int i3;
        int i4;
        boolean zChangedInstance;
        int i5;
        int i6;
        boolean z;
        final BeamerFeedViewModel beamerFeedViewModel2;
        final ActionBarViewController.AnalyticsDelegate analyticsDelegate2;
        final RootNavigator rootNavigator3;
        final ActionBarActionsDelegate actionBarActionsDelegate2;
        final ActionBarViewController.Delegate delegate2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        final RootNavigator rootNavigator4;
        BeamerFeedViewModel beamerFeedViewModel3;
        Function0<ComposeUiNode> constructor;
        boolean z2;
        Object objRememberedValue;
        State stateCollectAsState;
        StateFlow<String> url;
        int i7;
        State stateCollectAsState2;
        final String str;
        StateFlow<Boolean> stateFlowIsNew;
        boolean zBooleanValue;
        Function0<ComposeUiNode> constructor2;
        boolean z3;
        boolean z4;
        Object objRememberedValue2;
        boolean z5;
        boolean zChangedInstance2;
        Object objRememberedValue3;
        final ActionBarViewController.Delegate delegate3 = delegate;
        final ActionBarViewController.AnalyticsDelegate analyticsDelegate3 = analyticsDelegate;
        final ActionBarActionsDelegate actionBarActionsDelegate3 = actionBarActionsDelegate;
        Composer composerStartRestartGroup = composer.startRestartGroup(1393719162);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(ActionBarComposeView)N(rootNavigator,delegate,analyticsDelegate,beamerFeedViewModel,actionsDelegate)48@1904L2546:ActionBarComposeView.kt#14h98k");
        int i8 = i2 & 1;
        if (i8 != 0) {
            i3 = i | 6;
            rootNavigator2 = rootNavigator;
        } else if ((i & 6) == 0) {
            rootNavigator2 = rootNavigator;
            i3 = (composerStartRestartGroup.changedInstance(rootNavigator2) ? 4 : 2) | i;
        } else {
            rootNavigator2 = rootNavigator;
            i3 = i;
        }
        int i9 = i2 & 2;
        if (i9 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? composerStartRestartGroup.changed(delegate3) : composerStartRestartGroup.changedInstance(delegate3) ? 32 : 16;
        }
        int i10 = i2 & 4;
        if (i10 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= (i & 512) == 0 ? composerStartRestartGroup.changed(analyticsDelegate3) : composerStartRestartGroup.changedInstance(analyticsDelegate3) ? 256 : 128;
        }
        int i11 = i2 & 8;
        if (i11 == 0) {
            if ((i & 3072) == 0) {
                i3 |= composerStartRestartGroup.changedInstance(beamerFeedViewModel) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                i3 |= 24576;
            } else if ((i & 24576) == 0) {
                if ((i & 32768) == 0) {
                    zChangedInstance = composerStartRestartGroup.changed(actionBarActionsDelegate3);
                } else {
                    zChangedInstance = composerStartRestartGroup.changedInstance(actionBarActionsDelegate3);
                }
                if (zChangedInstance) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            i6 = i3;
            if ((i6 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i6 & 1)) {
                if (i8 != 0) {
                    rootNavigator4 = null;
                } else {
                    rootNavigator4 = rootNavigator2;
                }
                if (i9 != 0) {
                    delegate3 = null;
                }
                if (i10 != 0) {
                    analyticsDelegate3 = null;
                }
                if (i11 != 0) {
                    beamerFeedViewModel3 = null;
                } else {
                    beamerFeedViewModel3 = beamerFeedViewModel;
                }
                if (i4 != 0) {
                    actionBarActionsDelegate3 = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1393719162, i6, -1, "com.cccis.cccone.views.home.ActionBarComposeView (ActionBarComposeView.kt:46)");
                }
                Modifier modifierM2046paddingVpY3zN4$default = PaddingKt.m2046paddingVpY3zN4$default(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(BackgroundKt.m1455backgroundbw27NRU$default(Modifier.INSTANCE, ColorKt.getPrimaryBlue(), null, 2, null), 0.0f, 1, null), Dp.m9424constructorimpl(65.0f)), Dp.m9424constructorimpl(16.0f), 0.0f, 2, null);
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2046paddingVpY3zN4$default);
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
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1044622639, "C61@2238L76,64@2358L44,58@2144L293,67@2447L40,73@2639L38,69@2497L215,76@2722L38,88@3228L762,106@3999L40,112@4175L142,116@4361L48,108@4049L395:ActionBarComposeView.kt#14h98k");
                Modifier modifierM2090size3ABfNKs = SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(23.0f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1557717374, "CC(remember):ActionBarComposeView.kt#9igjgp");
                if ((i6 & 112) != 32 || ((i6 & 64) != 0 && composerStartRestartGroup.changedInstance(delegate3))) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (z2 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.home.ActionBarComposeViewKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ActionBarComposeViewKt.ActionBarComposeView$lambda$0$0$0(delegate3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                stateCollectAsState = null;
                IconKt.m3073Iconww6aTOc(PainterResources_androidKt.painterResource(R.drawable.ic_nav_home, composerStartRestartGroup, 0), "", ClickableKt.m1490clickableoSLSa3U$default(modifierM2090size3ABfNKs, false, null, null, null, (Function0) objRememberedValue, 15, null), Color.INSTANCE.m6624getWhite0d7_KjU(), composerStartRestartGroup, Painter.$stable | 3120, 0);
                SpacerKt.Spacer(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(13.0f)), composerStartRestartGroup, 6);
                IconKt.m3073Iconww6aTOc(PainterResources_androidKt.painterResource(com.cccis.framework.ui.R.drawable.ic_logo, composerStartRestartGroup, 0), "", SizeKt.m2076height3ABfNKs(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(61.0f)), Dp.m9424constructorimpl(23.0f)), Color.INSTANCE.m6624getWhite0d7_KjU(), composerStartRestartGroup, Painter.$stable | 3504, 0);
                SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composerStartRestartGroup, 0);
                if (beamerFeedViewModel3 != null) {
                    url = beamerFeedViewModel3.getUrl();
                } else {
                    url = null;
                }
                if (url == null) {
                    composerStartRestartGroup.startReplaceGroup(-1043736165);
                    composerStartRestartGroup.endReplaceGroup();
                    stateCollectAsState2 = null;
                    i7 = 1;
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1557689562);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "86@3109L16");
                    i7 = 1;
                    stateCollectAsState2 = SnapshotStateKt.collectAsState(url, null, composerStartRestartGroup, 0, 1);
                    composerStartRestartGroup.endReplaceGroup();
                }
                if (stateCollectAsState2 != null) {
                    str = (String) stateCollectAsState2.getValue();
                } else {
                    str = null;
                }
                if (beamerFeedViewModel3 != null) {
                    stateFlowIsNew = beamerFeedViewModel3.isNew();
                } else {
                    stateFlowIsNew = null;
                }
                if (stateFlowIsNew == null) {
                    composerStartRestartGroup.startReplaceGroup(-1043658789);
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1557687066);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "87@3187L16");
                    stateCollectAsState = SnapshotStateKt.collectAsState(stateFlowIsNew, null, composerStartRestartGroup, 0, i7);
                }
                composerStartRestartGroup.endReplaceGroup();
                if (stateCollectAsState != null) {
                    zBooleanValue = ((Boolean) stateCollectAsState.getValue()).booleanValue();
                } else {
                    zBooleanValue = false;
                }
                Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(23.0f)), Dp.m9424constructorimpl(33.0f));
                Alignment center = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2076height3ABfNKs);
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
                Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -135180918, "C90@3410L242,98@3716L49,89@3331L489:ActionBarComposeView.kt#14h98k");
                Modifier modifierM2076height3ABfNKs2 = SizeKt.m2076height3ABfNKs(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(23.0f)), Dp.m9424constructorimpl(21.0f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -142905886, "CC(remember):ActionBarComposeView.kt#9igjgp");
                boolean zChanged = composerStartRestartGroup.changed(str);
                if ((57344 & i6) != 16384 || ((i6 & 32768) != 0 && composerStartRestartGroup.changedInstance(actionBarActionsDelegate3))) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = zChanged | z3;
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (z4 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.home.ActionBarComposeViewKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ActionBarComposeViewKt.ActionBarComposeView$lambda$0$1$0$0(str, actionBarActionsDelegate3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                IconKt.m3073Iconww6aTOc(PainterResources_androidKt.painterResource(R.drawable.ic_announcements, composerStartRestartGroup, 0), "", ClickableKt.m1490clickableoSLSa3U$default(modifierM2076height3ABfNKs2, false, null, null, null, (Function0) objRememberedValue2, 15, null), Color.INSTANCE.m6624getWhite0d7_KjU(), composerStartRestartGroup, Painter.$stable | 3120, 0);
                if (zBooleanValue) {
                    composerStartRestartGroup.startReplaceGroup(-134681199);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "103@3869L97");
                    BoxKt.Box(SizeKt.m2090size3ABfNKs(BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m9424constructorimpl(5.0f), 0.0f, 0.0f, Dp.m9424constructorimpl(18.0f), 6, null), RoundedCornerShapeKt.getCircleShape()), Color.INSTANCE.m6621getRed0d7_KjU(), null, 2, null), Dp.m9424constructorimpl(7.0f)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-134557230);
                    composerStartRestartGroup.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                SpacerKt.Spacer(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(13.0f)), composerStartRestartGroup, 6);
                Modifier modifierM2076height3ABfNKs3 = SizeKt.m2076height3ABfNKs(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(13.0f)), Dp.m9424constructorimpl(21.0f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1557655324, "CC(remember):ActionBarComposeView.kt#9igjgp");
                if ((i6 & 896) != 256 || ((i6 & 512) != 0 && composerStartRestartGroup.changedInstance(analyticsDelegate3))) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                zChangedInstance2 = composerStartRestartGroup.changedInstance(rootNavigator4) | z5;
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.views.home.ActionBarComposeViewKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ActionBarComposeViewKt.ActionBarComposeView$lambda$0$2$0(analyticsDelegate3, rootNavigator4);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                IconKt.m3073Iconww6aTOc(PainterResources_androidKt.painterResource(R.drawable.ic_help_toolbar, composerStartRestartGroup, 0), "", ClickableKt.m1490clickableoSLSa3U$default(modifierM2076height3ABfNKs3, false, null, null, null, (Function0) objRememberedValue3, 15, null), Color.INSTANCE.m6624getWhite0d7_KjU(), composerStartRestartGroup, Painter.$stable | 3120, 0);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                analyticsDelegate2 = analyticsDelegate3;
                rootNavigator3 = rootNavigator4;
                beamerFeedViewModel2 = beamerFeedViewModel3;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                beamerFeedViewModel2 = beamerFeedViewModel;
                analyticsDelegate2 = analyticsDelegate3;
                rootNavigator3 = rootNavigator2;
            }
            actionBarActionsDelegate2 = actionBarActionsDelegate3;
            delegate2 = delegate3;
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.ActionBarComposeViewKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ActionBarComposeViewKt.ActionBarComposeView$lambda$1(rootNavigator3, delegate2, analyticsDelegate2, beamerFeedViewModel2, actionBarActionsDelegate2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        i4 = i2 & 16;
        if (i4 != 0) {
            i3 |= 24576;
        } else if ((i & 24576) == 0) {
            if ((i & 32768) == 0) {
                zChangedInstance = composerStartRestartGroup.changed(actionBarActionsDelegate3);
            } else {
                zChangedInstance = composerStartRestartGroup.changedInstance(actionBarActionsDelegate3);
            }
            if (zChangedInstance) {
                i5 = 16384;
            } else {
                i5 = 8192;
            }
            i3 |= i5;
        }
        i6 = i3;
        if ((i6 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i6 & 1)) {
            if (i8 != 0) {
                rootNavigator4 = null;
            } else {
                rootNavigator4 = rootNavigator2;
            }
            if (i9 != 0) {
                delegate3 = null;
            }
            if (i10 != 0) {
                analyticsDelegate3 = null;
            }
            if (i11 != 0) {
                beamerFeedViewModel3 = null;
            } else {
                beamerFeedViewModel3 = beamerFeedViewModel;
            }
            if (i4 != 0) {
                actionBarActionsDelegate3 = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1393719162, i6, -1, "com.cccis.cccone.views.home.ActionBarComposeView (ActionBarComposeView.kt:46)");
            }
            Modifier modifierM2046paddingVpY3zN4$default2 = PaddingKt.m2046paddingVpY3zN4$default(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(BackgroundKt.m1455backgroundbw27NRU$default(Modifier.INSTANCE, ColorKt.getPrimaryBlue(), null, 2, null), 0.0f, 1, null), Dp.m9424constructorimpl(65.0f)), Dp.m9424constructorimpl(16.0f), 0.0f, 2, null);
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2046paddingVpY3zN4$default2);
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
            Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1044622639, "C61@2238L76,64@2358L44,58@2144L293,67@2447L40,73@2639L38,69@2497L215,76@2722L38,88@3228L762,106@3999L40,112@4175L142,116@4361L48,108@4049L395:ActionBarComposeView.kt#14h98k");
            Modifier modifierM2090size3ABfNKs2 = SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(23.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1557717374, "CC(remember):ActionBarComposeView.kt#9igjgp");
            if ((i6 & 112) != 32) {
                z2 = true;
            } else {
                z2 = true;
            }
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z2) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.home.ActionBarComposeViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ActionBarComposeViewKt.ActionBarComposeView$lambda$0$0$0(delegate3);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.home.ActionBarComposeViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ActionBarComposeViewKt.ActionBarComposeView$lambda$0$0$0(delegate3);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            stateCollectAsState = null;
            IconKt.m3073Iconww6aTOc(PainterResources_androidKt.painterResource(R.drawable.ic_nav_home, composerStartRestartGroup, 0), "", ClickableKt.m1490clickableoSLSa3U$default(modifierM2090size3ABfNKs2, false, null, null, null, (Function0) objRememberedValue, 15, null), Color.INSTANCE.m6624getWhite0d7_KjU(), composerStartRestartGroup, Painter.$stable | 3120, 0);
            SpacerKt.Spacer(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(13.0f)), composerStartRestartGroup, 6);
            IconKt.m3073Iconww6aTOc(PainterResources_androidKt.painterResource(com.cccis.framework.ui.R.drawable.ic_logo, composerStartRestartGroup, 0), "", SizeKt.m2076height3ABfNKs(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(61.0f)), Dp.m9424constructorimpl(23.0f)), Color.INSTANCE.m6624getWhite0d7_KjU(), composerStartRestartGroup, Painter.$stable | 3504, 0);
            SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), composerStartRestartGroup, 0);
            if (beamerFeedViewModel3 != null) {
                url = beamerFeedViewModel3.getUrl();
            } else {
                url = null;
            }
            if (url == null) {
                composerStartRestartGroup.startReplaceGroup(-1043736165);
                composerStartRestartGroup.endReplaceGroup();
                stateCollectAsState2 = null;
                i7 = 1;
            } else {
                composerStartRestartGroup.startReplaceGroup(-1557689562);
                ComposerKt.sourceInformation(composerStartRestartGroup, "86@3109L16");
                i7 = 1;
                stateCollectAsState2 = SnapshotStateKt.collectAsState(url, null, composerStartRestartGroup, 0, 1);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (stateCollectAsState2 != null) {
                str = (String) stateCollectAsState2.getValue();
            } else {
                str = null;
            }
            if (beamerFeedViewModel3 != null) {
                stateFlowIsNew = beamerFeedViewModel3.isNew();
            } else {
                stateFlowIsNew = null;
            }
            if (stateFlowIsNew == null) {
                composerStartRestartGroup.startReplaceGroup(-1043658789);
            } else {
                composerStartRestartGroup.startReplaceGroup(-1557687066);
                ComposerKt.sourceInformation(composerStartRestartGroup, "87@3187L16");
                stateCollectAsState = SnapshotStateKt.collectAsState(stateFlowIsNew, null, composerStartRestartGroup, 0, i7);
            }
            composerStartRestartGroup.endReplaceGroup();
            if (stateCollectAsState != null) {
                zBooleanValue = ((Boolean) stateCollectAsState.getValue()).booleanValue();
            } else {
                zBooleanValue = false;
            }
            Modifier modifierM2076height3ABfNKs4 = SizeKt.m2076height3ABfNKs(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(23.0f)), Dp.m9424constructorimpl(33.0f));
            Alignment center2 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2076height3ABfNKs4);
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
            Updater.m5697setimpl(composerM5689constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -135180918, "C90@3410L242,98@3716L49,89@3331L489:ActionBarComposeView.kt#14h98k");
            Modifier modifierM2076height3ABfNKs5 = SizeKt.m2076height3ABfNKs(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(23.0f)), Dp.m9424constructorimpl(21.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -142905886, "CC(remember):ActionBarComposeView.kt#9igjgp");
            boolean zChanged2 = composerStartRestartGroup.changed(str);
            if ((57344 & i6) != 16384) {
                z3 = true;
            } else {
                z3 = true;
            }
            z4 = zChanged2 | z3;
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (z4) {
                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.home.ActionBarComposeViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ActionBarComposeViewKt.ActionBarComposeView$lambda$0$1$0$0(str, actionBarActionsDelegate3);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.home.ActionBarComposeViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ActionBarComposeViewKt.ActionBarComposeView$lambda$0$1$0$0(str, actionBarActionsDelegate3);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            IconKt.m3073Iconww6aTOc(PainterResources_androidKt.painterResource(R.drawable.ic_announcements, composerStartRestartGroup, 0), "", ClickableKt.m1490clickableoSLSa3U$default(modifierM2076height3ABfNKs5, false, null, null, null, (Function0) objRememberedValue2, 15, null), Color.INSTANCE.m6624getWhite0d7_KjU(), composerStartRestartGroup, Painter.$stable | 3120, 0);
            if (zBooleanValue) {
                composerStartRestartGroup.startReplaceGroup(-134681199);
                ComposerKt.sourceInformation(composerStartRestartGroup, "103@3869L97");
                BoxKt.Box(SizeKt.m2090size3ABfNKs(BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m9424constructorimpl(5.0f), 0.0f, 0.0f, Dp.m9424constructorimpl(18.0f), 6, null), RoundedCornerShapeKt.getCircleShape()), Color.INSTANCE.m6621getRed0d7_KjU(), null, 2, null), Dp.m9424constructorimpl(7.0f)), composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-134557230);
                composerStartRestartGroup.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            SpacerKt.Spacer(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(13.0f)), composerStartRestartGroup, 6);
            Modifier modifierM2076height3ABfNKs6 = SizeKt.m2076height3ABfNKs(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(13.0f)), Dp.m9424constructorimpl(21.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1557655324, "CC(remember):ActionBarComposeView.kt#9igjgp");
            if ((i6 & 896) != 256) {
                z5 = true;
            } else {
                z5 = true;
            }
            zChangedInstance2 = composerStartRestartGroup.changedInstance(rootNavigator4) | z5;
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2) {
                objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.views.home.ActionBarComposeViewKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ActionBarComposeViewKt.ActionBarComposeView$lambda$0$2$0(analyticsDelegate3, rootNavigator4);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            } else {
                objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.views.home.ActionBarComposeViewKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ActionBarComposeViewKt.ActionBarComposeView$lambda$0$2$0(analyticsDelegate3, rootNavigator4);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            IconKt.m3073Iconww6aTOc(PainterResources_androidKt.painterResource(R.drawable.ic_help_toolbar, composerStartRestartGroup, 0), "", ClickableKt.m1490clickableoSLSa3U$default(modifierM2076height3ABfNKs6, false, null, null, null, (Function0) objRememberedValue3, 15, null), Color.INSTANCE.m6624getWhite0d7_KjU(), composerStartRestartGroup, Painter.$stable | 3120, 0);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            analyticsDelegate2 = analyticsDelegate3;
            rootNavigator3 = rootNavigator4;
            beamerFeedViewModel2 = beamerFeedViewModel3;
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            beamerFeedViewModel2 = beamerFeedViewModel;
            analyticsDelegate2 = analyticsDelegate3;
            rootNavigator3 = rootNavigator2;
        }
        actionBarActionsDelegate2 = actionBarActionsDelegate3;
        delegate2 = delegate3;
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.ActionBarComposeViewKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ActionBarComposeViewKt.ActionBarComposeView$lambda$1(rootNavigator3, delegate2, analyticsDelegate2, beamerFeedViewModel2, actionBarActionsDelegate2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActionBarComposeView$lambda$0$0$0(ActionBarViewController.Delegate delegate) {
        if (delegate != null) {
            delegate.onHamburgerButtonClicked();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActionBarComposeView$lambda$0$1$0$0(String str, ActionBarActionsDelegate actionBarActionsDelegate) {
        if (str != null) {
            if (actionBarActionsDelegate != null) {
                actionBarActionsDelegate.viewAnnouncements();
            }
        } else if (actionBarActionsDelegate != null) {
            actionBarActionsDelegate.showAnnouncementsError();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActionBarComposeView$lambda$0$2$0(ActionBarViewController.AnalyticsDelegate analyticsDelegate, RootNavigator rootNavigator) {
        if (analyticsDelegate != null) {
            analyticsDelegate.trackHelpSelected();
        }
        if (rootNavigator != null) {
            rootNavigator.navTo(NavigationTarget.HELP);
        }
        return Unit.INSTANCE;
    }

    public static final void Preview_ActionBarComposeView(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-380840789);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(Preview_ActionBarComposeView)127@4658L2,127@4662L68,127@4640L90:ActionBarComposeView.kt#14h98k");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-380840789, i, -1, "com.cccis.cccone.views.home.Preview_ActionBarComposeView (ActionBarComposeView.kt:125)");
            }
            final BeamerFeedViewModel beamerFeedViewModelMockBeamerVM = BeamerModelsKt.mockBeamerVM();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -915775091, "CC(remember):ActionBarComposeView.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.home.ActionBarComposeViewKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            SurfaceKt.m3180SurfaceLPr_se0((Function0) objRememberedValue, null, false, null, 0L, 0L, null, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1351707580, true, new Function2() { // from class: com.cccis.cccone.views.home.ActionBarComposeViewKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ActionBarComposeViewKt.Preview_ActionBarComposeView$lambda$1(beamerFeedViewModelMockBeamerVM, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 805306374, TypedValues.PositionType.TYPE_POSITION_TYPE);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.ActionBarComposeViewKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ActionBarComposeViewKt.Preview_ActionBarComposeView$lambda$2(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit Preview_ActionBarComposeView$lambda$1(BeamerFeedViewModel beamerFeedViewModel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C128@4672L52:ActionBarComposeView.kt#14h98k");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1351707580, i, -1, "com.cccis.cccone.views.home.Preview_ActionBarComposeView.<anonymous> (ActionBarComposeView.kt:128)");
            }
            ActionBarComposeView(null, null, null, beamerFeedViewModel, null, composer, 0, 23);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
