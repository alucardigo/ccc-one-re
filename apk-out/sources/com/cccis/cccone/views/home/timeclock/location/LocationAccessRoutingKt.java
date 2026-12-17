package com.cccis.cccone.views.home.timeclock.location;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.location.LocationManager;
import android.net.Uri;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.location.LocationManagerCompat;
import com.cccis.cccone.app.ui.compose.Context_ExtKt;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.cccis.cccone.xrfmobile.services.location.IGeoLocationService;
import com.cccis.cccone.xrfmobile.services.location.LocationPermissionStatus;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocationAccessRouting.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a \u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0000\u001a\u0018\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0002H\u0000\u001a\u0012\u0010\f\u001a\u00020\u0007*\u00020\rH\u0080@¢\u0006\u0002\u0010\u000e\u001a\u0013\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0001¢\u0006\u0002\u0010\u0012\u001a\u0010\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0015H\u0000\u001a\u0010\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0015H\u0000\u001a\u0010\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0015H\u0000\u001a\u0018\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001aH\u0000\u001a\u0012\u0010\u001b\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0002¨\u0006\u001e"}, d2 = {"buttonTitle", "", "Lcom/cccis/cccone/views/home/timeclock/location/LocationAccessRoute;", "locationAccessRoute", "isDeviceLocationEnabled", "", NotificationCompat.CATEGORY_STATUS, "Lcom/cccis/cccone/xrfmobile/services/location/LocationPermissionStatus;", "shouldShowRationale", "locationAccessRouteAfterPrompt", "answer", "resolved", "promptForLocationAccess", "Lcom/cccis/cccone/xrfmobile/services/location/IGeoLocationService;", "(Lcom/cccis/cccone/xrfmobile/services/location/IGeoLocationService;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "rememberLocationAccessData", "Lkotlin/Function0;", "Lcom/cccis/cccone/views/home/timeclock/location/LocationAccessData;", "(Landroidx/compose/runtime/Composer;I)Lkotlin/jvm/functions/Function0;", "isDeviceLocationOff", "context", "Landroid/content/Context;", "openLocationSourceSettings", "openAppDetailsSettings", "startSettings", "intent", "Landroid/content/Intent;", "shouldShowLocationRationale", "activity", "Landroid/app/Activity;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class LocationAccessRoutingKt {

    /* JADX INFO: compiled from: LocationAccessRouting.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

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
            int[] iArr2 = new int[LocationPermissionStatus.values().length];
            try {
                iArr2[LocationPermissionStatus.Granted.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[LocationPermissionStatus.NotDetermined.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[LocationPermissionStatus.Denied.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[LocationPermissionStatus.Restricted.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.home.timeclock.location.LocationAccessRoutingKt$promptForLocationAccess$1, reason: invalid class name */
    /* JADX INFO: compiled from: LocationAccessRouting.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.home.timeclock.location.LocationAccessRoutingKt", f = "LocationAccessRouting.kt", i = {0}, l = {70}, m = "promptForLocationAccess", n = {"$this$promptForLocationAccess"}, nl = {71}, s = {"L$0"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LocationAccessRoutingKt.promptForLocationAccess(null, this);
        }
    }

    public static final String buttonTitle(LocationAccessRoute locationAccessRoute) {
        Intrinsics.checkNotNullParameter(locationAccessRoute, "<this>");
        int i = WhenMappings.$EnumSwitchMapping$0[locationAccessRoute.ordinal()];
        if (i == 1) {
            return "TURN ON LOCATION";
        }
        if (i == 2) {
            return "ALLOW LOCATION";
        }
        if (i == 3) {
            return "OPEN APP SETTINGS";
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        return "RETRY";
    }

    public static final LocationAccessRoute locationAccessRoute(boolean z, LocationPermissionStatus status, boolean z2) {
        Intrinsics.checkNotNullParameter(status, "status");
        if (!z) {
            return LocationAccessRoute.DeviceLocationOff;
        }
        int i = WhenMappings.$EnumSwitchMapping$1[status.ordinal()];
        if (i == 1) {
            return LocationAccessRoute.Retry;
        }
        if (i == 2) {
            return LocationAccessRoute.Prompt;
        }
        if (i != 3) {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            return LocationAccessRoute.AppSettings;
        }
        if (z2) {
            return LocationAccessRoute.Prompt;
        }
        return LocationAccessRoute.AppSettings;
    }

    public static final LocationAccessRoute locationAccessRouteAfterPrompt(LocationPermissionStatus answer, LocationAccessRoute resolved) {
        Intrinsics.checkNotNullParameter(answer, "answer");
        Intrinsics.checkNotNullParameter(resolved, "resolved");
        return (answer == LocationPermissionStatus.NotDetermined && resolved == LocationAccessRoute.Prompt) ? LocationAccessRoute.AppSettings : resolved;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object promptForLocationAccess(IGeoLocationService iGeoLocationService, Continuation<? super LocationPermissionStatus> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objRequestLocationPermission = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objRequestLocationPermission);
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(iGeoLocationService);
                anonymousClass1.label = 1;
                objRequestLocationPermission = iGeoLocationService.requestLocationPermission(anonymousClass1);
                if (objRequestLocationPermission == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objRequestLocationPermission);
            }
            return (LocationPermissionStatus) objRequestLocationPermission;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            TracerKt.getTracerX().traceInfo("TimeClock: location permission request failed: " + e2.getMessage());
            return LocationPermissionStatus.NotDetermined;
        }
    }

    public static final Function0<LocationAccessData> rememberLocationAccessData(Composer composer, int i) {
        ComposerKt.sourceInformationMarkerStart(composer, 1062736535, "C(rememberLocationAccessData)84@3146L7,86@3166L251:LocationAccessRouting.kt#i0bb9w");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1062736535, i, -1, "com.cccis.cccone.views.home.timeclock.location.rememberLocationAccessData (LocationAccessRouting.kt:83)");
        }
        ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = composer.consume(localContext);
        ComposerKt.sourceInformationMarkerEnd(composer);
        final Context context = (Context) objConsume;
        ComposerKt.sourceInformationMarkerStart(composer, -912402478, "CC(remember):LocationAccessRouting.kt#9igjgp");
        boolean zChanged = composer.changed(context);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.location.LocationAccessRoutingKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return LocationAccessRoutingKt.rememberLocationAccessData$lambda$0$0(context);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        Function0<LocationAccessData> function0 = (Function0) objRememberedValue;
        ComposerKt.sourceInformationMarkerEnd(composer);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return function0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LocationAccessData rememberLocationAccessData$lambda$0$0(Context context) {
        return new LocationAccessData(!isDeviceLocationOff(context), shouldShowLocationRationale(Context_ExtKt.activity(context)));
    }

    public static final boolean isDeviceLocationOff(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService(FirebaseAnalytics.Param.LOCATION);
        LocationManager locationManager = systemService instanceof LocationManager ? (LocationManager) systemService : null;
        if (locationManager == null) {
            return false;
        }
        return !LocationManagerCompat.isLocationEnabled(locationManager);
    }

    public static final boolean openLocationSourceSettings(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return startSettings(context, new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
    }

    public static final boolean openAppDetailsSettings(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", context.getPackageName(), null));
        return startSettings(context, intent);
    }

    public static final boolean startSettings(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (intent.resolveActivity(context.getPackageManager()) == null) {
            TracerKt.getTracerX().traceInfo("TimeClock: no activity resolves " + intent.getAction());
            return false;
        }
        try {
            context.startActivity(intent);
            return true;
        } catch (ActivityNotFoundException e) {
            TracerKt.getTracerX().traceInfo("TimeClock: could not open " + intent.getAction() + ": " + e.getMessage());
            return false;
        }
    }

    private static final boolean shouldShowLocationRationale(Activity activity) {
        if (activity != null) {
            return ActivityCompat.shouldShowRequestPermissionRationale(activity, "android.permission.ACCESS_FINE_LOCATION") || ActivityCompat.shouldShowRequestPermissionRationale(activity, "android.permission.ACCESS_COARSE_LOCATION");
        }
        return false;
    }
}
