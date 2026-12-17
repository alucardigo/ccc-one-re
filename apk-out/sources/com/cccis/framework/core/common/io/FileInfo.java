package com.cccis.framework.core.common.io;

import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FileInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\n\u0010\n\u001a\u00020\u0007H\u0096\u0080\u0004R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/cccis/framework/core/common/io/FileInfo;", "", "file", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "info", "", "getInfo", "()Ljava/lang/String;", "toString", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FileInfo {
    private final String info;

    public FileInfo(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        this.info = "filePath=" + file.getPath() + ", byteCount=" + file.length() + ", isDirectory=" + file.isDirectory() + ", isFile=" + file.isFile() + ", isReadable=" + file.canRead() + ", isWritable=" + file.canWrite() + ", fileExists=" + file.exists() + ", lastModifiedDateTicks=" + file.lastModified();
    }

    public final String getInfo() {
        return this.info;
    }

    public String toString() {
        return this.info;
    }
}
