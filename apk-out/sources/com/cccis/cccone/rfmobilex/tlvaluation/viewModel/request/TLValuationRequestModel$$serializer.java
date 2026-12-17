package com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request;

import androidx.core.app.NotificationCompat;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TLValuationRequestStatus;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.claim.TLValuationClaimModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.claim.TLValuationClaimModel$$serializer;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.detail.TLValuationDetailModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.detail.TLValuationDetailModel$$serializer;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.TLValuationRefurbishmentsModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.TLValuationRefurbishmentsModel$$serializer;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.TLValuationConditionCategoryModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.TLValuationConditionCategoryModel$$serializer;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.serializers.LocalDateTimeSerializer;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: TLValuationRequestModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0086\u0080\u0004¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0080\u0004J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0086\u0080\u0004R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/cccis/cccone/rfmobilex/tlvaluation/viewModel/request/TLValuationRequestModel.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/request/TLValuationRequestModel;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class TLValuationRequestModel$$serializer implements GeneratedSerializer<TLValuationRequestModel> {
    public static final TLValuationRequestModel$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        TLValuationRequestModel$$serializer tLValuationRequestModel$$serializer = new TLValuationRequestModel$$serializer();
        INSTANCE = tLValuationRequestModel$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.TLValuationRequestModel", tLValuationRequestModel$$serializer, 13);
        pluginGeneratedSerialDescriptor.addElement("workfileId", false);
        pluginGeneratedSerialDescriptor.addElement("pdfs", true);
        pluginGeneratedSerialDescriptor.addElement("vehicleOwner", false);
        pluginGeneratedSerialDescriptor.addElement("requestNumber", true);
        pluginGeneratedSerialDescriptor.addElement(NotificationCompat.CATEGORY_STATUS, true);
        pluginGeneratedSerialDescriptor.addElement("valuationDate", true);
        pluginGeneratedSerialDescriptor.addElement("valuationDateFormatted", true);
        pluginGeneratedSerialDescriptor.addElement("isSubmitButtonVisible", true);
        pluginGeneratedSerialDescriptor.addElement("isSubmitButtonEnabled", true);
        pluginGeneratedSerialDescriptor.addElement("claimInfo", false);
        pluginGeneratedSerialDescriptor.addElement("valuationDetails", false);
        pluginGeneratedSerialDescriptor.addElement("vehicleCondition", false);
        pluginGeneratedSerialDescriptor.addElement("refurbishments", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private TLValuationRequestModel$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr = TLValuationRequestModel.$childSerializers;
        return new KSerializer[]{LongSerializer.INSTANCE, BuiltinSerializersKt.getNullable((KSerializer) lazyArr[1].getValue()), TLValuationVehicleOwnerModel$$serializer.INSTANCE, StringSerializer.INSTANCE, lazyArr[4].getValue(), BuiltinSerializersKt.getNullable(LocalDateTimeSerializer.INSTANCE), StringSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, TLValuationClaimModel$$serializer.INSTANCE, TLValuationDetailModel$$serializer.INSTANCE, TLValuationConditionCategoryModel$$serializer.INSTANCE, TLValuationRefurbishmentsModel$$serializer.INSTANCE};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final TLValuationRequestModel deserialize(Decoder decoder) {
        List list;
        TLValuationRefurbishmentsModel tLValuationRefurbishmentsModel;
        TLValuationConditionCategoryModel tLValuationConditionCategoryModel;
        TLValuationClaimModel tLValuationClaimModel;
        LocalDateTime localDateTime;
        TLValuationRequestStatus tLValuationRequestStatus;
        long j;
        String str;
        String str2;
        boolean z;
        boolean z2;
        int i;
        TLValuationDetailModel tLValuationDetailModel;
        TLValuationVehicleOwnerModel tLValuationVehicleOwnerModel;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        Lazy[] lazyArr = TLValuationRequestModel.$childSerializers;
        int i2 = 9;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            long jDecodeLongElement = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 0);
            list = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, (DeserializationStrategy) lazyArr[1].getValue(), null);
            TLValuationVehicleOwnerModel tLValuationVehicleOwnerModel2 = (TLValuationVehicleOwnerModel) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 2, TLValuationVehicleOwnerModel$$serializer.INSTANCE, null);
            String strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 3);
            TLValuationRequestStatus tLValuationRequestStatus2 = (TLValuationRequestStatus) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 4, (DeserializationStrategy) lazyArr[4].getValue(), null);
            LocalDateTime localDateTime2 = (LocalDateTime) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, LocalDateTimeSerializer.INSTANCE, null);
            String strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 6);
            boolean zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 7);
            boolean zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 8);
            TLValuationClaimModel tLValuationClaimModel2 = (TLValuationClaimModel) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 9, TLValuationClaimModel$$serializer.INSTANCE, null);
            TLValuationDetailModel tLValuationDetailModel2 = (TLValuationDetailModel) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 10, TLValuationDetailModel$$serializer.INSTANCE, null);
            tLValuationRequestStatus = tLValuationRequestStatus2;
            tLValuationConditionCategoryModel = (TLValuationConditionCategoryModel) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 11, TLValuationConditionCategoryModel$$serializer.INSTANCE, null);
            tLValuationRefurbishmentsModel = (TLValuationRefurbishmentsModel) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 12, TLValuationRefurbishmentsModel$$serializer.INSTANCE, null);
            tLValuationClaimModel = tLValuationClaimModel2;
            z = zDecodeBooleanElement;
            str = strDecodeStringElement;
            z2 = zDecodeBooleanElement2;
            tLValuationDetailModel = tLValuationDetailModel2;
            j = jDecodeLongElement;
            str2 = strDecodeStringElement2;
            localDateTime = localDateTime2;
            tLValuationVehicleOwnerModel = tLValuationVehicleOwnerModel2;
            i = 8191;
        } else {
            int i3 = 12;
            long jDecodeLongElement2 = 0;
            boolean zDecodeBooleanElement3 = false;
            boolean zDecodeBooleanElement4 = false;
            list = null;
            TLValuationRefurbishmentsModel tLValuationRefurbishmentsModel2 = null;
            TLValuationConditionCategoryModel tLValuationConditionCategoryModel2 = null;
            TLValuationClaimModel tLValuationClaimModel3 = null;
            LocalDateTime localDateTime3 = null;
            String strDecodeStringElement3 = null;
            String strDecodeStringElement4 = null;
            int i4 = 4;
            boolean z3 = true;
            int i5 = 0;
            TLValuationVehicleOwnerModel tLValuationVehicleOwnerModel3 = null;
            TLValuationDetailModel tLValuationDetailModel3 = null;
            TLValuationRequestStatus tLValuationRequestStatus3 = null;
            while (z3) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z3 = false;
                        i3 = 12;
                        i4 = 4;
                        break;
                    case 0:
                        jDecodeLongElement2 = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 0);
                        i5 |= 1;
                        i3 = 12;
                        i2 = 9;
                        i4 = 4;
                        break;
                    case 1:
                        list = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, (DeserializationStrategy) lazyArr[1].getValue(), list);
                        i5 |= 2;
                        i3 = 12;
                        i2 = 9;
                        i4 = 4;
                        break;
                    case 2:
                        tLValuationVehicleOwnerModel3 = (TLValuationVehicleOwnerModel) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 2, TLValuationVehicleOwnerModel$$serializer.INSTANCE, tLValuationVehicleOwnerModel3);
                        i5 |= 4;
                        i3 = 12;
                        i2 = 9;
                        i4 = 4;
                        break;
                    case 3:
                        strDecodeStringElement3 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 3);
                        i5 |= 8;
                        i3 = 12;
                        i2 = 9;
                        break;
                    case 4:
                        tLValuationRequestStatus3 = (TLValuationRequestStatus) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i4, (DeserializationStrategy) lazyArr[i4].getValue(), tLValuationRequestStatus3);
                        i5 |= 16;
                        i3 = 12;
                        i2 = 9;
                        break;
                    case 5:
                        localDateTime3 = (LocalDateTime) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, LocalDateTimeSerializer.INSTANCE, localDateTime3);
                        i5 |= 32;
                        i3 = 12;
                        i2 = 9;
                        break;
                    case 6:
                        strDecodeStringElement4 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 6);
                        i5 |= 64;
                        i3 = 12;
                        break;
                    case 7:
                        zDecodeBooleanElement3 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 7);
                        i5 |= 128;
                        i3 = 12;
                        break;
                    case 8:
                        zDecodeBooleanElement4 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 8);
                        i5 |= 256;
                        i3 = 12;
                        break;
                    case 9:
                        tLValuationClaimModel3 = (TLValuationClaimModel) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i2, TLValuationClaimModel$$serializer.INSTANCE, tLValuationClaimModel3);
                        i5 |= 512;
                        i3 = 12;
                        break;
                    case 10:
                        tLValuationDetailModel3 = (TLValuationDetailModel) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 10, TLValuationDetailModel$$serializer.INSTANCE, tLValuationDetailModel3);
                        i5 |= 1024;
                        i3 = 12;
                        break;
                    case 11:
                        tLValuationConditionCategoryModel2 = (TLValuationConditionCategoryModel) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 11, TLValuationConditionCategoryModel$$serializer.INSTANCE, tLValuationConditionCategoryModel2);
                        i5 |= 2048;
                        i3 = 12;
                        break;
                    case 12:
                        tLValuationRefurbishmentsModel2 = (TLValuationRefurbishmentsModel) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i3, TLValuationRefurbishmentsModel$$serializer.INSTANCE, tLValuationRefurbishmentsModel2);
                        i5 |= 4096;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            tLValuationRefurbishmentsModel = tLValuationRefurbishmentsModel2;
            tLValuationConditionCategoryModel = tLValuationConditionCategoryModel2;
            tLValuationClaimModel = tLValuationClaimModel3;
            localDateTime = localDateTime3;
            tLValuationRequestStatus = tLValuationRequestStatus3;
            j = jDecodeLongElement2;
            str = strDecodeStringElement3;
            str2 = strDecodeStringElement4;
            z = zDecodeBooleanElement3;
            z2 = zDecodeBooleanElement4;
            i = i5;
            tLValuationDetailModel = tLValuationDetailModel3;
            tLValuationVehicleOwnerModel = tLValuationVehicleOwnerModel3;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new TLValuationRequestModel(i, j, list, tLValuationVehicleOwnerModel, str, tLValuationRequestStatus, localDateTime, str2, z, z2, tLValuationClaimModel, tLValuationDetailModel, tLValuationConditionCategoryModel, tLValuationRefurbishmentsModel, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, TLValuationRequestModel value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        TLValuationRequestModel.write$Self$tlvaluation(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
