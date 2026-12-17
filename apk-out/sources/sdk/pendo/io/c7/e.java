package sdk.pendo.io.c7;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import androidx.compose.ui.semantics.SemanticsNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import sdk.pendo.io.l7.g;
import sdk.pendo.io.l7.s;
import sdk.pendo.io.l7.u;
import sdk.pendo.io.n7.h;
import sdk.pendo.io.n7.i;
import sdk.pendo.io.n7.v;
import sdk.pendo.io.n7.w;
import sdk.pendo.io.n7.z;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J \u0010\u0005\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¨\u0006\r"}, d2 = {"Lsdk/pendo/io/c7/e;", "Lsdk/pendo/io/b7/b;", "Landroidx/compose/ui/semantics/SemanticsNode;", "semanticsNode", "", "a", "Landroid/content/res/Resources;", "appResources", "Lsdk/pendo/io/l7/s;", "privacy", "Lsdk/pendo/io/n7/w;", "<init>", "()V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class e implements sdk.pendo.io.b7.b {
    @Override // sdk.pendo.io.b7.b
    public w a(SemanticsNode semanticsNode, Resources appResources, s privacy) {
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        Intrinsics.checkNotNullParameter(appResources, "appResources");
        Intrinsics.checkNotNullParameter(privacy, "privacy");
        if (privacy.d()) {
            Rect rectA = sdk.pendo.io.f7.d.a.a(semanticsNode);
            sdk.pendo.io.n7.d dVar = new sdk.pendo.io.n7.d(semanticsNode.getId(), 0, "ComposeToggle");
            dVar.a(rectA);
            u.a(dVar, 0);
            return dVar;
        }
        sdk.pendo.io.f7.d dVar2 = sdk.pendo.io.f7.d.a;
        Bitmap bitmapA = sdk.pendo.io.f7.d.a(dVar2, semanticsNode, null, null, 6, null);
        Rect rectA2 = dVar2.a(semanticsNode.getId());
        if (rectA2 == null) {
            rectA2 = dVar2.a(semanticsNode);
        }
        sdk.pendo.io.n7.d dVar3 = new sdk.pendo.io.n7.d(semanticsNode.getId(), 0, "ComposeToggle");
        dVar3.a(rectA2);
        dVar3.b(dVar2.j(semanticsNode));
        Integer numB = dVar2.b(semanticsNode);
        if (numB != null) {
            dVar3.a(Integer.valueOf(numB.intValue()));
        }
        g gVarC = dVar2.c(semanticsNode);
        if (gVarC != null) {
            dVar3.a(gVarC);
        }
        dVar3.a(dVar2.f(semanticsNode));
        sdk.pendo.io.l7.c cVarG = dVar2.g(semanticsNode);
        dVar3.a(cVarG);
        dVar3.a(dVar2.d(semanticsNode));
        if (cVarG != null) {
            dVar3.a(sdk.pendo.io.n7.c.SOLID.getCss());
            g gVarE = dVar2.e(semanticsNode);
            if (gVarE != null) {
                dVar3.b(gVarE);
            }
        }
        if (bitmapA == null) {
            dVar3.a((Integer) (-3355444));
            return dVar3;
        }
        i iVar = new i(semanticsNode.getId() + 1, 0, bitmapA, "ComposeToggle");
        iVar.a((v) null);
        iVar.a(new z(100, z.a.PERCENT));
        iVar.a(new h(100, h.a.PERCENT));
        dVar3.a(iVar);
        return dVar3;
    }

    @Override // sdk.pendo.io.b7.b
    public boolean a(SemanticsNode semanticsNode) {
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        sdk.pendo.io.f7.d dVar = sdk.pendo.io.f7.d.a;
        if (dVar.a(semanticsNode, "Switch")) {
            return !dVar.u(semanticsNode);
        }
        return (dVar.a(semanticsNode, "Checkbox") || dVar.a(semanticsNode, "RadioButton")) && !dVar.s(semanticsNode);
    }
}
