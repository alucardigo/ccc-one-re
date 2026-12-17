package sdk.pendo.io.h7;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.CheckBox;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.android.material.checkbox.MaterialCheckBox;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import sdk.pendo.io.l7.s;
import sdk.pendo.io.n7.v;
import sdk.pendo.io.n7.w;
import sdk.pendo.io.n7.y;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u000b\u0010\fJ(\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\r"}, d2 = {"Lsdk/pendo/io/h7/b;", "Lsdk/pendo/io/h7/h;", "Landroid/widget/CheckBox;", "", "id", Promotion.ACTION_VIEW, "zIndex", "Lsdk/pendo/io/l7/s;", "privacy", "Lsdk/pendo/io/n7/w;", "a", "<init>", "()V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class b implements h<CheckBox> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v18, types: [T, sdk.pendo.io.n7.d, sdk.pendo.io.n7.w] */
    /* JADX WARN: Type inference failed for: r3v13, types: [T, sdk.pendo.io.n7.d, sdk.pendo.io.n7.w] */
    @Override // sdk.pendo.io.h7.h
    public w a(int id, CheckBox view, int zIndex, s privacy) {
        sdk.pendo.io.i7.a aVar;
        int paddingEnd;
        Drawable buttonIconDrawable;
        Bitmap bitmapA;
        Bitmap bitmapA2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(privacy, "privacy");
        boolean z = view.getLayoutDirection() == 1;
        Rect rectB = sdk.pendo.io.d7.n.a.b((View) view);
        sdk.pendo.io.i7.a aVar2 = sdk.pendo.io.i7.a.a;
        int i = id + 1;
        sdk.pendo.io.n7.d dVarA = sdk.pendo.io.i7.a.a(aVar2, i, zIndex, rectB, view, (String) null, (Integer) null, 48, (Object) null);
        dVarA.c(view.getGravity());
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Drawable drawableA = sdk.pendo.io.d7.c.a.a(view);
        if (drawableA != null && (bitmapA2 = sdk.pendo.io.d7.f.a.a(drawableA.getCurrent(), privacy.d(), "CheckBoxDrawable")) != null) {
            ?? dVar = new sdk.pendo.io.n7.d(id + 2, zIndex, "CheckBoxGraphicContainer");
            dVar.a(new v(v.a.RELATIVE));
            dVar.a(new Rect(0, 0, bitmapA2.getWidth(), bitmapA2.getHeight()));
            objectRef.element = dVar;
            i = id + 3;
            sdk.pendo.io.n7.i iVarA = aVar2.a(i, zIndex, new Rect(0, 0, bitmapA2.getWidth(), bitmapA2.getHeight()), bitmapA2, "CheckBoxDrawable");
            iVarA.a(new v(v.a.ABSOLUTE));
            sdk.pendo.io.n7.d dVar2 = (sdk.pendo.io.n7.d) objectRef.element;
            if (dVar2 != null) {
                dVar2.a(iVarA);
            }
        }
        if (!(view instanceof MaterialCheckBox) || (buttonIconDrawable = ((MaterialCheckBox) view).getButtonIconDrawable()) == null || (bitmapA = sdk.pendo.io.d7.f.a.a(buttonIconDrawable.getCurrent(), privacy.d(), "CheckBoxIconDrawable")) == null) {
            aVar = aVar2;
        } else {
            if (objectRef.element == 0) {
                i++;
                ?? dVar3 = new sdk.pendo.io.n7.d(i, zIndex, "CheckBoxGraphicContainer");
                dVar3.a(new v(v.a.RELATIVE));
                dVar3.a(new Rect(0, 0, bitmapA.getWidth(), bitmapA.getHeight()));
                objectRef.element = dVar3;
            }
            int i2 = i + 1;
            aVar = aVar2;
            sdk.pendo.io.n7.i iVarA2 = aVar.a(i2, zIndex + 1, new Rect(0, 0, bitmapA.getWidth(), bitmapA.getHeight()), bitmapA, "CheckBoxIconDrawable");
            iVarA2.a(new v(v.a.ABSOLUTE));
            sdk.pendo.io.n7.d dVar4 = (sdk.pendo.io.n7.d) objectRef.element;
            if (dVar4 != null) {
                dVar4.a(iVarA2);
            }
            i = i2;
        }
        CharSequence text = view.getText();
        if (text == null || text.length() == 0) {
            sdk.pendo.io.n7.d dVar5 = (sdk.pendo.io.n7.d) objectRef.element;
            if (dVar5 != null) {
                dVarA.a(dVar5);
            }
            dVarA.b(1);
            return dVarA;
        }
        y yVarA = aVar.a(i + 1, zIndex, privacy, (Rect) null, view);
        if (z) {
            yVarA.g(view.getPaddingEnd());
            paddingEnd = view.getPaddingStart();
        } else {
            yVarA.g(view.getPaddingStart());
            paddingEnd = view.getPaddingEnd();
        }
        yVarA.f(paddingEnd);
        if (z) {
            dVarA.a(yVarA);
            sdk.pendo.io.n7.d dVar6 = (sdk.pendo.io.n7.d) objectRef.element;
            if (dVar6 != null) {
                dVarA.a(dVar6);
            }
            return dVarA;
        }
        sdk.pendo.io.n7.d dVar7 = (sdk.pendo.io.n7.d) objectRef.element;
        if (dVar7 != null) {
            dVarA.a(dVar7);
        }
        dVarA.a(yVarA);
        return dVarA;
    }
}
