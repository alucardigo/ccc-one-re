package com.cccis.cccone.views.home.workfileSearch.viewModels;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.ui.IRefreshableContent;
import com.cccis.cccone.p002domainobjects.RepairFacility;
import com.cccis.cccone.p002domainobjects.WorkfileSearchResults;
import com.cccis.cccone.services.workfile.IWorkfileSearchService;
import com.cccis.cccone.views.home.viewModels.TileViewModel;
import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import com.cccis.framework.core.common.dataTypes.ITreeNode;
import com.cccis.framework.core.common.exceptions.CCCException;
import java.util.ArrayList;
import java.util.List;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

/* JADX INFO: compiled from: WorkfileSearchBaseViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b'\u0018\u00002\u00020\u00012\u00020\u00022\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\b\u0012\u0004\u0012\u00020\u00060\u0005B\u0017\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\u0016\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0017H\u0016J\u000e\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u0019H\u0016R\u0014\u0010\u0007\u001a\u00020\bX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\t\u001a\u00020\nX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R!\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0012j\b\u0012\u0004\u0012\u00020\u0006`\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u001a"}, d2 = {"Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkfileSearchBaseViewModel;", "Lcom/cccis/cccone/views/home/viewModels/TileViewModel;", "Lcom/cccis/cccone/views/home/workfileSearch/viewModels/IWorkfileSearchBaseViewModel;", "Lcom/cccis/cccone/app/ui/IRefreshableContent;", "", "Lcom/cccis/framework/core/common/dataTypes/ITreeNode;", "Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkFileSearchItemViewModel;", "workfileSearchService", "Lcom/cccis/cccone/services/workfile/IWorkfileSearchService;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "<init>", "(Lcom/cccis/cccone/services/workfile/IWorkfileSearchService;Lcom/cccis/cccone/app/AppViewModel;)V", "getWorkfileSearchService", "()Lcom/cccis/cccone/services/workfile/IWorkfileSearchService;", "getAppViewModel", "()Lcom/cccis/cccone/app/AppViewModel;", "searchItems", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getSearchItems", "()Ljava/util/ArrayList;", "getRefreshTaskAsync", "Lkotlinx/coroutines/Deferred;", "getChildren", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class WorkfileSearchBaseViewModel extends TileViewModel implements IWorkfileSearchBaseViewModel, IRefreshableContent<Object>, ITreeNode<WorkFileSearchItemViewModel> {
    public static final int $stable = 8;
    private final AppViewModel appViewModel;
    private final ArrayList<WorkFileSearchItemViewModel> searchItems;
    private final IWorkfileSearchService workfileSearchService;

    public WorkfileSearchBaseViewModel(IWorkfileSearchService workfileSearchService, AppViewModel appViewModel) {
        Intrinsics.checkNotNullParameter(workfileSearchService, "workfileSearchService");
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        this.workfileSearchService = workfileSearchService;
        this.appViewModel = appViewModel;
        this.searchItems = new ArrayList<>();
    }

    protected final IWorkfileSearchService getWorkfileSearchService() {
        return this.workfileSearchService;
    }

    protected final AppViewModel getAppViewModel() {
        return this.appViewModel;
    }

    public final ArrayList<WorkFileSearchItemViewModel> getSearchItems() {
        return this.searchItems;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.home.workfileSearch.viewModels.WorkfileSearchBaseViewModel$getRefreshTaskAsync$1, reason: invalid class name */
    /* JADX INFO: compiled from: WorkfileSearchBaseViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/domainobjects/WorkfileSearchResults;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.home.workfileSearch.viewModels.WorkfileSearchBaseViewModel$getRefreshTaskAsync$1", f = "WorkfileSearchBaseViewModel.kt", i = {0}, l = {26}, m = "invokeSuspend", n = {"repairFacility"}, nl = {-1}, s = {"L$0"}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super WorkfileSearchResults>, Object> {
        Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WorkfileSearchBaseViewModel.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super WorkfileSearchResults> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws CCCException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            RepairFacility selectedRepairFacility = WorkfileSearchBaseViewModel.this.getAppViewModel().getSelectedRepairFacility();
            if (selectedRepairFacility == null) {
                throw new CCCException("Cannot create refreshTask because the selected RepairFacility is null", null, 2, null);
            }
            this.L$0 = SpillingKt.nullOutSpilledVariable(selectedRepairFacility);
            this.label = 1;
            Object objSearchAsync = WorkfileSearchBaseViewModel.this.getWorkfileSearchService().searchAsync(selectedRepairFacility.id, this);
            return objSearchAsync == coroutine_suspended ? coroutine_suspended : objSearchAsync;
        }
    }

    public Deferred<Object> getRefreshTaskAsync() {
        return BuildersKt__Builders_commonKt.async$default(CoroutineApplicationScope.INSTANCE.getDefaultThreadScope(), null, null, new AnonymousClass1(null), 3, null);
    }

    @Override // com.cccis.framework.core.common.dataTypes.ITreeNode
    public List<WorkFileSearchItemViewModel> getChildren() {
        return this.searchItems;
    }
}
