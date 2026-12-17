package com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments;

import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TLValuationRefurbishmentCategory;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TLValuationRefurbishmentCategoryKt;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossRefurbEngineType;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossRefurbInteriorType;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossRefurbPaintType;
import com.cccis.cccone.xrfmobile.core.serialization.ISODateTimeWithOffsetSerializer;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.ktor.http.LinkHeader;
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
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.ShortSerializer;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: TLValuationRefurbishmentsModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b3\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 Y2\u00020\u0001:\u0002XYB\u009b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0005¢\u0006\u0004\b\u0018\u0010\u0019B£\u0001\b\u0010\u0012\u0006\u0010\u001a\u001a\u00020\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0017\u001a\u00020\u0005\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u0018\u0010\u001eJ\u0015\u0010:\u001a\u00020\u00002\u0006\u0010;\u001a\u00020\u0000H\u0000¢\u0006\u0002\b<J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0005HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0010\u0010C\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010+J\u000b\u0010D\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u0010\u0010E\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u00102J\u0010\u0010F\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0002\u00105J\u0010\u0010G\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010+J\u000b\u0010H\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010I\u001a\u00020\u0005HÆ\u0003J¤\u0001\u0010J\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010KJ\u0014\u0010L\u001a\u00020\u00052\b\u0010M\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010N\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010O\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010P\u001a\u00020Q2\u0006\u0010R\u001a\u00020\u00002\u0006\u0010S\u001a\u00020T2\u0006\u0010U\u001a\u00020VH\u0001¢\u0006\u0002\bWR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010!R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u0010,\u001a\u0004\b*\u0010+R\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u00103\u001a\u0004\b1\u00102R\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\n\n\u0002\u00106\u001a\u0004\b4\u00105R\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u0010,\u001a\u0004\b7\u0010+R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u0010 R\u0011\u0010\u0017\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010!R\u0011\u0010\u001b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b9\u0010 ¨\u0006Z"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/refurbishments/TLValuationRefurbishmentModel;", "", "id", "", "isNew", "", "category", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TLValuationRefurbishmentCategory;", "engineType", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossRefurbEngineType;", "interiorType", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossRefurbInteriorType;", "paintType", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossRefurbPaintType;", FirebaseAnalytics.Param.PRICE, "", "date", "Lkotlinx/datetime/LocalDateTime;", "dateSet", "numberOfTires", "", "mileage", "description", "isStub", "<init>", "(Ljava/lang/String;ZLcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TLValuationRefurbishmentCategory;Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossRefurbEngineType;Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossRefurbInteriorType;Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossRefurbPaintType;Ljava/lang/Integer;Lkotlinx/datetime/LocalDateTime;Ljava/lang/Boolean;Ljava/lang/Short;Ljava/lang/Integer;Ljava/lang/String;Z)V", "seen0", LinkHeader.Parameters.Title, "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;ZLcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TLValuationRefurbishmentCategory;Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossRefurbEngineType;Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossRefurbInteriorType;Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossRefurbPaintType;Ljava/lang/Integer;Lkotlinx/datetime/LocalDateTime;Ljava/lang/Boolean;Ljava/lang/Short;Ljava/lang/Integer;Ljava/lang/String;ZLjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "()Z", "getCategory", "()Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TLValuationRefurbishmentCategory;", "getEngineType", "()Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossRefurbEngineType;", "getInteriorType", "()Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossRefurbInteriorType;", "getPaintType", "()Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossRefurbPaintType;", "getPrice", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDate$annotations", "()V", "getDate", "()Lkotlinx/datetime/LocalDateTime;", "getDateSet", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getNumberOfTires", "()Ljava/lang/Short;", "Ljava/lang/Short;", "getMileage", "getDescription", "getTitle", "merge", "updated", "merge$tlvaluation", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(Ljava/lang/String;ZLcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TLValuationRefurbishmentCategory;Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossRefurbEngineType;Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossRefurbInteriorType;Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossRefurbPaintType;Ljava/lang/Integer;Lkotlinx/datetime/LocalDateTime;Ljava/lang/Boolean;Ljava/lang/Short;Ljava/lang/Integer;Ljava/lang/String;Z)Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/refurbishments/TLValuationRefurbishmentModel;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$tlvaluation", "$serializer", "Companion", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class TLValuationRefurbishmentModel {
    private final TLValuationRefurbishmentCategory category;
    private final LocalDateTime date;
    private final Boolean dateSet;
    private final String description;
    private final TotalLossRefurbEngineType engineType;
    private final String id;
    private final TotalLossRefurbInteriorType interiorType;
    private final boolean isNew;
    private final boolean isStub;
    private final Integer mileage;
    private final Short numberOfTires;
    private final TotalLossRefurbPaintType paintType;
    private final Integer price;
    private final String title;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.TLValuationRefurbishmentModel$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TLValuationRefurbishmentModel._childSerializers$_anonymous_();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.TLValuationRefurbishmentModel$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TLValuationRefurbishmentModel._childSerializers$_anonymous_$0();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.TLValuationRefurbishmentModel$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TLValuationRefurbishmentModel._childSerializers$_anonymous_$1();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.TLValuationRefurbishmentModel$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TLValuationRefurbishmentModel._childSerializers$_anonymous_$2();
        }
    }), null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.TLValuationRefurbishmentModel$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TLValuationRefurbishmentModel._childSerializers$_anonymous_$3();
        }
    }), null, null, null, null, null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return TLValuationRefurbishmentCategory.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return EnumsKt.createAnnotatedEnumSerializer("com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossRefurbEngineType", TotalLossRefurbEngineType.values(), new String[]{"FUELNONE", "GAS", "DIESEL"}, new Annotation[][]{null, null, null}, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return EnumsKt.createAnnotatedEnumSerializer("com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossRefurbInteriorType", TotalLossRefurbInteriorType.values(), new String[]{"NONE", "LEATHER", "CLOTH", "VINYL"}, new Annotation[][]{null, null, null, null}, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
        return EnumsKt.createAnnotatedEnumSerializer("com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossRefurbPaintType", TotalLossRefurbPaintType.values(), new String[]{"NONE", "BASIC", "STANDARD", "CUSTOM"}, new Annotation[][]{null, null, null, null}, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$3() {
        return new ISODateTimeWithOffsetSerializer();
    }

    public static /* synthetic */ TLValuationRefurbishmentModel copy$default(TLValuationRefurbishmentModel tLValuationRefurbishmentModel, String str, boolean z, TLValuationRefurbishmentCategory tLValuationRefurbishmentCategory, TotalLossRefurbEngineType totalLossRefurbEngineType, TotalLossRefurbInteriorType totalLossRefurbInteriorType, TotalLossRefurbPaintType totalLossRefurbPaintType, Integer num, LocalDateTime localDateTime, Boolean bool, Short sh, Integer num2, String str2, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = tLValuationRefurbishmentModel.id;
        }
        return tLValuationRefurbishmentModel.copy(str, (i & 2) != 0 ? tLValuationRefurbishmentModel.isNew : z, (i & 4) != 0 ? tLValuationRefurbishmentModel.category : tLValuationRefurbishmentCategory, (i & 8) != 0 ? tLValuationRefurbishmentModel.engineType : totalLossRefurbEngineType, (i & 16) != 0 ? tLValuationRefurbishmentModel.interiorType : totalLossRefurbInteriorType, (i & 32) != 0 ? tLValuationRefurbishmentModel.paintType : totalLossRefurbPaintType, (i & 64) != 0 ? tLValuationRefurbishmentModel.price : num, (i & 128) != 0 ? tLValuationRefurbishmentModel.date : localDateTime, (i & 256) != 0 ? tLValuationRefurbishmentModel.dateSet : bool, (i & 512) != 0 ? tLValuationRefurbishmentModel.numberOfTires : sh, (i & 1024) != 0 ? tLValuationRefurbishmentModel.mileage : num2, (i & 2048) != 0 ? tLValuationRefurbishmentModel.description : str2, (i & 4096) != 0 ? tLValuationRefurbishmentModel.isStub : z2);
    }

    @Serializable(with = ISODateTimeWithOffsetSerializer.class)
    public static /* synthetic */ void getDate$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Short getNumberOfTires() {
        return this.numberOfTires;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Integer getMileage() {
        return this.mileage;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getIsStub() {
        return this.isStub;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsNew() {
        return this.isNew;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TLValuationRefurbishmentCategory getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TotalLossRefurbEngineType getEngineType() {
        return this.engineType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final TotalLossRefurbInteriorType getInteriorType() {
        return this.interiorType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final TotalLossRefurbPaintType getPaintType() {
        return this.paintType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getPrice() {
        return this.price;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final LocalDateTime getDate() {
        return this.date;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Boolean getDateSet() {
        return this.dateSet;
    }

    public final TLValuationRefurbishmentModel copy(String id, boolean isNew, TLValuationRefurbishmentCategory category, TotalLossRefurbEngineType engineType, TotalLossRefurbInteriorType interiorType, TotalLossRefurbPaintType paintType, Integer price, LocalDateTime date, Boolean dateSet, Short numberOfTires, Integer mileage, String description, boolean isStub) {
        Intrinsics.checkNotNullParameter(id, "id");
        return new TLValuationRefurbishmentModel(id, isNew, category, engineType, interiorType, paintType, price, date, dateSet, numberOfTires, mileage, description, isStub);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TLValuationRefurbishmentModel)) {
            return false;
        }
        TLValuationRefurbishmentModel tLValuationRefurbishmentModel = (TLValuationRefurbishmentModel) other;
        return Intrinsics.areEqual(this.id, tLValuationRefurbishmentModel.id) && this.isNew == tLValuationRefurbishmentModel.isNew && this.category == tLValuationRefurbishmentModel.category && this.engineType == tLValuationRefurbishmentModel.engineType && this.interiorType == tLValuationRefurbishmentModel.interiorType && this.paintType == tLValuationRefurbishmentModel.paintType && Intrinsics.areEqual(this.price, tLValuationRefurbishmentModel.price) && Intrinsics.areEqual(this.date, tLValuationRefurbishmentModel.date) && Intrinsics.areEqual(this.dateSet, tLValuationRefurbishmentModel.dateSet) && Intrinsics.areEqual(this.numberOfTires, tLValuationRefurbishmentModel.numberOfTires) && Intrinsics.areEqual(this.mileage, tLValuationRefurbishmentModel.mileage) && Intrinsics.areEqual(this.description, tLValuationRefurbishmentModel.description) && this.isStub == tLValuationRefurbishmentModel.isStub;
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + Boolean.hashCode(this.isNew)) * 31;
        TLValuationRefurbishmentCategory tLValuationRefurbishmentCategory = this.category;
        int iHashCode2 = (iHashCode + (tLValuationRefurbishmentCategory == null ? 0 : tLValuationRefurbishmentCategory.hashCode())) * 31;
        TotalLossRefurbEngineType totalLossRefurbEngineType = this.engineType;
        int iHashCode3 = (iHashCode2 + (totalLossRefurbEngineType == null ? 0 : totalLossRefurbEngineType.hashCode())) * 31;
        TotalLossRefurbInteriorType totalLossRefurbInteriorType = this.interiorType;
        int iHashCode4 = (iHashCode3 + (totalLossRefurbInteriorType == null ? 0 : totalLossRefurbInteriorType.hashCode())) * 31;
        TotalLossRefurbPaintType totalLossRefurbPaintType = this.paintType;
        int iHashCode5 = (iHashCode4 + (totalLossRefurbPaintType == null ? 0 : totalLossRefurbPaintType.hashCode())) * 31;
        Integer num = this.price;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        LocalDateTime localDateTime = this.date;
        int iHashCode7 = (iHashCode6 + (localDateTime == null ? 0 : localDateTime.hashCode())) * 31;
        Boolean bool = this.dateSet;
        int iHashCode8 = (iHashCode7 + (bool == null ? 0 : bool.hashCode())) * 31;
        Short sh = this.numberOfTires;
        int iHashCode9 = (iHashCode8 + (sh == null ? 0 : sh.hashCode())) * 31;
        Integer num2 = this.mileage;
        int iHashCode10 = (iHashCode9 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.description;
        return ((iHashCode10 + (str != null ? str.hashCode() : 0)) * 31) + Boolean.hashCode(this.isStub);
    }

    public String toString() {
        return "TLValuationRefurbishmentModel(id=" + this.id + ", isNew=" + this.isNew + ", category=" + this.category + ", engineType=" + this.engineType + ", interiorType=" + this.interiorType + ", paintType=" + this.paintType + ", price=" + this.price + ", date=" + this.date + ", dateSet=" + this.dateSet + ", numberOfTires=" + this.numberOfTires + ", mileage=" + this.mileage + ", description=" + this.description + ", isStub=" + this.isStub + ")";
    }

    /* JADX INFO: compiled from: TLValuationRefurbishmentsModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/refurbishments/TLValuationRefurbishmentModel$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/refurbishments/TLValuationRefurbishmentModel;", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<TLValuationRefurbishmentModel> serializer() {
            return TLValuationRefurbishmentModel$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ TLValuationRefurbishmentModel(int i, String str, boolean z, TLValuationRefurbishmentCategory tLValuationRefurbishmentCategory, TotalLossRefurbEngineType totalLossRefurbEngineType, TotalLossRefurbInteriorType totalLossRefurbInteriorType, TotalLossRefurbPaintType totalLossRefurbPaintType, Integer num, LocalDateTime localDateTime, Boolean bool, Short sh, Integer num2, String str2, boolean z2, String str3, SerializationConstructorMarker serializationConstructorMarker) {
        String description;
        if (1 != (i & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1, TLValuationRefurbishmentModel$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        this.isNew = (i & 2) == 0 ? false : z;
        if ((i & 4) == 0) {
            this.category = null;
        } else {
            this.category = tLValuationRefurbishmentCategory;
        }
        if ((i & 8) == 0) {
            this.engineType = null;
        } else {
            this.engineType = totalLossRefurbEngineType;
        }
        if ((i & 16) == 0) {
            this.interiorType = null;
        } else {
            this.interiorType = totalLossRefurbInteriorType;
        }
        if ((i & 32) == 0) {
            this.paintType = null;
        } else {
            this.paintType = totalLossRefurbPaintType;
        }
        if ((i & 64) == 0) {
            this.price = null;
        } else {
            this.price = num;
        }
        if ((i & 128) == 0) {
            this.date = null;
        } else {
            this.date = localDateTime;
        }
        if ((i & 256) == 0) {
            this.dateSet = null;
        } else {
            this.dateSet = bool;
        }
        if ((i & 512) == 0) {
            this.numberOfTires = null;
        } else {
            this.numberOfTires = sh;
        }
        if ((i & 1024) == 0) {
            this.mileage = null;
        } else {
            this.mileage = num2;
        }
        if ((i & 2048) == 0) {
            this.description = null;
        } else {
            this.description = str2;
        }
        if ((i & 4096) == 0) {
            this.isStub = true;
        } else {
            this.isStub = z2;
        }
        if ((i & 8192) != 0) {
            this.title = str3;
            return;
        }
        TLValuationRefurbishmentCategory tLValuationRefurbishmentCategory2 = this.category;
        if (tLValuationRefurbishmentCategory2 != null && (description = tLValuationRefurbishmentCategory2.getDescription()) != null) {
            str = description;
        } else if (this.isNew) {
            str = "";
        }
        this.title = str;
    }

    public TLValuationRefurbishmentModel(String id, boolean z, TLValuationRefurbishmentCategory tLValuationRefurbishmentCategory, TotalLossRefurbEngineType totalLossRefurbEngineType, TotalLossRefurbInteriorType totalLossRefurbInteriorType, TotalLossRefurbPaintType totalLossRefurbPaintType, Integer num, LocalDateTime localDateTime, Boolean bool, Short sh, Integer num2, String str, boolean z2) {
        String description;
        Intrinsics.checkNotNullParameter(id, "id");
        this.id = id;
        this.isNew = z;
        this.category = tLValuationRefurbishmentCategory;
        this.engineType = totalLossRefurbEngineType;
        this.interiorType = totalLossRefurbInteriorType;
        this.paintType = totalLossRefurbPaintType;
        this.price = num;
        this.date = localDateTime;
        this.dateSet = bool;
        this.numberOfTires = sh;
        this.mileage = num2;
        this.description = str;
        this.isStub = z2;
        if (tLValuationRefurbishmentCategory != null && (description = tLValuationRefurbishmentCategory.getDescription()) != null) {
            id = description;
        } else if (z) {
            id = "";
        }
        this.title = id;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$tlvaluation(TLValuationRefurbishmentModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        String description;
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.id);
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.isNew) {
            output.encodeBooleanElement(serialDesc, 1, self.isNew);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.category != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.category);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.engineType != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.engineType);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.interiorType != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.interiorType);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.paintType != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, lazyArr[5].getValue(), self.paintType);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.price != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, IntSerializer.INSTANCE, self.price);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.date != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, lazyArr[7].getValue(), self.date);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.dateSet != null) {
            output.encodeNullableSerializableElement(serialDesc, 8, BooleanSerializer.INSTANCE, self.dateSet);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || self.numberOfTires != null) {
            output.encodeNullableSerializableElement(serialDesc, 9, ShortSerializer.INSTANCE, self.numberOfTires);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || self.mileage != null) {
            output.encodeNullableSerializableElement(serialDesc, 10, IntSerializer.INSTANCE, self.mileage);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || self.description != null) {
            output.encodeNullableSerializableElement(serialDesc, 11, StringSerializer.INSTANCE, self.description);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 12) || !self.isStub) {
            output.encodeBooleanElement(serialDesc, 12, self.isStub);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 13)) {
            String str = self.title;
            TLValuationRefurbishmentCategory tLValuationRefurbishmentCategory = self.category;
            if (tLValuationRefurbishmentCategory == null || (description = tLValuationRefurbishmentCategory.getDescription()) == null) {
                description = self.isNew ? "" : self.id;
            }
            if (Intrinsics.areEqual(str, description)) {
                return;
            }
        }
        output.encodeStringElement(serialDesc, 13, self.title);
    }

    public /* synthetic */ TLValuationRefurbishmentModel(String str, boolean z, TLValuationRefurbishmentCategory tLValuationRefurbishmentCategory, TotalLossRefurbEngineType totalLossRefurbEngineType, TotalLossRefurbInteriorType totalLossRefurbInteriorType, TotalLossRefurbPaintType totalLossRefurbPaintType, Integer num, LocalDateTime localDateTime, Boolean bool, Short sh, Integer num2, String str2, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? false : z, (i & 4) != 0 ? null : tLValuationRefurbishmentCategory, (i & 8) != 0 ? null : totalLossRefurbEngineType, (i & 16) != 0 ? null : totalLossRefurbInteriorType, (i & 32) != 0 ? null : totalLossRefurbPaintType, (i & 64) != 0 ? null : num, (i & 128) != 0 ? null : localDateTime, (i & 256) != 0 ? null : bool, (i & 512) != 0 ? null : sh, (i & 1024) != 0 ? null : num2, (i & 2048) == 0 ? str2 : null, (i & 4096) != 0 ? true : z2);
    }

    public final String getId() {
        return this.id;
    }

    public final boolean isNew() {
        return this.isNew;
    }

    public final TLValuationRefurbishmentCategory getCategory() {
        return this.category;
    }

    public final TotalLossRefurbEngineType getEngineType() {
        return this.engineType;
    }

    public final TotalLossRefurbInteriorType getInteriorType() {
        return this.interiorType;
    }

    public final TotalLossRefurbPaintType getPaintType() {
        return this.paintType;
    }

    public final Integer getPrice() {
        return this.price;
    }

    public final LocalDateTime getDate() {
        return this.date;
    }

    public final Boolean getDateSet() {
        return this.dateSet;
    }

    public final Short getNumberOfTires() {
        return this.numberOfTires;
    }

    public final Integer getMileage() {
        return this.mileage;
    }

    public final String getDescription() {
        return this.description;
    }

    public final boolean isStub() {
        return this.isStub;
    }

    public final String getTitle() {
        return this.title;
    }

    public final TLValuationRefurbishmentModel merge$tlvaluation(TLValuationRefurbishmentModel updated) {
        TotalLossRefurbEngineType totalLossRefurbEngineType;
        TotalLossRefurbInteriorType totalLossRefurbInteriorType;
        TotalLossRefurbPaintType totalLossRefurbPaintType;
        Intrinsics.checkNotNullParameter(updated, "updated");
        Boolean boolValueOf = null;
        if (updated.category == TLValuationRefurbishmentCategory.RebuiltEngine) {
            TotalLossRefurbEngineType totalLossRefurbEngineType2 = updated.engineType;
            if (totalLossRefurbEngineType2 == null && (totalLossRefurbEngineType2 = this.engineType) == null) {
                totalLossRefurbEngineType2 = TotalLossRefurbEngineType.FuelNone;
            }
            totalLossRefurbEngineType = totalLossRefurbEngineType2;
        } else {
            totalLossRefurbEngineType = null;
        }
        if (updated.category == TLValuationRefurbishmentCategory.ReconditionedInterior) {
            TotalLossRefurbInteriorType totalLossRefurbInteriorType2 = updated.interiorType;
            if (totalLossRefurbInteriorType2 == null && (totalLossRefurbInteriorType2 = this.interiorType) == null) {
                totalLossRefurbInteriorType2 = TotalLossRefurbInteriorType.None;
            }
            totalLossRefurbInteriorType = totalLossRefurbInteriorType2;
        } else {
            totalLossRefurbInteriorType = null;
        }
        if (updated.category == TLValuationRefurbishmentCategory.NewPaint) {
            TotalLossRefurbPaintType totalLossRefurbPaintType2 = updated.paintType;
            if (totalLossRefurbPaintType2 == null && (totalLossRefurbPaintType2 = this.paintType) == null) {
                totalLossRefurbPaintType2 = TotalLossRefurbPaintType.None;
            }
            totalLossRefurbPaintType = totalLossRefurbPaintType2;
        } else {
            totalLossRefurbPaintType = null;
        }
        if (updated.category != null && TLValuationRefurbishmentCategoryKt.getPurchaseDateRefurbishmentOptions().contains(updated.category)) {
            boolValueOf = Boolean.valueOf(updated.date != null);
        }
        Boolean bool = boolValueOf;
        Integer num = updated.price;
        if (num == null) {
            num = this.price;
        }
        Integer num2 = num;
        LocalDateTime localDateTime = updated.date;
        if (localDateTime == null) {
            localDateTime = this.date;
        }
        LocalDateTime localDateTime2 = localDateTime;
        Short sh = updated.numberOfTires;
        if (sh == null) {
            sh = this.numberOfTires;
        }
        Short sh2 = sh;
        Integer num3 = updated.mileage;
        if (num3 == null) {
            num3 = this.mileage;
        }
        Integer num4 = num3;
        String str = updated.description;
        if (str == null) {
            str = this.description;
        }
        return copy$default(this, null, false, null, totalLossRefurbEngineType, totalLossRefurbInteriorType, totalLossRefurbPaintType, num2, localDateTime2, bool, sh2, num4, str, updated.isStub, 7, null);
    }
}
