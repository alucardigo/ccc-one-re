package com.cccis.cccone.views.workFile.areas.estimate;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.cccis.cccone.p002domainobjects.Estimate;
import com.cccis.cccone.p002domainobjects.EstimateLineItem;
import com.cccis.cccone.p002domainobjects.EstimateTotals;
import com.cccis.cccone.services.workfile.EstimateError;
import com.cccis.cccone.services.workfile.EstimateResult;
import com.cccis.cccone.services.workfile.GlobalErrors;
import com.cccis.cccone.services.workfile.IEstimateController;
import com.cccis.cccone.services.workfile.WorkfileErrorKt;
import com.cccis.cccone.views.workFile.areas.estimate.lines.EstimateFooterViewModel;
import com.cccis.cccone.views.workFile.areas.estimate.lines.EstimateLineHeaderViewModel;
import com.cccis.cccone.views.workFile.areas.estimate.lines.EstimateLineValueFormatter;
import com.cccis.cccone.views.workFile.areas.estimate.lines.EstimateLineViewModel;
import com.cccis.cccone.views.workFile.areas.estimate.lines.IEstimateLineValueFormatter;
import com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel;
import com.cccis.framework.core.android.objectModel.IDisposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: EstimateViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001]B\u001b\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010I\u001a\u00020JH\u0096@¢\u0006\u0002\u0010KJ\u0016\u0010L\u001a\b\u0012\u0004\u0012\u00020\u001e0M2\u0006\u0010N\u001a\u00020\u0017H\u0002J\u001c\u0010O\u001a\b\u0012\u0004\u0012\u00020\u001e0M2\f\u0010P\u001a\b\u0012\u0004\u0012\u00020\u001e0MH\u0002J\u0010\u0010Q\u001a\u00020R2\u0006\u0010S\u001a\u00020TH\u0002J \u0010U\u001a\u00020R2\b\u0010N\u001a\u0004\u0018\u00010\u00172\f\u0010P\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0002J\b\u0010V\u001a\u00020RH\u0014J\b\u0010X\u001a\u00020:H\u0016J\b\u0010Y\u001a\u00020RH\u0016J\u000e\u0010Z\u001a\u00020R2\u0006\u0010[\u001a\u00020:J\u000e\u0010\\\u001a\u00020R2\u0006\u0010[\u001a\u00020:R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\u00020\u000fX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u000fX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u000e\u0010\u0014\u001a\u00020\u000fX\u0082D¢\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d0\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d0\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u001bR\"\u0010\"\u001a\u0004\u0018\u00010\u000f2\b\u0010!\u001a\u0004\u0018\u00010\u000f@RX\u0096\u000e¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0011R\"\u0010$\u001a\u0004\u0018\u00010\u000f2\b\u0010!\u001a\u0004\u0018\u00010\u000f@RX\u0096\u000e¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0011R\"\u0010&\u001a\u0004\u0018\u00010\u000f2\b\u0010!\u001a\u0004\u0018\u00010\u000f@RX\u0096\u000e¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0011R\"\u0010(\u001a\u0004\u0018\u00010\u000f2\b\u0010!\u001a\u0004\u0018\u00010\u000f@RX\u0096\u000e¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0011R\"\u0010*\u001a\u0004\u0018\u00010\u000f2\b\u0010!\u001a\u0004\u0018\u00010\u000f@RX\u0096\u000e¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0011R\"\u0010,\u001a\u0004\u0018\u00010\u000f2\b\u0010!\u001a\u0004\u0018\u00010\u000f@RX\u0096\u000e¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u0011R\"\u0010.\u001a\u0004\u0018\u00010\u000f2\b\u0010!\u001a\u0004\u0018\u00010\u000f@RX\u0096\u000e¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u0011R\"\u00100\u001a\u0004\u0018\u00010\u000f2\b\u0010!\u001a\u0004\u0018\u00010\u000f@RX\u0096\u000e¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u0011R\u001a\u00102\u001a\u00020\u000fX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\u0011\"\u0004\b4\u00105R\u001a\u00106\u001a\u00020\u000fX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\u0011\"\u0004\b8\u00105R\u001a\u00109\u001a\u00020:X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010;\"\u0004\b<\u0010=R\u001e\u0010>\u001a\u00020:2\u0006\u0010!\u001a\u00020:@RX\u0096\u000e¢\u0006\b\n\u0000\u001a\u0004\b>\u0010;R\u001e\u0010?\u001a\u00020:2\u0006\u0010!\u001a\u00020:@RX\u0096\u000e¢\u0006\b\n\u0000\u001a\u0004\b?\u0010;R\u0014\u0010@\u001a\b\u0012\u0004\u0012\u00020:0AX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010B\u001a\b\u0012\u0004\u0012\u00020:0C8F¢\u0006\u0006\u001a\u0004\bD\u0010ER\u0014\u0010F\u001a\b\u0012\u0004\u0012\u00020:0AX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010G\u001a\b\u0012\u0004\u0012\u00020:0C8F¢\u0006\u0006\u001a\u0004\bH\u0010ER\u000e\u0010W\u001a\u00020:X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006^"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/estimate/EstimateViewModel;", "Landroidx/lifecycle/ViewModel;", "Lcom/cccis/cccone/views/workFile/areas/estimate/IEstimateViewModel;", "Lcom/cccis/framework/core/android/objectModel/IDisposable;", "estimateController", "Lcom/cccis/cccone/services/workfile/IEstimateController;", "workfileVM", "Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;", "<init>", "(Lcom/cccis/cccone/services/workfile/IEstimateController;Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;)V", "getEstimateController", "()Lcom/cccis/cccone/services/workfile/IEstimateController;", "formatter", "Lcom/cccis/cccone/views/workFile/areas/estimate/lines/IEstimateLineValueFormatter;", "noEstErrMsg", "", "getNoEstErrMsg", "()Ljava/lang/String;", "noEstJumpstartMsg", "getNoEstJumpstartMsg", "nonNativeEstErrorMsg", "mutableEstimate", "Landroidx/lifecycle/MutableLiveData;", "Lcom/cccis/cccone/domainobjects/Estimate;", "estimate", "Landroidx/lifecycle/LiveData;", "getEstimate", "()Landroidx/lifecycle/LiveData;", "mutableLines", "", "Lcom/cccis/cccone/views/workFile/areas/estimate/lines/EstimateLineViewModel;", "lines", "getLines", "value", "totalPartsAmount", "getTotalPartsAmount", "totalLaborAmount", "getTotalLaborAmount", "totalMaterialAmount", "getTotalMaterialAmount", "totalOtherAmount", "getTotalOtherAmount", "totalCustomerPayAmount", "getTotalCustomerPayAmount", "totalInsurancePaysAmount", "getTotalInsurancePaysAmount", "grandTotal", "getGrandTotal", "estimateVersion", "getEstimateVersion", "noEstimateText", "getNoEstimateText", "setNoEstimateText", "(Ljava/lang/String;)V", "noEstimateSubText", "getNoEstimateSubText", "setNoEstimateSubText", "isNoEstimateViewVisible", "", "()Z", "setNoEstimateViewVisible", "(Z)V", "isGrandTotalsVisible", "isSwipeIndicatorVisible", "_showAnimation", "Lkotlinx/coroutines/flow/MutableStateFlow;", "showAnimation", "Lkotlinx/coroutines/flow/StateFlow;", "getShowAnimation", "()Lkotlinx/coroutines/flow/StateFlow;", "_shouldShowPTLButton", "shouldShowPTLButton", "getShouldShowPTLButton", "getEstimateAsync", "Lcom/cccis/cccone/services/workfile/EstimateResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createLines", "", "newEstimate", "addHeaderAndFooter", "newLines", "updateTotals", "", "totals", "Lcom/cccis/cccone/domainobjects/EstimateTotals;", "updateState", "onCleared", "disposed", "isDisposed", "dispose", "startAnimation", "newValue", "setTotalLossAvailable", "Factory", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EstimateViewModel extends ViewModel implements IEstimateViewModel, IDisposable {
    public static final int $stable = 8;
    private final MutableStateFlow<Boolean> _shouldShowPTLButton;
    private final MutableStateFlow<Boolean> _showAnimation;
    private boolean disposed;
    private final IEstimateController estimateController;
    private String estimateVersion;
    private final IEstimateLineValueFormatter formatter;
    private String grandTotal;
    private boolean isGrandTotalsVisible;
    private boolean isNoEstimateViewVisible;
    private boolean isSwipeIndicatorVisible;
    private final MutableLiveData<Estimate> mutableEstimate;
    private final MutableLiveData<List<EstimateLineViewModel>> mutableLines;
    private final String noEstErrMsg;
    private final String noEstJumpstartMsg;
    private String noEstimateSubText;
    private String noEstimateText;
    private final String nonNativeEstErrorMsg;
    private String totalCustomerPayAmount;
    private String totalInsurancePaysAmount;
    private String totalLaborAmount;
    private String totalMaterialAmount;
    private String totalOtherAmount;
    private String totalPartsAmount;

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.estimate.EstimateViewModel$getEstimateAsync$1, reason: invalid class name */
    /* JADX INFO: compiled from: EstimateViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.estimate.EstimateViewModel", f = "EstimateViewModel.kt", i = {}, l = {107}, m = "getEstimateAsync", n = {}, nl = {108}, s = {}, v = 2)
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
            return EstimateViewModel.this.getEstimateAsync(this);
        }
    }

    public EstimateViewModel(IEstimateController estimateController, WorkfileViewModel workfileViewModel) {
        Intrinsics.checkNotNullParameter(estimateController, "estimateController");
        this.estimateController = estimateController;
        this.formatter = EstimateLineValueFormatter.INSTANCE.create();
        this.noEstErrMsg = "No estimate lines";
        this.noEstJumpstartMsg = "Add vehicle to Jumpstart the estimate.";
        this.nonNativeEstErrorMsg = "Use CCC ONE Desktop\n to view estimate";
        this.mutableEstimate = new MutableLiveData<>();
        this.mutableLines = new MutableLiveData<>();
        this.noEstimateText = "No estimate lines";
        this.noEstimateSubText = "";
        this._showAnimation = StateFlowKt.MutableStateFlow(true);
        this._shouldShowPTLButton = StateFlowKt.MutableStateFlow(Boolean.valueOf(workfileViewModel != null ? workfileViewModel.shouldShowPTLButton() : false));
    }

    public /* synthetic */ EstimateViewModel(IEstimateController iEstimateController, WorkfileViewModel workfileViewModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(iEstimateController, (i & 2) != 0 ? null : workfileViewModel);
    }

    @Override // com.cccis.cccone.views.workFile.areas.estimate.IEstimateViewModel
    public IEstimateController getEstimateController() {
        return this.estimateController;
    }

    public final String getNoEstErrMsg() {
        return this.noEstErrMsg;
    }

    public final String getNoEstJumpstartMsg() {
        return this.noEstJumpstartMsg;
    }

    @Override // com.cccis.cccone.views.workFile.areas.estimate.IEstimateViewModel
    public LiveData<Estimate> getEstimate() {
        return this.mutableEstimate;
    }

    @Override // com.cccis.cccone.views.workFile.areas.estimate.IEstimateViewModel
    public LiveData<List<EstimateLineViewModel>> getLines() {
        return this.mutableLines;
    }

    @Override // com.cccis.cccone.views.workFile.areas.estimate.IEstimateViewModel
    public String getTotalPartsAmount() {
        return this.totalPartsAmount;
    }

    @Override // com.cccis.cccone.views.workFile.areas.estimate.IEstimateViewModel
    public String getTotalLaborAmount() {
        return this.totalLaborAmount;
    }

    @Override // com.cccis.cccone.views.workFile.areas.estimate.IEstimateViewModel
    public String getTotalMaterialAmount() {
        return this.totalMaterialAmount;
    }

    @Override // com.cccis.cccone.views.workFile.areas.estimate.IEstimateViewModel
    public String getTotalOtherAmount() {
        return this.totalOtherAmount;
    }

    @Override // com.cccis.cccone.views.workFile.areas.estimate.IEstimateViewModel
    public String getTotalCustomerPayAmount() {
        return this.totalCustomerPayAmount;
    }

    @Override // com.cccis.cccone.views.workFile.areas.estimate.IEstimateViewModel
    public String getTotalInsurancePaysAmount() {
        return this.totalInsurancePaysAmount;
    }

    @Override // com.cccis.cccone.views.workFile.areas.estimate.IEstimateViewModel
    public String getGrandTotal() {
        return this.grandTotal;
    }

    @Override // com.cccis.cccone.views.workFile.areas.estimate.IEstimateViewModel
    public String getEstimateVersion() {
        return this.estimateVersion;
    }

    @Override // com.cccis.cccone.views.workFile.areas.estimate.IEstimateViewModel
    public String getNoEstimateText() {
        return this.noEstimateText;
    }

    public void setNoEstimateText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.noEstimateText = str;
    }

    @Override // com.cccis.cccone.views.workFile.areas.estimate.IEstimateViewModel
    public String getNoEstimateSubText() {
        return this.noEstimateSubText;
    }

    public void setNoEstimateSubText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.noEstimateSubText = str;
    }

    @Override // com.cccis.cccone.views.workFile.areas.estimate.IEstimateViewModel
    /* JADX INFO: renamed from: isNoEstimateViewVisible, reason: from getter */
    public boolean getIsNoEstimateViewVisible() {
        return this.isNoEstimateViewVisible;
    }

    public void setNoEstimateViewVisible(boolean z) {
        this.isNoEstimateViewVisible = z;
    }

    @Override // com.cccis.cccone.views.workFile.areas.estimate.IEstimateViewModel
    /* JADX INFO: renamed from: isGrandTotalsVisible, reason: from getter */
    public boolean getIsGrandTotalsVisible() {
        return this.isGrandTotalsVisible;
    }

    @Override // com.cccis.cccone.views.workFile.areas.estimate.IEstimateViewModel
    /* JADX INFO: renamed from: isSwipeIndicatorVisible, reason: from getter */
    public boolean getIsSwipeIndicatorVisible() {
        return this.isSwipeIndicatorVisible;
    }

    public final StateFlow<Boolean> getShowAnimation() {
        return this._showAnimation;
    }

    public final StateFlow<Boolean> getShouldShowPTLButton() {
        return this._shouldShowPTLButton;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.cccis.cccone.views.workFile.areas.estimate.IEstimateViewModel
    public Object getEstimateAsync(Continuation<? super EstimateResult> continuation) {
        AnonymousClass1 anonymousClass1;
        String lowerCase;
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
        Object estimate = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(estimate);
            IEstimateController estimateController = getEstimateController();
            anonymousClass1.label = 1;
            estimate = estimateController.getEstimate(anonymousClass1);
            if (estimate == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(estimate);
        }
        EstimateResult estimateResult = (EstimateResult) estimate;
        EstimateError error = estimateResult.getError();
        Estimate result = estimateResult.getResult();
        if (error == null && result != null && !result.isTotalLoss()) {
            String estimatingPlatform = result.getEstimatingPlatform();
            if (estimatingPlatform != null) {
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                lowerCase = estimatingPlatform.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            if (Intrinsics.areEqual(lowerCase, "n")) {
                updateState(result, createLines(result));
                return estimate;
            }
            setNoEstimateText(this.nonNativeEstErrorMsg);
            updateState(null, CollectionsKt.emptyList());
            return estimate;
        }
        EstimateError error2 = estimateResult.getError();
        setNoEstimateText((error2 != null ? error2.getType() : null) == GlobalErrors.NetworkError ? WorkfileErrorKt.NoInternetErrorMessage : this.noEstErrMsg);
        updateState(null, CollectionsKt.emptyList());
        return estimate;
    }

    private final List<EstimateLineViewModel> createLines(Estimate newEstimate) {
        ArrayList arrayList;
        List<EstimateLineItem> estimateLineItems = newEstimate.getEstimateLineItems();
        if (estimateLineItems == null) {
            arrayList = new ArrayList();
        } else {
            List<EstimateLineItem> list = estimateLineItems;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (EstimateLineItem estimateLineItem : list) {
                arrayList2.add(new EstimateLineViewModel(estimateLineItem, Intrinsics.areEqual(newEstimate.getLatestSupplementNumber(), estimateLineItem.getModifiedSupplementNumber()), null, 4, null));
            }
            arrayList = arrayList2;
        }
        return addHeaderAndFooter(CollectionsKt.toMutableList((Collection) arrayList));
    }

    private final List<EstimateLineViewModel> addHeaderAndFooter(List<EstimateLineViewModel> newLines) {
        newLines.add(0, new EstimateLineHeaderViewModel());
        newLines.add(new EstimateFooterViewModel(this));
        return newLines;
    }

    private final void updateTotals(EstimateTotals totals) {
        this.totalPartsAmount = IEstimateLineValueFormatter.currencyString$default(this.formatter, totals.getTotalPartAmt(), false, 2, null);
        this.totalLaborAmount = IEstimateLineValueFormatter.currencyString$default(this.formatter, totals.getTotalLaborAmt(), false, 2, null);
        this.totalMaterialAmount = IEstimateLineValueFormatter.currencyString$default(this.formatter, totals.getTotalMaterialAmt(), false, 2, null);
        this.totalOtherAmount = IEstimateLineValueFormatter.currencyString$default(this.formatter, totals.getTotalOtherAmt(), false, 2, null);
        this.totalCustomerPayAmount = IEstimateLineValueFormatter.currencyString$default(this.formatter, totals.getCustomerPayAmount(), false, 2, null);
        this.totalInsurancePaysAmount = IEstimateLineValueFormatter.currencyString$default(this.formatter, totals.getInsurancePayAmount(), false, 2, null);
        this.grandTotal = IEstimateLineValueFormatter.currencyString$default(this.formatter, totals.getGrandTotal(), false, 2, null);
        this.estimateVersion = totals.getEstimateVersion();
    }

    private final void updateState(Estimate newEstimate, List<? extends EstimateLineViewModel> newLines) {
        boolean z = (newEstimate == null || newEstimate.isTotalLoss() || newLines.isEmpty()) ? false : true;
        setNoEstimateViewVisible(!z);
        this.isGrandTotalsVisible = z;
        this.isSwipeIndicatorVisible = z;
        if (z) {
            Intrinsics.checkNotNull(newEstimate);
            EstimateTotals totals = newEstimate.getTotals();
            if (totals != null) {
                updateTotals(totals);
            }
        }
        this.mutableLines.postValue(newLines);
        this.mutableEstimate.postValue(newEstimate);
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        dispose();
    }

    @Override // com.cccis.framework.core.android.objectModel.IDisposable
    /* JADX INFO: renamed from: isDisposed, reason: from getter */
    public boolean getDisposed() {
        return this.disposed;
    }

    @Override // com.cccis.framework.core.android.objectModel.IDisposable
    public void dispose() {
        if (this.disposed) {
            return;
        }
        this.disposed = true;
        getEstimateController().dispose();
    }

    public final void startAnimation(boolean newValue) {
        this._showAnimation.setValue(Boolean.valueOf(newValue));
    }

    public final void setTotalLossAvailable(boolean newValue) {
        this._shouldShowPTLButton.setValue(Boolean.valueOf(newValue));
    }

    /* JADX INFO: compiled from: EstimateViewModel.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\b\u001a\u0002H\t\"\b\b\u0000\u0010\t*\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\t0\fH\u0016¢\u0006\u0002\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/estimate/EstimateViewModel$Factory;", "Lcom/cccis/cccone/views/workFile/areas/estimate/IEstimateViewModelFactory;", "estimateController", "Lcom/cccis/cccone/services/workfile/IEstimateController;", "workFileVM", "Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;", "<init>", "(Lcom/cccis/cccone/services/workfile/IEstimateController;Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;)V", "create", "T", "Landroidx/lifecycle/ViewModel;", "modelClass", "Ljava/lang/Class;", "(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Factory implements IEstimateViewModelFactory {
        public static final int $stable = 8;
        private final IEstimateController estimateController;
        private final WorkfileViewModel workFileVM;

        @Inject
        public Factory(IEstimateController estimateController, WorkfileViewModel workFileVM) {
            Intrinsics.checkNotNullParameter(estimateController, "estimateController");
            Intrinsics.checkNotNullParameter(workFileVM, "workFileVM");
            this.estimateController = estimateController;
            this.workFileVM = workFileVM;
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public /* bridge */ <T extends ViewModel> T create(Class<T> cls, CreationExtras creationExtras) {
            return (T) super.create(cls, creationExtras);
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public /* bridge */ <T extends ViewModel> T create(KClass<T> kClass, CreationExtras creationExtras) {
            return (T) super.create(kClass, creationExtras);
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public <T extends ViewModel> T create(Class<T> modelClass) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            return new EstimateViewModel(this.estimateController, this.workFileVM);
        }
    }
}
