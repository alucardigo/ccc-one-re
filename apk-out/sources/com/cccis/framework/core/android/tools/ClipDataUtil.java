package com.cccis.framework.core.android.tools;

import android.content.ClipData;
import android.content.Context;
import android.net.Uri;
import com.cccis.framework.core.android.imaging.ImageUtil;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ClipDataUtil.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/cccis/framework/core/android/tools/ClipDataUtil;", "", "<init>", "()V", "getSortedUriList", "", "Landroid/net/Uri;", "clipData", "Landroid/content/ClipData;", "context", "Landroid/content/Context;", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ClipDataUtil {
    public static final ClipDataUtil INSTANCE = new ClipDataUtil();

    private ClipDataUtil() {
    }

    public final List<Uri> getSortedUriList(ClipData clipData, Context context) {
        Intrinsics.checkNotNullParameter(clipData, "clipData");
        Intrinsics.checkNotNullParameter(context, "context");
        int itemCount = clipData.getItemCount();
        TreeSet treeSet = new TreeSet(UriDate.INSTANCE.getUriDateComparator());
        for (int i = 0; i < itemCount; i++) {
            Uri uri = clipData.getItemAt(i).getUri();
            Intrinsics.checkNotNull(uri);
            treeSet.add(new UriDate(uri, new Date(ImageUtil.getDateTakenMillis(uri, context))));
        }
        List listSortedWith = CollectionsKt.sortedWith(treeSet, new Comparator() { // from class: com.cccis.framework.core.android.tools.ClipDataUtil$getSortedUriList$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((UriDate) t).getDate(), ((UriDate) t2).getDate());
            }
        });
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith, 10));
        Iterator it = listSortedWith.iterator();
        while (it.hasNext()) {
            arrayList.add(((UriDate) it.next()).getUri());
        }
        return arrayList;
    }
}
