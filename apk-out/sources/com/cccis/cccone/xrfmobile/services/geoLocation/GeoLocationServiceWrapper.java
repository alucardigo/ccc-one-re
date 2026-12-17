package com.cccis.cccone.xrfmobile.services.geoLocation;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.SystemClock;
import androidx.compose.animation.core.AnimationKt;
import androidx.compose.runtime.ComposerKt;
import androidx.core.content.ContextCompat;
import androidx.core.location.LocationManagerCompat;
import androidx.core.util.Consumer;
import com.cccis.cccone.app.preferences.IRFSharedPreferences;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.cccis.cccone.xrfmobile.services.location.GeoCoordinates;
import com.cccis.cccone.xrfmobile.services.location.GeoLocationException;
import com.cccis.cccone.xrfmobile.services.location.IGeoLocationService;
import com.cccis.cccone.xrfmobile.services.location.LocationPermissionStatus;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.TimeoutKt;

/* JADX INFO: compiled from: GeoLocationServiceWrapper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\rH\u0097@¢\u0006\u0002\u0010\u000eJ\u000e\u0010\u000f\u001a\u00020\rH\u0097@¢\u0006\u0002\u0010\u000eJ\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\u0013H\u0097@¢\u0006\u0002\u0010\u000eJ\b\u0010\u0014\u001a\u00020\rH\u0003J\n\u0010\u0015\u001a\u0004\u0018\u00010\u0013H\u0003J\n\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0003J\u000e\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0002J\f\u0010\u001b\u001a\u00020\u0013*\u00020\u0017H\u0002J\u000e\u0010\u001c\u001a\u00020\u0013H\u0083@¢\u0006\u0002\u0010\u000eJ\u000e\u0010\u001d\u001a\u00020\u0013H\u0082@¢\u0006\u0002\u0010\u000eJ\u000e\u0010\u001e\u001a\u00020\u0013H\u0083@¢\u0006\u0002\u0010\u000eJ\u0016\u0010\u001f\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u001aH\u0083@¢\u0006\u0002\u0010!R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006#"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/geoLocation/GeoLocationServiceWrapper;", "Lcom/cccis/cccone/xrfmobile/services/location/IGeoLocationService;", "context", "Landroid/content/Context;", "sharedPreferences", "Lcom/cccis/cccone/app/preferences/IRFSharedPreferences;", "<init>", "(Landroid/content/Context;Lcom/cccis/cccone/app/preferences/IRFSharedPreferences;)V", "locationManager", "Landroid/location/LocationManager;", "getLocationManager", "()Landroid/location/LocationManager;", "getPermissionStatus", "Lcom/cccis/cccone/xrfmobile/services/location/LocationPermissionStatus;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestLocationPermission", "hasEverAskedLocationPermission", "", "getCurrentLocation", "Lcom/cccis/cccone/xrfmobile/services/location/GeoCoordinates;", "checkCurrentPermission", "getFreshLastKnownLocation", "lastKnownLocation", "Landroid/location/Location;", "cacheProviders", "", "", "toCoordinates", "requestSingleLocationUpdate", "awaitCurrentLocation", "awaitLocationRacingProviders", "awaitLocationFromProvider", "provider", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GeoLocationServiceWrapper implements IGeoLocationService {

    @Deprecated
    public static final long LAST_KNOWN_MAX_AGE_MS = 1000;

    @Deprecated
    public static final long LOCATION_REQUEST_TIMEOUT_MS = 5000;
    private final Context context;
    private final IRFSharedPreferences sharedPreferences;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.cccis.cccone.xrfmobile.services.geoLocation.GeoLocationServiceWrapper$getCurrentLocation$1, reason: invalid class name */
    /* JADX INFO: compiled from: GeoLocationServiceWrapper.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.xrfmobile.services.geoLocation.GeoLocationServiceWrapper", f = "GeoLocationServiceWrapper.kt", i = {0}, l = {83}, m = "getCurrentLocation", n = {"permissionStatus"}, nl = {84}, s = {"L$0"}, v = 2)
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
            return GeoLocationServiceWrapper.this.getCurrentLocation(this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.xrfmobile.services.geoLocation.GeoLocationServiceWrapper$requestLocationPermission$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: GeoLocationServiceWrapper.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.xrfmobile.services.geoLocation.GeoLocationServiceWrapper", f = "GeoLocationServiceWrapper.kt", i = {0}, l = {57}, m = "requestLocationPermission", n = {"current"}, nl = {58}, s = {"L$0"}, v = 2)
    static final class C12401 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C12401(Continuation<? super C12401> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GeoLocationServiceWrapper.this.requestLocationPermission(this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.xrfmobile.services.geoLocation.GeoLocationServiceWrapper$requestSingleLocationUpdate$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: GeoLocationServiceWrapper.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.xrfmobile.services.geoLocation.GeoLocationServiceWrapper", f = "GeoLocationServiceWrapper.kt", i = {}, l = {157}, m = "requestSingleLocationUpdate", n = {}, nl = {159}, s = {}, v = 2)
    static final class C12411 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C12411(Continuation<? super C12411> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GeoLocationServiceWrapper.this.requestSingleLocationUpdate(this);
        }
    }

    public GeoLocationServiceWrapper(Context context, IRFSharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        this.context = context;
        this.sharedPreferences = sharedPreferences;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LocationManager getLocationManager() {
        Object systemService = this.context.getSystemService(FirebaseAnalytics.Param.LOCATION);
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.location.LocationManager");
        return (LocationManager) systemService;
    }

    @Override // com.cccis.cccone.xrfmobile.services.location.IGeoLocationService
    public Object getPermissionStatus(Continuation<? super LocationPermissionStatus> continuation) {
        return checkCurrentPermission();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.cccis.cccone.xrfmobile.services.location.IGeoLocationService
    public Object requestLocationPermission(Continuation<? super LocationPermissionStatus> continuation) {
        C12401 c12401;
        if (continuation instanceof C12401) {
            c12401 = (C12401) continuation;
            if ((c12401.label & Integer.MIN_VALUE) != 0) {
                c12401.label -= Integer.MIN_VALUE;
            } else {
                c12401 = new C12401(continuation);
            }
        } else {
            c12401 = new C12401(continuation);
        }
        Object objRequest = c12401.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c12401.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objRequest);
            LocationPermissionStatus locationPermissionStatusCheckCurrentPermission = checkCurrentPermission();
            if (locationPermissionStatusCheckCurrentPermission == LocationPermissionStatus.Granted) {
                return locationPermissionStatusCheckCurrentPermission;
            }
            ForegroundLocationPermissionRequester foregroundLocationPermissionRequester = ForegroundLocationPermissionRequester.INSTANCE;
            c12401.L$0 = SpillingKt.nullOutSpilledVariable(locationPermissionStatusCheckCurrentPermission);
            c12401.label = 1;
            objRequest = foregroundLocationPermissionRequester.request(c12401);
            if (objRequest == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objRequest);
        }
        LocationPermissionStatus locationPermissionStatus = (LocationPermissionStatus) objRequest;
        if (locationPermissionStatus != null) {
            return locationPermissionStatus;
        }
        LocationPermissionStatus locationPermissionStatusCheckCurrentPermission2 = checkCurrentPermission();
        TracerKt.getTracerX().traceInfo("GeoLocationPermission: branch=no-requester; no permission requester was published, so no dialog was shown. using current permission state (" + locationPermissionStatusCheckCurrentPermission2 + ")");
        return locationPermissionStatusCheckCurrentPermission2;
    }

    public final boolean hasEverAskedLocationPermission() {
        return this.sharedPreferences.hasAskedLocationPermission();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.cccis.cccone.xrfmobile.services.location.IGeoLocationService
    public Object getCurrentLocation(Continuation<? super GeoCoordinates> continuation) throws Exception {
        AnonymousClass1 anonymousClass1;
        Location locationLastKnownLocation;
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
        Object objRequestSingleLocationUpdate = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objRequestSingleLocationUpdate);
                LocationPermissionStatus locationPermissionStatusCheckCurrentPermission = checkCurrentPermission();
                if (locationPermissionStatusCheckCurrentPermission != LocationPermissionStatus.Granted) {
                    throw new GeoLocationException("Location permission not granted. Current status: " + locationPermissionStatusCheckCurrentPermission, null, 2, null);
                }
                GeoCoordinates freshLastKnownLocation = getFreshLastKnownLocation();
                if (freshLastKnownLocation != null) {
                    return freshLastKnownLocation;
                }
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(locationPermissionStatusCheckCurrentPermission);
                anonymousClass1.label = 1;
                objRequestSingleLocationUpdate = requestSingleLocationUpdate(anonymousClass1);
                if (objRequestSingleLocationUpdate == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objRequestSingleLocationUpdate);
            }
            return (GeoCoordinates) objRequestSingleLocationUpdate;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            if (!LocationManagerCompat.isLocationEnabled(getLocationManager()) || (locationLastKnownLocation = lastKnownLocation()) == null) {
                throw e2;
            }
            TracerKt.getTracerX().traceWarning("GeoLocation: no location within 5000ms (" + e2.getMessage() + "); falling back to the last known location");
            return toCoordinates(locationLastKnownLocation);
        }
    }

    private final LocationPermissionStatus checkCurrentPermission() {
        boolean z = this.context.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") == 0;
        boolean z2 = this.context.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") == 0;
        if (z || z2) {
            return LocationPermissionStatus.Granted;
        }
        return !this.sharedPreferences.hasAskedLocationPermission() ? LocationPermissionStatus.NotDetermined : LocationPermissionStatus.Denied;
    }

    private final GeoCoordinates getFreshLastKnownLocation() {
        Location locationLastKnownLocation = lastKnownLocation();
        if (locationLastKnownLocation == null) {
            return null;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - (locationLastKnownLocation.getElapsedRealtimeNanos() / AnimationKt.MillisToNanos);
        if (jElapsedRealtime > 1000) {
            TracerKt.getTracerX().traceInfo("GeoLocation: last known GPS-fix is " + jElapsedRealtime + "ms old; requesting a live one instead");
            return null;
        }
        return toCoordinates(locationLastKnownLocation);
    }

    private final Location lastKnownLocation() {
        Object next;
        List<String> listCacheProviders = cacheProviders();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listCacheProviders.iterator();
        while (true) {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            try {
                next = getLocationManager().getLastKnownLocation((String) it.next());
            } catch (Exception unused) {
            }
            if (next != null) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        if (it2.hasNext()) {
            next = it2.next();
            if (it2.hasNext()) {
                long elapsedRealtimeNanos = ((Location) next).getElapsedRealtimeNanos();
                do {
                    Object next2 = it2.next();
                    long elapsedRealtimeNanos2 = ((Location) next2).getElapsedRealtimeNanos();
                    if (elapsedRealtimeNanos < elapsedRealtimeNanos2) {
                        next = next2;
                        elapsedRealtimeNanos = elapsedRealtimeNanos2;
                    }
                } while (it2.hasNext());
            }
        }
        return (Location) next;
    }

    private final List<String> cacheProviders() {
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        if (Build.VERSION.SDK_INT >= 31) {
            listCreateListBuilder.add("fused");
        }
        listCreateListBuilder.add("gps");
        listCreateListBuilder.add("network");
        return CollectionsKt.build(listCreateListBuilder);
    }

    private final GeoCoordinates toCoordinates(Location location) {
        return new GeoCoordinates(location.getLatitude(), location.getLongitude());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object requestSingleLocationUpdate(Continuation<? super GeoCoordinates> continuation) throws GeoLocationException {
        C12411 c12411;
        if (continuation instanceof C12411) {
            c12411 = (C12411) continuation;
            if ((c12411.label & Integer.MIN_VALUE) != 0) {
                c12411.label -= Integer.MIN_VALUE;
            } else {
                c12411 = new C12411(continuation);
            }
        } else {
            c12411 = new C12411(continuation);
        }
        Object objWithTimeoutOrNull = c12411.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c12411.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
            GeoLocationServiceWrapper$requestSingleLocationUpdate$coordinates$1 geoLocationServiceWrapper$requestSingleLocationUpdate$coordinates$1 = new GeoLocationServiceWrapper$requestSingleLocationUpdate$coordinates$1(this, null);
            c12411.label = 1;
            objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(5000L, geoLocationServiceWrapper$requestSingleLocationUpdate$coordinates$1, c12411);
            if (objWithTimeoutOrNull == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
        }
        GeoCoordinates geoCoordinates = (GeoCoordinates) objWithTimeoutOrNull;
        if (geoCoordinates != null) {
            return geoCoordinates;
        }
        throw new GeoLocationException("Timed out after 5000ms waiting for a location fix.", null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object awaitCurrentLocation(Continuation<? super GeoCoordinates> continuation) {
        if (Build.VERSION.SDK_INT >= 31) {
            return awaitLocationFromProvider("fused", continuation);
        }
        return awaitLocationRacingProviders(continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.xrfmobile.services.geoLocation.GeoLocationServiceWrapper$awaitLocationRacingProviders$2, reason: invalid class name */
    /* JADX INFO: compiled from: GeoLocationServiceWrapper.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/xrfmobile/services/location/GeoCoordinates;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.xrfmobile.services.geoLocation.GeoLocationServiceWrapper$awaitLocationRacingProviders$2", f = "GeoLocationServiceWrapper.kt", i = {0, 0, 0, 0, 0, 0}, l = {ComposerKt.referenceKey}, m = "invokeSuspend", n = {"$this$coroutineScope", "providers", "winner", "outstanding", "lastError", "jobs"}, nl = {208}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super GeoCoordinates>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = GeoLocationServiceWrapper.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super GeoCoordinates> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:40:0x0129 A[LOOP:1: B:38:0x0123->B:40:0x0129, LOOP_END] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            List list;
            Object objAwait;
            Iterator it;
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                List listListOf = CollectionsKt.listOf((Object[]) new String[]{"gps", "network"});
                GeoLocationServiceWrapper geoLocationServiceWrapper = GeoLocationServiceWrapper.this;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : listListOf) {
                    if (geoLocationServiceWrapper.getLocationManager().isProviderEnabled((String) obj2)) {
                        arrayList.add(obj2);
                    }
                }
                ArrayList arrayList2 = arrayList;
                if (arrayList2.isEmpty()) {
                    throw new GeoLocationException("No location provider available", null, 2, null);
                }
                CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                AtomicInteger atomicInteger = new AtomicInteger(arrayList2.size());
                AtomicReference atomicReference = new AtomicReference(null);
                ArrayList arrayList3 = arrayList2;
                GeoLocationServiceWrapper geoLocationServiceWrapper2 = GeoLocationServiceWrapper.this;
                ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
                Iterator it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    AtomicInteger atomicInteger2 = atomicInteger;
                    ArrayList arrayList5 = arrayList4;
                    arrayList5.add(BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new GeoLocationServiceWrapper$awaitLocationRacingProviders$2$jobs$1$1(completableDeferredCompletableDeferred$default, geoLocationServiceWrapper2, (String) it2.next(), atomicReference, atomicInteger2, null), 3, null));
                    arrayList4 = arrayList5;
                    atomicInteger = atomicInteger2;
                }
                AtomicInteger atomicInteger3 = atomicInteger;
                ArrayList arrayList6 = arrayList4;
                try {
                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(arrayList2);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(completableDeferredCompletableDeferred$default);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(atomicInteger3);
                    this.L$4 = SpillingKt.nullOutSpilledVariable(atomicReference);
                    this.L$5 = arrayList6;
                    this.label = 1;
                    objAwait = completableDeferredCompletableDeferred$default.await(this);
                    if (objAwait == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    list = arrayList6;
                } catch (Throwable th) {
                    th = th;
                    list = arrayList6;
                    it = list.iterator();
                    while (it.hasNext()) {
                        Job.cancel$default((Job) it.next(), (CancellationException) null, 1, (Object) null);
                    }
                    throw th;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list = (List) this.L$5;
                try {
                    ResultKt.throwOnFailure(obj);
                    objAwait = obj;
                } catch (Throwable th2) {
                    th = th2;
                    it = list.iterator();
                    while (it.hasNext()) {
                        Job.cancel$default((Job) it.next(), (CancellationException) null, 1, (Object) null);
                    }
                    throw th;
                }
            }
            GeoCoordinates geoCoordinates = (GeoCoordinates) objAwait;
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                Job.cancel$default((Job) it3.next(), (CancellationException) null, 1, (Object) null);
            }
            return geoCoordinates;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object awaitLocationRacingProviders(Continuation<? super GeoCoordinates> continuation) {
        return CoroutineScopeKt.coroutineScope(new AnonymousClass2(null), continuation);
    }

    /* JADX INFO: compiled from: GeoLocationServiceWrapper.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/geoLocation/GeoLocationServiceWrapper$Companion;", "", "<init>", "()V", "LOCATION_REQUEST_TIMEOUT_MS", "", "LAST_KNOWN_MAX_AGE_MS", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object awaitLocationFromProvider(final String str, Continuation<? super GeoCoordinates> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        final CancellationSignal cancellationSignal = new CancellationSignal();
        cancellableContinuationImpl2.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: com.cccis.cccone.xrfmobile.services.geoLocation.GeoLocationServiceWrapper$awaitLocationFromProvider$2$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                invoke2(th);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th) {
                cancellationSignal.cancel();
            }
        });
        LocationManagerCompat.getCurrentLocation(getLocationManager(), str, cancellationSignal, ContextCompat.getMainExecutor(this.context), (Consumer<Location>) new Consumer() { // from class: com.cccis.cccone.xrfmobile.services.geoLocation.GeoLocationServiceWrapper$awaitLocationFromProvider$2$2
            @Override // androidx.core.util.Consumer
            public final void accept(Location location) {
                if (cancellableContinuationImpl2.isActive()) {
                    CancellableContinuation<GeoCoordinates> cancellableContinuation = cancellableContinuationImpl2;
                    if (location == null) {
                        Result.Companion companion = Result.INSTANCE;
                        cancellableContinuation.resumeWith(Result.m12054constructorimpl(ResultKt.createFailure(new GeoLocationException("Location provider '" + str + "' returned no fix.", null, 2, null))));
                        return;
                    }
                    Result.Companion companion2 = Result.INSTANCE;
                    cancellableContinuation.resumeWith(Result.m12054constructorimpl(new GeoCoordinates(location.getLatitude(), location.getLongitude())));
                }
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
