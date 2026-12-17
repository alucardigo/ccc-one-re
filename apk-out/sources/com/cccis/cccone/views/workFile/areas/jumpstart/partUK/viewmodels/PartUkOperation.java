package com.cccis.cccone.views.workFile.areas.jumpstart.partUK.viewmodels;

import com.cccis.cccone.services.jumpstart.JumpStartSettingsService;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.ktor.sse.ServerSentEventKt;
import java.text.DecimalFormat;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PartUkOperation.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b#\b\u0007\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\b\u00100\u001a\u00020\u0005H\u0002J\u0006\u00101\u001a\u00020\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0015\"\u0004\b\u001d\u0010\u0017R\u001e\u0010\t\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\"\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001e\u0010\n\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\"\u001a\u0004\b#\u0010\u001f\"\u0004\b$\u0010!R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0015\"\u0004\b*\u0010\u0017R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010+\"\u0004\b,\u0010-R\u0011\u0010.\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b/\u0010\u0015¨\u00062"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/jumpstart/partUK/viewmodels/PartUkOperation;", "", "settings", "Lcom/cccis/cccone/services/jumpstart/JumpStartSettingsService;", "estimateOperationType", "", "confidencePercentage", "", "confidencePercentageString", "predictedLaborHours", "laborHours", "universalKey", "", FirebaseAnalytics.Param.LOCATION, "isAutoSelected", "", "<init>", "(Lcom/cccis/cccone/services/jumpstart/JumpStartSettingsService;Ljava/lang/String;DLjava/lang/String;Ljava/lang/Double;Ljava/lang/Double;ILjava/lang/String;Z)V", "getSettings", "()Lcom/cccis/cccone/services/jumpstart/JumpStartSettingsService;", "getEstimateOperationType", "()Ljava/lang/String;", "setEstimateOperationType", "(Ljava/lang/String;)V", "getConfidencePercentage", "()D", "setConfidencePercentage", "(D)V", "getConfidencePercentageString", "setConfidencePercentageString", "getPredictedLaborHours", "()Ljava/lang/Double;", "setPredictedLaborHours", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "getLaborHours", "setLaborHours", "getUniversalKey", "()I", "setUniversalKey", "(I)V", "getLocation", "setLocation", "()Z", "setAutoSelected", "(Z)V", "infoDisplay", "getInfoDisplay", "determineInfoDisplay", "isEmpty", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PartUkOperation {
    public static final int $stable = 8;
    private double confidencePercentage;
    private String confidencePercentageString;
    private String estimateOperationType;
    private boolean isAutoSelected;
    private Double laborHours;
    private String location;
    private Double predictedLaborHours;
    private final JumpStartSettingsService settings;
    private int universalKey;

    public PartUkOperation(JumpStartSettingsService settings, String estimateOperationType, double d, String confidencePercentageString, Double d2, Double d3, int i, String str, boolean z) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(estimateOperationType, "estimateOperationType");
        Intrinsics.checkNotNullParameter(confidencePercentageString, "confidencePercentageString");
        this.settings = settings;
        this.estimateOperationType = estimateOperationType;
        this.confidencePercentage = d;
        this.confidencePercentageString = confidencePercentageString;
        this.predictedLaborHours = d2;
        this.laborHours = d3;
        this.universalKey = i;
        this.location = str;
        this.isAutoSelected = z;
    }

    public final JumpStartSettingsService getSettings() {
        return this.settings;
    }

    public final String getEstimateOperationType() {
        return this.estimateOperationType;
    }

    public final void setEstimateOperationType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.estimateOperationType = str;
    }

    public final double getConfidencePercentage() {
        return this.confidencePercentage;
    }

    public final void setConfidencePercentage(double d) {
        this.confidencePercentage = d;
    }

    public /* synthetic */ PartUkOperation(JumpStartSettingsService jumpStartSettingsService, String str, double d, String str2, Double d2, Double d3, int i, String str3, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(jumpStartSettingsService, str, (i2 & 4) != 0 ? 0.0d : d, (i2 & 8) != 0 ? "" : str2, (i2 & 16) != 0 ? null : d2, (i2 & 32) != 0 ? null : d3, (i2 & 64) != 0 ? -1 : i, (i2 & 128) != 0 ? null : str3, (i2 & 256) != 0 ? false : z);
    }

    public final String getConfidencePercentageString() {
        return this.confidencePercentageString;
    }

    public final void setConfidencePercentageString(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.confidencePercentageString = str;
    }

    public final Double getPredictedLaborHours() {
        return this.predictedLaborHours;
    }

    public final void setPredictedLaborHours(Double d) {
        this.predictedLaborHours = d;
    }

    public final Double getLaborHours() {
        return this.laborHours;
    }

    public final void setLaborHours(Double d) {
        this.laborHours = d;
    }

    public final int getUniversalKey() {
        return this.universalKey;
    }

    public final void setUniversalKey(int i) {
        this.universalKey = i;
    }

    public final String getLocation() {
        return this.location;
    }

    public final void setLocation(String str) {
        this.location = str;
    }

    /* JADX INFO: renamed from: isAutoSelected, reason: from getter */
    public final boolean getIsAutoSelected() {
        return this.isAutoSelected;
    }

    public final void setAutoSelected(boolean z) {
        this.isAutoSelected = z;
    }

    public final String getInfoDisplay() {
        return determineInfoDisplay();
    }

    private final String determineInfoDisplay() {
        if (Intrinsics.areEqual(this.estimateOperationType, "Repair")) {
            String string = "";
            if ((this.settings.getDisplayOperationPredictions() || !this.isAutoSelected) && this.laborHours != null) {
                string = new DecimalFormat("0.0").format(this.laborHours).toString();
            }
            return StringsKt.trimEnd((CharSequence) (this.estimateOperationType + ServerSentEventKt.SPACE + string)).toString();
        }
        return this.estimateOperationType;
    }

    public final boolean isEmpty() {
        return this.estimateOperationType.length() == 0;
    }
}
