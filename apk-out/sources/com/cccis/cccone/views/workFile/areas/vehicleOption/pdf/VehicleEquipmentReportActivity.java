package com.cccis.cccone.views.workFile.areas.vehicleOption.pdf;

import android.graphics.pdf.PdfRenderer;
import android.os.Bundle;
import android.print.PrintAttributes;
import android.print.PrintManager;
import android.util.DisplayMetrics;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.PinchToZoomRecyclerView;
import com.cccis.cccone.app.ui.edgeToEdge.EdgeToEdgeUtil;
import com.cccis.cccone.app.ui.pdf.PDFViewerActivityKt;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.views.workFile.common.WorkfileActivityBase;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.caching.FileSystemCache;
import java.io.File;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VehicleEquipmentReportActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0014J\b\u0010\u0018\u001a\u00020\u0015H\u0002J\b\u0010\u0019\u001a\u00020\u0015H\u0002J\b\u0010\u001a\u001a\u00020\u0015H\u0002J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0010\u0010\u001f\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020!H\u0016J\u0010\u0010\"\u001a\u00020\u00152\u0006\u0010#\u001a\u00020$H\u0002J\b\u0010%\u001a\u00020\u0015H\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u000f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006&"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/vehicleOption/pdf/VehicleEquipmentReportActivity;", "Lcom/cccis/cccone/views/workFile/common/WorkfileActivityBase;", "<init>", "()V", "rvPdfView", "Lcom/cccis/cccone/app/ui/PinchToZoomRecyclerView;", "pdfReaderAdapter", "Lcom/cccis/cccone/views/workFile/areas/vehicleOption/pdf/PdfReaderAdapter;", "printManager", "Landroid/print/PrintManager;", "viewModel", "Lcom/cccis/cccone/views/workFile/areas/vehicleOption/pdf/PdfViewModel;", "cacheKey", "", "fileSystemCache", "Lcom/cccis/framework/core/common/caching/FileSystemCache;", "getFileSystemCache", "()Lcom/cccis/framework/core/common/caching/FileSystemCache;", "setFileSystemCache", "(Lcom/cccis/framework/core/common/caching/FileSystemCache;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "initPrintManager", "initViewModel", "setAdapter", "onCreateOptionsMenu", "", "menu", "Landroid/view/Menu;", "onOptionsItemSelected", "item", "Landroid/view/MenuItem;", "takeActionForPdfRendererNotNull", "pdfRenderer", "Landroid/graphics/pdf/PdfRenderer;", "onDestroy", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VehicleEquipmentReportActivity extends WorkfileActivityBase {
    public static final int $stable = 8;
    private String cacheKey;

    @Inject
    public FileSystemCache<?> fileSystemCache;
    private PdfReaderAdapter pdfReaderAdapter;
    private PrintManager printManager;
    private PinchToZoomRecyclerView rvPdfView;
    private PdfViewModel viewModel;

    public final FileSystemCache<?> getFileSystemCache() {
        FileSystemCache<?> fileSystemCache = this.fileSystemCache;
        if (fileSystemCache != null) {
            return fileSystemCache;
        }
        Intrinsics.throwUninitializedPropertyAccessException("fileSystemCache");
        return null;
    }

    public final void setFileSystemCache(FileSystemCache<?> fileSystemCache) {
        Intrinsics.checkNotNullParameter(fileSystemCache, "<set-?>");
        this.fileSystemCache = fileSystemCache;
    }

    @Override // com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pdf);
        EdgeToEdgeUtil.configureSystemBarsColor$default(EdgeToEdgeUtil.INSTANCE, this, R.color.white, false, 4, null);
        initViewModel();
        initPrintManager();
        String stringExtra = getIntent().getStringExtra(PDFViewerActivityKt.PDFViewerFileCacheKey);
        if (stringExtra != null) {
            this.cacheKey = stringExtra;
            setAdapter();
        }
    }

    private final void initPrintManager() {
        Object systemService = getSystemService("print");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.print.PrintManager");
        this.printManager = (PrintManager) systemService;
    }

    private final void initViewModel() {
        PdfViewModel pdfViewModel = (PdfViewModel) new ViewModelProvider(this).get(PdfViewModel.class);
        this.viewModel = pdfViewModel;
        if (pdfViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            pdfViewModel = null;
        }
        pdfViewModel.setAnalyticsService(getAnalyticsService());
    }

    private final void setAdapter() {
        if (this.viewModel == null || this.cacheKey == null) {
            return;
        }
        FileSystemCache<?> fileSystemCache = getFileSystemCache();
        String str = this.cacheKey;
        Intrinsics.checkNotNull(str);
        File fileForKey = fileSystemCache.getFileForKey(str);
        Intrinsics.checkNotNullExpressionValue(fileForKey, "getFileForKey(...)");
        View viewFindViewById = findViewById(R.id.rvPdfView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.rvPdfView = (PinchToZoomRecyclerView) viewFindViewById;
        PdfViewModel pdfViewModel = this.viewModel;
        PdfViewModel pdfViewModel2 = null;
        if (pdfViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            pdfViewModel = null;
        }
        pdfViewModel.getPdfRenderer(fileForKey);
        PdfViewModel pdfViewModel3 = this.viewModel;
        if (pdfViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            pdfViewModel2 = pdfViewModel3;
        }
        PdfRenderer pdfRenderer = pdfViewModel2.getPdfRenderer();
        if (pdfRenderer != null) {
            takeActionForPdfRendererNotNull(pdfRenderer);
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        getMenuInflater().inflate(R.menu.menu_printer, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() == R.id.printer) {
            PrintManager printManager = null;
            getAnalyticsService().mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_VEHICLE_OPTIONS, EventNames.EVENT_NAME_VEHICLE_OPTION_VER_PRINT, null);
            PdfViewModel pdfViewModel = this.viewModel;
            if (pdfViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                pdfViewModel = null;
            }
            File file = pdfViewModel.getFile();
            if (file == null) {
                return true;
            }
            try {
                PdfDocumentAdapter pdfDocumentAdapter = new PdfDocumentAdapter(file);
                PrintManager printManager2 = this.printManager;
                if (printManager2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("printManager");
                } else {
                    printManager = printManager2;
                }
                Intrinsics.checkNotNull(printManager.print("print_PDF", pdfDocumentAdapter, new PrintAttributes.Builder().build()));
                return true;
            } catch (Exception e) {
                Tracer.traceDebug("Can't print the pdf file", e.getLocalizedMessage(), e);
                Unit unit = Unit.INSTANCE;
                return true;
            }
        }
        return super.onOptionsItemSelected(item);
    }

    private final void takeActionForPdfRendererNotNull(PdfRenderer pdfRenderer) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        int i = displayMetrics.widthPixels;
        PinchToZoomRecyclerView pinchToZoomRecyclerView = this.rvPdfView;
        PdfReaderAdapter pdfReaderAdapter = null;
        if (pinchToZoomRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvPdfView");
            pinchToZoomRecyclerView = null;
        }
        pinchToZoomRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.pdfReaderAdapter = new PdfReaderAdapter(pdfRenderer, i);
        PinchToZoomRecyclerView pinchToZoomRecyclerView2 = this.rvPdfView;
        if (pinchToZoomRecyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvPdfView");
            pinchToZoomRecyclerView2 = null;
        }
        PdfReaderAdapter pdfReaderAdapter2 = this.pdfReaderAdapter;
        if (pdfReaderAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pdfReaderAdapter");
        } else {
            pdfReaderAdapter = pdfReaderAdapter2;
        }
        pinchToZoomRecyclerView2.setAdapter(pdfReaderAdapter);
    }

    @Override // com.cccis.cccone.views.workFile.common.WorkfileActivityBase, com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        String str = this.cacheKey;
        if (str != null && getFileSystemCache().remove(str)) {
            Tracer.traceDebug("Successfully removed cached VER pdf file", new Object[0]);
        }
        PdfViewModel pdfViewModel = this.viewModel;
        if (pdfViewModel != null) {
            if (pdfViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                pdfViewModel = null;
            }
            PdfRenderer pdfRenderer = pdfViewModel.getPdfRenderer();
            if (pdfRenderer != null) {
                pdfRenderer.close();
            }
        }
    }
}
