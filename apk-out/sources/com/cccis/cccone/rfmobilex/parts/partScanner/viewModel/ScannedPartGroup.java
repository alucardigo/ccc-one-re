package com.cccis.cccone.rfmobilex.parts.partScanner.viewModel;

import com.cccis.cccone.rfmobilex.parts.partScanner.model.ScannedPartModel;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.ktor.http.LinkHeader;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScannedPartsViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0006HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/partScanner/viewModel/ScannedPartGroup;", "", FirebaseAnalytics.Param.ITEMS, "", "Lcom/cccis/cccone/rfmobilex/parts/partScanner/model/ScannedPartModel;", LinkHeader.Parameters.Title, "", "groupBy", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getItems", "()Ljava/util/List;", "getTitle", "()Ljava/lang/String;", "getGroupBy", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ScannedPartGroup {
    private final String groupBy;
    private final List<ScannedPartModel> items;
    private final String title;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ScannedPartGroup copy$default(ScannedPartGroup scannedPartGroup, List list, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = scannedPartGroup.items;
        }
        if ((i & 2) != 0) {
            str = scannedPartGroup.title;
        }
        if ((i & 4) != 0) {
            str2 = scannedPartGroup.groupBy;
        }
        return scannedPartGroup.copy(list, str, str2);
    }

    public final List<ScannedPartModel> component1() {
        return this.items;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getGroupBy() {
        return this.groupBy;
    }

    public final ScannedPartGroup copy(List<ScannedPartModel> items, String title, String groupBy) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(groupBy, "groupBy");
        return new ScannedPartGroup(items, title, groupBy);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScannedPartGroup)) {
            return false;
        }
        ScannedPartGroup scannedPartGroup = (ScannedPartGroup) other;
        return Intrinsics.areEqual(this.items, scannedPartGroup.items) && Intrinsics.areEqual(this.title, scannedPartGroup.title) && Intrinsics.areEqual(this.groupBy, scannedPartGroup.groupBy);
    }

    public int hashCode() {
        return (((this.items.hashCode() * 31) + this.title.hashCode()) * 31) + this.groupBy.hashCode();
    }

    public String toString() {
        return "ScannedPartGroup(items=" + this.items + ", title=" + this.title + ", groupBy=" + this.groupBy + ")";
    }

    public ScannedPartGroup(List<ScannedPartModel> items, String title, String groupBy) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(groupBy, "groupBy");
        this.items = items;
        this.title = title;
        this.groupBy = groupBy;
    }

    public final List<ScannedPartModel> getItems() {
        return this.items;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getGroupBy() {
        return this.groupBy;
    }
}
