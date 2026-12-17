package com.cccis.cccone.app.ui.compose;

import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.ZIndexModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import com.cccis.cccone.app.ui.compose.component.dragDrop.DragDropState;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Column+Draggable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\u001a^\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b21\u0010\t\u001a-\u0012\u0004\u0012\u00020\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00010\n¢\u0006\u0002\b\u0010¢\u0006\u0002\b\u0011H\u0007¢\u0006\u0002\u0010\u0012¨\u0006\u0013²\u0006\n\u0010\u0014\u001a\u00020\u0015X\u008a\u0084\u0002²\u0006\n\u0010\u0016\u001a\u00020\u0015X\u008a\u0084\u0002"}, d2 = {"DraggableItem", "", "Landroidx/compose/foundation/lazy/LazyItemScope;", "dragDropState", "Lcom/cccis/cccone/app/ui/compose/component/dragDrop/DragDropState;", FirebaseAnalytics.Param.INDEX, "", "modifier", "Landroidx/compose/ui/Modifier;", "content", "Lkotlin/Function2;", "Landroidx/compose/foundation/layout/ColumnScope;", "", "Lkotlin/ParameterName;", "name", "isDragging", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/foundation/lazy/LazyItemScope;Lcom/cccis/cccone/app/ui/compose/component/dragDrop/DragDropState;ILandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;II)V", "androidApp", "current", "", "previous"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class Column_DraggableKt {
    static final Unit DraggableItem$lambda$4(LazyItemScope lazyItemScope, DragDropState dragDropState, int i, Modifier modifier, Function4 function4, int i2, int i3, Composer composer, int i4) {
        DraggableItem(lazyItemScope, dragDropState, i, modifier, function4, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0078  */
    /* JADX WARN: Code duplicated, block: B:39:0x007e  */
    /* JADX WARN: Code duplicated, block: B:40:0x0081  */
    /* JADX WARN: Code duplicated, block: B:44:0x008d  */
    /* JADX WARN: Code duplicated, block: B:45:0x0090  */
    /* JADX WARN: Code duplicated, block: B:48:0x0099 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x009b  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:68:0x0116  */
    /* JADX WARN: Code duplicated, block: B:71:0x012d  */
    /* JADX WARN: Code duplicated, block: B:72:0x012f  */
    /* JADX WARN: Code duplicated, block: B:75:0x018c  */
    /* JADX WARN: Code duplicated, block: B:78:0x0198  */
    /* JADX WARN: Code duplicated, block: B:79:0x019c  */
    /* JADX WARN: Code duplicated, block: B:82:0x0211  */
    /* JADX WARN: Code duplicated, block: B:84:0x0216  */
    /* JADX WARN: Code duplicated, block: B:87:0x0221  */
    /* JADX WARN: Code duplicated, block: B:89:? A[RETURN, SYNTHETIC] */
    public static final void DraggableItem(final LazyItemScope lazyItemScope, final DragDropState dragDropState, final int i, Modifier modifier, final Function4<? super ColumnScope, ? super Boolean, ? super Composer, ? super Integer, Unit> content, Composer composer, final int i2, final int i3) {
        int i4;
        Modifier modifier2;
        boolean z;
        Composer composer2;
        final Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier.Companion companion;
        final State<Float> stateAnimateFloatAsState;
        final State<Float> stateAnimateFloatAsState2;
        Integer currentIndexOfDraggedItem;
        final boolean z2;
        float f;
        boolean zChanged;
        Object objRememberedValue;
        int i5;
        Function0<ComposeUiNode> constructor;
        int i6;
        Intrinsics.checkNotNullParameter(lazyItemScope, "<this>");
        Intrinsics.checkNotNullParameter(dragDropState, "dragDropState");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(-534210168);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(DraggableItem)N(dragDropState,index,modifier,content)24@955L65,25@1048L71,31@1297L76,28@1195L341:Column+Draggable.kt#yc0xj2");
        if ((i2 & 6) == 0) {
            i4 = (composerStartRestartGroup.changed(lazyItemScope) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(dragDropState) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= composerStartRestartGroup.changed(i) ? 256 : 128;
        }
        int i7 = i3 & 4;
        if (i7 == 0) {
            if ((i2 & 3072) == 0) {
                modifier2 = modifier;
                i4 |= composerStartRestartGroup.changed(modifier2) ? 2048 : 1024;
            }
            if ((i2 & 24576) == 0) {
                if (composerStartRestartGroup.changedInstance(content)) {
                    i6 = 16384;
                } else {
                    i6 = 8192;
                }
                i4 |= i6;
            }
            if ((i4 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i4 & 1)) {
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
                    ComposerKt.traceEventStart(-534210168, i4, -1, "com.cccis.cccone.app.ui.compose.DraggableItem (Column+Draggable.kt:23)");
                }
                stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(dragDropState.getDraggingItemOffset$androidApp(), null, 0.0f, "", null, composerStartRestartGroup, 3072, 22);
                stateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState(dragDropState.getPreviousItemOffset$androidApp().getValue().floatValue(), null, 0.0f, "", null, composerStartRestartGroup, 3072, 22);
                composer2 = composerStartRestartGroup;
                currentIndexOfDraggedItem = dragDropState.getCurrentIndexOfDraggedItem();
                if (currentIndexOfDraggedItem == null && i == currentIndexOfDraggedItem.intValue()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                Modifier modifierZIndex = ZIndexModifierKt.zIndex(companion, f);
                ComposerKt.sourceInformationMarkerStart(composer2, 2020121972, "CC(remember):Column+Draggable.kt#9igjgp");
                zChanged = composer2.changed(z2) | composer2.changed(stateAnimateFloatAsState) | composer2.changed(stateAnimateFloatAsState2);
                objRememberedValue = composer2.rememberedValue();
                if (!zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.Column_DraggableKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Column_DraggableKt.DraggableItem$lambda$2$0(z2, stateAnimateFloatAsState, stateAnimateFloatAsState2, (GraphicsLayerScope) obj);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Modifier modifierGraphicsLayer = GraphicsLayerModifierKt.graphicsLayer(modifierZIndex, (Function1) objRememberedValue);
                Easing linearOutSlowInEasing = EasingKt.getLinearOutSlowInEasing();
                if (z2) {
                    i5 = 0;
                } else {
                    i5 = 600;
                }
                TweenSpec tweenSpecTween$default = AnimationSpecKt.tween$default(i5, 0, linearOutSlowInEasing, 2, null);
                Modifier modifier4 = companion;
                int i8 = i4;
                Modifier modifierAnimateItem$default = LazyItemScope.animateItem$default(lazyItemScope, modifierGraphicsLayer, null, tweenSpecTween$default, null, 5, null);
                ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierAnimateItem$default);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, -407933826, "C36@1511L19:Column+Draggable.kt#yc0xj2");
                content.invoke(columnScopeInstance, Boolean.valueOf(z2), composer2, Integer.valueOf(6 | ((i8 >> 6) & 896)));
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier4;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.Column_DraggableKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return Column_DraggableKt.DraggableItem$lambda$4(lazyItemScope, dragDropState, i, modifier3, content, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 3072;
        modifier2 = modifier;
        if ((i2 & 24576) == 0) {
            if (composerStartRestartGroup.changedInstance(content)) {
                i6 = 16384;
            } else {
                i6 = 8192;
            }
            i4 |= i6;
        }
        if ((i4 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i4 & 1)) {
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
                ComposerKt.traceEventStart(-534210168, i4, -1, "com.cccis.cccone.app.ui.compose.DraggableItem (Column+Draggable.kt:23)");
            }
            stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(dragDropState.getDraggingItemOffset$androidApp(), null, 0.0f, "", null, composerStartRestartGroup, 3072, 22);
            stateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState(dragDropState.getPreviousItemOffset$androidApp().getValue().floatValue(), null, 0.0f, "", null, composerStartRestartGroup, 3072, 22);
            composer2 = composerStartRestartGroup;
            currentIndexOfDraggedItem = dragDropState.getCurrentIndexOfDraggedItem();
            if (currentIndexOfDraggedItem == null) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            Modifier modifierZIndex2 = ZIndexModifierKt.zIndex(companion, f);
            ComposerKt.sourceInformationMarkerStart(composer2, 2020121972, "CC(remember):Column+Draggable.kt#9igjgp");
            zChanged = composer2.changed(z2) | composer2.changed(stateAnimateFloatAsState) | composer2.changed(stateAnimateFloatAsState2);
            objRememberedValue = composer2.rememberedValue();
            if (!zChanged) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.Column_DraggableKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Column_DraggableKt.DraggableItem$lambda$2$0(z2, stateAnimateFloatAsState, stateAnimateFloatAsState2, (GraphicsLayerScope) obj);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.Column_DraggableKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Column_DraggableKt.DraggableItem$lambda$2$0(z2, stateAnimateFloatAsState, stateAnimateFloatAsState2, (GraphicsLayerScope) obj);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Modifier modifierGraphicsLayer2 = GraphicsLayerModifierKt.graphicsLayer(modifierZIndex2, (Function1) objRememberedValue);
            Easing linearOutSlowInEasing2 = EasingKt.getLinearOutSlowInEasing();
            if (z2) {
                i5 = 0;
            } else {
                i5 = 600;
            }
            TweenSpec tweenSpecTween$default2 = AnimationSpecKt.tween$default(i5, 0, linearOutSlowInEasing2, 2, null);
            Modifier modifier5 = companion;
            int i9 = i4;
            Modifier modifierAnimateItem$default2 = LazyItemScope.animateItem$default(lazyItemScope, modifierGraphicsLayer2, null, tweenSpecTween$default2, null, 5, null);
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierAnimateItem$default2);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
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
            Composer composerM5689constructorimpl2 = Updater.m5689constructorimpl(composer2);
            Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -407933826, "C36@1511L19:Column+Draggable.kt#yc0xj2");
            content.invoke(columnScopeInstance2, Boolean.valueOf(z2), composer2, Integer.valueOf(6 | ((i9 >> 6) & 896)));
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.Column_DraggableKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Column_DraggableKt.DraggableItem$lambda$4(lazyItemScope, dragDropState, i, modifier3, content, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DraggableItem$lambda$2$0(boolean z, State state, State state2, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setTranslationY(z ? DraggableItem$lambda$0(state) : DraggableItem$lambda$1(state2));
        return Unit.INSTANCE;
    }

    private static final float DraggableItem$lambda$0(State<Float> state) {
        return state.getValue().floatValue();
    }

    private static final float DraggableItem$lambda$1(State<Float> state) {
        return state.getValue().floatValue();
    }
}
