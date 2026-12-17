package com.cccis.cccone.app.ui.compose.component;

import androidx.compose.foundation.pager.PagerState;
import external.sdk.pendo.io.mozilla.javascript.Token;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ContinousHorizontalPager.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.app.ui.compose.component.ContinousHorizontalPagerKt$ContinousHorizontalPager$2$1", f = "ContinousHorizontalPager.kt", i = {0, 0, 0}, l = {Token.TAGGED_TEMPLATE_LITERAL}, m = "invokeSuspend", n = {"resolvedSelectedKey", "selectedIndex", "targetPage"}, nl = {175}, s = {"L$0", "I$0", "I$1"}, v = 2)
final class ContinousHorizontalPagerKt$ContinousHorizontalPager$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<String> $itemKeys;
    final /* synthetic */ List<T> $items;
    final /* synthetic */ PagerState $pagerState;
    final /* synthetic */ String $selectedItemKey;
    int I$0;
    int I$1;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ContinousHorizontalPagerKt$ContinousHorizontalPager$2$1(String str, List<String> list, PagerState pagerState, List<? extends T> list2, Continuation<? super ContinousHorizontalPagerKt$ContinousHorizontalPager$2$1> continuation) {
        super(2, continuation);
        this.$selectedItemKey = str;
        this.$itemKeys = list;
        this.$pagerState = pagerState;
        this.$items = list2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ContinousHorizontalPagerKt$ContinousHorizontalPager$2$1(this.$selectedItemKey, this.$itemKeys, this.$pagerState, this.$items, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ContinousHorizontalPagerKt$ContinousHorizontalPager$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String str = this.$selectedItemKey;
            if (str == null && (str = (String) CollectionsKt.firstOrNull((List) this.$itemKeys)) == null) {
                return Unit.INSTANCE;
            }
            Integer numBoxInt = Boxing.boxInt(this.$itemKeys.indexOf(str));
            if (numBoxInt.intValue() < 0) {
                numBoxInt = null;
            }
            int iIntValue = numBoxInt != null ? numBoxInt.intValue() : 0;
            int iNearestVirtualPage = ContinousHorizontalPagerKt.nearestVirtualPage(this.$pagerState.getCurrentPage(), iIntValue, this.$items.size());
            if (iNearestVirtualPage != this.$pagerState.getCurrentPage()) {
                this.L$0 = SpillingKt.nullOutSpilledVariable(str);
                this.I$0 = iIntValue;
                this.I$1 = iNearestVirtualPage;
                this.label = 1;
                if (PagerState.scrollToPage$default(this.$pagerState, iNearestVirtualPage, 0.0f, this, 2, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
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
