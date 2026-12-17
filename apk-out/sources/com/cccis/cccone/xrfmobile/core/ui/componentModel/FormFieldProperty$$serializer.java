package com.cccis.cccone.xrfmobile.core.ui.componentModel;

import com.google.firebase.messaging.Constants;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.serializers.LocalDateTimeSerializer;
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

/* JADX INFO: compiled from: FormFieldProperty.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000*\u0004\b\u0001\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00030\u0002B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0017\b\u0016\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bJ\u0019\u0010\t\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\nH\u0086\u0080\u0004¢\u0006\u0002\u0010\u000bJ\u0018\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\u00032\u0006\u0010\r\u001a\u00020\u000eH\u0086\u0080\u0004J \u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\u0086\u0080\u0004J\u0019\u0010\u0014\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\nH\u0086\u0080\u0004¢\u0006\u0002\u0010\u000bR\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"com/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty.$serializer", "T", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;", "<init>", "()V", "typeSerial0", "Lkotlinx/serialization/KSerializer;", "(Lkotlinx/serialization/KSerializer;)V", "childSerializers", "", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "typeParametersSerializers", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "core"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class FormFieldProperty$$serializer<T> implements GeneratedSerializer<FormFieldProperty<T>> {
    private final SerialDescriptor descriptor;
    private final /* synthetic */ KSerializer<?> typeSerial0;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return this.descriptor;
    }

    private FormFieldProperty$$serializer() {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldProperty", this, 17);
        pluginGeneratedSerialDescriptor.addElement("id", false);
        pluginGeneratedSerialDescriptor.addElement("label", true);
        pluginGeneratedSerialDescriptor.addElement("value", true);
        pluginGeneratedSerialDescriptor.addElement(Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION, true);
        pluginGeneratedSerialDescriptor.addElement("placeholder", true);
        pluginGeneratedSerialDescriptor.addElement("isRequired", true);
        pluginGeneratedSerialDescriptor.addElement("maxLength", true);
        pluginGeneratedSerialDescriptor.addElement("minValue", true);
        pluginGeneratedSerialDescriptor.addElement("maxValue", true);
        pluginGeneratedSerialDescriptor.addElement(com.google.firebase.perf.util.Constants.ENABLE_DISABLE, true);
        pluginGeneratedSerialDescriptor.addElement("isReadOnly", true);
        pluginGeneratedSerialDescriptor.addElement("isFocused", true);
        pluginGeneratedSerialDescriptor.addElement("isVisible", true);
        pluginGeneratedSerialDescriptor.addElement("validationError", true);
        pluginGeneratedSerialDescriptor.addElement("valueModifiedDateTime", true);
        pluginGeneratedSerialDescriptor.addElement("isMultiLine", true);
        pluginGeneratedSerialDescriptor.addElement("invalidCharacterSet", true);
        this.descriptor = pluginGeneratedSerialDescriptor;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FormFieldProperty$$serializer(KSerializer<T> typeSerial0) {
        this();
        Intrinsics.checkNotNullParameter(typeSerial0, "typeSerial0");
        this.typeSerial0 = typeSerial0;
    }

    private final /* synthetic */ KSerializer getTypeSerial0() {
        return this.typeSerial0;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        return new KSerializer[]{StringSerializer.INSTANCE, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(this.typeSerial0), StringSerializer.INSTANCE, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BooleanSerializer.INSTANCE, BuiltinSerializersKt.getNullable(IntSerializer.INSTANCE), BuiltinSerializersKt.getNullable(this.typeSerial0), BuiltinSerializersKt.getNullable(this.typeSerial0), BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BuiltinSerializersKt.getNullable(FormFieldValidationError$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(LocalDateTimeSerializer.INSTANCE), BooleanSerializer.INSTANCE, StringSerializer.INSTANCE};
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.DeserializationStrategy
    public final FormFieldProperty<T> deserialize(Decoder decoder) {
        Object obj;
        String str;
        Object obj2;
        String str2;
        boolean zDecodeBooleanElement;
        LocalDateTime localDateTime;
        FormFieldValidationError formFieldValidationError;
        Integer num;
        int i;
        String str3;
        String strDecodeStringElement;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        Object obj3;
        String str4;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = this.descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        int i2 = 10;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            String strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
            String str5 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, StringSerializer.INSTANCE, null);
            Object objDecodeNullableSerializableElement = compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, this.typeSerial0, null);
            String strDecodeStringElement3 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 3);
            String str6 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, StringSerializer.INSTANCE, null);
            boolean zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 5);
            Integer num2 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, IntSerializer.INSTANCE, null);
            Object objDecodeNullableSerializableElement2 = compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, this.typeSerial0, null);
            Object objDecodeNullableSerializableElement3 = compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, this.typeSerial0, null);
            boolean zDecodeBooleanElement3 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 9);
            boolean zDecodeBooleanElement4 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 10);
            boolean zDecodeBooleanElement5 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 11);
            boolean zDecodeBooleanElement6 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 12);
            FormFieldValidationError formFieldValidationError2 = (FormFieldValidationError) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 13, FormFieldValidationError$$serializer.INSTANCE, null);
            obj = objDecodeNullableSerializableElement3;
            localDateTime = (LocalDateTime) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 14, LocalDateTimeSerializer.INSTANCE, null);
            zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 15);
            str2 = str6;
            strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 16);
            z = zDecodeBooleanElement4;
            z2 = zDecodeBooleanElement3;
            obj2 = objDecodeNullableSerializableElement2;
            z4 = zDecodeBooleanElement5;
            z5 = zDecodeBooleanElement6;
            formFieldValidationError = formFieldValidationError2;
            obj3 = objDecodeNullableSerializableElement;
            str4 = str5;
            z3 = zDecodeBooleanElement2;
            str = strDecodeStringElement2;
            num = num2;
            i = 131071;
            str3 = strDecodeStringElement3;
        } else {
            int i3 = 16;
            boolean z6 = true;
            int i4 = 0;
            boolean zDecodeBooleanElement7 = false;
            boolean zDecodeBooleanElement8 = false;
            boolean zDecodeBooleanElement9 = false;
            boolean zDecodeBooleanElement10 = false;
            boolean zDecodeBooleanElement11 = false;
            Object objDecodeNullableSerializableElement4 = null;
            String str7 = null;
            Object objDecodeNullableSerializableElement5 = null;
            LocalDateTime localDateTime2 = null;
            FormFieldValidationError formFieldValidationError3 = null;
            Object objDecodeNullableSerializableElement6 = null;
            Integer num3 = null;
            String strDecodeStringElement4 = null;
            String strDecodeStringElement5 = null;
            String strDecodeStringElement6 = null;
            boolean zDecodeBooleanElement12 = false;
            String str8 = null;
            while (z6) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z6 = false;
                        i3 = 16;
                        break;
                    case 0:
                        strDecodeStringElement4 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
                        i4 |= 1;
                        i3 = 16;
                        i2 = 10;
                        break;
                    case 1:
                        str8 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, StringSerializer.INSTANCE, str8);
                        i4 |= 2;
                        i3 = 16;
                        i2 = 10;
                        break;
                    case 2:
                        objDecodeNullableSerializableElement5 = compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, this.typeSerial0, objDecodeNullableSerializableElement5);
                        i4 |= 4;
                        i3 = 16;
                        i2 = 10;
                        break;
                    case 3:
                        strDecodeStringElement5 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 3);
                        i4 |= 8;
                        i3 = 16;
                        i2 = 10;
                        break;
                    case 4:
                        str7 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, StringSerializer.INSTANCE, str7);
                        i4 |= 16;
                        i3 = 16;
                        i2 = 10;
                        break;
                    case 5:
                        zDecodeBooleanElement9 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 5);
                        i4 |= 32;
                        i3 = 16;
                        i2 = 10;
                        break;
                    case 6:
                        num3 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, IntSerializer.INSTANCE, num3);
                        i4 |= 64;
                        i3 = 16;
                        i2 = 10;
                        break;
                    case 7:
                        objDecodeNullableSerializableElement4 = compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, this.typeSerial0, objDecodeNullableSerializableElement4);
                        i4 |= 128;
                        i3 = 16;
                        i2 = 10;
                        break;
                    case 8:
                        objDecodeNullableSerializableElement6 = compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, this.typeSerial0, objDecodeNullableSerializableElement6);
                        i4 |= 256;
                        i3 = 16;
                        i2 = 10;
                        break;
                    case 9:
                        zDecodeBooleanElement8 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 9);
                        i4 |= 512;
                        i3 = 16;
                        i2 = 10;
                        break;
                    case 10:
                        int i5 = i2;
                        zDecodeBooleanElement7 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, i5);
                        i4 |= 1024;
                        i2 = i5;
                        i3 = 16;
                        break;
                    case 11:
                        zDecodeBooleanElement10 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 11);
                        i4 |= 2048;
                        i3 = 16;
                        i2 = 10;
                        break;
                    case 12:
                        zDecodeBooleanElement11 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 12);
                        i4 |= 4096;
                        i3 = 16;
                        i2 = 10;
                        break;
                    case 13:
                        formFieldValidationError3 = (FormFieldValidationError) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 13, FormFieldValidationError$$serializer.INSTANCE, formFieldValidationError3);
                        i4 |= 8192;
                        i3 = 16;
                        i2 = 10;
                        break;
                    case 14:
                        localDateTime2 = (LocalDateTime) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 14, LocalDateTimeSerializer.INSTANCE, localDateTime2);
                        i4 |= 16384;
                        i3 = 16;
                        i2 = 10;
                        break;
                    case 15:
                        zDecodeBooleanElement12 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 15);
                        i4 |= 32768;
                        break;
                    case 16:
                        strDecodeStringElement6 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, i3);
                        i4 |= 65536;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            String str9 = strDecodeStringElement4;
            obj = objDecodeNullableSerializableElement6;
            str = str9;
            obj2 = objDecodeNullableSerializableElement4;
            str2 = str7;
            zDecodeBooleanElement = zDecodeBooleanElement12;
            localDateTime = localDateTime2;
            formFieldValidationError = formFieldValidationError3;
            num = num3;
            i = i4;
            str3 = strDecodeStringElement5;
            strDecodeStringElement = strDecodeStringElement6;
            z = zDecodeBooleanElement7;
            z2 = zDecodeBooleanElement8;
            z3 = zDecodeBooleanElement9;
            z4 = zDecodeBooleanElement10;
            z5 = zDecodeBooleanElement11;
            obj3 = objDecodeNullableSerializableElement5;
            str4 = str8;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new FormFieldProperty<>(i, str, str4, obj3, str3, str2, z3, num, obj2, obj, z2, z, z4, z5, formFieldValidationError, localDateTime, zDecodeBooleanElement, strDecodeStringElement, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, FormFieldProperty<T> value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = this.descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        FormFieldProperty.write$Self$core(value, compositeEncoderBeginStructure, serialDescriptor, this.typeSerial0);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] typeParametersSerializers() {
        return new KSerializer[]{this.typeSerial0};
    }
}
