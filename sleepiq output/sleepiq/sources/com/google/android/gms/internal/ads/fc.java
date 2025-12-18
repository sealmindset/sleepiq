package com.google.android.gms.internal.ads;

import java.util.Set;

/* loaded from: classes2.dex */
final class fc implements zzboo {
    private zzbop a;

    /* renamed from: b, reason: collision with root package name */
    private zzdtu<zzaga> f12580b;

    /* renamed from: c, reason: collision with root package name */
    private zzdtu<Runnable> f12581c;

    /* renamed from: d, reason: collision with root package name */
    private zzdtu<zzcxu> f12582d;

    /* renamed from: e, reason: collision with root package name */
    private zzdtu<zzcxm> f12583e;

    /* renamed from: f, reason: collision with root package name */
    private zzdtu<Set<zzbuz<zzbrx>>> f12584f;

    /* renamed from: g, reason: collision with root package name */
    private zzdtu<zzbry> f12585g;

    /* renamed from: h, reason: collision with root package name */
    private zzdtu<Set<zzbuz<zzbsr>>> f12586h;

    /* renamed from: i, reason: collision with root package name */
    private zzdtu<zzbso> f12587i;

    /* renamed from: j, reason: collision with root package name */
    private zzdtu<String> f12588j;

    /* renamed from: k, reason: collision with root package name */
    private zzdtu<zzbol> f12589k;
    private final /* synthetic */ dc l;

    private fc(dc dcVar, zzbpr zzbprVar, zzbop zzbopVar) {
        zzdtu zzdtuVar;
        zzdtu zzdtuVar2;
        zzdtu zzdtuVar3;
        zzdtu zzdtuVar4;
        zzdtu zzdtuVar5;
        zzdtu zzdtuVar6;
        zzdtu zzdtuVar7;
        zzdtu zzdtuVar8;
        zzdtu zzdtuVar9;
        zzdtu zzdtuVar10;
        this.l = dcVar;
        this.a = zzbopVar;
        this.f12580b = new zzbor(zzbopVar);
        this.f12581c = new zzboq(zzbopVar);
        this.f12582d = zzbpu.a(zzbprVar);
        this.f12583e = zzbps.a(zzbprVar);
        zzdts a = zzdtq.a(0, 2);
        zzdtuVar = dcVar.F1;
        zzdts b2 = a.b(zzdtuVar);
        zzdtuVar2 = dcVar.G1;
        zzdtq c2 = b2.b(zzdtuVar2).c();
        this.f12584f = c2;
        this.f12585g = zzdth.a(zzbsd.a(c2));
        zzdts a2 = zzdtq.a(4, 3);
        zzdtuVar3 = dcVar.T1;
        zzdts a3 = a2.a(zzdtuVar3);
        zzdtuVar4 = dcVar.U1;
        zzdts a4 = a3.a(zzdtuVar4);
        zzdtuVar5 = dcVar.V1;
        zzdts a5 = a4.a(zzdtuVar5);
        zzdtuVar6 = dcVar.f2;
        zzdts b3 = a5.b(zzdtuVar6);
        zzdtuVar7 = dcVar.g2;
        zzdts b4 = b3.b(zzdtuVar7);
        zzdtuVar8 = dcVar.h2;
        zzdts b5 = b4.b(zzdtuVar8);
        zzdtuVar9 = dcVar.W1;
        zzdtq c3 = b5.a(zzdtuVar9).c();
        this.f12586h = c3;
        this.f12587i = zzdth.a(zzbsq.a(c3));
        this.f12588j = zzbpt.a(zzbprVar);
        zzdtu<zzaga> zzdtuVar11 = this.f12580b;
        zzdtu<Runnable> zzdtuVar12 = this.f12581c;
        zzdtuVar10 = dcVar.n2.f14497c;
        this.f12589k = zzdth.a(new zzbos(zzdtuVar11, zzdtuVar12, zzdtuVar10, this.f12582d, this.f12583e, this.f12585g, this.f12587i, this.f12588j));
    }

    @Override // com.google.android.gms.internal.ads.zzboo
    public final zzbnf a() {
        return (zzbnf) zzdto.b(this.f12589k.get(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
