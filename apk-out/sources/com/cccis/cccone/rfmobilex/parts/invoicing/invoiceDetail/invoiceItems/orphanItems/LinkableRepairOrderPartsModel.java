package com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.orphanItems;

import com.cccis.cccone.xrfmobile.core.currency.CurrencyFormatter;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.ktor.http.LinkHeader;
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
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;

/* JADX INFO: compiled from: LinkableRepairOrderPartsModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 62\u00020\u0001:\u000267B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fB]\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u000b\u0010\u0012J\u0006\u0010!\u001a\u00020\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0018J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003JJ\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001¢\u0006\u0002\u0010(J\u0014\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010,\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010-\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u00002\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u000204H\u0001¢\u0006\u0002\b5R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0011\u0010\u001d\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0014R\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b \u0010\u0014¨\u00068"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/orphanItems/LinkableRepairOrderPartsModel;", "", "orphanedPartType", "", "orphanedPartNumber", "orphanedPartDescription", "orphanedPartUnitCost", "", FirebaseAnalytics.Param.ITEMS, "", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/orphanItems/LinkableRepairOrderPartItemModel;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/util/List;)V", "seen0", "", LinkHeader.Parameters.Title, "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/util/List;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getOrphanedPartType", "()Ljava/lang/String;", "getOrphanedPartNumber", "getOrphanedPartDescription", "getOrphanedPartUnitCost", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getItems", "()Ljava/util/List;", "getTitle", "subTitle", "getSubTitle", FirebaseAnalytics.Param.PRICE, "getPrice", "toJson", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/util/List;)Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/orphanItems/LinkableRepairOrderPartsModel;", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$parts", "Companion", "$serializer", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class LinkableRepairOrderPartsModel {
    private final List<LinkableRepairOrderPartItemModel> items;
    private final String orphanedPartDescription;
    private final String orphanedPartNumber;
    private final String orphanedPartType;
    private final Double orphanedPartUnitCost;
    private final String title;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.orphanItems.LinkableRepairOrderPartsModel$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LinkableRepairOrderPartsModel._childSerializers$_anonymous_();
        }
    }), null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(LinkableRepairOrderPartItemModel$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LinkableRepairOrderPartsModel copy$default(LinkableRepairOrderPartsModel linkableRepairOrderPartsModel, String str, String str2, String str3, Double d, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = linkableRepairOrderPartsModel.orphanedPartType;
        }
        if ((i & 2) != 0) {
            str2 = linkableRepairOrderPartsModel.orphanedPartNumber;
        }
        if ((i & 4) != 0) {
            str3 = linkableRepairOrderPartsModel.orphanedPartDescription;
        }
        if ((i & 8) != 0) {
            d = linkableRepairOrderPartsModel.orphanedPartUnitCost;
        }
        if ((i & 16) != 0) {
            list = linkableRepairOrderPartsModel.items;
        }
        List list2 = list;
        String str4 = str3;
        return linkableRepairOrderPartsModel.copy(str, str2, str4, d, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOrphanedPartType() {
        return this.orphanedPartType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOrphanedPartNumber() {
        return this.orphanedPartNumber;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOrphanedPartDescription() {
        return this.orphanedPartDescription;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Double getOrphanedPartUnitCost() {
        return this.orphanedPartUnitCost;
    }

    public final List<LinkableRepairOrderPartItemModel> component5() {
        return this.items;
    }

    public final LinkableRepairOrderPartsModel copy(String orphanedPartType, String orphanedPartNumber, String orphanedPartDescription, Double orphanedPartUnitCost, List<LinkableRepairOrderPartItemModel> items) {
        Intrinsics.checkNotNullParameter(orphanedPartType, "orphanedPartType");
        Intrinsics.checkNotNullParameter(orphanedPartNumber, "orphanedPartNumber");
        Intrinsics.checkNotNullParameter(items, "items");
        return new LinkableRepairOrderPartsModel(orphanedPartType, orphanedPartNumber, orphanedPartDescription, orphanedPartUnitCost, items);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LinkableRepairOrderPartsModel)) {
            return false;
        }
        LinkableRepairOrderPartsModel linkableRepairOrderPartsModel = (LinkableRepairOrderPartsModel) other;
        return Intrinsics.areEqual(this.orphanedPartType, linkableRepairOrderPartsModel.orphanedPartType) && Intrinsics.areEqual(this.orphanedPartNumber, linkableRepairOrderPartsModel.orphanedPartNumber) && Intrinsics.areEqual(this.orphanedPartDescription, linkableRepairOrderPartsModel.orphanedPartDescription) && Intrinsics.areEqual((Object) this.orphanedPartUnitCost, (Object) linkableRepairOrderPartsModel.orphanedPartUnitCost) && Intrinsics.areEqual(this.items, linkableRepairOrderPartsModel.items);
    }

    public int hashCode() {
        int iHashCode = ((this.orphanedPartType.hashCode() * 31) + this.orphanedPartNumber.hashCode()) * 31;
        String str = this.orphanedPartDescription;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Double d = this.orphanedPartUnitCost;
        return ((iHashCode2 + (d != null ? d.hashCode() : 0)) * 31) + this.items.hashCode();
    }

    public String toString() {
        return "LinkableRepairOrderPartsModel(orphanedPartType=" + this.orphanedPartType + ", orphanedPartNumber=" + this.orphanedPartNumber + ", orphanedPartDescription=" + this.orphanedPartDescription + ", orphanedPartUnitCost=" + this.orphanedPartUnitCost + ", items=" + this.items + ")";
    }

    public /* synthetic */ LinkableRepairOrderPartsModel(int i, String str, String str2, String str3, Double d, List list, String str4, SerializationConstructorMarker serializationConstructorMarker) {
        if (31 != (i & 31)) {
            PluginExceptionsKt.throwMissingFieldException(i, 31, LinkableRepairOrderPartsModel$$serializer.INSTANCE.getDescriptor());
        }
        this.orphanedPartType = str;
        this.orphanedPartNumber = str2;
        this.orphanedPartDescription = str3;
        this.orphanedPartUnitCost = d;
        this.items = list;
        if ((i & 32) == 0) {
            this.title = str3 == null ? "" : str3;
        } else {
            this.title = str4;
        }
    }

    public LinkableRepairOrderPartsModel(String orphanedPartType, String orphanedPartNumber, String str, Double d, List<LinkableRepairOrderPartItemModel> items) {
        Intrinsics.checkNotNullParameter(orphanedPartType, "orphanedPartType");
        Intrinsics.checkNotNullParameter(orphanedPartNumber, "orphanedPartNumber");
        Intrinsics.checkNotNullParameter(items, "items");
        this.orphanedPartType = orphanedPartType;
        this.orphanedPartNumber = orphanedPartNumber;
        this.orphanedPartDescription = str;
        this.orphanedPartUnitCost = d;
        this.items = items;
        this.title = str == null ? "" : str;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$parts(LinkableRepairOrderPartsModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.orphanedPartType);
        output.encodeStringElement(serialDesc, 1, self.orphanedPartNumber);
        output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.orphanedPartDescription);
        output.encodeNullableSerializableElement(serialDesc, 3, DoubleSerializer.INSTANCE, self.orphanedPartUnitCost);
        output.encodeSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.items);
        if (!output.shouldEncodeElementDefault(serialDesc, 5)) {
            String str = self.title;
            String str2 = self.orphanedPartDescription;
            if (str2 == null) {
                str2 = "";
            }
            if (Intrinsics.areEqual(str, str2)) {
                return;
            }
        }
        output.encodeStringElement(serialDesc, 5, self.title);
    }

    public final String getOrphanedPartType() {
        return this.orphanedPartType;
    }

    public final String getOrphanedPartNumber() {
        return this.orphanedPartNumber;
    }

    public final String getOrphanedPartDescription() {
        return this.orphanedPartDescription;
    }

    public final Double getOrphanedPartUnitCost() {
        return this.orphanedPartUnitCost;
    }

    public final List<LinkableRepairOrderPartItemModel> getItems() {
        return this.items;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getSubTitle() {
        if (this.orphanedPartType.length() > 0 && this.orphanedPartNumber.length() > 0) {
            return this.orphanedPartType + " | " + this.orphanedPartNumber;
        }
        if (this.orphanedPartType.length() == 0) {
            return this.orphanedPartNumber;
        }
        return this.orphanedPartType;
    }

    public final String getPrice() {
        Double d = this.orphanedPartUnitCost;
        if (d == null) {
            return null;
        }
        return "Price: " + new CurrencyFormatter().format(d.doubleValue());
    }

    public final String toJson() {
        Json.Companion companion = Json.INSTANCE;
        companion.getSerializersModule();
        return companion.encodeToString(INSTANCE.serializer(), this);
    }

    /* JADX INFO: compiled from: LinkableRepairOrderPartsModel.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/orphanItems/LinkableRepairOrderPartsModel$Companion;", "", "<init>", "()V", "fromJson", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/orphanItems/LinkableRepairOrderPartsModel;", "json", "", "serializer", "Lkotlinx/serialization/KSerializer;", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<LinkableRepairOrderPartsModel> serializer() {
            return LinkableRepairOrderPartsModel$$serializer.INSTANCE;
        }

        public final LinkableRepairOrderPartsModel fromJson(String json) {
            Intrinsics.checkNotNullParameter(json, "json");
            Json.Companion companion = Json.INSTANCE;
            companion.getSerializersModule();
            return (LinkableRepairOrderPartsModel) companion.decodeFromString(LinkableRepairOrderPartsModel.INSTANCE.serializer(), json);
        }
    }
}
