package sdk.pendo.io.r5;

import android.os.Handler;
import android.os.HandlerThread;
import com.bumptech.glide.load.Key;
import io.ktor.sse.ServerSentEventKt;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import sdk.pendo.io.PendoInternal;
import sdk.pendo.io.e2.c0;
import sdk.pendo.io.logging.PendoLogger;
import sdk.pendo.io.w7.o;

/* JADX INFO: loaded from: classes10.dex */
class a {
    private File a;
    private File b;
    private File c;
    private int d;
    private int e;
    private final AtomicInteger f;
    private final AtomicInteger g;
    private float h;
    private float i;
    private final AtomicLong j;
    private final AtomicBoolean k;
    private boolean l;
    private boolean m;
    private e n;
    private Runnable o;
    private final Runnable p;
    private final d q;

    /* JADX INFO: renamed from: sdk.pendo.io.r5.a$a, reason: collision with other inner class name */
    class RunnableC0335a implements Runnable {
        RunnableC0335a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i = a.this.f.get();
            a aVar = a.this;
            if (i > 0) {
                aVar.q.a(aVar.l);
            } else {
                aVar.a(aVar.d);
            }
        }
    }

    class b implements Runnable {
        b() {
        }

        /* JADX WARN: Code duplicated, block: B:15:0x005c A[Catch: all -> 0x007f, Exception -> 0x0081, TryCatch #0 {Exception -> 0x0081, blocks: (B:2:0x0000, B:4:0x0008, B:6:0x0012, B:9:0x002c, B:15:0x005c, B:10:0x0034, B:12:0x0040, B:16:0x0074), top: B:26:0x0000, outer: #1 }] */
        @Override // java.lang.Runnable
        public void run() {
            boolean zA;
            try {
                try {
                    File file = a.this.a;
                    if (file != null && file.length() != 0) {
                        long j = a.this.j.get();
                        long length = a.this.a.length();
                        a aVar = a.this;
                        if (j >= length) {
                            o.a(aVar.a);
                        } else {
                            if (aVar.j.get() > 0) {
                                a aVar2 = a.this;
                                zA = aVar2.a(aVar2.j.get(), a.this.a.length());
                            }
                            if (zA) {
                                AtomicInteger atomicInteger = a.this.f;
                                atomicInteger.set(atomicInteger.get() - a.this.g.get());
                            }
                        }
                        zA = true;
                        if (zA) {
                            AtomicInteger atomicInteger2 = a.this.f;
                            atomicInteger2.set(atomicInteger2.get() - a.this.g.get());
                        }
                    }
                    a.this.e();
                    a.this.q();
                } catch (Exception e) {
                    PendoLogger.e(e, e.getMessage(), new Object[0]);
                }
            } finally {
                a aVar3 = a.this;
                aVar3.a(aVar3.d);
            }
        }
    }

    class c implements o.a {
        c() {
        }

        @Override // sdk.pendo.io.w7.o.a
        public void a(long j) {
            a.this.j.set(j);
            if (j > 0) {
                a aVar = a.this;
                aVar.g.set(aVar.f.get());
                a.this.k.set(true);
            }
        }
    }

    interface d {
        void a(boolean z);
    }

    static class e extends HandlerThread {
        private Handler a;
        private Thread.UncaughtExceptionHandler b;

        /* JADX INFO: renamed from: sdk.pendo.io.r5.a$e$a, reason: collision with other inner class name */
        class C0336a implements Thread.UncaughtExceptionHandler {
            C0336a() {
            }

            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(Thread thread, Throwable th) {
                PendoLogger.e(th, thread.getName() + ServerSentEventKt.SPACE + th.getMessage(), new Object[0]);
            }
        }

        public e(String str) {
            super(str);
        }

        public void a(Runnable runnable) {
            if (this.a == null) {
                a();
            }
            this.a.post(runnable);
        }

        public void b(Runnable runnable) {
            Handler handler = this.a;
            if (handler != null) {
                handler.removeCallbacks(runnable);
            }
        }

        public void a(Runnable runnable, long j) {
            if (this.a == null) {
                a();
            }
            this.a.postDelayed(runnable, j);
        }

        public void a() {
            this.a = new Handler(getLooper());
            C0336a c0336a = new C0336a();
            this.b = c0336a;
            setUncaughtExceptionHandler(c0336a);
        }
    }

    a(String str, int i, int i2, float f, float f2, d dVar) {
        AtomicInteger atomicInteger = new AtomicInteger();
        this.f = atomicInteger;
        this.g = new AtomicInteger();
        this.j = new AtomicLong();
        this.k = new AtomicBoolean();
        this.o = new RunnableC0335a();
        this.p = new b();
        this.d = i;
        this.e = i2;
        this.q = dVar;
        this.h = f;
        this.i = f2;
        try {
            this.a = o.a(PendoInternal.o(), str);
            e();
            d();
            if (this.a.length() > 0) {
                atomicInteger.set(a());
            }
            c();
            a(this.d);
        } catch (IOException e2) {
            PendoLogger.e(e2, e2.getMessage(), new Object[0]);
            this.a = null;
            this.n.quit();
        } catch (Exception e3) {
            PendoLogger.e(e3, e3.getMessage(), new Object[0]);
            this.n.quit();
        }
    }

    private synchronized int a() {
        return o.a(this.a, "}|{".getBytes(StandardCharsets.UTF_8));
    }

    private synchronized void c() {
        e eVar = new e(this.a.getName() + " worker");
        this.n = eVar;
        eVar.start();
        this.n.a();
    }

    private void d() {
        File fileH = h();
        if (fileH == null || !fileH.exists() || fileH.delete()) {
            return;
        }
        PendoLogger.w("AnalyticEventsBuffer couldn't delete the compaction temp " + fileH.getName(), new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        File fileJ = j();
        if (fileJ == null || !fileJ.exists() || fileJ.delete()) {
            return;
        }
        PendoLogger.w("AnalyticEventsBuffer couldn't delete the sending snapshot " + fileJ.getName(), new Object[0]);
    }

    private File h() {
        if (this.a == null) {
            return null;
        }
        if (this.c == null) {
            this.c = new File(this.a.getParentFile(), this.a.getName() + ".compact");
        }
        return this.c;
    }

    private File j() {
        if (this.a == null) {
            return null;
        }
        if (this.b == null) {
            this.b = new File(this.a.getParentFile(), this.a.getName() + ".sending");
        }
        return this.b;
    }

    private boolean o() {
        return this.k.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q() {
        this.k.set(false);
        this.j.set(0L);
        this.g.set(0);
    }

    synchronized void b() {
        File file = this.a;
        if (file != null) {
            o.a(file);
            e();
            d();
            this.f.set(0);
            q();
            s();
        }
    }

    synchronized void f() {
        File file = this.a;
        if (file != null) {
            if (!file.delete()) {
                PendoLogger.w("AnalyticEventsBuffer couldn't delete the file " + this.a.getName(), new Object[0]);
            }
            e();
            d();
            q();
            s();
            this.a = null;
        }
        e eVar = this.n;
        if (eVar != null) {
            eVar.quit();
        }
    }

    public synchronized e g() {
        if (this.n == null) {
            c();
        }
        return this.n;
    }

    int i() {
        return this.g.get();
    }

    synchronized String k() {
        return o.a(this.a, 0L, new c());
    }

    synchronized c0 l() {
        File file = this.a;
        if (file == null) {
            return null;
        }
        long length = file.length();
        if (length <= 0) {
            return null;
        }
        byte[] bytes = "}|{".getBytes(StandardCharsets.UTF_8);
        long jB = o.b(this.a, bytes);
        if (jB < 0) {
            return null;
        }
        long length2 = jB + ((long) bytes.length);
        long jC = o.c(this.a, bytes);
        long length3 = ((long) bytes.length) + jC;
        long j = (length - length3 > 1048576 || !sdk.pendo.io.w7.d.a(o.a(this.a, length3, (o.a) null))) ? jC : length;
        if (j <= length2) {
            return null;
        }
        File fileJ = j();
        if (fileJ != null && o.a(this.a, length2, j, fileJ)) {
            boolean z = j == length;
            this.j.set(j);
            AtomicInteger atomicInteger = this.g;
            AtomicInteger atomicInteger2 = this.f;
            atomicInteger.set(z ? atomicInteger2.get() : atomicInteger2.get() - 1);
            this.k.set(true);
            return new sdk.pendo.io.r5.d(fileJ, 0L, fileJ.length());
        }
        PendoLogger.w("AnalyticEventsBuffer failed to snapshot " + (j - length2) + " bytes for upload from " + this.a.getName() + "; events kept for retry", new Object[0]);
        return null;
    }

    int m() {
        return this.f.get();
    }

    synchronized void n() {
        File file = this.a;
        if (file != null && this.h != -1.0f && file.length() > this.h) {
            long length = this.a.length();
            long j = (long) (length - (this.h * this.i));
            byte[] bytes = "}|{".getBytes(StandardCharsets.UTF_8);
            long jA = o.a(this.a, bytes, j);
            if (jA < 0) {
                o.a(this.a);
                this.f.set(0);
                this.j.set(0L);
                this.g.set(0);
                return;
            }
            if (a(jA, length)) {
                int iA = o.a(this.a, bytes);
                int i = this.f.get() - iA;
                this.f.set(iA);
                long j2 = this.j.get();
                AtomicLong atomicLong = this.j;
                if (j2 > jA) {
                    atomicLong.set(atomicLong.get() - jA);
                    AtomicInteger atomicInteger = this.g;
                    atomicInteger.set(atomicInteger.get() - i);
                } else {
                    atomicLong.set(0L);
                    this.g.set(0);
                }
            }
        }
    }

    public synchronized String p() {
        return o.a(this.a, 0L, (o.a) null);
    }

    public void r() {
        this.k.set(false);
    }

    synchronized void s() {
        this.m = false;
        g().b(this.o);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void a(boolean z) {
        if (o()) {
            n();
            return;
        }
        if (this.f.get() >= this.e || z) {
            s();
            this.l = z;
            this.o.run();
            this.l = false;
        }
    }

    synchronized void b(final boolean z) {
        g().a(new Runnable() { // from class: sdk.pendo.io.r5.a$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(z);
            }
        });
    }

    synchronized void d(boolean z) {
        try {
            if (z) {
                g().a(this.p);
            } else {
                this.p.run();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, int i, boolean z) {
        if (o.d(this.a, str.getBytes(Charset.forName(Key.STRING_CHARSET_NAME)))) {
            this.f.addAndGet(i);
        }
        a(z);
    }

    synchronized void b(final String str, final int i, final boolean z) {
        if (this.f.get() == 0 && !this.m) {
            a(this.d);
        }
        if (str.isEmpty()) {
            return;
        }
        g().a(new Runnable() { // from class: sdk.pendo.io.r5.a$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(str, i, z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(long j, long j2) {
        File fileH = h();
        if (fileH == null) {
            return false;
        }
        if (o.a(this.a, j, j2, fileH) && o.a(fileH, this.a)) {
            return true;
        }
        PendoLogger.w("AnalyticEventsBuffer compaction failed for " + this.a.getName() + "; buffer kept intact for retry", new Object[0]);
        d();
        return false;
    }

    synchronized void a(int i, int i2, float f) {
        this.d = i;
        this.e = i2;
        this.h = f;
    }

    synchronized void a(long j) {
        if (!sdk.pendo.io.j6.a.d()) {
            this.m = true;
            g().a(this.o, j * 1000);
        }
    }
}
