package com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType;

import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.PunchProcessType;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.DropDownFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldProperty;
import io.ktor.http.LinkHeader;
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
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: SelectPunchTypeModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0086\u0080\u0004¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0080\u0004J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0086\u0080\u0004R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/SelectPunchTypeModel.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/SelectPunchTypeModel;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class SelectPunchTypeModel$$serializer implements GeneratedSerializer<SelectPunchTypeModel> {
    public static final SelectPunchTypeModel$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        SelectPunchTypeModel$$serializer selectPunchTypeModel$$serializer = new SelectPunchTypeModel$$serializer();
        INSTANCE = selectPunchTypeModel$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.SelectPunchTypeModel", selectPunchTypeModel$$serializer, 15);
        pluginGeneratedSerialDescriptor.addElement("timecardId", true);
        pluginGeneratedSerialDescriptor.addElement("process", false);
        pluginGeneratedSerialDescriptor.addElement(LinkHeader.Parameters.Title, true);
        pluginGeneratedSerialDescriptor.addElement("buttonTitle", true);
        pluginGeneratedSerialDescriptor.addElement("punchTypeItems", true);
        pluginGeneratedSerialDescriptor.addElement("punchTypeNote", false);
        pluginGeneratedSerialDescriptor.addElement("repairFacilityId", false);
        pluginGeneratedSerialDescriptor.addElement("selectedPunchItem", true);
        pluginGeneratedSerialDescriptor.addElement("notes", false);
        pluginGeneratedSerialDescriptor.addElement("isButtonEnabled", true);
        pluginGeneratedSerialDescriptor.addElement("multipleRoAndTeamClockingEnabled", true);
        pluginGeneratedSerialDescriptor.addElement("repairOrders", true);
        pluginGeneratedSerialDescriptor.addElement("teams", true);
        pluginGeneratedSerialDescriptor.addElement("isRepairOrderEligible", true);
        pluginGeneratedSerialDescriptor.addElement("lastPunchRepairOrderIds", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private SelectPunchTypeModel$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr = SelectPunchTypeModel.$childSerializers;
        return new KSerializer[]{BuiltinSerializersKt.getNullable(LongSerializer.INSTANCE), lazyArr[1].getValue(), StringSerializer.INSTANCE, StringSerializer.INSTANCE, lazyArr[4].getValue(), lazyArr[5].getValue(), IntSerializer.INSTANCE, BuiltinSerializersKt.getNullable(PunchTypeItem$$serializer.INSTANCE), lazyArr[8].getValue(), BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, lazyArr[11].getValue(), lazyArr[12].getValue(), BooleanSerializer.INSTANCE, lazyArr[14].getValue()};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final SelectPunchTypeModel deserialize(Decoder decoder) {
        boolean zDecodeBooleanElement;
        int i;
        boolean z;
        List list;
        List list2;
        PunchTypeItem punchTypeItem;
        FormFieldProperty formFieldProperty;
        Long l;
        boolean z2;
        List list3;
        int i2;
        String str;
        String str2;
        List list4;
        PunchProcessType punchProcessType;
        DropDownFieldProperty dropDownFieldProperty;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        Lazy[] lazyArr = SelectPunchTypeModel.$childSerializers;
        int i3 = 10;
        int i4 = 9;
        int i5 = 8;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            Long l2 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, LongSerializer.INSTANCE, null);
            PunchProcessType punchProcessType2 = (PunchProcessType) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 1, (DeserializationStrategy) lazyArr[1].getValue(), null);
            String strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 2);
            String strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 3);
            List list5 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 4, (DeserializationStrategy) lazyArr[4].getValue(), null);
            DropDownFieldProperty dropDownFieldProperty2 = (DropDownFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 5, (DeserializationStrategy) lazyArr[5].getValue(), null);
            int iDecodeIntElement = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 6);
            PunchTypeItem punchTypeItem2 = (PunchTypeItem) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, PunchTypeItem$$serializer.INSTANCE, null);
            FormFieldProperty formFieldProperty2 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 8, (DeserializationStrategy) lazyArr[8].getValue(), null);
            boolean zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 9);
            boolean zDecodeBooleanElement3 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 10);
            List list6 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 11, (DeserializationStrategy) lazyArr[11].getValue(), null);
            List list7 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 12, (DeserializationStrategy) lazyArr[12].getValue(), null);
            boolean zDecodeBooleanElement4 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 13);
            list2 = list7;
            list = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 14, (DeserializationStrategy) lazyArr[14].getValue(), null);
            l = l2;
            punchProcessType = punchProcessType2;
            z = zDecodeBooleanElement3;
            z2 = zDecodeBooleanElement2;
            punchTypeItem = punchTypeItem2;
            i2 = iDecodeIntElement;
            str2 = strDecodeStringElement2;
            str = strDecodeStringElement;
            list4 = list5;
            formFieldProperty = formFieldProperty2;
            zDecodeBooleanElement = zDecodeBooleanElement4;
            dropDownFieldProperty = dropDownFieldProperty2;
            list3 = list6;
            i = 32767;
        } else {
            int i6 = 0;
            int i7 = 14;
            boolean zDecodeBooleanElement5 = false;
            int iDecodeIntElement2 = 0;
            zDecodeBooleanElement = false;
            int i8 = 1;
            boolean z3 = true;
            int i9 = 4;
            List list8 = null;
            List list9 = null;
            List list10 = null;
            PunchTypeItem punchTypeItem3 = null;
            DropDownFieldProperty dropDownFieldProperty3 = null;
            FormFieldProperty formFieldProperty3 = null;
            Long l3 = null;
            PunchProcessType punchProcessType3 = null;
            String strDecodeStringElement3 = null;
            String strDecodeStringElement4 = null;
            int i10 = 5;
            boolean zDecodeBooleanElement6 = false;
            List list11 = null;
            while (z3) {
                int i11 = i5;
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z3 = false;
                        i4 = 9;
                        i7 = 14;
                        i5 = 8;
                        i8 = 1;
                        i9 = 4;
                        i10 = 5;
                        break;
                    case 0:
                        l3 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, LongSerializer.INSTANCE, l3);
                        i6 |= 1;
                        i3 = 10;
                        i4 = 9;
                        i7 = 14;
                        i5 = 8;
                        i8 = 1;
                        i9 = 4;
                        i10 = 5;
                        break;
                    case 1:
                        PunchProcessType punchProcessType4 = (PunchProcessType) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i8, (DeserializationStrategy) lazyArr[i8].getValue(), punchProcessType3);
                        i6 |= 2;
                        punchProcessType3 = punchProcessType4;
                        i3 = 10;
                        i4 = 9;
                        i7 = 14;
                        i5 = 8;
                        i9 = 4;
                        i10 = 5;
                        break;
                    case 2:
                        strDecodeStringElement3 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 2);
                        i6 |= 4;
                        i3 = 10;
                        i4 = 9;
                        i7 = 14;
                        i5 = 8;
                        i10 = 5;
                        break;
                    case 3:
                        strDecodeStringElement4 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 3);
                        i6 |= 8;
                        i3 = 10;
                        i4 = 9;
                        i7 = 14;
                        i5 = 8;
                        i10 = 5;
                        break;
                    case 4:
                        list8 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i9, (DeserializationStrategy) lazyArr[i9].getValue(), list8);
                        i6 |= 16;
                        i3 = 10;
                        i4 = 9;
                        i7 = 14;
                        i5 = 8;
                        i10 = 5;
                        break;
                    case 5:
                        dropDownFieldProperty3 = (DropDownFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i10, (DeserializationStrategy) lazyArr[i10].getValue(), dropDownFieldProperty3);
                        i6 |= 32;
                        i3 = 10;
                        i4 = 9;
                        i7 = 14;
                        i5 = 8;
                        break;
                    case 6:
                        iDecodeIntElement2 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 6);
                        i6 |= 64;
                        i3 = 10;
                        i7 = 14;
                        i5 = 8;
                        break;
                    case 7:
                        punchTypeItem3 = (PunchTypeItem) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, PunchTypeItem$$serializer.INSTANCE, punchTypeItem3);
                        i6 |= 128;
                        i3 = 10;
                        i7 = 14;
                        i5 = 8;
                        break;
                    case 8:
                        formFieldProperty3 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i11, (DeserializationStrategy) lazyArr[i11].getValue(), formFieldProperty3);
                        i6 |= 256;
                        i5 = i11;
                        i3 = 10;
                        i7 = 14;
                        break;
                    case 9:
                        zDecodeBooleanElement6 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, i4);
                        i6 |= 512;
                        i5 = i11;
                        i7 = 14;
                        break;
                    case 10:
                        zDecodeBooleanElement5 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, i3);
                        i6 |= 1024;
                        i5 = i11;
                        i7 = 14;
                        break;
                    case 11:
                        list11 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 11, (DeserializationStrategy) lazyArr[11].getValue(), list11);
                        i6 |= 2048;
                        i5 = i11;
                        i7 = 14;
                        break;
                    case 12:
                        list10 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 12, (DeserializationStrategy) lazyArr[12].getValue(), list10);
                        i6 |= 4096;
                        i5 = i11;
                        i7 = 14;
                        break;
                    case 13:
                        zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 13);
                        i6 |= 8192;
                        i5 = i11;
                        break;
                    case 14:
                        list9 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i7, (DeserializationStrategy) lazyArr[i7].getValue(), list9);
                        i6 |= 16384;
                        i5 = i11;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            PunchProcessType punchProcessType5 = punchProcessType3;
            i = i6;
            z = zDecodeBooleanElement5;
            list = list9;
            list2 = list10;
            punchTypeItem = punchTypeItem3;
            formFieldProperty = formFieldProperty3;
            l = l3;
            z2 = zDecodeBooleanElement6;
            list3 = list11;
            i2 = iDecodeIntElement2;
            str = strDecodeStringElement3;
            str2 = strDecodeStringElement4;
            list4 = list8;
            punchProcessType = punchProcessType5;
            dropDownFieldProperty = dropDownFieldProperty3;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new SelectPunchTypeModel(i, l, punchProcessType, str, str2, list4, dropDownFieldProperty, i2, punchTypeItem, formFieldProperty, z2, z, list3, list2, zDecodeBooleanElement, list, null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, SelectPunchTypeModel value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        SelectPunchTypeModel.write$Self$timemanagement(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
