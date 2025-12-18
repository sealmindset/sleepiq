package com.facebook.internal;

import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.InstallReferrerStateListener;

/* compiled from: InstallReferrerUtil.kt */
/* loaded from: classes2.dex */
public final class g0 {
    public static final g0 a = new g0();

    /* compiled from: InstallReferrerUtil.kt */
    public interface a {
        void a(String str);
    }

    /* compiled from: InstallReferrerUtil.kt */
    public static final class b implements InstallReferrerStateListener {
        final /* synthetic */ InstallReferrerClient a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ a f9775b;

        b(InstallReferrerClient installReferrerClient, a aVar) {
            this.a = installReferrerClient;
            this.f9775b = aVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x002d, code lost:
        
            if (r0 != false) goto L14;
         */
        @Override // com.android.installreferrer.api.InstallReferrerStateListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void a(int r5) {
            /*
                r4 = this;
                r0 = 2
                if (r5 == 0) goto Lc
                if (r5 == r0) goto L6
                goto L39
            L6:
                com.facebook.internal.g0 r5 = com.facebook.internal.g0.a
                com.facebook.internal.g0.a(r5)
                goto L39
            Lc:
                com.android.installreferrer.api.InstallReferrerClient r5 = r4.a     // Catch: java.lang.Throwable -> L3e
                com.android.installreferrer.api.ReferrerDetails r5 = r5.b()     // Catch: java.lang.Throwable -> L3e
                java.lang.String r1 = "{\n                      referrerClient.installReferrer\n                    }"
                kotlin.jvm.internal.m.e(r5, r1)     // Catch: java.lang.Throwable -> L3e
                java.lang.String r5 = r5.a()
                if (r5 == 0) goto L34
                java.lang.String r1 = "fb"
                r2 = 0
                r3 = 0
                boolean r1 = kotlin.text.l.J(r5, r1, r2, r0, r3)
                if (r1 != 0) goto L2f
                java.lang.String r1 = "facebook"
                boolean r0 = kotlin.text.l.J(r5, r1, r2, r0, r3)
                if (r0 == 0) goto L34
            L2f:
                com.facebook.internal.g0$a r0 = r4.f9775b
                r0.a(r5)
            L34:
                com.facebook.internal.g0 r5 = com.facebook.internal.g0.a
                com.facebook.internal.g0.a(r5)
            L39:
                com.android.installreferrer.api.InstallReferrerClient r5 = r4.a
                r5.a()
            L3e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.internal.g0.b.a(int):void");
        }

        @Override // com.android.installreferrer.api.InstallReferrerStateListener
        public void b() {
        }
    }

    private g0() {
    }

    private final boolean b() {
        com.facebook.a0 a0Var = com.facebook.a0.a;
        return com.facebook.a0.c().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getBoolean("is_referrer_updated", false);
    }

    private final void c(a aVar) {
        com.facebook.a0 a0Var = com.facebook.a0.a;
        InstallReferrerClient a2 = InstallReferrerClient.c(com.facebook.a0.c()).a();
        try {
            a2.d(new b(a2, aVar));
        } catch (Exception unused) {
        }
    }

    public static final void d(a aVar) {
        kotlin.jvm.internal.m.f(aVar, "callback");
        g0 g0Var = a;
        if (g0Var.b()) {
            return;
        }
        g0Var.c(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        com.facebook.a0 a0Var = com.facebook.a0.a;
        com.facebook.a0.c().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).edit().putBoolean("is_referrer_updated", true).apply();
    }
}
