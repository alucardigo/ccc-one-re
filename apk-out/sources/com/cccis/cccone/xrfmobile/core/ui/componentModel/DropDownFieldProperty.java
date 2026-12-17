package com.cccis.cccone.xrfmobile.core.ui.componentModel;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.perf.util.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: DropDownFieldProperty.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 D*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0002:\u0002CDB\u0089\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00070\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014B\u0091\u0001\b\u0010\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\u0014\u0010\t\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0007\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\f\u0012\u0006\u0010\u0010\u001a\u00020\f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u0013\u0010\u0019J\t\u0010)\u001a\u00020\u0004HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0011\u0010+\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0007HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0015\u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00070\nHÆ\u0003J\t\u0010.\u001a\u00020\fHÆ\u0003J\t\u0010/\u001a\u00020\fHÆ\u0003J\t\u00100\u001a\u00020\fHÆ\u0003J\t\u00101\u001a\u00020\fHÆ\u0003J\t\u00102\u001a\u00020\fHÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u0097\u0001\u00104\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00070\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÆ\u0001J\u0014\u00105\u001a\u00020\f2\b\u00106\u001a\u0004\u0018\u00010\u0002HÖ\u0083\u0004J\n\u00107\u001a\u00020\u0016HÖ\u0081\u0004J\n\u00108\u001a\u00020\u0004HÖ\u0081\u0004JE\u00109\u001a\u00020:\"\n\b\u0001\u0010\u0001*\u0004\u0018\u00010\u00022\f\u0010;\u001a\b\u0012\u0004\u0012\u0002H\u00010\u00002\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020?2\f\u0010@\u001a\b\u0012\u0004\u0012\u0002H\u00010AH\u0001¢\u0006\u0002\bBR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001bR\u001d\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00070\n¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\"R\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\"R\u0011\u0010\u000e\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\"R\u0011\u0010\u000f\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\"R\u0011\u0010\u0010\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\"R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010%\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b&\u0010\"R\u0011\u0010'\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b(\u0010\"¨\u0006E"}, d2 = {"Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFieldProperty;", "T", "", "id", "", "label", "selectedItem", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/PickerItem;", "placeholder", FirebaseAnalytics.Param.ITEMS, "", "isRequired", "", Constants.ENABLE_DISABLE, "isReadOnly", "isFocused", "isVisible", "validationError", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldValidationError;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/PickerItem;Ljava/lang/String;Ljava/util/List;ZZZZZLcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldValidationError;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/PickerItem;Ljava/lang/String;Ljava/util/List;ZZZZZLcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldValidationError;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getLabel", "getSelectedItem", "()Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/PickerItem;", "getPlaceholder", "getItems", "()Ljava/util/List;", "()Z", "getValidationError", "()Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldValidationError;", "hasWarning", "getHasWarning", "hasRequiredFieldError", "getHasRequiredFieldError", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "typeSerial0", "Lkotlinx/serialization/KSerializer;", "write$Self$core", "$serializer", "Companion", "core"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class DropDownFieldProperty<T> {
    private static final SerialDescriptor $cachedDescriptor;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String id;
    private final boolean isEnabled;
    private final boolean isFocused;
    private final boolean isReadOnly;
    private final boolean isRequired;
    private final boolean isVisible;
    private final List<PickerItem<T>> items;
    private final String label;
    private final String placeholder;
    private final PickerItem<T> selectedItem;
    private final FormFieldValidationError validationError;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DropDownFieldProperty copy$default(DropDownFieldProperty dropDownFieldProperty, String str, String str2, PickerItem pickerItem, String str3, List list, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, FormFieldValidationError formFieldValidationError, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dropDownFieldProperty.id;
        }
        if ((i & 2) != 0) {
            str2 = dropDownFieldProperty.label;
        }
        if ((i & 4) != 0) {
            pickerItem = dropDownFieldProperty.selectedItem;
        }
        if ((i & 8) != 0) {
            str3 = dropDownFieldProperty.placeholder;
        }
        if ((i & 16) != 0) {
            list = dropDownFieldProperty.items;
        }
        if ((i & 32) != 0) {
            z = dropDownFieldProperty.isRequired;
        }
        if ((i & 64) != 0) {
            z2 = dropDownFieldProperty.isEnabled;
        }
        if ((i & 128) != 0) {
            z3 = dropDownFieldProperty.isReadOnly;
        }
        if ((i & 256) != 0) {
            z4 = dropDownFieldProperty.isFocused;
        }
        if ((i & 512) != 0) {
            z5 = dropDownFieldProperty.isVisible;
        }
        if ((i & 1024) != 0) {
            formFieldValidationError = dropDownFieldProperty.validationError;
        }
        boolean z6 = z5;
        FormFieldValidationError formFieldValidationError2 = formFieldValidationError;
        boolean z7 = z3;
        boolean z8 = z4;
        boolean z9 = z;
        boolean z10 = z2;
        List list2 = list;
        PickerItem pickerItem2 = pickerItem;
        return dropDownFieldProperty.copy(str, str2, pickerItem2, str3, list2, z9, z10, z7, z8, z6, formFieldValidationError2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getIsVisible() {
        return this.isVisible;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final FormFieldValidationError getValidationError() {
        return this.validationError;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    public final PickerItem<T> component3() {
        return this.selectedItem;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPlaceholder() {
        return this.placeholder;
    }

    public final List<PickerItem<T>> component5() {
        return this.items;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsRequired() {
        return this.isRequired;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsReadOnly() {
        return this.isReadOnly;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getIsFocused() {
        return this.isFocused;
    }

    public final DropDownFieldProperty<T> copy(String id, String label, PickerItem<T> selectedItem, String placeholder, List<PickerItem<T>> items, boolean isRequired, boolean isEnabled, boolean isReadOnly, boolean isFocused, boolean isVisible, FormFieldValidationError validationError) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(items, "items");
        return new DropDownFieldProperty<>(id, label, selectedItem, placeholder, items, isRequired, isEnabled, isReadOnly, isFocused, isVisible, validationError);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DropDownFieldProperty)) {
            return false;
        }
        DropDownFieldProperty dropDownFieldProperty = (DropDownFieldProperty) other;
        return Intrinsics.areEqual(this.id, dropDownFieldProperty.id) && Intrinsics.areEqual(this.label, dropDownFieldProperty.label) && Intrinsics.areEqual(this.selectedItem, dropDownFieldProperty.selectedItem) && Intrinsics.areEqual(this.placeholder, dropDownFieldProperty.placeholder) && Intrinsics.areEqual(this.items, dropDownFieldProperty.items) && this.isRequired == dropDownFieldProperty.isRequired && this.isEnabled == dropDownFieldProperty.isEnabled && this.isReadOnly == dropDownFieldProperty.isReadOnly && this.isFocused == dropDownFieldProperty.isFocused && this.isVisible == dropDownFieldProperty.isVisible && Intrinsics.areEqual(this.validationError, dropDownFieldProperty.validationError);
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.label;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        PickerItem<T> pickerItem = this.selectedItem;
        int iHashCode3 = (iHashCode2 + (pickerItem == null ? 0 : pickerItem.hashCode())) * 31;
        String str2 = this.placeholder;
        int iHashCode4 = (((((((((((((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.items.hashCode()) * 31) + Boolean.hashCode(this.isRequired)) * 31) + Boolean.hashCode(this.isEnabled)) * 31) + Boolean.hashCode(this.isReadOnly)) * 31) + Boolean.hashCode(this.isFocused)) * 31) + Boolean.hashCode(this.isVisible)) * 31;
        FormFieldValidationError formFieldValidationError = this.validationError;
        return iHashCode4 + (formFieldValidationError != null ? formFieldValidationError.hashCode() : 0);
    }

    public String toString() {
        return "DropDownFieldProperty(id=" + this.id + ", label=" + this.label + ", selectedItem=" + this.selectedItem + ", placeholder=" + this.placeholder + ", items=" + this.items + ", isRequired=" + this.isRequired + ", isEnabled=" + this.isEnabled + ", isReadOnly=" + this.isReadOnly + ", isFocused=" + this.isFocused + ", isVisible=" + this.isVisible + ", validationError=" + this.validationError + ")";
    }

    /* JADX INFO: compiled from: DropDownFieldProperty.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00070\u00060\u0005\"\u0004\b\u0001\u0010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00070\u0005¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFieldProperty$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFieldProperty;", "T", "typeSerial0", "core"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final <T> KSerializer<DropDownFieldProperty<T>> serializer(KSerializer<T> typeSerial0) {
            Intrinsics.checkNotNullParameter(typeSerial0, "typeSerial0");
            return new DropDownFieldProperty$$serializer(typeSerial0);
        }
    }

    static {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.cccis.cccone.xrfmobile.core.ui.componentModel.DropDownFieldProperty", null, 11);
        pluginGeneratedSerialDescriptor.addElement("id", false);
        pluginGeneratedSerialDescriptor.addElement("label", true);
        pluginGeneratedSerialDescriptor.addElement("selectedItem", false);
        pluginGeneratedSerialDescriptor.addElement("placeholder", true);
        pluginGeneratedSerialDescriptor.addElement(FirebaseAnalytics.Param.ITEMS, false);
        pluginGeneratedSerialDescriptor.addElement("isRequired", true);
        pluginGeneratedSerialDescriptor.addElement(Constants.ENABLE_DISABLE, true);
        pluginGeneratedSerialDescriptor.addElement("isReadOnly", true);
        pluginGeneratedSerialDescriptor.addElement("isFocused", true);
        pluginGeneratedSerialDescriptor.addElement("isVisible", true);
        pluginGeneratedSerialDescriptor.addElement("validationError", true);
        $cachedDescriptor = pluginGeneratedSerialDescriptor;
    }

    public /* synthetic */ DropDownFieldProperty(int i, String str, String str2, PickerItem pickerItem, String str3, List list, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, FormFieldValidationError formFieldValidationError, SerializationConstructorMarker serializationConstructorMarker) {
        if (21 != (i & 21)) {
            PluginExceptionsKt.throwMissingFieldException(i, 21, $cachedDescriptor);
        }
        this.id = str;
        if ((i & 2) == 0) {
            this.label = null;
        } else {
            this.label = str2;
        }
        this.selectedItem = pickerItem;
        if ((i & 8) == 0) {
            this.placeholder = null;
        } else {
            this.placeholder = str3;
        }
        this.items = list;
        if ((i & 32) == 0) {
            this.isRequired = false;
        } else {
            this.isRequired = z;
        }
        if ((i & 64) == 0) {
            this.isEnabled = true;
        } else {
            this.isEnabled = z2;
        }
        if ((i & 128) == 0) {
            this.isReadOnly = false;
        } else {
            this.isReadOnly = z3;
        }
        if ((i & 256) == 0) {
            this.isFocused = false;
        } else {
            this.isFocused = z4;
        }
        if ((i & 512) == 0) {
            this.isVisible = true;
        } else {
            this.isVisible = z5;
        }
        if ((i & 1024) == 0) {
            this.validationError = null;
        } else {
            this.validationError = formFieldValidationError;
        }
    }

    public DropDownFieldProperty(String id, String str, PickerItem<T> pickerItem, String str2, List<PickerItem<T>> items, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, FormFieldValidationError formFieldValidationError) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(items, "items");
        this.id = id;
        this.label = str;
        this.selectedItem = pickerItem;
        this.placeholder = str2;
        this.items = items;
        this.isRequired = z;
        this.isEnabled = z2;
        this.isReadOnly = z3;
        this.isFocused = z4;
        this.isVisible = z5;
        this.validationError = formFieldValidationError;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(DropDownFieldProperty self, CompositeEncoder output, SerialDescriptor serialDesc, KSerializer typeSerial0) {
        output.encodeStringElement(serialDesc, 0, self.id);
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.label != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.label);
        }
        output.encodeNullableSerializableElement(serialDesc, 2, PickerItem.INSTANCE.serializer(typeSerial0), self.selectedItem);
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.placeholder != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.placeholder);
        }
        output.encodeSerializableElement(serialDesc, 4, new ArrayListSerializer(PickerItem.INSTANCE.serializer(typeSerial0)), self.items);
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.isRequired) {
            output.encodeBooleanElement(serialDesc, 5, self.isRequired);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || !self.isEnabled) {
            output.encodeBooleanElement(serialDesc, 6, self.isEnabled);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.isReadOnly) {
            output.encodeBooleanElement(serialDesc, 7, self.isReadOnly);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.isFocused) {
            output.encodeBooleanElement(serialDesc, 8, self.isFocused);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || !self.isVisible) {
            output.encodeBooleanElement(serialDesc, 9, self.isVisible);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 10) && self.validationError == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 10, FormFieldValidationError$$serializer.INSTANCE, self.validationError);
    }

    public /* synthetic */ DropDownFieldProperty(String str, String str2, PickerItem pickerItem, String str3, List list, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, FormFieldValidationError formFieldValidationError, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, pickerItem, (i & 8) != 0 ? null : str3, list, (i & 32) != 0 ? false : z, (i & 64) != 0 ? true : z2, (i & 128) != 0 ? false : z3, (i & 256) != 0 ? false : z4, (i & 512) != 0 ? true : z5, (i & 1024) != 0 ? null : formFieldValidationError);
    }

    public final String getId() {
        return this.id;
    }

    public final String getLabel() {
        return this.label;
    }

    public final PickerItem<T> getSelectedItem() {
        return this.selectedItem;
    }

    public final String getPlaceholder() {
        return this.placeholder;
    }

    public final List<PickerItem<T>> getItems() {
        return this.items;
    }

    public final boolean isRequired() {
        return this.isRequired;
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

    public final boolean getHasWarning() {
        return this.validationError instanceof WarningFieldValidationError;
    }

    public final boolean getHasRequiredFieldError() {
        return this.validationError instanceof RequiredFieldValidationError;
    }
}
