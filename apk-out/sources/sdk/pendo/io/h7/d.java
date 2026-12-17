package sdk.pendo.io.h7;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.view.View;
import android.view.ViewParent;
import android.widget.EditText;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.android.material.textfield.TextInputLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import sdk.pendo.io.l7.s;
import sdk.pendo.io.n7.v;
import sdk.pendo.io.n7.w;
import sdk.pendo.io.n7.y;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00052\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J(\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000e"}, d2 = {"Lsdk/pendo/io/h7/d;", "Lsdk/pendo/io/h7/h;", "Landroid/widget/EditText;", "editText", "", "a", "id", Promotion.ACTION_VIEW, "zIndex", "Lsdk/pendo/io/l7/s;", "privacy", "Lsdk/pendo/io/n7/w;", "<init>", "()V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class d implements h<EditText> {
    @Override // sdk.pendo.io.h7.h
    public w a(int id, EditText view, int zIndex, s privacy) {
        sdk.pendo.io.i7.a aVar;
        CharSequence hint;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(privacy, "privacy");
        Rect rectB = sdk.pendo.io.d7.n.a.b((View) view);
        sdk.pendo.io.i7.a aVar2 = sdk.pendo.io.i7.a.a;
        int i = id + 1;
        sdk.pendo.io.n7.d dVarA = sdk.pendo.io.i7.a.a(aVar2, i, zIndex, rectB, view, (String) null, (Integer) null, 48, (Object) null);
        Drawable background = view.getBackground();
        TextInputLayout textInputLayout = null;
        if (background != null) {
            Bitmap bitmapA = sdk.pendo.io.d7.f.a.a(background.getCurrent(), false, "EditTextUnderLine");
            int i2 = id + 2;
            Intrinsics.checkNotNull(bitmapA);
            aVar = aVar2;
            sdk.pendo.io.n7.i iVarA = aVar.a(i2, zIndex, new Rect(0, 0, bitmapA.getWidth(), bitmapA.getHeight()), bitmapA, "EditTextUnderLine");
            iVarA.l(80);
            iVarA.a(new v(v.a.ABSOLUTE));
            dVarA.a(iVarA);
            dVarA.a((sdk.pendo.io.l7.c) null);
            dVarA.a((sdk.pendo.io.l7.a) null);
            dVarA.a((Integer) null);
            i = i2;
        } else {
            aVar = aVar2;
        }
        y yVarA = aVar.a(i + 1, zIndex, privacy, rectB, view);
        yVarA.g(view.getCompoundPaddingLeft());
        yVarA.f(view.getCompoundPaddingRight());
        Editable text = view.getText();
        boolean z = text == null || StringsKt.isBlank(text);
        ViewParent parent = view.getParent();
        ViewParent parent2 = parent != null ? parent.getParent() : null;
        if (parent instanceof TextInputLayout) {
            textInputLayout = (TextInputLayout) parent;
        } else if (parent2 instanceof TextInputLayout) {
            textInputLayout = (TextInputLayout) parent2;
        }
        if (z && textInputLayout != null && (hint = textInputLayout.getHint()) != null) {
            Intrinsics.checkNotNull(hint);
            if ((!StringsKt.isBlank(hint)) && view.isFocused()) {
                yVarA.d(Integer.valueOf(view.getHighlightColor()));
                int iA = a(view);
                int i3 = Resources.getSystem().getDisplayMetrics().heightPixels;
                yVarA.a(i3 > 0 ? (iA / i3) * 100.0f : 0.0f);
                yVarA.l(48);
                yVarA.c(48);
                yVarA.b(3);
                yVarA.h(0);
            }
        }
        dVarA.a(yVarA);
        return dVarA;
    }

    private final int a(EditText editText) {
        float textSize = editText.getTextSize();
        float f = editText.getContext().getResources().getDisplayMetrics().density;
        return RangesKt.coerceIn((int) (textSize * 0.75f), (int) (12.0f * f), (int) (16.0f * f));
    }
}
