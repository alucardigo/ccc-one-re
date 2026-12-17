package com.cccis.cccone.p002domainobjects;

import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileExtensions.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u0005*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n*\u00020\u00062\u0006\u0010\u000b\u001a\u00020\fH\u0007J\u0016\u0010\r\u001a\u0004\u0018\u00010\b*\u00020\u00062\u0006\u0010\u000b\u001a\u00020\fH\u0007J\u0014\u0010\u000e\u001a\u00020\b*\u00020\u00062\u0006\u0010\u000b\u001a\u00020\fH\u0007J\u0014\u0010\u000f\u001a\u00020\b*\u00020\u00062\u0006\u0010\u000b\u001a\u00020\fH\u0007J\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u0011*\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0013H\u0007J\u0014\u0010\u0014\u001a\u00020\u0005*\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0016H\u0007J\u001c\u0010\u0017\u001a\u00020\u0005*\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0013H\u0007J\u0014\u0010\u001b\u001a\u00020\f*\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001dH\u0007J\u0016\u0010\u001e\u001a\u0004\u0018\u00010\u001d*\u00020\u00062\u0006\u0010\u001f\u001a\u00020 H\u0007J\f\u0010!\u001a\u00020\u0005*\u00020\u0006H\u0007J\u0016\u0010\"\u001a\u00020\f*\u00020\u00062\b\u0010#\u001a\u0004\u0018\u00010\u0001H\u0007J\f\u0010$\u001a\u00020 *\u00020\u0006H\u0007J \u0010%\u001a\b\u0012\u0004\u0012\u00020&0\n*\u00020\u00062\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\nH\u0007¨\u0006("}, d2 = {"Lcom/cccis/cccone/domainobjects/WorkfileExtensions;", "", "<init>", "()V", "updateAdjusterContact", "", "Lcom/cccis/cccone/domainobjects/WorkFile;", "contact", "Lcom/cccis/cccone/domainobjects/WorkfileContact;", "contactsList", "", "hidePII", "", "adjusterContact", "primaryContact", "owner", "documentFor", "Lcom/cccis/cccone/domainobjects/WorkfileDocument;", "type", "Lcom/cccis/cccone/domainobjects/WorkfileDocumentType;", "pushAttachment", "attachment", "Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "pushDocument", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "", "documentType", "updateItem", "updatedItem", "Lcom/cccis/cccone/domainobjects/WorkFileSopItem;", "getItem", "itemId", "", "ensureAttachmentsSharingDefaults", "equal", "o", "hashingCode", "getMissingPhotoTypes", "Lcom/cccis/cccone/domainobjects/AttachmentClassificationType;", "requiredTypes", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileExtensions {
    public static final WorkfileExtensions INSTANCE = new WorkfileExtensions();

    private WorkfileExtensions() {
    }

    public final void updateAdjusterContact(WorkFile workFile, WorkfileContact contact) {
        Intrinsics.checkNotNullParameter(workFile, "<this>");
        Intrinsics.checkNotNullParameter(contact, "contact");
        List<WorkfileContact> contacts = workFile.contacts;
        Intrinsics.checkNotNullExpressionValue(contacts, "contacts");
        Iterator<WorkfileContact> it = contacts.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (it.next().getContactType() == ContactType.Adjuster) {
                break;
            } else {
                i++;
            }
        }
        if (i != -1) {
            workFile.contacts.set(i, contact);
        } else {
            workFile.contacts.add(contact);
        }
    }

    @JvmStatic
    public static final List<WorkfileContact> contactsList(WorkFile workFile, boolean z) {
        Intrinsics.checkNotNullParameter(workFile, "<this>");
        ProtectedWorkfileContact.Factory factory = new ProtectedWorkfileContact.Factory(z);
        List<WorkfileContact> contacts = workFile.contacts;
        Intrinsics.checkNotNullExpressionValue(contacts, "contacts");
        List<WorkfileContact> list = contacts;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (WorkfileContact workfileContact : list) {
            Intrinsics.checkNotNull(workfileContact);
            arrayList.add(factory.create(workfileContact));
        }
        return arrayList;
    }

    @JvmStatic
    public static final WorkfileContact adjusterContact(WorkFile workFile, boolean z) {
        Object next;
        Intrinsics.checkNotNullParameter(workFile, "<this>");
        List<WorkfileContact> contactsList = workFile.getContactsList(z);
        Intrinsics.checkNotNullExpressionValue(contactsList, "getContactsList(...)");
        Iterator<T> it = contactsList.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((WorkfileContact) next).getContactType() == ContactType.Adjuster) {
                return (WorkfileContact) next;
            }
        }
        next = null;
        return (WorkfileContact) next;
    }

    @JvmStatic
    public static final WorkfileContact primaryContact(WorkFile workFile, boolean z) {
        Intrinsics.checkNotNullParameter(workFile, "<this>");
        List<WorkfileContact> contactsList = workFile.getContactsList(z);
        Intrinsics.checkNotNullExpressionValue(contactsList, "getContactsList(...)");
        for (Object obj : contactsList) {
            WorkfileContact workfileContact = (WorkfileContact) obj;
            if (Intrinsics.areEqual((Object) workfileContact.getIsPrimaryCustomer(), (Object) true)) {
                Intrinsics.checkNotNullExpressionValue(obj, "first(...)");
                return workfileContact;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @JvmStatic
    public static final WorkfileContact owner(WorkFile workFile, boolean z) {
        Intrinsics.checkNotNullParameter(workFile, "<this>");
        List<WorkfileContact> contactsList = workFile.getContactsList(z);
        Intrinsics.checkNotNullExpressionValue(contactsList, "getContactsList(...)");
        for (Object obj : contactsList) {
            WorkfileContact workfileContact = (WorkfileContact) obj;
            if (workfileContact.getContactType() == ContactType.VehicleOwner) {
                Intrinsics.checkNotNullExpressionValue(obj, "first(...)");
                return workfileContact;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @JvmStatic
    public static final WorkfileDocument documentFor(WorkFile workFile, WorkfileDocumentType type) {
        Object next;
        Intrinsics.checkNotNullParameter(workFile, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        List<WorkfileDocument> documents = workFile.documents;
        Intrinsics.checkNotNullExpressionValue(documents, "documents");
        Iterator<T> it = documents.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((WorkfileDocument) next).documentType == type) {
                return (WorkfileDocument) next;
            }
        }
        next = null;
        return (WorkfileDocument) next;
    }

    @JvmStatic
    public static final void pushAttachment(WorkFile workFile, WorkFileAttachment attachment) {
        Intrinsics.checkNotNullParameter(workFile, "<this>");
        Intrinsics.checkNotNullParameter(attachment, "attachment");
        if (workFile.attachments.contains(attachment)) {
            return;
        }
        workFile.attachments.add(attachment);
    }

    @JvmStatic
    public static final void pushDocument(WorkFile workFile, String data, WorkfileDocumentType documentType) {
        Intrinsics.checkNotNullParameter(workFile, "<this>");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(documentType, "documentType");
        WorkfileDocument documentByType = workFile.getDocumentByType(documentType);
        if (documentByType != null) {
            documentByType.document = data;
            documentByType.modifiedDateTime = new Date();
        } else {
            workFile.documents.add(new WorkfileDocument(data, documentType));
        }
    }

    @JvmStatic
    public static final boolean updateItem(WorkFile workFile, WorkFileSopItem updatedItem) {
        int i;
        List<WorkFileSopItem> items;
        Intrinsics.checkNotNullParameter(workFile, "<this>");
        Intrinsics.checkNotNullParameter(updatedItem, "updatedItem");
        List<WorkFileSopPhase> sopPhases = workFile.sopPhases;
        Intrinsics.checkNotNullExpressionValue(sopPhases, "sopPhases");
        Iterator<T> it = sopPhases.iterator();
        do {
            i = 0;
            if (!it.hasNext()) {
                return false;
            }
            items = ((WorkFileSopPhase) it.next()).items;
            Intrinsics.checkNotNullExpressionValue(items, "items");
            int size = items.size();
            while (true) {
                if (i >= size) {
                    i = -1;
                    break;
                }
                if (updatedItem.sopItemID == items.get(i).sopItemID) {
                    break;
                }
                i++;
            }
        } while (i == -1);
        items.set(i, updatedItem);
        return true;
    }

    @JvmStatic
    public static final WorkFileSopItem getItem(WorkFile workFile, int i) {
        Intrinsics.checkNotNullParameter(workFile, "<this>");
        List<WorkFileSopPhase> sopPhases = workFile.sopPhases;
        Intrinsics.checkNotNullExpressionValue(sopPhases, "sopPhases");
        Iterator<T> it = sopPhases.iterator();
        while (it.hasNext()) {
            List<WorkFileSopItem> items = ((WorkFileSopPhase) it.next()).items;
            Intrinsics.checkNotNullExpressionValue(items, "items");
            for (WorkFileSopItem workFileSopItem : items) {
                if (workFileSopItem.sopItemID == i) {
                    return workFileSopItem;
                }
            }
        }
        return null;
    }

    @JvmStatic
    public static final void ensureAttachmentsSharingDefaults(WorkFile workFile) {
        Intrinsics.checkNotNullParameter(workFile, "<this>");
        List<WorkFileAttachment> attachments = workFile.attachments;
        Intrinsics.checkNotNullExpressionValue(attachments, "attachments");
        Iterator<T> it = attachments.iterator();
        while (it.hasNext()) {
            ((WorkFileAttachment) it.next()).ensureSharingDefaults();
        }
    }

    @JvmStatic
    public static final boolean equal(WorkFile workFile, Object obj) {
        Intrinsics.checkNotNullParameter(workFile, "<this>");
        if (workFile == obj) {
            return true;
        }
        if (obj != null && Intrinsics.areEqual(workFile.getClass(), obj.getClass())) {
            WorkFile workFile2 = (WorkFile) obj;
            if (workFile.id != null) {
                return Intrinsics.areEqual(workFile.id, workFile2.id);
            }
            if (workFile2.id == null) {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static final int hashingCode(WorkFile workFile) {
        Intrinsics.checkNotNullParameter(workFile, "<this>");
        if (workFile.id != null) {
            return workFile.id.hashCode();
        }
        return 0;
    }

    @JvmStatic
    public static final List<AttachmentClassificationType> getMissingPhotoTypes(WorkFile workFile, List<? extends AttachmentClassificationType> requiredTypes) {
        Intrinsics.checkNotNullParameter(workFile, "<this>");
        Intrinsics.checkNotNullParameter(requiredTypes, "requiredTypes");
        ArrayList arrayList = new ArrayList();
        for (AttachmentClassificationType attachmentClassificationType : requiredTypes) {
            List<WorkFileAttachment> attachments = workFile.attachments;
            Intrinsics.checkNotNullExpressionValue(attachments, "attachments");
            Iterator<WorkFileAttachment> it = attachments.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                }
                if (it.next().classification == attachmentClassificationType) {
                    break;
                }
                i++;
            }
            if (i == -1) {
                arrayList.add(attachmentClassificationType);
            }
        }
        return arrayList;
    }
}
