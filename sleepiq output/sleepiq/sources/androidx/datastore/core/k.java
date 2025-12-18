package androidx.datastore.core;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.j.internal.DebugMetadata;
import kotlin.coroutines.j.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.u;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ClosedSendChannelException;

/* compiled from: SimpleActor.kt */
/* loaded from: classes.dex */
public final class k<T> {
    private final CoroutineScope a;

    /* renamed from: b, reason: collision with root package name */
    private final Function2<T, Continuation<? super u>, Object> f1145b;

    /* renamed from: c, reason: collision with root package name */
    private final Channel<T> f1146c;

    /* renamed from: d, reason: collision with root package name */
    private final AtomicInteger f1147d;

    /* compiled from: SimpleActor.kt */
    static final class a extends Lambda implements Function1<Throwable, u> {

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function1<Throwable, u> f1148f;

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ k<T> f1149g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ Function2<T, Throwable, u> f1150h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(Function1<? super Throwable, u> function1, k<T> kVar, Function2<? super T, ? super Throwable, u> function2) {
            super(1);
            this.f1148f = function1;
            this.f1149g = kVar;
            this.f1150h = function2;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ u invoke(Throwable th) {
            invoke2(th);
            return u.a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Throwable th) {
            u uVar;
            this.f1148f.invoke(th);
            ((k) this.f1149g).f1146c.c(th);
            do {
                Object f2 = ChannelResult.f(((k) this.f1149g).f1146c.a());
                if (f2 == null) {
                    uVar = null;
                } else {
                    this.f1150h.invoke(f2, th);
                    uVar = u.a;
                }
            } while (uVar != null);
        }
    }

    /* compiled from: SimpleActor.kt */
    @DebugMetadata(c = "androidx.datastore.core.SimpleActor$offer$2", f = "SimpleActor.kt", l = {122, 122}, m = "invokeSuspend")
    static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super u>, Object> {

        /* renamed from: f, reason: collision with root package name */
        Object f1151f;

        /* renamed from: g, reason: collision with root package name */
        int f1152g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ k<T> f1153h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(k<T> kVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f1153h = kVar;
        }

        @Override // kotlin.coroutines.j.internal.BaseContinuationImpl
        public final Continuation<u> create(Object obj, Continuation<?> continuation) {
            return new b(this.f1153h, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super u> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(u.a);
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x005a A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:12:0x005b  */
        /* JADX WARN: Removed duplicated region for block: B:15:0x006b A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:16:0x006c  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x007a  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x006c -> B:6:0x006e). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.j.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.b.c()
                int r1 = r7.f1152g
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L26
                if (r1 == r3) goto L1b
                if (r1 != r2) goto L13
                kotlin.o.b(r8)
                r8 = r7
                goto L6e
            L13:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L1b:
                java.lang.Object r1 = r7.f1151f
                kotlin.a0.c.p r1 = (kotlin.jvm.functions.Function2) r1
                kotlin.o.b(r8)
                r4 = r1
                r1 = r0
                r0 = r7
                goto L60
            L26:
                kotlin.o.b(r8)
                androidx.datastore.core.k<T> r8 = r7.f1153h
                java.util.concurrent.atomic.AtomicInteger r8 = androidx.datastore.core.k.c(r8)
                int r8 = r8.get()
                if (r8 <= 0) goto L37
                r8 = 1
                goto L38
            L37:
                r8 = 0
            L38:
                if (r8 == 0) goto L7d
                r8 = r7
            L3b:
                androidx.datastore.core.k<T> r1 = r8.f1153h
                kotlinx.coroutines.o0 r1 = androidx.datastore.core.k.d(r1)
                kotlinx.coroutines.p0.b(r1)
                androidx.datastore.core.k<T> r1 = r8.f1153h
                kotlin.a0.c.p r1 = androidx.datastore.core.k.a(r1)
                androidx.datastore.core.k<T> r4 = r8.f1153h
                kotlinx.coroutines.channels.f r4 = androidx.datastore.core.k.b(r4)
                r8.f1151f = r1
                r8.f1152g = r3
                java.lang.Object r4 = r4.b(r8)
                if (r4 != r0) goto L5b
                return r0
            L5b:
                r6 = r0
                r0 = r8
                r8 = r4
                r4 = r1
                r1 = r6
            L60:
                r5 = 0
                r0.f1151f = r5
                r0.f1152g = r2
                java.lang.Object r8 = r4.invoke(r8, r0)
                if (r8 != r1) goto L6c
                return r1
            L6c:
                r8 = r0
                r0 = r1
            L6e:
                androidx.datastore.core.k<T> r1 = r8.f1153h
                java.util.concurrent.atomic.AtomicInteger r1 = androidx.datastore.core.k.c(r1)
                int r1 = r1.decrementAndGet()
                if (r1 != 0) goto L3b
                kotlin.u r8 = kotlin.u.a
                return r8
            L7d:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "Check failed."
                java.lang.String r0 = r0.toString()
                r8.<init>(r0)
                goto L8a
            L89:
                throw r8
            L8a:
                goto L89
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.k.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public k(CoroutineScope coroutineScope, Function1<? super Throwable, u> function1, Function2<? super T, ? super Throwable, u> function2, Function2<? super T, ? super Continuation<? super u>, ? extends Object> function22) {
        kotlin.jvm.internal.m.f(coroutineScope, "scope");
        kotlin.jvm.internal.m.f(function1, "onComplete");
        kotlin.jvm.internal.m.f(function2, "onUndeliveredElement");
        kotlin.jvm.internal.m.f(function22, "consumeMessage");
        this.a = coroutineScope;
        this.f1145b = function22;
        this.f1146c = kotlinx.coroutines.channels.g.b(Integer.MAX_VALUE, null, null, 6, null);
        this.f1147d = new AtomicInteger(0);
        Job job = (Job) coroutineScope.getF25795f().get(Job.f25890e);
        if (job == null) {
            return;
        }
        job.m(new a(function1, this, function2));
    }

    public final void e(T t) {
        Object d2 = this.f1146c.d(t);
        if (d2 instanceof ChannelResult.Closed) {
            Throwable e2 = ChannelResult.e(d2);
            if (e2 != null) {
                throw e2;
            }
            throw new ClosedSendChannelException("Channel was closed normally");
        }
        if (!ChannelResult.h(d2)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (this.f1147d.getAndIncrement() == 0) {
            kotlinx.coroutines.j.b(this.a, null, null, new b(this, null), 3, null);
        }
    }
}
