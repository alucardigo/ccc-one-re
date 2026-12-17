package androidx.camera.viewfinder.compose.internal;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.AndroidMatrixConversions_androidKt;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ViewfinderEmbeddedExternalSurface.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\r\u0010\u0002\u001a\u00020\u0003H\u0003¢\u0006\u0002\u0010\u0004\u001aR\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00060\u0010¢\u0006\u0002\b\u0012H\u0001¢\u0006\u0004\b\u0013\u0010\u0014\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"TAG", "", "rememberViewfinderEmbeddedExternalSurfaceState", "Landroidx/camera/viewfinder/compose/internal/ViewfinderEmbeddedExternalSurfaceState;", "(Landroidx/compose/runtime/Composer;I)Landroidx/camera/viewfinder/compose/internal/ViewfinderEmbeddedExternalSurfaceState;", "ViewfinderEmbeddedExternalSurface", "", "modifier", "Landroidx/compose/ui/Modifier;", "isOpaque", "", "surfaceSize", "Landroidx/compose/ui/unit/IntSize;", "transform", "Landroidx/compose/ui/graphics/Matrix;", "onInit", "Lkotlin/Function1;", "Landroidx/camera/viewfinder/compose/internal/ViewfinderExternalSurfaceScope;", "Lkotlin/ExtensionFunctionType;", "ViewfinderEmbeddedExternalSurface-sv6N_fY", "(Landroidx/compose/ui/Modifier;ZJ[FLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "viewfinder-compose"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ViewfinderEmbeddedExternalSurfaceKt {
    private static final String TAG = "VfEmbeddedSurface";

    static final Unit ViewfinderEmbeddedExternalSurface_sv6N_fY$lambda$3(Modifier modifier, boolean z, long j, float[] fArr, Function1 function1, int i, int i2, Composer composer, int i3) {
        m1176ViewfinderEmbeddedExternalSurfacesv6N_fY(modifier, z, j, fArr, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final ViewfinderEmbeddedExternalSurfaceState rememberViewfinderEmbeddedExternalSurfaceState(Composer composer, int i) {
        ComposerKt.sourceInformationMarkerStart(composer, 1362770328, "C(rememberViewfinderEmbeddedExternalSurfaceState)131@4520L24,132@4556L58:ViewfinderEmbeddedExternalSurface.kt#pwkz60");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1362770328, i, -1, "androidx.camera.viewfinder.compose.internal.rememberViewfinderEmbeddedExternalSurfaceState (ViewfinderEmbeddedExternalSurface.kt:130)");
        }
        ComposerKt.sourceInformationMarkerStart(composer, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
        ComposerKt.sourceInformationMarkerStart(composer, -954367824, "CC(remember):Effects.kt#9igjgp");
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composer));
            composer.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
            objRememberedValue = compositionScopedCoroutineScopeCanceller;
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, -342735182, "CC(remember):ViewfinderEmbeddedExternalSurface.kt#9igjgp");
        Object objRememberedValue2 = composer.rememberedValue();
        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new ViewfinderEmbeddedExternalSurfaceState(coroutineScope);
            composer.updateRememberedValue(objRememberedValue2);
        }
        ViewfinderEmbeddedExternalSurfaceState viewfinderEmbeddedExternalSurfaceState = (ViewfinderEmbeddedExternalSurfaceState) objRememberedValue2;
        ComposerKt.sourceInformationMarkerEnd(composer);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return viewfinderEmbeddedExternalSurfaceState;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0171  */
    /* JADX WARN: Code duplicated, block: B:104:0x0173  */
    /* JADX WARN: Code duplicated, block: B:108:0x017c  */
    /* JADX WARN: Code duplicated, block: B:111:0x0181  */
    /* JADX WARN: Code duplicated, block: B:112:0x0186  */
    /* JADX WARN: Code duplicated, block: B:115:0x0192  */
    /* JADX WARN: Code duplicated, block: B:119:0x019e  */
    /* JADX WARN: Code duplicated, block: B:122:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:126:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0050  */
    /* JADX WARN: Code duplicated, block: B:31:0x005e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0062  */
    /* JADX WARN: Code duplicated, block: B:36:0x0068  */
    /* JADX WARN: Code duplicated, block: B:37:0x006b  */
    /* JADX WARN: Code duplicated, block: B:39:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x0071  */
    /* JADX WARN: Code duplicated, block: B:41:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x007d  */
    /* JADX WARN: Code duplicated, block: B:45:0x0080  */
    /* JADX WARN: Code duplicated, block: B:49:0x0089  */
    /* JADX WARN: Code duplicated, block: B:51:0x0091  */
    /* JADX WARN: Code duplicated, block: B:52:0x0094  */
    /* JADX WARN: Code duplicated, block: B:54:0x0099  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:75:0x00da  */
    /* JADX WARN: Code duplicated, block: B:78:0x00df  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:81:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:84:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:87:0x011a  */
    /* JADX WARN: Code duplicated, block: B:90:0x0138  */
    /* JADX WARN: Code duplicated, block: B:92:0x0140  */
    /* JADX WARN: Code duplicated, block: B:95:0x0159  */
    /* JADX WARN: Code duplicated, block: B:97:0x015f  */
    /* JADX WARN: Instruction removed from duplicated block: B:61:0x00b2, please report this as an issue */
    /* JADX INFO: renamed from: ViewfinderEmbeddedExternalSurface-sv6N_fY, reason: not valid java name */
    public static final void m1176ViewfinderEmbeddedExternalSurfacesv6N_fY(Modifier modifier, boolean z, long j, final float[] fArr, final Function1<? super ViewfinderExternalSurfaceScope, Unit> function1, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        boolean z2;
        long jM9600getZeroYbymL2g;
        int i4;
        Matrix matrixM6829boximpl;
        int i5;
        Function1<? super ViewfinderExternalSurfaceScope, Unit> function2;
        Modifier.Companion companion;
        final boolean z3;
        final ViewfinderEmbeddedExternalSurfaceState viewfinderEmbeddedExternalSurfaceStateRememberViewfinderEmbeddedExternalSurfaceState;
        Object objRememberedValue;
        boolean zChangedInstance;
        Object objRememberedValue2;
        boolean z4;
        Matrix matrixM6829boximpl2;
        boolean zChangedInstance2;
        Object objRememberedValue3;
        final long j2;
        final Modifier modifier3;
        final long j3;
        final boolean z5;
        final float[] fArr2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        int i6;
        int i7;
        Composer composerStartRestartGroup = composer.startRestartGroup(1813075079);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(ViewfinderEmbeddedExternalSurface)P(1!1,3:c#ui.unit.IntSize,4:c#ui.graphics.Matrix)155@5560L48,158@5645L336,168@6030L310,176@6359L640,157@5614L1392:ViewfinderEmbeddedExternalSurface.kt#pwkz60");
        int i8 = i2 & 1;
        if (i8 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerStartRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        int i9 = i2 & 2;
        if (i9 == 0) {
            if ((i & 48) == 0) {
                z2 = z;
                i3 |= composerStartRestartGroup.changed(z2) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                jM9600getZeroYbymL2g = j;
                if ((i2 & 4) == 0 || !composerStartRestartGroup.changed(jM9600getZeroYbymL2g)) {
                    i7 = 128;
                } else {
                    i7 = 256;
                }
                i3 |= i7;
            } else {
                jM9600getZeroYbymL2g = j;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                if (fArr != null) {
                    matrixM6829boximpl = Matrix.m6829boximpl(fArr);
                } else {
                    matrixM6829boximpl = null;
                }
                if (composerStartRestartGroup.changedInstance(matrixM6829boximpl)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            if ((i & 24576) == 0) {
                function2 = function1;
                if (composerStartRestartGroup.changedInstance(function2)) {
                    i6 = 16384;
                } else {
                    i6 = 8192;
                }
                i3 |= i6;
            } else {
                function2 = function1;
            }
            if ((i3 & 9363) != 9362 && composerStartRestartGroup.getSkipping()) {
                composerStartRestartGroup.skipToGroupEnd();
                fArr2 = fArr;
                modifier3 = modifier2;
                z5 = z2;
                j3 = jM9600getZeroYbymL2g;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                    if (i8 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i9 != 0) {
                        z2 = true;
                    }
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                        jM9600getZeroYbymL2g = IntSize.INSTANCE.m9600getZeroYbymL2g();
                    }
                    if (i4 != 0) {
                        z3 = z2;
                        fArr = null;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1813075079, i3, -1, "androidx.camera.viewfinder.compose.internal.ViewfinderEmbeddedExternalSurface (ViewfinderEmbeddedExternalSurface.kt:154)");
                    }
                    viewfinderEmbeddedExternalSurfaceStateRememberViewfinderEmbeddedExternalSurfaceState = rememberViewfinderEmbeddedExternalSurfaceState(composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1391560169, "CC(remember):ViewfinderEmbeddedExternalSurface.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function1() { // from class: androidx.camera.viewfinder.compose.internal.ViewfinderEmbeddedExternalSurfaceKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ViewfinderEmbeddedExternalSurfaceKt.ViewfinderEmbeddedExternalSurface_sv6N_fY$lambda$0$0((Context) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    Function1 function3 = (Function1) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1391547875, "CC(remember):ViewfinderEmbeddedExternalSurface.kt#9igjgp");
                    zChangedInstance = composerStartRestartGroup.changedInstance(viewfinderEmbeddedExternalSurfaceStateRememberViewfinderEmbeddedExternalSurfaceState);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: androidx.camera.viewfinder.compose.internal.ViewfinderEmbeddedExternalSurfaceKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ViewfinderEmbeddedExternalSurfaceKt.ViewfinderEmbeddedExternalSurface_sv6N_fY$lambda$1$0(viewfinderEmbeddedExternalSurfaceStateRememberViewfinderEmbeddedExternalSurfaceState, (ViewfinderEmbeddedExternalSurfaceKt$ViewfinderEmbeddedExternalSurface$1$1$1) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    Function1 function4 = (Function1) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1391537017, "CC(remember):ViewfinderEmbeddedExternalSurface.kt#9igjgp");
                    boolean zChangedInstance3 = ((((i3 & 896) ^ 384) <= 256 && composerStartRestartGroup.changed(jM9600getZeroYbymL2g)) || (i3 & 384) == 256) | composerStartRestartGroup.changedInstance(viewfinderEmbeddedExternalSurfaceStateRememberViewfinderEmbeddedExternalSurfaceState);
                    if ((57344 & i3) == 16384) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    boolean z6 = zChangedInstance3 | z4 | ((i3 & 112) == 32);
                    if (fArr != null) {
                        matrixM6829boximpl2 = Matrix.m6829boximpl(fArr);
                    } else {
                        matrixM6829boximpl2 = null;
                    }
                    zChangedInstance2 = z6 | composerStartRestartGroup.changedInstance(matrixM6829boximpl2);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        j2 = jM9600getZeroYbymL2g;
                        final Function1<? super ViewfinderExternalSurfaceScope, Unit> function5 = function2;
                        objRememberedValue3 = new Function1() { // from class: androidx.camera.viewfinder.compose.internal.ViewfinderEmbeddedExternalSurfaceKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ViewfinderEmbeddedExternalSurfaceKt.ViewfinderEmbeddedExternalSurface_sv6N_fY$lambda$2$0(j2, viewfinderEmbeddedExternalSurfaceStateRememberViewfinderEmbeddedExternalSurfaceState, function5, z3, fArr, (ViewfinderEmbeddedExternalSurfaceKt$ViewfinderEmbeddedExternalSurface$1$1$1) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        j2 = jM9600getZeroYbymL2g;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Modifier modifier4 = companion;
                    AndroidView_androidKt.AndroidView(function3, modifier4, function4, null, (Function1) objRememberedValue3, composerStartRestartGroup, ((i3 << 3) & 112) | 6, 8);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier4;
                    j3 = j2;
                    z5 = z3;
                    fArr2 = fArr;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                    }
                    companion = modifier2;
                }
                z3 = z2;
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1813075079, i3, -1, "androidx.camera.viewfinder.compose.internal.ViewfinderEmbeddedExternalSurface (ViewfinderEmbeddedExternalSurface.kt:154)");
                }
                viewfinderEmbeddedExternalSurfaceStateRememberViewfinderEmbeddedExternalSurfaceState = rememberViewfinderEmbeddedExternalSurfaceState(composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1391560169, "CC(remember):ViewfinderEmbeddedExternalSurface.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: androidx.camera.viewfinder.compose.internal.ViewfinderEmbeddedExternalSurfaceKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ViewfinderEmbeddedExternalSurfaceKt.ViewfinderEmbeddedExternalSurface_sv6N_fY$lambda$0$0((Context) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                Function1 function6 = (Function1) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1391547875, "CC(remember):ViewfinderEmbeddedExternalSurface.kt#9igjgp");
                zChangedInstance = composerStartRestartGroup.changedInstance(viewfinderEmbeddedExternalSurfaceStateRememberViewfinderEmbeddedExternalSurfaceState);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance) {
                    objRememberedValue2 = new Function1() { // from class: androidx.camera.viewfinder.compose.internal.ViewfinderEmbeddedExternalSurfaceKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ViewfinderEmbeddedExternalSurfaceKt.ViewfinderEmbeddedExternalSurface_sv6N_fY$lambda$1$0(viewfinderEmbeddedExternalSurfaceStateRememberViewfinderEmbeddedExternalSurfaceState, (ViewfinderEmbeddedExternalSurfaceKt$ViewfinderEmbeddedExternalSurface$1$1$1) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new Function1() { // from class: androidx.camera.viewfinder.compose.internal.ViewfinderEmbeddedExternalSurfaceKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ViewfinderEmbeddedExternalSurfaceKt.ViewfinderEmbeddedExternalSurface_sv6N_fY$lambda$1$0(viewfinderEmbeddedExternalSurfaceStateRememberViewfinderEmbeddedExternalSurfaceState, (ViewfinderEmbeddedExternalSurfaceKt$ViewfinderEmbeddedExternalSurface$1$1$1) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                Function1 function7 = (Function1) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1391537017, "CC(remember):ViewfinderEmbeddedExternalSurface.kt#9igjgp");
                boolean zChangedInstance4 = ((((i3 & 896) ^ 384) <= 256 && composerStartRestartGroup.changed(jM9600getZeroYbymL2g)) || (i3 & 384) == 256) | composerStartRestartGroup.changedInstance(viewfinderEmbeddedExternalSurfaceStateRememberViewfinderEmbeddedExternalSurfaceState);
                if ((57344 & i3) == 16384) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z7 = zChangedInstance4 | z4 | ((i3 & 112) == 32);
                if (fArr != null) {
                    matrixM6829boximpl2 = Matrix.m6829boximpl(fArr);
                } else {
                    matrixM6829boximpl2 = null;
                }
                zChangedInstance2 = z7 | composerStartRestartGroup.changedInstance(matrixM6829boximpl2);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance2) {
                    j2 = jM9600getZeroYbymL2g;
                    final Function1 function8 = function2;
                    objRememberedValue3 = new Function1() { // from class: androidx.camera.viewfinder.compose.internal.ViewfinderEmbeddedExternalSurfaceKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ViewfinderEmbeddedExternalSurfaceKt.ViewfinderEmbeddedExternalSurface_sv6N_fY$lambda$2$0(j2, viewfinderEmbeddedExternalSurfaceStateRememberViewfinderEmbeddedExternalSurfaceState, function8, z3, fArr, (ViewfinderEmbeddedExternalSurfaceKt$ViewfinderEmbeddedExternalSurface$1$1$1) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    j2 = jM9600getZeroYbymL2g;
                    final Function1 function9 = function2;
                    objRememberedValue3 = new Function1() { // from class: androidx.camera.viewfinder.compose.internal.ViewfinderEmbeddedExternalSurfaceKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ViewfinderEmbeddedExternalSurfaceKt.ViewfinderEmbeddedExternalSurface_sv6N_fY$lambda$2$0(j2, viewfinderEmbeddedExternalSurfaceStateRememberViewfinderEmbeddedExternalSurfaceState, function9, z3, fArr, (ViewfinderEmbeddedExternalSurfaceKt$ViewfinderEmbeddedExternalSurface$1$1$1) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifier5 = companion;
                AndroidView_androidKt.AndroidView(function6, modifier5, function7, null, (Function1) objRememberedValue3, composerStartRestartGroup, ((i3 << 3) & 112) | 6, 8);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier5;
                j3 = j2;
                z5 = z3;
                fArr2 = fArr;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.camera.viewfinder.compose.internal.ViewfinderEmbeddedExternalSurfaceKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ViewfinderEmbeddedExternalSurfaceKt.ViewfinderEmbeddedExternalSurface_sv6N_fY$lambda$3(modifier3, z5, j3, fArr2, function1, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        z2 = z;
        if ((i & 384) == 0) {
            jM9600getZeroYbymL2g = j;
            if ((i2 & 4) == 0) {
                i7 = 128;
            } else {
                i7 = 128;
            }
            i3 |= i7;
        } else {
            jM9600getZeroYbymL2g = j;
        }
        i4 = i2 & 8;
        if (i4 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            if (fArr != null) {
                matrixM6829boximpl = Matrix.m6829boximpl(fArr);
            } else {
                matrixM6829boximpl = null;
            }
            if (composerStartRestartGroup.changedInstance(matrixM6829boximpl)) {
                i5 = 2048;
            } else {
                i5 = 1024;
            }
            i3 |= i5;
        }
        if ((i & 24576) == 0) {
            function2 = function1;
            if (composerStartRestartGroup.changedInstance(function2)) {
                i6 = 16384;
            } else {
                i6 = 8192;
            }
            i3 |= i6;
        } else {
            function2 = function1;
        }
        if ((i3 & 9363) != 9362) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i8 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i9 != 0) {
                    z2 = true;
                }
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                    jM9600getZeroYbymL2g = IntSize.INSTANCE.m9600getZeroYbymL2g();
                }
                if (i4 != 0) {
                    z3 = z2;
                    fArr = null;
                } else {
                    z3 = z2;
                }
            } else {
                if (i8 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i9 != 0) {
                    z2 = true;
                }
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                    jM9600getZeroYbymL2g = IntSize.INSTANCE.m9600getZeroYbymL2g();
                }
                if (i4 != 0) {
                    z3 = z2;
                    fArr = null;
                } else {
                    z3 = z2;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1813075079, i3, -1, "androidx.camera.viewfinder.compose.internal.ViewfinderEmbeddedExternalSurface (ViewfinderEmbeddedExternalSurface.kt:154)");
            }
            viewfinderEmbeddedExternalSurfaceStateRememberViewfinderEmbeddedExternalSurfaceState = rememberViewfinderEmbeddedExternalSurfaceState(composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1391560169, "CC(remember):ViewfinderEmbeddedExternalSurface.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: androidx.camera.viewfinder.compose.internal.ViewfinderEmbeddedExternalSurfaceKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ViewfinderEmbeddedExternalSurfaceKt.ViewfinderEmbeddedExternalSurface_sv6N_fY$lambda$0$0((Context) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function1 function10 = (Function1) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1391547875, "CC(remember):ViewfinderEmbeddedExternalSurface.kt#9igjgp");
            zChangedInstance = composerStartRestartGroup.changedInstance(viewfinderEmbeddedExternalSurfaceStateRememberViewfinderEmbeddedExternalSurfaceState);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (!zChangedInstance) {
                objRememberedValue2 = new Function1() { // from class: androidx.camera.viewfinder.compose.internal.ViewfinderEmbeddedExternalSurfaceKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ViewfinderEmbeddedExternalSurfaceKt.ViewfinderEmbeddedExternalSurface_sv6N_fY$lambda$1$0(viewfinderEmbeddedExternalSurfaceStateRememberViewfinderEmbeddedExternalSurfaceState, (ViewfinderEmbeddedExternalSurfaceKt$ViewfinderEmbeddedExternalSurface$1$1$1) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = new Function1() { // from class: androidx.camera.viewfinder.compose.internal.ViewfinderEmbeddedExternalSurfaceKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ViewfinderEmbeddedExternalSurfaceKt.ViewfinderEmbeddedExternalSurface_sv6N_fY$lambda$1$0(viewfinderEmbeddedExternalSurfaceStateRememberViewfinderEmbeddedExternalSurfaceState, (ViewfinderEmbeddedExternalSurfaceKt$ViewfinderEmbeddedExternalSurface$1$1$1) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            Function1 function11 = (Function1) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1391537017, "CC(remember):ViewfinderEmbeddedExternalSurface.kt#9igjgp");
            boolean zChangedInstance5 = ((((i3 & 896) ^ 384) <= 256 && composerStartRestartGroup.changed(jM9600getZeroYbymL2g)) || (i3 & 384) == 256) | composerStartRestartGroup.changedInstance(viewfinderEmbeddedExternalSurfaceStateRememberViewfinderEmbeddedExternalSurfaceState);
            if ((57344 & i3) == 16384) {
                z4 = true;
            } else {
                z4 = false;
            }
            boolean z8 = zChangedInstance5 | z4 | ((i3 & 112) == 32);
            if (fArr != null) {
                matrixM6829boximpl2 = Matrix.m6829boximpl(fArr);
            } else {
                matrixM6829boximpl2 = null;
            }
            zChangedInstance2 = z8 | composerStartRestartGroup.changedInstance(matrixM6829boximpl2);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2) {
                j2 = jM9600getZeroYbymL2g;
                final Function1 function12 = function2;
                objRememberedValue3 = new Function1() { // from class: androidx.camera.viewfinder.compose.internal.ViewfinderEmbeddedExternalSurfaceKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ViewfinderEmbeddedExternalSurfaceKt.ViewfinderEmbeddedExternalSurface_sv6N_fY$lambda$2$0(j2, viewfinderEmbeddedExternalSurfaceStateRememberViewfinderEmbeddedExternalSurfaceState, function12, z3, fArr, (ViewfinderEmbeddedExternalSurfaceKt$ViewfinderEmbeddedExternalSurface$1$1$1) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            } else {
                j2 = jM9600getZeroYbymL2g;
                final Function1 function13 = function2;
                objRememberedValue3 = new Function1() { // from class: androidx.camera.viewfinder.compose.internal.ViewfinderEmbeddedExternalSurfaceKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ViewfinderEmbeddedExternalSurfaceKt.ViewfinderEmbeddedExternalSurface_sv6N_fY$lambda$2$0(j2, viewfinderEmbeddedExternalSurfaceStateRememberViewfinderEmbeddedExternalSurfaceState, function13, z3, fArr, (ViewfinderEmbeddedExternalSurfaceKt$ViewfinderEmbeddedExternalSurface$1$1$1) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifier6 = companion;
            AndroidView_androidKt.AndroidView(function10, modifier6, function11, null, (Function1) objRememberedValue3, composerStartRestartGroup, ((i3 << 3) & 112) | 6, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier6;
            j3 = j2;
            z5 = z3;
            fArr2 = fArr;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i8 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i9 != 0) {
                    z2 = true;
                }
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                    jM9600getZeroYbymL2g = IntSize.INSTANCE.m9600getZeroYbymL2g();
                }
                if (i4 != 0) {
                    z3 = z2;
                    fArr = null;
                } else {
                    z3 = z2;
                }
            } else {
                if (i8 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i9 != 0) {
                    z2 = true;
                }
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                    jM9600getZeroYbymL2g = IntSize.INSTANCE.m9600getZeroYbymL2g();
                }
                if (i4 != 0) {
                    z3 = z2;
                    fArr = null;
                } else {
                    z3 = z2;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1813075079, i3, -1, "androidx.camera.viewfinder.compose.internal.ViewfinderEmbeddedExternalSurface (ViewfinderEmbeddedExternalSurface.kt:154)");
            }
            viewfinderEmbeddedExternalSurfaceStateRememberViewfinderEmbeddedExternalSurfaceState = rememberViewfinderEmbeddedExternalSurfaceState(composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1391560169, "CC(remember):ViewfinderEmbeddedExternalSurface.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: androidx.camera.viewfinder.compose.internal.ViewfinderEmbeddedExternalSurfaceKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ViewfinderEmbeddedExternalSurfaceKt.ViewfinderEmbeddedExternalSurface_sv6N_fY$lambda$0$0((Context) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function1 function14 = (Function1) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1391547875, "CC(remember):ViewfinderEmbeddedExternalSurface.kt#9igjgp");
            zChangedInstance = composerStartRestartGroup.changedInstance(viewfinderEmbeddedExternalSurfaceStateRememberViewfinderEmbeddedExternalSurfaceState);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (!zChangedInstance) {
                objRememberedValue2 = new Function1() { // from class: androidx.camera.viewfinder.compose.internal.ViewfinderEmbeddedExternalSurfaceKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ViewfinderEmbeddedExternalSurfaceKt.ViewfinderEmbeddedExternalSurface_sv6N_fY$lambda$1$0(viewfinderEmbeddedExternalSurfaceStateRememberViewfinderEmbeddedExternalSurfaceState, (ViewfinderEmbeddedExternalSurfaceKt$ViewfinderEmbeddedExternalSurface$1$1$1) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = new Function1() { // from class: androidx.camera.viewfinder.compose.internal.ViewfinderEmbeddedExternalSurfaceKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ViewfinderEmbeddedExternalSurfaceKt.ViewfinderEmbeddedExternalSurface_sv6N_fY$lambda$1$0(viewfinderEmbeddedExternalSurfaceStateRememberViewfinderEmbeddedExternalSurfaceState, (ViewfinderEmbeddedExternalSurfaceKt$ViewfinderEmbeddedExternalSurface$1$1$1) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            Function1 function15 = (Function1) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1391537017, "CC(remember):ViewfinderEmbeddedExternalSurface.kt#9igjgp");
            boolean zChangedInstance6 = ((((i3 & 896) ^ 384) <= 256 && composerStartRestartGroup.changed(jM9600getZeroYbymL2g)) || (i3 & 384) == 256) | composerStartRestartGroup.changedInstance(viewfinderEmbeddedExternalSurfaceStateRememberViewfinderEmbeddedExternalSurfaceState);
            if ((57344 & i3) == 16384) {
                z4 = true;
            } else {
                z4 = false;
            }
            boolean z9 = zChangedInstance6 | z4 | ((i3 & 112) == 32);
            if (fArr != null) {
                matrixM6829boximpl2 = Matrix.m6829boximpl(fArr);
            } else {
                matrixM6829boximpl2 = null;
            }
            zChangedInstance2 = z9 | composerStartRestartGroup.changedInstance(matrixM6829boximpl2);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2) {
                j2 = jM9600getZeroYbymL2g;
                final Function1 function16 = function2;
                objRememberedValue3 = new Function1() { // from class: androidx.camera.viewfinder.compose.internal.ViewfinderEmbeddedExternalSurfaceKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ViewfinderEmbeddedExternalSurfaceKt.ViewfinderEmbeddedExternalSurface_sv6N_fY$lambda$2$0(j2, viewfinderEmbeddedExternalSurfaceStateRememberViewfinderEmbeddedExternalSurfaceState, function16, z3, fArr, (ViewfinderEmbeddedExternalSurfaceKt$ViewfinderEmbeddedExternalSurface$1$1$1) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            } else {
                j2 = jM9600getZeroYbymL2g;
                final Function1 function17 = function2;
                objRememberedValue3 = new Function1() { // from class: androidx.camera.viewfinder.compose.internal.ViewfinderEmbeddedExternalSurfaceKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ViewfinderEmbeddedExternalSurfaceKt.ViewfinderEmbeddedExternalSurface_sv6N_fY$lambda$2$0(j2, viewfinderEmbeddedExternalSurfaceStateRememberViewfinderEmbeddedExternalSurfaceState, function17, z3, fArr, (ViewfinderEmbeddedExternalSurfaceKt$ViewfinderEmbeddedExternalSurface$1$1$1) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifier7 = companion;
            AndroidView_androidKt.AndroidView(function14, modifier7, function15, null, (Function1) objRememberedValue3, composerStartRestartGroup, ((i3 << 3) & 112) | 6, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier7;
            j3 = j2;
            z5 = z3;
            fArr2 = fArr;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.camera.viewfinder.compose.internal.ViewfinderEmbeddedExternalSurfaceKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ViewfinderEmbeddedExternalSurfaceKt.ViewfinderEmbeddedExternalSurface_sv6N_fY$lambda$3(modifier3, z5, j3, fArr2, function1, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.camera.viewfinder.compose.internal.ViewfinderEmbeddedExternalSurfaceKt$ViewfinderEmbeddedExternalSurface$1$1$1] */
    public static final ViewfinderEmbeddedExternalSurfaceKt$ViewfinderEmbeddedExternalSurface$1$1$1 ViewfinderEmbeddedExternalSurface_sv6N_fY$lambda$0$0(final Context context) {
        return new TextureView(context) { // from class: androidx.camera.viewfinder.compose.internal.ViewfinderEmbeddedExternalSurfaceKt$ViewfinderEmbeddedExternalSurface$1$1$1
            @Override // android.view.TextureView, android.view.View
            protected void onAttachedToWindow() {
                super.onAttachedToWindow();
                TextureView.SurfaceTextureListener surfaceTextureListener = getSurfaceTextureListener();
                ViewfinderEmbeddedExternalSurfaceState viewfinderEmbeddedExternalSurfaceState = surfaceTextureListener instanceof ViewfinderEmbeddedExternalSurfaceState ? (ViewfinderEmbeddedExternalSurfaceState) surfaceTextureListener : null;
                if (viewfinderEmbeddedExternalSurfaceState != null) {
                    viewfinderEmbeddedExternalSurfaceState.tryReattachViewfinderSurfaceHolder(this);
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ViewfinderEmbeddedExternalSurface_sv6N_fY$lambda$1$0(ViewfinderEmbeddedExternalSurfaceState viewfinderEmbeddedExternalSurfaceState, ViewfinderEmbeddedExternalSurfaceKt$ViewfinderEmbeddedExternalSurface$1$1$1 viewfinderEmbeddedExternalSurfaceKt$ViewfinderEmbeddedExternalSurface$1$1$1) {
        ViewfinderEmbeddedExternalSurfaceHolder viewfinderSurfaceHolder;
        TextureView.SurfaceTextureListener surfaceTextureListener = viewfinderEmbeddedExternalSurfaceKt$ViewfinderEmbeddedExternalSurface$1$1$1.getSurfaceTextureListener();
        if ((surfaceTextureListener instanceof ViewfinderEmbeddedExternalSurfaceState ? (ViewfinderEmbeddedExternalSurfaceState) surfaceTextureListener : null) != null && (viewfinderSurfaceHolder = viewfinderEmbeddedExternalSurfaceState.getViewfinderSurfaceHolder()) != null) {
            viewfinderSurfaceHolder.detach();
        }
        viewfinderEmbeddedExternalSurfaceKt$ViewfinderEmbeddedExternalSurface$1$1$1.setSurfaceTextureListener(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ViewfinderEmbeddedExternalSurface_sv6N_fY$lambda$2$0(long j, ViewfinderEmbeddedExternalSurfaceState viewfinderEmbeddedExternalSurfaceState, Function1 function1, boolean z, float[] fArr, ViewfinderEmbeddedExternalSurfaceKt$ViewfinderEmbeddedExternalSurface$1$1$1 viewfinderEmbeddedExternalSurfaceKt$ViewfinderEmbeddedExternalSurface$1$1$1) {
        android.graphics.Matrix matrix;
        SurfaceTexture surfaceTexture;
        if (!IntSize.m9593equalsimpl0(j, IntSize.INSTANCE.m9600getZeroYbymL2g()) && (surfaceTexture = viewfinderEmbeddedExternalSurfaceKt$ViewfinderEmbeddedExternalSurface$1$1$1.getSurfaceTexture()) != null) {
            surfaceTexture.setDefaultBufferSize(IntSize.m9595getWidthimpl(j), IntSize.m9594getHeightimpl(j));
        }
        viewfinderEmbeddedExternalSurfaceState.m1178setSurfaceSizeozmzZPI(j);
        if (viewfinderEmbeddedExternalSurfaceKt$ViewfinderEmbeddedExternalSurface$1$1$1.getSurfaceTextureListener() != viewfinderEmbeddedExternalSurfaceState) {
            function1.invoke(viewfinderEmbeddedExternalSurfaceState);
            viewfinderEmbeddedExternalSurfaceKt$ViewfinderEmbeddedExternalSurface$1$1$1.setSurfaceTextureListener(viewfinderEmbeddedExternalSurfaceState);
        }
        viewfinderEmbeddedExternalSurfaceKt$ViewfinderEmbeddedExternalSurface$1$1$1.setOpaque(z);
        if (fArr != null) {
            matrix = viewfinderEmbeddedExternalSurfaceState.getMatrix();
            AndroidMatrixConversions_androidKt.m6437setFromEL8BTi8(matrix, fArr);
        } else {
            matrix = null;
        }
        viewfinderEmbeddedExternalSurfaceKt$ViewfinderEmbeddedExternalSurface$1$1$1.setTransform(matrix);
        return Unit.INSTANCE;
    }
}
