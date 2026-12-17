package com.cccis.framework.core.android.tools;

import android.net.Uri;
import java.util.Comparator;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ClipDataUtil.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/cccis/framework/core/android/tools/UriDate;", "", "uri", "Landroid/net/Uri;", "date", "Ljava/util/Date;", "<init>", "(Landroid/net/Uri;Ljava/util/Date;)V", "getUri", "()Landroid/net/Uri;", "getDate", "()Ljava/util/Date;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UriDate {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Comparator<UriDate> uriDateComparator = new Comparator() { // from class: com.cccis.framework.core.android.tools.UriDate$$ExternalSyntheticLambda0
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ((UriDate) obj).uri.compareTo(((UriDate) obj2).uri);
        }
    };
    private final Date date;
    private final Uri uri;

    public static /* synthetic */ UriDate copy$default(UriDate uriDate, Uri uri, Date date, int i, Object obj) {
        if ((i & 1) != 0) {
            uri = uriDate.uri;
        }
        if ((i & 2) != 0) {
            date = uriDate.date;
        }
        return uriDate.copy(uri, date);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Uri getUri() {
        return this.uri;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Date getDate() {
        return this.date;
    }

    public final UriDate copy(Uri uri, Date date) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(date, "date");
        return new UriDate(uri, date);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UriDate)) {
            return false;
        }
        UriDate uriDate = (UriDate) other;
        return Intrinsics.areEqual(this.uri, uriDate.uri) && Intrinsics.areEqual(this.date, uriDate.date);
    }

    public int hashCode() {
        return (this.uri.hashCode() * 31) + this.date.hashCode();
    }

    public String toString() {
        return "UriDate(uri=" + this.uri + ", date=" + this.date + ")";
    }

    public UriDate(Uri uri, Date date) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(date, "date");
        this.uri = uri;
        this.date = date;
    }

    public final Date getDate() {
        return this.date;
    }

    public final Uri getUri() {
        return this.uri;
    }

    /* JADX INFO: compiled from: ClipDataUtil.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/cccis/framework/core/android/tools/UriDate$Companion;", "", "<init>", "()V", "uriDateComparator", "Ljava/util/Comparator;", "Lcom/cccis/framework/core/android/tools/UriDate;", "getUriDateComparator", "()Ljava/util/Comparator;", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Comparator<UriDate> getUriDateComparator() {
            return UriDate.uriDateComparator;
        }
    }
}
