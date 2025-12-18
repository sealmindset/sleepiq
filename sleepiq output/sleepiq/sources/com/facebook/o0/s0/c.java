package com.facebook.o0.s0;

import android.content.Context;
import android.content.SharedPreferences;
import com.facebook.a0;
import com.facebook.o0.v;
import java.util.Set;
import kotlin.collections.t;
import kotlin.collections.w0;
import kotlin.jvm.internal.m;

/* compiled from: OnDeviceProcessingManager.kt */
/* loaded from: classes2.dex */
public final class c {
    public static final c a = new c();

    /* renamed from: b, reason: collision with root package name */
    private static final Set<String> f10478b;

    static {
        Set<String> i2;
        i2 = w0.i("fb_mobile_purchase", "StartTrial", "Subscribe");
        f10478b = i2;
    }

    private c() {
    }

    private final boolean a(v vVar) {
        return (vVar.h() ^ true) || (vVar.h() && f10478b.contains(vVar.f()));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean b() {
        /*
            com.facebook.a0 r0 = com.facebook.a0.a
            android.content.Context r0 = com.facebook.a0.c()
            boolean r0 = com.facebook.a0.q(r0)
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L18
            com.facebook.internal.p0 r0 = com.facebook.internal.p0.a
            boolean r0 = com.facebook.internal.p0.X()
            if (r0 != 0) goto L18
            r0 = 1
            goto L19
        L18:
            r0 = 0
        L19:
            if (r0 == 0) goto L24
            com.facebook.o0.s0.e r0 = com.facebook.o0.s0.e.a
            boolean r0 = com.facebook.o0.s0.e.b()
            if (r0 == 0) goto L24
            goto L25
        L24:
            r1 = 0
        L25:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.o0.s0.c.b():boolean");
    }

    public static final void e(final String str, final v vVar) {
        m.f(str, "applicationId");
        m.f(vVar, "event");
        if (a.a(vVar)) {
            a0 a0Var = a0.a;
            a0.k().execute(new Runnable() { // from class: com.facebook.o0.s0.b
                @Override // java.lang.Runnable
                public final void run() {
                    c.f(str, vVar);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(String str, v vVar) {
        m.f(str, "$applicationId");
        m.f(vVar, "$event");
        e eVar = e.a;
        e.c(str, t.e(vVar));
    }

    public static final void g(final String str, final String str2) {
        a0 a0Var = a0.a;
        final Context c2 = a0.c();
        if (c2 == null || str == null || str2 == null) {
            return;
        }
        a0.k().execute(new Runnable() { // from class: com.facebook.o0.s0.a
            @Override // java.lang.Runnable
            public final void run() {
                c.h(c2, str2, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(Context context, String str, String str2) {
        m.f(context, "$context");
        SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
        String n = m.n(str2, "pingForOnDevice");
        if (sharedPreferences.getLong(n, 0L) == 0) {
            e eVar = e.a;
            e.e(str2);
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.putLong(n, System.currentTimeMillis());
            edit.apply();
        }
    }
}
