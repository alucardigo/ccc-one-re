package com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common;

import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemFragment;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class SopItemBaseModel_MembersInjector<F extends ISopItemFragment> implements MembersInjector<SopItemBaseModel<F>> {
    private final Provider<UserSettingsService> userSettingsServiceProvider;

    private SopItemBaseModel_MembersInjector(Provider<UserSettingsService> provider) {
        this.userSettingsServiceProvider = provider;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(SopItemBaseModel<F> sopItemBaseModel) {
        injectUserSettingsService(sopItemBaseModel, this.userSettingsServiceProvider.get());
    }

    public static <F extends ISopItemFragment> MembersInjector<SopItemBaseModel<F>> create(Provider<UserSettingsService> provider) {
        return new SopItemBaseModel_MembersInjector(provider);
    }

    public static <F extends ISopItemFragment> void injectUserSettingsService(SopItemBaseModel<F> sopItemBaseModel, UserSettingsService userSettingsService) {
        sopItemBaseModel.userSettingsService = userSettingsService;
    }
}
