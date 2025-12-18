package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.j.internal.ContinuationImpl;
import kotlin.coroutines.j.internal.DebugMetadata;
import kotlin.u;
import okhttp3.HttpUrl;

/* compiled from: Flow.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u001f\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\tJ\u001f\u0010\n\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\bH¦@ø\u0001\u0000¢\u0006\u0002\u0010\t\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, d2 = {"Lkotlinx/coroutines/flow/AbstractFlow;", "T", "Lkotlinx/coroutines/flow/Flow;", "Lkotlinx/coroutines/flow/CancellableFlow;", "()V", "collect", HttpUrl.FRAGMENT_ENCODE_SET, "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "collectSafely", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* renamed from: kotlinx.coroutines.z2.a, reason: from Kotlin metadata */
/* loaded from: classes3.dex */
public abstract class AbstractFlow<T> implements Flow<T> {

    /* compiled from: Flow.kt */
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.flow.AbstractFlow", f = "Flow.kt", l = {230}, m = "collect")
    /* renamed from: kotlinx.coroutines.z2.a$a */
    static final class a extends ContinuationImpl {

        /* renamed from: f, reason: collision with root package name */
        Object f25895f;

        /* renamed from: g, reason: collision with root package name */
        /* synthetic */ Object f25896g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ AbstractFlow<T> f25897h;

        /* renamed from: i, reason: collision with root package name */
        int f25898i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(AbstractFlow<T> abstractFlow, Continuation<? super a> continuation) {
            super(continuation);
            this.f25897h = abstractFlow;
        }

        @Override // kotlin.coroutines.j.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f25896g = obj;
            this.f25898i |= Integer.MIN_VALUE;
            return this.f25897h.a(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // kotlinx.coroutines.flow.Flow
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(kotlinx.coroutines.flow.FlowCollector<? super T> r6, kotlin.coroutines.Continuation<? super kotlin.u> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof kotlinx.coroutines.flow.AbstractFlow.a
            if (r0 == 0) goto L13
            r0 = r7
            kotlinx.coroutines.z2.a$a r0 = (kotlinx.coroutines.flow.AbstractFlow.a) r0
            int r1 = r0.f25898i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f25898i = r1
            goto L18
        L13:
            kotlinx.coroutines.z2.a$a r0 = new kotlinx.coroutines.z2.a$a
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f25896g
            java.lang.Object r1 = kotlin.coroutines.intrinsics.b.c()
            int r2 = r0.f25898i
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r6 = r0.f25895f
            kotlinx.coroutines.flow.internal.h r6 = (kotlinx.coroutines.flow.internal.SafeCollector) r6
            kotlin.o.b(r7)     // Catch: java.lang.Throwable -> L2d
            goto L4f
        L2d:
            r7 = move-exception
            goto L59
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            kotlin.o.b(r7)
            kotlinx.coroutines.flow.internal.h r7 = new kotlinx.coroutines.flow.internal.h
            kotlin.y.g r2 = r0.getL()
            r7.<init>(r6, r2)
            r0.f25895f = r7     // Catch: java.lang.Throwable -> L55
            r0.f25898i = r3     // Catch: java.lang.Throwable -> L55
            java.lang.Object r6 = r5.b(r7, r0)     // Catch: java.lang.Throwable -> L55
            if (r6 != r1) goto L4e
            return r1
        L4e:
            r6 = r7
        L4f:
            r6.releaseIntercepted()
            kotlin.u r6 = kotlin.u.a
            return r6
        L55:
            r6 = move-exception
            r4 = r7
            r7 = r6
            r6 = r4
        L59:
            r6.releaseIntercepted()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.AbstractFlow.a(kotlinx.coroutines.z2.c, kotlin.y.d):java.lang.Object");
    }

    public abstract Object b(FlowCollector<? super T> flowCollector, Continuation<? super u> continuation);
}
