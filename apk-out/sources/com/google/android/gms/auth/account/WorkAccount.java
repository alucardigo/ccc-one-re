package com.google.android.gms.auth.account;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.internal.auth.zzh;
import com.google.android.gms.internal.auth.zzr;

/* JADX INFO: loaded from: classes7.dex */
public class WorkAccount {

    /* JADX INFO: renamed from: API, reason: collision with root package name */
    public static final Api<Api.ApiOptions.NoOptions> f197API;
    private static final Api.AbstractClientBuilder<zzr, Api.ApiOptions.NoOptions> CLIENT_BUILDER;
    private static final Api.ClientKey<zzr> CLIENT_KEY;

    @Deprecated
    public static final WorkAccountApi WorkAccountApi;

    public static WorkAccountClient getClient(Activity activity) {
        return new WorkAccountClient(activity);
    }

    public static WorkAccountClient getClient(Context context) {
        return new WorkAccountClient(context);
    }

    private WorkAccount() {
    }

    static {
        Api.ClientKey<zzr> clientKey = new Api.ClientKey<>();
        CLIENT_KEY = clientKey;
        zzf zzfVar = new zzf();
        CLIENT_BUILDER = zzfVar;
        f197API = new Api<>("WorkAccount.API", zzfVar, clientKey);
        WorkAccountApi = new zzh();
    }
}
