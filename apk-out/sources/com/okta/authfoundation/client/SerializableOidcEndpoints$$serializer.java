package com.okta.authfoundation.client;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: OidcEndpoints.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\tHÖ\u0001¢\u0006\u0002\u0010\u000bJ\u0011\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eHÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u00058VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"com/okta/authfoundation/client/SerializableOidcEndpoints.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/okta/authfoundation/client/SerializableOidcEndpoints;", "()V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "auth-foundation_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
public final class SerializableOidcEndpoints$$serializer implements GeneratedSerializer<SerializableOidcEndpoints> {
    public static final SerializableOidcEndpoints$$serializer INSTANCE;
    public static final /* synthetic */ SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        SerializableOidcEndpoints$$serializer serializableOidcEndpoints$$serializer = new SerializableOidcEndpoints$$serializer();
        INSTANCE = serializableOidcEndpoints$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.okta.authfoundation.client.SerializableOidcEndpoints", serializableOidcEndpoints$$serializer, 9);
        pluginGeneratedSerialDescriptor.addElement("issuer", false);
        pluginGeneratedSerialDescriptor.addElement("authorization_endpoint", true);
        pluginGeneratedSerialDescriptor.addElement("token_endpoint", false);
        pluginGeneratedSerialDescriptor.addElement("userinfo_endpoint", true);
        pluginGeneratedSerialDescriptor.addElement("jwks_uri", true);
        pluginGeneratedSerialDescriptor.addElement("introspection_endpoint", true);
        pluginGeneratedSerialDescriptor.addElement("revocation_endpoint", true);
        pluginGeneratedSerialDescriptor.addElement("end_session_endpoint", true);
        pluginGeneratedSerialDescriptor.addElement("device_authorization_endpoint", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private SerializableOidcEndpoints$$serializer() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] childSerializers() {
        return new KSerializer[]{HttpUrlSerializer.INSTANCE, BuiltinSerializersKt.getNullable(HttpUrlSerializer.INSTANCE), HttpUrlSerializer.INSTANCE, BuiltinSerializersKt.getNullable(HttpUrlSerializer.INSTANCE), BuiltinSerializersKt.getNullable(HttpUrlSerializer.INSTANCE), BuiltinSerializersKt.getNullable(HttpUrlSerializer.INSTANCE), BuiltinSerializersKt.getNullable(HttpUrlSerializer.INSTANCE), BuiltinSerializersKt.getNullable(HttpUrlSerializer.INSTANCE), BuiltinSerializersKt.getNullable(HttpUrlSerializer.INSTANCE)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public SerializableOidcEndpoints deserialize(Decoder decoder) {
        int i;
        Object objDecodeSerializableElement;
        Object objDecodeNullableSerializableElement;
        Object objDecodeNullableSerializableElement2;
        Object objDecodeNullableSerializableElement3;
        Object objDecodeNullableSerializableElement4;
        Object objDecodeNullableSerializableElement5;
        Object objDecodeNullableSerializableElement6;
        Object objDecodeSerializableElement2;
        Object objDecodeNullableSerializableElement7;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(descriptor2);
        int i2 = 7;
        Object objDecodeSerializableElement3 = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            objDecodeSerializableElement = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 0, HttpUrlSerializer.INSTANCE, null);
            objDecodeNullableSerializableElement6 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 1, HttpUrlSerializer.INSTANCE, null);
            objDecodeSerializableElement2 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 2, HttpUrlSerializer.INSTANCE, null);
            objDecodeNullableSerializableElement7 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 3, HttpUrlSerializer.INSTANCE, null);
            objDecodeNullableSerializableElement5 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 4, HttpUrlSerializer.INSTANCE, null);
            objDecodeNullableSerializableElement4 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 5, HttpUrlSerializer.INSTANCE, null);
            objDecodeNullableSerializableElement3 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 6, HttpUrlSerializer.INSTANCE, null);
            objDecodeNullableSerializableElement = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 7, HttpUrlSerializer.INSTANCE, null);
            objDecodeNullableSerializableElement2 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 8, HttpUrlSerializer.INSTANCE, null);
            i = 511;
        } else {
            boolean z = true;
            int i3 = 0;
            Object objDecodeNullableSerializableElement8 = null;
            Object objDecodeNullableSerializableElement9 = null;
            Object objDecodeNullableSerializableElement10 = null;
            Object objDecodeNullableSerializableElement11 = null;
            Object objDecodeNullableSerializableElement12 = null;
            Object objDecodeNullableSerializableElement13 = null;
            Object objDecodeSerializableElement4 = null;
            Object objDecodeNullableSerializableElement14 = null;
            while (z) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(descriptor2);
                switch (iDecodeElementIndex) {
                    case -1:
                        z = false;
                        i2 = 7;
                        break;
                    case 0:
                        objDecodeSerializableElement3 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 0, HttpUrlSerializer.INSTANCE, objDecodeSerializableElement3);
                        i3 |= 1;
                        i2 = 7;
                        break;
                    case 1:
                        objDecodeNullableSerializableElement13 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 1, HttpUrlSerializer.INSTANCE, objDecodeNullableSerializableElement13);
                        i3 |= 2;
                        i2 = 7;
                        break;
                    case 2:
                        objDecodeSerializableElement4 = compositeDecoderBeginStructure.decodeSerializableElement(descriptor2, 2, HttpUrlSerializer.INSTANCE, objDecodeSerializableElement4);
                        i3 |= 4;
                        i2 = 7;
                        break;
                    case 3:
                        objDecodeNullableSerializableElement14 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 3, HttpUrlSerializer.INSTANCE, objDecodeNullableSerializableElement14);
                        i3 |= 8;
                        i2 = 7;
                        break;
                    case 4:
                        objDecodeNullableSerializableElement12 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 4, HttpUrlSerializer.INSTANCE, objDecodeNullableSerializableElement12);
                        i3 |= 16;
                        i2 = 7;
                        break;
                    case 5:
                        objDecodeNullableSerializableElement11 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 5, HttpUrlSerializer.INSTANCE, objDecodeNullableSerializableElement11);
                        i3 |= 32;
                        i2 = 7;
                        break;
                    case 6:
                        objDecodeNullableSerializableElement10 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 6, HttpUrlSerializer.INSTANCE, objDecodeNullableSerializableElement10);
                        i3 |= 64;
                        break;
                    case 7:
                        objDecodeNullableSerializableElement8 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, i2, HttpUrlSerializer.INSTANCE, objDecodeNullableSerializableElement8);
                        i3 |= 128;
                        break;
                    case 8:
                        objDecodeNullableSerializableElement9 = compositeDecoderBeginStructure.decodeNullableSerializableElement(descriptor2, 8, HttpUrlSerializer.INSTANCE, objDecodeNullableSerializableElement9);
                        i3 |= 256;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            Object obj = objDecodeSerializableElement3;
            i = i3;
            objDecodeSerializableElement = obj;
            objDecodeNullableSerializableElement = objDecodeNullableSerializableElement8;
            objDecodeNullableSerializableElement2 = objDecodeNullableSerializableElement9;
            objDecodeNullableSerializableElement3 = objDecodeNullableSerializableElement10;
            objDecodeNullableSerializableElement4 = objDecodeNullableSerializableElement11;
            objDecodeNullableSerializableElement5 = objDecodeNullableSerializableElement12;
            objDecodeNullableSerializableElement6 = objDecodeNullableSerializableElement13;
            objDecodeSerializableElement2 = objDecodeSerializableElement4;
            objDecodeNullableSerializableElement7 = objDecodeNullableSerializableElement14;
        }
        compositeDecoderBeginStructure.endStructure(descriptor2);
        return new SerializableOidcEndpoints(i, (HttpUrl) objDecodeSerializableElement, (HttpUrl) objDecodeNullableSerializableElement6, (HttpUrl) objDecodeSerializableElement2, (HttpUrl) objDecodeNullableSerializableElement7, (HttpUrl) objDecodeNullableSerializableElement5, (HttpUrl) objDecodeNullableSerializableElement4, (HttpUrl) objDecodeNullableSerializableElement3, (HttpUrl) objDecodeNullableSerializableElement, (HttpUrl) objDecodeNullableSerializableElement2, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public void serialize(Encoder encoder, SerializableOidcEndpoints value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor descriptor2 = getDescriptor();
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(descriptor2);
        SerializableOidcEndpoints.write$Self(value, compositeEncoderBeginStructure, descriptor2);
        compositeEncoderBeginStructure.endStructure(descriptor2);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
    }
}
