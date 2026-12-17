package com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.viewmodels;

import android.content.res.AssetManager;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.SVGRestApi;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.svg.SVGCache;
import com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.svg.SVGModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: GraphicsPageModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B1\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dJ\u000e\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u0010R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001e\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0010@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006 "}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/viewmodels/GraphicsPageModel;", "", "svgModels", "", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/svg/SVGModel;", "svgCache", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/svg/SVGCache;", "assetManager", "Landroid/content/res/AssetManager;", "svgRestApi", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/SVGRestApi;", "<init>", "(Ljava/util/List;Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/svg/SVGCache;Landroid/content/res/AssetManager;Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/SVGRestApi;)V", "getSvgModels", "()Ljava/util/List;", "value", "", "selectedIndex", "setSelectedIndex", "(I)V", "_selectedIndexFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "selectedIndexFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getSelectedIndexFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "updatePageFromClickedGroups", "", "sub", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/viewmodels/JumpstartSubgroupModel;", "swipeToPage", "page", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GraphicsPageModel {
    public static final int $stable = 8;
    private MutableStateFlow<Integer> _selectedIndexFlow;
    private int selectedIndex;
    private final List<SVGModel> svgModels;

    public GraphicsPageModel(List<SVGModel> svgModels, SVGCache svgCache, AssetManager assetManager, SVGRestApi svgRestApi) {
        Intrinsics.checkNotNullParameter(svgModels, "svgModels");
        Intrinsics.checkNotNullParameter(svgCache, "svgCache");
        Intrinsics.checkNotNullParameter(svgRestApi, "svgRestApi");
        this.svgModels = svgModels;
        this._selectedIndexFlow = StateFlowKt.MutableStateFlow(0);
        for (SVGModel sVGModel : svgModels) {
            sVGModel.setSvgCache(svgCache);
            sVGModel.setAssetManager(assetManager);
            sVGModel.setSvgRestApi(svgRestApi);
        }
    }

    public /* synthetic */ GraphicsPageModel(List list, SVGCache sVGCache, AssetManager assetManager, SVGRestApi sVGRestApi, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, sVGCache, (i & 4) != 0 ? null : assetManager, sVGRestApi);
    }

    public final List<SVGModel> getSvgModels() {
        return this.svgModels;
    }

    private final void setSelectedIndex(int i) {
        this.selectedIndex = i;
        this._selectedIndexFlow.setValue(Integer.valueOf(i));
    }

    public final StateFlow<Integer> getSelectedIndexFlow() {
        return this._selectedIndexFlow;
    }

    public final void updatePageFromClickedGroups(JumpstartSubgroupModel sub) {
        Intrinsics.checkNotNullParameter(sub, "sub");
        int size = this.svgModels.size();
        for (int i = 0; i < size; i++) {
            SVGModel svgModel = sub.getSvgModel();
            if (Intrinsics.areEqual(svgModel != null ? svgModel.getSvgId() : null, this.svgModels.get(i).getSvgId())) {
                setSelectedIndex(i);
            }
        }
    }

    public final void swipeToPage(int page) {
        setSelectedIndex(page);
    }
}
