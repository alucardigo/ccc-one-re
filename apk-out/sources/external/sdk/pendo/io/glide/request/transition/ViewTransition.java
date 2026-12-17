package external.sdk.pendo.io.glide.request.transition;

import android.content.Context;
import android.view.View;
import android.view.animation.Animation;

/* JADX INFO: loaded from: classes9.dex */
public class ViewTransition<R> implements external.sdk.pendo.io.glide.request.transition.a<R> {
    private final a viewTransitionAnimationFactory;

    interface a {
        Animation a(Context context);
    }

    ViewTransition(a aVar) {
        this.viewTransitionAnimationFactory = aVar;
    }

    @Override // external.sdk.pendo.io.glide.request.transition.a
    public boolean transition(R r, external.sdk.pendo.io.glide.request.transition.a.InterfaceC0207a interfaceC0207a) {
        View view = interfaceC0207a.getView();
        if (view == null) {
            return false;
        }
        view.clearAnimation();
        view.startAnimation(this.viewTransitionAnimationFactory.a(view.getContext()));
        return false;
    }
}
