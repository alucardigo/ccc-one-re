package com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request;

import androidx.core.app.NotificationCompat;
import androidx.lifecycle.ViewModelKt;
import com.cccis.cccone.domainObjects.rfcloud.contact.ContactAddress;
import com.cccis.cccone.domainObjects.rfcloud.vehicle.Vehicle;
import com.cccis.cccone.rfmobilex.tlvaluation.TLValuationRequestModuleKt;
import com.cccis.cccone.rfmobilex.tlvaluation.analytics.TLValuationAnalyticsEvent;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TLValuationRequestStatus;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossIdResponse;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.ValuationOutputReport;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.ValuationReportType;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.ValuationResponse;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.VehicleValuationRequest;
import com.cccis.cccone.rfmobilex.tlvaluation.service.ITLValuationReportService;
import com.cccis.cccone.rfmobilex.tlvaluation.service.ITLValuationService;
import com.cccis.cccone.rfmobilex.tlvaluation.util.TLValuationRequestValidator;
import com.cccis.cccone.rfmobilex.tlvaluation.util.UpdateStatusIfValuedResult;
import com.cccis.cccone.rfmobilex.tlvaluation.util.ValuationRequestStatusUpdater;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.claim.TLValuationClaimModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.claim.TLValuationClaimViewModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.detail.TLValuationDetailModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.detail.TLValuationDetailViewModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.TLValuationRefurbishmentsModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.TLValuationRefurbishmentsViewModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.TLValuationConditionCategoryModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.TLValuationConditionCategoryViewModel;
import com.cccis.cccone.rfmobilex.workfilecommon.SharedWorkfileViewModel;
import com.cccis.cccone.rfmobilex.workfilecommon.domainObjects.MandatoryFieldsResponse;
import com.cccis.cccone.rfmobilex.workfilecommon.services.IWorkfileValidationService;
import com.cccis.cccone.rfmobilx.feature.common.IPhotoDownloader;
import com.cccis.cccone.rfmobilx.feature.common.pdf.PDFDocumentModel;
import com.cccis.cccone.rfmobilx.feature.common.pdf.PDFModel;
import com.cccis.cccone.rfmobilx.feature.common.pdf.PDFViewModel;
import com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase;
import com.cccis.cccone.xrfmobile.core.date.DateTime_ExtKt;
import com.cccis.cccone.xrfmobile.core.date.LocalDateTime_ExtKt;
import com.cccis.cccone.xrfmobile.core.exceptions.CCCException;
import com.cccis.cccone.xrfmobile.core.exceptions.ValidationException;
import com.cccis.cccone.xrfmobile.core.io.ISecureFileSystemCache;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.PickerItem;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.RequiredFieldValidationError;
import com.cccis.cccone.xrfmobile.services.attachment.IAttachmentService;
import external.sdk.pendo.io.mozilla.javascript.Context;
import external.sdk.pendo.io.mozilla.javascript.Token;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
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
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlin.time.Instant;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.OverloadMarker;
import kotlinx.datetime.TimeZone;
import kotlinx.datetime.TimeZoneKt__TimeZoneJvmKt;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.context.DefaultContextExtKt;
import org.koin.core.module.Module;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.mp.KoinPlatformTools;

/* JADX INFO: compiled from: TLValuationRequestViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000Ô\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 v2\u00020\u00012\u00020\u0002:\u0001vB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J*\u0010L\u001a\u00020M2\f\u0010N\u001a\b\u0012\u0004\u0012\u00020M0O2\f\u0010P\u001a\b\u0012\u0004\u0012\u00020M0OH\u0086@¢\u0006\u0002\u0010QJ\u000e\u0010R\u001a\u00020MH\u0086@¢\u0006\u0002\u0010SJ\u0016\u0010T\u001a\u00020M2\u0006\u0010U\u001a\u00020GH\u0086@¢\u0006\u0002\u0010VJ\b\u0010W\u001a\u00020MH\u0014J>\u0010X\u001a\u00020M2\f\u0010Y\u001a\b\u0012\u0004\u0012\u00020M0O2\f\u0010Z\u001a\b\u0012\u0004\u0012\u00020M0O2\u0012\u0010[\u001a\u000e\u0012\u0004\u0012\u00020]\u0012\u0004\u0012\u00020M0\\H\u0086@¢\u0006\u0002\u0010^J\u000e\u0010_\u001a\u00020MH\u0094@¢\u0006\u0002\u0010SJ\u0006\u0010`\u001a\u00020MJ\u0006\u0010a\u001a\u00020MJ\u0006\u0010b\u001a\u00020MJ\u0006\u0010c\u001a\u00020MJ\u0018\u0010d\u001a\u0004\u0018\u00010e2\u0006\u0010f\u001a\u00020:H\u0096@¢\u0006\u0002\u0010gJ\u0010\u0010d\u001a\u0004\u0018\u00010eH\u0096@¢\u0006\u0002\u0010SJ\u0015\u0010h\u001a\u00020M2\u0006\u0010i\u001a\u00020jH\u0000¢\u0006\u0002\bkJ\u0015\u0010l\u001a\u00020M2\u0006\u0010i\u001a\u00020mH\u0000¢\u0006\u0002\bnJ\u0015\u0010o\u001a\u00020M2\u0006\u0010i\u001a\u00020pH\u0000¢\u0006\u0002\bqJ\u0015\u0010r\u001a\u00020M2\u0006\u0010i\u001a\u00020sH\u0000¢\u0006\u0002\btJ\u000e\u0010u\u001a\b\u0012\u0004\u0012\u00020]0FH\u0002R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0012\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\f\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u000e\u0010\u001d\u001a\u00020\u001eX\u0082D¢\u0006\u0002\n\u0000R\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001a¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001cR\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010$\u001a\u00020 8F¢\u0006\u0006\u001a\u0004\b%\u0010&R\u000e\u0010'\u001a\u00020(X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010)\u001a\u00020*¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010-\u001a\u00020.¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0011\u00101\u001a\u000202¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0011\u00105\u001a\u000206¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0014\u00109\u001a\u00020:X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u0014\u0010=\u001a\u00020:X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b>\u0010<R\u0014\u0010?\u001a\u00020:X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b@\u0010<R\u0014\u0010A\u001a\u00020:X\u0086D¢\u0006\b\n\u0000\u001a\u0004\bB\u0010<R\u0014\u0010C\u001a\u00020:X\u0086D¢\u0006\b\n\u0000\u001a\u0004\bD\u0010<R\u0019\u0010E\u001a\n\u0012\u0004\u0012\u00020G\u0018\u00010F¢\u0006\b\n\u0000\u001a\u0004\bH\u0010IR\u0014\u0010J\u001a\b\u0012\u0004\u0012\u00020K0FX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006w"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/request/TLValuationRequestViewModel;", "Lcom/cccis/cccone/xrfmobile/common/CCCSharedViewModelBase;", "Lcom/cccis/cccone/rfmobilx/feature/common/IPhotoDownloader;", "initialState", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/request/TLValuationRequestModel;", "<init>", "(Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/request/TLValuationRequestModel;)V", "fileSystemCache", "Lcom/cccis/cccone/xrfmobile/core/io/ISecureFileSystemCache;", "getFileSystemCache", "()Lcom/cccis/cccone/xrfmobile/core/io/ISecureFileSystemCache;", "fileSystemCache$delegate", "Lkotlin/Lazy;", "attachmentService", "Lcom/cccis/cccone/xrfmobile/services/attachment/IAttachmentService;", "getAttachmentService", "()Lcom/cccis/cccone/xrfmobile/services/attachment/IAttachmentService;", "attachmentService$delegate", "tlValuationService", "Lcom/cccis/cccone/rfmobilex/tlvaluation/service/ITLValuationService;", "getTlValuationService", "()Lcom/cccis/cccone/rfmobilex/tlvaluation/service/ITLValuationService;", "tlValuationService$delegate", "_model", "Lkotlinx/coroutines/flow/MutableStateFlow;", "model", "Lkotlinx/coroutines/flow/StateFlow;", "getModel", "()Lkotlinx/coroutines/flow/StateFlow;", "refreshIntervalSec", "", "_isRefreshing", "", "isRefreshing", "lastRefreshTimeStamp", "Lkotlinx/datetime/LocalDateTime;", "canRefresh", "getCanRefresh", "()Z", "module", "Lorg/koin/core/module/Module;", "claimViewModel", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/claim/TLValuationClaimViewModel;", "getClaimViewModel", "()Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/claim/TLValuationClaimViewModel;", "valuationDetailsViewModel", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/detail/TLValuationDetailViewModel;", "getValuationDetailsViewModel", "()Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/detail/TLValuationDetailViewModel;", "vehicleConditionViewModel", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/TLValuationConditionCategoryViewModel;", "getVehicleConditionViewModel", "()Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/TLValuationConditionCategoryViewModel;", "refurbishmentsViewModel", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/refurbishments/TLValuationRefurbishmentsViewModel;", "getRefurbishmentsViewModel", "()Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/refurbishments/TLValuationRefurbishmentsViewModel;", "validationErrorPromptTitle", "", "getValidationErrorPromptTitle", "()Ljava/lang/String;", "vehicleConditionValuationIDPromptMessage", "getVehicleConditionValuationIDPromptMessage", "vehicleConditionLossDatePromptMessage", "getVehicleConditionLossDatePromptMessage", "vehicleConditionStateCodePromptMessage", "getVehicleConditionStateCodePromptMessage", "vehicleConditionVehicleYearPromptMessage", "getVehicleConditionVehicleYearPromptMessage", "pdfs", "", "Lcom/cccis/cccone/rfmobilx/feature/common/pdf/PDFViewModel;", "getPdfs", "()Ljava/util/List;", "requiredSections", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/request/ITLValuationRequestSectionViewModel;", "onSubmitRequest", "", "onSubmitting", "Lkotlin/Function0;", "onSubmitted", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPullToRefresh", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onViewReportTapped", "pdfViewModel", "(Lcom/cccis/cccone/rfmobilx/feature/common/pdf/PDFViewModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onCleared", "onVehicleConditionSelected", "onDownloadingData", "onLoadDataCompleted", "onValidationError", "Lkotlin/Function1;", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/RequiredFieldValidationError;", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onActivated", "onDismissed", "onInsuranceRowSelected", "onValuationDetailsRowSelected", "onRefurbishmentsRowSelected", "downloadPhoto", "", "guid", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onValuationDetailsModelChanged", "value", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/detail/TLValuationDetailModel;", "onValuationDetailsModelChanged$tlvaluation", "onVehicleConditionModelChanged", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/TLValuationConditionCategoryModel;", "onVehicleConditionModelChanged$tlvaluation", "onClaimModelChanged", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/claim/TLValuationClaimModel;", "onClaimModelChanged$tlvaluation", "onRefurbishmentsModelChanged", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/refurbishments/TLValuationRefurbishmentsModel;", "onRefurbishmentsModelChanged$tlvaluation", "validate", "Companion", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TLValuationRequestViewModel extends CCCSharedViewModelBase implements IPhotoDownloader {
    private final MutableStateFlow<Boolean> _isRefreshing;
    private final MutableStateFlow<TLValuationRequestModel> _model;

    /* JADX INFO: renamed from: attachmentService$delegate, reason: from kotlin metadata */
    private final Lazy attachmentService;
    private final TLValuationClaimViewModel claimViewModel;

    /* JADX INFO: renamed from: fileSystemCache$delegate, reason: from kotlin metadata */
    private final Lazy fileSystemCache;
    private final StateFlow<Boolean> isRefreshing;
    private LocalDateTime lastRefreshTimeStamp;
    private final StateFlow<TLValuationRequestModel> model;
    private Module module;
    private final List<PDFViewModel> pdfs;
    private final int refreshIntervalSec;
    private final TLValuationRefurbishmentsViewModel refurbishmentsViewModel;
    private final List<ITLValuationRequestSectionViewModel> requiredSections;

    /* JADX INFO: renamed from: tlValuationService$delegate, reason: from kotlin metadata */
    private final Lazy tlValuationService;
    private final String validationErrorPromptTitle;
    private final TLValuationDetailViewModel valuationDetailsViewModel;
    private final String vehicleConditionLossDatePromptMessage;
    private final String vehicleConditionStateCodePromptMessage;
    private final String vehicleConditionValuationIDPromptMessage;
    private final String vehicleConditionVehicleYearPromptMessage;
    private final TLValuationConditionCategoryViewModel vehicleConditionViewModel;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String savePromptTitle = "Saving changes...";
    private static final String savePromptMessage = "Please wait while we save changes to the workfile.";
    private static final String submitPromptTitle = "Submitting request...";
    private static final String submitPromptMessage = "Please wait while we submit the request.  It may take a few minutes.";
    private static final String submitErrorMessage = "An error occurred submitting request";

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.TLValuationRequestViewModel$onActivated$1, reason: invalid class name */
    /* JADX INFO: compiled from: TLValuationRequestViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.TLValuationRequestViewModel", f = "TLValuationRequestViewModel.kt", i = {}, l = {368, 371, 372, 373, 374}, m = "onActivated", n = {}, nl = {371, 372, 373, 374, 376}, s = {}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TLValuationRequestViewModel.this.onActivated(this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.TLValuationRequestViewModel$onPullToRefresh$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TLValuationRequestViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.TLValuationRequestViewModel", f = "TLValuationRequestViewModel.kt", i = {0, 1, 1, 1}, l = {229, 234}, m = "onPullToRefresh", n = {NotificationCompat.CATEGORY_SERVICE, NotificationCompat.CATEGORY_SERVICE, "valuationResponse", "valuationReportService"}, nl = {230, 239}, s = {"L$0", "L$0", "L$1", "L$2"}, v = 2)
    static final class C09441 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C09441(Continuation<? super C09441> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TLValuationRequestViewModel.this.onPullToRefresh(this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.TLValuationRequestViewModel$onSubmitRequest$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TLValuationRequestViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.TLValuationRequestViewModel", f = "TLValuationRequestViewModel.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6}, l = {129, 134, 154, 157, Context.VERSION_1_8, 195, 213}, m = "onSubmitRequest", n = {"onSubmitting", "onSubmitted", "validationError", "onSubmitting", "onSubmitted", "validationError", "onSubmitting", "onSubmitted", "validationError", "workfileViewModel", "companyCode", "officeId", NotificationCompat.CATEGORY_SERVICE, "onSubmitting", "onSubmitted", "validationError", "workfileViewModel", "companyCode", "officeId", NotificationCompat.CATEGORY_SERVICE, "onSubmitting", "onSubmitted", "validationError", "workfileViewModel", "companyCode", "officeId", NotificationCompat.CATEGORY_SERVICE, "submitResponse", "onSubmitting", "onSubmitted", "validationError", "workfileViewModel", "companyCode", "officeId", NotificationCompat.CATEGORY_SERVICE, "submitResponse", "valuationData", "vehicleValuationRequest", "request", "isReadOnly", "onSubmitting", "onSubmitted", "validationError", "workfileViewModel", "companyCode", "officeId", NotificationCompat.CATEGORY_SERVICE, "submitResponse", "valuationData", "isReadOnly"}, nl = {134, 138, 156, Token.LETEXPR, 181, 198, 216}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "I$0"}, v = 2)
    static final class C09451 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        C09451(Continuation<? super C09451> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TLValuationRequestViewModel.this.onSubmitRequest(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.TLValuationRequestViewModel$onViewReportTapped$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TLValuationRequestViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.TLValuationRequestViewModel", f = "TLValuationRequestViewModel.kt", i = {0, 1, 1, 1, 1, 1}, l = {278, 292}, m = "onViewReportTapped", n = {"pdfViewModel", "pdfViewModel", "valuationData", "vehicleValuationRequest", "vehicleValuationResponse", "request"}, nl = {279, 294}, s = {"L$0", "L$0", "L$1", "L$2", "L$3", "L$4"}, v = 2)
    static final class C09471 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C09471(Continuation<? super C09471> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TLValuationRequestViewModel.this.onViewReportTapped(null, this);
        }
    }

    public final void onDismissed() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TLValuationRequestViewModel(TLValuationRequestModel initialState) {
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        final TLValuationRequestViewModel tLValuationRequestViewModel = this;
        LazyThreadSafetyMode lazyThreadSafetyModeDefaultLazyMode = KoinPlatformTools.INSTANCE.defaultLazyMode();
        ArrayList arrayList = null;
        final Object[] objArr = null == true ? 1 : 0;
        final Object[] objArr2 = null == true ? 1 : 0;
        this.fileSystemCache = LazyKt.lazy(lazyThreadSafetyModeDefaultLazyMode, (Function0) new Function0<ISecureFileSystemCache>() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.TLValuationRequestViewModel$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r3v2, types: [com.cccis.cccone.xrfmobile.core.io.ISecureFileSystemCache, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final ISecureFileSystemCache invoke() {
                Scope rootScope;
                KoinComponent koinComponent = tLValuationRequestViewModel;
                Qualifier qualifier = objArr;
                Function0<? extends ParametersHolder> function0 = objArr2;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(ISecureFileSystemCache.class), qualifier, function0);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyModeDefaultLazyMode2 = KoinPlatformTools.INSTANCE.defaultLazyMode();
        final Object[] objArr3 = null == true ? 1 : 0;
        final Object[] objArr4 = null == true ? 1 : 0;
        this.attachmentService = LazyKt.lazy(lazyThreadSafetyModeDefaultLazyMode2, (Function0) new Function0<IAttachmentService>() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.TLValuationRequestViewModel$special$$inlined$inject$default$2
            /* JADX WARN: Type inference failed for: r3v2, types: [com.cccis.cccone.xrfmobile.services.attachment.IAttachmentService, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final IAttachmentService invoke() {
                Scope rootScope;
                KoinComponent koinComponent = tLValuationRequestViewModel;
                Qualifier qualifier = objArr3;
                Function0<? extends ParametersHolder> function0 = objArr4;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(IAttachmentService.class), qualifier, function0);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyModeDefaultLazyMode3 = KoinPlatformTools.INSTANCE.defaultLazyMode();
        final Object[] objArr5 = null == true ? 1 : 0;
        final Object[] objArr6 = null == true ? 1 : 0;
        this.tlValuationService = LazyKt.lazy(lazyThreadSafetyModeDefaultLazyMode3, (Function0) new Function0<ITLValuationService>() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.TLValuationRequestViewModel$special$$inlined$inject$default$3
            /* JADX WARN: Type inference failed for: r3v2, types: [com.cccis.cccone.rfmobilex.tlvaluation.service.ITLValuationService, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final ITLValuationService invoke() {
                Scope rootScope;
                KoinComponent koinComponent = tLValuationRequestViewModel;
                Qualifier qualifier = objArr5;
                Function0<? extends ParametersHolder> function0 = objArr6;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(ITLValuationService.class), qualifier, function0);
            }
        });
        MutableStateFlow<TLValuationRequestModel> MutableStateFlow = StateFlowKt.MutableStateFlow(initialState);
        this._model = MutableStateFlow;
        this.model = FlowKt.asStateFlow(MutableStateFlow);
        this.refreshIntervalSec = 5;
        MutableStateFlow<Boolean> MutableStateFlow2 = StateFlowKt.MutableStateFlow(false);
        this._isRefreshing = MutableStateFlow2;
        this.isRefreshing = FlowKt.asStateFlow(MutableStateFlow2);
        this.module = TLValuationRequestModuleKt.tlValuationRequestModule(this);
        this.claimViewModel = new TLValuationClaimViewModel(initialState.getClaimInfo(), this);
        this.valuationDetailsViewModel = new TLValuationDetailViewModel(initialState.getValuationDetails(), this);
        this.vehicleConditionViewModel = new TLValuationConditionCategoryViewModel(initialState.getVehicleCondition(), this);
        this.refurbishmentsViewModel = new TLValuationRefurbishmentsViewModel(initialState.getRefurbishments(), this);
        this.validationErrorPromptTitle = "Unable to proceed";
        this.vehicleConditionValuationIDPromptMessage = "A Valuation ID must be selected to review Vehicle Condition. Please review Valuation Details and select a Valuation ID.";
        this.vehicleConditionLossDatePromptMessage = "A Loss Date must be specified to review Vehicle Condition. Please review Insurance Information and specify a Loss Date.";
        this.vehicleConditionStateCodePromptMessage = "A State Code must be specified to review Vehicle Condition. Please review Primary Contact Information and specify a State Code.";
        this.vehicleConditionVehicleYearPromptMessage = "A Vehicle Year must be specified to review Vehicle Condition. Please review Vehicle Information and specify a Vehicle Year.";
        List<PDFModel> pdfs = initialState.getPdfs();
        if (pdfs != null) {
            List<PDFModel> list = pdfs;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(new PDFViewModel((PDFModel) it.next(), getFileSystemCache()));
            }
            arrayList = arrayList2;
        }
        this.pdfs = arrayList;
        this.requiredSections = CollectionsKt.listOf((Object[]) new ITLValuationRequestSectionViewModel[]{this.claimViewModel, this.valuationDetailsViewModel, this.vehicleConditionViewModel});
        DefaultContextExtKt.loadKoinModules(this.module);
    }

    /* JADX INFO: compiled from: TLValuationRequestViewModel.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0014\u0010\f\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0014\u0010\u000e\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/request/TLValuationRequestViewModel$Companion;", "", "<init>", "()V", "savePromptTitle", "", "getSavePromptTitle", "()Ljava/lang/String;", "savePromptMessage", "getSavePromptMessage", "submitPromptTitle", "getSubmitPromptTitle", "submitPromptMessage", "getSubmitPromptMessage", "submitErrorMessage", "getSubmitErrorMessage", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String getSavePromptTitle() {
            return TLValuationRequestViewModel.savePromptTitle;
        }

        public final String getSavePromptMessage() {
            return TLValuationRequestViewModel.savePromptMessage;
        }

        public final String getSubmitPromptTitle() {
            return TLValuationRequestViewModel.submitPromptTitle;
        }

        public final String getSubmitPromptMessage() {
            return TLValuationRequestViewModel.submitPromptMessage;
        }

        public final String getSubmitErrorMessage() {
            return TLValuationRequestViewModel.submitErrorMessage;
        }
    }

    private final ISecureFileSystemCache getFileSystemCache() {
        return (ISecureFileSystemCache) this.fileSystemCache.getValue();
    }

    private final IAttachmentService getAttachmentService() {
        return (IAttachmentService) this.attachmentService.getValue();
    }

    private final ITLValuationService getTlValuationService() {
        return (ITLValuationService) this.tlValuationService.getValue();
    }

    public final StateFlow<TLValuationRequestModel> getModel() {
        return this.model;
    }

    public final StateFlow<Boolean> isRefreshing() {
        return this.isRefreshing;
    }

    public final boolean getCanRefresh() {
        if (this._isRefreshing.getValue().booleanValue()) {
            return false;
        }
        if (this.lastRefreshTimeStamp == null) {
            return true;
        }
        Instant instant$default = TimeZoneKt__TimeZoneJvmKt.toInstant$default(DateTime_ExtKt.now(LocalDateTime.INSTANCE), TimeZone.INSTANCE.currentSystemDefault(), (OverloadMarker) null, 2, (Object) null);
        LocalDateTime localDateTime = this.lastRefreshTimeStamp;
        Intrinsics.checkNotNull(localDateTime);
        long jM13515minusUwyO8pc = instant$default.m13515minusUwyO8pc(TimeZoneKt__TimeZoneJvmKt.toInstant$default(localDateTime, TimeZone.INSTANCE.currentSystemDefault(), (OverloadMarker) null, 2, (Object) null));
        Duration.Companion companion = Duration.INSTANCE;
        return Duration.m13410compareToLRDsOJo(jM13515minusUwyO8pc, DurationKt.toDuration(this.refreshIntervalSec, DurationUnit.SECONDS)) > 0;
    }

    public final TLValuationClaimViewModel getClaimViewModel() {
        return this.claimViewModel;
    }

    public final TLValuationDetailViewModel getValuationDetailsViewModel() {
        return this.valuationDetailsViewModel;
    }

    public final TLValuationConditionCategoryViewModel getVehicleConditionViewModel() {
        return this.vehicleConditionViewModel;
    }

    public final TLValuationRefurbishmentsViewModel getRefurbishmentsViewModel() {
        return this.refurbishmentsViewModel;
    }

    public final String getValidationErrorPromptTitle() {
        return this.validationErrorPromptTitle;
    }

    public final String getVehicleConditionValuationIDPromptMessage() {
        return this.vehicleConditionValuationIDPromptMessage;
    }

    public final String getVehicleConditionLossDatePromptMessage() {
        return this.vehicleConditionLossDatePromptMessage;
    }

    public final String getVehicleConditionStateCodePromptMessage() {
        return this.vehicleConditionStateCodePromptMessage;
    }

    public final String getVehicleConditionVehicleYearPromptMessage() {
        return this.vehicleConditionVehicleYearPromptMessage;
    }

    public final List<PDFViewModel> getPdfs() {
        return this.pdfs;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:39:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:61:0x029f  */
    /* JADX WARN: Code duplicated, block: B:62:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:67:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:70:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:72:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:75:0x0393  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:81:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:84:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:85:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:88:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:89:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:92:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:93:0x03c7  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0173, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r0, r1, r8) == r2) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x038f, code lost:
    
        if (r6.setValuationData(r0, r8) == r2) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x047e, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r0, r1, r8) == r2) goto L96;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object onSubmitRequest(kotlin.jvm.functions.Function0<kotlin.Unit> r49, kotlin.jvm.functions.Function0<kotlin.Unit> r50, kotlin.coroutines.Continuation<? super kotlin.Unit> r51) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 1260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.TLValuationRequestViewModel.onSubmitRequest(kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.TLValuationRequestViewModel$onSubmitRequest$2, reason: invalid class name */
    /* JADX INFO: compiled from: TLValuationRequestViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0001\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.TLValuationRequestViewModel$onSubmitRequest$2", f = "TLValuationRequestViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<?>, Object> {
        final /* synthetic */ RequiredFieldValidationError $validationError;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(RequiredFieldValidationError requiredFieldValidationError, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$validationError = requiredFieldValidationError;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$validationError, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<?> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws ValidationException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            throw new ValidationException(this.$validationError.getValidationMessage(), this.$validationError.getValidationTitle());
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.TLValuationRequestViewModel$onSubmitRequest$3, reason: invalid class name */
    /* JADX INFO: compiled from: TLValuationRequestViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.TLValuationRequestViewModel$onSubmitRequest$3", f = "TLValuationRequestViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $onSubmitting;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(Function0<Unit> function0, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$onSubmitting = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$onSubmitting, continuation);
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
            this.$onSubmitting.invoke();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.TLValuationRequestViewModel$onSubmitRequest$4, reason: invalid class name */
    /* JADX INFO: compiled from: TLValuationRequestViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.TLValuationRequestViewModel$onSubmitRequest$4", f = "TLValuationRequestViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $onSubmitted;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(Function0<Unit> function0, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$onSubmitted = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.$onSubmitted, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$onSubmitted.invoke();
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:52:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:60:0x0140  */
    /* JADX WARN: Code duplicated, block: B:63:0x014c  */
    /* JADX WARN: Code duplicated, block: B:64:0x014e  */
    /* JADX WARN: Code duplicated, block: B:68:0x016c A[Catch: all -> 0x0050, TryCatch #0 {all -> 0x0050, blocks: (B:13:0x003b, B:49:0x00f0, B:53:0x00fd, B:56:0x0136, B:61:0x0142, B:65:0x014f, B:66:0x0166, B:68:0x016c, B:70:0x017e, B:73:0x0186, B:74:0x01b4, B:75:0x01bb, B:76:0x01bc, B:18:0x004c, B:35:0x009d, B:37:0x00a6, B:38:0x00ae, B:40:0x00c2, B:42:0x00ca, B:45:0x00d2, B:39:0x00b3, B:27:0x0068, B:29:0x006f, B:30:0x0077, B:32:0x008b, B:31:0x007c), top: B:81:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x017e A[Catch: all -> 0x0050, TryCatch #0 {all -> 0x0050, blocks: (B:13:0x003b, B:49:0x00f0, B:53:0x00fd, B:56:0x0136, B:61:0x0142, B:65:0x014f, B:66:0x0166, B:68:0x016c, B:70:0x017e, B:73:0x0186, B:74:0x01b4, B:75:0x01bb, B:76:0x01bc, B:18:0x004c, B:35:0x009d, B:37:0x00a6, B:38:0x00ae, B:40:0x00c2, B:42:0x00ca, B:45:0x00d2, B:39:0x00b3, B:27:0x0068, B:29:0x006f, B:30:0x0077, B:32:0x008b, B:31:0x007c), top: B:81:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0184  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:83:0x01b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x0186 A[SYNTHETIC] */
    public final Object onPullToRefresh(Continuation<? super Unit> continuation) throws Exception {
        C09441 c09441;
        Scope rootScope;
        Class<ITLValuationService> cls;
        ITLValuationService iTLValuationService;
        Scope rootScope2;
        Class<ITLValuationReportService> cls2;
        ITLValuationReportService iTLValuationReportService;
        UpdateStatusIfValuedResult updateStatusIfValuedResult;
        boolean z;
        LocalDateTime vehicleValuedDate;
        String str;
        String vehValNumber;
        String str2;
        ArrayList arrayList;
        Iterator<T> it;
        ValuationReportType valuationReportTypeFromType;
        String vrNumber;
        String standardDateString$default;
        if (continuation instanceof C09441) {
            c09441 = (C09441) continuation;
            if ((c09441.label & Integer.MIN_VALUE) != 0) {
                c09441.label -= Integer.MIN_VALUE;
            } else {
                c09441 = new C09441(continuation);
            }
        } else {
            c09441 = new C09441(continuation);
        }
        Object valuationData = c09441.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c09441.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    iTLValuationService = (ITLValuationService) c09441.L$0;
                    ResultKt.throwOnFailure(valuationData);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    iTLValuationReportService = (ITLValuationReportService) c09441.L$2;
                    ResultKt.throwOnFailure(valuationData);
                }
                updateStatusIfValuedResult = (UpdateStatusIfValuedResult) valuationData;
                if (updateStatusIfValuedResult.getValuationRequestStatus() != TLValuationRequestStatus.NotSubmitted) {
                    z = true;
                } else {
                    z = false;
                }
                this.valuationDetailsViewModel.updateReadOnly$tlvaluation(z);
                this.vehicleConditionViewModel.updateReadOnly$tlvaluation(z);
                this.refurbishmentsViewModel.updateReadOnly$tlvaluation(z);
                this.claimViewModel.updateReadOnly$tlvaluation(z);
                MutableStateFlow<TLValuationRequestModel> mutableStateFlow = this._model;
                TLValuationRequestModel value = this.model.getValue();
                boolean z2 = !z;
                TLValuationRequestStatus valuationRequestStatus = updateStatusIfValuedResult.getValuationRequestStatus();
                LocalDateTime vehicleValuedDate2 = updateStatusIfValuedResult.getUpdatedVehicleValuationRequest().getVehicleValuedDate();
                vehicleValuedDate = updateStatusIfValuedResult.getUpdatedVehicleValuationRequest().getVehicleValuedDate();
                if (vehicleValuedDate != null || (standardDateString$default = LocalDateTime_ExtKt.toStandardDateString$default(vehicleValuedDate, false, 1, null)) == null) {
                    str = "-";
                } else {
                    str = standardDateString$default;
                }
                vehValNumber = updateStatusIfValuedResult.getUpdatedVehicleValuationRequest().getVehValNumber();
                if (vehValNumber == null) {
                    str2 = "-";
                } else {
                    str2 = vehValNumber;
                }
                List<ValuationOutputReport> reports = updateStatusIfValuedResult.getReports();
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(reports, 10));
                it = reports.iterator();
                while (it.hasNext()) {
                    valuationReportTypeFromType = ValuationReportType.INSTANCE.fromType(((ValuationOutputReport) it.next()).getReportType());
                    if (valuationReportTypeFromType != null) {
                        throw new CCCException("ReportType is null for valuation request", null, 2, null);
                    }
                    vrNumber = updateStatusIfValuedResult.getVrNumber();
                    if (vrNumber == null) {
                        vrNumber = "";
                    }
                    arrayList.add(new PDFModel(iTLValuationReportService.generateReportCacheKey(vrNumber, valuationReportTypeFromType), valuationReportTypeFromType.name(), valuationReportTypeFromType.getDisplayName() + ".pdf", (PDFDocumentModel) null, 8, (DefaultConstructorMarker) null));
                }
                mutableStateFlow.setValue(value.copy((7935 & 1) != 0 ? value.workfileId : 0L, (7935 & 2) != 0 ? value.pdfs : arrayList, (7935 & 4) != 0 ? value.vehicleOwner : null, (7935 & 8) != 0 ? value.requestNumber : str2, (7935 & 16) != 0 ? value.status : valuationRequestStatus, (7935 & 32) != 0 ? value.valuationDate : vehicleValuedDate2, (7935 & 64) != 0 ? value.valuationDateFormatted : str, (7935 & 128) != 0 ? value.isSubmitButtonVisible : z2, (7935 & 256) != 0 ? value.isSubmitButtonEnabled : false, (7935 & 512) != 0 ? value.claimInfo : this.claimViewModel.getModel().getValue(), (7935 & 1024) != 0 ? value.valuationDetails : this.valuationDetailsViewModel.getModel().getValue(), (7935 & 2048) != 0 ? value.vehicleCondition : this.vehicleConditionViewModel.getModel().getValue(), (7935 & 4096) != 0 ? value.refurbishments : this.refurbishmentsViewModel.getModel().getValue()));
                this._isRefreshing.setValue(Boxing.boxBoolean(false));
                this.lastRefreshTimeStamp = DateTime_ExtKt.now(LocalDateTime.INSTANCE);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(valuationData);
            if (!getCanRefresh()) {
                return Unit.INSTANCE;
            }
            this._isRefreshing.setValue(Boxing.boxBoolean(true));
            TLValuationRequestViewModel tLValuationRequestViewModel = this;
            if (tLValuationRequestViewModel instanceof KoinScopeComponent) {
                rootScope = ((KoinScopeComponent) tLValuationRequestViewModel).getScope();
                cls = ITLValuationService.class;
            } else {
                rootScope = tLValuationRequestViewModel.getKoin().getScopeRegistry().getRootScope();
                cls = ITLValuationService.class;
            }
            iTLValuationService = (ITLValuationService) rootScope.get(Reflection.getOrCreateKotlinClass(cls), null, null);
            c09441.L$0 = iTLValuationService;
            c09441.label = 1;
            valuationData = iTLValuationService.getValuationData(c09441);
            if (valuationData == coroutine_suspended) {
            }
            return coroutine_suspended;
            ValuationResponse valuationResponse = (ValuationResponse) valuationData;
            TLValuationRequestViewModel tLValuationRequestViewModel2 = this;
            if (tLValuationRequestViewModel2 instanceof KoinScopeComponent) {
                rootScope2 = ((KoinScopeComponent) tLValuationRequestViewModel2).getScope();
                cls2 = ITLValuationReportService.class;
            } else {
                rootScope2 = tLValuationRequestViewModel2.getKoin().getScopeRegistry().getRootScope();
                cls2 = ITLValuationReportService.class;
            }
            ITLValuationReportService iTLValuationReportService2 = (ITLValuationReportService) rootScope2.get(Reflection.getOrCreateKotlinClass(cls2), null, null);
            if ((valuationResponse != null ? valuationResponse.getVehicleValuationRequest() : null) != null) {
                ValuationRequestStatusUpdater valuationRequestStatusUpdater = ValuationRequestStatusUpdater.INSTANCE;
                VehicleValuationRequest vehicleValuationRequest = valuationResponse.getVehicleValuationRequest();
                c09441.L$0 = SpillingKt.nullOutSpilledVariable(iTLValuationService);
                c09441.L$1 = SpillingKt.nullOutSpilledVariable(valuationResponse);
                c09441.L$2 = iTLValuationReportService2;
                c09441.label = 2;
                valuationData = valuationRequestStatusUpdater.updateStatusIfValued(iTLValuationService, vehicleValuationRequest, c09441);
                if (valuationData != coroutine_suspended) {
                    iTLValuationReportService = iTLValuationReportService2;
                    updateStatusIfValuedResult = (UpdateStatusIfValuedResult) valuationData;
                    if (updateStatusIfValuedResult.getValuationRequestStatus() != TLValuationRequestStatus.NotSubmitted) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.valuationDetailsViewModel.updateReadOnly$tlvaluation(z);
                    this.vehicleConditionViewModel.updateReadOnly$tlvaluation(z);
                    this.refurbishmentsViewModel.updateReadOnly$tlvaluation(z);
                    this.claimViewModel.updateReadOnly$tlvaluation(z);
                    MutableStateFlow<TLValuationRequestModel> mutableStateFlow2 = this._model;
                    TLValuationRequestModel value2 = this.model.getValue();
                    boolean z3 = !z;
                    TLValuationRequestStatus valuationRequestStatus2 = updateStatusIfValuedResult.getValuationRequestStatus();
                    LocalDateTime vehicleValuedDate3 = updateStatusIfValuedResult.getUpdatedVehicleValuationRequest().getVehicleValuedDate();
                    vehicleValuedDate = updateStatusIfValuedResult.getUpdatedVehicleValuationRequest().getVehicleValuedDate();
                    if (vehicleValuedDate != null) {
                        str = "-";
                    } else {
                        str = "-";
                    }
                    vehValNumber = updateStatusIfValuedResult.getUpdatedVehicleValuationRequest().getVehValNumber();
                    if (vehValNumber == null) {
                        str2 = "-";
                    } else {
                        str2 = vehValNumber;
                    }
                    List<ValuationOutputReport> reports2 = updateStatusIfValuedResult.getReports();
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(reports2, 10));
                    it = reports2.iterator();
                    while (it.hasNext()) {
                        valuationReportTypeFromType = ValuationReportType.INSTANCE.fromType(((ValuationOutputReport) it.next()).getReportType());
                        if (valuationReportTypeFromType != null) {
                            throw new CCCException("ReportType is null for valuation request", null, 2, null);
                        }
                        vrNumber = updateStatusIfValuedResult.getVrNumber();
                        if (vrNumber == null) {
                            vrNumber = "";
                        }
                        arrayList.add(new PDFModel(iTLValuationReportService.generateReportCacheKey(vrNumber, valuationReportTypeFromType), valuationReportTypeFromType.name(), valuationReportTypeFromType.getDisplayName() + ".pdf", (PDFDocumentModel) null, 8, (DefaultConstructorMarker) null));
                    }
                    mutableStateFlow2.setValue(value2.copy((7935 & 1) != 0 ? value2.workfileId : 0L, (7935 & 2) != 0 ? value2.pdfs : arrayList, (7935 & 4) != 0 ? value2.vehicleOwner : null, (7935 & 8) != 0 ? value2.requestNumber : str2, (7935 & 16) != 0 ? value2.status : valuationRequestStatus2, (7935 & 32) != 0 ? value2.valuationDate : vehicleValuedDate3, (7935 & 64) != 0 ? value2.valuationDateFormatted : str, (7935 & 128) != 0 ? value2.isSubmitButtonVisible : z3, (7935 & 256) != 0 ? value2.isSubmitButtonEnabled : false, (7935 & 512) != 0 ? value2.claimInfo : this.claimViewModel.getModel().getValue(), (7935 & 1024) != 0 ? value2.valuationDetails : this.valuationDetailsViewModel.getModel().getValue(), (7935 & 2048) != 0 ? value2.vehicleCondition : this.vehicleConditionViewModel.getModel().getValue(), (7935 & 4096) != 0 ? value2.refurbishments : this.refurbishmentsViewModel.getModel().getValue()));
                }
                return coroutine_suspended;
            }
            this._isRefreshing.setValue(Boxing.boxBoolean(false));
            this.lastRefreshTimeStamp = DateTime_ExtKt.now(LocalDateTime.INSTANCE);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            this._isRefreshing.setValue(Boxing.boxBoolean(false));
            this.lastRefreshTimeStamp = DateTime_ExtKt.now(LocalDateTime.INSTANCE);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00f3, code lost:
    
        if (r2.setValuationData(r8, r1) == r3) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object onViewReportTapped(com.cccis.cccone.rfmobilx.feature.common.pdf.PDFViewModel r19, kotlin.coroutines.Continuation<? super kotlin.Unit> r20) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.TLValuationRequestViewModel.onViewReportTapped(com.cccis.cccone.rfmobilx.feature.common.pdf.PDFViewModel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase, androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        DefaultContextExtKt.unloadKoinModules(this.module);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.TLValuationRequestViewModel$onVehicleConditionSelected$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TLValuationRequestViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.TLValuationRequestViewModel$onVehicleConditionSelected$2", f = "TLValuationRequestViewModel.kt", i = {0, 0, 0, 0, 0}, l = {360}, m = "invokeSuspend", n = {"valuationOffice", "lossDate", "workfileViewModel", "stateCode", "vehicleYear"}, nl = {363}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"}, v = 2)
    static final class C09462 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $onDownloadingData;
        final /* synthetic */ Function0<Unit> $onLoadDataCompleted;
        final /* synthetic */ Function1<RequiredFieldValidationError, Unit> $onValidationError;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C09462(Function0<Unit> function0, Function0<Unit> function1, Function1<? super RequiredFieldValidationError, Unit> function2, Continuation<? super C09462> continuation) {
            super(2, continuation);
            this.$onDownloadingData = function0;
            this.$onLoadDataCompleted = function1;
            this.$onValidationError = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TLValuationRequestViewModel.this.new C09462(this.$onDownloadingData, this.$onLoadDataCompleted, this.$onValidationError, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C09462) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Scope rootScope;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PickerItem<TotalLossIdResponse> selectedItem = TLValuationRequestViewModel.this.getModel().getValue().getValuationDetails().getValuationUserId().getSelectedItem();
                TotalLossIdResponse value = selectedItem != null ? selectedItem.getValue() : null;
                TLValuationRequestViewModel tLValuationRequestViewModel = TLValuationRequestViewModel.this;
                if (value == null) {
                    BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(tLValuationRequestViewModel), null, null, new AnonymousClass1(this.$onValidationError, TLValuationRequestViewModel.this, null), 3, null);
                    return Unit.INSTANCE;
                }
                LocalDateTime value2 = tLValuationRequestViewModel.getModel().getValue().getClaimInfo().getLossDate().getValue();
                TLValuationRequestViewModel tLValuationRequestViewModel2 = TLValuationRequestViewModel.this;
                if (value2 == null) {
                    BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(tLValuationRequestViewModel2), null, null, new C01152(this.$onValidationError, TLValuationRequestViewModel.this, null), 3, null);
                    return Unit.INSTANCE;
                }
                TLValuationRequestViewModel tLValuationRequestViewModel3 = tLValuationRequestViewModel2;
                if (tLValuationRequestViewModel3 instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) tLValuationRequestViewModel3).getScope();
                } else {
                    rootScope = tLValuationRequestViewModel3.getKoin().getScopeRegistry().getRootScope();
                }
                SharedWorkfileViewModel sharedWorkfileViewModel = (SharedWorkfileViewModel) rootScope.get(Reflection.getOrCreateKotlinClass(SharedWorkfileViewModel.class), null, null);
                ContactAddress primaryAddress = sharedWorkfileViewModel.getModel().getValue().getPrimaryContact().getPrimaryAddress();
                String stateCode = primaryAddress != null ? primaryAddress.getStateCode() : null;
                if (stateCode == null) {
                    BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(TLValuationRequestViewModel.this), null, null, new AnonymousClass3(this.$onValidationError, TLValuationRequestViewModel.this, null), 3, null);
                    return Unit.INSTANCE;
                }
                Vehicle vehicle = sharedWorkfileViewModel.getModel().getValue().getVehicle();
                Integer year = vehicle != null ? vehicle.getYear() : null;
                TLValuationRequestViewModel tLValuationRequestViewModel4 = TLValuationRequestViewModel.this;
                if (year == null) {
                    BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(tLValuationRequestViewModel4), null, null, new AnonymousClass4(this.$onValidationError, TLValuationRequestViewModel.this, null), 3, null);
                    return Unit.INSTANCE;
                }
                if (!tLValuationRequestViewModel4.getVehicleConditionViewModel().isConditionConfigurationLoaded$tlvaluation()) {
                    this.$onDownloadingData.invoke();
                    this.L$0 = SpillingKt.nullOutSpilledVariable(value);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(value2);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(sharedWorkfileViewModel);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(stateCode);
                    this.L$4 = SpillingKt.nullOutSpilledVariable(year);
                    this.label = 1;
                    if (TLValuationRequestViewModel.this.getVehicleConditionViewModel().loadConditionConfiguration$tlvaluation(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            TLValuationRequestViewModel.this.getAnalyticsService().trackEvent("Workfile", TLValuationAnalyticsEvent.CONDITIONS.getAction());
            this.$onLoadDataCompleted.invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.TLValuationRequestViewModel$onVehicleConditionSelected$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: TLValuationRequestViewModel.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.TLValuationRequestViewModel$onVehicleConditionSelected$2$1", f = "TLValuationRequestViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Function1<RequiredFieldValidationError, Unit> $onValidationError;
            int label;
            final /* synthetic */ TLValuationRequestViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass1(Function1<? super RequiredFieldValidationError, Unit> function1, TLValuationRequestViewModel tLValuationRequestViewModel, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$onValidationError = function1;
                this.this$0 = tLValuationRequestViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$onValidationError, this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$onValidationError.invoke(new RequiredFieldValidationError(this.this$0.getVehicleConditionValuationIDPromptMessage(), this.this$0.getValidationErrorPromptTitle()));
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.TLValuationRequestViewModel$onVehicleConditionSelected$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: TLValuationRequestViewModel.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.TLValuationRequestViewModel$onVehicleConditionSelected$2$2", f = "TLValuationRequestViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        static final class C01152 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Function1<RequiredFieldValidationError, Unit> $onValidationError;
            int label;
            final /* synthetic */ TLValuationRequestViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C01152(Function1<? super RequiredFieldValidationError, Unit> function1, TLValuationRequestViewModel tLValuationRequestViewModel, Continuation<? super C01152> continuation) {
                super(2, continuation);
                this.$onValidationError = function1;
                this.this$0 = tLValuationRequestViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C01152(this.$onValidationError, this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C01152) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$onValidationError.invoke(new RequiredFieldValidationError(this.this$0.getVehicleConditionLossDatePromptMessage(), this.this$0.getValidationErrorPromptTitle()));
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.TLValuationRequestViewModel$onVehicleConditionSelected$2$3, reason: invalid class name */
        /* JADX INFO: compiled from: TLValuationRequestViewModel.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.TLValuationRequestViewModel$onVehicleConditionSelected$2$3", f = "TLValuationRequestViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Function1<RequiredFieldValidationError, Unit> $onValidationError;
            int label;
            final /* synthetic */ TLValuationRequestViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass3(Function1<? super RequiredFieldValidationError, Unit> function1, TLValuationRequestViewModel tLValuationRequestViewModel, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.$onValidationError = function1;
                this.this$0 = tLValuationRequestViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass3(this.$onValidationError, this.this$0, continuation);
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
                this.$onValidationError.invoke(new RequiredFieldValidationError(this.this$0.getVehicleConditionStateCodePromptMessage(), this.this$0.getValidationErrorPromptTitle()));
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.TLValuationRequestViewModel$onVehicleConditionSelected$2$4, reason: invalid class name */
        /* JADX INFO: compiled from: TLValuationRequestViewModel.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.TLValuationRequestViewModel$onVehicleConditionSelected$2$4", f = "TLValuationRequestViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Function1<RequiredFieldValidationError, Unit> $onValidationError;
            int label;
            final /* synthetic */ TLValuationRequestViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass4(Function1<? super RequiredFieldValidationError, Unit> function1, TLValuationRequestViewModel tLValuationRequestViewModel, Continuation<? super AnonymousClass4> continuation) {
                super(2, continuation);
                this.$onValidationError = function1;
                this.this$0 = tLValuationRequestViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass4(this.$onValidationError, this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$onValidationError.invoke(new RequiredFieldValidationError(this.this$0.getVehicleConditionVehicleYearPromptMessage(), this.this$0.getValidationErrorPromptTitle()));
                return Unit.INSTANCE;
            }
        }
    }

    public final Object onVehicleConditionSelected(Function0<Unit> function0, Function0<Unit> function1, Function1<? super RequiredFieldValidationError, Unit> function2, Continuation<? super Unit> continuation) throws Exception {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new C09462(function0, function1, function2, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0074  */
    /* JADX WARN: Code duplicated, block: B:34:0x007f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0087, code lost:
    
        if (r1.activate(r2) == r3) goto L36;
     */
    @Override // com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected java.lang.Object onActivated(kotlin.coroutines.Continuation<? super kotlin.Unit> r28) {
        /*
            Method dump skipped, instruction units count: 228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.TLValuationRequestViewModel.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void onInsuranceRowSelected() {
        getAnalyticsService().trackEvent("Workfile", TLValuationAnalyticsEvent.INSURANCE.getAction());
    }

    public final void onValuationDetailsRowSelected() {
        getAnalyticsService().trackEvent("Workfile", TLValuationAnalyticsEvent.DETAILS.getAction());
    }

    public final void onRefurbishmentsRowSelected() {
        getAnalyticsService().trackEvent("Workfile", TLValuationAnalyticsEvent.REFURBS.getAction());
    }

    @Override // com.cccis.cccone.rfmobilx.feature.common.IPhotoDownloader
    public Object downloadPhoto(String str, Continuation<? super byte[]> continuation) throws Exception {
        return getAttachmentService().downloadBitmap(str, true, continuation);
    }

    @Override // com.cccis.cccone.rfmobilx.feature.common.IPhotoDownloader
    public Object downloadPhoto(Continuation<? super byte[]> continuation) throws Exception {
        String primaryPhotoGuid = this.model.getValue().getVehicleOwner().getPrimaryPhotoGuid();
        if (primaryPhotoGuid != null) {
            return getAttachmentService().downloadBitmap(primaryPhotoGuid, true, continuation);
        }
        return null;
    }

    public final void onValuationDetailsModelChanged$tlvaluation(TLValuationDetailModel value) {
        Intrinsics.checkNotNullParameter(value, "value");
        MutableStateFlow<TLValuationRequestModel> mutableStateFlow = this._model;
        TLValuationRequestModel value2 = this.model.getValue();
        List<ITLValuationRequestSectionViewModel> list = this.requiredSections;
        boolean z = true;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (!((ITLValuationRequestSectionViewModel) it.next()).isCompleted()) {
                    z = false;
                    break;
                }
            }
        }
        mutableStateFlow.setValue(value2.copy((7935 & 1) != 0 ? value2.workfileId : 0L, (7935 & 2) != 0 ? value2.pdfs : null, (7935 & 4) != 0 ? value2.vehicleOwner : null, (7935 & 8) != 0 ? value2.requestNumber : null, (7935 & 16) != 0 ? value2.status : null, (7935 & 32) != 0 ? value2.valuationDate : null, (7935 & 64) != 0 ? value2.valuationDateFormatted : null, (7935 & 128) != 0 ? value2.isSubmitButtonVisible : false, (7935 & 256) != 0 ? value2.isSubmitButtonEnabled : z, (7935 & 512) != 0 ? value2.claimInfo : null, (7935 & 1024) != 0 ? value2.valuationDetails : value, (7935 & 2048) != 0 ? value2.vehicleCondition : null, (7935 & 4096) != 0 ? value2.refurbishments : null));
    }

    public final void onVehicleConditionModelChanged$tlvaluation(TLValuationConditionCategoryModel value) {
        Intrinsics.checkNotNullParameter(value, "value");
        MutableStateFlow<TLValuationRequestModel> mutableStateFlow = this._model;
        TLValuationRequestModel value2 = this.model.getValue();
        List<ITLValuationRequestSectionViewModel> list = this.requiredSections;
        boolean z = true;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (!((ITLValuationRequestSectionViewModel) it.next()).isCompleted()) {
                    z = false;
                    break;
                }
            }
        }
        mutableStateFlow.setValue(value2.copy((7935 & 1) != 0 ? value2.workfileId : 0L, (7935 & 2) != 0 ? value2.pdfs : null, (7935 & 4) != 0 ? value2.vehicleOwner : null, (7935 & 8) != 0 ? value2.requestNumber : null, (7935 & 16) != 0 ? value2.status : null, (7935 & 32) != 0 ? value2.valuationDate : null, (7935 & 64) != 0 ? value2.valuationDateFormatted : null, (7935 & 128) != 0 ? value2.isSubmitButtonVisible : false, (7935 & 256) != 0 ? value2.isSubmitButtonEnabled : z, (7935 & 512) != 0 ? value2.claimInfo : null, (7935 & 1024) != 0 ? value2.valuationDetails : null, (7935 & 2048) != 0 ? value2.vehicleCondition : value, (7935 & 4096) != 0 ? value2.refurbishments : null));
    }

    public final void onClaimModelChanged$tlvaluation(TLValuationClaimModel value) {
        Intrinsics.checkNotNullParameter(value, "value");
        MutableStateFlow<TLValuationRequestModel> mutableStateFlow = this._model;
        TLValuationRequestModel value2 = this.model.getValue();
        List<ITLValuationRequestSectionViewModel> list = this.requiredSections;
        boolean z = true;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (!((ITLValuationRequestSectionViewModel) it.next()).isCompleted()) {
                    z = false;
                    break;
                }
            }
        }
        mutableStateFlow.setValue(value2.copy((7935 & 1) != 0 ? value2.workfileId : 0L, (7935 & 2) != 0 ? value2.pdfs : null, (7935 & 4) != 0 ? value2.vehicleOwner : null, (7935 & 8) != 0 ? value2.requestNumber : null, (7935 & 16) != 0 ? value2.status : null, (7935 & 32) != 0 ? value2.valuationDate : null, (7935 & 64) != 0 ? value2.valuationDateFormatted : null, (7935 & 128) != 0 ? value2.isSubmitButtonVisible : false, (7935 & 256) != 0 ? value2.isSubmitButtonEnabled : z, (7935 & 512) != 0 ? value2.claimInfo : value, (7935 & 1024) != 0 ? value2.valuationDetails : null, (7935 & 2048) != 0 ? value2.vehicleCondition : null, (7935 & 4096) != 0 ? value2.refurbishments : null));
    }

    public final void onRefurbishmentsModelChanged$tlvaluation(TLValuationRefurbishmentsModel value) {
        Intrinsics.checkNotNullParameter(value, "value");
        MutableStateFlow<TLValuationRequestModel> mutableStateFlow = this._model;
        TLValuationRequestModel value2 = this.model.getValue();
        List<ITLValuationRequestSectionViewModel> list = this.requiredSections;
        boolean z = true;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (!((ITLValuationRequestSectionViewModel) it.next()).isCompleted()) {
                    z = false;
                    break;
                }
            }
        }
        mutableStateFlow.setValue(value2.copy((7935 & 1) != 0 ? value2.workfileId : 0L, (7935 & 2) != 0 ? value2.pdfs : null, (7935 & 4) != 0 ? value2.vehicleOwner : null, (7935 & 8) != 0 ? value2.requestNumber : null, (7935 & 16) != 0 ? value2.status : null, (7935 & 32) != 0 ? value2.valuationDate : null, (7935 & 64) != 0 ? value2.valuationDateFormatted : null, (7935 & 128) != 0 ? value2.isSubmitButtonVisible : false, (7935 & 256) != 0 ? value2.isSubmitButtonEnabled : z, (7935 & 512) != 0 ? value2.claimInfo : null, (7935 & 1024) != 0 ? value2.valuationDetails : null, (7935 & 2048) != 0 ? value2.vehicleCondition : null, (7935 & 4096) != 0 ? value2.refurbishments : value));
    }

    private final List<RequiredFieldValidationError> validate() throws CCCException {
        Scope rootScope;
        Scope rootScope2;
        TLValuationRequestViewModel tLValuationRequestViewModel = this;
        boolean z = tLValuationRequestViewModel instanceof KoinScopeComponent;
        if (z) {
            rootScope = ((KoinScopeComponent) tLValuationRequestViewModel).getScope();
        } else {
            rootScope = tLValuationRequestViewModel.getKoin().getScopeRegistry().getRootScope();
        }
        MandatoryFieldsResponse cachedResponse = ((IWorkfileValidationService) rootScope.get(Reflection.getOrCreateKotlinClass(IWorkfileValidationService.class), null, null)).getCachedResponse();
        if (cachedResponse == null) {
            throw new CCCException("Missing cached mandatory fields", null, 2, null);
        }
        if (z) {
            rootScope2 = ((KoinScopeComponent) tLValuationRequestViewModel).getScope();
        } else {
            rootScope2 = tLValuationRequestViewModel.getKoin().getScopeRegistry().getRootScope();
        }
        return new TLValuationRequestValidator(((SharedWorkfileViewModel) rootScope2.get(Reflection.getOrCreateKotlinClass(SharedWorkfileViewModel.class), null, null)).getModel().getValue(), this.model.getValue(), cachedResponse.getValuationMandatoryFields()).validate();
    }
}
