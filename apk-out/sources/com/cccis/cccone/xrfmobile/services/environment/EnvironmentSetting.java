package com.cccis.cccone.xrfmobile.services.environment;

import com.google.android.gms.common.internal.ImagesContract;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: EnvironmentSetting.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b.\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 V2\u00020\u0001:\u0002UVBo\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bB\u009b\u0001\b\u0010\u0012\u0006\u0010\u001c\u001a\u00020\u001d\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b\u001a\u0010 J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0005HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\tHÆ\u0003J\t\u0010@\u001a\u00020\u000bHÆ\u0003J\t\u0010A\u001a\u00020\rHÆ\u0003J\t\u0010B\u001a\u00020\u000fHÆ\u0003J\t\u0010C\u001a\u00020\u0011HÆ\u0003J\t\u0010D\u001a\u00020\u0013HÆ\u0003J\t\u0010E\u001a\u00020\u0015HÆ\u0003J\t\u0010F\u001a\u00020\u0017HÆ\u0003J\t\u0010G\u001a\u00020\u0019HÆ\u0003J\u008b\u0001\u0010H\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u0019HÆ\u0001J\u0014\u0010I\u001a\u00020\u00052\b\u0010J\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010K\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010L\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010M\u001a\u00020N2\u0006\u0010O\u001a\u00020\u00002\u0006\u0010P\u001a\u00020Q2\u0006\u0010R\u001a\u00020SH\u0001¢\u0006\u0002\bTR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\"R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\"R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:¨\u0006W"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/environment/EnvironmentSetting;", "", "name", "", "selected", "", ImagesContract.URL, "attachmentDownloadUrl", "oktaConfigInfo", "Lcom/cccis/cccone/xrfmobile/services/environment/OktaConfig;", "diagnosticScanServiceInfo", "Lcom/cccis/cccone/xrfmobile/services/environment/DiagnosticScanServiceInfo;", "eaasConfig", "Lcom/cccis/cccone/xrfmobile/services/environment/EaasConfig;", "repairMethodsConfig", "Lcom/cccis/cccone/xrfmobile/services/environment/RepairMethodsConfig;", "cloudServicesConfig", "Lcom/cccis/cccone/xrfmobile/services/environment/CloudServicesConfig;", "oneCoreConfig", "Lcom/cccis/cccone/xrfmobile/services/environment/OneCoreConfig;", "pendoConfig", "Lcom/cccis/cccone/xrfmobile/services/environment/PendoConfig;", "partsServiceConfig", "Lcom/cccis/cccone/xrfmobile/services/environment/PartsServiceConfig;", "timeManagementConfig", "Lcom/cccis/cccone/xrfmobile/services/environment/TimeManagementConfig;", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/xrfmobile/services/environment/OktaConfig;Lcom/cccis/cccone/xrfmobile/services/environment/DiagnosticScanServiceInfo;Lcom/cccis/cccone/xrfmobile/services/environment/EaasConfig;Lcom/cccis/cccone/xrfmobile/services/environment/RepairMethodsConfig;Lcom/cccis/cccone/xrfmobile/services/environment/CloudServicesConfig;Lcom/cccis/cccone/xrfmobile/services/environment/OneCoreConfig;Lcom/cccis/cccone/xrfmobile/services/environment/PendoConfig;Lcom/cccis/cccone/xrfmobile/services/environment/PartsServiceConfig;Lcom/cccis/cccone/xrfmobile/services/environment/TimeManagementConfig;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/xrfmobile/services/environment/OktaConfig;Lcom/cccis/cccone/xrfmobile/services/environment/DiagnosticScanServiceInfo;Lcom/cccis/cccone/xrfmobile/services/environment/EaasConfig;Lcom/cccis/cccone/xrfmobile/services/environment/RepairMethodsConfig;Lcom/cccis/cccone/xrfmobile/services/environment/CloudServicesConfig;Lcom/cccis/cccone/xrfmobile/services/environment/OneCoreConfig;Lcom/cccis/cccone/xrfmobile/services/environment/PendoConfig;Lcom/cccis/cccone/xrfmobile/services/environment/PartsServiceConfig;Lcom/cccis/cccone/xrfmobile/services/environment/TimeManagementConfig;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getName", "()Ljava/lang/String;", "getSelected", "()Z", "setSelected", "(Z)V", "getUrl", "getAttachmentDownloadUrl", "getOktaConfigInfo", "()Lcom/cccis/cccone/xrfmobile/services/environment/OktaConfig;", "getDiagnosticScanServiceInfo", "()Lcom/cccis/cccone/xrfmobile/services/environment/DiagnosticScanServiceInfo;", "getEaasConfig", "()Lcom/cccis/cccone/xrfmobile/services/environment/EaasConfig;", "getRepairMethodsConfig", "()Lcom/cccis/cccone/xrfmobile/services/environment/RepairMethodsConfig;", "getCloudServicesConfig", "()Lcom/cccis/cccone/xrfmobile/services/environment/CloudServicesConfig;", "getOneCoreConfig", "()Lcom/cccis/cccone/xrfmobile/services/environment/OneCoreConfig;", "getPendoConfig", "()Lcom/cccis/cccone/xrfmobile/services/environment/PendoConfig;", "getPartsServiceConfig", "()Lcom/cccis/cccone/xrfmobile/services/environment/PartsServiceConfig;", "getTimeManagementConfig", "()Lcom/cccis/cccone/xrfmobile/services/environment/TimeManagementConfig;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$services", "$serializer", "Companion", "services"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class EnvironmentSetting {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String attachmentDownloadUrl;
    private final CloudServicesConfig cloudServicesConfig;
    private final DiagnosticScanServiceInfo diagnosticScanServiceInfo;
    private final EaasConfig eaasConfig;
    private final String name;
    private final OktaConfig oktaConfigInfo;
    private final OneCoreConfig oneCoreConfig;
    private final PartsServiceConfig partsServiceConfig;
    private final PendoConfig pendoConfig;
    private final RepairMethodsConfig repairMethodsConfig;
    private boolean selected;
    private final TimeManagementConfig timeManagementConfig;
    private final String url;

    public static /* synthetic */ EnvironmentSetting copy$default(EnvironmentSetting environmentSetting, String str, boolean z, String str2, String str3, OktaConfig oktaConfig, DiagnosticScanServiceInfo diagnosticScanServiceInfo, EaasConfig eaasConfig, RepairMethodsConfig repairMethodsConfig, CloudServicesConfig cloudServicesConfig, OneCoreConfig oneCoreConfig, PendoConfig pendoConfig, PartsServiceConfig partsServiceConfig, TimeManagementConfig timeManagementConfig, int i, Object obj) {
        if ((i & 1) != 0) {
            str = environmentSetting.name;
        }
        return environmentSetting.copy(str, (i & 2) != 0 ? environmentSetting.selected : z, (i & 4) != 0 ? environmentSetting.url : str2, (i & 8) != 0 ? environmentSetting.attachmentDownloadUrl : str3, (i & 16) != 0 ? environmentSetting.oktaConfigInfo : oktaConfig, (i & 32) != 0 ? environmentSetting.diagnosticScanServiceInfo : diagnosticScanServiceInfo, (i & 64) != 0 ? environmentSetting.eaasConfig : eaasConfig, (i & 128) != 0 ? environmentSetting.repairMethodsConfig : repairMethodsConfig, (i & 256) != 0 ? environmentSetting.cloudServicesConfig : cloudServicesConfig, (i & 512) != 0 ? environmentSetting.oneCoreConfig : oneCoreConfig, (i & 1024) != 0 ? environmentSetting.pendoConfig : pendoConfig, (i & 2048) != 0 ? environmentSetting.partsServiceConfig : partsServiceConfig, (i & 4096) != 0 ? environmentSetting.timeManagementConfig : timeManagementConfig);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final OneCoreConfig getOneCoreConfig() {
        return this.oneCoreConfig;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final PendoConfig getPendoConfig() {
        return this.pendoConfig;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final PartsServiceConfig getPartsServiceConfig() {
        return this.partsServiceConfig;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final TimeManagementConfig getTimeManagementConfig() {
        return this.timeManagementConfig;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getSelected() {
        return this.selected;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAttachmentDownloadUrl() {
        return this.attachmentDownloadUrl;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final OktaConfig getOktaConfigInfo() {
        return this.oktaConfigInfo;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final DiagnosticScanServiceInfo getDiagnosticScanServiceInfo() {
        return this.diagnosticScanServiceInfo;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final EaasConfig getEaasConfig() {
        return this.eaasConfig;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final RepairMethodsConfig getRepairMethodsConfig() {
        return this.repairMethodsConfig;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final CloudServicesConfig getCloudServicesConfig() {
        return this.cloudServicesConfig;
    }

    public final EnvironmentSetting copy(String name, boolean selected, String url, String attachmentDownloadUrl, OktaConfig oktaConfigInfo, DiagnosticScanServiceInfo diagnosticScanServiceInfo, EaasConfig eaasConfig, RepairMethodsConfig repairMethodsConfig, CloudServicesConfig cloudServicesConfig, OneCoreConfig oneCoreConfig, PendoConfig pendoConfig, PartsServiceConfig partsServiceConfig, TimeManagementConfig timeManagementConfig) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(attachmentDownloadUrl, "attachmentDownloadUrl");
        Intrinsics.checkNotNullParameter(oktaConfigInfo, "oktaConfigInfo");
        Intrinsics.checkNotNullParameter(diagnosticScanServiceInfo, "diagnosticScanServiceInfo");
        Intrinsics.checkNotNullParameter(eaasConfig, "eaasConfig");
        Intrinsics.checkNotNullParameter(repairMethodsConfig, "repairMethodsConfig");
        Intrinsics.checkNotNullParameter(cloudServicesConfig, "cloudServicesConfig");
        Intrinsics.checkNotNullParameter(oneCoreConfig, "oneCoreConfig");
        Intrinsics.checkNotNullParameter(pendoConfig, "pendoConfig");
        Intrinsics.checkNotNullParameter(partsServiceConfig, "partsServiceConfig");
        Intrinsics.checkNotNullParameter(timeManagementConfig, "timeManagementConfig");
        return new EnvironmentSetting(name, selected, url, attachmentDownloadUrl, oktaConfigInfo, diagnosticScanServiceInfo, eaasConfig, repairMethodsConfig, cloudServicesConfig, oneCoreConfig, pendoConfig, partsServiceConfig, timeManagementConfig);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EnvironmentSetting)) {
            return false;
        }
        EnvironmentSetting environmentSetting = (EnvironmentSetting) other;
        return Intrinsics.areEqual(this.name, environmentSetting.name) && this.selected == environmentSetting.selected && Intrinsics.areEqual(this.url, environmentSetting.url) && Intrinsics.areEqual(this.attachmentDownloadUrl, environmentSetting.attachmentDownloadUrl) && Intrinsics.areEqual(this.oktaConfigInfo, environmentSetting.oktaConfigInfo) && Intrinsics.areEqual(this.diagnosticScanServiceInfo, environmentSetting.diagnosticScanServiceInfo) && Intrinsics.areEqual(this.eaasConfig, environmentSetting.eaasConfig) && Intrinsics.areEqual(this.repairMethodsConfig, environmentSetting.repairMethodsConfig) && Intrinsics.areEqual(this.cloudServicesConfig, environmentSetting.cloudServicesConfig) && Intrinsics.areEqual(this.oneCoreConfig, environmentSetting.oneCoreConfig) && Intrinsics.areEqual(this.pendoConfig, environmentSetting.pendoConfig) && Intrinsics.areEqual(this.partsServiceConfig, environmentSetting.partsServiceConfig) && Intrinsics.areEqual(this.timeManagementConfig, environmentSetting.timeManagementConfig);
    }

    public int hashCode() {
        return (((((((((((((((((((((((this.name.hashCode() * 31) + Boolean.hashCode(this.selected)) * 31) + this.url.hashCode()) * 31) + this.attachmentDownloadUrl.hashCode()) * 31) + this.oktaConfigInfo.hashCode()) * 31) + this.diagnosticScanServiceInfo.hashCode()) * 31) + this.eaasConfig.hashCode()) * 31) + this.repairMethodsConfig.hashCode()) * 31) + this.cloudServicesConfig.hashCode()) * 31) + this.oneCoreConfig.hashCode()) * 31) + this.pendoConfig.hashCode()) * 31) + this.partsServiceConfig.hashCode()) * 31) + this.timeManagementConfig.hashCode();
    }

    public String toString() {
        return "EnvironmentSetting(name=" + this.name + ", selected=" + this.selected + ", url=" + this.url + ", attachmentDownloadUrl=" + this.attachmentDownloadUrl + ", oktaConfigInfo=" + this.oktaConfigInfo + ", diagnosticScanServiceInfo=" + this.diagnosticScanServiceInfo + ", eaasConfig=" + this.eaasConfig + ", repairMethodsConfig=" + this.repairMethodsConfig + ", cloudServicesConfig=" + this.cloudServicesConfig + ", oneCoreConfig=" + this.oneCoreConfig + ", pendoConfig=" + this.pendoConfig + ", partsServiceConfig=" + this.partsServiceConfig + ", timeManagementConfig=" + this.timeManagementConfig + ")";
    }

    /* JADX INFO: compiled from: EnvironmentSetting.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/environment/EnvironmentSetting$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/xrfmobile/services/environment/EnvironmentSetting;", "services"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<EnvironmentSetting> serializer() {
            return EnvironmentSetting$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ EnvironmentSetting(int i, String str, boolean z, String str2, String str3, OktaConfig oktaConfig, DiagnosticScanServiceInfo diagnosticScanServiceInfo, EaasConfig eaasConfig, RepairMethodsConfig repairMethodsConfig, CloudServicesConfig cloudServicesConfig, OneCoreConfig oneCoreConfig, PendoConfig pendoConfig, PartsServiceConfig partsServiceConfig, TimeManagementConfig timeManagementConfig, SerializationConstructorMarker serializationConstructorMarker) {
        if (8191 != (i & 8191)) {
            PluginExceptionsKt.throwMissingFieldException(i, 8191, EnvironmentSetting$$serializer.INSTANCE.getDescriptor());
        }
        this.name = str;
        this.selected = z;
        this.url = str2;
        this.attachmentDownloadUrl = str3;
        this.oktaConfigInfo = oktaConfig;
        this.diagnosticScanServiceInfo = diagnosticScanServiceInfo;
        this.eaasConfig = eaasConfig;
        this.repairMethodsConfig = repairMethodsConfig;
        this.cloudServicesConfig = cloudServicesConfig;
        this.oneCoreConfig = oneCoreConfig;
        this.pendoConfig = pendoConfig;
        this.partsServiceConfig = partsServiceConfig;
        this.timeManagementConfig = timeManagementConfig;
    }

    public EnvironmentSetting(String name, boolean z, String url, String attachmentDownloadUrl, OktaConfig oktaConfigInfo, DiagnosticScanServiceInfo diagnosticScanServiceInfo, EaasConfig eaasConfig, RepairMethodsConfig repairMethodsConfig, CloudServicesConfig cloudServicesConfig, OneCoreConfig oneCoreConfig, PendoConfig pendoConfig, PartsServiceConfig partsServiceConfig, TimeManagementConfig timeManagementConfig) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(attachmentDownloadUrl, "attachmentDownloadUrl");
        Intrinsics.checkNotNullParameter(oktaConfigInfo, "oktaConfigInfo");
        Intrinsics.checkNotNullParameter(diagnosticScanServiceInfo, "diagnosticScanServiceInfo");
        Intrinsics.checkNotNullParameter(eaasConfig, "eaasConfig");
        Intrinsics.checkNotNullParameter(repairMethodsConfig, "repairMethodsConfig");
        Intrinsics.checkNotNullParameter(cloudServicesConfig, "cloudServicesConfig");
        Intrinsics.checkNotNullParameter(oneCoreConfig, "oneCoreConfig");
        Intrinsics.checkNotNullParameter(pendoConfig, "pendoConfig");
        Intrinsics.checkNotNullParameter(partsServiceConfig, "partsServiceConfig");
        Intrinsics.checkNotNullParameter(timeManagementConfig, "timeManagementConfig");
        this.name = name;
        this.selected = z;
        this.url = url;
        this.attachmentDownloadUrl = attachmentDownloadUrl;
        this.oktaConfigInfo = oktaConfigInfo;
        this.diagnosticScanServiceInfo = diagnosticScanServiceInfo;
        this.eaasConfig = eaasConfig;
        this.repairMethodsConfig = repairMethodsConfig;
        this.cloudServicesConfig = cloudServicesConfig;
        this.oneCoreConfig = oneCoreConfig;
        this.pendoConfig = pendoConfig;
        this.partsServiceConfig = partsServiceConfig;
        this.timeManagementConfig = timeManagementConfig;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$services(EnvironmentSetting self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.name);
        output.encodeBooleanElement(serialDesc, 1, self.selected);
        output.encodeStringElement(serialDesc, 2, self.url);
        output.encodeStringElement(serialDesc, 3, self.attachmentDownloadUrl);
        output.encodeSerializableElement(serialDesc, 4, OktaConfig$$serializer.INSTANCE, self.oktaConfigInfo);
        output.encodeSerializableElement(serialDesc, 5, DiagnosticScanServiceInfo$$serializer.INSTANCE, self.diagnosticScanServiceInfo);
        output.encodeSerializableElement(serialDesc, 6, EaasConfig$$serializer.INSTANCE, self.eaasConfig);
        output.encodeSerializableElement(serialDesc, 7, RepairMethodsConfig$$serializer.INSTANCE, self.repairMethodsConfig);
        output.encodeSerializableElement(serialDesc, 8, CloudServicesConfig$$serializer.INSTANCE, self.cloudServicesConfig);
        output.encodeSerializableElement(serialDesc, 9, OneCoreConfig$$serializer.INSTANCE, self.oneCoreConfig);
        output.encodeSerializableElement(serialDesc, 10, PendoConfig$$serializer.INSTANCE, self.pendoConfig);
        output.encodeSerializableElement(serialDesc, 11, PartsServiceConfig$$serializer.INSTANCE, self.partsServiceConfig);
        output.encodeSerializableElement(serialDesc, 12, TimeManagementConfig$$serializer.INSTANCE, self.timeManagementConfig);
    }

    public final String getName() {
        return this.name;
    }

    public final boolean getSelected() {
        return this.selected;
    }

    public final void setSelected(boolean z) {
        this.selected = z;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getAttachmentDownloadUrl() {
        return this.attachmentDownloadUrl;
    }

    public final OktaConfig getOktaConfigInfo() {
        return this.oktaConfigInfo;
    }

    public final DiagnosticScanServiceInfo getDiagnosticScanServiceInfo() {
        return this.diagnosticScanServiceInfo;
    }

    public final EaasConfig getEaasConfig() {
        return this.eaasConfig;
    }

    public final RepairMethodsConfig getRepairMethodsConfig() {
        return this.repairMethodsConfig;
    }

    public final CloudServicesConfig getCloudServicesConfig() {
        return this.cloudServicesConfig;
    }

    public final OneCoreConfig getOneCoreConfig() {
        return this.oneCoreConfig;
    }

    public final PendoConfig getPendoConfig() {
        return this.pendoConfig;
    }

    public final PartsServiceConfig getPartsServiceConfig() {
        return this.partsServiceConfig;
    }

    public final TimeManagementConfig getTimeManagementConfig() {
        return this.timeManagementConfig;
    }
}
