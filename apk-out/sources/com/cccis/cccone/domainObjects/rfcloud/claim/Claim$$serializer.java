package com.cccis.cccone.domainObjects.rfcloud.claim;

import com.cccis.cccone.domainObjects.eaas.assignment.AssignmentType;
import com.cccis.cccone.domainObjects.rfcloud.repairOrder.RepairOrderPayerType;
import com.cccis.cccone.domainObjects.rfcloud.workfile.WorkfileContact;
import com.cccis.cccone.domainObjects.rfcloud.workfile.WorkfileContact$$serializer;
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
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: Claim.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0086\u0080\u0004¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0080\u0004J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0086\u0080\u0004R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/cccis/cccone/domainObjects/rfcloud/claim/Claim.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/cccis/cccone/domainObjects/rfcloud/claim/Claim;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class Claim$$serializer implements GeneratedSerializer<Claim> {
    public static final Claim$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        Claim$$serializer claim$$serializer = new Claim$$serializer();
        INSTANCE = claim$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.cccis.cccone.domainObjects.rfcloud.claim.Claim", claim$$serializer, 11);
        pluginGeneratedSerialDescriptor.addElement("claimNumber", true);
        pluginGeneratedSerialDescriptor.addElement("claimTypeId", true);
        pluginGeneratedSerialDescriptor.addElement("insuranceCompany", true);
        pluginGeneratedSerialDescriptor.addElement("payer", true);
        pluginGeneratedSerialDescriptor.addElement("adjuster", true);
        pluginGeneratedSerialDescriptor.addElement("deductibleType", true);
        pluginGeneratedSerialDescriptor.addElement("deductibleAmount", true);
        pluginGeneratedSerialDescriptor.addElement("deductiblePercent", true);
        pluginGeneratedSerialDescriptor.addElement("loss", true);
        pluginGeneratedSerialDescriptor.addElement("assignmentType", true);
        pluginGeneratedSerialDescriptor.addElement("workfileOrigin", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private Claim$$serializer() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr = Claim.$childSerializers;
        return new KSerializer[]{BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[1].getValue()), BuiltinSerializersKt.getNullable(InsuranceCompany$$serializer.INSTANCE), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[3].getValue()), BuiltinSerializersKt.getNullable(WorkfileContact$$serializer.INSTANCE), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[5].getValue()), BuiltinSerializersKt.getNullable(DoubleSerializer.INSTANCE), BuiltinSerializersKt.getNullable(DoubleSerializer.INSTANCE), BuiltinSerializersKt.getNullable(WorkfileInsuranceLoss$$serializer.INSTANCE), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[9].getValue()), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[10].getValue())};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Claim deserialize(Decoder decoder) {
        InsuranceCompany insuranceCompany;
        ClaimType claimType;
        WorkfileInsuranceLoss workfileInsuranceLoss;
        Double d;
        AssignmentType assignmentType;
        InsuranceDeductibleType insuranceDeductibleType;
        WorkfileOrigin workfileOrigin;
        Double d2;
        WorkfileContact workfileContact;
        String str;
        int i;
        RepairOrderPayerType repairOrderPayerType;
        Lazy[] lazyArr;
        Lazy[] lazyArr2;
        Lazy[] lazyArr3;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        Lazy[] lazyArr4 = Claim.$childSerializers;
        int i2 = 10;
        String str2 = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            String str3 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, StringSerializer.INSTANCE, null);
            claimType = (ClaimType) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, (DeserializationStrategy) lazyArr4[1].getValue(), null);
            InsuranceCompany insuranceCompany2 = (InsuranceCompany) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, InsuranceCompany$$serializer.INSTANCE, null);
            RepairOrderPayerType repairOrderPayerType2 = (RepairOrderPayerType) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, (DeserializationStrategy) lazyArr4[3].getValue(), null);
            WorkfileContact workfileContact2 = (WorkfileContact) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, WorkfileContact$$serializer.INSTANCE, null);
            InsuranceDeductibleType insuranceDeductibleType2 = (InsuranceDeductibleType) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, (DeserializationStrategy) lazyArr4[5].getValue(), null);
            Double d3 = (Double) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, DoubleSerializer.INSTANCE, null);
            Double d4 = (Double) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, DoubleSerializer.INSTANCE, null);
            WorkfileInsuranceLoss workfileInsuranceLoss2 = (WorkfileInsuranceLoss) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, WorkfileInsuranceLoss$$serializer.INSTANCE, null);
            AssignmentType assignmentType2 = (AssignmentType) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, (DeserializationStrategy) lazyArr4[9].getValue(), null);
            workfileOrigin = (WorkfileOrigin) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 10, (DeserializationStrategy) lazyArr4[10].getValue(), null);
            d = d4;
            d2 = d3;
            workfileInsuranceLoss = workfileInsuranceLoss2;
            workfileContact = workfileContact2;
            insuranceCompany = insuranceCompany2;
            assignmentType = assignmentType2;
            insuranceDeductibleType = insuranceDeductibleType2;
            repairOrderPayerType = repairOrderPayerType2;
            str = str3;
            i = 2047;
        } else {
            int i3 = 9;
            int i4 = 5;
            int i5 = 3;
            int i6 = 1;
            boolean z = true;
            int i7 = 0;
            WorkfileInsuranceLoss workfileInsuranceLoss3 = null;
            Double d5 = null;
            AssignmentType assignmentType3 = null;
            InsuranceDeductibleType insuranceDeductibleType3 = null;
            RepairOrderPayerType repairOrderPayerType3 = null;
            WorkfileOrigin workfileOrigin2 = null;
            Double d6 = null;
            WorkfileContact workfileContact3 = null;
            InsuranceCompany insuranceCompany3 = null;
            ClaimType claimType2 = null;
            while (z) {
                int i8 = i2;
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z = false;
                        lazyArr4 = lazyArr4;
                        i6 = 1;
                        i2 = 10;
                        i5 = 3;
                        i4 = 5;
                        i3 = 9;
                        break;
                    case 0:
                        str2 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 0, StringSerializer.INSTANCE, str2);
                        i7 |= 1;
                        lazyArr4 = lazyArr4;
                        i6 = 1;
                        i2 = 10;
                        i5 = 3;
                        i4 = 5;
                        i3 = 9;
                        break;
                    case 1:
                        lazyArr = lazyArr4;
                        claimType2 = (ClaimType) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i6, (DeserializationStrategy) lazyArr[i6].getValue(), claimType2);
                        i7 |= 2;
                        lazyArr4 = lazyArr;
                        i2 = 10;
                        i5 = 3;
                        i4 = 5;
                        i3 = 9;
                        break;
                    case 2:
                        lazyArr = lazyArr4;
                        insuranceCompany3 = (InsuranceCompany) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, InsuranceCompany$$serializer.INSTANCE, insuranceCompany3);
                        i7 |= 4;
                        lazyArr4 = lazyArr;
                        i2 = 10;
                        i5 = 3;
                        i4 = 5;
                        i3 = 9;
                        break;
                    case 3:
                        lazyArr2 = lazyArr4;
                        repairOrderPayerType3 = (RepairOrderPayerType) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i5, (DeserializationStrategy) lazyArr2[i5].getValue(), repairOrderPayerType3);
                        i7 |= 8;
                        lazyArr4 = lazyArr2;
                        i2 = 10;
                        i4 = 5;
                        i3 = 9;
                        break;
                    case 4:
                        lazyArr2 = lazyArr4;
                        workfileContact3 = (WorkfileContact) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, WorkfileContact$$serializer.INSTANCE, workfileContact3);
                        i7 |= 16;
                        lazyArr4 = lazyArr2;
                        i2 = 10;
                        i4 = 5;
                        i3 = 9;
                        break;
                    case 5:
                        lazyArr3 = lazyArr4;
                        insuranceDeductibleType3 = (InsuranceDeductibleType) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i4, (DeserializationStrategy) lazyArr3[i4].getValue(), insuranceDeductibleType3);
                        i7 |= 32;
                        lazyArr4 = lazyArr3;
                        i2 = 10;
                        i3 = 9;
                        break;
                    case 6:
                        lazyArr3 = lazyArr4;
                        d6 = (Double) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 6, DoubleSerializer.INSTANCE, d6);
                        i7 |= 64;
                        lazyArr4 = lazyArr3;
                        i2 = 10;
                        i3 = 9;
                        break;
                    case 7:
                        lazyArr3 = lazyArr4;
                        d5 = (Double) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, DoubleSerializer.INSTANCE, d5);
                        i7 |= 128;
                        lazyArr4 = lazyArr3;
                        i2 = 10;
                        i3 = 9;
                        break;
                    case 8:
                        lazyArr3 = lazyArr4;
                        workfileInsuranceLoss3 = (WorkfileInsuranceLoss) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, WorkfileInsuranceLoss$$serializer.INSTANCE, workfileInsuranceLoss3);
                        i7 |= 256;
                        lazyArr4 = lazyArr3;
                        i2 = 10;
                        i3 = 9;
                        break;
                    case 9:
                        Lazy[] lazyArr5 = lazyArr4;
                        assignmentType3 = (AssignmentType) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i3, (DeserializationStrategy) lazyArr5[i3].getValue(), assignmentType3);
                        i7 |= 512;
                        lazyArr4 = lazyArr5;
                        i2 = 10;
                        break;
                    case 10:
                        workfileOrigin2 = (WorkfileOrigin) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i8, (DeserializationStrategy) lazyArr4[i8].getValue(), workfileOrigin2);
                        i7 |= 1024;
                        i2 = i8;
                        lazyArr4 = lazyArr4;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            ClaimType claimType3 = claimType2;
            insuranceCompany = insuranceCompany3;
            claimType = claimType3;
            workfileInsuranceLoss = workfileInsuranceLoss3;
            d = d5;
            assignmentType = assignmentType3;
            insuranceDeductibleType = insuranceDeductibleType3;
            workfileOrigin = workfileOrigin2;
            d2 = d6;
            workfileContact = workfileContact3;
            str = str2;
            i = i7;
            repairOrderPayerType = repairOrderPayerType3;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new Claim(i, str, claimType, insuranceCompany, repairOrderPayerType, workfileContact, insuranceDeductibleType, d2, d, workfileInsuranceLoss, assignmentType, workfileOrigin, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, Claim value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        Claim.write$Self$domainObjects(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
