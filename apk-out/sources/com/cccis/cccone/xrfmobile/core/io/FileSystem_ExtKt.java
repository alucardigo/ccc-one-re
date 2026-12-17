package com.cccis.cccone.xrfmobile.core.io;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.io.files.FileMetadata;
import kotlinx.io.files.FileSystem;
import kotlinx.io.files.Path;

/* JADX INFO: compiled from: FileSystem+Ext.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"deleteRecursively", "", "Lkotlinx/io/files/FileSystem;", "path", "Lkotlinx/io/files/Path;", "mustExist", "", "core"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class FileSystem_ExtKt {
    public static /* synthetic */ void deleteRecursively$default(FileSystem fileSystem, Path path, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        deleteRecursively(fileSystem, path, z);
    }

    public static final void deleteRecursively(FileSystem fileSystem, Path path, boolean z) {
        Intrinsics.checkNotNullParameter(fileSystem, "<this>");
        Intrinsics.checkNotNullParameter(path, "path");
        if (!fileSystem.exists(path)) {
            if (z) {
                throw new IllegalArgumentException("Path does not exist: " + path);
            }
            return;
        }
        FileMetadata fileMetadataMetadataOrNull = fileSystem.metadataOrNull(path);
        if (fileMetadataMetadataOrNull != null && fileMetadataMetadataOrNull.getIsDirectory()) {
            Iterator<T> it = fileSystem.list(path).iterator();
            while (it.hasNext()) {
                deleteRecursively(fileSystem, (Path) it.next(), false);
            }
        }
        fileSystem.delete(path, z);
    }
}
