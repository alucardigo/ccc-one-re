package com.cccis.cccone.p002domainobjects;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProtectedWorkfileSearchResult.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/domainobjects/ProtectedWorkfileSearchResults;", "Lcom/cccis/cccone/domainobjects/WorkfileSearchResults;", "searchResults", "", "Lcom/cccis/cccone/domainobjects/ProtectedWorkfileSearchResult;", "<init>", "(Ljava/util/List;)V", "getSearchResults", "()Ljava/util/List;", "Companion", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ProtectedWorkfileSearchResults extends WorkfileSearchResults {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final List<ProtectedWorkfileSearchResult> searchResults;

    public ProtectedWorkfileSearchResults(List<ProtectedWorkfileSearchResult> searchResults) {
        Intrinsics.checkNotNullParameter(searchResults, "searchResults");
        this.searchResults = searchResults;
    }

    @Override // com.cccis.cccone.p002domainobjects.WorkfileSearchResults
    public List<ProtectedWorkfileSearchResult> getSearchResults() {
        return this.searchResults;
    }

    /* JADX INFO: compiled from: ProtectedWorkfileSearchResult.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/domainobjects/ProtectedWorkfileSearchResults$Companion;", "", "<init>", "()V", "create", "Lcom/cccis/cccone/domainobjects/ProtectedWorkfileSearchResults;", "results", "Lcom/cccis/cccone/domainobjects/WorkfileSearchResults;", "hidePII", "", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ProtectedWorkfileSearchResults create(WorkfileSearchResults results, boolean hidePII) {
            Intrinsics.checkNotNullParameter(results, "results");
            ProtectedWorkfileSearchResult.Factory factory = new ProtectedWorkfileSearchResult.Factory(hidePII);
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = results.getSearchResults().iterator();
            while (it.hasNext()) {
                arrayList.add(factory.create((WorkfileSearchResult) it.next()));
            }
            return new ProtectedWorkfileSearchResults(arrayList);
        }
    }
}
