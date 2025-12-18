package kotlin.reflect.y.internal.j0.l.t1;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.u;
import kotlin.collections.v;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.g0;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.m;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.y.internal.j0.i.q.a.c;
import kotlin.reflect.y.internal.j0.i.r.p;
import kotlin.reflect.y.internal.j0.l.d0;
import kotlin.reflect.y.internal.j0.l.e0;
import kotlin.reflect.y.internal.j0.l.e1;
import kotlin.reflect.y.internal.j0.l.f0;
import kotlin.reflect.y.internal.j0.l.g1;
import kotlin.reflect.y.internal.j0.l.h;
import kotlin.reflect.y.internal.j0.l.m0;
import kotlin.reflect.y.internal.j0.l.n1;
import kotlin.reflect.y.internal.j0.l.p1;
import kotlin.reflect.y.internal.j0.l.q1;
import kotlin.reflect.y.internal.j0.l.r1;
import kotlin.reflect.y.internal.j0.l.y;

/* compiled from: KotlinTypePreparator.kt */
/* loaded from: classes3.dex */
public abstract class f extends h {

    /* compiled from: KotlinTypePreparator.kt */
    public static final class a extends f {
        public static final a a = new a();

        private a() {
        }
    }

    /* compiled from: KotlinTypePreparator.kt */
    /* synthetic */ class b extends i implements Function1<kotlin.reflect.y.internal.j0.l.w1.i, q1> {
        b(Object obj) {
            super(1, obj);
        }

        @Override // kotlin.jvm.internal.c, kotlin.reflect.KCallable
        /* renamed from: getName */
        public final String getM() {
            return "prepareType";
        }

        @Override // kotlin.jvm.internal.c
        public final KDeclarationContainer getOwner() {
            return g0.b(f.class);
        }

        @Override // kotlin.jvm.internal.c
        public final String getSignature() {
            return "prepareType(Lorg/jetbrains/kotlin/types/model/KotlinTypeMarker;)Lorg/jetbrains/kotlin/types/UnwrappedType;";
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: u, reason: merged with bridge method [inline-methods] */
        public final q1 invoke(kotlin.reflect.y.internal.j0.l.w1.i iVar) {
            m.f(iVar, "p0");
            return ((f) this.receiver).a(iVar);
        }
    }

    private final m0 c(m0 m0Var) {
        e0 type;
        e1 O0 = m0Var.O0();
        boolean z = false;
        d0 d0Var = null;
        r5 = null;
        q1 q1Var = null;
        if (O0 instanceof c) {
            c cVar = (c) O0;
            g1 f2 = cVar.f();
            if (!(f2.a() == r1.IN_VARIANCE)) {
                f2 = null;
            }
            if (f2 != null && (type = f2.getType()) != null) {
                q1Var = type.R0();
            }
            q1 q1Var2 = q1Var;
            if (cVar.h() == null) {
                g1 f3 = cVar.f();
                Collection<e0> a2 = cVar.a();
                ArrayList arrayList = new ArrayList(v.u(a2, 10));
                Iterator<T> it = a2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((e0) it.next()).R0());
                }
                cVar.j(new j(f3, arrayList, null, 4, null));
            }
            kotlin.reflect.y.internal.j0.l.w1.b bVar = kotlin.reflect.y.internal.j0.l.w1.b.FOR_SUBTYPING;
            j h2 = cVar.h();
            m.c(h2);
            return new i(bVar, h2, q1Var2, m0Var.N0(), m0Var.P0(), false, 32, null);
        }
        if (O0 instanceof p) {
            Collection<e0> a3 = ((p) O0).a();
            ArrayList arrayList2 = new ArrayList(v.u(a3, 10));
            Iterator<T> it2 = a3.iterator();
            while (it2.hasNext()) {
                e0 p = n1.p((e0) it2.next(), m0Var.P0());
                m.e(p, "makeNullableAsSpecified(it, type.isMarkedNullable)");
                arrayList2.add(p);
            }
            return f0.j(m0Var.N0(), new d0(arrayList2), u.j(), false, m0Var.q());
        }
        if (!(O0 instanceof d0) || !m0Var.P0()) {
            return m0Var;
        }
        d0 d0Var2 = (d0) O0;
        Collection<e0> a4 = d0Var2.a();
        ArrayList arrayList3 = new ArrayList(v.u(a4, 10));
        Iterator<T> it3 = a4.iterator();
        while (it3.hasNext()) {
            arrayList3.add(kotlin.reflect.y.internal.j0.l.x1.a.t((e0) it3.next()));
            z = true;
        }
        if (z) {
            e0 i2 = d0Var2.i();
            d0Var = new d0(arrayList3).m(i2 != null ? kotlin.reflect.y.internal.j0.l.x1.a.t(i2) : null);
        }
        if (d0Var != null) {
            d0Var2 = d0Var;
        }
        return d0Var2.h();
    }

    @Override // kotlin.reflect.y.internal.j0.l.h
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public q1 a(kotlin.reflect.y.internal.j0.l.w1.i iVar) {
        q1 d2;
        m.f(iVar, "type");
        if (!(iVar instanceof e0)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        q1 R0 = ((e0) iVar).R0();
        if (R0 instanceof m0) {
            d2 = c((m0) R0);
        } else {
            if (!(R0 instanceof y)) {
                throw new NoWhenBranchMatchedException();
            }
            y yVar = (y) R0;
            m0 c2 = c(yVar.W0());
            m0 c3 = c(yVar.X0());
            d2 = (c2 == yVar.W0() && c3 == yVar.X0()) ? R0 : f0.d(c2, c3);
        }
        return p1.c(d2, R0, new b(this));
    }
}
