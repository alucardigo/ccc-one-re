package defpackage;

import com.cccis.cccone.rfmobilx.feature.common.IPhotoDownloader;
import com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase;
import com.cccis.cccone.xrfmobile.common.repairOrder.RepairOrderDetails;
import com.cccis.cccone.xrfmobile.services.attachment.IAttachmentService;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.mp.KoinPlatformTools;

/* JADX INFO: compiled from: InvoiceDetailRepairOrderDetailViewModel.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0096@¢\u0006\u0002\u0010\u0018J\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0019\u001a\u00020\u001aH\u0096@¢\u0006\u0002\u0010\u001bR\u0016\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"LInvoiceDetailRepairOrderDetailViewModel;", "Lcom/cccis/cccone/xrfmobile/common/CCCSharedViewModelBase;", "Lcom/cccis/cccone/rfmobilx/feature/common/IPhotoDownloader;", "roDetails", "Lcom/cccis/cccone/xrfmobile/common/repairOrder/RepairOrderDetails;", "<init>", "(Lcom/cccis/cccone/xrfmobile/common/repairOrder/RepairOrderDetails;)V", "_repairOrderDetails", "Lkotlinx/coroutines/flow/MutableStateFlow;", "repairOrderDetails", "Lkotlinx/coroutines/flow/StateFlow;", "getRepairOrderDetails", "()Lkotlinx/coroutines/flow/StateFlow;", "attachmentService", "Lcom/cccis/cccone/xrfmobile/services/attachment/IAttachmentService;", "getAttachmentService", "()Lcom/cccis/cccone/xrfmobile/services/attachment/IAttachmentService;", "attachmentService$delegate", "Lkotlin/Lazy;", "onValueChanged", "", "value", "downloadPhoto", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "guid", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InvoiceDetailRepairOrderDetailViewModel extends CCCSharedViewModelBase implements IPhotoDownloader {
    private final MutableStateFlow<RepairOrderDetails> _repairOrderDetails;

    /* JADX INFO: renamed from: attachmentService$delegate, reason: from kotlin metadata */
    private final Lazy attachmentService;
    private final StateFlow<RepairOrderDetails> repairOrderDetails;

    /* JADX WARN: Multi-variable type inference failed */
    public InvoiceDetailRepairOrderDetailViewModel(RepairOrderDetails repairOrderDetails) {
        MutableStateFlow<RepairOrderDetails> MutableStateFlow = StateFlowKt.MutableStateFlow(repairOrderDetails);
        this._repairOrderDetails = MutableStateFlow;
        this.repairOrderDetails = FlowKt.asStateFlow(MutableStateFlow);
        final InvoiceDetailRepairOrderDetailViewModel invoiceDetailRepairOrderDetailViewModel = this;
        LazyThreadSafetyMode lazyThreadSafetyModeDefaultLazyMode = KoinPlatformTools.INSTANCE.defaultLazyMode();
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.attachmentService = LazyKt.lazy(lazyThreadSafetyModeDefaultLazyMode, (Function0) new Function0<IAttachmentService>() { // from class: InvoiceDetailRepairOrderDetailViewModel$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r3v2, types: [com.cccis.cccone.xrfmobile.services.attachment.IAttachmentService, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final IAttachmentService invoke() {
                Scope rootScope;
                KoinComponent koinComponent = invoiceDetailRepairOrderDetailViewModel;
                Qualifier qualifier2 = qualifier;
                Function0<? extends ParametersHolder> function0 = objArr;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(IAttachmentService.class), qualifier2, function0);
            }
        });
    }

    public final StateFlow<RepairOrderDetails> getRepairOrderDetails() {
        return this.repairOrderDetails;
    }

    private final IAttachmentService getAttachmentService() {
        return (IAttachmentService) this.attachmentService.getValue();
    }

    public final void onValueChanged(RepairOrderDetails value) {
        this._repairOrderDetails.setValue(value != null ? RepairOrderDetails.copy$default(value, 0L, null, null, null, null, 31, null) : null);
    }

    @Override // com.cccis.cccone.rfmobilx.feature.common.IPhotoDownloader
    public Object downloadPhoto(Continuation<? super byte[]> continuation) throws Exception {
        String primaryPhotoGuid;
        RepairOrderDetails value = this.repairOrderDetails.getValue();
        if (value == null || (primaryPhotoGuid = value.getPrimaryPhotoGuid()) == null) {
            return null;
        }
        return getAttachmentService().downloadBitmap(primaryPhotoGuid, true, continuation);
    }

    @Override // com.cccis.cccone.rfmobilx.feature.common.IPhotoDownloader
    public Object downloadPhoto(String str, Continuation<? super byte[]> continuation) {
        return downloadPhoto(continuation);
    }
}
