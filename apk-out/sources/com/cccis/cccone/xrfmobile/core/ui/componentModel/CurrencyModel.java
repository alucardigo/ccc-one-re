package com.cccis.cccone.xrfmobile.core.ui.componentModel;

import com.cccis.cccone.xrfmobile.core.number.DecimalFormatterUtil;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: CurrencyModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0002)*B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tBC\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000eJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J<\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0014\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020\u000bHÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0005HÖ\u0081\u0004J%\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00002\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0001¢\u0006\u0002\b(R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0014\u0010\u0010R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0015\u0010\u0010¨\u0006+"}, d2 = {"Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/CurrencyModel;", "", "amount", "", Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION, "", "minValue", "maxValue", "<init>", "(Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAmount", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getDisplay", "()Ljava/lang/String;", "getMinValue", "getMaxValue", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;)Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/CurrencyModel;", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "Companion", "$serializer", "core"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class CurrencyModel {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Double amount;
    private final String display;
    private final Double maxValue;
    private final Double minValue;

    public CurrencyModel() {
        this((Double) null, (String) null, (Double) null, (Double) null, 15, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ CurrencyModel copy$default(CurrencyModel currencyModel, Double d, String str, Double d2, Double d3, int i, Object obj) {
        if ((i & 1) != 0) {
            d = currencyModel.amount;
        }
        if ((i & 2) != 0) {
            str = currencyModel.display;
        }
        if ((i & 4) != 0) {
            d2 = currencyModel.minValue;
        }
        if ((i & 8) != 0) {
            d3 = currencyModel.maxValue;
        }
        return currencyModel.copy(d, str, d2, d3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDisplay() {
        return this.display;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Double getMinValue() {
        return this.minValue;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Double getMaxValue() {
        return this.maxValue;
    }

    public final CurrencyModel copy(Double amount, String display, Double minValue, Double maxValue) {
        Intrinsics.checkNotNullParameter(display, "display");
        return new CurrencyModel(amount, display, minValue, maxValue);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CurrencyModel)) {
            return false;
        }
        CurrencyModel currencyModel = (CurrencyModel) other;
        return Intrinsics.areEqual((Object) this.amount, (Object) currencyModel.amount) && Intrinsics.areEqual(this.display, currencyModel.display) && Intrinsics.areEqual((Object) this.minValue, (Object) currencyModel.minValue) && Intrinsics.areEqual((Object) this.maxValue, (Object) currencyModel.maxValue);
    }

    public int hashCode() {
        Double d = this.amount;
        int iHashCode = (((d == null ? 0 : d.hashCode()) * 31) + this.display.hashCode()) * 31;
        Double d2 = this.minValue;
        int iHashCode2 = (iHashCode + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.maxValue;
        return iHashCode2 + (d3 != null ? d3.hashCode() : 0);
    }

    public String toString() {
        return "CurrencyModel(amount=" + this.amount + ", display=" + this.display + ", minValue=" + this.minValue + ", maxValue=" + this.maxValue + ")";
    }

    public /* synthetic */ CurrencyModel(int i, Double d, String str, Double d2, Double d3, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.amount = null;
        } else {
            this.amount = d;
        }
        if ((i & 2) == 0) {
            this.display = this.amount != null ? DecimalFormatterUtil.INSTANCE.defaultFormat(this.amount.doubleValue()) : "";
        } else {
            this.display = str;
        }
        if ((i & 4) == 0) {
            this.minValue = null;
        } else {
            this.minValue = d2;
        }
        if ((i & 8) == 0) {
            this.maxValue = null;
        } else {
            this.maxValue = d3;
        }
    }

    public CurrencyModel(Double d, String display, Double d2, Double d3) {
        Intrinsics.checkNotNullParameter(display, "display");
        this.amount = d;
        this.display = display;
        this.minValue = d2;
        this.maxValue = d3;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0038  */
    @JvmStatic
    public static final /* synthetic */ void write$Self$core(CurrencyModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.amount != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, DoubleSerializer.INSTANCE, self.amount);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1)) {
            output.encodeStringElement(serialDesc, 1, self.display);
        } else {
            if (!Intrinsics.areEqual(self.display, self.amount != null ? DecimalFormatterUtil.INSTANCE.defaultFormat(self.amount.doubleValue()) : "")) {
                output.encodeStringElement(serialDesc, 1, self.display);
            }
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.minValue != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, DoubleSerializer.INSTANCE, self.minValue);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 3) && self.maxValue == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 3, DoubleSerializer.INSTANCE, self.maxValue);
    }

    public final Double getAmount() {
        return this.amount;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ CurrencyModel(Double d, String str, Double d2, Double d3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        d = (i & 1) != 0 ? null : d;
        if ((i & 2) != 0) {
            str = d != null ? DecimalFormatterUtil.INSTANCE.defaultFormat(d.doubleValue()) : "";
        }
        this(d, str, (i & 4) != 0 ? null : d2, (i & 8) != 0 ? null : d3);
    }

    public final String getDisplay() {
        return this.display;
    }

    public final Double getMinValue() {
        return this.minValue;
    }

    public final Double getMaxValue() {
        return this.maxValue;
    }

    /* JADX INFO: compiled from: CurrencyModel.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n¨\u0006\u000b"}, d2 = {"Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/CurrencyModel$Companion;", "", "<init>", "()V", "fromDouble", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/CurrencyModel;", "amount", "", "(Ljava/lang/Double;)Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/CurrencyModel;", "serializer", "Lkotlinx/serialization/KSerializer;", "core"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<CurrencyModel> serializer() {
            return CurrencyModel$$serializer.INSTANCE;
        }

        public final CurrencyModel fromDouble(Double amount) {
            if (amount != null) {
                amount.doubleValue();
                return new CurrencyModel(amount, DecimalFormatterUtil.INSTANCE.defaultFormat(amount.doubleValue()), (Double) null, (Double) null, 12, (DefaultConstructorMarker) null);
            }
            return new CurrencyModel((Double) null, (String) null, (Double) null, (Double) null, 15, (DefaultConstructorMarker) null);
        }
    }
}
