package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.SystemClock;
import android.view.Surface;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

@TargetApi(16)
/* loaded from: classes2.dex */
public abstract class zzgr extends zzhp {
    private int A;
    private boolean B;
    private boolean C;
    private boolean D;
    private boolean E;
    private long F;

    /* renamed from: b, reason: collision with root package name */
    public final zzga f16252b;

    /* renamed from: c, reason: collision with root package name */
    private final zzhz f16253c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f16254d;

    /* renamed from: e, reason: collision with root package name */
    private final zzhn f16255e;

    /* renamed from: f, reason: collision with root package name */
    private final zzhm f16256f;

    /* renamed from: g, reason: collision with root package name */
    private final zzhk f16257g;

    /* renamed from: h, reason: collision with root package name */
    private final List<Long> f16258h;

    /* renamed from: i, reason: collision with root package name */
    private final MediaCodec.BufferInfo f16259i;

    /* renamed from: j, reason: collision with root package name */
    private final zzgw f16260j;

    /* renamed from: k, reason: collision with root package name */
    protected final Handler f16261k;
    private zzhj l;
    private zzhw m;
    private MediaCodec n;
    private boolean o;
    private ByteBuffer[] p;
    private ByteBuffer[] q;
    private long r;
    private int s;
    private int t;
    private boolean u;
    private boolean v;
    private int w;
    private int x;
    private boolean y;
    private int z;

    public zzgr(zzhn zzhnVar, zzhz zzhzVar, boolean z, Handler handler, zzgw zzgwVar) {
        zzkh.d(zzkq.a >= 16);
        this.f16255e = zzhnVar;
        this.f16253c = null;
        this.f16254d = true;
        this.f16261k = handler;
        this.f16260j = zzgwVar;
        this.f16252b = new zzga();
        this.f16256f = new zzhm(0);
        this.f16257g = new zzhk();
        this.f16258h = new ArrayList();
        this.f16259i = new MediaCodec.BufferInfo();
        this.w = 0;
        this.x = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x011a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x011b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean G(boolean r18) throws java.io.IOException, com.google.android.gms.internal.ads.zzgd {
        /*
            Method dump skipped, instructions count: 387
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzgr.G(boolean):boolean");
    }

    private final void L() throws zzgd {
        this.r = -1L;
        this.s = -1;
        this.t = -1;
        this.E = true;
        this.D = false;
        this.f16258h.clear();
        if (zzkq.a < 18 || this.x != 0) {
            K();
            H();
        } else {
            this.n.flush();
            this.y = false;
        }
        if (!this.v || this.l == null) {
            return;
        }
        this.w = 1;
    }

    private final void x(MediaCodec.CryptoException cryptoException) {
        Handler handler = this.f16261k;
        if (handler == null || this.f16260j == null) {
            return;
        }
        handler.post(new dz(this, cryptoException));
    }

    private final void z(zzgv zzgvVar) throws zzgd {
        Handler handler = this.f16261k;
        if (handler != null && this.f16260j != null) {
            handler.post(new cz(this, zzgvVar));
        }
        throw new zzgd(zzgvVar);
    }

    protected void A(zzhj zzhjVar, MediaFormat mediaFormat) {
    }

    protected void B(zzhk zzhkVar) throws zzgd {
        zzhj zzhjVar = this.l;
        zzhj zzhjVar2 = zzhkVar.a;
        this.l = zzhjVar2;
        this.m = zzhkVar.f16278b;
        MediaCodec mediaCodec = this.n;
        if (mediaCodec != null && D(mediaCodec, this.o, zzhjVar, zzhjVar2)) {
            this.v = true;
            this.w = 1;
        } else if (this.y) {
            this.x = 1;
        } else {
            K();
            H();
        }
    }

    protected abstract boolean C(long j2, long j3, MediaCodec mediaCodec, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo, int i2, boolean z) throws zzgd;

    protected boolean D(MediaCodec mediaCodec, boolean z, zzhj zzhjVar, zzhj zzhjVar2) {
        return false;
    }

    protected boolean E(String str) {
        return true;
    }

    protected zzgc F(String str, boolean z) throws zzgz {
        return zzgx.b(str, z);
    }

    protected final void H() throws zzgd {
        MediaCrypto mediaCrypto;
        zzgc zzgcVar;
        if (I()) {
            String str = this.l.a;
            boolean z = false;
            zzhw zzhwVar = this.m;
            if (zzhwVar != null) {
                zzhz zzhzVar = this.f16253c;
                if (zzhzVar == null) {
                    throw new zzgd("Media requires a DrmSessionManager");
                }
                if (!this.u) {
                    zzhzVar.c(zzhwVar);
                    this.u = true;
                }
                int state = this.f16253c.getState();
                if (state == 0) {
                    throw new zzgd(this.f16253c.b());
                }
                if (state != 3 && state != 4) {
                    return;
                }
                mediaCrypto = this.f16253c.d();
                z = this.f16253c.a(str);
            } else {
                mediaCrypto = null;
            }
            try {
                zzgcVar = F(str, z);
            } catch (zzgz e2) {
                z(new zzgv(this.l, e2, -49998));
                zzgcVar = null;
            }
            if (zzgcVar == null) {
                z(new zzgv(this.l, (Throwable) null, -49999));
            }
            String str2 = zzgcVar.a;
            this.o = zzgcVar.f16240b;
            try {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                MediaCodec createByCodecName = MediaCodec.createByCodecName(str2);
                this.n = createByCodecName;
                y(createByCodecName, str2, this.l.i(), mediaCrypto);
                this.n.start();
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                long j2 = elapsedRealtime2 - elapsedRealtime;
                Handler handler = this.f16261k;
                if (handler != null && this.f16260j != null) {
                    handler.post(new ez(this, str2, elapsedRealtime2, j2));
                }
                this.p = this.n.getInputBuffers();
                this.q = this.n.getOutputBuffers();
            } catch (Exception e3) {
                z(new zzgv(this.l, e3, str2));
            }
            this.r = c() == 3 ? SystemClock.elapsedRealtime() : -1L;
            this.s = -1;
            this.t = -1;
            this.E = true;
            this.f16252b.a++;
        }
    }

    protected boolean I() {
        return this.n == null && this.l != null;
    }

    protected final boolean J() {
        return this.n != null;
    }

    protected final void K() {
        if (this.n != null) {
            this.r = -1L;
            this.s = -1;
            this.t = -1;
            this.D = false;
            this.f16258h.clear();
            this.p = null;
            this.q = null;
            this.v = false;
            this.y = false;
            this.o = false;
            this.w = 0;
            this.x = 0;
            this.f16252b.f16228b++;
            try {
                this.n.stop();
                try {
                    this.n.release();
                } finally {
                }
            } catch (Throwable th) {
                try {
                    this.n.release();
                    throw th;
                } finally {
                }
            }
        }
    }

    protected final int M() {
        return this.A;
    }

    @Override // com.google.android.gms.internal.ads.zzhp
    protected final long b() {
        return this.f16255e.v(this.z).f16284b;
    }

    @Override // com.google.android.gms.internal.ads.zzhp
    protected boolean d() {
        if (this.l != null && !this.D) {
            if (this.A == 0 && this.t < 0) {
                if (SystemClock.elapsedRealtime() < this.r + 1000) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzhp
    protected void e() {
    }

    @Override // com.google.android.gms.internal.ads.zzhp
    protected void g() {
    }

    @Override // com.google.android.gms.internal.ads.zzhp
    protected void i(long j2) throws zzgd {
        this.F = j2;
        this.f16255e.t(j2);
        this.A = 0;
        this.B = false;
        this.C = false;
    }

    @Override // com.google.android.gms.internal.ads.zzhp
    protected final void l(long j2, long j3) throws zzgd {
        int i2;
        boolean z;
        int i3;
        try {
            if (this.f16255e.x(j2)) {
                i2 = this.A;
                if (i2 == 0) {
                    i2 = 1;
                }
            } else {
                i2 = 0;
            }
            this.A = i2;
            if (this.n != null && this.f16255e.w(this.z, this.F, this.f16257g, this.f16256f, true) == -5) {
                L();
            }
            if (this.l == null && this.f16255e.w(this.z, this.F, this.f16257g, this.f16256f, false) == -4) {
                B(this.f16257g);
            }
            if (this.n == null && I()) {
                H();
            }
            if (this.n != null) {
                do {
                    if (!this.C) {
                        if (this.t < 0) {
                            this.t = this.n.dequeueOutputBuffer(this.f16259i, 0L);
                        }
                        int i4 = this.t;
                        if (i4 == -2) {
                            A(this.l, this.n.getOutputFormat());
                            this.f16252b.f16229c++;
                        } else if (i4 == -3) {
                            this.q = this.n.getOutputBuffers();
                            this.f16252b.f16230d++;
                        } else if (i4 >= 0) {
                            MediaCodec.BufferInfo bufferInfo = this.f16259i;
                            if ((bufferInfo.flags & 4) == 0) {
                                long j4 = bufferInfo.presentationTimeUs;
                                int size = this.f16258h.size();
                                int i5 = 0;
                                while (true) {
                                    if (i5 >= size) {
                                        i3 = -1;
                                        break;
                                    } else {
                                        if (this.f16258h.get(i5).longValue() == j4) {
                                            i3 = i5;
                                            break;
                                        }
                                        i5++;
                                    }
                                }
                                MediaCodec mediaCodec = this.n;
                                ByteBuffer[] byteBufferArr = this.q;
                                int i6 = this.t;
                                if (C(j2, j3, mediaCodec, byteBufferArr[i6], this.f16259i, i6, i3 != -1)) {
                                    if (i3 != -1) {
                                        this.f16258h.remove(i3);
                                    } else {
                                        this.F = this.f16259i.presentationTimeUs;
                                    }
                                    this.t = -1;
                                }
                            } else if (this.x == 2) {
                                K();
                                H();
                            } else {
                                this.C = true;
                            }
                        }
                        z = true;
                    }
                    z = false;
                } while (z);
                if (G(true)) {
                    while (G(false)) {
                    }
                }
            }
            this.f16252b.a();
        } catch (IOException e2) {
            throw new zzgd(e2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhp
    protected void m(long j2, boolean z) {
        this.f16255e.q(this.z, j2);
        this.A = 0;
        this.B = false;
        this.C = false;
        this.D = false;
        this.F = j2;
    }

    @Override // com.google.android.gms.internal.ads.zzhp
    protected final int o(long j2) throws zzgd {
        try {
            if (!this.f16255e.u(j2)) {
                return 0;
            }
            for (int i2 = 0; i2 < this.f16255e.s(); i2++) {
                if (E(this.f16255e.v(i2).a)) {
                    this.z = i2;
                    return 1;
                }
            }
            return -1;
        } catch (IOException e2) {
            throw new zzgd(e2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhp
    protected final long q() {
        long r = this.f16255e.r();
        return (r == -1 || r == -3) ? r : Math.max(r, t());
    }

    @Override // com.google.android.gms.internal.ads.zzhp
    protected boolean s() {
        return this.C;
    }

    @Override // com.google.android.gms.internal.ads.zzhp
    protected long t() {
        return this.F;
    }

    @Override // com.google.android.gms.internal.ads.zzhp
    protected void u() {
        this.l = null;
        this.m = null;
        try {
            K();
            try {
                if (this.u) {
                    this.f16253c.close();
                    this.u = false;
                }
            } finally {
            }
        } catch (Throwable th) {
            try {
                if (this.u) {
                    this.f16253c.close();
                    this.u = false;
                }
                throw th;
            } finally {
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhp
    protected final void v() {
        this.f16255e.c();
    }

    protected void y(MediaCodec mediaCodec, String str, MediaFormat mediaFormat, MediaCrypto mediaCrypto) {
        mediaCodec.configure(mediaFormat, (Surface) null, mediaCrypto, 0);
    }
}
