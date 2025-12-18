package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes2.dex */
final class bw<T> implements lw<T> {
    private final zzdpk a;

    /* renamed from: b, reason: collision with root package name */
    private final cx<?, ?> f12369b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f12370c;

    /* renamed from: d, reason: collision with root package name */
    private final vu<?> f12371d;

    private bw(cx<?, ?> cxVar, vu<?> vuVar, zzdpk zzdpkVar) {
        this.f12369b = cxVar;
        this.f12370c = vuVar.h(zzdpkVar);
        this.f12371d = vuVar;
        this.a = zzdpkVar;
    }

    static <T> bw<T> k(cx<?, ?> cxVar, vu<?> vuVar, zzdpk zzdpkVar) {
        return new bw<>(cxVar, vuVar, zzdpkVar);
    }

    @Override // com.google.android.gms.internal.ads.lw
    public final void a(T t, T t2) {
        nw.h(this.f12369b, t, t2);
        if (this.f12370c) {
            nw.f(this.f12371d, t, t2);
        }
    }

    @Override // com.google.android.gms.internal.ads.lw
    public final boolean b(T t, T t2) {
        if (!this.f12369b.j(t).equals(this.f12369b.j(t2))) {
            return false;
        }
        if (this.f12370c) {
            return this.f12371d.i(t).equals(this.f12371d.i(t2));
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.lw
    public final T c() {
        return (T) this.a.d().a1();
    }

    @Override // com.google.android.gms.internal.ads.lw
    public final int d(T t) {
        int hashCode = this.f12369b.j(t).hashCode();
        return this.f12370c ? (hashCode * 53) + this.f12371d.i(t).hashCode() : hashCode;
    }

    @Override // com.google.android.gms.internal.ads.lw
    public final void e(T t, ux uxVar) throws IOException {
        Iterator<Map.Entry<?, Object>> e2 = this.f12371d.i(t).e();
        while (e2.hasNext()) {
            Map.Entry<?, Object> next = e2.next();
            zzdnu zzdnuVar = (zzdnu) next.getKey();
            if (zzdnuVar.s() != zzdrn.MESSAGE || zzdnuVar.t() || zzdnuVar.w()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (next instanceof iv) {
                uxVar.G(zzdnuVar.i(), ((iv) next).a().a());
            } else {
                uxVar.G(zzdnuVar.i(), next.getValue());
            }
        }
        cx<?, ?> cxVar = this.f12369b;
        cxVar.p(cxVar.j(t), uxVar);
    }

    @Override // com.google.android.gms.internal.ads.lw
    public final void f(T t) {
        this.f12369b.g(t);
        this.f12371d.g(t);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a8 A[EDGE_INSN: B:27:0x00a8->B:28:0x00a8 BREAK  A[LOOP:1: B:13:0x0062->B:21:0x0062], SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.lw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g(T r10, byte[] r11, int r12, int r13, com.google.android.gms.internal.ads.bu r14) throws java.io.IOException {
        /*
            r9 = this;
            r0 = r10
            com.google.android.gms.internal.ads.zzdob r0 = (com.google.android.gms.internal.ads.zzdob) r0
            com.google.android.gms.internal.ads.zzdqu r1 = r0.zzhhd
            com.google.android.gms.internal.ads.zzdqu r2 = com.google.android.gms.internal.ads.zzdqu.f()
            if (r1 != r2) goto L11
            com.google.android.gms.internal.ads.zzdqu r1 = com.google.android.gms.internal.ads.zzdqu.i()
            r0.zzhhd = r1
        L11:
            com.google.android.gms.internal.ads.zzdob$zzc r10 = (com.google.android.gms.internal.ads.zzdob.zzc) r10
            com.google.android.gms.internal.ads.yu<java.lang.Object> r0 = r10.zzhhj
            boolean r0 = r0.c()
            if (r0 == 0) goto L25
            com.google.android.gms.internal.ads.yu<java.lang.Object> r0 = r10.zzhhj
            java.lang.Object r0 = r0.clone()
            com.google.android.gms.internal.ads.yu r0 = (com.google.android.gms.internal.ads.yu) r0
            r10.zzhhj = r0
        L25:
            r10 = 0
            r0 = r10
        L27:
            if (r12 >= r13) goto Lb3
            int r4 = com.google.android.gms.internal.ads.au.h(r11, r12, r14)
            int r2 = r14.a
            r12 = 11
            r3 = 2
            if (r2 == r12) goto L60
            r12 = r2 & 7
            if (r12 != r3) goto L5b
            com.google.android.gms.internal.ads.vu<?> r12 = r9.f12371d
            com.google.android.gms.internal.ads.zzdno r0 = r14.f12362d
            com.google.android.gms.internal.ads.zzdpk r3 = r9.a
            int r5 = r2 >>> 3
            java.lang.Object r12 = r12.b(r0, r3, r5)
            r0 = r12
            com.google.android.gms.internal.ads.zzdob$zzd r0 = (com.google.android.gms.internal.ads.zzdob.zzd) r0
            if (r0 != 0) goto L52
            r3 = r11
            r5 = r13
            r6 = r1
            r7 = r14
            int r12 = com.google.android.gms.internal.ads.au.c(r2, r3, r4, r5, r6, r7)
            goto L27
        L52:
            com.google.android.gms.internal.ads.gw.b()
            java.lang.NoSuchMethodError r10 = new java.lang.NoSuchMethodError
            r10.<init>()
            throw r10
        L5b:
            int r12 = com.google.android.gms.internal.ads.au.a(r2, r11, r4, r13, r14)
            goto L27
        L60:
            r12 = 0
            r2 = r10
        L62:
            if (r4 >= r13) goto La8
            int r4 = com.google.android.gms.internal.ads.au.h(r11, r4, r14)
            int r5 = r14.a
            int r6 = r5 >>> 3
            r7 = r5 & 7
            if (r6 == r3) goto L8a
            r8 = 3
            if (r6 == r8) goto L74
            goto L9f
        L74:
            if (r0 != 0) goto L81
            if (r7 != r3) goto L9f
            int r4 = com.google.android.gms.internal.ads.au.m(r11, r4, r14)
            java.lang.Object r2 = r14.f12361c
            com.google.android.gms.internal.ads.zzdmr r2 = (com.google.android.gms.internal.ads.zzdmr) r2
            goto L62
        L81:
            com.google.android.gms.internal.ads.gw.b()
            java.lang.NoSuchMethodError r10 = new java.lang.NoSuchMethodError
            r10.<init>()
            throw r10
        L8a:
            if (r7 != 0) goto L9f
            int r4 = com.google.android.gms.internal.ads.au.h(r11, r4, r14)
            int r12 = r14.a
            com.google.android.gms.internal.ads.vu<?> r0 = r9.f12371d
            com.google.android.gms.internal.ads.zzdno r5 = r14.f12362d
            com.google.android.gms.internal.ads.zzdpk r6 = r9.a
            java.lang.Object r0 = r0.b(r5, r6, r12)
            com.google.android.gms.internal.ads.zzdob$zzd r0 = (com.google.android.gms.internal.ads.zzdob.zzd) r0
            goto L62
        L9f:
            r6 = 12
            if (r5 == r6) goto La8
            int r4 = com.google.android.gms.internal.ads.au.a(r5, r11, r4, r13, r14)
            goto L62
        La8:
            if (r2 == 0) goto Lb0
            int r12 = r12 << 3
            r12 = r12 | r3
            r1.k(r12, r2)
        Lb0:
            r12 = r4
            goto L27
        Lb3:
            if (r12 != r13) goto Lb6
            return
        Lb6:
            com.google.android.gms.internal.ads.zzdok r10 = com.google.android.gms.internal.ads.zzdok.g()
            goto Lbc
        Lbb:
            throw r10
        Lbc:
            goto Lbb
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.bw.g(java.lang.Object, byte[], int, int, com.google.android.gms.internal.ads.bu):void");
    }

    @Override // com.google.android.gms.internal.ads.lw
    public final void h(T t, kw kwVar, zzdno zzdnoVar) throws IOException {
        boolean z;
        cx<?, ?> cxVar = this.f12369b;
        vu<?> vuVar = this.f12371d;
        Object k2 = cxVar.k(t);
        yu<?> j2 = vuVar.j(t);
        do {
            try {
                if (kwVar.N() == Integer.MAX_VALUE) {
                    return;
                }
                int tag = kwVar.getTag();
                if (tag == 11) {
                    int i2 = 0;
                    Object obj = null;
                    zzdmr zzdmrVar = null;
                    while (kwVar.N() != Integer.MAX_VALUE) {
                        int tag2 = kwVar.getTag();
                        if (tag2 == 16) {
                            i2 = kwVar.V();
                            obj = vuVar.b(zzdnoVar, this.a, i2);
                        } else if (tag2 == 26) {
                            if (obj != null) {
                                vuVar.e(kwVar, obj, zzdnoVar, j2);
                            } else {
                                zzdmrVar = kwVar.T();
                            }
                        } else if (!kwVar.S()) {
                            break;
                        }
                    }
                    if (kwVar.getTag() != 12) {
                        throw zzdok.e();
                    }
                    if (zzdmrVar != null) {
                        if (obj != null) {
                            vuVar.d(zzdmrVar, obj, zzdnoVar, j2);
                        } else {
                            cxVar.b(k2, i2, zzdmrVar);
                        }
                    }
                } else if ((tag & 7) == 2) {
                    Object b2 = vuVar.b(zzdnoVar, this.a, tag >>> 3);
                    if (b2 != null) {
                        vuVar.e(kwVar, b2, zzdnoVar, j2);
                    } else {
                        z = cxVar.f(k2, kwVar);
                    }
                } else {
                    z = kwVar.S();
                }
                z = true;
            } finally {
                cxVar.r(t, k2);
            }
        } while (z);
    }

    @Override // com.google.android.gms.internal.ads.lw
    public final int i(T t) {
        cx<?, ?> cxVar = this.f12369b;
        int l = cxVar.l(cxVar.j(t)) + 0;
        return this.f12370c ? l + this.f12371d.i(t).o() : l;
    }

    @Override // com.google.android.gms.internal.ads.lw
    public final boolean j(T t) {
        return this.f12371d.i(t).d();
    }
}
