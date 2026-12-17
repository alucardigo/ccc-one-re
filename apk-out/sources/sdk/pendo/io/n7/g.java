package sdk.pendo.io.n7;

import android.graphics.Bitmap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0015\u001a\u00020\u0013\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0018\u001a\u00020\r¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u0003\u001a\u00020\u0002H\u0010¢\u0006\u0004\b\u0003\u0010\u0004J#\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\n\u0010\t\u001a\u00060\u0007j\u0002`\bH\u0010¢\u0006\u0004\b\u000b\u0010\fR\u001d\u0010\u0012\u001a\u0004\u0018\u00010\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001b"}, d2 = {"Lsdk/pendo/io/n7/g;", "Lsdk/pendo/io/n7/y;", "Lorg/json/JSONArray;", "c", "()Lorg/json/JSONArray;", "Lorg/json/JSONObject;", "jsonObject", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "styleAttributes", "", "a", "(Lorg/json/JSONObject;Ljava/lang/StringBuilder;)V", "", "W", "Lkotlin/Lazy;", "h", "()Ljava/lang/String;", "encodedSrc", "", "id", "zIndex", "Landroid/graphics/Bitmap;", "imageBitmap", "elementName", "<init>", "(IILandroid/graphics/Bitmap;Ljava/lang/String;)V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class g extends y {

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private final Lazy encodedSrc;

    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 9, 0})
    static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Bitmap bitmap) {
            super(0);
            this.a = bitmap;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return sdk.pendo.io.d7.b.a(this.a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(int i, int i2, Bitmap imageBitmap, String elementName) {
        super(i, i2, elementName, "img");
        Intrinsics.checkNotNullParameter(imageBitmap, "imageBitmap");
        Intrinsics.checkNotNullParameter(elementName, "elementName");
        this.encodedSrc = LazyKt.lazy(new a(imageBitmap));
    }

    private final String h() {
        return (String) this.encodedSrc.getValue();
    }

    @Override // sdk.pendo.io.n7.w
    public void a(JSONObject jsonObject, StringBuilder styleAttributes) throws JSONException {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Intrinsics.checkNotNullParameter(styleAttributes, "styleAttributes");
        JSONObject jSONObjectPut = new JSONObject().put("data-pendo-element-name", getElementName());
        String strH = h();
        if (strH != null) {
            jSONObjectPut.put("src", "data:image/webp;base64," + strH);
        }
        styleAttributes.append("position: " + v.a.RELATIVE);
        jsonObject.put("attributes", jSONObjectPut.put("style", styleAttributes.toString()));
    }

    @Override // sdk.pendo.io.n7.y, sdk.pendo.io.n7.w
    public JSONArray c() {
        return new JSONArray();
    }
}
