package com.cccis.framework.core.common.io;

import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.exceptions.CCCIOException;
import com.cccis.framework.core.common.exceptions.CCCJsonDeserializationException;
import com.cccis.framework.core.common.serialization.JsonSerializer;
import com.google.gson.JsonSyntaxException;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InvalidClassException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Collection;

/* JADX INFO: loaded from: classes7.dex */
public final class Serializer {
    public static boolean serializeByteArray(byte[] bArr, String str) {
        if (bArr != null) {
            try {
                if (bArr.length != 0) {
                    Tracer.traceDebugC("Serialization", "serializing byte array to " + str, new Object[0]);
                    FileOutputStream fileOutputStream = new FileOutputStream(str);
                    try {
                        fileOutputStream.write(bArr, 0, bArr.length);
                        fileOutputStream.close();
                        Tracer.traceDebugC("Serialization", "successfully serialized byte array to " + str, new Object[0]);
                        return true;
                    } catch (Throwable th) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
            } catch (IOException e) {
                Tracer.traceError(new CCCIOException(str, "Failed to serializeByteArray", e), "Serialization", new Object[0]);
                return false;
            }
        }
        Tracer.traceDebugC("Serialization", "not serializing '%s' because it has 0 bytes." + str, new Object[0]);
        return false;
    }

    public static boolean serializeObject(Object obj, String str) {
        try {
            Tracer.traceDebugC("Serialization", "serializing object of type: " + obj.getClass().getName() + " to " + str, new Object[0]);
            if (obj instanceof Serializable) {
                IOUtil.writeObjectGraphToFile(obj, str);
            } else if (obj instanceof String) {
                IOUtil.writeStringToFile((String) obj, str);
            } else {
                IOUtil.writeStringToFile(new JsonSerializer().serialize(obj), str);
            }
            Tracer.traceDebugC("Serialization", "successfully serialized object of type: " + obj.getClass().getName() + " to " + str, new Object[0]);
            return true;
        } catch (IOException e) {
            Tracer.traceError(new CCCIOException(str, "Failed to serializeObject", e), "Serialization", new Object[0]);
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0067 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r5v6 */
    public static byte[] deserializeByteArray(String str) throws Throwable {
        byte[] bArr;
        ?? r5 = 0;
        byte[] bytesFromStream = null;
        FileInputStream fileInputStream = null;
        try {
            try {
                Tracer.traceDebugC("Serialization", "deserializing object from " + str, new Object[0]);
                if (!new File(str).exists()) {
                    return null;
                }
                FileInputStream fileInputStream2 = new FileInputStream(str);
                try {
                    bytesFromStream = IOUtil.getBytesFromStream(fileInputStream2);
                    Tracer.traceDebugC("Serialization", "successfully deserialize byte array from " + str, new Object[0]);
                    try {
                        fileInputStream2.close();
                        r5 = bytesFromStream;
                    } catch (IOException e) {
                        Tracer.traceError(e, "deserializeObject", new Object[0]);
                        r5 = bytesFromStream;
                    }
                } catch (IOException e2) {
                    e = e2;
                    bArr = bytesFromStream;
                    fileInputStream = fileInputStream2;
                    Tracer.traceError(new CCCIOException(str, "Failed to deserializeByteArray", e), "Deserialization", new Object[0]);
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException e3) {
                            Tracer.traceError(e3, "deserializeObject", new Object[0]);
                        }
                    }
                    r5 = bArr;
                } catch (Throwable th) {
                    th = th;
                    r5 = fileInputStream2;
                    if (r5 != 0) {
                        try {
                            r5.close();
                        } catch (IOException e4) {
                            Tracer.traceError(e4, "deserializeObject", new Object[0]);
                        }
                    }
                    throw th;
                }
                return r5;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e5) {
            e = e5;
            bArr = null;
        }
        Tracer.traceError(new CCCIOException(str, "Failed to deserializeByteArray", e), "Deserialization", new Object[0]);
        if (fileInputStream != null) {
            fileInputStream.close();
        }
        r5 = bArr;
        return r5;
    }

    public static <T> T deserializeObject(String str, Class<T> cls) {
        return (T) deserializeObject(str, cls, true);
    }

    public static <T> T deserializeObject(String str, Class<T> cls, Boolean bool) {
        T t = (T) null;
        try {
            Tracer.traceDebugC("Serialization", "deserializing object from " + str, new Object[0]);
            File file = new File(str);
            if (file.exists() && file.length() != 0) {
                Class<?> componentType = cls.isArray() ? cls.getComponentType() : null;
                if (!Collection.class.isAssignableFrom(cls) && !Serializable.class.isAssignableFrom(cls) && (componentType == null || !Serializable.class.isAssignableFrom(componentType))) {
                    if (String.class.isAssignableFrom(cls) || (componentType != null && String.class.isAssignableFrom(componentType))) {
                        FileInputStream fileInputStream = new FileInputStream(str);
                        try {
                            ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);
                            try {
                                t = (T) objectInputStream.readUTF();
                                objectInputStream.close();
                                fileInputStream.close();
                            } catch (Throwable th) {
                                try {
                                    objectInputStream.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            try {
                                fileInputStream.close();
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                            }
                            throw th3;
                        }
                    } else {
                        String fileAsString = IOUtil.readFileAsString(file);
                        if (fileAsString != null && !fileAsString.isEmpty()) {
                            try {
                                t = (T) new JsonSerializer().deserialize(fileAsString, (Class) cls);
                            } catch (JsonSyntaxException e) {
                                throw new CCCJsonDeserializationException(fileAsString, cls, e);
                            }
                        }
                    }
                    if (t != null) {
                        Tracer.traceDebugC("Serialization", "successfully deserialize object of type: " + t.getClass().getName() + " from" + str, new Object[0]);
                    }
                    return t;
                }
                FileInputStream fileInputStream2 = new FileInputStream(str);
                try {
                    ObjectInputStream objectInputStream2 = new ObjectInputStream(fileInputStream2);
                    try {
                        T t2 = (T) objectInputStream2.readObject();
                        objectInputStream2.close();
                        fileInputStream2.close();
                        return t2;
                    } catch (Throwable th5) {
                        try {
                            objectInputStream2.close();
                        } catch (Throwable th6) {
                            th5.addSuppressed(th6);
                        }
                        throw th5;
                    }
                } catch (Throwable th7) {
                    try {
                        fileInputStream2.close();
                    } catch (Throwable th8) {
                        th7.addSuppressed(th8);
                    }
                    throw th7;
                }
            }
            return null;
        } catch (EOFException e2) {
            if (bool.booleanValue()) {
                trySleep(500L);
                return (T) deserializeObject(str, cls, false);
            }
            Tracer.traceError(new CCCIOException(str, "deserialize failed (IOException) for type: " + cls + ", retry: " + bool, e2), "Deserialization", new Object[0]);
            return null;
        } catch (InvalidClassException e3) {
            Tracer.traceWarning("deserialize failed (InvalidClassException): " + e3.getMessage(), new Object[0]);
            return null;
        } catch (IOException e4) {
            Tracer.traceError(new CCCIOException(str, "deserialize failed (IOException) for type: " + cls + ", retry: " + bool, e4), "Deserialization", new Object[0]);
            return null;
        } catch (ClassNotFoundException e5) {
            Tracer.traceError(e5, "deserialize failed (ClassNotFoundException) for type: " + cls, new Object[0]);
            return null;
        }
    }

    private static void trySleep(long j) {
        try {
            Thread.sleep(j);
        } catch (InterruptedException unused) {
        }
    }
}
