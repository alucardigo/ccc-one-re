package com.cccis.cccone.xrfmobile.core.ui.componentModel;

import com.google.firebase.messaging.Constants;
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
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: FormFieldProperty.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b0\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 X*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0002:\u0002WXB¿\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00018\u0000\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00018\u0000\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00018\u0000\u0012\b\b\u0002\u0010\u000f\u001a\u00020\n\u0012\b\b\u0002\u0010\u0010\u001a\u00020\n\u0012\b\b\u0002\u0010\u0011\u001a\u00020\n\u0012\b\b\u0002\u0010\u0012\u001a\u00020\n\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\b\b\u0002\u0010\u0017\u001a\u00020\n\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001aB¹\u0001\b\u0010\u0012\u0006\u0010\u001b\u001a\u00020\f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00018\u0000\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00018\u0000\u0012\b\u0010\u000e\u001a\u0004\u0018\u00018\u0000\u0012\u0006\u0010\u000f\u001a\u00020\n\u0012\u0006\u0010\u0010\u001a\u00020\n\u0012\u0006\u0010\u0011\u001a\u00020\n\u0012\u0006\u0010\u0012\u001a\u00020\n\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\u0006\u0010\u0017\u001a\u00020\n\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u0019\u0010\u001eJ\t\u00106\u001a\u00020\u0004HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0010\u00108\u001a\u0004\u0018\u00018\u0000HÆ\u0003¢\u0006\u0002\u0010#J\t\u00109\u001a\u00020\u0004HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010;\u001a\u00020\nHÆ\u0003J\u0010\u0010<\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010)J\u0010\u0010=\u001a\u0004\u0018\u00018\u0000HÆ\u0003¢\u0006\u0002\u0010#J\u0010\u0010>\u001a\u0004\u0018\u00018\u0000HÆ\u0003¢\u0006\u0002\u0010#J\t\u0010?\u001a\u00020\nHÆ\u0003J\t\u0010@\u001a\u00020\nHÆ\u0003J\t\u0010A\u001a\u00020\nHÆ\u0003J\t\u0010B\u001a\u00020\nHÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0016HÆ\u0003J\t\u0010E\u001a\u00020\nHÆ\u0003J\t\u0010F\u001a\u00020\u0004HÆ\u0003JÎ\u0001\u0010G\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00018\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00018\u00002\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00018\u00002\b\b\u0002\u0010\u000f\u001a\u00020\n2\b\b\u0002\u0010\u0010\u001a\u00020\n2\b\b\u0002\u0010\u0011\u001a\u00020\n2\b\b\u0002\u0010\u0012\u001a\u00020\n2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u0017\u001a\u00020\n2\b\b\u0002\u0010\u0018\u001a\u00020\u0004HÆ\u0001¢\u0006\u0002\u0010HJ\u0014\u0010I\u001a\u00020\n2\b\u0010J\u001a\u0004\u0018\u00010\u0002HÖ\u0083\u0004J\n\u0010K\u001a\u00020\fHÖ\u0081\u0004J\n\u0010L\u001a\u00020\u0004HÖ\u0081\u0004JE\u0010M\u001a\u00020N\"\n\b\u0001\u0010\u0001*\u0004\u0018\u00010\u00022\f\u0010O\u001a\b\u0012\u0004\u0012\u0002H\u00010\u00002\u0006\u0010P\u001a\u00020Q2\u0006\u0010R\u001a\u00020S2\f\u0010T\u001a\b\u0012\u0004\u0012\u0002H\u00010UH\u0001¢\u0006\u0002\bVR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0015\u0010\u0006\u001a\u0004\u0018\u00018\u0000¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010 R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010 R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010'R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010*\u001a\u0004\b(\u0010)R\u0015\u0010\r\u001a\u0004\u0018\u00018\u0000¢\u0006\n\n\u0002\u0010$\u001a\u0004\b+\u0010#R\u0015\u0010\u000e\u001a\u0004\u0018\u00018\u0000¢\u0006\n\n\u0002\u0010$\u001a\u0004\b,\u0010#R\u0011\u0010\u000f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010'R\u0011\u0010\u0010\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010'R\u0011\u0010\u0011\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010'R\u0011\u0010\u0012\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010'R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0011\u0010\u0017\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010'R\u0011\u0010\u0018\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u0010 R\u0011\u00102\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b3\u0010'R\u0011\u00104\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b5\u0010'¨\u0006Y"}, d2 = {"Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;", "T", "", "id", "", "label", "value", Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION, "placeholder", "isRequired", "", "maxLength", "", "minValue", "maxValue", com.google.firebase.perf.util.Constants.ENABLE_DISABLE, "isReadOnly", "isFocused", "isVisible", "validationError", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldValidationError;", "valueModifiedDateTime", "Lkotlinx/datetime/LocalDateTime;", "isMultiLine", "invalidCharacterSet", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Integer;Ljava/lang/Object;Ljava/lang/Object;ZZZZLcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldValidationError;Lkotlinx/datetime/LocalDateTime;ZLjava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Integer;Ljava/lang/Object;Ljava/lang/Object;ZZZZLcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldValidationError;Lkotlinx/datetime/LocalDateTime;ZLjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getLabel", "getValue", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getDisplay", "getPlaceholder", "()Z", "getMaxLength", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMinValue", "getMaxValue", "getValidationError", "()Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldValidationError;", "getValueModifiedDateTime", "()Lkotlinx/datetime/LocalDateTime;", "getInvalidCharacterSet", "hasWarning", "getHasWarning", "hasRequiredFieldError", "getHasRequiredFieldError", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Integer;Ljava/lang/Object;Ljava/lang/Object;ZZZZLcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldValidationError;Lkotlinx/datetime/LocalDateTime;ZLjava/lang/String;)Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "typeSerial0", "Lkotlinx/serialization/KSerializer;", "write$Self$core", "$serializer", "Companion", "core"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class FormFieldProperty<T> {
    private static final SerialDescriptor $cachedDescriptor;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String display;
    private final String id;
    private final String invalidCharacterSet;
    private final boolean isEnabled;
    private final boolean isFocused;
    private final boolean isMultiLine;
    private final boolean isReadOnly;
    private final boolean isRequired;
    private final boolean isVisible;
    private final String label;
    private final Integer maxLength;
    private final T maxValue;
    private final T minValue;
    private final String placeholder;
    private final FormFieldValidationError validationError;
    private final T value;
    private final LocalDateTime valueModifiedDateTime;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FormFieldProperty copy$default(FormFieldProperty formFieldProperty, String str, String str2, Object obj, String str3, String str4, boolean z, Integer num, Object obj2, Object obj3, boolean z2, boolean z3, boolean z4, boolean z5, FormFieldValidationError formFieldValidationError, LocalDateTime localDateTime, boolean z6, String str5, int i, Object obj4) {
        String str6;
        boolean z7;
        String str7 = (i & 1) != 0 ? formFieldProperty.id : str;
        String str8 = (i & 2) != 0 ? formFieldProperty.label : str2;
        Object obj5 = (i & 4) != 0 ? formFieldProperty.value : obj;
        String str9 = (i & 8) != 0 ? formFieldProperty.display : str3;
        String str10 = (i & 16) != 0 ? formFieldProperty.placeholder : str4;
        boolean z8 = (i & 32) != 0 ? formFieldProperty.isRequired : z;
        Integer num2 = (i & 64) != 0 ? formFieldProperty.maxLength : num;
        Object obj6 = (i & 128) != 0 ? formFieldProperty.minValue : obj2;
        Object obj7 = (i & 256) != 0 ? formFieldProperty.maxValue : obj3;
        boolean z9 = (i & 512) != 0 ? formFieldProperty.isEnabled : z2;
        boolean z10 = (i & 1024) != 0 ? formFieldProperty.isReadOnly : z3;
        boolean z11 = (i & 2048) != 0 ? formFieldProperty.isFocused : z4;
        boolean z12 = (i & 4096) != 0 ? formFieldProperty.isVisible : z5;
        FormFieldValidationError formFieldValidationError2 = (i & 8192) != 0 ? formFieldProperty.validationError : formFieldValidationError;
        String str11 = str7;
        LocalDateTime localDateTime2 = (i & 16384) != 0 ? formFieldProperty.valueModifiedDateTime : localDateTime;
        boolean z13 = (i & 32768) != 0 ? formFieldProperty.isMultiLine : z6;
        if ((i & 65536) != 0) {
            z7 = z13;
            str6 = formFieldProperty.invalidCharacterSet;
        } else {
            str6 = str5;
            z7 = z13;
        }
        return formFieldProperty.copy(str11, str8, obj5, str9, str10, z8, num2, obj6, obj7, z9, z10, z11, z12, formFieldValidationError2, localDateTime2, z7, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getIsReadOnly() {
        return this.isReadOnly;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getIsFocused() {
        return this.isFocused;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getIsVisible() {
        return this.isVisible;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final FormFieldValidationError getValidationError() {
        return this.validationError;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final LocalDateTime getValueModifiedDateTime() {
        return this.valueModifiedDateTime;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final boolean getIsMultiLine() {
        return this.isMultiLine;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getInvalidCharacterSet() {
        return this.invalidCharacterSet;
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

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getMaxLength() {
        return this.maxLength;
    }

    public final T component8() {
        return this.minValue;
    }

    public final T component9() {
        return this.maxValue;
    }

    public final FormFieldProperty<T> copy(String id, String label, T value, String display, String placeholder, boolean isRequired, Integer maxLength, T minValue, T maxValue, boolean isEnabled, boolean isReadOnly, boolean isFocused, boolean isVisible, FormFieldValidationError validationError, LocalDateTime valueModifiedDateTime, boolean isMultiLine, String invalidCharacterSet) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(display, "display");
        Intrinsics.checkNotNullParameter(invalidCharacterSet, "invalidCharacterSet");
        return new FormFieldProperty<>(id, label, value, display, placeholder, isRequired, maxLength, minValue, maxValue, isEnabled, isReadOnly, isFocused, isVisible, validationError, valueModifiedDateTime, isMultiLine, invalidCharacterSet);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FormFieldProperty)) {
            return false;
        }
        FormFieldProperty formFieldProperty = (FormFieldProperty) other;
        return Intrinsics.areEqual(this.id, formFieldProperty.id) && Intrinsics.areEqual(this.label, formFieldProperty.label) && Intrinsics.areEqual(this.value, formFieldProperty.value) && Intrinsics.areEqual(this.display, formFieldProperty.display) && Intrinsics.areEqual(this.placeholder, formFieldProperty.placeholder) && this.isRequired == formFieldProperty.isRequired && Intrinsics.areEqual(this.maxLength, formFieldProperty.maxLength) && Intrinsics.areEqual(this.minValue, formFieldProperty.minValue) && Intrinsics.areEqual(this.maxValue, formFieldProperty.maxValue) && this.isEnabled == formFieldProperty.isEnabled && this.isReadOnly == formFieldProperty.isReadOnly && this.isFocused == formFieldProperty.isFocused && this.isVisible == formFieldProperty.isVisible && Intrinsics.areEqual(this.validationError, formFieldProperty.validationError) && Intrinsics.areEqual(this.valueModifiedDateTime, formFieldProperty.valueModifiedDateTime) && this.isMultiLine == formFieldProperty.isMultiLine && Intrinsics.areEqual(this.invalidCharacterSet, formFieldProperty.invalidCharacterSet);
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.label;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        T t = this.value;
        int iHashCode3 = (((iHashCode2 + (t == null ? 0 : t.hashCode())) * 31) + this.display.hashCode()) * 31;
        String str2 = this.placeholder;
        int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.isRequired)) * 31;
        Integer num = this.maxLength;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        T t2 = this.minValue;
        int iHashCode6 = (iHashCode5 + (t2 == null ? 0 : t2.hashCode())) * 31;
        T t3 = this.maxValue;
        int iHashCode7 = (((((((((iHashCode6 + (t3 == null ? 0 : t3.hashCode())) * 31) + Boolean.hashCode(this.isEnabled)) * 31) + Boolean.hashCode(this.isReadOnly)) * 31) + Boolean.hashCode(this.isFocused)) * 31) + Boolean.hashCode(this.isVisible)) * 31;
        FormFieldValidationError formFieldValidationError = this.validationError;
        int iHashCode8 = (iHashCode7 + (formFieldValidationError == null ? 0 : formFieldValidationError.hashCode())) * 31;
        LocalDateTime localDateTime = this.valueModifiedDateTime;
        return ((((iHashCode8 + (localDateTime != null ? localDateTime.hashCode() : 0)) * 31) + Boolean.hashCode(this.isMultiLine)) * 31) + this.invalidCharacterSet.hashCode();
    }

    public String toString() {
        return "FormFieldProperty(id=" + this.id + ", label=" + this.label + ", value=" + this.value + ", display=" + this.display + ", placeholder=" + this.placeholder + ", isRequired=" + this.isRequired + ", maxLength=" + this.maxLength + ", minValue=" + this.minValue + ", maxValue=" + this.maxValue + ", isEnabled=" + this.isEnabled + ", isReadOnly=" + this.isReadOnly + ", isFocused=" + this.isFocused + ", isVisible=" + this.isVisible + ", validationError=" + this.validationError + ", valueModifiedDateTime=" + this.valueModifiedDateTime + ", isMultiLine=" + this.isMultiLine + ", invalidCharacterSet=" + this.invalidCharacterSet + ")";
    }

    /* JADX INFO: compiled from: FormFieldProperty.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00070\u00060\u0005\"\u0004\b\u0001\u0010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00070\u0005¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;", "T", "typeSerial0", "core"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final <T> KSerializer<FormFieldProperty<T>> serializer(KSerializer<T> typeSerial0) {
            Intrinsics.checkNotNullParameter(typeSerial0, "typeSerial0");
            return new FormFieldProperty$$serializer(typeSerial0);
        }
    }

    static {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldProperty", null, 17);
        pluginGeneratedSerialDescriptor.addElement("id", false);
        pluginGeneratedSerialDescriptor.addElement("label", true);
        pluginGeneratedSerialDescriptor.addElement("value", true);
        pluginGeneratedSerialDescriptor.addElement(Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION, true);
        pluginGeneratedSerialDescriptor.addElement("placeholder", true);
        pluginGeneratedSerialDescriptor.addElement("isRequired", true);
        pluginGeneratedSerialDescriptor.addElement("maxLength", true);
        pluginGeneratedSerialDescriptor.addElement("minValue", true);
        pluginGeneratedSerialDescriptor.addElement("maxValue", true);
        pluginGeneratedSerialDescriptor.addElement(com.google.firebase.perf.util.Constants.ENABLE_DISABLE, true);
        pluginGeneratedSerialDescriptor.addElement("isReadOnly", true);
        pluginGeneratedSerialDescriptor.addElement("isFocused", true);
        pluginGeneratedSerialDescriptor.addElement("isVisible", true);
        pluginGeneratedSerialDescriptor.addElement("validationError", true);
        pluginGeneratedSerialDescriptor.addElement("valueModifiedDateTime", true);
        pluginGeneratedSerialDescriptor.addElement("isMultiLine", true);
        pluginGeneratedSerialDescriptor.addElement("invalidCharacterSet", true);
        $cachedDescriptor = pluginGeneratedSerialDescriptor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ FormFieldProperty(int i, String str, String str2, Object obj, String str3, String str4, boolean z, Integer num, Object obj2, Object obj3, boolean z2, boolean z3, boolean z4, boolean z5, FormFieldValidationError formFieldValidationError, LocalDateTime localDateTime, boolean z6, String str5, SerializationConstructorMarker serializationConstructorMarker) {
        if (1 != (i & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1, $cachedDescriptor);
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
            this.value = obj;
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
        if ((i & 64) == 0) {
            this.maxLength = null;
        } else {
            this.maxLength = num;
        }
        if ((i & 128) == 0) {
            this.minValue = null;
        } else {
            this.minValue = obj2;
        }
        if ((i & 256) == 0) {
            this.maxValue = null;
        } else {
            this.maxValue = obj3;
        }
        if ((i & 512) == 0) {
            this.isEnabled = true;
        } else {
            this.isEnabled = z2;
        }
        if ((i & 1024) == 0) {
            this.isReadOnly = false;
        } else {
            this.isReadOnly = z3;
        }
        if ((i & 2048) == 0) {
            this.isFocused = false;
        } else {
            this.isFocused = z4;
        }
        if ((i & 4096) == 0) {
            this.isVisible = true;
        } else {
            this.isVisible = z5;
        }
        if ((i & 8192) == 0) {
            this.validationError = null;
        } else {
            this.validationError = formFieldValidationError;
        }
        if ((i & 16384) == 0) {
            this.valueModifiedDateTime = null;
        } else {
            this.valueModifiedDateTime = localDateTime;
        }
        if ((32768 & i) == 0) {
            this.isMultiLine = false;
        } else {
            this.isMultiLine = z6;
        }
        if ((i & 65536) == 0) {
            this.invalidCharacterSet = "";
        } else {
            this.invalidCharacterSet = str5;
        }
    }

    public FormFieldProperty(String id, String str, T t, String display, String str2, boolean z, Integer num, T t2, T t3, boolean z2, boolean z3, boolean z4, boolean z5, FormFieldValidationError formFieldValidationError, LocalDateTime localDateTime, boolean z6, String invalidCharacterSet) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(display, "display");
        Intrinsics.checkNotNullParameter(invalidCharacterSet, "invalidCharacterSet");
        this.id = id;
        this.label = str;
        this.value = t;
        this.display = display;
        this.placeholder = str2;
        this.isRequired = z;
        this.maxLength = num;
        this.minValue = t2;
        this.maxValue = t3;
        this.isEnabled = z2;
        this.isReadOnly = z3;
        this.isFocused = z4;
        this.isVisible = z5;
        this.validationError = formFieldValidationError;
        this.valueModifiedDateTime = localDateTime;
        this.isMultiLine = z6;
        this.invalidCharacterSet = invalidCharacterSet;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(FormFieldProperty self, CompositeEncoder output, SerialDescriptor serialDesc, KSerializer typeSerial0) {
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
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.maxLength != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, IntSerializer.INSTANCE, self.maxLength);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.minValue != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, typeSerial0, self.minValue);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.maxValue != null) {
            output.encodeNullableSerializableElement(serialDesc, 8, typeSerial0, self.maxValue);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || !self.isEnabled) {
            output.encodeBooleanElement(serialDesc, 9, self.isEnabled);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || self.isReadOnly) {
            output.encodeBooleanElement(serialDesc, 10, self.isReadOnly);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || self.isFocused) {
            output.encodeBooleanElement(serialDesc, 11, self.isFocused);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 12) || !self.isVisible) {
            output.encodeBooleanElement(serialDesc, 12, self.isVisible);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 13) || self.validationError != null) {
            output.encodeNullableSerializableElement(serialDesc, 13, FormFieldValidationError$$serializer.INSTANCE, self.validationError);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 14) || self.valueModifiedDateTime != null) {
            output.encodeNullableSerializableElement(serialDesc, 14, LocalDateTimeSerializer.INSTANCE, self.valueModifiedDateTime);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 15) || self.isMultiLine) {
            output.encodeBooleanElement(serialDesc, 15, self.isMultiLine);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 16) && Intrinsics.areEqual(self.invalidCharacterSet, "")) {
            return;
        }
        output.encodeStringElement(serialDesc, 16, self.invalidCharacterSet);
    }

    public /* synthetic */ FormFieldProperty(String str, String str2, Object obj, String str3, String str4, boolean z, Integer num, Object obj2, Object obj3, boolean z2, boolean z3, boolean z4, boolean z5, FormFieldValidationError formFieldValidationError, LocalDateTime localDateTime, boolean z6, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : obj, (i & 8) != 0 ? "" : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? false : z, (i & 64) != 0 ? null : num, (i & 128) != 0 ? null : obj2, (i & 256) != 0 ? null : obj3, (i & 512) != 0 ? true : z2, (i & 1024) != 0 ? false : z3, (i & 2048) != 0 ? false : z4, (i & 4096) == 0 ? z5 : true, (i & 8192) != 0 ? null : formFieldValidationError, (i & 16384) != 0 ? null : localDateTime, (i & 32768) != 0 ? false : z6, (i & 65536) != 0 ? "" : str5);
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

    public final String getDisplay() {
        return this.display;
    }

    public final String getPlaceholder() {
        return this.placeholder;
    }

    public final boolean isRequired() {
        return this.isRequired;
    }

    public final Integer getMaxLength() {
        return this.maxLength;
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

    public final String getInvalidCharacterSet() {
        return this.invalidCharacterSet;
    }

    public final boolean getHasWarning() {
        return this.validationError instanceof WarningFieldValidationError;
    }

    public final boolean getHasRequiredFieldError() {
        return this.validationError instanceof RequiredFieldValidationError;
    }
}
