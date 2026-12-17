package com.cccis.cccone.rfmobilex.workfilecommon.photoDetail;

import com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.WorkfilePhotoModel;
import com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.WorkfilePhotoModel$$serializer;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.DropDownFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldProperty;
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
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: PhotoDetailModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0086\u0080\u0004¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0080\u0004J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0086\u0080\u0004R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/cccis/cccone/rfmobilex/workfilecommon/photoDetail/PhotoDetailModel.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photoDetail/PhotoDetailModel;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "workfileCommon"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class PhotoDetailModel$$serializer implements GeneratedSerializer<PhotoDetailModel> {
    public static final PhotoDetailModel$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        PhotoDetailModel$$serializer photoDetailModel$$serializer = new PhotoDetailModel$$serializer();
        INSTANCE = photoDetailModel$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.cccis.cccone.rfmobilex.workfilecommon.photoDetail.PhotoDetailModel", photoDetailModel$$serializer, 16);
        pluginGeneratedSerialDescriptor.addElement("photo", false);
        pluginGeneratedSerialDescriptor.addElement("name", false);
        pluginGeneratedSerialDescriptor.addElement("notes", false);
        pluginGeneratedSerialDescriptor.addElement("repairPhase", false);
        pluginGeneratedSerialDescriptor.addElement("fuel", true);
        pluginGeneratedSerialDescriptor.addElement("isFuelEnabled", true);
        pluginGeneratedSerialDescriptor.addElement("licensePlateNumber", false);
        pluginGeneratedSerialDescriptor.addElement("licensePlateStateCode", false);
        pluginGeneratedSerialDescriptor.addElement("licensePlateExpirationDate", false);
        pluginGeneratedSerialDescriptor.addElement("mileage", false);
        pluginGeneratedSerialDescriptor.addElement("photoTimeStamp", true);
        pluginGeneratedSerialDescriptor.addElement("detectedPanelsDisplay", true);
        pluginGeneratedSerialDescriptor.addElement("photoInformationLine1", true);
        pluginGeneratedSerialDescriptor.addElement("photoInformationLine2", true);
        pluginGeneratedSerialDescriptor.addElement("shareItems", false);
        pluginGeneratedSerialDescriptor.addElement("isDirty", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private PhotoDetailModel$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr = PhotoDetailModel.$childSerializers;
        return new KSerializer[]{WorkfilePhotoModel$$serializer.INSTANCE, lazyArr[1].getValue(), lazyArr[2].getValue(), lazyArr[3].getValue(), IntSerializer.INSTANCE, BooleanSerializer.INSTANCE, lazyArr[6].getValue(), lazyArr[7].getValue(), lazyArr[8].getValue(), lazyArr[9].getValue(), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), lazyArr[14].getValue(), BooleanSerializer.INSTANCE};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final PhotoDetailModel deserialize(Decoder decoder) {
        FormFieldProperty formFieldProperty;
        String str;
        FormFieldProperty formFieldProperty2;
        FormFieldProperty formFieldProperty3;
        FormFieldProperty formFieldProperty4;
        String str2;
        String str3;
        String str4;
        DropDownFieldProperty dropDownFieldProperty;
        boolean zDecodeBooleanElement;
        boolean z;
        int i;
        List list;
        int i2;
        DropDownFieldProperty dropDownFieldProperty2;
        FormFieldProperty formFieldProperty5;
        WorkfilePhotoModel workfilePhotoModel;
        int i3;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        Lazy[] lazyArr = PhotoDetailModel.$childSerializers;
        WorkfilePhotoModel workfilePhotoModel2 = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            WorkfilePhotoModel workfilePhotoModel3 = (WorkfilePhotoModel) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 0, WorkfilePhotoModel$$serializer.INSTANCE, null);
            FormFieldProperty formFieldProperty6 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 1, (DeserializationStrategy) lazyArr[1].getValue(), null);
            formFieldProperty = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 2, (DeserializationStrategy) lazyArr[2].getValue(), null);
            DropDownFieldProperty dropDownFieldProperty3 = (DropDownFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 3, (DeserializationStrategy) lazyArr[3].getValue(), null);
            int iDecodeIntElement = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 4);
            boolean zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 5);
            FormFieldProperty formFieldProperty7 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 6, (DeserializationStrategy) lazyArr[6].getValue(), null);
            DropDownFieldProperty dropDownFieldProperty4 = (DropDownFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 7, (DeserializationStrategy) lazyArr[7].getValue(), null);
            FormFieldProperty formFieldProperty8 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 8, (DeserializationStrategy) lazyArr[8].getValue(), null);
            FormFieldProperty formFieldProperty9 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 9, (DeserializationStrategy) lazyArr[9].getValue(), null);
            String str5 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 10, StringSerializer.INSTANCE, null);
            String str6 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 11, StringSerializer.INSTANCE, null);
            String str7 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 12, StringSerializer.INSTANCE, null);
            String str8 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 13, StringSerializer.INSTANCE, null);
            z = zDecodeBooleanElement2;
            i2 = 65535;
            list = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 14, (DeserializationStrategy) lazyArr[14].getValue(), null);
            zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 15);
            str4 = str5;
            formFieldProperty2 = formFieldProperty9;
            str2 = str8;
            str = str7;
            str3 = str6;
            formFieldProperty3 = formFieldProperty8;
            dropDownFieldProperty = dropDownFieldProperty4;
            formFieldProperty4 = formFieldProperty7;
            i = iDecodeIntElement;
            dropDownFieldProperty2 = dropDownFieldProperty3;
            workfilePhotoModel = workfilePhotoModel3;
            formFieldProperty5 = formFieldProperty6;
        } else {
            int i4 = 15;
            int i5 = 8;
            int i6 = 1;
            boolean z2 = true;
            boolean zDecodeBooleanElement3 = false;
            boolean zDecodeBooleanElement4 = false;
            int iDecodeIntElement2 = 0;
            int i7 = 0;
            FormFieldProperty formFieldProperty10 = null;
            String str9 = null;
            DropDownFieldProperty dropDownFieldProperty5 = null;
            formFieldProperty = null;
            List list2 = null;
            FormFieldProperty formFieldProperty11 = null;
            FormFieldProperty formFieldProperty12 = null;
            int i8 = 2;
            int i9 = 9;
            int i10 = 7;
            int i11 = 6;
            int i12 = 3;
            FormFieldProperty formFieldProperty13 = null;
            String str10 = null;
            String str11 = null;
            String str12 = null;
            DropDownFieldProperty dropDownFieldProperty6 = null;
            while (z2) {
                workfilePhotoModel2 = workfilePhotoModel2;
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z2 = false;
                        workfilePhotoModel2 = workfilePhotoModel2;
                        list2 = list2;
                        i4 = 15;
                        i6 = 1;
                        i8 = 2;
                        i12 = 3;
                        i11 = 6;
                        i10 = 7;
                        i5 = 8;
                        i9 = 9;
                        i7 = i7;
                        break;
                    case 0:
                        workfilePhotoModel2 = (WorkfilePhotoModel) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 0, WorkfilePhotoModel$$serializer.INSTANCE, workfilePhotoModel2);
                        formFieldProperty10 = formFieldProperty10;
                        i7 |= 1;
                        list2 = list2;
                        i4 = 15;
                        i6 = 1;
                        i8 = 2;
                        i12 = 3;
                        i11 = 6;
                        i10 = 7;
                        i5 = 8;
                        i9 = 9;
                        break;
                    case 1:
                        int i13 = i7;
                        List list3 = list2;
                        formFieldProperty10 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i6, (DeserializationStrategy) lazyArr[i6].getValue(), formFieldProperty10);
                        i3 = i13 | 2;
                        list2 = list3;
                        i8 = 2;
                        i12 = 3;
                        i11 = 6;
                        i10 = 7;
                        i5 = 8;
                        i9 = 9;
                        i7 = i3;
                        i4 = 15;
                        break;
                    case 2:
                        int i14 = i7;
                        formFieldProperty = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i8, (DeserializationStrategy) lazyArr[i8].getValue(), formFieldProperty);
                        i3 = i14 | 4;
                        formFieldProperty10 = formFieldProperty10;
                        list2 = list2;
                        i12 = 3;
                        i11 = 6;
                        i10 = 7;
                        i5 = 8;
                        i9 = 9;
                        i7 = i3;
                        i4 = 15;
                        break;
                    case 3:
                        int i15 = i7;
                        dropDownFieldProperty5 = (DropDownFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i12, (DeserializationStrategy) lazyArr[i12].getValue(), dropDownFieldProperty5);
                        i3 = i15 | 8;
                        formFieldProperty10 = formFieldProperty10;
                        list2 = list2;
                        workfilePhotoModel2 = workfilePhotoModel2;
                        i11 = 6;
                        i10 = 7;
                        i5 = 8;
                        i9 = 9;
                        i7 = i3;
                        i4 = 15;
                        break;
                    case 4:
                        iDecodeIntElement2 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 4);
                        i3 = i7 | 16;
                        formFieldProperty10 = formFieldProperty10;
                        list2 = list2;
                        workfilePhotoModel2 = workfilePhotoModel2;
                        i10 = 7;
                        i5 = 8;
                        i9 = 9;
                        i7 = i3;
                        i4 = 15;
                        break;
                    case 5:
                        zDecodeBooleanElement4 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 5);
                        i3 = i7 | 32;
                        formFieldProperty10 = formFieldProperty10;
                        list2 = list2;
                        workfilePhotoModel2 = workfilePhotoModel2;
                        i10 = 7;
                        i5 = 8;
                        i9 = 9;
                        i7 = i3;
                        i4 = 15;
                        break;
                    case 6:
                        formFieldProperty13 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i11, (DeserializationStrategy) lazyArr[i11].getValue(), formFieldProperty13);
                        i3 = i7 | 64;
                        formFieldProperty10 = formFieldProperty10;
                        list2 = list2;
                        workfilePhotoModel2 = workfilePhotoModel2;
                        i10 = 7;
                        i5 = 8;
                        i9 = 9;
                        i7 = i3;
                        i4 = 15;
                        break;
                    case 7:
                        int i16 = i7;
                        dropDownFieldProperty6 = (DropDownFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i10, (DeserializationStrategy) lazyArr[i10].getValue(), dropDownFieldProperty6);
                        i3 = i16 | 128;
                        formFieldProperty10 = formFieldProperty10;
                        list2 = list2;
                        workfilePhotoModel2 = workfilePhotoModel2;
                        i5 = 8;
                        i9 = 9;
                        i7 = i3;
                        i4 = 15;
                        break;
                    case 8:
                        int i17 = i7;
                        formFieldProperty12 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i5, (DeserializationStrategy) lazyArr[i5].getValue(), formFieldProperty12);
                        i3 = i17 | 256;
                        formFieldProperty10 = formFieldProperty10;
                        list2 = list2;
                        workfilePhotoModel2 = workfilePhotoModel2;
                        i9 = 9;
                        i7 = i3;
                        i4 = 15;
                        break;
                    case 9:
                        formFieldProperty11 = (FormFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i9, (DeserializationStrategy) lazyArr[i9].getValue(), formFieldProperty11);
                        i3 = i7 | 512;
                        formFieldProperty10 = formFieldProperty10;
                        list2 = list2;
                        workfilePhotoModel2 = workfilePhotoModel2;
                        i7 = i3;
                        i4 = 15;
                        break;
                    case 10:
                        str12 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 10, StringSerializer.INSTANCE, str12);
                        i3 = i7 | 1024;
                        formFieldProperty10 = formFieldProperty10;
                        list2 = list2;
                        workfilePhotoModel2 = workfilePhotoModel2;
                        i7 = i3;
                        i4 = 15;
                        break;
                    case 11:
                        str11 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 11, StringSerializer.INSTANCE, str11);
                        i3 = i7 | 2048;
                        formFieldProperty10 = formFieldProperty10;
                        list2 = list2;
                        workfilePhotoModel2 = workfilePhotoModel2;
                        i7 = i3;
                        i4 = 15;
                        break;
                    case 12:
                        str9 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 12, StringSerializer.INSTANCE, str9);
                        i3 = i7 | 4096;
                        formFieldProperty10 = formFieldProperty10;
                        list2 = list2;
                        workfilePhotoModel2 = workfilePhotoModel2;
                        i7 = i3;
                        i4 = 15;
                        break;
                    case 13:
                        str10 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 13, StringSerializer.INSTANCE, str10);
                        i3 = i7 | 8192;
                        formFieldProperty10 = formFieldProperty10;
                        list2 = list2;
                        workfilePhotoModel2 = workfilePhotoModel2;
                        i7 = i3;
                        i4 = 15;
                        break;
                    case 14:
                        list2 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 14, (DeserializationStrategy) lazyArr[14].getValue(), list2);
                        formFieldProperty10 = formFieldProperty10;
                        i7 |= 16384;
                        workfilePhotoModel2 = workfilePhotoModel2;
                        i4 = 15;
                        break;
                    case 15:
                        zDecodeBooleanElement3 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, i4);
                        i7 |= 32768;
                        workfilePhotoModel2 = workfilePhotoModel2;
                        i4 = 15;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            int i18 = i7;
            str = str9;
            formFieldProperty2 = formFieldProperty11;
            formFieldProperty3 = formFieldProperty12;
            formFieldProperty4 = formFieldProperty13;
            str2 = str10;
            str3 = str11;
            str4 = str12;
            dropDownFieldProperty = dropDownFieldProperty6;
            zDecodeBooleanElement = zDecodeBooleanElement3;
            z = zDecodeBooleanElement4;
            i = iDecodeIntElement2;
            list = list2;
            i2 = i18;
            dropDownFieldProperty2 = dropDownFieldProperty5;
            formFieldProperty5 = formFieldProperty10;
            workfilePhotoModel = workfilePhotoModel2;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new PhotoDetailModel(i2, workfilePhotoModel, formFieldProperty5, formFieldProperty, dropDownFieldProperty2, i, z, formFieldProperty4, dropDownFieldProperty, formFieldProperty3, formFieldProperty2, str4, str3, str, str2, list, zDecodeBooleanElement, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, PhotoDetailModel value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        PhotoDetailModel.write$Self$workfileCommon(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
