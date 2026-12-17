package com.cccis.cccone.rfmobilex.workfilecommon.photoViewer;

import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentClassificationType;
import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeader;
import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeader$$serializer;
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

/* JADX INFO: compiled from: SharedWorkfilePhotoViewerModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0086\u0080\u0004¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0080\u0004J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0086\u0080\u0004R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/cccis/cccone/rfmobilex/workfilecommon/photoViewer/WorkfilePhotoModel.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photoViewer/WorkfilePhotoModel;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "workfileCommon"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class WorkfilePhotoModel$$serializer implements GeneratedSerializer<WorkfilePhotoModel> {
    public static final WorkfilePhotoModel$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        WorkfilePhotoModel$$serializer workfilePhotoModel$$serializer = new WorkfilePhotoModel$$serializer();
        INSTANCE = workfilePhotoModel$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.WorkfilePhotoModel", workfilePhotoModel$$serializer, 11);
        pluginGeneratedSerialDescriptor.addElement("attachment", true);
        pluginGeneratedSerialDescriptor.addElement("classification", false);
        pluginGeneratedSerialDescriptor.addElement("isDeleteEnabled", true);
        pluginGeneratedSerialDescriptor.addElement("isRetakeEnabled", true);
        pluginGeneratedSerialDescriptor.addElement("isFavoritesEnabled", true);
        pluginGeneratedSerialDescriptor.addElement("isEditPhotoEnabled", true);
        pluginGeneratedSerialDescriptor.addElement("isDeleteVisible", true);
        pluginGeneratedSerialDescriptor.addElement("isRetakeVisible", true);
        pluginGeneratedSerialDescriptor.addElement("isShareItemVisible", true);
        pluginGeneratedSerialDescriptor.addElement("isFavoritesVisible", true);
        pluginGeneratedSerialDescriptor.addElement("isEditPhotoVisible", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private WorkfilePhotoModel$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        return new KSerializer[]{BuiltinSerializersKt.getNullable(AttachmentHeader$$serializer.INSTANCE), WorkfilePhotoModel.$childSerializers[1].getValue(), BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final WorkfilePhotoModel deserialize(Decoder decoder) {
        boolean zDecodeBooleanElement;
        boolean zDecodeBooleanElement2;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        AttachmentHeader attachmentHeader;
        int i;
        boolean z5;
        boolean z6;
        boolean z7;
        AttachmentClassificationType attachmentClassificationType;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        Lazy[] lazyArr = WorkfilePhotoModel.$childSerializers;
        int i2 = 10;
        int i3 = 9;
        int i4 = 7;
        int i5 = 1;
        int i6 = 0;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            AttachmentHeader attachmentHeader2 = (AttachmentHeader) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, AttachmentHeader$$serializer.INSTANCE, null);
            AttachmentClassificationType attachmentClassificationType2 = (AttachmentClassificationType) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 1, (DeserializationStrategy) lazyArr[1].getValue(), null);
            boolean zDecodeBooleanElement3 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 2);
            boolean zDecodeBooleanElement4 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 3);
            boolean zDecodeBooleanElement5 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 4);
            boolean zDecodeBooleanElement6 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 5);
            boolean zDecodeBooleanElement7 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 6);
            boolean zDecodeBooleanElement8 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 7);
            boolean zDecodeBooleanElement9 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 8);
            boolean zDecodeBooleanElement10 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 9);
            attachmentClassificationType = attachmentClassificationType2;
            attachmentHeader = attachmentHeader2;
            zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 10);
            z = zDecodeBooleanElement10;
            z2 = zDecodeBooleanElement8;
            z7 = zDecodeBooleanElement7;
            z5 = zDecodeBooleanElement6;
            zDecodeBooleanElement = zDecodeBooleanElement4;
            z3 = zDecodeBooleanElement9;
            z4 = zDecodeBooleanElement5;
            z6 = zDecodeBooleanElement3;
            i = 2047;
        } else {
            boolean z8 = true;
            boolean zDecodeBooleanElement11 = false;
            boolean zDecodeBooleanElement12 = false;
            boolean zDecodeBooleanElement13 = false;
            boolean zDecodeBooleanElement14 = false;
            zDecodeBooleanElement = false;
            boolean zDecodeBooleanElement15 = false;
            boolean zDecodeBooleanElement16 = false;
            boolean zDecodeBooleanElement17 = false;
            AttachmentHeader attachmentHeader3 = null;
            AttachmentClassificationType attachmentClassificationType3 = null;
            boolean zDecodeBooleanElement18 = false;
            while (z8) {
                int i7 = i5;
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z8 = false;
                        i2 = 10;
                        i3 = 9;
                        i4 = 7;
                        i5 = 1;
                        break;
                    case 0:
                        attachmentHeader3 = (AttachmentHeader) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, AttachmentHeader$$serializer.INSTANCE, attachmentHeader3);
                        i6 |= 1;
                        i2 = 10;
                        i3 = 9;
                        i4 = 7;
                        i5 = 1;
                        break;
                    case 1:
                        attachmentClassificationType3 = (AttachmentClassificationType) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i7, (DeserializationStrategy) lazyArr[i7].getValue(), attachmentClassificationType3);
                        i6 |= 2;
                        i5 = i7;
                        i2 = 10;
                        i3 = 9;
                        break;
                    case 2:
                        zDecodeBooleanElement17 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 2);
                        i6 |= 4;
                        i5 = i7;
                        break;
                    case 3:
                        zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 3);
                        i6 |= 8;
                        i5 = i7;
                        break;
                    case 4:
                        zDecodeBooleanElement16 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 4);
                        i6 |= 16;
                        i5 = i7;
                        break;
                    case 5:
                        zDecodeBooleanElement14 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 5);
                        i6 |= 32;
                        i5 = i7;
                        break;
                    case 6:
                        zDecodeBooleanElement13 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 6);
                        i6 |= 64;
                        i5 = i7;
                        break;
                    case 7:
                        zDecodeBooleanElement12 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, i4);
                        i6 |= 128;
                        i5 = i7;
                        break;
                    case 8:
                        zDecodeBooleanElement15 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 8);
                        i6 |= 256;
                        i5 = i7;
                        break;
                    case 9:
                        zDecodeBooleanElement18 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, i3);
                        i6 |= 512;
                        i5 = i7;
                        break;
                    case 10:
                        zDecodeBooleanElement11 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, i2);
                        i6 |= 1024;
                        i5 = i7;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            AttachmentHeader attachmentHeader4 = attachmentHeader3;
            AttachmentClassificationType attachmentClassificationType4 = attachmentClassificationType3;
            zDecodeBooleanElement2 = zDecodeBooleanElement11;
            z = zDecodeBooleanElement18;
            z2 = zDecodeBooleanElement12;
            z3 = zDecodeBooleanElement15;
            z4 = zDecodeBooleanElement16;
            attachmentHeader = attachmentHeader4;
            i = i6;
            z5 = zDecodeBooleanElement14;
            z6 = zDecodeBooleanElement17;
            z7 = zDecodeBooleanElement13;
            attachmentClassificationType = attachmentClassificationType4;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new WorkfilePhotoModel(i, attachmentHeader, attachmentClassificationType, z6, zDecodeBooleanElement, z4, z5, z7, z2, z3, z, zDecodeBooleanElement2, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, WorkfilePhotoModel value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        WorkfilePhotoModel.write$Self$workfileCommon(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
