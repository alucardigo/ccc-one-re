package com.cccis.cccone.rfmobilex.workfilecommon;

import com.cccis.cccone.domainObjects.rfcloud.claim.Claim;
import com.cccis.cccone.domainObjects.rfcloud.claim.Claim$$serializer;
import com.cccis.cccone.domainObjects.rfcloud.vehicle.Vehicle;
import com.cccis.cccone.domainObjects.rfcloud.vehicle.Vehicle$$serializer;
import com.cccis.cccone.domainObjects.rfcloud.workfile.WorkfileContact;
import com.cccis.cccone.domainObjects.rfcloud.workfile.WorkfileContact$$serializer;
import java.util.List;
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
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: SharedWorkfileModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0086\u0080\u0004¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0080\u0004J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0086\u0080\u0004R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/cccis/cccone/rfmobilex/workfilecommon/SharedWorkfileModel.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/cccis/cccone/rfmobilex/workfilecommon/SharedWorkfileModel;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "workfileCommon"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class SharedWorkfileModel$$serializer implements GeneratedSerializer<SharedWorkfileModel> {
    public static final SharedWorkfileModel$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        SharedWorkfileModel$$serializer sharedWorkfileModel$$serializer = new SharedWorkfileModel$$serializer();
        INSTANCE = sharedWorkfileModel$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.cccis.cccone.rfmobilex.workfilecommon.SharedWorkfileModel", sharedWorkfileModel$$serializer, 13);
        pluginGeneratedSerialDescriptor.addElement("workfileId", false);
        pluginGeneratedSerialDescriptor.addElement("repairOrderNumber", true);
        pluginGeneratedSerialDescriptor.addElement("isNative", false);
        pluginGeneratedSerialDescriptor.addElement("vehicle", true);
        pluginGeneratedSerialDescriptor.addElement("primaryContact", false);
        pluginGeneratedSerialDescriptor.addElement("contacts", false);
        pluginGeneratedSerialDescriptor.addElement("primaryPhotoGuid", true);
        pluginGeneratedSerialDescriptor.addElement("claimInfo", true);
        pluginGeneratedSerialDescriptor.addElement("attachments", true);
        pluginGeneratedSerialDescriptor.addElement("repairPhases", true);
        pluginGeneratedSerialDescriptor.addElement("sopPhases", true);
        pluginGeneratedSerialDescriptor.addElement("isCarwiseEnabled", true);
        pluginGeneratedSerialDescriptor.addElement("isCommunicating", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private SharedWorkfileModel$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr = SharedWorkfileModel.$childSerializers;
        return new KSerializer[]{LongSerializer.INSTANCE, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BooleanSerializer.INSTANCE, BuiltinSerializersKt.getNullable(Vehicle$$serializer.INSTANCE), WorkfileContact$$serializer.INSTANCE, lazyArr[5].getValue(), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(Claim$$serializer.INSTANCE), lazyArr[8].getValue(), lazyArr[9].getValue(), lazyArr[10].getValue(), BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final SharedWorkfileModel deserialize(Decoder decoder) {
        WorkfileContact workfileContact;
        int i;
        List list;
        String str;
        Vehicle vehicle;
        List list2;
        long j;
        boolean zDecodeBooleanElement;
        boolean z;
        boolean zDecodeBooleanElement2;
        String str2;
        Claim claim;
        List list3;
        List list4;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        Lazy[] lazyArr = SharedWorkfileModel.$childSerializers;
        int i2 = 9;
        int i3 = 8;
        String str3 = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            long jDecodeLongElement = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 0);
            String str4 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, StringSerializer.INSTANCE, null);
            boolean zDecodeBooleanElement3 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 2);
            Vehicle vehicle2 = (Vehicle) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, Vehicle$$serializer.INSTANCE, null);
            WorkfileContact workfileContact2 = (WorkfileContact) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 4, WorkfileContact$$serializer.INSTANCE, null);
            List list5 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 5, (DeserializationStrategy) lazyArr[5].getValue(), null);
            String str5 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, StringSerializer.INSTANCE, null);
            Claim claim2 = (Claim) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, Claim$$serializer.INSTANCE, null);
            List list6 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 8, (DeserializationStrategy) lazyArr[8].getValue(), null);
            List list7 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 9, (DeserializationStrategy) lazyArr[9].getValue(), null);
            i = 8191;
            list = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 10, (DeserializationStrategy) lazyArr[10].getValue(), null);
            j = jDecodeLongElement;
            zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 11);
            claim = claim2;
            str = str5;
            vehicle = vehicle2;
            workfileContact = workfileContact2;
            z = zDecodeBooleanElement3;
            str2 = str4;
            list4 = list7;
            list2 = list5;
            list3 = list6;
            zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 12);
        } else {
            int i4 = 12;
            long jDecodeLongElement2 = 0;
            int i5 = 0;
            boolean zDecodeBooleanElement4 = false;
            boolean zDecodeBooleanElement5 = false;
            boolean zDecodeBooleanElement6 = false;
            WorkfileContact workfileContact3 = null;
            List list8 = null;
            Claim claim3 = null;
            List list9 = null;
            String str6 = null;
            Vehicle vehicle3 = null;
            int i6 = 5;
            boolean z2 = true;
            List list10 = null;
            List list11 = null;
            while (z2) {
                int i7 = i3;
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z2 = false;
                        i4 = 12;
                        i3 = 8;
                        i6 = 5;
                        break;
                    case 0:
                        jDecodeLongElement2 = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 0);
                        i5 |= 1;
                        i4 = 12;
                        i2 = 9;
                        i3 = 8;
                        i6 = 5;
                        break;
                    case 1:
                        str3 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, StringSerializer.INSTANCE, str3);
                        i5 |= 2;
                        i4 = 12;
                        i2 = 9;
                        i3 = 8;
                        i6 = 5;
                        break;
                    case 2:
                        zDecodeBooleanElement5 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 2);
                        i5 |= 4;
                        i4 = 12;
                        i3 = 8;
                        i6 = 5;
                        break;
                    case 3:
                        vehicle3 = (Vehicle) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, Vehicle$$serializer.INSTANCE, vehicle3);
                        i5 |= 8;
                        i4 = 12;
                        i3 = 8;
                        i6 = 5;
                        break;
                    case 4:
                        workfileContact3 = (WorkfileContact) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 4, WorkfileContact$$serializer.INSTANCE, workfileContact3);
                        i5 |= 16;
                        i4 = 12;
                        i3 = 8;
                        i6 = 5;
                        break;
                    case 5:
                        list11 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i6, (DeserializationStrategy) lazyArr[i6].getValue(), list11);
                        i5 |= 32;
                        i4 = 12;
                        i3 = 8;
                        break;
                    case 6:
                        str6 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, StringSerializer.INSTANCE, str6);
                        i5 |= 64;
                        i4 = 12;
                        i3 = 8;
                        break;
                    case 7:
                        claim3 = (Claim) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, Claim$$serializer.INSTANCE, claim3);
                        i5 |= 128;
                        i4 = 12;
                        i3 = 8;
                        break;
                    case 8:
                        list9 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i7, (DeserializationStrategy) lazyArr[i7].getValue(), list9);
                        i5 |= 256;
                        i3 = i7;
                        i4 = 12;
                        break;
                    case 9:
                        list10 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i2, (DeserializationStrategy) lazyArr[i2].getValue(), list10);
                        i5 |= 512;
                        i3 = i7;
                        i4 = 12;
                        break;
                    case 10:
                        list8 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 10, (DeserializationStrategy) lazyArr[10].getValue(), list8);
                        i5 |= 1024;
                        i3 = i7;
                        i4 = 12;
                        break;
                    case 11:
                        zDecodeBooleanElement4 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 11);
                        i5 |= 2048;
                        i3 = i7;
                        break;
                    case 12:
                        zDecodeBooleanElement6 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, i4);
                        i5 |= 4096;
                        i3 = i7;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            workfileContact = workfileContact3;
            i = i5;
            list = list8;
            str = str6;
            vehicle = vehicle3;
            list2 = list11;
            j = jDecodeLongElement2;
            zDecodeBooleanElement = zDecodeBooleanElement4;
            z = zDecodeBooleanElement5;
            zDecodeBooleanElement2 = zDecodeBooleanElement6;
            str2 = str3;
            claim = claim3;
            list3 = list9;
            list4 = list10;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new SharedWorkfileModel(i, j, str2, z, vehicle, workfileContact, list2, str, claim, list3, list4, list, zDecodeBooleanElement, zDecodeBooleanElement2, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, SharedWorkfileModel value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        SharedWorkfileModel.write$Self$workfileCommon(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
