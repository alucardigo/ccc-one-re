package sdk.pendo.io.c7;

import android.content.res.Resources;
import android.graphics.Rect;
import androidx.compose.ui.semantics.SemanticsNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import sdk.pendo.io.l7.g;
import sdk.pendo.io.l7.s;
import sdk.pendo.io.n7.w;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J \u0010\u0005\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¨\u0006\r"}, d2 = {"Lsdk/pendo/io/c7/b;", "Lsdk/pendo/io/b7/b;", "Landroidx/compose/ui/semantics/SemanticsNode;", "semanticsNode", "", "a", "Landroid/content/res/Resources;", "appResources", "Lsdk/pendo/io/l7/s;", "privacy", "Lsdk/pendo/io/n7/w;", "<init>", "()V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class b implements sdk.pendo.io.b7.b {
    @Override // sdk.pendo.io.b7.b
    public w a(SemanticsNode semanticsNode, Resources appResources, s privacy) {
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        Intrinsics.checkNotNullParameter(appResources, "appResources");
        Intrinsics.checkNotNullParameter(privacy, "privacy");
        sdk.pendo.io.f7.d dVar = sdk.pendo.io.f7.d.a;
        Rect rectA = dVar.a(semanticsNode);
        sdk.pendo.io.n7.d dVar2 = new sdk.pendo.io.n7.d(semanticsNode.getId(), 0, "ComposeContainer");
        dVar2.a(rectA);
        Integer numB = dVar.b(semanticsNode);
        if (numB != null) {
            dVar2.a(Integer.valueOf(numB.intValue()));
        }
        g gVarC = dVar.c(semanticsNode);
        if (gVarC != null) {
            dVar2.a(gVarC);
        }
        dVar2.a(dVar.f(semanticsNode));
        sdk.pendo.io.l7.c cVarG = dVar.g(semanticsNode);
        dVar2.a(cVarG);
        dVar2.a(dVar.d(semanticsNode));
        if (cVarG != null) {
            dVar2.a(sdk.pendo.io.n7.c.SOLID.getCss());
            g gVarE = dVar.e(semanticsNode);
            if (gVarE != null) {
                dVar2.b(gVarE);
            }
        }
        dVar2.b(dVar.j(semanticsNode));
        return dVar2;
    }

    @Override // sdk.pendo.io.b7.b
    public boolean a(SemanticsNode semanticsNode) {
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        return true;
    }
}
