package com.cccis.cccone.views.workFile.areas.parts;

import androidx.core.app.NotificationCompat;
import com.cccis.cccone.p002domainobjects.BackorderStatus;
import com.cccis.cccone.p002domainobjects.EstimateLineItem;
import com.cccis.cccone.p002domainobjects.PartLineItem;
import com.cccis.cccone.p002domainobjects.PartsKt;
import com.cccis.framework.core.android.imaging.Options;
import com.cccis.framework.core.android.objectModel.Resource;
import com.cccis.framework.core.android.tools.ResourceResolver;
import com.cccis.framework.core.common.tools.DateExtensionsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.threeten.bp.LocalDate;
import org.threeten.bp.ZonedDateTime;

/* JADX INFO: compiled from: PartLineItemViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001ZB\u001b\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B%\b\u0016\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\nB-\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\rB1\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u000fJ\b\u0010E\u001a\u00020\u0017H\u0016J\b\u0010F\u001a\u00020\u0017H\u0016J\b\u0010G\u001a\u00020\u0017H\u0016J\b\u0010H\u001a\u00020\u0017H\u0016J\b\u0010I\u001a\u00020\u0017H\u0016J\b\u0010J\u001a\u00020\u0017H\u0016J\b\u0010K\u001a\u00020\u0017H\u0016J\b\u0010L\u001a\u00020\u0017H\u0016J\b\u0010M\u001a\u000204H\u0016J!\u0010N\u001a\u00020O2\u0006\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0002\u0010PJ\f\u0010Q\u001a\u00020@*\u00020.H\u0002J\u0010\u0010R\u001a\u00020O2\u0006\u0010\b\u001a\u00020\tH\u0002J\b\u0010S\u001a\u00020TH\u0016J\b\u0010U\u001a\u00020\u0004H\u0017J\u0014\u0010V\u001a\u00020@2\b\u0010W\u001a\u0004\u0018\u00010XH\u0096\u0082\u0004J\n\u0010Y\u001a\u00020\u0004H\u0096\u0080\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u0004X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u0015\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0017X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001bR\u001a\u0010\u001f\u001a\u00020\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010$\u001a\u00020\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010!\"\u0004\b&\u0010#R\u001a\u0010'\u001a\u00020\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010!\"\u0004\b)\u0010#R\u001c\u0010*\u001a\u0004\u0018\u00010\u0017X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0019\"\u0004\b,\u0010\u001bR\u001c\u0010-\u001a\u0004\u0018\u00010.X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001a\u00103\u001a\u000204X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u001a\u00109\u001a\u00020:X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u001a\u0010?\u001a\u00020@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010B\"\u0004\bC\u0010D¨\u0006["}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/parts/PartLineItemViewModel;", "Lcom/cccis/cccone/views/workFile/areas/parts/PartItemLifecycleModel;", "Lcom/cccis/cccone/views/workFile/areas/parts/IPartLineItemViewModel;", "redColor", "", "blackColor", "<init>", "(II)V", "estimateLine", "Lcom/cccis/cccone/domainobjects/EstimateLineItem;", "(Lcom/cccis/cccone/domainobjects/EstimateLineItem;II)V", "part", "Lcom/cccis/cccone/domainobjects/PartLineItem;", "(Lcom/cccis/cccone/domainobjects/PartLineItem;Lcom/cccis/cccone/domainobjects/EstimateLineItem;II)V", "roQuantityValue", "(Lcom/cccis/cccone/domainobjects/PartLineItem;Ljava/lang/Integer;II)V", "lineNumber", "getLineNumber$androidApp", "()Ljava/lang/Integer;", "setLineNumber$androidApp", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "partNumber", "", "getPartNumber$androidApp", "()Ljava/lang/String;", "setPartNumber$androidApp", "(Ljava/lang/String;)V", "partDescription", "getPartDescription$androidApp", "setPartDescription$androidApp", "roQuantity", "getRoQuantity$androidApp", "()I", "setRoQuantity$androidApp", "(I)V", "orderedQuantity", "getOrderedQuantity$androidApp", "setOrderedQuantity$androidApp", "receivedQuantity", "getReceivedQuantity$androidApp", "setReceivedQuantity$androidApp", "dueDate", "getDueDate$androidApp", "setDueDate$androidApp", "expectedDeliveryDate", "Lorg/threeten/bp/LocalDate;", "getExpectedDeliveryDate$androidApp", "()Lorg/threeten/bp/LocalDate;", "setExpectedDeliveryDate$androidApp", "(Lorg/threeten/bp/LocalDate;)V", NotificationCompat.CATEGORY_STATUS, "Lcom/cccis/cccone/views/workFile/areas/parts/PartStatus;", "getStatus$androidApp", "()Lcom/cccis/cccone/views/workFile/areas/parts/PartStatus;", "setStatus$androidApp", "(Lcom/cccis/cccone/views/workFile/areas/parts/PartStatus;)V", "backOrderedStatus", "Lcom/cccis/cccone/domainobjects/BackorderStatus;", "getBackOrderedStatus$androidApp", "()Lcom/cccis/cccone/domainobjects/BackorderStatus;", "setBackOrderedStatus$androidApp", "(Lcom/cccis/cccone/domainobjects/BackorderStatus;)V", "pastDue", "", "getPastDue", "()Z", "setPastDue", "(Z)V", "partNumberText", "lineNumberText", "partDescriptionText", "dueDateText", "roQuantityText", "orderedQuantityText", "receivedQuantityText", "statusText", "partStatus", "initializeWithPartLineItem", "", "(Lcom/cccis/cccone/domainobjects/PartLineItem;Ljava/lang/Integer;)V", "isYesterdayOrEarlier", "initializeWithEstimateLine", "statusIndicatorResource", "Lcom/cccis/framework/core/android/objectModel/Resource$Platform$Id;", "dueDateTextColor", "equals", "other", "", "hashCode", "Factory", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PartLineItemViewModel extends PartItemLifecycleModel implements IPartLineItemViewModel {
    public static final int $stable = 8;
    private BackorderStatus backOrderedStatus;
    private final int blackColor;
    private String dueDate;
    private LocalDate expectedDeliveryDate;
    private Integer lineNumber;
    private int orderedQuantity;
    private String partDescription;
    private String partNumber;
    private boolean pastDue;
    private int receivedQuantity;
    private final int redColor;
    private int roQuantity;
    private PartStatus status;

    /* JADX INFO: compiled from: PartLineItemViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PartStatus.values().length];
            try {
                iArr[PartStatus.Received.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PartStatus.Ordered.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PartStatus.NotOrdered.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public PartLineItemViewModel(int i, int i2) {
        this.redColor = i;
        this.blackColor = i2;
        this.status = PartStatus.NotOrdered;
        this.backOrderedStatus = BackorderStatus.NotBackordered;
    }

    @Override // com.cccis.cccone.views.workFile.areas.parts.IPartLineItemViewModel
    public /* bridge */ Options imageOptions() {
        return super.imageOptions();
    }

    /* JADX INFO: renamed from: getLineNumber$androidApp, reason: from getter */
    public final Integer getLineNumber() {
        return this.lineNumber;
    }

    public final void setLineNumber$androidApp(Integer num) {
        this.lineNumber = num;
    }

    /* JADX INFO: renamed from: getPartNumber$androidApp, reason: from getter */
    public final String getPartNumber() {
        return this.partNumber;
    }

    public final void setPartNumber$androidApp(String str) {
        this.partNumber = str;
    }

    /* JADX INFO: renamed from: getPartDescription$androidApp, reason: from getter */
    public final String getPartDescription() {
        return this.partDescription;
    }

    public final void setPartDescription$androidApp(String str) {
        this.partDescription = str;
    }

    /* JADX INFO: renamed from: getRoQuantity$androidApp, reason: from getter */
    public final int getRoQuantity() {
        return this.roQuantity;
    }

    public final void setRoQuantity$androidApp(int i) {
        this.roQuantity = i;
    }

    /* JADX INFO: renamed from: getOrderedQuantity$androidApp, reason: from getter */
    public final int getOrderedQuantity() {
        return this.orderedQuantity;
    }

    public final void setOrderedQuantity$androidApp(int i) {
        this.orderedQuantity = i;
    }

    /* JADX INFO: renamed from: getReceivedQuantity$androidApp, reason: from getter */
    public final int getReceivedQuantity() {
        return this.receivedQuantity;
    }

    public final void setReceivedQuantity$androidApp(int i) {
        this.receivedQuantity = i;
    }

    /* JADX INFO: renamed from: getDueDate$androidApp, reason: from getter */
    public final String getDueDate() {
        return this.dueDate;
    }

    public final void setDueDate$androidApp(String str) {
        this.dueDate = str;
    }

    /* JADX INFO: renamed from: getExpectedDeliveryDate$androidApp, reason: from getter */
    public final LocalDate getExpectedDeliveryDate() {
        return this.expectedDeliveryDate;
    }

    public final void setExpectedDeliveryDate$androidApp(LocalDate localDate) {
        this.expectedDeliveryDate = localDate;
    }

    /* JADX INFO: renamed from: getStatus$androidApp, reason: from getter */
    public final PartStatus getStatus() {
        return this.status;
    }

    public final void setStatus$androidApp(PartStatus partStatus) {
        Intrinsics.checkNotNullParameter(partStatus, "<set-?>");
        this.status = partStatus;
    }

    /* JADX INFO: renamed from: getBackOrderedStatus$androidApp, reason: from getter */
    public final BackorderStatus getBackOrderedStatus() {
        return this.backOrderedStatus;
    }

    public final void setBackOrderedStatus$androidApp(BackorderStatus backorderStatus) {
        Intrinsics.checkNotNullParameter(backorderStatus, "<set-?>");
        this.backOrderedStatus = backorderStatus;
    }

    public final boolean getPastDue() {
        return this.pastDue;
    }

    public final void setPastDue(boolean z) {
        this.pastDue = z;
    }

    @Override // com.cccis.cccone.views.workFile.areas.parts.IPartLineItemViewModel
    public String partNumberText() {
        String str = this.partNumber;
        return str == null ? "" : str;
    }

    @Override // com.cccis.cccone.views.workFile.areas.parts.IPartLineItemViewModel
    public String lineNumberText() {
        String strValueOf;
        Integer num = this.lineNumber;
        return (num == null || (strValueOf = String.valueOf(num.intValue())) == null) ? "-" : strValueOf;
    }

    @Override // com.cccis.cccone.views.workFile.areas.parts.IPartLineItemViewModel
    public String partDescriptionText() {
        String str = this.partDescription;
        return str == null ? "" : str;
    }

    @Override // com.cccis.cccone.views.workFile.areas.parts.IPartLineItemViewModel
    public String dueDateText() {
        String str = this.dueDate;
        return str == null ? "-" : str;
    }

    @Override // com.cccis.cccone.views.workFile.areas.parts.IPartLineItemViewModel
    public String roQuantityText() {
        int i = this.roQuantity;
        return i > 0 ? String.valueOf(i) : "-";
    }

    @Override // com.cccis.cccone.views.workFile.areas.parts.IPartLineItemViewModel
    public String orderedQuantityText() {
        int i = this.orderedQuantity;
        return i > 0 ? String.valueOf(i) : "-";
    }

    @Override // com.cccis.cccone.views.workFile.areas.parts.IPartLineItemViewModel
    public String receivedQuantityText() {
        int i = this.receivedQuantity;
        return i > 0 ? String.valueOf(i) : "-";
    }

    @Override // com.cccis.cccone.views.workFile.areas.parts.IPartLineItemViewModel
    public String statusText() {
        return this.status.getDescription();
    }

    @Override // com.cccis.cccone.views.workFile.areas.parts.IPartLineItemViewModel
    public PartStatus partStatus() {
        return this.status;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PartLineItemViewModel(EstimateLineItem estimateLine, int i, int i2) {
        this(i, i2);
        Intrinsics.checkNotNullParameter(estimateLine, "estimateLine");
        initializeWithEstimateLine(estimateLine);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PartLineItemViewModel(PartLineItem part, EstimateLineItem estimateLine, int i, int i2) throws PartLineItemStatusInitializationException {
        this(i, i2);
        Intrinsics.checkNotNullParameter(part, "part");
        Intrinsics.checkNotNullParameter(estimateLine, "estimateLine");
        Long quantity = estimateLine.getQuantity();
        initializeWithPartLineItem(part, Integer.valueOf(quantity != null ? (int) quantity.longValue() : 0));
        initializeWithEstimateLine(estimateLine);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PartLineItemViewModel(PartLineItem part, Integer num, int i, int i2) throws PartLineItemStatusInitializationException {
        this(i, i2);
        Intrinsics.checkNotNullParameter(part, "part");
        initializeWithPartLineItem(part, num);
    }

    public /* synthetic */ PartLineItemViewModel(PartLineItem partLineItem, Integer num, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(partLineItem, (i3 & 2) != 0 ? null : num, i, i2);
    }

    static /* synthetic */ void initializeWithPartLineItem$default(PartLineItemViewModel partLineItemViewModel, PartLineItem partLineItem, Integer num, int i, Object obj) throws PartLineItemStatusInitializationException {
        if ((i & 2) != 0) {
            num = null;
        }
        partLineItemViewModel.initializeWithPartLineItem(partLineItem, num);
    }

    private final void initializeWithPartLineItem(PartLineItem part, Integer roQuantityValue) throws PartLineItemStatusInitializationException {
        int iIntValue;
        int iIntValue2;
        this.partDescription = part.getPartDescription();
        this.partNumber = part.getPartNumber();
        Integer recieveQuantity = part.getRecieveQuantity();
        if (recieveQuantity != null && (iIntValue2 = recieveQuantity.intValue()) > 0) {
            this.receivedQuantity = iIntValue2;
        }
        Integer orderQuantity = part.getOrderQuantity();
        if (orderQuantity != null && (iIntValue = orderQuantity.intValue()) > 0) {
            this.orderedQuantity = iIntValue;
        }
        int i = this.receivedQuantity;
        if (roQuantityValue != null) {
            if (i > 0 && i >= roQuantityValue.intValue()) {
                this.status = PartStatus.Received;
            } else {
                int i2 = this.orderedQuantity;
                if (i2 > 0 && i2 >= roQuantityValue.intValue()) {
                    this.status = PartStatus.Ordered;
                }
            }
        } else if (i != 0 || this.orderedQuantity != 0) {
            this.status = this.orderedQuantity > i ? PartStatus.Ordered : PartStatus.Received;
        } else {
            throw new PartLineItemStatusInitializationException("roQuantity produced an unkown status state. rcvQ=" + part.getRecieveQuantity() + ", ordQ=" + part.getOrderQuantity() + ", paramQ=" + roQuantityValue);
        }
        ZonedDateTime expectedDeliveryDate = part.getExpectedDeliveryDate();
        if (expectedDeliveryDate != null) {
            this.expectedDeliveryDate = expectedDeliveryDate.toLocalDate();
        }
        int i3 = WhenMappings.$EnumSwitchMapping$0[this.status.ordinal()];
        if (i3 == 1) {
            this.dueDate = PartStatus.Received.getDescription();
        } else if (i3 == 2) {
            initializeWithPartLineItem$configureNotReceivedState(part, this, true);
        } else {
            if (i3 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            initializeWithPartLineItem$configureNotReceivedState(part, this, this.orderedQuantity > this.receivedQuantity);
        }
    }

    private static final void initializeWithPartLineItem$configureNotReceivedState(PartLineItem partLineItem, PartLineItemViewModel partLineItemViewModel, boolean z) {
        LocalDate localDate;
        Integer backorderStatus = partLineItem.getBackorderStatus();
        if (backorderStatus != null) {
            backorderStatus.intValue();
            partLineItemViewModel.backOrderedStatus = PartsKt.toBackorderStatus(partLineItem);
        }
        if (partLineItemViewModel.backOrderedStatus == BackorderStatus.Backordered) {
            partLineItemViewModel.dueDate = partLineItemViewModel.backOrderedStatus.getDescription();
        } else {
            if (!z || (localDate = partLineItemViewModel.expectedDeliveryDate) == null) {
                return;
            }
            Intrinsics.checkNotNull(localDate);
            partLineItemViewModel.dueDate = DateExtensionsKt.friendlyDateString$default(localDate, null, 1, null);
            partLineItemViewModel.pastDue = partLineItemViewModel.orderedQuantity > 0 && partLineItemViewModel.isYesterdayOrEarlier(localDate);
        }
    }

    private final boolean isYesterdayOrEarlier(LocalDate localDate) {
        return localDate.isBefore(LocalDate.now());
    }

    private final void initializeWithEstimateLine(EstimateLineItem estimateLine) {
        Long lineNumber = estimateLine.getLineNumber();
        if (lineNumber != null) {
            this.lineNumber = Integer.valueOf((int) lineNumber.longValue());
        }
        Long quantity = estimateLine.getQuantity();
        if (quantity != null) {
            this.roQuantity = (int) quantity.longValue();
        }
        String altPartNumber = estimateLine.getAltPartNumber();
        if (altPartNumber != null && altPartNumber.length() > 0) {
            this.partNumber = estimateLine.getAltPartNumber();
        } else {
            String partNumber = estimateLine.getPartNumber();
            if (partNumber != null && partNumber.length() > 0) {
                this.partNumber = estimateLine.getPartNumber();
            }
        }
        String str = this.partDescription;
        if (str == null || str.length() == 0) {
            String description = estimateLine.getDescription();
            if (description == null) {
                description = "";
            }
            this.partDescription = description;
        }
    }

    @Override // com.cccis.cccone.views.workFile.areas.parts.IPartLineItemViewModel
    public Resource.Platform.Id statusIndicatorResource() {
        int i = WhenMappings.$EnumSwitchMapping$0[this.status.ordinal()];
        if (i == 1) {
            return PartLineItemViewModelKt.greenStatusIndicator;
        }
        if (i == 2) {
            return (this.pastDue || this.backOrderedStatus == BackorderStatus.Backordered) ? PartLineItemViewModelKt.redStatusIndicator : PartLineItemViewModelKt.blueStatusIndicator;
        }
        if (i == 3) {
            return (this.pastDue || this.backOrderedStatus == BackorderStatus.Backordered) ? PartLineItemViewModelKt.redStatusIndicator : PartLineItemViewModelKt.grayStatusIndicator;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.cccis.cccone.views.workFile.areas.parts.IPartLineItemViewModel
    public int dueDateTextColor() {
        int i = WhenMappings.$EnumSwitchMapping$0[this.status.ordinal()];
        if (i == 1) {
            return this.blackColor;
        }
        if (i == 2 || i == 3) {
            return (this.pastDue || this.backOrderedStatus == BackorderStatus.Backordered) ? this.redColor : this.blackColor;
        }
        throw new NoWhenBranchMatchedException();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(getClass(), other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.cccis.cccone.views.workFile.areas.parts.PartLineItemViewModel");
        PartLineItemViewModel partLineItemViewModel = (PartLineItemViewModel) other;
        return Intrinsics.areEqual(this.lineNumber, partLineItemViewModel.lineNumber) && Intrinsics.areEqual(this.partNumber, partLineItemViewModel.partNumber) && Intrinsics.areEqual(this.partDescription, partLineItemViewModel.partDescription) && this.roQuantity == partLineItemViewModel.roQuantity && this.orderedQuantity == partLineItemViewModel.orderedQuantity && this.receivedQuantity == partLineItemViewModel.receivedQuantity && Intrinsics.areEqual(this.dueDate, partLineItemViewModel.dueDate) && Intrinsics.areEqual(this.expectedDeliveryDate, partLineItemViewModel.expectedDeliveryDate) && this.status == partLineItemViewModel.status && this.backOrderedStatus == partLineItemViewModel.backOrderedStatus;
    }

    public int hashCode() {
        Integer num = this.lineNumber;
        int iIntValue = (num != null ? num.intValue() : 0) * 31;
        String str = this.partNumber;
        int iHashCode = (iIntValue + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.partDescription;
        int iHashCode2 = (((((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.roQuantity) * 31) + this.orderedQuantity) * 31) + this.receivedQuantity) * 31;
        String str3 = this.dueDate;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        LocalDate localDate = this.expectedDeliveryDate;
        return ((((iHashCode3 + (localDate != null ? localDate.hashCode() : 0)) * 31) + this.status.hashCode()) * 31) + this.backOrderedStatus.hashCode();
    }

    /* JADX INFO: compiled from: PartLineItemViewModel.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eR\u0010\u0010\u0006\u001a\u00020\u00078\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u00020\u00078\u0002X\u0083\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/parts/PartLineItemViewModel$Factory;", "", "resolver", "Lcom/cccis/framework/core/android/tools/ResourceResolver;", "<init>", "(Lcom/cccis/framework/core/android/tools/ResourceResolver;)V", "redColor", "", "blackColor", "create", "Lcom/cccis/cccone/views/workFile/areas/parts/PartLineItemViewModel;", "part", "Lcom/cccis/cccone/domainobjects/PartLineItem;", "estimateLine", "Lcom/cccis/cccone/domainobjects/EstimateLineItem;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Factory {
        public static final int $stable = 0;
        private final int blackColor;
        private final int redColor;

        public Factory(ResourceResolver resolver) {
            Intrinsics.checkNotNullParameter(resolver, "resolver");
            this.redColor = resolver.getColor(PartsItemsModelsKt.getRedColorRes());
            this.blackColor = resolver.getColor(PartsItemsModelsKt.getBlackColorRes());
        }

        public final PartLineItemViewModel create(PartLineItem part, EstimateLineItem estimateLine) {
            Intrinsics.checkNotNullParameter(part, "part");
            Intrinsics.checkNotNullParameter(estimateLine, "estimateLine");
            return new PartLineItemViewModel(part, estimateLine, this.redColor, this.blackColor);
        }

        public final PartLineItemViewModel create(PartLineItem part) {
            Intrinsics.checkNotNullParameter(part, "part");
            return new PartLineItemViewModel(part, (Integer) null, this.redColor, this.blackColor);
        }

        public final PartLineItemViewModel create(EstimateLineItem estimateLine) {
            Intrinsics.checkNotNullParameter(estimateLine, "estimateLine");
            return new PartLineItemViewModel(estimateLine, this.redColor, this.blackColor);
        }
    }
}
