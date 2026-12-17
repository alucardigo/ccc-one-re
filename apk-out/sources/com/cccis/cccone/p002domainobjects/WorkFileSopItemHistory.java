package com.cccis.cccone.p002domainobjects;

import android.text.TextUtils;
import com.cccis.cccone.constants.Strings;
import java.util.Date;

/* JADX INFO: loaded from: classes6.dex */
public class WorkFileSopItemHistory {
    public static final String DATE_FORMAT_PREPEND = "MM/dd/yyyy ";
    public String attachmentExtension;
    public String attachmentGuid;
    public String createdByDisplayName;
    public long createdByUserID;
    public Date createdDateTime;
    public boolean hasSignature;
    public boolean isPhoto;
    public String notes;
    public long repairOrderSopItemHistoryID;
    public long repairOrderSopItemID;
    public WorkFileSopItemStatusType sopItemStatus;

    public String getCreatedByFullName() {
        String str = this.createdByDisplayName;
        if (str == null || TextUtils.isEmpty(str)) {
            return Strings.UNKNOWN_STRING;
        }
        return this.createdByDisplayName.trim();
    }
}
