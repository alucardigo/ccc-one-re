package com.cccis.cccone.views.parts.invoicing;

import java.lang.annotation.Annotation;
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
import kotlinx.serialization.internal.ObjectSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: NavigationRoutes.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u000b"}, d2 = {"Lcom/cccis/cccone/views/parts/invoicing/NavigationRoutes;", "", "<init>", "()V", "Invoices", "InvoicePreview", "InvoiceDetail", "InvoiceItems", "InvoicePartDetail", "VendorSearch", "RepairOrderParts", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NavigationRoutes {
    public static final int $stable = 0;
    public static final NavigationRoutes INSTANCE = new NavigationRoutes();

    private NavigationRoutes() {
    }

    /* JADX INFO: compiled from: NavigationRoutes.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00000\u0005¨\u0006\u0006"}, d2 = {"Lcom/cccis/cccone/views/parts/invoicing/NavigationRoutes$Invoices;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    @Serializable
    public static final class Invoices {
        public static final Invoices INSTANCE = new Invoices();
        private static final /* synthetic */ Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.views.parts.invoicing.NavigationRoutes$Invoices$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NavigationRoutes.Invoices._init_$_anonymous_();
            }
        });
        public static final int $stable = 8;

        private Invoices() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return new ObjectSerializer("com.cccis.cccone.views.parts.invoicing.NavigationRoutes.Invoices", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return $cachedSerializer$delegate.getValue();
        }

        public final KSerializer<Invoices> serializer() {
            return get$cachedSerializer();
        }
    }

    /* JADX INFO: compiled from: NavigationRoutes.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u001d2\u00020\u0001:\u0002\u001c\u001dB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0001¢\u0006\u0002\b\u001bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/cccis/cccone/views/parts/invoicing/NavigationRoutes$InvoicePreview;", "", "imageGUID", "", "<init>", "(Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getImageGUID", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$androidApp", "$serializer", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    @Serializable
    public static final /* data */ class InvoicePreview {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String imageGUID;

        public static /* synthetic */ InvoicePreview copy$default(InvoicePreview invoicePreview, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = invoicePreview.imageGUID;
            }
            return invoicePreview.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getImageGUID() {
            return this.imageGUID;
        }

        public final InvoicePreview copy(String imageGUID) {
            Intrinsics.checkNotNullParameter(imageGUID, "imageGUID");
            return new InvoicePreview(imageGUID);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof InvoicePreview) && Intrinsics.areEqual(this.imageGUID, ((InvoicePreview) other).imageGUID);
        }

        public int hashCode() {
            return this.imageGUID.hashCode();
        }

        public String toString() {
            return "InvoicePreview(imageGUID=" + this.imageGUID + ")";
        }

        /* JADX INFO: compiled from: NavigationRoutes.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/views/parts/invoicing/NavigationRoutes$InvoicePreview$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/views/parts/invoicing/NavigationRoutes$InvoicePreview;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final KSerializer<InvoicePreview> serializer() {
                return NavigationRoutes$InvoicePreview$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ InvoicePreview(int i, String str, SerializationConstructorMarker serializationConstructorMarker) {
            if (1 != (i & 1)) {
                PluginExceptionsKt.throwMissingFieldException(i, 1, NavigationRoutes$InvoicePreview$$serializer.INSTANCE.getDescriptor());
            }
            this.imageGUID = str;
        }

        public InvoicePreview(String imageGUID) {
            Intrinsics.checkNotNullParameter(imageGUID, "imageGUID");
            this.imageGUID = imageGUID;
        }

        public final String getImageGUID() {
            return this.imageGUID;
        }
    }

    /* JADX INFO: compiled from: NavigationRoutes.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u001d2\u00020\u0001:\u0002\u001c\u001dB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0001¢\u0006\u0002\b\u001bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/cccis/cccone/views/parts/invoicing/NavigationRoutes$InvoiceDetail;", "", "invoiceDetailStateJson", "", "<init>", "(Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getInvoiceDetailStateJson", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$androidApp", "$serializer", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    @Serializable
    public static final /* data */ class InvoiceDetail {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String invoiceDetailStateJson;

        public static /* synthetic */ InvoiceDetail copy$default(InvoiceDetail invoiceDetail, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = invoiceDetail.invoiceDetailStateJson;
            }
            return invoiceDetail.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getInvoiceDetailStateJson() {
            return this.invoiceDetailStateJson;
        }

        public final InvoiceDetail copy(String invoiceDetailStateJson) {
            Intrinsics.checkNotNullParameter(invoiceDetailStateJson, "invoiceDetailStateJson");
            return new InvoiceDetail(invoiceDetailStateJson);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof InvoiceDetail) && Intrinsics.areEqual(this.invoiceDetailStateJson, ((InvoiceDetail) other).invoiceDetailStateJson);
        }

        public int hashCode() {
            return this.invoiceDetailStateJson.hashCode();
        }

        public String toString() {
            return "InvoiceDetail(invoiceDetailStateJson=" + this.invoiceDetailStateJson + ")";
        }

        /* JADX INFO: compiled from: NavigationRoutes.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/views/parts/invoicing/NavigationRoutes$InvoiceDetail$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/views/parts/invoicing/NavigationRoutes$InvoiceDetail;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final KSerializer<InvoiceDetail> serializer() {
                return NavigationRoutes$InvoiceDetail$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ InvoiceDetail(int i, String str, SerializationConstructorMarker serializationConstructorMarker) {
            if (1 != (i & 1)) {
                PluginExceptionsKt.throwMissingFieldException(i, 1, NavigationRoutes$InvoiceDetail$$serializer.INSTANCE.getDescriptor());
            }
            this.invoiceDetailStateJson = str;
        }

        public InvoiceDetail(String invoiceDetailStateJson) {
            Intrinsics.checkNotNullParameter(invoiceDetailStateJson, "invoiceDetailStateJson");
            this.invoiceDetailStateJson = invoiceDetailStateJson;
        }

        public final String getInvoiceDetailStateJson() {
            return this.invoiceDetailStateJson;
        }
    }

    /* JADX INFO: compiled from: NavigationRoutes.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000  2\u00020\u0001:\u0002\u001f B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0005\u0010\u000bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\bHÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0001¢\u0006\u0002\b\u001eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006!"}, d2 = {"Lcom/cccis/cccone/views/parts/invoicing/NavigationRoutes$InvoiceItems;", "", "invoiceItemsStateJson", "", "scopeId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getInvoiceItemsStateJson", "()Ljava/lang/String;", "getScopeId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$androidApp", "$serializer", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    @Serializable
    public static final /* data */ class InvoiceItems {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String invoiceItemsStateJson;
        private final String scopeId;

        public static /* synthetic */ InvoiceItems copy$default(InvoiceItems invoiceItems, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = invoiceItems.invoiceItemsStateJson;
            }
            if ((i & 2) != 0) {
                str2 = invoiceItems.scopeId;
            }
            return invoiceItems.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getInvoiceItemsStateJson() {
            return this.invoiceItemsStateJson;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getScopeId() {
            return this.scopeId;
        }

        public final InvoiceItems copy(String invoiceItemsStateJson, String scopeId) {
            Intrinsics.checkNotNullParameter(invoiceItemsStateJson, "invoiceItemsStateJson");
            Intrinsics.checkNotNullParameter(scopeId, "scopeId");
            return new InvoiceItems(invoiceItemsStateJson, scopeId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InvoiceItems)) {
                return false;
            }
            InvoiceItems invoiceItems = (InvoiceItems) other;
            return Intrinsics.areEqual(this.invoiceItemsStateJson, invoiceItems.invoiceItemsStateJson) && Intrinsics.areEqual(this.scopeId, invoiceItems.scopeId);
        }

        public int hashCode() {
            return (this.invoiceItemsStateJson.hashCode() * 31) + this.scopeId.hashCode();
        }

        public String toString() {
            return "InvoiceItems(invoiceItemsStateJson=" + this.invoiceItemsStateJson + ", scopeId=" + this.scopeId + ")";
        }

        /* JADX INFO: compiled from: NavigationRoutes.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/views/parts/invoicing/NavigationRoutes$InvoiceItems$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/views/parts/invoicing/NavigationRoutes$InvoiceItems;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final KSerializer<InvoiceItems> serializer() {
                return NavigationRoutes$InvoiceItems$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ InvoiceItems(int i, String str, String str2, SerializationConstructorMarker serializationConstructorMarker) {
            if (3 != (i & 3)) {
                PluginExceptionsKt.throwMissingFieldException(i, 3, NavigationRoutes$InvoiceItems$$serializer.INSTANCE.getDescriptor());
            }
            this.invoiceItemsStateJson = str;
            this.scopeId = str2;
        }

        public InvoiceItems(String invoiceItemsStateJson, String scopeId) {
            Intrinsics.checkNotNullParameter(invoiceItemsStateJson, "invoiceItemsStateJson");
            Intrinsics.checkNotNullParameter(scopeId, "scopeId");
            this.invoiceItemsStateJson = invoiceItemsStateJson;
            this.scopeId = scopeId;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$androidApp(InvoiceItems self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeStringElement(serialDesc, 0, self.invoiceItemsStateJson);
            output.encodeStringElement(serialDesc, 1, self.scopeId);
        }

        public final String getInvoiceItemsStateJson() {
            return this.invoiceItemsStateJson;
        }

        public final String getScopeId() {
            return this.scopeId;
        }
    }

    /* JADX INFO: compiled from: NavigationRoutes.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 #2\u00020\u0001:\u0002\"#B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bB7\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J'\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\nHÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0001¢\u0006\u0002\b!R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000f¨\u0006$"}, d2 = {"Lcom/cccis/cccone/views/parts/invoicing/NavigationRoutes$InvoicePartDetail;", "", "itemDetailStateJson", "", "isNewPart", "", "scopeId", "<init>", "(Ljava/lang/String;ZLjava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;ZLjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getItemDetailStateJson", "()Ljava/lang/String;", "()Z", "getScopeId", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$androidApp", "$serializer", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    @Serializable
    public static final /* data */ class InvoicePartDetail {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final boolean isNewPart;
        private final String itemDetailStateJson;
        private final String scopeId;

        public static /* synthetic */ InvoicePartDetail copy$default(InvoicePartDetail invoicePartDetail, String str, boolean z, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = invoicePartDetail.itemDetailStateJson;
            }
            if ((i & 2) != 0) {
                z = invoicePartDetail.isNewPart;
            }
            if ((i & 4) != 0) {
                str2 = invoicePartDetail.scopeId;
            }
            return invoicePartDetail.copy(str, z, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getItemDetailStateJson() {
            return this.itemDetailStateJson;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getIsNewPart() {
            return this.isNewPart;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getScopeId() {
            return this.scopeId;
        }

        public final InvoicePartDetail copy(String itemDetailStateJson, boolean isNewPart, String scopeId) {
            Intrinsics.checkNotNullParameter(itemDetailStateJson, "itemDetailStateJson");
            Intrinsics.checkNotNullParameter(scopeId, "scopeId");
            return new InvoicePartDetail(itemDetailStateJson, isNewPart, scopeId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InvoicePartDetail)) {
                return false;
            }
            InvoicePartDetail invoicePartDetail = (InvoicePartDetail) other;
            return Intrinsics.areEqual(this.itemDetailStateJson, invoicePartDetail.itemDetailStateJson) && this.isNewPart == invoicePartDetail.isNewPart && Intrinsics.areEqual(this.scopeId, invoicePartDetail.scopeId);
        }

        public int hashCode() {
            return (((this.itemDetailStateJson.hashCode() * 31) + Boolean.hashCode(this.isNewPart)) * 31) + this.scopeId.hashCode();
        }

        public String toString() {
            return "InvoicePartDetail(itemDetailStateJson=" + this.itemDetailStateJson + ", isNewPart=" + this.isNewPart + ", scopeId=" + this.scopeId + ")";
        }

        /* JADX INFO: compiled from: NavigationRoutes.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/views/parts/invoicing/NavigationRoutes$InvoicePartDetail$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/views/parts/invoicing/NavigationRoutes$InvoicePartDetail;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final KSerializer<InvoicePartDetail> serializer() {
                return NavigationRoutes$InvoicePartDetail$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ InvoicePartDetail(int i, String str, boolean z, String str2, SerializationConstructorMarker serializationConstructorMarker) {
            if (5 != (i & 5)) {
                PluginExceptionsKt.throwMissingFieldException(i, 5, NavigationRoutes$InvoicePartDetail$$serializer.INSTANCE.getDescriptor());
            }
            this.itemDetailStateJson = str;
            if ((i & 2) == 0) {
                this.isNewPart = false;
            } else {
                this.isNewPart = z;
            }
            this.scopeId = str2;
        }

        public InvoicePartDetail(String itemDetailStateJson, boolean z, String scopeId) {
            Intrinsics.checkNotNullParameter(itemDetailStateJson, "itemDetailStateJson");
            Intrinsics.checkNotNullParameter(scopeId, "scopeId");
            this.itemDetailStateJson = itemDetailStateJson;
            this.isNewPart = z;
            this.scopeId = scopeId;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$androidApp(InvoicePartDetail self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeStringElement(serialDesc, 0, self.itemDetailStateJson);
            if (output.shouldEncodeElementDefault(serialDesc, 1) || self.isNewPart) {
                output.encodeBooleanElement(serialDesc, 1, self.isNewPart);
            }
            output.encodeStringElement(serialDesc, 2, self.scopeId);
        }

        public /* synthetic */ InvoicePartDetail(String str, boolean z, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? false : z, str2);
        }

        public final String getItemDetailStateJson() {
            return this.itemDetailStateJson;
        }

        public final String getScopeId() {
            return this.scopeId;
        }

        public final boolean isNewPart() {
            return this.isNewPart;
        }
    }

    /* JADX INFO: compiled from: NavigationRoutes.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u001d2\u00020\u0001:\u0002\u001c\u001dB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0001¢\u0006\u0002\b\u001bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/cccis/cccone/views/parts/invoicing/NavigationRoutes$VendorSearch;", "", "modelJson", "", "<init>", "(Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getModelJson", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$androidApp", "$serializer", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    @Serializable
    public static final /* data */ class VendorSearch {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String modelJson;

        public static /* synthetic */ VendorSearch copy$default(VendorSearch vendorSearch, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = vendorSearch.modelJson;
            }
            return vendorSearch.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getModelJson() {
            return this.modelJson;
        }

        public final VendorSearch copy(String modelJson) {
            Intrinsics.checkNotNullParameter(modelJson, "modelJson");
            return new VendorSearch(modelJson);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof VendorSearch) && Intrinsics.areEqual(this.modelJson, ((VendorSearch) other).modelJson);
        }

        public int hashCode() {
            return this.modelJson.hashCode();
        }

        public String toString() {
            return "VendorSearch(modelJson=" + this.modelJson + ")";
        }

        /* JADX INFO: compiled from: NavigationRoutes.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/views/parts/invoicing/NavigationRoutes$VendorSearch$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/views/parts/invoicing/NavigationRoutes$VendorSearch;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final KSerializer<VendorSearch> serializer() {
                return NavigationRoutes$VendorSearch$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ VendorSearch(int i, String str, SerializationConstructorMarker serializationConstructorMarker) {
            if (1 != (i & 1)) {
                PluginExceptionsKt.throwMissingFieldException(i, 1, NavigationRoutes$VendorSearch$$serializer.INSTANCE.getDescriptor());
            }
            this.modelJson = str;
        }

        public VendorSearch(String modelJson) {
            Intrinsics.checkNotNullParameter(modelJson, "modelJson");
            this.modelJson = modelJson;
        }

        public final String getModelJson() {
            return this.modelJson;
        }
    }

    /* JADX INFO: compiled from: NavigationRoutes.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u001d2\u00020\u0001:\u0002\u001c\u001dB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0001¢\u0006\u0002\b\u001bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/cccis/cccone/views/parts/invoicing/NavigationRoutes$RepairOrderParts;", "", "modelJson", "", "<init>", "(Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getModelJson", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$androidApp", "$serializer", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    @Serializable
    public static final /* data */ class RepairOrderParts {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String modelJson;

        public static /* synthetic */ RepairOrderParts copy$default(RepairOrderParts repairOrderParts, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = repairOrderParts.modelJson;
            }
            return repairOrderParts.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getModelJson() {
            return this.modelJson;
        }

        public final RepairOrderParts copy(String modelJson) {
            Intrinsics.checkNotNullParameter(modelJson, "modelJson");
            return new RepairOrderParts(modelJson);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RepairOrderParts) && Intrinsics.areEqual(this.modelJson, ((RepairOrderParts) other).modelJson);
        }

        public int hashCode() {
            return this.modelJson.hashCode();
        }

        public String toString() {
            return "RepairOrderParts(modelJson=" + this.modelJson + ")";
        }

        /* JADX INFO: compiled from: NavigationRoutes.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/views/parts/invoicing/NavigationRoutes$RepairOrderParts$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/views/parts/invoicing/NavigationRoutes$RepairOrderParts;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final KSerializer<RepairOrderParts> serializer() {
                return NavigationRoutes$RepairOrderParts$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ RepairOrderParts(int i, String str, SerializationConstructorMarker serializationConstructorMarker) {
            if (1 != (i & 1)) {
                PluginExceptionsKt.throwMissingFieldException(i, 1, NavigationRoutes$RepairOrderParts$$serializer.INSTANCE.getDescriptor());
            }
            this.modelJson = str;
        }

        public RepairOrderParts(String modelJson) {
            Intrinsics.checkNotNullParameter(modelJson, "modelJson");
            this.modelJson = modelJson;
        }

        public final String getModelJson() {
            return this.modelJson;
        }
    }
}
