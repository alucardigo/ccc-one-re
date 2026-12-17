package com.cccis.cccone.views.home.workfileSearch.viewModels;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes6.dex */
public final class TipTileViewModel_Factory implements Factory<TipTileViewModel> {
    @Override // javax.inject.Provider, jakarta.inject.Provider
    public TipTileViewModel get() {
        return newInstance();
    }

    public static TipTileViewModel_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static TipTileViewModel newInstance() {
        return new TipTileViewModel();
    }

    private static final class InstanceHolder {
        static final TipTileViewModel_Factory INSTANCE = new TipTileViewModel_Factory();

        private InstanceHolder() {
        }
    }
}
