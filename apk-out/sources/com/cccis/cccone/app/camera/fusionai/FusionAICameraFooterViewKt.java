package com.cccis.cccone.app.camera.fusionai;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.interaction.PressInteractionKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.CachedKt;
import androidx.compose.material3.IconKt;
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
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.RotateKt;
import androidx.compose.ui.draw.ScaleKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.profileinstaller.ProfileVerifier;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraMode;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraModel;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FusionAICameraFooterView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u001aY\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00040\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0001¢\u0006\u0002\u0010\u0011\u001a-\u0010\u0012\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0003¢\u0006\u0002\u0010\u0013\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002¨\u0006\u0014²\u0006\n\u0010\u0015\u001a\u00020\u0016X\u008a\u0084\u0002²\u0006\n\u0010\u0017\u001a\u00020\u000eX\u008a\u0084\u0002"}, d2 = {"FooterHintAreaHeight", "Landroidx/compose/ui/unit/Dp;", "F", "FusionAICameraFooterView", "", "cameraViewModel", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAICameraViewModel;", "onThumbnailTapped", "Lkotlin/Function1;", "", "onCaptureClick", "Lkotlin/Function0;", "onFlipClick", "canCapture", "", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAICameraViewModel;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "FusionAIShutterButton", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "androidApp", "model", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAICameraModel;", "isPressed"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class FusionAICameraFooterViewKt {
    private static final float FooterHintAreaHeight = Dp.m9424constructorimpl(24.0f);

    static final Unit FusionAICameraFooterView$lambda$7(FusionAICameraViewModel fusionAICameraViewModel, Function1 function1, Function0 function0, Function0 function2, boolean z, Modifier modifier, int i, int i2, Composer composer, int i3) {
        FusionAICameraFooterView(fusionAICameraViewModel, function1, function0, function2, z, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit FusionAIShutterButton$lambda$4(boolean z, Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) {
        FusionAIShutterButton(z, function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x036b  */
    /* JADX WARN: Code duplicated, block: B:105:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:108:0x0448  */
    /* JADX WARN: Code duplicated, block: B:111:0x0454  */
    /* JADX WARN: Code duplicated, block: B:112:0x0458  */
    /* JADX WARN: Code duplicated, block: B:115:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:119:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:121:0x04d5  */
    /* JADX WARN: Code duplicated, block: B:122:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:125:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:127:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:131:0x05dd  */
    /* JADX WARN: Code duplicated, block: B:134:0x05e9  */
    /* JADX WARN: Code duplicated, block: B:135:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:138:0x068e  */
    /* JADX WARN: Code duplicated, block: B:141:0x06ba A[LOOP:0: B:139:0x06b4->B:141:0x06ba, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:144:0x0725  */
    /* JADX WARN: Code duplicated, block: B:146:0x072d  */
    /* JADX WARN: Code duplicated, block: B:148:0x075b  */
    /* JADX WARN: Code duplicated, block: B:151:0x079c  */
    /* JADX WARN: Code duplicated, block: B:153:0x07a4  */
    /* JADX WARN: Code duplicated, block: B:156:0x07b1  */
    /* JADX WARN: Code duplicated, block: B:159:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x008f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0091  */
    /* JADX WARN: Code duplicated, block: B:47:0x0094  */
    /* JADX WARN: Code duplicated, block: B:49:0x009c  */
    /* JADX WARN: Code duplicated, block: B:50:0x009f  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:59:0x00bc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00be  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:70:0x013f  */
    /* JADX WARN: Code duplicated, block: B:73:0x015f  */
    /* JADX WARN: Code duplicated, block: B:76:0x0194  */
    /* JADX WARN: Code duplicated, block: B:80:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:83:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:85:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:88:0x0258  */
    /* JADX WARN: Code duplicated, block: B:91:0x0264  */
    /* JADX WARN: Code duplicated, block: B:92:0x0268  */
    /* JADX WARN: Code duplicated, block: B:95:0x0303  */
    /* JADX WARN: Code duplicated, block: B:98:0x030f  */
    /* JADX WARN: Code duplicated, block: B:99:0x0313  */
    public static final void FusionAICameraFooterView(FusionAICameraViewModel fusionAICameraViewModel, final Function1<? super String, Unit> onThumbnailTapped, final Function0<Unit> onCaptureClick, final Function0<Unit> onFlipClick, boolean z, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        boolean z2;
        int i4;
        int i5;
        int i6;
        boolean z3;
        Composer composer2;
        final Modifier modifier2;
        final boolean z4;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        boolean z5;
        Modifier.Companion companion;
        State stateCollectAsState;
        String displayText;
        Object objRememberedValue;
        MutableState mutableState;
        Object objRememberedValue2;
        MutableState mutableState2;
        String lastThumbnailImageGuid;
        boolean zChanged;
        MutableState mutableState3;
        String str;
        Object obj;
        final State state;
        FusionAICameraFooterViewKt$FusionAICameraFooterView$1$1 fusionAICameraFooterViewKt$FusionAICameraFooterView$1$1;
        byte[] lastCapturedImageThumbnail;
        Bitmap bitmapDecodeByteArray;
        Function0<ComposeUiNode> constructor;
        ColumnScopeInstance columnScopeInstance;
        Function0<ComposeUiNode> constructor2;
        Composer composer3;
        Function0<ComposeUiNode> constructor3;
        BoxScopeInstance boxScopeInstance;
        boolean z6;
        boolean z7;
        Object objRememberedValue3;
        State state2;
        Composer composer4;
        Function0<ComposeUiNode> constructor4;
        ArrayList arrayList;
        Iterator<T> it;
        boolean zChangedInstance;
        Object objRememberedValue4;
        final FusionAICameraViewModel cameraViewModel = fusionAICameraViewModel;
        Intrinsics.checkNotNullParameter(cameraViewModel, "cameraViewModel");
        Intrinsics.checkNotNullParameter(onThumbnailTapped, "onThumbnailTapped");
        Intrinsics.checkNotNullParameter(onCaptureClick, "onCaptureClick");
        Intrinsics.checkNotNullParameter(onFlipClick, "onFlipClick");
        Composer composerStartRestartGroup = composer.startRestartGroup(-976285570);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(FusionAICameraFooterView)N(cameraViewModel,onThumbnailTapped,onCaptureClick,onFlipClick,canCapture,modifier)60@2664L16,63@2756L14,63@2794L7,64@2851L7,69@3091L42,70@3159L42,74@3424L1058,74@3345L1137,108@4721L3327:FusionAICameraFooterView.kt#taq6j");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(cameraViewModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onThumbnailTapped) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onCaptureClick) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onFlipClick) ? 2048 : 1024;
        }
        int i7 = i2 & 16;
        if (i7 == 0) {
            if ((i & 24576) == 0) {
                z2 = z;
                i3 |= composerStartRestartGroup.changed(z2) ? 16384 : 8192;
            }
            i4 = i2 & 32;
            if (i4 != 0) {
                if ((196608 & i) == 0) {
                    if (composerStartRestartGroup.changed(modifier)) {
                        i5 = 131072;
                    } else {
                        i5 = 65536;
                    }
                    i3 |= i5;
                }
                i6 = i3;
                if ((74899 & i6) != 74898) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z3, i6 & 1)) {
                    if (i7 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i4 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-976285570, i6, -1, "com.cccis.cccone.app.camera.fusionai.FusionAICameraFooterView (FusionAICameraFooterView.kt:58)");
                    }
                    stateCollectAsState = SnapshotStateKt.collectAsState(cameraViewModel.getModel(), null, composerStartRestartGroup, 0, 1);
                    float fM9424constructorimpl = Dp.m9424constructorimpl(170.0f);
                    WindowInsets navigationBars = WindowInsets_androidKt.getNavigationBars(WindowInsets.INSTANCE, composerStartRestartGroup, 6);
                    ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume = composerStartRestartGroup.consume(localDensity);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    int bottom = navigationBars.getBottom((Density) objConsume);
                    ProvidableCompositionLocal<Density> localDensity2 = CompositionLocalsKt.getLocalDensity();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume2 = composerStartRestartGroup.consume(localDensity2);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    float fMo1628toDpu2uoSUM = ((Density) objConsume2).mo1628toDpu2uoSUM(bottom);
                    displayText = FusionAICameraFooterView$lambda$0(stateCollectAsState).getMode().toDisplayText();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1907537016, "CC(remember):FusionAICameraFooterView.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableState = (MutableState) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1907534840, "CC(remember):FusionAICameraFooterView.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    Modifier modifier3 = companion;
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    mutableState2 = (MutableState) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    lastThumbnailImageGuid = FusionAICameraFooterView$lambda$0(stateCollectAsState).getLastThumbnailImageGuid();
                    byte[] lastCapturedImageThumbnail2 = FusionAICameraFooterView$lambda$0(stateCollectAsState).getLastCapturedImageThumbnail();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1907525344, "CC(remember):FusionAICameraFooterView.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(stateCollectAsState) | composerStartRestartGroup.changedInstance(cameraViewModel);
                    Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        mutableState3 = mutableState;
                        str = lastThumbnailImageGuid;
                        obj = null;
                        FusionAICameraFooterViewKt$FusionAICameraFooterView$1$1 fusionAICameraFooterViewKt$FusionAICameraFooterView$1$2 = new FusionAICameraFooterViewKt$FusionAICameraFooterView$1$1(mutableState3, mutableState2, stateCollectAsState, cameraViewModel, null);
                        state = stateCollectAsState;
                        fusionAICameraFooterViewKt$FusionAICameraFooterView$1$1 = fusionAICameraFooterViewKt$FusionAICameraFooterView$1$2;
                        composerStartRestartGroup.updateRememberedValue(fusionAICameraFooterViewKt$FusionAICameraFooterView$1$1);
                    } else {
                        fusionAICameraFooterViewKt$FusionAICameraFooterView$1$1 = objRememberedValue5;
                        mutableState3 = mutableState;
                        str = lastThumbnailImageGuid;
                        state = stateCollectAsState;
                        obj = null;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    EffectsKt.LaunchedEffect(str, lastCapturedImageThumbnail2, (Function2) fusionAICameraFooterViewKt$FusionAICameraFooterView$1$1, composerStartRestartGroup, 0);
                    lastCapturedImageThumbnail = FusionAICameraFooterView$lambda$0(state).getLastCapturedImageThumbnail();
                    if (lastCapturedImageThumbnail != null || (bitmapDecodeByteArray = BitmapFactory.decodeByteArray(lastCapturedImageThumbnail, 0, lastCapturedImageThumbnail.length)) == null) {
                        bitmapDecodeByteArray = (Bitmap) mutableState3.getValue();
                    }
                    Modifier modifierM2046paddingVpY3zN4$default = PaddingKt.m2046paddingVpY3zN4$default(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, obj), Dp.m9424constructorimpl(fM9424constructorimpl + fMo1628toDpu2uoSUM)), ColorKt.getCameraToolbarBackground(), null, 2, null), Dp.m9424constructorimpl(22.0f), 0.0f, 2, obj);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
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
                    Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1237549015, "C115@4952L458,130@5420L1677,198@7987L55:FusionAICameraFooterView.kt#taq6j");
                    Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, obj), FooterHintAreaHeight);
                    Alignment bottomCenter = Alignment.INSTANCE.getBottomCenter();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(bottomCenter, false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2076height3ABfNKs);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor2);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    Composer composerM5689constructorimpl2 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1281657124, "C:FusionAICameraFooterView.kt#taq6j");
                    if (FusionAICameraFooterView$lambda$0(state).getMode() == FusionAICameraMode.MANUAL || FusionAICameraFooterView$lambda$0(state).isRetakeMode()) {
                        composer3 = composerStartRestartGroup;
                        composer3.startReplaceGroup(1281900256);
                        composer3.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(1281722471);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "122@5233L153");
                        TextKt.m4297TextNvy7gAk(FusionAICameraFooterView$lambda$0(state).getMissingPhotosText(), null, Color.INSTANCE.m6617getGray0d7_KjU(), null, TextUnitKt.getSp(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 24960, 0, 262122);
                        composer3 = composerStartRestartGroup;
                        composer3.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(ColumnScope.weight$default(columnScopeInstance, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null), 0.0f, Dp.m9424constructorimpl(8.0f), 0.0f, 0.0f, 13, null);
                    ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                    CompositionLocalMap currentCompositionLocalMap3 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer3, modifierM2048paddingqDBjuR0$default);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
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
                    Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    boxScopeInstance = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer3, 654760865, "C150@6231L187,156@6432L655:FusionAICameraFooterView.kt#taq6j");
                    if (bitmapDecodeByteArray == null || FusionAICameraFooterView$lambda$0(state).getLastThumbnailImageGuid() != null) {
                        composer3.startReplaceGroup(654801164);
                        ComposerKt.sourceInformation(composer3, "141@5928L100,139@5808L395");
                        ComposerKt.sourceInformationMarkerStart(composer3, -117420625, "CC(remember):FusionAICameraFooterView.kt#9igjgp");
                        boolean zChanged2 = composer3.changed(state);
                        if ((i6 & 112) == 32) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        z7 = zChanged2 | z6;
                        objRememberedValue3 = composer3.rememberedValue();
                        if (z7 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraFooterViewKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return FusionAICameraFooterViewKt.FusionAICameraFooterView$lambda$6$1$0$0(onThumbnailTapped, state);
                                }
                            };
                            composer3.updateRememberedValue(objRememberedValue3);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        FusionAICameraThumbnailImageViewKt.FusionAICameraThumbnailImageView(bitmapDecodeByteArray, (Function0) objRememberedValue3, SizeKt.m2092sizeVpY3zN4(boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterStart()), Dp.m9424constructorimpl(68.0f), Dp.m9424constructorimpl(68.0f)), composer3, 0, 0);
                        composer3.endReplaceGroup();
                    } else {
                        composer3.startReplaceGroup(655211511);
                        composer3.endReplaceGroup();
                    }
                    state2 = state;
                    composer4 = composer3;
                    boolean z8 = z5;
                    FusionAIShutterButton(z8, onCaptureClick, boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenter()), composer4, ((i6 >> 12) & 14) | ((i6 >> 3) & 112), 0);
                    cameraViewModel = fusionAICameraViewModel;
                    Modifier modifierM1490clickableoSLSa3U$default = ClickableKt.m1490clickableoSLSa3U$default(BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(SizeKt.m2090size3ABfNKs(boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterEnd()), Dp.m9424constructorimpl(36.0f)), RoundedCornerShapeKt.getCircleShape()), androidx.compose.ui.graphics.ColorKt.Color(3204448256L), null, 2, null), false, null, null, null, onFlipClick, 15, null);
                    Alignment center = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composer4, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                    ComposerKt.sourceInformationMarkerStart(composer4, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer4, 0));
                    CompositionLocalMap currentCompositionLocalMap4 = composer4.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer4, modifierM1490clickableoSLSa3U$default);
                    constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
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
                    Updater.m5697setimpl(composerM5689constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer4, -299814083, "C165@6784L289:FusionAICameraFooterView.kt#taq6j");
                    composer2 = composer4;
                    IconKt.m3745Iconww6aTOc(CachedKt.getCached(Icons.Filled.INSTANCE), "Flip camera", RotateKt.rotate(SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(20.0f)), 90.0f), Color.INSTANCE.m6624getWhite0d7_KjU(), composer2, 3504, 0);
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
                    if (FusionAICameraFooterView$lambda$0(state2).isModeSwitchVisible()) {
                        composer2.startReplaceGroup(-1235439311);
                        ComposerKt.sourceInformation(composer2, "180@7314L192,177@7152L745");
                        List<FusionAICameraMode> availableModes = FusionAICameraFooterView$lambda$0(state2).getAvailableModes();
                        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(availableModes, 10));
                        it = availableModes.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((FusionAICameraMode) it.next()).toDisplayText());
                        }
                        ArrayList arrayList2 = arrayList;
                        long jM6613getBlack0d7_KjU = Color.INSTANCE.m6613getBlack0d7_KjU();
                        long cameraToolbarBackground = ColorKt.getCameraToolbarBackground();
                        long jColor = androidx.compose.ui.graphics.ColorKt.Color(4285558896L);
                        Modifier modifierM2076height3ABfNKs2 = SizeKt.m2076height3ABfNKs(SizeKt.m2095width3ABfNKs(PaddingKt.m2048paddingqDBjuR0$default(columnScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterHorizontally()), 0.0f, 0.0f, 0.0f, Dp.m9424constructorimpl(8.0f), 7, null), Dp.m9424constructorimpl(160.0f)), Dp.m9424constructorimpl(32.0f));
                        ComposerKt.sourceInformationMarkerStart(composer2, -2118058232, "CC(remember):FusionAICameraFooterView.kt#9igjgp");
                        zChangedInstance = composer2.changedInstance(cameraViewModel);
                        objRememberedValue4 = composer2.rememberedValue();
                        if (zChangedInstance || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue4 = new Function1() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraFooterViewKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return FusionAICameraFooterViewKt.FusionAICameraFooterView$lambda$6$3$0(cameraViewModel, (String) obj2);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue4);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        SwitchViewKt.m10628SwitchViewLE7IsS0(arrayList2, displayText, (Function1) objRememberedValue4, modifierM2076height3ABfNKs2, 0.0f, 0.0f, 0.0f, jM6613getBlack0d7_KjU, 0L, 0L, jColor, 0.0f, cameraToolbarBackground, composer2, 12582912, 390, 2928);
                        composer2.endReplaceGroup();
                    } else {
                        composer2.startReplaceGroup(-1234705510);
                        ComposerKt.sourceInformation(composer2, "195@7927L40");
                        SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(8.0f)), composer2, 6);
                        composer2.endReplaceGroup();
                    }
                    SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, fMo1628toDpu2uoSUM), composer2, 0);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z4 = z8;
                    modifier2 = modifier3;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    modifier2 = modifier;
                    z4 = z2;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraFooterViewKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return FusionAICameraFooterViewKt.FusionAICameraFooterView$lambda$7(cameraViewModel, onThumbnailTapped, onCaptureClick, onFlipClick, z4, modifier2, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            i6 = i3;
            if ((74899 & i6) != 74898) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z3, i6 & 1)) {
                if (i7 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                if (i4 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-976285570, i6, -1, "com.cccis.cccone.app.camera.fusionai.FusionAICameraFooterView (FusionAICameraFooterView.kt:58)");
                }
                stateCollectAsState = SnapshotStateKt.collectAsState(cameraViewModel.getModel(), null, composerStartRestartGroup, 0, 1);
                float fM9424constructorimpl2 = Dp.m9424constructorimpl(170.0f);
                WindowInsets navigationBars2 = WindowInsets_androidKt.getNavigationBars(WindowInsets.INSTANCE, composerStartRestartGroup, 6);
                ProvidableCompositionLocal<Density> localDensity3 = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume3 = composerStartRestartGroup.consume(localDensity3);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                int bottom2 = navigationBars2.getBottom((Density) objConsume3);
                ProvidableCompositionLocal<Density> localDensity4 = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume4 = composerStartRestartGroup.consume(localDensity4);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                float fMo1628toDpu2uoSUM2 = ((Density) objConsume4).mo1628toDpu2uoSUM(bottom2);
                displayText = FusionAICameraFooterView$lambda$0(stateCollectAsState).getMode().toDisplayText();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1907537016, "CC(remember):FusionAICameraFooterView.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableState = (MutableState) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1907534840, "CC(remember):FusionAICameraFooterView.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                Modifier modifier4 = companion;
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableState2 = (MutableState) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                lastThumbnailImageGuid = FusionAICameraFooterView$lambda$0(stateCollectAsState).getLastThumbnailImageGuid();
                byte[] lastCapturedImageThumbnail3 = FusionAICameraFooterView$lambda$0(stateCollectAsState).getLastCapturedImageThumbnail();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1907525344, "CC(remember):FusionAICameraFooterView.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(stateCollectAsState) | composerStartRestartGroup.changedInstance(cameraViewModel);
                Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    mutableState3 = mutableState;
                    str = lastThumbnailImageGuid;
                    obj = null;
                    FusionAICameraFooterViewKt$FusionAICameraFooterView$1$1 fusionAICameraFooterViewKt$FusionAICameraFooterView$1$3 = new FusionAICameraFooterViewKt$FusionAICameraFooterView$1$1(mutableState3, mutableState2, stateCollectAsState, cameraViewModel, null);
                    state = stateCollectAsState;
                    fusionAICameraFooterViewKt$FusionAICameraFooterView$1$1 = fusionAICameraFooterViewKt$FusionAICameraFooterView$1$3;
                    composerStartRestartGroup.updateRememberedValue(fusionAICameraFooterViewKt$FusionAICameraFooterView$1$1);
                } else {
                    mutableState3 = mutableState;
                    str = lastThumbnailImageGuid;
                    obj = null;
                    FusionAICameraFooterViewKt$FusionAICameraFooterView$1$1 fusionAICameraFooterViewKt$FusionAICameraFooterView$1$4 = new FusionAICameraFooterViewKt$FusionAICameraFooterView$1$1(mutableState3, mutableState2, stateCollectAsState, cameraViewModel, null);
                    state = stateCollectAsState;
                    fusionAICameraFooterViewKt$FusionAICameraFooterView$1$1 = fusionAICameraFooterViewKt$FusionAICameraFooterView$1$4;
                    composerStartRestartGroup.updateRememberedValue(fusionAICameraFooterViewKt$FusionAICameraFooterView$1$1);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(str, lastCapturedImageThumbnail3, (Function2) fusionAICameraFooterViewKt$FusionAICameraFooterView$1$1, composerStartRestartGroup, 0);
                lastCapturedImageThumbnail = FusionAICameraFooterView$lambda$0(state).getLastCapturedImageThumbnail();
                if (lastCapturedImageThumbnail != null) {
                    bitmapDecodeByteArray = (Bitmap) mutableState3.getValue();
                } else {
                    bitmapDecodeByteArray = (Bitmap) mutableState3.getValue();
                }
                Modifier modifierM2046paddingVpY3zN4$default2 = PaddingKt.m2046paddingVpY3zN4$default(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(modifier4, 0.0f, 1, obj), Dp.m9424constructorimpl(fM9424constructorimpl2 + fMo1628toDpu2uoSUM2)), ColorKt.getCameraToolbarBackground(), null, 2, null), Dp.m9424constructorimpl(22.0f), 0.0f, 2, obj);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2046paddingVpY3zN4$default2);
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
                Composer composerM5689constructorimpl5 = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl5, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl5, Integer.valueOf(iHashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                columnScopeInstance = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1237549015, "C115@4952L458,130@5420L1677,198@7987L55:FusionAICameraFooterView.kt#taq6j");
                Modifier modifierM2076height3ABfNKs3 = SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, obj), FooterHintAreaHeight);
                Alignment bottomCenter2 = Alignment.INSTANCE.getBottomCenter();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(bottomCenter2, false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap6 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2076height3ABfNKs3);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM5689constructorimpl6 = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl6, measurePolicyMaybeCachedBoxMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl6, Integer.valueOf(iHashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl6, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1281657124, "C:FusionAICameraFooterView.kt#taq6j");
                if (FusionAICameraFooterView$lambda$0(state).getMode() == FusionAICameraMode.MANUAL) {
                    composer3 = composerStartRestartGroup;
                    composer3.startReplaceGroup(1281900256);
                    composer3.endReplaceGroup();
                } else {
                    composer3 = composerStartRestartGroup;
                    composer3.startReplaceGroup(1281900256);
                    composer3.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                Modifier modifierM2048paddingqDBjuR0$default2 = PaddingKt.m2048paddingqDBjuR0$default(ColumnScope.weight$default(columnScopeInstance, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null), 0.0f, Dp.m9424constructorimpl(8.0f), 0.0f, 0.0f, 13, null);
                ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy5 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                CompositionLocalMap currentCompositionLocalMap7 = composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composer3, modifierM2048paddingqDBjuR0$default2);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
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
                Composer composerM5689constructorimpl7 = Updater.m5689constructorimpl(composer3);
                Updater.m5697setimpl(composerM5689constructorimpl7, measurePolicyMaybeCachedBoxMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl7, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl7, Integer.valueOf(iHashCode7), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl7, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl7, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                boxScopeInstance = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer3, 654760865, "C150@6231L187,156@6432L655:FusionAICameraFooterView.kt#taq6j");
                if (bitmapDecodeByteArray == null) {
                    composer3.startReplaceGroup(654801164);
                    ComposerKt.sourceInformation(composer3, "141@5928L100,139@5808L395");
                    ComposerKt.sourceInformationMarkerStart(composer3, -117420625, "CC(remember):FusionAICameraFooterView.kt#9igjgp");
                    boolean zChanged3 = composer3.changed(state);
                    if ((i6 & 112) == 32) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z7 = zChanged3 | z6;
                    objRememberedValue3 = composer3.rememberedValue();
                    if (z7) {
                        objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraFooterViewKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FusionAICameraFooterViewKt.FusionAICameraFooterView$lambda$6$1$0$0(onThumbnailTapped, state);
                            }
                        };
                        composer3.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraFooterViewKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FusionAICameraFooterViewKt.FusionAICameraFooterView$lambda$6$1$0$0(onThumbnailTapped, state);
                            }
                        };
                        composer3.updateRememberedValue(objRememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    FusionAICameraThumbnailImageViewKt.FusionAICameraThumbnailImageView(bitmapDecodeByteArray, (Function0) objRememberedValue3, SizeKt.m2092sizeVpY3zN4(boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterStart()), Dp.m9424constructorimpl(68.0f), Dp.m9424constructorimpl(68.0f)), composer3, 0, 0);
                    composer3.endReplaceGroup();
                } else {
                    composer3.startReplaceGroup(654801164);
                    ComposerKt.sourceInformation(composer3, "141@5928L100,139@5808L395");
                    ComposerKt.sourceInformationMarkerStart(composer3, -117420625, "CC(remember):FusionAICameraFooterView.kt#9igjgp");
                    boolean zChanged4 = composer3.changed(state);
                    if ((i6 & 112) == 32) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z7 = zChanged4 | z6;
                    objRememberedValue3 = composer3.rememberedValue();
                    if (z7) {
                        objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraFooterViewKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FusionAICameraFooterViewKt.FusionAICameraFooterView$lambda$6$1$0$0(onThumbnailTapped, state);
                            }
                        };
                        composer3.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraFooterViewKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FusionAICameraFooterViewKt.FusionAICameraFooterView$lambda$6$1$0$0(onThumbnailTapped, state);
                            }
                        };
                        composer3.updateRememberedValue(objRememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    FusionAICameraThumbnailImageViewKt.FusionAICameraThumbnailImageView(bitmapDecodeByteArray, (Function0) objRememberedValue3, SizeKt.m2092sizeVpY3zN4(boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterStart()), Dp.m9424constructorimpl(68.0f), Dp.m9424constructorimpl(68.0f)), composer3, 0, 0);
                    composer3.endReplaceGroup();
                }
                state2 = state;
                composer4 = composer3;
                boolean z9 = z5;
                FusionAIShutterButton(z9, onCaptureClick, boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenter()), composer4, ((i6 >> 12) & 14) | ((i6 >> 3) & 112), 0);
                cameraViewModel = fusionAICameraViewModel;
                Modifier modifierM1490clickableoSLSa3U$default2 = ClickableKt.m1490clickableoSLSa3U$default(BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(SizeKt.m2090size3ABfNKs(boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterEnd()), Dp.m9424constructorimpl(36.0f)), RoundedCornerShapeKt.getCircleShape()), androidx.compose.ui.graphics.ColorKt.Color(3204448256L), null, 2, null), false, null, null, null, onFlipClick, 15, null);
                Alignment center2 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer4, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy6 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
                ComposerKt.sourceInformationMarkerStart(composer4, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer4, 0));
                CompositionLocalMap currentCompositionLocalMap8 = composer4.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composer4, modifierM1490clickableoSLSa3U$default2);
                constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer4.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer4.startReusableNode();
                if (composer4.getInserting()) {
                    composer4.createNode(constructor4);
                } else {
                    composer4.useNode();
                }
                Composer composerM5689constructorimpl8 = Updater.m5689constructorimpl(composer4);
                Updater.m5697setimpl(composerM5689constructorimpl8, measurePolicyMaybeCachedBoxMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl8, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl8, Integer.valueOf(iHashCode8), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl8, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl8, modifierMaterializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer4, -299814083, "C165@6784L289:FusionAICameraFooterView.kt#taq6j");
                composer2 = composer4;
                IconKt.m3745Iconww6aTOc(CachedKt.getCached(Icons.Filled.INSTANCE), "Flip camera", RotateKt.rotate(SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(20.0f)), 90.0f), Color.INSTANCE.m6624getWhite0d7_KjU(), composer2, 3504, 0);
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
                if (FusionAICameraFooterView$lambda$0(state2).isModeSwitchVisible()) {
                    composer2.startReplaceGroup(-1235439311);
                    ComposerKt.sourceInformation(composer2, "180@7314L192,177@7152L745");
                    List<FusionAICameraMode> availableModes2 = FusionAICameraFooterView$lambda$0(state2).getAvailableModes();
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(availableModes2, 10));
                    it = availableModes2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((FusionAICameraMode) it.next()).toDisplayText());
                    }
                    ArrayList arrayList3 = arrayList;
                    long jM6613getBlack0d7_KjU2 = Color.INSTANCE.m6613getBlack0d7_KjU();
                    long cameraToolbarBackground2 = ColorKt.getCameraToolbarBackground();
                    long jColor2 = androidx.compose.ui.graphics.ColorKt.Color(4285558896L);
                    Modifier modifierM2076height3ABfNKs4 = SizeKt.m2076height3ABfNKs(SizeKt.m2095width3ABfNKs(PaddingKt.m2048paddingqDBjuR0$default(columnScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterHorizontally()), 0.0f, 0.0f, 0.0f, Dp.m9424constructorimpl(8.0f), 7, null), Dp.m9424constructorimpl(160.0f)), Dp.m9424constructorimpl(32.0f));
                    ComposerKt.sourceInformationMarkerStart(composer2, -2118058232, "CC(remember):FusionAICameraFooterView.kt#9igjgp");
                    zChangedInstance = composer2.changedInstance(cameraViewModel);
                    objRememberedValue4 = composer2.rememberedValue();
                    if (zChangedInstance) {
                        objRememberedValue4 = new Function1() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraFooterViewKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return FusionAICameraFooterViewKt.FusionAICameraFooterView$lambda$6$3$0(cameraViewModel, (String) obj2);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue4);
                    } else {
                        objRememberedValue4 = new Function1() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraFooterViewKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return FusionAICameraFooterViewKt.FusionAICameraFooterView$lambda$6$3$0(cameraViewModel, (String) obj2);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue4);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    SwitchViewKt.m10628SwitchViewLE7IsS0(arrayList3, displayText, (Function1) objRememberedValue4, modifierM2076height3ABfNKs4, 0.0f, 0.0f, 0.0f, jM6613getBlack0d7_KjU2, 0L, 0L, jColor2, 0.0f, cameraToolbarBackground2, composer2, 12582912, 390, 2928);
                    composer2.endReplaceGroup();
                } else {
                    composer2.startReplaceGroup(-1234705510);
                    ComposerKt.sourceInformation(composer2, "195@7927L40");
                    SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(8.0f)), composer2, 6);
                    composer2.endReplaceGroup();
                }
                SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, fMo1628toDpu2uoSUM2), composer2, 0);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z4 = z9;
                modifier2 = modifier4;
            } else {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                modifier2 = modifier;
                z4 = z2;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraFooterViewKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return FusionAICameraFooterViewKt.FusionAICameraFooterView$lambda$7(cameraViewModel, onThumbnailTapped, onCaptureClick, onFlipClick, z4, modifier2, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        z2 = z;
        i4 = i2 & 32;
        if (i4 != 0) {
            if ((196608 & i) == 0) {
                if (composerStartRestartGroup.changed(modifier)) {
                    i5 = 131072;
                } else {
                    i5 = 65536;
                }
                i3 |= i5;
            }
            i6 = i3;
            if ((74899 & i6) != 74898) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z3, i6 & 1)) {
                if (i7 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                if (i4 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-976285570, i6, -1, "com.cccis.cccone.app.camera.fusionai.FusionAICameraFooterView (FusionAICameraFooterView.kt:58)");
                }
                stateCollectAsState = SnapshotStateKt.collectAsState(cameraViewModel.getModel(), null, composerStartRestartGroup, 0, 1);
                float fM9424constructorimpl3 = Dp.m9424constructorimpl(170.0f);
                WindowInsets navigationBars3 = WindowInsets_androidKt.getNavigationBars(WindowInsets.INSTANCE, composerStartRestartGroup, 6);
                ProvidableCompositionLocal<Density> localDensity5 = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume5 = composerStartRestartGroup.consume(localDensity5);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                int bottom3 = navigationBars3.getBottom((Density) objConsume5);
                ProvidableCompositionLocal<Density> localDensity6 = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume6 = composerStartRestartGroup.consume(localDensity6);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                float fMo1628toDpu2uoSUM3 = ((Density) objConsume6).mo1628toDpu2uoSUM(bottom3);
                displayText = FusionAICameraFooterView$lambda$0(stateCollectAsState).getMode().toDisplayText();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1907537016, "CC(remember):FusionAICameraFooterView.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableState = (MutableState) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1907534840, "CC(remember):FusionAICameraFooterView.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                Modifier modifier5 = companion;
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableState2 = (MutableState) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                lastThumbnailImageGuid = FusionAICameraFooterView$lambda$0(stateCollectAsState).getLastThumbnailImageGuid();
                byte[] lastCapturedImageThumbnail4 = FusionAICameraFooterView$lambda$0(stateCollectAsState).getLastCapturedImageThumbnail();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1907525344, "CC(remember):FusionAICameraFooterView.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(stateCollectAsState) | composerStartRestartGroup.changedInstance(cameraViewModel);
                Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    mutableState3 = mutableState;
                    str = lastThumbnailImageGuid;
                    obj = null;
                    FusionAICameraFooterViewKt$FusionAICameraFooterView$1$1 fusionAICameraFooterViewKt$FusionAICameraFooterView$1$5 = new FusionAICameraFooterViewKt$FusionAICameraFooterView$1$1(mutableState3, mutableState2, stateCollectAsState, cameraViewModel, null);
                    state = stateCollectAsState;
                    fusionAICameraFooterViewKt$FusionAICameraFooterView$1$1 = fusionAICameraFooterViewKt$FusionAICameraFooterView$1$5;
                    composerStartRestartGroup.updateRememberedValue(fusionAICameraFooterViewKt$FusionAICameraFooterView$1$1);
                } else {
                    mutableState3 = mutableState;
                    str = lastThumbnailImageGuid;
                    obj = null;
                    FusionAICameraFooterViewKt$FusionAICameraFooterView$1$1 fusionAICameraFooterViewKt$FusionAICameraFooterView$1$6 = new FusionAICameraFooterViewKt$FusionAICameraFooterView$1$1(mutableState3, mutableState2, stateCollectAsState, cameraViewModel, null);
                    state = stateCollectAsState;
                    fusionAICameraFooterViewKt$FusionAICameraFooterView$1$1 = fusionAICameraFooterViewKt$FusionAICameraFooterView$1$6;
                    composerStartRestartGroup.updateRememberedValue(fusionAICameraFooterViewKt$FusionAICameraFooterView$1$1);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(str, lastCapturedImageThumbnail4, (Function2) fusionAICameraFooterViewKt$FusionAICameraFooterView$1$1, composerStartRestartGroup, 0);
                lastCapturedImageThumbnail = FusionAICameraFooterView$lambda$0(state).getLastCapturedImageThumbnail();
                if (lastCapturedImageThumbnail != null) {
                    bitmapDecodeByteArray = (Bitmap) mutableState3.getValue();
                } else {
                    bitmapDecodeByteArray = (Bitmap) mutableState3.getValue();
                }
                Modifier modifierM2046paddingVpY3zN4$default3 = PaddingKt.m2046paddingVpY3zN4$default(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(modifier5, 0.0f, 1, obj), Dp.m9424constructorimpl(fM9424constructorimpl3 + fMo1628toDpu2uoSUM3)), ColorKt.getCameraToolbarBackground(), null, 2, null), Dp.m9424constructorimpl(22.0f), 0.0f, 2, obj);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap9 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2046paddingVpY3zN4$default3);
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
                Composer composerM5689constructorimpl9 = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl9, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl9, currentCompositionLocalMap9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl9, Integer.valueOf(iHashCode9), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl9, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl9, modifierMaterializeModifier9, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                columnScopeInstance = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1237549015, "C115@4952L458,130@5420L1677,198@7987L55:FusionAICameraFooterView.kt#taq6j");
                Modifier modifierM2076height3ABfNKs5 = SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, obj), FooterHintAreaHeight);
                Alignment bottomCenter3 = Alignment.INSTANCE.getBottomCenter();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy7 = BoxKt.maybeCachedBoxMeasurePolicy(bottomCenter3, false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap10 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier10 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2076height3ABfNKs5);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM5689constructorimpl10 = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl10, measurePolicyMaybeCachedBoxMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl10, currentCompositionLocalMap10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl10, Integer.valueOf(iHashCode10), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl10, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl10, modifierMaterializeModifier10, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1281657124, "C:FusionAICameraFooterView.kt#taq6j");
                if (FusionAICameraFooterView$lambda$0(state).getMode() == FusionAICameraMode.MANUAL) {
                    composer3 = composerStartRestartGroup;
                    composer3.startReplaceGroup(1281900256);
                    composer3.endReplaceGroup();
                } else {
                    composer3 = composerStartRestartGroup;
                    composer3.startReplaceGroup(1281900256);
                    composer3.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                Modifier modifierM2048paddingqDBjuR0$default3 = PaddingKt.m2048paddingqDBjuR0$default(ColumnScope.weight$default(columnScopeInstance, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null), 0.0f, Dp.m9424constructorimpl(8.0f), 0.0f, 0.0f, 13, null);
                ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy8 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode11 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                CompositionLocalMap currentCompositionLocalMap11 = composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier11 = ComposedModifierKt.materializeModifier(composer3, modifierM2048paddingqDBjuR0$default3);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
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
                Composer composerM5689constructorimpl11 = Updater.m5689constructorimpl(composer3);
                Updater.m5697setimpl(composerM5689constructorimpl11, measurePolicyMaybeCachedBoxMeasurePolicy8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl11, currentCompositionLocalMap11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl11, Integer.valueOf(iHashCode11), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl11, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl11, modifierMaterializeModifier11, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                boxScopeInstance = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer3, 654760865, "C150@6231L187,156@6432L655:FusionAICameraFooterView.kt#taq6j");
                if (bitmapDecodeByteArray == null) {
                    composer3.startReplaceGroup(654801164);
                    ComposerKt.sourceInformation(composer3, "141@5928L100,139@5808L395");
                    ComposerKt.sourceInformationMarkerStart(composer3, -117420625, "CC(remember):FusionAICameraFooterView.kt#9igjgp");
                    boolean zChanged5 = composer3.changed(state);
                    if ((i6 & 112) == 32) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z7 = zChanged5 | z6;
                    objRememberedValue3 = composer3.rememberedValue();
                    if (z7) {
                        objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraFooterViewKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FusionAICameraFooterViewKt.FusionAICameraFooterView$lambda$6$1$0$0(onThumbnailTapped, state);
                            }
                        };
                        composer3.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraFooterViewKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FusionAICameraFooterViewKt.FusionAICameraFooterView$lambda$6$1$0$0(onThumbnailTapped, state);
                            }
                        };
                        composer3.updateRememberedValue(objRememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    FusionAICameraThumbnailImageViewKt.FusionAICameraThumbnailImageView(bitmapDecodeByteArray, (Function0) objRememberedValue3, SizeKt.m2092sizeVpY3zN4(boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterStart()), Dp.m9424constructorimpl(68.0f), Dp.m9424constructorimpl(68.0f)), composer3, 0, 0);
                    composer3.endReplaceGroup();
                } else {
                    composer3.startReplaceGroup(654801164);
                    ComposerKt.sourceInformation(composer3, "141@5928L100,139@5808L395");
                    ComposerKt.sourceInformationMarkerStart(composer3, -117420625, "CC(remember):FusionAICameraFooterView.kt#9igjgp");
                    boolean zChanged6 = composer3.changed(state);
                    if ((i6 & 112) == 32) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z7 = zChanged6 | z6;
                    objRememberedValue3 = composer3.rememberedValue();
                    if (z7) {
                        objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraFooterViewKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FusionAICameraFooterViewKt.FusionAICameraFooterView$lambda$6$1$0$0(onThumbnailTapped, state);
                            }
                        };
                        composer3.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraFooterViewKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FusionAICameraFooterViewKt.FusionAICameraFooterView$lambda$6$1$0$0(onThumbnailTapped, state);
                            }
                        };
                        composer3.updateRememberedValue(objRememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    FusionAICameraThumbnailImageViewKt.FusionAICameraThumbnailImageView(bitmapDecodeByteArray, (Function0) objRememberedValue3, SizeKt.m2092sizeVpY3zN4(boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterStart()), Dp.m9424constructorimpl(68.0f), Dp.m9424constructorimpl(68.0f)), composer3, 0, 0);
                    composer3.endReplaceGroup();
                }
                state2 = state;
                composer4 = composer3;
                boolean z10 = z5;
                FusionAIShutterButton(z10, onCaptureClick, boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenter()), composer4, ((i6 >> 12) & 14) | ((i6 >> 3) & 112), 0);
                cameraViewModel = fusionAICameraViewModel;
                Modifier modifierM1490clickableoSLSa3U$default3 = ClickableKt.m1490clickableoSLSa3U$default(BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(SizeKt.m2090size3ABfNKs(boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterEnd()), Dp.m9424constructorimpl(36.0f)), RoundedCornerShapeKt.getCircleShape()), androidx.compose.ui.graphics.ColorKt.Color(3204448256L), null, 2, null), false, null, null, null, onFlipClick, 15, null);
                Alignment center3 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer4, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy9 = BoxKt.maybeCachedBoxMeasurePolicy(center3, false);
                ComposerKt.sourceInformationMarkerStart(composer4, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode12 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer4, 0));
                CompositionLocalMap currentCompositionLocalMap12 = composer4.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier12 = ComposedModifierKt.materializeModifier(composer4, modifierM1490clickableoSLSa3U$default3);
                constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer4.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer4.startReusableNode();
                if (composer4.getInserting()) {
                    composer4.createNode(constructor4);
                } else {
                    composer4.useNode();
                }
                Composer composerM5689constructorimpl12 = Updater.m5689constructorimpl(composer4);
                Updater.m5697setimpl(composerM5689constructorimpl12, measurePolicyMaybeCachedBoxMeasurePolicy9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl12, currentCompositionLocalMap12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl12, Integer.valueOf(iHashCode12), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl12, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl12, modifierMaterializeModifier12, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance7 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer4, -299814083, "C165@6784L289:FusionAICameraFooterView.kt#taq6j");
                composer2 = composer4;
                IconKt.m3745Iconww6aTOc(CachedKt.getCached(Icons.Filled.INSTANCE), "Flip camera", RotateKt.rotate(SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(20.0f)), 90.0f), Color.INSTANCE.m6624getWhite0d7_KjU(), composer2, 3504, 0);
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
                if (FusionAICameraFooterView$lambda$0(state2).isModeSwitchVisible()) {
                    composer2.startReplaceGroup(-1235439311);
                    ComposerKt.sourceInformation(composer2, "180@7314L192,177@7152L745");
                    List<FusionAICameraMode> availableModes3 = FusionAICameraFooterView$lambda$0(state2).getAvailableModes();
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(availableModes3, 10));
                    it = availableModes3.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((FusionAICameraMode) it.next()).toDisplayText());
                    }
                    ArrayList arrayList4 = arrayList;
                    long jM6613getBlack0d7_KjU3 = Color.INSTANCE.m6613getBlack0d7_KjU();
                    long cameraToolbarBackground3 = ColorKt.getCameraToolbarBackground();
                    long jColor3 = androidx.compose.ui.graphics.ColorKt.Color(4285558896L);
                    Modifier modifierM2076height3ABfNKs6 = SizeKt.m2076height3ABfNKs(SizeKt.m2095width3ABfNKs(PaddingKt.m2048paddingqDBjuR0$default(columnScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterHorizontally()), 0.0f, 0.0f, 0.0f, Dp.m9424constructorimpl(8.0f), 7, null), Dp.m9424constructorimpl(160.0f)), Dp.m9424constructorimpl(32.0f));
                    ComposerKt.sourceInformationMarkerStart(composer2, -2118058232, "CC(remember):FusionAICameraFooterView.kt#9igjgp");
                    zChangedInstance = composer2.changedInstance(cameraViewModel);
                    objRememberedValue4 = composer2.rememberedValue();
                    if (zChangedInstance) {
                        objRememberedValue4 = new Function1() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraFooterViewKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return FusionAICameraFooterViewKt.FusionAICameraFooterView$lambda$6$3$0(cameraViewModel, (String) obj2);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue4);
                    } else {
                        objRememberedValue4 = new Function1() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraFooterViewKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return FusionAICameraFooterViewKt.FusionAICameraFooterView$lambda$6$3$0(cameraViewModel, (String) obj2);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue4);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    SwitchViewKt.m10628SwitchViewLE7IsS0(arrayList4, displayText, (Function1) objRememberedValue4, modifierM2076height3ABfNKs6, 0.0f, 0.0f, 0.0f, jM6613getBlack0d7_KjU3, 0L, 0L, jColor3, 0.0f, cameraToolbarBackground3, composer2, 12582912, 390, 2928);
                    composer2.endReplaceGroup();
                } else {
                    composer2.startReplaceGroup(-1234705510);
                    ComposerKt.sourceInformation(composer2, "195@7927L40");
                    SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(8.0f)), composer2, 6);
                    composer2.endReplaceGroup();
                }
                SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, fMo1628toDpu2uoSUM3), composer2, 0);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z4 = z10;
                modifier2 = modifier5;
            } else {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                modifier2 = modifier;
                z4 = z2;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraFooterViewKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return FusionAICameraFooterViewKt.FusionAICameraFooterView$lambda$7(cameraViewModel, onThumbnailTapped, onCaptureClick, onFlipClick, z4, modifier2, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        i6 = i3;
        if ((74899 & i6) != 74898) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (composerStartRestartGroup.shouldExecute(z3, i6 & 1)) {
            if (i7 != 0) {
                z5 = true;
            } else {
                z5 = z2;
            }
            if (i4 != 0) {
                companion = Modifier.INSTANCE;
            } else {
                companion = modifier;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-976285570, i6, -1, "com.cccis.cccone.app.camera.fusionai.FusionAICameraFooterView (FusionAICameraFooterView.kt:58)");
            }
            stateCollectAsState = SnapshotStateKt.collectAsState(cameraViewModel.getModel(), null, composerStartRestartGroup, 0, 1);
            float fM9424constructorimpl4 = Dp.m9424constructorimpl(170.0f);
            WindowInsets navigationBars4 = WindowInsets_androidKt.getNavigationBars(WindowInsets.INSTANCE, composerStartRestartGroup, 6);
            ProvidableCompositionLocal<Density> localDensity7 = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume7 = composerStartRestartGroup.consume(localDensity7);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            int bottom4 = navigationBars4.getBottom((Density) objConsume7);
            ProvidableCompositionLocal<Density> localDensity8 = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume8 = composerStartRestartGroup.consume(localDensity8);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            float fMo1628toDpu2uoSUM4 = ((Density) objConsume8).mo1628toDpu2uoSUM(bottom4);
            displayText = FusionAICameraFooterView$lambda$0(stateCollectAsState).getMode().toDisplayText();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1907537016, "CC(remember):FusionAICameraFooterView.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            mutableState = (MutableState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1907534840, "CC(remember):FusionAICameraFooterView.kt#9igjgp");
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            Modifier modifier6 = companion;
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            mutableState2 = (MutableState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            lastThumbnailImageGuid = FusionAICameraFooterView$lambda$0(stateCollectAsState).getLastThumbnailImageGuid();
            byte[] lastCapturedImageThumbnail5 = FusionAICameraFooterView$lambda$0(stateCollectAsState).getLastCapturedImageThumbnail();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1907525344, "CC(remember):FusionAICameraFooterView.kt#9igjgp");
            zChanged = composerStartRestartGroup.changed(stateCollectAsState) | composerStartRestartGroup.changedInstance(cameraViewModel);
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (zChanged) {
                mutableState3 = mutableState;
                str = lastThumbnailImageGuid;
                obj = null;
                FusionAICameraFooterViewKt$FusionAICameraFooterView$1$1 fusionAICameraFooterViewKt$FusionAICameraFooterView$1$7 = new FusionAICameraFooterViewKt$FusionAICameraFooterView$1$1(mutableState3, mutableState2, stateCollectAsState, cameraViewModel, null);
                state = stateCollectAsState;
                fusionAICameraFooterViewKt$FusionAICameraFooterView$1$1 = fusionAICameraFooterViewKt$FusionAICameraFooterView$1$7;
                composerStartRestartGroup.updateRememberedValue(fusionAICameraFooterViewKt$FusionAICameraFooterView$1$1);
            } else {
                mutableState3 = mutableState;
                str = lastThumbnailImageGuid;
                obj = null;
                FusionAICameraFooterViewKt$FusionAICameraFooterView$1$1 fusionAICameraFooterViewKt$FusionAICameraFooterView$1$8 = new FusionAICameraFooterViewKt$FusionAICameraFooterView$1$1(mutableState3, mutableState2, stateCollectAsState, cameraViewModel, null);
                state = stateCollectAsState;
                fusionAICameraFooterViewKt$FusionAICameraFooterView$1$1 = fusionAICameraFooterViewKt$FusionAICameraFooterView$1$8;
                composerStartRestartGroup.updateRememberedValue(fusionAICameraFooterViewKt$FusionAICameraFooterView$1$1);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(str, lastCapturedImageThumbnail5, (Function2) fusionAICameraFooterViewKt$FusionAICameraFooterView$1$1, composerStartRestartGroup, 0);
            lastCapturedImageThumbnail = FusionAICameraFooterView$lambda$0(state).getLastCapturedImageThumbnail();
            if (lastCapturedImageThumbnail != null) {
                bitmapDecodeByteArray = (Bitmap) mutableState3.getValue();
            } else {
                bitmapDecodeByteArray = (Bitmap) mutableState3.getValue();
            }
            Modifier modifierM2046paddingVpY3zN4$default4 = PaddingKt.m2046paddingVpY3zN4$default(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(modifier6, 0.0f, 1, obj), Dp.m9424constructorimpl(fM9424constructorimpl4 + fMo1628toDpu2uoSUM4)), ColorKt.getCameraToolbarBackground(), null, 2, null), Dp.m9424constructorimpl(22.0f), 0.0f, 2, obj);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode13 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap13 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier13 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2046paddingVpY3zN4$default4);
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
            Composer composerM5689constructorimpl13 = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl13, measurePolicyColumnMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl13, currentCompositionLocalMap13, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl13, Integer.valueOf(iHashCode13), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl13, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl13, modifierMaterializeModifier13, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1237549015, "C115@4952L458,130@5420L1677,198@7987L55:FusionAICameraFooterView.kt#taq6j");
            Modifier modifierM2076height3ABfNKs7 = SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, obj), FooterHintAreaHeight);
            Alignment bottomCenter4 = Alignment.INSTANCE.getBottomCenter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy10 = BoxKt.maybeCachedBoxMeasurePolicy(bottomCenter4, false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode14 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap14 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier14 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2076height3ABfNKs7);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM5689constructorimpl14 = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl14, measurePolicyMaybeCachedBoxMeasurePolicy10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl14, currentCompositionLocalMap14, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl14, Integer.valueOf(iHashCode14), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl14, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl14, modifierMaterializeModifier14, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance8 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1281657124, "C:FusionAICameraFooterView.kt#taq6j");
            if (FusionAICameraFooterView$lambda$0(state).getMode() == FusionAICameraMode.MANUAL) {
                composer3 = composerStartRestartGroup;
                composer3.startReplaceGroup(1281900256);
                composer3.endReplaceGroup();
            } else {
                composer3 = composerStartRestartGroup;
                composer3.startReplaceGroup(1281900256);
                composer3.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            Modifier modifierM2048paddingqDBjuR0$default4 = PaddingKt.m2048paddingqDBjuR0$default(ColumnScope.weight$default(columnScopeInstance, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null), 0.0f, Dp.m9424constructorimpl(8.0f), 0.0f, 0.0f, 13, null);
            ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy11 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode15 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
            CompositionLocalMap currentCompositionLocalMap15 = composer3.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier15 = ComposedModifierKt.materializeModifier(composer3, modifierM2048paddingqDBjuR0$default4);
            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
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
            Composer composerM5689constructorimpl15 = Updater.m5689constructorimpl(composer3);
            Updater.m5697setimpl(composerM5689constructorimpl15, measurePolicyMaybeCachedBoxMeasurePolicy11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl15, currentCompositionLocalMap15, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl15, Integer.valueOf(iHashCode15), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl15, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl15, modifierMaterializeModifier15, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer3, 654760865, "C150@6231L187,156@6432L655:FusionAICameraFooterView.kt#taq6j");
            if (bitmapDecodeByteArray == null) {
                composer3.startReplaceGroup(654801164);
                ComposerKt.sourceInformation(composer3, "141@5928L100,139@5808L395");
                ComposerKt.sourceInformationMarkerStart(composer3, -117420625, "CC(remember):FusionAICameraFooterView.kt#9igjgp");
                boolean zChanged7 = composer3.changed(state);
                if ((i6 & 112) == 32) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                z7 = zChanged7 | z6;
                objRememberedValue3 = composer3.rememberedValue();
                if (z7) {
                    objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraFooterViewKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FusionAICameraFooterViewKt.FusionAICameraFooterView$lambda$6$1$0$0(onThumbnailTapped, state);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraFooterViewKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FusionAICameraFooterViewKt.FusionAICameraFooterView$lambda$6$1$0$0(onThumbnailTapped, state);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                FusionAICameraThumbnailImageViewKt.FusionAICameraThumbnailImageView(bitmapDecodeByteArray, (Function0) objRememberedValue3, SizeKt.m2092sizeVpY3zN4(boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterStart()), Dp.m9424constructorimpl(68.0f), Dp.m9424constructorimpl(68.0f)), composer3, 0, 0);
                composer3.endReplaceGroup();
            } else {
                composer3.startReplaceGroup(654801164);
                ComposerKt.sourceInformation(composer3, "141@5928L100,139@5808L395");
                ComposerKt.sourceInformationMarkerStart(composer3, -117420625, "CC(remember):FusionAICameraFooterView.kt#9igjgp");
                boolean zChanged8 = composer3.changed(state);
                if ((i6 & 112) == 32) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                z7 = zChanged8 | z6;
                objRememberedValue3 = composer3.rememberedValue();
                if (z7) {
                    objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraFooterViewKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FusionAICameraFooterViewKt.FusionAICameraFooterView$lambda$6$1$0$0(onThumbnailTapped, state);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraFooterViewKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FusionAICameraFooterViewKt.FusionAICameraFooterView$lambda$6$1$0$0(onThumbnailTapped, state);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                FusionAICameraThumbnailImageViewKt.FusionAICameraThumbnailImageView(bitmapDecodeByteArray, (Function0) objRememberedValue3, SizeKt.m2092sizeVpY3zN4(boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterStart()), Dp.m9424constructorimpl(68.0f), Dp.m9424constructorimpl(68.0f)), composer3, 0, 0);
                composer3.endReplaceGroup();
            }
            state2 = state;
            composer4 = composer3;
            boolean z11 = z5;
            FusionAIShutterButton(z11, onCaptureClick, boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenter()), composer4, ((i6 >> 12) & 14) | ((i6 >> 3) & 112), 0);
            cameraViewModel = fusionAICameraViewModel;
            Modifier modifierM1490clickableoSLSa3U$default4 = ClickableKt.m1490clickableoSLSa3U$default(BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(SizeKt.m2090size3ABfNKs(boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterEnd()), Dp.m9424constructorimpl(36.0f)), RoundedCornerShapeKt.getCircleShape()), androidx.compose.ui.graphics.ColorKt.Color(3204448256L), null, 2, null), false, null, null, null, onFlipClick, 15, null);
            Alignment center4 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer4, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy12 = BoxKt.maybeCachedBoxMeasurePolicy(center4, false);
            ComposerKt.sourceInformationMarkerStart(composer4, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode16 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer4, 0));
            CompositionLocalMap currentCompositionLocalMap16 = composer4.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier16 = ComposedModifierKt.materializeModifier(composer4, modifierM1490clickableoSLSa3U$default4);
            constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer4.startReusableNode();
            if (composer4.getInserting()) {
                composer4.createNode(constructor4);
            } else {
                composer4.useNode();
            }
            Composer composerM5689constructorimpl16 = Updater.m5689constructorimpl(composer4);
            Updater.m5697setimpl(composerM5689constructorimpl16, measurePolicyMaybeCachedBoxMeasurePolicy12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl16, currentCompositionLocalMap16, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl16, Integer.valueOf(iHashCode16), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl16, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl16, modifierMaterializeModifier16, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance9 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer4, -299814083, "C165@6784L289:FusionAICameraFooterView.kt#taq6j");
            composer2 = composer4;
            IconKt.m3745Iconww6aTOc(CachedKt.getCached(Icons.Filled.INSTANCE), "Flip camera", RotateKt.rotate(SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(20.0f)), 90.0f), Color.INSTANCE.m6624getWhite0d7_KjU(), composer2, 3504, 0);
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
            if (FusionAICameraFooterView$lambda$0(state2).isModeSwitchVisible()) {
                composer2.startReplaceGroup(-1235439311);
                ComposerKt.sourceInformation(composer2, "180@7314L192,177@7152L745");
                List<FusionAICameraMode> availableModes4 = FusionAICameraFooterView$lambda$0(state2).getAvailableModes();
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(availableModes4, 10));
                it = availableModes4.iterator();
                while (it.hasNext()) {
                    arrayList.add(((FusionAICameraMode) it.next()).toDisplayText());
                }
                ArrayList arrayList5 = arrayList;
                long jM6613getBlack0d7_KjU4 = Color.INSTANCE.m6613getBlack0d7_KjU();
                long cameraToolbarBackground4 = ColorKt.getCameraToolbarBackground();
                long jColor4 = androidx.compose.ui.graphics.ColorKt.Color(4285558896L);
                Modifier modifierM2076height3ABfNKs8 = SizeKt.m2076height3ABfNKs(SizeKt.m2095width3ABfNKs(PaddingKt.m2048paddingqDBjuR0$default(columnScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterHorizontally()), 0.0f, 0.0f, 0.0f, Dp.m9424constructorimpl(8.0f), 7, null), Dp.m9424constructorimpl(160.0f)), Dp.m9424constructorimpl(32.0f));
                ComposerKt.sourceInformationMarkerStart(composer2, -2118058232, "CC(remember):FusionAICameraFooterView.kt#9igjgp");
                zChangedInstance = composer2.changedInstance(cameraViewModel);
                objRememberedValue4 = composer2.rememberedValue();
                if (zChangedInstance) {
                    objRememberedValue4 = new Function1() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraFooterViewKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return FusionAICameraFooterViewKt.FusionAICameraFooterView$lambda$6$3$0(cameraViewModel, (String) obj2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue4);
                } else {
                    objRememberedValue4 = new Function1() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraFooterViewKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return FusionAICameraFooterViewKt.FusionAICameraFooterView$lambda$6$3$0(cameraViewModel, (String) obj2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                SwitchViewKt.m10628SwitchViewLE7IsS0(arrayList5, displayText, (Function1) objRememberedValue4, modifierM2076height3ABfNKs8, 0.0f, 0.0f, 0.0f, jM6613getBlack0d7_KjU4, 0L, 0L, jColor4, 0.0f, cameraToolbarBackground4, composer2, 12582912, 390, 2928);
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(-1234705510);
                ComposerKt.sourceInformation(composer2, "195@7927L40");
                SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(8.0f)), composer2, 6);
                composer2.endReplaceGroup();
            }
            SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, fMo1628toDpu2uoSUM4), composer2, 0);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z4 = z11;
            modifier2 = modifier6;
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            modifier2 = modifier;
            z4 = z2;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraFooterViewKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return FusionAICameraFooterViewKt.FusionAICameraFooterView$lambda$7(cameraViewModel, onThumbnailTapped, onCaptureClick, onFlipClick, z4, modifier2, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FusionAICameraFooterView$lambda$6$1$0$0(Function1 function1, State state) {
        String lastThumbnailImageGuid = FusionAICameraFooterView$lambda$0(state).getLastThumbnailImageGuid();
        if (lastThumbnailImageGuid != null) {
            function1.invoke(lastThumbnailImageGuid);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FusionAICameraFooterView$lambda$6$3$0(FusionAICameraViewModel fusionAICameraViewModel, String selected) {
        Intrinsics.checkNotNullParameter(selected, "selected");
        FusionAICameraMode fusionAICameraModeFromName = FusionAICameraMode.INSTANCE.fromName(selected);
        if (fusionAICameraModeFromName != null) {
            fusionAICameraViewModel.onCameraModeChanged(fusionAICameraModeFromName);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0058  */
    /* JADX WARN: Code duplicated, block: B:31:0x005a  */
    /* JADX WARN: Code duplicated, block: B:34:0x0063 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0065  */
    /* JADX WARN: Code duplicated, block: B:36:0x006b  */
    /* JADX WARN: Code duplicated, block: B:39:0x0072  */
    /* JADX WARN: Code duplicated, block: B:42:0x008c  */
    /* JADX WARN: Code duplicated, block: B:48:0x00af  */
    /* JADX WARN: Code duplicated, block: B:55:0x0123  */
    /* JADX WARN: Code duplicated, block: B:58:0x0175  */
    /* JADX WARN: Code duplicated, block: B:61:0x0181  */
    /* JADX WARN: Code duplicated, block: B:62:0x0185  */
    /* JADX WARN: Code duplicated, block: B:67:0x020d  */
    /* JADX WARN: Code duplicated, block: B:70:0x0239  */
    /* JADX WARN: Code duplicated, block: B:72:0x023e  */
    /* JADX WARN: Code duplicated, block: B:75:0x0248  */
    /* JADX WARN: Code duplicated, block: B:77:? A[RETURN, SYNTHETIC] */
    private static final void FusionAIShutterButton(final boolean z, final Function0<Unit> function0, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        boolean z2;
        final Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier modifier4;
        Object objRememberedValue;
        float f;
        float f2;
        final float f3;
        Object objRememberedValue2;
        Function0<ComposeUiNode> constructor;
        boolean zChanged;
        Object objRememberedValue3;
        Composer composerStartRestartGroup = composer.startRestartGroup(2069637060);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(FusionAIShutterButton)N(canCapture,onCaptureClick,modifier)208@8223L39,209@8302L25,226@8908L42,213@8460L808:FusionAICameraFooterView.kt#taq6j");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 == 0) {
            if ((i & 384) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 256 : 128;
            }
            if ((i3 & 147) != 146) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z2, i3 & 1)) {
                composerStartRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
            } else {
                if (i4 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(2069637060, i3, -1, "com.cccis.cccone.app.camera.fusionai.FusionAIShutterButton (FusionAICameraFooterView.kt:207)");
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 351361483, "CC(remember):FusionAICameraFooterView.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                State<Boolean> stateCollectIsPressedAsState = PressInteractionKt.collectIsPressedAsState(mutableInteractionSource, composerStartRestartGroup, 6);
                f = 1.0f;
                if (z || !FusionAIShutterButton$lambda$1(stateCollectIsPressedAsState)) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.9f;
                }
                if (z && FusionAIShutterButton$lambda$1(stateCollectIsPressedAsState)) {
                    f = 0.25f;
                }
                f3 = f;
                Modifier modifierM1486clickableO2vRcR0$default = ClickableKt.m1486clickableO2vRcR0$default(PaddingKt.m2044padding3ABfNKs(BorderKt.m1466borderxT4_qwU(BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(SizeKt.m2090size3ABfNKs(modifier4, Dp.m9424constructorimpl(70.0f)), RoundedCornerShapeKt.getCircleShape()), Color.INSTANCE.m6622getTransparent0d7_KjU(), null, 2, null), Dp.m9424constructorimpl(2.0f), androidx.compose.ui.graphics.ColorKt.Color(3221225471L), RoundedCornerShapeKt.getCircleShape()), Dp.m9424constructorimpl(5.0f)), mutableInteractionSource, null, z, null, null, function0, 24, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 351383406, "CC(remember):FusionAICameraFooterView.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraFooterViewKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return FusionAICameraFooterViewKt.FusionAIShutterButton$lambda$2$0((SemanticsPropertyReceiver) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifierSemantics$default = SemanticsModifierKt.semantics$default(modifierM1486clickableO2vRcR0$default, false, (Function1) objRememberedValue2, 1, null);
                Alignment center = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierSemantics$default);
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
                Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1332884640, "C235@9229L22,229@9013L249:FusionAICameraFooterView.kt#taq6j");
                Modifier modifierScale = ScaleKt.scale(BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.getCircleShape()), androidx.compose.ui.graphics.ColorKt.Color(3221225471L), null, 2, null), f2);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1896673056, "CC(remember):FusionAICameraFooterView.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(f3);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (!zChanged || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function1() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraFooterViewKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return FusionAICameraFooterViewKt.FusionAIShutterButton$lambda$3$0$0(f3, (GraphicsLayerScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                BoxKt.Box(GraphicsLayerModifierKt.graphicsLayer(modifierScale, (Function1) objRememberedValue3), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier4;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraFooterViewKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FusionAICameraFooterViewKt.FusionAIShutterButton$lambda$4(z, function0, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        modifier2 = modifier;
        if ((i3 & 147) != 146) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (composerStartRestartGroup.shouldExecute(z2, i3 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            if (i4 != 0) {
                modifier4 = Modifier.INSTANCE;
            } else {
                modifier4 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2069637060, i3, -1, "com.cccis.cccone.app.camera.fusionai.FusionAIShutterButton (FusionAICameraFooterView.kt:207)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 351361483, "CC(remember):FusionAICameraFooterView.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableInteractionSource mutableInteractionSource2 = (MutableInteractionSource) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            State<Boolean> stateCollectIsPressedAsState2 = PressInteractionKt.collectIsPressedAsState(mutableInteractionSource2, composerStartRestartGroup, 6);
            f = 1.0f;
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 1.0f;
            }
            if (z) {
                f = 0.25f;
            }
            f3 = f;
            Modifier modifierM1486clickableO2vRcR0$default2 = ClickableKt.m1486clickableO2vRcR0$default(PaddingKt.m2044padding3ABfNKs(BorderKt.m1466borderxT4_qwU(BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(SizeKt.m2090size3ABfNKs(modifier4, Dp.m9424constructorimpl(70.0f)), RoundedCornerShapeKt.getCircleShape()), Color.INSTANCE.m6622getTransparent0d7_KjU(), null, 2, null), Dp.m9424constructorimpl(2.0f), androidx.compose.ui.graphics.ColorKt.Color(3221225471L), RoundedCornerShapeKt.getCircleShape()), Dp.m9424constructorimpl(5.0f)), mutableInteractionSource2, null, z, null, null, function0, 24, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 351383406, "CC(remember):FusionAICameraFooterView.kt#9igjgp");
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraFooterViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FusionAICameraFooterViewKt.FusionAIShutterButton$lambda$2$0((SemanticsPropertyReceiver) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierSemantics$default2 = SemanticsModifierKt.semantics$default(modifierM1486clickableO2vRcR0$default2, false, (Function1) objRememberedValue2, 1, null);
            Alignment center2 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierSemantics$default2);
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
            Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1332884640, "C235@9229L22,229@9013L249:FusionAICameraFooterView.kt#taq6j");
            Modifier modifierScale2 = ScaleKt.scale(BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.getCircleShape()), androidx.compose.ui.graphics.ColorKt.Color(3221225471L), null, 2, null), f2);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1896673056, "CC(remember):FusionAICameraFooterView.kt#9igjgp");
            zChanged = composerStartRestartGroup.changed(f3);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                objRememberedValue3 = new Function1() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraFooterViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FusionAICameraFooterViewKt.FusionAIShutterButton$lambda$3$0$0(f3, (GraphicsLayerScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            } else {
                objRememberedValue3 = new Function1() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraFooterViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FusionAICameraFooterViewKt.FusionAIShutterButton$lambda$3$0$0(f3, (GraphicsLayerScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            BoxKt.Box(GraphicsLayerModifierKt.graphicsLayer(modifierScale2, (Function1) objRememberedValue3), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier4;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraFooterViewKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FusionAICameraFooterViewKt.FusionAIShutterButton$lambda$4(z, function0, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FusionAIShutterButton$lambda$2$0(SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semantics, "capture_shutter");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FusionAIShutterButton$lambda$3$0$0(float f, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setAlpha(f);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FusionAICameraModel FusionAICameraFooterView$lambda$0(State<FusionAICameraModel> state) {
        return state.getValue();
    }

    private static final boolean FusionAIShutterButton$lambda$1(State<Boolean> state) {
        return state.getValue().booleanValue();
    }
}
