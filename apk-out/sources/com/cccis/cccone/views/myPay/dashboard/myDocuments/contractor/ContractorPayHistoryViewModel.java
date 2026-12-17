package com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor;

import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.p002domainobjects.payroll.PayStatement;
import com.cccis.cccone.p002domainobjects.payroll.PayStatementsResponse;
import com.cccis.cccone.services.payroll.IHRPayrollManagementService;
import com.cccis.cccone.services.payroll.PayrollManagementServiceError;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.caching.SecureFileSystemCache;
import com.cccis.framework.core.common.exceptions.CCCBusinessLogicException;
import com.cccis.framework.core.common.system.Guid;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: ContractorPayHistoryViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000e\u0010)\u001a\b\u0012\u0004\u0012\u00020$0#H\u0002J\u0006\u0010*\u001a\u00020+J\u0006\u0010,\u001a\u00020+J\u0010\u0010-\u001a\u00020+2\u0006\u0010.\u001a\u00020/H\u0002J\u0012\u00100\u001a\u00020+2\n\u00101\u001a\u000602j\u0002`3J\u0018\u00104\u001a\u0004\u0018\u00010/2\u0006\u00105\u001a\u00020$H\u0086@¢\u0006\u0002\u00106J\u0012\u00107\u001a\u00020+2\n\u00101\u001a\u000602j\u0002`3R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0013@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00130\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00130\u001a8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u001e\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0013@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b\u001e\u0010\u0016R\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00130\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00130\u001a8F¢\u0006\u0006\u001a\u0004\b!\u0010\u001cR\u0014\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0#0\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0'0\u001a8F¢\u0006\u0006\u001a\u0004\b(\u0010\u001c¨\u00068"}, d2 = {"Lcom/cccis/cccone/views/myPay/dashboard/myDocuments/contractor/ContractorPayHistoryViewModel;", "Landroidx/lifecycle/ViewModel;", "response", "Lcom/cccis/cccone/domainobjects/payroll/PayStatementsResponse;", "appVM", "Lcom/cccis/cccone/app/AppViewModel;", "payrollService", "Lcom/cccis/cccone/services/payroll/IHRPayrollManagementService;", "appDialog", "Lcom/cccis/framework/ui/android/ApplicationDialog;", "fsCache", "Lcom/cccis/framework/core/common/caching/SecureFileSystemCache;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "<init>", "(Lcom/cccis/cccone/domainobjects/payroll/PayStatementsResponse;Lcom/cccis/cccone/app/AppViewModel;Lcom/cccis/cccone/services/payroll/IHRPayrollManagementService;Lcom/cccis/framework/ui/android/ApplicationDialog;Lcom/cccis/framework/core/common/caching/SecureFileSystemCache;Lcom/cccis/framework/core/common/analytics/IAnalyticsService;)V", "currencyFormat", "Ljava/text/DecimalFormat;", "value", "", "hasNext", "setHasNext", "(Z)V", "_hasNextStateFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "hasNextStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getHasNextStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "hasPrevious", "setHasPrevious", "_hasPreStateFlow", "hasPreStateFlow", "getHasPreStateFlow", FirebaseAnalytics.Param.ITEMS, "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "Lcom/cccis/cccone/views/myPay/dashboard/myDocuments/contractor/ContractorPayStatementItemViewModel;", "_itemsStateFlow", "itemsStateFlow", "", "getItemsStateFlow", "createItems", "onNext", "", "onPrevious", "onLoadPage", "key", "", "onNavError", "ex", "Ljava/lang/Exception;", "Lkotlin/Exception;", "downloadPayStub", "item", "(Lcom/cccis/cccone/views/myPay/dashboard/myDocuments/contractor/ContractorPayStatementItemViewModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onDownloadPaystubError", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ContractorPayHistoryViewModel extends ViewModel {
    public static final int $stable = 8;
    private MutableStateFlow<Boolean> _hasNextStateFlow;
    private MutableStateFlow<Boolean> _hasPreStateFlow;
    private MutableStateFlow<SnapshotStateList<ContractorPayStatementItemViewModel>> _itemsStateFlow;
    private final IAnalyticsService analyticsService;
    private final ApplicationDialog appDialog;
    private final AppViewModel appVM;
    private final DecimalFormat currencyFormat;
    private final SecureFileSystemCache<?> fsCache;
    private boolean hasNext;
    private boolean hasPrevious;
    private SnapshotStateList<ContractorPayStatementItemViewModel> items;
    private final IHRPayrollManagementService payrollService;
    private PayStatementsResponse response;

    /* JADX INFO: renamed from: com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ContractorPayHistoryViewModel$downloadPayStub$1, reason: invalid class name */
    /* JADX INFO: compiled from: ContractorPayHistoryViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ContractorPayHistoryViewModel", f = "ContractorPayHistoryViewModel.kt", i = {0, 0}, l = {127}, m = "downloadPayStub", n = {"item", "guid"}, nl = {128}, s = {"L$0", "L$1"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ContractorPayHistoryViewModel.this.downloadPayStub(null, this);
        }
    }

    public ContractorPayHistoryViewModel(PayStatementsResponse response, AppViewModel appVM, IHRPayrollManagementService payrollService, ApplicationDialog appDialog, SecureFileSystemCache<?> fsCache, IAnalyticsService analyticsService) {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(appVM, "appVM");
        Intrinsics.checkNotNullParameter(payrollService, "payrollService");
        Intrinsics.checkNotNullParameter(appDialog, "appDialog");
        Intrinsics.checkNotNullParameter(fsCache, "fsCache");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        this.response = response;
        this.appVM = appVM;
        this.payrollService = payrollService;
        this.appDialog = appDialog;
        this.fsCache = fsCache;
        this.analyticsService = analyticsService;
        DecimalFormat decimalFormat = new DecimalFormat("$#,##0.00");
        decimalFormat.setMinimumFractionDigits(2);
        decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
        this.currencyFormat = decimalFormat;
        boolean z = this.response.getNextPage() != null;
        this.hasNext = z;
        this._hasNextStateFlow = StateFlowKt.MutableStateFlow(Boolean.valueOf(z));
        boolean z2 = this.response.getPreviousPage() != null;
        this.hasPrevious = z2;
        this._hasPreStateFlow = StateFlowKt.MutableStateFlow(Boolean.valueOf(z2));
        SnapshotStateList<ContractorPayStatementItemViewModel> snapshotStateListCreateItems = createItems();
        this.items = snapshotStateListCreateItems;
        this._itemsStateFlow = StateFlowKt.MutableStateFlow(snapshotStateListCreateItems);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setHasNext(boolean z) {
        this.hasNext = z;
        this._hasNextStateFlow.setValue(Boolean.valueOf(z));
    }

    public final StateFlow<Boolean> getHasNextStateFlow() {
        return this._hasNextStateFlow;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setHasPrevious(boolean z) {
        this.hasPrevious = z;
        this._hasPreStateFlow.setValue(Boolean.valueOf(z));
    }

    public final StateFlow<Boolean> getHasPreStateFlow() {
        return this._hasPreStateFlow;
    }

    public final StateFlow<List<ContractorPayStatementItemViewModel>> getItemsStateFlow() {
        return this._itemsStateFlow;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SnapshotStateList<ContractorPayStatementItemViewModel> createItems() {
        List<PayStatement> payStatements = this.response.getPayStatements();
        if (payStatements != null) {
            List<PayStatement> list = payStatements;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (PayStatement payStatement : list) {
                String payDay = payStatement.getPayDay();
                String str = this.currencyFormat.format(payStatement.getNetPay());
                if (str == null) {
                    str = "$0.00";
                }
                arrayList.add(new ContractorPayStatementItemViewModel(payDay, str, payStatement.getContractorPaymentId(), payStatement.getStatus()));
            }
            return SnapshotStateKt.toMutableStateList(arrayList);
        }
        return SnapshotStateKt.mutableStateListOf();
    }

    public final void onNext() throws PayrollManagementServiceError.GetPayStatementsError {
        this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_PAY, EventNames.EVENT_NAME_MY_PAY_PAY_HIST_PAGE, null);
        String nextPage = this.response.getNextPage();
        if (nextPage == null) {
            throw new PayrollManagementServiceError.GetPayStatementsError(new CCCBusinessLogicException("Attempting to load next page with null next page key", null, 0, 6, null), "Attempting to load next page with null next page key");
        }
        onLoadPage(nextPage);
    }

    public final void onPrevious() throws PayrollManagementServiceError.GetPayStatementsError {
        this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_PAY, EventNames.EVENT_NAME_MY_PAY_PAY_HIST_PAGE, null);
        String previousPage = this.response.getPreviousPage();
        if (previousPage == null) {
            throw new PayrollManagementServiceError.GetPayStatementsError(new CCCBusinessLogicException("Attempting to load previous page with null previous page key", null, 0, 6, null), "Attempting to load previous page with null previous page key");
        }
        onLoadPage(previousPage);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ContractorPayHistoryViewModel$onLoadPage$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ContractorPayHistoryViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.myPay.dashboard.myDocuments.contractor.ContractorPayHistoryViewModel$onLoadPage$1", f = "ContractorPayHistoryViewModel.kt", i = {}, l = {107}, m = "invokeSuspend", n = {}, nl = {108}, s = {}, v = 2)
    static final class C11001 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $key;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11001(String str, Continuation<? super C11001> continuation) {
            super(2, continuation);
            this.$key = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ContractorPayHistoryViewModel.this.new C11001(this.$key, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11001) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ContractorPayHistoryViewModel contractorPayHistoryViewModel;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ContractorPayHistoryViewModel contractorPayHistoryViewModel2 = ContractorPayHistoryViewModel.this;
                this.L$0 = contractorPayHistoryViewModel2;
                this.label = 1;
                Object payStatements = contractorPayHistoryViewModel2.payrollService.getPayStatements(ContractorPayHistoryViewModel.this.appVM.getWorkerId(), this.$key, this);
                if (payStatements == coroutine_suspended) {
                    return coroutine_suspended;
                }
                contractorPayHistoryViewModel = contractorPayHistoryViewModel2;
                obj = payStatements;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                contractorPayHistoryViewModel = (ContractorPayHistoryViewModel) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            contractorPayHistoryViewModel.response = (PayStatementsResponse) obj;
            ContractorPayHistoryViewModel contractorPayHistoryViewModel3 = ContractorPayHistoryViewModel.this;
            contractorPayHistoryViewModel3.setHasNext(contractorPayHistoryViewModel3.response.getNextPage() != null);
            ContractorPayHistoryViewModel contractorPayHistoryViewModel4 = ContractorPayHistoryViewModel.this;
            contractorPayHistoryViewModel4.setHasPrevious(contractorPayHistoryViewModel4.response.getPreviousPage() != null);
            ContractorPayHistoryViewModel.this.items.clear();
            ContractorPayHistoryViewModel.this.items.addAll(ContractorPayHistoryViewModel.this.createItems());
            return Unit.INSTANCE;
        }
    }

    private final void onLoadPage(String key) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C11001(key, null), 3, null);
    }

    public final void onNavError(Exception ex) {
        Intrinsics.checkNotNullParameter(ex, "ex");
        this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_PAY, EventNames.EVENT_NAME_MY_PAY_ERROR_HIST_PAGE, null);
        this.appDialog.displayError(ex, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object downloadPayStub(ContractorPayStatementItemViewModel contractorPayStatementItemViewModel, Continuation<? super String> continuation) {
        AnonymousClass1 anonymousClass1;
        String str;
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
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (contractorPayStatementItemViewModel.getPaymentId() == null) {
                return null;
            }
            String strNewGuid = Guid.newGuid();
            Intrinsics.checkNotNullExpressionValue(strNewGuid, "newGuid(...)");
            IHRPayrollManagementService iHRPayrollManagementService = this.payrollService;
            int workerId = this.appVM.getWorkerId();
            String paymentId = contractorPayStatementItemViewModel.getPaymentId();
            String status = contractorPayStatementItemViewModel.getStatus();
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(contractorPayStatementItemViewModel);
            anonymousClass1.L$1 = strNewGuid;
            anonymousClass1.label = 1;
            Object contractorPaystub = iHRPayrollManagementService.getContractorPaystub(workerId, paymentId, status, anonymousClass1);
            if (contractorPaystub == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = contractorPaystub;
            str = strNewGuid;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) anonymousClass1.L$1;
            ResultKt.throwOnFailure(obj);
        }
        byte[] bArr = (byte[]) obj;
        if (bArr != null) {
            SecureFileSystemCache<?> secureFileSystemCache = this.fsCache;
            Intrinsics.checkNotNull(secureFileSystemCache, "null cannot be cast to non-null type com.cccis.framework.core.common.caching.SecureFileSystemCache<kotlin.ByteArray>");
            Boxing.boxBoolean(secureFileSystemCache.put(str, bArr));
        }
        return str;
    }

    public final void onDownloadPaystubError(Exception ex) {
        Intrinsics.checkNotNullParameter(ex, "ex");
        this.appDialog.displayError(ex, "Unable to download paystub", "Download Paystub failed");
    }
}
