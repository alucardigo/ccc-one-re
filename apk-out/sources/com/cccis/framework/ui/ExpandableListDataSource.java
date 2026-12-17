package com.cccis.framework.ui;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseExpandableListAdapter;
import android.widget.ExpandableListView;
import com.cccis.framework.core.common.collections.CollectionExtensionsKt;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExpandableListDataSource.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0018\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003:\u00010B!\u0012\u0018\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH&J\u0018\u0010\u000f\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH&J,\u0010\u0011\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H&J4\u0010\u0018\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H&J\u0018\u0010\u001a\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH&J\u001e\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00062\u0006\u0010\u001c\u001a\u00020\u000eH\u0002J\b\u0010\u001d\u001a\u00020\u0014H\u0016J\b\u0010\u001e\u001a\u00020\u000eH\u0016J\u0010\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0017\u0010 \u001a\u0004\u0018\u00018\u00002\u0006\u0010\r\u001a\u00020\u000eH\u0016¢\u0006\u0002\u0010!J\u001f\u0010\"\u001a\u0004\u0018\u00018\u00012\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0016¢\u0006\u0002\u0010#J\u0015\u0010$\u001a\u0004\u0018\u00018\u00002\u0006\u0010%\u001a\u00028\u0001¢\u0006\u0002\u0010&J\u0013\u0010'\u001a\u00020\u000e2\u0006\u0010(\u001a\u00028\u0000¢\u0006\u0002\u0010)J\u0010\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-H\u0002J\u000e\u0010.\u001a\u00020/2\u0006\u0010,\u001a\u00020-R&\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u0005X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u00061"}, d2 = {"Lcom/cccis/framework/ui/ExpandableListDataSource;", "TGroup", "TChild", "Landroid/widget/BaseExpandableListAdapter;", FirebaseAnalytics.Param.ITEMS, "", "Lcom/cccis/framework/ui/GroupNode;", "<init>", "(Ljava/util/List;)V", "getItems", "()Ljava/util/List;", "getGroupId", "", "groupPosition", "", "getChildId", "childPosition", "getGroupView", "Landroid/view/View;", "isExpanded", "", "convertView", "parent", "Landroid/view/ViewGroup;", "getChildView", "isLastChild", "isChildSelectable", "nodeAt", "pos", "hasStableIds", "getGroupCount", "getChildrenCount", "getGroup", "(I)Ljava/lang/Object;", "getChild", "(II)Ljava/lang/Object;", "getGroupForChild", "child", "(Ljava/lang/Object;)Ljava/lang/Object;", "getIndexForGroup", "group", "(Ljava/lang/Object;)I", "getGroupExpandedArray", "", "listView", "Landroid/widget/ExpandableListView;", "getSaveState", "Lcom/cccis/framework/ui/ExpandableListDataSource$SavedState;", "SavedState", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ExpandableListDataSource<TGroup, TChild> extends BaseExpandableListAdapter {
    private final List<GroupNode<TGroup, TChild>> items;

    @Override // android.widget.ExpandableListAdapter
    public abstract long getChildId(int groupPosition, int childPosition);

    @Override // android.widget.ExpandableListAdapter
    public abstract View getChildView(int groupPosition, int childPosition, boolean isLastChild, View convertView, ViewGroup parent);

    @Override // android.widget.ExpandableListAdapter
    public abstract long getGroupId(int groupPosition);

    @Override // android.widget.ExpandableListAdapter
    public abstract View getGroupView(int groupPosition, boolean isExpanded, View convertView, ViewGroup parent);

    @Override // android.widget.ExpandableListAdapter
    public boolean hasStableIds() {
        return true;
    }

    @Override // android.widget.ExpandableListAdapter
    public abstract boolean isChildSelectable(int groupPosition, int childPosition);

    public ExpandableListDataSource(List<GroupNode<TGroup, TChild>> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.items = items;
    }

    protected final List<GroupNode<TGroup, TChild>> getItems() {
        return this.items;
    }

    private final GroupNode<TGroup, TChild> nodeAt(int pos) {
        return (GroupNode) CollectionExtensionsKt.itemAt(this.items, pos);
    }

    @Override // android.widget.ExpandableListAdapter
    public int getGroupCount() {
        return this.items.size();
    }

    @Override // android.widget.ExpandableListAdapter
    public int getChildrenCount(int groupPosition) {
        List<TChild> children;
        GroupNode<TGroup, TChild> groupNodeNodeAt = nodeAt(groupPosition);
        if (groupNodeNodeAt == null || (children = groupNodeNodeAt.getChildren()) == null) {
            return 0;
        }
        return children.size();
    }

    @Override // android.widget.ExpandableListAdapter
    public TGroup getGroup(int groupPosition) {
        GroupNode<TGroup, TChild> groupNodeNodeAt = nodeAt(groupPosition);
        if (groupNodeNodeAt != null) {
            return groupNodeNodeAt.getGroup();
        }
        return null;
    }

    @Override // android.widget.ExpandableListAdapter
    public TChild getChild(int groupPosition, int childPosition) {
        List<TChild> children;
        GroupNode<TGroup, TChild> groupNodeNodeAt = nodeAt(groupPosition);
        if (groupNodeNodeAt == null || (children = groupNodeNodeAt.getChildren()) == null) {
            return null;
        }
        return (TChild) CollectionExtensionsKt.itemAt(children, childPosition);
    }

    public final TGroup getGroupForChild(TChild child) {
        for (GroupNode<TGroup, TChild> groupNode : this.items) {
            if (groupNode.getChildren().contains(child)) {
                return groupNode.getGroup();
            }
        }
        return null;
    }

    public final int getIndexForGroup(TGroup group) {
        int i = 0;
        for (Object obj : this.items) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            if (((GroupNode) obj).getGroup() == group) {
                return i;
            }
            i = i2;
        }
        return -1;
    }

    private final boolean[] getGroupExpandedArray(ExpandableListView listView) {
        int groupCount = getGroupCount();
        boolean[] zArr = new boolean[groupCount];
        for (int i = 0; i < groupCount; i++) {
            zArr[i] = listView.isGroupExpanded(i);
        }
        return zArr;
    }

    public final SavedState getSaveState(ExpandableListView listView) {
        Intrinsics.checkNotNullParameter(listView, "listView");
        return new SavedState(listView.getFirstVisiblePosition(), ArraysKt.toList(getGroupExpandedArray(listView)));
    }

    /* JADX INFO: compiled from: ExpandableListDataSource.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0006\u0010\u0010\u001a\u00020\u0003J\u0014\u0010\u0011\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001c"}, d2 = {"Lcom/cccis/framework/ui/ExpandableListDataSource$SavedState;", "Landroid/os/Parcelable;", "firstVisiblePosition", "", "groupExpandedArray", "", "", "<init>", "(ILjava/util/List;)V", "getFirstVisiblePosition", "()I", "getGroupExpandedArray", "()Ljava/util/List;", "component1", "component2", "copy", "describeContents", "equals", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new Creator();
        private final int firstVisiblePosition;
        private final List<Boolean> groupExpandedArray;

        /* JADX INFO: compiled from: ExpandableListDataSource.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<SavedState> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final SavedState createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                int i = parcel.readInt();
                int i2 = parcel.readInt();
                ArrayList arrayList = new ArrayList(i2);
                for (int i3 = 0; i3 != i2; i3++) {
                    arrayList.add(Boolean.valueOf(parcel.readInt() != 0));
                }
                return new SavedState(i, arrayList);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SavedState copy$default(SavedState savedState, int i, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = savedState.firstVisiblePosition;
            }
            if ((i2 & 2) != 0) {
                list = savedState.groupExpandedArray;
            }
            return savedState.copy(i, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getFirstVisiblePosition() {
            return this.firstVisiblePosition;
        }

        public final List<Boolean> component2() {
            return this.groupExpandedArray;
        }

        public final SavedState copy(int firstVisiblePosition, List<Boolean> groupExpandedArray) {
            Intrinsics.checkNotNullParameter(groupExpandedArray, "groupExpandedArray");
            return new SavedState(firstVisiblePosition, groupExpandedArray);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SavedState)) {
                return false;
            }
            SavedState savedState = (SavedState) other;
            return this.firstVisiblePosition == savedState.firstVisiblePosition && Intrinsics.areEqual(this.groupExpandedArray, savedState.groupExpandedArray);
        }

        public int hashCode() {
            return (Integer.hashCode(this.firstVisiblePosition) * 31) + this.groupExpandedArray.hashCode();
        }

        public String toString() {
            return "SavedState(firstVisiblePosition=" + this.firstVisiblePosition + ", groupExpandedArray=" + this.groupExpandedArray + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(this.firstVisiblePosition);
            List<Boolean> list = this.groupExpandedArray;
            dest.writeInt(list.size());
            Iterator<Boolean> it = list.iterator();
            while (it.hasNext()) {
                dest.writeInt(it.next().booleanValue() ? 1 : 0);
            }
        }

        public SavedState(int i, List<Boolean> groupExpandedArray) {
            Intrinsics.checkNotNullParameter(groupExpandedArray, "groupExpandedArray");
            this.firstVisiblePosition = i;
            this.groupExpandedArray = groupExpandedArray;
        }

        public final int getFirstVisiblePosition() {
            return this.firstVisiblePosition;
        }

        public final List<Boolean> getGroupExpandedArray() {
            return this.groupExpandedArray;
        }
    }
}
