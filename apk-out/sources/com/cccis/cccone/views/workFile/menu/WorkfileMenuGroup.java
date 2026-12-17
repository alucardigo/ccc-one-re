package com.cccis.cccone.views.workFile.menu;

import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.views.workFile.viewModels.IWorkfileMenuItem;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileMenuGroup.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0017B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R!\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/cccis/cccone/views/workFile/menu/WorkfileMenuGroup;", "", "type", "Lcom/cccis/cccone/views/workFile/menu/WorkfileMenuGroup$Type;", "<init>", "(Lcom/cccis/cccone/views/workFile/menu/WorkfileMenuGroup$Type;)V", "getType", "()Lcom/cccis/cccone/views/workFile/menu/WorkfileMenuGroup$Type;", FirebaseAnalytics.Param.ITEMS, "Ljava/util/ArrayList;", "Lcom/cccis/cccone/views/workFile/viewModels/IWorkfileMenuItem;", "Lkotlin/collections/ArrayList;", "getItems", "()Ljava/util/ArrayList;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Type", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WorkfileMenuGroup {
    public static final int $stable = 8;
    private final ArrayList<IWorkfileMenuItem> items;
    private final Type type;

    /* JADX INFO: compiled from: WorkfileMenuGroup.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/views/workFile/menu/WorkfileMenuGroup$Type;", "", "<init>", "(Ljava/lang/String;I)V", "AddNew", "Contacts", EventNames.Categories.EVENT_CATEGORY_NAME_WORKFILE_CHECKLIST, "MiscSpace", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Type {
        AddNew,
        Contacts,
        Checklist,
        MiscSpace;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }
    }

    public static /* synthetic */ WorkfileMenuGroup copy$default(WorkfileMenuGroup workfileMenuGroup, Type type, int i, Object obj) {
        if ((i & 1) != 0) {
            type = workfileMenuGroup.type;
        }
        return workfileMenuGroup.copy(type);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Type getType() {
        return this.type;
    }

    public final WorkfileMenuGroup copy(Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new WorkfileMenuGroup(type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof WorkfileMenuGroup) && this.type == ((WorkfileMenuGroup) other).type;
    }

    public int hashCode() {
        return this.type.hashCode();
    }

    public String toString() {
        return "WorkfileMenuGroup(type=" + this.type + ")";
    }

    public WorkfileMenuGroup(Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.items = new ArrayList<>();
    }

    public final Type getType() {
        return this.type;
    }

    public final ArrayList<IWorkfileMenuItem> getItems() {
        return this.items;
    }
}
