package kotlin.reflect.y.internal.j0.d.a.o0;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.c0;
import kotlin.collections.u;
import kotlin.collections.v;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.m;
import kotlin.reflect.jvm.internal.impl.descriptors.e1;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.descriptors.i1;
import kotlin.reflect.jvm.internal.impl.descriptors.n1.g;
import kotlin.reflect.jvm.internal.impl.descriptors.s;
import kotlin.reflect.jvm.internal.impl.descriptors.w0;
import kotlin.reflect.y.internal.j0.d.a.l0.g;
import kotlin.reflect.y.internal.j0.f.f;
import kotlin.reflect.y.internal.j0.l.e0;
import kotlin.reflect.y.internal.j0.l.l0;
import kotlin.reflect.y.internal.j0.l.n1;
import kotlin.reflect.y.internal.j0.l.q1;

/* compiled from: signatureEnhancement.kt */
/* loaded from: classes3.dex */
public final class l {
    private final kotlin.reflect.y.internal.j0.d.a.o0.d a;

    /* compiled from: signatureEnhancement.kt */
    static final class a extends Lambda implements Function1<q1, Boolean> {

        /* renamed from: f, reason: collision with root package name */
        public static final a f23665f = new a();

        a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(q1 q1Var) {
            h w = q1Var.O0().w();
            if (w == null) {
                return Boolean.FALSE;
            }
            f name = w.getName();
            kotlin.reflect.y.internal.j0.b.q.c cVar = kotlin.reflect.y.internal.j0.b.q.c.a;
            return Boolean.valueOf(m.a(name, cVar.h().g()) && m.a(kotlin.reflect.y.internal.j0.i.t.a.d(w), cVar.h()));
        }
    }

    /* compiled from: signatureEnhancement.kt */
    static final class b extends Lambda implements Function1<kotlin.reflect.jvm.internal.impl.descriptors.b, e0> {

        /* renamed from: f, reason: collision with root package name */
        public static final b f23666f = new b();

        b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final e0 invoke(kotlin.reflect.jvm.internal.impl.descriptors.b bVar) {
            m.f(bVar, "it");
            w0 m0 = bVar.m0();
            m.c(m0);
            e0 type = m0.getType();
            m.e(type, "it.extensionReceiverParameter!!.type");
            return type;
        }
    }

    /* compiled from: signatureEnhancement.kt */
    static final class c extends Lambda implements Function1<kotlin.reflect.jvm.internal.impl.descriptors.b, e0> {

        /* renamed from: f, reason: collision with root package name */
        public static final c f23667f = new c();

        c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final e0 invoke(kotlin.reflect.jvm.internal.impl.descriptors.b bVar) {
            m.f(bVar, "it");
            e0 returnType = bVar.getReturnType();
            m.c(returnType);
            return returnType;
        }
    }

    /* compiled from: signatureEnhancement.kt */
    static final class d extends Lambda implements Function1<kotlin.reflect.jvm.internal.impl.descriptors.b, e0> {

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ i1 f23668f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(i1 i1Var) {
            super(1);
            this.f23668f = i1Var;
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final e0 invoke(kotlin.reflect.jvm.internal.impl.descriptors.b bVar) {
            m.f(bVar, "it");
            e0 type = bVar.f().get(this.f23668f.g()).getType();
            m.e(type, "it.valueParameters[p.index].type");
            return type;
        }
    }

    /* compiled from: signatureEnhancement.kt */
    static final class e extends Lambda implements Function1<q1, Boolean> {

        /* renamed from: f, reason: collision with root package name */
        public static final e f23669f = new e();

        e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(q1 q1Var) {
            m.f(q1Var, "it");
            return Boolean.valueOf(q1Var instanceof l0);
        }
    }

    public l(kotlin.reflect.y.internal.j0.d.a.o0.d dVar) {
        m.f(dVar, "typeEnhancement");
        this.a = dVar;
    }

    private final boolean a(e0 e0Var) {
        return n1.c(e0Var, a.f23665f);
    }

    private final e0 b(kotlin.reflect.jvm.internal.impl.descriptors.b bVar, kotlin.reflect.jvm.internal.impl.descriptors.n1.a aVar, boolean z, g gVar, kotlin.reflect.y.internal.j0.d.a.b bVar2, q qVar, boolean z2, Function1<? super kotlin.reflect.jvm.internal.impl.descriptors.b, ? extends e0> function1) {
        n nVar = new n(aVar, z, gVar, bVar2, false, 16, null);
        e0 invoke = function1.invoke(bVar);
        Collection<? extends kotlin.reflect.jvm.internal.impl.descriptors.b> e2 = bVar.e();
        m.e(e2, "overriddenDescriptors");
        ArrayList arrayList = new ArrayList(v.u(e2, 10));
        for (kotlin.reflect.jvm.internal.impl.descriptors.b bVar3 : e2) {
            m.e(bVar3, "it");
            arrayList.add(function1.invoke(bVar3));
        }
        return c(nVar, invoke, arrayList, qVar, z2);
    }

    private final e0 c(n nVar, e0 e0Var, List<? extends e0> list, q qVar, boolean z) {
        return this.a.a(e0Var, nVar.b(e0Var, list, qVar, z), nVar.u());
    }

    static /* synthetic */ e0 d(l lVar, kotlin.reflect.jvm.internal.impl.descriptors.b bVar, kotlin.reflect.jvm.internal.impl.descriptors.n1.a aVar, boolean z, g gVar, kotlin.reflect.y.internal.j0.d.a.b bVar2, q qVar, boolean z2, Function1 function1, int i2, Object obj) {
        return lVar.b(bVar, aVar, z, gVar, bVar2, qVar, (i2 & 32) != 0 ? false : z2, function1);
    }

    static /* synthetic */ e0 e(l lVar, n nVar, e0 e0Var, List list, q qVar, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            qVar = null;
        }
        return lVar.c(nVar, e0Var, list, qVar, (i2 & 8) != 0 ? false : z);
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01f1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final <D extends kotlin.reflect.jvm.internal.impl.descriptors.b> D f(D r21, kotlin.reflect.y.internal.j0.d.a.l0.g r22) {
        /*
            Method dump skipped, instructions count: 634
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.y.internal.j0.d.a.o0.l.f(kotlin.reflect.jvm.internal.impl.descriptors.b, kotlin.f0.y.e.j0.d.a.l0.g):kotlin.reflect.jvm.internal.impl.descriptors.b");
    }

    private final e0 j(kotlin.reflect.jvm.internal.impl.descriptors.b bVar, i1 i1Var, g gVar, q qVar, boolean z, Function1<? super kotlin.reflect.jvm.internal.impl.descriptors.b, ? extends e0> function1) {
        g h2;
        return b(bVar, i1Var, false, (i1Var == null || (h2 = kotlin.reflect.y.internal.j0.d.a.l0.a.h(gVar, i1Var.getAnnotations())) == null) ? gVar : h2, kotlin.reflect.y.internal.j0.d.a.b.VALUE_PARAMETER, qVar, z, function1);
    }

    private final <D extends kotlin.reflect.jvm.internal.impl.descriptors.b> kotlin.reflect.jvm.internal.impl.descriptors.n1.g k(D d2, g gVar) {
        List<? extends kotlin.reflect.jvm.internal.impl.descriptors.n1.c> m0;
        h a2 = s.a(d2);
        if (a2 == null) {
            return d2.getAnnotations();
        }
        kotlin.reflect.y.internal.j0.d.a.l0.l.f fVar = a2 instanceof kotlin.reflect.y.internal.j0.d.a.l0.l.f ? (kotlin.reflect.y.internal.j0.d.a.l0.l.f) a2 : null;
        List<kotlin.reflect.y.internal.j0.d.a.n0.a> R0 = fVar != null ? fVar.R0() : null;
        if (R0 == null || R0.isEmpty()) {
            return d2.getAnnotations();
        }
        ArrayList arrayList = new ArrayList(v.u(R0, 10));
        Iterator<T> it = R0.iterator();
        while (it.hasNext()) {
            arrayList.add(new kotlin.reflect.y.internal.j0.d.a.l0.l.e(gVar, (kotlin.reflect.y.internal.j0.d.a.n0.a) it.next(), true));
        }
        g.a aVar = kotlin.reflect.jvm.internal.impl.descriptors.n1.g.f25179c;
        m0 = c0.m0(d2.getAnnotations(), arrayList);
        return aVar.a(m0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <D extends kotlin.reflect.jvm.internal.impl.descriptors.b> Collection<D> g(kotlin.reflect.y.internal.j0.d.a.l0.g gVar, Collection<? extends D> collection) {
        m.f(gVar, "c");
        m.f(collection, "platformSignatures");
        ArrayList arrayList = new ArrayList(v.u(collection, 10));
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(f((kotlin.reflect.jvm.internal.impl.descriptors.b) it.next(), gVar));
        }
        return arrayList;
    }

    public final e0 h(e0 e0Var, kotlin.reflect.y.internal.j0.d.a.l0.g gVar) {
        m.f(e0Var, "type");
        m.f(gVar, "context");
        e0 e2 = e(this, new n(null, false, gVar, kotlin.reflect.y.internal.j0.d.a.b.TYPE_USE, true), e0Var, u.j(), null, false, 12, null);
        return e2 == null ? e0Var : e2;
    }

    public final List<e0> i(e1 e1Var, List<? extends e0> list, kotlin.reflect.y.internal.j0.d.a.l0.g gVar) {
        e0 e2;
        m.f(e1Var, "typeParameter");
        m.f(list, "bounds");
        m.f(gVar, "context");
        ArrayList arrayList = new ArrayList(v.u(list, 10));
        for (e0 e0Var : list) {
            if (!kotlin.reflect.y.internal.j0.l.x1.a.b(e0Var, e.f23669f) && (e2 = e(this, new n(e1Var, false, gVar, kotlin.reflect.y.internal.j0.d.a.b.TYPE_PARAMETER_BOUNDS, false, 16, null), e0Var, u.j(), null, false, 12, null)) != null) {
                e0Var = e2;
            }
            arrayList.add(e0Var);
        }
        return arrayList;
    }
}
