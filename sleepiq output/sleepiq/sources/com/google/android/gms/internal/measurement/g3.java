package com.google.android.gms.internal.measurement;

import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.internal.measurement.zzfd;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import okhttp3.HttpUrl;
import sun.misc.Unsafe;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes2.dex */
final class g3<T> implements p3<T> {
    private static final int[] a = new int[0];

    /* renamed from: b, reason: collision with root package name */
    private static final Unsafe f17156b = k4.t();

    /* renamed from: c, reason: collision with root package name */
    private final int[] f17157c;

    /* renamed from: d, reason: collision with root package name */
    private final Object[] f17158d;

    /* renamed from: e, reason: collision with root package name */
    private final int f17159e;

    /* renamed from: f, reason: collision with root package name */
    private final int f17160f;

    /* renamed from: g, reason: collision with root package name */
    private final zzgo f17161g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f17162h;

    /* renamed from: i, reason: collision with root package name */
    private final boolean f17163i;

    /* renamed from: j, reason: collision with root package name */
    private final boolean f17164j;

    /* renamed from: k, reason: collision with root package name */
    private final boolean f17165k;
    private final int[] l;
    private final int m;
    private final int n;
    private final j3 o;
    private final s2 p;
    private final h4<?, ?> q;
    private final d2<?> r;
    private final a3 s;

    private g3(int[] iArr, Object[] objArr, int i2, int i3, zzgo zzgoVar, boolean z, boolean z2, int[] iArr2, int i4, int i5, j3 j3Var, s2 s2Var, h4<?, ?> h4Var, d2<?> d2Var, a3 a3Var) {
        this.f17157c = iArr;
        this.f17158d = objArr;
        this.f17159e = i2;
        this.f17160f = i3;
        this.f17163i = zzgoVar instanceof zzfd;
        this.f17164j = z;
        this.f17162h = d2Var != null && d2Var.h(zzgoVar);
        this.f17165k = false;
        this.l = iArr2;
        this.m = i4;
        this.n = i5;
        this.o = j3Var;
        this.p = s2Var;
        this.q = h4Var;
        this.r = d2Var;
        this.f17161g = zzgoVar;
        this.s = a3Var;
    }

    private final void A(T t, T t2, int i2) {
        long P = P(i2) & 1048575;
        if (B(t2, i2)) {
            Object F = k4.F(t, P);
            Object F2 = k4.F(t2, P);
            if (F != null && F2 != null) {
                k4.j(t, P, zzff.e(F, F2));
                I(t, i2);
            } else if (F2 != null) {
                k4.j(t, P, F2);
                I(t, i2);
            }
        }
    }

    private final boolean B(T t, int i2) {
        if (!this.f17164j) {
            int R = R(i2);
            return (k4.b(t, (long) (R & 1048575)) & (1 << (R >>> 20))) != 0;
        }
        int P = P(i2);
        long j2 = P & 1048575;
        switch ((P & 267386880) >>> 20) {
            case 0:
                return k4.C(t, j2) != 0.0d;
            case 1:
                return k4.x(t, j2) != 0.0f;
            case 2:
                return k4.o(t, j2) != 0;
            case 3:
                return k4.o(t, j2) != 0;
            case 4:
                return k4.b(t, j2) != 0;
            case 5:
                return k4.o(t, j2) != 0;
            case 6:
                return k4.b(t, j2) != 0;
            case 7:
                return k4.w(t, j2);
            case 8:
                Object F = k4.F(t, j2);
                if (F instanceof String) {
                    return !((String) F).isEmpty();
                }
                if (F instanceof zzdu) {
                    return !zzdu.f17368f.equals(F);
                }
                throw new IllegalArgumentException();
            case 9:
                return k4.F(t, j2) != null;
            case 10:
                return !zzdu.f17368f.equals(k4.F(t, j2));
            case 11:
                return k4.b(t, j2) != 0;
            case 12:
                return k4.b(t, j2) != 0;
            case 13:
                return k4.b(t, j2) != 0;
            case 14:
                return k4.o(t, j2) != 0;
            case 15:
                return k4.b(t, j2) != 0;
            case 16:
                return k4.o(t, j2) != 0;
            case 17:
                return k4.F(t, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean C(T t, int i2, int i3) {
        return k4.b(t, (long) (R(i3) & 1048575)) == i2;
    }

    private final boolean D(T t, int i2, int i3, int i4) {
        return this.f17164j ? B(t, i2) : (i3 & i4) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean E(Object obj, int i2, p3 p3Var) {
        return p3Var.e(k4.F(obj, i2 & 1048575));
    }

    private static <T> double F(T t, long j2) {
        return ((Double) k4.F(t, j2)).doubleValue();
    }

    private final int G(int i2, int i3) {
        int length = (this.f17157c.length / 3) - 1;
        while (i3 <= length) {
            int i4 = (length + i3) >>> 1;
            int i5 = i4 * 3;
            int i6 = this.f17157c[i5];
            if (i2 == i6) {
                return i5;
            }
            if (i2 < i6) {
                length = i4 - 1;
            } else {
                i3 = i4 + 1;
            }
        }
        return -1;
    }

    private final Object H(int i2) {
        return this.f17158d[(i2 / 3) << 1];
    }

    private final void I(T t, int i2) {
        if (this.f17164j) {
            return;
        }
        int R = R(i2);
        long j2 = R & 1048575;
        k4.h(t, j2, k4.b(t, j2) | (1 << (R >>> 20)));
    }

    private final void J(T t, int i2, int i3) {
        k4.h(t, R(i3) & 1048575, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:230:0x0496  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void K(T r19, com.google.android.gms.internal.measurement.y4 r20) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.g3.K(java.lang.Object, com.google.android.gms.internal.measurement.y4):void");
    }

    private final void L(T t, T t2, int i2) {
        int P = P(i2);
        int i3 = this.f17157c[i2];
        long j2 = P & 1048575;
        if (C(t2, i3, i2)) {
            Object F = k4.F(t, j2);
            Object F2 = k4.F(t2, j2);
            if (F != null && F2 != null) {
                k4.j(t, j2, zzff.e(F, F2));
                J(t, i3, i2);
            } else if (F2 != null) {
                k4.j(t, j2, F2);
                J(t, i3, i2);
            }
        }
    }

    private static <T> float M(T t, long j2) {
        return ((Float) k4.F(t, j2)).floatValue();
    }

    private final zzfk N(int i2) {
        return (zzfk) this.f17158d[((i2 / 3) << 1) + 1];
    }

    private final boolean O(T t, T t2, int i2) {
        return B(t, i2) == B(t2, i2);
    }

    private final int P(int i2) {
        return this.f17157c[i2 + 1];
    }

    private static <T> int Q(T t, long j2) {
        return ((Integer) k4.F(t, j2)).intValue();
    }

    private final int R(int i2) {
        return this.f17157c[i2 + 2];
    }

    private static <T> long S(T t, long j2) {
        return ((Long) k4.F(t, j2)).longValue();
    }

    private static zzhy T(Object obj) {
        zzfd zzfdVar = (zzfd) obj;
        zzhy zzhyVar = zzfdVar.zzb;
        if (zzhyVar != zzhy.a()) {
            return zzhyVar;
        }
        zzhy g2 = zzhy.g();
        zzfdVar.zzb = g2;
        return g2;
    }

    private static boolean U(int i2) {
        return (i2 & 536870912) != 0;
    }

    private static <T> boolean V(T t, long j2) {
        return ((Boolean) k4.F(t, j2)).booleanValue();
    }

    private final int W(int i2) {
        if (i2 < this.f17159e || i2 > this.f17160f) {
            return -1;
        }
        return G(i2, 0);
    }

    private final int k(int i2, int i3) {
        if (i2 < this.f17159e || i2 > this.f17160f) {
            return -1;
        }
        return G(i2, i3);
    }

    private static <UT, UB> int l(h4<UT, UB> h4Var, T t) {
        return h4Var.s(h4Var.k(t));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private final int m(T t, byte[] bArr, int i2, int i3, int i4, int i5, int i6, int i7, int i8, long j2, int i9, m1 m1Var) throws IOException {
        int k2;
        Unsafe unsafe = f17156b;
        long j3 = this.f17157c[i9 + 2] & 1048575;
        switch (i8) {
            case 51:
                if (i6 == 1) {
                    unsafe.putObject(t, j2, Double.valueOf(j1.m(bArr, i2)));
                    k2 = i2 + 8;
                    unsafe.putInt(t, j3, i5);
                    return k2;
                }
                return i2;
            case 52:
                if (i6 == 5) {
                    unsafe.putObject(t, j2, Float.valueOf(j1.o(bArr, i2)));
                    k2 = i2 + 4;
                    unsafe.putInt(t, j3, i5);
                    return k2;
                }
                return i2;
            case 53:
            case 54:
                if (i6 == 0) {
                    k2 = j1.k(bArr, i2, m1Var);
                    unsafe.putObject(t, j2, Long.valueOf(m1Var.f17218b));
                    unsafe.putInt(t, j3, i5);
                    return k2;
                }
                return i2;
            case 55:
            case 62:
                if (i6 == 0) {
                    k2 = j1.i(bArr, i2, m1Var);
                    unsafe.putObject(t, j2, Integer.valueOf(m1Var.a));
                    unsafe.putInt(t, j3, i5);
                    return k2;
                }
                return i2;
            case 56:
            case 65:
                if (i6 == 1) {
                    unsafe.putObject(t, j2, Long.valueOf(j1.l(bArr, i2)));
                    k2 = i2 + 8;
                    unsafe.putInt(t, j3, i5);
                    return k2;
                }
                return i2;
            case 57:
            case 64:
                if (i6 == 5) {
                    unsafe.putObject(t, j2, Integer.valueOf(j1.h(bArr, i2)));
                    k2 = i2 + 4;
                    unsafe.putInt(t, j3, i5);
                    return k2;
                }
                return i2;
            case 58:
                if (i6 == 0) {
                    k2 = j1.k(bArr, i2, m1Var);
                    unsafe.putObject(t, j2, Boolean.valueOf(m1Var.f17218b != 0));
                    unsafe.putInt(t, j3, i5);
                    return k2;
                }
                return i2;
            case 59:
                if (i6 == 2) {
                    int i10 = j1.i(bArr, i2, m1Var);
                    int i11 = m1Var.a;
                    if (i11 == 0) {
                        unsafe.putObject(t, j2, HttpUrl.FRAGMENT_ENCODE_SET);
                    } else {
                        if ((i7 & 536870912) != 0 && !n4.g(bArr, i10, i10 + i11)) {
                            throw zzfo.h();
                        }
                        unsafe.putObject(t, j2, new String(bArr, i10, i11, zzff.a));
                        i10 += i11;
                    }
                    unsafe.putInt(t, j3, i5);
                    return i10;
                }
                return i2;
            case 60:
                if (i6 == 2) {
                    int g2 = j1.g(r(i9), bArr, i2, i3, m1Var);
                    Object object = unsafe.getInt(t, j3) == i5 ? unsafe.getObject(t, j2) : null;
                    if (object == null) {
                        unsafe.putObject(t, j2, m1Var.f17219c);
                    } else {
                        unsafe.putObject(t, j2, zzff.e(object, m1Var.f17219c));
                    }
                    unsafe.putInt(t, j3, i5);
                    return g2;
                }
                return i2;
            case 61:
                if (i6 == 2) {
                    k2 = j1.q(bArr, i2, m1Var);
                    unsafe.putObject(t, j2, m1Var.f17219c);
                    unsafe.putInt(t, j3, i5);
                    return k2;
                }
                return i2;
            case 63:
                if (i6 == 0) {
                    int i12 = j1.i(bArr, i2, m1Var);
                    int i13 = m1Var.a;
                    zzfk N = N(i9);
                    if (N != null && !N.d(i13)) {
                        T(t).c(i4, Long.valueOf(i13));
                        return i12;
                    }
                    unsafe.putObject(t, j2, Integer.valueOf(i13));
                    k2 = i12;
                    unsafe.putInt(t, j3, i5);
                    return k2;
                }
                return i2;
            case 66:
                if (i6 == 0) {
                    k2 = j1.i(bArr, i2, m1Var);
                    unsafe.putObject(t, j2, Integer.valueOf(zzeg.k(m1Var.a)));
                    unsafe.putInt(t, j3, i5);
                    return k2;
                }
                return i2;
            case 67:
                if (i6 == 0) {
                    k2 = j1.k(bArr, i2, m1Var);
                    unsafe.putObject(t, j2, Long.valueOf(zzeg.b(m1Var.f17218b)));
                    unsafe.putInt(t, j3, i5);
                    return k2;
                }
                return i2;
            case 68:
                if (i6 == 3) {
                    k2 = j1.f(r(i9), bArr, i2, i3, (i4 & (-8)) | 4, m1Var);
                    Object object2 = unsafe.getInt(t, j3) == i5 ? unsafe.getObject(t, j2) : null;
                    if (object2 == null) {
                        unsafe.putObject(t, j2, m1Var.f17219c);
                    } else {
                        unsafe.putObject(t, j2, zzff.e(object2, m1Var.f17219c));
                    }
                    unsafe.putInt(t, j3, i5);
                    return k2;
                }
                return i2;
            default:
                return i2;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    private final int n(T t, byte[] bArr, int i2, int i3, int i4, int i5, int i6, int i7, long j2, int i8, long j3, m1 m1Var) throws IOException {
        int i9;
        int i10 = i2;
        Unsafe unsafe = f17156b;
        zzfl zzflVar = (zzfl) unsafe.getObject(t, j3);
        if (!zzflVar.a()) {
            int size = zzflVar.size();
            zzflVar = zzflVar.d(size == 0 ? 10 : size << 1);
            unsafe.putObject(t, j3, zzflVar);
        }
        switch (i8) {
            case 18:
            case 35:
                if (i6 == 2) {
                    b2 b2Var = (b2) zzflVar;
                    int i11 = j1.i(bArr, i10, m1Var);
                    int i12 = m1Var.a + i11;
                    while (i11 < i12) {
                        b2Var.f(j1.m(bArr, i11));
                        i11 += 8;
                    }
                    if (i11 == i12) {
                        return i11;
                    }
                    throw zzfo.a();
                }
                if (i6 == 1) {
                    b2 b2Var2 = (b2) zzflVar;
                    b2Var2.f(j1.m(bArr, i2));
                    while (true) {
                        int i13 = i10 + 8;
                        if (i13 >= i3) {
                            return i13;
                        }
                        i10 = j1.i(bArr, i13, m1Var);
                        if (i4 != m1Var.a) {
                            return i13;
                        }
                        b2Var2.f(j1.m(bArr, i10));
                    }
                }
                return i10;
            case 19:
            case 36:
                if (i6 == 2) {
                    l2 l2Var = (l2) zzflVar;
                    int i14 = j1.i(bArr, i10, m1Var);
                    int i15 = m1Var.a + i14;
                    while (i14 < i15) {
                        l2Var.f(j1.o(bArr, i14));
                        i14 += 4;
                    }
                    if (i14 == i15) {
                        return i14;
                    }
                    throw zzfo.a();
                }
                if (i6 == 5) {
                    l2 l2Var2 = (l2) zzflVar;
                    l2Var2.f(j1.o(bArr, i2));
                    while (true) {
                        int i16 = i10 + 4;
                        if (i16 >= i3) {
                            return i16;
                        }
                        i10 = j1.i(bArr, i16, m1Var);
                        if (i4 != m1Var.a) {
                            return i16;
                        }
                        l2Var2.f(j1.o(bArr, i10));
                    }
                }
                return i10;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i6 == 2) {
                    w2 w2Var = (w2) zzflVar;
                    int i17 = j1.i(bArr, i10, m1Var);
                    int i18 = m1Var.a + i17;
                    while (i17 < i18) {
                        i17 = j1.k(bArr, i17, m1Var);
                        w2Var.G0(m1Var.f17218b);
                    }
                    if (i17 == i18) {
                        return i17;
                    }
                    throw zzfo.a();
                }
                if (i6 == 0) {
                    w2 w2Var2 = (w2) zzflVar;
                    int k2 = j1.k(bArr, i10, m1Var);
                    w2Var2.G0(m1Var.f17218b);
                    while (k2 < i3) {
                        int i19 = j1.i(bArr, k2, m1Var);
                        if (i4 != m1Var.a) {
                            return k2;
                        }
                        k2 = j1.k(bArr, i19, m1Var);
                        w2Var2.G0(m1Var.f17218b);
                    }
                    return k2;
                }
                return i10;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i6 == 2) {
                    return j1.j(bArr, i10, zzflVar, m1Var);
                }
                if (i6 == 0) {
                    return j1.b(i4, bArr, i2, i3, zzflVar, m1Var);
                }
                return i10;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i6 == 2) {
                    w2 w2Var3 = (w2) zzflVar;
                    int i20 = j1.i(bArr, i10, m1Var);
                    int i21 = m1Var.a + i20;
                    while (i20 < i21) {
                        w2Var3.G0(j1.l(bArr, i20));
                        i20 += 8;
                    }
                    if (i20 == i21) {
                        return i20;
                    }
                    throw zzfo.a();
                }
                if (i6 == 1) {
                    w2 w2Var4 = (w2) zzflVar;
                    w2Var4.G0(j1.l(bArr, i2));
                    while (true) {
                        int i22 = i10 + 8;
                        if (i22 >= i3) {
                            return i22;
                        }
                        i10 = j1.i(bArr, i22, m1Var);
                        if (i4 != m1Var.a) {
                            return i22;
                        }
                        w2Var4.G0(j1.l(bArr, i10));
                    }
                }
                return i10;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i6 == 2) {
                    n2 n2Var = (n2) zzflVar;
                    int i23 = j1.i(bArr, i10, m1Var);
                    int i24 = m1Var.a + i23;
                    while (i23 < i24) {
                        n2Var.h(j1.h(bArr, i23));
                        i23 += 4;
                    }
                    if (i23 == i24) {
                        return i23;
                    }
                    throw zzfo.a();
                }
                if (i6 == 5) {
                    n2 n2Var2 = (n2) zzflVar;
                    n2Var2.h(j1.h(bArr, i2));
                    while (true) {
                        int i25 = i10 + 4;
                        if (i25 >= i3) {
                            return i25;
                        }
                        i10 = j1.i(bArr, i25, m1Var);
                        if (i4 != m1Var.a) {
                            return i25;
                        }
                        n2Var2.h(j1.h(bArr, i10));
                    }
                }
                return i10;
            case 25:
            case 42:
                if (i6 == 2) {
                    l1 l1Var = (l1) zzflVar;
                    i9 = j1.i(bArr, i10, m1Var);
                    int i26 = m1Var.a + i9;
                    while (i9 < i26) {
                        i9 = j1.k(bArr, i9, m1Var);
                        l1Var.f(m1Var.f17218b != 0);
                    }
                    if (i9 != i26) {
                        throw zzfo.a();
                    }
                    return i9;
                }
                if (i6 == 0) {
                    l1 l1Var2 = (l1) zzflVar;
                    i10 = j1.k(bArr, i10, m1Var);
                    l1Var2.f(m1Var.f17218b != 0);
                    while (i10 < i3) {
                        int i27 = j1.i(bArr, i10, m1Var);
                        if (i4 == m1Var.a) {
                            i10 = j1.k(bArr, i27, m1Var);
                            l1Var2.f(m1Var.f17218b != 0);
                        }
                    }
                }
                return i10;
            case 26:
                if (i6 == 2) {
                    if ((j2 & 536870912) == 0) {
                        i10 = j1.i(bArr, i10, m1Var);
                        int i28 = m1Var.a;
                        if (i28 < 0) {
                            throw zzfo.b();
                        }
                        if (i28 == 0) {
                            zzflVar.add(HttpUrl.FRAGMENT_ENCODE_SET);
                        } else {
                            zzflVar.add(new String(bArr, i10, i28, zzff.a));
                            i10 += i28;
                        }
                        while (i10 < i3) {
                            int i29 = j1.i(bArr, i10, m1Var);
                            if (i4 == m1Var.a) {
                                i10 = j1.i(bArr, i29, m1Var);
                                int i30 = m1Var.a;
                                if (i30 < 0) {
                                    throw zzfo.b();
                                }
                                if (i30 == 0) {
                                    zzflVar.add(HttpUrl.FRAGMENT_ENCODE_SET);
                                } else {
                                    zzflVar.add(new String(bArr, i10, i30, zzff.a));
                                    i10 += i30;
                                }
                            }
                        }
                    } else {
                        i10 = j1.i(bArr, i10, m1Var);
                        int i31 = m1Var.a;
                        if (i31 < 0) {
                            throw zzfo.b();
                        }
                        if (i31 == 0) {
                            zzflVar.add(HttpUrl.FRAGMENT_ENCODE_SET);
                        } else {
                            int i32 = i10 + i31;
                            if (!n4.g(bArr, i10, i32)) {
                                throw zzfo.h();
                            }
                            zzflVar.add(new String(bArr, i10, i31, zzff.a));
                            i10 = i32;
                        }
                        while (i10 < i3) {
                            int i33 = j1.i(bArr, i10, m1Var);
                            if (i4 == m1Var.a) {
                                i10 = j1.i(bArr, i33, m1Var);
                                int i34 = m1Var.a;
                                if (i34 < 0) {
                                    throw zzfo.b();
                                }
                                if (i34 == 0) {
                                    zzflVar.add(HttpUrl.FRAGMENT_ENCODE_SET);
                                } else {
                                    int i35 = i10 + i34;
                                    if (!n4.g(bArr, i10, i35)) {
                                        throw zzfo.h();
                                    }
                                    zzflVar.add(new String(bArr, i10, i34, zzff.a));
                                    i10 = i35;
                                }
                            }
                        }
                    }
                }
                return i10;
            case 27:
                if (i6 == 2) {
                    return j1.e(r(i7), i4, bArr, i2, i3, zzflVar, m1Var);
                }
                return i10;
            case 28:
                if (i6 == 2) {
                    int i36 = j1.i(bArr, i10, m1Var);
                    int i37 = m1Var.a;
                    if (i37 < 0) {
                        throw zzfo.b();
                    }
                    if (i37 > bArr.length - i36) {
                        throw zzfo.a();
                    }
                    if (i37 == 0) {
                        zzflVar.add(zzdu.f17368f);
                    } else {
                        zzflVar.add(zzdu.q(bArr, i36, i37));
                        i36 += i37;
                    }
                    while (i36 < i3) {
                        int i38 = j1.i(bArr, i36, m1Var);
                        if (i4 != m1Var.a) {
                            return i36;
                        }
                        i36 = j1.i(bArr, i38, m1Var);
                        int i39 = m1Var.a;
                        if (i39 < 0) {
                            throw zzfo.b();
                        }
                        if (i39 > bArr.length - i36) {
                            throw zzfo.a();
                        }
                        if (i39 == 0) {
                            zzflVar.add(zzdu.f17368f);
                        } else {
                            zzflVar.add(zzdu.q(bArr, i36, i39));
                            i36 += i39;
                        }
                    }
                    return i36;
                }
                return i10;
            case 30:
            case 44:
                if (i6 != 2) {
                    if (i6 == 0) {
                        i9 = j1.b(i4, bArr, i2, i3, zzflVar, m1Var);
                    }
                    return i10;
                }
                i9 = j1.j(bArr, i10, zzflVar, m1Var);
                zzfd zzfdVar = (zzfd) t;
                zzhy zzhyVar = zzfdVar.zzb;
                if (zzhyVar == zzhy.a()) {
                    zzhyVar = null;
                }
                zzhy zzhyVar2 = (zzhy) r3.i(i5, zzflVar, N(i7), zzhyVar, this.q);
                if (zzhyVar2 != null) {
                    zzfdVar.zzb = zzhyVar2;
                }
                return i9;
            case 33:
            case 47:
                if (i6 == 2) {
                    n2 n2Var3 = (n2) zzflVar;
                    int i40 = j1.i(bArr, i10, m1Var);
                    int i41 = m1Var.a + i40;
                    while (i40 < i41) {
                        i40 = j1.i(bArr, i40, m1Var);
                        n2Var3.h(zzeg.k(m1Var.a));
                    }
                    if (i40 == i41) {
                        return i40;
                    }
                    throw zzfo.a();
                }
                if (i6 == 0) {
                    n2 n2Var4 = (n2) zzflVar;
                    int i42 = j1.i(bArr, i10, m1Var);
                    n2Var4.h(zzeg.k(m1Var.a));
                    while (i42 < i3) {
                        int i43 = j1.i(bArr, i42, m1Var);
                        if (i4 != m1Var.a) {
                            return i42;
                        }
                        i42 = j1.i(bArr, i43, m1Var);
                        n2Var4.h(zzeg.k(m1Var.a));
                    }
                    return i42;
                }
                return i10;
            case 34:
            case 48:
                if (i6 == 2) {
                    w2 w2Var5 = (w2) zzflVar;
                    int i44 = j1.i(bArr, i10, m1Var);
                    int i45 = m1Var.a + i44;
                    while (i44 < i45) {
                        i44 = j1.k(bArr, i44, m1Var);
                        w2Var5.G0(zzeg.b(m1Var.f17218b));
                    }
                    if (i44 == i45) {
                        return i44;
                    }
                    throw zzfo.a();
                }
                if (i6 == 0) {
                    w2 w2Var6 = (w2) zzflVar;
                    int k3 = j1.k(bArr, i10, m1Var);
                    w2Var6.G0(zzeg.b(m1Var.f17218b));
                    while (k3 < i3) {
                        int i46 = j1.i(bArr, k3, m1Var);
                        if (i4 != m1Var.a) {
                            return k3;
                        }
                        k3 = j1.k(bArr, i46, m1Var);
                        w2Var6.G0(zzeg.b(m1Var.f17218b));
                    }
                    return k3;
                }
                return i10;
            case 49:
                if (i6 == 3) {
                    p3 r = r(i7);
                    int i47 = (i4 & (-8)) | 4;
                    i10 = j1.f(r, bArr, i2, i3, i47, m1Var);
                    zzflVar.add(m1Var.f17219c);
                    while (i10 < i3) {
                        int i48 = j1.i(bArr, i10, m1Var);
                        if (i4 == m1Var.a) {
                            i10 = j1.f(r, bArr, i48, i3, i47, m1Var);
                            zzflVar.add(m1Var.f17219c);
                        }
                    }
                }
                return i10;
            default:
                return i10;
        }
    }

    private final <K, V> int o(T t, byte[] bArr, int i2, int i3, int i4, long j2, m1 m1Var) throws IOException {
        Unsafe unsafe = f17156b;
        Object H = H(i4);
        Object object = unsafe.getObject(t, j2);
        if (this.s.f(object)) {
            Object d2 = this.s.d(H);
            this.s.g(d2, object);
            unsafe.putObject(t, j2, d2);
            object = d2;
        }
        this.s.zzf(H);
        this.s.c(object);
        int i5 = j1.i(bArr, i2, m1Var);
        int i6 = m1Var.a;
        if (i6 < 0 || i6 > i3 - i5) {
            throw zzfo.a();
        }
        throw null;
    }

    static <T> g3<T> q(Class<T> cls, e3 e3Var, j3 j3Var, s2 s2Var, h4<?, ?> h4Var, d2<?> d2Var, a3 a3Var) {
        int i2;
        int charAt;
        int charAt2;
        int i3;
        int i4;
        int i5;
        int i6;
        int[] iArr;
        int i7;
        int i8;
        char charAt3;
        int i9;
        char charAt4;
        int i10;
        char charAt5;
        int i11;
        char charAt6;
        int i12;
        char charAt7;
        int i13;
        char charAt8;
        int i14;
        char charAt9;
        int i15;
        char charAt10;
        int i16;
        int i17;
        boolean z;
        int i18;
        n3 n3Var;
        int i19;
        int objectFieldOffset;
        int i20;
        int i21;
        Class<?> cls2;
        String str;
        int i22;
        int i23;
        Field u;
        int i24;
        char charAt11;
        int i25;
        Field u2;
        Field u3;
        int i26;
        char charAt12;
        int i27;
        char charAt13;
        int i28;
        char charAt14;
        int i29;
        char charAt15;
        char charAt16;
        if (!(e3Var instanceof n3)) {
            ((e4) e3Var).a();
            int i30 = zzfd.zze.f17405j;
            throw new NoSuchMethodError();
        }
        n3 n3Var2 = (n3) e3Var;
        int i31 = 0;
        boolean z2 = n3Var2.a() == zzfd.zze.f17405j;
        String d2 = n3Var2.d();
        int length = d2.length();
        int charAt17 = d2.charAt(0);
        if (charAt17 >= 55296) {
            int i32 = charAt17 & 8191;
            int i33 = 1;
            int i34 = 13;
            while (true) {
                i2 = i33 + 1;
                charAt16 = d2.charAt(i33);
                if (charAt16 < 55296) {
                    break;
                }
                i32 |= (charAt16 & 8191) << i34;
                i34 += 13;
                i33 = i2;
            }
            charAt17 = i32 | (charAt16 << i34);
        } else {
            i2 = 1;
        }
        int i35 = i2 + 1;
        int charAt18 = d2.charAt(i2);
        if (charAt18 >= 55296) {
            int i36 = charAt18 & 8191;
            int i37 = 13;
            while (true) {
                i29 = i35 + 1;
                charAt15 = d2.charAt(i35);
                if (charAt15 < 55296) {
                    break;
                }
                i36 |= (charAt15 & 8191) << i37;
                i37 += 13;
                i35 = i29;
            }
            charAt18 = i36 | (charAt15 << i37);
            i35 = i29;
        }
        if (charAt18 == 0) {
            iArr = a;
            i7 = 0;
            i4 = 0;
            charAt = 0;
            i5 = 0;
            charAt2 = 0;
            i6 = 0;
        } else {
            int i38 = i35 + 1;
            int charAt19 = d2.charAt(i35);
            if (charAt19 >= 55296) {
                int i39 = charAt19 & 8191;
                int i40 = 13;
                while (true) {
                    i15 = i38 + 1;
                    charAt10 = d2.charAt(i38);
                    if (charAt10 < 55296) {
                        break;
                    }
                    i39 |= (charAt10 & 8191) << i40;
                    i40 += 13;
                    i38 = i15;
                }
                charAt19 = i39 | (charAt10 << i40);
                i38 = i15;
            }
            int i41 = i38 + 1;
            int charAt20 = d2.charAt(i38);
            if (charAt20 >= 55296) {
                int i42 = charAt20 & 8191;
                int i43 = 13;
                while (true) {
                    i14 = i41 + 1;
                    charAt9 = d2.charAt(i41);
                    if (charAt9 < 55296) {
                        break;
                    }
                    i42 |= (charAt9 & 8191) << i43;
                    i43 += 13;
                    i41 = i14;
                }
                charAt20 = i42 | (charAt9 << i43);
                i41 = i14;
            }
            int i44 = i41 + 1;
            charAt = d2.charAt(i41);
            if (charAt >= 55296) {
                int i45 = charAt & 8191;
                int i46 = 13;
                while (true) {
                    i13 = i44 + 1;
                    charAt8 = d2.charAt(i44);
                    if (charAt8 < 55296) {
                        break;
                    }
                    i45 |= (charAt8 & 8191) << i46;
                    i46 += 13;
                    i44 = i13;
                }
                charAt = i45 | (charAt8 << i46);
                i44 = i13;
            }
            int i47 = i44 + 1;
            int charAt21 = d2.charAt(i44);
            if (charAt21 >= 55296) {
                int i48 = charAt21 & 8191;
                int i49 = 13;
                while (true) {
                    i12 = i47 + 1;
                    charAt7 = d2.charAt(i47);
                    if (charAt7 < 55296) {
                        break;
                    }
                    i48 |= (charAt7 & 8191) << i49;
                    i49 += 13;
                    i47 = i12;
                }
                charAt21 = i48 | (charAt7 << i49);
                i47 = i12;
            }
            int i50 = i47 + 1;
            charAt2 = d2.charAt(i47);
            if (charAt2 >= 55296) {
                int i51 = charAt2 & 8191;
                int i52 = 13;
                while (true) {
                    i11 = i50 + 1;
                    charAt6 = d2.charAt(i50);
                    if (charAt6 < 55296) {
                        break;
                    }
                    i51 |= (charAt6 & 8191) << i52;
                    i52 += 13;
                    i50 = i11;
                }
                charAt2 = i51 | (charAt6 << i52);
                i50 = i11;
            }
            int i53 = i50 + 1;
            int charAt22 = d2.charAt(i50);
            if (charAt22 >= 55296) {
                int i54 = charAt22 & 8191;
                int i55 = 13;
                while (true) {
                    i10 = i53 + 1;
                    charAt5 = d2.charAt(i53);
                    if (charAt5 < 55296) {
                        break;
                    }
                    i54 |= (charAt5 & 8191) << i55;
                    i55 += 13;
                    i53 = i10;
                }
                charAt22 = i54 | (charAt5 << i55);
                i53 = i10;
            }
            int i56 = i53 + 1;
            int charAt23 = d2.charAt(i53);
            if (charAt23 >= 55296) {
                int i57 = charAt23 & 8191;
                int i58 = i56;
                int i59 = 13;
                while (true) {
                    i9 = i58 + 1;
                    charAt4 = d2.charAt(i58);
                    if (charAt4 < 55296) {
                        break;
                    }
                    i57 |= (charAt4 & 8191) << i59;
                    i59 += 13;
                    i58 = i9;
                }
                charAt23 = i57 | (charAt4 << i59);
                i3 = i9;
            } else {
                i3 = i56;
            }
            int i60 = i3 + 1;
            int charAt24 = d2.charAt(i3);
            if (charAt24 >= 55296) {
                int i61 = charAt24 & 8191;
                int i62 = i60;
                int i63 = 13;
                while (true) {
                    i8 = i62 + 1;
                    charAt3 = d2.charAt(i62);
                    if (charAt3 < 55296) {
                        break;
                    }
                    i61 |= (charAt3 & 8191) << i63;
                    i63 += 13;
                    i62 = i8;
                }
                charAt24 = i61 | (charAt3 << i63);
                i60 = i8;
            }
            int[] iArr2 = new int[charAt24 + charAt22 + charAt23];
            int i64 = (charAt19 << 1) + charAt20;
            i4 = charAt21;
            i5 = i64;
            i6 = charAt24;
            i31 = charAt19;
            i35 = i60;
            int i65 = charAt22;
            iArr = iArr2;
            i7 = i65;
        }
        Unsafe unsafe = f17156b;
        Object[] e2 = n3Var2.e();
        Class<?> cls3 = n3Var2.c().getClass();
        int i66 = i35;
        int[] iArr3 = new int[charAt2 * 3];
        Object[] objArr = new Object[charAt2 << 1];
        int i67 = i6 + i7;
        int i68 = i6;
        int i69 = i66;
        int i70 = i67;
        int i71 = 0;
        int i72 = 0;
        while (i69 < length) {
            int i73 = i69 + 1;
            int charAt25 = d2.charAt(i69);
            int i74 = length;
            if (charAt25 >= 55296) {
                int i75 = charAt25 & 8191;
                int i76 = i73;
                int i77 = 13;
                while (true) {
                    i28 = i76 + 1;
                    charAt14 = d2.charAt(i76);
                    i16 = i6;
                    if (charAt14 < 55296) {
                        break;
                    }
                    i75 |= (charAt14 & 8191) << i77;
                    i77 += 13;
                    i76 = i28;
                    i6 = i16;
                }
                charAt25 = i75 | (charAt14 << i77);
                i17 = i28;
            } else {
                i16 = i6;
                i17 = i73;
            }
            int i78 = i17 + 1;
            int charAt26 = d2.charAt(i17);
            if (charAt26 >= 55296) {
                int i79 = charAt26 & 8191;
                int i80 = i78;
                int i81 = 13;
                while (true) {
                    i27 = i80 + 1;
                    charAt13 = d2.charAt(i80);
                    z = z2;
                    if (charAt13 < 55296) {
                        break;
                    }
                    i79 |= (charAt13 & 8191) << i81;
                    i81 += 13;
                    i80 = i27;
                    z2 = z;
                }
                charAt26 = i79 | (charAt13 << i81);
                i18 = i27;
            } else {
                z = z2;
                i18 = i78;
            }
            int i82 = charAt26 & 255;
            int i83 = i4;
            if ((charAt26 & 1024) != 0) {
                iArr[i71] = i72;
                i71++;
            }
            int i84 = charAt;
            if (i82 >= 51) {
                int i85 = i18 + 1;
                int charAt27 = d2.charAt(i18);
                char c2 = 55296;
                if (charAt27 >= 55296) {
                    int i86 = charAt27 & 8191;
                    int i87 = 13;
                    while (true) {
                        i26 = i85 + 1;
                        charAt12 = d2.charAt(i85);
                        if (charAt12 < c2) {
                            break;
                        }
                        i86 |= (charAt12 & 8191) << i87;
                        i87 += 13;
                        i85 = i26;
                        c2 = 55296;
                    }
                    charAt27 = i86 | (charAt12 << i87);
                    i85 = i26;
                }
                int i88 = i82 - 51;
                int i89 = i85;
                if (i88 == 9 || i88 == 17) {
                    objArr[((i72 / 3) << 1) + 1] = e2[i5];
                    i5++;
                } else if (i88 == 12 && (charAt17 & 1) == 1) {
                    objArr[((i72 / 3) << 1) + 1] = e2[i5];
                    i5++;
                }
                int i90 = charAt27 << 1;
                Object obj = e2[i90];
                if (obj instanceof Field) {
                    u2 = (Field) obj;
                } else {
                    u2 = u(cls3, (String) obj);
                    e2[i90] = u2;
                }
                n3Var = n3Var2;
                String str2 = d2;
                objectFieldOffset = (int) unsafe.objectFieldOffset(u2);
                int i91 = i90 + 1;
                Object obj2 = e2[i91];
                if (obj2 instanceof Field) {
                    u3 = (Field) obj2;
                } else {
                    u3 = u(cls3, (String) obj2);
                    e2[i91] = u3;
                }
                cls2 = cls3;
                i20 = i5;
                i18 = i89;
                str = str2;
                i23 = 0;
                i22 = (int) unsafe.objectFieldOffset(u3);
                i21 = i31;
            } else {
                n3Var = n3Var2;
                String str3 = d2;
                int i92 = i5 + 1;
                Field u4 = u(cls3, (String) e2[i5]);
                if (i82 == 9 || i82 == 17) {
                    i19 = 1;
                    objArr[((i72 / 3) << 1) + 1] = u4.getType();
                } else {
                    if (i82 == 27 || i82 == 49) {
                        i19 = 1;
                        i25 = i92 + 1;
                        objArr[((i72 / 3) << 1) + 1] = e2[i92];
                    } else if (i82 == 12 || i82 == 30 || i82 == 44) {
                        i19 = 1;
                        if ((charAt17 & 1) == 1) {
                            i25 = i92 + 1;
                            objArr[((i72 / 3) << 1) + 1] = e2[i92];
                        }
                    } else {
                        if (i82 == 50) {
                            int i93 = i68 + 1;
                            iArr[i68] = i72;
                            int i94 = (i72 / 3) << 1;
                            int i95 = i92 + 1;
                            objArr[i94] = e2[i92];
                            if ((charAt26 & RecyclerView.l.FLAG_MOVED) != 0) {
                                i92 = i95 + 1;
                                objArr[i94 + 1] = e2[i95];
                                i68 = i93;
                            } else {
                                i92 = i95;
                                i19 = 1;
                                i68 = i93;
                            }
                        }
                        i19 = 1;
                    }
                    i92 = i25;
                }
                objectFieldOffset = (int) unsafe.objectFieldOffset(u4);
                if ((charAt17 & 1) != i19 || i82 > 17) {
                    i20 = i92;
                    i21 = i31;
                    cls2 = cls3;
                    str = str3;
                    i22 = 0;
                    i23 = 0;
                } else {
                    int i96 = i18 + 1;
                    str = str3;
                    int charAt28 = str.charAt(i18);
                    if (charAt28 >= 55296) {
                        int i97 = charAt28 & 8191;
                        int i98 = 13;
                        while (true) {
                            i24 = i96 + 1;
                            charAt11 = str.charAt(i96);
                            if (charAt11 < 55296) {
                                break;
                            }
                            i97 |= (charAt11 & 8191) << i98;
                            i98 += 13;
                            i96 = i24;
                        }
                        charAt28 = i97 | (charAt11 << i98);
                        i96 = i24;
                    }
                    int i99 = (i31 << 1) + (charAt28 / 32);
                    Object obj3 = e2[i99];
                    i20 = i92;
                    if (obj3 instanceof Field) {
                        u = (Field) obj3;
                    } else {
                        u = u(cls3, (String) obj3);
                        e2[i99] = u;
                    }
                    i21 = i31;
                    cls2 = cls3;
                    i22 = (int) unsafe.objectFieldOffset(u);
                    i23 = charAt28 % 32;
                    i18 = i96;
                }
                if (i82 >= 18 && i82 <= 49) {
                    iArr[i70] = objectFieldOffset;
                    i70++;
                }
            }
            int i100 = i72 + 1;
            iArr3[i72] = charAt25;
            int i101 = i100 + 1;
            iArr3[i100] = objectFieldOffset | ((charAt26 & 256) != 0 ? 268435456 : 0) | ((charAt26 & AdRequest.MAX_CONTENT_URL_LENGTH) != 0 ? 536870912 : 0) | (i82 << 20);
            i72 = i101 + 1;
            iArr3[i101] = (i23 << 20) | i22;
            i31 = i21;
            d2 = str;
            i69 = i18;
            cls3 = cls2;
            i4 = i83;
            length = i74;
            i6 = i16;
            z2 = z;
            charAt = i84;
            i5 = i20;
            n3Var2 = n3Var;
        }
        return new g3<>(iArr3, objArr, charAt, i4, n3Var2.c(), z2, false, iArr, i6, i67, j3Var, s2Var, h4Var, d2Var, a3Var);
    }

    private final p3 r(int i2) {
        int i3 = (i2 / 3) << 1;
        p3 p3Var = (p3) this.f17158d[i3];
        if (p3Var != null) {
            return p3Var;
        }
        p3<T> b2 = l3.a().b((Class) this.f17158d[i3 + 1]);
        this.f17158d[i3] = b2;
        return b2;
    }

    private final <K, V, UT, UB> UB s(int i2, int i3, Map<K, V> map, zzfk zzfkVar, UB ub, h4<UT, UB> h4Var) {
        z2<?, ?> zzf = this.s.zzf(H(i2));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!zzfkVar.d(((Integer) next.getValue()).intValue())) {
                if (ub == null) {
                    ub = h4Var.a();
                }
                t1 x = zzdu.x(zzgg.a(zzf, next.getKey(), next.getValue()));
                try {
                    zzgg.b(x.b(), zzf, next.getKey(), next.getValue());
                    h4Var.e(ub, i3, x.a());
                    it.remove();
                } catch (IOException e2) {
                    throw new RuntimeException(e2);
                }
            }
        }
        return ub;
    }

    private final <UT, UB> UB t(Object obj, int i2, UB ub, h4<UT, UB> h4Var) {
        zzfk N;
        int i3 = this.f17157c[i2];
        Object F = k4.F(obj, P(i2) & 1048575);
        return (F == null || (N = N(i2)) == null) ? ub : (UB) s(i2, i3, this.s.c(F), N, ub, h4Var);
    }

    private static Field u(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String arrays = Arrays.toString(declaredFields);
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 40 + name.length() + String.valueOf(arrays).length());
            sb.append("Field ");
            sb.append(str);
            sb.append(" for ");
            sb.append(name);
            sb.append(" not found. Known fields are ");
            sb.append(arrays);
            throw new RuntimeException(sb.toString());
        }
    }

    private static List<?> v(Object obj, long j2) {
        return (List) k4.F(obj, j2);
    }

    private static void w(int i2, Object obj, y4 y4Var) throws IOException {
        if (obj instanceof String) {
            y4Var.g(i2, (String) obj);
        } else {
            y4Var.E(i2, (zzdu) obj);
        }
    }

    private static <UT, UB> void x(h4<UT, UB> h4Var, T t, y4 y4Var) throws IOException {
        h4Var.g(h4Var.k(t), y4Var);
    }

    private final <K, V> void y(y4 y4Var, int i2, Object obj, int i3) throws IOException {
        if (obj != null) {
            y4Var.O(i2, this.s.zzf(H(i3)), this.s.b(obj));
        }
    }

    private final void z(Object obj, int i2, q3 q3Var) throws IOException {
        if (U(i2)) {
            k4.j(obj, i2 & 1048575, q3Var.j());
        } else if (this.f17163i) {
            k4.j(obj, i2 & 1048575, q3Var.w());
        } else {
            k4.j(obj, i2 & 1048575, q3Var.f());
        }
    }

    @Override // com.google.android.gms.internal.measurement.p3
    public final T a() {
        return (T) this.o.c(this.f17161g);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.android.gms.internal.measurement.p3
    public final int b(T t) {
        int i2;
        int i3;
        long j2;
        int b0;
        int T;
        int A0;
        int R;
        int V;
        int g0;
        int o0;
        int B;
        int V2;
        int g02;
        int o02;
        int i4 = 267386880;
        int i5 = 1;
        if (this.f17164j) {
            Unsafe unsafe = f17156b;
            int i6 = 0;
            int i7 = 0;
            while (i6 < this.f17157c.length) {
                int P = P(i6);
                int i8 = (P & i4) >>> 20;
                int i9 = this.f17157c[i6];
                long j3 = P & 1048575;
                int i10 = (i8 < zzex.O.a() || i8 > zzex.b0.a()) ? 0 : this.f17157c[i6 + 2] & 1048575;
                switch (i8) {
                    case 0:
                        if (B(t, i6)) {
                            B = zzen.B(i9, 0.0d);
                            i7 += B;
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (B(t, i6)) {
                            B = zzen.C(i9, 0.0f);
                            i7 += B;
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (B(t, i6)) {
                            B = zzen.b0(i9, k4.o(t, j3));
                            i7 += B;
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (B(t, i6)) {
                            B = zzen.h0(i9, k4.o(t, j3));
                            i7 += B;
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (B(t, i6)) {
                            B = zzen.l0(i9, k4.b(t, j3));
                            i7 += B;
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (B(t, i6)) {
                            B = zzen.q0(i9, 0L);
                            i7 += B;
                            break;
                        } else {
                            break;
                        }
                    case 6:
                        if (B(t, i6)) {
                            B = zzen.x0(i9, 0);
                            i7 += B;
                            break;
                        } else {
                            break;
                        }
                    case 7:
                        if (B(t, i6)) {
                            B = zzen.H(i9, true);
                            i7 += B;
                            break;
                        } else {
                            break;
                        }
                    case 8:
                        if (B(t, i6)) {
                            Object F = k4.F(t, j3);
                            B = F instanceof zzdu ? zzen.T(i9, (zzdu) F) : zzen.G(i9, (String) F);
                            i7 += B;
                            break;
                        } else {
                            break;
                        }
                    case 9:
                        if (B(t, i6)) {
                            B = r3.a(i9, k4.F(t, j3), r(i6));
                            i7 += B;
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (B(t, i6)) {
                            B = zzen.T(i9, (zzdu) k4.F(t, j3));
                            i7 += B;
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (B(t, i6)) {
                            B = zzen.p0(i9, k4.b(t, j3));
                            i7 += B;
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (B(t, i6)) {
                            B = zzen.C0(i9, k4.b(t, j3));
                            i7 += B;
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (B(t, i6)) {
                            B = zzen.A0(i9, 0);
                            i7 += B;
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if (B(t, i6)) {
                            B = zzen.u0(i9, 0L);
                            i7 += B;
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (B(t, i6)) {
                            B = zzen.t0(i9, k4.b(t, j3));
                            i7 += B;
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        if (B(t, i6)) {
                            B = zzen.m0(i9, k4.o(t, j3));
                            i7 += B;
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        if (B(t, i6)) {
                            B = zzen.U(i9, (zzgo) k4.F(t, j3), r(i6));
                            i7 += B;
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        B = r3.U(i9, v(t, j3), false);
                        i7 += B;
                        break;
                    case 19:
                        B = r3.R(i9, v(t, j3), false);
                        i7 += B;
                        break;
                    case 20:
                        B = r3.d(i9, v(t, j3), false);
                        i7 += B;
                        break;
                    case 21:
                        B = r3.t(i9, v(t, j3), false);
                        i7 += B;
                        break;
                    case 22:
                        B = r3.H(i9, v(t, j3), false);
                        i7 += B;
                        break;
                    case 23:
                        B = r3.U(i9, v(t, j3), false);
                        i7 += B;
                        break;
                    case 24:
                        B = r3.R(i9, v(t, j3), false);
                        i7 += B;
                        break;
                    case 25:
                        B = r3.X(i9, v(t, j3), false);
                        i7 += B;
                        break;
                    case 26:
                        B = r3.b(i9, v(t, j3));
                        i7 += B;
                        break;
                    case 27:
                        B = r3.c(i9, v(t, j3), r(i6));
                        i7 += B;
                        break;
                    case 28:
                        B = r3.r(i9, v(t, j3));
                        i7 += B;
                        break;
                    case 29:
                        B = r3.L(i9, v(t, j3), false);
                        i7 += B;
                        break;
                    case 30:
                        B = r3.D(i9, v(t, j3), false);
                        i7 += B;
                        break;
                    case 31:
                        B = r3.R(i9, v(t, j3), false);
                        i7 += B;
                        break;
                    case 32:
                        B = r3.U(i9, v(t, j3), false);
                        i7 += B;
                        break;
                    case 33:
                        B = r3.O(i9, v(t, j3), false);
                        i7 += B;
                        break;
                    case 34:
                        B = r3.z(i9, v(t, j3), false);
                        i7 += B;
                        break;
                    case 35:
                        V2 = r3.V((List) unsafe.getObject(t, j3));
                        if (V2 <= 0) {
                            break;
                        } else {
                            if (this.f17165k) {
                                unsafe.putInt(t, i10, V2);
                            }
                            g02 = zzen.g0(i9);
                            o02 = zzen.o0(V2);
                            B = g02 + o02 + V2;
                            i7 += B;
                            break;
                        }
                    case 36:
                        V2 = r3.S((List) unsafe.getObject(t, j3));
                        if (V2 <= 0) {
                            break;
                        } else {
                            if (this.f17165k) {
                                unsafe.putInt(t, i10, V2);
                            }
                            g02 = zzen.g0(i9);
                            o02 = zzen.o0(V2);
                            B = g02 + o02 + V2;
                            i7 += B;
                            break;
                        }
                    case 37:
                        V2 = r3.e((List) unsafe.getObject(t, j3));
                        if (V2 <= 0) {
                            break;
                        } else {
                            if (this.f17165k) {
                                unsafe.putInt(t, i10, V2);
                            }
                            g02 = zzen.g0(i9);
                            o02 = zzen.o0(V2);
                            B = g02 + o02 + V2;
                            i7 += B;
                            break;
                        }
                    case 38:
                        V2 = r3.u((List) unsafe.getObject(t, j3));
                        if (V2 <= 0) {
                            break;
                        } else {
                            if (this.f17165k) {
                                unsafe.putInt(t, i10, V2);
                            }
                            g02 = zzen.g0(i9);
                            o02 = zzen.o0(V2);
                            B = g02 + o02 + V2;
                            i7 += B;
                            break;
                        }
                    case 39:
                        V2 = r3.I((List) unsafe.getObject(t, j3));
                        if (V2 <= 0) {
                            break;
                        } else {
                            if (this.f17165k) {
                                unsafe.putInt(t, i10, V2);
                            }
                            g02 = zzen.g0(i9);
                            o02 = zzen.o0(V2);
                            B = g02 + o02 + V2;
                            i7 += B;
                            break;
                        }
                    case 40:
                        V2 = r3.V((List) unsafe.getObject(t, j3));
                        if (V2 <= 0) {
                            break;
                        } else {
                            if (this.f17165k) {
                                unsafe.putInt(t, i10, V2);
                            }
                            g02 = zzen.g0(i9);
                            o02 = zzen.o0(V2);
                            B = g02 + o02 + V2;
                            i7 += B;
                            break;
                        }
                    case 41:
                        V2 = r3.S((List) unsafe.getObject(t, j3));
                        if (V2 <= 0) {
                            break;
                        } else {
                            if (this.f17165k) {
                                unsafe.putInt(t, i10, V2);
                            }
                            g02 = zzen.g0(i9);
                            o02 = zzen.o0(V2);
                            B = g02 + o02 + V2;
                            i7 += B;
                            break;
                        }
                    case 42:
                        V2 = r3.Y((List) unsafe.getObject(t, j3));
                        if (V2 <= 0) {
                            break;
                        } else {
                            if (this.f17165k) {
                                unsafe.putInt(t, i10, V2);
                            }
                            g02 = zzen.g0(i9);
                            o02 = zzen.o0(V2);
                            B = g02 + o02 + V2;
                            i7 += B;
                            break;
                        }
                    case 43:
                        V2 = r3.M((List) unsafe.getObject(t, j3));
                        if (V2 <= 0) {
                            break;
                        } else {
                            if (this.f17165k) {
                                unsafe.putInt(t, i10, V2);
                            }
                            g02 = zzen.g0(i9);
                            o02 = zzen.o0(V2);
                            B = g02 + o02 + V2;
                            i7 += B;
                            break;
                        }
                    case 44:
                        V2 = r3.E((List) unsafe.getObject(t, j3));
                        if (V2 <= 0) {
                            break;
                        } else {
                            if (this.f17165k) {
                                unsafe.putInt(t, i10, V2);
                            }
                            g02 = zzen.g0(i9);
                            o02 = zzen.o0(V2);
                            B = g02 + o02 + V2;
                            i7 += B;
                            break;
                        }
                    case 45:
                        V2 = r3.S((List) unsafe.getObject(t, j3));
                        if (V2 <= 0) {
                            break;
                        } else {
                            if (this.f17165k) {
                                unsafe.putInt(t, i10, V2);
                            }
                            g02 = zzen.g0(i9);
                            o02 = zzen.o0(V2);
                            B = g02 + o02 + V2;
                            i7 += B;
                            break;
                        }
                    case 46:
                        V2 = r3.V((List) unsafe.getObject(t, j3));
                        if (V2 <= 0) {
                            break;
                        } else {
                            if (this.f17165k) {
                                unsafe.putInt(t, i10, V2);
                            }
                            g02 = zzen.g0(i9);
                            o02 = zzen.o0(V2);
                            B = g02 + o02 + V2;
                            i7 += B;
                            break;
                        }
                    case 47:
                        V2 = r3.P((List) unsafe.getObject(t, j3));
                        if (V2 <= 0) {
                            break;
                        } else {
                            if (this.f17165k) {
                                unsafe.putInt(t, i10, V2);
                            }
                            g02 = zzen.g0(i9);
                            o02 = zzen.o0(V2);
                            B = g02 + o02 + V2;
                            i7 += B;
                            break;
                        }
                    case 48:
                        V2 = r3.A((List) unsafe.getObject(t, j3));
                        if (V2 <= 0) {
                            break;
                        } else {
                            if (this.f17165k) {
                                unsafe.putInt(t, i10, V2);
                            }
                            g02 = zzen.g0(i9);
                            o02 = zzen.o0(V2);
                            B = g02 + o02 + V2;
                            i7 += B;
                            break;
                        }
                    case 49:
                        B = r3.s(i9, v(t, j3), r(i6));
                        i7 += B;
                        break;
                    case 50:
                        B = this.s.h(i9, k4.F(t, j3), H(i6));
                        i7 += B;
                        break;
                    case 51:
                        if (C(t, i9, i6)) {
                            B = zzen.B(i9, 0.0d);
                            i7 += B;
                            break;
                        } else {
                            break;
                        }
                    case 52:
                        if (C(t, i9, i6)) {
                            B = zzen.C(i9, 0.0f);
                            i7 += B;
                            break;
                        } else {
                            break;
                        }
                    case 53:
                        if (C(t, i9, i6)) {
                            B = zzen.b0(i9, S(t, j3));
                            i7 += B;
                            break;
                        } else {
                            break;
                        }
                    case 54:
                        if (C(t, i9, i6)) {
                            B = zzen.h0(i9, S(t, j3));
                            i7 += B;
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (C(t, i9, i6)) {
                            B = zzen.l0(i9, Q(t, j3));
                            i7 += B;
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (C(t, i9, i6)) {
                            B = zzen.q0(i9, 0L);
                            i7 += B;
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (C(t, i9, i6)) {
                            B = zzen.x0(i9, 0);
                            i7 += B;
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (C(t, i9, i6)) {
                            B = zzen.H(i9, true);
                            i7 += B;
                            break;
                        } else {
                            break;
                        }
                    case 59:
                        if (C(t, i9, i6)) {
                            Object F2 = k4.F(t, j3);
                            B = F2 instanceof zzdu ? zzen.T(i9, (zzdu) F2) : zzen.G(i9, (String) F2);
                            i7 += B;
                            break;
                        } else {
                            break;
                        }
                    case 60:
                        if (C(t, i9, i6)) {
                            B = r3.a(i9, k4.F(t, j3), r(i6));
                            i7 += B;
                            break;
                        } else {
                            break;
                        }
                    case 61:
                        if (C(t, i9, i6)) {
                            B = zzen.T(i9, (zzdu) k4.F(t, j3));
                            i7 += B;
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (C(t, i9, i6)) {
                            B = zzen.p0(i9, Q(t, j3));
                            i7 += B;
                            break;
                        } else {
                            break;
                        }
                    case 63:
                        if (C(t, i9, i6)) {
                            B = zzen.C0(i9, Q(t, j3));
                            i7 += B;
                            break;
                        } else {
                            break;
                        }
                    case 64:
                        if (C(t, i9, i6)) {
                            B = zzen.A0(i9, 0);
                            i7 += B;
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (C(t, i9, i6)) {
                            B = zzen.u0(i9, 0L);
                            i7 += B;
                            break;
                        } else {
                            break;
                        }
                    case 66:
                        if (C(t, i9, i6)) {
                            B = zzen.t0(i9, Q(t, j3));
                            i7 += B;
                            break;
                        } else {
                            break;
                        }
                    case 67:
                        if (C(t, i9, i6)) {
                            B = zzen.m0(i9, S(t, j3));
                            i7 += B;
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (C(t, i9, i6)) {
                            B = zzen.U(i9, (zzgo) k4.F(t, j3), r(i6));
                            i7 += B;
                            break;
                        } else {
                            break;
                        }
                }
                i6 += 3;
                i4 = 267386880;
            }
            return i7 + l(this.q, t);
        }
        Unsafe unsafe2 = f17156b;
        int i11 = -1;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        while (i12 < this.f17157c.length) {
            int P2 = P(i12);
            int[] iArr = this.f17157c;
            int i15 = iArr[i12];
            int i16 = (P2 & 267386880) >>> 20;
            if (i16 <= 17) {
                int i17 = iArr[i12 + 2];
                int i18 = i17 & 1048575;
                i3 = i5 << (i17 >>> 20);
                if (i18 != i11) {
                    i14 = unsafe2.getInt(t, i18);
                    i11 = i18;
                }
                i2 = i17;
            } else {
                i2 = (!this.f17165k || i16 < zzex.O.a() || i16 > zzex.b0.a()) ? 0 : this.f17157c[i12 + 2] & 1048575;
                i3 = 0;
            }
            long j4 = P2 & 1048575;
            switch (i16) {
                case 0:
                    j2 = 0;
                    if ((i14 & i3) != 0) {
                        i13 += zzen.B(i15, 0.0d);
                        break;
                    }
                    break;
                case 1:
                    j2 = 0;
                    if ((i14 & i3) != 0) {
                        i13 += zzen.C(i15, 0.0f);
                        break;
                    }
                case 2:
                    j2 = 0;
                    if ((i14 & i3) != 0) {
                        b0 = zzen.b0(i15, unsafe2.getLong(t, j4));
                        i13 += b0;
                    }
                    break;
                case 3:
                    j2 = 0;
                    if ((i14 & i3) != 0) {
                        b0 = zzen.h0(i15, unsafe2.getLong(t, j4));
                        i13 += b0;
                    }
                    break;
                case 4:
                    j2 = 0;
                    if ((i14 & i3) != 0) {
                        b0 = zzen.l0(i15, unsafe2.getInt(t, j4));
                        i13 += b0;
                    }
                    break;
                case 5:
                    j2 = 0;
                    if ((i14 & i3) != 0) {
                        b0 = zzen.q0(i15, 0L);
                        i13 += b0;
                    }
                    break;
                case 6:
                    if ((i14 & i3) != 0) {
                        i13 += zzen.x0(i15, 0);
                        j2 = 0;
                        break;
                    }
                    j2 = 0;
                case 7:
                    if ((i14 & i3) != 0) {
                        i13 += zzen.H(i15, true);
                        j2 = 0;
                        break;
                    }
                    j2 = 0;
                case 8:
                    if ((i14 & i3) != 0) {
                        Object object = unsafe2.getObject(t, j4);
                        T = object instanceof zzdu ? zzen.T(i15, (zzdu) object) : zzen.G(i15, (String) object);
                        i13 += T;
                    }
                    j2 = 0;
                    break;
                case 9:
                    if ((i14 & i3) != 0) {
                        T = r3.a(i15, unsafe2.getObject(t, j4), r(i12));
                        i13 += T;
                    }
                    j2 = 0;
                    break;
                case 10:
                    if ((i14 & i3) != 0) {
                        T = zzen.T(i15, (zzdu) unsafe2.getObject(t, j4));
                        i13 += T;
                    }
                    j2 = 0;
                    break;
                case 11:
                    if ((i14 & i3) != 0) {
                        T = zzen.p0(i15, unsafe2.getInt(t, j4));
                        i13 += T;
                    }
                    j2 = 0;
                    break;
                case 12:
                    if ((i14 & i3) != 0) {
                        T = zzen.C0(i15, unsafe2.getInt(t, j4));
                        i13 += T;
                    }
                    j2 = 0;
                    break;
                case 13:
                    if ((i14 & i3) != 0) {
                        A0 = zzen.A0(i15, 0);
                        i13 += A0;
                    }
                    j2 = 0;
                    break;
                case 14:
                    if ((i14 & i3) != 0) {
                        T = zzen.u0(i15, 0L);
                        i13 += T;
                    }
                    j2 = 0;
                    break;
                case 15:
                    if ((i14 & i3) != 0) {
                        T = zzen.t0(i15, unsafe2.getInt(t, j4));
                        i13 += T;
                    }
                    j2 = 0;
                    break;
                case 16:
                    if ((i14 & i3) != 0) {
                        T = zzen.m0(i15, unsafe2.getLong(t, j4));
                        i13 += T;
                    }
                    j2 = 0;
                    break;
                case 17:
                    if ((i14 & i3) != 0) {
                        T = zzen.U(i15, (zzgo) unsafe2.getObject(t, j4), r(i12));
                        i13 += T;
                    }
                    j2 = 0;
                    break;
                case 18:
                    T = r3.U(i15, (List) unsafe2.getObject(t, j4), false);
                    i13 += T;
                    j2 = 0;
                    break;
                case 19:
                    R = r3.R(i15, (List) unsafe2.getObject(t, j4), false);
                    i13 += R;
                    j2 = 0;
                    break;
                case 20:
                    R = r3.d(i15, (List) unsafe2.getObject(t, j4), false);
                    i13 += R;
                    j2 = 0;
                    break;
                case 21:
                    R = r3.t(i15, (List) unsafe2.getObject(t, j4), false);
                    i13 += R;
                    j2 = 0;
                    break;
                case 22:
                    R = r3.H(i15, (List) unsafe2.getObject(t, j4), false);
                    i13 += R;
                    j2 = 0;
                    break;
                case 23:
                    R = r3.U(i15, (List) unsafe2.getObject(t, j4), false);
                    i13 += R;
                    j2 = 0;
                    break;
                case 24:
                    R = r3.R(i15, (List) unsafe2.getObject(t, j4), false);
                    i13 += R;
                    j2 = 0;
                    break;
                case 25:
                    R = r3.X(i15, (List) unsafe2.getObject(t, j4), false);
                    i13 += R;
                    j2 = 0;
                    break;
                case 26:
                    T = r3.b(i15, (List) unsafe2.getObject(t, j4));
                    i13 += T;
                    j2 = 0;
                    break;
                case 27:
                    T = r3.c(i15, (List) unsafe2.getObject(t, j4), r(i12));
                    i13 += T;
                    j2 = 0;
                    break;
                case 28:
                    T = r3.r(i15, (List) unsafe2.getObject(t, j4));
                    i13 += T;
                    j2 = 0;
                    break;
                case 29:
                    T = r3.L(i15, (List) unsafe2.getObject(t, j4), false);
                    i13 += T;
                    j2 = 0;
                    break;
                case 30:
                    R = r3.D(i15, (List) unsafe2.getObject(t, j4), false);
                    i13 += R;
                    j2 = 0;
                    break;
                case 31:
                    R = r3.R(i15, (List) unsafe2.getObject(t, j4), false);
                    i13 += R;
                    j2 = 0;
                    break;
                case 32:
                    R = r3.U(i15, (List) unsafe2.getObject(t, j4), false);
                    i13 += R;
                    j2 = 0;
                    break;
                case 33:
                    R = r3.O(i15, (List) unsafe2.getObject(t, j4), false);
                    i13 += R;
                    j2 = 0;
                    break;
                case 34:
                    R = r3.z(i15, (List) unsafe2.getObject(t, j4), false);
                    i13 += R;
                    j2 = 0;
                    break;
                case 35:
                    V = r3.V((List) unsafe2.getObject(t, j4));
                    if (V > 0) {
                        if (this.f17165k) {
                            unsafe2.putInt(t, i2, V);
                        }
                        g0 = zzen.g0(i15);
                        o0 = zzen.o0(V);
                        A0 = g0 + o0 + V;
                        i13 += A0;
                    }
                    j2 = 0;
                    break;
                case 36:
                    V = r3.S((List) unsafe2.getObject(t, j4));
                    if (V > 0) {
                        if (this.f17165k) {
                            unsafe2.putInt(t, i2, V);
                        }
                        g0 = zzen.g0(i15);
                        o0 = zzen.o0(V);
                        A0 = g0 + o0 + V;
                        i13 += A0;
                    }
                    j2 = 0;
                    break;
                case 37:
                    V = r3.e((List) unsafe2.getObject(t, j4));
                    if (V > 0) {
                        if (this.f17165k) {
                            unsafe2.putInt(t, i2, V);
                        }
                        g0 = zzen.g0(i15);
                        o0 = zzen.o0(V);
                        A0 = g0 + o0 + V;
                        i13 += A0;
                    }
                    j2 = 0;
                    break;
                case 38:
                    V = r3.u((List) unsafe2.getObject(t, j4));
                    if (V > 0) {
                        if (this.f17165k) {
                            unsafe2.putInt(t, i2, V);
                        }
                        g0 = zzen.g0(i15);
                        o0 = zzen.o0(V);
                        A0 = g0 + o0 + V;
                        i13 += A0;
                    }
                    j2 = 0;
                    break;
                case 39:
                    V = r3.I((List) unsafe2.getObject(t, j4));
                    if (V > 0) {
                        if (this.f17165k) {
                            unsafe2.putInt(t, i2, V);
                        }
                        g0 = zzen.g0(i15);
                        o0 = zzen.o0(V);
                        A0 = g0 + o0 + V;
                        i13 += A0;
                    }
                    j2 = 0;
                    break;
                case 40:
                    V = r3.V((List) unsafe2.getObject(t, j4));
                    if (V > 0) {
                        if (this.f17165k) {
                            unsafe2.putInt(t, i2, V);
                        }
                        g0 = zzen.g0(i15);
                        o0 = zzen.o0(V);
                        A0 = g0 + o0 + V;
                        i13 += A0;
                    }
                    j2 = 0;
                    break;
                case 41:
                    V = r3.S((List) unsafe2.getObject(t, j4));
                    if (V > 0) {
                        if (this.f17165k) {
                            unsafe2.putInt(t, i2, V);
                        }
                        g0 = zzen.g0(i15);
                        o0 = zzen.o0(V);
                        A0 = g0 + o0 + V;
                        i13 += A0;
                    }
                    j2 = 0;
                    break;
                case 42:
                    V = r3.Y((List) unsafe2.getObject(t, j4));
                    if (V > 0) {
                        if (this.f17165k) {
                            unsafe2.putInt(t, i2, V);
                        }
                        g0 = zzen.g0(i15);
                        o0 = zzen.o0(V);
                        A0 = g0 + o0 + V;
                        i13 += A0;
                    }
                    j2 = 0;
                    break;
                case 43:
                    V = r3.M((List) unsafe2.getObject(t, j4));
                    if (V > 0) {
                        if (this.f17165k) {
                            unsafe2.putInt(t, i2, V);
                        }
                        g0 = zzen.g0(i15);
                        o0 = zzen.o0(V);
                        A0 = g0 + o0 + V;
                        i13 += A0;
                    }
                    j2 = 0;
                    break;
                case 44:
                    V = r3.E((List) unsafe2.getObject(t, j4));
                    if (V > 0) {
                        if (this.f17165k) {
                            unsafe2.putInt(t, i2, V);
                        }
                        g0 = zzen.g0(i15);
                        o0 = zzen.o0(V);
                        A0 = g0 + o0 + V;
                        i13 += A0;
                    }
                    j2 = 0;
                    break;
                case 45:
                    V = r3.S((List) unsafe2.getObject(t, j4));
                    if (V > 0) {
                        if (this.f17165k) {
                            unsafe2.putInt(t, i2, V);
                        }
                        g0 = zzen.g0(i15);
                        o0 = zzen.o0(V);
                        A0 = g0 + o0 + V;
                        i13 += A0;
                    }
                    j2 = 0;
                    break;
                case 46:
                    V = r3.V((List) unsafe2.getObject(t, j4));
                    if (V > 0) {
                        if (this.f17165k) {
                            unsafe2.putInt(t, i2, V);
                        }
                        g0 = zzen.g0(i15);
                        o0 = zzen.o0(V);
                        A0 = g0 + o0 + V;
                        i13 += A0;
                    }
                    j2 = 0;
                    break;
                case 47:
                    V = r3.P((List) unsafe2.getObject(t, j4));
                    if (V > 0) {
                        if (this.f17165k) {
                            unsafe2.putInt(t, i2, V);
                        }
                        g0 = zzen.g0(i15);
                        o0 = zzen.o0(V);
                        A0 = g0 + o0 + V;
                        i13 += A0;
                    }
                    j2 = 0;
                    break;
                case 48:
                    V = r3.A((List) unsafe2.getObject(t, j4));
                    if (V > 0) {
                        if (this.f17165k) {
                            unsafe2.putInt(t, i2, V);
                        }
                        g0 = zzen.g0(i15);
                        o0 = zzen.o0(V);
                        A0 = g0 + o0 + V;
                        i13 += A0;
                    }
                    j2 = 0;
                    break;
                case 49:
                    T = r3.s(i15, (List) unsafe2.getObject(t, j4), r(i12));
                    i13 += T;
                    j2 = 0;
                    break;
                case 50:
                    T = this.s.h(i15, unsafe2.getObject(t, j4), H(i12));
                    i13 += T;
                    j2 = 0;
                    break;
                case 51:
                    if (C(t, i15, i12)) {
                        T = zzen.B(i15, 0.0d);
                        i13 += T;
                    }
                    j2 = 0;
                    break;
                case 52:
                    if (C(t, i15, i12)) {
                        A0 = zzen.C(i15, 0.0f);
                        i13 += A0;
                    }
                    j2 = 0;
                    break;
                case 53:
                    if (C(t, i15, i12)) {
                        T = zzen.b0(i15, S(t, j4));
                        i13 += T;
                    }
                    j2 = 0;
                    break;
                case 54:
                    if (C(t, i15, i12)) {
                        T = zzen.h0(i15, S(t, j4));
                        i13 += T;
                    }
                    j2 = 0;
                    break;
                case 55:
                    if (C(t, i15, i12)) {
                        T = zzen.l0(i15, Q(t, j4));
                        i13 += T;
                    }
                    j2 = 0;
                    break;
                case 56:
                    if (C(t, i15, i12)) {
                        T = zzen.q0(i15, 0L);
                        i13 += T;
                    }
                    j2 = 0;
                    break;
                case 57:
                    if (C(t, i15, i12)) {
                        A0 = zzen.x0(i15, 0);
                        i13 += A0;
                    }
                    j2 = 0;
                    break;
                case 58:
                    if (C(t, i15, i12)) {
                        A0 = zzen.H(i15, true);
                        i13 += A0;
                    }
                    j2 = 0;
                    break;
                case 59:
                    if (C(t, i15, i12)) {
                        Object object2 = unsafe2.getObject(t, j4);
                        T = object2 instanceof zzdu ? zzen.T(i15, (zzdu) object2) : zzen.G(i15, (String) object2);
                        i13 += T;
                    }
                    j2 = 0;
                    break;
                case 60:
                    if (C(t, i15, i12)) {
                        T = r3.a(i15, unsafe2.getObject(t, j4), r(i12));
                        i13 += T;
                    }
                    j2 = 0;
                    break;
                case 61:
                    if (C(t, i15, i12)) {
                        T = zzen.T(i15, (zzdu) unsafe2.getObject(t, j4));
                        i13 += T;
                    }
                    j2 = 0;
                    break;
                case 62:
                    if (C(t, i15, i12)) {
                        T = zzen.p0(i15, Q(t, j4));
                        i13 += T;
                    }
                    j2 = 0;
                    break;
                case 63:
                    if (C(t, i15, i12)) {
                        T = zzen.C0(i15, Q(t, j4));
                        i13 += T;
                    }
                    j2 = 0;
                    break;
                case 64:
                    if (C(t, i15, i12)) {
                        A0 = zzen.A0(i15, 0);
                        i13 += A0;
                    }
                    j2 = 0;
                    break;
                case 65:
                    if (C(t, i15, i12)) {
                        T = zzen.u0(i15, 0L);
                        i13 += T;
                    }
                    j2 = 0;
                    break;
                case 66:
                    if (C(t, i15, i12)) {
                        T = zzen.t0(i15, Q(t, j4));
                        i13 += T;
                    }
                    j2 = 0;
                    break;
                case 67:
                    if (C(t, i15, i12)) {
                        T = zzen.m0(i15, S(t, j4));
                        i13 += T;
                    }
                    j2 = 0;
                    break;
                case 68:
                    if (C(t, i15, i12)) {
                        T = zzen.U(i15, (zzgo) unsafe2.getObject(t, j4), r(i12));
                        i13 += T;
                    }
                    j2 = 0;
                    break;
                default:
                    j2 = 0;
                    break;
            }
            i12 += 3;
            i5 = 1;
        }
        int i19 = 0;
        int l = i13 + l(this.q, t);
        if (!this.f17162h) {
            return l;
        }
        h2<?> b2 = this.r.b(t);
        for (int i20 = 0; i20 < b2.f17168b.k(); i20++) {
            Map.Entry<?, Object> i21 = b2.f17168b.i(i20);
            i19 += h2.a((zzey) i21.getKey(), i21.getValue());
        }
        for (Map.Entry<?, Object> entry : b2.f17168b.n()) {
            i19 += h2.a((zzey) entry.getKey(), entry.getValue());
        }
        return l + i19;
    }

    @Override // com.google.android.gms.internal.measurement.p3
    public final int c(T t) {
        int i2;
        int b2;
        int length = this.f17157c.length;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4 += 3) {
            int P = P(i4);
            int i5 = this.f17157c[i4];
            long j2 = 1048575 & P;
            int i6 = 37;
            switch ((P & 267386880) >>> 20) {
                case 0:
                    i2 = i3 * 53;
                    b2 = zzff.b(Double.doubleToLongBits(k4.C(t, j2)));
                    i3 = i2 + b2;
                    break;
                case 1:
                    i2 = i3 * 53;
                    b2 = Float.floatToIntBits(k4.x(t, j2));
                    i3 = i2 + b2;
                    break;
                case 2:
                    i2 = i3 * 53;
                    b2 = zzff.b(k4.o(t, j2));
                    i3 = i2 + b2;
                    break;
                case 3:
                    i2 = i3 * 53;
                    b2 = zzff.b(k4.o(t, j2));
                    i3 = i2 + b2;
                    break;
                case 4:
                    i2 = i3 * 53;
                    b2 = k4.b(t, j2);
                    i3 = i2 + b2;
                    break;
                case 5:
                    i2 = i3 * 53;
                    b2 = zzff.b(k4.o(t, j2));
                    i3 = i2 + b2;
                    break;
                case 6:
                    i2 = i3 * 53;
                    b2 = k4.b(t, j2);
                    i3 = i2 + b2;
                    break;
                case 7:
                    i2 = i3 * 53;
                    b2 = zzff.c(k4.w(t, j2));
                    i3 = i2 + b2;
                    break;
                case 8:
                    i2 = i3 * 53;
                    b2 = ((String) k4.F(t, j2)).hashCode();
                    i3 = i2 + b2;
                    break;
                case 9:
                    Object F = k4.F(t, j2);
                    if (F != null) {
                        i6 = F.hashCode();
                    }
                    i3 = (i3 * 53) + i6;
                    break;
                case 10:
                    i2 = i3 * 53;
                    b2 = k4.F(t, j2).hashCode();
                    i3 = i2 + b2;
                    break;
                case 11:
                    i2 = i3 * 53;
                    b2 = k4.b(t, j2);
                    i3 = i2 + b2;
                    break;
                case 12:
                    i2 = i3 * 53;
                    b2 = k4.b(t, j2);
                    i3 = i2 + b2;
                    break;
                case 13:
                    i2 = i3 * 53;
                    b2 = k4.b(t, j2);
                    i3 = i2 + b2;
                    break;
                case 14:
                    i2 = i3 * 53;
                    b2 = zzff.b(k4.o(t, j2));
                    i3 = i2 + b2;
                    break;
                case 15:
                    i2 = i3 * 53;
                    b2 = k4.b(t, j2);
                    i3 = i2 + b2;
                    break;
                case 16:
                    i2 = i3 * 53;
                    b2 = zzff.b(k4.o(t, j2));
                    i3 = i2 + b2;
                    break;
                case 17:
                    Object F2 = k4.F(t, j2);
                    if (F2 != null) {
                        i6 = F2.hashCode();
                    }
                    i3 = (i3 * 53) + i6;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i2 = i3 * 53;
                    b2 = k4.F(t, j2).hashCode();
                    i3 = i2 + b2;
                    break;
                case 50:
                    i2 = i3 * 53;
                    b2 = k4.F(t, j2).hashCode();
                    i3 = i2 + b2;
                    break;
                case 51:
                    if (C(t, i5, i4)) {
                        i2 = i3 * 53;
                        b2 = zzff.b(Double.doubleToLongBits(F(t, j2)));
                        i3 = i2 + b2;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (C(t, i5, i4)) {
                        i2 = i3 * 53;
                        b2 = Float.floatToIntBits(M(t, j2));
                        i3 = i2 + b2;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (C(t, i5, i4)) {
                        i2 = i3 * 53;
                        b2 = zzff.b(S(t, j2));
                        i3 = i2 + b2;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (C(t, i5, i4)) {
                        i2 = i3 * 53;
                        b2 = zzff.b(S(t, j2));
                        i3 = i2 + b2;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (C(t, i5, i4)) {
                        i2 = i3 * 53;
                        b2 = Q(t, j2);
                        i3 = i2 + b2;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (C(t, i5, i4)) {
                        i2 = i3 * 53;
                        b2 = zzff.b(S(t, j2));
                        i3 = i2 + b2;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (C(t, i5, i4)) {
                        i2 = i3 * 53;
                        b2 = Q(t, j2);
                        i3 = i2 + b2;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (C(t, i5, i4)) {
                        i2 = i3 * 53;
                        b2 = zzff.c(V(t, j2));
                        i3 = i2 + b2;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (C(t, i5, i4)) {
                        i2 = i3 * 53;
                        b2 = ((String) k4.F(t, j2)).hashCode();
                        i3 = i2 + b2;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (C(t, i5, i4)) {
                        i2 = i3 * 53;
                        b2 = k4.F(t, j2).hashCode();
                        i3 = i2 + b2;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (C(t, i5, i4)) {
                        i2 = i3 * 53;
                        b2 = k4.F(t, j2).hashCode();
                        i3 = i2 + b2;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (C(t, i5, i4)) {
                        i2 = i3 * 53;
                        b2 = Q(t, j2);
                        i3 = i2 + b2;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (C(t, i5, i4)) {
                        i2 = i3 * 53;
                        b2 = Q(t, j2);
                        i3 = i2 + b2;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (C(t, i5, i4)) {
                        i2 = i3 * 53;
                        b2 = Q(t, j2);
                        i3 = i2 + b2;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (C(t, i5, i4)) {
                        i2 = i3 * 53;
                        b2 = zzff.b(S(t, j2));
                        i3 = i2 + b2;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (C(t, i5, i4)) {
                        i2 = i3 * 53;
                        b2 = Q(t, j2);
                        i3 = i2 + b2;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (C(t, i5, i4)) {
                        i2 = i3 * 53;
                        b2 = zzff.b(S(t, j2));
                        i3 = i2 + b2;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (C(t, i5, i4)) {
                        i2 = i3 * 53;
                        b2 = k4.F(t, j2).hashCode();
                        i3 = i2 + b2;
                        break;
                    } else {
                        break;
                    }
            }
        }
        int hashCode = (i3 * 53) + this.q.k(t).hashCode();
        return this.f17162h ? (hashCode * 53) + this.r.b(t).hashCode() : hashCode;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x020f, code lost:
    
        if (r0 == r15) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x022e, code lost:
    
        if (r0 == r15) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01e2, code lost:
    
        if (r0 == r15) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0230, code lost:
    
        r2 = r0;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:21:0x0061. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v13, types: [int] */
    @Override // com.google.android.gms.internal.measurement.p3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d(T r28, byte[] r29, int r30, int r31, com.google.android.gms.internal.measurement.m1 r32) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 662
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.g3.d(java.lang.Object, byte[], int, int, com.google.android.gms.internal.measurement.m1):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.p3
    public final boolean e(T t) {
        int i2;
        int i3 = -1;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            boolean z = true;
            if (i4 >= this.m) {
                return !this.f17162h || this.r.b(t).q();
            }
            int i6 = this.l[i4];
            int i7 = this.f17157c[i6];
            int P = P(i6);
            if (this.f17164j) {
                i2 = 0;
            } else {
                int i8 = this.f17157c[i6 + 2];
                int i9 = i8 & 1048575;
                i2 = 1 << (i8 >>> 20);
                if (i9 != i3) {
                    i5 = f17156b.getInt(t, i9);
                    i3 = i9;
                }
            }
            if (((268435456 & P) != 0) && !D(t, i6, i5, i2)) {
                return false;
            }
            int i10 = (267386880 & P) >>> 20;
            if (i10 != 9 && i10 != 17) {
                if (i10 != 27) {
                    if (i10 == 60 || i10 == 68) {
                        if (C(t, i7, i6) && !E(t, P, r(i6))) {
                            return false;
                        }
                    } else if (i10 != 49) {
                        if (i10 == 50 && !this.s.b(k4.F(t, P & 1048575)).isEmpty()) {
                            this.s.zzf(H(i6));
                            throw null;
                        }
                    }
                }
                List list = (List) k4.F(t, P & 1048575);
                if (!list.isEmpty()) {
                    p3 r = r(i6);
                    int i11 = 0;
                    while (true) {
                        if (i11 >= list.size()) {
                            break;
                        }
                        if (!r.e(list.get(i11))) {
                            z = false;
                            break;
                        }
                        i11++;
                    }
                }
                if (!z) {
                    return false;
                }
            } else if (D(t, i6, i5, i2) && !E(t, P, r(i6))) {
                return false;
            }
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.p3
    public final void f(T t) {
        int i2;
        int i3 = this.m;
        while (true) {
            i2 = this.n;
            if (i3 >= i2) {
                break;
            }
            long P = P(this.l[i3]) & 1048575;
            Object F = k4.F(t, P);
            if (F != null) {
                k4.j(t, P, this.s.e(F));
            }
            i3++;
        }
        int length = this.l.length;
        while (i2 < length) {
            this.p.e(t, this.l[i2]);
            i2++;
        }
        this.q.q(t);
        if (this.f17162h) {
            this.r.j(t);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x006a, code lost:
    
        if (com.google.android.gms.internal.measurement.r3.q(com.google.android.gms.internal.measurement.k4.F(r10, r6), com.google.android.gms.internal.measurement.k4.F(r11, r6)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x007e, code lost:
    
        if (com.google.android.gms.internal.measurement.k4.o(r10, r6) == com.google.android.gms.internal.measurement.k4.o(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0090, code lost:
    
        if (com.google.android.gms.internal.measurement.k4.b(r10, r6) == com.google.android.gms.internal.measurement.k4.b(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a4, code lost:
    
        if (com.google.android.gms.internal.measurement.k4.o(r10, r6) == com.google.android.gms.internal.measurement.k4.o(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00b6, code lost:
    
        if (com.google.android.gms.internal.measurement.k4.b(r10, r6) == com.google.android.gms.internal.measurement.k4.b(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c8, code lost:
    
        if (com.google.android.gms.internal.measurement.k4.b(r10, r6) == com.google.android.gms.internal.measurement.k4.b(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00da, code lost:
    
        if (com.google.android.gms.internal.measurement.k4.b(r10, r6) == com.google.android.gms.internal.measurement.k4.b(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00f0, code lost:
    
        if (com.google.android.gms.internal.measurement.r3.q(com.google.android.gms.internal.measurement.k4.F(r10, r6), com.google.android.gms.internal.measurement.k4.F(r11, r6)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0106, code lost:
    
        if (com.google.android.gms.internal.measurement.r3.q(com.google.android.gms.internal.measurement.k4.F(r10, r6), com.google.android.gms.internal.measurement.k4.F(r11, r6)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x011c, code lost:
    
        if (com.google.android.gms.internal.measurement.r3.q(com.google.android.gms.internal.measurement.k4.F(r10, r6), com.google.android.gms.internal.measurement.k4.F(r11, r6)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x012e, code lost:
    
        if (com.google.android.gms.internal.measurement.k4.w(r10, r6) == com.google.android.gms.internal.measurement.k4.w(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0140, code lost:
    
        if (com.google.android.gms.internal.measurement.k4.b(r10, r6) == com.google.android.gms.internal.measurement.k4.b(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0154, code lost:
    
        if (com.google.android.gms.internal.measurement.k4.o(r10, r6) == com.google.android.gms.internal.measurement.k4.o(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0165, code lost:
    
        if (com.google.android.gms.internal.measurement.k4.b(r10, r6) == com.google.android.gms.internal.measurement.k4.b(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0178, code lost:
    
        if (com.google.android.gms.internal.measurement.k4.o(r10, r6) == com.google.android.gms.internal.measurement.k4.o(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x018b, code lost:
    
        if (com.google.android.gms.internal.measurement.k4.o(r10, r6) == com.google.android.gms.internal.measurement.k4.o(r11, r6)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01a4, code lost:
    
        if (java.lang.Float.floatToIntBits(com.google.android.gms.internal.measurement.k4.x(r10, r6)) == java.lang.Float.floatToIntBits(com.google.android.gms.internal.measurement.k4.x(r11, r6))) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01bf, code lost:
    
        if (java.lang.Double.doubleToLongBits(com.google.android.gms.internal.measurement.k4.C(r10, r6)) == java.lang.Double.doubleToLongBits(com.google.android.gms.internal.measurement.k4.C(r11, r6))) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0038, code lost:
    
        if (com.google.android.gms.internal.measurement.r3.q(com.google.android.gms.internal.measurement.k4.F(r10, r6), com.google.android.gms.internal.measurement.k4.F(r11, r6)) != false) goto L105;
     */
    @Override // com.google.android.gms.internal.measurement.p3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean g(T r10, T r11) {
        /*
            Method dump skipped, instructions count: 640
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.g3.g(java.lang.Object, java.lang.Object):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0513  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0552  */
    /* JADX WARN: Removed duplicated region for block: B:566:0x0a2a  */
    @Override // com.google.android.gms.internal.measurement.p3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h(T r14, com.google.android.gms.internal.measurement.y4 r15) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 2916
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.g3.h(java.lang.Object, com.google.android.gms.internal.measurement.y4):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:348:0x05ce A[LOOP:5: B:346:0x05ca->B:348:0x05ce, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:351:0x05db  */
    @Override // com.google.android.gms.internal.measurement.p3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i(T r13, com.google.android.gms.internal.measurement.q3 r14, com.google.android.gms.internal.measurement.zzeq r15) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1648
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.g3.i(java.lang.Object, com.google.android.gms.internal.measurement.q3, com.google.android.gms.internal.measurement.zzeq):void");
    }

    @Override // com.google.android.gms.internal.measurement.p3
    public final void j(T t, T t2) {
        t2.getClass();
        for (int i2 = 0; i2 < this.f17157c.length; i2 += 3) {
            int P = P(i2);
            long j2 = 1048575 & P;
            int i3 = this.f17157c[i2];
            switch ((P & 267386880) >>> 20) {
                case 0:
                    if (B(t2, i2)) {
                        k4.f(t, j2, k4.C(t2, j2));
                        I(t, i2);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (B(t2, i2)) {
                        k4.g(t, j2, k4.x(t2, j2));
                        I(t, i2);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (B(t2, i2)) {
                        k4.i(t, j2, k4.o(t2, j2));
                        I(t, i2);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (B(t2, i2)) {
                        k4.i(t, j2, k4.o(t2, j2));
                        I(t, i2);
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (B(t2, i2)) {
                        k4.h(t, j2, k4.b(t2, j2));
                        I(t, i2);
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (B(t2, i2)) {
                        k4.i(t, j2, k4.o(t2, j2));
                        I(t, i2);
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (B(t2, i2)) {
                        k4.h(t, j2, k4.b(t2, j2));
                        I(t, i2);
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (B(t2, i2)) {
                        k4.k(t, j2, k4.w(t2, j2));
                        I(t, i2);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (B(t2, i2)) {
                        k4.j(t, j2, k4.F(t2, j2));
                        I(t, i2);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    A(t, t2, i2);
                    break;
                case 10:
                    if (B(t2, i2)) {
                        k4.j(t, j2, k4.F(t2, j2));
                        I(t, i2);
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (B(t2, i2)) {
                        k4.h(t, j2, k4.b(t2, j2));
                        I(t, i2);
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (B(t2, i2)) {
                        k4.h(t, j2, k4.b(t2, j2));
                        I(t, i2);
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (B(t2, i2)) {
                        k4.h(t, j2, k4.b(t2, j2));
                        I(t, i2);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (B(t2, i2)) {
                        k4.i(t, j2, k4.o(t2, j2));
                        I(t, i2);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (B(t2, i2)) {
                        k4.h(t, j2, k4.b(t2, j2));
                        I(t, i2);
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (B(t2, i2)) {
                        k4.i(t, j2, k4.o(t2, j2));
                        I(t, i2);
                        break;
                    } else {
                        break;
                    }
                case 17:
                    A(t, t2, i2);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.p.c(t, t2, j2);
                    break;
                case 50:
                    r3.n(this.s, t, t2, j2);
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (C(t2, i3, i2)) {
                        k4.j(t, j2, k4.F(t2, j2));
                        J(t, i3, i2);
                        break;
                    } else {
                        break;
                    }
                case 60:
                    L(t, t2, i2);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (C(t2, i3, i2)) {
                        k4.j(t, j2, k4.F(t2, j2));
                        J(t, i3, i2);
                        break;
                    } else {
                        break;
                    }
                case 68:
                    L(t, t2, i2);
                    break;
            }
        }
        if (this.f17164j) {
            return;
        }
        r3.o(this.q, t, t2);
        if (this.f17162h) {
            r3.m(this.r, t, t2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    final int p(T t, byte[] bArr, int i2, int i3, int i4, m1 m1Var) throws IOException {
        Unsafe unsafe;
        int i5;
        Object obj;
        g3<T> g3Var;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        Object obj2;
        m1 m1Var2;
        int i12;
        int i13;
        int i14;
        m1 m1Var3;
        int i15;
        m1 m1Var4;
        int i16;
        int i17;
        m1 m1Var5;
        int i18;
        int i19;
        int i20;
        g3<T> g3Var2 = this;
        Object obj3 = t;
        byte[] bArr2 = bArr;
        int i21 = i3;
        int i22 = i4;
        m1 m1Var6 = m1Var;
        Unsafe unsafe2 = f17156b;
        int i23 = i2;
        int i24 = -1;
        int i25 = 0;
        int i26 = 0;
        int i27 = 0;
        int i28 = -1;
        while (true) {
            if (i23 < i21) {
                int i29 = i23 + 1;
                byte b2 = bArr2[i23];
                if (b2 < 0) {
                    i7 = j1.d(b2, bArr2, i29, m1Var6);
                    i6 = m1Var6.a;
                } else {
                    i6 = b2;
                    i7 = i29;
                }
                int i30 = i6 >>> 3;
                int i31 = i6 & 7;
                int k2 = i30 > i24 ? g3Var2.k(i30, i25 / 3) : g3Var2.W(i30);
                if (k2 == -1) {
                    i8 = i30;
                    i9 = i7;
                    i10 = i6;
                    unsafe = unsafe2;
                    i5 = i22;
                    i11 = 0;
                } else {
                    int[] iArr = g3Var2.f17157c;
                    int i32 = iArr[k2 + 1];
                    int i33 = (i32 & 267386880) >>> 20;
                    int i34 = i6;
                    long j2 = i32 & 1048575;
                    if (i33 <= 17) {
                        int i35 = iArr[k2 + 2];
                        int i36 = 1 << (i35 >>> 20);
                        int i37 = i35 & 1048575;
                        if (i37 != i28) {
                            if (i28 != -1) {
                                unsafe2.putInt(obj3, i28, i27);
                            }
                            i27 = unsafe2.getInt(obj3, i37);
                            i28 = i37;
                        }
                        switch (i33) {
                            case 0:
                                i12 = k2;
                                i13 = i30;
                                i15 = i28;
                                i14 = i34;
                                bArr2 = bArr;
                                m1Var4 = m1Var;
                                i16 = i7;
                                if (i31 != 1) {
                                    i9 = i16;
                                    i11 = i12;
                                    unsafe = unsafe2;
                                    i8 = i13;
                                    i28 = i15;
                                    i10 = i14;
                                    i5 = i4;
                                    break;
                                } else {
                                    k4.f(obj3, j2, j1.m(bArr2, i16));
                                    i23 = i16 + 8;
                                    i27 |= i36;
                                    i28 = i15;
                                    i26 = i14;
                                    i25 = i12;
                                    i24 = i13;
                                    m1Var6 = m1Var4;
                                    i21 = i3;
                                    i22 = i4;
                                }
                            case 1:
                                i12 = k2;
                                i13 = i30;
                                i15 = i28;
                                i14 = i34;
                                bArr2 = bArr;
                                m1Var4 = m1Var;
                                i16 = i7;
                                if (i31 != 5) {
                                    i9 = i16;
                                    i11 = i12;
                                    unsafe = unsafe2;
                                    i8 = i13;
                                    i28 = i15;
                                    i10 = i14;
                                    i5 = i4;
                                    break;
                                } else {
                                    k4.g(obj3, j2, j1.o(bArr2, i16));
                                    i23 = i16 + 4;
                                    i27 |= i36;
                                    i28 = i15;
                                    i26 = i14;
                                    i25 = i12;
                                    i24 = i13;
                                    m1Var6 = m1Var4;
                                    i21 = i3;
                                    i22 = i4;
                                }
                            case 2:
                            case 3:
                                i12 = k2;
                                i13 = i30;
                                i15 = i28;
                                i14 = i34;
                                bArr2 = bArr;
                                i16 = i7;
                                if (i31 != 0) {
                                    i9 = i16;
                                    i11 = i12;
                                    unsafe = unsafe2;
                                    i8 = i13;
                                    i28 = i15;
                                    i10 = i14;
                                    i5 = i4;
                                    break;
                                } else {
                                    int k3 = j1.k(bArr2, i16, m1Var);
                                    unsafe2.putLong(t, j2, m1Var.f17218b);
                                    i27 |= i36;
                                    i23 = k3;
                                    i26 = i14;
                                    i25 = i12;
                                    i24 = i13;
                                    m1Var6 = m1Var;
                                    i28 = i15;
                                    i21 = i3;
                                    i22 = i4;
                                }
                            case 4:
                            case 11:
                                i12 = k2;
                                i13 = i30;
                                i15 = i28;
                                i14 = i34;
                                bArr2 = bArr;
                                m1Var4 = m1Var;
                                i16 = i7;
                                if (i31 != 0) {
                                    i9 = i16;
                                    i11 = i12;
                                    unsafe = unsafe2;
                                    i8 = i13;
                                    i28 = i15;
                                    i10 = i14;
                                    i5 = i4;
                                    break;
                                } else {
                                    i23 = j1.i(bArr2, i16, m1Var4);
                                    unsafe2.putInt(obj3, j2, m1Var4.a);
                                    i27 |= i36;
                                    i28 = i15;
                                    i26 = i14;
                                    i25 = i12;
                                    i24 = i13;
                                    m1Var6 = m1Var4;
                                    i21 = i3;
                                    i22 = i4;
                                }
                            case 5:
                            case 14:
                                i12 = k2;
                                i13 = i30;
                                i14 = i34;
                                bArr2 = bArr;
                                m1Var4 = m1Var;
                                if (i31 != 1) {
                                    i15 = i28;
                                    i16 = i7;
                                    i9 = i16;
                                    i11 = i12;
                                    unsafe = unsafe2;
                                    i8 = i13;
                                    i28 = i15;
                                    i10 = i14;
                                    i5 = i4;
                                    break;
                                } else {
                                    i15 = i28;
                                    i16 = i7;
                                    unsafe2.putLong(t, j2, j1.l(bArr2, i7));
                                    i23 = i16 + 8;
                                    i27 |= i36;
                                    i28 = i15;
                                    i26 = i14;
                                    i25 = i12;
                                    i24 = i13;
                                    m1Var6 = m1Var4;
                                    i21 = i3;
                                    i22 = i4;
                                }
                            case 6:
                            case 13:
                                i17 = i3;
                                i12 = k2;
                                i13 = i30;
                                i14 = i34;
                                bArr2 = bArr;
                                m1Var5 = m1Var;
                                if (i31 != 5) {
                                    i15 = i28;
                                    i16 = i7;
                                    i9 = i16;
                                    i11 = i12;
                                    unsafe = unsafe2;
                                    i8 = i13;
                                    i28 = i15;
                                    i10 = i14;
                                    i5 = i4;
                                    break;
                                } else {
                                    unsafe2.putInt(obj3, j2, j1.h(bArr2, i7));
                                    i23 = i7 + 4;
                                    i27 |= i36;
                                    i26 = i14;
                                    i25 = i12;
                                    i24 = i13;
                                    m1Var6 = m1Var5;
                                    i22 = i4;
                                    i21 = i17;
                                }
                            case 7:
                                i17 = i3;
                                i12 = k2;
                                i13 = i30;
                                i14 = i34;
                                bArr2 = bArr;
                                m1Var5 = m1Var;
                                if (i31 != 0) {
                                    i15 = i28;
                                    i16 = i7;
                                    i9 = i16;
                                    i11 = i12;
                                    unsafe = unsafe2;
                                    i8 = i13;
                                    i28 = i15;
                                    i10 = i14;
                                    i5 = i4;
                                    break;
                                } else {
                                    int k4 = j1.k(bArr2, i7, m1Var5);
                                    k4.k(obj3, j2, m1Var5.f17218b != 0);
                                    i27 |= i36;
                                    i23 = k4;
                                    i26 = i14;
                                    i25 = i12;
                                    i24 = i13;
                                    m1Var6 = m1Var5;
                                    i22 = i4;
                                    i21 = i17;
                                }
                            case 8:
                                i17 = i3;
                                i12 = k2;
                                i13 = i30;
                                i14 = i34;
                                bArr2 = bArr;
                                m1Var5 = m1Var;
                                if (i31 != 2) {
                                    i15 = i28;
                                    i16 = i7;
                                    i9 = i16;
                                    i11 = i12;
                                    unsafe = unsafe2;
                                    i8 = i13;
                                    i28 = i15;
                                    i10 = i14;
                                    i5 = i4;
                                    break;
                                } else {
                                    i23 = (i32 & 536870912) == 0 ? j1.n(bArr2, i7, m1Var5) : j1.p(bArr2, i7, m1Var5);
                                    unsafe2.putObject(obj3, j2, m1Var5.f17219c);
                                    i27 |= i36;
                                    i26 = i14;
                                    i25 = i12;
                                    i24 = i13;
                                    m1Var6 = m1Var5;
                                    i22 = i4;
                                    i21 = i17;
                                }
                            case 9:
                                i12 = k2;
                                i13 = i30;
                                i14 = i34;
                                bArr2 = bArr;
                                m1Var5 = m1Var;
                                if (i31 != 2) {
                                    i15 = i28;
                                    i16 = i7;
                                    i9 = i16;
                                    i11 = i12;
                                    unsafe = unsafe2;
                                    i8 = i13;
                                    i28 = i15;
                                    i10 = i14;
                                    i5 = i4;
                                    break;
                                } else {
                                    i17 = i3;
                                    i23 = j1.g(g3Var2.r(i12), bArr2, i7, i17, m1Var5);
                                    if ((i27 & i36) == 0) {
                                        unsafe2.putObject(obj3, j2, m1Var5.f17219c);
                                    } else {
                                        unsafe2.putObject(obj3, j2, zzff.e(unsafe2.getObject(obj3, j2), m1Var5.f17219c));
                                    }
                                    i27 |= i36;
                                    i26 = i14;
                                    i25 = i12;
                                    i24 = i13;
                                    m1Var6 = m1Var5;
                                    i22 = i4;
                                    i21 = i17;
                                }
                            case 10:
                                i12 = k2;
                                i13 = i30;
                                i14 = i34;
                                bArr2 = bArr;
                                m1Var4 = m1Var;
                                if (i31 != 2) {
                                    i15 = i28;
                                    i16 = i7;
                                    i9 = i16;
                                    i11 = i12;
                                    unsafe = unsafe2;
                                    i8 = i13;
                                    i28 = i15;
                                    i10 = i14;
                                    i5 = i4;
                                    break;
                                } else {
                                    i23 = j1.q(bArr2, i7, m1Var4);
                                    unsafe2.putObject(obj3, j2, m1Var4.f17219c);
                                    i27 |= i36;
                                    i26 = i14;
                                    i25 = i12;
                                    i24 = i13;
                                    m1Var6 = m1Var4;
                                    i21 = i3;
                                    i22 = i4;
                                }
                            case 12:
                                i12 = k2;
                                i13 = i30;
                                i14 = i34;
                                bArr2 = bArr;
                                m1Var4 = m1Var;
                                if (i31 != 0) {
                                    i15 = i28;
                                    i16 = i7;
                                    i9 = i16;
                                    i11 = i12;
                                    unsafe = unsafe2;
                                    i8 = i13;
                                    i28 = i15;
                                    i10 = i14;
                                    i5 = i4;
                                    break;
                                } else {
                                    i23 = j1.i(bArr2, i7, m1Var4);
                                    int i38 = m1Var4.a;
                                    zzfk N = g3Var2.N(i12);
                                    if (N == null || N.d(i38)) {
                                        unsafe2.putInt(obj3, j2, i38);
                                        i27 |= i36;
                                        i26 = i14;
                                        i25 = i12;
                                        i24 = i13;
                                        m1Var6 = m1Var4;
                                        i21 = i3;
                                        i22 = i4;
                                    } else {
                                        T(t).c(i14, Long.valueOf(i38));
                                        i26 = i14;
                                        i25 = i12;
                                        i24 = i13;
                                        m1Var6 = m1Var4;
                                        i21 = i3;
                                        i22 = i4;
                                    }
                                }
                                break;
                            case 15:
                                i12 = k2;
                                i13 = i30;
                                i14 = i34;
                                bArr2 = bArr;
                                m1Var4 = m1Var;
                                if (i31 != 0) {
                                    i15 = i28;
                                    i16 = i7;
                                    i9 = i16;
                                    i11 = i12;
                                    unsafe = unsafe2;
                                    i8 = i13;
                                    i28 = i15;
                                    i10 = i14;
                                    i5 = i4;
                                    break;
                                } else {
                                    i23 = j1.i(bArr2, i7, m1Var4);
                                    unsafe2.putInt(obj3, j2, zzeg.k(m1Var4.a));
                                    i27 |= i36;
                                    i26 = i14;
                                    i25 = i12;
                                    i24 = i13;
                                    m1Var6 = m1Var4;
                                    i21 = i3;
                                    i22 = i4;
                                }
                            case 16:
                                i12 = k2;
                                i13 = i30;
                                i14 = i34;
                                if (i31 != 0) {
                                    i15 = i28;
                                    i16 = i7;
                                    i9 = i16;
                                    i11 = i12;
                                    unsafe = unsafe2;
                                    i8 = i13;
                                    i28 = i15;
                                    i10 = i14;
                                    i5 = i4;
                                    break;
                                } else {
                                    bArr2 = bArr;
                                    int k5 = j1.k(bArr2, i7, m1Var);
                                    m1Var4 = m1Var;
                                    unsafe2.putLong(t, j2, zzeg.b(m1Var.f17218b));
                                    i27 |= i36;
                                    i23 = k5;
                                    i26 = i14;
                                    i25 = i12;
                                    i24 = i13;
                                    m1Var6 = m1Var4;
                                    i21 = i3;
                                    i22 = i4;
                                }
                            case 17:
                                if (i31 != 3) {
                                    i12 = k2;
                                    i13 = i30;
                                    i14 = i34;
                                    i15 = i28;
                                    i16 = i7;
                                    i9 = i16;
                                    i11 = i12;
                                    unsafe = unsafe2;
                                    i8 = i13;
                                    i28 = i15;
                                    i10 = i14;
                                    i5 = i4;
                                    break;
                                } else {
                                    i23 = j1.f(g3Var2.r(k2), bArr, i7, i3, (i30 << 3) | 4, m1Var);
                                    if ((i27 & i36) == 0) {
                                        m1Var3 = m1Var;
                                        unsafe2.putObject(obj3, j2, m1Var3.f17219c);
                                    } else {
                                        m1Var3 = m1Var;
                                        unsafe2.putObject(obj3, j2, zzff.e(unsafe2.getObject(obj3, j2), m1Var3.f17219c));
                                    }
                                    i27 |= i36;
                                    bArr2 = bArr;
                                    i21 = i3;
                                    i26 = i34;
                                    i25 = k2;
                                    i24 = i30;
                                    i22 = i4;
                                    m1Var6 = m1Var3;
                                }
                            default:
                                i12 = k2;
                                i13 = i30;
                                i15 = i28;
                                i14 = i34;
                                i16 = i7;
                                i9 = i16;
                                i11 = i12;
                                unsafe = unsafe2;
                                i8 = i13;
                                i28 = i15;
                                i10 = i14;
                                i5 = i4;
                                break;
                        }
                    } else {
                        int i39 = i28;
                        int i40 = i7;
                        bArr2 = bArr;
                        m1 m1Var7 = m1Var6;
                        if (i33 != 27) {
                            i18 = i27;
                            if (i33 <= 49) {
                                i8 = i30;
                                i20 = i34;
                                i11 = k2;
                                unsafe = unsafe2;
                                i23 = n(t, bArr, i40, i3, i34, i30, i31, k2, i32, i33, j2, m1Var);
                                if (i23 == i40) {
                                    i5 = i4;
                                    i9 = i23;
                                } else {
                                    g3Var2 = this;
                                    obj3 = t;
                                    bArr2 = bArr;
                                    i21 = i3;
                                    i22 = i4;
                                    m1Var6 = m1Var;
                                    i28 = i39;
                                    i25 = i11;
                                    i27 = i18;
                                    i24 = i8;
                                    i26 = i20;
                                    unsafe2 = unsafe;
                                }
                            } else {
                                i8 = i30;
                                i19 = i40;
                                i20 = i34;
                                i11 = k2;
                                unsafe = unsafe2;
                                if (i33 != 50) {
                                    i23 = m(t, bArr, i19, i3, i20, i8, i31, i32, i33, j2, i11, m1Var);
                                    if (i23 != i19) {
                                        g3Var2 = this;
                                        obj3 = t;
                                        i21 = i3;
                                        i22 = i4;
                                        i26 = i20;
                                        i24 = i8;
                                        i28 = i39;
                                        i25 = i11;
                                        i27 = i18;
                                        unsafe2 = unsafe;
                                        bArr2 = bArr;
                                        m1Var6 = m1Var;
                                    }
                                } else if (i31 == 2) {
                                    i23 = o(t, bArr, i19, i3, i11, j2, m1Var);
                                    if (i23 != i19) {
                                        g3Var2 = this;
                                        obj3 = t;
                                        bArr2 = bArr;
                                        i21 = i3;
                                        i22 = i4;
                                        m1Var6 = m1Var;
                                        i28 = i39;
                                        i25 = i11;
                                        i27 = i18;
                                        i24 = i8;
                                        i26 = i20;
                                        unsafe2 = unsafe;
                                    }
                                } else {
                                    i5 = i4;
                                    i9 = i19;
                                }
                                i5 = i4;
                                i9 = i23;
                            }
                        } else if (i31 == 2) {
                            zzfl zzflVar = (zzfl) unsafe2.getObject(obj3, j2);
                            if (!zzflVar.a()) {
                                int size = zzflVar.size();
                                zzflVar = zzflVar.d(size == 0 ? 10 : size << 1);
                                unsafe2.putObject(obj3, j2, zzflVar);
                            }
                            i23 = j1.e(g3Var2.r(k2), i34, bArr, i40, i3, zzflVar, m1Var);
                            i22 = i4;
                            i24 = i30;
                            i26 = i34;
                            i25 = k2;
                            m1Var6 = m1Var7;
                            i28 = i39;
                            i27 = i27;
                            i21 = i3;
                        } else {
                            i18 = i27;
                            i8 = i30;
                            i19 = i40;
                            i20 = i34;
                            i11 = k2;
                            unsafe = unsafe2;
                            i5 = i4;
                            i9 = i19;
                        }
                        i28 = i39;
                        i27 = i18;
                        i10 = i20;
                    }
                }
                if (i10 != i5 || i5 == 0) {
                    if (this.f17162h) {
                        m1Var2 = m1Var;
                        if (m1Var2.f17220d != zzeq.a()) {
                            int i41 = i8;
                            if (m1Var2.f17220d.b(this.f17161g, i41) != null) {
                                zzfd.zzd zzdVar = (zzfd.zzd) t;
                                zzdVar.B();
                                h2<zzfd.a> h2Var = zzdVar.zzc;
                                throw new NoSuchMethodError();
                            }
                            i23 = j1.c(i10, bArr, i9, i3, T(t), m1Var);
                            obj3 = t;
                            i21 = i3;
                            i26 = i10;
                            g3Var2 = this;
                            m1Var6 = m1Var2;
                            i24 = i41;
                            i25 = i11;
                            unsafe2 = unsafe;
                            bArr2 = bArr;
                            i22 = i5;
                        } else {
                            obj2 = t;
                        }
                    } else {
                        obj2 = t;
                        m1Var2 = m1Var;
                    }
                    i23 = j1.c(i10, bArr, i9, i3, T(t), m1Var);
                    i26 = i10;
                    g3Var2 = this;
                    m1Var6 = m1Var2;
                    i24 = i8;
                    obj3 = obj2;
                    i25 = i11;
                    unsafe2 = unsafe;
                    bArr2 = bArr;
                    i21 = i3;
                    i22 = i5;
                } else {
                    g3Var = this;
                    obj = t;
                    i23 = i9;
                    i26 = i10;
                }
            } else {
                unsafe = unsafe2;
                i5 = i22;
                obj = obj3;
                g3Var = g3Var2;
            }
        }
        if (i28 != -1) {
            unsafe.putInt(obj, i28, i27);
        }
        zzhy zzhyVar = null;
        for (int i42 = g3Var.m; i42 < g3Var.n; i42++) {
            zzhyVar = (zzhy) g3Var.t(obj, g3Var.l[i42], zzhyVar, g3Var.q);
        }
        if (zzhyVar != null) {
            g3Var.q.n(obj, zzhyVar);
        }
        if (i5 == 0) {
            if (i23 != i3) {
                throw zzfo.g();
            }
        } else if (i23 > i3 || i26 != i5) {
            throw zzfo.g();
        }
        return i23;
    }
}
