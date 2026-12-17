package androidx.savedstate.serialization.serializers;

import android.os.Bundle;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.ReferenceArraySerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: SavedStateSerializer.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0083\b\u0018\u0000 &2\u00020\u0001:\u0002%&B7\u0012.\u0010\u0002\u001a*\u0012&\u0012$0\u0004j\u0011`\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\t0\u0007¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\t0\u00070\u0003¢\u0006\u0004\b\t\u0010\nB+\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\t\u0010\u000fJ6\u0010\u0013\u001a*\u0012&\u0012$0\u0004j\u0011`\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\t0\u0007¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\t0\u00070\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J@\u0010\u0014\u001a\u00020\u000020\b\u0002\u0010\u0002\u001a*\u0012&\u0012$0\u0004j\u0011`\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\t0\u0007¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\t0\u00070\u0003HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\fHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J%\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00002\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0001¢\u0006\u0002\b$R;\u0010\u0002\u001a*\u0012&\u0012$0\u0004j\u0011`\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\t0\u0007¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\t0\u00070\u0003¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011¨\u0006'"}, d2 = {"Landroidx/savedstate/serialization/serializers/SavedStateArrayValue;", "Landroidx/savedstate/serialization/serializers/SerializableValue;", "value", "", "Landroid/os/Bundle;", "Lkotlinx/serialization/Serializable;", "with", "Landroidx/savedstate/serialization/serializers/SavedStateSerializer;", "Landroidx/savedstate/SavedState;", "<init>", "([Landroid/os/Bundle;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(I[Landroid/os/Bundle;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getValue", "()[Landroid/os/Bundle;", "[Landroid/os/Bundle;", "component1", "copy", "([Landroid/os/Bundle;)Landroidx/savedstate/serialization/serializers/SavedStateArrayValue;", "equals", "", "other", "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$savedstate", "$serializer", "Companion", "savedstate"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
final /* data */ class SavedStateArrayValue implements SerializableValue {
    private final Bundle[] value;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: androidx.savedstate.serialization.serializers.SavedStateArrayValue$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SavedStateArrayValue._childSerializers$_anonymous_();
        }
    })};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ReferenceArraySerializer(Reflection.getOrCreateKotlinClass(Bundle.class), SavedStateSerializer.INSTANCE);
    }

    public static /* synthetic */ SavedStateArrayValue copy$default(SavedStateArrayValue savedStateArrayValue, Bundle[] bundleArr, int i, Object obj) {
        if ((i & 1) != 0) {
            bundleArr = savedStateArrayValue.value;
        }
        return savedStateArrayValue.copy(bundleArr);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Bundle[] getValue() {
        return this.value;
    }

    public final SavedStateArrayValue copy(Bundle[] value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return new SavedStateArrayValue(value);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SavedStateArrayValue) && Intrinsics.areEqual(this.value, ((SavedStateArrayValue) other).value);
    }

    public int hashCode() {
        return Arrays.hashCode(this.value);
    }

    public String toString() {
        return "SavedStateArrayValue(value=" + Arrays.toString(this.value) + ')';
    }

    /* JADX INFO: compiled from: SavedStateSerializer.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Landroidx/savedstate/serialization/serializers/SavedStateArrayValue$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Landroidx/savedstate/serialization/serializers/SavedStateArrayValue;", "savedstate"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<SavedStateArrayValue> serializer() {
            return SavedStateArrayValue$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ SavedStateArrayValue(int i, Bundle[] bundleArr, SerializationConstructorMarker serializationConstructorMarker) {
        if (1 != (i & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1, SavedStateArrayValue$$serializer.INSTANCE.getDescriptor());
        }
        this.value = bundleArr;
    }

    public SavedStateArrayValue(Bundle[] value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.value = value;
    }

    public final Bundle[] getValue() {
        return this.value;
    }
}
