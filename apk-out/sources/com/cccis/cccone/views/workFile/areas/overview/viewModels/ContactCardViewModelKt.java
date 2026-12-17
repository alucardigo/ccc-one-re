package com.cccis.cccone.views.workFile.areas.overview.viewModels;

import com.cccis.cccone.p002domainobjects.Claim;
import com.cccis.cccone.p002domainobjects.WorkfileContact;
import com.cccis.cccone.services.authorization.AuthorizationService;
import com.cccis.framework.core.android.tools.ResourceResolver;
import java.text.NumberFormat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContactCardViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001a\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"toContactDetails", "Lcom/cccis/cccone/views/workFile/areas/overview/viewModels/OverviewContactDetailsViewModel;", "Lcom/cccis/cccone/views/workFile/areas/overview/viewModels/ContactCardViewModel;", "authorizationService", "Lcom/cccis/cccone/services/authorization/AuthorizationService;", "claim", "Lcom/cccis/cccone/domainobjects/Claim;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ContactCardViewModelKt {
    public static final OverviewContactDetailsViewModel toContactDetails(ContactCardViewModel contactCardViewModel, AuthorizationService authorizationService, Claim claim) {
        Intrinsics.checkNotNullParameter(contactCardViewModel, "<this>");
        Intrinsics.checkNotNullParameter(authorizationService, "authorizationService");
        Intrinsics.checkNotNullParameter(claim, "claim");
        OverviewContactDetailsViewModel.Companion companion = OverviewContactDetailsViewModel.INSTANCE;
        String title = contactCardViewModel.getTitle();
        WorkfileContact contact = contactCardViewModel.getContact();
        Boolean isPrimaryCustomer = contactCardViewModel.getContact().getIsPrimaryCustomer();
        boolean zBooleanValue = isPrimaryCustomer != null ? isPrimaryCustomer.booleanValue() : false;
        ResourceResolver resolver = contactCardViewModel.getResolver();
        NumberFormat currencyInstance = NumberFormat.getCurrencyInstance();
        Intrinsics.checkNotNullExpressionValue(currencyInstance, "getCurrencyInstance(...)");
        NumberFormat percentInstance = NumberFormat.getPercentInstance();
        Intrinsics.checkNotNullExpressionValue(percentInstance, "getPercentInstance(...)");
        return companion.create(title, contact, claim, zBooleanValue, resolver, currencyInstance, percentInstance, authorizationService);
    }
}
