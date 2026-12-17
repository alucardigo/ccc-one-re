package com.cccis.cccone.views.workFile.areas.estimate.lines;

import com.cccis.cccone.p002domainobjects.EstimateLineItem;
import com.cccis.cccone.p002domainobjects.EstimateLineType;
import com.cccis.cccone.views.workFile.areas.common.estimate.EstimateStyleLineViewModel;
import com.cccis.framework.core.android.imaging.Options;
import com.cccis.framework.core.android.objectModel.Resource;
import com.cccis.framework.ui.R;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: EstimateLineViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\"\u001a\u00020#2\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0012\u0010)\u001a\u00020#2\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\nR\"\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\"\u0010\u0010\u001a\u0004\u0018\u00010\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\"\u0010\u0012\u001a\u0004\u0018\u00010\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u001e\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\nR\"\u0010\u0015\u001a\u0004\u0018\u00010\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0013\u0010\u0017\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000fR\u0011\u0010\u0019\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\nR\u0011\u0010\u001a\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u001e\u001a\u00020\u001f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u001e\u0010$\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\nR\u001e\u0010%\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\nR\u001e\u0010&\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\nR\u001e\u0010'\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\nR\u001e\u0010(\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\n¨\u0006*"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/estimate/lines/EstimateLineViewModel;", "Lcom/cccis/cccone/views/workFile/areas/common/estimate/EstimateStyleLineViewModel;", "lineItem", "Lcom/cccis/cccone/domainobjects/EstimateLineItem;", "isLatestSupplement", "", "formatter", "Lcom/cccis/cccone/views/workFile/areas/estimate/lines/IEstimateLineValueFormatter;", "<init>", "(Lcom/cccis/cccone/domainobjects/EstimateLineItem;ZLcom/cccis/cccone/views/workFile/areas/estimate/lines/IEstimateLineValueFormatter;)V", "()Z", "value", "", "supplementNumber", "getSupplementNumber", "()Ljava/lang/String;", "extraPrice", "getExtraPrice", "laborHours", "getLaborHours", "isSupplement", "paintHours", "getPaintHours", "originalDescription", "getOriginalDescription", "isHeader", "clickableBackgroundResource", "Lcom/cccis/framework/core/android/objectModel/Resource$Platform$Id;", "getClickableBackgroundResource", "()Lcom/cccis/framework/core/android/objectModel/Resource$Platform$Id;", "clickableBackgroundImageOptions", "Lcom/cccis/framework/core/android/imaging/Options;", "getClickableBackgroundImageOptions", "()Lcom/cccis/framework/core/android/imaging/Options;", "initializeNonGroupHeaderItem", "", "isDescriptionUnderlined", "isLaborUnderlined", "isPaintUnderlined", "isQuantityUnderlined", "isExtPriceUnderlined", "configureLineStyle", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class EstimateLineViewModel extends EstimateStyleLineViewModel {
    public static final int $stable = 8;
    private final Options clickableBackgroundImageOptions;
    private final Resource.Platform.Id clickableBackgroundResource;
    private String extraPrice;
    private boolean isDescriptionUnderlined;
    private boolean isExtPriceUnderlined;
    private final boolean isHeader;
    private boolean isLaborUnderlined;
    private final boolean isLatestSupplement;
    private boolean isPaintUnderlined;
    private boolean isQuantityUnderlined;
    private boolean isSupplement;
    private String laborHours;
    private final String originalDescription;
    private String paintHours;
    private String supplementNumber;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EstimateLineViewModel(EstimateLineItem estimateLineItem, boolean z, IEstimateLineValueFormatter formatter) {
        String lowerCase;
        String modifiedSupplementNumber;
        super(estimateLineItem, formatter);
        Intrinsics.checkNotNullParameter(formatter, "formatter");
        this.isLatestSupplement = z;
        String modifiedSupplementNumber2 = null;
        this.originalDescription = estimateLineItem != null ? estimateLineItem.getDescription() : null;
        this.isHeader = getType() == EstimateLineType.GroupHeader;
        this.clickableBackgroundResource = new Resource.Platform.Id(R.drawable.estimate_clickable_line_background);
        this.clickableBackgroundImageOptions = new Options(null, null, null, 7, null);
        this.supplementNumber = estimateLineItem != null ? estimateLineItem.getModifiedSupplementNumber() : null;
        if (estimateLineItem == null || (modifiedSupplementNumber = estimateLineItem.getModifiedSupplementNumber()) == null) {
            lowerCase = null;
        } else {
            lowerCase = modifiedSupplementNumber.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        boolean zAreEqual = Intrinsics.areEqual(lowerCase, "e01");
        this.isSupplement = !zAreEqual;
        if (!zAreEqual && estimateLineItem != null) {
            modifiedSupplementNumber2 = estimateLineItem.getModifiedSupplementNumber();
        }
        this.supplementNumber = modifiedSupplementNumber2;
    }

    /* JADX INFO: renamed from: isLatestSupplement, reason: from getter */
    public final boolean getIsLatestSupplement() {
        return this.isLatestSupplement;
    }

    public /* synthetic */ EstimateLineViewModel(EstimateLineItem estimateLineItem, boolean z, EstimateLineValueFormatter estimateLineValueFormatter, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(estimateLineItem, z, (i & 4) != 0 ? EstimateLineValueFormatter.INSTANCE.create() : estimateLineValueFormatter);
    }

    public final String getSupplementNumber() {
        return this.supplementNumber;
    }

    public final String getExtraPrice() {
        return this.extraPrice;
    }

    public final String getLaborHours() {
        return this.laborHours;
    }

    /* JADX INFO: renamed from: isSupplement, reason: from getter */
    public final boolean getIsSupplement() {
        return this.isSupplement;
    }

    public final String getPaintHours() {
        return this.paintHours;
    }

    public final String getOriginalDescription() {
        return this.originalDescription;
    }

    /* JADX INFO: renamed from: isHeader, reason: from getter */
    public final boolean getIsHeader() {
        return this.isHeader;
    }

    public final Resource.Platform.Id getClickableBackgroundResource() {
        return this.clickableBackgroundResource;
    }

    public final Options getClickableBackgroundImageOptions() {
        return this.clickableBackgroundImageOptions;
    }

    @Override // com.cccis.cccone.views.workFile.areas.common.estimate.EstimateStyleLineViewModel
    public void initializeNonGroupHeaderItem(EstimateLineItem lineItem, IEstimateLineValueFormatter formatter) {
        String strReplace$default;
        Intrinsics.checkNotNullParameter(formatter, "formatter");
        super.initializeNonGroupHeaderItem(lineItem, formatter);
        if (lineItem == null) {
            return;
        }
        if (Intrinsics.areEqual((Object) lineItem.getIsPriceIncluded(), (Object) true)) {
            strReplace$default = "Incl.";
        } else {
            String strCurrencyString = formatter.currencyString(lineItem.getExtPrice(), false);
            strReplace$default = strCurrencyString != null ? StringsKt.replace$default(strCurrencyString, "$", "", false, 4, (Object) null) : null;
        }
        this.extraPrice = strReplace$default;
        if (getType() == EstimateLineType.Manual || getType() == EstimateLineType.PartCode) {
            this.laborHours = Intrinsics.areEqual((Object) lineItem.getIsLaborIncluded(), (Object) true) ? "Incl." : formatter.decimalString(lineItem.getLaborHours(), false);
            this.paintHours = Intrinsics.areEqual((Object) lineItem.getIsPaintIncluded(), (Object) true) ? "Incl." : formatter.decimalString(lineItem.getPaintHours(), false);
        } else {
            this.laborHours = initializeNonGroupHeaderItem$lineItemStringValue(formatter, lineItem.getLaborHours(), lineItem.getIsLaborModified(), lineItem.getIsLaborIncluded());
            this.paintHours = initializeNonGroupHeaderItem$lineItemStringValue(formatter, lineItem.getPaintHours(), lineItem.getIsPaintModified(), lineItem.getIsPaintIncluded());
        }
    }

    private static final String initializeNonGroupHeaderItem$lineItemStringValue(IEstimateLineValueFormatter iEstimateLineValueFormatter, Double d, Boolean bool, Boolean bool2) {
        if (d == null) {
            return null;
        }
        double dDoubleValue = d.doubleValue();
        if (Intrinsics.areEqual((Object) bool2, (Object) true)) {
            return "Incl.";
        }
        if (dDoubleValue != 0.0d || Intrinsics.areEqual((Object) bool, (Object) true)) {
            return iEstimateLineValueFormatter.decimalString(Double.valueOf(dDoubleValue), true);
        }
        return null;
    }

    /* JADX INFO: renamed from: isDescriptionUnderlined, reason: from getter */
    public final boolean getIsDescriptionUnderlined() {
        return this.isDescriptionUnderlined;
    }

    /* JADX INFO: renamed from: isLaborUnderlined, reason: from getter */
    public final boolean getIsLaborUnderlined() {
        return this.isLaborUnderlined;
    }

    /* JADX INFO: renamed from: isPaintUnderlined, reason: from getter */
    public final boolean getIsPaintUnderlined() {
        return this.isPaintUnderlined;
    }

    /* JADX INFO: renamed from: isQuantityUnderlined, reason: from getter */
    public final boolean getIsQuantityUnderlined() {
        return this.isQuantityUnderlined;
    }

    /* JADX INFO: renamed from: isExtPriceUnderlined, reason: from getter */
    public final boolean getIsExtPriceUnderlined() {
        return this.isExtPriceUnderlined;
    }

    private static final boolean configureLineStyle$shouldUnderlineField(EstimateLineViewModel estimateLineViewModel, Boolean bool) {
        return estimateLineViewModel.shouldUnderline(estimateLineViewModel.getType(), bool, estimateLineViewModel.getIsFrameSheetLine(), true);
    }

    @Override // com.cccis.cccone.views.workFile.areas.common.estimate.EstimateStyleLineViewModel
    public void configureLineStyle(EstimateLineItem lineItem) {
        if (lineItem != null) {
            this.isDescriptionUnderlined = configureLineStyle$shouldUnderlineField(this, lineItem.getIsDescriptionModified());
            this.isLaborUnderlined = configureLineStyle$shouldUnderlineField(this, lineItem.getIsLaborModified());
            this.isPaintUnderlined = configureLineStyle$shouldUnderlineField(this, lineItem.getIsPaintModified());
            this.isQuantityUnderlined = configureLineStyle$shouldUnderlineField(this, false);
            this.isExtPriceUnderlined = configureLineStyle$shouldUnderlineField(this, lineItem.getIsExtPriceModified());
        }
    }
}
