package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.zzbj;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.PatternSyntaxException;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* loaded from: classes2.dex */
abstract class w7 {
    String a;

    /* renamed from: b, reason: collision with root package name */
    int f18009b;

    /* renamed from: c, reason: collision with root package name */
    Boolean f18010c;

    /* renamed from: d, reason: collision with root package name */
    Boolean f18011d;

    /* renamed from: e, reason: collision with root package name */
    Long f18012e;

    /* renamed from: f, reason: collision with root package name */
    Long f18013f;

    w7(String str, int i2) {
        this.a = str;
        this.f18009b = i2;
    }

    static Boolean b(double d2, zzbj.zzd zzdVar) {
        try {
            return h(new BigDecimal(d2), zzdVar, Math.ulp(d2));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    static Boolean c(long j2, zzbj.zzd zzdVar) {
        try {
            return h(new BigDecimal(j2), zzdVar, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    @VisibleForTesting
    static Boolean d(Boolean bool, boolean z) {
        if (bool == null) {
            return null;
        }
        return Boolean.valueOf(bool.booleanValue() != z);
    }

    static Boolean e(String str, zzbj.zzd zzdVar) {
        if (!zzkg.S(str)) {
            return null;
        }
        try {
            return h(new BigDecimal(str), zzdVar, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    private static Boolean f(String str, zzbj.zzf.zzb zzbVar, boolean z, String str2, List<String> list, String str3, zzet zzetVar) {
        if (str == null) {
            return null;
        }
        if (zzbVar == zzbj.zzf.zzb.IN_LIST) {
            if (list == null || list.size() == 0) {
                return null;
            }
        } else if (str2 == null) {
            return null;
        }
        if (!z && zzbVar != zzbj.zzf.zzb.REGEXP) {
            str = str.toUpperCase(Locale.ENGLISH);
        }
        switch (s7.a[zzbVar.ordinal()]) {
            case 1:
                try {
                    break;
                } catch (PatternSyntaxException unused) {
                    if (zzetVar != null) {
                        zzetVar.K().b("Invalid regular expression in REGEXP audience filter. expression", str3);
                    }
                    return null;
                }
        }
        return null;
    }

    @VisibleForTesting
    static Boolean g(String str, zzbj.zzf zzfVar, zzet zzetVar) {
        List<String> list;
        Preconditions.k(zzfVar);
        if (str == null || !zzfVar.B() || zzfVar.C() == zzbj.zzf.zzb.UNKNOWN_MATCH_TYPE) {
            return null;
        }
        zzbj.zzf.zzb C = zzfVar.C();
        zzbj.zzf.zzb zzbVar = zzbj.zzf.zzb.IN_LIST;
        if (C == zzbVar) {
            if (zzfVar.I() == 0) {
                return null;
            }
        } else if (!zzfVar.D()) {
            return null;
        }
        zzbj.zzf.zzb C2 = zzfVar.C();
        boolean G = zzfVar.G();
        String E = (G || C2 == zzbj.zzf.zzb.REGEXP || C2 == zzbVar) ? zzfVar.E() : zzfVar.E().toUpperCase(Locale.ENGLISH);
        if (zzfVar.I() == 0) {
            list = null;
        } else {
            List<String> H = zzfVar.H();
            if (!G) {
                ArrayList arrayList = new ArrayList(H.size());
                Iterator<String> it = H.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().toUpperCase(Locale.ENGLISH));
                }
                H = Collections.unmodifiableList(arrayList);
            }
            list = H;
        }
        return f(str, C2, G, E, list, C2 == zzbj.zzf.zzb.REGEXP ? E : null, zzetVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x0081, code lost:
    
        if (r3 != null) goto L37;
     */
    @com.google.android.gms.common.util.VisibleForTesting
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.Boolean h(java.math.BigDecimal r9, com.google.android.gms.internal.measurement.zzbj.zzd r10, double r11) {
        /*
            Method dump skipped, instructions count: 269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.w7.h(java.math.BigDecimal, com.google.android.gms.internal.measurement.zzbj$zzd, double):java.lang.Boolean");
    }

    abstract int a();
}
