package com.cccis.cccone.services.applicationMigration.steps;

import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.exceptions.CCCIOException;
import com.cccis.framework.core.common.exceptions.CCCJsonDeserializationException;
import com.cccis.framework.core.common.io.IOUtil;
import com.cccis.framework.core.common.serialization.JsonSerializer;
import com.google.gson.JsonSyntaxException;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InvalidClassException;
import java.io.Serializable;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MigrateBackgroundTaskStepController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/cccis/cccone/services/applicationMigration/steps/CustomSerializer;", "", "<init>", "()V", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CustomSerializer {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: MigrateBackgroundTaskStepController.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u0004\u001a\u0004\u0018\u0001H\u0005\"\u0004\b\u0000\u0010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00050\t¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/cccis/cccone/services/applicationMigration/steps/CustomSerializer$Companion;", "", "<init>", "()V", "deserializeObject", "T", "fileName", "", "type", "Ljava/lang/Class;", "(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final <T> T deserializeObject(String fileName, Class<T> type) {
            Intrinsics.checkNotNullParameter(fileName, "fileName");
            Intrinsics.checkNotNullParameter(type, "type");
            T t = null;
            try {
                Tracer.traceDebugC("Serialization", "deserializing object from " + fileName, new Object[0]);
                File file = new File(fileName);
                if (!file.exists()) {
                    return null;
                }
                Class<?> componentType = type.isArray() ? type.getComponentType() : null;
                if (!Collection.class.isAssignableFrom(type) && !Serializable.class.isAssignableFrom(type) && (componentType == null || !Serializable.class.isAssignableFrom(componentType))) {
                    if (String.class.isAssignableFrom(type) || (componentType != null && String.class.isAssignableFrom(componentType))) {
                        FileInputStream fileInputStream = new FileInputStream(fileName);
                        try {
                            CustomObjectInputStream customObjectInputStream = new CustomObjectInputStream(fileInputStream);
                            try {
                                String utf = customObjectInputStream.readUTF();
                                try {
                                    Unit unit = Unit.INSTANCE;
                                    try {
                                        CloseableKt.closeFinally(customObjectInputStream, null);
                                        Unit unit2 = Unit.INSTANCE;
                                        try {
                                            CloseableKt.closeFinally(fileInputStream, null);
                                            t = (T) utf;
                                        } catch (InvalidClassException e) {
                                            e = e;
                                            t = (T) utf;
                                            Tracer.traceError(e, "deserialize failed (InvalidClassException): " + e.getMessage(), new Object[0]);
                                            return t;
                                        } catch (IOException e2) {
                                            e = e2;
                                            t = (T) utf;
                                            Tracer.traceError(new CCCIOException(fileName, "deserialize failed (IOException) for type: " + type, e), "Deserialization", new Object[0]);
                                            return t;
                                        } catch (ClassNotFoundException e3) {
                                            e = e3;
                                            t = (T) utf;
                                            Tracer.traceError(e, "deserialize failed (ClassNotFoundException) for type: " + type, new Object[0]);
                                            return t;
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        try {
                                            throw th;
                                        } catch (Throwable th2) {
                                            CloseableKt.closeFinally(fileInputStream, th);
                                            throw th2;
                                        }
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    try {
                                        throw th;
                                    } catch (Throwable th4) {
                                        CloseableKt.closeFinally(customObjectInputStream, th);
                                        throw th4;
                                    }
                                }
                            } catch (Throwable th5) {
                                th = th5;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            throw th;
                        }
                    } else {
                        String fileAsString = IOUtil.readFileAsString(file);
                        if (fileAsString != null && fileAsString.length() != 0) {
                            try {
                                t = (T) new JsonSerializer().deserialize(fileAsString, (Class) type);
                            } catch (JsonSyntaxException e4) {
                                throw new CCCJsonDeserializationException(fileAsString, type, e4);
                            }
                        }
                    }
                    if (t != null) {
                        Tracer.traceDebugC("Serialization", "successfully deserialize object of type: " + t.getClass().getName() + " from" + fileName, new Object[0]);
                    }
                    return t;
                }
                FileInputStream fileInputStream2 = new FileInputStream(fileName);
                try {
                    CustomObjectInputStream customObjectInputStream2 = new CustomObjectInputStream(fileInputStream2);
                    try {
                        T t2 = (T) customObjectInputStream2.readObject();
                        CloseableKt.closeFinally(customObjectInputStream2, null);
                        CloseableKt.closeFinally(fileInputStream2, null);
                        return t2;
                    } catch (Throwable th7) {
                        try {
                            throw th7;
                        } catch (Throwable th8) {
                            CloseableKt.closeFinally(customObjectInputStream2, th7);
                            throw th8;
                        }
                    }
                } catch (Throwable th9) {
                    try {
                        throw th9;
                    } catch (Throwable th10) {
                        CloseableKt.closeFinally(fileInputStream2, th9);
                        throw th10;
                    }
                }
            } catch (InvalidClassException e5) {
                e = e5;
            } catch (IOException e6) {
                e = e6;
            } catch (ClassNotFoundException e7) {
                e = e7;
            }
        }
    }
}
