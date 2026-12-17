package com.cccis.cccone.app.camera.fusionai;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.foundation.pager.PagerScope;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.foundation.pager.PagerStateKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.CheckCircleKt;
import androidx.compose.material.icons.outlined.CircleKt;
import androidx.compose.material3.IconButtonKt;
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
import androidx.compose.runtime.composer.linkbuffer.GroupFlagsKt;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.ZIndexModifierKt;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.compose.component.CCCHorizontalPagerKt;
import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentClassificationType;
import com.cccis.cccone.rfmobilex.fusionai.dataDetector.FusionAIDetectedOverlayData;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.PhotoPredictionClassification;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.ClassifiedPhotoCaptureState;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraHUDModel;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraMode;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraModel;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraViewModel;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAIDetectedData;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAIModelStatusInfo;
import com.cccis.cccone.xrfmobile.core.configuration.BuildConfigKt;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: FusionAICameraHudView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000f\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001as\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00012\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001a2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000e0\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u001eH\u0001¢\u0006\u0004\b\u001f\u0010 \u001a\u001f\u0010!\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020#2\b\b\u0002\u0010\u001d\u001a\u00020\u001eH\u0003¢\u0006\u0002\u0010$\u001a\u001d\u0010%\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u0012H\u0003¢\u0006\u0002\u0010)\u001a9\u0010*\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020\u00152\u0006\u0010/\u001a\u0002002\b\b\u0002\u0010\u001d\u001a\u00020\u001eH\u0001¢\u0006\u0004\b1\u00102\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0003\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0005\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0006\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0007\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\b\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\t\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\n\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u000b\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\f\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002¨\u00063²\u0006\n\u00104\u001a\u000205X\u008a\u0084\u0002²\u0006\n\u00106\u001a\u000207X\u008a\u0084\u0002²\u0006\n\u00108\u001a\u00020\u0012X\u008a\u008e\u0002"}, d2 = {"HudHorizontalInset", "Landroidx/compose/ui/unit/Dp;", "F", "HudVerticalInset", "HudFooterClearance", "HudZoomRightInset", "HudZoomRightNudge", "HudFlashButtonSize", "HudFlashIconSize", "IndicatorInset", "ClassificationLabelInset", "ClassificationPagerIndicatorInset", "ClassificationDockedBottomInset", "FusionAICameraHudView", "", "cameraViewModel", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAICameraViewModel;", "flashEnabled", "", "flashAvailable", "zoomValue", "", "zoomMin", "zoomMax", "statusBarTopPadding", "onFlashClick", "Lkotlin/Function0;", "onZoomChanged", "Lkotlin/Function1;", "modifier", "Landroidx/compose/ui/Modifier;", "FusionAICameraHudView-cJHQLPU", "(Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAICameraViewModel;ZZFFFFLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "FusionAIModelStatusView", "modelStatusInfo", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAIModelStatusInfo;", "(Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAIModelStatusInfo;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "ModelStatusRow", "label", "", "loaded", "(Ljava/lang/String;ZLandroidx/compose/runtime/Composer;I)V", "CameraGridView", "rows", "", "columns", "lineThickness", "gridColor", "Landroidx/compose/ui/graphics/Color;", "CameraGridView-uDo3WH8", "(IIFJLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "androidApp", "cameraModel", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAICameraModel;", "hudModel", "Lcom/cccis/cccone/rfmobilex/fusionai/viewModels/camera/FusionAICameraHUDModel;", "isPhotoCaptureListShowing"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class FusionAICameraHudViewKt {
    private static final float ClassificationDockedBottomInset;
    private static final float ClassificationLabelInset;
    private static final float ClassificationPagerIndicatorInset;
    private static final float HudHorizontalInset = Dp.m9424constructorimpl(16.0f);
    private static final float HudVerticalInset = Dp.m9424constructorimpl(12.0f);
    private static final float HudFooterClearance = Dp.m9424constructorimpl(170.0f);
    private static final float HudZoomRightInset = Dp.m9424constructorimpl(0.0f);
    private static final float HudZoomRightNudge = Dp.m9424constructorimpl(6.0f);
    private static final float HudFlashButtonSize = Dp.m9424constructorimpl(40.0f);
    private static final float HudFlashIconSize = Dp.m9424constructorimpl(18.0f);
    private static final float IndicatorInset = Dp.m9424constructorimpl(0.0f);

    static final Unit CameraGridView_uDo3WH8$lambda$4(int i, int i2, float f, long j, Modifier modifier, int i3, int i4, Composer composer, int i5) {
        m10607CameraGridViewuDo3WH8(i, i2, f, j, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
        return Unit.INSTANCE;
    }

    static final Unit FusionAICameraHudView_cJHQLPU$lambda$7(FusionAICameraViewModel fusionAICameraViewModel, boolean z, boolean z2, float f, float f2, float f3, float f4, Function0 function0, Function1 function1, Modifier modifier, int i, int i2, Composer composer, int i3) {
        m10608FusionAICameraHudViewcJHQLPU(fusionAICameraViewModel, z, z2, f, f2, f3, f4, function0, function1, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit FusionAIModelStatusView$lambda$1(FusionAIModelStatusInfo fusionAIModelStatusInfo, Modifier modifier, int i, int i2, Composer composer, int i3) {
        FusionAIModelStatusView(fusionAIModelStatusInfo, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit ModelStatusRow$lambda$1(String str, boolean z, int i, Composer composer, int i2) {
        ModelStatusRow(str, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: FusionAICameraHudView-cJHQLPU, reason: not valid java name */
    public static final void m10608FusionAICameraHudViewcJHQLPU(final FusionAICameraViewModel cameraViewModel, final boolean z, final boolean z2, final float f, final float f2, final float f3, final float f4, final Function0<Unit> onFlashClick, final Function1<? super Float, Unit> onZoomChanged, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        final float f5;
        final float f6;
        final float f7;
        float f8;
        Composer composer2;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(cameraViewModel, "cameraViewModel");
        Intrinsics.checkNotNullParameter(onFlashClick, "onFlashClick");
        Intrinsics.checkNotNullParameter(onZoomChanged, "onZoomChanged");
        Composer composerStartRestartGroup = composer.startRestartGroup(1102629054);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(FusionAICameraHudView)N(cameraViewModel,flashEnabled,flashAvailable,zoomValue,zoomMin,zoomMax,statusBarTopPadding:c#ui.unit.Dp,onFlashClick,onZoomChanged,modifier)85@3768L16,86@3830L16,87@3884L34,89@3960L14,89@3998L7,90@4055L7,97@4324L9650,93@4160L9814:FusionAICameraHudView.kt#taq6j");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(cameraViewModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            f5 = f;
            i3 |= composerStartRestartGroup.changed(f5) ? 2048 : 1024;
        } else {
            f5 = f;
        }
        if ((i & 24576) == 0) {
            f6 = f2;
            i3 |= composerStartRestartGroup.changed(f6) ? 16384 : 8192;
        } else {
            f6 = f2;
        }
        if ((196608 & i) == 0) {
            f7 = f3;
            i3 |= composerStartRestartGroup.changed(f7) ? 131072 : 65536;
        } else {
            f7 = f3;
        }
        if ((1572864 & i) == 0) {
            f8 = f4;
            i3 |= composerStartRestartGroup.changed(f8) ? 1048576 : 524288;
        } else {
            f8 = f4;
        }
        if ((12582912 & i) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onFlashClick) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onZoomChanged) ? 67108864 : GroupFlagsKt.HasAuxSlotFlag;
        }
        int i4 = i2 & 512;
        if (i4 != 0) {
            i3 |= 805306368;
        } else if ((i & 805306368) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? GroupFlagsKt.HasMovableContentFlag : 268435456;
        }
        if (!composerStartRestartGroup.shouldExecute((i3 & 306783379) != 306783378, i3 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            modifier2 = modifier;
        } else {
            Modifier.Companion companion = i4 != 0 ? Modifier.INSTANCE : modifier;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1102629054, i3, -1, "com.cccis.cccone.app.camera.fusionai.FusionAICameraHudView (FusionAICameraHudView.kt:83)");
            }
            final State stateCollectAsState = SnapshotStateKt.collectAsState(cameraViewModel.getModel(), null, composerStartRestartGroup, 0, 1);
            final State stateCollectAsState2 = SnapshotStateKt.collectAsState(cameraViewModel.getHudModel(), null, composerStartRestartGroup, 0, 1);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1230383328, "CC(remember):FusionAICameraHudView.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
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
            final float fM9424constructorimpl = Dp.m9424constructorimpl(HudFooterClearance + ((Density) objConsume2).mo1628toDpu2uoSUM(bottom));
            Modifier modifierM2045paddingVpY3zN4 = PaddingKt.m2045paddingVpY3zN4(SizeKt.fillMaxSize$default(companion, 0.0f, 1, null), HudHorizontalInset, HudVerticalInset);
            Modifier modifier3 = companion;
            final float f9 = f8;
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1280391060, true, new Function3() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraHudViewKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return FusionAICameraHudViewKt.FusionAICameraHudView_cJHQLPU$lambda$6(fM9424constructorimpl, f9, stateCollectAsState2, cameraViewModel, f5, f6, f7, onZoomChanged, stateCollectAsState, mutableState, onFlashClick, z2, z, (BoxWithConstraintsScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54);
            composer2 = composerStartRestartGroup;
            BoxWithConstraintsKt.BoxWithConstraints(modifierM2045paddingVpY3zN4, null, false, composableLambdaRememberComposableLambda, composer2, 3072, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraHudViewKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FusionAICameraHudViewKt.FusionAICameraHudView_cJHQLPU$lambda$7(cameraViewModel, z, z2, f, f2, f3, f4, onFlashClick, onZoomChanged, modifier2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean FusionAICameraHudView_cJHQLPU$lambda$3(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void FusionAICameraHudView_cJHQLPU$lambda$4(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v49 */
    /* JADX WARN: Type inference failed for: r10v20, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12, types: [int] */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11, types: [int] */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r22v2 */
    /* JADX WARN: Type inference failed for: r22v3 */
    /* JADX WARN: Type inference failed for: r3v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v4, types: [int] */
    /* JADX WARN: Type inference failed for: r3v40 */
    /* JADX WARN: Type inference failed for: r3v41 */
    /* JADX WARN: Type inference failed for: r3v42 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11, types: [int] */
    /* JADX WARN: Type inference failed for: r5v24 */
    static final Unit FusionAICameraHudView_cJHQLPU$lambda$6(float f, float f2, State state, final FusionAICameraViewModel fusionAICameraViewModel, float f3, float f4, float f5, Function1 function1, State state2, final MutableState mutableState, Function0 function0, final boolean z, final boolean z2, BoxWithConstraintsScope BoxWithConstraints, Composer composer, int i) {
        int i2;
        ?? r0;
        FusionAIDetectedOverlayData fusionAIDetectedOverlayData;
        int i3;
        float f6;
        ?? r3;
        ?? r5;
        FusionAIDetectedOverlayData fusionAIDetectedOverlayData2;
        FusionAICameraHudViewKt$FusionAICameraHudView$1$4$1 fusionAICameraHudViewKt$FusionAICameraHudView$1$4$1;
        ?? r11;
        int i4;
        final List<ClassifiedPhotoCaptureState> list;
        PagerState pagerState;
        FusionAICameraHudViewKt$FusionAICameraHudView$1$5$1 fusionAICameraHudViewKt$FusionAICameraHudView$1$5$1;
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
        ComposerKt.sourceInformation(composer2, "C112@4909L2378,161@7297L1236,292@13234L369:FusionAICameraHudView.kt#taq6j");
        if ((i & 6) == 0) {
            i2 = i | (composer2.changed(BoxWithConstraints) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (composer2.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1280391060, i2, -1, "com.cccis.cccone.app.camera.fusionai.FusionAICameraHudView.<anonymous> (FusionAICameraHudView.kt:98)");
            }
            boolean z3 = Dp.m9423compareTo0680j_4(BoxWithConstraints.mo1940getMaxWidthD9Ej5fM(), BoxWithConstraints.mo1939getMaxHeightD9Ej5fM()) > 0;
            float fM9424constructorimpl = Dp.m9424constructorimpl(FusionAICameraHudView_cJHQLPU$lambda$0(state2).getMode() == FusionAICameraMode.MANUAL ? 52.0f : 80.0f);
            float fM9424constructorimpl2 = Dp.m9424constructorimpl(Dp.m9424constructorimpl(10.0f) + fM9424constructorimpl);
            float fM9438unboximpl = ((Dp) RangesKt.coerceAtLeast(Dp.m9422boximpl(Dp.m9424constructorimpl(Dp.m9424constructorimpl(BoxWithConstraints.mo1939getMaxHeightD9Ej5fM() - f) - f2)), Dp.m9422boximpl(Dp.m9424constructorimpl(180.0f)))).m9438unboximpl();
            String str = "CC(remember):FusionAICameraHudView.kt#9igjgp";
            if (FusionAICameraHudView_cJHQLPU$lambda$3(mutableState)) {
                composer2.startReplaceGroup(525877432);
                ComposerKt.sourceInformation(composer2, "108@4838L37,104@4699L190");
                Modifier modifierZIndex = ZIndexModifierKt.zIndex(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f);
                ComposerKt.sourceInformationMarkerStart(composer2, 2095178489, "CC(remember):FusionAICameraHudView.kt#9igjgp");
                Object objRememberedValue = composer2.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraHudViewKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FusionAICameraHudViewKt.FusionAICameraHudView_cJHQLPU$lambda$6$0$0(mutableState);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                BoxKt.Box(ClickableKt.m1490clickableoSLSa3U$default(modifierZIndex, false, null, null, null, (Function0) objRememberedValue, 15, null), composer2, 0);
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(526083086);
                composer2.endReplaceGroup();
            }
            Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(ZIndexModifierKt.zIndex(BoxWithConstraints.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopEnd()), 2.0f), 0.0f, f2, IndicatorInset, 0.0f, 9, null);
            String str2 = "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierM2048paddingqDBjuR0$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            String str3 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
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
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -901191947, "C:FusionAICameraHudView.kt#taq6j");
            if (FusionAICameraHudView_cJHQLPU$lambda$0(state2).isRetakeMode()) {
                str2 = "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo";
                str = "CC(remember):FusionAICameraHudView.kt#9igjgp";
                str3 = str3;
                r0 = 0;
                composer2.startReplaceGroup(-899112344);
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(-901162157);
                ComposerKt.sourceInformation(composer2, "155@7086L58,141@6254L1009");
                if (FusionAICameraHudView_cJHQLPU$lambda$3(mutableState)) {
                    composer2.startReplaceGroup(-901147339);
                    ComposerKt.sourceInformation(composer2, "123@5429L223,120@5215L1003");
                    List<ClassifiedPhotoCaptureState> photoCaptureList = FusionAICameraHudView_cJHQLPU$lambda$1(state).getPhotoCaptureList();
                    float fM9424constructorimpl3 = Dp.m9424constructorimpl(fM9424constructorimpl2 + Dp.m9424constructorimpl(8.0f));
                    ComposerKt.sourceInformationMarkerStart(composer2, -2107272519, "CC(remember):FusionAICameraHudView.kt#9igjgp");
                    boolean zChangedInstance = composer2.changedInstance(fusionAICameraViewModel);
                    Object objRememberedValue2 = composer2.rememberedValue();
                    if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraHudViewKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return FusionAICameraHudViewKt.FusionAICameraHudView_cJHQLPU$lambda$6$1$0$0(fusionAICameraViewModel, mutableState, (ClassifiedPhotoCaptureState) obj);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    FusionAIPhotoCaptureListViewKt.m10625FusionAIPhotoCaptureListViewDzVHIIc(photoCaptureList, fM9424constructorimpl3, (Function1) objRememberedValue2, ClipKt.clip(SizeKt.m2078heightInVpY3zN4$default(boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopEnd()), 0.0f, fM9438unboximpl, 1, null), RoundedCornerShapeKt.m2353RoundedCornerShapea9UjIt4(Dp.m9424constructorimpl(6.0f), Dp.m9424constructorimpl(fM9424constructorimpl / 2.0f), Dp.m9424constructorimpl(6.0f), Dp.m9424constructorimpl(6.0f))), composer, 0, 0);
                    composer2 = composer;
                    composer2.endReplaceGroup();
                } else {
                    composer2.startReplaceGroup(-900145016);
                    composer2.endReplaceGroup();
                }
                PhotoPredictionClassification activePredictionClassification = FusionAICameraHudView_cJHQLPU$lambda$1(state).getActivePredictionClassification();
                AttachmentClassificationType attachmentClassificationType = activePredictionClassification != null ? activePredictionClassification.getAttachmentClassificationType() : null;
                List<AttachmentClassificationType> capturedClassifications = FusionAICameraHudView_cJHQLPU$lambda$1(state).getCapturedClassifications();
                FusionAIClassificationIndicatorStyle fusionAIClassificationIndicatorStyle = FusionAICameraHudView_cJHQLPU$lambda$0(state2).getMode() == FusionAICameraMode.MANUAL ? FusionAIClassificationIndicatorStyle.Compact : FusionAIClassificationIndicatorStyle.Segmented;
                Modifier modifierM1455backgroundbw27NRU$default = BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(SizeKt.m2090size3ABfNKs(boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopEnd()), fM9424constructorimpl), RoundedCornerShapeKt.getCircleShape()), Color.m6586copywmQWz5c$default(Color.INSTANCE.m6613getBlack0d7_KjU(), 0.75f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null);
                ComposerKt.sourceInformationMarkerStart(composer2, -2107219660, str);
                Object objRememberedValue3 = composer2.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraHudViewKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FusionAICameraHudViewKt.FusionAICameraHudView_cJHQLPU$lambda$6$1$1$0(mutableState);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                r0 = 0;
                FusionAIClassificationIndicatorViewKt.FusionAIClassificationIndicatorView(attachmentClassificationType, capturedClassifications, z3, fusionAIClassificationIndicatorStyle, PaddingKt.m2044padding3ABfNKs(ClickableKt.m1490clickableoSLSa3U$default(modifierM1455backgroundbw27NRU$default, false, null, null, null, (Function0) objRememberedValue3, 15, null), FusionAICameraHudView_cJHQLPU$lambda$0(state2).getMode() == FusionAICameraMode.MANUAL ? Dp.m9424constructorimpl(5.0f) : Dp.m9424constructorimpl(8.0f)), composer2, 0, 0);
                composer2.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Modifier modifierM2048paddingqDBjuR0$default2 = PaddingKt.m2048paddingqDBjuR0$default(BoxWithConstraints.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomStart()), 0.0f, 0.0f, 0.0f, Dp.m9424constructorimpl(f + Dp.m9424constructorimpl(4.0f)), 7, null);
            float f7 = HudFlashButtonSize;
            Modifier modifierM1455backgroundbw27NRU$default2 = BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(SizeKt.m2090size3ABfNKs(modifierM2048paddingqDBjuR0$default2, f7), RoundedCornerShapeKt.getCircleShape()), ColorKt.Color(2047873040), null, 2, null);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, str2);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center, r0);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str3);
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, r0));
            CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierM1455backgroundbw27NRU$default2);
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
            Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -382867046, "C174@7805L718,170@7635L888:FusionAICameraHudView.kt#taq6j");
            IconButtonKt.IconButton(function0, SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, f7), z, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1329546449, true, new Function2() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraHudViewKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FusionAICameraHudViewKt.FusionAICameraHudView_cJHQLPU$lambda$6$2$0(z, z2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer2, 54), composer, 1572912, 56);
            Composer composer3 = composer;
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            if (FusionAICameraHudView_cJHQLPU$lambda$0(state2).getMode() != FusionAICameraMode.MANUAL || FusionAICameraHudView_cJHQLPU$lambda$0(state2).isRetakeMode()) {
                ?? r4 = r0;
                String str4 = str3;
                fusionAIDetectedOverlayData = null;
                i3 = 2;
                if (FusionAICameraHudView_cJHQLPU$lambda$0(state2).isRetakeMode()) {
                    composer3.startReplaceGroup(533048662);
                    ComposerKt.sourceInformation(composer3, "261@11921L416");
                    f6 = 0.0f;
                    Modifier modifierM2078heightInVpY3zN4$default = SizeKt.m2078heightInVpY3zN4$default(PaddingKt.m2048paddingqDBjuR0$default(BoxWithConstraints.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter()), 0.0f, 0.0f, 0.0f, f, 7, null), f7, 0.0f, 2, null);
                    Alignment center2 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, str2);
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(center2, r4);
                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, str4);
                    int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, r4 == true ? 1 : 0));
                    CompositionLocalMap currentCompositionLocalMap3 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer3, modifierM2078heightInVpY3zN4$default);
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
                    Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer3, -743733187, "C268@12210L113:FusionAICameraHudView.kt#taq6j");
                    String lowerCase = FusionAICameraHudView_cJHQLPU$lambda$0(state2).getRetakeDisplayLabel().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    ClassificationLabelViewKt.ClassificationLabelView(lowerCase, null, composer3, r4 == true ? 1 : 0, 2);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endReplaceGroup();
                    r3 = r4;
                } else {
                    f6 = 0.0f;
                    if (FusionAICameraHudView_cJHQLPU$lambda$0(state2).getMode() != FusionAICameraMode.AI || FusionAICameraHudView_cJHQLPU$lambda$1(state).getActivePredictionClassification() == null) {
                        composer3.startReplaceGroup(534341486);
                        composer3.endReplaceGroup();
                        r3 = r4;
                    } else {
                        composer3.startReplaceGroup(533598633);
                        ComposerKt.sourceInformation(composer3, "273@12465L749");
                        Modifier modifierM2078heightInVpY3zN4$default2 = SizeKt.m2078heightInVpY3zN4$default(PaddingKt.m2048paddingqDBjuR0$default(BoxWithConstraints.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter()), 0.0f, 0.0f, 0.0f, f, 7, null), f7, 0.0f, 2, null);
                        Alignment bottomCenter = Alignment.INSTANCE.getBottomCenter();
                        ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, str2);
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(bottomCenter, r4);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, str4);
                        int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, r4 == true ? 1 : 0));
                        CompositionLocalMap currentCompositionLocalMap4 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer3, modifierM2078heightInVpY3zN4$default2);
                        Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            composer3.createNode(constructor4);
                        } else {
                            composer3.useNode();
                        }
                        Composer composerM5689constructorimpl4 = Updater.m5689constructorimpl(composer3);
                        Updater.m5697setimpl(composerM5689constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer3, 2131920215, "C280@12760L140:FusionAICameraHudView.kt#taq6j");
                        PhotoPredictionClassification activePredictionClassification2 = FusionAICameraHudView_cJHQLPU$lambda$1(state).getActivePredictionClassification();
                        Intrinsics.checkNotNull(activePredictionClassification2);
                        String lowerCase2 = activePredictionClassification2.getPredictionLabel().toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                        ClassificationLabelViewKt.ClassificationLabelView(lowerCase2, null, composer3, r4 == true ? 1 : 0, 2);
                        FusionAIDetectedData detectedData = FusionAICameraHudView_cJHQLPU$lambda$1(state).getDetectedData();
                        FusionAIDetectedOverlayData detectedOverlayData = detectedData != null ? detectedData.getDetectedOverlayData() : null;
                        if (detectedOverlayData == null) {
                            composer3.startReplaceGroup(2132113374);
                            composer3.endReplaceGroup();
                        } else {
                            composer3.startReplaceGroup(2132113375);
                            ComposerKt.sourceInformation(composer3, "*284@13010L172");
                            DetectedDataLabelViewKt.DetectedDataLabelView(detectedOverlayData, PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m9424constructorimpl(30.0f), 7, null), composer3, 48, r4 == true ? 1 : 0);
                            Unit unit = Unit.INSTANCE;
                            composer3.endReplaceGroup();
                            Unit unit2 = Unit.INSTANCE;
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endReplaceGroup();
                        r3 = r4;
                    }
                }
            } else {
                composer3.startReplaceGroup(529922188);
                ComposerKt.sourceInformation(composer3, "200@9063L19,200@9005L78,202@9142L218,202@9097L263,208@9425L846,208@9374L897,224@10285L1576");
                final List<ClassifiedPhotoCaptureState> photoCaptureList2 = FusionAICameraHudView_cJHQLPU$lambda$1(state).getPhotoCaptureList();
                ClassifiedPhotoCaptureState activeClassifiedPhotoCaptureItem = FusionAICameraHudView_cJHQLPU$lambda$1(state).getActiveClassifiedPhotoCaptureItem();
                AttachmentClassificationType classificationType = activeClassifiedPhotoCaptureItem != null ? activeClassifiedPhotoCaptureItem.getClassificationType() : null;
                Iterator<ClassifiedPhotoCaptureState> it = photoCaptureList2.iterator();
                ?? r14 = r0;
                while (true) {
                    if (!it.hasNext()) {
                        r5 = -1;
                        break;
                    }
                    if (it.next().getClassificationType() == classificationType) {
                        r5 = r14;
                        break;
                    }
                    r14++;
                }
                int iCoerceAtLeast = RangesKt.coerceAtLeast((int) r5, (int) r0);
                ComposerKt.sourceInformationMarkerStart(composer3, 2095313671, str);
                boolean zChangedInstance2 = composer3.changedInstance(photoCaptureList2);
                Object objRememberedValue4 = composer3.rememberedValue();
                if (zChangedInstance2 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraHudViewKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Integer.valueOf(photoCaptureList2.size());
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                PagerState pagerStateRememberPagerState = PagerStateKt.rememberPagerState(iCoerceAtLeast, 0.0f, (Function0) objRememberedValue4, composer, 0, 2);
                Integer numValueOf = Integer.valueOf(iCoerceAtLeast);
                Integer numValueOf2 = Integer.valueOf(photoCaptureList2.size());
                ComposerKt.sourceInformationMarkerStart(composer, 2095316398, str);
                boolean zChangedInstance3 = composer.changedInstance(photoCaptureList2) | composer.changed(iCoerceAtLeast) | composer.changed(pagerStateRememberPagerState);
                Object objRememberedValue5 = composer.rememberedValue();
                if (zChangedInstance3 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    fusionAIDetectedOverlayData2 = null;
                    fusionAICameraHudViewKt$FusionAICameraHudView$1$4$1 = new FusionAICameraHudViewKt$FusionAICameraHudView$1$4$1(photoCaptureList2, iCoerceAtLeast, pagerStateRememberPagerState, null);
                    composer.updateRememberedValue(fusionAICameraHudViewKt$FusionAICameraHudView$1$4$1);
                } else {
                    fusionAICameraHudViewKt$FusionAICameraHudView$1$4$1 = objRememberedValue5;
                    fusionAIDetectedOverlayData2 = null;
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                EffectsKt.LaunchedEffect(numValueOf, numValueOf2, (Function2) fusionAICameraHudViewKt$FusionAICameraHudView$1$4$1, composer, r0);
                Integer numValueOf3 = Integer.valueOf(pagerStateRememberPagerState.getCurrentPage());
                ComposerKt.sourceInformationMarkerStart(composer, 2095326082, str);
                boolean zChangedInstance4 = composer.changedInstance(photoCaptureList2) | composer.changed(pagerStateRememberPagerState) | composer.changed(state) | composer.changedInstance(fusionAICameraViewModel);
                Object objRememberedValue6 = composer.rememberedValue();
                if (zChangedInstance4 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    r11 = r0 == true ? 1 : 0;
                    i4 = 2;
                    list = photoCaptureList2;
                    pagerState = pagerStateRememberPagerState;
                    fusionAICameraHudViewKt$FusionAICameraHudView$1$5$1 = new FusionAICameraHudViewKt$FusionAICameraHudView$1$5$1(list, pagerState, fusionAICameraViewModel, state, null);
                    composer.updateRememberedValue(fusionAICameraHudViewKt$FusionAICameraHudView$1$5$1);
                } else {
                    r11 = r0;
                    list = photoCaptureList2;
                    pagerState = pagerStateRememberPagerState;
                    fusionAICameraHudViewKt$FusionAICameraHudView$1$5$1 = objRememberedValue6;
                    i4 = 2;
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                EffectsKt.LaunchedEffect(numValueOf3, list, (Function2) fusionAICameraHudViewKt$FusionAICameraHudView$1$5$1, composer, r11);
                Modifier modifierM2048paddingqDBjuR0$default3 = PaddingKt.m2048paddingqDBjuR0$default(BoxWithConstraints.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter()), 0.0f, 0.0f, 0.0f, f, 7, null);
                Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composer, 48);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, str3);
                int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, r11));
                CompositionLocalMap currentCompositionLocalMap5 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer, modifierM2048paddingqDBjuR0$default3);
                Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor5);
                } else {
                    composer.useNode();
                }
                Composer composerM5689constructorimpl5 = Updater.m5689constructorimpl(composer);
                Updater.m5697setimpl(composerM5689constructorimpl5, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl5, Integer.valueOf(iHashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, -1654760408, "C248@11420L427,236@10835L1012:FusionAICameraHudView.kt#taq6j");
                FusionAIDetectedData detectedData2 = FusionAICameraHudView_cJHQLPU$lambda$1(state).getDetectedData();
                FusionAIDetectedOverlayData detectedOverlayData2 = detectedData2 != null ? detectedData2.getDetectedOverlayData() : fusionAIDetectedOverlayData2;
                if (detectedOverlayData2 == null) {
                    composer.startReplaceGroup(-1654750025);
                    composer.endReplaceGroup();
                } else {
                    composer.startReplaceGroup(-1654750024);
                    ComposerKt.sourceInformation(composer, "*231@10629L171");
                    DetectedDataLabelViewKt.DetectedDataLabelView(detectedOverlayData2, PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m9424constructorimpl(4.0f), 7, null), composer, 48, r11);
                    Unit unit3 = Unit.INSTANCE;
                    composer.endReplaceGroup();
                    Unit unit4 = Unit.INSTANCE;
                }
                Modifier modifierM2095width3ABfNKs = SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(240.0f));
                ?? r15 = list.size() > r25 ? 1 : r11;
                Modifier modifierM2048paddingqDBjuR0$default4 = PaddingKt.m2048paddingqDBjuR0$default(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(240.0f)), 0.0f, Dp.m9424constructorimpl(16.0f), 0.0f, 0.0f, 13, null);
                float fM9424constructorimpl4 = Dp.m9424constructorimpl(8.0f);
                float fM9424constructorimpl5 = Dp.m9424constructorimpl(8.0f);
                long jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
                ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1389352105, r25, new Function4() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraHudViewKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function4
                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                        return FusionAICameraHudViewKt.FusionAICameraHudView_cJHQLPU$lambda$6$7$1(list, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, composer, 54);
                i3 = i4;
                r3 = r11 == true ? 1 : 0;
                fusionAIDetectedOverlayData = fusionAIDetectedOverlayData2;
                CCCHorizontalPagerKt.m10654CCCHorizontalPageryxae9cw(pagerState, modifierM2095width3ABfNKs, false, r15, null, modifierM2048paddingqDBjuR0$default4, fM9424constructorimpl4, fM9424constructorimpl5, jM6624getWhite0d7_KjU, 1.0f, 0.35f, 0, null, composableLambdaRememberComposableLambda, composer, 920322096, 3078, 6164);
                composer3 = composer;
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endReplaceGroup();
                f6 = 0.0f;
            }
            FusionAIZoomSliderKt.FusionAIZoomSlider(f3, f4, f5, function1, PaddingKt.m2048paddingqDBjuR0$default(OffsetKt.m2004offsetVpY3zN4$default(BoxWithConstraints.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomEnd()), HudZoomRightNudge, f6, i3, fusionAIDetectedOverlayData), 0.0f, 0.0f, HudZoomRightInset, f, 3, null), composer3, 0, 0);
            if ((BuildConfigKt.getBuildConfig().isDebug() || BuildConfigKt.getBuildConfig().isQA()) && FusionAICameraHudView_cJHQLPU$lambda$1(state).getModelStatusInfo().isVisible()) {
                composer3.startReplaceGroup(534820064);
                ComposerKt.sourceInformation(composer3, "304@13712L246");
                FusionAIModelStatusView(FusionAICameraHudView_cJHQLPU$lambda$1(state).getModelStatusInfo(), PaddingKt.m2048paddingqDBjuR0$default(BoxWithConstraints.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopCenter()), 0.0f, Dp.m9424constructorimpl(f2 + Dp.m9424constructorimpl(8.0f)), 0.0f, 0.0f, 13, null), composer3, r3, r3);
                composer3.endReplaceGroup();
            } else {
                composer3.startReplaceGroup(535079534);
                composer3.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FusionAICameraHudView_cJHQLPU$lambda$6$0$0(MutableState mutableState) {
        FusionAICameraHudView_cJHQLPU$lambda$4(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FusionAICameraHudView_cJHQLPU$lambda$6$1$0$0(FusionAICameraViewModel fusionAICameraViewModel, MutableState mutableState, ClassifiedPhotoCaptureState selectedItem) {
        Intrinsics.checkNotNullParameter(selectedItem, "selectedItem");
        fusionAICameraViewModel.onPhotoCaptureItemClassificationSelected(selectedItem.getClassificationType());
        FusionAICameraHudView_cJHQLPU$lambda$4(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FusionAICameraHudView_cJHQLPU$lambda$6$1$1$0(MutableState mutableState) {
        FusionAICameraHudView_cJHQLPU$lambda$4(mutableState, !FusionAICameraHudView_cJHQLPU$lambda$3(mutableState));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FusionAICameraHudView_cJHQLPU$lambda$6$2$0(boolean z, boolean z2, Composer composer, int i) {
        int i2;
        long jM6624getWhite0d7_KjU;
        ComposerKt.sourceInformation(composer, "C181@8121L34,180@8085L424:FusionAICameraHudView.kt#taq6j");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1329546449, i, -1, "com.cccis.cccone.app.camera.fusionai.FusionAICameraHudView.<anonymous>.<anonymous>.<anonymous> (FusionAICameraHudView.kt:175)");
            }
            if (!z) {
                i2 = R.drawable.ic_camera_flash_disabled;
            } else if (z2) {
                i2 = R.drawable.ic_camera_flash_selected;
            } else {
                i2 = R.drawable.ic_camera_flash;
            }
            Painter painterPainterResource = PainterResources_androidKt.painterResource(i2, composer, 0);
            if (!z) {
                jM6624getWhite0d7_KjU = ColorKt.Color(2298478591L);
            } else if (z2) {
                jM6624getWhite0d7_KjU = com.cccis.cccone.app.ui.compose.theme.ColorKt.getPrimaryBlue();
            } else {
                jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
            }
            IconKt.m3744Iconww6aTOc(painterPainterResource, "Toggle flash", SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, HudFlashIconSize), jM6624getWhite0d7_KjU, composer, Painter.$stable | 432, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FusionAICameraHudView_cJHQLPU$lambda$6$7$1(List list, PagerScope CCCHorizontalPager, int i, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(CCCHorizontalPager, "$this$CCCHorizontalPager");
        ComposerKt.sourceInformation(composer, "CN(page)250@11498L331:FusionAICameraHudView.kt#taq6j");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1389352105, i2, -1, "com.cccis.cccone.app.camera.fusionai.FusionAICameraHudView.<anonymous>.<anonymous>.<anonymous> (FusionAICameraHudView.kt:249)");
        }
        ClassifiedPhotoCaptureState classifiedPhotoCaptureState = (ClassifiedPhotoCaptureState) list.get(i);
        Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
        Alignment center = Alignment.INSTANCE.getCenter();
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
        ComposerKt.sourceInformationMarkerStart(composer, 2035476843, "C254@11672L135:FusionAICameraHudView.kt#taq6j");
        String lowerCase = classifiedPhotoCaptureState.getClassificationType().getDisplayLabel().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        ClassificationLabelViewKt.ClassificationLabelView(lowerCase, null, composer, 0, 2);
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

    /* JADX WARN: Code duplicated, block: B:23:0x0047  */
    /* JADX WARN: Code duplicated, block: B:24:0x0049  */
    /* JADX WARN: Code duplicated, block: B:27:0x0052 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0054  */
    /* JADX WARN: Code duplicated, block: B:29:0x0059  */
    /* JADX WARN: Code duplicated, block: B:32:0x0060  */
    /* JADX WARN: Code duplicated, block: B:35:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:38:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:42:0x0189  */
    /* JADX WARN: Code duplicated, block: B:43:0x018d  */
    /* JADX WARN: Code duplicated, block: B:46:0x0197  */
    /* JADX WARN: Code duplicated, block: B:48:? A[RETURN, SYNTHETIC] */
    private static final void FusionAIModelStatusView(final FusionAIModelStatusInfo fusionAIModelStatusInfo, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        boolean z;
        final Modifier.Companion companion;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function0<ComposeUiNode> constructor;
        Composer composerStartRestartGroup = composer.startRestartGroup(305215204);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(FusionAIModelStatusView)N(modelStatusInfo,modifier)319@14116L703:FusionAICameraHudView.kt#taq6j");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(fusionAIModelStatusInfo) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 == 0) {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            if ((i3 & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                composerStartRestartGroup.skipToGroupEnd();
                companion = modifier2;
            } else {
                if (i4 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(305215204, i3, -1, "com.cccis.cccone.app.camera.fusionai.FusionAIModelStatusView (FusionAICameraHudView.kt:318)");
                }
                Modifier modifierM2045paddingVpY3zN4 = PaddingKt.m2045paddingVpY3zN4(BackgroundKt.m1454backgroundbw27NRU(companion, Color.m6586copywmQWz5c$default(Color.INSTANCE.m6613getBlack0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(Dp.m9424constructorimpl(8.0f))), Dp.m9424constructorimpl(10.0f), Dp.m9424constructorimpl(8.0f));
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_4 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(4.0f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_4, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2045paddingVpY3zN4);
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
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -203683233, "C325@14375L77,326@14461L77,327@14547L77,328@14633L87,329@14729L84:FusionAICameraHudView.kt#taq6j");
                ModelStatusRow("AutoLabel", fusionAIModelStatusInfo.getAutoLabelLoaded(), composerStartRestartGroup, 6);
                ModelStatusRow("YoloxNano", fusionAIModelStatusInfo.getYoloxNanoLoaded(), composerStartRestartGroup, 6);
                ModelStatusRow("PaddleOCR", fusionAIModelStatusInfo.getPaddleOCRLoaded(), composerStartRestartGroup, 6);
                ModelStatusRow("FuelClassifier", fusionAIModelStatusInfo.getFuelClassifierLoaded(), composerStartRestartGroup, 6);
                ModelStatusRow("FuelDetector", fusionAIModelStatusInfo.getFuelDetectionLoaded(), composerStartRestartGroup, 6);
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
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraHudViewKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FusionAICameraHudViewKt.FusionAIModelStatusView$lambda$1(fusionAIModelStatusInfo, companion, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        modifier2 = modifier;
        if ((i3 & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
            companion = modifier2;
        } else {
            if (i4 != 0) {
                companion = Modifier.INSTANCE;
            } else {
                companion = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(305215204, i3, -1, "com.cccis.cccone.app.camera.fusionai.FusionAIModelStatusView (FusionAICameraHudView.kt:318)");
            }
            Modifier modifierM2045paddingVpY3zN5 = PaddingKt.m2045paddingVpY3zN4(BackgroundKt.m1454backgroundbw27NRU(companion, Color.m6586copywmQWz5c$default(Color.INSTANCE.m6613getBlack0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(Dp.m9424constructorimpl(8.0f))), Dp.m9424constructorimpl(10.0f), Dp.m9424constructorimpl(8.0f));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_5 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(4.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_5, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2045paddingVpY3zN5);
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
            Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -203683233, "C325@14375L77,326@14461L77,327@14547L77,328@14633L87,329@14729L84:FusionAICameraHudView.kt#taq6j");
            ModelStatusRow("AutoLabel", fusionAIModelStatusInfo.getAutoLabelLoaded(), composerStartRestartGroup, 6);
            ModelStatusRow("YoloxNano", fusionAIModelStatusInfo.getYoloxNanoLoaded(), composerStartRestartGroup, 6);
            ModelStatusRow("PaddleOCR", fusionAIModelStatusInfo.getPaddleOCRLoaded(), composerStartRestartGroup, 6);
            ModelStatusRow("FuelClassifier", fusionAIModelStatusInfo.getFuelClassifierLoaded(), composerStartRestartGroup, 6);
            ModelStatusRow("FuelDetector", fusionAIModelStatusInfo.getFuelDetectionLoaded(), composerStartRestartGroup, 6);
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
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraHudViewKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FusionAICameraHudViewKt.FusionAIModelStatusView$lambda$1(fusionAIModelStatusInfo, companion, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void ModelStatusRow(final String str, final boolean z, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1884752420);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(ModelStatusRow)N(label,loaded)335@14900L550:FusionAICameraHudView.kt#taq6j");
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changed(str) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        int i3 = i2;
        if (!composerStartRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1884752420, i3, -1, "com.cccis.cccone.app.camera.fusionai.ModelStatusRow (FusionAICameraHudView.kt:334)");
            }
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_4 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(6.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_4, centerVertically, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2036216452, "C339@15037L250,345@15296L148:FusionAICameraHudView.kt#taq6j");
            ImageVector checkCircle = z ? CheckCircleKt.getCheckCircle(Icons.Filled.INSTANCE) : CircleKt.getCircle(Icons.Outlined.INSTANCE);
            Color.Companion companion2 = Color.INSTANCE;
            IconKt.m3745Iconww6aTOc(checkCircle, (String) null, SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(12.0f)), z ? companion2.m6618getGreen0d7_KjU() : companion2.m6617getGray0d7_KjU(), composerStartRestartGroup, 432, 0);
            composer2 = composerStartRestartGroup;
            TextKt.m4297TextNvy7gAk(str, null, Color.INSTANCE.m6624getWhite0d7_KjU(), null, TextUnitKt.getSp(12), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, (i3 & 14) | 1597824, 0, 262058);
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
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraHudViewKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FusionAICameraHudViewKt.ModelStatusRow$lambda$1(str, z, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x007f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0082  */
    /* JADX WARN: Code duplicated, block: B:48:0x008b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x008d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0092  */
    /* JADX WARN: Code duplicated, block: B:53:0x0099  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:61:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:66:0x0108  */
    /* JADX WARN: Code duplicated, block: B:69:0x0123  */
    /* JADX WARN: Code duplicated, block: B:70:0x0126  */
    /* JADX WARN: Code duplicated, block: B:73:0x012c  */
    /* JADX WARN: Code duplicated, block: B:74:0x012f  */
    /* JADX WARN: Code duplicated, block: B:77:0x0137  */
    /* JADX WARN: Code duplicated, block: B:78:0x013a  */
    /* JADX WARN: Code duplicated, block: B:82:0x0143  */
    /* JADX WARN: Code duplicated, block: B:87:0x0155  */
    /* JADX WARN: Code duplicated, block: B:90:0x016e  */
    /* JADX WARN: Code duplicated, block: B:92:0x0173  */
    /* JADX WARN: Code duplicated, block: B:95:0x017d  */
    /* JADX WARN: Code duplicated, block: B:97:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: CameraGridView-uDo3WH8, reason: not valid java name */
    public static final void m10607CameraGridViewuDo3WH8(final int i, final int i2, final float f, final long j, Modifier modifier, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        boolean z;
        final Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier.Companion companion;
        Object objRememberedValue;
        final Animatable animatable;
        boolean zChangedInstance;
        FusionAICameraHudViewKt$CameraGridView$1$1 fusionAICameraHudViewKt$CameraGridView$1$1RememberedValue;
        boolean zChangedInstance2;
        Object objRememberedValue2;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        Object objRememberedValue3;
        Composer composerStartRestartGroup = composer.startRestartGroup(1764082864);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(CameraGridView)N(rows,columns,lineThickness,gridColor:c#ui.graphics.Color,modifier)366@15793L28,367@15847L191,367@15826L212,375@16094L46,376@16147L648,374@16044L751:FusionAICameraHudView.kt#taq6j");
        if ((i3 & 6) == 0) {
            i5 = (composerStartRestartGroup.changed(i) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= composerStartRestartGroup.changed(i2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= composerStartRestartGroup.changed(f) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= composerStartRestartGroup.changed(j) ? 2048 : 1024;
        }
        int i6 = i4 & 16;
        if (i6 == 0) {
            if ((i3 & 24576) == 0) {
                modifier2 = modifier;
                i5 |= composerStartRestartGroup.changed(modifier2) ? 16384 : 8192;
            }
            if ((i5 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i5 & 1)) {
                composerStartRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
            } else {
                if (i6 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1764082864, i5, -1, "com.cccis.cccone.app.camera.fusionai.CameraGridView (FusionAICameraHudView.kt:365)");
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1228444596, "CC(remember):FusionAICameraHudView.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = AnimatableKt.Animatable$default(10.0f, 0.0f, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                animatable = (Animatable) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Unit unit = Unit.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1228442705, "CC(remember):FusionAICameraHudView.kt#9igjgp");
                zChangedInstance = composerStartRestartGroup.changedInstance(animatable);
                fusionAICameraHudViewKt$CameraGridView$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance || fusionAICameraHudViewKt$CameraGridView$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    fusionAICameraHudViewKt$CameraGridView$1$1RememberedValue = new FusionAICameraHudViewKt$CameraGridView$1$1(animatable, null);
                    composerStartRestartGroup.updateRememberedValue(fusionAICameraHudViewKt$CameraGridView$1$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) fusionAICameraHudViewKt$CameraGridView$1$1RememberedValue, composerStartRestartGroup, 6);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1228434946, "CC(remember):FusionAICameraHudView.kt#9igjgp");
                zChangedInstance2 = composerStartRestartGroup.changedInstance(animatable);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraHudViewKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return FusionAICameraHudViewKt.CameraGridView_uDo3WH8$lambda$2$0(animatable, (GraphicsLayerScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifierGraphicsLayer = GraphicsLayerModifierKt.graphicsLayer(companion, (Function1) objRememberedValue2);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1228432648, "CC(remember):FusionAICameraHudView.kt#9igjgp");
                if ((i5 & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if ((i5 & 14) == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z6 = z2 | z3;
                if ((i5 & 7168) == 2048) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = z6 | z4 | ((i5 & 896) == 256);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (!z5 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    Function1 function1 = new Function1() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraHudViewKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return FusionAICameraHudViewKt.CameraGridView_uDo3WH8$lambda$3$0(i2, i, j, f, (DrawScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(function1);
                    objRememberedValue3 = function1;
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                CanvasKt.Canvas(modifierGraphicsLayer, (Function1) objRememberedValue3, composerStartRestartGroup, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = companion;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraHudViewKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FusionAICameraHudViewKt.CameraGridView_uDo3WH8$lambda$4(i, i2, f, j, modifier3, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 24576;
        modifier2 = modifier;
        if ((i5 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i5 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            if (i6 != 0) {
                companion = Modifier.INSTANCE;
            } else {
                companion = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1764082864, i5, -1, "com.cccis.cccone.app.camera.fusionai.CameraGridView (FusionAICameraHudView.kt:365)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1228444596, "CC(remember):FusionAICameraHudView.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = AnimatableKt.Animatable$default(10.0f, 0.0f, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            animatable = (Animatable) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Unit unit2 = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1228442705, "CC(remember):FusionAICameraHudView.kt#9igjgp");
            zChangedInstance = composerStartRestartGroup.changedInstance(animatable);
            fusionAICameraHudViewKt$CameraGridView$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChangedInstance) {
                fusionAICameraHudViewKt$CameraGridView$1$1RememberedValue = new FusionAICameraHudViewKt$CameraGridView$1$1(animatable, null);
                composerStartRestartGroup.updateRememberedValue(fusionAICameraHudViewKt$CameraGridView$1$1RememberedValue);
            } else {
                fusionAICameraHudViewKt$CameraGridView$1$1RememberedValue = new FusionAICameraHudViewKt$CameraGridView$1$1(animatable, null);
                composerStartRestartGroup.updateRememberedValue(fusionAICameraHudViewKt$CameraGridView$1$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(unit2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) fusionAICameraHudViewKt$CameraGridView$1$1RememberedValue, composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1228434946, "CC(remember):FusionAICameraHudView.kt#9igjgp");
            zChangedInstance2 = composerStartRestartGroup.changedInstance(animatable);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (!zChangedInstance2) {
                objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraHudViewKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FusionAICameraHudViewKt.CameraGridView_uDo3WH8$lambda$2$0(animatable, (GraphicsLayerScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraHudViewKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FusionAICameraHudViewKt.CameraGridView_uDo3WH8$lambda$2$0(animatable, (GraphicsLayerScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierGraphicsLayer2 = GraphicsLayerModifierKt.graphicsLayer(companion, (Function1) objRememberedValue2);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1228432648, "CC(remember):FusionAICameraHudView.kt#9igjgp");
            if ((i5 & 112) == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            if ((i5 & 14) == 4) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean z7 = z2 | z3;
            if ((i5 & 7168) == 2048) {
                z4 = true;
            } else {
                z4 = false;
            }
            z5 = z7 | z4 | ((i5 & 896) == 256);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (!z5) {
                Function1 function2 = new Function1() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraHudViewKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FusionAICameraHudViewKt.CameraGridView_uDo3WH8$lambda$3$0(i2, i, j, f, (DrawScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(function2);
                objRememberedValue3 = function2;
            } else {
                Function1 function3 = new Function1() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraHudViewKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FusionAICameraHudViewKt.CameraGridView_uDo3WH8$lambda$3$0(i2, i, j, f, (DrawScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(function3);
                objRememberedValue3 = function3;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CanvasKt.Canvas(modifierGraphicsLayer2, (Function1) objRememberedValue3, composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = companion;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAICameraHudViewKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FusionAICameraHudViewKt.CameraGridView_uDo3WH8$lambda$4(i, i2, f, j, modifier3, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CameraGridView_uDo3WH8$lambda$2$0(Animatable animatable, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setScaleX(((Number) animatable.getValue()).floatValue());
        graphicsLayer.setScaleY(((Number) animatable.getValue()).floatValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CameraGridView_uDo3WH8$lambda$3$0(int i, int i2, long j, float f, DrawScope drawScope) {
        DrawScope Canvas = drawScope;
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float fIntBitsToFloat = Float.intBitsToFloat((int) (Canvas.mo7161getSizeNHjbRc() >> 32)) / i;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (Canvas.mo7161getSizeNHjbRc() & 4294967295L)) / i2;
        int i3 = 1;
        while (i3 < i) {
            float f2 = i3 * fIntBitsToFloat;
            DrawScope.m7147drawLineNGM6Ib0$default(Canvas, j, Offset.m6317constructorimpl((((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L)), Offset.m6317constructorimpl((((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.mo7161getSizeNHjbRc() & 4294967295L)))) & 4294967295L)), f, 0, null, 0.0f, null, 0, 496, null);
            i3++;
            Canvas = drawScope;
        }
        for (int i4 = 1; i4 < i2; i4++) {
            float f3 = i4 * fIntBitsToFloat2;
            DrawScope.m7147drawLineNGM6Ib0$default(drawScope, j, Offset.m6317constructorimpl((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L)), Offset.m6317constructorimpl((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawScope.mo7161getSizeNHjbRc() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L)), f, 0, null, 0.0f, null, 0, 496, null);
        }
        return Unit.INSTANCE;
    }

    private static final FusionAICameraModel FusionAICameraHudView_cJHQLPU$lambda$0(State<FusionAICameraModel> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FusionAICameraHUDModel FusionAICameraHudView_cJHQLPU$lambda$1(State<FusionAICameraHUDModel> state) {
        return state.getValue();
    }

    static {
        float fM9424constructorimpl = Dp.m9424constructorimpl(40.0f);
        ClassificationLabelInset = fM9424constructorimpl;
        float fM9424constructorimpl2 = Dp.m9424constructorimpl(14.0f);
        ClassificationPagerIndicatorInset = fM9424constructorimpl2;
        ClassificationDockedBottomInset = Dp.m9424constructorimpl(fM9424constructorimpl - fM9424constructorimpl2);
    }
}
