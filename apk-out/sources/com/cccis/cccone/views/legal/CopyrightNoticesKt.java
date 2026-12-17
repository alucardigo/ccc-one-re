package com.cccis.cccone.views.legal;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: CopyrightNotices.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00018F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"CopyrightNotices", "", "Lcom/cccis/cccone/views/legal/CopyrightNotice;", "getCopyrightNotices", "()Ljava/util/List;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class CopyrightNoticesKt {
    public static final List<CopyrightNotice> getCopyrightNotices() {
        return CollectionsKt.listOf((Object[]) new CopyrightNotice[]{CopyrightNotice.FCA_US, CopyrightNotice.Ford, CopyrightNotice.MOTOR});
    }
}
