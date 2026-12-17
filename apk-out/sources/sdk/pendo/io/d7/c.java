package sdk.pendo.io.d7;

import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.NinePatchDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.widget.CompoundButton;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.android.material.chip.ChipDrawable;
import com.google.android.material.shape.MaterialShapeDrawable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\u0005\u001a\u0004\u0018\u00010\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\tJ\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004¨\u0006\u0011"}, d2 = {"Lsdk/pendo/io/d7/c;", "", "Landroid/widget/CompoundButton;", Promotion.ACTION_VIEW, "Landroid/graphics/drawable/Drawable;", "a", "(Landroid/widget/CompoundButton;)Landroid/graphics/drawable/Drawable;", "drawable", "", "(Landroid/graphics/drawable/Drawable;)Ljava/lang/Integer;", "", "d", "(Landroid/graphics/drawable/Drawable;)Z", "", "b", "<init>", "()V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class c {
    public static final c a = new c();

    private c() {
    }

    private static final Drawable c(Drawable drawable) {
        Object objM12054constructorimpl;
        Object objM12054constructorimpl2;
        Object objM12054constructorimpl3;
        Object objM12054constructorimpl4;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM12054constructorimpl = Result.m12054constructorimpl(drawable.getClass().getMethod("getWrappedDrawable", null));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM12054constructorimpl = Result.m12054constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m12060isFailureimpl(objM12054constructorimpl)) {
            objM12054constructorimpl = null;
        }
        Method method = (Method) objM12054constructorimpl;
        if (method != null) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                Object objInvoke = method.invoke(drawable, null);
                objM12054constructorimpl2 = Result.m12054constructorimpl(objInvoke instanceof Drawable ? (Drawable) objInvoke : null);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                objM12054constructorimpl2 = Result.m12054constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m12060isFailureimpl(objM12054constructorimpl2)) {
                objM12054constructorimpl2 = null;
            }
            Drawable drawable2 = (Drawable) objM12054constructorimpl2;
            if (drawable2 != null) {
                return drawable2;
            }
        }
        try {
            Result.Companion companion5 = Result.INSTANCE;
            Field declaredField = drawable.getClass().getDeclaredField("mDrawable");
            declaredField.setAccessible(true);
            objM12054constructorimpl3 = Result.m12054constructorimpl(declaredField);
        } catch (Throwable th3) {
            Result.Companion companion6 = Result.INSTANCE;
            objM12054constructorimpl3 = Result.m12054constructorimpl(ResultKt.createFailure(th3));
        }
        if (Result.m12060isFailureimpl(objM12054constructorimpl3)) {
            objM12054constructorimpl3 = null;
        }
        Field field = (Field) objM12054constructorimpl3;
        if (field != null) {
            try {
                Result.Companion companion7 = Result.INSTANCE;
                Object obj = field.get(drawable);
                objM12054constructorimpl4 = Result.m12054constructorimpl(obj instanceof Drawable ? (Drawable) obj : null);
            } catch (Throwable th4) {
                Result.Companion companion8 = Result.INSTANCE;
                objM12054constructorimpl4 = Result.m12054constructorimpl(ResultKt.createFailure(th4));
            }
            if (Result.m12060isFailureimpl(objM12054constructorimpl4)) {
                objM12054constructorimpl4 = null;
            }
            Drawable drawable3 = (Drawable) objM12054constructorimpl4;
            if (drawable3 != null) {
                return drawable3;
            }
        }
        return null;
    }

    public final Drawable a(CompoundButton view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return view.getButtonDrawable();
    }

    public final List<Drawable> b(Drawable drawable) {
        if (drawable == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList(4);
        a(arrayList, drawable);
        return arrayList;
    }

    public final boolean d(Drawable drawable) {
        if (drawable == null) {
            return false;
        }
        List<Drawable> listB = b(drawable);
        if (!(listB instanceof Collection) || !listB.isEmpty()) {
            for (Drawable drawable2 : listB) {
                if (((drawable2 instanceof BitmapDrawable) && ((BitmapDrawable) drawable2).getBitmap() != null) || (drawable2 instanceof NinePatchDrawable)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final Integer a(Drawable drawable) {
        int color;
        if (drawable == null) {
            return null;
        }
        for (Drawable drawable2 : b(drawable)) {
            if (drawable2 instanceof ColorDrawable) {
                color = ((ColorDrawable) drawable2).getColor();
            } else if (drawable2 instanceof GradientDrawable) {
                GradientDrawable gradientDrawable = (GradientDrawable) drawable2;
                ColorStateList color2 = gradientDrawable.getColor();
                if (color2 != null) {
                    color = color2.getDefaultColor();
                } else {
                    int[] colors = gradientDrawable.getColors();
                    if (colors == null) {
                        continue;
                    } else if (!(colors.length == 0)) {
                        color = colors[colors.length / 2];
                    }
                }
            } else if (drawable2 instanceof ChipDrawable) {
                color = ((ChipDrawable) drawable2).getResolvedTintColor();
            } else if (drawable2 instanceof MaterialShapeDrawable) {
                color = ((MaterialShapeDrawable) drawable2).getResolvedTintColor();
            } else if (drawable2 instanceof ShapeDrawable) {
                Paint paint = ((ShapeDrawable) drawable2).getPaint();
                if (paint.getStyle() == Paint.Style.FILL) {
                    color = paint.getColor();
                }
            } else {
                continue;
            }
            return Integer.valueOf(color);
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0061, code lost:
    
        if (r0 != null) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0070, code lost:
    
        if (r0 != null) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007e, code lost:
    
        if (r0 != null) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x008c, code lost:
    
        if (r0 != null) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a1, code lost:
    
        if (r0 != null) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00d0, code lost:
    
        if (r0 != r7) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00d2, code lost:
    
        a(r6, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00d5, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void a(java.util.ArrayList<android.graphics.drawable.Drawable> r6, android.graphics.drawable.Drawable r7) {
        /*
            Method dump skipped, instruction units count: 218
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sdk.pendo.io.d7.c.a(java.util.ArrayList, android.graphics.drawable.Drawable):void");
    }
}
