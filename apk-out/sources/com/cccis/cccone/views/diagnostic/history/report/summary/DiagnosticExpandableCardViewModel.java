package com.cccis.cccone.views.diagnostic.history.report.summary;

import androidx.databinding.Bindable;
import androidx.lifecycle.SavedStateHandle;
import com.cccis.framework.ui.android.base.ObservableViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DiagnosticExpandableCardViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0006\b'\u0018\u00002\u00020\u00012\u00020\u0002B-\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u001e\u001a\u00020\u001fH\u0016J\u0018\u0010 \u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u0007H\u0004J\b\u0010#\u001a\u00020\u001fH$J\b\u0010$\u001a\u00020\u0004H$R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0014\u0010\b\u001a\u00020\tX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u0014X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R&\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00078\u0017@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR&\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00078\u0017@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u001b¨\u0006%"}, d2 = {"Lcom/cccis/cccone/views/diagnostic/history/report/summary/DiagnosticExpandableCardViewModel;", "Lcom/cccis/framework/ui/android/base/ObservableViewModel;", "Lcom/cccis/cccone/views/diagnostic/history/report/summary/IExpandableCardViewModel;", "allowedVisibleFieldCount", "", "collapsedVisibleFieldCount", "isExpandedDefault", "", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "<init>", "(IIZLandroidx/lifecycle/SavedStateHandle;)V", "getAllowedVisibleFieldCount", "()I", "setAllowedVisibleFieldCount", "(I)V", "getCollapsedVisibleFieldCount", "getSavedStateHandle", "()Landroidx/lifecycle/SavedStateHandle;", "expandedStateKey", "", "getExpandedStateKey", "()Ljava/lang/String;", "value", "isExpandable", "()Z", "setExpandable", "(Z)V", "isExpanded", "setExpanded", "onExpanderPressed", "", "canMakeFieldVisible", "isValid", "expanded", "updateAllFieldsVisibility", "getVisibleFieldCount", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class DiagnosticExpandableCardViewModel extends ObservableViewModel implements IExpandableCardViewModel {
    public static final int $stable = 8;
    private int allowedVisibleFieldCount;
    private final int collapsedVisibleFieldCount;
    private final String expandedStateKey;
    private boolean isExpandable;
    private boolean isExpanded;
    private final SavedStateHandle savedStateHandle;

    protected abstract int getVisibleFieldCount();

    protected abstract void updateAllFieldsVisibility();

    public DiagnosticExpandableCardViewModel(int i, int i2, boolean z, SavedStateHandle savedStateHandle) {
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        this.allowedVisibleFieldCount = i;
        this.collapsedVisibleFieldCount = i2;
        this.savedStateHandle = savedStateHandle;
        String str = getClass().getSimpleName() + "_isExpanded";
        this.expandedStateKey = str;
        Boolean bool = (Boolean) savedStateHandle.get(str);
        this.isExpanded = bool != null ? bool.booleanValue() : z;
    }

    public /* synthetic */ DiagnosticExpandableCardViewModel(int i, int i2, boolean z, SavedStateHandle savedStateHandle, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? Integer.MAX_VALUE : i2, (i3 & 4) != 0 ? false : z, savedStateHandle);
    }

    public final int getAllowedVisibleFieldCount() {
        return this.allowedVisibleFieldCount;
    }

    public final int getCollapsedVisibleFieldCount() {
        return this.collapsedVisibleFieldCount;
    }

    protected final SavedStateHandle getSavedStateHandle() {
        return this.savedStateHandle;
    }

    public final void setAllowedVisibleFieldCount(int i) {
        this.allowedVisibleFieldCount = i;
    }

    protected final String getExpandedStateKey() {
        return this.expandedStateKey;
    }

    @Override // com.cccis.cccone.views.diagnostic.history.report.summary.IExpandableCardViewModel
    @Bindable
    /* JADX INFO: renamed from: isExpandable, reason: from getter */
    public boolean getIsExpandable() {
        return this.isExpandable;
    }

    public void setExpandable(boolean z) {
        this.isExpandable = z;
        notifyPropertyChanged(15);
    }

    @Override // com.cccis.cccone.views.diagnostic.history.report.summary.IExpandableCardViewModel
    @Bindable
    /* JADX INFO: renamed from: isExpanded, reason: from getter */
    public boolean getIsExpanded() {
        return this.isExpanded;
    }

    @Override // com.cccis.cccone.views.diagnostic.history.report.summary.IExpandableCardViewModel
    public void setExpanded(boolean z) {
        this.isExpanded = z;
        notifyPropertyChanged(16);
        updateAllFieldsVisibility();
        this.savedStateHandle.set(this.expandedStateKey, Boolean.valueOf(z));
    }

    @Override // com.cccis.cccone.views.diagnostic.history.report.summary.IExpandableCardViewModel
    public void onExpanderPressed() {
        setExpanded(!getIsExpanded());
    }

    protected final boolean canMakeFieldVisible(boolean isValid, boolean expanded) {
        if (!isValid) {
            return false;
        }
        if (!expanded) {
            this.allowedVisibleFieldCount++;
        }
        return expanded || this.allowedVisibleFieldCount <= this.collapsedVisibleFieldCount;
    }
}
