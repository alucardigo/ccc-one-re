package com.cccis.cccone.modules.error;

import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class ErrorReportUploadBackgroundTaskProcessor_Factory implements Factory<ErrorReportUploadBackgroundTaskProcessor> {
    private final Provider<ErrorReportingRestApi> errorReportingRestApiProvider;

    private ErrorReportUploadBackgroundTaskProcessor_Factory(Provider<ErrorReportingRestApi> provider) {
        this.errorReportingRestApiProvider = provider;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public ErrorReportUploadBackgroundTaskProcessor get() {
        return newInstance(this.errorReportingRestApiProvider.get());
    }

    public static ErrorReportUploadBackgroundTaskProcessor_Factory create(Provider<ErrorReportingRestApi> provider) {
        return new ErrorReportUploadBackgroundTaskProcessor_Factory(provider);
    }

    public static ErrorReportUploadBackgroundTaskProcessor newInstance(ErrorReportingRestApi errorReportingRestApi) {
        return new ErrorReportUploadBackgroundTaskProcessor(errorReportingRestApi);
    }
}
