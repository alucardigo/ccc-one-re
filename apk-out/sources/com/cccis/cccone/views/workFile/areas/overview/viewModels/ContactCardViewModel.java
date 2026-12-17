package com.cccis.cccone.views.workFile.areas.overview.viewModels;

import androidx.autofill.HintConstants;
import com.cccis.cccone.R;
import com.cccis.cccone.p002domainobjects.ContactPhone;
import com.cccis.cccone.p002domainobjects.ContactType;
import com.cccis.cccone.p002domainobjects.WorkfileContact;
import com.cccis.cccone.views.workFile.viewModels.WorkfileCardTitleViewModel;
import com.cccis.framework.core.android.tools.ResourceResolver;
import com.cccis.framework.core.common.strings.MaskFormatter;
import com.cccis.framework.ui.android.base.BindableViewModel;
import io.ktor.http.LinkHeader;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContactCardViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0004\n\u0002\b\r\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002B)\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u001f\u001a\u00020\nH\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u0017\u001a\u00020\u00188FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0013\u0010 \u001a\u0004\u0018\u00010!¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010$\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0014R\u0013\u0010&\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0014R\u0011\u0010(\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0014R\u0013\u0010*\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0014R\u0011\u0010,\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b-\u0010\u0016¨\u0006."}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/overview/viewModels/ContactCardViewModel;", "Lcom/cccis/framework/ui/android/base/BindableViewModel;", "Lcom/cccis/cccone/views/workFile/viewModels/WorkfileCardTitleViewModel;", "resolver", "Lcom/cccis/framework/core/android/tools/ResourceResolver;", "contact", "Lcom/cccis/cccone/domainobjects/WorkfileContact;", "phoneNumberMask", "", "hidePII", "", "<init>", "(Lcom/cccis/framework/core/android/tools/ResourceResolver;Lcom/cccis/cccone/domainobjects/WorkfileContact;Ljava/lang/String;Z)V", "getResolver", "()Lcom/cccis/framework/core/android/tools/ResourceResolver;", "getContact", "()Lcom/cccis/cccone/domainobjects/WorkfileContact;", "setContact", "(Lcom/cccis/cccone/domainobjects/WorkfileContact;)V", "getPhoneNumberMask", "()Ljava/lang/String;", "getHidePII", "()Z", "formatter", "Lcom/cccis/framework/core/common/strings/MaskFormatter;", "getFormatter", "()Lcom/cccis/framework/core/common/strings/MaskFormatter;", "formatter$delegate", "Lkotlin/Lazy;", LinkHeader.Parameters.Title, "getTitle", "isMenuVisible", "id", "", "getId", "()Ljava/lang/Number;", "name", "getName", HintConstants.AUTOFILL_HINT_PHONE_NUMBER, "getPhoneNumber", "dialablePhoneNumber", "getDialablePhoneNumber", "email", "getEmail", "phoneNumberExists", "getPhoneNumberExists", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class ContactCardViewModel extends BindableViewModel implements WorkfileCardTitleViewModel {
    public static final int $stable = 8;
    private WorkfileContact contact;
    private final String dialablePhoneNumber;
    private final String email;

    /* JADX INFO: renamed from: formatter$delegate, reason: from kotlin metadata */
    private final Lazy formatter;
    private final boolean hidePII;
    private final Number id;
    private final String name;
    private final String phoneNumber;
    private final String phoneNumberMask;
    private final ResourceResolver resolver;
    private final String title;

    @Override // com.cccis.cccone.views.workFile.viewModels.WorkfileCardTitleViewModel
    public boolean isMenuVisible() {
        return true;
    }

    public ContactCardViewModel(ResourceResolver resolver, WorkfileContact contact, String phoneNumberMask, boolean z) {
        String str;
        String string;
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        Intrinsics.checkNotNullParameter(contact, "contact");
        Intrinsics.checkNotNullParameter(phoneNumberMask, "phoneNumberMask");
        this.resolver = resolver;
        this.contact = contact;
        this.phoneNumberMask = phoneNumberMask;
        this.hidePII = z;
        this.formatter = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.overview.viewModels.ContactCardViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ContactCardViewModel.formatter_delegate$lambda$0(this.f$0);
            }
        });
        ContactType contactType = this.contact.getContactType();
        this.title = (contactType == null || (string = contactType.toString()) == null) ? String.valueOf(ContactType.Other) : string;
        this.id = this.contact.getId();
        this.name = this.contact.getDisplayName(z);
        ContactPhone primaryPhone = this.contact.getPrimaryPhone();
        if (primaryPhone != null) {
            MaskFormatter formatter = getFormatter();
            String number = primaryPhone.getNumber();
            number = number == null ? "" : number;
            String extension = primaryPhone.getExtension();
            str = formatter.format(number + (extension == null ? "" : extension));
        } else {
            str = null;
        }
        this.phoneNumber = str;
        ContactPhone primaryPhone2 = this.contact.getPrimaryPhone();
        String number2 = primaryPhone2 != null ? primaryPhone2.getNumber() : null;
        this.dialablePhoneNumber = number2 != null ? number2 : "";
        this.email = this.contact.getEmail();
    }

    public final ResourceResolver getResolver() {
        return this.resolver;
    }

    public final WorkfileContact getContact() {
        return this.contact;
    }

    public final void setContact(WorkfileContact workfileContact) {
        Intrinsics.checkNotNullParameter(workfileContact, "<set-?>");
        this.contact = workfileContact;
    }

    public /* synthetic */ ContactCardViewModel(ResourceResolver resourceResolver, WorkfileContact workfileContact, String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(resourceResolver, workfileContact, (i & 4) != 0 ? resourceResolver.getString(R.string.mask_phone_number) : str, z);
    }

    public final String getPhoneNumberMask() {
        return this.phoneNumberMask;
    }

    public final boolean getHidePII() {
        return this.hidePII;
    }

    static final MaskFormatter formatter_delegate$lambda$0(ContactCardViewModel contactCardViewModel) {
        return new MaskFormatter(contactCardViewModel.phoneNumberMask);
    }

    public final MaskFormatter getFormatter() {
        return (MaskFormatter) this.formatter.getValue();
    }

    @Override // com.cccis.cccone.views.workFile.viewModels.WorkfileCardTitleViewModel
    public String getTitle() {
        return this.title;
    }

    public final Number getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    public final String getDialablePhoneNumber() {
        return this.dialablePhoneNumber;
    }

    public final String getEmail() {
        return this.email;
    }

    public final boolean getPhoneNumberExists() {
        String str = this.phoneNumber;
        return str != null && str.length() > 0;
    }
}
