package com.cccis.cccone.xrfmobile.core.ui.componentModel;

import com.google.firebase.perf.util.Constants;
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

/* JADX INFO: compiled from: ToggleSwitchFormFieldProperty.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0002()B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bBO\b\u0010\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\n\u0010\u0010J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003JE\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u001c\u001a\u00020\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\rHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0001¢\u0006\u0002\b'R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0014¨\u0006*"}, d2 = {"Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/ToggleSwitchFormFieldProperty;", "", "id", "", "label", "isOn", "", Constants.ENABLE_DISABLE, "isReadOnly", "isVisible", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZZZ)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;ZZZZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getLabel", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", "core"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class ToggleSwitchFormFieldProperty {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String id;
    private final boolean isEnabled;
    private final boolean isOn;
    private final boolean isReadOnly;
    private final boolean isVisible;
    private final String label;

    public static /* synthetic */ ToggleSwitchFormFieldProperty copy$default(ToggleSwitchFormFieldProperty toggleSwitchFormFieldProperty, String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = toggleSwitchFormFieldProperty.id;
        }
        if ((i & 2) != 0) {
            str2 = toggleSwitchFormFieldProperty.label;
        }
        if ((i & 4) != 0) {
            z = toggleSwitchFormFieldProperty.isOn;
        }
        if ((i & 8) != 0) {
            z2 = toggleSwitchFormFieldProperty.isEnabled;
        }
        if ((i & 16) != 0) {
            z3 = toggleSwitchFormFieldProperty.isReadOnly;
        }
        if ((i & 32) != 0) {
            z4 = toggleSwitchFormFieldProperty.isVisible;
        }
        boolean z5 = z3;
        boolean z6 = z4;
        return toggleSwitchFormFieldProperty.copy(str, str2, z, z2, z5, z6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsOn() {
        return this.isOn;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsReadOnly() {
        return this.isReadOnly;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsVisible() {
        return this.isVisible;
    }

    public final ToggleSwitchFormFieldProperty copy(String id, String label, boolean isOn, boolean isEnabled, boolean isReadOnly, boolean isVisible) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(label, "label");
        return new ToggleSwitchFormFieldProperty(id, label, isOn, isEnabled, isReadOnly, isVisible);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ToggleSwitchFormFieldProperty)) {
            return false;
        }
        ToggleSwitchFormFieldProperty toggleSwitchFormFieldProperty = (ToggleSwitchFormFieldProperty) other;
        return Intrinsics.areEqual(this.id, toggleSwitchFormFieldProperty.id) && Intrinsics.areEqual(this.label, toggleSwitchFormFieldProperty.label) && this.isOn == toggleSwitchFormFieldProperty.isOn && this.isEnabled == toggleSwitchFormFieldProperty.isEnabled && this.isReadOnly == toggleSwitchFormFieldProperty.isReadOnly && this.isVisible == toggleSwitchFormFieldProperty.isVisible;
    }

    public int hashCode() {
        return (((((((((this.id.hashCode() * 31) + this.label.hashCode()) * 31) + Boolean.hashCode(this.isOn)) * 31) + Boolean.hashCode(this.isEnabled)) * 31) + Boolean.hashCode(this.isReadOnly)) * 31) + Boolean.hashCode(this.isVisible);
    }

    public String toString() {
        return "ToggleSwitchFormFieldProperty(id=" + this.id + ", label=" + this.label + ", isOn=" + this.isOn + ", isEnabled=" + this.isEnabled + ", isReadOnly=" + this.isReadOnly + ", isVisible=" + this.isVisible + ")";
    }

    /* JADX INFO: compiled from: ToggleSwitchFormFieldProperty.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/ToggleSwitchFormFieldProperty$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/ToggleSwitchFormFieldProperty;", "core"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<ToggleSwitchFormFieldProperty> serializer() {
            return ToggleSwitchFormFieldProperty$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ToggleSwitchFormFieldProperty(int i, String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, SerializationConstructorMarker serializationConstructorMarker) {
        if (3 != (i & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i, 3, ToggleSwitchFormFieldProperty$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        this.label = str2;
        if ((i & 4) == 0) {
            this.isOn = false;
        } else {
            this.isOn = z;
        }
        if ((i & 8) == 0) {
            this.isEnabled = true;
        } else {
            this.isEnabled = z2;
        }
        if ((i & 16) == 0) {
            this.isReadOnly = false;
        } else {
            this.isReadOnly = z3;
        }
        if ((i & 32) == 0) {
            this.isVisible = true;
        } else {
            this.isVisible = z4;
        }
    }

    public ToggleSwitchFormFieldProperty(String id, String label, boolean z, boolean z2, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(label, "label");
        this.id = id;
        this.label = label;
        this.isOn = z;
        this.isEnabled = z2;
        this.isReadOnly = z3;
        this.isVisible = z4;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(ToggleSwitchFormFieldProperty self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeStringElement(serialDesc, 1, self.label);
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.isOn) {
            output.encodeBooleanElement(serialDesc, 2, self.isOn);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || !self.isEnabled) {
            output.encodeBooleanElement(serialDesc, 3, self.isEnabled);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.isReadOnly) {
            output.encodeBooleanElement(serialDesc, 4, self.isReadOnly);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 5) && self.isVisible) {
            return;
        }
        output.encodeBooleanElement(serialDesc, 5, self.isVisible);
    }

    public /* synthetic */ ToggleSwitchFormFieldProperty(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? false : z, (i & 8) != 0 ? true : z2, (i & 16) != 0 ? false : z3, (i & 32) != 0 ? true : z4);
    }

    public final String getId() {
        return this.id;
    }

    public final String getLabel() {
        return this.label;
    }

    public final boolean isOn() {
        return this.isOn;
    }

    public final boolean isEnabled() {
        return this.isEnabled;
    }

    public final boolean isReadOnly() {
        return this.isReadOnly;
    }

    public final boolean isVisible() {
        return this.isVisible;
    }
}
