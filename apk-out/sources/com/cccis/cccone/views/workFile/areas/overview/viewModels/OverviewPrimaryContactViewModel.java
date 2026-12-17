package com.cccis.cccone.views.workFile.areas.overview.viewModels;

import androidx.core.app.NotificationCompat;
import com.cccis.cccone.R;
import com.cccis.cccone.p002domainobjects.ContactCommunicationType;
import com.cccis.cccone.p002domainobjects.ContactType;
import com.cccis.cccone.p002domainobjects.ContactVehicleOwnerType;
import com.cccis.cccone.p002domainobjects.FeatureCodes;
import com.cccis.cccone.p002domainobjects.WorkfileContact;
import com.cccis.cccone.services.authorization.AuthorizationService;
import com.cccis.framework.core.android.tools.ResourceResolver;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: OverviewPrimaryContactViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\u0016\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\u001a\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017¨\u0006\u001c"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/overview/viewModels/OverviewPrimaryContactViewModel;", "Lcom/cccis/cccone/views/workFile/areas/overview/viewModels/ContactCardViewModel;", "resolver", "Lcom/cccis/framework/core/android/tools/ResourceResolver;", "contact", "Lcom/cccis/cccone/domainobjects/WorkfileContact;", NotificationCompat.CATEGORY_SERVICE, "Lcom/cccis/cccone/services/authorization/AuthorizationService;", "hidePII", "", "<init>", "(Lcom/cccis/framework/core/android/tools/ResourceResolver;Lcom/cccis/cccone/domainobjects/WorkfileContact;Lcom/cccis/cccone/services/authorization/AuthorizationService;Z)V", LinkHeader.Parameters.Title, "", "getTitle", "()Ljava/lang/String;", "preferredContactMethod", "Lcom/cccis/cccone/domainobjects/ContactCommunicationType;", "getPreferredContactMethod", "()Lcom/cccis/cccone/domainobjects/ContactCommunicationType;", "ownerTypeLabel", "getOwnerTypeLabel", "isCommPrefEnabled", "()Z", "emailPreferredVisibility", "getEmailPreferredVisibility", "phonePreferredVisibility", "getPhonePreferredVisibility", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class OverviewPrimaryContactViewModel extends ContactCardViewModel {
    public static final int $stable = 8;
    private final boolean emailPreferredVisibility;
    private final boolean isCommPrefEnabled;
    private final String ownerTypeLabel;
    private final boolean phonePreferredVisibility;
    private final ContactCommunicationType preferredContactMethod;
    private final String title;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OverviewPrimaryContactViewModel(ResourceResolver resolver, WorkfileContact contact, AuthorizationService service, boolean z) {
        String string;
        String string2;
        super(resolver, contact, resolver.getString(R.string.mask_phone_number), z);
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        Intrinsics.checkNotNullParameter(contact, "contact");
        Intrinsics.checkNotNullParameter(service, "service");
        if (!Intrinsics.areEqual((Object) contact.getIsPrimaryCustomer(), (Object) true)) {
            throw new IllegalArgumentException("Contact must be a primary customer".toString());
        }
        ContactType contactType = contact.getContactType();
        this.title = (contactType == null || (string2 = contactType.toString()) == null) ? resolver.getString(R.string.overview_default_title_owner_card) : string2;
        ContactCommunicationType commPrefType = contact.getCommPrefType();
        this.preferredContactMethod = commPrefType;
        ContactVehicleOwnerType vehicleOwnerType = contact.getVehicleOwnerType();
        this.ownerTypeLabel = (vehicleOwnerType == null || (string = vehicleOwnerType.toString()) == null) ? null : StringsKt.capitalize(string);
        this.isCommPrefEnabled = service.hasFeatureCode(FeatureCodes.UPDATE_PLUS);
        this.emailPreferredVisibility = commPrefType == ContactCommunicationType.Email;
        this.phonePreferredVisibility = commPrefType == ContactCommunicationType.Call;
    }

    @Override // com.cccis.cccone.views.workFile.areas.overview.viewModels.ContactCardViewModel, com.cccis.cccone.views.workFile.viewModels.WorkfileCardTitleViewModel
    public String getTitle() {
        return this.title;
    }

    public final ContactCommunicationType getPreferredContactMethod() {
        return this.preferredContactMethod;
    }

    public final String getOwnerTypeLabel() {
        return this.ownerTypeLabel;
    }

    /* JADX INFO: renamed from: isCommPrefEnabled, reason: from getter */
    public final boolean getIsCommPrefEnabled() {
        return this.isCommPrefEnabled;
    }

    public final boolean getEmailPreferredVisibility() {
        return this.emailPreferredVisibility;
    }

    public final boolean getPhonePreferredVisibility() {
        return this.phonePreferredVisibility;
    }
}
