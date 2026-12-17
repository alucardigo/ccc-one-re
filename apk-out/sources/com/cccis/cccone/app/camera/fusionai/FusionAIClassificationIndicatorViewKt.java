package com.cccis.cccone.app.camera.fusionai;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.AspectRatioKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.IconKt;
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
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.composer.linkbuffer.GroupFlagsKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.profileinstaller.ProfileVerifier;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentClassificationType;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: FusionAIClassificationIndicatorView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\u001a?\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0001¢\u0006\u0002\u0010\f\u001ay\u0010\r\u001a\u00020\u00012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00112\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u000f2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001aS\u0010\u001f\u001a\u00020\u0001*\u00020 2\u0006\u0010!\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020\u00192\u0006\u0010#\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010%\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\u0014H\u0002¢\u0006\u0004\b'\u0010(¨\u0006)²\u0006\n\u0010*\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\n\u0010+\u001a\u00020\u000fX\u008a\u0084\u0002²\u0006\n\u0010,\u001a\u00020\u000fX\u008a\u0084\u0002"}, d2 = {"FusionAIClassificationIndicatorView", "", "activeClassification", "Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;", "capturedClassifications", "", "isLandscape", "", "style", "Lcom/cccis/cccone/app/camera/fusionai/FusionAIClassificationIndicatorStyle;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;Ljava/util/List;ZLcom/cccis/cccone/app/camera/fusionai/FusionAIClassificationIndicatorStyle;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "SegmentedCircleBorder", "segmentColors", "Landroidx/compose/ui/graphics/Color;", "borderWidth", "Landroidx/compose/ui/unit/Dp;", "imageSize", "gapDegrees", "", "startAngle", "segmentBorderColor", "segmentBorderThickness", "activeSegmentIndex", "", "activeSegmentBackgroundColor", "activeSegmentBorderColor", "defaultUnclassifiedSegmentColor", "SegmentedCircleBorder-vfSGFXk", "(Ljava/util/List;FFFFJFLjava/lang/Integer;JJJLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;III)V", "drawRingSegment", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", FirebaseAnalytics.Param.INDEX, "total", TypedValues.Custom.S_COLOR, "borderWidthPx", "borderColor", "borderThicknessPx", "drawRingSegment-lut5qLc", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;IIJFFFJF)V", "androidApp", "isBlinking", "animatedActiveSegmentColor", "animatedActiveSegmentBorderColor"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class FusionAIClassificationIndicatorViewKt {

    /* JADX INFO: compiled from: FusionAIClassificationIndicatorView.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FusionAIClassificationIndicatorStyle.values().length];
            try {
                iArr[FusionAIClassificationIndicatorStyle.Segmented.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FusionAIClassificationIndicatorStyle.Compact.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static final Unit FusionAIClassificationIndicatorView$lambda$4(AttachmentClassificationType attachmentClassificationType, List list, boolean z, FusionAIClassificationIndicatorStyle fusionAIClassificationIndicatorStyle, Modifier modifier, int i, int i2, Composer composer, int i3) {
        FusionAIClassificationIndicatorView(attachmentClassificationType, list, z, fusionAIClassificationIndicatorStyle, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit SegmentedCircleBorder_vfSGFXk$lambda$7(List list, float f, float f2, float f3, float f4, long j, float f5, Integer num, long j2, long j3, long j4, Modifier modifier, int i, int i2, int i3, Composer composer, int i4) {
        m10623SegmentedCircleBordervfSGFXk(list, f, f2, f3, f4, j, f5, num, j2, j3, j4, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:104:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:107:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x009e  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:60:0x01a7 A[LOOP:0: B:58:0x01a1->B:60:0x01a7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:62:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:63:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:66:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:71:0x0200  */
    /* JADX WARN: Code duplicated, block: B:75:0x021c  */
    /* JADX WARN: Code duplicated, block: B:77:0x0220  */
    /* JADX WARN: Code duplicated, block: B:79:0x022d  */
    /* JADX WARN: Code duplicated, block: B:80:0x0234  */
    /* JADX WARN: Code duplicated, block: B:83:0x0283  */
    /* JADX WARN: Code duplicated, block: B:86:0x028f  */
    /* JADX WARN: Code duplicated, block: B:87:0x0293  */
    /* JADX WARN: Code duplicated, block: B:89:0x0341  */
    /* JADX WARN: Code duplicated, block: B:91:0x0350  */
    /* JADX WARN: Code duplicated, block: B:93:0x035d  */
    /* JADX WARN: Code duplicated, block: B:94:0x0360  */
    /* JADX WARN: Code duplicated, block: B:97:0x0369  */
    /* JADX WARN: Code duplicated, block: B:98:0x0370  */
    public static final void FusionAIClassificationIndicatorView(final AttachmentClassificationType attachmentClassificationType, final List<? extends AttachmentClassificationType> capturedClassifications, final boolean z, final FusionAIClassificationIndicatorStyle style, Modifier modifier, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        boolean z2;
        final Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier modifier4;
        long jM6586copywmQWz5c$default;
        LinkedHashMap linkedHashMapLinkedMapOf;
        LinkedHashMap linkedHashMap;
        Integer num;
        ArrayList arrayList;
        int i3;
        ArrayList arrayList2;
        int i4;
        float f;
        float fM9424constructorimpl;
        Modifier modifier5;
        float fM9424constructorimpl2;
        Function0<ComposeUiNode> constructor;
        AttachmentClassificationType attachmentClassificationType2;
        long primaryBlue;
        Intrinsics.checkNotNullParameter(capturedClassifications, "capturedClassifications");
        Intrinsics.checkNotNullParameter(style, "style");
        Composer composerStartRestartGroup = composer.startRestartGroup(1955426775);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(FusionAIClassificationIndicatorView)N(activeClassification,capturedClassifications,isLandscape,style,modifier):FusionAIClassificationIndicatorView.kt#taq6j");
        int i5 = (i & 6) == 0 ? (composerStartRestartGroup.changed(attachmentClassificationType == null ? -1 : attachmentClassificationType.ordinal()) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(capturedClassifications) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i5 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i5 |= composerStartRestartGroup.changed(style.ordinal()) ? 2048 : 1024;
        }
        int i6 = i2 & 16;
        if (i6 == 0) {
            if ((i & 24576) == 0) {
                modifier2 = modifier;
                i5 |= composerStartRestartGroup.changed(modifier2) ? 16384 : 8192;
            }
            if ((i5 & 9363) != 9362) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z2, i5 & 1)) {
                if (i6 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1955426775, i5, -1, "com.cccis.cccone.app.camera.fusionai.FusionAIClassificationIndicatorView (FusionAIClassificationIndicatorView.kt:49)");
                }
                jM6586copywmQWz5c$default = Color.m6586copywmQWz5c$default(Color.INSTANCE.m6624getWhite0d7_KjU(), 0.75f, 0.0f, 0.0f, 0.0f, 14, null);
                linkedHashMapLinkedMapOf = MapsKt.linkedMapOf(TuplesKt.to(0, AttachmentClassificationType.RightRear), TuplesKt.to(1, AttachmentClassificationType.Rear), TuplesKt.to(2, AttachmentClassificationType.LeftRear), TuplesKt.to(3, AttachmentClassificationType.LeftQuarterPanel), TuplesKt.to(4, AttachmentClassificationType.LeftSide), TuplesKt.to(5, AttachmentClassificationType.LeftFender), TuplesKt.to(6, AttachmentClassificationType.LeftFront), TuplesKt.to(7, AttachmentClassificationType.Front), TuplesKt.to(8, AttachmentClassificationType.RightFront), TuplesKt.to(9, AttachmentClassificationType.RightFender), TuplesKt.to(10, AttachmentClassificationType.RightSide), TuplesKt.to(11, AttachmentClassificationType.RightQuarterPanel));
                Set setEntrySet = linkedHashMapLinkedMapOf.entrySet();
                Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
                Set<Map.Entry> set = setEntrySet;
                linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(set, 10)), 16));
                for (Map.Entry entry : set) {
                    Intrinsics.checkNotNull(entry);
                    Object key = entry.getKey();
                    Intrinsics.checkNotNullExpressionValue(key, "component1(...)");
                    Object value = entry.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "component2(...)");
                    Pair pair = TuplesKt.to((AttachmentClassificationType) value, (Integer) key);
                    linkedHashMap.put(pair.getFirst(), pair.getSecond());
                }
                if (attachmentClassificationType != null) {
                    num = (Integer) linkedHashMap.get(attachmentClassificationType);
                } else {
                    num = null;
                }
                arrayList = new ArrayList(12);
                for (i3 = 0; i3 < 12; i3++) {
                    attachmentClassificationType2 = (AttachmentClassificationType) linkedHashMapLinkedMapOf.get(Integer.valueOf(i3));
                    if (attachmentClassificationType2 == null && capturedClassifications.contains(attachmentClassificationType2)) {
                        primaryBlue = ColorKt.getPrimaryBlue();
                    } else {
                        primaryBlue = jM6586copywmQWz5c$default;
                    }
                    arrayList.add(Color.m6577boximpl(primaryBlue));
                }
                arrayList2 = arrayList;
                i4 = WhenMappings.$EnumSwitchMapping$0[style.ordinal()];
                if (i4 != 1) {
                    composerStartRestartGroup.startReplaceGroup(1479225915);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "79@3481L630");
                    if (z) {
                        f = 5.0f;
                    } else {
                        f = 6.0f;
                    }
                    float fM9424constructorimpl3 = Dp.m9424constructorimpl(f);
                    if (z) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(24.0f);
                    } else {
                        fM9424constructorimpl = Dp.m9424constructorimpl(32.0f);
                    }
                    modifier5 = modifier4;
                    m10623SegmentedCircleBordervfSGFXk(arrayList2, fM9424constructorimpl3, fM9424constructorimpl, 8.0f, 50.0f, ColorKt.getPrimaryBlue(), Dp.m9424constructorimpl(0.0f), num, ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), jM6586copywmQWz5c$default, modifier5, composerStartRestartGroup, 907766784, ((i5 >> 9) & 112) | 6, 0);
                    composerStartRestartGroup = composerStartRestartGroup;
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    if (i4 == 2) {
                        composerStartRestartGroup.startReplaceGroup(-2030494523);
                        composerStartRestartGroup.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    composerStartRestartGroup.startReplaceGroup(1480058358);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "98@4254L608");
                    if (z) {
                        fM9424constructorimpl2 = Dp.m9424constructorimpl(28.0f);
                    } else {
                        fM9424constructorimpl2 = Dp.m9424constructorimpl(32.0f);
                    }
                    Modifier modifierM2090size3ABfNKs = SizeKt.m2090size3ABfNKs(modifier4, Dp.m9424constructorimpl(36.0f));
                    Alignment center = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2090size3ABfNKs);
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
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2118685150, "C102@4393L156,109@4603L64,108@4567L281:FusionAIClassificationIndicatorView.kt#taq6j");
                    BoxKt.Box(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Color.INSTANCE.m6622getTransparent0d7_KjU(), null, 2, null), composerStartRestartGroup, 6);
                    IconKt.m3744Iconww6aTOc(PainterResources_androidKt.painterResource(R.drawable.fusion_car_top, composerStartRestartGroup, 0), (String) null, SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, fM9424constructorimpl2), Color.m6586copywmQWz5c$default(Color.INSTANCE.m6624getWhite0d7_KjU(), 0.75f, 0.0f, 0.0f, 0.0f, 14, null), composerStartRestartGroup, Painter.$stable | 3120, 0);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endReplaceGroup();
                    modifier5 = modifier4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier5;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAIClassificationIndicatorViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FusionAIClassificationIndicatorViewKt.FusionAIClassificationIndicatorView$lambda$4(attachmentClassificationType, capturedClassifications, z, style, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 24576;
        modifier2 = modifier;
        if ((i5 & 9363) != 9362) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (composerStartRestartGroup.shouldExecute(z2, i5 & 1)) {
            if (i6 != 0) {
                modifier4 = Modifier.INSTANCE;
            } else {
                modifier4 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1955426775, i5, -1, "com.cccis.cccone.app.camera.fusionai.FusionAIClassificationIndicatorView (FusionAIClassificationIndicatorView.kt:49)");
            }
            jM6586copywmQWz5c$default = Color.m6586copywmQWz5c$default(Color.INSTANCE.m6624getWhite0d7_KjU(), 0.75f, 0.0f, 0.0f, 0.0f, 14, null);
            linkedHashMapLinkedMapOf = MapsKt.linkedMapOf(TuplesKt.to(0, AttachmentClassificationType.RightRear), TuplesKt.to(1, AttachmentClassificationType.Rear), TuplesKt.to(2, AttachmentClassificationType.LeftRear), TuplesKt.to(3, AttachmentClassificationType.LeftQuarterPanel), TuplesKt.to(4, AttachmentClassificationType.LeftSide), TuplesKt.to(5, AttachmentClassificationType.LeftFender), TuplesKt.to(6, AttachmentClassificationType.LeftFront), TuplesKt.to(7, AttachmentClassificationType.Front), TuplesKt.to(8, AttachmentClassificationType.RightFront), TuplesKt.to(9, AttachmentClassificationType.RightFender), TuplesKt.to(10, AttachmentClassificationType.RightSide), TuplesKt.to(11, AttachmentClassificationType.RightQuarterPanel));
            Set setEntrySet2 = linkedHashMapLinkedMapOf.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet2, "<get-entries>(...)");
            Set<Map.Entry> set2 = setEntrySet2;
            linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(set2, 10)), 16));
            while (r10.hasNext()) {
                Intrinsics.checkNotNull(entry);
                Object key2 = entry.getKey();
                Intrinsics.checkNotNullExpressionValue(key2, "component1(...)");
                Object value2 = entry.getValue();
                Intrinsics.checkNotNullExpressionValue(value2, "component2(...)");
                Pair pair2 = TuplesKt.to((AttachmentClassificationType) value2, (Integer) key2);
                linkedHashMap.put(pair2.getFirst(), pair2.getSecond());
            }
            if (attachmentClassificationType != null) {
                num = (Integer) linkedHashMap.get(attachmentClassificationType);
            } else {
                num = null;
            }
            arrayList = new ArrayList(12);
            while (i3 < 12) {
                attachmentClassificationType2 = (AttachmentClassificationType) linkedHashMapLinkedMapOf.get(Integer.valueOf(i3));
                if (attachmentClassificationType2 == null) {
                    primaryBlue = jM6586copywmQWz5c$default;
                } else {
                    primaryBlue = jM6586copywmQWz5c$default;
                }
                arrayList.add(Color.m6577boximpl(primaryBlue));
            }
            arrayList2 = arrayList;
            i4 = WhenMappings.$EnumSwitchMapping$0[style.ordinal()];
            if (i4 != 1) {
                composerStartRestartGroup.startReplaceGroup(1479225915);
                ComposerKt.sourceInformation(composerStartRestartGroup, "79@3481L630");
                if (z) {
                    f = 5.0f;
                } else {
                    f = 6.0f;
                }
                float fM9424constructorimpl4 = Dp.m9424constructorimpl(f);
                if (z) {
                    fM9424constructorimpl = Dp.m9424constructorimpl(24.0f);
                } else {
                    fM9424constructorimpl = Dp.m9424constructorimpl(32.0f);
                }
                modifier5 = modifier4;
                m10623SegmentedCircleBordervfSGFXk(arrayList2, fM9424constructorimpl4, fM9424constructorimpl, 8.0f, 50.0f, ColorKt.getPrimaryBlue(), Dp.m9424constructorimpl(0.0f), num, ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), jM6586copywmQWz5c$default, modifier5, composerStartRestartGroup, 907766784, ((i5 >> 9) & 112) | 6, 0);
                composerStartRestartGroup = composerStartRestartGroup;
                composerStartRestartGroup.endReplaceGroup();
            } else {
                if (i4 == 2) {
                    composerStartRestartGroup.startReplaceGroup(-2030494523);
                    composerStartRestartGroup.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                composerStartRestartGroup.startReplaceGroup(1480058358);
                ComposerKt.sourceInformation(composerStartRestartGroup, "98@4254L608");
                if (z) {
                    fM9424constructorimpl2 = Dp.m9424constructorimpl(28.0f);
                } else {
                    fM9424constructorimpl2 = Dp.m9424constructorimpl(32.0f);
                }
                Modifier modifierM2090size3ABfNKs2 = SizeKt.m2090size3ABfNKs(modifier4, Dp.m9424constructorimpl(36.0f));
                Alignment center2 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2090size3ABfNKs2);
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
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2118685150, "C102@4393L156,109@4603L64,108@4567L281:FusionAIClassificationIndicatorView.kt#taq6j");
                BoxKt.Box(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Color.INSTANCE.m6622getTransparent0d7_KjU(), null, 2, null), composerStartRestartGroup, 6);
                IconKt.m3744Iconww6aTOc(PainterResources_androidKt.painterResource(R.drawable.fusion_car_top, composerStartRestartGroup, 0), (String) null, SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, fM9424constructorimpl2), Color.m6586copywmQWz5c$default(Color.INSTANCE.m6624getWhite0d7_KjU(), 0.75f, 0.0f, 0.0f, 0.0f, 14, null), composerStartRestartGroup, Painter.$stable | 3120, 0);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endReplaceGroup();
                modifier5 = modifier4;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier5;
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            modifier3 = modifier2;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAIClassificationIndicatorViewKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FusionAIClassificationIndicatorViewKt.FusionAIClassificationIndicatorView$lambda$4(attachmentClassificationType, capturedClassifications, z, style, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: SegmentedCircleBorder-vfSGFXk, reason: not valid java name */
    private static final void m10623SegmentedCircleBordervfSGFXk(final List<Color> list, final float f, float f2, final float f3, final float f4, final long j, final float f5, final Integer num, final long j2, final long j3, final long j4, Modifier modifier, Composer composer, final int i, final int i2, final int i3) {
        int i4;
        int i5;
        Composer composer2;
        final Modifier modifier2;
        Modifier modifier3;
        int i6;
        float f6 = f2;
        Composer composerStartRestartGroup = composer.startRestartGroup(951763557);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(SegmentedCircleBorder)N(segmentColors,borderWidth:c#ui.unit.Dp,imageSize:c#ui.unit.Dp,gapDegrees,startAngle,segmentBorderColor:c#ui.graphics.Color,segmentBorderThickness:c#ui.unit.Dp,activeSegmentIndex,activeSegmentBackgroundColor:c#ui.graphics.Color,activeSegmentBorderColor:c#ui.graphics.Color,defaultUnclassifiedSegmentColor:c#ui.graphics.Color,modifier)134@5398L33,136@5472L244,136@5437L279,149@5756L253,154@6054L238,160@6298L1350:FusionAIClassificationIndicatorView.kt#taq6j");
        if ((i & 6) == 0) {
            i4 = (composerStartRestartGroup.changedInstance(list) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(f) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i4 |= composerStartRestartGroup.changed(f6) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i4 |= composerStartRestartGroup.changed(f3) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i4 |= composerStartRestartGroup.changed(f4) ? 16384 : 8192;
        }
        if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            i4 |= composerStartRestartGroup.changed(j) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i4 |= composerStartRestartGroup.changed(f5) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i4 |= composerStartRestartGroup.changed(num) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i4 |= composerStartRestartGroup.changed(j2) ? 67108864 : GroupFlagsKt.HasAuxSlotFlag;
        }
        if ((i & 805306368) == 0) {
            i4 |= composerStartRestartGroup.changed(j3) ? GroupFlagsKt.HasMovableContentFlag : 268435456;
        }
        if ((i2 & 6) == 0) {
            i5 = i2 | (composerStartRestartGroup.changed(j4) ? 4 : 2);
        } else {
            i5 = i2;
        }
        int i7 = i3 & 2048;
        if (i7 != 0) {
            i5 |= 48;
        } else if ((i2 & 48) == 0) {
            i5 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        int i8 = i5;
        if (composerStartRestartGroup.shouldExecute(((i4 & 306783379) == 306783378 && (i8 & 19) == 18) ? false : true, i4 & 1)) {
            Modifier.Companion companion = i7 != 0 ? Modifier.INSTANCE : modifier;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(951763557, i4, i8, "com.cccis.cccone.app.camera.fusionai.SegmentedCircleBorder (FusionAIClassificationIndicatorView.kt:133)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -183239866, "CC(remember):FusionAIClassificationIndicatorView.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState = (MutableState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -183237287, "CC(remember):FusionAIClassificationIndicatorView.kt#9igjgp");
            int i9 = 29360128 & i4;
            boolean z = i9 == 8388608;
            FusionAIClassificationIndicatorViewKt$SegmentedCircleBorder$1$1 fusionAIClassificationIndicatorViewKt$SegmentedCircleBorder$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (z || fusionAIClassificationIndicatorViewKt$SegmentedCircleBorder$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                fusionAIClassificationIndicatorViewKt$SegmentedCircleBorder$1$1RememberedValue = new FusionAIClassificationIndicatorViewKt$SegmentedCircleBorder$1$1(num, mutableState, null);
                composerStartRestartGroup.updateRememberedValue(fusionAIClassificationIndicatorViewKt$SegmentedCircleBorder$1$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(num, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) fusionAIClassificationIndicatorViewKt$SegmentedCircleBorder$1$1RememberedValue, composerStartRestartGroup, (i4 >> 21) & 14);
            final State<Color> stateM1325animateColorAsStateeuL9pac = SingleValueAnimationKt.m1325animateColorAsStateeuL9pac(SegmentedCircleBorder_vfSGFXk$lambda$1(mutableState) ? j2 : j4, AnimationSpecKt.tween$default(200, 0, EasingKt.getFastOutSlowInEasing(), 2, null), "active-segment-fill", null, composerStartRestartGroup, 384, 8);
            final State<Color> stateM1325animateColorAsStateeuL9pac2 = SingleValueAnimationKt.m1325animateColorAsStateeuL9pac(SegmentedCircleBorder_vfSGFXk$lambda$1(mutableState) ? j3 : j, AnimationSpecKt.tween$default(200, 0, EasingKt.getFastOutSlowInEasing(), 2, null), "active-segment-border", null, composerStartRestartGroup, 384, 8);
            Modifier modifierAspectRatio$default = AspectRatioKt.aspectRatio$default(companion, 1.0f, false, 2, null);
            Alignment center = Alignment.INSTANCE.getCenter();
            modifier2 = companion;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierAspectRatio$default);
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
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2064528493, "C164@6451L938,164@6409L980,186@7427L64,185@7399L243:FusionAIClassificationIndicatorView.kt#taq6j");
            boolean z2 = true;
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1457424009, "CC(remember):FusionAIClassificationIndicatorView.kt#9igjgp");
            boolean zChangedInstance = (i9 == 8388608) | composerStartRestartGroup.changedInstance(list) | ((i8 & 14) == 4) | composerStartRestartGroup.changed(stateM1325animateColorAsStateeuL9pac) | composerStartRestartGroup.changed(stateM1325animateColorAsStateeuL9pac2) | ((458752 & i4) == 131072) | ((i4 & 112) == 32) | ((i4 & 7168) == 2048) | ((57344 & i4) == 16384);
            if ((i4 & 3670016) != 1048576) {
                z2 = false;
            }
            boolean z3 = zChangedInstance | z2;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (z3 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                modifier3 = modifierFillMaxSize$default;
                i6 = 0;
                Function1 function1 = new Function1() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAIClassificationIndicatorViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FusionAIClassificationIndicatorViewKt.SegmentedCircleBorder_vfSGFXk$lambda$6$0$0(num, list, j, f, f3, f4, f5, j4, stateM1325animateColorAsStateeuL9pac, stateM1325animateColorAsStateeuL9pac2, (DrawScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(function1);
                objRememberedValue2 = function1;
            } else {
                modifier3 = modifierFillMaxSize$default;
                i6 = 0;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CanvasKt.Canvas(modifier3, (Function1) objRememberedValue2, composerStartRestartGroup, 6);
            Painter painterPainterResource = PainterResources_androidKt.painterResource(R.drawable.fusion_car_top, composerStartRestartGroup, i6);
            f6 = f2;
            IconKt.m3744Iconww6aTOc(painterPainterResource, (String) null, SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, f6), Color.m6586copywmQWz5c$default(Color.INSTANCE.m6624getWhite0d7_KjU(), 0.75f, 0.0f, 0.0f, 0.0f, 14, null), composerStartRestartGroup, Painter.$stable | 3120, 0);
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
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            modifier2 = modifier;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final float f7 = f6;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.camera.fusionai.FusionAIClassificationIndicatorViewKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FusionAIClassificationIndicatorViewKt.SegmentedCircleBorder_vfSGFXk$lambda$7(list, f, f7, f3, f4, j, f5, num, j2, j3, j4, modifier2, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SegmentedCircleBorder_vfSGFXk$lambda$1(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SegmentedCircleBorder_vfSGFXk$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SegmentedCircleBorder_vfSGFXk$lambda$6$0$0(Integer num, List list, long j, float f, float f2, float f3, float f4, long j2, State state, State state2, DrawScope drawScope) {
        DrawScope Canvas = drawScope;
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        int i = 0;
        while (i < 12) {
            boolean z = num != null && num.intValue() == i;
            long jM6597unboximpl = ((Color) ((i < 0 || i >= list.size()) ? Color.m6577boximpl(j2) : list.get(i))).m6597unboximpl();
            if (z) {
                jM6597unboximpl = SegmentedCircleBorder_vfSGFXk$lambda$4(state);
            }
            m10624drawRingSegmentlut5qLc(Canvas, i, 12, jM6597unboximpl, Canvas.mo1631toPx0680j_4(f), f2, f3, z ? SegmentedCircleBorder_vfSGFXk$lambda$5(state2) : j, Canvas.mo1631toPx0680j_4(f4));
            i++;
            Canvas = drawScope;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: drawRingSegment-lut5qLc, reason: not valid java name */
    private static final void m10624drawRingSegmentlut5qLc(DrawScope drawScope, int i, int i2, long j, float f, float f2, float f3, long j2, float f4) {
        float fM6393getMinDimensionimpl = Size.m6393getMinDimensionimpl(drawScope.mo7161getSizeNHjbRc()) / 2.0f;
        float fCoerceAtLeast = RangesKt.coerceAtLeast(fM6393getMinDimensionimpl - f, 0.0f);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (drawScope.mo7161getSizeNHjbRc() >> 32)) / 2.0f;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (drawScope.mo7161getSizeNHjbRc() & 4294967295L)) / 2.0f;
        float f5 = 360.0f / i2;
        float f6 = f3 + (i * f5);
        float f7 = i == i2 + (-1) ? (f3 + 360.0f) - f2 : (f5 + f6) - f2;
        float f8 = f7 - f6;
        Rect rect = new Rect(fIntBitsToFloat - fM6393getMinDimensionimpl, fIntBitsToFloat2 - fM6393getMinDimensionimpl, fIntBitsToFloat + fM6393getMinDimensionimpl, fM6393getMinDimensionimpl + fIntBitsToFloat2);
        Rect rect2 = new Rect(fIntBitsToFloat - fCoerceAtLeast, fIntBitsToFloat2 - fCoerceAtLeast, fIntBitsToFloat + fCoerceAtLeast, fIntBitsToFloat2 + fCoerceAtLeast);
        Path Path = AndroidPath_androidKt.Path();
        Path.arcTo(rect, f6, f8, false);
        Path.arcTo(rect2, f7, -f8, false);
        Path.close();
        DrawScope.m7151drawPathLG529CI$default(drawScope, Path, j, 0.0f, null, null, 0, 60, null);
        if (f4 > 0.0f) {
            DrawScope.m7151drawPathLG529CI$default(drawScope, Path, j2, 0.0f, new Stroke(f4, 0.0f, StrokeCap.INSTANCE.m6961getButtKaPHkGw(), 0, null, 26, null), null, 0, 52, null);
        }
    }

    private static final long SegmentedCircleBorder_vfSGFXk$lambda$4(State<Color> state) {
        return state.getValue().m6597unboximpl();
    }

    private static final long SegmentedCircleBorder_vfSGFXk$lambda$5(State<Color> state) {
        return state.getValue().m6597unboximpl();
    }
}
