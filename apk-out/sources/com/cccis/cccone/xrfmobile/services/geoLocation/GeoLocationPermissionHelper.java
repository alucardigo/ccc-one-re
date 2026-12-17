package com.cccis.cccone.xrfmobile.services.geoLocation;

import android.app.Activity;
import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.cccis.cccone.xrfmobile.services.location.LocationPermissionStatus;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: GeoLocationPermissionHelper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u0013\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u0014J\u0006\u0010\u0015\u001a\u00020\u000bJ\u0010\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u0017H\u0002J\u000e\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u0017R\u001c\u0010\u0004\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/geoLocation/GeoLocationPermissionHelper;", "", "<init>", "()V", "launcher", "Landroidx/activity/result/ActivityResultLauncher;", "", "", "permissionCallback", "Lkotlin/Function1;", "Lcom/cccis/cccone/xrfmobile/services/location/LocationPermissionStatus;", "", "activity", "Landroidx/activity/ComponentActivity;", "hasRegistered", "", "requestMutex", "Lkotlinx/coroutines/sync/Mutex;", "register", "requestPermission", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unregister", "hasLocationPermission", "Landroid/app/Activity;", "shouldShowRationale", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GeoLocationPermissionHelper {

    @Deprecated
    public static final String TRACE_PREFIX = "GeoLocationPermission:";
    private ComponentActivity activity;
    private boolean hasRegistered;
    private ActivityResultLauncher<String[]> launcher;
    private Function1<? super LocationPermissionStatus, Unit> permissionCallback;
    private final Mutex requestMutex = MutexKt.Mutex$default(false, 1, null);
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.cccis.cccone.xrfmobile.services.geoLocation.GeoLocationPermissionHelper$requestPermission$1, reason: invalid class name */
    /* JADX INFO: compiled from: GeoLocationPermissionHelper.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.xrfmobile.services.geoLocation.GeoLocationPermissionHelper", f = "GeoLocationPermissionHelper.kt", i = {0, 0, 1, 1, 1}, l = {187, 86}, m = "requestPermission", n = {"$this$withLock_u24default$iv", "$i$f$withLock", "$this$withLock_u24default$iv", "$i$f$withLock", "$i$a$-withLock$default-GeoLocationPermissionHelper$requestPermission$2"}, nl = {188, 138}, s = {"L$0", "I$0", "L$0", "I$0", "I$1"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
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
            return GeoLocationPermissionHelper.this.requestPermission(this);
        }
    }

    public final void register(ComponentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.hasRegistered = true;
        this.activity = activity;
        this.launcher = activity.registerForActivityResult(new ActivityResultContracts.RequestMultiplePermissions(), new ActivityResultCallback() { // from class: com.cccis.cccone.xrfmobile.services.geoLocation.GeoLocationPermissionHelper$$ExternalSyntheticLambda0
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                GeoLocationPermissionHelper.register$lambda$0(this.f$0, (Map) obj);
            }
        });
    }

    static final void register$lambda$0(GeoLocationPermissionHelper geoLocationPermissionHelper, Map permissions) {
        LocationPermissionStatus locationPermissionStatus;
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        boolean zAreEqual = Intrinsics.areEqual(permissions.get("android.permission.ACCESS_FINE_LOCATION"), (Object) true);
        boolean zAreEqual2 = Intrinsics.areEqual(permissions.get("android.permission.ACCESS_COARSE_LOCATION"), (Object) true);
        if (zAreEqual || zAreEqual2) {
            locationPermissionStatus = LocationPermissionStatus.Granted;
        } else {
            locationPermissionStatus = LocationPermissionStatus.Denied;
        }
        Function1<? super LocationPermissionStatus, Unit> function1 = geoLocationPermissionHelper.permissionCallback;
        geoLocationPermissionHelper.permissionCallback = null;
        if (function1 != null) {
            function1.invoke(locationPermissionStatus);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object requestPermission(Continuation<? super LocationPermissionStatus> continuation) {
        AnonymousClass1 anonymousClass1;
        Mutex mutex;
        int i;
        Throwable th;
        Mutex mutex2;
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                mutex = this.requestMutex;
                anonymousClass1.L$0 = mutex;
                anonymousClass1.I$0 = 0;
                anonymousClass1.label = 1;
                if (mutex.lock(null, anonymousClass1) != coroutine_suspended) {
                    i = 0;
                }
                return coroutine_suspended;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i3 = anonymousClass1.I$1;
                int i4 = anonymousClass1.I$0;
                mutex2 = (Mutex) anonymousClass1.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    LocationPermissionStatus locationPermissionStatus = (LocationPermissionStatus) obj;
                    mutex2.unlock(null);
                    return locationPermissionStatus;
                } catch (Throwable th2) {
                    th = th2;
                    mutex2.unlock(null);
                    throw th;
                }
            }
            i = anonymousClass1.I$0;
            Mutex mutex3 = (Mutex) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            mutex = mutex3;
            MainCoroutineDispatcher immediate = Dispatchers.getMain().getImmediate();
            GeoLocationPermissionHelper$requestPermission$2$1 geoLocationPermissionHelper$requestPermission$2$1 = new GeoLocationPermissionHelper$requestPermission$2$1(this, null);
            anonymousClass1.L$0 = mutex;
            anonymousClass1.I$0 = i;
            anonymousClass1.I$1 = 0;
            anonymousClass1.label = 2;
            Object objWithContext = BuildersKt.withContext(immediate, geoLocationPermissionHelper$requestPermission$2$1, anonymousClass1);
            if (objWithContext != coroutine_suspended) {
                Mutex mutex4 = mutex;
                obj = objWithContext;
                mutex2 = mutex4;
                LocationPermissionStatus locationPermissionStatus2 = (LocationPermissionStatus) obj;
                mutex2.unlock(null);
                return locationPermissionStatus2;
            }
            return coroutine_suspended;
        } catch (Throwable th3) {
            Mutex mutex5 = mutex;
            th = th3;
            mutex2 = mutex5;
            mutex2.unlock(null);
            throw th;
        }
    }

    public final void unregister() {
        ActivityResultLauncher<String[]> activityResultLauncher = this.launcher;
        if (activityResultLauncher != null) {
            activityResultLauncher.unregister();
        }
        this.launcher = null;
        this.activity = null;
        this.hasRegistered = false;
        Function1<? super LocationPermissionStatus, Unit> function1 = this.permissionCallback;
        this.permissionCallback = null;
        if (function1 != null) {
            TracerKt.getTracerX().traceInfo("GeoLocationPermission: branch=unregister-in-flight; Activity destroyed with a permission request still in flight; resolving as NotDetermined");
            function1.invoke(LocationPermissionStatus.NotDetermined);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean hasLocationPermission(Activity activity) {
        Activity activity2 = activity;
        return ContextCompat.checkSelfPermission(activity2, "android.permission.ACCESS_FINE_LOCATION") == 0 || ContextCompat.checkSelfPermission(activity2, "android.permission.ACCESS_COARSE_LOCATION") == 0;
    }

    public final boolean shouldShowRationale(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return ActivityCompat.shouldShowRequestPermissionRationale(activity, "android.permission.ACCESS_FINE_LOCATION");
    }

    /* JADX INFO: compiled from: GeoLocationPermissionHelper.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/geoLocation/GeoLocationPermissionHelper$Companion;", "", "<init>", "()V", "TRACE_PREFIX", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
