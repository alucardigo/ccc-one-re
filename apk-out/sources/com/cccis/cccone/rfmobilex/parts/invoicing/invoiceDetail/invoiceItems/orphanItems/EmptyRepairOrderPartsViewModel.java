package com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.orphanItems;

import io.ktor.http.LinkHeader;
import kotlin.Metadata;

/* JADX INFO: compiled from: EmptyRepairOrderPartsViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/orphanItems/EmptyRepairOrderPartsViewModel;", "", "<init>", "()V", LinkHeader.Parameters.Title, "", "getTitle", "()Ljava/lang/String;", "message", "getMessage", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EmptyRepairOrderPartsViewModel {
    private final String title = "No Estimate Lines Available";
    private final String message = "All remaining estimate lines have already been linked to this invoice.";

    public final String getTitle() {
        return this.title;
    }

    public final String getMessage() {
        return this.message;
    }
}
