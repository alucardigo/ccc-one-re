package sdk.pendo.io.f7;

import android.content.res.Resources;
import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.GraphicsLayerScopeKt;
import androidx.compose.ui.layout.LayoutInfo;
import androidx.compose.ui.layout.ModifierInfo;
import androidx.compose.ui.platform.InspectableValue;
import androidx.compose.ui.platform.ValueElement;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DensityKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import io.ktor.http.ContentDisposition;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.ULong;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import sdk.pendo.io.logging.PendoLogger;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\bF\u0010GJ\u0017\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u0005\u0010\tJ\u0017\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u0006J\u0019\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0003\u001a\u00020\u0002J\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0003\u001a\u00020\u0002J\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0003\u001a\u00020\u0002J\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0005\u001a\u0004\u0018\u00010\u00112\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0000ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0005\u0010\u0016J#\u0010\u0005\u001a\u0004\u0018\u00010\u00112\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0017\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0018J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u0005\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001e\u001a\u00020\u001dH\u0000¢\u0006\u0004\b\u0005\u0010\u001fJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010!2\u0006\u0010 \u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u000f\u0010\"J\u0010\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010\u0003\u001a\u00020\u0002J\u0019\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u0004\u0018\u00010#2\u0006\u0010\u0003\u001a\u00020\u0002J\u0019\u0010&\u001a\u0004\u0018\u00010#2\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b&\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u001c\u001a\u00020\u0001H\u0002J-\u0010\u0005\u001a\u00020\u00112\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020\u00142\u0006\u0010+\u001a\u00020*H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0005\u0010,J\u0010\u0010\u0012\u001a\u00020-2\u0006\u0010\u001c\u001a\u00020\u0001H\u0002J\u0010\u0010\f\u001a\u00020-2\u0006\u0010\u001c\u001a\u00020\u0001H\u0002J\u0019\u0010$\u001a\u0004\u0018\u00010\u00042\u0006\u0010.\u001a\u00020\u0001H\u0002¢\u0006\u0004\b$\u0010/J\u001c\u0010\u0005\u001a\u0004\u0018\u00010#2\b\u0010.\u001a\u0004\u0018\u00010\u00012\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u001a\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010.\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u001a\u0010\u000f\u001a\u0004\u0018\u00010#2\u0006\u0010.\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u001a\u0010&\u001a\u0004\u0018\u00010#2\u0006\u0010.\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0019\u00100\u001a\u0004\u0018\u00010!2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b0\u00101J\u0019\u00102\u001a\u0004\u0018\u00010!2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b2\u00101J+\u0010\u0005\u001a\u0004\u0018\u00010!2\u0006\u00103\u001a\u00020!2\b\u00104\u001a\u0004\u0018\u00010!2\u0006\u00105\u001a\u00020-H\u0002¢\u0006\u0004\b\u0005\u00106J!\u0010\u0005\u001a\u00020!2\u0006\u00103\u001a\u00020!2\b\u00104\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b\u0005\u00107J/\u0010\u0005\u001a\u0004\u0018\u00010!2\b\u00103\u001a\u0004\u0018\u00010!2\b\u00108\u001a\u0004\u0018\u00010!2\b\u0010\u001a\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b\u0005\u00109J*\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020=\u0018\u00010:2\n\u0010;\u001a\u0006\u0012\u0002\b\u00030:2\f\u0010<\u001a\b\u0012\u0002\b\u0003\u0018\u00010:H\u0002J\u001b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u0005\u0010/J*\u0010$\u001a\b\u0012\u0002\b\u0003\u0018\u00010:2\n\u0010?\u001a\u0006\u0012\u0002\b\u00030>2\u0006\u0010@\u001a\u00020\u00012\u0006\u0010A\u001a\u00020\u001dH\u0002J-\u0010\u000f\u001a\u0004\u0018\u00010B2\n\u0010?\u001a\u0006\u0012\u0002\b\u00030>2\u0006\u0010@\u001a\u00020\u00012\u0006\u0010A\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u000f\u0010CJ-\u0010\u0005\u001a\u0004\u0018\u00010!2\n\u0010?\u001a\u0006\u0012\u0002\b\u00030>2\u0006\u0010@\u001a\u00020\u00012\u0006\u0010A\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u0005\u0010DJ\u0010\u0010\u0005\u001a\u00020!2\u0006\u0010E\u001a\u00020BH\u0002J\u0010\u0010$\u001a\u00020!2\u0006\u0010E\u001a\u00020BH\u0002\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006H"}, d2 = {"Lsdk/pendo/io/f7/f;", "", "Landroidx/compose/ui/semantics/SemanticsNode;", "semanticsNode", "", "a", "(Landroidx/compose/ui/semantics/SemanticsNode;)Ljava/lang/Integer;", "Landroidx/compose/ui/layout/LayoutInfo;", "layoutInfo", "(Landroidx/compose/ui/layout/LayoutInfo;)Ljava/lang/Integer;", "g", "Lsdk/pendo/io/l7/c;", "f", "(Landroidx/compose/ui/layout/LayoutInfo;)Lsdk/pendo/io/l7/c;", "Lsdk/pendo/io/l7/a;", "c", "(Landroidx/compose/ui/layout/LayoutInfo;)Lsdk/pendo/io/l7/a;", "Lsdk/pendo/io/l7/b;", "e", "(Landroidx/compose/ui/layout/LayoutInfo;)Lsdk/pendo/io/l7/b;", "Landroidx/compose/ui/geometry/Size;", "contentSize", "(Landroidx/compose/ui/layout/LayoutInfo;Landroidx/compose/ui/geometry/Size;)Lsdk/pendo/io/l7/b;", "maxDepth", "(Landroidx/compose/ui/layout/LayoutInfo;I)Lsdk/pendo/io/l7/b;", "", "h", "(Landroidx/compose/ui/layout/LayoutInfo;)[I", "modifier", "", "propertyName", "(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;", "dp", "", "(Ljava/lang/Object;)Ljava/lang/Float;", "Lsdk/pendo/io/l7/g;", "b", "(Landroidx/compose/ui/layout/LayoutInfo;)Lsdk/pendo/io/l7/g;", "d", "Landroidx/compose/foundation/shape/CornerBasedShape;", "shape", ContentDisposition.Parameters.Size, "Landroidx/compose/ui/unit/Density;", "density", "(Landroidx/compose/foundation/shape/CornerBasedShape;JLandroidx/compose/ui/unit/Density;)Lsdk/pendo/io/l7/b;", "", "brush", "(Ljava/lang/Object;)Ljava/lang/Integer;", "j", "(Landroidx/compose/ui/layout/LayoutInfo;)Ljava/lang/Float;", "i", "raw", "dim", "halve", "(FLjava/lang/Float;Z)Ljava/lang/Float;", "(FLjava/lang/Float;)F", "w", "(Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;)Ljava/lang/Float;", "", "colors", "positions", "Lsdk/pendo/io/l7/g$a;", "Ljava/lang/Class;", "cls", TypedValues.AttributesType.S_TARGET, "name", "", "(Ljava/lang/Class;Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Long;", "(Ljava/lang/Class;Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Float;", "packed", "<init>", "()V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class f {
    public static final f a = new f();

    private f() {
    }

    private final Integer a(Object c) {
        long jM6583constructorimpl;
        if (c == null) {
            return null;
        }
        if (c instanceof Color) {
            jM6583constructorimpl = ((Color) c).m6597unboximpl();
        } else {
            if (!(c instanceof Long)) {
                return null;
            }
            jM6583constructorimpl = Color.m6583constructorimpl(ULong.m12234constructorimpl(((Number) c).longValue()));
        }
        return Integer.valueOf(ColorKt.m6641toArgb8_81llA(jM6583constructorimpl));
    }

    private final Float i(LayoutInfo layoutInfo) {
        Object objM12054constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            Float fValueOf = Float.valueOf(layoutInfo.getHeight());
            if (fValueOf.floatValue() <= 0.0f) {
                fValueOf = null;
            }
            objM12054constructorimpl = Result.m12054constructorimpl(fValueOf);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM12054constructorimpl = Result.m12054constructorimpl(ResultKt.createFailure(th));
        }
        return (Float) (Result.m12060isFailureimpl(objM12054constructorimpl) ? null : objM12054constructorimpl);
    }

    private final Float j(LayoutInfo layoutInfo) {
        Object objM12054constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            Float fValueOf = Float.valueOf(layoutInfo.getWidth());
            if (fValueOf.floatValue() <= 0.0f) {
                fValueOf = null;
            }
            objM12054constructorimpl = Result.m12054constructorimpl(fValueOf);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM12054constructorimpl = Result.m12054constructorimpl(ResultKt.createFailure(th));
        }
        return (Float) (Result.m12060isFailureimpl(objM12054constructorimpl) ? null : objM12054constructorimpl);
    }

    public final sdk.pendo.io.l7.g b(SemanticsNode semanticsNode) {
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        return b(semanticsNode.getLayoutInfo());
    }

    public final sdk.pendo.io.l7.a c(SemanticsNode semanticsNode) {
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        return c(semanticsNode.getLayoutInfo());
    }

    public final sdk.pendo.io.l7.g d(SemanticsNode semanticsNode) {
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        return d(semanticsNode.getLayoutInfo());
    }

    public final sdk.pendo.io.l7.b e(SemanticsNode semanticsNode) {
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        return e(semanticsNode.getLayoutInfo());
    }

    public final sdk.pendo.io.l7.c f(SemanticsNode semanticsNode) {
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        return f(semanticsNode.getLayoutInfo());
    }

    public final Integer g(SemanticsNode semanticsNode) {
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        return g(semanticsNode.getLayoutInfo());
    }

    public final int[] h(LayoutInfo layoutInfo) {
        float f;
        float fFloatValue;
        float fFloatValue2;
        float fFloatValue3;
        float fFloatValue4;
        Float fC;
        float f2;
        Intrinsics.checkNotNullParameter(layoutInfo, "layoutInfo");
        try {
            float f3 = Resources.getSystem().getDisplayMetrics().density;
            Iterator<ModifierInfo> it = layoutInfo.getModifierInfo().iterator();
            while (it.hasNext()) {
                Modifier modifier = it.next().getModifier();
                if (f(modifier)) {
                    if (modifier instanceof InspectableValue) {
                        fFloatValue = 0.0f;
                        fFloatValue2 = 0.0f;
                        fFloatValue3 = 0.0f;
                        fFloatValue4 = 0.0f;
                        for (ValueElement valueElement : ((InspectableValue) modifier).getInspectableElements()) {
                            Object value = valueElement.getValue();
                            if (value == null || (fC = c(value)) == null) {
                                f2 = f3;
                            } else {
                                float fFloatValue5 = fC.floatValue();
                                String name = valueElement.getName();
                                int iHashCode = name.hashCode();
                                f2 = f3;
                                if (iHashCode != -1383228885) {
                                    if (iHashCode != 100571) {
                                        if (iHashCode != 115029) {
                                            if (iHashCode == 109757538 && name.equals("start")) {
                                                fFloatValue = fFloatValue5;
                                            }
                                        } else if (name.equals("top")) {
                                            fFloatValue2 = fFloatValue5;
                                        }
                                    } else if (name.equals("end")) {
                                        fFloatValue3 = fFloatValue5;
                                    }
                                } else if (name.equals("bottom")) {
                                    fFloatValue4 = fFloatValue5;
                                }
                            }
                            f3 = f2;
                        }
                        f = 0.0f;
                    } else {
                        f = 0.0f;
                        fFloatValue = 0.0f;
                        fFloatValue2 = 0.0f;
                        fFloatValue3 = 0.0f;
                        fFloatValue4 = 0.0f;
                    }
                    float f4 = f3;
                    if (fFloatValue == f && fFloatValue2 == f && fFloatValue3 == f && fFloatValue4 == f) {
                        Object objA = a(modifier, "start");
                        if (objA == null) {
                            objA = Float.valueOf(f);
                        }
                        Float fC2 = c(objA);
                        fFloatValue = fC2 != null ? fC2.floatValue() : f;
                        Object objA2 = a(modifier, "top");
                        if (objA2 == null) {
                            objA2 = Float.valueOf(f);
                        }
                        Float fC3 = c(objA2);
                        fFloatValue2 = fC3 != null ? fC3.floatValue() : f;
                        Object objA3 = a(modifier, "end");
                        if (objA3 == null) {
                            objA3 = Float.valueOf(f);
                        }
                        Float fC4 = c(objA3);
                        fFloatValue3 = fC4 != null ? fC4.floatValue() : f;
                        Object objA4 = a(modifier, "bottom");
                        if (objA4 == null) {
                            objA4 = Float.valueOf(f);
                        }
                        Float fC5 = c(objA4);
                        fFloatValue4 = fC5 != null ? fC5.floatValue() : f;
                    }
                    if (fFloatValue <= f && fFloatValue2 <= f && fFloatValue3 <= f && fFloatValue4 <= f) {
                        f3 = f4;
                    }
                    return new int[]{MathKt.roundToInt(fFloatValue * f4), MathKt.roundToInt(fFloatValue2 * f4), MathKt.roundToInt(fFloatValue3 * f4), MathKt.roundToInt(fFloatValue4 * f4)};
                }
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    private final sdk.pendo.io.l7.g a(Object brush, LayoutInfo layoutInfo) {
        if (brush == null) {
            return null;
        }
        String simpleName = brush.getClass().getSimpleName();
        int iHashCode = simpleName.hashCode();
        if (iHashCode != -1918582379) {
            if (iHashCode != -295301604) {
                if (iHashCode == -238615921 && simpleName.equals("RadialGradient")) {
                    return c(brush, layoutInfo);
                }
            } else if (simpleName.equals("SweepGradient")) {
                return d(brush, layoutInfo);
            }
        } else if (simpleName.equals("LinearGradient")) {
            return b(brush, layoutInfo);
        }
        return null;
    }

    public final sdk.pendo.io.l7.g b(LayoutInfo layoutInfo) {
        Object objA;
        sdk.pendo.io.l7.g gVarA;
        Intrinsics.checkNotNullParameter(layoutInfo, "layoutInfo");
        try {
            Iterator<ModifierInfo> it = layoutInfo.getModifierInfo().iterator();
            while (it.hasNext()) {
                Modifier modifier = it.next().getModifier();
                String name = modifier.getClass().getName();
                Intrinsics.checkNotNull(name);
                if (StringsKt.contains((CharSequence) name, (CharSequence) "Background", true) && (objA = a(modifier, "brush")) != null && (gVarA = a(objA, layoutInfo)) != null) {
                    return gVarA;
                }
            }
            return null;
        } catch (Exception e) {
            PendoLogger.d(e, "extractBackgroundGradient", new Object[0]);
            return null;
        }
    }

    public final sdk.pendo.io.l7.a c(LayoutInfo layoutInfo) {
        Integer numB;
        Intrinsics.checkNotNullParameter(layoutInfo, "layoutInfo");
        try {
            Iterator<ModifierInfo> it = layoutInfo.getModifierInfo().iterator();
            while (it.hasNext()) {
                Modifier modifier = it.next().getModifier();
                if (e(modifier)) {
                    Object objA = a(modifier, TypedValues.Custom.S_COLOR);
                    if ((objA instanceof Color) && !Intrinsics.areEqual(objA, Color.m6577boximpl(Color.INSTANCE.m6623getUnspecified0d7_KjU()))) {
                        return new sdk.pendo.io.l7.a(ColorKt.m6641toArgb8_81llA(((Color) objA).m6597unboximpl()));
                    }
                    Object objA2 = a(modifier, "brush");
                    if (objA2 != null && (numB = b(objA2)) != null) {
                        return new sdk.pendo.io.l7.a(numB.intValue());
                    }
                }
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public final sdk.pendo.io.l7.g d(LayoutInfo layoutInfo) {
        Object objA;
        sdk.pendo.io.l7.g gVarA;
        Intrinsics.checkNotNullParameter(layoutInfo, "layoutInfo");
        try {
            Iterator<ModifierInfo> it = layoutInfo.getModifierInfo().iterator();
            while (it.hasNext()) {
                Modifier modifier = it.next().getModifier();
                if (e(modifier) && (objA = a(modifier, "brush")) != null && (gVarA = a(objA, layoutInfo)) != null) {
                    return gVarA;
                }
            }
            return null;
        } catch (Exception e) {
            PendoLogger.d(e, "extractBorderGradient", new Object[0]);
            return null;
        }
    }

    public final sdk.pendo.io.l7.b e(LayoutInfo layoutInfo) {
        Intrinsics.checkNotNullParameter(layoutInfo, "layoutInfo");
        return a(layoutInfo, (Size) null);
    }

    public final sdk.pendo.io.l7.c f(LayoutInfo layoutInfo) {
        Object objA;
        Float fC;
        Intrinsics.checkNotNullParameter(layoutInfo, "layoutInfo");
        try {
            float f = Resources.getSystem().getDisplayMetrics().density;
            Iterator<ModifierInfo> it = layoutInfo.getModifierInfo().iterator();
            while (it.hasNext()) {
                Modifier modifier = it.next().getModifier();
                if (e(modifier) && (objA = a(modifier, "width")) != null && (fC = c(objA)) != null && fC.floatValue() > 0.0f) {
                    return new sdk.pendo.io.l7.c(fC.floatValue() * f);
                }
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public final Integer g(LayoutInfo layoutInfo) {
        Field field;
        Object value;
        Float fC;
        Intrinsics.checkNotNullParameter(layoutInfo, "layoutInfo");
        try {
            float f = Resources.getSystem().getDisplayMetrics().density;
            Iterator<ModifierInfo> it = layoutInfo.getModifierInfo().iterator();
            while (it.hasNext()) {
                Modifier modifier = it.next().getModifier();
                if (modifier instanceof InspectableValue) {
                    for (ValueElement valueElement : ((InspectableValue) modifier).getInspectableElements()) {
                        if (Intrinsics.areEqual(valueElement.getName(), "elevation") && (value = valueElement.getValue()) != null && (fC = c(value)) != null && fC.floatValue() > 0.0f) {
                            return Integer.valueOf((int) (fC.floatValue() * f));
                        }
                    }
                }
                String name = modifier.getClass().getName();
                Intrinsics.checkNotNull(name);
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
                        if (Intrinsics.areEqual(field.getName(), "layerBlock") || Intrinsics.areEqual(field.getName(), "block")) {
                            break;
                            break;
                        }
                        i++;
                    }
                    if (field != null) {
                        field.setAccessible(true);
                        Object obj = field.get(modifier);
                        Function1 function1 = TypeIntrinsics.isFunctionOfArity(obj, 1) ? (Function1) obj : null;
                        if (function1 != null) {
                            GraphicsLayerScope GraphicsLayerScope = GraphicsLayerScopeKt.GraphicsLayerScope();
                            function1.invoke(GraphicsLayerScope);
                            if (GraphicsLayerScope.getShadowElevation() > 0.0f) {
                                return Integer.valueOf((int) GraphicsLayerScope.getShadowElevation());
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
        return null;
    }

    private final List<sdk.pendo.io.l7.g.a> a(List<?> colors, List<?> positions) {
        if (colors.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = colors.iterator();
        while (it.hasNext()) {
            Integer numA = a(it.next());
            if (numA != null) {
                arrayList.add(numA);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        int i = 0;
        for (Object obj : arrayList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            int iIntValue = ((Number) obj).intValue();
            Object orNull = positions != null ? CollectionsKt.getOrNull(positions, i) : null;
            Number number = orNull instanceof Number ? (Number) orNull : null;
            arrayList2.add(new sdk.pendo.io.l7.g.a(iIntValue, number != null ? Float.valueOf(number.floatValue()) : null));
            i = i2;
        }
        return arrayList2;
    }

    private final Integer b(Object brush) {
        Field field;
        try {
            Field[] declaredFields = brush.getClass().getDeclaredFields();
            Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
            int length = declaredFields.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    field = null;
                    break;
                }
                field = declaredFields[i];
                if (Intrinsics.areEqual(field.getName(), "value")) {
                    break;
                }
                i++;
            }
            if (field == null) {
                return null;
            }
            field.setAccessible(true);
            Object obj = field.get(brush);
            if (!(obj instanceof Color) || Intrinsics.areEqual(obj, Color.m6577boximpl(Color.INSTANCE.m6623getUnspecified0d7_KjU()))) {
                return null;
            }
            return Integer.valueOf(ColorKt.m6641toArgb8_81llA(((Color) obj).m6597unboximpl()));
        } catch (Exception unused) {
            return null;
        }
    }

    private final Object d(Object modifier) {
        Field field;
        if (modifier instanceof InspectableValue) {
            for (ValueElement valueElement : ((InspectableValue) modifier).getInspectableElements()) {
                if (Intrinsics.areEqual(valueElement.getName(), "shape")) {
                    return valueElement.getValue();
                }
            }
        }
        try {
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
                if (Intrinsics.areEqual(field.getName(), "shape")) {
                    break;
                }
                i++;
            }
            if (field == null) {
                return null;
            }
            field.setAccessible(true);
            return field.get(modifier);
        } catch (Exception unused) {
            return null;
        }
    }

    private final boolean e(Object modifier) {
        String name = modifier.getClass().getName();
        Intrinsics.checkNotNull(name);
        return StringsKt.contains((CharSequence) name, (CharSequence) "Border", true) && !StringsKt.contains((CharSequence) name, (CharSequence) "Radius", true);
    }

    private final boolean f(Object modifier) {
        String name = modifier.getClass().getName();
        Intrinsics.checkNotNull(name);
        return StringsKt.contains((CharSequence) name, (CharSequence) "Padding", true) && !StringsKt.contains((CharSequence) name, (CharSequence) "Values", true);
    }

    public final Float c(Object dp) {
        Field field;
        Intrinsics.checkNotNullParameter(dp, "dp");
        if (dp instanceof Float) {
            return (Float) dp;
        }
        try {
            Field[] declaredFields = dp.getClass().getDeclaredFields();
            Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
            int length = declaredFields.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    field = null;
                    break;
                }
                field = declaredFields[i];
                if (Intrinsics.areEqual(field.getName(), "value")) {
                    break;
                }
                i++;
            }
            if (field != null) {
                field.setAccessible(true);
                Object obj = field.get(dp);
                if (obj instanceof Float) {
                    return (Float) obj;
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    private final sdk.pendo.io.l7.b a(CornerBasedShape shape, long size, Density density) {
        return new sdk.pendo.io.l7.b(shape.getTopStart().mo2343toPxTmRCtEA(size, density), shape.getTopEnd().mo2343toPxTmRCtEA(size, density), shape.getBottomEnd().mo2343toPxTmRCtEA(size, density), shape.getBottomStart().mo2343toPxTmRCtEA(size, density));
    }

    private final sdk.pendo.io.l7.g b(Object brush, LayoutInfo layoutInfo) {
        Object objM12054constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            Class<?> cls = brush.getClass();
            List<?> listB = b(cls, brush, "colors");
            if (listB == null) {
                return null;
            }
            List<?> listB2 = b(cls, brush, "stops");
            Long lC = c(cls, brush, "start");
            if (lC != null) {
                long jLongValue = lC.longValue();
                Long lC2 = c(cls, brush, "end");
                if (lC2 != null) {
                    long jLongValue2 = lC2.longValue();
                    Float fJ = j(layoutInfo);
                    Float fI = i(layoutInfo);
                    float fA = a(a(jLongValue), fJ);
                    float fA2 = a(b(jLongValue), fI);
                    float fA3 = a(a(jLongValue2), fJ);
                    float fA4 = a(b(jLongValue2), fI);
                    sdk.pendo.io.l7.g.b bVar = sdk.pendo.io.l7.g.b.LINEAR;
                    List<sdk.pendo.io.l7.g.a> listA = a(listB, listB2);
                    if (listA == null) {
                        return null;
                    }
                    objM12054constructorimpl = Result.m12054constructorimpl(new sdk.pendo.io.l7.g(bVar, listA, Float.valueOf(fA), Float.valueOf(fA2), Float.valueOf(fA3), Float.valueOf(fA4), null, null, null, fJ, fI, 448, null));
                }
            }
            return null;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM12054constructorimpl = Result.m12054constructorimpl(ResultKt.createFailure(th));
        }
        return (sdk.pendo.io.l7.g) (Result.m12060isFailureimpl(objM12054constructorimpl) ? null : objM12054constructorimpl);
    }

    private final Long c(Class<?> cls, Object target, String name) throws IllegalAccessException {
        Field field;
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
            if (Intrinsics.areEqual(field.getName(), name)) {
                break;
            }
            i++;
        }
        if (field == null) {
            return null;
        }
        field.setAccessible(true);
        Object obj = field.get(target);
        if (obj instanceof Long) {
            return (Long) obj;
        }
        return null;
    }

    private final sdk.pendo.io.l7.g d(Object brush, LayoutInfo layoutInfo) {
        Object objM12054constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            Class<?> cls = brush.getClass();
            List<?> listB = b(cls, brush, "colors");
            if (listB == null) {
                return null;
            }
            List<?> listB2 = b(cls, brush, "stops");
            Long lC = c(cls, brush, "center");
            if (lC == null) {
                return null;
            }
            long jLongValue = lC.longValue();
            Float fJ = j(layoutInfo);
            Float fI = i(layoutInfo);
            sdk.pendo.io.l7.g.b bVar = sdk.pendo.io.l7.g.b.SWEEP;
            List<sdk.pendo.io.l7.g.a> listA = a(listB, listB2);
            if (listA == null) {
                return null;
            }
            objM12054constructorimpl = Result.m12054constructorimpl(new sdk.pendo.io.l7.g(bVar, listA, null, null, null, null, a(a(jLongValue), fJ, true), a(b(jLongValue), fI, true), null, null, null, 1852, null));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM12054constructorimpl = Result.m12054constructorimpl(ResultKt.createFailure(th));
        }
        return (sdk.pendo.io.l7.g) (Result.m12060isFailureimpl(objM12054constructorimpl) ? null : objM12054constructorimpl);
    }

    private final List<?> b(Class<?> cls, Object target, String name) throws IllegalAccessException {
        Field field;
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
            if (Intrinsics.areEqual(field.getName(), name)) {
                break;
            }
            i++;
        }
        if (field == null) {
            return null;
        }
        field.setAccessible(true);
        Object obj = field.get(target);
        if (obj instanceof List) {
            return (List) obj;
        }
        return null;
    }

    private final sdk.pendo.io.l7.g c(Object brush, LayoutInfo layoutInfo) {
        Object objM12054constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            Class<?> cls = brush.getClass();
            List<?> listB = b(cls, brush, "colors");
            if (listB == null) {
                return null;
            }
            List<?> listB2 = b(cls, brush, "stops");
            Long lC = c(cls, brush, "center");
            if (lC == null) {
                return null;
            }
            long jLongValue = lC.longValue();
            Float fA = a(cls, brush, "radius");
            Float fJ = j(layoutInfo);
            Float fI = i(layoutInfo);
            sdk.pendo.io.l7.g.b bVar = sdk.pendo.io.l7.g.b.RADIAL;
            List<sdk.pendo.io.l7.g.a> listA = a(listB, listB2);
            if (listA == null) {
                return null;
            }
            objM12054constructorimpl = Result.m12054constructorimpl(new sdk.pendo.io.l7.g(bVar, listA, null, null, null, null, a(a(jLongValue), fJ, true), a(b(jLongValue), fI, true), a(fA, fJ, fI), null, null, 1596, null));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM12054constructorimpl = Result.m12054constructorimpl(ResultKt.createFailure(th));
        }
        return (sdk.pendo.io.l7.g) (Result.m12060isFailureimpl(objM12054constructorimpl) ? null : objM12054constructorimpl);
    }

    public final sdk.pendo.io.l7.b a(LayoutInfo layoutInfo, int maxDepth) {
        Intrinsics.checkNotNullParameter(layoutInfo, "layoutInfo");
        LayoutInfo parentInfo = layoutInfo.getParentInfo();
        for (int i = 0; parentInfo != null && i < maxDepth; i++) {
            sdk.pendo.io.l7.b bVarE = e(parentInfo);
            if (bVarE != null) {
                return bVarE;
            }
            parentInfo = parentInfo.getParentInfo();
        }
        return null;
    }

    private final float b(long packed) {
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        return Float.intBitsToFloat((int) (packed & 4294967295L));
    }

    public final Integer a(SemanticsNode semanticsNode) {
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        return a(semanticsNode.getLayoutInfo());
    }

    public final Integer a(LayoutInfo layoutInfo) {
        Field field;
        Intrinsics.checkNotNullParameter(layoutInfo, "layoutInfo");
        try {
            Iterator<ModifierInfo> it = layoutInfo.getModifierInfo().iterator();
            while (it.hasNext()) {
                Modifier modifier = it.next().getModifier();
                String name = modifier.getClass().getName();
                Intrinsics.checkNotNull(name);
                if (StringsKt.contains((CharSequence) name, (CharSequence) "Background", true)) {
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
                        if (Intrinsics.areEqual(field.getName(), TypedValues.Custom.S_COLOR) || Intrinsics.areEqual(field.getName(), "color$delegate")) {
                            break;
                            break;
                        }
                        i++;
                    }
                    if (field != null) {
                        field.setAccessible(true);
                        Object obj = field.get(modifier);
                        if (obj instanceof Long) {
                            long jM6583constructorimpl = Color.m6583constructorimpl(ULong.m12234constructorimpl(((Number) obj).longValue()));
                            if (!Color.m6588equalsimpl0(jM6583constructorimpl, Color.INSTANCE.m6623getUnspecified0d7_KjU())) {
                                return Integer.valueOf(ColorKt.m6641toArgb8_81llA(jM6583constructorimpl));
                            }
                        } else {
                            continue;
                        }
                    } else {
                        continue;
                    }
                }
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public final sdk.pendo.io.l7.b a(LayoutInfo layoutInfo, Size contentSize) {
        long jM6385constructorimpl;
        Intrinsics.checkNotNullParameter(layoutInfo, "layoutInfo");
        try {
            Density densityDensity$default = DensityKt.Density$default(Resources.getSystem().getDisplayMetrics().density, 0.0f, 2, null);
            if (contentSize != null) {
                jM6385constructorimpl = contentSize.m6399unboximpl();
            } else {
                jM6385constructorimpl = Size.m6385constructorimpl((((long) Float.floatToRawIntBits(layoutInfo.getWidth())) << 32) | (((long) Float.floatToRawIntBits(layoutInfo.getHeight())) & 4294967295L));
            }
            Iterator<ModifierInfo> it = layoutInfo.getModifierInfo().iterator();
            while (it.hasNext()) {
                Object objD = d(it.next().getModifier());
                if (objD instanceof CornerBasedShape) {
                    return a((CornerBasedShape) objD, jM6385constructorimpl, densityDensity$default);
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public final Object a(Object modifier, String propertyName) {
        Field field;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(propertyName, "propertyName");
        if (modifier instanceof InspectableValue) {
            for (ValueElement valueElement : ((InspectableValue) modifier).getInspectableElements()) {
                if (Intrinsics.areEqual(valueElement.getName(), propertyName)) {
                    return valueElement.getValue();
                }
            }
        }
        try {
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
                if (Intrinsics.areEqual(field.getName(), propertyName)) {
                    break;
                }
                i++;
            }
            if (field == null) {
                return null;
            }
            field.setAccessible(true);
            return field.get(modifier);
        } catch (Exception unused) {
            return null;
        }
    }

    private final Float a(Class<?> cls, Object target, String name) throws IllegalAccessException {
        Field field;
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
            if (Intrinsics.areEqual(field.getName(), name)) {
                break;
            }
            i++;
        }
        if (field == null) {
            return null;
        }
        field.setAccessible(true);
        Object obj = field.get(target);
        if (obj instanceof Float) {
            return (Float) obj;
        }
        return null;
    }

    private final Float a(float raw, Float dim, boolean halve) {
        if (!Float.isNaN(raw) && !Float.isInfinite(raw)) {
            return Float.valueOf(raw);
        }
        if (dim == null) {
            return null;
        }
        if (!Float.isNaN(raw)) {
            return dim;
        }
        float fFloatValue = dim.floatValue();
        if (halve) {
            fFloatValue /= 2.0f;
        }
        return Float.valueOf(fFloatValue);
    }

    private final float a(float raw, Float dim) {
        if (Float.isNaN(raw)) {
            return 0.0f;
        }
        if (!Float.isInfinite(raw)) {
            return raw;
        }
        if (dim != null) {
            return dim.floatValue();
        }
        return 0.0f;
    }

    private final Float a(Float raw, Float w, Float h) {
        if (raw == null || Float.isNaN(raw.floatValue())) {
            return null;
        }
        if (!Float.isInfinite(raw.floatValue())) {
            if (raw.floatValue() <= 0.0f) {
                return null;
            }
            return raw;
        }
        if (w == null || h == null) {
            return null;
        }
        return Float.valueOf(Math.min(w.floatValue(), h.floatValue()) / 2.0f);
    }

    private final float a(long packed) {
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        return Float.intBitsToFloat((int) (packed >> 32));
    }
}
