package com.cccis.cccone.views.workFile.viewModels;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.p002domainobjects.InsuranceCompany;
import com.cccis.cccone.p002domainobjects.PointOfImpact;
import com.cccis.cccone.p002domainobjects.RepairFacility;
import com.cccis.cccone.p002domainobjects.Vehicle;
import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import com.cccis.cccone.p002domainobjects.repairer.RepairerSetting;
import com.cccis.cccone.p002domainobjects.workfile.predictTotalLoss.RFAppPredictionVehicleInfo;
import com.cccis.cccone.p002domainobjects.workfile.predictTotalLoss.TotalLossPredictionResult;
import com.cccis.cccone.views.workFile.areas.overview.viewModels.OverviewInsuranceViewModelKt;
import com.cccis.cccone.views.workFile.areas.overview.viewModels.WorkfileOverviewViewModel;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.ExteriorPhotosViewModel;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.PhotoThumbnailViewModel;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.VehiclePhotosViewModel;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.WorkfilePhotosTabViewModel;
import com.cccis.cccone.views.workFile.models.WorkfilePhotosModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileViewModel+PredictTotalLoss.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\u0012\u0010\u0003\u001a\u00020\u0004*\u00020\u0002H\u0086@¢\u0006\u0002\u0010\u0005\u001a\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007*\b\u0012\u0004\u0012\u00020\t0\u0007\u001a\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f\u001a\u001e\u0010\u0010\u001a\u00020\u0011*\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u000b¨\u0006\u0015"}, d2 = {"canPredictTotalLoss", "", "Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;", "attemptPredictTotalLoss", "", "(Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fromThumbnailViewModelToAttachment", "", "Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoThumbnailViewModel;", "getZipCode", "", "appVM", "Lcom/cccis/cccone/app/AppViewModel;", "overviewViewModel", "Lcom/cccis/cccone/views/workFile/areas/overview/viewModels/WorkfileOverviewViewModel;", "toPredictionVehicleInfo", "Lcom/cccis/cccone/domainobjects/workfile/predictTotalLoss/RFAppPredictionVehicleInfo;", "Lcom/cccis/cccone/domainobjects/Vehicle;", "zipCode", "stateCode", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class WorkfileViewModel_PredictTotalLossKt {
    public static final boolean canPredictTotalLoss(WorkfileViewModel workfileViewModel) {
        RepairerSetting repairerSetting;
        Intrinsics.checkNotNullParameter(workfileViewModel, "<this>");
        if (!workfileViewModel.isTotalLossAvailable() || (repairerSetting = workfileViewModel.getAppViewModel().getRepairerSetting()) == null || !repairerSetting.isTotalLossPredictionEnabled()) {
            return false;
        }
        TotalLossPredictionResult totalLossPredictionResult = workfileViewModel.getWorkfile().totalLossPredictionResult;
        String totalLossPredictionCode = totalLossPredictionResult != null ? totalLossPredictionResult.getTotalLossPredictionCode() : null;
        return totalLossPredictionCode == null || totalLossPredictionCode.length() == 0;
    }

    public static final Object attemptPredictTotalLoss(WorkfileViewModel workfileViewModel, Continuation<? super Unit> continuation) {
        String str;
        String str2;
        VehiclePhotosViewModel vehicle;
        if (canPredictTotalLoss(workfileViewModel)) {
            InsuranceCompany insuranceCompany = workfileViewModel.getWorkfile().claimInfo.getInsuranceCompany();
            String str3 = insuranceCompany != null ? insuranceCompany.carrierCode : null;
            String claimNumber = workfileViewModel.getWorkfile().claimInfo.getClaimNumber();
            String zipCode = getZipCode(workfileViewModel.getAppViewModel(), workfileViewModel.getOverviewViewModel());
            String str4 = str3;
            if (str4 == null || str4.length() == 0 || (str = claimNumber) == null || str.length() == 0 || (str2 = zipCode) == null || str2.length() == 0) {
                return Unit.INSTANCE;
            }
            Vehicle vehicleInfo = workfileViewModel.getWorkfile().vehicleInfo;
            Intrinsics.checkNotNullExpressionValue(vehicleInfo, "vehicleInfo");
            RepairFacility selectedRepairFacility = workfileViewModel.getAppViewModel().getSelectedRepairFacility();
            RFAppPredictionVehicleInfo predictionVehicleInfo = toPredictionVehicleInfo(vehicleInfo, zipCode, selectedRepairFacility != null ? selectedRepairFacility.stateCode : null);
            ArrayList arrayList = new ArrayList();
            WorkfilePhotosTabViewModel photosTabViewModel = workfileViewModel.getPhotosTabViewModel();
            if (photosTabViewModel != null) {
                WorkfilePhotosModel value = photosTabViewModel.getState().getValue();
                if (value != null) {
                    List<PhotoThumbnailViewModel> thumbnailViewModels = value.getDamage().getThumbnailViewModels();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : thumbnailViewModels) {
                        PhotoThumbnailViewModel photoThumbnailViewModel = (PhotoThumbnailViewModel) obj;
                        String guid = photoThumbnailViewModel.getGuid();
                        if (guid != null && guid.length() != 0 && photoThumbnailViewModel.getAttachment() != null) {
                            arrayList2.add(obj);
                        }
                    }
                    arrayList.addAll(fromThumbnailViewModelToAttachment(arrayList2));
                    ExteriorPhotosViewModel exterior = value.getExterior();
                    if (exterior != null) {
                        List<PhotoThumbnailViewModel> thumbnailViewModels2 = exterior.getThumbnailViewModels();
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj2 : thumbnailViewModels2) {
                            PhotoThumbnailViewModel photoThumbnailViewModel2 = (PhotoThumbnailViewModel) obj2;
                            String guid2 = photoThumbnailViewModel2.getGuid();
                            if (guid2 != null && guid2.length() != 0 && photoThumbnailViewModel2.getAttachment() != null) {
                                arrayList3.add(obj2);
                            }
                        }
                        Boxing.boxBoolean(arrayList.addAll(fromThumbnailViewModelToAttachment(arrayList3)));
                    }
                    List<PhotoThumbnailViewModel> thumbnailViewModels3 = value.getAdditional().getThumbnailViewModels();
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj3 : thumbnailViewModels3) {
                        PhotoThumbnailViewModel photoThumbnailViewModel3 = (PhotoThumbnailViewModel) obj3;
                        String guid3 = photoThumbnailViewModel3.getGuid();
                        if (guid3 != null && guid3.length() != 0 && photoThumbnailViewModel3.getAttachment() != null) {
                            arrayList4.add(obj3);
                        }
                    }
                    Boxing.boxBoolean(arrayList.addAll(fromThumbnailViewModelToAttachment(arrayList4)));
                }
                if (arrayList.size() >= 5) {
                    WorkfilePhotosModel value2 = photosTabViewModel.getState().getValue();
                    if (value2 != null && (vehicle = value2.getVehicle()) != null) {
                        List<PhotoThumbnailViewModel> thumbnailViewModels4 = vehicle.getThumbnailViewModels();
                        ArrayList arrayList5 = new ArrayList();
                        for (Object obj4 : thumbnailViewModels4) {
                            PhotoThumbnailViewModel photoThumbnailViewModel4 = (PhotoThumbnailViewModel) obj4;
                            String guid4 = photoThumbnailViewModel4.getGuid();
                            if (guid4 != null && guid4.length() != 0 && photoThumbnailViewModel4.getAttachment() != null) {
                                arrayList5.add(obj4);
                            }
                        }
                        Boxing.boxBoolean(arrayList.addAll(fromThumbnailViewModelToAttachment(arrayList5)));
                    }
                    workfileViewModel.getAnalyticsService().mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_ESTIMATE, EventNames.EVENT_NAME_PTL_REQUESTED, null);
                    Object objPredictTotalLoss = workfileViewModel.getTotalLossService().predictTotalLoss((int) workfileViewModel.getWorkfile().id.longValue(), str3, claimNumber, arrayList, predictionVehicleInfo, continuation);
                    if (objPredictTotalLoss == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return objPredictTotalLoss;
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static final List<WorkFileAttachment> fromThumbnailViewModelToAttachment(List<PhotoThumbnailViewModel> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            WorkFileAttachment attachment = ((PhotoThumbnailViewModel) it.next()).getAttachment();
            if (attachment != null) {
                arrayList.add(attachment);
            }
        }
        return arrayList;
    }

    public static final String getZipCode(AppViewModel appVM, WorkfileOverviewViewModel overviewViewModel) {
        Intrinsics.checkNotNullParameter(appVM, "appVM");
        Intrinsics.checkNotNullParameter(overviewViewModel, "overviewViewModel");
        RepairFacility selectedRepairFacility = appVM.getSelectedRepairFacility();
        String str = selectedRepairFacility != null ? selectedRepairFacility.zip : null;
        if (str == null || str.length() == 0) {
            return OverviewInsuranceViewModelKt.toInsuranceDetails(overviewViewModel.getInsurance()).getZip();
        }
        RepairFacility selectedRepairFacility2 = appVM.getSelectedRepairFacility();
        if (selectedRepairFacility2 != null) {
            return selectedRepairFacility2.zip;
        }
        return null;
    }

    public static final RFAppPredictionVehicleInfo toPredictionVehicleInfo(Vehicle vehicle, String str, String str2) {
        Intrinsics.checkNotNullParameter(vehicle, "<this>");
        String str3 = vehicle.motorChapterID;
        String str4 = vehicle.vin;
        Integer num = vehicle.year;
        String str5 = vehicle.makeName;
        String str6 = vehicle.modelName;
        String str7 = vehicle.bodyStyleName;
        String str8 = vehicle.typeCode;
        String str9 = vehicle.cccRefID;
        Long l = vehicle.mileageIn;
        Integer numValueOf = Integer.valueOf(l != null ? (int) l.longValue() : 0);
        Boolean bool = vehicle.isDrivable;
        String str10 = vehicle.licensePlateStateCode;
        String str11 = str10 == null ? str2 : str10;
        PointOfImpact pointOfImpact = vehicle.primaryPOI;
        String strName = pointOfImpact != null ? pointOfImpact.name() : null;
        PointOfImpact pointOfImpact2 = vehicle.secondaryPOI;
        return new RFAppPredictionVehicleInfo(str3, str4, num, str5, str6, str7, str8, str9, numValueOf, bool, str11, str, null, strName, pointOfImpact2 != null ? pointOfImpact2.name() : null);
    }
}
