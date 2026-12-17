package com.cccis.cccone.xrfmobile.core.ui.componentModel;

import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TabHeaderItem.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/TabHeaderItem;", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/ITabItem;", LinkHeader.Parameters.Title, "", "name", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getName", "core"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TabHeaderItem implements ITabItem {
    private final String name;
    private final String title;

    public TabHeaderItem(String title, String name) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(name, "name");
        this.title = title;
        this.name = name;
    }

    @Override // com.cccis.cccone.xrfmobile.core.ui.componentModel.ITabItem
    public String getName() {
        return this.name;
    }

    @Override // com.cccis.cccone.xrfmobile.core.ui.componentModel.ITabItem
    public String getTitle() {
        return this.title;
    }
}
