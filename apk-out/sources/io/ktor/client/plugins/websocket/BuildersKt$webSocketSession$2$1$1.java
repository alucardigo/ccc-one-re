package io.ktor.client.plugins.websocket;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CompletableDeferred;

/* JADX INFO: compiled from: builders.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final class BuildersKt$webSocketSession$2$1$1 implements Function1<Throwable, Unit> {
    final /* synthetic */ CompletableDeferred<Unit> $sessionCompleted;

    BuildersKt$webSocketSession$2$1$1(CompletableDeferred<Unit> completableDeferred) {
        this.$sessionCompleted = completableDeferred;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
        invoke2(th);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Throwable th) {
        CompletableDeferred<Unit> completableDeferred = this.$sessionCompleted;
        if (th != null) {
            completableDeferred.completeExceptionally(th);
        } else {
            completableDeferred.complete(Unit.INSTANCE);
        }
    }
}
