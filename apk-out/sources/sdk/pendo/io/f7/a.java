package sdk.pendo.io.f7;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutInfo;
import androidx.compose.ui.layout.ModifierInfo;
import androidx.compose.ui.platform.InspectableValue;
import androidx.compose.ui.platform.ValueElement;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.lang.reflect.Field;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ULong;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import sdk.pendo.io.events.ComposeIdentificationData;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b%\u0010&J\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u0004\u0010\u0005J1\u0010\t\u001a\u0004\u0018\u00010\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0006\u001a\u00020\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001e\u0010\t\u001a\u0004\u0018\u00010\u000f2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002J\u0010\u0010\t\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0011\u001a\u00020\u0010J\u0019\u0010\t\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\t\u0010\u0015J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0011\u001a\u00020\u0010J\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0004\u0010\u0017J\u0017\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0019\u0010\u001bJ\u0017\u0010\u001c\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u001c\u0010\u001eJ\u000e\u0010 \u001a\u00020\u001f2\u0006\u0010\u0014\u001a\u00020\u0013J\u000e\u0010!\u001a\u00020\u001f2\u0006\u0010\u0014\u001a\u00020\u0013J\u0017\u0010\u001c\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u001c\u0010#J\u0017\u0010\u0019\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0019\u0010#J\u001b\u0010\t\u001a\u0004\u0018\u00010\u00032\b\u0010$\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\t\u0010\u0005¨\u0006'"}, d2 = {"Lsdk/pendo/io/f7/a;", "", "value", "", "b", "(Ljava/lang/Object;)Ljava/lang/Integer;", ComposeIdentificationData.FIELD_DEPTH, "", "visited", "a", "(Ljava/lang/Object;ILjava/util/Set;)Ljava/lang/Integer;", "Ljava/lang/Class;", "clazz", "", "name", "Ljava/lang/reflect/Field;", "Landroidx/compose/ui/semantics/SemanticsNode;", "semanticsNode", "Landroidx/compose/ui/layout/ContentScale;", "Landroidx/compose/ui/layout/LayoutInfo;", "layoutInfo", "(Landroidx/compose/ui/layout/LayoutInfo;)Landroidx/compose/ui/layout/ContentScale;", "Landroidx/compose/ui/Alignment;", "(Landroidx/compose/ui/layout/LayoutInfo;)Landroidx/compose/ui/Alignment;", "", "c", "(Landroidx/compose/ui/semantics/SemanticsNode;)Ljava/lang/Float;", "(Landroidx/compose/ui/layout/LayoutInfo;)Ljava/lang/Float;", "d", "(Landroidx/compose/ui/semantics/SemanticsNode;)Ljava/lang/Integer;", "(Landroidx/compose/ui/layout/LayoutInfo;)Ljava/lang/Integer;", "", "f", "e", "modifier", "(Ljava/lang/Object;)Z", "colorFilter", "<init>", "()V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class a {
    public static final a a = new a();

    private a() {
    }

    public final ContentScale a(SemanticsNode semanticsNode) {
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        return a(semanticsNode.getLayoutInfo());
    }

    public final Alignment b(SemanticsNode semanticsNode) {
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        return b(semanticsNode.getLayoutInfo());
    }

    public final Float c(SemanticsNode semanticsNode) {
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        return c(semanticsNode.getLayoutInfo());
    }

    public final Integer d(SemanticsNode semanticsNode) {
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        return d(semanticsNode.getLayoutInfo());
    }

    public final boolean e(LayoutInfo layoutInfo) {
        Intrinsics.checkNotNullParameter(layoutInfo, "layoutInfo");
        if (layoutInfo.getWidth() > 0 && layoutInfo.getHeight() > 0) {
            try {
                List<ModifierInfo> modifierInfo = layoutInfo.getModifierInfo();
                if (!(modifierInfo instanceof Collection) || !modifierInfo.isEmpty()) {
                    Iterator<T> it = modifierInfo.iterator();
                    while (it.hasNext()) {
                        String name = ((ModifierInfo) it.next()).getModifier().getClass().getName();
                        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                        if (StringsKt.startsWith$default(name, "androidx.compose.ui.draw.Draw", false, 2, (Object) null)) {
                            return true;
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public final boolean f(LayoutInfo layoutInfo) {
        Intrinsics.checkNotNullParameter(layoutInfo, "layoutInfo");
        if (layoutInfo.getWidth() > 0 && layoutInfo.getHeight() > 0) {
            try {
                Iterator<ModifierInfo> it = layoutInfo.getModifierInfo().iterator();
                while (it.hasNext()) {
                    Modifier modifier = it.next().getModifier();
                    if (d(modifier) || c(modifier)) {
                        return true;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public final ContentScale a(LayoutInfo layoutInfo) {
        Intrinsics.checkNotNullParameter(layoutInfo, "layoutInfo");
        try {
            Iterator<ModifierInfo> it = layoutInfo.getModifierInfo().iterator();
            while (it.hasNext()) {
                Object objA = f.a.a(it.next().getModifier(), "contentScale");
                if (objA instanceof ContentScale) {
                    return (ContentScale) objA;
                }
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public final Alignment b(LayoutInfo layoutInfo) {
        Intrinsics.checkNotNullParameter(layoutInfo, "layoutInfo");
        try {
            Iterator<ModifierInfo> it = layoutInfo.getModifierInfo().iterator();
            while (it.hasNext()) {
                Modifier modifier = it.next().getModifier();
                if (d(modifier)) {
                    Object objA = f.a.a(modifier, "alignment");
                    if (objA instanceof Alignment) {
                        return (Alignment) objA;
                    }
                }
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public final Float c(LayoutInfo layoutInfo) {
        Intrinsics.checkNotNullParameter(layoutInfo, "layoutInfo");
        try {
            Iterator<ModifierInfo> it = layoutInfo.getModifierInfo().iterator();
            while (it.hasNext()) {
                Modifier modifier = it.next().getModifier();
                if (d(modifier)) {
                    Object objA = f.a.a(modifier, "alpha");
                    if ((objA instanceof Float) && ((Number) objA).floatValue() < 1.0f) {
                        return (Float) objA;
                    }
                }
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public final Integer d(LayoutInfo layoutInfo) {
        Intrinsics.checkNotNullParameter(layoutInfo, "layoutInfo");
        try {
            Iterator<ModifierInfo> it = layoutInfo.getModifierInfo().iterator();
            while (it.hasNext()) {
                Modifier modifier = it.next().getModifier();
                if (d(modifier) || c(modifier)) {
                    Integer numA = a(f.a.a(modifier, "colorFilter"));
                    if (numA != null) {
                        return numA;
                    }
                }
            }
            Integer numB = b(b.a.b(layoutInfo));
            if (numB != null) {
                return numB;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    private final Integer b(Object value) {
        return a(value, 0, new HashSet());
    }

    public final Integer a(Object colorFilter) {
        return b(colorFilter);
    }

    public final boolean c(Object modifier) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        String name = modifier.getClass().getName();
        Intrinsics.checkNotNull(name);
        if (StringsKt.contains((CharSequence) name, (CharSequence) "Painter", true) || StringsKt.contains((CharSequence) name, (CharSequence) "Image", true) || StringsKt.contains((CharSequence) name, (CharSequence) "Icon", true)) {
            return true;
        }
        try {
            Field[] declaredFields = modifier.getClass().getDeclaredFields();
            Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
            for (Field field : declaredFields) {
                String name2 = field.getType().getName();
                Intrinsics.checkNotNull(name2);
                if (StringsKt.contains((CharSequence) name2, (CharSequence) "Painter", true) || StringsKt.contains((CharSequence) name2, (CharSequence) "ImageBitmap", true) || StringsKt.contains((CharSequence) name2, (CharSequence) "ImageVector", true)) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public final boolean d(Object modifier) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        if (modifier instanceof InspectableValue) {
            try {
                Iterator<ValueElement> it = ((InspectableValue) modifier).getInspectableElements().iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(it.next().getName(), "painter")) {
                        return true;
                    }
                }
            } catch (Exception unused) {
            }
        }
        try {
            Field[] declaredFields = modifier.getClass().getDeclaredFields();
            Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
            for (Field field : declaredFields) {
                if (Intrinsics.areEqual(field.getName(), "painter") || Painter.class.isAssignableFrom(field.getType())) {
                    return true;
                }
            }
        } catch (Exception unused2) {
        }
        return false;
    }

    private final Integer a(Object value, int depth, Set<Integer> visited) {
        if (value != null && depth <= 2) {
            if (value instanceof Integer) {
                return (Integer) value;
            }
            if (value instanceof Color) {
                if (!Intrinsics.areEqual(value, Color.m6577boximpl(Color.INSTANCE.m6623getUnspecified0d7_KjU()))) {
                    return Integer.valueOf(ColorKt.m6641toArgb8_81llA(((Color) value).m6597unboximpl()));
                }
            } else if (value instanceof Long) {
                try {
                    long jM6583constructorimpl = Color.m6583constructorimpl(ULong.m12234constructorimpl(((Number) value).longValue()));
                    if (!Color.m6588equalsimpl0(jM6583constructorimpl, Color.INSTANCE.m6623getUnspecified0d7_KjU())) {
                        return Integer.valueOf(ColorKt.m6641toArgb8_81llA(jM6583constructorimpl));
                    }
                } catch (Exception unused) {
                }
            }
            if (!visited.add(Integer.valueOf(System.identityHashCode(value)))) {
                return null;
            }
            String[] strArr = {"tintColor", TypedValues.Custom.S_COLOR, "value", "tint"};
            for (int i = 0; i < 4; i++) {
                try {
                    Field fieldA = a(value.getClass(), strArr[i]);
                    if (fieldA != null) {
                        fieldA.setAccessible(true);
                        Integer numA = a(fieldA.get(value), depth + 1, visited);
                        if (numA != null) {
                            return numA;
                        }
                    }
                } catch (Exception unused2) {
                }
            }
            try {
                Field[] declaredFields = value.getClass().getDeclaredFields();
                Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
                for (Field field : declaredFields) {
                    String name = field.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    String lowerCase = name.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                    if (StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) TypedValues.Custom.S_COLOR, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "tint", false, 2, (Object) null)) {
                        field.setAccessible(true);
                        Integer numA2 = a(field.get(value), depth + 1, visited);
                        if (numA2 != null) {
                            return numA2;
                        }
                    }
                }
            } catch (Exception unused3) {
            }
        }
        return null;
    }

    private final Field a(Class<?> clazz, String name) {
        while (clazz != null && !Intrinsics.areEqual(clazz, Object.class)) {
            try {
                return clazz.getDeclaredField(name);
            } catch (Exception unused) {
                clazz = clazz.getSuperclass();
            }
        }
        return null;
    }
}
