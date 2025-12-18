package kotlin.reflect.y.internal.j0.l;

import cm.aptoide.pt.database.room.RoomNotification;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.m;
import kotlin.reflect.jvm.internal.impl.descriptors.e1;
import kotlin.reflect.jvm.internal.impl.descriptors.h;

/* compiled from: TypeSubstitution.kt */
/* loaded from: classes3.dex */
public final class c0 extends j1 {

    /* renamed from: c, reason: collision with root package name */
    private final e1[] f24678c;

    /* renamed from: d, reason: collision with root package name */
    private final g1[] f24679d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f24680e;

    public /* synthetic */ c0(e1[] e1VarArr, g1[] g1VarArr, boolean z, int i2, g gVar) {
        this(e1VarArr, g1VarArr, (i2 & 4) != 0 ? false : z);
    }

    @Override // kotlin.reflect.y.internal.j0.l.j1
    public boolean b() {
        return this.f24680e;
    }

    @Override // kotlin.reflect.y.internal.j0.l.j1
    public g1 e(e0 e0Var) {
        m.f(e0Var, RoomNotification.KEY);
        h c2 = e0Var.O0().c();
        e1 e1Var = c2 instanceof e1 ? (e1) c2 : null;
        if (e1Var == null) {
            return null;
        }
        int g2 = e1Var.g();
        e1[] e1VarArr = this.f24678c;
        if (g2 >= e1VarArr.length || !m.a(e1VarArr[g2].h(), e1Var.h())) {
            return null;
        }
        return this.f24679d[g2];
    }

    @Override // kotlin.reflect.y.internal.j0.l.j1
    public boolean f() {
        return this.f24679d.length == 0;
    }

    public final g1[] i() {
        return this.f24679d;
    }

    public final e1[] j() {
        return this.f24678c;
    }

    public c0(e1[] e1VarArr, g1[] g1VarArr, boolean z) {
        m.f(e1VarArr, "parameters");
        m.f(g1VarArr, "arguments");
        this.f24678c = e1VarArr;
        this.f24679d = g1VarArr;
        this.f24680e = z;
        int length = e1VarArr.length;
        int length2 = g1VarArr.length;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public c0(java.util.List<? extends kotlin.reflect.jvm.internal.impl.descriptors.e1> r9, java.util.List<? extends kotlin.reflect.y.internal.j0.l.g1> r10) {
        /*
            r8 = this;
            java.lang.String r0 = "parameters"
            kotlin.jvm.internal.m.f(r9, r0)
            java.lang.String r0 = "argumentsList"
            kotlin.jvm.internal.m.f(r10, r0)
            r0 = 0
            kotlin.reflect.jvm.internal.impl.descriptors.e1[] r1 = new kotlin.reflect.jvm.internal.impl.descriptors.e1[r0]
            java.lang.Object[] r9 = r9.toArray(r1)
            java.lang.String r1 = "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>"
            kotlin.jvm.internal.m.d(r9, r1)
            r3 = r9
            kotlin.reflect.jvm.internal.impl.descriptors.e1[] r3 = (kotlin.reflect.jvm.internal.impl.descriptors.e1[]) r3
            kotlin.f0.y.e.j0.l.g1[] r9 = new kotlin.reflect.y.internal.j0.l.g1[r0]
            java.lang.Object[] r9 = r10.toArray(r9)
            kotlin.jvm.internal.m.d(r9, r1)
            r4 = r9
            kotlin.f0.y.e.j0.l.g1[] r4 = (kotlin.reflect.y.internal.j0.l.g1[]) r4
            r5 = 0
            r6 = 4
            r7 = 0
            r2 = r8
            r2.<init>(r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.y.internal.j0.l.c0.<init>(java.util.List, java.util.List):void");
    }
}
