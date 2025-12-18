package kotlin.reflect.y.internal.j0.d.a.l0.m;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.s;
import kotlin.collections.t;
import kotlin.collections.v;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.m;
import kotlin.reflect.jvm.internal.impl.descriptors.e;
import kotlin.reflect.jvm.internal.impl.descriptors.e1;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.descriptors.n1.g;
import kotlin.reflect.y.internal.j0.b.q.d;
import kotlin.reflect.y.internal.j0.d.a.l0.g;
import kotlin.reflect.y.internal.j0.d.a.l0.k;
import kotlin.reflect.y.internal.j0.d.a.n0.a0;
import kotlin.reflect.y.internal.j0.d.a.n0.c0;
import kotlin.reflect.y.internal.j0.d.a.n0.f;
import kotlin.reflect.y.internal.j0.d.a.n0.i;
import kotlin.reflect.y.internal.j0.d.a.n0.j;
import kotlin.reflect.y.internal.j0.d.a.n0.x;
import kotlin.reflect.y.internal.j0.d.a.n0.y;
import kotlin.reflect.y.internal.j0.f.b;
import kotlin.reflect.y.internal.j0.l.a1;
import kotlin.reflect.y.internal.j0.l.b1;
import kotlin.reflect.y.internal.j0.l.e0;
import kotlin.reflect.y.internal.j0.l.f0;
import kotlin.reflect.y.internal.j0.l.g1;
import kotlin.reflect.y.internal.j0.l.h0;
import kotlin.reflect.y.internal.j0.l.i1;
import kotlin.reflect.y.internal.j0.l.m0;
import kotlin.reflect.y.internal.j0.l.r1;

/* compiled from: JavaTypeResolver.kt */
/* loaded from: classes2.dex */
public final class c {
    private final g a;

    /* renamed from: b, reason: collision with root package name */
    private final k f23571b;

    /* renamed from: c, reason: collision with root package name */
    private final g f23572c;

    /* renamed from: d, reason: collision with root package name */
    private final e f23573d;

    /* compiled from: JavaTypeResolver.kt */
    static final class a extends Lambda implements Function0<e0> {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ e1 f23575g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ j f23576h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ kotlin.reflect.y.internal.j0.d.a.l0.m.a f23577i;

        /* renamed from: j, reason: collision with root package name */
        final /* synthetic */ kotlin.reflect.y.internal.j0.l.e1 f23578j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(e1 e1Var, j jVar, kotlin.reflect.y.internal.j0.d.a.l0.m.a aVar, kotlin.reflect.y.internal.j0.l.e1 e1Var2) {
            super(0);
            this.f23575g = e1Var;
            this.f23576h = jVar;
            this.f23577i = aVar;
            this.f23578j = e1Var2;
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final e0 invoke() {
            g gVar = c.this.f23572c;
            e1 e1Var = this.f23575g;
            boolean x = this.f23576h.x();
            kotlin.reflect.y.internal.j0.d.a.l0.m.a aVar = this.f23577i;
            h w = this.f23578j.w();
            e0 c2 = gVar.c(e1Var, x, aVar.h(w != null ? w.s() : null));
            m.e(c2, "typeParameterUpperBoundE…efaultType)\n            )");
            return c2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c(g gVar, k kVar) {
        m.f(gVar, "c");
        m.f(kVar, "typeParameterResolver");
        this.a = gVar;
        this.f23571b = kVar;
        g gVar2 = new g(null, 1, 0 == true ? 1 : 0);
        this.f23572c = gVar2;
        this.f23573d = new e(gVar2);
    }

    private final boolean b(j jVar, e eVar) {
        r1 n;
        if (!a0.a((x) s.i0(jVar.F()))) {
            return false;
        }
        List<e1> parameters = d.a.b(eVar).h().getParameters();
        m.e(parameters, "JavaToKotlinClassMapper.…ypeConstructor.parameters");
        e1 e1Var = (e1) s.i0(parameters);
        return (e1Var == null || (n = e1Var.n()) == null || n == r1.OUT_VARIANCE) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0020, code lost:
    
        if ((!r0.isEmpty()) != false) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.List<kotlin.reflect.y.internal.j0.l.g1> c(kotlin.reflect.y.internal.j0.d.a.n0.j r7, kotlin.reflect.y.internal.j0.d.a.l0.m.a r8, kotlin.reflect.y.internal.j0.l.e1 r9) {
        /*
            r6 = this;
            boolean r0 = r7.x()
            java.lang.String r1 = "constructor.parameters"
            r2 = 0
            r3 = 1
            if (r0 != 0) goto L25
            java.util.List r0 = r7.F()
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L23
            java.util.List r0 = r9.getParameters()
            kotlin.jvm.internal.m.e(r0, r1)
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ r3
            if (r0 == 0) goto L23
            goto L25
        L23:
            r0 = 0
            goto L26
        L25:
            r0 = 1
        L26:
            java.util.List r4 = r9.getParameters()
            kotlin.jvm.internal.m.e(r4, r1)
            if (r0 == 0) goto L34
            java.util.List r7 = r6.d(r7, r4, r9, r8)
            return r7
        L34:
            int r8 = r4.size()
            java.util.List r9 = r7.F()
            int r9 = r9.size()
            r0 = 10
            if (r8 == r9) goto L82
            java.util.ArrayList r7 = new java.util.ArrayList
            int r8 = kotlin.collections.s.u(r4, r0)
            r7.<init>(r8)
            java.util.Iterator r8 = r4.iterator()
        L51:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L7d
            java.lang.Object r9 = r8.next()
            kotlin.reflect.jvm.internal.impl.descriptors.e1 r9 = (kotlin.reflect.jvm.internal.impl.descriptors.e1) r9
            kotlin.f0.y.e.j0.l.i1 r0 = new kotlin.f0.y.e.j0.l.i1
            kotlin.f0.y.e.j0.l.u1.j r1 = kotlin.reflect.y.internal.j0.l.u1.j.Z
            java.lang.String[] r4 = new java.lang.String[r3]
            kotlin.f0.y.e.j0.f.f r9 = r9.getName()
            java.lang.String r9 = r9.k()
            java.lang.String r5 = "p.name.asString()"
            kotlin.jvm.internal.m.e(r9, r5)
            r4[r2] = r9
            kotlin.f0.y.e.j0.l.u1.h r9 = kotlin.reflect.y.internal.j0.l.u1.k.d(r1, r4)
            r0.<init>(r9)
            r7.add(r0)
            goto L51
        L7d:
            java.util.List r7 = kotlin.collections.s.E0(r7)
            return r7
        L82:
            java.util.List r7 = r7.F()
            java.lang.Iterable r7 = kotlin.collections.s.K0(r7)
            java.util.ArrayList r8 = new java.util.ArrayList
            int r9 = kotlin.collections.s.u(r7, r0)
            r8.<init>(r9)
            java.util.Iterator r7 = r7.iterator()
        L97:
            boolean r9 = r7.hasNext()
            if (r9 == 0) goto Lcc
            java.lang.Object r9 = r7.next()
            kotlin.w.h0 r9 = (kotlin.collections.IndexedValue) r9
            int r0 = r9.getIndex()
            java.lang.Object r9 = r9.b()
            kotlin.f0.y.e.j0.d.a.n0.x r9 = (kotlin.reflect.y.internal.j0.d.a.n0.x) r9
            int r1 = r4.size()
            java.lang.Object r0 = r4.get(r0)
            kotlin.reflect.jvm.internal.impl.descriptors.e1 r0 = (kotlin.reflect.jvm.internal.impl.descriptors.e1) r0
            kotlin.f0.y.e.j0.d.a.j0.k r1 = kotlin.reflect.y.internal.j0.d.a.j0.k.COMMON
            r3 = 3
            r5 = 0
            kotlin.f0.y.e.j0.d.a.l0.m.a r1 = kotlin.reflect.y.internal.j0.d.a.l0.m.d.d(r1, r2, r5, r3, r5)
            java.lang.String r3 = "parameter"
            kotlin.jvm.internal.m.e(r0, r3)
            kotlin.f0.y.e.j0.l.g1 r9 = r6.p(r9, r1, r0)
            r8.add(r9)
            goto L97
        Lcc:
            java.util.List r7 = kotlin.collections.s.E0(r8)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.y.internal.j0.d.a.l0.m.c.c(kotlin.f0.y.e.j0.d.a.n0.j, kotlin.f0.y.e.j0.d.a.l0.m.a, kotlin.f0.y.e.j0.l.e1):java.util.List");
    }

    private final List<g1> d(j jVar, List<? extends e1> list, kotlin.reflect.y.internal.j0.l.e1 e1Var, kotlin.reflect.y.internal.j0.d.a.l0.m.a aVar) {
        g1 j2;
        ArrayList arrayList = new ArrayList(v.u(list, 10));
        for (e1 e1Var2 : list) {
            if (kotlin.reflect.y.internal.j0.l.x1.a.k(e1Var2, null, aVar.f())) {
                j2 = d.b(e1Var2, aVar);
            } else {
                j2 = this.f23573d.j(e1Var2, jVar.x() ? aVar : aVar.i(b.INFLEXIBLE), new h0(this.a.e(), new a(e1Var2, jVar, aVar, e1Var)));
            }
            arrayList.add(j2);
        }
        return arrayList;
    }

    private final m0 e(j jVar, kotlin.reflect.y.internal.j0.d.a.l0.m.a aVar, m0 m0Var) {
        a1 b2;
        if (m0Var == null || (b2 = m0Var.N0()) == null) {
            b2 = b1.b(new kotlin.reflect.y.internal.j0.d.a.l0.d(this.a, jVar, false, 4, null));
        }
        a1 a1Var = b2;
        kotlin.reflect.y.internal.j0.l.e1 f2 = f(jVar, aVar);
        if (f2 == null) {
            return null;
        }
        boolean i2 = i(aVar);
        return (m.a(m0Var != null ? m0Var.O0() : null, f2) && !jVar.x() && i2) ? m0Var.S0(true) : f0.i(a1Var, f2, c(jVar, aVar, f2), i2, null, 16, null);
    }

    private final kotlin.reflect.y.internal.j0.l.e1 f(j jVar, kotlin.reflect.y.internal.j0.d.a.l0.m.a aVar) {
        kotlin.reflect.y.internal.j0.l.e1 h2;
        i c2 = jVar.c();
        if (c2 == null) {
            return g(jVar);
        }
        if (!(c2 instanceof kotlin.reflect.y.internal.j0.d.a.n0.g)) {
            if (c2 instanceof y) {
                e1 a2 = this.f23571b.a((y) c2);
                if (a2 != null) {
                    return a2.h();
                }
                return null;
            }
            throw new IllegalStateException("Unknown classifier kind: " + c2);
        }
        kotlin.reflect.y.internal.j0.d.a.n0.g gVar = (kotlin.reflect.y.internal.j0.d.a.n0.g) c2;
        kotlin.reflect.y.internal.j0.f.c d2 = gVar.d();
        if (d2 != null) {
            e j2 = j(jVar, aVar, d2);
            if (j2 == null) {
                j2 = this.a.a().n().a(gVar);
            }
            return (j2 == null || (h2 = j2.h()) == null) ? g(jVar) : h2;
        }
        throw new AssertionError("Class type should have a FQ name: " + c2);
    }

    private final kotlin.reflect.y.internal.j0.l.e1 g(j jVar) {
        b m = b.m(new kotlin.reflect.y.internal.j0.f.c(jVar.y()));
        m.e(m, "topLevel(FqName(javaType.classifierQualifiedName))");
        kotlin.reflect.y.internal.j0.l.e1 h2 = this.a.a().b().d().q().d(m, t.e(0)).h();
        m.e(h2, "c.components.deserialize…istOf(0)).typeConstructor");
        return h2;
    }

    private final boolean h(r1 r1Var, e1 e1Var) {
        return (e1Var.n() == r1.INVARIANT || r1Var == e1Var.n()) ? false : true;
    }

    private final boolean i(kotlin.reflect.y.internal.j0.d.a.l0.m.a aVar) {
        return (aVar.d() == b.FLEXIBLE_LOWER_BOUND || aVar.g() || aVar.e() == kotlin.reflect.y.internal.j0.d.a.j0.k.SUPERTYPE) ? false : true;
    }

    private final e j(j jVar, kotlin.reflect.y.internal.j0.d.a.l0.m.a aVar, kotlin.reflect.y.internal.j0.f.c cVar) {
        kotlin.reflect.y.internal.j0.f.c cVar2;
        if (aVar.g()) {
            cVar2 = d.a;
            if (m.a(cVar, cVar2)) {
                return this.a.a().p().c();
            }
        }
        d dVar = d.a;
        e f2 = d.f(dVar, cVar, this.a.d().o(), null, 4, null);
        if (f2 == null) {
            return null;
        }
        return (dVar.d(f2) && (aVar.d() == b.FLEXIBLE_LOWER_BOUND || aVar.e() == kotlin.reflect.y.internal.j0.d.a.j0.k.SUPERTYPE || b(jVar, f2))) ? dVar.b(f2) : f2;
    }

    public static /* synthetic */ e0 l(c cVar, f fVar, kotlin.reflect.y.internal.j0.d.a.l0.m.a aVar, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        return cVar.k(fVar, aVar, z);
    }

    private final e0 m(j jVar, kotlin.reflect.y.internal.j0.d.a.l0.m.a aVar) {
        boolean z = (aVar.g() || aVar.e() == kotlin.reflect.y.internal.j0.d.a.j0.k.SUPERTYPE) ? false : true;
        boolean x = jVar.x();
        if (!x && !z) {
            m0 e2 = e(jVar, aVar, null);
            return e2 != null ? e2 : n(jVar);
        }
        m0 e3 = e(jVar, aVar.i(b.FLEXIBLE_LOWER_BOUND), null);
        if (e3 == null) {
            return n(jVar);
        }
        m0 e4 = e(jVar, aVar.i(b.FLEXIBLE_UPPER_BOUND), e3);
        return e4 == null ? n(jVar) : x ? new f(e3, e4) : f0.d(e3, e4);
    }

    private static final kotlin.reflect.y.internal.j0.l.u1.h n(j jVar) {
        return kotlin.reflect.y.internal.j0.l.u1.k.d(kotlin.reflect.y.internal.j0.l.u1.j.f24850i, jVar.p());
    }

    private final g1 p(x xVar, kotlin.reflect.y.internal.j0.d.a.l0.m.a aVar, e1 e1Var) {
        if (!(xVar instanceof c0)) {
            return new i1(r1.INVARIANT, o(xVar, aVar));
        }
        c0 c0Var = (c0) xVar;
        x C = c0Var.C();
        r1 r1Var = c0Var.J() ? r1.OUT_VARIANCE : r1.IN_VARIANCE;
        return (C == null || h(r1Var, e1Var)) ? d.b(e1Var, aVar) : kotlin.reflect.y.internal.j0.l.x1.a.e(o(C, d.d(kotlin.reflect.y.internal.j0.d.a.j0.k.COMMON, false, null, 3, null)), r1Var, e1Var);
    }

    public final e0 k(f fVar, kotlin.reflect.y.internal.j0.d.a.l0.m.a aVar, boolean z) {
        List<? extends kotlin.reflect.jvm.internal.impl.descriptors.n1.c> m0;
        m.f(fVar, "arrayType");
        m.f(aVar, "attr");
        x n = fVar.n();
        kotlin.reflect.y.internal.j0.d.a.n0.v vVar = n instanceof kotlin.reflect.y.internal.j0.d.a.n0.v ? (kotlin.reflect.y.internal.j0.d.a.n0.v) n : null;
        kotlin.reflect.y.internal.j0.b.i type = vVar != null ? vVar.getType() : null;
        kotlin.reflect.y.internal.j0.d.a.l0.d dVar = new kotlin.reflect.y.internal.j0.d.a.l0.d(this.a, fVar, true);
        if (type != null) {
            m0 O = this.a.d().o().O(type);
            m.e(O, "c.module.builtIns.getPri…KotlinType(primitiveType)");
            g.a aVar2 = kotlin.reflect.jvm.internal.impl.descriptors.n1.g.f25179c;
            m0 = kotlin.collections.c0.m0(dVar, O.getAnnotations());
            kotlin.reflect.y.internal.j0.l.x1.a.u(O, aVar2.a(m0));
            return aVar.g() ? O : f0.d(O, O.S0(true));
        }
        e0 o = o(n, d.d(kotlin.reflect.y.internal.j0.d.a.j0.k.COMMON, aVar.g(), null, 2, null));
        if (aVar.g()) {
            m0 m = this.a.d().o().m(z ? r1.OUT_VARIANCE : r1.INVARIANT, o, dVar);
            m.e(m, "c.module.builtIns.getArr…mponentType, annotations)");
            return m;
        }
        m0 m2 = this.a.d().o().m(r1.INVARIANT, o, dVar);
        m.e(m2, "c.module.builtIns.getArr…mponentType, annotations)");
        return f0.d(m2, this.a.d().o().m(r1.OUT_VARIANCE, o, dVar).S0(true));
    }

    public final e0 o(x xVar, kotlin.reflect.y.internal.j0.d.a.l0.m.a aVar) {
        e0 o;
        m.f(aVar, "attr");
        if (xVar instanceof kotlin.reflect.y.internal.j0.d.a.n0.v) {
            kotlin.reflect.y.internal.j0.b.i type = ((kotlin.reflect.y.internal.j0.d.a.n0.v) xVar).getType();
            m0 R = type != null ? this.a.d().o().R(type) : this.a.d().o().Z();
            m.e(R, "{\n                val pr…ns.unitType\n            }");
            return R;
        }
        if (xVar instanceof j) {
            return m((j) xVar, aVar);
        }
        if (xVar instanceof f) {
            return l(this, (f) xVar, aVar, false, 4, null);
        }
        if (xVar instanceof c0) {
            x C = ((c0) xVar).C();
            if (C != null && (o = o(C, aVar)) != null) {
                return o;
            }
            m0 y = this.a.d().o().y();
            m.e(y, "c.module.builtIns.defaultBound");
            return y;
        }
        if (xVar == null) {
            m0 y2 = this.a.d().o().y();
            m.e(y2, "c.module.builtIns.defaultBound");
            return y2;
        }
        throw new UnsupportedOperationException("Unsupported type: " + xVar);
    }
}
