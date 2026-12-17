package com.cccis.cccone.xrfmobile.core.ui.componentModel;

import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: PickerItem.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 ,*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0002+,B)\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00028\u0000\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nBA\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00018\u0000\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\t\u0010\u000fJ\t\u0010\u0017\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0004HÆ\u0003J\u000e\u0010\u0019\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\u0014J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J<\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00028\u00002\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0014\u0010\u001d\u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020\fHÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0004HÖ\u0081\u0004JE\u0010!\u001a\u00020\"\"\n\b\u0001\u0010\u0001*\u0004\u0018\u00010\u00022\f\u0010#\u001a\b\u0012\u0004\u0012\u0002H\u00010\u00002\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\f\u0010(\u001a\b\u0012\u0004\u0012\u0002H\u00010)H\u0001¢\u0006\u0002\b*R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0006\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0016¨\u0006-"}, d2 = {"Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/PickerItem;", "T", "", "id", "", Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION, "value", "isSelected", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Z)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Object;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getDisplay", "getValue", "()Ljava/lang/Object;", "Ljava/lang/Object;", "()Z", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Z)Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/PickerItem;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "typeSerial0", "Lkotlinx/serialization/KSerializer;", "write$Self$core", "$serializer", "Companion", "core"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class PickerItem<T> {
    private static final SerialDescriptor $cachedDescriptor;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String display;
    private final String id;
    private final boolean isSelected;
    private final T value;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PickerItem copy$default(PickerItem pickerItem, String str, String str2, Object obj, boolean z, int i, Object obj2) {
        if ((i & 1) != 0) {
            str = pickerItem.id;
        }
        if ((i & 2) != 0) {
            str2 = pickerItem.display;
        }
        if ((i & 4) != 0) {
            obj = pickerItem.value;
        }
        if ((i & 8) != 0) {
            z = pickerItem.isSelected;
        }
        return pickerItem.copy(str, str2, obj, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDisplay() {
        return this.display;
    }

    public final T component3() {
        return this.value;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    public final PickerItem<T> copy(String id, String display, T value, boolean isSelected) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(display, "display");
        return new PickerItem<>(id, display, value, isSelected);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PickerItem)) {
            return false;
        }
        PickerItem pickerItem = (PickerItem) other;
        return Intrinsics.areEqual(this.id, pickerItem.id) && Intrinsics.areEqual(this.display, pickerItem.display) && Intrinsics.areEqual(this.value, pickerItem.value) && this.isSelected == pickerItem.isSelected;
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.display.hashCode()) * 31;
        T t = this.value;
        return ((iHashCode + (t == null ? 0 : t.hashCode())) * 31) + Boolean.hashCode(this.isSelected);
    }

    public String toString() {
        return "PickerItem(id=" + this.id + ", display=" + this.display + ", value=" + this.value + ", isSelected=" + this.isSelected + ")";
    }

    /* JADX INFO: compiled from: PickerItem.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00070\u00060\u0005\"\u0004\b\u0001\u0010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00070\u0005¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/PickerItem$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/PickerItem;", "T", "typeSerial0", "core"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final <T> KSerializer<PickerItem<T>> serializer(KSerializer<T> typeSerial0) {
            Intrinsics.checkNotNullParameter(typeSerial0, "typeSerial0");
            return new PickerItem$$serializer(typeSerial0);
        }
    }

    static {
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.cccis.cccone.xrfmobile.core.ui.componentModel.PickerItem", null, 4);
        pluginGeneratedSerialDescriptor.addElement("id", false);
        pluginGeneratedSerialDescriptor.addElement(Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION, false);
        pluginGeneratedSerialDescriptor.addElement("value", false);
        pluginGeneratedSerialDescriptor.addElement("isSelected", true);
        $cachedDescriptor = pluginGeneratedSerialDescriptor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PickerItem(int i, String str, String str2, Object obj, boolean z, SerializationConstructorMarker serializationConstructorMarker) {
        if (7 != (i & 7)) {
            PluginExceptionsKt.throwMissingFieldException(i, 7, $cachedDescriptor);
        }
        this.id = str;
        this.display = str2;
        this.value = obj;
        if ((i & 8) == 0) {
            this.isSelected = false;
        } else {
            this.isSelected = z;
        }
    }

    public PickerItem(String id, String display, T t, boolean z) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(display, "display");
        this.id = id;
        this.display = display;
        this.value = t;
        this.isSelected = z;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(PickerItem self, CompositeEncoder output, SerialDescriptor serialDesc, KSerializer typeSerial0) {
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeStringElement(serialDesc, 1, self.display);
        output.encodeSerializableElement(serialDesc, 2, typeSerial0, self.value);
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.isSelected) {
            output.encodeBooleanElement(serialDesc, 3, self.isSelected);
        }
    }

    public /* synthetic */ PickerItem(String str, String str2, Object obj, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, obj, (i & 8) != 0 ? false : z);
    }

    public final String getId() {
        return this.id;
    }

    public final String getDisplay() {
        return this.display;
    }

    public final T getValue() {
        return this.value;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }
}
