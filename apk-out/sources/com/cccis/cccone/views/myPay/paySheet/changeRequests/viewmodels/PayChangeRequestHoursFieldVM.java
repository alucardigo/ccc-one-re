package com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels;

import androidx.lifecycle.ViewModelKt;
import com.cccis.cccone.views.workFile.areas.jumpstart.partUK.viewmodels.LaborHoursViewModel;
import com.google.firebase.perf.util.Constants;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: PayChangeRequestHoursFieldVM.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u0017\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0002\u0010\u0018R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestHoursFieldVM;", "Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestAmountFieldVM;", "type", "Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestFieldType;", Constants.ENABLE_DISABLE, "", "isReadOnly", "isFocused", "isRequired", "initialAmount", "", "<init>", "(Lcom/cccis/cccone/views/myPay/paySheet/changeRequests/viewmodels/PayChangeRequestFieldType;ZZZZLjava/lang/Double;)V", "laborHoursVM", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/partUK/viewmodels/LaborHoursViewModel;", "getLaborHoursVM", "()Lcom/cccis/cccone/views/workFile/areas/jumpstart/partUK/viewmodels/LaborHoursViewModel;", "hoursFormat", "Ljava/text/DecimalFormat;", "clearField", "", "formatAmountForDisplay", "", "value", "(Ljava/lang/Double;)Ljava/lang/String;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PayChangeRequestHoursFieldVM extends PayChangeRequestAmountFieldVM {
    public static final int $stable = 8;
    private final DecimalFormat hoursFormat;
    private final LaborHoursViewModel laborHoursVM;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PayChangeRequestHoursFieldVM(PayChangeRequestFieldType type, boolean z, boolean z2, boolean z3, boolean z4, Double d) {
        super(type, z, z2, z3, z4, d, null, 64, null);
        Intrinsics.checkNotNullParameter(type, "type");
        LaborHoursViewModel laborHoursViewModel = new LaborHoursViewModel();
        this.laborHoursVM = laborHoursViewModel;
        DecimalFormat decimalFormat = new DecimalFormat("#,##0.00");
        decimalFormat.setMaximumFractionDigits(2);
        decimalFormat.setMinimumFractionDigits(2);
        decimalFormat.setRoundingMode(RoundingMode.DOWN);
        this.hoursFormat = decimalFormat;
        if (d != null) {
            double dDoubleValue = d.doubleValue();
            laborHoursViewModel.initialize(String.valueOf(type.getValue()), Double.valueOf(dDoubleValue));
            setText(formatAmountForDisplay(Double.valueOf(dDoubleValue)));
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass2(null), 3, null);
    }

    public /* synthetic */ PayChangeRequestHoursFieldVM(PayChangeRequestFieldType payChangeRequestFieldType, boolean z, boolean z2, boolean z3, boolean z4, Double d, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(payChangeRequestFieldType, (i & 2) != 0 ? true : z, (i & 4) != 0 ? false : z2, (i & 8) != 0 ? false : z3, (i & 16) != 0 ? false : z4, (i & 32) != 0 ? null : d);
    }

    public final LaborHoursViewModel getLaborHoursVM() {
        return this.laborHoursVM;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestHoursFieldVM$2, reason: invalid class name */
    /* JADX INFO: compiled from: PayChangeRequestHoursFieldVM.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestHoursFieldVM$2", f = "PayChangeRequestHoursFieldVM.kt", i = {}, l = {33}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PayChangeRequestHoursFieldVM.this.new AnonymousClass2(continuation);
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
                StateFlow<Double> selectedLaborTimeFlow = PayChangeRequestHoursFieldVM.this.getLaborHoursVM().getSelectedLaborTimeFlow();
                final PayChangeRequestHoursFieldVM payChangeRequestHoursFieldVM = PayChangeRequestHoursFieldVM.this;
                this.label = 1;
                if (selectedLaborTimeFlow.collect(new FlowCollector() { // from class: com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestHoursFieldVM.2.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((Double) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(Double d, Continuation<? super Unit> continuation) {
                        payChangeRequestHoursFieldVM.setAmount(d);
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    @Override // com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestAmountFieldVM, com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestFieldVM
    public void clearField() {
        this.laborHoursVM.resetTime();
        super.clearField();
    }

    @Override // com.cccis.cccone.views.myPay.paySheet.changeRequests.viewmodels.PayChangeRequestAmountFieldVM
    protected String formatAmountForDisplay(Double value) {
        if (value == null) {
            return "";
        }
        String str = this.hoursFormat.format(value.doubleValue());
        return str == null ? "" : str;
    }
}
