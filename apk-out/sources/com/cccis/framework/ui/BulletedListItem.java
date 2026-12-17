package com.cccis.framework.ui;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BulletedList.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001\u0010B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0006\u001a\u00020\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/cccis/framework/ui/BulletedListItem;", "", "indentationLevel", "Lcom/cccis/framework/ui/BulletedListItem$Indentation;", "text", "", "colorResId", "", "<init>", "(Lcom/cccis/framework/ui/BulletedListItem$Indentation;Ljava/lang/String;I)V", "getIndentationLevel", "()Lcom/cccis/framework/ui/BulletedListItem$Indentation;", "getText", "()Ljava/lang/String;", "getColorResId$FrameworkUI", "()I", "Indentation", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BulletedListItem {
    private final int colorResId;
    private final Indentation indentationLevel;
    private final String text;

    /* JADX INFO: compiled from: BulletedList.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/cccis/framework/ui/BulletedListItem$Indentation;", "", "<init>", "(Ljava/lang/String;I)V", "FIRST", "SECOND", "THIRD", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Indentation {
        FIRST,
        SECOND,
        THIRD;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Indentation> getEntries() {
            return $ENTRIES;
        }
    }

    public BulletedListItem(Indentation indentationLevel, String text, int i) {
        Intrinsics.checkNotNullParameter(indentationLevel, "indentationLevel");
        Intrinsics.checkNotNullParameter(text, "text");
        this.indentationLevel = indentationLevel;
        this.text = text;
        this.colorResId = i;
    }

    /* JADX INFO: renamed from: getColorResId$FrameworkUI, reason: from getter */
    public final int getColorResId() {
        return this.colorResId;
    }

    public final Indentation getIndentationLevel() {
        return this.indentationLevel;
    }

    public final String getText() {
        return this.text;
    }
}
