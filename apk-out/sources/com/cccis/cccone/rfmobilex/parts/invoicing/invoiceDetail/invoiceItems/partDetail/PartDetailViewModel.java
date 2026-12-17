package com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.partDetail;

import com.cccis.cccone.domainObjects.rfcloud.account.Account;
import com.cccis.cccone.domainObjects.rfcloud.repairer.PartAccount;
import com.cccis.cccone.domainObjects.rfcloud.vendor.Vendor;
import com.cccis.cccone.rfmobilex.parts.analytics.InvoiceAnalyticsEvents;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceScanItem;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailViewModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemModelFactory;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemViewModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewModelKt;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.orphanItems.LinkableRepairOrderPartItemModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.orphanItems.LinkableRepairOrderPartsModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.repairOrderItems.RepairOrderPartItemModel;
import com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase;
import com.cccis.cccone.xrfmobile.common.services.ISharedReferenceDataService;
import com.cccis.cccone.xrfmobile.common.vendor.VendorModel;
import com.cccis.cccone.xrfmobile.core.exceptions.CCCException;
import com.cccis.cccone.xrfmobile.core.math.Double_ExtKt;
import com.cccis.cccone.xrfmobile.core.number.DecimalFormatter;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.CurrencyModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.DropDownFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.DropDownFormFieldPropertyViewModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldPropertyViewModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldValidationError;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.PickerItem;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.WarningFieldValidationError;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.ShortCompanionObject;
import kotlin.text.Regex;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: PartDetailViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010Q\u001a\u00020RJ\u0006\u0010S\u001a\u00020RJ\u000e\u0010T\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010UJ\u0010\u0010V\u001a\u00020R2\b\u0010W\u001a\u0004\u0018\u00010\u001aJ\u0010\u0010X\u001a\u00020R2\b\u0010W\u001a\u0004\u0018\u00010\u001aJ\u0016\u0010Y\u001a\u00020R2\u000e\u0010W\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010ZJ\u0016\u0010[\u001a\u00020R2\u000e\u0010W\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010ZJ\u0015\u0010\\\u001a\u00020R2\b\u0010W\u001a\u0004\u0018\u000101¢\u0006\u0002\u0010]J\u0015\u0010^\u001a\u00020R2\b\u0010W\u001a\u0004\u0018\u00010=¢\u0006\u0002\u0010_J\u0015\u0010`\u001a\u00020R2\b\u0010W\u001a\u0004\u0018\u00010=¢\u0006\u0002\u0010_J\u0015\u0010a\u001a\u00020R2\b\u0010W\u001a\u0004\u0018\u00010=¢\u0006\u0002\u0010_J\u0015\u0010b\u001a\u00020R2\b\u0010W\u001a\u0004\u0018\u00010=¢\u0006\u0002\u0010_J\u0015\u0010c\u001a\u00020R2\b\u0010W\u001a\u0004\u0018\u00010=¢\u0006\u0002\u0010_J\u000e\u0010d\u001a\u00020R2\u0006\u0010e\u001a\u00020fJ\u0006\u0010g\u001a\u00020RJ\u0006\u0010h\u001a\u00020RJ\b\u0010i\u001a\u00020RH\u0002J\b\u0010j\u001a\u00020\tH\u0002J\u0012\u0010k\u001a\u00020\t2\b\b\u0002\u0010l\u001a\u00020\tH\u0002J\u0012\u0010m\u001a\u00020R2\b\b\u0002\u0010n\u001a\u00020\tH\u0002J\t\u0010o\u001a\u00020\u0003HÆ\u0003J\u000b\u0010p\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010q\u001a\u00020\u0007HÆ\u0003J\t\u0010r\u001a\u00020\tHÆ\u0003J3\u0010s\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010t\u001a\u00020\t2\b\u0010u\u001a\u0004\u0018\u00010vHÖ\u0083\u0004J\n\u0010w\u001a\u00020xHÖ\u0081\u0004J\n\u0010y\u001a\u00020\u001aHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0012R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u001aX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u001aX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001cR\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001a0$¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0017\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001a0$¢\u0006\b\n\u0000\u001a\u0004\b(\u0010&R\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020+0*¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0017\u0010.\u001a\b\u0012\u0004\u0012\u00020\u001a0*¢\u0006\b\n\u0000\u001a\u0004\b/\u0010-R\u0017\u00100\u001a\b\u0012\u0004\u0012\u0002010$¢\u0006\b\n\u0000\u001a\u0004\b2\u0010&R\u0017\u00103\u001a\b\u0012\u0004\u0012\u0002040$¢\u0006\b\n\u0000\u001a\u0004\b5\u0010&R\u0017\u00106\u001a\b\u0012\u0004\u0012\u0002040$¢\u0006\b\n\u0000\u001a\u0004\b7\u0010&R\u0017\u00108\u001a\b\u0012\u0004\u0012\u0002040$¢\u0006\b\n\u0000\u001a\u0004\b9\u0010&R\u0017\u0010:\u001a\b\u0012\u0004\u0012\u0002040$¢\u0006\b\n\u0000\u001a\u0004\b;\u0010&R\u0017\u0010<\u001a\b\u0012\u0004\u0012\u00020=0$¢\u0006\b\n\u0000\u001a\u0004\b>\u0010&R\u0017\u0010?\u001a\b\u0012\u0004\u0012\u0002010$¢\u0006\b\n\u0000\u001a\u0004\b@\u0010&R\u0017\u0010A\u001a\b\u0012\u0004\u0012\u0002040$¢\u0006\b\n\u0000\u001a\u0004\bB\u0010&R\u0017\u0010C\u001a\b\u0012\u0004\u0012\u0002040$¢\u0006\b\n\u0000\u001a\u0004\bD\u0010&R\u0017\u0010E\u001a\b\u0012\u0004\u0012\u0002040$¢\u0006\b\n\u0000\u001a\u0004\bF\u0010&R\u0017\u0010G\u001a\b\u0012\u0004\u0012\u0002040$¢\u0006\b\n\u0000\u001a\u0004\bH\u0010&R\u0017\u0010I\u001a\b\u0012\u0004\u0012\u00020=0$¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010&R\u0016\u0010K\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010L0\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010M\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010L0\u0016¢\u0006\b\n\u0000\u001a\u0004\bN\u0010\u0018R\u000e\u0010O\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006z"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/partDetail/PartDetailViewModel;", "Lcom/cccis/cccone/xrfmobile/common/CCCSharedViewModelBase;", "initialValue", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/partDetail/PartDetailModel;", "invoiceItemViewModel", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/InvoiceItemViewModel;", "invoiceDetailViewModel", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/InvoiceDetailViewModel;", "isNewPart", "", "<init>", "(Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/partDetail/PartDetailModel;Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/InvoiceItemViewModel;Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/InvoiceDetailViewModel;Z)V", "getInitialValue", "()Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/partDetail/PartDetailModel;", "getInvoiceItemViewModel", "()Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/InvoiceItemViewModel;", "getInvoiceDetailViewModel", "()Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/InvoiceDetailViewModel;", "()Z", "_model", "Lkotlinx/coroutines/flow/MutableStateFlow;", "model", "Lkotlinx/coroutines/flow/StateFlow;", "getModel", "()Lkotlinx/coroutines/flow/StateFlow;", "navigationTitle", "", "getNavigationTitle", "()Ljava/lang/String;", "deletePartPromptTitle", "getDeletePartPromptTitle", "deletePartPromptMessage", "getDeletePartPromptMessage", "partNumberRegEx", "Lkotlin/text/Regex;", "partNumber", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldPropertyViewModel;", "getPartNumber", "()Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldPropertyViewModel;", "partDescription", "getPartDescription", "account", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFormFieldPropertyViewModel;", "Lcom/cccis/cccone/domainObjects/rfcloud/account/Account;", "getAccount", "()Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFormFieldPropertyViewModel;", "flagReason", "getFlagReason", "receiveQuantity", "", "getReceiveQuantity", "unitListPrice", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/CurrencyModel;", "getUnitListPrice", "unitCost", "getUnitCost", "extendedCost", "getExtendedCost", "marginCost", "getMarginCost", "discountPercentage", "", "getDiscountPercentage", "expectedReceiveQuantity", "getExpectedReceiveQuantity", "expectedUnitListPrice", "getExpectedUnitListPrice", "expectedUnitCost", "getExpectedUnitCost", "expectedExtendedCost", "getExpectedExtendedCost", "expectedMarginCost", "getExpectedMarginCost", "expectedDiscountPercentage", "getExpectedDiscountPercentage", "_repairOrderPartsModel", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/orphanItems/LinkableRepairOrderPartsModel;", "repairOrderPartsModel", "getRepairOrderPartsModel", "unitCostAutoSyncValueEnabled", "isLinkedToRO", "delete", "", "onBackPressed", "onSavePressed", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPartNumberChanged", "newValue", "onPartDescriptionChanged", "onAccountChanged", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/PickerItem;", "onFlagReasonChanged", "onReceiveQuantityChanged", "(Ljava/lang/Short;)V", "onUnitListPriceChanged", "(Ljava/lang/Double;)V", "onUnitCostChanged", "onExtendedCostChanged", "onMarginCostChanged", "onDiscountPercentageChanged", "onRepairOrderPartSelected", "item", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/orphanItems/LinkableRepairOrderPartItemModel;", "onLinkRepairOrderPartDismissed", "onLinkToRepairOrderTapped", "updateCalculatedFields", "hasRequiredFieldValidationErrors", "validateFields", "skipRequiredField", "updateInvoiceItem", "syncPartDescription", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "", "toString", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PartDetailViewModel extends CCCSharedViewModelBase {
    private final MutableStateFlow<PartDetailModel> _model;
    private final MutableStateFlow<LinkableRepairOrderPartsModel> _repairOrderPartsModel;
    private final DropDownFormFieldPropertyViewModel<Account> account;
    private final String deletePartPromptMessage;
    private final String deletePartPromptTitle;
    private final FormFieldPropertyViewModel<Double> discountPercentage;
    private final FormFieldPropertyViewModel<Double> expectedDiscountPercentage;
    private final FormFieldPropertyViewModel<CurrencyModel> expectedExtendedCost;
    private final FormFieldPropertyViewModel<CurrencyModel> expectedMarginCost;
    private final FormFieldPropertyViewModel<Short> expectedReceiveQuantity;
    private final FormFieldPropertyViewModel<CurrencyModel> expectedUnitCost;
    private final FormFieldPropertyViewModel<CurrencyModel> expectedUnitListPrice;
    private final FormFieldPropertyViewModel<CurrencyModel> extendedCost;
    private final DropDownFormFieldPropertyViewModel<String> flagReason;
    private final PartDetailModel initialValue;
    private final InvoiceDetailViewModel invoiceDetailViewModel;
    private final InvoiceItemViewModel invoiceItemViewModel;
    private boolean isLinkedToRO;
    private final boolean isNewPart;
    private final FormFieldPropertyViewModel<CurrencyModel> marginCost;
    private final StateFlow<PartDetailModel> model;
    private final String navigationTitle;
    private final FormFieldPropertyViewModel<String> partDescription;
    private final FormFieldPropertyViewModel<String> partNumber;
    private final Regex partNumberRegEx;
    private final FormFieldPropertyViewModel<Short> receiveQuantity;
    private final StateFlow<LinkableRepairOrderPartsModel> repairOrderPartsModel;
    private final FormFieldPropertyViewModel<CurrencyModel> unitCost;
    private boolean unitCostAutoSyncValueEnabled;
    private final FormFieldPropertyViewModel<CurrencyModel> unitListPrice;

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewModel$onSavePressed$1, reason: invalid class name */
    /* JADX INFO: compiled from: PartDetailViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewModel", f = "PartDetailViewModel.kt", i = {0, 0}, l = {117}, m = "onSavePressed", n = {"referenceDataService", "hasRequiredFieldError"}, nl = {119}, s = {"L$0", "Z$0"}, v = 2)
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
            return PartDetailViewModel.this.onSavePressed(this);
        }
    }

    public static /* synthetic */ PartDetailViewModel copy$default(PartDetailViewModel partDetailViewModel, PartDetailModel partDetailModel, InvoiceItemViewModel invoiceItemViewModel, InvoiceDetailViewModel invoiceDetailViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            partDetailModel = partDetailViewModel.initialValue;
        }
        if ((i & 2) != 0) {
            invoiceItemViewModel = partDetailViewModel.invoiceItemViewModel;
        }
        if ((i & 4) != 0) {
            invoiceDetailViewModel = partDetailViewModel.invoiceDetailViewModel;
        }
        if ((i & 8) != 0) {
            z = partDetailViewModel.isNewPart;
        }
        return partDetailViewModel.copy(partDetailModel, invoiceItemViewModel, invoiceDetailViewModel, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PartDetailModel getInitialValue() {
        return this.initialValue;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final InvoiceItemViewModel getInvoiceItemViewModel() {
        return this.invoiceItemViewModel;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final InvoiceDetailViewModel getInvoiceDetailViewModel() {
        return this.invoiceDetailViewModel;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsNewPart() {
        return this.isNewPart;
    }

    public final PartDetailViewModel copy(PartDetailModel initialValue, InvoiceItemViewModel invoiceItemViewModel, InvoiceDetailViewModel invoiceDetailViewModel, boolean isNewPart) {
        Intrinsics.checkNotNullParameter(initialValue, "initialValue");
        Intrinsics.checkNotNullParameter(invoiceDetailViewModel, "invoiceDetailViewModel");
        return new PartDetailViewModel(initialValue, invoiceItemViewModel, invoiceDetailViewModel, isNewPart);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PartDetailViewModel)) {
            return false;
        }
        PartDetailViewModel partDetailViewModel = (PartDetailViewModel) other;
        return Intrinsics.areEqual(this.initialValue, partDetailViewModel.initialValue) && Intrinsics.areEqual(this.invoiceItemViewModel, partDetailViewModel.invoiceItemViewModel) && Intrinsics.areEqual(this.invoiceDetailViewModel, partDetailViewModel.invoiceDetailViewModel) && this.isNewPart == partDetailViewModel.isNewPart;
    }

    public int hashCode() {
        int iHashCode = this.initialValue.hashCode() * 31;
        InvoiceItemViewModel invoiceItemViewModel = this.invoiceItemViewModel;
        return ((((iHashCode + (invoiceItemViewModel == null ? 0 : invoiceItemViewModel.hashCode())) * 31) + this.invoiceDetailViewModel.hashCode()) * 31) + Boolean.hashCode(this.isNewPart);
    }

    public String toString() {
        return "PartDetailViewModel(initialValue=" + this.initialValue + ", invoiceItemViewModel=" + this.invoiceItemViewModel + ", invoiceDetailViewModel=" + this.invoiceDetailViewModel + ", isNewPart=" + this.isNewPart + ")";
    }

    /* JADX WARN: Code duplicated, block: B:19:0x014a  */
    public PartDetailViewModel(PartDetailModel initialValue, InvoiceItemViewModel invoiceItemViewModel, InvoiceDetailViewModel invoiceDetailViewModel, boolean z) {
        boolean z2;
        Intrinsics.checkNotNullParameter(initialValue, "initialValue");
        Intrinsics.checkNotNullParameter(invoiceDetailViewModel, "invoiceDetailViewModel");
        this.initialValue = initialValue;
        this.invoiceItemViewModel = invoiceItemViewModel;
        this.invoiceDetailViewModel = invoiceDetailViewModel;
        this.isNewPart = z;
        MutableStateFlow<PartDetailModel> MutableStateFlow = StateFlowKt.MutableStateFlow(initialValue);
        this._model = MutableStateFlow;
        StateFlow<PartDetailModel> stateFlowAsStateFlow = FlowKt.asStateFlow(MutableStateFlow);
        this.model = stateFlowAsStateFlow;
        this.navigationTitle = z ? "Add Part" : "Part Detail";
        this.deletePartPromptTitle = "Delete Part?";
        this.deletePartPromptMessage = "Are you sure you want to remove this part from the scanned invoice?";
        this.partNumberRegEx = new Regex("[^A-Za-z0-9]");
        this.partNumber = new FormFieldPropertyViewModel<>(initialValue.getPartNumber(), new Function1() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PartDetailViewModel.partNumber$lambda$0(this.f$0, (String) obj);
            }
        });
        this.partDescription = new FormFieldPropertyViewModel<>(initialValue.getPartDescription(), new Function1() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewModel$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PartDetailViewModel.partDescription$lambda$0(this.f$0, (String) obj);
            }
        });
        this.account = new DropDownFormFieldPropertyViewModel<>(initialValue.getAccount(), new Function1() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PartDetailViewModel.account$lambda$0(this.f$0, (Account) obj);
            }
        });
        this.flagReason = new DropDownFormFieldPropertyViewModel<>(initialValue.getFlagReason(), null, 2, null);
        this.receiveQuantity = new FormFieldPropertyViewModel<>(initialValue.getReceiveQuantity(), null, 2, null);
        this.unitListPrice = new FormFieldPropertyViewModel<>(initialValue.getUnitListPrice(), null, 2, null);
        this.unitCost = new FormFieldPropertyViewModel<>(initialValue.getUnitCost(), null, 2, null);
        this.extendedCost = new FormFieldPropertyViewModel<>(initialValue.getExtendedCost(), null, 2, null);
        this.marginCost = new FormFieldPropertyViewModel<>(initialValue.getMarginCost(), null, 2, null);
        this.discountPercentage = new FormFieldPropertyViewModel<>(initialValue.getDiscountPercentage(), null, 2, null);
        this.expectedReceiveQuantity = new FormFieldPropertyViewModel<>(initialValue.getExpectedReceiveQuantity(), null, 2, null);
        this.expectedUnitListPrice = new FormFieldPropertyViewModel<>(initialValue.getExpectedUnitListPrice(), null, 2, null);
        this.expectedUnitCost = new FormFieldPropertyViewModel<>(initialValue.getExpectedUnitCost(), null, 2, null);
        this.expectedExtendedCost = new FormFieldPropertyViewModel<>(initialValue.getExpectedExtendedCost(), null, 2, null);
        this.expectedMarginCost = new FormFieldPropertyViewModel<>(initialValue.getExpectedMarginCost(), null, 2, null);
        this.expectedDiscountPercentage = new FormFieldPropertyViewModel<>(initialValue.getExpectedDiscountPercentage(), new Function1() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewModel$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PartDetailViewModel.expectedDiscountPercentage$lambda$0(this.f$0, (Double) obj);
            }
        });
        MutableStateFlow<LinkableRepairOrderPartsModel> MutableStateFlow2 = StateFlowKt.MutableStateFlow(null);
        this._repairOrderPartsModel = MutableStateFlow2;
        this.repairOrderPartsModel = FlowKt.asStateFlow(MutableStateFlow2);
        CurrencyModel value = stateFlowAsStateFlow.getValue().getUnitCost().getValue();
        if ((value != null ? value.getAmount() : null) == null) {
            z2 = true;
        } else {
            CurrencyModel value2 = stateFlowAsStateFlow.getValue().getUnitCost().getValue();
            if (Intrinsics.areEqual(value2 != null ? value2.getAmount() : null, 0.0d)) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        this.unitCostAutoSyncValueEnabled = z2;
        this.isLinkedToRO = stateFlowAsStateFlow.getValue().getRepairOrderPartItemModel() != null;
        if (!z) {
            validateFields(true);
        }
        updateCalculatedFields();
    }

    public final PartDetailModel getInitialValue() {
        return this.initialValue;
    }

    public final InvoiceItemViewModel getInvoiceItemViewModel() {
        return this.invoiceItemViewModel;
    }

    public final InvoiceDetailViewModel getInvoiceDetailViewModel() {
        return this.invoiceDetailViewModel;
    }

    public final boolean isNewPart() {
        return this.isNewPart;
    }

    public final StateFlow<PartDetailModel> getModel() {
        return this.model;
    }

    public final String getNavigationTitle() {
        return this.navigationTitle;
    }

    public final String getDeletePartPromptTitle() {
        return this.deletePartPromptTitle;
    }

    public final String getDeletePartPromptMessage() {
        return this.deletePartPromptMessage;
    }

    public final FormFieldPropertyViewModel<String> getPartNumber() {
        return this.partNumber;
    }

    static final FormFieldValidationError partNumber$lambda$0(PartDetailViewModel partDetailViewModel, String str) {
        String partNumber;
        if (partDetailViewModel._model.getValue().getRepairOrderPartItemModel() != null) {
            RepairOrderPartItemModel repairOrderPartItemModel = partDetailViewModel.model.getValue().getRepairOrderPartItemModel();
            if (!Intrinsics.areEqual((repairOrderPartItemModel == null || (partNumber = repairOrderPartItemModel.getPartNumber()) == null) ? null : partDetailViewModel.partNumberRegEx.replace(partNumber, ""), str != null ? partDetailViewModel.partNumberRegEx.replace(str, "") : null)) {
                return new WarningFieldValidationError("Part number differs from RO.");
            }
        }
        return null;
    }

    public final FormFieldPropertyViewModel<String> getPartDescription() {
        return this.partDescription;
    }

    static final FormFieldValidationError partDescription$lambda$0(PartDetailViewModel partDetailViewModel, String str) {
        if (partDetailViewModel._model.getValue().getRepairOrderPartItemModel() == null) {
            return new WarningFieldValidationError("Part not found on RO.");
        }
        return null;
    }

    public final DropDownFormFieldPropertyViewModel<Account> getAccount() {
        return this.account;
    }

    static final FormFieldValidationError account$lambda$0(PartDetailViewModel partDetailViewModel, Account account) {
        Account account2;
        if (partDetailViewModel._model.getValue().getRepairOrderPartItemModel() != null) {
            RepairOrderPartItemModel repairOrderPartItemModel = partDetailViewModel._model.getValue().getRepairOrderPartItemModel();
            if (!Intrinsics.areEqual((repairOrderPartItemModel == null || (account2 = repairOrderPartItemModel.getAccount()) == null) ? null : account2.getName(), account != null ? account.getName() : null)) {
                return new WarningFieldValidationError("Part type differs from RO.");
            }
        }
        return null;
    }

    public final DropDownFormFieldPropertyViewModel<String> getFlagReason() {
        return this.flagReason;
    }

    public final FormFieldPropertyViewModel<Short> getReceiveQuantity() {
        return this.receiveQuantity;
    }

    public final FormFieldPropertyViewModel<CurrencyModel> getUnitListPrice() {
        return this.unitListPrice;
    }

    public final FormFieldPropertyViewModel<CurrencyModel> getUnitCost() {
        return this.unitCost;
    }

    public final FormFieldPropertyViewModel<CurrencyModel> getExtendedCost() {
        return this.extendedCost;
    }

    public final FormFieldPropertyViewModel<CurrencyModel> getMarginCost() {
        return this.marginCost;
    }

    public final FormFieldPropertyViewModel<Double> getDiscountPercentage() {
        return this.discountPercentage;
    }

    public final FormFieldPropertyViewModel<Short> getExpectedReceiveQuantity() {
        return this.expectedReceiveQuantity;
    }

    public final FormFieldPropertyViewModel<CurrencyModel> getExpectedUnitListPrice() {
        return this.expectedUnitListPrice;
    }

    public final FormFieldPropertyViewModel<CurrencyModel> getExpectedUnitCost() {
        return this.expectedUnitCost;
    }

    public final FormFieldPropertyViewModel<CurrencyModel> getExpectedExtendedCost() {
        return this.expectedExtendedCost;
    }

    public final FormFieldPropertyViewModel<CurrencyModel> getExpectedMarginCost() {
        return this.expectedMarginCost;
    }

    public final FormFieldPropertyViewModel<Double> getExpectedDiscountPercentage() {
        return this.expectedDiscountPercentage;
    }

    static final FormFieldValidationError expectedDiscountPercentage$lambda$0(PartDetailViewModel partDetailViewModel, Double d) {
        if (Intrinsics.areEqual(partDetailViewModel._model.getValue().getExpectedDiscountPercentage().getValue(), partDetailViewModel._model.getValue().getDiscountPercentage().getValue())) {
            return null;
        }
        return new WarningFieldValidationError("Discount different than expected.");
    }

    public final StateFlow<LinkableRepairOrderPartsModel> getRepairOrderPartsModel() {
        return this.repairOrderPartsModel;
    }

    public final void delete() {
        InvoiceItemViewModel invoiceItemViewModel = this.invoiceItemViewModel;
        if (invoiceItemViewModel != null) {
            invoiceItemViewModel.delete$parts();
        }
        getAnalyticsService().trackEvent(InvoiceAnalyticsEvents.INSTANCE.getPartDeleted());
    }

    public final void onBackPressed() {
        if (this.isNewPart) {
            return;
        }
        updateInvoiceItem(!this.isLinkedToRO);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object onSavePressed(Continuation<? super Boolean> continuation) throws Exception {
        AnonymousClass1 anonymousClass1;
        boolean zHasRequiredFieldValidationErrors;
        Scope rootScope;
        boolean z;
        Object next;
        Vendor vendor;
        String id;
        PickerItem<Account> selectedItem;
        Account value;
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            validateFields$default(this, false, 1, null);
            zHasRequiredFieldValidationErrors = hasRequiredFieldValidationErrors();
            if (!zHasRequiredFieldValidationErrors) {
                PartDetailViewModel partDetailViewModel = this;
                if (partDetailViewModel instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) partDetailViewModel).getScope();
                } else {
                    rootScope = partDetailViewModel.getKoin().getScopeRegistry().getRootScope();
                }
                ISharedReferenceDataService iSharedReferenceDataService = (ISharedReferenceDataService) rootScope.get(Reflection.getOrCreateKotlinClass(ISharedReferenceDataService.class), null, null);
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(iSharedReferenceDataService);
                anonymousClass1.Z$0 = zHasRequiredFieldValidationErrors;
                anonymousClass1.label = 1;
                Object partAccounts = iSharedReferenceDataService.getPartAccounts(anonymousClass1);
                if (partAccounts == coroutine_suspended) {
                    return coroutine_suspended;
                }
                z = zHasRequiredFieldValidationErrors;
                obj = partAccounts;
            }
            return Boxing.boxBoolean(!zHasRequiredFieldValidationErrors);
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        z = anonymousClass1.Z$0;
        ResultKt.throwOnFailure(obj);
        Iterator it = ((List) obj).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            id = InvoiceItemsViewModelKt.toAccount((PartAccount) next).getId();
            selectedItem = this.model.getValue().getAccount().getSelectedItem();
        } while (!Intrinsics.areEqual(id, (selectedItem == null || (value = selectedItem.getValue()) == null) ? null : value.getId()));
        PartAccount partAccount = (PartAccount) next;
        if (partAccount == null) {
            PickerItem<Account> selectedItem2 = this.model.getValue().getAccount().getSelectedItem();
            throw new CCCException("Part type is invalid.  " + (selectedItem2 != null ? selectedItem2.getValue() : null), null, 2, null);
        }
        PartDetailModel value2 = this.model.getValue();
        Long invoiceScanId = this.invoiceDetailViewModel.getModel().getValue().getInvoiceScanId();
        Intrinsics.checkNotNull(invoiceScanId);
        long jLongValue = invoiceScanId.longValue();
        VendorModel value3 = this.invoiceDetailViewModel.getModel().getValue().getVendor().getValue();
        InvoiceScanItem invoiceScanItem = value2.toInvoiceScanItem(jLongValue, (value3 == null || (vendor = value3.getVendor()) == null) ? 0.0d : vendor.getDiscountPercent(), InvoiceItemsViewModelKt.toAccount(partAccount), true);
        InvoiceItemModelFactory.Companion companion = InvoiceItemModelFactory.INSTANCE;
        RepairOrderPartItemModel repairOrderPartItemModel = this.model.getValue().getRepairOrderPartItemModel();
        this.invoiceDetailViewModel.addNewPart$parts(companion.fromInvoiceScanItem$parts(invoiceScanItem, repairOrderPartItemModel != null ? repairOrderPartItemModel.getRoPartInfo() : null));
        getAnalyticsService().trackEvent(InvoiceAnalyticsEvents.INSTANCE.getPartAdded());
        zHasRequiredFieldValidationErrors = z;
        return Boxing.boxBoolean(!zHasRequiredFieldValidationErrors);
    }

    public final void onPartNumberChanged(String newValue) {
        if (Intrinsics.areEqual(newValue, this.partNumber.getModel().getValue().getValue())) {
            return;
        }
        this.partNumber.onValueChanged(newValue, newValue == null ? "" : newValue);
        this._model.setValue(PartDetailModel.copy$default(this.model.getValue(), null, null, null, this.partNumber.getModel().getValue(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 524279, null));
    }

    public final void onPartDescriptionChanged(String newValue) {
        if (Intrinsics.areEqual(newValue, this.partDescription.getModel().getValue().getValue())) {
            return;
        }
        this.partDescription.onValueChanged(newValue, newValue == null ? "" : newValue);
        this._model.setValue(PartDetailModel.copy$default(this.model.getValue(), null, null, null, null, this.partDescription.getModel().getValue(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, 524271, null));
    }

    public final void onAccountChanged(PickerItem<Account> newValue) {
        String name;
        Account value;
        Account value2;
        Account value3;
        String id = null;
        String id2 = (newValue == null || (value3 = newValue.getValue()) == null) ? null : value3.getId();
        PickerItem<Account> selectedItem = this.account.getModel().getValue().getSelectedItem();
        if (selectedItem != null && (value2 = selectedItem.getValue()) != null) {
            id = value2.getId();
        }
        if (Intrinsics.areEqual(id2, id)) {
            return;
        }
        this.account.onValueChanged(newValue);
        MutableStateFlow<PartDetailModel> mutableStateFlow = this._model;
        PartDetailModel value4 = this.model.getValue();
        DropDownFieldProperty<Account> value5 = this.account.getModel().getValue();
        PickerItem<Account> selectedItem2 = this.account.getModel().getValue().getSelectedItem();
        if (selectedItem2 == null || (value = selectedItem2.getValue()) == null || (name = value.getName()) == null) {
            name = "Other";
        }
        mutableStateFlow.setValue(PartDetailModel.copy$default(value4, null, name, null, null, null, value5, null, null, null, null, null, null, null, null, null, null, null, null, null, 524253, null));
    }

    public final void onFlagReasonChanged(PickerItem<String> newValue) {
        String value = newValue != null ? newValue.getValue() : null;
        PickerItem<String> selectedItem = this.flagReason.getModel().getValue().getSelectedItem();
        if (Intrinsics.areEqual(value, selectedItem != null ? selectedItem.getValue() : null)) {
            return;
        }
        this.flagReason.onValueChanged(newValue);
        this._model.setValue(PartDetailModel.copy$default(this.model.getValue(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, this.flagReason.getModel().getValue(), 262143, null));
    }

    public final void onReceiveQuantityChanged(Short newValue) {
        Integer numValueOf = newValue != null ? Integer.valueOf(newValue.shortValue()) : null;
        Short value = this.receiveQuantity.getModel().getValue().getValue();
        if (Intrinsics.areEqual(numValueOf, value != null ? Integer.valueOf(value.shortValue()) : null)) {
            return;
        }
        Short maxValue = this.model.getValue().getReceiveQuantity().getMaxValue();
        short sShortValue = maxValue != null ? maxValue.shortValue() : ShortCompanionObject.MAX_VALUE;
        short sShortValue2 = newValue != null ? newValue.shortValue() : (short) 0;
        Short value2 = sShortValue2 > sShortValue ? this.receiveQuantity.getModel().getValue().getValue() : Short.valueOf(sShortValue2);
        this.receiveQuantity.onValueChanged(value2, String.valueOf(value2));
        this._model.setValue(PartDetailModel.copy$default(this.model.getValue(), null, null, null, null, null, null, this.receiveQuantity.getModel().getValue(), null, null, null, null, null, null, null, null, null, null, null, null, 524223, null));
        updateCalculatedFields();
    }

    public final void onUnitListPriceChanged(Double newValue) {
        Double dValueOf = newValue != null ? Double.valueOf(Double_ExtKt.roundTo(newValue.doubleValue(), 3)) : null;
        CurrencyModel value = this.unitListPrice.getModel().getValue().getValue();
        if (Intrinsics.areEqual(dValueOf, value != null ? value.getAmount() : null)) {
            return;
        }
        CurrencyModel currencyModelFromDouble = CurrencyModel.INSTANCE.fromDouble(dValueOf);
        this.unitListPrice.onValueChanged(currencyModelFromDouble, currencyModelFromDouble.getDisplay());
        if (this.unitCostAutoSyncValueEnabled) {
            CurrencyModel currencyModelFromDouble2 = CurrencyModel.INSTANCE.fromDouble(dValueOf);
            this.unitCost.onValueChanged(currencyModelFromDouble2, currencyModelFromDouble2.getDisplay());
        }
        this._model.setValue(PartDetailModel.copy$default(this.model.getValue(), null, null, null, null, null, null, null, this.unitListPrice.getModel().getValue(), this.unitCost.getModel().getValue(), null, null, null, null, null, null, null, null, null, null, 523903, null));
        updateCalculatedFields();
    }

    public final void onUnitCostChanged(Double newValue) {
        Double dValueOf = newValue != null ? Double.valueOf(Double_ExtKt.roundTo(newValue.doubleValue(), 3)) : null;
        CurrencyModel value = this.unitCost.getModel().getValue().getValue();
        if (Intrinsics.areEqual(dValueOf, value != null ? value.getAmount() : null)) {
            return;
        }
        CurrencyModel currencyModelFromDouble = CurrencyModel.INSTANCE.fromDouble(dValueOf);
        this.unitCost.onValueChanged(currencyModelFromDouble, currencyModelFromDouble.getDisplay());
        this._model.setValue(PartDetailModel.copy$default(this.model.getValue(), null, null, null, null, null, null, null, null, this.unitCost.getModel().getValue(), null, null, null, null, null, null, null, null, null, null, 524031, null));
        updateCalculatedFields();
        this.unitCostAutoSyncValueEnabled = false;
    }

    public final void onExtendedCostChanged(Double newValue) {
        Double dValueOf = newValue != null ? Double.valueOf(Double_ExtKt.roundTo(newValue.doubleValue(), 3)) : null;
        CurrencyModel value = this.extendedCost.getModel().getValue().getValue();
        if (Intrinsics.areEqual(dValueOf, value != null ? value.getAmount() : null)) {
            return;
        }
        CurrencyModel currencyModelFromDouble = CurrencyModel.INSTANCE.fromDouble(dValueOf);
        this.extendedCost.onValueChanged(currencyModelFromDouble, currencyModelFromDouble.getDisplay());
        this._model.setValue(PartDetailModel.copy$default(this.model.getValue(), null, null, null, null, null, null, null, null, null, this.extendedCost.getModel().getValue(), null, null, null, null, null, null, null, null, null, 523775, null));
    }

    public final void onMarginCostChanged(Double newValue) {
        Double dValueOf = newValue != null ? Double.valueOf(Double_ExtKt.roundTo(newValue.doubleValue(), 3)) : null;
        CurrencyModel value = this.marginCost.getModel().getValue().getValue();
        if (Intrinsics.areEqual(dValueOf, value != null ? value.getAmount() : null)) {
            return;
        }
        CurrencyModel currencyModelFromDouble = CurrencyModel.INSTANCE.fromDouble(dValueOf);
        this.marginCost.onValueChanged(currencyModelFromDouble, currencyModelFromDouble.getDisplay());
        this._model.setValue(PartDetailModel.copy$default(this.model.getValue(), null, null, null, null, null, null, null, null, null, null, null, this.marginCost.getModel().getValue(), null, null, null, null, null, null, null, 522239, null));
    }

    public final void onDiscountPercentageChanged(Double newValue) {
        double dRoundTo = Double_ExtKt.roundTo((newValue != null ? newValue.doubleValue() : 0.0d) / 100.0d, 3);
        if (Intrinsics.areEqual(dRoundTo, this.discountPercentage.getModel().getValue().getValue())) {
            return;
        }
        this.discountPercentage.onValueChanged(Double.valueOf(dRoundTo), DecimalFormatter.format$default(new DecimalFormatter(), dRoundTo * 100.0d, 1, 1, false, 8, null));
        this._model.setValue(PartDetailModel.copy$default(this.model.getValue(), null, null, null, null, null, null, null, null, null, null, this.discountPercentage.getModel().getValue(), null, null, null, null, null, null, null, null, 523263, null));
        this.expectedDiscountPercentage.validate(true);
        MutableStateFlow<PartDetailModel> mutableStateFlow = this._model;
        mutableStateFlow.setValue(PartDetailModel.copy$default(mutableStateFlow.getValue(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, this.expectedDiscountPercentage.getModel().getValue(), null, null, 458751, null));
    }

    public final void onRepairOrderPartSelected(LinkableRepairOrderPartItemModel item) {
        Object next;
        Intrinsics.checkNotNullParameter(item, "item");
        getAnalyticsService().trackEvent(InvoiceAnalyticsEvents.INSTANCE.getPartLinkedToRO());
        this._model.setValue(PartDetailModel.copy$default(this.model.getValue(), null, null, item.getRoItem(), null, FormFieldProperty.copy$default(this.model.getValue().getPartDescription(), null, null, null, null, null, false, null, null, null, false, true, false, false, null, null, false, null, 129535, null), null, null, null, null, null, null, null, null, null, null, null, null, null, null, 524267, null));
        onPartDescriptionChanged(item.getPartDescription());
        String value = this.model.getValue().getPartNumber().getValue();
        if (value != null && value.length() == 0) {
            onPartNumberChanged(item.getPartNumber());
        }
        if (this.model.getValue().getAccount().getSelectedItem() == null) {
            Iterator<T> it = this.model.getValue().getAccount().getItems().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((Account) ((PickerItem) next).getValue()).getId(), item.getAccount().getId()));
            onAccountChanged((PickerItem) next);
        }
        if (this.isNewPart) {
            onUnitListPriceChanged(Double.valueOf(item.getUnitListPrice()));
            onUnitCostChanged(Double.valueOf(item.getUnitCost()));
            onReceiveQuantityChanged((short) 1);
        }
        this.partDescription.onEnabledChanged(false);
        this.partDescription.onReadOnlyChanged(true);
        this.expectedReceiveQuantity.onValueChanged(Short.valueOf(item.getRoItem().getReceiveQuantity()), String.valueOf((int) item.getRoItem().getReceiveQuantity()));
        CurrencyModel currencyModelFromDouble = CurrencyModel.INSTANCE.fromDouble(Double.valueOf(item.getRoItem().getUnitCost()));
        this.expectedUnitCost.onValueChanged(currencyModelFromDouble, currencyModelFromDouble.getDisplay());
        CurrencyModel currencyModelFromDouble2 = CurrencyModel.INSTANCE.fromDouble(Double.valueOf(item.getRoItem().getUnitListPrice()));
        this.expectedUnitListPrice.onValueChanged(currencyModelFromDouble2, currencyModelFromDouble2.getDisplay());
        CurrencyModel currencyModelFromDouble3 = CurrencyModel.INSTANCE.fromDouble(Double.valueOf(item.getRoItem().getExtendedCost()));
        this.expectedExtendedCost.onValueChanged(currencyModelFromDouble3, currencyModelFromDouble3.getDisplay());
        CurrencyModel currencyModelFromDouble4 = CurrencyModel.INSTANCE.fromDouble(Double.valueOf(item.getRoItem().getMarginCost()));
        this.expectedMarginCost.onValueChanged(currencyModelFromDouble4, currencyModelFromDouble4.getDisplay());
        this.isLinkedToRO = true;
        validateFields(true);
    }

    public final void onLinkRepairOrderPartDismissed() {
        this._repairOrderPartsModel.setValue(null);
    }

    public final void onLinkToRepairOrderTapped() {
        String name;
        Account value;
        PartDetailModel value2 = this.model.getValue();
        MutableStateFlow<LinkableRepairOrderPartsModel> mutableStateFlow = this._repairOrderPartsModel;
        InvoiceItemsViewModel invoiceItems = this.invoiceDetailViewModel.getInvoiceItems();
        PickerItem<Account> selectedItem = value2.getAccount().getSelectedItem();
        if (selectedItem == null || (value = selectedItem.getValue()) == null || (name = value.getName()) == null) {
            name = "";
        }
        String value3 = value2.getPartNumber().getValue();
        String str = value3 != null ? value3 : "";
        String value4 = value2.getPartDescription().getValue();
        CurrencyModel value5 = value2.getUnitCost().getValue();
        mutableStateFlow.setValue(invoiceItems.buildLinkableRepairOrderPartModel$parts(name, str, value4, value5 != null ? value5.getAmount() : null));
    }

    private final void updateCalculatedFields() {
        onDiscountPercentageChanged(Double.valueOf(this.model.getValue().calculateDiscountPercent() * 100.0d));
        onExtendedCostChanged(Double.valueOf(this.model.getValue().calculateExtendedCost()));
        onMarginCostChanged(Double.valueOf(this.model.getValue().calculateMarginPrice()));
    }

    private final boolean hasRequiredFieldValidationErrors() {
        return this.partNumber.getModel().getValue().getHasRequiredFieldError() || this.partDescription.getModel().getValue().getHasRequiredFieldError() || this.account.getModel().getValue().getHasRequiredFieldError() || this.unitListPrice.getModel().getValue().getHasRequiredFieldError() || this.discountPercentage.getModel().getValue().getHasRequiredFieldError() || this.unitCost.getModel().getValue().getHasRequiredFieldError() || this.receiveQuantity.getModel().getValue().getHasRequiredFieldError() || this.extendedCost.getModel().getValue().getHasRequiredFieldError() || this.marginCost.getModel().getValue().getHasRequiredFieldError();
    }

    static /* synthetic */ boolean validateFields$default(PartDetailViewModel partDetailViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return partDetailViewModel.validateFields(z);
    }

    private final boolean validateFields(boolean skipRequiredField) {
        MutableStateFlow<PartDetailModel> mutableStateFlow = this._model;
        PartDetailModel value = this.model.getValue();
        boolean zValidate = this.partNumber.validate(skipRequiredField);
        Unit unit = Unit.INSTANCE;
        FormFieldProperty<String> value2 = this.partNumber.getModel().getValue();
        boolean zValidate2 = this.partDescription.validate(skipRequiredField);
        if (zValidate) {
            zValidate = zValidate2;
        }
        Unit unit2 = Unit.INSTANCE;
        FormFieldProperty<String> value3 = this.partDescription.getModel().getValue();
        boolean zValidate3 = this.account.validate(skipRequiredField);
        if (zValidate) {
            zValidate = zValidate3;
        }
        Unit unit3 = Unit.INSTANCE;
        DropDownFieldProperty<Account> value4 = this.account.getModel().getValue();
        boolean zValidate4 = this.unitListPrice.validate(skipRequiredField);
        if (zValidate) {
            zValidate = zValidate4;
        }
        Unit unit4 = Unit.INSTANCE;
        FormFieldProperty<CurrencyModel> value5 = this.unitListPrice.getModel().getValue();
        boolean zValidate5 = this.discountPercentage.validate(skipRequiredField);
        if (zValidate) {
            zValidate = zValidate5;
        }
        Unit unit5 = Unit.INSTANCE;
        FormFieldProperty<Double> value6 = this.discountPercentage.getModel().getValue();
        boolean zValidate6 = this.unitCost.validate(skipRequiredField);
        if (zValidate) {
            zValidate = zValidate6;
        }
        Unit unit6 = Unit.INSTANCE;
        FormFieldProperty<CurrencyModel> value7 = this.unitCost.getModel().getValue();
        boolean zValidate7 = this.receiveQuantity.validate(skipRequiredField);
        if (zValidate) {
            zValidate = zValidate7;
        }
        Unit unit7 = Unit.INSTANCE;
        FormFieldProperty<Short> value8 = this.receiveQuantity.getModel().getValue();
        boolean zValidate8 = this.extendedCost.validate(skipRequiredField);
        if (zValidate) {
            zValidate = zValidate8;
        }
        Unit unit8 = Unit.INSTANCE;
        FormFieldProperty<CurrencyModel> value9 = this.extendedCost.getModel().getValue();
        boolean zValidate9 = this.marginCost.validate(skipRequiredField);
        if (zValidate) {
            zValidate = zValidate9;
        }
        Unit unit9 = Unit.INSTANCE;
        FormFieldProperty<CurrencyModel> value10 = this.marginCost.getModel().getValue();
        boolean zValidate10 = this.expectedDiscountPercentage.validate(skipRequiredField);
        if (zValidate) {
            zValidate = zValidate10;
        }
        Unit unit10 = Unit.INSTANCE;
        mutableStateFlow.setValue(PartDetailModel.copy$default(value, null, null, null, value2, value3, value4, value8, value5, value7, value9, value6, value10, null, null, null, null, this.expectedDiscountPercentage.getModel().getValue(), null, null, 454663, null));
        return zValidate;
    }

    static /* synthetic */ void updateInvoiceItem$default(PartDetailViewModel partDetailViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        partDetailViewModel.updateInvoiceItem(z);
    }

    private final void updateInvoiceItem(boolean syncPartDescription) {
        InvoiceItemViewModel invoiceItemViewModel = this.invoiceItemViewModel;
        if (invoiceItemViewModel != null) {
            invoiceItemViewModel.onPartDetailChanged$parts(this.model.getValue(), syncPartDescription);
        }
    }
}
