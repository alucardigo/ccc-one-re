package com.cccis.cccone.views.workFile.photoViewer.viewModel;

import android.content.Context;
import com.cccis.cccone.p002domainobjects.AttachmentClassificationType;
import com.cccis.cccone.p002domainobjects.AttachmentClassificationTypeKt;
import com.cccis.cccone.p002domainobjects.ClientDeploymentFeatureCodes;
import com.cccis.cccone.p002domainobjects.Vehicle;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import com.cccis.cccone.services.clientFeature.IClientFeatureService;
import com.cccis.cccone.views.workFile.photoDetail.fuel.WorkfilePhotoDetailViewState;
import com.cccis.cccone.views.workFile.photoDetail.viewModel.WorkfilePhotoDetailViewModel;
import com.cccis.cccone.views.workFile.photoDetail.viewModel.WorkfilePhotoDetailViewModelFactory;
import com.cccis.framework.core.common.collections.CollectionExtensionsKt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfilePhotoViewerViewModelFactory.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000h\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\"\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005\u001a\f\u0010\b\u001a\u00020\u0003*\u0004\u0018\u00010\t\u001aR\u0010\n\u001a\u00020\u000b*\u00020\f2\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u000e\u001a\"\u0010\u0017\u001a\u0010\u0012\f\u0012\n \u0019*\u0004\u0018\u00010\u00180\u00180\u0005*\u00020\f2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002\u001a\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\t0\u0005\u001a\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\t0\u0005\u001a\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\t0\u0005\u001a8\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00180\u00052\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\u0014\u001a\u00020\u0015\u001a\u001b\u0010\"\u001a\u00020#*\u00020\u00182\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f¢\u0006\u0002\u0010$\u001a\f\u0010\"\u001a\u00020%*\u00020&H\u0002¨\u0006'"}, d2 = {"computePhotoViewerStartIndex", "", "selectedPhotoGuid", "", "attachments", "", "Lcom/cccis/cccone/views/workFile/photoDetail/viewModel/WorkfilePhotoDetailViewModel;", "Lcom/cccis/cccone/views/workFile/photoDetail/fuel/WorkfilePhotoDetailViewState;", "toToolbarTitle", "Lcom/cccis/cccone/domainobjects/AttachmentClassificationType;", "toWorkfilePhotoViewerViewModel", "Lcom/cccis/cccone/views/workFile/photoViewer/viewModel/WorkfilePhotoViewerViewModel;", "Lcom/cccis/cccone/domainobjects/WorkFile;", "isAssignment", "", "isTech", "isCarwiseEnabled", "context", "Landroid/content/Context;", "defaultStateCode", "clientFeatureService", "Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;", "singlePhoto", "getSingleAttachmentList", "Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "kotlin.jvm.PlatformType", "getAttachmentTypesForExterior", "getAttachmentTypesForDamage", "getAttachmentTypesForVehicle", "createPhotoViewerAttachmentList", "workfileId", "", "factory", "Lcom/cccis/cccone/views/workFile/photoDetail/viewModel/WorkfilePhotoDetailViewModelFactory;", "toModel", "Lcom/cccis/cccone/views/workFile/photoViewer/viewModel/WorkfileAttachmentViewModel;", "(Lcom/cccis/cccone/domainobjects/WorkFileAttachment;Ljava/lang/Long;)Lcom/cccis/cccone/views/workFile/photoViewer/viewModel/WorkfileAttachmentViewModel;", "Lcom/cccis/cccone/views/workFile/photoViewer/viewModel/VehicleModel;", "Lcom/cccis/cccone/domainobjects/Vehicle;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class WorkfilePhotoViewerViewModelFactoryKt {

    /* JADX INFO: compiled from: WorkfilePhotoViewerViewModelFactory.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AttachmentClassificationType.values().length];
            try {
                iArr[AttachmentClassificationType.Odometer.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AttachmentClassificationType.Fuel.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AttachmentClassificationType.LicensePlate.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final String toToolbarTitle(AttachmentClassificationType attachmentClassificationType) {
        int i = attachmentClassificationType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[attachmentClassificationType.ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            return attachmentClassificationType.toString();
        }
        return "Photo Details";
    }

    public static /* synthetic */ WorkfilePhotoViewerViewModel toWorkfilePhotoViewerViewModel$default(WorkFile workFile, String str, boolean z, boolean z2, boolean z3, Context context, String str2, IClientFeatureService iClientFeatureService, boolean z4, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        if ((i & 8) != 0) {
            z3 = false;
        }
        if ((i & 128) != 0) {
            z4 = false;
        }
        return toWorkfilePhotoViewerViewModel(workFile, str, z, z2, z3, context, str2, iClientFeatureService, z4);
    }

    public static final WorkfilePhotoViewerViewModel toWorkfilePhotoViewerViewModel(WorkFile workFile, String selectedPhotoGuid, boolean z, boolean z2, boolean z3, Context context, String defaultStateCode, IClientFeatureService clientFeatureService, boolean z4) throws IOException {
        List<WorkFileAttachment> attachments;
        Intrinsics.checkNotNullParameter(workFile, "<this>");
        Intrinsics.checkNotNullParameter(selectedPhotoGuid, "selectedPhotoGuid");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(defaultStateCode, "defaultStateCode");
        Intrinsics.checkNotNullParameter(clientFeatureService, "clientFeatureService");
        WorkfilePhotoDetailViewModelFactory workfilePhotoDetailViewModelFactory = new WorkfilePhotoDetailViewModelFactory(z, z2, z3, workFile, context, defaultStateCode);
        if (z4) {
            attachments = getSingleAttachmentList(workFile, selectedPhotoGuid);
        } else {
            attachments = workFile.attachments;
            Intrinsics.checkNotNullExpressionValue(attachments, "attachments");
        }
        Long id = workFile.id;
        Intrinsics.checkNotNullExpressionValue(id, "id");
        List<WorkfilePhotoDetailViewModel<WorkfilePhotoDetailViewState>> listCreatePhotoViewerAttachmentList = createPhotoViewerAttachmentList(attachments, id.longValue(), workfilePhotoDetailViewModelFactory, clientFeatureService);
        Vehicle vehicleInfo = workFile.vehicleInfo;
        Intrinsics.checkNotNullExpressionValue(vehicleInfo, "vehicleInfo");
        VehicleModel model = toModel(vehicleInfo);
        int iComputePhotoViewerStartIndex = z4 ? 0 : computePhotoViewerStartIndex(selectedPhotoGuid, listCreatePhotoViewerAttachmentList);
        Long id2 = workFile.id;
        Intrinsics.checkNotNullExpressionValue(id2, "id");
        return new WorkfilePhotoViewerViewModel(id2.longValue(), listCreatePhotoViewerAttachmentList, model, iComputePhotoViewerStartIndex, z2);
    }

    private static final List<WorkFileAttachment> getSingleAttachmentList(WorkFile workFile, String str) {
        List<WorkFileAttachment> attachments = workFile.attachments;
        Intrinsics.checkNotNullExpressionValue(attachments, "attachments");
        for (Object obj : attachments) {
            if (Intrinsics.areEqual(((WorkFileAttachment) obj).guid, str)) {
                return CollectionsKt.listOf(obj);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public static final List<AttachmentClassificationType> getAttachmentTypesForExterior() {
        return CollectionsKt.listOf((Object[]) new AttachmentClassificationType[]{AttachmentClassificationType.LeftFront, AttachmentClassificationType.Front, AttachmentClassificationType.RightFront, AttachmentClassificationType.LeftFender, AttachmentClassificationType.RightFender, AttachmentClassificationType.LeftSide, AttachmentClassificationType.RightSide, AttachmentClassificationType.LeftQuarterPanel, AttachmentClassificationType.RightQuarterPanel, AttachmentClassificationType.LeftRear, AttachmentClassificationType.Rear, AttachmentClassificationType.RightRear});
    }

    public static final List<AttachmentClassificationType> getAttachmentTypesForDamage() {
        return CollectionsKt.listOf((Object[]) new AttachmentClassificationType[]{AttachmentClassificationType.DamageLeft, AttachmentClassificationType.DamageCenter, AttachmentClassificationType.DamageRight});
    }

    public static final List<AttachmentClassificationType> getAttachmentTypesForVehicle() {
        return CollectionsKt.listOf((Object[]) new AttachmentClassificationType[]{AttachmentClassificationType.LicensePlate, AttachmentClassificationType.Odometer, AttachmentClassificationType.VinNumber, AttachmentClassificationType.Exterior, AttachmentClassificationType.Interior, AttachmentClassificationType.OilChangeSticker, AttachmentClassificationType.HeadRests, AttachmentClassificationType.NamePlate, AttachmentClassificationType.Fuel, AttachmentClassificationType.DashPlate});
    }

    public static final List<WorkfilePhotoDetailViewModel<WorkfilePhotoDetailViewState>> createPhotoViewerAttachmentList(List<? extends WorkFileAttachment> attachments, long j, WorkfilePhotoDetailViewModelFactory factory, IClientFeatureService clientFeatureService) throws IOException {
        Object next;
        WorkfileAttachmentViewModel model;
        Object next2;
        WorkfileAttachmentViewModel model2;
        Object next3;
        WorkfileAttachmentViewModel model3;
        Intrinsics.checkNotNullParameter(attachments, "attachments");
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(clientFeatureService, "clientFeatureService");
        List<AttachmentClassificationType> attachmentTypesForExterior = getAttachmentTypesForExterior();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = attachmentTypesForExterior.iterator();
        while (true) {
            WorkfilePhotoDetailViewModel<WorkfilePhotoDetailViewState> workfilePhotoDetailViewModelCreateInstance = null;
            if (!it.hasNext()) {
                break;
            }
            AttachmentClassificationType attachmentClassificationType = (AttachmentClassificationType) it.next();
            String toolbarTitle = toToolbarTitle(attachmentClassificationType);
            Iterator<T> it2 = attachments.iterator();
            do {
                if (!it2.hasNext()) {
                    next3 = null;
                    break;
                }
                next3 = it2.next();
            } while (((WorkFileAttachment) next3).classification != attachmentClassificationType);
            WorkFileAttachment workFileAttachment = (WorkFileAttachment) next3;
            if (workFileAttachment != null && (model3 = toModel(workFileAttachment, Long.valueOf(j))) != null) {
                workfilePhotoDetailViewModelCreateInstance = factory.createInstance(model3, toolbarTitle);
            }
            if (workfilePhotoDetailViewModelCreateInstance != null) {
                arrayList.add(workfilePhotoDetailViewModelCreateInstance);
            }
        }
        ArrayList arrayList2 = arrayList;
        List<AttachmentClassificationType> attachmentTypesForDamage = getAttachmentTypesForDamage();
        ArrayList arrayList3 = new ArrayList();
        for (AttachmentClassificationType attachmentClassificationType2 : attachmentTypesForDamage) {
            String toolbarTitle2 = toToolbarTitle(attachmentClassificationType2);
            Iterator<T> it3 = attachments.iterator();
            do {
                if (!it3.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it3.next();
            } while (((WorkFileAttachment) next2).classification != attachmentClassificationType2);
            WorkFileAttachment workFileAttachment2 = (WorkFileAttachment) next2;
            WorkfilePhotoDetailViewModel<WorkfilePhotoDetailViewState> workfilePhotoDetailViewModelCreateInstance2 = (workFileAttachment2 == null || (model2 = toModel(workFileAttachment2, Long.valueOf(j))) == null) ? null : factory.createInstance(model2, toolbarTitle2);
            if (workfilePhotoDetailViewModelCreateInstance2 != null) {
                arrayList3.add(workfilePhotoDetailViewModelCreateInstance2);
            }
        }
        ArrayList arrayList4 = arrayList3;
        List<AttachmentClassificationType> attachmentTypesForVehicle = getAttachmentTypesForVehicle();
        ArrayList arrayList5 = new ArrayList();
        for (AttachmentClassificationType attachmentClassificationType3 : attachmentTypesForVehicle) {
            String toolbarTitle3 = toToolbarTitle(attachmentClassificationType3);
            Iterator<T> it4 = attachments.iterator();
            do {
                if (!it4.hasNext()) {
                    next = null;
                    break;
                }
                next = it4.next();
            } while (((WorkFileAttachment) next).classification != attachmentClassificationType3);
            WorkFileAttachment workFileAttachment3 = (WorkFileAttachment) next;
            WorkfilePhotoDetailViewModel<WorkfilePhotoDetailViewState> workfilePhotoDetailViewModelCreateInstance3 = (workFileAttachment3 == null || (model = toModel(workFileAttachment3, Long.valueOf(j))) == null) ? null : factory.createInstance(model, toolbarTitle3);
            if (workfilePhotoDetailViewModelCreateInstance3 != null) {
                arrayList5.add(workfilePhotoDetailViewModelCreateInstance3);
            }
        }
        ArrayList arrayList6 = arrayList5;
        ArrayList arrayList7 = new ArrayList();
        for (Object obj : attachments) {
            if (AttachmentClassificationTypeKt.isNullOrUndefinedType(((WorkFileAttachment) obj).classification)) {
                arrayList7.add(obj);
            }
        }
        List listSortedWith = CollectionsKt.sortedWith(arrayList7, new Comparator() { // from class: com.cccis.cccone.views.workFile.photoViewer.viewModel.WorkfilePhotoViewerViewModelFactoryKt$createPhotoViewerAttachmentList$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((WorkFileAttachment) t).createDateTime, ((WorkFileAttachment) t2).createDateTime);
            }
        });
        List listCompactMap = CollectionExtensionsKt.compactMap(listSortedWith, new Function1() { // from class: com.cccis.cccone.views.workFile.photoViewer.viewModel.WorkfilePhotoViewerViewModelFactoryKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return WorkfilePhotoViewerViewModelFactoryKt.createPhotoViewerAttachmentList$lambda$5((WorkFileAttachment) obj2);
            }
        });
        List listCompactMap2 = CollectionExtensionsKt.compactMap(listSortedWith, new Function1() { // from class: com.cccis.cccone.views.workFile.photoViewer.viewModel.WorkfilePhotoViewerViewModelFactoryKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return WorkfilePhotoViewerViewModelFactoryKt.createPhotoViewerAttachmentList$lambda$6((WorkFileAttachment) obj2);
            }
        });
        List list = listCompactMap;
        ArrayList arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it5 = list.iterator();
        while (it5.hasNext()) {
            WorkfileAttachmentViewModel model4 = toModel((WorkFileAttachment) it5.next(), Long.valueOf(j));
            arrayList8.add(factory.createInstance(model4, toToolbarTitle(model4.getClassification())));
        }
        List listSortedWith2 = CollectionsKt.sortedWith(arrayList8, new Comparator() { // from class: com.cccis.cccone.views.workFile.photoViewer.viewModel.WorkfilePhotoViewerViewModelFactoryKt$createPhotoViewerAttachmentList$$inlined$sortedBy$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((WorkfilePhotoDetailViewModel) t).getAttachment().getCreateDateTime(), ((WorkfilePhotoDetailViewModel) t2).getAttachment().getCreateDateTime());
            }
        });
        List list2 = listCompactMap2;
        ArrayList arrayList9 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it6 = list2.iterator();
        while (it6.hasNext()) {
            WorkfileAttachmentViewModel model5 = toModel((WorkFileAttachment) it6.next(), Long.valueOf(j));
            arrayList9.add(factory.createInstance(model5, toToolbarTitle(model5.getClassification())));
        }
        List listSortedWith3 = CollectionsKt.sortedWith(arrayList9, new Comparator() { // from class: com.cccis.cccone.views.workFile.photoViewer.viewModel.WorkfilePhotoViewerViewModelFactoryKt$createPhotoViewerAttachmentList$$inlined$sortedBy$3
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((WorkfilePhotoDetailViewModel) t).getAttachment().getCreateDateTime(), ((WorkfilePhotoDetailViewModel) t2).getAttachment().getCreateDateTime());
            }
        });
        ArrayList arrayList10 = new ArrayList();
        arrayList10.addAll(arrayList2);
        if (!clientFeatureService.isClientFeatureEnabled(ClientDeploymentFeatureCodes.DisableDamagePhotos)) {
            arrayList10.addAll(arrayList4);
        }
        arrayList10.addAll(arrayList6);
        arrayList10.addAll(listSortedWith2);
        arrayList10.addAll(listSortedWith3);
        return arrayList10;
    }

    static final WorkFileAttachment createPhotoViewerAttachmentList$lambda$5(WorkFileAttachment att) {
        Intrinsics.checkNotNullParameter(att, "att");
        if (att.isChecklistPhoto()) {
            return att;
        }
        return null;
    }

    static final WorkFileAttachment createPhotoViewerAttachmentList$lambda$6(WorkFileAttachment att) {
        Intrinsics.checkNotNullParameter(att, "att");
        if (att.isChecklistPhoto()) {
            return null;
        }
        return att;
    }

    public static /* synthetic */ WorkfileAttachmentViewModel toModel$default(WorkFileAttachment workFileAttachment, Long l, int i, Object obj) {
        if ((i & 1) != 0) {
            l = null;
        }
        return toModel(workFileAttachment, l);
    }

    public static final WorkfileAttachmentViewModel toModel(WorkFileAttachment workFileAttachment, Long l) {
        Intrinsics.checkNotNullParameter(workFileAttachment, "<this>");
        Long l2 = l == null ? workFileAttachment.workFileID : l;
        Intrinsics.checkNotNull(l2);
        long jLongValue = l2.longValue();
        Date createDateTime = workFileAttachment.createDateTime;
        Intrinsics.checkNotNullExpressionValue(createDateTime, "createDateTime");
        String guid = workFileAttachment.guid;
        Intrinsics.checkNotNullExpressionValue(guid, "guid");
        return new WorkfileAttachmentViewModel(jLongValue, createDateTime, guid, workFileAttachment.isVisibleCustomer(), workFileAttachment.isVisibleInsurance(), workFileAttachment.label, workFileAttachment.repairPhaseName, workFileAttachment.classification, workFileAttachment.tagType, workFileAttachment.internalAttachmentTypeCode, workFileAttachment.isPrimary, Boolean.valueOf(workFileAttachment.getOriginalIsVisibleCustomer()), workFileAttachment.getOriginalTagType(), workFileAttachment.notes);
    }

    private static final VehicleModel toModel(Vehicle vehicle) {
        return new VehicleModel(vehicle.cccRefID, vehicle.typeCode, vehicle.vin, vehicle.year, vehicle.primaryPOI, vehicle.secondaryPOI, vehicle.productionDate, vehicle.isDrivable, vehicle.condition, vehicle.fuelLevel, vehicle.interiorColor, vehicle.exteriorColor, vehicle.trimCode, vehicle.paintCode, vehicle.licensePlateStateCode, vehicle.licensePlateNumber, vehicle.mileageIn, vehicle.licensePlateExpirationDate);
    }

    public static final int computePhotoViewerStartIndex(String selectedPhotoGuid, List<? extends WorkfilePhotoDetailViewModel<WorkfilePhotoDetailViewState>> attachments) {
        Intrinsics.checkNotNullParameter(selectedPhotoGuid, "selectedPhotoGuid");
        Intrinsics.checkNotNullParameter(attachments, "attachments");
        Iterator<? extends WorkfilePhotoDetailViewModel<WorkfilePhotoDetailViewState>> it = attachments.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (Intrinsics.areEqual(selectedPhotoGuid, it.next().getAttachment().getGuid())) {
                return i;
            }
            i++;
        }
        return -1;
    }
}
