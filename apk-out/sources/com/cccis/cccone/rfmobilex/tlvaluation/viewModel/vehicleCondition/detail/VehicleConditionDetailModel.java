package com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.detail;

import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldProperty;
import java.util.List;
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
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;

/* JADX INFO: compiled from: VehicleConditionDetailModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 G2\u00020\u0001:\u0002GHB\u0085\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0000\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u000b¢\u0006\u0004\b\u0014\u0010\u0015B\u0097\u0001\b\u0010\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0000\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u000b\u0012\u0006\u0010\u0013\u001a\u00020\u000b\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u0014\u0010\u001aJ\u0006\u0010-\u001a\u00020\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0000HÆ\u0003J\t\u00104\u001a\u00020\u000bHÆ\u0003J\t\u00105\u001a\u00020\u000bHÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000f\u00107\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010HÆ\u0003J\t\u00108\u001a\u00020\u000bHÆ\u0003J\t\u00109\u001a\u00020\u000bHÆ\u0003J\u0093\u0001\u0010:\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u000b2\b\b\u0002\u0010\u0013\u001a\u00020\u000bHÆ\u0001J\u0014\u0010;\u001a\u00020\u000b2\b\u0010<\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010=\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010>\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020\u00002\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020EH\u0001¢\u0006\u0002\bFR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001cR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0000¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b&\u0010%R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u0012\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b+\u0010%R\u0011\u0010\u0013\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b,\u0010%¨\u0006I"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/detail/VehicleConditionDetailModel;", "", "name", "", "detailName", "conditionCode", "componentDescription", "notes", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;", "currentVehicleCondition", "canViewNextCondition", "", "canViewPrevCondition", "rating", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/detail/VehicleConditionRating;", "ratings", "", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/detail/VehicleConditionRatingModel;", "displayRatingDescriptions", "displayWarningIndicator", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/detail/VehicleConditionDetailModel;ZZLcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/detail/VehicleConditionRating;Ljava/util/List;ZZ)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/detail/VehicleConditionDetailModel;ZZLcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/detail/VehicleConditionRating;Ljava/util/List;ZZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getName", "()Ljava/lang/String;", "getDetailName", "getConditionCode", "getComponentDescription", "getNotes", "()Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;", "getCurrentVehicleCondition", "()Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/detail/VehicleConditionDetailModel;", "getCanViewNextCondition", "()Z", "getCanViewPrevCondition", "getRating", "()Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/detail/VehicleConditionRating;", "getRatings", "()Ljava/util/List;", "getDisplayRatingDescriptions", "getDisplayWarningIndicator", "toJson", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$tlvaluation", "Companion", "$serializer", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class VehicleConditionDetailModel {
    private final boolean canViewNextCondition;
    private final boolean canViewPrevCondition;
    private final String componentDescription;
    private final String conditionCode;
    private final VehicleConditionDetailModel currentVehicleCondition;
    private final String detailName;
    private final boolean displayRatingDescriptions;
    private final boolean displayWarningIndicator;
    private final String name;
    private final FormFieldProperty<String> notes;
    private final VehicleConditionRating rating;
    private final List<VehicleConditionRatingModel> ratings;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.detail.VehicleConditionDetailModel$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return VehicleConditionDetailModel._childSerializers$_anonymous_();
        }
    }), null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.detail.VehicleConditionDetailModel$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return VehicleConditionDetailModel._childSerializers$_anonymous_$0();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.detail.VehicleConditionDetailModel$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return VehicleConditionDetailModel._childSerializers$_anonymous_$1();
        }
    }), null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return FormFieldProperty.INSTANCE.serializer(StringSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return VehicleConditionRating.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return new ArrayListSerializer(VehicleConditionRatingModel$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VehicleConditionDetailModel copy$default(VehicleConditionDetailModel vehicleConditionDetailModel, String str, String str2, String str3, String str4, FormFieldProperty formFieldProperty, VehicleConditionDetailModel vehicleConditionDetailModel2, boolean z, boolean z2, VehicleConditionRating vehicleConditionRating, List list, boolean z3, boolean z4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = vehicleConditionDetailModel.name;
        }
        if ((i & 2) != 0) {
            str2 = vehicleConditionDetailModel.detailName;
        }
        if ((i & 4) != 0) {
            str3 = vehicleConditionDetailModel.conditionCode;
        }
        if ((i & 8) != 0) {
            str4 = vehicleConditionDetailModel.componentDescription;
        }
        if ((i & 16) != 0) {
            formFieldProperty = vehicleConditionDetailModel.notes;
        }
        if ((i & 32) != 0) {
            vehicleConditionDetailModel2 = vehicleConditionDetailModel.currentVehicleCondition;
        }
        if ((i & 64) != 0) {
            z = vehicleConditionDetailModel.canViewNextCondition;
        }
        if ((i & 128) != 0) {
            z2 = vehicleConditionDetailModel.canViewPrevCondition;
        }
        if ((i & 256) != 0) {
            vehicleConditionRating = vehicleConditionDetailModel.rating;
        }
        if ((i & 512) != 0) {
            list = vehicleConditionDetailModel.ratings;
        }
        if ((i & 1024) != 0) {
            z3 = vehicleConditionDetailModel.displayRatingDescriptions;
        }
        if ((i & 2048) != 0) {
            z4 = vehicleConditionDetailModel.displayWarningIndicator;
        }
        boolean z5 = z3;
        boolean z6 = z4;
        VehicleConditionRating vehicleConditionRating2 = vehicleConditionRating;
        List list2 = list;
        boolean z7 = z;
        boolean z8 = z2;
        FormFieldProperty formFieldProperty2 = formFieldProperty;
        VehicleConditionDetailModel vehicleConditionDetailModel3 = vehicleConditionDetailModel2;
        return vehicleConditionDetailModel.copy(str, str2, str3, str4, formFieldProperty2, vehicleConditionDetailModel3, z7, z8, vehicleConditionRating2, list2, z5, z6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final List<VehicleConditionRatingModel> component10() {
        return this.ratings;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getDisplayRatingDescriptions() {
        return this.displayRatingDescriptions;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getDisplayWarningIndicator() {
        return this.displayWarningIndicator;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDetailName() {
        return this.detailName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getConditionCode() {
        return this.conditionCode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getComponentDescription() {
        return this.componentDescription;
    }

    public final FormFieldProperty<String> component5() {
        return this.notes;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final VehicleConditionDetailModel getCurrentVehicleCondition() {
        return this.currentVehicleCondition;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getCanViewNextCondition() {
        return this.canViewNextCondition;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getCanViewPrevCondition() {
        return this.canViewPrevCondition;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final VehicleConditionRating getRating() {
        return this.rating;
    }

    public final VehicleConditionDetailModel copy(String name, String detailName, String conditionCode, String componentDescription, FormFieldProperty<String> notes, VehicleConditionDetailModel currentVehicleCondition, boolean canViewNextCondition, boolean canViewPrevCondition, VehicleConditionRating rating, List<VehicleConditionRatingModel> ratings, boolean displayRatingDescriptions, boolean displayWarningIndicator) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(detailName, "detailName");
        Intrinsics.checkNotNullParameter(conditionCode, "conditionCode");
        Intrinsics.checkNotNullParameter(notes, "notes");
        Intrinsics.checkNotNullParameter(ratings, "ratings");
        return new VehicleConditionDetailModel(name, detailName, conditionCode, componentDescription, notes, currentVehicleCondition, canViewNextCondition, canViewPrevCondition, rating, ratings, displayRatingDescriptions, displayWarningIndicator);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VehicleConditionDetailModel)) {
            return false;
        }
        VehicleConditionDetailModel vehicleConditionDetailModel = (VehicleConditionDetailModel) other;
        return Intrinsics.areEqual(this.name, vehicleConditionDetailModel.name) && Intrinsics.areEqual(this.detailName, vehicleConditionDetailModel.detailName) && Intrinsics.areEqual(this.conditionCode, vehicleConditionDetailModel.conditionCode) && Intrinsics.areEqual(this.componentDescription, vehicleConditionDetailModel.componentDescription) && Intrinsics.areEqual(this.notes, vehicleConditionDetailModel.notes) && Intrinsics.areEqual(this.currentVehicleCondition, vehicleConditionDetailModel.currentVehicleCondition) && this.canViewNextCondition == vehicleConditionDetailModel.canViewNextCondition && this.canViewPrevCondition == vehicleConditionDetailModel.canViewPrevCondition && this.rating == vehicleConditionDetailModel.rating && Intrinsics.areEqual(this.ratings, vehicleConditionDetailModel.ratings) && this.displayRatingDescriptions == vehicleConditionDetailModel.displayRatingDescriptions && this.displayWarningIndicator == vehicleConditionDetailModel.displayWarningIndicator;
    }

    public int hashCode() {
        int iHashCode = ((((this.name.hashCode() * 31) + this.detailName.hashCode()) * 31) + this.conditionCode.hashCode()) * 31;
        String str = this.componentDescription;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.notes.hashCode()) * 31;
        VehicleConditionDetailModel vehicleConditionDetailModel = this.currentVehicleCondition;
        int iHashCode3 = (((((iHashCode2 + (vehicleConditionDetailModel == null ? 0 : vehicleConditionDetailModel.hashCode())) * 31) + Boolean.hashCode(this.canViewNextCondition)) * 31) + Boolean.hashCode(this.canViewPrevCondition)) * 31;
        VehicleConditionRating vehicleConditionRating = this.rating;
        return ((((((iHashCode3 + (vehicleConditionRating != null ? vehicleConditionRating.hashCode() : 0)) * 31) + this.ratings.hashCode()) * 31) + Boolean.hashCode(this.displayRatingDescriptions)) * 31) + Boolean.hashCode(this.displayWarningIndicator);
    }

    public String toString() {
        return "VehicleConditionDetailModel(name=" + this.name + ", detailName=" + this.detailName + ", conditionCode=" + this.conditionCode + ", componentDescription=" + this.componentDescription + ", notes=" + this.notes + ", currentVehicleCondition=" + this.currentVehicleCondition + ", canViewNextCondition=" + this.canViewNextCondition + ", canViewPrevCondition=" + this.canViewPrevCondition + ", rating=" + this.rating + ", ratings=" + this.ratings + ", displayRatingDescriptions=" + this.displayRatingDescriptions + ", displayWarningIndicator=" + this.displayWarningIndicator + ")";
    }

    public /* synthetic */ VehicleConditionDetailModel(int i, String str, String str2, String str3, String str4, FormFieldProperty formFieldProperty, VehicleConditionDetailModel vehicleConditionDetailModel, boolean z, boolean z2, VehicleConditionRating vehicleConditionRating, List list, boolean z3, boolean z4, SerializationConstructorMarker serializationConstructorMarker) {
        if (791 != (i & 791)) {
            PluginExceptionsKt.throwMissingFieldException(i, 791, VehicleConditionDetailModel$$serializer.INSTANCE.getDescriptor());
        }
        this.name = str;
        this.detailName = str2;
        this.conditionCode = str3;
        if ((i & 8) == 0) {
            this.componentDescription = null;
        } else {
            this.componentDescription = str4;
        }
        this.notes = formFieldProperty;
        if ((i & 32) == 0) {
            this.currentVehicleCondition = null;
        } else {
            this.currentVehicleCondition = vehicleConditionDetailModel;
        }
        if ((i & 64) == 0) {
            this.canViewNextCondition = false;
        } else {
            this.canViewNextCondition = z;
        }
        if ((i & 128) == 0) {
            this.canViewPrevCondition = false;
        } else {
            this.canViewPrevCondition = z2;
        }
        this.rating = vehicleConditionRating;
        this.ratings = list;
        if ((i & 1024) == 0) {
            this.displayRatingDescriptions = true;
        } else {
            this.displayRatingDescriptions = z3;
        }
        if ((i & 2048) == 0) {
            this.displayWarningIndicator = false;
        } else {
            this.displayWarningIndicator = z4;
        }
    }

    public VehicleConditionDetailModel(String name, String detailName, String conditionCode, String str, FormFieldProperty<String> notes, VehicleConditionDetailModel vehicleConditionDetailModel, boolean z, boolean z2, VehicleConditionRating vehicleConditionRating, List<VehicleConditionRatingModel> ratings, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(detailName, "detailName");
        Intrinsics.checkNotNullParameter(conditionCode, "conditionCode");
        Intrinsics.checkNotNullParameter(notes, "notes");
        Intrinsics.checkNotNullParameter(ratings, "ratings");
        this.name = name;
        this.detailName = detailName;
        this.conditionCode = conditionCode;
        this.componentDescription = str;
        this.notes = notes;
        this.currentVehicleCondition = vehicleConditionDetailModel;
        this.canViewNextCondition = z;
        this.canViewPrevCondition = z2;
        this.rating = vehicleConditionRating;
        this.ratings = ratings;
        this.displayRatingDescriptions = z3;
        this.displayWarningIndicator = z4;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$tlvaluation(VehicleConditionDetailModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.name);
        output.encodeStringElement(serialDesc, 1, self.detailName);
        output.encodeStringElement(serialDesc, 2, self.conditionCode);
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.componentDescription != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.componentDescription);
        }
        output.encodeSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.notes);
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.currentVehicleCondition != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, VehicleConditionDetailModel$$serializer.INSTANCE, self.currentVehicleCondition);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.canViewNextCondition) {
            output.encodeBooleanElement(serialDesc, 6, self.canViewNextCondition);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.canViewPrevCondition) {
            output.encodeBooleanElement(serialDesc, 7, self.canViewPrevCondition);
        }
        output.encodeNullableSerializableElement(serialDesc, 8, lazyArr[8].getValue(), self.rating);
        output.encodeSerializableElement(serialDesc, 9, lazyArr[9].getValue(), self.ratings);
        if (output.shouldEncodeElementDefault(serialDesc, 10) || !self.displayRatingDescriptions) {
            output.encodeBooleanElement(serialDesc, 10, self.displayRatingDescriptions);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || self.displayWarningIndicator) {
            output.encodeBooleanElement(serialDesc, 11, self.displayWarningIndicator);
        }
    }

    public /* synthetic */ VehicleConditionDetailModel(String str, String str2, String str3, String str4, FormFieldProperty formFieldProperty, VehicleConditionDetailModel vehicleConditionDetailModel, boolean z, boolean z2, VehicleConditionRating vehicleConditionRating, List list, boolean z3, boolean z4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i & 8) != 0 ? null : str4, formFieldProperty, (i & 32) != 0 ? null : vehicleConditionDetailModel, (i & 64) != 0 ? false : z, (i & 128) != 0 ? false : z2, vehicleConditionRating, list, (i & 1024) != 0 ? true : z3, (i & 2048) != 0 ? false : z4);
    }

    public final String getName() {
        return this.name;
    }

    public final String getDetailName() {
        return this.detailName;
    }

    public final String getConditionCode() {
        return this.conditionCode;
    }

    public final String getComponentDescription() {
        return this.componentDescription;
    }

    public final FormFieldProperty<String> getNotes() {
        return this.notes;
    }

    public final VehicleConditionDetailModel getCurrentVehicleCondition() {
        return this.currentVehicleCondition;
    }

    public final boolean getCanViewNextCondition() {
        return this.canViewNextCondition;
    }

    public final boolean getCanViewPrevCondition() {
        return this.canViewPrevCondition;
    }

    public final VehicleConditionRating getRating() {
        return this.rating;
    }

    public final List<VehicleConditionRatingModel> getRatings() {
        return this.ratings;
    }

    public final boolean getDisplayRatingDescriptions() {
        return this.displayRatingDescriptions;
    }

    public final boolean getDisplayWarningIndicator() {
        return this.displayWarningIndicator;
    }

    public final String toJson() {
        Json.Companion companion = Json.INSTANCE;
        companion.getSerializersModule();
        return companion.encodeToString(INSTANCE.serializer(), this);
    }

    /* JADX INFO: compiled from: VehicleConditionDetailModel.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/detail/VehicleConditionDetailModel$Companion;", "", "<init>", "()V", "fromJson", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/detail/VehicleConditionDetailModel;", "json", "", "serializer", "Lkotlinx/serialization/KSerializer;", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<VehicleConditionDetailModel> serializer() {
            return VehicleConditionDetailModel$$serializer.INSTANCE;
        }

        public final VehicleConditionDetailModel fromJson(String json) {
            Intrinsics.checkNotNullParameter(json, "json");
            Json.Companion companion = Json.INSTANCE;
            companion.getSerializersModule();
            return (VehicleConditionDetailModel) companion.decodeFromString(VehicleConditionDetailModel.INSTANCE.serializer(), json);
        }
    }
}
