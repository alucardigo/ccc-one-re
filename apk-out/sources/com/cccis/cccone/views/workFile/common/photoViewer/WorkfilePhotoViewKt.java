package com.cccis.cccone.views.workFile.common.photoViewer;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.ProgressIndicatorKt;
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
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.unit.Dp;
import androidx.profileinstaller.ProfileVerifier;
import com.cccis.cccone.R;
import com.cccis.cccone.app.camera.fusionai.dataDetectors.PaddleTextPredictor;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.SharedWorkfilePhotoViewerViewModel;
import com.cccis.framework.core.android.imaging.ImageUtil;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: WorkfilePhotoView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u001ae\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u001c\b\u0002\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0007¢\u0006\u0002\u0010\u0010\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011²\u0006\n\u0010\u0012\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\n\u0010\u0014\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\f\u0010\u0015\u001a\u0004\u0018\u00010\tX\u008a\u008e\u0002"}, d2 = {"imageUtil", "Lcom/cccis/framework/core/android/imaging/ImageUtil;", "WorkfilePhotoView", "", "guid", "", "photoLoader", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photoViewer/SharedWorkfilePhotoViewerViewModel;", "cachedBitmap", "Landroid/graphics/Bitmap;", "onBitmapLoaded", "Lkotlin/Function2;", "onPhotoTapped", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "(Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/workfilecommon/photoViewer/SharedWorkfilePhotoViewerViewModel;Landroid/graphics/Bitmap;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "androidApp", "isLoading", "", "hasFailed", "bitmap"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class WorkfilePhotoViewKt {
    private static final ImageUtil imageUtil = new ImageUtil();

    static final Unit WorkfilePhotoView$lambda$11(String str, SharedWorkfilePhotoViewerViewModel sharedWorkfilePhotoViewerViewModel, Bitmap bitmap, Function2 function2, Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) {
        WorkfilePhotoView(str, sharedWorkfilePhotoViewerViewModel, bitmap, function2, function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0163  */
    /* JADX WARN: Code duplicated, block: B:102:0x016b  */
    /* JADX WARN: Code duplicated, block: B:105:0x0186  */
    /* JADX WARN: Code duplicated, block: B:106:0x0188  */
    /* JADX WARN: Code duplicated, block: B:109:0x0190  */
    /* JADX WARN: Code duplicated, block: B:113:0x019c  */
    /* JADX WARN: Code duplicated, block: B:116:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:117:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:120:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:121:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:124:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:128:0x0208  */
    /* JADX WARN: Code duplicated, block: B:131:0x0288  */
    /* JADX WARN: Code duplicated, block: B:134:0x0294  */
    /* JADX WARN: Code duplicated, block: B:135:0x0298  */
    /* JADX WARN: Code duplicated, block: B:138:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:139:0x031a  */
    /* JADX WARN: Code duplicated, block: B:141:0x0371  */
    /* JADX WARN: Code duplicated, block: B:144:0x037d  */
    /* JADX WARN: Code duplicated, block: B:145:0x0381  */
    /* JADX WARN: Code duplicated, block: B:148:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:149:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:152:0x0419  */
    /* JADX WARN: Code duplicated, block: B:153:0x044e  */
    /* JADX WARN: Code duplicated, block: B:157:0x0485  */
    /* JADX WARN: Code duplicated, block: B:159:0x048e  */
    /* JADX WARN: Code duplicated, block: B:162:0x049e  */
    /* JADX WARN: Code duplicated, block: B:164:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0059  */
    /* JADX WARN: Code duplicated, block: B:31:0x005c  */
    /* JADX WARN: Code duplicated, block: B:33:0x0060  */
    /* JADX WARN: Code duplicated, block: B:35:0x0068  */
    /* JADX WARN: Code duplicated, block: B:36:0x006b  */
    /* JADX WARN: Code duplicated, block: B:41:0x0075  */
    /* JADX WARN: Code duplicated, block: B:42:0x0078  */
    /* JADX WARN: Code duplicated, block: B:44:0x007c  */
    /* JADX WARN: Code duplicated, block: B:46:0x0084  */
    /* JADX WARN: Code duplicated, block: B:47:0x0087  */
    /* JADX WARN: Code duplicated, block: B:52:0x0093  */
    /* JADX WARN: Code duplicated, block: B:53:0x0098  */
    /* JADX WARN: Code duplicated, block: B:55:0x009e  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:80:0x00de  */
    /* JADX WARN: Code duplicated, block: B:83:0x0125  */
    /* JADX WARN: Code duplicated, block: B:84:0x0127  */
    /* JADX WARN: Code duplicated, block: B:87:0x012e  */
    /* JADX WARN: Code duplicated, block: B:89:0x0136 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x0138 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:92:0x013c  */
    /* JADX WARN: Code duplicated, block: B:96:0x0158  */
    /* JADX WARN: Code duplicated, block: B:97:0x015a  */
    public static final void WorkfilePhotoView(final String str, final SharedWorkfilePhotoViewerViewModel photoLoader, Bitmap bitmap, Function2<? super String, ? super Bitmap, Unit> function2, Function0<Unit> function0, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Bitmap bitmap2;
        int i4;
        int i5;
        int i6;
        Function0<Unit> function1;
        int i7;
        int i8;
        Modifier modifier2;
        int i9;
        boolean z;
        Composer composer2;
        final Function2<? super String, ? super Bitmap, Unit> function3;
        final Bitmap bitmap3;
        final Function0<Unit> function4;
        final Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Bitmap bitmap4;
        Function2<? super String, ? super Bitmap, Unit> function5;
        int iCoerceAtLeast;
        int iCoerceAtLeast2;
        int i10;
        boolean z2;
        Object objRememberedValue;
        boolean z3;
        MutableState mutableState;
        boolean z4;
        Object objRememberedValue2;
        MutableState mutableState2;
        boolean z5;
        Object objMutableStateOf$default;
        MutableState mutableState3;
        boolean z6;
        boolean z7;
        boolean z8;
        MutableState mutableState4;
        Object obj;
        MutableState mutableState5;
        int i11;
        MutableState mutableState6;
        String str2;
        WorkfilePhotoViewKt$WorkfilePhotoView$1$1 workfilePhotoViewKt$WorkfilePhotoView$1$1;
        Function0<ComposeUiNode> constructor;
        Function0<Unit> function6;
        Function0<ComposeUiNode> constructor2;
        long jM6613getBlack0d7_KjU;
        Bitmap bitmap5;
        Intrinsics.checkNotNullParameter(photoLoader, "photoLoader");
        Composer composerStartRestartGroup = composer.startRestartGroup(467117958);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(WorkfilePhotoView)N(guid,photoLoader,cachedBitmap,onBitmapLoaded,onPhotoTapped,modifier)42@1772L7,46@1976L71,47@2069L40,48@2128L73,50@2242L1070,50@2207L1105,90@3318L1251:WorkfilePhotoView.kt#1zedq3");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(photoLoader) ? 32 : 16;
        }
        int i12 = i2 & 4;
        if (i12 == 0) {
            if ((i & 384) == 0) {
                bitmap2 = bitmap;
                i3 |= composerStartRestartGroup.changedInstance(bitmap2) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    if (composerStartRestartGroup.changedInstance(function2)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 16;
                if (i6 != 0) {
                    if ((i & 24576) == 0) {
                        function1 = function0;
                        if (composerStartRestartGroup.changedInstance(function1)) {
                            i7 = 16384;
                        } else {
                            i7 = 8192;
                        }
                        i3 |= i7;
                    }
                    i8 = i2 & 32;
                    if (i8 != 0) {
                        i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                        modifier2 = modifier;
                    } else {
                        modifier2 = modifier;
                        if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                            if (composerStartRestartGroup.changed(modifier2)) {
                                i9 = 131072;
                            } else {
                                i9 = 65536;
                            }
                            i3 |= i9;
                        }
                    }
                    if ((i3 & 74899) != 74898) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        function3 = function2;
                        bitmap3 = bitmap2;
                        function4 = function1;
                    } else {
                        if (i12 != 0) {
                            bitmap4 = null;
                        } else {
                            bitmap4 = bitmap2;
                        }
                        if (i4 != 0) {
                            function5 = null;
                        } else {
                            function5 = function2;
                        }
                        if (i6 != 0) {
                            function1 = null;
                        }
                        if (i8 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier2;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(467117958, i3, -1, "com.cccis.cccone.views.workFile.common.photoViewer.WorkfilePhotoView (WorkfilePhotoView.kt:41)");
                        }
                        ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume = composerStartRestartGroup.consume(localContext);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        Context context = (Context) objConsume;
                        iCoerceAtLeast = RangesKt.coerceAtLeast(context.getResources().getDisplayMetrics().widthPixels, 1);
                        iCoerceAtLeast2 = RangesKt.coerceAtLeast(context.getResources().getDisplayMetrics().heightPixels, 1);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2071191315, "CC(remember):WorkfilePhotoView.kt#9igjgp");
                        i10 = i3 & 14;
                        if (i10 == 4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z2 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            if (str == null && bitmap4 == null) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z3), null, 2, null);
                            composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default);
                            objRememberedValue = mutableStateMutableStateOf$default;
                        }
                        mutableState = (MutableState) objRememberedValue;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2071188370, "CC(remember):WorkfilePhotoView.kt#9igjgp");
                        if (i10 == 4) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!z4 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            MutableState mutableStateMutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                            composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default2);
                            objRememberedValue2 = mutableStateMutableStateOf$default2;
                        }
                        mutableState2 = (MutableState) objRememberedValue2;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2071186449, "CC(remember):WorkfilePhotoView.kt#9igjgp");
                        if (i10 == 4) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (!z5 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(bitmap4, null, 2, null);
                            composerStartRestartGroup.updateRememberedValue(objMutableStateOf$default);
                        } else {
                            objMutableStateOf$default = objRememberedValue3;
                        }
                        mutableState3 = (MutableState) objMutableStateOf$default;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2071181804, "CC(remember):WorkfilePhotoView.kt#9igjgp");
                        boolean zChangedInstance = composerStartRestartGroup.changedInstance(bitmap4) | composerStartRestartGroup.changed(mutableState3) | composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(mutableState);
                        if (i10 == 4) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        boolean zChangedInstance2 = zChangedInstance | z6 | composerStartRestartGroup.changedInstance(photoLoader) | composerStartRestartGroup.changed(iCoerceAtLeast) | composerStartRestartGroup.changed(iCoerceAtLeast2);
                        if ((i3 & 7168) == 2048) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        z8 = z7 | zChangedInstance2;
                        Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                        if (!z8 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            mutableState4 = mutableState2;
                            obj = null;
                            mutableState5 = mutableState3;
                            i11 = 1;
                            mutableState6 = mutableState;
                            str2 = str;
                            workfilePhotoViewKt$WorkfilePhotoView$1$1 = new WorkfilePhotoViewKt$WorkfilePhotoView$1$1(bitmap4, str, mutableState5, mutableState4, mutableState, photoLoader, function5, iCoerceAtLeast, iCoerceAtLeast2, null);
                            composerStartRestartGroup.updateRememberedValue(workfilePhotoViewKt$WorkfilePhotoView$1$1);
                        } else {
                            str2 = str;
                            mutableState6 = mutableState;
                            obj = null;
                            mutableState5 = mutableState3;
                            workfilePhotoViewKt$WorkfilePhotoView$1$1 = objRememberedValue4;
                            mutableState4 = mutableState2;
                            i11 = 1;
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        EffectsKt.LaunchedEffect(str2, bitmap4, (Function2) workfilePhotoViewKt$WorkfilePhotoView$1$1, composerStartRestartGroup, ((i3 >> 3) & 112) | i10);
                        Modifier modifierM1455backgroundbw27NRU$default = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(modifier2, 0.0f, i11, obj), ColorKt.getPrimaryBg(), null, 2, null);
                        Alignment center = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1455backgroundbw27NRU$default);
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
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1425182058, "C:WorkfilePhotoView.kt#1zedq3");
                        if (WorkfilePhotoView$lambda$7(mutableState5) != null) {
                            composerStartRestartGroup.startReplaceGroup(-1425172542);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "98@3529L180");
                            Function0<Unit> function7 = function1;
                            TouchImageViewComposableKt.TouchImageViewComposable(WorkfilePhotoView$lambda$7(mutableState5), function7, SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, i11, obj), composerStartRestartGroup, ((i3 >> 9) & 112) | 384, 0);
                            function6 = function7;
                            composerStartRestartGroup.endReplaceGroup();
                            composer2 = composerStartRestartGroup;
                            bitmap5 = bitmap4;
                            modifier2 = modifier2;
                        } else {
                            function6 = function1;
                            composerStartRestartGroup.startReplaceGroup(-1424921938);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "106@3763L776");
                            Modifier modifierM2090size3ABfNKs = SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(64.0f));
                            Alignment center2 = Alignment.INSTANCE.getCenter();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2090size3ABfNKs);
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
                            Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 267331252, "C111@3958L46,110@3917L310:WorkfilePhotoView.kt#1zedq3");
                            Painter painterPainterResource = PainterResources_androidKt.painterResource(R.drawable.ic_camera_no_photo, composerStartRestartGroup, 0);
                            Modifier modifierM2090size3ABfNKs2 = SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(64.0f));
                            ColorFilter.Companion companion = ColorFilter.INSTANCE;
                            if (WorkfilePhotoView$lambda$4(mutableState4)) {
                                jM6613getBlack0d7_KjU = ColorKt.getRed();
                            } else {
                                jM6613getBlack0d7_KjU = Color.INSTANCE.m6613getBlack0d7_KjU();
                            }
                            composer2 = composerStartRestartGroup;
                            bitmap5 = bitmap4;
                            ImageKt.Image(painterPainterResource, (String) null, modifierM2090size3ABfNKs2, (Alignment) null, (ContentScale) null, 0.0f, ColorFilter.Companion.m6628tintxETnrds$default(companion, jM6613getBlack0d7_KjU, 0, 2, null), composer2, Painter.$stable | 432, 56);
                            if (WorkfilePhotoView$lambda$1(mutableState6)) {
                                composer2.startReplaceGroup(267664718);
                                ComposerKt.sourceInformation(composer2, "118@4290L209");
                                ProgressIndicatorKt.m3952CircularProgressIndicator4lLiAd8(SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(64.0f)), ColorKt.getPrimaryBlue(), Dp.m9424constructorimpl(3.0f), 0L, 0, 0.0f, composer2, PaddleTextPredictor.VOCAB_SIZE, 56);
                                composer2.endReplaceGroup();
                            } else {
                                composer2.startReplaceGroup(267911695);
                                composer2.endReplaceGroup();
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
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
                        function4 = function6;
                        bitmap3 = bitmap5;
                        function3 = function5;
                    }
                    modifier3 = modifier2;
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfilePhotoViewKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                return WorkfilePhotoViewKt.WorkfilePhotoView$lambda$11(str, photoLoader, bitmap3, function3, function4, modifier3, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        });
                    }
                }
                i3 |= 24576;
                function1 = function0;
                i8 = i2 & 32;
                if (i8 != 0) {
                    i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    modifier2 = modifier;
                } else {
                    modifier2 = modifier;
                    if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        if (composerStartRestartGroup.changed(modifier2)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i3 |= i9;
                    }
                }
                if ((i3 & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    function3 = function2;
                    bitmap3 = bitmap2;
                    function4 = function1;
                } else {
                    if (i12 != 0) {
                        bitmap4 = null;
                    } else {
                        bitmap4 = bitmap2;
                    }
                    if (i4 != 0) {
                        function5 = null;
                    } else {
                        function5 = function2;
                    }
                    if (i6 != 0) {
                        function1 = null;
                    }
                    if (i8 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(467117958, i3, -1, "com.cccis.cccone.views.workFile.common.photoViewer.WorkfilePhotoView (WorkfilePhotoView.kt:41)");
                    }
                    ProvidableCompositionLocal<Context> localContext2 = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume2 = composerStartRestartGroup.consume(localContext2);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Context context2 = (Context) objConsume2;
                    iCoerceAtLeast = RangesKt.coerceAtLeast(context2.getResources().getDisplayMetrics().widthPixels, 1);
                    iCoerceAtLeast2 = RangesKt.coerceAtLeast(context2.getResources().getDisplayMetrics().heightPixels, 1);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2071191315, "CC(remember):WorkfilePhotoView.kt#9igjgp");
                    i10 = i3 & 14;
                    if (i10 == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z2) {
                        if (str == null) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        MutableState mutableStateMutableStateOf$default3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z3), null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default3);
                        objRememberedValue = mutableStateMutableStateOf$default3;
                    } else {
                        if (str == null) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        MutableState mutableStateMutableStateOf$default4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z3), null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default4);
                        objRememberedValue = mutableStateMutableStateOf$default4;
                    }
                    mutableState = (MutableState) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2071188370, "CC(remember):WorkfilePhotoView.kt#9igjgp");
                    if (i10 == 4) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!z4) {
                        MutableState mutableStateMutableStateOf$default5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default5);
                        objRememberedValue2 = mutableStateMutableStateOf$default5;
                    } else {
                        MutableState mutableStateMutableStateOf$default6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default6);
                        objRememberedValue2 = mutableStateMutableStateOf$default6;
                    }
                    mutableState2 = (MutableState) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2071186449, "CC(remember):WorkfilePhotoView.kt#9igjgp");
                    if (i10 == 4) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (z5) {
                        objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(bitmap4, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objMutableStateOf$default);
                    } else {
                        objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(bitmap4, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objMutableStateOf$default);
                    }
                    mutableState3 = (MutableState) objMutableStateOf$default;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2071181804, "CC(remember):WorkfilePhotoView.kt#9igjgp");
                    boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(bitmap4) | composerStartRestartGroup.changed(mutableState3) | composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(mutableState);
                    if (i10 == 4) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    boolean zChangedInstance4 = zChangedInstance3 | z6 | composerStartRestartGroup.changedInstance(photoLoader) | composerStartRestartGroup.changed(iCoerceAtLeast) | composerStartRestartGroup.changed(iCoerceAtLeast2);
                    if ((i3 & 7168) == 2048) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    z8 = z7 | zChangedInstance4;
                    Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (z8) {
                        mutableState4 = mutableState2;
                        obj = null;
                        mutableState5 = mutableState3;
                        i11 = 1;
                        mutableState6 = mutableState;
                        str2 = str;
                        workfilePhotoViewKt$WorkfilePhotoView$1$1 = new WorkfilePhotoViewKt$WorkfilePhotoView$1$1(bitmap4, str, mutableState5, mutableState4, mutableState, photoLoader, function5, iCoerceAtLeast, iCoerceAtLeast2, null);
                        composerStartRestartGroup.updateRememberedValue(workfilePhotoViewKt$WorkfilePhotoView$1$1);
                    } else {
                        mutableState4 = mutableState2;
                        obj = null;
                        mutableState5 = mutableState3;
                        i11 = 1;
                        mutableState6 = mutableState;
                        str2 = str;
                        workfilePhotoViewKt$WorkfilePhotoView$1$1 = new WorkfilePhotoViewKt$WorkfilePhotoView$1$1(bitmap4, str, mutableState5, mutableState4, mutableState, photoLoader, function5, iCoerceAtLeast, iCoerceAtLeast2, null);
                        composerStartRestartGroup.updateRememberedValue(workfilePhotoViewKt$WorkfilePhotoView$1$1);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    EffectsKt.LaunchedEffect(str2, bitmap4, (Function2) workfilePhotoViewKt$WorkfilePhotoView$1$1, composerStartRestartGroup, ((i3 >> 3) & 112) | i10);
                    Modifier modifierM1455backgroundbw27NRU$default2 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(modifier2, 0.0f, i11, obj), ColorKt.getPrimaryBg(), null, 2, null);
                    Alignment center3 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(center3, false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1455backgroundbw27NRU$default2);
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
                    Composer composerM5689constructorimpl3 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1425182058, "C:WorkfilePhotoView.kt#1zedq3");
                    if (WorkfilePhotoView$lambda$7(mutableState5) != null) {
                        composerStartRestartGroup.startReplaceGroup(-1425172542);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "98@3529L180");
                        Function0<Unit> function8 = function1;
                        TouchImageViewComposableKt.TouchImageViewComposable(WorkfilePhotoView$lambda$7(mutableState5), function8, SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, i11, obj), composerStartRestartGroup, ((i3 >> 9) & 112) | 384, 0);
                        function6 = function8;
                        composerStartRestartGroup.endReplaceGroup();
                        composer2 = composerStartRestartGroup;
                        bitmap5 = bitmap4;
                        modifier2 = modifier2;
                    } else {
                        function6 = function1;
                        composerStartRestartGroup.startReplaceGroup(-1424921938);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "106@3763L776");
                        Modifier modifierM2090size3ABfNKs3 = SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(64.0f));
                        Alignment center4 = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(center4, false);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2090size3ABfNKs3);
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
                        Composer composerM5689constructorimpl4 = Updater.m5689constructorimpl(composerStartRestartGroup);
                        Updater.m5697setimpl(composerM5689constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 267331252, "C111@3958L46,110@3917L310:WorkfilePhotoView.kt#1zedq3");
                        Painter painterPainterResource2 = PainterResources_androidKt.painterResource(R.drawable.ic_camera_no_photo, composerStartRestartGroup, 0);
                        Modifier modifierM2090size3ABfNKs4 = SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(64.0f));
                        ColorFilter.Companion companion2 = ColorFilter.INSTANCE;
                        if (WorkfilePhotoView$lambda$4(mutableState4)) {
                            jM6613getBlack0d7_KjU = ColorKt.getRed();
                        } else {
                            jM6613getBlack0d7_KjU = Color.INSTANCE.m6613getBlack0d7_KjU();
                        }
                        composer2 = composerStartRestartGroup;
                        bitmap5 = bitmap4;
                        ImageKt.Image(painterPainterResource2, (String) null, modifierM2090size3ABfNKs4, (Alignment) null, (ContentScale) null, 0.0f, ColorFilter.Companion.m6628tintxETnrds$default(companion2, jM6613getBlack0d7_KjU, 0, 2, null), composer2, Painter.$stable | 432, 56);
                        if (WorkfilePhotoView$lambda$1(mutableState6)) {
                            composer2.startReplaceGroup(267664718);
                            ComposerKt.sourceInformation(composer2, "118@4290L209");
                            ProgressIndicatorKt.m3952CircularProgressIndicator4lLiAd8(SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(64.0f)), ColorKt.getPrimaryBlue(), Dp.m9424constructorimpl(3.0f), 0L, 0, 0.0f, composer2, PaddleTextPredictor.VOCAB_SIZE, 56);
                            composer2.endReplaceGroup();
                        } else {
                            composer2.startReplaceGroup(267911695);
                            composer2.endReplaceGroup();
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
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
                    function4 = function6;
                    bitmap3 = bitmap5;
                    function3 = function5;
                }
                modifier3 = modifier2;
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfilePhotoViewKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return WorkfilePhotoViewKt.WorkfilePhotoView$lambda$11(str, photoLoader, bitmap3, function3, function4, modifier3, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    function1 = function0;
                    if (composerStartRestartGroup.changedInstance(function1)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 32;
                if (i8 != 0) {
                    i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    modifier2 = modifier;
                } else {
                    modifier2 = modifier;
                    if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        if (composerStartRestartGroup.changed(modifier2)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i3 |= i9;
                    }
                }
                if ((i3 & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    function3 = function2;
                    bitmap3 = bitmap2;
                    function4 = function1;
                } else {
                    if (i12 != 0) {
                        bitmap4 = null;
                    } else {
                        bitmap4 = bitmap2;
                    }
                    if (i4 != 0) {
                        function5 = null;
                    } else {
                        function5 = function2;
                    }
                    if (i6 != 0) {
                        function1 = null;
                    }
                    if (i8 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(467117958, i3, -1, "com.cccis.cccone.views.workFile.common.photoViewer.WorkfilePhotoView (WorkfilePhotoView.kt:41)");
                    }
                    ProvidableCompositionLocal<Context> localContext3 = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume3 = composerStartRestartGroup.consume(localContext3);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Context context3 = (Context) objConsume3;
                    iCoerceAtLeast = RangesKt.coerceAtLeast(context3.getResources().getDisplayMetrics().widthPixels, 1);
                    iCoerceAtLeast2 = RangesKt.coerceAtLeast(context3.getResources().getDisplayMetrics().heightPixels, 1);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2071191315, "CC(remember):WorkfilePhotoView.kt#9igjgp");
                    i10 = i3 & 14;
                    if (i10 == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z2) {
                        if (str == null) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        MutableState mutableStateMutableStateOf$default7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z3), null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default7);
                        objRememberedValue = mutableStateMutableStateOf$default7;
                    } else {
                        if (str == null) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        MutableState mutableStateMutableStateOf$default8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z3), null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default8);
                        objRememberedValue = mutableStateMutableStateOf$default8;
                    }
                    mutableState = (MutableState) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2071188370, "CC(remember):WorkfilePhotoView.kt#9igjgp");
                    if (i10 == 4) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!z4) {
                        MutableState mutableStateMutableStateOf$default9 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default9);
                        objRememberedValue2 = mutableStateMutableStateOf$default9;
                    } else {
                        MutableState mutableStateMutableStateOf$default10 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default10);
                        objRememberedValue2 = mutableStateMutableStateOf$default10;
                    }
                    mutableState2 = (MutableState) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2071186449, "CC(remember):WorkfilePhotoView.kt#9igjgp");
                    if (i10 == 4) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (z5) {
                        objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(bitmap4, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objMutableStateOf$default);
                    } else {
                        objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(bitmap4, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objMutableStateOf$default);
                    }
                    mutableState3 = (MutableState) objMutableStateOf$default;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2071181804, "CC(remember):WorkfilePhotoView.kt#9igjgp");
                    boolean zChangedInstance5 = composerStartRestartGroup.changedInstance(bitmap4) | composerStartRestartGroup.changed(mutableState3) | composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(mutableState);
                    if (i10 == 4) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    boolean zChangedInstance6 = zChangedInstance5 | z6 | composerStartRestartGroup.changedInstance(photoLoader) | composerStartRestartGroup.changed(iCoerceAtLeast) | composerStartRestartGroup.changed(iCoerceAtLeast2);
                    if ((i3 & 7168) == 2048) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    z8 = z7 | zChangedInstance6;
                    Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                    if (z8) {
                        mutableState4 = mutableState2;
                        obj = null;
                        mutableState5 = mutableState3;
                        i11 = 1;
                        mutableState6 = mutableState;
                        str2 = str;
                        workfilePhotoViewKt$WorkfilePhotoView$1$1 = new WorkfilePhotoViewKt$WorkfilePhotoView$1$1(bitmap4, str, mutableState5, mutableState4, mutableState, photoLoader, function5, iCoerceAtLeast, iCoerceAtLeast2, null);
                        composerStartRestartGroup.updateRememberedValue(workfilePhotoViewKt$WorkfilePhotoView$1$1);
                    } else {
                        mutableState4 = mutableState2;
                        obj = null;
                        mutableState5 = mutableState3;
                        i11 = 1;
                        mutableState6 = mutableState;
                        str2 = str;
                        workfilePhotoViewKt$WorkfilePhotoView$1$1 = new WorkfilePhotoViewKt$WorkfilePhotoView$1$1(bitmap4, str, mutableState5, mutableState4, mutableState, photoLoader, function5, iCoerceAtLeast, iCoerceAtLeast2, null);
                        composerStartRestartGroup.updateRememberedValue(workfilePhotoViewKt$WorkfilePhotoView$1$1);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    EffectsKt.LaunchedEffect(str2, bitmap4, (Function2) workfilePhotoViewKt$WorkfilePhotoView$1$1, composerStartRestartGroup, ((i3 >> 3) & 112) | i10);
                    Modifier modifierM1455backgroundbw27NRU$default3 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(modifier2, 0.0f, i11, obj), ColorKt.getPrimaryBg(), null, 2, null);
                    Alignment center5 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy5 = BoxKt.maybeCachedBoxMeasurePolicy(center5, false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1455backgroundbw27NRU$default3);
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
                    Updater.m5697setimpl(composerM5689constructorimpl5, measurePolicyMaybeCachedBoxMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl5, Integer.valueOf(iHashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1425182058, "C:WorkfilePhotoView.kt#1zedq3");
                    if (WorkfilePhotoView$lambda$7(mutableState5) != null) {
                        composerStartRestartGroup.startReplaceGroup(-1425172542);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "98@3529L180");
                        Function0<Unit> function9 = function1;
                        TouchImageViewComposableKt.TouchImageViewComposable(WorkfilePhotoView$lambda$7(mutableState5), function9, SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, i11, obj), composerStartRestartGroup, ((i3 >> 9) & 112) | 384, 0);
                        function6 = function9;
                        composerStartRestartGroup.endReplaceGroup();
                        composer2 = composerStartRestartGroup;
                        bitmap5 = bitmap4;
                        modifier2 = modifier2;
                    } else {
                        function6 = function1;
                        composerStartRestartGroup.startReplaceGroup(-1424921938);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "106@3763L776");
                        Modifier modifierM2090size3ABfNKs5 = SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(64.0f));
                        Alignment center6 = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy6 = BoxKt.maybeCachedBoxMeasurePolicy(center6, false);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap6 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2090size3ABfNKs5);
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
                        Updater.m5697setimpl(composerM5689constructorimpl6, measurePolicyMaybeCachedBoxMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl6, Integer.valueOf(iHashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl6, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 267331252, "C111@3958L46,110@3917L310:WorkfilePhotoView.kt#1zedq3");
                        Painter painterPainterResource3 = PainterResources_androidKt.painterResource(R.drawable.ic_camera_no_photo, composerStartRestartGroup, 0);
                        Modifier modifierM2090size3ABfNKs6 = SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(64.0f));
                        ColorFilter.Companion companion3 = ColorFilter.INSTANCE;
                        if (WorkfilePhotoView$lambda$4(mutableState4)) {
                            jM6613getBlack0d7_KjU = ColorKt.getRed();
                        } else {
                            jM6613getBlack0d7_KjU = Color.INSTANCE.m6613getBlack0d7_KjU();
                        }
                        composer2 = composerStartRestartGroup;
                        bitmap5 = bitmap4;
                        ImageKt.Image(painterPainterResource3, (String) null, modifierM2090size3ABfNKs6, (Alignment) null, (ContentScale) null, 0.0f, ColorFilter.Companion.m6628tintxETnrds$default(companion3, jM6613getBlack0d7_KjU, 0, 2, null), composer2, Painter.$stable | 432, 56);
                        if (WorkfilePhotoView$lambda$1(mutableState6)) {
                            composer2.startReplaceGroup(267664718);
                            ComposerKt.sourceInformation(composer2, "118@4290L209");
                            ProgressIndicatorKt.m3952CircularProgressIndicator4lLiAd8(SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(64.0f)), ColorKt.getPrimaryBlue(), Dp.m9424constructorimpl(3.0f), 0L, 0, 0.0f, composer2, PaddleTextPredictor.VOCAB_SIZE, 56);
                            composer2.endReplaceGroup();
                        } else {
                            composer2.startReplaceGroup(267911695);
                            composer2.endReplaceGroup();
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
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
                    function4 = function6;
                    bitmap3 = bitmap5;
                    function3 = function5;
                }
                modifier3 = modifier2;
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfilePhotoViewKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return WorkfilePhotoViewKt.WorkfilePhotoView$lambda$11(str, photoLoader, bitmap3, function3, function4, modifier3, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            function1 = function0;
            i8 = i2 & 32;
            if (i8 != 0) {
                i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                modifier2 = modifier;
            } else {
                modifier2 = modifier;
                if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changed(modifier2)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i3 |= i9;
                }
            }
            if ((i3 & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                function3 = function2;
                bitmap3 = bitmap2;
                function4 = function1;
            } else {
                if (i12 != 0) {
                    bitmap4 = null;
                } else {
                    bitmap4 = bitmap2;
                }
                if (i4 != 0) {
                    function5 = null;
                } else {
                    function5 = function2;
                }
                if (i6 != 0) {
                    function1 = null;
                }
                if (i8 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(467117958, i3, -1, "com.cccis.cccone.views.workFile.common.photoViewer.WorkfilePhotoView (WorkfilePhotoView.kt:41)");
                }
                ProvidableCompositionLocal<Context> localContext4 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume4 = composerStartRestartGroup.consume(localContext4);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Context context4 = (Context) objConsume4;
                iCoerceAtLeast = RangesKt.coerceAtLeast(context4.getResources().getDisplayMetrics().widthPixels, 1);
                iCoerceAtLeast2 = RangesKt.coerceAtLeast(context4.getResources().getDisplayMetrics().heightPixels, 1);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2071191315, "CC(remember):WorkfilePhotoView.kt#9igjgp");
                i10 = i3 & 14;
                if (i10 == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z2) {
                    if (str == null) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    MutableState mutableStateMutableStateOf$default11 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z3), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default11);
                    objRememberedValue = mutableStateMutableStateOf$default11;
                } else {
                    if (str == null) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    MutableState mutableStateMutableStateOf$default12 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z3), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default12);
                    objRememberedValue = mutableStateMutableStateOf$default12;
                }
                mutableState = (MutableState) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2071188370, "CC(remember):WorkfilePhotoView.kt#9igjgp");
                if (i10 == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!z4) {
                    MutableState mutableStateMutableStateOf$default13 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default13);
                    objRememberedValue2 = mutableStateMutableStateOf$default13;
                } else {
                    MutableState mutableStateMutableStateOf$default14 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default14);
                    objRememberedValue2 = mutableStateMutableStateOf$default14;
                }
                mutableState2 = (MutableState) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2071186449, "CC(remember):WorkfilePhotoView.kt#9igjgp");
                if (i10 == 4) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                if (z5) {
                    objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(bitmap4, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objMutableStateOf$default);
                } else {
                    objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(bitmap4, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objMutableStateOf$default);
                }
                mutableState3 = (MutableState) objMutableStateOf$default;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2071181804, "CC(remember):WorkfilePhotoView.kt#9igjgp");
                boolean zChangedInstance7 = composerStartRestartGroup.changedInstance(bitmap4) | composerStartRestartGroup.changed(mutableState3) | composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(mutableState);
                if (i10 == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolean zChangedInstance8 = zChangedInstance7 | z6 | composerStartRestartGroup.changedInstance(photoLoader) | composerStartRestartGroup.changed(iCoerceAtLeast) | composerStartRestartGroup.changed(iCoerceAtLeast2);
                if ((i3 & 7168) == 2048) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z8 = z7 | zChangedInstance8;
                Object objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                if (z8) {
                    mutableState4 = mutableState2;
                    obj = null;
                    mutableState5 = mutableState3;
                    i11 = 1;
                    mutableState6 = mutableState;
                    str2 = str;
                    workfilePhotoViewKt$WorkfilePhotoView$1$1 = new WorkfilePhotoViewKt$WorkfilePhotoView$1$1(bitmap4, str, mutableState5, mutableState4, mutableState, photoLoader, function5, iCoerceAtLeast, iCoerceAtLeast2, null);
                    composerStartRestartGroup.updateRememberedValue(workfilePhotoViewKt$WorkfilePhotoView$1$1);
                } else {
                    mutableState4 = mutableState2;
                    obj = null;
                    mutableState5 = mutableState3;
                    i11 = 1;
                    mutableState6 = mutableState;
                    str2 = str;
                    workfilePhotoViewKt$WorkfilePhotoView$1$1 = new WorkfilePhotoViewKt$WorkfilePhotoView$1$1(bitmap4, str, mutableState5, mutableState4, mutableState, photoLoader, function5, iCoerceAtLeast, iCoerceAtLeast2, null);
                    composerStartRestartGroup.updateRememberedValue(workfilePhotoViewKt$WorkfilePhotoView$1$1);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(str2, bitmap4, (Function2) workfilePhotoViewKt$WorkfilePhotoView$1$1, composerStartRestartGroup, ((i3 >> 3) & 112) | i10);
                Modifier modifierM1455backgroundbw27NRU$default4 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(modifier2, 0.0f, i11, obj), ColorKt.getPrimaryBg(), null, 2, null);
                Alignment center7 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy7 = BoxKt.maybeCachedBoxMeasurePolicy(center7, false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap7 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1455backgroundbw27NRU$default4);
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
                Composer composerM5689constructorimpl7 = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl7, measurePolicyMaybeCachedBoxMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl7, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl7, Integer.valueOf(iHashCode7), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl7, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl7, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance7 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1425182058, "C:WorkfilePhotoView.kt#1zedq3");
                if (WorkfilePhotoView$lambda$7(mutableState5) != null) {
                    composerStartRestartGroup.startReplaceGroup(-1425172542);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "98@3529L180");
                    Function0<Unit> function10 = function1;
                    TouchImageViewComposableKt.TouchImageViewComposable(WorkfilePhotoView$lambda$7(mutableState5), function10, SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, i11, obj), composerStartRestartGroup, ((i3 >> 9) & 112) | 384, 0);
                    function6 = function10;
                    composerStartRestartGroup.endReplaceGroup();
                    composer2 = composerStartRestartGroup;
                    bitmap5 = bitmap4;
                    modifier2 = modifier2;
                } else {
                    function6 = function1;
                    composerStartRestartGroup.startReplaceGroup(-1424921938);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "106@3763L776");
                    Modifier modifierM2090size3ABfNKs7 = SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(64.0f));
                    Alignment center8 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy8 = BoxKt.maybeCachedBoxMeasurePolicy(center8, false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap8 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2090size3ABfNKs7);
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
                    Composer composerM5689constructorimpl8 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl8, measurePolicyMaybeCachedBoxMeasurePolicy8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl8, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl8, Integer.valueOf(iHashCode8), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl8, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl8, modifierMaterializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance8 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 267331252, "C111@3958L46,110@3917L310:WorkfilePhotoView.kt#1zedq3");
                    Painter painterPainterResource4 = PainterResources_androidKt.painterResource(R.drawable.ic_camera_no_photo, composerStartRestartGroup, 0);
                    Modifier modifierM2090size3ABfNKs8 = SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(64.0f));
                    ColorFilter.Companion companion4 = ColorFilter.INSTANCE;
                    if (WorkfilePhotoView$lambda$4(mutableState4)) {
                        jM6613getBlack0d7_KjU = ColorKt.getRed();
                    } else {
                        jM6613getBlack0d7_KjU = Color.INSTANCE.m6613getBlack0d7_KjU();
                    }
                    composer2 = composerStartRestartGroup;
                    bitmap5 = bitmap4;
                    ImageKt.Image(painterPainterResource4, (String) null, modifierM2090size3ABfNKs8, (Alignment) null, (ContentScale) null, 0.0f, ColorFilter.Companion.m6628tintxETnrds$default(companion4, jM6613getBlack0d7_KjU, 0, 2, null), composer2, Painter.$stable | 432, 56);
                    if (WorkfilePhotoView$lambda$1(mutableState6)) {
                        composer2.startReplaceGroup(267664718);
                        ComposerKt.sourceInformation(composer2, "118@4290L209");
                        ProgressIndicatorKt.m3952CircularProgressIndicator4lLiAd8(SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(64.0f)), ColorKt.getPrimaryBlue(), Dp.m9424constructorimpl(3.0f), 0L, 0, 0.0f, composer2, PaddleTextPredictor.VOCAB_SIZE, 56);
                        composer2.endReplaceGroup();
                    } else {
                        composer2.startReplaceGroup(267911695);
                        composer2.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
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
                function4 = function6;
                bitmap3 = bitmap5;
                function3 = function5;
            }
            modifier3 = modifier2;
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfilePhotoViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return WorkfilePhotoViewKt.WorkfilePhotoView$lambda$11(str, photoLoader, bitmap3, function3, function4, modifier3, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        bitmap2 = bitmap;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                if (composerStartRestartGroup.changedInstance(function2)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    function1 = function0;
                    if (composerStartRestartGroup.changedInstance(function1)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 32;
                if (i8 != 0) {
                    i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    modifier2 = modifier;
                } else {
                    modifier2 = modifier;
                    if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        if (composerStartRestartGroup.changed(modifier2)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i3 |= i9;
                    }
                }
                if ((i3 & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    function3 = function2;
                    bitmap3 = bitmap2;
                    function4 = function1;
                } else {
                    if (i12 != 0) {
                        bitmap4 = null;
                    } else {
                        bitmap4 = bitmap2;
                    }
                    if (i4 != 0) {
                        function5 = null;
                    } else {
                        function5 = function2;
                    }
                    if (i6 != 0) {
                        function1 = null;
                    }
                    if (i8 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(467117958, i3, -1, "com.cccis.cccone.views.workFile.common.photoViewer.WorkfilePhotoView (WorkfilePhotoView.kt:41)");
                    }
                    ProvidableCompositionLocal<Context> localContext5 = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume5 = composerStartRestartGroup.consume(localContext5);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Context context5 = (Context) objConsume5;
                    iCoerceAtLeast = RangesKt.coerceAtLeast(context5.getResources().getDisplayMetrics().widthPixels, 1);
                    iCoerceAtLeast2 = RangesKt.coerceAtLeast(context5.getResources().getDisplayMetrics().heightPixels, 1);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2071191315, "CC(remember):WorkfilePhotoView.kt#9igjgp");
                    i10 = i3 & 14;
                    if (i10 == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z2) {
                        if (str == null) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        MutableState mutableStateMutableStateOf$default15 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z3), null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default15);
                        objRememberedValue = mutableStateMutableStateOf$default15;
                    } else {
                        if (str == null) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        MutableState mutableStateMutableStateOf$default16 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z3), null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default16);
                        objRememberedValue = mutableStateMutableStateOf$default16;
                    }
                    mutableState = (MutableState) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2071188370, "CC(remember):WorkfilePhotoView.kt#9igjgp");
                    if (i10 == 4) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!z4) {
                        MutableState mutableStateMutableStateOf$default17 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default17);
                        objRememberedValue2 = mutableStateMutableStateOf$default17;
                    } else {
                        MutableState mutableStateMutableStateOf$default18 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default18);
                        objRememberedValue2 = mutableStateMutableStateOf$default18;
                    }
                    mutableState2 = (MutableState) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2071186449, "CC(remember):WorkfilePhotoView.kt#9igjgp");
                    if (i10 == 4) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    Object objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                    if (z5) {
                        objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(bitmap4, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objMutableStateOf$default);
                    } else {
                        objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(bitmap4, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objMutableStateOf$default);
                    }
                    mutableState3 = (MutableState) objMutableStateOf$default;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2071181804, "CC(remember):WorkfilePhotoView.kt#9igjgp");
                    boolean zChangedInstance9 = composerStartRestartGroup.changedInstance(bitmap4) | composerStartRestartGroup.changed(mutableState3) | composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(mutableState);
                    if (i10 == 4) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    boolean zChangedInstance10 = zChangedInstance9 | z6 | composerStartRestartGroup.changedInstance(photoLoader) | composerStartRestartGroup.changed(iCoerceAtLeast) | composerStartRestartGroup.changed(iCoerceAtLeast2);
                    if ((i3 & 7168) == 2048) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    z8 = z7 | zChangedInstance10;
                    Object objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                    if (z8) {
                        mutableState4 = mutableState2;
                        obj = null;
                        mutableState5 = mutableState3;
                        i11 = 1;
                        mutableState6 = mutableState;
                        str2 = str;
                        workfilePhotoViewKt$WorkfilePhotoView$1$1 = new WorkfilePhotoViewKt$WorkfilePhotoView$1$1(bitmap4, str, mutableState5, mutableState4, mutableState, photoLoader, function5, iCoerceAtLeast, iCoerceAtLeast2, null);
                        composerStartRestartGroup.updateRememberedValue(workfilePhotoViewKt$WorkfilePhotoView$1$1);
                    } else {
                        mutableState4 = mutableState2;
                        obj = null;
                        mutableState5 = mutableState3;
                        i11 = 1;
                        mutableState6 = mutableState;
                        str2 = str;
                        workfilePhotoViewKt$WorkfilePhotoView$1$1 = new WorkfilePhotoViewKt$WorkfilePhotoView$1$1(bitmap4, str, mutableState5, mutableState4, mutableState, photoLoader, function5, iCoerceAtLeast, iCoerceAtLeast2, null);
                        composerStartRestartGroup.updateRememberedValue(workfilePhotoViewKt$WorkfilePhotoView$1$1);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    EffectsKt.LaunchedEffect(str2, bitmap4, (Function2) workfilePhotoViewKt$WorkfilePhotoView$1$1, composerStartRestartGroup, ((i3 >> 3) & 112) | i10);
                    Modifier modifierM1455backgroundbw27NRU$default5 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(modifier2, 0.0f, i11, obj), ColorKt.getPrimaryBg(), null, 2, null);
                    Alignment center9 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy9 = BoxKt.maybeCachedBoxMeasurePolicy(center9, false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap9 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1455backgroundbw27NRU$default5);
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
                    Updater.m5697setimpl(composerM5689constructorimpl9, measurePolicyMaybeCachedBoxMeasurePolicy9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl9, currentCompositionLocalMap9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl9, Integer.valueOf(iHashCode9), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl9, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl9, modifierMaterializeModifier9, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance9 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1425182058, "C:WorkfilePhotoView.kt#1zedq3");
                    if (WorkfilePhotoView$lambda$7(mutableState5) != null) {
                        composerStartRestartGroup.startReplaceGroup(-1425172542);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "98@3529L180");
                        Function0<Unit> function11 = function1;
                        TouchImageViewComposableKt.TouchImageViewComposable(WorkfilePhotoView$lambda$7(mutableState5), function11, SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, i11, obj), composerStartRestartGroup, ((i3 >> 9) & 112) | 384, 0);
                        function6 = function11;
                        composerStartRestartGroup.endReplaceGroup();
                        composer2 = composerStartRestartGroup;
                        bitmap5 = bitmap4;
                        modifier2 = modifier2;
                    } else {
                        function6 = function1;
                        composerStartRestartGroup.startReplaceGroup(-1424921938);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "106@3763L776");
                        Modifier modifierM2090size3ABfNKs9 = SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(64.0f));
                        Alignment center10 = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy10 = BoxKt.maybeCachedBoxMeasurePolicy(center10, false);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap10 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier10 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2090size3ABfNKs9);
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
                        Updater.m5697setimpl(composerM5689constructorimpl10, measurePolicyMaybeCachedBoxMeasurePolicy10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl10, currentCompositionLocalMap10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl10, Integer.valueOf(iHashCode10), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl10, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl10, modifierMaterializeModifier10, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance10 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 267331252, "C111@3958L46,110@3917L310:WorkfilePhotoView.kt#1zedq3");
                        Painter painterPainterResource5 = PainterResources_androidKt.painterResource(R.drawable.ic_camera_no_photo, composerStartRestartGroup, 0);
                        Modifier modifierM2090size3ABfNKs10 = SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(64.0f));
                        ColorFilter.Companion companion5 = ColorFilter.INSTANCE;
                        if (WorkfilePhotoView$lambda$4(mutableState4)) {
                            jM6613getBlack0d7_KjU = ColorKt.getRed();
                        } else {
                            jM6613getBlack0d7_KjU = Color.INSTANCE.m6613getBlack0d7_KjU();
                        }
                        composer2 = composerStartRestartGroup;
                        bitmap5 = bitmap4;
                        ImageKt.Image(painterPainterResource5, (String) null, modifierM2090size3ABfNKs10, (Alignment) null, (ContentScale) null, 0.0f, ColorFilter.Companion.m6628tintxETnrds$default(companion5, jM6613getBlack0d7_KjU, 0, 2, null), composer2, Painter.$stable | 432, 56);
                        if (WorkfilePhotoView$lambda$1(mutableState6)) {
                            composer2.startReplaceGroup(267664718);
                            ComposerKt.sourceInformation(composer2, "118@4290L209");
                            ProgressIndicatorKt.m3952CircularProgressIndicator4lLiAd8(SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(64.0f)), ColorKt.getPrimaryBlue(), Dp.m9424constructorimpl(3.0f), 0L, 0, 0.0f, composer2, PaddleTextPredictor.VOCAB_SIZE, 56);
                            composer2.endReplaceGroup();
                        } else {
                            composer2.startReplaceGroup(267911695);
                            composer2.endReplaceGroup();
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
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
                    function4 = function6;
                    bitmap3 = bitmap5;
                    function3 = function5;
                }
                modifier3 = modifier2;
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfilePhotoViewKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return WorkfilePhotoViewKt.WorkfilePhotoView$lambda$11(str, photoLoader, bitmap3, function3, function4, modifier3, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            function1 = function0;
            i8 = i2 & 32;
            if (i8 != 0) {
                i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                modifier2 = modifier;
            } else {
                modifier2 = modifier;
                if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changed(modifier2)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i3 |= i9;
                }
            }
            if ((i3 & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                function3 = function2;
                bitmap3 = bitmap2;
                function4 = function1;
            } else {
                if (i12 != 0) {
                    bitmap4 = null;
                } else {
                    bitmap4 = bitmap2;
                }
                if (i4 != 0) {
                    function5 = null;
                } else {
                    function5 = function2;
                }
                if (i6 != 0) {
                    function1 = null;
                }
                if (i8 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(467117958, i3, -1, "com.cccis.cccone.views.workFile.common.photoViewer.WorkfilePhotoView (WorkfilePhotoView.kt:41)");
                }
                ProvidableCompositionLocal<Context> localContext6 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume6 = composerStartRestartGroup.consume(localContext6);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Context context6 = (Context) objConsume6;
                iCoerceAtLeast = RangesKt.coerceAtLeast(context6.getResources().getDisplayMetrics().widthPixels, 1);
                iCoerceAtLeast2 = RangesKt.coerceAtLeast(context6.getResources().getDisplayMetrics().heightPixels, 1);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2071191315, "CC(remember):WorkfilePhotoView.kt#9igjgp");
                i10 = i3 & 14;
                if (i10 == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z2) {
                    if (str == null) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    MutableState mutableStateMutableStateOf$default19 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z3), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default19);
                    objRememberedValue = mutableStateMutableStateOf$default19;
                } else {
                    if (str == null) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    MutableState mutableStateMutableStateOf$default110 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z3), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default110);
                    objRememberedValue = mutableStateMutableStateOf$default110;
                }
                mutableState = (MutableState) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2071188370, "CC(remember):WorkfilePhotoView.kt#9igjgp");
                if (i10 == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!z4) {
                    MutableState mutableStateMutableStateOf$default111 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default111);
                    objRememberedValue2 = mutableStateMutableStateOf$default111;
                } else {
                    MutableState mutableStateMutableStateOf$default112 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default112);
                    objRememberedValue2 = mutableStateMutableStateOf$default112;
                }
                mutableState2 = (MutableState) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2071186449, "CC(remember):WorkfilePhotoView.kt#9igjgp");
                if (i10 == 4) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                Object objRememberedValue13 = composerStartRestartGroup.rememberedValue();
                if (z5) {
                    objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(bitmap4, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objMutableStateOf$default);
                } else {
                    objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(bitmap4, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objMutableStateOf$default);
                }
                mutableState3 = (MutableState) objMutableStateOf$default;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2071181804, "CC(remember):WorkfilePhotoView.kt#9igjgp");
                boolean zChangedInstance11 = composerStartRestartGroup.changedInstance(bitmap4) | composerStartRestartGroup.changed(mutableState3) | composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(mutableState);
                if (i10 == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolean zChangedInstance12 = zChangedInstance11 | z6 | composerStartRestartGroup.changedInstance(photoLoader) | composerStartRestartGroup.changed(iCoerceAtLeast) | composerStartRestartGroup.changed(iCoerceAtLeast2);
                if ((i3 & 7168) == 2048) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z8 = z7 | zChangedInstance12;
                Object objRememberedValue14 = composerStartRestartGroup.rememberedValue();
                if (z8) {
                    mutableState4 = mutableState2;
                    obj = null;
                    mutableState5 = mutableState3;
                    i11 = 1;
                    mutableState6 = mutableState;
                    str2 = str;
                    workfilePhotoViewKt$WorkfilePhotoView$1$1 = new WorkfilePhotoViewKt$WorkfilePhotoView$1$1(bitmap4, str, mutableState5, mutableState4, mutableState, photoLoader, function5, iCoerceAtLeast, iCoerceAtLeast2, null);
                    composerStartRestartGroup.updateRememberedValue(workfilePhotoViewKt$WorkfilePhotoView$1$1);
                } else {
                    mutableState4 = mutableState2;
                    obj = null;
                    mutableState5 = mutableState3;
                    i11 = 1;
                    mutableState6 = mutableState;
                    str2 = str;
                    workfilePhotoViewKt$WorkfilePhotoView$1$1 = new WorkfilePhotoViewKt$WorkfilePhotoView$1$1(bitmap4, str, mutableState5, mutableState4, mutableState, photoLoader, function5, iCoerceAtLeast, iCoerceAtLeast2, null);
                    composerStartRestartGroup.updateRememberedValue(workfilePhotoViewKt$WorkfilePhotoView$1$1);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(str2, bitmap4, (Function2) workfilePhotoViewKt$WorkfilePhotoView$1$1, composerStartRestartGroup, ((i3 >> 3) & 112) | i10);
                Modifier modifierM1455backgroundbw27NRU$default6 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(modifier2, 0.0f, i11, obj), ColorKt.getPrimaryBg(), null, 2, null);
                Alignment center11 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy11 = BoxKt.maybeCachedBoxMeasurePolicy(center11, false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode11 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap11 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier11 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1455backgroundbw27NRU$default6);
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
                Composer composerM5689constructorimpl11 = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl11, measurePolicyMaybeCachedBoxMeasurePolicy11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl11, currentCompositionLocalMap11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl11, Integer.valueOf(iHashCode11), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl11, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl11, modifierMaterializeModifier11, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance11 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1425182058, "C:WorkfilePhotoView.kt#1zedq3");
                if (WorkfilePhotoView$lambda$7(mutableState5) != null) {
                    composerStartRestartGroup.startReplaceGroup(-1425172542);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "98@3529L180");
                    Function0<Unit> function12 = function1;
                    TouchImageViewComposableKt.TouchImageViewComposable(WorkfilePhotoView$lambda$7(mutableState5), function12, SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, i11, obj), composerStartRestartGroup, ((i3 >> 9) & 112) | 384, 0);
                    function6 = function12;
                    composerStartRestartGroup.endReplaceGroup();
                    composer2 = composerStartRestartGroup;
                    bitmap5 = bitmap4;
                    modifier2 = modifier2;
                } else {
                    function6 = function1;
                    composerStartRestartGroup.startReplaceGroup(-1424921938);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "106@3763L776");
                    Modifier modifierM2090size3ABfNKs11 = SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(64.0f));
                    Alignment center12 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy12 = BoxKt.maybeCachedBoxMeasurePolicy(center12, false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode12 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap12 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier12 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2090size3ABfNKs11);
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
                    Composer composerM5689constructorimpl12 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl12, measurePolicyMaybeCachedBoxMeasurePolicy12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl12, currentCompositionLocalMap12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl12, Integer.valueOf(iHashCode12), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl12, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl12, modifierMaterializeModifier12, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance12 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 267331252, "C111@3958L46,110@3917L310:WorkfilePhotoView.kt#1zedq3");
                    Painter painterPainterResource6 = PainterResources_androidKt.painterResource(R.drawable.ic_camera_no_photo, composerStartRestartGroup, 0);
                    Modifier modifierM2090size3ABfNKs12 = SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(64.0f));
                    ColorFilter.Companion companion6 = ColorFilter.INSTANCE;
                    if (WorkfilePhotoView$lambda$4(mutableState4)) {
                        jM6613getBlack0d7_KjU = ColorKt.getRed();
                    } else {
                        jM6613getBlack0d7_KjU = Color.INSTANCE.m6613getBlack0d7_KjU();
                    }
                    composer2 = composerStartRestartGroup;
                    bitmap5 = bitmap4;
                    ImageKt.Image(painterPainterResource6, (String) null, modifierM2090size3ABfNKs12, (Alignment) null, (ContentScale) null, 0.0f, ColorFilter.Companion.m6628tintxETnrds$default(companion6, jM6613getBlack0d7_KjU, 0, 2, null), composer2, Painter.$stable | 432, 56);
                    if (WorkfilePhotoView$lambda$1(mutableState6)) {
                        composer2.startReplaceGroup(267664718);
                        ComposerKt.sourceInformation(composer2, "118@4290L209");
                        ProgressIndicatorKt.m3952CircularProgressIndicator4lLiAd8(SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(64.0f)), ColorKt.getPrimaryBlue(), Dp.m9424constructorimpl(3.0f), 0L, 0, 0.0f, composer2, PaddleTextPredictor.VOCAB_SIZE, 56);
                        composer2.endReplaceGroup();
                    } else {
                        composer2.startReplaceGroup(267911695);
                        composer2.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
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
                function4 = function6;
                bitmap3 = bitmap5;
                function3 = function5;
            }
            modifier3 = modifier2;
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfilePhotoViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return WorkfilePhotoViewKt.WorkfilePhotoView$lambda$11(str, photoLoader, bitmap3, function3, function4, modifier3, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        i6 = i2 & 16;
        if (i6 != 0) {
            if ((i & 24576) == 0) {
                function1 = function0;
                if (composerStartRestartGroup.changedInstance(function1)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i3 |= i7;
            }
            i8 = i2 & 32;
            if (i8 != 0) {
                i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                modifier2 = modifier;
            } else {
                modifier2 = modifier;
                if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changed(modifier2)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i3 |= i9;
                }
            }
            if ((i3 & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                function3 = function2;
                bitmap3 = bitmap2;
                function4 = function1;
            } else {
                if (i12 != 0) {
                    bitmap4 = null;
                } else {
                    bitmap4 = bitmap2;
                }
                if (i4 != 0) {
                    function5 = null;
                } else {
                    function5 = function2;
                }
                if (i6 != 0) {
                    function1 = null;
                }
                if (i8 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(467117958, i3, -1, "com.cccis.cccone.views.workFile.common.photoViewer.WorkfilePhotoView (WorkfilePhotoView.kt:41)");
                }
                ProvidableCompositionLocal<Context> localContext7 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume7 = composerStartRestartGroup.consume(localContext7);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Context context7 = (Context) objConsume7;
                iCoerceAtLeast = RangesKt.coerceAtLeast(context7.getResources().getDisplayMetrics().widthPixels, 1);
                iCoerceAtLeast2 = RangesKt.coerceAtLeast(context7.getResources().getDisplayMetrics().heightPixels, 1);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2071191315, "CC(remember):WorkfilePhotoView.kt#9igjgp");
                i10 = i3 & 14;
                if (i10 == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z2) {
                    if (str == null) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    MutableState mutableStateMutableStateOf$default113 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z3), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default113);
                    objRememberedValue = mutableStateMutableStateOf$default113;
                } else {
                    if (str == null) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    MutableState mutableStateMutableStateOf$default114 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z3), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default114);
                    objRememberedValue = mutableStateMutableStateOf$default114;
                }
                mutableState = (MutableState) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2071188370, "CC(remember):WorkfilePhotoView.kt#9igjgp");
                if (i10 == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!z4) {
                    MutableState mutableStateMutableStateOf$default115 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default115);
                    objRememberedValue2 = mutableStateMutableStateOf$default115;
                } else {
                    MutableState mutableStateMutableStateOf$default116 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default116);
                    objRememberedValue2 = mutableStateMutableStateOf$default116;
                }
                mutableState2 = (MutableState) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2071186449, "CC(remember):WorkfilePhotoView.kt#9igjgp");
                if (i10 == 4) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                Object objRememberedValue15 = composerStartRestartGroup.rememberedValue();
                if (z5) {
                    objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(bitmap4, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objMutableStateOf$default);
                } else {
                    objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(bitmap4, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objMutableStateOf$default);
                }
                mutableState3 = (MutableState) objMutableStateOf$default;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2071181804, "CC(remember):WorkfilePhotoView.kt#9igjgp");
                boolean zChangedInstance13 = composerStartRestartGroup.changedInstance(bitmap4) | composerStartRestartGroup.changed(mutableState3) | composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(mutableState);
                if (i10 == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolean zChangedInstance14 = zChangedInstance13 | z6 | composerStartRestartGroup.changedInstance(photoLoader) | composerStartRestartGroup.changed(iCoerceAtLeast) | composerStartRestartGroup.changed(iCoerceAtLeast2);
                if ((i3 & 7168) == 2048) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z8 = z7 | zChangedInstance14;
                Object objRememberedValue16 = composerStartRestartGroup.rememberedValue();
                if (z8) {
                    mutableState4 = mutableState2;
                    obj = null;
                    mutableState5 = mutableState3;
                    i11 = 1;
                    mutableState6 = mutableState;
                    str2 = str;
                    workfilePhotoViewKt$WorkfilePhotoView$1$1 = new WorkfilePhotoViewKt$WorkfilePhotoView$1$1(bitmap4, str, mutableState5, mutableState4, mutableState, photoLoader, function5, iCoerceAtLeast, iCoerceAtLeast2, null);
                    composerStartRestartGroup.updateRememberedValue(workfilePhotoViewKt$WorkfilePhotoView$1$1);
                } else {
                    mutableState4 = mutableState2;
                    obj = null;
                    mutableState5 = mutableState3;
                    i11 = 1;
                    mutableState6 = mutableState;
                    str2 = str;
                    workfilePhotoViewKt$WorkfilePhotoView$1$1 = new WorkfilePhotoViewKt$WorkfilePhotoView$1$1(bitmap4, str, mutableState5, mutableState4, mutableState, photoLoader, function5, iCoerceAtLeast, iCoerceAtLeast2, null);
                    composerStartRestartGroup.updateRememberedValue(workfilePhotoViewKt$WorkfilePhotoView$1$1);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(str2, bitmap4, (Function2) workfilePhotoViewKt$WorkfilePhotoView$1$1, composerStartRestartGroup, ((i3 >> 3) & 112) | i10);
                Modifier modifierM1455backgroundbw27NRU$default7 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(modifier2, 0.0f, i11, obj), ColorKt.getPrimaryBg(), null, 2, null);
                Alignment center13 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy13 = BoxKt.maybeCachedBoxMeasurePolicy(center13, false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode13 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap13 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier13 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1455backgroundbw27NRU$default7);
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
                Updater.m5697setimpl(composerM5689constructorimpl13, measurePolicyMaybeCachedBoxMeasurePolicy13, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl13, currentCompositionLocalMap13, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl13, Integer.valueOf(iHashCode13), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl13, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl13, modifierMaterializeModifier13, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance13 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1425182058, "C:WorkfilePhotoView.kt#1zedq3");
                if (WorkfilePhotoView$lambda$7(mutableState5) != null) {
                    composerStartRestartGroup.startReplaceGroup(-1425172542);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "98@3529L180");
                    Function0<Unit> function13 = function1;
                    TouchImageViewComposableKt.TouchImageViewComposable(WorkfilePhotoView$lambda$7(mutableState5), function13, SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, i11, obj), composerStartRestartGroup, ((i3 >> 9) & 112) | 384, 0);
                    function6 = function13;
                    composerStartRestartGroup.endReplaceGroup();
                    composer2 = composerStartRestartGroup;
                    bitmap5 = bitmap4;
                    modifier2 = modifier2;
                } else {
                    function6 = function1;
                    composerStartRestartGroup.startReplaceGroup(-1424921938);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "106@3763L776");
                    Modifier modifierM2090size3ABfNKs13 = SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(64.0f));
                    Alignment center14 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy14 = BoxKt.maybeCachedBoxMeasurePolicy(center14, false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode14 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap14 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier14 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2090size3ABfNKs13);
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
                    Updater.m5697setimpl(composerM5689constructorimpl14, measurePolicyMaybeCachedBoxMeasurePolicy14, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl14, currentCompositionLocalMap14, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl14, Integer.valueOf(iHashCode14), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl14, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl14, modifierMaterializeModifier14, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance14 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 267331252, "C111@3958L46,110@3917L310:WorkfilePhotoView.kt#1zedq3");
                    Painter painterPainterResource7 = PainterResources_androidKt.painterResource(R.drawable.ic_camera_no_photo, composerStartRestartGroup, 0);
                    Modifier modifierM2090size3ABfNKs14 = SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(64.0f));
                    ColorFilter.Companion companion7 = ColorFilter.INSTANCE;
                    if (WorkfilePhotoView$lambda$4(mutableState4)) {
                        jM6613getBlack0d7_KjU = ColorKt.getRed();
                    } else {
                        jM6613getBlack0d7_KjU = Color.INSTANCE.m6613getBlack0d7_KjU();
                    }
                    composer2 = composerStartRestartGroup;
                    bitmap5 = bitmap4;
                    ImageKt.Image(painterPainterResource7, (String) null, modifierM2090size3ABfNKs14, (Alignment) null, (ContentScale) null, 0.0f, ColorFilter.Companion.m6628tintxETnrds$default(companion7, jM6613getBlack0d7_KjU, 0, 2, null), composer2, Painter.$stable | 432, 56);
                    if (WorkfilePhotoView$lambda$1(mutableState6)) {
                        composer2.startReplaceGroup(267664718);
                        ComposerKt.sourceInformation(composer2, "118@4290L209");
                        ProgressIndicatorKt.m3952CircularProgressIndicator4lLiAd8(SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(64.0f)), ColorKt.getPrimaryBlue(), Dp.m9424constructorimpl(3.0f), 0L, 0, 0.0f, composer2, PaddleTextPredictor.VOCAB_SIZE, 56);
                        composer2.endReplaceGroup();
                    } else {
                        composer2.startReplaceGroup(267911695);
                        composer2.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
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
                function4 = function6;
                bitmap3 = bitmap5;
                function3 = function5;
            }
            modifier3 = modifier2;
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfilePhotoViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return WorkfilePhotoViewKt.WorkfilePhotoView$lambda$11(str, photoLoader, bitmap3, function3, function4, modifier3, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        function1 = function0;
        i8 = i2 & 32;
        if (i8 != 0) {
            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            modifier2 = modifier;
        } else {
            modifier2 = modifier;
            if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                if (composerStartRestartGroup.changed(modifier2)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i3 |= i9;
            }
        }
        if ((i3 & 74899) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            function3 = function2;
            bitmap3 = bitmap2;
            function4 = function1;
        } else {
            if (i12 != 0) {
                bitmap4 = null;
            } else {
                bitmap4 = bitmap2;
            }
            if (i4 != 0) {
                function5 = null;
            } else {
                function5 = function2;
            }
            if (i6 != 0) {
                function1 = null;
            }
            if (i8 != 0) {
                modifier2 = Modifier.INSTANCE;
            } else {
                modifier2 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(467117958, i3, -1, "com.cccis.cccone.views.workFile.common.photoViewer.WorkfilePhotoView (WorkfilePhotoView.kt:41)");
            }
            ProvidableCompositionLocal<Context> localContext8 = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume8 = composerStartRestartGroup.consume(localContext8);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Context context8 = (Context) objConsume8;
            iCoerceAtLeast = RangesKt.coerceAtLeast(context8.getResources().getDisplayMetrics().widthPixels, 1);
            iCoerceAtLeast2 = RangesKt.coerceAtLeast(context8.getResources().getDisplayMetrics().heightPixels, 1);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2071191315, "CC(remember):WorkfilePhotoView.kt#9igjgp");
            i10 = i3 & 14;
            if (i10 == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!z2) {
                if (str == null) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                MutableState mutableStateMutableStateOf$default117 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z3), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default117);
                objRememberedValue = mutableStateMutableStateOf$default117;
            } else {
                if (str == null) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                MutableState mutableStateMutableStateOf$default118 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(z3), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default118);
                objRememberedValue = mutableStateMutableStateOf$default118;
            }
            mutableState = (MutableState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2071188370, "CC(remember):WorkfilePhotoView.kt#9igjgp");
            if (i10 == 4) {
                z4 = true;
            } else {
                z4 = false;
            }
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (!z4) {
                MutableState mutableStateMutableStateOf$default119 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default119);
                objRememberedValue2 = mutableStateMutableStateOf$default119;
            } else {
                MutableState mutableStateMutableStateOf$default1110 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default1110);
                objRememberedValue2 = mutableStateMutableStateOf$default1110;
            }
            mutableState2 = (MutableState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2071186449, "CC(remember):WorkfilePhotoView.kt#9igjgp");
            if (i10 == 4) {
                z5 = true;
            } else {
                z5 = false;
            }
            Object objRememberedValue17 = composerStartRestartGroup.rememberedValue();
            if (z5) {
                objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(bitmap4, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objMutableStateOf$default);
            } else {
                objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(bitmap4, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objMutableStateOf$default);
            }
            mutableState3 = (MutableState) objMutableStateOf$default;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2071181804, "CC(remember):WorkfilePhotoView.kt#9igjgp");
            boolean zChangedInstance15 = composerStartRestartGroup.changedInstance(bitmap4) | composerStartRestartGroup.changed(mutableState3) | composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(mutableState);
            if (i10 == 4) {
                z6 = true;
            } else {
                z6 = false;
            }
            boolean zChangedInstance16 = zChangedInstance15 | z6 | composerStartRestartGroup.changedInstance(photoLoader) | composerStartRestartGroup.changed(iCoerceAtLeast) | composerStartRestartGroup.changed(iCoerceAtLeast2);
            if ((i3 & 7168) == 2048) {
                z7 = true;
            } else {
                z7 = false;
            }
            z8 = z7 | zChangedInstance16;
            Object objRememberedValue18 = composerStartRestartGroup.rememberedValue();
            if (z8) {
                mutableState4 = mutableState2;
                obj = null;
                mutableState5 = mutableState3;
                i11 = 1;
                mutableState6 = mutableState;
                str2 = str;
                workfilePhotoViewKt$WorkfilePhotoView$1$1 = new WorkfilePhotoViewKt$WorkfilePhotoView$1$1(bitmap4, str, mutableState5, mutableState4, mutableState, photoLoader, function5, iCoerceAtLeast, iCoerceAtLeast2, null);
                composerStartRestartGroup.updateRememberedValue(workfilePhotoViewKt$WorkfilePhotoView$1$1);
            } else {
                mutableState4 = mutableState2;
                obj = null;
                mutableState5 = mutableState3;
                i11 = 1;
                mutableState6 = mutableState;
                str2 = str;
                workfilePhotoViewKt$WorkfilePhotoView$1$1 = new WorkfilePhotoViewKt$WorkfilePhotoView$1$1(bitmap4, str, mutableState5, mutableState4, mutableState, photoLoader, function5, iCoerceAtLeast, iCoerceAtLeast2, null);
                composerStartRestartGroup.updateRememberedValue(workfilePhotoViewKt$WorkfilePhotoView$1$1);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(str2, bitmap4, (Function2) workfilePhotoViewKt$WorkfilePhotoView$1$1, composerStartRestartGroup, ((i3 >> 3) & 112) | i10);
            Modifier modifierM1455backgroundbw27NRU$default8 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(modifier2, 0.0f, i11, obj), ColorKt.getPrimaryBg(), null, 2, null);
            Alignment center15 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy15 = BoxKt.maybeCachedBoxMeasurePolicy(center15, false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode15 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap15 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier15 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1455backgroundbw27NRU$default8);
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
            Composer composerM5689constructorimpl15 = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl15, measurePolicyMaybeCachedBoxMeasurePolicy15, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl15, currentCompositionLocalMap15, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl15, Integer.valueOf(iHashCode15), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl15, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl15, modifierMaterializeModifier15, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance15 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1425182058, "C:WorkfilePhotoView.kt#1zedq3");
            if (WorkfilePhotoView$lambda$7(mutableState5) != null) {
                composerStartRestartGroup.startReplaceGroup(-1425172542);
                ComposerKt.sourceInformation(composerStartRestartGroup, "98@3529L180");
                Function0<Unit> function14 = function1;
                TouchImageViewComposableKt.TouchImageViewComposable(WorkfilePhotoView$lambda$7(mutableState5), function14, SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, i11, obj), composerStartRestartGroup, ((i3 >> 9) & 112) | 384, 0);
                function6 = function14;
                composerStartRestartGroup.endReplaceGroup();
                composer2 = composerStartRestartGroup;
                bitmap5 = bitmap4;
                modifier2 = modifier2;
            } else {
                function6 = function1;
                composerStartRestartGroup.startReplaceGroup(-1424921938);
                ComposerKt.sourceInformation(composerStartRestartGroup, "106@3763L776");
                Modifier modifierM2090size3ABfNKs15 = SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(64.0f));
                Alignment center16 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy16 = BoxKt.maybeCachedBoxMeasurePolicy(center16, false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode16 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap16 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier16 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2090size3ABfNKs15);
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
                Composer composerM5689constructorimpl16 = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl16, measurePolicyMaybeCachedBoxMeasurePolicy16, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl16, currentCompositionLocalMap16, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl16, Integer.valueOf(iHashCode16), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl16, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl16, modifierMaterializeModifier16, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance16 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 267331252, "C111@3958L46,110@3917L310:WorkfilePhotoView.kt#1zedq3");
                Painter painterPainterResource8 = PainterResources_androidKt.painterResource(R.drawable.ic_camera_no_photo, composerStartRestartGroup, 0);
                Modifier modifierM2090size3ABfNKs16 = SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(64.0f));
                ColorFilter.Companion companion8 = ColorFilter.INSTANCE;
                if (WorkfilePhotoView$lambda$4(mutableState4)) {
                    jM6613getBlack0d7_KjU = ColorKt.getRed();
                } else {
                    jM6613getBlack0d7_KjU = Color.INSTANCE.m6613getBlack0d7_KjU();
                }
                composer2 = composerStartRestartGroup;
                bitmap5 = bitmap4;
                ImageKt.Image(painterPainterResource8, (String) null, modifierM2090size3ABfNKs16, (Alignment) null, (ContentScale) null, 0.0f, ColorFilter.Companion.m6628tintxETnrds$default(companion8, jM6613getBlack0d7_KjU, 0, 2, null), composer2, Painter.$stable | 432, 56);
                if (WorkfilePhotoView$lambda$1(mutableState6)) {
                    composer2.startReplaceGroup(267664718);
                    ComposerKt.sourceInformation(composer2, "118@4290L209");
                    ProgressIndicatorKt.m3952CircularProgressIndicator4lLiAd8(SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(64.0f)), ColorKt.getPrimaryBlue(), Dp.m9424constructorimpl(3.0f), 0L, 0, 0.0f, composer2, PaddleTextPredictor.VOCAB_SIZE, 56);
                    composer2.endReplaceGroup();
                } else {
                    composer2.startReplaceGroup(267911695);
                    composer2.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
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
            function4 = function6;
            bitmap3 = bitmap5;
            function3 = function5;
        }
        modifier3 = modifier2;
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfilePhotoViewKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return WorkfilePhotoViewKt.WorkfilePhotoView$lambda$11(str, photoLoader, bitmap3, function3, function4, modifier3, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    private static final boolean WorkfilePhotoView$lambda$1(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void WorkfilePhotoView$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean WorkfilePhotoView$lambda$4(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void WorkfilePhotoView$lambda$5(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bitmap WorkfilePhotoView$lambda$7(MutableState<Bitmap> mutableState) {
        return mutableState.getValue();
    }
}
