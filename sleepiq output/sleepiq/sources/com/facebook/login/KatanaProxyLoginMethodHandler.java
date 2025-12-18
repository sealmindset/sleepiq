package com.facebook.login;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: KatanaProxyLoginMethodHandler.kt */
/* loaded from: classes2.dex */
public final class KatanaProxyLoginMethodHandler extends NativeAppLoginMethodHandler {

    /* renamed from: k, reason: collision with root package name */
    private final String f9959k;

    /* renamed from: j, reason: collision with root package name */
    public static final b f9958j = new b(null);
    public static final Parcelable.Creator<KatanaProxyLoginMethodHandler> CREATOR = new a();

    /* compiled from: KatanaProxyLoginMethodHandler.kt */
    public static final class a implements Parcelable.Creator<KatanaProxyLoginMethodHandler> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public KatanaProxyLoginMethodHandler createFromParcel(Parcel parcel) {
            kotlin.jvm.internal.m.f(parcel, "source");
            return new KatanaProxyLoginMethodHandler(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public KatanaProxyLoginMethodHandler[] newArray(int i2) {
            return new KatanaProxyLoginMethodHandler[i2];
        }
    }

    /* compiled from: KatanaProxyLoginMethodHandler.kt */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KatanaProxyLoginMethodHandler(LoginClient loginClient) {
        super(loginClient);
        kotlin.jvm.internal.m.f(loginClient, "loginClient");
        this.f9959k = "katana_proxy_auth";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.facebook.login.LoginMethodHandler
    public String f() {
        return this.f9959k;
    }

    @Override // com.facebook.login.LoginMethodHandler
    public boolean n() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0079  */
    @Override // com.facebook.login.LoginMethodHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int o(com.facebook.login.LoginClient.Request r24) {
        /*
            r23 = this;
            r0 = r23
            java.lang.String r1 = "request"
            r2 = r24
            kotlin.jvm.internal.m.f(r2, r1)
            com.facebook.login.t r1 = r24.j()
            boolean r3 = com.facebook.a0.r
            r4 = 1
            r5 = 0
            if (r3 == 0) goto L23
            com.facebook.internal.v r3 = com.facebook.internal.v.a
            java.lang.String r3 = com.facebook.internal.v.a()
            if (r3 == 0) goto L23
            boolean r1 = r1.k()
            if (r1 == 0) goto L23
            r15 = 1
            goto L24
        L23:
            r15 = 0
        L24:
            com.facebook.login.LoginClient$c r1 = com.facebook.login.LoginClient.f9960f
            java.lang.String r1 = r1.a()
            com.facebook.internal.k0 r3 = com.facebook.internal.k0.a
            com.facebook.login.LoginClient r3 = r23.d()
            androidx.fragment.app.d r6 = r3.i()
            java.lang.String r7 = r24.a()
            java.util.Set r8 = r24.n()
            boolean r10 = r24.s()
            boolean r11 = r24.p()
            com.facebook.login.r r3 = r24.g()
            if (r3 != 0) goto L4c
            com.facebook.login.r r3 = com.facebook.login.r.NONE
        L4c:
            r12 = r3
            java.lang.String r3 = r24.b()
            java.lang.String r13 = r0.c(r3)
            java.lang.String r14 = r24.c()
            java.lang.String r16 = r24.l()
            boolean r17 = r24.o()
            boolean r18 = r24.q()
            boolean r19 = r24.z()
            java.lang.String r20 = r24.m()
            java.lang.String r21 = r24.d()
            com.facebook.login.p r2 = r24.e()
            if (r2 != 0) goto L79
            r2 = 0
            goto L7d
        L79:
            java.lang.String r2 = r2.name()
        L7d:
            r22 = r2
            r9 = r1
            java.util.List r2 = com.facebook.internal.k0.m(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            java.lang.String r3 = "e2e"
            r0.a(r3, r1)
            java.util.Iterator r1 = r2.iterator()
            r2 = 0
        L8e:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto La8
            int r2 = r2 + r4
            java.lang.Object r3 = r1.next()
            android.content.Intent r3 = (android.content.Intent) r3
            com.facebook.login.LoginClient$c r6 = com.facebook.login.LoginClient.f9960f
            int r6 = r6.b()
            boolean r3 = r0.B(r3, r6)
            if (r3 == 0) goto L8e
            return r2
        La8:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.login.KatanaProxyLoginMethodHandler.o(com.facebook.login.LoginClient$Request):int");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KatanaProxyLoginMethodHandler(Parcel parcel) {
        super(parcel);
        kotlin.jvm.internal.m.f(parcel, "source");
        this.f9959k = "katana_proxy_auth";
    }
}
