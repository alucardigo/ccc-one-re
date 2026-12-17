package androidx.camera.viewfinder.compose;

import android.content.res.Configuration;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.util.Size;
import android.util.SizeF;
import android.view.View;
import androidx.camera.viewfinder.compose.internal.ViewfinderEmbeddedExternalSurfaceKt;
import androidx.camera.viewfinder.compose.internal.ViewfinderExternalSurfaceKt;
import androidx.camera.viewfinder.compose.internal.ViewfinderExternalSurfaceScope;
import androidx.camera.viewfinder.core.ImplementationMode;
import androidx.camera.viewfinder.core.TransformationInfo;
import androidx.camera.viewfinder.core.ViewfinderDefaults;
import androidx.camera.viewfinder.core.ViewfinderSurfaceRequest;
import androidx.camera.viewfinder.core.impl.Transformations;
import androidx.camera.viewfinder.core.impl.TransformationsKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.AndroidMatrixConversions_androidKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.TransformOriginKt;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.LayoutModifierKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.layout.ScaleFactor;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.profileinstaller.ProfileVerifier;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Viewfinder.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\u001ab\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\u000f¢\u0006\u0002\b\u0011H\u0007¢\u0006\u0002\u0010\u0012\u001aP\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00010\u000f¢\u0006\u0002\b\u0011H\u0003¢\u0006\u0002\u0010\u001a\u001a\f\u0010\u001b\u001a\u00020\u001c*\u00020\u000bH\u0002\u001a\f\u0010\u001d\u001a\u00020\u001e*\u00020\rH\u0002¨\u0006\u001f²\u0006\n\u0010 \u001a\u00020!X\u008a\u008e\u0002"}, d2 = {"Viewfinder", "", "surfaceRequest", "Landroidx/camera/viewfinder/core/ViewfinderSurfaceRequest;", "modifier", "Landroidx/compose/ui/Modifier;", "transformationInfo", "Landroidx/camera/viewfinder/core/TransformationInfo;", "coordinateTransformer", "Landroidx/camera/viewfinder/compose/MutableCoordinateTransformer;", "alignment", "Landroidx/compose/ui/Alignment;", "contentScale", "Landroidx/compose/ui/layout/ContentScale;", "onInit", "Lkotlin/Function1;", "Landroidx/camera/viewfinder/compose/ViewfinderInitScope;", "Lkotlin/ExtensionFunctionType;", "(Landroidx/camera/viewfinder/core/ViewfinderSurfaceRequest;Landroidx/compose/ui/Modifier;Landroidx/camera/viewfinder/core/TransformationInfo;Landroidx/camera/viewfinder/compose/MutableCoordinateTransformer;Landroidx/compose/ui/Alignment;Landroidx/compose/ui/layout/ContentScale;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "TransformedSurface", "surfaceWidth", "", "surfaceHeight", "implementationMode", "Landroidx/camera/viewfinder/core/ImplementationMode;", "Landroidx/camera/viewfinder/compose/internal/ViewfinderExternalSurfaceScope;", "(IILandroidx/camera/viewfinder/core/TransformationInfo;Landroidx/camera/viewfinder/core/ImplementationMode;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "toInternalAlignment", "Landroidx/camera/viewfinder/core/impl/Alignment;", "toInternalContentScale", "Landroidx/camera/viewfinder/core/impl/ContentScale;", "viewfinder-compose", "canTransformSurface", ""}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ViewfinderKt {

    /* JADX INFO: compiled from: Viewfinder.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ImplementationMode.values().length];
            try {
                iArr[ImplementationMode.EXTERNAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ImplementationMode.EMBEDDED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static final Unit TransformedSurface$lambda$2(int i, int i2, TransformationInfo transformationInfo, ImplementationMode implementationMode, Modifier modifier, Function1 function1, int i3, int i4, Composer composer, int i5) {
        TransformedSurface(i, i2, transformationInfo, implementationMode, modifier, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
        return Unit.INSTANCE;
    }

    static final Unit Viewfinder$lambda$1(ViewfinderSurfaceRequest viewfinderSurfaceRequest, Modifier modifier, TransformationInfo transformationInfo, MutableCoordinateTransformer mutableCoordinateTransformer, Alignment alignment, ContentScale contentScale, Function1 function1, int i, int i2, Composer composer, int i3) {
        Viewfinder(viewfinderSurfaceRequest, modifier, transformationInfo, mutableCoordinateTransformer, alignment, contentScale, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0134  */
    /* JADX WARN: Code duplicated, block: B:105:0x017e  */
    /* JADX WARN: Code duplicated, block: B:108:0x018a  */
    /* JADX WARN: Code duplicated, block: B:109:0x018e  */
    /* JADX WARN: Code duplicated, block: B:112:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:114:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:117:0x0234  */
    /* JADX WARN: Code duplicated, block: B:118:0x0236  */
    /* JADX WARN: Code duplicated, block: B:121:0x0246  */
    /* JADX WARN: Code duplicated, block: B:123:0x024e  */
    /* JADX WARN: Code duplicated, block: B:125:0x0254  */
    /* JADX WARN: Code duplicated, block: B:129:0x0278  */
    /* JADX WARN: Code duplicated, block: B:131:0x0280  */
    /* JADX WARN: Code duplicated, block: B:133:0x0284  */
    /* JADX WARN: Code duplicated, block: B:134:0x0286  */
    /* JADX WARN: Code duplicated, block: B:138:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:139:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:142:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:143:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:146:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:152:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:155:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:159:0x0305  */
    /* JADX WARN: Code duplicated, block: B:162:0x0331  */
    /* JADX WARN: Code duplicated, block: B:163:0x0333  */
    /* JADX WARN: Code duplicated, block: B:166:0x0340  */
    /* JADX WARN: Code duplicated, block: B:168:0x0348  */
    /* JADX WARN: Code duplicated, block: B:171:0x0382  */
    /* JADX WARN: Code duplicated, block: B:175:0x0394  */
    /* JADX WARN: Code duplicated, block: B:177:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0046  */
    /* JADX WARN: Code duplicated, block: B:25:0x004a  */
    /* JADX WARN: Code duplicated, block: B:27:0x0052  */
    /* JADX WARN: Code duplicated, block: B:28:0x0055  */
    /* JADX WARN: Code duplicated, block: B:31:0x005b  */
    /* JADX WARN: Code duplicated, block: B:34:0x0061  */
    /* JADX WARN: Code duplicated, block: B:35:0x0064  */
    /* JADX WARN: Code duplicated, block: B:37:0x0068  */
    /* JADX WARN: Code duplicated, block: B:39:0x006c  */
    /* JADX WARN: Code duplicated, block: B:40:0x0071  */
    /* JADX WARN: Code duplicated, block: B:42:0x0077  */
    /* JADX WARN: Code duplicated, block: B:43:0x007a  */
    /* JADX WARN: Code duplicated, block: B:47:0x0081  */
    /* JADX WARN: Code duplicated, block: B:48:0x0084  */
    /* JADX WARN: Code duplicated, block: B:50:0x0088  */
    /* JADX WARN: Code duplicated, block: B:52:0x0090  */
    /* JADX WARN: Code duplicated, block: B:53:0x0093  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:68:0x00be  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:81:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:87:0x00fe A[PHI: r0 r3 r6 r9 r14
  0x00fe: PHI (r0v6 androidx.camera.viewfinder.compose.MutableCoordinateTransformer) = 
  (r0v1 androidx.camera.viewfinder.compose.MutableCoordinateTransformer)
  (r0v0 androidx.camera.viewfinder.compose.MutableCoordinateTransformer)
  (r0v0 androidx.camera.viewfinder.compose.MutableCoordinateTransformer)
 binds: [B:98:0x011f, B:85:0x00fa, B:86:0x00fc] A[DONT_GENERATE, DONT_INLINE]
  0x00fe: PHI (r3v19 int) = (r3v15 int), (r3v14 int), (r3v20 int) binds: [B:98:0x011f, B:85:0x00fa, B:86:0x00fc] A[DONT_GENERATE, DONT_INLINE]
  0x00fe: PHI (r6v7 androidx.compose.ui.Modifier) = (r6v3 androidx.compose.ui.Modifier), (r6v2 androidx.compose.ui.Modifier), (r6v2 androidx.compose.ui.Modifier) binds: [B:98:0x011f, B:85:0x00fa, B:86:0x00fc] A[DONT_GENERATE, DONT_INLINE]
  0x00fe: PHI (r9v11 androidx.camera.viewfinder.core.TransformationInfo) = 
  (r9v7 androidx.camera.viewfinder.core.TransformationInfo)
  (r9v6 androidx.camera.viewfinder.core.TransformationInfo)
  (r9v6 androidx.camera.viewfinder.core.TransformationInfo)
 binds: [B:98:0x011f, B:85:0x00fa, B:86:0x00fc] A[DONT_GENERATE, DONT_INLINE]
  0x00fe: PHI (r14v11 androidx.compose.ui.Alignment) = (r14v3 androidx.compose.ui.Alignment), (r14v2 androidx.compose.ui.Alignment), (r14v2 androidx.compose.ui.Alignment) binds: [B:98:0x011f, B:85:0x00fa, B:86:0x00fc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:89:0x0103 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x0105  */
    /* JADX WARN: Code duplicated, block: B:93:0x010e  */
    /* JADX WARN: Code duplicated, block: B:95:0x0115  */
    /* JADX WARN: Code duplicated, block: B:97:0x0118  */
    /* JADX WARN: Code duplicated, block: B:99:0x0121  */
    public static final void Viewfinder(final ViewfinderSurfaceRequest viewfinderSurfaceRequest, Modifier modifier, TransformationInfo transformationInfo, MutableCoordinateTransformer mutableCoordinateTransformer, Alignment alignment, ContentScale contentScale, final Function1<? super ViewfinderInitScope, Unit> function1, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        TransformationInfo transformationInfo2;
        int i4;
        boolean zChangedInstance;
        int i5;
        int i6;
        Alignment center;
        int i7;
        int i8;
        ContentScale contentScale2;
        int i9;
        final ContentScale crop;
        final Alignment alignment2;
        int currentCompositeKeyHash;
        Function0<ComposeUiNode> constructor;
        Composer composerM5689constructorimpl;
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash;
        final int layoutDirection;
        final int width;
        int height;
        ImplementationMode implementationMode;
        int iOrdinal;
        boolean zChanged;
        Object objRememberedValue;
        ImplementationMode implementationMode2;
        ImplementationMode implementationMode3;
        boolean zChanged2;
        Object objRememberedValue2;
        boolean z;
        final MutableState mutableState;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        Object objRememberedValue3;
        final MutableCoordinateTransformer mutableCoordinateTransformer2;
        final TransformationInfo transformationInfo3;
        final int i10;
        boolean z6;
        boolean zChanged3;
        Object objRememberedValue4;
        final Modifier modifier3;
        final TransformationInfo transformationInfo4;
        final ContentScale contentScale3;
        final Alignment alignment3;
        final MutableCoordinateTransformer mutableCoordinateTransformer3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        int i11;
        MutableCoordinateTransformer mutableCoordinateTransformer4 = mutableCoordinateTransformer;
        Composer composerStartRestartGroup = composer.startRestartGroup(2052669900);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(Viewfinder)P(5,3,6,2)108@5678L5198:Viewfinder.kt#85v359");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(viewfinderSurfaceRequest) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i12 = i2 & 2;
        if (i12 == 0) {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                if ((i2 & 4) == 0) {
                    transformationInfo2 = transformationInfo;
                    int i13 = composerStartRestartGroup.changedInstance(transformationInfo2) ? 256 : 128;
                    i3 |= i13;
                } else {
                    transformationInfo2 = transformationInfo;
                }
                i3 |= i13;
            } else {
                transformationInfo2 = transformationInfo;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                if ((i & 4096) == 0) {
                    zChangedInstance = composerStartRestartGroup.changed(mutableCoordinateTransformer4);
                } else {
                    zChangedInstance = composerStartRestartGroup.changedInstance(mutableCoordinateTransformer4);
                }
                if (zChangedInstance) {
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
                    i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    contentScale2 = contentScale;
                } else {
                    contentScale2 = contentScale;
                    if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        if (composerStartRestartGroup.changed(contentScale2)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i3 |= i9;
                    }
                }
                if ((i & 1572864) == 0) {
                    if (composerStartRestartGroup.changedInstance(function1)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i3 |= i11;
                }
                if ((i3 & 599187) != 599186 && composerStartRestartGroup.getSkipping()) {
                    composerStartRestartGroup.skipToGroupEnd();
                    mutableCoordinateTransformer3 = mutableCoordinateTransformer4;
                    modifier3 = modifier2;
                    transformationInfo4 = transformationInfo2;
                    contentScale3 = contentScale2;
                    alignment3 = center;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                        if (i12 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i2 & 4) != 0) {
                            i3 &= -897;
                            transformationInfo2 = TransformationInfo.DEFAULT;
                        }
                        if (i4 != 0) {
                            mutableCoordinateTransformer4 = null;
                        }
                        if (i6 != 0) {
                            center = Alignment.INSTANCE.getCenter();
                        }
                        if (i8 != 0) {
                            crop = ContentScale.INSTANCE.getCrop();
                        }
                        alignment2 = center;
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(2052669900, i3, -1, "androidx.camera.viewfinder.compose.Viewfinder (Viewfinder.kt:107)");
                        }
                        Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(ClipKt.clipToBounds(modifier2), 0.0f, 1, null);
                        composerStartRestartGroup.startReplaceableGroup(733328855);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceableGroup(-1323940314);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                        currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierFillMaxSize$default);
                        if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(constructor);
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        composerM5689constructorimpl = Updater.m5689constructorimpl(composerStartRestartGroup);
                        Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyRememberBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!composerM5689constructorimpl.getInserting() || !Intrinsics.areEqual(composerM5689constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                            composerM5689constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM5689constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        function3ModifierMaterializerOf.invoke(SkippableUpdater.m5663boximpl(SkippableUpdater.m5664constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceableGroup(2058660585);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1501434869, "C:Viewfinder.kt#85v359");
                        composerStartRestartGroup.startMovableGroup(-782850610, viewfinderSurfaceRequest);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "110@5817L7,114@6000L158,122@6500L134,132@6937L3163,182@10116L744,126@6648L4212");
                        ProvidableCompositionLocal<Configuration> localConfiguration = AndroidCompositionLocals_androidKt.getLocalConfiguration();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        Object objConsume = composerStartRestartGroup.consume(localConfiguration);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        layoutDirection = ((Configuration) objConsume).getLayoutDirection();
                        width = viewfinderSurfaceRequest.getWidth();
                        height = viewfinderSurfaceRequest.getHeight();
                        implementationMode = viewfinderSurfaceRequest.getImplementationMode();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -782847324, "CC(remember):Viewfinder.kt#9igjgp");
                        if (implementationMode == null) {
                            iOrdinal = -1;
                        } else {
                            iOrdinal = implementationMode.ordinal();
                        }
                        zChanged = composerStartRestartGroup.changed(iOrdinal);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            implementationMode2 = viewfinderSurfaceRequest.getImplementationMode();
                            if (implementationMode2 == null) {
                                implementationMode2 = ViewfinderDefaults.getImplementationMode();
                            }
                            objRememberedValue = implementationMode2;
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        implementationMode3 = (ImplementationMode) objRememberedValue;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -782831348, "CC(remember):Viewfinder.kt#9igjgp");
                        zChanged2 = composerStartRestartGroup.changed(implementationMode3.ordinal());
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            if (implementationMode3 == ImplementationMode.EMBEDDED) {
                                z = true;
                            } else {
                                z = false;
                            }
                            objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z), null, 2, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        mutableState = (MutableState) objRememberedValue2;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        Modifier.Companion companion = Modifier.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -782814335, "CC(remember):Viewfinder.kt#9igjgp");
                        boolean zChanged4 = composerStartRestartGroup.changed(width) | composerStartRestartGroup.changed(height) | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changedInstance(transformationInfo2) | composerStartRestartGroup.changed(layoutDirection);
                        if ((i3 & 458752) == 131072) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        boolean z7 = z2 | zChanged4;
                        if ((57344 & i3) == 16384) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        boolean z8 = z7 | z3;
                        if ((i3 & 7168) != 2048 || ((i3 & 4096) != 0 && composerStartRestartGroup.changedInstance(mutableCoordinateTransformer4))) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = z8 | z4;
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (!z5 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            mutableCoordinateTransformer2 = mutableCoordinateTransformer4;
                            transformationInfo3 = transformationInfo2;
                            i10 = height;
                            objRememberedValue3 = new Function3() { // from class: androidx.camera.viewfinder.compose.ViewfinderKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return ViewfinderKt.Viewfinder$lambda$0$4$0(width, i10, transformationInfo3, layoutDirection, crop, alignment2, mutableCoordinateTransformer2, mutableState, (MeasureScope) obj, (Measurable) obj2, (Constraints) obj3);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            mutableCoordinateTransformer2 = mutableCoordinateTransformer4;
                            transformationInfo3 = transformationInfo2;
                            i10 = height;
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        Modifier modifierLayout = LayoutModifierKt.layout(companion, (Function3) objRememberedValue3);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -782715026, "CC(remember):Viewfinder.kt#9igjgp");
                        boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(viewfinderSurfaceRequest);
                        if ((3670016 & i3) == 1048576) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        zChanged3 = zChangedInstance2 | z6 | composerStartRestartGroup.changed(mutableState);
                        objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue4 = new Function1() { // from class: androidx.camera.viewfinder.compose.ViewfinderKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ViewfinderKt.Viewfinder$lambda$0$5$0(viewfinderSurfaceRequest, function1, mutableState, (ViewfinderExternalSurfaceScope) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        TransformedSurface(width, i10, transformationInfo3, implementationMode3, modifierLayout, (Function1) objRememberedValue4, composerStartRestartGroup, i3 & 896, 0);
                        composerStartRestartGroup.endMovableGroup();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endReplaceableGroup();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier3 = modifier2;
                        transformationInfo4 = transformationInfo3;
                        contentScale3 = crop;
                        alignment3 = alignment2;
                        mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        if ((i2 & 4) != 0) {
                            i3 &= -897;
                        }
                    }
                    crop = contentScale2;
                    alignment2 = center;
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(2052669900, i3, -1, "androidx.camera.viewfinder.compose.Viewfinder (Viewfinder.kt:107)");
                    }
                    Modifier modifierFillMaxSize$default2 = SizeKt.fillMaxSize$default(ClipKt.clipToBounds(modifier2), 0.0f, 1, null);
                    composerStartRestartGroup.startReplaceableGroup(733328855);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierFillMaxSize$default2);
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    composerM5689constructorimpl = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyRememberBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM5689constructorimpl.getInserting()) {
                        composerM5689constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM5689constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composerM5689constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM5689constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    function3ModifierMaterializerOf2.invoke(SkippableUpdater.m5663boximpl(SkippableUpdater.m5664constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1501434869, "C:Viewfinder.kt#85v359");
                    composerStartRestartGroup.startMovableGroup(-782850610, viewfinderSurfaceRequest);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "110@5817L7,114@6000L158,122@6500L134,132@6937L3163,182@10116L744,126@6648L4212");
                    ProvidableCompositionLocal<Configuration> localConfiguration2 = AndroidCompositionLocals_androidKt.getLocalConfiguration();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume2 = composerStartRestartGroup.consume(localConfiguration2);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    layoutDirection = ((Configuration) objConsume2).getLayoutDirection();
                    width = viewfinderSurfaceRequest.getWidth();
                    height = viewfinderSurfaceRequest.getHeight();
                    implementationMode = viewfinderSurfaceRequest.getImplementationMode();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -782847324, "CC(remember):Viewfinder.kt#9igjgp");
                    if (implementationMode == null) {
                        iOrdinal = -1;
                    } else {
                        iOrdinal = implementationMode.ordinal();
                    }
                    zChanged = composerStartRestartGroup.changed(iOrdinal);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        implementationMode2 = viewfinderSurfaceRequest.getImplementationMode();
                        if (implementationMode2 == null) {
                            implementationMode2 = ViewfinderDefaults.getImplementationMode();
                        }
                        objRememberedValue = implementationMode2;
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        implementationMode2 = viewfinderSurfaceRequest.getImplementationMode();
                        if (implementationMode2 == null) {
                            implementationMode2 = ViewfinderDefaults.getImplementationMode();
                        }
                        objRememberedValue = implementationMode2;
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    implementationMode3 = (ImplementationMode) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -782831348, "CC(remember):Viewfinder.kt#9igjgp");
                    zChanged2 = composerStartRestartGroup.changed(implementationMode3.ordinal());
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2) {
                        if (implementationMode3 == ImplementationMode.EMBEDDED) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z), null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        if (implementationMode3 == ImplementationMode.EMBEDDED) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z), null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    mutableState = (MutableState) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -782814335, "CC(remember):Viewfinder.kt#9igjgp");
                    boolean zChanged5 = composerStartRestartGroup.changed(width) | composerStartRestartGroup.changed(height) | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changedInstance(transformationInfo2) | composerStartRestartGroup.changed(layoutDirection);
                    if ((i3 & 458752) == 131072) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean z9 = z2 | zChanged5;
                    if ((57344 & i3) == 16384) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    boolean z10 = z9 | z3;
                    if ((i3 & 7168) != 2048) {
                        z4 = true;
                    } else {
                        z4 = true;
                    }
                    z5 = z10 | z4;
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (z5) {
                        mutableCoordinateTransformer2 = mutableCoordinateTransformer4;
                        transformationInfo3 = transformationInfo2;
                        i10 = height;
                        objRememberedValue3 = new Function3() { // from class: androidx.camera.viewfinder.compose.ViewfinderKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return ViewfinderKt.Viewfinder$lambda$0$4$0(width, i10, transformationInfo3, layoutDirection, crop, alignment2, mutableCoordinateTransformer2, mutableState, (MeasureScope) obj, (Measurable) obj2, (Constraints) obj3);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        mutableCoordinateTransformer2 = mutableCoordinateTransformer4;
                        transformationInfo3 = transformationInfo2;
                        i10 = height;
                        objRememberedValue3 = new Function3() { // from class: androidx.camera.viewfinder.compose.ViewfinderKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return ViewfinderKt.Viewfinder$lambda$0$4$0(width, i10, transformationInfo3, layoutDirection, crop, alignment2, mutableCoordinateTransformer2, mutableState, (MeasureScope) obj, (Measurable) obj2, (Constraints) obj3);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Modifier modifierLayout2 = LayoutModifierKt.layout(companion2, (Function3) objRememberedValue3);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -782715026, "CC(remember):Viewfinder.kt#9igjgp");
                    boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(viewfinderSurfaceRequest);
                    if ((3670016 & i3) == 1048576) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    zChanged3 = zChangedInstance3 | z6 | composerStartRestartGroup.changed(mutableState);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged3) {
                        objRememberedValue4 = new Function1() { // from class: androidx.camera.viewfinder.compose.ViewfinderKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ViewfinderKt.Viewfinder$lambda$0$5$0(viewfinderSurfaceRequest, function1, mutableState, (ViewfinderExternalSurfaceScope) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    } else {
                        objRememberedValue4 = new Function1() { // from class: androidx.camera.viewfinder.compose.ViewfinderKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ViewfinderKt.Viewfinder$lambda$0$5$0(viewfinderSurfaceRequest, function1, mutableState, (ViewfinderExternalSurfaceScope) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    TransformedSurface(width, i10, transformationInfo3, implementationMode3, modifierLayout2, (Function1) objRememberedValue4, composerStartRestartGroup, i3 & 896, 0);
                    composerStartRestartGroup.endMovableGroup();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier2;
                    transformationInfo4 = transformationInfo3;
                    contentScale3 = crop;
                    alignment3 = alignment2;
                    mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.camera.viewfinder.compose.ViewfinderKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ViewfinderKt.Viewfinder$lambda$1(viewfinderSurfaceRequest, modifier3, transformationInfo4, mutableCoordinateTransformer3, alignment3, contentScale3, function1, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            center = alignment;
            i8 = i2 & 32;
            if (i8 != 0) {
                i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                contentScale2 = contentScale;
            } else {
                contentScale2 = contentScale;
                if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changed(contentScale2)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i3 |= i9;
                }
            }
            if ((i & 1572864) == 0) {
                if (composerStartRestartGroup.changedInstance(function1)) {
                    i11 = 1048576;
                } else {
                    i11 = 524288;
                }
                i3 |= i11;
            }
            if ((i3 & 599187) != 599186) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                        transformationInfo2 = TransformationInfo.DEFAULT;
                    }
                    if (i4 != 0) {
                        mutableCoordinateTransformer4 = null;
                    }
                    if (i6 != 0) {
                        center = Alignment.INSTANCE.getCenter();
                    }
                    if (i8 != 0) {
                        crop = ContentScale.INSTANCE.getCrop();
                    } else {
                        crop = contentScale2;
                    }
                } else {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                        transformationInfo2 = TransformationInfo.DEFAULT;
                    }
                    if (i4 != 0) {
                        mutableCoordinateTransformer4 = null;
                    }
                    if (i6 != 0) {
                        center = Alignment.INSTANCE.getCenter();
                    }
                    if (i8 != 0) {
                        crop = ContentScale.INSTANCE.getCrop();
                    } else {
                        crop = contentScale2;
                    }
                }
                alignment2 = center;
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(2052669900, i3, -1, "androidx.camera.viewfinder.compose.Viewfinder (Viewfinder.kt:107)");
                }
                Modifier modifierFillMaxSize$default3 = SizeKt.fillMaxSize$default(ClipKt.clipToBounds(modifier2), 0.0f, 1, null);
                composerStartRestartGroup.startReplaceableGroup(733328855);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy3 = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierFillMaxSize$default3);
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM5689constructorimpl = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyRememberBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM5689constructorimpl.getInserting()) {
                    composerM5689constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM5689constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM5689constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM5689constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                function3ModifierMaterializerOf3.invoke(SkippableUpdater.m5663boximpl(SkippableUpdater.m5664constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1501434869, "C:Viewfinder.kt#85v359");
                composerStartRestartGroup.startMovableGroup(-782850610, viewfinderSurfaceRequest);
                ComposerKt.sourceInformation(composerStartRestartGroup, "110@5817L7,114@6000L158,122@6500L134,132@6937L3163,182@10116L744,126@6648L4212");
                ProvidableCompositionLocal<Configuration> localConfiguration3 = AndroidCompositionLocals_androidKt.getLocalConfiguration();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume3 = composerStartRestartGroup.consume(localConfiguration3);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                layoutDirection = ((Configuration) objConsume3).getLayoutDirection();
                width = viewfinderSurfaceRequest.getWidth();
                height = viewfinderSurfaceRequest.getHeight();
                implementationMode = viewfinderSurfaceRequest.getImplementationMode();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -782847324, "CC(remember):Viewfinder.kt#9igjgp");
                if (implementationMode == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = implementationMode.ordinal();
                }
                zChanged = composerStartRestartGroup.changed(iOrdinal);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    implementationMode2 = viewfinderSurfaceRequest.getImplementationMode();
                    if (implementationMode2 == null) {
                        implementationMode2 = ViewfinderDefaults.getImplementationMode();
                    }
                    objRememberedValue = implementationMode2;
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    implementationMode2 = viewfinderSurfaceRequest.getImplementationMode();
                    if (implementationMode2 == null) {
                        implementationMode2 = ViewfinderDefaults.getImplementationMode();
                    }
                    objRememberedValue = implementationMode2;
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                implementationMode3 = (ImplementationMode) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -782831348, "CC(remember):Viewfinder.kt#9igjgp");
                zChanged2 = composerStartRestartGroup.changed(implementationMode3.ordinal());
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChanged2) {
                    if (implementationMode3 == ImplementationMode.EMBEDDED) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    if (implementationMode3 == ImplementationMode.EMBEDDED) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableState = (MutableState) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier.Companion companion3 = Modifier.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -782814335, "CC(remember):Viewfinder.kt#9igjgp");
                boolean zChanged6 = composerStartRestartGroup.changed(width) | composerStartRestartGroup.changed(height) | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changedInstance(transformationInfo2) | composerStartRestartGroup.changed(layoutDirection);
                if ((i3 & 458752) == 131072) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z11 = z2 | zChanged6;
                if ((57344 & i3) == 16384) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z12 = z11 | z3;
                if ((i3 & 7168) != 2048) {
                    z4 = true;
                } else {
                    z4 = true;
                }
                z5 = z12 | z4;
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (z5) {
                    mutableCoordinateTransformer2 = mutableCoordinateTransformer4;
                    transformationInfo3 = transformationInfo2;
                    i10 = height;
                    objRememberedValue3 = new Function3() { // from class: androidx.camera.viewfinder.compose.ViewfinderKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return ViewfinderKt.Viewfinder$lambda$0$4$0(width, i10, transformationInfo3, layoutDirection, crop, alignment2, mutableCoordinateTransformer2, mutableState, (MeasureScope) obj, (Measurable) obj2, (Constraints) obj3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    mutableCoordinateTransformer2 = mutableCoordinateTransformer4;
                    transformationInfo3 = transformationInfo2;
                    i10 = height;
                    objRememberedValue3 = new Function3() { // from class: androidx.camera.viewfinder.compose.ViewfinderKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return ViewfinderKt.Viewfinder$lambda$0$4$0(width, i10, transformationInfo3, layoutDirection, crop, alignment2, mutableCoordinateTransformer2, mutableState, (MeasureScope) obj, (Measurable) obj2, (Constraints) obj3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifierLayout3 = LayoutModifierKt.layout(companion3, (Function3) objRememberedValue3);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -782715026, "CC(remember):Viewfinder.kt#9igjgp");
                boolean zChangedInstance4 = composerStartRestartGroup.changedInstance(viewfinderSurfaceRequest);
                if ((3670016 & i3) == 1048576) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                zChanged3 = zChangedInstance4 | z6 | composerStartRestartGroup.changed(mutableState);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (!zChanged3) {
                    objRememberedValue4 = new Function1() { // from class: androidx.camera.viewfinder.compose.ViewfinderKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ViewfinderKt.Viewfinder$lambda$0$5$0(viewfinderSurfaceRequest, function1, mutableState, (ViewfinderExternalSurfaceScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                } else {
                    objRememberedValue4 = new Function1() { // from class: androidx.camera.viewfinder.compose.ViewfinderKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ViewfinderKt.Viewfinder$lambda$0$5$0(viewfinderSurfaceRequest, function1, mutableState, (ViewfinderExternalSurfaceScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                TransformedSurface(width, i10, transformationInfo3, implementationMode3, modifierLayout3, (Function1) objRememberedValue4, composerStartRestartGroup, i3 & 896, 0);
                composerStartRestartGroup.endMovableGroup();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier2;
                transformationInfo4 = transformationInfo3;
                contentScale3 = crop;
                alignment3 = alignment2;
                mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                        transformationInfo2 = TransformationInfo.DEFAULT;
                    }
                    if (i4 != 0) {
                        mutableCoordinateTransformer4 = null;
                    }
                    if (i6 != 0) {
                        center = Alignment.INSTANCE.getCenter();
                    }
                    if (i8 != 0) {
                        crop = ContentScale.INSTANCE.getCrop();
                    } else {
                        crop = contentScale2;
                    }
                } else {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                        transformationInfo2 = TransformationInfo.DEFAULT;
                    }
                    if (i4 != 0) {
                        mutableCoordinateTransformer4 = null;
                    }
                    if (i6 != 0) {
                        center = Alignment.INSTANCE.getCenter();
                    }
                    if (i8 != 0) {
                        crop = ContentScale.INSTANCE.getCrop();
                    } else {
                        crop = contentScale2;
                    }
                }
                alignment2 = center;
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(2052669900, i3, -1, "androidx.camera.viewfinder.compose.Viewfinder (Viewfinder.kt:107)");
                }
                Modifier modifierFillMaxSize$default4 = SizeKt.fillMaxSize$default(ClipKt.clipToBounds(modifier2), 0.0f, 1, null);
                composerStartRestartGroup.startReplaceableGroup(733328855);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy4 = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(modifierFillMaxSize$default4);
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM5689constructorimpl = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyRememberBoxMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM5689constructorimpl.getInserting()) {
                    composerM5689constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM5689constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM5689constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM5689constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                function3ModifierMaterializerOf4.invoke(SkippableUpdater.m5663boximpl(SkippableUpdater.m5664constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1501434869, "C:Viewfinder.kt#85v359");
                composerStartRestartGroup.startMovableGroup(-782850610, viewfinderSurfaceRequest);
                ComposerKt.sourceInformation(composerStartRestartGroup, "110@5817L7,114@6000L158,122@6500L134,132@6937L3163,182@10116L744,126@6648L4212");
                ProvidableCompositionLocal<Configuration> localConfiguration4 = AndroidCompositionLocals_androidKt.getLocalConfiguration();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume4 = composerStartRestartGroup.consume(localConfiguration4);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                layoutDirection = ((Configuration) objConsume4).getLayoutDirection();
                width = viewfinderSurfaceRequest.getWidth();
                height = viewfinderSurfaceRequest.getHeight();
                implementationMode = viewfinderSurfaceRequest.getImplementationMode();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -782847324, "CC(remember):Viewfinder.kt#9igjgp");
                if (implementationMode == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = implementationMode.ordinal();
                }
                zChanged = composerStartRestartGroup.changed(iOrdinal);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    implementationMode2 = viewfinderSurfaceRequest.getImplementationMode();
                    if (implementationMode2 == null) {
                        implementationMode2 = ViewfinderDefaults.getImplementationMode();
                    }
                    objRememberedValue = implementationMode2;
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    implementationMode2 = viewfinderSurfaceRequest.getImplementationMode();
                    if (implementationMode2 == null) {
                        implementationMode2 = ViewfinderDefaults.getImplementationMode();
                    }
                    objRememberedValue = implementationMode2;
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                implementationMode3 = (ImplementationMode) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -782831348, "CC(remember):Viewfinder.kt#9igjgp");
                zChanged2 = composerStartRestartGroup.changed(implementationMode3.ordinal());
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChanged2) {
                    if (implementationMode3 == ImplementationMode.EMBEDDED) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    if (implementationMode3 == ImplementationMode.EMBEDDED) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableState = (MutableState) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier.Companion companion4 = Modifier.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -782814335, "CC(remember):Viewfinder.kt#9igjgp");
                boolean zChanged7 = composerStartRestartGroup.changed(width) | composerStartRestartGroup.changed(height) | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changedInstance(transformationInfo2) | composerStartRestartGroup.changed(layoutDirection);
                if ((i3 & 458752) == 131072) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z13 = z2 | zChanged7;
                if ((57344 & i3) == 16384) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z14 = z13 | z3;
                if ((i3 & 7168) != 2048) {
                    z4 = true;
                } else {
                    z4 = true;
                }
                z5 = z14 | z4;
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (z5) {
                    mutableCoordinateTransformer2 = mutableCoordinateTransformer4;
                    transformationInfo3 = transformationInfo2;
                    i10 = height;
                    objRememberedValue3 = new Function3() { // from class: androidx.camera.viewfinder.compose.ViewfinderKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return ViewfinderKt.Viewfinder$lambda$0$4$0(width, i10, transformationInfo3, layoutDirection, crop, alignment2, mutableCoordinateTransformer2, mutableState, (MeasureScope) obj, (Measurable) obj2, (Constraints) obj3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    mutableCoordinateTransformer2 = mutableCoordinateTransformer4;
                    transformationInfo3 = transformationInfo2;
                    i10 = height;
                    objRememberedValue3 = new Function3() { // from class: androidx.camera.viewfinder.compose.ViewfinderKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return ViewfinderKt.Viewfinder$lambda$0$4$0(width, i10, transformationInfo3, layoutDirection, crop, alignment2, mutableCoordinateTransformer2, mutableState, (MeasureScope) obj, (Measurable) obj2, (Constraints) obj3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifierLayout4 = LayoutModifierKt.layout(companion4, (Function3) objRememberedValue3);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -782715026, "CC(remember):Viewfinder.kt#9igjgp");
                boolean zChangedInstance5 = composerStartRestartGroup.changedInstance(viewfinderSurfaceRequest);
                if ((3670016 & i3) == 1048576) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                zChanged3 = zChangedInstance5 | z6 | composerStartRestartGroup.changed(mutableState);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (!zChanged3) {
                    objRememberedValue4 = new Function1() { // from class: androidx.camera.viewfinder.compose.ViewfinderKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ViewfinderKt.Viewfinder$lambda$0$5$0(viewfinderSurfaceRequest, function1, mutableState, (ViewfinderExternalSurfaceScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                } else {
                    objRememberedValue4 = new Function1() { // from class: androidx.camera.viewfinder.compose.ViewfinderKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ViewfinderKt.Viewfinder$lambda$0$5$0(viewfinderSurfaceRequest, function1, mutableState, (ViewfinderExternalSurfaceScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                TransformedSurface(width, i10, transformationInfo3, implementationMode3, modifierLayout4, (Function1) objRememberedValue4, composerStartRestartGroup, i3 & 896, 0);
                composerStartRestartGroup.endMovableGroup();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier2;
                transformationInfo4 = transformationInfo3;
                contentScale3 = crop;
                alignment3 = alignment2;
                mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.camera.viewfinder.compose.ViewfinderKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ViewfinderKt.Viewfinder$lambda$1(viewfinderSurfaceRequest, modifier3, transformationInfo4, mutableCoordinateTransformer3, alignment3, contentScale3, function1, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        modifier2 = modifier;
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                transformationInfo2 = transformationInfo;
                if (composerStartRestartGroup.changedInstance(transformationInfo2)) {
                }
                i3 |= i13;
            } else {
                transformationInfo2 = transformationInfo;
            }
            i3 |= i13;
        } else {
            transformationInfo2 = transformationInfo;
        }
        i4 = i2 & 8;
        if (i4 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            if ((i & 4096) == 0) {
                zChangedInstance = composerStartRestartGroup.changed(mutableCoordinateTransformer4);
            } else {
                zChangedInstance = composerStartRestartGroup.changedInstance(mutableCoordinateTransformer4);
            }
            if (zChangedInstance) {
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
                i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                contentScale2 = contentScale;
            } else {
                contentScale2 = contentScale;
                if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changed(contentScale2)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i3 |= i9;
                }
            }
            if ((i & 1572864) == 0) {
                if (composerStartRestartGroup.changedInstance(function1)) {
                    i11 = 1048576;
                } else {
                    i11 = 524288;
                }
                i3 |= i11;
            }
            if ((i3 & 599187) != 599186) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                        transformationInfo2 = TransformationInfo.DEFAULT;
                    }
                    if (i4 != 0) {
                        mutableCoordinateTransformer4 = null;
                    }
                    if (i6 != 0) {
                        center = Alignment.INSTANCE.getCenter();
                    }
                    if (i8 != 0) {
                        crop = ContentScale.INSTANCE.getCrop();
                    } else {
                        crop = contentScale2;
                    }
                } else {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                        transformationInfo2 = TransformationInfo.DEFAULT;
                    }
                    if (i4 != 0) {
                        mutableCoordinateTransformer4 = null;
                    }
                    if (i6 != 0) {
                        center = Alignment.INSTANCE.getCenter();
                    }
                    if (i8 != 0) {
                        crop = ContentScale.INSTANCE.getCrop();
                    } else {
                        crop = contentScale2;
                    }
                }
                alignment2 = center;
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(2052669900, i3, -1, "androidx.camera.viewfinder.compose.Viewfinder (Viewfinder.kt:107)");
                }
                Modifier modifierFillMaxSize$default5 = SizeKt.fillMaxSize$default(ClipKt.clipToBounds(modifier2), 0.0f, 1, null);
                composerStartRestartGroup.startReplaceableGroup(733328855);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy5 = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf5 = LayoutKt.modifierMaterializerOf(modifierFillMaxSize$default5);
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM5689constructorimpl = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyRememberBoxMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM5689constructorimpl.getInserting()) {
                    composerM5689constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM5689constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM5689constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM5689constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                function3ModifierMaterializerOf5.invoke(SkippableUpdater.m5663boximpl(SkippableUpdater.m5664constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1501434869, "C:Viewfinder.kt#85v359");
                composerStartRestartGroup.startMovableGroup(-782850610, viewfinderSurfaceRequest);
                ComposerKt.sourceInformation(composerStartRestartGroup, "110@5817L7,114@6000L158,122@6500L134,132@6937L3163,182@10116L744,126@6648L4212");
                ProvidableCompositionLocal<Configuration> localConfiguration5 = AndroidCompositionLocals_androidKt.getLocalConfiguration();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume5 = composerStartRestartGroup.consume(localConfiguration5);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                layoutDirection = ((Configuration) objConsume5).getLayoutDirection();
                width = viewfinderSurfaceRequest.getWidth();
                height = viewfinderSurfaceRequest.getHeight();
                implementationMode = viewfinderSurfaceRequest.getImplementationMode();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -782847324, "CC(remember):Viewfinder.kt#9igjgp");
                if (implementationMode == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = implementationMode.ordinal();
                }
                zChanged = composerStartRestartGroup.changed(iOrdinal);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    implementationMode2 = viewfinderSurfaceRequest.getImplementationMode();
                    if (implementationMode2 == null) {
                        implementationMode2 = ViewfinderDefaults.getImplementationMode();
                    }
                    objRememberedValue = implementationMode2;
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    implementationMode2 = viewfinderSurfaceRequest.getImplementationMode();
                    if (implementationMode2 == null) {
                        implementationMode2 = ViewfinderDefaults.getImplementationMode();
                    }
                    objRememberedValue = implementationMode2;
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                implementationMode3 = (ImplementationMode) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -782831348, "CC(remember):Viewfinder.kt#9igjgp");
                zChanged2 = composerStartRestartGroup.changed(implementationMode3.ordinal());
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChanged2) {
                    if (implementationMode3 == ImplementationMode.EMBEDDED) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    if (implementationMode3 == ImplementationMode.EMBEDDED) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableState = (MutableState) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier.Companion companion5 = Modifier.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -782814335, "CC(remember):Viewfinder.kt#9igjgp");
                boolean zChanged8 = composerStartRestartGroup.changed(width) | composerStartRestartGroup.changed(height) | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changedInstance(transformationInfo2) | composerStartRestartGroup.changed(layoutDirection);
                if ((i3 & 458752) == 131072) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z15 = z2 | zChanged8;
                if ((57344 & i3) == 16384) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z16 = z15 | z3;
                if ((i3 & 7168) != 2048) {
                    z4 = true;
                } else {
                    z4 = true;
                }
                z5 = z16 | z4;
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (z5) {
                    mutableCoordinateTransformer2 = mutableCoordinateTransformer4;
                    transformationInfo3 = transformationInfo2;
                    i10 = height;
                    objRememberedValue3 = new Function3() { // from class: androidx.camera.viewfinder.compose.ViewfinderKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return ViewfinderKt.Viewfinder$lambda$0$4$0(width, i10, transformationInfo3, layoutDirection, crop, alignment2, mutableCoordinateTransformer2, mutableState, (MeasureScope) obj, (Measurable) obj2, (Constraints) obj3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    mutableCoordinateTransformer2 = mutableCoordinateTransformer4;
                    transformationInfo3 = transformationInfo2;
                    i10 = height;
                    objRememberedValue3 = new Function3() { // from class: androidx.camera.viewfinder.compose.ViewfinderKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return ViewfinderKt.Viewfinder$lambda$0$4$0(width, i10, transformationInfo3, layoutDirection, crop, alignment2, mutableCoordinateTransformer2, mutableState, (MeasureScope) obj, (Measurable) obj2, (Constraints) obj3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifierLayout5 = LayoutModifierKt.layout(companion5, (Function3) objRememberedValue3);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -782715026, "CC(remember):Viewfinder.kt#9igjgp");
                boolean zChangedInstance6 = composerStartRestartGroup.changedInstance(viewfinderSurfaceRequest);
                if ((3670016 & i3) == 1048576) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                zChanged3 = zChangedInstance6 | z6 | composerStartRestartGroup.changed(mutableState);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (!zChanged3) {
                    objRememberedValue4 = new Function1() { // from class: androidx.camera.viewfinder.compose.ViewfinderKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ViewfinderKt.Viewfinder$lambda$0$5$0(viewfinderSurfaceRequest, function1, mutableState, (ViewfinderExternalSurfaceScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                } else {
                    objRememberedValue4 = new Function1() { // from class: androidx.camera.viewfinder.compose.ViewfinderKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ViewfinderKt.Viewfinder$lambda$0$5$0(viewfinderSurfaceRequest, function1, mutableState, (ViewfinderExternalSurfaceScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                TransformedSurface(width, i10, transformationInfo3, implementationMode3, modifierLayout5, (Function1) objRememberedValue4, composerStartRestartGroup, i3 & 896, 0);
                composerStartRestartGroup.endMovableGroup();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier2;
                transformationInfo4 = transformationInfo3;
                contentScale3 = crop;
                alignment3 = alignment2;
                mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                        transformationInfo2 = TransformationInfo.DEFAULT;
                    }
                    if (i4 != 0) {
                        mutableCoordinateTransformer4 = null;
                    }
                    if (i6 != 0) {
                        center = Alignment.INSTANCE.getCenter();
                    }
                    if (i8 != 0) {
                        crop = ContentScale.INSTANCE.getCrop();
                    } else {
                        crop = contentScale2;
                    }
                } else {
                    if (i12 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                        transformationInfo2 = TransformationInfo.DEFAULT;
                    }
                    if (i4 != 0) {
                        mutableCoordinateTransformer4 = null;
                    }
                    if (i6 != 0) {
                        center = Alignment.INSTANCE.getCenter();
                    }
                    if (i8 != 0) {
                        crop = ContentScale.INSTANCE.getCrop();
                    } else {
                        crop = contentScale2;
                    }
                }
                alignment2 = center;
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(2052669900, i3, -1, "androidx.camera.viewfinder.compose.Viewfinder (Viewfinder.kt:107)");
                }
                Modifier modifierFillMaxSize$default6 = SizeKt.fillMaxSize$default(ClipKt.clipToBounds(modifier2), 0.0f, 1, null);
                composerStartRestartGroup.startReplaceableGroup(733328855);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyRememberBoxMeasurePolicy6 = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap6 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf6 = LayoutKt.modifierMaterializerOf(modifierFillMaxSize$default6);
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM5689constructorimpl = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyRememberBoxMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM5689constructorimpl.getInserting()) {
                    composerM5689constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM5689constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM5689constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    composerM5689constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                function3ModifierMaterializerOf6.invoke(SkippableUpdater.m5663boximpl(SkippableUpdater.m5664constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1501434869, "C:Viewfinder.kt#85v359");
                composerStartRestartGroup.startMovableGroup(-782850610, viewfinderSurfaceRequest);
                ComposerKt.sourceInformation(composerStartRestartGroup, "110@5817L7,114@6000L158,122@6500L134,132@6937L3163,182@10116L744,126@6648L4212");
                ProvidableCompositionLocal<Configuration> localConfiguration6 = AndroidCompositionLocals_androidKt.getLocalConfiguration();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume6 = composerStartRestartGroup.consume(localConfiguration6);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                layoutDirection = ((Configuration) objConsume6).getLayoutDirection();
                width = viewfinderSurfaceRequest.getWidth();
                height = viewfinderSurfaceRequest.getHeight();
                implementationMode = viewfinderSurfaceRequest.getImplementationMode();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -782847324, "CC(remember):Viewfinder.kt#9igjgp");
                if (implementationMode == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = implementationMode.ordinal();
                }
                zChanged = composerStartRestartGroup.changed(iOrdinal);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    implementationMode2 = viewfinderSurfaceRequest.getImplementationMode();
                    if (implementationMode2 == null) {
                        implementationMode2 = ViewfinderDefaults.getImplementationMode();
                    }
                    objRememberedValue = implementationMode2;
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    implementationMode2 = viewfinderSurfaceRequest.getImplementationMode();
                    if (implementationMode2 == null) {
                        implementationMode2 = ViewfinderDefaults.getImplementationMode();
                    }
                    objRememberedValue = implementationMode2;
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                implementationMode3 = (ImplementationMode) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -782831348, "CC(remember):Viewfinder.kt#9igjgp");
                zChanged2 = composerStartRestartGroup.changed(implementationMode3.ordinal());
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChanged2) {
                    if (implementationMode3 == ImplementationMode.EMBEDDED) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    if (implementationMode3 == ImplementationMode.EMBEDDED) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableState = (MutableState) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier.Companion companion6 = Modifier.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -782814335, "CC(remember):Viewfinder.kt#9igjgp");
                boolean zChanged9 = composerStartRestartGroup.changed(width) | composerStartRestartGroup.changed(height) | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changedInstance(transformationInfo2) | composerStartRestartGroup.changed(layoutDirection);
                if ((i3 & 458752) == 131072) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z17 = z2 | zChanged9;
                if ((57344 & i3) == 16384) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z18 = z17 | z3;
                if ((i3 & 7168) != 2048) {
                    z4 = true;
                } else {
                    z4 = true;
                }
                z5 = z18 | z4;
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (z5) {
                    mutableCoordinateTransformer2 = mutableCoordinateTransformer4;
                    transformationInfo3 = transformationInfo2;
                    i10 = height;
                    objRememberedValue3 = new Function3() { // from class: androidx.camera.viewfinder.compose.ViewfinderKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return ViewfinderKt.Viewfinder$lambda$0$4$0(width, i10, transformationInfo3, layoutDirection, crop, alignment2, mutableCoordinateTransformer2, mutableState, (MeasureScope) obj, (Measurable) obj2, (Constraints) obj3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    mutableCoordinateTransformer2 = mutableCoordinateTransformer4;
                    transformationInfo3 = transformationInfo2;
                    i10 = height;
                    objRememberedValue3 = new Function3() { // from class: androidx.camera.viewfinder.compose.ViewfinderKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return ViewfinderKt.Viewfinder$lambda$0$4$0(width, i10, transformationInfo3, layoutDirection, crop, alignment2, mutableCoordinateTransformer2, mutableState, (MeasureScope) obj, (Measurable) obj2, (Constraints) obj3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifierLayout6 = LayoutModifierKt.layout(companion6, (Function3) objRememberedValue3);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -782715026, "CC(remember):Viewfinder.kt#9igjgp");
                boolean zChangedInstance7 = composerStartRestartGroup.changedInstance(viewfinderSurfaceRequest);
                if ((3670016 & i3) == 1048576) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                zChanged3 = zChangedInstance7 | z6 | composerStartRestartGroup.changed(mutableState);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (!zChanged3) {
                    objRememberedValue4 = new Function1() { // from class: androidx.camera.viewfinder.compose.ViewfinderKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ViewfinderKt.Viewfinder$lambda$0$5$0(viewfinderSurfaceRequest, function1, mutableState, (ViewfinderExternalSurfaceScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                } else {
                    objRememberedValue4 = new Function1() { // from class: androidx.camera.viewfinder.compose.ViewfinderKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ViewfinderKt.Viewfinder$lambda$0$5$0(viewfinderSurfaceRequest, function1, mutableState, (ViewfinderExternalSurfaceScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                TransformedSurface(width, i10, transformationInfo3, implementationMode3, modifierLayout6, (Function1) objRememberedValue4, composerStartRestartGroup, i3 & 896, 0);
                composerStartRestartGroup.endMovableGroup();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier2;
                transformationInfo4 = transformationInfo3;
                contentScale3 = crop;
                alignment3 = alignment2;
                mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.camera.viewfinder.compose.ViewfinderKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ViewfinderKt.Viewfinder$lambda$1(viewfinderSurfaceRequest, modifier3, transformationInfo4, mutableCoordinateTransformer3, alignment3, contentScale3, function1, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        center = alignment;
        i8 = i2 & 32;
        if (i8 != 0) {
            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            contentScale2 = contentScale;
        } else {
            contentScale2 = contentScale;
            if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                if (composerStartRestartGroup.changed(contentScale2)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i3 |= i9;
            }
        }
        if ((i & 1572864) == 0) {
            if (composerStartRestartGroup.changedInstance(function1)) {
                i11 = 1048576;
            } else {
                i11 = 524288;
            }
            i3 |= i11;
        }
        if ((i3 & 599187) != 599186) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i12 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                    transformationInfo2 = TransformationInfo.DEFAULT;
                }
                if (i4 != 0) {
                    mutableCoordinateTransformer4 = null;
                }
                if (i6 != 0) {
                    center = Alignment.INSTANCE.getCenter();
                }
                if (i8 != 0) {
                    crop = ContentScale.INSTANCE.getCrop();
                } else {
                    crop = contentScale2;
                }
            } else {
                if (i12 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                    transformationInfo2 = TransformationInfo.DEFAULT;
                }
                if (i4 != 0) {
                    mutableCoordinateTransformer4 = null;
                }
                if (i6 != 0) {
                    center = Alignment.INSTANCE.getCenter();
                }
                if (i8 != 0) {
                    crop = ContentScale.INSTANCE.getCrop();
                } else {
                    crop = contentScale2;
                }
            }
            alignment2 = center;
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2052669900, i3, -1, "androidx.camera.viewfinder.compose.Viewfinder (Viewfinder.kt:107)");
            }
            Modifier modifierFillMaxSize$default7 = SizeKt.fillMaxSize$default(ClipKt.clipToBounds(modifier2), 0.0f, 1, null);
            composerStartRestartGroup.startReplaceableGroup(733328855);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy7 = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap7 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf7 = LayoutKt.modifierMaterializerOf(modifierFillMaxSize$default7);
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            composerM5689constructorimpl = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyRememberBoxMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM5689constructorimpl.getInserting()) {
                composerM5689constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM5689constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                composerM5689constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM5689constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf7.invoke(SkippableUpdater.m5663boximpl(SkippableUpdater.m5664constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance7 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1501434869, "C:Viewfinder.kt#85v359");
            composerStartRestartGroup.startMovableGroup(-782850610, viewfinderSurfaceRequest);
            ComposerKt.sourceInformation(composerStartRestartGroup, "110@5817L7,114@6000L158,122@6500L134,132@6937L3163,182@10116L744,126@6648L4212");
            ProvidableCompositionLocal<Configuration> localConfiguration7 = AndroidCompositionLocals_androidKt.getLocalConfiguration();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume7 = composerStartRestartGroup.consume(localConfiguration7);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            layoutDirection = ((Configuration) objConsume7).getLayoutDirection();
            width = viewfinderSurfaceRequest.getWidth();
            height = viewfinderSurfaceRequest.getHeight();
            implementationMode = viewfinderSurfaceRequest.getImplementationMode();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -782847324, "CC(remember):Viewfinder.kt#9igjgp");
            if (implementationMode == null) {
                iOrdinal = -1;
            } else {
                iOrdinal = implementationMode.ordinal();
            }
            zChanged = composerStartRestartGroup.changed(iOrdinal);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                implementationMode2 = viewfinderSurfaceRequest.getImplementationMode();
                if (implementationMode2 == null) {
                    implementationMode2 = ViewfinderDefaults.getImplementationMode();
                }
                objRememberedValue = implementationMode2;
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                implementationMode2 = viewfinderSurfaceRequest.getImplementationMode();
                if (implementationMode2 == null) {
                    implementationMode2 = ViewfinderDefaults.getImplementationMode();
                }
                objRememberedValue = implementationMode2;
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            implementationMode3 = (ImplementationMode) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -782831348, "CC(remember):Viewfinder.kt#9igjgp");
            zChanged2 = composerStartRestartGroup.changed(implementationMode3.ordinal());
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (!zChanged2) {
                if (implementationMode3 == ImplementationMode.EMBEDDED) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                if (implementationMode3 == ImplementationMode.EMBEDDED) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            mutableState = (MutableState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier.Companion companion7 = Modifier.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -782814335, "CC(remember):Viewfinder.kt#9igjgp");
            boolean zChanged10 = composerStartRestartGroup.changed(width) | composerStartRestartGroup.changed(height) | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changedInstance(transformationInfo2) | composerStartRestartGroup.changed(layoutDirection);
            if ((i3 & 458752) == 131072) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z19 = z2 | zChanged10;
            if ((57344 & i3) == 16384) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean z110 = z19 | z3;
            if ((i3 & 7168) != 2048) {
                z4 = true;
            } else {
                z4 = true;
            }
            z5 = z110 | z4;
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (z5) {
                mutableCoordinateTransformer2 = mutableCoordinateTransformer4;
                transformationInfo3 = transformationInfo2;
                i10 = height;
                objRememberedValue3 = new Function3() { // from class: androidx.camera.viewfinder.compose.ViewfinderKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return ViewfinderKt.Viewfinder$lambda$0$4$0(width, i10, transformationInfo3, layoutDirection, crop, alignment2, mutableCoordinateTransformer2, mutableState, (MeasureScope) obj, (Measurable) obj2, (Constraints) obj3);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            } else {
                mutableCoordinateTransformer2 = mutableCoordinateTransformer4;
                transformationInfo3 = transformationInfo2;
                i10 = height;
                objRememberedValue3 = new Function3() { // from class: androidx.camera.viewfinder.compose.ViewfinderKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return ViewfinderKt.Viewfinder$lambda$0$4$0(width, i10, transformationInfo3, layoutDirection, crop, alignment2, mutableCoordinateTransformer2, mutableState, (MeasureScope) obj, (Measurable) obj2, (Constraints) obj3);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierLayout7 = LayoutModifierKt.layout(companion7, (Function3) objRememberedValue3);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -782715026, "CC(remember):Viewfinder.kt#9igjgp");
            boolean zChangedInstance8 = composerStartRestartGroup.changedInstance(viewfinderSurfaceRequest);
            if ((3670016 & i3) == 1048576) {
                z6 = true;
            } else {
                z6 = false;
            }
            zChanged3 = zChangedInstance8 | z6 | composerStartRestartGroup.changed(mutableState);
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (!zChanged3) {
                objRememberedValue4 = new Function1() { // from class: androidx.camera.viewfinder.compose.ViewfinderKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ViewfinderKt.Viewfinder$lambda$0$5$0(viewfinderSurfaceRequest, function1, mutableState, (ViewfinderExternalSurfaceScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            } else {
                objRememberedValue4 = new Function1() { // from class: androidx.camera.viewfinder.compose.ViewfinderKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ViewfinderKt.Viewfinder$lambda$0$5$0(viewfinderSurfaceRequest, function1, mutableState, (ViewfinderExternalSurfaceScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            TransformedSurface(width, i10, transformationInfo3, implementationMode3, modifierLayout7, (Function1) objRememberedValue4, composerStartRestartGroup, i3 & 896, 0);
            composerStartRestartGroup.endMovableGroup();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier2;
            transformationInfo4 = transformationInfo3;
            contentScale3 = crop;
            alignment3 = alignment2;
            mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i12 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                    transformationInfo2 = TransformationInfo.DEFAULT;
                }
                if (i4 != 0) {
                    mutableCoordinateTransformer4 = null;
                }
                if (i6 != 0) {
                    center = Alignment.INSTANCE.getCenter();
                }
                if (i8 != 0) {
                    crop = ContentScale.INSTANCE.getCrop();
                } else {
                    crop = contentScale2;
                }
            } else {
                if (i12 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                    transformationInfo2 = TransformationInfo.DEFAULT;
                }
                if (i4 != 0) {
                    mutableCoordinateTransformer4 = null;
                }
                if (i6 != 0) {
                    center = Alignment.INSTANCE.getCenter();
                }
                if (i8 != 0) {
                    crop = ContentScale.INSTANCE.getCrop();
                } else {
                    crop = contentScale2;
                }
            }
            alignment2 = center;
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2052669900, i3, -1, "androidx.camera.viewfinder.compose.Viewfinder (Viewfinder.kt:107)");
            }
            Modifier modifierFillMaxSize$default8 = SizeKt.fillMaxSize$default(ClipKt.clipToBounds(modifier2), 0.0f, 1, null);
            composerStartRestartGroup.startReplaceableGroup(733328855);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy8 = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap8 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf8 = LayoutKt.modifierMaterializerOf(modifierFillMaxSize$default8);
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            composerM5689constructorimpl = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyRememberBoxMeasurePolicy8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM5689constructorimpl.getInserting()) {
                composerM5689constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM5689constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                composerM5689constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM5689constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf8.invoke(SkippableUpdater.m5663boximpl(SkippableUpdater.m5664constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance8 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1501434869, "C:Viewfinder.kt#85v359");
            composerStartRestartGroup.startMovableGroup(-782850610, viewfinderSurfaceRequest);
            ComposerKt.sourceInformation(composerStartRestartGroup, "110@5817L7,114@6000L158,122@6500L134,132@6937L3163,182@10116L744,126@6648L4212");
            ProvidableCompositionLocal<Configuration> localConfiguration8 = AndroidCompositionLocals_androidKt.getLocalConfiguration();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume8 = composerStartRestartGroup.consume(localConfiguration8);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            layoutDirection = ((Configuration) objConsume8).getLayoutDirection();
            width = viewfinderSurfaceRequest.getWidth();
            height = viewfinderSurfaceRequest.getHeight();
            implementationMode = viewfinderSurfaceRequest.getImplementationMode();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -782847324, "CC(remember):Viewfinder.kt#9igjgp");
            if (implementationMode == null) {
                iOrdinal = -1;
            } else {
                iOrdinal = implementationMode.ordinal();
            }
            zChanged = composerStartRestartGroup.changed(iOrdinal);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                implementationMode2 = viewfinderSurfaceRequest.getImplementationMode();
                if (implementationMode2 == null) {
                    implementationMode2 = ViewfinderDefaults.getImplementationMode();
                }
                objRememberedValue = implementationMode2;
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                implementationMode2 = viewfinderSurfaceRequest.getImplementationMode();
                if (implementationMode2 == null) {
                    implementationMode2 = ViewfinderDefaults.getImplementationMode();
                }
                objRememberedValue = implementationMode2;
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            implementationMode3 = (ImplementationMode) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -782831348, "CC(remember):Viewfinder.kt#9igjgp");
            zChanged2 = composerStartRestartGroup.changed(implementationMode3.ordinal());
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (!zChanged2) {
                if (implementationMode3 == ImplementationMode.EMBEDDED) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                if (implementationMode3 == ImplementationMode.EMBEDDED) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            mutableState = (MutableState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier.Companion companion8 = Modifier.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -782814335, "CC(remember):Viewfinder.kt#9igjgp");
            boolean zChanged11 = composerStartRestartGroup.changed(width) | composerStartRestartGroup.changed(height) | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changedInstance(transformationInfo2) | composerStartRestartGroup.changed(layoutDirection);
            if ((i3 & 458752) == 131072) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z111 = z2 | zChanged11;
            if ((57344 & i3) == 16384) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean z112 = z111 | z3;
            if ((i3 & 7168) != 2048) {
                z4 = true;
            } else {
                z4 = true;
            }
            z5 = z112 | z4;
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (z5) {
                mutableCoordinateTransformer2 = mutableCoordinateTransformer4;
                transformationInfo3 = transformationInfo2;
                i10 = height;
                objRememberedValue3 = new Function3() { // from class: androidx.camera.viewfinder.compose.ViewfinderKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return ViewfinderKt.Viewfinder$lambda$0$4$0(width, i10, transformationInfo3, layoutDirection, crop, alignment2, mutableCoordinateTransformer2, mutableState, (MeasureScope) obj, (Measurable) obj2, (Constraints) obj3);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            } else {
                mutableCoordinateTransformer2 = mutableCoordinateTransformer4;
                transformationInfo3 = transformationInfo2;
                i10 = height;
                objRememberedValue3 = new Function3() { // from class: androidx.camera.viewfinder.compose.ViewfinderKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return ViewfinderKt.Viewfinder$lambda$0$4$0(width, i10, transformationInfo3, layoutDirection, crop, alignment2, mutableCoordinateTransformer2, mutableState, (MeasureScope) obj, (Measurable) obj2, (Constraints) obj3);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierLayout8 = LayoutModifierKt.layout(companion8, (Function3) objRememberedValue3);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -782715026, "CC(remember):Viewfinder.kt#9igjgp");
            boolean zChangedInstance9 = composerStartRestartGroup.changedInstance(viewfinderSurfaceRequest);
            if ((3670016 & i3) == 1048576) {
                z6 = true;
            } else {
                z6 = false;
            }
            zChanged3 = zChangedInstance9 | z6 | composerStartRestartGroup.changed(mutableState);
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (!zChanged3) {
                objRememberedValue4 = new Function1() { // from class: androidx.camera.viewfinder.compose.ViewfinderKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ViewfinderKt.Viewfinder$lambda$0$5$0(viewfinderSurfaceRequest, function1, mutableState, (ViewfinderExternalSurfaceScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            } else {
                objRememberedValue4 = new Function1() { // from class: androidx.camera.viewfinder.compose.ViewfinderKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ViewfinderKt.Viewfinder$lambda$0$5$0(viewfinderSurfaceRequest, function1, mutableState, (ViewfinderExternalSurfaceScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            TransformedSurface(width, i10, transformationInfo3, implementationMode3, modifierLayout8, (Function1) objRememberedValue4, composerStartRestartGroup, i3 & 896, 0);
            composerStartRestartGroup.endMovableGroup();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier2;
            transformationInfo4 = transformationInfo3;
            contentScale3 = crop;
            alignment3 = alignment2;
            mutableCoordinateTransformer3 = mutableCoordinateTransformer2;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.camera.viewfinder.compose.ViewfinderKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ViewfinderKt.Viewfinder$lambda$1(viewfinderSurfaceRequest, modifier3, transformationInfo4, mutableCoordinateTransformer3, alignment3, contentScale3, function1, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean Viewfinder$lambda$0$2(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Viewfinder$lambda$0$3(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MeasureResult Viewfinder$lambda$0$4$0(final int i, final int i2, final TransformationInfo transformationInfo, final int i3, final ContentScale contentScale, final Alignment alignment, final MutableCoordinateTransformer mutableCoordinateTransformer, final MutableState mutableState, MeasureScope measureScope, Measurable measurable, final Constraints constraints) {
        final Placeable placeableMo8057measureBRTryo0 = measurable.mo8057measureBRTryo0(Constraints.INSTANCE.m9387fixedJhjzzOo(i, i2));
        final int iCoerceAtLeast = RangesKt.coerceAtLeast(0, (placeableMo8057measureBRTryo0.getWidth() - Constraints.m9377getMaxWidthimpl(constraints.getValue())) / 2);
        final int iCoerceAtLeast2 = RangesKt.coerceAtLeast(0, (placeableMo8057measureBRTryo0.getHeight() - Constraints.m9376getMaxHeightimpl(constraints.getValue())) / 2);
        return MeasureScope.layout$default(measureScope, placeableMo8057measureBRTryo0.getWidth(), placeableMo8057measureBRTryo0.getHeight(), null, new Function1() { // from class: androidx.camera.viewfinder.compose.ViewfinderKt$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ViewfinderKt.Viewfinder$lambda$0$4$0$0(placeableMo8057measureBRTryo0, iCoerceAtLeast, iCoerceAtLeast2, constraints, i, i2, transformationInfo, i3, contentScale, alignment, mutableCoordinateTransformer, mutableState, (Placeable.PlacementScope) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Viewfinder$lambda$0$4$0$0(Placeable placeable, int i, int i2, final Constraints constraints, final int i3, final int i4, final TransformationInfo transformationInfo, final int i5, final ContentScale contentScale, final Alignment alignment, final MutableCoordinateTransformer mutableCoordinateTransformer, final MutableState mutableState, Placeable.PlacementScope placementScope) {
        Placeable.PlacementScope.placeWithLayer$default(placementScope, placeable, i, i2, 0.0f, new Function1() { // from class: androidx.camera.viewfinder.compose.ViewfinderKt$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ViewfinderKt.Viewfinder$lambda$0$4$0$0$0(constraints, i3, i4, transformationInfo, i5, contentScale, alignment, mutableCoordinateTransformer, mutableState, (GraphicsLayerScope) obj);
            }
        }, 4, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Viewfinder$lambda$0$4$0$0$0(Constraints constraints, int i, int i2, TransformationInfo transformationInfo, int i3, ContentScale contentScale, Alignment alignment, MutableCoordinateTransformer mutableCoordinateTransformer, MutableState mutableState, GraphicsLayerScope graphicsLayerScope) {
        if (!Viewfinder$lambda$0$2(mutableState)) {
            return Unit.INSTANCE;
        }
        Matrix surfaceToViewfinderMatrix = Transformations.getSurfaceToViewfinderMatrix(new Size(Constraints.m9377getMaxWidthimpl(constraints.getValue()), Constraints.m9376getMaxHeightimpl(constraints.getValue())), new Size(i, i2), transformationInfo, i3, toInternalContentScale(contentScale), toInternalAlignment(alignment));
        if (mutableCoordinateTransformer != null) {
            float[] fArrM6831constructorimpl$default = androidx.compose.ui.graphics.Matrix.m6831constructorimpl$default(null, 1, null);
            AndroidMatrixConversions_androidKt.m6438setFromtUYjHk(fArrM6831constructorimpl$default, surfaceToViewfinderMatrix);
            androidx.compose.ui.graphics.Matrix.m6836invertimpl(fArrM6831constructorimpl$default);
            mutableCoordinateTransformer.mo1171setTransformMatrix58bKbWc(fArrM6831constructorimpl$default);
        }
        float f = i;
        float f2 = i2;
        RectF rectF = new RectF(0.0f, 0.0f, f, f2);
        surfaceToViewfinderMatrix.mapRect(rectF);
        graphicsLayerScope.mo6788setTransformOrigin__ExYCQ(TransformOriginKt.TransformOrigin(0.0f, 0.0f));
        graphicsLayerScope.setScaleX(rectF.width() / f);
        graphicsLayerScope.setScaleY(rectF.height() / f2);
        graphicsLayerScope.setTranslationX(rectF.left);
        graphicsLayerScope.setTranslationY(rectF.top);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Viewfinder$lambda$0$5$0(ViewfinderSurfaceRequest viewfinderSurfaceRequest, Function1 function1, MutableState mutableState, ViewfinderExternalSurfaceScope viewfinderExternalSurfaceScope) {
        ViewfinderInitScopeImpl viewfinderInitScopeImpl = new ViewfinderInitScopeImpl(viewfinderSurfaceRequest);
        function1.invoke(viewfinderInitScopeImpl);
        viewfinderExternalSurfaceScope.onSurface(new ViewfinderKt$Viewfinder$1$2$1$1(viewfinderInitScopeImpl, mutableState, null));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0085  */
    /* JADX WARN: Code duplicated, block: B:47:0x008b  */
    /* JADX WARN: Code duplicated, block: B:48:0x008e  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:66:0x0129  */
    /* JADX WARN: Code duplicated, block: B:68:0x015a  */
    /* JADX WARN: Code duplicated, block: B:70:0x0169  */
    /* JADX WARN: Code duplicated, block: B:73:0x0191  */
    /* JADX WARN: Code duplicated, block: B:76:0x019a  */
    /* JADX WARN: Code duplicated, block: B:78:? A[RETURN, SYNTHETIC] */
    private static final void TransformedSurface(final int i, final int i2, TransformationInfo transformationInfo, final ImplementationMode implementationMode, Modifier modifier, final Function1<? super ViewfinderExternalSurfaceScope, Unit> function1, Composer composer, final int i3, final int i4) {
        int i5;
        TransformationInfo transformationInfo2;
        Modifier modifier2;
        int i6;
        Object objRememberedValue;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        int i7;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1937073252);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TransformedSurface)P(4,3,5):Viewfinder.kt#85v359");
        if ((i3 & 6) == 0) {
            i5 = (composerStartRestartGroup.changed(i) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= composerStartRestartGroup.changed(i2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            transformationInfo2 = transformationInfo;
            i5 |= composerStartRestartGroup.changedInstance(transformationInfo2) ? 256 : 128;
        } else {
            transformationInfo2 = transformationInfo;
        }
        if ((i3 & 3072) == 0) {
            i5 |= composerStartRestartGroup.changed(implementationMode.ordinal()) ? 2048 : 1024;
        }
        int i8 = i4 & 16;
        if (i8 == 0) {
            if ((i3 & 24576) == 0) {
                modifier2 = modifier;
                i5 |= composerStartRestartGroup.changed(modifier2) ? 16384 : 8192;
            }
            if ((196608 & i3) == 0) {
                if (composerStartRestartGroup.changedInstance(function1)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i5 |= i7;
            }
            if ((74899 & i5) == 74898 || !composerStartRestartGroup.getSkipping()) {
                if (i8 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1937073252, i5, -1, "androidx.camera.viewfinder.compose.TransformedSurface (Viewfinder.kt:211)");
                }
                i6 = WhenMappings.$EnumSwitchMapping$0[implementationMode.ordinal()];
                if (i6 == 1) {
                    composerStartRestartGroup.startReplaceGroup(-168337169);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "214@11238L63");
                    ViewfinderExternalSurfaceKt.m1180ViewfinderExternalSurfaceJQLjw8(modifier2, false, 0L, false, function1, composerStartRestartGroup, ((i5 >> 12) & 14) | ((i5 >> 3) & 57344), 14);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    if (i6 != 2) {
                        composerStartRestartGroup.startReplaceGroup(-1806546617);
                        composerStartRestartGroup.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    composerStartRestartGroup.startReplaceGroup(-168184029);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "218@11433L7,225@11736L21,237@12140L164");
                    ProvidableCompositionLocal<Configuration> localConfiguration = AndroidCompositionLocals_androidKt.getLocalConfiguration();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume = composerStartRestartGroup.consume(localConfiguration);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.startMovableGroup(-1806539482, objConsume);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "220@11548L7");
                    ProvidableCompositionLocal<View> localView = AndroidCompositionLocals_androidKt.getLocalView();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume2 = composerStartRestartGroup.consume(localView);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    int iSurfaceRotationToRotationDegrees = Transformations.surfaceRotationToRotationDegrees(((View) objConsume2).getDisplay().getRotation());
                    composerStartRestartGroup.endMovableGroup();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1806529231, "CC(remember):Viewfinder.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = androidx.compose.ui.graphics.Matrix.m6829boximpl(androidx.compose.ui.graphics.Matrix.m6831constructorimpl$default(null, 1, null));
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    float[] fArrM6854unboximpl = ((androidx.compose.ui.graphics.Matrix) objRememberedValue).m6854unboximpl();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    AndroidMatrixConversions_androidKt.m6438setFromtUYjHk(fArrM6854unboximpl, Transformations.getTextureViewCorrectionMatrix(iSurfaceRotationToRotationDegrees, i, i2));
                    ViewfinderEmbeddedExternalSurfaceKt.m1176ViewfinderEmbeddedExternalSurfacesv6N_fY(modifier2, false, 0L, fArrM6854unboximpl, function1, composerStartRestartGroup, ((i5 >> 12) & 14) | ((i5 >> 3) & 57344), 6);
                    composerStartRestartGroup.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final TransformationInfo transformationInfo3 = transformationInfo2;
                final Modifier modifier3 = modifier2;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.camera.viewfinder.compose.ViewfinderKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ViewfinderKt.TransformedSurface$lambda$2(i, i2, transformationInfo3, implementationMode, modifier3, function1, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 24576;
        modifier2 = modifier;
        if ((196608 & i3) == 0) {
            if (composerStartRestartGroup.changedInstance(function1)) {
                i7 = 131072;
            } else {
                i7 = 65536;
            }
            i5 |= i7;
        }
        if ((74899 & i5) == 74898) {
            if (i8 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1937073252, i5, -1, "androidx.camera.viewfinder.compose.TransformedSurface (Viewfinder.kt:211)");
            }
            i6 = WhenMappings.$EnumSwitchMapping$0[implementationMode.ordinal()];
            if (i6 == 1) {
                composerStartRestartGroup.startReplaceGroup(-168337169);
                ComposerKt.sourceInformation(composerStartRestartGroup, "214@11238L63");
                ViewfinderExternalSurfaceKt.m1180ViewfinderExternalSurfaceJQLjw8(modifier2, false, 0L, false, function1, composerStartRestartGroup, ((i5 >> 12) & 14) | ((i5 >> 3) & 57344), 14);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                if (i6 != 2) {
                    composerStartRestartGroup.startReplaceGroup(-1806546617);
                    composerStartRestartGroup.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                composerStartRestartGroup.startReplaceGroup(-168184029);
                ComposerKt.sourceInformation(composerStartRestartGroup, "218@11433L7,225@11736L21,237@12140L164");
                ProvidableCompositionLocal<Configuration> localConfiguration2 = AndroidCompositionLocals_androidKt.getLocalConfiguration();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume3 = composerStartRestartGroup.consume(localConfiguration2);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.startMovableGroup(-1806539482, objConsume3);
                ComposerKt.sourceInformation(composerStartRestartGroup, "220@11548L7");
                ProvidableCompositionLocal<View> localView2 = AndroidCompositionLocals_androidKt.getLocalView();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume4 = composerStartRestartGroup.consume(localView2);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                int iSurfaceRotationToRotationDegrees2 = Transformations.surfaceRotationToRotationDegrees(((View) objConsume4).getDisplay().getRotation());
                composerStartRestartGroup.endMovableGroup();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1806529231, "CC(remember):Viewfinder.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = androidx.compose.ui.graphics.Matrix.m6829boximpl(androidx.compose.ui.graphics.Matrix.m6831constructorimpl$default(null, 1, null));
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                float[] fArrM6854unboximpl2 = ((androidx.compose.ui.graphics.Matrix) objRememberedValue).m6854unboximpl();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                AndroidMatrixConversions_androidKt.m6438setFromtUYjHk(fArrM6854unboximpl2, Transformations.getTextureViewCorrectionMatrix(iSurfaceRotationToRotationDegrees2, i, i2));
                ViewfinderEmbeddedExternalSurfaceKt.m1176ViewfinderEmbeddedExternalSurfacesv6N_fY(modifier2, false, 0L, fArrM6854unboximpl2, function1, composerStartRestartGroup, ((i5 >> 12) & 14) | ((i5 >> 3) & 57344), 6);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            if (i8 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1937073252, i5, -1, "androidx.camera.viewfinder.compose.TransformedSurface (Viewfinder.kt:211)");
            }
            i6 = WhenMappings.$EnumSwitchMapping$0[implementationMode.ordinal()];
            if (i6 == 1) {
                composerStartRestartGroup.startReplaceGroup(-168337169);
                ComposerKt.sourceInformation(composerStartRestartGroup, "214@11238L63");
                ViewfinderExternalSurfaceKt.m1180ViewfinderExternalSurfaceJQLjw8(modifier2, false, 0L, false, function1, composerStartRestartGroup, ((i5 >> 12) & 14) | ((i5 >> 3) & 57344), 14);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                if (i6 != 2) {
                    composerStartRestartGroup.startReplaceGroup(-1806546617);
                    composerStartRestartGroup.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                composerStartRestartGroup.startReplaceGroup(-168184029);
                ComposerKt.sourceInformation(composerStartRestartGroup, "218@11433L7,225@11736L21,237@12140L164");
                ProvidableCompositionLocal<Configuration> localConfiguration3 = AndroidCompositionLocals_androidKt.getLocalConfiguration();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume5 = composerStartRestartGroup.consume(localConfiguration3);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.startMovableGroup(-1806539482, objConsume5);
                ComposerKt.sourceInformation(composerStartRestartGroup, "220@11548L7");
                ProvidableCompositionLocal<View> localView3 = AndroidCompositionLocals_androidKt.getLocalView();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume6 = composerStartRestartGroup.consume(localView3);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                int iSurfaceRotationToRotationDegrees3 = Transformations.surfaceRotationToRotationDegrees(((View) objConsume6).getDisplay().getRotation());
                composerStartRestartGroup.endMovableGroup();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1806529231, "CC(remember):Viewfinder.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = androidx.compose.ui.graphics.Matrix.m6829boximpl(androidx.compose.ui.graphics.Matrix.m6831constructorimpl$default(null, 1, null));
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                float[] fArrM6854unboximpl3 = ((androidx.compose.ui.graphics.Matrix) objRememberedValue).m6854unboximpl();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                AndroidMatrixConversions_androidKt.m6438setFromtUYjHk(fArrM6854unboximpl3, Transformations.getTextureViewCorrectionMatrix(iSurfaceRotationToRotationDegrees3, i, i2));
                ViewfinderEmbeddedExternalSurfaceKt.m1176ViewfinderEmbeddedExternalSurfacesv6N_fY(modifier2, false, 0L, fArrM6854unboximpl3, function1, composerStartRestartGroup, ((i5 >> 12) & 14) | ((i5 >> 3) & 57344), 6);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final TransformationInfo transformationInfo4 = transformationInfo2;
            final Modifier modifier4 = modifier2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.camera.viewfinder.compose.ViewfinderKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ViewfinderKt.TransformedSurface$lambda$2(i, i2, transformationInfo4, implementationMode, modifier4, function1, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final androidx.camera.viewfinder.core.impl.Alignment toInternalAlignment(final Alignment alignment) {
        return new androidx.camera.viewfinder.core.impl.Alignment() { // from class: androidx.camera.viewfinder.compose.ViewfinderKt.toInternalAlignment.1
            @Override // androidx.camera.viewfinder.core.impl.Alignment
            /* JADX INFO: renamed from: align-41g9ag8, reason: not valid java name */
            public long mo1173align41g9ag8(SizeF size, SizeF space, int layoutDirection) {
                LayoutDirection layoutDirection2;
                long jIntSize = IntSizeKt.IntSize(Math.round(size.getWidth()), Math.round(size.getHeight()));
                long jIntSize2 = IntSizeKt.IntSize(Math.round(space.getWidth()), Math.round(space.getHeight()));
                if (layoutDirection == 0) {
                    layoutDirection2 = LayoutDirection.Ltr;
                } else if (layoutDirection == 1) {
                    layoutDirection2 = LayoutDirection.Rtl;
                } else {
                    throw new IllegalArgumentException("Invalid layout direction: " + layoutDirection);
                }
                long jMo5993alignKFBX0sM = alignment.mo5993alignKFBX0sM(jIntSize, jIntSize2, layoutDirection2);
                return TransformationsKt.OffsetF(IntOffset.m9552getXimpl(jMo5993alignKFBX0sM), IntOffset.m9553getYimpl(jMo5993alignKFBX0sM));
            }
        };
    }

    private static final androidx.camera.viewfinder.core.impl.ContentScale toInternalContentScale(final ContentScale contentScale) {
        return new androidx.camera.viewfinder.core.impl.ContentScale() { // from class: androidx.camera.viewfinder.compose.ViewfinderKt.toInternalContentScale.1
            @Override // androidx.camera.viewfinder.core.impl.ContentScale
            /* JADX INFO: renamed from: computeScaleFactor-ho9e9VQ, reason: not valid java name */
            public long mo1174computeScaleFactorho9e9VQ(SizeF srcSize, SizeF dstSize) {
                long jMo8050computeScaleFactorH7hwNQA = contentScale.mo8050computeScaleFactorH7hwNQA(androidx.compose.ui.geometry.SizeKt.Size(srcSize.getWidth(), srcSize.getHeight()), androidx.compose.ui.geometry.SizeKt.Size(dstSize.getWidth(), dstSize.getHeight()));
                return TransformationsKt.ScaleFactorF(ScaleFactor.m8173getScaleXimpl(jMo8050computeScaleFactorH7hwNQA), ScaleFactor.m8174getScaleYimpl(jMo8050computeScaleFactorH7hwNQA));
            }
        };
    }
}
