package com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments;

import androidx.core.app.NotificationCompat;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.GetRefurbsResponse;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.vehicle.Refurb;
import com.cccis.cccone.rfmobilex.tlvaluation.service.ITLValuationService;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TLValuationRefurbishmentsModelFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\"\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0086@¢\u0006\u0002\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/refurbishments/TLValuationRefurbishmentsModelFactory;", "", NotificationCompat.CATEGORY_SERVICE, "Lcom/cccis/cccone/rfmobilex/tlvaluation/service/ITLValuationService;", "<init>", "(Lcom/cccis/cccone/rfmobilex/tlvaluation/service/ITLValuationService;)V", "createInstance", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/refurbishments/TLValuationRefurbishmentsModel;", "isReadOnly", "", "vehicleTypeCode", "", "(ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TLValuationRefurbishmentsModelFactory {
    private final ITLValuationService service;

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.TLValuationRefurbishmentsModelFactory$createInstance$1, reason: invalid class name */
    /* JADX INFO: compiled from: TLValuationRefurbishmentsModelFactory.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.TLValuationRefurbishmentsModelFactory", f = "TLValuationRefurbishmentsModelFactory.kt", i = {0, 0}, l = {19}, m = "createInstance", n = {"vehicleTypeCode", "isReadOnly"}, nl = {20}, s = {"L$0", "Z$0"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TLValuationRefurbishmentsModelFactory.this.createInstance(false, null, this);
        }
    }

    public TLValuationRefurbishmentsModelFactory(ITLValuationService service) {
        Intrinsics.checkNotNullParameter(service, "service");
        this.service = service;
    }

    public static /* synthetic */ Object createInstance$default(TLValuationRefurbishmentsModelFactory tLValuationRefurbishmentsModelFactory, boolean z, String str, Continuation continuation, int i, Object obj) throws Exception {
        if ((i & 2) != 0) {
            str = null;
        }
        return tLValuationRefurbishmentsModelFactory.createInstance(z, str, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object createInstance(boolean z, String str, Continuation<? super TLValuationRefurbishmentsModel> continuation) throws Exception {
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
        Object refurbishments = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(refurbishments);
            ITLValuationService iTLValuationService = this.service;
            anonymousClass1.L$0 = str;
            anonymousClass1.Z$0 = z;
            anonymousClass1.label = 1;
            refurbishments = iTLValuationService.getRefurbishments(anonymousClass1);
            if (refurbishments == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z = anonymousClass1.Z$0;
            str = (String) anonymousClass1.L$0;
            ResultKt.throwOnFailure(refurbishments);
        }
        TLValuationRefurbishmentsModel.Companion companion = TLValuationRefurbishmentsModel.INSTANCE;
        List<Refurb> refurbList = ((GetRefurbsResponse) refurbishments).getRefurbList();
        if (refurbList == null) {
            refurbList = CollectionsKt.emptyList();
        }
        return companion.fromRefurbs(refurbList, z, str);
    }
}
