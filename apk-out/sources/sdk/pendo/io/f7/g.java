package sdk.pendo.io.f7;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Build;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.semantics.AccessibilityAction;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextLayoutInput;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.Font;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontListFontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.font.GenericFontFamily;
import androidx.compose.ui.text.font.LoadedFontFamily;
import androidx.compose.ui.text.font.ResourceFont;
import androidx.compose.ui.text.font.Typeface;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.unit.TextUnit;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import sdk.pendo.io.d7.l;
import sdk.pendo.io.d7.m;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b#\u0010$J(\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\r\u001a\u00020\fH\u0002J\u001e\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002J\u0010\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0002H\u0002J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0016\u001a\u00020\u0015J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u00022\b\u0010\t\u001a\u0004\u0018\u00010\bJ\u001a\u0010\u0012\u001a\u0004\u0018\u00010\u00022\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0016\u001a\u00020\u0015J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0016\u001a\u00020\u0015J\u000e\u0010\u000b\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0002J\u001a\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0016\u001a\u00020\u0015J\u0018\u0010\u000b\u001a\u00020\u001c2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0016\u001a\u00020\u0015J\u001e\u0010\u000b\u001a\u0004\u0018\u00010\u00022\b\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u001d2\b\u0010\t\u001a\u0004\u0018\u00010\bJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u001e2\b\u0010\t\u001a\u0004\u0018\u00010\bJ\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u001c2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\u00022\b\u0010\t\u001a\u0004\u0018\u00010\bJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\"¨\u0006%"}, d2 = {"Lsdk/pendo/io/f7/g;", "", "", "lineText", "", "lineStartOffset", "Landroidx/compose/ui/text/AnnotatedString;", "annotatedString", "Landroidx/compose/ui/text/TextLayoutResult;", "textLayoutResult", "", "a", "Landroidx/compose/ui/text/font/LoadedFontFamily;", "fontFamily", "Landroidx/compose/ui/text/font/FontListFontFamily;", "Landroid/content/res/Resources;", "appResources", "name", "b", "Landroid/graphics/Typeface;", "typeface", "Landroidx/compose/ui/semantics/SemanticsNode;", "semanticsNode", "d", "text", "", "Landroid/graphics/Bitmap;", "c", "", "Lsdk/pendo/io/l7/d;", "Lsdk/pendo/io/l7/e;", "e", "(Landroidx/compose/ui/text/TextLayoutResult;)Ljava/lang/Float;", "f", "(Landroidx/compose/ui/text/TextLayoutResult;)Ljava/lang/Integer;", "<init>", "()V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class g {
    public static final g a = new g();

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[LayoutDirection.values().length];
            try {
                iArr[LayoutDirection.Rtl.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "i", "", "a", "(I)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0})
    static final class b extends Lambda implements Function1<Integer, Boolean> {
        final /* synthetic */ boolean a;
        final /* synthetic */ int b;
        final /* synthetic */ List<AnnotatedString.Range<SpanStyle>> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(boolean z, int i, List<AnnotatedString.Range<SpanStyle>> list) {
            super(1);
            this.a = z;
            this.b = i;
            this.c = list;
        }

        public final Boolean a(int i) {
            TextDecoration textDecoration;
            boolean z;
            if (this.a) {
                return Boolean.TRUE;
            }
            int i2 = this.b + i;
            List<AnnotatedString.Range<SpanStyle>> list = this.c;
            if ((list instanceof Collection) && list.isEmpty()) {
                z = false;
            } else {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    AnnotatedString.Range range = (AnnotatedString.Range) it.next();
                    int start = range.getStart();
                    if (i2 < range.getEnd() && start <= i2 && (textDecoration = ((SpanStyle) range.getItem()).getTextDecoration()) != null) {
                        z = true;
                        if (textDecoration.contains(TextDecoration.INSTANCE.getUnderline())) {
                        }
                    }
                }
                z = false;
            }
            return Boolean.valueOf(z);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
            return a(num.intValue());
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "i", "", "a", "(I)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0})
    static final class c extends Lambda implements Function1<Integer, Boolean> {
        final /* synthetic */ boolean a;
        final /* synthetic */ int b;
        final /* synthetic */ List<AnnotatedString.Range<SpanStyle>> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(boolean z, int i, List<AnnotatedString.Range<SpanStyle>> list) {
            super(1);
            this.a = z;
            this.b = i;
            this.c = list;
        }

        public final Boolean a(int i) {
            TextDecoration textDecoration;
            boolean z;
            if (this.a) {
                return Boolean.TRUE;
            }
            int i2 = this.b + i;
            List<AnnotatedString.Range<SpanStyle>> list = this.c;
            if ((list instanceof Collection) && list.isEmpty()) {
                z = false;
            } else {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    AnnotatedString.Range range = (AnnotatedString.Range) it.next();
                    int start = range.getStart();
                    if (i2 < range.getEnd() && start <= i2 && (textDecoration = ((SpanStyle) range.getItem()).getTextDecoration()) != null) {
                        z = true;
                        if (textDecoration.contains(TextDecoration.INSTANCE.getLineThrough())) {
                        }
                    }
                }
                z = false;
            }
            return Boolean.valueOf(z);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
            return a(num.intValue());
        }
    }

    private g() {
    }

    private final CharSequence a(String lineText, int lineStartOffset, AnnotatedString annotatedString, TextLayoutResult textLayoutResult) {
        TextDecoration textDecoration = textLayoutResult.getLayoutInput().getStyle().getTextDecoration();
        boolean z = false;
        boolean z2 = textDecoration != null && textDecoration.contains(TextDecoration.INSTANCE.getUnderline());
        if (textDecoration != null && textDecoration.contains(TextDecoration.INSTANCE.getLineThrough())) {
            z = true;
        }
        List<AnnotatedString.Range<SpanStyle>> spanStyles = annotatedString.getSpanStyles();
        return (z2 || z || !spanStyles.isEmpty()) ? m.a(lineText, new b(z2, lineStartOffset, spanStyles), new c(z, lineStartOffset, spanStyles)) : lineText;
    }

    public final sdk.pendo.io.l7.d b(TextLayoutResult textLayoutResult) {
        TextLayoutInput layoutInput;
        TextStyle style;
        FontStyle fontStyleM8879getFontStyle4Lr2A7w;
        if (textLayoutResult == null || (layoutInput = textLayoutResult.getLayoutInput()) == null || (style = layoutInput.getStyle()) == null || (fontStyleM8879getFontStyle4Lr2A7w = style.m8879getFontStyle4Lr2A7w()) == null) {
            return null;
        }
        return FontStyle.m8959equalsimpl0(fontStyleM8879getFontStyle4Lr2A7w.m8962unboximpl(), FontStyle.INSTANCE.m8965getItalic_LCdwA()) ? sdk.pendo.io.l7.d.ITALIC : sdk.pendo.io.l7.d.NORMAL;
    }

    public final sdk.pendo.io.l7.e c(TextLayoutResult textLayoutResult) {
        TextLayoutInput layoutInput;
        TextStyle style;
        FontWeight fontWeight;
        if (textLayoutResult == null || (layoutInput = textLayoutResult.getLayoutInput()) == null || (style = layoutInput.getStyle()) == null || (fontWeight = style.getFontWeight()) == null) {
            return null;
        }
        return fontWeight.getWeight() >= 700 ? sdk.pendo.io.l7.e.BOLD : sdk.pendo.io.l7.e.NORMAL;
    }

    public final String d(TextLayoutResult textLayoutResult) {
        if (textLayoutResult == null) {
            return null;
        }
        AnnotatedString text = textLayoutResult.getLayoutInput().getText();
        String text2 = text.getText();
        StringBuilder sb = new StringBuilder();
        int lineCount = textLayoutResult.getLineCount();
        for (int i = 0; i < lineCount; i++) {
            int lineStart = textLayoutResult.getLineStart(i);
            String strSubstring = text2.substring(lineStart, RangesKt.coerceAtMost(textLayoutResult.getLineEnd(i, true), text2.length()));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            sb.append(a(strSubstring, lineStart, text, textLayoutResult));
            if (i < textLayoutResult.getLineCount() - 1 && !StringsKt.endsWith$default((CharSequence) strSubstring, '\n', false, 2, (Object) null)) {
                sb.append('\n');
            }
        }
        String string = sb.toString();
        if (string.length() == 0) {
            return null;
        }
        return string;
    }

    public final Float e(TextLayoutResult textLayoutResult) {
        TextLayoutInput layoutInput;
        TextStyle style;
        float fM9618getValueimpl;
        if (textLayoutResult != null && (layoutInput = textLayoutResult.getLayoutInput()) != null && (style = layoutInput.getStyle()) != null) {
            long jM8883getLetterSpacingXSAIIZE = style.m8883getLetterSpacingXSAIIZE();
            if (TextUnit.m9615equalsimpl0(jM8883getLetterSpacingXSAIIZE, TextUnit.INSTANCE.m9629getUnspecifiedXSAIIZE())) {
                return null;
            }
            float f = Resources.getSystem().getDisplayMetrics().density;
            if (TextUnit.m9621isSpimpl(jM8883getLetterSpacingXSAIIZE)) {
                fM9618getValueimpl = TextUnit.m9618getValueimpl(jM8883getLetterSpacingXSAIIZE);
            } else if (TextUnit.m9620isEmimpl(jM8883getLetterSpacingXSAIIZE)) {
                long jM8878getFontSizeXSAIIZE = textLayoutResult.getLayoutInput().getStyle().m8878getFontSizeXSAIIZE();
                if (TextUnit.m9621isSpimpl(jM8878getFontSizeXSAIIZE)) {
                    fM9618getValueimpl = TextUnit.m9618getValueimpl(jM8883getLetterSpacingXSAIIZE) * TextUnit.m9618getValueimpl(jM8878getFontSizeXSAIIZE);
                }
            }
            return Float.valueOf(fM9618getValueimpl * f);
        }
        return null;
    }

    public final String f(TextLayoutResult textLayoutResult) {
        if (textLayoutResult == null) {
            return null;
        }
        return a.a[textLayoutResult.getLayoutInput().getLayoutDirection().ordinal()] == 1 ? "embed" : "normal";
    }

    public final String a(SemanticsNode semanticsNode) {
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        for (Map.Entry<? extends SemanticsPropertyKey<?>, ? extends Object> entry : semanticsNode.getConfig()) {
            if (Intrinsics.areEqual(entry.getKey().getName(), "EditableText")) {
                Object value = entry.getValue();
                if (value == null) {
                    break;
                }
                return value.toString();
            }
        }
        return null;
    }

    public final String b(TextLayoutResult textLayoutResult, SemanticsNode semanticsNode) {
        String string;
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        String strD = d(textLayoutResult);
        if (strD != null) {
            return strD;
        }
        Iterator<Map.Entry<? extends SemanticsPropertyKey<?>, ? extends Object>> it = semanticsNode.getConfig().iterator();
        while (true) {
            string = null;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<? extends SemanticsPropertyKey<?>, ? extends Object> next = it.next();
            if (Intrinsics.areEqual(next.getKey().getName(), "Text") || Intrinsics.areEqual(next.getKey().getName(), "EditableText")) {
                Object value = next.getValue();
                if ((value instanceof List) && !((Collection) value).isEmpty()) {
                    return CollectionsKt.joinToString$default((Iterable) value, "\n", null, null, 0, null, null, 62, null);
                }
                string = value != null ? value.toString() : null;
                if (string != null && string.length() != 0) {
                    break;
                }
            }
        }
        return string;
    }

    public final Bitmap c(TextLayoutResult textLayoutResult, SemanticsNode semanticsNode) {
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        if (textLayoutResult == null) {
            return null;
        }
        int iM8630getSizeYbymL2g = (int) (semanticsNode.m8630getSizeYbymL2g() >> 32);
        int iM8630getSizeYbymL2g2 = (int) (semanticsNode.m8630getSizeYbymL2g() & 4294967295L);
        if (iM8630getSizeYbymL2g > 0 && iM8630getSizeYbymL2g2 > 0) {
            try {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iM8630getSizeYbymL2g, iM8630getSizeYbymL2g2, Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(width, height, config)");
                textLayoutResult.getMultiParagraph().m8711paintLG529CI(AndroidCanvas_androidKt.Canvas(new Canvas(bitmapCreateBitmap)), (62 & 2) != 0 ? Color.INSTANCE.m6623getUnspecified0d7_KjU() : 0L, (62 & 4) != 0 ? null : null, (62 & 8) != 0 ? null : null, (62 & 16) == 0 ? null : null, (62 & 32) != 0 ? DrawScope.INSTANCE.m7163getDefaultBlendMode0nO6VwU() : 0);
                return bitmapCreateBitmap;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public final Integer a(TextLayoutResult textLayoutResult) {
        TextLayoutInput layoutInput;
        TextStyle style;
        if (textLayoutResult == null || (layoutInput = textLayoutResult.getLayoutInput()) == null || (style = layoutInput.getStyle()) == null) {
            return null;
        }
        long jM8877getColor0d7_KjU = style.m8877getColor0d7_KjU();
        if (Color.m6588equalsimpl0(jM8877getColor0d7_KjU, Color.INSTANCE.m6623getUnspecified0d7_KjU())) {
            return null;
        }
        return Integer.valueOf(ColorKt.m6641toArgb8_81llA(jM8877getColor0d7_KjU));
    }

    public final TextLayoutResult b(SemanticsNode semanticsNode) {
        Function1 function1;
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        try {
            for (Map.Entry<? extends SemanticsPropertyKey<?>, ? extends Object> entry : semanticsNode.getConfig()) {
                if (Intrinsics.areEqual(entry.getKey().getName(), "GetTextLayoutResult")) {
                    Object value = entry.getValue();
                    AccessibilityAction accessibilityAction = value instanceof AccessibilityAction ? (AccessibilityAction) value : null;
                    ArrayList arrayList = new ArrayList();
                    if (accessibilityAction != null && (function1 = (Function1) accessibilityAction.getAction()) != null) {
                    }
                    if (!arrayList.isEmpty()) {
                        return (TextLayoutResult) CollectionsKt.first((List) arrayList);
                    }
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    private final String b(String name) {
        boolean z;
        List<String> listListOf = CollectionsKt.listOf((Object[]) new String[]{"_thin", "_light", "_regular", "_medium", "_semibold", "_bold", "_extrabold", "_black", "_italic", "_condensed", "_narrow"});
        String lowerCase = name.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        for (boolean z2 = true; z2; z2 = z) {
            z = false;
            for (String str : listListOf) {
                if (StringsKt.endsWith$default(lowerCase, str, false, 2, (Object) null)) {
                    lowerCase = StringsKt.removeSuffix(lowerCase, (CharSequence) str);
                    z = true;
                }
            }
        }
        return lowerCase;
    }

    public final String a(TextLayoutResult textLayoutResult, Resources appResources) {
        TextLayoutInput layoutInput;
        TextStyle style;
        FontFamily fontFamily;
        if (textLayoutResult != null && (layoutInput = textLayoutResult.getLayoutInput()) != null && (style = layoutInput.getStyle()) != null && (fontFamily = style.getFontFamily()) != null) {
            if (fontFamily instanceof GenericFontFamily) {
                return ((GenericFontFamily) fontFamily).getName();
            }
            if (fontFamily instanceof LoadedFontFamily) {
                return a((LoadedFontFamily) fontFamily);
            }
            if (fontFamily instanceof FontListFontFamily) {
                return a((FontListFontFamily) fontFamily, appResources);
            }
        }
        return null;
    }

    private final String a(FontListFontFamily fontFamily, Resources appResources) {
        Field field;
        Object obj;
        Field field2;
        Object obj2;
        String resourceEntryName;
        try {
            for (Font font : fontFamily.getFonts()) {
                if ((font instanceof ResourceFont) && appResources != null && (resourceEntryName = appResources.getResourceEntryName(((ResourceFont) font).getResId())) != null && resourceEntryName.length() != 0) {
                    Intrinsics.checkNotNull(resourceEntryName);
                    return b(resourceEntryName);
                }
                if (Intrinsics.areEqual(font.getClass().getSimpleName(), "DeviceFontFamilyNameFont")) {
                    Field[] declaredFields = font.getClass().getDeclaredFields();
                    Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
                    int length = declaredFields.length;
                    int i = 0;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            field = null;
                            break;
                        }
                        field = declaredFields[i2];
                        if (Intrinsics.areEqual(field.getName(), "familyName")) {
                            break;
                        }
                        i2++;
                    }
                    if (field != null) {
                        field.setAccessible(true);
                        obj = field.get(font);
                    } else {
                        obj = null;
                    }
                    if (obj != null) {
                        Field[] declaredFields2 = obj.getClass().getDeclaredFields();
                        Intrinsics.checkNotNullExpressionValue(declaredFields2, "getDeclaredFields(...)");
                        int length2 = declaredFields2.length;
                        while (true) {
                            if (i >= length2) {
                                field2 = null;
                                break;
                            }
                            field2 = declaredFields2[i];
                            if (Intrinsics.areEqual(field2.getName(), "name")) {
                                break;
                            }
                            i++;
                        }
                        if (field2 != null) {
                            field2.setAccessible(true);
                            obj2 = field2.get(obj);
                        } else {
                            obj2 = null;
                        }
                        String str = obj2 instanceof String ? (String) obj2 : null;
                        if (str != null && str.length() != 0) {
                            return str;
                        }
                    }
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    private final String a(LoadedFontFamily fontFamily) {
        Field field;
        Object obj;
        try {
            Typeface typeface = fontFamily.getTypeface();
            Field[] declaredFields = typeface.getClass().getDeclaredFields();
            Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
            int length = declaredFields.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    field = null;
                    break;
                }
                field = declaredFields[i];
                if (Intrinsics.areEqual(field.getType(), android.graphics.Typeface.class)) {
                    break;
                }
                i++;
            }
            if (field != null) {
                field.setAccessible(true);
                obj = field.get(typeface);
            } else {
                obj = null;
            }
            android.graphics.Typeface typeface2 = obj instanceof android.graphics.Typeface ? (android.graphics.Typeface) obj : null;
            if (typeface2 == null) {
                return null;
            }
            return a(typeface2);
        } catch (Exception unused) {
            return null;
        }
    }

    public final float a(TextLayoutResult textLayoutResult, SemanticsNode semanticsNode) {
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        if (textLayoutResult != null) {
            Density density = textLayoutResult.getLayoutInput().getDensity();
            float density2 = density.getDensity() * density.getFontScale();
            TextStyle style = textLayoutResult.getLayoutInput().getStyle();
            if (TextUnit.m9621isSpimpl(style.m8878getFontSizeXSAIIZE())) {
                return TextUnit.m9618getValueimpl(style.m8878getFontSizeXSAIIZE()) * density2;
            }
            if (TextUnit.m9621isSpimpl(style.m8886getLineHeightXSAIIZE())) {
                return TextUnit.m9618getValueimpl(style.m8886getLineHeightXSAIIZE()) * density2;
            }
            if (textLayoutResult.getLineCount() > 0) {
                float lineBottom = textLayoutResult.getLineBottom(0) - textLayoutResult.getLineTop(0);
                if (lineBottom > 0.0f) {
                    return d.a.v(semanticsNode) ? lineBottom : lineBottom * density2;
                }
            }
        }
        return (int) (semanticsNode.m8630getSizeYbymL2g() & 4294967295L);
    }

    public final boolean a(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return l.a.a(text);
    }

    private final String a(android.graphics.Typeface typeface) {
        String systemFontFamilyName;
        return (Build.VERSION.SDK_INT < 34 || (systemFontFamilyName = typeface.getSystemFontFamilyName()) == null) ? l.a.a(typeface) : systemFontFamilyName;
    }
}
