package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzx;
import com.google.android.gms.measurement.internal.zzha;

/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* loaded from: classes2.dex */
final class o extends zzx.a {

    /* renamed from: j, reason: collision with root package name */
    private final /* synthetic */ zzha f17230j;

    /* renamed from: k, reason: collision with root package name */
    private final /* synthetic */ zzx f17231k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    o(zzx zzxVar, zzha zzhaVar) {
        super(zzxVar);
        this.f17231k = zzxVar;
        this.f17230j = zzhaVar;
    }

    /* JADX WARN: Incorrect condition in loop: B:3:0x000b */
    @Override // com.google.android.gms.internal.measurement.zzx.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final void a() throws android.os.RemoteException {
        /*
            r4 = this;
            r0 = 0
        L1:
            com.google.android.gms.internal.measurement.zzx r1 = r4.f17231k
            java.util.List r1 = com.google.android.gms.internal.measurement.zzx.N(r1)
            int r1 = r1.size()
            if (r0 >= r1) goto L32
            com.google.android.gms.measurement.internal.zzha r1 = r4.f17230j
            com.google.android.gms.internal.measurement.zzx r2 = r4.f17231k
            java.util.List r2 = com.google.android.gms.internal.measurement.zzx.N(r2)
            java.lang.Object r2 = r2.get(r0)
            android.util.Pair r2 = (android.util.Pair) r2
            java.lang.Object r2 = r2.first
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L2f
            com.google.android.gms.internal.measurement.zzx r0 = r4.f17231k
            java.lang.String r0 = com.google.android.gms.internal.measurement.zzx.z(r0)
            java.lang.String r1 = "OnEventListener already registered."
            android.util.Log.w(r0, r1)
            return
        L2f:
            int r0 = r0 + 1
            goto L1
        L32:
            com.google.android.gms.internal.measurement.zzx$b r0 = new com.google.android.gms.internal.measurement.zzx$b
            com.google.android.gms.measurement.internal.zzha r1 = r4.f17230j
            r0.<init>(r1)
            com.google.android.gms.internal.measurement.zzx r1 = r4.f17231k
            java.util.List r1 = com.google.android.gms.internal.measurement.zzx.N(r1)
            android.util.Pair r2 = new android.util.Pair
            com.google.android.gms.measurement.internal.zzha r3 = r4.f17230j
            r2.<init>(r3, r0)
            r1.add(r2)
            com.google.android.gms.internal.measurement.zzx r1 = r4.f17231k
            com.google.android.gms.internal.measurement.zzm r1 = com.google.android.gms.internal.measurement.zzx.F(r1)
            r1.registerOnMeasurementEventListener(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.o.a():void");
    }
}
