package com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems;

import com.cccis.cccone.domainObjects.rfcloud.account.Account;
import com.cccis.cccone.rfmobilex.parts.analytics.InvoiceAnalyticsEvents;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceScanFlagReason;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceScanItemStatus;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailViewModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.orphanItems.LinkableRepairOrderPartItemModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.orphanItems.LinkableRepairOrderPartsModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.repairOrderItems.RepairOrderPartItemModel;
import com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase;
import com.cccis.cccone.xrfmobile.core.analytics.IAnalyticsService;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.CurrencyModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.PickerItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: InvoiceItemViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 72\u00020\u0001:\u00017B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%J\u0006\u0010&\u001a\u00020#J\u0006\u0010'\u001a\u00020#J\u0006\u0010(\u001a\u00020#J\u0006\u0010)\u001a\u00020#J\u0010\u0010*\u001a\u00020#2\b\u0010+\u001a\u0004\u0018\u00010\u000bJ \u0010,\u001a\u00020\u001f2\u0006\u0010-\u001a\u00020\u001f2\u0006\u0010.\u001a\u00020\u001f2\u0006\u0010/\u001a\u00020\u001fH\u0002J\r\u00100\u001a\u00020#H\u0000¢\u0006\u0002\b1J\u001d\u00102\u001a\u00020#2\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\u001fH\u0000¢\u0006\u0002\b6R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u0011\u0010\u001e\u001a\u00020\u001f8F¢\u0006\u0006\u001a\u0004\b \u0010!¨\u00068"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/InvoiceItemViewModel;", "Lcom/cccis/cccone/xrfmobile/common/CCCSharedViewModelBase;", "initialState", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/InvoiceItemModel;", "parentViewModel", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/InvoiceItemsViewModel;", "invoiceDetailViewModel", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/InvoiceDetailViewModel;", "<init>", "(Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/InvoiceItemModel;Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/InvoiceItemsViewModel;Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/InvoiceDetailViewModel;)V", "linkOrphanItemPromptTitle", "", "getLinkOrphanItemPromptTitle", "()Ljava/lang/String;", "linkOrphanItemPromptMessage", "getLinkOrphanItemPromptMessage", "unlinkOrphanItemPromptTitle", "getUnlinkOrphanItemPromptTitle", "unlinkOrphanItemPromptMessage", "getUnlinkOrphanItemPromptMessage", "_model", "Lkotlinx/coroutines/flow/MutableStateFlow;", "model", "Lkotlinx/coroutines/flow/StateFlow;", "getModel", "()Lkotlinx/coroutines/flow/StateFlow;", "_repairOrderPartsModel", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/orphanItems/LinkableRepairOrderPartsModel;", "repairOrderPartsModel", "getRepairOrderPartsModel", "shouldDisplayLinkOrphanItemPrompt", "", "getShouldDisplayLinkOrphanItemPrompt", "()Z", "onLinkableRepairOrderPartTapped", "", "item", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/orphanItems/LinkableRepairOrderPartItemModel;", "onLinkRepairOrderPartDismissed", "onUnlinkOrphanedItemTapped", "onLinkToRepairOrderTapped", "onReceiveOrPendingTapped", "onFlaggedChanged", "flagReason", "calculateIsReceived", "isFlagged", "isFlaggedMissingFromOrder", "currentIsReceived", "delete", "delete$parts", "onPartDetailChanged", "partDetailModel", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/partDetail/PartDetailModel;", "syncPartDescription", "onPartDetailChanged$parts", "Strings", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InvoiceItemViewModel extends CCCSharedViewModelBase {
    public static final String notFoundOnRepairOrderText = "Not found on repair order";
    private final MutableStateFlow<InvoiceItemModel> _model;
    private final MutableStateFlow<LinkableRepairOrderPartsModel> _repairOrderPartsModel;
    private final InvoiceDetailViewModel invoiceDetailViewModel;
    private final String linkOrphanItemPromptMessage;
    private final String linkOrphanItemPromptTitle;
    private final StateFlow<InvoiceItemModel> model;
    private final InvoiceItemsViewModel parentViewModel;
    private final StateFlow<LinkableRepairOrderPartsModel> repairOrderPartsModel;
    private final String unlinkOrphanItemPromptMessage;
    private final String unlinkOrphanItemPromptTitle;

    private final boolean calculateIsReceived(boolean isFlagged, boolean isFlaggedMissingFromOrder, boolean currentIsReceived) {
        if (isFlagged && !isFlaggedMissingFromOrder) {
            return true;
        }
        if (currentIsReceived && isFlaggedMissingFromOrder) {
            return false;
        }
        return currentIsReceived;
    }

    public InvoiceItemViewModel(InvoiceItemModel initialState, InvoiceItemsViewModel parentViewModel, InvoiceDetailViewModel invoiceDetailViewModel) {
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        Intrinsics.checkNotNullParameter(parentViewModel, "parentViewModel");
        Intrinsics.checkNotNullParameter(invoiceDetailViewModel, "invoiceDetailViewModel");
        this.parentViewModel = parentViewModel;
        this.invoiceDetailViewModel = invoiceDetailViewModel;
        this.linkOrphanItemPromptTitle = "Link to Repair Order?";
        this.linkOrphanItemPromptMessage = "You are receiving a part that was not found on the repair order.  Do you want to link it to an existing estimate line?";
        this.unlinkOrphanItemPromptTitle = "Unlink Orphan line";
        this.unlinkOrphanItemPromptMessage = "Are you sure you want to unlink this orphan line?";
        MutableStateFlow<InvoiceItemModel> MutableStateFlow = StateFlowKt.MutableStateFlow(initialState);
        this._model = MutableStateFlow;
        this.model = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow<LinkableRepairOrderPartsModel> MutableStateFlow2 = StateFlowKt.MutableStateFlow(null);
        this._repairOrderPartsModel = MutableStateFlow2;
        this.repairOrderPartsModel = FlowKt.asStateFlow(MutableStateFlow2);
    }

    public final String getLinkOrphanItemPromptTitle() {
        return this.linkOrphanItemPromptTitle;
    }

    public final String getLinkOrphanItemPromptMessage() {
        return this.linkOrphanItemPromptMessage;
    }

    public final String getUnlinkOrphanItemPromptTitle() {
        return this.unlinkOrphanItemPromptTitle;
    }

    public final String getUnlinkOrphanItemPromptMessage() {
        return this.unlinkOrphanItemPromptMessage;
    }

    public final StateFlow<InvoiceItemModel> getModel() {
        return this.model;
    }

    public final StateFlow<LinkableRepairOrderPartsModel> getRepairOrderPartsModel() {
        return this.repairOrderPartsModel;
    }

    public final boolean getShouldDisplayLinkOrphanItemPrompt() {
        return (this.model.getValue().isReceived() || this.model.getValue().isLinkedToRO() || !this.model.getValue().isOrphaned()) ? false : true;
    }

    public final void onLinkableRepairOrderPartTapped(LinkableRepairOrderPartItemModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        MutableStateFlow<InvoiceItemModel> mutableStateFlow = this._model;
        InvoiceItemModel value = this.model.getValue();
        long repairOrderItemID = item.getRepairOrderItemID();
        String partDescription = item.getRoItem().getPartDescription();
        String partNumber = this.model.getValue().getPartNumber();
        if (partNumber.length() == 0) {
            partNumber = item.getPartNumber();
        }
        String str = partNumber;
        Account account = this.model.getValue().getAccount();
        if (account == null) {
            account = item.getAccount();
        }
        mutableStateFlow.setValue(InvoiceItemModel.copy$default(value, null, null, null, Long.valueOf(repairOrderItemID), null, null, account, str, null, null, partDescription, (short) 0, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, null, null, 0.0d, false, null, null, false, true, false, true, 50330423, null));
        this.parentViewModel.onInvoiceItemUpdated$parts(this.model.getValue());
    }

    public final void onLinkRepairOrderPartDismissed() {
        this._repairOrderPartsModel.setValue(null);
    }

    public final void onUnlinkOrphanedItemTapped() {
        if (this.model.getValue().isLinkedToRO()) {
            this._model.setValue(InvoiceItemModel.copy$default(this.model.getValue(), null, null, null, null, null, null, null, null, null, null, notFoundOnRepairOrderText, (short) 0, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, null, null, 0.0d, false, null, null, false, false, false, false, 67107831, null));
        }
    }

    public final void onLinkToRepairOrderTapped() {
        String name;
        InvoiceItemModel value = this.model.getValue();
        MutableStateFlow<LinkableRepairOrderPartsModel> mutableStateFlow = this._repairOrderPartsModel;
        InvoiceItemsViewModel invoiceItems = this.invoiceDetailViewModel.getInvoiceItems();
        Account account = value.getAccount();
        if (account == null || (name = account.getName()) == null) {
            name = "";
        }
        mutableStateFlow.setValue(invoiceItems.buildLinkableRepairOrderPartModel$parts(name, value.getPartNumber(), value.getPartDescription(), Double.valueOf(value.getUnitCost())));
    }

    public final void onReceiveOrPendingTapped() {
        boolean zIsReceived = this.model.getValue().isReceived();
        boolean z = !zIsReceived;
        IAnalyticsService analyticsService = getAnalyticsService();
        InvoiceAnalyticsEvents invoiceAnalyticsEvents = InvoiceAnalyticsEvents.INSTANCE;
        analyticsService.trackEvent(!zIsReceived ? invoiceAnalyticsEvents.getPartMarkedReceived() : invoiceAnalyticsEvents.getPartMarkedPending());
        boolean zIsFlagged = false;
        boolean z2 = this.model.getValue().isFlagged() && this.model.getValue().isFlaggedAsMissingFromOrder();
        MutableStateFlow<InvoiceItemModel> mutableStateFlow = this._model;
        InvoiceItemModel value = this.model.getValue();
        if ((zIsReceived || !z2) && (!this.model.getValue().isFlagged() || !zIsReceived)) {
            zIsFlagged = this.model.getValue().isFlagged();
        }
        mutableStateFlow.setValue(InvoiceItemModel.copy$default(value, null, null, null, null, null, null, null, null, null, null, null, (short) 0, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, null, null, 0.0d, zIsFlagged, (zIsReceived || !z2) ? this.model.getValue().getFlagReason() : null, null, false, z, false, false, 114294783, null));
        this.invoiceDetailViewModel.updateInvoiceItem$parts(this.model.getValue());
    }

    public final void onFlaggedChanged(String flagReason) {
        boolean zIsFlagged = this.model.getValue().isFlagged();
        boolean z = !zIsFlagged;
        if (!zIsFlagged && flagReason != null) {
            getAnalyticsService().trackEvent(InvoiceAnalyticsEvents.INSTANCE.PartFlagged(flagReason));
        }
        this._model.setValue(InvoiceItemModel.copy$default(this.model.getValue(), null, null, null, null, null, null, null, null, null, null, null, (short) 0, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, null, null, 0.0d, z, InvoiceScanFlagReason.INSTANCE.fromString(flagReason), null, false, calculateIsReceived(z, !zIsFlagged && Intrinsics.areEqual(flagReason, "MissingFromOrder"), this.model.getValue().isReceived()), false, false, 114294783, null));
        this.invoiceDetailViewModel.updateInvoiceItem$parts(this.model.getValue());
    }

    public final void delete$parts() {
        this._model.setValue(InvoiceItemModel.copy$default(this.model.getValue(), null, null, null, null, null, null, null, null, null, null, null, (short) 0, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, null, null, 0.0d, false, null, InvoiceScanItemStatus.Delete, false, false, false, false, 130023423, null));
        this.parentViewModel.onInvoiceItemDeleted$parts(this.model.getValue());
    }

    public final void onPartDetailChanged$parts(PartDetailModel partDetailModel, boolean syncPartDescription) {
        String partDescription;
        Double amount;
        Double amount2;
        Double amount3;
        Double amount4;
        Intrinsics.checkNotNullParameter(partDetailModel, "partDetailModel");
        boolean z = partDetailModel.getFlagReason().getSelectedItem() != null;
        PickerItem<String> selectedItem = partDetailModel.getFlagReason().getSelectedItem();
        boolean zCalculateIsReceived = calculateIsReceived(z, Intrinsics.areEqual(selectedItem != null ? selectedItem.getValue() : null, "MissingFromOrder"), this.model.getValue().isReceived());
        MutableStateFlow<InvoiceItemModel> mutableStateFlow = this._model;
        InvoiceItemModel value = this.model.getValue();
        RepairOrderPartItemModel repairOrderPartItemModel = partDetailModel.getRepairOrderPartItemModel();
        if (repairOrderPartItemModel == null || (partDescription = repairOrderPartItemModel.getPartDescription()) == null) {
            partDescription = notFoundOnRepairOrderText;
        }
        String str = partDescription;
        RepairOrderPartItemModel repairOrderPartItemModel2 = partDetailModel.getRepairOrderPartItemModel();
        Long repairOrderItemID = repairOrderPartItemModel2 != null ? repairOrderPartItemModel2.getRepairOrderItemID() : null;
        String value2 = partDetailModel.getPartNumber().getValue();
        if (value2 == null) {
            value2 = "";
        }
        String str2 = value2;
        PickerItem<Account> selectedItem2 = partDetailModel.getAccount().getSelectedItem();
        Account value3 = selectedItem2 != null ? selectedItem2.getValue() : null;
        String value4 = syncPartDescription ? partDetailModel.getPartDescription().getValue() : this.model.getValue().getPartDescription();
        CurrencyModel value5 = partDetailModel.getUnitCost().getValue();
        double dDoubleValue = 0.0d;
        double dDoubleValue2 = (value5 == null || (amount4 = value5.getAmount()) == null) ? 0.0d : amount4.doubleValue();
        CurrencyModel value6 = partDetailModel.getUnitListPrice().getValue();
        double dDoubleValue3 = (value6 == null || (amount3 = value6.getAmount()) == null) ? 0.0d : amount3.doubleValue();
        Double value7 = partDetailModel.getDiscountPercentage().getValue();
        double dDoubleValue4 = value7 != null ? value7.doubleValue() : 0.0d;
        CurrencyModel value8 = partDetailModel.getMarginCost().getValue();
        double dDoubleValue5 = (value8 == null || (amount2 = value8.getAmount()) == null) ? 0.0d : amount2.doubleValue();
        CurrencyModel value9 = partDetailModel.getExtendedCost().getValue();
        if (value9 != null && (amount = value9.getAmount()) != null) {
            dDoubleValue = amount.doubleValue();
        }
        double d = dDoubleValue;
        Short value10 = partDetailModel.getReceiveQuantity().getValue();
        short sShortValue = value10 != null ? value10.shortValue() : (short) 0;
        InvoiceScanFlagReason.Companion companion = InvoiceScanFlagReason.INSTANCE;
        PickerItem<String> selectedItem3 = partDetailModel.getFlagReason().getSelectedItem();
        InvoiceScanFlagReason invoiceScanFlagReasonFromString = companion.fromString(selectedItem3 != null ? selectedItem3.getValue() : null);
        InvoiceItemModelFactory.Companion companion2 = InvoiceItemModelFactory.INSTANCE;
        PickerItem<Account> selectedItem4 = partDetailModel.getAccount().getSelectedItem();
        Account value11 = selectedItem4 != null ? selectedItem4.getValue() : null;
        String value12 = partDetailModel.getPartNumber().getValue();
        RepairOrderPartItemModel repairOrderPartItemModel3 = partDetailModel.getRepairOrderPartItemModel();
        boolean z2 = !companion2.isScanPartMatched$parts(value11, value12, repairOrderPartItemModel3 != null ? repairOrderPartItemModel3.getRoPartInfo() : null);
        PickerItem<String> selectedItem5 = partDetailModel.getFlagReason().getSelectedItem();
        mutableStateFlow.setValue(InvoiceItemModel.copy$default(value, null, null, null, repairOrderItemID, null, null, value3, str2, null, value4, str, sShortValue, dDoubleValue3, dDoubleValue2, d, dDoubleValue4, 0.0d, null, null, dDoubleValue5, (selectedItem5 != null ? selectedItem5.getValue() : null) != null, invoiceScanFlagReasonFromString, null, z2, zCalculateIsReceived, false, partDetailModel.getRepairOrderPartItemModel() != null, 38207799, null));
        this.parentViewModel.onInvoiceItemUpdated$parts(this.model.getValue());
    }
}
