package com.cccis.cccone.services.vehicleOption;

import com.cccis.cccone.app.net.EstimatingApiProvider;
import com.cccis.cccone.p002domainobjects.Vehicle;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.p002domainobjects.vehicle.StandardVehicle;
import com.cccis.cccone.p002domainobjects.vehicleOption.VehicleOptionGroup;
import com.cccis.cccone.services.estimating.IEstimatingService;
import com.cccis.cccone.services.estimating.VehicleOptionError;
import com.cccis.framework.core.common.exceptions.CCCBusinessLogicException;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: IVehicleOptionsService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0096@¢\u0006\u0002\u0010\u000fJ$\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0012H\u0082@¢\u0006\u0002\u0010\u0013JJ\u0010\u0014\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001dH\u0096@¢\u0006\u0002\u0010\u001fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/cccis/cccone/services/vehicleOption/VehicleOptionsService;", "Lcom/cccis/cccone/services/vehicleOption/IVehicleOptionsService;", "estimatingService", "Lcom/cccis/cccone/services/estimating/IEstimatingService;", "estimatingApiProvider", "Lcom/cccis/cccone/app/net/EstimatingApiProvider;", "<init>", "(Lcom/cccis/cccone/services/estimating/IEstimatingService;Lcom/cccis/cccone/app/net/EstimatingApiProvider;)V", "vehicleOptionApi", "Lcom/cccis/cccone/services/vehicleOption/VehicleOptionsApi;", "getVehicleOptions", "", "Lcom/cccis/cccone/domainobjects/vehicleOption/VehicleOptionGroup;", "vehicle", "Lcom/cccis/cccone/domainobjects/Vehicle;", "(Lcom/cccis/cccone/domainobjects/Vehicle;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getOptionGroups", "optionGroupCode", "", "(Lcom/cccis/cccone/domainobjects/Vehicle;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveSelectedOptions", "", "options", "packages", "workfile", "Lcom/cccis/cccone/domainobjects/WorkFile;", "userId", "", "repairerId", "", "repairFacilityId", "(Ljava/util/List;Ljava/util/List;Lcom/cccis/cccone/domainobjects/WorkFile;JIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VehicleOptionsService implements IVehicleOptionsService {
    public static final int $stable = 8;
    private final EstimatingApiProvider estimatingApiProvider;
    private final IEstimatingService estimatingService;
    private final VehicleOptionsApi vehicleOptionApi;

    @Inject
    public VehicleOptionsService(IEstimatingService estimatingService, EstimatingApiProvider estimatingApiProvider) {
        Intrinsics.checkNotNullParameter(estimatingService, "estimatingService");
        Intrinsics.checkNotNullParameter(estimatingApiProvider, "estimatingApiProvider");
        this.estimatingService = estimatingService;
        this.estimatingApiProvider = estimatingApiProvider;
        this.vehicleOptionApi = estimatingApiProvider.provideVehicleOptionApi();
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.vehicleOption.VehicleOptionsService$getVehicleOptions$2, reason: invalid class name */
    /* JADX INFO: compiled from: IVehicleOptionsService.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/cccis/cccone/domainobjects/vehicleOption/VehicleOptionGroup;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.vehicleOption.VehicleOptionsService$getVehicleOptions$2", f = "IVehicleOptionsService.kt", i = {1}, l = {40, 46}, m = "invokeSuspend", n = {"standardVehicle"}, nl = {39, -1}, s = {"L$0"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends VehicleOptionGroup>>, Object> {
        final /* synthetic */ Vehicle $vehicle;
        Object L$0;
        int label;
        final /* synthetic */ VehicleOptionsService this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Vehicle vehicle, VehicleOptionsService vehicleOptionsService, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$vehicle = vehicle;
            this.this$0 = vehicleOptionsService;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$vehicle, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends VehicleOptionGroup>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<VehicleOptionGroup>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<VehicleOptionGroup>> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws VehicleOptionError, CCCBusinessLogicException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String str = this.$vehicle.cccRefID;
                if (str != null && str.length() != 0) {
                    VehicleOptionsApi vehicleOptionsApi = this.this$0.vehicleOptionApi;
                    String cccRefID = this.$vehicle.cccRefID;
                    Intrinsics.checkNotNullExpressionValue(cccRefID, "cccRefID");
                    this.label = 1;
                    obj = VehicleOptionsApi.getVehicleOptions$default(vehicleOptionsApi, 0, cccRefID, this, 1, null);
                    if (obj != coroutine_suspended) {
                    }
                }
                throw new CCCBusinessLogicException("Unable to get standard vehicle because cccRefID is null or empty", null, 0, 6, null);
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            StandardVehicle standardVehicle = (StandardVehicle) obj;
            if (standardVehicle.getOptionGroupCode() == null) {
                throw new VehicleOptionError("Standard vehicle response does not have an options group code", null, 2, null);
            }
            VehicleOptionsService vehicleOptionsService = this.this$0;
            Vehicle vehicle = this.$vehicle;
            String optionGroupCode = standardVehicle.getOptionGroupCode();
            Intrinsics.checkNotNull(optionGroupCode);
            this.L$0 = SpillingKt.nullOutSpilledVariable(standardVehicle);
            this.label = 2;
            Object optionGroups = vehicleOptionsService.getOptionGroups(vehicle, optionGroupCode, this);
            return optionGroups == coroutine_suspended ? coroutine_suspended : optionGroups;
        }
    }

    @Override // com.cccis.cccone.services.vehicleOption.IVehicleOptionsService
    public Object getVehicleOptions(Vehicle vehicle, Continuation<? super List<VehicleOptionGroup>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(vehicle, this, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getOptionGroups(Vehicle vehicle, String str, Continuation<? super List<VehicleOptionGroup>> continuation) {
        String optionSetCode;
        String str2 = vehicle.optionSetCode;
        if (str2 != null && str2.length() != 0) {
            optionSetCode = vehicle.optionSetCode;
            Intrinsics.checkNotNullExpressionValue(optionSetCode, "optionSetCode");
        } else {
            String str3 = vehicle.typeCode;
            optionSetCode = (str3 == null || str3.length() == 0 || Intrinsics.areEqual(vehicle.typeCode, "C")) ? "VC" : "VT";
        }
        return VehicleOptionsApi.getVehicleOptionGroups$default(this.vehicleOptionApi, 0, optionSetCode, str, continuation, 1, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.vehicleOption.VehicleOptionsService$saveSelectedOptions$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: IVehicleOptionsService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.vehicleOption.VehicleOptionsService$saveSelectedOptions$2", f = "IVehicleOptionsService.kt", i = {}, l = {69, 71}, m = "invokeSuspend", n = {}, nl = {71, 72}, s = {}, v = 2)
    static final class C10272 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<String> $options;
        final /* synthetic */ List<String> $packages;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C10272(List<String> list, List<String> list2, Continuation<? super C10272> continuation) {
            super(2, continuation);
            this.$options = list;
            this.$packages = list2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VehicleOptionsService.this.new C10272(this.$options, this.$packages, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C10272) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0052, code lost:
        
            if (r5.this$0.estimatingService.setVehicleOptions(r5.$options, r5.$packages, r5) == r0) goto L17;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r6)
                goto L55
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1a:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L3f
            L1e:
                kotlin.ResultKt.throwOnFailure(r6)
                com.cccis.cccone.services.vehicleOption.VehicleOptionsService r6 = com.cccis.cccone.services.vehicleOption.VehicleOptionsService.this
                com.cccis.cccone.services.estimating.IEstimatingService r6 = com.cccis.cccone.services.vehicleOption.VehicleOptionsService.access$getEstimatingService$p(r6)
                boolean r6 = r6.isSessionOpen()
                if (r6 != 0) goto L3f
                com.cccis.cccone.services.vehicleOption.VehicleOptionsService r6 = com.cccis.cccone.services.vehicleOption.VehicleOptionsService.this
                com.cccis.cccone.services.estimating.IEstimatingService r6 = com.cccis.cccone.services.vehicleOption.VehicleOptionsService.access$getEstimatingService$p(r6)
                r1 = r5
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                r5.label = r3
                java.lang.Object r6 = r6.openSession(r1)
                if (r6 != r0) goto L3f
                goto L54
            L3f:
                com.cccis.cccone.services.vehicleOption.VehicleOptionsService r6 = com.cccis.cccone.services.vehicleOption.VehicleOptionsService.this
                com.cccis.cccone.services.estimating.IEstimatingService r6 = com.cccis.cccone.services.vehicleOption.VehicleOptionsService.access$getEstimatingService$p(r6)
                java.util.List<java.lang.String> r1 = r5.$options
                java.util.List<java.lang.String> r3 = r5.$packages
                r4 = r5
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                r5.label = r2
                java.lang.Object r5 = r6.setVehicleOptions(r1, r3, r4)
                if (r5 != r0) goto L55
            L54:
                return r0
            L55:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.services.vehicleOption.VehicleOptionsService.C10272.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // com.cccis.cccone.services.vehicleOption.IVehicleOptionsService
    public Object saveSelectedOptions(List<String> list, List<String> list2, WorkFile workFile, long j, int i, int i2, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C10272(list, list2, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }
}
