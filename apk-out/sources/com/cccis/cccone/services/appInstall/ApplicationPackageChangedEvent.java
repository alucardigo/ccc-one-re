package com.cccis.cccone.services.appInstall;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ApplicationPackageChangedEvent.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/cccis/cccone/services/appInstall/ApplicationPackageChangedEvent;", "", "appInstallType", "Lcom/cccis/cccone/services/appInstall/AppInstallType;", "previousVersion", "", "currentVersion", "<init>", "(Lcom/cccis/cccone/services/appInstall/AppInstallType;Ljava/lang/Integer;I)V", "getAppInstallType", "()Lcom/cccis/cccone/services/appInstall/AppInstallType;", "getPreviousVersion", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCurrentVersion", "()I", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ApplicationPackageChangedEvent {
    public static final int $stable = 0;
    private final AppInstallType appInstallType;
    private final int currentVersion;
    private final Integer previousVersion;

    public ApplicationPackageChangedEvent(AppInstallType appInstallType, Integer num, int i) {
        Intrinsics.checkNotNullParameter(appInstallType, "appInstallType");
        this.appInstallType = appInstallType;
        this.previousVersion = num;
        this.currentVersion = i;
    }

    public final AppInstallType getAppInstallType() {
        return this.appInstallType;
    }

    public final Integer getPreviousVersion() {
        return this.previousVersion;
    }

    public final int getCurrentVersion() {
        return this.currentVersion;
    }
}
