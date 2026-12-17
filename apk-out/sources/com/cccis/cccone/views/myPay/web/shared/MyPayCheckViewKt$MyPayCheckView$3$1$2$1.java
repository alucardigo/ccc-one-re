package com.cccis.cccone.views.myPay.web.shared;

import android.net.Uri;
import com.cccis.cccone.views.myPay.web.checkIntro.CheckWebViewDelegate;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: MyPayCheckView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Landroid/net/Uri;", "proposedFileName", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.myPay.web.shared.MyPayCheckViewKt$MyPayCheckView$3$1$2$1", f = "MyPayCheckView.kt", i = {0}, l = {120}, m = "invokeSuspend", n = {"proposedFileName"}, nl = {-1}, s = {"L$0"}, v = 2)
final class MyPayCheckViewKt$MyPayCheckView$3$1$2$1 extends SuspendLambda implements Function2<String, Continuation<? super Uri>, Object> {
    final /* synthetic */ CheckWebViewDelegate $delegate;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MyPayCheckViewKt$MyPayCheckView$3$1$2$1(CheckWebViewDelegate checkWebViewDelegate, Continuation<? super MyPayCheckViewKt$MyPayCheckView$3$1$2$1> continuation) {
        super(2, continuation);
        this.$delegate = checkWebViewDelegate;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MyPayCheckViewKt$MyPayCheckView$3$1$2$1 myPayCheckViewKt$MyPayCheckView$3$1$2$1 = new MyPayCheckViewKt$MyPayCheckView$3$1$2$1(this.$delegate, continuation);
        myPayCheckViewKt$MyPayCheckView$3$1$2$1.L$0 = obj;
        return myPayCheckViewKt$MyPayCheckView$3$1$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(String str, Continuation<? super Uri> continuation) {
        return ((MyPayCheckViewKt$MyPayCheckView$3$1$2$1) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str = (String) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        this.L$0 = SpillingKt.nullOutSpilledVariable(str);
        this.label = 1;
        Object objOnPromptForFolder = this.$delegate.onPromptForFolder(str, this);
        return objOnPromptForFolder == coroutine_suspended ? coroutine_suspended : objOnPromptForFolder;
    }
}
