package com.cccis.cccone.xrfmobile.app.io;

import android.content.Context;
import com.cccis.cccone.xrfmobile.core.io.IFileSystemPaths;
import com.squareup.otto.Bus;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FileSystemPaths.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/xrfmobile/app/io/FileSystemPaths;", "Lcom/cccis/cccone/xrfmobile/core/io/IFileSystemPaths;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getPrivateCacheDirectory", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FileSystemPaths implements IFileSystemPaths {
    public static final int $stable = 8;
    private final Context context;

    public FileSystemPaths(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.cccis.cccone.xrfmobile.core.io.IFileSystemPaths
    public String getPrivateCacheDirectory() {
        String path = this.context.getDir(Bus.DEFAULT_IDENTIFIER, 0).getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        return path;
    }
}
