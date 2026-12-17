package com.cccis.cccone.app.pendo;

import android.app.Application;
import android.util.Base64;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.IAppViewModelProvider;
import com.cccis.cccone.p002domainobjects.AuthenticationResponse;
import com.cccis.cccone.p002domainobjects.RepairFacility;
import com.cccis.cccone.services.authorization.AuthenticationResponsePendoExtKt;
import com.cccis.cccone.xrfmobile.core.pendo.PendoSessionData;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.exceptions.CCCBusinessLogicException;
import java.security.MessageDigest;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import sdk.pendo.io.Pendo;
import sdk.pendo.io.views.custom.PendoAbstractRadioButton;

/* JADX INFO: compiled from: AndroidPendoService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\n\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\n\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002J\n\u0010\u0013\u001a\u0004\u0018\u00010\u0011H\u0016J(\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u000f2\u0016\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0018\u00010\u0017H\u0016J\u0010\u0010\u0019\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u000fH\u0016J(\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u000f2\u0016\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0018\u00010\u0017H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/cccis/cccone/app/pendo/AndroidPendoService;", "Lcom/cccis/cccone/app/pendo/IAndroidPendoService;", "app", "Landroid/app/Application;", "appViewModelProvider", "Lcom/cccis/cccone/app/IAppViewModelProvider;", "<init>", "(Landroid/app/Application;Lcom/cccis/cccone/app/IAppViewModelProvider;)V", "appVM", "Lcom/cccis/cccone/app/AppViewModel;", "getAppVM", "()Lcom/cccis/cccone/app/AppViewModel;", "configurePendo", "", "key", "", "startPendoSession", "Lcom/cccis/cccone/xrfmobile/core/pendo/PendoSessionData;", "getPendoSessionData", "restartPendoSession", "track", "eventName", "properties", "", "", "trackPage", "pageId", "logAnalyticsParams", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AndroidPendoService implements IAndroidPendoService {
    public static final int $stable = 8;
    private final Application app;
    private final IAppViewModelProvider appViewModelProvider;

    @Inject
    public AndroidPendoService(Application app, IAppViewModelProvider appViewModelProvider) {
        Intrinsics.checkNotNullParameter(app, "app");
        Intrinsics.checkNotNullParameter(appViewModelProvider, "appViewModelProvider");
        this.app = app;
        this.appViewModelProvider = appViewModelProvider;
    }

    private final AppViewModel getAppVM() {
        AppViewModel appViewModel = this.appViewModelProvider.getAppViewModel();
        Intrinsics.checkNotNull(appViewModel);
        return appViewModel;
    }

    @Override // com.cccis.cccone.app.pendo.IAndroidPendoService
    public void configurePendo(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Pendo.setup(this.app, key, new Pendo.PendoOptions.Builder().build(), null);
    }

    @Override // com.cccis.cccone.app.pendo.IAndroidPendoService
    public PendoSessionData startPendoSession() {
        PendoSessionData pendoSessionData = getPendoSessionData();
        if (pendoSessionData == null) {
            return null;
        }
        Pendo.startSession(pendoSessionData.getId(), pendoSessionData.getAccountId(), pendoSessionData.getVisitorData(), pendoSessionData.getAccountData());
        return pendoSessionData;
    }

    private final PendoSessionData getPendoSessionData() {
        String strValueOf;
        String str;
        String username = getAppVM().getUsername();
        Intrinsics.checkNotNullExpressionValue(username, "getUsername(...)");
        if (username.length() == 0) {
            Tracer.traceError(new CCCBusinessLogicException("Missing user name", null, 0, 6, null), "Pendo:StartSession missing required pendo session data", new Object[0]);
            return null;
        }
        String defaultRfLicenseNumber = getAppVM().getDefaultRfLicenseNumber();
        Intrinsics.checkNotNullExpressionValue(defaultRfLicenseNumber, "getDefaultRfLicenseNumber(...)");
        if (defaultRfLicenseNumber.length() == 0) {
            Tracer.traceError(new CCCBusinessLogicException("Missing default repair facility license number", null, 0, 6, null), "Pendo:StartSession missing required pendo session data", new Object[0]);
            return null;
        }
        String username2 = getAppVM().getUsername();
        Intrinsics.checkNotNullExpressionValue(username2, "getUsername(...)");
        Locale US = Locale.US;
        Intrinsics.checkNotNullExpressionValue(US, "US");
        String lowerCase = username2.toLowerCase(US);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        byte[] bytes = (getAppVM().getUserId() + "_" + lowerCase).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        String strEncodeToString = Base64.encodeToString(MessageDigest.getInstance("MD5").digest(bytes), 0);
        RepairFacility selectedRepairFacility = getAppVM().getSelectedRepairFacility();
        String str2 = PendoAbstractRadioButton.ICON_NONE;
        if (selectedRepairFacility == null || (strValueOf = String.valueOf(selectedRepairFacility.id)) == null) {
            strValueOf = PendoAbstractRadioButton.ICON_NONE;
        }
        String defaultRfLicenseNumber2 = getAppVM().getDefaultRfLicenseNumber();
        if (defaultRfLicenseNumber2.length() == 0) {
            defaultRfLicenseNumber2 = PendoAbstractRadioButton.ICON_NONE;
        }
        Intrinsics.checkNotNullExpressionValue(defaultRfLicenseNumber2, "ifEmpty(...)");
        String str3 = defaultRfLicenseNumber2;
        String strValueOf2 = String.valueOf(getAppVM().getRepairer().id);
        AuthenticationResponse credentials = getAppVM().getCredentials();
        Intrinsics.checkNotNullExpressionValue(credentials, "getCredentials(...)");
        Pair[] pairArr = new Pair[8];
        pairArr[0] = TuplesKt.to("id", strEncodeToString);
        pairArr[1] = TuplesKt.to("CCCONE_Is_Estimator", getAppVM().isUserServiceWriter() ? "true" : "false");
        pairArr[2] = TuplesKt.to("CCCONE_Permissions", AuthenticationResponsePendoExtKt.getPermissionsString(credentials));
        pairArr[3] = TuplesKt.to("CCCONE_User_Role", getAppVM().isUserTechnician() ? "Technician" : "Licensed");
        pairArr[4] = TuplesKt.to("CCCONE_Home_License_Number", str3);
        String selectedRfLicenseNumber = getAppVM().getSelectedRfLicenseNumber();
        if (selectedRfLicenseNumber.length() == 0) {
            selectedRfLicenseNumber = PendoAbstractRadioButton.ICON_NONE;
        }
        pairArr[5] = TuplesKt.to("CCCONE_Active_License_Number", selectedRfLicenseNumber);
        pairArr[6] = TuplesKt.to("CCCONE_Parent_Account_ID", strValueOf2);
        pairArr[7] = TuplesKt.to("CCCONE_Active_Repair_Facility_ID", strValueOf);
        Map mapMapOf = MapsKt.mapOf(pairArr);
        Pair[] pairArr2 = new Pair[5];
        pairArr2[0] = TuplesKt.to("id", str3);
        pairArr2[1] = TuplesKt.to("CCCONE_Features", AuthenticationResponsePendoExtKt.getFeaturesString(credentials));
        RepairFacility selectedRepairFacility2 = getAppVM().getSelectedRepairFacility();
        if (selectedRepairFacility2 != null && (str = selectedRepairFacility2.name) != null) {
            str2 = str;
        }
        pairArr2[2] = TuplesKt.to("CCCONE_Repair_Facility_Name", str2);
        pairArr2[3] = TuplesKt.to("CCCONE_Parent_Account_ID", strValueOf2);
        pairArr2[4] = TuplesKt.to("CCCONE_Is_Estimating_Only", String.valueOf(getAppVM().getRepairer().isEstimatingOnly));
        Map mapMapOf2 = MapsKt.mapOf(pairArr2);
        Intrinsics.checkNotNull(strEncodeToString);
        return new PendoSessionData(strEncodeToString, str3, mapMapOf, mapMapOf2);
    }

    @Override // com.cccis.cccone.app.pendo.IAndroidPendoService
    public PendoSessionData restartPendoSession() {
        Pendo.endSession();
        return startPendoSession();
    }

    @Override // com.cccis.cccone.app.pendo.IAndroidPendoService
    public void track(String eventName, Map<String, ? extends Object> properties) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        logAnalyticsParams(eventName, properties);
        Pendo.track(eventName, properties);
    }

    @Override // com.cccis.cccone.app.pendo.IAndroidPendoService
    public void trackPage(String pageId) {
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        logAnalyticsParams(pageId, null);
        Pendo.track(pageId, null);
    }

    private final void logAnalyticsParams(String eventName, Map<String, ? extends Object> properties) {
        StringBuilder sb = new StringBuilder("track pendo event=`" + eventName + "`");
        if (properties != null) {
            sb.append(", props=");
            for (String str : properties.keySet()) {
                sb.append(str);
                sb.append(": `");
                sb.append(properties.get(str));
                sb.append("` ");
            }
        }
        Tracer.traceInfo(sb.toString(), new Object[0]);
    }
}
