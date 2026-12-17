package com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.vehicle;

import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossRefurbEngineType;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossRefurbInteriorType;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossRefurbPaintType;
import com.cccis.cccone.xrfmobile.core.serialization.ISODateTimeWithOffsetSerializer;
import java.lang.annotation.Annotation;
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
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: Refurb.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 P2\u00020\u0001:\u0002OPB£\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0016\u0010\u0017B\u009d\u0001\b\u0010\u0012\u0006\u0010\u0018\u001a\u00020\u0006\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u0016\u0010\u001bJ\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00106\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010 J\u000b\u00107\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0010\u00108\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010'J\u0010\u00109\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010 J\u000b\u0010:\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u0010\u0010<\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010 J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010@\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010 Jª\u0001\u0010A\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010BJ\u0014\u0010C\u001a\u00020\n2\b\u0010D\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010E\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010F\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020\u00002\u0006\u0010J\u001a\u00020K2\u0006\u0010L\u001a\u00020MH\u0001¢\u0006\u0002\bNR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u001f\u0010 R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010(\u001a\u0004\b&\u0010'R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010!\u001a\u0004\b)\u0010 R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010!\u001a\u0004\b.\u0010 R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001dR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\u001dR\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010!\u001a\u0004\b3\u0010 ¨\u0006Q"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/vehicle/Refurb;", "", "code", "", "category", "purchasePrice", "", "purchaseDate", "Lkotlinx/datetime/LocalDateTime;", "dateSet", "", "mileage", "fuel", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossRefurbEngineType;", "paintType", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossRefurbPaintType;", "numTires", "tireWear", "interiorType", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossRefurbInteriorType;", "afOption", "restorePrice", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lkotlinx/datetime/LocalDateTime;Ljava/lang/Boolean;Ljava/lang/Integer;Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossRefurbEngineType;Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossRefurbPaintType;Ljava/lang/Integer;Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossRefurbInteriorType;Ljava/lang/String;Ljava/lang/Integer;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lkotlinx/datetime/LocalDateTime;Ljava/lang/Boolean;Ljava/lang/Integer;Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossRefurbEngineType;Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossRefurbPaintType;Ljava/lang/Integer;Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossRefurbInteriorType;Ljava/lang/String;Ljava/lang/Integer;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getCode", "()Ljava/lang/String;", "getCategory", "getPurchasePrice", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPurchaseDate$annotations", "()V", "getPurchaseDate", "()Lkotlinx/datetime/LocalDateTime;", "getDateSet", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getMileage", "getFuel", "()Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossRefurbEngineType;", "getPaintType", "()Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossRefurbPaintType;", "getNumTires", "getTireWear", "getInteriorType", "()Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossRefurbInteriorType;", "getAfOption", "getRestorePrice", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lkotlinx/datetime/LocalDateTime;Ljava/lang/Boolean;Ljava/lang/Integer;Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossRefurbEngineType;Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossRefurbPaintType;Ljava/lang/Integer;Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossRefurbInteriorType;Ljava/lang/String;Ljava/lang/Integer;)Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/vehicle/Refurb;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$tlvaluation", "$serializer", "Companion", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class Refurb {
    private final String afOption;
    private final String category;
    private final String code;
    private final Boolean dateSet;
    private final TotalLossRefurbEngineType fuel;
    private final TotalLossRefurbInteriorType interiorType;
    private final Integer mileage;
    private final Integer numTires;
    private final TotalLossRefurbPaintType paintType;
    private final LocalDateTime purchaseDate;
    private final Integer purchasePrice;
    private final Integer restorePrice;
    private final String tireWear;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.vehicle.Refurb$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Refurb._childSerializers$_anonymous_();
        }
    }), null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.vehicle.Refurb$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Refurb._childSerializers$_anonymous_$0();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.vehicle.Refurb$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Refurb._childSerializers$_anonymous_$1();
        }
    }), null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.vehicle.Refurb$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Refurb._childSerializers$_anonymous_$2();
        }
    }), null, null};

    public Refurb() {
        this((String) null, (String) null, (Integer) null, (LocalDateTime) null, (Boolean) null, (Integer) null, (TotalLossRefurbEngineType) null, (TotalLossRefurbPaintType) null, (Integer) null, (String) null, (TotalLossRefurbInteriorType) null, (String) null, (Integer) null, 8191, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ISODateTimeWithOffsetSerializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return EnumsKt.createAnnotatedEnumSerializer("com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossRefurbEngineType", TotalLossRefurbEngineType.values(), new String[]{"FUELNONE", "GAS", "DIESEL"}, new Annotation[][]{null, null, null}, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return EnumsKt.createAnnotatedEnumSerializer("com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossRefurbPaintType", TotalLossRefurbPaintType.values(), new String[]{"NONE", "BASIC", "STANDARD", "CUSTOM"}, new Annotation[][]{null, null, null, null}, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
        return EnumsKt.createAnnotatedEnumSerializer("com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossRefurbInteriorType", TotalLossRefurbInteriorType.values(), new String[]{"NONE", "LEATHER", "CLOTH", "VINYL"}, new Annotation[][]{null, null, null, null}, null);
    }

    public static /* synthetic */ Refurb copy$default(Refurb refurb, String str, String str2, Integer num, LocalDateTime localDateTime, Boolean bool, Integer num2, TotalLossRefurbEngineType totalLossRefurbEngineType, TotalLossRefurbPaintType totalLossRefurbPaintType, Integer num3, String str3, TotalLossRefurbInteriorType totalLossRefurbInteriorType, String str4, Integer num4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = refurb.code;
        }
        return refurb.copy(str, (i & 2) != 0 ? refurb.category : str2, (i & 4) != 0 ? refurb.purchasePrice : num, (i & 8) != 0 ? refurb.purchaseDate : localDateTime, (i & 16) != 0 ? refurb.dateSet : bool, (i & 32) != 0 ? refurb.mileage : num2, (i & 64) != 0 ? refurb.fuel : totalLossRefurbEngineType, (i & 128) != 0 ? refurb.paintType : totalLossRefurbPaintType, (i & 256) != 0 ? refurb.numTires : num3, (i & 512) != 0 ? refurb.tireWear : str3, (i & 1024) != 0 ? refurb.interiorType : totalLossRefurbInteriorType, (i & 2048) != 0 ? refurb.afOption : str4, (i & 4096) != 0 ? refurb.restorePrice : num4);
    }

    @Serializable(with = ISODateTimeWithOffsetSerializer.class)
    public static /* synthetic */ void getPurchaseDate$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getTireWear() {
        return this.tireWear;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final TotalLossRefurbInteriorType getInteriorType() {
        return this.interiorType;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getAfOption() {
        return this.afOption;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Integer getRestorePrice() {
        return this.restorePrice;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getPurchasePrice() {
        return this.purchasePrice;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LocalDateTime getPurchaseDate() {
        return this.purchaseDate;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getDateSet() {
        return this.dateSet;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getMileage() {
        return this.mileage;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final TotalLossRefurbEngineType getFuel() {
        return this.fuel;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final TotalLossRefurbPaintType getPaintType() {
        return this.paintType;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Integer getNumTires() {
        return this.numTires;
    }

    public final Refurb copy(String code, String category, Integer purchasePrice, LocalDateTime purchaseDate, Boolean dateSet, Integer mileage, TotalLossRefurbEngineType fuel, TotalLossRefurbPaintType paintType, Integer numTires, String tireWear, TotalLossRefurbInteriorType interiorType, String afOption, Integer restorePrice) {
        return new Refurb(code, category, purchasePrice, purchaseDate, dateSet, mileage, fuel, paintType, numTires, tireWear, interiorType, afOption, restorePrice);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Refurb)) {
            return false;
        }
        Refurb refurb = (Refurb) other;
        return Intrinsics.areEqual(this.code, refurb.code) && Intrinsics.areEqual(this.category, refurb.category) && Intrinsics.areEqual(this.purchasePrice, refurb.purchasePrice) && Intrinsics.areEqual(this.purchaseDate, refurb.purchaseDate) && Intrinsics.areEqual(this.dateSet, refurb.dateSet) && Intrinsics.areEqual(this.mileage, refurb.mileage) && this.fuel == refurb.fuel && this.paintType == refurb.paintType && Intrinsics.areEqual(this.numTires, refurb.numTires) && Intrinsics.areEqual(this.tireWear, refurb.tireWear) && this.interiorType == refurb.interiorType && Intrinsics.areEqual(this.afOption, refurb.afOption) && Intrinsics.areEqual(this.restorePrice, refurb.restorePrice);
    }

    public int hashCode() {
        String str = this.code;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.category;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.purchasePrice;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        LocalDateTime localDateTime = this.purchaseDate;
        int iHashCode4 = (iHashCode3 + (localDateTime == null ? 0 : localDateTime.hashCode())) * 31;
        Boolean bool = this.dateSet;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num2 = this.mileage;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        TotalLossRefurbEngineType totalLossRefurbEngineType = this.fuel;
        int iHashCode7 = (iHashCode6 + (totalLossRefurbEngineType == null ? 0 : totalLossRefurbEngineType.hashCode())) * 31;
        TotalLossRefurbPaintType totalLossRefurbPaintType = this.paintType;
        int iHashCode8 = (iHashCode7 + (totalLossRefurbPaintType == null ? 0 : totalLossRefurbPaintType.hashCode())) * 31;
        Integer num3 = this.numTires;
        int iHashCode9 = (iHashCode8 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str3 = this.tireWear;
        int iHashCode10 = (iHashCode9 + (str3 == null ? 0 : str3.hashCode())) * 31;
        TotalLossRefurbInteriorType totalLossRefurbInteriorType = this.interiorType;
        int iHashCode11 = (iHashCode10 + (totalLossRefurbInteriorType == null ? 0 : totalLossRefurbInteriorType.hashCode())) * 31;
        String str4 = this.afOption;
        int iHashCode12 = (iHashCode11 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num4 = this.restorePrice;
        return iHashCode12 + (num4 != null ? num4.hashCode() : 0);
    }

    public String toString() {
        return "Refurb(code=" + this.code + ", category=" + this.category + ", purchasePrice=" + this.purchasePrice + ", purchaseDate=" + this.purchaseDate + ", dateSet=" + this.dateSet + ", mileage=" + this.mileage + ", fuel=" + this.fuel + ", paintType=" + this.paintType + ", numTires=" + this.numTires + ", tireWear=" + this.tireWear + ", interiorType=" + this.interiorType + ", afOption=" + this.afOption + ", restorePrice=" + this.restorePrice + ")";
    }

    /* JADX INFO: compiled from: Refurb.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/vehicle/Refurb$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/vehicle/Refurb;", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<Refurb> serializer() {
            return Refurb$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ Refurb(int i, String str, String str2, Integer num, LocalDateTime localDateTime, Boolean bool, Integer num2, TotalLossRefurbEngineType totalLossRefurbEngineType, TotalLossRefurbPaintType totalLossRefurbPaintType, Integer num3, String str3, TotalLossRefurbInteriorType totalLossRefurbInteriorType, String str4, Integer num4, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.code = null;
        } else {
            this.code = str;
        }
        if ((i & 2) == 0) {
            this.category = null;
        } else {
            this.category = str2;
        }
        if ((i & 4) == 0) {
            this.purchasePrice = null;
        } else {
            this.purchasePrice = num;
        }
        if ((i & 8) == 0) {
            this.purchaseDate = null;
        } else {
            this.purchaseDate = localDateTime;
        }
        if ((i & 16) == 0) {
            this.dateSet = null;
        } else {
            this.dateSet = bool;
        }
        if ((i & 32) == 0) {
            this.mileage = null;
        } else {
            this.mileage = num2;
        }
        if ((i & 64) == 0) {
            this.fuel = null;
        } else {
            this.fuel = totalLossRefurbEngineType;
        }
        if ((i & 128) == 0) {
            this.paintType = null;
        } else {
            this.paintType = totalLossRefurbPaintType;
        }
        if ((i & 256) == 0) {
            this.numTires = null;
        } else {
            this.numTires = num3;
        }
        if ((i & 512) == 0) {
            this.tireWear = null;
        } else {
            this.tireWear = str3;
        }
        if ((i & 1024) == 0) {
            this.interiorType = null;
        } else {
            this.interiorType = totalLossRefurbInteriorType;
        }
        if ((i & 2048) == 0) {
            this.afOption = null;
        } else {
            this.afOption = str4;
        }
        if ((i & 4096) == 0) {
            this.restorePrice = null;
        } else {
            this.restorePrice = num4;
        }
    }

    public Refurb(String str, String str2, Integer num, LocalDateTime localDateTime, Boolean bool, Integer num2, TotalLossRefurbEngineType totalLossRefurbEngineType, TotalLossRefurbPaintType totalLossRefurbPaintType, Integer num3, String str3, TotalLossRefurbInteriorType totalLossRefurbInteriorType, String str4, Integer num4) {
        this.code = str;
        this.category = str2;
        this.purchasePrice = num;
        this.purchaseDate = localDateTime;
        this.dateSet = bool;
        this.mileage = num2;
        this.fuel = totalLossRefurbEngineType;
        this.paintType = totalLossRefurbPaintType;
        this.numTires = num3;
        this.tireWear = str3;
        this.interiorType = totalLossRefurbInteriorType;
        this.afOption = str4;
        this.restorePrice = num4;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$tlvaluation(Refurb self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.code != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.code);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.category != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.category);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.purchasePrice != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, IntSerializer.INSTANCE, self.purchasePrice);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.purchaseDate != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.purchaseDate);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.dateSet != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, BooleanSerializer.INSTANCE, self.dateSet);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.mileage != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, IntSerializer.INSTANCE, self.mileage);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.fuel != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, lazyArr[6].getValue(), self.fuel);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.paintType != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, lazyArr[7].getValue(), self.paintType);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.numTires != null) {
            output.encodeNullableSerializableElement(serialDesc, 8, IntSerializer.INSTANCE, self.numTires);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || self.tireWear != null) {
            output.encodeNullableSerializableElement(serialDesc, 9, StringSerializer.INSTANCE, self.tireWear);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || self.interiorType != null) {
            output.encodeNullableSerializableElement(serialDesc, 10, lazyArr[10].getValue(), self.interiorType);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || self.afOption != null) {
            output.encodeNullableSerializableElement(serialDesc, 11, StringSerializer.INSTANCE, self.afOption);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 12) && self.restorePrice == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 12, IntSerializer.INSTANCE, self.restorePrice);
    }

    public /* synthetic */ Refurb(String str, String str2, Integer num, LocalDateTime localDateTime, Boolean bool, Integer num2, TotalLossRefurbEngineType totalLossRefurbEngineType, TotalLossRefurbPaintType totalLossRefurbPaintType, Integer num3, String str3, TotalLossRefurbInteriorType totalLossRefurbInteriorType, String str4, Integer num4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : localDateTime, (i & 16) != 0 ? null : bool, (i & 32) != 0 ? null : num2, (i & 64) != 0 ? null : totalLossRefurbEngineType, (i & 128) != 0 ? null : totalLossRefurbPaintType, (i & 256) != 0 ? null : num3, (i & 512) != 0 ? null : str3, (i & 1024) != 0 ? null : totalLossRefurbInteriorType, (i & 2048) != 0 ? null : str4, (i & 4096) != 0 ? null : num4);
    }

    public final String getCode() {
        return this.code;
    }

    public final String getCategory() {
        return this.category;
    }

    public final Integer getPurchasePrice() {
        return this.purchasePrice;
    }

    public final LocalDateTime getPurchaseDate() {
        return this.purchaseDate;
    }

    public final Boolean getDateSet() {
        return this.dateSet;
    }

    public final Integer getMileage() {
        return this.mileage;
    }

    public final TotalLossRefurbEngineType getFuel() {
        return this.fuel;
    }

    public final TotalLossRefurbPaintType getPaintType() {
        return this.paintType;
    }

    public final Integer getNumTires() {
        return this.numTires;
    }

    public final String getTireWear() {
        return this.tireWear;
    }

    public final TotalLossRefurbInteriorType getInteriorType() {
        return this.interiorType;
    }

    public final String getAfOption() {
        return this.afOption;
    }

    public final Integer getRestorePrice() {
        return this.restorePrice;
    }
}
