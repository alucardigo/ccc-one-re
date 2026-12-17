package com.cccis.cccone.app.camera.fusionai;

import android.content.Context;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import androidx.navigation.NavHostController;
import androidx.profileinstaller.ProfileVerifier;
import com.cccis.cccone.app.ui.compose.compositionLocal.LocalAppDialogCompositionKt;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraModel;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel;
import com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraModel;
import com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraViewModel;
import com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.SharedWorkfilePhotoViewerModel;
import com.cccis.cccone.xrfmobile.app.composeUI.LocalNavControllerKt;
import com.cccis.framework.ui.android.ApplicationDialog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: WorkfileFusionAICameraView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000P\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0081\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0001\u0018\u00010\r2\u001c\b\u0002\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00102\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0012H\u0007¢\u0006\u0002\u0010\u0013¨\u0006\u0014²\u0006\n\u0010\u0015\u001a\u00020\u0016X\u008a\u0084\u0002²\u0006\n\u0010\u0017\u001a\u00020\u0018X\u008a\u0084\u0002²\u0006\f\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u008a\u008e\u0002²\u0006\f\u0010\u001b\u001a\u0004\u0018\u00010\u000eX\u008a\u008e\u0002"}, d2 = {"WorkfileFusionAICameraView", "", "workfileId", "", "viewModel", "Lcom/cccis/cccone/rfmobilex/workfilecommon/camera/WorkfileFusionAICameraViewModel;", "modifier", "Landroidx/compose/ui/Modifier;", "initialLensFacing", "", "isCameraSoundOn", "", "onLatestSessionCapturedGuidChanged", "Lkotlin/Function1;", "", "onPhotoCaptured", "Lkotlin/Function2;", "onDismissed", "Lkotlin/Function0;", "(JLcom/cccis/cccone/rfmobilex/workfilecommon/camera/WorkfileFusionAICameraViewModel;Landroidx/compose/ui/Modifier;IZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "androidApp", "model", "Lcom/cccis/cccone/rfmobilex/workfilecommon/camera/WorkfileFusionAICameraModel;", "cameraModel", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAICameraModel;", "photoViewerModel", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photoViewer/SharedWorkfilePhotoViewerModel;", "lastDeliveredSessionCapturedImageGuid"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class WorkfileFusionAICameraViewKt {
    static final Unit WorkfileFusionAICameraView$lambda$18(long j, WorkfileFusionAICameraViewModel workfileFusionAICameraViewModel, Modifier modifier, int i, boolean z, Function1 function1, Function2 function2, Function0 function0, int i2, int i3, Composer composer, int i4) {
        WorkfileFusionAICameraView(j, workfileFusionAICameraViewModel, modifier, i, z, function1, function2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0125  */
    /* JADX WARN: Code duplicated, block: B:104:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:105:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:108:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:109:0x01df  */
    /* JADX WARN: Code duplicated, block: B:112:0x0202  */
    /* JADX WARN: Code duplicated, block: B:114:0x020a  */
    /* JADX WARN: Code duplicated, block: B:117:0x0244  */
    /* JADX WARN: Code duplicated, block: B:119:0x024c  */
    /* JADX WARN: Code duplicated, block: B:122:0x0273  */
    /* JADX WARN: Code duplicated, block: B:123:0x0275  */
    /* JADX WARN: Code duplicated, block: B:126:0x027d  */
    /* JADX WARN: Code duplicated, block: B:130:0x0289  */
    /* JADX WARN: Code duplicated, block: B:133:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:134:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:137:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:139:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:142:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:144:0x0306  */
    /* JADX WARN: Code duplicated, block: B:147:0x032e  */
    /* JADX WARN: Code duplicated, block: B:148:0x0331  */
    /* JADX WARN: Code duplicated, block: B:151:0x0344  */
    /* JADX WARN: Code duplicated, block: B:155:0x0359  */
    /* JADX WARN: Code duplicated, block: B:158:0x0384  */
    /* JADX WARN: Code duplicated, block: B:160:0x038c  */
    /* JADX WARN: Code duplicated, block: B:163:0x03af  */
    /* JADX WARN: Code duplicated, block: B:165:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:168:0x03df  */
    /* JADX WARN: Code duplicated, block: B:171:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:173:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:176:0x041f  */
    /* JADX WARN: Code duplicated, block: B:178:0x0427  */
    /* JADX WARN: Code duplicated, block: B:181:0x0454  */
    /* JADX WARN: Code duplicated, block: B:183:0x045e  */
    /* JADX WARN: Code duplicated, block: B:186:0x0471  */
    /* JADX WARN: Code duplicated, block: B:188:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x005c  */
    /* JADX WARN: Code duplicated, block: B:31:0x005f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0063  */
    /* JADX WARN: Code duplicated, block: B:35:0x006b  */
    /* JADX WARN: Code duplicated, block: B:36:0x006e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0078  */
    /* JADX WARN: Code duplicated, block: B:43:0x0080  */
    /* JADX WARN: Code duplicated, block: B:44:0x0083  */
    /* JADX WARN: Code duplicated, block: B:46:0x0087  */
    /* JADX WARN: Code duplicated, block: B:49:0x008f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0094  */
    /* JADX WARN: Code duplicated, block: B:52:0x009a  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00be  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:69:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:74:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:75:0x00df  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:83:0x00fa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:85:0x0103  */
    /* JADX WARN: Code duplicated, block: B:87:0x0107  */
    /* JADX WARN: Code duplicated, block: B:88:0x010a  */
    /* JADX WARN: Code duplicated, block: B:91:0x0110  */
    /* JADX WARN: Code duplicated, block: B:92:0x0112  */
    /* JADX WARN: Code duplicated, block: B:94:0x0115  */
    /* JADX WARN: Code duplicated, block: B:95:0x0117  */
    /* JADX WARN: Code duplicated, block: B:97:0x011b  */
    /* JADX WARN: Code duplicated, block: B:98:0x011d  */
    public static final void WorkfileFusionAICameraView(final long j, final WorkfileFusionAICameraViewModel viewModel, Modifier modifier, int i, final boolean z, Function1<? super String, Unit> function1, Function2<? super String, ? super Boolean, Unit> function2, Function0<Unit> function0, Composer composer, final int i2, final int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        Function1<? super String, Unit> function3;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        boolean z2;
        Composer composer2;
        final Function2<? super String, ? super Boolean, Unit> function4;
        final Function1<? super String, Unit> function5;
        final int i14;
        final Modifier modifier2;
        final Function0<Unit> function6;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier modifier3;
        int i15;
        Function1<? super String, Unit> function7;
        Function2<? super String, ? super Boolean, Unit> function8;
        Function0<Unit> function9;
        ApplicationDialog applicationDialog;
        NavHostController navHostController;
        LifecycleOwner lifecycleOwner;
        int i16;
        Function2<? super String, ? super Boolean, Unit> function10;
        State stateCollectAsState;
        final Function0<Unit> function11;
        State stateCollectAsState2;
        Object objRememberedValue;
        MutableState mutableState;
        Object objRememberedValue2;
        MutableState mutableState2;
        boolean zChangedInstance;
        WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$1$1 workfileFusionAICameraViewKt$WorkfileFusionAICameraView$1$1RememberedValue;
        boolean zChanged;
        WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$2$1 workfileFusionAICameraViewKt$WorkfileFusionAICameraView$2$1RememberedValue;
        boolean z3;
        boolean z4;
        WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$3$1 workfileFusionAICameraViewKt$WorkfileFusionAICameraView$3$1RememberedValue;
        boolean z5;
        boolean z6;
        boolean z7;
        WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$4$1 workfileFusionAICameraViewKt$WorkfileFusionAICameraView$4$1RememberedValue;
        boolean z8;
        boolean zChangedInstance2;
        WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$5$1 workfileFusionAICameraViewKt$WorkfileFusionAICameraView$5$1RememberedValue;
        boolean z9;
        boolean zChangedInstance3;
        final ApplicationDialog applicationDialog2;
        String str;
        final LifecycleOwner lifecycleOwner2;
        final State state;
        int i17;
        Function2<? super String, ? super Boolean, Unit> function12;
        WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$6$1 workfileFusionAICameraViewKt$WorkfileFusionAICameraView$6$1;
        boolean zChangedInstance4;
        WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$7$1 workfileFusionAICameraViewKt$WorkfileFusionAICameraView$7$1RememberedValue;
        boolean zChangedInstance5;
        Object objRememberedValue3;
        boolean zChangedInstance6;
        Object objRememberedValue4;
        boolean zChanged2;
        Object objRememberedValue5;
        int i18;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Composer composerStartRestartGroup = composer.startRestartGroup(21794824);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(WorkfileFusionAICameraView)N(workfileId,viewModel,modifier,initialLensFacing,isCameraSoundOn,onLatestSessionCapturedGuidChanged,onPhotoCaptured,onDismissed)42@2098L7,43@2141L7,44@2192L7,45@2245L7,46@2286L16,47@2358L16,48@2403L66,49@2519L42,51@2605L565,51@2567L603,68@3243L196,68@3176L263,76@3478L302,76@3445L335,88@3923L283,88@3864L342,159@7065L28,113@4863L1978,153@6873L69,156@6977L58,161@7164L438,106@4602L233,102@4437L3172:WorkfileFusionAICameraView.kt#taq6j");
        if ((i2 & 6) == 0) {
            i4 = (composerStartRestartGroup.changed(j) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(viewModel) ? 32 : 16;
        }
        int i19 = i3 & 4;
        if (i19 == 0) {
            if ((i2 & 384) == 0) {
                i4 |= composerStartRestartGroup.changed(modifier) ? 256 : 128;
            }
            i5 = i3 & 8;
            if (i5 != 0) {
                if ((i2 & 3072) == 0) {
                    i6 = i;
                    if (composerStartRestartGroup.changed(i6)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i4 |= i7;
                }
                if ((i2 & 24576) != 0) {
                    if (composerStartRestartGroup.changed(z)) {
                        i18 = 16384;
                    } else {
                        i18 = 8192;
                    }
                    i4 |= i18;
                }
                i8 = i3 & 32;
                if (i8 != 0) {
                    i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    function3 = function1;
                } else {
                    function3 = function1;
                    if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        if (composerStartRestartGroup.changedInstance(function3)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i4 |= i9;
                    }
                }
                i10 = i3 & 64;
                if (i10 != 0) {
                    i4 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (composerStartRestartGroup.changedInstance(function2)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i4 |= i11;
                }
                i12 = i3 & 128;
                if (i12 != 0) {
                    i4 |= 12582912;
                } else if ((i2 & 12582912) == 0) {
                    if (composerStartRestartGroup.changedInstance(function0)) {
                        i13 = 8388608;
                    } else {
                        i13 = 4194304;
                    }
                    i4 |= i13;
                }
                if ((i4 & 4793491) != 4793490) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z2, i4 & 1)) {
                    if (i19 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier;
                    }
                    if (i5 != 0) {
                        i15 = 1;
                    } else {
                        i15 = i6;
                    }
                    if (i8 != 0) {
                        function7 = null;
                    } else {
                        function7 = function3;
                    }
                    if (i10 != 0) {
                        function8 = null;
                    } else {
                        function8 = function2;
                    }
                    if (i12 != 0) {
                        function9 = null;
                    } else {
                        function9 = function0;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(21794824, i4, -1, "com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraView (WorkfileFusionAICameraView.kt:41)");
                    }
                    ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume = composerStartRestartGroup.consume(localContext);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ProvidableCompositionLocal<ApplicationDialog> localAppDialog = LocalAppDialogCompositionKt.getLocalAppDialog();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume2 = composerStartRestartGroup.consume(localAppDialog);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    applicationDialog = (ApplicationDialog) objConsume2;
                    ProvidableCompositionLocal<NavHostController> localNavController = LocalNavControllerKt.getLocalNavController();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume3 = composerStartRestartGroup.consume(localNavController);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    navHostController = (NavHostController) objConsume3;
                    ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner = LocalLifecycleOwnerKt.getLocalLifecycleOwner();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume4 = composerStartRestartGroup.consume(localLifecycleOwner);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    lifecycleOwner = (LifecycleOwner) objConsume4;
                    i16 = i4;
                    function10 = function8;
                    stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
                    function11 = function9;
                    stateCollectAsState2 = SnapshotStateKt.collectAsState(viewModel.getCameraViewModel().getModel(), null, composerStartRestartGroup, 0, 1);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -529987094, "CC(remember):WorkfileFusionAICameraView.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default);
                        objRememberedValue = mutableStateMutableStateOf$default;
                    }
                    mutableState = (MutableState) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -529983406, "CC(remember):WorkfileFusionAICameraView.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        MutableState mutableStateMutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default2);
                        objRememberedValue2 = mutableStateMutableStateOf$default2;
                    }
                    mutableState2 = (MutableState) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    StateFlow<Boolean> stateFlowIsActivated = viewModel.isActivated();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -529980131, "CC(remember):WorkfileFusionAICameraView.kt#9igjgp");
                    zChangedInstance = composerStartRestartGroup.changedInstance(viewModel) | composerStartRestartGroup.changedInstance(applicationDialog);
                    workfileFusionAICameraViewKt$WorkfileFusionAICameraView$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance || workfileFusionAICameraViewKt$WorkfileFusionAICameraView$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        workfileFusionAICameraViewKt$WorkfileFusionAICameraView$1$1RememberedValue = new WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$1$1(viewModel, applicationDialog, null);
                        composerStartRestartGroup.updateRememberedValue(workfileFusionAICameraViewKt$WorkfileFusionAICameraView$1$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    EffectsKt.LaunchedEffect(stateFlowIsActivated, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) workfileFusionAICameraViewKt$WorkfileFusionAICameraView$1$1RememberedValue, composerStartRestartGroup, 0);
                    Boolean boolValueOf = Boolean.valueOf(WorkfileFusionAICameraView$lambda$0(stateCollectAsState).isPhotoViewerShowing());
                    SharedWorkfilePhotoViewerModel photoViewerModel = WorkfileFusionAICameraView$lambda$0(stateCollectAsState).getPhotoViewerModel();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -529960084, "CC(remember):WorkfileFusionAICameraView.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(stateCollectAsState);
                    workfileFusionAICameraViewKt$WorkfileFusionAICameraView$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChanged || workfileFusionAICameraViewKt$WorkfileFusionAICameraView$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        workfileFusionAICameraViewKt$WorkfileFusionAICameraView$2$1RememberedValue = new WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$2$1(stateCollectAsState, mutableState, null);
                        composerStartRestartGroup.updateRememberedValue(workfileFusionAICameraViewKt$WorkfileFusionAICameraView$2$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    EffectsKt.LaunchedEffect(boolValueOf, photoViewerModel, (Function2) workfileFusionAICameraViewKt$WorkfileFusionAICameraView$2$1RememberedValue, composerStartRestartGroup, 0);
                    SharedWorkfilePhotoViewerModel sharedWorkfilePhotoViewerModelWorkfileFusionAICameraView$lambda$3 = WorkfileFusionAICameraView$lambda$3(mutableState);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -529952458, "CC(remember):WorkfileFusionAICameraView.kt#9igjgp");
                    boolean zChangedInstance7 = composerStartRestartGroup.changedInstance(navHostController);
                    if ((i16 & 14) == 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = zChangedInstance7 | z3;
                    workfileFusionAICameraViewKt$WorkfileFusionAICameraView$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z4 || workfileFusionAICameraViewKt$WorkfileFusionAICameraView$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        z5 = true;
                        workfileFusionAICameraViewKt$WorkfileFusionAICameraView$3$1RememberedValue = new WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$3$1(navHostController, j, mutableState, null);
                        composerStartRestartGroup.updateRememberedValue(workfileFusionAICameraViewKt$WorkfileFusionAICameraView$3$1RememberedValue);
                    } else {
                        z5 = true;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    EffectsKt.LaunchedEffect(sharedWorkfilePhotoViewerModelWorkfileFusionAICameraView$lambda$3, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) workfileFusionAICameraViewKt$WorkfileFusionAICameraView$3$1RememberedValue, composerStartRestartGroup, 0);
                    String latestSessionCapturedImageGuid = WorkfileFusionAICameraView$lambda$1(stateCollectAsState2).getLatestSessionCapturedImageGuid();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -529938237, "CC(remember):WorkfileFusionAICameraView.kt#9igjgp");
                    boolean zChanged3 = composerStartRestartGroup.changed(stateCollectAsState2);
                    if ((i16 & 458752) == 131072) {
                        z6 = z5;
                    } else {
                        z6 = false;
                    }
                    z7 = zChanged3 | z6;
                    workfileFusionAICameraViewKt$WorkfileFusionAICameraView$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (z7 || workfileFusionAICameraViewKt$WorkfileFusionAICameraView$4$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        workfileFusionAICameraViewKt$WorkfileFusionAICameraView$4$1RememberedValue = new WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$4$1(function7, stateCollectAsState2, mutableState2, null);
                        composerStartRestartGroup.updateRememberedValue(workfileFusionAICameraViewKt$WorkfileFusionAICameraView$4$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    EffectsKt.LaunchedEffect(latestSessionCapturedImageGuid, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) workfileFusionAICameraViewKt$WorkfileFusionAICameraView$4$1RememberedValue, composerStartRestartGroup, 0);
                    z8 = false;
                    FusionAICameraViewModel cameraViewModel = viewModel.getCameraViewModel();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -529837948, "CC(remember):WorkfileFusionAICameraView.kt#9igjgp");
                    zChangedInstance2 = composerStartRestartGroup.changedInstance(viewModel);
                    workfileFusionAICameraViewKt$WorkfileFusionAICameraView$5$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance2 || workfileFusionAICameraViewKt$WorkfileFusionAICameraView$5$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        workfileFusionAICameraViewKt$WorkfileFusionAICameraView$5$1RememberedValue = new WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$5$1(viewModel);
                        composerStartRestartGroup.updateRememberedValue(workfileFusionAICameraViewKt$WorkfileFusionAICameraView$5$1RememberedValue);
                    }
                    KFunction kFunction = (KFunction) workfileFusionAICameraViewKt$WorkfileFusionAICameraView$5$1RememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -529906462, "CC(remember):WorkfileFusionAICameraView.kt#9igjgp");
                    boolean zChanged4 = composerStartRestartGroup.changed(stateCollectAsState) | composerStartRestartGroup.changedInstance(viewModel);
                    if ((i16 & 3670016) == 1048576) {
                        z9 = z5;
                    } else {
                        z9 = false;
                    }
                    zChangedInstance3 = zChanged4 | z9 | composerStartRestartGroup.changedInstance(applicationDialog) | composerStartRestartGroup.changedInstance(lifecycleOwner);
                    Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance3 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        applicationDialog2 = applicationDialog;
                        str = "CC(remember):WorkfileFusionAICameraView.kt#9igjgp";
                        lifecycleOwner2 = lifecycleOwner;
                        state = stateCollectAsState;
                        i17 = 8388608;
                        function12 = function10;
                        workfileFusionAICameraViewKt$WorkfileFusionAICameraView$6$1 = new WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$6$1(viewModel, function12, applicationDialog2, lifecycleOwner2, state, null);
                        composerStartRestartGroup.updateRememberedValue(workfileFusionAICameraViewKt$WorkfileFusionAICameraView$6$1);
                    } else {
                        function12 = function10;
                        str = "CC(remember):WorkfileFusionAICameraView.kt#9igjgp";
                        i17 = 8388608;
                        applicationDialog2 = applicationDialog;
                        workfileFusionAICameraViewKt$WorkfileFusionAICameraView$6$1 = objRememberedValue6;
                        lifecycleOwner2 = lifecycleOwner;
                        state = stateCollectAsState;
                    }
                    Function4 function13 = (Function4) workfileFusionAICameraViewKt$WorkfileFusionAICameraView$6$1;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -529844051, str);
                    zChangedInstance4 = composerStartRestartGroup.changedInstance(viewModel);
                    workfileFusionAICameraViewKt$WorkfileFusionAICameraView$7$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance4 || workfileFusionAICameraViewKt$WorkfileFusionAICameraView$7$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        workfileFusionAICameraViewKt$WorkfileFusionAICameraView$7$1RememberedValue = new WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$7$1(viewModel, null);
                        composerStartRestartGroup.updateRememberedValue(workfileFusionAICameraViewKt$WorkfileFusionAICameraView$7$1RememberedValue);
                    }
                    Function2 function14 = (Function2) workfileFusionAICameraViewKt$WorkfileFusionAICameraView$7$1RememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -529840734, str);
                    zChangedInstance5 = composerStartRestartGroup.changedInstance(viewModel);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance5 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraViewKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return WorkfileFusionAICameraViewKt.WorkfileFusionAICameraView$lambda$15$0(viewModel);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    Function0 function15 = (Function0) objRememberedValue3;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Function1 function16 = (Function1) kFunction;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -529834370, str);
                    boolean zChangedInstance8 = composerStartRestartGroup.changedInstance(lifecycleOwner2) | composerStartRestartGroup.changedInstance(viewModel);
                    if ((i16 & 29360128) == i17) {
                        z8 = z5;
                    }
                    zChangedInstance6 = zChangedInstance8 | z8 | composerStartRestartGroup.changedInstance(applicationDialog2);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (zChangedInstance6 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraViewKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return WorkfileFusionAICameraViewKt.WorkfileFusionAICameraView$lambda$16$0(lifecycleOwner2, viewModel, function11, applicationDialog2);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    Function0 function17 = (Function0) objRememberedValue4;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -529916559, str);
                    zChanged2 = composerStartRestartGroup.changed(state) | composerStartRestartGroup.changedInstance(lifecycleOwner2) | composerStartRestartGroup.changedInstance(applicationDialog2);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (zChanged2 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraViewKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Boolean.valueOf(WorkfileFusionAICameraViewKt.WorkfileFusionAICameraView$lambda$17$0(state, lifecycleOwner2, applicationDialog2));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    int i20 = i16 << 9;
                    int i21 = ((i16 >> 3) & 112) | (i20 & 3670016) | (i20 & 29360128);
                    Modifier modifier4 = modifier3;
                    composer2 = composerStartRestartGroup;
                    FusionAICameraViewKt.FusionAICameraView(cameraViewModel, modifier4, function13, function14, function15, function16, i15, z, function17, (Function0) objRememberedValue5, composer2, i21, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function5 = function7;
                    modifier2 = modifier4;
                    i14 = i15;
                    function6 = function11;
                    function4 = function12;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    function4 = function2;
                    function5 = function3;
                    i14 = i6;
                    modifier2 = modifier;
                    function6 = function0;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraViewKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return WorkfileFusionAICameraViewKt.WorkfileFusionAICameraView$lambda$18(j, viewModel, modifier2, i14, z, function5, function4, function6, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 3072;
            i6 = i;
            if ((i2 & 24576) != 0) {
                if (composerStartRestartGroup.changed(z)) {
                    i18 = 16384;
                } else {
                    i18 = 8192;
                }
                i4 |= i18;
            }
            i8 = i3 & 32;
            if (i8 != 0) {
                i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                function3 = function1;
            } else {
                function3 = function1;
                if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changedInstance(function3)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i4 |= i9;
                }
            }
            i10 = i3 & 64;
            if (i10 != 0) {
                i4 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (composerStartRestartGroup.changedInstance(function2)) {
                    i11 = 1048576;
                } else {
                    i11 = 524288;
                }
                i4 |= i11;
            }
            i12 = i3 & 128;
            if (i12 != 0) {
                i4 |= 12582912;
            } else if ((i2 & 12582912) == 0) {
                if (composerStartRestartGroup.changedInstance(function0)) {
                    i13 = 8388608;
                } else {
                    i13 = 4194304;
                }
                i4 |= i13;
            }
            if ((i4 & 4793491) != 4793490) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z2, i4 & 1)) {
                if (i19 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier;
                }
                if (i5 != 0) {
                    i15 = 1;
                } else {
                    i15 = i6;
                }
                if (i8 != 0) {
                    function7 = null;
                } else {
                    function7 = function3;
                }
                if (i10 != 0) {
                    function8 = null;
                } else {
                    function8 = function2;
                }
                if (i12 != 0) {
                    function9 = null;
                } else {
                    function9 = function0;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(21794824, i4, -1, "com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraView (WorkfileFusionAICameraView.kt:41)");
                }
                ProvidableCompositionLocal<Context> localContext2 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume5 = composerStartRestartGroup.consume(localContext2);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ProvidableCompositionLocal<ApplicationDialog> localAppDialog2 = LocalAppDialogCompositionKt.getLocalAppDialog();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume6 = composerStartRestartGroup.consume(localAppDialog2);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                applicationDialog = (ApplicationDialog) objConsume6;
                ProvidableCompositionLocal<NavHostController> localNavController2 = LocalNavControllerKt.getLocalNavController();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume7 = composerStartRestartGroup.consume(localNavController2);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                navHostController = (NavHostController) objConsume7;
                ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner2 = LocalLifecycleOwnerKt.getLocalLifecycleOwner();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume8 = composerStartRestartGroup.consume(localLifecycleOwner2);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                lifecycleOwner = (LifecycleOwner) objConsume8;
                i16 = i4;
                function10 = function8;
                stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
                function11 = function9;
                stateCollectAsState2 = SnapshotStateKt.collectAsState(viewModel.getCameraViewModel().getModel(), null, composerStartRestartGroup, 0, 1);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -529987094, "CC(remember):WorkfileFusionAICameraView.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    MutableState mutableStateMutableStateOf$default3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default3);
                    objRememberedValue = mutableStateMutableStateOf$default3;
                }
                mutableState = (MutableState) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -529983406, "CC(remember):WorkfileFusionAICameraView.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    MutableState mutableStateMutableStateOf$default4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default4);
                    objRememberedValue2 = mutableStateMutableStateOf$default4;
                }
                mutableState2 = (MutableState) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                StateFlow<Boolean> stateFlowIsActivated2 = viewModel.isActivated();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -529980131, "CC(remember):WorkfileFusionAICameraView.kt#9igjgp");
                zChangedInstance = composerStartRestartGroup.changedInstance(viewModel) | composerStartRestartGroup.changedInstance(applicationDialog);
                workfileFusionAICameraViewKt$WorkfileFusionAICameraView$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance) {
                    workfileFusionAICameraViewKt$WorkfileFusionAICameraView$1$1RememberedValue = new WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$1$1(viewModel, applicationDialog, null);
                    composerStartRestartGroup.updateRememberedValue(workfileFusionAICameraViewKt$WorkfileFusionAICameraView$1$1RememberedValue);
                } else {
                    workfileFusionAICameraViewKt$WorkfileFusionAICameraView$1$1RememberedValue = new WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$1$1(viewModel, applicationDialog, null);
                    composerStartRestartGroup.updateRememberedValue(workfileFusionAICameraViewKt$WorkfileFusionAICameraView$1$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(stateFlowIsActivated2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) workfileFusionAICameraViewKt$WorkfileFusionAICameraView$1$1RememberedValue, composerStartRestartGroup, 0);
                Boolean boolValueOf2 = Boolean.valueOf(WorkfileFusionAICameraView$lambda$0(stateCollectAsState).isPhotoViewerShowing());
                SharedWorkfilePhotoViewerModel photoViewerModel2 = WorkfileFusionAICameraView$lambda$0(stateCollectAsState).getPhotoViewerModel();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -529960084, "CC(remember):WorkfileFusionAICameraView.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(stateCollectAsState);
                workfileFusionAICameraViewKt$WorkfileFusionAICameraView$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    workfileFusionAICameraViewKt$WorkfileFusionAICameraView$2$1RememberedValue = new WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$2$1(stateCollectAsState, mutableState, null);
                    composerStartRestartGroup.updateRememberedValue(workfileFusionAICameraViewKt$WorkfileFusionAICameraView$2$1RememberedValue);
                } else {
                    workfileFusionAICameraViewKt$WorkfileFusionAICameraView$2$1RememberedValue = new WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$2$1(stateCollectAsState, mutableState, null);
                    composerStartRestartGroup.updateRememberedValue(workfileFusionAICameraViewKt$WorkfileFusionAICameraView$2$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(boolValueOf2, photoViewerModel2, (Function2) workfileFusionAICameraViewKt$WorkfileFusionAICameraView$2$1RememberedValue, composerStartRestartGroup, 0);
                SharedWorkfilePhotoViewerModel sharedWorkfilePhotoViewerModelWorkfileFusionAICameraView$lambda$4 = WorkfileFusionAICameraView$lambda$3(mutableState);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -529952458, "CC(remember):WorkfileFusionAICameraView.kt#9igjgp");
                boolean zChangedInstance9 = composerStartRestartGroup.changedInstance(navHostController);
                if ((i16 & 14) == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = zChangedInstance9 | z3;
                workfileFusionAICameraViewKt$WorkfileFusionAICameraView$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (z4) {
                    z5 = true;
                    workfileFusionAICameraViewKt$WorkfileFusionAICameraView$3$1RememberedValue = new WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$3$1(navHostController, j, mutableState, null);
                    composerStartRestartGroup.updateRememberedValue(workfileFusionAICameraViewKt$WorkfileFusionAICameraView$3$1RememberedValue);
                } else {
                    z5 = true;
                    workfileFusionAICameraViewKt$WorkfileFusionAICameraView$3$1RememberedValue = new WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$3$1(navHostController, j, mutableState, null);
                    composerStartRestartGroup.updateRememberedValue(workfileFusionAICameraViewKt$WorkfileFusionAICameraView$3$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(sharedWorkfilePhotoViewerModelWorkfileFusionAICameraView$lambda$4, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) workfileFusionAICameraViewKt$WorkfileFusionAICameraView$3$1RememberedValue, composerStartRestartGroup, 0);
                String latestSessionCapturedImageGuid2 = WorkfileFusionAICameraView$lambda$1(stateCollectAsState2).getLatestSessionCapturedImageGuid();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -529938237, "CC(remember):WorkfileFusionAICameraView.kt#9igjgp");
                boolean zChanged5 = composerStartRestartGroup.changed(stateCollectAsState2);
                if ((i16 & 458752) == 131072) {
                    z6 = z5;
                } else {
                    z6 = false;
                }
                z7 = zChanged5 | z6;
                workfileFusionAICameraViewKt$WorkfileFusionAICameraView$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (z7) {
                    workfileFusionAICameraViewKt$WorkfileFusionAICameraView$4$1RememberedValue = new WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$4$1(function7, stateCollectAsState2, mutableState2, null);
                    composerStartRestartGroup.updateRememberedValue(workfileFusionAICameraViewKt$WorkfileFusionAICameraView$4$1RememberedValue);
                } else {
                    workfileFusionAICameraViewKt$WorkfileFusionAICameraView$4$1RememberedValue = new WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$4$1(function7, stateCollectAsState2, mutableState2, null);
                    composerStartRestartGroup.updateRememberedValue(workfileFusionAICameraViewKt$WorkfileFusionAICameraView$4$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(latestSessionCapturedImageGuid2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) workfileFusionAICameraViewKt$WorkfileFusionAICameraView$4$1RememberedValue, composerStartRestartGroup, 0);
                z8 = false;
                FusionAICameraViewModel cameraViewModel2 = viewModel.getCameraViewModel();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -529837948, "CC(remember):WorkfileFusionAICameraView.kt#9igjgp");
                zChangedInstance2 = composerStartRestartGroup.changedInstance(viewModel);
                workfileFusionAICameraViewKt$WorkfileFusionAICameraView$5$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance2) {
                    workfileFusionAICameraViewKt$WorkfileFusionAICameraView$5$1RememberedValue = new WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$5$1(viewModel);
                    composerStartRestartGroup.updateRememberedValue(workfileFusionAICameraViewKt$WorkfileFusionAICameraView$5$1RememberedValue);
                } else {
                    workfileFusionAICameraViewKt$WorkfileFusionAICameraView$5$1RememberedValue = new WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$5$1(viewModel);
                    composerStartRestartGroup.updateRememberedValue(workfileFusionAICameraViewKt$WorkfileFusionAICameraView$5$1RememberedValue);
                }
                KFunction kFunction2 = (KFunction) workfileFusionAICameraViewKt$WorkfileFusionAICameraView$5$1RememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -529906462, "CC(remember):WorkfileFusionAICameraView.kt#9igjgp");
                boolean zChanged6 = composerStartRestartGroup.changed(stateCollectAsState) | composerStartRestartGroup.changedInstance(viewModel);
                if ((i16 & 3670016) == 1048576) {
                    z9 = z5;
                } else {
                    z9 = false;
                }
                zChangedInstance3 = zChanged6 | z9 | composerStartRestartGroup.changedInstance(applicationDialog) | composerStartRestartGroup.changedInstance(lifecycleOwner);
                Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance3) {
                    applicationDialog2 = applicationDialog;
                    str = "CC(remember):WorkfileFusionAICameraView.kt#9igjgp";
                    lifecycleOwner2 = lifecycleOwner;
                    state = stateCollectAsState;
                    i17 = 8388608;
                    function12 = function10;
                    workfileFusionAICameraViewKt$WorkfileFusionAICameraView$6$1 = new WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$6$1(viewModel, function12, applicationDialog2, lifecycleOwner2, state, null);
                    composerStartRestartGroup.updateRememberedValue(workfileFusionAICameraViewKt$WorkfileFusionAICameraView$6$1);
                } else {
                    applicationDialog2 = applicationDialog;
                    str = "CC(remember):WorkfileFusionAICameraView.kt#9igjgp";
                    lifecycleOwner2 = lifecycleOwner;
                    state = stateCollectAsState;
                    i17 = 8388608;
                    function12 = function10;
                    workfileFusionAICameraViewKt$WorkfileFusionAICameraView$6$1 = new WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$6$1(viewModel, function12, applicationDialog2, lifecycleOwner2, state, null);
                    composerStartRestartGroup.updateRememberedValue(workfileFusionAICameraViewKt$WorkfileFusionAICameraView$6$1);
                }
                Function4 function18 = (Function4) workfileFusionAICameraViewKt$WorkfileFusionAICameraView$6$1;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -529844051, str);
                zChangedInstance4 = composerStartRestartGroup.changedInstance(viewModel);
                workfileFusionAICameraViewKt$WorkfileFusionAICameraView$7$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance4) {
                    workfileFusionAICameraViewKt$WorkfileFusionAICameraView$7$1RememberedValue = new WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$7$1(viewModel, null);
                    composerStartRestartGroup.updateRememberedValue(workfileFusionAICameraViewKt$WorkfileFusionAICameraView$7$1RememberedValue);
                } else {
                    workfileFusionAICameraViewKt$WorkfileFusionAICameraView$7$1RememberedValue = new WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$7$1(viewModel, null);
                    composerStartRestartGroup.updateRememberedValue(workfileFusionAICameraViewKt$WorkfileFusionAICameraView$7$1RememberedValue);
                }
                Function2 function19 = (Function2) workfileFusionAICameraViewKt$WorkfileFusionAICameraView$7$1RememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -529840734, str);
                zChangedInstance5 = composerStartRestartGroup.changedInstance(viewModel);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance5) {
                    objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraViewKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkfileFusionAICameraViewKt.WorkfileFusionAICameraView$lambda$15$0(viewModel);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraViewKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkfileFusionAICameraViewKt.WorkfileFusionAICameraView$lambda$15$0(viewModel);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                Function0 function110 = (Function0) objRememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Function1 function111 = (Function1) kFunction2;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -529834370, str);
                boolean zChangedInstance10 = composerStartRestartGroup.changedInstance(lifecycleOwner2) | composerStartRestartGroup.changedInstance(viewModel);
                if ((i16 & 29360128) == i17) {
                    z8 = z5;
                }
                zChangedInstance6 = zChangedInstance10 | z8 | composerStartRestartGroup.changedInstance(applicationDialog2);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance6) {
                    objRememberedValue4 = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraViewKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkfileFusionAICameraViewKt.WorkfileFusionAICameraView$lambda$16$0(lifecycleOwner2, viewModel, function11, applicationDialog2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                } else {
                    objRememberedValue4 = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraViewKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkfileFusionAICameraViewKt.WorkfileFusionAICameraView$lambda$16$0(lifecycleOwner2, viewModel, function11, applicationDialog2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                Function0 function112 = (Function0) objRememberedValue4;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -529916559, str);
                zChanged2 = composerStartRestartGroup.changed(state) | composerStartRestartGroup.changedInstance(lifecycleOwner2) | composerStartRestartGroup.changedInstance(applicationDialog2);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (zChanged2) {
                    objRememberedValue5 = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraViewKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Boolean.valueOf(WorkfileFusionAICameraViewKt.WorkfileFusionAICameraView$lambda$17$0(state, lifecycleOwner2, applicationDialog2));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                } else {
                    objRememberedValue5 = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraViewKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Boolean.valueOf(WorkfileFusionAICameraViewKt.WorkfileFusionAICameraView$lambda$17$0(state, lifecycleOwner2, applicationDialog2));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                int i22 = i16 << 9;
                int i23 = ((i16 >> 3) & 112) | (i22 & 3670016) | (i22 & 29360128);
                Modifier modifier5 = modifier3;
                composer2 = composerStartRestartGroup;
                FusionAICameraViewKt.FusionAICameraView(cameraViewModel2, modifier5, function18, function19, function110, function111, i15, z, function112, (Function0) objRememberedValue5, composer2, i23, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function5 = function7;
                modifier2 = modifier5;
                i14 = i15;
                function6 = function11;
                function4 = function12;
            } else {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                function4 = function2;
                function5 = function3;
                i14 = i6;
                modifier2 = modifier;
                function6 = function0;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraViewKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return WorkfileFusionAICameraViewKt.WorkfileFusionAICameraView$lambda$18(j, viewModel, modifier2, i14, z, function5, function4, function6, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 384;
        i5 = i3 & 8;
        if (i5 != 0) {
            if ((i2 & 3072) == 0) {
                i6 = i;
                if (composerStartRestartGroup.changed(i6)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i4 |= i7;
            }
            if ((i2 & 24576) != 0) {
                if (composerStartRestartGroup.changed(z)) {
                    i18 = 16384;
                } else {
                    i18 = 8192;
                }
                i4 |= i18;
            }
            i8 = i3 & 32;
            if (i8 != 0) {
                i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                function3 = function1;
            } else {
                function3 = function1;
                if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changedInstance(function3)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i4 |= i9;
                }
            }
            i10 = i3 & 64;
            if (i10 != 0) {
                i4 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (composerStartRestartGroup.changedInstance(function2)) {
                    i11 = 1048576;
                } else {
                    i11 = 524288;
                }
                i4 |= i11;
            }
            i12 = i3 & 128;
            if (i12 != 0) {
                i4 |= 12582912;
            } else if ((i2 & 12582912) == 0) {
                if (composerStartRestartGroup.changedInstance(function0)) {
                    i13 = 8388608;
                } else {
                    i13 = 4194304;
                }
                i4 |= i13;
            }
            if ((i4 & 4793491) != 4793490) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z2, i4 & 1)) {
                if (i19 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier;
                }
                if (i5 != 0) {
                    i15 = 1;
                } else {
                    i15 = i6;
                }
                if (i8 != 0) {
                    function7 = null;
                } else {
                    function7 = function3;
                }
                if (i10 != 0) {
                    function8 = null;
                } else {
                    function8 = function2;
                }
                if (i12 != 0) {
                    function9 = null;
                } else {
                    function9 = function0;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(21794824, i4, -1, "com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraView (WorkfileFusionAICameraView.kt:41)");
                }
                ProvidableCompositionLocal<Context> localContext3 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume9 = composerStartRestartGroup.consume(localContext3);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ProvidableCompositionLocal<ApplicationDialog> localAppDialog3 = LocalAppDialogCompositionKt.getLocalAppDialog();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume10 = composerStartRestartGroup.consume(localAppDialog3);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                applicationDialog = (ApplicationDialog) objConsume10;
                ProvidableCompositionLocal<NavHostController> localNavController3 = LocalNavControllerKt.getLocalNavController();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume11 = composerStartRestartGroup.consume(localNavController3);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                navHostController = (NavHostController) objConsume11;
                ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner3 = LocalLifecycleOwnerKt.getLocalLifecycleOwner();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume12 = composerStartRestartGroup.consume(localLifecycleOwner3);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                lifecycleOwner = (LifecycleOwner) objConsume12;
                i16 = i4;
                function10 = function8;
                stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
                function11 = function9;
                stateCollectAsState2 = SnapshotStateKt.collectAsState(viewModel.getCameraViewModel().getModel(), null, composerStartRestartGroup, 0, 1);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -529987094, "CC(remember):WorkfileFusionAICameraView.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    MutableState mutableStateMutableStateOf$default5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default5);
                    objRememberedValue = mutableStateMutableStateOf$default5;
                }
                mutableState = (MutableState) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -529983406, "CC(remember):WorkfileFusionAICameraView.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    MutableState mutableStateMutableStateOf$default6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default6);
                    objRememberedValue2 = mutableStateMutableStateOf$default6;
                }
                mutableState2 = (MutableState) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                StateFlow<Boolean> stateFlowIsActivated3 = viewModel.isActivated();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -529980131, "CC(remember):WorkfileFusionAICameraView.kt#9igjgp");
                zChangedInstance = composerStartRestartGroup.changedInstance(viewModel) | composerStartRestartGroup.changedInstance(applicationDialog);
                workfileFusionAICameraViewKt$WorkfileFusionAICameraView$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance) {
                    workfileFusionAICameraViewKt$WorkfileFusionAICameraView$1$1RememberedValue = new WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$1$1(viewModel, applicationDialog, null);
                    composerStartRestartGroup.updateRememberedValue(workfileFusionAICameraViewKt$WorkfileFusionAICameraView$1$1RememberedValue);
                } else {
                    workfileFusionAICameraViewKt$WorkfileFusionAICameraView$1$1RememberedValue = new WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$1$1(viewModel, applicationDialog, null);
                    composerStartRestartGroup.updateRememberedValue(workfileFusionAICameraViewKt$WorkfileFusionAICameraView$1$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(stateFlowIsActivated3, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) workfileFusionAICameraViewKt$WorkfileFusionAICameraView$1$1RememberedValue, composerStartRestartGroup, 0);
                Boolean boolValueOf3 = Boolean.valueOf(WorkfileFusionAICameraView$lambda$0(stateCollectAsState).isPhotoViewerShowing());
                SharedWorkfilePhotoViewerModel photoViewerModel3 = WorkfileFusionAICameraView$lambda$0(stateCollectAsState).getPhotoViewerModel();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -529960084, "CC(remember):WorkfileFusionAICameraView.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(stateCollectAsState);
                workfileFusionAICameraViewKt$WorkfileFusionAICameraView$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    workfileFusionAICameraViewKt$WorkfileFusionAICameraView$2$1RememberedValue = new WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$2$1(stateCollectAsState, mutableState, null);
                    composerStartRestartGroup.updateRememberedValue(workfileFusionAICameraViewKt$WorkfileFusionAICameraView$2$1RememberedValue);
                } else {
                    workfileFusionAICameraViewKt$WorkfileFusionAICameraView$2$1RememberedValue = new WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$2$1(stateCollectAsState, mutableState, null);
                    composerStartRestartGroup.updateRememberedValue(workfileFusionAICameraViewKt$WorkfileFusionAICameraView$2$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(boolValueOf3, photoViewerModel3, (Function2) workfileFusionAICameraViewKt$WorkfileFusionAICameraView$2$1RememberedValue, composerStartRestartGroup, 0);
                SharedWorkfilePhotoViewerModel sharedWorkfilePhotoViewerModelWorkfileFusionAICameraView$lambda$5 = WorkfileFusionAICameraView$lambda$3(mutableState);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -529952458, "CC(remember):WorkfileFusionAICameraView.kt#9igjgp");
                boolean zChangedInstance11 = composerStartRestartGroup.changedInstance(navHostController);
                if ((i16 & 14) == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = zChangedInstance11 | z3;
                workfileFusionAICameraViewKt$WorkfileFusionAICameraView$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (z4) {
                    z5 = true;
                    workfileFusionAICameraViewKt$WorkfileFusionAICameraView$3$1RememberedValue = new WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$3$1(navHostController, j, mutableState, null);
                    composerStartRestartGroup.updateRememberedValue(workfileFusionAICameraViewKt$WorkfileFusionAICameraView$3$1RememberedValue);
                } else {
                    z5 = true;
                    workfileFusionAICameraViewKt$WorkfileFusionAICameraView$3$1RememberedValue = new WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$3$1(navHostController, j, mutableState, null);
                    composerStartRestartGroup.updateRememberedValue(workfileFusionAICameraViewKt$WorkfileFusionAICameraView$3$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(sharedWorkfilePhotoViewerModelWorkfileFusionAICameraView$lambda$5, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) workfileFusionAICameraViewKt$WorkfileFusionAICameraView$3$1RememberedValue, composerStartRestartGroup, 0);
                String latestSessionCapturedImageGuid3 = WorkfileFusionAICameraView$lambda$1(stateCollectAsState2).getLatestSessionCapturedImageGuid();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -529938237, "CC(remember):WorkfileFusionAICameraView.kt#9igjgp");
                boolean zChanged7 = composerStartRestartGroup.changed(stateCollectAsState2);
                if ((i16 & 458752) == 131072) {
                    z6 = z5;
                } else {
                    z6 = false;
                }
                z7 = zChanged7 | z6;
                workfileFusionAICameraViewKt$WorkfileFusionAICameraView$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (z7) {
                    workfileFusionAICameraViewKt$WorkfileFusionAICameraView$4$1RememberedValue = new WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$4$1(function7, stateCollectAsState2, mutableState2, null);
                    composerStartRestartGroup.updateRememberedValue(workfileFusionAICameraViewKt$WorkfileFusionAICameraView$4$1RememberedValue);
                } else {
                    workfileFusionAICameraViewKt$WorkfileFusionAICameraView$4$1RememberedValue = new WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$4$1(function7, stateCollectAsState2, mutableState2, null);
                    composerStartRestartGroup.updateRememberedValue(workfileFusionAICameraViewKt$WorkfileFusionAICameraView$4$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(latestSessionCapturedImageGuid3, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) workfileFusionAICameraViewKt$WorkfileFusionAICameraView$4$1RememberedValue, composerStartRestartGroup, 0);
                z8 = false;
                FusionAICameraViewModel cameraViewModel3 = viewModel.getCameraViewModel();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -529837948, "CC(remember):WorkfileFusionAICameraView.kt#9igjgp");
                zChangedInstance2 = composerStartRestartGroup.changedInstance(viewModel);
                workfileFusionAICameraViewKt$WorkfileFusionAICameraView$5$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance2) {
                    workfileFusionAICameraViewKt$WorkfileFusionAICameraView$5$1RememberedValue = new WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$5$1(viewModel);
                    composerStartRestartGroup.updateRememberedValue(workfileFusionAICameraViewKt$WorkfileFusionAICameraView$5$1RememberedValue);
                } else {
                    workfileFusionAICameraViewKt$WorkfileFusionAICameraView$5$1RememberedValue = new WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$5$1(viewModel);
                    composerStartRestartGroup.updateRememberedValue(workfileFusionAICameraViewKt$WorkfileFusionAICameraView$5$1RememberedValue);
                }
                KFunction kFunction3 = (KFunction) workfileFusionAICameraViewKt$WorkfileFusionAICameraView$5$1RememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -529906462, "CC(remember):WorkfileFusionAICameraView.kt#9igjgp");
                boolean zChanged8 = composerStartRestartGroup.changed(stateCollectAsState) | composerStartRestartGroup.changedInstance(viewModel);
                if ((i16 & 3670016) == 1048576) {
                    z9 = z5;
                } else {
                    z9 = false;
                }
                zChangedInstance3 = zChanged8 | z9 | composerStartRestartGroup.changedInstance(applicationDialog) | composerStartRestartGroup.changedInstance(lifecycleOwner);
                Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance3) {
                    applicationDialog2 = applicationDialog;
                    str = "CC(remember):WorkfileFusionAICameraView.kt#9igjgp";
                    lifecycleOwner2 = lifecycleOwner;
                    state = stateCollectAsState;
                    i17 = 8388608;
                    function12 = function10;
                    workfileFusionAICameraViewKt$WorkfileFusionAICameraView$6$1 = new WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$6$1(viewModel, function12, applicationDialog2, lifecycleOwner2, state, null);
                    composerStartRestartGroup.updateRememberedValue(workfileFusionAICameraViewKt$WorkfileFusionAICameraView$6$1);
                } else {
                    applicationDialog2 = applicationDialog;
                    str = "CC(remember):WorkfileFusionAICameraView.kt#9igjgp";
                    lifecycleOwner2 = lifecycleOwner;
                    state = stateCollectAsState;
                    i17 = 8388608;
                    function12 = function10;
                    workfileFusionAICameraViewKt$WorkfileFusionAICameraView$6$1 = new WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$6$1(viewModel, function12, applicationDialog2, lifecycleOwner2, state, null);
                    composerStartRestartGroup.updateRememberedValue(workfileFusionAICameraViewKt$WorkfileFusionAICameraView$6$1);
                }
                Function4 function113 = (Function4) workfileFusionAICameraViewKt$WorkfileFusionAICameraView$6$1;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -529844051, str);
                zChangedInstance4 = composerStartRestartGroup.changedInstance(viewModel);
                workfileFusionAICameraViewKt$WorkfileFusionAICameraView$7$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance4) {
                    workfileFusionAICameraViewKt$WorkfileFusionAICameraView$7$1RememberedValue = new WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$7$1(viewModel, null);
                    composerStartRestartGroup.updateRememberedValue(workfileFusionAICameraViewKt$WorkfileFusionAICameraView$7$1RememberedValue);
                } else {
                    workfileFusionAICameraViewKt$WorkfileFusionAICameraView$7$1RememberedValue = new WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$7$1(viewModel, null);
                    composerStartRestartGroup.updateRememberedValue(workfileFusionAICameraViewKt$WorkfileFusionAICameraView$7$1RememberedValue);
                }
                Function2 function114 = (Function2) workfileFusionAICameraViewKt$WorkfileFusionAICameraView$7$1RememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -529840734, str);
                zChangedInstance5 = composerStartRestartGroup.changedInstance(viewModel);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance5) {
                    objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraViewKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkfileFusionAICameraViewKt.WorkfileFusionAICameraView$lambda$15$0(viewModel);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraViewKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkfileFusionAICameraViewKt.WorkfileFusionAICameraView$lambda$15$0(viewModel);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                Function0 function115 = (Function0) objRememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Function1 function116 = (Function1) kFunction3;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -529834370, str);
                boolean zChangedInstance12 = composerStartRestartGroup.changedInstance(lifecycleOwner2) | composerStartRestartGroup.changedInstance(viewModel);
                if ((i16 & 29360128) == i17) {
                    z8 = z5;
                }
                zChangedInstance6 = zChangedInstance12 | z8 | composerStartRestartGroup.changedInstance(applicationDialog2);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance6) {
                    objRememberedValue4 = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraViewKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkfileFusionAICameraViewKt.WorkfileFusionAICameraView$lambda$16$0(lifecycleOwner2, viewModel, function11, applicationDialog2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                } else {
                    objRememberedValue4 = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraViewKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkfileFusionAICameraViewKt.WorkfileFusionAICameraView$lambda$16$0(lifecycleOwner2, viewModel, function11, applicationDialog2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                Function0 function117 = (Function0) objRememberedValue4;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -529916559, str);
                zChanged2 = composerStartRestartGroup.changed(state) | composerStartRestartGroup.changedInstance(lifecycleOwner2) | composerStartRestartGroup.changedInstance(applicationDialog2);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (zChanged2) {
                    objRememberedValue5 = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraViewKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Boolean.valueOf(WorkfileFusionAICameraViewKt.WorkfileFusionAICameraView$lambda$17$0(state, lifecycleOwner2, applicationDialog2));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                } else {
                    objRememberedValue5 = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraViewKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Boolean.valueOf(WorkfileFusionAICameraViewKt.WorkfileFusionAICameraView$lambda$17$0(state, lifecycleOwner2, applicationDialog2));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                int i24 = i16 << 9;
                int i25 = ((i16 >> 3) & 112) | (i24 & 3670016) | (i24 & 29360128);
                Modifier modifier6 = modifier3;
                composer2 = composerStartRestartGroup;
                FusionAICameraViewKt.FusionAICameraView(cameraViewModel3, modifier6, function113, function114, function115, function116, i15, z, function117, (Function0) objRememberedValue5, composer2, i25, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function5 = function7;
                modifier2 = modifier6;
                i14 = i15;
                function6 = function11;
                function4 = function12;
            } else {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                function4 = function2;
                function5 = function3;
                i14 = i6;
                modifier2 = modifier;
                function6 = function0;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraViewKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return WorkfileFusionAICameraViewKt.WorkfileFusionAICameraView$lambda$18(j, viewModel, modifier2, i14, z, function5, function4, function6, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 3072;
        i6 = i;
        if ((i2 & 24576) != 0) {
            if (composerStartRestartGroup.changed(z)) {
                i18 = 16384;
            } else {
                i18 = 8192;
            }
            i4 |= i18;
        }
        i8 = i3 & 32;
        if (i8 != 0) {
            i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            function3 = function1;
        } else {
            function3 = function1;
            if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                if (composerStartRestartGroup.changedInstance(function3)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i4 |= i9;
            }
        }
        i10 = i3 & 64;
        if (i10 != 0) {
            i4 |= 1572864;
        } else if ((i2 & 1572864) == 0) {
            if (composerStartRestartGroup.changedInstance(function2)) {
                i11 = 1048576;
            } else {
                i11 = 524288;
            }
            i4 |= i11;
        }
        i12 = i3 & 128;
        if (i12 != 0) {
            i4 |= 12582912;
        } else if ((i2 & 12582912) == 0) {
            if (composerStartRestartGroup.changedInstance(function0)) {
                i13 = 8388608;
            } else {
                i13 = 4194304;
            }
            i4 |= i13;
        }
        if ((i4 & 4793491) != 4793490) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (composerStartRestartGroup.shouldExecute(z2, i4 & 1)) {
            if (i19 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier;
            }
            if (i5 != 0) {
                i15 = 1;
            } else {
                i15 = i6;
            }
            if (i8 != 0) {
                function7 = null;
            } else {
                function7 = function3;
            }
            if (i10 != 0) {
                function8 = null;
            } else {
                function8 = function2;
            }
            if (i12 != 0) {
                function9 = null;
            } else {
                function9 = function0;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(21794824, i4, -1, "com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraView (WorkfileFusionAICameraView.kt:41)");
            }
            ProvidableCompositionLocal<Context> localContext4 = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume13 = composerStartRestartGroup.consume(localContext4);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ProvidableCompositionLocal<ApplicationDialog> localAppDialog4 = LocalAppDialogCompositionKt.getLocalAppDialog();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume14 = composerStartRestartGroup.consume(localAppDialog4);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            applicationDialog = (ApplicationDialog) objConsume14;
            ProvidableCompositionLocal<NavHostController> localNavController4 = LocalNavControllerKt.getLocalNavController();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume15 = composerStartRestartGroup.consume(localNavController4);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            navHostController = (NavHostController) objConsume15;
            ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner4 = LocalLifecycleOwnerKt.getLocalLifecycleOwner();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume16 = composerStartRestartGroup.consume(localLifecycleOwner4);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            lifecycleOwner = (LifecycleOwner) objConsume16;
            i16 = i4;
            function10 = function8;
            stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
            function11 = function9;
            stateCollectAsState2 = SnapshotStateKt.collectAsState(viewModel.getCameraViewModel().getModel(), null, composerStartRestartGroup, 0, 1);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -529987094, "CC(remember):WorkfileFusionAICameraView.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default7);
                objRememberedValue = mutableStateMutableStateOf$default7;
            }
            mutableState = (MutableState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -529983406, "CC(remember):WorkfileFusionAICameraView.kt#9igjgp");
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default8);
                objRememberedValue2 = mutableStateMutableStateOf$default8;
            }
            mutableState2 = (MutableState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            StateFlow<Boolean> stateFlowIsActivated4 = viewModel.isActivated();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -529980131, "CC(remember):WorkfileFusionAICameraView.kt#9igjgp");
            zChangedInstance = composerStartRestartGroup.changedInstance(viewModel) | composerStartRestartGroup.changedInstance(applicationDialog);
            workfileFusionAICameraViewKt$WorkfileFusionAICameraView$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance) {
                workfileFusionAICameraViewKt$WorkfileFusionAICameraView$1$1RememberedValue = new WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$1$1(viewModel, applicationDialog, null);
                composerStartRestartGroup.updateRememberedValue(workfileFusionAICameraViewKt$WorkfileFusionAICameraView$1$1RememberedValue);
            } else {
                workfileFusionAICameraViewKt$WorkfileFusionAICameraView$1$1RememberedValue = new WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$1$1(viewModel, applicationDialog, null);
                composerStartRestartGroup.updateRememberedValue(workfileFusionAICameraViewKt$WorkfileFusionAICameraView$1$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(stateFlowIsActivated4, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) workfileFusionAICameraViewKt$WorkfileFusionAICameraView$1$1RememberedValue, composerStartRestartGroup, 0);
            Boolean boolValueOf4 = Boolean.valueOf(WorkfileFusionAICameraView$lambda$0(stateCollectAsState).isPhotoViewerShowing());
            SharedWorkfilePhotoViewerModel photoViewerModel4 = WorkfileFusionAICameraView$lambda$0(stateCollectAsState).getPhotoViewerModel();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -529960084, "CC(remember):WorkfileFusionAICameraView.kt#9igjgp");
            zChanged = composerStartRestartGroup.changed(stateCollectAsState);
            workfileFusionAICameraViewKt$WorkfileFusionAICameraView$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged) {
                workfileFusionAICameraViewKt$WorkfileFusionAICameraView$2$1RememberedValue = new WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$2$1(stateCollectAsState, mutableState, null);
                composerStartRestartGroup.updateRememberedValue(workfileFusionAICameraViewKt$WorkfileFusionAICameraView$2$1RememberedValue);
            } else {
                workfileFusionAICameraViewKt$WorkfileFusionAICameraView$2$1RememberedValue = new WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$2$1(stateCollectAsState, mutableState, null);
                composerStartRestartGroup.updateRememberedValue(workfileFusionAICameraViewKt$WorkfileFusionAICameraView$2$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(boolValueOf4, photoViewerModel4, (Function2) workfileFusionAICameraViewKt$WorkfileFusionAICameraView$2$1RememberedValue, composerStartRestartGroup, 0);
            SharedWorkfilePhotoViewerModel sharedWorkfilePhotoViewerModelWorkfileFusionAICameraView$lambda$6 = WorkfileFusionAICameraView$lambda$3(mutableState);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -529952458, "CC(remember):WorkfileFusionAICameraView.kt#9igjgp");
            boolean zChangedInstance13 = composerStartRestartGroup.changedInstance(navHostController);
            if ((i16 & 14) == 4) {
                z3 = true;
            } else {
                z3 = false;
            }
            z4 = zChangedInstance13 | z3;
            workfileFusionAICameraViewKt$WorkfileFusionAICameraView$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (z4) {
                z5 = true;
                workfileFusionAICameraViewKt$WorkfileFusionAICameraView$3$1RememberedValue = new WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$3$1(navHostController, j, mutableState, null);
                composerStartRestartGroup.updateRememberedValue(workfileFusionAICameraViewKt$WorkfileFusionAICameraView$3$1RememberedValue);
            } else {
                z5 = true;
                workfileFusionAICameraViewKt$WorkfileFusionAICameraView$3$1RememberedValue = new WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$3$1(navHostController, j, mutableState, null);
                composerStartRestartGroup.updateRememberedValue(workfileFusionAICameraViewKt$WorkfileFusionAICameraView$3$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(sharedWorkfilePhotoViewerModelWorkfileFusionAICameraView$lambda$6, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) workfileFusionAICameraViewKt$WorkfileFusionAICameraView$3$1RememberedValue, composerStartRestartGroup, 0);
            String latestSessionCapturedImageGuid4 = WorkfileFusionAICameraView$lambda$1(stateCollectAsState2).getLatestSessionCapturedImageGuid();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -529938237, "CC(remember):WorkfileFusionAICameraView.kt#9igjgp");
            boolean zChanged9 = composerStartRestartGroup.changed(stateCollectAsState2);
            if ((i16 & 458752) == 131072) {
                z6 = z5;
            } else {
                z6 = false;
            }
            z7 = zChanged9 | z6;
            workfileFusionAICameraViewKt$WorkfileFusionAICameraView$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (z7) {
                workfileFusionAICameraViewKt$WorkfileFusionAICameraView$4$1RememberedValue = new WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$4$1(function7, stateCollectAsState2, mutableState2, null);
                composerStartRestartGroup.updateRememberedValue(workfileFusionAICameraViewKt$WorkfileFusionAICameraView$4$1RememberedValue);
            } else {
                workfileFusionAICameraViewKt$WorkfileFusionAICameraView$4$1RememberedValue = new WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$4$1(function7, stateCollectAsState2, mutableState2, null);
                composerStartRestartGroup.updateRememberedValue(workfileFusionAICameraViewKt$WorkfileFusionAICameraView$4$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(latestSessionCapturedImageGuid4, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) workfileFusionAICameraViewKt$WorkfileFusionAICameraView$4$1RememberedValue, composerStartRestartGroup, 0);
            z8 = false;
            FusionAICameraViewModel cameraViewModel4 = viewModel.getCameraViewModel();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -529837948, "CC(remember):WorkfileFusionAICameraView.kt#9igjgp");
            zChangedInstance2 = composerStartRestartGroup.changedInstance(viewModel);
            workfileFusionAICameraViewKt$WorkfileFusionAICameraView$5$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2) {
                workfileFusionAICameraViewKt$WorkfileFusionAICameraView$5$1RememberedValue = new WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$5$1(viewModel);
                composerStartRestartGroup.updateRememberedValue(workfileFusionAICameraViewKt$WorkfileFusionAICameraView$5$1RememberedValue);
            } else {
                workfileFusionAICameraViewKt$WorkfileFusionAICameraView$5$1RememberedValue = new WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$5$1(viewModel);
                composerStartRestartGroup.updateRememberedValue(workfileFusionAICameraViewKt$WorkfileFusionAICameraView$5$1RememberedValue);
            }
            KFunction kFunction4 = (KFunction) workfileFusionAICameraViewKt$WorkfileFusionAICameraView$5$1RememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -529906462, "CC(remember):WorkfileFusionAICameraView.kt#9igjgp");
            boolean zChanged10 = composerStartRestartGroup.changed(stateCollectAsState) | composerStartRestartGroup.changedInstance(viewModel);
            if ((i16 & 3670016) == 1048576) {
                z9 = z5;
            } else {
                z9 = false;
            }
            zChangedInstance3 = zChanged10 | z9 | composerStartRestartGroup.changedInstance(applicationDialog) | composerStartRestartGroup.changedInstance(lifecycleOwner);
            Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance3) {
                applicationDialog2 = applicationDialog;
                str = "CC(remember):WorkfileFusionAICameraView.kt#9igjgp";
                lifecycleOwner2 = lifecycleOwner;
                state = stateCollectAsState;
                i17 = 8388608;
                function12 = function10;
                workfileFusionAICameraViewKt$WorkfileFusionAICameraView$6$1 = new WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$6$1(viewModel, function12, applicationDialog2, lifecycleOwner2, state, null);
                composerStartRestartGroup.updateRememberedValue(workfileFusionAICameraViewKt$WorkfileFusionAICameraView$6$1);
            } else {
                applicationDialog2 = applicationDialog;
                str = "CC(remember):WorkfileFusionAICameraView.kt#9igjgp";
                lifecycleOwner2 = lifecycleOwner;
                state = stateCollectAsState;
                i17 = 8388608;
                function12 = function10;
                workfileFusionAICameraViewKt$WorkfileFusionAICameraView$6$1 = new WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$6$1(viewModel, function12, applicationDialog2, lifecycleOwner2, state, null);
                composerStartRestartGroup.updateRememberedValue(workfileFusionAICameraViewKt$WorkfileFusionAICameraView$6$1);
            }
            Function4 function118 = (Function4) workfileFusionAICameraViewKt$WorkfileFusionAICameraView$6$1;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -529844051, str);
            zChangedInstance4 = composerStartRestartGroup.changedInstance(viewModel);
            workfileFusionAICameraViewKt$WorkfileFusionAICameraView$7$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance4) {
                workfileFusionAICameraViewKt$WorkfileFusionAICameraView$7$1RememberedValue = new WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$7$1(viewModel, null);
                composerStartRestartGroup.updateRememberedValue(workfileFusionAICameraViewKt$WorkfileFusionAICameraView$7$1RememberedValue);
            } else {
                workfileFusionAICameraViewKt$WorkfileFusionAICameraView$7$1RememberedValue = new WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$7$1(viewModel, null);
                composerStartRestartGroup.updateRememberedValue(workfileFusionAICameraViewKt$WorkfileFusionAICameraView$7$1RememberedValue);
            }
            Function2 function119 = (Function2) workfileFusionAICameraViewKt$WorkfileFusionAICameraView$7$1RememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -529840734, str);
            zChangedInstance5 = composerStartRestartGroup.changedInstance(viewModel);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance5) {
                objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WorkfileFusionAICameraViewKt.WorkfileFusionAICameraView$lambda$15$0(viewModel);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            } else {
                objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WorkfileFusionAICameraViewKt.WorkfileFusionAICameraView$lambda$15$0(viewModel);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            Function0 function1110 = (Function0) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Function1 function1111 = (Function1) kFunction4;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -529834370, str);
            boolean zChangedInstance14 = composerStartRestartGroup.changedInstance(lifecycleOwner2) | composerStartRestartGroup.changedInstance(viewModel);
            if ((i16 & 29360128) == i17) {
                z8 = z5;
            }
            zChangedInstance6 = zChangedInstance14 | z8 | composerStartRestartGroup.changedInstance(applicationDialog2);
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance6) {
                objRememberedValue4 = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WorkfileFusionAICameraViewKt.WorkfileFusionAICameraView$lambda$16$0(lifecycleOwner2, viewModel, function11, applicationDialog2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            } else {
                objRememberedValue4 = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WorkfileFusionAICameraViewKt.WorkfileFusionAICameraView$lambda$16$0(lifecycleOwner2, viewModel, function11, applicationDialog2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            Function0 function1112 = (Function0) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -529916559, str);
            zChanged2 = composerStartRestartGroup.changed(state) | composerStartRestartGroup.changedInstance(lifecycleOwner2) | composerStartRestartGroup.changedInstance(applicationDialog2);
            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChanged2) {
                objRememberedValue5 = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraViewKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(WorkfileFusionAICameraViewKt.WorkfileFusionAICameraView$lambda$17$0(state, lifecycleOwner2, applicationDialog2));
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            } else {
                objRememberedValue5 = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraViewKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(WorkfileFusionAICameraViewKt.WorkfileFusionAICameraView$lambda$17$0(state, lifecycleOwner2, applicationDialog2));
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            int i26 = i16 << 9;
            int i27 = ((i16 >> 3) & 112) | (i26 & 3670016) | (i26 & 29360128);
            Modifier modifier7 = modifier3;
            composer2 = composerStartRestartGroup;
            FusionAICameraViewKt.FusionAICameraView(cameraViewModel4, modifier7, function118, function119, function1110, function1111, i15, z, function1112, (Function0) objRememberedValue5, composer2, i27, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function5 = function7;
            modifier2 = modifier7;
            i14 = i15;
            function6 = function11;
            function4 = function12;
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            function4 = function2;
            function5 = function3;
            i14 = i6;
            modifier2 = modifier;
            function6 = function0;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraViewKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WorkfileFusionAICameraViewKt.WorkfileFusionAICameraView$lambda$18(j, viewModel, modifier2, i14, z, function5, function4, function6, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SharedWorkfilePhotoViewerModel WorkfileFusionAICameraView$lambda$3(MutableState<SharedWorkfilePhotoViewerModel> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String WorkfileFusionAICameraView$lambda$6(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final void WorkfileFusionAICameraView$onMaxPhotosReached(LifecycleOwner lifecycleOwner, ApplicationDialog applicationDialog) {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), Dispatchers.getMain().getImmediate(), null, new WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$onMaxPhotosReached$1(applicationDialog, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean WorkfileFusionAICameraView$lambda$17$0(State state, LifecycleOwner lifecycleOwner, ApplicationDialog applicationDialog) {
        boolean z = !WorkfileFusionAICameraView$lambda$0(state).isRetakeMode() && WorkfileFusionAICameraView$lambda$0(state).getAttachments().size() >= 300;
        if (z) {
            WorkfileFusionAICameraView$onMaxPhotosReached(lifecycleOwner, applicationDialog);
        }
        return !z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WorkfileFusionAICameraView$lambda$15$0(WorkfileFusionAICameraViewModel workfileFusionAICameraViewModel) {
        workfileFusionAICameraViewModel.onDataDetectorInactive();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WorkfileFusionAICameraView$lambda$16$0(LifecycleOwner lifecycleOwner, WorkfileFusionAICameraViewModel workfileFusionAICameraViewModel, Function0 function0, ApplicationDialog applicationDialog) {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, null, new WorkfileFusionAICameraViewKt$WorkfileFusionAICameraView$9$1$1(workfileFusionAICameraViewModel, function0, applicationDialog, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WorkfileFusionAICameraModel WorkfileFusionAICameraView$lambda$0(State<WorkfileFusionAICameraModel> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FusionAICameraModel WorkfileFusionAICameraView$lambda$1(State<FusionAICameraModel> state) {
        return state.getValue();
    }
}
