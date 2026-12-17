package com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.partDetail;

import com.cccis.cccone.domainObjects.rfcloud.account.Account;
import com.cccis.cccone.domainObjects.rfcloud.account.Account$$serializer;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceScanFlagReason;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceScanItem;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceScanItemStatus;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.repairOrderItems.RepairOrderPartItemModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.repairOrderItems.RepairOrderPartItemModel$$serializer;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.CurrencyModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.CurrencyModel$$serializer;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.DropDownFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.PickerItem;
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
import kotlin.uuid.Uuid;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.ShortSerializer;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;

/* JADX INFO: compiled from: PartDetailModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 f2\u00020\u0001:\u0002fgB\u0085\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\b\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\b\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\b\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\b\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\b\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\b\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000e0\b\u0012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00100\b\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00100\b\u0012\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00100\b\u0012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00140\b\u0012\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00100\b\u0012\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\u0004\b\u001d\u0010\u001eB¹\u0002\b\u0010\u0012\u0006\u0010\u001f\u001a\u00020 \u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\b\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\b\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\b\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\b\u0012\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\b\u0012\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\b\u0012\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\b\u0012\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\b\u0012\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\b\u0012\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\b\u0012\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\b\u0012\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\b\u0012\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b\u0012\b\u0010!\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b\u001d\u0010#J\u0006\u0010;\u001a\u00020\u0014J\u0006\u0010<\u001a\u00020\u0014J\u0006\u0010=\u001a\u00020\u0014J&\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\f2\u0006\u0010C\u001a\u00020DJ\u0006\u0010E\u001a\u00020\u0003J\t\u0010F\u001a\u00020\u0003HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000f\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\u000f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\u000f\u0010K\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J\u000f\u0010L\u001a\b\u0012\u0004\u0012\u00020\u000e0\bHÆ\u0003J\u000f\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00100\bHÆ\u0003J\u000f\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00100\bHÆ\u0003J\u000f\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00100\bHÆ\u0003J\u000f\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00140\bHÆ\u0003J\u000f\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00100\bHÆ\u0003J\u000f\u0010R\u001a\b\u0012\u0004\u0012\u00020\u000e0\bHÆ\u0003J\u000f\u0010S\u001a\b\u0012\u0004\u0012\u00020\u00100\bHÆ\u0003J\u000f\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00100\bHÆ\u0003J\u000f\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00100\bHÆ\u0003J\u000f\u0010V\u001a\b\u0012\u0004\u0012\u00020\u00140\bHÆ\u0003J\u000f\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00100\bHÆ\u0003J\u000f\u0010X\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bHÆ\u0003J«\u0002\u0010Y\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\b2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\b2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\b2\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\b2\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\b2\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\b2\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000e0\b2\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00100\b2\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00100\b2\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00100\b2\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00140\b2\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00100\b2\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bHÆ\u0001J\u0014\u0010Z\u001a\u00020D2\b\u0010[\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\\\u001a\u00020 HÖ\u0081\u0004J\n\u0010]\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010^\u001a\u00020_2\u0006\u0010`\u001a\u00020\u00002\u0006\u0010a\u001a\u00020b2\u0006\u0010c\u001a\u00020dH\u0001¢\u0006\u0002\beR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010%R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b+\u0010*R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\b¢\u0006\b\n\u0000\u001a\u0004\b.\u0010*R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\b¢\u0006\b\n\u0000\u001a\u0004\b/\u0010*R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\b¢\u0006\b\n\u0000\u001a\u0004\b0\u0010*R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\b¢\u0006\b\n\u0000\u001a\u0004\b1\u0010*R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\b¢\u0006\b\n\u0000\u001a\u0004\b2\u0010*R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\b¢\u0006\b\n\u0000\u001a\u0004\b3\u0010*R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000e0\b¢\u0006\b\n\u0000\u001a\u0004\b4\u0010*R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00100\b¢\u0006\b\n\u0000\u001a\u0004\b5\u0010*R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00100\b¢\u0006\b\n\u0000\u001a\u0004\b6\u0010*R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00100\b¢\u0006\b\n\u0000\u001a\u0004\b7\u0010*R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00140\b¢\u0006\b\n\u0000\u001a\u0004\b8\u0010*R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00100\b¢\u0006\b\n\u0000\u001a\u0004\b9\u0010*R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\b\n\u0000\u001a\u0004\b:\u0010-¨\u0006h"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/partDetail/PartDetailModel;", "", "id", "", "partType", "repairOrderPartItemModel", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/repairOrderItems/RepairOrderPartItemModel;", "partNumber", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;", "partDescription", "account", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFieldProperty;", "Lcom/cccis/cccone/domainObjects/rfcloud/account/Account;", "receiveQuantity", "", "unitListPrice", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/CurrencyModel;", "unitCost", "extendedCost", "discountPercentage", "", "marginCost", "expectedReceiveQuantity", "expectedUnitListPrice", "expectedUnitCost", "expectedExtendedCost", "expectedDiscountPercentage", "expectedMarginCost", "flagReason", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/repairOrderItems/RepairOrderPartItemModel;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFieldProperty;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/repairOrderItems/RepairOrderPartItemModel;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFieldProperty;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getPartType", "getRepairOrderPartItemModel", "()Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/repairOrderItems/RepairOrderPartItemModel;", "getPartNumber", "()Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;", "getPartDescription", "getAccount", "()Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFieldProperty;", "getReceiveQuantity", "getUnitListPrice", "getUnitCost", "getExtendedCost", "getDiscountPercentage", "getMarginCost", "getExpectedReceiveQuantity", "getExpectedUnitListPrice", "getExpectedUnitCost", "getExpectedExtendedCost", "getExpectedDiscountPercentage", "getExpectedMarginCost", "getFlagReason", "calculateExtendedCost", "calculateMarginPrice", "calculateDiscountPercent", "toInvoiceScanItem", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScanItem;", "invoiceScanId", "", "vendorDiscountPercent", "isReceived", "", "toJson", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$parts", "Companion", "$serializer", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class PartDetailModel {
    private final DropDownFieldProperty<Account> account;
    private final FormFieldProperty<Double> discountPercentage;
    private final FormFieldProperty<Double> expectedDiscountPercentage;
    private final FormFieldProperty<CurrencyModel> expectedExtendedCost;
    private final FormFieldProperty<CurrencyModel> expectedMarginCost;
    private final FormFieldProperty<Short> expectedReceiveQuantity;
    private final FormFieldProperty<CurrencyModel> expectedUnitCost;
    private final FormFieldProperty<CurrencyModel> expectedUnitListPrice;
    private final FormFieldProperty<CurrencyModel> extendedCost;
    private final DropDownFieldProperty<String> flagReason;
    private final String id;
    private final FormFieldProperty<CurrencyModel> marginCost;
    private final FormFieldProperty<String> partDescription;
    private final FormFieldProperty<String> partNumber;
    private final String partType;
    private final FormFieldProperty<Short> receiveQuantity;
    private final RepairOrderPartItemModel repairOrderPartItemModel;
    private final FormFieldProperty<CurrencyModel> unitCost;
    private final FormFieldProperty<CurrencyModel> unitListPrice;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailModel$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PartDetailModel._childSerializers$_anonymous_();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailModel$$ExternalSyntheticLambda14
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PartDetailModel._childSerializers$_anonymous_$0();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailModel$$ExternalSyntheticLambda15
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PartDetailModel._childSerializers$_anonymous_$1();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailModel$$ExternalSyntheticLambda16
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PartDetailModel._childSerializers$_anonymous_$2();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailModel$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PartDetailModel._childSerializers$_anonymous_$3();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailModel$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PartDetailModel._childSerializers$_anonymous_$4();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailModel$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PartDetailModel._childSerializers$_anonymous_$5();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailModel$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PartDetailModel._childSerializers$_anonymous_$6();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailModel$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PartDetailModel._childSerializers$_anonymous_$7();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailModel$$ExternalSyntheticLambda6
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PartDetailModel._childSerializers$_anonymous_$8();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailModel$$ExternalSyntheticLambda8
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PartDetailModel._childSerializers$_anonymous_$9();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailModel$$ExternalSyntheticLambda9
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PartDetailModel._childSerializers$_anonymous_$10();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailModel$$ExternalSyntheticLambda10
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PartDetailModel._childSerializers$_anonymous_$11();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailModel$$ExternalSyntheticLambda11
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PartDetailModel._childSerializers$_anonymous_$12();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailModel$$ExternalSyntheticLambda12
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PartDetailModel._childSerializers$_anonymous_$13();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailModel$$ExternalSyntheticLambda13
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PartDetailModel._childSerializers$_anonymous_$14();
        }
    })};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return FormFieldProperty.INSTANCE.serializer(StringSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return FormFieldProperty.INSTANCE.serializer(StringSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return DropDownFieldProperty.INSTANCE.serializer(Account$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$10() {
        return FormFieldProperty.INSTANCE.serializer(CurrencyModel$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$11() {
        return FormFieldProperty.INSTANCE.serializer(CurrencyModel$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$12() {
        return FormFieldProperty.INSTANCE.serializer(DoubleSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$13() {
        return FormFieldProperty.INSTANCE.serializer(CurrencyModel$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$14() {
        return DropDownFieldProperty.INSTANCE.serializer(StringSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
        return FormFieldProperty.INSTANCE.serializer(ShortSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$3() {
        return FormFieldProperty.INSTANCE.serializer(CurrencyModel$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$4() {
        return FormFieldProperty.INSTANCE.serializer(CurrencyModel$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$5() {
        return FormFieldProperty.INSTANCE.serializer(CurrencyModel$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$6() {
        return FormFieldProperty.INSTANCE.serializer(DoubleSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$7() {
        return FormFieldProperty.INSTANCE.serializer(CurrencyModel$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$8() {
        return FormFieldProperty.INSTANCE.serializer(ShortSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$9() {
        return FormFieldProperty.INSTANCE.serializer(CurrencyModel$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PartDetailModel copy$default(PartDetailModel partDetailModel, String str, String str2, RepairOrderPartItemModel repairOrderPartItemModel, FormFieldProperty formFieldProperty, FormFieldProperty formFieldProperty2, DropDownFieldProperty dropDownFieldProperty, FormFieldProperty formFieldProperty3, FormFieldProperty formFieldProperty4, FormFieldProperty formFieldProperty5, FormFieldProperty formFieldProperty6, FormFieldProperty formFieldProperty7, FormFieldProperty formFieldProperty8, FormFieldProperty formFieldProperty9, FormFieldProperty formFieldProperty10, FormFieldProperty formFieldProperty11, FormFieldProperty formFieldProperty12, FormFieldProperty formFieldProperty13, FormFieldProperty formFieldProperty14, DropDownFieldProperty dropDownFieldProperty2, int i, Object obj) {
        DropDownFieldProperty dropDownFieldProperty3;
        FormFieldProperty formFieldProperty15;
        String str3 = (i & 1) != 0 ? partDetailModel.id : str;
        String str4 = (i & 2) != 0 ? partDetailModel.partType : str2;
        RepairOrderPartItemModel repairOrderPartItemModel2 = (i & 4) != 0 ? partDetailModel.repairOrderPartItemModel : repairOrderPartItemModel;
        FormFieldProperty formFieldProperty16 = (i & 8) != 0 ? partDetailModel.partNumber : formFieldProperty;
        FormFieldProperty formFieldProperty17 = (i & 16) != 0 ? partDetailModel.partDescription : formFieldProperty2;
        DropDownFieldProperty dropDownFieldProperty4 = (i & 32) != 0 ? partDetailModel.account : dropDownFieldProperty;
        FormFieldProperty formFieldProperty18 = (i & 64) != 0 ? partDetailModel.receiveQuantity : formFieldProperty3;
        FormFieldProperty formFieldProperty19 = (i & 128) != 0 ? partDetailModel.unitListPrice : formFieldProperty4;
        FormFieldProperty formFieldProperty20 = (i & 256) != 0 ? partDetailModel.unitCost : formFieldProperty5;
        FormFieldProperty formFieldProperty21 = (i & 512) != 0 ? partDetailModel.extendedCost : formFieldProperty6;
        FormFieldProperty formFieldProperty22 = (i & 1024) != 0 ? partDetailModel.discountPercentage : formFieldProperty7;
        FormFieldProperty formFieldProperty23 = (i & 2048) != 0 ? partDetailModel.marginCost : formFieldProperty8;
        FormFieldProperty formFieldProperty24 = (i & 4096) != 0 ? partDetailModel.expectedReceiveQuantity : formFieldProperty9;
        FormFieldProperty formFieldProperty25 = (i & 8192) != 0 ? partDetailModel.expectedUnitListPrice : formFieldProperty10;
        String str5 = str3;
        FormFieldProperty formFieldProperty26 = (i & 16384) != 0 ? partDetailModel.expectedUnitCost : formFieldProperty11;
        FormFieldProperty formFieldProperty27 = (i & 32768) != 0 ? partDetailModel.expectedExtendedCost : formFieldProperty12;
        FormFieldProperty formFieldProperty28 = (i & 65536) != 0 ? partDetailModel.expectedDiscountPercentage : formFieldProperty13;
        FormFieldProperty formFieldProperty29 = (i & 131072) != 0 ? partDetailModel.expectedMarginCost : formFieldProperty14;
        if ((i & 262144) != 0) {
            formFieldProperty15 = formFieldProperty29;
            dropDownFieldProperty3 = partDetailModel.flagReason;
        } else {
            dropDownFieldProperty3 = dropDownFieldProperty2;
            formFieldProperty15 = formFieldProperty29;
        }
        return partDetailModel.copy(str5, str4, repairOrderPartItemModel2, formFieldProperty16, formFieldProperty17, dropDownFieldProperty4, formFieldProperty18, formFieldProperty19, formFieldProperty20, formFieldProperty21, formFieldProperty22, formFieldProperty23, formFieldProperty24, formFieldProperty25, formFieldProperty26, formFieldProperty27, formFieldProperty28, formFieldProperty15, dropDownFieldProperty3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    public final FormFieldProperty<CurrencyModel> component10() {
        return this.extendedCost;
    }

    public final FormFieldProperty<Double> component11() {
        return this.discountPercentage;
    }

    public final FormFieldProperty<CurrencyModel> component12() {
        return this.marginCost;
    }

    public final FormFieldProperty<Short> component13() {
        return this.expectedReceiveQuantity;
    }

    public final FormFieldProperty<CurrencyModel> component14() {
        return this.expectedUnitListPrice;
    }

    public final FormFieldProperty<CurrencyModel> component15() {
        return this.expectedUnitCost;
    }

    public final FormFieldProperty<CurrencyModel> component16() {
        return this.expectedExtendedCost;
    }

    public final FormFieldProperty<Double> component17() {
        return this.expectedDiscountPercentage;
    }

    public final FormFieldProperty<CurrencyModel> component18() {
        return this.expectedMarginCost;
    }

    public final DropDownFieldProperty<String> component19() {
        return this.flagReason;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPartType() {
        return this.partType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final RepairOrderPartItemModel getRepairOrderPartItemModel() {
        return this.repairOrderPartItemModel;
    }

    public final FormFieldProperty<String> component4() {
        return this.partNumber;
    }

    public final FormFieldProperty<String> component5() {
        return this.partDescription;
    }

    public final DropDownFieldProperty<Account> component6() {
        return this.account;
    }

    public final FormFieldProperty<Short> component7() {
        return this.receiveQuantity;
    }

    public final FormFieldProperty<CurrencyModel> component8() {
        return this.unitListPrice;
    }

    public final FormFieldProperty<CurrencyModel> component9() {
        return this.unitCost;
    }

    public final PartDetailModel copy(String id, String partType, RepairOrderPartItemModel repairOrderPartItemModel, FormFieldProperty<String> partNumber, FormFieldProperty<String> partDescription, DropDownFieldProperty<Account> account, FormFieldProperty<Short> receiveQuantity, FormFieldProperty<CurrencyModel> unitListPrice, FormFieldProperty<CurrencyModel> unitCost, FormFieldProperty<CurrencyModel> extendedCost, FormFieldProperty<Double> discountPercentage, FormFieldProperty<CurrencyModel> marginCost, FormFieldProperty<Short> expectedReceiveQuantity, FormFieldProperty<CurrencyModel> expectedUnitListPrice, FormFieldProperty<CurrencyModel> expectedUnitCost, FormFieldProperty<CurrencyModel> expectedExtendedCost, FormFieldProperty<Double> expectedDiscountPercentage, FormFieldProperty<CurrencyModel> expectedMarginCost, DropDownFieldProperty<String> flagReason) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(partNumber, "partNumber");
        Intrinsics.checkNotNullParameter(partDescription, "partDescription");
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(receiveQuantity, "receiveQuantity");
        Intrinsics.checkNotNullParameter(unitListPrice, "unitListPrice");
        Intrinsics.checkNotNullParameter(unitCost, "unitCost");
        Intrinsics.checkNotNullParameter(extendedCost, "extendedCost");
        Intrinsics.checkNotNullParameter(discountPercentage, "discountPercentage");
        Intrinsics.checkNotNullParameter(marginCost, "marginCost");
        Intrinsics.checkNotNullParameter(expectedReceiveQuantity, "expectedReceiveQuantity");
        Intrinsics.checkNotNullParameter(expectedUnitListPrice, "expectedUnitListPrice");
        Intrinsics.checkNotNullParameter(expectedUnitCost, "expectedUnitCost");
        Intrinsics.checkNotNullParameter(expectedExtendedCost, "expectedExtendedCost");
        Intrinsics.checkNotNullParameter(expectedDiscountPercentage, "expectedDiscountPercentage");
        Intrinsics.checkNotNullParameter(expectedMarginCost, "expectedMarginCost");
        Intrinsics.checkNotNullParameter(flagReason, "flagReason");
        return new PartDetailModel(id, partType, repairOrderPartItemModel, partNumber, partDescription, account, receiveQuantity, unitListPrice, unitCost, extendedCost, discountPercentage, marginCost, expectedReceiveQuantity, expectedUnitListPrice, expectedUnitCost, expectedExtendedCost, expectedDiscountPercentage, expectedMarginCost, flagReason);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PartDetailModel)) {
            return false;
        }
        PartDetailModel partDetailModel = (PartDetailModel) other;
        return Intrinsics.areEqual(this.id, partDetailModel.id) && Intrinsics.areEqual(this.partType, partDetailModel.partType) && Intrinsics.areEqual(this.repairOrderPartItemModel, partDetailModel.repairOrderPartItemModel) && Intrinsics.areEqual(this.partNumber, partDetailModel.partNumber) && Intrinsics.areEqual(this.partDescription, partDetailModel.partDescription) && Intrinsics.areEqual(this.account, partDetailModel.account) && Intrinsics.areEqual(this.receiveQuantity, partDetailModel.receiveQuantity) && Intrinsics.areEqual(this.unitListPrice, partDetailModel.unitListPrice) && Intrinsics.areEqual(this.unitCost, partDetailModel.unitCost) && Intrinsics.areEqual(this.extendedCost, partDetailModel.extendedCost) && Intrinsics.areEqual(this.discountPercentage, partDetailModel.discountPercentage) && Intrinsics.areEqual(this.marginCost, partDetailModel.marginCost) && Intrinsics.areEqual(this.expectedReceiveQuantity, partDetailModel.expectedReceiveQuantity) && Intrinsics.areEqual(this.expectedUnitListPrice, partDetailModel.expectedUnitListPrice) && Intrinsics.areEqual(this.expectedUnitCost, partDetailModel.expectedUnitCost) && Intrinsics.areEqual(this.expectedExtendedCost, partDetailModel.expectedExtendedCost) && Intrinsics.areEqual(this.expectedDiscountPercentage, partDetailModel.expectedDiscountPercentage) && Intrinsics.areEqual(this.expectedMarginCost, partDetailModel.expectedMarginCost) && Intrinsics.areEqual(this.flagReason, partDetailModel.flagReason);
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.partType;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        RepairOrderPartItemModel repairOrderPartItemModel = this.repairOrderPartItemModel;
        return ((((((((((((((((((((((((((((((((iHashCode2 + (repairOrderPartItemModel != null ? repairOrderPartItemModel.hashCode() : 0)) * 31) + this.partNumber.hashCode()) * 31) + this.partDescription.hashCode()) * 31) + this.account.hashCode()) * 31) + this.receiveQuantity.hashCode()) * 31) + this.unitListPrice.hashCode()) * 31) + this.unitCost.hashCode()) * 31) + this.extendedCost.hashCode()) * 31) + this.discountPercentage.hashCode()) * 31) + this.marginCost.hashCode()) * 31) + this.expectedReceiveQuantity.hashCode()) * 31) + this.expectedUnitListPrice.hashCode()) * 31) + this.expectedUnitCost.hashCode()) * 31) + this.expectedExtendedCost.hashCode()) * 31) + this.expectedDiscountPercentage.hashCode()) * 31) + this.expectedMarginCost.hashCode()) * 31) + this.flagReason.hashCode();
    }

    public String toString() {
        return "PartDetailModel(id=" + this.id + ", partType=" + this.partType + ", repairOrderPartItemModel=" + this.repairOrderPartItemModel + ", partNumber=" + this.partNumber + ", partDescription=" + this.partDescription + ", account=" + this.account + ", receiveQuantity=" + this.receiveQuantity + ", unitListPrice=" + this.unitListPrice + ", unitCost=" + this.unitCost + ", extendedCost=" + this.extendedCost + ", discountPercentage=" + this.discountPercentage + ", marginCost=" + this.marginCost + ", expectedReceiveQuantity=" + this.expectedReceiveQuantity + ", expectedUnitListPrice=" + this.expectedUnitListPrice + ", expectedUnitCost=" + this.expectedUnitCost + ", expectedExtendedCost=" + this.expectedExtendedCost + ", expectedDiscountPercentage=" + this.expectedDiscountPercentage + ", expectedMarginCost=" + this.expectedMarginCost + ", flagReason=" + this.flagReason + ")";
    }

    public /* synthetic */ PartDetailModel(int i, String str, String str2, RepairOrderPartItemModel repairOrderPartItemModel, FormFieldProperty formFieldProperty, FormFieldProperty formFieldProperty2, DropDownFieldProperty dropDownFieldProperty, FormFieldProperty formFieldProperty3, FormFieldProperty formFieldProperty4, FormFieldProperty formFieldProperty5, FormFieldProperty formFieldProperty6, FormFieldProperty formFieldProperty7, FormFieldProperty formFieldProperty8, FormFieldProperty formFieldProperty9, FormFieldProperty formFieldProperty10, FormFieldProperty formFieldProperty11, FormFieldProperty formFieldProperty12, FormFieldProperty formFieldProperty13, FormFieldProperty formFieldProperty14, DropDownFieldProperty dropDownFieldProperty2, SerializationConstructorMarker serializationConstructorMarker) {
        if (524286 != (i & 524286)) {
            PluginExceptionsKt.throwMissingFieldException(i, 524286, PartDetailModel$$serializer.INSTANCE.getDescriptor());
        }
        if ((i & 1) == 0) {
            this.id = Uuid.INSTANCE.random().toString();
        } else {
            this.id = str;
        }
        this.partType = str2;
        this.repairOrderPartItemModel = repairOrderPartItemModel;
        this.partNumber = formFieldProperty;
        this.partDescription = formFieldProperty2;
        this.account = dropDownFieldProperty;
        this.receiveQuantity = formFieldProperty3;
        this.unitListPrice = formFieldProperty4;
        this.unitCost = formFieldProperty5;
        this.extendedCost = formFieldProperty6;
        this.discountPercentage = formFieldProperty7;
        this.marginCost = formFieldProperty8;
        this.expectedReceiveQuantity = formFieldProperty9;
        this.expectedUnitListPrice = formFieldProperty10;
        this.expectedUnitCost = formFieldProperty11;
        this.expectedExtendedCost = formFieldProperty12;
        this.expectedDiscountPercentage = formFieldProperty13;
        this.expectedMarginCost = formFieldProperty14;
        this.flagReason = dropDownFieldProperty2;
    }

    public PartDetailModel(String id, String str, RepairOrderPartItemModel repairOrderPartItemModel, FormFieldProperty<String> partNumber, FormFieldProperty<String> partDescription, DropDownFieldProperty<Account> account, FormFieldProperty<Short> receiveQuantity, FormFieldProperty<CurrencyModel> unitListPrice, FormFieldProperty<CurrencyModel> unitCost, FormFieldProperty<CurrencyModel> extendedCost, FormFieldProperty<Double> discountPercentage, FormFieldProperty<CurrencyModel> marginCost, FormFieldProperty<Short> expectedReceiveQuantity, FormFieldProperty<CurrencyModel> expectedUnitListPrice, FormFieldProperty<CurrencyModel> expectedUnitCost, FormFieldProperty<CurrencyModel> expectedExtendedCost, FormFieldProperty<Double> expectedDiscountPercentage, FormFieldProperty<CurrencyModel> expectedMarginCost, DropDownFieldProperty<String> flagReason) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(partNumber, "partNumber");
        Intrinsics.checkNotNullParameter(partDescription, "partDescription");
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(receiveQuantity, "receiveQuantity");
        Intrinsics.checkNotNullParameter(unitListPrice, "unitListPrice");
        Intrinsics.checkNotNullParameter(unitCost, "unitCost");
        Intrinsics.checkNotNullParameter(extendedCost, "extendedCost");
        Intrinsics.checkNotNullParameter(discountPercentage, "discountPercentage");
        Intrinsics.checkNotNullParameter(marginCost, "marginCost");
        Intrinsics.checkNotNullParameter(expectedReceiveQuantity, "expectedReceiveQuantity");
        Intrinsics.checkNotNullParameter(expectedUnitListPrice, "expectedUnitListPrice");
        Intrinsics.checkNotNullParameter(expectedUnitCost, "expectedUnitCost");
        Intrinsics.checkNotNullParameter(expectedExtendedCost, "expectedExtendedCost");
        Intrinsics.checkNotNullParameter(expectedDiscountPercentage, "expectedDiscountPercentage");
        Intrinsics.checkNotNullParameter(expectedMarginCost, "expectedMarginCost");
        Intrinsics.checkNotNullParameter(flagReason, "flagReason");
        this.id = id;
        this.partType = str;
        this.repairOrderPartItemModel = repairOrderPartItemModel;
        this.partNumber = partNumber;
        this.partDescription = partDescription;
        this.account = account;
        this.receiveQuantity = receiveQuantity;
        this.unitListPrice = unitListPrice;
        this.unitCost = unitCost;
        this.extendedCost = extendedCost;
        this.discountPercentage = discountPercentage;
        this.marginCost = marginCost;
        this.expectedReceiveQuantity = expectedReceiveQuantity;
        this.expectedUnitListPrice = expectedUnitListPrice;
        this.expectedUnitCost = expectedUnitCost;
        this.expectedExtendedCost = expectedExtendedCost;
        this.expectedDiscountPercentage = expectedDiscountPercentage;
        this.expectedMarginCost = expectedMarginCost;
        this.flagReason = flagReason;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$parts(PartDetailModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.id, Uuid.INSTANCE.random().toString())) {
            output.encodeStringElement(serialDesc, 0, self.id);
        }
        output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.partType);
        output.encodeNullableSerializableElement(serialDesc, 2, RepairOrderPartItemModel$$serializer.INSTANCE, self.repairOrderPartItemModel);
        output.encodeSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.partNumber);
        output.encodeSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.partDescription);
        output.encodeSerializableElement(serialDesc, 5, lazyArr[5].getValue(), self.account);
        output.encodeSerializableElement(serialDesc, 6, lazyArr[6].getValue(), self.receiveQuantity);
        output.encodeSerializableElement(serialDesc, 7, lazyArr[7].getValue(), self.unitListPrice);
        output.encodeSerializableElement(serialDesc, 8, lazyArr[8].getValue(), self.unitCost);
        output.encodeSerializableElement(serialDesc, 9, lazyArr[9].getValue(), self.extendedCost);
        output.encodeSerializableElement(serialDesc, 10, lazyArr[10].getValue(), self.discountPercentage);
        output.encodeSerializableElement(serialDesc, 11, lazyArr[11].getValue(), self.marginCost);
        output.encodeSerializableElement(serialDesc, 12, lazyArr[12].getValue(), self.expectedReceiveQuantity);
        output.encodeSerializableElement(serialDesc, 13, lazyArr[13].getValue(), self.expectedUnitListPrice);
        output.encodeSerializableElement(serialDesc, 14, lazyArr[14].getValue(), self.expectedUnitCost);
        output.encodeSerializableElement(serialDesc, 15, lazyArr[15].getValue(), self.expectedExtendedCost);
        output.encodeSerializableElement(serialDesc, 16, lazyArr[16].getValue(), self.expectedDiscountPercentage);
        output.encodeSerializableElement(serialDesc, 17, lazyArr[17].getValue(), self.expectedMarginCost);
        output.encodeSerializableElement(serialDesc, 18, lazyArr[18].getValue(), self.flagReason);
    }

    public /* synthetic */ PartDetailModel(String str, String str2, RepairOrderPartItemModel repairOrderPartItemModel, FormFieldProperty formFieldProperty, FormFieldProperty formFieldProperty2, DropDownFieldProperty dropDownFieldProperty, FormFieldProperty formFieldProperty3, FormFieldProperty formFieldProperty4, FormFieldProperty formFieldProperty5, FormFieldProperty formFieldProperty6, FormFieldProperty formFieldProperty7, FormFieldProperty formFieldProperty8, FormFieldProperty formFieldProperty9, FormFieldProperty formFieldProperty10, FormFieldProperty formFieldProperty11, FormFieldProperty formFieldProperty12, FormFieldProperty formFieldProperty13, FormFieldProperty formFieldProperty14, DropDownFieldProperty dropDownFieldProperty2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? Uuid.INSTANCE.random().toString() : str, str2, repairOrderPartItemModel, formFieldProperty, formFieldProperty2, dropDownFieldProperty, formFieldProperty3, formFieldProperty4, formFieldProperty5, formFieldProperty6, formFieldProperty7, formFieldProperty8, formFieldProperty9, formFieldProperty10, formFieldProperty11, formFieldProperty12, formFieldProperty13, formFieldProperty14, dropDownFieldProperty2);
    }

    public final String getId() {
        return this.id;
    }

    public final String getPartType() {
        return this.partType;
    }

    public final RepairOrderPartItemModel getRepairOrderPartItemModel() {
        return this.repairOrderPartItemModel;
    }

    public final FormFieldProperty<String> getPartNumber() {
        return this.partNumber;
    }

    public final FormFieldProperty<String> getPartDescription() {
        return this.partDescription;
    }

    public final DropDownFieldProperty<Account> getAccount() {
        return this.account;
    }

    public final FormFieldProperty<Short> getReceiveQuantity() {
        return this.receiveQuantity;
    }

    public final FormFieldProperty<CurrencyModel> getUnitListPrice() {
        return this.unitListPrice;
    }

    public final FormFieldProperty<CurrencyModel> getUnitCost() {
        return this.unitCost;
    }

    public final FormFieldProperty<CurrencyModel> getExtendedCost() {
        return this.extendedCost;
    }

    public final FormFieldProperty<Double> getDiscountPercentage() {
        return this.discountPercentage;
    }

    public final FormFieldProperty<CurrencyModel> getMarginCost() {
        return this.marginCost;
    }

    public final FormFieldProperty<Short> getExpectedReceiveQuantity() {
        return this.expectedReceiveQuantity;
    }

    public final FormFieldProperty<CurrencyModel> getExpectedUnitListPrice() {
        return this.expectedUnitListPrice;
    }

    public final FormFieldProperty<CurrencyModel> getExpectedUnitCost() {
        return this.expectedUnitCost;
    }

    public final FormFieldProperty<CurrencyModel> getExpectedExtendedCost() {
        return this.expectedExtendedCost;
    }

    public final FormFieldProperty<Double> getExpectedDiscountPercentage() {
        return this.expectedDiscountPercentage;
    }

    public final FormFieldProperty<CurrencyModel> getExpectedMarginCost() {
        return this.expectedMarginCost;
    }

    public final DropDownFieldProperty<String> getFlagReason() {
        return this.flagReason;
    }

    public final double calculateExtendedCost() {
        Double amount;
        CurrencyModel value = this.unitCost.getValue();
        double dDoubleValue = (value == null || (amount = value.getAmount()) == null) ? 0.0d : amount.doubleValue();
        Short value2 = this.receiveQuantity.getValue();
        return dDoubleValue * ((double) (value2 != null ? value2.shortValue() : (short) 0));
    }

    public final double calculateMarginPrice() {
        Double amount;
        Double amount2;
        CurrencyModel value = this.unitListPrice.getValue();
        double dDoubleValue = 0.0d;
        double dDoubleValue2 = (value == null || (amount2 = value.getAmount()) == null) ? 0.0d : amount2.doubleValue();
        Short value2 = this.receiveQuantity.getValue();
        double dShortValue = dDoubleValue2 * ((double) (value2 != null ? value2.shortValue() : (short) 0));
        CurrencyModel value3 = this.extendedCost.getValue();
        if (value3 != null && (amount = value3.getAmount()) != null) {
            dDoubleValue = amount.doubleValue();
        }
        return dShortValue - dDoubleValue;
    }

    public final double calculateDiscountPercent() {
        Double amount;
        Double amount2;
        CurrencyModel value = this.unitListPrice.getValue();
        double dDoubleValue = (value == null || (amount2 = value.getAmount()) == null) ? 0.0d : amount2.doubleValue();
        CurrencyModel value2 = this.unitCost.getValue();
        double dDoubleValue2 = (value2 == null || (amount = value2.getAmount()) == null) ? 0.0d : amount.doubleValue();
        if (dDoubleValue == 0.0d) {
            return 0.0d;
        }
        return 1.0d - (dDoubleValue2 / dDoubleValue);
    }

    public final InvoiceScanItem toInvoiceScanItem(long invoiceScanId, double vendorDiscountPercent, Account account, boolean isReceived) {
        Double amount;
        Double amount2;
        Double amount3;
        Intrinsics.checkNotNullParameter(account, "account");
        String value = this.partNumber.getValue();
        String str = value == null ? "" : value;
        RepairOrderPartItemModel repairOrderPartItemModel = this.repairOrderPartItemModel;
        Long repairOrderItemID = repairOrderPartItemModel != null ? repairOrderPartItemModel.getRepairOrderItemID() : null;
        String str2 = this.partType;
        String value2 = this.partDescription.getValue();
        String str3 = value2 == null ? "" : value2;
        Short value3 = this.receiveQuantity.getValue();
        short sShortValue = value3 != null ? value3.shortValue() : (short) 0;
        CurrencyModel value4 = this.unitListPrice.getValue();
        double dDoubleValue = (value4 == null || (amount3 = value4.getAmount()) == null) ? 0.0d : amount3.doubleValue();
        CurrencyModel value5 = this.unitCost.getValue();
        double dDoubleValue2 = (value5 == null || (amount2 = value5.getAmount()) == null) ? 0.0d : amount2.doubleValue();
        CurrencyModel value6 = this.extendedCost.getValue();
        double dDoubleValue3 = (value6 == null || (amount = value6.getAmount()) == null) ? 0.0d : amount.doubleValue();
        Double value7 = this.discountPercentage.getValue();
        double dDoubleValue4 = value7 != null ? value7.doubleValue() : 0.0d;
        RepairOrderPartItemModel repairOrderPartItemModel2 = this.repairOrderPartItemModel;
        Integer lineNumber = repairOrderPartItemModel2 != null ? repairOrderPartItemModel2.getLineNumber() : null;
        InvoiceScanFlagReason.Companion companion = InvoiceScanFlagReason.INSTANCE;
        PickerItem<String> selectedItem = this.flagReason.getSelectedItem();
        return new InvoiceScanItem(null, Long.valueOf(invoiceScanId), repairOrderItemID, null, str, str3, str2, sShortValue, dDoubleValue, dDoubleValue2, vendorDiscountPercent, dDoubleValue3, dDoubleValue4, account, lineNumber, isReceived, companion.fromString(selectedItem != null ? selectedItem.getValue() : null), InvoiceScanItemStatus.Add);
    }

    /* JADX INFO: compiled from: PartDetailModel.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/partDetail/PartDetailModel$Companion;", "", "<init>", "()V", "fromJson", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/partDetail/PartDetailModel;", "jsonString", "", "serializer", "Lkotlinx/serialization/KSerializer;", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<PartDetailModel> serializer() {
            return PartDetailModel$$serializer.INSTANCE;
        }

        public final PartDetailModel fromJson(String jsonString) {
            Intrinsics.checkNotNullParameter(jsonString, "jsonString");
            return (PartDetailModel) JsonKt.Json$default(null, new Function1() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailModel$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PartDetailModel.Companion.fromJson$lambda$0((JsonBuilder) obj);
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
        return JsonKt.Json$default(null, new Function1() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailModel$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PartDetailModel.toJson$lambda$0((JsonBuilder) obj);
            }
        }, 1, null).encodeToString(INSTANCE.serializer(), this);
    }

    static final Unit toJson$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }
}
