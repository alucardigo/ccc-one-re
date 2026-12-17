package com.cccis.cccone.services.applicationMigration;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes6.dex */
public final class ApplicationMigrationServiceImpl_Factory implements Factory<ApplicationMigrationServiceImpl> {
    @Override // javax.inject.Provider, jakarta.inject.Provider
    public ApplicationMigrationServiceImpl get() {
        return newInstance();
    }

    public static ApplicationMigrationServiceImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ApplicationMigrationServiceImpl newInstance() {
        return new ApplicationMigrationServiceImpl();
    }

    private static final class InstanceHolder {
        static final ApplicationMigrationServiceImpl_Factory INSTANCE = new ApplicationMigrationServiceImpl_Factory();

        private InstanceHolder() {
        }
    }
}
