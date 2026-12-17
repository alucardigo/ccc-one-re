package com.cccis.cccone.views.myPay.web.checkIntro;

import android.net.Uri;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: CheckIntroView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH¦@¢\u0006\u0002\u0010\tJ\b\u0010\n\u001a\u00020\u0003H&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/myPay/web/checkIntro/CheckWebViewDelegate;", "", "onClosed", "", "onInfoClicked", "onPromptForFolder", "Landroid/net/Uri;", "proposedFileName", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "navigateToMyAccount", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface CheckWebViewDelegate {
    void navigateToMyAccount();

    void onClosed();

    void onInfoClicked();

    Object onPromptForFolder(String str, Continuation<? super Uri> continuation);
}
