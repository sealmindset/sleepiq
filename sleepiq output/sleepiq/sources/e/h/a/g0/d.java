package e.h.a.g0;

import com.liulishuo.filedownloader.exception.FileDownloadGiveUpRetryException;
import com.liulishuo.filedownloader.exception.FileDownloadHttpException;
import com.liulishuo.filedownloader.exception.FileDownloadNetworkPolicyException;
import com.liulishuo.filedownloader.exception.FileDownloadOutOfSpaceException;
import com.liulishuo.filedownloader.exception.FileDownloadSecurityException;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import e.h.a.g0.a;
import e.h.a.g0.b;
import e.h.a.g0.e;
import e.h.a.y;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: DownloadLaunchRunnable.java */
/* loaded from: classes2.dex */
public class d implements Runnable, h {

    /* renamed from: f, reason: collision with root package name */
    private static final ThreadPoolExecutor f21286f = e.h.a.k0.b.c("ConnectionBlock");
    private volatile boolean A;
    private volatile Exception B;
    private String C;
    private long D;
    private long E;
    private long F;
    private long G;

    /* renamed from: g, reason: collision with root package name */
    private final f f21287g;

    /* renamed from: h, reason: collision with root package name */
    private final int f21288h;

    /* renamed from: i, reason: collision with root package name */
    private final FileDownloadModel f21289i;

    /* renamed from: j, reason: collision with root package name */
    private final FileDownloadHeader f21290j;

    /* renamed from: k, reason: collision with root package name */
    private final boolean f21291k;
    private final boolean l;
    private final e.h.a.f0.a m;
    private final y n;
    private boolean o;
    int p;
    private boolean q;
    private final boolean r;
    private final ArrayList<e> s;
    private e t;
    private boolean u;
    private boolean v;
    private boolean w;
    private boolean x;
    private final AtomicBoolean y;
    private volatile boolean z;

    /* compiled from: DownloadLaunchRunnable.java */
    public static class b {
        private FileDownloadModel a;

        /* renamed from: b, reason: collision with root package name */
        private FileDownloadHeader f21292b;

        /* renamed from: c, reason: collision with root package name */
        private y f21293c;

        /* renamed from: d, reason: collision with root package name */
        private Integer f21294d;

        /* renamed from: e, reason: collision with root package name */
        private Integer f21295e;

        /* renamed from: f, reason: collision with root package name */
        private Boolean f21296f;

        /* renamed from: g, reason: collision with root package name */
        private Boolean f21297g;

        /* renamed from: h, reason: collision with root package name */
        private Integer f21298h;

        public d a() {
            if (this.a == null || this.f21293c == null || this.f21294d == null || this.f21295e == null || this.f21296f == null || this.f21297g == null || this.f21298h == null) {
                throw new IllegalArgumentException();
            }
            return new d(this.a, this.f21292b, this.f21293c, this.f21294d.intValue(), this.f21295e.intValue(), this.f21296f.booleanValue(), this.f21297g.booleanValue(), this.f21298h.intValue());
        }

        public b b(Integer num) {
            this.f21295e = num;
            return this;
        }

        public b c(Boolean bool) {
            this.f21296f = bool;
            return this;
        }

        public b d(FileDownloadHeader fileDownloadHeader) {
            this.f21292b = fileDownloadHeader;
            return this;
        }

        public b e(Integer num) {
            this.f21298h = num;
            return this;
        }

        public b f(Integer num) {
            this.f21294d = num;
            return this;
        }

        public b g(FileDownloadModel fileDownloadModel) {
            this.a = fileDownloadModel;
            return this;
        }

        public b h(y yVar) {
            this.f21293c = yVar;
            return this;
        }

        public b i(Boolean bool) {
            this.f21297g = bool;
            return this;
        }
    }

    /* compiled from: DownloadLaunchRunnable.java */
    class c extends Throwable {
        c() {
        }
    }

    /* compiled from: DownloadLaunchRunnable.java */
    /* renamed from: e.h.a.g0.d$d, reason: collision with other inner class name */
    class C0276d extends Throwable {
        C0276d() {
        }
    }

    private int g(long j2) {
        if (q()) {
            return this.v ? this.f21289i.a() : e.h.a.g0.c.j().c(this.f21289i.e(), this.f21289i.l(), this.f21289i.f(), j2);
        }
        return 1;
    }

    private void h() throws C0276d, c {
        int e2 = this.f21289i.e();
        if (this.f21289i.p()) {
            String i2 = this.f21289i.i();
            int r = e.h.a.k0.f.r(this.f21289i.l(), i2);
            if (e.h.a.k0.c.d(e2, i2, this.f21291k, false)) {
                this.m.remove(e2);
                this.m.h(e2);
                throw new c();
            }
            FileDownloadModel o = this.m.o(r);
            if (o != null) {
                if (e.h.a.k0.c.e(e2, o, this.n, false)) {
                    this.m.remove(e2);
                    this.m.h(e2);
                    throw new c();
                }
                List<com.liulishuo.filedownloader.model.a> n = this.m.n(r);
                this.m.remove(r);
                this.m.h(r);
                e.h.a.k0.f.e(this.f21289i.i());
                if (e.h.a.k0.f.G(r, o)) {
                    this.f21289i.x(o.g());
                    this.f21289i.z(o.k());
                    this.f21289i.s(o.b());
                    this.f21289i.r(o.a());
                    this.m.j(this.f21289i);
                    if (n != null) {
                        for (com.liulishuo.filedownloader.model.a aVar : n) {
                            aVar.i(e2);
                            this.m.g(aVar);
                        }
                    }
                    throw new C0276d();
                }
            }
            if (e.h.a.k0.c.c(e2, this.f21289i.g(), this.f21289i.j(), i2, this.n)) {
                this.m.remove(e2);
                this.m.h(e2);
                throw new c();
            }
        }
    }

    private void i() throws FileDownloadGiveUpRetryException {
        if (this.l && !e.h.a.k0.f.a("android.permission.ACCESS_NETWORK_STATE")) {
            throw new FileDownloadGiveUpRetryException(e.h.a.k0.f.o("Task[%d] can't start the download runnable, because this task require wifi, but user application nor current process has %s, so we can't check whether the network type connection.", Integer.valueOf(this.f21289i.e()), "android.permission.ACCESS_NETWORK_STATE"));
        }
        if (this.l && e.h.a.k0.f.M()) {
            throw new FileDownloadNetworkPolicyException();
        }
    }

    private void j(List<com.liulishuo.filedownloader.model.a> list, long j2) throws InterruptedException {
        int e2 = this.f21289i.e();
        String b2 = this.f21289i.b();
        String str = this.C;
        if (str == null) {
            str = this.f21289i.l();
        }
        String j3 = this.f21289i.j();
        if (e.h.a.k0.d.a) {
            e.h.a.k0.d.a(this, "fetch data with multiple connection(count: [%d]) for task[%d] totalLength[%d]", Integer.valueOf(list.size()), Integer.valueOf(e2), Long.valueOf(j2));
        }
        boolean z = this.v;
        long j4 = 0;
        long j5 = 0;
        for (com.liulishuo.filedownloader.model.a aVar : list) {
            long a2 = aVar.b() == -1 ? j2 - aVar.a() : (aVar.b() - aVar.a()) + 1;
            j5 += aVar.a() - aVar.e();
            if (a2 != j4) {
                e a3 = new e.b().g(e2).c(Integer.valueOf(aVar.d())).b(this).i(str).e(z ? b2 : null).f(this.f21290j).j(this.l).d(b.C0275b.b(aVar.e(), aVar.a(), aVar.b(), a2)).h(j3).a();
                if (e.h.a.k0.d.a) {
                    e.h.a.k0.d.a(this, "enable multiple connection: %s", aVar);
                }
                if (a3 == null) {
                    throw new IllegalArgumentException("the download runnable must not be null!");
                }
                this.s.add(a3);
            } else if (e.h.a.k0.d.a) {
                e.h.a.k0.d.a(this, "pass connection[%d-%d], because it has been completed", Integer.valueOf(aVar.c()), Integer.valueOf(aVar.d()));
            }
            j4 = 0;
        }
        if (j5 != this.f21289i.g()) {
            e.h.a.k0.d.i(this, "correct the sofar[%d] from connection table[%d]", Long.valueOf(this.f21289i.g()), Long.valueOf(j5));
            this.f21289i.x(j5);
        }
        ArrayList arrayList = new ArrayList(this.s.size());
        Iterator<e> it = this.s.iterator();
        while (it.hasNext()) {
            e next = it.next();
            if (this.z) {
                next.c();
            } else {
                arrayList.add(Executors.callable(next));
            }
        }
        if (this.z) {
            this.f21289i.y((byte) -2);
            return;
        }
        List<Future> invokeAll = f21286f.invokeAll(arrayList);
        if (e.h.a.k0.d.a) {
            for (Future future : invokeAll) {
                e.h.a.k0.d.a(this, "finish sub-task for [%d] %B %B", Integer.valueOf(e2), Boolean.valueOf(future.isDone()), Boolean.valueOf(future.isCancelled()));
            }
        }
    }

    private void m(long j2, String str) throws IOException, IllegalAccessException {
        e.h.a.j0.a aVar = null;
        if (j2 != -1) {
            try {
                aVar = e.h.a.k0.f.c(this.f21289i.j());
                long length = new File(str).length();
                long j3 = j2 - length;
                long x = e.h.a.k0.f.x(str);
                if (x < j3) {
                    throw new FileDownloadOutOfSpaceException(x, j3, length);
                }
                if (!e.h.a.k0.e.a().f21368f) {
                    aVar.a(j2);
                }
            } finally {
                if (0 != 0) {
                    aVar.close();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x011b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void n(java.util.Map<java.lang.String, java.util.List<java.lang.String>> r18, e.h.a.g0.a r19, e.h.a.e0.b r20) throws java.io.IOException, e.h.a.g0.d.C0276d, java.lang.IllegalArgumentException, com.liulishuo.filedownloader.exception.FileDownloadSecurityException {
        /*
            Method dump skipped, instructions count: 357
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e.h.a.g0.d.n(java.util.Map, e.h.a.g0.a, e.h.a.e0.b):void");
    }

    private boolean q() {
        return (!this.v || this.f21289i.a() > 1) && this.w && this.r && !this.x;
    }

    private void t(long j2, int i2) throws InterruptedException {
        long j3 = j2 / i2;
        int e2 = this.f21289i.e();
        ArrayList arrayList = new ArrayList();
        long j4 = 0;
        int i3 = 0;
        while (i3 < i2) {
            long j5 = i3 == i2 + (-1) ? -1L : (j4 + j3) - 1;
            com.liulishuo.filedownloader.model.a aVar = new com.liulishuo.filedownloader.model.a();
            aVar.i(e2);
            aVar.j(i3);
            aVar.k(j4);
            aVar.g(j4);
            aVar.h(j5);
            arrayList.add(aVar);
            this.m.g(aVar);
            j4 += j3;
            i3++;
        }
        this.f21289i.r(i2);
        this.m.p(e2, i2);
        j(arrayList, j2);
    }

    private void u(int i2, List<com.liulishuo.filedownloader.model.a> list) throws InterruptedException {
        if (i2 <= 1 || list.size() != i2) {
            throw new IllegalArgumentException();
        }
        j(list, this.f21289i.k());
    }

    private void v(long j2) throws IOException, IllegalAccessException {
        e.h.a.g0.b c2;
        if (this.w) {
            c2 = b.C0275b.c(this.f21289i.g(), this.f21289i.g(), j2 - this.f21289i.g());
        } else {
            this.f21289i.x(0L);
            c2 = b.C0275b.a(j2);
        }
        this.t = new e.b().g(this.f21289i.e()).c(-1).b(this).i(this.f21289i.l()).e(this.f21289i.b()).f(this.f21290j).j(this.l).d(c2).h(this.f21289i.j()).a();
        this.f21289i.r(1);
        this.m.p(this.f21289i.e(), 1);
        if (!this.z) {
            this.t.run();
        } else {
            this.f21289i.y((byte) -2);
            this.t.c();
        }
    }

    private void w() throws IOException, C0276d, IllegalAccessException, FileDownloadSecurityException {
        e.h.a.e0.b bVar = null;
        try {
            e.h.a.g0.a a2 = new a.b().c(this.f21289i.e()).f(this.f21289i.l()).d(this.f21289i.b()).e(this.f21290j).b(this.q ? b.C0275b.e() : b.C0275b.d()).a();
            bVar = a2.c();
            n(a2.g(), a2, bVar);
        } finally {
            if (bVar != null) {
                bVar.g();
            }
        }
    }

    @Override // e.h.a.g0.h
    public void a(e eVar, long j2, long j3) {
        if (this.z) {
            if (e.h.a.k0.d.a) {
                e.h.a.k0.d.a(this, "the task[%d] has already been paused, so pass the completed callback", Integer.valueOf(this.f21289i.e()));
                return;
            }
            return;
        }
        int i2 = eVar.m;
        if (e.h.a.k0.d.a) {
            e.h.a.k0.d.a(this, "the connection has been completed(%d): [%d, %d)  %d", Integer.valueOf(i2), Long.valueOf(j2), Long.valueOf(j3), Long.valueOf(this.f21289i.k()));
        }
        if (!this.u) {
            synchronized (this.s) {
                this.s.remove(eVar);
            }
        } else {
            if (j2 == 0 || j3 == this.f21289i.k()) {
                return;
            }
            e.h.a.k0.d.b(this, "the single task not completed corrected(%d, %d != %d) for task(%d)", Long.valueOf(j2), Long.valueOf(j3), Long.valueOf(this.f21289i.k()), Integer.valueOf(this.f21289i.e()));
        }
    }

    @Override // e.h.a.g0.h
    public void b(Exception exc) {
        this.A = true;
        this.B = exc;
        if (this.z) {
            if (e.h.a.k0.d.a) {
                e.h.a.k0.d.a(this, "the task[%d] has already been paused, so pass the error callback", Integer.valueOf(this.f21289i.e()));
            }
        } else {
            Iterator it = ((ArrayList) this.s.clone()).iterator();
            while (it.hasNext()) {
                e eVar = (e) it.next();
                if (eVar != null) {
                    eVar.a();
                }
            }
        }
    }

    @Override // e.h.a.g0.h
    public void c(Exception exc) {
        if (this.z) {
            if (e.h.a.k0.d.a) {
                e.h.a.k0.d.a(this, "the task[%d] has already been paused, so pass the retry callback", Integer.valueOf(this.f21289i.e()));
            }
        } else {
            int i2 = this.p;
            int i3 = i2 - 1;
            this.p = i3;
            if (i2 < 0) {
                e.h.a.k0.d.b(this, "valid retry times is less than 0(%d) for download task(%d)", Integer.valueOf(i3), Integer.valueOf(this.f21289i.e()));
            }
            this.f21287g.t(exc, this.p);
        }
    }

    @Override // e.h.a.g0.h
    public void d(long j2) {
        if (this.z) {
            return;
        }
        this.f21287g.s(j2);
    }

    @Override // e.h.a.g0.h
    public boolean e(Exception exc) {
        if (exc instanceof FileDownloadHttpException) {
            int b2 = ((FileDownloadHttpException) exc).b();
            if (this.u && b2 == 416 && !this.o) {
                e.h.a.k0.f.f(this.f21289i.i(), this.f21289i.j());
                this.o = true;
                return true;
            }
        }
        return this.p > 0 && !(exc instanceof FileDownloadGiveUpRetryException);
    }

    @Override // e.h.a.g0.h
    public void f() {
        this.m.l(this.f21289i.e(), this.f21289i.g());
    }

    public int k() {
        return this.f21289i.e();
    }

    public String l() {
        return this.f21289i.j();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void o(java.util.List<com.liulishuo.filedownloader.model.a> r11) {
        /*
            r10 = this;
            com.liulishuo.filedownloader.model.FileDownloadModel r0 = r10.f21289i
            int r0 = r0.a()
            com.liulishuo.filedownloader.model.FileDownloadModel r1 = r10.f21289i
            java.lang.String r1 = r1.j()
            com.liulishuo.filedownloader.model.FileDownloadModel r2 = r10.f21289i
            java.lang.String r2 = r2.i()
            r3 = 0
            r4 = 1
            if (r0 <= r4) goto L18
            r5 = 1
            goto L19
        L18:
            r5 = 0
        L19:
            boolean r6 = r10.q
            r7 = 0
            if (r6 == 0) goto L21
        L1f:
            r5 = r7
            goto L58
        L21:
            if (r5 == 0) goto L28
            boolean r6 = r10.r
            if (r6 != 0) goto L28
            goto L1f
        L28:
            com.liulishuo.filedownloader.model.FileDownloadModel r6 = r10.f21289i
            int r6 = r6.e()
            com.liulishuo.filedownloader.model.FileDownloadModel r9 = r10.f21289i
            boolean r6 = e.h.a.k0.f.G(r6, r9)
            if (r6 == 0) goto L1f
            boolean r6 = r10.r
            if (r6 != 0) goto L44
            java.io.File r11 = new java.io.File
            r11.<init>(r1)
            long r5 = r11.length()
            goto L58
        L44:
            if (r5 == 0) goto L52
            int r5 = r11.size()
            if (r0 == r5) goto L4d
            goto L1f
        L4d:
            long r5 = com.liulishuo.filedownloader.model.a.f(r11)
            goto L58
        L52:
            com.liulishuo.filedownloader.model.FileDownloadModel r11 = r10.f21289i
            long r5 = r11.g()
        L58:
            com.liulishuo.filedownloader.model.FileDownloadModel r11 = r10.f21289i
            r11.x(r5)
            int r11 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r11 <= 0) goto L62
            r3 = 1
        L62:
            r10.v = r3
            if (r3 != 0) goto L74
            e.h.a.f0.a r11 = r10.m
            com.liulishuo.filedownloader.model.FileDownloadModel r0 = r10.f21289i
            int r0 = r0.e()
            r11.h(r0)
            e.h.a.k0.f.f(r2, r1)
        L74:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e.h.a.g0.d.o(java.util.List):void");
    }

    public boolean p() {
        return this.y.get() || this.f21287g.l();
    }

    public void r() {
        this.z = true;
        e eVar = this.t;
        if (eVar != null) {
            eVar.c();
        }
        Iterator it = ((ArrayList) this.s.clone()).iterator();
        while (it.hasNext()) {
            e eVar2 = (e) it.next();
            if (eVar2 != null) {
                eVar2.c();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01c1 A[Catch: all -> 0x01f6, TryCatch #12 {all -> 0x01f6, blocks: (B:3:0x0003, B:6:0x0012, B:8:0x001a, B:10:0x001e, B:25:0x0030, B:26:0x008d, B:28:0x0091, B:30:0x0096, B:116:0x009a, B:118:0x009e, B:33:0x00c6, B:35:0x00e2, B:44:0x0100, B:56:0x0136, B:58:0x013a, B:69:0x015f, B:71:0x0163, B:85:0x0167, B:87:0x0170, B:88:0x0174, B:90:0x0178, B:91:0x018b, B:109:0x018c, B:93:0x01bb, B:95:0x01c1, B:99:0x01c6), top: B:2:0x0003, inners: #15, #12, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01c6 A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void run() {
        /*
            Method dump skipped, instructions count: 550
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e.h.a.g0.d.run():void");
    }

    public void s() {
        o(this.m.n(this.f21289i.e()));
        this.f21287g.r();
    }

    private d(FileDownloadModel fileDownloadModel, FileDownloadHeader fileDownloadHeader, y yVar, int i2, int i3, boolean z, boolean z2, int i4) {
        this.f21288h = 5;
        this.q = false;
        this.s = new ArrayList<>(5);
        this.D = 0L;
        this.E = 0L;
        this.F = 0L;
        this.G = 0L;
        this.y = new AtomicBoolean(true);
        this.z = false;
        this.o = false;
        this.f21289i = fileDownloadModel;
        this.f21290j = fileDownloadHeader;
        this.f21291k = z;
        this.l = z2;
        this.m = e.h.a.g0.c.j().f();
        this.r = e.h.a.g0.c.j().m();
        this.n = yVar;
        this.p = i4;
        this.f21287g = new f(fileDownloadModel, i4, i2, i3);
    }
}
