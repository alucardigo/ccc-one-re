package com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn;

import com.cccis.cccone.domainObjects.rfcloud.repairer.Repairer;
import com.cccis.cccone.domainObjects.rfcloud.repairer.Repairer$$serializer;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardLaborAccount;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardLaborAccount$$serializer;
import com.cccis.cccone.xrfmobile.common.workfileSearch.WorkfileSearchItemModel;
import com.cccis.cccone.xrfmobile.common.workfileSearch.WorkfileSearchItemModel$$serializer;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.DropDownFieldProperty;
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

/* JADX INFO: compiled from: TimeClockRepairOrderModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0086\u0080\u0004¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0080\u0004J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0086\u0080\u0004R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/TimeClockRepairOrderModel.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/TimeClockRepairOrderModel;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class TimeClockRepairOrderModel$$serializer implements GeneratedSerializer<TimeClockRepairOrderModel> {
    public static final TimeClockRepairOrderModel$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        TimeClockRepairOrderModel$$serializer timeClockRepairOrderModel$$serializer = new TimeClockRepairOrderModel$$serializer();
        INSTANCE = timeClockRepairOrderModel$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.TimeClockRepairOrderModel", timeClockRepairOrderModel$$serializer, 8);
        pluginGeneratedSerialDescriptor.addElement("repairer", false);
        pluginGeneratedSerialDescriptor.addElement("isSelected", true);
        pluginGeneratedSerialDescriptor.addElement("imageLoadState", true);
        pluginGeneratedSerialDescriptor.addElement("searchItem", false);
        pluginGeneratedSerialDescriptor.addElement("isAssignedToCurrentUser", true);
        pluginGeneratedSerialDescriptor.addElement("laborAccounts", true);
        pluginGeneratedSerialDescriptor.addElement("selectedLaborAccount", true);
        pluginGeneratedSerialDescriptor.addElement("laborTypeDropDownModel", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private TimeClockRepairOrderModel$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr = TimeClockRepairOrderModel.$childSerializers;
        return new KSerializer[]{Repairer$$serializer.INSTANCE, BooleanSerializer.INSTANCE, lazyArr[2].getValue(), WorkfileSearchItemModel$$serializer.INSTANCE, BooleanSerializer.INSTANCE, lazyArr[5].getValue(), BuiltinSerializersKt.getNullable(TimecardLaborAccount$$serializer.INSTANCE), lazyArr[7].getValue()};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final TimeClockRepairOrderModel deserialize(Decoder decoder) {
        DropDownFieldProperty dropDownFieldProperty;
        int i;
        WorkfileSearchItemModel workfileSearchItemModel;
        ImageLoadState imageLoadState;
        TimecardLaborAccount timecardLaborAccount;
        Repairer repairer;
        List list;
        boolean zDecodeBooleanElement;
        boolean z;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        Lazy[] lazyArr = TimeClockRepairOrderModel.$childSerializers;
        int i2 = 6;
        int i3 = 7;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            Repairer repairer2 = (Repairer) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 0, Repairer$$serializer.INSTANCE, null);
            zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 1);
            ImageLoadState imageLoadState2 = (ImageLoadState) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 2, (DeserializationStrategy) lazyArr[2].getValue(), null);
            WorkfileSearchItemModel workfileSearchItemModel2 = (WorkfileSearchItemModel) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 3, WorkfileSearchItemModel$$serializer.INSTANCE, null);
            boolean zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 4);
            List list2 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 5, (DeserializationStrategy) lazyArr[5].getValue(), null);
            TimecardLaborAccount timecardLaborAccount2 = (TimecardLaborAccount) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, TimecardLaborAccount$$serializer.INSTANCE, null);
            dropDownFieldProperty = (DropDownFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 7, (DeserializationStrategy) lazyArr[7].getValue(), null);
            timecardLaborAccount = timecardLaborAccount2;
            workfileSearchItemModel = workfileSearchItemModel2;
            z = zDecodeBooleanElement2;
            list = list2;
            imageLoadState = imageLoadState2;
            repairer = repairer2;
            i = 255;
        } else {
            int i4 = 2;
            boolean z2 = true;
            boolean zDecodeBooleanElement3 = false;
            boolean zDecodeBooleanElement4 = false;
            DropDownFieldProperty dropDownFieldProperty2 = null;
            TimecardLaborAccount timecardLaborAccount3 = null;
            List list3 = null;
            Repairer repairer3 = null;
            ImageLoadState imageLoadState3 = null;
            int i5 = 0;
            WorkfileSearchItemModel workfileSearchItemModel3 = null;
            while (z2) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z2 = false;
                        i3 = 7;
                        break;
                    case 0:
                        repairer3 = (Repairer) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 0, Repairer$$serializer.INSTANCE, repairer3);
                        i5 |= 1;
                        i4 = i4;
                        i2 = 6;
                        i3 = 7;
                        break;
                    case 1:
                        zDecodeBooleanElement4 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 1);
                        i5 |= 2;
                        i2 = 6;
                        i3 = 7;
                        break;
                    case 2:
                        imageLoadState3 = (ImageLoadState) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i4, (DeserializationStrategy) lazyArr[i4].getValue(), imageLoadState3);
                        i5 |= 4;
                        i2 = 6;
                        i3 = 7;
                        break;
                    case 3:
                        workfileSearchItemModel3 = (WorkfileSearchItemModel) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 3, WorkfileSearchItemModel$$serializer.INSTANCE, workfileSearchItemModel3);
                        i5 |= 8;
                        i2 = 6;
                        i3 = 7;
                        break;
                    case 4:
                        zDecodeBooleanElement3 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 4);
                        i5 |= 16;
                        break;
                    case 5:
                        list3 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 5, (DeserializationStrategy) lazyArr[5].getValue(), list3);
                        i5 |= 32;
                        break;
                    case 6:
                        timecardLaborAccount3 = (TimecardLaborAccount) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i2, TimecardLaborAccount$$serializer.INSTANCE, timecardLaborAccount3);
                        i5 |= 64;
                        break;
                    case 7:
                        dropDownFieldProperty2 = (DropDownFieldProperty) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i3, (DeserializationStrategy) lazyArr[i3].getValue(), dropDownFieldProperty2);
                        i5 |= 128;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            dropDownFieldProperty = dropDownFieldProperty2;
            i = i5;
            workfileSearchItemModel = workfileSearchItemModel3;
            imageLoadState = imageLoadState3;
            timecardLaborAccount = timecardLaborAccount3;
            repairer = repairer3;
            list = list3;
            zDecodeBooleanElement = zDecodeBooleanElement4;
            z = zDecodeBooleanElement3;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new TimeClockRepairOrderModel(i, repairer, zDecodeBooleanElement, imageLoadState, workfileSearchItemModel, z, list, timecardLaborAccount, dropDownFieldProperty, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, TimeClockRepairOrderModel value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        TimeClockRepairOrderModel.write$Self$timemanagement(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
