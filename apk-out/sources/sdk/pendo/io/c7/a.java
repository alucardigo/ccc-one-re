package sdk.pendo.io.c7;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.LayoutInfo;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.core.view.GravityCompat;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import sdk.pendo.io.l7.g;
import sdk.pendo.io.l7.s;
import sdk.pendo.io.l7.u;
import sdk.pendo.io.n7.h;
import sdk.pendo.io.n7.i;
import sdk.pendo.io.n7.p;
import sdk.pendo.io.n7.v;
import sdk.pendo.io.n7.w;
import sdk.pendo.io.n7.z;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J \u0010\u0005\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¨\u0006\r"}, d2 = {"Lsdk/pendo/io/c7/a;", "Lsdk/pendo/io/b7/b;", "Landroidx/compose/ui/semantics/SemanticsNode;", "semanticsNode", "", "a", "Landroid/content/res/Resources;", "appResources", "Lsdk/pendo/io/l7/s;", "privacy", "Lsdk/pendo/io/n7/w;", "<init>", "()V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class a implements sdk.pendo.io.b7.b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: sdk.pendo.io.c7.a$a, reason: collision with other inner class name and from kotlin metadata */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0004\b\u0005\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000e¨\u0006\u0012"}, d2 = {"Lsdk/pendo/io/c7/a$a;", "", "Landroidx/compose/ui/layout/ContentScale;", "contentScale", "Lsdk/pendo/io/n7/p;", "a", "(Landroidx/compose/ui/layout/ContentScale;)Lsdk/pendo/io/n7/p;", "Landroidx/compose/ui/Alignment;", "alignment", "Lkotlin/Pair;", "", "(Landroidx/compose/ui/Alignment;)Lkotlin/Pair;", "", "COMPOSE_IMAGE_ELEMENT", "Ljava/lang/String;", "ROLE_IMAGE", "<init>", "()V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Pair<Integer, Integer> a(Alignment alignment) {
            BiasAlignment biasAlignment = alignment instanceof BiasAlignment ? (BiasAlignment) alignment : null;
            int i = 16;
            int i2 = 1;
            if (biasAlignment != null) {
                if (biasAlignment.getHorizontalBias() <= -0.5f) {
                    i2 = GravityCompat.START;
                } else if (biasAlignment.getHorizontalBias() >= 0.5f) {
                    i2 = GravityCompat.END;
                }
                if (biasAlignment.getVerticalBias() <= -0.5f) {
                    i = 48;
                } else if (biasAlignment.getVerticalBias() >= 0.5f) {
                    i = 80;
                }
            }
            return TuplesKt.to(Integer.valueOf(i2), Integer.valueOf(i));
        }

        public final p a(ContentScale contentScale) {
            if (Intrinsics.areEqual(contentScale, ContentScale.INSTANCE.getCrop()) ? true : Intrinsics.areEqual(contentScale, ContentScale.INSTANCE.getFillWidth()) ? true : Intrinsics.areEqual(contentScale, ContentScale.INSTANCE.getFillHeight())) {
                return new p(p.a.COVER);
            }
            if (Intrinsics.areEqual(contentScale, ContentScale.INSTANCE.getFillBounds())) {
                return new p(p.a.FILL);
            }
            if (Intrinsics.areEqual(contentScale, ContentScale.INSTANCE.getInside())) {
                return new p(p.a.SCALE_DOWN);
            }
            return Intrinsics.areEqual(contentScale, ContentScale.INSTANCE.getNone()) ? new p(p.a.NONE) : new p(p.a.CONTAIN);
        }
    }

    @Override // sdk.pendo.io.b7.b
    public w a(SemanticsNode semanticsNode, Resources appResources, s privacy) {
        char c;
        sdk.pendo.io.l7.b bVarA;
        sdk.pendo.io.l7.b bVar;
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        Intrinsics.checkNotNullParameter(appResources, "appResources");
        Intrinsics.checkNotNullParameter(privacy, "privacy");
        sdk.pendo.io.f7.d dVar = sdk.pendo.io.f7.d.a;
        Rect rectA = dVar.a(semanticsNode.getId());
        if (rectA == null) {
            rectA = dVar.a(semanticsNode);
        }
        ContentScale contentScaleH = dVar.h(semanticsNode);
        Alignment alignmentK = dVar.k(semanticsNode);
        Companion companion = INSTANCE;
        Pair<Integer, Integer> pairA = companion.a(alignmentK);
        int iIntValue = pairA.component1().intValue();
        int iIntValue2 = pairA.component2().intValue();
        int[] iArrN = dVar.n(semanticsNode);
        LayoutInfo layoutInfo = semanticsNode.getLayoutInfo();
        if (iArrN != null) {
            rectA = new Rect(rectA.left - iArrN[0], rectA.top - iArrN[1], rectA.right, rectA.bottom);
        }
        sdk.pendo.io.l7.b bVarF = dVar.f(semanticsNode);
        if (iArrN != null) {
            c = 1;
            bVarA = dVar.a(layoutInfo, Size.m6385constructorimpl((((long) Float.floatToRawIntBits(RangesKt.coerceAtLeast((layoutInfo.getWidth() - iArrN[0]) - iArrN[2], 0))) << 32) | (((long) Float.floatToRawIntBits(RangesKt.coerceAtLeast((layoutInfo.getHeight() - iArrN[1]) - iArrN[3], 0))) & 4294967295L)));
        } else {
            c = 1;
            bVarA = null;
        }
        sdk.pendo.io.l7.b bVarA2 = (bVarA == null && bVarF == null) ? sdk.pendo.io.f7.d.a(dVar, layoutInfo, 0, 2, null) : null;
        if (bVarF == 0) {
            bVar = bVarA2;
        }
        if (bVarA == null) {
            bVar = bVarF;
            bVarA = bVar;
        }
        bVar = bVarF;
        sdk.pendo.io.n7.d dVar2 = new sdk.pendo.io.n7.d(semanticsNode.getId(), 0, "ComposeImage");
        dVar2.a(rectA);
        if (iArrN != null) {
            dVar2.b(iArrN[0], iArrN[c], iArrN[2], iArrN[3]);
        }
        dVar2.b(dVar.j(semanticsNode));
        Integer numB = dVar.b(semanticsNode);
        if (numB != null) {
            dVar2.a(Integer.valueOf(numB.intValue()));
        }
        g gVarC = dVar.c(semanticsNode);
        if (gVarC != null) {
            dVar2.a(gVarC);
        }
        dVar2.a(bVar);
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
        dVar2.b(iIntValue);
        dVar2.c(iIntValue2);
        if (privacy.d()) {
            u.a(dVar2, 0);
            return dVar2;
        }
        Bitmap bitmapA = dVar.a(semanticsNode, dVar.m(semanticsNode), contentScaleH);
        if (bitmapA == null) {
            dVar2.a((Integer) (-3355444));
            return dVar2;
        }
        p pVarA = companion.a(contentScaleH);
        i iVar = new i(semanticsNode.getId() + 1, 0, bitmapA, "ComposeImage");
        iVar.a((v) null);
        if (Intrinsics.areEqual(contentScaleH, ContentScale.INSTANCE.getNone())) {
            iVar.a(new z(Integer.valueOf(bitmapA.getWidth()), z.a.LENGTH));
            iVar.a(new h(Integer.valueOf(bitmapA.getHeight()), h.a.LENGTH));
        } else {
            iVar.a(new z(100, z.a.PERCENT));
            iVar.a(new h(100, h.a.PERCENT));
        }
        iVar.a(pVarA);
        if (bVarA != null) {
            iVar.a(bVarA);
        }
        Float fL = dVar.l(semanticsNode);
        if (fL != null) {
            iVar.a(Float.valueOf(fL.floatValue()));
        }
        dVar2.a(iVar);
        return dVar2;
    }

    @Override // sdk.pendo.io.b7.b
    public boolean a(SemanticsNode semanticsNode) {
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        sdk.pendo.io.f7.d dVar = sdk.pendo.io.f7.d.a;
        if (dVar.a(semanticsNode, "Image")) {
            return true;
        }
        return dVar.p(semanticsNode);
    }
}
