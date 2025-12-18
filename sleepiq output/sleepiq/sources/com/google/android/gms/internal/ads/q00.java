package com.google.android.gms.internal.ads;

import android.util.Log;

/* loaded from: classes2.dex */
final class q00 {
    public final zzqj a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f13200b;

    /* renamed from: c, reason: collision with root package name */
    public final int f13201c;

    /* renamed from: d, reason: collision with root package name */
    public final zzqw[] f13202d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean[] f13203e;

    /* renamed from: f, reason: collision with root package name */
    public final long f13204f;

    /* renamed from: g, reason: collision with root package name */
    public int f13205g;

    /* renamed from: h, reason: collision with root package name */
    public long f13206h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f13207i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f13208j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f13209k;
    public q00 l;
    public zzrr m;
    private final zzlo[] n;
    private final zzlp[] o;
    private final zzrp p;
    private final zzll q;
    private final zzql r;
    private zzrr s;

    public q00(zzlo[] zzloVarArr, zzlp[] zzlpVarArr, long j2, zzrp zzrpVar, zzll zzllVar, zzql zzqlVar, Object obj, int i2, int i3, boolean z, long j3) {
        this.n = zzloVarArr;
        this.o = zzlpVarArr;
        this.f13204f = j2;
        this.p = zzrpVar;
        this.q = zzllVar;
        this.r = zzqlVar;
        this.f13200b = zzsk.d(obj);
        this.f13201c = i2;
        this.f13205g = i3;
        this.f13207i = z;
        this.f13206h = j3;
        this.f13202d = new zzqw[zzloVarArr.length];
        this.f13203e = new boolean[zzloVarArr.length];
        this.a = zzqlVar.b(i3, zzllVar.b());
    }

    public final void a() {
        try {
            this.r.c(this.a);
        } catch (RuntimeException e2) {
            Log.e("ExoPlayerImplInternal", "Period release failed.", e2);
        }
    }

    public final long b(long j2, boolean z, boolean[] zArr) {
        zzro zzroVar = this.m.f16676b;
        int i2 = 0;
        while (true) {
            boolean z2 = true;
            if (i2 >= zzroVar.a) {
                break;
            }
            boolean[] zArr2 = this.f13203e;
            if (z || !this.m.a(this.s, i2)) {
                z2 = false;
            }
            zArr2[i2] = z2;
            i2++;
        }
        long c2 = this.a.c(zzroVar.b(), this.f13203e, this.f13202d, zArr, j2);
        this.s = this.m;
        this.f13209k = false;
        int i3 = 0;
        while (true) {
            zzqw[] zzqwVarArr = this.f13202d;
            if (i3 >= zzqwVarArr.length) {
                this.q.g(this.n, this.m.a, zzroVar);
                return c2;
            }
            if (zzqwVarArr[i3] != null) {
                zzsk.e(zzroVar.a(i3) != null);
                this.f13209k = true;
            } else {
                zzsk.e(zzroVar.a(i3) == null);
            }
            i3++;
        }
    }

    public final void c(int i2, boolean z) {
        this.f13205g = i2;
        this.f13207i = z;
    }

    public final long d(long j2, boolean z) {
        return b(j2, false, new boolean[this.n.length]);
    }

    public final long e() {
        return this.f13204f - this.f13206h;
    }

    public final boolean f() {
        if (this.f13208j) {
            return !this.f13209k || this.a.r() == Long.MIN_VALUE;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x002a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean g() throws com.google.android.gms.internal.ads.zzku {
        /*
            r6 = this;
            com.google.android.gms.internal.ads.zzrp r0 = r6.p
            com.google.android.gms.internal.ads.zzlp[] r1 = r6.o
            com.google.android.gms.internal.ads.zzqj r2 = r6.a
            com.google.android.gms.internal.ads.zzrb r2 = r2.l()
            com.google.android.gms.internal.ads.zzrr r0 = r0.b(r1, r2)
            com.google.android.gms.internal.ads.zzrr r1 = r6.s
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L16
        L14:
            r1 = 0
            goto L28
        L16:
            r4 = 0
        L17:
            com.google.android.gms.internal.ads.zzro r5 = r0.f16676b
            int r5 = r5.a
            if (r4 >= r5) goto L27
            boolean r5 = r0.a(r1, r4)
            if (r5 != 0) goto L24
            goto L14
        L24:
            int r4 = r4 + 1
            goto L17
        L27:
            r1 = 1
        L28:
            if (r1 == 0) goto L2b
            return r3
        L2b:
            r6.m = r0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.q00.g():boolean");
    }
}
