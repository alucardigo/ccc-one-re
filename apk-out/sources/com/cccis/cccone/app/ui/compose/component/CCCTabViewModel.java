package com.cccis.cccone.app.ui.compose.component;

import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CCCTabBarViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u000fJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/cccis/cccone/app/ui/compose/component/CCCTabViewModel;", "", "id", "", LinkHeader.Parameters.Title, "", "<init>", "(ILjava/lang/String;)V", "getId", "()I", "getTitle", "()Ljava/lang/String;", "isSelected", "", "selectTab", "", "deselectTab", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CCCTabViewModel {
    public static final int $stable = 8;
    private final int id;
    private boolean isSelected;
    private final String title;

    public static /* synthetic */ CCCTabViewModel copy$default(CCCTabViewModel cCCTabViewModel, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = cCCTabViewModel.id;
        }
        if ((i2 & 2) != 0) {
            str = cCCTabViewModel.title;
        }
        return cCCTabViewModel.copy(i, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final CCCTabViewModel copy(int id, String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        return new CCCTabViewModel(id, title);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CCCTabViewModel)) {
            return false;
        }
        CCCTabViewModel cCCTabViewModel = (CCCTabViewModel) other;
        return this.id == cCCTabViewModel.id && Intrinsics.areEqual(this.title, cCCTabViewModel.title);
    }

    public int hashCode() {
        return (Integer.hashCode(this.id) * 31) + this.title.hashCode();
    }

    public String toString() {
        return "CCCTabViewModel(id=" + this.id + ", title=" + this.title + ")";
    }

    public CCCTabViewModel(int i, String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.id = i;
        this.title = title;
    }

    public final int getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void selectTab() {
        this.isSelected = true;
    }

    public final void deselectTab() {
        this.isSelected = false;
    }
}
