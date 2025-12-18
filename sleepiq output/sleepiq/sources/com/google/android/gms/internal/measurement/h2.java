package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzey;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes2.dex */
final class h2<T extends zzey<T>> {
    private static final h2 a = new h2(true);

    /* renamed from: b, reason: collision with root package name */
    final u3<T, Object> f17168b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f17169c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f17170d;

    private h2() {
        this.f17168b = u3.b(16);
    }

    public static int a(zzey<?> zzeyVar, Object obj) {
        zzim b2 = zzeyVar.b();
        int a2 = zzeyVar.a();
        if (!zzeyVar.d()) {
            return b(b2, a2, obj);
        }
        int i2 = 0;
        if (zzeyVar.e()) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                i2 += i(b2, it.next());
            }
            return zzen.g0(a2) + i2 + zzen.D0(i2);
        }
        Iterator it2 = ((List) obj).iterator();
        while (it2.hasNext()) {
            i2 += b(b2, a2, it2.next());
        }
        return i2;
    }

    static int b(zzim zzimVar, int i2, Object obj) {
        int g0 = zzen.g0(i2);
        if (zzimVar == zzim.o) {
            zzff.g((zzgo) obj);
            g0 <<= 1;
        }
        return g0 + i(zzimVar, obj);
    }

    public static <T extends zzey<T>> h2<T> c() {
        return a;
    }

    private final Object d(T t) {
        Object obj = this.f17168b.get(t);
        if (!(obj instanceof zzfp)) {
            return obj;
        }
        return zzfp.e();
    }

    private static Object e(Object obj) {
        if (obj instanceof zzgt) {
            return ((zzgt) obj).clone();
        }
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001c, code lost:
    
        if ((r3 instanceof com.google.android.gms.internal.measurement.zzfp) == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0025, code lost:
    
        if ((r3 instanceof com.google.android.gms.internal.measurement.zzfi) == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x002e, code lost:
    
        if ((r3 instanceof byte[]) == false) goto L4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void g(com.google.android.gms.internal.measurement.zzim r2, java.lang.Object r3) {
        /*
            com.google.android.gms.internal.measurement.zzff.d(r3)
            int[] r0 = com.google.android.gms.internal.measurement.g2.a
            com.google.android.gms.internal.measurement.zzip r2 = r2.g()
            int r2 = r2.ordinal()
            r2 = r0[r2]
            r0 = 1
            r1 = 0
            switch(r2) {
                case 1: goto L40;
                case 2: goto L3d;
                case 3: goto L3a;
                case 4: goto L37;
                case 5: goto L34;
                case 6: goto L31;
                case 7: goto L28;
                case 8: goto L1f;
                case 9: goto L16;
                default: goto L14;
            }
        L14:
            r0 = 0
            goto L42
        L16:
            boolean r2 = r3 instanceof com.google.android.gms.internal.measurement.zzgo
            if (r2 != 0) goto L42
            boolean r2 = r3 instanceof com.google.android.gms.internal.measurement.zzfp
            if (r2 == 0) goto L14
            goto L42
        L1f:
            boolean r2 = r3 instanceof java.lang.Integer
            if (r2 != 0) goto L42
            boolean r2 = r3 instanceof com.google.android.gms.internal.measurement.zzfi
            if (r2 == 0) goto L14
            goto L42
        L28:
            boolean r2 = r3 instanceof com.google.android.gms.internal.measurement.zzdu
            if (r2 != 0) goto L42
            boolean r2 = r3 instanceof byte[]
            if (r2 == 0) goto L14
            goto L42
        L31:
            boolean r0 = r3 instanceof java.lang.String
            goto L42
        L34:
            boolean r0 = r3 instanceof java.lang.Boolean
            goto L42
        L37:
            boolean r0 = r3 instanceof java.lang.Double
            goto L42
        L3a:
            boolean r0 = r3 instanceof java.lang.Float
            goto L42
        L3d:
            boolean r0 = r3 instanceof java.lang.Long
            goto L42
        L40:
            boolean r0 = r3 instanceof java.lang.Integer
        L42:
            if (r0 == 0) goto L45
            return
        L45:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Wrong object type used with protocol message reflection."
            r2.<init>(r3)
            goto L4e
        L4d:
            throw r2
        L4e:
            goto L4d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.h2.g(com.google.android.gms.internal.measurement.zzim, java.lang.Object):void");
    }

    private static <T extends zzey<T>> boolean h(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        if (key.c() == zzip.MESSAGE) {
            if (key.d()) {
                Iterator it = ((List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (!((zzgo) it.next()).b()) {
                        return false;
                    }
                }
            } else {
                Object value = entry.getValue();
                if (!(value instanceof zzgo)) {
                    if (value instanceof zzfp) {
                        return true;
                    }
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
                if (!((zzgo) value).b()) {
                    return false;
                }
            }
        }
        return true;
    }

    private static int i(zzim zzimVar, Object obj) {
        switch (g2.f17155b[zzimVar.ordinal()]) {
            case 1:
                return zzen.z(((Double) obj).doubleValue());
            case 2:
                return zzen.A(((Float) obj).floatValue());
            case 3:
                return zzen.d0(((Long) obj).longValue());
            case 4:
                return zzen.i0(((Long) obj).longValue());
            case 5:
                return zzen.k0(((Integer) obj).intValue());
            case 6:
                return zzen.r0(((Long) obj).longValue());
            case 7:
                return zzen.w0(((Integer) obj).intValue());
            case 8:
                return zzen.L(((Boolean) obj).booleanValue());
            case 9:
                return zzen.V((zzgo) obj);
            case 10:
                return obj instanceof zzfp ? zzen.d((zzfp) obj) : zzen.J((zzgo) obj);
            case 11:
                return obj instanceof zzdu ? zzen.I((zzdu) obj) : zzen.K((String) obj);
            case 12:
                return obj instanceof zzdu ? zzen.I((zzdu) obj) : zzen.M((byte[]) obj);
            case 13:
                return zzen.o0(((Integer) obj).intValue());
            case 14:
                return zzen.z0(((Integer) obj).intValue());
            case 15:
                return zzen.v0(((Long) obj).longValue());
            case 16:
                return zzen.s0(((Integer) obj).intValue());
            case 17:
                return zzen.n0(((Long) obj).longValue());
            case 18:
                return obj instanceof zzfi ? zzen.B0(((zzfi) obj).a()) : zzen.B0(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    private final void k(T t, Object obj) {
        if (!t.d()) {
            g(t.b(), obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj2 = arrayList.get(i2);
                i2++;
                g(t.b(), obj2);
            }
            obj = arrayList;
        }
        if (obj instanceof zzfp) {
            this.f17170d = true;
        }
        this.f17168b.put(t, obj);
    }

    private final void l(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof zzfp) {
            value = zzfp.e();
        }
        if (key.d()) {
            Object d2 = d(key);
            if (d2 == null) {
                d2 = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) d2).add(e(it.next()));
            }
            this.f17168b.put(key, d2);
            return;
        }
        if (key.c() != zzip.MESSAGE) {
            this.f17168b.put(key, e(value));
            return;
        }
        Object d3 = d(key);
        if (d3 == null) {
            this.f17168b.put(key, e(value));
        } else {
            this.f17168b.put(key, d3 instanceof zzgt ? key.z((zzgt) d3, (zzgt) value) : key.o(((zzgo) d3).e(), (zzgo) value).y());
        }
    }

    private static int m(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        return (key.c() != zzip.MESSAGE || key.d() || key.e()) ? a(key, value) : value instanceof zzfp ? zzen.D(entry.getKey().a(), (zzfp) value) : zzen.E(entry.getKey().a(), (zzgo) value);
    }

    public final /* synthetic */ Object clone() throws CloneNotSupportedException {
        h2 h2Var = new h2();
        for (int i2 = 0; i2 < this.f17168b.k(); i2++) {
            Map.Entry<T, Object> i3 = this.f17168b.i(i2);
            h2Var.k(i3.getKey(), i3.getValue());
        }
        for (Map.Entry<T, Object> entry : this.f17168b.n()) {
            h2Var.k(entry.getKey(), entry.getValue());
        }
        h2Var.f17170d = this.f17170d;
        return h2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof h2) {
            return this.f17168b.equals(((h2) obj).f17168b);
        }
        return false;
    }

    public final void f(h2<T> h2Var) {
        for (int i2 = 0; i2 < h2Var.f17168b.k(); i2++) {
            l(h2Var.f17168b.i(i2));
        }
        Iterator<Map.Entry<T, Object>> it = h2Var.f17168b.n().iterator();
        while (it.hasNext()) {
            l(it.next());
        }
    }

    public final int hashCode() {
        return this.f17168b.hashCode();
    }

    public final void j() {
        if (this.f17169c) {
            return;
        }
        this.f17168b.e();
        this.f17169c = true;
    }

    public final boolean n() {
        return this.f17169c;
    }

    public final Iterator<Map.Entry<T, Object>> o() {
        return this.f17170d ? new q2(this.f17168b.entrySet().iterator()) : this.f17168b.entrySet().iterator();
    }

    final Iterator<Map.Entry<T, Object>> p() {
        return this.f17170d ? new q2(this.f17168b.p().iterator()) : this.f17168b.p().iterator();
    }

    public final boolean q() {
        for (int i2 = 0; i2 < this.f17168b.k(); i2++) {
            if (!h(this.f17168b.i(i2))) {
                return false;
            }
        }
        Iterator<Map.Entry<T, Object>> it = this.f17168b.n().iterator();
        while (it.hasNext()) {
            if (!h(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final int r() {
        int i2 = 0;
        for (int i3 = 0; i3 < this.f17168b.k(); i3++) {
            i2 += m(this.f17168b.i(i3));
        }
        Iterator<Map.Entry<T, Object>> it = this.f17168b.n().iterator();
        while (it.hasNext()) {
            i2 += m(it.next());
        }
        return i2;
    }

    private h2(boolean z) {
        this(u3.b(0));
        j();
    }

    private h2(u3<T, Object> u3Var) {
        this.f17168b = u3Var;
        j();
    }
}
