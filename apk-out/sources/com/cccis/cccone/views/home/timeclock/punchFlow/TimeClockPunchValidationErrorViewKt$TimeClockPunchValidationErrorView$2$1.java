package com.cccis.cccone.views.home.timeclock.punchFlow;

import androidx.compose.runtime.MutableState;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.util.PunchValidationErrorModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.util.PunchValidationFailureReason;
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

/* JADX INFO: compiled from: TimeClockPunchValidationErrorView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$2$1", f = "TimeClockPunchValidationErrorView.kt", i = {}, l = {112}, m = "invokeSuspend", n = {}, nl = {114}, s = {}, v = 2)
final class TimeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ IGeoLocationService $geoLocationService;
    final /* synthetic */ Function0<LocationAccessData> $locationAccessData;
    final /* synthetic */ PunchValidationErrorModel $model;
    final /* synthetic */ MutableState<LocationAccessRoute> $route$delegate;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TimeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$2$1(PunchValidationErrorModel punchValidationErrorModel, IGeoLocationService iGeoLocationService, Function0<LocationAccessData> function0, MutableState<LocationAccessRoute> mutableState, Continuation<? super TimeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$2$1> continuation) {
        super(2, continuation);
        this.$model = punchValidationErrorModel;
        this.$geoLocationService = iGeoLocationService;
        this.$locationAccessData = function0;
        this.$route$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TimeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$2$1(this.$model, this.$geoLocationService, this.$locationAccessData, this.$route$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TimeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            if (this.$model.getReason() == PunchValidationFailureReason.LocationAccessError) {
                this.L$0 = mutableState;
                this.label = 1;
                Object objTimeClockPunchValidationErrorView$resolveRoute = TimeClockPunchValidationErrorViewKt.TimeClockPunchValidationErrorView$resolveRoute(this.$geoLocationService, this.$locationAccessData, this);
                if (objTimeClockPunchValidationErrorView$resolveRoute == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objTimeClockPunchValidationErrorView$resolveRoute;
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
