package com.cccis.framework.ui;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExpandableListDataSource.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003B\u001d\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u000e\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\nJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006HÆ\u0003J4\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00028\u00002\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u0013\u0010\u0004\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/cccis/framework/ui/GroupNode;", "TGroup", "TChild", "", "group", "children", "", "<init>", "(Ljava/lang/Object;Ljava/util/List;)V", "getGroup", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getChildren", "()Ljava/util/List;", "component1", "component2", "copy", "(Ljava/lang/Object;Ljava/util/List;)Lcom/cccis/framework/ui/GroupNode;", "equals", "", "other", "hashCode", "", "toString", "", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GroupNode<TGroup, TChild> {
    private final List<TChild> children;
    private final TGroup group;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GroupNode copy$default(GroupNode groupNode, Object obj, List list, int i, Object obj2) {
        if ((i & 1) != 0) {
            obj = groupNode.group;
        }
        if ((i & 2) != 0) {
            list = groupNode.children;
        }
        return groupNode.copy(obj, list);
    }

    public final TGroup component1() {
        return this.group;
    }

    public final List<TChild> component2() {
        return this.children;
    }

    public final GroupNode<TGroup, TChild> copy(TGroup group, List<? extends TChild> children) {
        Intrinsics.checkNotNullParameter(children, "children");
        return new GroupNode<>(group, children);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GroupNode)) {
            return false;
        }
        GroupNode groupNode = (GroupNode) other;
        return Intrinsics.areEqual(this.group, groupNode.group) && Intrinsics.areEqual(this.children, groupNode.children);
    }

    public int hashCode() {
        TGroup tgroup = this.group;
        return ((tgroup == null ? 0 : tgroup.hashCode()) * 31) + this.children.hashCode();
    }

    public String toString() {
        return "GroupNode(group=" + this.group + ", children=" + this.children + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GroupNode(TGroup tgroup, List<? extends TChild> children) {
        Intrinsics.checkNotNullParameter(children, "children");
        this.group = tgroup;
        this.children = children;
    }

    public final List<TChild> getChildren() {
        return this.children;
    }

    public final TGroup getGroup() {
        return this.group;
    }
}
