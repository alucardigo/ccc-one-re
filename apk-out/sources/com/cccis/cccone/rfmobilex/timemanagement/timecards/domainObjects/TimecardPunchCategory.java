package com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: TimecardPunchCategoryResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0002*+B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nB?\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\t\u0010\u000fJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0016J8\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0014\u0010\u001e\u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010 \u001a\u00020\fHÖ\u0081\u0004J\n\u0010!\u001a\u00020\u0005HÖ\u0081\u0004J%\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00002\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0001¢\u0006\u0002\b)R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0014R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016¨\u0006,"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardPunchCategory;", "", "categorySettingId", "", "categoryName", "", "isPaid", "", "durationSeconds", "<init>", "(JLjava/lang/String;ZLjava/lang/Long;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLjava/lang/String;ZLjava/lang/Long;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getCategorySettingId", "()J", "getCategoryName", "()Ljava/lang/String;", "()Z", "getDurationSeconds", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "component4", "copy", "(JLjava/lang/String;ZLjava/lang/Long;)Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardPunchCategory;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$timemanagement", "$serializer", "Companion", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class TimecardPunchCategory {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String categoryName;
    private final long categorySettingId;
    private final Long durationSeconds;
    private final boolean isPaid;

    public static /* synthetic */ TimecardPunchCategory copy$default(TimecardPunchCategory timecardPunchCategory, long j, String str, boolean z, Long l, int i, Object obj) {
        if ((i & 1) != 0) {
            j = timecardPunchCategory.categorySettingId;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            str = timecardPunchCategory.categoryName;
        }
        String str2 = str;
        if ((i & 4) != 0) {
            z = timecardPunchCategory.isPaid;
        }
        boolean z2 = z;
        if ((i & 8) != 0) {
            l = timecardPunchCategory.durationSeconds;
        }
        return timecardPunchCategory.copy(j2, str2, z2, l);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getCategorySettingId() {
        return this.categorySettingId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCategoryName() {
        return this.categoryName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsPaid() {
        return this.isPaid;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getDurationSeconds() {
        return this.durationSeconds;
    }

    public final TimecardPunchCategory copy(long categorySettingId, String categoryName, boolean isPaid, Long durationSeconds) {
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        return new TimecardPunchCategory(categorySettingId, categoryName, isPaid, durationSeconds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimecardPunchCategory)) {
            return false;
        }
        TimecardPunchCategory timecardPunchCategory = (TimecardPunchCategory) other;
        return this.categorySettingId == timecardPunchCategory.categorySettingId && Intrinsics.areEqual(this.categoryName, timecardPunchCategory.categoryName) && this.isPaid == timecardPunchCategory.isPaid && Intrinsics.areEqual(this.durationSeconds, timecardPunchCategory.durationSeconds);
    }

    public int hashCode() {
        int iHashCode = ((((Long.hashCode(this.categorySettingId) * 31) + this.categoryName.hashCode()) * 31) + Boolean.hashCode(this.isPaid)) * 31;
        Long l = this.durationSeconds;
        return iHashCode + (l == null ? 0 : l.hashCode());
    }

    public String toString() {
        return "TimecardPunchCategory(categorySettingId=" + this.categorySettingId + ", categoryName=" + this.categoryName + ", isPaid=" + this.isPaid + ", durationSeconds=" + this.durationSeconds + ")";
    }

    /* JADX INFO: compiled from: TimecardPunchCategoryResponse.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardPunchCategory$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardPunchCategory;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<TimecardPunchCategory> serializer() {
            return TimecardPunchCategory$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ TimecardPunchCategory(int i, long j, String str, boolean z, Long l, SerializationConstructorMarker serializationConstructorMarker) {
        if (7 != (i & 7)) {
            PluginExceptionsKt.throwMissingFieldException(i, 7, TimecardPunchCategory$$serializer.INSTANCE.getDescriptor());
        }
        this.categorySettingId = j;
        this.categoryName = str;
        this.isPaid = z;
        if ((i & 8) == 0) {
            this.durationSeconds = null;
        } else {
            this.durationSeconds = l;
        }
    }

    public TimecardPunchCategory(long j, String categoryName, boolean z, Long l) {
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        this.categorySettingId = j;
        this.categoryName = categoryName;
        this.isPaid = z;
        this.durationSeconds = l;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$timemanagement(TimecardPunchCategory self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeLongElement(serialDesc, 0, self.categorySettingId);
        output.encodeStringElement(serialDesc, 1, self.categoryName);
        output.encodeBooleanElement(serialDesc, 2, self.isPaid);
        if (!output.shouldEncodeElementDefault(serialDesc, 3) && self.durationSeconds == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 3, LongSerializer.INSTANCE, self.durationSeconds);
    }

    public /* synthetic */ TimecardPunchCategory(long j, String str, boolean z, Long l, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, str, z, (i & 8) != 0 ? null : l);
    }

    public final long getCategorySettingId() {
        return this.categorySettingId;
    }

    public final String getCategoryName() {
        return this.categoryName;
    }

    public final boolean isPaid() {
        return this.isPaid;
    }

    public final Long getDurationSeconds() {
        return this.durationSeconds;
    }
}
