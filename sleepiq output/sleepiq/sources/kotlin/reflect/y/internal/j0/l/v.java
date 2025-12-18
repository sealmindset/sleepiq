package kotlin.reflect.y.internal.j0.l;

import kotlin.jvm.internal.m;
import kotlin.reflect.y.internal.j0.h.c;
import kotlin.reflect.y.internal.j0.l.t1.g;
import kotlin.reflect.y.internal.j0.l.w1.f;
import kotlin.reflect.y.internal.j0.l.x1.a;

/* compiled from: dynamicTypes.kt */
/* loaded from: classes3.dex */
public final class v extends y implements f {

    /* renamed from: i, reason: collision with root package name */
    private final a1 f24859i;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public v(kotlin.reflect.y.internal.j0.b.h r3, kotlin.reflect.y.internal.j0.l.a1 r4) {
        /*
            r2 = this;
            java.lang.String r0 = "builtIns"
            kotlin.jvm.internal.m.f(r3, r0)
            java.lang.String r0 = "attributes"
            kotlin.jvm.internal.m.f(r4, r0)
            kotlin.f0.y.e.j0.l.m0 r0 = r3.H()
            java.lang.String r1 = "builtIns.nothingType"
            kotlin.jvm.internal.m.e(r0, r1)
            kotlin.f0.y.e.j0.l.m0 r3 = r3.I()
            java.lang.String r1 = "builtIns.nullableAnyType"
            kotlin.jvm.internal.m.e(r3, r1)
            r2.<init>(r0, r3)
            r2.f24859i = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.y.internal.j0.l.v.<init>(kotlin.f0.y.e.j0.b.h, kotlin.f0.y.e.j0.l.a1):void");
    }

    @Override // kotlin.reflect.y.internal.j0.l.y, kotlin.reflect.y.internal.j0.l.e0
    public a1 N0() {
        return this.f24859i;
    }

    @Override // kotlin.reflect.y.internal.j0.l.y, kotlin.reflect.y.internal.j0.l.e0
    public boolean P0() {
        return false;
    }

    @Override // kotlin.reflect.y.internal.j0.l.y
    public m0 V0() {
        return X0();
    }

    @Override // kotlin.reflect.y.internal.j0.l.y
    public String Y0(c cVar, kotlin.reflect.y.internal.j0.h.f fVar) {
        m.f(cVar, "renderer");
        m.f(fVar, "options");
        return "dynamic";
    }

    @Override // kotlin.reflect.y.internal.j0.l.q1
    /* renamed from: Z0, reason: merged with bridge method [inline-methods] */
    public v S0(boolean z) {
        return this;
    }

    @Override // kotlin.reflect.y.internal.j0.l.q1
    /* renamed from: a1, reason: merged with bridge method [inline-methods] */
    public v Y0(g gVar) {
        m.f(gVar, "kotlinTypeRefiner");
        return this;
    }

    @Override // kotlin.reflect.y.internal.j0.l.q1
    /* renamed from: b1, reason: merged with bridge method [inline-methods] */
    public v U0(a1 a1Var) {
        m.f(a1Var, "newAttributes");
        return new v(a.h(V0()), a1Var);
    }
}
