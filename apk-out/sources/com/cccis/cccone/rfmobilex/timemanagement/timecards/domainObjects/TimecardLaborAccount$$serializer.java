package com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects;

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
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: TimecardLaborAccount.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0086\u0080\u0004¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0080\u0004J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0086\u0080\u0004R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardLaborAccount.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardLaborAccount;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class TimecardLaborAccount$$serializer implements GeneratedSerializer<TimecardLaborAccount> {
    public static final TimecardLaborAccount$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        TimecardLaborAccount$$serializer timecardLaborAccount$$serializer = new TimecardLaborAccount$$serializer();
        INSTANCE = timecardLaborAccount$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardLaborAccount", timecardLaborAccount$$serializer, 10);
        pluginGeneratedSerialDescriptor.addElement("id", true);
        pluginGeneratedSerialDescriptor.addElement("name", false);
        pluginGeneratedSerialDescriptor.addElement("sequence", true);
        pluginGeneratedSerialDescriptor.addElement("isActive", false);
        pluginGeneratedSerialDescriptor.addElement("accountType", false);
        pluginGeneratedSerialDescriptor.addElement("accountTypeDefinitionName", false);
        pluginGeneratedSerialDescriptor.addElement("laborType", false);
        pluginGeneratedSerialDescriptor.addElement("isCustom", false);
        pluginGeneratedSerialDescriptor.addElement("grossProfitGoalPercent", false);
        pluginGeneratedSerialDescriptor.addElement("accountDefinitionId", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private TimecardLaborAccount$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr = TimecardLaborAccount.$childSerializers;
        return new KSerializer[]{BuiltinSerializersKt.getNullable(IntSerializer.INSTANCE), StringSerializer.INSTANCE, BuiltinSerializersKt.getNullable(IntSerializer.INSTANCE), BooleanSerializer.INSTANCE, lazyArr[4].getValue(), StringSerializer.INSTANCE, lazyArr[6].getValue(), BooleanSerializer.INSTANCE, DoubleSerializer.INSTANCE, IntSerializer.INSTANCE};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final TimecardLaborAccount deserialize(Decoder decoder) {
        int iDecodeIntElement;
        TimecardLaborType timecardLaborType;
        TimecardAccountType timecardAccountType;
        double d;
        Integer num;
        boolean z;
        String str;
        String str2;
        boolean z2;
        Integer num2;
        int i;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        Lazy[] lazyArr = TimecardLaborAccount.$childSerializers;
        int i2 = 9;
        int i3 = 7;
        int i4 = 5;
        int i5 = 4;
        int i6 = 0;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            Integer num3 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, IntSerializer.INSTANCE, null);
            String strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 1);
            Integer num4 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, IntSerializer.INSTANCE, null);
            boolean zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 3);
            TimecardAccountType timecardAccountType2 = (TimecardAccountType) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 4, (DeserializationStrategy) lazyArr[4].getValue(), null);
            String strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 5);
            TimecardLaborType timecardLaborType2 = (TimecardLaborType) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 6, (DeserializationStrategy) lazyArr[6].getValue(), null);
            boolean zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 7);
            double dDecodeDoubleElement = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 8);
            timecardLaborType = timecardLaborType2;
            iDecodeIntElement = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 9);
            z2 = zDecodeBooleanElement2;
            str2 = strDecodeStringElement2;
            z = zDecodeBooleanElement;
            num = num4;
            timecardAccountType = timecardAccountType2;
            str = strDecodeStringElement;
            d = dDecodeDoubleElement;
            num2 = num3;
            i6 = 1023;
        } else {
            boolean z3 = true;
            int iDecodeIntElement2 = 0;
            TimecardLaborType timecardLaborType3 = null;
            TimecardAccountType timecardAccountType3 = null;
            Integer num5 = null;
            Integer num6 = null;
            String strDecodeStringElement3 = null;
            String strDecodeStringElement4 = null;
            double dDecodeDoubleElement2 = 0.0d;
            boolean zDecodeBooleanElement3 = false;
            boolean zDecodeBooleanElement4 = false;
            while (z3) {
                int i7 = i5;
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z3 = false;
                        i3 = 7;
                        i4 = 5;
                        i5 = 4;
                        break;
                    case 0:
                        num6 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, IntSerializer.INSTANCE, num6);
                        i6 |= 1;
                        i2 = 9;
                        i3 = 7;
                        i4 = 5;
                        i5 = 4;
                        break;
                    case 1:
                        strDecodeStringElement3 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 1);
                        i6 |= 2;
                        i2 = 9;
                        i3 = 7;
                        i5 = 4;
                        break;
                    case 2:
                        num5 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, IntSerializer.INSTANCE, num5);
                        i6 |= 4;
                        i2 = 9;
                        i3 = 7;
                        i5 = 4;
                        break;
                    case 3:
                        i = i7;
                        zDecodeBooleanElement4 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 3);
                        i6 |= 8;
                        i5 = i;
                        i2 = 9;
                        break;
                    case 4:
                        i = i7;
                        timecardAccountType3 = (TimecardAccountType) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i, (DeserializationStrategy) lazyArr[i7].getValue(), timecardAccountType3);
                        i6 |= 16;
                        i5 = i;
                        i2 = 9;
                        break;
                    case 5:
                        strDecodeStringElement4 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, i4);
                        i6 |= 32;
                        i5 = i7;
                        break;
                    case 6:
                        timecardLaborType3 = (TimecardLaborType) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 6, (DeserializationStrategy) lazyArr[6].getValue(), timecardLaborType3);
                        i6 |= 64;
                        i5 = i7;
                        break;
                    case 7:
                        zDecodeBooleanElement3 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, i3);
                        i6 |= 128;
                        i5 = i7;
                        break;
                    case 8:
                        dDecodeDoubleElement2 = compositeDecoderBeginStructure.decodeDoubleElement(serialDescriptor, 8);
                        i6 |= 256;
                        i5 = i7;
                        break;
                    case 9:
                        iDecodeIntElement2 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, i2);
                        i6 |= 512;
                        i5 = i7;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            Integer num7 = num6;
            iDecodeIntElement = iDecodeIntElement2;
            timecardLaborType = timecardLaborType3;
            timecardAccountType = timecardAccountType3;
            d = dDecodeDoubleElement2;
            num = num5;
            z = zDecodeBooleanElement4;
            str = strDecodeStringElement3;
            str2 = strDecodeStringElement4;
            z2 = zDecodeBooleanElement3;
            num2 = num7;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new TimecardLaborAccount(i6, num2, str, num, z, timecardAccountType, str2, timecardLaborType, z2, d, iDecodeIntElement, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, TimecardLaborAccount value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        TimecardLaborAccount.write$Self$timemanagement(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
