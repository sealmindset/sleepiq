package cm.aptoide.pt.app;

import cm.aptoide.pt.view.app.DetailedAppRequestResult;
import rx.Single;

/* compiled from: lambda */
/* loaded from: classes.dex */
public final /* synthetic */ class i0 implements rx.m.e {

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AppViewModelManager f4137f;

    public /* synthetic */ i0(AppViewModelManager appViewModelManager) {
        this.f4137f = appViewModelManager;
    }

    @Override // rx.m.e
    public final Object call(Object obj) {
        Single lambda$loadAppModel$5;
        lambda$loadAppModel$5 = this.f4137f.lambda$loadAppModel$5((DetailedAppRequestResult) obj);
        return lambda$loadAppModel$5;
    }
}
