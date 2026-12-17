package com.cccis.cccone.views.home.timeclock;

import androidx.compose.runtime.MutableState;
import androidx.core.app.NotificationCompat;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardViewModel;
import com.cccis.cccone.xrfmobile.services.location.IGeoLocationService;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: TimeClockHomeCardView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.home.timeclock.TimeClockHomeCardViewKt$TimeClockHomeCardView$3$1$1", f = "TimeClockHomeCardView.kt", i = {1, 2, 2}, l = {134, 136, 144}, m = "invokeSuspend", n = {NotificationCompat.CATEGORY_STATUS, NotificationCompat.CATEGORY_STATUS, "answer"}, nl = {135, 138, 146}, s = {"L$0", "L$0", "L$1"}, v = 2)
final class TimeClockHomeCardViewKt$TimeClockHomeCardView$3$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ IGeoLocationService $geoLocationService;
    final /* synthetic */ MutableState<Boolean> $hasEverAskedLocation$delegate;
    final /* synthetic */ MutableState<Boolean> $isLocationRecheckInFlight$delegate;
    final /* synthetic */ Function0<Boolean> $readHasEverAskedLocation;
    final /* synthetic */ TimeClockHomeCardViewModel $viewModel;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TimeClockHomeCardViewKt$TimeClockHomeCardView$3$1$1(IGeoLocationService iGeoLocationService, Function0<Boolean> function0, TimeClockHomeCardViewModel timeClockHomeCardViewModel, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, Continuation<? super TimeClockHomeCardViewKt$TimeClockHomeCardView$3$1$1> continuation) {
        super(2, continuation);
        this.$geoLocationService = iGeoLocationService;
        this.$readHasEverAskedLocation = function0;
        this.$viewModel = timeClockHomeCardViewModel;
        this.$hasEverAskedLocation$delegate = mutableState;
        this.$isLocationRecheckInFlight$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TimeClockHomeCardViewKt$TimeClockHomeCardView$3$1$1(this.$geoLocationService, this.$readHasEverAskedLocation, this.$viewModel, this.$hasEverAskedLocation$delegate, this.$isLocationRecheckInFlight$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TimeClockHomeCardViewKt$TimeClockHomeCardView$3$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0088 A[Catch: all -> 0x0035, Exception -> 0x0038, CancellationException -> 0x003b, TRY_ENTER, TryCatch #3 {CancellationException -> 0x003b, Exception -> 0x0038, blocks: (B:8:0x001c, B:13:0x002d, B:31:0x006a, B:33:0x0071, B:36:0x0088, B:39:0x00a0, B:14:0x0031, B:26:0x004f, B:28:0x0056, B:23:0x0041), top: B:48:0x000c, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00a0 A[Catch: all -> 0x0035, Exception -> 0x0038, CancellationException -> 0x003b, TRY_LEAVE, TryCatch #3 {CancellationException -> 0x003b, Exception -> 0x0038, blocks: (B:8:0x001c, B:13:0x002d, B:31:0x006a, B:33:0x0071, B:36:0x0088, B:39:0x00a0, B:14:0x0031, B:26:0x004f, B:28:0x0056, B:23:0x0041), top: B:48:0x000c, outer: #1 }] */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x009d, code lost:
    
        if (r7.refreshTimeClockData(true, r10) == r1) goto L38;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            Method dump skipped, instruction units count: 208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.home.timeclock.TimeClockHomeCardViewKt$TimeClockHomeCardView$3$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
