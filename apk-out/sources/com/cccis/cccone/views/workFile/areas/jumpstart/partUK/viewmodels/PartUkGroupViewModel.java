package com.cccis.cccone.views.workFile.areas.jumpstart.partUK.viewmodels;

import com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.IPartExpandableCardModel;
import io.ktor.http.LinkHeader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: PartUkGroupViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0006\u0010,\u001a\u00020-J\u000e\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020\u000bJ\u000e\u00100\u001a\u00020-2\u0006\u0010/\u001a\u00020\u000bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\u001a\"\u0004\b\u001b\u0010\u001cR \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010!\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0011\"\u0004\b#\u0010\u0013R\u0014\u0010$\u001a\b\u0012\u0004\u0012\u00020\b0%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020\b0'8F¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0014\u0010*\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0011¨\u00061"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/jumpstart/partUK/viewmodels/PartUkGroupViewModel;", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/partUK/views/IPartExpandableCardModel;", "name", "", "groupId", "", "groupOrder", "isExpanded", "", "partKeys", "", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/partUK/viewmodels/PartUkViewModel;", "laborHoursViewModel", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/partUK/viewmodels/LaborHoursViewModel;", "<init>", "(Ljava/lang/String;IIZLjava/util/List;Lcom/cccis/cccone/views/workFile/areas/jumpstart/partUK/viewmodels/LaborHoursViewModel;)V", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "getGroupId", "()I", "setGroupId", "(I)V", "getGroupOrder", "setGroupOrder", "()Z", "setExpanded", "(Z)V", "getPartKeys", "()Ljava/util/List;", "setPartKeys", "(Ljava/util/List;)V", "id", "getId", "setId", "_groupExpandedFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "groupExpandedFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getGroupExpandedFlow", "()Lkotlinx/coroutines/flow/StateFlow;", LinkHeader.Parameters.Title, "getTitle", "onArrowClicked", "", "closeAll", "currentItem", "resetAutoCloseAll", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PartUkGroupViewModel implements IPartExpandableCardModel {
    public static final int $stable = 8;
    private MutableStateFlow<Boolean> _groupExpandedFlow;
    private int groupId;
    private int groupOrder;
    private String id;
    private boolean isExpanded;
    private final LaborHoursViewModel laborHoursViewModel;
    private String name;
    private List<PartUkViewModel> partKeys;
    private final String title;

    public PartUkGroupViewModel(String name, int i, int i2, boolean z, List<PartUkViewModel> partKeys, LaborHoursViewModel laborHoursViewModel) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(partKeys, "partKeys");
        Intrinsics.checkNotNullParameter(laborHoursViewModel, "laborHoursViewModel");
        this.name = name;
        this.groupId = i;
        this.groupOrder = i2;
        this.isExpanded = z;
        this.partKeys = partKeys;
        this.laborHoursViewModel = laborHoursViewModel;
        this.id = name;
        this._groupExpandedFlow = StateFlowKt.MutableStateFlow(Boolean.valueOf(z));
        this.title = this.name;
        for (PartUkViewModel partUkViewModel : this.partKeys) {
            partUkViewModel.watch(partUkViewModel, this.laborHoursViewModel);
        }
    }

    public final String getName() {
        return this.name;
    }

    public final void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final int getGroupId() {
        return this.groupId;
    }

    public final void setGroupId(int i) {
        this.groupId = i;
    }

    public final int getGroupOrder() {
        return this.groupOrder;
    }

    public final void setGroupOrder(int i) {
        this.groupOrder = i;
    }

    /* JADX INFO: renamed from: isExpanded, reason: from getter */
    public final boolean getIsExpanded() {
        return this.isExpanded;
    }

    public final void setExpanded(boolean z) {
        this.isExpanded = z;
    }

    public final List<PartUkViewModel> getPartKeys() {
        return this.partKeys;
    }

    public final void setPartKeys(List<PartUkViewModel> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.partKeys = list;
    }

    public final String getId() {
        return this.id;
    }

    public final void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public final StateFlow<Boolean> getGroupExpandedFlow() {
        return this._groupExpandedFlow;
    }

    @Override // com.cccis.cccone.views.workFile.areas.jumpstart.partUK.views.IPartExpandableCardModel
    public String getTitle() {
        return this.title;
    }

    public final void onArrowClicked() {
        boolean z = !this.isExpanded;
        this.isExpanded = z;
        this._groupExpandedFlow.setValue(Boolean.valueOf(z));
    }

    public final void closeAll(PartUkViewModel currentItem) {
        Intrinsics.checkNotNullParameter(currentItem, "currentItem");
        List<PartUkViewModel> list = this.partKeys;
        ArrayList<PartUkViewModel> arrayList = new ArrayList();
        for (Object obj : list) {
            if (!Intrinsics.areEqual(((PartUkViewModel) obj).getId(), currentItem.getId())) {
                arrayList.add(obj);
            }
        }
        for (PartUkViewModel partUkViewModel : arrayList) {
            partUkViewModel.getAutoClose().setValue(false);
            partUkViewModel.getAutoClose().setValue(true);
        }
    }

    public final void resetAutoCloseAll(PartUkViewModel currentItem) {
        Intrinsics.checkNotNullParameter(currentItem, "currentItem");
        List<PartUkViewModel> list = this.partKeys;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!Intrinsics.areEqual(((PartUkViewModel) obj).getId(), currentItem.getId())) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((PartUkViewModel) it.next()).getAutoClose().setValue(false);
        }
    }
}
