package e.h.a.g0;

import android.os.SystemClock;
import java.io.IOException;

/* compiled from: FetchDataTask.java */
/* loaded from: classes2.dex */
public class g {
    private final h a;

    /* renamed from: b, reason: collision with root package name */
    private final int f21319b;

    /* renamed from: c, reason: collision with root package name */
    private final int f21320c;

    /* renamed from: d, reason: collision with root package name */
    private final e f21321d;

    /* renamed from: e, reason: collision with root package name */
    private final e.h.a.e0.b f21322e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f21323f;

    /* renamed from: g, reason: collision with root package name */
    private final long f21324g;

    /* renamed from: h, reason: collision with root package name */
    private final long f21325h;

    /* renamed from: i, reason: collision with root package name */
    private final long f21326i;

    /* renamed from: j, reason: collision with root package name */
    private final String f21327j;

    /* renamed from: k, reason: collision with root package name */
    long f21328k;
    private e.h.a.j0.a l;
    private volatile boolean m;
    private final e.h.a.f0.a n;
    private volatile long o;
    private volatile long p;

    /* compiled from: FetchDataTask.java */
    public static class b {
        e a;

        /* renamed from: b, reason: collision with root package name */
        e.h.a.e0.b f21329b;

        /* renamed from: c, reason: collision with root package name */
        e.h.a.g0.b f21330c;

        /* renamed from: d, reason: collision with root package name */
        h f21331d;

        /* renamed from: e, reason: collision with root package name */
        String f21332e;

        /* renamed from: f, reason: collision with root package name */
        Boolean f21333f;

        /* renamed from: g, reason: collision with root package name */
        Integer f21334g;

        /* renamed from: h, reason: collision with root package name */
        Integer f21335h;

        public g a() throws IllegalArgumentException {
            e.h.a.e0.b bVar;
            e.h.a.g0.b bVar2;
            Integer num;
            if (this.f21333f == null || (bVar = this.f21329b) == null || (bVar2 = this.f21330c) == null || this.f21331d == null || this.f21332e == null || (num = this.f21335h) == null || this.f21334g == null) {
                throw new IllegalArgumentException();
            }
            return new g(bVar, bVar2, this.a, num.intValue(), this.f21334g.intValue(), this.f21333f.booleanValue(), this.f21331d, this.f21332e);
        }

        public b b(h hVar) {
            this.f21331d = hVar;
            return this;
        }

        public b c(e.h.a.e0.b bVar) {
            this.f21329b = bVar;
            return this;
        }

        public b d(int i2) {
            this.f21334g = Integer.valueOf(i2);
            return this;
        }

        public b e(e.h.a.g0.b bVar) {
            this.f21330c = bVar;
            return this;
        }

        public b f(int i2) {
            this.f21335h = Integer.valueOf(i2);
            return this;
        }

        public b g(e eVar) {
            this.a = eVar;
            return this;
        }

        public b h(String str) {
            this.f21332e = str;
            return this;
        }

        public b i(boolean z) {
            this.f21333f = Boolean.valueOf(z);
            return this;
        }
    }

    private void a() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (e.h.a.k0.f.L(this.f21328k - this.o, elapsedRealtime - this.p)) {
            d();
            this.o = this.f21328k;
            this.p = elapsedRealtime;
        }
    }

    private void d() {
        boolean z;
        long uptimeMillis = SystemClock.uptimeMillis();
        try {
            this.l.b();
            z = true;
        } catch (IOException e2) {
            if (e.h.a.k0.d.a) {
                e.h.a.k0.d.a(this, "Because of the system cannot guarantee that all the buffers have been synchronized with physical media, or write to filefailed, we just not flushAndSync process to database too %s", e2);
            }
            z = false;
        }
        if (z) {
            int i2 = this.f21320c;
            if (i2 >= 0) {
                this.n.f(this.f21319b, i2, this.f21328k);
            } else {
                this.a.f();
            }
            if (e.h.a.k0.d.a) {
                e.h.a.k0.d.a(this, "require flushAndSync id[%d] index[%d] offset[%d], consume[%d]", Integer.valueOf(this.f21319b), Integer.valueOf(this.f21320c), Long.valueOf(this.f21328k), Long.valueOf(SystemClock.uptimeMillis() - uptimeMillis));
            }
        }
    }

    public void b() {
        this.m = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:81:0x01ea, code lost:
    
        throw new com.liulishuo.filedownloader.exception.FileDownloadNetworkPolicyException();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void c() throws java.io.IOException, java.lang.IllegalAccessException, java.lang.IllegalArgumentException, com.liulishuo.filedownloader.exception.FileDownloadGiveUpRetryException {
        /*
            Method dump skipped, instructions count: 574
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e.h.a.g0.g.c():void");
    }

    private g(e.h.a.e0.b bVar, e.h.a.g0.b bVar2, e eVar, int i2, int i3, boolean z, h hVar, String str) {
        this.o = 0L;
        this.p = 0L;
        this.a = hVar;
        this.f21327j = str;
        this.f21322e = bVar;
        this.f21323f = z;
        this.f21321d = eVar;
        this.f21320c = i3;
        this.f21319b = i2;
        this.n = c.j().f();
        this.f21324g = bVar2.a;
        this.f21325h = bVar2.f21276c;
        this.f21328k = bVar2.f21275b;
        this.f21326i = bVar2.f21277d;
    }
}
