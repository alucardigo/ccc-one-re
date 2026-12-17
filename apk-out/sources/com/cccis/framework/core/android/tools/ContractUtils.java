package com.cccis.framework.core.android.tools;

import com.cccis.framework.core.common.objectmodel.Function;

/* JADX INFO: loaded from: classes7.dex */
public final class ContractUtils {
    public static final <T> T requireNotNull(T t) {
        return (T) requireNotNull(t, "value cannot be null");
    }

    public static final <T> T requireNotNull(T t, String str) {
        if (t != null) {
            return t;
        }
        throw new AssertionError(str);
    }

    public static <T> T requireNotNull(T t, Function<String> function) {
        String message;
        if (t != null) {
            return t;
        }
        try {
            message = function.invoke();
        } catch (Exception e) {
            message = e.getMessage();
        }
        throw new AssertionError(message);
    }

    public static void require(boolean z, String str) {
        if (!z) {
            throw new AssertionError(str);
        }
    }

    public static void require(boolean z) {
        require(z, "assertion failed");
    }

    public static void requireFalse(boolean z, String str) {
        require(!z, str);
    }

    public static void requireFalse(boolean z) {
        requireFalse(z, "assertion failed");
    }
}
