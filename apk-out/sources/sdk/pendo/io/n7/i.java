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
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u0019\u001a\u00020\u0017\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001c\u001a\u00020\u000f¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u000f\u0010\u0007\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\n\u0010\r\u001a\u00060\u000bj\u0002`\fH\u0010¢\u0006\u0004\b\u0005\u0010\u000eR\u001d\u0010\u0014\u001a\u0004\u0018\u00010\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u001f"}, d2 = {"Lsdk/pendo/io/n7/i;", "Lsdk/pendo/io/n7/w;", "Lsdk/pendo/io/n7/p;", "objectFit", "", "a", "Lorg/json/JSONArray;", "c", "()Lorg/json/JSONArray;", "Lorg/json/JSONObject;", "jsonObject", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "styleAttributes", "(Lorg/json/JSONObject;Ljava/lang/StringBuilder;)V", "", "J", "Lkotlin/Lazy;", "h", "()Ljava/lang/String;", "encodedSrc", "K", "Lsdk/pendo/io/n7/p;", "", "id", "zIndex", "Landroid/graphics/Bitmap;", "imageBitmap", "elementName", "<init>", "(IILandroid/graphics/Bitmap;Ljava/lang/String;)V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class i extends w {

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private final Lazy encodedSrc;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    private p objectFit;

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
    public i(int i, int i2, Bitmap imageBitmap, String elementName) {
        super(i, i2, elementName, "img");
        Intrinsics.checkNotNullParameter(imageBitmap, "imageBitmap");
        Intrinsics.checkNotNullParameter(elementName, "elementName");
        this.encodedSrc = LazyKt.lazy(new a(imageBitmap));
        this.objectFit = new p(p.a.CONTAIN);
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
            p pVar = this.objectFit;
            if (pVar != null) {
                styleAttributes.append(pVar.c());
            }
        }
        jsonObject.put("attributes", jSONObjectPut.put("style", styleAttributes.toString()));
    }

    @Override // sdk.pendo.io.n7.w
    public JSONArray c() {
        return new JSONArray();
    }

    public final void a(p objectFit) {
        this.objectFit = objectFit;
    }
}
