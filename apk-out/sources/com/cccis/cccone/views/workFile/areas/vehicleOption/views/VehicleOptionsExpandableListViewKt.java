package com.cccis.cccone.views.workFile.areas.vehicleOption.views;

import android.app.Activity;
import android.content.Context;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.CardKt;
import androidx.compose.material.IconKt;
import androidx.compose.material.ScaffoldKt;
import androidx.compose.material.SurfaceKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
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
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.RotateKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.PrimitiveResources_androidKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.constraintlayout.compose.ConstrainedLayoutReference;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.ConstraintSetForInlineDsl;
import androidx.constraintlayout.compose.Measurer2;
import androidx.constraintlayout.compose.ToolingUtilsKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.compose.component.ExpandableListCardViewKt;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.views.workFile.areas.vehicleOption.viewModels.VehicleOptionModel;
import com.cccis.cccone.views.workFile.areas.vehicleOption.viewModels.VehicleOptionsGroupModel;
import com.cccis.cccone.views.workFile.areas.vehicleOption.viewModels.VehicleOptionsTabType;
import com.cccis.cccone.views.workFile.areas.vehicleOption.viewModels.WorkfileVehicleOptionsViewModel;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: VehicleOptionsExpandableListView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000J\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\u001a3\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u001c\u0010\u0004\u001a\u0018\u0012\b\u0012\u00060\u0006j\u0002`\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\t\u001a'\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0007¢\u0006\u0002\u0010\u0010\u001a%\u0010\u0011\u001a\u00020\u00012\b\b\u0002\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u0015H\u0007¢\u0006\u0002\u0010\u0016\u001a\r\u0010\u0017\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0018¨\u0006\u0019²\u0006\n\u0010\u000b\u001a\u00020\fX\u008a\u0084\u0002²\u0006\u0010\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\r0\u001bX\u008a\u0084\u0002²\u0006\u0010\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u001bX\u008a\u0084\u0002²\u0006\n\u0010\u001d\u001a\u00020\u000fX\u008a\u0084\u0002"}, d2 = {"VehicleOptionsExpandableListView", "", "vm", "Lcom/cccis/cccone/views/workFile/areas/vehicleOption/viewModels/WorkfileVehicleOptionsViewModel;", "onError", "Lkotlin/Function2;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "(Lcom/cccis/cccone/views/workFile/areas/vehicleOption/viewModels/WorkfileVehicleOptionsViewModel;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "VehicleOptionExpandableCellContent", "tab", "Lcom/cccis/cccone/views/workFile/areas/vehicleOption/viewModels/VehicleOptionsTabType;", "Lcom/cccis/cccone/views/workFile/areas/vehicleOption/viewModels/VehicleOptionsGroupModel;", "visible", "", "(Lcom/cccis/cccone/views/workFile/areas/vehicleOption/viewModels/VehicleOptionsTabType;Lcom/cccis/cccone/views/workFile/areas/vehicleOption/viewModels/VehicleOptionsGroupModel;ZLandroidx/compose/runtime/Composer;II)V", "VehicleReportButton", "modifier", "Landroidx/compose/ui/Modifier;", "onCardClick", "Lkotlin/Function0;", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "Preview_Empty", "(Landroidx/compose/runtime/Composer;I)V", "androidApp", "cards", "", "expandedCardIds", "isReportAvailable"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class VehicleOptionsExpandableListViewKt {
    static final Unit Preview_Empty$lambda$0(int i, Composer composer, int i2) {
        Preview_Empty(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit VehicleOptionExpandableCellContent$lambda$3(VehicleOptionsTabType vehicleOptionsTabType, VehicleOptionsGroupModel vehicleOptionsGroupModel, boolean z, int i, int i2, Composer composer, int i3) {
        VehicleOptionExpandableCellContent(vehicleOptionsTabType, vehicleOptionsGroupModel, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void VehicleOptionsExpandableListView$lambda$4$0$0(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
    }

    static final Unit VehicleOptionsExpandableListView$lambda$6(WorkfileVehicleOptionsViewModel workfileVehicleOptionsViewModel, Function2 function2, int i, Composer composer, int i2) {
        VehicleOptionsExpandableListView(workfileVehicleOptionsViewModel, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit VehicleReportButton$lambda$1(Modifier modifier, Function0 function0, int i, int i2, Composer composer, int i3) {
        VehicleReportButton(modifier, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void VehicleOptionsExpandableListView(final WorkfileVehicleOptionsViewModel vm, final Function2<? super Exception, ? super String, Unit> onError, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(onError, "onError");
        Composer composerStartRestartGroup = composer.startRestartGroup(712416892);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(VehicleOptionsExpandableListView)N(vm,onError)74@3507L7,75@3546L7,76@3592L16,77@3654L16,78@3721L16,79@3805L16,80@3847L24,83@4009L299,83@3976L332,96@4323L5514,96@4314L5523:VehicleOptionsExpandableListView.kt#93ztsb");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(vm) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onError) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(712416892, i2, -1, "com.cccis.cccone.views.workFile.areas.vehicleOption.views.VehicleOptionsExpandableListView (VehicleOptionsExpandableListView.kt:72)");
            }
            ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner = AndroidCompositionLocals_androidKt.getLocalLifecycleOwner();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localLifecycleOwner);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final LifecycleOwner lifecycleOwner = (LifecycleOwner) objConsume;
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Context context = (Context) objConsume2;
            final State stateCollectAsState = SnapshotStateKt.collectAsState(vm.getSelectedTabTypeFlow(), null, composerStartRestartGroup, 0, 1);
            final State stateCollectAsState2 = SnapshotStateKt.collectAsState(vm.getFilteredOptionGroupsFlow(), null, composerStartRestartGroup, 0, 1);
            final State stateCollectAsState3 = SnapshotStateKt.collectAsState(vm.getExpandedCardIdsList(), null, composerStartRestartGroup, 0, 1);
            final State stateCollectAsState4 = SnapshotStateKt.collectAsState(vm.getVerViewModel().isReportAvailableFlow(), null, composerStartRestartGroup, 0, 1);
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
            LoadingViewController.Companion companion = LoadingViewController.INSTANCE;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            final LoadingViewController loadingViewControllerCreate = companion.create((Activity) context, "Downloading report...");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1732855463, "CC(remember):VehicleOptionsExpandableListView.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(lifecycleOwner) | composerStartRestartGroup.changedInstance(loadingViewControllerCreate);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.views.workFile.areas.vehicleOption.views.VehicleOptionsExpandableListViewKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VehicleOptionsExpandableListViewKt.VehicleOptionsExpandableListView$lambda$4$0(lifecycleOwner, loadingViewControllerCreate, (DisposableEffectScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.DisposableEffect(lifecycleOwner, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue2, composerStartRestartGroup, 0);
            composer2 = composerStartRestartGroup;
            ScaffoldKt.m3138Scaffold27mzLpw(null, null, null, null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(1297920894, true, new Function3() { // from class: com.cccis.cccone.views.workFile.areas.vehicleOption.views.VehicleOptionsExpandableListViewKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return VehicleOptionsExpandableListViewKt.VehicleOptionsExpandableListView$lambda$5(stateCollectAsState4, coroutineScope, loadingViewControllerCreate, vm, context, onError, stateCollectAsState2, stateCollectAsState3, stateCollectAsState, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composer2, 0, 12582912, 131071);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.vehicleOption.views.VehicleOptionsExpandableListViewKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VehicleOptionsExpandableListViewKt.VehicleOptionsExpandableListView$lambda$6(vm, onError, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult VehicleOptionsExpandableListView$lambda$4$0(final LifecycleOwner lifecycleOwner, final LoadingViewController loadingViewController, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        final LifecycleEventObserver lifecycleEventObserver = new LifecycleEventObserver() { // from class: com.cccis.cccone.views.workFile.areas.vehicleOption.views.VehicleOptionsExpandableListViewKt$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                VehicleOptionsExpandableListViewKt.VehicleOptionsExpandableListView$lambda$4$0$0(lifecycleOwner2, event);
            }
        };
        lifecycleOwner.getLifecycle().addObserver(lifecycleEventObserver);
        return new DisposableEffectResult() { // from class: com.cccis.cccone.views.workFile.areas.vehicleOption.views.VehicleOptionsExpandableListViewKt$VehicleOptionsExpandableListView$lambda$4$0$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                loadingViewController.dispose();
                lifecycleOwner.getLifecycle().removeObserver(lifecycleEventObserver);
            }
        };
    }

    static final Unit VehicleOptionsExpandableListView$lambda$5(final State state, final CoroutineScope coroutineScope, final LoadingViewController loadingViewController, final WorkfileVehicleOptionsViewModel workfileVehicleOptionsViewModel, final Context context, final Function2 function2, final State state2, final State state3, final State state4, PaddingValues padding, Composer composer, int i) {
        int i2;
        Object obj;
        Intrinsics.checkNotNullParameter(padding, "padding");
        ComposerKt.sourceInformation(composer, "CN(padding):VehicleOptionsExpandableListView.kt#93ztsb");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(padding) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1297920894, i2, -1, "com.cccis.cccone.views.workFile.areas.vehicleOption.views.VehicleOptionsExpandableListView.<anonymous> (VehicleOptionsExpandableListView.kt:97)");
            }
            if (VehicleOptionsExpandableListView$lambda$1(state2).isEmpty()) {
                composer.startReplaceGroup(-1229093289);
                ComposerKt.sourceInformation(composer, "98@4379L2485");
                Modifier modifierPadding = PaddingKt.padding(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ColorKt.getPrimaryBg(), null, 2, null), padding);
                composer.startReplaceGroup(-1003410150);
                ComposerKt.sourceInformation(composer, "CC(ConstraintLayout)P(3,4!1,2)414@18758L7,415@18785L31,416@18833L36,417@18904L34,418@18963L45,419@19034L53,421@19113L1030,445@20172L288,454@20553L33,456@20645L729,453@20495L885:ConstraintLayout.kt#fysre8");
                composer.startReplaceGroup(212064437);
                ComposerKt.sourceInformation(composer, "359@16265L33,360@16347L33,361@16401L70,362@16501L53,363@16587L101,366@16711L54,368@16821L1432,399@18263L441");
                composer.endReplaceGroup();
                ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume = composer.consume(localDensity);
                ComposerKt.sourceInformationMarkerEnd(composer);
                Density density = (Density) objConsume;
                ComposerKt.sourceInformationMarkerStart(composer, 212145252, "CC(remember):ConstraintLayout.kt#9igjgp");
                Object objRememberedValue = composer.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Measurer2(density);
                    composer.updateRememberedValue(objRememberedValue);
                }
                final Measurer2 measurer2 = (Measurer2) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerStart(composer, 212146793, "CC(remember):ConstraintLayout.kt#9igjgp");
                Object objRememberedValue2 = composer.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new ConstraintLayoutScope();
                    composer.updateRememberedValue(objRememberedValue2);
                }
                final ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerStart(composer, 212149063, "CC(remember):ConstraintLayout.kt#9igjgp");
                Object objRememberedValue3 = composer.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composer.updateRememberedValue(objRememberedValue3);
                }
                final MutableState mutableState = (MutableState) objRememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerStart(composer, 212150962, "CC(remember):ConstraintLayout.kt#9igjgp");
                Object objRememberedValue4 = composer.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new ConstraintSetForInlineDsl(constraintLayoutScope);
                    composer.updateRememberedValue(objRememberedValue4);
                }
                final ConstraintSetForInlineDsl constraintSetForInlineDsl = (ConstraintSetForInlineDsl) objRememberedValue4;
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerStart(composer, 212153242, "CC(remember):ConstraintLayout.kt#9igjgp");
                Object objRememberedValue5 = composer.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = SnapshotStateKt.mutableStateOf(Unit.INSTANCE, SnapshotStateKt.neverEqualPolicy());
                    composer.updateRememberedValue(objRememberedValue5);
                }
                final MutableState mutableState2 = (MutableState) objRememberedValue5;
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerStart(composer, 212156747, "CC(remember):ConstraintLayout.kt#9igjgp");
                final int i3 = 257;
                boolean zChangedInstance = composer.changedInstance(measurer2) | composer.changed(257);
                Object objRememberedValue6 = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    obj = (MeasurePolicy) new MeasurePolicy() { // from class: com.cccis.cccone.views.workFile.areas.vehicleOption.views.VehicleOptionsExpandableListViewKt$VehicleOptionsExpandableListView$lambda$5$$inlined$ConstraintLayout$2
                        @Override // androidx.compose.ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: measure-3p2s80s */
                        public final MeasureResult mo1232measure3p2s80s(MeasureScope measureScope, final List<? extends Measurable> list, long j) {
                            final LinkedHashMap linkedHashMap = new LinkedHashMap();
                            mutableState2.getValue();
                            long jM9824performMeasureDjhGOtQ = measurer2.m9824performMeasureDjhGOtQ(j, measureScope.getLayoutDirection(), constraintSetForInlineDsl, list, linkedHashMap, i3);
                            mutableState.getValue();
                            int iM9595getWidthimpl = IntSize.m9595getWidthimpl(jM9824performMeasureDjhGOtQ);
                            int iM9594getHeightimpl = IntSize.m9594getHeightimpl(jM9824performMeasureDjhGOtQ);
                            final Measurer2 measurer3 = measurer2;
                            return MeasureScope.layout$default(measureScope, iM9595getWidthimpl, iM9594getHeightimpl, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.vehicleOption.views.VehicleOptionsExpandableListViewKt$VehicleOptionsExpandableListView$lambda$5$$inlined$ConstraintLayout$2.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                    invoke2(placementScope);
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(Placeable.PlacementScope placementScope) {
                                    measurer3.performLayout(placementScope, list, linkedHashMap);
                                }
                            }, 4, null);
                        }
                    };
                    composer.updateRememberedValue(obj);
                } else {
                    obj = objRememberedValue6;
                }
                MeasurePolicy measurePolicy = (MeasurePolicy) obj;
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerStart(composer, 212189893, "CC(remember):ConstraintLayout.kt#9igjgp");
                Object objRememberedValue7 = composer.rememberedValue();
                if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue7 = (Function0) new Function0<Unit>() { // from class: com.cccis.cccone.views.workFile.areas.vehicleOption.views.VehicleOptionsExpandableListViewKt$VehicleOptionsExpandableListView$lambda$5$$inlined$ConstraintLayout$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            MutableState mutableState3 = mutableState;
                            mutableState3.setValue(Boolean.valueOf(!((Boolean) mutableState3.getValue()).booleanValue()));
                            constraintSetForInlineDsl.setKnownDirty(true);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue7);
                }
                final Function0 function0 = (Function0) objRememberedValue7;
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerStart(composer, 212201830, "CC(remember):ConstraintLayout.kt#9igjgp");
                boolean zChangedInstance2 = composer.changedInstance(measurer2);
                Object objRememberedValue8 = composer.rememberedValue();
                if (zChangedInstance2 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue8 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.vehicleOption.views.VehicleOptionsExpandableListViewKt$VehicleOptionsExpandableListView$lambda$5$$inlined$ConstraintLayout$4
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            invoke2(semanticsPropertyReceiver);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            ToolingUtilsKt.setDesignInfoProvider(semanticsPropertyReceiver, measurer2);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue8);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                LayoutKt.MultiMeasureLayout(SemanticsModifierKt.semantics$default(modifierPadding, false, (Function1) objRememberedValue8, 1, null), ComposableLambdaKt.rememberComposableLambda(1200550679, true, new Function2<Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.vehicleOption.views.VehicleOptionsExpandableListViewKt$VehicleOptionsExpandableListView$lambda$5$$inlined$ConstraintLayout$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i4) {
                        ComposerKt.sourceInformation(composer2, "C462@20987L9,467@21322L28:ConstraintLayout.kt#fysre8");
                        if ((i4 & 3) != 2 || !composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1200550679, i4, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:459)");
                            }
                            mutableState2.setValue(Unit.INSTANCE);
                            int helpersHashCode = constraintLayoutScope.getHelpersHashCode();
                            constraintLayoutScope.reset();
                            ConstraintLayoutScope constraintLayoutScope2 = constraintLayoutScope;
                            composer2.startReplaceGroup(-1842161158);
                            ComposerKt.sourceInformation(composer2, "C108@4759L221,106@4626L355:VehicleOptionsExpandableListView.kt#93ztsb");
                            ConstrainedLayoutReference constrainedLayoutReferenceComponent1 = constraintLayoutScope2.createRefs().component1();
                            Modifier.Companion companion = Modifier.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer2, -1583441559, "CC(remember):VehicleOptionsExpandableListView.kt#9igjgp");
                            VehicleOptionsExpandableListViewKt$VehicleOptionsExpandableListView$2$1$1$1 vehicleOptionsExpandableListViewKt$VehicleOptionsExpandableListView$2$1$1$1RememberedValue = composer2.rememberedValue();
                            if (vehicleOptionsExpandableListViewKt$VehicleOptionsExpandableListView$2$1$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                vehicleOptionsExpandableListViewKt$VehicleOptionsExpandableListView$2$1$1$1RememberedValue = VehicleOptionsExpandableListViewKt$VehicleOptionsExpandableListView$2$1$1$1.INSTANCE;
                                composer2.updateRememberedValue(vehicleOptionsExpandableListViewKt$VehicleOptionsExpandableListView$2$1$1$1RememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            VehicleOptionsSelectVehicleViewKt.VehicleOptionsNoOptionsView(false, constraintLayoutScope2.constrainAs(companion, constrainedLayoutReferenceComponent1, (Function1) vehicleOptionsExpandableListViewKt$VehicleOptionsExpandableListView$2$1$1$1RememberedValue), composer2, 6, 0);
                            if (VehicleOptionsExpandableListViewKt.VehicleOptionsExpandableListView$lambda$3(state)) {
                                composer2.startReplaceGroup(-1841737358);
                                ComposerKt.sourceInformation(composer2, "124@5379L1453,116@5044L1788");
                                Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(12.0f), Dp.m9424constructorimpl(20.0f), Dp.m9424constructorimpl(12.0f), 0.0f, 8, null);
                                ComposerKt.sourceInformationMarkerStart(composer2, -1583420487, "CC(remember):VehicleOptionsExpandableListView.kt#9igjgp");
                                boolean zChangedInstance3 = composer2.changedInstance(coroutineScope) | composer2.changedInstance(loadingViewController) | composer2.changedInstance(workfileVehicleOptionsViewModel) | composer2.changedInstance(context) | composer2.changed(function2);
                                VehicleOptionsExpandableListViewKt$VehicleOptionsExpandableListView$2$1$2$1 vehicleOptionsExpandableListViewKt$VehicleOptionsExpandableListView$2$1$2$1RememberedValue = composer2.rememberedValue();
                                if (zChangedInstance3 || vehicleOptionsExpandableListViewKt$VehicleOptionsExpandableListView$2$1$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                    vehicleOptionsExpandableListViewKt$VehicleOptionsExpandableListView$2$1$2$1RememberedValue = new VehicleOptionsExpandableListViewKt$VehicleOptionsExpandableListView$2$1$2$1(coroutineScope, loadingViewController, workfileVehicleOptionsViewModel, context, function2);
                                    composer2.updateRememberedValue(vehicleOptionsExpandableListViewKt$VehicleOptionsExpandableListView$2$1$2$1RememberedValue);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composer2);
                                VehicleOptionsExpandableListViewKt.VehicleReportButton(modifierM2048paddingqDBjuR0$default, (Function0) vehicleOptionsExpandableListViewKt$VehicleOptionsExpandableListView$2$1$2$1RememberedValue, composer2, 0, 0);
                                composer2.endReplaceGroup();
                            } else {
                                composer2.startReplaceGroup(-1839980650);
                                composer2.endReplaceGroup();
                            }
                            composer2.endReplaceGroup();
                            if (constraintLayoutScope.getHelpersHashCode() != helpersHashCode) {
                                EffectsKt.SideEffect(function0, composer2, 6);
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                }, composer, 54), measurePolicy, composer, 48, 0);
                composer.endReplaceGroup();
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1226584707);
                ComposerKt.sourceInformation(composer, "163@7216L2605,156@6894L2927");
                Modifier modifierPadding2 = PaddingKt.padding(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ColorKt.getPrimaryBg(), null, 2, null), padding);
                PaddingValues paddingValuesM2041PaddingValuesa9UjIt4$default = PaddingKt.m2041PaddingValuesa9UjIt4$default(0.0f, Dp.m9424constructorimpl(20.0f), 0.0f, Dp.m9424constructorimpl(20.0f), 5, null);
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_4 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(12.0f));
                ComposerKt.sourceInformationMarkerStart(composer, 1761558475, "CC(remember):VehicleOptionsExpandableListView.kt#9igjgp");
                boolean zChanged = composer.changed(state) | composer.changedInstance(coroutineScope) | composer.changedInstance(loadingViewController) | composer.changedInstance(workfileVehicleOptionsViewModel) | composer.changedInstance(context) | composer.changed(function2) | composer.changed(state2) | composer.changed(state3) | composer.changed(state4);
                Object objRememberedValue9 = composer.rememberedValue();
                if (zChanged || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    Object obj2 = new Function1() { // from class: com.cccis.cccone.views.workFile.areas.vehicleOption.views.VehicleOptionsExpandableListViewKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return VehicleOptionsExpandableListViewKt.VehicleOptionsExpandableListView$lambda$5$1$0(coroutineScope, loadingViewController, workfileVehicleOptionsViewModel, context, function2, state, state2, state3, state4, (LazyListScope) obj3);
                        }
                    };
                    composer.updateRememberedValue(obj2);
                    objRememberedValue9 = obj2;
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                LazyDslKt.LazyColumn(modifierPadding2, null, paddingValuesM2041PaddingValuesa9UjIt4$default, false, horizontalOrVerticalM1914spacedBy0680j_4, null, null, false, null, (Function1) objRememberedValue9, composer, 24960, 490);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VehicleOptionsExpandableListView$lambda$5$1$0(final CoroutineScope coroutineScope, final LoadingViewController loadingViewController, final WorkfileVehicleOptionsViewModel workfileVehicleOptionsViewModel, final Context context, final Function2 function2, final State state, State state2, final State state3, final State state4, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(1408352421, true, new Function3() { // from class: com.cccis.cccone.views.workFile.areas.vehicleOption.views.VehicleOptionsExpandableListViewKt$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return VehicleOptionsExpandableListViewKt.VehicleOptionsExpandableListView$lambda$5$1$0$0(coroutineScope, loadingViewController, workfileVehicleOptionsViewModel, context, function2, state, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, null);
        final List<VehicleOptionsGroupModel> listVehicleOptionsExpandableListView$lambda$1 = VehicleOptionsExpandableListView$lambda$1(state2);
        final VehicleOptionsExpandableListViewKt$VehicleOptionsExpandableListView$lambda$5$1$0$$inlined$items$default$1 vehicleOptionsExpandableListViewKt$VehicleOptionsExpandableListView$lambda$5$1$0$$inlined$items$default$1 = new Function1() { // from class: com.cccis.cccone.views.workFile.areas.vehicleOption.views.VehicleOptionsExpandableListViewKt$VehicleOptionsExpandableListView$lambda$5$1$0$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(VehicleOptionsGroupModel vehicleOptionsGroupModel) {
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((VehicleOptionsGroupModel) obj);
            }
        };
        LazyColumn.items(listVehicleOptionsExpandableListView$lambda$1.size(), null, new Function1<Integer, Object>() { // from class: com.cccis.cccone.views.workFile.areas.vehicleOption.views.VehicleOptionsExpandableListViewKt$VehicleOptionsExpandableListView$lambda$5$1$0$$inlined$items$default$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return vehicleOptionsExpandableListViewKt$VehicleOptionsExpandableListView$lambda$5$1$0$$inlined$items$default$1.invoke(listVehicleOptionsExpandableListView$lambda$1.get(i));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.vehicleOption.views.VehicleOptionsExpandableListViewKt$VehicleOptionsExpandableListView$lambda$5$1$0$$inlined$items$default$4
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                int i3;
                ComposerKt.sourceInformation(composer, "CN(it)178@8834L22:LazyDsl.kt#428nma");
                if ((i2 & 6) == 0) {
                    i3 = i2 | (composer.changed(lazyItemScope) ? 4 : 2);
                } else {
                    i3 = i2;
                }
                if ((i2 & 48) == 0) {
                    i3 |= composer.changed(i) ? 32 : 16;
                }
                if (!composer.shouldExecute((i3 & 147) != 146, i3 & 1)) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(802480018, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                }
                final VehicleOptionsGroupModel vehicleOptionsGroupModel = (VehicleOptionsGroupModel) listVehicleOptionsExpandableListView$lambda$1.get(i);
                composer.startReplaceGroup(-1780272903);
                ComposerKt.sourceInformation(composer, "CN(card)*209@9417L36,211@9549L240,207@9322L467:VehicleOptionsExpandableListView.kt#93ztsb");
                VehicleOptionsGroupModel vehicleOptionsGroupModel2 = vehicleOptionsGroupModel;
                ComposerKt.sourceInformationMarkerStart(composer, 219669115, "CC(remember):VehicleOptionsExpandableListView.kt#9igjgp");
                boolean zChangedInstance = composer.changedInstance(workfileVehicleOptionsViewModel) | composer.changedInstance(vehicleOptionsGroupModel);
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    final WorkfileVehicleOptionsViewModel workfileVehicleOptionsViewModel2 = workfileVehicleOptionsViewModel;
                    objRememberedValue = (Function0) new Function0<Unit>() { // from class: com.cccis.cccone.views.workFile.areas.vehicleOption.views.VehicleOptionsExpandableListViewKt$VehicleOptionsExpandableListView$2$2$1$2$1$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            workfileVehicleOptionsViewModel2.onCardArrowClicked(vehicleOptionsGroupModel.getCode());
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                boolean zContains = VehicleOptionsExpandableListViewKt.VehicleOptionsExpandableListView$lambda$2(state3).contains(vehicleOptionsGroupModel.getCode());
                final State state5 = state4;
                final State state6 = state3;
                ExpandableListCardViewKt.m10682ExpandableListCard7vTi2eA(vehicleOptionsGroupModel2, (Function0) objRememberedValue, zContains, 0L, 0L, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, ComposableLambdaKt.rememberComposableLambda(-1879263362, true, new Function2<Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.vehicleOption.views.VehicleOptionsExpandableListViewKt$VehicleOptionsExpandableListView$2$2$1$2$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i4) {
                        ComposerKt.sourceInformation(composer2, "C212@9575L192:VehicleOptionsExpandableListView.kt#93ztsb");
                        if (!composer2.shouldExecute((i4 & 3) != 2, i4 & 1)) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1879263362, i4, -1, "com.cccis.cccone.views.workFile.areas.vehicleOption.views.VehicleOptionsExpandableListView.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (VehicleOptionsExpandableListView.kt:212)");
                        }
                        VehicleOptionsExpandableListViewKt.VehicleOptionExpandableCellContent(VehicleOptionsExpandableListViewKt.VehicleOptionsExpandableListView$lambda$0(state5), vehicleOptionsGroupModel, VehicleOptionsExpandableListViewKt.VehicleOptionsExpandableListView$lambda$2(state6).contains(vehicleOptionsGroupModel.getCode()), composer2, 0, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, 0, 48, 2040);
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VehicleOptionsExpandableListView$lambda$5$1$0$0(final CoroutineScope coroutineScope, final LoadingViewController loadingViewController, final WorkfileVehicleOptionsViewModel workfileVehicleOptionsViewModel, final Context context, final Function2 function2, State state, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C:VehicleOptionsExpandableListView.kt#93ztsb");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1408352421, i, -1, "com.cccis.cccone.views.workFile.areas.vehicleOption.views.VehicleOptionsExpandableListView.<anonymous>.<anonymous>.<anonymous>.<anonymous> (VehicleOptionsExpandableListView.kt:165)");
            }
            if (VehicleOptionsExpandableListView$lambda$3(state)) {
                composer.startReplaceGroup(-1308435242);
                ComposerKt.sourceInformation(composer, "173@7628L1593,166@7310L1911");
                Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(12.0f), 0.0f, Dp.m9424constructorimpl(12.0f), 0.0f, 10, null);
                ComposerKt.sourceInformationMarkerStart(composer, 511992382, "CC(remember):VehicleOptionsExpandableListView.kt#9igjgp");
                boolean zChangedInstance = composer.changedInstance(coroutineScope) | composer.changedInstance(loadingViewController) | composer.changedInstance(workfileVehicleOptionsViewModel) | composer.changedInstance(context) | composer.changed(function2);
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    Function0 function0 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.vehicleOption.views.VehicleOptionsExpandableListViewKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return VehicleOptionsExpandableListViewKt.VehicleOptionsExpandableListView$lambda$5$1$0$0$0$0(coroutineScope, loadingViewController, workfileVehicleOptionsViewModel, context, function2);
                        }
                    };
                    composer.updateRememberedValue(function0);
                    objRememberedValue = function0;
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                VehicleReportButton(modifierM2048paddingqDBjuR0$default, (Function0) objRememberedValue, composer, 6, 0);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1306552643);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VehicleOptionsExpandableListView$lambda$5$1$0$0$0$0(CoroutineScope coroutineScope, LoadingViewController loadingViewController, WorkfileVehicleOptionsViewModel workfileVehicleOptionsViewModel, Context context, Function2 function2) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new VehicleOptionsExpandableListViewKt$VehicleOptionsExpandableListView$2$2$1$1$1$1$1(loadingViewController, workfileVehicleOptionsViewModel, context, function2, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x006a  */
    /* JADX WARN: Code duplicated, block: B:31:0x006c  */
    /* JADX WARN: Code duplicated, block: B:34:0x0075 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0077  */
    /* JADX WARN: Code duplicated, block: B:38:0x007e  */
    /* JADX WARN: Code duplicated, block: B:41:0x009c  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:47:0x0139  */
    /* JADX WARN: Code duplicated, block: B:49:0x013e  */
    /* JADX WARN: Code duplicated, block: B:52:0x0148  */
    /* JADX WARN: Code duplicated, block: B:54:? A[RETURN, SYNTHETIC] */
    public static final void VehicleOptionExpandableCellContent(final VehicleOptionsTabType tab, final VehicleOptionsGroupModel vm, boolean z, Composer composer, final int i, final int i2) {
        int i3;
        boolean z2;
        boolean z3;
        final boolean z4;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Object objRememberedValue;
        Object objRememberedValue2;
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(vm, "vm");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1647191623);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(VehicleOptionExpandableCellContent)N(tab,vm,visible)230@10018L275,239@10319L246,252@10687L193,248@10571L309:VehicleOptionsExpandableListView.kt#93ztsb");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(tab.ordinal()) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(vm) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 == 0) {
            if ((i & 384) == 0) {
                z2 = z;
                i3 |= composerStartRestartGroup.changed(z2) ? 256 : 128;
            }
            if ((i3 & 147) != 146) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
                composerStartRestartGroup.skipToGroupEnd();
                z4 = z2;
            } else {
                if (i4 != 0) {
                    z2 = true;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1647191623, i3, -1, "com.cccis.cccone.views.workFile.areas.vehicleOption.views.VehicleOptionExpandableCellContent (VehicleOptionsExpandableListView.kt:229)");
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1891788076, "CC(remember):VehicleOptionsExpandableListView.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = EnterExitTransitionKt.expandVertically$default(AnimationSpecKt.tween$default(120, 0, null, 6, null), Alignment.INSTANCE.getTop(), false, null, 12, null).plus(EnterExitTransitionKt.fadeIn(AnimationSpecKt.tween$default(120, 0, null, 6, null), 0.3f));
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                EnterTransition enterTransition = (EnterTransition) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1891797679, "CC(remember):VehicleOptionsExpandableListView.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = EnterExitTransitionKt.shrinkVertically$default(AnimationSpecKt.tween$default(120, 0, null, 6, null), Alignment.INSTANCE.getTop(), false, null, 12, null).plus(EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(120, 0, null, 6, null), 0.0f, 2, null));
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                boolean z5 = z2;
                AnimatedVisibilityKt.AnimatedVisibility(z5, (Modifier) null, enterTransition, (ExitTransition) objRememberedValue2, (String) null, ComposableLambdaKt.rememberComposableLambda(-740956527, true, new Function3() { // from class: com.cccis.cccone.views.workFile.areas.vehicleOption.views.VehicleOptionsExpandableListViewKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return VehicleOptionsExpandableListViewKt.VehicleOptionExpandableCellContent$lambda$2(tab, vm, (AnimatedVisibilityScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i3 >> 6) & 14) | 200064, 18);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z4 = z5;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.vehicleOption.views.VehicleOptionsExpandableListViewKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return VehicleOptionsExpandableListViewKt.VehicleOptionExpandableCellContent$lambda$3(tab, vm, z4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        z2 = z;
        if ((i3 & 147) != 146) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
            z4 = z2;
        } else {
            if (i4 != 0) {
                z2 = true;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1647191623, i3, -1, "com.cccis.cccone.views.workFile.areas.vehicleOption.views.VehicleOptionExpandableCellContent (VehicleOptionsExpandableListView.kt:229)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1891788076, "CC(remember):VehicleOptionsExpandableListView.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = EnterExitTransitionKt.expandVertically$default(AnimationSpecKt.tween$default(120, 0, null, 6, null), Alignment.INSTANCE.getTop(), false, null, 12, null).plus(EnterExitTransitionKt.fadeIn(AnimationSpecKt.tween$default(120, 0, null, 6, null), 0.3f));
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            EnterTransition enterTransition2 = (EnterTransition) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1891797679, "CC(remember):VehicleOptionsExpandableListView.kt#9igjgp");
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = EnterExitTransitionKt.shrinkVertically$default(AnimationSpecKt.tween$default(120, 0, null, 6, null), Alignment.INSTANCE.getTop(), false, null, 12, null).plus(EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(120, 0, null, 6, null), 0.0f, 2, null));
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            boolean z6 = z2;
            AnimatedVisibilityKt.AnimatedVisibility(z6, (Modifier) null, enterTransition2, (ExitTransition) objRememberedValue2, (String) null, ComposableLambdaKt.rememberComposableLambda(-740956527, true, new Function3() { // from class: com.cccis.cccone.views.workFile.areas.vehicleOption.views.VehicleOptionsExpandableListViewKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return VehicleOptionsExpandableListViewKt.VehicleOptionExpandableCellContent$lambda$2(tab, vm, (AnimatedVisibilityScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i3 >> 6) & 14) | 200064, 18);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z4 = z6;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.vehicleOption.views.VehicleOptionsExpandableListViewKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VehicleOptionsExpandableListViewKt.VehicleOptionExpandableCellContent$lambda$3(tab, vm, z4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit VehicleOptionExpandableCellContent$lambda$2(VehicleOptionsTabType vehicleOptionsTabType, VehicleOptionsGroupModel vehicleOptionsGroupModel, AnimatedVisibilityScope AnimatedVisibility, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
        ComposerKt.sourceInformation(composer, "C:VehicleOptionsExpandableListView.kt#93ztsb");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-740956527, i, -1, "com.cccis.cccone.views.workFile.areas.vehicleOption.views.VehicleOptionExpandableCellContent.<anonymous> (VehicleOptionsExpandableListView.kt:253)");
        }
        if (vehicleOptionsTabType.getId() <= -1) {
            composer.startReplaceGroup(-1998776207);
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(-1998929967);
            ComposerKt.sourceInformation(composer, "254@10728L136");
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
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
            ComposerKt.sourceInformationMarkerStart(composer, 151681632, "C:VehicleOptionsExpandableListView.kt#93ztsb");
            composer.startReplaceGroup(-826390448);
            ComposerKt.sourceInformation(composer, "*256@10802L30");
            Iterator<T> it = vehicleOptionsGroupModel.getFilteredOptions().iterator();
            while (it.hasNext()) {
                VehicleOptionCheckmarkCellKt.VehicleOptionCheckmarkCell((VehicleOptionModel) it.next(), composer, 0);
            }
            composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    public static final void VehicleReportButton(Modifier modifier, final Function0<Unit> onCardClick, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        final Modifier.Companion companion;
        Intrinsics.checkNotNullParameter(onCardClick, "onCardClick");
        Composer composerStartRestartGroup = composer.startRestartGroup(-766358751);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(VehicleReportButton)N(modifier,onCardClick)267@11047L40,270@11165L1357,265@10982L1540:VehicleOptionsExpandableListView.kt#93ztsb");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerStartRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onCardClick) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
            companion = modifier2;
        } else {
            companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-766358751, i3, -1, "com.cccis.cccone.views.workFile.areas.vehicleOption.views.VehicleReportButton (VehicleOptionsExpandableListView.kt:264)");
            }
            CardKt.m2963CardFjzlyU(companion, RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(Dp.m9424constructorimpl(8.0f)), Color.INSTANCE.m6624getWhite0d7_KjU(), 0L, null, PrimitiveResources_androidKt.dimensionResource(R.dimen.homeElevation, composerStartRestartGroup, 0), ComposableLambdaKt.rememberComposableLambda(-1959752034, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.vehicleOption.views.VehicleOptionsExpandableListViewKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VehicleOptionsExpandableListViewKt.VehicleReportButton$lambda$0(onCardClick, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, (i3 & 14) | 1573248, 24);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.vehicleOption.views.VehicleOptionsExpandableListViewKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VehicleOptionsExpandableListViewKt.VehicleReportButton$lambda$1(companion, onCardClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit VehicleReportButton$lambda$0(Function0 function0, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C271@11175L1341:VehicleOptionsExpandableListView.kt#93ztsb");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1959752034, i, -1, "com.cccis.cccone.views.workFile.areas.vehicleOption.views.VehicleReportButton.<anonymous> (VehicleOptionsExpandableListView.kt:271)");
            }
            Modifier modifierM1490clickableoSLSa3U$default = ClickableKt.m1490clickableoSLSa3U$default(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(40.0f)), false, null, null, null, function0, 15, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM1490clickableoSLSa3U$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, -1963147008, "C282@11582L50,277@11377L330,285@11720L412,302@12382L49,296@12145L361:VehicleOptionsExpandableListView.kt#93ztsb");
            IconKt.m3073Iconww6aTOc(PainterResources_androidKt.painterResource(R.drawable.ic_vehicle_report, composer, 0), "vehicle report icon", SizeKt.m2092sizeVpY3zN4(PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m9424constructorimpl(16.0f), 0.0f, Dp.m9424constructorimpl(10.0f), 0.0f, 10, null), Dp.m9424constructorimpl(16.0f), Dp.m9424constructorimpl(18.0f)), ColorKt.getBuildSheetBlue(), composer, Painter.$stable | 3504, 0);
            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            int iM9282getStarte0LSkKk = TextAlign.INSTANCE.m9282getStarte0LSkKk();
            TextKt.m3238Text4IGK_g("Vehicle equipment report", modifierWeight$default, ColorKt.getPrimaryBlue(), TextUnitKt.getSp(12), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) FontFamily.INSTANCE.getSansSerif(), 0L, (TextDecoration) null, TextAlign.m9270boximpl(iM9282getStarte0LSkKk), 0L, TextOverflow.INSTANCE.m9335getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 200070, 3120, 120208);
            IconKt.m3073Iconww6aTOc(PainterResources_androidKt.painterResource(R.drawable.ic_external_link, composer, 0), "vehicle report icon", RotateKt.rotate(SizeKt.m2092sizeVpY3zN4(PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m9424constructorimpl(8.0f), 0.0f, Dp.m9424constructorimpl(16.0f), 0.0f, 10, null), Dp.m9424constructorimpl(10.0f), Dp.m9424constructorimpl(10.0f)), 90.0f), ColorKt.getBuildSheetBlue(), composer, Painter.$stable | 3504, 0);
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

    public static final void Preview_Empty(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1097310278);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(Preview_Empty)312@12573L813:VehicleOptionsExpandableListView.kt#93ztsb");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1097310278, i, -1, "com.cccis.cccone.views.workFile.areas.vehicleOption.views.Preview_Empty (VehicleOptionsExpandableListView.kt:311)");
            }
            SurfaceKt.m3179SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableSingletons$VehicleOptionsExpandableListViewKt.INSTANCE.getLambda$456574206$androidApp(), composerStartRestartGroup, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.vehicleOption.views.VehicleOptionsExpandableListViewKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VehicleOptionsExpandableListViewKt.Preview_Empty$lambda$0(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VehicleOptionsTabType VehicleOptionsExpandableListView$lambda$0(State<? extends VehicleOptionsTabType> state) {
        return state.getValue();
    }

    private static final List<VehicleOptionsGroupModel> VehicleOptionsExpandableListView$lambda$1(State<? extends List<VehicleOptionsGroupModel>> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<String> VehicleOptionsExpandableListView$lambda$2(State<? extends List<String>> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean VehicleOptionsExpandableListView$lambda$3(State<Boolean> state) {
        return state.getValue().booleanValue();
    }
}
