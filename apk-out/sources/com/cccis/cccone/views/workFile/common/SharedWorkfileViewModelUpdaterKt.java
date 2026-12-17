package com.cccis.cccone.views.workFile.common;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.businessLogic.IWorkfileBusinessLogic;
import com.cccis.cccone.p002domainobjects.Claim;
import com.cccis.cccone.p002domainobjects.RepairPhase;
import com.cccis.cccone.p002domainobjects.Vehicle;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import com.cccis.cccone.p002domainobjects.WorkFileSopPhase;
import com.cccis.cccone.p002domainobjects.WorkfileContact;
import com.cccis.cccone.rfmobilex.workfilecommon.SharedWorkfileModel;
import com.cccis.cccone.rfmobilex.workfilecommon.SharedWorkfileViewModel;
import com.cccis.cccone.views.workFile.models.WorkFileModel;
import com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: SharedWorkfileViewModelUpdater.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a$\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0000¨\u0006\t"}, d2 = {"updateSharedWorkfileViewModel", "Lcom/cccis/cccone/rfmobilex/workfilecommon/SharedWorkfileViewModel;", "Lorg/koin/core/component/KoinComponent;", "workfileViewModel", "Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "workfileBusinessLogic", "Lcom/cccis/cccone/businessLogic/IWorkfileBusinessLogic;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class SharedWorkfileViewModelUpdaterKt {
    public static final SharedWorkfileViewModel updateSharedWorkfileViewModel(KoinComponent koinComponent, WorkfileViewModel workfileViewModel, AppViewModel appViewModel, IWorkfileBusinessLogic workfileBusinessLogic) {
        Scope rootScope;
        Claim claimInfo;
        List<WorkfileContact> contacts;
        String primaryPhotoGuid;
        List<WorkFileAttachment> attachments;
        List<RepairPhase> repairPhases;
        List<WorkFileSopPhase> sopPhases;
        Intrinsics.checkNotNullParameter(koinComponent, "<this>");
        Intrinsics.checkNotNullParameter(workfileViewModel, "workfileViewModel");
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        Intrinsics.checkNotNullParameter(workfileBusinessLogic, "workfileBusinessLogic");
        if (koinComponent instanceof KoinScopeComponent) {
            rootScope = ((KoinScopeComponent) koinComponent).getScope();
        } else {
            rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
        }
        SharedWorkfileViewModel sharedWorkfileViewModel = (SharedWorkfileViewModel) rootScope.get(Reflection.getOrCreateKotlinClass(SharedWorkfileViewModel.class), null, null);
        WorkFileModel value = workfileBusinessLogic.getWorkfileState().getValue();
        WorkFile workfile = workfileViewModel.getWorkfile();
        boolean zIsUserTechnician = appViewModel.isUserTechnician();
        if (value == null || (claimInfo = value.getClaimInfo()) == null) {
            claimInfo = workfileViewModel.getWorkfile().claimInfo;
            Intrinsics.checkNotNullExpressionValue(claimInfo, "claimInfo");
        }
        Claim claim = claimInfo;
        if (value == null || (contacts = value.getContacts()) == null) {
            contacts = workfileViewModel.getWorkfile().contacts;
            Intrinsics.checkNotNullExpressionValue(contacts, "contacts");
        }
        List<WorkfileContact> list = contacts;
        if (value == null || (primaryPhotoGuid = value.getPrimaryPhotoGuid()) == null) {
            primaryPhotoGuid = workfileViewModel.getWorkfile().primaryPhotoGuid;
        }
        String str = primaryPhotoGuid;
        Vehicle vehicleSave = workfileViewModel.getVehicleViewModel().save();
        WorkfileContact contact = workfileViewModel.getOverviewViewModel().getPrimaryContact().getContact();
        if (value == null || (attachments = value.getAttachments()) == null) {
            attachments = workfileViewModel.getWorkfile().attachments;
            Intrinsics.checkNotNullExpressionValue(attachments, "attachments");
        }
        List<WorkFileAttachment> list2 = attachments;
        if (value == null || (repairPhases = value.getRepairPhases()) == null) {
            repairPhases = workfileViewModel.getWorkfile().repairPhases;
            Intrinsics.checkNotNullExpressionValue(repairPhases, "repairPhases");
        }
        List<RepairPhase> list3 = repairPhases;
        if (value == null || (sopPhases = value.getSopPhases()) == null) {
            sopPhases = workfileViewModel.getWorkfile().sopPhases;
            Intrinsics.checkNotNullExpressionValue(sopPhases, "sopPhases");
        }
        SharedWorkfileModel sharedWorkfileModelBuildSharedWorkfileModel$default = SharedWorkfileModelBuilderKt.buildSharedWorkfileModel$default(workfile, zIsUserTechnician, null, false, claim, list, str, vehicleSave, contact, list2, list3, sopPhases, value != null ? value.isCarwiseEnabled() : workfileViewModel.getWorkfile().isCarwiseEnabled, value != null ? value.isCommunicating() : workfileViewModel.getWorkfile().isCommunicating, 12, null);
        sharedWorkfileViewModel.updatePrimaryPhoto(sharedWorkfileModelBuildSharedWorkfileModel$default.getPrimaryPhotoGuid());
        sharedWorkfileViewModel.updateContactInfo(sharedWorkfileModelBuildSharedWorkfileModel$default.getPrimaryContact());
        sharedWorkfileViewModel.updateVehicleInfo(sharedWorkfileModelBuildSharedWorkfileModel$default.getVehicle());
        sharedWorkfileViewModel.updateClaimInfo(sharedWorkfileModelBuildSharedWorkfileModel$default.getClaimInfo());
        sharedWorkfileViewModel.updateContacts(sharedWorkfileModelBuildSharedWorkfileModel$default.getContacts());
        sharedWorkfileViewModel.updateAttachments(sharedWorkfileModelBuildSharedWorkfileModel$default.getAttachments());
        sharedWorkfileViewModel.updateRepairPhases(sharedWorkfileModelBuildSharedWorkfileModel$default.getRepairPhases());
        sharedWorkfileViewModel.updateSOPPhases(sharedWorkfileModelBuildSharedWorkfileModel$default.getSopPhases());
        return sharedWorkfileViewModel;
    }
}
