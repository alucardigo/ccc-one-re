package com.cccis.cccone.xrfmobile.services.core;

import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MagicApiIntrinsics;
import kotlin.reflect.KType;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.modules.SerializersModule;

/* JADX INFO: compiled from: IHttpInterceptorClient.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u0004\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u00062\u0006\u0010\u0007\u001a\u0002H\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00060\t¢\u0006\u0002\u0010\nJ\u001e\u0010\u000b\u001a\u0002H\u0006\"\u0006\b\u0000\u0010\u0006\u0018\u00012\u0006\u0010\f\u001a\u00020\u0005H\u0086\b¢\u0006\u0002\u0010\rJ'\u0010\u000b\u001a\u0002H\u0006\"\u0004\b\u0000\u0010\u00062\u0006\u0010\f\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00060\t¢\u0006\u0002\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/core/KotlinXJsonSerializer;", "", "<init>", "()V", "serialize", "", "T", "instance", "serializer", "Lkotlinx/serialization/KSerializer;", "(Ljava/lang/Object;Lkotlinx/serialization/KSerializer;)Ljava/lang/String;", "deserialize", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "(Ljava/lang/String;)Ljava/lang/Object;", "(Ljava/lang/String;Lkotlinx/serialization/KSerializer;)Ljava/lang/Object;", "services"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class KotlinXJsonSerializer {
    public final <T> String serialize(T instance, KSerializer<T> serializer) {
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        return Json.INSTANCE.encodeToString(serializer, instance);
    }

    public final /* synthetic */ <T> T deserialize(String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Json.Companion companion = Json.INSTANCE;
        SerializersModule serializersModule = companion.getSerializersModule();
        Intrinsics.reifiedOperationMarker(6, "T");
        MagicApiIntrinsics.voidMagicApiCall("kotlinx.serialization.serializer.withModule");
        return (T) companion.decodeFromString(SerializersKt.serializer(serializersModule, (KType) null), data);
    }

    public final <T> T deserialize(String data, KSerializer<T> serializer) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        return (T) Json.INSTANCE.decodeFromString(serializer, data);
    }
}
