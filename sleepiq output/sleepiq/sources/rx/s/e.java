package rx.s;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import rx.e;
import rx.f;
import rx.j;
import rx.n.a.h;

/* compiled from: SubjectSubscriptionManager.java */
/* loaded from: classes3.dex */
final class e<T> extends AtomicReference<b<T>> implements e.a<T> {

    /* renamed from: f, reason: collision with root package name */
    volatile Object f26876f;

    /* renamed from: g, reason: collision with root package name */
    boolean f26877g;

    /* renamed from: h, reason: collision with root package name */
    rx.m.b<c<T>> f26878h;

    /* renamed from: i, reason: collision with root package name */
    rx.m.b<c<T>> f26879i;

    /* renamed from: j, reason: collision with root package name */
    rx.m.b<c<T>> f26880j;

    /* compiled from: SubjectSubscriptionManager.java */
    class a implements rx.m.a {

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ c f26881f;

        a(c cVar) {
            this.f26881f = cVar;
        }

        @Override // rx.m.a
        public void call() {
            e.this.f(this.f26881f);
        }
    }

    /* compiled from: SubjectSubscriptionManager.java */
    protected static final class b<T> {
        static final c[] a;

        /* renamed from: b, reason: collision with root package name */
        static final b f26883b;

        /* renamed from: c, reason: collision with root package name */
        static final b f26884c;

        /* renamed from: d, reason: collision with root package name */
        final boolean f26885d;

        /* renamed from: e, reason: collision with root package name */
        final c[] f26886e;

        static {
            c[] cVarArr = new c[0];
            a = cVarArr;
            f26883b = new b(true, cVarArr);
            f26884c = new b(false, cVarArr);
        }

        public b(boolean z, c[] cVarArr) {
            this.f26885d = z;
            this.f26886e = cVarArr;
        }

        public b a(c cVar) {
            c[] cVarArr = this.f26886e;
            int length = cVarArr.length;
            c[] cVarArr2 = new c[length + 1];
            System.arraycopy(cVarArr, 0, cVarArr2, 0, length);
            cVarArr2[length] = cVar;
            return new b(this.f26885d, cVarArr2);
        }

        public b b(c cVar) {
            c[] cVarArr = this.f26886e;
            int length = cVarArr.length;
            if (length == 1 && cVarArr[0] == cVar) {
                return f26884c;
            }
            if (length == 0) {
                return this;
            }
            int i2 = length - 1;
            c[] cVarArr2 = new c[i2];
            int i3 = 0;
            for (c cVar2 : cVarArr) {
                if (cVar2 != cVar) {
                    if (i3 == i2) {
                        return this;
                    }
                    cVarArr2[i3] = cVar2;
                    i3++;
                }
            }
            if (i3 == 0) {
                return f26884c;
            }
            if (i3 < i2) {
                c[] cVarArr3 = new c[i3];
                System.arraycopy(cVarArr2, 0, cVarArr3, 0, i3);
                cVarArr2 = cVarArr3;
            }
            return new b(this.f26885d, cVarArr2);
        }
    }

    /* compiled from: SubjectSubscriptionManager.java */
    protected static final class c<T> implements f<T> {

        /* renamed from: f, reason: collision with root package name */
        final j<? super T> f26887f;

        /* renamed from: g, reason: collision with root package name */
        boolean f26888g = true;

        /* renamed from: h, reason: collision with root package name */
        boolean f26889h;

        /* renamed from: i, reason: collision with root package name */
        List<Object> f26890i;

        /* renamed from: j, reason: collision with root package name */
        boolean f26891j;

        public c(j<? super T> jVar) {
            this.f26887f = jVar;
        }

        void a(Object obj) {
            if (obj != null) {
                h.a(this.f26887f, obj);
            }
        }

        void b(Object obj) {
            synchronized (this) {
                if (this.f26888g && !this.f26889h) {
                    this.f26888g = false;
                    this.f26889h = obj != null;
                    if (obj != null) {
                        c(null, obj);
                    }
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:26:0x0038  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        void c(java.util.List<java.lang.Object> r5, java.lang.Object r6) {
            /*
                r4 = this;
                r0 = 1
                r1 = 1
            L2:
                r2 = 0
                if (r5 == 0) goto L1a
                java.util.Iterator r5 = r5.iterator()     // Catch: java.lang.Throwable -> L17
            L9:
                boolean r3 = r5.hasNext()     // Catch: java.lang.Throwable -> L17
                if (r3 == 0) goto L1a
                java.lang.Object r3 = r5.next()     // Catch: java.lang.Throwable -> L17
                r4.a(r3)     // Catch: java.lang.Throwable -> L17
                goto L9
            L17:
                r5 = move-exception
                r0 = 0
                goto L36
            L1a:
                if (r1 == 0) goto L20
                r4.a(r6)     // Catch: java.lang.Throwable -> L17
                r1 = 0
            L20:
                monitor-enter(r4)     // Catch: java.lang.Throwable -> L17
                java.util.List<java.lang.Object> r5 = r4.f26890i     // Catch: java.lang.Throwable -> L2e
                r3 = 0
                r4.f26890i = r3     // Catch: java.lang.Throwable -> L2e
                if (r5 != 0) goto L2c
                r4.f26889h = r2     // Catch: java.lang.Throwable -> L2e
                monitor-exit(r4)     // Catch: java.lang.Throwable -> L34
                return
            L2c:
                monitor-exit(r4)     // Catch: java.lang.Throwable -> L2e
                goto L2
            L2e:
                r5 = move-exception
                r0 = 0
            L30:
                monitor-exit(r4)     // Catch: java.lang.Throwable -> L34
                throw r5     // Catch: java.lang.Throwable -> L32
            L32:
                r5 = move-exception
                goto L36
            L34:
                r5 = move-exception
                goto L30
            L36:
                if (r0 != 0) goto L40
                monitor-enter(r4)
                r4.f26889h = r2     // Catch: java.lang.Throwable -> L3d
                monitor-exit(r4)     // Catch: java.lang.Throwable -> L3d
                goto L40
            L3d:
                r5 = move-exception
                monitor-exit(r4)     // Catch: java.lang.Throwable -> L3d
                throw r5
            L40:
                goto L42
            L41:
                throw r5
            L42:
                goto L41
            */
            throw new UnsupportedOperationException("Method not decompiled: rx.s.e.c.c(java.util.List, java.lang.Object):void");
        }

        void d(Object obj) {
            if (!this.f26891j) {
                synchronized (this) {
                    this.f26888g = false;
                    if (this.f26889h) {
                        if (this.f26890i == null) {
                            this.f26890i = new ArrayList();
                        }
                        this.f26890i.add(obj);
                        return;
                    }
                    this.f26891j = true;
                }
            }
            h.a(this.f26887f, obj);
        }

        @Override // rx.f
        public void onCompleted() {
            this.f26887f.onCompleted();
        }

        @Override // rx.f
        public void onError(Throwable th) {
            this.f26887f.onError(th);
        }

        @Override // rx.f
        public void onNext(T t) {
            this.f26887f.onNext(t);
        }
    }

    public e() {
        super(b.f26884c);
        this.f26877g = true;
        this.f26878h = rx.m.c.a();
        this.f26879i = rx.m.c.a();
        this.f26880j = rx.m.c.a();
    }

    boolean a(c<T> cVar) {
        b<T> bVar;
        do {
            bVar = get();
            if (bVar.f26885d) {
                this.f26880j.call(cVar);
                return false;
            }
        } while (!compareAndSet(bVar, bVar.a(cVar)));
        this.f26879i.call(cVar);
        return true;
    }

    void b(j<? super T> jVar, c<T> cVar) {
        jVar.add(rx.t.e.a(new a(cVar)));
    }

    @Override // rx.m.b
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void call(j<? super T> jVar) {
        c<T> cVar = new c<>(jVar);
        b(jVar, cVar);
        this.f26878h.call(cVar);
        if (!jVar.isUnsubscribed() && a(cVar) && jVar.isUnsubscribed()) {
            f(cVar);
        }
    }

    Object d() {
        return this.f26876f;
    }

    c<T>[] e(Object obj) {
        g(obj);
        return get().f26886e;
    }

    void f(c<T> cVar) {
        b<T> bVar;
        b<T> b2;
        do {
            bVar = get();
            if (bVar.f26885d || (b2 = bVar.b(cVar)) == bVar) {
                return;
            }
        } while (!compareAndSet(bVar, b2));
    }

    void g(Object obj) {
        this.f26876f = obj;
    }

    c<T>[] h(Object obj) {
        g(obj);
        this.f26877g = false;
        return get().f26885d ? b.a : getAndSet(b.f26883b).f26886e;
    }
}
