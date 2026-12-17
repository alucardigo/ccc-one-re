package com.cccis.cccone.services.diagnostics.mock;

import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: NetworkStateWatcher.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0015\u001a\u00020\u0006H\u0002J\u000e\u0010\u0016\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\u0017J\u0006\u0010\u0018\u001a\u00020\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/cccis/cccone/services/diagnostics/mock/NetworkStateWatcher;", "", "networkConnectivityService", "Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "onNetworkStateChanged", "Lkotlin/Function1;", "Lcom/cccis/cccone/services/diagnostics/mock/NetworkConnectionState;", "", "<init>", "(Lcom/cccis/framework/core/android/net/NetworkConnectivityService;Lkotlin/jvm/functions/Function1;)V", "getNetworkConnectivityService", "()Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "getOnNetworkStateChanged", "()Lkotlin/jvm/functions/Function1;", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "", "getActive", "()Z", "setActive", "(Z)V", "connectionState", "getNetworkConnectivity", "startMonitoring", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "stopMonitoring", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NetworkStateWatcher {
    public static final int $stable = 8;
    private boolean active;
    private NetworkConnectionState connectionState;
    private final NetworkConnectivityService networkConnectivityService;
    private final Function1<NetworkConnectionState, Unit> onNetworkStateChanged;

    /* JADX WARN: Multi-variable type inference failed */
    public NetworkStateWatcher(NetworkConnectivityService networkConnectivityService, Function1<? super NetworkConnectionState, Unit> onNetworkStateChanged) {
        Intrinsics.checkNotNullParameter(networkConnectivityService, "networkConnectivityService");
        Intrinsics.checkNotNullParameter(onNetworkStateChanged, "onNetworkStateChanged");
        this.networkConnectivityService = networkConnectivityService;
        this.onNetworkStateChanged = onNetworkStateChanged;
    }

    public final NetworkConnectivityService getNetworkConnectivityService() {
        return this.networkConnectivityService;
    }

    public final Function1<NetworkConnectionState, Unit> getOnNetworkStateChanged() {
        return this.onNetworkStateChanged;
    }

    public final boolean getActive() {
        return this.active;
    }

    public final void setActive(boolean z) {
        this.active = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NetworkConnectionState getNetworkConnectivity() {
        return this.networkConnectivityService.isDeviceOnline() ? NetworkConnectionState.Online : NetworkConnectionState.Offline;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.diagnostics.mock.NetworkStateWatcher$startMonitoring$2, reason: invalid class name */
    /* JADX INFO: compiled from: NetworkStateWatcher.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.diagnostics.mock.NetworkStateWatcher$startMonitoring$2", f = "NetworkStateWatcher.kt", i = {0}, l = {29}, m = "invokeSuspend", n = {"currentState"}, nl = {31}, s = {"L$0"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NetworkStateWatcher.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                NetworkStateWatcher.this.setActive(true);
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            while (NetworkStateWatcher.this.getActive()) {
                NetworkConnectionState networkConnectivity = NetworkStateWatcher.this.getNetworkConnectivity();
                if (NetworkStateWatcher.this.connectionState != networkConnectivity) {
                    NetworkStateWatcher.this.getOnNetworkStateChanged().invoke(networkConnectivity);
                    NetworkStateWatcher.this.connectionState = networkConnectivity;
                }
                this.L$0 = SpillingKt.nullOutSpilledVariable(networkConnectivity);
                this.label = 1;
                if (DelayKt.delay(10L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    public final Object startMonitoring(Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getDefault(), new AnonymousClass2(null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final void stopMonitoring() {
        this.active = false;
    }
}
