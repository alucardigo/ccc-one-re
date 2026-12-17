package com.cccis.cccone.views.workFile.common;

import com.cccis.cccone.p002domainobjects.Claim;
import com.cccis.cccone.p002domainobjects.ContactType;
import com.cccis.cccone.p002domainobjects.ProtectedWorkfileContact;
import com.cccis.cccone.p002domainobjects.RepairPhase;
import com.cccis.cccone.p002domainobjects.Vehicle;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import com.cccis.cccone.p002domainobjects.WorkFileSopPhase;
import com.cccis.cccone.p002domainobjects.WorkfileContact;
import com.cccis.cccone.rfmobilex.workfilecommon.SharedWorkfileModel;
import com.cccis.cccone.xrfmobile.app.domainObject.Claim_ExtKt;
import com.cccis.cccone.xrfmobile.app.domainObject.RepairPhase_ExtKt;
import com.cccis.cccone.xrfmobile.app.domainObject.WorkFileSopItem_ExtKt;
import com.cccis.cccone.xrfmobile.app.domainObject.WorkfileAttachment_ExtKt;
import com.cccis.cccone.xrfmobile.app.domainObject.WorkfileContact_ExtKt;
import com.cccis.cccone.xrfmobile.services.WorkfileSearchServiceWrapperKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SharedWorkfileModelBuilder.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000J\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a°\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\r2\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\f2\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\f2\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\f2\b\b\u0002\u0010\u0018\u001a\u00020\u00052\b\b\u0002\u0010\u0019\u001a\u00020\u0005H\u0000¨\u0006\u001a"}, d2 = {"buildSharedWorkfileModel", "Lcom/cccis/cccone/rfmobilex/workfilecommon/SharedWorkfileModel;", "workfile", "Lcom/cccis/cccone/domainobjects/WorkFile;", "isUserTechnician", "", "repairOrderNumber", "", "isNative", "claimInfo", "Lcom/cccis/cccone/domainobjects/Claim;", "contacts", "", "Lcom/cccis/cccone/domainobjects/WorkfileContact;", "primaryPhotoGuid", "vehicleInfo", "Lcom/cccis/cccone/domainobjects/Vehicle;", "primaryContact", "attachments", "Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "repairPhases", "Lcom/cccis/cccone/domainobjects/RepairPhase;", "sopPhases", "Lcom/cccis/cccone/domainobjects/WorkFileSopPhase;", "isCarwiseEnabled", "isCommunicating", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class SharedWorkfileModelBuilderKt {
    public static /* synthetic */ SharedWorkfileModel buildSharedWorkfileModel$default(WorkFile workFile, boolean z, String str, boolean z2, Claim claim, List list, String str2, Vehicle vehicle, WorkfileContact workfileContact, List list2, List list3, List list4, boolean z3, boolean z4, int i, Object obj) {
        Claim claimInfo;
        List contacts;
        List attachments;
        List repairPhases;
        List sopPhases;
        String str3 = (i & 4) != 0 ? workFile.repairOrderNumber : str;
        boolean z5 = (i & 8) != 0 ? workFile.isNative : z2;
        if ((i & 16) != 0) {
            claimInfo = workFile.claimInfo;
            Intrinsics.checkNotNullExpressionValue(claimInfo, "claimInfo");
        } else {
            claimInfo = claim;
        }
        if ((i & 32) != 0) {
            contacts = workFile.contacts;
            Intrinsics.checkNotNullExpressionValue(contacts, "contacts");
        } else {
            contacts = list;
        }
        String str4 = (i & 64) != 0 ? workFile.primaryPhotoGuid : str2;
        Vehicle vehicle2 = (i & 128) != 0 ? workFile.vehicleInfo : vehicle;
        WorkfileContact workfileContact2 = (i & 256) != 0 ? null : workfileContact;
        if ((i & 512) != 0) {
            attachments = workFile.attachments;
            Intrinsics.checkNotNullExpressionValue(attachments, "attachments");
        } else {
            attachments = list2;
        }
        if ((i & 1024) != 0) {
            repairPhases = workFile.repairPhases;
            Intrinsics.checkNotNullExpressionValue(repairPhases, "repairPhases");
        } else {
            repairPhases = list3;
        }
        if ((i & 2048) != 0) {
            sopPhases = workFile.sopPhases;
            Intrinsics.checkNotNullExpressionValue(sopPhases, "sopPhases");
        } else {
            sopPhases = list4;
        }
        return buildSharedWorkfileModel(workFile, z, str3, z5, claimInfo, contacts, str4, vehicle2, workfileContact2, attachments, repairPhases, sopPhases, (i & 4096) != 0 ? workFile.isCarwiseEnabled : z3, (i & 8192) != 0 ? workFile.isCommunicating : z4);
    }

    public static final SharedWorkfileModel buildSharedWorkfileModel(WorkFile workfile, boolean z, String str, boolean z2, Claim claimInfo, List<? extends WorkfileContact> contacts, String str2, Vehicle vehicle, WorkfileContact workfileContact, List<? extends WorkFileAttachment> attachments, List<? extends RepairPhase> repairPhases, List<? extends WorkFileSopPhase> sopPhases, boolean z3, boolean z4) {
        ProtectedWorkfileContact protectedWorkfileContact;
        ProtectedWorkfileContact protectedWorkfileContactCreate;
        Object next;
        Intrinsics.checkNotNullParameter(workfile, "workfile");
        Intrinsics.checkNotNullParameter(claimInfo, "claimInfo");
        Intrinsics.checkNotNullParameter(contacts, "contacts");
        Intrinsics.checkNotNullParameter(attachments, "attachments");
        Intrinsics.checkNotNullParameter(repairPhases, "repairPhases");
        Intrinsics.checkNotNullParameter(sopPhases, "sopPhases");
        ProtectedWorkfileContact.Factory factory = new ProtectedWorkfileContact.Factory(z);
        List<? extends WorkfileContact> list = contacts;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(factory.create((WorkfileContact) it.next()));
        }
        ArrayList arrayList2 = arrayList;
        if (workfileContact == null || (protectedWorkfileContactCreate = factory.create(workfileContact)) == null) {
            Iterator it2 = arrayList2.iterator();
            do {
                if (!it2.hasNext()) {
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
                protectedWorkfileContact = (ProtectedWorkfileContact) it2.next();
            } while (!Intrinsics.areEqual((Object) protectedWorkfileContact.getIsPrimaryCustomer(), (Object) true));
            protectedWorkfileContactCreate = protectedWorkfileContact;
        }
        ArrayList arrayList3 = arrayList2;
        Iterator it3 = arrayList3.iterator();
        do {
            if (!it3.hasNext()) {
                next = null;
                break;
            }
            next = it3.next();
        } while (((ProtectedWorkfileContact) next).getContactType() != ContactType.Adjuster);
        ProtectedWorkfileContact protectedWorkfileContact2 = (ProtectedWorkfileContact) next;
        Long id = workfile.id;
        Intrinsics.checkNotNullExpressionValue(id, "id");
        long jLongValue = id.longValue();
        com.cccis.cccone.domainObjects.rfcloud.vehicle.Vehicle sharedVehicle = vehicle != null ? WorkfileSearchServiceWrapperKt.toSharedVehicle(vehicle) : null;
        com.cccis.cccone.domainObjects.rfcloud.workfile.WorkfileContact sharedWorkfileContact = WorkfileContact_ExtKt.toSharedWorkfileContact(protectedWorkfileContactCreate);
        com.cccis.cccone.domainObjects.rfcloud.claim.Claim sharedClaim = Claim_ExtKt.toSharedClaim(claimInfo, protectedWorkfileContact2 != null ? WorkfileContact_ExtKt.toSharedWorkfileContact(protectedWorkfileContact2) : null);
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        Iterator it4 = arrayList3.iterator();
        while (it4.hasNext()) {
            arrayList4.add(WorkfileContact_ExtKt.toSharedWorkfileContact((ProtectedWorkfileContact) it4.next()));
        }
        ArrayList arrayList5 = arrayList4;
        List<? extends WorkFileAttachment> list2 = attachments;
        ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it5 = list2.iterator();
        while (it5.hasNext()) {
            arrayList6.add(WorkfileAttachment_ExtKt.toSharedAttachmentHeader((WorkFileAttachment) it5.next()));
        }
        ArrayList arrayList7 = arrayList6;
        List<? extends RepairPhase> list3 = repairPhases;
        ArrayList arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        Iterator<T> it6 = list3.iterator();
        while (it6.hasNext()) {
            arrayList8.add(RepairPhase_ExtKt.toSharedRepairPhase((RepairPhase) it6.next()));
        }
        ArrayList arrayList9 = arrayList8;
        List<? extends WorkFileSopPhase> list4 = sopPhases;
        ArrayList arrayList10 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
        Iterator<T> it7 = list4.iterator();
        while (it7.hasNext()) {
            arrayList10.add(WorkFileSopItem_ExtKt.toSharedSOPPhase((WorkFileSopPhase) it7.next()));
        }
        return new SharedWorkfileModel(jLongValue, str, z2, sharedVehicle, sharedWorkfileContact, arrayList5, str2, sharedClaim, arrayList7, arrayList9, arrayList10, z3, z4);
    }
}
