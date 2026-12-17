package sdk.pendo.io.h7;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipDrawable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import sdk.pendo.io.l7.s;
import sdk.pendo.io.n7.w;
import sdk.pendo.io.n7.y;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u000b\u0010\fJ(\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\r"}, d2 = {"Lsdk/pendo/io/h7/c;", "Lsdk/pendo/io/h7/h;", "Lcom/google/android/material/chip/Chip;", "", "id", Promotion.ACTION_VIEW, "zIndex", "Lsdk/pendo/io/l7/s;", "privacy", "Lsdk/pendo/io/n7/w;", "a", "<init>", "()V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class c implements h<Chip> {
    @Override // sdk.pendo.io.h7.h
    public w a(int id, Chip view, int zIndex, s privacy) {
        Drawable closeIcon;
        Bitmap bitmapA;
        Drawable chipIcon;
        Bitmap bitmapA2;
        Drawable checkedIcon;
        Bitmap bitmapA3;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(privacy, "privacy");
        Rect rectB = sdk.pendo.io.d7.n.a.b((View) view);
        sdk.pendo.io.i7.a aVar = sdk.pendo.io.i7.a.a;
        int i = id + 1;
        sdk.pendo.io.n7.d dVarA = sdk.pendo.io.i7.a.a(aVar, i, zIndex, rectB, view, (String) null, (Integer) null, 48, (Object) null);
        dVarA.j((int) view.getChipStartPadding());
        dVarA.i((int) view.getChipEndPadding());
        dVarA.c(16);
        boolean z = view.isChecked() && view.isCheckedIconVisible();
        boolean z2 = view.getChipIcon() != null && view.isChipIconVisible();
        boolean z3 = view.getCloseIcon() != null && view.isCloseIconVisible();
        if (z) {
            Drawable chipDrawable = view.getChipDrawable();
            ChipDrawable chipDrawable2 = chipDrawable instanceof ChipDrawable ? (ChipDrawable) chipDrawable : null;
            if (chipDrawable2 != null && (checkedIcon = chipDrawable2.getCheckedIcon()) != null && (bitmapA3 = sdk.pendo.io.d7.f.a.a(checkedIcon, privacy.d(), "ChipCheckedIcon")) != null) {
                int i2 = id + 2;
                dVarA.a(aVar.a(i2, zIndex, new Rect(0, 0, bitmapA3.getWidth(), bitmapA3.getHeight()), bitmapA3, "ChipCheckedIcon"));
                i = i2;
            }
        }
        if (z2 && (chipIcon = view.getChipIcon()) != null && (bitmapA2 = sdk.pendo.io.d7.f.a.a(chipIcon, privacy.d(), "ChipIcon")) != null) {
            int i3 = i + 1;
            sdk.pendo.io.n7.i iVarA = aVar.a(i3, zIndex, new Rect(0, 0, bitmapA2.getWidth(), bitmapA2.getHeight()), bitmapA2, "ChipIcon");
            iVarA.g((int) view.getIconStartPadding());
            iVarA.f((int) view.getIconEndPadding());
            dVarA.a(iVarA);
            i = i3;
        }
        y yVarA = aVar.a(i + 1, zIndex, privacy, (Rect) null, view);
        yVarA.g((int) view.getTextStartPadding());
        yVarA.f((int) view.getTextEndPadding());
        dVarA.a(yVarA);
        if (z3 && (closeIcon = view.getCloseIcon()) != null && (bitmapA = sdk.pendo.io.d7.f.a.a(closeIcon, privacy.d(), "ChipCloseIcon")) != null) {
            sdk.pendo.io.n7.i iVarA2 = aVar.a(i + 2, zIndex, new Rect(0, 0, bitmapA.getWidth(), bitmapA.getHeight()), bitmapA, "ChipCloseIcon");
            iVarA2.g((int) view.getCloseIconStartPadding());
            iVarA2.f((int) view.getCloseIconEndPadding());
            dVarA.a(iVarA2);
        }
        return dVarA;
    }
}
