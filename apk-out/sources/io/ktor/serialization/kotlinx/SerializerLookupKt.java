package io.ktor.serialization.kotlinx;

import io.ktor.util.reflect.TypeInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import kotlinx.serialization.ExperimentalSerializationApi;
import kotlinx.serialization.InternalSerializationApi;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.modules.SerializersModule;

/* JADX INFO: compiled from: SerializerLookup.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u001e\n\u0002\b\u0003\u001a\u001f\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a-\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\t\u0010\n\u001a/\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u0003\"\b\b\u0000\u0010\f*\u00020\u000b*\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a'\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\b\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a#\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u0003*\u0006\u0012\u0002\b\u00030\u00122\u0006\u0010\b\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lkotlinx/serialization/modules/SerializersModule;", "Lio/ktor/util/reflect/TypeInfo;", "typeInfo", "Lkotlinx/serialization/KSerializer;", "serializerForTypeInfo", "(Lkotlinx/serialization/modules/SerializersModule;Lio/ktor/util/reflect/TypeInfo;)Lkotlinx/serialization/KSerializer;", "Lkotlin/reflect/KType;", "type", "module", "checkTypeParameters", "(Lkotlin/reflect/KType;Lio/ktor/util/reflect/TypeInfo;Lkotlinx/serialization/modules/SerializersModule;)Lkotlinx/serialization/KSerializer;", "", "T", "maybeNullable", "(Lkotlinx/serialization/KSerializer;Lio/ktor/util/reflect/TypeInfo;)Lkotlinx/serialization/KSerializer;", "value", "guessSerializer", "(Ljava/lang/Object;Lkotlinx/serialization/modules/SerializersModule;)Lkotlinx/serialization/KSerializer;", "", "elementSerializer", "(Ljava/util/Collection;Lkotlinx/serialization/modules/SerializersModule;)Lkotlinx/serialization/KSerializer;", "ktor-serialization-kotlinx"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class SerializerLookupKt {
    @ExperimentalSerializationApi
    @InternalSerializationApi
    public static final KSerializer<?> serializerForTypeInfo(SerializersModule serializersModule, TypeInfo typeInfo) {
        KSerializer<?> kSerializerSerializerOrNull;
        Intrinsics.checkNotNullParameter(serializersModule, "<this>");
        Intrinsics.checkNotNullParameter(typeInfo, "typeInfo");
        KType kotlinType = typeInfo.getKotlinType();
        if (kotlinType != null) {
            if (kotlinType.getArguments().isEmpty()) {
                kSerializerSerializerOrNull = null;
            } else {
                kSerializerSerializerOrNull = SerializersKt.serializerOrNull(serializersModule, kotlinType);
                if (kSerializerSerializerOrNull == null) {
                    kSerializerSerializerOrNull = checkTypeParameters(kotlinType, typeInfo, serializersModule);
                }
            }
            if (kSerializerSerializerOrNull != null) {
                return kSerializerSerializerOrNull;
            }
        }
        KSerializer contextual$default = SerializersModule.getContextual$default(serializersModule, typeInfo.getType(), null, 2, null);
        return contextual$default != null ? maybeNullable(contextual$default, typeInfo) : maybeNullable(SerializersKt.serializer(typeInfo.getType()), typeInfo);
    }

    private static final KSerializer<?> checkTypeParameters(KType kType, TypeInfo typeInfo, SerializersModule serializersModule) {
        Pair pair;
        List<KTypeProjection> arguments = kType.getArguments();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = arguments.iterator();
        while (true) {
            KType kType2 = null;
            if (!it.hasNext()) {
                break;
            }
            try {
                KType type = ((KTypeProjection) it.next()).getType();
                if (type != null && SerializersKt.serializerOrNull(serializersModule, type) == null) {
                    kType2 = type;
                }
                if (kType2 != null) {
                    arrayList.add(kType2);
                }
            } catch (Exception unused) {
                return null;
            }
        }
        ArrayList arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            return null;
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(arrayList2, null, null, null, 0, null, new Function1() { // from class: io.ktor.serialization.kotlinx.SerializerLookupKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SerializerLookupKt.checkTypeParameters$lambda$1((KType) obj);
            }
        }, 31, null);
        if (arrayList2.size() == 1) {
            pair = TuplesKt.to("", "is");
        } else {
            pair = TuplesKt.to("s", "are");
        }
        String str = (String) pair.component1();
        String str2 = (String) pair.component2();
        throw new SerializationException("Serializer for type argument" + str + ' ' + strJoinToString$default + ' ' + str2 + " not found for '" + typeInfo.getType().getSimpleName() + "'. Ensure that the listed type" + str + ' ' + str2 + " marked as '@Serializable'.");
    }

    static final CharSequence checkTypeParameters$lambda$1(KType it) {
        Intrinsics.checkNotNullParameter(it, "it");
        KClassifier classifier = it.getClassifier();
        if (classifier instanceof KClass) {
            return "'" + ((KClass) classifier).getSimpleName() + '\'';
        }
        return "'" + it + '\'';
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final <T> KSerializer<?> maybeNullable(KSerializer<T> kSerializer, TypeInfo typeInfo) {
        KType kotlinType = typeInfo.getKotlinType();
        return (kotlinType == null || !kotlinType.isMarkedNullable()) ? kSerializer : BuiltinSerializersKt.getNullable(kSerializer);
    }

    public static final KSerializer<Object> guessSerializer(Object obj, SerializersModule module) {
        KSerializer<Object> kSerializerSerializer;
        Intrinsics.checkNotNullParameter(module, "module");
        if (obj == null) {
            kSerializerSerializer = BuiltinSerializersKt.getNullable(BuiltinSerializersKt.serializer(StringCompanionObject.INSTANCE));
        } else if (obj instanceof List) {
            kSerializerSerializer = BuiltinSerializersKt.ListSerializer(elementSerializer((Collection) obj, module));
        } else if (obj instanceof Object[]) {
            Object objFirstOrNull = ArraysKt.firstOrNull((Object[]) obj);
            if (objFirstOrNull == null || (kSerializerSerializer = guessSerializer(objFirstOrNull, module)) == null) {
                kSerializerSerializer = BuiltinSerializersKt.ListSerializer(BuiltinSerializersKt.serializer(StringCompanionObject.INSTANCE));
            }
        } else if (obj instanceof Set) {
            kSerializerSerializer = BuiltinSerializersKt.SetSerializer(elementSerializer((Collection) obj, module));
        } else if (obj instanceof Map) {
            Map map = (Map) obj;
            kSerializerSerializer = BuiltinSerializersKt.MapSerializer(elementSerializer(map.keySet(), module), elementSerializer(map.values(), module));
        } else {
            KSerializer<Object> contextual$default = SerializersModule.getContextual$default(module, Reflection.getOrCreateKotlinClass(obj.getClass()), null, 2, null);
            kSerializerSerializer = contextual$default == null ? SerializersKt.serializer(Reflection.getOrCreateKotlinClass(obj.getClass())) : contextual$default;
        }
        Intrinsics.checkNotNull(kSerializerSerializer, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
        return kSerializerSerializer;
    }

    private static final KSerializer<?> elementSerializer(Collection<?> collection, SerializersModule serializersModule) {
        Collection<?> collection2 = collection;
        List listFilterNotNull = CollectionsKt.filterNotNull(collection2);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listFilterNotNull, 10));
        Iterator it = listFilterNotNull.iterator();
        while (it.hasNext()) {
            arrayList.add(guessSerializer(it.next(), serializersModule));
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (hashSet.add(((KSerializer) obj).getDescriptor().getSerialName())) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = arrayList2;
        if (arrayList3.size() > 1) {
            StringBuilder sb = new StringBuilder("Serializing collections of different element types is not yet supported. Selected serializers: ");
            ArrayList arrayList4 = arrayList3;
            ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
            Iterator it2 = arrayList4.iterator();
            while (it2.hasNext()) {
                arrayList5.add(((KSerializer) it2.next()).getDescriptor().getSerialName());
            }
            sb.append(arrayList5);
            throw new IllegalStateException(sb.toString().toString());
        }
        KSerializer<String> kSerializerSerializer = (KSerializer) CollectionsKt.singleOrNull((List) arrayList3);
        if (kSerializerSerializer == null) {
            kSerializerSerializer = BuiltinSerializersKt.serializer(StringCompanionObject.INSTANCE);
        }
        if (kSerializerSerializer.getDescriptor().isNullable()) {
            return kSerializerSerializer;
        }
        Intrinsics.checkNotNull(kSerializerSerializer, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return kSerializerSerializer;
        }
        Iterator<T> it3 = collection2.iterator();
        while (it3.hasNext()) {
            if (it3.next() == null) {
                return BuiltinSerializersKt.getNullable(kSerializerSerializer);
            }
        }
        return kSerializerSerializer;
    }
}
