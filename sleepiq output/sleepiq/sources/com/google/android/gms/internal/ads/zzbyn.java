package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.MotionEvent;
import android.view.View;
import com.google.android.gms.ads.internal.zzk;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executor;

/* loaded from: classes2.dex */
public final class zzbyn extends zzbpc {

    /* renamed from: f, reason: collision with root package name */
    private final Executor f14856f;

    /* renamed from: g, reason: collision with root package name */
    private final zzbyt f14857g;

    /* renamed from: h, reason: collision with root package name */
    private final zzbzb f14858h;

    /* renamed from: i, reason: collision with root package name */
    private final zzbzl f14859i;

    /* renamed from: j, reason: collision with root package name */
    private final zzbyx f14860j;

    /* renamed from: k, reason: collision with root package name */
    private final zzbzc f14861k;
    private final zzdte<zzccb> l;
    private final zzdte<zzcbz> m;
    private final zzdte<zzccg> n;
    private final zzdte<zzcbw> o;
    private final zzdte<zzccd> p;
    private zzcab q;
    private boolean r;
    private final zzavf s;
    private final zzdh t;
    private final zzbai u;
    private final Context v;

    public zzbyn(Executor executor, zzbyt zzbytVar, zzbzb zzbzbVar, zzbzl zzbzlVar, zzbyx zzbyxVar, zzbzc zzbzcVar, zzdte<zzccb> zzdteVar, zzdte<zzcbz> zzdteVar2, zzdte<zzccg> zzdteVar3, zzdte<zzcbw> zzdteVar4, zzdte<zzccd> zzdteVar5, zzavf zzavfVar, zzdh zzdhVar, zzbai zzbaiVar, Context context) {
        this.f14856f = executor;
        this.f14857g = zzbytVar;
        this.f14858h = zzbzbVar;
        this.f14859i = zzbzlVar;
        this.f14860j = zzbyxVar;
        this.f14861k = zzbzcVar;
        this.l = zzdteVar;
        this.m = zzdteVar2;
        this.n = zzdteVar3;
        this.o = zzdteVar4;
        this.p = zzdteVar5;
        this.s = zzavfVar;
        this.t = zzdhVar;
        this.u = zzbaiVar;
        this.v = context;
    }

    public static boolean D(View view) {
        return view.isShown() && view.getGlobalVisibleRect(new Rect(), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0074 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void y(java.lang.String r11) {
        /*
            r10 = this;
            com.google.android.gms.internal.ads.zzbyx r0 = r10.f14860j
            boolean r0 = r0.d()
            if (r0 != 0) goto L9
            return
        L9:
            com.google.android.gms.internal.ads.zzbyt r0 = r10.f14857g
            com.google.android.gms.internal.ads.zzbgz r0 = r0.B()
            com.google.android.gms.internal.ads.zzbyt r1 = r10.f14857g
            com.google.android.gms.internal.ads.zzbgz r1 = r1.A()
            if (r0 != 0) goto L1a
            if (r1 != 0) goto L1a
            return
        L1a:
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L20
            r4 = 1
            goto L21
        L20:
            r4 = 0
        L21:
            if (r1 == 0) goto L24
            goto L25
        L24:
            r2 = 0
        L25:
            r3 = 0
            if (r4 == 0) goto L2a
        L28:
            r8 = r3
            goto L32
        L2a:
            if (r2 == 0) goto L30
            java.lang.String r3 = "javascript"
            r0 = r1
            goto L28
        L30:
            r0 = r3
            r8 = r0
        L32:
            android.webkit.WebView r3 = r0.getWebView()
            if (r3 != 0) goto L39
            return
        L39:
            com.google.android.gms.internal.ads.zzaqd r3 = com.google.android.gms.ads.internal.zzk.zzlv()
            android.content.Context r4 = r10.v
            boolean r3 = r3.g(r4)
            if (r3 == 0) goto L93
            com.google.android.gms.internal.ads.zzbai r3 = r10.u
            int r4 = r3.f14327g
            int r3 = r3.f14328h
            r5 = 23
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r5)
            r6.append(r4)
            java.lang.String r4 = "."
            r6.append(r4)
            r6.append(r3)
            java.lang.String r4 = r6.toString()
            com.google.android.gms.internal.ads.zzaqd r3 = com.google.android.gms.ads.internal.zzk.zzlv()
            android.webkit.WebView r5 = r0.getWebView()
            java.lang.String r6 = ""
            java.lang.String r7 = "javascript"
            r9 = r11
            com.google.android.gms.dynamic.IObjectWrapper r11 = r3.c(r4, r5, r6, r7, r8, r9)
            if (r11 != 0) goto L75
            return
        L75:
            com.google.android.gms.internal.ads.zzbyt r3 = r10.f14857g
            r3.F(r11)
            r0.H(r11)
            if (r2 == 0) goto L8c
            android.view.View r0 = r1.getView()
            if (r0 == 0) goto L8c
            com.google.android.gms.internal.ads.zzaqd r1 = com.google.android.gms.ads.internal.zzk.zzlv()
            r1.d(r11, r0)
        L8c:
            com.google.android.gms.internal.ads.zzaqd r0 = com.google.android.gms.ads.internal.zzk.zzlv()
            r0.e(r11)
        L93:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzbyn.y(java.lang.String):void");
    }

    public final synchronized boolean A(Bundle bundle) {
        if (this.r) {
            return true;
        }
        boolean m = this.f14858h.m(bundle);
        this.r = m;
        return m;
    }

    public final synchronized void B() {
        this.f14858h.j0();
    }

    public final zzaee C() {
        return new zzbym(this.f14857g);
    }

    public final void E(View view) {
        IObjectWrapper C = this.f14857g.C();
        boolean z = this.f14857g.B() != null;
        if (!this.f14860j.d() || C == null || !z || view == null) {
            return;
        }
        zzk.zzlv().d(C, view);
    }

    @Override // com.google.android.gms.internal.ads.zzbpc
    public final synchronized void a() {
        this.f14856f.execute(new Runnable(this) { // from class: com.google.android.gms.internal.ads.vf

            /* renamed from: f, reason: collision with root package name */
            private final zzbyn f13455f;

            {
                this.f13455f = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f13455f.r();
            }
        });
        super.a();
    }

    @Override // com.google.android.gms.internal.ads.zzbpc
    public final void c() {
        this.f14856f.execute(new Runnable(this) { // from class: com.google.android.gms.internal.ads.tf

            /* renamed from: f, reason: collision with root package name */
            private final zzbyn f13354f;

            {
                this.f13354f = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f13354f.s();
            }
        });
        if (this.f14857g.w() != 7) {
            Executor executor = this.f14856f;
            zzbzb zzbzbVar = this.f14858h;
            zzbzbVar.getClass();
            executor.execute(uf.a(zzbzbVar));
        }
        super.c();
    }

    public final synchronized void g() {
        this.f14858h.W();
    }

    public final synchronized void h() {
        zzcab zzcabVar = this.q;
        if (zzcabVar == null) {
            zzbad.e("Ad should be associated with an ad view before calling recordCustomClickGesture()");
        } else {
            final boolean z = zzcabVar instanceof zzbzi;
            this.f14856f.execute(new Runnable(this, z) { // from class: com.google.android.gms.internal.ads.wf

                /* renamed from: f, reason: collision with root package name */
                private final zzbyn f13508f;

                /* renamed from: g, reason: collision with root package name */
                private final boolean f13509g;

                {
                    this.f13508f = this;
                    this.f13509g = z;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.f13508f.t(this.f13509g);
                }
            });
        }
    }

    public final synchronized void i(View view) {
        this.f14858h.c(view);
    }

    public final synchronized void j(View view, MotionEvent motionEvent, View view2) {
        this.f14858h.g(view, motionEvent, view2);
    }

    public final synchronized void k(View view, View view2, Map<String, WeakReference<View>> map, Map<String, WeakReference<View>> map2, boolean z) {
        if (((Boolean) zzyt.e().c(zzacu.X4)).booleanValue()) {
            this.f14859i.g(this.q);
        }
        this.f14858h.h(view, view2, map, map2, z);
    }

    public final synchronized void l(zzaag zzaagVar) {
        this.f14858h.G0(zzaagVar);
    }

    public final synchronized void m(zzaak zzaakVar) {
        this.f14858h.e0(zzaakVar);
    }

    public final synchronized void n(zzagd zzagdVar) {
        this.f14858h.d0(zzagdVar);
    }

    public final synchronized void o(zzcab zzcabVar) {
        zzdc f2;
        this.q = zzcabVar;
        this.f14859i.f(zzcabVar);
        this.f14858h.a(zzcabVar.k0(), zzcabVar.V3(), zzcabVar.S4(), zzcabVar, zzcabVar);
        if (((Boolean) zzyt.e().c(zzacu.n2)).booleanValue() && (f2 = this.t.f()) != null) {
            f2.zzb(zzcabVar.k0());
        }
        if (zzcabVar.E3() != null) {
            zzcabVar.E3().d(this.s);
        }
    }

    public final synchronized void p() {
        if (this.r) {
            return;
        }
        this.f14858h.l();
    }

    public final boolean q() {
        return this.f14860j.b();
    }

    final /* synthetic */ void r() {
        this.f14858h.destroy();
        this.f14857g.a();
    }

    final /* synthetic */ void s() {
        try {
            int w = this.f14857g.w();
            if (w == 1) {
                if (this.f14861k.a() != null) {
                    y("Google");
                    this.f14861k.a().t2(this.l.get());
                    return;
                }
                return;
            }
            if (w == 2) {
                if (this.f14861k.b() != null) {
                    y("Google");
                    this.f14861k.b().D3(this.m.get());
                    return;
                }
                return;
            }
            if (w == 3) {
                if (this.f14861k.h(this.f14857g.e()) != null) {
                    this.f14861k.h(this.f14857g.e()).M4(this.p.get());
                }
            } else {
                if (w == 6) {
                    if (this.f14861k.c() != null) {
                        y("Google");
                        this.f14861k.c().u6(this.n.get());
                        return;
                    }
                    return;
                }
                if (w != 7) {
                    zzbad.g("Wrong native template id!");
                } else if (this.f14861k.e() != null) {
                    this.f14861k.e().g6(this.o.get());
                }
            }
        } catch (RemoteException e2) {
            zzbad.c("RemoteException when notifyAdLoad is called", e2);
        }
    }

    final /* synthetic */ void t(boolean z) {
        this.f14858h.k(this.q.k0(), this.q.y4(), this.q.V3(), z);
    }

    public final synchronized void u(View view, Map<String, WeakReference<View>> map, Map<String, WeakReference<View>> map2, boolean z) {
        if (this.r) {
            return;
        }
        if (z) {
            this.f14858h.j(view, map, map2);
            this.r = true;
            return;
        }
        if (!z) {
            if (((Boolean) zzyt.e().c(zzacu.S2)).booleanValue() && map != null) {
                Iterator<Map.Entry<String, WeakReference<View>>> it = map.entrySet().iterator();
                while (it.hasNext()) {
                    View view2 = it.next().getValue().get();
                    if (view2 != null && D(view2)) {
                        this.f14858h.j(view, map, map2);
                        this.r = true;
                        return;
                    }
                }
            }
        }
    }

    public final synchronized void v(zzcab zzcabVar) {
        this.f14858h.e(zzcabVar.k0(), zzcabVar.y4());
        if (zzcabVar.E0() != null) {
            zzcabVar.E0().setClickable(false);
            zzcabVar.E0().removeAllViews();
        }
        if (zzcabVar.E3() != null) {
            zzcabVar.E3().e(this.s);
        }
        this.q = null;
    }

    public final synchronized void w(Bundle bundle) {
        this.f14858h.f(bundle);
    }

    public final synchronized void x(String str) {
        this.f14858h.i(str);
    }

    public final synchronized void z(Bundle bundle) {
        this.f14858h.b(bundle);
    }
}
