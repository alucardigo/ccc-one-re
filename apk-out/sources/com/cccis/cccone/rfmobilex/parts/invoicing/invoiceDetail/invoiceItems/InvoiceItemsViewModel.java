package com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems;

import com.cccis.cccone.domainObjects.rfcloud.account.Account;
import com.cccis.cccone.rfmobilex.parts.analytics.InvoiceAnalyticsEvents;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.InvoiceScanUpsertOrFinalizeErrorCode;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceScanFlagReason;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceScanItem;
import com.cccis.cccone.rfmobilex.parts.invoicing.domainObject.invoiceScan.InvoiceScanItemStatus;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailViewModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.orphanItems.LinkableRepairOrderPartItemModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.orphanItems.LinkableRepairOrderPartsModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailModelFactory;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.repairOrderItems.RepairOrderPartItemModel;
import com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase;
import com.cccis.cccone.xrfmobile.common.services.ISharedReferenceDataService;
import com.cccis.cccone.xrfmobile.common.vendor.VendorModel;
import com.cccis.cccone.xrfmobile.core.exceptions.CCCBusinessLogicException;
import com.cccis.cccone.xrfmobile.core.math.Double_ExtKt;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.CurrencyModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.PickerItem;
import com.google.firebase.analytics.FirebaseAnalytics;
import external.sdk.pendo.io.mozilla.javascript.Token;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: InvoiceItemsViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b+\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0007\u0018\u0000 \u007f2\u00020\u00012\u00020\u0002:\u0001\u007fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010L\u001a\u00020M2\u0006\u0010N\u001a\u00020OH\u0000¢\u0006\u0002\bPJ\u000e\u0010Q\u001a\u00020MH\u0086@¢\u0006\u0002\u0010RJ,\u0010S\u001a\u00020G2\b\b\u0002\u0010T\u001a\u00020G2\u0012\u0010U\u001a\u000e\u0012\u0004\u0012\u00020W\u0012\u0004\u0012\u00020M0VH\u0086@¢\u0006\u0002\u0010XJ\u000e\u0010Y\u001a\u00020MH\u0086@¢\u0006\u0002\u0010RJ>\u0010Z\u001a\u00020M2\u0012\u0010U\u001a\u000e\u0012\u0004\u0012\u00020W\u0012\u0004\u0012\u00020M0V2\f\u0010[\u001a\b\u0012\u0004\u0012\u00020M0\\2\f\u0010]\u001a\b\u0012\u0004\u0012\u00020M0\\H\u0086@¢\u0006\u0002\u0010^J\u000e\u0010_\u001a\u00020MH\u0086@¢\u0006\u0002\u0010RJ\u0016\u0010`\u001a\u00020M2\u0006\u0010N\u001a\u00020CH\u0086@¢\u0006\u0002\u0010aJ\u0012\u0010b\u001a\u0004\u0018\u00010c2\u0006\u0010N\u001a\u00020CH\u0002J\u000e\u0010d\u001a\u00020M2\u0006\u0010e\u001a\u00020fJ\u0006\u0010g\u001a\u00020MJ\u000e\u0010h\u001a\u00020M2\u0006\u0010N\u001a\u00020CJ\u001e\u0010i\u001a\u00020M2\u0006\u0010N\u001a\u00020C2\u000e\u0010j\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010kJ\u0015\u0010l\u001a\u00020M2\u0006\u0010N\u001a\u00020OH\u0000¢\u0006\u0002\bmJ\u0015\u0010n\u001a\u00020M2\u0006\u0010N\u001a\u00020OH\u0000¢\u0006\u0002\boJ\u0010\u0010p\u001a\u00020M2\u0006\u0010N\u001a\u00020OH\u0002J\r\u0010q\u001a\u00020MH\u0000¢\u0006\u0002\brJ3\u0010s\u001a\u00020t2\u0006\u0010u\u001a\u00020\u00102\u0006\u0010v\u001a\u00020\u00102\b\u0010w\u001a\u0004\u0018\u00010\u00102\b\u0010x\u001a\u0004\u0018\u00010yH\u0000¢\u0006\u0004\bz\u0010{J\u0010\u0010|\u001a\u00020M2\u0006\u0010e\u001a\u00020fH\u0002J\u0015\u0010}\u001a\u00020M2\u0006\u0010=\u001a\u00020\u0004H\u0000¢\u0006\u0002\b~R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u0010X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u0010X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u0010X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u0010X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0014\u0010\u0019\u001a\u00020\u0010X\u0080D¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0014\u0010\u001b\u001a\u00020\u0010X\u0080D¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012R\u0014\u0010\u001d\u001a\u00020\u0010X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0012R\u0014\u0010\u001f\u001a\u00020\u0010X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0012R\u0014\u0010!\u001a\u00020\u0010X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0012R\u0014\u0010#\u001a\u00020\u0010X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0012R\u0014\u0010%\u001a\u00020\u0010X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0012R\u0014\u0010'\u001a\u00020\u0010X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0012R\u0014\u0010)\u001a\u00020\u0010X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0012R\u0014\u0010+\u001a\u00020\u0010X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u0012R\u0014\u0010-\u001a\u00020\u0010X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u0012R\u0014\u0010/\u001a\u00020\u0010X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u0012R\u0014\u00101\u001a\u00020\u0010X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\u0012R\u0014\u00103\u001a\u00020\u0010X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\u0012R\u0014\u00105\u001a\u00020\u0010X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\u0012R\u0014\u00107\u001a\u00020\u0010X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b8\u0010\u0012R\u0014\u00109\u001a\u00020\u0010X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b:\u0010\u0012R\u0014\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00040<X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00040>¢\u0006\b\n\u0000\u001a\u0004\b?\u0010@R\u001a\u0010A\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020C0B0<X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010D\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020C0B0>¢\u0006\b\n\u0000\u001a\u0004\bE\u0010@R\u0011\u0010F\u001a\u00020G8F¢\u0006\u0006\u001a\u0004\bF\u0010HR\u001a\u0010I\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020C0B0<X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010J\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020C0B0>¢\u0006\b\n\u0000\u001a\u0004\bK\u0010@¨\u0006\u0080\u0001"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/InvoiceItemsViewModel;", "Lcom/cccis/cccone/xrfmobile/common/CCCSharedViewModelBase;", "Lorg/koin/core/component/KoinScopeComponent;", "initialState", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/InvoiceItemsModel;", "invoiceDetailViewModel", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/InvoiceDetailViewModel;", "<init>", "(Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/InvoiceItemsModel;Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/InvoiceDetailViewModel;)V", "getInvoiceDetailViewModel", "()Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/InvoiceDetailViewModel;", "scope", "Lorg/koin/core/scope/Scope;", "getScope", "()Lorg/koin/core/scope/Scope;", "navigationTitle", "", "getNavigationTitle", "()Ljava/lang/String;", "receivedPartsConfirmationTitle", "getReceivedPartsConfirmationTitle", "receivedPartsConfirmationSubTitle1", "getReceivedPartsConfirmationSubTitle1", "receivedPartsConfirmationSubTitle2", "getReceivedPartsConfirmationSubTitle2", "finishErrorDialogTitle", "getFinishErrorDialogTitle$parts", "saveAsDraftErrorDialogTitle", "getSaveAsDraftErrorDialogTitle$parts", "finishDialogTitle", "getFinishDialogTitle", "finishDialogMessage", "getFinishDialogMessage", "savingDialogTitle", "getSavingDialogTitle", "savingDialogMessage", "getSavingDialogMessage", "finishLaterPromptTitle", "getFinishLaterPromptTitle", "finishLaterPromptMessage", "getFinishLaterPromptMessage", "varianceDetectedPromptTitle", "getVarianceDetectedPromptTitle", "varianceDetectedPromptMessage", "getVarianceDetectedPromptMessage", "missingPartsPromptTitle", "getMissingPartsPromptTitle", "missingPartsPromptMessage", "getMissingPartsPromptMessage", "emptyReceivedPartsMessage", "getEmptyReceivedPartsMessage", "emptyAllPartsMessage", "getEmptyAllPartsMessage", "emptyFlaggedPartsMessage", "getEmptyFlaggedPartsMessage", "finishNotSupportedTitle", "getFinishNotSupportedTitle", "finishNotSupportedMessage", "getFinishNotSupportedMessage", "_model", "Lkotlinx/coroutines/flow/MutableStateFlow;", "model", "Lkotlinx/coroutines/flow/StateFlow;", "getModel", "()Lkotlinx/coroutines/flow/StateFlow;", "_items", "", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/InvoiceItemViewModel;", FirebaseAnalytics.Param.ITEMS, "getItems", "isFinishAllowed", "", "()Z", "_filteredItems", "filteredItems", "getFilteredItems", "addNewPart", "", "item", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/InvoiceItemModel;", "addNewPart$parts", "finishInvoiceLater", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "finishInvoiceScan", "saveAsDraft", "onShowPrompt", "Lkotlin/Function1;", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/FinishInvoicePromptType;", "(ZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onDeleteInvoiceScan", "onFinishTapped", "onShowSavingDialog", "Lkotlin/Function0;", "onFinishSuccess", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onAddNewPartPressed", "onItemSelected", "(Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/InvoiceItemViewModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "findAssociatedROPart", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/repairOrderItems/RepairOrderPartItemModel;", "onFilterChanged", "filterType", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/InvoiceFilterType;", "onPartDetailDismissed", "onReceiveOrPendingTapped", "onFlaggedChanged", "flagReason", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/PickerItem;", "onInvoiceItemDeleted", "onInvoiceItemDeleted$parts", "onInvoiceItemUpdated", "onInvoiceItemUpdated$parts", "updateStateWithItem", "recalculateTotals", "recalculateTotals$parts", "buildLinkableRepairOrderPartModel", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/orphanItems/LinkableRepairOrderPartsModel;", "orphanedPartType", "orphanedPartNumber", "orphanedPartDescription", "orphanedPartUnitCost", "", "buildLinkableRepairOrderPartModel$parts", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;)Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/orphanItems/LinkableRepairOrderPartsModel;", "applyFilter", "updateModel", "updateModel$parts", "Companion", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InvoiceItemsViewModel extends CCCSharedViewModelBase implements KoinScopeComponent {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final MutableStateFlow<List<InvoiceItemViewModel>> _filteredItems;
    private final MutableStateFlow<List<InvoiceItemViewModel>> _items;
    private final MutableStateFlow<InvoiceItemsModel> _model;
    private final String emptyAllPartsMessage;
    private final String emptyFlaggedPartsMessage;
    private final String emptyReceivedPartsMessage;
    private final StateFlow<List<InvoiceItemViewModel>> filteredItems;
    private final String finishDialogMessage;
    private final String finishDialogTitle;
    private final String finishErrorDialogTitle;
    private final String finishLaterPromptMessage;
    private final String finishLaterPromptTitle;
    private final String finishNotSupportedMessage;
    private final String finishNotSupportedTitle;
    private final InvoiceDetailViewModel invoiceDetailViewModel;
    private final StateFlow<List<InvoiceItemViewModel>> items;
    private final String missingPartsPromptMessage;
    private final String missingPartsPromptTitle;
    private final StateFlow<InvoiceItemsModel> model;
    private final String navigationTitle;
    private final String receivedPartsConfirmationSubTitle1;
    private final String receivedPartsConfirmationSubTitle2;
    private final String receivedPartsConfirmationTitle;
    private final String saveAsDraftErrorDialogTitle;
    private final String savingDialogMessage;
    private final String savingDialogTitle;
    private final String varianceDetectedPromptMessage;
    private final String varianceDetectedPromptTitle;

    /* JADX INFO: compiled from: InvoiceItemsViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[InvoiceFilterType.values().length];
            try {
                iArr[InvoiceFilterType.All.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InvoiceFilterType.Pending.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InvoiceFilterType.Received.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[InvoiceFilterType.Flagged.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewModel$finishInvoiceScan$1, reason: invalid class name */
    /* JADX INFO: compiled from: InvoiceItemsViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewModel", f = "InvoiceItemsViewModel.kt", i = {0, 0, 1, 1, 1, 1}, l = {143, 157}, m = "finishInvoiceScan", n = {"onShowPrompt", "saveAsDraft", "onShowPrompt", "serviceError", "bizLogicEx", "saveAsDraft"}, nl = {146, Token.TEMPLATE_CHARS}, s = {"L$0", "Z$0", "L$0", "L$1", "L$2", "Z$0"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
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
            return InvoiceItemsViewModel.this.finishInvoiceScan(false, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewModel$onAddNewPartPressed$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: InvoiceItemsViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewModel", f = "InvoiceItemsViewModel.kt", i = {0}, l = {224}, m = "onAddNewPartPressed", n = {"referenceDataService"}, nl = {230}, s = {"L$0"}, v = 2)
    static final class C08781 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C08781(Continuation<? super C08781> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InvoiceItemsViewModel.this.onAddNewPartPressed(this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewModel$onItemSelected$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: InvoiceItemsViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewModel", f = "InvoiceItemsViewModel.kt", i = {0, 0}, l = {245}, m = "onItemSelected", n = {"item", "referenceDataService"}, nl = {243}, s = {"L$0", "L$1"}, v = 2)
    static final class C08791 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C08791(Continuation<? super C08791> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InvoiceItemsViewModel.this.onItemSelected(null, this);
        }
    }

    public InvoiceItemsViewModel(InvoiceItemsModel initialState, InvoiceDetailViewModel invoiceDetailViewModel) {
        Scope rootScope;
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        Intrinsics.checkNotNullParameter(invoiceDetailViewModel, "invoiceDetailViewModel");
        this.invoiceDetailViewModel = invoiceDetailViewModel;
        this.navigationTitle = "Confirm Parts";
        this.receivedPartsConfirmationTitle = "You're all set!";
        this.receivedPartsConfirmationSubTitle1 = "You confirmed all pending parts.";
        this.receivedPartsConfirmationSubTitle2 = "Tap finish to complete the invoice.";
        this.finishErrorDialogTitle = "Unable to finish";
        this.saveAsDraftErrorDialogTitle = "Unable to save as draft";
        this.finishDialogTitle = "Finishing invoice...";
        this.finishDialogMessage = "Please wait while we process the invoice.";
        this.savingDialogTitle = "Saving invoice...";
        this.savingDialogMessage = "Please wait while we save the invoice.";
        this.finishLaterPromptTitle = "Finish later?";
        this.finishLaterPromptMessage = "Pending parts remain.  Do you want to save your progress and finish later?";
        this.varianceDetectedPromptTitle = "Variance detected";
        this.varianceDetectedPromptMessage = "There is a variance between parts received and the total invoice amount.  Do you want to edit invoice detail or save as draft to complete on cccone.com?";
        this.missingPartsPromptTitle = "Missing parts";
        this.missingPartsPromptMessage = "At least one part is missing from order.  Finish this invoice later or save as draft to complete on cccone.com?";
        this.emptyReceivedPartsMessage = "No received parts";
        this.emptyAllPartsMessage = "No parts";
        this.emptyFlaggedPartsMessage = "No flagged parts";
        this.finishNotSupportedTitle = "Create draft invoice";
        this.finishNotSupportedMessage = "This invoice is for a non-electronic vendor.  Tap Finish to save the draft, including scan details. Then use cccone.com to complete the invoice.";
        MutableStateFlow<InvoiceItemsModel> MutableStateFlow = StateFlowKt.MutableStateFlow(initialState);
        this._model = MutableStateFlow;
        this.model = FlowKt.asStateFlow(MutableStateFlow);
        List<InvoiceItemModel> items = initialState.getItems();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
        for (final InvoiceItemModel invoiceItemModel : items) {
            InvoiceItemsViewModel invoiceItemsViewModel = this;
            Function0<? extends ParametersHolder> function0 = new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewModel$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return InvoiceItemsViewModel._items$lambda$0$0(invoiceItemModel, this);
                }
            };
            if (invoiceItemsViewModel instanceof KoinScopeComponent) {
                rootScope = invoiceItemsViewModel.getScope();
            } else {
                rootScope = invoiceItemsViewModel.getKoin().getScopeRegistry().getRootScope();
            }
            arrayList.add((InvoiceItemViewModel) rootScope.get(Reflection.getOrCreateKotlinClass(InvoiceItemViewModel.class), null, function0));
        }
        MutableStateFlow<List<InvoiceItemViewModel>> MutableStateFlow2 = StateFlowKt.MutableStateFlow(arrayList);
        this._items = MutableStateFlow2;
        this.items = FlowKt.asStateFlow(MutableStateFlow2);
        MutableStateFlow<List<InvoiceItemViewModel>> MutableStateFlow3 = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this._filteredItems = MutableStateFlow3;
        this.filteredItems = FlowKt.asStateFlow(MutableStateFlow3);
        onFilterChanged(this.model.getValue().getTabs().getSelectedTab().getData());
    }

    public final InvoiceDetailViewModel getInvoiceDetailViewModel() {
        return this.invoiceDetailViewModel;
    }

    @Override // org.koin.core.component.KoinScopeComponent
    public Scope getScope() {
        return this.invoiceDetailViewModel.getScope();
    }

    public final String getNavigationTitle() {
        return this.navigationTitle;
    }

    public final String getReceivedPartsConfirmationTitle() {
        return this.receivedPartsConfirmationTitle;
    }

    public final String getReceivedPartsConfirmationSubTitle1() {
        return this.receivedPartsConfirmationSubTitle1;
    }

    public final String getReceivedPartsConfirmationSubTitle2() {
        return this.receivedPartsConfirmationSubTitle2;
    }

    /* JADX INFO: renamed from: getFinishErrorDialogTitle$parts, reason: from getter */
    public final String getFinishErrorDialogTitle() {
        return this.finishErrorDialogTitle;
    }

    /* JADX INFO: renamed from: getSaveAsDraftErrorDialogTitle$parts, reason: from getter */
    public final String getSaveAsDraftErrorDialogTitle() {
        return this.saveAsDraftErrorDialogTitle;
    }

    public final String getFinishDialogTitle() {
        return this.finishDialogTitle;
    }

    public final String getFinishDialogMessage() {
        return this.finishDialogMessage;
    }

    public final String getSavingDialogTitle() {
        return this.savingDialogTitle;
    }

    public final String getSavingDialogMessage() {
        return this.savingDialogMessage;
    }

    public final String getFinishLaterPromptTitle() {
        return this.finishLaterPromptTitle;
    }

    public final String getFinishLaterPromptMessage() {
        return this.finishLaterPromptMessage;
    }

    public final String getVarianceDetectedPromptTitle() {
        return this.varianceDetectedPromptTitle;
    }

    public final String getVarianceDetectedPromptMessage() {
        return this.varianceDetectedPromptMessage;
    }

    public final String getMissingPartsPromptTitle() {
        return this.missingPartsPromptTitle;
    }

    public final String getMissingPartsPromptMessage() {
        return this.missingPartsPromptMessage;
    }

    public final String getEmptyReceivedPartsMessage() {
        return this.emptyReceivedPartsMessage;
    }

    public final String getEmptyAllPartsMessage() {
        return this.emptyAllPartsMessage;
    }

    public final String getEmptyFlaggedPartsMessage() {
        return this.emptyFlaggedPartsMessage;
    }

    public final String getFinishNotSupportedTitle() {
        return this.finishNotSupportedTitle;
    }

    public final String getFinishNotSupportedMessage() {
        return this.finishNotSupportedMessage;
    }

    public final StateFlow<InvoiceItemsModel> getModel() {
        return this.model;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder _items$lambda$0$0(InvoiceItemModel invoiceItemModel, InvoiceItemsViewModel invoiceItemsViewModel) {
        return ParametersHolderKt.parametersOf(invoiceItemModel, invoiceItemsViewModel);
    }

    public final StateFlow<List<InvoiceItemViewModel>> getItems() {
        return this.items;
    }

    public final boolean isFinishAllowed() {
        VendorModel value = this.invoiceDetailViewModel.getModel().getValue().getVendor().getValue();
        return value != null && value.isElectronicVendor();
    }

    public final StateFlow<List<InvoiceItemViewModel>> getFilteredItems() {
        return this.filteredItems;
    }

    public final void addNewPart$parts(InvoiceItemModel item) {
        Scope rootScope;
        Intrinsics.checkNotNullParameter(item, "item");
        this.model.getValue();
        List mutableList = CollectionsKt.toMutableList((Collection) this.model.getValue().getItems());
        mutableList.add(item);
        this._model.setValue(InvoiceItemsModel.copy$default(this.model.getValue(), mutableList, null, null, false, null, null, null, 122, null));
        MutableStateFlow<List<InvoiceItemViewModel>> mutableStateFlow = this._items;
        List<InvoiceItemModel> items = this._model.getValue().getItems();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
        for (final InvoiceItemModel invoiceItemModel : items) {
            InvoiceItemsViewModel invoiceItemsViewModel = this;
            Function0<? extends ParametersHolder> function0 = new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewModel$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return InvoiceItemsViewModel.addNewPart$lambda$0$0(invoiceItemModel, this);
                }
            };
            if (invoiceItemsViewModel instanceof KoinScopeComponent) {
                rootScope = invoiceItemsViewModel.getScope();
            } else {
                rootScope = invoiceItemsViewModel.getKoin().getScopeRegistry().getRootScope();
            }
            arrayList.add((InvoiceItemViewModel) rootScope.get(Reflection.getOrCreateKotlinClass(InvoiceItemViewModel.class), null, function0));
        }
        mutableStateFlow.setValue(arrayList);
        applyFilter(this.model.getValue().getTabs().getSelectedTab().getData());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder addNewPart$lambda$0$0(InvoiceItemModel invoiceItemModel, InvoiceItemsViewModel invoiceItemsViewModel) {
        return ParametersHolderKt.parametersOf(invoiceItemModel, invoiceItemsViewModel);
    }

    public final Object finishInvoiceLater(Continuation<? super Unit> continuation) throws Exception {
        if (this.model.getValue().getHasMissingParts()) {
            getAnalyticsService().trackEvent(InvoiceAnalyticsEvents.INSTANCE.getFinishLaterMissingParts());
        } else if (this.model.getValue().getHasPendingParts()) {
            getAnalyticsService().trackEvent(InvoiceAnalyticsEvents.INSTANCE.getFinishLaterPendingParts());
        }
        Object objUpdateInvoiceScan$default = InvoiceDetailViewModel.updateInvoiceScan$default(this.invoiceDetailViewModel, null, continuation, 1, null);
        return objUpdateInvoiceScan$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateInvoiceScan$default : Unit.INSTANCE;
    }

    public static /* synthetic */ Object finishInvoiceScan$default(InvoiceItemsViewModel invoiceItemsViewModel, boolean z, Function1 function1, Continuation continuation, int i, Object obj) throws Exception {
        if ((i & 1) != 0) {
            z = false;
        }
        return invoiceItemsViewModel.finishInvoiceScan(z, function1, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0122, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r11, r4, r13) == r1) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object finishInvoiceScan(boolean r11, kotlin.jvm.functions.Function1<? super com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.FinishInvoicePromptType, kotlin.Unit> r12, kotlin.coroutines.Continuation<? super java.lang.Boolean> r13) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewModel.finishInvoiceScan(boolean, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewModel$finishInvoiceScan$3, reason: invalid class name */
    /* JADX INFO: compiled from: InvoiceItemsViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewModel$finishInvoiceScan$3", f = "InvoiceItemsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CCCBusinessLogicException $bizLogicEx;
        final /* synthetic */ Function1<FinishInvoicePromptType, Unit> $onShowPrompt;
        final /* synthetic */ boolean $saveAsDraft;
        int label;
        final /* synthetic */ InvoiceItemsViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass3(Function1<? super FinishInvoicePromptType, Unit> function1, boolean z, InvoiceItemsViewModel invoiceItemsViewModel, CCCBusinessLogicException cCCBusinessLogicException, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$onShowPrompt = function1;
            this.$saveAsDraft = z;
            this.this$0 = invoiceItemsViewModel;
            this.$bizLogicEx = cCCBusinessLogicException;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$onShowPrompt, this.$saveAsDraft, this.this$0, this.$bizLogicEx, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Function1<FinishInvoicePromptType, Unit> function1 = this.$onShowPrompt;
            boolean z = this.$saveAsDraft;
            InvoiceItemsViewModel invoiceItemsViewModel = this.this$0;
            function1.invoke(new FinishInvoicePromptType.FinishError(z ? invoiceItemsViewModel.getSaveAsDraftErrorDialogTitle() : invoiceItemsViewModel.getFinishErrorDialogTitle(), this.$bizLogicEx.getMessage(), this.$bizLogicEx.getCode() == InvoiceScanUpsertOrFinalizeErrorCode.IS_ER_004.getCode() ? "OK" : "CANCEL", this.$bizLogicEx.getCode() != InvoiceScanUpsertOrFinalizeErrorCode.IS_ER_004.getCode(), this.$bizLogicEx.getCode() == InvoiceScanUpsertOrFinalizeErrorCode.IS_ER_012.getCode()));
            return Unit.INSTANCE;
        }
    }

    public final Object onDeleteInvoiceScan(Continuation<? super Unit> continuation) throws Exception {
        Object objOnDeleteInvoiceScan = this.invoiceDetailViewModel.onDeleteInvoiceScan(continuation);
        return objOnDeleteInvoiceScan == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOnDeleteInvoiceScan : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewModel$onFinishTapped$2, reason: invalid class name */
    /* JADX INFO: compiled from: InvoiceItemsViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewModel$onFinishTapped$2", f = "InvoiceItemsViewModel.kt", i = {}, l = {204, 213}, m = "invokeSuspend", n = {}, nl = {205, 214}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $onFinishSuccess;
        final /* synthetic */ Function1<FinishInvoicePromptType, Unit> $onShowPrompt;
        final /* synthetic */ Function0<Unit> $onShowSavingDialog;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(Function1<? super FinishInvoicePromptType, Unit> function1, Function0<Unit> function0, Function0<Unit> function2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$onShowPrompt = function1;
            this.$onShowSavingDialog = function0;
            this.$onFinishSuccess = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return InvoiceItemsViewModel.this.new AnonymousClass2(this.$onShowPrompt, this.$onShowSavingDialog, this.$onFinishSuccess, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x008b, code lost:
        
            if (r6 == r0) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x00b6, code lost:
        
            if (r6 == r0) goto L31;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) throws java.lang.Exception {
            /*
                Method dump skipped, instruction units count: 201
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewModel.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final Object onFinishTapped(Function1<? super FinishInvoicePromptType, Unit> function1, Function0<Unit> function0, Function0<Unit> function2, Continuation<? super Unit> continuation) throws Exception {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass2(function1, function0, function2, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object onAddNewPartPressed(Continuation<? super Unit> continuation) throws Exception {
        C08781 c08781;
        Scope rootScope;
        InvoiceItemsModel value;
        MutableStateFlow<InvoiceItemsModel> mutableStateFlow;
        if (continuation instanceof C08781) {
            c08781 = (C08781) continuation;
            if ((c08781.label & Integer.MIN_VALUE) != 0) {
                c08781.label -= Integer.MIN_VALUE;
            } else {
                c08781 = new C08781(continuation);
            }
        } else {
            c08781 = new C08781(continuation);
        }
        Object objCreateInstance = c08781.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c08781.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objCreateInstance);
            InvoiceItemsViewModel invoiceItemsViewModel = this;
            if (invoiceItemsViewModel instanceof KoinScopeComponent) {
                rootScope = invoiceItemsViewModel.getScope();
            } else {
                rootScope = invoiceItemsViewModel.getKoin().getScopeRegistry().getRootScope();
            }
            ISharedReferenceDataService iSharedReferenceDataService = (ISharedReferenceDataService) rootScope.get(Reflection.getOrCreateKotlinClass(ISharedReferenceDataService.class), null, null);
            MutableStateFlow<InvoiceItemsModel> mutableStateFlow2 = this._model;
            value = this.model.getValue();
            PartDetailModelFactory partDetailModelFactory = new PartDetailModelFactory(iSharedReferenceDataService);
            InvoiceItemModel invoiceItemModel = new InvoiceItemModel((String) null, (Long) null, (Long) null, (Long) null, (Long) null, (Long) null, (Account) null, (String) null, (String) null, (String) null, (String) null, (short) 1, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, (Long) null, (Integer) null, 0.0d, false, (InvoiceScanFlagReason) null, (InvoiceScanItemStatus) null, false, false, false, false, 134215679, (DefaultConstructorMarker) null);
            VendorModel value2 = this.invoiceDetailViewModel.getModel().getValue().getVendor().getValue();
            c08781.L$0 = SpillingKt.nullOutSpilledVariable(iSharedReferenceDataService);
            c08781.L$1 = mutableStateFlow2;
            c08781.L$2 = value;
            c08781.label = 1;
            objCreateInstance = partDetailModelFactory.createInstance(invoiceItemModel, null, value2, c08781);
            if (objCreateInstance == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutableStateFlow = mutableStateFlow2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            InvoiceItemsModel invoiceItemsModel = (InvoiceItemsModel) c08781.L$2;
            mutableStateFlow = (MutableStateFlow) c08781.L$1;
            ResultKt.throwOnFailure(objCreateInstance);
            value = invoiceItemsModel;
        }
        mutableStateFlow.setValue(InvoiceItemsModel.copy$default(value, null, null, (PartDetailModel) objCreateInstance, true, null, null, null, 115, null));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object onItemSelected(InvoiceItemViewModel invoiceItemViewModel, Continuation<? super Unit> continuation) throws Exception {
        C08791 c08791;
        Scope rootScope;
        MutableStateFlow<InvoiceItemsModel> mutableStateFlow;
        InvoiceItemsModel invoiceItemsModel;
        if (continuation instanceof C08791) {
            c08791 = (C08791) continuation;
            if ((c08791.label & Integer.MIN_VALUE) != 0) {
                c08791.label -= Integer.MIN_VALUE;
            } else {
                c08791 = new C08791(continuation);
            }
        } else {
            c08791 = new C08791(continuation);
        }
        Object objCreateInstance = c08791.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c08791.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objCreateInstance);
            if (!this.invoiceDetailViewModel.isElectronicInvoice()) {
                return Unit.INSTANCE;
            }
            InvoiceItemsViewModel invoiceItemsViewModel = this;
            if (invoiceItemsViewModel instanceof KoinScopeComponent) {
                rootScope = invoiceItemsViewModel.getScope();
            } else {
                rootScope = invoiceItemsViewModel.getKoin().getScopeRegistry().getRootScope();
            }
            ISharedReferenceDataService iSharedReferenceDataService = (ISharedReferenceDataService) rootScope.get(Reflection.getOrCreateKotlinClass(ISharedReferenceDataService.class), null, null);
            MutableStateFlow<InvoiceItemsModel> mutableStateFlow2 = this._model;
            InvoiceItemsModel value = this.model.getValue();
            PartDetailModelFactory partDetailModelFactory = new PartDetailModelFactory(iSharedReferenceDataService);
            InvoiceItemModel value2 = invoiceItemViewModel.getModel().getValue();
            RepairOrderPartItemModel repairOrderPartItemModelFindAssociatedROPart = findAssociatedROPart(invoiceItemViewModel);
            VendorModel value3 = this.invoiceDetailViewModel.getModel().getValue().getVendor().getValue();
            c08791.L$0 = SpillingKt.nullOutSpilledVariable(invoiceItemViewModel);
            c08791.L$1 = SpillingKt.nullOutSpilledVariable(iSharedReferenceDataService);
            c08791.L$2 = value;
            c08791.L$3 = mutableStateFlow2;
            c08791.label = 1;
            objCreateInstance = partDetailModelFactory.createInstance(value2, repairOrderPartItemModelFindAssociatedROPart, value3, c08791);
            if (objCreateInstance == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutableStateFlow = mutableStateFlow2;
            invoiceItemsModel = value;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutableStateFlow = (MutableStateFlow) c08791.L$3;
            InvoiceItemsModel invoiceItemsModel2 = (InvoiceItemsModel) c08791.L$2;
            ResultKt.throwOnFailure(objCreateInstance);
            invoiceItemsModel = invoiceItemsModel2;
        }
        mutableStateFlow.setValue(InvoiceItemsModel.copy$default(invoiceItemsModel, null, null, (PartDetailModel) objCreateInstance, false, null, null, null, 115, null));
        return Unit.INSTANCE;
    }

    private final RepairOrderPartItemModel findAssociatedROPart(InvoiceItemViewModel item) {
        Object next;
        Iterator<T> it = this.model.getValue().getRoItems().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.areEqual(((RepairOrderPartItemModel) next).getRepairOrderItemID(), item.getModel().getValue().getRepairOrderItemID())) {
                return (RepairOrderPartItemModel) next;
            }
        }
        next = null;
        return (RepairOrderPartItemModel) next;
    }

    public final void onFilterChanged(InvoiceFilterType filterType) {
        Intrinsics.checkNotNullParameter(filterType, "filterType");
        MutableStateFlow<InvoiceItemsModel> mutableStateFlow = this._model;
        InvoiceItemsModel value = this.model.getValue();
        TabModel tabs = this.model.getValue().getTabs();
        Iterator<T> it = this.model.getValue().getTabs().getItems().iterator();
        while (it.hasNext()) {
            TabItemModel tabItemModel = (TabItemModel) it.next();
            if (tabItemModel.getData() == filterType) {
                mutableStateFlow.setValue(InvoiceItemsModel.copy$default(value, null, null, null, false, null, null, TabModel.copy$default(tabs, null, tabItemModel, 1, null), 63, null));
                applyFilter(filterType);
                return;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final void onPartDetailDismissed() {
        this._model.setValue(InvoiceItemsModel.copy$default(this.model.getValue(), null, null, null, false, null, null, null, 123, null));
    }

    public final void onReceiveOrPendingTapped(InvoiceItemViewModel item) {
        Double amount;
        Double amount2;
        Double amount3;
        Intrinsics.checkNotNullParameter(item, "item");
        item.onReceiveOrPendingTapped();
        try {
            MutableStateFlow<InvoiceItemsModel> mutableStateFlow = this._model;
            InvoiceItemsModel value = mutableStateFlow.getValue();
            Companion companion = INSTANCE;
            List<InvoiceItemModel> items = this.invoiceDetailViewModel.getModel().getValue().getInvoiceItems().getItems();
            ArrayList arrayList = new ArrayList();
            for (Object obj : items) {
                if (((InvoiceItemModel) obj).getStatus() != InvoiceScanItemStatus.Delete) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = arrayList;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList3.add(((InvoiceItemModel) it.next()).toInvoiceScanItem$parts());
            }
            ArrayList arrayList4 = arrayList3;
            CurrencyModel value2 = this.invoiceDetailViewModel.getModel().getValue().getInvoiceTotal().getValue();
            double dDoubleValue = 0.0d;
            double dDoubleValue2 = (value2 == null || (amount3 = value2.getAmount()) == null) ? 0.0d : amount3.doubleValue();
            CurrencyModel value3 = this.invoiceDetailViewModel.getModel().getValue().getFreightAmount().getValue();
            double dDoubleValue3 = (value3 == null || (amount2 = value3.getAmount()) == null) ? 0.0d : amount2.doubleValue();
            CurrencyModel value4 = this.invoiceDetailViewModel.getModel().getValue().getTaxAmount().getValue();
            if (value4 != null && (amount = value4.getAmount()) != null) {
                dDoubleValue = amount.doubleValue();
            }
            mutableStateFlow.setValue(InvoiceItemsModel.copy$default(value, this.invoiceDetailViewModel.getModel().getValue().getInvoiceItems().getItems(), null, null, false, companion.calculateTotals(arrayList4, dDoubleValue2, dDoubleValue3, dDoubleValue), null, null, 110, null));
        } catch (Exception e) {
            TracerKt.getTracerX().traceError("Failed to sync invoice items model", e);
        }
        applyFilter(this.model.getValue().getTabs().getSelectedTab().getData());
    }

    public final void onFlaggedChanged(InvoiceItemViewModel item, PickerItem<String> flagReason) {
        Intrinsics.checkNotNullParameter(item, "item");
        item.onFlaggedChanged(flagReason != null ? flagReason.getValue() : null);
        MutableStateFlow<InvoiceItemsModel> mutableStateFlow = this._model;
        mutableStateFlow.setValue(InvoiceItemsModel.copy$default(mutableStateFlow.getValue(), this.invoiceDetailViewModel.getModel().getValue().getInvoiceItems().getItems(), null, null, false, null, null, null, 126, null));
        applyFilter(this.model.getValue().getTabs().getSelectedTab().getData());
    }

    public final void onInvoiceItemDeleted$parts(InvoiceItemModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        updateStateWithItem(item);
        recalculateTotals$parts();
        applyFilter(this.model.getValue().getTabs().getSelectedTab().getData());
        this.invoiceDetailViewModel.updateInvoiceItem$parts(item);
    }

    public final void onInvoiceItemUpdated$parts(InvoiceItemModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.invoiceDetailViewModel.updateInvoiceItem$parts(item);
        recalculateTotals$parts();
        applyFilter(this.model.getValue().getTabs().getSelectedTab().getData());
    }

    private final void updateStateWithItem(InvoiceItemModel item) {
        List<InvoiceItemModel> items = this._model.getValue().getItems();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
        for (InvoiceItemModel invoiceItemModel : items) {
            if (Intrinsics.areEqual(invoiceItemModel.getId(), item.getId())) {
                invoiceItemModel = item;
            }
            arrayList.add(invoiceItemModel);
        }
        this._model.setValue(InvoiceItemsModel.copy$default(this.model.getValue(), arrayList, null, null, false, null, null, null, 126, null));
    }

    public final void recalculateTotals$parts() {
        Double amount;
        Double amount2;
        Double amount3;
        try {
            MutableStateFlow<InvoiceItemsModel> mutableStateFlow = this._model;
            InvoiceItemsModel value = this.model.getValue();
            Companion companion = INSTANCE;
            List<InvoiceItemViewModel> value2 = this.items.getValue();
            ArrayList arrayList = new ArrayList();
            for (Object obj : value2) {
                if (((InvoiceItemViewModel) obj).getModel().getValue().getStatus() != InvoiceScanItemStatus.Delete) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = arrayList;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList3.add(((InvoiceItemViewModel) it.next()).getModel().getValue().toInvoiceScanItem$parts());
            }
            ArrayList arrayList4 = arrayList3;
            CurrencyModel value3 = this.invoiceDetailViewModel.getModel().getValue().getInvoiceTotal().getValue();
            double dDoubleValue = 0.0d;
            double dDoubleValue2 = (value3 == null || (amount3 = value3.getAmount()) == null) ? 0.0d : amount3.doubleValue();
            CurrencyModel value4 = this.invoiceDetailViewModel.getModel().getValue().getFreightAmount().getValue();
            double dDoubleValue3 = (value4 == null || (amount2 = value4.getAmount()) == null) ? 0.0d : amount2.doubleValue();
            CurrencyModel value5 = this.invoiceDetailViewModel.getModel().getValue().getTaxAmount().getValue();
            if (value5 != null && (amount = value5.getAmount()) != null) {
                dDoubleValue = amount.doubleValue();
            }
            mutableStateFlow.setValue(InvoiceItemsModel.copy$default(value, null, null, null, false, companion.calculateTotals(arrayList4, dDoubleValue2, dDoubleValue3, dDoubleValue), null, null, 111, null));
        } catch (Exception e) {
            TracerKt.getTracerX().traceError("Failed to recalculate totals", e);
        }
    }

    public final LinkableRepairOrderPartsModel buildLinkableRepairOrderPartModel$parts(String orphanedPartType, String orphanedPartNumber, String orphanedPartDescription, Double orphanedPartUnitCost) {
        String strValueOf;
        Intrinsics.checkNotNullParameter(orphanedPartType, "orphanedPartType");
        Intrinsics.checkNotNullParameter(orphanedPartNumber, "orphanedPartNumber");
        List<RepairOrderPartItemModel> roItems = this.model.getValue().getRoItems();
        List<InvoiceItemViewModel> value = this.items.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : roItems) {
            RepairOrderPartItemModel repairOrderPartItemModel = (RepairOrderPartItemModel) obj;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : value) {
                if (((InvoiceItemViewModel) obj2).getModel().getValue().getStatus() != InvoiceScanItemStatus.Delete) {
                    arrayList2.add(obj2);
                }
            }
            ArrayList arrayList3 = arrayList2;
            if (!(arrayList3 instanceof Collection) || !arrayList3.isEmpty()) {
                Iterator it = arrayList3.iterator();
                do {
                    if (it.hasNext()) {
                    }
                } while (!Intrinsics.areEqual(((InvoiceItemViewModel) it.next()).getModel().getValue().getRepairOrderItemID(), repairOrderPartItemModel.getRepairOrderItemID()));
            }
            arrayList.add(obj);
        }
        ArrayList<RepairOrderPartItemModel> arrayList4 = arrayList;
        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
        for (RepairOrderPartItemModel repairOrderPartItemModel2 : arrayList4) {
            Long repairOrderItemID = repairOrderPartItemModel2.getRepairOrderItemID();
            long jLongValue = repairOrderItemID != null ? repairOrderItemID.longValue() : 0L;
            Integer lineNumber = repairOrderPartItemModel2.getLineNumber();
            if (lineNumber == null || (strValueOf = String.valueOf(lineNumber.intValue())) == null) {
                strValueOf = "";
            }
            arrayList5.add(new LinkableRepairOrderPartItemModel(repairOrderPartItemModel2, jLongValue, strValueOf, repairOrderPartItemModel2.getAccount(), repairOrderPartItemModel2.getPartNumber(), repairOrderPartItemModel2.getPartDescription(), repairOrderPartItemModel2.getUnitListPrice(), repairOrderPartItemModel2.getUnitCost()));
        }
        return new LinkableRepairOrderPartsModel(orphanedPartType, orphanedPartNumber, orphanedPartDescription, orphanedPartUnitCost, arrayList5);
    }

    private final void applyFilter(InvoiceFilterType filterType) {
        MutableStateFlow<List<InvoiceItemViewModel>> mutableStateFlow = this._filteredItems;
        List<InvoiceItemViewModel> value = this._items.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : value) {
            if (((InvoiceItemViewModel) obj).getModel().getValue().getStatus() != InvoiceScanItemStatus.Delete) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            InvoiceItemViewModel invoiceItemViewModel = (InvoiceItemViewModel) obj2;
            int i = WhenMappings.$EnumSwitchMapping$0[filterType.ordinal()];
            boolean zIsPending = true;
            if (i != 1) {
                if (i == 2) {
                    zIsPending = invoiceItemViewModel.getModel().getValue().isPending();
                } else if (i == 3) {
                    zIsPending = invoiceItemViewModel.getModel().getValue().isReceived();
                } else {
                    if (i != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    zIsPending = invoiceItemViewModel.getModel().getValue().isFlagged();
                }
            }
            if (zIsPending) {
                arrayList2.add(obj2);
            }
        }
        mutableStateFlow.setValue(arrayList2);
    }

    public final void updateModel$parts(InvoiceItemsModel model) {
        Scope rootScope;
        Intrinsics.checkNotNullParameter(model, "model");
        MutableStateFlow<InvoiceItemsModel> mutableStateFlow = this._model;
        mutableStateFlow.setValue(InvoiceItemsModel.copy$default(mutableStateFlow.getValue(), model.getItems(), model.getRoItems(), null, false, model.getTotalsModel(), null, null, 108, null));
        MutableStateFlow<List<InvoiceItemViewModel>> mutableStateFlow2 = this._items;
        List<InvoiceItemModel> items = model.getItems();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
        for (final InvoiceItemModel invoiceItemModel : items) {
            InvoiceItemsViewModel invoiceItemsViewModel = this;
            Function0<? extends ParametersHolder> function0 = new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewModel$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return InvoiceItemsViewModel.updateModel$lambda$0$0(invoiceItemModel, this);
                }
            };
            if (invoiceItemsViewModel instanceof KoinScopeComponent) {
                rootScope = invoiceItemsViewModel.getScope();
            } else {
                rootScope = invoiceItemsViewModel.getKoin().getScopeRegistry().getRootScope();
            }
            arrayList.add((InvoiceItemViewModel) rootScope.get(Reflection.getOrCreateKotlinClass(InvoiceItemViewModel.class), null, function0));
        }
        mutableStateFlow2.setValue(arrayList);
        applyFilter(this.model.getValue().getTabs().getSelectedTab().getData());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder updateModel$lambda$0$0(InvoiceItemModel invoiceItemModel, InvoiceItemsViewModel invoiceItemsViewModel) {
        return ParametersHolderKt.parametersOf(invoiceItemModel, invoiceItemsViewModel);
    }

    /* JADX INFO: compiled from: InvoiceItemsViewModel.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n¨\u0006\r"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/InvoiceItemsViewModel$Companion;", "", "<init>", "()V", "calculateTotals", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/InvoiceItemsTotalModel;", "invoiceItems", "", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/domainObject/invoiceScan/InvoiceScanItem;", "invoiceTotal", "", "freight", FirebaseAnalytics.Param.TAX, "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final InvoiceItemsTotalModel calculateTotals(List<InvoiceScanItem> invoiceItems, double invoiceTotal, double freight, double tax) {
            Intrinsics.checkNotNullParameter(invoiceItems, "invoiceItems");
            ArrayList arrayList = new ArrayList();
            for (Object obj : invoiceItems) {
                if (((InvoiceScanItem) obj).isReceived()) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            double extendedCost = 0.0d;
            while (it.hasNext()) {
                extendedCost += ((InvoiceScanItem) it.next()).getExtendedCost();
            }
            double d = extendedCost + freight + tax;
            return new InvoiceItemsTotalModel(Double_ExtKt.roundTo(d, 2), Double.valueOf(Double_ExtKt.roundTo(invoiceTotal - d, 2)));
        }
    }
}
