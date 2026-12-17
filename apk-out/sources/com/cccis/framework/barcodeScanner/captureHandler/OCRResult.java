package com.cccis.framework.barcodeScanner.captureHandler;

import android.graphics.Bitmap;
import io.ktor.http.ContentType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OCRHandler.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/cccis/framework/barcodeScanner/captureHandler/OCRResult;", "", "text", "", ContentType.Image.TYPE, "Landroid/graphics/Bitmap;", "<init>", "(Ljava/lang/String;Landroid/graphics/Bitmap;)V", "getText", "()Ljava/lang/String;", "getImage", "()Landroid/graphics/Bitmap;", "FrameworkBarcodeScanner"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class OCRResult {
    private final Bitmap image;
    private final String text;

    public OCRResult(String text, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
        this.image = bitmap;
    }

    public /* synthetic */ OCRResult(String str, Bitmap bitmap, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : bitmap);
    }

    public final Bitmap getImage() {
        return this.image;
    }

    public final String getText() {
        return this.text;
    }
}
