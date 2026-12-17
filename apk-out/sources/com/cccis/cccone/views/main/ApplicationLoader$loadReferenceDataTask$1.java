package com.cccis.cccone.views.main;

import com.cccis.cccone.p002domainobjects.ClientUrl;
import com.cccis.cccone.p002domainobjects.ReferenceData;
import com.cccis.cccone.p002domainobjects.ReferenceDataEntry;
import com.cccis.cccone.p002domainobjects.RepairFacility;
import com.cccis.cccone.views.repairMethods.IRepairMethodsService;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.exceptions.CCCBusinessLogicException;
import com.cccis.framework.core.common.exceptions.CCCException;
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
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ApplicationLoader.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/domainobjects/ReferenceData;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.main.ApplicationLoader$loadReferenceDataTask$1", f = "ApplicationLoader.kt", i = {0, 1, 1, 1, 1, 1}, l = {138, 149}, m = "invokeSuspend", n = {"repairFacility", "repairFacility", "refData", "it", "clientURLChanged", "$i$a$-let-ApplicationLoader$loadReferenceDataTask$1$1"}, nl = {143, 150}, s = {"L$0", "L$0", "L$1", "L$2", "I$0", "I$1"}, v = 2)
final class ApplicationLoader$loadReferenceDataTask$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ReferenceData>, Object> {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ ApplicationLoader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ApplicationLoader$loadReferenceDataTask$1(ApplicationLoader applicationLoader, Continuation<? super ApplicationLoader$loadReferenceDataTask$1> continuation) {
        super(2, continuation);
        this.this$0 = applicationLoader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ApplicationLoader$loadReferenceDataTask$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ReferenceData> continuation) {
        return ((ApplicationLoader$loadReferenceDataTask$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws CCCException {
        RepairFacility repairFacility;
        ReferenceData referenceData;
        ReferenceData referenceData2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        ?? r3 = 1;
        try {
            if (i != 0) {
                if (i == 1) {
                    repairFacility = (RepairFacility) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    referenceData2 = (ReferenceData) this.L$1;
                    ResultKt.throwOnFailure(obj);
                }
                referenceData = referenceData2;
                this.this$0.appViewModel.updateUsingReferenceData();
                Tracer.traceInfo("Finished ApplicationLoader ReferenceData Task", new Object[0]);
                return referenceData;
            }
            ResultKt.throwOnFailure(obj);
            Tracer.traceInfo("Starting ApplicationLoader ReferenceData Task...", new Object[0]);
            repairFacility = this.this$0.getRepairFacility();
            this.L$0 = SpillingKt.nullOutSpilledVariable(repairFacility);
            this.label = 1;
            obj = this.this$0.referenceDataService.getAllReferenceDataAsync(this.this$0.appViewModel.getRepairer().id, repairFacility.id, this);
            if (obj == coroutine_suspended) {
            }
            return coroutine_suspended;
            referenceData = (ReferenceData) obj;
            if (referenceData.clientUrls == null) {
                r3 = 0;
            }
            if (r3 != 0) {
                Tracer.traceDebugC("RepairMethods", "An updated version of Repair Methods script is available.", new Object[0]);
            }
            ReferenceData cachedReferenceData = this.this$0.referenceDataService.getCachedReferenceData();
            if (cachedReferenceData != null) {
                IRepairMethodsService iRepairMethodsService = this.this$0.repairMethodsService;
                ReferenceDataEntry<ClientUrl> clientUrls = cachedReferenceData.clientUrls;
                Intrinsics.checkNotNullExpressionValue(clientUrls, "clientUrls");
                this.L$0 = SpillingKt.nullOutSpilledVariable(repairFacility);
                this.L$1 = referenceData;
                this.L$2 = SpillingKt.nullOutSpilledVariable(cachedReferenceData);
                this.I$0 = r3;
                this.I$1 = 0;
                this.label = 2;
                if (iRepairMethodsService.downloadScriptFileAsync(r3, clientUrls, this) != coroutine_suspended) {
                    referenceData2 = referenceData;
                    referenceData = referenceData2;
                }
                return coroutine_suspended;
            }
            this.this$0.appViewModel.updateUsingReferenceData();
            Tracer.traceInfo("Finished ApplicationLoader ReferenceData Task", new Object[0]);
            return referenceData;
        } catch (CCCBusinessLogicException e) {
            Tracer.traceError(e, "failed to get reference data", new Object[0]);
            throw e;
        }
    }
}
