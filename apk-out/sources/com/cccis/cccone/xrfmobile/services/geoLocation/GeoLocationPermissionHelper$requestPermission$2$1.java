package com.cccis.cccone.xrfmobile.services.geoLocation;

import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResultLauncher;
import androidx.lifecycle.Lifecycle;
import com.cccis.cccone.app.CCCOneApplication;
import com.cccis.cccone.xrfmobile.core.tracing.Tracer;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.cccis.cccone.xrfmobile.services.location.LocationPermissionStatus;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: GeoLocationPermissionHelper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/xrfmobile/services/location/LocationPermissionStatus;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.xrfmobile.services.geoLocation.GeoLocationPermissionHelper$requestPermission$2$1", f = "GeoLocationPermissionHelper.kt", i = {0, 0, 0, 0}, l = {183}, m = "invokeSuspend", n = {"$this$withContext", "currentActivity", "currentLauncher", "$i$f$suspendCancellableCoroutine"}, nl = {183}, s = {"L$0", "L$1", "L$2", "I$0"}, v = 2)
final class GeoLocationPermissionHelper$requestPermission$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LocationPermissionStatus>, Object> {
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ GeoLocationPermissionHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GeoLocationPermissionHelper$requestPermission$2$1(GeoLocationPermissionHelper geoLocationPermissionHelper, Continuation<? super GeoLocationPermissionHelper$requestPermission$2$1> continuation) {
        super(2, continuation);
        this.this$0 = geoLocationPermissionHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        GeoLocationPermissionHelper$requestPermission$2$1 geoLocationPermissionHelper$requestPermission$2$1 = new GeoLocationPermissionHelper$requestPermission$2$1(this.this$0, continuation);
        geoLocationPermissionHelper$requestPermission$2$1.L$0 = obj;
        return geoLocationPermissionHelper$requestPermission$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super LocationPermissionStatus> continuation) {
        return ((GeoLocationPermissionHelper$requestPermission$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM12054constructorimpl;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        ComponentActivity componentActivity = this.this$0.activity;
        ActivityResultLauncher activityResultLauncher = this.this$0.launcher;
        if (componentActivity != null && activityResultLauncher != null) {
            if (this.this$0.hasLocationPermission(componentActivity)) {
                return LocationPermissionStatus.Granted;
            }
            if (!componentActivity.getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED)) {
                TracerKt.getTracerX().traceInfo("GeoLocationPermission: branch=not-resumed; Activity is " + componentActivity.getLifecycle().getState() + ", so no dialog can be shown. Reporting NotDetermined");
                return LocationPermissionStatus.NotDetermined;
            }
            final GeoLocationPermissionHelper geoLocationPermissionHelper = this.this$0;
            this.L$0 = coroutineScope;
            this.L$1 = SpillingKt.nullOutSpilledVariable(componentActivity);
            this.L$2 = activityResultLauncher;
            this.L$3 = geoLocationPermissionHelper;
            this.I$0 = 0;
            this.label = 1;
            GeoLocationPermissionHelper$requestPermission$2$1 geoLocationPermissionHelper$requestPermission$2$1 = this;
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(geoLocationPermissionHelper$requestPermission$2$1), 1);
            cancellableContinuationImpl.initCancellability();
            final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
            final Function1<LocationPermissionStatus, Unit> function1 = new Function1<LocationPermissionStatus, Unit>() { // from class: com.cccis.cccone.xrfmobile.services.geoLocation.GeoLocationPermissionHelper$requestPermission$2$1$1$callback$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(LocationPermissionStatus locationPermissionStatus) {
                    invoke2(locationPermissionStatus);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(LocationPermissionStatus result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    if (cancellableContinuationImpl2.isActive()) {
                        CancellableContinuation<LocationPermissionStatus> cancellableContinuation = cancellableContinuationImpl2;
                        Result.Companion companion = Result.INSTANCE;
                        cancellableContinuation.resumeWith(Result.m12054constructorimpl(result));
                    }
                }
            };
            geoLocationPermissionHelper.permissionCallback = function1;
            cancellableContinuationImpl2.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: com.cccis.cccone.xrfmobile.services.geoLocation.GeoLocationPermissionHelper$requestPermission$2$1$1$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    invoke2(th);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Throwable th) {
                    if (geoLocationPermissionHelper.permissionCallback == function1) {
                        geoLocationPermissionHelper.permissionCallback = null;
                    }
                }
            });
            try {
                Result.Companion companion = Result.INSTANCE;
                activityResultLauncher.launch(new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"});
                objM12054constructorimpl = Result.m12054constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM12054constructorimpl = Result.m12054constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m12060isFailureimpl(objM12054constructorimpl)) {
                geoLocationPermissionHelper.permissionCallback = null;
                Tracer tracerX = TracerKt.getTracerX();
                Throwable thM12057exceptionOrNullimpl = Result.m12057exceptionOrNullimpl(objM12054constructorimpl);
                tracerX.traceInfo("GeoLocationPermission: branch=launch-failed; Activity Result launcher rejected the request (" + (thM12057exceptionOrNullimpl != null ? thM12057exceptionOrNullimpl.getMessage() : null) + "), so no dialog was shown. resolving as NotDetermined");
                if (cancellableContinuationImpl2.isActive()) {
                    Result.Companion companion3 = Result.INSTANCE;
                    cancellableContinuationImpl2.resumeWith(Result.m12054constructorimpl(LocationPermissionStatus.NotDetermined));
                }
            } else {
                CCCOneApplication.INSTANCE.getInstance().getSharedPreferences().locationPermissionAsked();
            }
            Object result = cancellableContinuationImpl.getResult();
            if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(geoLocationPermissionHelper$requestPermission$2$1);
            }
            return result == coroutine_suspended ? coroutine_suspended : result;
        }
        TracerKt.getTracerX().traceInfo("GeoLocationPermission: branch=unavailable-requester registered=" + this.this$0.hasRegistered + ", Activity or launcher is gone, so no dialog can be shown. resolving as NotDetermined");
        return LocationPermissionStatus.NotDetermined;
    }
}
