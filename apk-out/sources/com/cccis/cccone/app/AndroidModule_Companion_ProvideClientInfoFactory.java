package com.cccis.cccone.app;

import android.content.Context;
import com.cccis.cccone.domainObjects.rfcloud.ClientInfo;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class AndroidModule_Companion_ProvideClientInfoFactory implements Factory<ClientInfo> {
    private final Provider<Context> contextProvider;

    private AndroidModule_Companion_ProvideClientInfoFactory(Provider<Context> provider) {
        this.contextProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public ClientInfo get() {
        return provideClientInfo(this.contextProvider.get());
    }

    public static AndroidModule_Companion_ProvideClientInfoFactory create(Provider<Context> provider) {
        return new AndroidModule_Companion_ProvideClientInfoFactory(provider);
    }

    public static ClientInfo provideClientInfo(Context context) {
        return (ClientInfo) Preconditions.checkNotNullFromProvides(AndroidModule.INSTANCE.provideClientInfo(context));
    }
}
