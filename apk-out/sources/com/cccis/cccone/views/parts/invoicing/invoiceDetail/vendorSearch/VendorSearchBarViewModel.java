package com.cccis.cccone.views.parts.invoicing.invoiceDetail.vendorSearch;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: VendorSearchBarViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0005J\u0006\u0010\u0017\u001a\u00020\u0015J\u0006\u0010\u0018\u001a\u00020\u0015J\u0006\u0010\u0019\u001a\u00020\u0015R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/cccis/cccone/views/parts/invoicing/invoiceDetail/vendorSearch/VendorSearchBarViewModel;", "", "<init>", "()V", "defaultSearchText", "", "getDefaultSearchText", "()Ljava/lang/String;", "_text", "Lkotlinx/coroutines/flow/MutableStateFlow;", "text", "Lkotlinx/coroutines/flow/StateFlow;", "getText", "()Lkotlinx/coroutines/flow/StateFlow;", "_clearEnabled", "", "clearEnabled", "getClearEnabled", "_isSearching", "isSearching", "updateSearchCriteria", "", "searchCriteria", "beginEdit", "endEdit", "onClearPressed", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VendorSearchBarViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<Boolean> _clearEnabled;
    private final MutableStateFlow<Boolean> _isSearching;
    private final MutableStateFlow<String> _text;
    private final StateFlow<Boolean> clearEnabled;
    private final String defaultSearchText = "Search vendors";
    private final StateFlow<Boolean> isSearching;
    private final StateFlow<String> text;

    public VendorSearchBarViewModel() {
        MutableStateFlow<String> MutableStateFlow = StateFlowKt.MutableStateFlow("");
        this._text = MutableStateFlow;
        this.text = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow<Boolean> MutableStateFlow2 = StateFlowKt.MutableStateFlow(false);
        this._clearEnabled = MutableStateFlow2;
        this.clearEnabled = FlowKt.asStateFlow(MutableStateFlow2);
        MutableStateFlow<Boolean> MutableStateFlow3 = StateFlowKt.MutableStateFlow(false);
        this._isSearching = MutableStateFlow3;
        this.isSearching = FlowKt.asStateFlow(MutableStateFlow3);
    }

    public final String getDefaultSearchText() {
        return this.defaultSearchText;
    }

    public final StateFlow<String> getText() {
        return this.text;
    }

    public final StateFlow<Boolean> getClearEnabled() {
        return this.clearEnabled;
    }

    public final StateFlow<Boolean> isSearching() {
        return this.isSearching;
    }

    public final void updateSearchCriteria(String searchCriteria) {
        Intrinsics.checkNotNullParameter(searchCriteria, "searchCriteria");
        this._clearEnabled.setValue(Boolean.valueOf(searchCriteria.length() > 0));
        this._text.setValue(searchCriteria);
    }

    public final void beginEdit() {
        this._isSearching.setValue(true);
    }

    public final void endEdit() {
        this._isSearching.setValue(false);
    }

    public final void onClearPressed() {
        updateSearchCriteria("");
    }
}
