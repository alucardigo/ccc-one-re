package com.cccis.cccone.views.vinScan.createWorkfile;

import androidx.autofill.HintConstants;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.net.EstimatingApiProvider;
import com.cccis.cccone.p002domainobjects.ContactPhone;
import com.cccis.cccone.p002domainobjects.ContactType;
import com.cccis.cccone.p002domainobjects.RFAppWorkfileContactPhoneType;
import com.cccis.cccone.p002domainobjects.Vehicle;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.p002domainobjects.WorkfileContact;
import com.cccis.cccone.services.estimating.EstimatingSessionManager;
import com.cccis.cccone.views.vinScan.VinScanProcessor;
import com.cccis.cccone.views.vinScan.common.BaseVinScanStepViewModel;
import com.cccis.cccone.views.vinScan.common.BuildSheetInfo;
import com.cccis.cccone.views.workFile.areas.vehicleOption.viewModels.BuildSheetUtil;
import com.cccis.cccone.views.workFile.common.WorkfileLockPromptProvider;
import com.cccis.framework.barcodeScanner.VinCaptureInfo;
import com.cccis.framework.core.android.tools.PhoneUtil;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CreateWorkfileViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u00102\u001a\u0004\u0018\u000103H\u0086@¢\u0006\u0002\u00104J\b\u00105\u001a\u000206H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u001c\u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010 \u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001fR\u001c\u0010\"\u001a\u0004\u0018\u00010\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001f\"\u0004\b$\u0010%R\u001c\u0010&\u001a\u0004\u0018\u00010\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u001f\"\u0004\b(\u0010%R\u001c\u0010)\u001a\u0004\u0018\u00010\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u001f\"\u0004\b+\u0010%R\u001c\u0010,\u001a\u0004\u0018\u00010\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u001f\"\u0004\b.\u0010%R\u001c\u0010/\u001a\u0004\u0018\u00010\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u001f\"\u0004\b1\u0010%¨\u00067"}, d2 = {"Lcom/cccis/cccone/views/vinScan/createWorkfile/CreateWorkfileViewModel;", "Lcom/cccis/cccone/views/vinScan/common/BaseVinScanStepViewModel;", "vehicle", "Lcom/cccis/cccone/domainobjects/Vehicle;", "vinCaptureInfo", "Lcom/cccis/framework/barcodeScanner/VinCaptureInfo;", "buildSheetInfo", "Lcom/cccis/cccone/views/vinScan/common/BuildSheetInfo;", "vinScanProcessorFactory", "Lcom/cccis/cccone/views/vinScan/VinScanProcessor$Factory;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "estimateApiProvider", "Lcom/cccis/cccone/app/net/EstimatingApiProvider;", "estimateSessionManager", "Lcom/cccis/cccone/services/estimating/EstimatingSessionManager;", "workfileLockPromptProvider", "Lcom/cccis/cccone/views/workFile/common/WorkfileLockPromptProvider;", "buildSheetUtil", "Lcom/cccis/cccone/views/workFile/areas/vehicleOption/viewModels/BuildSheetUtil;", "<init>", "(Lcom/cccis/cccone/domainobjects/Vehicle;Lcom/cccis/framework/barcodeScanner/VinCaptureInfo;Lcom/cccis/cccone/views/vinScan/common/BuildSheetInfo;Lcom/cccis/cccone/views/vinScan/VinScanProcessor$Factory;Lcom/cccis/framework/core/common/analytics/IAnalyticsService;Lcom/cccis/cccone/app/AppViewModel;Lcom/cccis/cccone/app/net/EstimatingApiProvider;Lcom/cccis/cccone/services/estimating/EstimatingSessionManager;Lcom/cccis/cccone/views/workFile/common/WorkfileLockPromptProvider;Lcom/cccis/cccone/views/workFile/areas/vehicleOption/viewModels/BuildSheetUtil;)V", "getVehicle", "()Lcom/cccis/cccone/domainobjects/Vehicle;", "getVinCaptureInfo", "()Lcom/cccis/framework/barcodeScanner/VinCaptureInfo;", "vin", "", "getVin", "()Ljava/lang/String;", "vehicleDescription", "getVehicleDescription", "firstName", "getFirstName", "setFirstName", "(Ljava/lang/String;)V", "lastName", "getLastName", "setLastName", "companyName", "getCompanyName", "setCompanyName", "email", "getEmail", "setEmail", HintConstants.AUTOFILL_HINT_PHONE_NUMBER, "getPhoneNumber", "setPhoneNumber", "createWorkfileAsync", "Lcom/cccis/cccone/domainobjects/WorkFile;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createPrimaryContact", "Lcom/cccis/cccone/domainobjects/WorkfileContact;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CreateWorkfileViewModel extends BaseVinScanStepViewModel {
    public static final int $stable = 8;
    private String companyName;
    private String email;
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private final Vehicle vehicle;
    private final String vehicleDescription;
    private final String vin;
    private final VinCaptureInfo vinCaptureInfo;
    private final VinScanProcessor.Factory vinScanProcessorFactory;

    public /* synthetic */ CreateWorkfileViewModel(Vehicle vehicle, VinCaptureInfo vinCaptureInfo, BuildSheetInfo buildSheetInfo, VinScanProcessor.Factory factory, IAnalyticsService iAnalyticsService, AppViewModel appViewModel, EstimatingApiProvider estimatingApiProvider, EstimatingSessionManager estimatingSessionManager, WorkfileLockPromptProvider workfileLockPromptProvider, BuildSheetUtil buildSheetUtil, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(vehicle, vinCaptureInfo, (i & 4) != 0 ? null : buildSheetInfo, factory, iAnalyticsService, appViewModel, estimatingApiProvider, estimatingSessionManager, workfileLockPromptProvider, buildSheetUtil);
    }

    public final Vehicle getVehicle() {
        return this.vehicle;
    }

    public final VinCaptureInfo getVinCaptureInfo() {
        return this.vinCaptureInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreateWorkfileViewModel(Vehicle vehicle, VinCaptureInfo vinCaptureInfo, BuildSheetInfo buildSheetInfo, VinScanProcessor.Factory vinScanProcessorFactory, IAnalyticsService analyticsService, AppViewModel appViewModel, EstimatingApiProvider estimateApiProvider, EstimatingSessionManager estimateSessionManager, WorkfileLockPromptProvider workfileLockPromptProvider, BuildSheetUtil buildSheetUtil) {
        super(analyticsService, appViewModel, estimateApiProvider, estimateSessionManager, workfileLockPromptProvider, buildSheetUtil);
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        Intrinsics.checkNotNullParameter(vinCaptureInfo, "vinCaptureInfo");
        Intrinsics.checkNotNullParameter(vinScanProcessorFactory, "vinScanProcessorFactory");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        Intrinsics.checkNotNullParameter(estimateApiProvider, "estimateApiProvider");
        Intrinsics.checkNotNullParameter(estimateSessionManager, "estimateSessionManager");
        Intrinsics.checkNotNullParameter(workfileLockPromptProvider, "workfileLockPromptProvider");
        Intrinsics.checkNotNullParameter(buildSheetUtil, "buildSheetUtil");
        this.vehicle = vehicle;
        this.vinCaptureInfo = vinCaptureInfo;
        this.vinScanProcessorFactory = vinScanProcessorFactory;
        this.vin = vinCaptureInfo.getVin();
        String vehicleDescription = vehicle.getVehicleDescription();
        Intrinsics.checkNotNullExpressionValue(vehicleDescription, "getVehicleDescription(...)");
        this.vehicleDescription = vehicleDescription;
        setBuildSheetInfo(buildSheetInfo);
    }

    public final String getVin() {
        return this.vin;
    }

    public final String getVehicleDescription() {
        return this.vehicleDescription;
    }

    public final String getFirstName() {
        return this.firstName;
    }

    public final void setFirstName(String str) {
        this.firstName = str;
    }

    public final String getLastName() {
        return this.lastName;
    }

    public final void setLastName(String str) {
        this.lastName = str;
    }

    public final String getCompanyName() {
        return this.companyName;
    }

    public final void setCompanyName(String str) {
        this.companyName = str;
    }

    public final String getEmail() {
        return this.email;
    }

    public final void setEmail(String str) {
        this.email = str;
    }

    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    public final void setPhoneNumber(String str) {
        this.phoneNumber = str;
    }

    public final Object createWorkfileAsync(Continuation<? super WorkFile> continuation) {
        VinScanProcessor vinScanProcessorCreateInstance$default = VinScanProcessor.Factory.createInstance$default(this.vinScanProcessorFactory, this.vinCaptureInfo, null, 2, null);
        vinScanProcessorCreateInstance$default.setContact(createPrimaryContact());
        vinScanProcessorCreateInstance$default.setVehicle(this.vehicle);
        return vinScanProcessorCreateInstance$default.processAsync(continuation);
    }

    private final WorkfileContact createPrimaryContact() {
        WorkfileContact workfileContact = new WorkfileContact(null, false, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
        String str = this.firstName;
        String string = str != null ? StringsKt.trim((CharSequence) str).toString() : null;
        if (string == null) {
            string = "";
        }
        workfileContact.setFirstName(string);
        String str2 = this.lastName;
        String string2 = str2 != null ? StringsKt.trim((CharSequence) str2).toString() : null;
        if (string2 == null) {
            string2 = "";
        }
        workfileContact.setLastName(string2);
        String str3 = this.companyName;
        String string3 = str3 != null ? StringsKt.trim((CharSequence) str3).toString() : null;
        if (string3 == null) {
            string3 = "";
        }
        workfileContact.setCompanyName(string3);
        workfileContact.setContactType(ContactType.VehicleOwner);
        String companyName = workfileContact.getCompanyName();
        Intrinsics.checkNotNull(companyName);
        workfileContact.setIndividual(companyName.length() == 0);
        String str4 = this.email;
        String string4 = str4 != null ? StringsKt.trim((CharSequence) str4).toString() : null;
        workfileContact.setEmail(string4 != null ? string4 : "");
        String str5 = this.phoneNumber;
        if (str5 != null) {
            String[] phoneInfo = PhoneUtil.getPhoneInfo(PhoneUtil.getUnformattedPhoneNumber(str5));
            String str6 = phoneInfo[0];
            String str7 = phoneInfo[1];
            ContactPhone contactPhone = new ContactPhone(null, null, null, 7, null);
            contactPhone.setPhoneType(RFAppWorkfileContactPhoneType.Mobile);
            contactPhone.setNumber(str6);
            contactPhone.setExtension(str7);
            workfileContact.setPrimaryPhone(contactPhone);
        }
        return workfileContact;
    }
}
