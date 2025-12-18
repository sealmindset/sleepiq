package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes2.dex */
final class u5 implements Runnable {

    /* renamed from: f, reason: collision with root package name */
    private final /* synthetic */ boolean f17976f;

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ zzig f17977g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ zzig f17978h;

    /* renamed from: i, reason: collision with root package name */
    private final /* synthetic */ zzif f17979i;

    u5(zzif zzifVar, boolean z, zzig zzigVar, zzig zzigVar2) {
        this.f17979i = zzifVar;
        this.f17976f = z;
        this.f17977g = zzigVar;
        this.f17978h = zzigVar2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0061, code lost:
    
        if (com.google.android.gms.measurement.internal.zzkk.t0(r10.f17977g.a, r10.f17978h.a) != false) goto L27;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r10 = this;
            com.google.android.gms.measurement.internal.zzif r0 = r10.f17979i
            com.google.android.gms.measurement.internal.zzx r0 = r0.n()
            com.google.android.gms.measurement.internal.zzif r1 = r10.f17979i
            com.google.android.gms.measurement.internal.zzeq r1 = r1.q()
            java.lang.String r1 = r1.C()
            boolean r0 = r0.T(r1)
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L2f
            boolean r0 = r10.f17976f
            if (r0 == 0) goto L24
            com.google.android.gms.measurement.internal.zzif r0 = r10.f17979i
            com.google.android.gms.measurement.internal.zzig r0 = r0.f18183c
            if (r0 == 0) goto L24
            r0 = 1
            goto L25
        L24:
            r0 = 0
        L25:
            if (r0 == 0) goto L3d
            com.google.android.gms.measurement.internal.zzif r3 = r10.f17979i
            com.google.android.gms.measurement.internal.zzig r4 = r3.f18183c
            com.google.android.gms.measurement.internal.zzif.H(r3, r4, r2)
            goto L3d
        L2f:
            boolean r0 = r10.f17976f
            if (r0 == 0) goto L3c
            com.google.android.gms.measurement.internal.zzif r0 = r10.f17979i
            com.google.android.gms.measurement.internal.zzig r3 = r0.f18183c
            if (r3 == 0) goto L3c
            com.google.android.gms.measurement.internal.zzif.H(r0, r3, r2)
        L3c:
            r0 = 0
        L3d:
            com.google.android.gms.measurement.internal.zzig r3 = r10.f17977g
            if (r3 == 0) goto L63
            long r4 = r3.f18190c
            com.google.android.gms.measurement.internal.zzig r6 = r10.f17978h
            long r7 = r6.f18190c
            int r9 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r9 != 0) goto L63
            java.lang.String r3 = r3.f18189b
            java.lang.String r4 = r6.f18189b
            boolean r3 = com.google.android.gms.measurement.internal.zzkk.t0(r3, r4)
            if (r3 == 0) goto L63
            com.google.android.gms.measurement.internal.zzig r3 = r10.f17977g
            java.lang.String r3 = r3.a
            com.google.android.gms.measurement.internal.zzig r4 = r10.f17978h
            java.lang.String r4 = r4.a
            boolean r3 = com.google.android.gms.measurement.internal.zzkk.t0(r3, r4)
            if (r3 != 0) goto L64
        L63:
            r1 = 1
        L64:
            if (r1 == 0) goto Lcf
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            com.google.android.gms.measurement.internal.zzig r3 = r10.f17978h
            com.google.android.gms.measurement.internal.zzif.I(r3, r1, r2)
            com.google.android.gms.measurement.internal.zzig r2 = r10.f17977g
            if (r2 == 0) goto L8f
            java.lang.String r2 = r2.a
            if (r2 == 0) goto L7d
            java.lang.String r3 = "_pn"
            r1.putString(r3, r2)
        L7d:
            com.google.android.gms.measurement.internal.zzig r2 = r10.f17977g
            java.lang.String r2 = r2.f18189b
            java.lang.String r3 = "_pc"
            r1.putString(r3, r2)
            com.google.android.gms.measurement.internal.zzig r2 = r10.f17977g
            long r2 = r2.f18190c
            java.lang.String r4 = "_pi"
            r1.putLong(r4, r2)
        L8f:
            com.google.android.gms.measurement.internal.zzif r2 = r10.f17979i
            com.google.android.gms.measurement.internal.zzx r2 = r2.n()
            com.google.android.gms.measurement.internal.zzif r3 = r10.f17979i
            com.google.android.gms.measurement.internal.zzeq r3 = r3.q()
            java.lang.String r3 = r3.C()
            boolean r2 = r2.T(r3)
            if (r2 == 0) goto Lc2
            if (r0 == 0) goto Lc2
            com.google.android.gms.measurement.internal.zzif r0 = r10.f17979i
            com.google.android.gms.measurement.internal.zzjl r0 = r0.u()
            com.google.android.gms.measurement.internal.y6 r0 = r0.f18204e
            long r2 = r0.e()
            r4 = 0
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 <= 0) goto Lc2
            com.google.android.gms.measurement.internal.zzif r0 = r10.f17979i
            com.google.android.gms.measurement.internal.zzkk r0 = r0.l()
            r0.J(r1, r2)
        Lc2:
            com.google.android.gms.measurement.internal.zzif r0 = r10.f17979i
            com.google.android.gms.measurement.internal.zzhc r0 = r0.p()
            java.lang.String r2 = "auto"
            java.lang.String r3 = "_vs"
            r0.u0(r2, r3, r1)
        Lcf:
            com.google.android.gms.measurement.internal.zzif r0 = r10.f17979i
            com.google.android.gms.measurement.internal.zzig r1 = r10.f17978h
            r0.f18183c = r1
            com.google.android.gms.measurement.internal.zzik r0 = r0.r()
            com.google.android.gms.measurement.internal.zzig r1 = r10.f17978h
            r0.N(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.u5.run():void");
    }
}
