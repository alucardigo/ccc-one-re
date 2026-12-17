package com.cccis.framework.core.common.serialization;

import com.cccis.framework.core.common.objectmodel.Identifiable;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class EnumTypeAdapterFactory implements TypeAdapterFactory {
    @Override // com.google.gson.TypeAdapterFactory
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
        Class<? super T> rawType = typeToken.getRawType();
        if (!Enum.class.isAssignableFrom(rawType) || rawType == Enum.class) {
            return null;
        }
        if (!rawType.isEnum()) {
            rawType = rawType.getSuperclass();
        }
        return new EnumTypeAdapter(rawType);
    }

    public static class EnumTypeAdapter<T extends Enum<T>> extends TypeAdapter<T> {
        private final Map<Integer, T> codeToConstant = new HashMap();
        private final Map<T, Integer> constantToCode = new HashMap();
        private final Map<String, T> codeToConstantSerializedName = new HashMap();
        private final Map<T, String> constantToCodeSerializedName = new HashMap();

        public EnumTypeAdapter(Class<T> cls) {
            for (T t : cls.getEnumConstants()) {
                Identifiable identifiable = (Identifiable) t;
                try {
                    SerializedName serializedName = (SerializedName) cls.getField(t.name()).getAnnotation(SerializedName.class);
                    if (serializedName == null) {
                        Integer num = (Integer) identifiable.getValue();
                        this.codeToConstant.put(num, t);
                        this.constantToCode.put(t, num);
                    } else {
                        String strValue = serializedName.value();
                        this.codeToConstantSerializedName.put(strValue, t);
                        this.constantToCodeSerializedName.put(t, strValue);
                    }
                } catch (NoSuchFieldException unused) {
                }
            }
        }

        @Override // com.google.gson.TypeAdapter
        public T read(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() != JsonToken.NULL) {
                return jsonReader.peek() == JsonToken.NUMBER ? this.codeToConstant.get(Integer.valueOf(jsonReader.nextInt())) : this.codeToConstantSerializedName.get(jsonReader.nextString());
            }
            jsonReader.nextNull();
            return null;
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter, T t) throws IOException {
            if (this.constantToCode.get(t) != null) {
                jsonWriter.value(t != null ? this.constantToCode.get(t) : null);
            } else {
                jsonWriter.value(t != null ? this.constantToCodeSerializedName.get(t) : null);
            }
        }
    }
}
