package com.cccis.cccone.app.ui;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes6.dex */
public final class DialogErrorLogger_Factory implements Factory<DialogErrorLogger> {
    @Override // javax.inject.Provider, jakarta.inject.Provider
    public DialogErrorLogger get() {
        return newInstance();
    }

    public static DialogErrorLogger_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DialogErrorLogger newInstance() {
        return new DialogErrorLogger();
    }

    private static final class InstanceHolder {
        static final DialogErrorLogger_Factory INSTANCE = new DialogErrorLogger_Factory();

        private InstanceHolder() {
        }
    }
}
