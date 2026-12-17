package com.cccis.cccone.views.workFile.areas.vehicleOption.pdf;

import android.graphics.pdf.PdfRenderer;
import android.os.ParcelFileDescriptor;
import androidx.lifecycle.ViewModel;
import com.cccis.cccone.constants.EventNames;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.api.Tracer;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PdfViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u0011J\u0014\u0010\u0017\u001a\u00020\u00162\n\u0010\u0018\u001a\u00060\u0019j\u0002`\u001aH\u0002R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u001b"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/vehicleOption/pdf/PdfViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "pdfRenderer", "Landroid/graphics/pdf/PdfRenderer;", "getPdfRenderer", "()Landroid/graphics/pdf/PdfRenderer;", "setPdfRenderer", "(Landroid/graphics/pdf/PdfRenderer;)V", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "getAnalyticsService", "()Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "setAnalyticsService", "(Lcom/cccis/framework/core/common/analytics/IAnalyticsService;)V", "file", "Ljava/io/File;", "getFile", "()Ljava/io/File;", "setFile", "(Ljava/io/File;)V", "", "throwExceptionForPdfRenderer", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PdfViewModel extends ViewModel {
    public static final int $stable = 8;
    private IAnalyticsService analyticsService;
    private File file;
    private PdfRenderer pdfRenderer;

    public final PdfRenderer getPdfRenderer() {
        return this.pdfRenderer;
    }

    public final void setPdfRenderer(PdfRenderer pdfRenderer) {
        this.pdfRenderer = pdfRenderer;
    }

    public final IAnalyticsService getAnalyticsService() {
        return this.analyticsService;
    }

    public final void setAnalyticsService(IAnalyticsService iAnalyticsService) {
        this.analyticsService = iAnalyticsService;
    }

    public final File getFile() {
        return this.file;
    }

    public final void setFile(File file) {
        this.file = file;
    }

    public final void getPdfRenderer(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        this.file = file;
        try {
            this.pdfRenderer = new PdfRenderer(ParcelFileDescriptor.open(file, 268435456));
        } catch (Exception e) {
            IAnalyticsService iAnalyticsService = this.analyticsService;
            if (iAnalyticsService != null) {
                iAnalyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_VEHICLE_OPTIONS, EventNames.EVENT_NAME_VEHICLE_OPTION_ERROR_VER, null);
            }
            throwExceptionForPdfRenderer(e);
        }
    }

    private final void throwExceptionForPdfRenderer(Exception exception) {
        String localizedMessage;
        if (exception instanceof FileNotFoundException) {
            localizedMessage = ((FileNotFoundException) exception).getLocalizedMessage();
        } else if (exception instanceof SecurityException) {
            localizedMessage = ((SecurityException) exception).getLocalizedMessage();
        } else {
            localizedMessage = exception instanceof IOException ? ((IOException) exception).getLocalizedMessage() : exception.getLocalizedMessage();
        }
        Tracer.traceDebug("PDF Renderer exception", localizedMessage);
    }
}
