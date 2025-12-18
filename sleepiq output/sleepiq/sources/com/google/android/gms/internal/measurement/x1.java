package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.Arrays;
import okhttp3.HttpUrl;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes2.dex */
final class x1 extends zzeg {

    /* renamed from: f, reason: collision with root package name */
    private final byte[] f17284f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f17285g;

    /* renamed from: h, reason: collision with root package name */
    private int f17286h;

    /* renamed from: i, reason: collision with root package name */
    private int f17287i;

    /* renamed from: j, reason: collision with root package name */
    private int f17288j;

    /* renamed from: k, reason: collision with root package name */
    private int f17289k;
    private int l;
    private int m;

    private x1(byte[] bArr, int i2, int i3, boolean z) {
        super();
        this.m = Integer.MAX_VALUE;
        this.f17284f = bArr;
        this.f17286h = i3 + i2;
        this.f17288j = i2;
        this.f17289k = i2;
        this.f17285g = z;
    }

    private final byte C() throws IOException {
        int i2 = this.f17288j;
        if (i2 == this.f17286h) {
            throw zzfo.a();
        }
        byte[] bArr = this.f17284f;
        this.f17288j = i2 + 1;
        return bArr[i2];
    }

    private final void D(int i2) throws IOException {
        if (i2 >= 0) {
            int i3 = this.f17286h;
            int i4 = this.f17288j;
            if (i2 <= i3 - i4) {
                this.f17288j = i4 + i2;
                return;
            }
        }
        if (i2 >= 0) {
            throw zzfo.a();
        }
        throw zzfo.b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0066, code lost:
    
        if (r2[r3] >= 0) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final int E() throws java.io.IOException {
        /*
            r5 = this;
            int r0 = r5.f17288j
            int r1 = r5.f17286h
            if (r1 == r0) goto L6b
            byte[] r2 = r5.f17284f
            int r3 = r0 + 1
            r0 = r2[r0]
            if (r0 < 0) goto L11
            r5.f17288j = r3
            return r0
        L11:
            int r1 = r1 - r3
            r4 = 9
            if (r1 < r4) goto L6b
            int r1 = r3 + 1
            r3 = r2[r3]
            int r3 = r3 << 7
            r0 = r0 ^ r3
            if (r0 >= 0) goto L22
            r0 = r0 ^ (-128(0xffffffffffffff80, float:NaN))
            goto L68
        L22:
            int r3 = r1 + 1
            r1 = r2[r1]
            int r1 = r1 << 14
            r0 = r0 ^ r1
            if (r0 < 0) goto L2f
            r0 = r0 ^ 16256(0x3f80, float:2.278E-41)
        L2d:
            r1 = r3
            goto L68
        L2f:
            int r1 = r3 + 1
            r3 = r2[r3]
            int r3 = r3 << 21
            r0 = r0 ^ r3
            if (r0 >= 0) goto L3d
            r2 = -2080896(0xffffffffffe03f80, float:NaN)
            r0 = r0 ^ r2
            goto L68
        L3d:
            int r3 = r1 + 1
            r1 = r2[r1]
            int r4 = r1 << 28
            r0 = r0 ^ r4
            r4 = 266354560(0xfe03f80, float:2.2112565E-29)
            r0 = r0 ^ r4
            if (r1 >= 0) goto L2d
            int r1 = r3 + 1
            r3 = r2[r3]
            if (r3 >= 0) goto L68
            int r3 = r1 + 1
            r1 = r2[r1]
            if (r1 >= 0) goto L2d
            int r1 = r3 + 1
            r3 = r2[r3]
            if (r3 >= 0) goto L68
            int r3 = r1 + 1
            r1 = r2[r1]
            if (r1 >= 0) goto L2d
            int r1 = r3 + 1
            r2 = r2[r3]
            if (r2 < 0) goto L6b
        L68:
            r5.f17288j = r1
            return r0
        L6b:
            long r0 = r5.z()
            int r1 = (int) r0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.x1.E():int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00b0, code lost:
    
        if (r2[r0] >= 0) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final long F() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 189
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.x1.F():long");
    }

    private final int G() throws IOException {
        int i2 = this.f17288j;
        if (this.f17286h - i2 < 4) {
            throw zzfo.a();
        }
        byte[] bArr = this.f17284f;
        this.f17288j = i2 + 4;
        return ((bArr[i2 + 3] & 255) << 24) | (bArr[i2] & 255) | ((bArr[i2 + 1] & 255) << 8) | ((bArr[i2 + 2] & 255) << 16);
    }

    private final long H() throws IOException {
        int i2 = this.f17288j;
        if (this.f17286h - i2 < 8) {
            throw zzfo.a();
        }
        byte[] bArr = this.f17284f;
        this.f17288j = i2 + 8;
        return ((bArr[i2 + 7] & 255) << 56) | (bArr[i2] & 255) | ((bArr[i2 + 1] & 255) << 8) | ((bArr[i2 + 2] & 255) << 16) | ((bArr[i2 + 3] & 255) << 24) | ((bArr[i2 + 4] & 255) << 32) | ((bArr[i2 + 5] & 255) << 40) | ((bArr[i2 + 6] & 255) << 48);
    }

    private final void I() {
        int i2 = this.f17286h + this.f17287i;
        this.f17286h = i2;
        int i3 = i2 - this.f17289k;
        int i4 = this.m;
        if (i3 <= i4) {
            this.f17287i = 0;
            return;
        }
        int i5 = i3 - i4;
        this.f17287i = i5;
        this.f17286h = i2 - i5;
    }

    @Override // com.google.android.gms.internal.measurement.zzeg
    public final boolean A() throws IOException {
        return this.f17288j == this.f17286h;
    }

    @Override // com.google.android.gms.internal.measurement.zzeg
    public final int B() {
        return this.f17288j - this.f17289k;
    }

    @Override // com.google.android.gms.internal.measurement.zzeg
    public final int a() throws IOException {
        if (A()) {
            this.l = 0;
            return 0;
        }
        int E = E();
        this.l = E;
        if ((E >>> 3) != 0) {
            return E;
        }
        throw zzfo.d();
    }

    @Override // com.google.android.gms.internal.measurement.zzeg
    public final void d(int i2) throws zzfo {
        if (this.l != i2) {
            throw zzfo.e();
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzeg
    public final double e() throws IOException {
        return Double.longBitsToDouble(H());
    }

    @Override // com.google.android.gms.internal.measurement.zzeg
    public final boolean f(int i2) throws IOException {
        int a;
        int i3 = i2 & 7;
        int i4 = 0;
        if (i3 == 0) {
            if (this.f17286h - this.f17288j < 10) {
                while (i4 < 10) {
                    if (C() < 0) {
                        i4++;
                    }
                }
                throw zzfo.c();
            }
            while (i4 < 10) {
                byte[] bArr = this.f17284f;
                int i5 = this.f17288j;
                this.f17288j = i5 + 1;
                if (bArr[i5] < 0) {
                    i4++;
                }
            }
            throw zzfo.c();
            return true;
        }
        if (i3 == 1) {
            D(8);
            return true;
        }
        if (i3 == 2) {
            D(E());
            return true;
        }
        if (i3 != 3) {
            if (i3 == 4) {
                return false;
            }
            if (i3 != 5) {
                throw zzfo.f();
            }
            D(4);
            return true;
        }
        do {
            a = a();
            if (a == 0) {
                break;
            }
        } while (f(a));
        d(((i2 >>> 3) << 3) | 4);
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zzeg
    public final float g() throws IOException {
        return Float.intBitsToFloat(G());
    }

    @Override // com.google.android.gms.internal.measurement.zzeg
    public final int h(int i2) throws zzfo {
        if (i2 < 0) {
            throw zzfo.b();
        }
        int B = i2 + B();
        int i3 = this.m;
        if (B > i3) {
            throw zzfo.a();
        }
        this.m = B;
        I();
        return i3;
    }

    @Override // com.google.android.gms.internal.measurement.zzeg
    public final long i() throws IOException {
        return F();
    }

    @Override // com.google.android.gms.internal.measurement.zzeg
    public final void j(int i2) {
        this.m = i2;
        I();
    }

    @Override // com.google.android.gms.internal.measurement.zzeg
    public final long l() throws IOException {
        return F();
    }

    @Override // com.google.android.gms.internal.measurement.zzeg
    public final int m() throws IOException {
        return E();
    }

    @Override // com.google.android.gms.internal.measurement.zzeg
    public final long n() throws IOException {
        return H();
    }

    @Override // com.google.android.gms.internal.measurement.zzeg
    public final int o() throws IOException {
        return G();
    }

    @Override // com.google.android.gms.internal.measurement.zzeg
    public final boolean p() throws IOException {
        return F() != 0;
    }

    @Override // com.google.android.gms.internal.measurement.zzeg
    public final String q() throws IOException {
        int E = E();
        if (E > 0 && E <= this.f17286h - this.f17288j) {
            String str = new String(this.f17284f, this.f17288j, E, zzff.a);
            this.f17288j += E;
            return str;
        }
        if (E == 0) {
            return HttpUrl.FRAGMENT_ENCODE_SET;
        }
        if (E < 0) {
            throw zzfo.b();
        }
        throw zzfo.a();
    }

    @Override // com.google.android.gms.internal.measurement.zzeg
    public final String r() throws IOException {
        int E = E();
        if (E > 0) {
            int i2 = this.f17286h;
            int i3 = this.f17288j;
            if (E <= i2 - i3) {
                String k2 = n4.k(this.f17284f, i3, E);
                this.f17288j += E;
                return k2;
            }
        }
        if (E == 0) {
            return HttpUrl.FRAGMENT_ENCODE_SET;
        }
        if (E <= 0) {
            throw zzfo.b();
        }
        throw zzfo.a();
    }

    @Override // com.google.android.gms.internal.measurement.zzeg
    public final zzdu s() throws IOException {
        byte[] bArr;
        int E = E();
        if (E > 0) {
            int i2 = this.f17286h;
            int i3 = this.f17288j;
            if (E <= i2 - i3) {
                zzdu q = zzdu.q(this.f17284f, i3, E);
                this.f17288j += E;
                return q;
            }
        }
        if (E == 0) {
            return zzdu.f17368f;
        }
        if (E > 0) {
            int i4 = this.f17286h;
            int i5 = this.f17288j;
            if (E <= i4 - i5) {
                int i6 = E + i5;
                this.f17288j = i6;
                bArr = Arrays.copyOfRange(this.f17284f, i5, i6);
                return zzdu.o(bArr);
            }
        }
        if (E > 0) {
            throw zzfo.a();
        }
        if (E != 0) {
            throw zzfo.b();
        }
        bArr = zzff.f17408c;
        return zzdu.o(bArr);
    }

    @Override // com.google.android.gms.internal.measurement.zzeg
    public final int t() throws IOException {
        return E();
    }

    @Override // com.google.android.gms.internal.measurement.zzeg
    public final int u() throws IOException {
        return E();
    }

    @Override // com.google.android.gms.internal.measurement.zzeg
    public final int v() throws IOException {
        return G();
    }

    @Override // com.google.android.gms.internal.measurement.zzeg
    public final long w() throws IOException {
        return H();
    }

    @Override // com.google.android.gms.internal.measurement.zzeg
    public final int x() throws IOException {
        return zzeg.k(E());
    }

    @Override // com.google.android.gms.internal.measurement.zzeg
    public final long y() throws IOException {
        return zzeg.b(F());
    }

    @Override // com.google.android.gms.internal.measurement.zzeg
    final long z() throws IOException {
        long j2 = 0;
        for (int i2 = 0; i2 < 64; i2 += 7) {
            j2 |= (r3 & Byte.MAX_VALUE) << i2;
            if ((C() & 128) == 0) {
                return j2;
            }
        }
        throw zzfo.c();
    }
}
