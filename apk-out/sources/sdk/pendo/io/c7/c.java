package sdk.pendo.io.c7;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import androidx.compose.ui.semantics.SemanticsNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import sdk.pendo.io.l7.s;
import sdk.pendo.io.l7.u;
import sdk.pendo.io.n7.h;
import sdk.pendo.io.n7.i;
import sdk.pendo.io.n7.v;
import sdk.pendo.io.n7.w;
import sdk.pendo.io.n7.z;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J \u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¨\u0006\u000f"}, d2 = {"Lsdk/pendo/io/c7/c;", "Lsdk/pendo/io/b7/b;", "Landroidx/compose/ui/semantics/SemanticsNode;", "semanticsNode", "", "elementTag", "Lsdk/pendo/io/n7/w;", "a", "", "Landroid/content/res/Resources;", "appResources", "Lsdk/pendo/io/l7/s;", "privacy", "<init>", "()V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class c implements sdk.pendo.io.b7.b {
    @Override // sdk.pendo.io.b7.b
    public w a(SemanticsNode semanticsNode, Resources appResources, s privacy) {
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        Intrinsics.checkNotNullParameter(appResources, "appResources");
        Intrinsics.checkNotNullParameter(privacy, "privacy");
        sdk.pendo.io.f7.d dVar = sdk.pendo.io.f7.d.a;
        String str = dVar.z(semanticsNode) ? "ComposeSlider" : "ComposeProgressIndicator";
        if (!privacy.d()) {
            return a(semanticsNode, str);
        }
        Rect rectA = dVar.a(semanticsNode);
        sdk.pendo.io.n7.d dVar2 = new sdk.pendo.io.n7.d(semanticsNode.getId(), 0, str);
        dVar2.a(rectA);
        u.a(dVar2, 0);
        return dVar2;
    }

    private final w a(SemanticsNode semanticsNode, String elementTag) {
        sdk.pendo.io.f7.d dVar = sdk.pendo.io.f7.d.a;
        Bitmap bitmapA = sdk.pendo.io.f7.d.a(dVar, semanticsNode, null, null, 6, null);
        Rect rectA = dVar.a(semanticsNode.getId());
        if (rectA == null) {
            rectA = dVar.a(semanticsNode);
        }
        sdk.pendo.io.n7.d dVar2 = new sdk.pendo.io.n7.d(semanticsNode.getId(), 0, elementTag);
        dVar2.a(rectA);
        if (bitmapA == null) {
            dVar2.a((Integer) (-3355444));
            return dVar2;
        }
        i iVar = new i(semanticsNode.getId() + 1, 0, bitmapA, elementTag);
        iVar.a((v) null);
        iVar.a(new z(100, z.a.PERCENT));
        iVar.a(new h(100, h.a.PERCENT));
        dVar2.a(iVar);
        return dVar2;
    }

    @Override // sdk.pendo.io.b7.b
    public boolean a(SemanticsNode semanticsNode) {
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        return sdk.pendo.io.f7.d.a.r(semanticsNode);
    }
}
