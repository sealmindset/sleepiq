package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.zzk;
import java.util.Map;

@zzard
/* loaded from: classes2.dex */
public final class zzahq implements zzaho<Object> {
    private final Context a;

    public zzahq(Context context) {
        this.a = context;
    }

    @Override // com.google.android.gms.internal.ads.zzaho
    public final void a(Object obj, Map<String, String> map) {
        String str;
        if (zzk.zzme().D(this.a)) {
            String str2 = map.get("eventName");
            str = map.get("eventId");
            str2.hashCode();
            switch (str2) {
                case "_aa":
                    zzk.zzme().y(this.a, str);
                    break;
                case "_ac":
                    zzk.zzme().u(this.a, str);
                    break;
                case "_ai":
                    zzk.zzme().v(this.a, str);
                    break;
                default:
                    zzbad.g("logScionEvent gmsg contained unsupported eventName");
                    break;
            }
        }
    }
}
