package com.cccis.cccone.xrfmobile.core.io;

import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.io.files.Path;

/* JADX INFO: compiled from: AndroidZipExtractor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0003\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010\tJ\u001e\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/cccis/cccone/xrfmobile/core/io/AndroidZipExtractor;", "Lcom/cccis/cccone/xrfmobile/core/io/IZipExtractor;", "<init>", "()V", "extract", "", "zipFile", "Lkotlinx/io/files/Path;", "destinationDirectory", "(Lkotlinx/io/files/Path;Lkotlinx/io/files/Path;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "extractInMemory", "zipBytes", "", "([BLkotlinx/io/files/Path;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "core"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AndroidZipExtractor implements IZipExtractor {

    @Deprecated
    public static final int BUFFER_SIZE = 65536;
    private static final Companion Companion = new Companion(null);

    @Override // com.cccis.cccone.xrfmobile.core.io.IZipExtractor
    public Object extract(Path path, Path path2, Continuation<? super Unit> continuation) throws IOException {
        File file = new File(path2.toString());
        String str = file.getCanonicalPath() + File.separator;
        InputStream fileInputStream = new FileInputStream(path.toString());
        try {
            InputStream inputStream = (FileInputStream) fileInputStream;
            ZipInputStream zipInputStream = new ZipInputStream(inputStream instanceof BufferedInputStream ? (BufferedInputStream) inputStream : new BufferedInputStream(inputStream, 8192));
            try {
                ZipInputStream zipInputStream2 = zipInputStream;
                byte[] bArr = new byte[65536];
                for (ZipEntry nextEntry = zipInputStream2.getNextEntry(); nextEntry != null; nextEntry = zipInputStream2.getNextEntry()) {
                    File file2 = new File(file, nextEntry.getName());
                    String canonicalPath = file2.getCanonicalPath();
                    Intrinsics.checkNotNull(canonicalPath);
                    if (!StringsKt.startsWith$default(canonicalPath, str, false, 2, (Object) null)) {
                        throw new SecurityException("Zip entry escapes destination directory: " + nextEntry.getName());
                    }
                    if (nextEntry.isDirectory()) {
                        Boxing.boxBoolean(file2.mkdirs());
                    } else {
                        File parentFile = file2.getParentFile();
                        if (parentFile != null) {
                            Boxing.boxBoolean(parentFile.mkdirs());
                        }
                        FileOutputStream fileOutputStream = new FileOutputStream(file2);
                        try {
                            FileOutputStream fileOutputStream2 = fileOutputStream;
                            for (int i = zipInputStream2.read(bArr); i >= 0; i = zipInputStream2.read(bArr)) {
                                fileOutputStream2.write(bArr, 0, i);
                            }
                            Unit unit = Unit.INSTANCE;
                            CloseableKt.closeFinally(fileOutputStream, null);
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                CloseableKt.closeFinally(fileOutputStream, th);
                                throw th2;
                            }
                        }
                    }
                    zipInputStream2.closeEntry();
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        CloseableKt.closeFinally(fileInputStream, th);
                        throw th3;
                    }
                }
                Unit unit2 = Unit.INSTANCE;
                CloseableKt.closeFinally(zipInputStream, null);
                Unit unit3 = Unit.INSTANCE;
                CloseableKt.closeFinally(fileInputStream, null);
                return Unit.INSTANCE;
            } catch (Throwable th4) {
                try {
                    throw th4;
                } catch (Throwable th5) {
                    CloseableKt.closeFinally(zipInputStream, th4);
                    throw th5;
                }
            }
        } catch (Throwable th6) {
            throw th6;
        }
    }

    @Override // com.cccis.cccone.xrfmobile.core.io.IZipExtractor
    public Object extractInMemory(byte[] bArr, Path path, Continuation<? super Unit> continuation) throws IOException {
        File file = new File(path.toString());
        String str = file.getCanonicalPath() + File.separator;
        InputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            InputStream inputStream = (ByteArrayInputStream) byteArrayInputStream;
            ZipInputStream zipInputStream = new ZipInputStream(inputStream instanceof BufferedInputStream ? (BufferedInputStream) inputStream : new BufferedInputStream(inputStream, 8192));
            try {
                ZipInputStream zipInputStream2 = zipInputStream;
                byte[] bArr2 = new byte[65536];
                for (ZipEntry nextEntry = zipInputStream2.getNextEntry(); nextEntry != null; nextEntry = zipInputStream2.getNextEntry()) {
                    File file2 = new File(file, nextEntry.getName());
                    String canonicalPath = file2.getCanonicalPath();
                    Intrinsics.checkNotNull(canonicalPath);
                    if (!StringsKt.startsWith$default(canonicalPath, str, false, 2, (Object) null)) {
                        throw new SecurityException("Zip entry escapes destination directory: " + nextEntry.getName());
                    }
                    if (nextEntry.isDirectory()) {
                        Boxing.boxBoolean(file2.mkdirs());
                    } else {
                        File parentFile = file2.getParentFile();
                        if (parentFile != null) {
                            Boxing.boxBoolean(parentFile.mkdirs());
                        }
                        FileOutputStream fileOutputStream = new FileOutputStream(file2);
                        try {
                            FileOutputStream fileOutputStream2 = fileOutputStream;
                            for (int i = zipInputStream2.read(bArr2); i >= 0; i = zipInputStream2.read(bArr2)) {
                                fileOutputStream2.write(bArr2, 0, i);
                            }
                            Unit unit = Unit.INSTANCE;
                            CloseableKt.closeFinally(fileOutputStream, null);
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                CloseableKt.closeFinally(fileOutputStream, th);
                                throw th2;
                            }
                        }
                    }
                    zipInputStream2.closeEntry();
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        CloseableKt.closeFinally(byteArrayInputStream, th);
                        throw th3;
                    }
                }
                Unit unit2 = Unit.INSTANCE;
                CloseableKt.closeFinally(zipInputStream, null);
                Unit unit3 = Unit.INSTANCE;
                CloseableKt.closeFinally(byteArrayInputStream, null);
                return Unit.INSTANCE;
            } catch (Throwable th4) {
                try {
                    throw th4;
                } catch (Throwable th5) {
                    CloseableKt.closeFinally(zipInputStream, th4);
                    throw th5;
                }
            }
        } catch (Throwable th6) {
            throw th6;
        }
    }

    /* JADX INFO: compiled from: AndroidZipExtractor.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/cccis/cccone/xrfmobile/core/io/AndroidZipExtractor$Companion;", "", "<init>", "()V", "BUFFER_SIZE", "", "core"}, k = 1, mv = {2, 3, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
