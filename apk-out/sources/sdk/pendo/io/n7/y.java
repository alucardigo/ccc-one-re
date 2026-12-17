package sdk.pendo.io.n7;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b0\b\u0010\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010N\u001a\u00020\b\u0012\u0006\u0010O\u001a\u00020\b\u0012\u0006\u0010P\u001a\u00020\u0005\u0012\b\b\u0002\u0010Q\u001a\u00020\u0005¢\u0006\u0004\bR\u0010SJ\f\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005J\u0017\u0010\n\u001a\u00020\u00012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u00012\b\u0010\f\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0004\u001a\u00020\u00012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eJ\u0010\u0010\u0004\u001a\u00020\u00012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010J\u0017\u0010\u0007\u001a\u00020\u00012\b\u0010\u0012\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0007\u0010\u000bJ\u000e\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\bJ\u000e\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u0015J\u0017\u0010\u0018\u001a\u00020\u00012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000e\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\bJ\u0010\u0010\n\u001a\u00020\u00012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u001e\u001a\u00020\u00012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0005J\u0017\u0010\u001e\u001a\u00020\u00012\b\u0010\u001f\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u001e\u0010\u000bJ\u000e\u0010\u0004\u001a\u00020\u00012\u0006\u0010 \u001a\u00020\u0016J\u000f\u0010\r\u001a\u00020!H\u0010¢\u0006\u0004\b\r\u0010\"J\u0013\u0010\u0007\u001a\u00060#j\u0002`$H\u0010¢\u0006\u0004\b\u0007\u0010%R(\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010&\u001a\u0004\u0018\u00010\u00058\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R(\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010&\u001a\u0004\u0018\u00010\b8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R(\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010&\u001a\u0004\u0018\u00010\u00058\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b/\u0010(\u001a\u0004\b0\u0010*R(\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010&\u001a\u0004\u0018\u00010\u000e8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R(\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010&\u001a\u0004\u0018\u00010\u00108\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R(\u0010\u0012\u001a\u0004\u0018\u00010\b2\b\u0010&\u001a\u0004\u0018\u00010\b8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b9\u0010,\u001a\u0004\b:\u0010.R(\u0010?\u001a\u0004\u0018\u00010\u00152\b\u0010&\u001a\u0004\u0018\u00010\u00158\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R(\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010&\u001a\u0004\u0018\u00010\u00168\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR(\u0010\u001a\u001a\u0004\u0018\u00010\b2\b\u0010&\u001a\u0004\u0018\u00010\b8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bD\u0010,\u001a\u0004\bE\u0010.R(\u0010\u001c\u001a\u0004\u0018\u00010\u00052\b\u0010&\u001a\u0004\u0018\u00010\u00058\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bF\u0010(\u001a\u0004\bG\u0010*R(\u0010\u001d\u001a\u0004\u0018\u00010\u00052\b\u0010&\u001a\u0004\u0018\u00010\u00058\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bH\u0010(\u001a\u0004\bI\u0010*R(\u0010\u001f\u001a\u0004\u0018\u00010\b2\b\u0010&\u001a\u0004\u0018\u00010\b8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bJ\u0010,\u001a\u0004\bK\u0010.R(\u0010 \u001a\u0004\u0018\u00010\u00162\b\u0010&\u001a\u0004\u0018\u00010\u00168\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bL\u0010A\u001a\u0004\bM\u0010C¨\u0006T"}, d2 = {"Lsdk/pendo/io/n7/y;", "Lsdk/pendo/io/n7/w;", "Lsdk/pendo/io/d7/k;", "Lorg/json/JSONObject;", "a", "", "text", "d", "", "fontSize", "e", "(Ljava/lang/Integer;)Lsdk/pendo/io/n7/w;", "fontFamily", "c", "Lsdk/pendo/io/l7/d;", "fontStyle", "Lsdk/pendo/io/l7/e;", "fontWeight", "fontColor", "textAlignment", "o", "Lsdk/pendo/io/n7/x;", "", "letterSpacing", "b", "(Ljava/lang/Float;)Lsdk/pendo/io/n7/w;", "lineHeight", "p", "textDirection", "textUnicodeBidi", "f", "maxLines", "percentFontSize", "Lorg/json/JSONArray;", "()Lorg/json/JSONArray;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "()Ljava/lang/StringBuilder;", "<set-?>", "J", "Ljava/lang/String;", "getText$pendoIO_release", "()Ljava/lang/String;", "K", "Ljava/lang/Integer;", "getFontSize$pendoIO_release", "()Ljava/lang/Integer;", "L", "getFontFamily$pendoIO_release", "M", "Lsdk/pendo/io/l7/d;", "getFontStyle$pendoIO_release", "()Lsdk/pendo/io/l7/d;", "N", "Lsdk/pendo/io/l7/e;", "getFontWeight$pendoIO_release", "()Lsdk/pendo/io/l7/e;", "O", "getFontColor$pendoIO_release", "P", "Lsdk/pendo/io/n7/x;", "getTextHorizontalAlignment$pendoIO_release", "()Lsdk/pendo/io/n7/x;", "textHorizontalAlignment", "Q", "Ljava/lang/Float;", "getLetterSpacing$pendoIO_release", "()Ljava/lang/Float;", "R", "getLineHeight$pendoIO_release", "S", "getTextDirection$pendoIO_release", "T", "getTextUnicodeBidi$pendoIO_release", "U", "getMaxLines$pendoIO_release", "V", "getPercentFontSize$pendoIO_release", "id", "zIndex", "elementName", "recordingDataProperty", "<init>", "(IILjava/lang/String;Ljava/lang/String;)V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public class y extends w {

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private String text;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    private Integer fontSize;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private String fontFamily;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private sdk.pendo.io.l7.d fontStyle;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private sdk.pendo.io.l7.e fontWeight;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    private Integer fontColor;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private x textHorizontalAlignment;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private Float letterSpacing;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    private Integer lineHeight;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    private String textDirection;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    private String textUnicodeBidi;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    private Integer maxLines;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    private Float percentFontSize;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(int i, int i2, String elementName, String recordingDataProperty) {
        super(i, i2, elementName, recordingDataProperty);
        Intrinsics.checkNotNullParameter(elementName, "elementName");
        Intrinsics.checkNotNullParameter(recordingDataProperty, "recordingDataProperty");
    }

    public final w a(sdk.pendo.io.l7.d fontStyle) {
        this.fontStyle = fontStyle;
        return this;
    }

    public final w b(Float letterSpacing) {
        this.letterSpacing = letterSpacing;
        return this;
    }

    @Override // sdk.pendo.io.n7.w
    public JSONArray c() {
        JSONArray jSONArray = new JSONArray();
        Iterator<sdk.pendo.io.d7.k> it = sdk.pendo.io.d7.h.a.a(this.text).iterator();
        while (it.hasNext()) {
            jSONArray.put(a(it.next()));
        }
        return jSONArray;
    }

    @Override // sdk.pendo.io.n7.w
    public StringBuilder d() {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) super.d());
        if (this.text != null) {
            sb.append("overflow: visible; height: auto; white-space: pre; ");
            Integer num = this.lineHeight;
            if (num != null) {
                num.intValue();
                sb.append("line-height: " + this.lineHeight + "px; ");
            }
            String str = this.textDirection;
            if (str != null) {
                sb.append("direction: " + str + "; ");
            }
            String str2 = this.textUnicodeBidi;
            if (str2 != null) {
                sb.append("unicode-bidi: " + str2 + "; ");
            }
            Integer num2 = this.maxLines;
            if (num2 != null) {
                int iIntValue = num2.intValue();
                sb.append("-webkit-line-clamp: " + iIntValue + "; ");
                sb.append("line-clamp: " + iIntValue + "; ");
                sb.append("display: flex; -webkit-box-orient: vertical; ");
            }
        }
        Float f = this.percentFontSize;
        if (f != null) {
            sb.append("font-size: " + f.floatValue() + "vh; ");
        }
        Integer num3 = this.fontColor;
        if (num3 != null) {
            sb.append("color: " + n(num3.intValue()) + "; ");
        }
        sdk.pendo.io.l7.d dVar = this.fontStyle;
        if (dVar != null) {
            sb.append("font-style: " + dVar.getCssName() + "; ");
        }
        sdk.pendo.io.l7.e eVar = this.fontWeight;
        if (eVar != null) {
            sb.append("font-weight: " + eVar.getCssName() + "; ");
        }
        x xVar = this.textHorizontalAlignment;
        if (xVar != null) {
            sb.append(xVar.c());
        }
        String str3 = this.fontFamily;
        if (str3 != null) {
            sb.append("font-family: " + str3 + "; ");
        }
        Float f2 = this.letterSpacing;
        if (f2 != null) {
            sb.append("letter-spacing: " + f2.floatValue() + "px; ");
        }
        return sb;
    }

    public final w e(Integer fontSize) {
        this.fontSize = fontSize;
        return this;
    }

    public final w f(Integer maxLines) {
        this.maxLines = maxLines;
        return this;
    }

    public final w o(int textAlignment) {
        x.a aVar;
        if (textAlignment != 2) {
            aVar = (textAlignment == 5 || textAlignment == 8388613) ? x.a.RIGHT : x.a.CENTER;
        } else {
            aVar = x.a.LEFT;
        }
        this.textHorizontalAlignment = new x(aVar);
        return this;
    }

    public final w p(int lineHeight) {
        this.lineHeight = Integer.valueOf(lineHeight);
        return this;
    }

    public /* synthetic */ y(int i, int i2, String str, String str2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, str, (i3 & 8) != 0 ? "div" : str2);
    }

    public final w a(sdk.pendo.io.l7.e fontWeight) {
        this.fontWeight = fontWeight;
        return this;
    }

    public final w c(String fontFamily) {
        this.fontFamily = fontFamily;
        return this;
    }

    public final w d(Integer fontColor) {
        this.fontColor = fontColor;
        return this;
    }

    public final w e(String textDirection) {
        this.textDirection = textDirection;
        return this;
    }

    public final w f(String textUnicodeBidi) {
        this.textUnicodeBidi = textUnicodeBidi;
        return this;
    }

    public final w a(x textAlignment) {
        Intrinsics.checkNotNullParameter(textAlignment, "textAlignment");
        this.textHorizontalAlignment = textAlignment;
        return this;
    }

    public final w d(String text) {
        this.text = text;
        return this;
    }

    public final w a(float percentFontSize) {
        this.percentFontSize = Float.valueOf(percentFontSize);
        return this;
    }

    private final JSONObject a(sdk.pendo.io.d7.k kVar) throws JSONException {
        if (kVar instanceof sdk.pendo.io.d7.k.a) {
            JSONObject jSONObject = new JSONObject();
            d(getId() + 1);
            jSONObject.put("id", getId());
            jSONObject.put("type", sdk.pendo.io.l7.l.TEXT.getValue());
            jSONObject.put("textContent", ((sdk.pendo.io.d7.k.a) kVar).getText());
            return jSONObject;
        }
        if (!(kVar instanceof sdk.pendo.io.d7.k.b)) {
            throw new NoWhenBranchMatchedException();
        }
        JSONObject jSONObject2 = new JSONObject();
        d(getId() + 1);
        jSONObject2.put("id", getId());
        jSONObject2.put("type", sdk.pendo.io.l7.l.ELEMENT.getValue());
        sdk.pendo.io.d7.k.b bVar = (sdk.pendo.io.d7.k.b) kVar;
        jSONObject2.put("tagName", bVar.getTag());
        jSONObject2.put("attributes", new JSONObject());
        JSONArray jSONArray = new JSONArray();
        Iterator<sdk.pendo.io.d7.k> it = bVar.a().iterator();
        while (it.hasNext()) {
            jSONArray.put(a(it.next()));
        }
        Unit unit = Unit.INSTANCE;
        jSONObject2.put("childNodes", jSONArray);
        return jSONObject2;
    }
}
