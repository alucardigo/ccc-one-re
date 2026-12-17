package com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request;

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

/* JADX INFO: compiled from: TLValuationVehicleOwnerModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 ,2\u00020\u0001:\u0002+,BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nBW\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\t\u0010\u000fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003JO\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010!\u001a\u00020\fHÖ\u0081\u0004J\n\u0010\"\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u00002\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0001¢\u0006\u0002\b*R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011¨\u0006-"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/request/TLValuationVehicleOwnerModel;", "", "vehicleOwnerDisplayName", "", "vehicleOwnerFirstName", "vehicleOwnerLastName", "primaryPhotoGuid", "vehicleDescription", "vin", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getVehicleOwnerDisplayName", "()Ljava/lang/String;", "getVehicleOwnerFirstName", "getVehicleOwnerLastName", "getPrimaryPhotoGuid", "getVehicleDescription", "getVin", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$tlvaluation", "$serializer", "Companion", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class TLValuationVehicleOwnerModel {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String primaryPhotoGuid;
    private final String vehicleDescription;
    private final String vehicleOwnerDisplayName;
    private final String vehicleOwnerFirstName;
    private final String vehicleOwnerLastName;
    private final String vin;

    public static /* synthetic */ TLValuationVehicleOwnerModel copy$default(TLValuationVehicleOwnerModel tLValuationVehicleOwnerModel, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = tLValuationVehicleOwnerModel.vehicleOwnerDisplayName;
        }
        if ((i & 2) != 0) {
            str2 = tLValuationVehicleOwnerModel.vehicleOwnerFirstName;
        }
        if ((i & 4) != 0) {
            str3 = tLValuationVehicleOwnerModel.vehicleOwnerLastName;
        }
        if ((i & 8) != 0) {
            str4 = tLValuationVehicleOwnerModel.primaryPhotoGuid;
        }
        if ((i & 16) != 0) {
            str5 = tLValuationVehicleOwnerModel.vehicleDescription;
        }
        if ((i & 32) != 0) {
            str6 = tLValuationVehicleOwnerModel.vin;
        }
        String str7 = str5;
        String str8 = str6;
        return tLValuationVehicleOwnerModel.copy(str, str2, str3, str4, str7, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVehicleOwnerDisplayName() {
        return this.vehicleOwnerDisplayName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVehicleOwnerFirstName() {
        return this.vehicleOwnerFirstName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getVehicleOwnerLastName() {
        return this.vehicleOwnerLastName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPrimaryPhotoGuid() {
        return this.primaryPhotoGuid;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getVehicleDescription() {
        return this.vehicleDescription;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getVin() {
        return this.vin;
    }

    public final TLValuationVehicleOwnerModel copy(String vehicleOwnerDisplayName, String vehicleOwnerFirstName, String vehicleOwnerLastName, String primaryPhotoGuid, String vehicleDescription, String vin) {
        Intrinsics.checkNotNullParameter(vehicleOwnerDisplayName, "vehicleOwnerDisplayName");
        return new TLValuationVehicleOwnerModel(vehicleOwnerDisplayName, vehicleOwnerFirstName, vehicleOwnerLastName, primaryPhotoGuid, vehicleDescription, vin);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TLValuationVehicleOwnerModel)) {
            return false;
        }
        TLValuationVehicleOwnerModel tLValuationVehicleOwnerModel = (TLValuationVehicleOwnerModel) other;
        return Intrinsics.areEqual(this.vehicleOwnerDisplayName, tLValuationVehicleOwnerModel.vehicleOwnerDisplayName) && Intrinsics.areEqual(this.vehicleOwnerFirstName, tLValuationVehicleOwnerModel.vehicleOwnerFirstName) && Intrinsics.areEqual(this.vehicleOwnerLastName, tLValuationVehicleOwnerModel.vehicleOwnerLastName) && Intrinsics.areEqual(this.primaryPhotoGuid, tLValuationVehicleOwnerModel.primaryPhotoGuid) && Intrinsics.areEqual(this.vehicleDescription, tLValuationVehicleOwnerModel.vehicleDescription) && Intrinsics.areEqual(this.vin, tLValuationVehicleOwnerModel.vin);
    }

    public int hashCode() {
        int iHashCode = this.vehicleOwnerDisplayName.hashCode() * 31;
        String str = this.vehicleOwnerFirstName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.vehicleOwnerLastName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.primaryPhotoGuid;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.vehicleDescription;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.vin;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        return "TLValuationVehicleOwnerModel(vehicleOwnerDisplayName=" + this.vehicleOwnerDisplayName + ", vehicleOwnerFirstName=" + this.vehicleOwnerFirstName + ", vehicleOwnerLastName=" + this.vehicleOwnerLastName + ", primaryPhotoGuid=" + this.primaryPhotoGuid + ", vehicleDescription=" + this.vehicleDescription + ", vin=" + this.vin + ")";
    }

    /* JADX INFO: compiled from: TLValuationVehicleOwnerModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/request/TLValuationVehicleOwnerModel$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/request/TLValuationVehicleOwnerModel;", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<TLValuationVehicleOwnerModel> serializer() {
            return TLValuationVehicleOwnerModel$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ TLValuationVehicleOwnerModel(int i, String str, String str2, String str3, String str4, String str5, String str6, SerializationConstructorMarker serializationConstructorMarker) {
        if (1 != (i & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1, TLValuationVehicleOwnerModel$$serializer.INSTANCE.getDescriptor());
        }
        this.vehicleOwnerDisplayName = str;
        if ((i & 2) == 0) {
            this.vehicleOwnerFirstName = null;
        } else {
            this.vehicleOwnerFirstName = str2;
        }
        if ((i & 4) == 0) {
            this.vehicleOwnerLastName = null;
        } else {
            this.vehicleOwnerLastName = str3;
        }
        if ((i & 8) == 0) {
            this.primaryPhotoGuid = null;
        } else {
            this.primaryPhotoGuid = str4;
        }
        if ((i & 16) == 0) {
            this.vehicleDescription = null;
        } else {
            this.vehicleDescription = str5;
        }
        if ((i & 32) == 0) {
            this.vin = null;
        } else {
            this.vin = str6;
        }
    }

    public TLValuationVehicleOwnerModel(String vehicleOwnerDisplayName, String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(vehicleOwnerDisplayName, "vehicleOwnerDisplayName");
        this.vehicleOwnerDisplayName = vehicleOwnerDisplayName;
        this.vehicleOwnerFirstName = str;
        this.vehicleOwnerLastName = str2;
        this.primaryPhotoGuid = str3;
        this.vehicleDescription = str4;
        this.vin = str5;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$tlvaluation(TLValuationVehicleOwnerModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.vehicleOwnerDisplayName);
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.vehicleOwnerFirstName != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.vehicleOwnerFirstName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.vehicleOwnerLastName != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.vehicleOwnerLastName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.primaryPhotoGuid != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.primaryPhotoGuid);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.vehicleDescription != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.vehicleDescription);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 5) && self.vin == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 5, StringSerializer.INSTANCE, self.vin);
    }

    public /* synthetic */ TLValuationVehicleOwnerModel(String str, String str2, String str3, String str4, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6);
    }

    public final String getVehicleOwnerDisplayName() {
        return this.vehicleOwnerDisplayName;
    }

    public final String getVehicleOwnerFirstName() {
        return this.vehicleOwnerFirstName;
    }

    public final String getVehicleOwnerLastName() {
        return this.vehicleOwnerLastName;
    }

    public final String getPrimaryPhotoGuid() {
        return this.primaryPhotoGuid;
    }

    public final String getVehicleDescription() {
        return this.vehicleDescription;
    }

    public final String getVin() {
        return this.vin;
    }
}
