package androidx.camera.compose;

import androidx.camera.core.SurfaceRequest;
import androidx.camera.viewfinder.compose.MutableCoordinateTransformer;
import androidx.camera.viewfinder.compose.ViewfinderInitScope;
import androidx.camera.viewfinder.compose.ViewfinderKt;
import androidx.camera.viewfinder.core.ImplementationMode;
import androidx.camera.viewfinder.core.TransformationInfo;
import androidx.camera.viewfinder.core.ViewfinderSurfaceRequest;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProduceStateScope;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.ContentScale;
import androidx.profileinstaller.ProfileVerifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: CameraXViewfinder.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aI\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rH\u0007¢\u0006\u0002\u0010\u000e\u001a\u001e\u0010\u000f\u001a\u00020\u0010*\u0004\u0018\u00010\u00112\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\u0012²\u0006\n\u0010\u0013\u001a\u00020\u0007X\u008a\u0084\u0002²\u0006\f\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u008a\u0084\u0002²\u0006\n\u0010\u0016\u001a\u00020\u0015X\u008a\u0084\u0002²\u0006\f\u0010\u0017\u001a\u0004\u0018\u00010\u0011X\u008a\u0084\u0002"}, d2 = {"CameraXViewfinder", "", "surfaceRequest", "Landroidx/camera/core/SurfaceRequest;", "modifier", "Landroidx/compose/ui/Modifier;", "implementationMode", "Landroidx/camera/viewfinder/core/ImplementationMode;", "coordinateTransformer", "Landroidx/camera/viewfinder/compose/MutableCoordinateTransformer;", "alignment", "Landroidx/compose/ui/Alignment;", "contentScale", "Landroidx/compose/ui/layout/ContentScale;", "(Landroidx/camera/core/SurfaceRequest;Landroidx/compose/ui/Modifier;Landroidx/camera/viewfinder/core/ImplementationMode;Landroidx/camera/viewfinder/compose/MutableCoordinateTransformer;Landroidx/compose/ui/Alignment;Landroidx/compose/ui/layout/ContentScale;Landroidx/compose/runtime/Composer;II)V", "canSupport", "", "Landroidx/camera/compose/SurfaceRequestScope;", "camera-compose", "currentImplementationMode", "viewfinderArgs", "Landroidx/camera/compose/ViewfinderArgs;", "currentArgs", "surfaceRequestScope"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CameraXViewfinderKt {
    static final Unit CameraXViewfinder$lambda$4(SurfaceRequest surfaceRequest, Modifier modifier, ImplementationMode implementationMode, MutableCoordinateTransformer mutableCoordinateTransformer, Alignment alignment, ContentScale contentScale, int i, int i2, Composer composer, int i3) {
        CameraXViewfinder(surfaceRequest, modifier, implementationMode, mutableCoordinateTransformer, alignment, contentScale, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0153  */
    /* JADX WARN: Code duplicated, block: B:103:0x015b  */
    /* JADX WARN: Code duplicated, block: B:106:0x017b  */
    /* JADX WARN: Code duplicated, block: B:107:0x0186  */
    /* JADX WARN: Code duplicated, block: B:109:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:111:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:114:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:115:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:117:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:119:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:122:0x0223  */
    /* JADX WARN: Code duplicated, block: B:124:0x022b  */
    /* JADX WARN: Code duplicated, block: B:129:0x0251  */
    /* JADX WARN: Code duplicated, block: B:133:0x025f  */
    /* JADX WARN: Code duplicated, block: B:135:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0043  */
    /* JADX WARN: Code duplicated, block: B:25:0x0047 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:27:0x004b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0059  */
    /* JADX WARN: Code duplicated, block: B:31:0x005c  */
    /* JADX WARN: Code duplicated, block: B:35:0x0063  */
    /* JADX WARN: Code duplicated, block: B:36:0x0066  */
    /* JADX WARN: Code duplicated, block: B:38:0x006a  */
    /* JADX WARN: Code duplicated, block: B:40:0x0072  */
    /* JADX WARN: Code duplicated, block: B:41:0x0075  */
    /* JADX WARN: Code duplicated, block: B:46:0x007f  */
    /* JADX WARN: Code duplicated, block: B:47:0x0082  */
    /* JADX WARN: Code duplicated, block: B:49:0x0086  */
    /* JADX WARN: Code duplicated, block: B:51:0x008e  */
    /* JADX WARN: Code duplicated, block: B:52:0x0091  */
    /* JADX WARN: Code duplicated, block: B:57:0x009d  */
    /* JADX WARN: Code duplicated, block: B:58:0x009f  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ed A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:88:0x010a  */
    /* JADX WARN: Code duplicated, block: B:90:0x010e  */
    /* JADX WARN: Code duplicated, block: B:92:0x0111  */
    /* JADX WARN: Code duplicated, block: B:94:0x011a  */
    /* JADX WARN: Code duplicated, block: B:95:0x0123  */
    /* JADX WARN: Code duplicated, block: B:98:0x012f  */
    public static final void CameraXViewfinder(final SurfaceRequest surfaceRequest, Modifier modifier, ImplementationMode implementationMode, MutableCoordinateTransformer mutableCoordinateTransformer, Alignment alignment, ContentScale contentScale, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        MutableCoordinateTransformer mutableCoordinateTransformer2;
        int i5;
        int i6;
        Alignment center;
        int i7;
        int i8;
        ContentScale contentScale2;
        int i9;
        Modifier.Companion companion;
        ImplementationMode implementationModeChooseCompatibleMode;
        MutableCoordinateTransformer mutableCoordinateTransformer3;
        ContentScale crop;
        Alignment alignment2;
        State stateRememberUpdatedState;
        boolean zChangedInstance;
        CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1 cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue;
        ViewfinderArgs viewfinderArgsCameraXViewfinder$lambda$2;
        State stateRememberUpdatedState2;
        boolean zChanged;
        CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1 cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue;
        final SurfaceRequestScope surfaceRequestScopeCameraXViewfinder$lambda$3$2;
        boolean zChanged2;
        Object objRememberedValue;
        boolean zChanged3;
        Object objRememberedValue2;
        final Modifier modifier3;
        final ImplementationMode implementationMode2;
        final MutableCoordinateTransformer mutableCoordinateTransformer4;
        final Alignment alignment3;
        final ContentScale contentScale3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        int i10;
        int iOrdinal;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1071821681);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(CameraXViewfinder)P(5,4,3,2)103@5214L40,106@5357L3092,106@5290L3159:CameraXViewfinder.kt#gnln6a");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(surfaceRequest) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i11 = i2 & 2;
        if (i11 == 0) {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                if ((i2 & 4) != 0) {
                    i10 = 128;
                } else {
                    if (implementationMode == null) {
                        iOrdinal = -1;
                    } else {
                        iOrdinal = implementationMode.ordinal();
                    }
                    if (composerStartRestartGroup.changed(iOrdinal)) {
                        i10 = 256;
                    } else {
                        i10 = 128;
                    }
                }
                i3 |= i10;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    mutableCoordinateTransformer2 = mutableCoordinateTransformer;
                    if (composerStartRestartGroup.changedInstance(mutableCoordinateTransformer2)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 16;
                if (i6 != 0) {
                    if ((i & 24576) == 0) {
                        center = alignment;
                        if (composerStartRestartGroup.changed(center)) {
                            i7 = 16384;
                        } else {
                            i7 = 8192;
                        }
                        i3 |= i7;
                    }
                    i8 = i2 & 32;
                    if (i8 != 0) {
                        if ((196608 & i) == 0) {
                            contentScale2 = contentScale;
                            if (composerStartRestartGroup.changed(contentScale2)) {
                                i9 = 131072;
                            } else {
                                i9 = 65536;
                            }
                            i3 |= i9;
                        }
                        if ((74899 & i3) != 74898 && composerStartRestartGroup.getSkipping()) {
                            composerStartRestartGroup.skipToGroupEnd();
                            implementationMode2 = implementationMode;
                            modifier3 = modifier2;
                            mutableCoordinateTransformer4 = mutableCoordinateTransformer2;
                            alignment3 = center;
                            contentScale3 = contentScale2;
                        } else {
                            composerStartRestartGroup.startDefaults();
                            if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                                if (i11 != 0) {
                                    companion = Modifier.INSTANCE;
                                } else {
                                    companion = modifier2;
                                }
                                if ((i2 & 4) != 0) {
                                    implementationModeChooseCompatibleMode = CameraImplementationModeCompat.INSTANCE.chooseCompatibleMode(surfaceRequest.getCamera().getCameraInfo());
                                    i3 &= -897;
                                } else {
                                    implementationModeChooseCompatibleMode = implementationMode;
                                }
                                if (i4 != 0) {
                                    mutableCoordinateTransformer2 = null;
                                }
                                if (i6 != 0) {
                                    center = Alignment.INSTANCE.getCenter();
                                }
                                if (i8 != 0) {
                                    crop = ContentScale.INSTANCE.getCrop();
                                    mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                                } else {
                                    mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                                    crop = contentScale2;
                                }
                            } else {
                                composerStartRestartGroup.skipToGroupEnd();
                                if ((i2 & 4) != 0) {
                                    i3 &= -897;
                                }
                                companion = modifier2;
                                mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                                crop = contentScale2;
                                implementationModeChooseCompatibleMode = implementationMode;
                            }
                            alignment2 = center;
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1071821681, i3, -1, "androidx.camera.compose.CameraXViewfinder (CameraXViewfinder.kt:102)");
                            }
                            stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(implementationModeChooseCompatibleMode, composerStartRestartGroup, (i3 >> 6) & 14);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 771537251, "CC(remember):CameraXViewfinder.kt#9igjgp");
                            zChangedInstance = composerStartRestartGroup.changedInstance(surfaceRequest) | composerStartRestartGroup.changed(stateRememberUpdatedState);
                            cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChangedInstance || cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(surfaceRequest, stateRememberUpdatedState, null);
                                composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            viewfinderArgsCameraXViewfinder$lambda$2 = CameraXViewfinder$lambda$2(SnapshotStateKt.produceState((Object) null, surfaceRequest, (Function2<? super ProduceStateScope<Object>, ? super Continuation<? super Unit>, ? extends Object>) cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue, composerStartRestartGroup, ((i3 << 3) & 112) | 6));
                            if (viewfinderArgsCameraXViewfinder$lambda$2 != null) {
                                composerStartRestartGroup.startReplaceGroup(-1848994216);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "*167@8512L26,169@8627L1664,169@8586L1705");
                                stateRememberUpdatedState2 = SnapshotStateKt.rememberUpdatedState(viewfinderArgsCameraXViewfinder$lambda$2, composerStartRestartGroup, 0);
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1344843576, "CC(remember):CameraXViewfinder.kt#9igjgp");
                                zChanged = composerStartRestartGroup.changed(stateRememberUpdatedState2);
                                cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                                if (!zChanged || cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                    cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(stateRememberUpdatedState2, null);
                                    composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                surfaceRequestScopeCameraXViewfinder$lambda$3$2 = CameraXViewfinder$lambda$3$2(SnapshotStateKt.produceState(null, (Function2) cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue, composerStartRestartGroup, 6));
                                if (surfaceRequestScopeCameraXViewfinder$lambda$3$2 != null) {
                                    composerStartRestartGroup.startReplaceGroup(1261255936);
                                    ComposerKt.sourceInformation(composerStartRestartGroup, "*200@10373L34,200@10349L58,208@10771L2895,201@10420L3246");
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 307554365, "CC(remember):CameraXViewfinder.kt#9igjgp");
                                    zChanged2 = composerStartRestartGroup.changed(surfaceRequestScopeCameraXViewfinder$lambda$3$2);
                                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                                    if (!zChanged2 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda0
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$0$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (DisposableEffectScope) obj);
                                            }
                                        };
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                    }
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    EffectsKt.DisposableEffect(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue, composerStartRestartGroup, 0);
                                    ViewfinderSurfaceRequest viewfinderSurfaceRequest = surfaceRequestScopeCameraXViewfinder$lambda$3$2.getViewfinderSurfaceRequest();
                                    TransformationInfo transformationInfo = viewfinderArgsCameraXViewfinder$lambda$2.getTransformationInfo();
                                    Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(companion, 0.0f, 1, null);
                                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 307569962, "CC(remember):CameraXViewfinder.kt#9igjgp");
                                    zChanged3 = composerStartRestartGroup.changed(surfaceRequestScopeCameraXViewfinder$lambda$3$2);
                                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                                    if (!zChanged3 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue2 = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda1
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$1$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (ViewfinderInitScope) obj);
                                            }
                                        };
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                    }
                                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                    ViewfinderKt.Viewfinder(viewfinderSurfaceRequest, modifierFillMaxSize$default, transformationInfo, mutableCoordinateTransformer3, alignment2, crop, (Function1) objRememberedValue2, composerStartRestartGroup, i3 & 523264, 0);
                                    composerStartRestartGroup.endReplaceGroup();
                                    Unit unit = Unit.INSTANCE;
                                } else {
                                    composerStartRestartGroup.startReplaceGroup(1261255935);
                                    composerStartRestartGroup.endReplaceGroup();
                                }
                                composerStartRestartGroup.endReplaceGroup();
                            } else {
                                composerStartRestartGroup.startReplaceGroup(-1848994217);
                                composerStartRestartGroup.endReplaceGroup();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            modifier3 = companion;
                            implementationMode2 = implementationModeChooseCompatibleMode;
                            mutableCoordinateTransformer4 = mutableCoordinateTransformer3;
                            alignment3 = alignment2;
                            contentScale3 = crop;
                        }
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return CameraXViewfinderKt.CameraXViewfinder$lambda$4(surfaceRequest, modifier3, implementationMode2, mutableCoordinateTransformer4, alignment3, contentScale3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    contentScale2 = contentScale;
                    if ((74899 & i3) != 74898) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i11 != 0) {
                                companion = Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if ((i2 & 4) != 0) {
                                implementationModeChooseCompatibleMode = CameraImplementationModeCompat.INSTANCE.chooseCompatibleMode(surfaceRequest.getCamera().getCameraInfo());
                                i3 &= -897;
                            } else {
                                implementationModeChooseCompatibleMode = implementationMode;
                            }
                            if (i4 != 0) {
                                mutableCoordinateTransformer2 = null;
                            }
                            if (i6 != 0) {
                                center = Alignment.INSTANCE.getCenter();
                            }
                            if (i8 != 0) {
                                crop = ContentScale.INSTANCE.getCrop();
                                mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                            } else {
                                mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                                crop = contentScale2;
                            }
                        } else {
                            if (i11 != 0) {
                                companion = Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if ((i2 & 4) != 0) {
                                implementationModeChooseCompatibleMode = CameraImplementationModeCompat.INSTANCE.chooseCompatibleMode(surfaceRequest.getCamera().getCameraInfo());
                                i3 &= -897;
                            } else {
                                implementationModeChooseCompatibleMode = implementationMode;
                            }
                            if (i4 != 0) {
                                mutableCoordinateTransformer2 = null;
                            }
                            if (i6 != 0) {
                                center = Alignment.INSTANCE.getCenter();
                            }
                            if (i8 != 0) {
                                crop = ContentScale.INSTANCE.getCrop();
                                mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                            } else {
                                mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                                crop = contentScale2;
                            }
                        }
                        alignment2 = center;
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1071821681, i3, -1, "androidx.camera.compose.CameraXViewfinder (CameraXViewfinder.kt:102)");
                        }
                        stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(implementationModeChooseCompatibleMode, composerStartRestartGroup, (i3 >> 6) & 14);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 771537251, "CC(remember):CameraXViewfinder.kt#9igjgp");
                        zChangedInstance = composerStartRestartGroup.changedInstance(surfaceRequest) | composerStartRestartGroup.changed(stateRememberUpdatedState);
                        cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChangedInstance) {
                            cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(surfaceRequest, stateRememberUpdatedState, null);
                            composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue);
                        } else {
                            cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(surfaceRequest, stateRememberUpdatedState, null);
                            composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        viewfinderArgsCameraXViewfinder$lambda$2 = CameraXViewfinder$lambda$2(SnapshotStateKt.produceState((Object) null, surfaceRequest, (Function2<? super ProduceStateScope<Object>, ? super Continuation<? super Unit>, ? extends Object>) cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue, composerStartRestartGroup, ((i3 << 3) & 112) | 6));
                        if (viewfinderArgsCameraXViewfinder$lambda$2 != null) {
                            composerStartRestartGroup.startReplaceGroup(-1848994216);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "*167@8512L26,169@8627L1664,169@8586L1705");
                            stateRememberUpdatedState2 = SnapshotStateKt.rememberUpdatedState(viewfinderArgsCameraXViewfinder$lambda$2, composerStartRestartGroup, 0);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1344843576, "CC(remember):CameraXViewfinder.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(stateRememberUpdatedState2);
                            cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(stateRememberUpdatedState2, null);
                                composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue);
                            } else {
                                cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(stateRememberUpdatedState2, null);
                                composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            surfaceRequestScopeCameraXViewfinder$lambda$3$2 = CameraXViewfinder$lambda$3$2(SnapshotStateKt.produceState(null, (Function2) cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue, composerStartRestartGroup, 6));
                            if (surfaceRequestScopeCameraXViewfinder$lambda$3$2 != null) {
                                composerStartRestartGroup.startReplaceGroup(1261255936);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "*200@10373L34,200@10349L58,208@10771L2895,201@10420L3246");
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 307554365, "CC(remember):CameraXViewfinder.kt#9igjgp");
                                zChanged2 = composerStartRestartGroup.changed(surfaceRequestScopeCameraXViewfinder$lambda$3$2);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (!zChanged2) {
                                    objRememberedValue = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$0$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (DisposableEffectScope) obj);
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                } else {
                                    objRememberedValue = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$0$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (DisposableEffectScope) obj);
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                EffectsKt.DisposableEffect(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue, composerStartRestartGroup, 0);
                                ViewfinderSurfaceRequest viewfinderSurfaceRequest2 = surfaceRequestScopeCameraXViewfinder$lambda$3$2.getViewfinderSurfaceRequest();
                                TransformationInfo transformationInfo2 = viewfinderArgsCameraXViewfinder$lambda$2.getTransformationInfo();
                                Modifier modifierFillMaxSize$default2 = SizeKt.fillMaxSize$default(companion, 0.0f, 1, null);
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 307569962, "CC(remember):CameraXViewfinder.kt#9igjgp");
                                zChanged3 = composerStartRestartGroup.changed(surfaceRequestScopeCameraXViewfinder$lambda$3$2);
                                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                                if (!zChanged3) {
                                    objRememberedValue2 = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$1$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (ViewfinderInitScope) obj);
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                } else {
                                    objRememberedValue2 = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$1$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (ViewfinderInitScope) obj);
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                ViewfinderKt.Viewfinder(viewfinderSurfaceRequest2, modifierFillMaxSize$default2, transformationInfo2, mutableCoordinateTransformer3, alignment2, crop, (Function1) objRememberedValue2, composerStartRestartGroup, i3 & 523264, 0);
                                composerStartRestartGroup.endReplaceGroup();
                                Unit unit2 = Unit.INSTANCE;
                            } else {
                                composerStartRestartGroup.startReplaceGroup(1261255935);
                                composerStartRestartGroup.endReplaceGroup();
                            }
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup.startReplaceGroup(-1848994217);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier3 = companion;
                        implementationMode2 = implementationModeChooseCompatibleMode;
                        mutableCoordinateTransformer4 = mutableCoordinateTransformer3;
                        alignment3 = alignment2;
                        contentScale3 = crop;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i11 != 0) {
                                companion = Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if ((i2 & 4) != 0) {
                                implementationModeChooseCompatibleMode = CameraImplementationModeCompat.INSTANCE.chooseCompatibleMode(surfaceRequest.getCamera().getCameraInfo());
                                i3 &= -897;
                            } else {
                                implementationModeChooseCompatibleMode = implementationMode;
                            }
                            if (i4 != 0) {
                                mutableCoordinateTransformer2 = null;
                            }
                            if (i6 != 0) {
                                center = Alignment.INSTANCE.getCenter();
                            }
                            if (i8 != 0) {
                                crop = ContentScale.INSTANCE.getCrop();
                                mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                            } else {
                                mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                                crop = contentScale2;
                            }
                        } else {
                            if (i11 != 0) {
                                companion = Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if ((i2 & 4) != 0) {
                                implementationModeChooseCompatibleMode = CameraImplementationModeCompat.INSTANCE.chooseCompatibleMode(surfaceRequest.getCamera().getCameraInfo());
                                i3 &= -897;
                            } else {
                                implementationModeChooseCompatibleMode = implementationMode;
                            }
                            if (i4 != 0) {
                                mutableCoordinateTransformer2 = null;
                            }
                            if (i6 != 0) {
                                center = Alignment.INSTANCE.getCenter();
                            }
                            if (i8 != 0) {
                                crop = ContentScale.INSTANCE.getCrop();
                                mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                            } else {
                                mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                                crop = contentScale2;
                            }
                        }
                        alignment2 = center;
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1071821681, i3, -1, "androidx.camera.compose.CameraXViewfinder (CameraXViewfinder.kt:102)");
                        }
                        stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(implementationModeChooseCompatibleMode, composerStartRestartGroup, (i3 >> 6) & 14);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 771537251, "CC(remember):CameraXViewfinder.kt#9igjgp");
                        zChangedInstance = composerStartRestartGroup.changedInstance(surfaceRequest) | composerStartRestartGroup.changed(stateRememberUpdatedState);
                        cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChangedInstance) {
                            cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(surfaceRequest, stateRememberUpdatedState, null);
                            composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue);
                        } else {
                            cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(surfaceRequest, stateRememberUpdatedState, null);
                            composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        viewfinderArgsCameraXViewfinder$lambda$2 = CameraXViewfinder$lambda$2(SnapshotStateKt.produceState((Object) null, surfaceRequest, (Function2<? super ProduceStateScope<Object>, ? super Continuation<? super Unit>, ? extends Object>) cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue, composerStartRestartGroup, ((i3 << 3) & 112) | 6));
                        if (viewfinderArgsCameraXViewfinder$lambda$2 != null) {
                            composerStartRestartGroup.startReplaceGroup(-1848994216);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "*167@8512L26,169@8627L1664,169@8586L1705");
                            stateRememberUpdatedState2 = SnapshotStateKt.rememberUpdatedState(viewfinderArgsCameraXViewfinder$lambda$2, composerStartRestartGroup, 0);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1344843576, "CC(remember):CameraXViewfinder.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(stateRememberUpdatedState2);
                            cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(stateRememberUpdatedState2, null);
                                composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue);
                            } else {
                                cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(stateRememberUpdatedState2, null);
                                composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            surfaceRequestScopeCameraXViewfinder$lambda$3$2 = CameraXViewfinder$lambda$3$2(SnapshotStateKt.produceState(null, (Function2) cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue, composerStartRestartGroup, 6));
                            if (surfaceRequestScopeCameraXViewfinder$lambda$3$2 != null) {
                                composerStartRestartGroup.startReplaceGroup(1261255936);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "*200@10373L34,200@10349L58,208@10771L2895,201@10420L3246");
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 307554365, "CC(remember):CameraXViewfinder.kt#9igjgp");
                                zChanged2 = composerStartRestartGroup.changed(surfaceRequestScopeCameraXViewfinder$lambda$3$2);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (!zChanged2) {
                                    objRememberedValue = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$0$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (DisposableEffectScope) obj);
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                } else {
                                    objRememberedValue = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$0$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (DisposableEffectScope) obj);
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                EffectsKt.DisposableEffect(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue, composerStartRestartGroup, 0);
                                ViewfinderSurfaceRequest viewfinderSurfaceRequest3 = surfaceRequestScopeCameraXViewfinder$lambda$3$2.getViewfinderSurfaceRequest();
                                TransformationInfo transformationInfo3 = viewfinderArgsCameraXViewfinder$lambda$2.getTransformationInfo();
                                Modifier modifierFillMaxSize$default3 = SizeKt.fillMaxSize$default(companion, 0.0f, 1, null);
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 307569962, "CC(remember):CameraXViewfinder.kt#9igjgp");
                                zChanged3 = composerStartRestartGroup.changed(surfaceRequestScopeCameraXViewfinder$lambda$3$2);
                                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                                if (!zChanged3) {
                                    objRememberedValue2 = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$1$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (ViewfinderInitScope) obj);
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                } else {
                                    objRememberedValue2 = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$1$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (ViewfinderInitScope) obj);
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                ViewfinderKt.Viewfinder(viewfinderSurfaceRequest3, modifierFillMaxSize$default3, transformationInfo3, mutableCoordinateTransformer3, alignment2, crop, (Function1) objRememberedValue2, composerStartRestartGroup, i3 & 523264, 0);
                                composerStartRestartGroup.endReplaceGroup();
                                Unit unit3 = Unit.INSTANCE;
                            } else {
                                composerStartRestartGroup.startReplaceGroup(1261255935);
                                composerStartRestartGroup.endReplaceGroup();
                            }
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup.startReplaceGroup(-1848994217);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier3 = companion;
                        implementationMode2 = implementationModeChooseCompatibleMode;
                        mutableCoordinateTransformer4 = mutableCoordinateTransformer3;
                        alignment3 = alignment2;
                        contentScale3 = crop;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CameraXViewfinderKt.CameraXViewfinder$lambda$4(surfaceRequest, modifier3, implementationMode2, mutableCoordinateTransformer4, alignment3, contentScale3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 24576;
                center = alignment;
                i8 = i2 & 32;
                if (i8 != 0) {
                    if ((196608 & i) == 0) {
                        contentScale2 = contentScale;
                        if (composerStartRestartGroup.changed(contentScale2)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i3 |= i9;
                    }
                    if ((74899 & i3) != 74898) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i11 != 0) {
                                companion = Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if ((i2 & 4) != 0) {
                                implementationModeChooseCompatibleMode = CameraImplementationModeCompat.INSTANCE.chooseCompatibleMode(surfaceRequest.getCamera().getCameraInfo());
                                i3 &= -897;
                            } else {
                                implementationModeChooseCompatibleMode = implementationMode;
                            }
                            if (i4 != 0) {
                                mutableCoordinateTransformer2 = null;
                            }
                            if (i6 != 0) {
                                center = Alignment.INSTANCE.getCenter();
                            }
                            if (i8 != 0) {
                                crop = ContentScale.INSTANCE.getCrop();
                                mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                            } else {
                                mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                                crop = contentScale2;
                            }
                        } else {
                            if (i11 != 0) {
                                companion = Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if ((i2 & 4) != 0) {
                                implementationModeChooseCompatibleMode = CameraImplementationModeCompat.INSTANCE.chooseCompatibleMode(surfaceRequest.getCamera().getCameraInfo());
                                i3 &= -897;
                            } else {
                                implementationModeChooseCompatibleMode = implementationMode;
                            }
                            if (i4 != 0) {
                                mutableCoordinateTransformer2 = null;
                            }
                            if (i6 != 0) {
                                center = Alignment.INSTANCE.getCenter();
                            }
                            if (i8 != 0) {
                                crop = ContentScale.INSTANCE.getCrop();
                                mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                            } else {
                                mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                                crop = contentScale2;
                            }
                        }
                        alignment2 = center;
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1071821681, i3, -1, "androidx.camera.compose.CameraXViewfinder (CameraXViewfinder.kt:102)");
                        }
                        stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(implementationModeChooseCompatibleMode, composerStartRestartGroup, (i3 >> 6) & 14);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 771537251, "CC(remember):CameraXViewfinder.kt#9igjgp");
                        zChangedInstance = composerStartRestartGroup.changedInstance(surfaceRequest) | composerStartRestartGroup.changed(stateRememberUpdatedState);
                        cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChangedInstance) {
                            cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(surfaceRequest, stateRememberUpdatedState, null);
                            composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue);
                        } else {
                            cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(surfaceRequest, stateRememberUpdatedState, null);
                            composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        viewfinderArgsCameraXViewfinder$lambda$2 = CameraXViewfinder$lambda$2(SnapshotStateKt.produceState((Object) null, surfaceRequest, (Function2<? super ProduceStateScope<Object>, ? super Continuation<? super Unit>, ? extends Object>) cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue, composerStartRestartGroup, ((i3 << 3) & 112) | 6));
                        if (viewfinderArgsCameraXViewfinder$lambda$2 != null) {
                            composerStartRestartGroup.startReplaceGroup(-1848994216);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "*167@8512L26,169@8627L1664,169@8586L1705");
                            stateRememberUpdatedState2 = SnapshotStateKt.rememberUpdatedState(viewfinderArgsCameraXViewfinder$lambda$2, composerStartRestartGroup, 0);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1344843576, "CC(remember):CameraXViewfinder.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(stateRememberUpdatedState2);
                            cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(stateRememberUpdatedState2, null);
                                composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue);
                            } else {
                                cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(stateRememberUpdatedState2, null);
                                composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            surfaceRequestScopeCameraXViewfinder$lambda$3$2 = CameraXViewfinder$lambda$3$2(SnapshotStateKt.produceState(null, (Function2) cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue, composerStartRestartGroup, 6));
                            if (surfaceRequestScopeCameraXViewfinder$lambda$3$2 != null) {
                                composerStartRestartGroup.startReplaceGroup(1261255936);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "*200@10373L34,200@10349L58,208@10771L2895,201@10420L3246");
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 307554365, "CC(remember):CameraXViewfinder.kt#9igjgp");
                                zChanged2 = composerStartRestartGroup.changed(surfaceRequestScopeCameraXViewfinder$lambda$3$2);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (!zChanged2) {
                                    objRememberedValue = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$0$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (DisposableEffectScope) obj);
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                } else {
                                    objRememberedValue = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$0$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (DisposableEffectScope) obj);
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                EffectsKt.DisposableEffect(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue, composerStartRestartGroup, 0);
                                ViewfinderSurfaceRequest viewfinderSurfaceRequest4 = surfaceRequestScopeCameraXViewfinder$lambda$3$2.getViewfinderSurfaceRequest();
                                TransformationInfo transformationInfo4 = viewfinderArgsCameraXViewfinder$lambda$2.getTransformationInfo();
                                Modifier modifierFillMaxSize$default4 = SizeKt.fillMaxSize$default(companion, 0.0f, 1, null);
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 307569962, "CC(remember):CameraXViewfinder.kt#9igjgp");
                                zChanged3 = composerStartRestartGroup.changed(surfaceRequestScopeCameraXViewfinder$lambda$3$2);
                                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                                if (!zChanged3) {
                                    objRememberedValue2 = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$1$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (ViewfinderInitScope) obj);
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                } else {
                                    objRememberedValue2 = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$1$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (ViewfinderInitScope) obj);
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                ViewfinderKt.Viewfinder(viewfinderSurfaceRequest4, modifierFillMaxSize$default4, transformationInfo4, mutableCoordinateTransformer3, alignment2, crop, (Function1) objRememberedValue2, composerStartRestartGroup, i3 & 523264, 0);
                                composerStartRestartGroup.endReplaceGroup();
                                Unit unit4 = Unit.INSTANCE;
                            } else {
                                composerStartRestartGroup.startReplaceGroup(1261255935);
                                composerStartRestartGroup.endReplaceGroup();
                            }
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup.startReplaceGroup(-1848994217);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier3 = companion;
                        implementationMode2 = implementationModeChooseCompatibleMode;
                        mutableCoordinateTransformer4 = mutableCoordinateTransformer3;
                        alignment3 = alignment2;
                        contentScale3 = crop;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i11 != 0) {
                                companion = Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if ((i2 & 4) != 0) {
                                implementationModeChooseCompatibleMode = CameraImplementationModeCompat.INSTANCE.chooseCompatibleMode(surfaceRequest.getCamera().getCameraInfo());
                                i3 &= -897;
                            } else {
                                implementationModeChooseCompatibleMode = implementationMode;
                            }
                            if (i4 != 0) {
                                mutableCoordinateTransformer2 = null;
                            }
                            if (i6 != 0) {
                                center = Alignment.INSTANCE.getCenter();
                            }
                            if (i8 != 0) {
                                crop = ContentScale.INSTANCE.getCrop();
                                mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                            } else {
                                mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                                crop = contentScale2;
                            }
                        } else {
                            if (i11 != 0) {
                                companion = Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if ((i2 & 4) != 0) {
                                implementationModeChooseCompatibleMode = CameraImplementationModeCompat.INSTANCE.chooseCompatibleMode(surfaceRequest.getCamera().getCameraInfo());
                                i3 &= -897;
                            } else {
                                implementationModeChooseCompatibleMode = implementationMode;
                            }
                            if (i4 != 0) {
                                mutableCoordinateTransformer2 = null;
                            }
                            if (i6 != 0) {
                                center = Alignment.INSTANCE.getCenter();
                            }
                            if (i8 != 0) {
                                crop = ContentScale.INSTANCE.getCrop();
                                mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                            } else {
                                mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                                crop = contentScale2;
                            }
                        }
                        alignment2 = center;
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1071821681, i3, -1, "androidx.camera.compose.CameraXViewfinder (CameraXViewfinder.kt:102)");
                        }
                        stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(implementationModeChooseCompatibleMode, composerStartRestartGroup, (i3 >> 6) & 14);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 771537251, "CC(remember):CameraXViewfinder.kt#9igjgp");
                        zChangedInstance = composerStartRestartGroup.changedInstance(surfaceRequest) | composerStartRestartGroup.changed(stateRememberUpdatedState);
                        cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChangedInstance) {
                            cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(surfaceRequest, stateRememberUpdatedState, null);
                            composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue);
                        } else {
                            cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(surfaceRequest, stateRememberUpdatedState, null);
                            composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        viewfinderArgsCameraXViewfinder$lambda$2 = CameraXViewfinder$lambda$2(SnapshotStateKt.produceState((Object) null, surfaceRequest, (Function2<? super ProduceStateScope<Object>, ? super Continuation<? super Unit>, ? extends Object>) cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue, composerStartRestartGroup, ((i3 << 3) & 112) | 6));
                        if (viewfinderArgsCameraXViewfinder$lambda$2 != null) {
                            composerStartRestartGroup.startReplaceGroup(-1848994216);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "*167@8512L26,169@8627L1664,169@8586L1705");
                            stateRememberUpdatedState2 = SnapshotStateKt.rememberUpdatedState(viewfinderArgsCameraXViewfinder$lambda$2, composerStartRestartGroup, 0);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1344843576, "CC(remember):CameraXViewfinder.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(stateRememberUpdatedState2);
                            cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(stateRememberUpdatedState2, null);
                                composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue);
                            } else {
                                cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(stateRememberUpdatedState2, null);
                                composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            surfaceRequestScopeCameraXViewfinder$lambda$3$2 = CameraXViewfinder$lambda$3$2(SnapshotStateKt.produceState(null, (Function2) cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue, composerStartRestartGroup, 6));
                            if (surfaceRequestScopeCameraXViewfinder$lambda$3$2 != null) {
                                composerStartRestartGroup.startReplaceGroup(1261255936);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "*200@10373L34,200@10349L58,208@10771L2895,201@10420L3246");
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 307554365, "CC(remember):CameraXViewfinder.kt#9igjgp");
                                zChanged2 = composerStartRestartGroup.changed(surfaceRequestScopeCameraXViewfinder$lambda$3$2);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (!zChanged2) {
                                    objRememberedValue = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$0$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (DisposableEffectScope) obj);
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                } else {
                                    objRememberedValue = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$0$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (DisposableEffectScope) obj);
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                EffectsKt.DisposableEffect(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue, composerStartRestartGroup, 0);
                                ViewfinderSurfaceRequest viewfinderSurfaceRequest5 = surfaceRequestScopeCameraXViewfinder$lambda$3$2.getViewfinderSurfaceRequest();
                                TransformationInfo transformationInfo5 = viewfinderArgsCameraXViewfinder$lambda$2.getTransformationInfo();
                                Modifier modifierFillMaxSize$default5 = SizeKt.fillMaxSize$default(companion, 0.0f, 1, null);
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 307569962, "CC(remember):CameraXViewfinder.kt#9igjgp");
                                zChanged3 = composerStartRestartGroup.changed(surfaceRequestScopeCameraXViewfinder$lambda$3$2);
                                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                                if (!zChanged3) {
                                    objRememberedValue2 = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$1$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (ViewfinderInitScope) obj);
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                } else {
                                    objRememberedValue2 = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$1$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (ViewfinderInitScope) obj);
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                ViewfinderKt.Viewfinder(viewfinderSurfaceRequest5, modifierFillMaxSize$default5, transformationInfo5, mutableCoordinateTransformer3, alignment2, crop, (Function1) objRememberedValue2, composerStartRestartGroup, i3 & 523264, 0);
                                composerStartRestartGroup.endReplaceGroup();
                                Unit unit5 = Unit.INSTANCE;
                            } else {
                                composerStartRestartGroup.startReplaceGroup(1261255935);
                                composerStartRestartGroup.endReplaceGroup();
                            }
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup.startReplaceGroup(-1848994217);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier3 = companion;
                        implementationMode2 = implementationModeChooseCompatibleMode;
                        mutableCoordinateTransformer4 = mutableCoordinateTransformer3;
                        alignment3 = alignment2;
                        contentScale3 = crop;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CameraXViewfinderKt.CameraXViewfinder$lambda$4(surfaceRequest, modifier3, implementationMode2, mutableCoordinateTransformer4, alignment3, contentScale3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                contentScale2 = contentScale;
                if ((74899 & i3) != 74898) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i11 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if ((i2 & 4) != 0) {
                            implementationModeChooseCompatibleMode = CameraImplementationModeCompat.INSTANCE.chooseCompatibleMode(surfaceRequest.getCamera().getCameraInfo());
                            i3 &= -897;
                        } else {
                            implementationModeChooseCompatibleMode = implementationMode;
                        }
                        if (i4 != 0) {
                            mutableCoordinateTransformer2 = null;
                        }
                        if (i6 != 0) {
                            center = Alignment.INSTANCE.getCenter();
                        }
                        if (i8 != 0) {
                            crop = ContentScale.INSTANCE.getCrop();
                            mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                        } else {
                            mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                            crop = contentScale2;
                        }
                    } else {
                        if (i11 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if ((i2 & 4) != 0) {
                            implementationModeChooseCompatibleMode = CameraImplementationModeCompat.INSTANCE.chooseCompatibleMode(surfaceRequest.getCamera().getCameraInfo());
                            i3 &= -897;
                        } else {
                            implementationModeChooseCompatibleMode = implementationMode;
                        }
                        if (i4 != 0) {
                            mutableCoordinateTransformer2 = null;
                        }
                        if (i6 != 0) {
                            center = Alignment.INSTANCE.getCenter();
                        }
                        if (i8 != 0) {
                            crop = ContentScale.INSTANCE.getCrop();
                            mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                        } else {
                            mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                            crop = contentScale2;
                        }
                    }
                    alignment2 = center;
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1071821681, i3, -1, "androidx.camera.compose.CameraXViewfinder (CameraXViewfinder.kt:102)");
                    }
                    stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(implementationModeChooseCompatibleMode, composerStartRestartGroup, (i3 >> 6) & 14);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 771537251, "CC(remember):CameraXViewfinder.kt#9igjgp");
                    zChangedInstance = composerStartRestartGroup.changedInstance(surfaceRequest) | composerStartRestartGroup.changed(stateRememberUpdatedState);
                    cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance) {
                        cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(surfaceRequest, stateRememberUpdatedState, null);
                        composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue);
                    } else {
                        cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(surfaceRequest, stateRememberUpdatedState, null);
                        composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    viewfinderArgsCameraXViewfinder$lambda$2 = CameraXViewfinder$lambda$2(SnapshotStateKt.produceState((Object) null, surfaceRequest, (Function2<? super ProduceStateScope<Object>, ? super Continuation<? super Unit>, ? extends Object>) cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue, composerStartRestartGroup, ((i3 << 3) & 112) | 6));
                    if (viewfinderArgsCameraXViewfinder$lambda$2 != null) {
                        composerStartRestartGroup.startReplaceGroup(-1848994216);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*167@8512L26,169@8627L1664,169@8586L1705");
                        stateRememberUpdatedState2 = SnapshotStateKt.rememberUpdatedState(viewfinderArgsCameraXViewfinder$lambda$2, composerStartRestartGroup, 0);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1344843576, "CC(remember):CameraXViewfinder.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(stateRememberUpdatedState2);
                        cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(stateRememberUpdatedState2, null);
                            composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue);
                        } else {
                            cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(stateRememberUpdatedState2, null);
                            composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        surfaceRequestScopeCameraXViewfinder$lambda$3$2 = CameraXViewfinder$lambda$3$2(SnapshotStateKt.produceState(null, (Function2) cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue, composerStartRestartGroup, 6));
                        if (surfaceRequestScopeCameraXViewfinder$lambda$3$2 != null) {
                            composerStartRestartGroup.startReplaceGroup(1261255936);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "*200@10373L34,200@10349L58,208@10771L2895,201@10420L3246");
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 307554365, "CC(remember):CameraXViewfinder.kt#9igjgp");
                            zChanged2 = composerStartRestartGroup.changed(surfaceRequestScopeCameraXViewfinder$lambda$3$2);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged2) {
                                objRememberedValue = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$0$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (DisposableEffectScope) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$0$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (DisposableEffectScope) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            EffectsKt.DisposableEffect(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue, composerStartRestartGroup, 0);
                            ViewfinderSurfaceRequest viewfinderSurfaceRequest6 = surfaceRequestScopeCameraXViewfinder$lambda$3$2.getViewfinderSurfaceRequest();
                            TransformationInfo transformationInfo6 = viewfinderArgsCameraXViewfinder$lambda$2.getTransformationInfo();
                            Modifier modifierFillMaxSize$default6 = SizeKt.fillMaxSize$default(companion, 0.0f, 1, null);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 307569962, "CC(remember):CameraXViewfinder.kt#9igjgp");
                            zChanged3 = composerStartRestartGroup.changed(surfaceRequestScopeCameraXViewfinder$lambda$3$2);
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged3) {
                                objRememberedValue2 = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$1$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (ViewfinderInitScope) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            } else {
                                objRememberedValue2 = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$1$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (ViewfinderInitScope) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ViewfinderKt.Viewfinder(viewfinderSurfaceRequest6, modifierFillMaxSize$default6, transformationInfo6, mutableCoordinateTransformer3, alignment2, crop, (Function1) objRememberedValue2, composerStartRestartGroup, i3 & 523264, 0);
                            composerStartRestartGroup.endReplaceGroup();
                            Unit unit6 = Unit.INSTANCE;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(1261255935);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-1848994217);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = companion;
                    implementationMode2 = implementationModeChooseCompatibleMode;
                    mutableCoordinateTransformer4 = mutableCoordinateTransformer3;
                    alignment3 = alignment2;
                    contentScale3 = crop;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i11 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if ((i2 & 4) != 0) {
                            implementationModeChooseCompatibleMode = CameraImplementationModeCompat.INSTANCE.chooseCompatibleMode(surfaceRequest.getCamera().getCameraInfo());
                            i3 &= -897;
                        } else {
                            implementationModeChooseCompatibleMode = implementationMode;
                        }
                        if (i4 != 0) {
                            mutableCoordinateTransformer2 = null;
                        }
                        if (i6 != 0) {
                            center = Alignment.INSTANCE.getCenter();
                        }
                        if (i8 != 0) {
                            crop = ContentScale.INSTANCE.getCrop();
                            mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                        } else {
                            mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                            crop = contentScale2;
                        }
                    } else {
                        if (i11 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if ((i2 & 4) != 0) {
                            implementationModeChooseCompatibleMode = CameraImplementationModeCompat.INSTANCE.chooseCompatibleMode(surfaceRequest.getCamera().getCameraInfo());
                            i3 &= -897;
                        } else {
                            implementationModeChooseCompatibleMode = implementationMode;
                        }
                        if (i4 != 0) {
                            mutableCoordinateTransformer2 = null;
                        }
                        if (i6 != 0) {
                            center = Alignment.INSTANCE.getCenter();
                        }
                        if (i8 != 0) {
                            crop = ContentScale.INSTANCE.getCrop();
                            mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                        } else {
                            mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                            crop = contentScale2;
                        }
                    }
                    alignment2 = center;
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1071821681, i3, -1, "androidx.camera.compose.CameraXViewfinder (CameraXViewfinder.kt:102)");
                    }
                    stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(implementationModeChooseCompatibleMode, composerStartRestartGroup, (i3 >> 6) & 14);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 771537251, "CC(remember):CameraXViewfinder.kt#9igjgp");
                    zChangedInstance = composerStartRestartGroup.changedInstance(surfaceRequest) | composerStartRestartGroup.changed(stateRememberUpdatedState);
                    cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance) {
                        cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(surfaceRequest, stateRememberUpdatedState, null);
                        composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue);
                    } else {
                        cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(surfaceRequest, stateRememberUpdatedState, null);
                        composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    viewfinderArgsCameraXViewfinder$lambda$2 = CameraXViewfinder$lambda$2(SnapshotStateKt.produceState((Object) null, surfaceRequest, (Function2<? super ProduceStateScope<Object>, ? super Continuation<? super Unit>, ? extends Object>) cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue, composerStartRestartGroup, ((i3 << 3) & 112) | 6));
                    if (viewfinderArgsCameraXViewfinder$lambda$2 != null) {
                        composerStartRestartGroup.startReplaceGroup(-1848994216);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*167@8512L26,169@8627L1664,169@8586L1705");
                        stateRememberUpdatedState2 = SnapshotStateKt.rememberUpdatedState(viewfinderArgsCameraXViewfinder$lambda$2, composerStartRestartGroup, 0);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1344843576, "CC(remember):CameraXViewfinder.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(stateRememberUpdatedState2);
                        cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(stateRememberUpdatedState2, null);
                            composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue);
                        } else {
                            cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(stateRememberUpdatedState2, null);
                            composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        surfaceRequestScopeCameraXViewfinder$lambda$3$2 = CameraXViewfinder$lambda$3$2(SnapshotStateKt.produceState(null, (Function2) cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue, composerStartRestartGroup, 6));
                        if (surfaceRequestScopeCameraXViewfinder$lambda$3$2 != null) {
                            composerStartRestartGroup.startReplaceGroup(1261255936);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "*200@10373L34,200@10349L58,208@10771L2895,201@10420L3246");
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 307554365, "CC(remember):CameraXViewfinder.kt#9igjgp");
                            zChanged2 = composerStartRestartGroup.changed(surfaceRequestScopeCameraXViewfinder$lambda$3$2);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged2) {
                                objRememberedValue = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$0$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (DisposableEffectScope) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$0$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (DisposableEffectScope) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            EffectsKt.DisposableEffect(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue, composerStartRestartGroup, 0);
                            ViewfinderSurfaceRequest viewfinderSurfaceRequest7 = surfaceRequestScopeCameraXViewfinder$lambda$3$2.getViewfinderSurfaceRequest();
                            TransformationInfo transformationInfo7 = viewfinderArgsCameraXViewfinder$lambda$2.getTransformationInfo();
                            Modifier modifierFillMaxSize$default7 = SizeKt.fillMaxSize$default(companion, 0.0f, 1, null);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 307569962, "CC(remember):CameraXViewfinder.kt#9igjgp");
                            zChanged3 = composerStartRestartGroup.changed(surfaceRequestScopeCameraXViewfinder$lambda$3$2);
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged3) {
                                objRememberedValue2 = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$1$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (ViewfinderInitScope) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            } else {
                                objRememberedValue2 = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$1$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (ViewfinderInitScope) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ViewfinderKt.Viewfinder(viewfinderSurfaceRequest7, modifierFillMaxSize$default7, transformationInfo7, mutableCoordinateTransformer3, alignment2, crop, (Function1) objRememberedValue2, composerStartRestartGroup, i3 & 523264, 0);
                            composerStartRestartGroup.endReplaceGroup();
                            Unit unit7 = Unit.INSTANCE;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(1261255935);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-1848994217);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = companion;
                    implementationMode2 = implementationModeChooseCompatibleMode;
                    mutableCoordinateTransformer4 = mutableCoordinateTransformer3;
                    alignment3 = alignment2;
                    contentScale3 = crop;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CameraXViewfinderKt.CameraXViewfinder$lambda$4(surfaceRequest, modifier3, implementationMode2, mutableCoordinateTransformer4, alignment3, contentScale3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            mutableCoordinateTransformer2 = mutableCoordinateTransformer;
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    center = alignment;
                    if (composerStartRestartGroup.changed(center)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 32;
                if (i8 != 0) {
                    if ((196608 & i) == 0) {
                        contentScale2 = contentScale;
                        if (composerStartRestartGroup.changed(contentScale2)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i3 |= i9;
                    }
                    if ((74899 & i3) != 74898) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i11 != 0) {
                                companion = Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if ((i2 & 4) != 0) {
                                implementationModeChooseCompatibleMode = CameraImplementationModeCompat.INSTANCE.chooseCompatibleMode(surfaceRequest.getCamera().getCameraInfo());
                                i3 &= -897;
                            } else {
                                implementationModeChooseCompatibleMode = implementationMode;
                            }
                            if (i4 != 0) {
                                mutableCoordinateTransformer2 = null;
                            }
                            if (i6 != 0) {
                                center = Alignment.INSTANCE.getCenter();
                            }
                            if (i8 != 0) {
                                crop = ContentScale.INSTANCE.getCrop();
                                mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                            } else {
                                mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                                crop = contentScale2;
                            }
                        } else {
                            if (i11 != 0) {
                                companion = Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if ((i2 & 4) != 0) {
                                implementationModeChooseCompatibleMode = CameraImplementationModeCompat.INSTANCE.chooseCompatibleMode(surfaceRequest.getCamera().getCameraInfo());
                                i3 &= -897;
                            } else {
                                implementationModeChooseCompatibleMode = implementationMode;
                            }
                            if (i4 != 0) {
                                mutableCoordinateTransformer2 = null;
                            }
                            if (i6 != 0) {
                                center = Alignment.INSTANCE.getCenter();
                            }
                            if (i8 != 0) {
                                crop = ContentScale.INSTANCE.getCrop();
                                mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                            } else {
                                mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                                crop = contentScale2;
                            }
                        }
                        alignment2 = center;
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1071821681, i3, -1, "androidx.camera.compose.CameraXViewfinder (CameraXViewfinder.kt:102)");
                        }
                        stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(implementationModeChooseCompatibleMode, composerStartRestartGroup, (i3 >> 6) & 14);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 771537251, "CC(remember):CameraXViewfinder.kt#9igjgp");
                        zChangedInstance = composerStartRestartGroup.changedInstance(surfaceRequest) | composerStartRestartGroup.changed(stateRememberUpdatedState);
                        cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChangedInstance) {
                            cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(surfaceRequest, stateRememberUpdatedState, null);
                            composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue);
                        } else {
                            cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(surfaceRequest, stateRememberUpdatedState, null);
                            composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        viewfinderArgsCameraXViewfinder$lambda$2 = CameraXViewfinder$lambda$2(SnapshotStateKt.produceState((Object) null, surfaceRequest, (Function2<? super ProduceStateScope<Object>, ? super Continuation<? super Unit>, ? extends Object>) cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue, composerStartRestartGroup, ((i3 << 3) & 112) | 6));
                        if (viewfinderArgsCameraXViewfinder$lambda$2 != null) {
                            composerStartRestartGroup.startReplaceGroup(-1848994216);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "*167@8512L26,169@8627L1664,169@8586L1705");
                            stateRememberUpdatedState2 = SnapshotStateKt.rememberUpdatedState(viewfinderArgsCameraXViewfinder$lambda$2, composerStartRestartGroup, 0);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1344843576, "CC(remember):CameraXViewfinder.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(stateRememberUpdatedState2);
                            cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(stateRememberUpdatedState2, null);
                                composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue);
                            } else {
                                cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(stateRememberUpdatedState2, null);
                                composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            surfaceRequestScopeCameraXViewfinder$lambda$3$2 = CameraXViewfinder$lambda$3$2(SnapshotStateKt.produceState(null, (Function2) cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue, composerStartRestartGroup, 6));
                            if (surfaceRequestScopeCameraXViewfinder$lambda$3$2 != null) {
                                composerStartRestartGroup.startReplaceGroup(1261255936);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "*200@10373L34,200@10349L58,208@10771L2895,201@10420L3246");
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 307554365, "CC(remember):CameraXViewfinder.kt#9igjgp");
                                zChanged2 = composerStartRestartGroup.changed(surfaceRequestScopeCameraXViewfinder$lambda$3$2);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (!zChanged2) {
                                    objRememberedValue = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$0$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (DisposableEffectScope) obj);
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                } else {
                                    objRememberedValue = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$0$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (DisposableEffectScope) obj);
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                EffectsKt.DisposableEffect(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue, composerStartRestartGroup, 0);
                                ViewfinderSurfaceRequest viewfinderSurfaceRequest8 = surfaceRequestScopeCameraXViewfinder$lambda$3$2.getViewfinderSurfaceRequest();
                                TransformationInfo transformationInfo8 = viewfinderArgsCameraXViewfinder$lambda$2.getTransformationInfo();
                                Modifier modifierFillMaxSize$default8 = SizeKt.fillMaxSize$default(companion, 0.0f, 1, null);
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 307569962, "CC(remember):CameraXViewfinder.kt#9igjgp");
                                zChanged3 = composerStartRestartGroup.changed(surfaceRequestScopeCameraXViewfinder$lambda$3$2);
                                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                                if (!zChanged3) {
                                    objRememberedValue2 = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$1$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (ViewfinderInitScope) obj);
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                } else {
                                    objRememberedValue2 = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$1$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (ViewfinderInitScope) obj);
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                ViewfinderKt.Viewfinder(viewfinderSurfaceRequest8, modifierFillMaxSize$default8, transformationInfo8, mutableCoordinateTransformer3, alignment2, crop, (Function1) objRememberedValue2, composerStartRestartGroup, i3 & 523264, 0);
                                composerStartRestartGroup.endReplaceGroup();
                                Unit unit8 = Unit.INSTANCE;
                            } else {
                                composerStartRestartGroup.startReplaceGroup(1261255935);
                                composerStartRestartGroup.endReplaceGroup();
                            }
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup.startReplaceGroup(-1848994217);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier3 = companion;
                        implementationMode2 = implementationModeChooseCompatibleMode;
                        mutableCoordinateTransformer4 = mutableCoordinateTransformer3;
                        alignment3 = alignment2;
                        contentScale3 = crop;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i11 != 0) {
                                companion = Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if ((i2 & 4) != 0) {
                                implementationModeChooseCompatibleMode = CameraImplementationModeCompat.INSTANCE.chooseCompatibleMode(surfaceRequest.getCamera().getCameraInfo());
                                i3 &= -897;
                            } else {
                                implementationModeChooseCompatibleMode = implementationMode;
                            }
                            if (i4 != 0) {
                                mutableCoordinateTransformer2 = null;
                            }
                            if (i6 != 0) {
                                center = Alignment.INSTANCE.getCenter();
                            }
                            if (i8 != 0) {
                                crop = ContentScale.INSTANCE.getCrop();
                                mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                            } else {
                                mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                                crop = contentScale2;
                            }
                        } else {
                            if (i11 != 0) {
                                companion = Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if ((i2 & 4) != 0) {
                                implementationModeChooseCompatibleMode = CameraImplementationModeCompat.INSTANCE.chooseCompatibleMode(surfaceRequest.getCamera().getCameraInfo());
                                i3 &= -897;
                            } else {
                                implementationModeChooseCompatibleMode = implementationMode;
                            }
                            if (i4 != 0) {
                                mutableCoordinateTransformer2 = null;
                            }
                            if (i6 != 0) {
                                center = Alignment.INSTANCE.getCenter();
                            }
                            if (i8 != 0) {
                                crop = ContentScale.INSTANCE.getCrop();
                                mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                            } else {
                                mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                                crop = contentScale2;
                            }
                        }
                        alignment2 = center;
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1071821681, i3, -1, "androidx.camera.compose.CameraXViewfinder (CameraXViewfinder.kt:102)");
                        }
                        stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(implementationModeChooseCompatibleMode, composerStartRestartGroup, (i3 >> 6) & 14);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 771537251, "CC(remember):CameraXViewfinder.kt#9igjgp");
                        zChangedInstance = composerStartRestartGroup.changedInstance(surfaceRequest) | composerStartRestartGroup.changed(stateRememberUpdatedState);
                        cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChangedInstance) {
                            cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(surfaceRequest, stateRememberUpdatedState, null);
                            composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue);
                        } else {
                            cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(surfaceRequest, stateRememberUpdatedState, null);
                            composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        viewfinderArgsCameraXViewfinder$lambda$2 = CameraXViewfinder$lambda$2(SnapshotStateKt.produceState((Object) null, surfaceRequest, (Function2<? super ProduceStateScope<Object>, ? super Continuation<? super Unit>, ? extends Object>) cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue, composerStartRestartGroup, ((i3 << 3) & 112) | 6));
                        if (viewfinderArgsCameraXViewfinder$lambda$2 != null) {
                            composerStartRestartGroup.startReplaceGroup(-1848994216);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "*167@8512L26,169@8627L1664,169@8586L1705");
                            stateRememberUpdatedState2 = SnapshotStateKt.rememberUpdatedState(viewfinderArgsCameraXViewfinder$lambda$2, composerStartRestartGroup, 0);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1344843576, "CC(remember):CameraXViewfinder.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(stateRememberUpdatedState2);
                            cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(stateRememberUpdatedState2, null);
                                composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue);
                            } else {
                                cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(stateRememberUpdatedState2, null);
                                composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            surfaceRequestScopeCameraXViewfinder$lambda$3$2 = CameraXViewfinder$lambda$3$2(SnapshotStateKt.produceState(null, (Function2) cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue, composerStartRestartGroup, 6));
                            if (surfaceRequestScopeCameraXViewfinder$lambda$3$2 != null) {
                                composerStartRestartGroup.startReplaceGroup(1261255936);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "*200@10373L34,200@10349L58,208@10771L2895,201@10420L3246");
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 307554365, "CC(remember):CameraXViewfinder.kt#9igjgp");
                                zChanged2 = composerStartRestartGroup.changed(surfaceRequestScopeCameraXViewfinder$lambda$3$2);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (!zChanged2) {
                                    objRememberedValue = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$0$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (DisposableEffectScope) obj);
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                } else {
                                    objRememberedValue = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$0$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (DisposableEffectScope) obj);
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                EffectsKt.DisposableEffect(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue, composerStartRestartGroup, 0);
                                ViewfinderSurfaceRequest viewfinderSurfaceRequest9 = surfaceRequestScopeCameraXViewfinder$lambda$3$2.getViewfinderSurfaceRequest();
                                TransformationInfo transformationInfo9 = viewfinderArgsCameraXViewfinder$lambda$2.getTransformationInfo();
                                Modifier modifierFillMaxSize$default9 = SizeKt.fillMaxSize$default(companion, 0.0f, 1, null);
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 307569962, "CC(remember):CameraXViewfinder.kt#9igjgp");
                                zChanged3 = composerStartRestartGroup.changed(surfaceRequestScopeCameraXViewfinder$lambda$3$2);
                                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                                if (!zChanged3) {
                                    objRememberedValue2 = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$1$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (ViewfinderInitScope) obj);
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                } else {
                                    objRememberedValue2 = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$1$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (ViewfinderInitScope) obj);
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                ViewfinderKt.Viewfinder(viewfinderSurfaceRequest9, modifierFillMaxSize$default9, transformationInfo9, mutableCoordinateTransformer3, alignment2, crop, (Function1) objRememberedValue2, composerStartRestartGroup, i3 & 523264, 0);
                                composerStartRestartGroup.endReplaceGroup();
                                Unit unit9 = Unit.INSTANCE;
                            } else {
                                composerStartRestartGroup.startReplaceGroup(1261255935);
                                composerStartRestartGroup.endReplaceGroup();
                            }
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup.startReplaceGroup(-1848994217);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier3 = companion;
                        implementationMode2 = implementationModeChooseCompatibleMode;
                        mutableCoordinateTransformer4 = mutableCoordinateTransformer3;
                        alignment3 = alignment2;
                        contentScale3 = crop;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CameraXViewfinderKt.CameraXViewfinder$lambda$4(surfaceRequest, modifier3, implementationMode2, mutableCoordinateTransformer4, alignment3, contentScale3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                contentScale2 = contentScale;
                if ((74899 & i3) != 74898) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i11 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if ((i2 & 4) != 0) {
                            implementationModeChooseCompatibleMode = CameraImplementationModeCompat.INSTANCE.chooseCompatibleMode(surfaceRequest.getCamera().getCameraInfo());
                            i3 &= -897;
                        } else {
                            implementationModeChooseCompatibleMode = implementationMode;
                        }
                        if (i4 != 0) {
                            mutableCoordinateTransformer2 = null;
                        }
                        if (i6 != 0) {
                            center = Alignment.INSTANCE.getCenter();
                        }
                        if (i8 != 0) {
                            crop = ContentScale.INSTANCE.getCrop();
                            mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                        } else {
                            mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                            crop = contentScale2;
                        }
                    } else {
                        if (i11 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if ((i2 & 4) != 0) {
                            implementationModeChooseCompatibleMode = CameraImplementationModeCompat.INSTANCE.chooseCompatibleMode(surfaceRequest.getCamera().getCameraInfo());
                            i3 &= -897;
                        } else {
                            implementationModeChooseCompatibleMode = implementationMode;
                        }
                        if (i4 != 0) {
                            mutableCoordinateTransformer2 = null;
                        }
                        if (i6 != 0) {
                            center = Alignment.INSTANCE.getCenter();
                        }
                        if (i8 != 0) {
                            crop = ContentScale.INSTANCE.getCrop();
                            mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                        } else {
                            mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                            crop = contentScale2;
                        }
                    }
                    alignment2 = center;
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1071821681, i3, -1, "androidx.camera.compose.CameraXViewfinder (CameraXViewfinder.kt:102)");
                    }
                    stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(implementationModeChooseCompatibleMode, composerStartRestartGroup, (i3 >> 6) & 14);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 771537251, "CC(remember):CameraXViewfinder.kt#9igjgp");
                    zChangedInstance = composerStartRestartGroup.changedInstance(surfaceRequest) | composerStartRestartGroup.changed(stateRememberUpdatedState);
                    cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance) {
                        cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(surfaceRequest, stateRememberUpdatedState, null);
                        composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue);
                    } else {
                        cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(surfaceRequest, stateRememberUpdatedState, null);
                        composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    viewfinderArgsCameraXViewfinder$lambda$2 = CameraXViewfinder$lambda$2(SnapshotStateKt.produceState((Object) null, surfaceRequest, (Function2<? super ProduceStateScope<Object>, ? super Continuation<? super Unit>, ? extends Object>) cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue, composerStartRestartGroup, ((i3 << 3) & 112) | 6));
                    if (viewfinderArgsCameraXViewfinder$lambda$2 != null) {
                        composerStartRestartGroup.startReplaceGroup(-1848994216);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*167@8512L26,169@8627L1664,169@8586L1705");
                        stateRememberUpdatedState2 = SnapshotStateKt.rememberUpdatedState(viewfinderArgsCameraXViewfinder$lambda$2, composerStartRestartGroup, 0);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1344843576, "CC(remember):CameraXViewfinder.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(stateRememberUpdatedState2);
                        cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(stateRememberUpdatedState2, null);
                            composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue);
                        } else {
                            cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(stateRememberUpdatedState2, null);
                            composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        surfaceRequestScopeCameraXViewfinder$lambda$3$2 = CameraXViewfinder$lambda$3$2(SnapshotStateKt.produceState(null, (Function2) cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue, composerStartRestartGroup, 6));
                        if (surfaceRequestScopeCameraXViewfinder$lambda$3$2 != null) {
                            composerStartRestartGroup.startReplaceGroup(1261255936);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "*200@10373L34,200@10349L58,208@10771L2895,201@10420L3246");
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 307554365, "CC(remember):CameraXViewfinder.kt#9igjgp");
                            zChanged2 = composerStartRestartGroup.changed(surfaceRequestScopeCameraXViewfinder$lambda$3$2);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged2) {
                                objRememberedValue = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$0$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (DisposableEffectScope) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$0$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (DisposableEffectScope) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            EffectsKt.DisposableEffect(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue, composerStartRestartGroup, 0);
                            ViewfinderSurfaceRequest viewfinderSurfaceRequest10 = surfaceRequestScopeCameraXViewfinder$lambda$3$2.getViewfinderSurfaceRequest();
                            TransformationInfo transformationInfo10 = viewfinderArgsCameraXViewfinder$lambda$2.getTransformationInfo();
                            Modifier modifierFillMaxSize$default10 = SizeKt.fillMaxSize$default(companion, 0.0f, 1, null);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 307569962, "CC(remember):CameraXViewfinder.kt#9igjgp");
                            zChanged3 = composerStartRestartGroup.changed(surfaceRequestScopeCameraXViewfinder$lambda$3$2);
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged3) {
                                objRememberedValue2 = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$1$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (ViewfinderInitScope) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            } else {
                                objRememberedValue2 = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$1$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (ViewfinderInitScope) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ViewfinderKt.Viewfinder(viewfinderSurfaceRequest10, modifierFillMaxSize$default10, transformationInfo10, mutableCoordinateTransformer3, alignment2, crop, (Function1) objRememberedValue2, composerStartRestartGroup, i3 & 523264, 0);
                            composerStartRestartGroup.endReplaceGroup();
                            Unit unit10 = Unit.INSTANCE;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(1261255935);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-1848994217);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = companion;
                    implementationMode2 = implementationModeChooseCompatibleMode;
                    mutableCoordinateTransformer4 = mutableCoordinateTransformer3;
                    alignment3 = alignment2;
                    contentScale3 = crop;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i11 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if ((i2 & 4) != 0) {
                            implementationModeChooseCompatibleMode = CameraImplementationModeCompat.INSTANCE.chooseCompatibleMode(surfaceRequest.getCamera().getCameraInfo());
                            i3 &= -897;
                        } else {
                            implementationModeChooseCompatibleMode = implementationMode;
                        }
                        if (i4 != 0) {
                            mutableCoordinateTransformer2 = null;
                        }
                        if (i6 != 0) {
                            center = Alignment.INSTANCE.getCenter();
                        }
                        if (i8 != 0) {
                            crop = ContentScale.INSTANCE.getCrop();
                            mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                        } else {
                            mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                            crop = contentScale2;
                        }
                    } else {
                        if (i11 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if ((i2 & 4) != 0) {
                            implementationModeChooseCompatibleMode = CameraImplementationModeCompat.INSTANCE.chooseCompatibleMode(surfaceRequest.getCamera().getCameraInfo());
                            i3 &= -897;
                        } else {
                            implementationModeChooseCompatibleMode = implementationMode;
                        }
                        if (i4 != 0) {
                            mutableCoordinateTransformer2 = null;
                        }
                        if (i6 != 0) {
                            center = Alignment.INSTANCE.getCenter();
                        }
                        if (i8 != 0) {
                            crop = ContentScale.INSTANCE.getCrop();
                            mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                        } else {
                            mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                            crop = contentScale2;
                        }
                    }
                    alignment2 = center;
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1071821681, i3, -1, "androidx.camera.compose.CameraXViewfinder (CameraXViewfinder.kt:102)");
                    }
                    stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(implementationModeChooseCompatibleMode, composerStartRestartGroup, (i3 >> 6) & 14);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 771537251, "CC(remember):CameraXViewfinder.kt#9igjgp");
                    zChangedInstance = composerStartRestartGroup.changedInstance(surfaceRequest) | composerStartRestartGroup.changed(stateRememberUpdatedState);
                    cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance) {
                        cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(surfaceRequest, stateRememberUpdatedState, null);
                        composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue);
                    } else {
                        cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(surfaceRequest, stateRememberUpdatedState, null);
                        composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    viewfinderArgsCameraXViewfinder$lambda$2 = CameraXViewfinder$lambda$2(SnapshotStateKt.produceState((Object) null, surfaceRequest, (Function2<? super ProduceStateScope<Object>, ? super Continuation<? super Unit>, ? extends Object>) cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue, composerStartRestartGroup, ((i3 << 3) & 112) | 6));
                    if (viewfinderArgsCameraXViewfinder$lambda$2 != null) {
                        composerStartRestartGroup.startReplaceGroup(-1848994216);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*167@8512L26,169@8627L1664,169@8586L1705");
                        stateRememberUpdatedState2 = SnapshotStateKt.rememberUpdatedState(viewfinderArgsCameraXViewfinder$lambda$2, composerStartRestartGroup, 0);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1344843576, "CC(remember):CameraXViewfinder.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(stateRememberUpdatedState2);
                        cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(stateRememberUpdatedState2, null);
                            composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue);
                        } else {
                            cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(stateRememberUpdatedState2, null);
                            composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        surfaceRequestScopeCameraXViewfinder$lambda$3$2 = CameraXViewfinder$lambda$3$2(SnapshotStateKt.produceState(null, (Function2) cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue, composerStartRestartGroup, 6));
                        if (surfaceRequestScopeCameraXViewfinder$lambda$3$2 != null) {
                            composerStartRestartGroup.startReplaceGroup(1261255936);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "*200@10373L34,200@10349L58,208@10771L2895,201@10420L3246");
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 307554365, "CC(remember):CameraXViewfinder.kt#9igjgp");
                            zChanged2 = composerStartRestartGroup.changed(surfaceRequestScopeCameraXViewfinder$lambda$3$2);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged2) {
                                objRememberedValue = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$0$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (DisposableEffectScope) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$0$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (DisposableEffectScope) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            EffectsKt.DisposableEffect(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue, composerStartRestartGroup, 0);
                            ViewfinderSurfaceRequest viewfinderSurfaceRequest11 = surfaceRequestScopeCameraXViewfinder$lambda$3$2.getViewfinderSurfaceRequest();
                            TransformationInfo transformationInfo11 = viewfinderArgsCameraXViewfinder$lambda$2.getTransformationInfo();
                            Modifier modifierFillMaxSize$default11 = SizeKt.fillMaxSize$default(companion, 0.0f, 1, null);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 307569962, "CC(remember):CameraXViewfinder.kt#9igjgp");
                            zChanged3 = composerStartRestartGroup.changed(surfaceRequestScopeCameraXViewfinder$lambda$3$2);
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged3) {
                                objRememberedValue2 = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$1$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (ViewfinderInitScope) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            } else {
                                objRememberedValue2 = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$1$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (ViewfinderInitScope) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ViewfinderKt.Viewfinder(viewfinderSurfaceRequest11, modifierFillMaxSize$default11, transformationInfo11, mutableCoordinateTransformer3, alignment2, crop, (Function1) objRememberedValue2, composerStartRestartGroup, i3 & 523264, 0);
                            composerStartRestartGroup.endReplaceGroup();
                            Unit unit11 = Unit.INSTANCE;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(1261255935);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-1848994217);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = companion;
                    implementationMode2 = implementationModeChooseCompatibleMode;
                    mutableCoordinateTransformer4 = mutableCoordinateTransformer3;
                    alignment3 = alignment2;
                    contentScale3 = crop;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CameraXViewfinderKt.CameraXViewfinder$lambda$4(surfaceRequest, modifier3, implementationMode2, mutableCoordinateTransformer4, alignment3, contentScale3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            center = alignment;
            i8 = i2 & 32;
            if (i8 != 0) {
                if ((196608 & i) == 0) {
                    contentScale2 = contentScale;
                    if (composerStartRestartGroup.changed(contentScale2)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i3 |= i9;
                }
                if ((74899 & i3) != 74898) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i11 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if ((i2 & 4) != 0) {
                            implementationModeChooseCompatibleMode = CameraImplementationModeCompat.INSTANCE.chooseCompatibleMode(surfaceRequest.getCamera().getCameraInfo());
                            i3 &= -897;
                        } else {
                            implementationModeChooseCompatibleMode = implementationMode;
                        }
                        if (i4 != 0) {
                            mutableCoordinateTransformer2 = null;
                        }
                        if (i6 != 0) {
                            center = Alignment.INSTANCE.getCenter();
                        }
                        if (i8 != 0) {
                            crop = ContentScale.INSTANCE.getCrop();
                            mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                        } else {
                            mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                            crop = contentScale2;
                        }
                    } else {
                        if (i11 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if ((i2 & 4) != 0) {
                            implementationModeChooseCompatibleMode = CameraImplementationModeCompat.INSTANCE.chooseCompatibleMode(surfaceRequest.getCamera().getCameraInfo());
                            i3 &= -897;
                        } else {
                            implementationModeChooseCompatibleMode = implementationMode;
                        }
                        if (i4 != 0) {
                            mutableCoordinateTransformer2 = null;
                        }
                        if (i6 != 0) {
                            center = Alignment.INSTANCE.getCenter();
                        }
                        if (i8 != 0) {
                            crop = ContentScale.INSTANCE.getCrop();
                            mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                        } else {
                            mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                            crop = contentScale2;
                        }
                    }
                    alignment2 = center;
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1071821681, i3, -1, "androidx.camera.compose.CameraXViewfinder (CameraXViewfinder.kt:102)");
                    }
                    stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(implementationModeChooseCompatibleMode, composerStartRestartGroup, (i3 >> 6) & 14);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 771537251, "CC(remember):CameraXViewfinder.kt#9igjgp");
                    zChangedInstance = composerStartRestartGroup.changedInstance(surfaceRequest) | composerStartRestartGroup.changed(stateRememberUpdatedState);
                    cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance) {
                        cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(surfaceRequest, stateRememberUpdatedState, null);
                        composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue);
                    } else {
                        cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(surfaceRequest, stateRememberUpdatedState, null);
                        composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    viewfinderArgsCameraXViewfinder$lambda$2 = CameraXViewfinder$lambda$2(SnapshotStateKt.produceState((Object) null, surfaceRequest, (Function2<? super ProduceStateScope<Object>, ? super Continuation<? super Unit>, ? extends Object>) cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue, composerStartRestartGroup, ((i3 << 3) & 112) | 6));
                    if (viewfinderArgsCameraXViewfinder$lambda$2 != null) {
                        composerStartRestartGroup.startReplaceGroup(-1848994216);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*167@8512L26,169@8627L1664,169@8586L1705");
                        stateRememberUpdatedState2 = SnapshotStateKt.rememberUpdatedState(viewfinderArgsCameraXViewfinder$lambda$2, composerStartRestartGroup, 0);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1344843576, "CC(remember):CameraXViewfinder.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(stateRememberUpdatedState2);
                        cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(stateRememberUpdatedState2, null);
                            composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue);
                        } else {
                            cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(stateRememberUpdatedState2, null);
                            composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        surfaceRequestScopeCameraXViewfinder$lambda$3$2 = CameraXViewfinder$lambda$3$2(SnapshotStateKt.produceState(null, (Function2) cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue, composerStartRestartGroup, 6));
                        if (surfaceRequestScopeCameraXViewfinder$lambda$3$2 != null) {
                            composerStartRestartGroup.startReplaceGroup(1261255936);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "*200@10373L34,200@10349L58,208@10771L2895,201@10420L3246");
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 307554365, "CC(remember):CameraXViewfinder.kt#9igjgp");
                            zChanged2 = composerStartRestartGroup.changed(surfaceRequestScopeCameraXViewfinder$lambda$3$2);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged2) {
                                objRememberedValue = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$0$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (DisposableEffectScope) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$0$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (DisposableEffectScope) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            EffectsKt.DisposableEffect(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue, composerStartRestartGroup, 0);
                            ViewfinderSurfaceRequest viewfinderSurfaceRequest12 = surfaceRequestScopeCameraXViewfinder$lambda$3$2.getViewfinderSurfaceRequest();
                            TransformationInfo transformationInfo12 = viewfinderArgsCameraXViewfinder$lambda$2.getTransformationInfo();
                            Modifier modifierFillMaxSize$default12 = SizeKt.fillMaxSize$default(companion, 0.0f, 1, null);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 307569962, "CC(remember):CameraXViewfinder.kt#9igjgp");
                            zChanged3 = composerStartRestartGroup.changed(surfaceRequestScopeCameraXViewfinder$lambda$3$2);
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged3) {
                                objRememberedValue2 = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$1$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (ViewfinderInitScope) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            } else {
                                objRememberedValue2 = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$1$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (ViewfinderInitScope) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ViewfinderKt.Viewfinder(viewfinderSurfaceRequest12, modifierFillMaxSize$default12, transformationInfo12, mutableCoordinateTransformer3, alignment2, crop, (Function1) objRememberedValue2, composerStartRestartGroup, i3 & 523264, 0);
                            composerStartRestartGroup.endReplaceGroup();
                            Unit unit12 = Unit.INSTANCE;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(1261255935);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-1848994217);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = companion;
                    implementationMode2 = implementationModeChooseCompatibleMode;
                    mutableCoordinateTransformer4 = mutableCoordinateTransformer3;
                    alignment3 = alignment2;
                    contentScale3 = crop;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i11 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if ((i2 & 4) != 0) {
                            implementationModeChooseCompatibleMode = CameraImplementationModeCompat.INSTANCE.chooseCompatibleMode(surfaceRequest.getCamera().getCameraInfo());
                            i3 &= -897;
                        } else {
                            implementationModeChooseCompatibleMode = implementationMode;
                        }
                        if (i4 != 0) {
                            mutableCoordinateTransformer2 = null;
                        }
                        if (i6 != 0) {
                            center = Alignment.INSTANCE.getCenter();
                        }
                        if (i8 != 0) {
                            crop = ContentScale.INSTANCE.getCrop();
                            mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                        } else {
                            mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                            crop = contentScale2;
                        }
                    } else {
                        if (i11 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if ((i2 & 4) != 0) {
                            implementationModeChooseCompatibleMode = CameraImplementationModeCompat.INSTANCE.chooseCompatibleMode(surfaceRequest.getCamera().getCameraInfo());
                            i3 &= -897;
                        } else {
                            implementationModeChooseCompatibleMode = implementationMode;
                        }
                        if (i4 != 0) {
                            mutableCoordinateTransformer2 = null;
                        }
                        if (i6 != 0) {
                            center = Alignment.INSTANCE.getCenter();
                        }
                        if (i8 != 0) {
                            crop = ContentScale.INSTANCE.getCrop();
                            mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                        } else {
                            mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                            crop = contentScale2;
                        }
                    }
                    alignment2 = center;
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1071821681, i3, -1, "androidx.camera.compose.CameraXViewfinder (CameraXViewfinder.kt:102)");
                    }
                    stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(implementationModeChooseCompatibleMode, composerStartRestartGroup, (i3 >> 6) & 14);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 771537251, "CC(remember):CameraXViewfinder.kt#9igjgp");
                    zChangedInstance = composerStartRestartGroup.changedInstance(surfaceRequest) | composerStartRestartGroup.changed(stateRememberUpdatedState);
                    cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance) {
                        cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(surfaceRequest, stateRememberUpdatedState, null);
                        composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue);
                    } else {
                        cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(surfaceRequest, stateRememberUpdatedState, null);
                        composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    viewfinderArgsCameraXViewfinder$lambda$2 = CameraXViewfinder$lambda$2(SnapshotStateKt.produceState((Object) null, surfaceRequest, (Function2<? super ProduceStateScope<Object>, ? super Continuation<? super Unit>, ? extends Object>) cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue, composerStartRestartGroup, ((i3 << 3) & 112) | 6));
                    if (viewfinderArgsCameraXViewfinder$lambda$2 != null) {
                        composerStartRestartGroup.startReplaceGroup(-1848994216);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*167@8512L26,169@8627L1664,169@8586L1705");
                        stateRememberUpdatedState2 = SnapshotStateKt.rememberUpdatedState(viewfinderArgsCameraXViewfinder$lambda$2, composerStartRestartGroup, 0);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1344843576, "CC(remember):CameraXViewfinder.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(stateRememberUpdatedState2);
                        cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(stateRememberUpdatedState2, null);
                            composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue);
                        } else {
                            cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(stateRememberUpdatedState2, null);
                            composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        surfaceRequestScopeCameraXViewfinder$lambda$3$2 = CameraXViewfinder$lambda$3$2(SnapshotStateKt.produceState(null, (Function2) cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue, composerStartRestartGroup, 6));
                        if (surfaceRequestScopeCameraXViewfinder$lambda$3$2 != null) {
                            composerStartRestartGroup.startReplaceGroup(1261255936);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "*200@10373L34,200@10349L58,208@10771L2895,201@10420L3246");
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 307554365, "CC(remember):CameraXViewfinder.kt#9igjgp");
                            zChanged2 = composerStartRestartGroup.changed(surfaceRequestScopeCameraXViewfinder$lambda$3$2);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged2) {
                                objRememberedValue = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$0$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (DisposableEffectScope) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$0$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (DisposableEffectScope) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            EffectsKt.DisposableEffect(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue, composerStartRestartGroup, 0);
                            ViewfinderSurfaceRequest viewfinderSurfaceRequest13 = surfaceRequestScopeCameraXViewfinder$lambda$3$2.getViewfinderSurfaceRequest();
                            TransformationInfo transformationInfo13 = viewfinderArgsCameraXViewfinder$lambda$2.getTransformationInfo();
                            Modifier modifierFillMaxSize$default13 = SizeKt.fillMaxSize$default(companion, 0.0f, 1, null);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 307569962, "CC(remember):CameraXViewfinder.kt#9igjgp");
                            zChanged3 = composerStartRestartGroup.changed(surfaceRequestScopeCameraXViewfinder$lambda$3$2);
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged3) {
                                objRememberedValue2 = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$1$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (ViewfinderInitScope) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            } else {
                                objRememberedValue2 = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$1$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (ViewfinderInitScope) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ViewfinderKt.Viewfinder(viewfinderSurfaceRequest13, modifierFillMaxSize$default13, transformationInfo13, mutableCoordinateTransformer3, alignment2, crop, (Function1) objRememberedValue2, composerStartRestartGroup, i3 & 523264, 0);
                            composerStartRestartGroup.endReplaceGroup();
                            Unit unit13 = Unit.INSTANCE;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(1261255935);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-1848994217);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = companion;
                    implementationMode2 = implementationModeChooseCompatibleMode;
                    mutableCoordinateTransformer4 = mutableCoordinateTransformer3;
                    alignment3 = alignment2;
                    contentScale3 = crop;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CameraXViewfinderKt.CameraXViewfinder$lambda$4(surfaceRequest, modifier3, implementationMode2, mutableCoordinateTransformer4, alignment3, contentScale3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            contentScale2 = contentScale;
            if ((74899 & i3) != 74898) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i11 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        implementationModeChooseCompatibleMode = CameraImplementationModeCompat.INSTANCE.chooseCompatibleMode(surfaceRequest.getCamera().getCameraInfo());
                        i3 &= -897;
                    } else {
                        implementationModeChooseCompatibleMode = implementationMode;
                    }
                    if (i4 != 0) {
                        mutableCoordinateTransformer2 = null;
                    }
                    if (i6 != 0) {
                        center = Alignment.INSTANCE.getCenter();
                    }
                    if (i8 != 0) {
                        crop = ContentScale.INSTANCE.getCrop();
                        mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                    } else {
                        mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                        crop = contentScale2;
                    }
                } else {
                    if (i11 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        implementationModeChooseCompatibleMode = CameraImplementationModeCompat.INSTANCE.chooseCompatibleMode(surfaceRequest.getCamera().getCameraInfo());
                        i3 &= -897;
                    } else {
                        implementationModeChooseCompatibleMode = implementationMode;
                    }
                    if (i4 != 0) {
                        mutableCoordinateTransformer2 = null;
                    }
                    if (i6 != 0) {
                        center = Alignment.INSTANCE.getCenter();
                    }
                    if (i8 != 0) {
                        crop = ContentScale.INSTANCE.getCrop();
                        mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                    } else {
                        mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                        crop = contentScale2;
                    }
                }
                alignment2 = center;
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1071821681, i3, -1, "androidx.camera.compose.CameraXViewfinder (CameraXViewfinder.kt:102)");
                }
                stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(implementationModeChooseCompatibleMode, composerStartRestartGroup, (i3 >> 6) & 14);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 771537251, "CC(remember):CameraXViewfinder.kt#9igjgp");
                zChangedInstance = composerStartRestartGroup.changedInstance(surfaceRequest) | composerStartRestartGroup.changed(stateRememberUpdatedState);
                cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance) {
                    cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(surfaceRequest, stateRememberUpdatedState, null);
                    composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue);
                } else {
                    cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(surfaceRequest, stateRememberUpdatedState, null);
                    composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                viewfinderArgsCameraXViewfinder$lambda$2 = CameraXViewfinder$lambda$2(SnapshotStateKt.produceState((Object) null, surfaceRequest, (Function2<? super ProduceStateScope<Object>, ? super Continuation<? super Unit>, ? extends Object>) cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue, composerStartRestartGroup, ((i3 << 3) & 112) | 6));
                if (viewfinderArgsCameraXViewfinder$lambda$2 != null) {
                    composerStartRestartGroup.startReplaceGroup(-1848994216);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*167@8512L26,169@8627L1664,169@8586L1705");
                    stateRememberUpdatedState2 = SnapshotStateKt.rememberUpdatedState(viewfinderArgsCameraXViewfinder$lambda$2, composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1344843576, "CC(remember):CameraXViewfinder.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(stateRememberUpdatedState2);
                    cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(stateRememberUpdatedState2, null);
                        composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue);
                    } else {
                        cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(stateRememberUpdatedState2, null);
                        composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    surfaceRequestScopeCameraXViewfinder$lambda$3$2 = CameraXViewfinder$lambda$3$2(SnapshotStateKt.produceState(null, (Function2) cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue, composerStartRestartGroup, 6));
                    if (surfaceRequestScopeCameraXViewfinder$lambda$3$2 != null) {
                        composerStartRestartGroup.startReplaceGroup(1261255936);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*200@10373L34,200@10349L58,208@10771L2895,201@10420L3246");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 307554365, "CC(remember):CameraXViewfinder.kt#9igjgp");
                        zChanged2 = composerStartRestartGroup.changed(surfaceRequestScopeCameraXViewfinder$lambda$3$2);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged2) {
                            objRememberedValue = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$0$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (DisposableEffectScope) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$0$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (DisposableEffectScope) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        EffectsKt.DisposableEffect(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue, composerStartRestartGroup, 0);
                        ViewfinderSurfaceRequest viewfinderSurfaceRequest14 = surfaceRequestScopeCameraXViewfinder$lambda$3$2.getViewfinderSurfaceRequest();
                        TransformationInfo transformationInfo14 = viewfinderArgsCameraXViewfinder$lambda$2.getTransformationInfo();
                        Modifier modifierFillMaxSize$default14 = SizeKt.fillMaxSize$default(companion, 0.0f, 1, null);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 307569962, "CC(remember):CameraXViewfinder.kt#9igjgp");
                        zChanged3 = composerStartRestartGroup.changed(surfaceRequestScopeCameraXViewfinder$lambda$3$2);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged3) {
                            objRememberedValue2 = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$1$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (ViewfinderInitScope) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$1$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (ViewfinderInitScope) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ViewfinderKt.Viewfinder(viewfinderSurfaceRequest14, modifierFillMaxSize$default14, transformationInfo14, mutableCoordinateTransformer3, alignment2, crop, (Function1) objRememberedValue2, composerStartRestartGroup, i3 & 523264, 0);
                        composerStartRestartGroup.endReplaceGroup();
                        Unit unit14 = Unit.INSTANCE;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(1261255935);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1848994217);
                    composerStartRestartGroup.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = companion;
                implementationMode2 = implementationModeChooseCompatibleMode;
                mutableCoordinateTransformer4 = mutableCoordinateTransformer3;
                alignment3 = alignment2;
                contentScale3 = crop;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i11 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        implementationModeChooseCompatibleMode = CameraImplementationModeCompat.INSTANCE.chooseCompatibleMode(surfaceRequest.getCamera().getCameraInfo());
                        i3 &= -897;
                    } else {
                        implementationModeChooseCompatibleMode = implementationMode;
                    }
                    if (i4 != 0) {
                        mutableCoordinateTransformer2 = null;
                    }
                    if (i6 != 0) {
                        center = Alignment.INSTANCE.getCenter();
                    }
                    if (i8 != 0) {
                        crop = ContentScale.INSTANCE.getCrop();
                        mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                    } else {
                        mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                        crop = contentScale2;
                    }
                } else {
                    if (i11 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        implementationModeChooseCompatibleMode = CameraImplementationModeCompat.INSTANCE.chooseCompatibleMode(surfaceRequest.getCamera().getCameraInfo());
                        i3 &= -897;
                    } else {
                        implementationModeChooseCompatibleMode = implementationMode;
                    }
                    if (i4 != 0) {
                        mutableCoordinateTransformer2 = null;
                    }
                    if (i6 != 0) {
                        center = Alignment.INSTANCE.getCenter();
                    }
                    if (i8 != 0) {
                        crop = ContentScale.INSTANCE.getCrop();
                        mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                    } else {
                        mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                        crop = contentScale2;
                    }
                }
                alignment2 = center;
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1071821681, i3, -1, "androidx.camera.compose.CameraXViewfinder (CameraXViewfinder.kt:102)");
                }
                stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(implementationModeChooseCompatibleMode, composerStartRestartGroup, (i3 >> 6) & 14);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 771537251, "CC(remember):CameraXViewfinder.kt#9igjgp");
                zChangedInstance = composerStartRestartGroup.changedInstance(surfaceRequest) | composerStartRestartGroup.changed(stateRememberUpdatedState);
                cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance) {
                    cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(surfaceRequest, stateRememberUpdatedState, null);
                    composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue);
                } else {
                    cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(surfaceRequest, stateRememberUpdatedState, null);
                    composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                viewfinderArgsCameraXViewfinder$lambda$2 = CameraXViewfinder$lambda$2(SnapshotStateKt.produceState((Object) null, surfaceRequest, (Function2<? super ProduceStateScope<Object>, ? super Continuation<? super Unit>, ? extends Object>) cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue, composerStartRestartGroup, ((i3 << 3) & 112) | 6));
                if (viewfinderArgsCameraXViewfinder$lambda$2 != null) {
                    composerStartRestartGroup.startReplaceGroup(-1848994216);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*167@8512L26,169@8627L1664,169@8586L1705");
                    stateRememberUpdatedState2 = SnapshotStateKt.rememberUpdatedState(viewfinderArgsCameraXViewfinder$lambda$2, composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1344843576, "CC(remember):CameraXViewfinder.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(stateRememberUpdatedState2);
                    cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(stateRememberUpdatedState2, null);
                        composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue);
                    } else {
                        cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(stateRememberUpdatedState2, null);
                        composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    surfaceRequestScopeCameraXViewfinder$lambda$3$2 = CameraXViewfinder$lambda$3$2(SnapshotStateKt.produceState(null, (Function2) cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue, composerStartRestartGroup, 6));
                    if (surfaceRequestScopeCameraXViewfinder$lambda$3$2 != null) {
                        composerStartRestartGroup.startReplaceGroup(1261255936);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*200@10373L34,200@10349L58,208@10771L2895,201@10420L3246");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 307554365, "CC(remember):CameraXViewfinder.kt#9igjgp");
                        zChanged2 = composerStartRestartGroup.changed(surfaceRequestScopeCameraXViewfinder$lambda$3$2);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged2) {
                            objRememberedValue = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$0$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (DisposableEffectScope) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$0$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (DisposableEffectScope) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        EffectsKt.DisposableEffect(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue, composerStartRestartGroup, 0);
                        ViewfinderSurfaceRequest viewfinderSurfaceRequest15 = surfaceRequestScopeCameraXViewfinder$lambda$3$2.getViewfinderSurfaceRequest();
                        TransformationInfo transformationInfo15 = viewfinderArgsCameraXViewfinder$lambda$2.getTransformationInfo();
                        Modifier modifierFillMaxSize$default15 = SizeKt.fillMaxSize$default(companion, 0.0f, 1, null);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 307569962, "CC(remember):CameraXViewfinder.kt#9igjgp");
                        zChanged3 = composerStartRestartGroup.changed(surfaceRequestScopeCameraXViewfinder$lambda$3$2);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged3) {
                            objRememberedValue2 = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$1$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (ViewfinderInitScope) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$1$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (ViewfinderInitScope) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ViewfinderKt.Viewfinder(viewfinderSurfaceRequest15, modifierFillMaxSize$default15, transformationInfo15, mutableCoordinateTransformer3, alignment2, crop, (Function1) objRememberedValue2, composerStartRestartGroup, i3 & 523264, 0);
                        composerStartRestartGroup.endReplaceGroup();
                        Unit unit15 = Unit.INSTANCE;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(1261255935);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1848994217);
                    composerStartRestartGroup.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = companion;
                implementationMode2 = implementationModeChooseCompatibleMode;
                mutableCoordinateTransformer4 = mutableCoordinateTransformer3;
                alignment3 = alignment2;
                contentScale3 = crop;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CameraXViewfinderKt.CameraXViewfinder$lambda$4(surfaceRequest, modifier3, implementationMode2, mutableCoordinateTransformer4, alignment3, contentScale3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        modifier2 = modifier;
        if ((i & 384) == 0) {
            if ((i2 & 4) != 0) {
                i10 = 128;
            } else {
                if (implementationMode == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = implementationMode.ordinal();
                }
                if (composerStartRestartGroup.changed(iOrdinal)) {
                    i10 = 256;
                } else {
                    i10 = 128;
                }
            }
            i3 |= i10;
        }
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                mutableCoordinateTransformer2 = mutableCoordinateTransformer;
                if (composerStartRestartGroup.changedInstance(mutableCoordinateTransformer2)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    center = alignment;
                    if (composerStartRestartGroup.changed(center)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 32;
                if (i8 != 0) {
                    if ((196608 & i) == 0) {
                        contentScale2 = contentScale;
                        if (composerStartRestartGroup.changed(contentScale2)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i3 |= i9;
                    }
                    if ((74899 & i3) != 74898) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i11 != 0) {
                                companion = Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if ((i2 & 4) != 0) {
                                implementationModeChooseCompatibleMode = CameraImplementationModeCompat.INSTANCE.chooseCompatibleMode(surfaceRequest.getCamera().getCameraInfo());
                                i3 &= -897;
                            } else {
                                implementationModeChooseCompatibleMode = implementationMode;
                            }
                            if (i4 != 0) {
                                mutableCoordinateTransformer2 = null;
                            }
                            if (i6 != 0) {
                                center = Alignment.INSTANCE.getCenter();
                            }
                            if (i8 != 0) {
                                crop = ContentScale.INSTANCE.getCrop();
                                mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                            } else {
                                mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                                crop = contentScale2;
                            }
                        } else {
                            if (i11 != 0) {
                                companion = Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if ((i2 & 4) != 0) {
                                implementationModeChooseCompatibleMode = CameraImplementationModeCompat.INSTANCE.chooseCompatibleMode(surfaceRequest.getCamera().getCameraInfo());
                                i3 &= -897;
                            } else {
                                implementationModeChooseCompatibleMode = implementationMode;
                            }
                            if (i4 != 0) {
                                mutableCoordinateTransformer2 = null;
                            }
                            if (i6 != 0) {
                                center = Alignment.INSTANCE.getCenter();
                            }
                            if (i8 != 0) {
                                crop = ContentScale.INSTANCE.getCrop();
                                mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                            } else {
                                mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                                crop = contentScale2;
                            }
                        }
                        alignment2 = center;
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1071821681, i3, -1, "androidx.camera.compose.CameraXViewfinder (CameraXViewfinder.kt:102)");
                        }
                        stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(implementationModeChooseCompatibleMode, composerStartRestartGroup, (i3 >> 6) & 14);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 771537251, "CC(remember):CameraXViewfinder.kt#9igjgp");
                        zChangedInstance = composerStartRestartGroup.changedInstance(surfaceRequest) | composerStartRestartGroup.changed(stateRememberUpdatedState);
                        cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChangedInstance) {
                            cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(surfaceRequest, stateRememberUpdatedState, null);
                            composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue);
                        } else {
                            cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(surfaceRequest, stateRememberUpdatedState, null);
                            composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        viewfinderArgsCameraXViewfinder$lambda$2 = CameraXViewfinder$lambda$2(SnapshotStateKt.produceState((Object) null, surfaceRequest, (Function2<? super ProduceStateScope<Object>, ? super Continuation<? super Unit>, ? extends Object>) cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue, composerStartRestartGroup, ((i3 << 3) & 112) | 6));
                        if (viewfinderArgsCameraXViewfinder$lambda$2 != null) {
                            composerStartRestartGroup.startReplaceGroup(-1848994216);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "*167@8512L26,169@8627L1664,169@8586L1705");
                            stateRememberUpdatedState2 = SnapshotStateKt.rememberUpdatedState(viewfinderArgsCameraXViewfinder$lambda$2, composerStartRestartGroup, 0);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1344843576, "CC(remember):CameraXViewfinder.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(stateRememberUpdatedState2);
                            cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(stateRememberUpdatedState2, null);
                                composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue);
                            } else {
                                cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(stateRememberUpdatedState2, null);
                                composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            surfaceRequestScopeCameraXViewfinder$lambda$3$2 = CameraXViewfinder$lambda$3$2(SnapshotStateKt.produceState(null, (Function2) cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue, composerStartRestartGroup, 6));
                            if (surfaceRequestScopeCameraXViewfinder$lambda$3$2 != null) {
                                composerStartRestartGroup.startReplaceGroup(1261255936);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "*200@10373L34,200@10349L58,208@10771L2895,201@10420L3246");
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 307554365, "CC(remember):CameraXViewfinder.kt#9igjgp");
                                zChanged2 = composerStartRestartGroup.changed(surfaceRequestScopeCameraXViewfinder$lambda$3$2);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (!zChanged2) {
                                    objRememberedValue = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$0$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (DisposableEffectScope) obj);
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                } else {
                                    objRememberedValue = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$0$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (DisposableEffectScope) obj);
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                EffectsKt.DisposableEffect(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue, composerStartRestartGroup, 0);
                                ViewfinderSurfaceRequest viewfinderSurfaceRequest16 = surfaceRequestScopeCameraXViewfinder$lambda$3$2.getViewfinderSurfaceRequest();
                                TransformationInfo transformationInfo16 = viewfinderArgsCameraXViewfinder$lambda$2.getTransformationInfo();
                                Modifier modifierFillMaxSize$default16 = SizeKt.fillMaxSize$default(companion, 0.0f, 1, null);
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 307569962, "CC(remember):CameraXViewfinder.kt#9igjgp");
                                zChanged3 = composerStartRestartGroup.changed(surfaceRequestScopeCameraXViewfinder$lambda$3$2);
                                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                                if (!zChanged3) {
                                    objRememberedValue2 = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$1$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (ViewfinderInitScope) obj);
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                } else {
                                    objRememberedValue2 = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$1$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (ViewfinderInitScope) obj);
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                ViewfinderKt.Viewfinder(viewfinderSurfaceRequest16, modifierFillMaxSize$default16, transformationInfo16, mutableCoordinateTransformer3, alignment2, crop, (Function1) objRememberedValue2, composerStartRestartGroup, i3 & 523264, 0);
                                composerStartRestartGroup.endReplaceGroup();
                                Unit unit16 = Unit.INSTANCE;
                            } else {
                                composerStartRestartGroup.startReplaceGroup(1261255935);
                                composerStartRestartGroup.endReplaceGroup();
                            }
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup.startReplaceGroup(-1848994217);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier3 = companion;
                        implementationMode2 = implementationModeChooseCompatibleMode;
                        mutableCoordinateTransformer4 = mutableCoordinateTransformer3;
                        alignment3 = alignment2;
                        contentScale3 = crop;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i11 != 0) {
                                companion = Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if ((i2 & 4) != 0) {
                                implementationModeChooseCompatibleMode = CameraImplementationModeCompat.INSTANCE.chooseCompatibleMode(surfaceRequest.getCamera().getCameraInfo());
                                i3 &= -897;
                            } else {
                                implementationModeChooseCompatibleMode = implementationMode;
                            }
                            if (i4 != 0) {
                                mutableCoordinateTransformer2 = null;
                            }
                            if (i6 != 0) {
                                center = Alignment.INSTANCE.getCenter();
                            }
                            if (i8 != 0) {
                                crop = ContentScale.INSTANCE.getCrop();
                                mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                            } else {
                                mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                                crop = contentScale2;
                            }
                        } else {
                            if (i11 != 0) {
                                companion = Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if ((i2 & 4) != 0) {
                                implementationModeChooseCompatibleMode = CameraImplementationModeCompat.INSTANCE.chooseCompatibleMode(surfaceRequest.getCamera().getCameraInfo());
                                i3 &= -897;
                            } else {
                                implementationModeChooseCompatibleMode = implementationMode;
                            }
                            if (i4 != 0) {
                                mutableCoordinateTransformer2 = null;
                            }
                            if (i6 != 0) {
                                center = Alignment.INSTANCE.getCenter();
                            }
                            if (i8 != 0) {
                                crop = ContentScale.INSTANCE.getCrop();
                                mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                            } else {
                                mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                                crop = contentScale2;
                            }
                        }
                        alignment2 = center;
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1071821681, i3, -1, "androidx.camera.compose.CameraXViewfinder (CameraXViewfinder.kt:102)");
                        }
                        stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(implementationModeChooseCompatibleMode, composerStartRestartGroup, (i3 >> 6) & 14);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 771537251, "CC(remember):CameraXViewfinder.kt#9igjgp");
                        zChangedInstance = composerStartRestartGroup.changedInstance(surfaceRequest) | composerStartRestartGroup.changed(stateRememberUpdatedState);
                        cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChangedInstance) {
                            cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(surfaceRequest, stateRememberUpdatedState, null);
                            composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue);
                        } else {
                            cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(surfaceRequest, stateRememberUpdatedState, null);
                            composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        viewfinderArgsCameraXViewfinder$lambda$2 = CameraXViewfinder$lambda$2(SnapshotStateKt.produceState((Object) null, surfaceRequest, (Function2<? super ProduceStateScope<Object>, ? super Continuation<? super Unit>, ? extends Object>) cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue, composerStartRestartGroup, ((i3 << 3) & 112) | 6));
                        if (viewfinderArgsCameraXViewfinder$lambda$2 != null) {
                            composerStartRestartGroup.startReplaceGroup(-1848994216);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "*167@8512L26,169@8627L1664,169@8586L1705");
                            stateRememberUpdatedState2 = SnapshotStateKt.rememberUpdatedState(viewfinderArgsCameraXViewfinder$lambda$2, composerStartRestartGroup, 0);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1344843576, "CC(remember):CameraXViewfinder.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(stateRememberUpdatedState2);
                            cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(stateRememberUpdatedState2, null);
                                composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue);
                            } else {
                                cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(stateRememberUpdatedState2, null);
                                composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            surfaceRequestScopeCameraXViewfinder$lambda$3$2 = CameraXViewfinder$lambda$3$2(SnapshotStateKt.produceState(null, (Function2) cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue, composerStartRestartGroup, 6));
                            if (surfaceRequestScopeCameraXViewfinder$lambda$3$2 != null) {
                                composerStartRestartGroup.startReplaceGroup(1261255936);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "*200@10373L34,200@10349L58,208@10771L2895,201@10420L3246");
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 307554365, "CC(remember):CameraXViewfinder.kt#9igjgp");
                                zChanged2 = composerStartRestartGroup.changed(surfaceRequestScopeCameraXViewfinder$lambda$3$2);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (!zChanged2) {
                                    objRememberedValue = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$0$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (DisposableEffectScope) obj);
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                } else {
                                    objRememberedValue = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$0$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (DisposableEffectScope) obj);
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                EffectsKt.DisposableEffect(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue, composerStartRestartGroup, 0);
                                ViewfinderSurfaceRequest viewfinderSurfaceRequest17 = surfaceRequestScopeCameraXViewfinder$lambda$3$2.getViewfinderSurfaceRequest();
                                TransformationInfo transformationInfo17 = viewfinderArgsCameraXViewfinder$lambda$2.getTransformationInfo();
                                Modifier modifierFillMaxSize$default17 = SizeKt.fillMaxSize$default(companion, 0.0f, 1, null);
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 307569962, "CC(remember):CameraXViewfinder.kt#9igjgp");
                                zChanged3 = composerStartRestartGroup.changed(surfaceRequestScopeCameraXViewfinder$lambda$3$2);
                                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                                if (!zChanged3) {
                                    objRememberedValue2 = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$1$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (ViewfinderInitScope) obj);
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                } else {
                                    objRememberedValue2 = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$1$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (ViewfinderInitScope) obj);
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                ViewfinderKt.Viewfinder(viewfinderSurfaceRequest17, modifierFillMaxSize$default17, transformationInfo17, mutableCoordinateTransformer3, alignment2, crop, (Function1) objRememberedValue2, composerStartRestartGroup, i3 & 523264, 0);
                                composerStartRestartGroup.endReplaceGroup();
                                Unit unit17 = Unit.INSTANCE;
                            } else {
                                composerStartRestartGroup.startReplaceGroup(1261255935);
                                composerStartRestartGroup.endReplaceGroup();
                            }
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup.startReplaceGroup(-1848994217);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier3 = companion;
                        implementationMode2 = implementationModeChooseCompatibleMode;
                        mutableCoordinateTransformer4 = mutableCoordinateTransformer3;
                        alignment3 = alignment2;
                        contentScale3 = crop;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CameraXViewfinderKt.CameraXViewfinder$lambda$4(surfaceRequest, modifier3, implementationMode2, mutableCoordinateTransformer4, alignment3, contentScale3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                contentScale2 = contentScale;
                if ((74899 & i3) != 74898) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i11 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if ((i2 & 4) != 0) {
                            implementationModeChooseCompatibleMode = CameraImplementationModeCompat.INSTANCE.chooseCompatibleMode(surfaceRequest.getCamera().getCameraInfo());
                            i3 &= -897;
                        } else {
                            implementationModeChooseCompatibleMode = implementationMode;
                        }
                        if (i4 != 0) {
                            mutableCoordinateTransformer2 = null;
                        }
                        if (i6 != 0) {
                            center = Alignment.INSTANCE.getCenter();
                        }
                        if (i8 != 0) {
                            crop = ContentScale.INSTANCE.getCrop();
                            mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                        } else {
                            mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                            crop = contentScale2;
                        }
                    } else {
                        if (i11 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if ((i2 & 4) != 0) {
                            implementationModeChooseCompatibleMode = CameraImplementationModeCompat.INSTANCE.chooseCompatibleMode(surfaceRequest.getCamera().getCameraInfo());
                            i3 &= -897;
                        } else {
                            implementationModeChooseCompatibleMode = implementationMode;
                        }
                        if (i4 != 0) {
                            mutableCoordinateTransformer2 = null;
                        }
                        if (i6 != 0) {
                            center = Alignment.INSTANCE.getCenter();
                        }
                        if (i8 != 0) {
                            crop = ContentScale.INSTANCE.getCrop();
                            mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                        } else {
                            mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                            crop = contentScale2;
                        }
                    }
                    alignment2 = center;
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1071821681, i3, -1, "androidx.camera.compose.CameraXViewfinder (CameraXViewfinder.kt:102)");
                    }
                    stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(implementationModeChooseCompatibleMode, composerStartRestartGroup, (i3 >> 6) & 14);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 771537251, "CC(remember):CameraXViewfinder.kt#9igjgp");
                    zChangedInstance = composerStartRestartGroup.changedInstance(surfaceRequest) | composerStartRestartGroup.changed(stateRememberUpdatedState);
                    cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance) {
                        cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(surfaceRequest, stateRememberUpdatedState, null);
                        composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue);
                    } else {
                        cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(surfaceRequest, stateRememberUpdatedState, null);
                        composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    viewfinderArgsCameraXViewfinder$lambda$2 = CameraXViewfinder$lambda$2(SnapshotStateKt.produceState((Object) null, surfaceRequest, (Function2<? super ProduceStateScope<Object>, ? super Continuation<? super Unit>, ? extends Object>) cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue, composerStartRestartGroup, ((i3 << 3) & 112) | 6));
                    if (viewfinderArgsCameraXViewfinder$lambda$2 != null) {
                        composerStartRestartGroup.startReplaceGroup(-1848994216);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*167@8512L26,169@8627L1664,169@8586L1705");
                        stateRememberUpdatedState2 = SnapshotStateKt.rememberUpdatedState(viewfinderArgsCameraXViewfinder$lambda$2, composerStartRestartGroup, 0);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1344843576, "CC(remember):CameraXViewfinder.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(stateRememberUpdatedState2);
                        cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(stateRememberUpdatedState2, null);
                            composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue);
                        } else {
                            cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(stateRememberUpdatedState2, null);
                            composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        surfaceRequestScopeCameraXViewfinder$lambda$3$2 = CameraXViewfinder$lambda$3$2(SnapshotStateKt.produceState(null, (Function2) cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue, composerStartRestartGroup, 6));
                        if (surfaceRequestScopeCameraXViewfinder$lambda$3$2 != null) {
                            composerStartRestartGroup.startReplaceGroup(1261255936);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "*200@10373L34,200@10349L58,208@10771L2895,201@10420L3246");
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 307554365, "CC(remember):CameraXViewfinder.kt#9igjgp");
                            zChanged2 = composerStartRestartGroup.changed(surfaceRequestScopeCameraXViewfinder$lambda$3$2);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged2) {
                                objRememberedValue = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$0$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (DisposableEffectScope) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$0$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (DisposableEffectScope) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            EffectsKt.DisposableEffect(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue, composerStartRestartGroup, 0);
                            ViewfinderSurfaceRequest viewfinderSurfaceRequest18 = surfaceRequestScopeCameraXViewfinder$lambda$3$2.getViewfinderSurfaceRequest();
                            TransformationInfo transformationInfo18 = viewfinderArgsCameraXViewfinder$lambda$2.getTransformationInfo();
                            Modifier modifierFillMaxSize$default18 = SizeKt.fillMaxSize$default(companion, 0.0f, 1, null);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 307569962, "CC(remember):CameraXViewfinder.kt#9igjgp");
                            zChanged3 = composerStartRestartGroup.changed(surfaceRequestScopeCameraXViewfinder$lambda$3$2);
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged3) {
                                objRememberedValue2 = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$1$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (ViewfinderInitScope) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            } else {
                                objRememberedValue2 = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$1$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (ViewfinderInitScope) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ViewfinderKt.Viewfinder(viewfinderSurfaceRequest18, modifierFillMaxSize$default18, transformationInfo18, mutableCoordinateTransformer3, alignment2, crop, (Function1) objRememberedValue2, composerStartRestartGroup, i3 & 523264, 0);
                            composerStartRestartGroup.endReplaceGroup();
                            Unit unit18 = Unit.INSTANCE;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(1261255935);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-1848994217);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = companion;
                    implementationMode2 = implementationModeChooseCompatibleMode;
                    mutableCoordinateTransformer4 = mutableCoordinateTransformer3;
                    alignment3 = alignment2;
                    contentScale3 = crop;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i11 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if ((i2 & 4) != 0) {
                            implementationModeChooseCompatibleMode = CameraImplementationModeCompat.INSTANCE.chooseCompatibleMode(surfaceRequest.getCamera().getCameraInfo());
                            i3 &= -897;
                        } else {
                            implementationModeChooseCompatibleMode = implementationMode;
                        }
                        if (i4 != 0) {
                            mutableCoordinateTransformer2 = null;
                        }
                        if (i6 != 0) {
                            center = Alignment.INSTANCE.getCenter();
                        }
                        if (i8 != 0) {
                            crop = ContentScale.INSTANCE.getCrop();
                            mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                        } else {
                            mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                            crop = contentScale2;
                        }
                    } else {
                        if (i11 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if ((i2 & 4) != 0) {
                            implementationModeChooseCompatibleMode = CameraImplementationModeCompat.INSTANCE.chooseCompatibleMode(surfaceRequest.getCamera().getCameraInfo());
                            i3 &= -897;
                        } else {
                            implementationModeChooseCompatibleMode = implementationMode;
                        }
                        if (i4 != 0) {
                            mutableCoordinateTransformer2 = null;
                        }
                        if (i6 != 0) {
                            center = Alignment.INSTANCE.getCenter();
                        }
                        if (i8 != 0) {
                            crop = ContentScale.INSTANCE.getCrop();
                            mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                        } else {
                            mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                            crop = contentScale2;
                        }
                    }
                    alignment2 = center;
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1071821681, i3, -1, "androidx.camera.compose.CameraXViewfinder (CameraXViewfinder.kt:102)");
                    }
                    stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(implementationModeChooseCompatibleMode, composerStartRestartGroup, (i3 >> 6) & 14);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 771537251, "CC(remember):CameraXViewfinder.kt#9igjgp");
                    zChangedInstance = composerStartRestartGroup.changedInstance(surfaceRequest) | composerStartRestartGroup.changed(stateRememberUpdatedState);
                    cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance) {
                        cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(surfaceRequest, stateRememberUpdatedState, null);
                        composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue);
                    } else {
                        cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(surfaceRequest, stateRememberUpdatedState, null);
                        composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    viewfinderArgsCameraXViewfinder$lambda$2 = CameraXViewfinder$lambda$2(SnapshotStateKt.produceState((Object) null, surfaceRequest, (Function2<? super ProduceStateScope<Object>, ? super Continuation<? super Unit>, ? extends Object>) cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue, composerStartRestartGroup, ((i3 << 3) & 112) | 6));
                    if (viewfinderArgsCameraXViewfinder$lambda$2 != null) {
                        composerStartRestartGroup.startReplaceGroup(-1848994216);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*167@8512L26,169@8627L1664,169@8586L1705");
                        stateRememberUpdatedState2 = SnapshotStateKt.rememberUpdatedState(viewfinderArgsCameraXViewfinder$lambda$2, composerStartRestartGroup, 0);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1344843576, "CC(remember):CameraXViewfinder.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(stateRememberUpdatedState2);
                        cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(stateRememberUpdatedState2, null);
                            composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue);
                        } else {
                            cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(stateRememberUpdatedState2, null);
                            composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        surfaceRequestScopeCameraXViewfinder$lambda$3$2 = CameraXViewfinder$lambda$3$2(SnapshotStateKt.produceState(null, (Function2) cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue, composerStartRestartGroup, 6));
                        if (surfaceRequestScopeCameraXViewfinder$lambda$3$2 != null) {
                            composerStartRestartGroup.startReplaceGroup(1261255936);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "*200@10373L34,200@10349L58,208@10771L2895,201@10420L3246");
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 307554365, "CC(remember):CameraXViewfinder.kt#9igjgp");
                            zChanged2 = composerStartRestartGroup.changed(surfaceRequestScopeCameraXViewfinder$lambda$3$2);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged2) {
                                objRememberedValue = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$0$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (DisposableEffectScope) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$0$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (DisposableEffectScope) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            EffectsKt.DisposableEffect(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue, composerStartRestartGroup, 0);
                            ViewfinderSurfaceRequest viewfinderSurfaceRequest19 = surfaceRequestScopeCameraXViewfinder$lambda$3$2.getViewfinderSurfaceRequest();
                            TransformationInfo transformationInfo19 = viewfinderArgsCameraXViewfinder$lambda$2.getTransformationInfo();
                            Modifier modifierFillMaxSize$default19 = SizeKt.fillMaxSize$default(companion, 0.0f, 1, null);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 307569962, "CC(remember):CameraXViewfinder.kt#9igjgp");
                            zChanged3 = composerStartRestartGroup.changed(surfaceRequestScopeCameraXViewfinder$lambda$3$2);
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged3) {
                                objRememberedValue2 = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$1$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (ViewfinderInitScope) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            } else {
                                objRememberedValue2 = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$1$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (ViewfinderInitScope) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ViewfinderKt.Viewfinder(viewfinderSurfaceRequest19, modifierFillMaxSize$default19, transformationInfo19, mutableCoordinateTransformer3, alignment2, crop, (Function1) objRememberedValue2, composerStartRestartGroup, i3 & 523264, 0);
                            composerStartRestartGroup.endReplaceGroup();
                            Unit unit19 = Unit.INSTANCE;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(1261255935);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-1848994217);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = companion;
                    implementationMode2 = implementationModeChooseCompatibleMode;
                    mutableCoordinateTransformer4 = mutableCoordinateTransformer3;
                    alignment3 = alignment2;
                    contentScale3 = crop;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CameraXViewfinderKt.CameraXViewfinder$lambda$4(surfaceRequest, modifier3, implementationMode2, mutableCoordinateTransformer4, alignment3, contentScale3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            center = alignment;
            i8 = i2 & 32;
            if (i8 != 0) {
                if ((196608 & i) == 0) {
                    contentScale2 = contentScale;
                    if (composerStartRestartGroup.changed(contentScale2)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i3 |= i9;
                }
                if ((74899 & i3) != 74898) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i11 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if ((i2 & 4) != 0) {
                            implementationModeChooseCompatibleMode = CameraImplementationModeCompat.INSTANCE.chooseCompatibleMode(surfaceRequest.getCamera().getCameraInfo());
                            i3 &= -897;
                        } else {
                            implementationModeChooseCompatibleMode = implementationMode;
                        }
                        if (i4 != 0) {
                            mutableCoordinateTransformer2 = null;
                        }
                        if (i6 != 0) {
                            center = Alignment.INSTANCE.getCenter();
                        }
                        if (i8 != 0) {
                            crop = ContentScale.INSTANCE.getCrop();
                            mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                        } else {
                            mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                            crop = contentScale2;
                        }
                    } else {
                        if (i11 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if ((i2 & 4) != 0) {
                            implementationModeChooseCompatibleMode = CameraImplementationModeCompat.INSTANCE.chooseCompatibleMode(surfaceRequest.getCamera().getCameraInfo());
                            i3 &= -897;
                        } else {
                            implementationModeChooseCompatibleMode = implementationMode;
                        }
                        if (i4 != 0) {
                            mutableCoordinateTransformer2 = null;
                        }
                        if (i6 != 0) {
                            center = Alignment.INSTANCE.getCenter();
                        }
                        if (i8 != 0) {
                            crop = ContentScale.INSTANCE.getCrop();
                            mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                        } else {
                            mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                            crop = contentScale2;
                        }
                    }
                    alignment2 = center;
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1071821681, i3, -1, "androidx.camera.compose.CameraXViewfinder (CameraXViewfinder.kt:102)");
                    }
                    stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(implementationModeChooseCompatibleMode, composerStartRestartGroup, (i3 >> 6) & 14);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 771537251, "CC(remember):CameraXViewfinder.kt#9igjgp");
                    zChangedInstance = composerStartRestartGroup.changedInstance(surfaceRequest) | composerStartRestartGroup.changed(stateRememberUpdatedState);
                    cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance) {
                        cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(surfaceRequest, stateRememberUpdatedState, null);
                        composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue);
                    } else {
                        cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(surfaceRequest, stateRememberUpdatedState, null);
                        composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    viewfinderArgsCameraXViewfinder$lambda$2 = CameraXViewfinder$lambda$2(SnapshotStateKt.produceState((Object) null, surfaceRequest, (Function2<? super ProduceStateScope<Object>, ? super Continuation<? super Unit>, ? extends Object>) cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue, composerStartRestartGroup, ((i3 << 3) & 112) | 6));
                    if (viewfinderArgsCameraXViewfinder$lambda$2 != null) {
                        composerStartRestartGroup.startReplaceGroup(-1848994216);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*167@8512L26,169@8627L1664,169@8586L1705");
                        stateRememberUpdatedState2 = SnapshotStateKt.rememberUpdatedState(viewfinderArgsCameraXViewfinder$lambda$2, composerStartRestartGroup, 0);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1344843576, "CC(remember):CameraXViewfinder.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(stateRememberUpdatedState2);
                        cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(stateRememberUpdatedState2, null);
                            composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue);
                        } else {
                            cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(stateRememberUpdatedState2, null);
                            composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        surfaceRequestScopeCameraXViewfinder$lambda$3$2 = CameraXViewfinder$lambda$3$2(SnapshotStateKt.produceState(null, (Function2) cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue, composerStartRestartGroup, 6));
                        if (surfaceRequestScopeCameraXViewfinder$lambda$3$2 != null) {
                            composerStartRestartGroup.startReplaceGroup(1261255936);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "*200@10373L34,200@10349L58,208@10771L2895,201@10420L3246");
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 307554365, "CC(remember):CameraXViewfinder.kt#9igjgp");
                            zChanged2 = composerStartRestartGroup.changed(surfaceRequestScopeCameraXViewfinder$lambda$3$2);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged2) {
                                objRememberedValue = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$0$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (DisposableEffectScope) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$0$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (DisposableEffectScope) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            EffectsKt.DisposableEffect(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue, composerStartRestartGroup, 0);
                            ViewfinderSurfaceRequest viewfinderSurfaceRequest110 = surfaceRequestScopeCameraXViewfinder$lambda$3$2.getViewfinderSurfaceRequest();
                            TransformationInfo transformationInfo110 = viewfinderArgsCameraXViewfinder$lambda$2.getTransformationInfo();
                            Modifier modifierFillMaxSize$default110 = SizeKt.fillMaxSize$default(companion, 0.0f, 1, null);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 307569962, "CC(remember):CameraXViewfinder.kt#9igjgp");
                            zChanged3 = composerStartRestartGroup.changed(surfaceRequestScopeCameraXViewfinder$lambda$3$2);
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged3) {
                                objRememberedValue2 = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$1$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (ViewfinderInitScope) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            } else {
                                objRememberedValue2 = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$1$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (ViewfinderInitScope) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ViewfinderKt.Viewfinder(viewfinderSurfaceRequest110, modifierFillMaxSize$default110, transformationInfo110, mutableCoordinateTransformer3, alignment2, crop, (Function1) objRememberedValue2, composerStartRestartGroup, i3 & 523264, 0);
                            composerStartRestartGroup.endReplaceGroup();
                            Unit unit110 = Unit.INSTANCE;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(1261255935);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-1848994217);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = companion;
                    implementationMode2 = implementationModeChooseCompatibleMode;
                    mutableCoordinateTransformer4 = mutableCoordinateTransformer3;
                    alignment3 = alignment2;
                    contentScale3 = crop;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i11 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if ((i2 & 4) != 0) {
                            implementationModeChooseCompatibleMode = CameraImplementationModeCompat.INSTANCE.chooseCompatibleMode(surfaceRequest.getCamera().getCameraInfo());
                            i3 &= -897;
                        } else {
                            implementationModeChooseCompatibleMode = implementationMode;
                        }
                        if (i4 != 0) {
                            mutableCoordinateTransformer2 = null;
                        }
                        if (i6 != 0) {
                            center = Alignment.INSTANCE.getCenter();
                        }
                        if (i8 != 0) {
                            crop = ContentScale.INSTANCE.getCrop();
                            mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                        } else {
                            mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                            crop = contentScale2;
                        }
                    } else {
                        if (i11 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if ((i2 & 4) != 0) {
                            implementationModeChooseCompatibleMode = CameraImplementationModeCompat.INSTANCE.chooseCompatibleMode(surfaceRequest.getCamera().getCameraInfo());
                            i3 &= -897;
                        } else {
                            implementationModeChooseCompatibleMode = implementationMode;
                        }
                        if (i4 != 0) {
                            mutableCoordinateTransformer2 = null;
                        }
                        if (i6 != 0) {
                            center = Alignment.INSTANCE.getCenter();
                        }
                        if (i8 != 0) {
                            crop = ContentScale.INSTANCE.getCrop();
                            mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                        } else {
                            mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                            crop = contentScale2;
                        }
                    }
                    alignment2 = center;
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1071821681, i3, -1, "androidx.camera.compose.CameraXViewfinder (CameraXViewfinder.kt:102)");
                    }
                    stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(implementationModeChooseCompatibleMode, composerStartRestartGroup, (i3 >> 6) & 14);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 771537251, "CC(remember):CameraXViewfinder.kt#9igjgp");
                    zChangedInstance = composerStartRestartGroup.changedInstance(surfaceRequest) | composerStartRestartGroup.changed(stateRememberUpdatedState);
                    cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance) {
                        cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(surfaceRequest, stateRememberUpdatedState, null);
                        composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue);
                    } else {
                        cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(surfaceRequest, stateRememberUpdatedState, null);
                        composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    viewfinderArgsCameraXViewfinder$lambda$2 = CameraXViewfinder$lambda$2(SnapshotStateKt.produceState((Object) null, surfaceRequest, (Function2<? super ProduceStateScope<Object>, ? super Continuation<? super Unit>, ? extends Object>) cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue, composerStartRestartGroup, ((i3 << 3) & 112) | 6));
                    if (viewfinderArgsCameraXViewfinder$lambda$2 != null) {
                        composerStartRestartGroup.startReplaceGroup(-1848994216);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*167@8512L26,169@8627L1664,169@8586L1705");
                        stateRememberUpdatedState2 = SnapshotStateKt.rememberUpdatedState(viewfinderArgsCameraXViewfinder$lambda$2, composerStartRestartGroup, 0);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1344843576, "CC(remember):CameraXViewfinder.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(stateRememberUpdatedState2);
                        cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(stateRememberUpdatedState2, null);
                            composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue);
                        } else {
                            cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(stateRememberUpdatedState2, null);
                            composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        surfaceRequestScopeCameraXViewfinder$lambda$3$2 = CameraXViewfinder$lambda$3$2(SnapshotStateKt.produceState(null, (Function2) cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue, composerStartRestartGroup, 6));
                        if (surfaceRequestScopeCameraXViewfinder$lambda$3$2 != null) {
                            composerStartRestartGroup.startReplaceGroup(1261255936);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "*200@10373L34,200@10349L58,208@10771L2895,201@10420L3246");
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 307554365, "CC(remember):CameraXViewfinder.kt#9igjgp");
                            zChanged2 = composerStartRestartGroup.changed(surfaceRequestScopeCameraXViewfinder$lambda$3$2);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged2) {
                                objRememberedValue = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$0$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (DisposableEffectScope) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$0$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (DisposableEffectScope) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            EffectsKt.DisposableEffect(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue, composerStartRestartGroup, 0);
                            ViewfinderSurfaceRequest viewfinderSurfaceRequest111 = surfaceRequestScopeCameraXViewfinder$lambda$3$2.getViewfinderSurfaceRequest();
                            TransformationInfo transformationInfo111 = viewfinderArgsCameraXViewfinder$lambda$2.getTransformationInfo();
                            Modifier modifierFillMaxSize$default111 = SizeKt.fillMaxSize$default(companion, 0.0f, 1, null);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 307569962, "CC(remember):CameraXViewfinder.kt#9igjgp");
                            zChanged3 = composerStartRestartGroup.changed(surfaceRequestScopeCameraXViewfinder$lambda$3$2);
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged3) {
                                objRememberedValue2 = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$1$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (ViewfinderInitScope) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            } else {
                                objRememberedValue2 = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$1$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (ViewfinderInitScope) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ViewfinderKt.Viewfinder(viewfinderSurfaceRequest111, modifierFillMaxSize$default111, transformationInfo111, mutableCoordinateTransformer3, alignment2, crop, (Function1) objRememberedValue2, composerStartRestartGroup, i3 & 523264, 0);
                            composerStartRestartGroup.endReplaceGroup();
                            Unit unit111 = Unit.INSTANCE;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(1261255935);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-1848994217);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = companion;
                    implementationMode2 = implementationModeChooseCompatibleMode;
                    mutableCoordinateTransformer4 = mutableCoordinateTransformer3;
                    alignment3 = alignment2;
                    contentScale3 = crop;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CameraXViewfinderKt.CameraXViewfinder$lambda$4(surfaceRequest, modifier3, implementationMode2, mutableCoordinateTransformer4, alignment3, contentScale3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            contentScale2 = contentScale;
            if ((74899 & i3) != 74898) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i11 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        implementationModeChooseCompatibleMode = CameraImplementationModeCompat.INSTANCE.chooseCompatibleMode(surfaceRequest.getCamera().getCameraInfo());
                        i3 &= -897;
                    } else {
                        implementationModeChooseCompatibleMode = implementationMode;
                    }
                    if (i4 != 0) {
                        mutableCoordinateTransformer2 = null;
                    }
                    if (i6 != 0) {
                        center = Alignment.INSTANCE.getCenter();
                    }
                    if (i8 != 0) {
                        crop = ContentScale.INSTANCE.getCrop();
                        mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                    } else {
                        mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                        crop = contentScale2;
                    }
                } else {
                    if (i11 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        implementationModeChooseCompatibleMode = CameraImplementationModeCompat.INSTANCE.chooseCompatibleMode(surfaceRequest.getCamera().getCameraInfo());
                        i3 &= -897;
                    } else {
                        implementationModeChooseCompatibleMode = implementationMode;
                    }
                    if (i4 != 0) {
                        mutableCoordinateTransformer2 = null;
                    }
                    if (i6 != 0) {
                        center = Alignment.INSTANCE.getCenter();
                    }
                    if (i8 != 0) {
                        crop = ContentScale.INSTANCE.getCrop();
                        mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                    } else {
                        mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                        crop = contentScale2;
                    }
                }
                alignment2 = center;
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1071821681, i3, -1, "androidx.camera.compose.CameraXViewfinder (CameraXViewfinder.kt:102)");
                }
                stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(implementationModeChooseCompatibleMode, composerStartRestartGroup, (i3 >> 6) & 14);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 771537251, "CC(remember):CameraXViewfinder.kt#9igjgp");
                zChangedInstance = composerStartRestartGroup.changedInstance(surfaceRequest) | composerStartRestartGroup.changed(stateRememberUpdatedState);
                cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance) {
                    cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(surfaceRequest, stateRememberUpdatedState, null);
                    composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue);
                } else {
                    cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(surfaceRequest, stateRememberUpdatedState, null);
                    composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                viewfinderArgsCameraXViewfinder$lambda$2 = CameraXViewfinder$lambda$2(SnapshotStateKt.produceState((Object) null, surfaceRequest, (Function2<? super ProduceStateScope<Object>, ? super Continuation<? super Unit>, ? extends Object>) cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue, composerStartRestartGroup, ((i3 << 3) & 112) | 6));
                if (viewfinderArgsCameraXViewfinder$lambda$2 != null) {
                    composerStartRestartGroup.startReplaceGroup(-1848994216);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*167@8512L26,169@8627L1664,169@8586L1705");
                    stateRememberUpdatedState2 = SnapshotStateKt.rememberUpdatedState(viewfinderArgsCameraXViewfinder$lambda$2, composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1344843576, "CC(remember):CameraXViewfinder.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(stateRememberUpdatedState2);
                    cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(stateRememberUpdatedState2, null);
                        composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue);
                    } else {
                        cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(stateRememberUpdatedState2, null);
                        composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    surfaceRequestScopeCameraXViewfinder$lambda$3$2 = CameraXViewfinder$lambda$3$2(SnapshotStateKt.produceState(null, (Function2) cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue, composerStartRestartGroup, 6));
                    if (surfaceRequestScopeCameraXViewfinder$lambda$3$2 != null) {
                        composerStartRestartGroup.startReplaceGroup(1261255936);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*200@10373L34,200@10349L58,208@10771L2895,201@10420L3246");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 307554365, "CC(remember):CameraXViewfinder.kt#9igjgp");
                        zChanged2 = composerStartRestartGroup.changed(surfaceRequestScopeCameraXViewfinder$lambda$3$2);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged2) {
                            objRememberedValue = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$0$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (DisposableEffectScope) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$0$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (DisposableEffectScope) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        EffectsKt.DisposableEffect(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue, composerStartRestartGroup, 0);
                        ViewfinderSurfaceRequest viewfinderSurfaceRequest112 = surfaceRequestScopeCameraXViewfinder$lambda$3$2.getViewfinderSurfaceRequest();
                        TransformationInfo transformationInfo112 = viewfinderArgsCameraXViewfinder$lambda$2.getTransformationInfo();
                        Modifier modifierFillMaxSize$default112 = SizeKt.fillMaxSize$default(companion, 0.0f, 1, null);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 307569962, "CC(remember):CameraXViewfinder.kt#9igjgp");
                        zChanged3 = composerStartRestartGroup.changed(surfaceRequestScopeCameraXViewfinder$lambda$3$2);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged3) {
                            objRememberedValue2 = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$1$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (ViewfinderInitScope) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$1$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (ViewfinderInitScope) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ViewfinderKt.Viewfinder(viewfinderSurfaceRequest112, modifierFillMaxSize$default112, transformationInfo112, mutableCoordinateTransformer3, alignment2, crop, (Function1) objRememberedValue2, composerStartRestartGroup, i3 & 523264, 0);
                        composerStartRestartGroup.endReplaceGroup();
                        Unit unit112 = Unit.INSTANCE;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(1261255935);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1848994217);
                    composerStartRestartGroup.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = companion;
                implementationMode2 = implementationModeChooseCompatibleMode;
                mutableCoordinateTransformer4 = mutableCoordinateTransformer3;
                alignment3 = alignment2;
                contentScale3 = crop;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i11 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        implementationModeChooseCompatibleMode = CameraImplementationModeCompat.INSTANCE.chooseCompatibleMode(surfaceRequest.getCamera().getCameraInfo());
                        i3 &= -897;
                    } else {
                        implementationModeChooseCompatibleMode = implementationMode;
                    }
                    if (i4 != 0) {
                        mutableCoordinateTransformer2 = null;
                    }
                    if (i6 != 0) {
                        center = Alignment.INSTANCE.getCenter();
                    }
                    if (i8 != 0) {
                        crop = ContentScale.INSTANCE.getCrop();
                        mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                    } else {
                        mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                        crop = contentScale2;
                    }
                } else {
                    if (i11 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        implementationModeChooseCompatibleMode = CameraImplementationModeCompat.INSTANCE.chooseCompatibleMode(surfaceRequest.getCamera().getCameraInfo());
                        i3 &= -897;
                    } else {
                        implementationModeChooseCompatibleMode = implementationMode;
                    }
                    if (i4 != 0) {
                        mutableCoordinateTransformer2 = null;
                    }
                    if (i6 != 0) {
                        center = Alignment.INSTANCE.getCenter();
                    }
                    if (i8 != 0) {
                        crop = ContentScale.INSTANCE.getCrop();
                        mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                    } else {
                        mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                        crop = contentScale2;
                    }
                }
                alignment2 = center;
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1071821681, i3, -1, "androidx.camera.compose.CameraXViewfinder (CameraXViewfinder.kt:102)");
                }
                stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(implementationModeChooseCompatibleMode, composerStartRestartGroup, (i3 >> 6) & 14);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 771537251, "CC(remember):CameraXViewfinder.kt#9igjgp");
                zChangedInstance = composerStartRestartGroup.changedInstance(surfaceRequest) | composerStartRestartGroup.changed(stateRememberUpdatedState);
                cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance) {
                    cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(surfaceRequest, stateRememberUpdatedState, null);
                    composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue);
                } else {
                    cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(surfaceRequest, stateRememberUpdatedState, null);
                    composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                viewfinderArgsCameraXViewfinder$lambda$2 = CameraXViewfinder$lambda$2(SnapshotStateKt.produceState((Object) null, surfaceRequest, (Function2<? super ProduceStateScope<Object>, ? super Continuation<? super Unit>, ? extends Object>) cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue, composerStartRestartGroup, ((i3 << 3) & 112) | 6));
                if (viewfinderArgsCameraXViewfinder$lambda$2 != null) {
                    composerStartRestartGroup.startReplaceGroup(-1848994216);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*167@8512L26,169@8627L1664,169@8586L1705");
                    stateRememberUpdatedState2 = SnapshotStateKt.rememberUpdatedState(viewfinderArgsCameraXViewfinder$lambda$2, composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1344843576, "CC(remember):CameraXViewfinder.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(stateRememberUpdatedState2);
                    cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(stateRememberUpdatedState2, null);
                        composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue);
                    } else {
                        cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(stateRememberUpdatedState2, null);
                        composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    surfaceRequestScopeCameraXViewfinder$lambda$3$2 = CameraXViewfinder$lambda$3$2(SnapshotStateKt.produceState(null, (Function2) cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue, composerStartRestartGroup, 6));
                    if (surfaceRequestScopeCameraXViewfinder$lambda$3$2 != null) {
                        composerStartRestartGroup.startReplaceGroup(1261255936);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*200@10373L34,200@10349L58,208@10771L2895,201@10420L3246");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 307554365, "CC(remember):CameraXViewfinder.kt#9igjgp");
                        zChanged2 = composerStartRestartGroup.changed(surfaceRequestScopeCameraXViewfinder$lambda$3$2);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged2) {
                            objRememberedValue = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$0$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (DisposableEffectScope) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$0$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (DisposableEffectScope) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        EffectsKt.DisposableEffect(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue, composerStartRestartGroup, 0);
                        ViewfinderSurfaceRequest viewfinderSurfaceRequest113 = surfaceRequestScopeCameraXViewfinder$lambda$3$2.getViewfinderSurfaceRequest();
                        TransformationInfo transformationInfo113 = viewfinderArgsCameraXViewfinder$lambda$2.getTransformationInfo();
                        Modifier modifierFillMaxSize$default113 = SizeKt.fillMaxSize$default(companion, 0.0f, 1, null);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 307569962, "CC(remember):CameraXViewfinder.kt#9igjgp");
                        zChanged3 = composerStartRestartGroup.changed(surfaceRequestScopeCameraXViewfinder$lambda$3$2);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged3) {
                            objRememberedValue2 = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$1$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (ViewfinderInitScope) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$1$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (ViewfinderInitScope) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ViewfinderKt.Viewfinder(viewfinderSurfaceRequest113, modifierFillMaxSize$default113, transformationInfo113, mutableCoordinateTransformer3, alignment2, crop, (Function1) objRememberedValue2, composerStartRestartGroup, i3 & 523264, 0);
                        composerStartRestartGroup.endReplaceGroup();
                        Unit unit113 = Unit.INSTANCE;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(1261255935);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1848994217);
                    composerStartRestartGroup.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = companion;
                implementationMode2 = implementationModeChooseCompatibleMode;
                mutableCoordinateTransformer4 = mutableCoordinateTransformer3;
                alignment3 = alignment2;
                contentScale3 = crop;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CameraXViewfinderKt.CameraXViewfinder$lambda$4(surfaceRequest, modifier3, implementationMode2, mutableCoordinateTransformer4, alignment3, contentScale3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        mutableCoordinateTransformer2 = mutableCoordinateTransformer;
        i6 = i2 & 16;
        if (i6 != 0) {
            if ((i & 24576) == 0) {
                center = alignment;
                if (composerStartRestartGroup.changed(center)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i3 |= i7;
            }
            i8 = i2 & 32;
            if (i8 != 0) {
                if ((196608 & i) == 0) {
                    contentScale2 = contentScale;
                    if (composerStartRestartGroup.changed(contentScale2)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i3 |= i9;
                }
                if ((74899 & i3) != 74898) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i11 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if ((i2 & 4) != 0) {
                            implementationModeChooseCompatibleMode = CameraImplementationModeCompat.INSTANCE.chooseCompatibleMode(surfaceRequest.getCamera().getCameraInfo());
                            i3 &= -897;
                        } else {
                            implementationModeChooseCompatibleMode = implementationMode;
                        }
                        if (i4 != 0) {
                            mutableCoordinateTransformer2 = null;
                        }
                        if (i6 != 0) {
                            center = Alignment.INSTANCE.getCenter();
                        }
                        if (i8 != 0) {
                            crop = ContentScale.INSTANCE.getCrop();
                            mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                        } else {
                            mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                            crop = contentScale2;
                        }
                    } else {
                        if (i11 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if ((i2 & 4) != 0) {
                            implementationModeChooseCompatibleMode = CameraImplementationModeCompat.INSTANCE.chooseCompatibleMode(surfaceRequest.getCamera().getCameraInfo());
                            i3 &= -897;
                        } else {
                            implementationModeChooseCompatibleMode = implementationMode;
                        }
                        if (i4 != 0) {
                            mutableCoordinateTransformer2 = null;
                        }
                        if (i6 != 0) {
                            center = Alignment.INSTANCE.getCenter();
                        }
                        if (i8 != 0) {
                            crop = ContentScale.INSTANCE.getCrop();
                            mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                        } else {
                            mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                            crop = contentScale2;
                        }
                    }
                    alignment2 = center;
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1071821681, i3, -1, "androidx.camera.compose.CameraXViewfinder (CameraXViewfinder.kt:102)");
                    }
                    stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(implementationModeChooseCompatibleMode, composerStartRestartGroup, (i3 >> 6) & 14);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 771537251, "CC(remember):CameraXViewfinder.kt#9igjgp");
                    zChangedInstance = composerStartRestartGroup.changedInstance(surfaceRequest) | composerStartRestartGroup.changed(stateRememberUpdatedState);
                    cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance) {
                        cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(surfaceRequest, stateRememberUpdatedState, null);
                        composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue);
                    } else {
                        cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(surfaceRequest, stateRememberUpdatedState, null);
                        composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    viewfinderArgsCameraXViewfinder$lambda$2 = CameraXViewfinder$lambda$2(SnapshotStateKt.produceState((Object) null, surfaceRequest, (Function2<? super ProduceStateScope<Object>, ? super Continuation<? super Unit>, ? extends Object>) cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue, composerStartRestartGroup, ((i3 << 3) & 112) | 6));
                    if (viewfinderArgsCameraXViewfinder$lambda$2 != null) {
                        composerStartRestartGroup.startReplaceGroup(-1848994216);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*167@8512L26,169@8627L1664,169@8586L1705");
                        stateRememberUpdatedState2 = SnapshotStateKt.rememberUpdatedState(viewfinderArgsCameraXViewfinder$lambda$2, composerStartRestartGroup, 0);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1344843576, "CC(remember):CameraXViewfinder.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(stateRememberUpdatedState2);
                        cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(stateRememberUpdatedState2, null);
                            composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue);
                        } else {
                            cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(stateRememberUpdatedState2, null);
                            composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        surfaceRequestScopeCameraXViewfinder$lambda$3$2 = CameraXViewfinder$lambda$3$2(SnapshotStateKt.produceState(null, (Function2) cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue, composerStartRestartGroup, 6));
                        if (surfaceRequestScopeCameraXViewfinder$lambda$3$2 != null) {
                            composerStartRestartGroup.startReplaceGroup(1261255936);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "*200@10373L34,200@10349L58,208@10771L2895,201@10420L3246");
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 307554365, "CC(remember):CameraXViewfinder.kt#9igjgp");
                            zChanged2 = composerStartRestartGroup.changed(surfaceRequestScopeCameraXViewfinder$lambda$3$2);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged2) {
                                objRememberedValue = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$0$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (DisposableEffectScope) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$0$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (DisposableEffectScope) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            EffectsKt.DisposableEffect(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue, composerStartRestartGroup, 0);
                            ViewfinderSurfaceRequest viewfinderSurfaceRequest114 = surfaceRequestScopeCameraXViewfinder$lambda$3$2.getViewfinderSurfaceRequest();
                            TransformationInfo transformationInfo114 = viewfinderArgsCameraXViewfinder$lambda$2.getTransformationInfo();
                            Modifier modifierFillMaxSize$default114 = SizeKt.fillMaxSize$default(companion, 0.0f, 1, null);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 307569962, "CC(remember):CameraXViewfinder.kt#9igjgp");
                            zChanged3 = composerStartRestartGroup.changed(surfaceRequestScopeCameraXViewfinder$lambda$3$2);
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged3) {
                                objRememberedValue2 = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$1$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (ViewfinderInitScope) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            } else {
                                objRememberedValue2 = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$1$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (ViewfinderInitScope) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ViewfinderKt.Viewfinder(viewfinderSurfaceRequest114, modifierFillMaxSize$default114, transformationInfo114, mutableCoordinateTransformer3, alignment2, crop, (Function1) objRememberedValue2, composerStartRestartGroup, i3 & 523264, 0);
                            composerStartRestartGroup.endReplaceGroup();
                            Unit unit114 = Unit.INSTANCE;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(1261255935);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-1848994217);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = companion;
                    implementationMode2 = implementationModeChooseCompatibleMode;
                    mutableCoordinateTransformer4 = mutableCoordinateTransformer3;
                    alignment3 = alignment2;
                    contentScale3 = crop;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i11 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if ((i2 & 4) != 0) {
                            implementationModeChooseCompatibleMode = CameraImplementationModeCompat.INSTANCE.chooseCompatibleMode(surfaceRequest.getCamera().getCameraInfo());
                            i3 &= -897;
                        } else {
                            implementationModeChooseCompatibleMode = implementationMode;
                        }
                        if (i4 != 0) {
                            mutableCoordinateTransformer2 = null;
                        }
                        if (i6 != 0) {
                            center = Alignment.INSTANCE.getCenter();
                        }
                        if (i8 != 0) {
                            crop = ContentScale.INSTANCE.getCrop();
                            mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                        } else {
                            mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                            crop = contentScale2;
                        }
                    } else {
                        if (i11 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if ((i2 & 4) != 0) {
                            implementationModeChooseCompatibleMode = CameraImplementationModeCompat.INSTANCE.chooseCompatibleMode(surfaceRequest.getCamera().getCameraInfo());
                            i3 &= -897;
                        } else {
                            implementationModeChooseCompatibleMode = implementationMode;
                        }
                        if (i4 != 0) {
                            mutableCoordinateTransformer2 = null;
                        }
                        if (i6 != 0) {
                            center = Alignment.INSTANCE.getCenter();
                        }
                        if (i8 != 0) {
                            crop = ContentScale.INSTANCE.getCrop();
                            mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                        } else {
                            mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                            crop = contentScale2;
                        }
                    }
                    alignment2 = center;
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1071821681, i3, -1, "androidx.camera.compose.CameraXViewfinder (CameraXViewfinder.kt:102)");
                    }
                    stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(implementationModeChooseCompatibleMode, composerStartRestartGroup, (i3 >> 6) & 14);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 771537251, "CC(remember):CameraXViewfinder.kt#9igjgp");
                    zChangedInstance = composerStartRestartGroup.changedInstance(surfaceRequest) | composerStartRestartGroup.changed(stateRememberUpdatedState);
                    cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance) {
                        cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(surfaceRequest, stateRememberUpdatedState, null);
                        composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue);
                    } else {
                        cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(surfaceRequest, stateRememberUpdatedState, null);
                        composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    viewfinderArgsCameraXViewfinder$lambda$2 = CameraXViewfinder$lambda$2(SnapshotStateKt.produceState((Object) null, surfaceRequest, (Function2<? super ProduceStateScope<Object>, ? super Continuation<? super Unit>, ? extends Object>) cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue, composerStartRestartGroup, ((i3 << 3) & 112) | 6));
                    if (viewfinderArgsCameraXViewfinder$lambda$2 != null) {
                        composerStartRestartGroup.startReplaceGroup(-1848994216);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*167@8512L26,169@8627L1664,169@8586L1705");
                        stateRememberUpdatedState2 = SnapshotStateKt.rememberUpdatedState(viewfinderArgsCameraXViewfinder$lambda$2, composerStartRestartGroup, 0);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1344843576, "CC(remember):CameraXViewfinder.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(stateRememberUpdatedState2);
                        cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(stateRememberUpdatedState2, null);
                            composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue);
                        } else {
                            cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(stateRememberUpdatedState2, null);
                            composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        surfaceRequestScopeCameraXViewfinder$lambda$3$2 = CameraXViewfinder$lambda$3$2(SnapshotStateKt.produceState(null, (Function2) cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue, composerStartRestartGroup, 6));
                        if (surfaceRequestScopeCameraXViewfinder$lambda$3$2 != null) {
                            composerStartRestartGroup.startReplaceGroup(1261255936);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "*200@10373L34,200@10349L58,208@10771L2895,201@10420L3246");
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 307554365, "CC(remember):CameraXViewfinder.kt#9igjgp");
                            zChanged2 = composerStartRestartGroup.changed(surfaceRequestScopeCameraXViewfinder$lambda$3$2);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged2) {
                                objRememberedValue = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$0$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (DisposableEffectScope) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$0$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (DisposableEffectScope) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            EffectsKt.DisposableEffect(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue, composerStartRestartGroup, 0);
                            ViewfinderSurfaceRequest viewfinderSurfaceRequest115 = surfaceRequestScopeCameraXViewfinder$lambda$3$2.getViewfinderSurfaceRequest();
                            TransformationInfo transformationInfo115 = viewfinderArgsCameraXViewfinder$lambda$2.getTransformationInfo();
                            Modifier modifierFillMaxSize$default115 = SizeKt.fillMaxSize$default(companion, 0.0f, 1, null);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 307569962, "CC(remember):CameraXViewfinder.kt#9igjgp");
                            zChanged3 = composerStartRestartGroup.changed(surfaceRequestScopeCameraXViewfinder$lambda$3$2);
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged3) {
                                objRememberedValue2 = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$1$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (ViewfinderInitScope) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            } else {
                                objRememberedValue2 = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$1$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (ViewfinderInitScope) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ViewfinderKt.Viewfinder(viewfinderSurfaceRequest115, modifierFillMaxSize$default115, transformationInfo115, mutableCoordinateTransformer3, alignment2, crop, (Function1) objRememberedValue2, composerStartRestartGroup, i3 & 523264, 0);
                            composerStartRestartGroup.endReplaceGroup();
                            Unit unit115 = Unit.INSTANCE;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(1261255935);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-1848994217);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = companion;
                    implementationMode2 = implementationModeChooseCompatibleMode;
                    mutableCoordinateTransformer4 = mutableCoordinateTransformer3;
                    alignment3 = alignment2;
                    contentScale3 = crop;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CameraXViewfinderKt.CameraXViewfinder$lambda$4(surfaceRequest, modifier3, implementationMode2, mutableCoordinateTransformer4, alignment3, contentScale3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            contentScale2 = contentScale;
            if ((74899 & i3) != 74898) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i11 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        implementationModeChooseCompatibleMode = CameraImplementationModeCompat.INSTANCE.chooseCompatibleMode(surfaceRequest.getCamera().getCameraInfo());
                        i3 &= -897;
                    } else {
                        implementationModeChooseCompatibleMode = implementationMode;
                    }
                    if (i4 != 0) {
                        mutableCoordinateTransformer2 = null;
                    }
                    if (i6 != 0) {
                        center = Alignment.INSTANCE.getCenter();
                    }
                    if (i8 != 0) {
                        crop = ContentScale.INSTANCE.getCrop();
                        mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                    } else {
                        mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                        crop = contentScale2;
                    }
                } else {
                    if (i11 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        implementationModeChooseCompatibleMode = CameraImplementationModeCompat.INSTANCE.chooseCompatibleMode(surfaceRequest.getCamera().getCameraInfo());
                        i3 &= -897;
                    } else {
                        implementationModeChooseCompatibleMode = implementationMode;
                    }
                    if (i4 != 0) {
                        mutableCoordinateTransformer2 = null;
                    }
                    if (i6 != 0) {
                        center = Alignment.INSTANCE.getCenter();
                    }
                    if (i8 != 0) {
                        crop = ContentScale.INSTANCE.getCrop();
                        mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                    } else {
                        mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                        crop = contentScale2;
                    }
                }
                alignment2 = center;
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1071821681, i3, -1, "androidx.camera.compose.CameraXViewfinder (CameraXViewfinder.kt:102)");
                }
                stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(implementationModeChooseCompatibleMode, composerStartRestartGroup, (i3 >> 6) & 14);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 771537251, "CC(remember):CameraXViewfinder.kt#9igjgp");
                zChangedInstance = composerStartRestartGroup.changedInstance(surfaceRequest) | composerStartRestartGroup.changed(stateRememberUpdatedState);
                cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance) {
                    cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(surfaceRequest, stateRememberUpdatedState, null);
                    composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue);
                } else {
                    cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(surfaceRequest, stateRememberUpdatedState, null);
                    composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                viewfinderArgsCameraXViewfinder$lambda$2 = CameraXViewfinder$lambda$2(SnapshotStateKt.produceState((Object) null, surfaceRequest, (Function2<? super ProduceStateScope<Object>, ? super Continuation<? super Unit>, ? extends Object>) cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue, composerStartRestartGroup, ((i3 << 3) & 112) | 6));
                if (viewfinderArgsCameraXViewfinder$lambda$2 != null) {
                    composerStartRestartGroup.startReplaceGroup(-1848994216);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*167@8512L26,169@8627L1664,169@8586L1705");
                    stateRememberUpdatedState2 = SnapshotStateKt.rememberUpdatedState(viewfinderArgsCameraXViewfinder$lambda$2, composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1344843576, "CC(remember):CameraXViewfinder.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(stateRememberUpdatedState2);
                    cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(stateRememberUpdatedState2, null);
                        composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue);
                    } else {
                        cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(stateRememberUpdatedState2, null);
                        composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    surfaceRequestScopeCameraXViewfinder$lambda$3$2 = CameraXViewfinder$lambda$3$2(SnapshotStateKt.produceState(null, (Function2) cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue, composerStartRestartGroup, 6));
                    if (surfaceRequestScopeCameraXViewfinder$lambda$3$2 != null) {
                        composerStartRestartGroup.startReplaceGroup(1261255936);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*200@10373L34,200@10349L58,208@10771L2895,201@10420L3246");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 307554365, "CC(remember):CameraXViewfinder.kt#9igjgp");
                        zChanged2 = composerStartRestartGroup.changed(surfaceRequestScopeCameraXViewfinder$lambda$3$2);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged2) {
                            objRememberedValue = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$0$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (DisposableEffectScope) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$0$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (DisposableEffectScope) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        EffectsKt.DisposableEffect(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue, composerStartRestartGroup, 0);
                        ViewfinderSurfaceRequest viewfinderSurfaceRequest116 = surfaceRequestScopeCameraXViewfinder$lambda$3$2.getViewfinderSurfaceRequest();
                        TransformationInfo transformationInfo116 = viewfinderArgsCameraXViewfinder$lambda$2.getTransformationInfo();
                        Modifier modifierFillMaxSize$default116 = SizeKt.fillMaxSize$default(companion, 0.0f, 1, null);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 307569962, "CC(remember):CameraXViewfinder.kt#9igjgp");
                        zChanged3 = composerStartRestartGroup.changed(surfaceRequestScopeCameraXViewfinder$lambda$3$2);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged3) {
                            objRememberedValue2 = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$1$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (ViewfinderInitScope) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$1$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (ViewfinderInitScope) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ViewfinderKt.Viewfinder(viewfinderSurfaceRequest116, modifierFillMaxSize$default116, transformationInfo116, mutableCoordinateTransformer3, alignment2, crop, (Function1) objRememberedValue2, composerStartRestartGroup, i3 & 523264, 0);
                        composerStartRestartGroup.endReplaceGroup();
                        Unit unit116 = Unit.INSTANCE;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(1261255935);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1848994217);
                    composerStartRestartGroup.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = companion;
                implementationMode2 = implementationModeChooseCompatibleMode;
                mutableCoordinateTransformer4 = mutableCoordinateTransformer3;
                alignment3 = alignment2;
                contentScale3 = crop;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i11 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        implementationModeChooseCompatibleMode = CameraImplementationModeCompat.INSTANCE.chooseCompatibleMode(surfaceRequest.getCamera().getCameraInfo());
                        i3 &= -897;
                    } else {
                        implementationModeChooseCompatibleMode = implementationMode;
                    }
                    if (i4 != 0) {
                        mutableCoordinateTransformer2 = null;
                    }
                    if (i6 != 0) {
                        center = Alignment.INSTANCE.getCenter();
                    }
                    if (i8 != 0) {
                        crop = ContentScale.INSTANCE.getCrop();
                        mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                    } else {
                        mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                        crop = contentScale2;
                    }
                } else {
                    if (i11 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        implementationModeChooseCompatibleMode = CameraImplementationModeCompat.INSTANCE.chooseCompatibleMode(surfaceRequest.getCamera().getCameraInfo());
                        i3 &= -897;
                    } else {
                        implementationModeChooseCompatibleMode = implementationMode;
                    }
                    if (i4 != 0) {
                        mutableCoordinateTransformer2 = null;
                    }
                    if (i6 != 0) {
                        center = Alignment.INSTANCE.getCenter();
                    }
                    if (i8 != 0) {
                        crop = ContentScale.INSTANCE.getCrop();
                        mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                    } else {
                        mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                        crop = contentScale2;
                    }
                }
                alignment2 = center;
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1071821681, i3, -1, "androidx.camera.compose.CameraXViewfinder (CameraXViewfinder.kt:102)");
                }
                stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(implementationModeChooseCompatibleMode, composerStartRestartGroup, (i3 >> 6) & 14);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 771537251, "CC(remember):CameraXViewfinder.kt#9igjgp");
                zChangedInstance = composerStartRestartGroup.changedInstance(surfaceRequest) | composerStartRestartGroup.changed(stateRememberUpdatedState);
                cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance) {
                    cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(surfaceRequest, stateRememberUpdatedState, null);
                    composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue);
                } else {
                    cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(surfaceRequest, stateRememberUpdatedState, null);
                    composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                viewfinderArgsCameraXViewfinder$lambda$2 = CameraXViewfinder$lambda$2(SnapshotStateKt.produceState((Object) null, surfaceRequest, (Function2<? super ProduceStateScope<Object>, ? super Continuation<? super Unit>, ? extends Object>) cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue, composerStartRestartGroup, ((i3 << 3) & 112) | 6));
                if (viewfinderArgsCameraXViewfinder$lambda$2 != null) {
                    composerStartRestartGroup.startReplaceGroup(-1848994216);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*167@8512L26,169@8627L1664,169@8586L1705");
                    stateRememberUpdatedState2 = SnapshotStateKt.rememberUpdatedState(viewfinderArgsCameraXViewfinder$lambda$2, composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1344843576, "CC(remember):CameraXViewfinder.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(stateRememberUpdatedState2);
                    cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(stateRememberUpdatedState2, null);
                        composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue);
                    } else {
                        cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(stateRememberUpdatedState2, null);
                        composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    surfaceRequestScopeCameraXViewfinder$lambda$3$2 = CameraXViewfinder$lambda$3$2(SnapshotStateKt.produceState(null, (Function2) cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue, composerStartRestartGroup, 6));
                    if (surfaceRequestScopeCameraXViewfinder$lambda$3$2 != null) {
                        composerStartRestartGroup.startReplaceGroup(1261255936);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*200@10373L34,200@10349L58,208@10771L2895,201@10420L3246");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 307554365, "CC(remember):CameraXViewfinder.kt#9igjgp");
                        zChanged2 = composerStartRestartGroup.changed(surfaceRequestScopeCameraXViewfinder$lambda$3$2);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged2) {
                            objRememberedValue = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$0$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (DisposableEffectScope) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$0$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (DisposableEffectScope) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        EffectsKt.DisposableEffect(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue, composerStartRestartGroup, 0);
                        ViewfinderSurfaceRequest viewfinderSurfaceRequest117 = surfaceRequestScopeCameraXViewfinder$lambda$3$2.getViewfinderSurfaceRequest();
                        TransformationInfo transformationInfo117 = viewfinderArgsCameraXViewfinder$lambda$2.getTransformationInfo();
                        Modifier modifierFillMaxSize$default117 = SizeKt.fillMaxSize$default(companion, 0.0f, 1, null);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 307569962, "CC(remember):CameraXViewfinder.kt#9igjgp");
                        zChanged3 = composerStartRestartGroup.changed(surfaceRequestScopeCameraXViewfinder$lambda$3$2);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged3) {
                            objRememberedValue2 = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$1$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (ViewfinderInitScope) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$1$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (ViewfinderInitScope) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ViewfinderKt.Viewfinder(viewfinderSurfaceRequest117, modifierFillMaxSize$default117, transformationInfo117, mutableCoordinateTransformer3, alignment2, crop, (Function1) objRememberedValue2, composerStartRestartGroup, i3 & 523264, 0);
                        composerStartRestartGroup.endReplaceGroup();
                        Unit unit117 = Unit.INSTANCE;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(1261255935);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1848994217);
                    composerStartRestartGroup.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = companion;
                implementationMode2 = implementationModeChooseCompatibleMode;
                mutableCoordinateTransformer4 = mutableCoordinateTransformer3;
                alignment3 = alignment2;
                contentScale3 = crop;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CameraXViewfinderKt.CameraXViewfinder$lambda$4(surfaceRequest, modifier3, implementationMode2, mutableCoordinateTransformer4, alignment3, contentScale3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        center = alignment;
        i8 = i2 & 32;
        if (i8 != 0) {
            if ((196608 & i) == 0) {
                contentScale2 = contentScale;
                if (composerStartRestartGroup.changed(contentScale2)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i3 |= i9;
            }
            if ((74899 & i3) != 74898) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i11 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        implementationModeChooseCompatibleMode = CameraImplementationModeCompat.INSTANCE.chooseCompatibleMode(surfaceRequest.getCamera().getCameraInfo());
                        i3 &= -897;
                    } else {
                        implementationModeChooseCompatibleMode = implementationMode;
                    }
                    if (i4 != 0) {
                        mutableCoordinateTransformer2 = null;
                    }
                    if (i6 != 0) {
                        center = Alignment.INSTANCE.getCenter();
                    }
                    if (i8 != 0) {
                        crop = ContentScale.INSTANCE.getCrop();
                        mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                    } else {
                        mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                        crop = contentScale2;
                    }
                } else {
                    if (i11 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        implementationModeChooseCompatibleMode = CameraImplementationModeCompat.INSTANCE.chooseCompatibleMode(surfaceRequest.getCamera().getCameraInfo());
                        i3 &= -897;
                    } else {
                        implementationModeChooseCompatibleMode = implementationMode;
                    }
                    if (i4 != 0) {
                        mutableCoordinateTransformer2 = null;
                    }
                    if (i6 != 0) {
                        center = Alignment.INSTANCE.getCenter();
                    }
                    if (i8 != 0) {
                        crop = ContentScale.INSTANCE.getCrop();
                        mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                    } else {
                        mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                        crop = contentScale2;
                    }
                }
                alignment2 = center;
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1071821681, i3, -1, "androidx.camera.compose.CameraXViewfinder (CameraXViewfinder.kt:102)");
                }
                stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(implementationModeChooseCompatibleMode, composerStartRestartGroup, (i3 >> 6) & 14);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 771537251, "CC(remember):CameraXViewfinder.kt#9igjgp");
                zChangedInstance = composerStartRestartGroup.changedInstance(surfaceRequest) | composerStartRestartGroup.changed(stateRememberUpdatedState);
                cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance) {
                    cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(surfaceRequest, stateRememberUpdatedState, null);
                    composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue);
                } else {
                    cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(surfaceRequest, stateRememberUpdatedState, null);
                    composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                viewfinderArgsCameraXViewfinder$lambda$2 = CameraXViewfinder$lambda$2(SnapshotStateKt.produceState((Object) null, surfaceRequest, (Function2<? super ProduceStateScope<Object>, ? super Continuation<? super Unit>, ? extends Object>) cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue, composerStartRestartGroup, ((i3 << 3) & 112) | 6));
                if (viewfinderArgsCameraXViewfinder$lambda$2 != null) {
                    composerStartRestartGroup.startReplaceGroup(-1848994216);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*167@8512L26,169@8627L1664,169@8586L1705");
                    stateRememberUpdatedState2 = SnapshotStateKt.rememberUpdatedState(viewfinderArgsCameraXViewfinder$lambda$2, composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1344843576, "CC(remember):CameraXViewfinder.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(stateRememberUpdatedState2);
                    cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(stateRememberUpdatedState2, null);
                        composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue);
                    } else {
                        cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(stateRememberUpdatedState2, null);
                        composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    surfaceRequestScopeCameraXViewfinder$lambda$3$2 = CameraXViewfinder$lambda$3$2(SnapshotStateKt.produceState(null, (Function2) cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue, composerStartRestartGroup, 6));
                    if (surfaceRequestScopeCameraXViewfinder$lambda$3$2 != null) {
                        composerStartRestartGroup.startReplaceGroup(1261255936);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*200@10373L34,200@10349L58,208@10771L2895,201@10420L3246");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 307554365, "CC(remember):CameraXViewfinder.kt#9igjgp");
                        zChanged2 = composerStartRestartGroup.changed(surfaceRequestScopeCameraXViewfinder$lambda$3$2);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged2) {
                            objRememberedValue = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$0$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (DisposableEffectScope) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$0$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (DisposableEffectScope) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        EffectsKt.DisposableEffect(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue, composerStartRestartGroup, 0);
                        ViewfinderSurfaceRequest viewfinderSurfaceRequest118 = surfaceRequestScopeCameraXViewfinder$lambda$3$2.getViewfinderSurfaceRequest();
                        TransformationInfo transformationInfo118 = viewfinderArgsCameraXViewfinder$lambda$2.getTransformationInfo();
                        Modifier modifierFillMaxSize$default118 = SizeKt.fillMaxSize$default(companion, 0.0f, 1, null);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 307569962, "CC(remember):CameraXViewfinder.kt#9igjgp");
                        zChanged3 = composerStartRestartGroup.changed(surfaceRequestScopeCameraXViewfinder$lambda$3$2);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged3) {
                            objRememberedValue2 = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$1$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (ViewfinderInitScope) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$1$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (ViewfinderInitScope) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ViewfinderKt.Viewfinder(viewfinderSurfaceRequest118, modifierFillMaxSize$default118, transformationInfo118, mutableCoordinateTransformer3, alignment2, crop, (Function1) objRememberedValue2, composerStartRestartGroup, i3 & 523264, 0);
                        composerStartRestartGroup.endReplaceGroup();
                        Unit unit118 = Unit.INSTANCE;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(1261255935);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1848994217);
                    composerStartRestartGroup.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = companion;
                implementationMode2 = implementationModeChooseCompatibleMode;
                mutableCoordinateTransformer4 = mutableCoordinateTransformer3;
                alignment3 = alignment2;
                contentScale3 = crop;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i11 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        implementationModeChooseCompatibleMode = CameraImplementationModeCompat.INSTANCE.chooseCompatibleMode(surfaceRequest.getCamera().getCameraInfo());
                        i3 &= -897;
                    } else {
                        implementationModeChooseCompatibleMode = implementationMode;
                    }
                    if (i4 != 0) {
                        mutableCoordinateTransformer2 = null;
                    }
                    if (i6 != 0) {
                        center = Alignment.INSTANCE.getCenter();
                    }
                    if (i8 != 0) {
                        crop = ContentScale.INSTANCE.getCrop();
                        mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                    } else {
                        mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                        crop = contentScale2;
                    }
                } else {
                    if (i11 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        implementationModeChooseCompatibleMode = CameraImplementationModeCompat.INSTANCE.chooseCompatibleMode(surfaceRequest.getCamera().getCameraInfo());
                        i3 &= -897;
                    } else {
                        implementationModeChooseCompatibleMode = implementationMode;
                    }
                    if (i4 != 0) {
                        mutableCoordinateTransformer2 = null;
                    }
                    if (i6 != 0) {
                        center = Alignment.INSTANCE.getCenter();
                    }
                    if (i8 != 0) {
                        crop = ContentScale.INSTANCE.getCrop();
                        mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                    } else {
                        mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                        crop = contentScale2;
                    }
                }
                alignment2 = center;
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1071821681, i3, -1, "androidx.camera.compose.CameraXViewfinder (CameraXViewfinder.kt:102)");
                }
                stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(implementationModeChooseCompatibleMode, composerStartRestartGroup, (i3 >> 6) & 14);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 771537251, "CC(remember):CameraXViewfinder.kt#9igjgp");
                zChangedInstance = composerStartRestartGroup.changedInstance(surfaceRequest) | composerStartRestartGroup.changed(stateRememberUpdatedState);
                cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance) {
                    cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(surfaceRequest, stateRememberUpdatedState, null);
                    composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue);
                } else {
                    cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(surfaceRequest, stateRememberUpdatedState, null);
                    composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                viewfinderArgsCameraXViewfinder$lambda$2 = CameraXViewfinder$lambda$2(SnapshotStateKt.produceState((Object) null, surfaceRequest, (Function2<? super ProduceStateScope<Object>, ? super Continuation<? super Unit>, ? extends Object>) cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue, composerStartRestartGroup, ((i3 << 3) & 112) | 6));
                if (viewfinderArgsCameraXViewfinder$lambda$2 != null) {
                    composerStartRestartGroup.startReplaceGroup(-1848994216);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*167@8512L26,169@8627L1664,169@8586L1705");
                    stateRememberUpdatedState2 = SnapshotStateKt.rememberUpdatedState(viewfinderArgsCameraXViewfinder$lambda$2, composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1344843576, "CC(remember):CameraXViewfinder.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(stateRememberUpdatedState2);
                    cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(stateRememberUpdatedState2, null);
                        composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue);
                    } else {
                        cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(stateRememberUpdatedState2, null);
                        composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    surfaceRequestScopeCameraXViewfinder$lambda$3$2 = CameraXViewfinder$lambda$3$2(SnapshotStateKt.produceState(null, (Function2) cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue, composerStartRestartGroup, 6));
                    if (surfaceRequestScopeCameraXViewfinder$lambda$3$2 != null) {
                        composerStartRestartGroup.startReplaceGroup(1261255936);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*200@10373L34,200@10349L58,208@10771L2895,201@10420L3246");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 307554365, "CC(remember):CameraXViewfinder.kt#9igjgp");
                        zChanged2 = composerStartRestartGroup.changed(surfaceRequestScopeCameraXViewfinder$lambda$3$2);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged2) {
                            objRememberedValue = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$0$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (DisposableEffectScope) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$0$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (DisposableEffectScope) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        EffectsKt.DisposableEffect(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue, composerStartRestartGroup, 0);
                        ViewfinderSurfaceRequest viewfinderSurfaceRequest119 = surfaceRequestScopeCameraXViewfinder$lambda$3$2.getViewfinderSurfaceRequest();
                        TransformationInfo transformationInfo119 = viewfinderArgsCameraXViewfinder$lambda$2.getTransformationInfo();
                        Modifier modifierFillMaxSize$default119 = SizeKt.fillMaxSize$default(companion, 0.0f, 1, null);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 307569962, "CC(remember):CameraXViewfinder.kt#9igjgp");
                        zChanged3 = composerStartRestartGroup.changed(surfaceRequestScopeCameraXViewfinder$lambda$3$2);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged3) {
                            objRememberedValue2 = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$1$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (ViewfinderInitScope) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        } else {
                            objRememberedValue2 = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$1$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (ViewfinderInitScope) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ViewfinderKt.Viewfinder(viewfinderSurfaceRequest119, modifierFillMaxSize$default119, transformationInfo119, mutableCoordinateTransformer3, alignment2, crop, (Function1) objRememberedValue2, composerStartRestartGroup, i3 & 523264, 0);
                        composerStartRestartGroup.endReplaceGroup();
                        Unit unit119 = Unit.INSTANCE;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(1261255935);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1848994217);
                    composerStartRestartGroup.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = companion;
                implementationMode2 = implementationModeChooseCompatibleMode;
                mutableCoordinateTransformer4 = mutableCoordinateTransformer3;
                alignment3 = alignment2;
                contentScale3 = crop;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CameraXViewfinderKt.CameraXViewfinder$lambda$4(surfaceRequest, modifier3, implementationMode2, mutableCoordinateTransformer4, alignment3, contentScale3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        contentScale2 = contentScale;
        if ((74899 & i3) != 74898) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i11 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if ((i2 & 4) != 0) {
                    implementationModeChooseCompatibleMode = CameraImplementationModeCompat.INSTANCE.chooseCompatibleMode(surfaceRequest.getCamera().getCameraInfo());
                    i3 &= -897;
                } else {
                    implementationModeChooseCompatibleMode = implementationMode;
                }
                if (i4 != 0) {
                    mutableCoordinateTransformer2 = null;
                }
                if (i6 != 0) {
                    center = Alignment.INSTANCE.getCenter();
                }
                if (i8 != 0) {
                    crop = ContentScale.INSTANCE.getCrop();
                    mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                } else {
                    mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                    crop = contentScale2;
                }
            } else {
                if (i11 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if ((i2 & 4) != 0) {
                    implementationModeChooseCompatibleMode = CameraImplementationModeCompat.INSTANCE.chooseCompatibleMode(surfaceRequest.getCamera().getCameraInfo());
                    i3 &= -897;
                } else {
                    implementationModeChooseCompatibleMode = implementationMode;
                }
                if (i4 != 0) {
                    mutableCoordinateTransformer2 = null;
                }
                if (i6 != 0) {
                    center = Alignment.INSTANCE.getCenter();
                }
                if (i8 != 0) {
                    crop = ContentScale.INSTANCE.getCrop();
                    mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                } else {
                    mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                    crop = contentScale2;
                }
            }
            alignment2 = center;
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1071821681, i3, -1, "androidx.camera.compose.CameraXViewfinder (CameraXViewfinder.kt:102)");
            }
            stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(implementationModeChooseCompatibleMode, composerStartRestartGroup, (i3 >> 6) & 14);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 771537251, "CC(remember):CameraXViewfinder.kt#9igjgp");
            zChangedInstance = composerStartRestartGroup.changedInstance(surfaceRequest) | composerStartRestartGroup.changed(stateRememberUpdatedState);
            cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChangedInstance) {
                cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(surfaceRequest, stateRememberUpdatedState, null);
                composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue);
            } else {
                cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(surfaceRequest, stateRememberUpdatedState, null);
                composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            viewfinderArgsCameraXViewfinder$lambda$2 = CameraXViewfinder$lambda$2(SnapshotStateKt.produceState((Object) null, surfaceRequest, (Function2<? super ProduceStateScope<Object>, ? super Continuation<? super Unit>, ? extends Object>) cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue, composerStartRestartGroup, ((i3 << 3) & 112) | 6));
            if (viewfinderArgsCameraXViewfinder$lambda$2 != null) {
                composerStartRestartGroup.startReplaceGroup(-1848994216);
                ComposerKt.sourceInformation(composerStartRestartGroup, "*167@8512L26,169@8627L1664,169@8586L1705");
                stateRememberUpdatedState2 = SnapshotStateKt.rememberUpdatedState(viewfinderArgsCameraXViewfinder$lambda$2, composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1344843576, "CC(remember):CameraXViewfinder.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(stateRememberUpdatedState2);
                cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(stateRememberUpdatedState2, null);
                    composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue);
                } else {
                    cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(stateRememberUpdatedState2, null);
                    composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                surfaceRequestScopeCameraXViewfinder$lambda$3$2 = CameraXViewfinder$lambda$3$2(SnapshotStateKt.produceState(null, (Function2) cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue, composerStartRestartGroup, 6));
                if (surfaceRequestScopeCameraXViewfinder$lambda$3$2 != null) {
                    composerStartRestartGroup.startReplaceGroup(1261255936);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*200@10373L34,200@10349L58,208@10771L2895,201@10420L3246");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 307554365, "CC(remember):CameraXViewfinder.kt#9igjgp");
                    zChanged2 = composerStartRestartGroup.changed(surfaceRequestScopeCameraXViewfinder$lambda$3$2);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2) {
                        objRememberedValue = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$0$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (DisposableEffectScope) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$0$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (DisposableEffectScope) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    EffectsKt.DisposableEffect(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue, composerStartRestartGroup, 0);
                    ViewfinderSurfaceRequest viewfinderSurfaceRequest1110 = surfaceRequestScopeCameraXViewfinder$lambda$3$2.getViewfinderSurfaceRequest();
                    TransformationInfo transformationInfo1110 = viewfinderArgsCameraXViewfinder$lambda$2.getTransformationInfo();
                    Modifier modifierFillMaxSize$default1110 = SizeKt.fillMaxSize$default(companion, 0.0f, 1, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 307569962, "CC(remember):CameraXViewfinder.kt#9igjgp");
                    zChanged3 = composerStartRestartGroup.changed(surfaceRequestScopeCameraXViewfinder$lambda$3$2);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged3) {
                        objRememberedValue2 = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$1$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (ViewfinderInitScope) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$1$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (ViewfinderInitScope) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ViewfinderKt.Viewfinder(viewfinderSurfaceRequest1110, modifierFillMaxSize$default1110, transformationInfo1110, mutableCoordinateTransformer3, alignment2, crop, (Function1) objRememberedValue2, composerStartRestartGroup, i3 & 523264, 0);
                    composerStartRestartGroup.endReplaceGroup();
                    Unit unit1110 = Unit.INSTANCE;
                } else {
                    composerStartRestartGroup.startReplaceGroup(1261255935);
                    composerStartRestartGroup.endReplaceGroup();
                }
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-1848994217);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = companion;
            implementationMode2 = implementationModeChooseCompatibleMode;
            mutableCoordinateTransformer4 = mutableCoordinateTransformer3;
            alignment3 = alignment2;
            contentScale3 = crop;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i11 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if ((i2 & 4) != 0) {
                    implementationModeChooseCompatibleMode = CameraImplementationModeCompat.INSTANCE.chooseCompatibleMode(surfaceRequest.getCamera().getCameraInfo());
                    i3 &= -897;
                } else {
                    implementationModeChooseCompatibleMode = implementationMode;
                }
                if (i4 != 0) {
                    mutableCoordinateTransformer2 = null;
                }
                if (i6 != 0) {
                    center = Alignment.INSTANCE.getCenter();
                }
                if (i8 != 0) {
                    crop = ContentScale.INSTANCE.getCrop();
                    mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                } else {
                    mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                    crop = contentScale2;
                }
            } else {
                if (i11 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if ((i2 & 4) != 0) {
                    implementationModeChooseCompatibleMode = CameraImplementationModeCompat.INSTANCE.chooseCompatibleMode(surfaceRequest.getCamera().getCameraInfo());
                    i3 &= -897;
                } else {
                    implementationModeChooseCompatibleMode = implementationMode;
                }
                if (i4 != 0) {
                    mutableCoordinateTransformer2 = null;
                }
                if (i6 != 0) {
                    center = Alignment.INSTANCE.getCenter();
                }
                if (i8 != 0) {
                    crop = ContentScale.INSTANCE.getCrop();
                    mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                } else {
                    mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                    crop = contentScale2;
                }
            }
            alignment2 = center;
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1071821681, i3, -1, "androidx.camera.compose.CameraXViewfinder (CameraXViewfinder.kt:102)");
            }
            stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(implementationModeChooseCompatibleMode, composerStartRestartGroup, (i3 >> 6) & 14);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 771537251, "CC(remember):CameraXViewfinder.kt#9igjgp");
            zChangedInstance = composerStartRestartGroup.changedInstance(surfaceRequest) | composerStartRestartGroup.changed(stateRememberUpdatedState);
            cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChangedInstance) {
                cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(surfaceRequest, stateRememberUpdatedState, null);
                composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue);
            } else {
                cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1(surfaceRequest, stateRememberUpdatedState, null);
                composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            viewfinderArgsCameraXViewfinder$lambda$2 = CameraXViewfinder$lambda$2(SnapshotStateKt.produceState((Object) null, surfaceRequest, (Function2<? super ProduceStateScope<Object>, ? super Continuation<? super Unit>, ? extends Object>) cameraXViewfinderKt$CameraXViewfinder$viewfinderArgs$2$1RememberedValue, composerStartRestartGroup, ((i3 << 3) & 112) | 6));
            if (viewfinderArgsCameraXViewfinder$lambda$2 != null) {
                composerStartRestartGroup.startReplaceGroup(-1848994216);
                ComposerKt.sourceInformation(composerStartRestartGroup, "*167@8512L26,169@8627L1664,169@8586L1705");
                stateRememberUpdatedState2 = SnapshotStateKt.rememberUpdatedState(viewfinderArgsCameraXViewfinder$lambda$2, composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1344843576, "CC(remember):CameraXViewfinder.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(stateRememberUpdatedState2);
                cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(stateRememberUpdatedState2, null);
                    composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue);
                } else {
                    cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue = new CameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1(stateRememberUpdatedState2, null);
                    composerStartRestartGroup.updateRememberedValue(cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                surfaceRequestScopeCameraXViewfinder$lambda$3$2 = CameraXViewfinder$lambda$3$2(SnapshotStateKt.produceState(null, (Function2) cameraXViewfinderKt$CameraXViewfinder$1$surfaceRequestScope$2$1RememberedValue, composerStartRestartGroup, 6));
                if (surfaceRequestScopeCameraXViewfinder$lambda$3$2 != null) {
                    composerStartRestartGroup.startReplaceGroup(1261255936);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*200@10373L34,200@10349L58,208@10771L2895,201@10420L3246");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 307554365, "CC(remember):CameraXViewfinder.kt#9igjgp");
                    zChanged2 = composerStartRestartGroup.changed(surfaceRequestScopeCameraXViewfinder$lambda$3$2);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2) {
                        objRememberedValue = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$0$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (DisposableEffectScope) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$0$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (DisposableEffectScope) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    EffectsKt.DisposableEffect(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue, composerStartRestartGroup, 0);
                    ViewfinderSurfaceRequest viewfinderSurfaceRequest1111 = surfaceRequestScopeCameraXViewfinder$lambda$3$2.getViewfinderSurfaceRequest();
                    TransformationInfo transformationInfo1111 = viewfinderArgsCameraXViewfinder$lambda$2.getTransformationInfo();
                    Modifier modifierFillMaxSize$default1111 = SizeKt.fillMaxSize$default(companion, 0.0f, 1, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 307569962, "CC(remember):CameraXViewfinder.kt#9igjgp");
                    zChanged3 = composerStartRestartGroup.changed(surfaceRequestScopeCameraXViewfinder$lambda$3$2);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged3) {
                        objRememberedValue2 = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$1$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (ViewfinderInitScope) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new Function1() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return CameraXViewfinderKt.CameraXViewfinder$lambda$3$3$1$0(surfaceRequestScopeCameraXViewfinder$lambda$3$2, (ViewfinderInitScope) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ViewfinderKt.Viewfinder(viewfinderSurfaceRequest1111, modifierFillMaxSize$default1111, transformationInfo1111, mutableCoordinateTransformer3, alignment2, crop, (Function1) objRememberedValue2, composerStartRestartGroup, i3 & 523264, 0);
                    composerStartRestartGroup.endReplaceGroup();
                    Unit unit1111 = Unit.INSTANCE;
                } else {
                    composerStartRestartGroup.startReplaceGroup(1261255935);
                    composerStartRestartGroup.endReplaceGroup();
                }
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-1848994217);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = companion;
            implementationMode2 = implementationModeChooseCompatibleMode;
            mutableCoordinateTransformer4 = mutableCoordinateTransformer3;
            alignment3 = alignment2;
            contentScale3 = crop;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.camera.compose.CameraXViewfinderKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CameraXViewfinderKt.CameraXViewfinder$lambda$4(surfaceRequest, modifier3, implementationMode2, mutableCoordinateTransformer4, alignment3, contentScale3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CameraXViewfinder$lambda$3$3$1$0(SurfaceRequestScope surfaceRequestScope, ViewfinderInitScope viewfinderInitScope) {
        viewfinderInitScope.onSurfaceSession(new CameraXViewfinderKt$CameraXViewfinder$1$1$2$1$1(surfaceRequestScope, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean canSupport(SurfaceRequestScope surfaceRequestScope, SurfaceRequest surfaceRequest, ImplementationMode implementationMode) {
        return surfaceRequestScope != null && surfaceRequestScope.canSupport(surfaceRequest, implementationMode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult CameraXViewfinder$lambda$3$3$0$0(final SurfaceRequestScope surfaceRequestScope, DisposableEffectScope disposableEffectScope) {
        return new DisposableEffectResult() { // from class: androidx.camera.compose.CameraXViewfinderKt$CameraXViewfinder$lambda$3$3$0$0$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                surfaceRequestScope.complete();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ViewfinderArgs CameraXViewfinder$lambda$3$0(State<ViewfinderArgs> state) {
        return state.getValue();
    }

    private static final SurfaceRequestScope CameraXViewfinder$lambda$3$2(State<SurfaceRequestScope> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImplementationMode CameraXViewfinder$lambda$0(State<? extends ImplementationMode> state) {
        return state.getValue();
    }

    private static final ViewfinderArgs CameraXViewfinder$lambda$2(State<ViewfinderArgs> state) {
        return state.getValue();
    }
}
