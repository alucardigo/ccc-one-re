package com.cccis.cccone.views.parts.invoicing.invoiceList;

import android.content.Context;
import android.content.DialogInterface;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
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
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.unit.Dp;
import androidx.lifecycle.ViewModelKt;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.compose.component.CCCMaterialCardViewKt;
import com.cccis.cccone.app.ui.compose.compositionLocal.LocalAppDialogCompositionKt;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoiceGroup;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoiceListViewModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.viewModel.InvoiceSearchResultViewModel;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: compiled from: InvoicesListView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a1\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\t\u001a(\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH\u0002¨\u0006\u0010"}, d2 = {"InvoicesListView", "", "viewModel", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceList/InvoiceListViewModel;", "padding", "Landroidx/compose/foundation/layout/PaddingValues;", "onInvoiceSelected", "Lkotlin/Function1;", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/viewModel/InvoiceSearchResultViewModel;", "(Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceList/InvoiceListViewModel;Landroidx/compose/foundation/layout/PaddingValues;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "onDeleteInvoiceScan", "item", "context", "Landroid/content/Context;", "appDialog", "Lcom/cccis/framework/ui/android/ApplicationDialog;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class InvoicesListViewKt {
    static final Unit InvoicesListView$lambda$1(InvoiceListViewModel invoiceListViewModel, PaddingValues paddingValues, Function1 function1, int i, Composer composer, int i2) {
        InvoicesListView(invoiceListViewModel, paddingValues, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void InvoicesListView(final InvoiceListViewModel viewModel, final PaddingValues padding, final Function1<? super InvoiceSearchResultViewModel, Unit> onInvoiceSelected, Composer composer, final int i) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(padding, "padding");
        Intrinsics.checkNotNullParameter(onInvoiceSelected, "onInvoiceSelected");
        Composer composerStartRestartGroup = composer.startRestartGroup(2069874927);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(InvoicesListView)N(viewModel,padding,onInvoiceSelected)44@2141L16,45@2180L21,46@2237L7,47@2276L7:InvoicesListView.kt#j7vduk");
        int i2 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(padding) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onInvoiceSelected) ? 256 : 128;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2069874927, i2, -1, "com.cccis.cccone.views.parts.invoicing.invoiceList.InvoicesListView (InvoicesListView.kt:42)");
            }
            State stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getGroupedInvoices(), null, composerStartRestartGroup, 0, 1);
            ScrollState scrollStateRememberScrollState = ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
            ProvidableCompositionLocal<ApplicationDialog> localAppDialog = LocalAppDialogCompositionKt.getLocalAppDialog();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localAppDialog);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ApplicationDialog applicationDialog = (ApplicationDialog) objConsume;
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Context context = (Context) objConsume2;
            if (!((Collection) stateCollectAsState.getValue()).isEmpty()) {
                composerStartRestartGroup.startReplaceGroup(798962862);
                ComposerKt.sourceInformation(composerStartRestartGroup, "50@2339L2005");
                Modifier modifierVerticalScroll$default = ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(PaddingKt.m2047paddingqDBjuR0(Modifier.INSTANCE, Dp.m9424constructorimpl(13.0f), padding.getTop(), Dp.m9424constructorimpl(13.0f), Dp.m9424constructorimpl(0.0f)), 0.0f, 1, null), scrollStateRememberScrollState, false, null, false, 14, null);
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_4 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(15.0f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_4, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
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
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1061400806, "C57@2639L30,91@4304L30:InvoicesListView.kt#j7vduk");
                SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(10.0f)), composerStartRestartGroup, 6);
                composerStartRestartGroup.startReplaceGroup(1558261361);
                ComposerKt.sourceInformation(composerStartRestartGroup, "*59@2782L1494,59@2739L1538");
                for (final InvoiceGroup invoiceGroup : (Iterable) stateCollectAsState.getValue()) {
                    final Context context2 = context;
                    final ApplicationDialog applicationDialog2 = applicationDialog;
                    CCCMaterialCardViewKt.CCCMaterialCardView(invoiceGroup.getTitle(), ComposableLambdaKt.rememberComposableLambda(1513567472, true, new Function3() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceList.InvoicesListViewKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return InvoicesListViewKt.InvoicesListView$lambda$0$0$0(invoiceGroup, context2, viewModel, applicationDialog2, onInvoiceSelected, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 48);
                    context = context2;
                    applicationDialog = applicationDialog2;
                }
                composerStartRestartGroup.endReplaceGroup();
                SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(20.0f)), composerStartRestartGroup, 6);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(800918962);
                ComposerKt.sourceInformation(composerStartRestartGroup, "94@4366L241");
                InvoicesEmptyViewKt.InvoicesEmptyView(viewModel.getEmptyInvoicesViewModel(), ScrollKt.verticalScroll$default(PaddingKt.m2047paddingqDBjuR0(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(13.0f), padding.getTop(), Dp.m9424constructorimpl(13.0f), Dp.m9424constructorimpl(0.0f)), scrollStateRememberScrollState, false, null, false, 14, null), composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceList.InvoicesListViewKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return InvoicesListViewKt.InvoicesListView$lambda$1(viewModel, padding, onInvoiceSelected, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoicesListView$lambda$0$0$0(InvoiceGroup invoiceGroup, final Context context, final InvoiceListViewModel invoiceListViewModel, final ApplicationDialog applicationDialog, final Function1 function1, ColumnScope CCCMaterialCardView, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(CCCMaterialCardView, "$this$CCCMaterialCardView");
        ComposerKt.sourceInformation(composer, "C60@2804L1454:InvoicesListView.kt#j7vduk");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1513567472, i, -1, "com.cccis.cccone.views.parts.invoicing.invoiceList.InvoicesListView.<anonymous>.<anonymous>.<anonymous> (InvoicesListView.kt:60)");
            }
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_4 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(10.0f));
            Modifier modifierM1455backgroundbw27NRU$default = BackgroundKt.m1455backgroundbw27NRU$default(Modifier.INSTANCE, Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM1455backgroundbw27NRU$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, 1791437208, "C:InvoicesListView.kt#j7vduk");
            composer.startReplaceGroup(-2020421313);
            ComposerKt.sourceInformation(composer, "");
            int i2 = 0;
            for (Object obj : invoiceGroup.getItems()) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                final InvoiceSearchResultViewModel invoiceSearchResultViewModel = (InvoiceSearchResultViewModel) obj;
                if (invoiceSearchResultViewModel.getIsProcessing()) {
                    composer.startReplaceGroup(-1744248614);
                    ComposerKt.sourceInformation(composer, "71@3453L144,66@3132L499");
                    Modifier modifierM1455backgroundbw27NRU$default2 = BackgroundKt.m1455backgroundbw27NRU$default(PaddingKt.m2046paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m9424constructorimpl(13.0f), 0.0f, 2, null), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null);
                    ComposerKt.sourceInformationMarkerStart(composer, 359386853, "CC(remember):InvoicesListView.kt#9igjgp");
                    boolean zChangedInstance = composer.changedInstance(invoiceSearchResultViewModel) | composer.changedInstance(context) | composer.changedInstance(invoiceListViewModel) | composer.changedInstance(applicationDialog);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceList.InvoicesListViewKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return InvoicesListViewKt.InvoicesListView$lambda$0$0$0$0$0$0$0(invoiceSearchResultViewModel, context, invoiceListViewModel, applicationDialog);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    InvoiceProcessingRowViewKt.InvoiceProcessingRowView(invoiceSearchResultViewModel, ClickableKt.m1490clickableoSLSa3U$default(modifierM1455backgroundbw27NRU$default2, false, null, null, null, (Function0) objRememberedValue, 15, null), composer, 0, 0);
                    composer.endReplaceGroup();
                } else {
                    composer.startReplaceGroup(-1743689436);
                    ComposerKt.sourceInformation(composer, "79@3918L111,76@3701L329");
                    Modifier modifierM2046paddingVpY3zN4$default = PaddingKt.m2046paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m9424constructorimpl(13.0f), 0.0f, 2, null);
                    ComposerKt.sourceInformationMarkerStart(composer, 359401700, "CC(remember):InvoicesListView.kt#9igjgp");
                    boolean zChanged = composer.changed(function1) | composer.changedInstance(invoiceSearchResultViewModel);
                    Object objRememberedValue2 = composer.rememberedValue();
                    if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceList.InvoicesListViewKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return InvoicesListViewKt.InvoicesListView$lambda$0$0$0$0$0$1$0(function1, invoiceSearchResultViewModel);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    InvoiceSearchResultRowViewKt.InvoiceSearchResultRowView(invoiceSearchResultViewModel, ClickableKt.m1490clickableoSLSa3U$default(modifierM2046paddingVpY3zN4$default, false, null, null, null, (Function0) objRememberedValue2, 15, null), composer, 0);
                    composer.endReplaceGroup();
                }
                if (i2 < invoiceGroup.getItems().size() - 1) {
                    composer.startReplaceGroup(-1743242726);
                    ComposerKt.sourceInformation(composer, "85@4161L19");
                    DividerKt.m3624HorizontalDivider9IZ8Weo(null, 0.0f, 0L, composer, 0, 7);
                    composer.endReplaceGroup();
                } else {
                    composer.startReplaceGroup(-1743162963);
                    composer.endReplaceGroup();
                }
                i2 = i3;
            }
            composer.endReplaceGroup();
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
    public static final Unit InvoicesListView$lambda$0$0$0$0$0$0$0(InvoiceSearchResultViewModel invoiceSearchResultViewModel, Context context, InvoiceListViewModel invoiceListViewModel, ApplicationDialog applicationDialog) {
        onDeleteInvoiceScan(invoiceSearchResultViewModel, context, invoiceListViewModel, applicationDialog);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoicesListView$lambda$0$0$0$0$0$1$0(Function1 function1, InvoiceSearchResultViewModel invoiceSearchResultViewModel) {
        function1.invoke(invoiceSearchResultViewModel);
        return Unit.INSTANCE;
    }

    private static final void onDeleteInvoiceScan(final InvoiceSearchResultViewModel invoiceSearchResultViewModel, Context context, final InvoiceListViewModel invoiceListViewModel, final ApplicationDialog applicationDialog) {
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceList.InvoicesListViewKt$$ExternalSyntheticLambda2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                InvoicesListViewKt.onDeleteInvoiceScan$lambda$0(invoiceListViewModel, invoiceSearchResultViewModel, applicationDialog, dialogInterface, i);
            }
        };
        new MaterialAlertDialogBuilder(context, R.style.AppTheme_CCCMaterialDialog).setCancelable(false).setTitle((CharSequence) invoiceListViewModel.getDeleteProcessingInvoiceScanTitle()).setMessage((CharSequence) invoiceListViewModel.getDeleteProcessingInvoiceScanMessage()).setNegativeButton(R.string.delete_all_caps, onClickListener).setPositiveButton(R.string.cancel_all_caps, onClickListener).show();
    }

    static final void onDeleteInvoiceScan$lambda$0(InvoiceListViewModel invoiceListViewModel, InvoiceSearchResultViewModel invoiceSearchResultViewModel, ApplicationDialog applicationDialog, DialogInterface dialogInterface, int i) {
        if (i != -2) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(invoiceListViewModel), null, null, new InvoicesListViewKt$onDeleteInvoiceScan$listener$1$1(invoiceListViewModel, invoiceSearchResultViewModel, applicationDialog, null), 3, null);
    }
}
