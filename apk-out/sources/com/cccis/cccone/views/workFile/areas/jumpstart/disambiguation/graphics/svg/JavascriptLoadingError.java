package com.cccis.cccone.views.workFile.areas.jumpstart.disambiguation.graphics.svg;

import com.cccis.framework.core.common.exceptions.CCCException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SVGGraphicsWebView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/jumpstart/disambiguation/graphics/svg/JavascriptLoadingError;", "Lcom/cccis/framework/core/common/exceptions/CCCException;", "s", "", "innerEx", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class JavascriptLoadingError extends CCCException {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JavascriptLoadingError(String s, Throwable th) {
        super(s, th);
        Intrinsics.checkNotNullParameter(s, "s");
    }

    public /* synthetic */ JavascriptLoadingError(String str, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : th);
    }
}
