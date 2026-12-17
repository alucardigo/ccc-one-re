package com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems;

import android.content.Context;
import android.content.DialogInterface;
import androidx.compose.animation.AnimationModifierKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.SwipeToDismissBoxKt;
import androidx.compose.material3.SwipeToDismissBoxState;
import androidx.compose.material3.SwipeToDismissBoxValue;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.livedata.LiveDataAdapterKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModelKt;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavController;
import androidx.navigation.NavHostController;
import androidx.navigation.NavOptions;
import androidx.navigation.Navigator;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemViewModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.orphanItems.LinkableRepairOrderPartsModel;
import com.cccis.cccone.views.parts.invoicing.NavigationRoutes;
import com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt;
import com.cccis.cccone.xrfmobile.ColorsKt;
import com.cccis.cccone.xrfmobile.app.composeUI.LocalNavControllerKt;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: InvoiceItemRow.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u001aO\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052*\u0010\u0006\u001a&\u0012\u001c\u0012\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0007\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\n\u001a\u001c\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002\u001aJ\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0002¨\u0006\u001a"}, d2 = {"InvoiceItemRowView", "", "viewModel", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/InvoiceItemViewModel;", "onReceiveOrPendingTapped", "Lkotlin/Function0;", "onFlaggedTapped", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "(Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/InvoiceItemViewModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "getRadioButtonIconInfo", "Lkotlin/Pair;", "", "Landroidx/compose/ui/graphics/Color;", "model", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/InvoiceItemModel;", "displayLinkOrphanItemPrompt", "context", "Landroid/content/Context;", LinkHeader.Parameters.Title, "", "message", "onYes", "onNo", "onCancel", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class InvoiceItemRowKt {

    /* JADX INFO: compiled from: InvoiceItemRow.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SwipeToDismissBoxValue.values().length];
            try {
                iArr[SwipeToDismissBoxValue.StartToEnd.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SwipeToDismissBoxValue.EndToStart.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SwipeToDismissBoxValue.Settled.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static final Unit InvoiceItemRowView$lambda$10(InvoiceItemViewModel invoiceItemViewModel, Function0 function0, Function1 function1, int i, Composer composer, int i2) {
        InvoiceItemRowView(invoiceItemViewModel, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r11v17, types: [T, androidx.compose.foundation.layout.Arrangement$Horizontal] */
    /* JADX WARN: Type inference failed for: r11v20, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v22, types: [T, androidx.compose.foundation.layout.Arrangement$Horizontal] */
    /* JADX WARN: Type inference failed for: r11v25, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v6, types: [T, androidx.compose.foundation.layout.Arrangement$Horizontal] */
    /* JADX WARN: Type inference failed for: r11v9, types: [T, java.lang.String] */
    public static final void InvoiceItemRowView(InvoiceItemViewModel invoiceItemViewModel, final Function0<Unit> onReceiveOrPendingTapped, final Function1<? super Function1<? super Continuation<? super Unit>, ? extends Object>, Unit> onFlaggedTapped, Composer composer, final int i) {
        int i2;
        State stateObserveAsState;
        String str;
        State state;
        String str2;
        InvoiceItemRowKt$InvoiceItemRowView$1$1 invoiceItemRowKt$InvoiceItemRowView$1$1;
        long primaryBlue;
        SavedStateHandle savedStateHandle;
        final InvoiceItemViewModel viewModel = invoiceItemViewModel;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onReceiveOrPendingTapped, "onReceiveOrPendingTapped");
        Intrinsics.checkNotNullParameter(onFlaggedTapped, "onFlaggedTapped");
        Composer composerStartRestartGroup = composer.startRestartGroup(-690957948);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(InvoiceItemRowView)N(viewModel,onReceiveOrPendingTapped,onFlaggedTapped)63@3087L7,64@3127L16,66@3216L52,67@3300L7,74@3549L429,74@3514L464,85@4001L32,86@4063L34,91@4258L135,91@4218L175,122@5187L911,147@6105L4141,117@5015L5231:InvoiceItemRow.kt#eka61e");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onReceiveOrPendingTapped) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onFlaggedTapped) ? 256 : 128;
        }
        int i3 = i2;
        if (composerStartRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-690957948, i3, -1, "com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemRowView (InvoiceItemRow.kt:62)");
            }
            ProvidableCompositionLocal<NavHostController> localNavController = LocalNavControllerKt.getLocalNavController();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localNavController);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final NavHostController navHostController = (NavHostController) objConsume;
            final State stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState2 = SnapshotStateKt.collectAsState(viewModel.getRepairOrderPartsModel(), Dispatchers.getMain().getImmediate(), composerStartRestartGroup, 0, 0);
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Context context = (Context) objConsume2;
            NavBackStackEntry currentBackStackEntry = navHostController.getCurrentBackStackEntry();
            MutableLiveData liveData = (currentBackStackEntry == null || (savedStateHandle = currentBackStackEntry.getSavedStateHandle()) == null) ? null : savedStateHandle.getLiveData(PartDetailViewKt.REPAIR_ORDER_PART_KEY);
            if (liveData == null) {
                composerStartRestartGroup.startReplaceGroup(1450617549);
                composerStartRestartGroup.endReplaceGroup();
                stateObserveAsState = null;
            } else {
                composerStartRestartGroup.startReplaceGroup(1709362100);
                ComposerKt.sourceInformation(composerStartRestartGroup, "72@3485L16");
                stateObserveAsState = LiveDataAdapterKt.observeAsState(liveData, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            }
            String str3 = stateObserveAsState != null ? (String) stateObserveAsState.getValue() : null;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1709364561, "CC(remember):InvoiceItemRow.kt#9igjgp");
            boolean zChanged = composerStartRestartGroup.changed(stateCollectAsState2) | composerStartRestartGroup.changed(str3) | composerStartRestartGroup.changedInstance(viewModel) | composerStartRestartGroup.changedInstance(navHostController);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                str = str3;
                state = stateCollectAsState2;
                str2 = "CC(remember):InvoiceItemRow.kt#9igjgp";
                invoiceItemRowKt$InvoiceItemRowView$1$1 = new InvoiceItemRowKt$InvoiceItemRowView$1$1(state, str, invoiceItemViewModel, navHostController, null);
                composerStartRestartGroup.updateRememberedValue(invoiceItemRowKt$InvoiceItemRowView$1$1);
            } else {
                str = str3;
                state = stateCollectAsState2;
                invoiceItemRowKt$InvoiceItemRowView$1$1 = objRememberedValue;
                str2 = "CC(remember):InvoiceItemRow.kt#9igjgp";
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(str, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) invoiceItemRowKt$InvoiceItemRowView$1$1, composerStartRestartGroup, 0);
            final SwipeToDismissBoxState swipeToDismissBoxStateRememberSwipeToDismissBoxState = SwipeToDismissBoxKt.rememberSwipeToDismissBoxState(null, null, composerStartRestartGroup, 0, 3);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1709380614, str2);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            MutableState mutableState = (MutableState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            SwipeToDismissBoxValue currentValue = swipeToDismissBoxStateRememberSwipeToDismissBoxState.getCurrentValue();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1709386955, str2);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(swipeToDismissBoxStateRememberSwipeToDismissBoxState);
            InvoiceItemRowKt$InvoiceItemRowView$2$1 invoiceItemRowKt$InvoiceItemRowView$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || invoiceItemRowKt$InvoiceItemRowView$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                invoiceItemRowKt$InvoiceItemRowView$2$1RememberedValue = new InvoiceItemRowKt$InvoiceItemRowView$2$1(swipeToDismissBoxStateRememberSwipeToDismissBoxState, mutableState, null);
                composerStartRestartGroup.updateRememberedValue(invoiceItemRowKt$InvoiceItemRowView$2$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(currentValue, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) invoiceItemRowKt$InvoiceItemRowView$2$1RememberedValue, composerStartRestartGroup, 0);
            int i4 = WhenMappings.$EnumSwitchMapping$0[swipeToDismissBoxStateRememberSwipeToDismissBoxState.getDismissDirection().ordinal()];
            if (i4 == 1) {
                objectRef.element = Arrangement.INSTANCE.getStart();
                primaryBlue = ColorsKt.getPrimaryBlue();
                objectRef2.element = ((InvoiceItemModel) stateCollectAsState.getValue()).getReceiveActionTitle();
            } else if (i4 == 2) {
                objectRef.element = Arrangement.INSTANCE.getEnd();
                primaryBlue = ColorsKt.getRed();
                objectRef2.element = ((InvoiceItemModel) stateCollectAsState.getValue()).getFlagActionTitle();
            } else {
                if (i4 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                objectRef.element = Arrangement.INSTANCE.getStart();
                primaryBlue = ColorsKt.getPrimaryBlue();
                objectRef2.element = ((InvoiceItemModel) stateCollectAsState.getValue()).getReceiveActionTitle();
            }
            final long j = primaryBlue;
            viewModel = invoiceItemViewModel;
            final State state2 = state;
            String str4 = str2;
            SwipeToDismissBoxKt.SwipeToDismissBox(swipeToDismissBoxStateRememberSwipeToDismissBoxState, ComposableLambdaKt.rememberComposableLambda(1065096998, true, new Function3() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemRowKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return InvoiceItemRowKt.InvoiceItemRowView$lambda$3(j, objectRef, objectRef2, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), PaddingKt.m2048paddingqDBjuR0$default(AnimationModifierKt.animateContentSize$default(Modifier.INSTANCE, null, null, 3, null), 0.0f, 0.0f, Dp.m9424constructorimpl(13.0f), 0.0f, 11, null), false, false, false, null, ComposableLambdaKt.rememberComposableLambda(321192416, true, new Function3() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemRowKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return InvoiceItemRowKt.InvoiceItemRowView$lambda$4(stateCollectAsState, viewModel, context, state2, navHostController, onReceiveOrPendingTapped, swipeToDismissBoxStateRememberSwipeToDismissBoxState, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 12582960 | SwipeToDismissBoxState.$stable, 120);
            composerStartRestartGroup = composerStartRestartGroup;
            if (((Boolean) mutableState.getValue()).booleanValue()) {
                composerStartRestartGroup.startReplaceGroup(1459362526);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(1457432652);
                ComposerKt.sourceInformation(composerStartRestartGroup, "");
                int i5 = WhenMappings.$EnumSwitchMapping$0[swipeToDismissBoxStateRememberSwipeToDismissBoxState.getCurrentValue().ordinal()];
                if (i5 == 1) {
                    composerStartRestartGroup.startReplaceGroup(1457501627);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "");
                    if (viewModel.getShouldDisplayLinkOrphanItemPrompt()) {
                        composerStartRestartGroup.startReplaceGroup(1457557334);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "253@10682L466,264@11181L260,270@11478L201");
                        String linkOrphanItemPromptTitle = viewModel.getLinkOrphanItemPromptTitle();
                        String linkOrphanItemPromptMessage = viewModel.getLinkOrphanItemPromptMessage();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1709592854, str4);
                        boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(viewModel) | composerStartRestartGroup.changedInstance(swipeToDismissBoxStateRememberSwipeToDismissBoxState) | composerStartRestartGroup.changed(state2) | composerStartRestartGroup.changedInstance(navHostController);
                        Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (zChangedInstance2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemRowKt$$ExternalSyntheticLambda10
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return InvoiceItemRowKt.InvoiceItemRowView$lambda$5$0(viewModel, state2, swipeToDismissBoxStateRememberSwipeToDismissBoxState, navHostController);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        Function0 function0 = (Function0) objRememberedValue3;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1709608616, str4);
                        boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(viewModel) | composerStartRestartGroup.changedInstance(swipeToDismissBoxStateRememberSwipeToDismissBoxState) | ((i3 & 112) == 32);
                        Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                        if (zChangedInstance3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue4 = new Function0() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemRowKt$$ExternalSyntheticLambda11
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return InvoiceItemRowKt.InvoiceItemRowView$lambda$6$0(viewModel, swipeToDismissBoxStateRememberSwipeToDismissBoxState, onReceiveOrPendingTapped);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                        }
                        Function0 function1 = (Function0) objRememberedValue4;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1709618061, str4);
                        boolean zChangedInstance4 = composerStartRestartGroup.changedInstance(viewModel) | composerStartRestartGroup.changedInstance(swipeToDismissBoxStateRememberSwipeToDismissBoxState);
                        Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                        if (zChangedInstance4 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue5 = new Function0() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemRowKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return InvoiceItemRowKt.InvoiceItemRowView$lambda$7$0(viewModel, swipeToDismissBoxStateRememberSwipeToDismissBoxState);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        displayLinkOrphanItemPrompt(context, linkOrphanItemPromptTitle, linkOrphanItemPromptMessage, function0, function1, (Function0) objRememberedValue5);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(1458776843);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "276@11753L97,276@11726L124");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1709626757, str4);
                        boolean zChangedInstance5 = composerStartRestartGroup.changedInstance(swipeToDismissBoxStateRememberSwipeToDismissBoxState);
                        InvoiceItemRowKt$InvoiceItemRowView$8$1 invoiceItemRowKt$InvoiceItemRowView$8$1RememberedValue = composerStartRestartGroup.rememberedValue();
                        if (zChangedInstance5 || invoiceItemRowKt$InvoiceItemRowView$8$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            invoiceItemRowKt$InvoiceItemRowView$8$1RememberedValue = new InvoiceItemRowKt$InvoiceItemRowView$8$1(swipeToDismissBoxStateRememberSwipeToDismissBoxState, null);
                            composerStartRestartGroup.updateRememberedValue(invoiceItemRowKt$InvoiceItemRowView$8$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        EffectsKt.LaunchedEffect(swipeToDismissBoxStateRememberSwipeToDismissBoxState, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) invoiceItemRowKt$InvoiceItemRowView$8$1RememberedValue, composerStartRestartGroup, SwipeToDismissBoxState.$stable);
                        onReceiveOrPendingTapped.invoke();
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    mutableState.setValue(true);
                    composerStartRestartGroup.endReplaceGroup();
                } else if (i5 == 2) {
                    composerStartRestartGroup.startReplaceGroup(1459098654);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "286@12070L89");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1709636893, str4);
                    boolean zChangedInstance6 = composerStartRestartGroup.changedInstance(swipeToDismissBoxStateRememberSwipeToDismissBoxState);
                    InvoiceItemRowKt$InvoiceItemRowView$9$1 invoiceItemRowKt$InvoiceItemRowView$9$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance6 || invoiceItemRowKt$InvoiceItemRowView$9$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        invoiceItemRowKt$InvoiceItemRowView$9$1RememberedValue = new InvoiceItemRowKt$InvoiceItemRowView$9$1(swipeToDismissBoxStateRememberSwipeToDismissBoxState, null);
                        composerStartRestartGroup.updateRememberedValue(invoiceItemRowKt$InvoiceItemRowView$9$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    onFlaggedTapped.invoke((Function1) invoiceItemRowKt$InvoiceItemRowView$9$1RememberedValue);
                    mutableState.setValue(true);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    if (i5 != 3) {
                        composerStartRestartGroup.startReplaceGroup(1709581942);
                        composerStartRestartGroup.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    composerStartRestartGroup.startReplaceGroup(1459331278);
                    composerStartRestartGroup.endReplaceGroup();
                }
                composerStartRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemRowKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return InvoiceItemRowKt.InvoiceItemRowView$lambda$10(viewModel, onReceiveOrPendingTapped, onFlaggedTapped, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static final Unit InvoiceItemRowView$lambda$3(long j, Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, RowScope SwipeToDismissBox, Composer composer, int i) {
        Arrangement.Horizontal horizontal;
        String str;
        Arrangement.Horizontal horizontal2;
        Modifier modifierM2048paddingqDBjuR0$default;
        Intrinsics.checkNotNullParameter(SwipeToDismissBox, "$this$SwipeToDismissBox");
        ComposerKt.sourceInformation(composer, "C123@5201L887:InvoiceItemRow.kt#eka61e");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1065096998, i, -1, "com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemRowView.<anonymous> (InvoiceItemRow.kt:123)");
            }
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(BackgroundKt.m1455backgroundbw27NRU$default(Modifier.INSTANCE, j, null, 2, null), 0.0f, 1, null);
            if (objectRef.element == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("horizontalArrangement");
                horizontal = null;
            } else {
                horizontal = (Arrangement.Horizontal) objectRef.element;
            }
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontal, centerVertically, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierFillMaxSize$default);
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
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1346313687, "C130@5464L610:InvoiceItemRow.kt#eka61e");
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, companion);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor2);
            } else {
                composer.useNode();
            }
            Composer composerM5689constructorimpl2 = Updater.m5689constructorimpl(composer);
            Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 937020341, "C133@5576L480:InvoiceItemRow.kt#eka61e");
            if (objectRef2.element == 0) {
                Intrinsics.throwUninitializedPropertyAccessException(LinkHeader.Parameters.Title);
                str = null;
            } else {
                str = (String) objectRef2.element;
            }
            long jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
            long sp = TextUnitKt.getSp(13);
            FontWeight semiBold = FontWeight.INSTANCE.getSemiBold();
            if (objectRef.element == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("horizontalArrangement");
                horizontal2 = null;
            } else {
                horizontal2 = (Arrangement.Horizontal) objectRef.element;
            }
            if (Intrinsics.areEqual(horizontal2, Arrangement.INSTANCE.getStart())) {
                modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m9424constructorimpl(20.0f), 0.0f, 0.0f, 0.0f, 14, null);
            } else {
                modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, Dp.m9424constructorimpl(20.0f), 0.0f, 11, null);
            }
            TextKt.m4297TextNvy7gAk(str, modifierM2048paddingqDBjuR0$default, jM6624getWhite0d7_KjU, null, sp, null, semiBold, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 1597824, 0, 262056);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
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

    static final Unit InvoiceItemRowView$lambda$4(State state, final InvoiceItemViewModel invoiceItemViewModel, final Context context, final State state2, final NavHostController navHostController, final Function0 function0, final SwipeToDismissBoxState swipeToDismissBoxState, RowScope SwipeToDismissBox, Composer composer, int i) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(SwipeToDismissBox, "$this$SwipeToDismissBox");
        ComposerKt.sourceInformation(composer, "C148@6115L4125:InvoiceItemRow.kt#eka61e");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(321192416, i, -1, "com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemRowView.<anonymous> (InvoiceItemRow.kt:148)");
            }
            Modifier modifierM2046paddingVpY3zN4$default = PaddingKt.m2046paddingVpY3zN4$default(PaddingKt.m2046paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(BackgroundKt.m1455backgroundbw27NRU$default(Modifier.INSTANCE, Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null), 0.0f, 1, null), 0.0f, Dp.m9424constructorimpl(16.0f), 1, null), Dp.m9424constructorimpl(22.0f), 0.0f, 2, null);
            Alignment.Vertical top = Alignment.INSTANCE.getTop();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), top, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM2046paddingVpY3zN4$default);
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
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1716255033, "C157@6416L58,161@6619L1163,156@6384L1479,186@7877L2353:InvoiceItemRow.kt#eka61e");
            Painter painterPainterResource = PainterResources_androidKt.painterResource(getRadioButtonIconInfo((InvoiceItemModel) state.getValue()).getFirst().intValue(), composer, 0);
            Modifier modifierM2090size3ABfNKs = SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(21.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 609557231, "CC(remember):InvoiceItemRow.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(invoiceItemViewModel) | composer.changedInstance(context) | composer.changed(state2) | composer.changedInstance(navHostController) | composer.changed(function0) | composer.changedInstance(swipeToDismissBoxState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemRowKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InvoiceItemRowKt.InvoiceItemRowView$lambda$4$0$0$0(invoiceItemViewModel, context, function0, state2, navHostController, swipeToDismissBoxState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            IconKt.m3744Iconww6aTOc(painterPainterResource, (String) null, ClickableKt.m1490clickableoSLSa3U$default(modifierM2090size3ABfNKs, false, null, null, null, (Function0) objRememberedValue, 15, null), getRadioButtonIconInfo((InvoiceItemModel) state.getValue()).getSecond().m6597unboximpl(), composer, Painter.$stable | 48, 0);
            Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m9424constructorimpl(16.0f), 0.0f, Dp.m9424constructorimpl(40.0f), 0.0f, 10, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_4 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierM2048paddingqDBjuR0$default);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor2);
            } else {
                composer.useNode();
            }
            Composer composerM5689constructorimpl2 = Updater.m5689constructorimpl(composer);
            Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 316607117, "C192@8108L240,200@8366L1437,233@9821L395:InvoiceItemRow.kt#eka61e");
            TextKt.m4297TextNvy7gAk(((InvoiceItemModel) state.getValue()).getPartNumber(), null, ColorKt.getPrimaryText(), null, TextUnitKt.getSp(15), null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m9335getEllipsisgIe3tQ8(), false, 1, 0, null, null, composer, 24960, 24960, 241642);
            Composer composer2 = composer;
            Arrangement.Horizontal spaceBetween = Arrangement.Absolute.INSTANCE.getSpaceBetween();
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(spaceBetween, Alignment.INSTANCE.getTop(), composer2, 6);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer2, companion);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor3);
            } else {
                composer2.useNode();
            }
            Composer composerM5689constructorimpl3 = Updater.m5689constructorimpl(composer2);
            Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -1735796688, "C213@8878L907:InvoiceItemRow.kt#eka61e");
            String partDescription = ((InvoiceItemModel) state.getValue()).getPartDescription();
            if (partDescription == null) {
                composer2.startReplaceGroup(-1735797620);
                composer2.endReplaceGroup();
                str = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
            } else {
                composer2.startReplaceGroup(-1735797619);
                ComposerKt.sourceInformation(composer2, "*203@8511L323");
                str = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
                str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                TextKt.m4297TextNvy7gAk(partDescription, RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), ColorsKt.getGrey62(), null, TextUnitKt.getSp(13), null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m9335getEllipsisgIe3tQ8(), false, 1, 0, null, null, composer, 24960, 24960, 241640);
                composer2 = composer;
                Unit unit = Unit.INSTANCE;
                composer2.endReplaceGroup();
                Unit unit2 = Unit.INSTANCE;
            }
            Modifier modifierM2004offsetVpY3zN4$default = OffsetKt.m2004offsetVpY3zN4$default(Modifier.INSTANCE, Dp.m9424constructorimpl(40.0f), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str);
            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer2, modifierM2004offsetVpY3zN4$default);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, str2);
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor4);
            } else {
                composer2.useNode();
            }
            Composer composerM5689constructorimpl4 = Updater.m5689constructorimpl(composer2);
            Updater.m5697setimpl(composerM5689constructorimpl4, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, 1616680610, "C:InvoiceItemRow.kt#eka61e");
            if (((InvoiceItemModel) state.getValue()).isFlagged()) {
                composer2.startReplaceGroup(1616694745);
                ComposerKt.sourceInformation(composer2, "216@9055L36,215@9007L349");
                IconKt.m3744Iconww6aTOc(PainterResources_androidKt.painterResource(R.drawable.flag_red, composer2, 0), (String) null, SizeKt.m2092sizeVpY3zN4(Modifier.INSTANCE, Dp.m9424constructorimpl(18.0f), Dp.m9424constructorimpl(21.0f)), Color.INSTANCE.m6621getRed0d7_KjU(), composer2, Painter.$stable | 3504, 0);
                composer2.endReplaceGroup();
            } else if (((InvoiceItemModel) state.getValue()).getHasWarning()) {
                composer2.startReplaceGroup(1617156459);
                ComposerKt.sourceInformation(composer2, "224@9494L35,223@9446L291");
                IconKt.m3744Iconww6aTOc(PainterResources_androidKt.painterResource(R.drawable.ic_info, composer2, 0), (String) null, SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(18.0f)), ColorsKt.getWarningOrange(), composer2, Painter.$stable | 3504, 0);
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(1617461902);
                composer2.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            String roPartDescription = ((InvoiceItemModel) state.getValue()).getRoPartDescription();
            long sp = TextUnitKt.getSp(13);
            long warningOrange = !((InvoiceItemModel) state.getValue()).isLinkedToRO() ? ColorsKt.getWarningOrange() : ColorsKt.getGrey62();
            TextKt.m4297TextNvy7gAk(roPartDescription, null, warningOrange, null, sp, FontStyle.m8956boximpl(!((InvoiceItemModel) state.getValue()).isLinkedToRO() ? FontStyle.INSTANCE.m8965getItalic_LCdwA() : FontStyle.INSTANCE.m8966getNormal_LCdwA()), null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m9335getEllipsisgIe3tQ8(), false, 1, 0, null, null, composer, 24576, 24960, 241610);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoiceItemRowView$lambda$4$0$0$0(final InvoiceItemViewModel invoiceItemViewModel, Context context, final Function0 function0, final State state, final NavHostController navHostController, final SwipeToDismissBoxState swipeToDismissBoxState) {
        if (invoiceItemViewModel.getShouldDisplayLinkOrphanItemPrompt()) {
            displayLinkOrphanItemPrompt(context, invoiceItemViewModel.getLinkOrphanItemPromptTitle(), invoiceItemViewModel.getLinkOrphanItemPromptMessage(), new Function0() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemRowKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return InvoiceItemRowKt.InvoiceItemRowView$lambda$4$0$0$0$0(invoiceItemViewModel, state, navHostController);
                }
            }, new Function0() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemRowKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return InvoiceItemRowKt.InvoiceItemRowView$lambda$4$0$0$0$1(function0);
                }
            }, new Function0() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemRowKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return InvoiceItemRowKt.InvoiceItemRowView$lambda$4$0$0$0$2(invoiceItemViewModel, swipeToDismissBoxState);
                }
            });
        } else {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoiceItemRowView$lambda$4$0$0$0$0(InvoiceItemViewModel invoiceItemViewModel, State state, NavHostController navHostController) {
        String json;
        invoiceItemViewModel.onLinkToRepairOrderTapped();
        LinkableRepairOrderPartsModel linkableRepairOrderPartsModel = (LinkableRepairOrderPartsModel) state.getValue();
        if (linkableRepairOrderPartsModel != null && (json = linkableRepairOrderPartsModel.toJson()) != null) {
            NavController.navigate$default(navHostController, new NavigationRoutes.RepairOrderParts(json), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoiceItemRowView$lambda$4$0$0$0$1(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoiceItemRowView$lambda$4$0$0$0$2(InvoiceItemViewModel invoiceItemViewModel, SwipeToDismissBoxState swipeToDismissBoxState) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(invoiceItemViewModel), null, null, new InvoiceItemRowKt$InvoiceItemRowView$4$1$1$1$3$1(swipeToDismissBoxState, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoiceItemRowView$lambda$5$0(InvoiceItemViewModel invoiceItemViewModel, State state, SwipeToDismissBoxState swipeToDismissBoxState, NavHostController navHostController) {
        String json;
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(invoiceItemViewModel), null, null, new InvoiceItemRowKt$InvoiceItemRowView$5$1$1(swipeToDismissBoxState, null), 3, null);
        invoiceItemViewModel.onLinkToRepairOrderTapped();
        LinkableRepairOrderPartsModel linkableRepairOrderPartsModel = (LinkableRepairOrderPartsModel) state.getValue();
        if (linkableRepairOrderPartsModel != null && (json = linkableRepairOrderPartsModel.toJson()) != null) {
            NavController.navigate$default(navHostController, new NavigationRoutes.RepairOrderParts(json), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoiceItemRowView$lambda$6$0(InvoiceItemViewModel invoiceItemViewModel, SwipeToDismissBoxState swipeToDismissBoxState, Function0 function0) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(invoiceItemViewModel), null, null, new InvoiceItemRowKt$InvoiceItemRowView$6$1$1(swipeToDismissBoxState, function0, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvoiceItemRowView$lambda$7$0(InvoiceItemViewModel invoiceItemViewModel, SwipeToDismissBoxState swipeToDismissBoxState) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(invoiceItemViewModel), null, null, new InvoiceItemRowKt$InvoiceItemRowView$7$1$1(swipeToDismissBoxState, null), 3, null);
        return Unit.INSTANCE;
    }

    private static final Pair<Integer, Color> getRadioButtonIconInfo(InvoiceItemModel invoiceItemModel) {
        if (invoiceItemModel.isFlaggedAsMissingFromOrder()) {
            return TuplesKt.to(Integer.valueOf(R.drawable.cancel_24px), Color.m6577boximpl(Color.INSTANCE.m6621getRed0d7_KjU()));
        }
        return invoiceItemModel.isReceived() ? TuplesKt.to(Integer.valueOf(R.drawable.check_circle_24px), Color.m6577boximpl(ColorsKt.getPrimaryBlue())) : TuplesKt.to(Integer.valueOf(R.drawable.radio_button_unchecked_24px), Color.m6577boximpl(Color.INSTANCE.m6617getGray0d7_KjU()));
    }

    private static final void displayLinkOrphanItemPrompt(Context context, String str, String str2, final Function0<Unit> function0, final Function0<Unit> function1, final Function0<Unit> function2) {
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemRowKt$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                InvoiceItemRowKt.displayLinkOrphanItemPrompt$lambda$0(function0, function1, dialogInterface, i);
            }
        };
        new MaterialAlertDialogBuilder(context, R.style.AppTheme_CCCMaterialDialog).setCancelable(true).setTitle((CharSequence) str).setMessage((CharSequence) str2).setNegativeButton(R.string.yes_all_caps, onClickListener).setPositiveButton(R.string.no_all_caps, onClickListener).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemRowKt$$ExternalSyntheticLambda3
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                function2.invoke();
            }
        }).show();
    }

    static final void displayLinkOrphanItemPrompt$lambda$0(Function0 function0, Function0 function1, DialogInterface dialogInterface, int i) {
        if (i == -2) {
            function0.invoke();
        } else {
            if (i != -1) {
                return;
            }
            function1.invoke();
        }
    }
}
