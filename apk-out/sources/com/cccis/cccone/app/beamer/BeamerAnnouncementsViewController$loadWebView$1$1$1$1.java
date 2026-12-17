package com.cccis.cccone.app.beamer;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: BeamerAnnouncementsViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final /* synthetic */ class BeamerAnnouncementsViewController$loadWebView$1$1$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    BeamerAnnouncementsViewController$loadWebView$1$1$1$1(Object obj) {
        super(0, obj, BeamerAnnouncementsViewController.class, "closeIconHandler", "closeIconHandler()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((BeamerAnnouncementsViewController) this.receiver).closeIconHandler();
    }
}
