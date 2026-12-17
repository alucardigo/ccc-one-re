package com.cccis.cccone.views.myPay.dashboard.myInformation;

import android.content.Context;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.CardKt;
import androidx.compose.material.DividerKt;
import androidx.compose.material.TextKt;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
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
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MyInformationView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001a\u001d\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0002\u0010\b¨\u0006\t²\u0006\n\u0010\n\u001a\u00020\u000bX\u008a\u0084\u0002"}, d2 = {"MyInformationView", "", "vm", "Lcom/cccis/cccone/views/myPay/dashboard/myInformation/MyInformationViewModel;", "(Lcom/cccis/cccone/views/myPay/dashboard/myInformation/MyInformationViewModel;Landroidx/compose/runtime/Composer;I)V", "MyInfoItemView", "itemVM", "Lcom/cccis/cccone/views/myPay/dashboard/myInformation/MyInformationItemViewModel;", "(Lcom/cccis/cccone/views/myPay/dashboard/myInformation/MyInformationViewModel;Lcom/cccis/cccone/views/myPay/dashboard/myInformation/MyInformationItemViewModel;Landroidx/compose/runtime/Composer;I)V", "androidApp", "isMissingInfo", ""}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class MyInformationViewKt {
    static final Unit MyInfoItemView$lambda$3(MyInformationViewModel myInformationViewModel, MyInformationItemViewModel myInformationItemViewModel, int i, Composer composer, int i2) {
        MyInfoItemView(myInformationViewModel, myInformationItemViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit MyInformationView$lambda$1(MyInformationViewModel myInformationViewModel, int i, Composer composer, int i2) {
        MyInformationView(myInformationViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void MyInformationView(final MyInformationViewModel vm, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(vm, "vm");
        Composer composerStartRestartGroup = composer.startRestartGroup(29936739);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(MyInformationView)N(vm):MyInformationView.kt#ef1wjb");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(vm) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(29936739, i2, -1, "com.cccis.cccone.views.myPay.dashboard.myInformation.MyInformationView (MyInformationView.kt:42)");
            }
            if (vm.getHasSSNPermission() || vm.getHasPayPreferencePermission() || vm.getHasTaxWithholdingPermission() || vm.getIsContractor()) {
                composerStartRestartGroup.startReplaceGroup(-1507509316);
                ComposerKt.sourceInformation(composerStartRestartGroup, "51@2250L1127,46@2078L1299");
                CardKt.m2963CardFjzlyU(PaddingKt.m2046paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(15.0f), 0.0f, 2, null), RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(Dp.m9424constructorimpl(12.0f)), 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-967801092, true, new Function2() { // from class: com.cccis.cccone.views.myPay.dashboard.myInformation.MyInformationViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return MyInformationViewKt.MyInformationView$lambda$0(vm, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 1572870, 60);
            } else {
                composerStartRestartGroup.startReplaceGroup(-1507633874);
            }
            composerStartRestartGroup.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myPay.dashboard.myInformation.MyInformationViewKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MyInformationViewKt.MyInformationView$lambda$1(vm, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit MyInformationView$lambda$0(MyInformationViewModel myInformationViewModel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C52@2264L1103:MyInformationView.kt#ef1wjb");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-967801092, i, -1, "com.cccis.cccone.views.myPay.dashboard.myInformation.MyInformationView.<anonymous> (MyInformationView.kt:52)");
            }
            Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(BackgroundKt.m1455backgroundbw27NRU$default(Modifier.INSTANCE, Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null), 0.0f, Dp.m9424constructorimpl(15.0f), 0.0f, Dp.m9424constructorimpl(10.0f), 5, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM2048paddingqDBjuR0$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, -1879595025, "C57@2443L327,67@2788L9,68@2814L40:MyInformationView.kt#ef1wjb");
            TextKt.m3238Text4IGK_g("MY INFORMATION", PaddingKt.m2046paddingVpY3zN4$default(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(33.0f)), Dp.m9424constructorimpl(15.0f), 0.0f, 2, null), ColorKt.getMidGrey(), TextUnitKt.getSp(13), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 200118, 0, 131024);
            DividerKt.m3023DivideroMI9zvI(null, 0L, 0.0f, 0.0f, composer, 0, 15);
            SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(5.0f)), composer, 6);
            if (myInformationViewModel.getIsContractor()) {
                composer.startReplaceGroup(-1879174449);
                ComposerKt.sourceInformation(composer, "71@2915L37");
                MyInfoItemView(myInformationViewModel, myInformationViewModel.getContractorInfo(), composer, 0);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1879067437);
                ComposerKt.sourceInformation(composer, "");
                if (myInformationViewModel.getHasSSNPermission()) {
                    composer.startReplaceGroup(1740502187);
                    ComposerKt.sourceInformation(composer, "75@3063L37");
                    MyInfoItemView(myInformationViewModel, myInformationViewModel.getSocialSecurity(), composer, 0);
                } else {
                    composer.startReplaceGroup(-1878971492);
                }
                composer.endReplaceGroup();
                if (myInformationViewModel.getHasTaxWithholdingPermission()) {
                    composer.startReplaceGroup(1740505964);
                    ComposerKt.sourceInformation(composer, "77@3181L38");
                    MyInfoItemView(myInformationViewModel, myInformationViewModel.getTaxWithholdings(), composer, 0);
                } else {
                    composer.startReplaceGroup(-1878853444);
                }
                composer.endReplaceGroup();
                if (myInformationViewModel.getHasPayPreferencePermission()) {
                    composer.startReplaceGroup(1740509738);
                    ComposerKt.sourceInformation(composer, "79@3299L36");
                    MyInfoItemView(myInformationViewModel, myInformationViewModel.getPayPreference(), composer, 0);
                } else {
                    composer.startReplaceGroup(-1878738372);
                }
                composer.endReplaceGroup();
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

    public static final void MyInfoItemView(final MyInformationViewModel vm, final MyInformationItemViewModel itemVM, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(itemVM, "itemVM");
        Composer composerStartRestartGroup = composer.startRestartGroup(-12783361);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(MyInfoItemView)N(vm,itemVM)88@3515L7,89@3539L24,90@3614L16,97@3788L377,92@3636L1316:MyInformationView.kt#ef1wjb");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(vm) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(itemVM) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-12783361, i2, -1, "com.cccis.cccone.views.myPay.dashboard.myInformation.MyInfoItemView (MyInformationView.kt:87)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Context context = (Context) objConsume;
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
            State stateCollectAsState = SnapshotStateKt.collectAsState(itemVM.isMissingInfoFlow(), null, composerStartRestartGroup, 0, 1);
            Modifier modifierM2046paddingVpY3zN4$default = PaddingKt.m2046paddingVpY3zN4$default(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(57.0f)), Dp.m9424constructorimpl(15.0f), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 600104792, "CC(remember):MyInformationView.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(vm) | composerStartRestartGroup.changedInstance(itemVM) | composerStartRestartGroup.changedInstance(context);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.myPay.dashboard.myInformation.MyInformationViewKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MyInformationViewKt.MyInfoItemView$lambda$1$0(coroutineScope, vm, itemVM, context);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierM1490clickableoSLSa3U$default = ClickableKt.m1490clickableoSLSa3U$default(modifierM2046paddingVpY3zN4$default, false, null, null, null, (Function0) objRememberedValue2, 15, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1490clickableoSLSa3U$default);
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
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1286111874, "C109@4296L60,121@4678L38,125@4822L42,123@4726L220:MyInformationView.kt#ef1wjb");
            TextKt.m3238Text4IGK_g(itemVM.getTitle(), (Modifier) null, ColorKt.getMidGrey(), TextUnitKt.getSp(17), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 3456, 0, 131058);
            composerStartRestartGroup = composerStartRestartGroup;
            if (MyInfoItemView$lambda$0(stateCollectAsState)) {
                composerStartRestartGroup.startReplaceGroup(-1286034964);
                ComposerKt.sourceInformation(composerStartRestartGroup, "112@4399L29,115@4522L44,113@4441L217");
                SpacerKt.Spacer(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(15.0f)), composerStartRestartGroup, 6);
                IconKt.m3744Iconww6aTOc(PainterResources_androidKt.painterResource(R.drawable.ic_jumpstar_info, composerStartRestartGroup, 0), "miss_Info", SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(16.0f)), ColorKt.getRed(), composerStartRestartGroup, Painter.$stable | 3504, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-1285763001);
                composerStartRestartGroup.endReplaceGroup();
            }
            SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composerStartRestartGroup, 0);
            IconKt.m3744Iconww6aTOc(PainterResources_androidKt.painterResource(com.cccis.framework.ui.R.drawable.ic_chevron_right, composerStartRestartGroup, 0), "go next", SizeKt.m2092sizeVpY3zN4(Modifier.INSTANCE, Dp.m9424constructorimpl(7.0f), Dp.m9424constructorimpl(12.0f)), ColorKt.getMidGrey(), composerStartRestartGroup, Painter.$stable | 3504, 0);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myPay.dashboard.myInformation.MyInformationViewKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MyInformationViewKt.MyInfoItemView$lambda$3(vm, itemVM, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MyInfoItemView$lambda$1$0(CoroutineScope coroutineScope, MyInformationViewModel myInformationViewModel, MyInformationItemViewModel myInformationItemViewModel, Context context) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new MyInformationViewKt$MyInfoItemView$1$1$1(myInformationViewModel, myInformationItemViewModel, context, null), 3, null);
        return Unit.INSTANCE;
    }

    private static final boolean MyInfoItemView$lambda$0(State<Boolean> state) {
        return state.getValue().booleanValue();
    }
}
