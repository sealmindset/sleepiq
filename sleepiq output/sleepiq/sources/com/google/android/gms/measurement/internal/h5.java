package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes2.dex */
final class h5 implements Runnable {

    /* renamed from: f, reason: collision with root package name */
    private final /* synthetic */ boolean f17804f;

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ zzhc f17805g;

    h5(zzhc zzhcVar, boolean z) {
        this.f17805g = zzhcVar;
        this.f17804f = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f17805g.B0(this.f17804f);
    }
}
