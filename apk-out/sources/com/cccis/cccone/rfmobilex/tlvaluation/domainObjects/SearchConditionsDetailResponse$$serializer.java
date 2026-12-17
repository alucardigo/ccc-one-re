package com.cccis.cccone.rfmobilex.tlvaluation.domainObjects;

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
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: SearchConditionsDetailResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0086\u0080\u0004¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0080\u0004J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0086\u0080\u0004R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/cccis/cccone/rfmobilex/tlvaluation/domainObjects/SearchConditionsDetailResponse.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/SearchConditionsDetailResponse;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class SearchConditionsDetailResponse$$serializer implements GeneratedSerializer<SearchConditionsDetailResponse> {
    public static final SearchConditionsDetailResponse$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        SearchConditionsDetailResponse$$serializer searchConditionsDetailResponse$$serializer = new SearchConditionsDetailResponse$$serializer();
        INSTANCE = searchConditionsDetailResponse$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.SearchConditionsDetailResponse", searchConditionsDetailResponse$$serializer, 14);
        pluginGeneratedSerialDescriptor.addElement("singleConditionAdjustment", true);
        pluginGeneratedSerialDescriptor.addElement("overAllConditionAdjustment", true);
        pluginGeneratedSerialDescriptor.addElement("listofConditionItems", true);
        pluginGeneratedSerialDescriptor.addElement("conditionRatingDisplay", true);
        pluginGeneratedSerialDescriptor.addElement("topRatingDisplayCode", true);
        pluginGeneratedSerialDescriptor.addElement("topRatingDisplayName", true);
        pluginGeneratedSerialDescriptor.addElement("secondRatingDisplayCode", true);
        pluginGeneratedSerialDescriptor.addElement("secondRatingDisplayName", true);
        pluginGeneratedSerialDescriptor.addElement("thirdRatingDisplayCode", true);
        pluginGeneratedSerialDescriptor.addElement("thirdRatingDisplayName", true);
        pluginGeneratedSerialDescriptor.addElement("worstRatingDisplayCode", true);
        pluginGeneratedSerialDescriptor.addElement("worstRatingDisplayName", true);
        pluginGeneratedSerialDescriptor.addElement("mandatoryComments", true);
        pluginGeneratedSerialDescriptor.addElement("showConditionDescriptor", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private SearchConditionsDetailResponse$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        return new KSerializer[]{BuiltinSerializersKt.getNullable(TLMDisplayComponent$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(TLMDisplayComponent$$serializer.INSTANCE), SearchConditionsDetailResponse.$childSerializers[2].getValue(), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BooleanSerializer.INSTANCE};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final SearchConditionsDetailResponse deserialize(Decoder decoder) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        List list;
        boolean zDecodeBooleanElement;
        String str10;
        TLMDisplayComponent tLMDisplayComponent;
        TLMDisplayComponent tLMDisplayComponent2;
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        Lazy[] lazyArr = SearchConditionsDetailResponse.$childSerializers;
        TLMDisplayComponent tLMDisplayComponent3 = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            TLMDisplayComponent tLMDisplayComponent4 = (TLMDisplayComponent) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, TLMDisplayComponent$$serializer.INSTANCE, null);
            TLMDisplayComponent tLMDisplayComponent5 = (TLMDisplayComponent) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, TLMDisplayComponent$$serializer.INSTANCE, null);
            List list2 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 2, (DeserializationStrategy) lazyArr[2].getValue(), null);
            String str11 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, StringSerializer.INSTANCE, null);
            String str12 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, StringSerializer.INSTANCE, null);
            String str13 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, StringSerializer.INSTANCE, null);
            String str14 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, StringSerializer.INSTANCE, null);
            String str15 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, StringSerializer.INSTANCE, null);
            str4 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, StringSerializer.INSTANCE, null);
            String str16 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, StringSerializer.INSTANCE, null);
            String str17 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 10, StringSerializer.INSTANCE, null);
            String str18 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 11, StringSerializer.INSTANCE, null);
            str6 = str15;
            str5 = str12;
            str = str14;
            str7 = str13;
            str10 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 12, StringSerializer.INSTANCE, null);
            zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 13);
            tLMDisplayComponent = tLMDisplayComponent5;
            i = 16383;
            str2 = str17;
            list = list2;
            str9 = str18;
            str8 = str16;
            str3 = str11;
            tLMDisplayComponent2 = tLMDisplayComponent4;
        } else {
            int i3 = 13;
            boolean z = true;
            boolean zDecodeBooleanElement2 = false;
            int i4 = 0;
            List list3 = null;
            TLMDisplayComponent tLMDisplayComponent6 = null;
            String str19 = null;
            String str20 = null;
            String str21 = null;
            String str22 = null;
            str = null;
            String str23 = null;
            String str24 = null;
            String str25 = null;
            String str26 = null;
            int i5 = 2;
            String str27 = null;
            while (z) {
                lazyArr = lazyArr;
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z = false;
                        lazyArr = lazyArr;
                        i5 = 2;
                        tLMDisplayComponent3 = tLMDisplayComponent3;
                        list3 = list3;
                        break;
                    case 0:
                        i4 |= 1;
                        list3 = list3;
                        i5 = 2;
                        tLMDisplayComponent3 = (TLMDisplayComponent) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, TLMDisplayComponent$$serializer.INSTANCE, tLMDisplayComponent3);
                        i3 = 13;
                        break;
                    case 1:
                        int i6 = i4;
                        tLMDisplayComponent6 = (TLMDisplayComponent) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, TLMDisplayComponent$$serializer.INSTANCE, tLMDisplayComponent6);
                        i2 = i6 | 2;
                        str26 = str26;
                        list3 = list3;
                        tLMDisplayComponent3 = tLMDisplayComponent3;
                        i3 = 13;
                        i5 = 2;
                        i4 = i2;
                        lazyArr = lazyArr;
                        break;
                    case 2:
                        list3 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i5, (DeserializationStrategy) lazyArr[i5].getValue(), list3);
                        i2 = i4 | 4;
                        tLMDisplayComponent6 = tLMDisplayComponent6;
                        i3 = 13;
                        str26 = str26;
                        tLMDisplayComponent3 = tLMDisplayComponent3;
                        i4 = i2;
                        lazyArr = lazyArr;
                        break;
                    case 3:
                        str27 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, StringSerializer.INSTANCE, str27);
                        i2 = i4 | 8;
                        tLMDisplayComponent6 = tLMDisplayComponent6;
                        i3 = 13;
                        str26 = str26;
                        tLMDisplayComponent3 = tLMDisplayComponent3;
                        i4 = i2;
                        lazyArr = lazyArr;
                        break;
                    case 4:
                        str23 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, StringSerializer.INSTANCE, str23);
                        i2 = i4 | 16;
                        tLMDisplayComponent6 = tLMDisplayComponent6;
                        i3 = 13;
                        str26 = str26;
                        tLMDisplayComponent3 = tLMDisplayComponent3;
                        i4 = i2;
                        lazyArr = lazyArr;
                        break;
                    case 5:
                        str25 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, StringSerializer.INSTANCE, str25);
                        i2 = i4 | 32;
                        tLMDisplayComponent6 = tLMDisplayComponent6;
                        i3 = 13;
                        str26 = str26;
                        tLMDisplayComponent3 = tLMDisplayComponent3;
                        i4 = i2;
                        lazyArr = lazyArr;
                        break;
                    case 6:
                        str = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, StringSerializer.INSTANCE, str);
                        i2 = i4 | 64;
                        tLMDisplayComponent6 = tLMDisplayComponent6;
                        i3 = 13;
                        str26 = str26;
                        tLMDisplayComponent3 = tLMDisplayComponent3;
                        i4 = i2;
                        lazyArr = lazyArr;
                        break;
                    case 7:
                        str22 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, StringSerializer.INSTANCE, str22);
                        i2 = i4 | 128;
                        tLMDisplayComponent6 = tLMDisplayComponent6;
                        i3 = 13;
                        str26 = str26;
                        tLMDisplayComponent3 = tLMDisplayComponent3;
                        i4 = i2;
                        lazyArr = lazyArr;
                        break;
                    case 8:
                        str21 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, StringSerializer.INSTANCE, str21);
                        i2 = i4 | 256;
                        tLMDisplayComponent6 = tLMDisplayComponent6;
                        i3 = 13;
                        str26 = str26;
                        tLMDisplayComponent3 = tLMDisplayComponent3;
                        i4 = i2;
                        lazyArr = lazyArr;
                        break;
                    case 9:
                        str24 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, StringSerializer.INSTANCE, str24);
                        i2 = i4 | 512;
                        tLMDisplayComponent6 = tLMDisplayComponent6;
                        i3 = 13;
                        str26 = str26;
                        tLMDisplayComponent3 = tLMDisplayComponent3;
                        i4 = i2;
                        lazyArr = lazyArr;
                        break;
                    case 10:
                        str20 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 10, StringSerializer.INSTANCE, str20);
                        i2 = i4 | 1024;
                        tLMDisplayComponent6 = tLMDisplayComponent6;
                        i3 = 13;
                        str26 = str26;
                        tLMDisplayComponent3 = tLMDisplayComponent3;
                        i4 = i2;
                        lazyArr = lazyArr;
                        break;
                    case 11:
                        str19 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 11, StringSerializer.INSTANCE, str19);
                        i2 = i4 | 2048;
                        tLMDisplayComponent6 = tLMDisplayComponent6;
                        i3 = 13;
                        str26 = str26;
                        tLMDisplayComponent3 = tLMDisplayComponent3;
                        i4 = i2;
                        lazyArr = lazyArr;
                        break;
                    case 12:
                        int i7 = i4;
                        tLMDisplayComponent6 = tLMDisplayComponent6;
                        tLMDisplayComponent3 = tLMDisplayComponent3;
                        i4 = i7 | 4096;
                        str26 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 12, StringSerializer.INSTANCE, str26);
                        i3 = 13;
                        break;
                    case 13:
                        zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, i3);
                        i2 = i4 | 8192;
                        i4 = i2;
                        lazyArr = lazyArr;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            List list4 = list3;
            TLMDisplayComponent tLMDisplayComponent7 = tLMDisplayComponent3;
            String str28 = str27;
            str2 = str20;
            str3 = str28;
            String str29 = str24;
            str4 = str21;
            str5 = str23;
            str6 = str22;
            str7 = str25;
            str8 = str29;
            str9 = str19;
            list = list4;
            zDecodeBooleanElement = zDecodeBooleanElement2;
            str10 = str26;
            tLMDisplayComponent = tLMDisplayComponent6;
            tLMDisplayComponent2 = tLMDisplayComponent7;
            i = i4;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new SearchConditionsDetailResponse(i, tLMDisplayComponent2, tLMDisplayComponent, list, str3, str5, str7, str, str6, str4, str8, str2, str9, str10, zDecodeBooleanElement, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, SearchConditionsDetailResponse value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        SearchConditionsDetailResponse.write$Self$tlvaluation(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
