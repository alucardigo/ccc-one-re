package com.cccis.cccone.xrfmobile.services.geoLocation;

import com.cccis.cccone.xrfmobile.services.location.LocationPermissionStatus;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ForegroundLocationPermissionRequester.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0010B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00012\u001c\u0010\t\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\n¢\u0006\u0002\u0010\rJ\u000e\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0001J\u0010\u0010\t\u001a\u0004\u0018\u00010\fH\u0086@¢\u0006\u0002\u0010\u000fR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/geoLocation/ForegroundLocationPermissionRequester;", "", "<init>", "()V", "registration", "Lcom/cccis/cccone/xrfmobile/services/geoLocation/ForegroundLocationPermissionRequester$Registration;", "publish", "", "owner", "request", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lcom/cccis/cccone/xrfmobile/services/location/LocationPermissionStatus;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "clear", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Registration", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ForegroundLocationPermissionRequester {
    private static volatile Registration registration;
    public static final ForegroundLocationPermissionRequester INSTANCE = new ForegroundLocationPermissionRequester();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: ForegroundLocationPermissionRequester.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u001c\u0010\u0003\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0001HÆ\u0003J$\u0010\u000f\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004HÆ\u0003¢\u0006\u0002\u0010\fJ8\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\u001e\b\u0002\u0010\u0003\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR)\u0010\u0003\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/geoLocation/ForegroundLocationPermissionRequester$Registration;", "", "owner", "request", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lcom/cccis/cccone/xrfmobile/services/location/LocationPermissionStatus;", "<init>", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "getOwner", "()Ljava/lang/Object;", "getRequest", "()Lkotlin/jvm/functions/Function1;", "Lkotlin/jvm/functions/Function1;", "component1", "component2", "copy", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Lcom/cccis/cccone/xrfmobile/services/geoLocation/ForegroundLocationPermissionRequester$Registration;", "equals", "", "other", "hashCode", "", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    private static final /* data */ class Registration {
        private final Object owner;
        private final Function1<Continuation<? super LocationPermissionStatus>, Object> request;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Registration copy$default(Registration registration, Object obj, Function1 function1, int i, Object obj2) {
            if ((i & 1) != 0) {
                obj = registration.owner;
            }
            if ((i & 2) != 0) {
                function1 = registration.request;
            }
            return registration.copy(obj, function1);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Object getOwner() {
            return this.owner;
        }

        public final Function1<Continuation<? super LocationPermissionStatus>, Object> component2() {
            return this.request;
        }

        public final Registration copy(Object owner, Function1<? super Continuation<? super LocationPermissionStatus>, ? extends Object> request) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            Intrinsics.checkNotNullParameter(request, "request");
            return new Registration(owner, request);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Registration)) {
                return false;
            }
            Registration registration = (Registration) other;
            return Intrinsics.areEqual(this.owner, registration.owner) && Intrinsics.areEqual(this.request, registration.request);
        }

        public int hashCode() {
            return (this.owner.hashCode() * 31) + this.request.hashCode();
        }

        public String toString() {
            return "Registration(owner=" + this.owner + ", request=" + this.request + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Registration(Object owner, Function1<? super Continuation<? super LocationPermissionStatus>, ? extends Object> request) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            Intrinsics.checkNotNullParameter(request, "request");
            this.owner = owner;
            this.request = request;
        }

        public final Object getOwner() {
            return this.owner;
        }

        public final Function1<Continuation<? super LocationPermissionStatus>, Object> getRequest() {
            return this.request;
        }
    }

    private ForegroundLocationPermissionRequester() {
    }

    public final void publish(Object owner, Function1<? super Continuation<? super LocationPermissionStatus>, ? extends Object> request) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(request, "request");
        registration = new Registration(owner, request);
    }

    public final void clear(Object owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Registration registration2 = registration;
        if ((registration2 != null ? registration2.getOwner() : null) == owner) {
            registration = null;
        }
    }

    public final Object request(Continuation<? super LocationPermissionStatus> continuation) {
        Function1<Continuation<? super LocationPermissionStatus>, Object> request;
        Registration registration2 = registration;
        if (registration2 == null || (request = registration2.getRequest()) == null) {
            return null;
        }
        Object objInvoke = request.invoke(continuation);
        return objInvoke == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInvoke : (LocationPermissionStatus) objInvoke;
    }
}
