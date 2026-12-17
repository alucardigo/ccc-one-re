package com.cccis.cccone.views.workFile;

import com.cccis.cccone.services.workfile.NotesRestApi;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
public final class WorkfileModule_Companion_ProvideNotesRestApiFactory implements Factory<NotesRestApi> {
    private final Provider<Retrofit> retrofitProvider;

    private WorkfileModule_Companion_ProvideNotesRestApiFactory(Provider<Retrofit> provider) {
        this.retrofitProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public NotesRestApi get() {
        return provideNotesRestApi(this.retrofitProvider.get());
    }

    public static WorkfileModule_Companion_ProvideNotesRestApiFactory create(Provider<Retrofit> provider) {
        return new WorkfileModule_Companion_ProvideNotesRestApiFactory(provider);
    }

    public static NotesRestApi provideNotesRestApi(Retrofit retrofit) {
        return (NotesRestApi) Preconditions.checkNotNullFromProvides(WorkfileModule.INSTANCE.provideNotesRestApi(retrofit));
    }
}
