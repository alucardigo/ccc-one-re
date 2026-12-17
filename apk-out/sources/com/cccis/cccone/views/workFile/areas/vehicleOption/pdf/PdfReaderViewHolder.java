package com.cccis.cccone.views.workFile.areas.vehicleOption.pdf;

import android.graphics.pdf.PdfRenderer;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PdfReaderAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/vehicleOption/pdf/PdfReaderViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "pdfRenderer", "Landroid/graphics/pdf/PdfRenderer;", "pageWidth", "", "<init>", "(Landroid/view/View;Landroid/graphics/pdf/PdfRenderer;I)V", "setPdfPage", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PdfReaderViewHolder extends RecyclerView.ViewHolder {
    public static final int $stable = 8;
    private final int pageWidth;
    private final PdfRenderer pdfRenderer;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PdfReaderViewHolder(View itemView, PdfRenderer pdfRenderer, int i) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(pdfRenderer, "pdfRenderer");
        this.pdfRenderer = pdfRenderer;
        this.pageWidth = i;
    }

    public final void setPdfPage() {
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.ImageView");
        PdfRenderer.Page pageOpenPage = this.pdfRenderer.openPage(getAdapterPosition());
        Intrinsics.checkNotNullExpressionValue(pageOpenPage, "openPage(...)");
        ((ImageView) view).setImageBitmap(PdfReaderAdapterKt.renderAndClose(pageOpenPage, this.pageWidth));
    }
}
