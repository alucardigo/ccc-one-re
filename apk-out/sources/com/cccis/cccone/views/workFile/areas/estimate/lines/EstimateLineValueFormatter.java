package com.cccis.cccone.views.workFile.areas.estimate.lines;

import java.io.Serializable;
import java.math.RoundingMode;
import java.text.NumberFormat;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: EstimateLineValueFormatter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0004\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u001c\u0010\u000f\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/estimate/lines/EstimateLineValueFormatter;", "Lcom/cccis/cccone/views/workFile/areas/estimate/lines/IEstimateLineValueFormatter;", "<init>", "()V", "decimalFormatter", "Ljava/text/NumberFormat;", "kotlin.jvm.PlatformType", "currencyFormatter", "defaultValue", "", "decimalString", "value", "", "useDefault", "", "currencyString", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EstimateLineValueFormatter implements IEstimateLineValueFormatter {
    private final NumberFormat currencyFormatter;
    private final NumberFormat decimalFormatter;
    private final String defaultValue;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public /* synthetic */ EstimateLineValueFormatter(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private EstimateLineValueFormatter() {
        NumberFormat numberInstance = NumberFormat.getNumberInstance();
        this.decimalFormatter = numberInstance;
        NumberFormat currencyInstance = NumberFormat.getCurrencyInstance();
        this.currencyFormatter = currencyInstance;
        numberInstance.setMinimumFractionDigits(1);
        numberInstance.setMaximumFractionDigits(1);
        currencyInstance.setRoundingMode(RoundingMode.HALF_UP);
        this.defaultValue = "0.0";
    }

    @Override // com.cccis.cccone.views.workFile.areas.estimate.lines.IEstimateLineValueFormatter
    public String decimalString(Number value, boolean useDefault) {
        Serializable serializable = value;
        if (value == null) {
            serializable = useDefault ? this.defaultValue : null;
        }
        return this.decimalFormatter.format(serializable);
    }

    @Override // com.cccis.cccone.views.workFile.areas.estimate.lines.IEstimateLineValueFormatter
    public String currencyString(Number value, boolean useDefault) {
        Serializable serializable = value;
        if (value == null) {
            serializable = useDefault ? this.defaultValue : null;
        }
        return this.currencyFormatter.format(serializable);
    }

    /* JADX INFO: compiled from: EstimateLineValueFormatter.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/estimate/lines/EstimateLineValueFormatter$Companion;", "", "<init>", "()V", "create", "Lcom/cccis/cccone/views/workFile/areas/estimate/lines/EstimateLineValueFormatter;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final EstimateLineValueFormatter create() {
            return new EstimateLineValueFormatter(null);
        }
    }
}
