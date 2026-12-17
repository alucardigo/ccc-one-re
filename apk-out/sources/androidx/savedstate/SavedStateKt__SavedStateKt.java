package androidx.savedstate;

import android.os.Bundle;
import androidx.savedstate.serialization.SavedStateConfiguration;
import androidx.savedstate.serialization.SavedStateDecoderKt;
import androidx.savedstate.serialization.SavedStateEncoderKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MagicApiIntrinsics;
import kotlin.reflect.KType;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializersKt;

/* JADX INFO: compiled from: SavedState.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a8\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00060\u0002j\u0002`\u00032\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u0002H\u00010\u0005¢\u0006\u0002\b\u0007H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\b\u001a8\u0010\t\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00060\u0002j\u0002`\u00032\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u0002H\u00010\u0005¢\u0006\u0002\b\u0007H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\b\u001a?\u0010\u000b\u001a\u00020\f\"\u0004\b\u0000\u0010\u0001*\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u0002H\u00012\b\b\u0002\u0010\u0012\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015\u001a6\u0010\u000b\u001a\u00020\f\"\u0006\b\u0000\u0010\u0001\u0018\u0001*\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u0002H\u00012\b\b\u0002\u0010\u0012\u001a\u00020\u0013H\u0086\b¢\u0006\u0004\b\u0016\u0010\u0017\u001a7\u0010\u0018\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u00062\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u0002H\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u0013¢\u0006\u0004\b\u001a\u0010\u001b\u001a.\u0010\u0018\u001a\u0002H\u0001\"\u0006\b\u0000\u0010\u0001\u0018\u0001*\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u0013H\u0086\b¢\u0006\u0004\b\u001c\u0010\u001d\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u001e"}, d2 = {"read", "T", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "block", "Lkotlin/Function1;", "Landroidx/savedstate/SavedStateReader;", "Lkotlin/ExtensionFunctionType;", "(Landroid/os/Bundle;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "write", "Landroidx/savedstate/SavedStateWriter;", "putKotlinSerializable", "", "serializer", "Lkotlinx/serialization/KSerializer;", "key", "", "value", "configuration", "Landroidx/savedstate/serialization/SavedStateConfiguration;", "putKotlinSerializable-xOxc9nE", "(Landroid/os/Bundle;Lkotlinx/serialization/KSerializer;Ljava/lang/String;Ljava/lang/Object;Landroidx/savedstate/serialization/SavedStateConfiguration;)V", "putKotlinSerializable-KI3wEYg", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Object;Landroidx/savedstate/serialization/SavedStateConfiguration;)V", "getKotlinSerializable", "deserializer", "getKotlinSerializable-FwvpL2Y", "(Landroid/os/Bundle;Lkotlinx/serialization/KSerializer;Ljava/lang/String;Landroidx/savedstate/serialization/SavedStateConfiguration;)Ljava/lang/Object;", "getKotlinSerializable-MNCnQt8", "(Landroid/os/Bundle;Ljava/lang/String;Landroidx/savedstate/serialization/SavedStateConfiguration;)Ljava/lang/Object;", "savedstate"}, k = 5, mv = {2, 1, 0}, xi = 48, xs = "androidx/savedstate/SavedStateKt")
final /* synthetic */ class SavedStateKt__SavedStateKt {
    public static final <T> T read(Bundle bundle, Function1<? super SavedStateReader, ? extends T> block) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        return block.invoke(SavedStateReader.m10132boximpl(SavedStateReader.m10133constructorimpl(bundle)));
    }

    public static final <T> T write(Bundle bundle, Function1<? super SavedStateWriter, ? extends T> block) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        return block.invoke(SavedStateWriter.m10217boximpl(SavedStateWriter.m10219constructorimpl(bundle)));
    }

    /* JADX INFO: renamed from: putKotlinSerializable-xOxc9nE$default, reason: not valid java name */
    public static /* synthetic */ void m10129putKotlinSerializablexOxc9nE$default(Bundle bundle, KSerializer kSerializer, String str, Object obj, SavedStateConfiguration savedStateConfiguration, int i, Object obj2) {
        if ((i & 8) != 0) {
            savedStateConfiguration = SavedStateConfiguration.DEFAULT;
        }
        SavedStateKt.m10120putKotlinSerializablexOxc9nE(bundle, kSerializer, str, obj, savedStateConfiguration);
    }

    /* JADX INFO: renamed from: putKotlinSerializable-xOxc9nE, reason: not valid java name */
    public static final <T> void m10128putKotlinSerializablexOxc9nE(Bundle putKotlinSerializable, KSerializer<T> serializer, String key, T t, SavedStateConfiguration configuration) {
        Intrinsics.checkNotNullParameter(putKotlinSerializable, "$this$putKotlinSerializable");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        SavedStateWriter.m10246putSavedStateimpl(putKotlinSerializable, key, SavedStateEncoderKt.encodeToSavedStateNullable(serializer, t, configuration));
    }

    /* JADX INFO: renamed from: putKotlinSerializable-KI3wEYg$default, reason: not valid java name */
    public static /* synthetic */ void m10127putKotlinSerializableKI3wEYg$default(Bundle putKotlinSerializable, String key, Object obj, SavedStateConfiguration configuration, int i, Object obj2) {
        if ((i & 4) != 0) {
            configuration = SavedStateConfiguration.DEFAULT;
        }
        Intrinsics.checkNotNullParameter(putKotlinSerializable, "$this$putKotlinSerializable");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.reifiedOperationMarker(6, "T");
        MagicApiIntrinsics.voidMagicApiCall("kotlinx.serialization.serializer.simple");
        SavedStateKt.m10120putKotlinSerializablexOxc9nE(putKotlinSerializable, SerializersKt.serializer((KType) null), key, obj, configuration);
    }

    /* JADX INFO: renamed from: putKotlinSerializable-KI3wEYg, reason: not valid java name */
    public static final /* synthetic */ <T> void m10126putKotlinSerializableKI3wEYg(Bundle putKotlinSerializable, String key, T t, SavedStateConfiguration configuration) {
        Intrinsics.checkNotNullParameter(putKotlinSerializable, "$this$putKotlinSerializable");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.reifiedOperationMarker(6, "T");
        MagicApiIntrinsics.voidMagicApiCall("kotlinx.serialization.serializer.simple");
        SavedStateKt.m10120putKotlinSerializablexOxc9nE(putKotlinSerializable, SerializersKt.serializer((KType) null), key, t, configuration);
    }

    /* JADX INFO: renamed from: getKotlinSerializable-FwvpL2Y$default, reason: not valid java name */
    public static /* synthetic */ Object m10123getKotlinSerializableFwvpL2Y$default(Bundle bundle, KSerializer kSerializer, String str, SavedStateConfiguration savedStateConfiguration, int i, Object obj) {
        if ((i & 4) != 0) {
            savedStateConfiguration = SavedStateConfiguration.DEFAULT;
        }
        return SavedStateKt.m10114getKotlinSerializableFwvpL2Y(bundle, kSerializer, str, savedStateConfiguration);
    }

    /* JADX INFO: renamed from: getKotlinSerializable-FwvpL2Y, reason: not valid java name */
    public static final <T> T m10122getKotlinSerializableFwvpL2Y(Bundle getKotlinSerializable, KSerializer<T> deserializer, String key, SavedStateConfiguration configuration) {
        Intrinsics.checkNotNullParameter(getKotlinSerializable, "$this$getKotlinSerializable");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        return (T) SavedStateDecoderKt.decodeFromSavedStateNullable(deserializer, SavedStateReader.m10190getSavedStateimpl(getKotlinSerializable, key), configuration);
    }

    /* JADX INFO: renamed from: getKotlinSerializable-MNCnQt8$default, reason: not valid java name */
    public static /* synthetic */ Object m10125getKotlinSerializableMNCnQt8$default(Bundle getKotlinSerializable, String key, SavedStateConfiguration configuration, int i, Object obj) {
        if ((i & 2) != 0) {
            configuration = SavedStateConfiguration.DEFAULT;
        }
        Intrinsics.checkNotNullParameter(getKotlinSerializable, "$this$getKotlinSerializable");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.reifiedOperationMarker(6, "T");
        MagicApiIntrinsics.voidMagicApiCall("kotlinx.serialization.serializer.simple");
        return SavedStateKt.m10114getKotlinSerializableFwvpL2Y(getKotlinSerializable, SerializersKt.serializer((KType) null), key, configuration);
    }

    /* JADX INFO: renamed from: getKotlinSerializable-MNCnQt8, reason: not valid java name */
    public static final /* synthetic */ <T> T m10124getKotlinSerializableMNCnQt8(Bundle getKotlinSerializable, String key, SavedStateConfiguration configuration) {
        Intrinsics.checkNotNullParameter(getKotlinSerializable, "$this$getKotlinSerializable");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.reifiedOperationMarker(6, "T");
        MagicApiIntrinsics.voidMagicApiCall("kotlinx.serialization.serializer.simple");
        return (T) SavedStateKt.m10114getKotlinSerializableFwvpL2Y(getKotlinSerializable, SerializersKt.serializer((KType) null), key, configuration);
    }
}
