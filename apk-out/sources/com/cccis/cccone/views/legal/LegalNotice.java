package com.cccis.cccone.views.legal;

import com.cccis.framework.core.common.legal.OpenSourceLibrary;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CopyrightNotices.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bJ\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0013\u001a\u00020\u0012J\u0006\u0010\u0014\u001a\u00020\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0015"}, d2 = {"Lcom/cccis/cccone/views/legal/LegalNotice;", "", "library", "Lcom/cccis/framework/core/common/legal/OpenSourceLibrary;", "<init>", "(Lcom/cccis/framework/core/common/legal/OpenSourceLibrary;)V", "copyright", "Lcom/cccis/cccone/views/legal/CopyrightNotice;", "(Lcom/cccis/cccone/views/legal/CopyrightNotice;)V", "openSourceLibrary", "getOpenSourceLibrary", "()Lcom/cccis/framework/core/common/legal/OpenSourceLibrary;", "copyrightNotice", "getCopyrightNotice", "()Lcom/cccis/cccone/views/legal/CopyrightNotice;", "displayTitle", "", "isOpenSourceLibrary", "", "isCopyrighNotice", "isHtmlText", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LegalNotice {
    public static final int $stable = 0;
    private final CopyrightNotice copyrightNotice;
    private final OpenSourceLibrary openSourceLibrary;

    public final OpenSourceLibrary getOpenSourceLibrary() {
        return this.openSourceLibrary;
    }

    public final CopyrightNotice getCopyrightNotice() {
        return this.copyrightNotice;
    }

    public LegalNotice(OpenSourceLibrary library) {
        Intrinsics.checkNotNullParameter(library, "library");
        this.openSourceLibrary = library;
        this.copyrightNotice = null;
    }

    public LegalNotice(CopyrightNotice copyright) {
        Intrinsics.checkNotNullParameter(copyright, "copyright");
        this.copyrightNotice = copyright;
        this.openSourceLibrary = null;
    }

    public final String displayTitle() {
        String strDisplayTitle;
        OpenSourceLibrary openSourceLibrary = this.openSourceLibrary;
        if (openSourceLibrary != null && (strDisplayTitle = openSourceLibrary.displayTitle()) != null) {
            return strDisplayTitle;
        }
        CopyrightNotice copyrightNotice = this.copyrightNotice;
        return copyrightNotice != null ? copyrightNotice.displayTitle() : "";
    }

    public final boolean isOpenSourceLibrary() {
        return this.openSourceLibrary != null;
    }

    public final boolean isCopyrighNotice() {
        return this.copyrightNotice != null;
    }

    public final boolean isHtmlText() {
        return this.copyrightNotice == CopyrightNotice.MOTOR;
    }
}
