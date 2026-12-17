package sdk.pendo.io.n7;

import android.graphics.Rect;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import sdk.pendo.io.actions.configurations.GuideTransition;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000Þ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001c\b \u0018\u0000 ?2\u00020\u0001:\u0001\bB)\u0012\u0006\u0010B\u001a\u00020\u0002\u0012\u0006\u0010'\u001a\u00020\u0002\u0012\u0006\u0010E\u001a\u00020\u0011\u0012\u0006\u0010F\u001a\u00020\u0011¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J\u0017\u0010\u0004\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\b\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\tJ\u0010\u0010\b\u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u000bJ\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0002J\u000e\u0010\u000f\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0002J\u000e\u0010\u0010\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0002J\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0002J\u0010\u0010\u0010\u001a\u00020\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011J&\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0002J\u000e\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0002J&\u0010\b\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0002J\u000e\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0002J\u000e\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0002J\u000e\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0002J\u0017\u0010\b\u001a\u00020\u00002\b\u0010\u001c\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\u0005J\u0010\u0010\b\u001a\u00020\u00002\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dJ\u0010\u0010\b\u001a\u00020\u00002\b\u0010 \u001a\u0004\u0018\u00010\u001fJ\u0010\u0010\b\u001a\u00020\u00002\b\u0010!\u001a\u0004\u0018\u00010\u0011J\u0010\u0010\b\u001a\u00020\u00002\b\u0010#\u001a\u0004\u0018\u00010\"J\u0010\u0010\u0010\u001a\u00020\u00002\b\u0010$\u001a\u0004\u0018\u00010\u001dJ\u0010\u0010\b\u001a\u00020\u00002\b\u0010&\u001a\u0004\u0018\u00010%J\u000e\u0010(\u001a\u00020\u00002\u0006\u0010'\u001a\u00020\u0002J\u001f\u0010\b\u001a\u00020+2\u0006\u0010)\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\b\u0010,J\u0017\u0010\b\u001a\u00020\u00002\b\u0010.\u001a\u0004\u0018\u00010-¢\u0006\u0004\b\b\u0010/J\u0017\u0010\u0010\u001a\u00020\u00002\b\u00100\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0010\u0010\u0005J\u0010\u0010\b\u001a\u00020\u00002\b\u00102\u001a\u0004\u0018\u000101J\b\u0010\b\u001a\u000203H\u0016J\u000f\u0010\u0004\u001a\u000204H ¢\u0006\u0004\b\u0004\u00105J\u0013\u00108\u001a\u000606j\u0002`7H\u0010¢\u0006\u0004\b8\u00109J#\u0010\b\u001a\u00020+2\u0006\u0010:\u001a\u0002032\n\u0010;\u001a\u000606j\u0002`7H\u0010¢\u0006\u0004\b\b\u0010<J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00112\u0006\u00100\u001a\u00020\u0002H\u0004J\u0010\u0010>\u001a\u00020\u00112\u0006\u0010=\u001a\u00020\u0002H\u0004J\b\u0010\u0010\u001a\u000203H\u0016R\"\u0010B\u001a\u00020\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\b\u0010?\u001a\u0004\b\u0019\u0010@\"\u0004\b8\u0010AR\u0016\u0010'\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010?R\u0017\u0010E\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0004\u0010C\u001a\u0004\b\u001b\u0010DR\u0014\u0010F\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010CR\u0014\u0010I\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010HR\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010JR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010JR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010KR\u0018\u0010\n\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010LR\u0018\u0010O\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010NR\u0018\u0010R\u001a\u0004\u0018\u00010P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010QR\u0018\u0010U\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010TR\u0018\u0010X\u001a\u0004\u0018\u00010V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010WR\u0018\u0010[\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010ZR\u0018\u0010_\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0018\u0010c\u001a\u0004\u0018\u00010`8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0018\u0010g\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0018\u0010m\u001a\u0004\u0018\u00010j8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\u0018\u0010q\u001a\u0004\u0018\u00010n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010pR\u0018\u0010u\u001a\u0004\u0018\u00010r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010tR\u0018\u0010y\u001a\u0004\u0018\u00010v8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010xR\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010JR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010|R\u0018\u0010 \u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010~R\u0018\u0010!\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u007f\u0010CR\u001a\u0010#\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R\u0019\u0010$\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0082\u0001\u0010|R\u001a\u0010&\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u001a\u0010.\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0019\u00100\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0087\u0001\u0010JR\u001a\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0088\u0001\u0010CR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008a\u0001\u0010CR-\u0010\u008f\u0001\u001a\u0004\u0018\u0001012\t\u0010\u008b\u0001\u001a\u0004\u0018\u0001018\u0000@BX\u0080\u000e¢\u0006\u000f\n\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u0005\b\u0018\u0010\u008e\u0001¨\u0006\u0092\u0001"}, d2 = {"Lsdk/pendo/io/n7/w;", "Lsdk/pendo/io/l7/w;", "", "left", "c", "(Ljava/lang/Integer;)Lsdk/pendo/io/n7/w;", "Lsdk/pendo/io/n7/z;", "width", "a", "Lsdk/pendo/io/n7/h;", "height", "Lsdk/pendo/io/n7/v;", "position", "gravity", "k", "l", "b", "", "flexGrow", "top", "right", "bottom", "j", "i", "g", "f", "h", "e", "backgroundColor", "Lsdk/pendo/io/l7/g;", "backgroundGradient", "Lsdk/pendo/io/l7/c;", "borderWidth", "borderStyle", "Lsdk/pendo/io/l7/a;", "borderColor", "borderGradient", "Lsdk/pendo/io/l7/b;", "borderRadius", "zIndex", "m", "parentLeft", "parentTop", "", "(II)V", "", "opacity", "(Ljava/lang/Float;)Lsdk/pendo/io/n7/w;", "elevation", "Landroid/graphics/Rect;", "locationOnScreen", "Lorg/json/JSONObject;", "Lorg/json/JSONArray;", "()Lorg/json/JSONArray;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "d", "()Ljava/lang/StringBuilder;", "jsonObject", "styleAttributes", "(Lorg/json/JSONObject;Ljava/lang/StringBuilder;)V", TypedValues.Custom.S_COLOR, "n", "I", "()I", "(I)V", "id", "Ljava/lang/String;", "()Ljava/lang/String;", "elementName", "tag", "", "Z", "showDebuggingBorders", "Ljava/lang/Integer;", "Lsdk/pendo/io/n7/z;", "Lsdk/pendo/io/n7/h;", "Lsdk/pendo/io/n7/s;", "Lsdk/pendo/io/n7/s;", "paddingLeft", "Lsdk/pendo/io/n7/t;", "Lsdk/pendo/io/n7/t;", "paddingRight", "Lsdk/pendo/io/n7/u;", "Lsdk/pendo/io/n7/u;", "paddingTop", "Lsdk/pendo/io/n7/r;", "Lsdk/pendo/io/n7/r;", "paddingBottom", "Lsdk/pendo/io/n7/m;", "Lsdk/pendo/io/n7/m;", "marginLeft", "Lsdk/pendo/io/n7/n;", "o", "Lsdk/pendo/io/n7/n;", "marginRight", "Lsdk/pendo/io/n7/o;", "p", "Lsdk/pendo/io/n7/o;", "marginTop", "Lsdk/pendo/io/n7/l;", "q", "Lsdk/pendo/io/n7/l;", "marginBottom", "r", "Lsdk/pendo/io/n7/v;", "Lsdk/pendo/io/n7/k;", "s", "Lsdk/pendo/io/n7/k;", "selfHorizontalAlignment", "Lsdk/pendo/io/n7/b;", "t", "Lsdk/pendo/io/n7/b;", "selfVerticalAlignment", "Lsdk/pendo/io/n7/j;", "u", "Lsdk/pendo/io/n7/j;", "containerHorizontalAlignment", "Lsdk/pendo/io/n7/a;", "v", "Lsdk/pendo/io/n7/a;", "containerVerticalAlignment", "w", "x", "Lsdk/pendo/io/l7/g;", "y", "Lsdk/pendo/io/l7/c;", "z", "A", "Lsdk/pendo/io/l7/a;", "B", "C", "Lsdk/pendo/io/l7/b;", "D", "Ljava/lang/Float;", "E", "F", GuideTransition.GUIDE_TRANSITION_DIRECTION_FIELD, "G", "<set-?>", "H", "Landroid/graphics/Rect;", "()Landroid/graphics/Rect;", "pageBounds", "<init>", "(IILjava/lang/String;Ljava/lang/String;)V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public abstract class w implements sdk.pendo.io.l7.w {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private sdk.pendo.io.l7.a borderColor;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private sdk.pendo.io.l7.g borderGradient;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private sdk.pendo.io.l7.b borderRadius;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private Float opacity;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private Integer elevation;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private String direction;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private String flexGrow;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private Rect pageBounds;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private int id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int zIndex;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final String elementName;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final String tag;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final boolean showDebuggingBorders;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private Integer left;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private Integer top;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private z width;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private h height;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private s paddingLeft;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private t paddingRight;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private u paddingTop;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private r paddingBottom;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private m marginLeft;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private n marginRight;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private o marginTop;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private l marginBottom;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private v position;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private k selfHorizontalAlignment;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private b selfVerticalAlignment;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private j containerHorizontalAlignment;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private a containerVerticalAlignment;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private Integer backgroundColor;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private sdk.pendo.io.l7.g backgroundGradient;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private sdk.pendo.io.l7.c borderWidth;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private String borderStyle;

    public w(int i, int i2, String elementName, String tag) {
        Intrinsics.checkNotNullParameter(elementName, "elementName");
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.id = i;
        this.zIndex = i2;
        this.elementName = elementName;
        this.tag = tag;
        this.showDebuggingBorders = sdk.pendo.io.l7.x.a.j();
        this.position = new v(v.a.ABSOLUTE);
    }

    public void a(JSONObject jsonObject, StringBuilder styleAttributes) throws JSONException {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Intrinsics.checkNotNullParameter(styleAttributes, "styleAttributes");
        jsonObject.put("attributes", new JSONObject().put("data-pendo-element-name", this.elementName).put("style", styleAttributes.toString()));
    }

    public final w b(sdk.pendo.io.l7.g borderGradient) {
        this.borderGradient = borderGradient;
        return this;
    }

    public abstract JSONArray c();

    public final w c(int gravity) {
        a.EnumC0316a enumC0316a;
        int i = gravity & 112;
        if (i != 48) {
            enumC0316a = i != 80 ? a.EnumC0316a.CENTER : a.EnumC0316a.FLEX_END;
        } else {
            enumC0316a = a.EnumC0316a.FLEX_START;
        }
        this.containerVerticalAlignment = new a(enumC0316a);
        return this;
    }

    public StringBuilder d() {
        String str;
        String strC;
        StringBuilder sb;
        String str2;
        String strA;
        StringBuilder sb2 = new StringBuilder();
        Integer num = this.left;
        if (num != null) {
            sb2.append("left: " + num.intValue() + "px; ");
        }
        Integer num2 = this.top;
        if (num2 != null) {
            sb2.append("top: " + num2.intValue() + "px; ");
        }
        z zVar = this.width;
        if (zVar != null) {
            sb2.append(zVar.c());
        }
        h hVar = this.height;
        if (hVar != null) {
            sb2.append(hVar.c());
        }
        b bVar = this.selfVerticalAlignment;
        if (bVar != null) {
            sb2.append(bVar.c());
        }
        k kVar = this.selfHorizontalAlignment;
        if (kVar != null) {
            sb2.append(kVar.c());
        }
        a aVar = this.containerVerticalAlignment;
        if (aVar != null) {
            sb2.append(aVar.c());
        }
        j jVar = this.containerHorizontalAlignment;
        if (jVar != null) {
            sb2.append(jVar.c());
        }
        String str3 = this.direction;
        if (str3 != null) {
            sb2.append("direction: " + str3 + ";");
        }
        v vVar = this.position;
        if (vVar != null) {
            sb2.append(vVar.c());
        }
        s sVar = this.paddingLeft;
        if (sVar != null) {
            sb2.append(sVar.c());
        }
        t tVar = this.paddingRight;
        if (tVar != null) {
            sb2.append(tVar.c());
        }
        u uVar = this.paddingTop;
        if (uVar != null) {
            sb2.append(uVar.c());
        }
        r rVar = this.paddingBottom;
        if (rVar != null) {
            sb2.append(rVar.c());
        }
        m mVar = this.marginLeft;
        if (mVar != null) {
            sb2.append(mVar.c());
        }
        n nVar = this.marginRight;
        if (nVar != null) {
            sb2.append(nVar.c());
        }
        o oVar = this.marginTop;
        if (oVar != null) {
            sb2.append(oVar.c());
        }
        l lVar = this.marginBottom;
        if (lVar != null) {
            sb2.append(lVar.c());
        }
        Integer num3 = this.backgroundColor;
        if (num3 != null) {
            sb2.append("background-color: " + n(num3.intValue()) + "; ");
        }
        sdk.pendo.io.l7.g gVar = this.backgroundGradient;
        if (gVar != null) {
            if (this.backgroundColor == null) {
                sb2.append("background-color: " + n(gVar.a()) + "; ");
            }
            sb2.append("background-image: " + gVar.f() + "; ");
        }
        if (this.showDebuggingBorders) {
            str = "inset 0px 0px 0px 3px " + n(-46986);
        } else {
            sdk.pendo.io.l7.c cVar = this.borderWidth;
            if (cVar != null) {
                if (cVar.e()) {
                    str2 = "border-width: " + cVar.getTop() + "px; ";
                } else {
                    str2 = "border-width: " + cVar.f() + "; ";
                }
                sb2.append(str2);
                sb2.append("border-style: solid; ");
            }
            String str4 = this.borderStyle;
            if (str4 != null) {
                sb2.append("border-style: " + str4 + "; ");
            }
            sdk.pendo.io.l7.a aVar2 = this.borderColor;
            if (aVar2 != null) {
                if (aVar2.b()) {
                    strC = n(aVar2.getTop());
                    sb = new StringBuilder("border-color: ");
                } else {
                    strC = aVar2.c();
                    sb = new StringBuilder("border-color: ");
                }
                sb.append(strC);
                sb.append("; ");
                sb2.append(sb.toString());
            }
            sdk.pendo.io.l7.g gVar2 = this.borderGradient;
            if (gVar2 != null) {
                if (this.borderColor == null) {
                    sb2.append("border-color: " + n(gVar2.a()) + "; ");
                }
                sb2.append("border-image: " + gVar2.f() + " 1; ");
            }
            str = null;
        }
        sdk.pendo.io.l7.b bVar2 = this.borderRadius;
        if (bVar2 != null) {
            sb2.append("border-radius: " + bVar2.e() + "; ");
            sb2.append("box-sizing: border-box; ");
        }
        sb2.append("z-index: " + this.zIndex + "; ");
        Integer num4 = this.elevation;
        if (num4 != null && (strA = a(num4.intValue())) != null) {
            sb2.append("box-shadow: " + strA + "; ");
            if (str != null) {
                str = ((Object) str) + ", " + strA;
            }
        }
        Float f = this.opacity;
        if (f != null) {
            sb2.append("opacity: " + f.floatValue() + "; ");
        }
        if (str != null) {
            sb2.append("box-shadow: " + str + "; ");
        }
        sb2.append("box-sizing: border-box;");
        String str5 = this.flexGrow;
        if (str5 != null) {
            sb2.append("flex-grow: " + str5 + ";");
        }
        return sb2;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getElementName() {
        return this.elementName;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Rect getPageBounds() {
        return this.pageBounds;
    }

    public final w h(int top) {
        this.marginTop = new o(top);
        return this;
    }

    public final w i(int right) {
        this.paddingRight = new t(right);
        return this;
    }

    public final w j(int left) {
        this.paddingLeft = new s(left);
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0015  */
    /* JADX WARN: Code duplicated, block: B:12:0x0018  */
    public final w k(int gravity) {
        k.a aVar;
        int i = gravity & 7;
        if (i == 3) {
            aVar = k.a.START;
        } else if (i == 5) {
            aVar = k.a.END;
        } else if (i == 8388611) {
            aVar = k.a.START;
        } else if (i != 8388613) {
            aVar = k.a.CENTER;
        } else {
            aVar = k.a.END;
        }
        this.selfHorizontalAlignment = new k(aVar);
        this.left = null;
        return this;
    }

    public final w l(int gravity) {
        b.a aVar;
        int i = gravity & 112;
        if (i != 48) {
            aVar = i != 80 ? b.a.CENTER : b.a.FLEX_END;
        } else {
            aVar = b.a.FLEX_START;
        }
        this.selfVerticalAlignment = new b(aVar);
        this.top = null;
        return this;
    }

    public final w m(int zIndex) {
        this.zIndex = zIndex;
        return this;
    }

    protected final String n(int color) {
        String str;
        int i = (color >>> 24) & 255;
        int i2 = (color >>> 16) & 255;
        int i3 = (color >>> 8) & 255;
        int i4 = color & 255;
        if (i < 255) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            str = String.format("#%02X%02X%02X%02X", Arrays.copyOf(new Object[]{Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i)}, 4));
        } else {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            str = String.format("#%02X%02X%02X", Arrays.copyOf(new Object[]{Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)}, 3));
        }
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        return str;
    }

    protected final String a(int elevation) {
        if (elevation < 0) {
            return null;
        }
        float f = elevation;
        float f2 = 0.5f * f;
        return ("0px " + f2 + "px " + (1.0f * f) + "px 0px rgba(0, 0, 0, 0.2)") + ", " + ("0px " + (f * 0.25f) + "px " + f2 + "px 0px rgba(0, 0, 0, 0.14)");
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0015  */
    /* JADX WARN: Code duplicated, block: B:12:0x0018  */
    public final w b(int gravity) {
        j.a aVar;
        int i = gravity & 7;
        if (i == 3) {
            aVar = j.a.FLEX_START;
        } else if (i == 5) {
            aVar = j.a.FLEX_END;
        } else if (i == 8388611) {
            aVar = j.a.FLEX_START;
        } else if (i != 8388613) {
            aVar = j.a.CENTER;
        } else {
            aVar = j.a.FLEX_END;
        }
        this.containerHorizontalAlignment = new j(aVar);
        return this;
    }

    public final w c(Integer left) {
        this.left = left;
        return this;
    }

    public final void d(int i) {
        this.id = i;
    }

    public final w e(int bottom) {
        this.marginBottom = new l(bottom);
        return this;
    }

    public final w f(int right) {
        this.marginRight = new n(right);
        return this;
    }

    public final w g(int left) {
        this.marginLeft = new m(left);
        return this;
    }

    public final void a(int parentLeft, int parentTop) {
        Integer num = this.left;
        this.left = num != null ? Integer.valueOf(num.intValue() - parentLeft) : null;
        Integer num2 = this.top;
        this.top = num2 != null ? Integer.valueOf(num2.intValue() - parentTop) : null;
    }

    public final w b(Integer elevation) {
        this.elevation = elevation;
        return this;
    }

    public final w a(Integer backgroundColor) {
        this.backgroundColor = backgroundColor;
        return this;
    }

    public final w b(String flexGrow) {
        this.flexGrow = flexGrow;
        return this;
    }

    public final w a(sdk.pendo.io.l7.g backgroundGradient) {
        this.backgroundGradient = backgroundGradient;
        return this;
    }

    public final w b(int left, int top, int right, int bottom) {
        if (left != 0) {
            this.paddingLeft = new s(left);
        }
        if (top != 0) {
            this.paddingTop = new u(top);
        }
        if (right != 0) {
            this.paddingRight = new t(right);
        }
        if (bottom != 0) {
            this.paddingBottom = new r(bottom);
        }
        return this;
    }

    public final w a(sdk.pendo.io.l7.a borderColor) {
        this.borderColor = borderColor;
        return this;
    }

    @Override // sdk.pendo.io.l7.w
    public JSONObject b() {
        return new JSONObject();
    }

    public final w a(sdk.pendo.io.l7.b borderRadius) {
        this.borderRadius = borderRadius;
        return this;
    }

    public final w a(String borderStyle) {
        this.borderStyle = borderStyle;
        return this;
    }

    public final w a(sdk.pendo.io.l7.c borderWidth) {
        this.borderWidth = borderWidth;
        return this;
    }

    public final w a(h height) {
        this.height = height;
        return this;
    }

    public final w a(Rect locationOnScreen) {
        this.pageBounds = locationOnScreen != null ? new Rect(locationOnScreen) : null;
        this.left = locationOnScreen != null ? Integer.valueOf(locationOnScreen.left) : null;
        this.top = locationOnScreen != null ? Integer.valueOf(locationOnScreen.top) : null;
        if (locationOnScreen != null) {
            this.width = new z(Integer.valueOf(locationOnScreen.right), z.a.LENGTH);
        }
        if (locationOnScreen != null) {
            this.height = new h(Integer.valueOf(locationOnScreen.bottom), h.a.LENGTH);
        }
        return this;
    }

    public final w a(int left, int top, int right, int bottom) {
        if (left != 0) {
            this.marginLeft = new m(left);
        }
        if (top != 0) {
            this.marginTop = new o(top);
        }
        if (right != 0) {
            this.marginRight = new n(right);
        }
        if (bottom != 0) {
            this.marginBottom = new l(bottom);
        }
        return this;
    }

    public final w a(Float opacity) {
        this.opacity = opacity;
        return this;
    }

    public final w a(v position) {
        this.position = position;
        return this;
    }

    public final w a(z width) {
        this.width = width;
        return this;
    }

    @Override // sdk.pendo.io.l7.w
    public JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", this.id);
        jSONObject.put("type", sdk.pendo.io.l7.l.ELEMENT.getValue());
        jSONObject.put("tagName", this.tag);
        a(jSONObject, d());
        jSONObject.put("childNodes", c());
        return jSONObject;
    }
}
