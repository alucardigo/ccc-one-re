package com.cccis.cccone.views.workFile.areas.overview.viewModels;

import com.cccis.cccone.R;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.p002domainobjects.Claim;
import com.cccis.cccone.p002domainobjects.InsuranceCompany;
import com.cccis.cccone.services.cxpQuickChat.CxpQuickChatApi;
import com.cccis.cccone.services.cxpQuickChat.CxpQuickChatService;
import com.cccis.cccone.services.cxpQuickChat.QuickChatResult;
import com.cccis.framework.core.android.tools.ResourceResolver;
import com.cccis.framework.ui.android.base.BindableViewModel;
import io.ktor.http.LinkHeader;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.hildan.krossbow.stomp.headers.HeaderNames;

/* JADX INFO: compiled from: OverviewQuickChatViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u001e\u001a\u00020\u001fH\u0086@¢\u0006\u0002\u0010 J\t\u0010!\u001a\u00020\u0003HÂ\u0003J\t\u0010\"\u001a\u00020\u0005HÂ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0007HÂ\u0003J\t\u0010$\u001a\u00020\tHÂ\u0003J3\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)HÖ\u0083\u0004J\n\u0010*\u001a\u00020+HÖ\u0081\u0004J\n\u0010,\u001a\u00020\u000fHÖ\u0081\u0004R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0011\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\u00020\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0013R\u0014\u0010\u001a\u001a\u00020\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0013R\u0014\u0010\u001c\u001a\u00020\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0013¨\u0006-"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/overview/viewModels/OverviewQuickChatViewModel;", "Lcom/cccis/framework/ui/android/base/BindableViewModel;", "resolver", "Lcom/cccis/framework/core/android/tools/ResourceResolver;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "quickChatApi", "Lcom/cccis/cccone/services/cxpQuickChat/CxpQuickChatApi;", "claim", "Lcom/cccis/cccone/domainobjects/Claim;", "<init>", "(Lcom/cccis/framework/core/android/tools/ResourceResolver;Lcom/cccis/cccone/app/AppViewModel;Lcom/cccis/cccone/services/cxpQuickChat/CxpQuickChatApi;Lcom/cccis/cccone/domainobjects/Claim;)V", "quickChatService", "Lcom/cccis/cccone/services/cxpQuickChat/CxpQuickChatService;", "carrierName", "", "insurance", LinkHeader.Parameters.Title, "getTitle", "()Ljava/lang/String;", "carrierCode", "claimNumber", "userName", "getUserName", HeaderNames.SESSION, "getSession", "fullName", "getFullName", "shopLicense", "getShopLicense", "getQuickChatLink", "Lcom/cccis/cccone/services/cxpQuickChat/QuickChatResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class OverviewQuickChatViewModel extends BindableViewModel {
    public static final int $stable = 8;
    private final AppViewModel appViewModel;
    private final String carrierCode;
    private final String carrierName;
    private final Claim claim;
    private final String claimNumber;
    private final String insurance;
    private final CxpQuickChatApi quickChatApi;
    private CxpQuickChatService quickChatService;
    private final ResourceResolver resolver;
    private final String title;

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final ResourceResolver getResolver() {
        return this.resolver;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final AppViewModel getAppViewModel() {
        return this.appViewModel;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    private final CxpQuickChatApi getQuickChatApi() {
        return this.quickChatApi;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    private final Claim getClaim() {
        return this.claim;
    }

    public static /* synthetic */ OverviewQuickChatViewModel copy$default(OverviewQuickChatViewModel overviewQuickChatViewModel, ResourceResolver resourceResolver, AppViewModel appViewModel, CxpQuickChatApi cxpQuickChatApi, Claim claim, int i, Object obj) {
        if ((i & 1) != 0) {
            resourceResolver = overviewQuickChatViewModel.resolver;
        }
        if ((i & 2) != 0) {
            appViewModel = overviewQuickChatViewModel.appViewModel;
        }
        if ((i & 4) != 0) {
            cxpQuickChatApi = overviewQuickChatViewModel.quickChatApi;
        }
        if ((i & 8) != 0) {
            claim = overviewQuickChatViewModel.claim;
        }
        return overviewQuickChatViewModel.copy(resourceResolver, appViewModel, cxpQuickChatApi, claim);
    }

    public final OverviewQuickChatViewModel copy(ResourceResolver resolver, AppViewModel appViewModel, CxpQuickChatApi quickChatApi, Claim claim) {
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        Intrinsics.checkNotNullParameter(claim, "claim");
        return new OverviewQuickChatViewModel(resolver, appViewModel, quickChatApi, claim);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OverviewQuickChatViewModel)) {
            return false;
        }
        OverviewQuickChatViewModel overviewQuickChatViewModel = (OverviewQuickChatViewModel) other;
        return Intrinsics.areEqual(this.resolver, overviewQuickChatViewModel.resolver) && Intrinsics.areEqual(this.appViewModel, overviewQuickChatViewModel.appViewModel) && Intrinsics.areEqual(this.quickChatApi, overviewQuickChatViewModel.quickChatApi) && Intrinsics.areEqual(this.claim, overviewQuickChatViewModel.claim);
    }

    public int hashCode() {
        int iHashCode = ((this.resolver.hashCode() * 31) + this.appViewModel.hashCode()) * 31;
        CxpQuickChatApi cxpQuickChatApi = this.quickChatApi;
        return ((iHashCode + (cxpQuickChatApi == null ? 0 : cxpQuickChatApi.hashCode())) * 31) + this.claim.hashCode();
    }

    public String toString() {
        return "OverviewQuickChatViewModel(resolver=" + this.resolver + ", appViewModel=" + this.appViewModel + ", quickChatApi=" + this.quickChatApi + ", claim=" + this.claim + ")";
    }

    public OverviewQuickChatViewModel(ResourceResolver resolver, AppViewModel appViewModel, CxpQuickChatApi cxpQuickChatApi, Claim claim) {
        String str;
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        Intrinsics.checkNotNullParameter(claim, "claim");
        this.resolver = resolver;
        this.appViewModel = appViewModel;
        this.quickChatApi = cxpQuickChatApi;
        this.claim = claim;
        InsuranceCompany insuranceCompany = claim.getInsuranceCompany();
        String string = insuranceCompany != null ? insuranceCompany.carrierName : null;
        this.carrierName = string;
        string = string == null ? resolver.getString(R.string.chat_insurance_company) : string;
        this.insurance = string;
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String upperCase = string.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        this.title = "Chat message received from \n" + upperCase;
        InsuranceCompany insuranceCompany2 = claim.getInsuranceCompany();
        this.carrierCode = (insuranceCompany2 == null || (str = insuranceCompany2.carrierCode) == null) ? "" : str;
        String claimNumber = claim.getClaimNumber();
        this.claimNumber = claimNumber != null ? claimNumber : "";
        if (cxpQuickChatApi != null) {
            this.quickChatService = new CxpQuickChatService(cxpQuickChatApi);
        }
    }

    public final String getTitle() {
        return this.title;
    }

    private final String getUserName() {
        return this.appViewModel.getUser().getUsername();
    }

    private final String getSession() {
        return this.appViewModel.getUser().getSessionKey();
    }

    private final String getFullName() {
        return this.appViewModel.getUser().getLastName() + ", " + this.appViewModel.getUser().getFirstName();
    }

    private final String getShopLicense() {
        String selectedRfLicenseNumber = this.appViewModel.getSelectedRfLicenseNumber();
        Intrinsics.checkNotNullExpressionValue(selectedRfLicenseNumber, "getSelectedRfLicenseNumber(...)");
        return selectedRfLicenseNumber;
    }

    public final Object getQuickChatLink(Continuation<? super QuickChatResult> continuation) {
        CxpQuickChatService cxpQuickChatService = this.quickChatService;
        Intrinsics.checkNotNull(cxpQuickChatService);
        return cxpQuickChatService.getChatLink(this.carrierCode, this.claimNumber, getUserName(), getSession(), getFullName(), getShopLicense(), continuation);
    }
}
