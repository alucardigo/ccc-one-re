package com.cccis.cccone.views.workFile.common.photoDetail;

import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextMeasurer;
import androidx.compose.ui.text.TextMeasurerHelperKt;
import androidx.compose.ui.text.TextPainterKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.core.view.PointerIconCompat;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.rfmobilex.workfilecommon.photoDetail.PhotoDetailModel;
import com.cccis.cccone.rfmobilex.workfilecommon.photoDetail.PhotoDetailViewModel;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FuelPhotoDetailView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\u001a\u001f\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0002H\u0002¢\u0006\u0002\u0010\u000b\u001a\u001f\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0011H\u0007¢\u0006\u0002\u0010\u0012\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0016\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0013²\u0006\n\u0010\u0014\u001a\u00020\u0015X\u008a\u0084\u0002"}, d2 = {"fuelSegmentTags", "", "", "fuelSegmentLabels", "", "fuelSegmentSpacingPx", "", "fuelEndCapHeightPx", "fuelTagForPosition", "x", "width", "(FI)Ljava/lang/Integer;", "FuelPhotoDetailView", "", "viewModel", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photoDetail/PhotoDetailViewModel;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/cccis/cccone/rfmobilex/workfilecommon/photoDetail/PhotoDetailViewModel;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "androidApp", "model", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photoDetail/PhotoDetailModel;"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class FuelPhotoDetailViewKt {
    private static final float fuelEndCapHeightPx = 28.0f;
    private static final float fuelSegmentSpacingPx = 8.0f;
    private static final List<Integer> fuelSegmentTags = CollectionsKt.listOf((Object[]) new Integer[]{-1, 0, 1, 2, 3, 4});
    private static final List<String> fuelSegmentLabels = CollectionsKt.listOf((Object[]) new String[]{"?", "E", null, null, null, "F"});

    static final Unit FuelPhotoDetailView$lambda$3(PhotoDetailViewModel photoDetailViewModel, Modifier modifier, int i, int i2, Composer composer, int i3) {
        FuelPhotoDetailView(photoDetailViewModel, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer fuelTagForPosition(float f, int i) {
        List<Integer> list = fuelSegmentTags;
        float size = (i - ((list.size() - 1) * 8.0f)) / list.size();
        Iterator<T> it = list.iterator();
        float f2 = 0.0f;
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            float f3 = f2 + size;
            if (f2 <= f && f <= f3) {
                return Integer.valueOf(iIntValue);
            }
            f2 += size + 8.0f;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004d  */
    /* JADX WARN: Code duplicated, block: B:24:0x004f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0058 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x005a  */
    /* JADX WARN: Code duplicated, block: B:29:0x005f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0066  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:40:0x0104  */
    /* JADX WARN: Code duplicated, block: B:43:0x0110  */
    /* JADX WARN: Code duplicated, block: B:44:0x0114  */
    /* JADX WARN: Code duplicated, block: B:49:0x0190  */
    /* JADX WARN: Code duplicated, block: B:52:0x01be  */
    /* JADX WARN: Code duplicated, block: B:54:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:57:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:59:? A[RETURN, SYNTHETIC] */
    public static final void FuelPhotoDetailView(final PhotoDetailViewModel viewModel, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        final Modifier modifier2;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier.Companion companion;
        final State stateCollectAsState;
        final TextMeasurer textMeasurerRememberTextMeasurer;
        final long primaryBlue;
        final long checkmarkGrey;
        boolean zChangedInstance;
        PointerInputEventHandler pointerInputEventHandlerRememberedValue;
        Function0<ComposeUiNode> constructor;
        boolean zChanged;
        Object objRememberedValue;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Composer composerStartRestartGroup = composer.startRestartGroup(865031724);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(FuelPhotoDetailView)N(viewModel,modifier)52@2011L16,53@2051L22,61@2271L754,57@2151L3581:FuelPhotoDetailView.kt#ak5mm4");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2) | i;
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
                if (i4 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(865031724, i3, -1, "com.cccis.cccone.views.workFile.common.photoDetail.FuelPhotoDetailView (FuelPhotoDetailView.kt:51)");
                }
                stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
                textMeasurerRememberTextMeasurer = TextMeasurerHelperKt.rememberTextMeasurer(0, composerStartRestartGroup, 0, 1);
                primaryBlue = ColorKt.getPrimaryBlue();
                checkmarkGrey = ColorKt.getCheckmarkGrey();
                Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), Dp.m9424constructorimpl(37.0f));
                Unit unit = Unit.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1928155330, "CC(remember):FuelPhotoDetailView.kt#9igjgp");
                zChangedInstance = composerStartRestartGroup.changedInstance(viewModel);
                pointerInputEventHandlerRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance || pointerInputEventHandlerRememberedValue == Composer.INSTANCE.getEmpty()) {
                    pointerInputEventHandlerRememberedValue = new PointerInputEventHandler() { // from class: com.cccis.cccone.views.workFile.common.photoDetail.FuelPhotoDetailViewKt$FuelPhotoDetailView$1$1

                        /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.common.photoDetail.FuelPhotoDetailViewKt$FuelPhotoDetailView$1$1$1, reason: invalid class name */
                        /* JADX INFO: compiled from: FuelPhotoDetailView.kt */
                        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
                        @DebugMetadata(c = "com.cccis.cccone.views.workFile.common.photoDetail.FuelPhotoDetailViewKt$FuelPhotoDetailView$1$1$1", f = "FuelPhotoDetailView.kt", i = {0, 1, 1}, l = {64, 70}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "firstDown"}, nl = {65, 71}, s = {"L$0", "L$0", "L$1"}, v = 2)
                        static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
                            final /* synthetic */ PhotoDetailViewModel $viewModel;
                            private /* synthetic */ Object L$0;
                            Object L$1;
                            int label;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            AnonymousClass1(PhotoDetailViewModel photoDetailViewModel, Continuation<? super AnonymousClass1> continuation) {
                                super(2, continuation);
                                this.$viewModel = photoDetailViewModel;
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, continuation);
                                anonymousClass1.L$0 = obj;
                                return anonymousClass1;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
                                return ((AnonymousClass1) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
                            }

                            /* JADX WARN: Code restructure failed: missing block: B:11:0x003c, code lost:
                            
                                if (r12 == r0) goto L23;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:22:0x007b, code lost:
                            
                                if (r12 == r0) goto L23;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:23:0x007d, code lost:
                            
                                return r0;
                             */
                            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x007b -> B:24:0x007e). Please report as a decompilation issue!!! */
                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final java.lang.Object invokeSuspend(java.lang.Object r12) {
                                /*
                                    Method dump skipped, instruction units count: 226
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.workFile.common.photoDetail.FuelPhotoDetailViewKt$FuelPhotoDetailView$1$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
                            }
                        }

                        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
                        public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
                            Object objAwaitEachGesture = ForEachGestureKt.awaitEachGesture(pointerInputScope, new AnonymousClass1(viewModel, null), continuation);
                            return objAwaitEachGesture == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwaitEachGesture : Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(pointerInputEventHandlerRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifierM2076height3ABfNKs, unit, (PointerInputEventHandler) pointerInputEventHandlerRememberedValue);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierPointerInput);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                Modifier modifier3 = companion;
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
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -19060139, "C78@3099L2627,78@3042L2684:FuelPhotoDetailView.kt#ak5mm4");
                Modifier modifierM2076height3ABfNKs2 = SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(37.0f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1384860245, "CC(remember):FuelPhotoDetailView.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(stateCollectAsState) | composerStartRestartGroup.changed(textMeasurerRememberTextMeasurer);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    Function1 function1 = new Function1() { // from class: com.cccis.cccone.views.workFile.common.photoDetail.FuelPhotoDetailViewKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return FuelPhotoDetailViewKt.FuelPhotoDetailView$lambda$2$0$0(primaryBlue, checkmarkGrey, stateCollectAsState, textMeasurerRememberTextMeasurer, (DrawScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(function1);
                    objRememberedValue = function1;
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                CanvasKt.Canvas(modifierM2076height3ABfNKs2, (Function1) objRememberedValue, composerStartRestartGroup, 6);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier2 = modifier3;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.common.photoDetail.FuelPhotoDetailViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FuelPhotoDetailViewKt.FuelPhotoDetailView$lambda$3(viewModel, modifier2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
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
            if (i4 != 0) {
                companion = Modifier.INSTANCE;
            } else {
                companion = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(865031724, i3, -1, "com.cccis.cccone.views.workFile.common.photoDetail.FuelPhotoDetailView (FuelPhotoDetailView.kt:51)");
            }
            stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
            textMeasurerRememberTextMeasurer = TextMeasurerHelperKt.rememberTextMeasurer(0, composerStartRestartGroup, 0, 1);
            primaryBlue = ColorKt.getPrimaryBlue();
            checkmarkGrey = ColorKt.getCheckmarkGrey();
            Modifier modifierM2076height3ABfNKs3 = SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), Dp.m9424constructorimpl(37.0f));
            Unit unit2 = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1928155330, "CC(remember):FuelPhotoDetailView.kt#9igjgp");
            zChangedInstance = composerStartRestartGroup.changedInstance(viewModel);
            pointerInputEventHandlerRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance) {
                pointerInputEventHandlerRememberedValue = new PointerInputEventHandler() { // from class: com.cccis.cccone.views.workFile.common.photoDetail.FuelPhotoDetailViewKt$FuelPhotoDetailView$1$1

                    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.common.photoDetail.FuelPhotoDetailViewKt$FuelPhotoDetailView$1$1$1, reason: invalid class name */
                    /* JADX INFO: compiled from: FuelPhotoDetailView.kt */
                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
                    @DebugMetadata(c = "com.cccis.cccone.views.workFile.common.photoDetail.FuelPhotoDetailViewKt$FuelPhotoDetailView$1$1$1", f = "FuelPhotoDetailView.kt", i = {0, 1, 1}, l = {64, 70}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "firstDown"}, nl = {65, 71}, s = {"L$0", "L$0", "L$1"}, v = 2)
                    static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
                        final /* synthetic */ PhotoDetailViewModel $viewModel;
                        private /* synthetic */ Object L$0;
                        Object L$1;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        AnonymousClass1(PhotoDetailViewModel photoDetailViewModel, Continuation<? super AnonymousClass1> continuation) {
                            super(2, continuation);
                            this.$viewModel = photoDetailViewModel;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, continuation);
                            anonymousClass1.L$0 = obj;
                            return anonymousClass1;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
                            return ((AnonymousClass1) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
                        }

                        /* JADX WARN: Code restructure failed: missing block: B:11:0x003c, code lost:
                        
                            if (r12 == r0) goto L23;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:22:0x007b, code lost:
                        
                            if (r12 == r0) goto L23;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:23:0x007d, code lost:
                        
                            return r0;
                         */
                        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x007b -> B:24:0x007e). Please report as a decompilation issue!!! */
                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
                            /*
                                Method dump skipped, instruction units count: 226
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.workFile.common.photoDetail.FuelPhotoDetailViewKt$FuelPhotoDetailView$1$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
                        }
                    }

                    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
                    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
                        Object objAwaitEachGesture = ForEachGestureKt.awaitEachGesture(pointerInputScope, new AnonymousClass1(viewModel, null), continuation);
                        return objAwaitEachGesture == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwaitEachGesture : Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(pointerInputEventHandlerRememberedValue);
            } else {
                pointerInputEventHandlerRememberedValue = new PointerInputEventHandler() { // from class: com.cccis.cccone.views.workFile.common.photoDetail.FuelPhotoDetailViewKt$FuelPhotoDetailView$1$1

                    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.common.photoDetail.FuelPhotoDetailViewKt$FuelPhotoDetailView$1$1$1, reason: invalid class name */
                    /* JADX INFO: compiled from: FuelPhotoDetailView.kt */
                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
                    @DebugMetadata(c = "com.cccis.cccone.views.workFile.common.photoDetail.FuelPhotoDetailViewKt$FuelPhotoDetailView$1$1$1", f = "FuelPhotoDetailView.kt", i = {0, 1, 1}, l = {64, 70}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "firstDown"}, nl = {65, 71}, s = {"L$0", "L$0", "L$1"}, v = 2)
                    static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
                        final /* synthetic */ PhotoDetailViewModel $viewModel;
                        private /* synthetic */ Object L$0;
                        Object L$1;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        AnonymousClass1(PhotoDetailViewModel photoDetailViewModel, Continuation<? super AnonymousClass1> continuation) {
                            super(2, continuation);
                            this.$viewModel = photoDetailViewModel;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, continuation);
                            anonymousClass1.L$0 = obj;
                            return anonymousClass1;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
                            return ((AnonymousClass1) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
                        }

                        /* JADX WARN: Code restructure failed: missing block: B:11:0x003c, code lost:
                        
                            if (r12 == r0) goto L23;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:22:0x007b, code lost:
                        
                            if (r12 == r0) goto L23;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:23:0x007d, code lost:
                        
                            return r0;
                         */
                        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x007b -> B:24:0x007e). Please report as a decompilation issue!!! */
                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
                            /*
                                Method dump skipped, instruction units count: 226
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.workFile.common.photoDetail.FuelPhotoDetailViewKt$FuelPhotoDetailView$1$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
                        }
                    }

                    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
                    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
                        Object objAwaitEachGesture = ForEachGestureKt.awaitEachGesture(pointerInputScope, new AnonymousClass1(viewModel, null), continuation);
                        return objAwaitEachGesture == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwaitEachGesture : Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(pointerInputEventHandlerRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierPointerInput2 = SuspendingPointerInputFilterKt.pointerInput(modifierM2076height3ABfNKs3, unit2, (PointerInputEventHandler) pointerInputEventHandlerRememberedValue);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierPointerInput2);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            Modifier modifier4 = companion;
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -19060139, "C78@3099L2627,78@3042L2684:FuelPhotoDetailView.kt#ak5mm4");
            Modifier modifierM2076height3ABfNKs4 = SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(37.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1384860245, "CC(remember):FuelPhotoDetailView.kt#9igjgp");
            zChanged = composerStartRestartGroup.changed(stateCollectAsState) | composerStartRestartGroup.changed(textMeasurerRememberTextMeasurer);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged) {
                Function1 function2 = new Function1() { // from class: com.cccis.cccone.views.workFile.common.photoDetail.FuelPhotoDetailViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FuelPhotoDetailViewKt.FuelPhotoDetailView$lambda$2$0$0(primaryBlue, checkmarkGrey, stateCollectAsState, textMeasurerRememberTextMeasurer, (DrawScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(function2);
                objRememberedValue = function2;
            } else {
                Function1 function3 = new Function1() { // from class: com.cccis.cccone.views.workFile.common.photoDetail.FuelPhotoDetailViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FuelPhotoDetailViewKt.FuelPhotoDetailView$lambda$2$0$0(primaryBlue, checkmarkGrey, stateCollectAsState, textMeasurerRememberTextMeasurer, (DrawScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(function3);
                objRememberedValue = function3;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CanvasKt.Canvas(modifierM2076height3ABfNKs4, (Function1) objRememberedValue, composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier4;
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.common.photoDetail.FuelPhotoDetailViewKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FuelPhotoDetailViewKt.FuelPhotoDetailView$lambda$3(viewModel, modifier2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FuelPhotoDetailView$lambda$2$0$0(long j, long j2, State state, TextMeasurer textMeasurer, DrawScope drawScope) {
        float f;
        long size;
        float size2;
        DrawScope Canvas = drawScope;
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        char c = ' ';
        float fIntBitsToFloat = Float.intBitsToFloat((int) (Canvas.mo7161getSizeNHjbRc() >> 32));
        List<Integer> list = fuelSegmentTags;
        int i = 1;
        float size3 = (fIntBitsToFloat - ((list.size() - 1) * 8.0f)) / list.size();
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (Canvas.mo7161getSizeNHjbRc() & 4294967295L));
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            int iIntValue = ((Number) obj).intValue();
            float f2 = i2 * (size3 + 8.0f);
            DrawScope.m7155drawRectnJ9OG0$default(Canvas, (FuelPhotoDetailView$lambda$0(state).getFuel() != -1 ? iIntValue != -1 && FuelPhotoDetailView$lambda$0(state).getFuel() / 25 >= iIntValue : iIntValue == -1) ? j : j2, Offset.m6317constructorimpl((((long) Float.floatToRawIntBits(f2)) << c) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L)), Size.m6385constructorimpl((((long) Float.floatToRawIntBits(size3)) << c) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L)), 0.0f, null, null, 0, 120, null);
            String str = fuelSegmentLabels.get(i2);
            if (str != null) {
                TextLayoutResult textLayoutResultM8820measurewNUYSr0$default = TextMeasurer.m8820measurewNUYSr0$default(textMeasurer, str, new TextStyle(Color.INSTANCE.m6624getWhite0d7_KjU(), TextUnitKt.getSp(17), FontWeight.INSTANCE.getNormal(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null), 0, false, 0, 0L, null, null, null, false, PointerIconCompat.TYPE_GRAB, null);
                if (i2 == i) {
                    f = f2 + (0.25f * size3);
                    size = textLayoutResultM8820measurewNUYSr0$default.getSize();
                } else {
                    if (i2 == 5) {
                        f = f2 + (0.75f * size3);
                        size = textLayoutResultM8820measurewNUYSr0$default.getSize();
                    } else {
                        size2 = f2 + ((size3 - ((int) (textLayoutResultM8820measurewNUYSr0$default.getSize() >> c))) / 2.0f);
                    }
                    TextPainterKt.m8832drawTextd8rzKo(drawScope, textLayoutResultM8820measurewNUYSr0$default, (250 & 2) != 0 ? Color.INSTANCE.m6623getUnspecified0d7_KjU() : 0L, (250 & 4) != 0 ? Offset.INSTANCE.m6341getZeroF1C5BW0() : Offset.m6317constructorimpl((((long) Float.floatToRawIntBits((fIntBitsToFloat2 - ((int) (textLayoutResultM8820measurewNUYSr0$default.getSize() & 4294967295L))) / 2.0f)) & 4294967295L) | (((long) Float.floatToRawIntBits(size2)) << c)), (250 & 8) != 0 ? Float.NaN : 0.0f, (250 & 16) != 0 ? null : null, (250 & 32) != 0 ? null : null, (250 & 64) == 0 ? null : null, (250 & 128) != 0 ? DrawScope.INSTANCE.m7163getDefaultBlendMode0nO6VwU() : 0);
                }
                size2 = f - (((int) (size >> c)) / 2.0f);
                TextPainterKt.m8832drawTextd8rzKo(drawScope, textLayoutResultM8820measurewNUYSr0$default, (250 & 2) != 0 ? Color.INSTANCE.m6623getUnspecified0d7_KjU() : 0L, (250 & 4) != 0 ? Offset.INSTANCE.m6341getZeroF1C5BW0() : Offset.m6317constructorimpl((((long) Float.floatToRawIntBits((fIntBitsToFloat2 - ((int) (textLayoutResultM8820measurewNUYSr0$default.getSize() & 4294967295L))) / 2.0f)) & 4294967295L) | (((long) Float.floatToRawIntBits(size2)) << c)), (250 & 8) != 0 ? Float.NaN : 0.0f, (250 & 16) != 0 ? null : null, (250 & 32) != 0 ? null : null, (250 & 64) == 0 ? null : null, (250 & 128) != 0 ? DrawScope.INSTANCE.m7163getDefaultBlendMode0nO6VwU() : 0);
            }
            if (i2 == i || i2 == 5) {
                float f3 = f2 + (size3 / 2.0f);
                DrawScope.m7147drawLineNGM6Ib0$default(drawScope, Color.INSTANCE.m6624getWhite0d7_KjU(), Offset.m6317constructorimpl((((long) Float.floatToRawIntBits(f3)) << c) | (((long) Float.floatToRawIntBits((fIntBitsToFloat2 - fuelEndCapHeightPx) / 2.0f)) & 4294967295L)), Offset.m6317constructorimpl((((long) Float.floatToRawIntBits((fIntBitsToFloat2 + fuelEndCapHeightPx) / 2.0f)) & 4294967295L) | (((long) Float.floatToRawIntBits(f3)) << c)), 3.0f, 0, null, 0.0f, null, 0, 496, null);
            }
            Canvas = drawScope;
            i = i;
            i2 = i3;
            c = c;
        }
        char c2 = c;
        float f4 = size3 + 8.0f;
        float f5 = size3 / 2.0f;
        float f6 = f4 + f5;
        DrawScope.m7155drawRectnJ9OG0$default(drawScope, Color.INSTANCE.m6624getWhite0d7_KjU(), Offset.m6317constructorimpl((((long) Float.floatToRawIntBits(f6)) << c2) | (((long) Float.floatToRawIntBits((fIntBitsToFloat2 - 5.0f) / 2.0f)) & 4294967295L)), Size.m6385constructorimpl((((long) Float.floatToRawIntBits(5.0f)) & 4294967295L) | (((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (drawScope.mo7161getSizeNHjbRc() >> c2)) - f6) - f5)) << c2)), 0.0f, null, null, 0, 120, null);
        return Unit.INSTANCE;
    }

    private static final PhotoDetailModel FuelPhotoDetailView$lambda$0(State<PhotoDetailModel> state) {
        return state.getValue();
    }
}
