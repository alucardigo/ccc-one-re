package sdk.pendo.io.a5;

import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes10.dex */
public class a {
    private ConcurrentMap<String, ConcurrentLinkedQueue<InterfaceC0222a>> a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: sdk.pendo.io.a5.a$a, reason: collision with other inner class name */
    public interface InterfaceC0222a {
        void call(Object... objArr);
    }

    private class b implements InterfaceC0222a {
        public final String a;
        public final InterfaceC0222a b;

        public b(String str, InterfaceC0222a interfaceC0222a) {
            this.a = str;
            this.b = interfaceC0222a;
        }

        @Override // sdk.pendo.io.a5.a.InterfaceC0222a
        public void call(Object... objArr) {
            a.this.a(this.a, this);
            this.b.call(objArr);
        }
    }

    public a a(String str, Object... objArr) {
        ConcurrentLinkedQueue<InterfaceC0222a> concurrentLinkedQueue = this.a.get(str);
        if (concurrentLinkedQueue != null) {
            Iterator<InterfaceC0222a> it = concurrentLinkedQueue.iterator();
            while (it.hasNext()) {
                it.next().call(objArr);
            }
        }
        return this;
    }

    public a b(String str, InterfaceC0222a interfaceC0222a) {
        ConcurrentLinkedQueue<InterfaceC0222a> concurrentLinkedQueuePutIfAbsent;
        ConcurrentLinkedQueue<InterfaceC0222a> concurrentLinkedQueue = this.a.get(str);
        if (concurrentLinkedQueue == null && (concurrentLinkedQueuePutIfAbsent = this.a.putIfAbsent(str, (concurrentLinkedQueue = new ConcurrentLinkedQueue<>()))) != null) {
            concurrentLinkedQueue = concurrentLinkedQueuePutIfAbsent;
        }
        concurrentLinkedQueue.add(interfaceC0222a);
        return this;
    }

    public a c(String str, InterfaceC0222a interfaceC0222a) {
        b(str, new b(str, interfaceC0222a));
        return this;
    }

    public a a() {
        this.a.clear();
        return this;
    }

    public a a(String str) {
        this.a.remove(str);
        return this;
    }

    public a a(String str, InterfaceC0222a interfaceC0222a) {
        ConcurrentLinkedQueue<InterfaceC0222a> concurrentLinkedQueue = this.a.get(str);
        if (concurrentLinkedQueue != null) {
            Iterator<InterfaceC0222a> it = concurrentLinkedQueue.iterator();
            while (it.hasNext()) {
                if (a(interfaceC0222a, it.next())) {
                    it.remove();
                    break;
                }
            }
        }
        return this;
    }

    private static boolean a(InterfaceC0222a interfaceC0222a, InterfaceC0222a interfaceC0222a2) {
        if (interfaceC0222a.equals(interfaceC0222a2)) {
            return true;
        }
        if (interfaceC0222a2 instanceof b) {
            return interfaceC0222a.equals(((b) interfaceC0222a2).b);
        }
        return false;
    }
}
