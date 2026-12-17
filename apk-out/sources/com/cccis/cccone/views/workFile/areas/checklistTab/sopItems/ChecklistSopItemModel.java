package com.cccis.cccone.views.workFile.areas.checklistTab.sopItems;

import androidx.core.app.NotificationCompat;
import com.cccis.cccone.R;
import com.cccis.cccone.p002domainobjects.ChecklistActions;
import com.cccis.cccone.p002domainobjects.SopItemType;
import com.cccis.cccone.p002domainobjects.WorkFileSopItem;
import com.cccis.cccone.p002domainobjects.WorkFileSopItemHistory;
import com.cccis.cccone.p002domainobjects.WorkFileSopItemStatusType;
import com.cccis.cccone.services.authorization.AuthorizationService;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemData;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.swipe.CellActionInfo;
import com.cccis.cccone.views.workFile.models.ImmutableVehicle;
import com.cccis.framework.core.android.tools.ITimeFormatProvider;
import com.cccis.framework.core.android.tools.StringExtensionsKt;
import com.cccis.framework.core.common.tools.DateTimeUtil;
import com.cccis.framework.core.common.ui.ViewModel;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ChecklistSopItemModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b \n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B=\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010R\u001a\u00020\fH\u0016J\u000e\u0010]\u001a\u00020^2\u0006\u0010_\u001a\u00020\u0002J\u0006\u0010d\u001a\u00020%J\u000e\u0010e\u001a\u00020^2\u0006\u0010f\u001a\u00020gJ\u0006\u0010j\u001a\u00020^J\b\u0010k\u001a\u00020^H\u0002J\u0006\u0010l\u001a\u00020^R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0002X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0013\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0010R\u001a\u0010\u0015\u001a\u00020\u0016X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u0016X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001aR\u001a\u0010\u001e\u001a\u00020\u001fX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010$\u001a\u00020%X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001c\u0010*\u001a\u0004\u0018\u00010+X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001c\u00100\u001a\u0004\u0018\u00010\u001fX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010!\"\u0004\b2\u0010#R\u001c\u00103\u001a\u0004\u0018\u00010\u001fX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010!\"\u0004\b5\u0010#R\u001c\u00106\u001a\u0004\u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010!\"\u0004\b8\u0010#R\u001c\u00109\u001a\u0004\u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010!\"\u0004\b;\u0010#R\u0016\u0010<\u001a\u0004\u0018\u00010=8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?R\u0010\u0010@\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010A\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010B\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u001a\u0010F\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010C\"\u0004\bG\u0010ER\u001a\u0010H\u001a\u00020\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010!\"\u0004\bJ\u0010#R\u001a\u0010K\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010C\"\u0004\bL\u0010ER\u001a\u0010M\u001a\u00020\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010!\"\u0004\bO\u0010#R\u0011\u0010P\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\bP\u0010CR\u0011\u0010Q\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\bQ\u0010CR\u0014\u0010S\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bS\u0010CR\u0011\u0010T\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\bT\u0010CR\u0011\u0010U\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\bU\u0010CR\u0011\u0010V\u001a\u00020=8F¢\u0006\u0006\u001a\u0004\bW\u0010XR\u0011\u0010Y\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\bY\u0010CR\u0011\u0010Z\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\bZ\u0010CR\u0011\u0010[\u001a\u00020\u001f8F¢\u0006\u0006\u001a\u0004\b\\\u0010!R\u0011\u0010`\u001a\u00020\u001f8F¢\u0006\u0006\u001a\u0004\ba\u0010!R\u0011\u0010b\u001a\u00020=8G¢\u0006\u0006\u001a\u0004\bc\u0010XR\u0013\u0010h\u001a\u0004\u0018\u00010\u001f8F¢\u0006\u0006\u001a\u0004\bi\u0010!¨\u0006m"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItems/ChecklistSopItemModel;", "Lcom/cccis/framework/core/common/ui/ViewModel;", "Lcom/cccis/cccone/domainobjects/WorkFileSopItem;", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/ISopItemData;", "item", "vehicle", "Lcom/cccis/cccone/views/workFile/models/ImmutableVehicle;", "authorizationService", "Lcom/cccis/cccone/services/authorization/AuthorizationService;", "timeFormatProvider", "Lcom/cccis/framework/core/android/tools/ITimeFormatProvider;", "alternateLanguageEnabled", "", "<init>", "(Lcom/cccis/cccone/domainobjects/WorkFileSopItem;Lcom/cccis/cccone/views/workFile/models/ImmutableVehicle;Lcom/cccis/cccone/services/authorization/AuthorizationService;Lcom/cccis/framework/core/android/tools/ITimeFormatProvider;Z)V", "getItem", "()Lcom/cccis/cccone/domainobjects/WorkFileSopItem;", "setItem", "(Lcom/cccis/cccone/domainobjects/WorkFileSopItem;)V", "sopItem", "getSopItem", "workfileID", "", "getWorkfileID", "()J", "setWorkfileID", "(J)V", "repairOrderSopItemID", "getRepairOrderSopItemID", "setRepairOrderSopItemID", "defaultName", "", "getDefaultName", "()Ljava/lang/String;", "setDefaultName", "(Ljava/lang/String;)V", NotificationCompat.CATEGORY_STATUS, "Lcom/cccis/cccone/domainobjects/WorkFileSopItemStatusType;", "getStatus", "()Lcom/cccis/cccone/domainobjects/WorkFileSopItemStatusType;", "setStatus", "(Lcom/cccis/cccone/domainobjects/WorkFileSopItemStatusType;)V", "sopItemType", "Lcom/cccis/cccone/domainobjects/SopItemType;", "getSopItemType", "()Lcom/cccis/cccone/domainobjects/SopItemType;", "setSopItemType", "(Lcom/cccis/cccone/domainobjects/SopItemType;)V", "attachmentGuid", "getAttachmentGuid", "setAttachmentGuid", "note", "getNote", "setNote", "name", "getName", "setName", "itemDescription", "getItemDescription", "setItemDescription", "requiredRoleId", "", "getRequiredRoleId", "()Ljava/lang/Integer;", "alternateName", "alternateDescription", "isSavingActionLeft", "()Z", "setSavingActionLeft", "(Z)V", "isSavingActionRight", "setSavingActionRight", "unauthorizedItemReason", "getUnauthorizedItemReason", "setUnauthorizedItemReason", "isModifiedByInfoVisible", "setModifiedByInfoVisible", "modifiedByDisplayText", "getModifiedByDisplayText", "setModifiedByDisplayText", "isLocked", "isEditable", "isComplete", "isSaving", "isBooleanType", "isComplexEditType", "sequence", "getSequence", "()I", "isMandatory", "isUserAuthorized", "nameLabel", "getNameLabel", "updateWithDomainObject", "", "workfileSopItemUpdated", "oppositeButtonText", "getOppositeButtonText", "oppositeButtonColor", "getOppositeButtonColor", "statusForSwipeActionOrCurrent", "updateStatusForCellAction", "cellAction", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItems/swipe/CellActionInfo;", "lockedItemReason", "getLockedItemReason", "enableAlternateLanguage", "setAlternateNameAndDescription", "setIsSavingComplete", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class ChecklistSopItemModel extends ViewModel<WorkFileSopItem> implements ISopItemData {
    public static final int $stable = 8;
    private String alternateDescription;
    private boolean alternateLanguageEnabled;
    private String alternateName;
    private String attachmentGuid;
    private final AuthorizationService authorizationService;
    private String defaultName;
    private boolean isModifiedByInfoVisible;
    private boolean isSavingActionLeft;
    private boolean isSavingActionRight;
    private WorkFileSopItem item;
    private String itemDescription;
    private String modifiedByDisplayText;
    private String name;
    private String note;
    private long repairOrderSopItemID;
    private SopItemType sopItemType;
    private WorkFileSopItemStatusType status;
    private final ITimeFormatProvider timeFormatProvider;
    private String unauthorizedItemReason;
    private final ImmutableVehicle vehicle;
    private long workfileID;

    /* JADX INFO: compiled from: ChecklistSopItemModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SopItemType.values().length];
            try {
                iArr[SopItemType.ConvertRO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SopItemType.Signature.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SopItemType.FormLetter.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SopItemType.UPD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public ChecklistSopItemModel(WorkFileSopItem workFileSopItem, ImmutableVehicle immutableVehicle, AuthorizationService authorizationService, ITimeFormatProvider iTimeFormatProvider, boolean z) {
        WorkFileSopItemStatusType workFileSopItemStatusType;
        String str;
        super(workFileSopItem);
        this.item = workFileSopItem;
        this.vehicle = immutableVehicle;
        this.authorizationService = authorizationService;
        this.timeFormatProvider = iTimeFormatProvider;
        this.alternateLanguageEnabled = z;
        this.workfileID = workFileSopItem != null ? workFileSopItem.workfileID : 0L;
        WorkFileSopItem workFileSopItem2 = this.item;
        this.repairOrderSopItemID = workFileSopItem2 != null ? workFileSopItem2.repairOrderSopItemID : 0L;
        WorkFileSopItem workFileSopItem3 = this.item;
        this.defaultName = (workFileSopItem3 == null || (str = workFileSopItem3.sopItemName) == null) ? "" : str;
        WorkFileSopItem workFileSopItem4 = this.item;
        this.status = (workFileSopItem4 == null || (workFileSopItemStatusType = workFileSopItem4.sopItemStatus) == null) ? WorkFileSopItemStatusType.Unknown : workFileSopItemStatusType;
        WorkFileSopItem workFileSopItem5 = this.item;
        this.sopItemType = workFileSopItem5 != null ? workFileSopItem5.sopItemType : null;
        this.unauthorizedItemReason = "Insufficient permission to complete.";
        this.modifiedByDisplayText = "";
        WorkFileSopItem workFileSopItem6 = this.item;
        if (workFileSopItem6 != null) {
            updateWithDomainObject(workFileSopItem6);
        }
    }

    public /* synthetic */ ChecklistSopItemModel(WorkFileSopItem workFileSopItem, ImmutableVehicle immutableVehicle, AuthorizationService authorizationService, ITimeFormatProvider iTimeFormatProvider, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(workFileSopItem, (i & 2) != 0 ? null : immutableVehicle, (i & 4) != 0 ? null : authorizationService, (i & 8) != 0 ? null : iTimeFormatProvider, z);
    }

    public final WorkFileSopItem getItem() {
        return this.item;
    }

    public final void setItem(WorkFileSopItem workFileSopItem) {
        this.item = workFileSopItem;
    }

    public final WorkFileSopItem getSopItem() {
        WorkFileSopItem workFileSopItem = this.item;
        if (workFileSopItem != null) {
            return workFileSopItem;
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemData
    public long getWorkfileID() {
        return this.workfileID;
    }

    public void setWorkfileID(long j) {
        this.workfileID = j;
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemData
    public long getRepairOrderSopItemID() {
        return this.repairOrderSopItemID;
    }

    public void setRepairOrderSopItemID(long j) {
        this.repairOrderSopItemID = j;
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemData
    public String getDefaultName() {
        return this.defaultName;
    }

    public void setDefaultName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.defaultName = str;
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemData
    public WorkFileSopItemStatusType getStatus() {
        return this.status;
    }

    public void setStatus(WorkFileSopItemStatusType workFileSopItemStatusType) {
        Intrinsics.checkNotNullParameter(workFileSopItemStatusType, "<set-?>");
        this.status = workFileSopItemStatusType;
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemData
    public SopItemType getSopItemType() {
        return this.sopItemType;
    }

    public void setSopItemType(SopItemType sopItemType) {
        this.sopItemType = sopItemType;
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemData
    public String getAttachmentGuid() {
        return this.attachmentGuid;
    }

    public void setAttachmentGuid(String str) {
        this.attachmentGuid = str;
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemData
    public String getNote() {
        return this.note;
    }

    public void setNote(String str) {
        this.note = str;
    }

    public final String getName() {
        return this.name;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final String getItemDescription() {
        return this.itemDescription;
    }

    public final void setItemDescription(String str) {
        this.itemDescription = str;
    }

    private final Integer getRequiredRoleId() {
        return getSopItem().requiredRoleID;
    }

    /* JADX INFO: renamed from: isSavingActionLeft, reason: from getter */
    public final boolean getIsSavingActionLeft() {
        return this.isSavingActionLeft;
    }

    public final void setSavingActionLeft(boolean z) {
        this.isSavingActionLeft = z;
    }

    /* JADX INFO: renamed from: isSavingActionRight, reason: from getter */
    public final boolean getIsSavingActionRight() {
        return this.isSavingActionRight;
    }

    public final void setSavingActionRight(boolean z) {
        this.isSavingActionRight = z;
    }

    public final String getUnauthorizedItemReason() {
        return this.unauthorizedItemReason;
    }

    public final void setUnauthorizedItemReason(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.unauthorizedItemReason = str;
    }

    /* JADX INFO: renamed from: isModifiedByInfoVisible, reason: from getter */
    public final boolean getIsModifiedByInfoVisible() {
        return this.isModifiedByInfoVisible;
    }

    public final void setModifiedByInfoVisible(boolean z) {
        this.isModifiedByInfoVisible = z;
    }

    public final String getModifiedByDisplayText() {
        return this.modifiedByDisplayText;
    }

    public final void setModifiedByDisplayText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.modifiedByDisplayText = str;
    }

    public final boolean isLocked() {
        String lockedItemReason = getLockedItemReason();
        return lockedItemReason != null && (StringsKt.isBlank(lockedItemReason) ^ true);
    }

    public final boolean isEditable() {
        if (!isUserAuthorized() || isLocked()) {
            return isUserAuthorized() && isLocked() && isComplete();
        }
        return true;
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemData
    public boolean isComplete() {
        return getStatus() == WorkFileSopItemStatusType.Positive || getStatus() == WorkFileSopItemStatusType.Negative;
    }

    private final boolean isSaving() {
        return this.isSavingActionRight || this.isSavingActionLeft;
    }

    public final boolean isBooleanType() {
        SopItemType sopItemType = getSopItemType();
        return sopItemType != null && sopItemType.isBooleanType();
    }

    public final boolean isComplexEditType() {
        SopItemType sopItemType = getSopItemType();
        return sopItemType != null && sopItemType.isComplexEditType();
    }

    public final int getSequence() {
        return getSopItem().sequence;
    }

    public final boolean isMandatory() {
        return getSopItem().isMandatory;
    }

    public final boolean isUserAuthorized() {
        AuthorizationService authorizationService;
        if (getRequiredRoleId() == null || (authorizationService = this.authorizationService) == null) {
            return true;
        }
        Integer requiredRoleId = getRequiredRoleId();
        Intrinsics.checkNotNull(requiredRoleId);
        return authorizationService.hasRole(requiredRoleId.intValue());
    }

    public final String getNameLabel() {
        String titleWithStatus = getSopItem().getTitleWithStatus(this.alternateLanguageEnabled);
        Intrinsics.checkNotNullExpressionValue(titleWithStatus, "getTitleWithStatus(...)");
        return titleWithStatus;
    }

    public final void updateWithDomainObject(WorkFileSopItem workfileSopItemUpdated) {
        Object obj;
        Intrinsics.checkNotNullParameter(workfileSopItemUpdated, "workfileSopItemUpdated");
        WorkFileSopItem sopItem = getSopItem();
        if (sopItem != workfileSopItemUpdated) {
            sopItem.update(workfileSopItemUpdated);
        }
        setWorkfileID(sopItem.workfileID);
        setRepairOrderSopItemID(sopItem.repairOrderSopItemID);
        this.name = sopItem.sopItemName;
        String sopItemName = sopItem.sopItemName;
        Intrinsics.checkNotNullExpressionValue(sopItemName, "sopItemName");
        setDefaultName(sopItemName);
        this.alternateName = sopItem.sopItemName2;
        this.itemDescription = sopItem.sopItemDescription;
        this.alternateDescription = sopItem.sopItemDescription2;
        WorkFileSopItemStatusType sopItemStatus = sopItem.sopItemStatus;
        Intrinsics.checkNotNullExpressionValue(sopItemStatus, "sopItemStatus");
        setStatus(sopItemStatus);
        setSopItemType(sopItem.sopItemType);
        this.unauthorizedItemReason = "Insufficient permission to complete.";
        if (this.alternateLanguageEnabled) {
            setAlternateNameAndDescription();
        }
        List<WorkFileSopItemHistory> historyItems = sopItem.historyItems;
        Intrinsics.checkNotNullExpressionValue(historyItems, "historyItems");
        Iterator<T> it = historyItems.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                Date date = ((WorkFileSopItemHistory) next).createdDateTime;
                do {
                    Object next2 = it.next();
                    Date date2 = ((WorkFileSopItemHistory) next2).createdDateTime;
                    if (date.compareTo(date2) < 0) {
                        next = next2;
                        date = date2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        WorkFileSopItemHistory workFileSopItemHistory = (WorkFileSopItemHistory) obj;
        if (workFileSopItemHistory != null) {
            String createdByFullName = workFileSopItemHistory.getCreatedByFullName();
            Intrinsics.checkNotNullExpressionValue(createdByFullName, "getCreatedByFullName(...)");
            Date createdDateTime = workFileSopItemHistory.createdDateTime;
            Intrinsics.checkNotNullExpressionValue(createdDateTime, "createdDateTime");
            this.isModifiedByInfoVisible = isComplete();
            ITimeFormatProvider iTimeFormatProvider = this.timeFormatProvider;
            Intrinsics.checkNotNull(iTimeFormatProvider);
            String strConvertToFriendlyDateTimeString = DateTimeUtil.convertToFriendlyDateTimeString(createdDateTime, "MM/dd/yyyy ", iTimeFormatProvider.getFormatString());
            Intrinsics.checkNotNullExpressionValue(strConvertToFriendlyDateTimeString, "convertToFriendlyDateTimeString(...)");
            this.modifiedByDisplayText = createdByFullName + ", " + strConvertToFriendlyDateTimeString;
        }
        this.item = workfileSopItemUpdated;
    }

    public final String getOppositeButtonText() {
        if (getSopItemType() == SopItemType.PassFail) {
            if (getStatus() == WorkFileSopItemStatusType.Positive) {
                return ChecklistActions.Fail;
            }
            if (getStatus() == WorkFileSopItemStatusType.Negative) {
                return ChecklistActions.Pass;
            }
        } else if (getSopItemType() == SopItemType.YesNo) {
            if (getStatus() == WorkFileSopItemStatusType.Positive) {
                return ChecklistActions.No;
            }
            if (getStatus() == WorkFileSopItemStatusType.Negative) {
                return ChecklistActions.Yes;
            }
        } else if (getSopItemType() == SopItemType.Checkbox && getStatus() == WorkFileSopItemStatusType.Positive) {
            return ChecklistActions.Incomplete;
        }
        SopItemType sopItemType = getSopItemType();
        throw new UnsupportedOperationException("no opposite button text for type=" + (sopItemType != null ? sopItemType.name() : null) + " / name=" + getStatus().name());
    }

    public final int getOppositeButtonColor() {
        if (getSopItemType() == SopItemType.Checkbox && getStatus() == WorkFileSopItemStatusType.Positive) {
            return R.color.primaryBlue;
        }
        if (getStatus() == WorkFileSopItemStatusType.Positive) {
            return R.color.indicator_red;
        }
        if (getStatus() == WorkFileSopItemStatusType.Negative) {
            return R.color.secondaryGreen;
        }
        SopItemType sopItemType = getSopItemType();
        throw new UnsupportedOperationException("no opposite button color for type=" + (sopItemType != null ? sopItemType.name() : null) + " / name=" + getStatus().name());
    }

    public final WorkFileSopItemStatusType statusForSwipeActionOrCurrent() {
        if (isSaving()) {
            if (this.isSavingActionLeft) {
                return WorkFileSopItemStatusType.Positive;
            }
            return getSopItemType() == SopItemType.Checkbox ? WorkFileSopItemStatusType.Unknown : WorkFileSopItemStatusType.Negative;
        }
        return getStatus();
    }

    public final void updateStatusForCellAction(CellActionInfo cellAction) {
        Intrinsics.checkNotNullParameter(cellAction, "cellAction");
        String name = cellAction.name;
        Intrinsics.checkNotNullExpressionValue(name, "name");
        if (StringExtensionsKt.equalsIgnoreCase(name, ChecklistActions.Fail)) {
            setStatus(WorkFileSopItemStatusType.Negative);
        } else if (StringExtensionsKt.equalsIgnoreCase(name, ChecklistActions.Pass) || StringExtensionsKt.equalsIgnoreCase(name, ChecklistActions.Complete) || StringExtensionsKt.equalsIgnoreCase(name, ChecklistActions.Yes)) {
            setStatus(WorkFileSopItemStatusType.Positive);
        }
    }

    public final String getLockedItemReason() {
        SopItemType sopItemType = getSopItemType();
        int i = sopItemType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[sopItemType.ordinal()];
        if (i == -1) {
            return "Checklist item is not supported in this app version.";
        }
        if (i == 1) {
            return "Requires CCC Desktop or Touch to complete.";
        }
        if (i == 2) {
            return "Requires CCC Touch to complete.";
        }
        if (i == 3) {
            return isComplete() ? "Insufficient permission to complete." : "Requires CCC Desktop to complete.";
        }
        if (i != 4) {
            return null;
        }
        ImmutableVehicle immutableVehicle = this.vehicle;
        if (immutableVehicle == null || !immutableVehicle.isVehicleValid()) {
            return "Specify vehicle to complete.";
        }
        return null;
    }

    public final void enableAlternateLanguage() {
        this.alternateLanguageEnabled = true;
        setAlternateNameAndDescription();
    }

    private final void setAlternateNameAndDescription() {
        String str = this.alternateName;
        if (str != null && str.length() > 0) {
            this.name = this.alternateName;
        }
        String str2 = this.alternateDescription;
        if (str2 == null || str2.length() <= 0) {
            return;
        }
        this.itemDescription = this.alternateDescription;
    }

    public final void setIsSavingComplete() {
        this.isSavingActionLeft = false;
        this.isSavingActionRight = false;
    }
}
