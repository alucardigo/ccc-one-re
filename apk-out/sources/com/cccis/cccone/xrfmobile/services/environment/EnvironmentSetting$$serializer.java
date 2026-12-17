package com.cccis.cccone.xrfmobile.services.environment;

import com.google.android.gms.common.internal.ImagesContract;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: EnvironmentSetting.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0086\u0080\u0004¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0080\u0004J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0086\u0080\u0004R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/cccis/cccone/xrfmobile/services/environment/EnvironmentSetting.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/cccis/cccone/xrfmobile/services/environment/EnvironmentSetting;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "services"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public final /* synthetic */ class EnvironmentSetting$$serializer implements GeneratedSerializer<EnvironmentSetting> {
    public static final EnvironmentSetting$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        EnvironmentSetting$$serializer environmentSetting$$serializer = new EnvironmentSetting$$serializer();
        INSTANCE = environmentSetting$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.cccis.cccone.xrfmobile.services.environment.EnvironmentSetting", environmentSetting$$serializer, 13);
        pluginGeneratedSerialDescriptor.addElement("name", false);
        pluginGeneratedSerialDescriptor.addElement("selected", false);
        pluginGeneratedSerialDescriptor.addElement(ImagesContract.URL, false);
        pluginGeneratedSerialDescriptor.addElement("attachmentDownloadUrl", false);
        pluginGeneratedSerialDescriptor.addElement("oktaConfigInfo", false);
        pluginGeneratedSerialDescriptor.addElement("diagnosticScanServiceInfo", false);
        pluginGeneratedSerialDescriptor.addElement("eaasConfig", false);
        pluginGeneratedSerialDescriptor.addElement("repairMethodsConfig", false);
        pluginGeneratedSerialDescriptor.addElement("cloudServicesConfig", false);
        pluginGeneratedSerialDescriptor.addElement("oneCoreConfig", false);
        pluginGeneratedSerialDescriptor.addElement("pendoConfig", false);
        pluginGeneratedSerialDescriptor.addElement("partsServiceConfig", false);
        pluginGeneratedSerialDescriptor.addElement("timeManagementConfig", false);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    private EnvironmentSetting$$serializer() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        return new KSerializer[]{StringSerializer.INSTANCE, BooleanSerializer.INSTANCE, StringSerializer.INSTANCE, StringSerializer.INSTANCE, OktaConfig$$serializer.INSTANCE, DiagnosticScanServiceInfo$$serializer.INSTANCE, EaasConfig$$serializer.INSTANCE, RepairMethodsConfig$$serializer.INSTANCE, CloudServicesConfig$$serializer.INSTANCE, OneCoreConfig$$serializer.INSTANCE, PendoConfig$$serializer.INSTANCE, PartsServiceConfig$$serializer.INSTANCE, TimeManagementConfig$$serializer.INSTANCE};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final EnvironmentSetting deserialize(Decoder decoder) {
        RepairMethodsConfig repairMethodsConfig;
        String str;
        CloudServicesConfig cloudServicesConfig;
        OktaConfig oktaConfig;
        PartsServiceConfig partsServiceConfig;
        PendoConfig pendoConfig;
        TimeManagementConfig timeManagementConfig;
        EaasConfig eaasConfig;
        String str2;
        DiagnosticScanServiceInfo diagnosticScanServiceInfo;
        String str3;
        int i;
        OneCoreConfig oneCoreConfig;
        boolean z;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        int i2 = 11;
        String strDecodeStringElement = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            String strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
            boolean zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 1);
            String strDecodeStringElement3 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 2);
            String strDecodeStringElement4 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 3);
            oktaConfig = (OktaConfig) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 4, OktaConfig$$serializer.INSTANCE, null);
            DiagnosticScanServiceInfo diagnosticScanServiceInfo2 = (DiagnosticScanServiceInfo) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 5, DiagnosticScanServiceInfo$$serializer.INSTANCE, null);
            EaasConfig eaasConfig2 = (EaasConfig) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 6, EaasConfig$$serializer.INSTANCE, null);
            RepairMethodsConfig repairMethodsConfig2 = (RepairMethodsConfig) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 7, RepairMethodsConfig$$serializer.INSTANCE, null);
            CloudServicesConfig cloudServicesConfig2 = (CloudServicesConfig) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 8, CloudServicesConfig$$serializer.INSTANCE, null);
            OneCoreConfig oneCoreConfig2 = (OneCoreConfig) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 9, OneCoreConfig$$serializer.INSTANCE, null);
            PendoConfig pendoConfig2 = (PendoConfig) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 10, PendoConfig$$serializer.INSTANCE, null);
            PartsServiceConfig partsServiceConfig2 = (PartsServiceConfig) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 11, PartsServiceConfig$$serializer.INSTANCE, null);
            timeManagementConfig = (TimeManagementConfig) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 12, TimeManagementConfig$$serializer.INSTANCE, null);
            partsServiceConfig = partsServiceConfig2;
            pendoConfig = pendoConfig2;
            oneCoreConfig = oneCoreConfig2;
            repairMethodsConfig = repairMethodsConfig2;
            cloudServicesConfig = cloudServicesConfig2;
            i = 8191;
            eaasConfig = eaasConfig2;
            str2 = strDecodeStringElement4;
            str = strDecodeStringElement3;
            str3 = strDecodeStringElement2;
            diagnosticScanServiceInfo = diagnosticScanServiceInfo2;
            z = zDecodeBooleanElement;
        } else {
            boolean z2 = true;
            DiagnosticScanServiceInfo diagnosticScanServiceInfo3 = null;
            PartsServiceConfig partsServiceConfig3 = null;
            PendoConfig pendoConfig3 = null;
            OneCoreConfig oneCoreConfig3 = null;
            RepairMethodsConfig repairMethodsConfig3 = null;
            TimeManagementConfig timeManagementConfig2 = null;
            CloudServicesConfig cloudServicesConfig3 = null;
            EaasConfig eaasConfig3 = null;
            String strDecodeStringElement5 = null;
            String strDecodeStringElement6 = null;
            int i3 = 0;
            boolean zDecodeBooleanElement2 = false;
            OktaConfig oktaConfig2 = null;
            while (z2) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z2 = false;
                        break;
                    case 0:
                        i3 |= 1;
                        strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
                        i2 = 11;
                        break;
                    case 1:
                        zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 1);
                        i3 |= 2;
                        i2 = 11;
                        break;
                    case 2:
                        strDecodeStringElement5 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 2);
                        i3 |= 4;
                        i2 = 11;
                        break;
                    case 3:
                        strDecodeStringElement6 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 3);
                        i3 |= 8;
                        i2 = 11;
                        break;
                    case 4:
                        oktaConfig2 = (OktaConfig) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 4, OktaConfig$$serializer.INSTANCE, oktaConfig2);
                        i3 |= 16;
                        i2 = 11;
                        break;
                    case 5:
                        diagnosticScanServiceInfo3 = (DiagnosticScanServiceInfo) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 5, DiagnosticScanServiceInfo$$serializer.INSTANCE, diagnosticScanServiceInfo3);
                        i3 |= 32;
                        i2 = 11;
                        break;
                    case 6:
                        eaasConfig3 = (EaasConfig) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 6, EaasConfig$$serializer.INSTANCE, eaasConfig3);
                        i3 |= 64;
                        i2 = 11;
                        break;
                    case 7:
                        repairMethodsConfig3 = (RepairMethodsConfig) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 7, RepairMethodsConfig$$serializer.INSTANCE, repairMethodsConfig3);
                        i3 |= 128;
                        i2 = 11;
                        break;
                    case 8:
                        cloudServicesConfig3 = (CloudServicesConfig) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 8, CloudServicesConfig$$serializer.INSTANCE, cloudServicesConfig3);
                        i3 |= 256;
                        i2 = 11;
                        break;
                    case 9:
                        oneCoreConfig3 = (OneCoreConfig) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 9, OneCoreConfig$$serializer.INSTANCE, oneCoreConfig3);
                        i3 |= 512;
                        i2 = 11;
                        break;
                    case 10:
                        pendoConfig3 = (PendoConfig) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 10, PendoConfig$$serializer.INSTANCE, pendoConfig3);
                        i3 |= 1024;
                        i2 = 11;
                        break;
                    case 11:
                        partsServiceConfig3 = (PartsServiceConfig) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i2, PartsServiceConfig$$serializer.INSTANCE, partsServiceConfig3);
                        i3 |= 2048;
                        break;
                    case 12:
                        timeManagementConfig2 = (TimeManagementConfig) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 12, TimeManagementConfig$$serializer.INSTANCE, timeManagementConfig2);
                        i3 |= 4096;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            OktaConfig oktaConfig3 = oktaConfig2;
            repairMethodsConfig = repairMethodsConfig3;
            str = strDecodeStringElement5;
            cloudServicesConfig = cloudServicesConfig3;
            oktaConfig = oktaConfig3;
            partsServiceConfig = partsServiceConfig3;
            pendoConfig = pendoConfig3;
            timeManagementConfig = timeManagementConfig2;
            eaasConfig = eaasConfig3;
            str2 = strDecodeStringElement6;
            diagnosticScanServiceInfo = diagnosticScanServiceInfo3;
            str3 = strDecodeStringElement;
            i = i3;
            oneCoreConfig = oneCoreConfig3;
            z = zDecodeBooleanElement2;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new EnvironmentSetting(i, str3, z, str, str2, oktaConfig, diagnosticScanServiceInfo, eaasConfig, repairMethodsConfig, cloudServicesConfig, oneCoreConfig, pendoConfig, partsServiceConfig, timeManagementConfig, null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, EnvironmentSetting value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        EnvironmentSetting.write$Self$services(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public /* bridge */ KSerializer<?>[] typeParametersSerializers() {
        return super.typeParametersSerializers();
    }
}
