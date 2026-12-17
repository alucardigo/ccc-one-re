package com.cccis.cccone.app.ui.compose.component;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: CCCTabBarViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0004J\u000e\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0004J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0004HÂ\u0003J#\u0010\u001d\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001J\u0014\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010!\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\"\u001a\u00020#HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\r¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000f¨\u0006$"}, d2 = {"Lcom/cccis/cccone/app/ui/compose/component/CCCTabBarViewModel;", "", "tabs", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "Lcom/cccis/cccone/app/ui/compose/component/CCCTabViewModel;", "selectedTab", "<init>", "(Landroidx/compose/runtime/snapshots/SnapshotStateList;Lcom/cccis/cccone/app/ui/compose/component/CCCTabViewModel;)V", "getTabs", "()Landroidx/compose/runtime/snapshots/SnapshotStateList;", "_currentlySelectedTabFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "currentlySelectedTabFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getCurrentlySelectedTabFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "_currentTabsFlow", "currentTabsFlow", "getCurrentTabsFlow", "updateSelectedTab", "", "newSelectedTab", "addTab", "tab", "findIndexFromTabId", "", "id", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CCCTabBarViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<SnapshotStateList<CCCTabViewModel>> _currentTabsFlow;
    private final MutableStateFlow<CCCTabViewModel> _currentlySelectedTabFlow;
    private final StateFlow<SnapshotStateList<CCCTabViewModel>> currentTabsFlow;
    private final StateFlow<CCCTabViewModel> currentlySelectedTabFlow;
    private CCCTabViewModel selectedTab;
    private final SnapshotStateList<CCCTabViewModel> tabs;

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final CCCTabViewModel getSelectedTab() {
        return this.selectedTab;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CCCTabBarViewModel copy$default(CCCTabBarViewModel cCCTabBarViewModel, SnapshotStateList snapshotStateList, CCCTabViewModel cCCTabViewModel, int i, Object obj) {
        if ((i & 1) != 0) {
            snapshotStateList = cCCTabBarViewModel.tabs;
        }
        if ((i & 2) != 0) {
            cCCTabViewModel = cCCTabBarViewModel.selectedTab;
        }
        return cCCTabBarViewModel.copy(snapshotStateList, cCCTabViewModel);
    }

    public final SnapshotStateList<CCCTabViewModel> component1() {
        return this.tabs;
    }

    public final CCCTabBarViewModel copy(SnapshotStateList<CCCTabViewModel> tabs, CCCTabViewModel selectedTab) {
        Intrinsics.checkNotNullParameter(tabs, "tabs");
        Intrinsics.checkNotNullParameter(selectedTab, "selectedTab");
        return new CCCTabBarViewModel(tabs, selectedTab);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CCCTabBarViewModel)) {
            return false;
        }
        CCCTabBarViewModel cCCTabBarViewModel = (CCCTabBarViewModel) other;
        return Intrinsics.areEqual(this.tabs, cCCTabBarViewModel.tabs) && Intrinsics.areEqual(this.selectedTab, cCCTabBarViewModel.selectedTab);
    }

    public int hashCode() {
        return (this.tabs.hashCode() * 31) + this.selectedTab.hashCode();
    }

    public String toString() {
        return "CCCTabBarViewModel(tabs=" + this.tabs + ", selectedTab=" + this.selectedTab + ")";
    }

    public CCCTabBarViewModel(SnapshotStateList<CCCTabViewModel> tabs, CCCTabViewModel selectedTab) {
        Intrinsics.checkNotNullParameter(tabs, "tabs");
        Intrinsics.checkNotNullParameter(selectedTab, "selectedTab");
        this.tabs = tabs;
        this.selectedTab = selectedTab;
        this.selectedTab.selectTab();
        MutableStateFlow<CCCTabViewModel> MutableStateFlow = StateFlowKt.MutableStateFlow(this.selectedTab);
        this._currentlySelectedTabFlow = MutableStateFlow;
        this.currentlySelectedTabFlow = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow<SnapshotStateList<CCCTabViewModel>> MutableStateFlow2 = StateFlowKt.MutableStateFlow(tabs);
        this._currentTabsFlow = MutableStateFlow2;
        this.currentTabsFlow = FlowKt.asStateFlow(MutableStateFlow2);
    }

    public final SnapshotStateList<CCCTabViewModel> getTabs() {
        return this.tabs;
    }

    public final StateFlow<CCCTabViewModel> getCurrentlySelectedTabFlow() {
        return this.currentlySelectedTabFlow;
    }

    public final StateFlow<SnapshotStateList<CCCTabViewModel>> getCurrentTabsFlow() {
        return this.currentTabsFlow;
    }

    public final void updateSelectedTab(CCCTabViewModel newSelectedTab) {
        Intrinsics.checkNotNullParameter(newSelectedTab, "newSelectedTab");
        if (this.selectedTab.getId() != newSelectedTab.getId()) {
            this.selectedTab.deselectTab();
            newSelectedTab.selectTab();
            this.selectedTab = newSelectedTab;
            this._currentlySelectedTabFlow.setValue(newSelectedTab);
        }
    }

    public final void addTab(CCCTabViewModel tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Iterator<CCCTabViewModel> it = this.tabs.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (it.next().getId() == tab.getId()) {
                z = true;
            }
        }
        if (!z) {
            this.tabs.add(tab);
        }
        this._currentTabsFlow.setValue(this.tabs);
    }

    public final int findIndexFromTabId(int id) {
        int size = this._currentTabsFlow.getValue().size();
        for (int i = 0; i < size; i++) {
            if (this.tabs.get(i).getId() == id) {
                return i;
            }
        }
        return 0;
    }
}
