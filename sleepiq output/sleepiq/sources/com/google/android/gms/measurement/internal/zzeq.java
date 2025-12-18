package com.google.android.gms.measurement.internal;

import android.content.Context;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.zzky;
import com.google.android.gms.internal.measurement.zzmo;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes2.dex */
public final class zzeq extends u2 {

    /* renamed from: c, reason: collision with root package name */
    private String f18093c;

    /* renamed from: d, reason: collision with root package name */
    private String f18094d;

    /* renamed from: e, reason: collision with root package name */
    private int f18095e;

    /* renamed from: f, reason: collision with root package name */
    private String f18096f;

    /* renamed from: g, reason: collision with root package name */
    private String f18097g;

    /* renamed from: h, reason: collision with root package name */
    private long f18098h;

    /* renamed from: i, reason: collision with root package name */
    private long f18099i;

    /* renamed from: j, reason: collision with root package name */
    private long f18100j;

    /* renamed from: k, reason: collision with root package name */
    private List<String> f18101k;
    private int l;
    private String m;
    private String n;
    private String o;

    zzeq(zzfx zzfxVar, long j2) {
        super(zzfxVar);
        this.f18100j = j2;
    }

    @VisibleForTesting
    private final String J() {
        if (zzmo.b() && n().r(zzap.Q0)) {
            h().P().a("Disabled IID for tests.");
            return null;
        }
        try {
            Class<?> loadClass = f().getClassLoader().loadClass("com.google.firebase.analytics.FirebaseAnalytics");
            if (loadClass == null) {
                return null;
            }
            try {
                Object invoke = loadClass.getDeclaredMethod("getInstance", Context.class).invoke(null, f());
                if (invoke == null) {
                    return null;
                }
                try {
                    return (String) loadClass.getDeclaredMethod("getFirebaseInstanceId", new Class[0]).invoke(invoke, new Object[0]);
                } catch (Exception unused) {
                    h().M().a("Failed to retrieve Firebase Instance Id");
                    return null;
                }
            } catch (Exception unused2) {
                h().L().a("Failed to obtain Firebase Analytics instance");
                return null;
            }
        } catch (ClassNotFoundException unused3) {
        }
    }

    @Override // com.google.android.gms.measurement.internal.u2
    protected final boolean A() {
        return true;
    }

    final zzm B(String str) {
        String str2;
        Boolean u;
        d();
        b();
        String C = C();
        String D = D();
        x();
        String str3 = this.f18094d;
        long F = F();
        x();
        String str4 = this.f18096f;
        long C2 = n().C();
        x();
        d();
        if (this.f18098h == 0) {
            this.f18098h = this.a.I().w(f(), f().getPackageName());
        }
        long j2 = this.f18098h;
        boolean p = this.a.p();
        boolean z = !m().y;
        d();
        b();
        String J = !this.a.p() ? null : J();
        x();
        long j3 = this.f18099i;
        long q = this.a.q();
        int H = H();
        boolean booleanValue = n().L().booleanValue();
        zzx n = n();
        n.b();
        Boolean u2 = n.u("google_analytics_ssaid_collection_enabled");
        boolean booleanValue2 = Boolean.valueOf(u2 == null || u2.booleanValue()).booleanValue();
        boolean L = m().L();
        String E = E();
        Boolean valueOf = (!n().B(C(), zzap.k0) || (u = n().u("google_analytics_default_allow_ad_personalization_signals")) == null) ? null : Boolean.valueOf(!u.booleanValue());
        long j4 = this.f18100j;
        List<String> list = n().B(C(), zzap.v0) ? this.f18101k : null;
        if (zzky.b() && n().B(C(), zzap.N0)) {
            x();
            str2 = this.o;
        } else {
            str2 = null;
        }
        return new zzm(C, D, str3, F, str4, C2, j2, str, p, z, J, j3, q, H, booleanValue, booleanValue2, L, E, valueOf, j4, list, str2);
    }

    final String C() {
        x();
        return this.f18093c;
    }

    final String D() {
        x();
        return this.m;
    }

    final String E() {
        x();
        return this.n;
    }

    final int F() {
        x();
        return this.f18095e;
    }

    @Override // com.google.android.gms.measurement.internal.r4, com.google.android.gms.measurement.internal.s4
    public final /* bridge */ /* synthetic */ zzw G() {
        return super.G();
    }

    final int H() {
        x();
        return this.l;
    }

    final List<String> I() {
        return this.f18101k;
    }

    @Override // com.google.android.gms.measurement.internal.k3, com.google.android.gms.measurement.internal.r4
    public final /* bridge */ /* synthetic */ void a() {
        super.a();
    }

    @Override // com.google.android.gms.measurement.internal.k3, com.google.android.gms.measurement.internal.r4
    public final /* bridge */ /* synthetic */ void b() {
        super.b();
    }

    @Override // com.google.android.gms.measurement.internal.k3, com.google.android.gms.measurement.internal.r4
    public final /* bridge */ /* synthetic */ void c() {
        super.c();
    }

    @Override // com.google.android.gms.measurement.internal.k3, com.google.android.gms.measurement.internal.r4
    public final /* bridge */ /* synthetic */ void d() {
        super.d();
    }

    @Override // com.google.android.gms.measurement.internal.r4
    public final /* bridge */ /* synthetic */ zzah e() {
        return super.e();
    }

    @Override // com.google.android.gms.measurement.internal.r4, com.google.android.gms.measurement.internal.s4
    public final /* bridge */ /* synthetic */ Context f() {
        return super.f();
    }

    @Override // com.google.android.gms.measurement.internal.r4, com.google.android.gms.measurement.internal.s4
    public final /* bridge */ /* synthetic */ zzfu g() {
        return super.g();
    }

    @Override // com.google.android.gms.measurement.internal.r4, com.google.android.gms.measurement.internal.s4
    public final /* bridge */ /* synthetic */ zzet h() {
        return super.h();
    }

    @Override // com.google.android.gms.measurement.internal.r4, com.google.android.gms.measurement.internal.s4
    public final /* bridge */ /* synthetic */ Clock j() {
        return super.j();
    }

    @Override // com.google.android.gms.measurement.internal.r4
    public final /* bridge */ /* synthetic */ zzer k() {
        return super.k();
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

    @Override // com.google.android.gms.measurement.internal.k3
    public final /* bridge */ /* synthetic */ zzhc p() {
        return super.p();
    }

    @Override // com.google.android.gms.measurement.internal.k3
    public final /* bridge */ /* synthetic */ zzeq q() {
        return super.q();
    }

    @Override // com.google.android.gms.measurement.internal.k3
    public final /* bridge */ /* synthetic */ zzik r() {
        return super.r();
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

    /* JADX WARN: Can't wrap try/catch for region: R(29:0|1|(1:3)(6:100|101|(1:103)(2:118|(1:120))|104|105|(27:107|(1:109)(1:116)|111|112|5|(1:99)(1:9)|10|(1:98)(1:14)|15|(1:(1:18)(1:19))|(2:21|(2:23|(1:25))(1:(1:(14:36|37|(1:41)|42|43|(1:45)(1:94)|46|47|(2:91|(1:93))(4:51|(1:53)(1:90)|54|(1:89))|(1:59)|61|(3:63|(3:65|(1:67)(3:69|(3:72|(1:74)(1:75)|70)|76)|68)(0)|(1:78))|79|(1:(2:82|83)(2:85|86))(2:87|88))(1:35))(2:29|(1:31))))|97|37|(2:39|41)|42|43|(0)(0)|46|47|(1:49)|91|(0)|(0)|61|(0)|79|(0)(0)))|4|5|(1:7)|99|10|(1:12)|98|15|(0)|(0)|97|37|(0)|42|43|(0)(0)|46|47|(0)|91|(0)|(0)|61|(0)|79|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x020d, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x020e, code lost:
    
        h().H().c("getGoogleAppId or isMeasurementEnabled failed with exception. appId", com.google.android.gms.measurement.internal.zzet.x(r0), r2);
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01ac A[Catch: IllegalStateException -> 0x020d, TRY_ENTER, TryCatch #3 {IllegalStateException -> 0x020d, blocks: (B:43:0x0195, B:46:0x01a2, B:49:0x01ac, B:51:0x01b8, B:54:0x01cf, B:56:0x01d7, B:59:0x01fb, B:89:0x01dd, B:91:0x01e4, B:93:0x01ea), top: B:42:0x0195 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01fb A[Catch: IllegalStateException -> 0x020d, TRY_LEAVE, TryCatch #3 {IllegalStateException -> 0x020d, blocks: (B:43:0x0195, B:46:0x01a2, B:49:0x01ac, B:51:0x01b8, B:54:0x01cf, B:56:0x01d7, B:59:0x01fb, B:89:0x01dd, B:91:0x01e4, B:93:0x01ea), top: B:42:0x0195 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01ea A[Catch: IllegalStateException -> 0x020d, TryCatch #3 {IllegalStateException -> 0x020d, blocks: (B:43:0x0195, B:46:0x01a2, B:49:0x01ac, B:51:0x01b8, B:54:0x01cf, B:56:0x01d7, B:59:0x01fb, B:89:0x01dd, B:91:0x01e4, B:93:0x01ea), top: B:42:0x0195 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01a1  */
    @Override // com.google.android.gms.measurement.internal.u2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected final void v() {
        /*
            Method dump skipped, instructions count: 654
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzeq.v():void");
    }
}
