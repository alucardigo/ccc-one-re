package com.cccis.cccone.views.workFile.areas.overview.viewModels;

import android.os.Parcel;
import android.os.Parcelable;
import com.cccis.cccone.R;
import com.cccis.cccone.p002domainobjects.Claim;
import com.cccis.cccone.p002domainobjects.ContactAddress;
import com.cccis.cccone.p002domainobjects.ContactPhone;
import com.cccis.cccone.p002domainobjects.InsuranceCompany;
import com.cccis.cccone.p002domainobjects.RFAppWorkfileContactPhoneType;
import com.cccis.cccone.p002domainobjects.WorkfileContact;
import com.cccis.framework.core.android.tools.ResourceResolver;
import com.cccis.framework.core.common.strings.MaskFormatter;
import com.cccis.framework.ui.android.base.BindableViewModel;
import com.cccis.framework.ui.android.base.ParcelableObservable;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import io.ktor.http.LinkHeader;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OverviewInsuranceDetailsViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 H2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001HB\u0089\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0005¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010.\u001a\u00020\u0005HÆ\u0003J\t\u0010/\u001a\u00020\u0005HÆ\u0003J\t\u00100\u001a\u00020\u0005HÆ\u0003J\t\u00101\u001a\u00020\u0005HÆ\u0003J\t\u00102\u001a\u00020\u0005HÆ\u0003J\t\u00103\u001a\u00020\u0005HÆ\u0003J\t\u00104\u001a\u00020\u0005HÆ\u0003J\t\u00105\u001a\u00020\u0005HÆ\u0003J\t\u00106\u001a\u00020\u0005HÆ\u0003J\t\u00107\u001a\u00020\u0005HÆ\u0003J\t\u00108\u001a\u00020\u0005HÆ\u0003J\t\u00109\u001a\u00020\u0005HÆ\u0003J\t\u0010:\u001a\u00020\u0005HÆ\u0003J\u008b\u0001\u0010;\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u0005HÆ\u0001J\u0006\u0010<\u001a\u00020=J\u0014\u0010>\u001a\u00020#2\b\u0010?\u001a\u0004\u0018\u00010@HÖ\u0083\u0004J\n\u0010A\u001a\u00020=HÖ\u0081\u0004J\n\u0010B\u001a\u00020\u0005HÖ\u0081\u0004J\u0016\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020=R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R\u0011\u0010\u000f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015R\u0011\u0010\u0011\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0015R\u0017\u0010\"\u001a\u00020#¢\u0006\u000e\n\u0000\u0012\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010(\u001a\u00020#¢\u0006\u000e\n\u0000\u0012\u0004\b)\u0010%\u001a\u0004\b*\u0010'R\u0017\u0010+\u001a\u00020#¢\u0006\u000e\n\u0000\u0012\u0004\b,\u0010%\u001a\u0004\b-\u0010'¨\u0006I"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/overview/viewModels/OverviewInsuranceDetailsViewModel;", "Lcom/cccis/framework/ui/android/base/BindableViewModel;", "Landroid/os/Parcelable;", "Lcom/cccis/framework/ui/android/base/ParcelableObservable;", LinkHeader.Parameters.Title, "", "companyName", "address", "address2", "city", RemoteConfigConstants.ResponseFieldKey.STATE, "zip", "claimNumber", "adjusterName", "adjusterPhoneNumber", "adjusterPhoneType", "adjusterEmail", "companyNameHint", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getCompanyName", "getAddress", "getAddress2", "getCity", "getState", "getZip", "getClaimNumber", "getAdjusterName", "getAdjusterPhoneNumber", "getAdjusterPhoneType", "getAdjusterEmail", "getCompanyNameHint", "hideCityStateZip", "", "getHideCityStateZip$annotations", "()V", "getHideCityStateZip", "()Z", "hideAddress", "getHideAddress$annotations", "getHideAddress", "hideAddress2", "getHideAddress2$annotations", "getHideAddress2", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Factory", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class OverviewInsuranceDetailsViewModel extends BindableViewModel implements Parcelable, ParcelableObservable {
    private final String address;
    private final String address2;
    private final String adjusterEmail;
    private final String adjusterName;
    private final String adjusterPhoneNumber;
    private final String adjusterPhoneType;
    private final String city;
    private final String claimNumber;
    private final String companyName;
    private final String companyNameHint;
    private final boolean hideAddress;
    private final boolean hideAddress2;
    private final boolean hideCityStateZip;
    private final String state;
    private final String title;
    private final String zip;

    /* JADX INFO: renamed from: Factory, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<OverviewInsuranceDetailsViewModel> CREATOR = new Creator();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: OverviewInsuranceDetailsViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OverviewInsuranceDetailsViewModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OverviewInsuranceDetailsViewModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new OverviewInsuranceDetailsViewModel(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OverviewInsuranceDetailsViewModel[] newArray(int i) {
            return new OverviewInsuranceDetailsViewModel[i];
        }
    }

    public OverviewInsuranceDetailsViewModel() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
    }

    public static /* synthetic */ OverviewInsuranceDetailsViewModel copy$default(OverviewInsuranceDetailsViewModel overviewInsuranceDetailsViewModel, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, int i, Object obj) {
        if ((i & 1) != 0) {
            str = overviewInsuranceDetailsViewModel.title;
        }
        return overviewInsuranceDetailsViewModel.copy(str, (i & 2) != 0 ? overviewInsuranceDetailsViewModel.companyName : str2, (i & 4) != 0 ? overviewInsuranceDetailsViewModel.address : str3, (i & 8) != 0 ? overviewInsuranceDetailsViewModel.address2 : str4, (i & 16) != 0 ? overviewInsuranceDetailsViewModel.city : str5, (i & 32) != 0 ? overviewInsuranceDetailsViewModel.state : str6, (i & 64) != 0 ? overviewInsuranceDetailsViewModel.zip : str7, (i & 128) != 0 ? overviewInsuranceDetailsViewModel.claimNumber : str8, (i & 256) != 0 ? overviewInsuranceDetailsViewModel.adjusterName : str9, (i & 512) != 0 ? overviewInsuranceDetailsViewModel.adjusterPhoneNumber : str10, (i & 1024) != 0 ? overviewInsuranceDetailsViewModel.adjusterPhoneType : str11, (i & 2048) != 0 ? overviewInsuranceDetailsViewModel.adjusterEmail : str12, (i & 4096) != 0 ? overviewInsuranceDetailsViewModel.companyNameHint : str13);
    }

    public static /* synthetic */ void getHideAddress$annotations() {
    }

    public static /* synthetic */ void getHideAddress2$annotations() {
    }

    public static /* synthetic */ void getHideCityStateZip$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getAdjusterPhoneNumber() {
        return this.adjusterPhoneNumber;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getAdjusterPhoneType() {
        return this.adjusterPhoneType;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getAdjusterEmail() {
        return this.adjusterEmail;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getCompanyNameHint() {
        return this.companyNameHint;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCompanyName() {
        return this.companyName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAddress() {
        return this.address;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAddress2() {
        return this.address2;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCity() {
        return this.city;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getZip() {
        return this.zip;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getClaimNumber() {
        return this.claimNumber;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getAdjusterName() {
        return this.adjusterName;
    }

    public final OverviewInsuranceDetailsViewModel copy(String title, String companyName, String address, String address2, String city, String state, String zip, String claimNumber, String adjusterName, String adjusterPhoneNumber, String adjusterPhoneType, String adjusterEmail, String companyNameHint) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(companyName, "companyName");
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(address2, "address2");
        Intrinsics.checkNotNullParameter(city, "city");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(zip, "zip");
        Intrinsics.checkNotNullParameter(claimNumber, "claimNumber");
        Intrinsics.checkNotNullParameter(adjusterName, "adjusterName");
        Intrinsics.checkNotNullParameter(adjusterPhoneNumber, "adjusterPhoneNumber");
        Intrinsics.checkNotNullParameter(adjusterPhoneType, "adjusterPhoneType");
        Intrinsics.checkNotNullParameter(adjusterEmail, "adjusterEmail");
        Intrinsics.checkNotNullParameter(companyNameHint, "companyNameHint");
        return new OverviewInsuranceDetailsViewModel(title, companyName, address, address2, city, state, zip, claimNumber, adjusterName, adjusterPhoneNumber, adjusterPhoneType, adjusterEmail, companyNameHint);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OverviewInsuranceDetailsViewModel)) {
            return false;
        }
        OverviewInsuranceDetailsViewModel overviewInsuranceDetailsViewModel = (OverviewInsuranceDetailsViewModel) other;
        return Intrinsics.areEqual(this.title, overviewInsuranceDetailsViewModel.title) && Intrinsics.areEqual(this.companyName, overviewInsuranceDetailsViewModel.companyName) && Intrinsics.areEqual(this.address, overviewInsuranceDetailsViewModel.address) && Intrinsics.areEqual(this.address2, overviewInsuranceDetailsViewModel.address2) && Intrinsics.areEqual(this.city, overviewInsuranceDetailsViewModel.city) && Intrinsics.areEqual(this.state, overviewInsuranceDetailsViewModel.state) && Intrinsics.areEqual(this.zip, overviewInsuranceDetailsViewModel.zip) && Intrinsics.areEqual(this.claimNumber, overviewInsuranceDetailsViewModel.claimNumber) && Intrinsics.areEqual(this.adjusterName, overviewInsuranceDetailsViewModel.adjusterName) && Intrinsics.areEqual(this.adjusterPhoneNumber, overviewInsuranceDetailsViewModel.adjusterPhoneNumber) && Intrinsics.areEqual(this.adjusterPhoneType, overviewInsuranceDetailsViewModel.adjusterPhoneType) && Intrinsics.areEqual(this.adjusterEmail, overviewInsuranceDetailsViewModel.adjusterEmail) && Intrinsics.areEqual(this.companyNameHint, overviewInsuranceDetailsViewModel.companyNameHint);
    }

    public int hashCode() {
        return (((((((((((((((((((((((this.title.hashCode() * 31) + this.companyName.hashCode()) * 31) + this.address.hashCode()) * 31) + this.address2.hashCode()) * 31) + this.city.hashCode()) * 31) + this.state.hashCode()) * 31) + this.zip.hashCode()) * 31) + this.claimNumber.hashCode()) * 31) + this.adjusterName.hashCode()) * 31) + this.adjusterPhoneNumber.hashCode()) * 31) + this.adjusterPhoneType.hashCode()) * 31) + this.adjusterEmail.hashCode()) * 31) + this.companyNameHint.hashCode();
    }

    public String toString() {
        return "OverviewInsuranceDetailsViewModel(title=" + this.title + ", companyName=" + this.companyName + ", address=" + this.address + ", address2=" + this.address2 + ", city=" + this.city + ", state=" + this.state + ", zip=" + this.zip + ", claimNumber=" + this.claimNumber + ", adjusterName=" + this.adjusterName + ", adjusterPhoneNumber=" + this.adjusterPhoneNumber + ", adjusterPhoneType=" + this.adjusterPhoneType + ", adjusterEmail=" + this.adjusterEmail + ", companyNameHint=" + this.companyNameHint + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.title);
        dest.writeString(this.companyName);
        dest.writeString(this.address);
        dest.writeString(this.address2);
        dest.writeString(this.city);
        dest.writeString(this.state);
        dest.writeString(this.zip);
        dest.writeString(this.claimNumber);
        dest.writeString(this.adjusterName);
        dest.writeString(this.adjusterPhoneNumber);
        dest.writeString(this.adjusterPhoneType);
        dest.writeString(this.adjusterEmail);
        dest.writeString(this.companyNameHint);
    }

    public OverviewInsuranceDetailsViewModel(String title, String companyName, String address, String address2, String city, String state, String zip, String claimNumber, String adjusterName, String adjusterPhoneNumber, String adjusterPhoneType, String adjusterEmail, String companyNameHint) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(companyName, "companyName");
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(address2, "address2");
        Intrinsics.checkNotNullParameter(city, "city");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(zip, "zip");
        Intrinsics.checkNotNullParameter(claimNumber, "claimNumber");
        Intrinsics.checkNotNullParameter(adjusterName, "adjusterName");
        Intrinsics.checkNotNullParameter(adjusterPhoneNumber, "adjusterPhoneNumber");
        Intrinsics.checkNotNullParameter(adjusterPhoneType, "adjusterPhoneType");
        Intrinsics.checkNotNullParameter(adjusterEmail, "adjusterEmail");
        Intrinsics.checkNotNullParameter(companyNameHint, "companyNameHint");
        this.title = title;
        this.companyName = companyName;
        this.address = address;
        this.address2 = address2;
        this.city = city;
        this.state = state;
        this.zip = zip;
        this.claimNumber = claimNumber;
        this.adjusterName = adjusterName;
        this.adjusterPhoneNumber = adjusterPhoneNumber;
        this.adjusterPhoneType = adjusterPhoneType;
        this.adjusterEmail = adjusterEmail;
        this.companyNameHint = companyNameHint;
        this.hideCityStateZip = city.length() == 0 && state.length() == 0 && zip.length() == 0;
        this.hideAddress = address.length() == 0;
        this.hideAddress2 = address2.length() == 0;
    }

    public /* synthetic */ OverviewInsuranceDetailsViewModel(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? "" : str6, (i & 64) != 0 ? "" : str7, (i & 128) != 0 ? "" : str8, (i & 256) != 0 ? "" : str9, (i & 512) != 0 ? "" : str10, (i & 1024) != 0 ? "" : str11, (i & 2048) != 0 ? "" : str12, (i & 4096) != 0 ? "" : str13);
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getCompanyName() {
        return this.companyName;
    }

    public final String getAddress() {
        return this.address;
    }

    public final String getAddress2() {
        return this.address2;
    }

    public final String getCity() {
        return this.city;
    }

    public final String getState() {
        return this.state;
    }

    public final String getZip() {
        return this.zip;
    }

    public final String getClaimNumber() {
        return this.claimNumber;
    }

    public final String getAdjusterName() {
        return this.adjusterName;
    }

    public final String getAdjusterPhoneNumber() {
        return this.adjusterPhoneNumber;
    }

    public final String getAdjusterPhoneType() {
        return this.adjusterPhoneType;
    }

    public final String getAdjusterEmail() {
        return this.adjusterEmail;
    }

    public final String getCompanyNameHint() {
        return this.companyNameHint;
    }

    public final boolean getHideCityStateZip() {
        return this.hideCityStateZip;
    }

    public final boolean getHideAddress() {
        return this.hideAddress;
    }

    public final boolean getHideAddress2() {
        return this.hideAddress2;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.overview.viewModels.OverviewInsuranceDetailsViewModel$Factory, reason: from kotlin metadata */
    /* JADX INFO: compiled from: OverviewInsuranceDetailsViewModel.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r¨\u0006\u000e²\u0006\n\u0010\u000f\u001a\u00020\u0007X\u008a\u0084\u0002²\u0006\n\u0010\u0010\u001a\u00020\u0011X\u008a\u0084\u0002"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/overview/viewModels/OverviewInsuranceDetailsViewModel$Factory;", "", "<init>", "()V", "create", "Lcom/cccis/cccone/views/workFile/areas/overview/viewModels/OverviewInsuranceDetailsViewModel;", LinkHeader.Parameters.Title, "", "adjusterContact", "Lcom/cccis/cccone/domainobjects/WorkfileContact;", "claim", "Lcom/cccis/cccone/domainobjects/Claim;", "resolver", "Lcom/cccis/framework/core/android/tools/ResourceResolver;", "androidApp", "phoneNumberMask", "phoneFormatter", "Lcom/cccis/framework/core/common/strings/MaskFormatter;"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final OverviewInsuranceDetailsViewModel create(String title, WorkfileContact adjusterContact, Claim claim, final ResourceResolver resolver) {
            String str;
            String string;
            RFAppWorkfileContactPhoneType phoneType;
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(claim, "claim");
            Intrinsics.checkNotNullParameter(resolver, "resolver");
            String claimNumber = claim.getClaimNumber();
            String str2 = claimNumber == null ? "" : claimNumber;
            String displayName = adjusterContact != null ? adjusterContact.getDisplayName(false) : null;
            String email = adjusterContact != null ? adjusterContact.getEmail() : null;
            String str3 = email == null ? "" : email;
            final Lazy lazy = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.overview.viewModels.OverviewInsuranceDetailsViewModel$Factory$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return resolver.getString(R.string.mask_phone_number);
                }
            });
            Lazy lazy2 = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.overview.viewModels.OverviewInsuranceDetailsViewModel$Factory$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return OverviewInsuranceDetailsViewModel.Companion.create$lambda$2(lazy);
                }
            });
            ContactPhone primaryPhone = adjusterContact != null ? adjusterContact.getPrimaryPhone() : null;
            if (primaryPhone != null) {
                MaskFormatter maskFormatterCreate$lambda$3 = create$lambda$3(lazy2);
                String number = primaryPhone.getNumber();
                String extension = primaryPhone.getExtension();
                if (extension == null) {
                    extension = "";
                }
                str = maskFormatterCreate$lambda$3.format(number + extension);
            } else {
                str = null;
            }
            String string2 = (primaryPhone == null || (phoneType = primaryPhone.getPhoneType()) == null) ? null : phoneType.toString();
            InsuranceCompany insuranceCompany = claim.getInsuranceCompany();
            String str4 = insuranceCompany != null ? insuranceCompany.carrierName : null;
            if (str4 == null) {
                str4 = "";
            }
            if (str4.length() > 0) {
                string = resolver.getString(R.string.overview_details_company_name_hint);
            } else {
                string = resolver.getString(R.string.overview_details_company_name_empty_hint);
            }
            String str5 = string;
            ContactAddress contactAddress = insuranceCompany != null ? insuranceCompany.claimOfficeAddress : null;
            String streetAddress = contactAddress != null ? contactAddress.getStreetAddress() : null;
            String streetAddress2 = contactAddress != null ? contactAddress.getStreetAddress2() : null;
            String city = contactAddress != null ? contactAddress.getCity() : null;
            String stateCode = contactAddress != null ? contactAddress.getStateCode() : null;
            String zip = contactAddress != null ? contactAddress.getZip() : null;
            String str6 = streetAddress;
            if (str6 == null) {
                str6 = "";
            }
            if (streetAddress2 == null) {
                streetAddress2 = "";
            }
            if (city == null) {
                city = "";
            }
            if (stateCode == null) {
                stateCode = "";
            }
            if (zip == null) {
                zip = "";
            }
            if (displayName == null) {
                displayName = "";
            }
            return new OverviewInsuranceDetailsViewModel(title, str4, str6, streetAddress2, city, stateCode, zip, str2, displayName, str == null ? "" : str, string2 == null ? "" : string2, str3, str5);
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
