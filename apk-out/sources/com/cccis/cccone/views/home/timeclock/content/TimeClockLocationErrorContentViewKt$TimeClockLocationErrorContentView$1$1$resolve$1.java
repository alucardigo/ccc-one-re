package com.cccis.cccone.views.home.timeclock.content;

import androidx.compose.runtime.MutableState;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.TimeClockGeofenceErrorContentViewModel;
import com.cccis.cccone.views.home.timeclock.location.LocationAccessData;
import com.cccis.cccone.views.home.timeclock.location.LocationAccessRoute;
import com.cccis.cccone.xrfmobile.services.location.IGeoLocationService;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: TimeClockLocationErrorContentView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.home.timeclock.content.TimeClockLocationErrorContentViewKt$TimeClockLocationErrorContentView$1$1$resolve$1", f = "TimeClockLocationErrorContentView.kt", i = {}, l = {71}, m = "invokeSuspend", n = {}, nl = {72}, s = {}, v = 2)
final class TimeClockLocationErrorContentViewKt$TimeClockLocationErrorContentView$1$1$resolve$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ IGeoLocationService $geoLocationService;
    final /* synthetic */ Function0<LocationAccessData> $locationAccessData;
    final /* synthetic */ MutableState<LocationAccessRoute> $route$delegate;
    final /* synthetic */ TimeClockGeofenceErrorContentViewModel $viewModel;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TimeClockLocationErrorContentViewKt$TimeClockLocationErrorContentView$1$1$resolve$1(TimeClockGeofenceErrorContentViewModel timeClockGeofenceErrorContentViewModel, Function0<LocationAccessData> function0, IGeoLocationService iGeoLocationService, MutableState<LocationAccessRoute> mutableState, Continuation<? super TimeClockLocationErrorContentViewKt$TimeClockLocationErrorContentView$1$1$resolve$1> continuation) {
        super(2, continuation);
        this.$viewModel = timeClockGeofenceErrorContentViewModel;
        this.$locationAccessData = function0;
        this.$geoLocationService = iGeoLocationService;
        this.$route$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TimeClockLocationErrorContentViewKt$TimeClockLocationErrorContentView$1$1$resolve$1(this.$viewModel, this.$locationAccessData, this.$geoLocationService, this.$route$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TimeClockLocationErrorContentViewKt$TimeClockLocationErrorContentView$1$1$resolve$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableState<LocationAccessRoute> mutableState;
        LocationAccessRoute locationAccessRoute;
        MutableState<LocationAccessRoute> mutableState2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mutableState = this.$route$delegate;
            if (this.$viewModel.isLocationError()) {
                this.L$0 = mutableState;
                this.label = 1;
                Object objTimeClockLocationErrorContentView$resolveRoute = TimeClockLocationErrorContentViewKt.TimeClockLocationErrorContentView$resolveRoute(this.$locationAccessData, this.$geoLocationService, this);
                if (objTimeClockLocationErrorContentView$resolveRoute == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objTimeClockLocationErrorContentView$resolveRoute;
                mutableState2 = mutableState;
            } else {
                locationAccessRoute = null;
            }
            mutableState.setValue(locationAccessRoute);
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        mutableState2 = (MutableState) this.L$0;
        ResultKt.throwOnFailure(obj);
        LocationAccessRoute locationAccessRoute2 = (LocationAccessRoute) obj;
        mutableState = mutableState2;
        locationAccessRoute = locationAccessRoute2;
        mutableState.setValue(locationAccessRoute);
        return Unit.INSTANCE;
    }
}
