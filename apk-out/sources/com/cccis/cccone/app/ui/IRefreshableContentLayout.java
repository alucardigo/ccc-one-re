package com.cccis.cccone.app.ui;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: IRefreshableContentLayout.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/app/ui/IRefreshableContentLayout;", "", "refreshContentAsync", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRefreshableContentList", "", "Lcom/cccis/cccone/app/ui/IRefreshableContent;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IRefreshableContentLayout {
    List<IRefreshableContent<?>> getRefreshableContentList();

    Object refreshContentAsync(Continuation<? super Unit> continuation);
}
