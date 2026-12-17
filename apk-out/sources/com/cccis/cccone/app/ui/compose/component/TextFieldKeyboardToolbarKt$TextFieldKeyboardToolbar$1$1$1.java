package com.cccis.cccone.app.ui.compose.component;

import androidx.compose.foundation.relocation.BringIntoViewRequester;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: TextFieldKeyboardToolbar.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.app.ui.compose.component.TextFieldKeyboardToolbarKt$TextFieldKeyboardToolbar$1$1$1", f = "TextFieldKeyboardToolbar.kt", i = {}, l = {55, 56}, m = "invokeSuspend", n = {}, nl = {56, 57}, s = {}, v = 2)
final class TextFieldKeyboardToolbarKt$TextFieldKeyboardToolbar$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ BringIntoViewRequester $bringIntoViewRequester;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TextFieldKeyboardToolbarKt$TextFieldKeyboardToolbar$1$1$1(BringIntoViewRequester bringIntoViewRequester, Continuation<? super TextFieldKeyboardToolbarKt$TextFieldKeyboardToolbar$1$1$1> continuation) {
        super(2, continuation);
        this.$bringIntoViewRequester = bringIntoViewRequester;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TextFieldKeyboardToolbarKt$TextFieldKeyboardToolbar$1$1$1(this.$bringIntoViewRequester, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TextFieldKeyboardToolbarKt$TextFieldKeyboardToolbar$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x003b, code lost:
    
        if (androidx.compose.foundation.relocation.BringIntoViewRequester.bringIntoView$default(r6.$bringIntoViewRequester, null, r6, 1, null) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r7)
            goto L3e
        L12:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1a:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L2f
        L1e:
            kotlin.ResultKt.throwOnFailure(r7)
            r7 = r6
            kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
            r6.label = r3
            r4 = 200(0xc8, double:9.9E-322)
            java.lang.Object r7 = kotlinx.coroutines.DelayKt.delay(r4, r7)
            if (r7 != r0) goto L2f
            goto L3d
        L2f:
            androidx.compose.foundation.relocation.BringIntoViewRequester r7 = r6.$bringIntoViewRequester
            r1 = r6
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r6.label = r2
            r6 = 0
            java.lang.Object r6 = androidx.compose.foundation.relocation.BringIntoViewRequester.bringIntoView$default(r7, r6, r1, r3, r6)
            if (r6 != r0) goto L3e
        L3d:
            return r0
        L3e:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.app.ui.compose.component.TextFieldKeyboardToolbarKt$TextFieldKeyboardToolbar$1$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
