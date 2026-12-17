package com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common;

import android.widget.TextView;
import androidx.compose.runtime.ComposerKt;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.ui.CloudImageView;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SopItemBaseFragments.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemDetailBaseFragment$updateThumbnail$1$1", f = "SopItemBaseFragments.kt", i = {}, l = {201}, m = "invokeSuspend", n = {}, nl = {ComposerKt.compositionLocalMapKey}, s = {}, v = 2)
final class SopItemDetailBaseFragment$updateThumbnail$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ TextView $addPhoto;
    final /* synthetic */ String $guid;
    final /* synthetic */ CloudImageView $image;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SopItemDetailBaseFragment$updateThumbnail$1$1(CloudImageView cloudImageView, TextView textView, String str, Continuation<? super SopItemDetailBaseFragment$updateThumbnail$1$1> continuation) {
        super(2, continuation);
        this.$image = cloudImageView;
        this.$addPhoto = textView;
        this.$guid = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SopItemDetailBaseFragment$updateThumbnail$1$1(this.$image, this.$addPhoto, this.$guid, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SopItemDetailBaseFragment$updateThumbnail$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (this.$image.beginDownloadAsync(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.$addPhoto.setVisibility(8);
        } catch (Exception e) {
            Tracer.traceError(e, "Failed to download Checklist photo by guid: " + this.$guid, new Object[0]);
        }
        return Unit.INSTANCE;
    }
}
