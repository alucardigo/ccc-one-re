package com.cccis.framework.camera.core;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ICamera.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0002\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\t¨\u0006\n"}, d2 = {"Lcom/cccis/framework/camera/core/FocusLockResult;", "", "isFocusSharp", "", "isFixedFocus", "<init>", "(Ljava/lang/Boolean;Z)V", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "()Z", "FrameworkCamera"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FocusLockResult {
    private final boolean isFixedFocus;
    private final Boolean isFocusSharp;

    public FocusLockResult(Boolean bool, boolean z) {
        this.isFocusSharp = bool;
        this.isFixedFocus = z;
    }

    public /* synthetic */ FocusLockResult(Boolean bool, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : bool, z);
    }

    /* JADX INFO: renamed from: isFixedFocus, reason: from getter */
    public final boolean getIsFixedFocus() {
        return this.isFixedFocus;
    }

    /* JADX INFO: renamed from: isFocusSharp, reason: from getter */
    public final Boolean getIsFocusSharp() {
        return this.isFocusSharp;
    }
}
