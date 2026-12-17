package com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material.TextKt;
import androidx.compose.material3.AppBarKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.TopAppBarDefaults;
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
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.AlphaKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.constraintlayout.compose.ConstrainedLayoutReference;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.ConstraintSetForInlineDsl;
import androidx.constraintlayout.compose.Measurer2;
import androidx.constraintlayout.compose.ToolingUtilsKt;
import androidx.profileinstaller.ProfileVerifier;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.p002domainobjects.ChecklistActions;
import com.cccis.cccone.views.diagnostic.liveScan.BackHandlerKt;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.viewmodels.DisambiguationGraphicsViewModel;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.viewmodels.GraphicsPageModel;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: DisambiguationGraphicsView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\u001a[\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0016\u0010\b\u001a\u0012\u0012\b\u0012\u00060\nj\u0002`\u000b\u0012\u0004\u0012\u00020\u00010\tH\u0007¢\u0006\u0002\u0010\f\u001a5\u0010\r\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u0011H\u0007¢\u0006\u0002\u0010\u0014\u001a\u001b\u0010\u0015\u001a\u00020\u00012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0017¨\u0006\u0018²\u0006\f\u0010\u0019\u001a\u0004\u0018\u00010\u000fX\u008a\u0084\u0002²\u0006\f\u0010\u001a\u001a\u0004\u0018\u00010\u000fX\u008a\u0084\u0002"}, d2 = {"DisambiguationGraphicsView", "", "viewModel", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/viewmodels/DisambiguationGraphicsViewModel;", "bottomSheetGroupCallback", "Lkotlin/Function0;", "bottomSheetSubgroupCallback", "onClosed", "onError", "Lkotlin/Function1;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "(Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/viewmodels/DisambiguationGraphicsViewModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "GroupSelectionView", "selectedText", "", "isGroupSelected", "", "bottomSheetSelectCallback", "isSubgroup", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/Composer;II)V", "JumpstartGraphicsTopBar", "onDone", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "androidApp", "currentlySelectedGroup", "currentlySelectedSubgroup"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class DisambiguationGraphicsViewKt {
    static final Unit DisambiguationGraphicsView$lambda$7(DisambiguationGraphicsViewModel disambiguationGraphicsViewModel, Function0 function0, Function0 function1, Function0 function2, Function1 function3, int i, int i2, Composer composer, int i3) {
        DisambiguationGraphicsView(disambiguationGraphicsViewModel, function0, function1, function2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit GroupSelectionView$lambda$1(String str, boolean z, Function0 function0, boolean z2, int i, int i2, Composer composer, int i3) {
        GroupSelectionView(str, z, function0, z2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit JumpstartGraphicsTopBar$lambda$1(Function0 function0, int i, Composer composer, int i2) {
        JumpstartGraphicsTopBar(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0055  */
    /* JADX WARN: Code duplicated, block: B:24:0x0058  */
    /* JADX WARN: Code duplicated, block: B:26:0x005c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0064  */
    /* JADX WARN: Code duplicated, block: B:29:0x0067  */
    /* JADX WARN: Code duplicated, block: B:34:0x0073  */
    /* JADX WARN: Code duplicated, block: B:36:0x0079  */
    /* JADX WARN: Code duplicated, block: B:37:0x007b  */
    /* JADX WARN: Code duplicated, block: B:41:0x0082  */
    /* JADX WARN: Code duplicated, block: B:43:0x0088  */
    /* JADX WARN: Code duplicated, block: B:44:0x008b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0096  */
    /* JADX WARN: Code duplicated, block: B:49:0x0098  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:62:0x00db  */
    /* JADX WARN: Code duplicated, block: B:64:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:70:0x0115  */
    /* JADX WARN: Code duplicated, block: B:73:0x0137  */
    /* JADX WARN: Code duplicated, block: B:74:0x0139  */
    /* JADX WARN: Code duplicated, block: B:77:0x0141  */
    /* JADX WARN: Code duplicated, block: B:79:0x0149  */
    /* JADX WARN: Code duplicated, block: B:82:0x0171  */
    /* JADX WARN: Code duplicated, block: B:83:0x0173  */
    /* JADX WARN: Code duplicated, block: B:86:0x017a  */
    /* JADX WARN: Code duplicated, block: B:89:0x018e  */
    /* JADX WARN: Code duplicated, block: B:90:0x0190  */
    /* JADX WARN: Code duplicated, block: B:93:0x0197  */
    /* JADX WARN: Code duplicated, block: B:96:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:97:0x01e1  */
    public static final void DisambiguationGraphicsView(final DisambiguationGraphicsViewModel viewModel, Function0<Unit> function0, Function0<Unit> function1, final Function0<Unit> onClosed, final Function1<? super Exception, Unit> onError, Composer composer, final int i, final int i2) {
        int i3;
        final Function0<Unit> function2;
        int i4;
        final Function0<Unit> function3;
        int i5;
        boolean z;
        final Function0<Unit> function4;
        final Function0<Unit> function5;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function0<Unit> function6;
        Function0<Unit> function7;
        Object objRememberedValue;
        final CoroutineScope coroutineScope;
        boolean z2;
        boolean z3;
        Object objRememberedValue2;
        State stateCollectAsState;
        final boolean z4;
        String strDisambiguationGraphicsView$lambda$3;
        State stateCollectAsState2;
        final boolean z5;
        String strDisambiguationGraphicsView$lambda$4;
        Object objRememberedValue3;
        Object objRememberedValue4;
        int i6;
        int i7;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onClosed, "onClosed");
        Intrinsics.checkNotNullParameter(onError, "onError");
        Composer composerStartRestartGroup = composer.startRestartGroup(2098118165);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(DisambiguationGraphicsView)N(viewModel,bottomSheetGroupCallback,bottomSheetSubgroupCallback,onClosed,onError)36@1607L2,37@1657L2,41@1741L24,47@1916L68,47@1851L133,53@2067L16,57@2291L16,62@2474L107,67@2601L1133,61@2447L1293:DisambiguationGraphicsView.kt#kj1k6r");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i8 = i2 & 2;
        if (i8 == 0) {
            if ((i & 48) == 0) {
                function2 = function0;
                i3 |= composerStartRestartGroup.changedInstance(function2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    function3 = function1;
                    if (composerStartRestartGroup.changedInstance(function3)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                if ((i & 3072) == 0) {
                    if (composerStartRestartGroup.changedInstance(onClosed)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                if ((i & 24576) == 0) {
                    if (composerStartRestartGroup.changedInstance(onError)) {
                        i6 = 16384;
                    } else {
                        i6 = 8192;
                    }
                    i3 |= i6;
                }
                if ((i3 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                    composerStartRestartGroup.skipToGroupEnd();
                } else {
                    if (i8 != 0) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1951898679, "CC(remember):DisambiguationGraphicsView.kt#9igjgp");
                        objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue4 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.DisambiguationGraphicsViewKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        function6 = (Function0) objRememberedValue4;
                    } else {
                        function6 = function2;
                    }
                    if (i4 != 0) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1951900279, "CC(remember):DisambiguationGraphicsView.kt#9igjgp");
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.DisambiguationGraphicsViewKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        function7 = (Function0) objRememberedValue3;
                    } else {
                        function7 = function3;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(2098118165, i3, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.DisambiguationGraphicsView (DisambiguationGraphicsView.kt:40)");
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    coroutineScope = (CoroutineScope) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1951908633, "CC(remember):DisambiguationGraphicsView.kt#9igjgp");
                    boolean zChangedInstance = composerStartRestartGroup.changedInstance(coroutineScope);
                    if ((i3 & 7168) == 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z3 = zChangedInstance | z2;
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!z3 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.DisambiguationGraphicsViewKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return DisambiguationGraphicsViewKt.DisambiguationGraphicsView$lambda$2$0(coroutineScope, onClosed);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    BackHandlerKt.addBackHandler(true, coroutineScope, (Function0) objRememberedValue2, composerStartRestartGroup, 6, 0);
                    stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getSelectionModel().getSelectedGroupNameFlow(), null, composerStartRestartGroup, 0, 1);
                    if (DisambiguationGraphicsView$lambda$3(stateCollectAsState) != null) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    strDisambiguationGraphicsView$lambda$3 = DisambiguationGraphicsView$lambda$3(stateCollectAsState);
                    if (strDisambiguationGraphicsView$lambda$3 == null) {
                        strDisambiguationGraphicsView$lambda$3 = "Group";
                    }
                    stateCollectAsState2 = SnapshotStateKt.collectAsState(viewModel.getSelectionModel().getSelectedSubgroupNameFlow(), null, composerStartRestartGroup, 0, 1);
                    if (DisambiguationGraphicsView$lambda$4(stateCollectAsState2) != null) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    strDisambiguationGraphicsView$lambda$4 = DisambiguationGraphicsView$lambda$4(stateCollectAsState2);
                    if (strDisambiguationGraphicsView$lambda$4 == null) {
                        strDisambiguationGraphicsView$lambda$4 = "Subgroup";
                    }
                    final String str = strDisambiguationGraphicsView$lambda$4;
                    ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-510201647, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.DisambiguationGraphicsViewKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return DisambiguationGraphicsViewKt.DisambiguationGraphicsView$lambda$5(onClosed, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54);
                    final String str2 = strDisambiguationGraphicsView$lambda$3;
                    function2 = function6;
                    function3 = function7;
                    ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-1375088474, true, new Function3() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.DisambiguationGraphicsViewKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return DisambiguationGraphicsViewKt.DisambiguationGraphicsView$lambda$6(viewModel, onError, str2, z4, function2, str, z5, function3, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54);
                    composerStartRestartGroup = composerStartRestartGroup;
                    ScaffoldKt.m3990ScaffoldTvnljyQ(null, composableLambdaRememberComposableLambda, null, null, null, 0, 0L, 0L, null, composableLambdaRememberComposableLambda2, composerStartRestartGroup, 805306416, 509);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                function4 = function2;
                function5 = function3;
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.DisambiguationGraphicsViewKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return DisambiguationGraphicsViewKt.DisambiguationGraphicsView$lambda$7(viewModel, function4, function5, onClosed, onError, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 384;
            function3 = function1;
            if ((i & 3072) == 0) {
                if (composerStartRestartGroup.changedInstance(onClosed)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i3 |= i7;
            }
            if ((i & 24576) == 0) {
                if (composerStartRestartGroup.changedInstance(onError)) {
                    i6 = 16384;
                } else {
                    i6 = 8192;
                }
                i3 |= i6;
            }
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                composerStartRestartGroup.skipToGroupEnd();
            } else {
                if (i8 != 0) {
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1951898679, "CC(remember):DisambiguationGraphicsView.kt#9igjgp");
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.DisambiguationGraphicsViewKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    function6 = (Function0) objRememberedValue4;
                } else {
                    function6 = function2;
                }
                if (i4 != 0) {
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1951900279, "CC(remember):DisambiguationGraphicsView.kt#9igjgp");
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.DisambiguationGraphicsViewKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    function7 = (Function0) objRememberedValue3;
                } else {
                    function7 = function3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(2098118165, i3, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.DisambiguationGraphicsView (DisambiguationGraphicsView.kt:40)");
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                coroutineScope = (CoroutineScope) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1951908633, "CC(remember):DisambiguationGraphicsView.kt#9igjgp");
                boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(coroutineScope);
                if ((i3 & 7168) == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = zChangedInstance2 | z2;
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!z3) {
                    objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.DisambiguationGraphicsViewKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DisambiguationGraphicsViewKt.DisambiguationGraphicsView$lambda$2$0(coroutineScope, onClosed);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.DisambiguationGraphicsViewKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DisambiguationGraphicsViewKt.DisambiguationGraphicsView$lambda$2$0(coroutineScope, onClosed);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                BackHandlerKt.addBackHandler(true, coroutineScope, (Function0) objRememberedValue2, composerStartRestartGroup, 6, 0);
                stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getSelectionModel().getSelectedGroupNameFlow(), null, composerStartRestartGroup, 0, 1);
                if (DisambiguationGraphicsView$lambda$3(stateCollectAsState) != null) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                strDisambiguationGraphicsView$lambda$3 = DisambiguationGraphicsView$lambda$3(stateCollectAsState);
                if (strDisambiguationGraphicsView$lambda$3 == null) {
                    strDisambiguationGraphicsView$lambda$3 = "Group";
                }
                stateCollectAsState2 = SnapshotStateKt.collectAsState(viewModel.getSelectionModel().getSelectedSubgroupNameFlow(), null, composerStartRestartGroup, 0, 1);
                if (DisambiguationGraphicsView$lambda$4(stateCollectAsState2) != null) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                strDisambiguationGraphicsView$lambda$4 = DisambiguationGraphicsView$lambda$4(stateCollectAsState2);
                if (strDisambiguationGraphicsView$lambda$4 == null) {
                    strDisambiguationGraphicsView$lambda$4 = "Subgroup";
                }
                final String str3 = strDisambiguationGraphicsView$lambda$4;
                ComposableLambda composableLambdaRememberComposableLambda3 = ComposableLambdaKt.rememberComposableLambda(-510201647, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.DisambiguationGraphicsViewKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return DisambiguationGraphicsViewKt.DisambiguationGraphicsView$lambda$5(onClosed, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54);
                final String str4 = strDisambiguationGraphicsView$lambda$3;
                function2 = function6;
                function3 = function7;
                ComposableLambda composableLambdaRememberComposableLambda4 = ComposableLambdaKt.rememberComposableLambda(-1375088474, true, new Function3() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.DisambiguationGraphicsViewKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return DisambiguationGraphicsViewKt.DisambiguationGraphicsView$lambda$6(viewModel, onError, str4, z4, function2, str3, z5, function3, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54);
                composerStartRestartGroup = composerStartRestartGroup;
                ScaffoldKt.m3990ScaffoldTvnljyQ(null, composableLambdaRememberComposableLambda3, null, null, null, 0, 0L, 0L, null, composableLambdaRememberComposableLambda4, composerStartRestartGroup, 805306416, 509);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            function4 = function2;
            function5 = function3;
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.DisambiguationGraphicsViewKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return DisambiguationGraphicsViewKt.DisambiguationGraphicsView$lambda$7(viewModel, function4, function5, onClosed, onError, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        function2 = function0;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                function3 = function1;
                if (composerStartRestartGroup.changedInstance(function3)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            if ((i & 3072) == 0) {
                if (composerStartRestartGroup.changedInstance(onClosed)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i3 |= i7;
            }
            if ((i & 24576) == 0) {
                if (composerStartRestartGroup.changedInstance(onError)) {
                    i6 = 16384;
                } else {
                    i6 = 8192;
                }
                i3 |= i6;
            }
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                composerStartRestartGroup.skipToGroupEnd();
            } else {
                if (i8 != 0) {
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1951898679, "CC(remember):DisambiguationGraphicsView.kt#9igjgp");
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.DisambiguationGraphicsViewKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    function6 = (Function0) objRememberedValue4;
                } else {
                    function6 = function2;
                }
                if (i4 != 0) {
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1951900279, "CC(remember):DisambiguationGraphicsView.kt#9igjgp");
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.DisambiguationGraphicsViewKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    function7 = (Function0) objRememberedValue3;
                } else {
                    function7 = function3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(2098118165, i3, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.DisambiguationGraphicsView (DisambiguationGraphicsView.kt:40)");
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                coroutineScope = (CoroutineScope) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1951908633, "CC(remember):DisambiguationGraphicsView.kt#9igjgp");
                boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(coroutineScope);
                if ((i3 & 7168) == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = zChangedInstance3 | z2;
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!z3) {
                    objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.DisambiguationGraphicsViewKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DisambiguationGraphicsViewKt.DisambiguationGraphicsView$lambda$2$0(coroutineScope, onClosed);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.DisambiguationGraphicsViewKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DisambiguationGraphicsViewKt.DisambiguationGraphicsView$lambda$2$0(coroutineScope, onClosed);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                BackHandlerKt.addBackHandler(true, coroutineScope, (Function0) objRememberedValue2, composerStartRestartGroup, 6, 0);
                stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getSelectionModel().getSelectedGroupNameFlow(), null, composerStartRestartGroup, 0, 1);
                if (DisambiguationGraphicsView$lambda$3(stateCollectAsState) != null) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                strDisambiguationGraphicsView$lambda$3 = DisambiguationGraphicsView$lambda$3(stateCollectAsState);
                if (strDisambiguationGraphicsView$lambda$3 == null) {
                    strDisambiguationGraphicsView$lambda$3 = "Group";
                }
                stateCollectAsState2 = SnapshotStateKt.collectAsState(viewModel.getSelectionModel().getSelectedSubgroupNameFlow(), null, composerStartRestartGroup, 0, 1);
                if (DisambiguationGraphicsView$lambda$4(stateCollectAsState2) != null) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                strDisambiguationGraphicsView$lambda$4 = DisambiguationGraphicsView$lambda$4(stateCollectAsState2);
                if (strDisambiguationGraphicsView$lambda$4 == null) {
                    strDisambiguationGraphicsView$lambda$4 = "Subgroup";
                }
                final String str5 = strDisambiguationGraphicsView$lambda$4;
                ComposableLambda composableLambdaRememberComposableLambda5 = ComposableLambdaKt.rememberComposableLambda(-510201647, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.DisambiguationGraphicsViewKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return DisambiguationGraphicsViewKt.DisambiguationGraphicsView$lambda$5(onClosed, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54);
                final String str6 = strDisambiguationGraphicsView$lambda$3;
                function2 = function6;
                function3 = function7;
                ComposableLambda composableLambdaRememberComposableLambda6 = ComposableLambdaKt.rememberComposableLambda(-1375088474, true, new Function3() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.DisambiguationGraphicsViewKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return DisambiguationGraphicsViewKt.DisambiguationGraphicsView$lambda$6(viewModel, onError, str6, z4, function2, str5, z5, function3, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54);
                composerStartRestartGroup = composerStartRestartGroup;
                ScaffoldKt.m3990ScaffoldTvnljyQ(null, composableLambdaRememberComposableLambda5, null, null, null, 0, 0L, 0L, null, composableLambdaRememberComposableLambda6, composerStartRestartGroup, 805306416, 509);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            function4 = function2;
            function5 = function3;
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.DisambiguationGraphicsViewKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return DisambiguationGraphicsViewKt.DisambiguationGraphicsView$lambda$7(viewModel, function4, function5, onClosed, onError, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        function3 = function1;
        if ((i & 3072) == 0) {
            if (composerStartRestartGroup.changedInstance(onClosed)) {
                i7 = 2048;
            } else {
                i7 = 1024;
            }
            i3 |= i7;
        }
        if ((i & 24576) == 0) {
            if (composerStartRestartGroup.changedInstance(onError)) {
                i6 = 16384;
            } else {
                i6 = 8192;
            }
            i3 |= i6;
        }
        if ((i3 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (i8 != 0) {
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1951898679, "CC(remember):DisambiguationGraphicsView.kt#9igjgp");
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.DisambiguationGraphicsViewKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                function6 = (Function0) objRememberedValue4;
            } else {
                function6 = function2;
            }
            if (i4 != 0) {
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1951900279, "CC(remember):DisambiguationGraphicsView.kt#9igjgp");
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.DisambiguationGraphicsViewKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                function7 = (Function0) objRememberedValue3;
            } else {
                function7 = function3;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2098118165, i3, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.DisambiguationGraphicsView (DisambiguationGraphicsView.kt:40)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            coroutineScope = (CoroutineScope) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1951908633, "CC(remember):DisambiguationGraphicsView.kt#9igjgp");
            boolean zChangedInstance4 = composerStartRestartGroup.changedInstance(coroutineScope);
            if ((i3 & 7168) == 2048) {
                z2 = true;
            } else {
                z2 = false;
            }
            z3 = zChangedInstance4 | z2;
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (!z3) {
                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.DisambiguationGraphicsViewKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DisambiguationGraphicsViewKt.DisambiguationGraphicsView$lambda$2$0(coroutineScope, onClosed);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.DisambiguationGraphicsViewKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DisambiguationGraphicsViewKt.DisambiguationGraphicsView$lambda$2$0(coroutineScope, onClosed);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            BackHandlerKt.addBackHandler(true, coroutineScope, (Function0) objRememberedValue2, composerStartRestartGroup, 6, 0);
            stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getSelectionModel().getSelectedGroupNameFlow(), null, composerStartRestartGroup, 0, 1);
            if (DisambiguationGraphicsView$lambda$3(stateCollectAsState) != null) {
                z4 = true;
            } else {
                z4 = false;
            }
            strDisambiguationGraphicsView$lambda$3 = DisambiguationGraphicsView$lambda$3(stateCollectAsState);
            if (strDisambiguationGraphicsView$lambda$3 == null) {
                strDisambiguationGraphicsView$lambda$3 = "Group";
            }
            stateCollectAsState2 = SnapshotStateKt.collectAsState(viewModel.getSelectionModel().getSelectedSubgroupNameFlow(), null, composerStartRestartGroup, 0, 1);
            if (DisambiguationGraphicsView$lambda$4(stateCollectAsState2) != null) {
                z5 = true;
            } else {
                z5 = false;
            }
            strDisambiguationGraphicsView$lambda$4 = DisambiguationGraphicsView$lambda$4(stateCollectAsState2);
            if (strDisambiguationGraphicsView$lambda$4 == null) {
                strDisambiguationGraphicsView$lambda$4 = "Subgroup";
            }
            final String str7 = strDisambiguationGraphicsView$lambda$4;
            ComposableLambda composableLambdaRememberComposableLambda7 = ComposableLambdaKt.rememberComposableLambda(-510201647, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.DisambiguationGraphicsViewKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DisambiguationGraphicsViewKt.DisambiguationGraphicsView$lambda$5(onClosed, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54);
            final String str8 = strDisambiguationGraphicsView$lambda$3;
            function2 = function6;
            function3 = function7;
            ComposableLambda composableLambdaRememberComposableLambda8 = ComposableLambdaKt.rememberComposableLambda(-1375088474, true, new Function3() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.DisambiguationGraphicsViewKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return DisambiguationGraphicsViewKt.DisambiguationGraphicsView$lambda$6(viewModel, onError, str8, z4, function2, str7, z5, function3, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54);
            composerStartRestartGroup = composerStartRestartGroup;
            ScaffoldKt.m3990ScaffoldTvnljyQ(null, composableLambdaRememberComposableLambda7, null, null, null, 0, 0L, 0L, null, composableLambdaRememberComposableLambda8, composerStartRestartGroup, 805306416, 509);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        function4 = function2;
        function5 = function3;
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.DisambiguationGraphicsViewKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DisambiguationGraphicsViewKt.DisambiguationGraphicsView$lambda$7(viewModel, function4, function5, onClosed, onError, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisambiguationGraphicsView$lambda$2$0(CoroutineScope coroutineScope, Function0 function0) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new DisambiguationGraphicsViewKt$DisambiguationGraphicsView$3$1$1(function0, null), 3, null);
        return Unit.INSTANCE;
    }

    static final Unit DisambiguationGraphicsView$lambda$5(final Function0 function0, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C64@2538L19,63@2488L83:DisambiguationGraphicsView.kt#kj1k6r");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-510201647, i, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.DisambiguationGraphicsView.<anonymous> (DisambiguationGraphicsView.kt:63)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -677508956, "CC(remember):DisambiguationGraphicsView.kt#9igjgp");
            boolean zChanged = composer.changed(function0);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.DisambiguationGraphicsViewKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DisambiguationGraphicsViewKt.DisambiguationGraphicsView$lambda$5$0$0(function0);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            JumpstartGraphicsTopBar((Function0) objRememberedValue, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisambiguationGraphicsView$lambda$5$0$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    static final Unit DisambiguationGraphicsView$lambda$6(DisambiguationGraphicsViewModel disambiguationGraphicsViewModel, final Function1 function1, String str, boolean z, Function0 function0, String str2, boolean z2, Function0 function2, PaddingValues innerPadding, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(innerPadding, "innerPadding");
        ComposerKt.sourceInformation(composer, "CN(innerPadding)68@2631L1093:DisambiguationGraphicsView.kt#kj1k6r");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(innerPadding) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1375088474, i2, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.DisambiguationGraphicsView.<anonymous> (DisambiguationGraphicsView.kt:68)");
            }
            Modifier modifierPadding = PaddingKt.padding(Modifier.INSTANCE, innerPadding);
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierPadding);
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
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 615586273, "C69@2696L1014:DisambiguationGraphicsView.kt#kj1k6r");
            Modifier modifierM1455backgroundbw27NRU$default = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierM1455backgroundbw27NRU$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, -979298558, "C77@3019L78,74@2861L236,81@3119L28,83@3169L30,84@3220L174,89@3415L226,95@3662L30:DisambiguationGraphicsView.kt#kj1k6r");
            GraphicsPageModel pageModel = disambiguationGraphicsViewModel.getPageModel();
            Modifier modifierWeight = columnScopeInstance.weight(Modifier.INSTANCE, 1.0f, false);
            ComposerKt.sourceInformationMarkerStart(composer, 1215340016, "CC(remember):DisambiguationGraphicsView.kt#9igjgp");
            boolean zChanged = composer.changed(function1);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.DisambiguationGraphicsViewKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DisambiguationGraphicsViewKt.DisambiguationGraphicsView$lambda$6$0$0$0$0(function1, (Exception) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            HorizontalPagerWithDotsIndicatorScreenKt.HorizontalPagerWithDotsIndicatorScreen(pageModel, modifierWeight, (Function1) objRememberedValue, composer, 0, 0);
            DividerKt.m3623Divider9IZ8Weo(null, 0.0f, ColorKt.getDividerGrey(), composer, 384, 3);
            SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(20.0f)), composer, 6);
            GroupSelectionView(str, z, function0, false, composer, 0, 8);
            GroupSelectionView(str2, z2, function2, true, composer, 3072, 0);
            SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(40.0f)), composer, 6);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisambiguationGraphicsView$lambda$6$0$0$0$0(Function1 function1, Exception error) {
        Intrinsics.checkNotNullParameter(error, "error");
        function1.invoke(error);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0077  */
    /* JADX WARN: Code duplicated, block: B:39:0x0079  */
    /* JADX WARN: Code duplicated, block: B:42:0x0082 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x0084  */
    /* JADX WARN: Code duplicated, block: B:46:0x008b  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:52:0x0108  */
    /* JADX WARN: Code duplicated, block: B:55:0x0128  */
    /* JADX WARN: Code duplicated, block: B:58:0x014c  */
    /* JADX WARN: Code duplicated, block: B:61:0x016d  */
    /* JADX WARN: Code duplicated, block: B:68:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:71:0x01db  */
    /* JADX WARN: Code duplicated, block: B:76:0x0202  */
    /* JADX WARN: Code duplicated, block: B:79:0x0243  */
    /* JADX WARN: Code duplicated, block: B:80:0x0247  */
    /* JADX WARN: Code duplicated, block: B:83:0x0252  */
    /* JADX WARN: Code duplicated, block: B:85:? A[RETURN, SYNTHETIC] */
    public static final void GroupSelectionView(final String selectedText, final boolean z, final Function0<Unit> bottomSheetSelectCallback, boolean z2, Composer composer, final int i, final int i2) {
        int i3;
        final boolean z3;
        boolean z4;
        boolean z5;
        Composer composer2;
        boolean z6;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Density density;
        Object objRememberedValue;
        final Measurer2 measurer2;
        Object objRememberedValue2;
        final ConstraintLayoutScope constraintLayoutScope;
        Object objRememberedValue3;
        final MutableState mutableState;
        Object objRememberedValue4;
        final ConstraintSetForInlineDsl constraintSetForInlineDsl;
        Object objRememberedValue5;
        MutableState mutableState2;
        boolean zChangedInstance;
        final MutableState mutableState3;
        MeasurePolicy measurePolicy;
        Object objRememberedValue6;
        boolean zChangedInstance2;
        Object objRememberedValue7;
        Intrinsics.checkNotNullParameter(selectedText, "selectedText");
        Intrinsics.checkNotNullParameter(bottomSheetSelectCallback, "bottomSheetSelectCallback");
        Composer composerStartRestartGroup = composer.startRestartGroup(1637869586);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(GroupSelectionView)N(selectedText,isGroupSelected,bottomSheetSelectCallback,isSubgroup)109@3919L3721:DisambiguationGraphicsView.kt#kj1k6r");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(selectedText) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            z3 = z;
            i3 |= composerStartRestartGroup.changed(z3) ? 32 : 16;
        } else {
            z3 = z;
        }
        if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(bottomSheetSelectCallback) ? 256 : 128;
        }
        int i4 = i2 & 8;
        if (i4 == 0) {
            if ((i & 3072) == 0) {
                z4 = z2;
                i3 |= composerStartRestartGroup.changed(z4) ? 2048 : 1024;
            }
            if ((i3 & 1171) != 1170) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z5, i3 & 1)) {
                if (i4 != 0) {
                    z4 = false;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1637869586, i3, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.GroupSelectionView (DisambiguationGraphicsView.kt:108)");
                }
                Modifier modifierM2045paddingVpY3zN4 = PaddingKt.m2045paddingVpY3zN4(Modifier.INSTANCE, Dp.m9424constructorimpl(17.0f), Dp.m9424constructorimpl(20.0f));
                composerStartRestartGroup.startReplaceGroup(-1003410150);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ConstraintLayout)P(3,4!1,2)414@18758L7,415@18785L31,416@18833L36,417@18904L34,418@18963L45,419@19034L53,421@19113L1030,445@20172L288,454@20553L33,456@20645L729,453@20495L885:ConstraintLayout.kt#fysre8");
                composerStartRestartGroup.startReplaceGroup(212064437);
                ComposerKt.sourceInformation(composerStartRestartGroup, "359@16265L33,360@16347L33,361@16401L70,362@16501L53,363@16587L101,366@16711L54,368@16821L1432,399@18263L441");
                composerStartRestartGroup.endReplaceGroup();
                ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume = composerStartRestartGroup.consume(localDensity);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                density = (Density) objConsume;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212145252, "CC(remember):ConstraintLayout.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Measurer2(density);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                measurer2 = (Measurer2) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212146793, "CC(remember):ConstraintLayout.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new ConstraintLayoutScope();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                constraintLayoutScope = (ConstraintLayoutScope) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212149063, "CC(remember):ConstraintLayout.kt#9igjgp");
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                mutableState = (MutableState) objRememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212150962, "CC(remember):ConstraintLayout.kt#9igjgp");
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new ConstraintSetForInlineDsl(constraintLayoutScope);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                constraintSetForInlineDsl = (ConstraintSetForInlineDsl) objRememberedValue4;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212153242, "CC(remember):ConstraintLayout.kt#9igjgp");
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = SnapshotStateKt.mutableStateOf(Unit.INSTANCE, SnapshotStateKt.neverEqualPolicy());
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                mutableState2 = (MutableState) objRememberedValue5;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212156747, "CC(remember):ConstraintLayout.kt#9igjgp");
                zChangedInstance = composerStartRestartGroup.changedInstance(measurer2) | composerStartRestartGroup.changed(257);
                Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    mutableState3 = mutableState2;
                    final int i5 = 257;
                    measurePolicy = new MeasurePolicy() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.DisambiguationGraphicsViewKt$GroupSelectionView$$inlined$ConstraintLayout$2
                        @Override // androidx.compose.ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: measure-3p2s80s */
                        public final MeasureResult mo1232measure3p2s80s(MeasureScope measureScope, final List<? extends Measurable> list, long j) {
                            final LinkedHashMap linkedHashMap = new LinkedHashMap();
                            mutableState3.getValue();
                            long jM9824performMeasureDjhGOtQ = measurer2.m9824performMeasureDjhGOtQ(j, measureScope.getLayoutDirection(), constraintSetForInlineDsl, list, linkedHashMap, i5);
                            mutableState.getValue();
                            int iM9595getWidthimpl = IntSize.m9595getWidthimpl(jM9824performMeasureDjhGOtQ);
                            int iM9594getHeightimpl = IntSize.m9594getHeightimpl(jM9824performMeasureDjhGOtQ);
                            final Measurer2 measurer3 = measurer2;
                            return MeasureScope.layout$default(measureScope, iM9595getWidthimpl, iM9594getHeightimpl, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.DisambiguationGraphicsViewKt$GroupSelectionView$$inlined$ConstraintLayout$2.1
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
                    composerStartRestartGroup.updateRememberedValue(measurePolicy);
                } else {
                    mutableState3 = mutableState2;
                    measurePolicy = objRememberedValue8;
                }
                MeasurePolicy measurePolicy2 = (MeasurePolicy) measurePolicy;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212189893, "CC(remember):ConstraintLayout.kt#9igjgp");
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = (Function0) new Function0<Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.DisambiguationGraphicsViewKt$GroupSelectionView$$inlined$ConstraintLayout$3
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
                            MutableState mutableState4 = mutableState;
                            mutableState4.setValue(Boolean.valueOf(!((Boolean) mutableState4.getValue()).booleanValue()));
                            constraintSetForInlineDsl.setKnownDirty(true);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                final Function0 function0 = (Function0) objRememberedValue6;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212201830, "CC(remember):ConstraintLayout.kt#9igjgp");
                zChangedInstance2 = composerStartRestartGroup.changedInstance(measurer2);
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance2 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue7 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.DisambiguationGraphicsViewKt$GroupSelectionView$$inlined$ConstraintLayout$4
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
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifierSemantics$default = SemanticsModifierKt.semantics$default(modifierM2045paddingVpY3zN4, false, (Function1) objRememberedValue7, 1, null);
                final boolean z7 = z4;
                final MutableState mutableState4 = mutableState3;
                z6 = z7;
                ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1200550679, true, new Function2<Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.DisambiguationGraphicsViewKt$GroupSelectionView$$inlined$ConstraintLayout$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                        invoke(composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i6) {
                        ComposerKt.sourceInformation(composer3, "C462@20987L9,467@21322L28:ConstraintLayout.kt#fysre8");
                        if ((i6 & 3) != 2 || !composer3.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1200550679, i6, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:459)");
                            }
                            mutableState4.setValue(Unit.INSTANCE);
                            int helpersHashCode = constraintLayoutScope.getHelpersHashCode();
                            constraintLayoutScope.reset();
                            ConstraintLayoutScope constraintLayoutScope2 = constraintLayoutScope;
                            composer3.startReplaceGroup(2049507061);
                            ComposerKt.sourceInformation(composer3, "C119@4397L62,112@4081L379,132@4814L116,137@4991L34,126@4588L20,124@4510L2525,188@7187L48,192@7391L229,186@7094L540:DisambiguationGraphicsView.kt#kj1k6r");
                            ConstraintLayoutScope.ConstrainedLayoutReferences constrainedLayoutReferencesCreateRefs = constraintLayoutScope2.createRefs();
                            ConstrainedLayoutReference constrainedLayoutReferenceComponent1 = constrainedLayoutReferencesCreateRefs.component1();
                            ConstrainedLayoutReference constrainedLayoutReferenceComponent2 = constrainedLayoutReferencesCreateRefs.component2();
                            ConstrainedLayoutReference constrainedLayoutReferenceComponent3 = constrainedLayoutReferencesCreateRefs.component3();
                            String str = z7 ? "Subgroup" : "Group";
                            long primaryBlue = ColorKt.getPrimaryBlue();
                            long sp = TextUnitKt.getSp(11);
                            Modifier modifierM1455backgroundbw27NRU$default = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(AlphaKt.alpha(Modifier.INSTANCE, z3 ? 1.0f : 0.0f), 0.0f, 1, null), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null);
                            ComposerKt.sourceInformationMarkerStart(composer3, -903709465, "CC(remember):DisambiguationGraphicsView.kt#9igjgp");
                            Object objRememberedValue9 = composer3.rememberedValue();
                            if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue9 = (Function1) DisambiguationGraphicsViewKt$GroupSelectionView$1$1$1.INSTANCE;
                                composer3.updateRememberedValue(objRememberedValue9);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            TextKt.m3238Text4IGK_g(str, constraintLayoutScope2.constrainAs(modifierM1455backgroundbw27NRU$default, constrainedLayoutReferenceComponent1, (Function1) objRememberedValue9), primaryBlue, sp, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 3456, 0, 131056);
                            Modifier modifierM1455backgroundbw27NRU$default2 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null);
                            ComposerKt.sourceInformationMarkerStart(composer3, -903696067, "CC(remember):DisambiguationGraphicsView.kt#9igjgp");
                            boolean zChanged = composer3.changed(constrainedLayoutReferenceComponent1);
                            Object objRememberedValue10 = composer3.rememberedValue();
                            if (zChanged || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue10 = (Function1) new DisambiguationGraphicsViewKt$GroupSelectionView$1$2$1(constrainedLayoutReferenceComponent1);
                                composer3.updateRememberedValue(objRememberedValue10);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            Modifier modifierConstrainAs = constraintLayoutScope2.constrainAs(modifierM1455backgroundbw27NRU$default2, constrainedLayoutReferenceComponent2, (Function1) objRememberedValue10);
                            TextStyle textStyle = new TextStyle(ColorResources_androidKt.colorResource(R.color.primaryText, composer3, 0), TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null);
                            String str2 = selectedText;
                            ComposerKt.sourceInformationMarkerStart(composer3, -903703395, "CC(remember):DisambiguationGraphicsView.kt#9igjgp");
                            Object objRememberedValue11 = composer3.rememberedValue();
                            if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue11 = (Function1) DisambiguationGraphicsViewKt$GroupSelectionView$1$3$1.INSTANCE;
                                composer3.updateRememberedValue(objRememberedValue11);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            BasicTextFieldKt.BasicTextField(str2, (Function1<? super String, Unit>) objRememberedValue11, modifierConstrainAs, false, false, textStyle, (KeyboardOptions) null, (KeyboardActions) null, false, 2, 0, (VisualTransformation) null, (Function1<? super TextLayoutResult, Unit>) null, (MutableInteractionSource) null, (Brush) null, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) ComposableSingletons$DisambiguationGraphicsViewKt.INSTANCE.getLambda$1306623782$androidApp(), composer3, 805309488, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 32208);
                            ButtonColors buttonColorsM3349buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m3349buttonColorsro_MJ88(Color.INSTANCE.m6622getTransparent0d7_KjU(), 0L, 0L, 0L, composer3, (ButtonDefaults.$stable << 12) | 6, 14);
                            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(BackgroundKt.m1455backgroundbw27NRU$default(Modifier.INSTANCE, Color.INSTANCE.m6622getTransparent0d7_KjU(), null, 2, null), 0.0f, 1, null);
                            ComposerKt.sourceInformationMarkerStart(composer3, -903613490, "CC(remember):DisambiguationGraphicsView.kt#9igjgp");
                            boolean zChanged2 = composer3.changed(constrainedLayoutReferenceComponent2);
                            Object objRememberedValue12 = composer3.rememberedValue();
                            if (zChanged2 || objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue12 = (Function1) new DisambiguationGraphicsViewKt$GroupSelectionView$1$4$1(constrainedLayoutReferenceComponent2);
                                composer3.updateRememberedValue(objRememberedValue12);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ButtonKt.Button(bottomSheetSelectCallback, constraintLayoutScope2.constrainAs(modifierFillMaxWidth$default, constrainedLayoutReferenceComponent3, (Function1) objRememberedValue12), false, null, buttonColorsM3349buttonColorsro_MJ88, null, null, null, null, ComposableSingletons$DisambiguationGraphicsViewKt.INSTANCE.getLambda$1361172889$androidApp(), composer3, 805306368, 492);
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
                        composer3.skipToGroupEnd();
                    }
                }, composerStartRestartGroup, 54);
                composer2 = composerStartRestartGroup;
                LayoutKt.MultiMeasureLayout(modifierSemantics$default, composableLambdaRememberComposableLambda, measurePolicy2, composer2, 48, 0);
                composer2.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                z6 = z4;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final boolean z8 = z6;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.DisambiguationGraphicsViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return DisambiguationGraphicsViewKt.GroupSelectionView$lambda$1(selectedText, z, bottomSheetSelectCallback, z8, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        z4 = z2;
        if ((i3 & 1171) != 1170) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (composerStartRestartGroup.shouldExecute(z5, i3 & 1)) {
            if (i4 != 0) {
                z4 = false;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1637869586, i3, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.GroupSelectionView (DisambiguationGraphicsView.kt:108)");
            }
            Modifier modifierM2045paddingVpY3zN5 = PaddingKt.m2045paddingVpY3zN4(Modifier.INSTANCE, Dp.m9424constructorimpl(17.0f), Dp.m9424constructorimpl(20.0f));
            composerStartRestartGroup.startReplaceGroup(-1003410150);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ConstraintLayout)P(3,4!1,2)414@18758L7,415@18785L31,416@18833L36,417@18904L34,418@18963L45,419@19034L53,421@19113L1030,445@20172L288,454@20553L33,456@20645L729,453@20495L885:ConstraintLayout.kt#fysre8");
            composerStartRestartGroup.startReplaceGroup(212064437);
            ComposerKt.sourceInformation(composerStartRestartGroup, "359@16265L33,360@16347L33,361@16401L70,362@16501L53,363@16587L101,366@16711L54,368@16821L1432,399@18263L441");
            composerStartRestartGroup.endReplaceGroup();
            ProvidableCompositionLocal<Density> localDensity2 = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localDensity2);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            density = (Density) objConsume2;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212145252, "CC(remember):ConstraintLayout.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Measurer2(density);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            measurer2 = (Measurer2) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212146793, "CC(remember):ConstraintLayout.kt#9igjgp");
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new ConstraintLayoutScope();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            constraintLayoutScope = (ConstraintLayoutScope) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212149063, "CC(remember):ConstraintLayout.kt#9igjgp");
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            mutableState = (MutableState) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212150962, "CC(remember):ConstraintLayout.kt#9igjgp");
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new ConstraintSetForInlineDsl(constraintLayoutScope);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            constraintSetForInlineDsl = (ConstraintSetForInlineDsl) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212153242, "CC(remember):ConstraintLayout.kt#9igjgp");
            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt.mutableStateOf(Unit.INSTANCE, SnapshotStateKt.neverEqualPolicy());
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            mutableState2 = (MutableState) objRememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212156747, "CC(remember):ConstraintLayout.kt#9igjgp");
            zChangedInstance = composerStartRestartGroup.changedInstance(measurer2) | composerStartRestartGroup.changed(257);
            Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance) {
                mutableState3 = mutableState2;
                final int i6 = 257;
                measurePolicy = new MeasurePolicy() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.DisambiguationGraphicsViewKt$GroupSelectionView$$inlined$ConstraintLayout$2
                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: measure-3p2s80s */
                    public final MeasureResult mo1232measure3p2s80s(MeasureScope measureScope, final List list, long j) {
                        final Map linkedHashMap = new LinkedHashMap();
                        mutableState3.getValue();
                        long jM9824performMeasureDjhGOtQ = measurer2.m9824performMeasureDjhGOtQ(j, measureScope.getLayoutDirection(), constraintSetForInlineDsl, list, linkedHashMap, i6);
                        mutableState.getValue();
                        int iM9595getWidthimpl = IntSize.m9595getWidthimpl(jM9824performMeasureDjhGOtQ);
                        int iM9594getHeightimpl = IntSize.m9594getHeightimpl(jM9824performMeasureDjhGOtQ);
                        final Measurer2 measurer3 = measurer2;
                        return MeasureScope.layout$default(measureScope, iM9595getWidthimpl, iM9594getHeightimpl, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.DisambiguationGraphicsViewKt$GroupSelectionView$$inlined$ConstraintLayout$2.1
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
                composerStartRestartGroup.updateRememberedValue(measurePolicy);
            } else {
                mutableState3 = mutableState2;
                final int i7 = 257;
                measurePolicy = new MeasurePolicy() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.DisambiguationGraphicsViewKt$GroupSelectionView$$inlined$ConstraintLayout$2
                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: measure-3p2s80s */
                    public final MeasureResult mo1232measure3p2s80s(MeasureScope measureScope, final List list, long j) {
                        final Map linkedHashMap = new LinkedHashMap();
                        mutableState3.getValue();
                        long jM9824performMeasureDjhGOtQ = measurer2.m9824performMeasureDjhGOtQ(j, measureScope.getLayoutDirection(), constraintSetForInlineDsl, list, linkedHashMap, i7);
                        mutableState.getValue();
                        int iM9595getWidthimpl = IntSize.m9595getWidthimpl(jM9824performMeasureDjhGOtQ);
                        int iM9594getHeightimpl = IntSize.m9594getHeightimpl(jM9824performMeasureDjhGOtQ);
                        final Measurer2 measurer3 = measurer2;
                        return MeasureScope.layout$default(measureScope, iM9595getWidthimpl, iM9594getHeightimpl, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.DisambiguationGraphicsViewKt$GroupSelectionView$$inlined$ConstraintLayout$2.1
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
                composerStartRestartGroup.updateRememberedValue(measurePolicy);
            }
            MeasurePolicy measurePolicy3 = (MeasurePolicy) measurePolicy;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212189893, "CC(remember):ConstraintLayout.kt#9igjgp");
            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = (Function0) new Function0<Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.DisambiguationGraphicsViewKt$GroupSelectionView$$inlined$ConstraintLayout$3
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
                        MutableState mutableState5 = mutableState;
                        mutableState5.setValue(Boolean.valueOf(!((Boolean) mutableState5.getValue()).booleanValue()));
                        constraintSetForInlineDsl.setKnownDirty(true);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            final Function0 function1 = (Function0) objRememberedValue6;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 212201830, "CC(remember):ConstraintLayout.kt#9igjgp");
            zChangedInstance2 = composerStartRestartGroup.changedInstance(measurer2);
            objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2) {
                objRememberedValue7 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.DisambiguationGraphicsViewKt$GroupSelectionView$$inlined$ConstraintLayout$4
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
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            } else {
                objRememberedValue7 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.DisambiguationGraphicsViewKt$GroupSelectionView$$inlined$ConstraintLayout$4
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
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierSemantics$default2 = SemanticsModifierKt.semantics$default(modifierM2045paddingVpY3zN5, false, (Function1) objRememberedValue7, 1, null);
            final boolean z9 = z4;
            final MutableState mutableState5 = mutableState3;
            z6 = z9;
            ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(1200550679, true, new Function2<Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.DisambiguationGraphicsViewKt$GroupSelectionView$$inlined$ConstraintLayout$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i8) {
                    ComposerKt.sourceInformation(composer3, "C462@20987L9,467@21322L28:ConstraintLayout.kt#fysre8");
                    if ((i8 & 3) != 2 || !composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1200550679, i8, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:459)");
                        }
                        mutableState5.setValue(Unit.INSTANCE);
                        int helpersHashCode = constraintLayoutScope.getHelpersHashCode();
                        constraintLayoutScope.reset();
                        ConstraintLayoutScope constraintLayoutScope2 = constraintLayoutScope;
                        composer3.startReplaceGroup(2049507061);
                        ComposerKt.sourceInformation(composer3, "C119@4397L62,112@4081L379,132@4814L116,137@4991L34,126@4588L20,124@4510L2525,188@7187L48,192@7391L229,186@7094L540:DisambiguationGraphicsView.kt#kj1k6r");
                        ConstraintLayoutScope.ConstrainedLayoutReferences constrainedLayoutReferencesCreateRefs = constraintLayoutScope2.createRefs();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent1 = constrainedLayoutReferencesCreateRefs.component1();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent2 = constrainedLayoutReferencesCreateRefs.component2();
                        ConstrainedLayoutReference constrainedLayoutReferenceComponent3 = constrainedLayoutReferencesCreateRefs.component3();
                        String str = z9 ? "Subgroup" : "Group";
                        long primaryBlue = ColorKt.getPrimaryBlue();
                        long sp = TextUnitKt.getSp(11);
                        Modifier modifierM1455backgroundbw27NRU$default = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(AlphaKt.alpha(Modifier.INSTANCE, z3 ? 1.0f : 0.0f), 0.0f, 1, null), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null);
                        ComposerKt.sourceInformationMarkerStart(composer3, -903709465, "CC(remember):DisambiguationGraphicsView.kt#9igjgp");
                        Object objRememberedValue10 = composer3.rememberedValue();
                        if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue10 = (Function1) DisambiguationGraphicsViewKt$GroupSelectionView$1$1$1.INSTANCE;
                            composer3.updateRememberedValue(objRememberedValue10);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        TextKt.m3238Text4IGK_g(str, constraintLayoutScope2.constrainAs(modifierM1455backgroundbw27NRU$default, constrainedLayoutReferenceComponent1, (Function1) objRememberedValue10), primaryBlue, sp, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 3456, 0, 131056);
                        Modifier modifierM1455backgroundbw27NRU$default2 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null);
                        ComposerKt.sourceInformationMarkerStart(composer3, -903696067, "CC(remember):DisambiguationGraphicsView.kt#9igjgp");
                        boolean zChanged = composer3.changed(constrainedLayoutReferenceComponent1);
                        Object objRememberedValue11 = composer3.rememberedValue();
                        if (zChanged || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue11 = (Function1) new DisambiguationGraphicsViewKt$GroupSelectionView$1$2$1(constrainedLayoutReferenceComponent1);
                            composer3.updateRememberedValue(objRememberedValue11);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        Modifier modifierConstrainAs = constraintLayoutScope2.constrainAs(modifierM1455backgroundbw27NRU$default2, constrainedLayoutReferenceComponent2, (Function1) objRememberedValue11);
                        TextStyle textStyle = new TextStyle(ColorResources_androidKt.colorResource(R.color.primaryText, composer3, 0), TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null);
                        String str2 = selectedText;
                        ComposerKt.sourceInformationMarkerStart(composer3, -903703395, "CC(remember):DisambiguationGraphicsView.kt#9igjgp");
                        Object objRememberedValue12 = composer3.rememberedValue();
                        if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue12 = (Function1) DisambiguationGraphicsViewKt$GroupSelectionView$1$3$1.INSTANCE;
                            composer3.updateRememberedValue(objRememberedValue12);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        BasicTextFieldKt.BasicTextField(str2, (Function1<? super String, Unit>) objRememberedValue12, modifierConstrainAs, false, false, textStyle, (KeyboardOptions) null, (KeyboardActions) null, false, 2, 0, (VisualTransformation) null, (Function1<? super TextLayoutResult, Unit>) null, (MutableInteractionSource) null, (Brush) null, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) ComposableSingletons$DisambiguationGraphicsViewKt.INSTANCE.getLambda$1306623782$androidApp(), composer3, 805309488, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 32208);
                        ButtonColors buttonColorsM3349buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m3349buttonColorsro_MJ88(Color.INSTANCE.m6622getTransparent0d7_KjU(), 0L, 0L, 0L, composer3, (ButtonDefaults.$stable << 12) | 6, 14);
                        Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(BackgroundKt.m1455backgroundbw27NRU$default(Modifier.INSTANCE, Color.INSTANCE.m6622getTransparent0d7_KjU(), null, 2, null), 0.0f, 1, null);
                        ComposerKt.sourceInformationMarkerStart(composer3, -903613490, "CC(remember):DisambiguationGraphicsView.kt#9igjgp");
                        boolean zChanged2 = composer3.changed(constrainedLayoutReferenceComponent2);
                        Object objRememberedValue13 = composer3.rememberedValue();
                        if (zChanged2 || objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue13 = (Function1) new DisambiguationGraphicsViewKt$GroupSelectionView$1$4$1(constrainedLayoutReferenceComponent2);
                            composer3.updateRememberedValue(objRememberedValue13);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ButtonKt.Button(bottomSheetSelectCallback, constraintLayoutScope2.constrainAs(modifierFillMaxWidth$default, constrainedLayoutReferenceComponent3, (Function1) objRememberedValue13), false, null, buttonColorsM3349buttonColorsro_MJ88, null, null, null, null, ComposableSingletons$DisambiguationGraphicsViewKt.INSTANCE.getLambda$1361172889$androidApp(), composer3, 805306368, 492);
                        composer3.endReplaceGroup();
                        if (constraintLayoutScope.getHelpersHashCode() != helpersHashCode) {
                            EffectsKt.SideEffect(function1, composer3, 6);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    composer3.skipToGroupEnd();
                }
            }, composerStartRestartGroup, 54);
            composer2 = composerStartRestartGroup;
            LayoutKt.MultiMeasureLayout(modifierSemantics$default2, composableLambdaRememberComposableLambda2, measurePolicy3, composer2, 48, 0);
            composer2.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            z6 = z4;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final boolean z10 = z6;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.DisambiguationGraphicsViewKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DisambiguationGraphicsViewKt.GroupSelectionView$lambda$1(selectedText, z, bottomSheetSelectCallback, z10, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void JumpstartGraphicsTopBar(final Function0<Unit> onDone, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(onDone, "onDone");
        Composer composerStartRestartGroup = composer.startRestartGroup(596189524);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(JumpstartGraphicsTopBar)N(onDone)218@8106L338,230@8477L105,206@7752L832:DisambiguationGraphicsView.kt#kj1k6r");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(onDone) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(596189524, i2, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.JumpstartGraphicsTopBar (DisambiguationGraphicsView.kt:206)");
            }
            composer2 = composerStartRestartGroup;
            AppBarKt.m3308CenterAlignedTopAppBarGHTll3U(ComposableSingletons$DisambiguationGraphicsViewKt.INSTANCE.m11341getLambda$1868186567$androidApp(), null, null, ComposableLambdaKt.rememberComposableLambda(-430441116, true, new Function3() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.DisambiguationGraphicsViewKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return DisambiguationGraphicsViewKt.JumpstartGraphicsTopBar$lambda$0(onDone, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), 0.0f, null, TopAppBarDefaults.INSTANCE.m4512topAppBarColors5tl4gsc(Color.INSTANCE.m6624getWhite0d7_KjU(), Color.INSTANCE.m6624getWhite0d7_KjU(), 0L, 0L, 0L, 0L, composer2, (TopAppBarDefaults.$stable << 18) | 54, 60), null, composer2, 3078, 182);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.DisambiguationGraphicsViewKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DisambiguationGraphicsViewKt.JumpstartGraphicsTopBar$lambda$1(onDone, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit JumpstartGraphicsTopBar$lambda$0(final Function0 function0, RowScope CenterAlignedTopAppBar, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(CenterAlignedTopAppBar, "$this$CenterAlignedTopAppBar");
        ComposerKt.sourceInformation(composer, "C227@8416L12,219@8143L295:DisambiguationGraphicsView.kt#kj1k6r");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-430441116, i, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.JumpstartGraphicsTopBar.<anonymous> (DisambiguationGraphicsView.kt:219)");
            }
            long primaryBlue = ColorKt.getPrimaryBlue();
            long sp = TextUnitKt.getSp(16);
            FontWeight semiBold = FontWeight.INSTANCE.getSemiBold();
            long sp2 = TextUnitKt.getSp(1);
            Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, Dp.m9424constructorimpl(16.0f), 0.0f, 11, null);
            ComposerKt.sourceInformationMarkerStart(composer, -1337042128, "CC(remember):DisambiguationGraphicsView.kt#9igjgp");
            boolean zChanged = composer.changed(function0);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.views.DisambiguationGraphicsViewKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DisambiguationGraphicsViewKt.JumpstartGraphicsTopBar$lambda$0$0$0(function0);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            androidx.compose.material3.TextKt.m4297TextNvy7gAk(ChecklistActions.Complete, ClickableKt.m1490clickableoSLSa3U$default(modifierM2048paddingqDBjuR0$default, false, null, null, null, (Function0) objRememberedValue, 15, null), primaryBlue, null, sp, null, semiBold, null, sp2, null, null, 0L, 0, false, 0, 0, null, null, composer, 102261126, 0, 261800);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit JumpstartGraphicsTopBar$lambda$0$0$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    private static final String DisambiguationGraphicsView$lambda$3(State<String> state) {
        return state.getValue();
    }

    private static final String DisambiguationGraphicsView$lambda$4(State<String> state) {
        return state.getValue();
    }
}
