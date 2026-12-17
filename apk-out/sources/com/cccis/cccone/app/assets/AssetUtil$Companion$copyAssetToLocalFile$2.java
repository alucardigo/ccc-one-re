package com.cccis.cccone.app.assets;

import android.content.Context;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AssetUtil.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Ljava/io/File;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.app.assets.AssetUtil$Companion$copyAssetToLocalFile$2", f = "AssetUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class AssetUtil$Companion$copyAssetToLocalFile$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super File>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $sourceAssetPath;
    final /* synthetic */ String $targetFileName;
    final /* synthetic */ String $targetRootPath;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AssetUtil$Companion$copyAssetToLocalFile$2(String str, String str2, String str3, Context context, Continuation<? super AssetUtil$Companion$copyAssetToLocalFile$2> continuation) {
        super(2, continuation);
        this.$targetRootPath = str;
        this.$targetFileName = str2;
        this.$sourceAssetPath = str3;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AssetUtil$Companion$copyAssetToLocalFile$2(this.$targetRootPath, this.$targetFileName, this.$sourceAssetPath, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super File> continuation) {
        return ((AssetUtil$Companion$copyAssetToLocalFile$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        File file = new File(this.$targetRootPath, this.$targetFileName);
        if (!file.exists() || file.length() <= 0) {
            File parentFile = file.getParentFile();
            if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
                IOException iOException = new IOException("Failed to create parent directories for: " + file.getAbsolutePath());
                TracerKt.getTracerX().traceError("Directory creation failed for asset path: " + this.$sourceAssetPath, iOException);
                throw iOException;
            }
            String str = file.getName() + ".";
            if (parentFile == null) {
                parentFile = this.$context.getCacheDir();
            }
            File fileCreateTempFile = File.createTempFile(str, ".tmp", parentFile);
            try {
                InputStream inputStreamOpen = this.$context.getAssets().open(this.$sourceAssetPath);
                try {
                    InputStream inputStream = inputStreamOpen;
                    FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
                    try {
                        Intrinsics.checkNotNull(inputStream);
                        ByteStreamsKt.copyTo$default(inputStream, fileOutputStream, 0, 2, null);
                        CloseableKt.closeFinally(fileOutputStream, null);
                        CloseableKt.closeFinally(inputStreamOpen, null);
                        if (file.exists() && !file.delete()) {
                            throw new IOException("Failed to delete existing file at: " + file.getAbsolutePath());
                        }
                        if (!fileCreateTempFile.renameTo(file)) {
                            throw new IOException("Failed to rename temp file to: " + file.getAbsolutePath());
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(fileOutputStream, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        CloseableKt.closeFinally(inputStreamOpen, th3);
                        throw th4;
                    }
                }
            } catch (IOException e) {
                fileCreateTempFile.delete();
                TracerKt.getTracerX().traceError("Failed to load asset file at path: " + this.$sourceAssetPath, e);
                throw e;
            }
        }
        return file;
    }
}
