package com.google.android.gms.auth.api;

import com.google.android.gms.auth.api.proxy.ProxyApi;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.internal.auth.zzak;
import com.google.android.gms.internal.auth.zzar;

/* JADX INFO: loaded from: classes7.dex */
public final class AuthProxy {

    /* JADX INFO: renamed from: API, reason: collision with root package name */
    public static final Api<AuthProxyOptions> f198API;
    public static final ProxyApi ProxyApi;
    private static final Api.ClientKey<zzak> zzah;
    private static final Api.AbstractClientBuilder<zzak, AuthProxyOptions> zzai;

    static {
        Api.ClientKey<zzak> clientKey = new Api.ClientKey<>();
        zzah = clientKey;
        zza zzaVar = new zza();
        zzai = zzaVar;
        f198API = new Api<>("Auth.PROXY_API", zzaVar, clientKey);
        ProxyApi = new zzar();
    }
}
