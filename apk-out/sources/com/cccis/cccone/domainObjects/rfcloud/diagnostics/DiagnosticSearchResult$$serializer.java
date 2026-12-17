package com.cccis.cccone.domainObjects.rfcloud.diagnostics;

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
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: DiagnosticSearchResult.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0086\u0080\u0004¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0080\u0004J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0086\u0080\u0004R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticSearchResult.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticSearchResult;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class DiagnosticSearchResult$$serializer implements GeneratedSerializer<DiagnosticSearchResult> {
    public static final DiagnosticSearchResult$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        DiagnosticSearchResult$$serializer diagnosticSearchResult$$serializer = new DiagnosticSearchResult$$serializer();
        INSTANCE = diagnosticSearchResult$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.cccis.cccone.domainObjects.rfcloud.diagnostics.DiagnosticSearchResult", diagnosticSearchResult$$serializer, 14);
        pluginGeneratedSerialDescriptor.addElement("id", true);
        pluginGeneratedSerialDescriptor.addElement("ownerLastName", true);
        pluginGeneratedSerialDescriptor.addElement("ownerCompanyName", true);
        pluginGeneratedSerialDescriptor.addElement("primaryPhotoGuid", true);
        pluginGeneratedSerialDescriptor.addElement("repairOrderNumber", true);
        pluginGeneratedSerialDescriptor.addElement("createdDateTime", true);
        pluginGeneratedSerialDescriptor.addElement("vehicleVin", true);
        pluginGeneratedSerialDescriptor.addElement("vehicleMake", true);
        pluginGeneratedSerialDescriptor.addElement("vehicleModel", true);
        pluginGeneratedSerialDescriptor.addElement("vehicleYear", true);
        pluginGeneratedSerialDescriptor.addElement("serviceWriterDisplayName", true);
        pluginGeneratedSerialDescriptor.addElement("serviceWriterWorkerId", true);
        pluginGeneratedSerialDescriptor.addElement("scanType", true);
        pluginGeneratedSerialDescriptor.addElement("scanPhase", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private DiagnosticSearchResult$$serializer() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        return new KSerializer[]{BuiltinSerializersKt.getNullable(IntSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable((KSerializer) DiagnosticSearchResult.$childSerializers[5].getValue()), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(IntSerializer.INSTANCE), BuiltinSerializersKt.getNullable(ScanTypeSerializer.INSTANCE), BuiltinSerializersKt.getNullable(ScanPhaseSerializer.INSTANCE)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final DiagnosticSearchResult deserialize(Decoder decoder) {
        LocalDateTime localDateTime;
        Integer num;
        String str;
        String str2;
        ScanType scanType;
        ScanPhase scanPhase;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        int i;
        Integer num2;
        ScanType scanType2;
        String str10;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        Lazy[] lazyArr = DiagnosticSearchResult.$childSerializers;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            Integer num3 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, IntSerializer.INSTANCE, null);
            String str11 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, StringSerializer.INSTANCE, null);
            String str12 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, StringSerializer.INSTANCE, null);
            str6 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, StringSerializer.INSTANCE, null);
            String str13 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, StringSerializer.INSTANCE, null);
            LocalDateTime localDateTime2 = (LocalDateTime) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, (DeserializationStrategy) lazyArr[5].getValue(), null);
            String str14 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, StringSerializer.INSTANCE, null);
            String str15 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, StringSerializer.INSTANCE, null);
            String str16 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, StringSerializer.INSTANCE, null);
            String str17 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, StringSerializer.INSTANCE, null);
            String str18 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 10, StringSerializer.INSTANCE, null);
            Integer num4 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 11, IntSerializer.INSTANCE, null);
            str = str16;
            str5 = str13;
            localDateTime = localDateTime2;
            scanType = (ScanType) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 12, ScanTypeSerializer.INSTANCE, null);
            scanPhase = (ScanPhase) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 13, ScanPhaseSerializer.INSTANCE, null);
            str3 = str18;
            str4 = str17;
            str8 = str15;
            num = num4;
            str2 = str11;
            str7 = str14;
            str9 = str12;
            num2 = num3;
            i = 16383;
        } else {
            boolean z = true;
            ScanPhase scanPhase2 = null;
            String str19 = null;
            Integer num5 = null;
            String str20 = null;
            String str21 = null;
            String str22 = null;
            String str23 = null;
            String str24 = null;
            localDateTime = null;
            String str25 = null;
            Integer num6 = null;
            ScanType scanType3 = null;
            int i2 = 5;
            int i3 = 0;
            String str26 = null;
            String str27 = null;
            while (z) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        scanType2 = scanType3;
                        scanPhase2 = scanPhase2;
                        num6 = num6;
                        str26 = str26;
                        z = false;
                        scanPhase2 = scanPhase2;
                        i2 = 5;
                        scanType3 = scanType2;
                        break;
                    case 0:
                        scanType2 = scanType3;
                        i3 |= 1;
                        str10 = str26;
                        num6 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, IntSerializer.INSTANCE, num6);
                        str26 = str10;
                        scanPhase2 = scanPhase2;
                        i2 = 5;
                        scanType3 = scanType2;
                        break;
                    case 1:
                        scanType2 = scanType3;
                        str10 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, StringSerializer.INSTANCE, str26);
                        i3 |= 2;
                        str26 = str10;
                        scanPhase2 = scanPhase2;
                        i2 = 5;
                        scanType3 = scanType2;
                        break;
                    case 2:
                        str19 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, StringSerializer.INSTANCE, str19);
                        i3 |= 4;
                        i2 = 5;
                        scanType3 = scanType3;
                        str26 = str26;
                        break;
                    case 3:
                        str25 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, StringSerializer.INSTANCE, str25);
                        i3 |= 8;
                        i2 = 5;
                        scanType3 = scanType3;
                        str26 = str26;
                        break;
                    case 4:
                        str23 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, StringSerializer.INSTANCE, str23);
                        i3 |= 16;
                        i2 = 5;
                        scanType3 = scanType3;
                        str26 = str26;
                        break;
                    case 5:
                        scanType3 = scanType3;
                        localDateTime = (LocalDateTime) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i2, (DeserializationStrategy) lazyArr[i2].getValue(), localDateTime);
                        i3 |= 32;
                        scanType3 = scanType3;
                        str26 = str26;
                        break;
                    case 6:
                        scanType3 = scanType3;
                        str27 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, StringSerializer.INSTANCE, str27);
                        i3 |= 64;
                        scanType3 = scanType3;
                        str26 = str26;
                        break;
                    case 7:
                        scanType3 = scanType3;
                        str22 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, StringSerializer.INSTANCE, str22);
                        i3 |= 128;
                        scanType3 = scanType3;
                        str26 = str26;
                        break;
                    case 8:
                        scanType3 = scanType3;
                        str21 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, StringSerializer.INSTANCE, str21);
                        i3 |= 256;
                        scanType3 = scanType3;
                        str26 = str26;
                        break;
                    case 9:
                        scanType3 = scanType3;
                        str24 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, StringSerializer.INSTANCE, str24);
                        i3 |= 512;
                        scanType3 = scanType3;
                        str26 = str26;
                        break;
                    case 10:
                        scanType3 = scanType3;
                        str20 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 10, StringSerializer.INSTANCE, str20);
                        i3 |= 1024;
                        scanType3 = scanType3;
                        str26 = str26;
                        break;
                    case 11:
                        scanType3 = scanType3;
                        num5 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 11, IntSerializer.INSTANCE, num5);
                        i3 |= 2048;
                        scanType3 = scanType3;
                        str26 = str26;
                        break;
                    case 12:
                        scanType3 = (ScanType) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 12, ScanTypeSerializer.INSTANCE, scanType3);
                        i3 |= 4096;
                        scanType3 = scanType3;
                        str26 = str26;
                        break;
                    case 13:
                        str26 = str26;
                        scanPhase2 = (ScanPhase) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 13, ScanPhaseSerializer.INSTANCE, scanPhase2);
                        i3 |= 8192;
                        str26 = str26;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            Integer num7 = num6;
            num = num5;
            str = str21;
            str2 = str26;
            scanType = scanType3;
            scanPhase = scanPhase2;
            str3 = str20;
            str4 = str24;
            str5 = str23;
            str6 = str25;
            str7 = str27;
            str8 = str22;
            str9 = str19;
            i = i3;
            num2 = num7;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new DiagnosticSearchResult(i, num2, str2, str9, str6, str5, localDateTime, str7, str8, str, str4, str3, num, scanType, scanPhase, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, DiagnosticSearchResult value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        DiagnosticSearchResult.write$Self$domainObjects(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
