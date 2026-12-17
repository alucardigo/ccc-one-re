package sdk.pendo.io.f7;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.View;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutInfo;
import androidx.compose.ui.layout.ModifierInfo;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.text.TextLayoutResult;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import sdk.pendo.io.PrivacyAction;
import sdk.pendo.io.events.ComposeIdentificationData;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\bX\u0010\fJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0018\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0018\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u000f\u0010\u0007\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u0007\u0010\fJ\u000e\u0010\r\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002J\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012J\u000e\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0014\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tJ\u000e\u0010\u0007\u001a\u00020\u00192\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0007\u001a\u00020\u00192\u0006\u0010\n\u001a\u00020\tJ\u000e\u0010\b\u001a\u00020\u00192\u0006\u0010\n\u001a\u00020\tJ\u000e\u0010\u001a\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tJ\u000e\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tJ\u000e\u0010\u000f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tJ\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\t0\u001b2\u0006\u0010\n\u001a\u00020\tJ\u000e\u0010\u0017\u001a\u00020\u001d2\u0006\u0010\n\u001a\u00020\tJ\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0003\u001a\u00020\u0002J\u001a\u0010\b\u001a\u0004\u0018\u00010\u00122\b\u0010 \u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0003\u001a\u00020\u0002J\u0012\u0010!\u001a\u0004\u0018\u00010\u00122\b\u0010 \u001a\u0004\u0018\u00010\u001eJ\u0010\u0010\"\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u0012J\u001a\u0010%\u001a\u0004\u0018\u00010$2\b\u0010 \u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0003\u001a\u00020\u0002J\u0018\u0010\u0007\u001a\u00020\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0003\u001a\u00020\u0002J\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u00122\b\u0010 \u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&J\u0012\u0010\b\u001a\u0004\u0018\u00010(2\b\u0010 \u001a\u0004\u0018\u00010\u001eJ\u0012\u0010%\u001a\u0004\u0018\u00010)2\b\u0010 \u001a\u0004\u0018\u00010\u001eJ\u0019\u0010*\u001a\u0004\u0018\u00010\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b*\u0010+J\u0012\u0010,\u001a\u0004\u0018\u00010\u00122\b\u0010 \u001a\u0004\u0018\u00010\u001eJ\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\u0010 \u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b\u0007\u0010-J\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u00192\u0006\u0010.\u001a\u00020\u0004J/\u0010\u0007\u001a\u0004\u0018\u00010$2\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u00101\u001a\u0004\u0018\u000100¢\u0006\u0004\b\u0007\u00102J/\u0010\u0007\u001a\u0004\u0018\u00010$2\u0006\u0010\n\u001a\u00020\t2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u00101\u001a\u0004\u0018\u000100¢\u0006\u0004\b\u0007\u00103J\u0010\u0010\"\u001a\u0004\u0018\u00010$2\u0006\u0010\n\u001a\u00020\tJ\u0010\u00104\u001a\u0004\u0018\u0001002\u0006\u0010\u0003\u001a\u00020\u0002J\u0019\u00105\u001a\u0004\u0018\u0001002\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b5\u00106J\u0010\u00108\u001a\u0004\u0018\u0001072\u0006\u0010\u0003\u001a\u00020\u0002J\u0019\u00109\u001a\u0004\u0018\u0001072\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b9\u0010:J\u0017\u00109\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b9\u0010;J\u0019\u0010<\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b<\u0010=J\u0017\u0010<\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b<\u0010>J\u0019\u0010?\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b?\u0010@J\u000e\u0010\u0010\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tJ\u000e\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tJ\u0017\u0010\b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010>J\u0019\u0010%\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b%\u0010@J\u0010\u0010%\u001a\u0004\u0018\u00010A2\u0006\u0010\u0003\u001a\u00020\u0002J\u0019\u0010!\u001a\u0004\u0018\u00010A2\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b!\u0010BJ\u0017\u00105\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b5\u0010>J\u0019\u00108\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b8\u0010@J\u0010\u0010D\u001a\u0004\u0018\u00010C2\u0006\u0010\u0003\u001a\u00020\u0002J\u0019\u00104\u001a\u0004\u0018\u00010C2\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b4\u0010EJ\u0010\u0010!\u001a\u0004\u0018\u00010F2\u0006\u0010\u0003\u001a\u00020\u0002J\u0019\u0010*\u001a\u0004\u0018\u00010F2\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b*\u0010GJ\u0010\u0010*\u001a\u0004\u0018\u00010A2\u0006\u0010\u0003\u001a\u00020\u0002J\u0019\u0010,\u001a\u0004\u0018\u00010A2\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b,\u0010BJ\u0010\u0010,\u001a\u0004\u0018\u00010H2\u0006\u0010\u0003\u001a\u00020\u0002J\u0019\u0010D\u001a\u0004\u0018\u00010H2\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\bD\u0010IJ'\u0010\u0007\u001a\u0004\u0018\u00010H2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010K\u001a\u00020JH\u0000ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0007\u0010LJ#\u0010\u0007\u001a\u0004\u0018\u00010H2\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010M\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010NJ\u0010\u0010?\u001a\u0004\u0018\u00010O2\u0006\u0010\u0003\u001a\u00020\u0002J\u0019\u0010\u001f\u001a\u0004\u0018\u00010O2\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u001f\u0010PJ\u000e\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010Q\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002R(\u0010W\u001a\u0004\u0018\u00010R2\b\u0010S\u001a\u0004\u0018\u00010R8@@@X\u0080\u000e¢\u0006\f\u001a\u0004\bT\u0010U\"\u0004\b\u0007\u0010V\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006Y"}, d2 = {"Lsdk/pendo/io/f7/d;", "", "Landroidx/compose/ui/semantics/SemanticsNode;", "semanticsNode", "", ComposeIdentificationData.FIELD_DEPTH, "", "a", "b", "Landroidx/compose/ui/layout/LayoutInfo;", "layoutInfo", "", "()V", "t", "s", "u", "v", "y", "", ComposeIdentificationData.FIELD_COMPOSE_ROLE, "w", "Lsdk/pendo/io/PrivacyAction;", "A", "p", "x", "Landroid/graphics/Rect;", "r", "", "q", "", "Landroidx/compose/ui/text/TextLayoutResult;", "o", "textLayoutResult", "d", "i", "text", "Landroid/graphics/Bitmap;", "c", "Landroid/content/res/Resources;", "appResources", "Lsdk/pendo/io/l7/d;", "Lsdk/pendo/io/l7/e;", "e", "(Landroidx/compose/ui/text/TextLayoutResult;)Ljava/lang/Float;", "f", "(Landroidx/compose/ui/text/TextLayoutResult;)Ljava/lang/Integer;", "nodeId", "tintArgb", "Landroidx/compose/ui/layout/ContentScale;", "contentScale", "(Landroidx/compose/ui/semantics/SemanticsNode;Ljava/lang/Integer;Landroidx/compose/ui/layout/ContentScale;)Landroid/graphics/Bitmap;", "(Landroidx/compose/ui/layout/LayoutInfo;Ljava/lang/Integer;Landroidx/compose/ui/layout/ContentScale;)Landroid/graphics/Bitmap;", "h", "j", "(Landroidx/compose/ui/layout/LayoutInfo;)Landroidx/compose/ui/layout/ContentScale;", "Landroidx/compose/ui/Alignment;", "k", "l", "(Landroidx/compose/ui/layout/LayoutInfo;)Landroidx/compose/ui/Alignment;", "(Landroidx/compose/ui/semantics/SemanticsNode;)Ljava/lang/Float;", "m", "(Landroidx/compose/ui/layout/LayoutInfo;)Ljava/lang/Float;", "(Landroidx/compose/ui/semantics/SemanticsNode;)Ljava/lang/Integer;", "n", "(Landroidx/compose/ui/layout/LayoutInfo;)Ljava/lang/Integer;", "Lsdk/pendo/io/l7/g;", "(Landroidx/compose/ui/layout/LayoutInfo;)Lsdk/pendo/io/l7/g;", "Lsdk/pendo/io/l7/c;", "g", "(Landroidx/compose/ui/layout/LayoutInfo;)Lsdk/pendo/io/l7/c;", "Lsdk/pendo/io/l7/a;", "(Landroidx/compose/ui/layout/LayoutInfo;)Lsdk/pendo/io/l7/a;", "Lsdk/pendo/io/l7/b;", "(Landroidx/compose/ui/layout/LayoutInfo;)Lsdk/pendo/io/l7/b;", "Landroidx/compose/ui/geometry/Size;", "contentSize", "(Landroidx/compose/ui/layout/LayoutInfo;J)Lsdk/pendo/io/l7/b;", "maxDepth", "(Landroidx/compose/ui/layout/LayoutInfo;I)Lsdk/pendo/io/l7/b;", "", "(Landroidx/compose/ui/layout/LayoutInfo;)[I", "z", "Landroid/view/View;", "value", "getComposeRootView$pendoIO_release", "()Landroid/view/View;", "(Landroid/view/View;)V", "composeRootView", "<init>", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class d {
    public static final d a = new d();

    private d() {
    }

    public final PrivacyAction A(SemanticsNode semanticsNode) {
        Map.Entry<? extends SemanticsPropertyKey<?>, ? extends Object> next;
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        Iterator<Map.Entry<? extends SemanticsPropertyKey<?>, ? extends Object>> it = semanticsNode.getConfig().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(next.getKey().getName(), "pendoSRPrivacyModifierKey"));
        Map.Entry<? extends SemanticsPropertyKey<?>, ? extends Object> entry = next;
        Object value = entry != null ? entry.getValue() : null;
        String str = value instanceof String ? (String) value : null;
        if (str == null) {
            return null;
        }
        Locale US = Locale.US;
        Intrinsics.checkNotNullExpressionValue(US, "US");
        String lowerCase = str.toLowerCase(US);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        int iHashCode = lowerCase.hashCode();
        if (iHashCode != -840425211) {
            if (iHashCode != 3344108) {
                if (iHashCode == 93832333 && lowerCase.equals("block")) {
                    return PrivacyAction.BLOCK;
                }
            } else if (lowerCase.equals("mask")) {
                return PrivacyAction.MASK;
            }
        } else if (lowerCase.equals("unmask")) {
            return PrivacyAction.UNMASK;
        }
        return null;
    }

    public final Rect a(SemanticsNode semanticsNode) {
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        return c.a.a(semanticsNode);
    }

    public final Rect b(LayoutInfo layoutInfo) {
        Intrinsics.checkNotNullParameter(layoutInfo, "layoutInfo");
        return c.a.b(layoutInfo);
    }

    public final Integer c(LayoutInfo layoutInfo) {
        Intrinsics.checkNotNullParameter(layoutInfo, "layoutInfo");
        return f.a.a(layoutInfo);
    }

    public final sdk.pendo.io.l7.g d(LayoutInfo layoutInfo) {
        Intrinsics.checkNotNullParameter(layoutInfo, "layoutInfo");
        return f.a.b(layoutInfo);
    }

    public final sdk.pendo.io.l7.a e(LayoutInfo layoutInfo) {
        Intrinsics.checkNotNullParameter(layoutInfo, "layoutInfo");
        return f.a.c(layoutInfo);
    }

    public final sdk.pendo.io.l7.g f(LayoutInfo layoutInfo) {
        Intrinsics.checkNotNullParameter(layoutInfo, "layoutInfo");
        return f.a.d(layoutInfo);
    }

    public final sdk.pendo.io.l7.b g(LayoutInfo layoutInfo) {
        Intrinsics.checkNotNullParameter(layoutInfo, "layoutInfo");
        return f.a.e(layoutInfo);
    }

    public final sdk.pendo.io.l7.c h(LayoutInfo layoutInfo) {
        Intrinsics.checkNotNullParameter(layoutInfo, "layoutInfo");
        return f.a.f(layoutInfo);
    }

    public final Bitmap i(LayoutInfo layoutInfo) {
        Intrinsics.checkNotNullParameter(layoutInfo, "layoutInfo");
        return b.a.a(layoutInfo);
    }

    public final ContentScale j(LayoutInfo layoutInfo) {
        Intrinsics.checkNotNullParameter(layoutInfo, "layoutInfo");
        return a.a.a(layoutInfo);
    }

    public final Integer k(LayoutInfo layoutInfo) {
        Intrinsics.checkNotNullParameter(layoutInfo, "layoutInfo");
        return f.a.g(layoutInfo);
    }

    public final Alignment l(LayoutInfo layoutInfo) {
        Intrinsics.checkNotNullParameter(layoutInfo, "layoutInfo");
        return a.a.b(layoutInfo);
    }

    public final Float m(LayoutInfo layoutInfo) {
        Intrinsics.checkNotNullParameter(layoutInfo, "layoutInfo");
        return a.a.c(layoutInfo);
    }

    public final Integer n(LayoutInfo layoutInfo) {
        Intrinsics.checkNotNullParameter(layoutInfo, "layoutInfo");
        return a.a.d(layoutInfo);
    }

    public final int[] o(LayoutInfo layoutInfo) {
        Intrinsics.checkNotNullParameter(layoutInfo, "layoutInfo");
        return f.a.h(layoutInfo);
    }

    public final float p(LayoutInfo layoutInfo) {
        Intrinsics.checkNotNullParameter(layoutInfo, "layoutInfo");
        return c.a.d(layoutInfo);
    }

    public final List<LayoutInfo> q(LayoutInfo layoutInfo) {
        Intrinsics.checkNotNullParameter(layoutInfo, "layoutInfo");
        return c.a.e(layoutInfo);
    }

    public final boolean r(LayoutInfo layoutInfo) {
        Intrinsics.checkNotNullParameter(layoutInfo, "layoutInfo");
        return c.a.f(layoutInfo);
    }

    public final boolean s(LayoutInfo layoutInfo) {
        Intrinsics.checkNotNullParameter(layoutInfo, "layoutInfo");
        return c.a.g(layoutInfo);
    }

    public final boolean t(LayoutInfo layoutInfo) {
        Intrinsics.checkNotNullParameter(layoutInfo, "layoutInfo");
        return a.a.e(layoutInfo);
    }

    public final boolean u(LayoutInfo layoutInfo) {
        Intrinsics.checkNotNullParameter(layoutInfo, "layoutInfo");
        return c.a.h(layoutInfo);
    }

    public final boolean v(LayoutInfo layoutInfo) {
        Intrinsics.checkNotNullParameter(layoutInfo, "layoutInfo");
        return a.a.f(layoutInfo);
    }

    public final boolean w(SemanticsNode semanticsNode) {
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        if (a(semanticsNode, "Switch")) {
            return u(semanticsNode);
        }
        return (a(semanticsNode, "Checkbox") || a(semanticsNode, "RadioButton")) && s(semanticsNode);
    }

    public final boolean x(SemanticsNode semanticsNode) {
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        return h.a.a(semanticsNode);
    }

    public final boolean y(SemanticsNode semanticsNode) {
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        Iterable config = semanticsNode.getConfig();
        if ((config instanceof Collection) && ((Collection) config).isEmpty()) {
            return false;
        }
        Iterator it = config.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((SemanticsPropertyKey) ((Map.Entry) it.next()).getKey()).getName(), "Password")) {
                return true;
            }
        }
        return false;
    }

    public final boolean z(SemanticsNode semanticsNode) {
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        return e.a.b(semanticsNode);
    }

    public final Rect a(LayoutInfo layoutInfo) {
        Intrinsics.checkNotNullParameter(layoutInfo, "layoutInfo");
        return c.a.a(layoutInfo);
    }

    public final Integer b(SemanticsNode semanticsNode) {
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        return f.a.a(semanticsNode);
    }

    public final sdk.pendo.io.l7.g c(SemanticsNode semanticsNode) {
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        return f.a.b(semanticsNode);
    }

    public final sdk.pendo.io.l7.a d(SemanticsNode semanticsNode) {
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        return f.a.c(semanticsNode);
    }

    public final sdk.pendo.io.l7.g e(SemanticsNode semanticsNode) {
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        return f.a.d(semanticsNode);
    }

    public final sdk.pendo.io.l7.b f(SemanticsNode semanticsNode) {
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        return f.a.e(semanticsNode);
    }

    public final sdk.pendo.io.l7.c g(SemanticsNode semanticsNode) {
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        return f.a.f(semanticsNode);
    }

    public final ContentScale h(SemanticsNode semanticsNode) {
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        return a.a.a(semanticsNode);
    }

    public final String i(SemanticsNode semanticsNode) {
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        return g.a.a(semanticsNode);
    }

    public final Integer j(SemanticsNode semanticsNode) {
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        return f.a.g(semanticsNode);
    }

    public final Alignment k(SemanticsNode semanticsNode) {
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        return a.a.b(semanticsNode);
    }

    public final Float l(SemanticsNode semanticsNode) {
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        return a.a.c(semanticsNode);
    }

    public final Integer m(SemanticsNode semanticsNode) {
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        return a.a.d(semanticsNode);
    }

    public final int[] n(SemanticsNode semanticsNode) {
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        return f.a.h(semanticsNode.getLayoutInfo());
    }

    public final TextLayoutResult o(SemanticsNode semanticsNode) {
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        return g.a.b(semanticsNode);
    }

    public final boolean p(SemanticsNode semanticsNode) {
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        try {
            List<ModifierInfo> modifierInfo = semanticsNode.getLayoutInfo().getModifierInfo();
            if ((modifierInfo instanceof Collection) && modifierInfo.isEmpty()) {
                return false;
            }
            Iterator<T> it = modifierInfo.iterator();
            while (it.hasNext()) {
                Modifier modifier = ((ModifierInfo) it.next()).getModifier();
                a aVar = a.a;
                if (aVar.d(modifier) || aVar.c(modifier)) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public final boolean q(SemanticsNode semanticsNode) {
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        return e.a.a(semanticsNode);
    }

    public final boolean r(SemanticsNode semanticsNode) {
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        return q(semanticsNode) || z(semanticsNode);
    }

    public final boolean s(SemanticsNode semanticsNode) {
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        return a(semanticsNode, 0) || b(semanticsNode.getLayoutInfo(), 0);
    }

    public final boolean t(SemanticsNode semanticsNode) {
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        Iterable<Map.Entry> config = semanticsNode.getConfig();
        if ((config instanceof Collection) && ((Collection) config).isEmpty()) {
            return false;
        }
        for (Map.Entry entry : config) {
            if (Intrinsics.areEqual(((SemanticsPropertyKey) entry.getKey()).getName(), "Text") || Intrinsics.areEqual(((SemanticsPropertyKey) entry.getKey()).getName(), "EditableText")) {
                return true;
            }
        }
        return false;
    }

    public final boolean u(SemanticsNode semanticsNode) {
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        return b(semanticsNode, 0);
    }

    public final boolean v(SemanticsNode semanticsNode) {
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        Iterable config = semanticsNode.getConfig();
        if ((config instanceof Collection) && ((Collection) config).isEmpty()) {
            return false;
        }
        Iterator it = config.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((SemanticsPropertyKey) ((Map.Entry) it.next()).getKey()).getName(), "EditableText")) {
                return true;
            }
        }
        return false;
    }

    public final boolean w(LayoutInfo layoutInfo) {
        Intrinsics.checkNotNullParameter(layoutInfo, "layoutInfo");
        return h.a.b(layoutInfo);
    }

    public final void a() {
        b.a.a();
    }

    public final sdk.pendo.io.l7.d b(TextLayoutResult textLayoutResult) {
        return g.a.b(textLayoutResult);
    }

    public final sdk.pendo.io.l7.e c(TextLayoutResult textLayoutResult) {
        return g.a.c(textLayoutResult);
    }

    public final String d(TextLayoutResult textLayoutResult) {
        return g.a.d(textLayoutResult);
    }

    public final Float e(TextLayoutResult textLayoutResult) {
        return g.a.e(textLayoutResult);
    }

    public final String f(TextLayoutResult textLayoutResult) {
        return g.a.f(textLayoutResult);
    }

    public final sdk.pendo.io.l7.b a(LayoutInfo layoutInfo, int maxDepth) {
        Intrinsics.checkNotNullParameter(layoutInfo, "layoutInfo");
        return f.a.a(layoutInfo, maxDepth);
    }

    public final String b(TextLayoutResult textLayoutResult, SemanticsNode semanticsNode) {
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        return g.a.b(textLayoutResult, semanticsNode);
    }

    public final Bitmap c(TextLayoutResult textLayoutResult, SemanticsNode semanticsNode) {
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        return g.a.c(textLayoutResult, semanticsNode);
    }

    public static /* synthetic */ sdk.pendo.io.l7.b a(d dVar, LayoutInfo layoutInfo, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 6;
        }
        return dVar.a(layoutInfo, i);
    }

    private final boolean b(LayoutInfo layoutInfo, int depth) {
        if (depth >= 6) {
            return false;
        }
        try {
            List<LayoutInfo> listQ = q(layoutInfo);
            if (!(listQ instanceof Collection) || !listQ.isEmpty()) {
                for (LayoutInfo layoutInfo2 : listQ) {
                    d dVar = a;
                    if (!dVar.w(layoutInfo2) && (dVar.v(layoutInfo2) || dVar.b(layoutInfo2, depth + 1))) {
                        return true;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    private final boolean b(SemanticsNode semanticsNode, int depth) {
        if (depth >= 6) {
            return false;
        }
        try {
            List<SemanticsNode> children = semanticsNode.getChildren();
            if (!(children instanceof Collection) || !children.isEmpty()) {
                for (SemanticsNode semanticsNode2 : children) {
                    d dVar = a;
                    if ((!dVar.x(semanticsNode2) && dVar.t(semanticsNode2)) || dVar.b(semanticsNode2, depth + 1)) {
                        return true;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public final sdk.pendo.io.l7.b a(LayoutInfo layoutInfo, long contentSize) {
        Intrinsics.checkNotNullParameter(layoutInfo, "layoutInfo");
        return f.a.a(layoutInfo, Size.m6382boximpl(contentSize));
    }

    public final Integer a(TextLayoutResult textLayoutResult) {
        return g.a.a(textLayoutResult);
    }

    public final String a(TextLayoutResult textLayoutResult, Resources appResources) {
        return g.a.a(textLayoutResult, appResources);
    }

    public final float a(TextLayoutResult textLayoutResult, SemanticsNode semanticsNode) {
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        return g.a.a(textLayoutResult, semanticsNode);
    }

    public final Bitmap a(SemanticsNode semanticsNode, Integer tintArgb, ContentScale contentScale) {
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        return b.a.a(semanticsNode, tintArgb, contentScale);
    }

    public static /* synthetic */ Bitmap a(d dVar, SemanticsNode semanticsNode, Integer num, ContentScale contentScale, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        if ((i & 4) != 0) {
            contentScale = null;
        }
        return dVar.a(semanticsNode, num, contentScale);
    }

    public final Bitmap a(LayoutInfo layoutInfo, Integer tintArgb, ContentScale contentScale) {
        Intrinsics.checkNotNullParameter(layoutInfo, "layoutInfo");
        return b.a.a(layoutInfo, tintArgb, contentScale);
    }

    public final Rect a(int nodeId) {
        return b.a.a(nodeId);
    }

    public final boolean a(SemanticsNode semanticsNode, String role) {
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        Intrinsics.checkNotNullParameter(role, "role");
        Iterable<Map.Entry> config = semanticsNode.getConfig();
        if ((config instanceof Collection) && ((Collection) config).isEmpty()) {
            return false;
        }
        for (Map.Entry entry : config) {
            if (Intrinsics.areEqual(((SemanticsPropertyKey) entry.getKey()).getName(), "Role") && Intrinsics.areEqual(String.valueOf(entry.getValue()), role)) {
                return true;
            }
        }
        return false;
    }

    private final boolean a(SemanticsNode semanticsNode, int depth) {
        if (depth >= 6) {
            return false;
        }
        try {
            List<SemanticsNode> children = semanticsNode.getChildren();
            if (!(children instanceof Collection) || !children.isEmpty()) {
                for (SemanticsNode semanticsNode2 : children) {
                    d dVar = a;
                    if ((!dVar.x(semanticsNode2) && (dVar.t(semanticsNode2) || dVar.p(semanticsNode2))) || dVar.a(semanticsNode2, depth + 1)) {
                        return true;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public final boolean a(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return g.a.a(text);
    }

    public final void a(View view) {
        b.a.a(view);
    }
}
