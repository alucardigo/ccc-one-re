package com.cccis.cccone.services.accounts;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.net.OneCoreApiProvider;
import com.cccis.cccone.p002domainobjects.payroll.LaborAccount;
import com.cccis.cccone.p002domainobjects.repairer.GetLaborAccountsResponse;
import java.util.List;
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

/* JADX INFO: compiled from: ICoreLaborAccountsService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0096@¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/cccis/cccone/services/accounts/CoreLaborAccountsService;", "Lcom/cccis/cccone/services/accounts/ICoreLaborAccountsService;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "corePayrollMgmtApiProvider", "Lcom/cccis/cccone/app/net/OneCoreApiProvider;", "<init>", "(Lcom/cccis/cccone/app/AppViewModel;Lcom/cccis/cccone/app/net/OneCoreApiProvider;)V", "coreRepairerSettingApi", "Lcom/cccis/cccone/services/accounts/CoreLaborAccountsAPI;", "getLaborAccounts", "", "Lcom/cccis/cccone/domainobjects/payroll/LaborAccount;", "userId", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CoreLaborAccountsService implements ICoreLaborAccountsService {
    public static final int $stable = 8;
    private final AppViewModel appViewModel;
    private final CoreLaborAccountsAPI coreRepairerSettingApi;

    public CoreLaborAccountsService(AppViewModel appViewModel, OneCoreApiProvider corePayrollMgmtApiProvider) {
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        Intrinsics.checkNotNullParameter(corePayrollMgmtApiProvider, "corePayrollMgmtApiProvider");
        this.appViewModel = appViewModel;
        this.coreRepairerSettingApi = corePayrollMgmtApiProvider.provideCoreLaborAccountsApi();
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.accounts.CoreLaborAccountsService$getLaborAccounts$2, reason: invalid class name */
    /* JADX INFO: compiled from: ICoreLaborAccountsService.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/cccis/cccone/domainobjects/payroll/LaborAccount;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.accounts.CoreLaborAccountsService$getLaborAccounts$2", f = "ICoreLaborAccountsService.kt", i = {}, l = {30}, m = "invokeSuspend", n = {}, nl = {31}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends LaborAccount>>, Object> {
        final /* synthetic */ int $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(int i, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$userId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CoreLaborAccountsService.this.new AnonymousClass2(this.$userId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends LaborAccount>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<LaborAccount>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<LaborAccount>> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws GetLaborAccountsError {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = CoreLaborAccountsAPI.getLaborAccounts$default(CoreLaborAccountsService.this.coreRepairerSettingApi, 0, this.$userId, this, 1, null);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                GetLaborAccountsResponse getLaborAccountsResponse = (GetLaborAccountsResponse) obj;
                CoreLaborAccountsService.this.appViewModel.setLaborAccounts(getLaborAccountsResponse.getLaborAccounts());
                return getLaborAccountsResponse.getLaborAccounts();
            } catch (Throwable th) {
                throw new GetLaborAccountsError(th, "core:getLaborAccounts failed");
            }
        }
    }

    @Override // com.cccis.cccone.services.accounts.ICoreLaborAccountsService
    public Object getLaborAccounts(int i, Continuation<? super List<LaborAccount>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(i, null), continuation);
    }
}
