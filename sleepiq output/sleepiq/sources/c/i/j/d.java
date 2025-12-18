package c.i.j;

import android.os.Build;
import java.util.Arrays;

/* compiled from: ObjectsCompat.java */
/* loaded from: classes.dex */
public class d {
    public static boolean a(Object obj, Object obj2) {
        return Build.VERSION.SDK_INT >= 19 ? c.a(obj, obj2) : obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static int b(Object... objArr) {
        return Build.VERSION.SDK_INT >= 19 ? Arrays.hashCode(objArr) : Arrays.hashCode(objArr);
    }

    public static String c(Object obj, String str) {
        return obj != null ? obj.toString() : str;
    }
}
