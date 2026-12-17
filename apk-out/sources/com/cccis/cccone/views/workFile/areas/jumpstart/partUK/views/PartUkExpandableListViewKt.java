package com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views;

import androidx.activity.compose.BackHandlerKt;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.material.AndroidAlertDialog_androidKt;
import androidx.compose.material.ButtonKt;
import androidx.compose.material.CardKt;
import androidx.compose.material.IconKt;
import androidx.compose.material.MaterialTheme;
import androidx.compose.material.SurfaceKt;
import androidx.compose.material.SwipeableState;
import androidx.compose.material.TextKt;
import androidx.compose.material3.AppBarKt;
import androidx.compose.material3.TopAppBarDefaults;
import androidx.compose.material3.TopAppBarScrollBehavior;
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
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.DeviceFontFamilyName;
import androidx.compose.ui.text.font.DeviceFontFamilyNameFontKt;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontFamilyKt;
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
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.cccis.cccone.app.ui.compose.component.FullScreenLoadingCloudViewKt;
import com.cccis.cccone.app.ui.compose.component.RevealDirection;
import com.cccis.cccone.app.ui.compose.component.RevealSwipeKt;
import com.cccis.cccone.app.ui.compose.component.RevealValue;
import com.cccis.cccone.app.ui.compose.component.TwoLayerCCCBottomSheetScaffoldKt;
import com.cccis.cccone.app.ui.compose.component.TwoLayerCCCBottomSheetScaffoldState;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.views.DisambiguationViewKt;
import com.cccis.cccone.views.workFile.areas.jumpstart.partUK.viewmodels.LaborHoursViewModel;
import com.cccis.cccone.views.workFile.areas.jumpstart.partUK.viewmodels.PartUkGroupViewModel;
import com.cccis.cccone.views.workFile.areas.jumpstart.partUK.viewmodels.PartUkListViewModel;
import com.cccis.cccone.views.workFile.areas.jumpstart.partUK.viewmodels.PartUkOperation;
import com.cccis.cccone.views.workFile.areas.jumpstart.partUK.viewmodels.PartUkOperationKt;
import com.cccis.cccone.views.workFile.areas.jumpstart.partUK.viewmodels.PartUkViewModel;
import com.cccis.framework.ui.R;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: compiled from: PartUkExpandableListView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000T\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\u001aO\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\n\u001as\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u00052\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007H\u0003¢\u0006\u0002\u0010\u0011\u001aG\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u001e\u001a\u0015\u0010\u001f\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020 H\u0007¢\u0006\u0002\u0010!\u001a\r\u0010\"\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010#\u001a\r\u0010$\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010#¨\u0006%²\u0006\u0010\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001c0'X\u008a\u0084\u0002²\u0006\n\u0010\u000e\u001a\u00020\u0005X\u008a\u0084\u0002²\u0006\n\u0010(\u001a\u00020\u0005X\u008a\u0084\u0002²\u0006\n\u0010)\u001a\u00020\u0005X\u008a\u0084\u0002²\u0006\n\u0010*\u001a\u00020+X\u008a\u0084\u0002²\u0006\n\u0010*\u001a\u00020+X\u008a\u0084\u0002"}, d2 = {"PartUkExpandableListView", "", "vm", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/partUK/viewmodels/PartUkListViewModel;", "shouldShowCloud", "", "onBack", "Lkotlin/Function0;", "onLoadingQuestionsBack", "onNext", "(Lcom/cccis/cccone/views/workFile/areas/jumpstart/partUK/viewmodels/PartUkListViewModel;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "PartsUkTopBar", "scrollBehavior", "Landroidx/compose/material3/TopAppBarScrollBehavior;", "isCollapsed", "showSettings", "onSettings", "(Landroidx/compose/material3/TopAppBarScrollBehavior;ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "PartUkCellContent", "scope", "Lkotlinx/coroutines/CoroutineScope;", "scaffoldState", "Lcom/cccis/cccone/app/ui/compose/component/TwoLayerCCCBottomSheetScaffoldState;", "hourLazyState", "Landroidx/compose/foundation/lazy/LazyListState;", "minuteLazyState", "listVM", "groupVM", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/partUK/viewmodels/PartUkGroupViewModel;", "visible", "(Lkotlinx/coroutines/CoroutineScope;Lcom/cccis/cccone/app/ui/compose/component/TwoLayerCCCBottomSheetScaffoldState;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/foundation/lazy/LazyListState;Lcom/cccis/cccone/views/workFile/areas/jumpstart/partUK/viewmodels/PartUkListViewModel;Lcom/cccis/cccone/views/workFile/areas/jumpstart/partUK/viewmodels/PartUkGroupViewModel;ZLandroidx/compose/runtime/Composer;II)V", "SelectedOperationView", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/partUK/viewmodels/PartUkViewModel;", "(Lcom/cccis/cccone/views/workFile/areas/jumpstart/partUK/viewmodels/PartUkViewModel;Landroidx/compose/runtime/Composer;I)V", "Preview_PartsUkTopBar", "(Landroidx/compose/runtime/Composer;I)V", "Preview_PartCards", "androidApp", "cards", "", "cardExpanded", "autoClose", "selectedOperation", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/partUK/viewmodels/PartUkOperation;"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class PartUkExpandableListViewKt {

    /* JADX INFO: compiled from: PartUkExpandableListView.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RevealValue.values().length];
            try {
                iArr[RevealValue.FullyRevealedEnd.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RevealValue.FullyRevealedStart.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RevealValue.Default.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static final Unit PartUkCellContent$lambda$3(CoroutineScope coroutineScope, TwoLayerCCCBottomSheetScaffoldState twoLayerCCCBottomSheetScaffoldState, LazyListState lazyListState, LazyListState lazyListState2, PartUkListViewModel partUkListViewModel, PartUkGroupViewModel partUkGroupViewModel, boolean z, int i, int i2, Composer composer, int i3) {
        PartUkCellContent(coroutineScope, twoLayerCCCBottomSheetScaffoldState, lazyListState, lazyListState2, partUkListViewModel, partUkGroupViewModel, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit PartUkExpandableListView$lambda$12(PartUkListViewModel partUkListViewModel, boolean z, Function0 function0, Function0 function1, Function0 function2, int i, int i2, Composer composer, int i3) {
        PartUkExpandableListView(partUkListViewModel, z, function0, function1, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit PartsUkTopBar$lambda$5(TopAppBarScrollBehavior topAppBarScrollBehavior, boolean z, boolean z2, Function0 function0, Function0 function1, Function0 function2, boolean z3, Function0 function3, int i, int i2, Composer composer, int i3) {
        PartsUkTopBar(topAppBarScrollBehavior, z, z2, function0, function1, function2, z3, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit Preview_PartCards$lambda$0(int i, Composer composer, int i2) {
        Preview_PartCards(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit Preview_PartsUkTopBar$lambda$0(int i, Composer composer, int i2) {
        Preview_PartsUkTopBar(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit SelectedOperationView$lambda$1(PartUkViewModel partUkViewModel, int i, Composer composer, int i2) {
        SelectedOperationView(partUkViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x0063  */
    /* JADX WARN: Code duplicated, block: B:32:0x0066  */
    /* JADX WARN: Code duplicated, block: B:34:0x006a  */
    /* JADX WARN: Code duplicated, block: B:36:0x0072  */
    /* JADX WARN: Code duplicated, block: B:37:0x0075  */
    /* JADX WARN: Code duplicated, block: B:42:0x007f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0085  */
    /* JADX WARN: Code duplicated, block: B:45:0x0088  */
    /* JADX WARN: Code duplicated, block: B:49:0x0093  */
    /* JADX WARN: Code duplicated, block: B:50:0x0095  */
    /* JADX WARN: Code duplicated, block: B:53:0x009e  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:67:0x0122  */
    /* JADX WARN: Code duplicated, block: B:70:0x0151  */
    /* JADX WARN: Code duplicated, block: B:73:0x0198  */
    /* JADX WARN: Code duplicated, block: B:76:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:78:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:82:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:84:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:87:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:89:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:91:0x0319  */
    /* JADX WARN: Code duplicated, block: B:94:0x0328  */
    /* JADX WARN: Code duplicated, block: B:96:0x0330  */
    /* JADX WARN: Code duplicated, block: B:99:0x033b  */
    public static final void PartUkExpandableListView(final PartUkListViewModel partUkListViewModel, final boolean z, Function0<Unit> function0, Function0<Unit> function1, final Function0<Unit> onNext, Composer composer, final int i, final int i2) {
        int i3;
        Function0<Unit> function2;
        int i4;
        Function0<Unit> function3;
        int i5;
        boolean z2;
        final Function0<Unit> function4;
        final Function0<Unit> function5;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        final Function0<Unit> function6;
        final TopAppBarScrollBehavior topAppBarScrollBehaviorExitUntilCollapsedScrollBehavior;
        Object objRememberedValue;
        Object objRememberedValue2;
        CoroutineScope coroutineScope;
        Object objRememberedValue3;
        boolean z3;
        final MutableState mutableState;
        Density density;
        WindowInsets tappableElement;
        int bottom;
        boolean zChanged;
        Object objRememberedValue4;
        CoroutineScope coroutineScope2;
        boolean zChanged2;
        Object objRememberedValue5;
        Object objRememberedValue6;
        int i6;
        final PartUkListViewModel vm = partUkListViewModel;
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(onNext, "onNext");
        Composer composerStartRestartGroup = composer.startRestartGroup(493169600);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(PartUkExpandableListView)N(vm,shouldShowCloud,onBack,onLoadingQuestionsBack,onNext)61@2963L16,63@3064L24,63@3031L58,64@3122L109,69@3256L45,70@3318L24,71@3367L23,72@3417L23,73@3464L35,75@3532L7,76@3579L15,78@3681L56,82@3765L104,119@5312L6,91@4082L267,97@4379L845,122@5410L1164,86@3875L2699:PartUkExpandableListView.kt#hny0j5");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(vm) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        int i7 = i2 & 4;
        if (i7 == 0) {
            if ((i & 384) == 0) {
                function2 = function0;
                i3 |= composerStartRestartGroup.changedInstance(function2) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    function3 = function1;
                    if (composerStartRestartGroup.changedInstance(function3)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                if ((i & 24576) == 0) {
                    if (composerStartRestartGroup.changedInstance(onNext)) {
                        i6 = 16384;
                    } else {
                        i6 = 8192;
                    }
                    i3 |= i6;
                }
                if ((i3 & 9363) != 9362) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z2, i3 & 1)) {
                    composerStartRestartGroup.skipToGroupEnd();
                    function4 = function2;
                    function5 = function3;
                } else {
                    if (i7 != 0) {
                        function2 = null;
                    }
                    if (i4 != 0) {
                        function6 = null;
                    } else {
                        function6 = function3;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(493169600, i3, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListView (PartUkExpandableListView.kt:59)");
                    }
                    final State stateCollectAsState = SnapshotStateKt.collectAsState(vm.getPartUkGroupsFlow(), null, composerStartRestartGroup, 0, 1);
                    topAppBarScrollBehaviorExitUntilCollapsedScrollBehavior = TopAppBarDefaults.INSTANCE.exitUntilCollapsedScrollBehavior(AppBarKt.rememberTopAppBarState(0.0f, 0.0f, 0.0f, composerStartRestartGroup, 0, 7), null, null, null, composerStartRestartGroup, TopAppBarDefaults.$stable << 12, 14);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1489598861, "CC(remember):PartUkExpandableListView.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda18
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Boolean.valueOf(PartUkExpandableListViewKt.PartUkExpandableListView$lambda$1$0(topAppBarScrollBehaviorExitUntilCollapsedScrollBehavior));
                            }
                        });
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    final State state = (State) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    final TwoLayerCCCBottomSheetScaffoldState twoLayerCCCBottomSheetScaffoldStateRememberTwoLayerCCCBottomSheetScaffoldState = TwoLayerCCCBottomSheetScaffoldKt.rememberTwoLayerCCCBottomSheetScaffoldState(null, null, composerStartRestartGroup, 0, 3);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    coroutineScope = (CoroutineScope) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    final LazyListState lazyListStateRememberLazyListState = LazyListStateKt.rememberLazyListState(0, 0, composerStartRestartGroup, 0, 3);
                    final LazyListState lazyListStateRememberLazyListState2 = LazyListStateKt.rememberLazyListState(0, 0, composerStartRestartGroup, 0, 3);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1489609731, "CC(remember):PartUkExpandableListView.kt#9igjgp");
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    z3 = false;
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    mutableState = (MutableState) objRememberedValue3;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume = composerStartRestartGroup.consume(localDensity);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    density = (Density) objConsume;
                    tappableElement = WindowInsets_androidKt.getTappableElement(WindowInsets.INSTANCE, composerStartRestartGroup, 6);
                    bottom = tappableElement.getBottom(density);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1489616696, "CC(remember):PartUkExpandableListView.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(bottom);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        coroutineScope2 = coroutineScope;
                    } else {
                        coroutineScope2 = coroutineScope;
                        if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        }
                        final boolean zBooleanValue = ((Boolean) objRememberedValue4).booleanValue();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1489619432, "CC(remember):PartUkExpandableListView.kt#9igjgp");
                        zChanged2 = composerStartRestartGroup.changed(bottom);
                        objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged2 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue5 = Dp.m9422boximpl(WindowInsetsKt.asPaddingValues(tappableElement, density).getBottom());
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                        }
                        final float fM9438unboximpl = ((Dp) objRememberedValue5).m9438unboximpl();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        final Function0<Unit> function7 = function2;
                        final CoroutineScope coroutineScope3 = coroutineScope2;
                        Function0<Unit> function8 = function6;
                        vm = partUkListViewModel;
                        TwoLayerCCCBottomSheetScaffoldKt.m10714TwoLayerCCCBottomSheetScaffold7bUmpc(null, coroutineScope3, twoLayerCCCBottomSheetScaffoldStateRememberTwoLayerCCCBottomSheetScaffoldState, ComposableLambdaKt.rememberComposableLambda(-559905380, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda19
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return PartUkExpandableListViewKt.PartUkExpandableListView$lambda$6(topAppBarScrollBehaviorExitUntilCollapsedScrollBehavior, z, function7, function6, onNext, partUkListViewModel, state, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(858116270, true, new Function3() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda20
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return PartUkExpandableListViewKt.PartUkExpandableListView$lambda$7(partUkListViewModel, coroutineScope3, twoLayerCCCBottomSheetScaffoldStateRememberTwoLayerCCCBottomSheetScaffoldState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerStartRestartGroup, 54), null, null, false, false, MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, MaterialTheme.$stable).getLarge(), null, 0.0f, 0.0f, 0L, 0L, 0L, 0L, Dp.m9424constructorimpl(0.0f), 0.0f, false, false, false, false, false, 0.0f, 0.0f, 0L, 0L, null, false, 0.0f, ComposableLambdaKt.rememberComposableLambda(-1993198195, true, new Function3() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda21
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return PartUkExpandableListViewKt.PartUkExpandableListView$lambda$8(z, zBooleanValue, fM9438unboximpl, stateCollectAsState, partUkListViewModel, coroutineScope3, twoLayerCCCBottomSheetScaffoldStateRememberTwoLayerCCCBottomSheetScaffoldState, lazyListStateRememberLazyListState, lazyListStateRememberLazyListState2, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, 906169344, 100663296, 24582, 384, 2129393873, 1);
                        composerStartRestartGroup = composerStartRestartGroup;
                        if (((Boolean) mutableState.getValue()).booleanValue()) {
                            composerStartRestartGroup.startReplaceGroup(-1063612243);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "160@6658L30,163@6841L152,162@6761L50,159@6614L389");
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1489711934, "CC(remember):PartUkExpandableListView.kt#9igjgp");
                            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue6 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda23
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return PartUkExpandableListViewKt.PartUkExpandableListView$lambda$9$0(mutableState);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            AndroidAlertDialog_androidKt.m2907AlertDialog6oU6zVQ((Function0) objRememberedValue6, ComposableLambdaKt.rememberComposableLambda(600415187, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda24
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return PartUkExpandableListViewKt.PartUkExpandableListView$lambda$10(mutableState, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), null, null, ComposableSingletons$PartUkExpandableListViewKt.INSTANCE.m11365getLambda$1914086096$androidApp(), ComposableLambdaKt.rememberComposableLambda(-1320597425, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda25
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return PartUkExpandableListViewKt.PartUkExpandableListView$lambda$11(vm, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composerStartRestartGroup, 54), null, 0L, 0L, null, composerStartRestartGroup, 221238, 972);
                            composerStartRestartGroup = composerStartRestartGroup;
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup.startReplaceGroup(-1063223038);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function4 = function7;
                        function5 = function8;
                    }
                    if (bottom != 0) {
                        z3 = true;
                    }
                    objRememberedValue4 = Boolean.valueOf(z3);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    final boolean zBooleanValue2 = ((Boolean) objRememberedValue4).booleanValue();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1489619432, "CC(remember):PartUkExpandableListView.kt#9igjgp");
                    zChanged2 = composerStartRestartGroup.changed(bottom);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2) {
                        objRememberedValue5 = Dp.m9422boximpl(WindowInsetsKt.asPaddingValues(tappableElement, density).getBottom());
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    } else {
                        objRememberedValue5 = Dp.m9422boximpl(WindowInsetsKt.asPaddingValues(tappableElement, density).getBottom());
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    final float fM9438unboximpl2 = ((Dp) objRememberedValue5).m9438unboximpl();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    final Function0 function9 = function2;
                    final CoroutineScope coroutineScope4 = coroutineScope2;
                    Function0<Unit> function10 = function6;
                    vm = partUkListViewModel;
                    TwoLayerCCCBottomSheetScaffoldKt.m10714TwoLayerCCCBottomSheetScaffold7bUmpc(null, coroutineScope4, twoLayerCCCBottomSheetScaffoldStateRememberTwoLayerCCCBottomSheetScaffoldState, ComposableLambdaKt.rememberComposableLambda(-559905380, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda19
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return PartUkExpandableListViewKt.PartUkExpandableListView$lambda$6(topAppBarScrollBehaviorExitUntilCollapsedScrollBehavior, z, function9, function6, onNext, partUkListViewModel, state, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(858116270, true, new Function3() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda20
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return PartUkExpandableListViewKt.PartUkExpandableListView$lambda$7(partUkListViewModel, coroutineScope4, twoLayerCCCBottomSheetScaffoldStateRememberTwoLayerCCCBottomSheetScaffoldState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54), null, null, false, false, MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, MaterialTheme.$stable).getLarge(), null, 0.0f, 0.0f, 0L, 0L, 0L, 0L, Dp.m9424constructorimpl(0.0f), 0.0f, false, false, false, false, false, 0.0f, 0.0f, 0L, 0L, null, false, 0.0f, ComposableLambdaKt.rememberComposableLambda(-1993198195, true, new Function3() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda21
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return PartUkExpandableListViewKt.PartUkExpandableListView$lambda$8(z, zBooleanValue2, fM9438unboximpl2, stateCollectAsState, partUkListViewModel, coroutineScope4, twoLayerCCCBottomSheetScaffoldStateRememberTwoLayerCCCBottomSheetScaffoldState, lazyListStateRememberLazyListState, lazyListStateRememberLazyListState2, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 906169344, 100663296, 24582, 384, 2129393873, 1);
                    composerStartRestartGroup = composerStartRestartGroup;
                    if (((Boolean) mutableState.getValue()).booleanValue()) {
                        composerStartRestartGroup.startReplaceGroup(-1063612243);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "160@6658L30,163@6841L152,162@6761L50,159@6614L389");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1489711934, "CC(remember):PartUkExpandableListView.kt#9igjgp");
                        objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue6 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda23
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return PartUkExpandableListViewKt.PartUkExpandableListView$lambda$9$0(mutableState);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        AndroidAlertDialog_androidKt.m2907AlertDialog6oU6zVQ((Function0) objRememberedValue6, ComposableLambdaKt.rememberComposableLambda(600415187, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda24
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return PartUkExpandableListViewKt.PartUkExpandableListView$lambda$10(mutableState, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), null, null, ComposableSingletons$PartUkExpandableListViewKt.INSTANCE.m11365getLambda$1914086096$androidApp(), ComposableLambdaKt.rememberComposableLambda(-1320597425, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda25
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return PartUkExpandableListViewKt.PartUkExpandableListView$lambda$11(vm, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), null, 0L, 0L, null, composerStartRestartGroup, 221238, 972);
                        composerStartRestartGroup = composerStartRestartGroup;
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-1063223038);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function4 = function9;
                    function5 = function10;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda26
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return PartUkExpandableListViewKt.PartUkExpandableListView$lambda$12(vm, z, function4, function5, onNext, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            function3 = function1;
            if ((i & 24576) == 0) {
                if (composerStartRestartGroup.changedInstance(onNext)) {
                    i6 = 16384;
                } else {
                    i6 = 8192;
                }
                i3 |= i6;
            }
            if ((i3 & 9363) != 9362) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z2, i3 & 1)) {
                composerStartRestartGroup.skipToGroupEnd();
                function4 = function2;
                function5 = function3;
            } else {
                if (i7 != 0) {
                    function2 = null;
                }
                if (i4 != 0) {
                    function6 = null;
                } else {
                    function6 = function3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(493169600, i3, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListView (PartUkExpandableListView.kt:59)");
                }
                final State stateCollectAsState2 = SnapshotStateKt.collectAsState(vm.getPartUkGroupsFlow(), null, composerStartRestartGroup, 0, 1);
                topAppBarScrollBehaviorExitUntilCollapsedScrollBehavior = TopAppBarDefaults.INSTANCE.exitUntilCollapsedScrollBehavior(AppBarKt.rememberTopAppBarState(0.0f, 0.0f, 0.0f, composerStartRestartGroup, 0, 7), null, null, null, composerStartRestartGroup, TopAppBarDefaults.$stable << 12, 14);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1489598861, "CC(remember):PartUkExpandableListView.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Boolean.valueOf(PartUkExpandableListViewKt.PartUkExpandableListView$lambda$1$0(topAppBarScrollBehaviorExitUntilCollapsedScrollBehavior));
                        }
                    });
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                final State state2 = (State) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final TwoLayerCCCBottomSheetScaffoldState twoLayerCCCBottomSheetScaffoldStateRememberTwoLayerCCCBottomSheetScaffoldState2 = TwoLayerCCCBottomSheetScaffoldKt.rememberTwoLayerCCCBottomSheetScaffoldState(null, null, composerStartRestartGroup, 0, 3);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                coroutineScope = (CoroutineScope) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final LazyListState lazyListStateRememberLazyListState3 = LazyListStateKt.rememberLazyListState(0, 0, composerStartRestartGroup, 0, 3);
                final LazyListState lazyListStateRememberLazyListState4 = LazyListStateKt.rememberLazyListState(0, 0, composerStartRestartGroup, 0, 3);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1489609731, "CC(remember):PartUkExpandableListView.kt#9igjgp");
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                z3 = false;
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                mutableState = (MutableState) objRememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ProvidableCompositionLocal<Density> localDensity2 = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume2 = composerStartRestartGroup.consume(localDensity2);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                density = (Density) objConsume2;
                tappableElement = WindowInsets_androidKt.getTappableElement(WindowInsets.INSTANCE, composerStartRestartGroup, 6);
                bottom = tappableElement.getBottom(density);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1489616696, "CC(remember):PartUkExpandableListView.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(bottom);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    coroutineScope2 = coroutineScope;
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    }
                    final boolean zBooleanValue3 = ((Boolean) objRememberedValue4).booleanValue();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1489619432, "CC(remember):PartUkExpandableListView.kt#9igjgp");
                    zChanged2 = composerStartRestartGroup.changed(bottom);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2) {
                        objRememberedValue5 = Dp.m9422boximpl(WindowInsetsKt.asPaddingValues(tappableElement, density).getBottom());
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    } else {
                        objRememberedValue5 = Dp.m9422boximpl(WindowInsetsKt.asPaddingValues(tappableElement, density).getBottom());
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    final float fM9438unboximpl3 = ((Dp) objRememberedValue5).m9438unboximpl();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    final Function0 function11 = function2;
                    final CoroutineScope coroutineScope5 = coroutineScope2;
                    Function0<Unit> function12 = function6;
                    vm = partUkListViewModel;
                    TwoLayerCCCBottomSheetScaffoldKt.m10714TwoLayerCCCBottomSheetScaffold7bUmpc(null, coroutineScope5, twoLayerCCCBottomSheetScaffoldStateRememberTwoLayerCCCBottomSheetScaffoldState2, ComposableLambdaKt.rememberComposableLambda(-559905380, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda19
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return PartUkExpandableListViewKt.PartUkExpandableListView$lambda$6(topAppBarScrollBehaviorExitUntilCollapsedScrollBehavior, z, function11, function6, onNext, partUkListViewModel, state2, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(858116270, true, new Function3() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda20
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return PartUkExpandableListViewKt.PartUkExpandableListView$lambda$7(partUkListViewModel, coroutineScope5, twoLayerCCCBottomSheetScaffoldStateRememberTwoLayerCCCBottomSheetScaffoldState2, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54), null, null, false, false, MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, MaterialTheme.$stable).getLarge(), null, 0.0f, 0.0f, 0L, 0L, 0L, 0L, Dp.m9424constructorimpl(0.0f), 0.0f, false, false, false, false, false, 0.0f, 0.0f, 0L, 0L, null, false, 0.0f, ComposableLambdaKt.rememberComposableLambda(-1993198195, true, new Function3() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda21
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return PartUkExpandableListViewKt.PartUkExpandableListView$lambda$8(z, zBooleanValue3, fM9438unboximpl3, stateCollectAsState2, partUkListViewModel, coroutineScope5, twoLayerCCCBottomSheetScaffoldStateRememberTwoLayerCCCBottomSheetScaffoldState2, lazyListStateRememberLazyListState3, lazyListStateRememberLazyListState4, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 906169344, 100663296, 24582, 384, 2129393873, 1);
                    composerStartRestartGroup = composerStartRestartGroup;
                    if (((Boolean) mutableState.getValue()).booleanValue()) {
                        composerStartRestartGroup.startReplaceGroup(-1063612243);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "160@6658L30,163@6841L152,162@6761L50,159@6614L389");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1489711934, "CC(remember):PartUkExpandableListView.kt#9igjgp");
                        objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue6 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda23
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return PartUkExpandableListViewKt.PartUkExpandableListView$lambda$9$0(mutableState);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        AndroidAlertDialog_androidKt.m2907AlertDialog6oU6zVQ((Function0) objRememberedValue6, ComposableLambdaKt.rememberComposableLambda(600415187, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda24
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return PartUkExpandableListViewKt.PartUkExpandableListView$lambda$10(mutableState, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), null, null, ComposableSingletons$PartUkExpandableListViewKt.INSTANCE.m11365getLambda$1914086096$androidApp(), ComposableLambdaKt.rememberComposableLambda(-1320597425, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda25
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return PartUkExpandableListViewKt.PartUkExpandableListView$lambda$11(vm, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), null, 0L, 0L, null, composerStartRestartGroup, 221238, 972);
                        composerStartRestartGroup = composerStartRestartGroup;
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-1063223038);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function4 = function11;
                    function5 = function12;
                } else {
                    coroutineScope2 = coroutineScope;
                }
                if (bottom != 0) {
                    z3 = true;
                }
                objRememberedValue4 = Boolean.valueOf(z3);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                final boolean zBooleanValue4 = ((Boolean) objRememberedValue4).booleanValue();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1489619432, "CC(remember):PartUkExpandableListView.kt#9igjgp");
                zChanged2 = composerStartRestartGroup.changed(bottom);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (!zChanged2) {
                    objRememberedValue5 = Dp.m9422boximpl(WindowInsetsKt.asPaddingValues(tappableElement, density).getBottom());
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                } else {
                    objRememberedValue5 = Dp.m9422boximpl(WindowInsetsKt.asPaddingValues(tappableElement, density).getBottom());
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                final float fM9438unboximpl4 = ((Dp) objRememberedValue5).m9438unboximpl();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final Function0 function13 = function2;
                final CoroutineScope coroutineScope6 = coroutineScope2;
                Function0<Unit> function14 = function6;
                vm = partUkListViewModel;
                TwoLayerCCCBottomSheetScaffoldKt.m10714TwoLayerCCCBottomSheetScaffold7bUmpc(null, coroutineScope6, twoLayerCCCBottomSheetScaffoldStateRememberTwoLayerCCCBottomSheetScaffoldState2, ComposableLambdaKt.rememberComposableLambda(-559905380, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PartUkExpandableListViewKt.PartUkExpandableListView$lambda$6(topAppBarScrollBehaviorExitUntilCollapsedScrollBehavior, z, function13, function6, onNext, partUkListViewModel, state2, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(858116270, true, new Function3() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda20
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return PartUkExpandableListViewKt.PartUkExpandableListView$lambda$7(partUkListViewModel, coroutineScope6, twoLayerCCCBottomSheetScaffoldStateRememberTwoLayerCCCBottomSheetScaffoldState2, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), null, null, false, false, MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, MaterialTheme.$stable).getLarge(), null, 0.0f, 0.0f, 0L, 0L, 0L, 0L, Dp.m9424constructorimpl(0.0f), 0.0f, false, false, false, false, false, 0.0f, 0.0f, 0L, 0L, null, false, 0.0f, ComposableLambdaKt.rememberComposableLambda(-1993198195, true, new Function3() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda21
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return PartUkExpandableListViewKt.PartUkExpandableListView$lambda$8(z, zBooleanValue4, fM9438unboximpl4, stateCollectAsState2, partUkListViewModel, coroutineScope6, twoLayerCCCBottomSheetScaffoldStateRememberTwoLayerCCCBottomSheetScaffoldState2, lazyListStateRememberLazyListState3, lazyListStateRememberLazyListState4, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 906169344, 100663296, 24582, 384, 2129393873, 1);
                composerStartRestartGroup = composerStartRestartGroup;
                if (((Boolean) mutableState.getValue()).booleanValue()) {
                    composerStartRestartGroup.startReplaceGroup(-1063612243);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "160@6658L30,163@6841L152,162@6761L50,159@6614L389");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1489711934, "CC(remember):PartUkExpandableListView.kt#9igjgp");
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda23
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return PartUkExpandableListViewKt.PartUkExpandableListView$lambda$9$0(mutableState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    AndroidAlertDialog_androidKt.m2907AlertDialog6oU6zVQ((Function0) objRememberedValue6, ComposableLambdaKt.rememberComposableLambda(600415187, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda24
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return PartUkExpandableListViewKt.PartUkExpandableListView$lambda$10(mutableState, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), null, null, ComposableSingletons$PartUkExpandableListViewKt.INSTANCE.m11365getLambda$1914086096$androidApp(), ComposableLambdaKt.rememberComposableLambda(-1320597425, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda25
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return PartUkExpandableListViewKt.PartUkExpandableListView$lambda$11(vm, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), null, 0L, 0L, null, composerStartRestartGroup, 221238, 972);
                    composerStartRestartGroup = composerStartRestartGroup;
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1063223038);
                    composerStartRestartGroup.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function4 = function13;
                function5 = function14;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda26
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PartUkExpandableListViewKt.PartUkExpandableListView$lambda$12(vm, z, function4, function5, onNext, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        function2 = function0;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                function3 = function1;
                if (composerStartRestartGroup.changedInstance(function3)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            if ((i & 24576) == 0) {
                if (composerStartRestartGroup.changedInstance(onNext)) {
                    i6 = 16384;
                } else {
                    i6 = 8192;
                }
                i3 |= i6;
            }
            if ((i3 & 9363) != 9362) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z2, i3 & 1)) {
                composerStartRestartGroup.skipToGroupEnd();
                function4 = function2;
                function5 = function3;
            } else {
                if (i7 != 0) {
                    function2 = null;
                }
                if (i4 != 0) {
                    function6 = null;
                } else {
                    function6 = function3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(493169600, i3, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListView (PartUkExpandableListView.kt:59)");
                }
                final State stateCollectAsState3 = SnapshotStateKt.collectAsState(vm.getPartUkGroupsFlow(), null, composerStartRestartGroup, 0, 1);
                topAppBarScrollBehaviorExitUntilCollapsedScrollBehavior = TopAppBarDefaults.INSTANCE.exitUntilCollapsedScrollBehavior(AppBarKt.rememberTopAppBarState(0.0f, 0.0f, 0.0f, composerStartRestartGroup, 0, 7), null, null, null, composerStartRestartGroup, TopAppBarDefaults.$stable << 12, 14);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1489598861, "CC(remember):PartUkExpandableListView.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Boolean.valueOf(PartUkExpandableListViewKt.PartUkExpandableListView$lambda$1$0(topAppBarScrollBehaviorExitUntilCollapsedScrollBehavior));
                        }
                    });
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                final State state3 = (State) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final TwoLayerCCCBottomSheetScaffoldState twoLayerCCCBottomSheetScaffoldStateRememberTwoLayerCCCBottomSheetScaffoldState3 = TwoLayerCCCBottomSheetScaffoldKt.rememberTwoLayerCCCBottomSheetScaffoldState(null, null, composerStartRestartGroup, 0, 3);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                coroutineScope = (CoroutineScope) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final LazyListState lazyListStateRememberLazyListState5 = LazyListStateKt.rememberLazyListState(0, 0, composerStartRestartGroup, 0, 3);
                final LazyListState lazyListStateRememberLazyListState6 = LazyListStateKt.rememberLazyListState(0, 0, composerStartRestartGroup, 0, 3);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1489609731, "CC(remember):PartUkExpandableListView.kt#9igjgp");
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                z3 = false;
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                mutableState = (MutableState) objRememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ProvidableCompositionLocal<Density> localDensity3 = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume3 = composerStartRestartGroup.consume(localDensity3);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                density = (Density) objConsume3;
                tappableElement = WindowInsets_androidKt.getTappableElement(WindowInsets.INSTANCE, composerStartRestartGroup, 6);
                bottom = tappableElement.getBottom(density);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1489616696, "CC(remember):PartUkExpandableListView.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(bottom);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    coroutineScope2 = coroutineScope;
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    }
                    final boolean zBooleanValue5 = ((Boolean) objRememberedValue4).booleanValue();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1489619432, "CC(remember):PartUkExpandableListView.kt#9igjgp");
                    zChanged2 = composerStartRestartGroup.changed(bottom);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2) {
                        objRememberedValue5 = Dp.m9422boximpl(WindowInsetsKt.asPaddingValues(tappableElement, density).getBottom());
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    } else {
                        objRememberedValue5 = Dp.m9422boximpl(WindowInsetsKt.asPaddingValues(tappableElement, density).getBottom());
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    final float fM9438unboximpl5 = ((Dp) objRememberedValue5).m9438unboximpl();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    final Function0 function15 = function2;
                    final CoroutineScope coroutineScope7 = coroutineScope2;
                    Function0<Unit> function16 = function6;
                    vm = partUkListViewModel;
                    TwoLayerCCCBottomSheetScaffoldKt.m10714TwoLayerCCCBottomSheetScaffold7bUmpc(null, coroutineScope7, twoLayerCCCBottomSheetScaffoldStateRememberTwoLayerCCCBottomSheetScaffoldState3, ComposableLambdaKt.rememberComposableLambda(-559905380, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda19
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return PartUkExpandableListViewKt.PartUkExpandableListView$lambda$6(topAppBarScrollBehaviorExitUntilCollapsedScrollBehavior, z, function15, function6, onNext, partUkListViewModel, state3, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(858116270, true, new Function3() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda20
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return PartUkExpandableListViewKt.PartUkExpandableListView$lambda$7(partUkListViewModel, coroutineScope7, twoLayerCCCBottomSheetScaffoldStateRememberTwoLayerCCCBottomSheetScaffoldState3, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54), null, null, false, false, MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, MaterialTheme.$stable).getLarge(), null, 0.0f, 0.0f, 0L, 0L, 0L, 0L, Dp.m9424constructorimpl(0.0f), 0.0f, false, false, false, false, false, 0.0f, 0.0f, 0L, 0L, null, false, 0.0f, ComposableLambdaKt.rememberComposableLambda(-1993198195, true, new Function3() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda21
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return PartUkExpandableListViewKt.PartUkExpandableListView$lambda$8(z, zBooleanValue5, fM9438unboximpl5, stateCollectAsState3, partUkListViewModel, coroutineScope7, twoLayerCCCBottomSheetScaffoldStateRememberTwoLayerCCCBottomSheetScaffoldState3, lazyListStateRememberLazyListState5, lazyListStateRememberLazyListState6, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 906169344, 100663296, 24582, 384, 2129393873, 1);
                    composerStartRestartGroup = composerStartRestartGroup;
                    if (((Boolean) mutableState.getValue()).booleanValue()) {
                        composerStartRestartGroup.startReplaceGroup(-1063612243);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "160@6658L30,163@6841L152,162@6761L50,159@6614L389");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1489711934, "CC(remember):PartUkExpandableListView.kt#9igjgp");
                        objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue6 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda23
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return PartUkExpandableListViewKt.PartUkExpandableListView$lambda$9$0(mutableState);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        AndroidAlertDialog_androidKt.m2907AlertDialog6oU6zVQ((Function0) objRememberedValue6, ComposableLambdaKt.rememberComposableLambda(600415187, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda24
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return PartUkExpandableListViewKt.PartUkExpandableListView$lambda$10(mutableState, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), null, null, ComposableSingletons$PartUkExpandableListViewKt.INSTANCE.m11365getLambda$1914086096$androidApp(), ComposableLambdaKt.rememberComposableLambda(-1320597425, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda25
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return PartUkExpandableListViewKt.PartUkExpandableListView$lambda$11(vm, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), null, 0L, 0L, null, composerStartRestartGroup, 221238, 972);
                        composerStartRestartGroup = composerStartRestartGroup;
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-1063223038);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function4 = function15;
                    function5 = function16;
                } else {
                    coroutineScope2 = coroutineScope;
                }
                if (bottom != 0) {
                    z3 = true;
                }
                objRememberedValue4 = Boolean.valueOf(z3);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                final boolean zBooleanValue6 = ((Boolean) objRememberedValue4).booleanValue();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1489619432, "CC(remember):PartUkExpandableListView.kt#9igjgp");
                zChanged2 = composerStartRestartGroup.changed(bottom);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (!zChanged2) {
                    objRememberedValue5 = Dp.m9422boximpl(WindowInsetsKt.asPaddingValues(tappableElement, density).getBottom());
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                } else {
                    objRememberedValue5 = Dp.m9422boximpl(WindowInsetsKt.asPaddingValues(tappableElement, density).getBottom());
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                final float fM9438unboximpl6 = ((Dp) objRememberedValue5).m9438unboximpl();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final Function0 function17 = function2;
                final CoroutineScope coroutineScope8 = coroutineScope2;
                Function0<Unit> function18 = function6;
                vm = partUkListViewModel;
                TwoLayerCCCBottomSheetScaffoldKt.m10714TwoLayerCCCBottomSheetScaffold7bUmpc(null, coroutineScope8, twoLayerCCCBottomSheetScaffoldStateRememberTwoLayerCCCBottomSheetScaffoldState3, ComposableLambdaKt.rememberComposableLambda(-559905380, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PartUkExpandableListViewKt.PartUkExpandableListView$lambda$6(topAppBarScrollBehaviorExitUntilCollapsedScrollBehavior, z, function17, function6, onNext, partUkListViewModel, state3, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(858116270, true, new Function3() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda20
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return PartUkExpandableListViewKt.PartUkExpandableListView$lambda$7(partUkListViewModel, coroutineScope8, twoLayerCCCBottomSheetScaffoldStateRememberTwoLayerCCCBottomSheetScaffoldState3, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), null, null, false, false, MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, MaterialTheme.$stable).getLarge(), null, 0.0f, 0.0f, 0L, 0L, 0L, 0L, Dp.m9424constructorimpl(0.0f), 0.0f, false, false, false, false, false, 0.0f, 0.0f, 0L, 0L, null, false, 0.0f, ComposableLambdaKt.rememberComposableLambda(-1993198195, true, new Function3() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda21
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return PartUkExpandableListViewKt.PartUkExpandableListView$lambda$8(z, zBooleanValue6, fM9438unboximpl6, stateCollectAsState3, partUkListViewModel, coroutineScope8, twoLayerCCCBottomSheetScaffoldStateRememberTwoLayerCCCBottomSheetScaffoldState3, lazyListStateRememberLazyListState5, lazyListStateRememberLazyListState6, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 906169344, 100663296, 24582, 384, 2129393873, 1);
                composerStartRestartGroup = composerStartRestartGroup;
                if (((Boolean) mutableState.getValue()).booleanValue()) {
                    composerStartRestartGroup.startReplaceGroup(-1063612243);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "160@6658L30,163@6841L152,162@6761L50,159@6614L389");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1489711934, "CC(remember):PartUkExpandableListView.kt#9igjgp");
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda23
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return PartUkExpandableListViewKt.PartUkExpandableListView$lambda$9$0(mutableState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    AndroidAlertDialog_androidKt.m2907AlertDialog6oU6zVQ((Function0) objRememberedValue6, ComposableLambdaKt.rememberComposableLambda(600415187, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda24
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return PartUkExpandableListViewKt.PartUkExpandableListView$lambda$10(mutableState, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), null, null, ComposableSingletons$PartUkExpandableListViewKt.INSTANCE.m11365getLambda$1914086096$androidApp(), ComposableLambdaKt.rememberComposableLambda(-1320597425, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda25
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return PartUkExpandableListViewKt.PartUkExpandableListView$lambda$11(vm, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), null, 0L, 0L, null, composerStartRestartGroup, 221238, 972);
                    composerStartRestartGroup = composerStartRestartGroup;
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1063223038);
                    composerStartRestartGroup.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function4 = function17;
                function5 = function18;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda26
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PartUkExpandableListViewKt.PartUkExpandableListView$lambda$12(vm, z, function4, function5, onNext, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        function3 = function1;
        if ((i & 24576) == 0) {
            if (composerStartRestartGroup.changedInstance(onNext)) {
                i6 = 16384;
            } else {
                i6 = 8192;
            }
            i3 |= i6;
        }
        if ((i3 & 9363) != 9362) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (composerStartRestartGroup.shouldExecute(z2, i3 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
            function4 = function2;
            function5 = function3;
        } else {
            if (i7 != 0) {
                function2 = null;
            }
            if (i4 != 0) {
                function6 = null;
            } else {
                function6 = function3;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(493169600, i3, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListView (PartUkExpandableListView.kt:59)");
            }
            final State stateCollectAsState4 = SnapshotStateKt.collectAsState(vm.getPartUkGroupsFlow(), null, composerStartRestartGroup, 0, 1);
            topAppBarScrollBehaviorExitUntilCollapsedScrollBehavior = TopAppBarDefaults.INSTANCE.exitUntilCollapsedScrollBehavior(AppBarKt.rememberTopAppBarState(0.0f, 0.0f, 0.0f, composerStartRestartGroup, 0, 7), null, null, null, composerStartRestartGroup, TopAppBarDefaults.$stable << 12, 14);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1489598861, "CC(remember):PartUkExpandableListView.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda18
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(PartUkExpandableListViewKt.PartUkExpandableListView$lambda$1$0(topAppBarScrollBehaviorExitUntilCollapsedScrollBehavior));
                    }
                });
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final State state4 = (State) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final TwoLayerCCCBottomSheetScaffoldState twoLayerCCCBottomSheetScaffoldStateRememberTwoLayerCCCBottomSheetScaffoldState4 = TwoLayerCCCBottomSheetScaffoldKt.rememberTwoLayerCCCBottomSheetScaffoldState(null, null, composerStartRestartGroup, 0, 3);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            coroutineScope = (CoroutineScope) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final LazyListState lazyListStateRememberLazyListState7 = LazyListStateKt.rememberLazyListState(0, 0, composerStartRestartGroup, 0, 3);
            final LazyListState lazyListStateRememberLazyListState8 = LazyListStateKt.rememberLazyListState(0, 0, composerStartRestartGroup, 0, 3);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1489609731, "CC(remember):PartUkExpandableListView.kt#9igjgp");
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            z3 = false;
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            mutableState = (MutableState) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ProvidableCompositionLocal<Density> localDensity4 = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume4 = composerStartRestartGroup.consume(localDensity4);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            density = (Density) objConsume4;
            tappableElement = WindowInsets_androidKt.getTappableElement(WindowInsets.INSTANCE, composerStartRestartGroup, 6);
            bottom = tappableElement.getBottom(density);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1489616696, "CC(remember):PartUkExpandableListView.kt#9igjgp");
            zChanged = composerStartRestartGroup.changed(bottom);
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChanged) {
                coroutineScope2 = coroutineScope;
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                }
                final boolean zBooleanValue7 = ((Boolean) objRememberedValue4).booleanValue();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1489619432, "CC(remember):PartUkExpandableListView.kt#9igjgp");
                zChanged2 = composerStartRestartGroup.changed(bottom);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (!zChanged2) {
                    objRememberedValue5 = Dp.m9422boximpl(WindowInsetsKt.asPaddingValues(tappableElement, density).getBottom());
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                } else {
                    objRememberedValue5 = Dp.m9422boximpl(WindowInsetsKt.asPaddingValues(tappableElement, density).getBottom());
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                final float fM9438unboximpl7 = ((Dp) objRememberedValue5).m9438unboximpl();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final Function0 function19 = function2;
                final CoroutineScope coroutineScope9 = coroutineScope2;
                Function0<Unit> function110 = function6;
                vm = partUkListViewModel;
                TwoLayerCCCBottomSheetScaffoldKt.m10714TwoLayerCCCBottomSheetScaffold7bUmpc(null, coroutineScope9, twoLayerCCCBottomSheetScaffoldStateRememberTwoLayerCCCBottomSheetScaffoldState4, ComposableLambdaKt.rememberComposableLambda(-559905380, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PartUkExpandableListViewKt.PartUkExpandableListView$lambda$6(topAppBarScrollBehaviorExitUntilCollapsedScrollBehavior, z, function19, function6, onNext, partUkListViewModel, state4, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(858116270, true, new Function3() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda20
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return PartUkExpandableListViewKt.PartUkExpandableListView$lambda$7(partUkListViewModel, coroutineScope9, twoLayerCCCBottomSheetScaffoldStateRememberTwoLayerCCCBottomSheetScaffoldState4, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), null, null, false, false, MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, MaterialTheme.$stable).getLarge(), null, 0.0f, 0.0f, 0L, 0L, 0L, 0L, Dp.m9424constructorimpl(0.0f), 0.0f, false, false, false, false, false, 0.0f, 0.0f, 0L, 0L, null, false, 0.0f, ComposableLambdaKt.rememberComposableLambda(-1993198195, true, new Function3() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda21
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return PartUkExpandableListViewKt.PartUkExpandableListView$lambda$8(z, zBooleanValue7, fM9438unboximpl7, stateCollectAsState4, partUkListViewModel, coroutineScope9, twoLayerCCCBottomSheetScaffoldStateRememberTwoLayerCCCBottomSheetScaffoldState4, lazyListStateRememberLazyListState7, lazyListStateRememberLazyListState8, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 906169344, 100663296, 24582, 384, 2129393873, 1);
                composerStartRestartGroup = composerStartRestartGroup;
                if (((Boolean) mutableState.getValue()).booleanValue()) {
                    composerStartRestartGroup.startReplaceGroup(-1063612243);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "160@6658L30,163@6841L152,162@6761L50,159@6614L389");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1489711934, "CC(remember):PartUkExpandableListView.kt#9igjgp");
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda23
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return PartUkExpandableListViewKt.PartUkExpandableListView$lambda$9$0(mutableState);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    AndroidAlertDialog_androidKt.m2907AlertDialog6oU6zVQ((Function0) objRememberedValue6, ComposableLambdaKt.rememberComposableLambda(600415187, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda24
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return PartUkExpandableListViewKt.PartUkExpandableListView$lambda$10(mutableState, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), null, null, ComposableSingletons$PartUkExpandableListViewKt.INSTANCE.m11365getLambda$1914086096$androidApp(), ComposableLambdaKt.rememberComposableLambda(-1320597425, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda25
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return PartUkExpandableListViewKt.PartUkExpandableListView$lambda$11(vm, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), null, 0L, 0L, null, composerStartRestartGroup, 221238, 972);
                    composerStartRestartGroup = composerStartRestartGroup;
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1063223038);
                    composerStartRestartGroup.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function4 = function19;
                function5 = function110;
            } else {
                coroutineScope2 = coroutineScope;
            }
            if (bottom != 0) {
                z3 = true;
            }
            objRememberedValue4 = Boolean.valueOf(z3);
            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            final boolean zBooleanValue8 = ((Boolean) objRememberedValue4).booleanValue();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1489619432, "CC(remember):PartUkExpandableListView.kt#9igjgp");
            zChanged2 = composerStartRestartGroup.changed(bottom);
            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (!zChanged2) {
                objRememberedValue5 = Dp.m9422boximpl(WindowInsetsKt.asPaddingValues(tappableElement, density).getBottom());
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            } else {
                objRememberedValue5 = Dp.m9422boximpl(WindowInsetsKt.asPaddingValues(tappableElement, density).getBottom());
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            final float fM9438unboximpl8 = ((Dp) objRememberedValue5).m9438unboximpl();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Function0 function111 = function2;
            final CoroutineScope coroutineScope10 = coroutineScope2;
            Function0<Unit> function112 = function6;
            vm = partUkListViewModel;
            TwoLayerCCCBottomSheetScaffoldKt.m10714TwoLayerCCCBottomSheetScaffold7bUmpc(null, coroutineScope10, twoLayerCCCBottomSheetScaffoldStateRememberTwoLayerCCCBottomSheetScaffoldState4, ComposableLambdaKt.rememberComposableLambda(-559905380, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PartUkExpandableListViewKt.PartUkExpandableListView$lambda$6(topAppBarScrollBehaviorExitUntilCollapsedScrollBehavior, z, function111, function6, onNext, partUkListViewModel, state4, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(858116270, true, new Function3() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return PartUkExpandableListViewKt.PartUkExpandableListView$lambda$7(partUkListViewModel, coroutineScope10, twoLayerCCCBottomSheetScaffoldStateRememberTwoLayerCCCBottomSheetScaffoldState4, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), null, null, false, false, MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, MaterialTheme.$stable).getLarge(), null, 0.0f, 0.0f, 0L, 0L, 0L, 0L, Dp.m9424constructorimpl(0.0f), 0.0f, false, false, false, false, false, 0.0f, 0.0f, 0L, 0L, null, false, 0.0f, ComposableLambdaKt.rememberComposableLambda(-1993198195, true, new Function3() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda21
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return PartUkExpandableListViewKt.PartUkExpandableListView$lambda$8(z, zBooleanValue8, fM9438unboximpl8, stateCollectAsState4, partUkListViewModel, coroutineScope10, twoLayerCCCBottomSheetScaffoldStateRememberTwoLayerCCCBottomSheetScaffoldState4, lazyListStateRememberLazyListState7, lazyListStateRememberLazyListState8, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 906169344, 100663296, 24582, 384, 2129393873, 1);
            composerStartRestartGroup = composerStartRestartGroup;
            if (((Boolean) mutableState.getValue()).booleanValue()) {
                composerStartRestartGroup.startReplaceGroup(-1063612243);
                ComposerKt.sourceInformation(composerStartRestartGroup, "160@6658L30,163@6841L152,162@6761L50,159@6614L389");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1489711934, "CC(remember):PartUkExpandableListView.kt#9igjgp");
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda23
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PartUkExpandableListViewKt.PartUkExpandableListView$lambda$9$0(mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                AndroidAlertDialog_androidKt.m2907AlertDialog6oU6zVQ((Function0) objRememberedValue6, ComposableLambdaKt.rememberComposableLambda(600415187, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda24
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PartUkExpandableListViewKt.PartUkExpandableListView$lambda$10(mutableState, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), null, null, ComposableSingletons$PartUkExpandableListViewKt.INSTANCE.m11365getLambda$1914086096$androidApp(), ComposableLambdaKt.rememberComposableLambda(-1320597425, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda25
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PartUkExpandableListViewKt.PartUkExpandableListView$lambda$11(vm, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), null, 0L, 0L, null, composerStartRestartGroup, 221238, 972);
                composerStartRestartGroup = composerStartRestartGroup;
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-1063223038);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function4 = function111;
            function5 = function112;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda26
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PartUkExpandableListViewKt.PartUkExpandableListView$lambda$12(vm, z, function4, function5, onNext, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean PartUkExpandableListView$lambda$1$0(TopAppBarScrollBehavior topAppBarScrollBehavior) {
        return topAppBarScrollBehavior.getState().getCollapsedFraction() > 0.4f;
    }

    static final Unit PartUkExpandableListView$lambda$6(TopAppBarScrollBehavior topAppBarScrollBehavior, boolean z, Function0 function0, Function0 function1, Function0 function2, final PartUkListViewModel partUkListViewModel, State state, final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C91@4211L136,91@4084L263:PartUkExpandableListView.kt#hny0j5");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-559905380, i, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListView.<anonymous> (PartUkExpandableListView.kt:91)");
            }
            boolean zPartUkExpandableListView$lambda$2 = PartUkExpandableListView$lambda$2(state);
            boolean showDebugInfo = partUkListViewModel.getSettings().getShowDebugInfo();
            ComposerKt.sourceInformationMarkerStart(composer, -1198153916, "CC(remember):PartUkExpandableListView.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(partUkListViewModel);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PartUkExpandableListViewKt.PartUkExpandableListView$lambda$6$0$0(partUkListViewModel, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            PartsUkTopBar(topAppBarScrollBehavior, z, zPartUkExpandableListView$lambda$2, function0, function1, function2, showDebugInfo, (Function0) objRememberedValue, composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PartUkExpandableListView$lambda$6$0$0(PartUkListViewModel partUkListViewModel, MutableState mutableState) {
        if (partUkListViewModel.getSettings().getShowDebugInfo()) {
            mutableState.setValue(true);
        }
        return Unit.INSTANCE;
    }

    static final Unit PartUkExpandableListView$lambda$7(final PartUkListViewModel partUkListViewModel, final CoroutineScope coroutineScope, final TwoLayerCCCBottomSheetScaffoldState twoLayerCCCBottomSheetScaffoldState, ColumnScope TwoLayerCCCBottomSheetScaffold, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TwoLayerCCCBottomSheetScaffold, "$this$TwoLayerCCCBottomSheetScaffold");
        ComposerKt.sourceInformation(composer, "C98@4393L821:PartUkExpandableListView.kt#hny0j5");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(858116270, i, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListView.<anonymous> (PartUkExpandableListView.kt:98)");
            }
            Modifier modifierM1455backgroundbw27NRU$default = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ColorKt.getPrimaryBg(), null, 2, null);
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_4 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_4, centerHorizontally, composer, 54);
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
            ComposerKt.sourceInformationMarkerStart(composer, -725079110, "C107@4780L184,111@4998L184,105@4683L517:PartUkExpandableListView.kt#hny0j5");
            LaborHoursViewModel laborHoursViewModel = partUkListViewModel.getLaborHoursViewModel();
            ComposerKt.sourceInformationMarkerStart(composer, 1916275772, "CC(remember):PartUkExpandableListView.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(coroutineScope) | composer.changed(twoLayerCCCBottomSheetScaffoldState) | composer.changedInstance(partUkListViewModel);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PartUkExpandableListViewKt.PartUkExpandableListView$lambda$7$0$0$0(coroutineScope, twoLayerCCCBottomSheetScaffoldState, partUkListViewModel);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            Function0 function0 = (Function0) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1916282748, "CC(remember):PartUkExpandableListView.kt#9igjgp");
            boolean zChangedInstance2 = composer.changedInstance(coroutineScope) | composer.changed(twoLayerCCCBottomSheetScaffoldState) | composer.changedInstance(partUkListViewModel);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PartUkExpandableListViewKt.PartUkExpandableListView$lambda$7$0$1$0(coroutineScope, twoLayerCCCBottomSheetScaffoldState, partUkListViewModel);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LaborHoursPickerViewKt.LaborHoursPickerView(laborHoursViewModel, function0, (Function0) objRememberedValue2, composer, 0);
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
    public static final Unit PartUkExpandableListView$lambda$7$0$0$0(CoroutineScope coroutineScope, TwoLayerCCCBottomSheetScaffoldState twoLayerCCCBottomSheetScaffoldState, PartUkListViewModel partUkListViewModel) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new PartUkExpandableListViewKt$PartUkExpandableListView$2$1$1$1$1(twoLayerCCCBottomSheetScaffoldState, partUkListViewModel, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PartUkExpandableListView$lambda$7$0$1$0(CoroutineScope coroutineScope, TwoLayerCCCBottomSheetScaffoldState twoLayerCCCBottomSheetScaffoldState, PartUkListViewModel partUkListViewModel) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new PartUkExpandableListViewKt$PartUkExpandableListView$2$1$2$1$1(twoLayerCCCBottomSheetScaffoldState, partUkListViewModel, null), 3, null);
        return Unit.INSTANCE;
    }

    static final Unit PartUkExpandableListView$lambda$8(boolean z, boolean z2, float f, final State state, final PartUkListViewModel partUkListViewModel, final CoroutineScope coroutineScope, final TwoLayerCCCBottomSheetScaffoldState twoLayerCCCBottomSheetScaffoldState, final LazyListState lazyListState, final LazyListState lazyListState2, PaddingValues padding, Composer composer, int i) {
        int i2;
        float fM9424constructorimpl;
        Intrinsics.checkNotNullParameter(padding, "padding");
        ComposerKt.sourceInformation(composer, "CN(padding):PartUkExpandableListView.kt#hny0j5");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(padding) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1993198195, i2, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListView.<anonymous> (PartUkExpandableListView.kt:124)");
            }
            if (z) {
                composer.startReplaceGroup(-1444515775);
                ComposerKt.sourceInformation(composer, "125@5467L28");
                FullScreenLoadingCloudViewKt.FullScreenLoadingCloudView(composer, 0);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1444419396);
                ComposerKt.sourceInformation(composer, "134@5811L747,128@5533L1025");
                Modifier modifierPadding = PaddingKt.padding(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null), padding);
                if (z2) {
                    fM9424constructorimpl = Dp.m9424constructorimpl(f);
                } else {
                    fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                }
                Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(modifierPadding, 0.0f, 0.0f, 0.0f, fM9424constructorimpl, 7, null);
                ComposerKt.sourceInformationMarkerStart(composer, 91962200, "CC(remember):PartUkExpandableListView.kt#9igjgp");
                boolean zChanged = composer.changed(state) | composer.changedInstance(partUkListViewModel) | composer.changedInstance(coroutineScope) | composer.changed(twoLayerCCCBottomSheetScaffoldState) | composer.changed(lazyListState) | composer.changed(lazyListState2);
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    Function1 function1 = new Function1() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return PartUkExpandableListViewKt.PartUkExpandableListView$lambda$8$0$0(state, partUkListViewModel, coroutineScope, twoLayerCCCBottomSheetScaffoldState, lazyListState, lazyListState2, (LazyListScope) obj);
                        }
                    };
                    composer.updateRememberedValue(function1);
                    objRememberedValue = function1;
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                LazyDslKt.LazyColumn(modifierM2048paddingqDBjuR0$default, null, null, false, null, null, null, false, null, (Function1) objRememberedValue, composer, 0, TypedValues.PositionType.TYPE_POSITION_TYPE);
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
    public static final Unit PartUkExpandableListView$lambda$8$0$0(State state, final PartUkListViewModel partUkListViewModel, final CoroutineScope coroutineScope, final TwoLayerCCCBottomSheetScaffoldState twoLayerCCCBottomSheetScaffoldState, final LazyListState lazyListState, final LazyListState lazyListState2, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        final List<PartUkGroupViewModel> listPartUkExpandableListView$lambda$0 = PartUkExpandableListView$lambda$0(state);
        final PartUkExpandableListViewKt$PartUkExpandableListView$lambda$8$0$0$$inlined$items$default$1 partUkExpandableListViewKt$PartUkExpandableListView$lambda$8$0$0$$inlined$items$default$1 = new Function1() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$PartUkExpandableListView$lambda$8$0$0$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(PartUkGroupViewModel partUkGroupViewModel) {
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((PartUkGroupViewModel) obj);
            }
        };
        LazyColumn.items(listPartUkExpandableListView$lambda$0.size(), null, new Function1<Integer, Object>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$PartUkExpandableListView$lambda$8$0$0$$inlined$items$default$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return partUkExpandableListViewKt$PartUkExpandableListView$lambda$8$0$0$$inlined$items$default$1.invoke(listPartUkExpandableListView$lambda$0.get(i));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$PartUkExpandableListView$lambda$8$0$0$$inlined$items$default$4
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
                final PartUkGroupViewModel partUkGroupViewModel = (PartUkGroupViewModel) listPartUkExpandableListView$lambda$0.get(i);
                composer.startReplaceGroup(-528388273);
                ComposerKt.sourceInformation(composer, "CN(card)*136@5915L16,140@6054L34,142@6161L365,138@5953L573:PartUkExpandableListView.kt#hny0j5");
                final State stateCollectAsState = SnapshotStateKt.collectAsState(partUkGroupViewModel.getGroupExpandedFlow(), null, composer, 0, 1);
                PartUkGroupViewModel partUkGroupViewModel2 = partUkGroupViewModel;
                ComposerKt.sourceInformationMarkerStart(composer, -986870904, "CC(remember):PartUkExpandableListView.kt#9igjgp");
                boolean zChangedInstance = composer.changedInstance(partUkListViewModel) | composer.changedInstance(partUkGroupViewModel);
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    final PartUkListViewModel partUkListViewModel2 = partUkListViewModel;
                    objRememberedValue = (Function0) new Function0<Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$PartUkExpandableListView$3$1$1$1$1$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            partUkListViewModel2.onCardArrowClicked(partUkGroupViewModel.getId());
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                boolean zPartUkExpandableListView$lambda$8$0$0$0$0 = PartUkExpandableListViewKt.PartUkExpandableListView$lambda$8$0$0$0$0(stateCollectAsState);
                final CoroutineScope coroutineScope2 = coroutineScope;
                final TwoLayerCCCBottomSheetScaffoldState twoLayerCCCBottomSheetScaffoldState2 = twoLayerCCCBottomSheetScaffoldState;
                final LazyListState lazyListState3 = lazyListState;
                final LazyListState lazyListState4 = lazyListState2;
                final PartUkListViewModel partUkListViewModel3 = partUkListViewModel;
                PartUkExpandableListCardViewKt.m11369PartUkExpandableListCard7vTi2eA(partUkGroupViewModel2, (Function0) objRememberedValue, zPartUkExpandableListView$lambda$8$0$0$0$0, 0L, 0L, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, ComposableLambdaKt.rememberComposableLambda(656391382, true, new Function2<Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$PartUkExpandableListView$3$1$1$1$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i4) {
                        ComposerKt.sourceInformation(composer2, "C143@6187L317:PartUkExpandableListView.kt#hny0j5");
                        if (!composer2.shouldExecute((i4 & 3) != 2, i4 & 1)) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(656391382, i4, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListView.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PartUkExpandableListView.kt:143)");
                        }
                        PartUkExpandableListViewKt.PartUkCellContent(coroutineScope2, twoLayerCCCBottomSheetScaffoldState2, lazyListState3, lazyListState4, partUkListViewModel3, partUkGroupViewModel, PartUkExpandableListViewKt.PartUkExpandableListView$lambda$8$0$0$0$0(stateCollectAsState), composer2, 0, 0);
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
    public static final Unit PartUkExpandableListView$lambda$9$0(MutableState mutableState) {
        mutableState.setValue(false);
        return Unit.INSTANCE;
    }

    static final Unit PartUkExpandableListView$lambda$11(PartUkListViewModel partUkListViewModel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C162@6763L46:PartUkExpandableListView.kt#hny0j5");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1320597425, i, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListView.<anonymous> (PartUkExpandableListView.kt:162)");
            }
            TextKt.m3238Text4IGK_g(partUkListViewModel.getSettings().getDebugDisplayText(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit PartUkExpandableListView$lambda$10(final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C165@6897L30,164@6859L120:PartUkExpandableListView.kt#hny0j5");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(600415187, i, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListView.<anonymous> (PartUkExpandableListView.kt:164)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 1473378865, "CC(remember):PartUkExpandableListView.kt#9igjgp");
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PartUkExpandableListViewKt.PartUkExpandableListView$lambda$10$0$0(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.Button((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$PartUkExpandableListViewKt.INSTANCE.getLambda$2074516963$androidApp(), composer, 805306374, TypedValues.PositionType.TYPE_POSITION_TYPE);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PartUkExpandableListView$lambda$10$0$0(MutableState mutableState) {
        mutableState.setValue(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:100:0x0128  */
    /* JADX WARN: Code duplicated, block: B:103:0x012f  */
    /* JADX WARN: Code duplicated, block: B:105:0x0137  */
    /* JADX WARN: Code duplicated, block: B:107:0x015f  */
    /* JADX WARN: Code duplicated, block: B:109:0x0176  */
    /* JADX WARN: Code duplicated, block: B:110:0x0178  */
    /* JADX WARN: Code duplicated, block: B:113:0x017f  */
    /* JADX WARN: Code duplicated, block: B:115:0x0187  */
    /* JADX WARN: Code duplicated, block: B:119:0x0219  */
    /* JADX WARN: Code duplicated, block: B:121:0x021f  */
    /* JADX WARN: Code duplicated, block: B:124:0x022f  */
    /* JADX WARN: Code duplicated, block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x006a  */
    /* JADX WARN: Code duplicated, block: B:38:0x006d  */
    /* JADX WARN: Code duplicated, block: B:40:0x0071  */
    /* JADX WARN: Code duplicated, block: B:42:0x0079  */
    /* JADX WARN: Code duplicated, block: B:43:0x007c  */
    /* JADX WARN: Code duplicated, block: B:48:0x0087  */
    /* JADX WARN: Code duplicated, block: B:50:0x008d  */
    /* JADX WARN: Code duplicated, block: B:51:0x0090  */
    /* JADX WARN: Code duplicated, block: B:55:0x0099  */
    /* JADX WARN: Code duplicated, block: B:56:0x009e  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:60:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:66:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:71:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:75:0x00da  */
    /* JADX WARN: Code duplicated, block: B:76:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:94:0x0100  */
    /* JADX WARN: Code duplicated, block: B:97:0x010d  */
    /* JADX WARN: Code duplicated, block: B:99:0x0126  */
    /* JADX WARN: Instruction removed from duplicated block: B:79:0x00e5, please report this as an issue */
    public static final void PartsUkTopBar(final TopAppBarScrollBehavior topAppBarScrollBehavior, final boolean z, final boolean z2, Function0<Unit> function0, Function0<Unit> function1, final Function0<Unit> function2, boolean z3, Function0<Unit> function3, Composer composer, final int i, final int i2) {
        int i3;
        Function0<Unit> function4;
        int i4;
        Function0<Unit> function5;
        int i5;
        int i6;
        boolean z4;
        int i7;
        int i8;
        int i9;
        boolean z5;
        Composer composer2;
        final boolean z6;
        final Function0<Unit> function6;
        final Function0<Unit> function7;
        final Function0<Unit> function8;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        final Function0<Unit> function9;
        final boolean z7;
        final Function0<Unit> function10;
        boolean z8;
        Object objRememberedValue;
        boolean z9;
        Object objRememberedValue2;
        int i10;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1970001445);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(PartsUkTopBar)N(scrollBehavior,shouldShowCloud,isCollapsed,onBack,onLoadingQuestionsBack,onNext,showSettings,onSettings):PartUkExpandableListView.kt#hny0j5");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(topAppBarScrollBehavior) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(z2) ? 256 : 128;
        }
        int i11 = i2 & 8;
        if (i11 == 0) {
            if ((i & 3072) == 0) {
                function4 = function0;
                i3 |= composerStartRestartGroup.changedInstance(function4) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    function5 = function1;
                    if (composerStartRestartGroup.changedInstance(function5)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                    i3 |= i5;
                }
                if ((196608 & i) == 0) {
                    if (composerStartRestartGroup.changedInstance(function2)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i3 |= i10;
                }
                i6 = i2 & 64;
                if (i6 != 0) {
                    i3 |= 1572864;
                    z4 = z3;
                } else {
                    z4 = z3;
                    if ((i & 1572864) == 0) {
                        if (composerStartRestartGroup.changed(z4)) {
                            i7 = 1048576;
                        } else {
                            i7 = 524288;
                        }
                        i3 |= i7;
                    }
                }
                i8 = i2 & 128;
                if (i8 != 0) {
                    i3 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changedInstance(function3)) {
                        i9 = 8388608;
                    } else {
                        i9 = 4194304;
                    }
                    i3 |= i9;
                }
                if ((i3 & 4793491) != 4793490) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z5, i3 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    z6 = z4;
                    function6 = function4;
                    function7 = function5;
                    function8 = function3;
                } else {
                    if (i11 != 0) {
                        function9 = null;
                    } else {
                        function9 = function4;
                    }
                    if (i4 != 0) {
                        function7 = null;
                    } else {
                        function7 = function5;
                    }
                    if (i6 != 0) {
                        z7 = false;
                    } else {
                        z7 = z4;
                    }
                    function10 = i8 == 0 ? function3 : null;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1970001445, i3, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartsUkTopBar (PartUkExpandableListView.kt:184)");
                    }
                    if (z) {
                        composerStartRestartGroup.startReplaceGroup(-1879584462);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "186@7424L36,186@7412L48,187@7469L76");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 909200159, "CC(remember):PartUkExpandableListView.kt#9igjgp");
                        if ((57344 & i3) == 16384) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!z9 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return PartUkExpandableListViewKt.PartsUkTopBar$lambda$0$0(function7);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        BackHandlerKt.BackHandler(false, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 1);
                        int i12 = i3 >> 9;
                        DisambiguationViewKt.DisambiguationTopBar(false, function7, function2, composerStartRestartGroup, (i12 & 112) | 6 | (i12 & 896), 0);
                        composerStartRestartGroup.endReplaceGroup();
                        composer2 = composerStartRestartGroup;
                        z6 = z7;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-1879362874);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "189@7579L20,189@7567L32,191@7644L455,204@8130L796,223@8950L726,244@9699L134,190@7608L2280");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 909205103, "CC(remember):PartUkExpandableListView.kt#9igjgp");
                        if ((i3 & 7168) == 2048) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z8 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda6
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return PartUkExpandableListViewKt.PartsUkTopBar$lambda$1$0(function9);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        BackHandlerKt.BackHandler(false, (Function0) objRememberedValue, composerStartRestartGroup, 0, 1);
                        z6 = z7;
                        AppBarKt.m3311LargeTopAppBaroKE7A98(ComposableLambdaKt.rememberComposableLambda(131120990, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return PartUkExpandableListViewKt.PartsUkTopBar$lambda$2(z2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(1666517660, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return PartUkExpandableListViewKt.PartsUkTopBar$lambda$3(function9, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(2131461523, true, new Function3() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return PartUkExpandableListViewKt.PartsUkTopBar$lambda$4(z7, function10, function2, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerStartRestartGroup, 54), 0.0f, 0.0f, null, TopAppBarDefaults.INSTANCE.m4510largeTopAppBarColorszjMxDiM(Color.INSTANCE.m6624getWhite0d7_KjU(), Color.INSTANCE.m6624getWhite0d7_KjU(), 0L, 0L, 0L, composerStartRestartGroup, (TopAppBarDefaults.$stable << 15) | 54, 28), topAppBarScrollBehavior, composerStartRestartGroup, ((i3 << 24) & 234881024) | 3462, 114);
                        composer2 = composerStartRestartGroup;
                        composer2.endReplaceGroup();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function8 = function10;
                    function6 = function9;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return PartUkExpandableListViewKt.PartsUkTopBar$lambda$5(topAppBarScrollBehavior, z, z2, function6, function7, function2, z6, function8, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            function5 = function1;
            if ((196608 & i) == 0) {
                if (composerStartRestartGroup.changedInstance(function2)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i3 |= i10;
            }
            i6 = i2 & 64;
            if (i6 != 0) {
                i3 |= 1572864;
                z4 = z3;
            } else {
                z4 = z3;
                if ((i & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(z4)) {
                        i7 = 1048576;
                    } else {
                        i7 = 524288;
                    }
                    i3 |= i7;
                }
            }
            i8 = i2 & 128;
            if (i8 != 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (composerStartRestartGroup.changedInstance(function3)) {
                    i9 = 8388608;
                } else {
                    i9 = 4194304;
                }
                i3 |= i9;
            }
            if ((i3 & 4793491) != 4793490) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z5, i3 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                z6 = z4;
                function6 = function4;
                function7 = function5;
                function8 = function3;
            } else {
                if (i11 != 0) {
                    function9 = null;
                } else {
                    function9 = function4;
                }
                if (i4 != 0) {
                    function7 = null;
                } else {
                    function7 = function5;
                }
                if (i6 != 0) {
                    z7 = false;
                } else {
                    z7 = z4;
                }
                if (i8 == 0) {
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1970001445, i3, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartsUkTopBar (PartUkExpandableListView.kt:184)");
                }
                if (z) {
                    composerStartRestartGroup.startReplaceGroup(-1879584462);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "186@7424L36,186@7412L48,187@7469L76");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 909200159, "CC(remember):PartUkExpandableListView.kt#9igjgp");
                    if ((57344 & i3) == 16384) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!z9) {
                        objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return PartUkExpandableListViewKt.PartsUkTopBar$lambda$0$0(function7);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return PartUkExpandableListViewKt.PartsUkTopBar$lambda$0$0(function7);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    BackHandlerKt.BackHandler(false, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 1);
                    int i13 = i3 >> 9;
                    DisambiguationViewKt.DisambiguationTopBar(false, function7, function2, composerStartRestartGroup, (i13 & 112) | 6 | (i13 & 896), 0);
                    composerStartRestartGroup.endReplaceGroup();
                    composer2 = composerStartRestartGroup;
                    z6 = z7;
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1879362874);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "189@7579L20,189@7567L32,191@7644L455,204@8130L796,223@8950L726,244@9699L134,190@7608L2280");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 909205103, "CC(remember):PartUkExpandableListView.kt#9igjgp");
                    if ((i3 & 7168) == 2048) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z8) {
                        objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return PartUkExpandableListViewKt.PartsUkTopBar$lambda$1$0(function9);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return PartUkExpandableListViewKt.PartsUkTopBar$lambda$1$0(function9);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    BackHandlerKt.BackHandler(false, (Function0) objRememberedValue, composerStartRestartGroup, 0, 1);
                    z6 = z7;
                    AppBarKt.m3311LargeTopAppBaroKE7A98(ComposableLambdaKt.rememberComposableLambda(131120990, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return PartUkExpandableListViewKt.PartsUkTopBar$lambda$2(z2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(1666517660, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return PartUkExpandableListViewKt.PartsUkTopBar$lambda$3(function9, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(2131461523, true, new Function3() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return PartUkExpandableListViewKt.PartsUkTopBar$lambda$4(z7, function10, function2, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54), 0.0f, 0.0f, null, TopAppBarDefaults.INSTANCE.m4510largeTopAppBarColorszjMxDiM(Color.INSTANCE.m6624getWhite0d7_KjU(), Color.INSTANCE.m6624getWhite0d7_KjU(), 0L, 0L, 0L, composerStartRestartGroup, (TopAppBarDefaults.$stable << 15) | 54, 28), topAppBarScrollBehavior, composerStartRestartGroup, ((i3 << 24) & 234881024) | 3462, 114);
                    composer2 = composerStartRestartGroup;
                    composer2.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function8 = function10;
                function6 = function9;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PartUkExpandableListViewKt.PartsUkTopBar$lambda$5(topAppBarScrollBehavior, z, z2, function6, function7, function2, z6, function8, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        function4 = function0;
        i4 = i2 & 16;
        if (i4 != 0) {
            if ((i & 24576) == 0) {
                function5 = function1;
                if (composerStartRestartGroup.changedInstance(function5)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            if ((196608 & i) == 0) {
                if (composerStartRestartGroup.changedInstance(function2)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i3 |= i10;
            }
            i6 = i2 & 64;
            if (i6 != 0) {
                i3 |= 1572864;
                z4 = z3;
            } else {
                z4 = z3;
                if ((i & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(z4)) {
                        i7 = 1048576;
                    } else {
                        i7 = 524288;
                    }
                    i3 |= i7;
                }
            }
            i8 = i2 & 128;
            if (i8 != 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (composerStartRestartGroup.changedInstance(function3)) {
                    i9 = 8388608;
                } else {
                    i9 = 4194304;
                }
                i3 |= i9;
            }
            if ((i3 & 4793491) != 4793490) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z5, i3 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                z6 = z4;
                function6 = function4;
                function7 = function5;
                function8 = function3;
            } else {
                if (i11 != 0) {
                    function9 = null;
                } else {
                    function9 = function4;
                }
                if (i4 != 0) {
                    function7 = null;
                } else {
                    function7 = function5;
                }
                if (i6 != 0) {
                    z7 = false;
                } else {
                    z7 = z4;
                }
                if (i8 == 0) {
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1970001445, i3, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartsUkTopBar (PartUkExpandableListView.kt:184)");
                }
                if (z) {
                    composerStartRestartGroup.startReplaceGroup(-1879584462);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "186@7424L36,186@7412L48,187@7469L76");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 909200159, "CC(remember):PartUkExpandableListView.kt#9igjgp");
                    if ((57344 & i3) == 16384) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!z9) {
                        objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return PartUkExpandableListViewKt.PartsUkTopBar$lambda$0$0(function7);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return PartUkExpandableListViewKt.PartsUkTopBar$lambda$0$0(function7);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    BackHandlerKt.BackHandler(false, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 1);
                    int i14 = i3 >> 9;
                    DisambiguationViewKt.DisambiguationTopBar(false, function7, function2, composerStartRestartGroup, (i14 & 112) | 6 | (i14 & 896), 0);
                    composerStartRestartGroup.endReplaceGroup();
                    composer2 = composerStartRestartGroup;
                    z6 = z7;
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1879362874);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "189@7579L20,189@7567L32,191@7644L455,204@8130L796,223@8950L726,244@9699L134,190@7608L2280");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 909205103, "CC(remember):PartUkExpandableListView.kt#9igjgp");
                    if ((i3 & 7168) == 2048) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z8) {
                        objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return PartUkExpandableListViewKt.PartsUkTopBar$lambda$1$0(function9);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return PartUkExpandableListViewKt.PartsUkTopBar$lambda$1$0(function9);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    BackHandlerKt.BackHandler(false, (Function0) objRememberedValue, composerStartRestartGroup, 0, 1);
                    z6 = z7;
                    AppBarKt.m3311LargeTopAppBaroKE7A98(ComposableLambdaKt.rememberComposableLambda(131120990, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return PartUkExpandableListViewKt.PartsUkTopBar$lambda$2(z2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(1666517660, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return PartUkExpandableListViewKt.PartsUkTopBar$lambda$3(function9, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(2131461523, true, new Function3() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return PartUkExpandableListViewKt.PartsUkTopBar$lambda$4(z7, function10, function2, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54), 0.0f, 0.0f, null, TopAppBarDefaults.INSTANCE.m4510largeTopAppBarColorszjMxDiM(Color.INSTANCE.m6624getWhite0d7_KjU(), Color.INSTANCE.m6624getWhite0d7_KjU(), 0L, 0L, 0L, composerStartRestartGroup, (TopAppBarDefaults.$stable << 15) | 54, 28), topAppBarScrollBehavior, composerStartRestartGroup, ((i3 << 24) & 234881024) | 3462, 114);
                    composer2 = composerStartRestartGroup;
                    composer2.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function8 = function10;
                function6 = function9;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PartUkExpandableListViewKt.PartsUkTopBar$lambda$5(topAppBarScrollBehavior, z, z2, function6, function7, function2, z6, function8, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        function5 = function1;
        if ((196608 & i) == 0) {
            if (composerStartRestartGroup.changedInstance(function2)) {
                i10 = 131072;
            } else {
                i10 = 65536;
            }
            i3 |= i10;
        }
        i6 = i2 & 64;
        if (i6 != 0) {
            i3 |= 1572864;
            z4 = z3;
        } else {
            z4 = z3;
            if ((i & 1572864) == 0) {
                if (composerStartRestartGroup.changed(z4)) {
                    i7 = 1048576;
                } else {
                    i7 = 524288;
                }
                i3 |= i7;
            }
        }
        i8 = i2 & 128;
        if (i8 != 0) {
            i3 |= 12582912;
        } else if ((i & 12582912) == 0) {
            if (composerStartRestartGroup.changedInstance(function3)) {
                i9 = 8388608;
            } else {
                i9 = 4194304;
            }
            i3 |= i9;
        }
        if ((i3 & 4793491) != 4793490) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (composerStartRestartGroup.shouldExecute(z5, i3 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            z6 = z4;
            function6 = function4;
            function7 = function5;
            function8 = function3;
        } else {
            if (i11 != 0) {
                function9 = null;
            } else {
                function9 = function4;
            }
            if (i4 != 0) {
                function7 = null;
            } else {
                function7 = function5;
            }
            if (i6 != 0) {
                z7 = false;
            } else {
                z7 = z4;
            }
            if (i8 == 0) {
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1970001445, i3, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartsUkTopBar (PartUkExpandableListView.kt:184)");
            }
            if (z) {
                composerStartRestartGroup.startReplaceGroup(-1879584462);
                ComposerKt.sourceInformation(composerStartRestartGroup, "186@7424L36,186@7412L48,187@7469L76");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 909200159, "CC(remember):PartUkExpandableListView.kt#9igjgp");
                if ((57344 & i3) == 16384) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!z9) {
                    objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PartUkExpandableListViewKt.PartsUkTopBar$lambda$0$0(function7);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PartUkExpandableListViewKt.PartsUkTopBar$lambda$0$0(function7);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                BackHandlerKt.BackHandler(false, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 1);
                int i15 = i3 >> 9;
                DisambiguationViewKt.DisambiguationTopBar(false, function7, function2, composerStartRestartGroup, (i15 & 112) | 6 | (i15 & 896), 0);
                composerStartRestartGroup.endReplaceGroup();
                composer2 = composerStartRestartGroup;
                z6 = z7;
            } else {
                composerStartRestartGroup.startReplaceGroup(-1879362874);
                ComposerKt.sourceInformation(composerStartRestartGroup, "189@7579L20,189@7567L32,191@7644L455,204@8130L796,223@8950L726,244@9699L134,190@7608L2280");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 909205103, "CC(remember):PartUkExpandableListView.kt#9igjgp");
                if ((i3 & 7168) == 2048) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z8) {
                    objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PartUkExpandableListViewKt.PartsUkTopBar$lambda$1$0(function9);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PartUkExpandableListViewKt.PartsUkTopBar$lambda$1$0(function9);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                BackHandlerKt.BackHandler(false, (Function0) objRememberedValue, composerStartRestartGroup, 0, 1);
                z6 = z7;
                AppBarKt.m3311LargeTopAppBaroKE7A98(ComposableLambdaKt.rememberComposableLambda(131120990, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PartUkExpandableListViewKt.PartsUkTopBar$lambda$2(z2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(1666517660, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PartUkExpandableListViewKt.PartsUkTopBar$lambda$3(function9, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(2131461523, true, new Function3() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return PartUkExpandableListViewKt.PartsUkTopBar$lambda$4(z7, function10, function2, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), 0.0f, 0.0f, null, TopAppBarDefaults.INSTANCE.m4510largeTopAppBarColorszjMxDiM(Color.INSTANCE.m6624getWhite0d7_KjU(), Color.INSTANCE.m6624getWhite0d7_KjU(), 0L, 0L, 0L, composerStartRestartGroup, (TopAppBarDefaults.$stable << 15) | 54, 28), topAppBarScrollBehavior, composerStartRestartGroup, ((i3 << 24) & 234881024) | 3462, 114);
                composer2 = composerStartRestartGroup;
                composer2.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function8 = function10;
            function6 = function9;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PartUkExpandableListViewKt.PartsUkTopBar$lambda$5(topAppBarScrollBehavior, z, z2, function6, function7, function2, z6, function8, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PartsUkTopBar$lambda$0$0(Function0 function0) {
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PartsUkTopBar$lambda$1$0(Function0 function0) {
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    static final Unit PartsUkTopBar$lambda$2(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C:PartUkExpandableListView.kt#hny0j5");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(131120990, i, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartsUkTopBar.<anonymous> (PartUkExpandableListView.kt:192)");
            }
            if (!z) {
                composer.startReplaceGroup(2100209879);
                ComposerKt.sourceInformation(composer, "193@7702L365");
                TextKt.m3238Text4IGK_g("Select Parts", PaddingKt.m2048paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, Dp.m9424constructorimpl(16.0f), Dp.m9424constructorimpl(40.0f), 3, null), ColorKt.getMidGrey(), TextUnitKt.getSp(30), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m9270boximpl(TextAlign.INSTANCE.m9277getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3462, 0, 130544);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(2100578500);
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

    static final Unit PartsUkTopBar$lambda$3(final Function0 function0, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C209@8395L20,205@8148L764:PartUkExpandableListView.kt#hny0j5");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1666517660, i, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartsUkTopBar.<anonymous> (PartUkExpandableListView.kt:205)");
            }
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_4 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(5.0f));
            Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m9424constructorimpl(16.0f), 0.0f, 0.0f, 0.0f, 14, null);
            ComposerKt.sourceInformationMarkerStart(composer, -499321648, "CC(remember):PartUkExpandableListView.kt#9igjgp");
            boolean zChanged = composer.changed(function0);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PartUkExpandableListViewKt.PartsUkTopBar$lambda$3$0$0(function0);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier modifierM1490clickableoSLSa3U$default = ClickableKt.m1490clickableoSLSa3U$default(modifierM2048paddingqDBjuR0$default, false, null, null, null, (Function0) objRememberedValue, 15, null);
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_4, centerVertically, composer, 54);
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
            ComposerKt.sourceInformationMarkerStart(composer, -358378588, "C214@8657L46,210@8439L286,217@8747L147:PartUkExpandableListView.kt#hny0j5");
            ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.ic_chevron_left, composer, 0), "", SizeKt.m2092sizeVpY3zN4(Modifier.INSTANCE, Dp.m9424constructorimpl(9.0f), Dp.m9424constructorimpl(16.0f)), (Alignment) null, (ContentScale) null, 0.0f, ColorFilter.Companion.m6628tintxETnrds$default(ColorFilter.INSTANCE, ColorKt.getMidGrey(), 0, 2, null), composer, Painter.$stable | 1573296, 56);
            TextKt.m3238Text4IGK_g("BACK", (Modifier) null, ColorKt.getPrimaryBlue(), 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 196998, 0, 131034);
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
    public static final Unit PartsUkTopBar$lambda$3$0$0(Function0 function0) {
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    static final Unit PartsUkTopBar$lambda$4(boolean z, final Function0 function0, final Function0 function1, RowScope LargeTopAppBar, Composer composer, int i) {
        String str;
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(LargeTopAppBar, "$this$LargeTopAppBar");
        ComposerKt.sourceInformation(composer2, "C241@9632L12,235@9375L287:PartUkExpandableListView.kt#hny0j5");
        if (!composer2.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2131461523, i, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartsUkTopBar.<anonymous> (PartUkExpandableListView.kt:224)");
            }
            if (!z) {
                str = "CC(remember):PartUkExpandableListView.kt#9igjgp";
                composer2.startReplaceGroup(1574131375);
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(1573795428);
                ComposerKt.sourceInformation(composer2, "231@9293L24,225@9008L331");
                long primaryBlue = ColorKt.getPrimaryBlue();
                FontWeight semiBold = FontWeight.INSTANCE.getSemiBold();
                Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, Dp.m9424constructorimpl(16.0f), 0.0f, 11, null);
                ComposerKt.sourceInformationMarkerStart(composer2, -364865589, "CC(remember):PartUkExpandableListView.kt#9igjgp");
                boolean zChanged = composer2.changed(function0);
                Object objRememberedValue = composer2.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PartUkExpandableListViewKt.PartsUkTopBar$lambda$4$0$0(function0);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                str = "CC(remember):PartUkExpandableListView.kt#9igjgp";
                TextKt.m3238Text4IGK_g("SETTINGS", ClickableKt.m1490clickableoSLSa3U$default(modifierM2048paddingqDBjuR0$default, false, null, null, null, (Function0) objRememberedValue, 15, null), primaryBlue, 0L, (FontStyle) null, semiBold, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 196998, 0, 131032);
                composer2 = composer;
                composer2.endReplaceGroup();
            }
            long primaryBlue2 = ColorKt.getPrimaryBlue();
            FontWeight semiBold2 = FontWeight.INSTANCE.getSemiBold();
            Modifier modifierM2048paddingqDBjuR0$default2 = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, Dp.m9424constructorimpl(16.0f), 0.0f, 11, null);
            ComposerKt.sourceInformationMarkerStart(composer2, -364854753, str);
            boolean zChanged2 = composer2.changed(function1);
            Object objRememberedValue2 = composer2.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PartUkExpandableListViewKt.PartsUkTopBar$lambda$4$1$0(function1);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            TextKt.m3238Text4IGK_g("NEXT", ClickableKt.m1490clickableoSLSa3U$default(modifierM2048paddingqDBjuR0$default2, false, null, null, null, (Function0) objRememberedValue2, 15, null), primaryBlue2, 0L, (FontStyle) null, semiBold2, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 196998, 0, 131032);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PartsUkTopBar$lambda$4$0$0(Function0 function0) {
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PartsUkTopBar$lambda$4$1$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:66:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:72:0x013b  */
    /* JADX WARN: Code duplicated, block: B:75:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:77:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:80:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:82:? A[RETURN, SYNTHETIC] */
    public static final void PartUkCellContent(final CoroutineScope scope, final TwoLayerCCCBottomSheetScaffoldState scaffoldState, final LazyListState hourLazyState, final LazyListState minuteLazyState, final PartUkListViewModel listVM, final PartUkGroupViewModel groupVM, boolean z, Composer composer, final int i, final int i2) {
        int i3;
        boolean z2;
        boolean z3;
        final boolean z4;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Object objRememberedValue;
        Object objRememberedValue2;
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(scaffoldState, "scaffoldState");
        Intrinsics.checkNotNullParameter(hourLazyState, "hourLazyState");
        Intrinsics.checkNotNullParameter(minuteLazyState, "minuteLazyState");
        Intrinsics.checkNotNullParameter(listVM, "listVM");
        Intrinsics.checkNotNullParameter(groupVM, "groupVM");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1661213823);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(PartUkCellContent)N(scope,scaffoldState,hourLazyState,minuteLazyState,listVM,groupVM,visible)265@10252L275,274@10553L246,287@10921L10346,283@10805L10462:PartUkExpandableListView.kt#hny0j5");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(scope) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(scaffoldState) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(hourLazyState) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changed(minuteLazyState) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(listVM) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(groupVM) ? 131072 : 65536;
        }
        int i4 = i2 & 64;
        if (i4 == 0) {
            if ((1572864 & i) == 0) {
                z2 = z;
                i3 |= composerStartRestartGroup.changed(z2) ? 1048576 : 524288;
            }
            if ((599187 & i3) != 599186) {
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
                    ComposerKt.traceEventStart(-1661213823, i3, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkCellContent (PartUkExpandableListView.kt:264)");
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1301360148, "CC(remember):PartUkExpandableListView.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = EnterExitTransitionKt.expandVertically$default(AnimationSpecKt.tween$default(120, 0, null, 6, null), Alignment.INSTANCE.getTop(), false, null, 12, null).plus(EnterExitTransitionKt.fadeIn(AnimationSpecKt.tween$default(120, 0, null, 6, null), 0.3f));
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                EnterTransition enterTransition = (EnterTransition) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1301369751, "CC(remember):PartUkExpandableListView.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = EnterExitTransitionKt.shrinkVertically$default(AnimationSpecKt.tween$default(120, 0, null, 6, null), Alignment.INSTANCE.getTop(), false, null, 12, null).plus(EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(120, 0, null, 6, null), 0.0f, 2, null));
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                boolean z5 = z2;
                AnimatedVisibilityKt.AnimatedVisibility(z5, (Modifier) null, enterTransition, (ExitTransition) objRememberedValue2, (String) null, ComposableLambdaKt.rememberComposableLambda(-428435543, true, new Function3() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda27
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return PartUkExpandableListViewKt.PartUkCellContent$lambda$2(groupVM, listVM, scope, scaffoldState, hourLazyState, minuteLazyState, (AnimatedVisibilityScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i3 >> 18) & 14) | 200064, 18);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z4 = z5;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda28
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PartUkExpandableListViewKt.PartUkCellContent$lambda$3(scope, scaffoldState, hourLazyState, minuteLazyState, listVM, groupVM, z4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 1572864;
        z2 = z;
        if ((599187 & i3) != 599186) {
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
                ComposerKt.traceEventStart(-1661213823, i3, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkCellContent (PartUkExpandableListView.kt:264)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1301360148, "CC(remember):PartUkExpandableListView.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = EnterExitTransitionKt.expandVertically$default(AnimationSpecKt.tween$default(120, 0, null, 6, null), Alignment.INSTANCE.getTop(), false, null, 12, null).plus(EnterExitTransitionKt.fadeIn(AnimationSpecKt.tween$default(120, 0, null, 6, null), 0.3f));
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            EnterTransition enterTransition2 = (EnterTransition) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1301369751, "CC(remember):PartUkExpandableListView.kt#9igjgp");
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = EnterExitTransitionKt.shrinkVertically$default(AnimationSpecKt.tween$default(120, 0, null, 6, null), Alignment.INSTANCE.getTop(), false, null, 12, null).plus(EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(120, 0, null, 6, null), 0.0f, 2, null));
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            boolean z6 = z2;
            AnimatedVisibilityKt.AnimatedVisibility(z6, (Modifier) null, enterTransition2, (ExitTransition) objRememberedValue2, (String) null, ComposableLambdaKt.rememberComposableLambda(-428435543, true, new Function3() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda27
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return PartUkExpandableListViewKt.PartUkCellContent$lambda$2(groupVM, listVM, scope, scaffoldState, hourLazyState, minuteLazyState, (AnimatedVisibilityScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i3 >> 18) & 14) | 200064, 18);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z4 = z6;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda28
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PartUkExpandableListViewKt.PartUkCellContent$lambda$3(scope, scaffoldState, hourLazyState, minuteLazyState, listVM, groupVM, z4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit PartUkCellContent$lambda$2(final PartUkGroupViewModel partUkGroupViewModel, final PartUkListViewModel partUkListViewModel, final CoroutineScope coroutineScope, final TwoLayerCCCBottomSheetScaffoldState twoLayerCCCBottomSheetScaffoldState, final LazyListState lazyListState, final LazyListState lazyListState2, AnimatedVisibilityScope AnimatedVisibility, Composer composer, int i) {
        Set of;
        final SwipeableState<RevealValue> swipeableState;
        final TwoLayerCCCBottomSheetScaffoldState twoLayerCCCBottomSheetScaffoldState2;
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
        ComposerKt.sourceInformation(composer2, "C288@10931L10330:PartUkExpandableListView.kt#hny0j5");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-428435543, i, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkCellContent.<anonymous> (PartUkExpandableListView.kt:288)");
        }
        ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
        Modifier.Companion companion = Modifier.INSTANCE;
        int i2 = 0;
        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
        ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
        int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
        CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, companion);
        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
        ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
        if (!(composer2.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        composer2.startReusableNode();
        if (composer2.getInserting()) {
            composer2.createNode(constructor);
        } else {
            composer2.useNode();
        }
        Composer composerM5689constructorimpl = Updater.m5689constructorimpl(composer2);
        Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
        Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
        Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(composer2, -1115102955, "C:PartUkExpandableListView.kt#hny0j5");
        composer2.startReplaceGroup(1210955453);
        ComposerKt.sourceInformation(composer2, "*290@11025L21,291@11099L16,292@11188L16,410@17114L90,364@14895L348,391@16287L250,406@16937L53,343@13766L1079,372@15289L948,414@17264L3973,338@13523L7714");
        for (final PartUkViewModel partUkViewModel : partUkGroupViewModel.getPartKeys()) {
            final SwipeableState<RevealValue> swipeableStateRememberRevealState = RevealSwipeKt.rememberRevealState(null, null, composer2, i2, 3);
            State stateCollectAsState = SnapshotStateKt.collectAsState(partUkViewModel.getAutoClose(), null, composer2, i2, 1);
            if (PartUkCellContent$lambda$2$0$0$1(SnapshotStateKt.collectAsState(partUkViewModel.getSelectedOperationFlow(), null, composer2, i2, 1)).isEmpty()) {
                of = SetsKt.setOf(RevealDirection.StartToEnd);
            } else {
                RevealDirection[] revealDirectionArr = new RevealDirection[2];
                revealDirectionArr[i2] = RevealDirection.StartToEnd;
                revealDirectionArr[1] = RevealDirection.EndToStart;
                of = SetsKt.setOf((Object[]) revealDirectionArr);
            }
            Set set = of;
            if (swipeableStateRememberRevealState.isAnimationRunning()) {
                composer2.startReplaceGroup(1896238172);
                ComposerKt.sourceInformation(composer2, "296@11470L1848,296@11447L1871");
                Unit unit = Unit.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, 892454343, "CC(remember):PartUkExpandableListView.kt#9igjgp");
                boolean zChanged = composer2.changed(swipeableStateRememberRevealState) | composer2.changedInstance(partUkGroupViewModel) | composer2.changedInstance(partUkViewModel) | composer2.changedInstance(partUkListViewModel) | composer2.changedInstance(coroutineScope) | composer2.changed(twoLayerCCCBottomSheetScaffoldState);
                Object objRememberedValue = composer2.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    Function1 function1 = new Function1() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda30
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return PartUkExpandableListViewKt.PartUkCellContent$lambda$2$0$0$2$0(swipeableStateRememberRevealState, partUkGroupViewModel, partUkViewModel, partUkListViewModel, coroutineScope, twoLayerCCCBottomSheetScaffoldState, (DisposableEffectScope) obj);
                        }
                    };
                    partUkViewModel = partUkViewModel;
                    twoLayerCCCBottomSheetScaffoldState = twoLayerCCCBottomSheetScaffoldState;
                    swipeableState = swipeableStateRememberRevealState;
                    coroutineScope = coroutineScope;
                    composer2.updateRememberedValue(function1);
                    objRememberedValue = function1;
                } else {
                    swipeableState = swipeableStateRememberRevealState;
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                EffectsKt.DisposableEffect(unit, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue, composer2, 6);
                composer2.endReplaceGroup();
            } else {
                swipeableState = swipeableStateRememberRevealState;
                composer2.startReplaceGroup(1898074643);
                composer2.endReplaceGroup();
            }
            if (PartUkCellContent$lambda$2$0$0$0(stateCollectAsState)) {
                composer2.startReplaceGroup(1898111595);
                ComposerKt.sourceInformation(composer2, "333@13416L71,333@13391L96");
                ComposerKt.sourceInformationMarkerStart(composer2, 892514838, "CC(remember):PartUkExpandableListView.kt#9igjgp");
                boolean zChanged2 = composer2.changed(swipeableState);
                PartUkExpandableListViewKt$PartUkCellContent$1$1$1$2$1 partUkExpandableListViewKt$PartUkCellContent$1$1$1$2$1RememberedValue = composer2.rememberedValue();
                if (zChanged2 || partUkExpandableListViewKt$PartUkCellContent$1$1$1$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    partUkExpandableListViewKt$PartUkCellContent$1$1$1$2$1RememberedValue = new PartUkExpandableListViewKt$PartUkCellContent$1$1$1$2$1(swipeableState, null);
                    composer2.updateRememberedValue(partUkExpandableListViewKt$PartUkCellContent$1$1$1$2$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                EffectsKt.LaunchedEffect(partUkViewModel, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) partUkExpandableListViewKt$PartUkCellContent$1$1$1$2$1RememberedValue, composer2, i2);
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(1898242291);
                composer2.endReplaceGroup();
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer2, 892633193, "CC(remember):PartUkExpandableListView.kt#9igjgp");
            boolean zChangedInstance = composer2.changedInstance(coroutineScope) | composer2.changed(swipeableState);
            Object objRememberedValue2 = composer2.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda31
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PartUkExpandableListViewKt.PartUkCellContent$lambda$2$0$0$4$0(coroutineScope, swipeableState);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue2);
            }
            Function0 function0 = (Function0) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerStart(composer2, 892562443, "CC(remember):PartUkExpandableListView.kt#9igjgp");
            boolean zChangedInstance2 = composer2.changedInstance(coroutineScope) | composer2.changed(twoLayerCCCBottomSheetScaffoldState) | composer2.changed(lazyListState) | composer2.changed(lazyListState2) | composer2.changedInstance(partUkViewModel);
            Object objRememberedValue3 = composer2.rememberedValue();
            if (zChangedInstance2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                Function0 function2 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda32
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(PartUkExpandableListViewKt.PartUkCellContent$lambda$2$0$0$5$0(coroutineScope, partUkViewModel, twoLayerCCCBottomSheetScaffoldState, lazyListState, lazyListState2));
                    }
                };
                twoLayerCCCBottomSheetScaffoldState2 = twoLayerCCCBottomSheetScaffoldState;
                composer2.updateRememberedValue(function2);
                objRememberedValue3 = function2;
            } else {
                twoLayerCCCBottomSheetScaffoldState2 = twoLayerCCCBottomSheetScaffoldState;
            }
            Function0 function3 = (Function0) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerStart(composer2, 892606889, "CC(remember):PartUkExpandableListView.kt#9igjgp");
            boolean zChangedInstance3 = composer2.changedInstance(coroutineScope) | composer2.changedInstance(partUkViewModel) | composer2.changed(twoLayerCCCBottomSheetScaffoldState2);
            Object objRememberedValue4 = composer2.rememberedValue();
            if (zChangedInstance3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda33
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(PartUkExpandableListViewKt.PartUkCellContent$lambda$2$0$0$6$0(coroutineScope, partUkViewModel, twoLayerCCCBottomSheetScaffoldState2));
                    }
                };
                composer2.updateRememberedValue(objRememberedValue4);
            }
            Function0 function4 = (Function0) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerStart(composer2, 892627492, "CC(remember):PartUkExpandableListView.kt#9igjgp");
            boolean zChangedInstance4 = composer2.changedInstance(partUkViewModel);
            Object objRememberedValue5 = composer2.rememberedValue();
            if (zChangedInstance4 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda34
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(partUkViewModel.removeSelection());
                    }
                };
                composer2.updateRememberedValue(objRememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            SwipeableState<RevealValue> swipeableState2 = swipeableState;
            RevealSwipeKt.m10692RevealSwipeUwEk8Gs(modifierFillMaxWidth$default, false, function0, null, function3, null, function4, null, (Function0) objRememberedValue5, false, false, false, false, false, null, null, 0.0f, 0.0f, set, 0L, null, 0.0f, 0L, 0L, 0L, coroutineScope, swipeableState2, partUkViewModel, ComposableSingletons$PartUkExpandableListViewKt.INSTANCE.getLambda$413523203$androidApp(), ComposableLambdaKt.rememberComposableLambda(246571076, true, new Function3() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda35
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return PartUkExpandableListViewKt.PartUkCellContent$lambda$2$0$0$8(partUkViewModel, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer2, 54), ComposableLambdaKt.rememberComposableLambda(868591578, true, new Function3() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return PartUkExpandableListViewKt.PartUkCellContent$lambda$2$0$0$9(partUkViewModel, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer2, 54), ComposableLambdaKt.rememberComposableLambda(-1098465746, true, new Function3() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return PartUkExpandableListViewKt.PartUkCellContent$lambda$2$0$0$10(partUkViewModel, (Shape) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer2, 54), composer, 6, 48, 905969664, 54, 33289898, 0);
            composer2 = composer;
            i2 = i2;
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
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PartUkCellContent$lambda$2$0$0$8(PartUkViewModel partUkViewModel, RowScope RevealSwipe, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(RevealSwipe, "$this$RevealSwipe");
        ComposerKt.sourceInformation(composer, "C344@13792L1031:PartUkExpandableListView.kt#hny0j5");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(246571076, i, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkCellContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PartUkExpandableListView.kt:344)");
            }
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            Modifier modifierM2046paddingVpY3zN4$default = PaddingKt.m2046paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m9424constructorimpl(23.0f), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composer, 48);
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
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1109681960, "C348@14012L298:PartUkExpandableListView.kt#hny0j5");
            TextKt.m3238Text4IGK_g(partUkViewModel.getReplaceOperation().getEstimateOperationType(), (Modifier) null, 0L, TextUnitKt.getSp(12), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m9270boximpl(TextAlign.INSTANCE.m9277getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 199680, 0, 130518);
            Composer composer2 = composer;
            if (partUkViewModel.getReplaceOperation().getConfidencePercentageString().length() > 0) {
                composer2.startReplaceGroup(-1109299483);
                ComposerKt.sourceInformation(composer2, "355@14444L323");
                TextKt.m3238Text4IGK_g(partUkViewModel.getReplaceOperation().getConfidencePercentageString(), (Modifier) null, 0L, TextUnitKt.getSp(12), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m9270boximpl(TextAlign.INSTANCE.m9277getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 199680, 0, 130518);
                composer2 = composer;
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(-1108927576);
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
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean PartUkCellContent$lambda$2$0$0$5$0(CoroutineScope coroutineScope, PartUkViewModel partUkViewModel, TwoLayerCCCBottomSheetScaffoldState twoLayerCCCBottomSheetScaffoldState, LazyListState lazyListState, LazyListState lazyListState2) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new PartUkExpandableListViewKt$PartUkCellContent$1$1$1$4$1$1(twoLayerCCCBottomSheetScaffoldState, lazyListState, lazyListState2, null), 3, null);
        return partUkViewModel.onReplaceSelected();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PartUkCellContent$lambda$2$0$0$9(PartUkViewModel partUkViewModel, RowScope RevealSwipe, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(RevealSwipe, "$this$RevealSwipe");
        ComposerKt.sourceInformation(composer, "C373@15315L900:PartUkExpandableListView.kt#hny0j5");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(868591578, i, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkCellContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PartUkExpandableListView.kt:373)");
            }
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            Modifier modifierM2046paddingVpY3zN4$default = PaddingKt.m2046paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m9424constructorimpl(28.0f), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composer, 48);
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
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1014174117, "C377@15535L235:PartUkExpandableListView.kt#hny0j5");
            TextKt.m3238Text4IGK_g(partUkViewModel.getRepairOperation().getEstimateOperationType(), (Modifier) null, 0L, TextUnitKt.getSp(12), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 199680, 0, 131030);
            Composer composer2 = composer;
            if (partUkViewModel.getRepairOperation().getConfidencePercentageString().length() > 0) {
                composer2.startReplaceGroup(1014495090);
                ComposerKt.sourceInformation(composer2, "383@15903L256");
                TextKt.m3238Text4IGK_g(partUkViewModel.getRepairOperation().getConfidencePercentageString(), (Modifier) null, 0L, TextUnitKt.getSp(12), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 199680, 0, 131030);
                composer2 = composer;
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(1014802610);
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
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean PartUkCellContent$lambda$2$0$0$6$0(CoroutineScope coroutineScope, PartUkViewModel partUkViewModel, TwoLayerCCCBottomSheetScaffoldState twoLayerCCCBottomSheetScaffoldState) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new PartUkExpandableListViewKt$PartUkCellContent$1$1$1$5$1$1(partUkViewModel, twoLayerCCCBottomSheetScaffoldState, null), 3, null);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PartUkCellContent$lambda$2$0$0$4$0(CoroutineScope coroutineScope, SwipeableState swipeableState) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new PartUkExpandableListViewKt$PartUkCellContent$1$1$1$3$1$1(swipeableState, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PartUkCellContent$lambda$2$0$0$10(final PartUkViewModel partUkViewModel, Shape it, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)419@17447L3772,415@17286L3933:PartUkExpandableListView.kt#hny0j5");
        if ((i & 6) == 0) {
            i2 = (composer.changed(it) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1098465746, i2, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkCellContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PartUkExpandableListView.kt:415)");
            }
            CardKt.m2963CardFjzlyU(null, it, Color.INSTANCE.m6624getWhite0d7_KjU(), 0L, null, Dp.m9424constructorimpl(2.0f), ComposableLambdaKt.rememberComposableLambda(407194705, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda29
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PartUkExpandableListViewKt.PartUkCellContent$lambda$2$0$0$10$0(partUkViewModel, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, ((i2 << 3) & 112) | 1769856, 25);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PartUkCellContent$lambda$2$0$0$10$0(final PartUkViewModel partUkViewModel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C420@17473L3724:PartUkExpandableListView.kt#hny0j5");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(407194705, i, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkCellContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PartUkExpandableListView.kt:420)");
            }
            Modifier modifierM2079requiredHeight3ABfNKs = SizeKt.m2079requiredHeight3ABfNKs(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(50.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM2079requiredHeight3ABfNKs);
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
            ComposerKt.sourceInformationMarkerStart(composer, 1668336128, "C425@17687L3204,484@20921L250:PartUkExpandableListView.kt#hny0j5");
            Modifier modifierM2046paddingVpY3zN4$default = PaddingKt.m2046paddingVpY3zN4$default(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(49.0f)), Dp.m9424constructorimpl(30.0f), 0.0f, 2, null);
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
            final int i2 = 257;
            boolean zChangedInstance = composer.changedInstance(measurer2) | composer.changed(257);
            Object objRememberedValue6 = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = (MeasurePolicy) new MeasurePolicy() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$PartUkCellContent$lambda$2$0$0$10$0$0$$inlined$ConstraintLayout$2
                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: measure-3p2s80s */
                    public final MeasureResult mo1232measure3p2s80s(MeasureScope measureScope, final List<? extends Measurable> list, long j) {
                        final LinkedHashMap linkedHashMap = new LinkedHashMap();
                        mutableState2.getValue();
                        long jM9824performMeasureDjhGOtQ = measurer2.m9824performMeasureDjhGOtQ(j, measureScope.getLayoutDirection(), constraintSetForInlineDsl, list, linkedHashMap, i2);
                        mutableState.getValue();
                        int iM9595getWidthimpl = IntSize.m9595getWidthimpl(jM9824performMeasureDjhGOtQ);
                        int iM9594getHeightimpl = IntSize.m9594getHeightimpl(jM9824performMeasureDjhGOtQ);
                        final Measurer2 measurer3 = measurer2;
                        return MeasureScope.layout$default(measureScope, iM9595getWidthimpl, iM9594getHeightimpl, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$PartUkCellContent$lambda$2$0$0$10$0$0$$inlined$ConstraintLayout$2.1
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
                composer.updateRememberedValue(objRememberedValue6);
            }
            MeasurePolicy measurePolicy = (MeasurePolicy) objRememberedValue6;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 212189893, "CC(remember):ConstraintLayout.kt#9igjgp");
            Object objRememberedValue7 = composer.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = (Function0) new Function0<Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$PartUkCellContent$lambda$2$0$0$10$0$0$$inlined$ConstraintLayout$3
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
                objRememberedValue8 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$PartUkCellContent$lambda$2$0$0$10$0$0$$inlined$ConstraintLayout$4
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
            LayoutKt.MultiMeasureLayout(SemanticsModifierKt.semantics$default(modifierM2046paddingVpY3zN4$default, false, (Function1) objRememberedValue8, 1, null), ComposableLambdaKt.rememberComposableLambda(1200550679, true, new Function2<Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$PartUkCellContent$lambda$2$0$0$10$0$0$$inlined$ConstraintLayout$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i3) {
                    int i4;
                    ComposerKt.sourceInformation(composer2, "C462@20987L9,467@21322L28:ConstraintLayout.kt#fysre8");
                    if ((i3 & 3) != 2 || !composer2.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1200550679, i3, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:459)");
                        }
                        mutableState2.setValue(Unit.INSTANCE);
                        int helpersHashCode = constraintLayoutScope.getHelpersHashCode();
                        constraintLayoutScope.reset();
                        ConstraintLayoutScope constraintLayoutScope2 = constraintLayoutScope;
                        composer2.startReplaceGroup(-328300435);
                        ComposerKt.sourceInformation(composer2, "C434@18143L363,433@18065L2079,473@20364L392,470@20178L683:PartUkExpandableListView.kt#hny0j5");
                        ConstraintLayoutScope.ConstrainedLayoutReferences constrainedLayoutReferencesCreateRefs = constraintLayoutScope2.createRefs();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent1 = constrainedLayoutReferencesCreateRefs.component1();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent2 = constrainedLayoutReferencesCreateRefs.component2();
                        Modifier.Companion companion = Modifier.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer2, -1396061239, "CC(remember):PartUkExpandableListView.kt#9igjgp");
                        boolean zChanged = composer2.changed(constrainedLayoutReferenceComponent2);
                        PartUkExpandableListViewKt$PartUkCellContent$1$1$1$9$1$1$1$1$1 partUkExpandableListViewKt$PartUkCellContent$1$1$1$9$1$1$1$1$1RememberedValue = composer2.rememberedValue();
                        if (zChanged || partUkExpandableListViewKt$PartUkCellContent$1$1$1$9$1$1$1$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            partUkExpandableListViewKt$PartUkCellContent$1$1$1$9$1$1$1$1$1RememberedValue = new PartUkExpandableListViewKt$PartUkCellContent$1$1$1$9$1$1$1$1$1(constrainedLayoutReferenceComponent2);
                            composer2.updateRememberedValue(partUkExpandableListViewKt$PartUkCellContent$1$1$1$9$1$1$1$1$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        Modifier modifierConstrainAs = constraintLayoutScope2.constrainAs(companion, constrainedLayoutReferenceComponent1, (Function1) partUkExpandableListViewKt$PartUkCellContent$1$1$1$9$1$1$1$1$1RememberedValue);
                        ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                        CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierConstrainAs);
                        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor2);
                        } else {
                            composer2.useNode();
                        }
                        Composer composerM5689constructorimpl2 = Updater.m5689constructorimpl(composer2);
                        Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer2, 872052819, "C441@18546L352:PartUkExpandableListView.kt#hny0j5");
                        TextKt.m3238Text4IGK_g(partUkViewModel.getName(), (Modifier) null, ColorKt.getPrimaryText(), TextUnitKt.getSp(15), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m9335getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 3456, 3120, 120818);
                        Composer composer3 = composer2;
                        if (partUkViewModel.getRepairDebugInfo() != null) {
                            composer3.startReplaceGroup(872445309);
                            ComposerKt.sourceInformation(composer3, "450@19016L449");
                            TextKt.m3238Text4IGK_g(partUkViewModel.getRepairDebugInfo(), (Modifier) null, ColorKt.getSecondaryText(), TextUnitKt.getSp(8.5d), (FontStyle) null, FontWeight.INSTANCE.getLight(), FontFamilyKt.FontFamily(DeviceFontFamilyNameFontKt.m8930Fontvxs03AY$default(DeviceFontFamilyName.m8923constructorimpl("sans-serif-condensed"), null, 0, null, 14, null)), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 200064, 0, 130962);
                            composer3 = composer2;
                            composer3.endReplaceGroup();
                        } else {
                            composer3.startReplaceGroup(872953678);
                            composer3.endReplaceGroup();
                        }
                        if (partUkViewModel.getReplaceDebugInfo() != null) {
                            composer3.startReplaceGroup(873046492);
                            ComposerKt.sourceInformation(composer3, "460@19622L450");
                            i4 = 0;
                            TextKt.m3238Text4IGK_g(partUkViewModel.getReplaceDebugInfo(), (Modifier) null, ColorKt.getSecondaryText(), TextUnitKt.getSp(8.5d), (FontStyle) null, FontWeight.INSTANCE.getLight(), FontFamilyKt.FontFamily(DeviceFontFamilyNameFontKt.m8930Fontvxs03AY$default(DeviceFontFamilyName.m8923constructorimpl("sans-serif-condensed"), null, 0, null, 14, null)), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 200064, 0, 130962);
                            composer3 = composer2;
                            composer3.endReplaceGroup();
                        } else {
                            i4 = 0;
                            composer3.startReplaceGroup(873555822);
                            composer3.endReplaceGroup();
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m9424constructorimpl(10.0f), 0.0f, 0.0f, 0.0f, 14, null);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1395990138, "CC(remember):PartUkExpandableListView.kt#9igjgp");
                        boolean zChanged2 = composer3.changed(constrainedLayoutReferenceComponent1);
                        PartUkExpandableListViewKt$PartUkCellContent$1$1$1$9$1$1$1$3$1 partUkExpandableListViewKt$PartUkCellContent$1$1$1$9$1$1$1$3$1RememberedValue = composer3.rememberedValue();
                        if (zChanged2 || partUkExpandableListViewKt$PartUkCellContent$1$1$1$9$1$1$1$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            partUkExpandableListViewKt$PartUkCellContent$1$1$1$9$1$1$1$3$1RememberedValue = new PartUkExpandableListViewKt$PartUkCellContent$1$1$1$9$1$1$1$3$1(constrainedLayoutReferenceComponent1);
                            composer3.updateRememberedValue(partUkExpandableListViewKt$PartUkCellContent$1$1$1$9$1$1$1$3$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        Modifier modifierConstrainAs2 = constraintLayoutScope2.constrainAs(modifierM2048paddingqDBjuR0$default, constrainedLayoutReferenceComponent2, (Function1) partUkExpandableListViewKt$PartUkCellContent$1$1$1$9$1$1$1$3$1RememberedValue);
                        ComposerKt.sourceInformationMarkerStart(composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, i4);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, i4));
                        CompositionLocalMap currentCompositionLocalMap3 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer3, modifierConstrainAs2);
                        Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            composer3.createNode(constructor3);
                        } else {
                            composer3.useNode();
                        }
                        Composer composerM5689constructorimpl3 = Updater.m5689constructorimpl(composer3);
                        Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer3, 1641987609, "C480@20796L31:PartUkExpandableListView.kt#hny0j5");
                        PartUkExpandableListViewKt.SelectedOperationView(partUkViewModel, composer3, i4);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endReplaceGroup();
                        if (constraintLayoutScope.getHelpersHashCode() != helpersHashCode) {
                            EffectsKt.SideEffect(function0, composer3, 6);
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
            SpacerKt.Spacer(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(1.0f)), ColorKt.getPrimaryBg(), null, 2, null), composer, 6);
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

    public static final void SelectedOperationView(final PartUkViewModel vm, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(vm, "vm");
        Composer composerStartRestartGroup = composer.startRestartGroup(-522820947);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(SelectedOperationView)N(vm)500@21386L16:PartUkExpandableListView.kt#hny0j5");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(vm) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-522820947, i2, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.SelectedOperationView (PartUkExpandableListView.kt:499)");
            }
            State stateCollectAsState = SnapshotStateKt.collectAsState(vm.getSelectedOperationFlow(), null, composerStartRestartGroup, 0, 1);
            if (SelectedOperationView$lambda$0(stateCollectAsState).getEstimateOperationType().length() > 0) {
                composerStartRestartGroup.startReplaceGroup(-1807200089);
                ComposerKt.sourceInformation(composerStartRestartGroup, "");
                if (Intrinsics.areEqual(SelectedOperationView$lambda$0(stateCollectAsState).getInfoDisplay(), PartUkOperationKt.ICON)) {
                    composerStartRestartGroup.startReplaceGroup(-1807154395);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "");
                    if (vm.getSettings().getDisplayOperationPredictions()) {
                        composerStartRestartGroup.startReplaceGroup(-1807073702);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "510@21757L44,507@21621L251");
                        IconKt.m3073Iconww6aTOc(PainterResources_androidKt.painterResource(com.cccis.cccone.R.drawable.ic_jumpstar_info, composerStartRestartGroup, 0), "", SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(18.0f)), ColorKt.getPurple(), composerStartRestartGroup, Painter.$stable | 3504, 0);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-1806814635);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1806769871);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "516@21943L292");
                    TextKt.m3238Text4IGK_g(SelectedOperationView$lambda$0(stateCollectAsState).getInfoDisplay(), (Modifier) null, SelectedOperationView$lambda$0(stateCollectAsState).getIsAutoSelected() ? ColorKt.getPurple() : ColorKt.getMidGrey(), TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m9338getVisiblegIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 3072, 3120, 120818);
                    composerStartRestartGroup = composerStartRestartGroup;
                    composerStartRestartGroup.endReplaceGroup();
                }
                composerStartRestartGroup.endReplaceGroup();
            } else if (vm.getShowIcon() && vm.getSettings().getDisplayOperationPredictions()) {
                composerStartRestartGroup.startReplaceGroup(-1806361322);
                ComposerKt.sourceInformation(composerStartRestartGroup, "529@22441L44,526@22341L191");
                IconKt.m3073Iconww6aTOc(PainterResources_androidKt.painterResource(com.cccis.cccone.R.drawable.ic_jumpstar_info, composerStartRestartGroup, 0), "", SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(18.0f)), ColorKt.getPurple(), composerStartRestartGroup, Painter.$stable | 3504, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-1806171819);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PartUkExpandableListViewKt.SelectedOperationView$lambda$1(vm, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void Preview_PartsUkTopBar(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1767474410);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(Preview_PartsUkTopBar)540@22638L175:PartUkExpandableListView.kt#hny0j5");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1767474410, i, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.Preview_PartsUkTopBar (PartUkExpandableListView.kt:539)");
            }
            SurfaceKt.m3179SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableSingletons$PartUkExpandableListViewKt.INSTANCE.m11364getLambda$1912346330$androidApp(), composerStartRestartGroup, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PartUkExpandableListViewKt.Preview_PartsUkTopBar$lambda$0(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void Preview_PartCards(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(2024933862);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(Preview_PartCards):PartUkExpandableListView.kt#hny0j5");
        if (composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2024933862, i, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.Preview_PartCards (PartUkExpandableListView.kt:549)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PartUkExpandableListViewKt.Preview_PartCards$lambda$0(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean PartUkExpandableListView$lambda$8$0$0$0$0(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    private static final List<PartUkGroupViewModel> PartUkExpandableListView$lambda$0(State<? extends List<PartUkGroupViewModel>> state) {
        return state.getValue();
    }

    private static final boolean PartUkExpandableListView$lambda$2(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult PartUkCellContent$lambda$2$0$0$2$0(final SwipeableState swipeableState, final PartUkGroupViewModel partUkGroupViewModel, final PartUkViewModel partUkViewModel, final PartUkListViewModel partUkListViewModel, final CoroutineScope coroutineScope, final TwoLayerCCCBottomSheetScaffoldState twoLayerCCCBottomSheetScaffoldState, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.PartUkExpandableListViewKt$PartUkCellContent$lambda$2$0$0$2$0$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                MutableStateFlow<Boolean> autoClose;
                MutableStateFlow<Boolean> autoClose2;
                MutableStateFlow<Boolean> autoClose3;
                int i = PartUkExpandableListViewKt.WhenMappings.$EnumSwitchMapping$0[((RevealValue) swipeableState.getCurrentValue()).ordinal()];
                if (i == 1) {
                    partUkGroupViewModel.closeAll(partUkViewModel);
                    PartUkViewModel value = partUkListViewModel.getLastOpenedItem().getValue();
                    if (value != null && (autoClose = value.getAutoClose()) != null) {
                        autoClose.setValue(true);
                    }
                    partUkListViewModel.getLastOpenedItem().setValue(partUkViewModel);
                    BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new PartUkExpandableListViewKt$PartUkCellContent$1$1$1$1$1$1$1(twoLayerCCCBottomSheetScaffoldState, null), 3, null);
                    return;
                }
                if (i == 2) {
                    partUkGroupViewModel.closeAll(partUkViewModel);
                    PartUkViewModel value2 = partUkListViewModel.getLastOpenedItem().getValue();
                    if (value2 != null && (autoClose2 = value2.getAutoClose()) != null) {
                        autoClose2.setValue(true);
                    }
                    partUkListViewModel.getLastOpenedItem().setValue(partUkViewModel);
                    BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new PartUkExpandableListViewKt$PartUkCellContent$1$1$1$1$1$1$2(twoLayerCCCBottomSheetScaffoldState, null), 3, null);
                    return;
                }
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                partUkGroupViewModel.resetAutoCloseAll(partUkViewModel);
                PartUkViewModel value3 = partUkListViewModel.getLastOpenedItem().getValue();
                if (value3 != null && (autoClose3 = value3.getAutoClose()) != null) {
                    autoClose3.setValue(false);
                }
                if (Intrinsics.areEqual(partUkViewModel, partUkListViewModel.getLastOpenedItem().getValue())) {
                    partUkListViewModel.getLastOpenedItem().setValue(null);
                }
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new PartUkExpandableListViewKt$PartUkCellContent$1$1$1$1$1$1$3(twoLayerCCCBottomSheetScaffoldState, null), 3, null);
            }
        };
    }

    private static final boolean PartUkCellContent$lambda$2$0$0$0(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    private static final PartUkOperation PartUkCellContent$lambda$2$0$0$1(State<PartUkOperation> state) {
        return state.getValue();
    }

    private static final PartUkOperation SelectedOperationView$lambda$0(State<PartUkOperation> state) {
        return state.getValue();
    }
}
