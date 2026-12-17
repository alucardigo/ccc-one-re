package com.cccis.cccone.views.workFile.menu;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: WorkfileMenuDataSource.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/cccis/cccone/views/workFile/menu/ViewType;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "Regular", "Separator", "Title", "Spacer", "Button", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum ViewType {
    Regular(0),
    Separator(1),
    Title(2),
    Spacer(3),
    Button(4);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int value;

    public static EnumEntries<ViewType> getEntries() {
        return $ENTRIES;
    }

    ViewType(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }
}
