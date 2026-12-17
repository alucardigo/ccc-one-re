package com.cccis.cccone.rfmobilex.parts.invoicing.domainObject;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'IS_ER_001' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: InvoiceScanUpsertOrFinalizeErrorCode.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\b\u0086\u0081\u0002\u0018\u0000  2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001 B#\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001f¨\u0006!"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/InvoiceScanUpsertOrFinalizeErrorCode;", "", "code", "", "description", "", "descriptionSaveAsDraft", "<init>", "(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;)V", "getCode", "()I", "getDescription", "()Ljava/lang/String;", "getDescriptionSaveAsDraft", "IS_ER_001", "IS_ER_002", "IS_ER_003", "IS_ER_004", "IS_ER_005", "IS_ER_006", "IS_ER_007", "IS_ER_008", "IS_ER_009", "IS_ER_010", "IS_ER_011", "IS_ER_012", "IS_ER_013", "IS_ER_100", "IS_ER_101", "IS_ER_102", "IS_ER_103", "IS_ER_UNKNOWN", "Companion", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InvoiceScanUpsertOrFinalizeErrorCode {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ InvoiceScanUpsertOrFinalizeErrorCode[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final InvoiceScanUpsertOrFinalizeErrorCode IS_ER_001;
    public static final InvoiceScanUpsertOrFinalizeErrorCode IS_ER_002;
    public static final InvoiceScanUpsertOrFinalizeErrorCode IS_ER_003;
    public static final InvoiceScanUpsertOrFinalizeErrorCode IS_ER_004;
    public static final InvoiceScanUpsertOrFinalizeErrorCode IS_ER_005;
    public static final InvoiceScanUpsertOrFinalizeErrorCode IS_ER_008;
    public static final InvoiceScanUpsertOrFinalizeErrorCode IS_ER_009;
    public static final InvoiceScanUpsertOrFinalizeErrorCode IS_ER_UNKNOWN;
    private final int code;
    private final String description;
    private final String descriptionSaveAsDraft;
    public static final InvoiceScanUpsertOrFinalizeErrorCode IS_ER_006 = new InvoiceScanUpsertOrFinalizeErrorCode("IS_ER_006", 5, 6, "This invoice scan can't be finished.  More than one invoice with the same vendor and invoice number already exists.", "This invoice scan can't be saved as draft.  More than one invoice with the same vendor and invoice number already exists.");
    public static final InvoiceScanUpsertOrFinalizeErrorCode IS_ER_007 = new InvoiceScanUpsertOrFinalizeErrorCode("IS_ER_007", 6, 7, "This invoice scan can't be finished.  An invoice with the same vendor and invoice number was already posted to accounting.", "This invoice scan can't be saved as draft.  An invoice with the same vendor and invoice number was already posted to accounting.");
    public static final InvoiceScanUpsertOrFinalizeErrorCode IS_ER_010 = new InvoiceScanUpsertOrFinalizeErrorCode("IS_ER_010", 9, 10, "The review status is invalid.", null, 4, null);
    public static final InvoiceScanUpsertOrFinalizeErrorCode IS_ER_011 = new InvoiceScanUpsertOrFinalizeErrorCode("IS_ER_011", 10, 11, "This invoice scan can't be finished.  There are no estimate lines on the repair order.", "This invoice scan can't be saved as draft.  There are no estimate lines on the repair order.");
    public static final InvoiceScanUpsertOrFinalizeErrorCode IS_ER_012 = new InvoiceScanUpsertOrFinalizeErrorCode("IS_ER_012", 11, 12, "This invoice can't be finished.  An invoice with the same vendor and invoice number already exists on another repair order.", "This invoice can't be saved as draft.  An invoice with the same vendor and invoice number already exists on another repair order.");
    public static final InvoiceScanUpsertOrFinalizeErrorCode IS_ER_013 = new InvoiceScanUpsertOrFinalizeErrorCode("IS_ER_013", 12, 13, "This invoice can't be finished.  An invoice with the same vendor and invoice number was already posted to accounting.", "This invoice can't be saved as draft.  An invoice with the same vendor and invoice number was already posted to accounting.");
    public static final InvoiceScanUpsertOrFinalizeErrorCode IS_ER_100 = new InvoiceScanUpsertOrFinalizeErrorCode("IS_ER_100", 13, 100, "Failed to save the invoice scan.", null, 4, null);
    public static final InvoiceScanUpsertOrFinalizeErrorCode IS_ER_101 = new InvoiceScanUpsertOrFinalizeErrorCode("IS_ER_101", 14, 101, "Failed to upsert the invoice.", null, 4, null);
    public static final InvoiceScanUpsertOrFinalizeErrorCode IS_ER_102 = new InvoiceScanUpsertOrFinalizeErrorCode("IS_ER_102", 15, 102, "Failed to void the invoice.", null, 4, 0 == true ? 1 : 0);
    public static final InvoiceScanUpsertOrFinalizeErrorCode IS_ER_103 = new InvoiceScanUpsertOrFinalizeErrorCode("IS_ER_103", 16, 103, "Failed to update the invoice match.", null, 4, null);

    private static final /* synthetic */ InvoiceScanUpsertOrFinalizeErrorCode[] $values() {
        return new InvoiceScanUpsertOrFinalizeErrorCode[]{IS_ER_001, IS_ER_002, IS_ER_003, IS_ER_004, IS_ER_005, IS_ER_006, IS_ER_007, IS_ER_008, IS_ER_009, IS_ER_010, IS_ER_011, IS_ER_012, IS_ER_013, IS_ER_100, IS_ER_101, IS_ER_102, IS_ER_103, IS_ER_UNKNOWN};
    }

    public static EnumEntries<InvoiceScanUpsertOrFinalizeErrorCode> getEntries() {
        return $ENTRIES;
    }

    public static InvoiceScanUpsertOrFinalizeErrorCode valueOf(String str) {
        return (InvoiceScanUpsertOrFinalizeErrorCode) Enum.valueOf(InvoiceScanUpsertOrFinalizeErrorCode.class, str);
    }

    public static InvoiceScanUpsertOrFinalizeErrorCode[] values() {
        return (InvoiceScanUpsertOrFinalizeErrorCode[]) $VALUES.clone();
    }

    private InvoiceScanUpsertOrFinalizeErrorCode(String str, int i, int i2, String str2, String str3) {
        super(str, i);
        this.code = i2;
        this.description = str2;
        this.descriptionSaveAsDraft = str3;
    }

    /* synthetic */ InvoiceScanUpsertOrFinalizeErrorCode(String str, int i, int i2, String str2, String str3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, i2, str2, (i3 & 4) != 0 ? str2 : str3);
    }

    public final int getCode() {
        return this.code;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getDescriptionSaveAsDraft() {
        return this.descriptionSaveAsDraft;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        int i = 1;
        IS_ER_001 = new InvoiceScanUpsertOrFinalizeErrorCode("IS_ER_001", 0, i, "The repair facility is invalid.", null, 4, null);
        int i2 = 2;
        IS_ER_002 = new InvoiceScanUpsertOrFinalizeErrorCode("IS_ER_002", i, i2, "The scan status is invalid.", null, 4, null);
        int i3 = 3;
        IS_ER_003 = new InvoiceScanUpsertOrFinalizeErrorCode("IS_ER_003", i2, i3, "The repair order could not be found.", null, 4, null);
        int i4 = 4;
        IS_ER_004 = new InvoiceScanUpsertOrFinalizeErrorCode("IS_ER_004", i3, i4, "The repair order is closed.  Please try again after re-opening the repair order.", null, 4, null);
        IS_ER_005 = new InvoiceScanUpsertOrFinalizeErrorCode("IS_ER_005", i4, 5, "No matching invoice was found.", null, 4, null);
        int i5 = 8;
        IS_ER_008 = new InvoiceScanUpsertOrFinalizeErrorCode("IS_ER_008", 7, i5, "The matched invoice has already been completed.", null, 4, null);
        DefaultConstructorMarker defaultConstructorMarker = null;
        IS_ER_009 = new InvoiceScanUpsertOrFinalizeErrorCode("IS_ER_009", i5, 9, "There is a variance on the invoice.", null, 4, defaultConstructorMarker);
        IS_ER_UNKNOWN = new InvoiceScanUpsertOrFinalizeErrorCode("IS_ER_UNKNOWN", 17, 1000, "An unknown error occurred.", null, 4, defaultConstructorMarker);
        InvoiceScanUpsertOrFinalizeErrorCode[] invoiceScanUpsertOrFinalizeErrorCodeArr$values = $values();
        $VALUES = invoiceScanUpsertOrFinalizeErrorCodeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(invoiceScanUpsertOrFinalizeErrorCodeArr$values);
        INSTANCE = new Companion(null);
    }

    /* JADX INFO: compiled from: InvoiceScanUpsertOrFinalizeErrorCode.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/InvoiceScanUpsertOrFinalizeErrorCode$Companion;", "", "<init>", "()V", "fromCode", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/InvoiceScanUpsertOrFinalizeErrorCode;", "code", "", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final InvoiceScanUpsertOrFinalizeErrorCode fromCode(int code) {
            InvoiceScanUpsertOrFinalizeErrorCode next;
            Iterator<InvoiceScanUpsertOrFinalizeErrorCode> it = InvoiceScanUpsertOrFinalizeErrorCode.getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (next.getCode() != code);
            InvoiceScanUpsertOrFinalizeErrorCode invoiceScanUpsertOrFinalizeErrorCode = next;
            return invoiceScanUpsertOrFinalizeErrorCode == null ? InvoiceScanUpsertOrFinalizeErrorCode.IS_ER_UNKNOWN : invoiceScanUpsertOrFinalizeErrorCode;
        }
    }
}
