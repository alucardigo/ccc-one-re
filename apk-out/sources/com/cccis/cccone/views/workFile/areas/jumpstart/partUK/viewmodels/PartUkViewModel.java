package com.cccis.cccone.views.workFile.areas.jumpstart.partUK.viewmodels;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.p002domainobjects.jumpstart.UniversalKeyEntry;
import com.cccis.cccone.p002domainobjects.jumpstart.UniversalKeyPrediction;
import com.cccis.cccone.services.jumpstart.JumpStartSettingsService;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.system.Guid;
import java.text.NumberFormat;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: PartUkViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010?\u001a\u00020\fH\u0002J\u0018\u0010@\u001a\u00020A2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010#\u001a\u00020 H\u0002J\u0006\u0010B\u001a\u00020)J\u0015\u0010C\u001a\u00020)2\b\u0010D\u001a\u0004\u0018\u00010'¢\u0006\u0002\u0010EJ\u0006\u0010F\u001a\u00020)J\u0016\u0010G\u001a\u00020A2\u0006\u0010H\u001a\u00020\u00002\u0006\u0010I\u001a\u00020=J\u0006\u0010J\u001a\u00020AJ\f\u0010K\u001a\u00020'*\u00020'H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0019\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0011\u0010\u001b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0011\u0010\u001d\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R\u0011\u0010\u001f\u001a\u00020 ¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010#\u001a\u00020 ¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\"R\u000e\u0010%\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010(\u001a\u00020)X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R \u0010.\u001a\b\u0012\u0004\u0012\u00020)0/X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0014\u00104\u001a\b\u0012\u0004\u0012\u00020 0/X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u00105\u001a\b\u0012\u0004\u0012\u00020 06¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0014\u00109\u001a\b\u0012\u0004\u0012\u00020)0/X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010:\u001a\b\u0012\u0004\u0012\u00020)06¢\u0006\b\n\u0000\u001a\u0004\b;\u00108R\u0010\u0010<\u001a\u0004\u0018\u00010=X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020'X\u0082D¢\u0006\u0002\n\u0000¨\u0006L"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/jumpstart/partUK/viewmodels/PartUkViewModel;", "Landroidx/lifecycle/ViewModel;", "entry", "Lcom/cccis/cccone/domainobjects/jumpstart/UniversalKeyEntry;", "predictions", "", "Lcom/cccis/cccone/domainobjects/jumpstart/UniversalKeyPrediction;", "percentageFormat", "Ljava/text/NumberFormat;", "settings", "Lcom/cccis/cccone/services/jumpstart/JumpStartSettingsService;", "repairDebugInfo", "", "replaceDebugInfo", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "<init>", "(Lcom/cccis/cccone/domainobjects/jumpstart/UniversalKeyEntry;Ljava/util/List;Ljava/text/NumberFormat;Lcom/cccis/cccone/services/jumpstart/JumpStartSettingsService;Ljava/lang/String;Ljava/lang/String;Lcom/cccis/framework/core/common/analytics/IAnalyticsService;)V", "getSettings", "()Lcom/cccis/cccone/services/jumpstart/JumpStartSettingsService;", "getRepairDebugInfo", "()Ljava/lang/String;", "getReplaceDebugInfo", "universalKey", "", "order", "getOrder", "name", "getName", "id", "getId", "repairOperation", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/partUK/viewmodels/PartUkOperation;", "getRepairOperation", "()Lcom/cccis/cccone/views/workFile/areas/jumpstart/partUK/viewmodels/PartUkOperation;", "replaceOperation", "getReplaceOperation", "emptyOperation", "predictionThreshold", "", "showIcon", "", "getShowIcon", "()Z", "setShowIcon", "(Z)V", "autoClose", "Lkotlinx/coroutines/flow/MutableStateFlow;", "getAutoClose", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "setAutoClose", "(Lkotlinx/coroutines/flow/MutableStateFlow;)V", "_selectedOperationFlow", "selectedOperationFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getSelectedOperationFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "_shouldCloseLaborHourPicker", "shouldCloseLaborHourPicker", "getShouldCloseLaborHourPicker", "laborHoursVM", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/partUK/viewmodels/LaborHoursViewModel;", "defaultPredictionThreshold", "getPartName", "autoSelectPart", "", "onReplaceSelected", "onRepairSelected", "laborHours", "(Ljava/lang/Double;)Z", "removeSelection", "watch", "partUkViewModel", "laborHoursViewModel", "openLaborHourPicker", "toOperationProbabilityDisplay", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PartUkViewModel extends ViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<PartUkOperation> _selectedOperationFlow;
    private final MutableStateFlow<Boolean> _shouldCloseLaborHourPicker;
    private final IAnalyticsService analyticsService;
    private MutableStateFlow<Boolean> autoClose;
    private final double defaultPredictionThreshold;
    private final PartUkOperation emptyOperation;
    private final UniversalKeyEntry entry;
    private final String id;
    private LaborHoursViewModel laborHoursVM;
    private final String name;
    private final String order;
    private final NumberFormat percentageFormat;
    private double predictionThreshold;
    private final List<UniversalKeyPrediction> predictions;
    private final String repairDebugInfo;
    private final PartUkOperation repairOperation;
    private final String replaceDebugInfo;
    private final PartUkOperation replaceOperation;
    private final StateFlow<PartUkOperation> selectedOperationFlow;
    private final JumpStartSettingsService settings;
    private final StateFlow<Boolean> shouldCloseLaborHourPicker;
    private boolean showIcon;
    private final int universalKey;

    private final double toOperationProbabilityDisplay(double d) {
        if (d >= 0.995d) {
            return 0.99d;
        }
        return d;
    }

    public PartUkViewModel(UniversalKeyEntry entry, List<UniversalKeyPrediction> list, NumberFormat percentageFormat, JumpStartSettingsService settings, String str, String str2, IAnalyticsService analyticsService) {
        Object obj;
        Object next;
        Double damageProbability;
        Double damageProbability2;
        String str3;
        Intrinsics.checkNotNullParameter(entry, "entry");
        Intrinsics.checkNotNullParameter(percentageFormat, "percentageFormat");
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        this.entry = entry;
        this.predictions = list;
        this.percentageFormat = percentageFormat;
        this.settings = settings;
        this.repairDebugInfo = str;
        this.replaceDebugInfo = str2;
        this.analyticsService = analyticsService;
        int universalKey = entry.getUniversalKey();
        this.universalKey = universalKey;
        String order = entry.getOrder();
        this.order = order == null ? "0" : order;
        String strNewGuid = Guid.newGuid();
        Intrinsics.checkNotNullExpressionValue(strNewGuid, "newGuid(...)");
        this.id = strNewGuid;
        PartUkOperation partUkOperation = new PartUkOperation(settings, "", 0.0d, null, null, null, 0, null, false, TypedValues.PositionType.TYPE_CURVE_FIT, null);
        this.emptyOperation = partUkOperation;
        this.predictionThreshold = settings.getPredictionThreshold();
        this.autoClose = StateFlowKt.MutableStateFlow(false);
        MutableStateFlow<PartUkOperation> MutableStateFlow = StateFlowKt.MutableStateFlow(partUkOperation);
        this._selectedOperationFlow = MutableStateFlow;
        this.selectedOperationFlow = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow<Boolean> MutableStateFlow2 = StateFlowKt.MutableStateFlow(false);
        this._shouldCloseLaborHourPicker = MutableStateFlow2;
        this.shouldCloseLaborHourPicker = FlowKt.asStateFlow(MutableStateFlow2);
        this.defaultPredictionThreshold = 0.8d;
        this.name = getPartName();
        this.repairOperation = new PartUkOperation(settings, "Repair", 0.0d, null, null, null, universalKey, entry.getLocation(), false, TypedValues.AttributesType.TYPE_PATH_ROTATE, null);
        this.replaceOperation = new PartUkOperation(settings, "Replace", 0.0d, null, null, null, universalKey, entry.getLocation(), false, TypedValues.AttributesType.TYPE_PATH_ROTATE, null);
        if (list != null) {
            Iterator<T> it = list.iterator();
            do {
                obj = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((UniversalKeyPrediction) next).getOperation(), "Repair"));
            UniversalKeyPrediction universalKeyPrediction = (UniversalKeyPrediction) next;
            String str4 = "";
            if (universalKeyPrediction != null && (damageProbability2 = universalKeyPrediction.getDamageProbability()) != null && damageProbability2.doubleValue() >= this.defaultPredictionThreshold) {
                Double operationProbability = universalKeyPrediction.getOperationProbability();
                if (operationProbability != null) {
                    double dDoubleValue = operationProbability.doubleValue();
                    this.showIcon = dDoubleValue >= this.defaultPredictionThreshold;
                    this.repairOperation.setConfidencePercentage(dDoubleValue);
                    PartUkOperation partUkOperation2 = this.repairOperation;
                    if (this.showIcon) {
                        str3 = this.percentageFormat.format(toOperationProbabilityDisplay(partUkOperation2.getConfidencePercentage()));
                        Intrinsics.checkNotNull(str3);
                    } else {
                        str3 = "";
                    }
                    partUkOperation2.setConfidencePercentageString(str3);
                }
                this.repairOperation.setPredictedLaborHours(universalKeyPrediction.getLaborHours());
                if (!this.showIcon) {
                    this.showIcon = true;
                }
            }
            for (Object obj2 : this.predictions) {
                if (Intrinsics.areEqual(((UniversalKeyPrediction) obj2).getOperation(), "Replace")) {
                    obj = obj2;
                    break;
                }
            }
            UniversalKeyPrediction universalKeyPrediction2 = (UniversalKeyPrediction) obj;
            if (universalKeyPrediction2 != null && (damageProbability = universalKeyPrediction2.getDamageProbability()) != null && damageProbability.doubleValue() >= this.defaultPredictionThreshold) {
                Double operationProbability2 = universalKeyPrediction2.getOperationProbability();
                if (operationProbability2 != null) {
                    double dDoubleValue2 = operationProbability2.doubleValue();
                    this.showIcon = dDoubleValue2 >= this.defaultPredictionThreshold;
                    this.replaceOperation.setConfidencePercentage(dDoubleValue2);
                    PartUkOperation partUkOperation3 = this.replaceOperation;
                    if (this.showIcon) {
                        str4 = this.percentageFormat.format(toOperationProbabilityDisplay(partUkOperation3.getConfidencePercentage()));
                        Intrinsics.checkNotNull(str4);
                    }
                    partUkOperation3.setConfidencePercentageString(str4);
                }
                if (!this.showIcon) {
                    this.showIcon = true;
                }
            }
            autoSelectPart(this.repairOperation, this.replaceOperation);
        }
    }

    public final JumpStartSettingsService getSettings() {
        return this.settings;
    }

    public final String getRepairDebugInfo() {
        return this.repairDebugInfo;
    }

    public final String getReplaceDebugInfo() {
        return this.replaceDebugInfo;
    }

    public final String getOrder() {
        return this.order;
    }

    public final String getName() {
        return this.name;
    }

    public final String getId() {
        return this.id;
    }

    public final PartUkOperation getRepairOperation() {
        return this.repairOperation;
    }

    public final PartUkOperation getReplaceOperation() {
        return this.replaceOperation;
    }

    public final boolean getShowIcon() {
        return this.showIcon;
    }

    public final void setShowIcon(boolean z) {
        this.showIcon = z;
    }

    public final MutableStateFlow<Boolean> getAutoClose() {
        return this.autoClose;
    }

    public final void setAutoClose(MutableStateFlow<Boolean> mutableStateFlow) {
        Intrinsics.checkNotNullParameter(mutableStateFlow, "<set-?>");
        this.autoClose = mutableStateFlow;
    }

    public final StateFlow<PartUkOperation> getSelectedOperationFlow() {
        return this.selectedOperationFlow;
    }

    public final StateFlow<Boolean> getShouldCloseLaborHourPicker() {
        return this.shouldCloseLaborHourPicker;
    }

    private final String getPartName() {
        String str;
        String location = this.entry.getLocation();
        String str2 = "";
        if (location != null && !StringsKt.isBlank(location)) {
            String location2 = this.entry.getLocation();
            Intrinsics.checkNotNull(location2);
            String lowerCase = location2.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (!Intrinsics.areEqual(lowerCase, "r")) {
                String location3 = this.entry.getLocation();
                Intrinsics.checkNotNull(location3);
                String lowerCase2 = location3.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                str = Intrinsics.areEqual(lowerCase2, "l") ? "LT " : "RT ";
            }
            str2 = str;
        }
        String description = this.entry.getDescription();
        if (description == null || StringsKt.isBlank(description)) {
            return str2;
        }
        String description2 = this.entry.getDescription();
        Intrinsics.checkNotNull(description2);
        return str2 + description2;
    }

    private static final void autoSelectPart$autoSelectReplacePart(PartUkOperation partUkOperation, PartUkViewModel partUkViewModel) {
        partUkOperation.setAutoSelected(true);
        partUkViewModel._selectedOperationFlow.setValue(partUkOperation);
    }

    private static final void autoSelectPart$autoSelectRepairPart(PartUkViewModel partUkViewModel, PartUkOperation partUkOperation) {
        if (partUkViewModel.settings.getAutoApplyRepairHourPredictions() && partUkOperation.getPredictedLaborHours() != null) {
            partUkOperation.setAutoSelected(true);
            partUkOperation.setLaborHours(partUkOperation.getPredictedLaborHours());
            partUkViewModel._selectedOperationFlow.setValue(partUkOperation);
            return;
        }
        partUkViewModel.showIcon = true;
    }

    private final void autoSelectPart(PartUkOperation repairOperation, PartUkOperation replaceOperation) {
        double confidencePercentage = repairOperation.getConfidencePercentage();
        double confidencePercentage2 = replaceOperation.getConfidencePercentage();
        double d = this.predictionThreshold;
        if (confidencePercentage < d || confidencePercentage2 < d) {
            if (confidencePercentage >= d) {
                autoSelectPart$autoSelectRepairPart(this, repairOperation);
                return;
            } else if (confidencePercentage2 >= d) {
                autoSelectPart$autoSelectReplacePart(replaceOperation, this);
                return;
            } else {
                repairOperation.setAutoSelected(false);
                replaceOperation.setAutoSelected(false);
                return;
            }
        }
        if (confidencePercentage2 > confidencePercentage) {
            autoSelectPart$autoSelectReplacePart(replaceOperation, this);
        } else if (confidencePercentage > confidencePercentage2) {
            autoSelectPart$autoSelectRepairPart(this, repairOperation);
        } else if (confidencePercentage == confidencePercentage2) {
            this.showIcon = true;
        }
    }

    public final boolean onReplaceSelected() {
        LaborHoursViewModel laborHoursViewModel = this.laborHoursVM;
        if (laborHoursViewModel != null) {
            laborHoursViewModel.resetTime();
        }
        this.replaceOperation.setAutoSelected(false);
        this._selectedOperationFlow.setValue(this.replaceOperation);
        this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_ESTIMATE, EventNames.EVENT_NAME_JUMPSTART_PART_REPLACE, null);
        return true;
    }

    public final boolean onRepairSelected(Double laborHours) {
        this.repairOperation.setLaborHours(laborHours);
        this.repairOperation.setAutoSelected(false);
        this._selectedOperationFlow.setValue(this.repairOperation);
        this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_ESTIMATE, EventNames.EVENT_NAME_JUMPSTART_PART_REPAIR, null);
        return true;
    }

    public final boolean removeSelection() {
        this.repairOperation.setLaborHours(null);
        this._selectedOperationFlow.setValue(this.emptyOperation);
        this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_ESTIMATE, EventNames.EVENT_NAME_JUMPSTART_PART_REMOVED, null);
        return true;
    }

    public final void watch(PartUkViewModel partUkViewModel, LaborHoursViewModel laborHoursViewModel) {
        Intrinsics.checkNotNullParameter(partUkViewModel, "partUkViewModel");
        Intrinsics.checkNotNullParameter(laborHoursViewModel, "laborHoursViewModel");
        this.laborHoursVM = laborHoursViewModel;
        PartUkViewModel partUkViewModel2 = this;
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(partUkViewModel2), null, null, new AnonymousClass1(laborHoursViewModel, this, partUkViewModel, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(partUkViewModel2), null, null, new AnonymousClass2(laborHoursViewModel, this, null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.viewmodels.PartUkViewModel$watch$1, reason: invalid class name */
    /* JADX INFO: compiled from: PartUkViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.jumpstart.partUK.viewmodels.PartUkViewModel$watch$1", f = "PartUkViewModel.kt", i = {}, l = {226}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ LaborHoursViewModel $laborHoursViewModel;
        final /* synthetic */ PartUkViewModel $partUkViewModel;
        int label;
        final /* synthetic */ PartUkViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(LaborHoursViewModel laborHoursViewModel, PartUkViewModel partUkViewModel, PartUkViewModel partUkViewModel2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$laborHoursViewModel = laborHoursViewModel;
            this.this$0 = partUkViewModel;
            this.$partUkViewModel = partUkViewModel2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$laborHoursViewModel, this.this$0, this.$partUkViewModel, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<Double> selectedLaborTimeFlow = this.$laborHoursViewModel.getSelectedLaborTimeFlow();
                final PartUkViewModel partUkViewModel = this.this$0;
                final PartUkViewModel partUkViewModel2 = this.$partUkViewModel;
                this.label = 1;
                if (selectedLaborTimeFlow.collect(new FlowCollector() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.viewmodels.PartUkViewModel.watch.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((Double) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(Double d, Continuation<? super Unit> continuation) {
                        LaborHoursViewModel laborHoursViewModel = partUkViewModel.laborHoursVM;
                        if (Intrinsics.areEqual(laborHoursViewModel != null ? laborHoursViewModel.getCurrentPartUkVMId() : null, partUkViewModel.getId()) && d != null) {
                            if (!Intrinsics.areEqual(((PartUkOperation) partUkViewModel._selectedOperationFlow.getValue()).getLaborHours(), d)) {
                                partUkViewModel2.onRepairSelected(d);
                                PartUkOperation partUkOperationCopy = PartUkOperationKt.copy((PartUkOperation) partUkViewModel._selectedOperationFlow.getValue());
                                partUkOperationCopy.setLaborHours(d);
                                partUkViewModel._selectedOperationFlow.setValue(partUkOperationCopy);
                            }
                            partUkViewModel._shouldCloseLaborHourPicker.setValue(Boxing.boxBoolean(true));
                        }
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.viewmodels.PartUkViewModel$watch$2, reason: invalid class name */
    /* JADX INFO: compiled from: PartUkViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.jumpstart.partUK.viewmodels.PartUkViewModel$watch$2", f = "PartUkViewModel.kt", i = {}, l = {241}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ LaborHoursViewModel $laborHoursViewModel;
        int label;
        final /* synthetic */ PartUkViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(LaborHoursViewModel laborHoursViewModel, PartUkViewModel partUkViewModel, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$laborHoursViewModel = laborHoursViewModel;
            this.this$0 = partUkViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$laborHoursViewModel, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<Boolean> cancelSelectionFlow = this.$laborHoursViewModel.getCancelSelectionFlow();
                final PartUkViewModel partUkViewModel = this.this$0;
                this.label = 1;
                if (cancelSelectionFlow.collect(new FlowCollector() { // from class: com.cccis.cccone.views.workFile.areas.jumpstart.partUK.viewmodels.PartUkViewModel.watch.2.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(boolean z, Continuation<? super Unit> continuation) {
                        LaborHoursViewModel laborHoursViewModel = partUkViewModel.laborHoursVM;
                        if (Intrinsics.areEqual(laborHoursViewModel != null ? laborHoursViewModel.getCurrentPartUkVMId() : null, partUkViewModel.getId()) && z) {
                            partUkViewModel._shouldCloseLaborHourPicker.setValue(Boxing.boxBoolean(true));
                        }
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    public final void openLaborHourPicker() {
        this._shouldCloseLaborHourPicker.setValue(false);
        LaborHoursViewModel laborHoursViewModel = this.laborHoursVM;
        if (laborHoursViewModel != null) {
            laborHoursViewModel.initialize(this.id, this._selectedOperationFlow.getValue().getLaborHours());
        }
    }
}
