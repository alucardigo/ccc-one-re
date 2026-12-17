package com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.viewmodels;

import com.cccis.cccone.p002domainobjects.jumpstart.GraphicData;
import com.cccis.cccone.views.workFile.areas.common.bottomSheet.BottomSheetPickerItem;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.svg.SVGModel;
import com.cccis.framework.core.common.collections.CollectionExtensionsKt;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: GraphicsGroupSelectionModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\f\u0010)\u001a\b\u0012\u0004\u0012\u00020*0\u0003J\f\u0010+\u001a\b\u0012\u0004\u0012\u00020,0\u0003J\f\u0010-\u001a\b\u0012\u0004\u0012\u00020,0\u0003J \u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u001e2\u0006\u00101\u001a\u00020\t2\u0006\u00102\u001a\u000203H\u0016J \u00104\u001a\u00020/2\u0006\u00100\u001a\u00020\u001e2\u0006\u00105\u001a\u00020\u001a2\u0006\u00102\u001a\u000203H\u0016J\u000e\u00106\u001a\u00020/2\u0006\u00107\u001a\u00020\u001aR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\u0006R(\u0010\u000e\u001a\u0004\u0018\u00010\t2\b\u0010\r\u001a\u0004\u0018\u00010\t@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0019\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00168F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0019\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00168F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0018R\u0016\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u0016X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0018R\u0016\u0010!\u001a\u0004\u0018\u00010\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0016\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u0016X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0018R\u0016\u0010'\u001a\u0004\u0018\u00010\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010#¨\u00068"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/viewmodels/GraphicsGroupSelectViewModel;", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/viewmodels/IGraphicsGroupSelectViewModel;", "graphicsData", "", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/viewmodels/QuestionGraphicData;", "<init>", "(Ljava/util/List;)V", "groupings", "", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/viewmodels/JumpstartGroupingModel;", "getGroupings", "()Ljava/util/List;", "setGroupings", "value", "currentGrouping", "getCurrentGrouping", "()Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/viewmodels/JumpstartGroupingModel;", "setCurrentGrouping", "(Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/viewmodels/JumpstartGroupingModel;)V", "_currentGroupingFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "currentGroupingFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getCurrentGroupingFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "_selectedSubgroupFlow", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/viewmodels/JumpstartSubgroupModel;", "selectedSubgroupFlow", "getSelectedSubgroupFlow", "_selectedGroupName", "", "selectedGroupNameFlow", "getSelectedGroupNameFlow", "selectedGroupName", "getSelectedGroupName", "()Ljava/lang/String;", "_selectedSubgroupName", "selectedSubgroupNameFlow", "getSelectedSubgroupNameFlow", "selectedSubgroupName", "getSelectedSubgroupName", "getSVGModels", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/svg/SVGModel;", "toGroupBottomSheetPickerItem", "Lcom/cccis/cccone/views/workFile/areas/common/bottomSheet/BottomSheetPickerItem;", "toSubgroupBottomSheetPickerItem", "onGroupNameSelected", "", "newName", "newGroup", "isClicked", "", "onSubgroupNameSelected", "newSubgroup", "updateSelectedSubgroupFlow", "newValue", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GraphicsGroupSelectViewModel implements IGraphicsGroupSelectViewModel {
    public static final int $stable = 8;
    private MutableStateFlow<JumpstartGroupingModel> _currentGroupingFlow;
    private final MutableStateFlow<String> _selectedGroupName;
    private MutableStateFlow<JumpstartSubgroupModel> _selectedSubgroupFlow;
    private final MutableStateFlow<String> _selectedSubgroupName;
    private JumpstartGroupingModel currentGrouping;
    private List<JumpstartGroupingModel> groupings;
    private final StateFlow<String> selectedGroupNameFlow;
    private final StateFlow<String> selectedSubgroupNameFlow;

    public GraphicsGroupSelectViewModel(List<QuestionGraphicData> graphicsData) {
        Intrinsics.checkNotNullParameter(graphicsData, "graphicsData");
        this.groupings = new ArrayList();
        this._currentGroupingFlow = StateFlowKt.MutableStateFlow(null);
        this._selectedSubgroupFlow = StateFlowKt.MutableStateFlow(null);
        MutableStateFlow<String> MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._selectedGroupName = MutableStateFlow;
        this.selectedGroupNameFlow = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow<String> MutableStateFlow2 = StateFlowKt.MutableStateFlow(null);
        this._selectedSubgroupName = MutableStateFlow2;
        this.selectedSubgroupNameFlow = FlowKt.asStateFlow(MutableStateFlow2);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : graphicsData) {
            QuestionGraphicData questionGraphicData = (QuestionGraphicData) obj;
            String str = ((int) questionGraphicData.getData().getGroupId()) + "-" + ((int) questionGraphicData.getData().getGroupOrder());
            Object obj2 = linkedHashMap.get(str);
            if (obj2 == null) {
                obj2 = (List) new ArrayList();
                linkedHashMap.put(str, obj2);
            }
            ((List) obj2).add(obj);
        }
        List<List> listSortedWith = CollectionsKt.sortedWith(linkedHashMap.values(), new Comparator() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.viewmodels.GraphicsGroupSelectViewModel$special$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                GraphicData data;
                GraphicData data2;
                QuestionGraphicData questionGraphicData2 = (QuestionGraphicData) CollectionsKt.firstOrNull((List) t);
                short groupOrder = 0;
                Short shValueOf = Short.valueOf((questionGraphicData2 == null || (data2 = questionGraphicData2.getData()) == null) ? (short) 0 : data2.getGroupOrder());
                QuestionGraphicData questionGraphicData3 = (QuestionGraphicData) CollectionsKt.firstOrNull((List) t2);
                if (questionGraphicData3 != null && (data = questionGraphicData3.getData()) != null) {
                    groupOrder = data.getGroupOrder();
                }
                return ComparisonsKt.compareValues(shValueOf, Short.valueOf(groupOrder));
            }
        });
        final Ref.IntRef intRef = new Ref.IntRef();
        int i = 0;
        boolean z = true;
        for (List list : listSortedWith) {
            if (!list.isEmpty()) {
                List listCompactMap = CollectionExtensionsKt.compactMap(CollectionsKt.sortedWith(list, new Comparator() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.viewmodels.GraphicsGroupSelectViewModel$special$$inlined$sortedBy$2
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues(Short.valueOf(((QuestionGraphicData) t).getData().getSubGroupOrder()), Short.valueOf(((QuestionGraphicData) t2).getData().getSubGroupOrder()));
                    }
                }), new Function1() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.viewmodels.GraphicsGroupSelectViewModel$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return GraphicsGroupSelectViewModel._init_$lambda$3(intRef, (QuestionGraphicData) obj3);
                    }
                });
                JumpstartSubgroupModel jumpstartSubgroupModel = (JumpstartSubgroupModel) CollectionsKt.first(listCompactMap);
                jumpstartSubgroupModel.setSelected(true);
                JumpstartGroupingModel jumpstartGroupingModel = new JumpstartGroupingModel(jumpstartSubgroupModel.getGroupId(), jumpstartSubgroupModel.getGroupName(), i, jumpstartSubgroupModel.getGroupSortOrder(), listCompactMap, this, z);
                if (z) {
                    setCurrentGrouping(jumpstartGroupingModel);
                    GraphicsGroupSelectViewModel graphicsGroupSelectViewModel = this;
                    IGraphicsGroupSelectViewModel.onGroupNameSelected$default(graphicsGroupSelectViewModel, jumpstartGroupingModel.getName(), jumpstartGroupingModel, false, 4, null);
                    JumpstartGroupingModel jumpstartGroupingModel2 = this.currentGrouping;
                    Intrinsics.checkNotNull(jumpstartGroupingModel2);
                    for (JumpstartSubgroupModel jumpstartSubgroupModel2 : jumpstartGroupingModel2.getSubgroups()) {
                        if (jumpstartSubgroupModel2.getIsSelected()) {
                            IGraphicsGroupSelectViewModel.onSubgroupNameSelected$default(graphicsGroupSelectViewModel, jumpstartSubgroupModel2.getName(), jumpstartSubgroupModel2, false, 4, null);
                        }
                    }
                    z = false;
                }
                this.groupings.add(jumpstartGroupingModel);
                i++;
            }
        }
    }

    public final List<JumpstartGroupingModel> getGroupings() {
        return this.groupings;
    }

    public final void setGroupings(List<JumpstartGroupingModel> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.groupings = list;
    }

    public final JumpstartGroupingModel getCurrentGrouping() {
        return this.currentGrouping;
    }

    public final void setCurrentGrouping(JumpstartGroupingModel jumpstartGroupingModel) {
        this.currentGrouping = jumpstartGroupingModel;
        this._currentGroupingFlow.setValue(jumpstartGroupingModel);
    }

    public final StateFlow<JumpstartGroupingModel> getCurrentGroupingFlow() {
        return this._currentGroupingFlow;
    }

    public final StateFlow<JumpstartSubgroupModel> getSelectedSubgroupFlow() {
        return this._selectedSubgroupFlow;
    }

    @Override // com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.viewmodels.IGraphicsGroupSelectViewModel
    public StateFlow<String> getSelectedGroupNameFlow() {
        return this.selectedGroupNameFlow;
    }

    @Override // com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.viewmodels.IGraphicsGroupSelectViewModel
    public String getSelectedGroupName() {
        return getSelectedGroupNameFlow().getValue();
    }

    @Override // com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.viewmodels.IGraphicsGroupSelectViewModel
    public StateFlow<String> getSelectedSubgroupNameFlow() {
        return this.selectedSubgroupNameFlow;
    }

    @Override // com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.viewmodels.IGraphicsGroupSelectViewModel
    public String getSelectedSubgroupName() {
        return getSelectedSubgroupNameFlow().getValue();
    }

    static final JumpstartSubgroupModel _init_$lambda$3(Ref.IntRef intRef, QuestionGraphicData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        JumpstartSubgroupModel subgroupModel = GraphicsGroupSelectionModelKt.toSubgroupModel(it, false, intRef.element);
        intRef.element++;
        return subgroupModel;
    }

    public final List<SVGModel> getSVGModels() {
        Object next;
        String svgId;
        ArrayList arrayList = new ArrayList();
        Iterator<JumpstartGroupingModel> it = this.groupings.iterator();
        while (it.hasNext()) {
            Iterator<JumpstartSubgroupModel> it2 = it.next().getSubgroups().iterator();
            while (it2.hasNext()) {
                SVGModel svgModel = it2.next().getSvgModel();
                if (svgModel != null) {
                    Iterator it3 = arrayList.iterator();
                    do {
                        if (!it3.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it3.next();
                        svgId = ((SVGModel) next).getSvgId();
                        if (svgId == null) {
                            svgId = "";
                        }
                    } while (!Intrinsics.areEqual(svgId, svgModel.getSvgId()));
                    if (((SVGModel) next) == null) {
                        arrayList.add(svgModel);
                    }
                }
            }
        }
        return arrayList;
    }

    public final List<BottomSheetPickerItem> toGroupBottomSheetPickerItem() {
        List<JumpstartGroupingModel> list = this.groupings;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (JumpstartGroupingModel jumpstartGroupingModel : list) {
            arrayList.add(new BottomSheetPickerItem(jumpstartGroupingModel.getGroupTag(), jumpstartGroupingModel.getName(), jumpstartGroupingModel));
        }
        return arrayList;
    }

    public final List<BottomSheetPickerItem> toSubgroupBottomSheetPickerItem() {
        List<BottomSheetPickerItem> subgroupBottomSheetPickerItem;
        JumpstartGroupingModel jumpstartGroupingModel = this.currentGrouping;
        return (jumpstartGroupingModel == null || (subgroupBottomSheetPickerItem = jumpstartGroupingModel.toSubgroupBottomSheetPickerItem()) == null) ? CollectionsKt.emptyList() : subgroupBottomSheetPickerItem;
    }

    @Override // com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.viewmodels.IGraphicsGroupSelectViewModel
    public void onGroupNameSelected(String newName, JumpstartGroupingModel newGroup, boolean isClicked) {
        Intrinsics.checkNotNullParameter(newName, "newName");
        Intrinsics.checkNotNullParameter(newGroup, "newGroup");
        if (Intrinsics.areEqual(newName, getSelectedGroupNameFlow().getValue())) {
            return;
        }
        this._selectedGroupName.setValue(newName);
        if (isClicked) {
            for (JumpstartGroupingModel jumpstartGroupingModel : this.groupings) {
                if (Intrinsics.areEqual(jumpstartGroupingModel.getId(), newGroup.getId())) {
                    JumpstartGroupingModel jumpstartGroupingModel2 = this.currentGrouping;
                    if (!Intrinsics.areEqual(jumpstartGroupingModel2 != null ? jumpstartGroupingModel2.getId() : null, newGroup.getId())) {
                        setCurrentGrouping(jumpstartGroupingModel);
                    }
                }
            }
        }
    }

    @Override // com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.viewmodels.IGraphicsGroupSelectViewModel
    public void onSubgroupNameSelected(String newName, JumpstartSubgroupModel newSubgroup, boolean isClicked) {
        JumpstartGroupingModel jumpstartGroupingModel;
        Intrinsics.checkNotNullParameter(newName, "newName");
        Intrinsics.checkNotNullParameter(newSubgroup, "newSubgroup");
        if (Intrinsics.areEqual(newName, getSelectedSubgroupNameFlow().getValue())) {
            return;
        }
        this._selectedSubgroupName.setValue(newName);
        if (!isClicked || (jumpstartGroupingModel = this.currentGrouping) == null) {
            return;
        }
        jumpstartGroupingModel.updateSubgroupSelections(newSubgroup);
    }

    public final void updateSelectedSubgroupFlow(JumpstartSubgroupModel newValue) {
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        this._selectedSubgroupFlow.setValue(newValue);
    }
}
