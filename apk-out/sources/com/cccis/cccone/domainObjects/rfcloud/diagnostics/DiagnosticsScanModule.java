package com.cccis.cccone.domainObjects.rfcloud.diagnostics;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: DiagnosticScanModule.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 82\u00020\u0001:\u000278B\u0007¢\u0006\u0004\b\u0002\u0010\u0003By\b\u0016\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\n\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0002\u0010\u0012B}\b\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\n\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0002\u0010\u0017J%\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\u00002\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u000205H\u0001¢\u0006\u0002\b6R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u001bR\u001e\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\"\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010$\"\u0004\b(\u0010&R\"\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010$\"\u0004\b*\u0010&R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0019\"\u0004\b,\u0010\u001bR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u0019\"\u0004\b.\u0010\u001b¨\u00069"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticsScanModule;", "", "<init>", "()V", "moduleName", "", "interfaceName", "scanCompleted", "", "dtc", "", "Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticTroubleCode;", "datalist", "Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticsScanModuleData;", "specialFunctions", "Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticSpecialFunction;", "moduleId", "scanStatus", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getModuleName", "()Ljava/lang/String;", "setModuleName", "(Ljava/lang/String;)V", "getInterfaceName", "setInterfaceName", "getScanCompleted", "()Ljava/lang/Boolean;", "setScanCompleted", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getDtc", "()Ljava/util/List;", "setDtc", "(Ljava/util/List;)V", "getDatalist", "setDatalist", "getSpecialFunctions", "setSpecialFunctions", "getModuleId", "setModuleId", "getScanStatus", "setScanStatus", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$domainObjects", "$serializer", "Companion", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final class DiagnosticsScanModule {
    private List<DiagnosticsScanModuleData> datalist;
    private List<DiagnosticTroubleCode> dtc;
    private String interfaceName;
    private String moduleId;
    private String moduleName;
    private Boolean scanCompleted;
    private String scanStatus;
    private List<DiagnosticSpecialFunction> specialFunctions;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.domainObjects.rfcloud.diagnostics.DiagnosticsScanModule$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return DiagnosticsScanModule._childSerializers$_anonymous_();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.domainObjects.rfcloud.diagnostics.DiagnosticsScanModule$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return DiagnosticsScanModule._childSerializers$_anonymous_$0();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.domainObjects.rfcloud.diagnostics.DiagnosticsScanModule$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return DiagnosticsScanModule._childSerializers$_anonymous_$1();
        }
    }), null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(DiagnosticTroubleCode$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ArrayListSerializer(DiagnosticsScanModuleData$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return new ArrayListSerializer(DiagnosticSpecialFunction$$serializer.INSTANCE);
    }

    /* JADX INFO: compiled from: DiagnosticScanModule.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticsScanModule$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticsScanModule;", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<DiagnosticsScanModule> serializer() {
            return DiagnosticsScanModule$$serializer.INSTANCE;
        }
    }

    public DiagnosticsScanModule() {
        this.moduleName = "";
    }

    public /* synthetic */ DiagnosticsScanModule(int i, String str, String str2, Boolean bool, List list, List list2, List list3, String str3, String str4, SerializationConstructorMarker serializationConstructorMarker) {
        this.moduleName = (i & 1) == 0 ? "" : str;
        if ((i & 2) == 0) {
            this.interfaceName = null;
        } else {
            this.interfaceName = str2;
        }
        if ((i & 4) == 0) {
            this.scanCompleted = null;
        } else {
            this.scanCompleted = bool;
        }
        if ((i & 8) == 0) {
            this.dtc = null;
        } else {
            this.dtc = list;
        }
        if ((i & 16) == 0) {
            this.datalist = null;
        } else {
            this.datalist = list2;
        }
        if ((i & 32) == 0) {
            this.specialFunctions = null;
        } else {
            this.specialFunctions = list3;
        }
        if ((i & 64) == 0) {
            this.moduleId = null;
        } else {
            this.moduleId = str3;
        }
        if ((i & 128) == 0) {
            this.scanStatus = null;
        } else {
            this.scanStatus = str4;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$domainObjects(DiagnosticsScanModule self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.moduleName, "")) {
            output.encodeStringElement(serialDesc, 0, self.moduleName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.interfaceName != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.interfaceName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.scanCompleted != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, BooleanSerializer.INSTANCE, self.scanCompleted);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.dtc != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.dtc);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.datalist != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.datalist);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.specialFunctions != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, lazyArr[5].getValue(), self.specialFunctions);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.moduleId != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, StringSerializer.INSTANCE, self.moduleId);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 7) && self.scanStatus == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 7, StringSerializer.INSTANCE, self.scanStatus);
    }

    public final String getModuleName() {
        return this.moduleName;
    }

    public final void setModuleName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.moduleName = str;
    }

    public final String getInterfaceName() {
        return this.interfaceName;
    }

    public final void setInterfaceName(String str) {
        this.interfaceName = str;
    }

    public final Boolean getScanCompleted() {
        return this.scanCompleted;
    }

    public final void setScanCompleted(Boolean bool) {
        this.scanCompleted = bool;
    }

    public final List<DiagnosticTroubleCode> getDtc() {
        return this.dtc;
    }

    public final void setDtc(List<DiagnosticTroubleCode> list) {
        this.dtc = list;
    }

    public final List<DiagnosticsScanModuleData> getDatalist() {
        return this.datalist;
    }

    public final void setDatalist(List<DiagnosticsScanModuleData> list) {
        this.datalist = list;
    }

    public final List<DiagnosticSpecialFunction> getSpecialFunctions() {
        return this.specialFunctions;
    }

    public final void setSpecialFunctions(List<DiagnosticSpecialFunction> list) {
        this.specialFunctions = list;
    }

    public final String getModuleId() {
        return this.moduleId;
    }

    public final void setModuleId(String str) {
        this.moduleId = str;
    }

    public final String getScanStatus() {
        return this.scanStatus;
    }

    public final void setScanStatus(String str) {
        this.scanStatus = str;
    }

    public /* synthetic */ DiagnosticsScanModule(String str, String str2, Boolean bool, List list, List list2, List list3, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : bool, (i & 8) != 0 ? null : list, (i & 16) != 0 ? null : list2, (i & 32) != 0 ? null : list3, (i & 64) != 0 ? null : str3, (i & 128) != 0 ? null : str4);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DiagnosticsScanModule(String moduleName, String str, Boolean bool, List<DiagnosticTroubleCode> list, List<DiagnosticsScanModuleData> list2, List<DiagnosticSpecialFunction> list3, String str2, String str3) {
        this();
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        this.moduleName = moduleName;
        this.interfaceName = str;
        this.scanCompleted = bool;
        this.dtc = list;
        this.datalist = list2;
        this.specialFunctions = list3;
        this.moduleId = str2;
        this.scanStatus = str3;
    }
}
