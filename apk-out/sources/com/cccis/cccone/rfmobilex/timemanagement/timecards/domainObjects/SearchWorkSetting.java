package com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: SearchWorkSettingsResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 ,2\u00020\u0001:\u0002+,B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fBG\b\u0010\u0012\u0006\u0010\r\u001a\u00020\b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u000b\u0010\u0010J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003J\t\u0010\u001d\u001a\u00020\nHÆ\u0003J=\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0014\u0010\u001f\u001a\u00020\n2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010!\u001a\u00020\bHÖ\u0081\u0004J\n\u0010\"\u001a\u00020\u0005HÖ\u0081\u0004J%\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u00002\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0001¢\u0006\u0002\b*R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0018¨\u0006-"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/SearchWorkSetting;", "", "workSettingId", "", "workType", "", "description", "numberOfRepairFacilities", "", "isActive", "", "<init>", "(JLjava/lang/String;Ljava/lang/String;IZ)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLjava/lang/String;Ljava/lang/String;IZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getWorkSettingId", "()J", "getWorkType", "()Ljava/lang/String;", "getDescription", "getNumberOfRepairFacilities", "()I", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$timemanagement", "$serializer", "Companion", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class SearchWorkSetting {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String description;
    private final boolean isActive;
    private final int numberOfRepairFacilities;
    private final long workSettingId;
    private final String workType;

    public static /* synthetic */ SearchWorkSetting copy$default(SearchWorkSetting searchWorkSetting, long j, String str, String str2, int i, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j = searchWorkSetting.workSettingId;
        }
        long j2 = j;
        if ((i2 & 2) != 0) {
            str = searchWorkSetting.workType;
        }
        String str3 = str;
        if ((i2 & 4) != 0) {
            str2 = searchWorkSetting.description;
        }
        String str4 = str2;
        if ((i2 & 8) != 0) {
            i = searchWorkSetting.numberOfRepairFacilities;
        }
        int i3 = i;
        if ((i2 & 16) != 0) {
            z = searchWorkSetting.isActive;
        }
        return searchWorkSetting.copy(j2, str3, str4, i3, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getWorkSettingId() {
        return this.workSettingId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getWorkType() {
        return this.workType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getNumberOfRepairFacilities() {
        return this.numberOfRepairFacilities;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsActive() {
        return this.isActive;
    }

    public final SearchWorkSetting copy(long workSettingId, String workType, String description, int numberOfRepairFacilities, boolean isActive) {
        Intrinsics.checkNotNullParameter(workType, "workType");
        return new SearchWorkSetting(workSettingId, workType, description, numberOfRepairFacilities, isActive);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchWorkSetting)) {
            return false;
        }
        SearchWorkSetting searchWorkSetting = (SearchWorkSetting) other;
        return this.workSettingId == searchWorkSetting.workSettingId && Intrinsics.areEqual(this.workType, searchWorkSetting.workType) && Intrinsics.areEqual(this.description, searchWorkSetting.description) && this.numberOfRepairFacilities == searchWorkSetting.numberOfRepairFacilities && this.isActive == searchWorkSetting.isActive;
    }

    public int hashCode() {
        int iHashCode = ((Long.hashCode(this.workSettingId) * 31) + this.workType.hashCode()) * 31;
        String str = this.description;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.numberOfRepairFacilities)) * 31) + Boolean.hashCode(this.isActive);
    }

    public String toString() {
        return "SearchWorkSetting(workSettingId=" + this.workSettingId + ", workType=" + this.workType + ", description=" + this.description + ", numberOfRepairFacilities=" + this.numberOfRepairFacilities + ", isActive=" + this.isActive + ")";
    }

    /* JADX INFO: compiled from: SearchWorkSettingsResponse.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/SearchWorkSetting$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/SearchWorkSetting;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<SearchWorkSetting> serializer() {
            return SearchWorkSetting$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ SearchWorkSetting(int i, long j, String str, String str2, int i2, boolean z, SerializationConstructorMarker serializationConstructorMarker) {
        if (27 != (i & 27)) {
            PluginExceptionsKt.throwMissingFieldException(i, 27, SearchWorkSetting$$serializer.INSTANCE.getDescriptor());
        }
        this.workSettingId = j;
        this.workType = str;
        if ((i & 4) == 0) {
            this.description = null;
        } else {
            this.description = str2;
        }
        this.numberOfRepairFacilities = i2;
        this.isActive = z;
    }

    public SearchWorkSetting(long j, String workType, String str, int i, boolean z) {
        Intrinsics.checkNotNullParameter(workType, "workType");
        this.workSettingId = j;
        this.workType = workType;
        this.description = str;
        this.numberOfRepairFacilities = i;
        this.isActive = z;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$timemanagement(SearchWorkSetting self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeLongElement(serialDesc, 0, self.workSettingId);
        output.encodeStringElement(serialDesc, 1, self.workType);
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.description != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.description);
        }
        output.encodeIntElement(serialDesc, 3, self.numberOfRepairFacilities);
        output.encodeBooleanElement(serialDesc, 4, self.isActive);
    }

    public /* synthetic */ SearchWorkSetting(long j, String str, String str2, int i, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, str, (i2 & 4) != 0 ? null : str2, i, z);
    }

    public final long getWorkSettingId() {
        return this.workSettingId;
    }

    public final String getWorkType() {
        return this.workType;
    }

    public final String getDescription() {
        return this.description;
    }

    public final int getNumberOfRepairFacilities() {
        return this.numberOfRepairFacilities;
    }

    public final boolean isActive() {
        return this.isActive;
    }
}
