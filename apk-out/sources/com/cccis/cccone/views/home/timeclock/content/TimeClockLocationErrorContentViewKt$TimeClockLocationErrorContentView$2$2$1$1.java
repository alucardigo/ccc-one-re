package com.cccis.cccone.views.home.timeclock.content;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import com.cccis.cccone.views.home.timeclock.location.LocationAccessData;
import com.cccis.cccone.views.home.timeclock.location.LocationAccessRoute;
import com.cccis.cccone.views.home.timeclock.location.LocationAccessRoutingKt;
import com.cccis.cccone.xrfmobile.services.location.IGeoLocationService;
import com.cccis.cccone.xrfmobile.services.location.LocationPermissionStatus;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: TimeClockLocationErrorContentView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.home.timeclock.content.TimeClockLocationErrorContentViewKt$TimeClockLocationErrorContentView$2$2$1$1", f = "TimeClockLocationErrorContentView.kt", i = {2}, l = {100, 105, 106}, m = "invokeSuspend", n = {"answer"}, nl = {102, 106, 107}, s = {"L$0"}, v = 2)
final class TimeClockLocationErrorContentViewKt$TimeClockLocationErrorContentView$2$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ IGeoLocationService $geoLocationService;
    final /* synthetic */ Function0<LocationAccessData> $locationAccessData;
    final /* synthetic */ Function0<Unit> $onRefresh;
    final /* synthetic */ MutableState<LocationAccessRoute> $route$delegate;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX INFO: compiled from: TimeClockLocationErrorContentView.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LocationAccessRoute.values().length];
            try {
                iArr[LocationAccessRoute.DeviceLocationOff.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LocationAccessRoute.Prompt.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LocationAccessRoute.AppSettings.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LocationAccessRoute.Retry.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TimeClockLocationErrorContentViewKt$TimeClockLocationErrorContentView$2$2$1$1(Context context, IGeoLocationService iGeoLocationService, Function0<Unit> function0, Function0<LocationAccessData> function1, MutableState<LocationAccessRoute> mutableState, Continuation<? super TimeClockLocationErrorContentViewKt$TimeClockLocationErrorContentView$2$2$1$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$geoLocationService = iGeoLocationService;
        this.$onRefresh = function0;
        this.$locationAccessData = function1;
        this.$route$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TimeClockLocationErrorContentViewKt$TimeClockLocationErrorContentView$2$2$1$1(this.$context, this.$geoLocationService, this.$onRefresh, this.$locationAccessData, this.$route$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TimeClockLocationErrorContentViewKt$TimeClockLocationErrorContentView$2$2$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0096  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a6  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LocationPermissionStatus locationPermissionStatus;
        MutableState<LocationAccessRoute> mutableState;
        Object objTimeClockLocationErrorContentView$resolveRoute;
        LocationPermissionStatus locationPermissionStatus2;
        LocationPermissionStatus locationPermissionStatus3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = TimeClockLocationErrorContentViewKt.TimeClockLocationErrorContentView$resolveRoute(this.$locationAccessData, this.$geoLocationService, this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            if (i == 2) {
                ResultKt.throwOnFailure(obj);
                locationPermissionStatus = (LocationPermissionStatus) obj;
                mutableState = this.$route$delegate;
                this.L$0 = locationPermissionStatus;
                this.L$1 = mutableState;
                this.L$2 = locationPermissionStatus;
                this.label = 3;
                objTimeClockLocationErrorContentView$resolveRoute = TimeClockLocationErrorContentViewKt.TimeClockLocationErrorContentView$resolveRoute(this.$locationAccessData, this.$geoLocationService, this);
                if (objTimeClockLocationErrorContentView$resolveRoute != coroutine_suspended) {
                    locationPermissionStatus2 = locationPermissionStatus;
                    obj = objTimeClockLocationErrorContentView$resolveRoute;
                    locationPermissionStatus3 = locationPermissionStatus2;
                }
                return coroutine_suspended;
            }
            if (i != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            locationPermissionStatus2 = (LocationPermissionStatus) this.L$2;
            mutableState = (MutableState) this.L$1;
            locationPermissionStatus3 = (LocationPermissionStatus) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        mutableState.setValue(LocationAccessRoutingKt.locationAccessRouteAfterPrompt(locationPermissionStatus2, (LocationAccessRoute) obj));
        if (locationPermissionStatus3 == LocationPermissionStatus.Granted) {
            this.$onRefresh.invoke();
        }
        return Unit.INSTANCE;
        int i2 = WhenMappings.$EnumSwitchMapping$0[((LocationAccessRoute) obj).ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                this.label = 2;
                obj = LocationAccessRoutingKt.promptForLocationAccess(this.$geoLocationService, this);
                if (obj != coroutine_suspended) {
                    locationPermissionStatus = (LocationPermissionStatus) obj;
                    mutableState = this.$route$delegate;
                    this.L$0 = locationPermissionStatus;
                    this.L$1 = mutableState;
                    this.L$2 = locationPermissionStatus;
                    this.label = 3;
                    objTimeClockLocationErrorContentView$resolveRoute = TimeClockLocationErrorContentViewKt.TimeClockLocationErrorContentView$resolveRoute(this.$locationAccessData, this.$geoLocationService, this);
                    if (objTimeClockLocationErrorContentView$resolveRoute != coroutine_suspended) {
                        locationPermissionStatus2 = locationPermissionStatus;
                        obj = objTimeClockLocationErrorContentView$resolveRoute;
                        locationPermissionStatus3 = locationPermissionStatus2;
                        mutableState.setValue(LocationAccessRoutingKt.locationAccessRouteAfterPrompt(locationPermissionStatus2, (LocationAccessRoute) obj));
                        if (locationPermissionStatus3 == LocationPermissionStatus.Granted) {
                            this.$onRefresh.invoke();
                        }
                    }
                }
                return coroutine_suspended;
            }
            if (i2 == 3) {
                Boxing.boxBoolean(LocationAccessRoutingKt.openAppDetailsSettings(this.$context));
            } else {
                if (i2 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                this.$onRefresh.invoke();
            }
        } else if (!LocationAccessRoutingKt.openLocationSourceSettings(this.$context)) {
            LocationAccessRoutingKt.openAppDetailsSettings(this.$context);
        }
        return Unit.INSTANCE;
    }
}
