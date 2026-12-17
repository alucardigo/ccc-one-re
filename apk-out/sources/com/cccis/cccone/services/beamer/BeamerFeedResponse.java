package com.cccis.cccone.services.beamer;

import com.google.android.gms.common.internal.ImagesContract;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BeamerFeedService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/cccis/cccone/services/beamer/BeamerFeedResponse;", "", "count", "", ImagesContract.URL, "", "<init>", "(ILjava/lang/String;)V", "getCount", "()I", "getUrl", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BeamerFeedResponse {
    public static final int $stable = 0;
    private final int count;
    private final String url;

    public static /* synthetic */ BeamerFeedResponse copy$default(BeamerFeedResponse beamerFeedResponse, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = beamerFeedResponse.count;
        }
        if ((i2 & 2) != 0) {
            str = beamerFeedResponse.url;
        }
        return beamerFeedResponse.copy(i, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public final BeamerFeedResponse copy(int count, String url) {
        return new BeamerFeedResponse(count, url);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BeamerFeedResponse)) {
            return false;
        }
        BeamerFeedResponse beamerFeedResponse = (BeamerFeedResponse) other;
        return this.count == beamerFeedResponse.count && Intrinsics.areEqual(this.url, beamerFeedResponse.url);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.count) * 31;
        String str = this.url;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "BeamerFeedResponse(count=" + this.count + ", url=" + this.url + ")";
    }

    public BeamerFeedResponse(int i, String str) {
        this.count = i;
        this.url = str;
    }

    public final int getCount() {
        return this.count;
    }

    public final String getUrl() {
        return this.url;
    }
}
