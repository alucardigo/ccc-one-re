package com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition;

import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.detail.VehicleConditionDetailModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.detail.VehicleConditionDetailModel$$serializer;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.detail.VehicleConditionRatingModel;
import io.ktor.http.LinkHeader;
import java.util.ArrayList;
import java.util.Iterator;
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
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: TLValuationConditionCategoryModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 42\u00020\u0001:\u000234BU\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eBc\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\r\u0010\u0013J\u0015\u0010\u001d\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0002\b\u001eJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010$\u001a\u00020\u000bHÆ\u0003J\t\u0010%\u001a\u00020\u000bHÆ\u0003J[\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000bHÆ\u0001J\u0014\u0010'\u001a\u00020\u000b2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010)\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010*\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u00002\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u000201H\u0001¢\u0006\u0002\b2R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u001cR\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u001c¨\u00065"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/TLValuationConditionCategoryModel;", "", LinkHeader.Parameters.Title, "", "valuationUserId", "zipWhereGaraged", "categories", "", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/detail/VehicleConditionDetailModel;", "selectedVehicleCondition", "isCompleted", "", "isReadOnly", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/detail/VehicleConditionDetailModel;ZZ)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/detail/VehicleConditionDetailModel;ZZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTitle", "()Ljava/lang/String;", "getValuationUserId", "getZipWhereGaraged", "getCategories", "()Ljava/util/List;", "getSelectedVehicleCondition", "()Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/detail/VehicleConditionDetailModel;", "()Z", "updateReadOnly", "updateReadOnly$tlvaluation", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$tlvaluation", "$serializer", "Companion", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class TLValuationConditionCategoryModel {
    private final List<VehicleConditionDetailModel> categories;
    private final boolean isCompleted;
    private final boolean isReadOnly;
    private final VehicleConditionDetailModel selectedVehicleCondition;
    private final String title;
    private final String valuationUserId;
    private final String zipWhereGaraged;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.TLValuationConditionCategoryModel$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TLValuationConditionCategoryModel._childSerializers$_anonymous_();
        }
    }), null, null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(VehicleConditionDetailModel$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TLValuationConditionCategoryModel copy$default(TLValuationConditionCategoryModel tLValuationConditionCategoryModel, String str, String str2, String str3, List list, VehicleConditionDetailModel vehicleConditionDetailModel, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = tLValuationConditionCategoryModel.title;
        }
        if ((i & 2) != 0) {
            str2 = tLValuationConditionCategoryModel.valuationUserId;
        }
        if ((i & 4) != 0) {
            str3 = tLValuationConditionCategoryModel.zipWhereGaraged;
        }
        if ((i & 8) != 0) {
            list = tLValuationConditionCategoryModel.categories;
        }
        if ((i & 16) != 0) {
            vehicleConditionDetailModel = tLValuationConditionCategoryModel.selectedVehicleCondition;
        }
        if ((i & 32) != 0) {
            z = tLValuationConditionCategoryModel.isCompleted;
        }
        if ((i & 64) != 0) {
            z2 = tLValuationConditionCategoryModel.isReadOnly;
        }
        boolean z3 = z;
        boolean z4 = z2;
        VehicleConditionDetailModel vehicleConditionDetailModel2 = vehicleConditionDetailModel;
        String str4 = str3;
        return tLValuationConditionCategoryModel.copy(str, str2, str4, list, vehicleConditionDetailModel2, z3, z4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getValuationUserId() {
        return this.valuationUserId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getZipWhereGaraged() {
        return this.zipWhereGaraged;
    }

    public final List<VehicleConditionDetailModel> component4() {
        return this.categories;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final VehicleConditionDetailModel getSelectedVehicleCondition() {
        return this.selectedVehicleCondition;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsCompleted() {
        return this.isCompleted;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsReadOnly() {
        return this.isReadOnly;
    }

    public final TLValuationConditionCategoryModel copy(String title, String valuationUserId, String zipWhereGaraged, List<VehicleConditionDetailModel> categories, VehicleConditionDetailModel selectedVehicleCondition, boolean isCompleted, boolean isReadOnly) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(categories, "categories");
        return new TLValuationConditionCategoryModel(title, valuationUserId, zipWhereGaraged, categories, selectedVehicleCondition, isCompleted, isReadOnly);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TLValuationConditionCategoryModel)) {
            return false;
        }
        TLValuationConditionCategoryModel tLValuationConditionCategoryModel = (TLValuationConditionCategoryModel) other;
        return Intrinsics.areEqual(this.title, tLValuationConditionCategoryModel.title) && Intrinsics.areEqual(this.valuationUserId, tLValuationConditionCategoryModel.valuationUserId) && Intrinsics.areEqual(this.zipWhereGaraged, tLValuationConditionCategoryModel.zipWhereGaraged) && Intrinsics.areEqual(this.categories, tLValuationConditionCategoryModel.categories) && Intrinsics.areEqual(this.selectedVehicleCondition, tLValuationConditionCategoryModel.selectedVehicleCondition) && this.isCompleted == tLValuationConditionCategoryModel.isCompleted && this.isReadOnly == tLValuationConditionCategoryModel.isReadOnly;
    }

    public int hashCode() {
        int iHashCode = this.title.hashCode() * 31;
        String str = this.valuationUserId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.zipWhereGaraged;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.categories.hashCode()) * 31;
        VehicleConditionDetailModel vehicleConditionDetailModel = this.selectedVehicleCondition;
        return ((((iHashCode3 + (vehicleConditionDetailModel != null ? vehicleConditionDetailModel.hashCode() : 0)) * 31) + Boolean.hashCode(this.isCompleted)) * 31) + Boolean.hashCode(this.isReadOnly);
    }

    public String toString() {
        return "TLValuationConditionCategoryModel(title=" + this.title + ", valuationUserId=" + this.valuationUserId + ", zipWhereGaraged=" + this.zipWhereGaraged + ", categories=" + this.categories + ", selectedVehicleCondition=" + this.selectedVehicleCondition + ", isCompleted=" + this.isCompleted + ", isReadOnly=" + this.isReadOnly + ")";
    }

    /* JADX INFO: compiled from: TLValuationConditionCategoryModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/TLValuationConditionCategoryModel$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/TLValuationConditionCategoryModel;", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<TLValuationConditionCategoryModel> serializer() {
            return TLValuationConditionCategoryModel$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ TLValuationConditionCategoryModel(int i, String str, String str2, String str3, List list, VehicleConditionDetailModel vehicleConditionDetailModel, boolean z, boolean z2, SerializationConstructorMarker serializationConstructorMarker) {
        if (6 != (i & 6)) {
            PluginExceptionsKt.throwMissingFieldException(i, 6, TLValuationConditionCategoryModel$$serializer.INSTANCE.getDescriptor());
        }
        this.title = (i & 1) == 0 ? "Vehicle Condition" : str;
        this.valuationUserId = str2;
        this.zipWhereGaraged = str3;
        if ((i & 8) == 0) {
            this.categories = CollectionsKt.emptyList();
        } else {
            this.categories = list;
        }
        if ((i & 16) == 0) {
            this.selectedVehicleCondition = null;
        } else {
            this.selectedVehicleCondition = vehicleConditionDetailModel;
        }
        if ((i & 32) == 0) {
            this.isCompleted = false;
        } else {
            this.isCompleted = z;
        }
        if ((i & 64) == 0) {
            this.isReadOnly = false;
        } else {
            this.isReadOnly = z2;
        }
    }

    public TLValuationConditionCategoryModel(String title, String str, String str2, List<VehicleConditionDetailModel> categories, VehicleConditionDetailModel vehicleConditionDetailModel, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(categories, "categories");
        this.title = title;
        this.valuationUserId = str;
        this.zipWhereGaraged = str2;
        this.categories = categories;
        this.selectedVehicleCondition = vehicleConditionDetailModel;
        this.isCompleted = z;
        this.isReadOnly = z2;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$tlvaluation(TLValuationConditionCategoryModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.title, "Vehicle Condition")) {
            output.encodeStringElement(serialDesc, 0, self.title);
        }
        output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.valuationUserId);
        output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.zipWhereGaraged);
        if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.categories, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.categories);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.selectedVehicleCondition != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, VehicleConditionDetailModel$$serializer.INSTANCE, self.selectedVehicleCondition);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.isCompleted) {
            output.encodeBooleanElement(serialDesc, 5, self.isCompleted);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.isReadOnly) {
            output.encodeBooleanElement(serialDesc, 6, self.isReadOnly);
        }
    }

    public /* synthetic */ TLValuationConditionCategoryModel(String str, String str2, String str3, List list, VehicleConditionDetailModel vehicleConditionDetailModel, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "Vehicle Condition" : str, str2, str3, (i & 8) != 0 ? CollectionsKt.emptyList() : list, (i & 16) != 0 ? null : vehicleConditionDetailModel, (i & 32) != 0 ? false : z, (i & 64) != 0 ? false : z2);
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getValuationUserId() {
        return this.valuationUserId;
    }

    public final String getZipWhereGaraged() {
        return this.zipWhereGaraged;
    }

    public final List<VehicleConditionDetailModel> getCategories() {
        return this.categories;
    }

    public final VehicleConditionDetailModel getSelectedVehicleCondition() {
        return this.selectedVehicleCondition;
    }

    public final boolean isCompleted() {
        return this.isCompleted;
    }

    public final boolean isReadOnly() {
        return this.isReadOnly;
    }

    public final TLValuationConditionCategoryModel updateReadOnly$tlvaluation(boolean isReadOnly) {
        List<VehicleConditionDetailModel> list = this.categories;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (VehicleConditionDetailModel vehicleConditionDetailModel : list) {
            List<VehicleConditionRatingModel> ratings = vehicleConditionDetailModel.getRatings();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(ratings, 10));
            Iterator<T> it = ratings.iterator();
            while (it.hasNext()) {
                arrayList2.add(VehicleConditionRatingModel.copy$default((VehicleConditionRatingModel) it.next(), null, null, false, !isReadOnly, null, 23, null));
            }
            arrayList.add(VehicleConditionDetailModel.copy$default(vehicleConditionDetailModel, null, null, null, null, null, null, false, false, null, arrayList2, false, false, 3583, null));
        }
        return copy$default(this, null, null, null, arrayList, null, false, isReadOnly, 55, null);
    }
}
