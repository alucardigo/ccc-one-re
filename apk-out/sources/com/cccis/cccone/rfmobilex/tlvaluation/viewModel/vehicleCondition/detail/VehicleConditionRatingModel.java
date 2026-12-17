package com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.detail;

import com.google.firebase.perf.util.Constants;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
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

/* JADX INFO: compiled from: VehicleConditionDetailModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 -2\u00020\u0001:\u0002,-B?\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rBO\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\f\u0010\u0012J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003JC\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0001J\u0014\u0010 \u001a\u00020\u00072\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\"\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010#\u001a\u00020\u0005HÖ\u0081\u0004J%\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00002\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0001¢\u0006\u0002\b+R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0017R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0017R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006."}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/detail/VehicleConditionRatingModel;", "", "rating", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/detail/VehicleConditionRating;", "name", "", "isSelected", "", Constants.ENABLE_DISABLE, "ratingDescriptions", "", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/detail/VehicleConditionRatingDescriptionModel;", "<init>", "(Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/detail/VehicleConditionRating;Ljava/lang/String;ZZLjava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/detail/VehicleConditionRating;Ljava/lang/String;ZZLjava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getRating", "()Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/detail/VehicleConditionRating;", "getName", "()Ljava/lang/String;", "()Z", "getRatingDescriptions", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$tlvaluation", "$serializer", "Companion", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class VehicleConditionRatingModel {
    private final boolean isEnabled;
    private final boolean isSelected;
    private final String name;
    private final VehicleConditionRating rating;
    private final List<VehicleConditionRatingDescriptionModel> ratingDescriptions;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.detail.VehicleConditionRatingModel$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return VehicleConditionRatingModel._childSerializers$_anonymous_();
        }
    }), null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.detail.VehicleConditionRatingModel$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return VehicleConditionRatingModel._childSerializers$_anonymous_$0();
        }
    })};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return VehicleConditionRating.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ArrayListSerializer(VehicleConditionRatingDescriptionModel$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VehicleConditionRatingModel copy$default(VehicleConditionRatingModel vehicleConditionRatingModel, VehicleConditionRating vehicleConditionRating, String str, boolean z, boolean z2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            vehicleConditionRating = vehicleConditionRatingModel.rating;
        }
        if ((i & 2) != 0) {
            str = vehicleConditionRatingModel.name;
        }
        if ((i & 4) != 0) {
            z = vehicleConditionRatingModel.isSelected;
        }
        if ((i & 8) != 0) {
            z2 = vehicleConditionRatingModel.isEnabled;
        }
        if ((i & 16) != 0) {
            list = vehicleConditionRatingModel.ratingDescriptions;
        }
        List list2 = list;
        boolean z3 = z;
        return vehicleConditionRatingModel.copy(vehicleConditionRating, str, z3, z2, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final VehicleConditionRating getRating() {
        return this.rating;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    public final List<VehicleConditionRatingDescriptionModel> component5() {
        return this.ratingDescriptions;
    }

    public final VehicleConditionRatingModel copy(VehicleConditionRating rating, String name, boolean isSelected, boolean isEnabled, List<VehicleConditionRatingDescriptionModel> ratingDescriptions) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(ratingDescriptions, "ratingDescriptions");
        return new VehicleConditionRatingModel(rating, name, isSelected, isEnabled, ratingDescriptions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VehicleConditionRatingModel)) {
            return false;
        }
        VehicleConditionRatingModel vehicleConditionRatingModel = (VehicleConditionRatingModel) other;
        return this.rating == vehicleConditionRatingModel.rating && Intrinsics.areEqual(this.name, vehicleConditionRatingModel.name) && this.isSelected == vehicleConditionRatingModel.isSelected && this.isEnabled == vehicleConditionRatingModel.isEnabled && Intrinsics.areEqual(this.ratingDescriptions, vehicleConditionRatingModel.ratingDescriptions);
    }

    public int hashCode() {
        VehicleConditionRating vehicleConditionRating = this.rating;
        return ((((((((vehicleConditionRating == null ? 0 : vehicleConditionRating.hashCode()) * 31) + this.name.hashCode()) * 31) + Boolean.hashCode(this.isSelected)) * 31) + Boolean.hashCode(this.isEnabled)) * 31) + this.ratingDescriptions.hashCode();
    }

    public String toString() {
        return "VehicleConditionRatingModel(rating=" + this.rating + ", name=" + this.name + ", isSelected=" + this.isSelected + ", isEnabled=" + this.isEnabled + ", ratingDescriptions=" + this.ratingDescriptions + ")";
    }

    /* JADX INFO: compiled from: VehicleConditionDetailModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/detail/VehicleConditionRatingModel$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/detail/VehicleConditionRatingModel;", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<VehicleConditionRatingModel> serializer() {
            return VehicleConditionRatingModel$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ VehicleConditionRatingModel(int i, VehicleConditionRating vehicleConditionRating, String str, boolean z, boolean z2, List list, SerializationConstructorMarker serializationConstructorMarker) {
        if (2 != (i & 2)) {
            PluginExceptionsKt.throwMissingFieldException(i, 2, VehicleConditionRatingModel$$serializer.INSTANCE.getDescriptor());
        }
        this.rating = (i & 1) == 0 ? null : vehicleConditionRating;
        this.name = str;
        if ((i & 4) == 0) {
            this.isSelected = false;
        } else {
            this.isSelected = z;
        }
        if ((i & 8) == 0) {
            this.isEnabled = true;
        } else {
            this.isEnabled = z2;
        }
        if ((i & 16) == 0) {
            this.ratingDescriptions = CollectionsKt.emptyList();
        } else {
            this.ratingDescriptions = list;
        }
    }

    public VehicleConditionRatingModel(VehicleConditionRating vehicleConditionRating, String name, boolean z, boolean z2, List<VehicleConditionRatingDescriptionModel> ratingDescriptions) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(ratingDescriptions, "ratingDescriptions");
        this.rating = vehicleConditionRating;
        this.name = name;
        this.isSelected = z;
        this.isEnabled = z2;
        this.ratingDescriptions = ratingDescriptions;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$tlvaluation(VehicleConditionRatingModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.rating != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.rating);
        }
        output.encodeStringElement(serialDesc, 1, self.name);
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.isSelected) {
            output.encodeBooleanElement(serialDesc, 2, self.isSelected);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || !self.isEnabled) {
            output.encodeBooleanElement(serialDesc, 3, self.isEnabled);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 4) && Intrinsics.areEqual(self.ratingDescriptions, CollectionsKt.emptyList())) {
            return;
        }
        output.encodeSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.ratingDescriptions);
    }

    public final VehicleConditionRating getRating() {
        return this.rating;
    }

    public final String getName() {
        return this.name;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final boolean isEnabled() {
        return this.isEnabled;
    }

    public /* synthetic */ VehicleConditionRatingModel(VehicleConditionRating vehicleConditionRating, String str, boolean z, boolean z2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : vehicleConditionRating, str, (i & 4) != 0 ? false : z, (i & 8) != 0 ? true : z2, (i & 16) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final List<VehicleConditionRatingDescriptionModel> getRatingDescriptions() {
        return this.ratingDescriptions;
    }
}
