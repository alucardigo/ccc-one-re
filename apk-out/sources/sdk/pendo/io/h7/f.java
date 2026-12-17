package sdk.pendo.io.h7;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.View;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.android.material.button.MaterialButton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import sdk.pendo.io.l7.s;
import sdk.pendo.io.n7.w;
import sdk.pendo.io.n7.y;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u000b\u0010\fJ(\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\r"}, d2 = {"Lsdk/pendo/io/h7/f;", "Lsdk/pendo/io/h7/h;", "Lcom/google/android/material/button/MaterialButton;", "", "id", Promotion.ACTION_VIEW, "zIndex", "Lsdk/pendo/io/l7/s;", "privacy", "Lsdk/pendo/io/n7/w;", "a", "<init>", "()V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class f implements h<MaterialButton> {
    /* JADX WARN: Code duplicated, block: B:35:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:68:0x0168  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v10, types: [T, sdk.pendo.io.n7.i, sdk.pendo.io.n7.w] */
    @Override // sdk.pendo.io.h7.h
    public w a(int id, MaterialButton view, int zIndex, s privacy) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(privacy, "privacy");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Rect rectB = sdk.pendo.io.d7.n.a.b((View) view);
        sdk.pendo.io.i7.a aVar = sdk.pendo.io.i7.a.a;
        int i = id + 1;
        sdk.pendo.io.n7.d dVarA = sdk.pendo.io.i7.a.a(aVar, i, zIndex, rectB, view, (String) null, (Integer) null, 48, (Object) null);
        dVarA.b(view.getPaddingStart(), view.getPaddingTop() - view.getInsetTop(), view.getPaddingEnd(), view.getPaddingBottom() - view.getInsetBottom());
        dVarA.c(view.getGravity());
        Bitmap bitmapA = sdk.pendo.io.d7.f.a.a(view.getIcon(), privacy.d(), "MaterialButtonIcon");
        if (bitmapA != null) {
            int i2 = id + 2;
            ?? A = aVar.a(i2, zIndex, new Rect(0, 0, bitmapA.getWidth(), bitmapA.getHeight()), bitmapA, "MaterialButtonIcon");
            A.l(16);
            objectRef.element = A;
            i = i2;
        }
        CharSequence text = view.getText();
        boolean z = text == null || text.length() == 0;
        y yVarA = !z ? aVar.a(i + 1, zIndex, privacy, (Rect) null, view) : null;
        if (objectRef.element != 0) {
            int iconGravity = view.getIconGravity();
            if (iconGravity == 16) {
                sdk.pendo.io.n7.i iVar = (sdk.pendo.io.n7.i) objectRef.element;
                if (iVar != null) {
                    iVar.e(view.getIconPadding());
                }
                T t = objectRef.element;
                Intrinsics.checkNotNull(t);
                dVarA.a((w) t);
                if (yVarA != null) {
                    dVarA.a(yVarA);
                }
            } else if (iconGravity == 32) {
                sdk.pendo.io.n7.i iVar2 = (sdk.pendo.io.n7.i) objectRef.element;
                if (iVar2 != null) {
                    iVar2.e(view.getIconPadding());
                }
                T t2 = objectRef.element;
                Intrinsics.checkNotNull(t2);
                dVarA.a((w) t2);
                if (yVarA != null) {
                    dVarA.a(yVarA);
                }
            } else {
                if (iconGravity != 1) {
                    if (iconGravity != 2) {
                        if (iconGravity == 3) {
                            sdk.pendo.io.n7.i iVar3 = (sdk.pendo.io.n7.i) objectRef.element;
                            if (iVar3 != null) {
                                iVar3.g(view.getIconPadding());
                            }
                            if (yVarA != null) {
                                dVarA.a(yVarA);
                            }
                        } else if (iconGravity == 4) {
                            sdk.pendo.io.n7.i iVar4 = (sdk.pendo.io.n7.i) objectRef.element;
                            if (iVar4 != null) {
                                iVar4.g(view.getIconPadding());
                            }
                            if (yVarA != null) {
                                dVarA.a(yVarA);
                            }
                        }
                        T t3 = objectRef.element;
                        Intrinsics.checkNotNull(t3);
                        dVarA.a((w) t3);
                        return dVarA;
                    }
                    if (z) {
                        sdk.pendo.io.n7.i iVar5 = (sdk.pendo.io.n7.i) objectRef.element;
                        if (iVar5 != null) {
                            iVar5.k(1);
                        }
                        dVarA.b(17);
                        T t4 = objectRef.element;
                        Intrinsics.checkNotNull(t4);
                        dVarA.a((w) t4);
                        return dVarA;
                    }
                    sdk.pendo.io.n7.i iVar6 = (sdk.pendo.io.n7.i) objectRef.element;
                    if (iVar6 != null) {
                        iVar6.f(view.getIconPadding());
                    }
                    T t5 = objectRef.element;
                    Intrinsics.checkNotNull(t5);
                    dVarA.a((w) t5);
                    Intrinsics.checkNotNull(yVarA);
                    dVarA.a(yVarA);
                    return dVarA;
                }
                sdk.pendo.io.n7.i iVar7 = (sdk.pendo.io.n7.i) objectRef.element;
                if (iVar7 != null) {
                    iVar7.f(view.getIconPadding());
                }
                T t6 = objectRef.element;
                Intrinsics.checkNotNull(t6);
                dVarA.a((w) t6);
                if (yVarA != null) {
                    dVarA.a(yVarA);
                }
            }
        } else if (yVarA != null) {
            dVarA.a(yVarA);
        }
        return dVarA;
    }
}
