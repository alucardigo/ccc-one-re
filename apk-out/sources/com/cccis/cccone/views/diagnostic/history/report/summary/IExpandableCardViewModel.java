package com.cccis.cccone.views.diagnostic.history.report.summary;

import kotlin.Metadata;

/* JADX INFO: compiled from: IExpandableCardViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\n\u001a\u00020\u000bH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004R\u0018\u0010\u0005\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0005\u0010\u0004\"\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0004¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/diagnostic/history/report/summary/IExpandableCardViewModel;", "", "isExpandable", "", "()Z", "isExpanded", "setExpanded", "(Z)V", "hasContent", "getHasContent", "onExpanderPressed", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IExpandableCardViewModel {
    boolean getHasContent();

    boolean isExpandable();

    boolean isExpanded();

    void onExpanderPressed();

    void setExpanded(boolean z);
}
