package com.cccis.cccone.rfmobilex.workfilecommon.photoDetail;

import com.cccis.cccone.domainObjects.rfcloud.repairOrder.RepairPhase;
import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeader;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.IFusionAISessionCache;
import com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.SharedWorkfilePhotoViewerViewModel;
import com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.WorkfilePhotoModel;
import com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.analytics.WorkfilePhotoViewerAnalytics;
import com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase;
import com.cccis.cccone.xrfmobile.core.analytics.IAnalyticsService;
import com.cccis.cccone.xrfmobile.core.number.DecimalFormatter;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.DropDownFormFieldPropertyViewModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldPropertyViewModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.PickerItem;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.LocalDateTimeKt;
import kotlinx.datetime.format.DateTimeFormatBuilder;
import kotlinx.datetime.format.UnicodeKt;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: PhotoDetailViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\t\b\u0016\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,H\u0000¢\u0006\u0002\b-J\u0006\u0010.\u001a\u00020*J\u000e\u0010/\u001a\u00020*2\u0006\u00100\u001a\u000201J\u0010\u00102\u001a\u00020*2\b\u00103\u001a\u0004\u0018\u00010\u0014J\u0014\u00104\u001a\u00020*2\f\u00105\u001a\b\u0012\u0004\u0012\u00020706J\u0010\u00108\u001a\u00020*2\b\u00103\u001a\u0004\u0018\u00010\u0014J\u0016\u00109\u001a\u00020*2\u000e\u00105\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u000106J\u0015\u0010:\u001a\u00020*2\b\u00103\u001a\u0004\u0018\u00010&¢\u0006\u0002\u0010;J\u000e\u0010<\u001a\u00020*2\u0006\u00103\u001a\u00020&J\u0010\u0010=\u001a\u00020*2\b\u00103\u001a\u0004\u0018\u00010\u0014J\u0016\u0010>\u001a\u00020*2\u000e\u00105\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u000106J\u0010\u0010?\u001a\u00020*2\b\u00103\u001a\u0004\u0018\u00010#R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00140\u001a¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001dR\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u0013¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0016R\u0017\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u0013¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0016R\u000e\u0010(\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006@"}, d2 = {"Lcom/cccis/cccone/rfmobilex/workfilecommon/photoDetail/PhotoDetailViewModel;", "Lcom/cccis/cccone/xrfmobile/common/CCCSharedViewModelBase;", "initialState", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photoDetail/PhotoDetailModel;", "parent", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photoViewer/SharedWorkfilePhotoViewerViewModel;", "<init>", "(Lcom/cccis/cccone/rfmobilex/workfilecommon/photoDetail/PhotoDetailModel;Lcom/cccis/cccone/rfmobilex/workfilecommon/photoViewer/SharedWorkfilePhotoViewerViewModel;)V", "fusionAISessionCache", "Lcom/cccis/cccone/rfmobilex/fusionai/domainObjects/IFusionAISessionCache;", "_model", "Lkotlinx/coroutines/flow/MutableStateFlow;", "get_model", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "model", "Lkotlinx/coroutines/flow/StateFlow;", "getModel", "()Lkotlinx/coroutines/flow/StateFlow;", "name", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldPropertyViewModel;", "", "getName", "()Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldPropertyViewModel;", "notes", "getNotes", "repairPhase", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFormFieldPropertyViewModel;", "Lcom/cccis/cccone/domainObjects/rfcloud/repairOrder/RepairPhase;", "getRepairPhase", "()Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFormFieldPropertyViewModel;", "licensePlateNumber", "getLicensePlateNumber", "licensePlateState", "getLicensePlateState", "expirationDate", "Lkotlinx/datetime/LocalDateTime;", "getExpirationDate", "mileage", "", "getMileage", "dirtyBaseline", "trackDirtyFieldAnalytics", "", "analyticsService", "Lcom/cccis/cccone/xrfmobile/core/analytics/IAnalyticsService;", "trackDirtyFieldAnalytics$workfileCommon", "onPhotoDeleted", "onPhotoChanged", "photo", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photoViewer/WorkfilePhotoModel;", "onNameChanged", "value", "onShareWithChanged", "item", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/PickerItem;", "", "onNotesChanged", "onRepairPhaseChanged", "onMileageChanged", "(Ljava/lang/Integer;)V", "onFuelChanged", "onLicensePlateNumberChanged", "onLicensePlateStateChanged", "onExpirationDateChanged", "workfileCommon"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class PhotoDetailViewModel extends CCCSharedViewModelBase {
    private final MutableStateFlow<PhotoDetailModel> _model;
    private PhotoDetailModel dirtyBaseline;
    private final FormFieldPropertyViewModel<LocalDateTime> expirationDate;
    private final IFusionAISessionCache fusionAISessionCache;
    private final FormFieldPropertyViewModel<String> licensePlateNumber;
    private final DropDownFormFieldPropertyViewModel<String> licensePlateState;
    private final FormFieldPropertyViewModel<Integer> mileage;
    private final StateFlow<PhotoDetailModel> model;
    private final FormFieldPropertyViewModel<String> name;
    private final FormFieldPropertyViewModel<String> notes;
    private final SharedWorkfilePhotoViewerViewModel parent;
    private final DropDownFormFieldPropertyViewModel<RepairPhase> repairPhase;

    public PhotoDetailViewModel(PhotoDetailModel initialState, SharedWorkfilePhotoViewerViewModel parent) {
        Scope rootScope;
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.parent = parent;
        PhotoDetailViewModel photoDetailViewModel = this;
        if (photoDetailViewModel instanceof KoinScopeComponent) {
            rootScope = ((KoinScopeComponent) photoDetailViewModel).getScope();
        } else {
            rootScope = photoDetailViewModel.getKoin().getScopeRegistry().getRootScope();
        }
        this.fusionAISessionCache = (IFusionAISessionCache) rootScope.get(Reflection.getOrCreateKotlinClass(IFusionAISessionCache.class), null, null);
        MutableStateFlow<PhotoDetailModel> MutableStateFlow = StateFlowKt.MutableStateFlow(initialState);
        this._model = MutableStateFlow;
        this.model = FlowKt.asStateFlow(MutableStateFlow);
        this.name = new FormFieldPropertyViewModel<>(initialState.getName(), null, 2, null);
        this.notes = new FormFieldPropertyViewModel<>(initialState.getNotes(), null, 2, null);
        this.repairPhase = new DropDownFormFieldPropertyViewModel<>(initialState.getRepairPhase(), null, 2, null);
        this.licensePlateNumber = new FormFieldPropertyViewModel<>(initialState.getLicensePlateNumber(), null, 2, null);
        this.licensePlateState = new DropDownFormFieldPropertyViewModel<>(initialState.getLicensePlateStateCode(), null, 2, null);
        this.expirationDate = new FormFieldPropertyViewModel<>(initialState.getLicensePlateExpirationDate(), null, 2, null);
        this.mileage = new FormFieldPropertyViewModel<>(initialState.getMileage(), null, 2, null);
        this.dirtyBaseline = initialState;
    }

    protected final MutableStateFlow<PhotoDetailModel> get_model() {
        return this._model;
    }

    public final StateFlow<PhotoDetailModel> getModel() {
        return this.model;
    }

    public final FormFieldPropertyViewModel<String> getName() {
        return this.name;
    }

    public final FormFieldPropertyViewModel<String> getNotes() {
        return this.notes;
    }

    public final DropDownFormFieldPropertyViewModel<RepairPhase> getRepairPhase() {
        return this.repairPhase;
    }

    public final FormFieldPropertyViewModel<String> getLicensePlateNumber() {
        return this.licensePlateNumber;
    }

    public final DropDownFormFieldPropertyViewModel<String> getLicensePlateState() {
        return this.licensePlateState;
    }

    public final FormFieldPropertyViewModel<LocalDateTime> getExpirationDate() {
        return this.expirationDate;
    }

    public final FormFieldPropertyViewModel<Integer> getMileage() {
        return this.mileage;
    }

    public final void trackDirtyFieldAnalytics$workfileCommon(IAnalyticsService analyticsService) {
        String guid;
        String strValueOf;
        String value;
        String value2;
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        PhotoDetailModel value3 = this._model.getValue();
        PhotoDetailModel photoDetailModel = this.dirtyBaseline;
        if (value3.getFuel() != photoDetailModel.getFuel()) {
            if (this.fusionAISessionCache.getSessionState().getValue().getFuelSet()) {
                analyticsService.trackEvent(WorkfilePhotoViewerAnalytics.INSTANCE.PhotoDetectedFuelLevelChanged(String.valueOf(photoDetailModel.getFuel()), String.valueOf(value3.getFuel())));
            } else {
                analyticsService.trackEvent(WorkfilePhotoViewerAnalytics.INSTANCE.getPhotoFuelChanged());
            }
        }
        String str = "";
        if (!Intrinsics.areEqual(this.licensePlateNumber.getModel().getValue().getValue(), photoDetailModel.getLicensePlateNumber().getValue())) {
            if (this.fusionAISessionCache.getSessionState().getValue().getLicensePlateNumberSet()) {
                String value4 = this.licensePlateNumber.getModel().getValue().getValue();
                if (value4 != null) {
                    WorkfilePhotoViewerAnalytics workfilePhotoViewerAnalytics = WorkfilePhotoViewerAnalytics.INSTANCE;
                    String value5 = photoDetailModel.getLicensePlateNumber().getValue();
                    if (value5 == null) {
                        value5 = "";
                    }
                    analyticsService.trackEvent(workfilePhotoViewerAnalytics.PhotoDetectedLicenseNumberChanged(value5, value4));
                }
            } else {
                analyticsService.trackEvent(WorkfilePhotoViewerAnalytics.INSTANCE.getPhotoLicensePlateChanged());
            }
        }
        PickerItem<String> selectedItem = this.licensePlateState.getModel().getValue().getSelectedItem();
        String value6 = selectedItem != null ? selectedItem.getValue() : null;
        PickerItem<String> selectedItem2 = photoDetailModel.getLicensePlateStateCode().getSelectedItem();
        if (!Intrinsics.areEqual(value6, selectedItem2 != null ? selectedItem2.getValue() : null)) {
            if (this.fusionAISessionCache.getSessionState().getValue().getLicensePlateStateSet()) {
                PickerItem<String> selectedItem3 = this.licensePlateState.getModel().getValue().getSelectedItem();
                if (selectedItem3 != null && (value = selectedItem3.getValue()) != null) {
                    WorkfilePhotoViewerAnalytics workfilePhotoViewerAnalytics2 = WorkfilePhotoViewerAnalytics.INSTANCE;
                    PickerItem<String> selectedItem4 = photoDetailModel.getLicensePlateStateCode().getSelectedItem();
                    if (selectedItem4 == null || (value2 = selectedItem4.getValue()) == null) {
                        value2 = "";
                    }
                    analyticsService.trackEvent(workfilePhotoViewerAnalytics2.PhotoDetectedLicensePlateStateChanged(value2, value));
                }
            } else {
                analyticsService.trackEvent(WorkfilePhotoViewerAnalytics.INSTANCE.getPhotoLicenseStateChanged());
            }
        }
        if (!Intrinsics.areEqual(this.expirationDate.getModel().getValue().getValue(), photoDetailModel.getLicensePlateExpirationDate().getValue())) {
            analyticsService.trackEvent(WorkfilePhotoViewerAnalytics.INSTANCE.getPhotoLicensePlateExpirationChanged());
        }
        if (!Intrinsics.areEqual(this.mileage.getModel().getValue().getValue(), photoDetailModel.getMileage().getValue())) {
            if (this.fusionAISessionCache.getSessionState().getValue().getOdometerSet()) {
                Integer value7 = this.mileage.getModel().getValue().getValue();
                if (value7 != null) {
                    int iIntValue = value7.intValue();
                    WorkfilePhotoViewerAnalytics workfilePhotoViewerAnalytics3 = WorkfilePhotoViewerAnalytics.INSTANCE;
                    Integer value8 = photoDetailModel.getMileage().getValue();
                    if (value8 == null || (strValueOf = String.valueOf(value8.intValue())) == null) {
                        strValueOf = "";
                    }
                    analyticsService.trackEvent(workfilePhotoViewerAnalytics3.PhotoDetectedOdometerChanged(strValueOf, String.valueOf(iIntValue)));
                }
            } else {
                analyticsService.trackEvent(WorkfilePhotoViewerAnalytics.INSTANCE.getPhotoOdometerChanged());
            }
        }
        if (!Intrinsics.areEqual(this.name.getModel().getValue().getValue(), photoDetailModel.getName().getValue())) {
            List<String> predictedPhotoGuids = this.fusionAISessionCache.getSessionState().getValue().getPredictedPhotoGuids();
            AttachmentHeader attachment = this.model.getValue().getPhoto().getAttachment();
            if (attachment != null && (guid = attachment.getGuid()) != null) {
                str = guid;
            }
            if (predictedPhotoGuids.contains(str)) {
                analyticsService.trackEvent(WorkfilePhotoViewerAnalytics.INSTANCE.PhotoLabelChanged(value3.getPhoto().getClassification().getDisplayLabel(), this.name.getModel().getValue().getValue()));
            }
        }
        this.dirtyBaseline = value3;
    }

    public final void onPhotoDeleted() {
        SharedWorkfilePhotoViewerViewModel sharedWorkfilePhotoViewerViewModel = this.parent;
        AttachmentHeader attachment = this._model.getValue().getPhoto().getAttachment();
        sharedWorkfilePhotoViewerViewModel.onPhotoDeleted$workfileCommon(attachment != null ? attachment.getGuid() : null);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0028  */
    public final void onPhotoChanged(WorkfilePhotoModel photo) {
        FormFieldProperty<String> name;
        String label;
        Intrinsics.checkNotNullParameter(photo, "photo");
        AttachmentHeader attachment = photo.getAttachment();
        if (attachment != null && (label = attachment.getLabel()) != null) {
            this.name.onValueChanged(label, label);
            name = this.name.getModel().getValue();
            if (name == null) {
                name = this._model.getValue().getName();
            }
        } else {
            name = this._model.getValue().getName();
        }
        MutableStateFlow<PhotoDetailModel> mutableStateFlow = this._model;
        mutableStateFlow.setValue(PhotoDetailModel.copy$default(mutableStateFlow.getValue(), photo, name, null, null, 0, false, null, null, null, null, null, null, null, null, null, false, 65532, null));
    }

    public final void onNameChanged(String value) {
        if (Intrinsics.areEqual(this.name.getModel().getValue().getValue(), value)) {
            return;
        }
        this.name.onValueChanged(value, value == null ? "" : value);
        MutableStateFlow<PhotoDetailModel> mutableStateFlow = this._model;
        mutableStateFlow.setValue(PhotoDetailModel.copy$default(mutableStateFlow.getValue(), null, this.name.getModel().getValue(), null, null, 0, false, null, null, null, null, null, null, null, null, null, true, 32765, null));
    }

    public final void onShareWithChanged(PickerItem<Boolean> item) {
        Intrinsics.checkNotNullParameter(item, "item");
        MutableStateFlow<PhotoDetailModel> mutableStateFlow = this._model;
        PhotoDetailModel value = mutableStateFlow.getValue();
        List<PickerItem<Boolean>> shareItems = this._model.getValue().getShareItems();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(shareItems, 10));
        for (PickerItem<Boolean> pickerItem : shareItems) {
            if (Intrinsics.areEqual(pickerItem.getId(), item.getId())) {
                pickerItem = item;
            }
            arrayList.add(pickerItem);
        }
        mutableStateFlow.setValue(PhotoDetailModel.copy$default(value, null, null, null, null, 0, false, null, null, null, null, null, null, null, null, arrayList, true, 16383, null));
        this.parent.onCurrentPhotoDetailModelChanged$workfileCommon(this._model.getValue());
    }

    public final void onNotesChanged(String value) {
        if (Intrinsics.areEqual(this.notes.getModel().getValue().getValue(), value)) {
            return;
        }
        this.notes.onValueChanged(value, value == null ? "" : value);
        MutableStateFlow<PhotoDetailModel> mutableStateFlow = this._model;
        mutableStateFlow.setValue(PhotoDetailModel.copy$default(mutableStateFlow.getValue(), null, null, this.notes.getModel().getValue(), null, 0, false, null, null, null, null, null, null, null, null, null, true, 32763, null));
    }

    public final void onRepairPhaseChanged(PickerItem<RepairPhase> item) {
        PickerItem<RepairPhase> selectedItem = this.repairPhase.getModel().getValue().getSelectedItem();
        if (Intrinsics.areEqual(selectedItem != null ? selectedItem.getValue() : null, item != null ? item.getValue() : null)) {
            return;
        }
        this.repairPhase.onValueChanged(item);
        MutableStateFlow<PhotoDetailModel> mutableStateFlow = this._model;
        mutableStateFlow.setValue(PhotoDetailModel.copy$default(mutableStateFlow.getValue(), null, null, null, this.repairPhase.getModel().getValue(), 0, false, null, null, null, null, null, null, null, null, null, true, 32759, null));
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0057  */
    public final void onMileageChanged(Integer value) {
        String str;
        Integer maxValue = this.model.getValue().getMileage().getMaxValue();
        int iIntValue = maxValue != null ? maxValue.intValue() : Integer.MAX_VALUE;
        int iIntValue2 = value != null ? value.intValue() : 0;
        Integer value2 = iIntValue2 > iIntValue ? this.mileage.getModel().getValue().getValue() : Integer.valueOf(iIntValue2);
        if (value2 != null) {
            str = new DecimalFormatter().format(value2.intValue(), 0, 0, true);
            if (str == null) {
                str = "";
            }
        } else {
            str = "";
        }
        this.mileage.onValueChanged(value2, str);
        MutableStateFlow<PhotoDetailModel> mutableStateFlow = this._model;
        mutableStateFlow.setValue(PhotoDetailModel.copy$default(mutableStateFlow.getValue(), null, null, null, null, 0, false, null, null, null, this.mileage.getModel().getValue(), null, null, null, null, null, false, 65023, null));
    }

    public final void onFuelChanged(int value) {
        MutableStateFlow<PhotoDetailModel> mutableStateFlow = this._model;
        mutableStateFlow.setValue(PhotoDetailModel.copy$default(mutableStateFlow.getValue(), null, null, null, null, value, false, null, null, null, null, null, null, null, null, null, false, 65519, null));
    }

    public final void onLicensePlateNumberChanged(String value) {
        String string;
        String upperCase = null;
        if (value != null && (string = StringsKt.trim((CharSequence) value).toString()) != null) {
            if (string.length() <= 0) {
                string = null;
            }
            if (string != null) {
                upperCase = string.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            }
        }
        this.licensePlateNumber.onValueChanged(upperCase, upperCase == null ? "" : upperCase);
        MutableStateFlow<PhotoDetailModel> mutableStateFlow = this._model;
        mutableStateFlow.setValue(PhotoDetailModel.copy$default(mutableStateFlow.getValue(), null, null, null, null, 0, false, this.licensePlateNumber.getModel().getValue(), null, null, null, null, null, null, null, null, false, 65471, null));
    }

    public final void onLicensePlateStateChanged(PickerItem<String> item) {
        this.licensePlateState.onValueChanged(item);
        MutableStateFlow<PhotoDetailModel> mutableStateFlow = this._model;
        mutableStateFlow.setValue(PhotoDetailModel.copy$default(mutableStateFlow.getValue(), null, null, null, null, 0, false, null, this.licensePlateState.getModel().getValue(), null, null, null, null, null, null, null, false, 65407, null));
    }

    static final Unit onExpirationDateChanged$lambda$0(DateTimeFormatBuilder.WithDateTime Format) {
        Intrinsics.checkNotNullParameter(Format, "$this$Format");
        UnicodeKt.byUnicodePattern(Format, "MM/uuuu");
        return Unit.INSTANCE;
    }

    public final void onExpirationDateChanged(LocalDateTime value) {
        String str;
        FormFieldPropertyViewModel<LocalDateTime> formFieldPropertyViewModel = this.expirationDate;
        if (value == null || (str = LocalDateTimeKt.format(value, LocalDateTime.INSTANCE.Format(new Function1() { // from class: com.cccis.cccone.rfmobilex.workfilecommon.photoDetail.PhotoDetailViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhotoDetailViewModel.onExpirationDateChanged$lambda$0((DateTimeFormatBuilder.WithDateTime) obj);
            }
        }))) == null) {
            str = "";
        }
        formFieldPropertyViewModel.onValueChanged(value, str);
        MutableStateFlow<PhotoDetailModel> mutableStateFlow = this._model;
        mutableStateFlow.setValue(PhotoDetailModel.copy$default(mutableStateFlow.getValue(), null, null, null, null, 0, false, null, null, this.expirationDate.getModel().getValue(), null, null, null, null, null, null, false, 65279, null));
    }
}
