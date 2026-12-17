package com.cccis.cccone.modules.workfile.data;

import com.cccis.cccone.modules.workfile.WorkfileCache;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class WorkfileRepository_Factory implements Factory<WorkfileRepository> {
    private final Provider<WorkfileCache> workfileCacheProvider;

    private WorkfileRepository_Factory(Provider<WorkfileCache> provider) {
        this.workfileCacheProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public WorkfileRepository get() {
        return newInstance(this.workfileCacheProvider.get());
    }

    public static WorkfileRepository_Factory create(Provider<WorkfileCache> provider) {
        return new WorkfileRepository_Factory(provider);
    }

    public static WorkfileRepository newInstance(WorkfileCache workfileCache) {
        return new WorkfileRepository(workfileCache);
    }
}
