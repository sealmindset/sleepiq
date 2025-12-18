package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes2.dex */
final class h3<T> implements p3<T> {
    private final zzgo a;

    /* renamed from: b, reason: collision with root package name */
    private final h4<?, ?> f17171b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f17172c;

    /* renamed from: d, reason: collision with root package name */
    private final d2<?> f17173d;

    private h3(h4<?, ?> h4Var, d2<?> d2Var, zzgo zzgoVar) {
        this.f17171b = h4Var;
        this.f17172c = d2Var.h(zzgoVar);
        this.f17173d = d2Var;
        this.a = zzgoVar;
    }

    static <T> h3<T> k(h4<?, ?> h4Var, d2<?> d2Var, zzgo zzgoVar) {
        return new h3<>(h4Var, d2Var, zzgoVar);
    }

    @Override // com.google.android.gms.internal.measurement.p3
    public final T a() {
        return (T) this.a.f().x();
    }

    @Override // com.google.android.gms.internal.measurement.p3
    public final int b(T t) {
        h4<?, ?> h4Var = this.f17171b;
        int r = h4Var.r(h4Var.k(t)) + 0;
        return this.f17172c ? r + this.f17173d.b(t).r() : r;
    }

    @Override // com.google.android.gms.internal.measurement.p3
    public final int c(T t) {
        int hashCode = this.f17171b.k(t).hashCode();
        return this.f17172c ? (hashCode * 53) + this.f17173d.b(t).hashCode() : hashCode;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0099 A[EDGE_INSN: B:24:0x0099->B:25:0x0099 BREAK  A[LOOP:1: B:10:0x0053->B:18:0x0053], SYNTHETIC] */
    @Override // com.google.android.gms.internal.measurement.p3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d(T r10, byte[] r11, int r12, int r13, com.google.android.gms.internal.measurement.m1 r14) throws java.io.IOException {
        /*
            r9 = this;
            r0 = r10
            com.google.android.gms.internal.measurement.zzfd r0 = (com.google.android.gms.internal.measurement.zzfd) r0
            com.google.android.gms.internal.measurement.zzhy r1 = r0.zzb
            com.google.android.gms.internal.measurement.zzhy r2 = com.google.android.gms.internal.measurement.zzhy.a()
            if (r1 != r2) goto L11
            com.google.android.gms.internal.measurement.zzhy r1 = com.google.android.gms.internal.measurement.zzhy.g()
            r0.zzb = r1
        L11:
            com.google.android.gms.internal.measurement.zzfd$zzd r10 = (com.google.android.gms.internal.measurement.zzfd.zzd) r10
            r10.B()
            r10 = 0
            r0 = r10
        L18:
            if (r12 >= r13) goto La4
            int r4 = com.google.android.gms.internal.measurement.j1.i(r11, r12, r14)
            int r2 = r14.a
            r12 = 11
            r3 = 2
            if (r2 == r12) goto L51
            r12 = r2 & 7
            if (r12 != r3) goto L4c
            com.google.android.gms.internal.measurement.d2<?> r12 = r9.f17173d
            com.google.android.gms.internal.measurement.zzeq r0 = r14.f17220d
            com.google.android.gms.internal.measurement.zzgo r3 = r9.a
            int r5 = r2 >>> 3
            java.lang.Object r12 = r12.c(r0, r3, r5)
            r0 = r12
            com.google.android.gms.internal.measurement.zzfd$zzf r0 = (com.google.android.gms.internal.measurement.zzfd.zzf) r0
            if (r0 != 0) goto L43
            r3 = r11
            r5 = r13
            r6 = r1
            r7 = r14
            int r12 = com.google.android.gms.internal.measurement.j1.c(r2, r3, r4, r5, r6, r7)
            goto L18
        L43:
            com.google.android.gms.internal.measurement.l3.a()
            java.lang.NoSuchMethodError r10 = new java.lang.NoSuchMethodError
            r10.<init>()
            throw r10
        L4c:
            int r12 = com.google.android.gms.internal.measurement.j1.a(r2, r11, r4, r13, r14)
            goto L18
        L51:
            r12 = 0
            r2 = r10
        L53:
            if (r4 >= r13) goto L99
            int r4 = com.google.android.gms.internal.measurement.j1.i(r11, r4, r14)
            int r5 = r14.a
            int r6 = r5 >>> 3
            r7 = r5 & 7
            if (r6 == r3) goto L7b
            r8 = 3
            if (r6 == r8) goto L65
            goto L90
        L65:
            if (r0 != 0) goto L72
            if (r7 != r3) goto L90
            int r4 = com.google.android.gms.internal.measurement.j1.q(r11, r4, r14)
            java.lang.Object r2 = r14.f17219c
            com.google.android.gms.internal.measurement.zzdu r2 = (com.google.android.gms.internal.measurement.zzdu) r2
            goto L53
        L72:
            com.google.android.gms.internal.measurement.l3.a()
            java.lang.NoSuchMethodError r10 = new java.lang.NoSuchMethodError
            r10.<init>()
            throw r10
        L7b:
            if (r7 != 0) goto L90
            int r4 = com.google.android.gms.internal.measurement.j1.i(r11, r4, r14)
            int r12 = r14.a
            com.google.android.gms.internal.measurement.d2<?> r0 = r9.f17173d
            com.google.android.gms.internal.measurement.zzeq r5 = r14.f17220d
            com.google.android.gms.internal.measurement.zzgo r6 = r9.a
            java.lang.Object r0 = r0.c(r5, r6, r12)
            com.google.android.gms.internal.measurement.zzfd$zzf r0 = (com.google.android.gms.internal.measurement.zzfd.zzf) r0
            goto L53
        L90:
            r6 = 12
            if (r5 == r6) goto L99
            int r4 = com.google.android.gms.internal.measurement.j1.a(r5, r11, r4, r13, r14)
            goto L53
        L99:
            if (r2 == 0) goto La1
            int r12 = r12 << 3
            r12 = r12 | r3
            r1.c(r12, r2)
        La1:
            r12 = r4
            goto L18
        La4:
            if (r12 != r13) goto La7
            return
        La7:
            com.google.android.gms.internal.measurement.zzfo r10 = com.google.android.gms.internal.measurement.zzfo.g()
            goto Lad
        Lac:
            throw r10
        Lad:
            goto Lac
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.h3.d(java.lang.Object, byte[], int, int, com.google.android.gms.internal.measurement.m1):void");
    }

    @Override // com.google.android.gms.internal.measurement.p3
    public final boolean e(T t) {
        return this.f17173d.b(t).q();
    }

    @Override // com.google.android.gms.internal.measurement.p3
    public final void f(T t) {
        this.f17171b.q(t);
        this.f17173d.j(t);
    }

    @Override // com.google.android.gms.internal.measurement.p3
    public final boolean g(T t, T t2) {
        if (!this.f17171b.k(t).equals(this.f17171b.k(t2))) {
            return false;
        }
        if (this.f17172c) {
            return this.f17173d.b(t).equals(this.f17173d.b(t2));
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.p3
    public final void h(T t, y4 y4Var) throws IOException {
        Iterator<Map.Entry<?, Object>> o = this.f17173d.b(t).o();
        while (o.hasNext()) {
            Map.Entry<?, Object> next = o.next();
            zzey zzeyVar = (zzey) next.getKey();
            if (zzeyVar.c() != zzip.MESSAGE || zzeyVar.d() || zzeyVar.e()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (next instanceof o2) {
                y4Var.f(zzeyVar.a(), ((o2) next).a().d());
            } else {
                y4Var.f(zzeyVar.a(), next.getValue());
            }
        }
        h4<?, ?> h4Var = this.f17171b;
        h4Var.m(h4Var.k(t), y4Var);
    }

    @Override // com.google.android.gms.internal.measurement.p3
    public final void i(T t, q3 q3Var, zzeq zzeqVar) throws IOException {
        boolean z;
        h4<?, ?> h4Var = this.f17171b;
        d2<?> d2Var = this.f17173d;
        Object o = h4Var.o(t);
        h2<?> i2 = d2Var.i(t);
        do {
            try {
                if (q3Var.a() == Integer.MAX_VALUE) {
                    return;
                }
                int b2 = q3Var.b();
                if (b2 == 11) {
                    int i3 = 0;
                    Object obj = null;
                    zzdu zzduVar = null;
                    while (q3Var.a() != Integer.MAX_VALUE) {
                        int b3 = q3Var.b();
                        if (b3 == 16) {
                            i3 = q3Var.p();
                            obj = d2Var.c(zzeqVar, this.a, i3);
                        } else if (b3 == 26) {
                            if (obj != null) {
                                d2Var.f(q3Var, obj, zzeqVar, i2);
                            } else {
                                zzduVar = q3Var.f();
                            }
                        } else if (!q3Var.c()) {
                            break;
                        }
                    }
                    if (q3Var.b() != 12) {
                        throw zzfo.e();
                    }
                    if (zzduVar != null) {
                        if (obj != null) {
                            d2Var.e(zzduVar, obj, zzeqVar, i2);
                        } else {
                            h4Var.e(o, i3, zzduVar);
                        }
                    }
                } else if ((b2 & 7) == 2) {
                    Object c2 = d2Var.c(zzeqVar, this.a, b2 >>> 3);
                    if (c2 != null) {
                        d2Var.f(q3Var, c2, zzeqVar, i2);
                    } else {
                        z = h4Var.j(o, q3Var);
                    }
                } else {
                    z = q3Var.c();
                }
                z = true;
            } finally {
                h4Var.n(t, o);
            }
        } while (z);
    }

    @Override // com.google.android.gms.internal.measurement.p3
    public final void j(T t, T t2) {
        r3.o(this.f17171b, t, t2);
        if (this.f17172c) {
            r3.m(this.f17173d, t, t2);
        }
    }
}
