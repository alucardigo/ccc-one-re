package com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems;

import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailModel$$serializer;
import com.google.firebase.analytics.FirebaseAnalytics;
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

/* JADX INFO: compiled from: InvoiceItemsModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0086\u0080\u0004¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0080\u0004J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0086\u0080\u0004R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/InvoiceItemsModel.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/InvoiceItemsModel;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class InvoiceItemsModel$$serializer implements GeneratedSerializer<InvoiceItemsModel> {
    public static final InvoiceItemsModel$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        InvoiceItemsModel$$serializer invoiceItemsModel$$serializer = new InvoiceItemsModel$$serializer();
        INSTANCE = invoiceItemsModel$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsModel", invoiceItemsModel$$serializer, 7);
        pluginGeneratedSerialDescriptor.addElement(FirebaseAnalytics.Param.ITEMS, false);
        pluginGeneratedSerialDescriptor.addElement("roItems", false);
        pluginGeneratedSerialDescriptor.addElement("selectedPart", true);
        pluginGeneratedSerialDescriptor.addElement("isNewPart", true);
        pluginGeneratedSerialDescriptor.addElement("totalsModel", false);
        pluginGeneratedSerialDescriptor.addElement("flagReasons", true);
        pluginGeneratedSerialDescriptor.addElement("tabs", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private InvoiceItemsModel$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr = InvoiceItemsModel.$childSerializers;
        return new KSerializer[]{lazyArr[0].getValue(), lazyArr[1].getValue(), BuiltinSerializersKt.getNullable(PartDetailModel$$serializer.INSTANCE), BooleanSerializer.INSTANCE, InvoiceItemsTotalModel$$serializer.INSTANCE, lazyArr[5].getValue(), TabModel$$serializer.INSTANCE};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final InvoiceItemsModel deserialize(Decoder decoder) {
        List list;
        List list2;
        PartDetailModel partDetailModel;
        InvoiceItemsTotalModel invoiceItemsTotalModel;
        TabModel tabModel;
        int i;
        List list3;
        boolean z;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        Lazy[] lazyArr = InvoiceItemsModel.$childSerializers;
        int i2 = 6;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            List list4 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 0, (DeserializationStrategy) lazyArr[0].getValue(), null);
            List list5 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 1, (DeserializationStrategy) lazyArr[1].getValue(), null);
            PartDetailModel partDetailModel2 = (PartDetailModel) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, PartDetailModel$$serializer.INSTANCE, null);
            boolean zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 3);
            InvoiceItemsTotalModel invoiceItemsTotalModel2 = (InvoiceItemsTotalModel) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 4, InvoiceItemsTotalModel$$serializer.INSTANCE, null);
            list = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 5, (DeserializationStrategy) lazyArr[5].getValue(), null);
            list2 = list4;
            tabModel = (TabModel) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 6, TabModel$$serializer.INSTANCE, null);
            z = zDecodeBooleanElement;
            invoiceItemsTotalModel = invoiceItemsTotalModel2;
            partDetailModel = partDetailModel2;
            list3 = list5;
            i = 127;
        } else {
            int i3 = 1;
            boolean z2 = true;
            boolean zDecodeBooleanElement2 = false;
            TabModel tabModel2 = null;
            List list6 = null;
            List list7 = null;
            PartDetailModel partDetailModel3 = null;
            InvoiceItemsTotalModel invoiceItemsTotalModel3 = null;
            int i4 = 0;
            List list8 = null;
            while (z2) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z2 = false;
                        i3 = 1;
                        i2 = 6;
                        break;
                    case 0:
                        list6 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 0, (DeserializationStrategy) lazyArr[0].getValue(), list6);
                        i4 |= 1;
                        i3 = 1;
                        i2 = 6;
                        break;
                    case 1:
                        list7 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i3, (DeserializationStrategy) lazyArr[i3].getValue(), list7);
                        i4 |= 2;
                        i2 = 6;
                        break;
                    case 2:
                        partDetailModel3 = (PartDetailModel) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, PartDetailModel$$serializer.INSTANCE, partDetailModel3);
                        i4 |= 4;
                        i2 = 6;
                        break;
                    case 3:
                        zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 3);
                        i4 |= 8;
                        break;
                    case 4:
                        invoiceItemsTotalModel3 = (InvoiceItemsTotalModel) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 4, InvoiceItemsTotalModel$$serializer.INSTANCE, invoiceItemsTotalModel3);
                        i4 |= 16;
                        break;
                    case 5:
                        list8 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 5, (DeserializationStrategy) lazyArr[5].getValue(), list8);
                        i4 |= 32;
                        break;
                    case 6:
                        tabModel2 = (TabModel) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i2, TabModel$$serializer.INSTANCE, tabModel2);
                        i4 |= 64;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            InvoiceItemsTotalModel invoiceItemsTotalModel4 = invoiceItemsTotalModel3;
            list = list8;
            list2 = list6;
            partDetailModel = partDetailModel3;
            invoiceItemsTotalModel = invoiceItemsTotalModel4;
            tabModel = tabModel2;
            i = i4;
            list3 = list7;
            z = zDecodeBooleanElement2;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new InvoiceItemsModel(i, list2, list3, partDetailModel, z, invoiceItemsTotalModel, list, tabModel, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, InvoiceItemsModel value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        InvoiceItemsModel.write$Self$parts(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
