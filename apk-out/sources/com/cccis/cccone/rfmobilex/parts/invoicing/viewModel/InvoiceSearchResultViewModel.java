package com.cccis.cccone.rfmobilex.parts.invoicing.viewModel;

import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceScanStatus;
import com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase;
import com.cccis.cccone.xrfmobile.core.currency.CurrencyFormatter;
import com.cccis.cccone.xrfmobile.core.date.LocalDateTime_ExtKt;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.uuid.Uuid;
import kotlinx.datetime.LocalDateTime;

/* JADX INFO: compiled from: InvoiceSearchResultViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u008f\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\b\u00105\u001a\u00020\u0007H\u0002J\u0010\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0015J\u0010\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0015J\u0010\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0015J\t\u00109\u001a\u00020\u0007HÆ\u0003J\t\u0010:\u001a\u00020\tHÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0010\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u0010>\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010A\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0002\u0010$J\u009a\u0001\u0010B\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÆ\u0001¢\u0006\u0002\u0010CJ\u0014\u0010D\u001a\u00020+2\b\u0010E\u001a\u0004\u0018\u00010FHÖ\u0083\u0004J\n\u0010G\u001a\u00020HHÖ\u0081\u0004J\n\u0010I\u001a\u00020\u0007HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0017\u0010\u0015R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u0015\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u001f\u0010\u0015R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001aR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001aR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001aR\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\n\n\u0002\u0010%\u001a\u0004\b#\u0010$R\u0017\u0010&\u001a\u00020\u0007¢\u0006\u000e\n\u0000\u0012\u0004\b'\u0010(\u001a\u0004\b)\u0010\u001aR\u0011\u0010*\u001a\u00020+¢\u0006\b\n\u0000\u001a\u0004\b*\u0010,R\u0011\u0010-\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001aR\u0011\u0010/\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u001aR\u0011\u00101\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b2\u0010\u001aR\u0011\u00103\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\u001a¨\u0006J"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/viewModel/InvoiceSearchResultViewModel;", "Lcom/cccis/cccone/xrfmobile/common/CCCSharedViewModelBase;", "invoiceId", "", "invoiceScanId", "invoiceExtractId", "invoiceStatus", "", "createdDateTime", "Lkotlinx/datetime/LocalDateTime;", "modifiedDateTime", "receivedDate", "repairOrderId", "repairOrderNumber", "vendorName", "invoiceNumber", "invoiceTotal", "", "<init>", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Lkotlinx/datetime/LocalDateTime;Lkotlinx/datetime/LocalDateTime;Lkotlinx/datetime/LocalDateTime;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;)V", "getInvoiceId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getInvoiceScanId", "getInvoiceExtractId", "getInvoiceStatus", "()Ljava/lang/String;", "getCreatedDateTime", "()Lkotlinx/datetime/LocalDateTime;", "getModifiedDateTime", "getReceivedDate", "getRepairOrderId", "getRepairOrderNumber", "getVendorName", "getInvoiceNumber", "getInvoiceTotal", "()Ljava/lang/Double;", "Ljava/lang/Double;", "id", "getId$annotations", "()V", "getId", "isProcessing", "", "()Z", LinkHeader.Parameters.Title, "getTitle", "subTitle", "getSubTitle", "invoiceTotalFormatted", "getInvoiceTotalFormatted", "createdDateTimeFormatted", "getCreatedDateTimeFormatted", "createSubTitle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Lkotlinx/datetime/LocalDateTime;Lkotlinx/datetime/LocalDateTime;Lkotlinx/datetime/LocalDateTime;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;)Lcom/cccis/cccone/rfmobilex/parts/invoicing/viewModel/InvoiceSearchResultViewModel;", "equals", "other", "", "hashCode", "", "toString", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class InvoiceSearchResultViewModel extends CCCSharedViewModelBase {
    private final LocalDateTime createdDateTime;
    private final String createdDateTimeFormatted;
    private final String id;
    private final Long invoiceExtractId;
    private final Long invoiceId;
    private final String invoiceNumber;
    private final Long invoiceScanId;
    private final String invoiceStatus;
    private final Double invoiceTotal;
    private final boolean isProcessing;
    private final LocalDateTime modifiedDateTime;
    private final LocalDateTime receivedDate;
    private final Long repairOrderId;
    private final String repairOrderNumber;
    private final String subTitle;
    private final String title;
    private final String vendorName;

    /* JADX INFO: compiled from: InvoiceSearchResultViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[InvoiceScanStatus.values().length];
            try {
                iArr[InvoiceScanStatus.Processing.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InvoiceScanStatus.ProcessingFailed.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ InvoiceSearchResultViewModel copy$default(InvoiceSearchResultViewModel invoiceSearchResultViewModel, Long l, Long l2, Long l3, String str, LocalDateTime localDateTime, LocalDateTime localDateTime2, LocalDateTime localDateTime3, Long l4, String str2, String str3, String str4, Double d, int i, Object obj) {
        if ((i & 1) != 0) {
            l = invoiceSearchResultViewModel.invoiceId;
        }
        if ((i & 2) != 0) {
            l2 = invoiceSearchResultViewModel.invoiceScanId;
        }
        if ((i & 4) != 0) {
            l3 = invoiceSearchResultViewModel.invoiceExtractId;
        }
        if ((i & 8) != 0) {
            str = invoiceSearchResultViewModel.invoiceStatus;
        }
        if ((i & 16) != 0) {
            localDateTime = invoiceSearchResultViewModel.createdDateTime;
        }
        if ((i & 32) != 0) {
            localDateTime2 = invoiceSearchResultViewModel.modifiedDateTime;
        }
        if ((i & 64) != 0) {
            localDateTime3 = invoiceSearchResultViewModel.receivedDate;
        }
        if ((i & 128) != 0) {
            l4 = invoiceSearchResultViewModel.repairOrderId;
        }
        if ((i & 256) != 0) {
            str2 = invoiceSearchResultViewModel.repairOrderNumber;
        }
        if ((i & 512) != 0) {
            str3 = invoiceSearchResultViewModel.vendorName;
        }
        if ((i & 1024) != 0) {
            str4 = invoiceSearchResultViewModel.invoiceNumber;
        }
        if ((i & 2048) != 0) {
            d = invoiceSearchResultViewModel.invoiceTotal;
        }
        String str5 = str4;
        Double d2 = d;
        String str6 = str2;
        String str7 = str3;
        LocalDateTime localDateTime4 = localDateTime3;
        Long l5 = l4;
        LocalDateTime localDateTime5 = localDateTime;
        LocalDateTime localDateTime6 = localDateTime2;
        return invoiceSearchResultViewModel.copy(l, l2, l3, str, localDateTime5, localDateTime6, localDateTime4, l5, str6, str7, str5, d2);
    }

    public static /* synthetic */ void getId$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getInvoiceId() {
        return this.invoiceId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getVendorName() {
        return this.vendorName;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getInvoiceNumber() {
        return this.invoiceNumber;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Double getInvoiceTotal() {
        return this.invoiceTotal;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getInvoiceScanId() {
        return this.invoiceScanId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getInvoiceExtractId() {
        return this.invoiceExtractId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getInvoiceStatus() {
        return this.invoiceStatus;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LocalDateTime getCreatedDateTime() {
        return this.createdDateTime;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final LocalDateTime getModifiedDateTime() {
        return this.modifiedDateTime;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final LocalDateTime getReceivedDate() {
        return this.receivedDate;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Long getRepairOrderId() {
        return this.repairOrderId;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getRepairOrderNumber() {
        return this.repairOrderNumber;
    }

    public final InvoiceSearchResultViewModel copy(Long invoiceId, Long invoiceScanId, Long invoiceExtractId, String invoiceStatus, LocalDateTime createdDateTime, LocalDateTime modifiedDateTime, LocalDateTime receivedDate, Long repairOrderId, String repairOrderNumber, String vendorName, String invoiceNumber, Double invoiceTotal) {
        Intrinsics.checkNotNullParameter(invoiceStatus, "invoiceStatus");
        Intrinsics.checkNotNullParameter(createdDateTime, "createdDateTime");
        return new InvoiceSearchResultViewModel(invoiceId, invoiceScanId, invoiceExtractId, invoiceStatus, createdDateTime, modifiedDateTime, receivedDate, repairOrderId, repairOrderNumber, vendorName, invoiceNumber, invoiceTotal);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InvoiceSearchResultViewModel)) {
            return false;
        }
        InvoiceSearchResultViewModel invoiceSearchResultViewModel = (InvoiceSearchResultViewModel) other;
        return Intrinsics.areEqual(this.invoiceId, invoiceSearchResultViewModel.invoiceId) && Intrinsics.areEqual(this.invoiceScanId, invoiceSearchResultViewModel.invoiceScanId) && Intrinsics.areEqual(this.invoiceExtractId, invoiceSearchResultViewModel.invoiceExtractId) && Intrinsics.areEqual(this.invoiceStatus, invoiceSearchResultViewModel.invoiceStatus) && Intrinsics.areEqual(this.createdDateTime, invoiceSearchResultViewModel.createdDateTime) && Intrinsics.areEqual(this.modifiedDateTime, invoiceSearchResultViewModel.modifiedDateTime) && Intrinsics.areEqual(this.receivedDate, invoiceSearchResultViewModel.receivedDate) && Intrinsics.areEqual(this.repairOrderId, invoiceSearchResultViewModel.repairOrderId) && Intrinsics.areEqual(this.repairOrderNumber, invoiceSearchResultViewModel.repairOrderNumber) && Intrinsics.areEqual(this.vendorName, invoiceSearchResultViewModel.vendorName) && Intrinsics.areEqual(this.invoiceNumber, invoiceSearchResultViewModel.invoiceNumber) && Intrinsics.areEqual((Object) this.invoiceTotal, (Object) invoiceSearchResultViewModel.invoiceTotal);
    }

    public int hashCode() {
        Long l = this.invoiceId;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.invoiceScanId;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.invoiceExtractId;
        int iHashCode3 = (((((iHashCode2 + (l3 == null ? 0 : l3.hashCode())) * 31) + this.invoiceStatus.hashCode()) * 31) + this.createdDateTime.hashCode()) * 31;
        LocalDateTime localDateTime = this.modifiedDateTime;
        int iHashCode4 = (iHashCode3 + (localDateTime == null ? 0 : localDateTime.hashCode())) * 31;
        LocalDateTime localDateTime2 = this.receivedDate;
        int iHashCode5 = (iHashCode4 + (localDateTime2 == null ? 0 : localDateTime2.hashCode())) * 31;
        Long l4 = this.repairOrderId;
        int iHashCode6 = (iHashCode5 + (l4 == null ? 0 : l4.hashCode())) * 31;
        String str = this.repairOrderNumber;
        int iHashCode7 = (iHashCode6 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.vendorName;
        int iHashCode8 = (iHashCode7 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.invoiceNumber;
        int iHashCode9 = (iHashCode8 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Double d = this.invoiceTotal;
        return iHashCode9 + (d != null ? d.hashCode() : 0);
    }

    public String toString() {
        return "InvoiceSearchResultViewModel(invoiceId=" + this.invoiceId + ", invoiceScanId=" + this.invoiceScanId + ", invoiceExtractId=" + this.invoiceExtractId + ", invoiceStatus=" + this.invoiceStatus + ", createdDateTime=" + this.createdDateTime + ", modifiedDateTime=" + this.modifiedDateTime + ", receivedDate=" + this.receivedDate + ", repairOrderId=" + this.repairOrderId + ", repairOrderNumber=" + this.repairOrderNumber + ", vendorName=" + this.vendorName + ", invoiceNumber=" + this.invoiceNumber + ", invoiceTotal=" + this.invoiceTotal + ")";
    }

    public InvoiceSearchResultViewModel(Long l, Long l2, Long l3, String invoiceStatus, LocalDateTime createdDateTime, LocalDateTime localDateTime, LocalDateTime localDateTime2, Long l4, String str, String str2, String str3, Double d) {
        Intrinsics.checkNotNullParameter(invoiceStatus, "invoiceStatus");
        Intrinsics.checkNotNullParameter(createdDateTime, "createdDateTime");
        this.invoiceId = l;
        this.invoiceScanId = l2;
        this.invoiceExtractId = l3;
        this.invoiceStatus = invoiceStatus;
        this.createdDateTime = createdDateTime;
        this.modifiedDateTime = localDateTime;
        this.receivedDate = localDateTime2;
        this.repairOrderId = l4;
        this.repairOrderNumber = str;
        this.vendorName = str2;
        this.invoiceNumber = str3;
        this.invoiceTotal = d;
        this.id = Uuid.INSTANCE.random().toString();
        boolean z = InvoiceScanStatus.INSTANCE.fromString(invoiceStatus) == InvoiceScanStatus.Processing;
        this.isProcessing = z;
        this.title = (z || str == null) ? "Invoice" : str;
        this.subTitle = createSubTitle();
        this.createdDateTimeFormatted = LocalDateTime_ExtKt.toStandardDateTimeString(createdDateTime, true);
    }

    public /* synthetic */ InvoiceSearchResultViewModel(Long l, Long l2, Long l3, String str, LocalDateTime localDateTime, LocalDateTime localDateTime2, LocalDateTime localDateTime3, Long l4, String str2, String str3, String str4, Double d, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : l, (i & 2) != 0 ? null : l2, (i & 4) != 0 ? null : l3, str, localDateTime, (i & 32) != 0 ? null : localDateTime2, (i & 64) != 0 ? null : localDateTime3, (i & 128) != 0 ? null : l4, (i & 256) != 0 ? null : str2, (i & 512) != 0 ? null : str3, (i & 1024) != 0 ? null : str4, (i & 2048) != 0 ? null : d);
    }

    public final Long getInvoiceId() {
        return this.invoiceId;
    }

    public final Long getInvoiceScanId() {
        return this.invoiceScanId;
    }

    public final Long getInvoiceExtractId() {
        return this.invoiceExtractId;
    }

    public final String getInvoiceStatus() {
        return this.invoiceStatus;
    }

    public final LocalDateTime getCreatedDateTime() {
        return this.createdDateTime;
    }

    public final LocalDateTime getModifiedDateTime() {
        return this.modifiedDateTime;
    }

    public final LocalDateTime getReceivedDate() {
        return this.receivedDate;
    }

    public final Long getRepairOrderId() {
        return this.repairOrderId;
    }

    public final String getRepairOrderNumber() {
        return this.repairOrderNumber;
    }

    public final String getVendorName() {
        return this.vendorName;
    }

    public final String getInvoiceNumber() {
        return this.invoiceNumber;
    }

    public final Double getInvoiceTotal() {
        return this.invoiceTotal;
    }

    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: isProcessing, reason: from getter */
    public final boolean getIsProcessing() {
        return this.isProcessing;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getInvoiceTotalFormatted() {
        String str;
        String str2;
        String str3;
        Double d = this.invoiceTotal;
        if (d != null) {
            if (Intrinsics.areEqual(d, 0.0d) && (((str = this.invoiceNumber) == null || str.length() == 0) && (((str2 = this.repairOrderNumber) == null || str2.length() == 0) && ((str3 = this.vendorName) == null || str3.length() == 0)))) {
                return "-";
            }
            return new CurrencyFormatter().format(this.invoiceTotal.doubleValue());
        }
        return "-";
    }

    public final String getCreatedDateTimeFormatted() {
        return this.createdDateTimeFormatted;
    }

    private final String createSubTitle() {
        String str;
        InvoiceScanStatus invoiceScanStatusFromString = InvoiceScanStatus.INSTANCE.fromString(this.invoiceStatus);
        if (invoiceScanStatusFromString == null) {
            return "";
        }
        int i = WhenMappings.$EnumSwitchMapping$0[invoiceScanStatusFromString.ordinal()];
        if (i == 1) {
            return "Details will autofill";
        }
        if (i == 2) {
            return "Unable to detect detail - review invoice";
        }
        String str2 = this.vendorName;
        if (str2 == null || (str = this.invoiceNumber) == null) {
            if (str2 != null) {
                return str2;
            }
            String str3 = this.invoiceNumber;
            return str3 == null ? "" : str3;
        }
        return str2 + ", " + str;
    }
}
