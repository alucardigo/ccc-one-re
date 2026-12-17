package com.cccis.cccone.app.ui.pdf;

import android.content.Intent;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.pdf.PdfRenderer;
import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.print.PrintAttributes;
import android.print.PrintManager;
import android.util.DisplayMetrics;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.cccis.cccone.R;
import com.cccis.cccone.app.BaseRFActivity;
import com.cccis.cccone.app.ui.PinchToZoomRecyclerView;
import com.cccis.cccone.app.ui.edgeToEdge.EdgeToEdgeUtil;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.caching.SecureFileSystemCache;
import com.google.firebase.messaging.Constants;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: PDFViewerActivity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0014J\b\u0010\u001b\u001a\u00020\u0018H\u0002J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\rH\u0002J\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0016J\u0010\u0010#\u001a\u00020 2\u0006\u0010$\u001a\u00020%H\u0016J\"\u0010&\u001a\u00020\u00182\u0006\u0010'\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u00052\b\u0010)\u001a\u0004\u0018\u00010*H\u0014J\u001e\u0010+\u001a\u00020 2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/H\u0082@¢\u0006\u0002\u00100J\b\u00101\u001a\u00020\u0018H\u0002J\u0010\u00102\u001a\u00020\u00182\u0006\u00103\u001a\u00020\u001dH\u0002J\b\u00104\u001a\u00020\u0018H\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\"\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u00128\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u00065"}, d2 = {"Lcom/cccis/cccone/app/ui/pdf/PDFViewerActivity;", "Lcom/cccis/cccone/app/BaseRFActivity;", "<init>", "()V", "SAVE_FILE_REQUEST_CODE", "", "rvPdfView", "Lcom/cccis/cccone/app/ui/PinchToZoomRecyclerView;", "pdfReaderAdapter", "Lcom/cccis/cccone/app/ui/pdf/PDFReaderAdapter;", "printManager", "Landroid/print/PrintManager;", "pdfFile", "Ljava/io/File;", "cacheKey", "", "proposedFileName", "fileSystemCache", "Lcom/cccis/framework/core/common/caching/SecureFileSystemCache;", "getFileSystemCache", "()Lcom/cccis/framework/core/common/caching/SecureFileSystemCache;", "setFileSystemCache", "(Lcom/cccis/framework/core/common/caching/SecureFileSystemCache;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "initPrintManager", "getPdfRenderer", "Landroid/graphics/pdf/PdfRenderer;", "file", "onCreateOptionsMenu", "", "menu", "Landroid/view/Menu;", "onOptionsItemSelected", "item", "Landroid/view/MenuItem;", "onActivityResult", "requestCode", "resultCode", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "Landroid/content/Intent;", "saveFile", "uri", "Landroid/net/Uri;", "pdfData", "", "(Landroid/net/Uri;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onSavePressed", "configurePDFView", "pdfRenderer", "onDestroy", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PDFViewerActivity extends BaseRFActivity {
    public static final int $stable = 8;
    private final int SAVE_FILE_REQUEST_CODE = 1299;
    private String cacheKey;

    @Inject
    public SecureFileSystemCache<?> fileSystemCache;
    private File pdfFile;
    private PDFReaderAdapter pdfReaderAdapter;
    private PrintManager printManager;
    private String proposedFileName;
    private PinchToZoomRecyclerView rvPdfView;

    public final SecureFileSystemCache<?> getFileSystemCache() {
        SecureFileSystemCache<?> secureFileSystemCache = this.fileSystemCache;
        if (secureFileSystemCache != null) {
            return secureFileSystemCache;
        }
        Intrinsics.throwUninitializedPropertyAccessException("fileSystemCache");
        return null;
    }

    public final void setFileSystemCache(SecureFileSystemCache<?> secureFileSystemCache) {
        Intrinsics.checkNotNullParameter(secureFileSystemCache, "<set-?>");
        this.fileSystemCache = secureFileSystemCache;
    }

    @Override // com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pdf);
        EdgeToEdgeUtil.configureSystemBarsColor$default(EdgeToEdgeUtil.INSTANCE, this, R.color.white, false, 4, null);
        initPrintManager();
        String stringExtra = getIntent().getStringExtra(PDFViewerActivityKt.PDFViewerSaveFileNameKey);
        if (stringExtra != null) {
            this.proposedFileName = stringExtra;
        }
        String stringExtra2 = getIntent().getStringExtra(PDFViewerActivityKt.PDFViewerFileCacheKey);
        if (stringExtra2 != null) {
            this.cacheKey = stringExtra2;
            File fileForKey = getFileSystemCache().getFileForKey(stringExtra2);
            Intrinsics.checkNotNullExpressionValue(fileForKey, "getFileForKey(...)");
            this.pdfFile = fileForKey;
            if (fileForKey == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pdfFile");
                fileForKey = null;
            }
            configurePDFView(getPdfRenderer(fileForKey));
        }
    }

    private final void initPrintManager() {
        Object systemService = getSystemService("print");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.print.PrintManager");
        this.printManager = (PrintManager) systemService;
    }

    private final PdfRenderer getPdfRenderer(File file) {
        return new PdfRenderer(ParcelFileDescriptor.open(file, 268435456));
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        getMenuInflater().inflate(R.menu.menu_pdf_viewer, menu);
        Drawable icon = menu.findItem(R.id.save).getIcon();
        if (icon != null) {
            icon.mutate();
            icon.setColorFilter(getResources().getColor(R.color.primaryBlue), PorterDuff.Mode.SRC_IN);
        }
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        int itemId = item.getItemId();
        if (itemId == R.id.save) {
            onSavePressed();
        } else if (itemId == R.id.printer) {
            try {
                File file = this.pdfFile;
                PrintManager printManager = null;
                if (file == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pdfFile");
                    file = null;
                }
                PDFDocumentAdapter pDFDocumentAdapter = new PDFDocumentAdapter(file);
                PrintManager printManager2 = this.printManager;
                if (printManager2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("printManager");
                } else {
                    printManager = printManager2;
                }
                Intrinsics.checkNotNull(printManager.print("print_PDF", pDFDocumentAdapter, new PrintAttributes.Builder().build()));
            } catch (Exception e) {
                Tracer.traceError(e, "Can't print the pdf file", new Object[0]);
            }
        }
        return super.onOptionsItemSelected(item);
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        Uri data2;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode != this.SAVE_FILE_REQUEST_CODE || resultCode != -1 || data == null || (data2 = data.getData()) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getMain(), null, new PDFViewerActivity$onActivityResult$1$1(this, data2, null), 2, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.app.ui.pdf.PDFViewerActivity$saveFile$2, reason: invalid class name */
    /* JADX INFO: compiled from: PDFViewerActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.ui.pdf.PDFViewerActivity$saveFile$2", f = "PDFViewerActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ byte[] $pdfData;
        final /* synthetic */ Uri $uri;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Uri uri, byte[] bArr, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$uri = uri;
            this.$pdfData = bArr;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PDFViewerActivity.this.new AnonymousClass2(this.$uri, this.$pdfData, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws FileNotFoundException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = PDFViewerActivity.this.getContentResolver().openFileDescriptor(this.$uri, "w");
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                return Boxing.boxBoolean(false);
            }
            FileOutputStream fileOutputStream = new FileOutputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
            try {
                fileOutputStream.write(this.$pdfData);
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(fileOutputStream, null);
                return Boxing.boxBoolean(true);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(fileOutputStream, th);
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object saveFile(Uri uri, byte[] bArr, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(uri, bArr, null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.app.ui.pdf.PDFViewerActivity$onSavePressed$1, reason: invalid class name */
    /* JADX INFO: compiled from: PDFViewerActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.ui.pdf.PDFViewerActivity$onSavePressed$1", f = "PDFViewerActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PDFViewerActivity.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                Intent type = new Intent("android.intent.action.CREATE_DOCUMENT").addCategory("android.intent.category.OPENABLE").setType("application/pdf");
                Intrinsics.checkNotNullExpressionValue(type, "setType(...)");
                String str = PDFViewerActivity.this.proposedFileName;
                if (str == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("proposedFileName");
                    str = null;
                }
                type.putExtra("android.intent.extra.TITLE", str);
                PDFViewerActivity pDFViewerActivity = PDFViewerActivity.this;
                pDFViewerActivity.startActivityForResult(type, pDFViewerActivity.SAVE_FILE_REQUEST_CODE);
            } catch (Exception e) {
                PDFViewerActivity.this.getAppDialog().displayError(e, "Failed to save");
            }
            return Unit.INSTANCE;
        }
    }

    private final void onSavePressed() {
        BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getMain(), null, new AnonymousClass1(null), 2, null);
    }

    private final void configurePDFView(PdfRenderer pdfRenderer) {
        View viewFindViewById = findViewById(R.id.rvPdfView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.rvPdfView = (PinchToZoomRecyclerView) viewFindViewById;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        int i = displayMetrics.widthPixels;
        PinchToZoomRecyclerView pinchToZoomRecyclerView = this.rvPdfView;
        PDFReaderAdapter pDFReaderAdapter = null;
        if (pinchToZoomRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvPdfView");
            pinchToZoomRecyclerView = null;
        }
        pinchToZoomRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.pdfReaderAdapter = new PDFReaderAdapter(pdfRenderer, i);
        PinchToZoomRecyclerView pinchToZoomRecyclerView2 = this.rvPdfView;
        if (pinchToZoomRecyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvPdfView");
            pinchToZoomRecyclerView2 = null;
        }
        PDFReaderAdapter pDFReaderAdapter2 = this.pdfReaderAdapter;
        if (pDFReaderAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pdfReaderAdapter");
        } else {
            pDFReaderAdapter = pDFReaderAdapter2;
        }
        pinchToZoomRecyclerView2.setAdapter(pDFReaderAdapter);
    }

    @Override // com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        if (getIntent().getBooleanExtra(PDFViewerActivityKt.PDFViewerShouldRemoveCachedFileKey, true)) {
            SecureFileSystemCache<?> fileSystemCache = getFileSystemCache();
            String str = this.cacheKey;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cacheKey");
                str = null;
            }
            if (fileSystemCache.remove(str)) {
                Tracer.traceInfo("Successfully removed cached pdf file", new Object[0]);
            }
        }
    }
}
