package com.google.android.gms.internal.firebase_ml;

import com.google.firebase.perf.FirebasePerformance;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.URL;
import java.util.Arrays;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: com.google.firebase:firebase-ml-vision@@24.0.3 */
/* JADX INFO: loaded from: classes7.dex */
public final class zzht extends zzhh {
    private static final String[] zzadg;
    private final HostnameVerifier hostnameVerifier;
    private final zzhq zzaec;
    private final SSLSocketFactory zzaed;

    public zzht() {
        this(null, null, null);
    }

    private zzht(zzhq zzhqVar, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier) {
        zzhp zzhpVar;
        if (System.getProperty("com.google.api.client.should_use_proxy") != null) {
            zzhpVar = new zzhp(new Proxy(Proxy.Type.HTTP, new InetSocketAddress(System.getProperty("https.proxyHost"), Integer.parseInt(System.getProperty("https.proxyPort")))));
        } else {
            zzhpVar = new zzhp();
        }
        this.zzaec = zzhpVar;
        this.zzaed = null;
        this.hostnameVerifier = null;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzhh
    public final boolean zzaj(String str) {
        return Arrays.binarySearch(zzadg, str) >= 0;
    }

    @Override // com.google.android.gms.internal.firebase_ml.zzhh
    protected final /* synthetic */ zzhk zzc(String str, String str2) throws IOException {
        Object[] objArr = {str};
        if (!zzaj(str)) {
            throw new IllegalArgumentException(zzms.zzb("HTTP method %s not supported", objArr));
        }
        HttpURLConnection httpURLConnectionZza = this.zzaec.zza(new URL(str2));
        httpURLConnectionZza.setRequestMethod(str);
        if (httpURLConnectionZza instanceof HttpsURLConnection) {
        }
        return new zzhs(httpURLConnectionZza);
    }

    static {
        String[] strArr = {FirebasePerformance.HttpMethod.DELETE, "GET", FirebasePerformance.HttpMethod.HEAD, FirebasePerformance.HttpMethod.OPTIONS, "POST", FirebasePerformance.HttpMethod.PUT, FirebasePerformance.HttpMethod.TRACE};
        zzadg = strArr;
        Arrays.sort(strArr);
    }
}
