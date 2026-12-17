package sdk.pendo.io.j4;

import androidx.compose.animation.core.MutatorMutex$$ExternalSyntheticBackportWithForwarding0;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import sdk.pendo.io.d4.g;
import sdk.pendo.io.d4.i;
import sdk.pendo.io.k3.o;

/* JADX INFO: loaded from: classes10.dex */
public final class a<T> extends d<T> {
    private static final Object[] h = new Object[0];
    static final C0288a[] i = new C0288a[0];
    static final C0288a[] j = new C0288a[0];
    final AtomicReference<Object> a;
    final AtomicReference<C0288a<T>[]> b;
    final ReadWriteLock c;
    final Lock d;
    final Lock e;
    final AtomicReference<Throwable> f;
    long g;

    /* JADX INFO: renamed from: sdk.pendo.io.j4.a$a, reason: collision with other inner class name */
    static final class C0288a<T> implements sdk.pendo.io.o3.b, sdk.pendo.io.d4.a.InterfaceC0256a<Object> {
        final o<? super T> a;
        final a<T> b;
        boolean c;
        boolean d;
        sdk.pendo.io.d4.a<Object> e;
        boolean f;
        volatile boolean g;
        long h;

        C0288a(o<? super T> oVar, a<T> aVar) {
            this.a = oVar;
            this.b = aVar;
        }

        void a() {
            if (this.g) {
                return;
            }
            synchronized (this) {
                if (!this.g && !this.c) {
                    a<T> aVar = this.b;
                    Lock lock = aVar.d;
                    lock.lock();
                    this.h = aVar.g;
                    Object obj = aVar.a.get();
                    lock.unlock();
                    this.d = obj != null;
                    this.c = true;
                    if (obj == null || test(obj)) {
                        return;
                    }
                    b();
                }
            }
        }

        void b() {
            sdk.pendo.io.d4.a<Object> aVar;
            while (!this.g) {
                synchronized (this) {
                    aVar = this.e;
                    if (aVar == null) {
                        this.d = false;
                        return;
                    }
                    this.e = null;
                }
                aVar.a((sdk.pendo.io.d4.a.InterfaceC0256a<? super Object>) this);
            }
        }

        @Override // sdk.pendo.io.o3.b
        public void dispose() {
            if (this.g) {
                return;
            }
            this.g = true;
            this.b.b((C0288a) this);
        }

        @Override // sdk.pendo.io.o3.b
        public boolean isDisposed() {
            return this.g;
        }

        @Override // sdk.pendo.io.d4.a.InterfaceC0256a, sdk.pendo.io.q3.j
        public boolean test(Object obj) {
            return this.g || i.a(obj, this.a);
        }

        void a(Object obj, long j) {
            if (this.g) {
                return;
            }
            if (!this.f) {
                synchronized (this) {
                    if (!this.g && this.h != j) {
                        if (this.d) {
                            sdk.pendo.io.d4.a<Object> aVar = this.e;
                            if (aVar == null) {
                                aVar = new sdk.pendo.io.d4.a<>(4);
                                this.e = aVar;
                            }
                            aVar.a(obj);
                        } else {
                            this.c = true;
                            this.f = true;
                        }
                    }
                    return;
                }
            }
            test(obj);
        }
    }

    a() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.c = reentrantReadWriteLock;
        this.d = reentrantReadWriteLock.readLock();
        this.e = reentrantReadWriteLock.writeLock();
        this.b = new AtomicReference<>(i);
        this.a = new AtomicReference<>();
        this.f = new AtomicReference<>();
    }

    public static <T> a<T> b(T t) {
        return new a<>(t);
    }

    public static <T> a<T> m() {
        return new a<>();
    }

    boolean a(C0288a<T> c0288a) {
        C0288a<T>[] c0288aArr;
        C0288a[] c0288aArr2;
        do {
            c0288aArr = this.b.get();
            if (c0288aArr == j) {
                return false;
            }
            int length = c0288aArr.length;
            c0288aArr2 = new C0288a[length + 1];
            System.arraycopy(c0288aArr, 0, c0288aArr2, 0, length);
            c0288aArr2[length] = c0288a;
        } while (!MutatorMutex$$ExternalSyntheticBackportWithForwarding0.m(this.b, c0288aArr, c0288aArr2));
        return true;
    }

    void c(Object obj) {
        this.e.lock();
        this.g++;
        this.a.lazySet(obj);
        this.e.unlock();
    }

    C0288a<T>[] d(Object obj) {
        AtomicReference<C0288a<T>[]> atomicReference = this.b;
        C0288a<T>[] c0288aArr = j;
        C0288a<T>[] andSet = atomicReference.getAndSet(c0288aArr);
        if (andSet != c0288aArr) {
            c(obj);
        }
        return andSet;
    }

    public T n() {
        Object obj = this.a.get();
        if (i.b(obj) || i.c(obj)) {
            return null;
        }
        return (T) i.a(obj);
    }

    public boolean o() {
        return i.b(this.a.get());
    }

    @Override // sdk.pendo.io.k3.o
    public void onComplete() {
        if (MutatorMutex$$ExternalSyntheticBackportWithForwarding0.m(this.f, null, g.a)) {
            Object objA = i.a();
            for (C0288a<T> c0288a : d(objA)) {
                c0288a.a(objA, this.g);
            }
        }
    }

    @Override // sdk.pendo.io.k3.o
    public void onError(Throwable th) {
        sdk.pendo.io.s3.b.a(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!MutatorMutex$$ExternalSyntheticBackportWithForwarding0.m(this.f, null, th)) {
            sdk.pendo.io.g4.a.b(th);
            return;
        }
        Object objA = i.a(th);
        for (C0288a<T> c0288a : d(objA)) {
            c0288a.a(objA, this.g);
        }
    }

    @Override // sdk.pendo.io.k3.o
    public void onNext(T t) {
        sdk.pendo.io.s3.b.a((Object) t, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f.get() != null) {
            return;
        }
        Object objD = i.d(t);
        c(objD);
        for (C0288a<T> c0288a : this.b.get()) {
            c0288a.a(objD, this.g);
        }
    }

    @Override // sdk.pendo.io.k3.o
    public void onSubscribe(sdk.pendo.io.o3.b bVar) {
        if (this.f.get() != null) {
            bVar.dispose();
        }
    }

    public boolean p() {
        Object obj = this.a.get();
        return (obj == null || i.b(obj) || i.c(obj)) ? false : true;
    }

    a(T t) {
        this();
        this.a.lazySet(sdk.pendo.io.s3.b.a((Object) t, "defaultValue is null"));
    }

    void b(C0288a<T> c0288a) {
        C0288a<T>[] c0288aArr;
        C0288a[] c0288aArr2;
        do {
            c0288aArr = this.b.get();
            int length = c0288aArr.length;
            if (length == 0) {
                return;
            }
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    i2 = -1;
                    break;
                } else if (c0288aArr[i2] == c0288a) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i2 < 0) {
                return;
            }
            if (length == 1) {
                c0288aArr2 = i;
            } else {
                C0288a[] c0288aArr3 = new C0288a[length - 1];
                System.arraycopy(c0288aArr, 0, c0288aArr3, 0, i2);
                System.arraycopy(c0288aArr, i2 + 1, c0288aArr3, i2, (length - i2) - 1);
                c0288aArr2 = c0288aArr3;
            }
        } while (!MutatorMutex$$ExternalSyntheticBackportWithForwarding0.m(this.b, c0288aArr, c0288aArr2));
    }

    @Override // sdk.pendo.io.k3.j
    protected void b(o<? super T> oVar) {
        C0288a<T> c0288a = new C0288a<>(oVar, this);
        oVar.onSubscribe(c0288a);
        if (a((C0288a) c0288a)) {
            if (c0288a.g) {
                b((C0288a) c0288a);
                return;
            } else {
                c0288a.a();
                return;
            }
        }
        Throwable th = this.f.get();
        if (th == g.a) {
            oVar.onComplete();
        } else {
            oVar.onError(th);
        }
    }
}
