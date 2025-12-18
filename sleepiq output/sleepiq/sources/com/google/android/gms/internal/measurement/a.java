package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.zzx;

/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* loaded from: classes2.dex */
final class a extends zzx.a {

    /* renamed from: j, reason: collision with root package name */
    private final /* synthetic */ String f17122j;

    /* renamed from: k, reason: collision with root package name */
    private final /* synthetic */ String f17123k;
    private final /* synthetic */ Context l;
    private final /* synthetic */ Bundle m;
    private final /* synthetic */ zzx n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    a(zzx zzxVar, String str, String str2, Context context, Bundle bundle) {
        super(zzxVar);
        this.n = zzxVar;
        this.f17122j = str;
        this.f17123k = str2;
        this.l = context;
        this.m = bundle;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0052 A[Catch: RemoteException -> 0x009e, TryCatch #0 {RemoteException -> 0x009e, blocks: (B:3:0x0002, B:5:0x0019, B:6:0x002a, B:11:0x003f, B:13:0x0052, B:16:0x005e, B:18:0x006c, B:22:0x0081), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005e A[Catch: RemoteException -> 0x009e, TryCatch #0 {RemoteException -> 0x009e, blocks: (B:3:0x0002, B:5:0x0019, B:6:0x002a, B:11:0x003f, B:13:0x0052, B:16:0x005e, B:18:0x006c, B:22:0x0081), top: B:2:0x0002 }] */
    @Override // com.google.android.gms.internal.measurement.zzx.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a() {
        /*
            r14 = this;
            r0 = 0
            r1 = 1
            com.google.android.gms.internal.measurement.zzx r2 = r14.n     // Catch: android.os.RemoteException -> L9e
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: android.os.RemoteException -> L9e
            r3.<init>()     // Catch: android.os.RemoteException -> L9e
            com.google.android.gms.internal.measurement.zzx.g(r2, r3)     // Catch: android.os.RemoteException -> L9e
            com.google.android.gms.internal.measurement.zzx r2 = r14.n     // Catch: android.os.RemoteException -> L9e
            java.lang.String r3 = r14.f17122j     // Catch: android.os.RemoteException -> L9e
            java.lang.String r4 = r14.f17123k     // Catch: android.os.RemoteException -> L9e
            boolean r2 = com.google.android.gms.internal.measurement.zzx.y(r2, r3, r4)     // Catch: android.os.RemoteException -> L9e
            r3 = 0
            if (r2 == 0) goto L27
            java.lang.String r3 = r14.f17123k     // Catch: android.os.RemoteException -> L9e
            java.lang.String r2 = r14.f17122j     // Catch: android.os.RemoteException -> L9e
            com.google.android.gms.internal.measurement.zzx r4 = r14.n     // Catch: android.os.RemoteException -> L9e
            java.lang.String r4 = com.google.android.gms.internal.measurement.zzx.z(r4)     // Catch: android.os.RemoteException -> L9e
            r10 = r2
            r11 = r3
            r9 = r4
            goto L2a
        L27:
            r9 = r3
            r10 = r9
            r11 = r10
        L2a:
            android.content.Context r2 = r14.l     // Catch: android.os.RemoteException -> L9e
            com.google.android.gms.internal.measurement.zzx.H(r2)     // Catch: android.os.RemoteException -> L9e
            java.lang.Boolean r2 = com.google.android.gms.internal.measurement.zzx.X()     // Catch: android.os.RemoteException -> L9e
            boolean r2 = r2.booleanValue()     // Catch: android.os.RemoteException -> L9e
            if (r2 != 0) goto L3e
            if (r10 == 0) goto L3c
            goto L3e
        L3c:
            r2 = 0
            goto L3f
        L3e:
            r2 = 1
        L3f:
            com.google.android.gms.internal.measurement.zzx r3 = r14.n     // Catch: android.os.RemoteException -> L9e
            android.content.Context r4 = r14.l     // Catch: android.os.RemoteException -> L9e
            com.google.android.gms.internal.measurement.zzm r4 = r3.b(r4, r2)     // Catch: android.os.RemoteException -> L9e
            com.google.android.gms.internal.measurement.zzx.c(r3, r4)     // Catch: android.os.RemoteException -> L9e
            com.google.android.gms.internal.measurement.zzx r3 = r14.n     // Catch: android.os.RemoteException -> L9e
            com.google.android.gms.internal.measurement.zzm r3 = com.google.android.gms.internal.measurement.zzx.F(r3)     // Catch: android.os.RemoteException -> L9e
            if (r3 != 0) goto L5e
            com.google.android.gms.internal.measurement.zzx r2 = r14.n     // Catch: android.os.RemoteException -> L9e
            java.lang.String r2 = com.google.android.gms.internal.measurement.zzx.z(r2)     // Catch: android.os.RemoteException -> L9e
            java.lang.String r3 = "Failed to connect to measurement client."
            android.util.Log.w(r2, r3)     // Catch: android.os.RemoteException -> L9e
            return
        L5e:
            android.content.Context r3 = r14.l     // Catch: android.os.RemoteException -> L9e
            int r3 = com.google.android.gms.internal.measurement.zzx.K(r3)     // Catch: android.os.RemoteException -> L9e
            android.content.Context r4 = r14.l     // Catch: android.os.RemoteException -> L9e
            int r4 = com.google.android.gms.internal.measurement.zzx.O(r4)     // Catch: android.os.RemoteException -> L9e
            if (r2 == 0) goto L77
            int r2 = java.lang.Math.max(r3, r4)     // Catch: android.os.RemoteException -> L9e
            if (r4 >= r3) goto L74
            r3 = 1
            goto L75
        L74:
            r3 = 0
        L75:
            r8 = r3
            goto L81
        L77:
            if (r3 <= 0) goto L7a
            r4 = r3
        L7a:
            if (r3 <= 0) goto L7e
            r2 = 1
            goto L7f
        L7e:
            r2 = 0
        L7f:
            r8 = r2
            r2 = r4
        L81:
            com.google.android.gms.internal.measurement.zzv r13 = new com.google.android.gms.internal.measurement.zzv     // Catch: android.os.RemoteException -> L9e
            r4 = 18202(0x471a, double:8.993E-320)
            long r6 = (long) r2     // Catch: android.os.RemoteException -> L9e
            android.os.Bundle r12 = r14.m     // Catch: android.os.RemoteException -> L9e
            r3 = r13
            r3.<init>(r4, r6, r8, r9, r10, r11, r12)     // Catch: android.os.RemoteException -> L9e
            com.google.android.gms.internal.measurement.zzx r2 = r14.n     // Catch: android.os.RemoteException -> L9e
            com.google.android.gms.internal.measurement.zzm r2 = com.google.android.gms.internal.measurement.zzx.F(r2)     // Catch: android.os.RemoteException -> L9e
            android.content.Context r3 = r14.l     // Catch: android.os.RemoteException -> L9e
            com.google.android.gms.dynamic.IObjectWrapper r3 = com.google.android.gms.dynamic.ObjectWrapper.E0(r3)     // Catch: android.os.RemoteException -> L9e
            long r4 = r14.f17581f     // Catch: android.os.RemoteException -> L9e
            r2.initialize(r3, r13, r4)     // Catch: android.os.RemoteException -> L9e
            return
        L9e:
            r2 = move-exception
            com.google.android.gms.internal.measurement.zzx r3 = r14.n
            com.google.android.gms.internal.measurement.zzx.n(r3, r2, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.a.a():void");
    }
}
