package com.cccis.framework.core.android.security;

import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: PermissionManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\bH&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/cccis/framework/core/android/security/PermissionManagerDelegate;", "", "showPermissionsErrorNotice", "", "reason", "", LinkHeader.Parameters.Title, "rerequestAction", "Lkotlin/Function0;", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PermissionManagerDelegate {
    void showPermissionsErrorNotice(String reason, String title, Function0<Unit> rerequestAction);
}
