package androidx.datastore.core;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.j.internal.ContinuationImpl;
import kotlin.coroutines.j.internal.DebugMetadata;
import kotlin.coroutines.j.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.f0;
import kotlin.u;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.y;

/* compiled from: SingleProcessDataStore.kt */
/* loaded from: classes.dex */
public final class l<T> implements androidx.datastore.core.e<T> {
    public static final a a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private static final Set<String> f1154b = new LinkedHashSet();

    /* renamed from: c, reason: collision with root package name */
    private static final Object f1155c = new Object();

    /* renamed from: d, reason: collision with root package name */
    private final Function0<File> f1156d;

    /* renamed from: e, reason: collision with root package name */
    private final androidx.datastore.core.j<T> f1157e;

    /* renamed from: f, reason: collision with root package name */
    private final androidx.datastore.core.a<T> f1158f;

    /* renamed from: g, reason: collision with root package name */
    private final CoroutineScope f1159g;

    /* renamed from: h, reason: collision with root package name */
    private final Flow<T> f1160h;

    /* renamed from: i, reason: collision with root package name */
    private final String f1161i;

    /* renamed from: j, reason: collision with root package name */
    private final Lazy f1162j;

    /* renamed from: k, reason: collision with root package name */
    private final MutableStateFlow<androidx.datastore.core.m<T>> f1163k;
    private List<? extends Function2<? super androidx.datastore.core.h<T>, ? super Continuation<? super u>, ? extends Object>> l;
    private final androidx.datastore.core.k<b<T>> m;

    /* compiled from: SingleProcessDataStore.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final Set<String> a() {
            return l.f1154b;
        }

        public final Object b() {
            return l.f1155c;
        }
    }

    /* compiled from: SingleProcessDataStore.kt */
    private static abstract class b<T> {

        /* compiled from: SingleProcessDataStore.kt */
        public static final class a<T> extends b<T> {
            private final androidx.datastore.core.m<T> a;

            public a(androidx.datastore.core.m<T> mVar) {
                super(null);
                this.a = mVar;
            }

            public androidx.datastore.core.m<T> a() {
                return this.a;
            }
        }

        /* compiled from: SingleProcessDataStore.kt */
        /* renamed from: androidx.datastore.core.l$b$b, reason: collision with other inner class name */
        public static final class C0029b<T> extends b<T> {
            private final Function2<T, Continuation<? super T>, Object> a;

            /* renamed from: b, reason: collision with root package name */
            private final CompletableDeferred<T> f1164b;

            /* renamed from: c, reason: collision with root package name */
            private final androidx.datastore.core.m<T> f1165c;

            /* renamed from: d, reason: collision with root package name */
            private final CoroutineContext f1166d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0029b(Function2<? super T, ? super Continuation<? super T>, ? extends Object> function2, CompletableDeferred<T> completableDeferred, androidx.datastore.core.m<T> mVar, CoroutineContext coroutineContext) {
                super(null);
                kotlin.jvm.internal.m.f(function2, "transform");
                kotlin.jvm.internal.m.f(completableDeferred, "ack");
                kotlin.jvm.internal.m.f(coroutineContext, "callerContext");
                this.a = function2;
                this.f1164b = completableDeferred;
                this.f1165c = mVar;
                this.f1166d = coroutineContext;
            }

            public final CompletableDeferred<T> a() {
                return this.f1164b;
            }

            public final CoroutineContext b() {
                return this.f1166d;
            }

            public androidx.datastore.core.m<T> c() {
                return this.f1165c;
            }

            public final Function2<T, Continuation<? super T>, Object> d() {
                return this.a;
            }
        }

        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* compiled from: SingleProcessDataStore.kt */
    private static final class c extends OutputStream {

        /* renamed from: f, reason: collision with root package name */
        private final FileOutputStream f1167f;

        public c(FileOutputStream fileOutputStream) {
            kotlin.jvm.internal.m.f(fileOutputStream, "fileOutputStream");
            this.f1167f = fileOutputStream;
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
            this.f1167f.flush();
        }

        @Override // java.io.OutputStream
        public void write(int i2) {
            this.f1167f.write(i2);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr) {
            kotlin.jvm.internal.m.f(bArr, "b");
            this.f1167f.write(bArr);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i2, int i3) {
            kotlin.jvm.internal.m.f(bArr, "bytes");
            this.f1167f.write(bArr, i2, i3);
        }
    }

    /* compiled from: SingleProcessDataStore.kt */
    static final class d extends Lambda implements Function1<Throwable, u> {

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ l<T> f1168f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(l<T> lVar) {
            super(1);
            this.f1168f = lVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ u invoke(Throwable th) {
            invoke2(th);
            return u.a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Throwable th) {
            if (th != null) {
                ((l) this.f1168f).f1163k.setValue(new androidx.datastore.core.g(th));
            }
            a aVar = l.a;
            Object b2 = aVar.b();
            l<T> lVar = this.f1168f;
            synchronized (b2) {
                aVar.a().remove(lVar.r().getAbsolutePath());
                u uVar = u.a;
            }
        }
    }

    /* compiled from: SingleProcessDataStore.kt */
    static final class e extends Lambda implements Function2<b<T>, Throwable, u> {

        /* renamed from: f, reason: collision with root package name */
        public static final e f1169f = new e();

        e() {
            super(2);
        }

        public final void b(b<T> bVar, Throwable th) {
            kotlin.jvm.internal.m.f(bVar, "msg");
            if (bVar instanceof b.C0029b) {
                CompletableDeferred<T> a = ((b.C0029b) bVar).a();
                if (th == null) {
                    th = new CancellationException("DataStore scope was cancelled before updateData could complete");
                }
                a.A(th);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ u invoke(Object obj, Throwable th) {
            b((b) obj, th);
            return u.a;
        }
    }

    /* compiled from: SingleProcessDataStore.kt */
    @DebugMetadata(c = "androidx.datastore.core.SingleProcessDataStore$actor$3", f = "SingleProcessDataStore.kt", l = {239, 242}, m = "invokeSuspend")
    static final class f extends SuspendLambda implements Function2<b<T>, Continuation<? super u>, Object> {

        /* renamed from: f, reason: collision with root package name */
        int f1170f;

        /* renamed from: g, reason: collision with root package name */
        /* synthetic */ Object f1171g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ l<T> f1172h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(l<T> lVar, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f1172h = lVar;
        }

        @Override // kotlin.coroutines.j.internal.BaseContinuationImpl
        public final Continuation<u> create(Object obj, Continuation<?> continuation) {
            f fVar = new f(this.f1172h, continuation);
            fVar.f1171g = obj;
            return fVar;
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public final Object invoke(b<T> bVar, Continuation<? super u> continuation) {
            return ((f) create(bVar, continuation)).invokeSuspend(u.a);
        }

        @Override // kotlin.coroutines.j.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object c2;
            c2 = kotlin.coroutines.intrinsics.d.c();
            int i2 = this.f1170f;
            if (i2 == 0) {
                kotlin.o.b(obj);
                b bVar = (b) this.f1171g;
                if (bVar instanceof b.a) {
                    this.f1170f = 1;
                    if (this.f1172h.s((b.a) bVar, this) == c2) {
                        return c2;
                    }
                } else if (bVar instanceof b.C0029b) {
                    this.f1170f = 2;
                    if (this.f1172h.t((b.C0029b) bVar, this) == c2) {
                        return c2;
                    }
                }
            } else {
                if (i2 != 1 && i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.o.b(obj);
            }
            return u.a;
        }
    }

    /* compiled from: SingleProcessDataStore.kt */
    @DebugMetadata(c = "androidx.datastore.core.SingleProcessDataStore$data$1", f = "SingleProcessDataStore.kt", l = {117}, m = "invokeSuspend")
    static final class g extends SuspendLambda implements Function2<FlowCollector<? super T>, Continuation<? super u>, Object> {

        /* renamed from: f, reason: collision with root package name */
        int f1173f;

        /* renamed from: g, reason: collision with root package name */
        private /* synthetic */ Object f1174g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ l<T> f1175h;

        /* compiled from: SingleProcessDataStore.kt */
        @DebugMetadata(c = "androidx.datastore.core.SingleProcessDataStore$data$1$1", f = "SingleProcessDataStore.kt", l = {}, m = "invokeSuspend")
        static final class a extends SuspendLambda implements Function2<androidx.datastore.core.m<T>, Continuation<? super Boolean>, Object> {

            /* renamed from: f, reason: collision with root package name */
            int f1176f;

            /* renamed from: g, reason: collision with root package name */
            /* synthetic */ Object f1177g;

            /* renamed from: h, reason: collision with root package name */
            final /* synthetic */ androidx.datastore.core.m<T> f1178h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(androidx.datastore.core.m<T> mVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f1178h = mVar;
            }

            @Override // kotlin.coroutines.j.internal.BaseContinuationImpl
            public final Continuation<u> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f1178h, continuation);
                aVar.f1177g = obj;
                return aVar;
            }

            @Override // kotlin.jvm.functions.Function2
            /* renamed from: i, reason: merged with bridge method [inline-methods] */
            public final Object invoke(androidx.datastore.core.m<T> mVar, Continuation<? super Boolean> continuation) {
                return ((a) create(mVar, continuation)).invokeSuspend(u.a);
            }

            @Override // kotlin.coroutines.j.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                kotlin.coroutines.intrinsics.d.c();
                if (this.f1176f != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.o.b(obj);
                androidx.datastore.core.m<T> mVar = (androidx.datastore.core.m) this.f1177g;
                androidx.datastore.core.m<T> mVar2 = this.f1178h;
                boolean z = false;
                if (!(mVar2 instanceof androidx.datastore.core.b) && !(mVar2 instanceof androidx.datastore.core.g) && mVar == mVar2) {
                    z = true;
                }
                return kotlin.coroutines.j.internal.b.a(z);
            }
        }

        /* compiled from: SafeCollector.common.kt */
        public static final class b implements Flow<T> {

            /* renamed from: f, reason: collision with root package name */
            final /* synthetic */ Flow f1179f;

            /* compiled from: Collect.kt */
            public static final class a implements FlowCollector<androidx.datastore.core.m<T>> {

                /* renamed from: f, reason: collision with root package name */
                final /* synthetic */ FlowCollector f1180f;

                @DebugMetadata(c = "androidx.datastore.core.SingleProcessDataStore$data$1$invokeSuspend$$inlined$map$1$2", f = "SingleProcessDataStore.kt", l = {137}, m = "emit")
                /* renamed from: androidx.datastore.core.l$g$b$a$a, reason: collision with other inner class name */
                public static final class C0030a extends ContinuationImpl {

                    /* renamed from: f, reason: collision with root package name */
                    /* synthetic */ Object f1181f;

                    /* renamed from: g, reason: collision with root package name */
                    int f1182g;

                    public C0030a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.j.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.f1181f = obj;
                        this.f1182g |= Integer.MIN_VALUE;
                        return a.this.c(null, this);
                    }
                }

                public a(FlowCollector flowCollector) {
                    this.f1180f = flowCollector;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public java.lang.Object c(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof androidx.datastore.core.l.g.b.a.C0030a
                        if (r0 == 0) goto L13
                        r0 = r6
                        androidx.datastore.core.l$g$b$a$a r0 = (androidx.datastore.core.l.g.b.a.C0030a) r0
                        int r1 = r0.f1182g
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.f1182g = r1
                        goto L18
                    L13:
                        androidx.datastore.core.l$g$b$a$a r0 = new androidx.datastore.core.l$g$b$a$a
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.f1181f
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.b.c()
                        int r2 = r0.f1182g
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.o.b(r6)
                        goto L53
                    L29:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L31:
                        kotlin.o.b(r6)
                        kotlinx.coroutines.z2.c r6 = r4.f1180f
                        androidx.datastore.core.m r5 = (androidx.datastore.core.m) r5
                        boolean r2 = r5 instanceof androidx.datastore.core.i
                        if (r2 != 0) goto L73
                        boolean r2 = r5 instanceof androidx.datastore.core.g
                        if (r2 != 0) goto L6c
                        boolean r2 = r5 instanceof androidx.datastore.core.b
                        if (r2 == 0) goto L56
                        androidx.datastore.core.b r5 = (androidx.datastore.core.b) r5
                        java.lang.Object r5 = r5.b()
                        r0.f1182g = r3
                        java.lang.Object r5 = r6.c(r5, r0)
                        if (r5 != r1) goto L53
                        return r1
                    L53:
                        kotlin.u r5 = kotlin.u.a
                        return r5
                    L56:
                        boolean r5 = r5 instanceof androidx.datastore.core.n
                        if (r5 == 0) goto L66
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542"
                        java.lang.String r6 = r6.toString()
                        r5.<init>(r6)
                        throw r5
                    L66:
                        kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
                        r5.<init>()
                        throw r5
                    L6c:
                        androidx.datastore.core.g r5 = (androidx.datastore.core.g) r5
                        java.lang.Throwable r5 = r5.a()
                        throw r5
                    L73:
                        androidx.datastore.core.i r5 = (androidx.datastore.core.i) r5
                        java.lang.Throwable r5 = r5.a()
                        throw r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.l.g.b.a.c(java.lang.Object, kotlin.y.d):java.lang.Object");
                }
            }

            public b(Flow flow) {
                this.f1179f = flow;
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object a(FlowCollector flowCollector, Continuation continuation) {
                Object c2;
                Object a2 = this.f1179f.a(new a(flowCollector), continuation);
                c2 = kotlin.coroutines.intrinsics.d.c();
                return a2 == c2 ? a2 : u.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(l<T> lVar, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f1175h = lVar;
        }

        @Override // kotlin.coroutines.j.internal.BaseContinuationImpl
        public final Continuation<u> create(Object obj, Continuation<?> continuation) {
            g gVar = new g(this.f1175h, continuation);
            gVar.f1174g = obj;
            return gVar;
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public final Object invoke(FlowCollector<? super T> flowCollector, Continuation<? super u> continuation) {
            return ((g) create(flowCollector, continuation)).invokeSuspend(u.a);
        }

        @Override // kotlin.coroutines.j.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object c2;
            c2 = kotlin.coroutines.intrinsics.d.c();
            int i2 = this.f1173f;
            if (i2 == 0) {
                kotlin.o.b(obj);
                FlowCollector flowCollector = (FlowCollector) this.f1174g;
                androidx.datastore.core.m mVar = (androidx.datastore.core.m) ((l) this.f1175h).f1163k.getValue();
                if (!(mVar instanceof androidx.datastore.core.b)) {
                    ((l) this.f1175h).m.e(new b.a(mVar));
                }
                b bVar = new b(kotlinx.coroutines.flow.d.c(((l) this.f1175h).f1163k, new a(mVar, null)));
                this.f1173f = 1;
                if (kotlinx.coroutines.flow.d.d(flowCollector, bVar, this) == c2) {
                    return c2;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.o.b(obj);
            }
            return u.a;
        }
    }

    /* compiled from: SingleProcessDataStore.kt */
    static final class h extends Lambda implements Function0<File> {

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ l<T> f1184f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(l<T> lVar) {
            super(0);
            this.f1184f = lVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final File invoke() {
            File file = (File) ((l) this.f1184f).f1156d.invoke();
            String absolutePath = file.getAbsolutePath();
            a aVar = l.a;
            synchronized (aVar.b()) {
                if (!(!aVar.a().contains(absolutePath))) {
                    throw new IllegalStateException(("There are multiple DataStores active for the same file: " + file + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                }
                Set<String> a = aVar.a();
                kotlin.jvm.internal.m.e(absolutePath, "it");
                a.add(absolutePath);
            }
            return file;
        }
    }

    /* compiled from: SingleProcessDataStore.kt */
    @DebugMetadata(c = "androidx.datastore.core.SingleProcessDataStore", f = "SingleProcessDataStore.kt", l = {276, 281, 284}, m = "handleUpdate")
    static final class i extends ContinuationImpl {

        /* renamed from: f, reason: collision with root package name */
        Object f1185f;

        /* renamed from: g, reason: collision with root package name */
        Object f1186g;

        /* renamed from: h, reason: collision with root package name */
        Object f1187h;

        /* renamed from: i, reason: collision with root package name */
        /* synthetic */ Object f1188i;

        /* renamed from: j, reason: collision with root package name */
        final /* synthetic */ l<T> f1189j;

        /* renamed from: k, reason: collision with root package name */
        int f1190k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(l<T> lVar, Continuation<? super i> continuation) {
            super(continuation);
            this.f1189j = lVar;
        }

        @Override // kotlin.coroutines.j.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f1188i = obj;
            this.f1190k |= Integer.MIN_VALUE;
            return this.f1189j.t(null, this);
        }
    }

    /* compiled from: SingleProcessDataStore.kt */
    @DebugMetadata(c = "androidx.datastore.core.SingleProcessDataStore", f = "SingleProcessDataStore.kt", l = {322, 348, 505}, m = "readAndInit")
    static final class j extends ContinuationImpl {

        /* renamed from: f, reason: collision with root package name */
        Object f1191f;

        /* renamed from: g, reason: collision with root package name */
        Object f1192g;

        /* renamed from: h, reason: collision with root package name */
        Object f1193h;

        /* renamed from: i, reason: collision with root package name */
        Object f1194i;

        /* renamed from: j, reason: collision with root package name */
        Object f1195j;

        /* renamed from: k, reason: collision with root package name */
        Object f1196k;
        /* synthetic */ Object l;
        final /* synthetic */ l<T> m;
        int n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(l<T> lVar, Continuation<? super j> continuation) {
            super(continuation);
            this.m = lVar;
        }

        @Override // kotlin.coroutines.j.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.l = obj;
            this.n |= Integer.MIN_VALUE;
            return this.m.u(this);
        }
    }

    /* compiled from: SingleProcessDataStore.kt */
    public static final class k implements androidx.datastore.core.h<T> {
        final /* synthetic */ Mutex a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ c0 f1197b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ f0<T> f1198c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ l<T> f1199d;

        /* compiled from: SingleProcessDataStore.kt */
        @DebugMetadata(c = "androidx.datastore.core.SingleProcessDataStore$readAndInit$api$1", f = "SingleProcessDataStore.kt", l = {503, 337, 339}, m = "updateData")
        static final class a extends ContinuationImpl {

            /* renamed from: f, reason: collision with root package name */
            Object f1200f;

            /* renamed from: g, reason: collision with root package name */
            Object f1201g;

            /* renamed from: h, reason: collision with root package name */
            Object f1202h;

            /* renamed from: i, reason: collision with root package name */
            Object f1203i;

            /* renamed from: j, reason: collision with root package name */
            Object f1204j;

            /* renamed from: k, reason: collision with root package name */
            /* synthetic */ Object f1205k;
            int m;

            a(Continuation<? super a> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.j.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f1205k = obj;
                this.m |= Integer.MIN_VALUE;
                return k.this.a(null, this);
            }
        }

        k(Mutex mutex, c0 c0Var, f0<T> f0Var, l<T> lVar) {
            this.a = mutex;
            this.f1197b = c0Var;
            this.f1198c = f0Var;
            this.f1199d = lVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:30:0x00ba A[Catch: all -> 0x0056, TRY_LEAVE, TryCatch #0 {all -> 0x0056, blocks: (B:27:0x0052, B:28:0x00b2, B:30:0x00ba), top: B:26:0x0052 }] */
        /* JADX WARN: Removed duplicated region for block: B:35:0x00d0  */
        /* JADX WARN: Removed duplicated region for block: B:42:0x009a A[Catch: all -> 0x00df, TRY_LEAVE, TryCatch #2 {all -> 0x00df, blocks: (B:40:0x0096, B:42:0x009a, B:46:0x00d7, B:47:0x00de), top: B:39:0x0096 }] */
        /* JADX WARN: Removed duplicated region for block: B:46:0x00d7 A[Catch: all -> 0x00df, TRY_ENTER, TryCatch #2 {all -> 0x00df, blocks: (B:40:0x0096, B:42:0x009a, B:46:0x00d7, B:47:0x00de), top: B:39:0x0096 }] */
        /* JADX WARN: Removed duplicated region for block: B:50:0x0076  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
        @Override // androidx.datastore.core.h
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object a(kotlin.jvm.functions.Function2<? super T, ? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r11, kotlin.coroutines.Continuation<? super T> r12) {
            /*
                Method dump skipped, instructions count: 229
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.l.k.a(kotlin.a0.c.p, kotlin.y.d):java.lang.Object");
        }
    }

    /* compiled from: SingleProcessDataStore.kt */
    @DebugMetadata(c = "androidx.datastore.core.SingleProcessDataStore", f = "SingleProcessDataStore.kt", l = {302}, m = "readAndInitOrPropagateAndThrowFailure")
    /* renamed from: androidx.datastore.core.l$l, reason: collision with other inner class name */
    static final class C0031l extends ContinuationImpl {

        /* renamed from: f, reason: collision with root package name */
        Object f1206f;

        /* renamed from: g, reason: collision with root package name */
        /* synthetic */ Object f1207g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ l<T> f1208h;

        /* renamed from: i, reason: collision with root package name */
        int f1209i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0031l(l<T> lVar, Continuation<? super C0031l> continuation) {
            super(continuation);
            this.f1208h = lVar;
        }

        @Override // kotlin.coroutines.j.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f1207g = obj;
            this.f1209i |= Integer.MIN_VALUE;
            return this.f1208h.v(this);
        }
    }

    /* compiled from: SingleProcessDataStore.kt */
    @DebugMetadata(c = "androidx.datastore.core.SingleProcessDataStore", f = "SingleProcessDataStore.kt", l = {311}, m = "readAndInitOrPropagateFailure")
    static final class m extends ContinuationImpl {

        /* renamed from: f, reason: collision with root package name */
        Object f1210f;

        /* renamed from: g, reason: collision with root package name */
        /* synthetic */ Object f1211g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ l<T> f1212h;

        /* renamed from: i, reason: collision with root package name */
        int f1213i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(l<T> lVar, Continuation<? super m> continuation) {
            super(continuation);
            this.f1212h = lVar;
        }

        @Override // kotlin.coroutines.j.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f1211g = obj;
            this.f1213i |= Integer.MIN_VALUE;
            return this.f1212h.w(this);
        }
    }

    /* compiled from: SingleProcessDataStore.kt */
    @DebugMetadata(c = "androidx.datastore.core.SingleProcessDataStore", f = "SingleProcessDataStore.kt", l = {381}, m = "readData")
    static final class n extends ContinuationImpl {

        /* renamed from: f, reason: collision with root package name */
        Object f1214f;

        /* renamed from: g, reason: collision with root package name */
        Object f1215g;

        /* renamed from: h, reason: collision with root package name */
        Object f1216h;

        /* renamed from: i, reason: collision with root package name */
        /* synthetic */ Object f1217i;

        /* renamed from: j, reason: collision with root package name */
        final /* synthetic */ l<T> f1218j;

        /* renamed from: k, reason: collision with root package name */
        int f1219k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(l<T> lVar, Continuation<? super n> continuation) {
            super(continuation);
            this.f1218j = lVar;
        }

        @Override // kotlin.coroutines.j.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f1217i = obj;
            this.f1219k |= Integer.MIN_VALUE;
            return this.f1218j.x(this);
        }
    }

    /* compiled from: SingleProcessDataStore.kt */
    @DebugMetadata(c = "androidx.datastore.core.SingleProcessDataStore", f = "SingleProcessDataStore.kt", l = {359, 362, 365}, m = "readDataOrHandleCorruption")
    static final class o extends ContinuationImpl {

        /* renamed from: f, reason: collision with root package name */
        Object f1220f;

        /* renamed from: g, reason: collision with root package name */
        Object f1221g;

        /* renamed from: h, reason: collision with root package name */
        /* synthetic */ Object f1222h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ l<T> f1223i;

        /* renamed from: j, reason: collision with root package name */
        int f1224j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        o(l<T> lVar, Continuation<? super o> continuation) {
            super(continuation);
            this.f1223i = lVar;
        }

        @Override // kotlin.coroutines.j.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f1222h = obj;
            this.f1224j |= Integer.MIN_VALUE;
            return this.f1223i.y(this);
        }
    }

    /* compiled from: SingleProcessDataStore.kt */
    @DebugMetadata(c = "androidx.datastore.core.SingleProcessDataStore", f = "SingleProcessDataStore.kt", l = {402, 410}, m = "transformAndWrite")
    static final class p extends ContinuationImpl {

        /* renamed from: f, reason: collision with root package name */
        Object f1225f;

        /* renamed from: g, reason: collision with root package name */
        Object f1226g;

        /* renamed from: h, reason: collision with root package name */
        Object f1227h;

        /* renamed from: i, reason: collision with root package name */
        /* synthetic */ Object f1228i;

        /* renamed from: j, reason: collision with root package name */
        final /* synthetic */ l<T> f1229j;

        /* renamed from: k, reason: collision with root package name */
        int f1230k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        p(l<T> lVar, Continuation<? super p> continuation) {
            super(continuation);
            this.f1229j = lVar;
        }

        @Override // kotlin.coroutines.j.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f1228i = obj;
            this.f1230k |= Integer.MIN_VALUE;
            return this.f1229j.z(null, null, this);
        }
    }

    /* compiled from: SingleProcessDataStore.kt */
    @DebugMetadata(c = "androidx.datastore.core.SingleProcessDataStore$transformAndWrite$newData$1", f = "SingleProcessDataStore.kt", l = {402}, m = "invokeSuspend")
    static final class q extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super T>, Object> {

        /* renamed from: f, reason: collision with root package name */
        int f1231f;

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function2<T, Continuation<? super T>, Object> f1232g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ T f1233h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        q(Function2<? super T, ? super Continuation<? super T>, ? extends Object> function2, T t, Continuation<? super q> continuation) {
            super(2, continuation);
            this.f1232g = function2;
            this.f1233h = t;
        }

        @Override // kotlin.coroutines.j.internal.BaseContinuationImpl
        public final Continuation<u> create(Object obj, Continuation<?> continuation) {
            return new q(this.f1232g, this.f1233h, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super T> continuation) {
            return ((q) create(coroutineScope, continuation)).invokeSuspend(u.a);
        }

        @Override // kotlin.coroutines.j.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object c2;
            c2 = kotlin.coroutines.intrinsics.d.c();
            int i2 = this.f1231f;
            if (i2 == 0) {
                kotlin.o.b(obj);
                Function2<T, Continuation<? super T>, Object> function2 = this.f1232g;
                T t = this.f1233h;
                this.f1231f = 1;
                obj = function2.invoke(t, this);
                if (obj == c2) {
                    return c2;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.o.b(obj);
            }
            return obj;
        }
    }

    /* compiled from: SingleProcessDataStore.kt */
    @DebugMetadata(c = "androidx.datastore.core.SingleProcessDataStore", f = "SingleProcessDataStore.kt", l = {426}, m = "writeData$datastore_core")
    static final class r extends ContinuationImpl {

        /* renamed from: f, reason: collision with root package name */
        Object f1234f;

        /* renamed from: g, reason: collision with root package name */
        Object f1235g;

        /* renamed from: h, reason: collision with root package name */
        Object f1236h;

        /* renamed from: i, reason: collision with root package name */
        Object f1237i;

        /* renamed from: j, reason: collision with root package name */
        Object f1238j;

        /* renamed from: k, reason: collision with root package name */
        /* synthetic */ Object f1239k;
        final /* synthetic */ l<T> l;
        int m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        r(l<T> lVar, Continuation<? super r> continuation) {
            super(continuation);
            this.l = lVar;
        }

        @Override // kotlin.coroutines.j.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f1239k = obj;
            this.m |= Integer.MIN_VALUE;
            return this.l.A(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public l(Function0<? extends File> function0, androidx.datastore.core.j<T> jVar, List<? extends Function2<? super androidx.datastore.core.h<T>, ? super Continuation<? super u>, ? extends Object>> list, androidx.datastore.core.a<T> aVar, CoroutineScope coroutineScope) {
        Lazy b2;
        kotlin.jvm.internal.m.f(function0, "produceFile");
        kotlin.jvm.internal.m.f(jVar, "serializer");
        kotlin.jvm.internal.m.f(list, "initTasksList");
        kotlin.jvm.internal.m.f(aVar, "corruptionHandler");
        kotlin.jvm.internal.m.f(coroutineScope, "scope");
        this.f1156d = function0;
        this.f1157e = jVar;
        this.f1158f = aVar;
        this.f1159g = coroutineScope;
        this.f1160h = kotlinx.coroutines.flow.d.g(new g(this, null));
        this.f1161i = ".tmp";
        b2 = kotlin.i.b(new h(this));
        this.f1162j = b2;
        this.f1163k = kotlinx.coroutines.flow.o.a(androidx.datastore.core.n.a);
        this.l = kotlin.collections.c0.E0(list);
        this.m = new androidx.datastore.core.k<>(coroutineScope, new d(this), e.f1169f, new f(this, null));
    }

    private final void q(File file) {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile == null) {
            return;
        }
        parentFile.mkdirs();
        if (!parentFile.isDirectory()) {
            throw new IOException(kotlin.jvm.internal.m.n("Unable to create parent directories of ", file));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File r() {
        return (File) this.f1162j.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object s(b.a<T> aVar, Continuation<? super u> continuation) {
        Object c2;
        Object c3;
        androidx.datastore.core.m<T> value = this.f1163k.getValue();
        if (!(value instanceof androidx.datastore.core.b)) {
            if (value instanceof androidx.datastore.core.i) {
                if (value == aVar.a()) {
                    Object w = w(continuation);
                    c3 = kotlin.coroutines.intrinsics.d.c();
                    return w == c3 ? w : u.a;
                }
            } else {
                if (kotlin.jvm.internal.m.a(value, androidx.datastore.core.n.a)) {
                    Object w2 = w(continuation);
                    c2 = kotlin.coroutines.intrinsics.d.c();
                    return w2 == c2 ? w2 : u.a;
                }
                if (value instanceof androidx.datastore.core.g) {
                    throw new IllegalStateException("Can't read in final state.".toString());
                }
            }
        }
        return u.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(14:0|1|(2:3|(10:5|6|7|(5:(1:(1:(1:12)(2:19|20))(3:21|22|23))(1:28)|13|14|15|16)(4:29|30|31|(6:33|(1:35)|26|14|15|16)(3:36|(1:38)(1:54)|(2:40|(2:42|(1:44)(1:45))(2:46|47))(2:48|(2:50|51)(2:52|53))))|24|(1:27)|26|14|15|16))|59|6|7|(0)(0)|24|(0)|26|14|15|16|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0052, code lost:
    
        r10 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /* JADX WARN: Type inference failed for: r8v0, types: [androidx.datastore.core.l, androidx.datastore.core.l<T>, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v20, types: [kotlinx.coroutines.w] */
    /* JADX WARN: Type inference failed for: r9v3, types: [kotlinx.coroutines.w] */
    /* JADX WARN: Type inference failed for: r9v33 */
    /* JADX WARN: Type inference failed for: r9v34 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(androidx.datastore.core.l.b.C0029b<T> r9, kotlin.coroutines.Continuation<? super kotlin.u> r10) {
        /*
            Method dump skipped, instructions count: 233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.l.t(androidx.datastore.core.l$b$b, kotlin.y.d):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0114 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object u(kotlin.coroutines.Continuation<? super kotlin.u> r14) {
        /*
            Method dump skipped, instructions count: 324
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.l.u(kotlin.y.d):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object v(kotlin.coroutines.Continuation<? super kotlin.u> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof androidx.datastore.core.l.C0031l
            if (r0 == 0) goto L13
            r0 = r5
            androidx.datastore.core.l$l r0 = (androidx.datastore.core.l.C0031l) r0
            int r1 = r0.f1209i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f1209i = r1
            goto L18
        L13:
            androidx.datastore.core.l$l r0 = new androidx.datastore.core.l$l
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.f1207g
            java.lang.Object r1 = kotlin.coroutines.intrinsics.b.c()
            int r2 = r0.f1209i
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r0 = r0.f1206f
            androidx.datastore.core.l r0 = (androidx.datastore.core.l) r0
            kotlin.o.b(r5)     // Catch: java.lang.Throwable -> L2d
            goto L45
        L2d:
            r5 = move-exception
            goto L4a
        L2f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L37:
            kotlin.o.b(r5)
            r0.f1206f = r4     // Catch: java.lang.Throwable -> L48
            r0.f1209i = r3     // Catch: java.lang.Throwable -> L48
            java.lang.Object r5 = r4.u(r0)     // Catch: java.lang.Throwable -> L48
            if (r5 != r1) goto L45
            return r1
        L45:
            kotlin.u r5 = kotlin.u.a
            return r5
        L48:
            r5 = move-exception
            r0 = r4
        L4a:
            kotlinx.coroutines.z2.k<androidx.datastore.core.m<T>> r0 = r0.f1163k
            androidx.datastore.core.i r1 = new androidx.datastore.core.i
            r1.<init>(r5)
            r0.setValue(r1)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.l.v(kotlin.y.d):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object w(kotlin.coroutines.Continuation<? super kotlin.u> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof androidx.datastore.core.l.m
            if (r0 == 0) goto L13
            r0 = r5
            androidx.datastore.core.l$m r0 = (androidx.datastore.core.l.m) r0
            int r1 = r0.f1213i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f1213i = r1
            goto L18
        L13:
            androidx.datastore.core.l$m r0 = new androidx.datastore.core.l$m
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.f1211g
            java.lang.Object r1 = kotlin.coroutines.intrinsics.b.c()
            int r2 = r0.f1213i
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r0 = r0.f1210f
            androidx.datastore.core.l r0 = (androidx.datastore.core.l) r0
            kotlin.o.b(r5)     // Catch: java.lang.Throwable -> L2d
            goto L51
        L2d:
            r5 = move-exception
            goto L47
        L2f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L37:
            kotlin.o.b(r5)
            r0.f1210f = r4     // Catch: java.lang.Throwable -> L45
            r0.f1213i = r3     // Catch: java.lang.Throwable -> L45
            java.lang.Object r5 = r4.u(r0)     // Catch: java.lang.Throwable -> L45
            if (r5 != r1) goto L51
            return r1
        L45:
            r5 = move-exception
            r0 = r4
        L47:
            kotlinx.coroutines.z2.k<androidx.datastore.core.m<T>> r0 = r0.f1163k
            androidx.datastore.core.i r1 = new androidx.datastore.core.i
            r1.<init>(r5)
            r0.setValue(r1)
        L51:
            kotlin.u r5 = kotlin.u.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.l.w(kotlin.y.d):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Type inference failed for: r0v12, types: [androidx.datastore.core.l] */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.datastore.core.l$n, kotlin.y.d] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [androidx.datastore.core.l] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.FileInputStream, java.io.InputStream, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v0, types: [androidx.datastore.core.j, androidx.datastore.core.j<T>] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(kotlin.coroutines.Continuation<? super T> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof androidx.datastore.core.l.n
            if (r0 == 0) goto L13
            r0 = r6
            androidx.datastore.core.l$n r0 = (androidx.datastore.core.l.n) r0
            int r1 = r0.f1219k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f1219k = r1
            goto L18
        L13:
            androidx.datastore.core.l$n r0 = new androidx.datastore.core.l$n
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f1217i
            java.lang.Object r1 = kotlin.coroutines.intrinsics.b.c()
            int r2 = r0.f1219k
            r3 = 1
            if (r2 == 0) goto L3f
            if (r2 != r3) goto L37
            java.lang.Object r1 = r0.f1216h
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            java.lang.Object r2 = r0.f1215g
            java.io.Closeable r2 = (java.io.Closeable) r2
            java.lang.Object r0 = r0.f1214f
            androidx.datastore.core.l r0 = (androidx.datastore.core.l) r0
            kotlin.o.b(r6)     // Catch: java.lang.Throwable -> L35
            goto L60
        L35:
            r6 = move-exception
            goto L68
        L37:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L3f:
            kotlin.o.b(r6)
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: java.io.FileNotFoundException -> L6e
            java.io.File r6 = r5.r()     // Catch: java.io.FileNotFoundException -> L6e
            r2.<init>(r6)     // Catch: java.io.FileNotFoundException -> L6e
            r6 = 0
            androidx.datastore.core.j<T> r4 = r5.f1157e     // Catch: java.lang.Throwable -> L66
            r0.f1214f = r5     // Catch: java.lang.Throwable -> L66
            r0.f1215g = r2     // Catch: java.lang.Throwable -> L66
            r0.f1216h = r6     // Catch: java.lang.Throwable -> L66
            r0.f1219k = r3     // Catch: java.lang.Throwable -> L66
            java.lang.Object r0 = r4.c(r2, r0)     // Catch: java.lang.Throwable -> L66
            if (r0 != r1) goto L5d
            return r1
        L5d:
            r1 = r6
            r6 = r0
            r0 = r5
        L60:
            kotlin.io.a.a(r2, r1)     // Catch: java.io.FileNotFoundException -> L64
            return r6
        L64:
            r6 = move-exception
            goto L70
        L66:
            r6 = move-exception
            r0 = r5
        L68:
            throw r6     // Catch: java.lang.Throwable -> L69
        L69:
            r1 = move-exception
            kotlin.io.a.a(r2, r6)     // Catch: java.io.FileNotFoundException -> L64
            throw r1     // Catch: java.io.FileNotFoundException -> L64
        L6e:
            r6 = move-exception
            r0 = r5
        L70:
            java.io.File r1 = r0.r()
            boolean r1 = r1.exists()
            if (r1 != 0) goto L81
            androidx.datastore.core.j<T> r6 = r0.f1157e
            java.lang.Object r6 = r6.a()
            return r6
        L81:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.l.x(kotlin.y.d):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0085 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0074 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object y(kotlin.coroutines.Continuation<? super T> r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof androidx.datastore.core.l.o
            if (r0 == 0) goto L13
            r0 = r8
            androidx.datastore.core.l$o r0 = (androidx.datastore.core.l.o) r0
            int r1 = r0.f1224j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f1224j = r1
            goto L18
        L13:
            androidx.datastore.core.l$o r0 = new androidx.datastore.core.l$o
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f1222h
            java.lang.Object r1 = kotlin.coroutines.intrinsics.b.c()
            int r2 = r0.f1224j
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L55
            if (r2 == r5) goto L4b
            if (r2 == r4) goto L3f
            if (r2 != r3) goto L37
            java.lang.Object r1 = r0.f1221g
            java.lang.Object r0 = r0.f1220f
            androidx.datastore.core.CorruptionException r0 = (androidx.datastore.core.CorruptionException) r0
            kotlin.o.b(r8)     // Catch: java.io.IOException -> L35
            goto L87
        L35:
            r8 = move-exception
            goto L8a
        L37:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L3f:
            java.lang.Object r2 = r0.f1221g
            androidx.datastore.core.CorruptionException r2 = (androidx.datastore.core.CorruptionException) r2
            java.lang.Object r4 = r0.f1220f
            androidx.datastore.core.l r4 = (androidx.datastore.core.l) r4
            kotlin.o.b(r8)
            goto L79
        L4b:
            java.lang.Object r2 = r0.f1220f
            androidx.datastore.core.l r2 = (androidx.datastore.core.l) r2
            kotlin.o.b(r8)     // Catch: androidx.datastore.core.CorruptionException -> L53
            goto L63
        L53:
            r8 = move-exception
            goto L66
        L55:
            kotlin.o.b(r8)
            r0.f1220f = r7     // Catch: androidx.datastore.core.CorruptionException -> L64
            r0.f1224j = r5     // Catch: androidx.datastore.core.CorruptionException -> L64
            java.lang.Object r8 = r7.x(r0)     // Catch: androidx.datastore.core.CorruptionException -> L64
            if (r8 != r1) goto L63
            return r1
        L63:
            return r8
        L64:
            r8 = move-exception
            r2 = r7
        L66:
            androidx.datastore.core.a<T> r5 = r2.f1158f
            r0.f1220f = r2
            r0.f1221g = r8
            r0.f1224j = r4
            java.lang.Object r4 = r5.a(r8, r0)
            if (r4 != r1) goto L75
            return r1
        L75:
            r6 = r2
            r2 = r8
            r8 = r4
            r4 = r6
        L79:
            r0.f1220f = r2     // Catch: java.io.IOException -> L88
            r0.f1221g = r8     // Catch: java.io.IOException -> L88
            r0.f1224j = r3     // Catch: java.io.IOException -> L88
            java.lang.Object r0 = r4.A(r8, r0)     // Catch: java.io.IOException -> L88
            if (r0 != r1) goto L86
            return r1
        L86:
            r1 = r8
        L87:
            return r1
        L88:
            r8 = move-exception
            r0 = r2
        L8a:
            kotlin.a.a(r0, r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.l.y(kotlin.y.d):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object z(kotlin.jvm.functions.Function2<? super T, ? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r8, kotlin.coroutines.CoroutineContext r9, kotlin.coroutines.Continuation<? super T> r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof androidx.datastore.core.l.p
            if (r0 == 0) goto L13
            r0 = r10
            androidx.datastore.core.l$p r0 = (androidx.datastore.core.l.p) r0
            int r1 = r0.f1230k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f1230k = r1
            goto L18
        L13:
            androidx.datastore.core.l$p r0 = new androidx.datastore.core.l$p
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.f1228i
            java.lang.Object r1 = kotlin.coroutines.intrinsics.b.c()
            int r2 = r0.f1230k
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L49
            if (r2 == r5) goto L3b
            if (r2 != r4) goto L33
            java.lang.Object r8 = r0.f1226g
            java.lang.Object r9 = r0.f1225f
            androidx.datastore.core.l r9 = (androidx.datastore.core.l) r9
            kotlin.o.b(r10)
            goto L8e
        L33:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3b:
            java.lang.Object r8 = r0.f1227h
            java.lang.Object r9 = r0.f1226g
            androidx.datastore.core.b r9 = (androidx.datastore.core.b) r9
            java.lang.Object r2 = r0.f1225f
            androidx.datastore.core.l r2 = (androidx.datastore.core.l) r2
            kotlin.o.b(r10)
            goto L73
        L49:
            kotlin.o.b(r10)
            kotlinx.coroutines.z2.k<androidx.datastore.core.m<T>> r10 = r7.f1163k
            java.lang.Object r10 = r10.getValue()
            androidx.datastore.core.b r10 = (androidx.datastore.core.b) r10
            r10.a()
            java.lang.Object r2 = r10.b()
            androidx.datastore.core.l$q r6 = new androidx.datastore.core.l$q
            r6.<init>(r8, r2, r3)
            r0.f1225f = r7
            r0.f1226g = r10
            r0.f1227h = r2
            r0.f1230k = r5
            java.lang.Object r8 = kotlinx.coroutines.h.e(r9, r6, r0)
            if (r8 != r1) goto L6f
            return r1
        L6f:
            r9 = r10
            r10 = r8
            r8 = r2
            r2 = r7
        L73:
            r9.a()
            boolean r9 = kotlin.jvm.internal.m.a(r8, r10)
            if (r9 == 0) goto L7d
            goto La0
        L7d:
            r0.f1225f = r2
            r0.f1226g = r10
            r0.f1227h = r3
            r0.f1230k = r4
            java.lang.Object r8 = r2.A(r10, r0)
            if (r8 != r1) goto L8c
            return r1
        L8c:
            r8 = r10
            r9 = r2
        L8e:
            kotlinx.coroutines.z2.k<androidx.datastore.core.m<T>> r9 = r9.f1163k
            androidx.datastore.core.b r10 = new androidx.datastore.core.b
            if (r8 == 0) goto L99
            int r0 = r8.hashCode()
            goto L9a
        L99:
            r0 = 0
        L9a:
            r10.<init>(r8, r0)
            r9.setValue(r10)
        La0:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.l.z(kotlin.a0.c.p, kotlin.y.g, kotlin.y.d):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x009f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00a0 A[Catch: IOException -> 0x00c4, TryCatch #1 {IOException -> 0x00c4, blocks: (B:14:0x0092, B:18:0x00a0, B:19:0x00bb, B:26:0x00c0, B:27:0x00c3, B:23:0x00be), top: B:7:0x0021, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.FileOutputStream, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.io.File, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r9v9, types: [java.lang.StringBuilder] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object A(T r8, kotlin.coroutines.Continuation<? super kotlin.u> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof androidx.datastore.core.l.r
            if (r0 == 0) goto L13
            r0 = r9
            androidx.datastore.core.l$r r0 = (androidx.datastore.core.l.r) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            androidx.datastore.core.l$r r0 = new androidx.datastore.core.l$r
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.f1239k
            java.lang.Object r1 = kotlin.coroutines.intrinsics.b.c()
            int r2 = r0.m
            r3 = 1
            if (r2 == 0) goto L48
            if (r2 != r3) goto L40
            java.lang.Object r8 = r0.f1238j
            java.io.FileOutputStream r8 = (java.io.FileOutputStream) r8
            java.lang.Object r1 = r0.f1237i
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            java.lang.Object r2 = r0.f1236h
            java.io.Closeable r2 = (java.io.Closeable) r2
            java.lang.Object r3 = r0.f1235g
            java.io.File r3 = (java.io.File) r3
            java.lang.Object r0 = r0.f1234f
            androidx.datastore.core.l r0 = (androidx.datastore.core.l) r0
            kotlin.o.b(r9)     // Catch: java.lang.Throwable -> L3d
            goto L89
        L3d:
            r8 = move-exception
            goto Lbe
        L40:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L48:
            kotlin.o.b(r9)
            java.io.File r9 = r7.r()
            r7.q(r9)
            java.io.File r9 = new java.io.File
            java.io.File r2 = r7.r()
            java.lang.String r2 = r2.getAbsolutePath()
            java.lang.String r4 = r7.f1161i
            java.lang.String r2 = kotlin.jvm.internal.m.n(r2, r4)
            r9.<init>(r2)
            java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch: java.io.IOException -> Lc7
            r2.<init>(r9)     // Catch: java.io.IOException -> Lc7
            r4 = 0
            androidx.datastore.core.j<T> r5 = r7.f1157e     // Catch: java.lang.Throwable -> Lbc
            androidx.datastore.core.l$c r6 = new androidx.datastore.core.l$c     // Catch: java.lang.Throwable -> Lbc
            r6.<init>(r2)     // Catch: java.lang.Throwable -> Lbc
            r0.f1234f = r7     // Catch: java.lang.Throwable -> Lbc
            r0.f1235g = r9     // Catch: java.lang.Throwable -> Lbc
            r0.f1236h = r2     // Catch: java.lang.Throwable -> Lbc
            r0.f1237i = r4     // Catch: java.lang.Throwable -> Lbc
            r0.f1238j = r2     // Catch: java.lang.Throwable -> Lbc
            r0.m = r3     // Catch: java.lang.Throwable -> Lbc
            java.lang.Object r8 = r5.b(r8, r6, r0)     // Catch: java.lang.Throwable -> Lbc
            if (r8 != r1) goto L85
            return r1
        L85:
            r0 = r7
            r3 = r9
            r8 = r2
            r1 = r4
        L89:
            java.io.FileDescriptor r8 = r8.getFD()     // Catch: java.lang.Throwable -> L3d
            r8.sync()     // Catch: java.lang.Throwable -> L3d
            kotlin.u r8 = kotlin.u.a     // Catch: java.lang.Throwable -> L3d
            kotlin.io.a.a(r2, r1)     // Catch: java.io.IOException -> Lc4
            java.io.File r9 = r0.r()     // Catch: java.io.IOException -> Lc4
            boolean r9 = r3.renameTo(r9)     // Catch: java.io.IOException -> Lc4
            if (r9 == 0) goto La0
            return r8
        La0:
            java.io.IOException r8 = new java.io.IOException     // Catch: java.io.IOException -> Lc4
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.io.IOException -> Lc4
            r9.<init>()     // Catch: java.io.IOException -> Lc4
            java.lang.String r0 = "Unable to rename "
            r9.append(r0)     // Catch: java.io.IOException -> Lc4
            r9.append(r3)     // Catch: java.io.IOException -> Lc4
            java.lang.String r0 = ".This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file."
            r9.append(r0)     // Catch: java.io.IOException -> Lc4
            java.lang.String r9 = r9.toString()     // Catch: java.io.IOException -> Lc4
            r8.<init>(r9)     // Catch: java.io.IOException -> Lc4
            throw r8     // Catch: java.io.IOException -> Lc4
        Lbc:
            r8 = move-exception
            r3 = r9
        Lbe:
            throw r8     // Catch: java.lang.Throwable -> Lbf
        Lbf:
            r9 = move-exception
            kotlin.io.a.a(r2, r8)     // Catch: java.io.IOException -> Lc4
            throw r9     // Catch: java.io.IOException -> Lc4
        Lc4:
            r8 = move-exception
            r9 = r3
            goto Lc8
        Lc7:
            r8 = move-exception
        Lc8:
            boolean r0 = r9.exists()
            if (r0 == 0) goto Ld1
            r9.delete()
        Ld1:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.l.A(java.lang.Object, kotlin.y.d):java.lang.Object");
    }

    @Override // androidx.datastore.core.e
    public Object a(Function2<? super T, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super T> continuation) {
        CompletableDeferred b2 = y.b(null, 1, null);
        this.m.e(new b.C0029b(function2, b2, this.f1163k.getValue(), continuation.getL()));
        return b2.k(continuation);
    }

    @Override // androidx.datastore.core.e
    public Flow<T> b() {
        return this.f1160h;
    }
}
