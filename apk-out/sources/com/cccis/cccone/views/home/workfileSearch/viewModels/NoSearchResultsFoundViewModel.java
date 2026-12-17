package com.cccis.cccone.views.home.workfileSearch.viewModels;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.services.workfile.IWorkfileSearchService;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes6.dex */
public class NoSearchResultsFoundViewModel extends WorkfileSearchBaseViewModel {
    @Override // com.cccis.cccone.views.home.workfileSearch.viewModels.IWorkfileSearchBaseViewModel
    public void refreshContent() {
    }

    @Inject
    public NoSearchResultsFoundViewModel(AppViewModel appViewModel, IWorkfileSearchService iWorkfileSearchService) {
        super(iWorkfileSearchService, appViewModel);
    }
}
