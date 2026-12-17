package com.cccis.cccone.views.home.home_main.whatsNew;

import com.cccis.framework.ui.BulletedListItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WhatsNewViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0016\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0001\u001a\"\u0010\u0004\u001a\u00020\u0005*\u0012\u0012\u0004\u0012\u00020\u00020\u0006j\b\u0012\u0004\u0012\u00020\u0002`\u00072\u0006\u0010\b\u001a\u00020\u0003¨\u0006\t"}, d2 = {"toBulletedItemList", "", "Lcom/cccis/framework/ui/BulletedListItem;", "", "addBulletedListItem", "", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "text", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class WhatsNewViewModelKt {
    public static final List<BulletedListItem> toBulletedItemList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<String> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new BulletedListItem(WhatsNewViewModel.INSTANCE.getINDENTATION(), (String) it.next(), WhatsNewViewModel.INSTANCE.getBULLET_COLOR_REF()));
        }
        return arrayList;
    }

    public static final boolean addBulletedListItem(ArrayList<BulletedListItem> arrayList, String text) {
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        Intrinsics.checkNotNullParameter(text, "text");
        return arrayList.add(new BulletedListItem(WhatsNewViewModel.INSTANCE.getINDENTATION(), text, WhatsNewViewModel.INSTANCE.getBULLET_COLOR_REF()));
    }
}
