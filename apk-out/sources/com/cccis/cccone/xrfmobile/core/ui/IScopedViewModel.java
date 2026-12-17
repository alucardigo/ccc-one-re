package com.cccis.cccone.xrfmobile.core.ui;

import com.google.firebase.remoteconfig.RemoteConfigComponent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.koin.core.Koin;
import org.koin.core.component.KoinScopeComponent;

/* JADX INFO: compiled from: IScopedViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0003H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/xrfmobile/core/ui/IScopedViewModel;", "Lorg/koin/core/component/KoinScopeComponent;", RemoteConfigComponent.ACTIVATE_FILE_NAME, "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deactivate", "core"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IScopedViewModel extends KoinScopeComponent {
    Object activate(Continuation<? super Unit> continuation);

    void deactivate();

    /* JADX INFO: compiled from: IScopedViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static Koin getKoin(IScopedViewModel iScopedViewModel) {
            return IScopedViewModel.super.getKoin();
        }
    }
}
