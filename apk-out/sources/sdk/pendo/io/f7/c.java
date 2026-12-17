package sdk.pendo.io.f7;

import android.graphics.Rect;
import android.view.View;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.GraphicsLayerScopeKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.layout.LayoutInfo;
import androidx.compose.ui.layout.ModifierInfo;
import androidx.compose.ui.platform.InspectableValue;
import androidx.compose.ui.platform.ValueElement;
import androidx.compose.ui.semantics.SemanticsNode;
import io.ktor.http.ContentDisposition;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import sdk.pendo.io.logging.PendoLogger;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\bH\u0002J\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u000f2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002J\u0016\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\u0010\u001a\u00020\u0001H\u0002J\u000e\u0010\u0005\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011J\u000e\u0010\u0005\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u0006J\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0007\u001a\u00020\u0006¨\u0006 "}, d2 = {"Lsdk/pendo/io/f7/c;", "", "Landroid/view/View;", "hostView", "", "a", "Landroidx/compose/ui/layout/LayoutInfo;", "layoutInfo", "", "i", "children", "Ljava/lang/Class;", "startClass", "", "name", "Ljava/lang/reflect/Field;", "vector", "Landroidx/compose/ui/semantics/SemanticsNode;", "semanticsNode", "Landroid/graphics/Rect;", "b", "", "f", "g", "h", "e", "", "d", "", "c", "<init>", "()V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class c {
    public static final c a = new c();

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000f\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/layout/LayoutInfo;", "it", "", "a", "(Landroidx/compose/ui/layout/LayoutInfo;)Ljava/lang/Comparable;"}, k = 3, mv = {1, 9, 0})
    static final class a extends Lambda implements Function1<LayoutInfo, Comparable<?>> {
        public static final a a = new a();

        a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Comparable<?> invoke(LayoutInfo it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Float.valueOf(c.a.d(it));
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000f\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/layout/LayoutInfo;", "it", "", "a", "(Landroidx/compose/ui/layout/LayoutInfo;)Ljava/lang/Comparable;"}, k = 3, mv = {1, 9, 0})
    static final class b extends Lambda implements Function1<LayoutInfo, Comparable<?>> {
        public static final b a = new b();

        b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Comparable<?> invoke(LayoutInfo it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Integer.valueOf(c.a.c(it));
        }
    }

    private c() {
    }

    private final List<LayoutInfo> i(LayoutInfo layoutInfo) {
        Method method;
        try {
            Method[] methods = layoutInfo.getClass().getMethods();
            Intrinsics.checkNotNullExpressionValue(methods, "getMethods(...)");
            int length = methods.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    method = null;
                    break;
                }
                method = methods[i];
                if (UByte$$ExternalSyntheticBackport0.m(method) == 0) {
                    if (Intrinsics.areEqual(method.getName(), "getZSortedChildren")) {
                        break;
                    }
                    String name = method.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    if (StringsKt.startsWith$default(name, "getZSortedChildren", false, 2, (Object) null)) {
                        break;
                    }
                }
                i++;
            }
            if (method != null) {
                method.setAccessible(true);
                Object objInvoke = method.invoke(layoutInfo, null);
                if (objInvoke != null) {
                    List<LayoutInfo> listA = a(objInvoke);
                    if (!listA.isEmpty()) {
                        return listA;
                    }
                }
            }
            Field fieldA = a(layoutInfo.getClass(), "_zSortedChildren");
            if (fieldA != null) {
                fieldA.setAccessible(true);
                Object obj = fieldA.get(layoutInfo);
                if (obj != null) {
                    List<LayoutInfo> listA2 = a(obj);
                    if (!listA2.isEmpty()) {
                        return listA2;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return CollectionsKt.emptyList();
    }

    public final Rect a(SemanticsNode semanticsNode) {
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        int[] iArrA = a(sdk.pendo.io.f7.b.a.b());
        try {
            try {
                long jM8628getPositionInWindowF1C5BW0 = semanticsNode.m8628getPositionInWindowF1C5BW0();
                long jM8630getSizeYbymL2g = semanticsNode.m8630getSizeYbymL2g();
                return new Rect(MathKt.roundToInt(Float.intBitsToFloat((int) (jM8628getPositionInWindowF1C5BW0 >> 32))) - iArrA[0], MathKt.roundToInt(Float.intBitsToFloat((int) (jM8628getPositionInWindowF1C5BW0 & 4294967295L))) - iArrA[1], (int) (jM8630getSizeYbymL2g >> 32), (int) (jM8630getSizeYbymL2g & 4294967295L));
            } catch (Exception unused) {
                return new Rect(0, 0, 0, 0);
            }
        } catch (Exception unused2) {
            androidx.compose.ui.geometry.Rect boundsInWindow = semanticsNode.getBoundsInWindow();
            if (boundsInWindow.getRight() - boundsInWindow.getLeft() > 0.0f && boundsInWindow.getBottom() - boundsInWindow.getTop() > 0.0f) {
                return new Rect(MathKt.roundToInt(boundsInWindow.getLeft()) - iArrA[0], MathKt.roundToInt(boundsInWindow.getTop()) - iArrA[1], MathKt.roundToInt(boundsInWindow.getRight() - boundsInWindow.getLeft()), MathKt.roundToInt(boundsInWindow.getBottom() - boundsInWindow.getTop()));
            }
            return new Rect(0, 0, 0, 0);
        }
    }

    public final Rect b(LayoutInfo layoutInfo) {
        Intrinsics.checkNotNullParameter(layoutInfo, "layoutInfo");
        int[] iArrA = a(sdk.pendo.io.f7.b.a.b());
        try {
            for (ModifierInfo modifierInfo : layoutInfo.getModifierInfo()) {
                String name = modifierInfo.getModifier().getClass().getName();
                Intrinsics.checkNotNull(name);
                if (StringsKt.contains((CharSequence) name, (CharSequence) "Background", true) || (StringsKt.contains((CharSequence) name, (CharSequence) "Border", true) && !StringsKt.contains((CharSequence) name, (CharSequence) "Radius", true))) {
                    LayoutCoordinates coordinates = modifierInfo.getCoordinates();
                    if (coordinates.isAttached()) {
                        long jPositionInWindow = LayoutCoordinatesKt.positionInWindow(coordinates);
                        long jMo8065getSizeYbymL2g = coordinates.mo8065getSizeYbymL2g();
                        return new Rect(MathKt.roundToInt(Float.intBitsToFloat((int) (jPositionInWindow >> 32))) - iArrA[0], MathKt.roundToInt(Float.intBitsToFloat((int) (jPositionInWindow & 4294967295L))) - iArrA[1], (int) (jMo8065getSizeYbymL2g >> 32), (int) (jMo8065getSizeYbymL2g & 4294967295L));
                    }
                }
            }
        } catch (Exception unused) {
        }
        return a(layoutInfo);
    }

    public final int c(LayoutInfo layoutInfo) {
        Intrinsics.checkNotNullParameter(layoutInfo, "layoutInfo");
        try {
            Field fieldA = a(layoutInfo.getClass(), "placeOrder");
            if (fieldA == null) {
                return 0;
            }
            fieldA.setAccessible(true);
            int i = fieldA.getInt(layoutInfo);
            if (i != 2147483646 && i != Integer.MAX_VALUE) {
                return i;
            }
        } catch (Exception unused) {
        }
        return 0;
    }

    public final float d(LayoutInfo layoutInfo) {
        Field field;
        Intrinsics.checkNotNullParameter(layoutInfo, "layoutInfo");
        try {
            Iterator<ModifierInfo> it = layoutInfo.getModifierInfo().iterator();
            while (it.hasNext()) {
                Modifier modifier = it.next().getModifier();
                String name = modifier.getClass().getName();
                Intrinsics.checkNotNull(name);
                if (StringsKt.contains((CharSequence) name, (CharSequence) "ZIndex", true)) {
                    Field[] declaredFields = modifier.getClass().getDeclaredFields();
                    Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
                    int length = declaredFields.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            field = null;
                            break;
                        }
                        field = declaredFields[i];
                        if (Intrinsics.areEqual(field.getName(), "zIndex")) {
                            break;
                        }
                        i++;
                    }
                    if (field != null) {
                        field.setAccessible(true);
                        Object obj = field.get(modifier);
                        if (obj instanceof Float) {
                            return ((Number) obj).floatValue();
                        }
                    }
                    if (modifier instanceof InspectableValue) {
                        for (ValueElement valueElement : ((InspectableValue) modifier).getInspectableElements()) {
                            if (Intrinsics.areEqual(valueElement.getName(), "zIndex") && (valueElement.getValue() instanceof Float)) {
                                Object value = valueElement.getValue();
                                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Float");
                                return ((Float) value).floatValue();
                            }
                        }
                    } else {
                        continue;
                    }
                }
            }
            return 0.0f;
        } catch (Exception unused) {
            return 0.0f;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0053 A[Catch: Exception -> 0x00c1, TryCatch #0 {Exception -> 0x00c1, blocks: (B:3:0x0007, B:6:0x0016, B:10:0x0026, B:17:0x003f, B:19:0x0048, B:43:0x00b9, B:22:0x0053, B:24:0x005e, B:27:0x0071, B:29:0x0076, B:31:0x007f, B:34:0x008a, B:36:0x0094, B:38:0x00a5, B:41:0x00af, B:13:0x0038), top: B:50:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x005e A[Catch: Exception -> 0x00c1, TryCatch #0 {Exception -> 0x00c1, blocks: (B:3:0x0007, B:6:0x0016, B:10:0x0026, B:17:0x003f, B:19:0x0048, B:43:0x00b9, B:22:0x0053, B:24:0x005e, B:27:0x0071, B:29:0x0076, B:31:0x007f, B:34:0x008a, B:36:0x0094, B:38:0x00a5, B:41:0x00af, B:13:0x0038), top: B:50:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0071 A[Catch: Exception -> 0x00c1, LOOP:1: B:23:0x005c->B:27:0x0071, LOOP_END, TryCatch #0 {Exception -> 0x00c1, blocks: (B:3:0x0007, B:6:0x0016, B:10:0x0026, B:17:0x003f, B:19:0x0048, B:43:0x00b9, B:22:0x0053, B:24:0x005e, B:27:0x0071, B:29:0x0076, B:31:0x007f, B:34:0x008a, B:36:0x0094, B:38:0x00a5, B:41:0x00af, B:13:0x0038), top: B:50:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0076 A[Catch: Exception -> 0x00c1, TryCatch #0 {Exception -> 0x00c1, blocks: (B:3:0x0007, B:6:0x0016, B:10:0x0026, B:17:0x003f, B:19:0x0048, B:43:0x00b9, B:22:0x0053, B:24:0x005e, B:27:0x0071, B:29:0x0076, B:31:0x007f, B:34:0x008a, B:36:0x0094, B:38:0x00a5, B:41:0x00af, B:13:0x0038), top: B:50:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x007f A[Catch: Exception -> 0x00c1, TryCatch #0 {Exception -> 0x00c1, blocks: (B:3:0x0007, B:6:0x0016, B:10:0x0026, B:17:0x003f, B:19:0x0048, B:43:0x00b9, B:22:0x0053, B:24:0x005e, B:27:0x0071, B:29:0x0076, B:31:0x007f, B:34:0x008a, B:36:0x0094, B:38:0x00a5, B:41:0x00af, B:13:0x0038), top: B:50:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0089  */
    /* JADX WARN: Code duplicated, block: B:34:0x008a A[Catch: Exception -> 0x00c1, TryCatch #0 {Exception -> 0x00c1, blocks: (B:3:0x0007, B:6:0x0016, B:10:0x0026, B:17:0x003f, B:19:0x0048, B:43:0x00b9, B:22:0x0053, B:24:0x005e, B:27:0x0071, B:29:0x0076, B:31:0x007f, B:34:0x008a, B:36:0x0094, B:38:0x00a5, B:41:0x00af, B:13:0x0038), top: B:50:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0094 A[Catch: Exception -> 0x00c1, TryCatch #0 {Exception -> 0x00c1, blocks: (B:3:0x0007, B:6:0x0016, B:10:0x0026, B:17:0x003f, B:19:0x0048, B:43:0x00b9, B:22:0x0053, B:24:0x005e, B:27:0x0071, B:29:0x0076, B:31:0x007f, B:34:0x008a, B:36:0x0094, B:38:0x00a5, B:41:0x00af, B:13:0x0038), top: B:50:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a5 A[Catch: Exception -> 0x00c1, TryCatch #0 {Exception -> 0x00c1, blocks: (B:3:0x0007, B:6:0x0016, B:10:0x0026, B:17:0x003f, B:19:0x0048, B:43:0x00b9, B:22:0x0053, B:24:0x005e, B:27:0x0071, B:29:0x0076, B:31:0x007f, B:34:0x008a, B:36:0x0094, B:38:0x00a5, B:41:0x00af, B:13:0x0038), top: B:50:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:41:0x00af A[Catch: Exception -> 0x00c1, TryCatch #0 {Exception -> 0x00c1, blocks: (B:3:0x0007, B:6:0x0016, B:10:0x0026, B:17:0x003f, B:19:0x0048, B:43:0x00b9, B:22:0x0053, B:24:0x005e, B:27:0x0071, B:29:0x0076, B:31:0x007f, B:34:0x008a, B:36:0x0094, B:38:0x00a5, B:41:0x00af, B:13:0x0038), top: B:50:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x006f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x00b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x00be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x00be A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:22:0x0053, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:34:0x008a, please report this as an issue */
    public final List<LayoutInfo> e(LayoutInfo layoutInfo) {
        Field field;
        Field field2;
        Field[] declaredFields;
        int i;
        Field[] declaredFields2;
        String name;
        Object obj;
        List<LayoutInfo> listA;
        Object obj2;
        String name2;
        Intrinsics.checkNotNullParameter(layoutInfo, "layoutInfo");
        try {
            Class<?> cls = layoutInfo.getClass();
            List<LayoutInfo> listI = i(layoutInfo);
            if (!listI.isEmpty()) {
                return listI;
            }
            Field[] declaredFields3 = cls.getDeclaredFields();
            Intrinsics.checkNotNullExpressionValue(declaredFields3, "getDeclaredFields(...)");
            int length = declaredFields3.length;
            int i2 = 0;
            while (true) {
                field = null;
                if (i2 >= length) {
                    field2 = null;
                    break;
                }
                field2 = declaredFields3[i2];
                String name3 = field2.getName();
                Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
                if (StringsKt.startsWith$default(name3, "_children", false, 2, (Object) null)) {
                    break;
                }
                i2++;
            }
            if (field2 != null) {
                field2.setAccessible(true);
                Object obj3 = field2.get(layoutInfo);
                if (obj3 != null) {
                    listA = a(obj3);
                    if (listA.isEmpty()) {
                        declaredFields = cls.getDeclaredFields();
                        Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
                        for (Field field3 : declaredFields) {
                            name2 = field3.getName();
                            Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                            if (StringsKt.startsWith$default(name2, "foldedChildren", false, 2, (Object) null)) {
                                field = field3;
                                break;
                            }
                        }
                        if (field != null) {
                            field.setAccessible(true);
                            obj2 = field.get(layoutInfo);
                            if (obj2 != null) {
                                listA = a(obj2);
                                if (listA.isEmpty()) {
                                    declaredFields2 = cls.getDeclaredFields();
                                    Intrinsics.checkNotNullExpressionValue(declaredFields2, "getDeclaredFields(...)");
                                    for (Field field4 : declaredFields2) {
                                        name = field4.getName();
                                        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                                        if (StringsKt.contains((CharSequence) name, (CharSequence) "children", true)) {
                                            field4.setAccessible(true);
                                            obj = field4.get(layoutInfo);
                                            if (obj != null) {
                                                listA = a(obj);
                                                if (!listA.isEmpty()) {
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                declaredFields2 = cls.getDeclaredFields();
                                Intrinsics.checkNotNullExpressionValue(declaredFields2, "getDeclaredFields(...)");
                                while (i < r0) {
                                    name = field4.getName();
                                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                                    if (StringsKt.contains((CharSequence) name, (CharSequence) "children", true)) {
                                        field4.setAccessible(true);
                                        obj = field4.get(layoutInfo);
                                        if (obj != null) {
                                            listA = a(obj);
                                            if (!listA.isEmpty()) {
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            declaredFields2 = cls.getDeclaredFields();
                            Intrinsics.checkNotNullExpressionValue(declaredFields2, "getDeclaredFields(...)");
                            while (i < r0) {
                                name = field4.getName();
                                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                                if (StringsKt.contains((CharSequence) name, (CharSequence) "children", true)) {
                                    field4.setAccessible(true);
                                    obj = field4.get(layoutInfo);
                                    if (obj != null) {
                                        listA = a(obj);
                                        if (!listA.isEmpty()) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    declaredFields = cls.getDeclaredFields();
                    Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
                    while (i < r5) {
                        name2 = field3.getName();
                        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                        if (StringsKt.startsWith$default(name2, "foldedChildren", false, 2, (Object) null)) {
                            field = field3;
                            break;
                        }
                    }
                    if (field != null) {
                        field.setAccessible(true);
                        obj2 = field.get(layoutInfo);
                        if (obj2 != null) {
                            listA = a(obj2);
                            if (listA.isEmpty()) {
                                declaredFields2 = cls.getDeclaredFields();
                                Intrinsics.checkNotNullExpressionValue(declaredFields2, "getDeclaredFields(...)");
                                while (i < r0) {
                                    name = field4.getName();
                                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                                    if (StringsKt.contains((CharSequence) name, (CharSequence) "children", true)) {
                                        field4.setAccessible(true);
                                        obj = field4.get(layoutInfo);
                                        if (obj != null) {
                                            listA = a(obj);
                                            if (!listA.isEmpty()) {
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            declaredFields2 = cls.getDeclaredFields();
                            Intrinsics.checkNotNullExpressionValue(declaredFields2, "getDeclaredFields(...)");
                            while (i < r0) {
                                name = field4.getName();
                                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                                if (StringsKt.contains((CharSequence) name, (CharSequence) "children", true)) {
                                    field4.setAccessible(true);
                                    obj = field4.get(layoutInfo);
                                    if (obj != null) {
                                        listA = a(obj);
                                        if (!listA.isEmpty()) {
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        declaredFields2 = cls.getDeclaredFields();
                        Intrinsics.checkNotNullExpressionValue(declaredFields2, "getDeclaredFields(...)");
                        while (i < r0) {
                            name = field4.getName();
                            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                            if (StringsKt.contains((CharSequence) name, (CharSequence) "children", true)) {
                                field4.setAccessible(true);
                                obj = field4.get(layoutInfo);
                                if (obj != null) {
                                    listA = a(obj);
                                    if (!listA.isEmpty()) {
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                declaredFields = cls.getDeclaredFields();
                Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
                while (i < r5) {
                    name2 = field3.getName();
                    Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                    if (StringsKt.startsWith$default(name2, "foldedChildren", false, 2, (Object) null)) {
                        field = field3;
                        break;
                    }
                }
                if (field != null) {
                    field.setAccessible(true);
                    obj2 = field.get(layoutInfo);
                    if (obj2 != null) {
                        listA = a(obj2);
                        if (listA.isEmpty()) {
                            declaredFields2 = cls.getDeclaredFields();
                            Intrinsics.checkNotNullExpressionValue(declaredFields2, "getDeclaredFields(...)");
                            while (i < r0) {
                                name = field4.getName();
                                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                                if (StringsKt.contains((CharSequence) name, (CharSequence) "children", true)) {
                                    field4.setAccessible(true);
                                    obj = field4.get(layoutInfo);
                                    if (obj != null) {
                                        listA = a(obj);
                                        if (!listA.isEmpty()) {
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        declaredFields2 = cls.getDeclaredFields();
                        Intrinsics.checkNotNullExpressionValue(declaredFields2, "getDeclaredFields(...)");
                        while (i < r0) {
                            name = field4.getName();
                            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                            if (StringsKt.contains((CharSequence) name, (CharSequence) "children", true)) {
                                field4.setAccessible(true);
                                obj = field4.get(layoutInfo);
                                if (obj != null) {
                                    listA = a(obj);
                                    if (!listA.isEmpty()) {
                                    }
                                }
                            }
                        }
                    }
                } else {
                    declaredFields2 = cls.getDeclaredFields();
                    Intrinsics.checkNotNullExpressionValue(declaredFields2, "getDeclaredFields(...)");
                    while (i < r0) {
                        name = field4.getName();
                        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                        if (StringsKt.contains((CharSequence) name, (CharSequence) "children", true)) {
                            field4.setAccessible(true);
                            obj = field4.get(layoutInfo);
                            if (obj != null) {
                                listA = a(obj);
                                if (!listA.isEmpty()) {
                                }
                            }
                        }
                    }
                }
            }
            return a((List<? extends LayoutInfo>) listA);
        } catch (Exception e) {
            PendoLogger.d("ComposeLayoutTreeUtils", "getLayoutChildren reflection failed: " + e.getMessage());
        }
        return CollectionsKt.emptyList();
    }

    public final boolean f(LayoutInfo layoutInfo) {
        Intrinsics.checkNotNullParameter(layoutInfo, "layoutInfo");
        try {
            Iterator<ModifierInfo> it = layoutInfo.getModifierInfo().iterator();
            while (it.hasNext()) {
                String name = it.next().getModifier().getClass().getName();
                Intrinsics.checkNotNull(name);
                if (StringsKt.contains((CharSequence) name, (CharSequence) "Background", true)) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public final boolean g(LayoutInfo layoutInfo) {
        Intrinsics.checkNotNullParameter(layoutInfo, "layoutInfo");
        try {
            Iterator<ModifierInfo> it = layoutInfo.getModifierInfo().iterator();
            while (it.hasNext()) {
                String name = it.next().getModifier().getClass().getName();
                Intrinsics.checkNotNull(name);
                if (StringsKt.contains((CharSequence) name, (CharSequence) "Border", true) && !StringsKt.contains((CharSequence) name, (CharSequence) "Radius", true)) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public final boolean h(LayoutInfo layoutInfo) {
        Field field;
        Field field2;
        Intrinsics.checkNotNullParameter(layoutInfo, "layoutInfo");
        try {
            Iterator<ModifierInfo> it = layoutInfo.getModifierInfo().iterator();
            while (it.hasNext()) {
                Modifier modifier = it.next().getModifier();
                String name = modifier.getClass().getName();
                Intrinsics.checkNotNull(name);
                if ((StringsKt.contains((CharSequence) name, (CharSequence) "Clip", true) && !StringsKt.contains((CharSequence) name, (CharSequence) "Clipboard", true) && !StringsKt.contains((CharSequence) name, (CharSequence) "Clipping", true)) || StringsKt.contains((CharSequence) name, (CharSequence) "ScrollingContainer", true)) {
                    return true;
                }
                if (StringsKt.contains((CharSequence) name, (CharSequence) "GraphicsLayer", true)) {
                    Field[] declaredFields = modifier.getClass().getDeclaredFields();
                    Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
                    int length = declaredFields.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            field = null;
                            break;
                        }
                        field = declaredFields[i];
                        if (Intrinsics.areEqual(field.getName(), "clip")) {
                            break;
                        }
                        i++;
                    }
                    if (field != null) {
                        field.setAccessible(true);
                        if (Intrinsics.areEqual(field.get(modifier), Boolean.TRUE)) {
                            return true;
                        }
                    }
                    Field[] declaredFields2 = modifier.getClass().getDeclaredFields();
                    Intrinsics.checkNotNullExpressionValue(declaredFields2, "getDeclaredFields(...)");
                    int length2 = declaredFields2.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length2) {
                            field2 = null;
                            break;
                        }
                        field2 = declaredFields2[i2];
                        if (Intrinsics.areEqual(field2.getName(), "layerBlock") || Intrinsics.areEqual(field2.getName(), "block")) {
                            break;
                            break;
                        }
                        i2++;
                    }
                    if (field2 != null) {
                        field2.setAccessible(true);
                        Object obj = field2.get(modifier);
                        Function1 function1 = TypeIntrinsics.isFunctionOfArity(obj, 1) ? (Function1) obj : null;
                        if (function1 != null) {
                            GraphicsLayerScope GraphicsLayerScope = GraphicsLayerScopeKt.GraphicsLayerScope();
                            function1.invoke(GraphicsLayerScope);
                            if (GraphicsLayerScope.getClip()) {
                                return true;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        continue;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public final Rect a(LayoutInfo layoutInfo) {
        Intrinsics.checkNotNullParameter(layoutInfo, "layoutInfo");
        int[] iArrA = a(sdk.pendo.io.f7.b.a.b());
        try {
            LayoutCoordinates coordinates = layoutInfo.getCoordinates();
            if (coordinates.isAttached()) {
                long jPositionInWindow = LayoutCoordinatesKt.positionInWindow(coordinates);
                return new Rect(MathKt.roundToInt(Float.intBitsToFloat((int) (jPositionInWindow >> 32))) - iArrA[0], MathKt.roundToInt(Float.intBitsToFloat((int) (jPositionInWindow & 4294967295L))) - iArrA[1], layoutInfo.getWidth(), layoutInfo.getHeight());
            }
        } catch (Exception unused) {
        }
        return new Rect(0, 0, 0, 0);
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00ef A[Catch: Exception -> 0x0127, TryCatch #1 {Exception -> 0x0127, blocks: (B:45:0x00ad, B:47:0x00be, B:49:0x00ca, B:51:0x00d8, B:53:0x00e2, B:55:0x00ef, B:57:0x00f5, B:59:0x0100, B:60:0x010b, B:62:0x0111, B:64:0x0119, B:65:0x011d), top: B:75:0x00ad }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00f5 A[Catch: Exception -> 0x0127, TryCatch #1 {Exception -> 0x0127, blocks: (B:45:0x00ad, B:47:0x00be, B:49:0x00ca, B:51:0x00d8, B:53:0x00e2, B:55:0x00ef, B:57:0x00f5, B:59:0x0100, B:60:0x010b, B:62:0x0111, B:64:0x0119, B:65:0x011d), top: B:75:0x00ad }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0100 A[Catch: Exception -> 0x0127, TryCatch #1 {Exception -> 0x0127, blocks: (B:45:0x00ad, B:47:0x00be, B:49:0x00ca, B:51:0x00d8, B:53:0x00e2, B:55:0x00ef, B:57:0x00f5, B:59:0x0100, B:60:0x010b, B:62:0x0111, B:64:0x0119, B:65:0x011d), top: B:75:0x00ad }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0111 A[Catch: Exception -> 0x0127, TryCatch #1 {Exception -> 0x0127, blocks: (B:45:0x00ad, B:47:0x00be, B:49:0x00ca, B:51:0x00d8, B:53:0x00e2, B:55:0x00ef, B:57:0x00f5, B:59:0x0100, B:60:0x010b, B:62:0x0111, B:64:0x0119, B:65:0x011d), top: B:75:0x00ad }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0123 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x0124 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x0124 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x0124 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x0119 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x010b A[SYNTHETIC] */
    private final List<LayoutInfo> a(Object vector) {
        Object objInvoke;
        ArrayList arrayList;
        Field field;
        Field field2;
        if (vector instanceof List) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : (Iterable) vector) {
                if (obj instanceof LayoutInfo) {
                    arrayList2.add(obj);
                }
            }
            if (!arrayList2.isEmpty()) {
                return arrayList2;
            }
        }
        try {
            Class<?> cls = vector.getClass();
            Field[] declaredFields = cls.getDeclaredFields();
            Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
            int length = declaredFields.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    field = null;
                    break;
                }
                field = declaredFields[i];
                if (Intrinsics.areEqual(field.getName(), ContentDisposition.Parameters.Size)) {
                    break;
                }
                i++;
            }
            Field[] declaredFields2 = cls.getDeclaredFields();
            Intrinsics.checkNotNullExpressionValue(declaredFields2, "getDeclaredFields(...)");
            int length2 = declaredFields2.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length2) {
                    field2 = null;
                    break;
                }
                field2 = declaredFields2[i2];
                if (Intrinsics.areEqual(field2.getName(), "content")) {
                    break;
                }
                i2++;
            }
            if (field != null && field2 != null) {
                field.setAccessible(true);
                field2.setAccessible(true);
                int i3 = field.getInt(vector);
                Object obj2 = field2.get(vector);
                Object[] objArr = obj2 instanceof Object[] ? (Object[]) obj2 : null;
                if (objArr != null && i3 > 0) {
                    ArrayList arrayList3 = new ArrayList(i3);
                    for (int i4 = 0; i4 < i3; i4++) {
                        Object obj3 = objArr[i4];
                        if (obj3 instanceof LayoutInfo) {
                            arrayList3.add(obj3);
                        }
                    }
                    if (!arrayList3.isEmpty()) {
                        return arrayList3;
                    }
                }
            }
        } catch (Exception unused) {
        }
        try {
            Method[] methods = vector.getClass().getMethods();
            Intrinsics.checkNotNullExpressionValue(methods, "getMethods(...)");
            for (Method method : methods) {
                if (!Intrinsics.areEqual(method.getName(), "asMutableList")) {
                    String name = method.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    if (!StringsKt.startsWith$default(name, "asMutableList", false, 2, (Object) null) && !Intrinsics.areEqual(method.getName(), "toList")) {
                        String name2 = method.getName();
                        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                        if (!StringsKt.startsWith$default(name2, "toList", false, 2, (Object) null)) {
                            continue;
                        } else if (UByte$$ExternalSyntheticBackport0.m(method) == 0) {
                            method.setAccessible(true);
                            objInvoke = method.invoke(vector, null);
                            if (objInvoke instanceof List) {
                                arrayList = new ArrayList();
                                for (Object obj4 : (Iterable) objInvoke) {
                                    if (obj4 instanceof LayoutInfo) {
                                        arrayList.add(obj4);
                                    }
                                }
                                if (!arrayList.isEmpty()) {
                                    return arrayList;
                                }
                            } else {
                                continue;
                            }
                        } else {
                            continue;
                        }
                    } else if (UByte$$ExternalSyntheticBackport0.m(method) == 0) {
                        method.setAccessible(true);
                        objInvoke = method.invoke(vector, null);
                        if (objInvoke instanceof List) {
                            arrayList = new ArrayList();
                            while (r8.hasNext()) {
                                if (obj4 instanceof LayoutInfo) {
                                    arrayList.add(obj4);
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                return arrayList;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        continue;
                    }
                } else if (UByte$$ExternalSyntheticBackport0.m(method) == 0) {
                    method.setAccessible(true);
                    objInvoke = method.invoke(vector, null);
                    if (objInvoke instanceof List) {
                        arrayList = new ArrayList();
                        while (r8.hasNext()) {
                            if (obj4 instanceof LayoutInfo) {
                                arrayList.add(obj4);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            return arrayList;
                        }
                    } else {
                        continue;
                    }
                } else {
                    continue;
                }
            }
        } catch (Exception unused2) {
        }
        return CollectionsKt.emptyList();
    }

    private final Field a(Class<?> startClass, String name) {
        while (true) {
            Field field = null;
            if (startClass == null) {
                return null;
            }
            Field[] declaredFields = startClass.getDeclaredFields();
            Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
            for (Field field2 : declaredFields) {
                if (Intrinsics.areEqual(field2.getName(), name)) {
                    field = field2;
                    break;
                }
            }
            if (field != null) {
                return field;
            }
            startClass = startClass.getSuperclass();
        }
    }

    private final int[] a(View hostView) {
        if (hostView == null) {
            return new int[]{0, 0};
        }
        Object parent = hostView.getParent();
        View view = parent instanceof View ? (View) parent : null;
        if (view == null) {
            return new int[]{0, 0};
        }
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        return iArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<LayoutInfo> a(List<? extends LayoutInfo> children) {
        return children.size() <= 1 ? children : CollectionsKt.sortedWith(children, ComparisonsKt.compareBy(a.a, b.a));
    }
}
