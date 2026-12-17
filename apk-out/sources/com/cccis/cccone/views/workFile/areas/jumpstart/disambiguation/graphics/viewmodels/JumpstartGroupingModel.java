package com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.viewmodels;

import com.cccis.cccone.views.workFile.areas.common.bottomSheet.BottomSheetPickerItem;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JumpstartGroupingModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\n\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000e\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u000bJ\f\u0010)\u001a\b\u0012\u0004\u0012\u00020*0\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010!\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u000b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006+"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/viewmodels/JumpstartGroupingModel;", "", "id", "", "name", "groupTag", "", "sortOrder", "", "subgroups", "", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/viewmodels/JumpstartSubgroupModel;", "parent", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/viewmodels/GraphicsGroupSelectViewModel;", "isSelected", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;ISLjava/util/List;Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/viewmodels/GraphicsGroupSelectViewModel;Z)V", "getId", "()Ljava/lang/String;", "getName", "getGroupTag", "()I", "getSortOrder", "()S", "getSubgroups", "()Ljava/util/List;", "getParent", "()Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/viewmodels/GraphicsGroupSelectViewModel;", "()Z", "setSelected", "(Z)V", "value", "selectedSubgroup", "getSelectedSubgroup", "()Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/viewmodels/JumpstartSubgroupModel;", "setSelectedSubgroup", "(Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/viewmodels/JumpstartSubgroupModel;)V", "updateSubgroupSelections", "", "newSelection", "toSubgroupBottomSheetPickerItem", "Lcom/cccis/cccone/views/workFile/areas/common/bottomSheet/BottomSheetPickerItem;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class JumpstartGroupingModel {
    public static final int $stable = 8;
    private final int groupTag;
    private final String id;
    private boolean isSelected;
    private final String name;
    private final GraphicsGroupSelectViewModel parent;
    private JumpstartSubgroupModel selectedSubgroup;
    private final short sortOrder;
    private final List<JumpstartSubgroupModel> subgroups;

    public JumpstartGroupingModel(String id, String name, int i, short s, List<JumpstartSubgroupModel> subgroups, GraphicsGroupSelectViewModel parent, boolean z) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(subgroups, "subgroups");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.id = id;
        this.name = name;
        this.groupTag = i;
        this.sortOrder = s;
        this.subgroups = subgroups;
        this.parent = parent;
        this.isSelected = z;
        for (JumpstartSubgroupModel jumpstartSubgroupModel : subgroups) {
            if (jumpstartSubgroupModel.getIsSelected()) {
                this.selectedSubgroup = jumpstartSubgroupModel;
                CollectionsKt.sortedWith(this.subgroups, new Comparator() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.viewmodels.JumpstartGroupingModel$special$$inlined$sortedBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues(Short.valueOf(((JumpstartSubgroupModel) t).getSortOrder()), Short.valueOf(((JumpstartSubgroupModel) t2).getSortOrder()));
                    }
                });
                return;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public /* synthetic */ JumpstartGroupingModel(String str, String str2, int i, short s, List list, GraphicsGroupSelectViewModel graphicsGroupSelectViewModel, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, i, s, list, graphicsGroupSelectViewModel, (i2 & 64) != 0 ? false : z);
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final int getGroupTag() {
        return this.groupTag;
    }

    public final short getSortOrder() {
        return this.sortOrder;
    }

    public final List<JumpstartSubgroupModel> getSubgroups() {
        return this.subgroups;
    }

    public final GraphicsGroupSelectViewModel getParent() {
        return this.parent;
    }

    /* JADX INFO: renamed from: isSelected, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    public final void setSelected(boolean z) {
        this.isSelected = z;
    }

    public final JumpstartSubgroupModel getSelectedSubgroup() {
        return this.selectedSubgroup;
    }

    public final void setSelectedSubgroup(JumpstartSubgroupModel value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.selectedSubgroup = value;
        this.parent.updateSelectedSubgroupFlow(value);
    }

    public final void updateSubgroupSelections(JumpstartSubgroupModel newSelection) {
        Intrinsics.checkNotNullParameter(newSelection, "newSelection");
        for (JumpstartSubgroupModel jumpstartSubgroupModel : this.subgroups) {
            jumpstartSubgroupModel.setSelected(Intrinsics.areEqual(jumpstartSubgroupModel.getId(), newSelection.getId()));
        }
        if (Intrinsics.areEqual(this.selectedSubgroup.getId(), newSelection.getId())) {
            return;
        }
        setSelectedSubgroup(newSelection);
    }

    public final List<BottomSheetPickerItem> toSubgroupBottomSheetPickerItem() {
        List<JumpstartSubgroupModel> list = this.subgroups;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (JumpstartSubgroupModel jumpstartSubgroupModel : list) {
            arrayList.add(new BottomSheetPickerItem(jumpstartSubgroupModel.getTag(), jumpstartSubgroupModel.getName(), jumpstartSubgroupModel));
        }
        return arrayList;
    }
}
