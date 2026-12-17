package com.cccis.cccone.views.workFile.areas.overview.viewModels;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.autofill.HintConstants;
import com.cccis.cccone.R;
import com.cccis.cccone.p002domainobjects.Claim;
import com.cccis.cccone.p002domainobjects.ContactCommunicationType;
import com.cccis.cccone.p002domainobjects.ContactPhone;
import com.cccis.cccone.p002domainobjects.ContactType;
import com.cccis.cccone.p002domainobjects.ContactVehicleOwnerType;
import com.cccis.cccone.p002domainobjects.FeatureCodes;
import com.cccis.cccone.p002domainobjects.InsuranceDeductibleType;
import com.cccis.cccone.p002domainobjects.RFAppWorkfileContactPhoneType;
import com.cccis.cccone.p002domainobjects.WorkfileContact;
import com.cccis.cccone.services.authorization.AuthorizationService;
import com.cccis.framework.core.android.tools.ResourceResolver;
import com.cccis.framework.core.common.strings.MaskFormatter;
import com.cccis.framework.ui.android.base.BindableViewModel;
import com.cccis.framework.ui.android.base.ParcelableObservable;
import io.ktor.http.LinkHeader;
import java.text.NumberFormat;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OverviewContactDetailsViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b!\n\u0002\u0010\b\n\u0002\b \n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 Y2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001YB\u0089\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010=\u001a\u0002002\u0006\u0010>\u001a\u00020\u000eH\u0003J\u0010\u0010?\u001a\u0002002\u0006\u0010>\u001a\u00020\u000eH\u0003J\t\u0010@\u001a\u00020\u0005HÆ\u0003J\t\u0010A\u001a\u00020\u0005HÆ\u0003J\t\u0010B\u001a\u00020\u0005HÆ\u0003J\t\u0010C\u001a\u00020\u0005HÆ\u0003J\t\u0010D\u001a\u00020\u0005HÆ\u0003J\t\u0010E\u001a\u00020\u0005HÆ\u0003J\t\u0010F\u001a\u00020\u0005HÆ\u0003J\t\u0010G\u001a\u00020\u0005HÆ\u0003J\t\u0010H\u001a\u00020\u000eHÆ\u0003J\t\u0010I\u001a\u00020\u000eHÆ\u0003J\t\u0010J\u001a\u00020\u0005HÆ\u0003J\t\u0010K\u001a\u00020\u000eHÆ\u0003J\t\u0010L\u001a\u00020\u000eHÆ\u0003J\u008b\u0001\u0010M\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u000e2\b\b\u0002\u0010\u0012\u001a\u00020\u000eHÆ\u0001J\u0006\u0010N\u001a\u000200J\u0014\u0010O\u001a\u00020\u000e2\b\u0010P\u001a\u0004\u0018\u00010QHÖ\u0083\u0004J\n\u0010R\u001a\u000200HÖ\u0081\u0004J\n\u0010S\u001a\u00020\u0005HÖ\u0081\u0004J\u0016\u0010T\u001a\u00020U2\u0006\u0010V\u001a\u00020W2\u0006\u0010X\u001a\u000200R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u001eR\u0011\u0010\u000f\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u001eR\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u0011\u0010\u0011\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001eR\u0011\u0010\u0012\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001eR\u0017\u0010\"\u001a\u00020\u000e¢\u0006\u000e\n\u0000\u0012\u0004\b#\u0010$\u001a\u0004\b%\u0010\u001eR\u0017\u0010&\u001a\u00020\u000e¢\u0006\u000e\n\u0000\u0012\u0004\b'\u0010$\u001a\u0004\b(\u0010\u001eR\u0017\u0010)\u001a\u00020\u000e¢\u0006\u000e\n\u0000\u0012\u0004\b*\u0010$\u001a\u0004\b+\u0010\u001eR\u0017\u0010,\u001a\u00020\u000e¢\u0006\u000e\n\u0000\u0012\u0004\b-\u0010$\u001a\u0004\b.\u0010\u001eR\u001c\u0010/\u001a\u0002008\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b1\u0010$\u001a\u0004\b2\u00103R\u001c\u00104\u001a\u0002008\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b5\u0010$\u001a\u0004\b6\u00103R\u001c\u00107\u001a\u0002008\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b8\u0010$\u001a\u0004\b9\u00103R\u001c\u0010:\u001a\u0002008\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b;\u0010$\u001a\u0004\b<\u00103¨\u0006Z"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/overview/viewModels/OverviewContactDetailsViewModel;", "Lcom/cccis/framework/ui/android/base/BindableViewModel;", "Landroid/os/Parcelable;", "Lcom/cccis/framework/ui/android/base/ParcelableObservable;", LinkHeader.Parameters.Title, "", "firstName", "lastName", "companyName", HintConstants.AUTOFILL_HINT_PHONE_NUMBER, "phoneType", "email", "preferredComType", "isInsured", "", "isClaimant", "deductible", "hideDeductible", "hidePreferredComType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;ZZ)V", "getTitle", "()Ljava/lang/String;", "getFirstName", "getLastName", "getCompanyName", "getPhoneNumber", "getPhoneType", "getEmail", "getPreferredComType", "()Z", "getDeductible", "getHideDeductible", "getHidePreferredComType", "hideVehicleOwnerType", "getHideVehicleOwnerType$annotations", "()V", "getHideVehicleOwnerType", "hideFirstName", "getHideFirstName$annotations", "getHideFirstName", "hideLastName", "getHideLastName$annotations", "getHideLastName", "hideCompanyName", "getHideCompanyName$annotations", "getHideCompanyName", "insuredTextColor", "", "getInsuredTextColor$annotations", "getInsuredTextColor", "()I", "insuredBackground", "getInsuredBackground$annotations", "getInsuredBackground", "claimantTextColor", "getClaimantTextColor$annotations", "getClaimantTextColor", "claimantBackground", "getClaimantBackground$annotations", "getClaimantBackground", "getOwnerTypeTextColor", "isFieldEnabled", "getOwnerTypeBackgroundDrawable", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class OverviewContactDetailsViewModel extends BindableViewModel implements Parcelable, ParcelableObservable {
    private final int claimantBackground;
    private final int claimantTextColor;
    private final String companyName;
    private final String deductible;
    private final String email;
    private final String firstName;
    private final boolean hideCompanyName;
    private final boolean hideDeductible;
    private final boolean hideFirstName;
    private final boolean hideLastName;
    private final boolean hidePreferredComType;
    private final boolean hideVehicleOwnerType;
    private final int insuredBackground;
    private final int insuredTextColor;
    private final boolean isClaimant;
    private final boolean isInsured;
    private final String lastName;
    private final String phoneNumber;
    private final String phoneType;
    private final String preferredComType;
    private final String title;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<OverviewContactDetailsViewModel> CREATOR = new Creator();
    public static final int $stable = 8;
    private static final int ownerTypeTextColorOn = R.color.overview_button_text_disabled_on;
    private static final int ownerTypeTextColorOff = R.color.overview_button_text_disabled_off;
    private static final int ownerTypeDisabledBackgroundOn = R.drawable.overview_button_background_disabled_on;
    private static final int ownerTypeDisabledBackgroundOff = com.cccis.framework.ui.R.drawable.overview_button_background_disabled_off;

    /* JADX INFO: compiled from: OverviewContactDetailsViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OverviewContactDetailsViewModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OverviewContactDetailsViewModel createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            String string8 = parcel.readString();
            boolean z3 = true;
            boolean z4 = false;
            if (parcel.readInt() == 0) {
                z3 = false;
            }
            if (parcel.readInt() != 0) {
                z4 = true;
            }
            String string9 = parcel.readString();
            if (parcel.readInt() != 0) {
                z = false;
                z2 = z3;
            } else {
                z = z4;
                z2 = z;
            }
            if (parcel.readInt() != 0) {
                z = z3;
            }
            return new OverviewContactDetailsViewModel(string, string2, string3, string4, string5, string6, string7, string8, z3, z4, string9, z2, z);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OverviewContactDetailsViewModel[] newArray(int i) {
            return new OverviewContactDetailsViewModel[i];
        }
    }

    public OverviewContactDetailsViewModel() {
        this(null, null, null, null, null, null, null, null, false, false, null, false, false, 8191, null);
    }

    public static /* synthetic */ OverviewContactDetailsViewModel copy$default(OverviewContactDetailsViewModel overviewContactDetailsViewModel, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, boolean z, boolean z2, String str9, boolean z3, boolean z4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = overviewContactDetailsViewModel.title;
        }
        return overviewContactDetailsViewModel.copy(str, (i & 2) != 0 ? overviewContactDetailsViewModel.firstName : str2, (i & 4) != 0 ? overviewContactDetailsViewModel.lastName : str3, (i & 8) != 0 ? overviewContactDetailsViewModel.companyName : str4, (i & 16) != 0 ? overviewContactDetailsViewModel.phoneNumber : str5, (i & 32) != 0 ? overviewContactDetailsViewModel.phoneType : str6, (i & 64) != 0 ? overviewContactDetailsViewModel.email : str7, (i & 128) != 0 ? overviewContactDetailsViewModel.preferredComType : str8, (i & 256) != 0 ? overviewContactDetailsViewModel.isInsured : z, (i & 512) != 0 ? overviewContactDetailsViewModel.isClaimant : z2, (i & 1024) != 0 ? overviewContactDetailsViewModel.deductible : str9, (i & 2048) != 0 ? overviewContactDetailsViewModel.hideDeductible : z3, (i & 4096) != 0 ? overviewContactDetailsViewModel.hidePreferredComType : z4);
    }

    public static /* synthetic */ void getClaimantBackground$annotations() {
    }

    public static /* synthetic */ void getClaimantTextColor$annotations() {
    }

    public static /* synthetic */ void getHideCompanyName$annotations() {
    }

    public static /* synthetic */ void getHideFirstName$annotations() {
    }

    public static /* synthetic */ void getHideLastName$annotations() {
    }

    public static /* synthetic */ void getHideVehicleOwnerType$annotations() {
    }

    public static /* synthetic */ void getInsuredBackground$annotations() {
    }

    public static /* synthetic */ void getInsuredTextColor$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getIsClaimant() {
        return this.isClaimant;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getDeductible() {
        return this.deductible;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getHideDeductible() {
        return this.hideDeductible;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getHidePreferredComType() {
        return this.hidePreferredComType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCompanyName() {
        return this.companyName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPhoneType() {
        return this.phoneType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPreferredComType() {
        return this.preferredComType;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getIsInsured() {
        return this.isInsured;
    }

    public final OverviewContactDetailsViewModel copy(String title, String firstName, String lastName, String companyName, String phoneNumber, String phoneType, String email, String preferredComType, boolean isInsured, boolean isClaimant, String deductible, boolean hideDeductible, boolean hidePreferredComType) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(firstName, "firstName");
        Intrinsics.checkNotNullParameter(lastName, "lastName");
        Intrinsics.checkNotNullParameter(companyName, "companyName");
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intrinsics.checkNotNullParameter(phoneType, "phoneType");
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(preferredComType, "preferredComType");
        Intrinsics.checkNotNullParameter(deductible, "deductible");
        return new OverviewContactDetailsViewModel(title, firstName, lastName, companyName, phoneNumber, phoneType, email, preferredComType, isInsured, isClaimant, deductible, hideDeductible, hidePreferredComType);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OverviewContactDetailsViewModel)) {
            return false;
        }
        OverviewContactDetailsViewModel overviewContactDetailsViewModel = (OverviewContactDetailsViewModel) other;
        return Intrinsics.areEqual(this.title, overviewContactDetailsViewModel.title) && Intrinsics.areEqual(this.firstName, overviewContactDetailsViewModel.firstName) && Intrinsics.areEqual(this.lastName, overviewContactDetailsViewModel.lastName) && Intrinsics.areEqual(this.companyName, overviewContactDetailsViewModel.companyName) && Intrinsics.areEqual(this.phoneNumber, overviewContactDetailsViewModel.phoneNumber) && Intrinsics.areEqual(this.phoneType, overviewContactDetailsViewModel.phoneType) && Intrinsics.areEqual(this.email, overviewContactDetailsViewModel.email) && Intrinsics.areEqual(this.preferredComType, overviewContactDetailsViewModel.preferredComType) && this.isInsured == overviewContactDetailsViewModel.isInsured && this.isClaimant == overviewContactDetailsViewModel.isClaimant && Intrinsics.areEqual(this.deductible, overviewContactDetailsViewModel.deductible) && this.hideDeductible == overviewContactDetailsViewModel.hideDeductible && this.hidePreferredComType == overviewContactDetailsViewModel.hidePreferredComType;
    }

    public int hashCode() {
        return (((((((((((((((((((((((this.title.hashCode() * 31) + this.firstName.hashCode()) * 31) + this.lastName.hashCode()) * 31) + this.companyName.hashCode()) * 31) + this.phoneNumber.hashCode()) * 31) + this.phoneType.hashCode()) * 31) + this.email.hashCode()) * 31) + this.preferredComType.hashCode()) * 31) + Boolean.hashCode(this.isInsured)) * 31) + Boolean.hashCode(this.isClaimant)) * 31) + this.deductible.hashCode()) * 31) + Boolean.hashCode(this.hideDeductible)) * 31) + Boolean.hashCode(this.hidePreferredComType);
    }

    public String toString() {
        return "OverviewContactDetailsViewModel(title=" + this.title + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ", companyName=" + this.companyName + ", phoneNumber=" + this.phoneNumber + ", phoneType=" + this.phoneType + ", email=" + this.email + ", preferredComType=" + this.preferredComType + ", isInsured=" + this.isInsured + ", isClaimant=" + this.isClaimant + ", deductible=" + this.deductible + ", hideDeductible=" + this.hideDeductible + ", hidePreferredComType=" + this.hidePreferredComType + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.title);
        dest.writeString(this.firstName);
        dest.writeString(this.lastName);
        dest.writeString(this.companyName);
        dest.writeString(this.phoneNumber);
        dest.writeString(this.phoneType);
        dest.writeString(this.email);
        dest.writeString(this.preferredComType);
        dest.writeInt(this.isInsured ? 1 : 0);
        dest.writeInt(this.isClaimant ? 1 : 0);
        dest.writeString(this.deductible);
        dest.writeInt(this.hideDeductible ? 1 : 0);
        dest.writeInt(this.hidePreferredComType ? 1 : 0);
    }

    public OverviewContactDetailsViewModel(String title, String firstName, String lastName, String companyName, String phoneNumber, String phoneType, String email, String preferredComType, boolean z, boolean z2, String deductible, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(firstName, "firstName");
        Intrinsics.checkNotNullParameter(lastName, "lastName");
        Intrinsics.checkNotNullParameter(companyName, "companyName");
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intrinsics.checkNotNullParameter(phoneType, "phoneType");
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(preferredComType, "preferredComType");
        Intrinsics.checkNotNullParameter(deductible, "deductible");
        this.title = title;
        this.firstName = firstName;
        this.lastName = lastName;
        this.companyName = companyName;
        this.phoneNumber = phoneNumber;
        this.phoneType = phoneType;
        this.email = email;
        this.preferredComType = preferredComType;
        this.isInsured = z;
        this.isClaimant = z2;
        this.deductible = deductible;
        this.hideDeductible = z3;
        this.hidePreferredComType = z4;
        this.hideVehicleOwnerType = (z || z2) ? false : true;
        this.hideFirstName = firstName.length() == 0;
        this.hideLastName = lastName.length() == 0;
        this.hideCompanyName = companyName.length() == 0;
        this.insuredTextColor = getOwnerTypeTextColor(z);
        this.insuredBackground = getOwnerTypeBackgroundDrawable(z);
        this.claimantTextColor = getOwnerTypeTextColor(z2);
        this.claimantBackground = getOwnerTypeBackgroundDrawable(z2);
    }

    public /* synthetic */ OverviewContactDetailsViewModel(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, boolean z, boolean z2, String str9, boolean z3, boolean z4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? "" : str6, (i & 64) != 0 ? "" : str7, (i & 128) != 0 ? "" : str8, (i & 256) != 0 ? false : z, (i & 512) != 0 ? false : z2, (i & 1024) == 0 ? str9 : "", (i & 2048) != 0 ? false : z3, (i & 4096) != 0 ? false : z4);
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getFirstName() {
        return this.firstName;
    }

    public final String getLastName() {
        return this.lastName;
    }

    public final String getCompanyName() {
        return this.companyName;
    }

    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    public final String getPhoneType() {
        return this.phoneType;
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getPreferredComType() {
        return this.preferredComType;
    }

    public final boolean isInsured() {
        return this.isInsured;
    }

    public final boolean isClaimant() {
        return this.isClaimant;
    }

    public final String getDeductible() {
        return this.deductible;
    }

    public final boolean getHideDeductible() {
        return this.hideDeductible;
    }

    public final boolean getHidePreferredComType() {
        return this.hidePreferredComType;
    }

    public final boolean getHideVehicleOwnerType() {
        return this.hideVehicleOwnerType;
    }

    public final boolean getHideFirstName() {
        return this.hideFirstName;
    }

    public final boolean getHideLastName() {
        return this.hideLastName;
    }

    public final boolean getHideCompanyName() {
        return this.hideCompanyName;
    }

    public final int getInsuredTextColor() {
        return this.insuredTextColor;
    }

    public final int getInsuredBackground() {
        return this.insuredBackground;
    }

    public final int getClaimantTextColor() {
        return this.claimantTextColor;
    }

    public final int getClaimantBackground() {
        return this.claimantBackground;
    }

    private final int getOwnerTypeTextColor(boolean isFieldEnabled) {
        return isFieldEnabled ? ownerTypeTextColorOn : ownerTypeTextColorOff;
    }

    private final int getOwnerTypeBackgroundDrawable(boolean isFieldEnabled) {
        return isFieldEnabled ? ownerTypeDisabledBackgroundOn : ownerTypeDisabledBackgroundOff;
    }

    /* JADX INFO: compiled from: OverviewContactDetailsViewModel.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JH\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001eR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0016\u0010\n\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0016\u0010\f\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007¨\u0006\u001f²\u0006\n\u0010 \u001a\u00020\u0011X\u008a\u0084\u0002²\u0006\n\u0010!\u001a\u00020\"X\u008a\u0084\u0002"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/overview/viewModels/OverviewContactDetailsViewModel$Companion;", "", "<init>", "()V", "ownerTypeTextColorOn", "", "getOwnerTypeTextColorOn", "()I", "ownerTypeTextColorOff", "getOwnerTypeTextColorOff", "ownerTypeDisabledBackgroundOn", "getOwnerTypeDisabledBackgroundOn", "ownerTypeDisabledBackgroundOff", "getOwnerTypeDisabledBackgroundOff", "create", "Lcom/cccis/cccone/views/workFile/areas/overview/viewModels/OverviewContactDetailsViewModel;", LinkHeader.Parameters.Title, "", "contact", "Lcom/cccis/cccone/domainobjects/WorkfileContact;", "claim", "Lcom/cccis/cccone/domainobjects/Claim;", "isPrimary", "", "resolver", "Lcom/cccis/framework/core/android/tools/ResourceResolver;", "currencyFormatter", "Ljava/text/NumberFormat;", "percentFormatter", "authorizationService", "Lcom/cccis/cccone/services/authorization/AuthorizationService;", "androidApp", "phoneNumberMask", "phoneFormatter", "Lcom/cccis/framework/core/common/strings/MaskFormatter;"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: OverviewContactDetailsViewModel.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[InsuranceDeductibleType.values().length];
                try {
                    iArr[InsuranceDeductibleType.ActualCashValue.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[InsuranceDeductibleType.Amount.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[InsuranceDeductibleType.Percent.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int getOwnerTypeTextColorOn() {
            return OverviewContactDetailsViewModel.ownerTypeTextColorOn;
        }

        public final int getOwnerTypeTextColorOff() {
            return OverviewContactDetailsViewModel.ownerTypeTextColorOff;
        }

        public final int getOwnerTypeDisabledBackgroundOn() {
            return OverviewContactDetailsViewModel.ownerTypeDisabledBackgroundOn;
        }

        public final int getOwnerTypeDisabledBackgroundOff() {
            return OverviewContactDetailsViewModel.ownerTypeDisabledBackgroundOff;
        }

        public static /* synthetic */ OverviewContactDetailsViewModel create$default(Companion companion, String str, WorkfileContact workfileContact, Claim claim, boolean z, ResourceResolver resourceResolver, NumberFormat numberFormat, NumberFormat numberFormat2, AuthorizationService authorizationService, int i, Object obj) {
            if ((i & 8) != 0) {
                z = false;
            }
            return companion.create(str, workfileContact, claim, z, resourceResolver, numberFormat, numberFormat2, authorizationService);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0088  */
        /* JADX WARN: Code duplicated, block: B:29:0x00a0  */
        /* JADX WARN: Code duplicated, block: B:52:0x00df  */
        public final OverviewContactDetailsViewModel create(String title, WorkfileContact contact, Claim claim, boolean isPrimary, final ResourceResolver resolver, NumberFormat currencyFormatter, NumberFormat percentFormatter, AuthorizationService authorizationService) {
            Boolean boolValueOf;
            Boolean bool;
            String str;
            String str2;
            RFAppWorkfileContactPhoneType phoneType;
            Double deductiblePercent;
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(contact, "contact");
            Intrinsics.checkNotNullParameter(claim, "claim");
            Intrinsics.checkNotNullParameter(resolver, "resolver");
            Intrinsics.checkNotNullParameter(currencyFormatter, "currencyFormatter");
            Intrinsics.checkNotNullParameter(percentFormatter, "percentFormatter");
            Intrinsics.checkNotNullParameter(authorizationService, "authorizationService");
            boolean z = contact.getContactType() == ContactType.VehicleOwner;
            boolean zHasFeatureCode = authorizationService.hasFeatureCode(FeatureCodes.UPDATE_PLUS);
            final Lazy lazy = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.overview.viewModels.OverviewContactDetailsViewModel$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return resolver.getString(R.string.mask_phone_number);
                }
            });
            Lazy lazy2 = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.overview.viewModels.OverviewContactDetailsViewModel$Companion$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return OverviewContactDetailsViewModel.Companion.create$lambda$2(lazy);
                }
            });
            String firstName = contact.getFirstName();
            if (firstName == null) {
                firstName = "";
            }
            String lastName = contact.getLastName();
            if (lastName == null) {
                lastName = "";
            }
            String companyName = contact.getCompanyName();
            if (companyName == null) {
                companyName = "";
            }
            String email = contact.getEmail();
            if (email == null) {
                email = "";
            }
            ContactVehicleOwnerType vehicleOwnerType = contact.getVehicleOwnerType();
            if (vehicleOwnerType != null) {
                boolValueOf = Boolean.valueOf(vehicleOwnerType.isInsured());
                boolValueOf.getClass();
                if (!isPrimary) {
                    boolValueOf = null;
                }
            } else {
                boolValueOf = null;
            }
            ContactVehicleOwnerType vehicleOwnerType2 = contact.getVehicleOwnerType();
            if (vehicleOwnerType2 != null) {
                Boolean boolValueOf2 = Boolean.valueOf(vehicleOwnerType2.isClaimant());
                boolValueOf2.getClass();
                if (isPrimary) {
                    bool = boolValueOf2;
                } else {
                    bool = null;
                }
            } else {
                bool = null;
            }
            boolean z2 = true;
            if (isPrimary && (!isPrimary || !Intrinsics.areEqual((Object) bool, (Object) true))) {
                z2 = false;
            }
            InsuranceDeductibleType deductibleType = claim.getDeductibleType();
            if (deductibleType == null || !isPrimary) {
                deductibleType = null;
            }
            int i = deductibleType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[deductibleType.ordinal()];
            if (i == 1 || i == 2) {
                Double deductibleAmount = claim.getDeductibleAmount();
                if (deductibleAmount != null) {
                    str = currencyFormatter.format(deductibleAmount.doubleValue());
                } else {
                    str = null;
                }
            } else if (i == 3 && (deductiblePercent = claim.getDeductiblePercent()) != null) {
                str = percentFormatter.format(deductiblePercent.doubleValue());
            } else {
                str = null;
            }
            ContactPhone primaryPhone = contact.getPrimaryPhone();
            if (primaryPhone != null) {
                MaskFormatter maskFormatterCreate$lambda$3 = create$lambda$3(lazy2);
                String number = primaryPhone.getNumber();
                String extension = primaryPhone.getExtension();
                if (extension == null) {
                    extension = "";
                }
                str2 = maskFormatterCreate$lambda$3.format(number + extension);
            } else {
                str2 = null;
            }
            String string = (primaryPhone == null || (phoneType = primaryPhone.getPhoneType()) == null) ? null : phoneType.toString();
            ContactCommunicationType commPrefType = contact.getCommPrefType();
            String string2 = commPrefType != null ? commPrefType.toString() : null;
            boolean z3 = (z && zHasFeatureCode) ? false : true;
            if (str2 == null) {
                str2 = "";
            }
            if (string == null) {
                string = "";
            }
            if (string2 == null) {
                string2 = "";
            }
            return new OverviewContactDetailsViewModel(title, firstName, lastName, companyName, str2, string, email, string2, boolValueOf != null ? boolValueOf.booleanValue() : false, bool != null ? bool.booleanValue() : false, str == null ? "" : str, z2, z3);
        }

        private static final String create$lambda$1(Lazy<String> lazy) {
            return lazy.getValue();
        }

        static final MaskFormatter create$lambda$2(Lazy lazy) {
            return new MaskFormatter(create$lambda$1(lazy));
        }

        private static final MaskFormatter create$lambda$3(Lazy<MaskFormatter> lazy) {
            return lazy.getValue();
        }
    }
}
