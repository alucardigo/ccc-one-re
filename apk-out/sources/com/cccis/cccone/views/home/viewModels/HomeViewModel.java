package com.cccis.cccone.views.home.viewModels;

import android.os.Bundle;
import com.cccis.cccone.app.ui.IRefreshableContent;
import com.cccis.cccone.p002domainobjects.ClientDeploymentFeatureCodes;
import com.cccis.cccone.services.clientFeature.IClientFeatureService;
import com.cccis.cccone.services.feedback.IAppReviewService;
import com.cccis.cccone.views.home.home_main.quickSearch.QuickSearchItemViewModel;
import com.cccis.cccone.views.home.home_main.quickSearch.QuickSearchViewModel;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.cccis.framework.core.android.objectModel.IDisposable;
import com.cccis.framework.core.android.objectModel.IInstanceStateRestorable;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.threeten.bp.Duration;
import org.threeten.bp.LocalDateTime;

/* JADX INFO: compiled from: HomeViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B-\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0016J\u0012\u0010!\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\"0\u0005H\u0016J\u0010\u0010#\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020%H\u0016J\u0012\u0010&\u001a\u00020\u001e2\b\u0010'\u001a\u0004\u0018\u00010%H\u0016J\u000e\u0010*\u001a\u00020\u00132\u0006\u0010+\u001a\u00020,R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u000f\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0012\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\u0018\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00168F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0011\u0010(\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006-"}, d2 = {"Lcom/cccis/cccone/views/home/viewModels/HomeViewModel;", "Lcom/cccis/cccone/views/home/viewModels/TileLayoutViewModelBase;", "Lcom/cccis/cccone/views/home/home_main/quickSearch/QuickSearchViewModel$Delegate;", "Lcom/cccis/framework/core/android/objectModel/IInstanceStateRestorable;", "tiles", "", "Lcom/cccis/cccone/views/home/viewModels/TileViewModel;", "appReviewService", "Lcom/cccis/cccone/services/feedback/IAppReviewService;", "networkConnectivityService", "Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "clientFeatureService", "Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;", "<init>", "(Ljava/util/List;Lcom/cccis/cccone/services/feedback/IAppReviewService;Lcom/cccis/framework/core/android/net/NetworkConnectivityService;Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;)V", "searchPlaceHolderText", "", "searchText", "isSearchResultsDisplayed", "", "delegateRef", "Ljava/lang/ref/SoftReference;", "Lcom/cccis/cccone/views/home/viewModels/HomeViewModelDelegate;", "value", "delegate", "getDelegate", "()Lcom/cccis/cccone/views/home/viewModels/HomeViewModelDelegate;", "setDelegate", "(Lcom/cccis/cccone/views/home/viewModels/HomeViewModelDelegate;)V", "onQuickSearchItemSelected", "", "item", "Lcom/cccis/cccone/views/home/home_main/quickSearch/QuickSearchItemViewModel;", "getRefreshableContentList", "Lcom/cccis/cccone/app/ui/IRefreshableContent;", "saveInstanceState", "outState", "Landroid/os/Bundle;", "restoreInstanceState", "savedState", "isAppReviewEnabled", "()Z", "shouldShowAppReview", "timeSinceHomeLoaded", "Lorg/threeten/bp/Duration;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class HomeViewModel extends TileLayoutViewModelBase implements QuickSearchViewModel.Delegate, IInstanceStateRestorable {
    public static final int $stable = 8;
    private final IAppReviewService appReviewService;
    private final IClientFeatureService clientFeatureService;
    private SoftReference<HomeViewModelDelegate> delegateRef;
    public boolean isSearchResultsDisplayed;
    private final NetworkConnectivityService networkConnectivityService;
    public String searchPlaceHolderText;
    public String searchText;

    public HomeViewModel(List<? extends TileViewModel> tiles, IAppReviewService appReviewService, NetworkConnectivityService networkConnectivityService, IClientFeatureService clientFeatureService) {
        Intrinsics.checkNotNullParameter(tiles, "tiles");
        Intrinsics.checkNotNullParameter(appReviewService, "appReviewService");
        Intrinsics.checkNotNullParameter(networkConnectivityService, "networkConnectivityService");
        Intrinsics.checkNotNullParameter(clientFeatureService, "clientFeatureService");
        this.appReviewService = appReviewService;
        this.networkConnectivityService = networkConnectivityService;
        this.clientFeatureService = clientFeatureService;
        this.searchPlaceHolderText = "Search workfiles";
        this.searchText = "";
        setTiles(new ArrayList(tiles));
    }

    public final HomeViewModelDelegate getDelegate() {
        SoftReference<HomeViewModelDelegate> softReference = this.delegateRef;
        if (softReference != null) {
            return softReference.get();
        }
        return null;
    }

    public final void setDelegate(HomeViewModelDelegate homeViewModelDelegate) {
        Intrinsics.checkNotNull(homeViewModelDelegate);
        this.delegateRef = new SoftReference<>(homeViewModelDelegate);
    }

    @Override // com.cccis.cccone.views.home.home_main.quickSearch.QuickSearchViewModel.Delegate
    public void onQuickSearchItemSelected(QuickSearchItemViewModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        String title = item.title;
        Intrinsics.checkNotNullExpressionValue(title, "title");
        this.searchText = title;
        HomeViewModelDelegate delegate = getDelegate();
        if (delegate != null) {
            delegate.updateSearchText(this.searchText);
        }
    }

    @Override // com.cccis.cccone.app.ui.IRefreshableContentLayout
    public List<IRefreshableContent<?>> getRefreshableContentList() {
        List<TileViewModel> tiles = getTiles();
        ArrayList arrayList = new ArrayList();
        for (IDisposable iDisposable : tiles) {
            IRefreshableContent iRefreshableContent = iDisposable instanceof IRefreshableContent ? (IRefreshableContent) iDisposable : null;
            if (iRefreshableContent != null) {
                arrayList.add(iRefreshableContent);
            }
        }
        return arrayList;
    }

    @Override // com.cccis.framework.core.android.objectModel.IInstanceStateRestorable
    public void saveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        outState.putBoolean("isSearchResultsDisplayed", this.isSearchResultsDisplayed);
        outState.putString("searchText", this.searchText);
    }

    @Override // com.cccis.framework.core.android.objectModel.IInstanceStateRestorable
    public void restoreInstanceState(Bundle savedState) {
        if (savedState != null) {
            this.isSearchResultsDisplayed = savedState.getBoolean("isSearchResultsDisplayed", false);
            String string = savedState.getString("searchText", "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.searchText = string;
        }
    }

    public final boolean isAppReviewEnabled() {
        return this.clientFeatureService.isClientFeatureEnabled(ClientDeploymentFeatureCodes.EnableSatisfactionSurvey);
    }

    public final boolean shouldShowAppReview(Duration timeSinceHomeLoaded) {
        Intrinsics.checkNotNullParameter(timeSinceHomeLoaded, "timeSinceHomeLoaded");
        if (timeSinceHomeLoaded.getSeconds() < 60 || !this.networkConnectivityService.isDeviceOnline()) {
            return false;
        }
        LocalDateTime nextAppReviewDate = this.appReviewService.getNextAppReviewDate();
        if (nextAppReviewDate != null) {
            return nextAppReviewDate.isBefore(LocalDateTime.now());
        }
        return true;
    }
}
