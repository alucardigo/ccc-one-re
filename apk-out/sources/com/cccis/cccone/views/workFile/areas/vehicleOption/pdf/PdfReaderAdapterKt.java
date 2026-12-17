package com.cccis.cccone.views.workFile.areas.vehicleOption.pdf;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.pdf.PdfRenderer;
import kotlin.Metadata;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PdfReaderAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0016\u0010\u0000\u001a\u00020\u0001*\u00060\u0002R\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005\u001a\u0018\u0010\u0006\u001a\u00020\u0001*\u00060\u0002R\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H\u0002¨\u0006\b"}, d2 = {"renderAndClose", "Landroid/graphics/Bitmap;", "Landroid/graphics/pdf/PdfRenderer$Page;", "Landroid/graphics/pdf/PdfRenderer;", "width", "", "createBitmap", "bitmapWidth", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class PdfReaderAdapterKt {
    public static final Bitmap renderAndClose(PdfRenderer.Page page, int i) throws Exception {
        Intrinsics.checkNotNullParameter(page, "<this>");
        PdfRenderer.Page page2 = page;
        try {
            Bitmap bitmapCreateBitmap = createBitmap(page, i);
            page.render(bitmapCreateBitmap, null, null, 1);
            AutoCloseableKt.closeFinally(page2, null);
            return bitmapCreateBitmap;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AutoCloseableKt.closeFinally(page2, th);
                throw th2;
            }
        }
    }

    private static final Bitmap createBitmap(PdfRenderer.Page page, int i) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, (int) ((i / page.getWidth()) * page.getHeight()), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(-1);
        canvas.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, (Paint) null);
        return bitmapCreateBitmap;
    }
}
