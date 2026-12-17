package com.cccis.cccone.views.home.workfileSearch;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: WorkfileSearchListAdapter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/cccis/cccone/views/home/workfileSearch/WorkfileSearchViewType;", "", "id", "", "<init>", "(Ljava/lang/String;II)V", "getId", "()I", "SavedSearches", "TipTile", "WorkfileSearchResultItem", "WorkfileSearchResultItemHeader", "WorkfileSearchResultItemFooter", "CreateWorkfile", "NoSearchResults", "NoRecentResults", "Empty", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum WorkfileSearchViewType {
    SavedSearches(0),
    TipTile(1),
    WorkfileSearchResultItem(2),
    WorkfileSearchResultItemHeader(3),
    WorkfileSearchResultItemFooter(4),
    CreateWorkfile(5),
    NoSearchResults(6),
    NoRecentResults(7),
    Empty(8);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int id;

    public static EnumEntries<WorkfileSearchViewType> getEntries() {
        return $ENTRIES;
    }

    WorkfileSearchViewType(int i) {
        this.id = i;
    }

    public final int getId() {
        return this.id;
    }
}
