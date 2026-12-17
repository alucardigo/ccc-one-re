package com.cccis.cccone.views.home.home_main.ccc_news;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes6.dex */
public final class CCCNewsViewModel_Factory implements Factory<CCCNewsViewModel> {
    @Override // javax.inject.Provider, jakarta.inject.Provider
    public CCCNewsViewModel get() {
        return newInstance();
    }

    public static CCCNewsViewModel_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CCCNewsViewModel newInstance() {
        return new CCCNewsViewModel();
    }

    private static final class InstanceHolder {
        static final CCCNewsViewModel_Factory INSTANCE = new CCCNewsViewModel_Factory();

        private InstanceHolder() {
        }
    }
}
