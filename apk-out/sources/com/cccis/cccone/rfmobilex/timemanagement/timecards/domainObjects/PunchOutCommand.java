package com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: PunchOutCommand.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 /2\u00020\u0001:\u0002./B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bBM\b\u0010\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\n\u0010\u0010J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0017J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0017JH\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010 J\u0014\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010$\u001a\u00020\rHÖ\u0081\u0004J\n\u0010%\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u00002\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,H\u0001¢\u0006\u0002\b-R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0015\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0019\u0010\u0017¨\u00060"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchOutCommand;", "", "punchOutDateTime", "", "timecardPunchSourceId", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchSource;", "notes", "latitude", "", "longitude", "<init>", "(Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchSource;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchSource;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getPunchOutDateTime", "()Ljava/lang/String;", "getTimecardPunchSourceId", "()Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchSource;", "getNotes", "getLatitude", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getLongitude", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchSource;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;)Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchOutCommand;", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$timemanagement", "$serializer", "Companion", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class PunchOutCommand {
    private final Double latitude;
    private final Double longitude;
    private final String notes;
    private final String punchOutDateTime;
    private final PunchSource timecardPunchSourceId;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchOutCommand$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PunchOutCommand._childSerializers$_anonymous_();
        }
    }), null, null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return PunchSource.INSTANCE.serializer();
    }

    public static /* synthetic */ PunchOutCommand copy$default(PunchOutCommand punchOutCommand, String str, PunchSource punchSource, String str2, Double d, Double d2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = punchOutCommand.punchOutDateTime;
        }
        if ((i & 2) != 0) {
            punchSource = punchOutCommand.timecardPunchSourceId;
        }
        if ((i & 4) != 0) {
            str2 = punchOutCommand.notes;
        }
        if ((i & 8) != 0) {
            d = punchOutCommand.latitude;
        }
        if ((i & 16) != 0) {
            d2 = punchOutCommand.longitude;
        }
        Double d3 = d2;
        String str3 = str2;
        return punchOutCommand.copy(str, punchSource, str3, d, d3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPunchOutDateTime() {
        return this.punchOutDateTime;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PunchSource getTimecardPunchSourceId() {
        return this.timecardPunchSourceId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getNotes() {
        return this.notes;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Double getLatitude() {
        return this.latitude;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Double getLongitude() {
        return this.longitude;
    }

    public final PunchOutCommand copy(String punchOutDateTime, PunchSource timecardPunchSourceId, String notes, Double latitude, Double longitude) {
        Intrinsics.checkNotNullParameter(punchOutDateTime, "punchOutDateTime");
        return new PunchOutCommand(punchOutDateTime, timecardPunchSourceId, notes, latitude, longitude);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PunchOutCommand)) {
            return false;
        }
        PunchOutCommand punchOutCommand = (PunchOutCommand) other;
        return Intrinsics.areEqual(this.punchOutDateTime, punchOutCommand.punchOutDateTime) && this.timecardPunchSourceId == punchOutCommand.timecardPunchSourceId && Intrinsics.areEqual(this.notes, punchOutCommand.notes) && Intrinsics.areEqual((Object) this.latitude, (Object) punchOutCommand.latitude) && Intrinsics.areEqual((Object) this.longitude, (Object) punchOutCommand.longitude);
    }

    public int hashCode() {
        int iHashCode = this.punchOutDateTime.hashCode() * 31;
        PunchSource punchSource = this.timecardPunchSourceId;
        int iHashCode2 = (iHashCode + (punchSource == null ? 0 : punchSource.hashCode())) * 31;
        String str = this.notes;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Double d = this.latitude;
        int iHashCode4 = (iHashCode3 + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.longitude;
        return iHashCode4 + (d2 != null ? d2.hashCode() : 0);
    }

    public String toString() {
        return "PunchOutCommand(punchOutDateTime=" + this.punchOutDateTime + ", timecardPunchSourceId=" + this.timecardPunchSourceId + ", notes=" + this.notes + ", latitude=" + this.latitude + ", longitude=" + this.longitude + ")";
    }

    /* JADX INFO: compiled from: PunchOutCommand.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchOutCommand$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchOutCommand;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<PunchOutCommand> serializer() {
            return PunchOutCommand$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ PunchOutCommand(int i, String str, PunchSource punchSource, String str2, Double d, Double d2, SerializationConstructorMarker serializationConstructorMarker) {
        if (1 != (i & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1, PunchOutCommand$$serializer.INSTANCE.getDescriptor());
        }
        this.punchOutDateTime = str;
        if ((i & 2) == 0) {
            this.timecardPunchSourceId = null;
        } else {
            this.timecardPunchSourceId = punchSource;
        }
        if ((i & 4) == 0) {
            this.notes = null;
        } else {
            this.notes = str2;
        }
        if ((i & 8) == 0) {
            this.latitude = null;
        } else {
            this.latitude = d;
        }
        if ((i & 16) == 0) {
            this.longitude = null;
        } else {
            this.longitude = d2;
        }
    }

    public PunchOutCommand(String punchOutDateTime, PunchSource punchSource, String str, Double d, Double d2) {
        Intrinsics.checkNotNullParameter(punchOutDateTime, "punchOutDateTime");
        this.punchOutDateTime = punchOutDateTime;
        this.timecardPunchSourceId = punchSource;
        this.notes = str;
        this.latitude = d;
        this.longitude = d2;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$timemanagement(PunchOutCommand self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.punchOutDateTime);
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.timecardPunchSourceId != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.timecardPunchSourceId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.notes != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.notes);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.latitude != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, DoubleSerializer.INSTANCE, self.latitude);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 4) && self.longitude == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 4, DoubleSerializer.INSTANCE, self.longitude);
    }

    public /* synthetic */ PunchOutCommand(String str, PunchSource punchSource, String str2, Double d, Double d2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : punchSource, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : d, (i & 16) != 0 ? null : d2);
    }

    public final String getPunchOutDateTime() {
        return this.punchOutDateTime;
    }

    public final PunchSource getTimecardPunchSourceId() {
        return this.timecardPunchSourceId;
    }

    public final String getNotes() {
        return this.notes;
    }

    public final Double getLatitude() {
        return this.latitude;
    }

    public final Double getLongitude() {
        return this.longitude;
    }
}
