package com.cccis.cccone.views.home.appointments.item;

import com.cccis.framework.core.android.tools.ITimeFormatProvider;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class AppointmentItemViewModel_MembersInjector implements MembersInjector<AppointmentItemViewModel> {
    private final Provider<ITimeFormatProvider> timeFormatterProvider;

    private AppointmentItemViewModel_MembersInjector(Provider<ITimeFormatProvider> provider) {
        this.timeFormatterProvider = provider;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(AppointmentItemViewModel appointmentItemViewModel) {
        injectTimeFormatter(appointmentItemViewModel, this.timeFormatterProvider.get());
    }

    public static MembersInjector<AppointmentItemViewModel> create(Provider<ITimeFormatProvider> provider) {
        return new AppointmentItemViewModel_MembersInjector(provider);
    }

    public static void injectTimeFormatter(AppointmentItemViewModel appointmentItemViewModel, ITimeFormatProvider iTimeFormatProvider) {
        appointmentItemViewModel.timeFormatter = iTimeFormatProvider;
    }
}
