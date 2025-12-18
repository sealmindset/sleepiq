package com.google.android.gms.measurement.internal;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import cm.aptoide.pt.reviews.RateAndReviewsFragment;
import com.google.android.gms.common.api.internal.GoogleServices;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes2.dex */
public final class zzhc extends u2 {

    /* renamed from: c, reason: collision with root package name */
    @VisibleForTesting
    protected l5 f18176c;

    /* renamed from: d, reason: collision with root package name */
    private zzgx f18177d;

    /* renamed from: e, reason: collision with root package name */
    private final Set<zzha> f18178e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f18179f;

    /* renamed from: g, reason: collision with root package name */
    private final AtomicReference<String> f18180g;

    /* renamed from: h, reason: collision with root package name */
    @VisibleForTesting
    protected boolean f18181h;

    protected zzhc(zzfx zzfxVar) {
        super(zzfxVar);
        this.f18178e = new CopyOnWriteArraySet();
        this.f18181h = true;
        this.f18180g = new AtomicReference<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A0(Bundle bundle) {
        d();
        x();
        Preconditions.k(bundle);
        Preconditions.g(bundle.getString("name"));
        if (!this.a.p()) {
            h().O().a("Conditional property not cleared since collection is disabled");
            return;
        }
        try {
            r().Q(new zzv(bundle.getString(RateAndReviewsFragment.BundleCons.APP_ID), bundle.getString("origin"), new zzkj(bundle.getString("name"), 0L, null, null), bundle.getLong("creation_timestamp"), bundle.getBoolean("active"), bundle.getString("trigger_event_name"), null, bundle.getLong("trigger_timeout"), null, bundle.getLong("time_to_live"), l().C(bundle.getString(RateAndReviewsFragment.BundleCons.APP_ID), bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), bundle.getString("origin"), bundle.getLong("creation_timestamp"), true, false)));
        } catch (IllegalArgumentException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B0(boolean z) {
        d();
        b();
        x();
        h().O().b("Setting app measurement enabled (FE)", Boolean.valueOf(z));
        m().z(z);
        l0();
    }

    private final void R(String str, String str2, long j2, Object obj) {
        g().z(new x4(this, str, str2, obj, j2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l0() {
        if (n().B(q().C(), zzap.l0)) {
            d();
            String a = m().t.a();
            if (a != null) {
                if ("unset".equals(a)) {
                    V("app", "_npa", null, j().a());
                } else {
                    V("app", "_npa", Long.valueOf("true".equals(a) ? 1L : 0L), j().a());
                }
            }
        }
        if (this.a.p() && this.f18181h) {
            h().O().a("Recording app launch after enabling measurement for the first time (FE)");
            h0();
        } else {
            h().O().a("Updating Scion state (FE)");
            r().W();
        }
    }

    @VisibleForTesting
    private final ArrayList<Bundle> m0(String str, String str2, String str3) {
        if (g().I()) {
            h().H().a("Cannot get conditional user properties from analytics worker thread");
            return new ArrayList<>(0);
        }
        if (zzw.a()) {
            h().H().a("Cannot get conditional user properties from main thread");
            return new ArrayList<>(0);
        }
        AtomicReference atomicReference = new AtomicReference();
        synchronized (atomicReference) {
            this.a.g().z(new b5(this, atomicReference, str, str2, str3));
            try {
                atomicReference.wait(5000L);
            } catch (InterruptedException e2) {
                h().K().c("Interrupted waiting for get conditional user properties", str, e2);
            }
        }
        List list = (List) atomicReference.get();
        if (list != null) {
            return zzkk.l0(list);
        }
        h().K().b("Timed out waiting for get conditional user properties", str);
        return new ArrayList<>();
    }

    @VisibleForTesting
    private final Map<String, Object> n0(String str, String str2, String str3, boolean z) {
        if (g().I()) {
            h().H().a("Cannot get user properties from analytics worker thread");
            return Collections.emptyMap();
        }
        if (zzw.a()) {
            h().H().a("Cannot get user properties from main thread");
            return Collections.emptyMap();
        }
        AtomicReference atomicReference = new AtomicReference();
        synchronized (atomicReference) {
            this.a.g().z(new d5(this, atomicReference, str, str2, str3, z));
            try {
                atomicReference.wait(5000L);
            } catch (InterruptedException e2) {
                h().K().b("Interrupted waiting for get user properties", e2);
            }
        }
        List<zzkj> list = (List) atomicReference.get();
        if (list == null) {
            h().K().a("Timed out waiting for handle get user properties");
            return Collections.emptyMap();
        }
        c.e.a aVar = new c.e.a(list.size());
        for (zzkj zzkjVar : list) {
            aVar.put(zzkjVar.f18224g, zzkjVar.y());
        }
        return aVar;
    }

    private final void q0(Bundle bundle, long j2) {
        Preconditions.k(bundle);
        zzgt.a(bundle, RateAndReviewsFragment.BundleCons.APP_ID, String.class, null);
        zzgt.a(bundle, "origin", String.class, null);
        zzgt.a(bundle, "name", String.class, null);
        zzgt.a(bundle, "value", Object.class, null);
        zzgt.a(bundle, "trigger_event_name", String.class, null);
        zzgt.a(bundle, "trigger_timeout", Long.class, 0L);
        zzgt.a(bundle, "timed_out_event_name", String.class, null);
        zzgt.a(bundle, "timed_out_event_params", Bundle.class, null);
        zzgt.a(bundle, "triggered_event_name", String.class, null);
        zzgt.a(bundle, "triggered_event_params", Bundle.class, null);
        zzgt.a(bundle, "time_to_live", Long.class, 0L);
        zzgt.a(bundle, "expired_event_name", String.class, null);
        zzgt.a(bundle, "expired_event_params", Bundle.class, null);
        Preconditions.g(bundle.getString("name"));
        Preconditions.g(bundle.getString("origin"));
        Preconditions.k(bundle.get("value"));
        bundle.putLong("creation_timestamp", j2);
        String string = bundle.getString("name");
        Object obj = bundle.get("value");
        if (l().o0(string) != 0) {
            h().H().b("Invalid conditional user property name", k().B(string));
            return;
        }
        if (l().j0(string, obj) != 0) {
            h().H().c("Invalid conditional user property value", k().B(string), obj);
            return;
        }
        Object p0 = l().p0(string, obj);
        if (p0 == null) {
            h().H().c("Unable to normalize conditional user property value", k().B(string), obj);
            return;
        }
        zzgt.b(bundle, p0);
        long j3 = bundle.getLong("trigger_timeout");
        if (!TextUtils.isEmpty(bundle.getString("trigger_event_name")) && (j3 > 15552000000L || j3 < 1)) {
            h().H().c("Invalid conditional user property timeout", k().B(string), Long.valueOf(j3));
            return;
        }
        long j4 = bundle.getLong("time_to_live");
        if (j4 > 15552000000L || j4 < 1) {
            h().H().c("Invalid conditional user property time to live", k().B(string), Long.valueOf(j4));
        } else {
            g().z(new z4(this, bundle));
        }
    }

    private final void t0(String str, String str2, long j2, Bundle bundle, boolean z, boolean z2, boolean z3, String str3) {
        g().z(new v4(this, str, str2, j2, zzkk.k0(bundle), z, z2, z3, str3));
    }

    private final void v0(String str, String str2, String str3, Bundle bundle) {
        long a = j().a();
        Preconditions.g(str2);
        Bundle bundle2 = new Bundle();
        if (str != null) {
            bundle2.putString(RateAndReviewsFragment.BundleCons.APP_ID, str);
        }
        bundle2.putString("name", str2);
        bundle2.putLong("creation_timestamp", a);
        if (str3 != null) {
            bundle2.putString("expired_event_name", str3);
            bundle2.putBundle("expired_event_params", bundle);
        }
        g().z(new c5(this, bundle2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x0(Bundle bundle) {
        d();
        x();
        Preconditions.k(bundle);
        Preconditions.g(bundle.getString("name"));
        Preconditions.g(bundle.getString("origin"));
        Preconditions.k(bundle.get("value"));
        if (!this.a.p()) {
            h().O().a("Conditional property not sent since collection is disabled");
            return;
        }
        zzkj zzkjVar = new zzkj(bundle.getString("name"), bundle.getLong("triggered_timestamp"), bundle.get("value"), bundle.getString("origin"));
        try {
            zzan C = l().C(bundle.getString(RateAndReviewsFragment.BundleCons.APP_ID), bundle.getString("triggered_event_name"), bundle.getBundle("triggered_event_params"), bundle.getString("origin"), 0L, true, false);
            r().Q(new zzv(bundle.getString(RateAndReviewsFragment.BundleCons.APP_ID), bundle.getString("origin"), zzkjVar, bundle.getLong("creation_timestamp"), false, bundle.getString("trigger_event_name"), l().C(bundle.getString(RateAndReviewsFragment.BundleCons.APP_ID), bundle.getString("timed_out_event_name"), bundle.getBundle("timed_out_event_params"), bundle.getString("origin"), 0L, true, false), bundle.getLong("trigger_timeout"), C, bundle.getLong("time_to_live"), l().C(bundle.getString(RateAndReviewsFragment.BundleCons.APP_ID), bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), bundle.getString("origin"), 0L, true, false)));
        } catch (IllegalArgumentException unused) {
        }
    }

    @Override // com.google.android.gms.measurement.internal.u2
    protected final boolean A() {
        return false;
    }

    public final ArrayList<Bundle> B(String str, String str2) {
        b();
        return m0(null, str, str2);
    }

    public final ArrayList<Bundle> C(String str, String str2, String str3) {
        Preconditions.g(str);
        a();
        return m0(str, str2, str3);
    }

    public final Map<String, Object> D(String str, String str2, String str3, boolean z) {
        Preconditions.g(str);
        a();
        return n0(str, str2, str3, z);
    }

    public final Map<String, Object> E(String str, String str2, boolean z) {
        b();
        return n0(null, str, str2, z);
    }

    public final void F(long j2) {
        b();
        g().z(new j5(this, j2));
    }

    @Override // com.google.android.gms.measurement.internal.r4, com.google.android.gms.measurement.internal.s4
    public final /* bridge */ /* synthetic */ zzw G() {
        return super.G();
    }

    public final void H(Bundle bundle) {
        I(bundle, j().a());
    }

    public final void I(Bundle bundle, long j2) {
        Preconditions.k(bundle);
        b();
        Bundle bundle2 = new Bundle(bundle);
        if (!TextUtils.isEmpty(bundle2.getString(RateAndReviewsFragment.BundleCons.APP_ID))) {
            h().K().a("Package name should be null when calling setConditionalUserProperty");
        }
        bundle2.remove(RateAndReviewsFragment.BundleCons.APP_ID);
        q0(bundle2, j2);
    }

    public final void J(zzgx zzgxVar) {
        zzgx zzgxVar2;
        d();
        b();
        x();
        if (zzgxVar != null && zzgxVar != (zzgxVar2 = this.f18177d)) {
            Preconditions.o(zzgxVar2 == null, "EventInterceptor already set.");
        }
        this.f18177d = zzgxVar;
    }

    public final void K(zzha zzhaVar) {
        b();
        x();
        Preconditions.k(zzhaVar);
        if (this.f18178e.add(zzhaVar)) {
            return;
        }
        h().K().a("OnEventListener already registered");
    }

    final void O(String str) {
        this.f18180g.set(str);
    }

    final void P(String str, String str2, long j2, Bundle bundle) {
        b();
        d();
        Q(str, str2, j2, bundle, true, this.f18177d == null || zzkk.u0(str2), false, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected final void Q(java.lang.String r29, java.lang.String r30, long r31, android.os.Bundle r33, boolean r34, boolean r35, boolean r36, java.lang.String r37) {
        /*
            Method dump skipped, instructions count: 1507
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzhc.Q(java.lang.String, java.lang.String, long, android.os.Bundle, boolean, boolean, boolean, java.lang.String):void");
    }

    public final void S(String str, String str2, Bundle bundle) {
        U(str, str2, bundle, true, true, j().a());
    }

    public final void T(String str, String str2, Bundle bundle, boolean z) {
        U(str, str2, bundle, false, true, j().a());
    }

    public final void U(String str, String str2, Bundle bundle, boolean z, boolean z2, long j2) {
        b();
        t0(str == null ? "app" : str, str2, j2, bundle == null ? new Bundle() : bundle, z2, !z2 || this.f18177d == null || zzkk.u0(str2), !z, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final void V(java.lang.String r9, java.lang.String r10, java.lang.Object r11, long r12) {
        /*
            r8 = this;
            com.google.android.gms.common.internal.Preconditions.g(r9)
            com.google.android.gms.common.internal.Preconditions.g(r10)
            r8.d()
            r8.b()
            r8.x()
            com.google.android.gms.measurement.internal.zzx r0 = r8.n()
            com.google.android.gms.measurement.internal.zzeq r1 = r8.q()
            java.lang.String r1 = r1.C()
            com.google.android.gms.measurement.internal.zzem<java.lang.Boolean> r2 = com.google.android.gms.measurement.internal.zzap.l0
            boolean r0 = r0.B(r1, r2)
            java.lang.String r1 = "_npa"
            if (r0 == 0) goto L77
            java.lang.String r0 = "allow_personalized_ads"
            boolean r0 = r0.equals(r10)
            if (r0 == 0) goto L77
            boolean r0 = r11 instanceof java.lang.String
            if (r0 == 0) goto L67
            r0 = r11
            java.lang.String r0 = (java.lang.String) r0
            boolean r2 = android.text.TextUtils.isEmpty(r0)
            if (r2 != 0) goto L67
            java.util.Locale r10 = java.util.Locale.ENGLISH
            java.lang.String r10 = r0.toLowerCase(r10)
            java.lang.String r11 = "false"
            boolean r10 = r11.equals(r10)
            r2 = 1
            if (r10 == 0) goto L4c
            r4 = r2
            goto L4e
        L4c:
            r4 = 0
        L4e:
            java.lang.Long r10 = java.lang.Long.valueOf(r4)
            com.google.android.gms.measurement.internal.r3 r0 = r8.m()
            com.google.android.gms.measurement.internal.zzfj r0 = r0.t
            long r4 = r10.longValue()
            int r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r6 != 0) goto L62
            java.lang.String r11 = "true"
        L62:
            r0.b(r11)
            r6 = r10
            goto L75
        L67:
            if (r11 != 0) goto L77
            com.google.android.gms.measurement.internal.r3 r10 = r8.m()
            com.google.android.gms.measurement.internal.zzfj r10 = r10.t
            java.lang.String r0 = "unset"
            r10.b(r0)
            r6 = r11
        L75:
            r3 = r1
            goto L79
        L77:
            r3 = r10
            r6 = r11
        L79:
            com.google.android.gms.measurement.internal.zzfx r10 = r8.a
            boolean r10 = r10.p()
            if (r10 != 0) goto L8f
            com.google.android.gms.measurement.internal.zzet r9 = r8.h()
            com.google.android.gms.measurement.internal.zzev r9 = r9.O()
            java.lang.String r10 = "User property not set since app measurement is disabled"
            r9.a(r10)
            return
        L8f:
            com.google.android.gms.measurement.internal.zzfx r10 = r8.a
            boolean r10 = r10.u()
            if (r10 != 0) goto L98
            return
        L98:
            com.google.android.gms.measurement.internal.zzet r10 = r8.h()
            com.google.android.gms.measurement.internal.zzev r10 = r10.O()
            com.google.android.gms.measurement.internal.zzer r11 = r8.k()
            java.lang.String r11 = r11.y(r3)
            java.lang.String r0 = "Setting user property (FE)"
            r10.c(r0, r11, r6)
            com.google.android.gms.measurement.internal.zzkj r10 = new com.google.android.gms.measurement.internal.zzkj
            r2 = r10
            r4 = r12
            r7 = r9
            r2.<init>(r3, r4, r6, r7)
            com.google.android.gms.measurement.internal.zzik r9 = r8.r()
            r9.P(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzhc.V(java.lang.String, java.lang.String, java.lang.Object, long):void");
    }

    public final void W(String str, String str2, Object obj, boolean z) {
        X(str, str2, obj, z, j().a());
    }

    public final void X(String str, String str2, Object obj, boolean z, long j2) {
        if (str == null) {
            str = "app";
        }
        String str3 = str;
        int i2 = 6;
        if (z) {
            i2 = l().o0(str2);
        } else {
            zzkk l = l();
            if (l.b0("user property", str2)) {
                if (!l.e0("user property", zzgy.a, str2)) {
                    i2 = 15;
                } else if (l.a0("user property", 24, str2)) {
                    i2 = 0;
                }
            }
        }
        if (i2 != 0) {
            l();
            this.a.I().I(i2, "_ev", zzkk.F(str2, 24, true), str2 != null ? str2.length() : 0);
            return;
        }
        if (obj == null) {
            R(str3, str2, j2, null);
            return;
        }
        int j0 = l().j0(str2, obj);
        if (j0 != 0) {
            l();
            this.a.I().I(j0, "_ev", zzkk.F(str2, 24, true), ((obj instanceof String) || (obj instanceof CharSequence)) ? String.valueOf(obj).length() : 0);
        } else {
            Object p0 = l().p0(str2, obj);
            if (p0 != null) {
                R(str3, str2, j2, p0);
            }
        }
    }

    public final void Y(String str, String str2, String str3, Bundle bundle) {
        Preconditions.g(str);
        a();
        v0(str, str2, str3, bundle);
    }

    public final void Z(boolean z) {
        x();
        b();
        g().z(new h5(this, z));
    }

    @Override // com.google.android.gms.measurement.internal.k3, com.google.android.gms.measurement.internal.r4
    public final /* bridge */ /* synthetic */ void a() {
        super.a();
    }

    public final void a0() {
        if (f().getApplicationContext() instanceof Application) {
            ((Application) f().getApplicationContext()).unregisterActivityLifecycleCallbacks(this.f18176c);
        }
    }

    @Override // com.google.android.gms.measurement.internal.k3, com.google.android.gms.measurement.internal.r4
    public final /* bridge */ /* synthetic */ void b() {
        super.b();
    }

    public final Boolean b0() {
        AtomicReference atomicReference = new AtomicReference();
        return (Boolean) g().v(atomicReference, 15000L, "boolean test flag value", new w4(this, atomicReference));
    }

    @Override // com.google.android.gms.measurement.internal.k3, com.google.android.gms.measurement.internal.r4
    public final /* bridge */ /* synthetic */ void c() {
        super.c();
    }

    public final String c0() {
        AtomicReference atomicReference = new AtomicReference();
        return (String) g().v(atomicReference, 15000L, "String test flag value", new e5(this, atomicReference));
    }

    @Override // com.google.android.gms.measurement.internal.k3, com.google.android.gms.measurement.internal.r4
    public final /* bridge */ /* synthetic */ void d() {
        super.d();
    }

    public final Long d0() {
        AtomicReference atomicReference = new AtomicReference();
        return (Long) g().v(atomicReference, 15000L, "long test flag value", new g5(this, atomicReference));
    }

    @Override // com.google.android.gms.measurement.internal.r4
    public final /* bridge */ /* synthetic */ zzah e() {
        return super.e();
    }

    public final Integer e0() {
        AtomicReference atomicReference = new AtomicReference();
        return (Integer) g().v(atomicReference, 15000L, "int test flag value", new f5(this, atomicReference));
    }

    @Override // com.google.android.gms.measurement.internal.r4, com.google.android.gms.measurement.internal.s4
    public final /* bridge */ /* synthetic */ Context f() {
        return super.f();
    }

    public final Double f0() {
        AtomicReference atomicReference = new AtomicReference();
        return (Double) g().v(atomicReference, 15000L, "double test flag value", new i5(this, atomicReference));
    }

    @Override // com.google.android.gms.measurement.internal.r4, com.google.android.gms.measurement.internal.s4
    public final /* bridge */ /* synthetic */ zzfu g() {
        return super.g();
    }

    public final String g0() {
        b();
        return this.f18180g.get();
    }

    @Override // com.google.android.gms.measurement.internal.r4, com.google.android.gms.measurement.internal.s4
    public final /* bridge */ /* synthetic */ zzet h() {
        return super.h();
    }

    public final void h0() {
        d();
        b();
        x();
        if (this.a.u()) {
            if (n().B(this.a.T().C(), zzap.F0)) {
                zzx n = n();
                n.G();
                Boolean u = n.u("google_analytics_deferred_deep_link_enabled");
                if (u != null && u.booleanValue()) {
                    h().O().a("Deferred Deep Link feature enabled.");
                    g().z(new Runnable(this) { // from class: com.google.android.gms.measurement.internal.u4

                        /* renamed from: f, reason: collision with root package name */
                        private final zzhc f17975f;

                        {
                            this.f17975f = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            zzhc zzhcVar = this.f17975f;
                            zzhcVar.d();
                            if (zzhcVar.m().A.b()) {
                                zzhcVar.h().O().a("Deferred Deep Link already retrieved. Not fetching again.");
                                return;
                            }
                            long a = zzhcVar.m().B.a();
                            zzhcVar.m().B.b(1 + a);
                            if (a < 5) {
                                zzhcVar.a.v();
                            } else {
                                zzhcVar.h().K().a("Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.");
                                zzhcVar.m().A.a(true);
                            }
                        }
                    });
                }
            }
            r().Y();
            this.f18181h = false;
            String K = m().K();
            if (TextUtils.isEmpty(K)) {
                return;
            }
            e().p();
            if (K.equals(Build.VERSION.RELEASE)) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("_po", K);
            S("auto", "_ou", bundle);
        }
    }

    public final String i0() {
        zzig M = this.a.Q().M();
        if (M != null) {
            return M.a;
        }
        return null;
    }

    @Override // com.google.android.gms.measurement.internal.r4, com.google.android.gms.measurement.internal.s4
    public final /* bridge */ /* synthetic */ Clock j() {
        return super.j();
    }

    public final String j0() {
        zzig M = this.a.Q().M();
        if (M != null) {
            return M.f18189b;
        }
        return null;
    }

    @Override // com.google.android.gms.measurement.internal.r4
    public final /* bridge */ /* synthetic */ zzer k() {
        return super.k();
    }

    public final String k0() {
        if (this.a.M() != null) {
            return this.a.M();
        }
        try {
            return GoogleServices.b();
        } catch (IllegalStateException e2) {
            this.a.h().H().b("getGoogleAppId failed with exception", e2);
            return null;
        }
    }

    @Override // com.google.android.gms.measurement.internal.r4
    public final /* bridge */ /* synthetic */ zzkk l() {
        return super.l();
    }

    @Override // com.google.android.gms.measurement.internal.r4
    public final /* bridge */ /* synthetic */ r3 m() {
        return super.m();
    }

    @Override // com.google.android.gms.measurement.internal.r4
    public final /* bridge */ /* synthetic */ zzx n() {
        return super.n();
    }

    @Override // com.google.android.gms.measurement.internal.k3
    public final /* bridge */ /* synthetic */ zzb o() {
        return super.o();
    }

    public final void o0(long j2) {
        b();
        g().z(new m5(this, j2));
    }

    @Override // com.google.android.gms.measurement.internal.k3
    public final /* bridge */ /* synthetic */ zzhc p() {
        return super.p();
    }

    public final void p0(Bundle bundle) {
        Preconditions.k(bundle);
        Preconditions.g(bundle.getString(RateAndReviewsFragment.BundleCons.APP_ID));
        a();
        q0(new Bundle(bundle), j().a());
    }

    @Override // com.google.android.gms.measurement.internal.k3
    public final /* bridge */ /* synthetic */ zzeq q() {
        return super.q();
    }

    @Override // com.google.android.gms.measurement.internal.k3
    public final /* bridge */ /* synthetic */ zzik r() {
        return super.r();
    }

    public final void r0(zzha zzhaVar) {
        b();
        x();
        Preconditions.k(zzhaVar);
        if (this.f18178e.remove(zzhaVar)) {
            return;
        }
        h().K().a("OnEventListener had not been registered");
    }

    @Override // com.google.android.gms.measurement.internal.k3
    public final /* bridge */ /* synthetic */ zzif s() {
        return super.s();
    }

    @Override // com.google.android.gms.measurement.internal.k3
    public final /* bridge */ /* synthetic */ zzep t() {
        return super.t();
    }

    @Override // com.google.android.gms.measurement.internal.k3
    public final /* bridge */ /* synthetic */ zzjl u() {
        return super.u();
    }

    final void u0(String str, String str2, Bundle bundle) {
        b();
        d();
        P(str, str2, j().a(), bundle);
    }

    public final void w0(boolean z) {
        x();
        b();
        g().z(new k5(this, z));
    }

    public final void y0(String str, String str2, Bundle bundle) {
        b();
        v0(null, str, str2, bundle);
    }

    public final void z0(long j2) {
        O(null);
        g().z(new y4(this, j2));
    }
}
