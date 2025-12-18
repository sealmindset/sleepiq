package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.a0;
import androidx.datastore.preferences.protobuf.h;
import androidx.datastore.preferences.protobuf.j0;
import androidx.datastore.preferences.protobuf.r1;
import androidx.datastore.preferences.protobuf.s1;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* compiled from: MessageSchema.java */
/* loaded from: classes.dex */
final class t0<T> implements f1<T> {
    private static final int[] a = new int[0];

    /* renamed from: b, reason: collision with root package name */
    private static final Unsafe f1413b = p1.B();

    /* renamed from: c, reason: collision with root package name */
    private final int[] f1414c;

    /* renamed from: d, reason: collision with root package name */
    private final Object[] f1415d;

    /* renamed from: e, reason: collision with root package name */
    private final int f1416e;

    /* renamed from: f, reason: collision with root package name */
    private final int f1417f;

    /* renamed from: g, reason: collision with root package name */
    private final q0 f1418g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f1419h;

    /* renamed from: i, reason: collision with root package name */
    private final boolean f1420i;

    /* renamed from: j, reason: collision with root package name */
    private final boolean f1421j;

    /* renamed from: k, reason: collision with root package name */
    private final boolean f1422k;
    private final int[] l;
    private final int m;
    private final int n;
    private final v0 o;
    private final g0 p;
    private final l1<?, ?> q;
    private final q<?> r;
    private final l0 s;

    private t0(int[] iArr, Object[] objArr, int i2, int i3, q0 q0Var, boolean z, boolean z2, int[] iArr2, int i4, int i5, v0 v0Var, g0 g0Var, l1<?, ?> l1Var, q<?> qVar, l0 l0Var) {
        this.f1414c = iArr;
        this.f1415d = objArr;
        this.f1416e = i2;
        this.f1417f = i3;
        this.f1420i = q0Var instanceof y;
        this.f1421j = z;
        this.f1419h = qVar != null && qVar.e(q0Var);
        this.f1422k = z2;
        this.l = iArr2;
        this.m = i4;
        this.n = i5;
        this.o = v0Var;
        this.p = g0Var;
        this.q = l1Var;
        this.r = qVar;
        this.f1418g = q0Var;
        this.s = l0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean A(Object obj, int i2, f1 f1Var) {
        return f1Var.g(p1.A(obj, R(i2)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <N> boolean B(Object obj, int i2, int i3) {
        List list = (List) p1.A(obj, R(i2));
        if (list.isEmpty()) {
            return true;
        }
        f1 s = s(i3);
        for (int i4 = 0; i4 < list.size(); i4++) {
            if (!s.g(list.get(i4))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [androidx.datastore.preferences.protobuf.f1] */
    private boolean C(T t, int i2, int i3) {
        Map<?, ?> h2 = this.s.h(p1.A(t, R(i2)));
        if (h2.isEmpty()) {
            return true;
        }
        if (this.s.c(r(i3)).f1353c.g() != r1.c.MESSAGE) {
            return true;
        }
        ?? r5 = 0;
        for (Object obj : h2.values()) {
            r5 = r5;
            if (r5 == 0) {
                r5 = b1.a().d(obj.getClass());
            }
            if (!r5.g(obj)) {
                return false;
            }
        }
        return true;
    }

    private boolean D(T t, T t2, int i2) {
        long Y = Y(i2) & 1048575;
        return p1.x(t, Y) == p1.x(t2, Y);
    }

    private boolean E(T t, int i2, int i3) {
        return p1.x(t, (long) (Y(i3) & 1048575)) == i2;
    }

    private static boolean F(int i2) {
        return (i2 & 268435456) != 0;
    }

    private static List<?> G(Object obj, long j2) {
        return (List) p1.A(obj, j2);
    }

    private static <T> long H(T t, long j2) {
        return p1.y(t, j2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:324:0x0077, code lost:
    
        r0 = r16.m;
     */
    /* JADX WARN: Code restructure failed: missing block: B:326:0x007b, code lost:
    
        if (r0 >= r16.n) goto L361;
     */
    /* JADX WARN: Code restructure failed: missing block: B:327:0x007d, code lost:
    
        r13 = n(r19, r16.l[r0], r13, r17);
        r0 = r0 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:329:0x0088, code lost:
    
        if (r13 == null) goto L365;
     */
    /* JADX WARN: Code restructure failed: missing block: B:330:0x008a, code lost:
    
        r17.o(r19, r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:331:0x008d, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:332:?, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private <UT, UB, ET extends androidx.datastore.preferences.protobuf.u.b<ET>> void I(androidx.datastore.preferences.protobuf.l1<UT, UB> r17, androidx.datastore.preferences.protobuf.q<ET> r18, T r19, androidx.datastore.preferences.protobuf.e1 r20, androidx.datastore.preferences.protobuf.p r21) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1722
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.t0.I(androidx.datastore.preferences.protobuf.l1, androidx.datastore.preferences.protobuf.q, java.lang.Object, androidx.datastore.preferences.protobuf.e1, androidx.datastore.preferences.protobuf.p):void");
    }

    private final <K, V> void J(Object obj, int i2, Object obj2, p pVar, e1 e1Var) throws IOException {
        long R = R(i0(i2));
        Object A = p1.A(obj, R);
        if (A == null) {
            A = this.s.e(obj2);
            p1.O(obj, R, A);
        } else if (this.s.g(A)) {
            Object e2 = this.s.e(obj2);
            this.s.a(e2, A);
            p1.O(obj, R, e2);
            A = e2;
        }
        e1Var.u(this.s.d(A), this.s.c(obj2), pVar);
    }

    private void K(T t, T t2, int i2) {
        long R = R(i0(i2));
        if (y(t2, i2)) {
            Object A = p1.A(t, R);
            Object A2 = p1.A(t2, R);
            if (A != null && A2 != null) {
                p1.O(t, R, a0.h(A, A2));
                e0(t, i2);
            } else if (A2 != null) {
                p1.O(t, R, A2);
                e0(t, i2);
            }
        }
    }

    private void L(T t, T t2, int i2) {
        int i0 = i0(i2);
        int Q = Q(i2);
        long R = R(i0);
        if (E(t2, Q, i2)) {
            Object A = p1.A(t, R);
            Object A2 = p1.A(t2, R);
            if (A != null && A2 != null) {
                p1.O(t, R, a0.h(A, A2));
                f0(t, Q, i2);
            } else if (A2 != null) {
                p1.O(t, R, A2);
                f0(t, Q, i2);
            }
        }
    }

    private void M(T t, T t2, int i2) {
        int i0 = i0(i2);
        long R = R(i0);
        int Q = Q(i2);
        switch (h0(i0)) {
            case 0:
                if (y(t2, i2)) {
                    p1.K(t, R, p1.v(t2, R));
                    e0(t, i2);
                    break;
                }
                break;
            case 1:
                if (y(t2, i2)) {
                    p1.L(t, R, p1.w(t2, R));
                    e0(t, i2);
                    break;
                }
                break;
            case 2:
                if (y(t2, i2)) {
                    p1.N(t, R, p1.y(t2, R));
                    e0(t, i2);
                    break;
                }
                break;
            case 3:
                if (y(t2, i2)) {
                    p1.N(t, R, p1.y(t2, R));
                    e0(t, i2);
                    break;
                }
                break;
            case 4:
                if (y(t2, i2)) {
                    p1.M(t, R, p1.x(t2, R));
                    e0(t, i2);
                    break;
                }
                break;
            case 5:
                if (y(t2, i2)) {
                    p1.N(t, R, p1.y(t2, R));
                    e0(t, i2);
                    break;
                }
                break;
            case 6:
                if (y(t2, i2)) {
                    p1.M(t, R, p1.x(t2, R));
                    e0(t, i2);
                    break;
                }
                break;
            case 7:
                if (y(t2, i2)) {
                    p1.E(t, R, p1.p(t2, R));
                    e0(t, i2);
                    break;
                }
                break;
            case 8:
                if (y(t2, i2)) {
                    p1.O(t, R, p1.A(t2, R));
                    e0(t, i2);
                    break;
                }
                break;
            case 9:
                K(t, t2, i2);
                break;
            case 10:
                if (y(t2, i2)) {
                    p1.O(t, R, p1.A(t2, R));
                    e0(t, i2);
                    break;
                }
                break;
            case 11:
                if (y(t2, i2)) {
                    p1.M(t, R, p1.x(t2, R));
                    e0(t, i2);
                    break;
                }
                break;
            case 12:
                if (y(t2, i2)) {
                    p1.M(t, R, p1.x(t2, R));
                    e0(t, i2);
                    break;
                }
                break;
            case 13:
                if (y(t2, i2)) {
                    p1.M(t, R, p1.x(t2, R));
                    e0(t, i2);
                    break;
                }
                break;
            case 14:
                if (y(t2, i2)) {
                    p1.N(t, R, p1.y(t2, R));
                    e0(t, i2);
                    break;
                }
                break;
            case 15:
                if (y(t2, i2)) {
                    p1.M(t, R, p1.x(t2, R));
                    e0(t, i2);
                    break;
                }
                break;
            case 16:
                if (y(t2, i2)) {
                    p1.N(t, R, p1.y(t2, R));
                    e0(t, i2);
                    break;
                }
                break;
            case 17:
                K(t, t2, i2);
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
                this.p.d(t, t2, R);
                break;
            case 50:
                h1.F(this.s, t, t2, R);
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
                if (E(t2, Q, i2)) {
                    p1.O(t, R, p1.A(t2, R));
                    f0(t, Q, i2);
                    break;
                }
                break;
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
                if (E(t2, Q, i2)) {
                    p1.O(t, R, p1.A(t2, R));
                    f0(t, Q, i2);
                    break;
                }
                break;
            case 68:
                L(t, t2, i2);
                break;
        }
    }

    static <T> t0<T> N(Class<T> cls, o0 o0Var, v0 v0Var, g0 g0Var, l1<?, ?> l1Var, q<?> qVar, l0 l0Var) {
        return o0Var instanceof d1 ? P((d1) o0Var, v0Var, g0Var, l1Var, qVar, l0Var) : O((j1) o0Var, v0Var, g0Var, l1Var, qVar, l0Var);
    }

    static <T> t0<T> O(j1 j1Var, v0 v0Var, g0 g0Var, l1<?, ?> l1Var, q<?> qVar, l0 l0Var) {
        boolean z = j1Var.c() == a1.PROTO3;
        t[] e2 = j1Var.e();
        if (e2.length != 0) {
            t tVar = e2[0];
            throw null;
        }
        int length = e2.length;
        int[] iArr = new int[length * 3];
        Object[] objArr = new Object[length * 2];
        if (e2.length > 0) {
            t tVar2 = e2[0];
            throw null;
        }
        int[] d2 = j1Var.d();
        if (d2 == null) {
            d2 = a;
        }
        if (e2.length > 0) {
            t tVar3 = e2[0];
            throw null;
        }
        int[] iArr2 = a;
        int[] iArr3 = a;
        int[] iArr4 = new int[d2.length + iArr2.length + iArr3.length];
        System.arraycopy(d2, 0, iArr4, 0, d2.length);
        System.arraycopy(iArr2, 0, iArr4, d2.length, iArr2.length);
        System.arraycopy(iArr3, 0, iArr4, d2.length + iArr2.length, iArr3.length);
        return new t0<>(iArr, objArr, 0, 0, j1Var.b(), z, true, iArr4, d2.length, d2.length + iArr2.length, v0Var, g0Var, l1Var, qVar, l0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x027a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static <T> androidx.datastore.preferences.protobuf.t0<T> P(androidx.datastore.preferences.protobuf.d1 r36, androidx.datastore.preferences.protobuf.v0 r37, androidx.datastore.preferences.protobuf.g0 r38, androidx.datastore.preferences.protobuf.l1<?, ?> r39, androidx.datastore.preferences.protobuf.q<?> r40, androidx.datastore.preferences.protobuf.l0 r41) {
        /*
            Method dump skipped, instructions count: 1038
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.t0.P(androidx.datastore.preferences.protobuf.d1, androidx.datastore.preferences.protobuf.v0, androidx.datastore.preferences.protobuf.g0, androidx.datastore.preferences.protobuf.l1, androidx.datastore.preferences.protobuf.q, androidx.datastore.preferences.protobuf.l0):androidx.datastore.preferences.protobuf.t0");
    }

    private int Q(int i2) {
        return this.f1414c[i2];
    }

    private static long R(int i2) {
        return i2 & 1048575;
    }

    private static <T> boolean S(T t, long j2) {
        return ((Boolean) p1.A(t, j2)).booleanValue();
    }

    private static <T> double T(T t, long j2) {
        return ((Double) p1.A(t, j2)).doubleValue();
    }

    private static <T> float U(T t, long j2) {
        return ((Float) p1.A(t, j2)).floatValue();
    }

    private static <T> int V(T t, long j2) {
        return ((Integer) p1.A(t, j2)).intValue();
    }

    private static <T> long W(T t, long j2) {
        return ((Long) p1.A(t, j2)).longValue();
    }

    private int X(int i2) {
        if (i2 < this.f1416e || i2 > this.f1417f) {
            return -1;
        }
        return g0(i2, 0);
    }

    private int Y(int i2) {
        return this.f1414c[i2 + 2];
    }

    private <E> void Z(Object obj, long j2, e1 e1Var, f1<E> f1Var, p pVar) throws IOException {
        e1Var.F(this.p.e(obj, j2), f1Var, pVar);
    }

    private <E> void a0(Object obj, int i2, e1 e1Var, f1<E> f1Var, p pVar) throws IOException {
        e1Var.K(this.p.e(obj, R(i2)), f1Var, pVar);
    }

    private void b0(Object obj, int i2, e1 e1Var) throws IOException {
        if (x(i2)) {
            p1.O(obj, R(i2), e1Var.M());
        } else if (this.f1420i) {
            p1.O(obj, R(i2), e1Var.a());
        } else {
            p1.O(obj, R(i2), e1Var.C());
        }
    }

    private void c0(Object obj, int i2, e1 e1Var) throws IOException {
        if (x(i2)) {
            e1Var.B(this.p.e(obj, R(i2)));
        } else {
            e1Var.b(this.p.e(obj, R(i2)));
        }
    }

    private static Field d0(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    private void e0(T t, int i2) {
        if (this.f1421j) {
            return;
        }
        int Y = Y(i2);
        long j2 = Y & 1048575;
        p1.M(t, j2, p1.x(t, j2) | (1 << (Y >>> 20)));
    }

    private void f0(T t, int i2, int i3) {
        p1.M(t, Y(i3) & 1048575, i2);
    }

    private int g0(int i2, int i3) {
        int length = (this.f1414c.length / 3) - 1;
        while (i3 <= length) {
            int i4 = (length + i3) >>> 1;
            int i5 = i4 * 3;
            int Q = Q(i5);
            if (i2 == Q) {
                return i5;
            }
            if (i2 < Q) {
                length = i4 - 1;
            } else {
                i3 = i4 + 1;
            }
        }
        return -1;
    }

    private static int h0(int i2) {
        return (i2 & 267386880) >>> 20;
    }

    private int i0(int i2) {
        return this.f1414c[i2 + 1];
    }

    private boolean j(T t, T t2, int i2) {
        return y(t, i2) == y(t2, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:231:0x049e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void j0(T r18, androidx.datastore.preferences.protobuf.s1 r19) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1352
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.t0.j0(java.lang.Object, androidx.datastore.preferences.protobuf.s1):void");
    }

    private static <T> boolean k(T t, long j2) {
        return p1.p(t, j2);
    }

    /* JADX WARN: Removed duplicated region for block: B:275:0x0588  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void k0(T r13, androidx.datastore.preferences.protobuf.s1 r14) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1584
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.t0.k0(java.lang.Object, androidx.datastore.preferences.protobuf.s1):void");
    }

    private static <T> double l(T t, long j2) {
        return p1.v(t, j2);
    }

    /* JADX WARN: Removed duplicated region for block: B:275:0x058e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void l0(T r11, androidx.datastore.preferences.protobuf.s1 r12) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1586
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.t0.l0(java.lang.Object, androidx.datastore.preferences.protobuf.s1):void");
    }

    private boolean m(T t, T t2, int i2) {
        int i0 = i0(i2);
        long R = R(i0);
        switch (h0(i0)) {
            case 0:
                return j(t, t2, i2) && Double.doubleToLongBits(p1.v(t, R)) == Double.doubleToLongBits(p1.v(t2, R));
            case 1:
                return j(t, t2, i2) && Float.floatToIntBits(p1.w(t, R)) == Float.floatToIntBits(p1.w(t2, R));
            case 2:
                return j(t, t2, i2) && p1.y(t, R) == p1.y(t2, R);
            case 3:
                return j(t, t2, i2) && p1.y(t, R) == p1.y(t2, R);
            case 4:
                return j(t, t2, i2) && p1.x(t, R) == p1.x(t2, R);
            case 5:
                return j(t, t2, i2) && p1.y(t, R) == p1.y(t2, R);
            case 6:
                return j(t, t2, i2) && p1.x(t, R) == p1.x(t2, R);
            case 7:
                return j(t, t2, i2) && p1.p(t, R) == p1.p(t2, R);
            case 8:
                return j(t, t2, i2) && h1.K(p1.A(t, R), p1.A(t2, R));
            case 9:
                return j(t, t2, i2) && h1.K(p1.A(t, R), p1.A(t2, R));
            case 10:
                return j(t, t2, i2) && h1.K(p1.A(t, R), p1.A(t2, R));
            case 11:
                return j(t, t2, i2) && p1.x(t, R) == p1.x(t2, R);
            case 12:
                return j(t, t2, i2) && p1.x(t, R) == p1.x(t2, R);
            case 13:
                return j(t, t2, i2) && p1.x(t, R) == p1.x(t2, R);
            case 14:
                return j(t, t2, i2) && p1.y(t, R) == p1.y(t2, R);
            case 15:
                return j(t, t2, i2) && p1.x(t, R) == p1.x(t2, R);
            case 16:
                return j(t, t2, i2) && p1.y(t, R) == p1.y(t2, R);
            case 17:
                return j(t, t2, i2) && h1.K(p1.A(t, R), p1.A(t2, R));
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
                return h1.K(p1.A(t, R), p1.A(t2, R));
            case 50:
                return h1.K(p1.A(t, R), p1.A(t2, R));
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 68:
                return D(t, t2, i2) && h1.K(p1.A(t, R), p1.A(t2, R));
            default:
                return true;
        }
    }

    private <K, V> void m0(s1 s1Var, int i2, Object obj, int i3) throws IOException {
        if (obj != null) {
            s1Var.L(i2, this.s.c(r(i3)), this.s.h(obj));
        }
    }

    private final <UT, UB> UB n(Object obj, int i2, UB ub, l1<UT, UB> l1Var) {
        a0.e q;
        int Q = Q(i2);
        Object A = p1.A(obj, R(i0(i2)));
        return (A == null || (q = q(i2)) == null) ? ub : (UB) o(i2, Q, this.s.d(A), q, ub, l1Var);
    }

    private void n0(int i2, Object obj, s1 s1Var) throws IOException {
        if (obj instanceof String) {
            s1Var.m(i2, (String) obj);
        } else {
            s1Var.w(i2, (h) obj);
        }
    }

    private final <K, V, UT, UB> UB o(int i2, int i3, Map<K, V> map, a0.e eVar, UB ub, l1<UT, UB> l1Var) {
        j0.a<?, ?> c2 = this.s.c(r(i2));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!eVar.a(((Integer) next.getValue()).intValue())) {
                if (ub == null) {
                    ub = l1Var.n();
                }
                h.C0033h u = h.u(j0.b(c2, next.getKey(), next.getValue()));
                try {
                    j0.e(u.b(), c2, next.getKey(), next.getValue());
                    l1Var.d(ub, i3, u.a());
                    it.remove();
                } catch (IOException e2) {
                    throw new RuntimeException(e2);
                }
            }
        }
        return ub;
    }

    private <UT, UB> void o0(l1<UT, UB> l1Var, T t, s1 s1Var) throws IOException {
        l1Var.t(l1Var.g(t), s1Var);
    }

    private static <T> float p(T t, long j2) {
        return p1.w(t, j2);
    }

    private a0.e q(int i2) {
        return (a0.e) this.f1415d[((i2 / 3) * 2) + 1];
    }

    private Object r(int i2) {
        return this.f1415d[(i2 / 3) * 2];
    }

    private f1 s(int i2) {
        int i3 = (i2 / 3) * 2;
        f1 f1Var = (f1) this.f1415d[i3];
        if (f1Var != null) {
            return f1Var;
        }
        f1<T> d2 = b1.a().d((Class) this.f1415d[i3 + 1]);
        this.f1415d[i3] = d2;
        return d2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private int t(T t) {
        int i2;
        int i3;
        int i4;
        int d2;
        int L;
        int i5;
        int V;
        int X;
        Unsafe unsafe = f1413b;
        int i6 = -1;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (i7 < this.f1414c.length) {
            int i0 = i0(i7);
            int Q = Q(i7);
            int h0 = h0(i0);
            if (h0 <= 17) {
                i2 = this.f1414c[i7 + 2];
                int i10 = 1048575 & i2;
                int i11 = 1 << (i2 >>> 20);
                if (i10 != i6) {
                    i9 = unsafe.getInt(t, i10);
                    i6 = i10;
                }
                i3 = i11;
            } else {
                i2 = (!this.f1422k || h0 < v.O.g() || h0 > v.b0.g()) ? 0 : this.f1414c[i7 + 2] & 1048575;
                i3 = 0;
            }
            long R = R(i0);
            int i12 = i6;
            switch (h0) {
                case 0:
                    if ((i9 & i3) == 0) {
                        break;
                    } else {
                        i4 = CodedOutputStream.i(Q, 0.0d);
                        i8 += i4;
                        break;
                    }
                case 1:
                    if ((i9 & i3) == 0) {
                        break;
                    } else {
                        i4 = CodedOutputStream.q(Q, 0.0f);
                        i8 += i4;
                        break;
                    }
                case 2:
                    if ((i9 & i3) == 0) {
                        break;
                    } else {
                        i4 = CodedOutputStream.x(Q, unsafe.getLong(t, R));
                        i8 += i4;
                        break;
                    }
                case 3:
                    if ((i9 & i3) == 0) {
                        break;
                    } else {
                        i4 = CodedOutputStream.Y(Q, unsafe.getLong(t, R));
                        i8 += i4;
                        break;
                    }
                case 4:
                    if ((i9 & i3) == 0) {
                        break;
                    } else {
                        i4 = CodedOutputStream.v(Q, unsafe.getInt(t, R));
                        i8 += i4;
                        break;
                    }
                case 5:
                    if ((i9 & i3) == 0) {
                        break;
                    } else {
                        i4 = CodedOutputStream.o(Q, 0L);
                        i8 += i4;
                        break;
                    }
                case 6:
                    if ((i9 & i3) != 0) {
                        i4 = CodedOutputStream.m(Q, 0);
                        i8 += i4;
                        break;
                    }
                    break;
                case 7:
                    if ((i9 & i3) != 0) {
                        d2 = CodedOutputStream.d(Q, true);
                        i8 += d2;
                    }
                    break;
                case 8:
                    if ((i9 & i3) != 0) {
                        Object object = unsafe.getObject(t, R);
                        d2 = object instanceof h ? CodedOutputStream.g(Q, (h) object) : CodedOutputStream.T(Q, (String) object);
                        i8 += d2;
                    }
                    break;
                case 9:
                    if ((i9 & i3) != 0) {
                        d2 = h1.o(Q, unsafe.getObject(t, R), s(i7));
                        i8 += d2;
                    }
                    break;
                case 10:
                    if ((i9 & i3) != 0) {
                        d2 = CodedOutputStream.g(Q, (h) unsafe.getObject(t, R));
                        i8 += d2;
                    }
                    break;
                case 11:
                    if ((i9 & i3) != 0) {
                        d2 = CodedOutputStream.W(Q, unsafe.getInt(t, R));
                        i8 += d2;
                    }
                    break;
                case 12:
                    if ((i9 & i3) != 0) {
                        d2 = CodedOutputStream.k(Q, unsafe.getInt(t, R));
                        i8 += d2;
                    }
                    break;
                case 13:
                    if ((i9 & i3) != 0) {
                        L = CodedOutputStream.L(Q, 0);
                        i8 += L;
                    }
                    break;
                case 14:
                    if ((i9 & i3) != 0) {
                        d2 = CodedOutputStream.N(Q, 0L);
                        i8 += d2;
                    }
                    break;
                case 15:
                    if ((i9 & i3) != 0) {
                        d2 = CodedOutputStream.P(Q, unsafe.getInt(t, R));
                        i8 += d2;
                    }
                    break;
                case 16:
                    if ((i9 & i3) != 0) {
                        d2 = CodedOutputStream.R(Q, unsafe.getLong(t, R));
                        i8 += d2;
                    }
                    break;
                case 17:
                    if ((i9 & i3) != 0) {
                        d2 = CodedOutputStream.s(Q, (q0) unsafe.getObject(t, R), s(i7));
                        i8 += d2;
                    }
                    break;
                case 18:
                    d2 = h1.h(Q, (List) unsafe.getObject(t, R), false);
                    i8 += d2;
                    break;
                case 19:
                    d2 = h1.f(Q, (List) unsafe.getObject(t, R), false);
                    i8 += d2;
                    break;
                case 20:
                    d2 = h1.m(Q, (List) unsafe.getObject(t, R), false);
                    i8 += d2;
                    break;
                case 21:
                    d2 = h1.x(Q, (List) unsafe.getObject(t, R), false);
                    i8 += d2;
                    break;
                case 22:
                    d2 = h1.k(Q, (List) unsafe.getObject(t, R), false);
                    i8 += d2;
                    break;
                case 23:
                    d2 = h1.h(Q, (List) unsafe.getObject(t, R), false);
                    i8 += d2;
                    break;
                case 24:
                    d2 = h1.f(Q, (List) unsafe.getObject(t, R), false);
                    i8 += d2;
                    break;
                case 25:
                    d2 = h1.a(Q, (List) unsafe.getObject(t, R), false);
                    i8 += d2;
                    break;
                case 26:
                    d2 = h1.u(Q, (List) unsafe.getObject(t, R));
                    i8 += d2;
                    break;
                case 27:
                    d2 = h1.p(Q, (List) unsafe.getObject(t, R), s(i7));
                    i8 += d2;
                    break;
                case 28:
                    d2 = h1.c(Q, (List) unsafe.getObject(t, R));
                    i8 += d2;
                    break;
                case 29:
                    d2 = h1.v(Q, (List) unsafe.getObject(t, R), false);
                    i8 += d2;
                    break;
                case 30:
                    d2 = h1.d(Q, (List) unsafe.getObject(t, R), false);
                    i8 += d2;
                    break;
                case 31:
                    d2 = h1.f(Q, (List) unsafe.getObject(t, R), false);
                    i8 += d2;
                    break;
                case 32:
                    d2 = h1.h(Q, (List) unsafe.getObject(t, R), false);
                    i8 += d2;
                    break;
                case 33:
                    d2 = h1.q(Q, (List) unsafe.getObject(t, R), false);
                    i8 += d2;
                    break;
                case 34:
                    d2 = h1.s(Q, (List) unsafe.getObject(t, R), false);
                    i8 += d2;
                    break;
                case 35:
                    i5 = h1.i((List) unsafe.getObject(t, R));
                    if (i5 > 0) {
                        if (this.f1422k) {
                            unsafe.putInt(t, i2, i5);
                        }
                        V = CodedOutputStream.V(Q);
                        X = CodedOutputStream.X(i5);
                        L = V + X + i5;
                        i8 += L;
                    }
                    break;
                case 36:
                    i5 = h1.g((List) unsafe.getObject(t, R));
                    if (i5 > 0) {
                        if (this.f1422k) {
                            unsafe.putInt(t, i2, i5);
                        }
                        V = CodedOutputStream.V(Q);
                        X = CodedOutputStream.X(i5);
                        L = V + X + i5;
                        i8 += L;
                    }
                    break;
                case 37:
                    i5 = h1.n((List) unsafe.getObject(t, R));
                    if (i5 > 0) {
                        if (this.f1422k) {
                            unsafe.putInt(t, i2, i5);
                        }
                        V = CodedOutputStream.V(Q);
                        X = CodedOutputStream.X(i5);
                        L = V + X + i5;
                        i8 += L;
                    }
                    break;
                case 38:
                    i5 = h1.y((List) unsafe.getObject(t, R));
                    if (i5 > 0) {
                        if (this.f1422k) {
                            unsafe.putInt(t, i2, i5);
                        }
                        V = CodedOutputStream.V(Q);
                        X = CodedOutputStream.X(i5);
                        L = V + X + i5;
                        i8 += L;
                    }
                    break;
                case 39:
                    i5 = h1.l((List) unsafe.getObject(t, R));
                    if (i5 > 0) {
                        if (this.f1422k) {
                            unsafe.putInt(t, i2, i5);
                        }
                        V = CodedOutputStream.V(Q);
                        X = CodedOutputStream.X(i5);
                        L = V + X + i5;
                        i8 += L;
                    }
                    break;
                case 40:
                    i5 = h1.i((List) unsafe.getObject(t, R));
                    if (i5 > 0) {
                        if (this.f1422k) {
                            unsafe.putInt(t, i2, i5);
                        }
                        V = CodedOutputStream.V(Q);
                        X = CodedOutputStream.X(i5);
                        L = V + X + i5;
                        i8 += L;
                    }
                    break;
                case 41:
                    i5 = h1.g((List) unsafe.getObject(t, R));
                    if (i5 > 0) {
                        if (this.f1422k) {
                            unsafe.putInt(t, i2, i5);
                        }
                        V = CodedOutputStream.V(Q);
                        X = CodedOutputStream.X(i5);
                        L = V + X + i5;
                        i8 += L;
                    }
                    break;
                case 42:
                    i5 = h1.b((List) unsafe.getObject(t, R));
                    if (i5 > 0) {
                        if (this.f1422k) {
                            unsafe.putInt(t, i2, i5);
                        }
                        V = CodedOutputStream.V(Q);
                        X = CodedOutputStream.X(i5);
                        L = V + X + i5;
                        i8 += L;
                    }
                    break;
                case 43:
                    i5 = h1.w((List) unsafe.getObject(t, R));
                    if (i5 > 0) {
                        if (this.f1422k) {
                            unsafe.putInt(t, i2, i5);
                        }
                        V = CodedOutputStream.V(Q);
                        X = CodedOutputStream.X(i5);
                        L = V + X + i5;
                        i8 += L;
                    }
                    break;
                case 44:
                    i5 = h1.e((List) unsafe.getObject(t, R));
                    if (i5 > 0) {
                        if (this.f1422k) {
                            unsafe.putInt(t, i2, i5);
                        }
                        V = CodedOutputStream.V(Q);
                        X = CodedOutputStream.X(i5);
                        L = V + X + i5;
                        i8 += L;
                    }
                    break;
                case 45:
                    i5 = h1.g((List) unsafe.getObject(t, R));
                    if (i5 > 0) {
                        if (this.f1422k) {
                            unsafe.putInt(t, i2, i5);
                        }
                        V = CodedOutputStream.V(Q);
                        X = CodedOutputStream.X(i5);
                        L = V + X + i5;
                        i8 += L;
                    }
                    break;
                case 46:
                    i5 = h1.i((List) unsafe.getObject(t, R));
                    if (i5 > 0) {
                        if (this.f1422k) {
                            unsafe.putInt(t, i2, i5);
                        }
                        V = CodedOutputStream.V(Q);
                        X = CodedOutputStream.X(i5);
                        L = V + X + i5;
                        i8 += L;
                    }
                    break;
                case 47:
                    i5 = h1.r((List) unsafe.getObject(t, R));
                    if (i5 > 0) {
                        if (this.f1422k) {
                            unsafe.putInt(t, i2, i5);
                        }
                        V = CodedOutputStream.V(Q);
                        X = CodedOutputStream.X(i5);
                        L = V + X + i5;
                        i8 += L;
                    }
                    break;
                case 48:
                    i5 = h1.t((List) unsafe.getObject(t, R));
                    if (i5 > 0) {
                        if (this.f1422k) {
                            unsafe.putInt(t, i2, i5);
                        }
                        V = CodedOutputStream.V(Q);
                        X = CodedOutputStream.X(i5);
                        L = V + X + i5;
                        i8 += L;
                    }
                    break;
                case 49:
                    d2 = h1.j(Q, (List) unsafe.getObject(t, R), s(i7));
                    i8 += d2;
                    break;
                case 50:
                    d2 = this.s.f(Q, unsafe.getObject(t, R), r(i7));
                    i8 += d2;
                    break;
                case 51:
                    if (E(t, Q, i7)) {
                        d2 = CodedOutputStream.i(Q, 0.0d);
                        i8 += d2;
                    }
                    break;
                case 52:
                    if (E(t, Q, i7)) {
                        d2 = CodedOutputStream.q(Q, 0.0f);
                        i8 += d2;
                    }
                    break;
                case 53:
                    if (E(t, Q, i7)) {
                        d2 = CodedOutputStream.x(Q, W(t, R));
                        i8 += d2;
                    }
                    break;
                case 54:
                    if (E(t, Q, i7)) {
                        d2 = CodedOutputStream.Y(Q, W(t, R));
                        i8 += d2;
                    }
                    break;
                case 55:
                    if (E(t, Q, i7)) {
                        d2 = CodedOutputStream.v(Q, V(t, R));
                        i8 += d2;
                    }
                    break;
                case 56:
                    if (E(t, Q, i7)) {
                        d2 = CodedOutputStream.o(Q, 0L);
                        i8 += d2;
                    }
                    break;
                case 57:
                    if (E(t, Q, i7)) {
                        L = CodedOutputStream.m(Q, 0);
                        i8 += L;
                    }
                    break;
                case 58:
                    if (E(t, Q, i7)) {
                        d2 = CodedOutputStream.d(Q, true);
                        i8 += d2;
                    }
                    break;
                case 59:
                    if (E(t, Q, i7)) {
                        Object object2 = unsafe.getObject(t, R);
                        d2 = object2 instanceof h ? CodedOutputStream.g(Q, (h) object2) : CodedOutputStream.T(Q, (String) object2);
                        i8 += d2;
                    }
                    break;
                case 60:
                    if (E(t, Q, i7)) {
                        d2 = h1.o(Q, unsafe.getObject(t, R), s(i7));
                        i8 += d2;
                    }
                    break;
                case 61:
                    if (E(t, Q, i7)) {
                        d2 = CodedOutputStream.g(Q, (h) unsafe.getObject(t, R));
                        i8 += d2;
                    }
                    break;
                case 62:
                    if (E(t, Q, i7)) {
                        d2 = CodedOutputStream.W(Q, V(t, R));
                        i8 += d2;
                    }
                    break;
                case 63:
                    if (E(t, Q, i7)) {
                        d2 = CodedOutputStream.k(Q, V(t, R));
                        i8 += d2;
                    }
                    break;
                case 64:
                    if (E(t, Q, i7)) {
                        L = CodedOutputStream.L(Q, 0);
                        i8 += L;
                    }
                    break;
                case 65:
                    if (E(t, Q, i7)) {
                        d2 = CodedOutputStream.N(Q, 0L);
                        i8 += d2;
                    }
                    break;
                case 66:
                    if (E(t, Q, i7)) {
                        d2 = CodedOutputStream.P(Q, V(t, R));
                        i8 += d2;
                    }
                    break;
                case 67:
                    if (E(t, Q, i7)) {
                        d2 = CodedOutputStream.R(Q, W(t, R));
                        i8 += d2;
                    }
                    break;
                case 68:
                    if (E(t, Q, i7)) {
                        d2 = CodedOutputStream.s(Q, (q0) unsafe.getObject(t, R), s(i7));
                        i8 += d2;
                    }
                    break;
            }
            i7 += 3;
            i6 = i12;
        }
        int v = i8 + v(this.q, t);
        return this.f1419h ? v + this.r.c(t).l() : v;
    }

    private int u(T t) {
        int i2;
        int i3;
        int V;
        int X;
        Unsafe unsafe = f1413b;
        int i4 = 0;
        for (int i5 = 0; i5 < this.f1414c.length; i5 += 3) {
            int i0 = i0(i5);
            int h0 = h0(i0);
            int Q = Q(i5);
            long R = R(i0);
            int i6 = (h0 < v.O.g() || h0 > v.b0.g()) ? 0 : this.f1414c[i5 + 2] & 1048575;
            switch (h0) {
                case 0:
                    if (y(t, i5)) {
                        i2 = CodedOutputStream.i(Q, 0.0d);
                        i4 += i2;
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (y(t, i5)) {
                        i2 = CodedOutputStream.q(Q, 0.0f);
                        i4 += i2;
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (y(t, i5)) {
                        i2 = CodedOutputStream.x(Q, p1.y(t, R));
                        i4 += i2;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (y(t, i5)) {
                        i2 = CodedOutputStream.Y(Q, p1.y(t, R));
                        i4 += i2;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (y(t, i5)) {
                        i2 = CodedOutputStream.v(Q, p1.x(t, R));
                        i4 += i2;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (y(t, i5)) {
                        i2 = CodedOutputStream.o(Q, 0L);
                        i4 += i2;
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (y(t, i5)) {
                        i2 = CodedOutputStream.m(Q, 0);
                        i4 += i2;
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (y(t, i5)) {
                        i2 = CodedOutputStream.d(Q, true);
                        i4 += i2;
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (y(t, i5)) {
                        Object A = p1.A(t, R);
                        i2 = A instanceof h ? CodedOutputStream.g(Q, (h) A) : CodedOutputStream.T(Q, (String) A);
                        i4 += i2;
                        break;
                    } else {
                        break;
                    }
                case 9:
                    if (y(t, i5)) {
                        i2 = h1.o(Q, p1.A(t, R), s(i5));
                        i4 += i2;
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (y(t, i5)) {
                        i2 = CodedOutputStream.g(Q, (h) p1.A(t, R));
                        i4 += i2;
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (y(t, i5)) {
                        i2 = CodedOutputStream.W(Q, p1.x(t, R));
                        i4 += i2;
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (y(t, i5)) {
                        i2 = CodedOutputStream.k(Q, p1.x(t, R));
                        i4 += i2;
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (y(t, i5)) {
                        i2 = CodedOutputStream.L(Q, 0);
                        i4 += i2;
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (y(t, i5)) {
                        i2 = CodedOutputStream.N(Q, 0L);
                        i4 += i2;
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (y(t, i5)) {
                        i2 = CodedOutputStream.P(Q, p1.x(t, R));
                        i4 += i2;
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (y(t, i5)) {
                        i2 = CodedOutputStream.R(Q, p1.y(t, R));
                        i4 += i2;
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if (y(t, i5)) {
                        i2 = CodedOutputStream.s(Q, (q0) p1.A(t, R), s(i5));
                        i4 += i2;
                        break;
                    } else {
                        break;
                    }
                case 18:
                    i2 = h1.h(Q, G(t, R), false);
                    i4 += i2;
                    break;
                case 19:
                    i2 = h1.f(Q, G(t, R), false);
                    i4 += i2;
                    break;
                case 20:
                    i2 = h1.m(Q, G(t, R), false);
                    i4 += i2;
                    break;
                case 21:
                    i2 = h1.x(Q, G(t, R), false);
                    i4 += i2;
                    break;
                case 22:
                    i2 = h1.k(Q, G(t, R), false);
                    i4 += i2;
                    break;
                case 23:
                    i2 = h1.h(Q, G(t, R), false);
                    i4 += i2;
                    break;
                case 24:
                    i2 = h1.f(Q, G(t, R), false);
                    i4 += i2;
                    break;
                case 25:
                    i2 = h1.a(Q, G(t, R), false);
                    i4 += i2;
                    break;
                case 26:
                    i2 = h1.u(Q, G(t, R));
                    i4 += i2;
                    break;
                case 27:
                    i2 = h1.p(Q, G(t, R), s(i5));
                    i4 += i2;
                    break;
                case 28:
                    i2 = h1.c(Q, G(t, R));
                    i4 += i2;
                    break;
                case 29:
                    i2 = h1.v(Q, G(t, R), false);
                    i4 += i2;
                    break;
                case 30:
                    i2 = h1.d(Q, G(t, R), false);
                    i4 += i2;
                    break;
                case 31:
                    i2 = h1.f(Q, G(t, R), false);
                    i4 += i2;
                    break;
                case 32:
                    i2 = h1.h(Q, G(t, R), false);
                    i4 += i2;
                    break;
                case 33:
                    i2 = h1.q(Q, G(t, R), false);
                    i4 += i2;
                    break;
                case 34:
                    i2 = h1.s(Q, G(t, R), false);
                    i4 += i2;
                    break;
                case 35:
                    i3 = h1.i((List) unsafe.getObject(t, R));
                    if (i3 <= 0) {
                        break;
                    } else {
                        if (this.f1422k) {
                            unsafe.putInt(t, i6, i3);
                        }
                        V = CodedOutputStream.V(Q);
                        X = CodedOutputStream.X(i3);
                        i2 = V + X + i3;
                        i4 += i2;
                        break;
                    }
                case 36:
                    i3 = h1.g((List) unsafe.getObject(t, R));
                    if (i3 <= 0) {
                        break;
                    } else {
                        if (this.f1422k) {
                            unsafe.putInt(t, i6, i3);
                        }
                        V = CodedOutputStream.V(Q);
                        X = CodedOutputStream.X(i3);
                        i2 = V + X + i3;
                        i4 += i2;
                        break;
                    }
                case 37:
                    i3 = h1.n((List) unsafe.getObject(t, R));
                    if (i3 <= 0) {
                        break;
                    } else {
                        if (this.f1422k) {
                            unsafe.putInt(t, i6, i3);
                        }
                        V = CodedOutputStream.V(Q);
                        X = CodedOutputStream.X(i3);
                        i2 = V + X + i3;
                        i4 += i2;
                        break;
                    }
                case 38:
                    i3 = h1.y((List) unsafe.getObject(t, R));
                    if (i3 <= 0) {
                        break;
                    } else {
                        if (this.f1422k) {
                            unsafe.putInt(t, i6, i3);
                        }
                        V = CodedOutputStream.V(Q);
                        X = CodedOutputStream.X(i3);
                        i2 = V + X + i3;
                        i4 += i2;
                        break;
                    }
                case 39:
                    i3 = h1.l((List) unsafe.getObject(t, R));
                    if (i3 <= 0) {
                        break;
                    } else {
                        if (this.f1422k) {
                            unsafe.putInt(t, i6, i3);
                        }
                        V = CodedOutputStream.V(Q);
                        X = CodedOutputStream.X(i3);
                        i2 = V + X + i3;
                        i4 += i2;
                        break;
                    }
                case 40:
                    i3 = h1.i((List) unsafe.getObject(t, R));
                    if (i3 <= 0) {
                        break;
                    } else {
                        if (this.f1422k) {
                            unsafe.putInt(t, i6, i3);
                        }
                        V = CodedOutputStream.V(Q);
                        X = CodedOutputStream.X(i3);
                        i2 = V + X + i3;
                        i4 += i2;
                        break;
                    }
                case 41:
                    i3 = h1.g((List) unsafe.getObject(t, R));
                    if (i3 <= 0) {
                        break;
                    } else {
                        if (this.f1422k) {
                            unsafe.putInt(t, i6, i3);
                        }
                        V = CodedOutputStream.V(Q);
                        X = CodedOutputStream.X(i3);
                        i2 = V + X + i3;
                        i4 += i2;
                        break;
                    }
                case 42:
                    i3 = h1.b((List) unsafe.getObject(t, R));
                    if (i3 <= 0) {
                        break;
                    } else {
                        if (this.f1422k) {
                            unsafe.putInt(t, i6, i3);
                        }
                        V = CodedOutputStream.V(Q);
                        X = CodedOutputStream.X(i3);
                        i2 = V + X + i3;
                        i4 += i2;
                        break;
                    }
                case 43:
                    i3 = h1.w((List) unsafe.getObject(t, R));
                    if (i3 <= 0) {
                        break;
                    } else {
                        if (this.f1422k) {
                            unsafe.putInt(t, i6, i3);
                        }
                        V = CodedOutputStream.V(Q);
                        X = CodedOutputStream.X(i3);
                        i2 = V + X + i3;
                        i4 += i2;
                        break;
                    }
                case 44:
                    i3 = h1.e((List) unsafe.getObject(t, R));
                    if (i3 <= 0) {
                        break;
                    } else {
                        if (this.f1422k) {
                            unsafe.putInt(t, i6, i3);
                        }
                        V = CodedOutputStream.V(Q);
                        X = CodedOutputStream.X(i3);
                        i2 = V + X + i3;
                        i4 += i2;
                        break;
                    }
                case 45:
                    i3 = h1.g((List) unsafe.getObject(t, R));
                    if (i3 <= 0) {
                        break;
                    } else {
                        if (this.f1422k) {
                            unsafe.putInt(t, i6, i3);
                        }
                        V = CodedOutputStream.V(Q);
                        X = CodedOutputStream.X(i3);
                        i2 = V + X + i3;
                        i4 += i2;
                        break;
                    }
                case 46:
                    i3 = h1.i((List) unsafe.getObject(t, R));
                    if (i3 <= 0) {
                        break;
                    } else {
                        if (this.f1422k) {
                            unsafe.putInt(t, i6, i3);
                        }
                        V = CodedOutputStream.V(Q);
                        X = CodedOutputStream.X(i3);
                        i2 = V + X + i3;
                        i4 += i2;
                        break;
                    }
                case 47:
                    i3 = h1.r((List) unsafe.getObject(t, R));
                    if (i3 <= 0) {
                        break;
                    } else {
                        if (this.f1422k) {
                            unsafe.putInt(t, i6, i3);
                        }
                        V = CodedOutputStream.V(Q);
                        X = CodedOutputStream.X(i3);
                        i2 = V + X + i3;
                        i4 += i2;
                        break;
                    }
                case 48:
                    i3 = h1.t((List) unsafe.getObject(t, R));
                    if (i3 <= 0) {
                        break;
                    } else {
                        if (this.f1422k) {
                            unsafe.putInt(t, i6, i3);
                        }
                        V = CodedOutputStream.V(Q);
                        X = CodedOutputStream.X(i3);
                        i2 = V + X + i3;
                        i4 += i2;
                        break;
                    }
                case 49:
                    i2 = h1.j(Q, G(t, R), s(i5));
                    i4 += i2;
                    break;
                case 50:
                    i2 = this.s.f(Q, p1.A(t, R), r(i5));
                    i4 += i2;
                    break;
                case 51:
                    if (E(t, Q, i5)) {
                        i2 = CodedOutputStream.i(Q, 0.0d);
                        i4 += i2;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (E(t, Q, i5)) {
                        i2 = CodedOutputStream.q(Q, 0.0f);
                        i4 += i2;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (E(t, Q, i5)) {
                        i2 = CodedOutputStream.x(Q, W(t, R));
                        i4 += i2;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (E(t, Q, i5)) {
                        i2 = CodedOutputStream.Y(Q, W(t, R));
                        i4 += i2;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (E(t, Q, i5)) {
                        i2 = CodedOutputStream.v(Q, V(t, R));
                        i4 += i2;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (E(t, Q, i5)) {
                        i2 = CodedOutputStream.o(Q, 0L);
                        i4 += i2;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (E(t, Q, i5)) {
                        i2 = CodedOutputStream.m(Q, 0);
                        i4 += i2;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (E(t, Q, i5)) {
                        i2 = CodedOutputStream.d(Q, true);
                        i4 += i2;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (E(t, Q, i5)) {
                        Object A2 = p1.A(t, R);
                        i2 = A2 instanceof h ? CodedOutputStream.g(Q, (h) A2) : CodedOutputStream.T(Q, (String) A2);
                        i4 += i2;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (E(t, Q, i5)) {
                        i2 = h1.o(Q, p1.A(t, R), s(i5));
                        i4 += i2;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (E(t, Q, i5)) {
                        i2 = CodedOutputStream.g(Q, (h) p1.A(t, R));
                        i4 += i2;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (E(t, Q, i5)) {
                        i2 = CodedOutputStream.W(Q, V(t, R));
                        i4 += i2;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (E(t, Q, i5)) {
                        i2 = CodedOutputStream.k(Q, V(t, R));
                        i4 += i2;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (E(t, Q, i5)) {
                        i2 = CodedOutputStream.L(Q, 0);
                        i4 += i2;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (E(t, Q, i5)) {
                        i2 = CodedOutputStream.N(Q, 0L);
                        i4 += i2;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (E(t, Q, i5)) {
                        i2 = CodedOutputStream.P(Q, V(t, R));
                        i4 += i2;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (E(t, Q, i5)) {
                        i2 = CodedOutputStream.R(Q, W(t, R));
                        i4 += i2;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (E(t, Q, i5)) {
                        i2 = CodedOutputStream.s(Q, (q0) p1.A(t, R), s(i5));
                        i4 += i2;
                        break;
                    } else {
                        break;
                    }
            }
        }
        return i4 + v(this.q, t);
    }

    private <UT, UB> int v(l1<UT, UB> l1Var, T t) {
        return l1Var.h(l1Var.g(t));
    }

    private static <T> int w(T t, long j2) {
        return p1.x(t, j2);
    }

    private static boolean x(int i2) {
        return (i2 & 536870912) != 0;
    }

    private boolean y(T t, int i2) {
        if (!this.f1421j) {
            int Y = Y(i2);
            return (p1.x(t, (long) (Y & 1048575)) & (1 << (Y >>> 20))) != 0;
        }
        int i0 = i0(i2);
        long R = R(i0);
        switch (h0(i0)) {
            case 0:
                return p1.v(t, R) != 0.0d;
            case 1:
                return p1.w(t, R) != 0.0f;
            case 2:
                return p1.y(t, R) != 0;
            case 3:
                return p1.y(t, R) != 0;
            case 4:
                return p1.x(t, R) != 0;
            case 5:
                return p1.y(t, R) != 0;
            case 6:
                return p1.x(t, R) != 0;
            case 7:
                return p1.p(t, R);
            case 8:
                Object A = p1.A(t, R);
                if (A instanceof String) {
                    return !((String) A).isEmpty();
                }
                if (A instanceof h) {
                    return !h.f1298f.equals(A);
                }
                throw new IllegalArgumentException();
            case 9:
                return p1.A(t, R) != null;
            case 10:
                return !h.f1298f.equals(p1.A(t, R));
            case 11:
                return p1.x(t, R) != 0;
            case 12:
                return p1.x(t, R) != 0;
            case 13:
                return p1.x(t, R) != 0;
            case 14:
                return p1.y(t, R) != 0;
            case 15:
                return p1.x(t, R) != 0;
            case 16:
                return p1.y(t, R) != 0;
            case 17:
                return p1.A(t, R) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private boolean z(T t, int i2, int i3, int i4) {
        return this.f1421j ? y(t, i2) : (i3 & i4) != 0;
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public void a(T t, T t2) {
        t2.getClass();
        for (int i2 = 0; i2 < this.f1414c.length; i2 += 3) {
            M(t, t2, i2);
        }
        if (this.f1421j) {
            return;
        }
        h1.G(this.q, t, t2);
        if (this.f1419h) {
            h1.E(this.r, t, t2);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public boolean b(T t, T t2) {
        int length = this.f1414c.length;
        for (int i2 = 0; i2 < length; i2 += 3) {
            if (!m(t, t2, i2)) {
                return false;
            }
        }
        if (!this.q.g(t).equals(this.q.g(t2))) {
            return false;
        }
        if (this.f1419h) {
            return this.r.c(t).equals(this.r.c(t2));
        }
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public T c() {
        return (T) this.o.a(this.f1418g);
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public int d(T t) {
        int i2;
        int f2;
        int length = this.f1414c.length;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4 += 3) {
            int i0 = i0(i4);
            int Q = Q(i4);
            long R = R(i0);
            int i5 = 37;
            switch (h0(i0)) {
                case 0:
                    i2 = i3 * 53;
                    f2 = a0.f(Double.doubleToLongBits(p1.v(t, R)));
                    i3 = i2 + f2;
                    break;
                case 1:
                    i2 = i3 * 53;
                    f2 = Float.floatToIntBits(p1.w(t, R));
                    i3 = i2 + f2;
                    break;
                case 2:
                    i2 = i3 * 53;
                    f2 = a0.f(p1.y(t, R));
                    i3 = i2 + f2;
                    break;
                case 3:
                    i2 = i3 * 53;
                    f2 = a0.f(p1.y(t, R));
                    i3 = i2 + f2;
                    break;
                case 4:
                    i2 = i3 * 53;
                    f2 = p1.x(t, R);
                    i3 = i2 + f2;
                    break;
                case 5:
                    i2 = i3 * 53;
                    f2 = a0.f(p1.y(t, R));
                    i3 = i2 + f2;
                    break;
                case 6:
                    i2 = i3 * 53;
                    f2 = p1.x(t, R);
                    i3 = i2 + f2;
                    break;
                case 7:
                    i2 = i3 * 53;
                    f2 = a0.c(p1.p(t, R));
                    i3 = i2 + f2;
                    break;
                case 8:
                    i2 = i3 * 53;
                    f2 = ((String) p1.A(t, R)).hashCode();
                    i3 = i2 + f2;
                    break;
                case 9:
                    Object A = p1.A(t, R);
                    if (A != null) {
                        i5 = A.hashCode();
                    }
                    i3 = (i3 * 53) + i5;
                    break;
                case 10:
                    i2 = i3 * 53;
                    f2 = p1.A(t, R).hashCode();
                    i3 = i2 + f2;
                    break;
                case 11:
                    i2 = i3 * 53;
                    f2 = p1.x(t, R);
                    i3 = i2 + f2;
                    break;
                case 12:
                    i2 = i3 * 53;
                    f2 = p1.x(t, R);
                    i3 = i2 + f2;
                    break;
                case 13:
                    i2 = i3 * 53;
                    f2 = p1.x(t, R);
                    i3 = i2 + f2;
                    break;
                case 14:
                    i2 = i3 * 53;
                    f2 = a0.f(p1.y(t, R));
                    i3 = i2 + f2;
                    break;
                case 15:
                    i2 = i3 * 53;
                    f2 = p1.x(t, R);
                    i3 = i2 + f2;
                    break;
                case 16:
                    i2 = i3 * 53;
                    f2 = a0.f(p1.y(t, R));
                    i3 = i2 + f2;
                    break;
                case 17:
                    Object A2 = p1.A(t, R);
                    if (A2 != null) {
                        i5 = A2.hashCode();
                    }
                    i3 = (i3 * 53) + i5;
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
                    f2 = p1.A(t, R).hashCode();
                    i3 = i2 + f2;
                    break;
                case 50:
                    i2 = i3 * 53;
                    f2 = p1.A(t, R).hashCode();
                    i3 = i2 + f2;
                    break;
                case 51:
                    if (E(t, Q, i4)) {
                        i2 = i3 * 53;
                        f2 = a0.f(Double.doubleToLongBits(T(t, R)));
                        i3 = i2 + f2;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (E(t, Q, i4)) {
                        i2 = i3 * 53;
                        f2 = Float.floatToIntBits(U(t, R));
                        i3 = i2 + f2;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (E(t, Q, i4)) {
                        i2 = i3 * 53;
                        f2 = a0.f(W(t, R));
                        i3 = i2 + f2;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (E(t, Q, i4)) {
                        i2 = i3 * 53;
                        f2 = a0.f(W(t, R));
                        i3 = i2 + f2;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (E(t, Q, i4)) {
                        i2 = i3 * 53;
                        f2 = V(t, R);
                        i3 = i2 + f2;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (E(t, Q, i4)) {
                        i2 = i3 * 53;
                        f2 = a0.f(W(t, R));
                        i3 = i2 + f2;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (E(t, Q, i4)) {
                        i2 = i3 * 53;
                        f2 = V(t, R);
                        i3 = i2 + f2;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (E(t, Q, i4)) {
                        i2 = i3 * 53;
                        f2 = a0.c(S(t, R));
                        i3 = i2 + f2;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (E(t, Q, i4)) {
                        i2 = i3 * 53;
                        f2 = ((String) p1.A(t, R)).hashCode();
                        i3 = i2 + f2;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (E(t, Q, i4)) {
                        i2 = i3 * 53;
                        f2 = p1.A(t, R).hashCode();
                        i3 = i2 + f2;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (E(t, Q, i4)) {
                        i2 = i3 * 53;
                        f2 = p1.A(t, R).hashCode();
                        i3 = i2 + f2;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (E(t, Q, i4)) {
                        i2 = i3 * 53;
                        f2 = V(t, R);
                        i3 = i2 + f2;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (E(t, Q, i4)) {
                        i2 = i3 * 53;
                        f2 = V(t, R);
                        i3 = i2 + f2;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (E(t, Q, i4)) {
                        i2 = i3 * 53;
                        f2 = V(t, R);
                        i3 = i2 + f2;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (E(t, Q, i4)) {
                        i2 = i3 * 53;
                        f2 = a0.f(W(t, R));
                        i3 = i2 + f2;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (E(t, Q, i4)) {
                        i2 = i3 * 53;
                        f2 = V(t, R);
                        i3 = i2 + f2;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (E(t, Q, i4)) {
                        i2 = i3 * 53;
                        f2 = a0.f(W(t, R));
                        i3 = i2 + f2;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (E(t, Q, i4)) {
                        i2 = i3 * 53;
                        f2 = p1.A(t, R).hashCode();
                        i3 = i2 + f2;
                        break;
                    } else {
                        break;
                    }
            }
        }
        int hashCode = (i3 * 53) + this.q.g(t).hashCode();
        return this.f1419h ? (hashCode * 53) + this.r.c(t).hashCode() : hashCode;
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public void e(T t, e1 e1Var, p pVar) throws IOException {
        pVar.getClass();
        I(this.q, this.r, t, e1Var, pVar);
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public void f(T t) {
        int i2;
        int i3 = this.m;
        while (true) {
            i2 = this.n;
            if (i3 >= i2) {
                break;
            }
            long R = R(i0(this.l[i3]));
            Object A = p1.A(t, R);
            if (A != null) {
                p1.O(t, R, this.s.b(A));
            }
            i3++;
        }
        int length = this.l.length;
        while (i2 < length) {
            this.p.c(t, this.l[i2]);
            i2++;
        }
        this.q.j(t);
        if (this.f1419h) {
            this.r.f(t);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public final boolean g(T t) {
        int i2;
        int i3 = -1;
        int i4 = 0;
        for (int i5 = 0; i5 < this.m; i5++) {
            int i6 = this.l[i5];
            int Q = Q(i6);
            int i0 = i0(i6);
            if (this.f1421j) {
                i2 = 0;
            } else {
                int i7 = this.f1414c[i6 + 2];
                int i8 = 1048575 & i7;
                i2 = 1 << (i7 >>> 20);
                if (i8 != i3) {
                    i4 = f1413b.getInt(t, i8);
                    i3 = i8;
                }
            }
            if (F(i0) && !z(t, i6, i4, i2)) {
                return false;
            }
            int h0 = h0(i0);
            if (h0 != 9 && h0 != 17) {
                if (h0 != 27) {
                    if (h0 == 60 || h0 == 68) {
                        if (E(t, Q, i6) && !A(t, i0, s(i6))) {
                            return false;
                        }
                    } else if (h0 != 49) {
                        if (h0 == 50 && !C(t, i0, i6)) {
                            return false;
                        }
                    }
                }
                if (!B(t, i0, i6)) {
                    return false;
                }
            } else if (z(t, i6, i4, i2) && !A(t, i0, s(i6))) {
                return false;
            }
        }
        return !this.f1419h || this.r.c(t).p();
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public void h(T t, s1 s1Var) throws IOException {
        if (s1Var.i() == s1.a.DESCENDING) {
            l0(t, s1Var);
        } else if (this.f1421j) {
            k0(t, s1Var);
        } else {
            j0(t, s1Var);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.f1
    public int i(T t) {
        return this.f1421j ? u(t) : t(t);
    }
}
