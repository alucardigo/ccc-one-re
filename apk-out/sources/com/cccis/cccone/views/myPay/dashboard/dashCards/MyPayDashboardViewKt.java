package com.cccis.cccone.views.myPay.dashboard.dashCards;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.ScaffoldKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.views.myPay.dashboard.dashCards.models.EmptyPayCardViewModel;
import com.cccis.cccone.views.myPay.dashboard.dashCards.models.IPayCardViewModel;
import com.cccis.cccone.views.myPay.dashboard.dashCards.models.PayCardViewModel;
import com.cccis.cccone.views.myPay.dashboard.dashCards.views.PayCardEmptyViewKt;
import com.cccis.cccone.views.myPay.dashboard.dashCards.views.PayCardViewKt;
import com.cccis.cccone.views.myPay.dashboard.myDocuments.MyDocumentsViewKt;
import com.cccis.cccone.views.myPay.dashboard.myDocuments.MyDocumentsViewModel;
import com.cccis.cccone.views.myPay.dashboard.myInformation.MyInformationViewKt;
import com.cccis.cccone.views.myPay.dashboard.myInformation.MyInformationViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MyPayDashboardView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001d\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a\u001d\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"MyPayDashboardView", "", "viewModel", "Lcom/cccis/cccone/views/myPay/dashboard/dashCards/MyPayDashboardViewModel;", "delegate", "Lcom/cccis/cccone/views/myPay/dashboard/dashCards/MyPayDashboardDelegate;", "(Lcom/cccis/cccone/views/myPay/dashboard/dashCards/MyPayDashboardViewModel;Lcom/cccis/cccone/views/myPay/dashboard/dashCards/MyPayDashboardDelegate;Landroidx/compose/runtime/Composer;I)V", "MyPayDashboardContent", "padding", "Landroidx/compose/foundation/layout/PaddingValues;", "(Landroidx/compose/foundation/layout/PaddingValues;Lcom/cccis/cccone/views/myPay/dashboard/dashCards/MyPayDashboardViewModel;Landroidx/compose/runtime/Composer;I)V", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class MyPayDashboardViewKt {
    static final Unit MyPayDashboardContent$lambda$1(PaddingValues paddingValues, MyPayDashboardViewModel myPayDashboardViewModel, int i, Composer composer, int i2) {
        MyPayDashboardContent(paddingValues, myPayDashboardViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit MyPayDashboardView$lambda$2(MyPayDashboardViewModel myPayDashboardViewModel, MyPayDashboardDelegate myPayDashboardDelegate, int i, Composer composer, int i2) {
        MyPayDashboardView(myPayDashboardViewModel, myPayDashboardDelegate, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void MyPayDashboardView(final MyPayDashboardViewModel viewModel, final MyPayDashboardDelegate delegate, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Composer composerStartRestartGroup = composer.startRestartGroup(305734707);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(MyPayDashboardView)N(viewModel,delegate)33@1529L56,34@1592L68,32@1502L158:MyPayDashboardView.kt#2fsww8");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? composerStartRestartGroup.changed(delegate) : composerStartRestartGroup.changedInstance(delegate) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(305734707, i2, -1, "com.cccis.cccone.views.myPay.dashboard.dashCards.MyPayDashboardView (MyPayDashboardView.kt:31)");
            }
            composer2 = composerStartRestartGroup;
            ScaffoldKt.m3138Scaffold27mzLpw(null, null, ComposableLambdaKt.rememberComposableLambda(590166286, true, new Function2() { // from class: com.cccis.cccone.views.myPay.dashboard.dashCards.MyPayDashboardViewKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MyPayDashboardViewKt.MyPayDashboardView$lambda$0(delegate, viewModel, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(321110325, true, new Function3() { // from class: com.cccis.cccone.views.myPay.dashboard.dashCards.MyPayDashboardViewKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MyPayDashboardViewKt.MyPayDashboardView$lambda$1(viewModel, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composer2, 384, 12582912, 131067);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myPay.dashboard.dashCards.MyPayDashboardViewKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MyPayDashboardViewKt.MyPayDashboardView$lambda$2(viewModel, delegate, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit MyPayDashboardView$lambda$0(MyPayDashboardDelegate myPayDashboardDelegate, MyPayDashboardViewModel myPayDashboardViewModel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C33@1531L52:MyPayDashboardView.kt#2fsww8");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(590166286, i, -1, "com.cccis.cccone.views.myPay.dashboard.dashCards.MyPayDashboardView.<anonymous> (MyPayDashboardView.kt:33)");
            }
            MyPayTopBarViewKt.MyPayTopBarView(myPayDashboardDelegate, myPayDashboardViewModel.getAllowMyPayDebug(), composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit MyPayDashboardView$lambda$1(MyPayDashboardViewModel myPayDashboardViewModel, PaddingValues padding, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(padding, "padding");
        ComposerKt.sourceInformation(composer, "CN(padding)35@1613L41:MyPayDashboardView.kt#2fsww8");
        if ((i & 6) == 0) {
            i |= composer.changed(padding) ? 4 : 2;
        }
        if (!composer.shouldExecute((i & 19) != 18, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(321110325, i, -1, "com.cccis.cccone.views.myPay.dashboard.dashCards.MyPayDashboardView.<anonymous> (MyPayDashboardView.kt:35)");
            }
            MyPayDashboardContent(padding, myPayDashboardViewModel, composer, i & 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void MyPayDashboardContent(final PaddingValues padding, final MyPayDashboardViewModel viewModel, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(padding, "padding");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Composer composerStartRestartGroup = composer.startRestartGroup(188462703);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(MyPayDashboardContent)N(padding,viewModel)42@1787L21,44@1814L987:MyPayDashboardView.kt#2fsww8");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(padding) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(viewModel) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(188462703, i2, -1, "com.cccis.cccone.views.myPay.dashboard.dashCards.MyPayDashboardContent (MyPayDashboardView.kt:41)");
            }
            Modifier modifierVerticalScroll$default = ScrollKt.verticalScroll$default(BackgroundKt.m1455backgroundbw27NRU$default(PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), padding), ColorKt.getPrimaryBg(), null, 2, null), ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), false, null, false, 14, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierVerticalScroll$default);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2115091122, "C51@1999L41:MyPayDashboardView.kt#2fsww8");
            SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(20.0f)), composerStartRestartGroup, 6);
            IPayCardViewModel currentPayPeriodCard = viewModel.getCurrentPayPeriodCard();
            PayCardViewModel payCardViewModel = currentPayPeriodCard instanceof PayCardViewModel ? (PayCardViewModel) currentPayPeriodCard : null;
            if (payCardViewModel != null) {
                composerStartRestartGroup.startReplaceGroup(-2115007113);
                ComposerKt.sourceInformation(composerStartRestartGroup, "*54@2129L26,55@2168L41");
                PayCardViewKt.PayCardView(payCardViewModel, viewModel, composerStartRestartGroup, i2 & 112);
                SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(15.0f)), composerStartRestartGroup, 6);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-2115007114);
                composerStartRestartGroup.endReplaceGroup();
            }
            IPayCardViewModel lastPayPeriodCard = viewModel.getLastPayPeriodCard();
            if (lastPayPeriodCard != null) {
                composerStartRestartGroup.startReplaceGroup(-2114850780);
                ComposerKt.sourceInformation(composerStartRestartGroup, "*64@2468L41");
                if (lastPayPeriodCard instanceof PayCardViewModel) {
                    composerStartRestartGroup.startReplaceGroup(1329099052);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "60@2327L26");
                    PayCardViewKt.PayCardView((PayCardViewModel) lastPayPeriodCard, viewModel, composerStartRestartGroup, i2 & 112);
                    composerStartRestartGroup.endReplaceGroup();
                } else if (lastPayPeriodCard instanceof EmptyPayCardViewModel) {
                    composerStartRestartGroup.startReplaceGroup(1329101314);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "61@2398L16");
                    PayCardEmptyViewKt.EmptyPayCard((EmptyPayCardViewModel) lastPayPeriodCard, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1747491986);
                    composerStartRestartGroup.endReplaceGroup();
                }
                SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(15.0f)), composerStartRestartGroup, 6);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-2114850781);
                composerStartRestartGroup.endReplaceGroup();
            }
            MyDocumentsViewModel myDocumentsVM = viewModel.getMyDocumentsVM();
            if (myDocumentsVM != null) {
                composerStartRestartGroup.startReplaceGroup(-2114562108);
                ComposerKt.sourceInformation(composerStartRestartGroup, "*68@2572L19,69@2604L41");
                MyDocumentsViewKt.MyDocumentsView(myDocumentsVM, composerStartRestartGroup, 0);
                SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(15.0f)), composerStartRestartGroup, 6);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-2114562109);
                composerStartRestartGroup.endReplaceGroup();
            }
            MyInformationViewModel myInformationVM = viewModel.getMyInformationVM();
            if (myInformationVM != null) {
                composerStartRestartGroup.startReplaceGroup(-2114425150);
                ComposerKt.sourceInformation(composerStartRestartGroup, "*73@2710L21,74@2744L41");
                MyInformationViewKt.MyInformationView(myInformationVM, composerStartRestartGroup, 0);
                SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(15.0f)), composerStartRestartGroup, 6);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-2114425151);
                composerStartRestartGroup.endReplaceGroup();
            }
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myPay.dashboard.dashCards.MyPayDashboardViewKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MyPayDashboardViewKt.MyPayDashboardContent$lambda$1(padding, viewModel, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
