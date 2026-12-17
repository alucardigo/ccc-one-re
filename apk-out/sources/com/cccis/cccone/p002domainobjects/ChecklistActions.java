package com.cccis.cccone.p002domainobjects;

import kotlin.Metadata;

/* JADX INFO: compiled from: SopItemExtensions.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/cccis/cccone/domainobjects/ChecklistActions;", "", "<init>", "()V", "Pass", "", "Fail", "Yes", "No", "Complete", "Incomplete", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ChecklistActions {
    public static final String Complete = "DONE";
    public static final String Fail = "FAIL";
    public static final ChecklistActions INSTANCE = new ChecklistActions();
    public static final String Incomplete = "INCOMPLETE";
    public static final String No = "NO";
    public static final String Pass = "PASS";
    public static final String Yes = "YES";

    private ChecklistActions() {
    }
}
