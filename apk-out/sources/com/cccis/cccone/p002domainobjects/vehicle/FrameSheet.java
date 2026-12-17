package com.cccis.cccone.p002domainobjects.vehicle;

import kotlin.Metadata;

/* JADX INFO: compiled from: FrameSheet.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/domainobjects/vehicle/FrameSheet;", "", "bodyOpFrameImage", "", "pageNumberFrameContent", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getBodyOpFrameImage", "()Ljava/lang/String;", "getPageNumberFrameContent", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FrameSheet {
    private final String bodyOpFrameImage;
    private final String pageNumberFrameContent;

    public FrameSheet(String str, String str2) {
        this.bodyOpFrameImage = str;
        this.pageNumberFrameContent = str2;
    }

    public final String getBodyOpFrameImage() {
        return this.bodyOpFrameImage;
    }

    public final String getPageNumberFrameContent() {
        return this.pageNumberFrameContent;
    }
}
