package com.cccis.cccone.services.jumpstart;

import com.cccis.cccone.services.estimating.EaaSError;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JumpStartService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/services/jumpstart/JumpStartValidationError;", "Lcom/cccis/cccone/services/estimating/EaaSError;", LinkHeader.Parameters.Title, "", "message", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class JumpStartValidationError extends EaaSError {
    public static final int $stable = 8;
    private final String title;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JumpStartValidationError(String title, String message) {
        super(message, null, null, 6, null);
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        this.title = title;
    }

    public final String getTitle() {
        return this.title;
    }
}
