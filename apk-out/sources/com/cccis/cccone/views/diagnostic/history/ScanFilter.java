package com.cccis.cccone.views.diagnostic.history;

import android.os.Parcel;
import android.os.Parcelable;
import com.cccis.cccone.domainObjects.rfcloud.diagnostics.ScanPhase;
import com.cccis.cccone.domainObjects.rfcloud.diagnostics.ScanType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DiagnosticViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 /2\u00020\u0001:\u0001/BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u0019J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003JT\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010#J\u0006\u0010$\u001a\u00020\u0005J\u0014\u0010%\u001a\u00020\u000b2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0083\u0004J\n\u0010(\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010)\u001a\u00020\u0003HÖ\u0081\u0004J\u0016\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0010¨\u00060"}, d2 = {"Lcom/cccis/cccone/views/diagnostic/history/ScanFilter;", "Landroid/os/Parcelable;", "displayName", "", "displayOrder", "", "scanPhase", "Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/ScanPhase;", "scanType", "Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/ScanType;", "assignToMe", "", "keyword", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/ScanPhase;Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/ScanType;Ljava/lang/Boolean;Ljava/lang/String;)V", "getDisplayName", "()Ljava/lang/String;", "getDisplayOrder", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getScanPhase", "()Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/ScanPhase;", "getScanType", "()Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/ScanType;", "getAssignToMe", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getKeyword", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/ScanPhase;Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/ScanType;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/cccis/cccone/views/diagnostic/history/ScanFilter;", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ScanFilter implements Parcelable {
    private final Boolean assignToMe;
    private final String displayName;
    private final Integer displayOrder;
    private final String keyword;
    private final ScanPhase scanPhase;
    private final ScanType scanType;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<ScanFilter> CREATOR = new Creator();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: DiagnosticViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ScanFilter> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ScanFilter createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            Boolean boolValueOf = null;
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            ScanPhase scanPhaseValueOf = parcel.readInt() == 0 ? null : ScanPhase.valueOf(parcel.readString());
            ScanType scanTypeValueOf = parcel.readInt() == 0 ? null : ScanType.valueOf(parcel.readString());
            if (parcel.readInt() != 0) {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new ScanFilter(string, numValueOf, scanPhaseValueOf, scanTypeValueOf, boolValueOf, parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ScanFilter[] newArray(int i) {
            return new ScanFilter[i];
        }
    }

    public static /* synthetic */ ScanFilter copy$default(ScanFilter scanFilter, String str, Integer num, ScanPhase scanPhase, ScanType scanType, Boolean bool, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = scanFilter.displayName;
        }
        if ((i & 2) != 0) {
            num = scanFilter.displayOrder;
        }
        if ((i & 4) != 0) {
            scanPhase = scanFilter.scanPhase;
        }
        if ((i & 8) != 0) {
            scanType = scanFilter.scanType;
        }
        if ((i & 16) != 0) {
            bool = scanFilter.assignToMe;
        }
        if ((i & 32) != 0) {
            str2 = scanFilter.keyword;
        }
        Boolean bool2 = bool;
        String str3 = str2;
        return scanFilter.copy(str, num, scanPhase, scanType, bool2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getDisplayOrder() {
        return this.displayOrder;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ScanPhase getScanPhase() {
        return this.scanPhase;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ScanType getScanType() {
        return this.scanType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getAssignToMe() {
        return this.assignToMe;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getKeyword() {
        return this.keyword;
    }

    public final ScanFilter copy(String displayName, Integer displayOrder, ScanPhase scanPhase, ScanType scanType, Boolean assignToMe, String keyword) {
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        return new ScanFilter(displayName, displayOrder, scanPhase, scanType, assignToMe, keyword);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScanFilter)) {
            return false;
        }
        ScanFilter scanFilter = (ScanFilter) other;
        return Intrinsics.areEqual(this.displayName, scanFilter.displayName) && Intrinsics.areEqual(this.displayOrder, scanFilter.displayOrder) && this.scanPhase == scanFilter.scanPhase && this.scanType == scanFilter.scanType && Intrinsics.areEqual(this.assignToMe, scanFilter.assignToMe) && Intrinsics.areEqual(this.keyword, scanFilter.keyword);
    }

    public int hashCode() {
        int iHashCode = this.displayName.hashCode() * 31;
        Integer num = this.displayOrder;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        ScanPhase scanPhase = this.scanPhase;
        int iHashCode3 = (iHashCode2 + (scanPhase == null ? 0 : scanPhase.hashCode())) * 31;
        ScanType scanType = this.scanType;
        int iHashCode4 = (iHashCode3 + (scanType == null ? 0 : scanType.hashCode())) * 31;
        Boolean bool = this.assignToMe;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.keyword;
        return iHashCode5 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "ScanFilter(displayName=" + this.displayName + ", displayOrder=" + this.displayOrder + ", scanPhase=" + this.scanPhase + ", scanType=" + this.scanType + ", assignToMe=" + this.assignToMe + ", keyword=" + this.keyword + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.displayName);
        Integer num = this.displayOrder;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        ScanPhase scanPhase = this.scanPhase;
        if (scanPhase == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(scanPhase.name());
        }
        ScanType scanType = this.scanType;
        if (scanType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(scanType.name());
        }
        Boolean bool = this.assignToMe;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.keyword);
    }

    public ScanFilter(String displayName, Integer num, ScanPhase scanPhase, ScanType scanType, Boolean bool, String str) {
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        this.displayName = displayName;
        this.displayOrder = num;
        this.scanPhase = scanPhase;
        this.scanType = scanType;
        this.assignToMe = bool;
        this.keyword = str;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final Integer getDisplayOrder() {
        return this.displayOrder;
    }

    public final ScanPhase getScanPhase() {
        return this.scanPhase;
    }

    public final ScanType getScanType() {
        return this.scanType;
    }

    public final Boolean getAssignToMe() {
        return this.assignToMe;
    }

    public final String getKeyword() {
        return this.keyword;
    }

    /* JADX INFO: compiled from: DiagnosticViewModel.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0012\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\tH\u0002J\u0012\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\f\u001a\u00020\tH\u0002¨\u0006\u000f"}, d2 = {"Lcom/cccis/cccone/views/diagnostic/history/ScanFilter$Companion;", "", "<init>", "()V", "create", "Lcom/cccis/cccone/views/diagnostic/history/ScanFilter;", "displayName", "", "getScanOrder", "", "scanPhase", "Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/ScanPhase;", "displayOrder", "scanType", "Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/ScanType;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ScanFilter create(String displayName) {
            Intrinsics.checkNotNullParameter(displayName, "displayName");
            int scanOrder = getScanOrder(displayName);
            return new ScanFilter(displayName, Integer.valueOf(scanOrder), scanPhase(scanOrder), scanType(scanOrder), scanOrder == 7 ? true : null, scanOrder == 0 ? displayName : null);
        }

        private final int getScanOrder(String displayName) {
            switch (displayName.hashCode()) {
                case -1904544281:
                    return !displayName.equals("In-process") ? 0 : 2;
                case -1393503117:
                    return !displayName.equals("Clear codes") ? 0 : 5;
                case -1205780022:
                    return !displayName.equals("Calibration") ? 0 : 6;
                case -424575829:
                    return !displayName.equals("Assigned to me") ? 0 : 7;
                case -359087306:
                    return !displayName.equals("Diagnostic scan") ? 0 : 4;
                case 886744378:
                    return !displayName.equals("Post-repair") ? 0 : 3;
                case 1846019607:
                    return displayName.equals("Pre-repair") ? 1 : 0;
                default:
                    return 0;
            }
        }

        private final ScanPhase scanPhase(int displayOrder) {
            if (displayOrder == 1) {
                return ScanPhase.PreRepair;
            }
            if (displayOrder == 2) {
                return ScanPhase.InProcess;
            }
            if (displayOrder != 3) {
                return null;
            }
            return ScanPhase.PostRepair;
        }

        private final ScanType scanType(int displayOrder) {
            if (displayOrder == 4) {
                return ScanType.Diagnostic;
            }
            if (displayOrder == 5) {
                return ScanType.ClearCodes;
            }
            if (displayOrder != 6) {
                return null;
            }
            return ScanType.Calibration;
        }
    }
}
