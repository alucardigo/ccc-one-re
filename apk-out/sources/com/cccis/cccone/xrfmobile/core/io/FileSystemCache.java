package com.cccis.cccone.xrfmobile.core.io;

import com.cccis.cccone.xrfmobile.core.exceptions.CCCException;
import com.cccis.cccone.xrfmobile.core.tracing.ITracer;
import com.cccis.cccone.xrfmobile.core.tracing.Tracer;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MagicApiIntrinsics;
import kotlin.reflect.KType;
import kotlinx.io.ByteStringsKt;
import kotlinx.io.CoreKt;
import kotlinx.io.Sink;
import kotlinx.io.Source;
import kotlinx.io.SourcesKt;
import kotlinx.io.bytestring.ByteString;
import kotlinx.io.bytestring.ByteStringKt;
import kotlinx.io.files.FileSystem;
import kotlinx.io.files.FileSystemJvmKt;
import kotlinx.io.files.Path;
import kotlinx.io.files.PathsJvmKt;
import kotlinx.io.files.PathsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.modules.SerializersModule;

/* JADX INFO: compiled from: FileSystemCache.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016J*\u0010\u0012\u001a\u00020\u000e\"\n\b\u0000\u0010\u0013\u0018\u0001*\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u0002H\u0013H\u0086\b¢\u0006\u0002\u0010\u0017J1\u0010\u0012\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u00132\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u0002H\u00132\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u0002H\u00130\u0019H\u0016¢\u0006\u0002\u0010\u001aJ\u0018\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0010H\u0016J+\u0010\u001f\u001a\u0004\u0018\u0001H\u0013\"\u0004\b\u0000\u0010\u00132\u0006\u0010\u0015\u001a\u00020\u00102\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u0002H\u00130\u0019H\u0016¢\u0006\u0002\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0015\u001a\u00020\u0010H\u0016J \u0010\u001f\u001a\u0004\u0018\u0001H\u0013\"\u0006\b\u0000\u0010\u0013\u0018\u00012\u0006\u0010\u0015\u001a\u00020\u0010H\u0086\b¢\u0006\u0002\u0010\"J\u0006\u0010#\u001a\u00020\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006$"}, d2 = {"Lcom/cccis/cccone/xrfmobile/core/io/FileSystemCache;", "Lcom/cccis/cccone/xrfmobile/core/io/IFileSystemCache;", "<init>", "()V", "_isConfigured", "", "_rootPath", "Lkotlinx/io/files/Path;", "isConfigured", "()Z", "rootPath", "getRootPath", "()Lkotlinx/io/files/Path;", "configure", "", "path", "", "name", "set", "T", "", "key", "value", "(Ljava/lang/String;Ljava/lang/Object;)V", "serializer", "Lkotlinx/serialization/KSerializer;", "(Ljava/lang/String;Ljava/lang/Object;Lkotlinx/serialization/KSerializer;)V", "setBytes", "bytes", "", ProductAction.ACTION_REMOVE, "get", "(Ljava/lang/String;Lkotlinx/serialization/KSerializer;)Ljava/lang/Object;", "getBytes", "(Ljava/lang/String;)Ljava/lang/Object;", "throwIfNotConfigured", "core"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class FileSystemCache implements IFileSystemCache {
    private boolean _isConfigured;
    private Path _rootPath;

    @Override // com.cccis.cccone.xrfmobile.core.io.IFileSystemCache
    /* JADX INFO: renamed from: isConfigured, reason: from getter */
    public boolean get_isConfigured() {
        return this._isConfigured;
    }

    @Override // com.cccis.cccone.xrfmobile.core.io.IFileSystemCache
    public Path getRootPath() {
        Path path = this._rootPath;
        if (path != null) {
            return path;
        }
        Intrinsics.throwUninitializedPropertyAccessException("_rootPath");
        return null;
    }

    @Override // com.cccis.cccone.xrfmobile.core.io.IFileSystemCache
    public void configure(String path, String name) {
        Path Path;
        Intrinsics.checkNotNullParameter(path, "path");
        if (name != null) {
            Path = PathsKt.Path(path, name + "Cache");
        } else {
            Path = PathsJvmKt.Path(path);
        }
        this._rootPath = Path;
        if (this._isConfigured) {
            Tracer tracerX = TracerKt.getTracerX();
            Path path2 = this._rootPath;
            if (path2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_rootPath");
                path2 = null;
            }
            ITracer.traceDebug$default(tracerX, "FileSystemCache already configured at path: " + path2, null, 2, null);
            return;
        }
        FileSystem fileSystem = FileSystemJvmKt.SystemFileSystem;
        Path path3 = this._rootPath;
        if (path3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_rootPath");
            path3 = null;
        }
        if (!fileSystem.exists(path3)) {
            FileSystem fileSystem2 = FileSystemJvmKt.SystemFileSystem;
            Path path4 = this._rootPath;
            if (path4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_rootPath");
                path4 = null;
            }
            FileSystem.createDirectories$default(fileSystem2, path4, false, 2, null);
            Tracer tracerX2 = TracerKt.getTracerX();
            Path path5 = this._rootPath;
            if (path5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_rootPath");
                path5 = null;
            }
            ITracer.traceDebug$default(tracerX2, "Cached directory doesn't exist.  Created cache directory at path: " + path5, null, 2, null);
        }
        Tracer tracerX3 = TracerKt.getTracerX();
        Path path6 = this._rootPath;
        if (path6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_rootPath");
            path6 = null;
        }
        ITracer.traceDebug$default(tracerX3, "Configured Multi-Platform FileSystemCache.  Root directory set to path: " + path6, null, 2, null);
        this._isConfigured = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ <T> void set(String key, T value) throws Exception {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        throwIfNotConfigured();
        Path Path = PathsKt.Path(getRootPath(), key + ".bin");
        ITracer.traceDebug$default(TracerKt.getTracerX(), "FileSystemCache writing file at path: " + Path, null, 2, null);
        if (value instanceof byte[]) {
            Sink sinkBuffered = CoreKt.buffered(FileSystem.sink$default(FileSystemJvmKt.SystemFileSystem, Path, false, 2, null));
            try {
                Sink.write$default(sinkBuffered, (byte[]) value, 0, 0, 6, null);
                Unit unit = Unit.INSTANCE;
                AutoCloseableKt.closeFinally(sinkBuffered, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AutoCloseableKt.closeFinally(sinkBuffered, th);
                    throw th2;
                }
            }
        } else {
            Json.Companion companion = Json.INSTANCE;
            SerializersModule serializersModule = companion.getSerializersModule();
            Intrinsics.reifiedOperationMarker(6, "T");
            MagicApiIntrinsics.voidMagicApiCall("kotlinx.serialization.serializer.withModule");
            ByteString byteStringEncodeToByteString = ByteStringKt.encodeToByteString(companion.encodeToString(SerializersKt.serializer(serializersModule, (KType) null), value));
            Sink sinkBuffered2 = CoreKt.buffered(FileSystem.sink$default(FileSystemJvmKt.SystemFileSystem, Path, false, 2, null));
            try {
                ByteStringsKt.write$default(sinkBuffered2, byteStringEncodeToByteString, 0, 0, 6, null);
                Unit unit2 = Unit.INSTANCE;
                AutoCloseableKt.closeFinally(sinkBuffered2, null);
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    AutoCloseableKt.closeFinally(sinkBuffered2, th3);
                    throw th4;
                }
            }
        }
        ITracer.traceDebug$default(TracerKt.getTracerX(), "FileSystemCache successfully wrote file at path: " + Path, null, 2, null);
    }

    @Override // com.cccis.cccone.xrfmobile.core.io.IFileSystemCache
    public <T> void set(String key, T value, KSerializer<T> serializer) throws Exception {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        throwIfNotConfigured();
        Path Path = PathsKt.Path(getRootPath(), key + ".bin");
        ITracer.traceDebug$default(TracerKt.getTracerX(), "FileSystemCache writing file at path: " + Path, null, 2, null);
        ByteString byteStringEncodeToByteString = ByteStringKt.encodeToByteString(Json.INSTANCE.encodeToString(serializer, value));
        Sink sinkBuffered = CoreKt.buffered(FileSystem.sink$default(FileSystemJvmKt.SystemFileSystem, Path, false, 2, null));
        try {
            ByteStringsKt.write$default(sinkBuffered, byteStringEncodeToByteString, 0, 0, 6, null);
            Unit unit = Unit.INSTANCE;
            AutoCloseableKt.closeFinally(sinkBuffered, null);
            ITracer.traceDebug$default(TracerKt.getTracerX(), "FileSystemCache successfully wrote file at path: " + Path, null, 2, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AutoCloseableKt.closeFinally(sinkBuffered, th);
                throw th2;
            }
        }
    }

    @Override // com.cccis.cccone.xrfmobile.core.io.IFileSystemCache
    public void setBytes(String key, byte[] bytes) throws Exception {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        throwIfNotConfigured();
        Path Path = PathsKt.Path(getRootPath(), key + ".bin");
        ITracer.traceDebug$default(TracerKt.getTracerX(), "FileSystemCache writing file at path: " + Path, null, 2, null);
        Sink sinkBuffered = CoreKt.buffered(FileSystem.sink$default(FileSystemJvmKt.SystemFileSystem, Path, false, 2, null));
        try {
            Sink.write$default(sinkBuffered, bytes, 0, 0, 6, null);
            Unit unit = Unit.INSTANCE;
            AutoCloseableKt.closeFinally(sinkBuffered, null);
            ITracer.traceDebug$default(TracerKt.getTracerX(), "FileSystemCache successfully wrote file at path: " + Path, null, 2, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AutoCloseableKt.closeFinally(sinkBuffered, th);
                throw th2;
            }
        }
    }

    @Override // com.cccis.cccone.xrfmobile.core.io.IFileSystemCache
    public boolean remove(String key) throws CCCException {
        Intrinsics.checkNotNullParameter(key, "key");
        throwIfNotConfigured();
        Path Path = PathsKt.Path(getRootPath(), key + ".bin");
        ITracer.traceDebug$default(TracerKt.getTracerX(), "FileSystemCache removing file at path: " + Path, null, 2, null);
        try {
            FileSystemJvmKt.SystemFileSystem.delete(Path, true);
            ITracer.traceDebug$default(TracerKt.getTracerX(), "FileSystemCache successfully deleted file at path: " + Path, null, 2, null);
            return true;
        } catch (Exception unused) {
            ITracer.traceDebug$default(TracerKt.getTracerX(), "FileSystemCache failed to delete file at path: " + Path, null, 2, null);
            return false;
        }
    }

    @Override // com.cccis.cccone.xrfmobile.core.io.IFileSystemCache
    public <T> T get(String key, KSerializer<T> serializer) throws Exception {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        throwIfNotConfigured();
        Path Path = PathsKt.Path(getRootPath(), key + ".bin");
        if (!FileSystemJvmKt.SystemFileSystem.exists(Path)) {
            ITracer.traceDebug$default(TracerKt.getTracerX(), "FileSystemCache file not found at path: " + Path, null, 2, null);
            return null;
        }
        ITracer.traceDebug$default(TracerKt.getTracerX(), "FileSystemCache getting file at path: " + Path, null, 2, null);
        Source sourceBuffered = CoreKt.buffered(FileSystemJvmKt.SystemFileSystem.source(Path));
        try {
            ByteString byteString = ByteStringsKt.readByteString(sourceBuffered);
            AutoCloseableKt.closeFinally(sourceBuffered, null);
            return (T) Json.INSTANCE.decodeFromString(serializer, ByteStringKt.decodeToString(byteString));
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AutoCloseableKt.closeFinally(sourceBuffered, th);
                throw th2;
            }
        }
    }

    @Override // com.cccis.cccone.xrfmobile.core.io.IFileSystemCache
    public byte[] getBytes(String key) throws Exception {
        Intrinsics.checkNotNullParameter(key, "key");
        throwIfNotConfigured();
        Path Path = PathsKt.Path(getRootPath(), key + ".bin");
        if (!FileSystemJvmKt.SystemFileSystem.exists(Path)) {
            ITracer.traceDebug$default(TracerKt.getTracerX(), "FileSystemCache file not found at path: " + Path, null, 2, null);
            return null;
        }
        ITracer.traceDebug$default(TracerKt.getTracerX(), "FileSystemCache getting file at path: " + Path, null, 2, null);
        Source sourceBuffered = CoreKt.buffered(FileSystemJvmKt.SystemFileSystem.source(Path));
        try {
            byte[] byteArray = SourcesKt.readByteArray(sourceBuffered);
            AutoCloseableKt.closeFinally(sourceBuffered, null);
            return byteArray;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AutoCloseableKt.closeFinally(sourceBuffered, th);
                throw th2;
            }
        }
    }

    public final /* synthetic */ <T> T get(String key) throws Exception {
        Intrinsics.checkNotNullParameter(key, "key");
        throwIfNotConfigured();
        Path Path = PathsKt.Path(getRootPath(), key + ".bin");
        if (!FileSystemJvmKt.SystemFileSystem.exists(Path)) {
            ITracer.traceDebug$default(TracerKt.getTracerX(), "FileSystemCache file not found at path: " + Path, null, 2, null);
            return null;
        }
        ITracer.traceDebug$default(TracerKt.getTracerX(), "FileSystemCache getting file at path: " + Path, null, 2, null);
        Source sourceBuffered = CoreKt.buffered(FileSystemJvmKt.SystemFileSystem.source(Path));
        try {
            ByteString byteString = ByteStringsKt.readByteString(sourceBuffered);
            AutoCloseableKt.closeFinally(sourceBuffered, null);
            String strDecodeToString = ByteStringKt.decodeToString(byteString);
            Json.Companion companion = Json.INSTANCE;
            SerializersModule serializersModule = companion.getSerializersModule();
            Intrinsics.reifiedOperationMarker(6, "T?");
            MagicApiIntrinsics.voidMagicApiCall("kotlinx.serialization.serializer.withModule");
            return (T) companion.decodeFromString(SerializersKt.serializer(serializersModule, (KType) null), strDecodeToString);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AutoCloseableKt.closeFinally(sourceBuffered, th);
                throw th2;
            }
        }
    }

    public final void throwIfNotConfigured() throws CCCException {
        if (!get_isConfigured()) {
            throw new CCCException("FileSystemCache has not been configured.  Please invoke configure(path, name) before using this API", null, 2, null);
        }
    }
}
