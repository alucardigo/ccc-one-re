package com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoice;

import androidx.core.app.NotificationCompat;
import com.cccis.cccone.domainObjects.rfcloud.invoice.InvoicePaymentType;
import com.cccis.cccone.domainObjects.rfcloud.vendor.Vendor;
import com.cccis.cccone.domainObjects.rfcloud.vendor.Vendor$$serializer;
import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeader;
import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeader$$serializer;
import com.cccis.cccone.xrfmobile.core.serialization.ISODateTimeWithOffsetSerializer;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDateTime;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import sdk.pendo.io.events.ConditionData;

/* JADX INFO: compiled from: WorkfileInvoiceDetail.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b9\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 f2\u00020\u0001:\u0002efB·\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\b\u0012\u0006\u0010\u0013\u001a\u00020\b\u0012\u0006\u0010\u0014\u001a\u00020\b\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001b\u0012\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001b¢\u0006\u0004\b\u001f\u0010 BÍ\u0001\b\u0010\u0012\u0006\u0010!\u001a\u00020\"\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\b\u0012\u0006\u0010\u0013\u001a\u00020\b\u0012\u0006\u0010\u0014\u001a\u00020\b\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001b\u0012\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001b\u0012\b\u0010#\u001a\u0004\u0018\u00010$¢\u0006\u0004\b\u001f\u0010%J\t\u0010E\u001a\u00020\u0003HÆ\u0003J\t\u0010F\u001a\u00020\u0003HÆ\u0003J\t\u0010G\u001a\u00020\u0006HÆ\u0003J\t\u0010H\u001a\u00020\bHÆ\u0003J\t\u0010I\u001a\u00020\nHÆ\u0003J\t\u0010J\u001a\u00020\fHÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\t\u0010M\u001a\u00020\u0011HÆ\u0003J\t\u0010N\u001a\u00020\bHÆ\u0003J\t\u0010O\u001a\u00020\bHÆ\u0003J\t\u0010P\u001a\u00020\bHÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0016HÆ\u0003J\t\u0010R\u001a\u00020\u0016HÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u0010\u0010T\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010@J\u0011\u0010U\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001bHÆ\u0003J\u000f\u0010V\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001bHÆ\u0003JÚ\u0001\u0010W\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\b2\b\b\u0002\u0010\u0013\u001a\u00020\b2\b\b\u0002\u0010\u0014\u001a\u00020\b2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00162\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001b2\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001bHÆ\u0001¢\u0006\u0002\u0010XJ\u0014\u0010Y\u001a\u00020\u00112\b\u0010Z\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010[\u001a\u00020\"HÖ\u0081\u0004J\n\u0010\\\u001a\u00020\u000eHÖ\u0081\u0004J%\u0010]\u001a\u00020^2\u0006\u0010_\u001a\u00020\u00002\u0006\u0010`\u001a\u00020a2\u0006\u0010b\u001a\u00020cH\u0001¢\u0006\u0002\bdR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010'R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b3\u00102R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u00104R\u0011\u0010\u0012\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b5\u0010,R\u0011\u0010\u0013\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b6\u0010,R\u0011\u0010\u0014\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b7\u0010,R\u001e\u0010\u0015\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u001c\u0010\u0017\u001a\u00020\u00168\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b<\u00109\u001a\u0004\b=\u0010;R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b>\u00102R\u0015\u0010\u0019\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010A\u001a\u0004\b?\u0010@R\u0019\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001b¢\u0006\b\n\u0000\u001a\u0004\bB\u0010CR\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001b¢\u0006\b\n\u0000\u001a\u0004\bD\u0010C¨\u0006g"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/WorkfileInvoiceDetail;", "", "invoiceID", "", "repairOrderID", "vendor", "Lcom/cccis/cccone/domainObjects/rfcloud/vendor/Vendor;", "vendorDiscountPercent", "", NotificationCompat.CATEGORY_STATUS, "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/InvoiceStatus;", "paymentType", "Lcom/cccis/cccone/domainObjects/rfcloud/invoice/InvoicePaymentType;", "paymentCheckNumber", "", ConditionData.NUMBER_VALUE, "isPostedToAccounting", "", "totalAmount", "freightAmount", "taxAmount", "createdDateTime", "Lkotlinx/datetime/LocalDateTime;", "receivedDate", "procurementStatus", "procurementID", "attachments", "", "Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentHeader;", "invoiceItems", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/WorkfileInvoiceItem;", "<init>", "(JJLcom/cccis/cccone/domainObjects/rfcloud/vendor/Vendor;DLcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/InvoiceStatus;Lcom/cccis/cccone/domainObjects/rfcloud/invoice/InvoicePaymentType;Ljava/lang/String;Ljava/lang/String;ZDDDLkotlinx/datetime/LocalDateTime;Lkotlinx/datetime/LocalDateTime;Ljava/lang/String;Ljava/lang/Long;Ljava/util/List;Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJJLcom/cccis/cccone/domainObjects/rfcloud/vendor/Vendor;DLcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/InvoiceStatus;Lcom/cccis/cccone/domainObjects/rfcloud/invoice/InvoicePaymentType;Ljava/lang/String;Ljava/lang/String;ZDDDLkotlinx/datetime/LocalDateTime;Lkotlinx/datetime/LocalDateTime;Ljava/lang/String;Ljava/lang/Long;Ljava/util/List;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getInvoiceID", "()J", "getRepairOrderID", "getVendor", "()Lcom/cccis/cccone/domainObjects/rfcloud/vendor/Vendor;", "getVendorDiscountPercent", "()D", "getStatus", "()Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/InvoiceStatus;", "getPaymentType", "()Lcom/cccis/cccone/domainObjects/rfcloud/invoice/InvoicePaymentType;", "getPaymentCheckNumber", "()Ljava/lang/String;", "getNumber", "()Z", "getTotalAmount", "getFreightAmount", "getTaxAmount", "getCreatedDateTime$annotations", "()V", "getCreatedDateTime", "()Lkotlinx/datetime/LocalDateTime;", "getReceivedDate$annotations", "getReceivedDate", "getProcurementStatus", "getProcurementID", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getAttachments", "()Ljava/util/List;", "getInvoiceItems", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "copy", "(JJLcom/cccis/cccone/domainObjects/rfcloud/vendor/Vendor;DLcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/InvoiceStatus;Lcom/cccis/cccone/domainObjects/rfcloud/invoice/InvoicePaymentType;Ljava/lang/String;Ljava/lang/String;ZDDDLkotlinx/datetime/LocalDateTime;Lkotlinx/datetime/LocalDateTime;Ljava/lang/String;Ljava/lang/Long;Ljava/util/List;Ljava/util/List;)Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/WorkfileInvoiceDetail;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$parts", "$serializer", "Companion", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class WorkfileInvoiceDetail {
    private final List<AttachmentHeader> attachments;
    private final LocalDateTime createdDateTime;
    private final double freightAmount;
    private final long invoiceID;
    private final List<WorkfileInvoiceItem> invoiceItems;
    private final boolean isPostedToAccounting;
    private final String number;
    private final String paymentCheckNumber;
    private final InvoicePaymentType paymentType;
    private final Long procurementID;
    private final String procurementStatus;
    private final LocalDateTime receivedDate;
    private final long repairOrderID;
    private final InvoiceStatus status;
    private final double taxAmount;
    private final double totalAmount;
    private final Vendor vendor;
    private final double vendorDiscountPercent;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoice.WorkfileInvoiceDetail$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WorkfileInvoiceDetail._childSerializers$_anonymous_();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoice.WorkfileInvoiceDetail$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WorkfileInvoiceDetail._childSerializers$_anonymous_$0();
        }
    }), null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoice.WorkfileInvoiceDetail$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WorkfileInvoiceDetail._childSerializers$_anonymous_$1();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoice.WorkfileInvoiceDetail$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WorkfileInvoiceDetail._childSerializers$_anonymous_$2();
        }
    }), null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoice.WorkfileInvoiceDetail$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WorkfileInvoiceDetail._childSerializers$_anonymous_$3();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoice.WorkfileInvoiceDetail$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WorkfileInvoiceDetail._childSerializers$_anonymous_$4();
        }
    })};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return InvoiceStatus.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return InvoicePaymentType.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return new ISODateTimeWithOffsetSerializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
        return new ISODateTimeWithOffsetSerializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$3() {
        return new ArrayListSerializer(AttachmentHeader$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$4() {
        return new ArrayListSerializer(WorkfileInvoiceItem$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WorkfileInvoiceDetail copy$default(WorkfileInvoiceDetail workfileInvoiceDetail, long j, long j2, Vendor vendor, double d, InvoiceStatus invoiceStatus, InvoicePaymentType invoicePaymentType, String str, String str2, boolean z, double d2, double d3, double d4, LocalDateTime localDateTime, LocalDateTime localDateTime2, String str3, Long l, List list, List list2, int i, Object obj) {
        List list3;
        List list4;
        long j3 = (i & 1) != 0 ? workfileInvoiceDetail.invoiceID : j;
        long j4 = (i & 2) != 0 ? workfileInvoiceDetail.repairOrderID : j2;
        Vendor vendor2 = (i & 4) != 0 ? workfileInvoiceDetail.vendor : vendor;
        double d5 = (i & 8) != 0 ? workfileInvoiceDetail.vendorDiscountPercent : d;
        InvoiceStatus invoiceStatus2 = (i & 16) != 0 ? workfileInvoiceDetail.status : invoiceStatus;
        InvoicePaymentType invoicePaymentType2 = (i & 32) != 0 ? workfileInvoiceDetail.paymentType : invoicePaymentType;
        String str4 = (i & 64) != 0 ? workfileInvoiceDetail.paymentCheckNumber : str;
        String str5 = (i & 128) != 0 ? workfileInvoiceDetail.number : str2;
        boolean z2 = (i & 256) != 0 ? workfileInvoiceDetail.isPostedToAccounting : z;
        double d6 = (i & 512) != 0 ? workfileInvoiceDetail.totalAmount : d2;
        long j5 = j3;
        double d7 = (i & 1024) != 0 ? workfileInvoiceDetail.freightAmount : d3;
        double d8 = (i & 2048) != 0 ? workfileInvoiceDetail.taxAmount : d4;
        LocalDateTime localDateTime3 = (i & 4096) != 0 ? workfileInvoiceDetail.createdDateTime : localDateTime;
        LocalDateTime localDateTime4 = (i & 8192) != 0 ? workfileInvoiceDetail.receivedDate : localDateTime2;
        LocalDateTime localDateTime5 = localDateTime3;
        String str6 = (i & 16384) != 0 ? workfileInvoiceDetail.procurementStatus : str3;
        Long l2 = (i & 32768) != 0 ? workfileInvoiceDetail.procurementID : l;
        List list5 = (i & 65536) != 0 ? workfileInvoiceDetail.attachments : list;
        if ((i & 131072) != 0) {
            list4 = list5;
            list3 = workfileInvoiceDetail.invoiceItems;
        } else {
            list3 = list2;
            list4 = list5;
        }
        return workfileInvoiceDetail.copy(j5, j4, vendor2, d5, invoiceStatus2, invoicePaymentType2, str4, str5, z2, d6, d7, d8, localDateTime5, localDateTime4, str6, l2, list4, list3);
    }

    @Serializable(with = ISODateTimeWithOffsetSerializer.class)
    public static /* synthetic */ void getCreatedDateTime$annotations() {
    }

    @Serializable(with = ISODateTimeWithOffsetSerializer.class)
    public static /* synthetic */ void getReceivedDate$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getInvoiceID() {
        return this.invoiceID;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final double getTotalAmount() {
        return this.totalAmount;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final double getFreightAmount() {
        return this.freightAmount;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final double getTaxAmount() {
        return this.taxAmount;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final LocalDateTime getCreatedDateTime() {
        return this.createdDateTime;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final LocalDateTime getReceivedDate() {
        return this.receivedDate;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getProcurementStatus() {
        return this.procurementStatus;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Long getProcurementID() {
        return this.procurementID;
    }

    public final List<AttachmentHeader> component17() {
        return this.attachments;
    }

    public final List<WorkfileInvoiceItem> component18() {
        return this.invoiceItems;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getRepairOrderID() {
        return this.repairOrderID;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Vendor getVendor() {
        return this.vendor;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getVendorDiscountPercent() {
        return this.vendorDiscountPercent;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final InvoiceStatus getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final InvoicePaymentType getPaymentType() {
        return this.paymentType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPaymentCheckNumber() {
        return this.paymentCheckNumber;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getNumber() {
        return this.number;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getIsPostedToAccounting() {
        return this.isPostedToAccounting;
    }

    public final WorkfileInvoiceDetail copy(long invoiceID, long repairOrderID, Vendor vendor, double vendorDiscountPercent, InvoiceStatus status, InvoicePaymentType paymentType, String paymentCheckNumber, String number, boolean isPostedToAccounting, double totalAmount, double freightAmount, double taxAmount, LocalDateTime createdDateTime, LocalDateTime receivedDate, String procurementStatus, Long procurementID, List<AttachmentHeader> attachments, List<WorkfileInvoiceItem> invoiceItems) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(paymentType, "paymentType");
        Intrinsics.checkNotNullParameter(receivedDate, "receivedDate");
        Intrinsics.checkNotNullParameter(invoiceItems, "invoiceItems");
        return new WorkfileInvoiceDetail(invoiceID, repairOrderID, vendor, vendorDiscountPercent, status, paymentType, paymentCheckNumber, number, isPostedToAccounting, totalAmount, freightAmount, taxAmount, createdDateTime, receivedDate, procurementStatus, procurementID, attachments, invoiceItems);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WorkfileInvoiceDetail)) {
            return false;
        }
        WorkfileInvoiceDetail workfileInvoiceDetail = (WorkfileInvoiceDetail) other;
        return this.invoiceID == workfileInvoiceDetail.invoiceID && this.repairOrderID == workfileInvoiceDetail.repairOrderID && Intrinsics.areEqual(this.vendor, workfileInvoiceDetail.vendor) && Double.compare(this.vendorDiscountPercent, workfileInvoiceDetail.vendorDiscountPercent) == 0 && this.status == workfileInvoiceDetail.status && this.paymentType == workfileInvoiceDetail.paymentType && Intrinsics.areEqual(this.paymentCheckNumber, workfileInvoiceDetail.paymentCheckNumber) && Intrinsics.areEqual(this.number, workfileInvoiceDetail.number) && this.isPostedToAccounting == workfileInvoiceDetail.isPostedToAccounting && Double.compare(this.totalAmount, workfileInvoiceDetail.totalAmount) == 0 && Double.compare(this.freightAmount, workfileInvoiceDetail.freightAmount) == 0 && Double.compare(this.taxAmount, workfileInvoiceDetail.taxAmount) == 0 && Intrinsics.areEqual(this.createdDateTime, workfileInvoiceDetail.createdDateTime) && Intrinsics.areEqual(this.receivedDate, workfileInvoiceDetail.receivedDate) && Intrinsics.areEqual(this.procurementStatus, workfileInvoiceDetail.procurementStatus) && Intrinsics.areEqual(this.procurementID, workfileInvoiceDetail.procurementID) && Intrinsics.areEqual(this.attachments, workfileInvoiceDetail.attachments) && Intrinsics.areEqual(this.invoiceItems, workfileInvoiceDetail.invoiceItems);
    }

    public int hashCode() {
        int iHashCode = ((((((((((Long.hashCode(this.invoiceID) * 31) + Long.hashCode(this.repairOrderID)) * 31) + this.vendor.hashCode()) * 31) + Double.hashCode(this.vendorDiscountPercent)) * 31) + this.status.hashCode()) * 31) + this.paymentType.hashCode()) * 31;
        String str = this.paymentCheckNumber;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.number;
        int iHashCode3 = (((((((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.isPostedToAccounting)) * 31) + Double.hashCode(this.totalAmount)) * 31) + Double.hashCode(this.freightAmount)) * 31) + Double.hashCode(this.taxAmount)) * 31;
        LocalDateTime localDateTime = this.createdDateTime;
        int iHashCode4 = (((iHashCode3 + (localDateTime == null ? 0 : localDateTime.hashCode())) * 31) + this.receivedDate.hashCode()) * 31;
        String str3 = this.procurementStatus;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l = this.procurementID;
        int iHashCode6 = (iHashCode5 + (l == null ? 0 : l.hashCode())) * 31;
        List<AttachmentHeader> list = this.attachments;
        return ((iHashCode6 + (list != null ? list.hashCode() : 0)) * 31) + this.invoiceItems.hashCode();
    }

    public String toString() {
        return "WorkfileInvoiceDetail(invoiceID=" + this.invoiceID + ", repairOrderID=" + this.repairOrderID + ", vendor=" + this.vendor + ", vendorDiscountPercent=" + this.vendorDiscountPercent + ", status=" + this.status + ", paymentType=" + this.paymentType + ", paymentCheckNumber=" + this.paymentCheckNumber + ", number=" + this.number + ", isPostedToAccounting=" + this.isPostedToAccounting + ", totalAmount=" + this.totalAmount + ", freightAmount=" + this.freightAmount + ", taxAmount=" + this.taxAmount + ", createdDateTime=" + this.createdDateTime + ", receivedDate=" + this.receivedDate + ", procurementStatus=" + this.procurementStatus + ", procurementID=" + this.procurementID + ", attachments=" + this.attachments + ", invoiceItems=" + this.invoiceItems + ")";
    }

    /* JADX INFO: compiled from: WorkfileInvoiceDetail.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/WorkfileInvoiceDetail$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/WorkfileInvoiceDetail;", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<WorkfileInvoiceDetail> serializer() {
            return WorkfileInvoiceDetail$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ WorkfileInvoiceDetail(int i, long j, long j2, Vendor vendor, double d, InvoiceStatus invoiceStatus, InvoicePaymentType invoicePaymentType, String str, String str2, boolean z, double d2, double d3, double d4, LocalDateTime localDateTime, LocalDateTime localDateTime2, String str3, Long l, List list, List list2, SerializationConstructorMarker serializationConstructorMarker) {
        if (147391 != (i & 147391)) {
            PluginExceptionsKt.throwMissingFieldException(i, 147391, WorkfileInvoiceDetail$$serializer.INSTANCE.getDescriptor());
        }
        this.invoiceID = j;
        this.repairOrderID = j2;
        this.vendor = vendor;
        this.vendorDiscountPercent = d;
        this.status = invoiceStatus;
        this.paymentType = invoicePaymentType;
        if ((i & 64) == 0) {
            this.paymentCheckNumber = null;
        } else {
            this.paymentCheckNumber = str;
        }
        this.number = str2;
        this.isPostedToAccounting = z;
        this.totalAmount = d2;
        this.freightAmount = d3;
        this.taxAmount = d4;
        this.createdDateTime = localDateTime;
        this.receivedDate = localDateTime2;
        if ((i & 16384) == 0) {
            this.procurementStatus = null;
        } else {
            this.procurementStatus = str3;
        }
        if ((32768 & i) == 0) {
            this.procurementID = null;
        } else {
            this.procurementID = l;
        }
        if ((i & 65536) == 0) {
            this.attachments = null;
        } else {
            this.attachments = list;
        }
        this.invoiceItems = list2;
    }

    public WorkfileInvoiceDetail(long j, long j2, Vendor vendor, double d, InvoiceStatus status, InvoicePaymentType paymentType, String str, String str2, boolean z, double d2, double d3, double d4, LocalDateTime localDateTime, LocalDateTime receivedDate, String str3, Long l, List<AttachmentHeader> list, List<WorkfileInvoiceItem> invoiceItems) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(paymentType, "paymentType");
        Intrinsics.checkNotNullParameter(receivedDate, "receivedDate");
        Intrinsics.checkNotNullParameter(invoiceItems, "invoiceItems");
        this.invoiceID = j;
        this.repairOrderID = j2;
        this.vendor = vendor;
        this.vendorDiscountPercent = d;
        this.status = status;
        this.paymentType = paymentType;
        this.paymentCheckNumber = str;
        this.number = str2;
        this.isPostedToAccounting = z;
        this.totalAmount = d2;
        this.freightAmount = d3;
        this.taxAmount = d4;
        this.createdDateTime = localDateTime;
        this.receivedDate = receivedDate;
        this.procurementStatus = str3;
        this.procurementID = l;
        this.attachments = list;
        this.invoiceItems = invoiceItems;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$parts(WorkfileInvoiceDetail self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeLongElement(serialDesc, 0, self.invoiceID);
        output.encodeLongElement(serialDesc, 1, self.repairOrderID);
        output.encodeSerializableElement(serialDesc, 2, Vendor$$serializer.INSTANCE, self.vendor);
        output.encodeDoubleElement(serialDesc, 3, self.vendorDiscountPercent);
        output.encodeSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.status);
        output.encodeSerializableElement(serialDesc, 5, lazyArr[5].getValue(), self.paymentType);
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.paymentCheckNumber != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, StringSerializer.INSTANCE, self.paymentCheckNumber);
        }
        output.encodeNullableSerializableElement(serialDesc, 7, StringSerializer.INSTANCE, self.number);
        output.encodeBooleanElement(serialDesc, 8, self.isPostedToAccounting);
        output.encodeDoubleElement(serialDesc, 9, self.totalAmount);
        output.encodeDoubleElement(serialDesc, 10, self.freightAmount);
        output.encodeDoubleElement(serialDesc, 11, self.taxAmount);
        output.encodeNullableSerializableElement(serialDesc, 12, lazyArr[12].getValue(), self.createdDateTime);
        output.encodeSerializableElement(serialDesc, 13, lazyArr[13].getValue(), self.receivedDate);
        if (output.shouldEncodeElementDefault(serialDesc, 14) || self.procurementStatus != null) {
            output.encodeNullableSerializableElement(serialDesc, 14, StringSerializer.INSTANCE, self.procurementStatus);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 15) || self.procurementID != null) {
            output.encodeNullableSerializableElement(serialDesc, 15, LongSerializer.INSTANCE, self.procurementID);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 16) || self.attachments != null) {
            output.encodeNullableSerializableElement(serialDesc, 16, lazyArr[16].getValue(), self.attachments);
        }
        output.encodeSerializableElement(serialDesc, 17, lazyArr[17].getValue(), self.invoiceItems);
    }

    public /* synthetic */ WorkfileInvoiceDetail(long j, long j2, Vendor vendor, double d, InvoiceStatus invoiceStatus, InvoicePaymentType invoicePaymentType, String str, String str2, boolean z, double d2, double d3, double d4, LocalDateTime localDateTime, LocalDateTime localDateTime2, String str3, Long l, List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, vendor, d, invoiceStatus, invoicePaymentType, (i & 64) != 0 ? null : str, str2, z, d2, d3, d4, localDateTime, localDateTime2, (i & 16384) != 0 ? null : str3, (32768 & i) != 0 ? null : l, (i & 65536) != 0 ? null : list, list2);
    }

    public final long getInvoiceID() {
        return this.invoiceID;
    }

    public final long getRepairOrderID() {
        return this.repairOrderID;
    }

    public final Vendor getVendor() {
        return this.vendor;
    }

    public final double getVendorDiscountPercent() {
        return this.vendorDiscountPercent;
    }

    public final InvoiceStatus getStatus() {
        return this.status;
    }

    public final InvoicePaymentType getPaymentType() {
        return this.paymentType;
    }

    public final String getPaymentCheckNumber() {
        return this.paymentCheckNumber;
    }

    public final String getNumber() {
        return this.number;
    }

    public final boolean isPostedToAccounting() {
        return this.isPostedToAccounting;
    }

    public final double getTotalAmount() {
        return this.totalAmount;
    }

    public final double getFreightAmount() {
        return this.freightAmount;
    }

    public final double getTaxAmount() {
        return this.taxAmount;
    }

    public final LocalDateTime getCreatedDateTime() {
        return this.createdDateTime;
    }

    public final LocalDateTime getReceivedDate() {
        return this.receivedDate;
    }

    public final String getProcurementStatus() {
        return this.procurementStatus;
    }

    public final Long getProcurementID() {
        return this.procurementID;
    }

    public final List<AttachmentHeader> getAttachments() {
        return this.attachments;
    }

    public final List<WorkfileInvoiceItem> getInvoiceItems() {
        return this.invoiceItems;
    }
}
