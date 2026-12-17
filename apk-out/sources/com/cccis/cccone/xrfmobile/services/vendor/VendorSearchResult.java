package com.cccis.cccone.xrfmobile.services.vendor;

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

/* JADX INFO: compiled from: VendorSearchResult.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\bG\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 }2\u00020\u0001:\u0002|}B¡\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0010\u001a\u00020\r\u0012\u0006\u0010\u0011\u001a\u00020\r\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0017\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0015\u0012\u0006\u0010\u0019\u001a\u00020\u0015\u0012\u0006\u0010\u001a\u001a\u00020\u0015\u0012\u0006\u0010\u001b\u001a\u00020\u0015\u0012\u0006\u0010\u001c\u001a\u00020\u0015\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u001f\u001a\u00020\u0015\u0012\b\u0010 \u001a\u0004\u0018\u00010\u0005\u0012\b\u0010!\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\"\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010#\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010$\u001a\u00020\u0015\u0012\b\u0010%\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010&\u001a\u0004\u0018\u00010\n\u0012\b\u0010'\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b(\u0010)BÁ\u0002\b\u0010\u0012\u0006\u0010*\u001a\u00020\n\u0012\u0006\u0010+\u001a\u00020\n\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0010\u001a\u00020\r\u0012\u0006\u0010\u0011\u001a\u00020\r\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0017\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0015\u0012\u0006\u0010\u0019\u001a\u00020\u0015\u0012\u0006\u0010\u001a\u001a\u00020\u0015\u0012\u0006\u0010\u001b\u001a\u00020\u0015\u0012\u0006\u0010\u001c\u001a\u00020\u0015\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u001f\u001a\u00020\u0015\u0012\b\u0010 \u001a\u0004\u0018\u00010\u0005\u0012\b\u0010!\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\"\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010#\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010$\u001a\u00020\u0015\u0012\b\u0010%\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010&\u001a\u0004\u0018\u00010\n\u0012\b\u0010'\u001a\u0004\u0018\u00010\n\u0012\b\u0010,\u001a\u0004\u0018\u00010-¢\u0006\u0004\b(\u0010.J\t\u0010N\u001a\u00020\u0003HÆ\u0003J\t\u0010O\u001a\u00020\u0005HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010S\u001a\u00020\nHÆ\u0003J\t\u0010T\u001a\u00020\nHÆ\u0003J\t\u0010U\u001a\u00020\rHÆ\u0003J\t\u0010V\u001a\u00020\rHÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010X\u001a\u00020\rHÆ\u0003J\t\u0010Y\u001a\u00020\rHÆ\u0003J\t\u0010Z\u001a\u00020\u0013HÆ\u0003J\t\u0010[\u001a\u00020\u0015HÆ\u0003J\t\u0010\\\u001a\u00020\u0015HÆ\u0003J\t\u0010]\u001a\u00020\u0015HÆ\u0003J\t\u0010^\u001a\u00020\u0015HÆ\u0003J\t\u0010_\u001a\u00020\u0015HÆ\u0003J\t\u0010`\u001a\u00020\u0015HÆ\u0003J\t\u0010a\u001a\u00020\u0015HÆ\u0003J\t\u0010b\u001a\u00020\u0015HÆ\u0003J\u000b\u0010c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010e\u001a\u00020\u0015HÆ\u0003J\u000b\u0010f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010g\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010h\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010i\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010j\u001a\u00020\u0015HÆ\u0003J\u000b\u0010k\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010l\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010KJ\u0010\u0010m\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010KJè\u0002\u0010n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\r2\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00152\b\b\u0002\u0010\u0019\u001a\u00020\u00152\b\b\u0002\u0010\u001a\u001a\u00020\u00152\b\b\u0002\u0010\u001b\u001a\u00020\u00152\b\b\u0002\u0010\u001c\u001a\u00020\u00152\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u001f\u001a\u00020\u00152\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010$\u001a\u00020\u00152\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010oJ\u0014\u0010p\u001a\u00020\u00152\b\u0010q\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010r\u001a\u00020\nHÖ\u0081\u0004J\n\u0010s\u001a\u00020\u0005HÖ\u0081\u0004J%\u0010t\u001a\u00020u2\u0006\u0010v\u001a\u00020\u00002\u0006\u0010w\u001a\u00020x2\u0006\u0010y\u001a\u00020zH\u0001¢\u0006\u0002\b{R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b3\u00102R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b4\u00102R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b5\u00102R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b8\u00107R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b;\u0010:R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b<\u00102R\u0011\u0010\u0010\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b=\u0010:R\u0011\u0010\u0011\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b>\u0010:R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b?\u0010@R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010AR\u0011\u0010\u0016\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010AR\u0011\u0010\u0017\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010AR\u0011\u0010\u0018\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010AR\u0011\u0010\u0019\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010AR\u0011\u0010\u001a\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010AR\u0011\u0010\u001b\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010AR\u0011\u0010\u001c\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010AR\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bB\u00102R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bC\u00102R\u0011\u0010\u001f\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010AR\u0013\u0010 \u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bD\u00102R\u0013\u0010!\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bE\u00102R\u0013\u0010\"\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bF\u00102R\u0013\u0010#\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bG\u00102R\u0011\u0010$\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\bH\u0010AR\u0013\u0010%\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bI\u00102R\u0015\u0010&\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010L\u001a\u0004\bJ\u0010KR\u0015\u0010'\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010L\u001a\u0004\bM\u0010K¨\u0006~"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/vendor/VendorSearchResult;", "", "id", "", "name", "", "webAddress", HintConstants.AUTOFILL_HINT_EMAIL_ADDRESS, "accountNumber", "paymentTermDays", "", "averageDeliveryDays", "discountPercent", "", "rebatePercent", "purchaseOrderFooter", "restockChargePercent", "restockFlatFee", "defaultInvoicePaymentType", "Lcom/cccis/cccone/domainObjects/rfcloud/invoice/InvoicePaymentType;", "isPartOrSubletVendor", "", "isPartVendor", "isSubletVendor", "isRentalVendor", "isTowVendor", "isOtherVendor", "isFaxNotified", "isPreferredVendor", "notificationFaxNumber", "notificationFaxExtension", "isEmailNotified", "notificationEmail", "notificationEmail2", "notificationEmail3", "notes", "allowElectronicOrdering", "masterVendorLocationName", "masterVendorID", "masterVendorLocationID", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIDDLjava/lang/String;DDLcom/cccis/cccone/domainObjects/rfcloud/invoice/InvoicePaymentType;ZZZZZZZZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "seen0", "seen1", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IIJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIDDLjava/lang/String;DDLcom/cccis/cccone/domainObjects/rfcloud/invoice/InvoicePaymentType;ZZZZZZZZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()J", "getName", "()Ljava/lang/String;", "getWebAddress", "getEmailAddress", "getAccountNumber", "getPaymentTermDays", "()I", "getAverageDeliveryDays", "getDiscountPercent", "()D", "getRebatePercent", "getPurchaseOrderFooter", "getRestockChargePercent", "getRestockFlatFee", "getDefaultInvoicePaymentType", "()Lcom/cccis/cccone/domainObjects/rfcloud/invoice/InvoicePaymentType;", "()Z", "getNotificationFaxNumber", "getNotificationFaxExtension", "getNotificationEmail", "getNotificationEmail2", "getNotificationEmail3", "getNotes", "getAllowElectronicOrdering", "getMasterVendorLocationName", "getMasterVendorID", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMasterVendorLocationID", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "copy", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIDDLjava/lang/String;DDLcom/cccis/cccone/domainObjects/rfcloud/invoice/InvoicePaymentType;ZZZZZZZZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/cccis/cccone/xrfmobile/services/vendor/VendorSearchResult;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$services", "$serializer", "Companion", "services"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class VendorSearchResult {
    private final String accountNumber;
    private final boolean allowElectronicOrdering;
    private final int averageDeliveryDays;
    private final InvoicePaymentType defaultInvoicePaymentType;
    private final double discountPercent;
    private final String emailAddress;
    private final long id;
    private final boolean isEmailNotified;
    private final boolean isFaxNotified;
    private final boolean isOtherVendor;
    private final boolean isPartOrSubletVendor;
    private final boolean isPartVendor;
    private final boolean isPreferredVendor;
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
    private final double restockChargePercent;
    private final double restockFlatFee;
    private final String webAddress;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, null, null, null, null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.xrfmobile.services.vendor.VendorSearchResult$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return VendorSearchResult._childSerializers$_anonymous_();
        }
    }), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return InvoicePaymentType.INSTANCE.serializer();
    }

    public static /* synthetic */ VendorSearchResult copy$default(VendorSearchResult vendorSearchResult, long j, String str, String str2, String str3, String str4, int i, int i2, double d, double d2, String str5, double d3, double d4, InvoicePaymentType invoicePaymentType, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, String str6, String str7, boolean z9, String str8, String str9, String str10, String str11, boolean z10, String str12, Integer num, Integer num2, int i3, Object obj) {
        Integer num3;
        Integer num4;
        long j2 = (i3 & 1) != 0 ? vendorSearchResult.id : j;
        String str13 = (i3 & 2) != 0 ? vendorSearchResult.name : str;
        String str14 = (i3 & 4) != 0 ? vendorSearchResult.webAddress : str2;
        String str15 = (i3 & 8) != 0 ? vendorSearchResult.emailAddress : str3;
        String str16 = (i3 & 16) != 0 ? vendorSearchResult.accountNumber : str4;
        int i4 = (i3 & 32) != 0 ? vendorSearchResult.paymentTermDays : i;
        int i5 = (i3 & 64) != 0 ? vendorSearchResult.averageDeliveryDays : i2;
        double d5 = (i3 & 128) != 0 ? vendorSearchResult.discountPercent : d;
        double d6 = (i3 & 256) != 0 ? vendorSearchResult.rebatePercent : d2;
        String str17 = (i3 & 512) != 0 ? vendorSearchResult.purchaseOrderFooter : str5;
        double d7 = (i3 & 1024) != 0 ? vendorSearchResult.restockChargePercent : d3;
        double d8 = (i3 & 2048) != 0 ? vendorSearchResult.restockFlatFee : d4;
        InvoicePaymentType invoicePaymentType2 = (i3 & 4096) != 0 ? vendorSearchResult.defaultInvoicePaymentType : invoicePaymentType;
        boolean z11 = (i3 & 8192) != 0 ? vendorSearchResult.isPartOrSubletVendor : z;
        InvoicePaymentType invoicePaymentType3 = invoicePaymentType2;
        boolean z12 = (i3 & 16384) != 0 ? vendorSearchResult.isPartVendor : z2;
        boolean z13 = (i3 & 32768) != 0 ? vendorSearchResult.isSubletVendor : z3;
        boolean z14 = (i3 & 65536) != 0 ? vendorSearchResult.isRentalVendor : z4;
        boolean z15 = (i3 & 131072) != 0 ? vendorSearchResult.isTowVendor : z5;
        boolean z16 = (i3 & 262144) != 0 ? vendorSearchResult.isOtherVendor : z6;
        boolean z17 = (i3 & 524288) != 0 ? vendorSearchResult.isFaxNotified : z7;
        boolean z18 = (i3 & 1048576) != 0 ? vendorSearchResult.isPreferredVendor : z8;
        String str18 = (i3 & 2097152) != 0 ? vendorSearchResult.notificationFaxNumber : str6;
        String str19 = (i3 & 4194304) != 0 ? vendorSearchResult.notificationFaxExtension : str7;
        boolean z19 = (i3 & 8388608) != 0 ? vendorSearchResult.isEmailNotified : z9;
        String str20 = (i3 & 16777216) != 0 ? vendorSearchResult.notificationEmail : str8;
        String str21 = (i3 & GroupFlagsKt.HasAuxSlotFlag) != 0 ? vendorSearchResult.notificationEmail2 : str9;
        String str22 = (i3 & 67108864) != 0 ? vendorSearchResult.notificationEmail3 : str10;
        String str23 = (i3 & GroupFlagsKt.HasRecompositionRequiredFlag) != 0 ? vendorSearchResult.notes : str11;
        boolean z20 = (i3 & 268435456) != 0 ? vendorSearchResult.allowElectronicOrdering : z10;
        String str24 = (i3 & GroupFlagsKt.HasMovableContentFlag) != 0 ? vendorSearchResult.masterVendorLocationName : str12;
        Integer num5 = (i3 & 1073741824) != 0 ? vendorSearchResult.masterVendorID : num;
        if ((i3 & Integer.MIN_VALUE) != 0) {
            num4 = num5;
            num3 = vendorSearchResult.masterVendorLocationID;
        } else {
            num3 = num2;
            num4 = num5;
        }
        return vendorSearchResult.copy(j2, str13, str14, str15, str16, i4, i5, d5, d6, str17, d7, d8, invoicePaymentType3, z11, z12, z13, z14, z15, z16, z17, z18, str18, str19, z19, str20, str21, str22, str23, z20, str24, num4, num3);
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
    public final String getNotificationFaxNumber() {
        return this.notificationFaxNumber;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getNotificationFaxExtension() {
        return this.notificationFaxExtension;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final boolean getIsEmailNotified() {
        return this.isEmailNotified;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getNotificationEmail() {
        return this.notificationEmail;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getNotificationEmail2() {
        return this.notificationEmail2;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final String getNotificationEmail3() {
        return this.notificationEmail3;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final String getNotes() {
        return this.notes;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final boolean getAllowElectronicOrdering() {
        return this.allowElectronicOrdering;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getWebAddress() {
        return this.webAddress;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final String getMasterVendorLocationName() {
        return this.masterVendorLocationName;
    }

    /* JADX INFO: renamed from: component31, reason: from getter */
    public final Integer getMasterVendorID() {
        return this.masterVendorID;
    }

    /* JADX INFO: renamed from: component32, reason: from getter */
    public final Integer getMasterVendorLocationID() {
        return this.masterVendorLocationID;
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

    public final VendorSearchResult copy(long id, String name, String webAddress, String emailAddress, String accountNumber, int paymentTermDays, int averageDeliveryDays, double discountPercent, double rebatePercent, String purchaseOrderFooter, double restockChargePercent, double restockFlatFee, InvoicePaymentType defaultInvoicePaymentType, boolean isPartOrSubletVendor, boolean isPartVendor, boolean isSubletVendor, boolean isRentalVendor, boolean isTowVendor, boolean isOtherVendor, boolean isFaxNotified, boolean isPreferredVendor, String notificationFaxNumber, String notificationFaxExtension, boolean isEmailNotified, String notificationEmail, String notificationEmail2, String notificationEmail3, String notes, boolean allowElectronicOrdering, String masterVendorLocationName, Integer masterVendorID, Integer masterVendorLocationID) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(defaultInvoicePaymentType, "defaultInvoicePaymentType");
        return new VendorSearchResult(id, name, webAddress, emailAddress, accountNumber, paymentTermDays, averageDeliveryDays, discountPercent, rebatePercent, purchaseOrderFooter, restockChargePercent, restockFlatFee, defaultInvoicePaymentType, isPartOrSubletVendor, isPartVendor, isSubletVendor, isRentalVendor, isTowVendor, isOtherVendor, isFaxNotified, isPreferredVendor, notificationFaxNumber, notificationFaxExtension, isEmailNotified, notificationEmail, notificationEmail2, notificationEmail3, notes, allowElectronicOrdering, masterVendorLocationName, masterVendorID, masterVendorLocationID);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VendorSearchResult)) {
            return false;
        }
        VendorSearchResult vendorSearchResult = (VendorSearchResult) other;
        return this.id == vendorSearchResult.id && Intrinsics.areEqual(this.name, vendorSearchResult.name) && Intrinsics.areEqual(this.webAddress, vendorSearchResult.webAddress) && Intrinsics.areEqual(this.emailAddress, vendorSearchResult.emailAddress) && Intrinsics.areEqual(this.accountNumber, vendorSearchResult.accountNumber) && this.paymentTermDays == vendorSearchResult.paymentTermDays && this.averageDeliveryDays == vendorSearchResult.averageDeliveryDays && Double.compare(this.discountPercent, vendorSearchResult.discountPercent) == 0 && Double.compare(this.rebatePercent, vendorSearchResult.rebatePercent) == 0 && Intrinsics.areEqual(this.purchaseOrderFooter, vendorSearchResult.purchaseOrderFooter) && Double.compare(this.restockChargePercent, vendorSearchResult.restockChargePercent) == 0 && Double.compare(this.restockFlatFee, vendorSearchResult.restockFlatFee) == 0 && this.defaultInvoicePaymentType == vendorSearchResult.defaultInvoicePaymentType && this.isPartOrSubletVendor == vendorSearchResult.isPartOrSubletVendor && this.isPartVendor == vendorSearchResult.isPartVendor && this.isSubletVendor == vendorSearchResult.isSubletVendor && this.isRentalVendor == vendorSearchResult.isRentalVendor && this.isTowVendor == vendorSearchResult.isTowVendor && this.isOtherVendor == vendorSearchResult.isOtherVendor && this.isFaxNotified == vendorSearchResult.isFaxNotified && this.isPreferredVendor == vendorSearchResult.isPreferredVendor && Intrinsics.areEqual(this.notificationFaxNumber, vendorSearchResult.notificationFaxNumber) && Intrinsics.areEqual(this.notificationFaxExtension, vendorSearchResult.notificationFaxExtension) && this.isEmailNotified == vendorSearchResult.isEmailNotified && Intrinsics.areEqual(this.notificationEmail, vendorSearchResult.notificationEmail) && Intrinsics.areEqual(this.notificationEmail2, vendorSearchResult.notificationEmail2) && Intrinsics.areEqual(this.notificationEmail3, vendorSearchResult.notificationEmail3) && Intrinsics.areEqual(this.notes, vendorSearchResult.notes) && this.allowElectronicOrdering == vendorSearchResult.allowElectronicOrdering && Intrinsics.areEqual(this.masterVendorLocationName, vendorSearchResult.masterVendorLocationName) && Intrinsics.areEqual(this.masterVendorID, vendorSearchResult.masterVendorID) && Intrinsics.areEqual(this.masterVendorLocationID, vendorSearchResult.masterVendorLocationID);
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
        int iHashCode5 = (((((((((((((((((((((((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + Double.hashCode(this.restockChargePercent)) * 31) + Double.hashCode(this.restockFlatFee)) * 31) + this.defaultInvoicePaymentType.hashCode()) * 31) + Boolean.hashCode(this.isPartOrSubletVendor)) * 31) + Boolean.hashCode(this.isPartVendor)) * 31) + Boolean.hashCode(this.isSubletVendor)) * 31) + Boolean.hashCode(this.isRentalVendor)) * 31) + Boolean.hashCode(this.isTowVendor)) * 31) + Boolean.hashCode(this.isOtherVendor)) * 31) + Boolean.hashCode(this.isFaxNotified)) * 31) + Boolean.hashCode(this.isPreferredVendor)) * 31;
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
        return iHashCode13 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        return "VendorSearchResult(id=" + this.id + ", name=" + this.name + ", webAddress=" + this.webAddress + ", emailAddress=" + this.emailAddress + ", accountNumber=" + this.accountNumber + ", paymentTermDays=" + this.paymentTermDays + ", averageDeliveryDays=" + this.averageDeliveryDays + ", discountPercent=" + this.discountPercent + ", rebatePercent=" + this.rebatePercent + ", purchaseOrderFooter=" + this.purchaseOrderFooter + ", restockChargePercent=" + this.restockChargePercent + ", restockFlatFee=" + this.restockFlatFee + ", defaultInvoicePaymentType=" + this.defaultInvoicePaymentType + ", isPartOrSubletVendor=" + this.isPartOrSubletVendor + ", isPartVendor=" + this.isPartVendor + ", isSubletVendor=" + this.isSubletVendor + ", isRentalVendor=" + this.isRentalVendor + ", isTowVendor=" + this.isTowVendor + ", isOtherVendor=" + this.isOtherVendor + ", isFaxNotified=" + this.isFaxNotified + ", isPreferredVendor=" + this.isPreferredVendor + ", notificationFaxNumber=" + this.notificationFaxNumber + ", notificationFaxExtension=" + this.notificationFaxExtension + ", isEmailNotified=" + this.isEmailNotified + ", notificationEmail=" + this.notificationEmail + ", notificationEmail2=" + this.notificationEmail2 + ", notificationEmail3=" + this.notificationEmail3 + ", notes=" + this.notes + ", allowElectronicOrdering=" + this.allowElectronicOrdering + ", masterVendorLocationName=" + this.masterVendorLocationName + ", masterVendorID=" + this.masterVendorID + ", masterVendorLocationID=" + this.masterVendorLocationID + ")";
    }

    /* JADX INFO: compiled from: VendorSearchResult.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/vendor/VendorSearchResult$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/xrfmobile/services/vendor/VendorSearchResult;", "services"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<VendorSearchResult> serializer() {
            return VendorSearchResult$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ VendorSearchResult(int i, int i2, long j, String str, String str2, String str3, String str4, int i3, int i4, double d, double d2, String str5, double d3, double d4, InvoicePaymentType invoicePaymentType, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, String str6, String str7, boolean z9, String str8, String str9, String str10, String str11, boolean z10, String str12, Integer num, Integer num2, SerializationConstructorMarker serializationConstructorMarker) {
        if (-1 != i) {
            PluginExceptionsKt.throwArrayMissingFieldException(new int[]{i, i2}, new int[]{-1, 0}, VendorSearchResult$$serializer.INSTANCE.getDescriptor());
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
        this.notificationFaxNumber = str6;
        this.notificationFaxExtension = str7;
        this.isEmailNotified = z9;
        this.notificationEmail = str8;
        this.notificationEmail2 = str9;
        this.notificationEmail3 = str10;
        this.notes = str11;
        this.allowElectronicOrdering = z10;
        this.masterVendorLocationName = str12;
        this.masterVendorID = num;
        this.masterVendorLocationID = num2;
    }

    public VendorSearchResult(long j, String name, String str, String str2, String str3, int i, int i2, double d, double d2, String str4, double d3, double d4, InvoicePaymentType defaultInvoicePaymentType, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, String str5, String str6, boolean z9, String str7, String str8, String str9, String str10, boolean z10, String str11, Integer num, Integer num2) {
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
        this.notificationFaxNumber = str5;
        this.notificationFaxExtension = str6;
        this.isEmailNotified = z9;
        this.notificationEmail = str7;
        this.notificationEmail2 = str8;
        this.notificationEmail3 = str9;
        this.notes = str10;
        this.allowElectronicOrdering = z10;
        this.masterVendorLocationName = str11;
        this.masterVendorID = num;
        this.masterVendorLocationID = num2;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$services(VendorSearchResult self, CompositeEncoder output, SerialDescriptor serialDesc) {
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
        output.encodeNullableSerializableElement(serialDesc, 21, StringSerializer.INSTANCE, self.notificationFaxNumber);
        output.encodeNullableSerializableElement(serialDesc, 22, StringSerializer.INSTANCE, self.notificationFaxExtension);
        output.encodeBooleanElement(serialDesc, 23, self.isEmailNotified);
        output.encodeNullableSerializableElement(serialDesc, 24, StringSerializer.INSTANCE, self.notificationEmail);
        output.encodeNullableSerializableElement(serialDesc, 25, StringSerializer.INSTANCE, self.notificationEmail2);
        output.encodeNullableSerializableElement(serialDesc, 26, StringSerializer.INSTANCE, self.notificationEmail3);
        output.encodeNullableSerializableElement(serialDesc, 27, StringSerializer.INSTANCE, self.notes);
        output.encodeBooleanElement(serialDesc, 28, self.allowElectronicOrdering);
        output.encodeNullableSerializableElement(serialDesc, 29, StringSerializer.INSTANCE, self.masterVendorLocationName);
        output.encodeNullableSerializableElement(serialDesc, 30, IntSerializer.INSTANCE, self.masterVendorID);
        output.encodeNullableSerializableElement(serialDesc, 31, IntSerializer.INSTANCE, self.masterVendorLocationID);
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
}
