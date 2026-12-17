package com.cccis.cccone.app.file;

import com.cccis.framework.core.common.api.Tracer;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import kotlin.Metadata;
import kotlin.io.ByteStreamsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: FileDownloader.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/cccis/cccone/app/file/FileDownloader;", "", "<init>", "()V", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FileDownloader {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: FileDownloader.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/app/file/FileDownloader$Companion;", "", "<init>", "()V", "downloadFileContentsFromUrl", "", ImagesContract.URL, "Ljava/net/URL;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String downloadFileContentsFromUrl(URL url) throws IOException {
            Intrinsics.checkNotNullParameter(url, "url");
            try {
                InputStream inputStreamOpenStream = FirebasePerfUrlConnection.openStream(url);
                Intrinsics.checkNotNull(inputStreamOpenStream);
                byte[] bytes = ByteStreamsKt.readBytes(inputStreamOpenStream);
                inputStreamOpenStream.close();
                return new String(bytes, Charsets.UTF_8);
            } catch (IOException e) {
                Tracer.traceError(e, "Failed to download file from url: " + url.getPath(), new Object[0]);
                throw e;
            }
        }
    }
}
