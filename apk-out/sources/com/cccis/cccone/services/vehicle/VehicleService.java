package com.cccis.cccone.services.vehicle;

import com.cccis.cccone.app.net.EstimatingApiProvider;
import com.cccis.cccone.p002domainobjects.vehicle.StandardVehicle;
import com.cccis.cccone.p002domainobjects.vehicle.StandardVehicleResponse;
import com.cccis.framework.core.common.exceptions.CCCBusinessLogicException;
import com.cccis.framework.core.common.exceptions.CCCException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: IVehicleService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010\fJ\u001e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0096@¢\u0006\u0002\u0010\u0012R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/cccis/cccone/services/vehicle/VehicleService;", "Lcom/cccis/cccone/services/vehicle/IVehicleService;", "estimatingApiProvider", "Lcom/cccis/cccone/app/net/EstimatingApiProvider;", "<init>", "(Lcom/cccis/cccone/app/net/EstimatingApiProvider;)V", "vehicleApi", "Lcom/cccis/cccone/services/vehicle/VehicleApi;", "getStandardVehicle", "Lcom/cccis/cccone/domainobjects/vehicle/StandardVehicle;", "standardVehicleId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getStandardVehicles", "Lcom/cccis/cccone/domainobjects/vehicle/StandardVehicleResponse;", "vin", "enableBuildSheet", "", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VehicleService implements IVehicleService {
    public static final int $stable = 8;
    private final VehicleApi vehicleApi;

    public VehicleService(EstimatingApiProvider estimatingApiProvider) {
        Intrinsics.checkNotNullParameter(estimatingApiProvider, "estimatingApiProvider");
        this.vehicleApi = estimatingApiProvider.provideVehicleApi();
    }

    @Override // com.cccis.cccone.services.vehicle.IVehicleService
    public Object getStandardVehicle(String str, Continuation<? super StandardVehicle> continuation) throws CCCBusinessLogicException {
        String str2 = str;
        if (str2 == null || str2.length() == 0) {
            throw new CCCBusinessLogicException("Unable to get standard vehicle because cccRefID is null or empty", null, 0, 6, null);
        }
        return VehicleApi.getStandardVehicle$default(this.vehicleApi, 0, str, continuation, 1, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.vehicle.VehicleService$getStandardVehicles$2, reason: invalid class name */
    /* JADX INFO: compiled from: IVehicleService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/domainobjects/vehicle/StandardVehicleResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.vehicle.VehicleService$getStandardVehicles$2", f = "IVehicleService.kt", i = {}, l = {35}, m = "invokeSuspend", n = {}, nl = {37}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super StandardVehicleResponse>, Object> {
        final /* synthetic */ boolean $enableBuildSheet;
        final /* synthetic */ String $vin;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, boolean z, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$vin = str;
            this.$enableBuildSheet = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VehicleService.this.new AnonymousClass2(this.$vin, this.$enableBuildSheet, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super StandardVehicleResponse> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws CCCException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = VehicleApi.getStandardVehicles$default(VehicleService.this.vehicleApi, 0, this.$vin, String.valueOf(this.$enableBuildSheet), null, null, null, this, 57, null);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            StandardVehicleResponse standardVehicleResponse = (StandardVehicleResponse) obj;
            if (!standardVehicleResponse.getStandardVehicles().isEmpty()) {
                return standardVehicleResponse;
            }
            throw new CCCException("No standard vehicles found for vin: " + this.$vin + " from VehicleService", null, 2, null);
        }
    }

    @Override // com.cccis.cccone.services.vehicle.IVehicleService
    public Object getStandardVehicles(String str, boolean z, Continuation<? super StandardVehicleResponse> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(str, z, null), continuation);
    }
}
