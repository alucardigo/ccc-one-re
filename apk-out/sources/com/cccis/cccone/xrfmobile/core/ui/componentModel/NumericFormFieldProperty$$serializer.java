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
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: NumericFormFieldProperty.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000*\u0004\b\u0001\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00030\u0002B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0017\b\u0016\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bJ\u0019\u0010\t\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\nH\u0086\u0080\u0004¢\u0006\u0002\u0010\u000bJ\u0018\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\u00032\u0006\u0010\r\u001a\u00020\u000eH\u0086\u0080\u0004J \u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\u0086\u0080\u0004J\u0019\u0010\u0014\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\nH\u0086\u0080\u0004¢\u0006\u0002\u0010\u000bR\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"com/cccis/cccone/xrfmobile/core/ui/componentModel/NumericFormFieldProperty.$serializer", "T", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/NumericFormFieldProperty;", "<init>", "()V", "typeSerial0", "Lkotlinx/serialization/KSerializer;", "(Lkotlinx/serialization/KSerializer;)V", "childSerializers", "", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "typeParametersSerializers", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "core"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class NumericFormFieldProperty$$serializer<T> implements GeneratedSerializer<NumericFormFieldProperty<T>> {
    private final SerialDescriptor descriptor;
    private final /* synthetic */ KSerializer<?> typeSerial0;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return this.descriptor;
    }

    private NumericFormFieldProperty$$serializer() {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.cccis.cccone.xrfmobile.core.ui.componentModel.NumericFormFieldProperty", this, 15);
        pluginGeneratedSerialDescriptor.addElement("id", false);
        pluginGeneratedSerialDescriptor.addElement("label", true);
        pluginGeneratedSerialDescriptor.addElement("value", true);
        pluginGeneratedSerialDescriptor.addElement(Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION, true);
        pluginGeneratedSerialDescriptor.addElement("placeholder", true);
        pluginGeneratedSerialDescriptor.addElement("isRequired", true);
        pluginGeneratedSerialDescriptor.addElement("minValue", false);
        pluginGeneratedSerialDescriptor.addElement("maxValue", true);
        pluginGeneratedSerialDescriptor.addElement(com.google.firebase.perf.util.Constants.ENABLE_DISABLE, true);
        pluginGeneratedSerialDescriptor.addElement("isReadOnly", true);
        pluginGeneratedSerialDescriptor.addElement("isFocused", true);
        pluginGeneratedSerialDescriptor.addElement("isVisible", true);
        pluginGeneratedSerialDescriptor.addElement("validationError", true);
        pluginGeneratedSerialDescriptor.addElement("valueModifiedDateTime", true);
        pluginGeneratedSerialDescriptor.addElement("isMultiLine", true);
        this.descriptor = pluginGeneratedSerialDescriptor;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public NumericFormFieldProperty$$serializer(KSerializer<T> typeSerial0) {
        this();
        Intrinsics.checkNotNullParameter(typeSerial0, "typeSerial0");
        this.typeSerial0 = typeSerial0;
    }

    private final /* synthetic */ KSerializer getTypeSerial0() {
        return this.typeSerial0;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        KSerializer<?> kSerializer = this.typeSerial0;
        return new KSerializer[]{StringSerializer.INSTANCE, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(this.typeSerial0), StringSerializer.INSTANCE, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BooleanSerializer.INSTANCE, kSerializer, BuiltinSerializersKt.getNullable(kSerializer), BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BuiltinSerializersKt.getNullable(FormFieldValidationError$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(LocalDateTimeSerializer.INSTANCE), BooleanSerializer.INSTANCE};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final NumericFormFieldProperty<T> deserialize(Decoder decoder) {
        boolean zDecodeBooleanElement;
        String strDecodeStringElement;
        boolean zDecodeBooleanElement2;
        boolean z;
        boolean z2;
        String str;
        Number number;
        String str2;
        String str3;
        int i;
        Number number2;
        Number number3;
        boolean z3;
        boolean z4;
        LocalDateTime localDateTime;
        FormFieldValidationError formFieldValidationError;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = this.descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        int i2 = 10;
        String strDecodeStringElement2 = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            String strDecodeStringElement3 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
            String str4 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, StringSerializer.INSTANCE, null);
            Number number4 = (Number) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, this.typeSerial0, null);
            String strDecodeStringElement4 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 3);
            String str5 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, StringSerializer.INSTANCE, null);
            boolean zDecodeBooleanElement3 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 5);
            Number number5 = (Number) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 6, this.typeSerial0, null);
            Number number6 = (Number) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, this.typeSerial0, null);
            boolean zDecodeBooleanElement4 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 8);
            boolean zDecodeBooleanElement5 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 9);
            boolean zDecodeBooleanElement6 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 10);
            boolean zDecodeBooleanElement7 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 11);
            FormFieldValidationError formFieldValidationError2 = (FormFieldValidationError) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 12, FormFieldValidationError$$serializer.INSTANCE, null);
            number3 = number6;
            localDateTime = (LocalDateTime) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 13, LocalDateTimeSerializer.INSTANCE, null);
            number = number4;
            str2 = str4;
            strDecodeStringElement = strDecodeStringElement4;
            zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 14);
            zDecodeBooleanElement = zDecodeBooleanElement6;
            z = zDecodeBooleanElement5;
            z3 = zDecodeBooleanElement4;
            number2 = number5;
            z4 = zDecodeBooleanElement3;
            str = str5;
            z2 = zDecodeBooleanElement7;
            i = 32767;
            formFieldValidationError = formFieldValidationError2;
            str3 = strDecodeStringElement3;
        } else {
            int i3 = 14;
            boolean z5 = true;
            int i4 = 0;
            boolean zDecodeBooleanElement8 = false;
            zDecodeBooleanElement = false;
            boolean zDecodeBooleanElement9 = false;
            boolean zDecodeBooleanElement10 = false;
            boolean zDecodeBooleanElement11 = false;
            boolean zDecodeBooleanElement12 = false;
            String str6 = null;
            Number number7 = null;
            String str7 = null;
            LocalDateTime localDateTime2 = null;
            FormFieldValidationError formFieldValidationError3 = null;
            Number number8 = null;
            Number number9 = null;
            strDecodeStringElement = null;
            while (z5) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z5 = false;
                        i3 = 14;
                        break;
                    case 0:
                        strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
                        i4 |= 1;
                        i3 = 14;
                        i2 = 10;
                        break;
                    case 1:
                        str7 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, StringSerializer.INSTANCE, str7);
                        i4 |= 2;
                        i3 = 14;
                        i2 = 10;
                        break;
                    case 2:
                        number7 = (Number) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, this.typeSerial0, number7);
                        i4 |= 4;
                        i3 = 14;
                        i2 = 10;
                        break;
                    case 3:
                        strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 3);
                        i4 |= 8;
                        i3 = 14;
                        i2 = 10;
                        break;
                    case 4:
                        str6 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, StringSerializer.INSTANCE, str6);
                        i4 |= 16;
                        i3 = 14;
                        i2 = 10;
                        break;
                    case 5:
                        zDecodeBooleanElement11 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 5);
                        i4 |= 32;
                        i3 = 14;
                        i2 = 10;
                        break;
                    case 6:
                        number8 = (Number) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 6, this.typeSerial0, number8);
                        i4 |= 64;
                        i3 = 14;
                        i2 = 10;
                        break;
                    case 7:
                        number9 = (Number) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, this.typeSerial0, number9);
                        i4 |= 128;
                        i3 = 14;
                        i2 = 10;
                        break;
                    case 8:
                        zDecodeBooleanElement10 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 8);
                        i4 |= 256;
                        i3 = 14;
                        break;
                    case 9:
                        zDecodeBooleanElement9 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 9);
                        i4 |= 512;
                        i3 = 14;
                        break;
                    case 10:
                        zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, i2);
                        i4 |= 1024;
                        i3 = 14;
                        break;
                    case 11:
                        zDecodeBooleanElement12 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 11);
                        i4 |= 2048;
                        i3 = 14;
                        break;
                    case 12:
                        formFieldValidationError3 = (FormFieldValidationError) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 12, FormFieldValidationError$$serializer.INSTANCE, formFieldValidationError3);
                        i4 |= 4096;
                        i3 = 14;
                        break;
                    case 13:
                        localDateTime2 = (LocalDateTime) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 13, LocalDateTimeSerializer.INSTANCE, localDateTime2);
                        i4 |= 8192;
                        i3 = 14;
                        break;
                    case 14:
                        zDecodeBooleanElement8 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, i3);
                        i4 |= 16384;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            boolean z6 = zDecodeBooleanElement12;
            zDecodeBooleanElement2 = zDecodeBooleanElement8;
            z = zDecodeBooleanElement9;
            z2 = z6;
            str = str6;
            number = number7;
            str2 = str7;
            str3 = strDecodeStringElement2;
            i = i4;
            number2 = number8;
            number3 = number9;
            z3 = zDecodeBooleanElement10;
            z4 = zDecodeBooleanElement11;
            localDateTime = localDateTime2;
            formFieldValidationError = formFieldValidationError3;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new NumericFormFieldProperty<>(i, str3, str2, number, strDecodeStringElement, str, z4, number2, number3, z3, z, zDecodeBooleanElement, z2, formFieldValidationError, localDateTime, zDecodeBooleanElement2, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, NumericFormFieldProperty<T> value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = this.descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        NumericFormFieldProperty.write$Self$core(value, compositeEncoderBeginStructure, serialDescriptor, this.typeSerial0);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] typeParametersSerializers() {
        return new KSerializer[]{this.typeSerial0};
    }
}
