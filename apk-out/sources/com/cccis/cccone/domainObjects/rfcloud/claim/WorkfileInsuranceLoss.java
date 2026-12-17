package com.cccis.cccone.domainObjects.rfcloud.claim;

import com.cccis.cccone.xrfmobile.core.serialization.ISODateTimeWithOffsetSerializer;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDateTime;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: WorkfileInsuranceLoss.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0002&'B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bB9\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\nHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00002\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0001¢\u0006\u0002\b%R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000f¨\u0006("}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/claim/WorkfileInsuranceLoss;", "", "typeOfLoss", "", "lossDateTime", "Lkotlinx/datetime/LocalDateTime;", "lossCategory", "<init>", "(Ljava/lang/String;Lkotlinx/datetime/LocalDateTime;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lkotlinx/datetime/LocalDateTime;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTypeOfLoss", "()Ljava/lang/String;", "getLossDateTime$annotations", "()V", "getLossDateTime", "()Lkotlinx/datetime/LocalDateTime;", "getLossCategory", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$domainObjects", "$serializer", "Companion", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class WorkfileInsuranceLoss {
    private final String lossCategory;
    private final LocalDateTime lossDateTime;
    private final String typeOfLoss;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.domainObjects.rfcloud.claim.WorkfileInsuranceLoss$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WorkfileInsuranceLoss._childSerializers$_anonymous_();
        }
    }), null};

    public WorkfileInsuranceLoss() {
        this((String) null, (LocalDateTime) null, (String) null, 7, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ISODateTimeWithOffsetSerializer();
    }

    public static /* synthetic */ WorkfileInsuranceLoss copy$default(WorkfileInsuranceLoss workfileInsuranceLoss, String str, LocalDateTime localDateTime, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = workfileInsuranceLoss.typeOfLoss;
        }
        if ((i & 2) != 0) {
            localDateTime = workfileInsuranceLoss.lossDateTime;
        }
        if ((i & 4) != 0) {
            str2 = workfileInsuranceLoss.lossCategory;
        }
        return workfileInsuranceLoss.copy(str, localDateTime, str2);
    }

    @Serializable(with = ISODateTimeWithOffsetSerializer.class)
    public static /* synthetic */ void getLossDateTime$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTypeOfLoss() {
        return this.typeOfLoss;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LocalDateTime getLossDateTime() {
        return this.lossDateTime;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLossCategory() {
        return this.lossCategory;
    }

    public final WorkfileInsuranceLoss copy(String typeOfLoss, LocalDateTime lossDateTime, String lossCategory) {
        return new WorkfileInsuranceLoss(typeOfLoss, lossDateTime, lossCategory);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WorkfileInsuranceLoss)) {
            return false;
        }
        WorkfileInsuranceLoss workfileInsuranceLoss = (WorkfileInsuranceLoss) other;
        return Intrinsics.areEqual(this.typeOfLoss, workfileInsuranceLoss.typeOfLoss) && Intrinsics.areEqual(this.lossDateTime, workfileInsuranceLoss.lossDateTime) && Intrinsics.areEqual(this.lossCategory, workfileInsuranceLoss.lossCategory);
    }

    public int hashCode() {
        String str = this.typeOfLoss;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        LocalDateTime localDateTime = this.lossDateTime;
        int iHashCode2 = (iHashCode + (localDateTime == null ? 0 : localDateTime.hashCode())) * 31;
        String str2 = this.lossCategory;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "WorkfileInsuranceLoss(typeOfLoss=" + this.typeOfLoss + ", lossDateTime=" + this.lossDateTime + ", lossCategory=" + this.lossCategory + ")";
    }

    /* JADX INFO: compiled from: WorkfileInsuranceLoss.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/claim/WorkfileInsuranceLoss$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/domainObjects/rfcloud/claim/WorkfileInsuranceLoss;", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<WorkfileInsuranceLoss> serializer() {
            return WorkfileInsuranceLoss$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ WorkfileInsuranceLoss(int i, String str, LocalDateTime localDateTime, String str2, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.typeOfLoss = null;
        } else {
            this.typeOfLoss = str;
        }
        if ((i & 2) == 0) {
            this.lossDateTime = null;
        } else {
            this.lossDateTime = localDateTime;
        }
        if ((i & 4) == 0) {
            this.lossCategory = null;
        } else {
            this.lossCategory = str2;
        }
    }

    public WorkfileInsuranceLoss(String str, LocalDateTime localDateTime, String str2) {
        this.typeOfLoss = str;
        this.lossDateTime = localDateTime;
        this.lossCategory = str2;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$domainObjects(WorkfileInsuranceLoss self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.typeOfLoss != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.typeOfLoss);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.lossDateTime != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.lossDateTime);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 2) && self.lossCategory == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.lossCategory);
    }

    public /* synthetic */ WorkfileInsuranceLoss(String str, LocalDateTime localDateTime, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : localDateTime, (i & 4) != 0 ? null : str2);
    }

    public final String getTypeOfLoss() {
        return this.typeOfLoss;
    }

    public final LocalDateTime getLossDateTime() {
        return this.lossDateTime;
    }

    public final String getLossCategory() {
        return this.lossCategory;
    }
}
