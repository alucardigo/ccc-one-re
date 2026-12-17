package com.cccis.cccone.views.workFile.areas.checklistTab.sopItems;

import com.cccis.cccone.businessLogic.IWorkfileBusinessLogic;
import com.cccis.cccone.p002domainobjects.workfile.IWorkfileRepository;
import com.cccis.framework.ui.android.ApplicationDialog;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class ChecklistSopItemsListModel_MembersInjector implements MembersInjector<ChecklistSopItemsListModel> {
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<IWorkfileBusinessLogic> workfileBusinessLogicProvider;
    private final Provider<IWorkfileRepository> workfileRepositoryProvider;

    private ChecklistSopItemsListModel_MembersInjector(Provider<ApplicationDialog> provider, Provider<IWorkfileRepository> provider2, Provider<IWorkfileBusinessLogic> provider3) {
        this.appDialogProvider = provider;
        this.workfileRepositoryProvider = provider2;
        this.workfileBusinessLogicProvider = provider3;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(ChecklistSopItemsListModel checklistSopItemsListModel) {
        injectAppDialog(checklistSopItemsListModel, this.appDialogProvider.get());
        injectWorkfileRepository(checklistSopItemsListModel, this.workfileRepositoryProvider.get());
        injectWorkfileBusinessLogic(checklistSopItemsListModel, this.workfileBusinessLogicProvider.get());
    }

    public static MembersInjector<ChecklistSopItemsListModel> create(Provider<ApplicationDialog> provider, Provider<IWorkfileRepository> provider2, Provider<IWorkfileBusinessLogic> provider3) {
        return new ChecklistSopItemsListModel_MembersInjector(provider, provider2, provider3);
    }

    public static void injectAppDialog(ChecklistSopItemsListModel checklistSopItemsListModel, ApplicationDialog applicationDialog) {
        checklistSopItemsListModel.appDialog = applicationDialog;
    }

    public static void injectWorkfileRepository(ChecklistSopItemsListModel checklistSopItemsListModel, IWorkfileRepository iWorkfileRepository) {
        checklistSopItemsListModel.workfileRepository = iWorkfileRepository;
    }

    public static void injectWorkfileBusinessLogic(ChecklistSopItemsListModel checklistSopItemsListModel, IWorkfileBusinessLogic iWorkfileBusinessLogic) {
        checklistSopItemsListModel.workfileBusinessLogic = iWorkfileBusinessLogic;
    }
}
