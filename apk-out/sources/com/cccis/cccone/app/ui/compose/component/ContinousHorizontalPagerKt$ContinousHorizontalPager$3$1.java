package com.cccis.cccone.app.ui.compose.component;

import androidx.compose.foundation.pager.PagerState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import external.sdk.pendo.io.mozilla.javascript.Context;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: ContinousHorizontalPager.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.app.ui.compose.component.ContinousHorizontalPagerKt$ContinousHorizontalPager$3$1", f = "ContinousHorizontalPager.kt", i = {}, l = {Context.VERSION_1_8}, m = "invokeSuspend", n = {}, nl = {187}, s = {}, v = 2)
final class ContinousHorizontalPagerKt$ContinousHorizontalPager$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<String> $currentSelectedItemKey$delegate;
    final /* synthetic */ List<String> $itemKeys;
    final /* synthetic */ List<T> $items;
    final /* synthetic */ Function1<String, Unit> $onSelectionChanged;
    final /* synthetic */ PagerState $pagerState;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ContinousHorizontalPagerKt$ContinousHorizontalPager$3$1(PagerState pagerState, List<? extends T> list, List<String> list2, Function1<? super String, Unit> function1, MutableState<String> mutableState, Continuation<? super ContinousHorizontalPagerKt$ContinousHorizontalPager$3$1> continuation) {
        super(2, continuation);
        this.$pagerState = pagerState;
        this.$items = list;
        this.$itemKeys = list2;
        this.$onSelectionChanged = function1;
        this.$currentSelectedItemKey$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ContinousHorizontalPagerKt$ContinousHorizontalPager$3$1(this.$pagerState, this.$items, this.$itemKeys, this.$onSelectionChanged, this.$currentSelectedItemKey$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ContinousHorizontalPagerKt$ContinousHorizontalPager$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final PagerState pagerState = this.$pagerState;
            final List<T> list = this.$items;
            Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(SnapshotStateKt.snapshotFlow(new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.ContinousHorizontalPagerKt$ContinousHorizontalPager$3$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Integer.valueOf(ContinousHorizontalPagerKt.actualPageIndex(pagerState.getSettledPage(), list.size()));
                }
            }));
            final List<String> list2 = this.$itemKeys;
            final Function1<String, Unit> function1 = this.$onSelectionChanged;
            final MutableState<String> mutableState = this.$currentSelectedItemKey$delegate;
            this.label = 1;
            if (flowDistinctUntilChanged.collect(new FlowCollector() { // from class: com.cccis.cccone.app.ui.compose.component.ContinousHorizontalPagerKt$ContinousHorizontalPager$3$1.2
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit(((Number) obj2).intValue(), (Continuation<? super Unit>) continuation);
                }

                public final Object emit(int i2, Continuation<? super Unit> continuation) {
                    String str = (String) CollectionsKt.getOrNull(list2, i2);
                    if (str != null) {
                        Function1<String, Unit> function2 = function1;
                        if (!Intrinsics.areEqual(str, ContinousHorizontalPagerKt.ContinousHorizontalPager_x8gokBg$lambda$3(mutableState))) {
                            function2.invoke(str);
                        }
                    }
                    return Unit.INSTANCE;
                }
            }, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
