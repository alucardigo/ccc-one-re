package com.cccis.framework.core.android.security;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CheckPermissionResult.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/cccis/framework/core/android/security/CheckPermissionResult;", "", "permissionGranted", "", "permissions", "", "", "<init>", "(Z[Ljava/lang/String;)V", "getPermissionGranted", "()Z", "getPermissions", "()[Ljava/lang/String;", "[Ljava/lang/String;", "Factory", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CheckPermissionResult {

    /* JADX INFO: renamed from: Factory, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final boolean permissionGranted;
    private final String[] permissions;

    /* JADX INFO: renamed from: com.cccis.framework.core.android.security.CheckPermissionResult$Factory, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CheckPermissionResult.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/cccis/framework/core/android/security/CheckPermissionResult$Factory;", "", "<init>", "()V", "createInstance", "Lcom/cccis/framework/core/android/security/CheckPermissionResult;", "permissions", "", "", "grantResults", "", "([Ljava/lang/String;[I)Lcom/cccis/framework/core/android/security/CheckPermissionResult;", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final CheckPermissionResult createInstance(String[] permissions, int[] grantResults) {
            Intrinsics.checkNotNullParameter(permissions, "permissions");
            Intrinsics.checkNotNullParameter(grantResults, "grantResults");
            if (!(grantResults.length == 0) && grantResults[0] == 0) {
                return new CheckPermissionResult(true, permissions);
            }
            return new CheckPermissionResult(false, permissions);
        }
    }

    public CheckPermissionResult(boolean z, String[] permissions) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        this.permissionGranted = z;
        this.permissions = permissions;
    }

    public final boolean getPermissionGranted() {
        return this.permissionGranted;
    }

    public final String[] getPermissions() {
        return this.permissions;
    }
}
