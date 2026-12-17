package com.cccis.cccone.views.home.timeclock;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes6.dex */
public final class TimeClockHomeCardTileViewModel_Factory implements Factory<TimeClockHomeCardTileViewModel> {
    @Override // javax.inject.Provider, jakarta.inject.Provider
    public TimeClockHomeCardTileViewModel get() {
        return newInstance();
    }

    public static TimeClockHomeCardTileViewModel_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static TimeClockHomeCardTileViewModel newInstance() {
        return new TimeClockHomeCardTileViewModel();
    }

    private static final class InstanceHolder {
        static final TimeClockHomeCardTileViewModel_Factory INSTANCE = new TimeClockHomeCardTileViewModel_Factory();

        private InstanceHolder() {
        }
    }
}
