package sdk.pendo.io.c7;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.unit.TextUnit;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import sdk.pendo.io.d7.l;
import sdk.pendo.io.l7.g;
import sdk.pendo.io.l7.s;
import sdk.pendo.io.n7.v;
import sdk.pendo.io.n7.w;
import sdk.pendo.io.n7.y;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002J\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002J\"\u0010\u0007\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\r\u001a\u00020\fH\u0002J\u0010\u0010\u0007\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\nH\u0016J \u0010\u0007\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¨\u0006\u0016"}, d2 = {"Lsdk/pendo/io/c7/d;", "Lsdk/pendo/io/b7/b;", "Lsdk/pendo/io/n7/d;", "container", "Landroidx/compose/ui/text/TextLayoutResult;", "textLayoutResult", "", "a", "Lsdk/pendo/io/n7/y;", "textSRNode", "Landroidx/compose/ui/semantics/SemanticsNode;", "semanticsNode", "Landroid/graphics/Rect;", FirebaseAnalytics.Param.LOCATION, "Lsdk/pendo/io/n7/w;", "", "Landroid/content/res/Resources;", "appResources", "Lsdk/pendo/io/l7/s;", "privacy", "<init>", "()V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class d implements sdk.pendo.io.b7.b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: sdk.pendo.io.c7.d$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0000ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u000f"}, d2 = {"Lsdk/pendo/io/c7/d$a;", "", "Landroidx/compose/ui/text/style/TextAlign;", "textAlign", "", "isRtl", "", "a", "(Landroidx/compose/ui/text/style/TextAlign;Z)I", "", "COMPOSE_FONT_ICON_ELEMENT", "Ljava/lang/String;", "COMPOSE_TEXT_ELEMENT", "<init>", "()V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a(TextAlign textAlign, boolean isRtl) {
            int i = isRtl ? 5 : 3;
            int i2 = isRtl ? 3 : 5;
            if (textAlign == null ? false : TextAlign.m9273equalsimpl0(textAlign.m9276unboximpl(), TextAlign.INSTANCE.m9277getCentere0LSkKk())) {
                return 1;
            }
            if (textAlign == null ? false : TextAlign.m9273equalsimpl0(textAlign.m9276unboximpl(), TextAlign.INSTANCE.m9281getRighte0LSkKk())) {
                return 5;
            }
            if (textAlign == null ? false : TextAlign.m9273equalsimpl0(textAlign.m9276unboximpl(), TextAlign.INSTANCE.m9280getLefte0LSkKk())) {
                return 3;
            }
            if (textAlign == null ? false : TextAlign.m9273equalsimpl0(textAlign.m9276unboximpl(), TextAlign.INSTANCE.m9278getEnde0LSkKk())) {
                return i2;
            }
            if (!(textAlign != null ? TextAlign.m9273equalsimpl0(textAlign.m9276unboximpl(), TextAlign.INSTANCE.m9282getStarte0LSkKk()) : false)) {
                int iM9279getJustifye0LSkKk = TextAlign.INSTANCE.m9279getJustifye0LSkKk();
                if (textAlign != null) {
                    TextAlign.m9273equalsimpl0(textAlign.m9276unboximpl(), iM9279getJustifye0LSkKk);
                    return i;
                }
            }
            return i;
        }
    }

    private final void a(sdk.pendo.io.n7.d container, TextLayoutResult textLayoutResult) {
        if (textLayoutResult == null) {
            return;
        }
        container.b(INSTANCE.a(TextAlign.m9270boximpl(textLayoutResult.getLayoutInput().getStyle().m8888getTextAligne0LSkKk()), textLayoutResult.getLayoutInput().getLayoutDirection() == LayoutDirection.Rtl));
    }

    private final void a(y textSRNode, TextLayoutResult textLayoutResult) {
        if (textLayoutResult == null) {
            return;
        }
        TextStyle style = textLayoutResult.getLayoutInput().getStyle();
        textSRNode.e(textLayoutResult.getLayoutInput().getLayoutDirection() == LayoutDirection.Rtl ? "rtl" : "ltr");
        textSRNode.l(16);
        long jM8886getLineHeightXSAIIZE = style.m8886getLineHeightXSAIIZE();
        if (TextUnit.m9621isSpimpl(jM8886getLineHeightXSAIIZE)) {
            Density density = textLayoutResult.getLayoutInput().getDensity();
            textSRNode.p((int) (TextUnit.m9618getValueimpl(jM8886getLineHeightXSAIIZE) * density.getDensity() * density.getFontScale()));
        }
        textSRNode.f(Integer.valueOf(textLayoutResult.getLineCount()));
    }

    @Override // sdk.pendo.io.b7.b
    public w a(SemanticsNode semanticsNode, Resources appResources, s privacy) {
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        Intrinsics.checkNotNullParameter(appResources, "appResources");
        Intrinsics.checkNotNullParameter(privacy, "privacy");
        sdk.pendo.io.f7.d dVar = sdk.pendo.io.f7.d.a;
        Rect rectA = dVar.a(semanticsNode);
        TextLayoutResult textLayoutResultO = dVar.o(semanticsNode);
        String strB = dVar.b(textLayoutResultO, semanticsNode);
        if (strB == null) {
            strB = "";
        }
        if (dVar.a(strB)) {
            return a(semanticsNode, textLayoutResultO, rectA);
        }
        boolean isEditableInput = privacy.getIsEditableInput();
        boolean isSafetyRailInput = privacy.getIsSafetyRailInput();
        String strI = isEditableInput ? dVar.i(semanticsNode) : null;
        boolean z = isEditableInput && !((strI == null || StringsKt.isBlank(strI)) && StringsKt.isBlank(strB));
        boolean zA = privacy.a(z, isSafetyRailInput);
        String strA = l.a.a((isEditableInput && !zA && (strB = dVar.d(textLayoutResultO)) == null) ? "" : strB, zA, z);
        float fA = dVar.a(textLayoutResultO, semanticsNode);
        sdk.pendo.io.n7.d dVar2 = new sdk.pendo.io.n7.d(semanticsNode.getId(), 0, "ComposeText");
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
        a(dVar2, textLayoutResultO);
        y yVar = new y(semanticsNode.getId() + 1, 0, "ComposeText", null, 8, null);
        yVar.d(strA);
        yVar.a((v) null);
        int i = Resources.getSystem().getDisplayMetrics().heightPixels;
        yVar.a(i > 0 ? (fA / i) * 90.0f : 0.0f);
        yVar.c(dVar.a(textLayoutResultO, appResources));
        yVar.a(dVar.b(textLayoutResultO));
        yVar.a(dVar.c(textLayoutResultO));
        yVar.d(dVar.a(textLayoutResultO));
        yVar.b(dVar.e(textLayoutResultO));
        yVar.f(dVar.f(textLayoutResultO));
        a(yVar, textLayoutResultO);
        dVar2.a(yVar);
        return dVar2;
    }

    private final w a(SemanticsNode semanticsNode, TextLayoutResult textLayoutResult, Rect location) {
        sdk.pendo.io.n7.d dVar = new sdk.pendo.io.n7.d(semanticsNode.getId(), 0, "ComposeFontIcon");
        dVar.a(location);
        Bitmap bitmapC = sdk.pendo.io.f7.d.a.c(textLayoutResult, semanticsNode);
        if (bitmapC != null) {
            dVar.a(new sdk.pendo.io.n7.g(semanticsNode.getId() + 1, 0, bitmapC, "ComposeFontIcon"));
        }
        return dVar;
    }

    @Override // sdk.pendo.io.b7.b
    public boolean a(SemanticsNode semanticsNode) {
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        return sdk.pendo.io.f7.d.a.t(semanticsNode);
    }
}
