package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;

@zzard
@TargetApi(16)
/* loaded from: classes2.dex */
public abstract class zzbgl extends zzbft {

    /* renamed from: i, reason: collision with root package name */
    private final zzbdk f14439i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f14440j;

    /* renamed from: k, reason: collision with root package name */
    private String f14441k;
    private boolean l;

    public zzbgl(zzbdf zzbdfVar) {
        super(zzbdfVar);
        this.f14441k = null;
        zzbdk zzbdkVar = new zzbdk();
        this.f14439i = zzbdkVar;
        zzbdkVar.c(new ja(this));
    }

    protected abstract zzhn C(String str);

    protected abstract int D();

    public final void E() {
        synchronized (this) {
            this.l = true;
            this.f14439i.a();
        }
    }

    public final zzbdk F() {
        return this.f14439i;
    }

    @Override // com.google.android.gms.internal.ads.zzbft
    public final void b() {
        synchronized (this) {
            this.f14440j = true;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbft, com.google.android.gms.common.api.Releasable
    public void c() {
        this.f14439i.i();
        super.c();
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00e0, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00e4, code lost:
    
        java.lang.Thread.sleep(r18);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00f5, code lost:
    
        throw new java.io.IOException("Interrupted sleep.");
     */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24, types: [long] */
    /* JADX WARN: Type inference failed for: r1v34 */
    @Override // com.google.android.gms.internal.ads.zzbft
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean y(java.lang.String r32) {
        /*
            Method dump skipped, instructions count: 388
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzbgl.y(java.lang.String):boolean");
    }

    @Override // com.google.android.gms.internal.ads.zzbft
    protected final String z(String str) {
        String valueOf = String.valueOf(super.z(str));
        return valueOf.length() != 0 ? "cache:".concat(valueOf) : new String("cache:");
    }
}
