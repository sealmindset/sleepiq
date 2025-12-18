package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzdob;

/* loaded from: classes2.dex */
final class pv implements mw {
    private static final yv a = new rv();

    /* renamed from: b, reason: collision with root package name */
    private final yv f13189b;

    public pv() {
        this(new sv(fv.c(), c()));
    }

    private static boolean b(xv xvVar) {
        return xvVar.c() == zzdob.zze.f16029i;
    }

    private static yv c() {
        try {
            return (yv) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            return a;
        }
    }

    @Override // com.google.android.gms.internal.ads.mw
    public final <T> lw<T> a(Class<T> cls) {
        nw.L(cls);
        xv a2 = this.f13189b.a(cls);
        return a2.a() ? zzdob.class.isAssignableFrom(cls) ? bw.k(nw.s(), xu.b(), a2.b()) : bw.k(nw.q(), xu.c(), a2.b()) : zzdob.class.isAssignableFrom(cls) ? b(a2) ? aw.p(cls, a2, ew.b(), kv.d(), nw.s(), xu.b(), wv.b()) : aw.p(cls, a2, ew.b(), kv.d(), nw.s(), null, wv.b()) : b(a2) ? aw.p(cls, a2, ew.a(), kv.c(), nw.q(), xu.c(), wv.a()) : aw.p(cls, a2, ew.a(), kv.c(), nw.r(), null, wv.a());
    }

    private pv(yv yvVar) {
        this.f13189b = (yv) zzdod.d(yvVar, "messageInfoFactory");
    }
}
