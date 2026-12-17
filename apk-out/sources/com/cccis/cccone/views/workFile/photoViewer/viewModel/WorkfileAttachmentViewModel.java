package com.cccis.cccone.views.workFile.photoViewer.viewModel;

import android.os.Parcel;
import android.os.Parcelable;
import com.cccis.cccone.p002domainobjects.AttachmentClassificationType;
import com.cccis.cccone.p002domainobjects.AttachmentHeaderTagType;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.framework.ui.android.base.BindableViewModel;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileAttachmentViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0099\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0017\u0010\u0018J\u0006\u0010/\u001a\u000200J\u0016\u00101\u001a\u0002022\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u000200R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u001fR\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u001fR\u0013\u0010\f\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001eR\u0013\u0010\r\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001eR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001eR\u0015\u0010\u0013\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010(\u001a\u0004\b\u0013\u0010'R\u0015\u0010\u0014\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010(\u001a\u0004\b)\u0010'R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b*\u0010%R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001eR\u0017\u0010,\u001a\u00020\n¢\u0006\u000e\n\u0000\u0012\u0004\b-\u0010.\u001a\u0004\b,\u0010\u001f¨\u00066"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoViewer/viewModel/WorkfileAttachmentViewModel;", "Lcom/cccis/framework/ui/android/base/BindableViewModel;", "Landroid/os/Parcelable;", "workFileID", "", "createDateTime", "Ljava/util/Date;", "guid", "", "isVisibleCustomer", "", "isSentExternally", "label", "repairPhaseName", "classification", "Lcom/cccis/cccone/domainobjects/AttachmentClassificationType;", "tagType", "Lcom/cccis/cccone/domainobjects/AttachmentHeaderTagType;", "internalAttachmentTypeCode", "isPrimary", "originalIsVisibleCustomer", "originalTagType", "notes", "<init>", "(JLjava/util/Date;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/domainobjects/AttachmentClassificationType;Lcom/cccis/cccone/domainobjects/AttachmentHeaderTagType;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/cccis/cccone/domainobjects/AttachmentHeaderTagType;Ljava/lang/String;)V", "getWorkFileID", "()J", "getCreateDateTime", "()Ljava/util/Date;", "getGuid", "()Ljava/lang/String;", "()Z", "getLabel", "getRepairPhaseName", "getClassification", "()Lcom/cccis/cccone/domainobjects/AttachmentClassificationType;", "getTagType", "()Lcom/cccis/cccone/domainobjects/AttachmentHeaderTagType;", "getInternalAttachmentTypeCode", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getOriginalIsVisibleCustomer", "getOriginalTagType", "getNotes", "isCheckListItem", "isCheckListItem$annotations", "()V", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileAttachmentViewModel extends BindableViewModel implements Parcelable {
    private final AttachmentClassificationType classification;
    private final Date createDateTime;
    private final String guid;
    private final String internalAttachmentTypeCode;
    private final boolean isCheckListItem;
    private final Boolean isPrimary;
    private final boolean isSentExternally;
    private final boolean isVisibleCustomer;
    private final String label;
    private final String notes;
    private final Boolean originalIsVisibleCustomer;
    private final AttachmentHeaderTagType originalTagType;
    private final String repairPhaseName;
    private final AttachmentHeaderTagType tagType;
    private final long workFileID;
    public static final Parcelable.Creator<WorkfileAttachmentViewModel> CREATOR = new Creator();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: WorkfileAttachmentViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<WorkfileAttachmentViewModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Parcelable.Creator
        public final WorkfileAttachmentViewModel createFromParcel(Parcel parcel) {
            AttachmentHeaderTagType attachmentHeaderTagTypeValueOf;
            AttachmentHeaderTagType attachmentHeaderTagTypeValueOf2;
            Object objValueOf;
            Object objValueOf2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            long j = parcel.readLong();
            Date date = (Date) parcel.readSerializable();
            String string = parcel.readString();
            boolean z = true;
            boolean z2 = false;
            if (parcel.readInt() == 0) {
                z = false;
            }
            if (parcel.readInt() != 0) {
                z2 = true;
            }
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            AttachmentClassificationType attachmentClassificationTypeValueOf = parcel.readInt() == 0 ? null : AttachmentClassificationType.valueOf(parcel.readString());
            if (parcel.readInt() == 0) {
                attachmentHeaderTagTypeValueOf = null;
                attachmentHeaderTagTypeValueOf2 = null;
            } else {
                attachmentHeaderTagTypeValueOf = AttachmentHeaderTagType.valueOf(parcel.readString());
                attachmentHeaderTagTypeValueOf2 = null;
            }
            String string4 = parcel.readString();
            if (parcel.readInt() == 0) {
                objValueOf = attachmentHeaderTagTypeValueOf2;
            } else {
                objValueOf = Boolean.valueOf(parcel.readInt() != 0 ? z : false);
            }
            if (parcel.readInt() == 0) {
                objValueOf2 = attachmentHeaderTagTypeValueOf2;
            } else {
                objValueOf2 = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() != 0) {
                attachmentHeaderTagTypeValueOf2 = AttachmentHeaderTagType.valueOf(parcel.readString());
            }
            return new WorkfileAttachmentViewModel(j, date, string, z, z2, string2, string3, attachmentClassificationTypeValueOf, attachmentHeaderTagTypeValueOf, string4, objValueOf, objValueOf2, attachmentHeaderTagTypeValueOf2, parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final WorkfileAttachmentViewModel[] newArray(int i) {
            return new WorkfileAttachmentViewModel[i];
        }
    }

    public static /* synthetic */ void isCheckListItem$annotations() {
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeLong(this.workFileID);
        dest.writeSerializable(this.createDateTime);
        dest.writeString(this.guid);
        dest.writeInt(this.isVisibleCustomer ? 1 : 0);
        dest.writeInt(this.isSentExternally ? 1 : 0);
        dest.writeString(this.label);
        dest.writeString(this.repairPhaseName);
        AttachmentClassificationType attachmentClassificationType = this.classification;
        if (attachmentClassificationType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(attachmentClassificationType.name());
        }
        AttachmentHeaderTagType attachmentHeaderTagType = this.tagType;
        if (attachmentHeaderTagType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(attachmentHeaderTagType.name());
        }
        dest.writeString(this.internalAttachmentTypeCode);
        Boolean bool = this.isPrimary;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.originalIsVisibleCustomer;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        AttachmentHeaderTagType attachmentHeaderTagType2 = this.originalTagType;
        if (attachmentHeaderTagType2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(attachmentHeaderTagType2.name());
        }
        dest.writeString(this.notes);
    }

    public WorkfileAttachmentViewModel(long j, Date createDateTime, String guid, boolean z, boolean z2, String str, String str2, AttachmentClassificationType attachmentClassificationType, AttachmentHeaderTagType attachmentHeaderTagType, String str3, Boolean bool, Boolean bool2, AttachmentHeaderTagType attachmentHeaderTagType2, String str4) {
        Intrinsics.checkNotNullParameter(createDateTime, "createDateTime");
        Intrinsics.checkNotNullParameter(guid, "guid");
        this.workFileID = j;
        this.createDateTime = createDateTime;
        this.guid = guid;
        this.isVisibleCustomer = z;
        this.isSentExternally = z2;
        this.label = str;
        this.repairPhaseName = str2;
        this.classification = attachmentClassificationType;
        this.tagType = attachmentHeaderTagType;
        this.internalAttachmentTypeCode = str3;
        this.isPrimary = bool;
        this.originalIsVisibleCustomer = bool2;
        this.originalTagType = attachmentHeaderTagType2;
        this.notes = str4;
        this.isCheckListItem = Intrinsics.areEqual(str3, WorkFile.INTERNAL_ATTACHMENT_TYPE_CODE_SOP);
    }

    public /* synthetic */ WorkfileAttachmentViewModel(long j, Date date, String str, boolean z, boolean z2, String str2, String str3, AttachmentClassificationType attachmentClassificationType, AttachmentHeaderTagType attachmentHeaderTagType, String str4, Boolean bool, Boolean bool2, AttachmentHeaderTagType attachmentHeaderTagType2, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, date, str, (i & 8) != 0 ? false : z, (i & 16) != 0 ? false : z2, (i & 32) != 0 ? null : str2, (i & 64) != 0 ? null : str3, (i & 128) != 0 ? null : attachmentClassificationType, (i & 256) != 0 ? null : attachmentHeaderTagType, (i & 512) != 0 ? null : str4, (i & 1024) != 0 ? null : bool, bool2, attachmentHeaderTagType2, str5);
    }

    public final long getWorkFileID() {
        return this.workFileID;
    }

    public final Date getCreateDateTime() {
        return this.createDateTime;
    }

    public final String getGuid() {
        return this.guid;
    }

    /* JADX INFO: renamed from: isVisibleCustomer, reason: from getter */
    public final boolean getIsVisibleCustomer() {
        return this.isVisibleCustomer;
    }

    /* JADX INFO: renamed from: isSentExternally, reason: from getter */
    public final boolean getIsSentExternally() {
        return this.isSentExternally;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getRepairPhaseName() {
        return this.repairPhaseName;
    }

    public final AttachmentClassificationType getClassification() {
        return this.classification;
    }

    public final AttachmentHeaderTagType getTagType() {
        return this.tagType;
    }

    public final String getInternalAttachmentTypeCode() {
        return this.internalAttachmentTypeCode;
    }

    /* JADX INFO: renamed from: isPrimary, reason: from getter */
    public final Boolean getIsPrimary() {
        return this.isPrimary;
    }

    public final Boolean getOriginalIsVisibleCustomer() {
        return this.originalIsVisibleCustomer;
    }

    public final AttachmentHeaderTagType getOriginalTagType() {
        return this.originalTagType;
    }

    public final String getNotes() {
        return this.notes;
    }

    /* JADX INFO: renamed from: isCheckListItem, reason: from getter */
    public final boolean getIsCheckListItem() {
        return this.isCheckListItem;
    }
}
