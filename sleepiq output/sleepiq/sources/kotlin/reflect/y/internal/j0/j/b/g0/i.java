package kotlin.reflect.y.internal.j0.j.b.g0;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.c0;
import kotlin.collections.w0;
import kotlin.collections.z;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.m;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.descriptors.k0;
import kotlin.reflect.y.internal.j0.c.a;
import kotlin.reflect.y.internal.j0.c.b.b;
import kotlin.reflect.y.internal.j0.f.c;
import kotlin.reflect.y.internal.j0.f.f;
import kotlin.reflect.y.internal.j0.i.w.d;

/* compiled from: DeserializedPackageMemberScope.kt */
/* loaded from: classes3.dex */
public class i extends h {

    /* renamed from: g, reason: collision with root package name */
    private final k0 f24572g;

    /* renamed from: h, reason: collision with root package name */
    private final String f24573h;

    /* renamed from: i, reason: collision with root package name */
    private final c f24574i;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public i(kotlin.reflect.jvm.internal.impl.descriptors.k0 r17, kotlin.reflect.y.internal.j0.e.l r18, kotlin.reflect.y.internal.j0.e.z.c r19, kotlin.reflect.y.internal.j0.e.z.a r20, kotlin.reflect.y.internal.j0.j.b.g0.f r21, kotlin.reflect.y.internal.j0.j.b.k r22, java.lang.String r23, kotlin.jvm.functions.Function0<? extends java.util.Collection<kotlin.reflect.y.internal.j0.f.f>> r24) {
        /*
            r16 = this;
            r6 = r16
            r14 = r17
            r15 = r23
            java.lang.String r0 = "packageDescriptor"
            kotlin.jvm.internal.m.f(r14, r0)
            java.lang.String r0 = "proto"
            r1 = r18
            kotlin.jvm.internal.m.f(r1, r0)
            java.lang.String r0 = "nameResolver"
            r2 = r19
            kotlin.jvm.internal.m.f(r2, r0)
            java.lang.String r0 = "metadataVersion"
            r3 = r20
            kotlin.jvm.internal.m.f(r3, r0)
            java.lang.String r0 = "components"
            r4 = r22
            kotlin.jvm.internal.m.f(r4, r0)
            java.lang.String r0 = "debugName"
            kotlin.jvm.internal.m.f(r15, r0)
            java.lang.String r0 = "classNames"
            r5 = r24
            kotlin.jvm.internal.m.f(r5, r0)
            kotlin.f0.y.e.j0.e.z.g r10 = new kotlin.f0.y.e.j0.e.z.g
            kotlin.f0.y.e.j0.e.t r0 = r18.V()
            java.lang.String r7 = "proto.typeTable"
            kotlin.jvm.internal.m.e(r0, r7)
            r10.<init>(r0)
            kotlin.f0.y.e.j0.e.z.h$a r0 = kotlin.reflect.y.internal.j0.e.z.h.a
            kotlin.f0.y.e.j0.e.w r7 = r18.X()
            java.lang.String r8 = "proto.versionRequirementTable"
            kotlin.jvm.internal.m.e(r7, r8)
            kotlin.f0.y.e.j0.e.z.h r11 = r0.a(r7)
            r7 = r22
            r8 = r17
            r9 = r19
            r12 = r20
            r13 = r21
            kotlin.f0.y.e.j0.j.b.m r2 = r7.a(r8, r9, r10, r11, r12, r13)
            java.util.List r3 = r18.O()
            java.lang.String r0 = "proto.functionList"
            kotlin.jvm.internal.m.e(r3, r0)
            java.util.List r4 = r18.R()
            java.lang.String r0 = "proto.propertyList"
            kotlin.jvm.internal.m.e(r4, r0)
            java.util.List r7 = r18.U()
            java.lang.String r0 = "proto.typeAliasList"
            kotlin.jvm.internal.m.e(r7, r0)
            r0 = r16
            r1 = r2
            r2 = r3
            r3 = r4
            r4 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f24572g = r14
            r6.f24573h = r15
            kotlin.f0.y.e.j0.f.c r0 = r17.d()
            r6.f24574i = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.y.internal.j0.j.b.g0.i.<init>(kotlin.reflect.jvm.internal.impl.descriptors.k0, kotlin.f0.y.e.j0.e.l, kotlin.f0.y.e.j0.e.z.c, kotlin.f0.y.e.j0.e.z.a, kotlin.f0.y.e.j0.j.b.g0.f, kotlin.f0.y.e.j0.j.b.k, java.lang.String, kotlin.a0.c.a):void");
    }

    @Override // kotlin.reflect.y.internal.j0.j.b.g0.h, kotlin.reflect.y.internal.j0.i.w.i, kotlin.reflect.y.internal.j0.i.w.k
    public h f(f fVar, b bVar) {
        m.f(fVar, "name");
        m.f(bVar, "location");
        z(fVar, bVar);
        return super.f(fVar, bVar);
    }

    @Override // kotlin.reflect.y.internal.j0.j.b.g0.h
    protected void i(Collection<kotlin.reflect.jvm.internal.impl.descriptors.m> collection, Function1<? super f, Boolean> function1) {
        m.f(collection, "result");
        m.f(function1, "nameFilter");
    }

    @Override // kotlin.reflect.y.internal.j0.j.b.g0.h
    protected kotlin.reflect.y.internal.j0.f.b m(f fVar) {
        m.f(fVar, "name");
        return new kotlin.reflect.y.internal.j0.f.b(this.f24574i, fVar);
    }

    @Override // kotlin.reflect.y.internal.j0.j.b.g0.h
    protected Set<f> s() {
        Set<f> d2;
        d2 = w0.d();
        return d2;
    }

    @Override // kotlin.reflect.y.internal.j0.j.b.g0.h
    protected Set<f> t() {
        Set<f> d2;
        d2 = w0.d();
        return d2;
    }

    public String toString() {
        return this.f24573h;
    }

    @Override // kotlin.reflect.y.internal.j0.j.b.g0.h
    protected Set<f> u() {
        Set<f> d2;
        d2 = w0.d();
        return d2;
    }

    @Override // kotlin.reflect.y.internal.j0.j.b.g0.h
    protected boolean w(f fVar) {
        boolean z;
        m.f(fVar, "name");
        if (super.w(fVar)) {
            return true;
        }
        Iterable<kotlin.reflect.jvm.internal.impl.descriptors.o1.b> k2 = p().c().k();
        if (!(k2 instanceof Collection) || !((Collection) k2).isEmpty()) {
            Iterator<kotlin.reflect.jvm.internal.impl.descriptors.o1.b> it = k2.iterator();
            while (it.hasNext()) {
                if (it.next().b(this.f24574i, fVar)) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        return z;
    }

    @Override // kotlin.reflect.y.internal.j0.i.w.i, kotlin.reflect.y.internal.j0.i.w.k
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public List<kotlin.reflect.jvm.internal.impl.descriptors.m> g(d dVar, Function1<? super f, Boolean> function1) {
        m.f(dVar, "kindFilter");
        m.f(function1, "nameFilter");
        Collection<kotlin.reflect.jvm.internal.impl.descriptors.m> j2 = j(dVar, function1, kotlin.reflect.y.internal.j0.c.b.d.WHEN_GET_ALL_DESCRIPTORS);
        Iterable<kotlin.reflect.jvm.internal.impl.descriptors.o1.b> k2 = p().c().k();
        ArrayList arrayList = new ArrayList();
        Iterator<kotlin.reflect.jvm.internal.impl.descriptors.o1.b> it = k2.iterator();
        while (it.hasNext()) {
            z.z(arrayList, it.next().a(this.f24574i));
        }
        return c0.o0(j2, arrayList);
    }

    public void z(f fVar, b bVar) {
        m.f(fVar, "name");
        m.f(bVar, "location");
        a.b(p().c().o(), bVar, this.f24572g, fVar);
    }
}
