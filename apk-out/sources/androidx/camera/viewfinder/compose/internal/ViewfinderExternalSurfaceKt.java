package androidx.camera.viewfinder.compose.internal;

import android.content.Context;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ViewfinderExternalSurface.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\r\u0010\u0002\u001a\u00020\u0003H\u0003¢\u0006\u0002\u0010\u0004\u001aP\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\n2\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00060\u000f¢\u0006\u0002\b\u0011H\u0001¢\u0006\u0004\b\u0012\u0010\u0013\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"TAG", "", "rememberViewfinderExternalSurfaceState", "Landroidx/camera/viewfinder/compose/internal/ViewfinderExternalSurfaceState;", "(Landroidx/compose/runtime/Composer;I)Landroidx/camera/viewfinder/compose/internal/ViewfinderExternalSurfaceState;", "ViewfinderExternalSurface", "", "modifier", "Landroidx/compose/ui/Modifier;", "isOpaque", "", "surfaceSize", "Landroidx/compose/ui/unit/IntSize;", "isSecure", "onInit", "Lkotlin/Function1;", "Landroidx/camera/viewfinder/compose/internal/ViewfinderExternalSurfaceScope;", "Lkotlin/ExtensionFunctionType;", "ViewfinderExternalSurface-JQ-Ljw8", "(Landroidx/compose/ui/Modifier;ZJZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "viewfinder-compose"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ViewfinderExternalSurfaceKt {
    private static final String TAG = "VfExternalSurface";

    static final Unit ViewfinderExternalSurface_JQ_Ljw8$lambda$3(Modifier modifier, boolean z, long j, boolean z2, Function1 function1, int i, int i2, Composer composer, int i3) {
        m1180ViewfinderExternalSurfaceJQLjw8(modifier, z, j, z2, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final ViewfinderExternalSurfaceState rememberViewfinderExternalSurfaceState(Composer composer, int i) {
        ComposerKt.sourceInformationMarkerStart(composer, 717030682, "C(rememberViewfinderExternalSurfaceState)136@4882L24,137@4918L50:ViewfinderExternalSurface.kt#pwkz60");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(717030682, i, -1, "androidx.camera.viewfinder.compose.internal.rememberViewfinderExternalSurfaceState (ViewfinderExternalSurface.kt:135)");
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
        ComposerKt.sourceInformationMarkerStart(composer, 1871722284, "CC(remember):ViewfinderExternalSurface.kt#9igjgp");
        Object objRememberedValue2 = composer.rememberedValue();
        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new ViewfinderExternalSurfaceState(coroutineScope);
            composer.updateRememberedValue(objRememberedValue2);
        }
        ViewfinderExternalSurfaceState viewfinderExternalSurfaceState = (ViewfinderExternalSurfaceState) objRememberedValue2;
        ComposerKt.sourceInformationMarkerEnd(composer);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return viewfinderExternalSurfaceState;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0172  */
    /* JADX WARN: Code duplicated, block: B:104:0x0175  */
    /* JADX WARN: Code duplicated, block: B:107:0x017d  */
    /* JADX WARN: Code duplicated, block: B:110:0x0186  */
    /* JADX WARN: Code duplicated, block: B:114:0x0192  */
    /* JADX WARN: Code duplicated, block: B:117:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:121:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004e  */
    /* JADX WARN: Code duplicated, block: B:31:0x005d  */
    /* JADX WARN: Code duplicated, block: B:33:0x0061  */
    /* JADX WARN: Code duplicated, block: B:36:0x0067  */
    /* JADX WARN: Code duplicated, block: B:37:0x006a  */
    /* JADX WARN: Code duplicated, block: B:39:0x006e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0076  */
    /* JADX WARN: Code duplicated, block: B:42:0x0079  */
    /* JADX WARN: Code duplicated, block: B:47:0x0085  */
    /* JADX WARN: Code duplicated, block: B:49:0x008d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0090  */
    /* JADX WARN: Code duplicated, block: B:52:0x0095  */
    /* JADX WARN: Code duplicated, block: B:55:0x009d  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ca A[PHI: r1 r3 r10 r21
  0x00ca: PHI (r1v9 androidx.compose.ui.Modifier) = (r1v4 androidx.compose.ui.Modifier), (r1v11 androidx.compose.ui.Modifier) binds: [B:78:0x00e8, B:67:0x00c7] A[DONT_GENERATE, DONT_INLINE]
  0x00ca: PHI (r3v17 int) = (r3v13 int), (r3v18 int) binds: [B:78:0x00e8, B:67:0x00c7] A[DONT_GENERATE, DONT_INLINE]
  0x00ca: PHI (r10v6 long) = (r10v2 long), (r10v1 long) binds: [B:78:0x00e8, B:67:0x00c7] A[DONT_GENERATE, DONT_INLINE]
  0x00ca: PHI (r21v2 boolean) = (r21v0 boolean), (r21v3 boolean) binds: [B:78:0x00e8, B:67:0x00c7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:69:0x00cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:76:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:85:0x0113  */
    /* JADX WARN: Code duplicated, block: B:88:0x0133  */
    /* JADX WARN: Code duplicated, block: B:91:0x0150  */
    /* JADX WARN: Code duplicated, block: B:92:0x0153  */
    /* JADX WARN: Code duplicated, block: B:95:0x015d  */
    /* JADX WARN: Code duplicated, block: B:97:0x0163  */
    /* JADX WARN: Instruction removed from duplicated block: B:59:0x00ad, please report this as an issue */
    /* JADX INFO: renamed from: ViewfinderExternalSurface-JQ-Ljw8, reason: not valid java name */
    public static final void m1180ViewfinderExternalSurfaceJQLjw8(Modifier modifier, boolean z, long j, boolean z2, final Function1<? super ViewfinderExternalSurfaceScope, Unit> function1, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        boolean z3;
        long jM9600getZeroYbymL2g;
        int i4;
        boolean z4;
        int i5;
        Function1<? super ViewfinderExternalSurfaceScope, Unit> function2;
        Modifier.Companion companion;
        final boolean z5;
        final boolean z6;
        final ViewfinderExternalSurfaceState viewfinderExternalSurfaceStateRememberViewfinderExternalSurfaceState;
        Object objRememberedValue;
        Object objRememberedValue2;
        boolean z7;
        boolean z8;
        boolean z9;
        Object objRememberedValue3;
        final long j2;
        final Modifier modifier3;
        final long j3;
        final boolean z10;
        final boolean z11;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        int i6;
        int i7;
        Composer composerStartRestartGroup = composer.startRestartGroup(1843357976);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(ViewfinderExternalSurface)P(2!1,4:c#ui.unit.IntSize)161@5983L40,164@6060L474,178@6583L222,185@6824L653,163@6029L1455:ViewfinderExternalSurface.kt#pwkz60");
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
                z3 = z;
                i3 |= composerStartRestartGroup.changed(z3) ? 32 : 16;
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
                if ((i & 3072) == 0) {
                    z4 = z2;
                    if (composerStartRestartGroup.changed(z4)) {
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
                    modifier3 = modifier2;
                    z10 = z3;
                    j3 = jM9600getZeroYbymL2g;
                    z11 = z4;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                        if (i8 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i9 != 0) {
                            z3 = true;
                        }
                        if ((i2 & 4) != 0) {
                            i3 &= -897;
                            jM9600getZeroYbymL2g = IntSize.INSTANCE.m9600getZeroYbymL2g();
                        }
                        z5 = z3;
                        if (i4 != 0) {
                            z6 = false;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1843357976, i3, -1, "androidx.camera.viewfinder.compose.internal.ViewfinderExternalSurface (ViewfinderExternalSurface.kt:160)");
                        }
                        viewfinderExternalSurfaceStateRememberViewfinderExternalSurfaceState = rememberViewfinderExternalSurfaceState(composerStartRestartGroup, 0);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1940499698, "CC(remember):ViewfinderExternalSurface.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function1() { // from class: androidx.camera.viewfinder.compose.internal.ViewfinderExternalSurfaceKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ViewfinderExternalSurfaceKt.ViewfinderExternalSurface_JQ_Ljw8$lambda$0$0((Context) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        Function1 function3 = (Function1) objRememberedValue;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1940516182, "CC(remember):ViewfinderExternalSurface.kt#9igjgp");
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function1() { // from class: androidx.camera.viewfinder.compose.internal.ViewfinderExternalSurfaceKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ViewfinderExternalSurfaceKt.ViewfinderExternalSurface_JQ_Ljw8$lambda$1$0((ViewfinderExternalSurfaceKt$ViewfinderExternalSurface$1$1$1) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        Function1 function4 = (Function1) objRememberedValue2;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1940524325, "CC(remember):ViewfinderExternalSurface.kt#9igjgp");
                        boolean zChangedInstance = composerStartRestartGroup.changedInstance(viewfinderExternalSurfaceStateRememberViewfinderExternalSurfaceState);
                        if ((57344 & i3) == 16384) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        boolean z12 = zChangedInstance | z7 | ((((i3 & 896) ^ 384) <= 256 && composerStartRestartGroup.changed(jM9600getZeroYbymL2g)) || (i3 & 384) == 256);
                        if ((i3 & 112) == 32) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        z9 = z12 | z8 | ((i3 & 7168) == 2048);
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (!z9 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            j2 = jM9600getZeroYbymL2g;
                            final Function1<? super ViewfinderExternalSurfaceScope, Unit> function5 = function2;
                            objRememberedValue3 = new Function1() { // from class: androidx.camera.viewfinder.compose.internal.ViewfinderExternalSurfaceKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ViewfinderExternalSurfaceKt.ViewfinderExternalSurface_JQ_Ljw8$lambda$2$0(viewfinderExternalSurfaceStateRememberViewfinderExternalSurfaceState, function5, j2, z5, z6, (ViewfinderExternalSurfaceKt$ViewfinderExternalSurface$1$1$1) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            j2 = jM9600getZeroYbymL2g;
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        Modifier modifier4 = companion;
                        AndroidView_androidKt.AndroidView(function3, modifier4, function4, null, (Function1) objRememberedValue3, composerStartRestartGroup, ((i3 << 3) & 112) | 390, 8);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier3 = modifier4;
                        j3 = j2;
                        z10 = z5;
                        z11 = z6;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        if ((i2 & 4) != 0) {
                            i3 &= -897;
                        }
                        companion = modifier2;
                        z5 = z3;
                    }
                    z6 = z4;
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1843357976, i3, -1, "androidx.camera.viewfinder.compose.internal.ViewfinderExternalSurface (ViewfinderExternalSurface.kt:160)");
                    }
                    viewfinderExternalSurfaceStateRememberViewfinderExternalSurfaceState = rememberViewfinderExternalSurfaceState(composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1940499698, "CC(remember):ViewfinderExternalSurface.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function1() { // from class: androidx.camera.viewfinder.compose.internal.ViewfinderExternalSurfaceKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ViewfinderExternalSurfaceKt.ViewfinderExternalSurface_JQ_Ljw8$lambda$0$0((Context) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    Function1 function6 = (Function1) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1940516182, "CC(remember):ViewfinderExternalSurface.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: androidx.camera.viewfinder.compose.internal.ViewfinderExternalSurfaceKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ViewfinderExternalSurfaceKt.ViewfinderExternalSurface_JQ_Ljw8$lambda$1$0((ViewfinderExternalSurfaceKt$ViewfinderExternalSurface$1$1$1) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    Function1 function7 = (Function1) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1940524325, "CC(remember):ViewfinderExternalSurface.kt#9igjgp");
                    boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(viewfinderExternalSurfaceStateRememberViewfinderExternalSurfaceState);
                    if ((57344 & i3) == 16384) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z13 = zChangedInstance2 | z7 | ((((i3 & 896) ^ 384) <= 256 && composerStartRestartGroup.changed(jM9600getZeroYbymL2g)) || (i3 & 384) == 256);
                    if ((i3 & 112) == 32) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = z13 | z8 | ((i3 & 7168) == 2048);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (z9) {
                        j2 = jM9600getZeroYbymL2g;
                        final Function1 function8 = function2;
                        objRememberedValue3 = new Function1() { // from class: androidx.camera.viewfinder.compose.internal.ViewfinderExternalSurfaceKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ViewfinderExternalSurfaceKt.ViewfinderExternalSurface_JQ_Ljw8$lambda$2$0(viewfinderExternalSurfaceStateRememberViewfinderExternalSurfaceState, function8, j2, z5, z6, (ViewfinderExternalSurfaceKt$ViewfinderExternalSurface$1$1$1) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        j2 = jM9600getZeroYbymL2g;
                        final Function1 function9 = function2;
                        objRememberedValue3 = new Function1() { // from class: androidx.camera.viewfinder.compose.internal.ViewfinderExternalSurfaceKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ViewfinderExternalSurfaceKt.ViewfinderExternalSurface_JQ_Ljw8$lambda$2$0(viewfinderExternalSurfaceStateRememberViewfinderExternalSurfaceState, function9, j2, z5, z6, (ViewfinderExternalSurfaceKt$ViewfinderExternalSurface$1$1$1) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Modifier modifier5 = companion;
                    AndroidView_androidKt.AndroidView(function6, modifier5, function7, null, (Function1) objRememberedValue3, composerStartRestartGroup, ((i3 << 3) & 112) | 390, 8);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier5;
                    j3 = j2;
                    z10 = z5;
                    z11 = z6;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.camera.viewfinder.compose.internal.ViewfinderExternalSurfaceKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ViewfinderExternalSurfaceKt.ViewfinderExternalSurface_JQ_Ljw8$lambda$3(modifier3, z10, j3, z11, function1, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            z4 = z2;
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
                        z3 = true;
                    }
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                        jM9600getZeroYbymL2g = IntSize.INSTANCE.m9600getZeroYbymL2g();
                    }
                    z5 = z3;
                    if (i4 != 0) {
                        z6 = false;
                    } else {
                        z6 = z4;
                    }
                } else {
                    if (i8 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i9 != 0) {
                        z3 = true;
                    }
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                        jM9600getZeroYbymL2g = IntSize.INSTANCE.m9600getZeroYbymL2g();
                    }
                    z5 = z3;
                    if (i4 != 0) {
                        z6 = false;
                    } else {
                        z6 = z4;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1843357976, i3, -1, "androidx.camera.viewfinder.compose.internal.ViewfinderExternalSurface (ViewfinderExternalSurface.kt:160)");
                }
                viewfinderExternalSurfaceStateRememberViewfinderExternalSurfaceState = rememberViewfinderExternalSurfaceState(composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1940499698, "CC(remember):ViewfinderExternalSurface.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: androidx.camera.viewfinder.compose.internal.ViewfinderExternalSurfaceKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ViewfinderExternalSurfaceKt.ViewfinderExternalSurface_JQ_Ljw8$lambda$0$0((Context) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                Function1 function10 = (Function1) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1940516182, "CC(remember):ViewfinderExternalSurface.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: androidx.camera.viewfinder.compose.internal.ViewfinderExternalSurfaceKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ViewfinderExternalSurfaceKt.ViewfinderExternalSurface_JQ_Ljw8$lambda$1$0((ViewfinderExternalSurfaceKt$ViewfinderExternalSurface$1$1$1) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                Function1 function11 = (Function1) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1940524325, "CC(remember):ViewfinderExternalSurface.kt#9igjgp");
                boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(viewfinderExternalSurfaceStateRememberViewfinderExternalSurfaceState);
                if ((57344 & i3) == 16384) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                boolean z14 = zChangedInstance3 | z7 | ((((i3 & 896) ^ 384) <= 256 && composerStartRestartGroup.changed(jM9600getZeroYbymL2g)) || (i3 & 384) == 256);
                if ((i3 & 112) == 32) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                z9 = z14 | z8 | ((i3 & 7168) == 2048);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (z9) {
                    j2 = jM9600getZeroYbymL2g;
                    final Function1 function12 = function2;
                    objRememberedValue3 = new Function1() { // from class: androidx.camera.viewfinder.compose.internal.ViewfinderExternalSurfaceKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ViewfinderExternalSurfaceKt.ViewfinderExternalSurface_JQ_Ljw8$lambda$2$0(viewfinderExternalSurfaceStateRememberViewfinderExternalSurfaceState, function12, j2, z5, z6, (ViewfinderExternalSurfaceKt$ViewfinderExternalSurface$1$1$1) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    j2 = jM9600getZeroYbymL2g;
                    final Function1 function13 = function2;
                    objRememberedValue3 = new Function1() { // from class: androidx.camera.viewfinder.compose.internal.ViewfinderExternalSurfaceKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ViewfinderExternalSurfaceKt.ViewfinderExternalSurface_JQ_Ljw8$lambda$2$0(viewfinderExternalSurfaceStateRememberViewfinderExternalSurfaceState, function13, j2, z5, z6, (ViewfinderExternalSurfaceKt$ViewfinderExternalSurface$1$1$1) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifier6 = companion;
                AndroidView_androidKt.AndroidView(function10, modifier6, function11, null, (Function1) objRememberedValue3, composerStartRestartGroup, ((i3 << 3) & 112) | 390, 8);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier6;
                j3 = j2;
                z10 = z5;
                z11 = z6;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i8 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i9 != 0) {
                        z3 = true;
                    }
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                        jM9600getZeroYbymL2g = IntSize.INSTANCE.m9600getZeroYbymL2g();
                    }
                    z5 = z3;
                    if (i4 != 0) {
                        z6 = false;
                    } else {
                        z6 = z4;
                    }
                } else {
                    if (i8 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i9 != 0) {
                        z3 = true;
                    }
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                        jM9600getZeroYbymL2g = IntSize.INSTANCE.m9600getZeroYbymL2g();
                    }
                    z5 = z3;
                    if (i4 != 0) {
                        z6 = false;
                    } else {
                        z6 = z4;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1843357976, i3, -1, "androidx.camera.viewfinder.compose.internal.ViewfinderExternalSurface (ViewfinderExternalSurface.kt:160)");
                }
                viewfinderExternalSurfaceStateRememberViewfinderExternalSurfaceState = rememberViewfinderExternalSurfaceState(composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1940499698, "CC(remember):ViewfinderExternalSurface.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: androidx.camera.viewfinder.compose.internal.ViewfinderExternalSurfaceKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ViewfinderExternalSurfaceKt.ViewfinderExternalSurface_JQ_Ljw8$lambda$0$0((Context) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                Function1 function14 = (Function1) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1940516182, "CC(remember):ViewfinderExternalSurface.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: androidx.camera.viewfinder.compose.internal.ViewfinderExternalSurfaceKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ViewfinderExternalSurfaceKt.ViewfinderExternalSurface_JQ_Ljw8$lambda$1$0((ViewfinderExternalSurfaceKt$ViewfinderExternalSurface$1$1$1) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                Function1 function15 = (Function1) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1940524325, "CC(remember):ViewfinderExternalSurface.kt#9igjgp");
                boolean zChangedInstance4 = composerStartRestartGroup.changedInstance(viewfinderExternalSurfaceStateRememberViewfinderExternalSurfaceState);
                if ((57344 & i3) == 16384) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                boolean z15 = zChangedInstance4 | z7 | ((((i3 & 896) ^ 384) <= 256 && composerStartRestartGroup.changed(jM9600getZeroYbymL2g)) || (i3 & 384) == 256);
                if ((i3 & 112) == 32) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                z9 = z15 | z8 | ((i3 & 7168) == 2048);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (z9) {
                    j2 = jM9600getZeroYbymL2g;
                    final Function1 function16 = function2;
                    objRememberedValue3 = new Function1() { // from class: androidx.camera.viewfinder.compose.internal.ViewfinderExternalSurfaceKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ViewfinderExternalSurfaceKt.ViewfinderExternalSurface_JQ_Ljw8$lambda$2$0(viewfinderExternalSurfaceStateRememberViewfinderExternalSurfaceState, function16, j2, z5, z6, (ViewfinderExternalSurfaceKt$ViewfinderExternalSurface$1$1$1) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    j2 = jM9600getZeroYbymL2g;
                    final Function1 function17 = function2;
                    objRememberedValue3 = new Function1() { // from class: androidx.camera.viewfinder.compose.internal.ViewfinderExternalSurfaceKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ViewfinderExternalSurfaceKt.ViewfinderExternalSurface_JQ_Ljw8$lambda$2$0(viewfinderExternalSurfaceStateRememberViewfinderExternalSurfaceState, function17, j2, z5, z6, (ViewfinderExternalSurfaceKt$ViewfinderExternalSurface$1$1$1) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifier7 = companion;
                AndroidView_androidKt.AndroidView(function14, modifier7, function15, null, (Function1) objRememberedValue3, composerStartRestartGroup, ((i3 << 3) & 112) | 390, 8);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier7;
                j3 = j2;
                z10 = z5;
                z11 = z6;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.camera.viewfinder.compose.internal.ViewfinderExternalSurfaceKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ViewfinderExternalSurfaceKt.ViewfinderExternalSurface_JQ_Ljw8$lambda$3(modifier3, z10, j3, z11, function1, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        z3 = z;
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
            if ((i & 3072) == 0) {
                z4 = z2;
                if (composerStartRestartGroup.changed(z4)) {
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
                        z3 = true;
                    }
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                        jM9600getZeroYbymL2g = IntSize.INSTANCE.m9600getZeroYbymL2g();
                    }
                    z5 = z3;
                    if (i4 != 0) {
                        z6 = false;
                    } else {
                        z6 = z4;
                    }
                } else {
                    if (i8 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i9 != 0) {
                        z3 = true;
                    }
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                        jM9600getZeroYbymL2g = IntSize.INSTANCE.m9600getZeroYbymL2g();
                    }
                    z5 = z3;
                    if (i4 != 0) {
                        z6 = false;
                    } else {
                        z6 = z4;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1843357976, i3, -1, "androidx.camera.viewfinder.compose.internal.ViewfinderExternalSurface (ViewfinderExternalSurface.kt:160)");
                }
                viewfinderExternalSurfaceStateRememberViewfinderExternalSurfaceState = rememberViewfinderExternalSurfaceState(composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1940499698, "CC(remember):ViewfinderExternalSurface.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: androidx.camera.viewfinder.compose.internal.ViewfinderExternalSurfaceKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ViewfinderExternalSurfaceKt.ViewfinderExternalSurface_JQ_Ljw8$lambda$0$0((Context) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                Function1 function18 = (Function1) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1940516182, "CC(remember):ViewfinderExternalSurface.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: androidx.camera.viewfinder.compose.internal.ViewfinderExternalSurfaceKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ViewfinderExternalSurfaceKt.ViewfinderExternalSurface_JQ_Ljw8$lambda$1$0((ViewfinderExternalSurfaceKt$ViewfinderExternalSurface$1$1$1) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                Function1 function19 = (Function1) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1940524325, "CC(remember):ViewfinderExternalSurface.kt#9igjgp");
                boolean zChangedInstance5 = composerStartRestartGroup.changedInstance(viewfinderExternalSurfaceStateRememberViewfinderExternalSurfaceState);
                if ((57344 & i3) == 16384) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                boolean z16 = zChangedInstance5 | z7 | ((((i3 & 896) ^ 384) <= 256 && composerStartRestartGroup.changed(jM9600getZeroYbymL2g)) || (i3 & 384) == 256);
                if ((i3 & 112) == 32) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                z9 = z16 | z8 | ((i3 & 7168) == 2048);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (z9) {
                    j2 = jM9600getZeroYbymL2g;
                    final Function1 function110 = function2;
                    objRememberedValue3 = new Function1() { // from class: androidx.camera.viewfinder.compose.internal.ViewfinderExternalSurfaceKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ViewfinderExternalSurfaceKt.ViewfinderExternalSurface_JQ_Ljw8$lambda$2$0(viewfinderExternalSurfaceStateRememberViewfinderExternalSurfaceState, function110, j2, z5, z6, (ViewfinderExternalSurfaceKt$ViewfinderExternalSurface$1$1$1) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    j2 = jM9600getZeroYbymL2g;
                    final Function1 function111 = function2;
                    objRememberedValue3 = new Function1() { // from class: androidx.camera.viewfinder.compose.internal.ViewfinderExternalSurfaceKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ViewfinderExternalSurfaceKt.ViewfinderExternalSurface_JQ_Ljw8$lambda$2$0(viewfinderExternalSurfaceStateRememberViewfinderExternalSurfaceState, function111, j2, z5, z6, (ViewfinderExternalSurfaceKt$ViewfinderExternalSurface$1$1$1) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifier8 = companion;
                AndroidView_androidKt.AndroidView(function18, modifier8, function19, null, (Function1) objRememberedValue3, composerStartRestartGroup, ((i3 << 3) & 112) | 390, 8);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier8;
                j3 = j2;
                z10 = z5;
                z11 = z6;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i8 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i9 != 0) {
                        z3 = true;
                    }
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                        jM9600getZeroYbymL2g = IntSize.INSTANCE.m9600getZeroYbymL2g();
                    }
                    z5 = z3;
                    if (i4 != 0) {
                        z6 = false;
                    } else {
                        z6 = z4;
                    }
                } else {
                    if (i8 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i9 != 0) {
                        z3 = true;
                    }
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                        jM9600getZeroYbymL2g = IntSize.INSTANCE.m9600getZeroYbymL2g();
                    }
                    z5 = z3;
                    if (i4 != 0) {
                        z6 = false;
                    } else {
                        z6 = z4;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1843357976, i3, -1, "androidx.camera.viewfinder.compose.internal.ViewfinderExternalSurface (ViewfinderExternalSurface.kt:160)");
                }
                viewfinderExternalSurfaceStateRememberViewfinderExternalSurfaceState = rememberViewfinderExternalSurfaceState(composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1940499698, "CC(remember):ViewfinderExternalSurface.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: androidx.camera.viewfinder.compose.internal.ViewfinderExternalSurfaceKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ViewfinderExternalSurfaceKt.ViewfinderExternalSurface_JQ_Ljw8$lambda$0$0((Context) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                Function1 function112 = (Function1) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1940516182, "CC(remember):ViewfinderExternalSurface.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: androidx.camera.viewfinder.compose.internal.ViewfinderExternalSurfaceKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ViewfinderExternalSurfaceKt.ViewfinderExternalSurface_JQ_Ljw8$lambda$1$0((ViewfinderExternalSurfaceKt$ViewfinderExternalSurface$1$1$1) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                Function1 function113 = (Function1) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1940524325, "CC(remember):ViewfinderExternalSurface.kt#9igjgp");
                boolean zChangedInstance6 = composerStartRestartGroup.changedInstance(viewfinderExternalSurfaceStateRememberViewfinderExternalSurfaceState);
                if ((57344 & i3) == 16384) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                boolean z17 = zChangedInstance6 | z7 | ((((i3 & 896) ^ 384) <= 256 && composerStartRestartGroup.changed(jM9600getZeroYbymL2g)) || (i3 & 384) == 256);
                if ((i3 & 112) == 32) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                z9 = z17 | z8 | ((i3 & 7168) == 2048);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (z9) {
                    j2 = jM9600getZeroYbymL2g;
                    final Function1 function114 = function2;
                    objRememberedValue3 = new Function1() { // from class: androidx.camera.viewfinder.compose.internal.ViewfinderExternalSurfaceKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ViewfinderExternalSurfaceKt.ViewfinderExternalSurface_JQ_Ljw8$lambda$2$0(viewfinderExternalSurfaceStateRememberViewfinderExternalSurfaceState, function114, j2, z5, z6, (ViewfinderExternalSurfaceKt$ViewfinderExternalSurface$1$1$1) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    j2 = jM9600getZeroYbymL2g;
                    final Function1 function115 = function2;
                    objRememberedValue3 = new Function1() { // from class: androidx.camera.viewfinder.compose.internal.ViewfinderExternalSurfaceKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ViewfinderExternalSurfaceKt.ViewfinderExternalSurface_JQ_Ljw8$lambda$2$0(viewfinderExternalSurfaceStateRememberViewfinderExternalSurfaceState, function115, j2, z5, z6, (ViewfinderExternalSurfaceKt$ViewfinderExternalSurface$1$1$1) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifier9 = companion;
                AndroidView_androidKt.AndroidView(function112, modifier9, function113, null, (Function1) objRememberedValue3, composerStartRestartGroup, ((i3 << 3) & 112) | 390, 8);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier9;
                j3 = j2;
                z10 = z5;
                z11 = z6;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.camera.viewfinder.compose.internal.ViewfinderExternalSurfaceKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ViewfinderExternalSurfaceKt.ViewfinderExternalSurface_JQ_Ljw8$lambda$3(modifier3, z10, j3, z11, function1, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        z4 = z2;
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
                    z3 = true;
                }
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                    jM9600getZeroYbymL2g = IntSize.INSTANCE.m9600getZeroYbymL2g();
                }
                z5 = z3;
                if (i4 != 0) {
                    z6 = false;
                } else {
                    z6 = z4;
                }
            } else {
                if (i8 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i9 != 0) {
                    z3 = true;
                }
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                    jM9600getZeroYbymL2g = IntSize.INSTANCE.m9600getZeroYbymL2g();
                }
                z5 = z3;
                if (i4 != 0) {
                    z6 = false;
                } else {
                    z6 = z4;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1843357976, i3, -1, "androidx.camera.viewfinder.compose.internal.ViewfinderExternalSurface (ViewfinderExternalSurface.kt:160)");
            }
            viewfinderExternalSurfaceStateRememberViewfinderExternalSurfaceState = rememberViewfinderExternalSurfaceState(composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1940499698, "CC(remember):ViewfinderExternalSurface.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: androidx.camera.viewfinder.compose.internal.ViewfinderExternalSurfaceKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ViewfinderExternalSurfaceKt.ViewfinderExternalSurface_JQ_Ljw8$lambda$0$0((Context) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function1 function116 = (Function1) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1940516182, "CC(remember):ViewfinderExternalSurface.kt#9igjgp");
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: androidx.camera.viewfinder.compose.internal.ViewfinderExternalSurfaceKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ViewfinderExternalSurfaceKt.ViewfinderExternalSurface_JQ_Ljw8$lambda$1$0((ViewfinderExternalSurfaceKt$ViewfinderExternalSurface$1$1$1) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            Function1 function117 = (Function1) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1940524325, "CC(remember):ViewfinderExternalSurface.kt#9igjgp");
            boolean zChangedInstance7 = composerStartRestartGroup.changedInstance(viewfinderExternalSurfaceStateRememberViewfinderExternalSurfaceState);
            if ((57344 & i3) == 16384) {
                z7 = true;
            } else {
                z7 = false;
            }
            boolean z18 = zChangedInstance7 | z7 | ((((i3 & 896) ^ 384) <= 256 && composerStartRestartGroup.changed(jM9600getZeroYbymL2g)) || (i3 & 384) == 256);
            if ((i3 & 112) == 32) {
                z8 = true;
            } else {
                z8 = false;
            }
            z9 = z18 | z8 | ((i3 & 7168) == 2048);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (z9) {
                j2 = jM9600getZeroYbymL2g;
                final Function1 function118 = function2;
                objRememberedValue3 = new Function1() { // from class: androidx.camera.viewfinder.compose.internal.ViewfinderExternalSurfaceKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ViewfinderExternalSurfaceKt.ViewfinderExternalSurface_JQ_Ljw8$lambda$2$0(viewfinderExternalSurfaceStateRememberViewfinderExternalSurfaceState, function118, j2, z5, z6, (ViewfinderExternalSurfaceKt$ViewfinderExternalSurface$1$1$1) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            } else {
                j2 = jM9600getZeroYbymL2g;
                final Function1 function119 = function2;
                objRememberedValue3 = new Function1() { // from class: androidx.camera.viewfinder.compose.internal.ViewfinderExternalSurfaceKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ViewfinderExternalSurfaceKt.ViewfinderExternalSurface_JQ_Ljw8$lambda$2$0(viewfinderExternalSurfaceStateRememberViewfinderExternalSurfaceState, function119, j2, z5, z6, (ViewfinderExternalSurfaceKt$ViewfinderExternalSurface$1$1$1) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifier10 = companion;
            AndroidView_androidKt.AndroidView(function116, modifier10, function117, null, (Function1) objRememberedValue3, composerStartRestartGroup, ((i3 << 3) & 112) | 390, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier10;
            j3 = j2;
            z10 = z5;
            z11 = z6;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i8 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i9 != 0) {
                    z3 = true;
                }
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                    jM9600getZeroYbymL2g = IntSize.INSTANCE.m9600getZeroYbymL2g();
                }
                z5 = z3;
                if (i4 != 0) {
                    z6 = false;
                } else {
                    z6 = z4;
                }
            } else {
                if (i8 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i9 != 0) {
                    z3 = true;
                }
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                    jM9600getZeroYbymL2g = IntSize.INSTANCE.m9600getZeroYbymL2g();
                }
                z5 = z3;
                if (i4 != 0) {
                    z6 = false;
                } else {
                    z6 = z4;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1843357976, i3, -1, "androidx.camera.viewfinder.compose.internal.ViewfinderExternalSurface (ViewfinderExternalSurface.kt:160)");
            }
            viewfinderExternalSurfaceStateRememberViewfinderExternalSurfaceState = rememberViewfinderExternalSurfaceState(composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1940499698, "CC(remember):ViewfinderExternalSurface.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: androidx.camera.viewfinder.compose.internal.ViewfinderExternalSurfaceKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ViewfinderExternalSurfaceKt.ViewfinderExternalSurface_JQ_Ljw8$lambda$0$0((Context) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function1 function1110 = (Function1) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1940516182, "CC(remember):ViewfinderExternalSurface.kt#9igjgp");
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: androidx.camera.viewfinder.compose.internal.ViewfinderExternalSurfaceKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ViewfinderExternalSurfaceKt.ViewfinderExternalSurface_JQ_Ljw8$lambda$1$0((ViewfinderExternalSurfaceKt$ViewfinderExternalSurface$1$1$1) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            Function1 function1111 = (Function1) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1940524325, "CC(remember):ViewfinderExternalSurface.kt#9igjgp");
            boolean zChangedInstance8 = composerStartRestartGroup.changedInstance(viewfinderExternalSurfaceStateRememberViewfinderExternalSurfaceState);
            if ((57344 & i3) == 16384) {
                z7 = true;
            } else {
                z7 = false;
            }
            boolean z19 = zChangedInstance8 | z7 | ((((i3 & 896) ^ 384) <= 256 && composerStartRestartGroup.changed(jM9600getZeroYbymL2g)) || (i3 & 384) == 256);
            if ((i3 & 112) == 32) {
                z8 = true;
            } else {
                z8 = false;
            }
            z9 = z19 | z8 | ((i3 & 7168) == 2048);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (z9) {
                j2 = jM9600getZeroYbymL2g;
                final Function1 function1112 = function2;
                objRememberedValue3 = new Function1() { // from class: androidx.camera.viewfinder.compose.internal.ViewfinderExternalSurfaceKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ViewfinderExternalSurfaceKt.ViewfinderExternalSurface_JQ_Ljw8$lambda$2$0(viewfinderExternalSurfaceStateRememberViewfinderExternalSurfaceState, function1112, j2, z5, z6, (ViewfinderExternalSurfaceKt$ViewfinderExternalSurface$1$1$1) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            } else {
                j2 = jM9600getZeroYbymL2g;
                final Function1 function1113 = function2;
                objRememberedValue3 = new Function1() { // from class: androidx.camera.viewfinder.compose.internal.ViewfinderExternalSurfaceKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ViewfinderExternalSurfaceKt.ViewfinderExternalSurface_JQ_Ljw8$lambda$2$0(viewfinderExternalSurfaceStateRememberViewfinderExternalSurfaceState, function1113, j2, z5, z6, (ViewfinderExternalSurfaceKt$ViewfinderExternalSurface$1$1$1) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifier11 = companion;
            AndroidView_androidKt.AndroidView(function1110, modifier11, function1111, null, (Function1) objRememberedValue3, composerStartRestartGroup, ((i3 << 3) & 112) | 390, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier11;
            j3 = j2;
            z10 = z5;
            z11 = z6;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.camera.viewfinder.compose.internal.ViewfinderExternalSurfaceKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ViewfinderExternalSurfaceKt.ViewfinderExternalSurface_JQ_Ljw8$lambda$3(modifier3, z10, j3, z11, function1, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ViewfinderExternalSurfaceKt$ViewfinderExternalSurface$1$1$1 ViewfinderExternalSurface_JQ_Ljw8$lambda$0$0(Context context) {
        return new ViewfinderExternalSurfaceKt$ViewfinderExternalSurface$1$1$1(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ViewfinderExternalSurface_JQ_Ljw8$lambda$1$0(ViewfinderExternalSurfaceKt$ViewfinderExternalSurface$1$1$1 viewfinderExternalSurfaceKt$ViewfinderExternalSurface$1$1$1) {
        ViewfinderExternalSurfaceHolder viewfinderSurfaceHolder;
        ViewfinderExternalSurfaceState attachedState = viewfinderExternalSurfaceKt$ViewfinderExternalSurface$1$1$1.getAttachedState();
        if (attachedState != null && (viewfinderSurfaceHolder = attachedState.getViewfinderSurfaceHolder()) != null) {
            viewfinderSurfaceHolder.detach();
        }
        viewfinderExternalSurfaceKt$ViewfinderExternalSurface$1$1$1.setAttachedState(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ViewfinderExternalSurface_JQ_Ljw8$lambda$2$0(ViewfinderExternalSurfaceState viewfinderExternalSurfaceState, Function1 function1, long j, boolean z, boolean z2, ViewfinderExternalSurfaceKt$ViewfinderExternalSurface$1$1$1 viewfinderExternalSurfaceKt$ViewfinderExternalSurface$1$1$1) {
        if (viewfinderExternalSurfaceKt$ViewfinderExternalSurface$1$1$1.getAttachedState() != viewfinderExternalSurfaceState) {
            viewfinderExternalSurfaceState.initInternal(viewfinderExternalSurfaceKt$ViewfinderExternalSurface$1$1$1);
            viewfinderExternalSurfaceKt$ViewfinderExternalSurface$1$1$1.setAttachedState(viewfinderExternalSurfaceState);
            function1.invoke(viewfinderExternalSurfaceState);
        }
        if (!IntSize.m9593equalsimpl0(j, IntSize.INSTANCE.m9600getZeroYbymL2g())) {
            viewfinderExternalSurfaceKt$ViewfinderExternalSurface$1$1$1.getHolder().setFixedSize(IntSize.m9595getWidthimpl(j), IntSize.m9594getHeightimpl(j));
        } else {
            viewfinderExternalSurfaceKt$ViewfinderExternalSurface$1$1$1.getHolder().setSizeFromLayout();
        }
        viewfinderExternalSurfaceKt$ViewfinderExternalSurface$1$1$1.getHolder().setFormat(z ? -1 : -3);
        viewfinderExternalSurfaceKt$ViewfinderExternalSurface$1$1$1.setSecure(z2);
        return Unit.INSTANCE;
    }
}
