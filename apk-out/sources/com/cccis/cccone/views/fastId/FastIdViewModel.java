package com.cccis.cccone.views.fastId;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.p002domainobjects.RepairFacility;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.services.workfile.WorkfileErrorKt;
import com.cccis.cccone.services.workfile.WorkfileMetaData;
import com.cccis.cccone.services.workfile.WorkfileService;
import com.cccis.framework.core.common.exceptions.CCCBusinessLogicException;
import com.cccis.framework.core.common.objectmodel.Function1;
import com.cccis.framework.core.common.ui.ViewModel;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: FastIdViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010\rR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/cccis/cccone/views/fastId/FastIdViewModel;", "Lcom/cccis/framework/core/common/ui/ViewModel;", "", "workfileService", "Lcom/cccis/cccone/services/workfile/WorkfileService;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "<init>", "(Lcom/cccis/cccone/services/workfile/WorkfileService;Lcom/cccis/cccone/app/AppViewModel;)V", "decodeFastIdAsync", "Lcom/cccis/cccone/domainobjects/WorkFile;", "workfileId", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FastIdViewModel extends ViewModel<Object> {
    public static final int $stable = 8;
    private final AppViewModel appViewModel;
    private final WorkfileService workfileService;

    @Inject
    public FastIdViewModel(WorkfileService workfileService, AppViewModel appViewModel) {
        Intrinsics.checkNotNullParameter(workfileService, "workfileService");
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        this.workfileService = workfileService;
        this.appViewModel = appViewModel;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.fastId.FastIdViewModel$decodeFastIdAsync$2, reason: invalid class name */
    /* JADX INFO: compiled from: FastIdViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/domainobjects/WorkFile;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.fastId.FastIdViewModel$decodeFastIdAsync$2", f = "FastIdViewModel.kt", i = {}, l = {27}, m = "invokeSuspend", n = {}, nl = {31}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super WorkFile>, Object> {
        final /* synthetic */ long $workfileId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(long j, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$workfileId = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FastIdViewModel.this.new AnonymousClass2(this.$workfileId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super WorkFile> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws CCCBusinessLogicException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                WorkfileService workfileService = FastIdViewModel.this.workfileService;
                long j = this.$workfileId;
                final FastIdViewModel fastIdViewModel = FastIdViewModel.this;
                this.label = 1;
                obj = workfileService.downloadWorkfileAsync(j, new Function1() { // from class: com.cccis.cccone.views.fastId.FastIdViewModel$decodeFastIdAsync$2$$ExternalSyntheticLambda0
                    @Override // com.cccis.framework.core.common.objectmodel.Function1
                    public final Object invoke(Object obj2) {
                        return FastIdViewModel.AnonymousClass2.invokeSuspend$lambda$0(fastIdViewModel, (WorkFile) obj2);
                    }
                }, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            WorkFile workFile = (WorkFile) obj;
            RepairFacility selectedRepairFacility = FastIdViewModel.this.appViewModel.getSelectedRepairFacility();
            if (Intrinsics.areEqual(selectedRepairFacility != null ? Boxing.boxInt(selectedRepairFacility.id) : null, workFile != null ? Boxing.boxInt(workFile.repairFacilityID) : null)) {
                return workFile;
            }
            throw new CCCBusinessLogicException(WorkfileErrorKt.WORKFILE_LOCATION_ERROR_MESSAGE, null, 0, 6, null);
        }

        static final WorkfileMetaData invokeSuspend$lambda$0(FastIdViewModel fastIdViewModel, WorkFile workFile) {
            Intrinsics.checkNotNull(workFile);
            return new WorkfileMetaData(workFile, fastIdViewModel.appViewModel.isUserTechnician());
        }
    }

    public final Object decodeFastIdAsync(long j, Continuation<? super WorkFile> continuation) {
        return BuildersKt.withContext(Dispatchers.getDefault(), new AnonymousClass2(j, null), continuation);
    }
}
