package com.cccis.framework.core.android.net;

import android.content.Context;
import android.net.Uri;
import com.cccis.framework.core.android.tools.FileUtil;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UriPair.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/cccis/framework/core/android/net/UriPair;", "", "internalUri", "Landroid/net/Uri;", "externalUri", "<init>", "(Landroid/net/Uri;Landroid/net/Uri;)V", "getInternalUri", "()Landroid/net/Uri;", "getExternalUri", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Factory", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UriPair {

    /* JADX INFO: renamed from: Factory, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Uri externalUri;
    private final Uri internalUri;

    public static /* synthetic */ UriPair copy$default(UriPair uriPair, Uri uri, Uri uri2, int i, Object obj) {
        if ((i & 1) != 0) {
            uri = uriPair.internalUri;
        }
        if ((i & 2) != 0) {
            uri2 = uriPair.externalUri;
        }
        return uriPair.copy(uri, uri2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Uri getInternalUri() {
        return this.internalUri;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Uri getExternalUri() {
        return this.externalUri;
    }

    public final UriPair copy(Uri internalUri, Uri externalUri) {
        Intrinsics.checkNotNullParameter(externalUri, "externalUri");
        return new UriPair(internalUri, externalUri);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UriPair)) {
            return false;
        }
        UriPair uriPair = (UriPair) other;
        return Intrinsics.areEqual(this.internalUri, uriPair.internalUri) && Intrinsics.areEqual(this.externalUri, uriPair.externalUri);
    }

    public int hashCode() {
        Uri uri = this.internalUri;
        return ((uri == null ? 0 : uri.hashCode()) * 31) + this.externalUri.hashCode();
    }

    public String toString() {
        return "UriPair(internalUri=" + this.internalUri + ", externalUri=" + this.externalUri + ")";
    }

    public UriPair(Uri uri, Uri externalUri) {
        Intrinsics.checkNotNullParameter(externalUri, "externalUri");
        this.internalUri = uri;
        this.externalUri = externalUri;
    }

    public final Uri getExternalUri() {
        return this.externalUri;
    }

    public final Uri getInternalUri() {
        return this.internalUri;
    }

    /* JADX INFO: renamed from: com.cccis.framework.core.android.net.UriPair$Factory, reason: from kotlin metadata */
    /* JADX INFO: compiled from: UriPair.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0016\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f¨\u0006\r"}, d2 = {"Lcom/cccis/framework/core/android/net/UriPair$Factory;", "", "<init>", "()V", "createFromExternalUri", "Lcom/cccis/framework/core/android/net/UriPair;", "externalUri", "Landroid/net/Uri;", "createFromInternalFile", "internalFile", "Ljava/io/File;", "ctx", "Landroid/content/Context;", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final UriPair createFromExternalUri(Uri externalUri) {
            Intrinsics.checkNotNullParameter(externalUri, "externalUri");
            return new UriPair(null, externalUri);
        }

        public final UriPair createFromInternalFile(File internalFile, Context ctx) {
            Intrinsics.checkNotNullParameter(internalFile, "internalFile");
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            Uri uriFromFile = Uri.fromFile(internalFile);
            Uri externalUri = FileUtil.getExternalUri(internalFile, ctx, ctx.getPackageName());
            Intrinsics.checkNotNullExpressionValue(externalUri, "getExternalUri(...)");
            return new UriPair(uriFromFile, externalUri);
        }
    }
}
