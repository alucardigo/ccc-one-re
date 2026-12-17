package external.sdk.pendo.io.glide.request.transition;

import android.view.View;

/* JADX INFO: loaded from: classes9.dex */
public class ViewPropertyTransition<R> implements a<R> {
    private final Animator animator;

    public interface Animator {
        void a(View view);
    }

    public ViewPropertyTransition(Animator animator) {
        this.animator = animator;
    }

    @Override // external.sdk.pendo.io.glide.request.transition.a
    public boolean transition(R r, a.InterfaceC0207a interfaceC0207a) {
        if (interfaceC0207a.getView() == null) {
            return false;
        }
        this.animator.a(interfaceC0207a.getView());
        return false;
    }
}
