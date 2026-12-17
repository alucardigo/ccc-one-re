package com.cccis.cccone.services.workfile;

import com.cccis.cccone.services.referenceData.ReferenceDataService;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class NotesServiceFactory_Factory implements Factory<NotesServiceFactory> {
    private final Provider<NotesRestApi> notesRestApiProvider;
    private final Provider<ReferenceDataService> referenceDataServiceProvider;

    private NotesServiceFactory_Factory(Provider<NotesRestApi> provider, Provider<ReferenceDataService> provider2) {
        this.notesRestApiProvider = provider;
        this.referenceDataServiceProvider = provider2;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public NotesServiceFactory get() {
        return newInstance(this.notesRestApiProvider.get(), this.referenceDataServiceProvider.get());
    }

    public static NotesServiceFactory_Factory create(Provider<NotesRestApi> provider, Provider<ReferenceDataService> provider2) {
        return new NotesServiceFactory_Factory(provider, provider2);
    }

    public static NotesServiceFactory newInstance(NotesRestApi notesRestApi, ReferenceDataService referenceDataService) {
        return new NotesServiceFactory(notesRestApi, referenceDataService);
    }
}
