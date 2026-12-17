package com.cccis.cccone.views.workFile.common.photoViewer;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.rfmobilex.workfilecommon.photoDetail.PhotoDetailModel;
import com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.SharedWorkfilePhotoViewerModel;
import com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.WorkfilePhotoModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfilePhotoViewerToolbar.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aI\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\n\u001a.\u0010\u000b\u001a\u00020\u00012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\u0011\u0010\r\u001a\r\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\u000eH\u0003¢\u0006\u0002\u0010\u000f¨\u0006\u0010"}, d2 = {"WorkfilePhotoViewerToolbar", "", "model", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photoViewer/SharedWorkfilePhotoViewerModel;", "modifier", "Landroidx/compose/ui/Modifier;", "onSharePressed", "Lkotlin/Function0;", "onRetakePressed", "onDeletePressed", "(Lcom/cccis/cccone/rfmobilex/workfilecommon/photoViewer/SharedWorkfilePhotoViewerModel;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "CircularToolbarButton", "onClick", "content", "Landroidx/compose/runtime/Composable;", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class WorkfilePhotoViewerToolbarKt {
    static final Unit CircularToolbarButton$lambda$1(Function0 function0, Function2 function2, int i, Composer composer, int i2) {
        CircularToolbarButton(function0, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit WorkfilePhotoViewerToolbar$lambda$1(SharedWorkfilePhotoViewerModel sharedWorkfilePhotoViewerModel, Modifier modifier, Function0 function0, Function0 function1, Function0 function2, int i, int i2, Composer composer, int i3) {
        WorkfilePhotoViewerToolbar(sharedWorkfilePhotoViewerModel, modifier, function0, function1, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0062  */
    /* JADX WARN: Code duplicated, block: B:26:0x0065  */
    /* JADX WARN: Code duplicated, block: B:30:0x006c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0072  */
    /* JADX WARN: Code duplicated, block: B:33:0x0075  */
    /* JADX WARN: Code duplicated, block: B:37:0x007c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0082  */
    /* JADX WARN: Code duplicated, block: B:40:0x0085  */
    /* JADX WARN: Code duplicated, block: B:44:0x008f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0091  */
    /* JADX WARN: Code duplicated, block: B:48:0x009a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x009c  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:65:0x0102  */
    /* JADX WARN: Code duplicated, block: B:67:? A[RETURN, SYNTHETIC] */
    public static final void WorkfilePhotoViewerToolbar(final SharedWorkfilePhotoViewerModel model, Modifier modifier, final Function0<Unit> onSharePressed, final Function0<Unit> onRetakePressed, final Function0<Unit> onDeletePressed, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        boolean z;
        Composer composer2;
        final Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier.Companion companion;
        PhotoDetailModel currentPhotoDetail;
        final WorkfilePhotoModel photo;
        int i4;
        int i5;
        int i6;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(onSharePressed, "onSharePressed");
        Intrinsics.checkNotNullParameter(onRetakePressed, "onRetakePressed");
        Intrinsics.checkNotNullParameter(onDeletePressed, "onDeletePressed");
        Composer composerStartRestartGroup = composer.startRestartGroup(-222691857);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(WorkfilePhotoViewerToolbar)N(model,modifier,onSharePressed,onRetakePressed,onDeletePressed)39@1532L1363,35@1415L1480:WorkfilePhotoViewerToolbar.kt#1zedq3");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(model) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i7 = i2 & 2;
        if (i7 == 0) {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                if (composerStartRestartGroup.changedInstance(onSharePressed)) {
                    i6 = 256;
                } else {
                    i6 = 128;
                }
                i3 |= i6;
            }
            if ((i & 3072) == 0) {
                if (composerStartRestartGroup.changedInstance(onRetakePressed)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            if ((i & 24576) == 0) {
                if (composerStartRestartGroup.changedInstance(onDeletePressed)) {
                    i4 = 16384;
                } else {
                    i4 = 8192;
                }
                i3 |= i4;
            }
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                modifier3 = modifier2;
            } else {
                if (i7 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-222691857, i3, -1, "com.cccis.cccone.views.workFile.common.photoViewer.WorkfilePhotoViewerToolbar (WorkfilePhotoViewerToolbar.kt:32)");
                }
                currentPhotoDetail = model.getCurrentPhotoDetail();
                if (currentPhotoDetail != null) {
                    photo = currentPhotoDetail.getPhoto();
                } else {
                    photo = null;
                }
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null);
                long primaryBg = ColorKt.getPrimaryBg();
                float fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(482663754, true, new Function2() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfilePhotoViewerToolbarKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return WorkfilePhotoViewerToolbarKt.WorkfilePhotoViewerToolbar$lambda$0(photo, onSharePressed, onRetakePressed, onDeletePressed, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54);
                Modifier modifier4 = companion;
                composer2 = composerStartRestartGroup;
                SurfaceKt.m4154SurfaceT9BRK9s(modifierFillMaxWidth$default, null, primaryBg, 0L, 0.0f, fM9424constructorimpl, null, composableLambdaRememberComposableLambda, composer2, 12779904, 90);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier4;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfilePhotoViewerToolbarKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return WorkfilePhotoViewerToolbarKt.WorkfilePhotoViewerToolbar$lambda$1(model, modifier3, onSharePressed, onRetakePressed, onDeletePressed, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        modifier2 = modifier;
        if ((i & 384) == 0) {
            if (composerStartRestartGroup.changedInstance(onSharePressed)) {
                i6 = 256;
            } else {
                i6 = 128;
            }
            i3 |= i6;
        }
        if ((i & 3072) == 0) {
            if (composerStartRestartGroup.changedInstance(onRetakePressed)) {
                i5 = 2048;
            } else {
                i5 = 1024;
            }
            i3 |= i5;
        }
        if ((i & 24576) == 0) {
            if (composerStartRestartGroup.changedInstance(onDeletePressed)) {
                i4 = 16384;
            } else {
                i4 = 8192;
            }
            i3 |= i4;
        }
        if ((i3 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            if (i7 != 0) {
                companion = Modifier.INSTANCE;
            } else {
                companion = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-222691857, i3, -1, "com.cccis.cccone.views.workFile.common.photoViewer.WorkfilePhotoViewerToolbar (WorkfilePhotoViewerToolbar.kt:32)");
            }
            currentPhotoDetail = model.getCurrentPhotoDetail();
            if (currentPhotoDetail != null) {
                photo = currentPhotoDetail.getPhoto();
            } else {
                photo = null;
            }
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null);
            long primaryBg2 = ColorKt.getPrimaryBg();
            float fM9424constructorimpl2 = Dp.m9424constructorimpl(0.0f);
            ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(482663754, true, new Function2() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfilePhotoViewerToolbarKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WorkfilePhotoViewerToolbarKt.WorkfilePhotoViewerToolbar$lambda$0(photo, onSharePressed, onRetakePressed, onDeletePressed, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54);
            Modifier modifier5 = companion;
            composer2 = composerStartRestartGroup;
            SurfaceKt.m4154SurfaceT9BRK9s(modifierFillMaxWidth$default2, null, primaryBg2, 0L, 0.0f, fM9424constructorimpl2, null, composableLambdaRememberComposableLambda2, composer2, 12779904, 90);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier5;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfilePhotoViewerToolbarKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WorkfilePhotoViewerToolbarKt.WorkfilePhotoViewerToolbar$lambda$1(model, modifier3, onSharePressed, onRetakePressed, onDeletePressed, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit WorkfilePhotoViewerToolbar$lambda$0(WorkfilePhotoModel workfilePhotoModel, Function0 function0, Function0 function1, Function0 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C40@1542L1347:WorkfilePhotoViewerToolbar.kt#1zedq3");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(482663754, i, -1, "com.cccis.cccone.views.workFile.common.photoViewer.WorkfilePhotoViewerToolbar.<anonymous> (WorkfilePhotoViewerToolbar.kt:40)");
            }
            Modifier modifierM2045paddingVpY3zN4 = PaddingKt.m2045paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(24.0f), Dp.m9424constructorimpl(5.0f));
            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, Alignment.INSTANCE.getTop(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM2045paddingVpY3zN4);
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
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 480119229, "C:WorkfilePhotoViewerToolbar.kt#1zedq3");
            if (workfilePhotoModel != null && workfilePhotoModel.isShareItemVisible()) {
                composer.startReplaceGroup(480140463);
                ComposerKt.sourceInformation(composer, "47@1823L301");
                CircularToolbarButton(function0, ComposableSingletons$WorkfilePhotoViewerToolbarKt.INSTANCE.m11464getLambda$2130074423$androidApp(), composer, 48);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(480468536);
                ComposerKt.sourceInformation(composer, "55@2162L36");
                BoxKt.Box(SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(36.0f)), composer, 6);
                composer.endReplaceGroup();
            }
            if (workfilePhotoModel != null && workfilePhotoModel.isRetakeVisible()) {
                composer.startReplaceGroup(480596752);
                ComposerKt.sourceInformation(composer, "59@2287L172");
                CircularToolbarButton(function1, ComposableSingletons$WorkfilePhotoViewerToolbarKt.INSTANCE.m11465getLambda$895826382$androidApp(), composer, 48);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(480800856);
                ComposerKt.sourceInformation(composer, "63@2497L36");
                BoxKt.Box(SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(36.0f)), composer, 6);
                composer.endReplaceGroup();
            }
            if (workfilePhotoModel != null && workfilePhotoModel.isDeleteVisible()) {
                composer.startReplaceGroup(480928979);
                ComposerKt.sourceInformation(composer, "67@2622L169");
                CircularToolbarButton(function2, ComposableSingletons$WorkfilePhotoViewerToolbarKt.INSTANCE.getLambda$1396829585$androidApp(), composer, 48);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(481130200);
                ComposerKt.sourceInformation(composer, "71@2829L36");
                BoxKt.Box(SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(36.0f)), composer, 6);
                composer.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final void CircularToolbarButton(final Function0<Unit> function0, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1489765274);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(CircularToolbarButton)N(onClick,content)86@3120L146,82@3016L250:WorkfilePhotoViewerToolbar.kt#1zedq3");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1489765274, i2, -1, "com.cccis.cccone.views.workFile.common.photoViewer.CircularToolbarButton (WorkfilePhotoViewerToolbar.kt:81)");
            }
            SurfaceKt.m4154SurfaceT9BRK9s(null, RoundedCornerShapeKt.getCircleShape(), Color.INSTANCE.m6624getWhite0d7_KjU(), 0L, 0.0f, Dp.m9424constructorimpl(0.0f), null, ComposableLambdaKt.rememberComposableLambda(760127583, true, new Function2() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfilePhotoViewerToolbarKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WorkfilePhotoViewerToolbarKt.CircularToolbarButton$lambda$0(function0, function2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 12779904, 89);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfilePhotoViewerToolbarKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WorkfilePhotoViewerToolbarKt.CircularToolbarButton$lambda$1(function0, function2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit CircularToolbarButton$lambda$0(Function0 function0, final Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C90@3227L33,87@3130L130:WorkfilePhotoViewerToolbar.kt#1zedq3");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(760127583, i, -1, "com.cccis.cccone.views.workFile.common.photoViewer.CircularToolbarButton.<anonymous> (WorkfilePhotoViewerToolbar.kt:87)");
            }
            IconButtonKt.IconButton(function0, SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(36.0f)), false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-737388035, true, new Function2() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfilePhotoViewerToolbarKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WorkfilePhotoViewerToolbarKt.CircularToolbarButton$lambda$0$0(function2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 1572912, 60);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CircularToolbarButton$lambda$0$0(Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C91@3241L9:WorkfilePhotoViewerToolbar.kt#1zedq3");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-737388035, i, -1, "com.cccis.cccone.views.workFile.common.photoViewer.CircularToolbarButton.<anonymous>.<anonymous> (WorkfilePhotoViewerToolbar.kt:91)");
            }
            function2.invoke(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
