package com.google.android.gms.measurement.internal;

import java.util.BitSet;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* loaded from: classes2.dex */
final class u7 {
    private String a;

    /* renamed from: b, reason: collision with root package name */
    private Set<Integer> f17982b = new HashSet();

    /* renamed from: c, reason: collision with root package name */
    private Map<Integer, r7> f17983c = new c.e.a();

    /* renamed from: d, reason: collision with root package name */
    private final /* synthetic */ q7 f17984d;

    u7(q7 q7Var, String str) {
        this.f17984d = q7Var;
        this.a = str;
    }

    private final r7 a(int i2) {
        if (this.f17983c.containsKey(Integer.valueOf(i2))) {
            return this.f17983c.get(Integer.valueOf(i2));
        }
        r7 r7Var = new r7(this.f17984d, this.a, null);
        this.f17983c.put(Integer.valueOf(i2), r7Var);
        return r7Var;
    }

    private final boolean c(int i2, int i3) {
        BitSet bitSet;
        if (this.f17983c.get(Integer.valueOf(i2)) == null) {
            return false;
        }
        bitSet = this.f17983c.get(Integer.valueOf(i2)).f17939c;
        return bitSet.get(i3);
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0463  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0542  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0566  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x04c4  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0765  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x076e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x025a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final java.util.List<com.google.android.gms.internal.measurement.zzbr.zza> b(java.util.List<com.google.android.gms.internal.measurement.zzbr.zzc> r62, java.util.List<com.google.android.gms.internal.measurement.zzbr.zzk> r63, java.lang.Long r64) {
        /*
            Method dump skipped, instructions count: 2121
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.u7.b(java.util.List, java.util.List, java.lang.Long):java.util.List");
    }
}
