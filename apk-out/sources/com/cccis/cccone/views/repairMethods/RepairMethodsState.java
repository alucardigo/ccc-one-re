package com.cccis.cccone.views.repairMethods;

import com.cccis.cccone.constants.EventNames;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RepairMethodsViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b1\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B§\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0005HÆ\u0003J\t\u00100\u001a\u00020\u0005HÆ\u0003J\t\u00101\u001a\u00020\u0005HÆ\u0003J\t\u00102\u001a\u00020\u0005HÆ\u0003J©\u0001\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u0005HÆ\u0001J\u0014\u00104\u001a\u00020\u00052\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00106\u001a\u000207HÖ\u0081\u0004J\n\u00108\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0017R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0016R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u0011\u0010\u000f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017R\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0017R\u0011\u0010\u0011\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0017R\u0011\u0010\u0012\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0017¨\u00069"}, d2 = {"Lcom/cccis/cccone/views/repairMethods/RepairMethodsState;", "", "baseUrl", "", "isSearchAllowed", "", "didPerformSearch", "isSearchInProgress", "searchTerm", "lastSearchUrl", "mainUrl", "repairMethodsUrl", "modelSelectUrl", LinkHeader.Parameters.Title, "selectedArticleUrl", "didShowModelSelectView", "didShowDetailView", "shouldShowLoadingCloud", "didAutoSelectModel", "<init>", "(Ljava/lang/String;ZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZ)V", "getBaseUrl", "()Ljava/lang/String;", "()Z", "getDidPerformSearch", "getSearchTerm", "getLastSearchUrl", "getMainUrl", "getRepairMethodsUrl", "getModelSelectUrl", "getTitle", "getSelectedArticleUrl", "getDidShowModelSelectView", "getDidShowDetailView", "getShouldShowLoadingCloud", "getDidAutoSelectModel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "equals", "other", "hashCode", "", "toString", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RepairMethodsState {
    public static final int $stable = 0;
    private final String baseUrl;
    private final boolean didAutoSelectModel;
    private final boolean didPerformSearch;
    private final boolean didShowDetailView;
    private final boolean didShowModelSelectView;
    private final boolean isSearchAllowed;
    private final boolean isSearchInProgress;
    private final String lastSearchUrl;
    private final String mainUrl;
    private final String modelSelectUrl;
    private final String repairMethodsUrl;
    private final String searchTerm;
    private final String selectedArticleUrl;
    private final boolean shouldShowLoadingCloud;
    private final String title;

    public RepairMethodsState() {
        this(null, false, false, false, null, null, null, null, null, null, null, false, false, false, false, 32767, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBaseUrl() {
        return this.baseUrl;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getSelectedArticleUrl() {
        return this.selectedArticleUrl;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getDidShowModelSelectView() {
        return this.didShowModelSelectView;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getDidShowDetailView() {
        return this.didShowDetailView;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getShouldShowLoadingCloud() {
        return this.shouldShowLoadingCloud;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getDidAutoSelectModel() {
        return this.didAutoSelectModel;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsSearchAllowed() {
        return this.isSearchAllowed;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getDidPerformSearch() {
        return this.didPerformSearch;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsSearchInProgress() {
        return this.isSearchInProgress;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSearchTerm() {
        return this.searchTerm;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getLastSearchUrl() {
        return this.lastSearchUrl;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getMainUrl() {
        return this.mainUrl;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getRepairMethodsUrl() {
        return this.repairMethodsUrl;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getModelSelectUrl() {
        return this.modelSelectUrl;
    }

    public final RepairMethodsState copy(String baseUrl, boolean isSearchAllowed, boolean didPerformSearch, boolean isSearchInProgress, String searchTerm, String lastSearchUrl, String mainUrl, String repairMethodsUrl, String modelSelectUrl, String title, String selectedArticleUrl, boolean didShowModelSelectView, boolean didShowDetailView, boolean shouldShowLoadingCloud, boolean didAutoSelectModel) {
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(searchTerm, "searchTerm");
        Intrinsics.checkNotNullParameter(title, "title");
        return new RepairMethodsState(baseUrl, isSearchAllowed, didPerformSearch, isSearchInProgress, searchTerm, lastSearchUrl, mainUrl, repairMethodsUrl, modelSelectUrl, title, selectedArticleUrl, didShowModelSelectView, didShowDetailView, shouldShowLoadingCloud, didAutoSelectModel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RepairMethodsState)) {
            return false;
        }
        RepairMethodsState repairMethodsState = (RepairMethodsState) other;
        return Intrinsics.areEqual(this.baseUrl, repairMethodsState.baseUrl) && this.isSearchAllowed == repairMethodsState.isSearchAllowed && this.didPerformSearch == repairMethodsState.didPerformSearch && this.isSearchInProgress == repairMethodsState.isSearchInProgress && Intrinsics.areEqual(this.searchTerm, repairMethodsState.searchTerm) && Intrinsics.areEqual(this.lastSearchUrl, repairMethodsState.lastSearchUrl) && Intrinsics.areEqual(this.mainUrl, repairMethodsState.mainUrl) && Intrinsics.areEqual(this.repairMethodsUrl, repairMethodsState.repairMethodsUrl) && Intrinsics.areEqual(this.modelSelectUrl, repairMethodsState.modelSelectUrl) && Intrinsics.areEqual(this.title, repairMethodsState.title) && Intrinsics.areEqual(this.selectedArticleUrl, repairMethodsState.selectedArticleUrl) && this.didShowModelSelectView == repairMethodsState.didShowModelSelectView && this.didShowDetailView == repairMethodsState.didShowDetailView && this.shouldShowLoadingCloud == repairMethodsState.shouldShowLoadingCloud && this.didAutoSelectModel == repairMethodsState.didAutoSelectModel;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.baseUrl.hashCode() * 31) + Boolean.hashCode(this.isSearchAllowed)) * 31) + Boolean.hashCode(this.didPerformSearch)) * 31) + Boolean.hashCode(this.isSearchInProgress)) * 31) + this.searchTerm.hashCode()) * 31;
        String str = this.lastSearchUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.mainUrl;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.repairMethodsUrl;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.modelSelectUrl;
        int iHashCode5 = (((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.title.hashCode()) * 31;
        String str5 = this.selectedArticleUrl;
        return ((((((((iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31) + Boolean.hashCode(this.didShowModelSelectView)) * 31) + Boolean.hashCode(this.didShowDetailView)) * 31) + Boolean.hashCode(this.shouldShowLoadingCloud)) * 31) + Boolean.hashCode(this.didAutoSelectModel);
    }

    public String toString() {
        return "RepairMethodsState(baseUrl=" + this.baseUrl + ", isSearchAllowed=" + this.isSearchAllowed + ", didPerformSearch=" + this.didPerformSearch + ", isSearchInProgress=" + this.isSearchInProgress + ", searchTerm=" + this.searchTerm + ", lastSearchUrl=" + this.lastSearchUrl + ", mainUrl=" + this.mainUrl + ", repairMethodsUrl=" + this.repairMethodsUrl + ", modelSelectUrl=" + this.modelSelectUrl + ", title=" + this.title + ", selectedArticleUrl=" + this.selectedArticleUrl + ", didShowModelSelectView=" + this.didShowModelSelectView + ", didShowDetailView=" + this.didShowDetailView + ", shouldShowLoadingCloud=" + this.shouldShowLoadingCloud + ", didAutoSelectModel=" + this.didAutoSelectModel + ")";
    }

    public RepairMethodsState(String baseUrl, boolean z, boolean z2, boolean z3, String searchTerm, String str, String str2, String str3, String str4, String title, String str5, boolean z4, boolean z5, boolean z6, boolean z7) {
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(searchTerm, "searchTerm");
        Intrinsics.checkNotNullParameter(title, "title");
        this.baseUrl = baseUrl;
        this.isSearchAllowed = z;
        this.didPerformSearch = z2;
        this.isSearchInProgress = z3;
        this.searchTerm = searchTerm;
        this.lastSearchUrl = str;
        this.mainUrl = str2;
        this.repairMethodsUrl = str3;
        this.modelSelectUrl = str4;
        this.title = title;
        this.selectedArticleUrl = str5;
        this.didShowModelSelectView = z4;
        this.didShowDetailView = z5;
        this.shouldShowLoadingCloud = z6;
        this.didAutoSelectModel = z7;
    }

    public /* synthetic */ RepairMethodsState(String str, boolean z, boolean z2, boolean z3, String str2, String str3, String str4, String str5, String str6, String str7, String str8, boolean z4, boolean z5, boolean z6, boolean z7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? false : z, (i & 4) != 0 ? false : z2, (i & 8) != 0 ? false : z3, (i & 16) == 0 ? str2 : "", (i & 32) != 0 ? null : str3, (i & 64) != 0 ? null : str4, (i & 128) != 0 ? null : str5, (i & 256) != 0 ? null : str6, (i & 512) != 0 ? EventNames.Categories.EVENT_CATEGORY_REPAIR_METHODS : str7, (i & 1024) == 0 ? str8 : null, (i & 2048) != 0 ? false : z4, (i & 4096) != 0 ? false : z5, (i & 8192) != 0 ? false : z6, (i & 16384) != 0 ? false : z7);
    }

    public final String getBaseUrl() {
        return this.baseUrl;
    }

    public final boolean isSearchAllowed() {
        return this.isSearchAllowed;
    }

    public final boolean getDidPerformSearch() {
        return this.didPerformSearch;
    }

    public final boolean isSearchInProgress() {
        return this.isSearchInProgress;
    }

    public final String getSearchTerm() {
        return this.searchTerm;
    }

    public final String getLastSearchUrl() {
        return this.lastSearchUrl;
    }

    public final String getMainUrl() {
        return this.mainUrl;
    }

    public final String getRepairMethodsUrl() {
        return this.repairMethodsUrl;
    }

    public final String getModelSelectUrl() {
        return this.modelSelectUrl;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getSelectedArticleUrl() {
        return this.selectedArticleUrl;
    }

    public final boolean getDidShowModelSelectView() {
        return this.didShowModelSelectView;
    }

    public final boolean getDidShowDetailView() {
        return this.didShowDetailView;
    }

    public final boolean getShouldShowLoadingCloud() {
        return this.shouldShowLoadingCloud;
    }

    public final boolean getDidAutoSelectModel() {
        return this.didAutoSelectModel;
    }
}
