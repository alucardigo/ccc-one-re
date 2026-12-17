package com.cccis.cccone.services.sso;

import android.content.Context;
import com.okta.authfoundation.credential.Token;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: IOktaService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006H¦@¢\u0006\u0002\u0010\u0007J\u000e\u0010\b\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0007J\u000e\u0010\t\u001a\u00020\nH¦@¢\u0006\u0002\u0010\u0007J\u0016\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\rH¦@¢\u0006\u0002\u0010\u000eJ\u0016\u0010\u000f\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH¦@¢\u0006\u0002\u0010\u000eJ\u000e\u0010\u0010\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\u0007J\u000e\u0010\u0011\u001a\u00020\nH¦@¢\u0006\u0002\u0010\u0007R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/services/sso/IOktaService;", "", "isSSOEnabled", "", "()Z", "getCachedTokenAsync", "Lcom/okta/authfoundation/credential/Token;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isTokenExpiredAsync", "initializeAsync", "", "startSigninFlowAsync", "context", "Landroid/content/Context;", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signoutAsync", "refreshTokenAsync", "clearAsync", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IOktaService {
    Object clearAsync(Continuation<? super Unit> continuation);

    Object getCachedTokenAsync(Continuation<? super Token> continuation);

    Object initializeAsync(Continuation<? super Unit> continuation);

    boolean isSSOEnabled();

    Object isTokenExpiredAsync(Continuation<? super Boolean> continuation);

    Object refreshTokenAsync(Continuation<? super Token> continuation);

    Object signoutAsync(Context context, Continuation<? super Boolean> continuation);

    Object startSigninFlowAsync(Context context, Continuation<? super Token> continuation);
}
