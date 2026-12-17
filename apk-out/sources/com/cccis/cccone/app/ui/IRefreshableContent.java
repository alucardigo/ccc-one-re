package com.cccis.cccone.app.ui;

import kotlin.Metadata;
import kotlinx.coroutines.Deferred;

/* JADX INFO: compiled from: IRefreshableContent.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0010\u0010\u0003\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0004H&¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/app/ui/IRefreshableContent;", "T", "", "getRefreshTaskAsync", "Lkotlinx/coroutines/Deferred;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IRefreshableContent<T> {
    Deferred<T> getRefreshTaskAsync();
}
