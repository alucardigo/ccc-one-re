package sdk.pendo.io.b8;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import com.google.android.gms.common.internal.ImagesContract;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import sdk.pendo.io.logging.PendoLogger;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¨\u0006\u0011"}, d2 = {"Lsdk/pendo/io/b8/b;", "Landroid/text/style/URLSpan;", "Landroid/net/Uri;", "uri", "Landroid/content/Intent;", "a", "Landroid/text/TextPaint;", "drawState", "", "updateDrawState", "Landroid/view/View;", "widget", "onClick", "", ImagesContract.URL, "<init>", "(Ljava/lang/String;)V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class b extends URLSpan {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(String url) {
        super(url);
        Intrinsics.checkNotNullParameter(url, "url");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0023, code lost:
    
        if (r1.equals("smsto") == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002c, code lost:
    
        if (r1.equals("mmsto") != false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0035, code lost:
    
        if (r1.equals("tel") == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003e, code lost:
    
        if (r1.equals("sms") == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0047, code lost:
    
        if (r1.equals("sip") == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0051, code lost:
    
        return new android.content.Intent("android.intent.action.DIAL", r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0058, code lost:
    
        if (r1.equals("mms") == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0061, code lost:
    
        if (r1.equals("mailto") == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x006b, code lost:
    
        return new android.content.Intent("android.intent.action.SENDTO", r2);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final android.content.Intent a(android.net.Uri r2) {
        /*
            r1 = this;
            java.lang.String r1 = r2.getScheme()
            if (r1 == 0) goto L12
            java.util.Locale r0 = java.util.Locale.ROOT
            java.lang.String r1 = r1.toLowerCase(r0)
            java.lang.String r0 = "this as java.lang.String).toLowerCase(Locale.ROOT)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            goto L13
        L12:
            r1 = 0
        L13:
            if (r1 == 0) goto L6c
            int r0 = r1.hashCode()
            switch(r0) {
                case -1081572750: goto L5b;
                case 108243: goto L52;
                case 113882: goto L41;
                case 114009: goto L38;
                case 114715: goto L2f;
                case 104025230: goto L26;
                case 109566356: goto L1d;
                default: goto L1c;
            }
        L1c:
            goto L6c
        L1d:
            java.lang.String r0 = "smsto"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L64
            goto L6c
        L26:
            java.lang.String r0 = "mmsto"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L6c
            goto L64
        L2f:
            java.lang.String r0 = "tel"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L4a
            goto L6c
        L38:
            java.lang.String r0 = "sms"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L64
            goto L6c
        L41:
            java.lang.String r0 = "sip"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L4a
            goto L6c
        L4a:
            android.content.Intent r1 = new android.content.Intent
            java.lang.String r0 = "android.intent.action.DIAL"
            r1.<init>(r0, r2)
            return r1
        L52:
            java.lang.String r0 = "mms"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L64
            goto L6c
        L5b:
            java.lang.String r0 = "mailto"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L64
            goto L6c
        L64:
            android.content.Intent r1 = new android.content.Intent
            java.lang.String r0 = "android.intent.action.SENDTO"
            r1.<init>(r0, r2)
            return r1
        L6c:
            android.content.Intent r1 = new android.content.Intent
            java.lang.String r0 = "android.intent.action.VIEW"
            r1.<init>(r0, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: sdk.pendo.io.b8.b.a(android.net.Uri):android.content.Intent");
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public void onClick(View widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        Context context = widget.getContext();
        String url = getURL();
        Intrinsics.checkNotNullExpressionValue(url, "getURL(...)");
        Uri uri = Uri.parse(url);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
        Intent intentA = a(uri);
        if (!(context instanceof Activity)) {
            intentA.addFlags(268435456);
        }
        try {
            context.startActivity(intentA);
        } catch (Exception e) {
            PendoLogger.i("PNDURLSpan", String.valueOf(e.getMessage()));
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint drawState) {
        Intrinsics.checkNotNullParameter(drawState, "drawState");
        drawState.setUnderlineText(true);
    }
}
