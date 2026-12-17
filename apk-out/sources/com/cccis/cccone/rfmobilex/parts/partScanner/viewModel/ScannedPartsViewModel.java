package com.cccis.cccone.rfmobilex.parts.partScanner.viewModel;

import com.cccis.cccone.rfmobilex.parts.partScanner.model.ScannedPartModel;
import com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase;
import io.ktor.http.LinkHeader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: ScannedPartsViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\rH\u0000¢\u0006\u0002\b\u0017J\u001c\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00110\f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\nR\u001a\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\f0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\f0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/partScanner/viewModel/ScannedPartsViewModel;", "Lcom/cccis/cccone/xrfmobile/common/CCCSharedViewModelBase;", "<init>", "()V", "_title", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", LinkHeader.Parameters.Title, "Lkotlinx/coroutines/flow/StateFlow;", "getTitle", "()Lkotlinx/coroutines/flow/StateFlow;", "_scannedParts", "", "Lcom/cccis/cccone/rfmobilex/parts/partScanner/model/ScannedPartModel;", "scannedParts", "getScannedParts", "_partGroups", "Lcom/cccis/cccone/rfmobilex/parts/partScanner/viewModel/ScannedPartGroup;", "partGroups", "getPartGroups", "addScannedPart", "", "item", "addScannedPart$parts", "buildPartGroups", "receivedParts", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ScannedPartsViewModel extends CCCSharedViewModelBase {
    private final MutableStateFlow<List<ScannedPartGroup>> _partGroups;
    private final MutableStateFlow<List<ScannedPartModel>> _scannedParts;
    private final MutableStateFlow<String> _title;
    private final StateFlow<List<ScannedPartGroup>> partGroups;
    private final StateFlow<List<ScannedPartModel>> scannedParts;
    private final StateFlow<String> title;

    public ScannedPartsViewModel() {
        MutableStateFlow<String> MutableStateFlow = StateFlowKt.MutableStateFlow("SCANNED PARTS");
        this._title = MutableStateFlow;
        this.title = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow<List<ScannedPartModel>> MutableStateFlow2 = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this._scannedParts = MutableStateFlow2;
        this.scannedParts = FlowKt.asStateFlow(MutableStateFlow2);
        MutableStateFlow<List<ScannedPartGroup>> MutableStateFlow3 = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this._partGroups = MutableStateFlow3;
        this.partGroups = FlowKt.asStateFlow(MutableStateFlow3);
    }

    public final StateFlow<String> getTitle() {
        return this.title;
    }

    public final StateFlow<List<ScannedPartModel>> getScannedParts() {
        return this.scannedParts;
    }

    public final StateFlow<List<ScannedPartGroup>> getPartGroups() {
        return this.partGroups;
    }

    public final void addScannedPart$parts(ScannedPartModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        MutableStateFlow<List<ScannedPartModel>> mutableStateFlow = this._scannedParts;
        mutableStateFlow.setValue(CollectionsKt.plus((Collection<? extends ScannedPartModel>) mutableStateFlow.getValue(), item));
        this._partGroups.setValue(buildPartGroups(this._scannedParts.getValue()));
        this._title.setValue("SCANNED PARTS (" + this._scannedParts.getValue().size() + ")");
    }

    private final List<ScannedPartGroup> buildPartGroups(List<ScannedPartModel> receivedParts) {
        List listSortedWith = CollectionsKt.sortedWith(receivedParts, new Comparator() { // from class: com.cccis.cccone.rfmobilex.parts.partScanner.viewModel.ScannedPartsViewModel$buildPartGroups$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((ScannedPartModel) t2).getCreatedDateTime(), ((ScannedPartModel) t).getCreatedDateTime());
            }
        });
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : listSortedWith) {
            String repairOrderNumber = ((ScannedPartModel) obj).getRepairOrderNumber();
            Object obj2 = linkedHashMap.get(repairOrderNumber);
            if (obj2 == null) {
                obj2 = (List) new ArrayList();
                linkedHashMap.put(repairOrderNumber, obj2);
            }
            ((List) obj2).add(obj);
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            arrayList.add(new ScannedPartGroup(CollectionsKt.sortedWith((List) entry.getValue(), new Comparator() { // from class: com.cccis.cccone.rfmobilex.parts.partScanner.viewModel.ScannedPartsViewModel$buildPartGroups$lambda$2$$inlined$sortedByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(((ScannedPartModel) t2).getCreatedDateTime(), ((ScannedPartModel) t).getCreatedDateTime());
                }
            }), str, str));
        }
        return arrayList;
    }
}
