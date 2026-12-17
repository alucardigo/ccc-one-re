package com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList;

import com.cccis.cccone.rfmobilex.parts.invoicing.viewModel.InvoiceSearchResultViewModel;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.ktor.http.LinkHeader;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDate;

/* JADX INFO: compiled from: InvoiceListViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\bHÆ\u0003J/\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0006HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceList/InvoiceGroup;", "", FirebaseAnalytics.Param.ITEMS, "", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/viewModel/InvoiceSearchResultViewModel;", LinkHeader.Parameters.Title, "", "groupBy", "Lkotlinx/datetime/LocalDate;", "<init>", "(Ljava/util/List;Ljava/lang/String;Lkotlinx/datetime/LocalDate;)V", "getItems", "()Ljava/util/List;", "getTitle", "()Ljava/lang/String;", "getGroupBy", "()Lkotlinx/datetime/LocalDate;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class InvoiceGroup {
    private final LocalDate groupBy;
    private final List<InvoiceSearchResultViewModel> items;
    private final String title;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InvoiceGroup copy$default(InvoiceGroup invoiceGroup, List list, String str, LocalDate localDate, int i, Object obj) {
        if ((i & 1) != 0) {
            list = invoiceGroup.items;
        }
        if ((i & 2) != 0) {
            str = invoiceGroup.title;
        }
        if ((i & 4) != 0) {
            localDate = invoiceGroup.groupBy;
        }
        return invoiceGroup.copy(list, str, localDate);
    }

    public final List<InvoiceSearchResultViewModel> component1() {
        return this.items;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LocalDate getGroupBy() {
        return this.groupBy;
    }

    public final InvoiceGroup copy(List<InvoiceSearchResultViewModel> items, String title, LocalDate groupBy) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(title, "title");
        return new InvoiceGroup(items, title, groupBy);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InvoiceGroup)) {
            return false;
        }
        InvoiceGroup invoiceGroup = (InvoiceGroup) other;
        return Intrinsics.areEqual(this.items, invoiceGroup.items) && Intrinsics.areEqual(this.title, invoiceGroup.title) && Intrinsics.areEqual(this.groupBy, invoiceGroup.groupBy);
    }

    public int hashCode() {
        int iHashCode = ((this.items.hashCode() * 31) + this.title.hashCode()) * 31;
        LocalDate localDate = this.groupBy;
        return iHashCode + (localDate == null ? 0 : localDate.hashCode());
    }

    public String toString() {
        return "InvoiceGroup(items=" + this.items + ", title=" + this.title + ", groupBy=" + this.groupBy + ")";
    }

    public InvoiceGroup(List<InvoiceSearchResultViewModel> items, String title, LocalDate localDate) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(title, "title");
        this.items = items;
        this.title = title;
        this.groupBy = localDate;
    }

    public final List<InvoiceSearchResultViewModel> getItems() {
        return this.items;
    }

    public final String getTitle() {
        return this.title;
    }

    public final LocalDate getGroupBy() {
        return this.groupBy;
    }
}
