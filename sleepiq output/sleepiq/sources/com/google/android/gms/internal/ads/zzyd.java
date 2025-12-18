package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.DisplayMetrics;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@zzard
@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes2.dex */
public final class zzyd extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzyd> CREATOR = new zzye();

    /* renamed from: f, reason: collision with root package name */
    @SafeParcelable.Field
    public final String f16987f;

    /* renamed from: g, reason: collision with root package name */
    @SafeParcelable.Field
    public final int f16988g;

    /* renamed from: h, reason: collision with root package name */
    @SafeParcelable.Field
    public final int f16989h;

    /* renamed from: i, reason: collision with root package name */
    @SafeParcelable.Field
    public final boolean f16990i;

    /* renamed from: j, reason: collision with root package name */
    @SafeParcelable.Field
    public final int f16991j;

    /* renamed from: k, reason: collision with root package name */
    @SafeParcelable.Field
    public final int f16992k;

    @SafeParcelable.Field
    public final zzyd[] l;

    @SafeParcelable.Field
    public final boolean m;

    @SafeParcelable.Field
    public final boolean n;

    @SafeParcelable.Field
    public boolean o;

    public zzyd() {
        this("interstitial_mb", 0, 0, true, 0, 0, null, false, false, false);
    }

    private static int W(DisplayMetrics displayMetrics) {
        int i2 = (int) (displayMetrics.heightPixels / displayMetrics.density);
        if (i2 <= 400) {
            return 32;
        }
        return i2 <= 720 ? 50 : 90;
    }

    public static zzyd Y(Context context) {
        return new zzyd("320x50_mb", 0, 0, false, 0, 0, null, true, false, false);
    }

    public static zzyd e0() {
        return new zzyd("reward_mb", 0, 0, true, 0, 0, null, false, false, false);
    }

    public static int y(DisplayMetrics displayMetrics) {
        return displayMetrics.widthPixels;
    }

    public static int z(DisplayMetrics displayMetrics) {
        return (int) (W(displayMetrics) * displayMetrics.density);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int a = SafeParcelWriter.a(parcel);
        SafeParcelWriter.u(parcel, 2, this.f16987f, false);
        SafeParcelWriter.l(parcel, 3, this.f16988g);
        SafeParcelWriter.l(parcel, 4, this.f16989h);
        SafeParcelWriter.c(parcel, 5, this.f16990i);
        SafeParcelWriter.l(parcel, 6, this.f16991j);
        SafeParcelWriter.l(parcel, 7, this.f16992k);
        SafeParcelWriter.x(parcel, 8, this.l, i2, false);
        SafeParcelWriter.c(parcel, 9, this.m);
        SafeParcelWriter.c(parcel, 10, this.n);
        SafeParcelWriter.c(parcel, 11, this.o);
        SafeParcelWriter.b(parcel, a);
    }

    public zzyd(Context context, AdSize adSize) {
        this(context, new AdSize[]{adSize});
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public zzyd(android.content.Context r14, com.google.android.gms.ads.AdSize[] r15) {
        /*
            Method dump skipped, instructions count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzyd.<init>(android.content.Context, com.google.android.gms.ads.AdSize[]):void");
    }

    @SafeParcelable.Constructor
    zzyd(@SafeParcelable.Param(id = 2) String str, @SafeParcelable.Param(id = 3) int i2, @SafeParcelable.Param(id = 4) int i3, @SafeParcelable.Param(id = 5) boolean z, @SafeParcelable.Param(id = 6) int i4, @SafeParcelable.Param(id = 7) int i5, @SafeParcelable.Param(id = 8) zzyd[] zzydVarArr, @SafeParcelable.Param(id = 9) boolean z2, @SafeParcelable.Param(id = 10) boolean z3, @SafeParcelable.Param(id = 11) boolean z4) {
        this.f16987f = str;
        this.f16988g = i2;
        this.f16989h = i3;
        this.f16990i = z;
        this.f16991j = i4;
        this.f16992k = i5;
        this.l = zzydVarArr;
        this.m = z2;
        this.n = z3;
        this.o = z4;
    }
}
