package com.cccis.cccone.views.workFile.areas.jumpstart;

import androidx.activity.compose.BackHandlerKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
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
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.views.workFile.areas.jumpstart.loading.IJumpstartPoiSelectViewModel;
import com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartPoiSelectViewKt;
import com.cccis.cccone.views.workFile.areas.jumpstart.loading.JumpstartPoiSelectViewModel;
import com.cccis.cccone.views.workFile.areas.jumpstart.loading.PoiSelectionSource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JumpstartPoiSelectDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aU\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00072\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0001\u0018\u00010\nH\u0007¢\u0006\u0002\u0010\f\u001a\r\u0010\r\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u000e¨\u0006\u000f"}, d2 = {"JumpstartPoiSelectDialog", "", "viewModel", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/loading/IJumpstartPoiSelectViewModel;", "validationError", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/JumpStartValidationMessage;", "bottomSheetSelectCallback", "Lkotlin/Function0;", "onCancelPoiCallback", "onConfirmPoiCallback", "Lkotlin/Function1;", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/loading/PoiSelectionSource;", "(Lcom/cccis/cccone/views/workFile/areas/jumpstart/loading/IJumpstartPoiSelectViewModel;Lcom/cccis/cccone/views/workFile/areas/jumpstart/JumpStartValidationMessage;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "Preview_JumpstartPoiSelectDialog", "(Landroidx/compose/runtime/Composer;I)V", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class JumpstartPoiSelectDialogKt {
    static final Unit JumpstartPoiSelectDialog$lambda$7(IJumpstartPoiSelectViewModel iJumpstartPoiSelectViewModel, JumpStartValidationMessage jumpStartValidationMessage, Function0 function0, Function0 function1, Function1 function2, int i, int i2, Composer composer, int i3) {
        JumpstartPoiSelectDialog(iJumpstartPoiSelectViewModel, jumpStartValidationMessage, function0, function1, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit Preview_JumpstartPoiSelectDialog$lambda$1(int i, Composer composer, int i2) {
        Preview_JumpstartPoiSelectDialog(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x007f  */
    /* JADX WARN: Code duplicated, block: B:41:0x0082  */
    /* JADX WARN: Code duplicated, block: B:43:0x0086  */
    /* JADX WARN: Code duplicated, block: B:45:0x008e  */
    /* JADX WARN: Code duplicated, block: B:46:0x0091  */
    /* JADX WARN: Code duplicated, block: B:51:0x009f  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:55:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:58:0x00af  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:64:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:70:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:71:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:74:0x0102  */
    /* JADX WARN: Code duplicated, block: B:76:0x010a  */
    /* JADX WARN: Code duplicated, block: B:79:0x0126  */
    /* JADX WARN: Code duplicated, block: B:81:0x0149  */
    /* JADX WARN: Code duplicated, block: B:83:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:86:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:88:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:91:0x01df  */
    /* JADX WARN: Code duplicated, block: B:93:? A[RETURN, SYNTHETIC] */
    public static final void JumpstartPoiSelectDialog(final IJumpstartPoiSelectViewModel viewModel, final JumpStartValidationMessage validationError, final Function0<Unit> bottomSheetSelectCallback, Function0<Unit> function0, Function1<? super PoiSelectionSource, Unit> function1, Composer composer, final int i, final int i2) {
        int i3;
        Function0<Unit> function2;
        int i4;
        Function1<? super PoiSelectionSource, Unit> function3;
        int i5;
        boolean z;
        Composer composer2;
        final Function0<Unit> function4;
        final Function1<? super PoiSelectionSource, Unit> function5;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        final Function0<Unit> function6;
        final Function1<? super PoiSelectionSource, Unit> function7;
        Object objRememberedValue;
        final MutableState mutableState;
        final State stateCollectAsState;
        boolean z2;
        Object objRememberedValue2;
        Composer composer3;
        Function0<Unit> function8;
        Object objRememberedValue3;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(validationError, "validationError");
        Intrinsics.checkNotNullParameter(bottomSheetSelectCallback, "bottomSheetSelectCallback");
        Composer composerStartRestartGroup = composer.startRestartGroup(-997264328);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(JumpstartPoiSelectDialog)N(viewModel,validationError,bottomSheetSelectCallback,onCancelPoiCallback,onConfirmPoiCallback)44@2049L33,45@2136L16,47@2170L83,47@2158L95:JumpstartPoiSelectDialog.kt#42i2qw");
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? composerStartRestartGroup.changed(viewModel) : composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(validationError) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(bottomSheetSelectCallback) ? 256 : 128;
        }
        int i6 = i2 & 8;
        if (i6 == 0) {
            if ((i & 3072) == 0) {
                function2 = function0;
                i3 |= composerStartRestartGroup.changedInstance(function2) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    function3 = function1;
                    if (composerStartRestartGroup.changedInstance(function3)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                    i3 |= i5;
                }
                if ((i3 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                    composerStartRestartGroup.skipToGroupEnd();
                    composer2 = composerStartRestartGroup;
                    function4 = function2;
                    function5 = function3;
                } else {
                    if (i6 != 0) {
                        function6 = null;
                    } else {
                        function6 = function2;
                    }
                    if (i4 != 0) {
                        function7 = null;
                    } else {
                        function7 = function3;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-997264328, i3, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartPoiSelectDialog (JumpstartPoiSelectDialog.kt:43)");
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -593302279, "CC(remember):JumpstartPoiSelectDialog.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableState = (MutableState) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getSelectedPoiStateFlow(), null, composerStartRestartGroup, 0, 1);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -593298357, "CC(remember):JumpstartPoiSelectDialog.kt#9igjgp");
                    if ((i3 & 7168) == 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!z2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartPoiSelectDialogKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return JumpstartPoiSelectDialogKt.JumpstartPoiSelectDialog$lambda$1$0(mutableState, function6);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    BackHandlerKt.BackHandler(false, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 1);
                    if (((Boolean) mutableState.getValue()).booleanValue()) {
                        composerStartRestartGroup.startReplaceGroup(-1212183186);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "55@2382L2,79@3369L379,89@3778L904,56@2406L686,73@3113L226,53@2296L2396");
                        long jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -593291654, "CC(remember):JumpstartPoiSelectDialog.kt#9igjgp");
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartPoiSelectDialogKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        function8 = function6;
                        AndroidAlertDialog_androidKt.m3291AlertDialogOix01E0((Function0) objRememberedValue3, ComposableLambdaKt.rememberComposableLambda(948960197, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartPoiSelectDialogKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return JumpstartPoiSelectDialogKt.JumpstartPoiSelectDialog$lambda$3(function6, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(1287463367, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartPoiSelectDialogKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return JumpstartPoiSelectDialogKt.JumpstartPoiSelectDialog$lambda$4(stateCollectAsState, viewModel, function7, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(1625966537, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartPoiSelectDialogKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return JumpstartPoiSelectDialogKt.JumpstartPoiSelectDialog$lambda$5(validationError, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1795218122, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartPoiSelectDialogKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return JumpstartPoiSelectDialogKt.JumpstartPoiSelectDialog$lambda$6(viewModel, bottomSheetSelectCallback, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), null, jM6624getWhite0d7_KjU, 0L, 0L, 0L, 0.0f, null, composerStartRestartGroup, 102435894, 0, 16020);
                        composer3 = composerStartRestartGroup;
                        composer3.endReplaceGroup();
                    } else {
                        composer3 = composerStartRestartGroup;
                        function8 = function6;
                        composer3.startReplaceGroup(-1209874678);
                        composer3.endReplaceGroup();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    composer2 = composer3;
                    function5 = function7;
                    function4 = function8;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartPoiSelectDialogKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return JumpstartPoiSelectDialogKt.JumpstartPoiSelectDialog$lambda$7(viewModel, validationError, bottomSheetSelectCallback, function4, function5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            function3 = function1;
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                composerStartRestartGroup.skipToGroupEnd();
                composer2 = composerStartRestartGroup;
                function4 = function2;
                function5 = function3;
            } else {
                if (i6 != 0) {
                    function6 = null;
                } else {
                    function6 = function2;
                }
                if (i4 != 0) {
                    function7 = null;
                } else {
                    function7 = function3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-997264328, i3, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartPoiSelectDialog (JumpstartPoiSelectDialog.kt:43)");
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -593302279, "CC(remember):JumpstartPoiSelectDialog.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableState = (MutableState) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getSelectedPoiStateFlow(), null, composerStartRestartGroup, 0, 1);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -593298357, "CC(remember):JumpstartPoiSelectDialog.kt#9igjgp");
                if ((i3 & 7168) == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!z2) {
                    objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartPoiSelectDialogKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return JumpstartPoiSelectDialogKt.JumpstartPoiSelectDialog$lambda$1$0(mutableState, function6);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartPoiSelectDialogKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return JumpstartPoiSelectDialogKt.JumpstartPoiSelectDialog$lambda$1$0(mutableState, function6);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                BackHandlerKt.BackHandler(false, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 1);
                if (((Boolean) mutableState.getValue()).booleanValue()) {
                    composerStartRestartGroup.startReplaceGroup(-1212183186);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "55@2382L2,79@3369L379,89@3778L904,56@2406L686,73@3113L226,53@2296L2396");
                    long jM6624getWhite0d7_KjU2 = Color.INSTANCE.m6624getWhite0d7_KjU();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -593291654, "CC(remember):JumpstartPoiSelectDialog.kt#9igjgp");
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartPoiSelectDialogKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    function8 = function6;
                    AndroidAlertDialog_androidKt.m3291AlertDialogOix01E0((Function0) objRememberedValue3, ComposableLambdaKt.rememberComposableLambda(948960197, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartPoiSelectDialogKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return JumpstartPoiSelectDialogKt.JumpstartPoiSelectDialog$lambda$3(function6, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(1287463367, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartPoiSelectDialogKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return JumpstartPoiSelectDialogKt.JumpstartPoiSelectDialog$lambda$4(stateCollectAsState, viewModel, function7, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(1625966537, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartPoiSelectDialogKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return JumpstartPoiSelectDialogKt.JumpstartPoiSelectDialog$lambda$5(validationError, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1795218122, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartPoiSelectDialogKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return JumpstartPoiSelectDialogKt.JumpstartPoiSelectDialog$lambda$6(viewModel, bottomSheetSelectCallback, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), null, jM6624getWhite0d7_KjU2, 0L, 0L, 0L, 0.0f, null, composerStartRestartGroup, 102435894, 0, 16020);
                    composer3 = composerStartRestartGroup;
                    composer3.endReplaceGroup();
                } else {
                    composer3 = composerStartRestartGroup;
                    function8 = function6;
                    composer3.startReplaceGroup(-1209874678);
                    composer3.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer2 = composer3;
                function5 = function7;
                function4 = function8;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartPoiSelectDialogKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return JumpstartPoiSelectDialogKt.JumpstartPoiSelectDialog$lambda$7(viewModel, validationError, bottomSheetSelectCallback, function4, function5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        function2 = function0;
        i4 = i2 & 16;
        if (i4 != 0) {
            if ((i & 24576) == 0) {
                function3 = function1;
                if (composerStartRestartGroup.changedInstance(function3)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                composerStartRestartGroup.skipToGroupEnd();
                composer2 = composerStartRestartGroup;
                function4 = function2;
                function5 = function3;
            } else {
                if (i6 != 0) {
                    function6 = null;
                } else {
                    function6 = function2;
                }
                if (i4 != 0) {
                    function7 = null;
                } else {
                    function7 = function3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-997264328, i3, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartPoiSelectDialog (JumpstartPoiSelectDialog.kt:43)");
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -593302279, "CC(remember):JumpstartPoiSelectDialog.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableState = (MutableState) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getSelectedPoiStateFlow(), null, composerStartRestartGroup, 0, 1);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -593298357, "CC(remember):JumpstartPoiSelectDialog.kt#9igjgp");
                if ((i3 & 7168) == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!z2) {
                    objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartPoiSelectDialogKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return JumpstartPoiSelectDialogKt.JumpstartPoiSelectDialog$lambda$1$0(mutableState, function6);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartPoiSelectDialogKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return JumpstartPoiSelectDialogKt.JumpstartPoiSelectDialog$lambda$1$0(mutableState, function6);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                BackHandlerKt.BackHandler(false, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 1);
                if (((Boolean) mutableState.getValue()).booleanValue()) {
                    composerStartRestartGroup.startReplaceGroup(-1212183186);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "55@2382L2,79@3369L379,89@3778L904,56@2406L686,73@3113L226,53@2296L2396");
                    long jM6624getWhite0d7_KjU3 = Color.INSTANCE.m6624getWhite0d7_KjU();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -593291654, "CC(remember):JumpstartPoiSelectDialog.kt#9igjgp");
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartPoiSelectDialogKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    function8 = function6;
                    AndroidAlertDialog_androidKt.m3291AlertDialogOix01E0((Function0) objRememberedValue3, ComposableLambdaKt.rememberComposableLambda(948960197, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartPoiSelectDialogKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return JumpstartPoiSelectDialogKt.JumpstartPoiSelectDialog$lambda$3(function6, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(1287463367, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartPoiSelectDialogKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return JumpstartPoiSelectDialogKt.JumpstartPoiSelectDialog$lambda$4(stateCollectAsState, viewModel, function7, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(1625966537, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartPoiSelectDialogKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return JumpstartPoiSelectDialogKt.JumpstartPoiSelectDialog$lambda$5(validationError, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1795218122, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartPoiSelectDialogKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return JumpstartPoiSelectDialogKt.JumpstartPoiSelectDialog$lambda$6(viewModel, bottomSheetSelectCallback, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), null, jM6624getWhite0d7_KjU3, 0L, 0L, 0L, 0.0f, null, composerStartRestartGroup, 102435894, 0, 16020);
                    composer3 = composerStartRestartGroup;
                    composer3.endReplaceGroup();
                } else {
                    composer3 = composerStartRestartGroup;
                    function8 = function6;
                    composer3.startReplaceGroup(-1209874678);
                    composer3.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer2 = composer3;
                function5 = function7;
                function4 = function8;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartPoiSelectDialogKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return JumpstartPoiSelectDialogKt.JumpstartPoiSelectDialog$lambda$7(viewModel, validationError, bottomSheetSelectCallback, function4, function5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        function3 = function1;
        if ((i3 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
            function4 = function2;
            function5 = function3;
        } else {
            if (i6 != 0) {
                function6 = null;
            } else {
                function6 = function2;
            }
            if (i4 != 0) {
                function7 = null;
            } else {
                function7 = function3;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-997264328, i3, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartPoiSelectDialog (JumpstartPoiSelectDialog.kt:43)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -593302279, "CC(remember):JumpstartPoiSelectDialog.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            mutableState = (MutableState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getSelectedPoiStateFlow(), null, composerStartRestartGroup, 0, 1);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -593298357, "CC(remember):JumpstartPoiSelectDialog.kt#9igjgp");
            if ((i3 & 7168) == 2048) {
                z2 = true;
            } else {
                z2 = false;
            }
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (!z2) {
                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartPoiSelectDialogKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return JumpstartPoiSelectDialogKt.JumpstartPoiSelectDialog$lambda$1$0(mutableState, function6);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartPoiSelectDialogKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return JumpstartPoiSelectDialogKt.JumpstartPoiSelectDialog$lambda$1$0(mutableState, function6);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            BackHandlerKt.BackHandler(false, (Function0) objRememberedValue2, composerStartRestartGroup, 0, 1);
            if (((Boolean) mutableState.getValue()).booleanValue()) {
                composerStartRestartGroup.startReplaceGroup(-1212183186);
                ComposerKt.sourceInformation(composerStartRestartGroup, "55@2382L2,79@3369L379,89@3778L904,56@2406L686,73@3113L226,53@2296L2396");
                long jM6624getWhite0d7_KjU4 = Color.INSTANCE.m6624getWhite0d7_KjU();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -593291654, "CC(remember):JumpstartPoiSelectDialog.kt#9igjgp");
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartPoiSelectDialogKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                function8 = function6;
                AndroidAlertDialog_androidKt.m3291AlertDialogOix01E0((Function0) objRememberedValue3, ComposableLambdaKt.rememberComposableLambda(948960197, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartPoiSelectDialogKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return JumpstartPoiSelectDialogKt.JumpstartPoiSelectDialog$lambda$3(function6, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(1287463367, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartPoiSelectDialogKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return JumpstartPoiSelectDialogKt.JumpstartPoiSelectDialog$lambda$4(stateCollectAsState, viewModel, function7, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(1625966537, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartPoiSelectDialogKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return JumpstartPoiSelectDialogKt.JumpstartPoiSelectDialog$lambda$5(validationError, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1795218122, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartPoiSelectDialogKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return JumpstartPoiSelectDialogKt.JumpstartPoiSelectDialog$lambda$6(viewModel, bottomSheetSelectCallback, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), null, jM6624getWhite0d7_KjU4, 0L, 0L, 0L, 0.0f, null, composerStartRestartGroup, 102435894, 0, 16020);
                composer3 = composerStartRestartGroup;
                composer3.endReplaceGroup();
            } else {
                composer3 = composerStartRestartGroup;
                function8 = function6;
                composer3.startReplaceGroup(-1209874678);
                composer3.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer2 = composer3;
            function5 = function7;
            function4 = function8;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartPoiSelectDialogKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return JumpstartPoiSelectDialogKt.JumpstartPoiSelectDialog$lambda$7(viewModel, validationError, bottomSheetSelectCallback, function4, function5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit JumpstartPoiSelectDialog$lambda$1$0(MutableState mutableState, Function0 function0) {
        mutableState.setValue(false);
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    static final Unit JumpstartPoiSelectDialog$lambda$5(JumpStartValidationMessage jumpStartValidationMessage, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C57@2424L654:JumpstartPoiSelectDialog.kt#42i2qw");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1625966537, i, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartPoiSelectDialog.<anonymous> (JumpstartPoiSelectDialog.kt:57)");
            }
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
            ComposerKt.sourceInformationMarkerStart(composer, -1629350747, "C60@2545L34,58@2453L246,67@2905L10,68@2960L36,64@2720L340:JumpstartPoiSelectDialog.kt#42i2qw");
            TextKt.m4297TextNvy7gAk(jumpStartValidationMessage.getTitle(), null, ColorResources_androidKt.colorResource(R.color.primaryText, composer, 0), null, TextUnitKt.getSp(17), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 1597440, 0, 262058);
            TextKt.m4297TextNvy7gAk(jumpStartValidationMessage.getMessage().toString(), PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(10.0f), 0.0f, 0.0f, 13, null), ColorResources_androidKt.colorResource(R.color.secondaryText, composer, 0), null, TextUnitKt.getSp(15), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodyMedium(), composer, 24624, 0, 131048);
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

    static final Unit JumpstartPoiSelectDialog$lambda$6(IJumpstartPoiSelectViewModel iJumpstartPoiSelectViewModel, Function0 function0, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C74@3131L194:JumpstartPoiSelectDialog.kt#42i2qw");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1795218122, i, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartPoiSelectDialog.<anonymous> (JumpstartPoiSelectDialog.kt:74)");
            }
            Alignment center = Alignment.INSTANCE.getCenter();
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, 1699047991, "C76@3247L60:JumpstartPoiSelectDialog.kt#42i2qw");
            JumpstartPoiSelectViewKt.JumpstartPoiSelectView(iJumpstartPoiSelectViewModel, function0, composer, 0, 0);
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

    static final Unit JumpstartPoiSelectDialog$lambda$3(final Function0 function0, final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C81@3443L72,82@3547L131,80@3387L347:JumpstartPoiSelectDialog.kt#42i2qw");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(948960197, i, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartPoiSelectDialog.<anonymous> (JumpstartPoiSelectDialog.kt:80)");
            }
            ButtonColors buttonColorsM3349buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m3349buttonColorsro_MJ88(Color.INSTANCE.m6622getTransparent0d7_KjU(), ColorKt.getMidGrey(), 0L, 0L, composer, (ButtonDefaults.$stable << 12) | 54, 12);
            ComposerKt.sourceInformationMarkerStart(composer, 1417688392, "CC(remember):JumpstartPoiSelectDialog.kt#9igjgp");
            boolean zChanged = composer.changed(function0);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartPoiSelectDialogKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return JumpstartPoiSelectDialogKt.JumpstartPoiSelectDialog$lambda$3$0$0(mutableState, function0);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, buttonColorsM3349buttonColorsro_MJ88, null, null, null, null, ComposableSingletons$JumpstartPoiSelectDialogKt.INSTANCE.m11326getLambda$425241022$androidApp(), composer, 805306368, 494);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit JumpstartPoiSelectDialog$lambda$3$0$0(MutableState mutableState, Function0 function0) {
        mutableState.setValue(false);
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    static final Unit JumpstartPoiSelectDialog$lambda$4(State state, final IJumpstartPoiSelectViewModel iJumpstartPoiSelectViewModel, final Function1 function1, final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C92@3909L278,98@4219L397,90@3796L872:JumpstartPoiSelectDialog.kt#42i2qw");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1287463367, i, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartPoiSelectDialog.<anonymous> (JumpstartPoiSelectDialog.kt:90)");
            }
            boolean z = state.getValue() != null;
            ButtonColors buttonColorsM3349buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m3349buttonColorsro_MJ88(Color.INSTANCE.m6622getTransparent0d7_KjU(), ColorKt.getPrimaryBlue(), Color.INSTANCE.m6622getTransparent0d7_KjU(), ColorKt.getLocalChatSender(), composer, (ButtonDefaults.$stable << 12) | 3510, 0);
            ComposerKt.sourceInformationMarkerStart(composer, 301728948, "CC(remember):JumpstartPoiSelectDialog.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(iJumpstartPoiSelectViewModel) | composer.changed(function1);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartPoiSelectDialogKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return JumpstartPoiSelectDialogKt.JumpstartPoiSelectDialog$lambda$4$0$0(iJumpstartPoiSelectViewModel, mutableState, function1);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) objRememberedValue, null, z, null, buttonColorsM3349buttonColorsro_MJ88, null, null, null, null, ComposableSingletons$JumpstartPoiSelectDialogKt.INSTANCE.m11327getLambda$86737852$androidApp(), composer, 805306368, 490);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit JumpstartPoiSelectDialog$lambda$4$0$0(IJumpstartPoiSelectViewModel iJumpstartPoiSelectViewModel, MutableState mutableState, Function1 function1) {
        PoiSelectionSource selectionSource = iJumpstartPoiSelectViewModel.getSelectionSource();
        if (selectionSource != null) {
            mutableState.setValue(false);
            if (function1 != null) {
                function1.invoke(selectionSource);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("no POI selection source");
    }

    public static final void Preview_JumpstartPoiSelectDialog(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-2080580097);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(Preview_JumpstartPoiSelectDialog)117@4768L466:JumpstartPoiSelectDialog.kt#42i2qw");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2080580097, i, -1, "com.cccis.cccone.views.workFile.areas.jumpstart.Preview_JumpstartPoiSelectDialog (JumpstartPoiSelectDialog.kt:116)");
            }
            Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(SizeKt.m2095width3ABfNKs(BackgroundKt.m1455backgroundbw27NRU$default(Modifier.INSTANCE, Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null), Dp.m9424constructorimpl(300.0f)), Dp.m9424constructorimpl(500.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2076height3ABfNKs);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -919251751, "C123@4953L2,122@4887L341:JumpstartPoiSelectDialog.kt#42i2qw");
            JumpstartPoiSelectViewModel jumpstartPoiSelectViewModel = new JumpstartPoiSelectViewModel(null, 1, null);
            JumpStartValidationMessage jumpStartValidationMessage = new JumpStartValidationMessage(JumpStartValidatorKt.PRIMARY_IMPACT_REQUIRED, "Please select an impact point to jumpstart your estimate.");
            JumpstartPoiSelectViewModel jumpstartPoiSelectViewModel2 = jumpstartPoiSelectViewModel;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 385990487, "CC(remember):JumpstartPoiSelectDialog.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartPoiSelectDialogKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            JumpstartPoiSelectDialog(jumpstartPoiSelectViewModel2, jumpStartValidationMessage, (Function0) objRememberedValue, null, null, composerStartRestartGroup, 384, 24);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.JumpstartPoiSelectDialogKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return JumpstartPoiSelectDialogKt.Preview_JumpstartPoiSelectDialog$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
