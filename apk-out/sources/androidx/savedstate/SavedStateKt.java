package androidx.savedstate;

import android.os.Bundle;
import androidx.savedstate.serialization.SavedStateConfiguration;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.KSerializer;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"androidx/savedstate/SavedStateKt__SavedStateKt", "androidx/savedstate/SavedStateKt__SavedState_androidKt"}, k = 4, mv = {2, 1, 0}, xi = 48)
public final class SavedStateKt {
    /* JADX INFO: renamed from: getKotlinSerializable-FwvpL2Y, reason: not valid java name */
    public static final <T> T m10114getKotlinSerializableFwvpL2Y(Bundle bundle, KSerializer<T> kSerializer, String str, SavedStateConfiguration savedStateConfiguration) {
        return (T) SavedStateKt__SavedStateKt.m10122getKotlinSerializableFwvpL2Y(bundle, kSerializer, str, savedStateConfiguration);
    }

    /* JADX INFO: renamed from: getKotlinSerializable-MNCnQt8, reason: not valid java name */
    public static final /* synthetic */ <T> T m10116getKotlinSerializableMNCnQt8(Bundle bundle, String str, SavedStateConfiguration savedStateConfiguration) {
        return (T) SavedStateKt__SavedStateKt.m10124getKotlinSerializableMNCnQt8(bundle, str, savedStateConfiguration);
    }

    /* JADX INFO: renamed from: putKotlinSerializable-xOxc9nE, reason: not valid java name */
    public static final <T> void m10120putKotlinSerializablexOxc9nE(Bundle bundle, KSerializer<T> kSerializer, String str, T t, SavedStateConfiguration savedStateConfiguration) {
        SavedStateKt__SavedStateKt.m10128putKotlinSerializablexOxc9nE(bundle, kSerializer, str, t, savedStateConfiguration);
    }

    public static final <T> T read(Bundle bundle, Function1<? super SavedStateReader, ? extends T> function1) {
        return (T) SavedStateKt__SavedStateKt.read(bundle, function1);
    }

    public static final Bundle savedState(Bundle bundle, Function1<? super SavedStateWriter, Unit> function1) {
        return SavedStateKt__SavedState_androidKt.savedState(bundle, function1);
    }

    public static final Bundle savedState(Map<String, ? extends Object> map, Function1<? super SavedStateWriter, Unit> function1) {
        return SavedStateKt__SavedState_androidKt.savedState(map, function1);
    }

    public static final <T> T write(Bundle bundle, Function1<? super SavedStateWriter, ? extends T> function1) {
        return (T) SavedStateKt__SavedStateKt.write(bundle, function1);
    }
}
