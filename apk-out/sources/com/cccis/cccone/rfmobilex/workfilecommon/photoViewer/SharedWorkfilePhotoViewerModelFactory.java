package com.cccis.cccone.rfmobilex.workfilecommon.photoViewer;

import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.domainObjects.rfcloud.repairOrder.RepairPhase;
import com.cccis.cccone.domainObjects.rfcloud.vehicle.Vehicle;
import com.cccis.cccone.domainObjects.rfcloud.workfile.SopItemHistoryEntry;
import com.cccis.cccone.domainObjects.rfcloud.workfile.WorkFileSopItem;
import com.cccis.cccone.domainObjects.rfcloud.workfile.WorkFileSopPhase;
import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentClassificationType;
import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeader;
import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeaderTagType;
import com.cccis.cccone.rfmobilex.fusionai.domainObjects.VehiclePanel;
import com.cccis.cccone.rfmobilex.workfilecommon.SharedWorkfileModel;
import com.cccis.cccone.rfmobilex.workfilecommon.SharedWorkfileViewModel;
import com.cccis.cccone.rfmobilex.workfilecommon.photoDetail.PhotoDetailModel;
import com.cccis.cccone.xrfmobile.common.SharedAppViewModel;
import com.cccis.cccone.xrfmobile.core.constants.USState;
import com.cccis.cccone.xrfmobile.core.date.LocalDateTime_ExtKt;
import com.cccis.cccone.xrfmobile.core.number.DecimalFormatter;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.DropDownFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldValidationError;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.PickerItem;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.LocalDateTimeKt;
import kotlinx.datetime.format.DateTimeFormatBuilder;
import kotlinx.datetime.format.UnicodeKt;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: SharedWorkfilePhotoViewerModelFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/cccis/cccone/rfmobilex/workfilecommon/photoViewer/SharedWorkfilePhotoViewerModelFactory;", "", "<init>", "()V", "Companion", "workfileCommon"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SharedWorkfilePhotoViewerModelFactory {
    private static final String INVALID_PHOTO_NAME_CHARACTERS = "\"<>:?\u0000\n*'/✓";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final LocalDateTime LICENSE_PLATE_MIN_EXPIRATION_DATE = new LocalDateTime(1951, 1, 1, 0, 0, 0, 0, 64, (DefaultConstructorMarker) null);
    private static final LocalDateTime LICENSE_PLATE_MAX_EXPIRATION_DATE = new LocalDateTime(2050, 12, 31, 0, 0, 0, 0, 64, (DefaultConstructorMarker) null);

    /* JADX INFO: compiled from: SharedWorkfilePhotoViewerModelFactory.kt */
    @Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rJF\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\r2$\u0010\u0012\u001a \u0012\u0004\u0012\u00020\u0005\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00140\u0013H\u0002J.\u0010\u0018\u001a \u0012\u0004\u0012\u00020\u0005\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00140\u00132\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J$\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d0\u001c2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0002J\u0012\u0010#\u001a\u00020\u00052\b\u0010$\u001a\u0004\u0018\u00010\u0007H\u0002J\u001a\u0010%\u001a\u0004\u0018\u00010\u00052\u000e\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/cccis/cccone/rfmobilex/workfilecommon/photoViewer/SharedWorkfilePhotoViewerModelFactory$Companion;", "Lorg/koin/core/component/KoinComponent;", "<init>", "()V", "INVALID_PHOTO_NAME_CHARACTERS", "", "LICENSE_PLATE_MIN_EXPIRATION_DATE", "Lkotlinx/datetime/LocalDateTime;", "LICENSE_PLATE_MAX_EXPIRATION_DATE", "createInstance", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photoViewer/SharedWorkfilePhotoViewerModel;", "attachments", "", "Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentHeader;", "activeAttachmentHeader", "getPhotoInformation", "Lkotlin/Pair;", "attachment", "checklistPhotoIndex", "", "Lkotlin/Triple;", "Lcom/cccis/cccone/domainObjects/rfcloud/workfile/WorkFileSopPhase;", "Lcom/cccis/cccone/domainObjects/rfcloud/workfile/WorkFileSopItem;", "Lcom/cccis/cccone/domainObjects/rfcloud/workfile/SopItemHistoryEntry;", "buildChecklistPhotoIndex", "workfileModel", "Lcom/cccis/cccone/rfmobilex/workfilecommon/SharedWorkfileModel;", "getShareItems", "", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/PickerItem;", "", "workfileViewModel", "Lcom/cccis/cccone/rfmobilex/workfilecommon/SharedWorkfileViewModel;", "photo", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photoViewer/WorkfilePhotoModel;", "formatPhotoCreateDateTime", "localDateTime", "formatDetectedPanelsDisplay", "parts", "workfileCommon"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion implements KoinComponent {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @Override // org.koin.core.component.KoinComponent
        public /* bridge */ Koin getKoin() {
            return super.getKoin();
        }

        /* JADX WARN: Code duplicated, block: B:155:0x0374  */
        /* JADX WARN: Code duplicated, block: B:190:0x0494  */
        public final SharedWorkfilePhotoViewerModel createInstance(List<AttachmentHeader> attachments, AttachmentHeader activeAttachmentHeader) {
            Scope rootScope;
            Scope rootScope2;
            boolean z;
            Object obj;
            RepairPhase repairCompletedPhase;
            Object next;
            PickerItem pickerItem;
            String str;
            Object next2;
            String str2;
            Long mileageIn;
            Long mileageIn2;
            Integer fuelLevel;
            String str3;
            String licensePlateNumber;
            AttachmentHeader attachment;
            String notes;
            String label;
            Map<String, Triple<WorkFileSopPhase, WorkFileSopItem, SopItemHistoryEntry>> map;
            SharedAppViewModel sharedAppViewModel;
            boolean zEquals;
            AttachmentHeader attachment2;
            Intrinsics.checkNotNullParameter(attachments, "attachments");
            Companion companion = this;
            boolean z2 = companion instanceof KoinScopeComponent;
            String str4 = null;
            if (z2) {
                rootScope = ((KoinScopeComponent) companion).getScope();
            } else {
                rootScope = companion.getKoin().getScopeRegistry().getRootScope();
            }
            SharedWorkfileViewModel sharedWorkfileViewModel = (SharedWorkfileViewModel) rootScope.get(Reflection.getOrCreateKotlinClass(SharedWorkfileViewModel.class), null, null);
            if (z2) {
                rootScope2 = ((KoinScopeComponent) companion).getScope();
            } else {
                rootScope2 = companion.getKoin().getScopeRegistry().getRootScope();
            }
            SharedAppViewModel sharedAppViewModel2 = (SharedAppViewModel) rootScope2.get(Reflection.getOrCreateKotlinClass(SharedAppViewModel.class), null, null);
            SharedWorkfileModel value = sharedWorkfileViewModel.getModel().getValue();
            Vehicle vehicle = value.getVehicle();
            LocalDateTime licensePlateExpirationDate = vehicle != null ? vehicle.getLicensePlateExpirationDate() : null;
            Map<String, Triple<WorkFileSopPhase, WorkFileSopItem, SopItemHistoryEntry>> mapBuildChecklistPhotoIndex = buildChecklistPhotoIndex(value);
            List<AttachmentHeader> list = attachments;
            int i = 10;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (true) {
                z = true;
                if (!it.hasNext()) {
                    break;
                }
                AttachmentHeader attachmentHeader = (AttachmentHeader) it.next();
                AttachmentClassificationType classification = attachmentHeader.getClassification();
                if (classification == null) {
                    classification = AttachmentClassificationType.Undefined;
                }
                arrayList.add(new WorkfilePhotoModel(attachmentHeader, classification, true, true, false, true, !sharedAppViewModel2.getIsTech(), (sharedAppViewModel2.getIsTech() || attachmentHeader.isChecklistPhoto()) ? false : true, (sharedAppViewModel2.getIsTech() || attachmentHeader.isChecklistPhoto() || (!value.isCarwiseEnabled() && !value.isCommunicating())) ? false : true, false, false));
            }
            ArrayList arrayList2 = arrayList;
            List<String> codeList = USState.INSTANCE.getCodeList();
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(codeList, 10));
            for (String str5 : codeList) {
                Vehicle vehicle2 = value.getVehicle();
                arrayList3.add(new PickerItem(str5, str5, str5, StringsKt.equals(str5, vehicle2 != null ? vehicle2.getLicensePlateStateCode() : null, true)));
            }
            ArrayList arrayList4 = arrayList3;
            ArrayList<WorkfilePhotoModel> arrayList5 = arrayList2;
            ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList5, 10));
            for (WorkfilePhotoModel workfilePhotoModel : arrayList5) {
                Pair<String, String> photoInformation = SharedWorkfilePhotoViewerModelFactory.INSTANCE.getPhotoInformation(workfilePhotoModel.getAttachment(), mapBuildChecklistPhotoIndex);
                boolean z3 = (sharedAppViewModel2.getIsTech() || ((attachment2 = workfilePhotoModel.getAttachment()) != null && attachment2.isChecklistPhoto() == z)) ? z : false;
                RepairPhase repairStartedPhase = value.getRepairStartedPhase();
                boolean z4 = ((repairStartedPhase == null || repairStartedPhase.isComplete()) && ((repairCompletedPhase = value.getRepairCompletedPhase()) == null || repairCompletedPhase.isComplete() != z)) ? false : z;
                AttachmentHeader attachment3 = workfilePhotoModel.getAttachment();
                String repairPhaseName = attachment3 != null ? attachment3.getRepairPhaseName() : str4;
                List<RepairPhase> repairPhases = value.getRepairPhases();
                ArrayList arrayList7 = new ArrayList();
                for (Object obj2 : repairPhases) {
                    if (!((RepairPhase) obj2).isMilestone()) {
                        arrayList7.add(obj2);
                    }
                }
                ArrayList<RepairPhase> arrayList8 = arrayList7;
                ArrayList arrayList9 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList8, i));
                for (RepairPhase repairPhase : arrayList8) {
                    int i2 = i;
                    String strValueOf = String.valueOf(repairPhase.getId());
                    String name = repairPhase.getName();
                    String str6 = repairPhaseName;
                    if (str6 != null && !StringsKt.isBlank(str6)) {
                        map = mapBuildChecklistPhotoIndex;
                        sharedAppViewModel = sharedAppViewModel2;
                        zEquals = StringsKt.equals(repairPhase.getName(), repairPhaseName, true);
                    } else {
                        map = mapBuildChecklistPhotoIndex;
                        sharedAppViewModel = sharedAppViewModel2;
                        RepairPhase currentRepairPhase = value.getCurrentRepairPhase();
                        zEquals = currentRepairPhase != null && repairPhase.getId() == currentRepairPhase.getId();
                    }
                    arrayList9.add(new PickerItem(strValueOf, name, repairPhase, zEquals));
                    i = i2;
                    mapBuildChecklistPhotoIndex = map;
                    sharedAppViewModel2 = sharedAppViewModel;
                }
                Map<String, Triple<WorkFileSopPhase, WorkFileSopItem, SopItemHistoryEntry>> map2 = mapBuildChecklistPhotoIndex;
                SharedAppViewModel sharedAppViewModel3 = sharedAppViewModel2;
                int i3 = i;
                ArrayList arrayList10 = arrayList9;
                AttachmentHeader attachment4 = workfilePhotoModel.getAttachment();
                String label2 = attachment4 != null ? attachment4.getLabel() : null;
                AttachmentHeader attachment5 = workfilePhotoModel.getAttachment();
                FormFieldProperty formFieldProperty = new FormFieldProperty("name", "Name:", (Object) label2, (attachment5 == null || (label = attachment5.getLabel()) == null) ? "" : label, (String) null, false, (Integer) 50, (Object) null, (Object) null, !z3, z3, false, false, (FormFieldValidationError) null, (LocalDateTime) null, false, SharedWorkfilePhotoViewerModelFactory.INVALID_PHOTO_NAME_CHARACTERS, 63920, (DefaultConstructorMarker) null);
                AttachmentHeader attachment6 = workfilePhotoModel.getAttachment();
                String notes2 = attachment6 != null ? attachment6.getNotes() : null;
                AttachmentHeader attachment7 = workfilePhotoModel.getAttachment();
                FormFieldProperty formFieldProperty2 = new FormFieldProperty("notes", EventNames.Categories.EVENT_CATEGORY_NAME_NOTES, (Object) notes2, (attachment7 == null || (notes = attachment7.getNotes()) == null) ? "" : notes, (String) null, false, (Integer) 1000, (Object) null, (Object) null, !z3, z3, false, false, (FormFieldValidationError) null, (LocalDateTime) null, false, (String) null, 129456, (DefaultConstructorMarker) null);
                List listEmptyList = z4 ? CollectionsKt.emptyList() : arrayList10;
                String repairOrderNumber = value.getRepairOrderNumber();
                boolean z5 = (repairOrderNumber == null || repairOrderNumber.length() == 0 || sharedAppViewModel3.getRepairer().getIsEstimatingOnly() || (attachment = workfilePhotoModel.getAttachment()) == null || attachment.isChecklistPhoto()) ? false : true;
                if (z4) {
                    pickerItem = null;
                } else {
                    Iterator it2 = arrayList10.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (!((PickerItem) next).isSelected());
                    pickerItem = (PickerItem) next;
                }
                DropDownFieldProperty dropDownFieldProperty = new DropDownFieldProperty("repairPhase", "Repair Phase", pickerItem, (String) null, listEmptyList, false, !sharedAppViewModel3.getIsTech(), sharedAppViewModel3.getIsTech(), false, z5, (FormFieldValidationError) null, 1280, (DefaultConstructorMarker) null);
                Vehicle vehicle3 = value.getVehicle();
                String licensePlateNumber2 = vehicle3 != null ? vehicle3.getLicensePlateNumber() : null;
                Vehicle vehicle4 = value.getVehicle();
                if (vehicle4 == null || (licensePlateNumber = vehicle4.getLicensePlateNumber()) == null) {
                    str = "";
                } else {
                    String upperCase = licensePlateNumber.toUpperCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                    if (upperCase == null) {
                        str = "";
                    } else {
                        str = upperCase;
                    }
                }
                FormFieldProperty formFieldProperty3 = new FormFieldProperty("plateNumber", "License Plate", (Object) licensePlateNumber2, str, (String) null, false, Integer.valueOf(i3), (Object) null, (Object) null, !sharedAppViewModel3.getIsTech(), sharedAppViewModel3.getIsTech(), false, false, (FormFieldValidationError) null, (LocalDateTime) null, false, (String) null, 129456, (DefaultConstructorMarker) null);
                Iterator it3 = arrayList4.iterator();
                do {
                    if (!it3.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it3.next();
                } while (!((PickerItem) next2).isSelected());
                DropDownFieldProperty dropDownFieldProperty2 = new DropDownFieldProperty("stateCode", "State", (PickerItem) next2, (String) null, (List) arrayList4, false, !sharedAppViewModel3.getIsTech(), sharedAppViewModel3.getIsTech(), false, true, (FormFieldValidationError) null, 1320, (DefaultConstructorMarker) null);
                FormFieldProperty formFieldProperty4 = new FormFieldProperty("expires", "Expires", (Object) licensePlateExpirationDate, (licensePlateExpirationDate == null || (str3 = LocalDateTimeKt.format(licensePlateExpirationDate, LocalDateTime.INSTANCE.Format(new Function1() { // from class: com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.SharedWorkfilePhotoViewerModelFactory$Companion$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return SharedWorkfilePhotoViewerModelFactory.Companion.createInstance$lambda$2$4((DateTimeFormatBuilder.WithDateTime) obj3);
                    }
                }))) == null) ? "" : str3, (String) null, false, (Integer) null, (Object) SharedWorkfilePhotoViewerModelFactory.LICENSE_PLATE_MIN_EXPIRATION_DATE, (Object) SharedWorkfilePhotoViewerModelFactory.LICENSE_PLATE_MAX_EXPIRATION_DATE, !sharedAppViewModel3.getIsTech(), sharedAppViewModel3.getIsTech(), false, false, (FormFieldValidationError) null, (LocalDateTime) null, false, (String) null, 129136, (DefaultConstructorMarker) null);
                Vehicle vehicle5 = value.getVehicle();
                int iIntValue = (vehicle5 == null || (fuelLevel = vehicle5.getFuelLevel()) == null) ? -1 : fuelLevel.intValue();
                boolean z6 = !sharedAppViewModel3.getIsTech();
                Vehicle vehicle6 = value.getVehicle();
                Integer numValueOf = (vehicle6 == null || (mileageIn2 = vehicle6.getMileageIn()) == null) ? null : Integer.valueOf((int) mileageIn2.longValue());
                Vehicle vehicle7 = value.getVehicle();
                if (vehicle7 == null || (mileageIn = vehicle7.getMileageIn()) == null) {
                    str2 = "";
                } else {
                    String str7 = new DecimalFormatter().format(mileageIn.longValue(), 0, 0, true);
                    if (str7 == null) {
                        str2 = "";
                    } else {
                        str2 = str7;
                    }
                }
                FormFieldProperty formFieldProperty5 = new FormFieldProperty("mileage", "Mileage In", (Object) numValueOf, str2, (String) null, false, (Integer) null, (Object) null, (Object) 9999999, !sharedAppViewModel3.getIsTech(), sharedAppViewModel3.getIsTech(), false, false, (FormFieldValidationError) null, (LocalDateTime) null, false, (String) null, 129264, (DefaultConstructorMarker) null);
                Companion companion2 = SharedWorkfilePhotoViewerModelFactory.INSTANCE;
                AttachmentHeader attachment8 = workfilePhotoModel.getAttachment();
                String photoCreateDateTime = companion2.formatPhotoCreateDateTime(attachment8 != null ? attachment8.getCreateDateTime() : null);
                Companion companion3 = SharedWorkfilePhotoViewerModelFactory.INSTANCE;
                AttachmentHeader attachment9 = workfilePhotoModel.getAttachment();
                arrayList6.add(new PhotoDetailModel(workfilePhotoModel, formFieldProperty, formFieldProperty2, dropDownFieldProperty, iIntValue, z6, formFieldProperty3, dropDownFieldProperty2, formFieldProperty4, formFieldProperty5, photoCreateDateTime, companion3.formatDetectedPanelsDisplay(attachment9 != null ? attachment9.getParts() : null), photoInformation != null ? photoInformation.getFirst() : null, photoInformation != null ? photoInformation.getSecond() : null, (List) SharedWorkfilePhotoViewerModelFactory.INSTANCE.getShareItems(sharedWorkfileViewModel, workfilePhotoModel), false, 32768, (DefaultConstructorMarker) null));
                i = i3;
                z = true;
                mapBuildChecklistPhotoIndex = map2;
                sharedAppViewModel2 = sharedAppViewModel3;
                str4 = null;
            }
            ArrayList arrayList11 = arrayList6;
            Iterator it4 = arrayList11.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    obj = null;
                    break;
                }
                Object next3 = it4.next();
                AttachmentHeader attachment10 = ((PhotoDetailModel) next3).getPhoto().getAttachment();
                if (Intrinsics.areEqual(attachment10 != null ? attachment10.getGuid() : null, activeAttachmentHeader != null ? activeAttachmentHeader.getGuid() : null)) {
                    obj = next3;
                    break;
                }
            }
            PhotoDetailModel photoDetailModel = (PhotoDetailModel) obj;
            if (photoDetailModel == null) {
                photoDetailModel = (PhotoDetailModel) CollectionsKt.firstOrNull((List) arrayList11);
            }
            return new SharedWorkfilePhotoViewerModel((List) arrayList11, (List) null, photoDetailModel, false, false, 26, (DefaultConstructorMarker) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit createInstance$lambda$2$4(DateTimeFormatBuilder.WithDateTime Format) {
            Intrinsics.checkNotNullParameter(Format, "$this$Format");
            UnicodeKt.byUnicodePattern(Format, "MM/uuuu");
            return Unit.INSTANCE;
        }

        private final Pair<String, String> getPhotoInformation(AttachmentHeader attachment, Map<String, Triple<WorkFileSopPhase, WorkFileSopItem, SopItemHistoryEntry>> checklistPhotoIndex) {
            if (attachment != null && attachment.isChecklistPhoto()) {
                if ((attachment != null ? attachment.getGuid() : null) != null) {
                    String lowerCase = attachment.getGuid().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    Triple<WorkFileSopPhase, WorkFileSopItem, SopItemHistoryEntry> triple = checklistPhotoIndex.get(lowerCase);
                    if (triple == null) {
                        return null;
                    }
                    WorkFileSopPhase first = triple.getFirst();
                    WorkFileSopItem second = triple.getSecond();
                    String str = "Checklist: " + first.getSopPhaseName();
                    String sopItemDescription = second.getSopItemDescription();
                    if (sopItemDescription == null) {
                        sopItemDescription = "";
                    }
                    return new Pair<>(str, sopItemDescription);
                }
            }
            return null;
        }

        private final Map<String, Triple<WorkFileSopPhase, WorkFileSopItem, SopItemHistoryEntry>> buildChecklistPhotoIndex(SharedWorkfileModel workfileModel) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (WorkFileSopPhase workFileSopPhase : workfileModel.getSopPhases()) {
                for (WorkFileSopItem workFileSopItem : workFileSopPhase.getItems()) {
                    for (SopItemHistoryEntry sopItemHistoryEntry : workFileSopItem.getHistoryItems()) {
                        if (sopItemHistoryEntry.getAttachmentGuid() != null) {
                            String attachmentGuid = sopItemHistoryEntry.getAttachmentGuid();
                            Intrinsics.checkNotNull(attachmentGuid);
                            String lowerCase = attachmentGuid.toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                            linkedHashMap.put(lowerCase, new Triple(workFileSopPhase, workFileSopItem, sopItemHistoryEntry));
                        }
                    }
                }
            }
            return linkedHashMap;
        }

        private final List<PickerItem<Boolean>> getShareItems(SharedWorkfileViewModel workfileViewModel, WorkfilePhotoModel photo) {
            SharedWorkfileModel value = workfileViewModel.getModel().getValue();
            ArrayList arrayList = new ArrayList();
            if (value.isCarwiseEnabled()) {
                AttachmentHeader attachment = photo.getAttachment();
                Boolean boolValueOf = Boolean.valueOf(attachment != null ? attachment.isVisibleCustomer() : false);
                AttachmentHeader attachment2 = photo.getAttachment();
                arrayList.add(new PickerItem("customer", "Share with Customer", boolValueOf, attachment2 != null ? attachment2.isVisibleCustomer() : false));
            }
            if (value.isCommunicating()) {
                AttachmentHeader attachment3 = photo.getAttachment();
                Boolean boolValueOf2 = Boolean.valueOf((attachment3 != null ? attachment3.getTagType() : null) == AttachmentHeaderTagType.IncludeWithWorkFile);
                AttachmentHeader attachment4 = photo.getAttachment();
                arrayList.add(new PickerItem("insurance", "Share with Insurance", boolValueOf2, (attachment4 != null ? attachment4.getTagType() : null) == AttachmentHeaderTagType.IncludeWithWorkFile));
            }
            return arrayList;
        }

        private final String formatPhotoCreateDateTime(LocalDateTime localDateTime) {
            if (localDateTime == null) {
                return "";
            }
            String asRelativeDay = LocalDateTime_ExtKt.formatAsRelativeDay(localDateTime);
            String lowerCase = localDateTime.m13654getMonth().name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (lowerCase.length() > 0) {
                StringBuilder sb = new StringBuilder();
                String strValueOf = String.valueOf(lowerCase.charAt(0));
                Intrinsics.checkNotNull(strValueOf, "null cannot be cast to non-null type java.lang.String");
                String upperCase = strValueOf.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                sb.append((Object) upperCase);
                String strSubstring = lowerCase.substring(1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                sb.append(strSubstring);
                lowerCase = sb.toString();
            }
            return asRelativeDay + " - " + lowerCase + ServerSentEventKt.SPACE + localDateTime.getDay() + ", " + localDateTime.getYear() + " - " + LocalDateTime_ExtKt.toStandardTimeString(localDateTime);
        }

        private final String formatDetectedPanelsDisplay(List<String> parts) {
            VehiclePanel next;
            List<String> list = parts;
            if (list == null || list.isEmpty()) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (String str : parts) {
                Iterator<VehiclePanel> it = VehiclePanel.getEntries().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!StringsKt.equals(next.name(), str, true));
                VehiclePanel vehiclePanel = next;
                String description = vehiclePanel != null ? vehiclePanel.getDescription() : null;
                if (description != null) {
                    arrayList.add(description);
                }
            }
            ArrayList arrayList2 = arrayList;
            if (arrayList2.isEmpty()) {
                return null;
            }
            return "Parts: " + CollectionsKt.joinToString$default(CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.SharedWorkfilePhotoViewerModelFactory$Companion$formatDetectedPanelsDisplay$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    String lowerCase = ((String) t).toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    String lowerCase2 = ((String) t2).toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    return ComparisonsKt.compareValues(lowerCase, lowerCase2);
                }
            }), ", ", null, null, 0, null, null, 62, null);
        }
    }
}
