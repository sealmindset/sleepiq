package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.zzj;

/* loaded from: classes2.dex */
final class th implements zzj {

    /* renamed from: f, reason: collision with root package name */
    private final /* synthetic */ zzcdn f13355f;

    th(zzcdn zzcdnVar) {
        this.f13355f = zzcdnVar;
    }

    @Override // com.google.android.gms.ads.internal.zzj
    public final void zzlc() {
        zzbtb zzbtbVar;
        zzbtbVar = this.f13355f.f15107h;
        zzbtbVar.onPause();
    }

    @Override // com.google.android.gms.ads.internal.zzj
    public final void zzld() {
        zzbtb zzbtbVar;
        zzbtbVar = this.f13355f.f15107h;
        zzbtbVar.onResume();
    }
}
