package kotlin.reflect.jvm.internal.impl.descriptors;

/* compiled from: Modality.kt */
/* loaded from: classes2.dex */
public enum d0 {
    FINAL,
    SEALED,
    OPEN,
    ABSTRACT;


    /* renamed from: f, reason: collision with root package name */
    public static final a f25129f = new a(null);

    /* compiled from: Modality.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final d0 a(boolean z, boolean z2, boolean z3) {
            return z ? d0.SEALED : z2 ? d0.ABSTRACT : z3 ? d0.OPEN : d0.FINAL;
        }
    }
}
