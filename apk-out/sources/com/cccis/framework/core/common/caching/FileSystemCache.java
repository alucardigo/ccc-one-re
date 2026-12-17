package com.cccis.framework.core.common.caching;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.storage.StorageManager;
import android.os.storage.StorageVolume;
import androidx.camera.core.CameraInfo;
import com.cccis.framework.core.android.async.AsyncFuncExecutor;
import com.cccis.framework.core.android.tools.FileUtil;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.async.AsyncFunction;
import com.cccis.framework.core.common.exceptions.CCCException;
import com.cccis.framework.core.common.exceptions.CCCIOException;
import com.cccis.framework.core.common.exceptions.CCCJsonDeserializationException;
import com.cccis.framework.core.common.exceptions.FileSystemInitializationException;
import com.cccis.framework.core.common.io.Serializer;
import com.squareup.otto.Bus;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class FileSystemCache<T> implements IFileSystemCache<T> {
    protected File cacheDirectory;
    protected boolean cacheDirectoryReadable;
    protected boolean cacheDirectoryWriteable;
    protected File cacheHeaderDirectory;
    protected final Context context;
    private final boolean generateHeaders;
    protected boolean initialized;
    protected final String name;

    @Override // com.cccis.framework.core.common.caching.Cache
    public /* bridge */ /* synthetic */ Object get(Class cls, String str) {
        return get((Class<?>) cls, str);
    }

    protected FileSystemCache() {
        this.cacheDirectoryWriteable = false;
        this.cacheDirectoryReadable = false;
        this.initialized = false;
        this.name = "";
        this.generateHeaders = false;
        this.context = null;
    }

    public FileSystemCache(Context context) {
        this(context, Bus.DEFAULT_IDENTIFIER);
    }

    public FileSystemCache(Context context, String str) {
        this(context, str, false);
    }

    public FileSystemCache(Context context, String str, boolean z) {
        this.cacheDirectoryWriteable = false;
        this.cacheDirectoryReadable = false;
        this.initialized = false;
        this.name = str;
        this.context = context;
        this.generateHeaders = z;
        init();
    }

    @Override // com.cccis.framework.core.common.caching.IFileSystemCache
    public File getFileForKey(String str) {
        return new File(this.cacheDirectory, String.format("%s.bin", str));
    }

    @Override // com.cccis.framework.core.common.caching.Cache
    public boolean put(String str, T t) {
        if (!this.initialized) {
            return false;
        }
        String str2 = String.format("%s.bin", str);
        File file = new File(this.cacheDirectory, str2);
        Tracer.traceDebugC("Caching", String.format("new Cache File created for key: %s at %s", str, file.getAbsolutePath()), new Object[0]);
        if (putInternal(str, t, file)) {
            if (!this.generateHeaders) {
                return true;
            }
            File file2 = new File(this.cacheHeaderDirectory, str2);
            Tracer.traceDebugC("Caching", String.format("new CacheFileDescriptor file created for key: %s at %s", str, file2.getAbsolutePath()), new Object[0]);
            if (!putInternal(str, createCacheFileDescriptor(str), file2)) {
                Tracer.traceError(new CCCIOException(str2, String.format("Failed to save cache file descriptor for key: %s", str), null), "Unable to save cache file descriptor", new Object[0]);
            }
        } else {
            Tracer.traceDebugC("Caching", "Cache file not created for key: %s ", str);
        }
        return false;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    public T get(Class<?> cls, String str) {
        if (!this.initialized) {
            return null;
        }
        return getInternal(cls, str, new File(this.cacheDirectory, String.format("%s.bin", str)));
    }

    @Override // com.cccis.framework.core.common.caching.Cache
    public boolean remove(String str) {
        if (!this.initialized) {
            return false;
        }
        String str2 = String.format("%s.bin", str);
        if (!removeInternal(str, new File(this.cacheDirectory, str2))) {
            return false;
        }
        if (this.generateHeaders) {
            return removeInternal(str, new File(this.cacheHeaderDirectory, str2));
        }
        return true;
    }

    @Override // com.cccis.framework.core.common.caching.Cache
    public void clear() {
        if (this.initialized) {
            Tracer.traceInfo("cache directory deleted: " + this.cacheDirectory.delete(), new Object[0]);
            Tracer.traceInfo("cache header directory deleted: " + this.cacheHeaderDirectory.delete(), new Object[0]);
            createCacheDirectory();
            createCacheHeaderDirectory();
        }
    }

    @Override // com.cccis.framework.core.common.caching.IFileSystemCache
    public boolean tryInitialize() {
        try {
            init();
            return this.initialized;
        } catch (Exception e) {
            Tracer.traceError(e, "failed to initialize FileSystemCache", new Object[0]);
            return false;
        }
    }

    private FileSystemInitializationException createFileSystemInitializationEx(Exception exc) {
        String str;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        String string;
        File cacheDir = this.context.getCacheDir();
        File externalCacheDir = this.context.getExternalCacheDir();
        File filesDir = this.context.getFilesDir();
        long cacheQuotaForDir = getCacheQuotaForDir(cacheDir);
        long cacheSizeForDir = getCacheSizeForDir(cacheDir);
        long cacheQuotaForDir2 = getCacheQuotaForDir(externalCacheDir);
        long cacheSizeForDir2 = getCacheSizeForDir(externalCacheDir);
        StorageVolume primaryStorageVolume = getPrimaryStorageVolume();
        String string2 = CameraInfo.IMPLEMENTATION_TYPE_UNKNOWN;
        if (primaryStorageVolume == null) {
            str = CameraInfo.IMPLEMENTATION_TYPE_UNKNOWN;
            boolValueOf = null;
            boolValueOf2 = null;
        } else {
            String state = primaryStorageVolume.getState();
            boolValueOf2 = Boolean.valueOf(primaryStorageVolume.isEmulated());
            boolValueOf = Boolean.valueOf(primaryStorageVolume.isRemovable());
            str = state;
        }
        String str2 = this.name;
        String externalStorageState = Environment.getExternalStorageState();
        if (boolValueOf2 == null) {
            string = CameraInfo.IMPLEMENTATION_TYPE_UNKNOWN;
        } else {
            string = boolValueOf2.toString();
        }
        if (boolValueOf != null) {
            string2 = boolValueOf.toString();
        }
        return new FileSystemInitializationException(exc, str2, 0L, externalStorageState, cacheQuotaForDir, cacheQuotaForDir2, cacheSizeForDir, cacheSizeForDir2, str, string, string2, filesDir != null ? filesDir.getAbsolutePath() : null, cacheDir != null ? cacheDir.getAbsolutePath() : null, externalCacheDir != null ? externalCacheDir.getAbsolutePath() : null);
    }

    private StorageVolume getPrimaryStorageVolume() {
        return ((StorageManager) this.context.getSystemService("storage")).getPrimaryStorageVolume();
    }

    private long getCacheSizeForDir(File file) {
        if (file != null && Build.VERSION.SDK_INT >= 26) {
            try {
                StorageManager storageManager = (StorageManager) this.context.getSystemService("storage");
                return storageManager.getCacheSizeBytes(storageManager.getUuidForPath(file));
            } catch (Exception e) {
                Tracer.traceError(e, "Unable to get cache size for directory: %s", file.getAbsolutePath());
            }
        }
        return -1L;
    }

    private long getCacheQuotaForDir(File file) {
        if (file != null && Build.VERSION.SDK_INT >= 26) {
            try {
                StorageManager storageManager = (StorageManager) this.context.getSystemService("storage");
                return storageManager.getCacheQuotaBytes(storageManager.getUuidForPath(file));
            } catch (Exception e) {
                Tracer.traceError(e, "Unable to get cache quota for directory: %s", file.getAbsolutePath());
            }
        }
        return -1L;
    }

    private File getSharedCacheDirOrThrow() throws Exception {
        File externalCacheDir = this.context.getExternalCacheDir();
        if (externalCacheDir == null) {
            externalCacheDir = this.context.getExternalCacheDir();
        }
        if (externalCacheDir != null) {
            return externalCacheDir;
        }
        throw new IOException("Unable to get shared/external cache directory");
    }

    @Override // com.cccis.framework.core.common.caching.IFileSystemCache
    public void init() {
        File internalCacheDirOrThrow;
        Tracer.traceInfo("Initializing FileSystem Cache...", new Object[0]);
        String externalStorageState = Environment.getExternalStorageState();
        if ("mounted".equals(externalStorageState)) {
            this.cacheDirectoryWriteable = true;
            this.cacheDirectoryReadable = true;
        } else if ("mounted_ro".equals(externalStorageState)) {
            this.cacheDirectoryWriteable = false;
            this.cacheDirectoryReadable = true;
        } else {
            this.cacheDirectoryReadable = false;
            this.cacheDirectoryWriteable = false;
        }
        if (this.cacheDirectoryReadable && this.cacheDirectoryWriteable) {
            try {
                internalCacheDirOrThrow = getSharedCacheDirOrThrow();
            } catch (Exception e) {
                Tracer.traceWarning("Unable to get external cache directory.  Will attempt internal storage...", new Object[0]);
                try {
                    internalCacheDirOrThrow = getInternalCacheDirOrThrow();
                } catch (Exception unused) {
                    Tracer.traceError(createFileSystemInitializationEx(new CCCException("Failed to initialize FileSystemCache", e)), "Internal and External Cache directory could not be created", new Object[0]);
                    this.initialized = false;
                    return;
                }
            }
            this.cacheDirectory = new File(internalCacheDirOrThrow + "/" + this.name);
            this.cacheHeaderDirectory = new File(internalCacheDirOrThrow + "/" + this.name + "/header");
            createCacheDirectory();
            createCacheHeaderDirectory();
            Tracer.traceDebugC("Caching", String.format("CacheDirectory set to [%s] with Read/Write permissions.", this.cacheDirectory.getAbsolutePath()), new Object[0]);
            Tracer.traceDebugC("Caching", String.format("CacheHeaderDirectory set to [%s] with Read/Write permissions.", this.cacheHeaderDirectory.getAbsolutePath()), new Object[0]);
            this.initialized = true;
            return;
        }
        this.initialized = false;
        Tracer.traceDebugC("Caching", "Cache is disabled.  Media not readable or writable.", new Object[0]);
    }

    private File getInternalCacheDirOrThrow() throws IOException {
        File cacheDir = this.context.getCacheDir();
        if (cacheDir == null) {
            cacheDir = this.context.getCacheDir();
        }
        if (cacheDir != null) {
            return cacheDir;
        }
        throw new IOException("Unable to get internal cache directory");
    }

    @Override // com.cccis.framework.core.common.caching.IFileSystemCache
    public List<CacheFileDescriptor> getAllCacheFileDescriptors() throws Exception {
        if (!this.initialized) {
            return new ArrayList();
        }
        File[] fileArrListFiles = this.cacheHeaderDirectory.listFiles();
        ArrayList arrayList = new ArrayList();
        ArrayList<File> arrayList2 = new ArrayList();
        if (fileArrListFiles != null) {
            CCCJsonDeserializationException e = null;
            for (File file : fileArrListFiles) {
                try {
                    T fileDescriptor = getFileDescriptor(file.getName().replace(".bin", ""));
                    if (fileDescriptor == null) {
                        arrayList2.add(file);
                    } else if (fileDescriptor instanceof CacheFileDescriptor) {
                        arrayList.add((CacheFileDescriptor) fileDescriptor);
                    }
                } catch (CCCJsonDeserializationException e2) {
                    e = e2;
                    arrayList2.add(file);
                }
            }
            for (File file2 : arrayList2) {
                removeInternal(file2.getName().replace(".bin", ""), file2);
            }
            if (e != null) {
                throw new CCCException(String.format("One or more CacheFileDescriptors failed to deserialize.\nTotal of %d corrupt files removed from system", Integer.valueOf(arrayList2.size())), e);
            }
        }
        return arrayList;
    }

    @Override // com.cccis.framework.core.common.caching.IFileSystemCache
    public void putAsync(final String str, final T t, final AsyncFunction<Void, Void> asyncFunction, final AsyncFunction<Void, Void> asyncFunction2) {
        AsyncFuncExecutor.invoke(null, new AsyncFunction<Void, Void>() { // from class: com.cccis.framework.core.common.caching.FileSystemCache.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.cccis.framework.core.common.async.AsyncFunction
            public Void onExecute(Void r2) {
                FileSystemCache.this.put(str, t);
                return null;
            }

            @Override // com.cccis.framework.core.common.async.AsyncFunction
            public void onSuccess(Void r1) {
                AsyncFuncExecutor.invoke(null, asyncFunction);
            }

            @Override // com.cccis.framework.core.common.async.AsyncFunction
            public void onError(Throwable th) {
                AsyncFuncExecutor.invoke(null, asyncFunction2);
            }
        });
    }

    @Override // com.cccis.framework.core.common.caching.IFileSystemCache
    public void getAsync(final String str, final Class<?> cls, final AsyncFunction<T, Void> asyncFunction, final AsyncFunction<Void, Void> asyncFunction2) {
        AsyncFuncExecutor.invoke(null, new AsyncFunction<Void, T>() { // from class: com.cccis.framework.core.common.caching.FileSystemCache.2
            T returnValue;

            @Override // com.cccis.framework.core.common.async.AsyncFunction
            public T onExecute(Void r3) {
                T t = (T) FileSystemCache.this.get(cls, str);
                this.returnValue = t;
                return t;
            }

            @Override // com.cccis.framework.core.common.async.AsyncFunction
            public void onSuccess(T t) {
                AsyncFuncExecutor.invoke(this.returnValue, asyncFunction);
            }

            @Override // com.cccis.framework.core.common.async.AsyncFunction
            public void onError(Throwable th) {
                AsyncFuncExecutor.invoke(null, asyncFunction2);
            }
        });
    }

    @Override // com.cccis.framework.core.common.caching.Cache
    public List<File> getAllFiles() {
        if (!this.initialized) {
            return new ArrayList();
        }
        File[] fileArrListFiles = this.cacheDirectory.listFiles();
        if (fileArrListFiles != null && fileArrListFiles.length > 0) {
            ArrayList arrayList = new ArrayList(fileArrListFiles.length);
            Collections.addAll(arrayList, fileArrListFiles);
            return arrayList;
        }
        return new ArrayList(0);
    }

    protected CacheFileDescriptor createCacheFileDescriptor(String str) {
        return new CacheFileDescriptor(str);
    }

    private boolean removeInternal(String str, File file) {
        Tracer.traceDebugC("Caching", String.format("removeItem for key: %s", str), new Object[0]);
        boolean zDelete = file.exists() ? file.delete() : false;
        Tracer.traceDebugC("Caching", String.format("File [%s] was %s", file.getAbsolutePath(), zDelete ? "deleted successfully." : "not deleted."), new Object[0]);
        return zDelete;
    }

    private boolean putInternal(String str, Object obj, File file) {
        Tracer.traceDebugC("Caching", String.format("put for key: %s", str), new Object[0]);
        FileUtil.ensureDirectoryExists(file);
        if (obj instanceof byte[]) {
            return Serializer.serializeByteArray((byte[]) obj, file.getAbsolutePath());
        }
        return Serializer.serializeObject(obj, file.getAbsolutePath());
    }

    private T getFileDescriptor(String str) {
        if (!this.initialized) {
            return null;
        }
        return getInternal(CacheFileDescriptor.class, str, new File(this.cacheHeaderDirectory, String.format("%s.bin", str)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <T> T getInternal(Class<?> cls, String str, File file) {
        T t;
        Tracer.traceInfo(String.format("getItem for key: %s", str), new Object[0]);
        if (!file.exists()) {
            Tracer.traceWarning("file doesn't exist '%s'", file.getAbsolutePath());
            return null;
        }
        if (cls == byte[].class) {
            t = (T) Serializer.deserializeByteArray(file.getAbsolutePath());
        } else {
            t = (T) Serializer.deserializeObject(file.getAbsolutePath(), cls);
        }
        if (t != null) {
            Tracer.traceInfo(String.format("cache file retrieved for key: %s at %s", str, file.getAbsolutePath()), new Object[0]);
        }
        return t;
    }

    protected void createCacheHeaderDirectory() {
        File file = this.cacheHeaderDirectory;
        if (file == null || file.exists()) {
            return;
        }
        this.cacheHeaderDirectory.mkdirs();
        Tracer.traceDebugC("Caching", String.format("created new cache header directory : %s", this.cacheHeaderDirectory.toString()), new Object[0]);
    }

    protected void createCacheDirectory() {
        File file = this.cacheDirectory;
        if (file == null || file.exists()) {
            return;
        }
        this.cacheDirectory.mkdirs();
        Tracer.traceDebugC("Caching", String.format("created new cache directory : %s", this.cacheDirectory.toString()), new Object[0]);
    }

    @Override // com.cccis.framework.core.common.caching.IFileSystemCache
    public boolean isInitialized() {
        return this.initialized;
    }
}
