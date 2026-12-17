package com.cccis.cccone.views.workFile.areas.jumpstart;

import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.style.StyleSpan;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.text.PlatformSpanStyle;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.unit.TextUnit;
import com.cccis.cccone.businessLogic.IWorkfileBusinessLogic;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.p002domainobjects.ClaimType;
import com.cccis.cccone.p002domainobjects.InsuranceCompany;
import com.cccis.cccone.p002domainobjects.PointOfImpact;
import com.cccis.cccone.p002domainobjects.Vehicle;
import com.cccis.cccone.views.workFile.areas.vehicle.claimOffice.ClaimOfficeImpactPointRepository;
import com.cccis.cccone.views.workFile.areas.vehicle.claimOffice.ClaimOfficePoiLabels;
import com.cccis.cccone.views.workFile.areas.vehicle.claimOffice.ClaimOfficePoiLabelsKt;
import com.cccis.cccone.views.workFile.models.WorkFileModel;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.api.Tracer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JumpStartValidator.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0017"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/jumpstart/JumpStartValidator;", "", "workfileBusinessLogic", "Lcom/cccis/cccone/businessLogic/IWorkfileBusinessLogic;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "claimOfficeImpactPoints", "Lcom/cccis/cccone/views/workFile/areas/vehicle/claimOffice/ClaimOfficeImpactPointRepository;", "<init>", "(Lcom/cccis/cccone/businessLogic/IWorkfileBusinessLogic;Lcom/cccis/framework/core/common/analytics/IAnalyticsService;Lcom/cccis/cccone/views/workFile/areas/vehicle/claimOffice/ClaimOfficeImpactPointRepository;)V", "boldStyle", "Landroidx/compose/ui/text/SpanStyle;", "workfile", "Lcom/cccis/cccone/views/workFile/models/WorkFileModel;", "getWorkfile", "()Lcom/cccis/cccone/views/workFile/models/WorkFileModel;", "validate", "Lcom/cccis/cccone/views/workFile/areas/jumpstart/JumpStartValidationMessage;", "isPOISupported", "", "poi", "Lcom/cccis/cccone/domainobjects/PointOfImpact;", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class JumpStartValidator {
    private final IAnalyticsService analyticsService;
    private final SpanStyle boldStyle;
    private final ClaimOfficeImpactPointRepository claimOfficeImpactPoints;
    private final IWorkfileBusinessLogic workfileBusinessLogic;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final List<PointOfImpact> validPOIList = CollectionsKt.listOf((Object[]) new PointOfImpact[]{PointOfImpact.POI1, PointOfImpact.POI2, PointOfImpact.POI3, PointOfImpact.POI4, PointOfImpact.POI5, PointOfImpact.POI6, PointOfImpact.POI7, PointOfImpact.POI8, PointOfImpact.POI9, PointOfImpact.POI10, PointOfImpact.POI11, PointOfImpact.POI12});

    public JumpStartValidator(IWorkfileBusinessLogic workfileBusinessLogic, IAnalyticsService analyticsService, ClaimOfficeImpactPointRepository claimOfficeImpactPoints) {
        Intrinsics.checkNotNullParameter(workfileBusinessLogic, "workfileBusinessLogic");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(claimOfficeImpactPoints, "claimOfficeImpactPoints");
        this.workfileBusinessLogic = workfileBusinessLogic;
        this.analyticsService = analyticsService;
        this.claimOfficeImpactPoints = claimOfficeImpactPoints;
        this.boldStyle = new SpanStyle(Color.INSTANCE.m6613getBlack0d7_KjU(), TextUnit.INSTANCE.m9629getUnspecifiedXSAIIZE(), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65528, (DefaultConstructorMarker) null);
    }

    private final WorkFileModel getWorkfile() {
        WorkFileModel value = this.workfileBusinessLogic.getWorkfileState().getValue();
        if (value != null) {
            return value;
        }
        throw new IllegalStateException("workfileBusinessLogic has no workfileState");
    }

    public final JumpStartValidationMessage validate() {
        Vehicle vehicleInfo = getWorkfile().getVehicleInfo();
        if (vehicleInfo == null) {
            Tracer.traceWarning("vehicle info is null on Workfile", new Object[0]);
            return new JumpStartValidationMessage("Vehicle not selected", new SpannableString(""));
        }
        Integer num = vehicleInfo.year;
        if (num != null && num.intValue() < 2001) {
            this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_ESTIMATE, EventNames.EVENT_NAME_JUMPSTART_WORKFILE_INVALID, "Invalid Year");
            SpannableStringBuilder spannableStringBuilderAppend = new SpannableStringBuilder().append((CharSequence) "Vehicle year must be ");
            Intrinsics.checkNotNullExpressionValue(spannableStringBuilderAppend, "append(...)");
            StyleSpan styleSpan = new StyleSpan(1);
            int length = spannableStringBuilderAppend.length();
            spannableStringBuilderAppend.append((CharSequence) "2001");
            spannableStringBuilderAppend.setSpan(styleSpan, length, spannableStringBuilderAppend.length(), 17);
            SpannableStringBuilder spannableStringBuilderAppend2 = spannableStringBuilderAppend.append((CharSequence) " or later to Jumpstart the estimate.");
            Intrinsics.checkNotNull(spannableStringBuilderAppend2);
            return new JumpStartValidationMessage("Unsupported vehicle year", SpannedString.valueOf(spannableStringBuilderAppend2));
        }
        if (getWorkfile().getClaimInfo().getClaimTypeId() != ClaimType.ClaimTypeVehicle) {
            this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_ESTIMATE, EventNames.EVENT_NAME_JUMPSTART_WORKFILE_INVALID, "Invalid Claim Type");
            SpannableStringBuilder spannableStringBuilderAppend3 = new SpannableStringBuilder().append((CharSequence) "Claim type must be ").append(EventNames.Categories.EVENT_CATEGORY_NAME_VEHICLE, this.boldStyle, 33).append((CharSequence) " to Jumpstart the estimate.");
            Intrinsics.checkNotNull(spannableStringBuilderAppend3);
            return new JumpStartValidationMessage("Unsupported claim type", SpannedString.valueOf(spannableStringBuilderAppend3));
        }
        if (vehicleInfo.cccRefID == null) {
            this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_ESTIMATE, EventNames.EVENT_NAME_JUMPSTART_WORKFILE_INVALID, "No CCCRefId");
            return new JumpStartValidationMessage("Unsupported vehicle", new SpannableString("Vehicle must be selected from the database to Jumpstart the estimate."));
        }
        if (vehicleInfo.motorChapterID == null) {
            this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_ESTIMATE, EventNames.EVENT_NAME_JUMPSTART_WORKFILE_INVALID, "No Motor Ch");
            return new JumpStartValidationMessage("Unsupported vehicle", new SpannableString("Detailed data does not exist for the selected vehicle."));
        }
        PointOfImpact pointOfImpact = vehicleInfo.primaryPOI;
        if (pointOfImpact == null) {
            this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_ESTIMATE, EventNames.EVENT_NAME_JUMPSTART_WORKFILE_INVALID, "No POI");
            return new JumpStartValidationMessage(JumpStartValidatorKt.PRIMARY_IMPACT_REQUIRED, new SpannableString("Please select an impact point to jumpstart your estimate."));
        }
        if (isPOISupported(pointOfImpact)) {
            return null;
        }
        this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_ESTIMATE, EventNames.EVENT_NAME_JUMPSTART_WORKFILE_INVALID, "Invalid POI");
        ClaimOfficeImpactPointRepository claimOfficeImpactPointRepository = this.claimOfficeImpactPoints;
        InsuranceCompany insuranceCompany = getWorkfile().getClaimInfo().getInsuranceCompany();
        ClaimOfficePoiLabels claimOfficePoiLabelsLabelsFor = claimOfficeImpactPointRepository.labelsFor(insuranceCompany != null ? insuranceCompany.carrierCode : null);
        SpannableStringBuilder spannableStringBuilderAppend4 = new SpannableStringBuilder().append((CharSequence) "Primary impact point ");
        Intrinsics.checkNotNullExpressionValue(spannableStringBuilderAppend4, "append(...)");
        StyleSpan styleSpan2 = new StyleSpan(1);
        int length2 = spannableStringBuilderAppend4.length();
        spannableStringBuilderAppend4.append((CharSequence) ClaimOfficePoiLabelsKt.labelOf(claimOfficePoiLabelsLabelsFor, pointOfImpact));
        spannableStringBuilderAppend4.setSpan(styleSpan2, length2, spannableStringBuilderAppend4.length(), 17);
        SpannableStringBuilder spannableStringBuilderAppend5 = spannableStringBuilderAppend4.append((CharSequence) " is not supported for Jumpstart.");
        Intrinsics.checkNotNull(spannableStringBuilderAppend5);
        return new JumpStartValidationMessage("Unsupported impact point", SpannedString.valueOf(spannableStringBuilderAppend5));
    }

    private final boolean isPOISupported(PointOfImpact poi) {
        return validPOIList.contains(poi);
    }

    /* JADX INFO: compiled from: JumpStartValidator.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005J\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/jumpstart/JumpStartValidator$Companion;", "", "<init>", "()V", "validPOIList", "", "Lcom/cccis/cccone/domainobjects/PointOfImpact;", "getValidPOIList", "", "getValidPrimaryPoiList", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<String> getValidPOIList() {
            List list = JumpStartValidator.validPOIList;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((PointOfImpact) it.next()).toString());
            }
            return arrayList;
        }

        public final List<PointOfImpact> getValidPrimaryPoiList() {
            return JumpStartValidator.validPOIList;
        }
    }
}
