package com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.punchConfirmation;

import com.cccis.cccone.domainObjects.rfcloud.repairFacility.RepairFacility;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchInResponse;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchType;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.util.PunchTypeItemUtil;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.util.TimeClockUtil;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.PunchTypeItem;
import com.cccis.cccone.xrfmobile.core.date.LocalDateTime_ExtKt;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDateTime;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: PunchInConfirmationModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 -2\u00020\u0001:\u0002-.BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fBS\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u000b\u0010\u0011J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\nHÆ\u0003JE\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0014\u0010!\u001a\u00020\n2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010#\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010$\u001a\u00020\u0005HÖ\u0081\u0004J%\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00002\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+H\u0001¢\u0006\u0002\b,R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0019¨\u0006/"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/punchConfirmation/PunchInConfirmationModel;", "", "id", "", LinkHeader.Parameters.Title, "", "punchDescription", "punchDateTime", "shopLocation", "isBreak", "", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()J", "getTitle", "()Ljava/lang/String;", "getPunchDescription", "getPunchDateTime", "getShopLocation", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$timemanagement", "Companion", "$serializer", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class PunchInConfirmationModel {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final long id;
    private final boolean isBreak;
    private final String punchDateTime;
    private final String punchDescription;
    private final String shopLocation;
    private final String title;

    public PunchInConfirmationModel() {
        this(0L, (String) null, (String) null, (String) null, (String) null, false, 63, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ PunchInConfirmationModel copy$default(PunchInConfirmationModel punchInConfirmationModel, long j, String str, String str2, String str3, String str4, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            j = punchInConfirmationModel.id;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            str = punchInConfirmationModel.title;
        }
        String str5 = str;
        if ((i & 4) != 0) {
            str2 = punchInConfirmationModel.punchDescription;
        }
        String str6 = str2;
        if ((i & 8) != 0) {
            str3 = punchInConfirmationModel.punchDateTime;
        }
        String str7 = str3;
        if ((i & 16) != 0) {
            str4 = punchInConfirmationModel.shopLocation;
        }
        String str8 = str4;
        if ((i & 32) != 0) {
            z = punchInConfirmationModel.isBreak;
        }
        return punchInConfirmationModel.copy(j2, str5, str6, str7, str8, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPunchDescription() {
        return this.punchDescription;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPunchDateTime() {
        return this.punchDateTime;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getShopLocation() {
        return this.shopLocation;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsBreak() {
        return this.isBreak;
    }

    public final PunchInConfirmationModel copy(long id, String title, String punchDescription, String punchDateTime, String shopLocation, boolean isBreak) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(punchDescription, "punchDescription");
        Intrinsics.checkNotNullParameter(punchDateTime, "punchDateTime");
        Intrinsics.checkNotNullParameter(shopLocation, "shopLocation");
        return new PunchInConfirmationModel(id, title, punchDescription, punchDateTime, shopLocation, isBreak);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PunchInConfirmationModel)) {
            return false;
        }
        PunchInConfirmationModel punchInConfirmationModel = (PunchInConfirmationModel) other;
        return this.id == punchInConfirmationModel.id && Intrinsics.areEqual(this.title, punchInConfirmationModel.title) && Intrinsics.areEqual(this.punchDescription, punchInConfirmationModel.punchDescription) && Intrinsics.areEqual(this.punchDateTime, punchInConfirmationModel.punchDateTime) && Intrinsics.areEqual(this.shopLocation, punchInConfirmationModel.shopLocation) && this.isBreak == punchInConfirmationModel.isBreak;
    }

    public int hashCode() {
        return (((((((((Long.hashCode(this.id) * 31) + this.title.hashCode()) * 31) + this.punchDescription.hashCode()) * 31) + this.punchDateTime.hashCode()) * 31) + this.shopLocation.hashCode()) * 31) + Boolean.hashCode(this.isBreak);
    }

    public String toString() {
        return "PunchInConfirmationModel(id=" + this.id + ", title=" + this.title + ", punchDescription=" + this.punchDescription + ", punchDateTime=" + this.punchDateTime + ", shopLocation=" + this.shopLocation + ", isBreak=" + this.isBreak + ")";
    }

    public /* synthetic */ PunchInConfirmationModel(int i, long j, String str, String str2, String str3, String str4, boolean z, SerializationConstructorMarker serializationConstructorMarker) {
        this.id = (i & 1) == 0 ? 0L : j;
        if ((i & 2) == 0) {
            this.title = "";
        } else {
            this.title = str;
        }
        if ((i & 4) == 0) {
            this.punchDescription = "";
        } else {
            this.punchDescription = str2;
        }
        if ((i & 8) == 0) {
            this.punchDateTime = "";
        } else {
            this.punchDateTime = str3;
        }
        if ((i & 16) == 0) {
            this.shopLocation = "";
        } else {
            this.shopLocation = str4;
        }
        if ((i & 32) == 0) {
            this.isBreak = false;
        } else {
            this.isBreak = z;
        }
    }

    public PunchInConfirmationModel(long j, String title, String punchDescription, String punchDateTime, String shopLocation, boolean z) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(punchDescription, "punchDescription");
        Intrinsics.checkNotNullParameter(punchDateTime, "punchDateTime");
        Intrinsics.checkNotNullParameter(shopLocation, "shopLocation");
        this.id = j;
        this.title = title;
        this.punchDescription = punchDescription;
        this.punchDateTime = punchDateTime;
        this.shopLocation = shopLocation;
        this.isBreak = z;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$timemanagement(PunchInConfirmationModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.id != 0) {
            output.encodeLongElement(serialDesc, 0, self.id);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.title, "")) {
            output.encodeStringElement(serialDesc, 1, self.title);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.punchDescription, "")) {
            output.encodeStringElement(serialDesc, 2, self.punchDescription);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.punchDateTime, "")) {
            output.encodeStringElement(serialDesc, 3, self.punchDateTime);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || !Intrinsics.areEqual(self.shopLocation, "")) {
            output.encodeStringElement(serialDesc, 4, self.shopLocation);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.isBreak) {
            output.encodeBooleanElement(serialDesc, 5, self.isBreak);
        }
    }

    public /* synthetic */ PunchInConfirmationModel(long j, String str, String str2, String str3, String str4, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? "" : str3, (i & 16) == 0 ? str4 : "", (i & 32) != 0 ? false : z);
    }

    public final long getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getPunchDescription() {
        return this.punchDescription;
    }

    public final String getPunchDateTime() {
        return this.punchDateTime;
    }

    public final String getShopLocation() {
        return this.shopLocation;
    }

    public final boolean isBreak() {
        return this.isBreak;
    }

    /* JADX INFO: compiled from: PunchInConfirmationModel.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rJ\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f¨\u0006\u0010"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/punchConfirmation/PunchInConfirmationModel$Companion;", "", "<init>", "()V", "create", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/punchConfirmation/PunchInConfirmationModel;", "response", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchInResponse;", "punchTypeItem", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/PunchTypeItem;", "repairFacility", "Lcom/cccis/cccone/domainObjects/rfcloud/repairFacility/RepairFacility;", "punchDateTime", "Lkotlinx/datetime/LocalDateTime;", "serializer", "Lkotlinx/serialization/KSerializer;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<PunchInConfirmationModel> serializer() {
            return PunchInConfirmationModel$$serializer.INSTANCE;
        }

        public final PunchInConfirmationModel create(PunchInResponse response, PunchTypeItem punchTypeItem, RepairFacility repairFacility, LocalDateTime punchDateTime) {
            String name;
            Intrinsics.checkNotNullParameter(response, "response");
            Intrinsics.checkNotNullParameter(punchTypeItem, "punchTypeItem");
            Intrinsics.checkNotNullParameter(punchDateTime, "punchDateTime");
            return new PunchInConfirmationModel(response.getTimecardPunchId(), punchTypeItem.getType() == PunchType.Break ? "BREAK TIME" : "CLOCKED-IN", PunchTypeItemUtil.INSTANCE.getPunchDescription(punchTypeItem, true), TimeClockUtil.INSTANCE.formattedPunchConfirmationDateTime(LocalDateTime_ExtKt.fromUtc(punchDateTime)), (punchTypeItem.getType() == PunchType.Break || repairFacility == null || (name = repairFacility.getName()) == null) ? "" : name, punchTypeItem.getType() == PunchType.Break);
        }
    }
}
