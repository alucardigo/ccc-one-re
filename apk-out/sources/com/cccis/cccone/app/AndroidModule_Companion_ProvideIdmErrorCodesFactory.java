package com.cccis.cccone.app;

import android.content.Context;
import com.cccis.framework.core.android.objectModel.IdmErrorCodes;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class AndroidModule_Companion_ProvideIdmErrorCodesFactory implements Factory<IdmErrorCodes> {
    private final Provider<Context> contextProvider;

    private AndroidModule_Companion_ProvideIdmErrorCodesFactory(Provider<Context> provider) {
        this.contextProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public IdmErrorCodes get() {
        return provideIdmErrorCodes(this.contextProvider.get());
    }

    public static AndroidModule_Companion_ProvideIdmErrorCodesFactory create(Provider<Context> provider) {
        return new AndroidModule_Companion_ProvideIdmErrorCodesFactory(provider);
    }

    public static IdmErrorCodes provideIdmErrorCodes(Context context) {
        return (IdmErrorCodes) Preconditions.checkNotNullFromProvides(AndroidModule.INSTANCE.provideIdmErrorCodes(context));
    }
}
