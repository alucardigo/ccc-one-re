package com.cccis.framework.core.android.tasks;

import com.cccis.framework.core.common.exceptions.CCCException;

/* JADX INFO: loaded from: classes7.dex */
public class BackgroundTaskRetryExceededException extends CCCException {
    public BackgroundTaskRetryExceededException(String str) {
        super(str);
    }

    public BackgroundTaskRetryExceededException(String str, Throwable th) {
        super(str, th);
    }
}
