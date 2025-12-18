package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.Surface;

@TargetApi(17)
/* loaded from: classes2.dex */
public final class zztd extends Surface {

    /* renamed from: f, reason: collision with root package name */
    private static boolean f16757f;

    /* renamed from: g, reason: collision with root package name */
    private static boolean f16758g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f16759h;

    /* renamed from: i, reason: collision with root package name */
    private final r30 f16760i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f16761j;

    private zztd(r30 r30Var, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.f16760i = r30Var;
        this.f16759h = z;
    }

    public static zztd a(Context context, boolean z) {
        if (zzsy.a < 17) {
            throw new UnsupportedOperationException("Unsupported prior to API level 17");
        }
        zzsk.e(!z || b(context));
        return new r30().b(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized boolean b(android.content.Context r6) {
        /*
            java.lang.Class<com.google.android.gms.internal.ads.zztd> r0 = com.google.android.gms.internal.ads.zztd.class
            monitor-enter(r0)
            boolean r1 = com.google.android.gms.internal.ads.zztd.f16758g     // Catch: java.lang.Throwable -> L53
            if (r1 != 0) goto L4f
            int r1 = com.google.android.gms.internal.ads.zzsy.a     // Catch: java.lang.Throwable -> L53
            r2 = 17
            r3 = 1
            if (r1 < r2) goto L4d
            r2 = 0
            android.opengl.EGLDisplay r4 = android.opengl.EGL14.eglGetDisplay(r2)     // Catch: java.lang.Throwable -> L53
            r5 = 12373(0x3055, float:1.7338E-41)
            java.lang.String r4 = android.opengl.EGL14.eglQueryString(r4, r5)     // Catch: java.lang.Throwable -> L53
            if (r4 == 0) goto L4b
            java.lang.String r5 = "EGL_EXT_protected_content"
            boolean r4 = r4.contains(r5)     // Catch: java.lang.Throwable -> L53
            if (r4 == 0) goto L4b
            r4 = 24
            if (r1 != r4) goto L47
            java.lang.String r1 = com.google.android.gms.internal.ads.zzsy.f16742d     // Catch: java.lang.Throwable -> L53
            java.lang.String r4 = "SM-G950"
            boolean r4 = r1.startsWith(r4)     // Catch: java.lang.Throwable -> L53
            if (r4 != 0) goto L39
            java.lang.String r4 = "SM-G955"
            boolean r1 = r1.startsWith(r4)     // Catch: java.lang.Throwable -> L53
            if (r1 == 0) goto L47
        L39:
            android.content.pm.PackageManager r6 = r6.getPackageManager()     // Catch: java.lang.Throwable -> L53
            java.lang.String r1 = "android.hardware.vr.high_performance"
            boolean r6 = r6.hasSystemFeature(r1)     // Catch: java.lang.Throwable -> L53
            if (r6 != 0) goto L47
            r6 = 1
            goto L48
        L47:
            r6 = 0
        L48:
            if (r6 != 0) goto L4b
            r2 = 1
        L4b:
            com.google.android.gms.internal.ads.zztd.f16757f = r2     // Catch: java.lang.Throwable -> L53
        L4d:
            com.google.android.gms.internal.ads.zztd.f16758g = r3     // Catch: java.lang.Throwable -> L53
        L4f:
            boolean r6 = com.google.android.gms.internal.ads.zztd.f16757f     // Catch: java.lang.Throwable -> L53
            monitor-exit(r0)
            return r6
        L53:
            r6 = move-exception
            monitor-exit(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zztd.b(android.content.Context):boolean");
    }

    @Override // android.view.Surface
    public final void release() {
        super.release();
        synchronized (this.f16760i) {
            if (!this.f16761j) {
                this.f16760i.a();
                this.f16761j = true;
            }
        }
    }
}
