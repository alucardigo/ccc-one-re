package com.cccis.cccone.domainObjects.rfcloud.vendor;

import androidx.autofill.HintConstants;
import androidx.compose.runtime.composer.linkbuffer.GroupFlagsKt;
import com.cccis.cccone.domainObjects.rfcloud.invoice.InvoicePaymentType;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: Vendor.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\bL\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u0086\u00012\u00020\u0001:\u0004\u0085\u0001\u0086\u0001BÁ\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0010\u001a\u00020\r\u0012\u0006\u0010\u0011\u001a\u00020\r\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0017\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0015\u0012\u0006\u0010\u0019\u001a\u00020\u0015\u0012\u0006\u0010\u001a\u001a\u00020\u0015\u0012\u0006\u0010\u001b\u001a\u00020\u0015\u0012\u0006\u0010\u001c\u001a\u00020\u0015\u0012\u0006\u0010\u001d\u001a\u00020\u0015\u0012\u0006\u0010\u001e\u001a\u00020\u0015\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010 \u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010!\u001a\u00020\u0015\u0012\b\u0010\"\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010#\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010$\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010%\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010&\u001a\u00020\u0015\u0012\b\u0010'\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010(\u001a\u0004\u0018\u00010\n\u0012\b\u0010)\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010*\u001a\u00020\n\u0012\u0006\u0010+\u001a\u00020\u0015¢\u0006\u0004\b,\u0010-Bá\u0002\b\u0010\u0012\u0006\u0010.\u001a\u00020\n\u0012\u0006\u0010/\u001a\u00020\n\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0010\u001a\u00020\r\u0012\u0006\u0010\u0011\u001a\u00020\r\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0017\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0015\u0012\u0006\u0010\u0019\u001a\u00020\u0015\u0012\u0006\u0010\u001a\u001a\u00020\u0015\u0012\u0006\u0010\u001b\u001a\u00020\u0015\u0012\u0006\u0010\u001c\u001a\u00020\u0015\u0012\u0006\u0010\u001d\u001a\u00020\u0015\u0012\u0006\u0010\u001e\u001a\u00020\u0015\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010 \u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010!\u001a\u00020\u0015\u0012\b\u0010\"\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010#\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010$\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010%\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010&\u001a\u00020\u0015\u0012\b\u0010'\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010(\u001a\u0004\u0018\u00010\n\u0012\b\u0010)\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010*\u001a\u00020\n\u0012\u0006\u0010+\u001a\u00020\u0015\u0012\b\u00100\u001a\u0004\u0018\u000101¢\u0006\u0004\b,\u00102J\t\u0010S\u001a\u00020\u0003HÆ\u0003J\t\u0010T\u001a\u00020\u0005HÆ\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010X\u001a\u00020\nHÆ\u0003J\t\u0010Y\u001a\u00020\nHÆ\u0003J\t\u0010Z\u001a\u00020\rHÆ\u0003J\t\u0010[\u001a\u00020\rHÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010]\u001a\u00020\rHÆ\u0003J\t\u0010^\u001a\u00020\rHÆ\u0003J\t\u0010_\u001a\u00020\u0013HÆ\u0003J\t\u0010`\u001a\u00020\u0015HÆ\u0003J\t\u0010a\u001a\u00020\u0015HÆ\u0003J\t\u0010b\u001a\u00020\u0015HÆ\u0003J\t\u0010c\u001a\u00020\u0015HÆ\u0003J\t\u0010d\u001a\u00020\u0015HÆ\u0003J\t\u0010e\u001a\u00020\u0015HÆ\u0003J\t\u0010f\u001a\u00020\u0015HÆ\u0003J\t\u0010g\u001a\u00020\u0015HÆ\u0003J\t\u0010h\u001a\u00020\u0015HÆ\u0003J\t\u0010i\u001a\u00020\u0015HÆ\u0003J\u000b\u0010j\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010k\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010l\u001a\u00020\u0015HÆ\u0003J\u000b\u0010m\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010n\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010o\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010p\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010q\u001a\u00020\u0015HÆ\u0003J\u000b\u0010r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010s\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010OJ\u0010\u0010t\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010OJ\t\u0010u\u001a\u00020\nHÆ\u0003J\t\u0010v\u001a\u00020\u0015HÆ\u0003J\u0090\u0003\u0010w\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\r2\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00152\b\b\u0002\u0010\u0019\u001a\u00020\u00152\b\b\u0002\u0010\u001a\u001a\u00020\u00152\b\b\u0002\u0010\u001b\u001a\u00020\u00152\b\b\u0002\u0010\u001c\u001a\u00020\u00152\b\b\u0002\u0010\u001d\u001a\u00020\u00152\b\b\u0002\u0010\u001e\u001a\u00020\u00152\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010!\u001a\u00020\u00152\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010&\u001a\u00020\u00152\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010*\u001a\u00020\n2\b\b\u0002\u0010+\u001a\u00020\u0015HÆ\u0001¢\u0006\u0002\u0010xJ\u0014\u0010y\u001a\u00020\u00152\b\u0010z\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010{\u001a\u00020\nHÖ\u0081\u0004J\n\u0010|\u001a\u00020\u0005HÖ\u0081\u0004J*\u0010}\u001a\u00020~2\u0006\u0010\u007f\u001a\u00020\u00002\b\u0010\u0080\u0001\u001a\u00030\u0081\u00012\b\u0010\u0082\u0001\u001a\u00030\u0083\u0001H\u0001¢\u0006\u0003\b\u0084\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b7\u00106R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b8\u00106R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b9\u00106R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b<\u0010;R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b?\u0010>R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b@\u00106R\u0011\u0010\u0010\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\bA\u0010>R\u0011\u0010\u0011\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\bB\u0010>R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\bC\u0010DR\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010ER\u0011\u0010\u0016\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010ER\u0011\u0010\u0017\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010ER\u0011\u0010\u0018\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010ER\u0011\u0010\u0019\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010ER\u0011\u0010\u001a\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010ER\u0011\u0010\u001b\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010ER\u0011\u0010\u001c\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010ER\u0011\u0010\u001d\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010ER\u0011\u0010\u001e\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010ER\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bF\u00106R\u0013\u0010 \u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bG\u00106R\u0011\u0010!\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b!\u0010ER\u0013\u0010\"\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bH\u00106R\u0013\u0010#\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bI\u00106R\u0013\u0010$\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bJ\u00106R\u0013\u0010%\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bK\u00106R\u0011\u0010&\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\bL\u0010ER\u0013\u0010'\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bM\u00106R\u0015\u0010(\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010P\u001a\u0004\bN\u0010OR\u0015\u0010)\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010P\u001a\u0004\bQ\u0010OR\u0011\u0010*\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\bR\u0010;R\u0011\u0010+\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b+\u0010E¨\u0006\u0087\u0001"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/vendor/Vendor;", "", "id", "", "name", "", "webAddress", HintConstants.AUTOFILL_HINT_EMAIL_ADDRESS, "accountNumber", "paymentTermDays", "", "averageDeliveryDays", "discountPercent", "", "rebatePercent", "purchaseOrderFooter", "restockChargePercent", "restockFlatFee", "defaultInvoicePaymentType", "Lcom/cccis/cccone/domainObjects/rfcloud/invoice/InvoicePaymentType;", "isPartOrSubletVendor", "", "isPartVendor", "isSubletVendor", "isRentalVendor", "isTowVendor", "isOtherVendor", "isFaxNotified", "isPreferredVendor", "isPrimaryDealer", "isElectronicOemVendor", "notificationFaxNumber", "notificationFaxExtension", "isEmailNotified", "notificationEmail", "notificationEmail2", "notificationEmail3", "notes", "allowElectronicOrdering", "masterVendorLocationName", "masterVendorID", "masterVendorLocationID", "repairerID", "isPreferredOemConfigured", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIDDLjava/lang/String;DDLcom/cccis/cccone/domainObjects/rfcloud/invoice/InvoicePaymentType;ZZZZZZZZZZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;IZ)V", "seen0", "seen1", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IIJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIDDLjava/lang/String;DDLcom/cccis/cccone/domainObjects/rfcloud/invoice/InvoicePaymentType;ZZZZZZZZZZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;IZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()J", "getName", "()Ljava/lang/String;", "getWebAddress", "getEmailAddress", "getAccountNumber", "getPaymentTermDays", "()I", "getAverageDeliveryDays", "getDiscountPercent", "()D", "getRebatePercent", "getPurchaseOrderFooter", "getRestockChargePercent", "getRestockFlatFee", "getDefaultInvoicePaymentType", "()Lcom/cccis/cccone/domainObjects/rfcloud/invoice/InvoicePaymentType;", "()Z", "getNotificationFaxNumber", "getNotificationFaxExtension", "getNotificationEmail", "getNotificationEmail2", "getNotificationEmail3", "getNotes", "getAllowElectronicOrdering", "getMasterVendorLocationName", "getMasterVendorID", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMasterVendorLocationID", "getRepairerID", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "copy", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIDDLjava/lang/String;DDLcom/cccis/cccone/domainObjects/rfcloud/invoice/InvoicePaymentType;ZZZZZZZZZZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;IZ)Lcom/cccis/cccone/domainObjects/rfcloud/vendor/Vendor;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$domainObjects", "$serializer", "Companion", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class Vendor {
    private final String accountNumber;
    private final boolean allowElectronicOrdering;
    private final int averageDeliveryDays;
    private final InvoicePaymentType defaultInvoicePaymentType;
    private final double discountPercent;
    private final String emailAddress;
    private final long id;
    private final boolean isElectronicOemVendor;
    private final boolean isEmailNotified;
    private final boolean isFaxNotified;
    private final boolean isOtherVendor;
    private final boolean isPartOrSubletVendor;
    private final boolean isPartVendor;
    private final boolean isPreferredOemConfigured;
    private final boolean isPreferredVendor;
    private final boolean isPrimaryDealer;
    private final boolean isRentalVendor;
    private final boolean isSubletVendor;
    private final boolean isTowVendor;
    private final Integer masterVendorID;
    private final Integer masterVendorLocationID;
    private final String masterVendorLocationName;
    private final String name;
    private final String notes;
    private final String notificationEmail;
    private final String notificationEmail2;
    private final String notificationEmail3;
    private final String notificationFaxExtension;
    private final String notificationFaxNumber;
    private final int paymentTermDays;
    private final String purchaseOrderFooter;
    private final double rebatePercent;
    private final int repairerID;
    private final double restockChargePercent;
    private final double restockFlatFee;
    private final String webAddress;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, null, null, null, null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.domainObjects.rfcloud.vendor.Vendor$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Vendor._childSerializers$_anonymous_();
        }
    }), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return InvoicePaymentType.INSTANCE.serializer();
    }

    public static /* synthetic */ Vendor copy$default(Vendor vendor, long j, String str, String str2, String str3, String str4, int i, int i2, double d, double d2, String str5, double d3, double d4, InvoicePaymentType invoicePaymentType, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, String str6, String str7, boolean z11, String str8, String str9, String str10, String str11, boolean z12, String str12, Integer num, Integer num2, int i3, boolean z13, int i4, int i5, Object obj) {
        boolean z14;
        int i6;
        long j2 = (i4 & 1) != 0 ? vendor.id : j;
        String str13 = (i4 & 2) != 0 ? vendor.name : str;
        String str14 = (i4 & 4) != 0 ? vendor.webAddress : str2;
        String str15 = (i4 & 8) != 0 ? vendor.emailAddress : str3;
        String str16 = (i4 & 16) != 0 ? vendor.accountNumber : str4;
        int i7 = (i4 & 32) != 0 ? vendor.paymentTermDays : i;
        int i8 = (i4 & 64) != 0 ? vendor.averageDeliveryDays : i2;
        double d5 = (i4 & 128) != 0 ? vendor.discountPercent : d;
        double d6 = (i4 & 256) != 0 ? vendor.rebatePercent : d2;
        String str17 = (i4 & 512) != 0 ? vendor.purchaseOrderFooter : str5;
        double d7 = (i4 & 1024) != 0 ? vendor.restockChargePercent : d3;
        double d8 = (i4 & 2048) != 0 ? vendor.restockFlatFee : d4;
        InvoicePaymentType invoicePaymentType2 = (i4 & 4096) != 0 ? vendor.defaultInvoicePaymentType : invoicePaymentType;
        boolean z15 = (i4 & 8192) != 0 ? vendor.isPartOrSubletVendor : z;
        InvoicePaymentType invoicePaymentType3 = invoicePaymentType2;
        boolean z16 = (i4 & 16384) != 0 ? vendor.isPartVendor : z2;
        boolean z17 = (i4 & 32768) != 0 ? vendor.isSubletVendor : z3;
        boolean z18 = (i4 & 65536) != 0 ? vendor.isRentalVendor : z4;
        boolean z19 = (i4 & 131072) != 0 ? vendor.isTowVendor : z5;
        boolean z20 = (i4 & 262144) != 0 ? vendor.isOtherVendor : z6;
        boolean z21 = (i4 & 524288) != 0 ? vendor.isFaxNotified : z7;
        boolean z22 = (i4 & 1048576) != 0 ? vendor.isPreferredVendor : z8;
        boolean z23 = (i4 & 2097152) != 0 ? vendor.isPrimaryDealer : z9;
        boolean z24 = (i4 & 4194304) != 0 ? vendor.isElectronicOemVendor : z10;
        String str18 = (i4 & 8388608) != 0 ? vendor.notificationFaxNumber : str6;
        String str19 = (i4 & 16777216) != 0 ? vendor.notificationFaxExtension : str7;
        boolean z25 = (i4 & GroupFlagsKt.HasAuxSlotFlag) != 0 ? vendor.isEmailNotified : z11;
        String str20 = (i4 & 67108864) != 0 ? vendor.notificationEmail : str8;
        String str21 = (i4 & GroupFlagsKt.HasRecompositionRequiredFlag) != 0 ? vendor.notificationEmail2 : str9;
        String str22 = (i4 & 268435456) != 0 ? vendor.notificationEmail3 : str10;
        String str23 = (i4 & GroupFlagsKt.HasMovableContentFlag) != 0 ? vendor.notes : str11;
        boolean z26 = (i4 & 1073741824) != 0 ? vendor.allowElectronicOrdering : z12;
        String str24 = (i4 & Integer.MIN_VALUE) != 0 ? vendor.masterVendorLocationName : str12;
        Integer num3 = (i5 & 1) != 0 ? vendor.masterVendorID : num;
        Integer num4 = (i5 & 2) != 0 ? vendor.masterVendorLocationID : num2;
        int i9 = (i5 & 4) != 0 ? vendor.repairerID : i3;
        if ((i5 & 8) != 0) {
            i6 = i9;
            z14 = vendor.isPreferredOemConfigured;
        } else {
            z14 = z13;
            i6 = i9;
        }
        return vendor.copy(j2, str13, str14, str15, str16, i7, i8, d5, d6, str17, d7, d8, invoicePaymentType3, z15, z16, z17, z18, z19, z20, z21, z22, z23, z24, str18, str19, z25, str20, str21, str22, str23, z26, str24, num3, num4, i6, z14);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getPurchaseOrderFooter() {
        return this.purchaseOrderFooter;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final double getRestockChargePercent() {
        return this.restockChargePercent;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final double getRestockFlatFee() {
        return this.restockFlatFee;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final InvoicePaymentType getDefaultInvoicePaymentType() {
        return this.defaultInvoicePaymentType;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getIsPartOrSubletVendor() {
        return this.isPartOrSubletVendor;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getIsPartVendor() {
        return this.isPartVendor;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final boolean getIsSubletVendor() {
        return this.isSubletVendor;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final boolean getIsRentalVendor() {
        return this.isRentalVendor;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final boolean getIsTowVendor() {
        return this.isTowVendor;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final boolean getIsOtherVendor() {
        return this.isOtherVendor;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final boolean getIsFaxNotified() {
        return this.isFaxNotified;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final boolean getIsPreferredVendor() {
        return this.isPreferredVendor;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final boolean getIsPrimaryDealer() {
        return this.isPrimaryDealer;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final boolean getIsElectronicOemVendor() {
        return this.isElectronicOemVendor;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getNotificationFaxNumber() {
        return this.notificationFaxNumber;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getNotificationFaxExtension() {
        return this.notificationFaxExtension;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final boolean getIsEmailNotified() {
        return this.isEmailNotified;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final String getNotificationEmail() {
        return this.notificationEmail;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final String getNotificationEmail2() {
        return this.notificationEmail2;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final String getNotificationEmail3() {
        return this.notificationEmail3;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getWebAddress() {
        return this.webAddress;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final String getNotes() {
        return this.notes;
    }

    /* JADX INFO: renamed from: component31, reason: from getter */
    public final boolean getAllowElectronicOrdering() {
        return this.allowElectronicOrdering;
    }

    /* JADX INFO: renamed from: component32, reason: from getter */
    public final String getMasterVendorLocationName() {
        return this.masterVendorLocationName;
    }

    /* JADX INFO: renamed from: component33, reason: from getter */
    public final Integer getMasterVendorID() {
        return this.masterVendorID;
    }

    /* JADX INFO: renamed from: component34, reason: from getter */
    public final Integer getMasterVendorLocationID() {
        return this.masterVendorLocationID;
    }

    /* JADX INFO: renamed from: component35, reason: from getter */
    public final int getRepairerID() {
        return this.repairerID;
    }

    /* JADX INFO: renamed from: component36, reason: from getter */
    public final boolean getIsPreferredOemConfigured() {
        return this.isPreferredOemConfigured;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEmailAddress() {
        return this.emailAddress;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAccountNumber() {
        return this.accountNumber;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getPaymentTermDays() {
        return this.paymentTermDays;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getAverageDeliveryDays() {
        return this.averageDeliveryDays;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final double getDiscountPercent() {
        return this.discountPercent;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final double getRebatePercent() {
        return this.rebatePercent;
    }

    public final Vendor copy(long id, String name, String webAddress, String emailAddress, String accountNumber, int paymentTermDays, int averageDeliveryDays, double discountPercent, double rebatePercent, String purchaseOrderFooter, double restockChargePercent, double restockFlatFee, InvoicePaymentType defaultInvoicePaymentType, boolean isPartOrSubletVendor, boolean isPartVendor, boolean isSubletVendor, boolean isRentalVendor, boolean isTowVendor, boolean isOtherVendor, boolean isFaxNotified, boolean isPreferredVendor, boolean isPrimaryDealer, boolean isElectronicOemVendor, String notificationFaxNumber, String notificationFaxExtension, boolean isEmailNotified, String notificationEmail, String notificationEmail2, String notificationEmail3, String notes, boolean allowElectronicOrdering, String masterVendorLocationName, Integer masterVendorID, Integer masterVendorLocationID, int repairerID, boolean isPreferredOemConfigured) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(defaultInvoicePaymentType, "defaultInvoicePaymentType");
        return new Vendor(id, name, webAddress, emailAddress, accountNumber, paymentTermDays, averageDeliveryDays, discountPercent, rebatePercent, purchaseOrderFooter, restockChargePercent, restockFlatFee, defaultInvoicePaymentType, isPartOrSubletVendor, isPartVendor, isSubletVendor, isRentalVendor, isTowVendor, isOtherVendor, isFaxNotified, isPreferredVendor, isPrimaryDealer, isElectronicOemVendor, notificationFaxNumber, notificationFaxExtension, isEmailNotified, notificationEmail, notificationEmail2, notificationEmail3, notes, allowElectronicOrdering, masterVendorLocationName, masterVendorID, masterVendorLocationID, repairerID, isPreferredOemConfigured);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Vendor)) {
            return false;
        }
        Vendor vendor = (Vendor) other;
        return this.id == vendor.id && Intrinsics.areEqual(this.name, vendor.name) && Intrinsics.areEqual(this.webAddress, vendor.webAddress) && Intrinsics.areEqual(this.emailAddress, vendor.emailAddress) && Intrinsics.areEqual(this.accountNumber, vendor.accountNumber) && this.paymentTermDays == vendor.paymentTermDays && this.averageDeliveryDays == vendor.averageDeliveryDays && Double.compare(this.discountPercent, vendor.discountPercent) == 0 && Double.compare(this.rebatePercent, vendor.rebatePercent) == 0 && Intrinsics.areEqual(this.purchaseOrderFooter, vendor.purchaseOrderFooter) && Double.compare(this.restockChargePercent, vendor.restockChargePercent) == 0 && Double.compare(this.restockFlatFee, vendor.restockFlatFee) == 0 && this.defaultInvoicePaymentType == vendor.defaultInvoicePaymentType && this.isPartOrSubletVendor == vendor.isPartOrSubletVendor && this.isPartVendor == vendor.isPartVendor && this.isSubletVendor == vendor.isSubletVendor && this.isRentalVendor == vendor.isRentalVendor && this.isTowVendor == vendor.isTowVendor && this.isOtherVendor == vendor.isOtherVendor && this.isFaxNotified == vendor.isFaxNotified && this.isPreferredVendor == vendor.isPreferredVendor && this.isPrimaryDealer == vendor.isPrimaryDealer && this.isElectronicOemVendor == vendor.isElectronicOemVendor && Intrinsics.areEqual(this.notificationFaxNumber, vendor.notificationFaxNumber) && Intrinsics.areEqual(this.notificationFaxExtension, vendor.notificationFaxExtension) && this.isEmailNotified == vendor.isEmailNotified && Intrinsics.areEqual(this.notificationEmail, vendor.notificationEmail) && Intrinsics.areEqual(this.notificationEmail2, vendor.notificationEmail2) && Intrinsics.areEqual(this.notificationEmail3, vendor.notificationEmail3) && Intrinsics.areEqual(this.notes, vendor.notes) && this.allowElectronicOrdering == vendor.allowElectronicOrdering && Intrinsics.areEqual(this.masterVendorLocationName, vendor.masterVendorLocationName) && Intrinsics.areEqual(this.masterVendorID, vendor.masterVendorID) && Intrinsics.areEqual(this.masterVendorLocationID, vendor.masterVendorLocationID) && this.repairerID == vendor.repairerID && this.isPreferredOemConfigured == vendor.isPreferredOemConfigured;
    }

    public int hashCode() {
        int iHashCode = ((Long.hashCode(this.id) * 31) + this.name.hashCode()) * 31;
        String str = this.webAddress;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.emailAddress;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.accountNumber;
        int iHashCode4 = (((((((((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + Integer.hashCode(this.paymentTermDays)) * 31) + Integer.hashCode(this.averageDeliveryDays)) * 31) + Double.hashCode(this.discountPercent)) * 31) + Double.hashCode(this.rebatePercent)) * 31;
        String str4 = this.purchaseOrderFooter;
        int iHashCode5 = (((((((((((((((((((((((((((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + Double.hashCode(this.restockChargePercent)) * 31) + Double.hashCode(this.restockFlatFee)) * 31) + this.defaultInvoicePaymentType.hashCode()) * 31) + Boolean.hashCode(this.isPartOrSubletVendor)) * 31) + Boolean.hashCode(this.isPartVendor)) * 31) + Boolean.hashCode(this.isSubletVendor)) * 31) + Boolean.hashCode(this.isRentalVendor)) * 31) + Boolean.hashCode(this.isTowVendor)) * 31) + Boolean.hashCode(this.isOtherVendor)) * 31) + Boolean.hashCode(this.isFaxNotified)) * 31) + Boolean.hashCode(this.isPreferredVendor)) * 31) + Boolean.hashCode(this.isPrimaryDealer)) * 31) + Boolean.hashCode(this.isElectronicOemVendor)) * 31;
        String str5 = this.notificationFaxNumber;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.notificationFaxExtension;
        int iHashCode7 = (((iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31) + Boolean.hashCode(this.isEmailNotified)) * 31;
        String str7 = this.notificationEmail;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.notificationEmail2;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.notificationEmail3;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.notes;
        int iHashCode11 = (((iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31) + Boolean.hashCode(this.allowElectronicOrdering)) * 31;
        String str11 = this.masterVendorLocationName;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        Integer num = this.masterVendorID;
        int iHashCode13 = (iHashCode12 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.masterVendorLocationID;
        return ((((iHashCode13 + (num2 != null ? num2.hashCode() : 0)) * 31) + Integer.hashCode(this.repairerID)) * 31) + Boolean.hashCode(this.isPreferredOemConfigured);
    }

    public String toString() {
        return "Vendor(id=" + this.id + ", name=" + this.name + ", webAddress=" + this.webAddress + ", emailAddress=" + this.emailAddress + ", accountNumber=" + this.accountNumber + ", paymentTermDays=" + this.paymentTermDays + ", averageDeliveryDays=" + this.averageDeliveryDays + ", discountPercent=" + this.discountPercent + ", rebatePercent=" + this.rebatePercent + ", purchaseOrderFooter=" + this.purchaseOrderFooter + ", restockChargePercent=" + this.restockChargePercent + ", restockFlatFee=" + this.restockFlatFee + ", defaultInvoicePaymentType=" + this.defaultInvoicePaymentType + ", isPartOrSubletVendor=" + this.isPartOrSubletVendor + ", isPartVendor=" + this.isPartVendor + ", isSubletVendor=" + this.isSubletVendor + ", isRentalVendor=" + this.isRentalVendor + ", isTowVendor=" + this.isTowVendor + ", isOtherVendor=" + this.isOtherVendor + ", isFaxNotified=" + this.isFaxNotified + ", isPreferredVendor=" + this.isPreferredVendor + ", isPrimaryDealer=" + this.isPrimaryDealer + ", isElectronicOemVendor=" + this.isElectronicOemVendor + ", notificationFaxNumber=" + this.notificationFaxNumber + ", notificationFaxExtension=" + this.notificationFaxExtension + ", isEmailNotified=" + this.isEmailNotified + ", notificationEmail=" + this.notificationEmail + ", notificationEmail2=" + this.notificationEmail2 + ", notificationEmail3=" + this.notificationEmail3 + ", notes=" + this.notes + ", allowElectronicOrdering=" + this.allowElectronicOrdering + ", masterVendorLocationName=" + this.masterVendorLocationName + ", masterVendorID=" + this.masterVendorID + ", masterVendorLocationID=" + this.masterVendorLocationID + ", repairerID=" + this.repairerID + ", isPreferredOemConfigured=" + this.isPreferredOemConfigured + ")";
    }

    /* JADX INFO: compiled from: Vendor.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/vendor/Vendor$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/domainObjects/rfcloud/vendor/Vendor;", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<Vendor> serializer() {
            return Vendor$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ Vendor(int i, int i2, long j, String str, String str2, String str3, String str4, int i3, int i4, double d, double d2, String str5, double d3, double d4, InvoicePaymentType invoicePaymentType, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, String str6, String str7, boolean z11, String str8, String str9, String str10, String str11, boolean z12, String str12, Integer num, Integer num2, int i5, boolean z13, SerializationConstructorMarker serializationConstructorMarker) {
        if ((15 != (i2 & 15)) | (-1 != i)) {
            PluginExceptionsKt.throwArrayMissingFieldException(new int[]{i, i2}, new int[]{-1, 15}, Vendor$$serializer.INSTANCE.getDescriptor());
        }
        this.id = j;
        this.name = str;
        this.webAddress = str2;
        this.emailAddress = str3;
        this.accountNumber = str4;
        this.paymentTermDays = i3;
        this.averageDeliveryDays = i4;
        this.discountPercent = d;
        this.rebatePercent = d2;
        this.purchaseOrderFooter = str5;
        this.restockChargePercent = d3;
        this.restockFlatFee = d4;
        this.defaultInvoicePaymentType = invoicePaymentType;
        this.isPartOrSubletVendor = z;
        this.isPartVendor = z2;
        this.isSubletVendor = z3;
        this.isRentalVendor = z4;
        this.isTowVendor = z5;
        this.isOtherVendor = z6;
        this.isFaxNotified = z7;
        this.isPreferredVendor = z8;
        this.isPrimaryDealer = z9;
        this.isElectronicOemVendor = z10;
        this.notificationFaxNumber = str6;
        this.notificationFaxExtension = str7;
        this.isEmailNotified = z11;
        this.notificationEmail = str8;
        this.notificationEmail2 = str9;
        this.notificationEmail3 = str10;
        this.notes = str11;
        this.allowElectronicOrdering = z12;
        this.masterVendorLocationName = str12;
        this.masterVendorID = num;
        this.masterVendorLocationID = num2;
        this.repairerID = i5;
        this.isPreferredOemConfigured = z13;
    }

    public Vendor(long j, String name, String str, String str2, String str3, int i, int i2, double d, double d2, String str4, double d3, double d4, InvoicePaymentType defaultInvoicePaymentType, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, String str5, String str6, boolean z11, String str7, String str8, String str9, String str10, boolean z12, String str11, Integer num, Integer num2, int i3, boolean z13) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(defaultInvoicePaymentType, "defaultInvoicePaymentType");
        this.id = j;
        this.name = name;
        this.webAddress = str;
        this.emailAddress = str2;
        this.accountNumber = str3;
        this.paymentTermDays = i;
        this.averageDeliveryDays = i2;
        this.discountPercent = d;
        this.rebatePercent = d2;
        this.purchaseOrderFooter = str4;
        this.restockChargePercent = d3;
        this.restockFlatFee = d4;
        this.defaultInvoicePaymentType = defaultInvoicePaymentType;
        this.isPartOrSubletVendor = z;
        this.isPartVendor = z2;
        this.isSubletVendor = z3;
        this.isRentalVendor = z4;
        this.isTowVendor = z5;
        this.isOtherVendor = z6;
        this.isFaxNotified = z7;
        this.isPreferredVendor = z8;
        this.isPrimaryDealer = z9;
        this.isElectronicOemVendor = z10;
        this.notificationFaxNumber = str5;
        this.notificationFaxExtension = str6;
        this.isEmailNotified = z11;
        this.notificationEmail = str7;
        this.notificationEmail2 = str8;
        this.notificationEmail3 = str9;
        this.notes = str10;
        this.allowElectronicOrdering = z12;
        this.masterVendorLocationName = str11;
        this.masterVendorID = num;
        this.masterVendorLocationID = num2;
        this.repairerID = i3;
        this.isPreferredOemConfigured = z13;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$domainObjects(Vendor self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeLongElement(serialDesc, 0, self.id);
        output.encodeStringElement(serialDesc, 1, self.name);
        output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.webAddress);
        output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.emailAddress);
        output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.accountNumber);
        output.encodeIntElement(serialDesc, 5, self.paymentTermDays);
        output.encodeIntElement(serialDesc, 6, self.averageDeliveryDays);
        output.encodeDoubleElement(serialDesc, 7, self.discountPercent);
        output.encodeDoubleElement(serialDesc, 8, self.rebatePercent);
        output.encodeNullableSerializableElement(serialDesc, 9, StringSerializer.INSTANCE, self.purchaseOrderFooter);
        output.encodeDoubleElement(serialDesc, 10, self.restockChargePercent);
        output.encodeDoubleElement(serialDesc, 11, self.restockFlatFee);
        output.encodeSerializableElement(serialDesc, 12, lazyArr[12].getValue(), self.defaultInvoicePaymentType);
        output.encodeBooleanElement(serialDesc, 13, self.isPartOrSubletVendor);
        output.encodeBooleanElement(serialDesc, 14, self.isPartVendor);
        output.encodeBooleanElement(serialDesc, 15, self.isSubletVendor);
        output.encodeBooleanElement(serialDesc, 16, self.isRentalVendor);
        output.encodeBooleanElement(serialDesc, 17, self.isTowVendor);
        output.encodeBooleanElement(serialDesc, 18, self.isOtherVendor);
        output.encodeBooleanElement(serialDesc, 19, self.isFaxNotified);
        output.encodeBooleanElement(serialDesc, 20, self.isPreferredVendor);
        output.encodeBooleanElement(serialDesc, 21, self.isPrimaryDealer);
        output.encodeBooleanElement(serialDesc, 22, self.isElectronicOemVendor);
        output.encodeNullableSerializableElement(serialDesc, 23, StringSerializer.INSTANCE, self.notificationFaxNumber);
        output.encodeNullableSerializableElement(serialDesc, 24, StringSerializer.INSTANCE, self.notificationFaxExtension);
        output.encodeBooleanElement(serialDesc, 25, self.isEmailNotified);
        output.encodeNullableSerializableElement(serialDesc, 26, StringSerializer.INSTANCE, self.notificationEmail);
        output.encodeNullableSerializableElement(serialDesc, 27, StringSerializer.INSTANCE, self.notificationEmail2);
        output.encodeNullableSerializableElement(serialDesc, 28, StringSerializer.INSTANCE, self.notificationEmail3);
        output.encodeNullableSerializableElement(serialDesc, 29, StringSerializer.INSTANCE, self.notes);
        output.encodeBooleanElement(serialDesc, 30, self.allowElectronicOrdering);
        output.encodeNullableSerializableElement(serialDesc, 31, StringSerializer.INSTANCE, self.masterVendorLocationName);
        output.encodeNullableSerializableElement(serialDesc, 32, IntSerializer.INSTANCE, self.masterVendorID);
        output.encodeNullableSerializableElement(serialDesc, 33, IntSerializer.INSTANCE, self.masterVendorLocationID);
        output.encodeIntElement(serialDesc, 34, self.repairerID);
        output.encodeBooleanElement(serialDesc, 35, self.isPreferredOemConfigured);
    }

    public final long getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getWebAddress() {
        return this.webAddress;
    }

    public final String getEmailAddress() {
        return this.emailAddress;
    }

    public final String getAccountNumber() {
        return this.accountNumber;
    }

    public final int getPaymentTermDays() {
        return this.paymentTermDays;
    }

    public final int getAverageDeliveryDays() {
        return this.averageDeliveryDays;
    }

    public final double getDiscountPercent() {
        return this.discountPercent;
    }

    public final double getRebatePercent() {
        return this.rebatePercent;
    }

    public final String getPurchaseOrderFooter() {
        return this.purchaseOrderFooter;
    }

    public final double getRestockChargePercent() {
        return this.restockChargePercent;
    }

    public final double getRestockFlatFee() {
        return this.restockFlatFee;
    }

    public final InvoicePaymentType getDefaultInvoicePaymentType() {
        return this.defaultInvoicePaymentType;
    }

    public final boolean isPartOrSubletVendor() {
        return this.isPartOrSubletVendor;
    }

    public final boolean isPartVendor() {
        return this.isPartVendor;
    }

    public final boolean isSubletVendor() {
        return this.isSubletVendor;
    }

    public final boolean isRentalVendor() {
        return this.isRentalVendor;
    }

    public final boolean isTowVendor() {
        return this.isTowVendor;
    }

    public final boolean isOtherVendor() {
        return this.isOtherVendor;
    }

    public final boolean isFaxNotified() {
        return this.isFaxNotified;
    }

    public final boolean isPreferredVendor() {
        return this.isPreferredVendor;
    }

    public final boolean isPrimaryDealer() {
        return this.isPrimaryDealer;
    }

    public final boolean isElectronicOemVendor() {
        return this.isElectronicOemVendor;
    }

    public final String getNotificationFaxNumber() {
        return this.notificationFaxNumber;
    }

    public final String getNotificationFaxExtension() {
        return this.notificationFaxExtension;
    }

    public final boolean isEmailNotified() {
        return this.isEmailNotified;
    }

    public final String getNotificationEmail() {
        return this.notificationEmail;
    }

    public final String getNotificationEmail2() {
        return this.notificationEmail2;
    }

    public final String getNotificationEmail3() {
        return this.notificationEmail3;
    }

    public final String getNotes() {
        return this.notes;
    }

    public final boolean getAllowElectronicOrdering() {
        return this.allowElectronicOrdering;
    }

    public final String getMasterVendorLocationName() {
        return this.masterVendorLocationName;
    }

    public final Integer getMasterVendorID() {
        return this.masterVendorID;
    }

    public final Integer getMasterVendorLocationID() {
        return this.masterVendorLocationID;
    }

    public final int getRepairerID() {
        return this.repairerID;
    }

    public final boolean isPreferredOemConfigured() {
        return this.isPreferredOemConfigured;
    }
}
