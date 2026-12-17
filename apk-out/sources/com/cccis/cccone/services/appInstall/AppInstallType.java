package com.cccis.cccone.services.appInstall;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: ApplicationInstallService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\tj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/services/appInstall/AppInstallType;", "", "<init>", "(Ljava/lang/String;I)V", "New", "Upgrade", "Existing", "isNewOrUpgrade", "", "()Z", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum AppInstallType {
    New,
    Upgrade,
    Existing;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<AppInstallType> getEntries() {
        return $ENTRIES;
    }

    public final boolean isNewOrUpgrade() {
        return this == New || this == Upgrade;
    }
}
