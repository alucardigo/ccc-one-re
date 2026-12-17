package com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments;

import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TLValuationRefurbishmentCategory;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossRefurbEngineType;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossRefurbInteriorType;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossRefurbPaintType;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.ktor.http.LinkHeader;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDateTime;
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
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.ShortSerializer;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: TLValuationRefurbishmentsModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0086\u0080\u0004¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0080\u0004J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0086\u0080\u0004R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/cccis/cccone/rfmobilex/tlvaluation/viewModel/refurbishments/TLValuationRefurbishmentModel.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/refurbishments/TLValuationRefurbishmentModel;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class TLValuationRefurbishmentModel$$serializer implements GeneratedSerializer<TLValuationRefurbishmentModel> {
    public static final TLValuationRefurbishmentModel$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        TLValuationRefurbishmentModel$$serializer tLValuationRefurbishmentModel$$serializer = new TLValuationRefurbishmentModel$$serializer();
        INSTANCE = tLValuationRefurbishmentModel$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.TLValuationRefurbishmentModel", tLValuationRefurbishmentModel$$serializer, 14);
        pluginGeneratedSerialDescriptor.addElement("id", false);
        pluginGeneratedSerialDescriptor.addElement("isNew", true);
        pluginGeneratedSerialDescriptor.addElement("category", true);
        pluginGeneratedSerialDescriptor.addElement("engineType", true);
        pluginGeneratedSerialDescriptor.addElement("interiorType", true);
        pluginGeneratedSerialDescriptor.addElement("paintType", true);
        pluginGeneratedSerialDescriptor.addElement(FirebaseAnalytics.Param.PRICE, true);
        pluginGeneratedSerialDescriptor.addElement("date", true);
        pluginGeneratedSerialDescriptor.addElement("dateSet", true);
        pluginGeneratedSerialDescriptor.addElement("numberOfTires", true);
        pluginGeneratedSerialDescriptor.addElement("mileage", true);
        pluginGeneratedSerialDescriptor.addElement("description", true);
        pluginGeneratedSerialDescriptor.addElement("isStub", true);
        pluginGeneratedSerialDescriptor.addElement(LinkHeader.Parameters.Title, true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private TLValuationRefurbishmentModel$$serializer() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr = TLValuationRefurbishmentModel.$childSerializers;
        return new KSerializer[]{StringSerializer.INSTANCE, BooleanSerializer.INSTANCE, BuiltinSerializersKt.getNullable((KSerializer) lazyArr[2].getValue()), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[3].getValue()), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[4].getValue()), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[5].getValue()), BuiltinSerializersKt.getNullable(IntSerializer.INSTANCE), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[7].getValue()), BuiltinSerializersKt.getNullable(BooleanSerializer.INSTANCE), BuiltinSerializersKt.getNullable(ShortSerializer.INSTANCE), BuiltinSerializersKt.getNullable(IntSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BooleanSerializer.INSTANCE, StringSerializer.INSTANCE};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final TLValuationRefurbishmentModel deserialize(Decoder decoder) {
        boolean zDecodeBooleanElement;
        LocalDateTime localDateTime;
        Boolean bool;
        TotalLossRefurbInteriorType totalLossRefurbInteriorType;
        Integer num;
        TotalLossRefurbPaintType totalLossRefurbPaintType;
        Short sh;
        Integer num2;
        String str;
        String strDecodeStringElement;
        TotalLossRefurbEngineType totalLossRefurbEngineType;
        int i;
        TLValuationRefurbishmentCategory tLValuationRefurbishmentCategory;
        String str2;
        boolean zDecodeBooleanElement2;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        Lazy[] lazyArr = TLValuationRefurbishmentModel.$childSerializers;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            String strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
            boolean zDecodeBooleanElement3 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 1);
            TLValuationRefurbishmentCategory tLValuationRefurbishmentCategory2 = (TLValuationRefurbishmentCategory) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, (DeserializationStrategy) lazyArr[2].getValue(), null);
            TotalLossRefurbEngineType totalLossRefurbEngineType2 = (TotalLossRefurbEngineType) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, (DeserializationStrategy) lazyArr[3].getValue(), null);
            TotalLossRefurbInteriorType totalLossRefurbInteriorType2 = (TotalLossRefurbInteriorType) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, (DeserializationStrategy) lazyArr[4].getValue(), null);
            TotalLossRefurbPaintType totalLossRefurbPaintType2 = (TotalLossRefurbPaintType) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, (DeserializationStrategy) lazyArr[5].getValue(), null);
            Integer num3 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, IntSerializer.INSTANCE, null);
            LocalDateTime localDateTime2 = (LocalDateTime) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, (DeserializationStrategy) lazyArr[7].getValue(), null);
            Boolean bool2 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, BooleanSerializer.INSTANCE, null);
            Short sh2 = (Short) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, ShortSerializer.INSTANCE, null);
            Integer num4 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 10, IntSerializer.INSTANCE, null);
            zDecodeBooleanElement = zDecodeBooleanElement3;
            i = 16383;
            str = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 11, StringSerializer.INSTANCE, null);
            zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 12);
            strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 13);
            num = num4;
            num2 = num3;
            totalLossRefurbInteriorType = totalLossRefurbInteriorType2;
            tLValuationRefurbishmentCategory = tLValuationRefurbishmentCategory2;
            sh = sh2;
            totalLossRefurbEngineType = totalLossRefurbEngineType2;
            str2 = strDecodeStringElement2;
            bool = bool2;
            totalLossRefurbPaintType = totalLossRefurbPaintType2;
            localDateTime = localDateTime2;
        } else {
            int i2 = 13;
            boolean z = true;
            int i3 = 0;
            boolean zDecodeBooleanElement4 = false;
            TotalLossRefurbEngineType totalLossRefurbEngineType3 = null;
            String str3 = null;
            Boolean bool3 = null;
            Integer num5 = null;
            String strDecodeStringElement3 = null;
            String strDecodeStringElement4 = null;
            int i4 = 7;
            int i5 = 5;
            int i6 = 3;
            int i7 = 4;
            zDecodeBooleanElement = false;
            TLValuationRefurbishmentCategory tLValuationRefurbishmentCategory3 = null;
            Short sh3 = null;
            localDateTime = null;
            TotalLossRefurbPaintType totalLossRefurbPaintType3 = null;
            Integer num6 = null;
            TotalLossRefurbInteriorType totalLossRefurbInteriorType3 = null;
            while (z) {
                lazyArr = lazyArr;
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z = false;
                        i6 = 3;
                        i7 = 4;
                        i5 = 5;
                        i4 = 7;
                        break;
                    case 0:
                        strDecodeStringElement3 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
                        i3 |= 1;
                        i2 = 13;
                        i6 = 3;
                        i7 = 4;
                        i5 = 5;
                        i4 = 7;
                        break;
                    case 1:
                        zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 1);
                        i3 |= 2;
                        i2 = 13;
                        i6 = 3;
                        i7 = 4;
                        i5 = 5;
                        i4 = 7;
                        break;
                    case 2:
                        tLValuationRefurbishmentCategory3 = (TLValuationRefurbishmentCategory) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, (DeserializationStrategy) lazyArr[2].getValue(), tLValuationRefurbishmentCategory3);
                        i3 |= 4;
                        i2 = 13;
                        i6 = 3;
                        i7 = 4;
                        i5 = 5;
                        i4 = 7;
                        break;
                    case 3:
                        totalLossRefurbEngineType3 = (TotalLossRefurbEngineType) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i6, (DeserializationStrategy) lazyArr[i6].getValue(), totalLossRefurbEngineType3);
                        i3 |= 8;
                        lazyArr = lazyArr;
                        i2 = 13;
                        i7 = 4;
                        i5 = 5;
                        i4 = 7;
                        break;
                    case 4:
                        totalLossRefurbInteriorType3 = (TotalLossRefurbInteriorType) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i7, (DeserializationStrategy) lazyArr[i7].getValue(), totalLossRefurbInteriorType3);
                        i3 |= 16;
                        lazyArr = lazyArr;
                        i2 = 13;
                        i5 = 5;
                        i4 = 7;
                        break;
                    case 5:
                        totalLossRefurbPaintType3 = (TotalLossRefurbPaintType) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i5, (DeserializationStrategy) lazyArr[i5].getValue(), totalLossRefurbPaintType3);
                        i3 |= 32;
                        lazyArr = lazyArr;
                        i2 = 13;
                        i4 = 7;
                        break;
                    case 6:
                        num6 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, IntSerializer.INSTANCE, num6);
                        i3 |= 64;
                        lazyArr = lazyArr;
                        i2 = 13;
                        i4 = 7;
                        break;
                    case 7:
                        localDateTime = (LocalDateTime) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i4, (DeserializationStrategy) lazyArr[i4].getValue(), localDateTime);
                        i3 |= 128;
                        lazyArr = lazyArr;
                        i2 = 13;
                        break;
                    case 8:
                        bool3 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, BooleanSerializer.INSTANCE, bool3);
                        i3 |= 256;
                        lazyArr = lazyArr;
                        i2 = 13;
                        break;
                    case 9:
                        sh3 = (Short) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, ShortSerializer.INSTANCE, sh3);
                        i3 |= 512;
                        lazyArr = lazyArr;
                        i2 = 13;
                        break;
                    case 10:
                        num5 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 10, IntSerializer.INSTANCE, num5);
                        i3 |= 1024;
                        lazyArr = lazyArr;
                        i2 = 13;
                        break;
                    case 11:
                        str3 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 11, StringSerializer.INSTANCE, str3);
                        i3 |= 2048;
                        lazyArr = lazyArr;
                        i2 = 13;
                        break;
                    case 12:
                        zDecodeBooleanElement4 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 12);
                        i3 |= 4096;
                        lazyArr = lazyArr;
                        break;
                    case 13:
                        strDecodeStringElement4 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, i2);
                        i3 |= 8192;
                        lazyArr = lazyArr;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            TotalLossRefurbPaintType totalLossRefurbPaintType4 = totalLossRefurbPaintType3;
            bool = bool3;
            totalLossRefurbInteriorType = totalLossRefurbInteriorType3;
            num = num5;
            totalLossRefurbPaintType = totalLossRefurbPaintType4;
            Integer num7 = num6;
            sh = sh3;
            num2 = num7;
            str = str3;
            strDecodeStringElement = strDecodeStringElement4;
            totalLossRefurbEngineType = totalLossRefurbEngineType3;
            i = i3;
            tLValuationRefurbishmentCategory = tLValuationRefurbishmentCategory3;
            str2 = strDecodeStringElement3;
            zDecodeBooleanElement2 = zDecodeBooleanElement4;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new TLValuationRefurbishmentModel(i, str2, zDecodeBooleanElement, tLValuationRefurbishmentCategory, totalLossRefurbEngineType, totalLossRefurbInteriorType, totalLossRefurbPaintType, num2, localDateTime, bool, sh, num, str, zDecodeBooleanElement2, strDecodeStringElement, null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, TLValuationRefurbishmentModel value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        TLValuationRefurbishmentModel.write$Self$tlvaluation(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
