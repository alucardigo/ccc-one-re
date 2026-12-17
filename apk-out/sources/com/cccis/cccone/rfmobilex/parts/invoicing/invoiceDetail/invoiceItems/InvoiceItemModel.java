package com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems;

import androidx.compose.runtime.composer.linkbuffer.GroupFlagsKt;
import androidx.core.app.NotificationCompat;
import com.cccis.cccone.domainObjects.rfcloud.account.Account;
import com.cccis.cccone.domainObjects.rfcloud.account.Account$$serializer;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceScanFlagReason;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceScanItem;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceScanItemStatus;
import com.cccis.cccone.xrfmobile.core.exceptions.CCCException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.uuid.Uuid;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: InvoiceItemModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\n\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u0082\u00012\u00020\u0001:\u0004\u0081\u0001\u0082\u0001B«\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0013\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001d\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f\u0012\b\b\u0002\u0010 \u001a\u00020!\u0012\b\b\u0002\u0010\"\u001a\u00020\u001d\u0012\b\b\u0002\u0010#\u001a\u00020\u001d\u0012\b\b\u0002\u0010$\u001a\u00020\u001d\u0012\b\b\u0002\u0010%\u001a\u00020\u001d¢\u0006\u0004\b&\u0010'B\u0091\u0002\b\u0010\u0012\u0006\u0010(\u001a\u00020\u001a\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0015\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0013\u0012\u0006\u0010\u0017\u001a\u00020\u0013\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\u0006\u0010\u001b\u001a\u00020\u0013\u0012\u0006\u0010\u001c\u001a\u00020\u001d\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f\u0012\b\u0010 \u001a\u0004\u0018\u00010!\u0012\u0006\u0010\"\u001a\u00020\u001d\u0012\u0006\u0010#\u001a\u00020\u001d\u0012\u0006\u0010$\u001a\u00020\u001d\u0012\u0006\u0010%\u001a\u00020\u001d\u0012\b\u0010)\u001a\u0004\u0018\u00010*¢\u0006\u0004\b&\u0010+J\r\u0010N\u001a\u00020OH\u0000¢\u0006\u0002\bPJ\t\u0010X\u001a\u00020\u0003HÆ\u0003J\u0010\u0010Y\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010/J\u0010\u0010Z\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010/J\u0010\u0010[\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010/J\u0010\u0010\\\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010/J\u0010\u0010]\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010/J\u000b\u0010^\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u0010_\u001a\u00020\u0003HÆ\u0003J\u000b\u0010`\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010b\u001a\u00020\u0003HÆ\u0003J\t\u0010c\u001a\u00020\u0011HÆ\u0003J\t\u0010d\u001a\u00020\u0013HÆ\u0003J\t\u0010e\u001a\u00020\u0013HÆ\u0003J\t\u0010f\u001a\u00020\u0013HÆ\u0003J\t\u0010g\u001a\u00020\u0013HÆ\u0003J\t\u0010h\u001a\u00020\u0013HÆ\u0003J\u0010\u0010i\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010/J\u0010\u0010j\u001a\u0004\u0018\u00010\u001aHÆ\u0003¢\u0006\u0002\u0010EJ\t\u0010k\u001a\u00020\u0013HÆ\u0003J\t\u0010l\u001a\u00020\u001dHÆ\u0003J\u000b\u0010m\u001a\u0004\u0018\u00010\u001fHÆ\u0003J\t\u0010n\u001a\u00020!HÆ\u0003J\t\u0010o\u001a\u00020\u001dHÆ\u0003J\t\u0010p\u001a\u00020\u001dHÆ\u0003J\t\u0010q\u001a\u00020\u001dHÆ\u0003J\t\u0010r\u001a\u00020\u001dHÆ\u0003J²\u0002\u0010s\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00132\b\b\u0002\u0010\u0017\u001a\u00020\u00132\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u00132\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020\u001d2\b\b\u0002\u0010#\u001a\u00020\u001d2\b\b\u0002\u0010$\u001a\u00020\u001d2\b\b\u0002\u0010%\u001a\u00020\u001dHÆ\u0001¢\u0006\u0002\u0010tJ\u0014\u0010u\u001a\u00020\u001d2\b\u0010v\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010w\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010x\u001a\u00020\u0003HÖ\u0081\u0004J&\u0010y\u001a\u00020z2\u0006\u0010{\u001a\u00020\u00002\u0006\u0010|\u001a\u00020}2\u0006\u0010~\u001a\u00020\u007fH\u0001¢\u0006\u0003\b\u0080\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u00100\u001a\u0004\b.\u0010/R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u00100\u001a\u0004\b1\u0010/R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u00100\u001a\u0004\b2\u0010/R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u00100\u001a\u0004\b3\u0010/R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u00100\u001a\u0004\b4\u0010/R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u0010-R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u0010-R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b9\u0010-R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u0010-R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u0011\u0010\u0014\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b?\u0010>R\u0011\u0010\u0015\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b@\u0010>R\u0011\u0010\u0016\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\bA\u0010>R\u0011\u0010\u0017\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\bB\u0010>R\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u00100\u001a\u0004\bC\u0010/R\u0015\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\n\n\u0002\u0010F\u001a\u0004\bD\u0010ER\u0011\u0010\u001b\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\bG\u0010>R\u0011\u0010\u001c\u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010HR\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u001f¢\u0006\b\n\u0000\u001a\u0004\bI\u0010JR\u0011\u0010 \u001a\u00020!¢\u0006\b\n\u0000\u001a\u0004\bK\u0010LR\u0011\u0010\"\u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\bM\u0010HR\u0011\u0010#\u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\b#\u0010HR\u0011\u0010$\u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\b$\u0010HR\u0011\u0010%\u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\b%\u0010HR\u0011\u0010Q\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\bQ\u0010HR\u0011\u0010R\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\bR\u0010HR\u0011\u0010S\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\bS\u0010HR\u0011\u0010T\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\bU\u0010-R\u0011\u0010V\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\bW\u0010-¨\u0006\u0083\u0001"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/InvoiceItemModel;", "", "id", "", "invoiceScanItemID", "", "invoiceScanID", "repairOrderItemID", "invoiceItemID", "invoiceID", "account", "Lcom/cccis/cccone/domainObjects/rfcloud/account/Account;", "partNumber", "partType", "partDescription", "roPartDescription", "receiveQuantity", "", "unitListPrice", "", "unitCost", "extendedCost", "discountPercentage", "vendorDiscountPercent", "purchaseOrderItemID", "lineNumber", "", "marginCost", "isFlagged", "", "flagReason", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScanFlagReason;", NotificationCompat.CATEGORY_STATUS, "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScanItemStatus;", "hasWarning", "isReceived", "isOrphaned", "isLinkedToRO", "<init>", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Lcom/cccis/cccone/domainObjects/rfcloud/account/Account;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;SDDDDDLjava/lang/Long;Ljava/lang/Integer;DZLcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScanFlagReason;Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScanItemStatus;ZZZZ)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Lcom/cccis/cccone/domainObjects/rfcloud/account/Account;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;SDDDDDLjava/lang/Long;Ljava/lang/Integer;DZLcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScanFlagReason;Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScanItemStatus;ZZZZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getInvoiceScanItemID", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getInvoiceScanID", "getRepairOrderItemID", "getInvoiceItemID", "getInvoiceID", "getAccount", "()Lcom/cccis/cccone/domainObjects/rfcloud/account/Account;", "getPartNumber", "getPartType", "getPartDescription", "getRoPartDescription", "getReceiveQuantity", "()S", "getUnitListPrice", "()D", "getUnitCost", "getExtendedCost", "getDiscountPercentage", "getVendorDiscountPercent", "getPurchaseOrderItemID", "getLineNumber", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMarginCost", "()Z", "getFlagReason", "()Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScanFlagReason;", "getStatus", "()Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScanItemStatus;", "getHasWarning", "toInvoiceScanItem", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScanItem;", "toInvoiceScanItem$parts", "isFlaggedAsMissingFromOrder", "isReceivedAndFlagged", "isPending", "flagActionTitle", "getFlagActionTitle", "receiveActionTitle", "getReceiveActionTitle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "copy", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Lcom/cccis/cccone/domainObjects/rfcloud/account/Account;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;SDDDDDLjava/lang/Long;Ljava/lang/Integer;DZLcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScanFlagReason;Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScanItemStatus;ZZZZ)Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/InvoiceItemModel;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$parts", "$serializer", "Companion", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class InvoiceItemModel {
    private final Account account;
    private final double discountPercentage;
    private final double extendedCost;
    private final InvoiceScanFlagReason flagReason;
    private final boolean hasWarning;
    private final String id;
    private final Long invoiceID;
    private final Long invoiceItemID;
    private final Long invoiceScanID;
    private final Long invoiceScanItemID;
    private final boolean isFlagged;
    private final boolean isLinkedToRO;
    private final boolean isOrphaned;
    private final boolean isReceived;
    private final Integer lineNumber;
    private final double marginCost;
    private final String partDescription;
    private final String partNumber;
    private final String partType;
    private final Long purchaseOrderItemID;
    private final short receiveQuantity;
    private final Long repairOrderItemID;
    private final String roPartDescription;
    private final InvoiceScanItemStatus status;
    private final double unitCost;
    private final double unitListPrice;
    private final double vendorDiscountPercent;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemModel$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InvoiceItemModel._childSerializers$_anonymous_();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemModel$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InvoiceItemModel._childSerializers$_anonymous_$0();
        }
    }), null, null, null, null};

    public InvoiceItemModel() {
        this((String) null, (Long) null, (Long) null, (Long) null, (Long) null, (Long) null, (Account) null, (String) null, (String) null, (String) null, (String) null, (short) 0, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, (Long) null, (Integer) null, 0.0d, false, (InvoiceScanFlagReason) null, (InvoiceScanItemStatus) null, false, false, false, false, 134217727, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return InvoiceScanFlagReason.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return InvoiceScanItemStatus.INSTANCE.serializer();
    }

    public static /* synthetic */ InvoiceItemModel copy$default(InvoiceItemModel invoiceItemModel, String str, Long l, Long l2, Long l3, Long l4, Long l5, Account account, String str2, String str3, String str4, String str5, short s, double d, double d2, double d3, double d4, double d5, Long l6, Integer num, double d6, boolean z, InvoiceScanFlagReason invoiceScanFlagReason, InvoiceScanItemStatus invoiceScanItemStatus, boolean z2, boolean z3, boolean z4, boolean z5, int i, Object obj) {
        boolean z6;
        boolean z7;
        String str6 = (i & 1) != 0 ? invoiceItemModel.id : str;
        Long l7 = (i & 2) != 0 ? invoiceItemModel.invoiceScanItemID : l;
        Long l8 = (i & 4) != 0 ? invoiceItemModel.invoiceScanID : l2;
        Long l9 = (i & 8) != 0 ? invoiceItemModel.repairOrderItemID : l3;
        Long l10 = (i & 16) != 0 ? invoiceItemModel.invoiceItemID : l4;
        Long l11 = (i & 32) != 0 ? invoiceItemModel.invoiceID : l5;
        Account account2 = (i & 64) != 0 ? invoiceItemModel.account : account;
        String str7 = (i & 128) != 0 ? invoiceItemModel.partNumber : str2;
        String str8 = (i & 256) != 0 ? invoiceItemModel.partType : str3;
        String str9 = (i & 512) != 0 ? invoiceItemModel.partDescription : str4;
        String str10 = (i & 1024) != 0 ? invoiceItemModel.roPartDescription : str5;
        short s2 = (i & 2048) != 0 ? invoiceItemModel.receiveQuantity : s;
        double d7 = (i & 4096) != 0 ? invoiceItemModel.unitListPrice : d;
        String str11 = str6;
        Long l12 = l7;
        double d8 = (i & 8192) != 0 ? invoiceItemModel.unitCost : d2;
        double d9 = (i & 16384) != 0 ? invoiceItemModel.extendedCost : d3;
        double d10 = (i & 32768) != 0 ? invoiceItemModel.discountPercentage : d4;
        double d11 = (i & 65536) != 0 ? invoiceItemModel.vendorDiscountPercent : d5;
        Long l13 = (i & 131072) != 0 ? invoiceItemModel.purchaseOrderItemID : l6;
        double d12 = d11;
        Integer num2 = (i & 262144) != 0 ? invoiceItemModel.lineNumber : num;
        double d13 = (i & 524288) != 0 ? invoiceItemModel.marginCost : d6;
        boolean z8 = (i & 1048576) != 0 ? invoiceItemModel.isFlagged : z;
        InvoiceScanFlagReason invoiceScanFlagReason2 = (i & 2097152) != 0 ? invoiceItemModel.flagReason : invoiceScanFlagReason;
        boolean z9 = z8;
        InvoiceScanItemStatus invoiceScanItemStatus2 = (i & 4194304) != 0 ? invoiceItemModel.status : invoiceScanItemStatus;
        boolean z10 = (i & 8388608) != 0 ? invoiceItemModel.hasWarning : z2;
        boolean z11 = (i & 16777216) != 0 ? invoiceItemModel.isReceived : z3;
        boolean z12 = (i & GroupFlagsKt.HasAuxSlotFlag) != 0 ? invoiceItemModel.isOrphaned : z4;
        if ((i & 67108864) != 0) {
            z7 = z12;
            z6 = invoiceItemModel.isLinkedToRO;
        } else {
            z6 = z5;
            z7 = z12;
        }
        return invoiceItemModel.copy(str11, l12, l8, l9, l10, l11, account2, str7, str8, str9, str10, s2, d7, d8, d9, d10, d12, l13, num2, d13, z9, invoiceScanFlagReason2, invoiceScanItemStatus2, z10, z11, z7, z6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getPartDescription() {
        return this.partDescription;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getRoPartDescription() {
        return this.roPartDescription;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final short getReceiveQuantity() {
        return this.receiveQuantity;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final double getUnitListPrice() {
        return this.unitListPrice;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final double getUnitCost() {
        return this.unitCost;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final double getExtendedCost() {
        return this.extendedCost;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final double getDiscountPercentage() {
        return this.discountPercentage;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final double getVendorDiscountPercent() {
        return this.vendorDiscountPercent;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Long getPurchaseOrderItemID() {
        return this.purchaseOrderItemID;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Integer getLineNumber() {
        return this.lineNumber;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getInvoiceScanItemID() {
        return this.invoiceScanItemID;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final double getMarginCost() {
        return this.marginCost;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final boolean getIsFlagged() {
        return this.isFlagged;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final InvoiceScanFlagReason getFlagReason() {
        return this.flagReason;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final InvoiceScanItemStatus getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final boolean getHasWarning() {
        return this.hasWarning;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final boolean getIsReceived() {
        return this.isReceived;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final boolean getIsOrphaned() {
        return this.isOrphaned;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final boolean getIsLinkedToRO() {
        return this.isLinkedToRO;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getInvoiceScanID() {
        return this.invoiceScanID;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getRepairOrderItemID() {
        return this.repairOrderItemID;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getInvoiceItemID() {
        return this.invoiceItemID;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Long getInvoiceID() {
        return this.invoiceID;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Account getAccount() {
        return this.account;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPartNumber() {
        return this.partNumber;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getPartType() {
        return this.partType;
    }

    public final InvoiceItemModel copy(String id, Long invoiceScanItemID, Long invoiceScanID, Long repairOrderItemID, Long invoiceItemID, Long invoiceID, Account account, String partNumber, String partType, String partDescription, String roPartDescription, short receiveQuantity, double unitListPrice, double unitCost, double extendedCost, double discountPercentage, double vendorDiscountPercent, Long purchaseOrderItemID, Integer lineNumber, double marginCost, boolean isFlagged, InvoiceScanFlagReason flagReason, InvoiceScanItemStatus status, boolean hasWarning, boolean isReceived, boolean isOrphaned, boolean isLinkedToRO) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(partNumber, "partNumber");
        Intrinsics.checkNotNullParameter(roPartDescription, "roPartDescription");
        Intrinsics.checkNotNullParameter(status, "status");
        return new InvoiceItemModel(id, invoiceScanItemID, invoiceScanID, repairOrderItemID, invoiceItemID, invoiceID, account, partNumber, partType, partDescription, roPartDescription, receiveQuantity, unitListPrice, unitCost, extendedCost, discountPercentage, vendorDiscountPercent, purchaseOrderItemID, lineNumber, marginCost, isFlagged, flagReason, status, hasWarning, isReceived, isOrphaned, isLinkedToRO);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InvoiceItemModel)) {
            return false;
        }
        InvoiceItemModel invoiceItemModel = (InvoiceItemModel) other;
        return Intrinsics.areEqual(this.id, invoiceItemModel.id) && Intrinsics.areEqual(this.invoiceScanItemID, invoiceItemModel.invoiceScanItemID) && Intrinsics.areEqual(this.invoiceScanID, invoiceItemModel.invoiceScanID) && Intrinsics.areEqual(this.repairOrderItemID, invoiceItemModel.repairOrderItemID) && Intrinsics.areEqual(this.invoiceItemID, invoiceItemModel.invoiceItemID) && Intrinsics.areEqual(this.invoiceID, invoiceItemModel.invoiceID) && Intrinsics.areEqual(this.account, invoiceItemModel.account) && Intrinsics.areEqual(this.partNumber, invoiceItemModel.partNumber) && Intrinsics.areEqual(this.partType, invoiceItemModel.partType) && Intrinsics.areEqual(this.partDescription, invoiceItemModel.partDescription) && Intrinsics.areEqual(this.roPartDescription, invoiceItemModel.roPartDescription) && this.receiveQuantity == invoiceItemModel.receiveQuantity && Double.compare(this.unitListPrice, invoiceItemModel.unitListPrice) == 0 && Double.compare(this.unitCost, invoiceItemModel.unitCost) == 0 && Double.compare(this.extendedCost, invoiceItemModel.extendedCost) == 0 && Double.compare(this.discountPercentage, invoiceItemModel.discountPercentage) == 0 && Double.compare(this.vendorDiscountPercent, invoiceItemModel.vendorDiscountPercent) == 0 && Intrinsics.areEqual(this.purchaseOrderItemID, invoiceItemModel.purchaseOrderItemID) && Intrinsics.areEqual(this.lineNumber, invoiceItemModel.lineNumber) && Double.compare(this.marginCost, invoiceItemModel.marginCost) == 0 && this.isFlagged == invoiceItemModel.isFlagged && this.flagReason == invoiceItemModel.flagReason && this.status == invoiceItemModel.status && this.hasWarning == invoiceItemModel.hasWarning && this.isReceived == invoiceItemModel.isReceived && this.isOrphaned == invoiceItemModel.isOrphaned && this.isLinkedToRO == invoiceItemModel.isLinkedToRO;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        Long l = this.invoiceScanItemID;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.invoiceScanID;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.repairOrderItemID;
        int iHashCode4 = (iHashCode3 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.invoiceItemID;
        int iHashCode5 = (iHashCode4 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Long l5 = this.invoiceID;
        int iHashCode6 = (iHashCode5 + (l5 == null ? 0 : l5.hashCode())) * 31;
        Account account = this.account;
        int iHashCode7 = (((iHashCode6 + (account == null ? 0 : account.hashCode())) * 31) + this.partNumber.hashCode()) * 31;
        String str = this.partType;
        int iHashCode8 = (iHashCode7 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.partDescription;
        int iHashCode9 = (((((((((((((((iHashCode8 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.roPartDescription.hashCode()) * 31) + Short.hashCode(this.receiveQuantity)) * 31) + Double.hashCode(this.unitListPrice)) * 31) + Double.hashCode(this.unitCost)) * 31) + Double.hashCode(this.extendedCost)) * 31) + Double.hashCode(this.discountPercentage)) * 31) + Double.hashCode(this.vendorDiscountPercent)) * 31;
        Long l6 = this.purchaseOrderItemID;
        int iHashCode10 = (iHashCode9 + (l6 == null ? 0 : l6.hashCode())) * 31;
        Integer num = this.lineNumber;
        int iHashCode11 = (((((iHashCode10 + (num == null ? 0 : num.hashCode())) * 31) + Double.hashCode(this.marginCost)) * 31) + Boolean.hashCode(this.isFlagged)) * 31;
        InvoiceScanFlagReason invoiceScanFlagReason = this.flagReason;
        return ((((((((((iHashCode11 + (invoiceScanFlagReason != null ? invoiceScanFlagReason.hashCode() : 0)) * 31) + this.status.hashCode()) * 31) + Boolean.hashCode(this.hasWarning)) * 31) + Boolean.hashCode(this.isReceived)) * 31) + Boolean.hashCode(this.isOrphaned)) * 31) + Boolean.hashCode(this.isLinkedToRO);
    }

    public String toString() {
        String str = this.id;
        Long l = this.invoiceScanItemID;
        Long l2 = this.invoiceScanID;
        Long l3 = this.repairOrderItemID;
        Long l4 = this.invoiceItemID;
        Long l5 = this.invoiceID;
        Account account = this.account;
        String str2 = this.partNumber;
        String str3 = this.partType;
        String str4 = this.partDescription;
        String str5 = this.roPartDescription;
        short s = this.receiveQuantity;
        return "InvoiceItemModel(id=" + str + ", invoiceScanItemID=" + l + ", invoiceScanID=" + l2 + ", repairOrderItemID=" + l3 + ", invoiceItemID=" + l4 + ", invoiceID=" + l5 + ", account=" + account + ", partNumber=" + str2 + ", partType=" + str3 + ", partDescription=" + str4 + ", roPartDescription=" + str5 + ", receiveQuantity=" + ((int) s) + ", unitListPrice=" + this.unitListPrice + ", unitCost=" + this.unitCost + ", extendedCost=" + this.extendedCost + ", discountPercentage=" + this.discountPercentage + ", vendorDiscountPercent=" + this.vendorDiscountPercent + ", purchaseOrderItemID=" + this.purchaseOrderItemID + ", lineNumber=" + this.lineNumber + ", marginCost=" + this.marginCost + ", isFlagged=" + this.isFlagged + ", flagReason=" + this.flagReason + ", status=" + this.status + ", hasWarning=" + this.hasWarning + ", isReceived=" + this.isReceived + ", isOrphaned=" + this.isOrphaned + ", isLinkedToRO=" + this.isLinkedToRO + ")";
    }

    /* JADX INFO: compiled from: InvoiceItemModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/InvoiceItemModel$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/InvoiceItemModel;", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<InvoiceItemModel> serializer() {
            return InvoiceItemModel$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ InvoiceItemModel(int i, String str, Long l, Long l2, Long l3, Long l4, Long l5, Account account, String str2, String str3, String str4, String str5, short s, double d, double d2, double d3, double d4, double d5, Long l6, Integer num, double d6, boolean z, InvoiceScanFlagReason invoiceScanFlagReason, InvoiceScanItemStatus invoiceScanItemStatus, boolean z2, boolean z3, boolean z4, boolean z5, SerializationConstructorMarker serializationConstructorMarker) {
        this.id = (i & 1) == 0 ? Uuid.INSTANCE.random().toString() : str;
        if ((i & 2) == 0) {
            this.invoiceScanItemID = null;
        } else {
            this.invoiceScanItemID = l;
        }
        if ((i & 4) == 0) {
            this.invoiceScanID = null;
        } else {
            this.invoiceScanID = l2;
        }
        if ((i & 8) == 0) {
            this.repairOrderItemID = null;
        } else {
            this.repairOrderItemID = l3;
        }
        if ((i & 16) == 0) {
            this.invoiceItemID = null;
        } else {
            this.invoiceItemID = l4;
        }
        if ((i & 32) == 0) {
            this.invoiceID = null;
        } else {
            this.invoiceID = l5;
        }
        if ((i & 64) == 0) {
            this.account = null;
        } else {
            this.account = account;
        }
        if ((i & 128) == 0) {
            this.partNumber = "";
        } else {
            this.partNumber = str2;
        }
        if ((i & 256) == 0) {
            this.partType = null;
        } else {
            this.partType = str3;
        }
        if ((i & 512) == 0) {
            this.partDescription = "";
        } else {
            this.partDescription = str4;
        }
        if ((i & 1024) == 0) {
            this.roPartDescription = "";
        } else {
            this.roPartDescription = str5;
        }
        if ((i & 2048) == 0) {
            this.receiveQuantity = (short) 0;
        } else {
            this.receiveQuantity = s;
        }
        if ((i & 4096) == 0) {
            this.unitListPrice = 0.0d;
        } else {
            this.unitListPrice = d;
        }
        if ((i & 8192) == 0) {
            this.unitCost = 0.0d;
        } else {
            this.unitCost = d2;
        }
        if ((i & 16384) == 0) {
            this.extendedCost = 0.0d;
        } else {
            this.extendedCost = d3;
        }
        if ((32768 & i) == 0) {
            this.discountPercentage = 0.0d;
        } else {
            this.discountPercentage = d4;
        }
        if ((65536 & i) == 0) {
            this.vendorDiscountPercent = 0.0d;
        } else {
            this.vendorDiscountPercent = d5;
        }
        if ((131072 & i) == 0) {
            this.purchaseOrderItemID = null;
        } else {
            this.purchaseOrderItemID = l6;
        }
        if ((262144 & i) == 0) {
            this.lineNumber = null;
        } else {
            this.lineNumber = num;
        }
        this.marginCost = (524288 & i) != 0 ? d6 : 0.0d;
        if ((1048576 & i) == 0) {
            this.isFlagged = false;
        } else {
            this.isFlagged = z;
        }
        if ((2097152 & i) == 0) {
            this.flagReason = null;
        } else {
            this.flagReason = invoiceScanFlagReason;
        }
        this.status = (4194304 & i) == 0 ? InvoiceScanItemStatus.Scan : invoiceScanItemStatus;
        if ((8388608 & i) == 0) {
            this.hasWarning = false;
        } else {
            this.hasWarning = z2;
        }
        if ((16777216 & i) == 0) {
            this.isReceived = false;
        } else {
            this.isReceived = z3;
        }
        if ((33554432 & i) == 0) {
            this.isOrphaned = false;
        } else {
            this.isOrphaned = z4;
        }
        if ((i & 67108864) == 0) {
            this.isLinkedToRO = false;
        } else {
            this.isLinkedToRO = z5;
        }
    }

    public InvoiceItemModel(String id, Long l, Long l2, Long l3, Long l4, Long l5, Account account, String partNumber, String str, String str2, String roPartDescription, short s, double d, double d2, double d3, double d4, double d5, Long l6, Integer num, double d6, boolean z, InvoiceScanFlagReason invoiceScanFlagReason, InvoiceScanItemStatus status, boolean z2, boolean z3, boolean z4, boolean z5) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(partNumber, "partNumber");
        Intrinsics.checkNotNullParameter(roPartDescription, "roPartDescription");
        Intrinsics.checkNotNullParameter(status, "status");
        this.id = id;
        this.invoiceScanItemID = l;
        this.invoiceScanID = l2;
        this.repairOrderItemID = l3;
        this.invoiceItemID = l4;
        this.invoiceID = l5;
        this.account = account;
        this.partNumber = partNumber;
        this.partType = str;
        this.partDescription = str2;
        this.roPartDescription = roPartDescription;
        this.receiveQuantity = s;
        this.unitListPrice = d;
        this.unitCost = d2;
        this.extendedCost = d3;
        this.discountPercentage = d4;
        this.vendorDiscountPercent = d5;
        this.purchaseOrderItemID = l6;
        this.lineNumber = num;
        this.marginCost = d6;
        this.isFlagged = z;
        this.flagReason = invoiceScanFlagReason;
        this.status = status;
        this.hasWarning = z2;
        this.isReceived = z3;
        this.isOrphaned = z4;
        this.isLinkedToRO = z5;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$parts(InvoiceItemModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.id, Uuid.INSTANCE.random().toString())) {
            output.encodeStringElement(serialDesc, 0, self.id);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.invoiceScanItemID != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, LongSerializer.INSTANCE, self.invoiceScanItemID);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.invoiceScanID != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, LongSerializer.INSTANCE, self.invoiceScanID);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.repairOrderItemID != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, LongSerializer.INSTANCE, self.repairOrderItemID);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.invoiceItemID != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, LongSerializer.INSTANCE, self.invoiceItemID);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.invoiceID != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, LongSerializer.INSTANCE, self.invoiceID);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.account != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, Account$$serializer.INSTANCE, self.account);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || !Intrinsics.areEqual(self.partNumber, "")) {
            output.encodeStringElement(serialDesc, 7, self.partNumber);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.partType != null) {
            output.encodeNullableSerializableElement(serialDesc, 8, StringSerializer.INSTANCE, self.partType);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || !Intrinsics.areEqual(self.partDescription, "")) {
            output.encodeNullableSerializableElement(serialDesc, 9, StringSerializer.INSTANCE, self.partDescription);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || !Intrinsics.areEqual(self.roPartDescription, "")) {
            output.encodeStringElement(serialDesc, 10, self.roPartDescription);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || self.receiveQuantity != 0) {
            output.encodeShortElement(serialDesc, 11, self.receiveQuantity);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 12) || Double.compare(self.unitListPrice, 0.0d) != 0) {
            output.encodeDoubleElement(serialDesc, 12, self.unitListPrice);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 13) || Double.compare(self.unitCost, 0.0d) != 0) {
            output.encodeDoubleElement(serialDesc, 13, self.unitCost);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 14) || Double.compare(self.extendedCost, 0.0d) != 0) {
            output.encodeDoubleElement(serialDesc, 14, self.extendedCost);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 15) || Double.compare(self.discountPercentage, 0.0d) != 0) {
            output.encodeDoubleElement(serialDesc, 15, self.discountPercentage);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 16) || Double.compare(self.vendorDiscountPercent, 0.0d) != 0) {
            output.encodeDoubleElement(serialDesc, 16, self.vendorDiscountPercent);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 17) || self.purchaseOrderItemID != null) {
            output.encodeNullableSerializableElement(serialDesc, 17, LongSerializer.INSTANCE, self.purchaseOrderItemID);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 18) || self.lineNumber != null) {
            output.encodeNullableSerializableElement(serialDesc, 18, IntSerializer.INSTANCE, self.lineNumber);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 19) || Double.compare(self.marginCost, 0.0d) != 0) {
            output.encodeDoubleElement(serialDesc, 19, self.marginCost);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 20) || self.isFlagged) {
            output.encodeBooleanElement(serialDesc, 20, self.isFlagged);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 21) || self.flagReason != null) {
            output.encodeNullableSerializableElement(serialDesc, 21, lazyArr[21].getValue(), self.flagReason);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 22) || self.status != InvoiceScanItemStatus.Scan) {
            output.encodeSerializableElement(serialDesc, 22, lazyArr[22].getValue(), self.status);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 23) || self.hasWarning) {
            output.encodeBooleanElement(serialDesc, 23, self.hasWarning);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 24) || self.isReceived) {
            output.encodeBooleanElement(serialDesc, 24, self.isReceived);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 25) || self.isOrphaned) {
            output.encodeBooleanElement(serialDesc, 25, self.isOrphaned);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 26) || self.isLinkedToRO) {
            output.encodeBooleanElement(serialDesc, 26, self.isLinkedToRO);
        }
    }

    public /* synthetic */ InvoiceItemModel(String str, Long l, Long l2, Long l3, Long l4, Long l5, Account account, String str2, String str3, String str4, String str5, short s, double d, double d2, double d3, double d4, double d5, Long l6, Integer num, double d6, boolean z, InvoiceScanFlagReason invoiceScanFlagReason, InvoiceScanItemStatus invoiceScanItemStatus, boolean z2, boolean z3, boolean z4, boolean z5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? Uuid.INSTANCE.random().toString() : str, (i & 2) != 0 ? null : l, (i & 4) != 0 ? null : l2, (i & 8) != 0 ? null : l3, (i & 16) != 0 ? null : l4, (i & 32) != 0 ? null : l5, (i & 64) != 0 ? null : account, (i & 128) != 0 ? "" : str2, (i & 256) != 0 ? null : str3, (i & 512) != 0 ? "" : str4, (i & 1024) == 0 ? str5 : "", (i & 2048) != 0 ? (short) 0 : s, (i & 4096) != 0 ? 0.0d : d, (i & 8192) != 0 ? 0.0d : d2, (i & 16384) != 0 ? 0.0d : d3, (32768 & i) != 0 ? 0.0d : d4, (65536 & i) != 0 ? 0.0d : d5, (131072 & i) != 0 ? null : l6, (i & 262144) != 0 ? null : num, (i & 524288) == 0 ? d6 : 0.0d, (i & 1048576) != 0 ? false : z, (i & 2097152) == 0 ? invoiceScanFlagReason : null, (i & 4194304) != 0 ? InvoiceScanItemStatus.Scan : invoiceScanItemStatus, (i & 8388608) != 0 ? false : z2, (i & 16777216) != 0 ? false : z3, (i & GroupFlagsKt.HasAuxSlotFlag) != 0 ? false : z4, (i & 67108864) != 0 ? false : z5);
    }

    public final String getId() {
        return this.id;
    }

    public final Long getInvoiceScanItemID() {
        return this.invoiceScanItemID;
    }

    public final Long getInvoiceScanID() {
        return this.invoiceScanID;
    }

    public final Long getRepairOrderItemID() {
        return this.repairOrderItemID;
    }

    public final Long getInvoiceItemID() {
        return this.invoiceItemID;
    }

    public final Long getInvoiceID() {
        return this.invoiceID;
    }

    public final Account getAccount() {
        return this.account;
    }

    public final String getPartNumber() {
        return this.partNumber;
    }

    public final String getPartType() {
        return this.partType;
    }

    public final String getPartDescription() {
        return this.partDescription;
    }

    public final String getRoPartDescription() {
        return this.roPartDescription;
    }

    public final short getReceiveQuantity() {
        return this.receiveQuantity;
    }

    public final double getUnitListPrice() {
        return this.unitListPrice;
    }

    public final double getUnitCost() {
        return this.unitCost;
    }

    public final double getExtendedCost() {
        return this.extendedCost;
    }

    public final double getDiscountPercentage() {
        return this.discountPercentage;
    }

    public final double getVendorDiscountPercent() {
        return this.vendorDiscountPercent;
    }

    public final Long getPurchaseOrderItemID() {
        return this.purchaseOrderItemID;
    }

    public final Integer getLineNumber() {
        return this.lineNumber;
    }

    public final double getMarginCost() {
        return this.marginCost;
    }

    public final boolean isFlagged() {
        return this.isFlagged;
    }

    public final InvoiceScanFlagReason getFlagReason() {
        return this.flagReason;
    }

    public final InvoiceScanItemStatus getStatus() {
        return this.status;
    }

    public final boolean getHasWarning() {
        return this.hasWarning;
    }

    public final boolean isReceived() {
        return this.isReceived;
    }

    public final boolean isOrphaned() {
        return this.isOrphaned;
    }

    public final boolean isLinkedToRO() {
        return this.isLinkedToRO;
    }

    public final InvoiceScanItem toInvoiceScanItem$parts() throws CCCException {
        Account account = this.account;
        if (account == null) {
            throw new CCCException("Part Account cannot be null", null, 2, null);
        }
        Long l = this.invoiceScanItemID;
        Long l2 = this.invoiceScanID;
        Long l3 = this.repairOrderItemID;
        String str = this.partNumber;
        String name = this.partType;
        if (name == null && (name = account.getName()) == null) {
            name = "Other";
        }
        String str2 = name;
        String str3 = this.partDescription;
        if (str3 == null) {
            str3 = "";
        }
        return new InvoiceScanItem(l, l2, l3, this.purchaseOrderItemID, str, str3, str2, this.receiveQuantity, this.unitListPrice, this.unitCost, this.vendorDiscountPercent, this.extendedCost, this.discountPercentage, this.account, this.lineNumber, this.isReceived, this.flagReason, this.status);
    }

    public final boolean isFlaggedAsMissingFromOrder() {
        return this.isFlagged && this.flagReason == InvoiceScanFlagReason.MissingFromOrder;
    }

    public final boolean isReceivedAndFlagged() {
        return this.isReceived && this.isFlagged;
    }

    public final boolean isPending() {
        return (this.isReceived || this.isFlagged) ? false : true;
    }

    public final String getFlagActionTitle() {
        if (this.isFlagged) {
            return "Unflag";
        }
        return "Flag";
    }

    public final String getReceiveActionTitle() {
        if (this.isReceived) {
            return "Pending";
        }
        return "Receive";
    }
}
