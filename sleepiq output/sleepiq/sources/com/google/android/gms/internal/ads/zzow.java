package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Stack;

/* loaded from: classes2.dex */
public final class zzow implements zznn, zznu {
    private static final zznq a = new k20();

    /* renamed from: b, reason: collision with root package name */
    private static final int f16542b = zzsy.i("qt  ");

    /* renamed from: g, reason: collision with root package name */
    private int f16547g;

    /* renamed from: h, reason: collision with root package name */
    private int f16548h;

    /* renamed from: i, reason: collision with root package name */
    private long f16549i;

    /* renamed from: j, reason: collision with root package name */
    private int f16550j;

    /* renamed from: k, reason: collision with root package name */
    private zzst f16551k;
    private int l;
    private int m;
    private zznp n;
    private l20[] o;
    private long p;
    private boolean q;

    /* renamed from: e, reason: collision with root package name */
    private final zzst f16545e = new zzst(16);

    /* renamed from: f, reason: collision with root package name */
    private final Stack<z10> f16546f = new Stack<>();

    /* renamed from: c, reason: collision with root package name */
    private final zzst f16543c = new zzst(zzsq.a);

    /* renamed from: d, reason: collision with root package name */
    private final zzst f16544d = new zzst(4);

    private final void i(long j2) throws zzlm {
        zzpa b2;
        while (!this.f16546f.isEmpty() && this.f16546f.peek().Q0 == j2) {
            z10 pop = this.f16546f.pop();
            if (pop.P0 == y10.B) {
                long j3 = -9223372036854775807L;
                ArrayList arrayList = new ArrayList();
                zzpo zzpoVar = null;
                zznr zznrVar = new zznr();
                a20 d2 = pop.d(y10.A0);
                if (d2 != null && (zzpoVar = b20.d(d2, this.q)) != null) {
                    zznrVar.a(zzpoVar);
                }
                for (int i2 = 0; i2 < pop.S0.size(); i2++) {
                    z10 z10Var = pop.S0.get(i2);
                    if (z10Var.P0 == y10.D && (b2 = b20.b(z10Var, pop.d(y10.C), -9223372036854775807L, null, this.q)) != null) {
                        n20 c2 = b20.c(b2, z10Var.e(y10.E).e(y10.F).e(y10.G), zznrVar);
                        if (c2.a != 0) {
                            l20 l20Var = new l20(b2, c2, this.n.y(i2, b2.f16557b));
                            zzlh j4 = b2.f16561f.j(c2.f13015d + 30);
                            if (b2.f16557b == 1) {
                                if (zznrVar.c()) {
                                    j4 = j4.k(zznrVar.f16525c, zznrVar.f16526d);
                                }
                                if (zzpoVar != null) {
                                    j4 = j4.a(zzpoVar);
                                }
                            }
                            l20Var.f12907c.a(j4);
                            j3 = Math.max(j3, b2.f16560e);
                            arrayList.add(l20Var);
                        }
                    }
                }
                this.p = j3;
                this.o = (l20[]) arrayList.toArray(new l20[arrayList.size()]);
                this.n.d();
                this.n.z(this);
                this.f16546f.clear();
                this.f16547g = 2;
            } else if (!this.f16546f.isEmpty()) {
                this.f16546f.peek().S0.add(pop);
            }
        }
        if (this.f16547g != 2) {
            j();
        }
    }

    private final void j() {
        this.f16547g = 0;
        this.f16550j = 0;
    }

    @Override // com.google.android.gms.internal.ads.zznu
    public final long a(long j2) {
        long j3 = Long.MAX_VALUE;
        for (l20 l20Var : this.o) {
            n20 n20Var = l20Var.f12906b;
            int a2 = n20Var.a(j2);
            if (a2 == -1) {
                a2 = n20Var.b(j2);
            }
            long j4 = n20Var.f13013b[a2];
            if (j4 < j3) {
                j3 = j4;
            }
        }
        return j3;
    }

    @Override // com.google.android.gms.internal.ads.zznu
    public final boolean b() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zznn
    public final void c() {
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x018a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0006 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0295 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0006 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.zznn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int d(com.google.android.gms.internal.ads.zzno r24, com.google.android.gms.internal.ads.zznt r25) throws java.io.IOException, java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 662
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzow.d(com.google.android.gms.internal.ads.zzno, com.google.android.gms.internal.ads.zznt):int");
    }

    @Override // com.google.android.gms.internal.ads.zznn
    public final void e(zznp zznpVar) {
        this.n = zznpVar;
    }

    @Override // com.google.android.gms.internal.ads.zznu
    public final long f() {
        return this.p;
    }

    @Override // com.google.android.gms.internal.ads.zznn
    public final boolean g(zzno zznoVar) throws IOException, InterruptedException {
        return m20.a(zznoVar);
    }

    @Override // com.google.android.gms.internal.ads.zznn
    public final void h(long j2, long j3) {
        this.f16546f.clear();
        this.f16550j = 0;
        this.l = 0;
        this.m = 0;
        if (j2 == 0) {
            j();
            return;
        }
        l20[] l20VarArr = this.o;
        if (l20VarArr != null) {
            for (l20 l20Var : l20VarArr) {
                n20 n20Var = l20Var.f12906b;
                int a2 = n20Var.a(j3);
                if (a2 == -1) {
                    a2 = n20Var.b(j3);
                }
                l20Var.f12908d = a2;
            }
        }
    }
}
