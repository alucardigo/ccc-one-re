package com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems;

import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import sdk.pendo.io.network.responses.AuthTokenErrorResponse;

/* JADX INFO: compiled from: InvoiceItemsViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/FinishInvoicePromptType;", "", "<init>", "()V", "FinishLater", "VarianceDetected", "MissingParts", "FinishError", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/FinishInvoicePromptType$FinishError;", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/FinishInvoicePromptType$FinishLater;", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/FinishInvoicePromptType$MissingParts;", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/FinishInvoicePromptType$VarianceDetected;", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class FinishInvoicePromptType {
    public /* synthetic */ FinishInvoicePromptType(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: InvoiceItemsViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/FinishInvoicePromptType$FinishLater;", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/FinishInvoicePromptType;", "<init>", "()V", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class FinishLater extends FinishInvoicePromptType {
        public static final FinishLater INSTANCE = new FinishLater();

        private FinishLater() {
            super(null);
        }
    }

    private FinishInvoicePromptType() {
    }

    /* JADX INFO: compiled from: InvoiceItemsViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/FinishInvoicePromptType$VarianceDetected;", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/FinishInvoicePromptType;", "<init>", "()V", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class VarianceDetected extends FinishInvoicePromptType {
        public static final VarianceDetected INSTANCE = new VarianceDetected();

        private VarianceDetected() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: InvoiceItemsViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/FinishInvoicePromptType$MissingParts;", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/FinishInvoicePromptType;", "<init>", "()V", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class MissingParts extends FinishInvoicePromptType {
        public static final MissingParts INSTANCE = new MissingParts();

        private MissingParts() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: InvoiceItemsViewModel.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/FinishInvoicePromptType$FinishError;", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/FinishInvoicePromptType;", LinkHeader.Parameters.Title, "", AuthTokenErrorResponse.AUTHTOKEN_ERROR_MESSAGE, "dismissButtonTitle", "allowDelete", "", "allowEdit", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V", "getTitle", "()Ljava/lang/String;", "getErrorMessage", "getDismissButtonTitle", "getAllowDelete", "()Z", "getAllowEdit", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class FinishError extends FinishInvoicePromptType {
        private final boolean allowDelete;
        private final boolean allowEdit;
        private final String dismissButtonTitle;
        private final String errorMessage;
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FinishError(String title, String errorMessage, String dismissButtonTitle, boolean z, boolean z2) {
            super(null);
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            Intrinsics.checkNotNullParameter(dismissButtonTitle, "dismissButtonTitle");
            this.title = title;
            this.errorMessage = errorMessage;
            this.dismissButtonTitle = dismissButtonTitle;
            this.allowDelete = z;
            this.allowEdit = z2;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getErrorMessage() {
            return this.errorMessage;
        }

        public /* synthetic */ FinishError(String str, String str2, String str3, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i & 4) != 0 ? "CANCEL" : str3, z, z2);
        }

        public final String getDismissButtonTitle() {
            return this.dismissButtonTitle;
        }

        public final boolean getAllowDelete() {
            return this.allowDelete;
        }

        public final boolean getAllowEdit() {
            return this.allowEdit;
        }
    }
}
