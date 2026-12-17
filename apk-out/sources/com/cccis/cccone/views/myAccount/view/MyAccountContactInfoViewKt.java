package com.cccis.cccone.views.myAccount.view;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.CardKt;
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
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.views.myAccount.viewmodel.ContactInfoModel;
import com.cccis.cccone.views.myAccount.viewmodel.IMyAccountViewModel;
import io.ktor.sse.ServerSentEventKt;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MyAccountContactInfoView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004¨\u0006\u0005²\u0006\n\u0010\u0006\u001a\u00020\u0007X\u008a\u0084\u0002"}, d2 = {"MyAccountContactInfo", "", "vm", "Lcom/cccis/cccone/views/myAccount/viewmodel/IMyAccountViewModel;", "(Lcom/cccis/cccone/views/myAccount/viewmodel/IMyAccountViewModel;Landroidx/compose/runtime/Composer;I)V", "androidApp", "contact", "Lcom/cccis/cccone/views/myAccount/viewmodel/ContactInfoModel;"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class MyAccountContactInfoViewKt {
    static final Unit MyAccountContactInfo$lambda$2(IMyAccountViewModel iMyAccountViewModel, int i, Composer composer, int i2) {
        MyAccountContactInfo(iMyAccountViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void MyAccountContactInfo(final IMyAccountViewModel vm, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(vm, "vm");
        Composer composerStartRestartGroup = composer.startRestartGroup(1956914742);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(MyAccountContactInfo)N(vm)29@1243L16,34@1362L3289,31@1265L3386:MyAccountContactInfoView.kt#qsb34h");
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerStartRestartGroup.changed(vm) : composerStartRestartGroup.changedInstance(vm) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1956914742, i2, -1, "com.cccis.cccone.views.myAccount.view.MyAccountContactInfo (MyAccountContactInfoView.kt:28)");
            }
            final State stateCollectAsState = SnapshotStateKt.collectAsState(vm.getContactInfoFlow(), null, composerStartRestartGroup, 0, 1);
            CardKt.Card(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(Dp.m9424constructorimpl(0.0f)), null, null, null, ComposableLambdaKt.rememberComposableLambda(-2036462204, true, new Function3() { // from class: com.cccis.cccone.views.myAccount.view.MyAccountContactInfoViewKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MyAccountContactInfoViewKt.MyAccountContactInfo$lambda$1(stateCollectAsState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 196614, 28);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myAccount.view.MyAccountContactInfoViewKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MyAccountContactInfoViewKt.MyAccountContactInfo$lambda$2(vm, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit MyAccountContactInfo$lambda$1(State state, ColumnScope Card, Composer composer, int i) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        Composer composer2;
        Composer composer3;
        String str10;
        String str11;
        String str12;
        String str13;
        char c;
        String str14;
        Intrinsics.checkNotNullParameter(Card, "$this$Card");
        ComposerKt.sourceInformation(composer, "C35@1372L3273:MyAccountContactInfoView.kt#qsb34h");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2036462204, i, -1, "com.cccis.cccone.views.myAccount.view.MyAccountContactInfo.<anonymous> (MyAccountContactInfoView.kt:35)");
            }
            Modifier modifierM2045paddingVpY3zN4 = PaddingKt.m2045paddingVpY3zN4(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null), Dp.m9424constructorimpl(20.0f), Dp.m9424constructorimpl(30.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM2045paddingVpY3zN4);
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
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -860367714, "C41@1572L181,48@1767L41,77@3094L41,92@3672L40,107@4259L41:MyAccountContactInfoView.kt#qsb34h");
            TextKt.m4297TextNvy7gAk("Contact Information", null, ColorKt.getPrimaryText(), null, TextUnitKt.getSp(16), null, FontWeight.INSTANCE.getBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 1597830, 0, 262058);
            Composer composer4 = composer;
            SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(20.0f)), composer4, 6);
            if (!MyAccountContactInfo$lambda$0(state).getAddress().getHasPartialData()) {
                str = "C101@5233L9:Row.kt#2w3rfo";
                str2 = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
                str3 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                str4 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                composer4.startReplaceGroup(-859036885);
                ComposerKt.sourceInformation(composer4, "74@3025L41");
                TextKt.m4297TextNvy7gAk("Address", null, ColorKt.getLightText(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 390, 0, 262138);
                composer4 = composer;
                composer4.endReplaceGroup();
            } else {
                composer4.startReplaceGroup(-860143523);
                ComposerKt.sourceInformation(composer4, "51@1876L1111");
                ComposerKt.sourceInformationMarkerStart(composer4, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Modifier.Companion companion = Modifier.INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer4, 0);
                ComposerKt.sourceInformationMarkerStart(composer4, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer4, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer4.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer4, companion);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer4.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer4.startReusableNode();
                if (composer4.getInserting()) {
                    composer4.createNode(constructor2);
                } else {
                    composer4.useNode();
                }
                Composer composerM5689constructorimpl2 = Updater.m5689constructorimpl(composer4);
                Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer4, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer4, -1832577826, "C61@2386L583:MyAccountContactInfoView.kt#qsb34h");
                if (MyAccountContactInfo$lambda$0(state).getAddress().getAddress1().getValue().length() <= 0) {
                    str10 = "C101@5233L9:Row.kt#2w3rfo";
                    str11 = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
                    str12 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                    str13 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                    c = 6;
                    composer4.startReplaceGroup(-1832393563);
                    composer4.endReplaceGroup();
                } else {
                    composer4.startReplaceGroup(-1832556933);
                    ComposerKt.sourceInformation(composer4, "53@1980L57,54@2062L40");
                    str13 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                    str12 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                    str10 = "C101@5233L9:Row.kt#2w3rfo";
                    str11 = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
                    TextKt.m4297TextNvy7gAk(MyAccountContactInfo$lambda$0(state).getAddress().getAddress1().getValue(), null, ColorKt.getPrimaryText(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 384, 0, 262138);
                    composer4 = composer;
                    c = 6;
                    SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(3.0f)), composer4, 6);
                    composer4.endReplaceGroup();
                }
                if (MyAccountContactInfo$lambda$0(state).getAddress().getAddress2().getValue().length() > 0) {
                    composer4.startReplaceGroup(-1832318853);
                    ComposerKt.sourceInformation(composer4, "57@2220L57,58@2302L40");
                    TextKt.m4297TextNvy7gAk(MyAccountContactInfo$lambda$0(state).getAddress().getAddress2().getValue(), null, ColorKt.getPrimaryText(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 384, 0, 262138);
                    composer4 = composer;
                    c = 6;
                    SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(3.0f)), composer4, 6);
                    composer4.endReplaceGroup();
                } else {
                    composer4.startReplaceGroup(-1832155483);
                    composer4.endReplaceGroup();
                }
                String str15 = str11;
                ComposerKt.sourceInformationMarkerStart(composer4, 844473419, str15);
                Modifier.Companion companion2 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer4, 0);
                String str16 = str12;
                ComposerKt.sourceInformationMarkerStart(composer4, -1159599143, str16);
                int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer4, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composer4.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer4, companion2);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                String str17 = str13;
                ComposerKt.sourceInformationMarkerStart(composer4, -553112988, str17);
                if (!(composer4.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer4.startReusableNode();
                if (composer4.getInserting()) {
                    composer4.createNode(constructor3);
                } else {
                    composer4.useNode();
                }
                Composer composerM5689constructorimpl3 = Updater.m5689constructorimpl(composer4);
                Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                String str18 = str10;
                ComposerKt.sourceInformationMarkerStart(composer4, 1456264949, str18);
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer4, -354197705, "C:MyAccountContactInfoView.kt#qsb34h");
                if (MyAccountContactInfo$lambda$0(state).getAddress().getCity().getValue().length() > 0) {
                    composer4.startReplaceGroup(-354165931);
                    ComposerKt.sourceInformation(composer4, "63@2491L60");
                    str3 = str17;
                    str4 = str16;
                    str = str18;
                    str2 = str15;
                    TextKt.m4297TextNvy7gAk(((Object) MyAccountContactInfo$lambda$0(state).getAddress().getCity().getValue()) + ", ", null, ColorKt.getPrimaryText(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 384, 0, 262138);
                    composer4 = composer;
                    composer4.endReplaceGroup();
                } else {
                    str2 = str15;
                    str = str18;
                    str4 = str16;
                    str3 = str17;
                    composer4.startReplaceGroup(-354054455);
                    composer4.endReplaceGroup();
                }
                if (MyAccountContactInfo$lambda$0(state).getAddress().getState().getValue().length() > 0) {
                    composer4.startReplaceGroup(-353980427);
                    ComposerKt.sourceInformation(composer4, "66@2678L60");
                    String str19 = ((Object) MyAccountContactInfo$lambda$0(state).getAddress().getState().getValue()) + ServerSentEventKt.SPACE;
                    long primaryText = ColorKt.getPrimaryText();
                    str14 = ServerSentEventKt.SPACE;
                    TextKt.m4297TextNvy7gAk(str19, null, primaryText, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 384, 0, 262138);
                    composer4 = composer;
                    composer4.endReplaceGroup();
                } else {
                    str14 = ServerSentEventKt.SPACE;
                    composer4.startReplaceGroup(-353868951);
                    composer4.endReplaceGroup();
                }
                if (MyAccountContactInfo$lambda$0(state).getAddress().getZip().getValue().length() > 0) {
                    composer4.startReplaceGroup(-353796969);
                    ComposerKt.sourceInformation(composer4, "69@2863L58");
                    TextKt.m4297TextNvy7gAk(((Object) MyAccountContactInfo$lambda$0(state).getAddress().getZip().getValue()) + str14, null, ColorKt.getPrimaryText(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 384, 0, 262138);
                    composer4 = composer;
                    composer4.endReplaceGroup();
                } else {
                    composer4.startReplaceGroup(-353687415);
                    composer4.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                composer4.endReplaceGroup();
            }
            SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(12.0f)), composer4, 6);
            if (!MyAccountContactInfo$lambda$0(state).getPrimaryPhone().getHasPartialData()) {
                str5 = "toLowerCase(...)";
                str6 = str;
                str7 = str2;
                str8 = str3;
                str9 = str4;
                composer4.startReplaceGroup(-858469275);
                ComposerKt.sourceInformation(composer4, "89@3597L47");
                TextKt.m4297TextNvy7gAk("Primary Phone", null, ColorKt.getLightText(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 390, 0, 262138);
                composer2 = composer;
                composer2.endReplaceGroup();
            } else {
                composer4.startReplaceGroup(-858845739);
                ComposerKt.sourceInformation(composer4, "80@3208L351");
                String str20 = str2;
                ComposerKt.sourceInformationMarkerStart(composer4, 844473419, str20);
                Modifier.Companion companion3 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer4, 0);
                String str21 = str4;
                ComposerKt.sourceInformationMarkerStart(composer4, -1159599143, str21);
                int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer4, 0));
                CompositionLocalMap currentCompositionLocalMap4 = composer4.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer4, companion3);
                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                String str22 = str3;
                ComposerKt.sourceInformationMarkerStart(composer4, -553112988, str22);
                if (!(composer4.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer4.startReusableNode();
                if (composer4.getInserting()) {
                    composer4.createNode(constructor4);
                } else {
                    composer4.useNode();
                }
                Composer composerM5689constructorimpl4 = Updater.m5689constructorimpl(composer4);
                Updater.m5697setimpl(composerM5689constructorimpl4, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                String str23 = str;
                ComposerKt.sourceInformationMarkerStart(composer4, 1456264949, str23);
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer4, -117038056, "C81@3234L145,85@3400L40,86@3461L80:MyAccountContactInfoView.kt#qsb34h");
                str8 = str22;
                str9 = str21;
                str6 = str23;
                str7 = str20;
                TextKt.m4297TextNvy7gAk(MyAccountContactInfo$lambda$0(state).getPrimaryPhone().getFormattedPhoneNumber(), null, ColorKt.getPrimaryText(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 384, 0, 262138);
                SpacerKt.Spacer(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(10.0f)), composer, 6);
                String lowerCase = MyAccountContactInfo$lambda$0(state).getPrimaryPhone().getPhoneType().getValue().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                str5 = "toLowerCase(...)";
                TextKt.m4297TextNvy7gAk(lowerCase, null, ColorKt.getLightText(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 384, 0, 262138);
                composer2 = composer;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endReplaceGroup();
            }
            SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(3.0f)), composer2, 6);
            if (!MyAccountContactInfo$lambda$0(state).getAlternatePhone().getHasPartialData()) {
                composer2.startReplaceGroup(-857890815);
                ComposerKt.sourceInformation(composer2, "104@4180L51");
                TextKt.m4297TextNvy7gAk("Alternative Phone", null, ColorKt.getLightText(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 390, 0, 262138);
                composer3 = composer;
                composer3.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(-858271247);
                ComposerKt.sourceInformation(composer2, "95@3787L355");
                ComposerKt.sourceInformationMarkerStart(composer2, 844473419, str7);
                Modifier.Companion companion4 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer2, 0);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str9);
                int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap5 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer2, companion4);
                Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, str8);
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.createNode(constructor5);
                } else {
                    composer2.useNode();
                }
                Composer composerM5689constructorimpl5 = Updater.m5689constructorimpl(composer2);
                Updater.m5697setimpl(composerM5689constructorimpl5, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl5, Integer.valueOf(iHashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, str6);
                RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, 2046264277, "C96@3813L147,100@3981L40,101@4042L82:MyAccountContactInfoView.kt#qsb34h");
                TextKt.m4297TextNvy7gAk(MyAccountContactInfo$lambda$0(state).getAlternatePhone().getFormattedPhoneNumber(), null, ColorKt.getPrimaryText(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 384, 0, 262138);
                SpacerKt.Spacer(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(10.0f)), composer, 6);
                String lowerCase2 = MyAccountContactInfo$lambda$0(state).getAlternatePhone().getPhoneType().getValue().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, str5);
                TextKt.m4297TextNvy7gAk(lowerCase2, null, ColorKt.getLightText(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 384, 0, 262138);
                composer3 = composer;
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endReplaceGroup();
            }
            SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(12.0f)), composer3, 6);
            if (MyAccountContactInfo$lambda$0(state).getEmail().getValue().length() > 0) {
                composer3.startReplaceGroup(-857698522);
                ComposerKt.sourceInformation(composer3, "110@4370L174");
                TextKt.m4297TextNvy7gAk(MyAccountContactInfo$lambda$0(state).getEmail().getValue(), null, ColorKt.getPrimaryText(), null, 0L, null, null, null, 0L, TextDecoration.INSTANCE.getUnderline(), null, 0L, 0, false, 0, 0, null, null, composer, 805306752, 0, 261626);
                composer.endReplaceGroup();
            } else {
                composer3.startReplaceGroup(-857492403);
                ComposerKt.sourceInformation(composer3, "116@4582L39");
                TextKt.m4297TextNvy7gAk("Email", null, ColorKt.getLightText(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 390, 0, 262138);
                composer.endReplaceGroup();
            }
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

    private static final ContactInfoModel MyAccountContactInfo$lambda$0(State<ContactInfoModel> state) {
        return state.getValue();
    }
}
