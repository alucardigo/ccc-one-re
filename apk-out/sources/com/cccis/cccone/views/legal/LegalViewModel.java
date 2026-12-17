package com.cccis.cccone.views.legal;

import com.cccis.framework.core.common.legal.OpenSourceLibrary;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: LegalViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/views/legal/LegalViewModel;", "", "<init>", "()V", FirebaseAnalytics.Param.ITEMS, "", "Lcom/cccis/cccone/views/legal/LegalNotice;", "getItems", "()Ljava/util/List;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LegalViewModel {
    public static final int $stable = 8;
    private final List<LegalNotice> items;

    public LegalViewModel() {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = OpenSourceLibrariesKt.getOpenSourceLibraries().iterator();
        while (it.hasNext()) {
            arrayList.add(new LegalNotice((OpenSourceLibrary) it.next()));
        }
        Iterator<T> it2 = CopyrightNoticesKt.getCopyrightNotices().iterator();
        while (it2.hasNext()) {
            arrayList.add(new LegalNotice((CopyrightNotice) it2.next()));
        }
        this.items = arrayList;
    }

    public final List<LegalNotice> getItems() {
        return this.items;
    }
}
