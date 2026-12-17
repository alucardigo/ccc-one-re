package com.cccis.cccone.businessLogic;

import androidx.appcompat.app.AppCompatActivity;
import com.cccis.cccone.p002domainobjects.AttachmentClassificationTypeKt;
import com.cccis.cccone.p002domainobjects.PointOfImpact;
import com.cccis.cccone.p002domainobjects.Vehicle;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import com.cccis.cccone.p002domainobjects.WorkfileAttachmentExtensionsKt;
import com.cccis.cccone.p002domainobjects.WorkfileContact;
import com.cccis.cccone.p002domainobjects.workfile.IWorkfileRepository;
import com.cccis.cccone.views.workFile.areas.photos.viewModels.PhotoSharingType;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.PointOfImpactOrdinal;
import com.cccis.cccone.views.workFile.models.ImmutableModelsKt;
import com.cccis.cccone.views.workFile.models.PhotoSharingChange;
import com.cccis.cccone.views.workFile.models.WorkFileModel;
import com.cccis.cccone.views.workFile.models.WorkfileModelKt;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.tools.DateTimeUtil;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: WorkfileBusinessLogic.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u0010\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0018\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0018\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\u0016\u0010 \u001a\u00020\u00112\f\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"H\u0016J\u0010\u0010$\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u0019H\u0002J\u0016\u0010%\u001a\u00020\u00112\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00160\"H\u0016J\u001a\u0010'\u001a\u00020\u00112\u0006\u0010(\u001a\u00020\f2\b\b\u0002\u0010\u001e\u001a\u00020\u001fH\u0002J\u0014\u0010)\u001a\u0004\u0018\u00010\u00162\b\u0010*\u001a\u0004\u0018\u00010\u001bH\u0016J\n\u0010+\u001a\u0004\u0018\u00010\u0016H\u0016J\n\u0010,\u001a\u0004\u0018\u00010\u0016H\u0016J\u000e\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00160\"H\u0016J\u0018\u0010.\u001a\u00020\u00112\u0006\u0010*\u001a\u00020\u001b2\u0006\u0010/\u001a\u000200H\u0016J\u001c\u00101\u001a\u0004\u0018\u0001022\b\u00103\u001a\u0004\u0018\u0001042\u0006\u00105\u001a\u000206H\u0016J\u0012\u00107\u001a\u0004\u0018\u0001022\u0006\u00103\u001a\u000204H\u0016J\u0014\u00108\u001a\u0004\u0018\u0001022\b\u00103\u001a\u0004\u0018\u000104H\u0002J\u0014\u00109\u001a\u0004\u0018\u0001022\b\u00103\u001a\u0004\u0018\u000104H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0002\u001a\u00070\f¢\u0006\u0002\b\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006:"}, d2 = {"Lcom/cccis/cccone/businessLogic/WorkfileBusinessLogic;", "Lcom/cccis/cccone/businessLogic/IWorkfileBusinessLogic;", "workfile", "Lcom/cccis/cccone/domainobjects/WorkFile;", "workfileRepository", "Lcom/cccis/cccone/domainobjects/workfile/IWorkfileRepository;", "<init>", "(Lcom/cccis/cccone/domainobjects/WorkFile;Lcom/cccis/cccone/domainobjects/workfile/IWorkfileRepository;)V", "workfileState", "Lcom/cccis/cccone/businessLogic/WorkfileState;", "getWorkfileState", "()Lcom/cccis/cccone/businessLogic/WorkfileState;", "Lcom/cccis/cccone/views/workFile/models/WorkFileModel;", "Lorg/jspecify/annotations/Nullable;", "getWorkfile", "()Lcom/cccis/cccone/views/workFile/models/WorkFileModel;", "installDefaultObserver", "", "activity", "Landroidx/appcompat/app/AppCompatActivity;", "updateAttachment", "updatedAttachment", "Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "updateVehicleInfoFromVinDecode", "vehicle", "Lcom/cccis/cccone/domainobjects/Vehicle;", "vin", "", "updateVehicleInfo", "vehicleInfo", "async", "", "updateContacts", "contacts", "", "Lcom/cccis/cccone/domainobjects/WorkfileContact;", "cleanLicensePlateExpirationDate", "updateAttachments", "attachments", "saveChanges", "model", "getAttachment", "guid", "getPrimaryAttachment", "getNextPrimaryAttachment", "getUnclassifiedAttachments", "updateSharingOnAttachment", "change", "Lcom/cccis/cccone/views/workFile/models/PhotoSharingChange;", "replacePoi", "Lcom/cccis/cccone/businessLogic/PoiChangeResult;", "poi", "Lcom/cccis/cccone/domainobjects/PointOfImpact;", "ordinal", "Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/PointOfImpactOrdinal;", "setPoi", "setPrimaryPOI", "setSecondaryPOI", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileBusinessLogic implements IWorkfileBusinessLogic {
    public static final int $stable = 8;
    private final IWorkfileRepository workfileRepository;
    private final WorkfileState workfileState;

    /* JADX INFO: compiled from: WorkfileBusinessLogic.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PointOfImpactOrdinal.values().length];
            try {
                iArr[PointOfImpactOrdinal.Primary.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PointOfImpactOrdinal.Secondary.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public WorkfileBusinessLogic(WorkFile workfile, IWorkfileRepository workfileRepository) {
        Intrinsics.checkNotNullParameter(workfile, "workfile");
        Intrinsics.checkNotNullParameter(workfileRepository, "workfileRepository");
        this.workfileRepository = workfileRepository;
        this.workfileState = new WorkfileState(workfile, workfileRepository);
    }

    @Override // com.cccis.cccone.businessLogic.IWorkfileBusinessLogic
    public WorkfileState getWorkfileState() {
        return this.workfileState;
    }

    private final WorkFileModel getWorkfile() {
        WorkFileModel value = getWorkfileState().getValue();
        if (value != null) {
            return value;
        }
        throw new IllegalStateException("Workfile state has not been initialized");
    }

    public final void installDefaultObserver(AppCompatActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        getWorkfileState().observe(activity, new WorkfileState$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.cccis.cccone.businessLogic.WorkfileBusinessLogic$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WorkfileBusinessLogic.installDefaultObserver$lambda$0((WorkFileModel) obj);
            }
        }));
    }

    static final Unit installDefaultObserver$lambda$0(WorkFileModel workFileModel) {
        Tracer.traceInfo("Repository Workfile State has changed.", new Object[0]);
        return Unit.INSTANCE;
    }

    @Override // com.cccis.cccone.businessLogic.IWorkfileBusinessLogic
    public void updateAttachment(final WorkFileAttachment updatedAttachment) {
        Intrinsics.checkNotNullParameter(updatedAttachment, "updatedAttachment");
        WorkFileModel value = getWorkfileState().getValue();
        Intrinsics.checkNotNull(value);
        List<WorkFileAttachment> attachments = value.getAttachments();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(attachments);
        Tracer.traceDebug("UpdateAttachment: " + updatedAttachment.label + ServerSentEventKt.SPACE + updatedAttachment.guid + " workfileId=" + updatedAttachment.workFileID, new Object[0]);
        final Function1 function1 = new Function1() { // from class: com.cccis.cccone.businessLogic.WorkfileBusinessLogic$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(WorkfileBusinessLogic.updateAttachment$lambda$1(updatedAttachment, (WorkFileAttachment) obj));
            }
        };
        if (arrayList.removeIf(new Predicate() { // from class: com.cccis.cccone.businessLogic.WorkfileBusinessLogic$$ExternalSyntheticLambda2
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((Boolean) function1.invoke(obj)).booleanValue();
            }
        })) {
            Tracer.traceDebug("WorkfileBusinessLogic Removed an existing attachment for guid: " + updatedAttachment.guid, new Object[0]);
        }
        arrayList.add(WorkfileAttachmentExtensionsKt.copy(updatedAttachment));
        Tracer.traceDebug("WorkfileBusinessLogic added a new attachment for guid: " + updatedAttachment.guid, new Object[0]);
        updateAttachments(arrayList);
    }

    static final boolean updateAttachment$lambda$1(WorkFileAttachment workFileAttachment, WorkFileAttachment it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it.guid, workFileAttachment.guid);
    }

    @Override // com.cccis.cccone.businessLogic.IWorkfileBusinessLogic
    public void updateVehicleInfoFromVinDecode(Vehicle vehicle, String vin) {
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        Intrinsics.checkNotNullParameter(vin, "vin");
        WorkFileModel workFileModelCopy$default = WorkFileModel.copy$default(getWorkfile(), 0L, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, -1, 127, null);
        Vehicle vehicleInfo = workFileModelCopy$default.getVehicleInfo();
        if (vehicleInfo != null) {
            ImmutableModelsKt.mergeForAddVin(vehicleInfo, vehicle, vin);
        }
        saveChanges$default(this, workFileModelCopy$default, false, 2, null);
    }

    @Override // com.cccis.cccone.businessLogic.IWorkfileBusinessLogic
    public void updateVehicleInfo(Vehicle vehicleInfo, boolean async) {
        Intrinsics.checkNotNullParameter(vehicleInfo, "vehicleInfo");
        saveChanges(WorkFileModel.copy$default(getWorkfile(), 0L, 0, null, null, null, null, null, null, null, null, null, null, null, cleanLicensePlateExpirationDate(vehicleInfo), null, null, null, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, -8193, 127, null), async);
    }

    @Override // com.cccis.cccone.businessLogic.IWorkfileBusinessLogic
    public void updateContacts(List<? extends WorkfileContact> contacts) {
        Intrinsics.checkNotNullParameter(contacts, "contacts");
        saveChanges$default(this, WorkFileModel.copy$default(getWorkfile(), 0L, 0, null, null, null, null, null, null, contacts, null, null, null, null, null, null, null, null, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, -257, 127, null), false, 2, null);
    }

    private final Vehicle cleanLicensePlateExpirationDate(Vehicle vehicleInfo) {
        Vehicle vehicleCopy;
        Date date = vehicleInfo.licensePlateExpirationDate;
        if (date == null || (vehicleCopy = WorkfileModelKt.copy(vehicleInfo)) == null) {
            return vehicleInfo;
        }
        vehicleCopy.licensePlateExpirationDate = DateTimeUtil.getDateWithoutTime(date);
        return vehicleCopy;
    }

    @Override // com.cccis.cccone.businessLogic.IWorkfileBusinessLogic
    public void updateAttachments(List<? extends WorkFileAttachment> attachments) {
        Object next;
        Intrinsics.checkNotNullParameter(attachments, "attachments");
        WorkFileModel workfile = getWorkfile();
        Iterator<T> it = attachments.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((WorkFileAttachment) next).isPrimaryPhoto());
        WorkFileAttachment workFileAttachment = (WorkFileAttachment) next;
        saveChanges$default(this, WorkFileModel.copy$default(workfile, 0L, 0, null, workFileAttachment != null ? workFileAttachment.guid : null, null, null, null, null, null, null, attachments, null, null, null, null, null, null, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, -1033, 127, null), false, 2, null);
        Tracer.traceDebug("WorkfileBusinessLogic workfile: " + getWorkfileState().getValue() + " Updated Attachments", new Object[0]);
    }

    static /* synthetic */ void saveChanges$default(WorkfileBusinessLogic workfileBusinessLogic, WorkFileModel workFileModel, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        workfileBusinessLogic.saveChanges(workFileModel, z);
    }

    private final void saveChanges(WorkFileModel model, boolean async) {
        getWorkfileState().setValue(model);
        this.workfileRepository.clearWorkfile(model.getId());
        this.workfileRepository.addWorkfile(WorkfileModelKt.toWorkfile(model), async);
    }

    @Override // com.cccis.cccone.businessLogic.IWorkfileBusinessLogic
    public WorkFileAttachment getAttachment(String guid) {
        Object next;
        Iterator<T> it = getWorkfile().getAttachments().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((WorkFileAttachment) next).guid, guid));
        WorkFileAttachment workFileAttachment = (WorkFileAttachment) next;
        if (workFileAttachment == null) {
            return null;
        }
        workFileAttachment.workFileID = Long.valueOf(getWorkfile().getId());
        return workFileAttachment;
    }

    @Override // com.cccis.cccone.businessLogic.IWorkfileBusinessLogic
    public WorkFileAttachment getPrimaryAttachment() {
        Object next;
        Iterator<T> it = getWorkfile().getAttachments().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((WorkFileAttachment) next).isPrimaryPhoto());
        WorkFileAttachment workFileAttachment = (WorkFileAttachment) next;
        if (workFileAttachment == null) {
            return null;
        }
        workFileAttachment.workFileID = Long.valueOf(getWorkfile().getId());
        return workFileAttachment;
    }

    @Override // com.cccis.cccone.businessLogic.IWorkfileBusinessLogic
    public WorkFileAttachment getNextPrimaryAttachment() {
        Object next;
        Iterator it = SequencesKt.sortedWith(CollectionsKt.asSequence(getWorkfile().getAttachments()), new Comparator() { // from class: com.cccis.cccone.businessLogic.WorkfileBusinessLogic$getNextPrimaryAttachment$$inlined$compareBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((WorkFileAttachment) t).createDateTime, ((WorkFileAttachment) t2).createDateTime);
            }
        }).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((WorkFileAttachment) next).canBecomePrimary());
        WorkFileAttachment workFileAttachment = (WorkFileAttachment) next;
        if (workFileAttachment == null) {
            return null;
        }
        workFileAttachment.workFileID = Long.valueOf(getWorkfile().getId());
        workFileAttachment.isPrimary = true;
        saveChanges$default(this, WorkFileModel.copy$default(getWorkfile(), 0L, 0, null, workFileAttachment.guid, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, false, -9, 127, null), false, 2, null);
        Tracer.traceDebug("Primary photo updated to '" + workFileAttachment.guid + "'", new Object[0]);
        updateAttachment(workFileAttachment);
        return workFileAttachment;
    }

    @Override // com.cccis.cccone.businessLogic.IWorkfileBusinessLogic
    public List<WorkFileAttachment> getUnclassifiedAttachments() {
        List<WorkFileAttachment> attachments = getWorkfile().getAttachments();
        ArrayList arrayList = new ArrayList();
        for (Object obj : attachments) {
            if (AttachmentClassificationTypeKt.isNullOrUndefinedType(((WorkFileAttachment) obj).classification)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // com.cccis.cccone.businessLogic.IWorkfileBusinessLogic
    public void updateSharingOnAttachment(String guid, PhotoSharingChange change) {
        Intrinsics.checkNotNullParameter(guid, "guid");
        Intrinsics.checkNotNullParameter(change, "change");
        WorkFileAttachment attachment = getAttachment(guid);
        if (attachment != null) {
            PhotoSharingType type = change.getType();
            if (Intrinsics.areEqual(type, PhotoSharingType.Customer.INSTANCE)) {
                attachment.setIsVisibleCustomer(change.getEnabled());
            } else if (Intrinsics.areEqual(type, PhotoSharingType.Insurance.INSTANCE)) {
                attachment.setIsVisibleInsurance(change.getEnabled());
            }
            saveChanges$default(this, getWorkfile(), false, 2, null);
        }
    }

    @Override // com.cccis.cccone.businessLogic.IWorkfileBusinessLogic
    public PoiChangeResult replacePoi(PointOfImpact poi, PointOfImpactOrdinal ordinal) {
        Intrinsics.checkNotNullParameter(ordinal, "ordinal");
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal.ordinal()];
        if (i == 1) {
            return setPrimaryPOI(poi);
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return setSecondaryPOI(poi);
    }

    @Override // com.cccis.cccone.businessLogic.IWorkfileBusinessLogic
    public PoiChangeResult setPoi(PointOfImpact poi) {
        Intrinsics.checkNotNullParameter(poi, "poi");
        Vehicle vehicleInfo = getWorkfile().getVehicleInfo();
        if ((vehicleInfo != null ? vehicleInfo.primaryPOI : null) == null) {
            return setPrimaryPOI(poi);
        }
        Vehicle vehicleInfo2 = getWorkfile().getVehicleInfo();
        if (poi == (vehicleInfo2 != null ? vehicleInfo2.primaryPOI : null)) {
            setPrimaryPOI(null);
            return setSecondaryPOI(null);
        }
        Vehicle vehicleInfo3 = getWorkfile().getVehicleInfo();
        if ((vehicleInfo3 != null ? vehicleInfo3.secondaryPOI : null) == null) {
            return setSecondaryPOI(poi);
        }
        Vehicle vehicleInfo4 = getWorkfile().getVehicleInfo();
        if (poi == (vehicleInfo4 != null ? vehicleInfo4.secondaryPOI : null)) {
            return setSecondaryPOI(null);
        }
        return new PoiChangeResult(null, 1, null);
    }

    private final PoiChangeResult setPrimaryPOI(PointOfImpact poi) {
        Vehicle vehicleCopy;
        if (poi == PointOfImpact.POI0) {
            poi = null;
        }
        Vehicle vehicleInfo = getWorkfile().getVehicleInfo();
        if ((vehicleInfo != null ? vehicleInfo.primaryPOI : null) == poi) {
            return null;
        }
        Vehicle vehicleInfo2 = getWorkfile().getVehicleInfo();
        if (vehicleInfo2 != null && (vehicleCopy = WorkfileModelKt.copy(vehicleInfo2)) != null) {
            vehicleCopy.primaryPOI = poi;
            IWorkfileBusinessLogic.updateVehicleInfo$default(this, vehicleCopy, false, 2, null);
            if (poi == null) {
                setSecondaryPOI(null);
            }
        }
        return new PoiChangeResult(PointOfImpactOrdinal.Primary);
    }

    private final PoiChangeResult setSecondaryPOI(PointOfImpact poi) {
        Vehicle vehicleCopy;
        PointOfImpact pointOfImpact = poi == PointOfImpact.POI0 ? null : poi;
        Vehicle vehicleInfo = getWorkfile().getVehicleInfo();
        if ((vehicleInfo != null ? vehicleInfo.secondaryPOI : null) == pointOfImpact) {
            return null;
        }
        Vehicle vehicleInfo2 = getWorkfile().getVehicleInfo();
        if (vehicleInfo2 != null && (vehicleCopy = WorkfileModelKt.copy(vehicleInfo2)) != null) {
            vehicleCopy.secondaryPOI = poi;
            if (pointOfImpact == null) {
                vehicleCopy.secondaryPOI = null;
            }
            IWorkfileBusinessLogic.updateVehicleInfo$default(this, vehicleCopy, false, 2, null);
        }
        return new PoiChangeResult(PointOfImpactOrdinal.Secondary);
    }
}
