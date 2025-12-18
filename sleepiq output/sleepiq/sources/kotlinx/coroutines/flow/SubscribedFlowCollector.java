package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.j.internal.ContinuationImpl;
import kotlin.coroutines.j.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import kotlin.u;
import okhttp3.HttpUrl;

/* compiled from: Share.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002BE\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012-\u0010\u0004\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005¢\u0006\u0002\b\tø\u0001\u0000¢\u0006\u0002\u0010\nJ\u0019\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00028\u0000H\u0096Aø\u0001\u0000¢\u0006\u0002\u0010\u000eJ\u0011\u0010\u000f\u001a\u00020\u0007H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0010R:\u0010\u0004\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005¢\u0006\u0002\b\tX\u0082\u0004ø\u0001\u0000¢\u0006\u0004\n\u0002\u0010\u000bR\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0011"}, d2 = {"Lkotlinx/coroutines/flow/SubscribedFlowCollector;", "T", "Lkotlinx/coroutines/flow/FlowCollector;", "collector", "action", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", HttpUrl.FRAGMENT_ENCODE_SET, HttpUrl.FRAGMENT_ENCODE_SET, "Lkotlin/ExtensionFunctionType;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/jvm/functions/Function2;)V", "Lkotlin/jvm/functions/Function2;", "emit", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onSubscription", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* renamed from: kotlinx.coroutines.z2.q, reason: from Kotlin metadata */
/* loaded from: classes3.dex */
public final class SubscribedFlowCollector<T> implements FlowCollector<T> {

    /* renamed from: f, reason: collision with root package name */
    private final FlowCollector<T> f25939f;

    /* renamed from: g, reason: collision with root package name */
    private final Function2<FlowCollector<? super T>, Continuation<? super u>, Object> f25940g;

    /* compiled from: Share.kt */
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.flow.SubscribedFlowCollector", f = "Share.kt", l = {419, 423}, m = "onSubscription")
    /* renamed from: kotlinx.coroutines.z2.q$a */
    static final class a extends ContinuationImpl {

        /* renamed from: f, reason: collision with root package name */
        Object f25941f;

        /* renamed from: g, reason: collision with root package name */
        Object f25942g;

        /* renamed from: h, reason: collision with root package name */
        /* synthetic */ Object f25943h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ SubscribedFlowCollector<T> f25944i;

        /* renamed from: j, reason: collision with root package name */
        int f25945j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(SubscribedFlowCollector<T> subscribedFlowCollector, Continuation<? super a> continuation) {
            super(continuation);
            this.f25944i = subscribedFlowCollector;
        }

        @Override // kotlin.coroutines.j.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f25943h = obj;
            this.f25945j |= Integer.MIN_VALUE;
            return this.f25944i.a(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [kotlinx.coroutines.flow.internal.h] */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(kotlin.coroutines.Continuation<? super kotlin.u> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof kotlinx.coroutines.flow.SubscribedFlowCollector.a
            if (r0 == 0) goto L13
            r0 = r7
            kotlinx.coroutines.z2.q$a r0 = (kotlinx.coroutines.flow.SubscribedFlowCollector.a) r0
            int r1 = r0.f25945j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f25945j = r1
            goto L18
        L13:
            kotlinx.coroutines.z2.q$a r0 = new kotlinx.coroutines.z2.q$a
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f25943h
            java.lang.Object r1 = kotlin.coroutines.intrinsics.b.c()
            int r2 = r0.f25945j
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L40
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.o.b(r7)
            goto L77
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L34:
            java.lang.Object r2 = r0.f25942g
            kotlinx.coroutines.flow.internal.h r2 = (kotlinx.coroutines.flow.internal.SafeCollector) r2
            java.lang.Object r4 = r0.f25941f
            kotlinx.coroutines.z2.q r4 = (kotlinx.coroutines.flow.SubscribedFlowCollector) r4
            kotlin.o.b(r7)     // Catch: java.lang.Throwable -> L7d
            goto L5e
        L40:
            kotlin.o.b(r7)
            kotlinx.coroutines.flow.internal.h r2 = new kotlinx.coroutines.flow.internal.h
            kotlinx.coroutines.z2.c<T> r7 = r6.f25939f
            kotlin.y.g r5 = r0.getL()
            r2.<init>(r7, r5)
            kotlin.a0.c.p<kotlinx.coroutines.z2.c<? super T>, kotlin.y.d<? super kotlin.u>, java.lang.Object> r7 = r6.f25940g     // Catch: java.lang.Throwable -> L7d
            r0.f25941f = r6     // Catch: java.lang.Throwable -> L7d
            r0.f25942g = r2     // Catch: java.lang.Throwable -> L7d
            r0.f25945j = r4     // Catch: java.lang.Throwable -> L7d
            java.lang.Object r7 = r7.invoke(r2, r0)     // Catch: java.lang.Throwable -> L7d
            if (r7 != r1) goto L5d
            return r1
        L5d:
            r4 = r6
        L5e:
            r2.releaseIntercepted()
            kotlinx.coroutines.z2.c<T> r7 = r4.f25939f
            boolean r2 = r7 instanceof kotlinx.coroutines.flow.SubscribedFlowCollector
            if (r2 == 0) goto L7a
            kotlinx.coroutines.z2.q r7 = (kotlinx.coroutines.flow.SubscribedFlowCollector) r7
            r2 = 0
            r0.f25941f = r2
            r0.f25942g = r2
            r0.f25945j = r3
            java.lang.Object r7 = r7.a(r0)
            if (r7 != r1) goto L77
            return r1
        L77:
            kotlin.u r7 = kotlin.u.a
            return r7
        L7a:
            kotlin.u r7 = kotlin.u.a
            return r7
        L7d:
            r7 = move-exception
            r2.releaseIntercepted()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.SubscribedFlowCollector.a(kotlin.y.d):java.lang.Object");
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public Object c(T t, Continuation<? super u> continuation) {
        return this.f25939f.c(t, continuation);
    }
}
