package com.cccis.cccone.services.applicationMigration;

/* JADX INFO: loaded from: classes6.dex */
public interface ApplicationMigrationService {
    void execute();

    void registerStep(ApplicationMigrationStep applicationMigrationStep);
}
