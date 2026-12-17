package com.cccis.cccone.xrfmobile.common.vendor;

import com.cccis.cccone.domainObjects.rfcloud.invoice.InvoicePaymentType;
import com.cccis.cccone.domainObjects.rfcloud.vendor.Vendor;
import com.cccis.cccone.domainObjects.rfcloud.vendor.Vendor$$serializer;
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
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.json.Json;

/* JADX INFO: compiled from: VendorModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 /2\u00020\u0001:\u0002/0B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rBI\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\f\u0010\u0012J\u0006\u0010\u001c\u001a\u00020\u0007J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J\t\u0010!\u001a\u00020\u000bHÆ\u0003J;\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0014\u0010#\u001a\u00020\t2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010%\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010&\u001a\u00020\u0007HÖ\u0081\u0004J%\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u00002\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-H\u0001¢\u0006\u0002\b.R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0019R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u00061"}, d2 = {"Lcom/cccis/cccone/xrfmobile/common/vendor/VendorModel;", "", "vendor", "Lcom/cccis/cccone/domainObjects/rfcloud/vendor/Vendor;", "id", "", "name", "", "isElectronicVendor", "", "defaultPaymentType", "Lcom/cccis/cccone/domainObjects/rfcloud/invoice/InvoicePaymentType;", "<init>", "(Lcom/cccis/cccone/domainObjects/rfcloud/vendor/Vendor;JLjava/lang/String;ZLcom/cccis/cccone/domainObjects/rfcloud/invoice/InvoicePaymentType;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/cccis/cccone/domainObjects/rfcloud/vendor/Vendor;JLjava/lang/String;ZLcom/cccis/cccone/domainObjects/rfcloud/invoice/InvoicePaymentType;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getVendor", "()Lcom/cccis/cccone/domainObjects/rfcloud/vendor/Vendor;", "getId", "()J", "getName", "()Ljava/lang/String;", "()Z", "getDefaultPaymentType", "()Lcom/cccis/cccone/domainObjects/rfcloud/invoice/InvoicePaymentType;", "toJson", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$common", "Companion", "$serializer", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class VendorModel {
    private final InvoicePaymentType defaultPaymentType;
    private final long id;
    private final boolean isElectronicVendor;
    private final String name;
    private final Vendor vendor;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.xrfmobile.common.vendor.VendorModel$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return VendorModel._childSerializers$_anonymous_();
        }
    })};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return InvoicePaymentType.INSTANCE.serializer();
    }

    public static /* synthetic */ VendorModel copy$default(VendorModel vendorModel, Vendor vendor, long j, String str, boolean z, InvoicePaymentType invoicePaymentType, int i, Object obj) {
        if ((i & 1) != 0) {
            vendor = vendorModel.vendor;
        }
        if ((i & 2) != 0) {
            j = vendorModel.id;
        }
        if ((i & 4) != 0) {
            str = vendorModel.name;
        }
        if ((i & 8) != 0) {
            z = vendorModel.isElectronicVendor;
        }
        if ((i & 16) != 0) {
            invoicePaymentType = vendorModel.defaultPaymentType;
        }
        InvoicePaymentType invoicePaymentType2 = invoicePaymentType;
        String str2 = str;
        return vendorModel.copy(vendor, j, str2, z, invoicePaymentType2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Vendor getVendor() {
        return this.vendor;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsElectronicVendor() {
        return this.isElectronicVendor;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final InvoicePaymentType getDefaultPaymentType() {
        return this.defaultPaymentType;
    }

    public final VendorModel copy(Vendor vendor, long id, String name, boolean isElectronicVendor, InvoicePaymentType defaultPaymentType) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(defaultPaymentType, "defaultPaymentType");
        return new VendorModel(vendor, id, name, isElectronicVendor, defaultPaymentType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VendorModel)) {
            return false;
        }
        VendorModel vendorModel = (VendorModel) other;
        return Intrinsics.areEqual(this.vendor, vendorModel.vendor) && this.id == vendorModel.id && Intrinsics.areEqual(this.name, vendorModel.name) && this.isElectronicVendor == vendorModel.isElectronicVendor && this.defaultPaymentType == vendorModel.defaultPaymentType;
    }

    public int hashCode() {
        return (((((((this.vendor.hashCode() * 31) + Long.hashCode(this.id)) * 31) + this.name.hashCode()) * 31) + Boolean.hashCode(this.isElectronicVendor)) * 31) + this.defaultPaymentType.hashCode();
    }

    public String toString() {
        return "VendorModel(vendor=" + this.vendor + ", id=" + this.id + ", name=" + this.name + ", isElectronicVendor=" + this.isElectronicVendor + ", defaultPaymentType=" + this.defaultPaymentType + ")";
    }

    public /* synthetic */ VendorModel(int i, Vendor vendor, long j, String str, boolean z, InvoicePaymentType invoicePaymentType, SerializationConstructorMarker serializationConstructorMarker) {
        if (31 != (i & 31)) {
            PluginExceptionsKt.throwMissingFieldException(i, 31, VendorModel$$serializer.INSTANCE.getDescriptor());
        }
        this.vendor = vendor;
        this.id = j;
        this.name = str;
        this.isElectronicVendor = z;
        this.defaultPaymentType = invoicePaymentType;
    }

    public VendorModel(Vendor vendor, long j, String name, boolean z, InvoicePaymentType defaultPaymentType) {
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(defaultPaymentType, "defaultPaymentType");
        this.vendor = vendor;
        this.id = j;
        this.name = name;
        this.isElectronicVendor = z;
        this.defaultPaymentType = defaultPaymentType;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$common(VendorModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeSerializableElement(serialDesc, 0, Vendor$$serializer.INSTANCE, self.vendor);
        output.encodeLongElement(serialDesc, 1, self.id);
        output.encodeStringElement(serialDesc, 2, self.name);
        output.encodeBooleanElement(serialDesc, 3, self.isElectronicVendor);
        output.encodeSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.defaultPaymentType);
    }

    public final Vendor getVendor() {
        return this.vendor;
    }

    public final long getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final boolean isElectronicVendor() {
        return this.isElectronicVendor;
    }

    public final InvoicePaymentType getDefaultPaymentType() {
        return this.defaultPaymentType;
    }

    public final String toJson() {
        Json.Companion companion = Json.INSTANCE;
        companion.getSerializersModule();
        return companion.encodeToString(INSTANCE.serializer(), this);
    }

    /* JADX INFO: compiled from: VendorModel.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nJ\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\f¨\u0006\r"}, d2 = {"Lcom/cccis/cccone/xrfmobile/common/vendor/VendorModel$Companion;", "", "<init>", "()V", "fromJson", "Lcom/cccis/cccone/xrfmobile/common/vendor/VendorModel;", "json", "", "fromVendor", "vendor", "Lcom/cccis/cccone/domainObjects/rfcloud/vendor/Vendor;", "serializer", "Lkotlinx/serialization/KSerializer;", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<VendorModel> serializer() {
            return VendorModel$$serializer.INSTANCE;
        }

        public final VendorModel fromJson(String json) {
            Intrinsics.checkNotNullParameter(json, "json");
            Json.Companion companion = Json.INSTANCE;
            companion.getSerializersModule();
            return (VendorModel) companion.decodeFromString(VendorModel.INSTANCE.serializer(), json);
        }

        public final VendorModel fromVendor(Vendor vendor) {
            Intrinsics.checkNotNullParameter(vendor, "vendor");
            return new VendorModel(vendor, vendor.getId(), vendor.getName(), vendor.getAllowElectronicOrdering(), vendor.getDefaultInvoicePaymentType());
        }
    }
}
