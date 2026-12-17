package com.cccis.cccone.views.workFile.areas.overview.viewModels;

import com.cccis.cccone.R;
import com.cccis.cccone.p002domainobjects.Claim;
import com.cccis.cccone.p002domainobjects.ContactType;
import com.cccis.cccone.p002domainobjects.InsuranceCompany;
import com.cccis.cccone.p002domainobjects.WorkfileContact;
import com.cccis.cccone.views.workFile.viewModels.WorkfileCardTitleViewModel;
import com.cccis.framework.core.android.tools.ResourceResolver;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;

/* JADX INFO: compiled from: OverviewInsuranceViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B+\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u001b\u001a\u00020\u000bH\u0016J\u0014\u0010\u001c\u001a\u00020\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0096\u0082\u0004J\n\u0010\u001f\u001a\u00020 H\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0017\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014¨\u0006!"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/overview/viewModels/OverviewInsuranceViewModel;", "Lcom/cccis/cccone/views/workFile/areas/overview/viewModels/ContactCardViewModel;", "Lcom/cccis/cccone/views/workFile/viewModels/WorkfileCardTitleViewModel;", "Lorg/koin/core/component/KoinComponent;", "resolver", "Lcom/cccis/framework/core/android/tools/ResourceResolver;", "claim", "Lcom/cccis/cccone/domainobjects/Claim;", "adjusterContact", "Lcom/cccis/cccone/domainobjects/WorkfileContact;", "hidePII", "", "<init>", "(Lcom/cccis/framework/core/android/tools/ResourceResolver;Lcom/cccis/cccone/domainobjects/Claim;Lcom/cccis/cccone/domainobjects/WorkfileContact;Z)V", "getClaim", "()Lcom/cccis/cccone/domainobjects/Claim;", "carrierName", "", "claimNumber", "getClaimNumber", "()Ljava/lang/String;", "isInsurancePresent", "()Z", "hideClaimNumber", "getHideClaimNumber", LinkHeader.Parameters.Title, "getTitle", "isMenuVisible", "equals", "other", "", "hashCode", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class OverviewInsuranceViewModel extends ContactCardViewModel implements WorkfileCardTitleViewModel, KoinComponent {
    public static final int $stable = 8;
    private final String carrierName;
    private final Claim claim;
    private final String claimNumber;
    private final boolean hideClaimNumber;
    private final boolean isInsurancePresent;
    private final String title;

    public /* synthetic */ OverviewInsuranceViewModel(ResourceResolver resourceResolver, Claim claim, WorkfileContact workfileContact, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(resourceResolver, claim, (i & 4) != 0 ? null : workfileContact, z);
    }

    @Override // org.koin.core.component.KoinComponent
    public /* bridge */ Koin getKoin() {
        return super.getKoin();
    }

    public final Claim getClaim() {
        return this.claim;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OverviewInsuranceViewModel(ResourceResolver resolver, Claim claim, WorkfileContact workfileContact, boolean z) {
        String str;
        super(resolver, workfileContact == null ? new WorkfileContact(null, false, null, null, null, null, null, null, null, null, null, null, null, 8191, null) : workfileContact, null, z, 4, null);
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        Intrinsics.checkNotNullParameter(claim, "claim");
        this.claim = claim;
        InsuranceCompany insuranceCompany = claim.getInsuranceCompany();
        String str2 = insuranceCompany != null ? insuranceCompany.carrierName : null;
        this.carrierName = str2;
        String claimNumber = claim.getClaimNumber();
        this.claimNumber = claimNumber;
        String str3 = str2;
        boolean z2 = ((str3 == null || StringsKt.isBlank(str3)) && StringsKt.isBlank(super.getName())) ? false : true;
        this.isInsurancePresent = z2;
        this.hideClaimNumber = !z2 || (str = claimNumber) == null || StringsKt.isBlank(str);
        this.title = str2 == null ? resolver.getString(R.string.overview_default_title_insurance_card) : str2;
        if (workfileContact != null && workfileContact.getContactType() != ContactType.Adjuster) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }

    public final String getClaimNumber() {
        return this.claimNumber;
    }

    /* JADX INFO: renamed from: isInsurancePresent, reason: from getter */
    public final boolean getIsInsurancePresent() {
        return this.isInsurancePresent;
    }

    public final boolean getHideClaimNumber() {
        return this.hideClaimNumber;
    }

    @Override // com.cccis.cccone.views.workFile.areas.overview.viewModels.ContactCardViewModel, com.cccis.cccone.views.workFile.viewModels.WorkfileCardTitleViewModel
    public String getTitle() {
        return this.title;
    }

    @Override // com.cccis.cccone.views.workFile.areas.overview.viewModels.ContactCardViewModel, com.cccis.cccone.views.workFile.viewModels.WorkfileCardTitleViewModel
    public boolean isMenuVisible() {
        return this.isInsurancePresent;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OverviewInsuranceViewModel)) {
            return false;
        }
        OverviewInsuranceViewModel overviewInsuranceViewModel = (OverviewInsuranceViewModel) other;
        return Intrinsics.areEqual(this.claim, overviewInsuranceViewModel.claim) && Intrinsics.areEqual(getContact(), overviewInsuranceViewModel.getContact());
    }

    public int hashCode() {
        return ((this.claim.hashCode() * 31) + getContact().hashCode()) * 31;
    }
}
