package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzbr;
import com.google.android.gms.internal.measurement.zzfd;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* loaded from: classes2.dex */
final class r7 {
    private String a;

    /* renamed from: b, reason: collision with root package name */
    private zzbr.zza f17938b;

    /* renamed from: c, reason: collision with root package name */
    private BitSet f17939c;

    /* renamed from: d, reason: collision with root package name */
    private BitSet f17940d;

    /* renamed from: e, reason: collision with root package name */
    private Map<Integer, Long> f17941e;

    /* renamed from: f, reason: collision with root package name */
    private Map<Integer, List<Long>> f17942f;

    /* renamed from: g, reason: collision with root package name */
    private final /* synthetic */ q7 f17943g;

    private r7(q7 q7Var, String str) {
        this.f17943g = q7Var;
        this.a = str;
        this.f17938b = (zzbr.zza) ((zzfd) zzbr.zza.Q().C(true).y());
        this.f17939c = new BitSet();
        this.f17940d = new BitSet();
        this.f17941e = new c.e.a();
        this.f17942f = new c.e.a();
    }

    private final List<zzbr.zzb> c() {
        if (this.f17941e == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(this.f17941e.size());
        Iterator<Integer> it = this.f17941e.keySet().iterator();
        while (it.hasNext()) {
            int intValue = it.next().intValue();
            arrayList.add((zzbr.zzb) ((zzfd) zzbr.zzb.J().w(intValue).A(this.f17941e.get(Integer.valueOf(intValue)).longValue()).y()));
        }
        return arrayList;
    }

    private static List<zzbr.zzj> d(List<zzbr.zzj> list, List<zzbr.zzj> list2, List<Integer> list3) {
        if (list.isEmpty()) {
            return list2;
        }
        ArrayList arrayList = new ArrayList(list2);
        c.e.a aVar = new c.e.a();
        for (zzbr.zzj zzjVar : list) {
            if (zzjVar.I() && zzjVar.M() > 0) {
                aVar.put(Integer.valueOf(zzjVar.J()), Long.valueOf(zzjVar.B(zzjVar.M() - 1)));
            }
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            zzbr.zzj zzjVar2 = (zzbr.zzj) arrayList.get(i2);
            Long l = (Long) aVar.remove(zzjVar2.I() ? Integer.valueOf(zzjVar2.J()) : null);
            if (l != null && (list3 == null || !list3.contains(Integer.valueOf(zzjVar2.J())))) {
                ArrayList arrayList2 = new ArrayList();
                if (l.longValue() < zzjVar2.B(0)) {
                    arrayList2.add(l);
                }
                arrayList2.addAll(zzjVar2.L());
                arrayList.set(i2, (zzbr.zzj) ((zzfd) zzjVar2.v().w().C(arrayList2).y()));
            }
        }
        for (Integer num : aVar.keySet()) {
            arrayList.add((zzbr.zzj) ((zzfd) zzbr.zzj.N().A(num.intValue()).B(((Long) aVar.get(num)).longValue()).y()));
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x00b4, code lost:
    
        if (r9 != false) goto L27;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final com.google.android.gms.internal.measurement.zzbr.zza a(int r8, boolean r9, java.util.List<java.lang.Integer> r10) {
        /*
            r7 = this;
            com.google.android.gms.internal.measurement.zzbr$zza r0 = r7.f17938b
            if (r0 != 0) goto L9
            com.google.android.gms.internal.measurement.zzbr$zza$zza r0 = com.google.android.gms.internal.measurement.zzbr.zza.Q()
            goto Lf
        L9:
            com.google.android.gms.internal.measurement.zzfd$zzb r0 = r0.v()
            com.google.android.gms.internal.measurement.zzbr$zza$zza r0 = (com.google.android.gms.internal.measurement.zzbr.zza.C0191zza) r0
        Lf:
            r0.w(r8)
            com.google.android.gms.internal.measurement.zzbr$zzi$zza r8 = com.google.android.gms.internal.measurement.zzbr.zzi.a0()
            java.util.BitSet r1 = r7.f17939c
            java.util.List r1 = com.google.android.gms.measurement.internal.zzkg.F(r1)
            com.google.android.gms.internal.measurement.zzbr$zzi$zza r8 = r8.E(r1)
            java.util.BitSet r1 = r7.f17940d
            java.util.List r1 = com.google.android.gms.measurement.internal.zzkg.F(r1)
            com.google.android.gms.internal.measurement.zzbr$zzi$zza r8 = r8.B(r1)
            java.util.List r1 = r7.c()
            r8.F(r1)
            java.util.Map<java.lang.Integer, java.util.List<java.lang.Long>> r1 = r7.f17942f
            if (r1 != 0) goto L3a
            java.util.List r1 = java.util.Collections.emptyList()
            goto L98
        L3a:
            java.util.ArrayList r1 = new java.util.ArrayList
            java.util.Map<java.lang.Integer, java.util.List<java.lang.Long>> r2 = r7.f17942f
            int r2 = r2.size()
            r1.<init>(r2)
            java.util.Map<java.lang.Integer, java.util.List<java.lang.Long>> r2 = r7.f17942f
            java.util.Set r2 = r2.keySet()
            java.util.Iterator r2 = r2.iterator()
        L4f:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L98
            java.lang.Object r3 = r2.next()
            java.lang.Integer r3 = (java.lang.Integer) r3
            com.google.android.gms.internal.measurement.zzbr$zzj$zza r4 = com.google.android.gms.internal.measurement.zzbr.zzj.N()
            int r5 = r3.intValue()
            com.google.android.gms.internal.measurement.zzbr$zzj$zza r4 = r4.A(r5)
            java.util.Map<java.lang.Integer, java.util.List<java.lang.Long>> r5 = r7.f17942f
            java.lang.Object r3 = r5.get(r3)
            java.util.List r3 = (java.util.List) r3
            if (r3 == 0) goto L8c
            java.util.Collections.sort(r3)
            java.util.Iterator r3 = r3.iterator()
        L78:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto L8c
            java.lang.Object r5 = r3.next()
            java.lang.Long r5 = (java.lang.Long) r5
            long r5 = r5.longValue()
            r4.B(r5)
            goto L78
        L8c:
            com.google.android.gms.internal.measurement.zzgo r3 = r4.y()
            com.google.android.gms.internal.measurement.zzfd r3 = (com.google.android.gms.internal.measurement.zzfd) r3
            com.google.android.gms.internal.measurement.zzbr$zzj r3 = (com.google.android.gms.internal.measurement.zzbr.zzj) r3
            r1.add(r3)
            goto L4f
        L98:
            boolean r2 = r0.D()
            if (r2 == 0) goto Lc2
            boolean r2 = com.google.android.gms.internal.measurement.zzmd.b()
            if (r2 == 0) goto Lb6
            com.google.android.gms.measurement.internal.q7 r2 = r7.f17943g
            com.google.android.gms.measurement.internal.zzx r2 = r2.n()
            java.lang.String r3 = r7.a
            com.google.android.gms.measurement.internal.zzem<java.lang.Boolean> r4 = com.google.android.gms.measurement.internal.zzap.D0
            boolean r2 = r2.y(r3, r4)
            if (r2 == 0) goto Lb6
            if (r9 != 0) goto Lc2
        Lb6:
            com.google.android.gms.internal.measurement.zzbr$zzi r9 = r0.E()
            java.util.List r9 = r9.X()
            java.util.List r1 = d(r9, r1, r10)
        Lc2:
            r8.G(r1)
            r0.A(r8)
            com.google.android.gms.internal.measurement.zzgo r8 = r0.y()
            com.google.android.gms.internal.measurement.zzfd r8 = (com.google.android.gms.internal.measurement.zzfd) r8
            com.google.android.gms.internal.measurement.zzbr$zza r8 = (com.google.android.gms.internal.measurement.zzbr.zza) r8
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.r7.a(int, boolean, java.util.List):com.google.android.gms.internal.measurement.zzbr$zza");
    }

    final void e(zzbr.zzi zziVar, BitSet bitSet, BitSet bitSet2, Map<Integer, Long> map) {
        this.f17939c = bitSet;
        this.f17940d = bitSet2;
        this.f17941e = map;
        zzbr.zzi.zza B = zzbr.zzi.a0().E(zzkg.F(bitSet)).B(zzkg.F(bitSet2));
        B.F(c());
        this.f17938b = (zzbr.zza) ((zzfd) zzbr.zza.Q().C(false).B(zziVar).A(B).y());
    }

    final void f(w7 w7Var) {
        int a = w7Var.a();
        Boolean bool = w7Var.f18010c;
        if (bool != null) {
            this.f17940d.set(a, bool.booleanValue());
        }
        Boolean bool2 = w7Var.f18011d;
        if (bool2 != null) {
            this.f17939c.set(a, bool2.booleanValue());
        }
        if (w7Var.f18012e != null) {
            Long l = this.f17941e.get(Integer.valueOf(a));
            long longValue = w7Var.f18012e.longValue() / 1000;
            if (l == null || longValue > l.longValue()) {
                this.f17941e.put(Integer.valueOf(a), Long.valueOf(longValue));
            }
        }
        if (w7Var.f18013f != null) {
            List<Long> list = this.f17942f.get(Integer.valueOf(a));
            if (list == null) {
                list = new ArrayList<>();
                this.f17942f.put(Integer.valueOf(a), list);
            }
            list.add(Long.valueOf(w7Var.f18013f.longValue() / 1000));
        }
    }

    /* synthetic */ r7(q7 q7Var, String str, s7 s7Var) {
        this(q7Var, str);
    }
}
