package com.cccis.cccone.views.myPay.paySheet.paysheetView.totals;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.views.myPay.paySheet.paysheetView.totals.sections.TotalSectionViewKt;
import com.cccis.cccone.views.myPay.paySheet.paysheetView.totals.sections.TotalsSectionViewModel;
import com.cccis.cccone.xrfmobile.ColorsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PaysheetTotalsView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001a'\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\nH\u0007¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"PaysheetTotalsView", "", "model", "Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/totals/PaysheetTotalsViewModel;", "(Lcom/cccis/cccone/views/myPay/paySheet/paysheetView/totals/PaysheetTotalsViewModel;Landroidx/compose/runtime/Composer;I)V", "TotalRowView", "label", "", "amount", "fontWeight", "Landroidx/compose/ui/text/font/FontWeight;", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/runtime/Composer;II)V", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class PaysheetTotalsViewKt {
    static final Unit PaysheetTotalsView$lambda$1(PaysheetTotalsViewModel paysheetTotalsViewModel, int i, Composer composer, int i2) {
        PaysheetTotalsView(paysheetTotalsViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit TotalRowView$lambda$1(String str, String str2, FontWeight fontWeight, int i, int i2, Composer composer, int i3) {
        TotalRowView(str, str2, fontWeight, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void PaysheetTotalsView(final PaysheetTotalsViewModel model, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(model, "model");
        Composer composerStartRestartGroup = composer.startRestartGroup(1857131523);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(PaysheetTotalsView)N(model)25@1122L1009:PaysheetTotalsView.kt#83ohq1");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(model) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1857131523, i2, -1, "com.cccis.cccone.views.myPay.paySheet.paysheetView.totals.PaysheetTotalsView (PaysheetTotalsView.kt:24)");
            }
            Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(BackgroundKt.m1455backgroundbw27NRU$default(Modifier.INSTANCE, ColorsKt.getPartUkGroupBg(), null, 2, null), 0.0f, Dp.m9424constructorimpl(15.0f), 0.0f, 0.0f, 13, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2048paddingqDBjuR0$default);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1822684904, "C40@1807L213:PaysheetTotalsView.kt#83ohq1");
            TotalsSectionViewModel hourlySection = model.getHourlySection();
            if (hourlySection == null) {
                composerStartRestartGroup.startReplaceGroup(1822678392);
            } else {
                composerStartRestartGroup.startReplaceGroup(1822678393);
                ComposerKt.sourceInformation(composerStartRestartGroup, "*29@1242L20");
                TotalSectionViewKt.TotalSectionView(hourlySection, null, composerStartRestartGroup, 0, 2);
            }
            composerStartRestartGroup.endReplaceGroup();
            TotalsSectionViewModel overtime1Section = model.getOvertime1Section();
            if (overtime1Section == null) {
                composerStartRestartGroup.startReplaceGroup(1822738904);
            } else {
                composerStartRestartGroup.startReplaceGroup(1822738905);
                ComposerKt.sourceInformation(composerStartRestartGroup, "*30@1303L20");
                TotalSectionViewKt.TotalSectionView(overtime1Section, null, composerStartRestartGroup, 0, 2);
            }
            composerStartRestartGroup.endReplaceGroup();
            TotalsSectionViewModel overtime2Section = model.getOvertime2Section();
            if (overtime2Section == null) {
                composerStartRestartGroup.startReplaceGroup(1822799416);
            } else {
                composerStartRestartGroup.startReplaceGroup(1822799417);
                ComposerKt.sourceInformation(composerStartRestartGroup, "*31@1364L20");
                TotalSectionViewKt.TotalSectionView(overtime2Section, null, composerStartRestartGroup, 0, 2);
            }
            composerStartRestartGroup.endReplaceGroup();
            TotalsSectionViewModel flatRateSection = model.getFlatRateSection();
            if (flatRateSection == null) {
                composerStartRestartGroup.startReplaceGroup(1822858936);
            } else {
                composerStartRestartGroup.startReplaceGroup(1822858937);
                ComposerKt.sourceInformation(composerStartRestartGroup, "*32@1424L20");
                TotalSectionViewKt.TotalSectionView(flatRateSection, null, composerStartRestartGroup, 0, 2);
            }
            composerStartRestartGroup.endReplaceGroup();
            TotalsSectionViewModel salarySection = model.getSalarySection();
            if (salarySection == null) {
                composerStartRestartGroup.startReplaceGroup(1822916472);
            } else {
                composerStartRestartGroup.startReplaceGroup(1822916473);
                ComposerKt.sourceInformation(composerStartRestartGroup, "*33@1482L20");
                TotalSectionViewKt.TotalSectionView(salarySection, null, composerStartRestartGroup, 0, 2);
            }
            composerStartRestartGroup.endReplaceGroup();
            TotalsSectionViewModel teamSection = model.getTeamSection();
            if (teamSection == null) {
                composerStartRestartGroup.startReplaceGroup(1822972024);
            } else {
                composerStartRestartGroup.startReplaceGroup(1822972025);
                ComposerKt.sourceInformation(composerStartRestartGroup, "*34@1538L20");
                TotalSectionViewKt.TotalSectionView(teamSection, null, composerStartRestartGroup, 0, 2);
            }
            composerStartRestartGroup.endReplaceGroup();
            TotalsSectionViewModel bonusSection = model.getBonusSection();
            if (bonusSection == null) {
                composerStartRestartGroup.startReplaceGroup(1823028568);
            } else {
                composerStartRestartGroup.startReplaceGroup(1823028569);
                ComposerKt.sourceInformation(composerStartRestartGroup, "*35@1595L20");
                TotalSectionViewKt.TotalSectionView(bonusSection, null, composerStartRestartGroup, 0, 2);
            }
            composerStartRestartGroup.endReplaceGroup();
            TotalsSectionViewModel guaranteeSection = model.getGuaranteeSection();
            if (guaranteeSection == null) {
                composerStartRestartGroup.startReplaceGroup(1823089080);
            } else {
                composerStartRestartGroup.startReplaceGroup(1823089081);
                ComposerKt.sourceInformation(composerStartRestartGroup, "*36@1656L20");
                TotalSectionViewKt.TotalSectionView(guaranteeSection, null, composerStartRestartGroup, 0, 2);
            }
            composerStartRestartGroup.endReplaceGroup();
            TotalsSectionViewModel advanceSection = model.getAdvanceSection();
            if (advanceSection == null) {
                composerStartRestartGroup.startReplaceGroup(1823147608);
            } else {
                composerStartRestartGroup.startReplaceGroup(1823147609);
                ComposerKt.sourceInformation(composerStartRestartGroup, "*37@1715L20");
                TotalSectionViewKt.TotalSectionView(advanceSection, null, composerStartRestartGroup, 0, 2);
            }
            composerStartRestartGroup.endReplaceGroup();
            TotalsSectionViewModel otherPaySection = model.getOtherPaySection();
            if (otherPaySection == null) {
                composerStartRestartGroup.startReplaceGroup(1823207128);
            } else {
                composerStartRestartGroup.startReplaceGroup(1823207129);
                ComposerKt.sourceInformation(composerStartRestartGroup, "*38@1775L20");
                TotalSectionViewKt.TotalSectionView(otherPaySection, null, composerStartRestartGroup, 0, 2);
            }
            composerStartRestartGroup.endReplaceGroup();
            composer2 = composerStartRestartGroup;
            DividerKt.m3624HorizontalDivider9IZ8Weo(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(SizeKt.m2076height3ABfNKs(PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m9424constructorimpl(16.0f), Dp.m9424constructorimpl(15.0f), Dp.m9424constructorimpl(16.0f), 0.0f, 8, null), Dp.m9424constructorimpl(1.0f)), 0.0f, 1, null), ColorKt.getGrey68(), null, 2, null), 0.0f, 0L, composer2, 0, 6);
            String paysheetTotalAmountString = model.getPaysheetTotalAmountString();
            if (paysheetTotalAmountString != null) {
                composer2.startReplaceGroup(1823499831);
                ComposerKt.sourceInformation(composer2, "*49@2081L34");
                TotalRowView("PAYSHEET TOTAL", paysheetTotalAmountString, null, composer2, 6, 4);
                composer2 = composer2;
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(1823499830);
                composer2.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.paysheetView.totals.PaysheetTotalsViewKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PaysheetTotalsViewKt.PaysheetTotalsView$lambda$1(model, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0063  */
    /* JADX WARN: Code duplicated, block: B:31:0x0065  */
    /* JADX WARN: Code duplicated, block: B:34:0x006e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0070  */
    /* JADX WARN: Code duplicated, block: B:36:0x0079  */
    /* JADX WARN: Code duplicated, block: B:39:0x0081  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:45:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:49:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:50:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:53:0x01db  */
    /* JADX WARN: Code duplicated, block: B:55:? A[RETURN, SYNTHETIC] */
    public static final void TotalRowView(final String label, final String amount, FontWeight fontWeight, Composer composer, final int i, final int i2) {
        int i3;
        FontWeight fontWeight2;
        boolean z;
        Composer composer2;
        final FontWeight fontWeight3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        FontWeight normal;
        Function0<ComposeUiNode> constructor;
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Composer composerStartRestartGroup = composer.startRestartGroup(-766968006);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TotalRowView)N(label,amount,fontWeight)56@2245L511:PaysheetTotalsView.kt#83ohq1");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(label) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(amount) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 == 0) {
            if ((i & 384) == 0) {
                fontWeight2 = fontWeight;
                i3 |= composerStartRestartGroup.changed(fontWeight2) ? 256 : 128;
            }
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
            } else {
                if (i4 != 0) {
                    normal = FontWeight.INSTANCE.getNormal();
                } else {
                    normal = fontWeight2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-766968006, i3, -1, "com.cccis.cccone.views.myPay.paySheet.paysheetView.totals.TotalRowView (PaysheetTotalsView.kt:55)");
                }
                Modifier modifierM2046paddingVpY3zN4$default = PaddingKt.m2046paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(63.0f)), 0.0f, 1, null), Dp.m9424constructorimpl(16.0f), 0.0f, 2, null);
                Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composerStartRestartGroup, 54);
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
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1743183771, "C64@2494L105,70@2609L141:PaysheetTotalsView.kt#83ohq1");
                int i5 = i3;
                composer2 = composerStartRestartGroup;
                TextKt.m4297TextNvy7gAk(label, null, ColorKt.getSecondaryText(), null, TextUnitKt.getSp(14), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, (i5 & 14) | 24960, 0, 262122);
                fontWeight2 = normal;
                TextKt.m4297TextNvy7gAk(amount, null, ColorKt.getPrimaryText(), null, TextUnitKt.getSp(15), null, fontWeight2, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, ((i5 >> 3) & 14) | 24960 | ((i5 << 12) & 3670016), 0, 262058);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            fontWeight3 = fontWeight2;
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.paysheetView.totals.PaysheetTotalsViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PaysheetTotalsViewKt.TotalRowView$lambda$1(label, amount, fontWeight3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        fontWeight2 = fontWeight;
        if ((i3 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                normal = FontWeight.INSTANCE.getNormal();
            } else {
                normal = fontWeight2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-766968006, i3, -1, "com.cccis.cccone.views.myPay.paySheet.paysheetView.totals.TotalRowView (PaysheetTotalsView.kt:55)");
            }
            Modifier modifierM2046paddingVpY3zN4$default2 = PaddingKt.m2046paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(63.0f)), 0.0f, 1, null), Dp.m9424constructorimpl(16.0f), 0.0f, 2, null);
            Arrangement.HorizontalOrVertical spaceBetween2 = Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(spaceBetween2, centerVertically2, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2046paddingVpY3zN4$default2);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1743183771, "C64@2494L105,70@2609L141:PaysheetTotalsView.kt#83ohq1");
            int i6 = i3;
            composer2 = composerStartRestartGroup;
            TextKt.m4297TextNvy7gAk(label, null, ColorKt.getSecondaryText(), null, TextUnitKt.getSp(14), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, (i6 & 14) | 24960, 0, 262122);
            fontWeight2 = normal;
            TextKt.m4297TextNvy7gAk(amount, null, ColorKt.getPrimaryText(), null, TextUnitKt.getSp(15), null, fontWeight2, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, ((i6 >> 3) & 14) | 24960 | ((i6 << 12) & 3670016), 0, 262058);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        fontWeight3 = fontWeight2;
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myPay.paySheet.paysheetView.totals.PaysheetTotalsViewKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PaysheetTotalsViewKt.TotalRowView$lambda$1(label, amount, fontWeight3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
