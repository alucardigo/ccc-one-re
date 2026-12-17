package com.cccis.cccone.xrfmobile.core.ui.componentModel;

import com.google.firebase.messaging.Constants;
import java.lang.Comparable;
import java.lang.Number;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.serializers.LocalDateTimeSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: NumericFormFieldProperty.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000f\n\u0002\u0010\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 R*\u0012\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u0002*\u00020\u00032\u00020\u0004:\u0002QRB¥\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00018\u0000\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00028\u0000\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00018\u0000\u0012\b\b\u0002\u0010\u000f\u001a\u00020\f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\f\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\b\b\u0002\u0010\u0017\u001a\u00020\f¢\u0006\u0004\b\u0018\u0010\u0019B¥\u0001\b\u0010\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00018\u0000\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00018\u0000\u0012\b\u0010\u000e\u001a\u0004\u0018\u00018\u0000\u0012\u0006\u0010\u000f\u001a\u00020\f\u0012\u0006\u0010\u0010\u001a\u00020\f\u0012\u0006\u0010\u0011\u001a\u00020\f\u0012\u0006\u0010\u0012\u001a\u00020\f\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\u0006\u0010\u0017\u001a\u00020\f\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u0018\u0010\u001eJ\t\u00102\u001a\u00020\u0006HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u00104\u001a\u0004\u0018\u00018\u0000HÆ\u0003¢\u0006\u0002\u0010#J\t\u00105\u001a\u00020\u0006HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u00107\u001a\u00020\fHÆ\u0003J\u000e\u00108\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010#J\u0010\u00109\u001a\u0004\u0018\u00018\u0000HÆ\u0003¢\u0006\u0002\u0010#J\t\u0010:\u001a\u00020\fHÆ\u0003J\t\u0010;\u001a\u00020\fHÆ\u0003J\t\u0010<\u001a\u00020\fHÆ\u0003J\t\u0010=\u001a\u00020\fHÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0016HÆ\u0003J\t\u0010@\u001a\u00020\fHÆ\u0003J¶\u0001\u0010A\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00018\u00002\b\b\u0002\u0010\t\u001a\u00020\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00028\u00002\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00018\u00002\b\b\u0002\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\f2\b\b\u0002\u0010\u0011\u001a\u00020\f2\b\b\u0002\u0010\u0012\u001a\u00020\f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u0017\u001a\u00020\fHÆ\u0001¢\u0006\u0002\u0010BJ\u0014\u0010C\u001a\u00020\f2\b\u0010D\u001a\u0004\u0018\u00010\u0004HÖ\u0083\u0004J\n\u0010E\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010F\u001a\u00020\u0006HÖ\u0081\u0004JE\u0010G\u001a\u00020H\"\n\b\u0001\u0010\u0001*\u0004\u0018\u00010\u00042\f\u0010I\u001a\b\u0012\u0004\u0012\u0002H\u00010\u00002\u0006\u0010J\u001a\u00020K2\u0006\u0010L\u001a\u00020M2\f\u0010N\u001a\b\u0012\u0004\u0012\u0002H\u00010OH\u0001¢\u0006\u0002\bPR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0015\u0010\b\u001a\u0004\u0018\u00018\u0000¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b%\u0010 R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b&\u0010 R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010'R\u0013\u0010\r\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010$\u001a\u0004\b(\u0010#R\u0015\u0010\u000e\u001a\u0004\u0018\u00018\u0000¢\u0006\n\n\u0002\u0010$\u001a\u0004\b)\u0010#R\u0011\u0010\u000f\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010'R\u0011\u0010\u0010\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010'R\u0011\u0010\u0011\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010'R\u0011\u0010\u0012\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010'R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\u0017\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010'R\u0011\u0010.\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b/\u0010'R\u0011\u00100\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b1\u0010'¨\u0006S"}, d2 = {"Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/NumericFormFieldProperty;", "T", "", "", "", "id", "", "label", "value", Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION, "placeholder", "isRequired", "", "minValue", "maxValue", com.google.firebase.perf.util.Constants.ENABLE_DISABLE, "isReadOnly", "isFocused", "isVisible", "validationError", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldValidationError;", "valueModifiedDateTime", "Lkotlinx/datetime/LocalDateTime;", "isMultiLine", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Number;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Number;Ljava/lang/Number;ZZZZLcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldValidationError;Lkotlinx/datetime/LocalDateTime;Z)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Number;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Number;Ljava/lang/Number;ZZZZLcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldValidationError;Lkotlinx/datetime/LocalDateTime;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getLabel", "getValue", "()Ljava/lang/Number;", "Ljava/lang/Number;", "getDisplay", "getPlaceholder", "()Z", "getMinValue", "getMaxValue", "getValidationError", "()Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldValidationError;", "getValueModifiedDateTime", "()Lkotlinx/datetime/LocalDateTime;", "hasWarning", "getHasWarning", "hasRequiredFieldError", "getHasRequiredFieldError", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Number;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Number;Ljava/lang/Number;ZZZZLcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldValidationError;Lkotlinx/datetime/LocalDateTime;Z)Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/NumericFormFieldProperty;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "typeSerial0", "Lkotlinx/serialization/KSerializer;", "write$Self$core", "$serializer", "Companion", "core"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class NumericFormFieldProperty<T extends Number & Comparable<? super T>> {
    private static final SerialDescriptor $cachedDescriptor;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String display;
    private final String id;
    private final boolean isEnabled;
    private final boolean isFocused;
    private final boolean isMultiLine;
    private final boolean isReadOnly;
    private final boolean isRequired;
    private final boolean isVisible;
    private final String label;
    private final T maxValue;
    private final T minValue;
    private final String placeholder;
    private final FormFieldValidationError validationError;
    private final T value;
    private final LocalDateTime valueModifiedDateTime;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getIsReadOnly() {
        return this.isReadOnly;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getIsFocused() {
        return this.isFocused;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getIsVisible() {
        return this.isVisible;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final FormFieldValidationError getValidationError() {
        return this.validationError;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final LocalDateTime getValueModifiedDateTime() {
        return this.valueModifiedDateTime;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getIsMultiLine() {
        return this.isMultiLine;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    public final T component3() {
        return this.value;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDisplay() {
        return this.display;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPlaceholder() {
        return this.placeholder;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsRequired() {
        return this.isRequired;
    }

    public final T component7() {
        return this.minValue;
    }

    public final T component8() {
        return this.maxValue;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    public final NumericFormFieldProperty<T> copy(String id, String label, T value, String display, String placeholder, boolean isRequired, T minValue, T maxValue, boolean isEnabled, boolean isReadOnly, boolean isFocused, boolean isVisible, FormFieldValidationError validationError, LocalDateTime valueModifiedDateTime, boolean isMultiLine) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(display, "display");
        Intrinsics.checkNotNullParameter(minValue, "minValue");
        return new NumericFormFieldProperty<>(id, label, value, display, placeholder, isRequired, minValue, maxValue, isEnabled, isReadOnly, isFocused, isVisible, validationError, valueModifiedDateTime, isMultiLine);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NumericFormFieldProperty)) {
            return false;
        }
        NumericFormFieldProperty numericFormFieldProperty = (NumericFormFieldProperty) other;
        return Intrinsics.areEqual(this.id, numericFormFieldProperty.id) && Intrinsics.areEqual(this.label, numericFormFieldProperty.label) && Intrinsics.areEqual(this.value, numericFormFieldProperty.value) && Intrinsics.areEqual(this.display, numericFormFieldProperty.display) && Intrinsics.areEqual(this.placeholder, numericFormFieldProperty.placeholder) && this.isRequired == numericFormFieldProperty.isRequired && Intrinsics.areEqual(this.minValue, numericFormFieldProperty.minValue) && Intrinsics.areEqual(this.maxValue, numericFormFieldProperty.maxValue) && this.isEnabled == numericFormFieldProperty.isEnabled && this.isReadOnly == numericFormFieldProperty.isReadOnly && this.isFocused == numericFormFieldProperty.isFocused && this.isVisible == numericFormFieldProperty.isVisible && Intrinsics.areEqual(this.validationError, numericFormFieldProperty.validationError) && Intrinsics.areEqual(this.valueModifiedDateTime, numericFormFieldProperty.valueModifiedDateTime) && this.isMultiLine == numericFormFieldProperty.isMultiLine;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.label;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        T t = this.value;
        int iHashCode3 = (((iHashCode2 + (t == null ? 0 : t.hashCode())) * 31) + this.display.hashCode()) * 31;
        String str2 = this.placeholder;
        int iHashCode4 = (((((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.isRequired)) * 31) + this.minValue.hashCode()) * 31;
        T t2 = this.maxValue;
        int iHashCode5 = (((((((((iHashCode4 + (t2 == null ? 0 : t2.hashCode())) * 31) + Boolean.hashCode(this.isEnabled)) * 31) + Boolean.hashCode(this.isReadOnly)) * 31) + Boolean.hashCode(this.isFocused)) * 31) + Boolean.hashCode(this.isVisible)) * 31;
        FormFieldValidationError formFieldValidationError = this.validationError;
        int iHashCode6 = (iHashCode5 + (formFieldValidationError == null ? 0 : formFieldValidationError.hashCode())) * 31;
        LocalDateTime localDateTime = this.valueModifiedDateTime;
        return ((iHashCode6 + (localDateTime != null ? localDateTime.hashCode() : 0)) * 31) + Boolean.hashCode(this.isMultiLine);
    }

    public String toString() {
        return "NumericFormFieldProperty(id=" + this.id + ", label=" + this.label + ", value=" + this.value + ", display=" + this.display + ", placeholder=" + this.placeholder + ", isRequired=" + this.isRequired + ", minValue=" + this.minValue + ", maxValue=" + this.maxValue + ", isEnabled=" + this.isEnabled + ", isReadOnly=" + this.isReadOnly + ", isFocused=" + this.isFocused + ", isVisible=" + this.isVisible + ", validationError=" + this.validationError + ", valueModifiedDateTime=" + this.valueModifiedDateTime + ", isMultiLine=" + this.isMultiLine + ")";
    }

    /* JADX INFO: compiled from: NumericFormFieldProperty.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00070\u00060\u0005\"\u0004\b\u0001\u0010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00070\u0005¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/NumericFormFieldProperty$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/NumericFormFieldProperty;", "T", "typeSerial0", "core"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final <T> KSerializer<NumericFormFieldProperty<T>> serializer(KSerializer<T> typeSerial0) {
            Intrinsics.checkNotNullParameter(typeSerial0, "typeSerial0");
            return new NumericFormFieldProperty$$serializer(typeSerial0);
        }
    }

    static {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.cccis.cccone.xrfmobile.core.ui.componentModel.NumericFormFieldProperty", null, 15);
        pluginGeneratedSerialDescriptor.addElement("id", false);
        pluginGeneratedSerialDescriptor.addElement("label", true);
        pluginGeneratedSerialDescriptor.addElement("value", true);
        pluginGeneratedSerialDescriptor.addElement(Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION, true);
        pluginGeneratedSerialDescriptor.addElement("placeholder", true);
        pluginGeneratedSerialDescriptor.addElement("isRequired", true);
        pluginGeneratedSerialDescriptor.addElement("minValue", false);
        pluginGeneratedSerialDescriptor.addElement("maxValue", true);
        pluginGeneratedSerialDescriptor.addElement(com.google.firebase.perf.util.Constants.ENABLE_DISABLE, true);
        pluginGeneratedSerialDescriptor.addElement("isReadOnly", true);
        pluginGeneratedSerialDescriptor.addElement("isFocused", true);
        pluginGeneratedSerialDescriptor.addElement("isVisible", true);
        pluginGeneratedSerialDescriptor.addElement("validationError", true);
        pluginGeneratedSerialDescriptor.addElement("valueModifiedDateTime", true);
        pluginGeneratedSerialDescriptor.addElement("isMultiLine", true);
        $cachedDescriptor = pluginGeneratedSerialDescriptor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ NumericFormFieldProperty(int i, String str, String str2, Number number, String str3, String str4, boolean z, Number number2, Number number3, boolean z2, boolean z3, boolean z4, boolean z5, FormFieldValidationError formFieldValidationError, LocalDateTime localDateTime, boolean z6, SerializationConstructorMarker serializationConstructorMarker) {
        if (65 != (i & 65)) {
            PluginExceptionsKt.throwMissingFieldException(i, 65, $cachedDescriptor);
        }
        this.id = str;
        if ((i & 2) == 0) {
            this.label = null;
        } else {
            this.label = str2;
        }
        if ((i & 4) == 0) {
            this.value = null;
        } else {
            this.value = number;
        }
        if ((i & 8) == 0) {
            this.display = "";
        } else {
            this.display = str3;
        }
        if ((i & 16) == 0) {
            this.placeholder = null;
        } else {
            this.placeholder = str4;
        }
        if ((i & 32) == 0) {
            this.isRequired = false;
        } else {
            this.isRequired = z;
        }
        this.minValue = number2;
        if ((i & 128) == 0) {
            this.maxValue = null;
        } else {
            this.maxValue = number3;
        }
        if ((i & 256) == 0) {
            this.isEnabled = true;
        } else {
            this.isEnabled = z2;
        }
        if ((i & 512) == 0) {
            this.isReadOnly = false;
        } else {
            this.isReadOnly = z3;
        }
        if ((i & 1024) == 0) {
            this.isFocused = false;
        } else {
            this.isFocused = z4;
        }
        if ((i & 2048) == 0) {
            this.isVisible = true;
        } else {
            this.isVisible = z5;
        }
        if ((i & 4096) == 0) {
            this.validationError = null;
        } else {
            this.validationError = formFieldValidationError;
        }
        if ((i & 8192) == 0) {
            this.valueModifiedDateTime = null;
        } else {
            this.valueModifiedDateTime = localDateTime;
        }
        if ((i & 16384) == 0) {
            this.isMultiLine = false;
        } else {
            this.isMultiLine = z6;
        }
    }

    public NumericFormFieldProperty(String id, String str, T t, String display, String str2, boolean z, T minValue, T t2, boolean z2, boolean z3, boolean z4, boolean z5, FormFieldValidationError formFieldValidationError, LocalDateTime localDateTime, boolean z6) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(display, "display");
        Intrinsics.checkNotNullParameter(minValue, "minValue");
        this.id = id;
        this.label = str;
        this.value = t;
        this.display = display;
        this.placeholder = str2;
        this.isRequired = z;
        this.minValue = minValue;
        this.maxValue = t2;
        this.isEnabled = z2;
        this.isReadOnly = z3;
        this.isFocused = z4;
        this.isVisible = z5;
        this.validationError = formFieldValidationError;
        this.valueModifiedDateTime = localDateTime;
        this.isMultiLine = z6;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(NumericFormFieldProperty self, CompositeEncoder output, SerialDescriptor serialDesc, KSerializer typeSerial0) {
        output.encodeStringElement(serialDesc, 0, self.id);
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.label != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.label);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.value != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, typeSerial0, self.value);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.display, "")) {
            output.encodeStringElement(serialDesc, 3, self.display);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.placeholder != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.placeholder);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.isRequired) {
            output.encodeBooleanElement(serialDesc, 5, self.isRequired);
        }
        KSerializer kSerializer = typeSerial0;
        output.encodeSerializableElement(serialDesc, 6, kSerializer, self.minValue);
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.maxValue != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, kSerializer, self.maxValue);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || !self.isEnabled) {
            output.encodeBooleanElement(serialDesc, 8, self.isEnabled);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || self.isReadOnly) {
            output.encodeBooleanElement(serialDesc, 9, self.isReadOnly);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || self.isFocused) {
            output.encodeBooleanElement(serialDesc, 10, self.isFocused);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || !self.isVisible) {
            output.encodeBooleanElement(serialDesc, 11, self.isVisible);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 12) || self.validationError != null) {
            output.encodeNullableSerializableElement(serialDesc, 12, FormFieldValidationError$$serializer.INSTANCE, self.validationError);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 13) || self.valueModifiedDateTime != null) {
            output.encodeNullableSerializableElement(serialDesc, 13, LocalDateTimeSerializer.INSTANCE, self.valueModifiedDateTime);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 14) || self.isMultiLine) {
            output.encodeBooleanElement(serialDesc, 14, self.isMultiLine);
        }
    }

    public final String getId() {
        return this.id;
    }

    public final String getLabel() {
        return this.label;
    }

    public final T getValue() {
        return this.value;
    }

    public /* synthetic */ NumericFormFieldProperty(String str, String str2, Number number, String str3, String str4, boolean z, Number number2, Number number3, boolean z2, boolean z3, boolean z4, boolean z5, FormFieldValidationError formFieldValidationError, LocalDateTime localDateTime, boolean z6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : number, (i & 8) != 0 ? "" : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? false : z, number2, (i & 128) != 0 ? null : number3, (i & 256) != 0 ? true : z2, (i & 512) != 0 ? false : z3, (i & 1024) != 0 ? false : z4, (i & 2048) != 0 ? true : z5, (i & 4096) != 0 ? null : formFieldValidationError, (i & 8192) != 0 ? null : localDateTime, (i & 16384) != 0 ? false : z6);
    }

    public final String getDisplay() {
        return this.display;
    }

    public final String getPlaceholder() {
        return this.placeholder;
    }

    public final boolean isRequired() {
        return this.isRequired;
    }

    public final T getMinValue() {
        return this.minValue;
    }

    public final T getMaxValue() {
        return this.maxValue;
    }

    public final boolean isEnabled() {
        return this.isEnabled;
    }

    public final boolean isReadOnly() {
        return this.isReadOnly;
    }

    public final boolean isFocused() {
        return this.isFocused;
    }

    public final boolean isVisible() {
        return this.isVisible;
    }

    public final FormFieldValidationError getValidationError() {
        return this.validationError;
    }

    public final LocalDateTime getValueModifiedDateTime() {
        return this.valueModifiedDateTime;
    }

    public final boolean isMultiLine() {
        return this.isMultiLine;
    }

    public final boolean getHasWarning() {
        return this.validationError instanceof WarningFieldValidationError;
    }

    public final boolean getHasRequiredFieldError() {
        return this.validationError instanceof RequiredFieldValidationError;
    }
}
