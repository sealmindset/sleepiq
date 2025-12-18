package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.ProcessUtils;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.common.wrappers.Wrappers;
import java.lang.reflect.InvocationTargetException;
import okhttp3.HttpUrl;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes2.dex */
public final class zzx extends r4 {

    /* renamed from: b, reason: collision with root package name */
    private Boolean f18246b;

    /* renamed from: c, reason: collision with root package name */
    private x7 f18247c;

    /* renamed from: d, reason: collision with root package name */
    private Boolean f18248d;

    zzx(zzfx zzfxVar) {
        super(zzfxVar);
        this.f18247c = b.a;
        zzap.d(zzfxVar);
    }

    public static long N() {
        return zzap.K.a(null).longValue();
    }

    public static long U() {
        return zzap.f18080k.a(null).longValue();
    }

    public static boolean X() {
        return zzap.f18076g.a(null).booleanValue();
    }

    private final String i(String str, String str2) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, str2);
        } catch (ClassNotFoundException e2) {
            h().H().b("Could not find SystemProperties class", e2);
            return str2;
        } catch (IllegalAccessException e3) {
            h().H().b("Could not access SystemProperties.get()", e3);
            return str2;
        } catch (NoSuchMethodException e4) {
            h().H().b("Could not find SystemProperties.get() method", e4);
            return str2;
        } catch (InvocationTargetException e5) {
            h().H().b("SystemProperties.get() threw an exception", e5);
            return str2;
        }
    }

    @VisibleForTesting
    private final Bundle s() {
        try {
            if (f().getPackageManager() == null) {
                h().H().a("Failed to load metadata: PackageManager is null");
                return null;
            }
            ApplicationInfo c2 = Wrappers.a(f()).c(f().getPackageName(), 128);
            if (c2 != null) {
                return c2.metaData;
            }
            h().H().a("Failed to load metadata: ApplicationInfo is null");
            return null;
        } catch (PackageManager.NameNotFoundException e2) {
            h().H().b("Failed to load metadata: Package name not found", e2);
            return null;
        }
    }

    static String z() {
        return zzap.f18077h.a(null);
    }

    public final boolean A(String str) {
        return "1".equals(this.f18247c.i(str, "measurement.event_sampling_enabled"));
    }

    public final boolean B(String str, zzem<Boolean> zzemVar) {
        return y(str, zzemVar);
    }

    public final long C() {
        G();
        return 18202L;
    }

    final boolean D(String str) {
        return y(str, zzap.U);
    }

    public final boolean E() {
        if (this.f18248d == null) {
            synchronized (this) {
                if (this.f18248d == null) {
                    ApplicationInfo applicationInfo = f().getApplicationInfo();
                    String a = ProcessUtils.a();
                    if (applicationInfo != null) {
                        String str = applicationInfo.processName;
                        this.f18248d = Boolean.valueOf(str != null && str.equals(a));
                    }
                    if (this.f18248d == null) {
                        this.f18248d = Boolean.TRUE;
                        h().H().a("My process not in the list of running processes");
                    }
                }
            }
        }
        return this.f18248d.booleanValue();
    }

    final boolean F(String str) {
        return y(str, zzap.O);
    }

    @Override // com.google.android.gms.measurement.internal.r4, com.google.android.gms.measurement.internal.s4
    public final /* bridge */ /* synthetic */ zzw G() {
        return super.G();
    }

    final String H(String str) {
        zzem<String> zzemVar = zzap.P;
        return str == null ? zzemVar.a(null) : zzemVar.a(this.f18247c.i(str, zzemVar.b()));
    }

    public final boolean I() {
        G();
        Boolean u = u("firebase_analytics_collection_deactivated");
        return u != null && u.booleanValue();
    }

    public final Boolean J() {
        G();
        return u("firebase_analytics_collection_enabled");
    }

    final boolean K(String str) {
        return y(str, zzap.V);
    }

    public final Boolean L() {
        b();
        Boolean u = u("google_analytics_adid_collection_enabled");
        return Boolean.valueOf(u == null || u.booleanValue());
    }

    final boolean M(String str) {
        return y(str, zzap.X);
    }

    final boolean O(String str) {
        return y(str, zzap.W);
    }

    final boolean P(String str) {
        return y(str, zzap.Y);
    }

    final boolean Q(String str) {
        return y(str, zzap.Z);
    }

    final boolean R(String str) {
        return y(str, zzap.a0);
    }

    final boolean S(String str) {
        return y(str, zzap.b0);
    }

    final boolean T(String str) {
        return y(str, zzap.i0);
    }

    public final String V() {
        return i("debug.firebase.analytics.app", HttpUrl.FRAGMENT_ENCODE_SET);
    }

    public final String W() {
        return i("debug.deferred.deeplink", HttpUrl.FRAGMENT_ENCODE_SET);
    }

    final boolean Y() {
        if (this.f18246b == null) {
            Boolean u = u("app_measurement_lite");
            this.f18246b = u;
            if (u == null) {
                this.f18246b = Boolean.FALSE;
            }
        }
        return this.f18246b.booleanValue() || !this.a.P();
    }

    @Override // com.google.android.gms.measurement.internal.r4
    public final /* bridge */ /* synthetic */ void a() {
        super.a();
    }

    @Override // com.google.android.gms.measurement.internal.r4
    public final /* bridge */ /* synthetic */ void b() {
        super.b();
    }

    @Override // com.google.android.gms.measurement.internal.r4
    public final /* bridge */ /* synthetic */ void c() {
        super.c();
    }

    @Override // com.google.android.gms.measurement.internal.r4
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

    public final int o(String str) {
        return t(str, zzap.v);
    }

    public final long p(String str, zzem<Long> zzemVar) {
        if (str == null) {
            return zzemVar.a(null).longValue();
        }
        String i2 = this.f18247c.i(str, zzemVar.b());
        if (TextUtils.isEmpty(i2)) {
            return zzemVar.a(null).longValue();
        }
        try {
            return zzemVar.a(Long.valueOf(Long.parseLong(i2))).longValue();
        } catch (NumberFormatException unused) {
            return zzemVar.a(null).longValue();
        }
    }

    final void q(x7 x7Var) {
        this.f18247c = x7Var;
    }

    public final boolean r(zzem<Boolean> zzemVar) {
        return y(null, zzemVar);
    }

    public final int t(String str, zzem<Integer> zzemVar) {
        if (str == null) {
            return zzemVar.a(null).intValue();
        }
        String i2 = this.f18247c.i(str, zzemVar.b());
        if (TextUtils.isEmpty(i2)) {
            return zzemVar.a(null).intValue();
        }
        try {
            return zzemVar.a(Integer.valueOf(Integer.parseInt(i2))).intValue();
        } catch (NumberFormatException unused) {
            return zzemVar.a(null).intValue();
        }
    }

    @VisibleForTesting
    final Boolean u(String str) {
        Preconditions.g(str);
        Bundle s = s();
        if (s == null) {
            h().H().a("Failed to load metadata: Metadata bundle is null");
            return null;
        }
        if (s.containsKey(str)) {
            return Boolean.valueOf(s.getBoolean(str));
        }
        return null;
    }

    public final double v(String str, zzem<Double> zzemVar) {
        if (str == null) {
            return zzemVar.a(null).doubleValue();
        }
        String i2 = this.f18247c.i(str, zzemVar.b());
        if (TextUtils.isEmpty(i2)) {
            return zzemVar.a(null).doubleValue();
        }
        try {
            return zzemVar.a(Double.valueOf(Double.parseDouble(i2))).doubleValue();
        } catch (NumberFormatException unused) {
            return zzemVar.a(null).doubleValue();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x002a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @com.google.android.gms.common.util.VisibleForTesting
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final java.util.List<java.lang.String> w(java.lang.String r4) {
        /*
            r3 = this;
            com.google.android.gms.common.internal.Preconditions.g(r4)
            android.os.Bundle r0 = r3.s()
            r1 = 0
            if (r0 != 0) goto L19
            com.google.android.gms.measurement.internal.zzet r4 = r3.h()
            com.google.android.gms.measurement.internal.zzev r4 = r4.H()
            java.lang.String r0 = "Failed to load metadata: Metadata bundle is null"
            r4.a(r0)
        L17:
            r4 = r1
            goto L28
        L19:
            boolean r2 = r0.containsKey(r4)
            if (r2 != 0) goto L20
            goto L17
        L20:
            int r4 = r0.getInt(r4)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
        L28:
            if (r4 != 0) goto L2b
            return r1
        L2b:
            android.content.Context r0 = r3.f()     // Catch: android.content.res.Resources.NotFoundException -> L43
            android.content.res.Resources r0 = r0.getResources()     // Catch: android.content.res.Resources.NotFoundException -> L43
            int r4 = r4.intValue()     // Catch: android.content.res.Resources.NotFoundException -> L43
            java.lang.String[] r4 = r0.getStringArray(r4)     // Catch: android.content.res.Resources.NotFoundException -> L43
            if (r4 != 0) goto L3e
            return r1
        L3e:
            java.util.List r4 = java.util.Arrays.asList(r4)     // Catch: android.content.res.Resources.NotFoundException -> L43
            return r4
        L43:
            r4 = move-exception
            com.google.android.gms.measurement.internal.zzet r0 = r3.h()
            com.google.android.gms.measurement.internal.zzev r0 = r0.H()
            java.lang.String r2 = "Failed to load string array from metadata: resource not found"
            r0.b(r2, r4)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzx.w(java.lang.String):java.util.List");
    }

    public final boolean x(String str) {
        return "1".equals(this.f18247c.i(str, "gaia_collection_enabled"));
    }

    public final boolean y(String str, zzem<Boolean> zzemVar) {
        if (str == null) {
            return zzemVar.a(null).booleanValue();
        }
        String i2 = this.f18247c.i(str, zzemVar.b());
        return TextUtils.isEmpty(i2) ? zzemVar.a(null).booleanValue() : zzemVar.a(Boolean.valueOf(Boolean.parseBoolean(i2))).booleanValue();
    }
}
