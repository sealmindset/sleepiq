package kotlin.reflect.jvm.internal.impl.descriptors.r1.b;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* compiled from: ReflectJavaPackage.kt */
/* loaded from: classes2.dex */
public final class w extends p implements kotlin.reflect.y.internal.j0.d.a.n0.u {
    private final kotlin.reflect.y.internal.j0.f.c a;

    public w(kotlin.reflect.y.internal.j0.f.c cVar) {
        kotlin.jvm.internal.m.f(cVar, "fqName");
        this.a = cVar;
    }

    @Override // kotlin.reflect.y.internal.j0.d.a.n0.u
    public Collection<kotlin.reflect.y.internal.j0.d.a.n0.u> A() {
        return kotlin.collections.u.j();
    }

    @Override // kotlin.reflect.y.internal.j0.d.a.n0.d
    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public List<kotlin.reflect.y.internal.j0.d.a.n0.a> getAnnotations() {
        return kotlin.collections.u.j();
    }

    @Override // kotlin.reflect.y.internal.j0.d.a.n0.u
    public kotlin.reflect.y.internal.j0.f.c d() {
        return this.a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof w) && kotlin.jvm.internal.m.a(d(), ((w) obj).d());
    }

    public int hashCode() {
        return d().hashCode();
    }

    @Override // kotlin.reflect.y.internal.j0.d.a.n0.d
    public kotlin.reflect.y.internal.j0.d.a.n0.a l(kotlin.reflect.y.internal.j0.f.c cVar) {
        kotlin.jvm.internal.m.f(cVar, "fqName");
        return null;
    }

    @Override // kotlin.reflect.y.internal.j0.d.a.n0.d
    public boolean m() {
        return false;
    }

    @Override // kotlin.reflect.y.internal.j0.d.a.n0.u
    public Collection<kotlin.reflect.y.internal.j0.d.a.n0.g> q(Function1<? super kotlin.reflect.y.internal.j0.f.f, Boolean> function1) {
        kotlin.jvm.internal.m.f(function1, "nameFilter");
        return kotlin.collections.u.j();
    }

    public String toString() {
        return w.class.getName() + ": " + d();
    }
}
