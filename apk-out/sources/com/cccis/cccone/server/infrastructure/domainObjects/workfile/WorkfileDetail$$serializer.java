package com.cccis.cccone.server.infrastructure.domainObjects.workfile;

import com.cccis.cccone.common.domainObjects.estimate.PointOfImpact;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.ShortSerializer;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: WorkFileDetail.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0086\u0080\u0004¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0080\u0004J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0086\u0080\u0004R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/cccis/cccone/server/infrastructure/domainObjects/workfile/WorkfileDetail.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/cccis/cccone/server/infrastructure/domainObjects/workfile/WorkfileDetail;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class WorkfileDetail$$serializer implements GeneratedSerializer<WorkfileDetail> {
    public static final WorkfileDetail$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        WorkfileDetail$$serializer workfileDetail$$serializer = new WorkfileDetail$$serializer();
        INSTANCE = workfileDetail$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.cccis.cccone.server.infrastructure.domainObjects.workfile.WorkfileDetail", workfileDetail$$serializer, 18);
        pluginGeneratedSerialDescriptor.addElement("itemID", true);
        pluginGeneratedSerialDescriptor.addElement("repairOrderNumber", true);
        pluginGeneratedSerialDescriptor.addElement("estimatorFirstName", true);
        pluginGeneratedSerialDescriptor.addElement("estimatorLastName", true);
        pluginGeneratedSerialDescriptor.addElement("estimatorDisplayName", true);
        pluginGeneratedSerialDescriptor.addElement("ownerFirstName", true);
        pluginGeneratedSerialDescriptor.addElement("ownerLastName", true);
        pluginGeneratedSerialDescriptor.addElement("ownerCompanyName", true);
        pluginGeneratedSerialDescriptor.addElement("vehicleModelName", true);
        pluginGeneratedSerialDescriptor.addElement("vehicleYear", true);
        pluginGeneratedSerialDescriptor.addElement("vehicleMakeCode", true);
        pluginGeneratedSerialDescriptor.addElement("vehicleMakeName", true);
        pluginGeneratedSerialDescriptor.addElement("vehicleVinNumber", true);
        pluginGeneratedSerialDescriptor.addElement("primaryPhotoGuid", false);
        pluginGeneratedSerialDescriptor.addElement("primaryPointOfImpact", false);
        pluginGeneratedSerialDescriptor.addElement("secondaryPointOfImpact", false);
        pluginGeneratedSerialDescriptor.addElement("trimCode", false);
        pluginGeneratedSerialDescriptor.addElement("vehicleTypeCode", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private WorkfileDetail$$serializer() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr = WorkfileDetail.$childSerializers;
        return new KSerializer[]{LongSerializer.INSTANCE, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(ShortSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[14].getValue()), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[15].getValue()), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final WorkfileDetail deserialize(Decoder decoder) {
        String str;
        String str2;
        Short sh;
        String str3;
        PointOfImpact pointOfImpact;
        String str4;
        PointOfImpact pointOfImpact2;
        String str5;
        String str6;
        long j;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        int i;
        String str15;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        Lazy[] lazyArr = WorkfileDetail.$childSerializers;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            long jDecodeLongElement = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 0);
            String str16 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, StringSerializer.INSTANCE, null);
            String str17 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, StringSerializer.INSTANCE, null);
            String str18 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, StringSerializer.INSTANCE, null);
            String str19 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, StringSerializer.INSTANCE, null);
            String str20 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, StringSerializer.INSTANCE, null);
            String str21 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, StringSerializer.INSTANCE, null);
            String str22 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, StringSerializer.INSTANCE, null);
            String str23 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, StringSerializer.INSTANCE, null);
            Short sh2 = (Short) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, ShortSerializer.INSTANCE, null);
            String str24 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 10, StringSerializer.INSTANCE, null);
            String str25 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 11, StringSerializer.INSTANCE, null);
            String str26 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 12, StringSerializer.INSTANCE, null);
            String str27 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 13, StringSerializer.INSTANCE, null);
            PointOfImpact pointOfImpact3 = (PointOfImpact) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 14, (DeserializationStrategy) lazyArr[14].getValue(), null);
            PointOfImpact pointOfImpact4 = (PointOfImpact) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 15, (DeserializationStrategy) lazyArr[15].getValue(), null);
            str4 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 16, StringSerializer.INSTANCE, null);
            str6 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 17, StringSerializer.INSTANCE, null);
            str3 = str24;
            str11 = str20;
            str5 = str27;
            pointOfImpact2 = pointOfImpact4;
            pointOfImpact = pointOfImpact3;
            str12 = str17;
            str10 = str22;
            str7 = str21;
            str9 = str23;
            str13 = str18;
            str = str19;
            sh = sh2;
            j = jDecodeLongElement;
            str2 = str25;
            str8 = str26;
            i = 262143;
            str14 = str16;
        } else {
            boolean z = true;
            String str28 = null;
            String str29 = null;
            String str30 = null;
            String str31 = null;
            String str32 = null;
            Short sh3 = null;
            String str33 = null;
            String str34 = null;
            String str35 = null;
            str = null;
            String str36 = null;
            String str37 = null;
            PointOfImpact pointOfImpact5 = null;
            PointOfImpact pointOfImpact6 = null;
            String str38 = null;
            String str39 = null;
            long jDecodeLongElement2 = 0;
            int i2 = 0;
            String str40 = null;
            while (z) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        str38 = str38;
                        str28 = str28;
                        str15 = str39;
                        z = false;
                        str39 = str15;
                        str28 = str28;
                        str38 = str38;
                        break;
                    case 0:
                        str15 = str39;
                        jDecodeLongElement2 = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 0);
                        i2 |= 1;
                        str40 = str40;
                        str39 = str15;
                        str28 = str28;
                        str38 = str38;
                        break;
                    case 1:
                        str15 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, StringSerializer.INSTANCE, str39);
                        i2 |= 2;
                        str40 = str40;
                        str39 = str15;
                        str28 = str28;
                        str38 = str38;
                        break;
                    case 2:
                        str38 = str38;
                        str40 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, StringSerializer.INSTANCE, str40);
                        i2 |= 4;
                        str37 = str37;
                        str28 = str28;
                        str38 = str38;
                        break;
                    case 3:
                        str38 = str38;
                        str30 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, StringSerializer.INSTANCE, str30);
                        i2 |= 8;
                        str28 = str28;
                        str40 = str40;
                        str38 = str38;
                        break;
                    case 4:
                        str38 = str38;
                        str = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, StringSerializer.INSTANCE, str);
                        i2 |= 16;
                        str28 = str28;
                        str40 = str40;
                        str38 = str38;
                        break;
                    case 5:
                        str38 = str38;
                        str35 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, StringSerializer.INSTANCE, str35);
                        i2 |= 32;
                        str28 = str28;
                        str40 = str40;
                        str38 = str38;
                        break;
                    case 6:
                        str38 = str38;
                        str29 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, StringSerializer.INSTANCE, str29);
                        i2 |= 64;
                        str28 = str28;
                        str40 = str40;
                        str38 = str38;
                        break;
                    case 7:
                        str38 = str38;
                        str34 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, StringSerializer.INSTANCE, str34);
                        i2 |= 128;
                        str28 = str28;
                        str40 = str40;
                        str38 = str38;
                        break;
                    case 8:
                        str38 = str38;
                        str33 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, StringSerializer.INSTANCE, str33);
                        i2 |= 256;
                        str28 = str28;
                        str40 = str40;
                        str38 = str38;
                        break;
                    case 9:
                        str38 = str38;
                        sh3 = (Short) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, ShortSerializer.INSTANCE, sh3);
                        i2 |= 512;
                        str28 = str28;
                        str40 = str40;
                        str38 = str38;
                        break;
                    case 10:
                        str38 = str38;
                        str36 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 10, StringSerializer.INSTANCE, str36);
                        i2 |= 1024;
                        str28 = str28;
                        str40 = str40;
                        str38 = str38;
                        break;
                    case 11:
                        str38 = str38;
                        str32 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 11, StringSerializer.INSTANCE, str32);
                        i2 |= 2048;
                        str28 = str28;
                        str40 = str40;
                        str38 = str38;
                        break;
                    case 12:
                        str38 = str38;
                        str31 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 12, StringSerializer.INSTANCE, str31);
                        i2 |= 4096;
                        str28 = str28;
                        str40 = str40;
                        str38 = str38;
                        break;
                    case 13:
                        str38 = str38;
                        str37 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 13, StringSerializer.INSTANCE, str37);
                        i2 |= 8192;
                        pointOfImpact5 = pointOfImpact5;
                        str28 = str28;
                        str40 = str40;
                        str38 = str38;
                        break;
                    case 14:
                        str38 = str38;
                        pointOfImpact5 = (PointOfImpact) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 14, (DeserializationStrategy) lazyArr[14].getValue(), pointOfImpact5);
                        i2 |= 16384;
                        pointOfImpact6 = pointOfImpact6;
                        str28 = str28;
                        str40 = str40;
                        str38 = str38;
                        break;
                    case 15:
                        str38 = str38;
                        pointOfImpact6 = (PointOfImpact) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 15, (DeserializationStrategy) lazyArr[15].getValue(), pointOfImpact6);
                        i2 |= 32768;
                        str28 = str28;
                        str40 = str40;
                        str38 = str38;
                        break;
                    case 16:
                        i2 |= 65536;
                        str28 = str28;
                        str38 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 16, StringSerializer.INSTANCE, str38);
                        str40 = str40;
                        break;
                    case 17:
                        str28 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 17, StringSerializer.INSTANCE, str28);
                        i2 |= 131072;
                        str40 = str40;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            String str41 = str38;
            str2 = str32;
            sh = sh3;
            str3 = str36;
            pointOfImpact = pointOfImpact5;
            str4 = str41;
            pointOfImpact2 = pointOfImpact6;
            str5 = str37;
            str6 = str28;
            j = jDecodeLongElement2;
            str7 = str29;
            str8 = str31;
            str9 = str33;
            str10 = str34;
            str11 = str35;
            str12 = str40;
            str13 = str30;
            str14 = str39;
            i = i2;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new WorkfileDetail(i, j, str14, str12, str13, str, str11, str7, str10, str9, sh, str3, str2, str8, str5, pointOfImpact, pointOfImpact2, str4, str6, null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, WorkfileDetail value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        WorkfileDetail.write$Self$domainObjects(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
