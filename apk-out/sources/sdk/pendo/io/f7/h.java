package sdk.pendo.io.f7;

import android.content.res.Resources;
import android.graphics.RectF;
import android.util.DisplayMetrics;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.GraphicsLayerScopeKt;
import androidx.compose.ui.layout.LayoutInfo;
import androidx.compose.ui.layout.ModifierInfo;
import androidx.compose.ui.semantics.SemanticsNode;
import java.lang.reflect.Field;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tJ\u0017\u0010\u0007\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0007\u0010\fJ\u000e\u0010\r\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u0010"}, d2 = {"Lsdk/pendo/io/f7/h;", "", "Landroidx/compose/ui/layout/LayoutInfo;", "layoutInfo", "", "parentSemanticsId", "", "a", "(Landroidx/compose/ui/layout/LayoutInfo;Ljava/lang/Integer;)Z", "Landroidx/compose/ui/semantics/SemanticsNode;", "semanticsNode", "", "(Landroidx/compose/ui/layout/LayoutInfo;)F", "b", "<init>", "()V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class h {
    public static final h a = new h();

    private h() {
    }

    public final float a(LayoutInfo layoutInfo) {
        Field field;
        Field field2;
        Intrinsics.checkNotNullParameter(layoutInfo, "layoutInfo");
        try {
            Iterator<ModifierInfo> it = layoutInfo.getModifierInfo().iterator();
            while (it.hasNext()) {
                Modifier modifier = it.next().getModifier();
                String name = modifier.getClass().getName();
                Intrinsics.checkNotNull(name);
                if (StringsKt.contains((CharSequence) name, (CharSequence) "GraphicsLayer", true) || StringsKt.contains((CharSequence) name, (CharSequence) "Alpha", true)) {
                    Field[] declaredFields = modifier.getClass().getDeclaredFields();
                    Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
                    int length = declaredFields.length;
                    int i = 0;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            field = null;
                            break;
                        }
                        field = declaredFields[i2];
                        if (Intrinsics.areEqual(field.getName(), "alpha")) {
                            break;
                        }
                        i2++;
                    }
                    if (field != null) {
                        field.setAccessible(true);
                        Object obj = field.get(modifier);
                        if (obj instanceof Float) {
                            return ((Number) obj).floatValue();
                        }
                    }
                    Field[] declaredFields2 = modifier.getClass().getDeclaredFields();
                    Intrinsics.checkNotNullExpressionValue(declaredFields2, "getDeclaredFields(...)");
                    int length2 = declaredFields2.length;
                    while (true) {
                        if (i >= length2) {
                            field2 = null;
                            break;
                        }
                        field2 = declaredFields2[i];
                        if (Intrinsics.areEqual(field2.getName(), "layerBlock") || Intrinsics.areEqual(field2.getName(), "block")) {
                            break;
                            break;
                        }
                        i++;
                    }
                    if (field2 != null) {
                        field2.setAccessible(true);
                        Object obj2 = field2.get(modifier);
                        Function1 function1 = TypeIntrinsics.isFunctionOfArity(obj2, 1) ? (Function1) obj2 : null;
                        if (function1 != null) {
                            GraphicsLayerScope GraphicsLayerScope = GraphicsLayerScopeKt.GraphicsLayerScope();
                            function1.invoke(GraphicsLayerScope);
                            return GraphicsLayerScope.getAlpha();
                        }
                    } else {
                        continue;
                    }
                }
            }
            return 1.0f;
        } catch (Exception unused) {
            return 1.0f;
        }
    }

    public final boolean b(LayoutInfo layoutInfo) {
        Intrinsics.checkNotNullParameter(layoutInfo, "layoutInfo");
        return (layoutInfo.isPlaced() && layoutInfo.isAttached() && a(layoutInfo) > 0.0f) ? false : true;
    }

    private final boolean a(LayoutInfo layoutInfo, Integer parentSemanticsId) {
        while (layoutInfo != null) {
            if (parentSemanticsId != null && layoutInfo.getSemanticsId() == parentSemanticsId.intValue()) {
                return false;
            }
            if (a(layoutInfo) <= 0.0f) {
                return true;
            }
            layoutInfo = layoutInfo.getParentInfo();
        }
        return false;
    }

    public final boolean a(SemanticsNode semanticsNode) {
        LayoutInfo layoutInfo;
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        long jM8630getSizeYbymL2g = semanticsNode.m8630getSizeYbymL2g();
        if (((int) (jM8630getSizeYbymL2g >> 32)) <= 0 || ((int) (jM8630getSizeYbymL2g & 4294967295L)) <= 0) {
            return true;
        }
        try {
            Rect boundsInWindow = semanticsNode.getBoundsInWindow();
            DisplayMetrics displayMetrics = Resources.getSystem().getDisplayMetrics();
            if (!new RectF(0.0f, 0.0f, displayMetrics.widthPixels, displayMetrics.heightPixels).intersects(boundsInWindow.getLeft(), boundsInWindow.getTop(), boundsInWindow.getRight(), boundsInWindow.getBottom())) {
                return true;
            }
        } catch (Exception unused) {
        }
        SemanticsNode parent = semanticsNode.getParent();
        return a(semanticsNode.getLayoutInfo(), (parent == null || (layoutInfo = parent.getLayoutInfo()) == null) ? null : Integer.valueOf(layoutInfo.getSemanticsId()));
    }
}
