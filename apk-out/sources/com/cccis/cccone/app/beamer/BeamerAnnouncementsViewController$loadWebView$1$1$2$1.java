package com.cccis.cccone.app.beamer;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BeamerAnnouncementsViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final /* synthetic */ class BeamerAnnouncementsViewController$loadWebView$1$1$2$1 extends FunctionReferenceImpl implements Function1<Exception, Unit> {
    BeamerAnnouncementsViewController$loadWebView$1$1$2$1(Object obj) {
        super(1, obj, BeamerAnnouncementsViewController.class, "handleWebError", "handleWebError(Ljava/lang/Exception;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Exception exc) {
        invoke2(exc);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Exception p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((BeamerAnnouncementsViewController) this.receiver).handleWebError(p0);
    }
}
