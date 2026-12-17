package com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common;

import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemDetailModel;
import com.cccis.framework.core.android.imaging.BitmapProviderFactory;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class SopItemDetailBaseFragment_MembersInjector<VM extends ISopItemDetailModel> implements MembersInjector<SopItemDetailBaseFragment<VM>> {
    private final Provider<BitmapProviderFactory> bitmapProviderFactoryProvider;

    private SopItemDetailBaseFragment_MembersInjector(Provider<BitmapProviderFactory> provider) {
        this.bitmapProviderFactoryProvider = provider;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(SopItemDetailBaseFragment<VM> sopItemDetailBaseFragment) {
        injectBitmapProviderFactory(sopItemDetailBaseFragment, this.bitmapProviderFactoryProvider.get());
    }

    public static <VM extends ISopItemDetailModel> MembersInjector<SopItemDetailBaseFragment<VM>> create(Provider<BitmapProviderFactory> provider) {
        return new SopItemDetailBaseFragment_MembersInjector(provider);
    }

    public static <VM extends ISopItemDetailModel> void injectBitmapProviderFactory(SopItemDetailBaseFragment<VM> sopItemDetailBaseFragment, BitmapProviderFactory bitmapProviderFactory) {
        sopItemDetailBaseFragment.bitmapProviderFactory = bitmapProviderFactory;
    }
}
