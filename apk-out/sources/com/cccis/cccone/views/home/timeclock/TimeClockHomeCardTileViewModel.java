package com.cccis.cccone.views.home.timeclock;

import com.cccis.cccone.app.ui.IRefreshableContent;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardViewModel;
import com.cccis.cccone.views.common.ViewScope;
import com.cccis.cccone.views.home.viewModels.TileViewModel;
import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;

/* JADX INFO: compiled from: TimeClockHomeCardTileViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@ViewScope
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003B\t\b\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\fH\u0016R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/cccis/cccone/views/home/timeclock/TimeClockHomeCardTileViewModel;", "Lcom/cccis/cccone/views/home/viewModels/TileViewModel;", "Lorg/koin/core/component/KoinComponent;", "Lcom/cccis/cccone/app/ui/IRefreshableContent;", "", "<init>", "()V", "cardViewModel", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/TimeClockHomeCardViewModel;", "getCardViewModel", "()Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/TimeClockHomeCardViewModel;", "getRefreshTaskAsync", "Lkotlinx/coroutines/Deferred;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TimeClockHomeCardTileViewModel extends TileViewModel implements KoinComponent, IRefreshableContent<Unit> {
    public static final int $stable = 8;

    @Inject
    public TimeClockHomeCardTileViewModel() {
    }

    @Override // org.koin.core.component.KoinComponent
    public /* bridge */ Koin getKoin() {
        return super.getKoin();
    }

    public final TimeClockHomeCardViewModel getCardViewModel() {
        return (TimeClockHomeCardViewModel) getKoin().getScopeRegistry().getRootScope().getOrNull(Reflection.getOrCreateKotlinClass(TimeClockHomeCardViewModel.class), null, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.home.timeclock.TimeClockHomeCardTileViewModel$getRefreshTaskAsync$1, reason: invalid class name */
    /* JADX INFO: compiled from: TimeClockHomeCardTileViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.home.timeclock.TimeClockHomeCardTileViewModel$getRefreshTaskAsync$1", f = "TimeClockHomeCardTileViewModel.kt", i = {}, l = {26}, m = "invokeSuspend", n = {}, nl = {27}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ TimeClockHomeCardViewModel $vm;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(TimeClockHomeCardViewModel timeClockHomeCardViewModel, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$vm = timeClockHomeCardViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$vm, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (TimeClockHomeCardViewModel.refreshTimeClockData$default(this.$vm, false, this, 1, null) == coroutine_suspended) {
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

    @Override // com.cccis.cccone.app.ui.IRefreshableContent
    public Deferred<Unit> getRefreshTaskAsync() {
        TimeClockHomeCardViewModel cardViewModel = getCardViewModel();
        if (cardViewModel == null) {
            return null;
        }
        return BuildersKt__Builders_commonKt.async$default(CoroutineApplicationScope.INSTANCE.getDefaultThreadScope(), null, null, new AnonymousClass1(cardViewModel, null), 3, null);
    }
}
