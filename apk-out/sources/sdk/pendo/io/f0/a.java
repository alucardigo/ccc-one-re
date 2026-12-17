package sdk.pendo.io.f0;

import com.cccis.framework.core.common.strings.MaskFormatter;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import sdk.pendo.io.a0.j;

/* JADX INFO: loaded from: classes10.dex */
public class a {
    private static String a(Constructor<?> constructor) {
        StringBuilder sb = new StringBuilder(constructor.getDeclaringClass().getName());
        sb.append('#');
        sb.append(constructor.getDeclaringClass().getSimpleName());
        sb.append('(');
        Class<?>[] parameterTypes = constructor.getParameterTypes();
        for (int i = 0; i < parameterTypes.length; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(parameterTypes[i].getSimpleName());
        }
        sb.append(')');
        return sb.toString();
    }

    public static String b(Constructor<?> constructor) {
        try {
            constructor.setAccessible(true);
            return null;
        } catch (Exception e) {
            return "Failed making constructor '" + a(constructor) + "' accessible; either change its visibility or write a custom InstanceCreator or TypeAdapter for its declaring type: " + e.getMessage();
        }
    }

    public static void a(Field field) {
        try {
            field.setAccessible(true);
        } catch (Exception e) {
            throw new j("Failed making field '" + field.getDeclaringClass().getName() + MaskFormatter.MaskEntities.DigitMask + field.getName() + "' accessible; either change its visibility or write a custom TypeAdapter for its declaring type", e);
        }
    }
}
