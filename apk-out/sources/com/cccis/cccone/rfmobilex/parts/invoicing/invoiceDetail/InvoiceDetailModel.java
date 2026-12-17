package com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail;

import com.cccis.cccone.domainObjects.rfcloud.invoice.InvoicePaymentType;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoice.WorkfileInvoiceDetail;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoice.WorkfileInvoiceDetail$$serializer;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceScan;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceScan$$serializer;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsModel$$serializer;
import com.cccis.cccone.rfmobilx.feature.common.pdf.PDFModel;
import com.cccis.cccone.rfmobilx.feature.common.pdf.PDFModel$$serializer;
import com.cccis.cccone.xrfmobile.common.repairOrder.RepairOrderDetails;
import com.cccis.cccone.xrfmobile.common.repairOrder.RepairOrderDetails$$serializer;
import com.cccis.cccone.xrfmobile.common.vendor.VendorModel;
import com.cccis.cccone.xrfmobile.common.vendor.VendorModel$$serializer;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.CurrencyModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.CurrencyModel$$serializer;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.DropDownFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldProperty;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.serializers.LocalDateTimeSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;

/* JADX INFO: compiled from: InvoiceDetailModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 f2\u00020\u0001:\u0002fgBÙ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b\u0012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u000b\u0012\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u000b\u0012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00180\u000b\u0012\u0006\u0010\u001b\u001a\u00020\u001c\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b!\u0010\"Bù\u0001\b\u0010\u0012\u0006\u0010#\u001a\u00020$\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000b\u0012\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014\u0012\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b\u0012\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u000b\u0012\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u000b\u0012\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u000b\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010 \u0012\b\u0010%\u001a\u0004\u0018\u00010&¢\u0006\u0004\b!\u0010'J\u0006\u0010F\u001a\u00020\u0010J\t\u0010G\u001a\u00020\u0003HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010I\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010-J\t\u0010J\u001a\u00020\u0007HÆ\u0003J\u0010\u0010K\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010-J\u000f\u0010L\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J\u000f\u0010M\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000bHÆ\u0003J\u000f\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00100\u000bHÆ\u0003J\u000f\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00120\u000bHÆ\u0003J\u000f\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014HÆ\u0003J\u000f\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00100\u000bHÆ\u0003J\u000f\u0010R\u001a\b\u0012\u0004\u0012\u00020\u00180\u000bHÆ\u0003J\u000f\u0010S\u001a\b\u0012\u0004\u0012\u00020\u00180\u000bHÆ\u0003J\u000f\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00180\u000bHÆ\u0003J\t\u0010U\u001a\u00020\u001cHÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\u001eHÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010 HÆ\u0003Jø\u0001\u0010X\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b2\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b2\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u000b2\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u000b2\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00180\u000b2\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 HÆ\u0001¢\u0006\u0002\u0010YJ\u0014\u0010Z\u001a\u00020D2\b\u0010[\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\\\u001a\u00020$HÖ\u0081\u0004J\n\u0010]\u001a\u00020\u0010HÖ\u0081\u0004J%\u0010^\u001a\u00020_2\u0006\u0010`\u001a\u00020\u00002\u0006\u0010a\u001a\u00020b2\u0006\u0010c\u001a\u00020dH\u0001¢\u0006\u0002\beR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010.\u001a\u0004\b,\u0010-R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010.\u001a\u0004\b1\u0010-R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b¢\u0006\b\n\u0000\u001a\u0004\b4\u00103R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b¢\u0006\b\n\u0000\u001a\u0004\b5\u00103R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b¢\u0006\b\n\u0000\u001a\u0004\b6\u00103R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b¢\u0006\b\n\u0000\u001a\u0004\b9\u00103R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u000b¢\u0006\b\n\u0000\u001a\u0004\b:\u00103R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u000b¢\u0006\b\n\u0000\u001a\u0004\b;\u00103R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00180\u000b¢\u0006\b\n\u0000\u001a\u0004\b<\u00103R\u0011\u0010\u001b\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u001e¢\u0006\b\n\u0000\u001a\u0004\b?\u0010@R\u0013\u0010\u001f\u001a\u0004\u0018\u00010 ¢\u0006\b\n\u0000\u001a\u0004\bA\u0010BR\u0011\u0010C\u001a\u00020D8F¢\u0006\u0006\u001a\u0004\bC\u0010E¨\u0006h"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/InvoiceDetailModel;", "", "invoiceScan", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScan;", "invoice", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/WorkfileInvoiceDetail;", "invoiceId", "", "invoiceExtractId", "invoiceScanId", "roDetails", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;", "Lcom/cccis/cccone/xrfmobile/common/repairOrder/RepairOrderDetails;", "vendor", "Lcom/cccis/cccone/xrfmobile/common/vendor/VendorModel;", "invoiceNumber", "", "invoiceDate", "Lkotlinx/datetime/LocalDateTime;", "paymentType", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFieldProperty;", "Lcom/cccis/cccone/domainObjects/rfcloud/invoice/InvoicePaymentType;", "checkNumber", "taxAmount", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/CurrencyModel;", "freightAmount", "invoiceTotal", "invoiceItems", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/InvoiceItemsModel;", "actionButtonType", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/InvoiceDetailActionButtonType;", "pdfAttachment", "Lcom/cccis/cccone/rfmobilx/feature/common/pdf/PDFModel;", "<init>", "(Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScan;Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/WorkfileInvoiceDetail;Ljava/lang/Long;JLjava/lang/Long;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/InvoiceItemsModel;Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/InvoiceDetailActionButtonType;Lcom/cccis/cccone/rfmobilx/feature/common/pdf/PDFModel;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScan;Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/WorkfileInvoiceDetail;Ljava/lang/Long;JLjava/lang/Long;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/InvoiceItemsModel;Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/InvoiceDetailActionButtonType;Lcom/cccis/cccone/rfmobilx/feature/common/pdf/PDFModel;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getInvoiceScan", "()Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScan;", "getInvoice", "()Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/WorkfileInvoiceDetail;", "getInvoiceId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getInvoiceExtractId", "()J", "getInvoiceScanId", "getRoDetails", "()Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;", "getVendor", "getInvoiceNumber", "getInvoiceDate", "getPaymentType", "()Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFieldProperty;", "getCheckNumber", "getTaxAmount", "getFreightAmount", "getInvoiceTotal", "getInvoiceItems", "()Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/InvoiceItemsModel;", "getActionButtonType", "()Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/InvoiceDetailActionButtonType;", "getPdfAttachment", "()Lcom/cccis/cccone/rfmobilx/feature/common/pdf/PDFModel;", "isInvoiceScan", "", "()Z", "toJson", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "(Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScan;Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoice/WorkfileInvoiceDetail;Ljava/lang/Long;JLjava/lang/Long;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/InvoiceItemsModel;Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/InvoiceDetailActionButtonType;Lcom/cccis/cccone/rfmobilx/feature/common/pdf/PDFModel;)Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/InvoiceDetailModel;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$parts", "Companion", "$serializer", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class InvoiceDetailModel {
    private final InvoiceDetailActionButtonType actionButtonType;
    private final FormFieldProperty<String> checkNumber;
    private final FormFieldProperty<CurrencyModel> freightAmount;
    private final WorkfileInvoiceDetail invoice;
    private final FormFieldProperty<LocalDateTime> invoiceDate;
    private final long invoiceExtractId;
    private final Long invoiceId;
    private final InvoiceItemsModel invoiceItems;
    private final FormFieldProperty<String> invoiceNumber;
    private final InvoiceScan invoiceScan;
    private final Long invoiceScanId;
    private final FormFieldProperty<CurrencyModel> invoiceTotal;
    private final DropDownFieldProperty<InvoicePaymentType> paymentType;
    private final PDFModel pdfAttachment;
    private final FormFieldProperty<RepairOrderDetails> roDetails;
    private final FormFieldProperty<CurrencyModel> taxAmount;
    private final FormFieldProperty<VendorModel> vendor;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailModel$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InvoiceDetailModel._childSerializers$_anonymous_();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailModel$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InvoiceDetailModel._childSerializers$_anonymous_$0();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailModel$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InvoiceDetailModel._childSerializers$_anonymous_$1();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailModel$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InvoiceDetailModel._childSerializers$_anonymous_$2();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailModel$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InvoiceDetailModel._childSerializers$_anonymous_$3();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailModel$$ExternalSyntheticLambda6
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InvoiceDetailModel._childSerializers$_anonymous_$4();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailModel$$ExternalSyntheticLambda7
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InvoiceDetailModel._childSerializers$_anonymous_$5();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailModel$$ExternalSyntheticLambda8
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InvoiceDetailModel._childSerializers$_anonymous_$6();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailModel$$ExternalSyntheticLambda9
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InvoiceDetailModel._childSerializers$_anonymous_$7();
        }
    }), null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailModel$$ExternalSyntheticLambda10
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InvoiceDetailModel._childSerializers$_anonymous_$8();
        }
    }), null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return FormFieldProperty.INSTANCE.serializer(RepairOrderDetails$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return FormFieldProperty.INSTANCE.serializer(VendorModel$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return FormFieldProperty.INSTANCE.serializer(StringSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
        return FormFieldProperty.INSTANCE.serializer(LocalDateTimeSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$3() {
        return DropDownFieldProperty.INSTANCE.serializer(InvoicePaymentType.INSTANCE.serializer());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$4() {
        return FormFieldProperty.INSTANCE.serializer(StringSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$5() {
        return FormFieldProperty.INSTANCE.serializer(CurrencyModel$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$6() {
        return FormFieldProperty.INSTANCE.serializer(CurrencyModel$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$7() {
        return FormFieldProperty.INSTANCE.serializer(CurrencyModel$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$8() {
        return EnumsKt.createSimpleEnumSerializer("com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailActionButtonType", InvoiceDetailActionButtonType.values());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InvoiceDetailModel copy$default(InvoiceDetailModel invoiceDetailModel, InvoiceScan invoiceScan, WorkfileInvoiceDetail workfileInvoiceDetail, Long l, long j, Long l2, FormFieldProperty formFieldProperty, FormFieldProperty formFieldProperty2, FormFieldProperty formFieldProperty3, FormFieldProperty formFieldProperty4, DropDownFieldProperty dropDownFieldProperty, FormFieldProperty formFieldProperty5, FormFieldProperty formFieldProperty6, FormFieldProperty formFieldProperty7, FormFieldProperty formFieldProperty8, InvoiceItemsModel invoiceItemsModel, InvoiceDetailActionButtonType invoiceDetailActionButtonType, PDFModel pDFModel, int i, Object obj) {
        PDFModel pDFModel2;
        InvoiceDetailActionButtonType invoiceDetailActionButtonType2;
        InvoiceScan invoiceScan2 = (i & 1) != 0 ? invoiceDetailModel.invoiceScan : invoiceScan;
        WorkfileInvoiceDetail workfileInvoiceDetail2 = (i & 2) != 0 ? invoiceDetailModel.invoice : workfileInvoiceDetail;
        Long l3 = (i & 4) != 0 ? invoiceDetailModel.invoiceId : l;
        long j2 = (i & 8) != 0 ? invoiceDetailModel.invoiceExtractId : j;
        Long l4 = (i & 16) != 0 ? invoiceDetailModel.invoiceScanId : l2;
        FormFieldProperty formFieldProperty9 = (i & 32) != 0 ? invoiceDetailModel.roDetails : formFieldProperty;
        FormFieldProperty formFieldProperty10 = (i & 64) != 0 ? invoiceDetailModel.vendor : formFieldProperty2;
        FormFieldProperty formFieldProperty11 = (i & 128) != 0 ? invoiceDetailModel.invoiceNumber : formFieldProperty3;
        FormFieldProperty formFieldProperty12 = (i & 256) != 0 ? invoiceDetailModel.invoiceDate : formFieldProperty4;
        DropDownFieldProperty dropDownFieldProperty2 = (i & 512) != 0 ? invoiceDetailModel.paymentType : dropDownFieldProperty;
        FormFieldProperty formFieldProperty13 = (i & 1024) != 0 ? invoiceDetailModel.checkNumber : formFieldProperty5;
        FormFieldProperty formFieldProperty14 = (i & 2048) != 0 ? invoiceDetailModel.taxAmount : formFieldProperty6;
        FormFieldProperty formFieldProperty15 = (i & 4096) != 0 ? invoiceDetailModel.freightAmount : formFieldProperty7;
        InvoiceScan invoiceScan3 = invoiceScan2;
        FormFieldProperty formFieldProperty16 = (i & 8192) != 0 ? invoiceDetailModel.invoiceTotal : formFieldProperty8;
        InvoiceItemsModel invoiceItemsModel2 = (i & 16384) != 0 ? invoiceDetailModel.invoiceItems : invoiceItemsModel;
        InvoiceDetailActionButtonType invoiceDetailActionButtonType3 = (i & 32768) != 0 ? invoiceDetailModel.actionButtonType : invoiceDetailActionButtonType;
        if ((i & 65536) != 0) {
            invoiceDetailActionButtonType2 = invoiceDetailActionButtonType3;
            pDFModel2 = invoiceDetailModel.pdfAttachment;
        } else {
            pDFModel2 = pDFModel;
            invoiceDetailActionButtonType2 = invoiceDetailActionButtonType3;
        }
        return invoiceDetailModel.copy(invoiceScan3, workfileInvoiceDetail2, l3, j2, l4, formFieldProperty9, formFieldProperty10, formFieldProperty11, formFieldProperty12, dropDownFieldProperty2, formFieldProperty13, formFieldProperty14, formFieldProperty15, formFieldProperty16, invoiceItemsModel2, invoiceDetailActionButtonType2, pDFModel2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final InvoiceScan getInvoiceScan() {
        return this.invoiceScan;
    }

    public final DropDownFieldProperty<InvoicePaymentType> component10() {
        return this.paymentType;
    }

    public final FormFieldProperty<String> component11() {
        return this.checkNumber;
    }

    public final FormFieldProperty<CurrencyModel> component12() {
        return this.taxAmount;
    }

    public final FormFieldProperty<CurrencyModel> component13() {
        return this.freightAmount;
    }

    public final FormFieldProperty<CurrencyModel> component14() {
        return this.invoiceTotal;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final InvoiceItemsModel getInvoiceItems() {
        return this.invoiceItems;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final InvoiceDetailActionButtonType getActionButtonType() {
        return this.actionButtonType;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final PDFModel getPdfAttachment() {
        return this.pdfAttachment;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final WorkfileInvoiceDetail getInvoice() {
        return this.invoice;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getInvoiceId() {
        return this.invoiceId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getInvoiceExtractId() {
        return this.invoiceExtractId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getInvoiceScanId() {
        return this.invoiceScanId;
    }

    public final FormFieldProperty<RepairOrderDetails> component6() {
        return this.roDetails;
    }

    public final FormFieldProperty<VendorModel> component7() {
        return this.vendor;
    }

    public final FormFieldProperty<String> component8() {
        return this.invoiceNumber;
    }

    public final FormFieldProperty<LocalDateTime> component9() {
        return this.invoiceDate;
    }

    public final InvoiceDetailModel copy(InvoiceScan invoiceScan, WorkfileInvoiceDetail invoice, Long invoiceId, long invoiceExtractId, Long invoiceScanId, FormFieldProperty<RepairOrderDetails> roDetails, FormFieldProperty<VendorModel> vendor, FormFieldProperty<String> invoiceNumber, FormFieldProperty<LocalDateTime> invoiceDate, DropDownFieldProperty<InvoicePaymentType> paymentType, FormFieldProperty<String> checkNumber, FormFieldProperty<CurrencyModel> taxAmount, FormFieldProperty<CurrencyModel> freightAmount, FormFieldProperty<CurrencyModel> invoiceTotal, InvoiceItemsModel invoiceItems, InvoiceDetailActionButtonType actionButtonType, PDFModel pdfAttachment) {
        Intrinsics.checkNotNullParameter(invoiceScan, "invoiceScan");
        Intrinsics.checkNotNullParameter(roDetails, "roDetails");
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        Intrinsics.checkNotNullParameter(invoiceNumber, "invoiceNumber");
        Intrinsics.checkNotNullParameter(invoiceDate, "invoiceDate");
        Intrinsics.checkNotNullParameter(paymentType, "paymentType");
        Intrinsics.checkNotNullParameter(checkNumber, "checkNumber");
        Intrinsics.checkNotNullParameter(taxAmount, "taxAmount");
        Intrinsics.checkNotNullParameter(freightAmount, "freightAmount");
        Intrinsics.checkNotNullParameter(invoiceTotal, "invoiceTotal");
        Intrinsics.checkNotNullParameter(invoiceItems, "invoiceItems");
        return new InvoiceDetailModel(invoiceScan, invoice, invoiceId, invoiceExtractId, invoiceScanId, roDetails, vendor, invoiceNumber, invoiceDate, paymentType, checkNumber, taxAmount, freightAmount, invoiceTotal, invoiceItems, actionButtonType, pdfAttachment);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InvoiceDetailModel)) {
            return false;
        }
        InvoiceDetailModel invoiceDetailModel = (InvoiceDetailModel) other;
        return Intrinsics.areEqual(this.invoiceScan, invoiceDetailModel.invoiceScan) && Intrinsics.areEqual(this.invoice, invoiceDetailModel.invoice) && Intrinsics.areEqual(this.invoiceId, invoiceDetailModel.invoiceId) && this.invoiceExtractId == invoiceDetailModel.invoiceExtractId && Intrinsics.areEqual(this.invoiceScanId, invoiceDetailModel.invoiceScanId) && Intrinsics.areEqual(this.roDetails, invoiceDetailModel.roDetails) && Intrinsics.areEqual(this.vendor, invoiceDetailModel.vendor) && Intrinsics.areEqual(this.invoiceNumber, invoiceDetailModel.invoiceNumber) && Intrinsics.areEqual(this.invoiceDate, invoiceDetailModel.invoiceDate) && Intrinsics.areEqual(this.paymentType, invoiceDetailModel.paymentType) && Intrinsics.areEqual(this.checkNumber, invoiceDetailModel.checkNumber) && Intrinsics.areEqual(this.taxAmount, invoiceDetailModel.taxAmount) && Intrinsics.areEqual(this.freightAmount, invoiceDetailModel.freightAmount) && Intrinsics.areEqual(this.invoiceTotal, invoiceDetailModel.invoiceTotal) && Intrinsics.areEqual(this.invoiceItems, invoiceDetailModel.invoiceItems) && this.actionButtonType == invoiceDetailModel.actionButtonType && Intrinsics.areEqual(this.pdfAttachment, invoiceDetailModel.pdfAttachment);
    }

    public int hashCode() {
        int iHashCode = this.invoiceScan.hashCode() * 31;
        WorkfileInvoiceDetail workfileInvoiceDetail = this.invoice;
        int iHashCode2 = (iHashCode + (workfileInvoiceDetail == null ? 0 : workfileInvoiceDetail.hashCode())) * 31;
        Long l = this.invoiceId;
        int iHashCode3 = (((iHashCode2 + (l == null ? 0 : l.hashCode())) * 31) + Long.hashCode(this.invoiceExtractId)) * 31;
        Long l2 = this.invoiceScanId;
        int iHashCode4 = (((((((((((((((((((((iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31) + this.roDetails.hashCode()) * 31) + this.vendor.hashCode()) * 31) + this.invoiceNumber.hashCode()) * 31) + this.invoiceDate.hashCode()) * 31) + this.paymentType.hashCode()) * 31) + this.checkNumber.hashCode()) * 31) + this.taxAmount.hashCode()) * 31) + this.freightAmount.hashCode()) * 31) + this.invoiceTotal.hashCode()) * 31) + this.invoiceItems.hashCode()) * 31;
        InvoiceDetailActionButtonType invoiceDetailActionButtonType = this.actionButtonType;
        int iHashCode5 = (iHashCode4 + (invoiceDetailActionButtonType == null ? 0 : invoiceDetailActionButtonType.hashCode())) * 31;
        PDFModel pDFModel = this.pdfAttachment;
        return iHashCode5 + (pDFModel != null ? pDFModel.hashCode() : 0);
    }

    public String toString() {
        return "InvoiceDetailModel(invoiceScan=" + this.invoiceScan + ", invoice=" + this.invoice + ", invoiceId=" + this.invoiceId + ", invoiceExtractId=" + this.invoiceExtractId + ", invoiceScanId=" + this.invoiceScanId + ", roDetails=" + this.roDetails + ", vendor=" + this.vendor + ", invoiceNumber=" + this.invoiceNumber + ", invoiceDate=" + this.invoiceDate + ", paymentType=" + this.paymentType + ", checkNumber=" + this.checkNumber + ", taxAmount=" + this.taxAmount + ", freightAmount=" + this.freightAmount + ", invoiceTotal=" + this.invoiceTotal + ", invoiceItems=" + this.invoiceItems + ", actionButtonType=" + this.actionButtonType + ", pdfAttachment=" + this.pdfAttachment + ")";
    }

    public /* synthetic */ InvoiceDetailModel(int i, InvoiceScan invoiceScan, WorkfileInvoiceDetail workfileInvoiceDetail, Long l, long j, Long l2, FormFieldProperty formFieldProperty, FormFieldProperty formFieldProperty2, FormFieldProperty formFieldProperty3, FormFieldProperty formFieldProperty4, DropDownFieldProperty dropDownFieldProperty, FormFieldProperty formFieldProperty5, FormFieldProperty formFieldProperty6, FormFieldProperty formFieldProperty7, FormFieldProperty formFieldProperty8, InvoiceItemsModel invoiceItemsModel, InvoiceDetailActionButtonType invoiceDetailActionButtonType, PDFModel pDFModel, SerializationConstructorMarker serializationConstructorMarker) {
        if (32745 != (i & 32745)) {
            PluginExceptionsKt.throwMissingFieldException(i, 32745, InvoiceDetailModel$$serializer.INSTANCE.getDescriptor());
        }
        this.invoiceScan = invoiceScan;
        if ((i & 2) == 0) {
            this.invoice = null;
        } else {
            this.invoice = workfileInvoiceDetail;
        }
        if ((i & 4) == 0) {
            this.invoiceId = null;
        } else {
            this.invoiceId = l;
        }
        this.invoiceExtractId = j;
        if ((i & 16) == 0) {
            this.invoiceScanId = null;
        } else {
            this.invoiceScanId = l2;
        }
        this.roDetails = formFieldProperty;
        this.vendor = formFieldProperty2;
        this.invoiceNumber = formFieldProperty3;
        this.invoiceDate = formFieldProperty4;
        this.paymentType = dropDownFieldProperty;
        this.checkNumber = formFieldProperty5;
        this.taxAmount = formFieldProperty6;
        this.freightAmount = formFieldProperty7;
        this.invoiceTotal = formFieldProperty8;
        this.invoiceItems = invoiceItemsModel;
        if ((32768 & i) == 0) {
            this.actionButtonType = null;
        } else {
            this.actionButtonType = invoiceDetailActionButtonType;
        }
        if ((i & 65536) == 0) {
            this.pdfAttachment = null;
        } else {
            this.pdfAttachment = pDFModel;
        }
    }

    public InvoiceDetailModel(InvoiceScan invoiceScan, WorkfileInvoiceDetail workfileInvoiceDetail, Long l, long j, Long l2, FormFieldProperty<RepairOrderDetails> roDetails, FormFieldProperty<VendorModel> vendor, FormFieldProperty<String> invoiceNumber, FormFieldProperty<LocalDateTime> invoiceDate, DropDownFieldProperty<InvoicePaymentType> paymentType, FormFieldProperty<String> checkNumber, FormFieldProperty<CurrencyModel> taxAmount, FormFieldProperty<CurrencyModel> freightAmount, FormFieldProperty<CurrencyModel> invoiceTotal, InvoiceItemsModel invoiceItems, InvoiceDetailActionButtonType invoiceDetailActionButtonType, PDFModel pDFModel) {
        Intrinsics.checkNotNullParameter(invoiceScan, "invoiceScan");
        Intrinsics.checkNotNullParameter(roDetails, "roDetails");
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        Intrinsics.checkNotNullParameter(invoiceNumber, "invoiceNumber");
        Intrinsics.checkNotNullParameter(invoiceDate, "invoiceDate");
        Intrinsics.checkNotNullParameter(paymentType, "paymentType");
        Intrinsics.checkNotNullParameter(checkNumber, "checkNumber");
        Intrinsics.checkNotNullParameter(taxAmount, "taxAmount");
        Intrinsics.checkNotNullParameter(freightAmount, "freightAmount");
        Intrinsics.checkNotNullParameter(invoiceTotal, "invoiceTotal");
        Intrinsics.checkNotNullParameter(invoiceItems, "invoiceItems");
        this.invoiceScan = invoiceScan;
        this.invoice = workfileInvoiceDetail;
        this.invoiceId = l;
        this.invoiceExtractId = j;
        this.invoiceScanId = l2;
        this.roDetails = roDetails;
        this.vendor = vendor;
        this.invoiceNumber = invoiceNumber;
        this.invoiceDate = invoiceDate;
        this.paymentType = paymentType;
        this.checkNumber = checkNumber;
        this.taxAmount = taxAmount;
        this.freightAmount = freightAmount;
        this.invoiceTotal = invoiceTotal;
        this.invoiceItems = invoiceItems;
        this.actionButtonType = invoiceDetailActionButtonType;
        this.pdfAttachment = pDFModel;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$parts(InvoiceDetailModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeSerializableElement(serialDesc, 0, InvoiceScan$$serializer.INSTANCE, self.invoiceScan);
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.invoice != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, WorkfileInvoiceDetail$$serializer.INSTANCE, self.invoice);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.invoiceId != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, LongSerializer.INSTANCE, self.invoiceId);
        }
        output.encodeLongElement(serialDesc, 3, self.invoiceExtractId);
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.invoiceScanId != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, LongSerializer.INSTANCE, self.invoiceScanId);
        }
        output.encodeSerializableElement(serialDesc, 5, lazyArr[5].getValue(), self.roDetails);
        output.encodeSerializableElement(serialDesc, 6, lazyArr[6].getValue(), self.vendor);
        output.encodeSerializableElement(serialDesc, 7, lazyArr[7].getValue(), self.invoiceNumber);
        output.encodeSerializableElement(serialDesc, 8, lazyArr[8].getValue(), self.invoiceDate);
        output.encodeSerializableElement(serialDesc, 9, lazyArr[9].getValue(), self.paymentType);
        output.encodeSerializableElement(serialDesc, 10, lazyArr[10].getValue(), self.checkNumber);
        output.encodeSerializableElement(serialDesc, 11, lazyArr[11].getValue(), self.taxAmount);
        output.encodeSerializableElement(serialDesc, 12, lazyArr[12].getValue(), self.freightAmount);
        output.encodeSerializableElement(serialDesc, 13, lazyArr[13].getValue(), self.invoiceTotal);
        output.encodeSerializableElement(serialDesc, 14, InvoiceItemsModel$$serializer.INSTANCE, self.invoiceItems);
        if (output.shouldEncodeElementDefault(serialDesc, 15) || self.actionButtonType != null) {
            output.encodeNullableSerializableElement(serialDesc, 15, lazyArr[15].getValue(), self.actionButtonType);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 16) && self.pdfAttachment == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 16, PDFModel$$serializer.INSTANCE, self.pdfAttachment);
    }

    public /* synthetic */ InvoiceDetailModel(InvoiceScan invoiceScan, WorkfileInvoiceDetail workfileInvoiceDetail, Long l, long j, Long l2, FormFieldProperty formFieldProperty, FormFieldProperty formFieldProperty2, FormFieldProperty formFieldProperty3, FormFieldProperty formFieldProperty4, DropDownFieldProperty dropDownFieldProperty, FormFieldProperty formFieldProperty5, FormFieldProperty formFieldProperty6, FormFieldProperty formFieldProperty7, FormFieldProperty formFieldProperty8, InvoiceItemsModel invoiceItemsModel, InvoiceDetailActionButtonType invoiceDetailActionButtonType, PDFModel pDFModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(invoiceScan, (i & 2) != 0 ? null : workfileInvoiceDetail, (i & 4) != 0 ? null : l, j, (i & 16) != 0 ? null : l2, formFieldProperty, formFieldProperty2, formFieldProperty3, formFieldProperty4, dropDownFieldProperty, formFieldProperty5, formFieldProperty6, formFieldProperty7, formFieldProperty8, invoiceItemsModel, (i & 32768) != 0 ? null : invoiceDetailActionButtonType, (i & 65536) != 0 ? null : pDFModel);
    }

    public final InvoiceScan getInvoiceScan() {
        return this.invoiceScan;
    }

    public final WorkfileInvoiceDetail getInvoice() {
        return this.invoice;
    }

    public final Long getInvoiceId() {
        return this.invoiceId;
    }

    public final long getInvoiceExtractId() {
        return this.invoiceExtractId;
    }

    public final Long getInvoiceScanId() {
        return this.invoiceScanId;
    }

    public final FormFieldProperty<RepairOrderDetails> getRoDetails() {
        return this.roDetails;
    }

    public final FormFieldProperty<VendorModel> getVendor() {
        return this.vendor;
    }

    public final FormFieldProperty<String> getInvoiceNumber() {
        return this.invoiceNumber;
    }

    public final FormFieldProperty<LocalDateTime> getInvoiceDate() {
        return this.invoiceDate;
    }

    public final DropDownFieldProperty<InvoicePaymentType> getPaymentType() {
        return this.paymentType;
    }

    public final FormFieldProperty<String> getCheckNumber() {
        return this.checkNumber;
    }

    public final FormFieldProperty<CurrencyModel> getTaxAmount() {
        return this.taxAmount;
    }

    public final FormFieldProperty<CurrencyModel> getFreightAmount() {
        return this.freightAmount;
    }

    public final FormFieldProperty<CurrencyModel> getInvoiceTotal() {
        return this.invoiceTotal;
    }

    public final InvoiceItemsModel getInvoiceItems() {
        return this.invoiceItems;
    }

    public final InvoiceDetailActionButtonType getActionButtonType() {
        return this.actionButtonType;
    }

    public final PDFModel getPdfAttachment() {
        return this.pdfAttachment;
    }

    public final boolean isInvoiceScan() {
        return this.invoiceScanId != null;
    }

    /* JADX INFO: compiled from: InvoiceDetailModel.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/InvoiceDetailModel$Companion;", "", "<init>", "()V", "fromJson", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/InvoiceDetailModel;", "jsonString", "", "serializer", "Lkotlinx/serialization/KSerializer;", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<InvoiceDetailModel> serializer() {
            return InvoiceDetailModel$$serializer.INSTANCE;
        }

        public final InvoiceDetailModel fromJson(String jsonString) {
            Intrinsics.checkNotNullParameter(jsonString, "jsonString");
            return (InvoiceDetailModel) JsonKt.Json$default(null, new Function1() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailModel$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return InvoiceDetailModel.Companion.fromJson$lambda$0((JsonBuilder) obj);
                }
            }, 1, null).decodeFromString(serializer(), jsonString);
        }

        static final Unit fromJson$lambda$0(JsonBuilder Json) {
            Intrinsics.checkNotNullParameter(Json, "$this$Json");
            Json.setIgnoreUnknownKeys(true);
            return Unit.INSTANCE;
        }
    }

    public final String toJson() {
        return JsonKt.Json$default(null, new Function1() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailModel$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return InvoiceDetailModel.toJson$lambda$0((JsonBuilder) obj);
            }
        }, 1, null).encodeToString(INSTANCE.serializer(), this);
    }

    static final Unit toJson$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }
}
