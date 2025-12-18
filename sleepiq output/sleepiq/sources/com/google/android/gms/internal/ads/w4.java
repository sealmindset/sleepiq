package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.zzk;

/* loaded from: classes2.dex */
final class w4 extends zzawv {
    private final /* synthetic */ zzawm a;

    w4(zzawm zzawmVar) {
        this.a = zzawmVar;
    }

    @Override // com.google.android.gms.internal.ads.zzawv
    public final void zzto() {
        Context context;
        zzbai zzbaiVar;
        Object obj;
        zzacy zzacyVar;
        context = this.a.f14221f;
        zzbaiVar = this.a.f14222g;
        zzacx zzacxVar = new zzacx(context, zzbaiVar.f14326f);
        obj = this.a.a;
        synchronized (obj) {
            try {
                zzk.zzlp();
                zzacyVar = this.a.f14223h;
                zzada.a(zzacyVar, zzacxVar);
            } catch (IllegalArgumentException e2) {
                zzbad.d("Cannot config CSI reporter.", e2);
            }
        }
    }
}
