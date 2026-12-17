package com.google.android.gms.internal.firebase_ml;

import androidx.collection.SieveCacheKt;
import com.google.firebase.perf.FirebasePerformance;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
/* JADX INFO: loaded from: classes7.dex */
final class zzhs extends zzhk {
    private final HttpURLConnection zzadz;

    zzhs(HttpURLConnection httpURLConnection) {
        this.zzadz = httpURLConnection;
        httpURLConnection.setInstanceFollowRedirects(false);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzhk
    public final void addHeader(String str, String str2) {
        this.zzadz.addRequestProperty(str, str2);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzhk
    public final void zza(int i, int i2) {
        this.zzadz.setReadTimeout(i2);
        this.zzadz.setConnectTimeout(i);
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzhk
    public final zzhj zzgm() throws IOException {
        HttpURLConnection httpURLConnection = this.zzadz;
        if (zzgl() != null) {
            String contentType = getContentType();
            if (contentType != null) {
                addHeader("Content-Type", contentType);
            }
            String contentEncoding = getContentEncoding();
            if (contentEncoding != null) {
                addHeader("Content-Encoding", contentEncoding);
            }
            long contentLength = getContentLength();
            if (contentLength >= 0) {
                httpURLConnection.setRequestProperty("Content-Length", Long.toString(contentLength));
            }
            String requestMethod = httpURLConnection.getRequestMethod();
            if ("POST".equals(requestMethod) || FirebasePerformance.HttpMethod.PUT.equals(requestMethod)) {
                httpURLConnection.setDoOutput(true);
                if (contentLength >= 0 && contentLength <= SieveCacheKt.NodeLinkMask) {
                    httpURLConnection.setFixedLengthStreamingMode((int) contentLength);
                } else {
                    httpURLConnection.setChunkedStreamingMode(0);
                }
                OutputStream outputStream = httpURLConnection.getOutputStream();
                try {
                    zzgl().writeTo(outputStream);
                    outputStream.close();
                } catch (Throwable th) {
                    try {
                        outputStream.close();
                    } catch (IOException unused) {
                    }
                    throw th;
                }
            } else {
                Object[] objArr = {requestMethod};
                if (!(contentLength == 0)) {
                    throw new IllegalArgumentException(zzms.zzb("%s with non-zero content length is not supported", objArr));
                }
            }
        }
        try {
            httpURLConnection.connect();
            return new zzhr(httpURLConnection);
        } catch (Throwable th2) {
            httpURLConnection.disconnect();
            throw th2;
        }
    }
}
