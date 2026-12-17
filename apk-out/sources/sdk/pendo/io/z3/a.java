package sdk.pendo.io.z3;

import java.util.concurrent.atomic.AtomicReference;
import sdk.pendo.io.t3.f;

/* JADX INFO: loaded from: classes10.dex */
public final class a<T> implements f<T> {
    private final AtomicReference<C0431a<T>> a = new AtomicReference<>();
    private final AtomicReference<C0431a<T>> b = new AtomicReference<>();

    /* JADX INFO: renamed from: sdk.pendo.io.z3.a$a, reason: collision with other inner class name */
    static final class C0431a<E> extends AtomicReference<C0431a<E>> {
        private E a;

        C0431a() {
        }

        C0431a(E e) {
            a(e);
        }

        public E a() {
            E eB = b();
            a((Object) null);
            return eB;
        }

        public E b() {
            return this.a;
        }

        public C0431a<E> c() {
            return get();
        }

        public void a(C0431a<E> c0431a) {
            lazySet(c0431a);
        }

        public void a(E e) {
            this.a = e;
        }
    }

    public a() {
        C0431a<T> c0431a = new C0431a<>();
        a(c0431a);
        b(c0431a);
    }

    C0431a<T> a() {
        return this.b.get();
    }

    C0431a<T> b() {
        return this.b.get();
    }

    C0431a<T> c() {
        return this.a.get();
    }

    @Override // sdk.pendo.io.t3.g
    public void clear() {
        while (poll() != null && !isEmpty()) {
        }
    }

    @Override // sdk.pendo.io.t3.g
    public boolean isEmpty() {
        return b() == c();
    }

    @Override // sdk.pendo.io.t3.g
    public boolean offer(T t) {
        if (t == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        C0431a<T> c0431a = new C0431a<>(t);
        b(c0431a).a(c0431a);
        return true;
    }

    @Override // sdk.pendo.io.t3.f, sdk.pendo.io.t3.g
    public T poll() {
        C0431a<T> c0431aA = a();
        C0431a<T> c0431aC = c0431aA.c();
        if (c0431aC == null) {
            if (c0431aA == c()) {
                return null;
            }
            do {
                c0431aC = c0431aA.c();
            } while (c0431aC == null);
        }
        T tA = c0431aC.a();
        a(c0431aC);
        return tA;
    }

    void a(C0431a<T> c0431a) {
        this.b.lazySet(c0431a);
    }

    C0431a<T> b(C0431a<T> c0431a) {
        return this.a.getAndSet(c0431a);
    }
}
