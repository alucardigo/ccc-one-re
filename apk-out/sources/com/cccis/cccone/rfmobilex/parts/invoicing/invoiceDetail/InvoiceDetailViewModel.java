package com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail;

import androidx.core.app.NotificationCompat;
import com.cccis.cccone.domainObjects.rfcloud.invoice.InvoicePaymentType;
import com.cccis.cccone.domainObjects.rfcloud.repairOrder.RepairOrderPartInfo;
import com.cccis.cccone.domainObjects.rfcloud.vendor.Vendor;
import com.cccis.cccone.rfmobilex.parts.InvoicingScopes;
import com.cccis.cccone.rfmobilex.parts.analytics.InvoiceAnalyticsEvents;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.FinalizeInvoiceScanResponse;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceScan;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceScanItem;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceScanStatus;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.UpsertInvoiceScanResponse;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemModelFactory;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemViewModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsTotalModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.repairOrderItems.RepairOrderPartItemModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.vendorSearch.VendorSearchViewModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.service.IPartsService;
import com.cccis.cccone.rfmobilx.feature.common.pdf.PDFModel;
import com.cccis.cccone.rfmobilx.feature.common.pdf.PDFViewModel;
import com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase;
import com.cccis.cccone.xrfmobile.common.repairOrder.RepairOrderDetails;
import com.cccis.cccone.xrfmobile.common.vendor.VendorModel;
import com.cccis.cccone.xrfmobile.core.analytics.SharedPerfTrace;
import com.cccis.cccone.xrfmobile.core.date.LocalDateTime_ExtKt;
import com.cccis.cccone.xrfmobile.core.exceptions.CCCException;
import com.cccis.cccone.xrfmobile.core.exceptions.ExceptionUtilKt;
import com.cccis.cccone.xrfmobile.core.io.ISecureFileSystemCache;
import com.cccis.cccone.xrfmobile.core.tracing.ITracer;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.CurrencyModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.DropDownFormFieldPropertyViewModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldPropertyViewModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.IFormFieldValidatable;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.PickerItem;
import com.google.firebase.analytics.FirebaseAnalytics;
import defpackage.InvoiceDetailRepairOrderDetailViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.uuid.Uuid;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.datetime.LocalDateTime;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.definition.BeanDefinition;
import org.koin.core.definition.Kind;
import org.koin.core.instance.InstanceFactory;
import org.koin.core.instance.ScopedInstanceFactory;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.qualifier.QualifierKt;
import org.koin.core.registry.InstanceRegistry;
import org.koin.core.scope.Scope;
import org.koin.ext.KClassExtKt;
import org.koin.mp.KoinPlatformTools;

/* JADX INFO: compiled from: InvoiceDetailViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000þ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\b\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010i\u001a\u00020jH\u0094@¢\u0006\u0002\u0010kJ\u0015\u0010l\u001a\u00020j2\u0006\u0010m\u001a\u00020nH\u0000¢\u0006\u0002\boJ \u0010p\u001a\u00020\"2\u0010\b\u0002\u0010q\u001a\n\u0012\u0004\u0012\u00020j\u0018\u00010rH\u0086@¢\u0006\u0002\u0010sJ\b\u0010t\u001a\u00020\"H\u0002J\u001a\u0010u\u001a\u0004\u0018\u00010v2\b\b\u0002\u0010w\u001a\u00020\"H\u0086@¢\u0006\u0002\u0010xJ\u0010\u0010y\u001a\u00020j2\u0006\u0010z\u001a\u00020vH\u0002J\u001a\u0010{\u001a\u00020j2\n\b\u0002\u0010|\u001a\u0004\u0018\u00010}H\u0086@¢\u0006\u0002\u0010~J\u0015\u0010\u007f\u001a\u00030\u0080\u00012\n\b\u0002\u0010|\u001a\u0004\u0018\u00010}H\u0002J\u001b\u0010\u0081\u0001\u001a\u00020j2\u0007\u0010\u0082\u0001\u001a\u00020c2\u0007\u0010z\u001a\u00030\u0083\u0001H\u0002J\u001b\u0010\u0084\u0001\u001a\u00020j2\t\u0010\u0085\u0001\u001a\u0004\u0018\u00010=H\u0086@¢\u0006\u0003\u0010\u0086\u0001J\u0012\u0010\u0087\u0001\u001a\u00020j2\t\u0010\u0085\u0001\u001a\u0004\u0018\u00010AJ\u0012\u0010\u0088\u0001\u001a\u00020j2\t\u0010\u0085\u0001\u001a\u0004\u0018\u00010\bJ\u0012\u0010\u0089\u0001\u001a\u00020j2\t\u0010\u0085\u0001\u001a\u0004\u0018\u00010FJ\u0019\u0010\u008a\u0001\u001a\u00020j2\u0010\u0010\u0085\u0001\u001a\u000b\u0012\u0004\u0012\u00020J\u0018\u00010\u008b\u0001J\u0012\u0010\u008c\u0001\u001a\u00020j2\t\u0010\u0085\u0001\u001a\u0004\u0018\u00010\bJ\u0019\u0010\u008d\u0001\u001a\u00020j2\n\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u008e\u0001¢\u0006\u0003\u0010\u008f\u0001J\u0019\u0010\u0090\u0001\u001a\u00020j2\n\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u008e\u0001¢\u0006\u0003\u0010\u008f\u0001J\u0019\u0010\u0091\u0001\u001a\u00020j2\n\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u008e\u0001¢\u0006\u0003\u0010\u008f\u0001J\u000f\u0010\u0092\u0001\u001a\u00020jH\u0086@¢\u0006\u0002\u0010kJ\u0017\u0010\u0093\u0001\u001a\u00020j2\u0006\u0010m\u001a\u00020nH\u0000¢\u0006\u0003\b\u0094\u0001J\t\u0010\u0095\u0001\u001a\u00020jH\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001b\u0010\u000b\u001a\u00020\f8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\nR\u0014\u0010\u0013\u001a\u00020\bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\nR\u0014\u0010\u0015\u001a\u00020\bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\nR\u001b\u0010\u0017\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0010\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010\u001c\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u0010\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010!\u001a\u00020\"8F¢\u0006\u0006\u001a\u0004\b!\u0010#R\u0014\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00040%X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00040'¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0014\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00040%X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00040'¢\u0006\b\n\u0000\u001a\u0004\b,\u0010)R\u0011\u0010-\u001a\u00020.¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0014\u00101\u001a\u00020\bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\nR\u0014\u00103\u001a\u00020\bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\nR\u0011\u00105\u001a\u00020\"8F¢\u0006\u0006\u001a\u0004\b5\u0010#R\u001b\u00106\u001a\u0002078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b:\u0010\u0010\u001a\u0004\b8\u00109R\u0017\u0010;\u001a\b\u0012\u0004\u0012\u00020=0<¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R\u0017\u0010@\u001a\b\u0012\u0004\u0012\u00020A0<¢\u0006\b\n\u0000\u001a\u0004\bB\u0010?R\u0017\u0010C\u001a\b\u0012\u0004\u0012\u00020\b0<¢\u0006\b\n\u0000\u001a\u0004\bD\u0010?R\u0017\u0010E\u001a\b\u0012\u0004\u0012\u00020F0<¢\u0006\b\n\u0000\u001a\u0004\bG\u0010?R\u0017\u0010H\u001a\b\u0012\u0004\u0012\u00020J0I¢\u0006\b\n\u0000\u001a\u0004\bK\u0010LR\u0017\u0010M\u001a\b\u0012\u0004\u0012\u00020\b0<¢\u0006\b\n\u0000\u001a\u0004\bN\u0010?R\u0017\u0010O\u001a\b\u0012\u0004\u0012\u00020P0<¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010?R\u0017\u0010R\u001a\b\u0012\u0004\u0012\u00020P0<¢\u0006\b\n\u0000\u001a\u0004\bS\u0010?R\u0017\u0010T\u001a\b\u0012\u0004\u0012\u00020P0<¢\u0006\b\n\u0000\u001a\u0004\bU\u0010?R\u0011\u0010V\u001a\u00020W¢\u0006\b\n\u0000\u001a\u0004\bX\u0010YR\u0013\u0010Z\u001a\u0004\u0018\u00010[¢\u0006\b\n\u0000\u001a\u0004\b\\\u0010]R\u0014\u0010^\u001a\b\u0012\u0004\u0012\u00020`0_X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010a\u001a\u000e\u0012\u0004\u0012\u00020c\u0012\u0004\u0012\u00020d0bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\be\u0010f\"\u0004\bg\u0010h¨\u0006\u0096\u0001"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/InvoiceDetailViewModel;", "Lcom/cccis/cccone/xrfmobile/common/CCCSharedViewModelBase;", "Lorg/koin/core/component/KoinScopeComponent;", "initialState", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/InvoiceDetailModel;", "<init>", "(Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/InvoiceDetailModel;)V", "scopeId", "", "getScopeId", "()Ljava/lang/String;", "scope", "Lorg/koin/core/scope/Scope;", "getScope", "()Lorg/koin/core/scope/Scope;", "scope$delegate", "Lkotlin/Lazy;", "saveErrorPromptTitle", "getSaveErrorPromptTitle", "saveChangesPromptTitle", "getSaveChangesPromptTitle", "saveChangesPromptMessage", "getSaveChangesPromptMessage", "fileSystemCache", "Lcom/cccis/cccone/xrfmobile/core/io/ISecureFileSystemCache;", "getFileSystemCache", "()Lcom/cccis/cccone/xrfmobile/core/io/ISecureFileSystemCache;", "fileSystemCache$delegate", "partsService", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/service/IPartsService;", "getPartsService", "()Lcom/cccis/cccone/rfmobilex/parts/invoicing/service/IPartsService;", "partsService$delegate", "isDirty", "", "()Z", "_model", "Lkotlinx/coroutines/flow/MutableStateFlow;", "model", "Lkotlinx/coroutines/flow/StateFlow;", "getModel", "()Lkotlinx/coroutines/flow/StateFlow;", "_lastSavedModel", "lastSavedModel", "getLastSavedModel", "invoiceItems", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/InvoiceItemsViewModel;", "getInvoiceItems", "()Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/InvoiceItemsViewModel;", "deleteInvoiceTitle", "getDeleteInvoiceTitle", "deleteInvoiceMessage", "getDeleteInvoiceMessage", "isElectronicInvoice", "vendorSearchViewModel", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/vendorSearch/VendorSearchViewModel;", "getVendorSearchViewModel", "()Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/vendorSearch/VendorSearchViewModel;", "vendorSearchViewModel$delegate", "roNumberField", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldPropertyViewModel;", "Lcom/cccis/cccone/xrfmobile/common/repairOrder/RepairOrderDetails;", "getRoNumberField", "()Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldPropertyViewModel;", "vendor", "Lcom/cccis/cccone/xrfmobile/common/vendor/VendorModel;", "getVendor", "invoiceNumber", "getInvoiceNumber", "invoiceDate", "Lkotlinx/datetime/LocalDateTime;", "getInvoiceDate", "paymentType", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFormFieldPropertyViewModel;", "Lcom/cccis/cccone/domainObjects/rfcloud/invoice/InvoicePaymentType;", "getPaymentType", "()Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFormFieldPropertyViewModel;", "checkNumber", "getCheckNumber", FirebaseAnalytics.Param.TAX, "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/CurrencyModel;", "getTax", "freight", "getFreight", "invoiceTotal", "getInvoiceTotal", "roDetails", "LInvoiceDetailRepairOrderDetailViewModel;", "getRoDetails", "()LInvoiceDetailRepairOrderDetailViewModel;", "pdfViewModel", "Lcom/cccis/cccone/rfmobilx/feature/common/pdf/PDFViewModel;", "getPdfViewModel", "()Lcom/cccis/cccone/rfmobilx/feature/common/pdf/PDFViewModel;", "fields", "", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/IFormFieldValidatable;", "invoiceFinalizedTraces", "", "", "Lcom/cccis/cccone/xrfmobile/core/analytics/SharedPerfTrace;", "getInvoiceFinalizedTraces", "()Ljava/util/Map;", "setInvoiceFinalizedTraces", "(Ljava/util/Map;)V", "onActivated", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addNewPart", "item", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/InvoiceItemModel;", "addNewPart$parts", "onNextPressed", "onSaving", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "validate", "finishInvoiceScan", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/FinalizeInvoiceScanResponse;", "saveAsDraft", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onFinalizedInvoiceScanSuccess", "response", "updateInvoiceScan", NotificationCompat.CATEGORY_STATUS, "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScanStatus;", "(Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScanStatus;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "buildInvoiceScan", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScan;", "onSaveInvoiceScanSuccess", "invoiceExtractId", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/UpsertInvoiceScanResponse;", "onRepairOrderDetailsChanged", "newValue", "(Lcom/cccis/cccone/xrfmobile/common/repairOrder/RepairOrderDetails;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onVendorChanged", "onInvoiceNumberChanged", "onInvoiceDateChanged", "onPaymentTypeChanged", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/PickerItem;", "onCheckNumberChanged", "onTaxAmountChanged", "", "(Ljava/lang/Double;)V", "onFreightAmountChanged", "onInvoiceTotalChanged", "onDeleteInvoiceScan", "updateInvoiceItem", "updateInvoiceItem$parts", "onCleared", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class InvoiceDetailViewModel extends CCCSharedViewModelBase implements KoinScopeComponent {
    private final MutableStateFlow<InvoiceDetailModel> _lastSavedModel;
    private final MutableStateFlow<InvoiceDetailModel> _model;
    private final FormFieldPropertyViewModel<String> checkNumber;
    private final String deleteInvoiceMessage;
    private final String deleteInvoiceTitle;
    private final List<IFormFieldValidatable> fields;

    /* JADX INFO: renamed from: fileSystemCache$delegate, reason: from kotlin metadata */
    private final Lazy fileSystemCache;
    private final FormFieldPropertyViewModel<CurrencyModel> freight;
    private final FormFieldPropertyViewModel<LocalDateTime> invoiceDate;
    private Map<Long, SharedPerfTrace> invoiceFinalizedTraces;
    private final InvoiceItemsViewModel invoiceItems;
    private final FormFieldPropertyViewModel<String> invoiceNumber;
    private final FormFieldPropertyViewModel<CurrencyModel> invoiceTotal;
    private final StateFlow<InvoiceDetailModel> lastSavedModel;
    private final StateFlow<InvoiceDetailModel> model;

    /* JADX INFO: renamed from: partsService$delegate, reason: from kotlin metadata */
    private final Lazy partsService;
    private final DropDownFormFieldPropertyViewModel<InvoicePaymentType> paymentType;
    private final PDFViewModel pdfViewModel;
    private final InvoiceDetailRepairOrderDetailViewModel roDetails;
    private final FormFieldPropertyViewModel<RepairOrderDetails> roNumberField;
    private final String saveChangesPromptMessage;
    private final String saveChangesPromptTitle;
    private final String saveErrorPromptTitle;

    /* JADX INFO: renamed from: scope$delegate, reason: from kotlin metadata */
    private final Lazy scope;
    private final String scopeId;
    private final FormFieldPropertyViewModel<CurrencyModel> tax;
    private final FormFieldPropertyViewModel<VendorModel> vendor;

    /* JADX INFO: renamed from: vendorSearchViewModel$delegate, reason: from kotlin metadata */
    private final Lazy vendorSearchViewModel;

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailViewModel$finishInvoiceScan$1, reason: invalid class name */
    /* JADX INFO: compiled from: InvoiceDetailViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailViewModel", f = "InvoiceDetailViewModel.kt", i = {0, 0}, l = {221}, m = "finishInvoiceScan", n = {"invoiceScan", "saveAsDraft"}, nl = {223}, s = {"L$0", "Z$0"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InvoiceDetailViewModel.this.finishInvoiceScan(false, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailViewModel$onActivated$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: InvoiceDetailViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailViewModel", f = "InvoiceDetailViewModel.kt", i = {0, 0, 0, 1, 1, 1, 1, 1}, l = {153, 159}, m = "onActivated$suspendImpl", n = {"$this", "perfTrace", "extractId", "$this", "perfTrace", "extractId", "it", "$i$a$-let-InvoiceDetailViewModel$onActivated$2"}, nl = {155, 160}, s = {"L$0", "L$1", "J$0", "L$0", "L$1", "J$0", "J$1", "I$0"}, v = 2)
    static final class C08731 extends ContinuationImpl {
        int I$0;
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C08731(Continuation<? super C08731> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InvoiceDetailViewModel.onActivated$suspendImpl(InvoiceDetailViewModel.this, (Continuation<? super Unit>) this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailViewModel$onDeleteInvoiceScan$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: InvoiceDetailViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailViewModel", f = "InvoiceDetailViewModel.kt", i = {}, l = {443}, m = "onDeleteInvoiceScan", n = {}, nl = {445}, s = {}, v = 2)
    static final class C08741 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C08741(Continuation<? super C08741> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InvoiceDetailViewModel.this.onDeleteInvoiceScan(this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailViewModel$onNextPressed$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: InvoiceDetailViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailViewModel", f = "InvoiceDetailViewModel.kt", i = {0, 0}, l = {192}, m = "onNextPressed", n = {"onSaving", "isValid"}, nl = {196}, s = {"L$0", "Z$0"}, v = 2)
    static final class C08751 extends ContinuationImpl {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C08751(Continuation<? super C08751> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InvoiceDetailViewModel.this.onNextPressed(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailViewModel$onRepairOrderDetailsChanged$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: InvoiceDetailViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailViewModel", f = "InvoiceDetailViewModel.kt", i = {0, 0, 0}, l = {323}, m = "onRepairOrderDetailsChanged", n = {"newValue", "it", "$i$a$-let-InvoiceDetailViewModel$onRepairOrderDetailsChanged$2"}, nl = {324}, s = {"L$0", "J$0", "I$0"}, v = 2)
    static final class C08761 extends ContinuationImpl {
        int I$0;
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C08761(Continuation<? super C08761> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InvoiceDetailViewModel.this.onRepairOrderDetailsChanged(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailViewModel$updateInvoiceScan$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: InvoiceDetailViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailViewModel", f = "InvoiceDetailViewModel.kt", i = {0, 0}, l = {244}, m = "updateInvoiceScan", n = {NotificationCompat.CATEGORY_STATUS, "invoiceScan"}, nl = {246}, s = {"L$0", "L$1"}, v = 2)
    static final class C08771 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C08771(Continuation<? super C08771> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InvoiceDetailViewModel.this.updateInvoiceScan(null, this);
        }
    }

    @Override // com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase
    protected Object onActivated(Continuation<? super Unit> continuation) {
        return onActivated$suspendImpl(this, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public InvoiceDetailViewModel(final InvoiceDetailModel initialState) {
        Scope rootScope;
        PDFViewModel pDFViewModel;
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        this.scopeId = Uuid.INSTANCE.random() + "_" + initialState.getInvoiceExtractId();
        this.scope = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                InvoiceDetailViewModel invoiceDetailViewModel = this.f$0;
                return invoiceDetailViewModel.getKoin().getOrCreateScope(invoiceDetailViewModel.scopeId, QualifierKt.named(InvoicingScopes.INSTANCE.getInvoiceDetail()), invoiceDetailViewModel);
            }
        });
        this.saveErrorPromptTitle = "Unable to process";
        this.saveChangesPromptTitle = "Save Changes?";
        this.saveChangesPromptMessage = "Do you want to save changes before going back to the list of invoices?";
        final InvoiceDetailViewModel invoiceDetailViewModel = this;
        LazyThreadSafetyMode lazyThreadSafetyModeDefaultLazyMode = KoinPlatformTools.INSTANCE.defaultLazyMode();
        final Qualifier qualifier = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        final Object[] objArr3 = 0 == true ? 1 : 0;
        this.fileSystemCache = LazyKt.lazy(lazyThreadSafetyModeDefaultLazyMode, (Function0) new Function0<ISecureFileSystemCache>() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailViewModel$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r3v2, types: [com.cccis.cccone.xrfmobile.core.io.ISecureFileSystemCache, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final ISecureFileSystemCache invoke() {
                Scope rootScope2;
                KoinComponent koinComponent = invoiceDetailViewModel;
                Qualifier qualifier2 = qualifier;
                Function0<? extends ParametersHolder> function0 = objArr3;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope2 = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope2 = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope2.get(Reflection.getOrCreateKotlinClass(ISecureFileSystemCache.class), qualifier2, function0);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyModeDefaultLazyMode2 = KoinPlatformTools.INSTANCE.defaultLazyMode();
        final Object[] objArr4 = 0 == true ? 1 : 0;
        final Object[] objArr5 = 0 == true ? 1 : 0;
        this.partsService = LazyKt.lazy(lazyThreadSafetyModeDefaultLazyMode2, (Function0) new Function0<IPartsService>() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailViewModel$special$$inlined$inject$default$2
            /* JADX WARN: Type inference failed for: r3v2, types: [com.cccis.cccone.rfmobilex.parts.invoicing.service.IPartsService, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final IPartsService invoke() {
                Scope rootScope2;
                KoinComponent koinComponent = invoiceDetailViewModel;
                Qualifier qualifier2 = objArr4;
                Function0<? extends ParametersHolder> function0 = objArr5;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope2 = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope2 = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope2.get(Reflection.getOrCreateKotlinClass(IPartsService.class), qualifier2, function0);
            }
        });
        MutableStateFlow<InvoiceDetailModel> MutableStateFlow = StateFlowKt.MutableStateFlow(initialState);
        this._model = MutableStateFlow;
        StateFlow<InvoiceDetailModel> stateFlowAsStateFlow = FlowKt.asStateFlow(MutableStateFlow);
        this.model = stateFlowAsStateFlow;
        MutableStateFlow<InvoiceDetailModel> MutableStateFlow2 = StateFlowKt.MutableStateFlow(initialState);
        this._lastSavedModel = MutableStateFlow2;
        this.lastSavedModel = FlowKt.asStateFlow(MutableStateFlow2);
        Function0<? extends ParametersHolder> function0 = new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailViewModel$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ParametersHolderKt.parametersOf(initialState.getInvoiceItems());
            }
        };
        if (invoiceDetailViewModel instanceof KoinScopeComponent) {
            rootScope = invoiceDetailViewModel.getScope();
        } else {
            rootScope = invoiceDetailViewModel.getKoin().getScopeRegistry().getRootScope();
        }
        this.invoiceItems = (InvoiceItemsViewModel) rootScope.get(Reflection.getOrCreateKotlinClass(InvoiceItemsViewModel.class), null, function0);
        this.deleteInvoiceTitle = "Delete scan?";
        this.deleteInvoiceMessage = "Are you sure you want to delete this invoice scan?  You cannot undo this action.";
        LazyThreadSafetyMode lazyThreadSafetyModeDefaultLazyMode3 = KoinPlatformTools.INSTANCE.defaultLazyMode();
        final Object[] objArr6 = objArr2 == true ? 1 : 0;
        final Object[] objArr7 = objArr == true ? 1 : 0;
        this.vendorSearchViewModel = LazyKt.lazy(lazyThreadSafetyModeDefaultLazyMode3, (Function0) new Function0<VendorSearchViewModel>() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailViewModel$special$$inlined$inject$default$3
            /* JADX WARN: Type inference failed for: r3v2, types: [com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.vendorSearch.VendorSearchViewModel, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final VendorSearchViewModel invoke() {
                Scope rootScope2;
                KoinComponent koinComponent = invoiceDetailViewModel;
                Qualifier qualifier2 = objArr6;
                Function0<? extends ParametersHolder> function1 = objArr7;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope2 = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope2 = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope2.get(Reflection.getOrCreateKotlinClass(VendorSearchViewModel.class), qualifier2, function1);
            }
        });
        FormFieldPropertyViewModel<RepairOrderDetails> formFieldPropertyViewModel = new FormFieldPropertyViewModel<>(stateFlowAsStateFlow.getValue().getRoDetails(), null, 2, null);
        this.roNumberField = formFieldPropertyViewModel;
        FormFieldPropertyViewModel<VendorModel> formFieldPropertyViewModel2 = new FormFieldPropertyViewModel<>(stateFlowAsStateFlow.getValue().getVendor(), null, 2, null);
        this.vendor = formFieldPropertyViewModel2;
        FormFieldPropertyViewModel<String> formFieldPropertyViewModel3 = new FormFieldPropertyViewModel<>(stateFlowAsStateFlow.getValue().getInvoiceNumber(), null, 2, null);
        this.invoiceNumber = formFieldPropertyViewModel3;
        FormFieldPropertyViewModel<LocalDateTime> formFieldPropertyViewModel4 = new FormFieldPropertyViewModel<>(stateFlowAsStateFlow.getValue().getInvoiceDate(), null, 2, null);
        this.invoiceDate = formFieldPropertyViewModel4;
        DropDownFormFieldPropertyViewModel<InvoicePaymentType> dropDownFormFieldPropertyViewModel = new DropDownFormFieldPropertyViewModel<>(stateFlowAsStateFlow.getValue().getPaymentType(), null, 2, null);
        this.paymentType = dropDownFormFieldPropertyViewModel;
        FormFieldPropertyViewModel<String> formFieldPropertyViewModel5 = new FormFieldPropertyViewModel<>(stateFlowAsStateFlow.getValue().getCheckNumber(), null, 2, null);
        this.checkNumber = formFieldPropertyViewModel5;
        FormFieldPropertyViewModel<CurrencyModel> formFieldPropertyViewModel6 = new FormFieldPropertyViewModel<>(stateFlowAsStateFlow.getValue().getTaxAmount(), null, 2, null);
        this.tax = formFieldPropertyViewModel6;
        FormFieldPropertyViewModel<CurrencyModel> formFieldPropertyViewModel7 = new FormFieldPropertyViewModel<>(stateFlowAsStateFlow.getValue().getFreightAmount(), null, 2, null);
        this.freight = formFieldPropertyViewModel7;
        FormFieldPropertyViewModel<CurrencyModel> formFieldPropertyViewModel8 = new FormFieldPropertyViewModel<>(stateFlowAsStateFlow.getValue().getInvoiceTotal(), null, 2, null);
        this.invoiceTotal = formFieldPropertyViewModel8;
        this.roDetails = new InvoiceDetailRepairOrderDetailViewModel(stateFlowAsStateFlow.getValue().getRoDetails().getValue());
        if (stateFlowAsStateFlow.getValue().getPdfAttachment() != null) {
            PDFModel pdfAttachment = stateFlowAsStateFlow.getValue().getPdfAttachment();
            Intrinsics.checkNotNull(pdfAttachment);
            pDFViewModel = new PDFViewModel(pdfAttachment, getFileSystemCache());
        } else {
            pDFViewModel = null;
        }
        this.pdfViewModel = pDFViewModel;
        this.fields = CollectionsKt.listOf((Object[]) new IFormFieldValidatable[]{formFieldPropertyViewModel, formFieldPropertyViewModel2, formFieldPropertyViewModel3, formFieldPropertyViewModel4, dropDownFormFieldPropertyViewModel, formFieldPropertyViewModel5, formFieldPropertyViewModel6, formFieldPropertyViewModel7, formFieldPropertyViewModel8});
        final Scope scope = getScope();
        final List listEmptyList = CollectionsKt.emptyList();
        final Qualifier qualifier2 = null;
        final boolean z = true;
        final boolean z2 = false;
        KoinPlatformTools.INSTANCE.m13961synchronized(scope, new Function0<Unit>() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailViewModel$special$$inlined$declare$default$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                String value;
                String value2;
                InstanceRegistry instanceRegistry = scope.get_koin().getInstanceRegistry();
                final Object obj = this;
                Qualifier scopeQualifier = scope.getScopeQualifier();
                String id = scope.getId();
                Qualifier qualifier3 = qualifier2;
                List list = listEmptyList;
                boolean z3 = z;
                boolean z4 = z2;
                final KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(InvoiceDetailViewModel.class);
                StringBuilder sb = new StringBuilder();
                sb.append(KClassExtKt.getFullName(orCreateKotlinClass));
                sb.append(AbstractJsonLexerKt.COLON);
                if (qualifier3 == null || (value = qualifier3.getValue()) == null) {
                    value = "";
                }
                sb.append(value);
                sb.append(AbstractJsonLexerKt.COLON);
                sb.append(scopeQualifier);
                String string = sb.toString();
                InstanceFactory<?> instanceFactory = instanceRegistry.getInstances().get(string);
                ScopedInstanceFactory scopedInstanceFactory = instanceFactory instanceof ScopedInstanceFactory ? (ScopedInstanceFactory) instanceFactory : null;
                if (scopedInstanceFactory != null) {
                    scopedInstanceFactory.saveValue(id, obj);
                    return;
                }
                BeanDefinition beanDefinition = new BeanDefinition(scopeQualifier, Reflection.getOrCreateKotlinClass(InvoiceDetailViewModel.class), qualifier3, !z4 ? new Function2<Scope, ParametersHolder, InvoiceDetailViewModel>() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailViewModel$special$$inlined$declare$default$1.1
                    @Override // kotlin.jvm.functions.Function2
                    public final InvoiceDetailViewModel invoke(Scope scope2, ParametersHolder it) {
                        Intrinsics.checkNotNullParameter(scope2, "<this>");
                        Intrinsics.checkNotNullParameter(it, "it");
                        throw new IllegalStateException(("Declared definition of type '" + orCreateKotlinClass + "' shouldn't be executed").toString());
                    }
                } : new Function2<Scope, ParametersHolder, InvoiceDetailViewModel>() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailViewModel$special$$inlined$declare$default$1.2
                    /* JADX WARN: Type inference failed for: r1v1, types: [com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailViewModel, java.lang.Object] */
                    @Override // kotlin.jvm.functions.Function2
                    public final InvoiceDetailViewModel invoke(Scope scope2, ParametersHolder it) {
                        Intrinsics.checkNotNullParameter(scope2, "<this>");
                        Intrinsics.checkNotNullParameter(it, "it");
                        return obj;
                    }
                }, Kind.Scoped, list, null, 64, null);
                ScopedInstanceFactory scopedInstanceFactory2 = new ScopedInstanceFactory(beanDefinition, z4);
                boolean zAreEqual = Intrinsics.areEqual((Object) scopedInstanceFactory2.getBeanDefinition().getAllowOverride(), (Object) true);
                ScopedInstanceFactory scopedInstanceFactory3 = scopedInstanceFactory2;
                InstanceRegistry.saveMapping$default(instanceRegistry, z3 || zAreEqual, string, scopedInstanceFactory3, false, 8, null);
                Iterator<T> it = beanDefinition.getSecondaryTypes().iterator();
                while (it.hasNext()) {
                    KClass kClass = (KClass) it.next();
                    Qualifier qualifier4 = beanDefinition.getQualifier();
                    Qualifier scopeQualifier2 = beanDefinition.getScopeQualifier();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(KClassExtKt.getFullName(kClass));
                    sb2.append(AbstractJsonLexerKt.COLON);
                    if (qualifier4 == null || (value2 = qualifier4.getValue()) == null) {
                        value2 = "";
                    }
                    sb2.append(value2);
                    sb2.append(AbstractJsonLexerKt.COLON);
                    sb2.append(scopeQualifier2);
                    InstanceRegistry.saveMapping$default(instanceRegistry, z3 || zAreEqual, sb2.toString(), scopedInstanceFactory3, false, 8, null);
                }
                scopedInstanceFactory2.saveValue(id, obj);
            }
        });
        ITracer.traceDebug$default(TracerKt.getTracerX(), "Invoice Detail has been loaded.  InvoiceExtractId: " + stateFlowAsStateFlow.getValue().getInvoiceExtractId(), null, 2, null);
        this.invoiceFinalizedTraces = new LinkedHashMap();
    }

    public final String getScopeId() {
        return this.scopeId;
    }

    @Override // org.koin.core.component.KoinScopeComponent
    public Scope getScope() {
        return (Scope) this.scope.getValue();
    }

    public final String getSaveErrorPromptTitle() {
        return this.saveErrorPromptTitle;
    }

    public final String getSaveChangesPromptTitle() {
        return this.saveChangesPromptTitle;
    }

    public final String getSaveChangesPromptMessage() {
        return this.saveChangesPromptMessage;
    }

    private final ISecureFileSystemCache getFileSystemCache() {
        return (ISecureFileSystemCache) this.fileSystemCache.getValue();
    }

    private final IPartsService getPartsService() {
        return (IPartsService) this.partsService.getValue();
    }

    public final boolean isDirty() {
        return !Intrinsics.areEqual(this.lastSavedModel.getValue().toJson(), this.model.getValue().toJson());
    }

    public final StateFlow<InvoiceDetailModel> getModel() {
        return this.model;
    }

    public final StateFlow<InvoiceDetailModel> getLastSavedModel() {
        return this.lastSavedModel;
    }

    public final InvoiceItemsViewModel getInvoiceItems() {
        return this.invoiceItems;
    }

    public final String getDeleteInvoiceTitle() {
        return this.deleteInvoiceTitle;
    }

    public final String getDeleteInvoiceMessage() {
        return this.deleteInvoiceMessage;
    }

    public final boolean isElectronicInvoice() {
        VendorModel value = this.model.getValue().getVendor().getValue();
        return value != null && value.isElectronicVendor();
    }

    public final VendorSearchViewModel getVendorSearchViewModel() {
        return (VendorSearchViewModel) this.vendorSearchViewModel.getValue();
    }

    public final FormFieldPropertyViewModel<RepairOrderDetails> getRoNumberField() {
        return this.roNumberField;
    }

    public final FormFieldPropertyViewModel<VendorModel> getVendor() {
        return this.vendor;
    }

    public final FormFieldPropertyViewModel<String> getInvoiceNumber() {
        return this.invoiceNumber;
    }

    public final FormFieldPropertyViewModel<LocalDateTime> getInvoiceDate() {
        return this.invoiceDate;
    }

    public final DropDownFormFieldPropertyViewModel<InvoicePaymentType> getPaymentType() {
        return this.paymentType;
    }

    public final FormFieldPropertyViewModel<String> getCheckNumber() {
        return this.checkNumber;
    }

    public final FormFieldPropertyViewModel<CurrencyModel> getTax() {
        return this.tax;
    }

    public final FormFieldPropertyViewModel<CurrencyModel> getFreight() {
        return this.freight;
    }

    public final FormFieldPropertyViewModel<CurrencyModel> getInvoiceTotal() {
        return this.invoiceTotal;
    }

    public final InvoiceDetailRepairOrderDetailViewModel getRoDetails() {
        return this.roDetails;
    }

    public final PDFViewModel getPdfViewModel() {
        return this.pdfViewModel;
    }

    public final Map<Long, SharedPerfTrace> getInvoiceFinalizedTraces() {
        return this.invoiceFinalizedTraces;
    }

    public final void setInvoiceFinalizedTraces(Map<Long, SharedPerfTrace> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.invoiceFinalizedTraces = map;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00cb, code lost:
    
        if (r2.searchRepairOrderVendors(r6, r0) == r1) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static /* synthetic */ java.lang.Object onActivated$suspendImpl(com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailViewModel r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) throws com.cccis.cccone.xrfmobile.core.exceptions.CCCException {
        /*
            Method dump skipped, instruction units count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailViewModel.onActivated$suspendImpl(com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailViewModel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void addNewPart$parts(InvoiceItemModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.invoiceItems.addNewPart$parts(item);
        updateInvoiceItem$parts(item);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object onNextPressed$default(InvoiceDetailViewModel invoiceDetailViewModel, Function0 function0, Continuation continuation, int i, Object obj) throws Exception {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onNextPressed");
        }
        if ((i & 1) != 0) {
            function0 = null;
        }
        return invoiceDetailViewModel.onNextPressed(function0, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object onNextPressed(Function0<Unit> function0, Continuation<? super Boolean> continuation) throws Exception {
        C08751 c08751;
        boolean zValidate;
        boolean z;
        if (continuation instanceof C08751) {
            c08751 = (C08751) continuation;
            if ((c08751.label & Integer.MIN_VALUE) != 0) {
                c08751.label -= Integer.MIN_VALUE;
            } else {
                c08751 = new C08751(continuation);
            }
        } else {
            c08751 = new C08751(continuation);
        }
        Object obj = c08751.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c08751.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                zValidate = validate();
                if (zValidate) {
                    getAnalyticsService().trackEvent(isDirty() ? InvoiceAnalyticsEvents.INSTANCE.getInvoiceDetailNextEdited() : InvoiceAnalyticsEvents.INSTANCE.getInvoiceDetailNextNotEdited());
                    if (isDirty()) {
                        if (function0 != null) {
                            function0.invoke();
                        }
                        InvoiceScanStatus invoiceScanStatus = InvoiceScanStatus.ReadyForReview;
                        c08751.L$0 = SpillingKt.nullOutSpilledVariable(function0);
                        c08751.Z$0 = zValidate;
                        c08751.label = 1;
                        if (updateInvoiceScan(invoiceScanStatus, c08751) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        z = zValidate;
                    }
                }
                return Boxing.boxBoolean(zValidate);
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z = c08751.Z$0;
            ResultKt.throwOnFailure(obj);
            zValidate = z;
            return Boxing.boxBoolean(zValidate);
        } catch (Exception e) {
            throw new CCCException("An error occurred attempting to save invoice scan from Invoice Detail Next button.  InvoiceExtractId: " + this.model.getValue().getInvoiceExtractId() + ".", e);
        }
    }

    private final boolean validate() {
        Iterator<T> it = this.fields.iterator();
        boolean z = true;
        while (it.hasNext()) {
            if (!IFormFieldValidatable.validate$default((IFormFieldValidatable) it.next(), false, 1, null)) {
                z = false;
            }
        }
        return z;
    }

    public static /* synthetic */ Object finishInvoiceScan$default(InvoiceDetailViewModel invoiceDetailViewModel, boolean z, Continuation continuation, int i, Object obj) throws Exception {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: finishInvoiceScan");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        return invoiceDetailViewModel.finishInvoiceScan(z, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object finishInvoiceScan(boolean z, Continuation<? super FinalizeInvoiceScanResponse> continuation) throws Exception {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objFinalizeInvoiceScan = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objFinalizeInvoiceScan);
                ITracer.traceDebug$default(TracerKt.getTracerX(), "Finishing invoice scan...", null, 2, null);
                InvoiceScan invoiceScanBuildInvoiceScan = buildInvoiceScan(InvoiceScanStatus.ReviewComplete);
                IPartsService partsService = getPartsService();
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(invoiceScanBuildInvoiceScan);
                anonymousClass1.Z$0 = z;
                anonymousClass1.label = 1;
                objFinalizeInvoiceScan = partsService.finalizeInvoiceScan(invoiceScanBuildInvoiceScan, z, anonymousClass1);
                if (objFinalizeInvoiceScan == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                boolean z2 = anonymousClass1.Z$0;
                ResultKt.throwOnFailure(objFinalizeInvoiceScan);
            }
            FinalizeInvoiceScanResponse finalizeInvoiceScanResponse = (FinalizeInvoiceScanResponse) objFinalizeInvoiceScan;
            onFinalizedInvoiceScanSuccess(finalizeInvoiceScanResponse);
            return finalizeInvoiceScanResponse;
        } catch (CancellationException unused) {
            return null;
        } catch (Exception e) {
            if (ExceptionUtilKt.isCancellationError(e)) {
                return null;
            }
            throw e;
        }
    }

    private final void onFinalizedInvoiceScanSuccess(FinalizeInvoiceScanResponse response) {
        this._lastSavedModel.setValue(this.model.getValue());
        getEventBus().publish(new InvoiceScanFinalizedEvent(response.getInvoiceExtractID()));
    }

    public static /* synthetic */ Object updateInvoiceScan$default(InvoiceDetailViewModel invoiceDetailViewModel, InvoiceScanStatus invoiceScanStatus, Continuation continuation, int i, Object obj) throws Exception {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateInvoiceScan");
        }
        if ((i & 1) != 0) {
            invoiceScanStatus = null;
        }
        return invoiceDetailViewModel.updateInvoiceScan(invoiceScanStatus, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object updateInvoiceScan(InvoiceScanStatus invoiceScanStatus, Continuation<? super Unit> continuation) throws Exception {
        C08771 c08771;
        InvoiceScan invoiceScan;
        if (continuation instanceof C08771) {
            c08771 = (C08771) continuation;
            if ((c08771.label & Integer.MIN_VALUE) != 0) {
                c08771.label -= Integer.MIN_VALUE;
            } else {
                c08771 = new C08771(continuation);
            }
        } else {
            c08771 = new C08771(continuation);
        }
        Object obj = c08771.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c08771.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                InvoiceScan invoiceScanBuildInvoiceScan = buildInvoiceScan(invoiceScanStatus);
                IPartsService partsService = getPartsService();
                c08771.L$0 = SpillingKt.nullOutSpilledVariable(invoiceScanStatus);
                c08771.L$1 = invoiceScanBuildInvoiceScan;
                c08771.label = 1;
                Object objUpdateInvoiceScan = partsService.updateInvoiceScan(invoiceScanBuildInvoiceScan, c08771);
                if (objUpdateInvoiceScan == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objUpdateInvoiceScan;
                invoiceScan = invoiceScanBuildInvoiceScan;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                invoiceScan = (InvoiceScan) c08771.L$1;
                ResultKt.throwOnFailure(obj);
            }
            onSaveInvoiceScanSuccess(invoiceScan.getInvoiceExtractID(), (UpsertInvoiceScanResponse) obj);
        } catch (CancellationException unused) {
        } catch (Exception e) {
            if (ExceptionUtilKt.isCancellationError(e)) {
                return Unit.INSTANCE;
            }
            throw e;
        }
        return Unit.INSTANCE;
    }

    static /* synthetic */ InvoiceScan buildInvoiceScan$default(InvoiceDetailViewModel invoiceDetailViewModel, InvoiceScanStatus invoiceScanStatus, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: buildInvoiceScan");
        }
        if ((i & 1) != 0) {
            invoiceScanStatus = null;
        }
        return invoiceDetailViewModel.buildInvoiceScan(invoiceScanStatus);
    }

    private final InvoiceScan buildInvoiceScan(InvoiceScanStatus status) {
        Vendor vendor;
        RepairOrderDetails value = this.roNumberField.getModel().getValue().getValue();
        InvoiceScan invoiceScan = this.model.getValue().getInvoiceScan();
        InvoiceScanStatus status2 = status == null ? this.model.getValue().getInvoiceScan().getStatus() : status;
        String roNumber = value != null ? value.getRoNumber() : null;
        Long lValueOf = value != null ? Long.valueOf(value.getRoId()) : null;
        VendorModel value2 = this.vendor.getModel().getValue().getValue();
        Vendor vendor2 = value2 != null ? value2.getVendor() : null;
        VendorModel value3 = this.vendor.getModel().getValue().getValue();
        double discountPercent = (value3 == null || (vendor = value3.getVendor()) == null) ? 0.0d : vendor.getDiscountPercent();
        String value4 = this.invoiceNumber.getModel().getValue().getValue();
        LocalDateTime value5 = this.invoiceDate.getModel().getValue().getValue();
        PickerItem<InvoicePaymentType> selectedItem = this.paymentType.getModel().getValue().getSelectedItem();
        InvoicePaymentType value6 = selectedItem != null ? selectedItem.getValue() : null;
        String value7 = this.checkNumber.getModel().getValue().getValue();
        CurrencyModel value8 = this.tax.getModel().getValue().getValue();
        Double amount = value8 != null ? value8.getAmount() : null;
        CurrencyModel value9 = this.freight.getModel().getValue().getValue();
        Double amount2 = value9 != null ? value9.getAmount() : null;
        CurrencyModel value10 = this.invoiceTotal.getModel().getValue().getValue();
        Double amount3 = value10 != null ? value10.getAmount() : null;
        List<InvoiceItemViewModel> value11 = this.invoiceItems.getItems().getValue();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(value11, 10));
        Iterator<T> it = value11.iterator();
        while (it.hasNext()) {
            arrayList.add(((InvoiceItemViewModel) it.next()).getModel().getValue().toInvoiceScanItem$parts());
        }
        return InvoiceScan.copy$default(invoiceScan, null, 0L, null, 0, null, roNumber, lValueOf, null, null, arrayList, vendor2, status2, null, value6, value7, Double.valueOf(discountPercent), value4, amount3, amount2, amount, null, null, null, null, null, value5, null, null, null, null, 1039143327, null);
    }

    private final void onSaveInvoiceScanSuccess(long invoiceExtractId, UpsertInvoiceScanResponse response) {
        ArrayList arrayListEmptyList;
        List<InvoiceScanItem> listEmptyList;
        ArrayList arrayListEmptyList2;
        Double taxAmount;
        Double freightAmount;
        Double totalAmount;
        List<InvoiceScanItem> items;
        RepairOrderPartInfo repairOrderPartInfo;
        Object next;
        getEventBus().publish(new InvoiceScanUpdatedEvent(invoiceExtractId));
        MutableStateFlow<InvoiceDetailModel> mutableStateFlow = this._model;
        InvoiceDetailModel value = this.model.getValue();
        InvoiceScan invoiceScan = response.getInvoiceScan();
        if (invoiceScan == null) {
            invoiceScan = this.model.getValue().getInvoiceScan();
        }
        InvoiceScan invoiceScan2 = invoiceScan;
        InvoiceItemsModel invoiceItems = this.model.getValue().getInvoiceItems();
        InvoiceScan invoiceScan3 = response.getInvoiceScan();
        if (invoiceScan3 == null || (items = invoiceScan3.getItems()) == null) {
            arrayListEmptyList = CollectionsKt.emptyList();
        } else {
            List<InvoiceScanItem> list = items;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (InvoiceScanItem invoiceScanItem : list) {
                InvoiceItemModelFactory.Companion companion = InvoiceItemModelFactory.INSTANCE;
                List<RepairOrderPartInfo> repairOrderParts = response.getRepairOrderParts();
                if (repairOrderParts != null) {
                    Iterator<T> it = repairOrderParts.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        long repairOrderItemID = ((RepairOrderPartInfo) next).getRepairOrderItemID();
                        Long repairOrderItemID2 = invoiceScanItem.getRepairOrderItemID();
                        if (repairOrderItemID2 != null && repairOrderItemID == repairOrderItemID2.longValue()) {
                            break;
                        }
                    }
                    repairOrderPartInfo = (RepairOrderPartInfo) next;
                } else {
                    repairOrderPartInfo = null;
                }
                arrayList.add(companion.fromInvoiceScanItem$parts(invoiceScanItem, repairOrderPartInfo));
            }
            arrayListEmptyList = arrayList;
        }
        InvoiceItemsViewModel.Companion companion2 = InvoiceItemsViewModel.Companion;
        InvoiceScan invoiceScan4 = response.getInvoiceScan();
        if (invoiceScan4 == null || (listEmptyList = invoiceScan4.getItems()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List<InvoiceScanItem> list2 = listEmptyList;
        InvoiceScan invoiceScan5 = response.getInvoiceScan();
        double dDoubleValue = 0.0d;
        double dDoubleValue2 = (invoiceScan5 == null || (totalAmount = invoiceScan5.getTotalAmount()) == null) ? 0.0d : totalAmount.doubleValue();
        InvoiceScan invoiceScan6 = response.getInvoiceScan();
        double dDoubleValue3 = (invoiceScan6 == null || (freightAmount = invoiceScan6.getFreightAmount()) == null) ? 0.0d : freightAmount.doubleValue();
        InvoiceScan invoiceScan7 = response.getInvoiceScan();
        if (invoiceScan7 != null && (taxAmount = invoiceScan7.getTaxAmount()) != null) {
            dDoubleValue = taxAmount.doubleValue();
        }
        InvoiceItemsTotalModel invoiceItemsTotalModelCalculateTotals = companion2.calculateTotals(list2, dDoubleValue2, dDoubleValue3, dDoubleValue);
        List<RepairOrderPartInfo> repairOrderParts2 = response.getRepairOrderParts();
        if (repairOrderParts2 == null) {
            arrayListEmptyList2 = CollectionsKt.emptyList();
        } else {
            List<RepairOrderPartInfo> list3 = repairOrderParts2;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            for (RepairOrderPartInfo repairOrderPartInfo2 : list3) {
                RepairOrderPartItemModel.Companion companion3 = RepairOrderPartItemModel.INSTANCE;
                InvoiceScan invoiceScan8 = response.getInvoiceScan();
                arrayList2.add(companion3.fromRepairOrderPart(repairOrderPartInfo2, invoiceScan8 != null ? invoiceScan8.getVendor() : null));
            }
            arrayListEmptyList2 = arrayList2;
        }
        mutableStateFlow.setValue(InvoiceDetailModel.copy$default(value, invoiceScan2, null, null, 0L, null, null, null, null, null, null, null, null, null, null, InvoiceItemsModel.copy$default(invoiceItems, arrayListEmptyList, arrayListEmptyList2, null, false, invoiceItemsTotalModelCalculateTotals, null, null, 108, null), null, null, 114686, null));
        this.invoiceItems.updateModel$parts(this.model.getValue().getInvoiceItems());
        this._lastSavedModel.setValue(this.model.getValue());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public final Object onRepairOrderDetailsChanged(RepairOrderDetails repairOrderDetails, Continuation<? super Unit> continuation) throws Exception {
        C08761 c08761;
        String roNumber;
        if (continuation instanceof C08761) {
            c08761 = (C08761) continuation;
            if ((c08761.label & Integer.MIN_VALUE) != 0) {
                c08761.label -= Integer.MIN_VALUE;
            } else {
                c08761 = new C08761(continuation);
            }
        } else {
            c08761 = new C08761(continuation);
        }
        Object obj = c08761.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c08761.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                RepairOrderDetails value = this.roNumberField.getModel().getValue().getValue();
                if (Intrinsics.areEqual(value != null ? Boxing.boxLong(value.getRoId()) : null, repairOrderDetails != null ? Boxing.boxLong(repairOrderDetails.getRoId()) : null)) {
                    return Unit.INSTANCE;
                }
                FormFieldPropertyViewModel<RepairOrderDetails> formFieldPropertyViewModel = this.roNumberField;
                if (repairOrderDetails == null || (roNumber = repairOrderDetails.getRoNumber()) == null) {
                    roNumber = "";
                }
                formFieldPropertyViewModel.onValueChanged(repairOrderDetails, roNumber);
                this.roDetails.onValueChanged(repairOrderDetails);
                this._model.setValue(InvoiceDetailModel.copy$default(this.model.getValue(), null, null, null, 0L, null, this.roNumberField.getModel().getValue(), null, null, null, null, null, null, null, null, null, null, null, 131039, null));
                RepairOrderDetails value2 = this.model.getValue().getRoDetails().getValue();
                if (value2 != null) {
                    long roId = value2.getRoId();
                    VendorSearchViewModel vendorSearchViewModel = getVendorSearchViewModel();
                    c08761.L$0 = SpillingKt.nullOutSpilledVariable(repairOrderDetails);
                    c08761.J$0 = roId;
                    c08761.I$0 = 0;
                    c08761.label = 1;
                    if (vendorSearchViewModel.searchRepairOrderVendors(roId, c08761) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i2 = c08761.I$0;
            long j = c08761.J$0;
            ResultKt.throwOnFailure(obj);
        } catch (CancellationException unused) {
        } catch (Exception e) {
            throw new CCCException("Failed to search vendors for current Repair Order", e);
        }
        return Unit.INSTANCE;
    }

    public final void onVendorChanged(VendorModel newValue) {
        String name;
        Object next;
        InvoicePaymentType defaultPaymentType;
        FormFieldPropertyViewModel<VendorModel> formFieldPropertyViewModel = this.vendor;
        if (newValue == null || (name = newValue.getName()) == null) {
            name = "";
        }
        formFieldPropertyViewModel.onValueChanged(newValue, name);
        if (this.model.getValue().getPaymentType().getSelectedItem() == null) {
            Iterator<T> it = this.model.getValue().getPaymentType().getItems().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                PickerItem pickerItem = (PickerItem) next;
                if (newValue != null && (defaultPaymentType = newValue.getDefaultPaymentType()) != null && ((InvoicePaymentType) pickerItem.getValue()).getRawValue().intValue() == defaultPaymentType.getRawValue().intValue()) {
                    break;
                }
            }
            this.paymentType.onValueChanged((PickerItem) next);
        }
        this._model.setValue(InvoiceDetailModel.copy$default(this.model.getValue(), null, null, null, 0L, null, null, this.vendor.getModel().getValue(), null, null, this.paymentType.getModel().getValue(), null, null, null, null, null, null, null, 130495, null));
    }

    public final void onInvoiceNumberChanged(String newValue) {
        this.invoiceNumber.onValueChanged(newValue, newValue == null ? "" : newValue);
        MutableStateFlow<InvoiceDetailModel> mutableStateFlow = this._model;
        mutableStateFlow.setValue(InvoiceDetailModel.copy$default(mutableStateFlow.getValue(), null, null, null, 0L, null, null, null, this.invoiceNumber.getModel().getValue(), null, null, null, null, null, null, null, null, null, 130943, null));
    }

    public final void onInvoiceDateChanged(LocalDateTime newValue) {
        String standardDateString$default;
        FormFieldPropertyViewModel<LocalDateTime> formFieldPropertyViewModel = this.invoiceDate;
        if (newValue == null || (standardDateString$default = LocalDateTime_ExtKt.toStandardDateString$default(newValue, false, 1, null)) == null) {
            standardDateString$default = "";
        }
        formFieldPropertyViewModel.onValueChanged(newValue, standardDateString$default);
        MutableStateFlow<InvoiceDetailModel> mutableStateFlow = this._model;
        mutableStateFlow.setValue(InvoiceDetailModel.copy$default(mutableStateFlow.getValue(), null, null, null, 0L, null, null, null, null, this.invoiceDate.getModel().getValue(), null, null, null, null, null, null, null, null, 130815, null));
    }

    public final void onPaymentTypeChanged(PickerItem<InvoicePaymentType> newValue) {
        this.paymentType.onValueChanged(newValue);
        this._model.setValue(InvoiceDetailModel.copy$default(this.model.getValue(), null, null, null, 0L, null, null, null, null, null, this.paymentType.getModel().getValue(), null, null, null, null, null, null, null, 130559, null));
    }

    public final void onCheckNumberChanged(String newValue) {
        this.checkNumber.onValueChanged(newValue, newValue == null ? "" : newValue);
        MutableStateFlow<InvoiceDetailModel> mutableStateFlow = this._model;
        mutableStateFlow.setValue(InvoiceDetailModel.copy$default(mutableStateFlow.getValue(), null, null, null, 0L, null, null, null, null, null, null, this.checkNumber.getModel().getValue(), null, null, null, null, null, null, 130047, null));
    }

    public final void onTaxAmountChanged(Double newValue) {
        CurrencyModel currencyModelFromDouble = CurrencyModel.INSTANCE.fromDouble(newValue);
        FormFieldPropertyViewModel<CurrencyModel> formFieldPropertyViewModel = this.tax;
        CurrencyModel value = formFieldPropertyViewModel.getModel().getValue().getValue();
        formFieldPropertyViewModel.onValueChanged(value != null ? CurrencyModel.copy$default(value, currencyModelFromDouble.getAmount(), currencyModelFromDouble.getDisplay(), null, null, 12, null) : null, currencyModelFromDouble.getDisplay());
        this._model.setValue(InvoiceDetailModel.copy$default(this.model.getValue(), null, null, null, 0L, null, null, null, null, null, null, null, this.tax.getModel().getValue(), null, null, null, null, null, 129023, null));
        try {
            this.invoiceItems.recalculateTotals$parts();
        } catch (Exception e) {
            TracerKt.getTracerX().traceError("Failed to recalculate totals", e);
        }
    }

    public final void onFreightAmountChanged(Double newValue) {
        CurrencyModel currencyModelFromDouble = CurrencyModel.INSTANCE.fromDouble(newValue);
        FormFieldPropertyViewModel<CurrencyModel> formFieldPropertyViewModel = this.freight;
        CurrencyModel value = formFieldPropertyViewModel.getModel().getValue().getValue();
        formFieldPropertyViewModel.onValueChanged(value != null ? CurrencyModel.copy$default(value, currencyModelFromDouble.getAmount(), currencyModelFromDouble.getDisplay(), null, null, 12, null) : null, currencyModelFromDouble.getDisplay());
        this._model.setValue(InvoiceDetailModel.copy$default(this.model.getValue(), null, null, null, 0L, null, null, null, null, null, null, null, null, this.freight.getModel().getValue(), null, null, null, null, 126975, null));
        this.invoiceItems.recalculateTotals$parts();
    }

    public final void onInvoiceTotalChanged(Double newValue) {
        CurrencyModel currencyModelFromDouble = CurrencyModel.INSTANCE.fromDouble(newValue);
        FormFieldPropertyViewModel<CurrencyModel> formFieldPropertyViewModel = this.invoiceTotal;
        CurrencyModel value = formFieldPropertyViewModel.getModel().getValue().getValue();
        formFieldPropertyViewModel.onValueChanged(value != null ? CurrencyModel.copy$default(value, currencyModelFromDouble.getAmount(), currencyModelFromDouble.getDisplay(), null, null, 12, null) : null, currencyModelFromDouble.getDisplay());
        this._model.setValue(InvoiceDetailModel.copy$default(this.model.getValue(), null, null, null, 0L, null, null, null, null, null, null, null, null, null, this.invoiceTotal.getModel().getValue(), null, null, null, 122879, null));
        this.invoiceItems.recalculateTotals$parts();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object onDeleteInvoiceScan(Continuation<? super Unit> continuation) throws Exception {
        C08741 c08741;
        if (continuation instanceof C08741) {
            c08741 = (C08741) continuation;
            if ((c08741.label & Integer.MIN_VALUE) != 0) {
                c08741.label -= Integer.MIN_VALUE;
            } else {
                c08741 = new C08741(continuation);
            }
        } else {
            c08741 = new C08741(continuation);
        }
        Object obj = c08741.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c08741.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            getAnalyticsService().trackEvent(InvoiceAnalyticsEvents.INSTANCE.getInvoiceDetailDelete());
            TracerKt.getTracerX().traceDebug("Deleting invoice scan with id: " + this.model.getValue().getInvoiceExtractId(), "InvoiceScanDetail");
            IPartsService partsService = getPartsService();
            long invoiceExtractId = this.model.getValue().getInvoiceExtractId();
            c08741.label = 1;
            if (partsService.archiveInvoiceScan(invoiceExtractId, c08741) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (this.model.getValue().isInvoiceScan()) {
            getEventBus().publish(new InvoiceScanDeletedEvent(this.model.getValue().getInvoiceExtractId()));
        } else {
            this._model.setValue(InvoiceDetailModel.copy$default(this.model.getValue(), null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, 98287, null));
        }
        return Unit.INSTANCE;
    }

    public final void updateInvoiceItem$parts(InvoiceItemModel item) {
        ArrayList arrayListPlus;
        Intrinsics.checkNotNullParameter(item, "item");
        List<InvoiceItemModel> items = this._model.getValue().getInvoiceItems().getItems();
        List<InvoiceItemModel> list = items;
        if ((list instanceof Collection) && list.isEmpty()) {
            arrayListPlus = CollectionsKt.plus((Collection<? extends InvoiceItemModel>) items, item);
        } else {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((InvoiceItemModel) it.next()).getId(), item.getId())) {
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    for (InvoiceItemModel invoiceItemModel : list) {
                        if (Intrinsics.areEqual(invoiceItemModel.getId(), item.getId())) {
                            invoiceItemModel = item;
                        }
                        arrayList.add(invoiceItemModel);
                    }
                    arrayListPlus = arrayList;
                }
            }
            arrayListPlus = CollectionsKt.plus((Collection<? extends InvoiceItemModel>) items, item);
        }
        MutableStateFlow<InvoiceDetailModel> mutableStateFlow = this._model;
        mutableStateFlow.setValue(InvoiceDetailModel.copy$default(mutableStateFlow.getValue(), null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, InvoiceItemsModel.copy$default(this._model.getValue().getInvoiceItems(), arrayListPlus, null, null, false, null, null, null, 126, null), null, null, 114687, null));
        this.invoiceItems.updateModel$parts(this.model.getValue().getInvoiceItems());
    }

    @Override // com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase, androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        PDFViewModel pDFViewModel = this.pdfViewModel;
        if (pDFViewModel != null) {
            pDFViewModel.clearCache();
        }
        if (!getScope().get_closed()) {
            getScope().close();
            ITracer.traceDebug$default(TracerKt.getTracerX(), "Invoice Detail scope has been closed.  InvoiceExtractId: " + this.model.getValue().getInvoiceExtractId(), null, 2, null);
        }
        ITracer.traceDebug$default(TracerKt.getTracerX(), "Invoice Detail has been unloaded.  InvoiceExtractId: " + this.model.getValue().getInvoiceExtractId(), null, 2, null);
    }
}
