package com.cccis.cccone.app.ui.compose.component;

import android.graphics.Bitmap;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.cccis.cccone.R;
import com.cccis.cccone.services.attachment.AttachmentService;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: PhotoThumbnailView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a5\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0007¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"PhotoThumbnailView", "", "guid", "", "label", "attachmentService", "Lcom/cccis/cccone/services/attachment/AttachmentService;", "modifier", "Landroidx/compose/ui/Modifier;", "(Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/services/attachment/AttachmentService;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class PhotoThumbnailViewKt {
    static final Unit PhotoThumbnailView$lambda$4(String str, String str2, AttachmentService attachmentService, Modifier modifier, int i, int i2, Composer composer, int i3) {
        PhotoThumbnailView(str, str2, attachmentService, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:102:0x033a  */
    /* JADX WARN: Code duplicated, block: B:105:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:107:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:110:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x004f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0053  */
    /* JADX WARN: Code duplicated, block: B:26:0x0058  */
    /* JADX WARN: Code duplicated, block: B:28:0x005e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0060  */
    /* JADX WARN: Code duplicated, block: B:33:0x0067  */
    /* JADX WARN: Code duplicated, block: B:34:0x006a  */
    /* JADX WARN: Code duplicated, block: B:36:0x006e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0076  */
    /* JADX WARN: Code duplicated, block: B:39:0x0079  */
    /* JADX WARN: Code duplicated, block: B:44:0x0087  */
    /* JADX WARN: Code duplicated, block: B:45:0x0089  */
    /* JADX WARN: Code duplicated, block: B:48:0x0092  */
    /* JADX WARN: Code duplicated, block: B:50:0x0095  */
    /* JADX WARN: Code duplicated, block: B:51:0x0098  */
    /* JADX WARN: Code duplicated, block: B:53:0x009c  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:66:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:67:0x0100  */
    /* JADX WARN: Code duplicated, block: B:70:0x0105  */
    /* JADX WARN: Code duplicated, block: B:76:0x0112  */
    /* JADX WARN: Code duplicated, block: B:79:0x011a  */
    /* JADX WARN: Code duplicated, block: B:83:0x0125  */
    /* JADX WARN: Code duplicated, block: B:86:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:89:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:90:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:93:0x0202  */
    /* JADX WARN: Code duplicated, block: B:95:0x024c  */
    /* JADX WARN: Code duplicated, block: B:96:0x02de  */
    /* JADX WARN: Code duplicated, block: B:98:0x02ed  */
    public static final void PhotoThumbnailView(final String str, String str2, final AttachmentService attachmentService, Modifier modifier, Composer composer, final int i, final int i2) {
        String str3;
        int i3;
        String str4;
        int i4;
        Modifier modifier2;
        int i5;
        int i6;
        boolean z;
        Composer composer2;
        final String str5;
        final Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        String str6;
        Modifier modifier4;
        Object objRememberedValue;
        MutableState mutableState;
        Object objRememberedValue2;
        MutableState mutableState2;
        boolean z2;
        boolean z3;
        boolean z4;
        PhotoThumbnailViewKt$PhotoThumbnailView$1$1 photoThumbnailViewKt$PhotoThumbnailView$1$1RememberedValue;
        MutableState mutableState3;
        Function0<ComposeUiNode> constructor;
        BoxScopeInstance boxScopeInstance;
        Modifier modifier5;
        boolean zChangedInstance;
        int i7;
        Intrinsics.checkNotNullParameter(attachmentService, "attachmentService");
        Composer composerStartRestartGroup = composer.startRestartGroup(-2024545580);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(PhotoThumbnailView)N(guid,label,attachmentService,modifier)38@1586L42,39@1654L34,41@1722L327,41@1694L355,52@2055L1592:PhotoThumbnailView.kt#odpykx");
        if ((i & 6) == 0) {
            str3 = str;
            i3 = (composerStartRestartGroup.changed(str3) ? 4 : 2) | i;
        } else {
            str3 = str;
            i3 = i;
        }
        int i8 = i2 & 2;
        if (i8 == 0) {
            if ((i & 48) == 0) {
                str4 = str2;
                i3 |= composerStartRestartGroup.changed(str4) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                if ((i & 512) == 0) {
                    zChangedInstance = composerStartRestartGroup.changed(attachmentService);
                } else {
                    zChangedInstance = composerStartRestartGroup.changedInstance(attachmentService);
                }
                if (zChangedInstance) {
                    i7 = 256;
                } else {
                    i7 = 128;
                }
                i3 |= i7;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    modifier2 = modifier;
                    if (composerStartRestartGroup.changed(modifier2)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                i6 = i3;
                if ((i6 & 1171) != 1170) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i6 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    str5 = str4;
                    modifier3 = modifier2;
                } else {
                    if (i8 != 0) {
                        str6 = null;
                    } else {
                        str6 = str4;
                    }
                    if (i4 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-2024545580, i6, -1, "com.cccis.cccone.app.ui.compose.component.PhotoThumbnailView (PhotoThumbnailView.kt:36)");
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 31889758, "CC(remember):PhotoThumbnailView.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableState = (MutableState) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 31891926, "CC(remember):PhotoThumbnailView.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    mutableState2 = (MutableState) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Unit unit = Unit.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 31894395, "CC(remember):PhotoThumbnailView.kt#9igjgp");
                    if ((i6 & 14) == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if ((i6 & 896) != 256 || ((i6 & 512) != 0 && composerStartRestartGroup.changedInstance(attachmentService))) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z2 | z3;
                    photoThumbnailViewKt$PhotoThumbnailView$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z4 || photoThumbnailViewKt$PhotoThumbnailView$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        mutableState3 = mutableState;
                        photoThumbnailViewKt$PhotoThumbnailView$1$1RememberedValue = new PhotoThumbnailViewKt$PhotoThumbnailView$1$1(str3, mutableState3, attachmentService, mutableState2, null);
                        composerStartRestartGroup.updateRememberedValue(photoThumbnailViewKt$PhotoThumbnailView$1$1RememberedValue);
                    } else {
                        mutableState3 = mutableState;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) photoThumbnailViewKt$PhotoThumbnailView$1$1RememberedValue, composerStartRestartGroup, 6);
                    Modifier modifierM1455backgroundbw27NRU$default = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.m2076height3ABfNKs(SizeKt.m2095width3ABfNKs(modifier4, Dp.m9424constructorimpl(58.0f)), Dp.m9424constructorimpl(58.0f)), ColorKt.Color(3438276591L), null, 2, null);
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
                    boxScopeInstance = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 612950197, "C:PhotoThumbnailView.kt#odpykx");
                    if (mutableState3.getValue() != null) {
                        composerStartRestartGroup.startReplaceGroup(612958752);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "60@2285L282");
                        ContentScale crop = ContentScale.INSTANCE.getCrop();
                        Object value = mutableState3.getValue();
                        Intrinsics.checkNotNull(value);
                        modifier5 = modifier4;
                        ImageKt.m1512Image5hnEew(AndroidImageBitmap_androidKt.asImageBitmap((Bitmap) value), "", SizeKt.m2090size3ABfNKs(boxScopeInstance.align(modifier4, Alignment.INSTANCE.getCenter()), Dp.m9424constructorimpl(58.0f)), null, crop, 0.0f, null, 0, composerStartRestartGroup, 24624, 232);
                        if (str6 != null) {
                            composerStartRestartGroup = composerStartRestartGroup;
                            composerStartRestartGroup.startReplaceGroup(613290514);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "69@2617L470");
                            String str7 = str6;
                            TextKt.m4297TextNvy7gAk(str7, boxScopeInstance.align(PaddingKt.m2044padding3ABfNKs(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Color.m6586copywmQWz5c$default(Color.INSTANCE.m6613getBlack0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), Dp.m9424constructorimpl(5.0f)), Alignment.INSTANCE.getBottomCenter()), Color.INSTANCE.m6624getWhite0d7_KjU(), null, TextUnitKt.getSp(9), null, null, null, 0L, null, TextAlign.m9270boximpl(TextAlign.INSTANCE.m9277getCentere0LSkKk()), 0L, TextOverflow.INSTANCE.m9335getEllipsisgIe3tQ8(), false, 1, 0, null, null, composerStartRestartGroup, ((i6 >> 3) & 14) | 24960, 24960, 240616);
                            str5 = str7;
                            composerStartRestartGroup = composerStartRestartGroup;
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup = composerStartRestartGroup;
                            str5 = str6;
                            composerStartRestartGroup.startReplaceGroup(613756072);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        modifier5 = modifier4;
                        str5 = str6;
                        if (((Boolean) mutableState2.getValue()).booleanValue()) {
                            composerStartRestartGroup.startReplaceGroup(613805052);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "83@3190L46,82@3157L212");
                            ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.ic_camera_no_photo, composerStartRestartGroup, 0), "", SizeKt.m2090size3ABfNKs(boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenter()), Dp.m9424constructorimpl(32.0f)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, Painter.$stable | 48, 120);
                            composerStartRestartGroup.endReplaceGroup();
                        } else {
                            composerStartRestartGroup.startReplaceGroup(614058880);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "89@3399L232");
                            composer2 = composerStartRestartGroup;
                            TextKt.m4297TextNvy7gAk("No Photo", boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenter()), com.cccis.cccone.app.ui.compose.theme.ColorKt.getSecondaryGrey(), null, TextUnitKt.getSp(11), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 1597830, 0, 262056);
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
                        modifier3 = modifier5;
                    }
                    composer2 = composerStartRestartGroup;
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier5;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.PhotoThumbnailViewKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return PhotoThumbnailViewKt.PhotoThumbnailView$lambda$4(str, str5, attachmentService, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            modifier2 = modifier;
            i6 = i3;
            if ((i6 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i6 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                str5 = str4;
                modifier3 = modifier2;
            } else {
                if (i8 != 0) {
                    str6 = null;
                } else {
                    str6 = str4;
                }
                if (i4 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-2024545580, i6, -1, "com.cccis.cccone.app.ui.compose.component.PhotoThumbnailView (PhotoThumbnailView.kt:36)");
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 31889758, "CC(remember):PhotoThumbnailView.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableState = (MutableState) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 31891926, "CC(remember):PhotoThumbnailView.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableState2 = (MutableState) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Unit unit2 = Unit.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 31894395, "CC(remember):PhotoThumbnailView.kt#9igjgp");
                if ((i6 & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if ((i6 & 896) != 256) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                z4 = z2 | z3;
                photoThumbnailViewKt$PhotoThumbnailView$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (z4) {
                    mutableState3 = mutableState;
                    photoThumbnailViewKt$PhotoThumbnailView$1$1RememberedValue = new PhotoThumbnailViewKt$PhotoThumbnailView$1$1(str3, mutableState3, attachmentService, mutableState2, null);
                    composerStartRestartGroup.updateRememberedValue(photoThumbnailViewKt$PhotoThumbnailView$1$1RememberedValue);
                } else {
                    mutableState3 = mutableState;
                    photoThumbnailViewKt$PhotoThumbnailView$1$1RememberedValue = new PhotoThumbnailViewKt$PhotoThumbnailView$1$1(str3, mutableState3, attachmentService, mutableState2, null);
                    composerStartRestartGroup.updateRememberedValue(photoThumbnailViewKt$PhotoThumbnailView$1$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(unit2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) photoThumbnailViewKt$PhotoThumbnailView$1$1RememberedValue, composerStartRestartGroup, 6);
                Modifier modifierM1455backgroundbw27NRU$default2 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.m2076height3ABfNKs(SizeKt.m2095width3ABfNKs(modifier4, Dp.m9424constructorimpl(58.0f)), Dp.m9424constructorimpl(58.0f)), ColorKt.Color(3438276591L), null, 2, null);
                Alignment center2 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1455backgroundbw27NRU$default2);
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
                boxScopeInstance = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 612950197, "C:PhotoThumbnailView.kt#odpykx");
                if (mutableState3.getValue() != null) {
                    composerStartRestartGroup.startReplaceGroup(612958752);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "60@2285L282");
                    ContentScale crop2 = ContentScale.INSTANCE.getCrop();
                    Object value2 = mutableState3.getValue();
                    Intrinsics.checkNotNull(value2);
                    modifier5 = modifier4;
                    ImageKt.m1512Image5hnEew(AndroidImageBitmap_androidKt.asImageBitmap((Bitmap) value2), "", SizeKt.m2090size3ABfNKs(boxScopeInstance.align(modifier4, Alignment.INSTANCE.getCenter()), Dp.m9424constructorimpl(58.0f)), null, crop2, 0.0f, null, 0, composerStartRestartGroup, 24624, 232);
                    if (str6 != null) {
                        composerStartRestartGroup = composerStartRestartGroup;
                        composerStartRestartGroup.startReplaceGroup(613290514);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "69@2617L470");
                        String str8 = str6;
                        TextKt.m4297TextNvy7gAk(str8, boxScopeInstance.align(PaddingKt.m2044padding3ABfNKs(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Color.m6586copywmQWz5c$default(Color.INSTANCE.m6613getBlack0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), Dp.m9424constructorimpl(5.0f)), Alignment.INSTANCE.getBottomCenter()), Color.INSTANCE.m6624getWhite0d7_KjU(), null, TextUnitKt.getSp(9), null, null, null, 0L, null, TextAlign.m9270boximpl(TextAlign.INSTANCE.m9277getCentere0LSkKk()), 0L, TextOverflow.INSTANCE.m9335getEllipsisgIe3tQ8(), false, 1, 0, null, null, composerStartRestartGroup, ((i6 >> 3) & 14) | 24960, 24960, 240616);
                        str5 = str8;
                        composerStartRestartGroup = composerStartRestartGroup;
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup = composerStartRestartGroup;
                        str5 = str6;
                        composerStartRestartGroup.startReplaceGroup(613756072);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    modifier5 = modifier4;
                    str5 = str6;
                    if (((Boolean) mutableState2.getValue()).booleanValue()) {
                        composerStartRestartGroup.startReplaceGroup(613805052);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "83@3190L46,82@3157L212");
                        ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.ic_camera_no_photo, composerStartRestartGroup, 0), "", SizeKt.m2090size3ABfNKs(boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenter()), Dp.m9424constructorimpl(32.0f)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, Painter.$stable | 48, 120);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(614058880);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "89@3399L232");
                        composer2 = composerStartRestartGroup;
                        TextKt.m4297TextNvy7gAk("No Photo", boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenter()), com.cccis.cccone.app.ui.compose.theme.ColorKt.getSecondaryGrey(), null, TextUnitKt.getSp(11), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 1597830, 0, 262056);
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
                    modifier3 = modifier5;
                }
                composer2 = composerStartRestartGroup;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier5;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.PhotoThumbnailViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PhotoThumbnailViewKt.PhotoThumbnailView$lambda$4(str, str5, attachmentService, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        str4 = str2;
        if ((i & 384) == 0) {
            if ((i & 512) == 0) {
                zChangedInstance = composerStartRestartGroup.changed(attachmentService);
            } else {
                zChangedInstance = composerStartRestartGroup.changedInstance(attachmentService);
            }
            if (zChangedInstance) {
                i7 = 256;
            } else {
                i7 = 128;
            }
            i3 |= i7;
        }
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                modifier2 = modifier;
                if (composerStartRestartGroup.changed(modifier2)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            i6 = i3;
            if ((i6 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i6 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                str5 = str4;
                modifier3 = modifier2;
            } else {
                if (i8 != 0) {
                    str6 = null;
                } else {
                    str6 = str4;
                }
                if (i4 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-2024545580, i6, -1, "com.cccis.cccone.app.ui.compose.component.PhotoThumbnailView (PhotoThumbnailView.kt:36)");
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 31889758, "CC(remember):PhotoThumbnailView.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableState = (MutableState) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 31891926, "CC(remember):PhotoThumbnailView.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableState2 = (MutableState) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Unit unit3 = Unit.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 31894395, "CC(remember):PhotoThumbnailView.kt#9igjgp");
                if ((i6 & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if ((i6 & 896) != 256) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                z4 = z2 | z3;
                photoThumbnailViewKt$PhotoThumbnailView$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (z4) {
                    mutableState3 = mutableState;
                    photoThumbnailViewKt$PhotoThumbnailView$1$1RememberedValue = new PhotoThumbnailViewKt$PhotoThumbnailView$1$1(str3, mutableState3, attachmentService, mutableState2, null);
                    composerStartRestartGroup.updateRememberedValue(photoThumbnailViewKt$PhotoThumbnailView$1$1RememberedValue);
                } else {
                    mutableState3 = mutableState;
                    photoThumbnailViewKt$PhotoThumbnailView$1$1RememberedValue = new PhotoThumbnailViewKt$PhotoThumbnailView$1$1(str3, mutableState3, attachmentService, mutableState2, null);
                    composerStartRestartGroup.updateRememberedValue(photoThumbnailViewKt$PhotoThumbnailView$1$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(unit3, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) photoThumbnailViewKt$PhotoThumbnailView$1$1RememberedValue, composerStartRestartGroup, 6);
                Modifier modifierM1455backgroundbw27NRU$default3 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.m2076height3ABfNKs(SizeKt.m2095width3ABfNKs(modifier4, Dp.m9424constructorimpl(58.0f)), Dp.m9424constructorimpl(58.0f)), ColorKt.Color(3438276591L), null, 2, null);
                Alignment center3 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(center3, false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1455backgroundbw27NRU$default3);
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
                boxScopeInstance = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 612950197, "C:PhotoThumbnailView.kt#odpykx");
                if (mutableState3.getValue() != null) {
                    composerStartRestartGroup.startReplaceGroup(612958752);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "60@2285L282");
                    ContentScale crop3 = ContentScale.INSTANCE.getCrop();
                    Object value3 = mutableState3.getValue();
                    Intrinsics.checkNotNull(value3);
                    modifier5 = modifier4;
                    ImageKt.m1512Image5hnEew(AndroidImageBitmap_androidKt.asImageBitmap((Bitmap) value3), "", SizeKt.m2090size3ABfNKs(boxScopeInstance.align(modifier4, Alignment.INSTANCE.getCenter()), Dp.m9424constructorimpl(58.0f)), null, crop3, 0.0f, null, 0, composerStartRestartGroup, 24624, 232);
                    if (str6 != null) {
                        composerStartRestartGroup = composerStartRestartGroup;
                        composerStartRestartGroup.startReplaceGroup(613290514);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "69@2617L470");
                        String str9 = str6;
                        TextKt.m4297TextNvy7gAk(str9, boxScopeInstance.align(PaddingKt.m2044padding3ABfNKs(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Color.m6586copywmQWz5c$default(Color.INSTANCE.m6613getBlack0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), Dp.m9424constructorimpl(5.0f)), Alignment.INSTANCE.getBottomCenter()), Color.INSTANCE.m6624getWhite0d7_KjU(), null, TextUnitKt.getSp(9), null, null, null, 0L, null, TextAlign.m9270boximpl(TextAlign.INSTANCE.m9277getCentere0LSkKk()), 0L, TextOverflow.INSTANCE.m9335getEllipsisgIe3tQ8(), false, 1, 0, null, null, composerStartRestartGroup, ((i6 >> 3) & 14) | 24960, 24960, 240616);
                        str5 = str9;
                        composerStartRestartGroup = composerStartRestartGroup;
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup = composerStartRestartGroup;
                        str5 = str6;
                        composerStartRestartGroup.startReplaceGroup(613756072);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    modifier5 = modifier4;
                    str5 = str6;
                    if (((Boolean) mutableState2.getValue()).booleanValue()) {
                        composerStartRestartGroup.startReplaceGroup(613805052);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "83@3190L46,82@3157L212");
                        ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.ic_camera_no_photo, composerStartRestartGroup, 0), "", SizeKt.m2090size3ABfNKs(boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenter()), Dp.m9424constructorimpl(32.0f)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, Painter.$stable | 48, 120);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(614058880);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "89@3399L232");
                        composer2 = composerStartRestartGroup;
                        TextKt.m4297TextNvy7gAk("No Photo", boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenter()), com.cccis.cccone.app.ui.compose.theme.ColorKt.getSecondaryGrey(), null, TextUnitKt.getSp(11), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 1597830, 0, 262056);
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
                    modifier3 = modifier5;
                }
                composer2 = composerStartRestartGroup;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier5;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.PhotoThumbnailViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PhotoThumbnailViewKt.PhotoThumbnailView$lambda$4(str, str5, attachmentService, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        modifier2 = modifier;
        i6 = i3;
        if ((i6 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i6 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            str5 = str4;
            modifier3 = modifier2;
        } else {
            if (i8 != 0) {
                str6 = null;
            } else {
                str6 = str4;
            }
            if (i4 != 0) {
                modifier4 = Modifier.INSTANCE;
            } else {
                modifier4 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2024545580, i6, -1, "com.cccis.cccone.app.ui.compose.component.PhotoThumbnailView (PhotoThumbnailView.kt:36)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 31889758, "CC(remember):PhotoThumbnailView.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            mutableState = (MutableState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 31891926, "CC(remember):PhotoThumbnailView.kt#9igjgp");
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            mutableState2 = (MutableState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Unit unit4 = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 31894395, "CC(remember):PhotoThumbnailView.kt#9igjgp");
            if ((i6 & 14) == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            if ((i6 & 896) != 256) {
                z3 = true;
            } else {
                z3 = true;
            }
            z4 = z2 | z3;
            photoThumbnailViewKt$PhotoThumbnailView$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (z4) {
                mutableState3 = mutableState;
                photoThumbnailViewKt$PhotoThumbnailView$1$1RememberedValue = new PhotoThumbnailViewKt$PhotoThumbnailView$1$1(str3, mutableState3, attachmentService, mutableState2, null);
                composerStartRestartGroup.updateRememberedValue(photoThumbnailViewKt$PhotoThumbnailView$1$1RememberedValue);
            } else {
                mutableState3 = mutableState;
                photoThumbnailViewKt$PhotoThumbnailView$1$1RememberedValue = new PhotoThumbnailViewKt$PhotoThumbnailView$1$1(str3, mutableState3, attachmentService, mutableState2, null);
                composerStartRestartGroup.updateRememberedValue(photoThumbnailViewKt$PhotoThumbnailView$1$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(unit4, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) photoThumbnailViewKt$PhotoThumbnailView$1$1RememberedValue, composerStartRestartGroup, 6);
            Modifier modifierM1455backgroundbw27NRU$default4 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.m2076height3ABfNKs(SizeKt.m2095width3ABfNKs(modifier4, Dp.m9424constructorimpl(58.0f)), Dp.m9424constructorimpl(58.0f)), ColorKt.Color(3438276591L), null, 2, null);
            Alignment center4 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(center4, false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1455backgroundbw27NRU$default4);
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
            Composer composerM5689constructorimpl4 = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 612950197, "C:PhotoThumbnailView.kt#odpykx");
            if (mutableState3.getValue() != null) {
                composerStartRestartGroup.startReplaceGroup(612958752);
                ComposerKt.sourceInformation(composerStartRestartGroup, "60@2285L282");
                ContentScale crop4 = ContentScale.INSTANCE.getCrop();
                Object value4 = mutableState3.getValue();
                Intrinsics.checkNotNull(value4);
                modifier5 = modifier4;
                ImageKt.m1512Image5hnEew(AndroidImageBitmap_androidKt.asImageBitmap((Bitmap) value4), "", SizeKt.m2090size3ABfNKs(boxScopeInstance.align(modifier4, Alignment.INSTANCE.getCenter()), Dp.m9424constructorimpl(58.0f)), null, crop4, 0.0f, null, 0, composerStartRestartGroup, 24624, 232);
                if (str6 != null) {
                    composerStartRestartGroup = composerStartRestartGroup;
                    composerStartRestartGroup.startReplaceGroup(613290514);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "69@2617L470");
                    String str10 = str6;
                    TextKt.m4297TextNvy7gAk(str10, boxScopeInstance.align(PaddingKt.m2044padding3ABfNKs(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Color.m6586copywmQWz5c$default(Color.INSTANCE.m6613getBlack0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), Dp.m9424constructorimpl(5.0f)), Alignment.INSTANCE.getBottomCenter()), Color.INSTANCE.m6624getWhite0d7_KjU(), null, TextUnitKt.getSp(9), null, null, null, 0L, null, TextAlign.m9270boximpl(TextAlign.INSTANCE.m9277getCentere0LSkKk()), 0L, TextOverflow.INSTANCE.m9335getEllipsisgIe3tQ8(), false, 1, 0, null, null, composerStartRestartGroup, ((i6 >> 3) & 14) | 24960, 24960, 240616);
                    str5 = str10;
                    composerStartRestartGroup = composerStartRestartGroup;
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup = composerStartRestartGroup;
                    str5 = str6;
                    composerStartRestartGroup.startReplaceGroup(613756072);
                    composerStartRestartGroup.endReplaceGroup();
                }
                composerStartRestartGroup.endReplaceGroup();
            } else {
                modifier5 = modifier4;
                str5 = str6;
                if (((Boolean) mutableState2.getValue()).booleanValue()) {
                    composerStartRestartGroup.startReplaceGroup(613805052);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "83@3190L46,82@3157L212");
                    ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.ic_camera_no_photo, composerStartRestartGroup, 0), "", SizeKt.m2090size3ABfNKs(boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenter()), Dp.m9424constructorimpl(32.0f)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, Painter.$stable | 48, 120);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(614058880);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "89@3399L232");
                    composer2 = composerStartRestartGroup;
                    TextKt.m4297TextNvy7gAk("No Photo", boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenter()), com.cccis.cccone.app.ui.compose.theme.ColorKt.getSecondaryGrey(), null, TextUnitKt.getSp(11), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 1597830, 0, 262056);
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
                modifier3 = modifier5;
            }
            composer2 = composerStartRestartGroup;
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier5;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.PhotoThumbnailViewKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoThumbnailViewKt.PhotoThumbnailView$lambda$4(str, str5, attachmentService, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
