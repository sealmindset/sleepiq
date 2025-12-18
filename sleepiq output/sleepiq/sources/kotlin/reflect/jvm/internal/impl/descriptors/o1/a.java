package kotlin.reflect.jvm.internal.impl.descriptors.o1;

import java.util.Collection;
import kotlin.collections.u;
import kotlin.jvm.internal.m;
import kotlin.reflect.jvm.internal.impl.descriptors.y0;
import kotlin.reflect.y.internal.j0.f.f;
import kotlin.reflect.y.internal.j0.l.e0;

/* compiled from: AdditionalClassPartsProvider.kt */
/* loaded from: classes2.dex */
public interface a {

    /* compiled from: AdditionalClassPartsProvider.kt */
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.o1.a$a, reason: collision with other inner class name */
    public static final class C0408a implements a {
        public static final C0408a a = new C0408a();

        private C0408a() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.o1.a
        public Collection<kotlin.reflect.jvm.internal.impl.descriptors.d> a(kotlin.reflect.jvm.internal.impl.descriptors.e eVar) {
            m.f(eVar, "classDescriptor");
            return u.j();
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.o1.a
        public Collection<y0> b(f fVar, kotlin.reflect.jvm.internal.impl.descriptors.e eVar) {
            m.f(fVar, "name");
            m.f(eVar, "classDescriptor");
            return u.j();
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.o1.a
        public Collection<e0> d(kotlin.reflect.jvm.internal.impl.descriptors.e eVar) {
            m.f(eVar, "classDescriptor");
            return u.j();
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.o1.a
        public Collection<f> e(kotlin.reflect.jvm.internal.impl.descriptors.e eVar) {
            m.f(eVar, "classDescriptor");
            return u.j();
        }
    }

    Collection<kotlin.reflect.jvm.internal.impl.descriptors.d> a(kotlin.reflect.jvm.internal.impl.descriptors.e eVar);

    Collection<y0> b(f fVar, kotlin.reflect.jvm.internal.impl.descriptors.e eVar);

    Collection<e0> d(kotlin.reflect.jvm.internal.impl.descriptors.e eVar);

    Collection<f> e(kotlin.reflect.jvm.internal.impl.descriptors.e eVar);
}
