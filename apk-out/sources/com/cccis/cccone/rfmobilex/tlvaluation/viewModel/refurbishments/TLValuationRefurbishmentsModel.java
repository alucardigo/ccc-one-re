package com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments;

import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TLValuationRefurbishmentCategory;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TLValuationRefurbishmentCategoryKt;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.vehicle.Refurb;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.detail.TLValuationRefurbishmentDetailModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.detail.TLValuationRefurbishmentDetailModel$$serializer;
import io.ktor.http.LinkHeader;
import java.util.ArrayList;
import java.util.Collection;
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

/* JADX INFO: compiled from: TLValuationRefurbishmentsModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 ;2\u00020\u0001:\u0002;<Be\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000f\u0010\u0010Bq\b\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u000f\u0010\u0015J\u0015\u0010\"\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0002\b#J-\u0010$\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bH\u0000¢\u0006\u0002\b%J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010*\u001a\u00020\u000bHÆ\u0003J\t\u0010+\u001a\u00020\u000bHÆ\u0003J\t\u0010,\u001a\u00020\u000bHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003Ji\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010/\u001a\u00020\u000b2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00101\u001a\u00020\u0012HÖ\u0081\u0004J\n\u00102\u001a\u00020\u0003HÖ\u0081\u0004J%\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\u00002\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u000209H\u0001¢\u0006\u0002\b:R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u001dR\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u001dR\u0011\u0010\r\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u001dR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0014\u0010\u001f\u001a\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006="}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/refurbishments/TLValuationRefurbishmentsModel;", "", LinkHeader.Parameters.Title, "", "refurbishments", "", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/refurbishments/TLValuationRefurbishmentModel;", "allRefurbishments", "selectedRefurbishment", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/refurbishments/detail/TLValuationRefurbishmentDetailModel;", "isCompleted", "", "isReadOnly", "isAddButtonVisible", "vehicleTypeCode", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/refurbishments/detail/TLValuationRefurbishmentDetailModel;ZZZLjava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/refurbishments/detail/TLValuationRefurbishmentDetailModel;ZZZLjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTitle", "()Ljava/lang/String;", "getRefurbishments", "()Ljava/util/List;", "getAllRefurbishments", "getSelectedRefurbishment", "()Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/refurbishments/detail/TLValuationRefurbishmentDetailModel;", "()Z", "getVehicleTypeCode", "availableRefurbishmentCount", "getAvailableRefurbishmentCount", "()I", "updateReadOnly", "updateReadOnly$tlvaluation", "updateRefurbishments", "updateRefurbishments$tlvaluation", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$tlvaluation", "Companion", "$serializer", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class TLValuationRefurbishmentsModel {
    private final List<TLValuationRefurbishmentModel> allRefurbishments;
    private final boolean isAddButtonVisible;
    private final boolean isCompleted;
    private final boolean isReadOnly;
    private final List<TLValuationRefurbishmentModel> refurbishments;
    private final TLValuationRefurbishmentDetailModel selectedRefurbishment;
    private final String title;
    private final String vehicleTypeCode;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.TLValuationRefurbishmentsModel$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TLValuationRefurbishmentsModel._childSerializers$_anonymous_();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.TLValuationRefurbishmentsModel$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TLValuationRefurbishmentsModel._childSerializers$_anonymous_$0();
        }
    }), null, null, null, null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(TLValuationRefurbishmentModel$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ArrayListSerializer(TLValuationRefurbishmentModel$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TLValuationRefurbishmentsModel copy$default(TLValuationRefurbishmentsModel tLValuationRefurbishmentsModel, String str, List list, List list2, TLValuationRefurbishmentDetailModel tLValuationRefurbishmentDetailModel, boolean z, boolean z2, boolean z3, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = tLValuationRefurbishmentsModel.title;
        }
        if ((i & 2) != 0) {
            list = tLValuationRefurbishmentsModel.refurbishments;
        }
        if ((i & 4) != 0) {
            list2 = tLValuationRefurbishmentsModel.allRefurbishments;
        }
        if ((i & 8) != 0) {
            tLValuationRefurbishmentDetailModel = tLValuationRefurbishmentsModel.selectedRefurbishment;
        }
        if ((i & 16) != 0) {
            z = tLValuationRefurbishmentsModel.isCompleted;
        }
        if ((i & 32) != 0) {
            z2 = tLValuationRefurbishmentsModel.isReadOnly;
        }
        if ((i & 64) != 0) {
            z3 = tLValuationRefurbishmentsModel.isAddButtonVisible;
        }
        if ((i & 128) != 0) {
            str2 = tLValuationRefurbishmentsModel.vehicleTypeCode;
        }
        boolean z4 = z3;
        String str3 = str2;
        boolean z5 = z;
        boolean z6 = z2;
        return tLValuationRefurbishmentsModel.copy(str, list, list2, tLValuationRefurbishmentDetailModel, z5, z6, z4, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final List<TLValuationRefurbishmentModel> component2() {
        return this.refurbishments;
    }

    public final List<TLValuationRefurbishmentModel> component3() {
        return this.allRefurbishments;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TLValuationRefurbishmentDetailModel getSelectedRefurbishment() {
        return this.selectedRefurbishment;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsCompleted() {
        return this.isCompleted;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsReadOnly() {
        return this.isReadOnly;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsAddButtonVisible() {
        return this.isAddButtonVisible;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getVehicleTypeCode() {
        return this.vehicleTypeCode;
    }

    public final TLValuationRefurbishmentsModel copy(String title, List<TLValuationRefurbishmentModel> refurbishments, List<TLValuationRefurbishmentModel> allRefurbishments, TLValuationRefurbishmentDetailModel selectedRefurbishment, boolean isCompleted, boolean isReadOnly, boolean isAddButtonVisible, String vehicleTypeCode) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(refurbishments, "refurbishments");
        Intrinsics.checkNotNullParameter(allRefurbishments, "allRefurbishments");
        return new TLValuationRefurbishmentsModel(title, refurbishments, allRefurbishments, selectedRefurbishment, isCompleted, isReadOnly, isAddButtonVisible, vehicleTypeCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TLValuationRefurbishmentsModel)) {
            return false;
        }
        TLValuationRefurbishmentsModel tLValuationRefurbishmentsModel = (TLValuationRefurbishmentsModel) other;
        return Intrinsics.areEqual(this.title, tLValuationRefurbishmentsModel.title) && Intrinsics.areEqual(this.refurbishments, tLValuationRefurbishmentsModel.refurbishments) && Intrinsics.areEqual(this.allRefurbishments, tLValuationRefurbishmentsModel.allRefurbishments) && Intrinsics.areEqual(this.selectedRefurbishment, tLValuationRefurbishmentsModel.selectedRefurbishment) && this.isCompleted == tLValuationRefurbishmentsModel.isCompleted && this.isReadOnly == tLValuationRefurbishmentsModel.isReadOnly && this.isAddButtonVisible == tLValuationRefurbishmentsModel.isAddButtonVisible && Intrinsics.areEqual(this.vehicleTypeCode, tLValuationRefurbishmentsModel.vehicleTypeCode);
    }

    public int hashCode() {
        int iHashCode = ((((this.title.hashCode() * 31) + this.refurbishments.hashCode()) * 31) + this.allRefurbishments.hashCode()) * 31;
        TLValuationRefurbishmentDetailModel tLValuationRefurbishmentDetailModel = this.selectedRefurbishment;
        int iHashCode2 = (((((((iHashCode + (tLValuationRefurbishmentDetailModel == null ? 0 : tLValuationRefurbishmentDetailModel.hashCode())) * 31) + Boolean.hashCode(this.isCompleted)) * 31) + Boolean.hashCode(this.isReadOnly)) * 31) + Boolean.hashCode(this.isAddButtonVisible)) * 31;
        String str = this.vehicleTypeCode;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "TLValuationRefurbishmentsModel(title=" + this.title + ", refurbishments=" + this.refurbishments + ", allRefurbishments=" + this.allRefurbishments + ", selectedRefurbishment=" + this.selectedRefurbishment + ", isCompleted=" + this.isCompleted + ", isReadOnly=" + this.isReadOnly + ", isAddButtonVisible=" + this.isAddButtonVisible + ", vehicleTypeCode=" + this.vehicleTypeCode + ")";
    }

    public /* synthetic */ TLValuationRefurbishmentsModel(int i, String str, List list, List list2, TLValuationRefurbishmentDetailModel tLValuationRefurbishmentDetailModel, boolean z, boolean z2, boolean z3, String str2, SerializationConstructorMarker serializationConstructorMarker) {
        if (64 != (i & 64)) {
            PluginExceptionsKt.throwMissingFieldException(i, 64, TLValuationRefurbishmentsModel$$serializer.INSTANCE.getDescriptor());
        }
        this.title = (i & 1) == 0 ? "Refurbishments" : str;
        if ((i & 2) == 0) {
            this.refurbishments = CollectionsKt.emptyList();
        } else {
            this.refurbishments = list;
        }
        if ((i & 4) == 0) {
            this.allRefurbishments = CollectionsKt.emptyList();
        } else {
            this.allRefurbishments = list2;
        }
        if ((i & 8) == 0) {
            this.selectedRefurbishment = null;
        } else {
            this.selectedRefurbishment = tLValuationRefurbishmentDetailModel;
        }
        if ((i & 16) == 0) {
            this.isCompleted = false;
        } else {
            this.isCompleted = z;
        }
        if ((i & 32) == 0) {
            this.isReadOnly = false;
        } else {
            this.isReadOnly = z2;
        }
        this.isAddButtonVisible = z3;
        if ((i & 128) == 0) {
            this.vehicleTypeCode = null;
        } else {
            this.vehicleTypeCode = str2;
        }
    }

    public TLValuationRefurbishmentsModel(String title, List<TLValuationRefurbishmentModel> refurbishments, List<TLValuationRefurbishmentModel> allRefurbishments, TLValuationRefurbishmentDetailModel tLValuationRefurbishmentDetailModel, boolean z, boolean z2, boolean z3, String str) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(refurbishments, "refurbishments");
        Intrinsics.checkNotNullParameter(allRefurbishments, "allRefurbishments");
        this.title = title;
        this.refurbishments = refurbishments;
        this.allRefurbishments = allRefurbishments;
        this.selectedRefurbishment = tLValuationRefurbishmentDetailModel;
        this.isCompleted = z;
        this.isReadOnly = z2;
        this.isAddButtonVisible = z3;
        this.vehicleTypeCode = str;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$tlvaluation(TLValuationRefurbishmentsModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.title, "Refurbishments")) {
            output.encodeStringElement(serialDesc, 0, self.title);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.refurbishments, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.refurbishments);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.allRefurbishments, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.allRefurbishments);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.selectedRefurbishment != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, TLValuationRefurbishmentDetailModel$$serializer.INSTANCE, self.selectedRefurbishment);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.isCompleted) {
            output.encodeBooleanElement(serialDesc, 4, self.isCompleted);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.isReadOnly) {
            output.encodeBooleanElement(serialDesc, 5, self.isReadOnly);
        }
        output.encodeBooleanElement(serialDesc, 6, self.isAddButtonVisible);
        if (!output.shouldEncodeElementDefault(serialDesc, 7) && self.vehicleTypeCode == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 7, StringSerializer.INSTANCE, self.vehicleTypeCode);
    }

    public /* synthetic */ TLValuationRefurbishmentsModel(String str, List list, List list2, TLValuationRefurbishmentDetailModel tLValuationRefurbishmentDetailModel, boolean z, boolean z2, boolean z3, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "Refurbishments" : str, (i & 2) != 0 ? CollectionsKt.emptyList() : list, (i & 4) != 0 ? CollectionsKt.emptyList() : list2, (i & 8) != 0 ? null : tLValuationRefurbishmentDetailModel, (i & 16) != 0 ? false : z, (i & 32) != 0 ? false : z2, z3, (i & 128) != 0 ? null : str2);
    }

    public final String getTitle() {
        return this.title;
    }

    public final List<TLValuationRefurbishmentModel> getRefurbishments() {
        return this.refurbishments;
    }

    public final List<TLValuationRefurbishmentModel> getAllRefurbishments() {
        return this.allRefurbishments;
    }

    public final TLValuationRefurbishmentDetailModel getSelectedRefurbishment() {
        return this.selectedRefurbishment;
    }

    public final boolean isCompleted() {
        return this.isCompleted;
    }

    public final boolean isReadOnly() {
        return this.isReadOnly;
    }

    public final boolean isAddButtonVisible() {
        return this.isAddButtonVisible;
    }

    public final String getVehicleTypeCode() {
        return this.vehicleTypeCode;
    }

    private final int getAvailableRefurbishmentCount() {
        return TLValuationRefurbishmentCategoryKt.availableRefurbishmentCategories(this.vehicleTypeCode).size();
    }

    public final TLValuationRefurbishmentsModel updateReadOnly$tlvaluation(boolean isReadOnly) {
        int i;
        List<TLValuationRefurbishmentModel> list = this.allRefurbishments;
        if ((list instanceof Collection) && list.isEmpty()) {
            i = 0;
        } else {
            Iterator<T> it = list.iterator();
            i = 0;
            while (it.hasNext()) {
                if (!((TLValuationRefurbishmentModel) it.next()).isStub() && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        return copy$default(this, null, null, null, null, false, isReadOnly, (isReadOnly || (i == getAvailableRefurbishmentCount())) ? false : true, null, 159, null);
    }

    public final TLValuationRefurbishmentsModel updateRefurbishments$tlvaluation(List<TLValuationRefurbishmentModel> refurbishments, TLValuationRefurbishmentDetailModel selectedRefurbishment, boolean isCompleted) {
        int i;
        Intrinsics.checkNotNullParameter(refurbishments, "refurbishments");
        List<TLValuationRefurbishmentModel> list = refurbishments;
        if ((list instanceof Collection) && list.isEmpty()) {
            i = 0;
        } else {
            Iterator<T> it = list.iterator();
            i = 0;
            while (it.hasNext()) {
                if (!((TLValuationRefurbishmentModel) it.next()).isStub() && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        boolean z = i == getAvailableRefurbishmentCount();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!((TLValuationRefurbishmentModel) obj).isStub()) {
                arrayList.add(obj);
            }
        }
        return copy$default(this, null, arrayList, refurbishments, selectedRefurbishment, isCompleted, false, (this.isReadOnly || z) ? false : true, null, 161, null);
    }

    /* JADX INFO: compiled from: TLValuationRefurbishmentsModel.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fJ\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u000e¨\u0006\u000f"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/refurbishments/TLValuationRefurbishmentsModel$Companion;", "", "<init>", "()V", "fromRefurbs", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/refurbishments/TLValuationRefurbishmentsModel;", "refurbs", "", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/vehicle/Refurb;", "isReadOnly", "", "vehicleTypeCode", "", "serializer", "Lkotlinx/serialization/KSerializer;", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<TLValuationRefurbishmentsModel> serializer() {
            return TLValuationRefurbishmentsModel$$serializer.INSTANCE;
        }

        public static /* synthetic */ TLValuationRefurbishmentsModel fromRefurbs$default(Companion companion, List list, boolean z, String str, int i, Object obj) {
            if ((i & 4) != 0) {
                str = null;
            }
            return companion.fromRefurbs(list, z, str);
        }

        public final TLValuationRefurbishmentsModel fromRefurbs(List<Refurb> refurbs, boolean isReadOnly, String vehicleTypeCode) {
            int i;
            Object next;
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(refurbs, "refurbs");
            List<Refurb> list = refurbs;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(TLValuationRefurbishmentsModelFactoryKt.toModel((Refurb) it.next()));
            }
            ArrayList<TLValuationRefurbishmentModel> arrayList2 = arrayList;
            List<TLValuationRefurbishmentCategory> listAvailableRefurbishmentCategories = TLValuationRefurbishmentCategoryKt.availableRefurbishmentCategories(vehicleTypeCode);
            List<TLValuationRefurbishmentCategory> list2 = listAvailableRefurbishmentCategories;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it2 = list2.iterator();
            while (true) {
                Object obj = null;
                if (!it2.hasNext()) {
                    break;
                }
                TLValuationRefurbishmentCategory tLValuationRefurbishmentCategory = (TLValuationRefurbishmentCategory) it2.next();
                for (Object obj2 : arrayList2) {
                    if (((TLValuationRefurbishmentModel) obj2).getCategory() == tLValuationRefurbishmentCategory) {
                        obj = obj2;
                        break;
                    }
                }
                TLValuationRefurbishmentModel tLValuationRefurbishmentModel = (TLValuationRefurbishmentModel) obj;
                if (tLValuationRefurbishmentModel == null) {
                    tLValuationRefurbishmentModel = new TLValuationRefurbishmentModel(tLValuationRefurbishmentCategory.getRawValue(), true, tLValuationRefurbishmentCategory, null, null, null, null, null, null, null, null, null, true, 4088, null);
                }
                arrayList3.add(tLValuationRefurbishmentModel);
            }
            List mutableList = CollectionsKt.toMutableList((Collection) arrayList3);
            for (TLValuationRefurbishmentModel tLValuationRefurbishmentModel2 : arrayList2) {
                Iterator it3 = mutableList.iterator();
                do {
                    if (!it3.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it3.next();
                } while (!Intrinsics.areEqual(((TLValuationRefurbishmentModel) next).getId(), tLValuationRefurbishmentModel2.getId()));
                TLValuationRefurbishmentModel tLValuationRefurbishmentModel3 = (TLValuationRefurbishmentModel) next;
                if (tLValuationRefurbishmentModel3 != null) {
                    tLValuationRefurbishmentModel3.merge$tlvaluation(tLValuationRefurbishmentModel2);
                    numValueOf = Integer.valueOf(mutableList.indexOf(tLValuationRefurbishmentModel3));
                } else {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    mutableList.set(numValueOf.intValue(), tLValuationRefurbishmentModel2);
                }
            }
            ArrayList arrayList4 = arrayList2;
            if ((arrayList4 instanceof Collection) && arrayList4.isEmpty()) {
                i = 0;
            } else {
                Iterator it4 = arrayList4.iterator();
                i = 0;
                while (it4.hasNext()) {
                    if (!((TLValuationRefurbishmentModel) it4.next()).isStub() && (i = i + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            boolean z = i == listAvailableRefurbishmentCategories.size();
            ArrayList arrayList5 = new ArrayList();
            for (Object obj3 : mutableList) {
                if (!((TLValuationRefurbishmentModel) obj3).isStub()) {
                    arrayList5.add(obj3);
                }
            }
            return new TLValuationRefurbishmentsModel((String) null, (List) arrayList5, mutableList, (TLValuationRefurbishmentDetailModel) null, false, isReadOnly, (isReadOnly || z) ? false : true, vehicleTypeCode, 25, (DefaultConstructorMarker) null);
        }
    }
}
