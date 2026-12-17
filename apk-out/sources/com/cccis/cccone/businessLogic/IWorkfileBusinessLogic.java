package com.cccis.cccone.businessLogic;

import com.cccis.cccone.p002domainobjects.PointOfImpact;
import com.cccis.cccone.p002domainobjects.Vehicle;
import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import com.cccis.cccone.p002domainobjects.WorkfileContact;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.PointOfImpactOrdinal;
import com.cccis.cccone.views.workFile.models.PhotoSharingChange;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: WorkfileBusinessLogic.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&J\u001a\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH&J\u0016\u0010\u0010\u001a\u00020\u00072\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H&J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u0017H&J\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0019\u001a\u00020\u001aH&J\u0016\u0010\u001b\u001a\u00020\u00072\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0012H&J\u0010\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u001dH&J\u000e\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001d0\u0012H&J\n\u0010!\u001a\u0004\u0018\u00010\u001dH&J\n\u0010\"\u001a\u0004\u0018\u00010\u001dH&J\u0014\u0010#\u001a\u0004\u0018\u00010\u001d2\b\u0010$\u001a\u0004\u0018\u00010\u000bH&J\u0018\u0010%\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020'H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006(À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/businessLogic/IWorkfileBusinessLogic;", "", "workfileState", "Lcom/cccis/cccone/businessLogic/WorkfileState;", "getWorkfileState", "()Lcom/cccis/cccone/businessLogic/WorkfileState;", "updateVehicleInfoFromVinDecode", "", "vehicle", "Lcom/cccis/cccone/domainobjects/Vehicle;", "vin", "", "updateVehicleInfo", "vehicleInfo", "async", "", "updateContacts", "contacts", "", "Lcom/cccis/cccone/domainobjects/WorkfileContact;", "setPoi", "Lcom/cccis/cccone/businessLogic/PoiChangeResult;", "poi", "Lcom/cccis/cccone/domainobjects/PointOfImpact;", "replacePoi", "ordinal", "Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/PointOfImpactOrdinal;", "updateAttachments", "attachments", "Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "updateAttachment", "updatedAttachment", "getUnclassifiedAttachments", "getPrimaryAttachment", "getNextPrimaryAttachment", "getAttachment", "guid", "updateSharingOnAttachment", "change", "Lcom/cccis/cccone/views/workFile/models/PhotoSharingChange;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IWorkfileBusinessLogic {
    WorkFileAttachment getAttachment(String guid);

    WorkFileAttachment getNextPrimaryAttachment();

    WorkFileAttachment getPrimaryAttachment();

    List<WorkFileAttachment> getUnclassifiedAttachments();

    WorkfileState getWorkfileState();

    PoiChangeResult replacePoi(PointOfImpact poi, PointOfImpactOrdinal ordinal);

    PoiChangeResult setPoi(PointOfImpact poi);

    void updateAttachment(WorkFileAttachment updatedAttachment);

    void updateAttachments(List<? extends WorkFileAttachment> attachments);

    void updateContacts(List<? extends WorkfileContact> contacts);

    void updateSharingOnAttachment(String guid, PhotoSharingChange change);

    void updateVehicleInfo(Vehicle vehicleInfo, boolean async);

    void updateVehicleInfoFromVinDecode(Vehicle vehicle, String vin);

    /* JADX INFO: compiled from: WorkfileBusinessLogic.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void updateVehicleInfo$default(IWorkfileBusinessLogic iWorkfileBusinessLogic, Vehicle vehicle, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateVehicleInfo");
        }
        if ((i & 2) != 0) {
            z = true;
        }
        iWorkfileBusinessLogic.updateVehicleInfo(vehicle, z);
    }
}
