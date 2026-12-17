package com.cccis.cccone.app.ui.compose.component.dragDrop;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.unit.Dp;
import com.cccis.cccone.app.ui.componentModel.Keyable;
import com.cccis.cccone.app.ui.compose.Column_DraggableKt;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CCCReorderableListView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\u001ar\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00052\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u000721\u0010\t\u001a-\u0012\u0004\u0012\u00020\n\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\u000e¢\u0006\u0002\b\u000fH\u0007¢\u0006\u0002\u0010\u0010¨\u0006\u0011²\u0006\n\u0010\u0012\u001a\u00020\u0013X\u008a\u0084\u0002²\u0006\n\u0010\u0014\u001a\u00020\u0013X\u008a\u0084\u0002²\u0006\n\u0010\u0015\u001a\u00020\u0016X\u008a\u0084\u0002"}, d2 = {"CCCReorderableListView", "", "T", "Lcom/cccis/cccone/app/ui/componentModel/Keyable;", FirebaseAnalytics.Param.ITEMS, "", "onSwap", "Lkotlin/Function2;", "", "itemContent", "Landroidx/compose/foundation/lazy/LazyItemScope;", "Lkotlin/ParameterName;", "name", "item", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(Ljava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;I)V", "androidApp", "animateItemAlpha", "", "animateItemScale", "animateItemElevation", "Landroidx/compose/ui/unit/Dp;"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class CCCReorderableListViewKt {
    static final Unit CCCReorderableListView$lambda$3(List list, Function2 function2, Function4 function4, int i, Composer composer, int i2) {
        CCCReorderableListView(list, function2, function4, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final <T extends Keyable> void CCCReorderableListView(final List<? extends T> items, final Function2<? super Integer, ? super Integer, Unit> onSwap, final Function4<? super LazyItemScope, ? super T, ? super Composer, ? super Integer, Unit> itemContent, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(onSwap, "onSwap");
        Intrinsics.checkNotNullParameter(itemContent, "itemContent");
        Composer composerStartRestartGroup = composer.startRestartGroup(1432315723);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(CCCReorderableListView)N(items,onSwap,itemContent)30@1325L23,31@1406L64,31@1373L97,37@1557L601,57@2296L949,35@1476L1769:CCCReorderableListView.kt#7qgsow");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(items) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onSwap) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(itemContent) ? 256 : 128;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1432315723, i2, -1, "com.cccis.cccone.app.ui.compose.component.dragDrop.CCCReorderableListView (CCCReorderableListView.kt:29)");
            }
            LazyListState lazyListStateRememberLazyListState = LazyListStateKt.rememberLazyListState(0, 0, composerStartRestartGroup, 0, 3);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2065883435, "CC(remember):CCCReorderableListView.kt#9igjgp");
            boolean z = (i2 & 112) == 32;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.dragDrop.CCCReorderableListViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CCCReorderableListViewKt.CCCReorderableListView$lambda$0$0(onSwap, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final DragDropState dragDropStateRememberDragDropState = RememberDragDropStateKt.rememberDragDropState(lazyListStateRememberLazyListState, (Function2) objRememberedValue, composerStartRestartGroup, 0);
            Modifier.Companion companion = Modifier.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2065888804, "CC(remember):CCCReorderableListView.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(dragDropStateRememberDragDropState);
            CCCReorderableListViewKt$CCCReorderableListView$1$1 cCCReorderableListViewKt$CCCReorderableListView$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || cCCReorderableListViewKt$CCCReorderableListView$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                cCCReorderableListViewKt$CCCReorderableListView$1$1RememberedValue = new CCCReorderableListViewKt$CCCReorderableListView$1$1(dragDropStateRememberDragDropState);
                composerStartRestartGroup.updateRememberedValue(cCCReorderableListViewKt$CCCReorderableListView$1$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(companion, dragDropStateRememberDragDropState, (PointerInputEventHandler) cCCReorderableListViewKt$CCCReorderableListView$1$1RememberedValue);
            PaddingValues paddingValuesM2037PaddingValues0680j_4 = PaddingKt.m2037PaddingValues0680j_4(Dp.m9424constructorimpl(8.0f));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_4 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2065912800, "CC(remember):CCCReorderableListView.kt#9igjgp");
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(items) | composerStartRestartGroup.changedInstance(dragDropStateRememberDragDropState) | ((i2 & 896) == 256);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.dragDrop.CCCReorderableListViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CCCReorderableListViewKt.CCCReorderableListView$lambda$2$0(items, dragDropStateRememberDragDropState, itemContent, (LazyListScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            LazyDslKt.LazyColumn(modifierPointerInput, lazyListStateRememberLazyListState, paddingValuesM2037PaddingValues0680j_4, false, horizontalOrVerticalM1914spacedBy0680j_4, null, null, false, null, (Function1) objRememberedValue2, composerStartRestartGroup, 24960, 488);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.dragDrop.CCCReorderableListViewKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CCCReorderableListViewKt.CCCReorderableListView$lambda$3(items, onSwap, itemContent, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CCCReorderableListView$lambda$0$0(Function2 function2, int i, int i2) {
        function2.invoke(Integer.valueOf(i), Integer.valueOf(i2));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CCCReorderableListView$lambda$2$0(final List list, final DragDropState dragDropState, final Function4 function4, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        final Function2 function2 = new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.dragDrop.CCCReorderableListViewKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return CCCReorderableListViewKt.CCCReorderableListView$lambda$2$0$0(((Integer) obj).intValue(), (Keyable) obj2);
            }
        };
        LazyColumn.items(list.size(), new Function1<Integer, Object>() { // from class: com.cccis.cccone.app.ui.compose.component.dragDrop.CCCReorderableListViewKt$CCCReorderableListView$lambda$2$0$$inlined$itemsIndexed$default$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return function2.invoke(Integer.valueOf(i), list.get(i));
            }
        }, new Function1<Integer, Object>() { // from class: com.cccis.cccone.app.ui.compose.component.dragDrop.CCCReorderableListViewKt$CCCReorderableListView$lambda$2$0$$inlined$itemsIndexed$default$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                list.get(i);
                return null;
            }
        }, ComposableLambdaKt.composableLambdaInstance(2039820996, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.cccis.cccone.app.ui.compose.component.dragDrop.CCCReorderableListViewKt$CCCReorderableListView$lambda$2$0$$inlined$itemsIndexed$default$3
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                int i3;
                ComposerKt.sourceInformation(composer, "CN(it)214@10668L26:LazyDsl.kt#428nma");
                if ((i2 & 6) == 0) {
                    i3 = (composer.changed(lazyItemScope) ? 4 : 2) | i2;
                } else {
                    i3 = i2;
                }
                if ((i2 & 48) == 0) {
                    i3 |= composer.changed(i) ? 32 : 16;
                }
                if (!composer.shouldExecute((i3 & 147) != 146, i3 & 1)) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(2039820996, i3, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:214)");
                }
                Keyable keyable = (Keyable) list.get(i);
                composer.startReplaceGroup(2533150);
                ComposerKt.sourceInformation(composer, "CN(index,item)*64@2520L709,61@2414L815:CCCReorderableListView.kt#7qgsow");
                Column_DraggableKt.DraggableItem(lazyItemScope, dragDropState, i, null, ComposableLambdaKt.rememberComposableLambda(-1833852950, true, new CCCReorderableListViewKt$CCCReorderableListView$2$1$2$1(function4, lazyItemScope, keyable), composer, 54), composer, (i3 & 14) | 24576 | (((i3 & 126) << 3) & 896), 4);
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object CCCReorderableListView$lambda$2$0$0(int i, Keyable item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return Integer.valueOf(item.getKey());
    }
}
