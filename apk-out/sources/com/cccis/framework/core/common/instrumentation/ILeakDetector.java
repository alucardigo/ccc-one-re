package com.cccis.framework.core.common.instrumentation;

import kotlin.Metadata;

/* JADX INFO: compiled from: ILeakDetector.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/cccis/framework/core/common/instrumentation/ILeakDetector;", "", "expectWeaklyReachable", "watchedObject", "description", "", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ILeakDetector {
    ILeakDetector expectWeaklyReachable(Object watchedObject, String description);
}
