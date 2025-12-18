package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import cm.aptoide.pt.DeepLinkIntentReceiver;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.internal.measurement.zzbo;
import com.google.android.gms.internal.measurement.zzbr;
import com.google.android.gms.internal.measurement.zzfd;
import com.google.android.gms.internal.measurement.zzkm;
import com.google.android.gms.internal.measurement.zzky;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import okhttp3.HttpUrl;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* loaded from: classes2.dex */
public class zzkc implements s4 {
    private static volatile zzkc a;

    /* renamed from: b, reason: collision with root package name */
    private zzfr f18209b;

    /* renamed from: c, reason: collision with root package name */
    private zzex f18210c;

    /* renamed from: d, reason: collision with root package name */
    private c f18211d;

    /* renamed from: e, reason: collision with root package name */
    private p3 f18212e;

    /* renamed from: f, reason: collision with root package name */
    private zzjy f18213f;

    /* renamed from: g, reason: collision with root package name */
    private q7 f18214g;

    /* renamed from: h, reason: collision with root package name */
    private final zzkg f18215h;

    /* renamed from: i, reason: collision with root package name */
    private s5 f18216i;

    /* renamed from: j, reason: collision with root package name */
    private final zzfx f18217j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f18218k;
    private boolean l;
    private boolean m;

    @VisibleForTesting
    private long n;
    private List<Runnable> o;
    private int p;
    private int q;
    private boolean r;
    private boolean s;
    private boolean t;
    private FileLock u;
    private FileChannel v;
    private List<Long> w;
    private List<Long> x;
    private long y;

    /* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
    class a implements e {
        zzbr.zzg a;

        /* renamed from: b, reason: collision with root package name */
        List<Long> f18219b;

        /* renamed from: c, reason: collision with root package name */
        List<zzbr.zzc> f18220c;

        /* renamed from: d, reason: collision with root package name */
        private long f18221d;

        private a() {
        }

        private static long c(zzbr.zzc zzcVar) {
            return ((zzcVar.W() / 1000) / 60) / 60;
        }

        @Override // com.google.android.gms.measurement.internal.e
        public final void a(zzbr.zzg zzgVar) {
            Preconditions.k(zzgVar);
            this.a = zzgVar;
        }

        @Override // com.google.android.gms.measurement.internal.e
        public final boolean b(long j2, zzbr.zzc zzcVar) {
            Preconditions.k(zzcVar);
            if (this.f18220c == null) {
                this.f18220c = new ArrayList();
            }
            if (this.f18219b == null) {
                this.f18219b = new ArrayList();
            }
            if (this.f18220c.size() > 0 && c(this.f18220c.get(0)) != c(zzcVar)) {
                return false;
            }
            long i2 = this.f18221d + zzcVar.i();
            if (i2 >= Math.max(0, zzap.p.a(null).intValue())) {
                return false;
            }
            this.f18221d = i2;
            this.f18220c.add(zzcVar);
            this.f18219b.add(Long.valueOf(j2));
            return this.f18220c.size() < Math.max(1, zzap.q.a(null).intValue());
        }

        /* synthetic */ a(zzkc zzkcVar, i7 i7Var) {
            this();
        }
    }

    private zzkc(zzkh zzkhVar) {
        this(zzkhVar, null);
    }

    @VisibleForTesting
    private final boolean C(int i2, FileChannel fileChannel) {
        j0();
        if (fileChannel == null || !fileChannel.isOpen()) {
            this.f18217j.h().H().a("Bad channel to read from");
            return false;
        }
        ByteBuffer allocate = ByteBuffer.allocate(4);
        allocate.putInt(i2);
        allocate.flip();
        try {
            fileChannel.truncate(0L);
            fileChannel.write(allocate);
            fileChannel.force(true);
            if (fileChannel.size() != 4) {
                this.f18217j.h().H().b("Error writing to channel. Bytes written", Long.valueOf(fileChannel.size()));
            }
            return true;
        } catch (IOException e2) {
            this.f18217j.h().H().b("Failed to write to channel", e2);
            return false;
        }
    }

    private final boolean D(zzbr.zzc.zza zzaVar, zzbr.zzc.zza zzaVar2) {
        Preconditions.a("_e".equals(zzaVar.K()));
        Z();
        zzbr.zze z = zzkg.z((zzbr.zzc) ((zzfd) zzaVar.y()), "_sc");
        String N = z == null ? null : z.N();
        Z();
        zzbr.zze z2 = zzkg.z((zzbr.zzc) ((zzfd) zzaVar2.y()), "_pc");
        String N2 = z2 != null ? z2.N() : null;
        if (N2 == null || !N2.equals(N)) {
            return false;
        }
        L(zzaVar, zzaVar2);
        return true;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:(8:10|(2:567|568)(1:12)|13|(1:15)|16|17|18|(5:20|21|(2:26|(31:28|(3:29|30|(4:32|33|(6:35|(4:40|(1:44)|45|46)|48|(2:42|44)|45|46)(24:49|50|(2:52|(2:54|(6:56|(3:220|(1:217)(1:65)|(1:67)(13:216|95|(14:97|(5:101|(2:103|104)(2:106|(2:108|109)(1:110))|105|98|99)|111|112|(2:114|(11:119|(1:121)(3:177|(4:180|(3:183|(2:186|187)(1:185)|181)|188|189)(0)|179)|(1:123)|124|(7:126|(2:128|(6:(2:133|(6:135|136|(2:140|(1:142)(2:143|(1:145)(3:146|147|148)))|149|147|148))|150|(3:138|140|(0)(0))|149|147|148)(2:151|152))(2:155|(3:157|(6:(2:162|(6:164|136|(0)|149|147|148))|165|(0)|149|147|148)|152)(2:166|(2:170|(1:175))))|154|(0)|149|147|148)(1:176)|153|154|(0)|149|147|148)(1:118))|190|124|(0)(0)|153|154|(0)|149|147|148)|191|190|124|(0)(0)|153|154|(0)|149|147|148))|59|(1:61)|217|(0)(0))(6:221|(4:223|(0)|217|(0)(0))|59|(0)|217|(0)(0)))(6:224|(4:226|(0)|217|(0)(0))|59|(0)|217|(0)(0)))(1:227)|68|(3:69|70|(3:72|(2:74|75)(2:77|(2:79|80)(2:81|82))|76)(1:83))|84|(1:87)|(1:89)|90|(1:92)(1:215)|93|(4:195|(4:198|(2:200|201)(2:203|(2:205|206)(1:207))|202|196)|208|(1:(1:213)(1:214))(1:211))|95|(0)|191|190|124|(0)(0)|153|154|(0)|149|147|148)|47)(1:228))|229|(4:231|(5:233|(2:235|(3:237|238|239))|240|(1:253)(3:242|(1:244)(1:252)|(2:248|249))|239)|254|255)(1:502)|256|257|(6:259|(2:260|(2:262|(2:264|265)(1:496))(2:497|498))|(1:267)|268|(3:272|(1:274)(1:494)|(2:276|(1:278)))|495)(2:499|(1:501))|279|(2:281|(3:289|(2:290|(2:292|(2:295|296)(1:294))(2:299|300))|(1:298)))|301|(1:303)|304|(9:368|369|(7:372|373|(5:375|(1:377)|378|(5:380|(1:382)|383|(1:387)|388)|389)(5:393|(2:396|(2:397|(2:399|(3:402|403|(1:413)(0))(1:401))(1:478)))(0)|479|(1:415)(1:477)|(1:417)(7:418|(1:476)(2:422|(1:424)(1:475))|425|(1:427)(1:474)|428|429|(3:431|(1:439)|440)(5:441|(4:443|(1:445)|446|447)(5:450|451|(3:453|(2:455|456)(1:470)|457)(3:471|(2:473|459)|469)|(3:461|(1:463)|464)(2:466|(1:468))|465)|448|449|392)))|390|391|392|370)|480|481|(1:483)|484|(2:487|485)|488)|306|307|(1:309)|310|(1:312)(2:349|(9:351|(1:353)(1:367)|354|(1:356)(1:366)|357|(1:359)(1:365)|360|(1:362)(1:364)|363))|313|(5:315|(2:320|321)|322|(1:324)(1:325)|321)|326|(3:(2:330|331)(1:333)|332|327)|334|335|(1:337)|338|339|340|341|342|343)(3:503|504|505))|506|(0)(0))(4:507|508|509|510))(7:572|(1:574)(1:584)|575|(1:577)|578|579|(5:581|21|(3:23|26|(0)(0))|506|(0)(0))(2:582|583))|511|512|(2:514|515)(10:516|517|518|519|(1:521)|522|(1:524)(1:547)|525|526|(2:528|529)(1:(8:530|531|532|533|534|(2:541|542)|536|(2:538|539)(1:540))))|21|(0)|506|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:458:0x0d01, code lost:
    
        if (r5 != r14) goto L458;
     */
    /* JADX WARN: Code restructure failed: missing block: B:554:0x0237, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:558:0x025b, code lost:
    
        r9.close();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0686 A[Catch: all -> 0x0f7f, TryCatch #12 {all -> 0x0f7f, blocks: (B:3:0x000b, B:20:0x0086, B:21:0x025e, B:23:0x0262, B:28:0x026e, B:29:0x0296, B:32:0x02aa, B:35:0x02d0, B:37:0x0309, B:42:0x031f, B:44:0x0329, B:47:0x0822, B:49:0x0352, B:52:0x036a, B:69:0x03cd, B:72:0x03d7, B:74:0x03e5, B:76:0x0438, B:77:0x0406, B:79:0x0415, B:87:0x0447, B:89:0x0477, B:90:0x04a5, B:92:0x04d9, B:93:0x04df, B:97:0x05af, B:98:0x05bb, B:101:0x05c5, B:105:0x05e8, B:106:0x05d7, B:114:0x05ee, B:116:0x05fa, B:118:0x0606, B:123:0x0655, B:124:0x0672, B:126:0x0686, B:128:0x0692, B:131:0x06a5, B:133:0x06b7, B:135:0x06c5, B:138:0x07ae, B:140:0x07b8, B:142:0x07be, B:143:0x07d8, B:145:0x07eb, B:146:0x0805, B:147:0x080e, B:155:0x06ee, B:157:0x06fe, B:160:0x0713, B:162:0x0725, B:164:0x0733, B:166:0x0743, B:168:0x075b, B:170:0x0767, B:173:0x077a, B:175:0x078e, B:177:0x0627, B:181:0x063b, B:183:0x0641, B:185:0x064c, B:193:0x04eb, B:195:0x0520, B:196:0x053d, B:198:0x0543, B:200:0x0551, B:202:0x0565, B:203:0x055a, B:211:0x056c, B:213:0x0573, B:214:0x0592, B:218:0x038c, B:221:0x0396, B:224:0x03a0, B:233:0x083f, B:235:0x084d, B:237:0x0856, B:239:0x0888, B:240:0x085e, B:242:0x0867, B:244:0x086d, B:246:0x0879, B:248:0x0883, B:256:0x088f, B:259:0x08a7, B:260:0x08af, B:262:0x08b5, B:267:0x08cc, B:268:0x08d7, B:270:0x08dd, B:272:0x08ef, B:276:0x08fc, B:278:0x0902, B:279:0x0941, B:281:0x0953, B:283:0x0972, B:285:0x0980, B:287:0x0986, B:289:0x0990, B:290:0x09c2, B:292:0x09c8, B:296:0x09d6, B:298:0x09e1, B:294:0x09db, B:301:0x09e4, B:303:0x09f6, B:304:0x09f9, B:375:0x0a64, B:377:0x0a7f, B:378:0x0a90, B:380:0x0a94, B:382:0x0aa0, B:383:0x0aa8, B:385:0x0aac, B:387:0x0ab2, B:388:0x0ac0, B:389:0x0acb, B:396:0x0b0c, B:397:0x0b14, B:399:0x0b1a, B:403:0x0b2c, B:405:0x0b3a, B:407:0x0b3e, B:409:0x0b48, B:411:0x0b4c, B:415:0x0b62, B:417:0x0b78, B:420:0x0bab, B:422:0x0bbf, B:424:0x0bee, B:431:0x0c59, B:433:0x0c6a, B:435:0x0c6e, B:437:0x0c72, B:439:0x0c76, B:440:0x0c82, B:443:0x0c8d, B:445:0x0ca9, B:446:0x0cb2, B:455:0x0ce7, B:475:0x0c14, B:307:0x0dc5, B:309:0x0dd7, B:310:0x0dda, B:312:0x0dea, B:313:0x0e5f, B:315:0x0e65, B:317:0x0e7a, B:320:0x0e81, B:321:0x0eb4, B:322:0x0e89, B:324:0x0e95, B:325:0x0e9b, B:326:0x0ec5, B:327:0x0edc, B:330:0x0ee4, B:332:0x0ee9, B:335:0x0ef9, B:337:0x0f13, B:338:0x0f2c, B:340:0x0f34, B:341:0x0f56, B:348:0x0f45, B:349:0x0e04, B:351:0x0e0a, B:353:0x0e14, B:354:0x0e1b, B:359:0x0e2b, B:360:0x0e32, B:362:0x0e51, B:363:0x0e58, B:364:0x0e55, B:365:0x0e2f, B:367:0x0e18, B:495:0x091f, B:499:0x0924, B:501:0x0936, B:503:0x0f66, B:515:0x012b, B:529:0x01c9, B:542:0x01ff, B:539:0x021c, B:552:0x0233, B:558:0x025b, B:562:0x0f7b, B:563:0x0f7e, B:581:0x00df, B:518:0x0134), top: B:2:0x000b, inners: #6, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x07ae A[Catch: all -> 0x0f7f, TryCatch #12 {all -> 0x0f7f, blocks: (B:3:0x000b, B:20:0x0086, B:21:0x025e, B:23:0x0262, B:28:0x026e, B:29:0x0296, B:32:0x02aa, B:35:0x02d0, B:37:0x0309, B:42:0x031f, B:44:0x0329, B:47:0x0822, B:49:0x0352, B:52:0x036a, B:69:0x03cd, B:72:0x03d7, B:74:0x03e5, B:76:0x0438, B:77:0x0406, B:79:0x0415, B:87:0x0447, B:89:0x0477, B:90:0x04a5, B:92:0x04d9, B:93:0x04df, B:97:0x05af, B:98:0x05bb, B:101:0x05c5, B:105:0x05e8, B:106:0x05d7, B:114:0x05ee, B:116:0x05fa, B:118:0x0606, B:123:0x0655, B:124:0x0672, B:126:0x0686, B:128:0x0692, B:131:0x06a5, B:133:0x06b7, B:135:0x06c5, B:138:0x07ae, B:140:0x07b8, B:142:0x07be, B:143:0x07d8, B:145:0x07eb, B:146:0x0805, B:147:0x080e, B:155:0x06ee, B:157:0x06fe, B:160:0x0713, B:162:0x0725, B:164:0x0733, B:166:0x0743, B:168:0x075b, B:170:0x0767, B:173:0x077a, B:175:0x078e, B:177:0x0627, B:181:0x063b, B:183:0x0641, B:185:0x064c, B:193:0x04eb, B:195:0x0520, B:196:0x053d, B:198:0x0543, B:200:0x0551, B:202:0x0565, B:203:0x055a, B:211:0x056c, B:213:0x0573, B:214:0x0592, B:218:0x038c, B:221:0x0396, B:224:0x03a0, B:233:0x083f, B:235:0x084d, B:237:0x0856, B:239:0x0888, B:240:0x085e, B:242:0x0867, B:244:0x086d, B:246:0x0879, B:248:0x0883, B:256:0x088f, B:259:0x08a7, B:260:0x08af, B:262:0x08b5, B:267:0x08cc, B:268:0x08d7, B:270:0x08dd, B:272:0x08ef, B:276:0x08fc, B:278:0x0902, B:279:0x0941, B:281:0x0953, B:283:0x0972, B:285:0x0980, B:287:0x0986, B:289:0x0990, B:290:0x09c2, B:292:0x09c8, B:296:0x09d6, B:298:0x09e1, B:294:0x09db, B:301:0x09e4, B:303:0x09f6, B:304:0x09f9, B:375:0x0a64, B:377:0x0a7f, B:378:0x0a90, B:380:0x0a94, B:382:0x0aa0, B:383:0x0aa8, B:385:0x0aac, B:387:0x0ab2, B:388:0x0ac0, B:389:0x0acb, B:396:0x0b0c, B:397:0x0b14, B:399:0x0b1a, B:403:0x0b2c, B:405:0x0b3a, B:407:0x0b3e, B:409:0x0b48, B:411:0x0b4c, B:415:0x0b62, B:417:0x0b78, B:420:0x0bab, B:422:0x0bbf, B:424:0x0bee, B:431:0x0c59, B:433:0x0c6a, B:435:0x0c6e, B:437:0x0c72, B:439:0x0c76, B:440:0x0c82, B:443:0x0c8d, B:445:0x0ca9, B:446:0x0cb2, B:455:0x0ce7, B:475:0x0c14, B:307:0x0dc5, B:309:0x0dd7, B:310:0x0dda, B:312:0x0dea, B:313:0x0e5f, B:315:0x0e65, B:317:0x0e7a, B:320:0x0e81, B:321:0x0eb4, B:322:0x0e89, B:324:0x0e95, B:325:0x0e9b, B:326:0x0ec5, B:327:0x0edc, B:330:0x0ee4, B:332:0x0ee9, B:335:0x0ef9, B:337:0x0f13, B:338:0x0f2c, B:340:0x0f34, B:341:0x0f56, B:348:0x0f45, B:349:0x0e04, B:351:0x0e0a, B:353:0x0e14, B:354:0x0e1b, B:359:0x0e2b, B:360:0x0e32, B:362:0x0e51, B:363:0x0e58, B:364:0x0e55, B:365:0x0e2f, B:367:0x0e18, B:495:0x091f, B:499:0x0924, B:501:0x0936, B:503:0x0f66, B:515:0x012b, B:529:0x01c9, B:542:0x01ff, B:539:0x021c, B:552:0x0233, B:558:0x025b, B:562:0x0f7b, B:563:0x0f7e, B:581:0x00df, B:518:0x0134), top: B:2:0x000b, inners: #6, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x07be A[Catch: all -> 0x0f7f, TryCatch #12 {all -> 0x0f7f, blocks: (B:3:0x000b, B:20:0x0086, B:21:0x025e, B:23:0x0262, B:28:0x026e, B:29:0x0296, B:32:0x02aa, B:35:0x02d0, B:37:0x0309, B:42:0x031f, B:44:0x0329, B:47:0x0822, B:49:0x0352, B:52:0x036a, B:69:0x03cd, B:72:0x03d7, B:74:0x03e5, B:76:0x0438, B:77:0x0406, B:79:0x0415, B:87:0x0447, B:89:0x0477, B:90:0x04a5, B:92:0x04d9, B:93:0x04df, B:97:0x05af, B:98:0x05bb, B:101:0x05c5, B:105:0x05e8, B:106:0x05d7, B:114:0x05ee, B:116:0x05fa, B:118:0x0606, B:123:0x0655, B:124:0x0672, B:126:0x0686, B:128:0x0692, B:131:0x06a5, B:133:0x06b7, B:135:0x06c5, B:138:0x07ae, B:140:0x07b8, B:142:0x07be, B:143:0x07d8, B:145:0x07eb, B:146:0x0805, B:147:0x080e, B:155:0x06ee, B:157:0x06fe, B:160:0x0713, B:162:0x0725, B:164:0x0733, B:166:0x0743, B:168:0x075b, B:170:0x0767, B:173:0x077a, B:175:0x078e, B:177:0x0627, B:181:0x063b, B:183:0x0641, B:185:0x064c, B:193:0x04eb, B:195:0x0520, B:196:0x053d, B:198:0x0543, B:200:0x0551, B:202:0x0565, B:203:0x055a, B:211:0x056c, B:213:0x0573, B:214:0x0592, B:218:0x038c, B:221:0x0396, B:224:0x03a0, B:233:0x083f, B:235:0x084d, B:237:0x0856, B:239:0x0888, B:240:0x085e, B:242:0x0867, B:244:0x086d, B:246:0x0879, B:248:0x0883, B:256:0x088f, B:259:0x08a7, B:260:0x08af, B:262:0x08b5, B:267:0x08cc, B:268:0x08d7, B:270:0x08dd, B:272:0x08ef, B:276:0x08fc, B:278:0x0902, B:279:0x0941, B:281:0x0953, B:283:0x0972, B:285:0x0980, B:287:0x0986, B:289:0x0990, B:290:0x09c2, B:292:0x09c8, B:296:0x09d6, B:298:0x09e1, B:294:0x09db, B:301:0x09e4, B:303:0x09f6, B:304:0x09f9, B:375:0x0a64, B:377:0x0a7f, B:378:0x0a90, B:380:0x0a94, B:382:0x0aa0, B:383:0x0aa8, B:385:0x0aac, B:387:0x0ab2, B:388:0x0ac0, B:389:0x0acb, B:396:0x0b0c, B:397:0x0b14, B:399:0x0b1a, B:403:0x0b2c, B:405:0x0b3a, B:407:0x0b3e, B:409:0x0b48, B:411:0x0b4c, B:415:0x0b62, B:417:0x0b78, B:420:0x0bab, B:422:0x0bbf, B:424:0x0bee, B:431:0x0c59, B:433:0x0c6a, B:435:0x0c6e, B:437:0x0c72, B:439:0x0c76, B:440:0x0c82, B:443:0x0c8d, B:445:0x0ca9, B:446:0x0cb2, B:455:0x0ce7, B:475:0x0c14, B:307:0x0dc5, B:309:0x0dd7, B:310:0x0dda, B:312:0x0dea, B:313:0x0e5f, B:315:0x0e65, B:317:0x0e7a, B:320:0x0e81, B:321:0x0eb4, B:322:0x0e89, B:324:0x0e95, B:325:0x0e9b, B:326:0x0ec5, B:327:0x0edc, B:330:0x0ee4, B:332:0x0ee9, B:335:0x0ef9, B:337:0x0f13, B:338:0x0f2c, B:340:0x0f34, B:341:0x0f56, B:348:0x0f45, B:349:0x0e04, B:351:0x0e0a, B:353:0x0e14, B:354:0x0e1b, B:359:0x0e2b, B:360:0x0e32, B:362:0x0e51, B:363:0x0e58, B:364:0x0e55, B:365:0x0e2f, B:367:0x0e18, B:495:0x091f, B:499:0x0924, B:501:0x0936, B:503:0x0f66, B:515:0x012b, B:529:0x01c9, B:542:0x01ff, B:539:0x021c, B:552:0x0233, B:558:0x025b, B:562:0x0f7b, B:563:0x0f7e, B:581:0x00df, B:518:0x0134), top: B:2:0x000b, inners: #6, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x07d8 A[Catch: all -> 0x0f7f, TryCatch #12 {all -> 0x0f7f, blocks: (B:3:0x000b, B:20:0x0086, B:21:0x025e, B:23:0x0262, B:28:0x026e, B:29:0x0296, B:32:0x02aa, B:35:0x02d0, B:37:0x0309, B:42:0x031f, B:44:0x0329, B:47:0x0822, B:49:0x0352, B:52:0x036a, B:69:0x03cd, B:72:0x03d7, B:74:0x03e5, B:76:0x0438, B:77:0x0406, B:79:0x0415, B:87:0x0447, B:89:0x0477, B:90:0x04a5, B:92:0x04d9, B:93:0x04df, B:97:0x05af, B:98:0x05bb, B:101:0x05c5, B:105:0x05e8, B:106:0x05d7, B:114:0x05ee, B:116:0x05fa, B:118:0x0606, B:123:0x0655, B:124:0x0672, B:126:0x0686, B:128:0x0692, B:131:0x06a5, B:133:0x06b7, B:135:0x06c5, B:138:0x07ae, B:140:0x07b8, B:142:0x07be, B:143:0x07d8, B:145:0x07eb, B:146:0x0805, B:147:0x080e, B:155:0x06ee, B:157:0x06fe, B:160:0x0713, B:162:0x0725, B:164:0x0733, B:166:0x0743, B:168:0x075b, B:170:0x0767, B:173:0x077a, B:175:0x078e, B:177:0x0627, B:181:0x063b, B:183:0x0641, B:185:0x064c, B:193:0x04eb, B:195:0x0520, B:196:0x053d, B:198:0x0543, B:200:0x0551, B:202:0x0565, B:203:0x055a, B:211:0x056c, B:213:0x0573, B:214:0x0592, B:218:0x038c, B:221:0x0396, B:224:0x03a0, B:233:0x083f, B:235:0x084d, B:237:0x0856, B:239:0x0888, B:240:0x085e, B:242:0x0867, B:244:0x086d, B:246:0x0879, B:248:0x0883, B:256:0x088f, B:259:0x08a7, B:260:0x08af, B:262:0x08b5, B:267:0x08cc, B:268:0x08d7, B:270:0x08dd, B:272:0x08ef, B:276:0x08fc, B:278:0x0902, B:279:0x0941, B:281:0x0953, B:283:0x0972, B:285:0x0980, B:287:0x0986, B:289:0x0990, B:290:0x09c2, B:292:0x09c8, B:296:0x09d6, B:298:0x09e1, B:294:0x09db, B:301:0x09e4, B:303:0x09f6, B:304:0x09f9, B:375:0x0a64, B:377:0x0a7f, B:378:0x0a90, B:380:0x0a94, B:382:0x0aa0, B:383:0x0aa8, B:385:0x0aac, B:387:0x0ab2, B:388:0x0ac0, B:389:0x0acb, B:396:0x0b0c, B:397:0x0b14, B:399:0x0b1a, B:403:0x0b2c, B:405:0x0b3a, B:407:0x0b3e, B:409:0x0b48, B:411:0x0b4c, B:415:0x0b62, B:417:0x0b78, B:420:0x0bab, B:422:0x0bbf, B:424:0x0bee, B:431:0x0c59, B:433:0x0c6a, B:435:0x0c6e, B:437:0x0c72, B:439:0x0c76, B:440:0x0c82, B:443:0x0c8d, B:445:0x0ca9, B:446:0x0cb2, B:455:0x0ce7, B:475:0x0c14, B:307:0x0dc5, B:309:0x0dd7, B:310:0x0dda, B:312:0x0dea, B:313:0x0e5f, B:315:0x0e65, B:317:0x0e7a, B:320:0x0e81, B:321:0x0eb4, B:322:0x0e89, B:324:0x0e95, B:325:0x0e9b, B:326:0x0ec5, B:327:0x0edc, B:330:0x0ee4, B:332:0x0ee9, B:335:0x0ef9, B:337:0x0f13, B:338:0x0f2c, B:340:0x0f34, B:341:0x0f56, B:348:0x0f45, B:349:0x0e04, B:351:0x0e0a, B:353:0x0e14, B:354:0x0e1b, B:359:0x0e2b, B:360:0x0e32, B:362:0x0e51, B:363:0x0e58, B:364:0x0e55, B:365:0x0e2f, B:367:0x0e18, B:495:0x091f, B:499:0x0924, B:501:0x0936, B:503:0x0f66, B:515:0x012b, B:529:0x01c9, B:542:0x01ff, B:539:0x021c, B:552:0x0233, B:558:0x025b, B:562:0x0f7b, B:563:0x0f7e, B:581:0x00df, B:518:0x0134), top: B:2:0x000b, inners: #6, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x07a1  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0262 A[Catch: all -> 0x0f7f, TryCatch #12 {all -> 0x0f7f, blocks: (B:3:0x000b, B:20:0x0086, B:21:0x025e, B:23:0x0262, B:28:0x026e, B:29:0x0296, B:32:0x02aa, B:35:0x02d0, B:37:0x0309, B:42:0x031f, B:44:0x0329, B:47:0x0822, B:49:0x0352, B:52:0x036a, B:69:0x03cd, B:72:0x03d7, B:74:0x03e5, B:76:0x0438, B:77:0x0406, B:79:0x0415, B:87:0x0447, B:89:0x0477, B:90:0x04a5, B:92:0x04d9, B:93:0x04df, B:97:0x05af, B:98:0x05bb, B:101:0x05c5, B:105:0x05e8, B:106:0x05d7, B:114:0x05ee, B:116:0x05fa, B:118:0x0606, B:123:0x0655, B:124:0x0672, B:126:0x0686, B:128:0x0692, B:131:0x06a5, B:133:0x06b7, B:135:0x06c5, B:138:0x07ae, B:140:0x07b8, B:142:0x07be, B:143:0x07d8, B:145:0x07eb, B:146:0x0805, B:147:0x080e, B:155:0x06ee, B:157:0x06fe, B:160:0x0713, B:162:0x0725, B:164:0x0733, B:166:0x0743, B:168:0x075b, B:170:0x0767, B:173:0x077a, B:175:0x078e, B:177:0x0627, B:181:0x063b, B:183:0x0641, B:185:0x064c, B:193:0x04eb, B:195:0x0520, B:196:0x053d, B:198:0x0543, B:200:0x0551, B:202:0x0565, B:203:0x055a, B:211:0x056c, B:213:0x0573, B:214:0x0592, B:218:0x038c, B:221:0x0396, B:224:0x03a0, B:233:0x083f, B:235:0x084d, B:237:0x0856, B:239:0x0888, B:240:0x085e, B:242:0x0867, B:244:0x086d, B:246:0x0879, B:248:0x0883, B:256:0x088f, B:259:0x08a7, B:260:0x08af, B:262:0x08b5, B:267:0x08cc, B:268:0x08d7, B:270:0x08dd, B:272:0x08ef, B:276:0x08fc, B:278:0x0902, B:279:0x0941, B:281:0x0953, B:283:0x0972, B:285:0x0980, B:287:0x0986, B:289:0x0990, B:290:0x09c2, B:292:0x09c8, B:296:0x09d6, B:298:0x09e1, B:294:0x09db, B:301:0x09e4, B:303:0x09f6, B:304:0x09f9, B:375:0x0a64, B:377:0x0a7f, B:378:0x0a90, B:380:0x0a94, B:382:0x0aa0, B:383:0x0aa8, B:385:0x0aac, B:387:0x0ab2, B:388:0x0ac0, B:389:0x0acb, B:396:0x0b0c, B:397:0x0b14, B:399:0x0b1a, B:403:0x0b2c, B:405:0x0b3a, B:407:0x0b3e, B:409:0x0b48, B:411:0x0b4c, B:415:0x0b62, B:417:0x0b78, B:420:0x0bab, B:422:0x0bbf, B:424:0x0bee, B:431:0x0c59, B:433:0x0c6a, B:435:0x0c6e, B:437:0x0c72, B:439:0x0c76, B:440:0x0c82, B:443:0x0c8d, B:445:0x0ca9, B:446:0x0cb2, B:455:0x0ce7, B:475:0x0c14, B:307:0x0dc5, B:309:0x0dd7, B:310:0x0dda, B:312:0x0dea, B:313:0x0e5f, B:315:0x0e65, B:317:0x0e7a, B:320:0x0e81, B:321:0x0eb4, B:322:0x0e89, B:324:0x0e95, B:325:0x0e9b, B:326:0x0ec5, B:327:0x0edc, B:330:0x0ee4, B:332:0x0ee9, B:335:0x0ef9, B:337:0x0f13, B:338:0x0f2c, B:340:0x0f34, B:341:0x0f56, B:348:0x0f45, B:349:0x0e04, B:351:0x0e0a, B:353:0x0e14, B:354:0x0e1b, B:359:0x0e2b, B:360:0x0e32, B:362:0x0e51, B:363:0x0e58, B:364:0x0e55, B:365:0x0e2f, B:367:0x0e18, B:495:0x091f, B:499:0x0924, B:501:0x0936, B:503:0x0f66, B:515:0x012b, B:529:0x01c9, B:542:0x01ff, B:539:0x021c, B:552:0x0233, B:558:0x025b, B:562:0x0f7b, B:563:0x0f7e, B:581:0x00df, B:518:0x0134), top: B:2:0x000b, inners: #6, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x026e A[Catch: all -> 0x0f7f, TryCatch #12 {all -> 0x0f7f, blocks: (B:3:0x000b, B:20:0x0086, B:21:0x025e, B:23:0x0262, B:28:0x026e, B:29:0x0296, B:32:0x02aa, B:35:0x02d0, B:37:0x0309, B:42:0x031f, B:44:0x0329, B:47:0x0822, B:49:0x0352, B:52:0x036a, B:69:0x03cd, B:72:0x03d7, B:74:0x03e5, B:76:0x0438, B:77:0x0406, B:79:0x0415, B:87:0x0447, B:89:0x0477, B:90:0x04a5, B:92:0x04d9, B:93:0x04df, B:97:0x05af, B:98:0x05bb, B:101:0x05c5, B:105:0x05e8, B:106:0x05d7, B:114:0x05ee, B:116:0x05fa, B:118:0x0606, B:123:0x0655, B:124:0x0672, B:126:0x0686, B:128:0x0692, B:131:0x06a5, B:133:0x06b7, B:135:0x06c5, B:138:0x07ae, B:140:0x07b8, B:142:0x07be, B:143:0x07d8, B:145:0x07eb, B:146:0x0805, B:147:0x080e, B:155:0x06ee, B:157:0x06fe, B:160:0x0713, B:162:0x0725, B:164:0x0733, B:166:0x0743, B:168:0x075b, B:170:0x0767, B:173:0x077a, B:175:0x078e, B:177:0x0627, B:181:0x063b, B:183:0x0641, B:185:0x064c, B:193:0x04eb, B:195:0x0520, B:196:0x053d, B:198:0x0543, B:200:0x0551, B:202:0x0565, B:203:0x055a, B:211:0x056c, B:213:0x0573, B:214:0x0592, B:218:0x038c, B:221:0x0396, B:224:0x03a0, B:233:0x083f, B:235:0x084d, B:237:0x0856, B:239:0x0888, B:240:0x085e, B:242:0x0867, B:244:0x086d, B:246:0x0879, B:248:0x0883, B:256:0x088f, B:259:0x08a7, B:260:0x08af, B:262:0x08b5, B:267:0x08cc, B:268:0x08d7, B:270:0x08dd, B:272:0x08ef, B:276:0x08fc, B:278:0x0902, B:279:0x0941, B:281:0x0953, B:283:0x0972, B:285:0x0980, B:287:0x0986, B:289:0x0990, B:290:0x09c2, B:292:0x09c8, B:296:0x09d6, B:298:0x09e1, B:294:0x09db, B:301:0x09e4, B:303:0x09f6, B:304:0x09f9, B:375:0x0a64, B:377:0x0a7f, B:378:0x0a90, B:380:0x0a94, B:382:0x0aa0, B:383:0x0aa8, B:385:0x0aac, B:387:0x0ab2, B:388:0x0ac0, B:389:0x0acb, B:396:0x0b0c, B:397:0x0b14, B:399:0x0b1a, B:403:0x0b2c, B:405:0x0b3a, B:407:0x0b3e, B:409:0x0b48, B:411:0x0b4c, B:415:0x0b62, B:417:0x0b78, B:420:0x0bab, B:422:0x0bbf, B:424:0x0bee, B:431:0x0c59, B:433:0x0c6a, B:435:0x0c6e, B:437:0x0c72, B:439:0x0c76, B:440:0x0c82, B:443:0x0c8d, B:445:0x0ca9, B:446:0x0cb2, B:455:0x0ce7, B:475:0x0c14, B:307:0x0dc5, B:309:0x0dd7, B:310:0x0dda, B:312:0x0dea, B:313:0x0e5f, B:315:0x0e65, B:317:0x0e7a, B:320:0x0e81, B:321:0x0eb4, B:322:0x0e89, B:324:0x0e95, B:325:0x0e9b, B:326:0x0ec5, B:327:0x0edc, B:330:0x0ee4, B:332:0x0ee9, B:335:0x0ef9, B:337:0x0f13, B:338:0x0f2c, B:340:0x0f34, B:341:0x0f56, B:348:0x0f45, B:349:0x0e04, B:351:0x0e0a, B:353:0x0e14, B:354:0x0e1b, B:359:0x0e2b, B:360:0x0e32, B:362:0x0e51, B:363:0x0e58, B:364:0x0e55, B:365:0x0e2f, B:367:0x0e18, B:495:0x091f, B:499:0x0924, B:501:0x0936, B:503:0x0f66, B:515:0x012b, B:529:0x01c9, B:542:0x01ff, B:539:0x021c, B:552:0x0233, B:558:0x025b, B:562:0x0f7b, B:563:0x0f7e, B:581:0x00df, B:518:0x0134), top: B:2:0x000b, inners: #6, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:503:0x0f66 A[Catch: all -> 0x0f7f, TRY_ENTER, TRY_LEAVE, TryCatch #12 {all -> 0x0f7f, blocks: (B:3:0x000b, B:20:0x0086, B:21:0x025e, B:23:0x0262, B:28:0x026e, B:29:0x0296, B:32:0x02aa, B:35:0x02d0, B:37:0x0309, B:42:0x031f, B:44:0x0329, B:47:0x0822, B:49:0x0352, B:52:0x036a, B:69:0x03cd, B:72:0x03d7, B:74:0x03e5, B:76:0x0438, B:77:0x0406, B:79:0x0415, B:87:0x0447, B:89:0x0477, B:90:0x04a5, B:92:0x04d9, B:93:0x04df, B:97:0x05af, B:98:0x05bb, B:101:0x05c5, B:105:0x05e8, B:106:0x05d7, B:114:0x05ee, B:116:0x05fa, B:118:0x0606, B:123:0x0655, B:124:0x0672, B:126:0x0686, B:128:0x0692, B:131:0x06a5, B:133:0x06b7, B:135:0x06c5, B:138:0x07ae, B:140:0x07b8, B:142:0x07be, B:143:0x07d8, B:145:0x07eb, B:146:0x0805, B:147:0x080e, B:155:0x06ee, B:157:0x06fe, B:160:0x0713, B:162:0x0725, B:164:0x0733, B:166:0x0743, B:168:0x075b, B:170:0x0767, B:173:0x077a, B:175:0x078e, B:177:0x0627, B:181:0x063b, B:183:0x0641, B:185:0x064c, B:193:0x04eb, B:195:0x0520, B:196:0x053d, B:198:0x0543, B:200:0x0551, B:202:0x0565, B:203:0x055a, B:211:0x056c, B:213:0x0573, B:214:0x0592, B:218:0x038c, B:221:0x0396, B:224:0x03a0, B:233:0x083f, B:235:0x084d, B:237:0x0856, B:239:0x0888, B:240:0x085e, B:242:0x0867, B:244:0x086d, B:246:0x0879, B:248:0x0883, B:256:0x088f, B:259:0x08a7, B:260:0x08af, B:262:0x08b5, B:267:0x08cc, B:268:0x08d7, B:270:0x08dd, B:272:0x08ef, B:276:0x08fc, B:278:0x0902, B:279:0x0941, B:281:0x0953, B:283:0x0972, B:285:0x0980, B:287:0x0986, B:289:0x0990, B:290:0x09c2, B:292:0x09c8, B:296:0x09d6, B:298:0x09e1, B:294:0x09db, B:301:0x09e4, B:303:0x09f6, B:304:0x09f9, B:375:0x0a64, B:377:0x0a7f, B:378:0x0a90, B:380:0x0a94, B:382:0x0aa0, B:383:0x0aa8, B:385:0x0aac, B:387:0x0ab2, B:388:0x0ac0, B:389:0x0acb, B:396:0x0b0c, B:397:0x0b14, B:399:0x0b1a, B:403:0x0b2c, B:405:0x0b3a, B:407:0x0b3e, B:409:0x0b48, B:411:0x0b4c, B:415:0x0b62, B:417:0x0b78, B:420:0x0bab, B:422:0x0bbf, B:424:0x0bee, B:431:0x0c59, B:433:0x0c6a, B:435:0x0c6e, B:437:0x0c72, B:439:0x0c76, B:440:0x0c82, B:443:0x0c8d, B:445:0x0ca9, B:446:0x0cb2, B:455:0x0ce7, B:475:0x0c14, B:307:0x0dc5, B:309:0x0dd7, B:310:0x0dda, B:312:0x0dea, B:313:0x0e5f, B:315:0x0e65, B:317:0x0e7a, B:320:0x0e81, B:321:0x0eb4, B:322:0x0e89, B:324:0x0e95, B:325:0x0e9b, B:326:0x0ec5, B:327:0x0edc, B:330:0x0ee4, B:332:0x0ee9, B:335:0x0ef9, B:337:0x0f13, B:338:0x0f2c, B:340:0x0f34, B:341:0x0f56, B:348:0x0f45, B:349:0x0e04, B:351:0x0e0a, B:353:0x0e14, B:354:0x0e1b, B:359:0x0e2b, B:360:0x0e32, B:362:0x0e51, B:363:0x0e58, B:364:0x0e55, B:365:0x0e2f, B:367:0x0e18, B:495:0x091f, B:499:0x0924, B:501:0x0936, B:503:0x0f66, B:515:0x012b, B:529:0x01c9, B:542:0x01ff, B:539:0x021c, B:552:0x0233, B:558:0x025b, B:562:0x0f7b, B:563:0x0f7e, B:581:0x00df, B:518:0x0134), top: B:2:0x000b, inners: #6, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:558:0x025b A[Catch: all -> 0x0f7f, TRY_ENTER, TryCatch #12 {all -> 0x0f7f, blocks: (B:3:0x000b, B:20:0x0086, B:21:0x025e, B:23:0x0262, B:28:0x026e, B:29:0x0296, B:32:0x02aa, B:35:0x02d0, B:37:0x0309, B:42:0x031f, B:44:0x0329, B:47:0x0822, B:49:0x0352, B:52:0x036a, B:69:0x03cd, B:72:0x03d7, B:74:0x03e5, B:76:0x0438, B:77:0x0406, B:79:0x0415, B:87:0x0447, B:89:0x0477, B:90:0x04a5, B:92:0x04d9, B:93:0x04df, B:97:0x05af, B:98:0x05bb, B:101:0x05c5, B:105:0x05e8, B:106:0x05d7, B:114:0x05ee, B:116:0x05fa, B:118:0x0606, B:123:0x0655, B:124:0x0672, B:126:0x0686, B:128:0x0692, B:131:0x06a5, B:133:0x06b7, B:135:0x06c5, B:138:0x07ae, B:140:0x07b8, B:142:0x07be, B:143:0x07d8, B:145:0x07eb, B:146:0x0805, B:147:0x080e, B:155:0x06ee, B:157:0x06fe, B:160:0x0713, B:162:0x0725, B:164:0x0733, B:166:0x0743, B:168:0x075b, B:170:0x0767, B:173:0x077a, B:175:0x078e, B:177:0x0627, B:181:0x063b, B:183:0x0641, B:185:0x064c, B:193:0x04eb, B:195:0x0520, B:196:0x053d, B:198:0x0543, B:200:0x0551, B:202:0x0565, B:203:0x055a, B:211:0x056c, B:213:0x0573, B:214:0x0592, B:218:0x038c, B:221:0x0396, B:224:0x03a0, B:233:0x083f, B:235:0x084d, B:237:0x0856, B:239:0x0888, B:240:0x085e, B:242:0x0867, B:244:0x086d, B:246:0x0879, B:248:0x0883, B:256:0x088f, B:259:0x08a7, B:260:0x08af, B:262:0x08b5, B:267:0x08cc, B:268:0x08d7, B:270:0x08dd, B:272:0x08ef, B:276:0x08fc, B:278:0x0902, B:279:0x0941, B:281:0x0953, B:283:0x0972, B:285:0x0980, B:287:0x0986, B:289:0x0990, B:290:0x09c2, B:292:0x09c8, B:296:0x09d6, B:298:0x09e1, B:294:0x09db, B:301:0x09e4, B:303:0x09f6, B:304:0x09f9, B:375:0x0a64, B:377:0x0a7f, B:378:0x0a90, B:380:0x0a94, B:382:0x0aa0, B:383:0x0aa8, B:385:0x0aac, B:387:0x0ab2, B:388:0x0ac0, B:389:0x0acb, B:396:0x0b0c, B:397:0x0b14, B:399:0x0b1a, B:403:0x0b2c, B:405:0x0b3a, B:407:0x0b3e, B:409:0x0b48, B:411:0x0b4c, B:415:0x0b62, B:417:0x0b78, B:420:0x0bab, B:422:0x0bbf, B:424:0x0bee, B:431:0x0c59, B:433:0x0c6a, B:435:0x0c6e, B:437:0x0c72, B:439:0x0c76, B:440:0x0c82, B:443:0x0c8d, B:445:0x0ca9, B:446:0x0cb2, B:455:0x0ce7, B:475:0x0c14, B:307:0x0dc5, B:309:0x0dd7, B:310:0x0dda, B:312:0x0dea, B:313:0x0e5f, B:315:0x0e65, B:317:0x0e7a, B:320:0x0e81, B:321:0x0eb4, B:322:0x0e89, B:324:0x0e95, B:325:0x0e9b, B:326:0x0ec5, B:327:0x0edc, B:330:0x0ee4, B:332:0x0ee9, B:335:0x0ef9, B:337:0x0f13, B:338:0x0f2c, B:340:0x0f34, B:341:0x0f56, B:348:0x0f45, B:349:0x0e04, B:351:0x0e0a, B:353:0x0e14, B:354:0x0e1b, B:359:0x0e2b, B:360:0x0e32, B:362:0x0e51, B:363:0x0e58, B:364:0x0e55, B:365:0x0e2f, B:367:0x0e18, B:495:0x091f, B:499:0x0924, B:501:0x0936, B:503:0x0f66, B:515:0x012b, B:529:0x01c9, B:542:0x01ff, B:539:0x021c, B:552:0x0233, B:558:0x025b, B:562:0x0f7b, B:563:0x0f7e, B:581:0x00df, B:518:0x0134), top: B:2:0x000b, inners: #6, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x05af A[Catch: all -> 0x0f7f, TryCatch #12 {all -> 0x0f7f, blocks: (B:3:0x000b, B:20:0x0086, B:21:0x025e, B:23:0x0262, B:28:0x026e, B:29:0x0296, B:32:0x02aa, B:35:0x02d0, B:37:0x0309, B:42:0x031f, B:44:0x0329, B:47:0x0822, B:49:0x0352, B:52:0x036a, B:69:0x03cd, B:72:0x03d7, B:74:0x03e5, B:76:0x0438, B:77:0x0406, B:79:0x0415, B:87:0x0447, B:89:0x0477, B:90:0x04a5, B:92:0x04d9, B:93:0x04df, B:97:0x05af, B:98:0x05bb, B:101:0x05c5, B:105:0x05e8, B:106:0x05d7, B:114:0x05ee, B:116:0x05fa, B:118:0x0606, B:123:0x0655, B:124:0x0672, B:126:0x0686, B:128:0x0692, B:131:0x06a5, B:133:0x06b7, B:135:0x06c5, B:138:0x07ae, B:140:0x07b8, B:142:0x07be, B:143:0x07d8, B:145:0x07eb, B:146:0x0805, B:147:0x080e, B:155:0x06ee, B:157:0x06fe, B:160:0x0713, B:162:0x0725, B:164:0x0733, B:166:0x0743, B:168:0x075b, B:170:0x0767, B:173:0x077a, B:175:0x078e, B:177:0x0627, B:181:0x063b, B:183:0x0641, B:185:0x064c, B:193:0x04eb, B:195:0x0520, B:196:0x053d, B:198:0x0543, B:200:0x0551, B:202:0x0565, B:203:0x055a, B:211:0x056c, B:213:0x0573, B:214:0x0592, B:218:0x038c, B:221:0x0396, B:224:0x03a0, B:233:0x083f, B:235:0x084d, B:237:0x0856, B:239:0x0888, B:240:0x085e, B:242:0x0867, B:244:0x086d, B:246:0x0879, B:248:0x0883, B:256:0x088f, B:259:0x08a7, B:260:0x08af, B:262:0x08b5, B:267:0x08cc, B:268:0x08d7, B:270:0x08dd, B:272:0x08ef, B:276:0x08fc, B:278:0x0902, B:279:0x0941, B:281:0x0953, B:283:0x0972, B:285:0x0980, B:287:0x0986, B:289:0x0990, B:290:0x09c2, B:292:0x09c8, B:296:0x09d6, B:298:0x09e1, B:294:0x09db, B:301:0x09e4, B:303:0x09f6, B:304:0x09f9, B:375:0x0a64, B:377:0x0a7f, B:378:0x0a90, B:380:0x0a94, B:382:0x0aa0, B:383:0x0aa8, B:385:0x0aac, B:387:0x0ab2, B:388:0x0ac0, B:389:0x0acb, B:396:0x0b0c, B:397:0x0b14, B:399:0x0b1a, B:403:0x0b2c, B:405:0x0b3a, B:407:0x0b3e, B:409:0x0b48, B:411:0x0b4c, B:415:0x0b62, B:417:0x0b78, B:420:0x0bab, B:422:0x0bbf, B:424:0x0bee, B:431:0x0c59, B:433:0x0c6a, B:435:0x0c6e, B:437:0x0c72, B:439:0x0c76, B:440:0x0c82, B:443:0x0c8d, B:445:0x0ca9, B:446:0x0cb2, B:455:0x0ce7, B:475:0x0c14, B:307:0x0dc5, B:309:0x0dd7, B:310:0x0dda, B:312:0x0dea, B:313:0x0e5f, B:315:0x0e65, B:317:0x0e7a, B:320:0x0e81, B:321:0x0eb4, B:322:0x0e89, B:324:0x0e95, B:325:0x0e9b, B:326:0x0ec5, B:327:0x0edc, B:330:0x0ee4, B:332:0x0ee9, B:335:0x0ef9, B:337:0x0f13, B:338:0x0f2c, B:340:0x0f34, B:341:0x0f56, B:348:0x0f45, B:349:0x0e04, B:351:0x0e0a, B:353:0x0e14, B:354:0x0e1b, B:359:0x0e2b, B:360:0x0e32, B:362:0x0e51, B:363:0x0e58, B:364:0x0e55, B:365:0x0e2f, B:367:0x0e18, B:495:0x091f, B:499:0x0924, B:501:0x0936, B:503:0x0f66, B:515:0x012b, B:529:0x01c9, B:542:0x01ff, B:539:0x021c, B:552:0x0233, B:558:0x025b, B:562:0x0f7b, B:563:0x0f7e, B:581:0x00df, B:518:0x0134), top: B:2:0x000b, inners: #6, #9 }] */
    /* JADX WARN: Type inference failed for: r13v31, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r14v17, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v21, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r14v26, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v42, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r7v35, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r9v53 */
    /* JADX WARN: Type inference failed for: r9v54 */
    /* JADX WARN: Type inference failed for: r9v56 */
    /* JADX WARN: Type inference failed for: r9v57 */
    /* JADX WARN: Type inference failed for: r9v68 */
    /* JADX WARN: Type inference failed for: r9v69 */
    /* JADX WARN: Type inference failed for: r9v70 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean E(java.lang.String r61, long r62) {
        /*
            Method dump skipped, instructions count: 3979
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzkc.E(java.lang.String, long):boolean");
    }

    private final void F() {
        j0();
        if (this.r || this.s || this.t) {
            this.f18217j.h().P().d("Not stopping services. fetch, network, upload", Boolean.valueOf(this.r), Boolean.valueOf(this.s), Boolean.valueOf(this.t));
            return;
        }
        this.f18217j.h().P().a("Stopping uploading service(s)");
        List<Runnable> list = this.o;
        if (list == null) {
            return;
        }
        Iterator<Runnable> it = list.iterator();
        while (it.hasNext()) {
            it.next().run();
        }
        this.o.clear();
    }

    @VisibleForTesting
    private final boolean H() {
        FileLock fileLock;
        j0();
        if (this.f18217j.y().r(zzap.L0) && (fileLock = this.u) != null && fileLock.isValid()) {
            this.f18217j.h().P().a("Storage concurrent access okay");
            return true;
        }
        try {
            FileChannel channel = new RandomAccessFile(new File(this.f18217j.f().getFilesDir(), "google_app_measurement.db"), "rw").getChannel();
            this.v = channel;
            FileLock tryLock = channel.tryLock();
            this.u = tryLock;
            if (tryLock != null) {
                this.f18217j.h().P().a("Storage concurrent access okay");
                return true;
            }
            this.f18217j.h().H().a("Storage concurrent data access panic");
            return false;
        } catch (FileNotFoundException e2) {
            this.f18217j.h().H().b("Failed to acquire storage lock", e2);
            return false;
        } catch (IOException e3) {
            this.f18217j.h().H().b("Failed to access storage lock file", e3);
            return false;
        } catch (OverlappingFileLockException e4) {
            this.f18217j.h().K().b("Storage lock already acquired", e4);
            return false;
        }
    }

    private final boolean I() {
        j0();
        c0();
        return this.l;
    }

    private final Boolean K(z3 z3Var) {
        try {
            if (z3Var.V() != -2147483648L) {
                if (z3Var.V() == Wrappers.a(this.f18217j.f()).e(z3Var.t(), 0).versionCode) {
                    return Boolean.TRUE;
                }
            } else {
                String str = Wrappers.a(this.f18217j.f()).e(z3Var.t(), 0).versionName;
                if (z3Var.T() != null && z3Var.T().equals(str)) {
                    return Boolean.TRUE;
                }
            }
            return Boolean.FALSE;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    private final void L(zzbr.zzc.zza zzaVar, zzbr.zzc.zza zzaVar2) {
        Preconditions.a("_e".equals(zzaVar.K()));
        Z();
        zzbr.zze z = zzkg.z((zzbr.zzc) ((zzfd) zzaVar.y()), "_et");
        if (!z.P() || z.Q() <= 0) {
            return;
        }
        long Q = z.Q();
        Z();
        zzbr.zze z2 = zzkg.z((zzbr.zzc) ((zzfd) zzaVar2.y()), "_et");
        if (z2 != null && z2.Q() > 0) {
            Q += z2.Q();
        }
        Z();
        zzkg.I(zzaVar2, "_et", Long.valueOf(Q));
        Z();
        zzkg.I(zzaVar, "_fr", 1L);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:225|(1:227)(1:251)|228|(2:230|(1:232)(8:233|234|235|(1:237)|238|(0)|43|(0)(0)))|243|244|245|246|234|235|(0)|238|(0)|43|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:248:0x0234, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:250:0x0236, code lost:
    
        r7.h().H().c("Error pruning currencies. appId", com.google.android.gms.measurement.internal.zzet.x(r15), r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0845 A[Catch: all -> 0x08ba, TryCatch #2 {all -> 0x08ba, blocks: (B:36:0x0108, B:39:0x0117, B:43:0x02b1, B:45:0x02f0, B:47:0x02f5, B:48:0x030e, B:52:0x031f, B:54:0x0334, B:56:0x033b, B:57:0x0354, B:61:0x0377, B:65:0x039f, B:66:0x03b8, B:69:0x03c8, B:72:0x03eb, B:73:0x0409, B:76:0x0413, B:78:0x0421, B:80:0x042d, B:82:0x0433, B:83:0x043e, B:85:0x0446, B:87:0x0456, B:89:0x0464, B:90:0x046f, B:92:0x047b, B:93:0x0492, B:95:0x04bf, B:98:0x04cf, B:101:0x050b, B:102:0x0533, B:104:0x056d, B:105:0x0572, B:107:0x057a, B:108:0x057f, B:110:0x0587, B:111:0x058c, B:113:0x0595, B:114:0x0599, B:116:0x05a6, B:117:0x05ab, B:119:0x05b9, B:121:0x05c3, B:123:0x05cb, B:124:0x05de, B:126:0x05e6, B:127:0x05e9, B:129:0x05fe, B:131:0x0608, B:132:0x060b, B:134:0x0619, B:136:0x0623, B:138:0x0627, B:140:0x0632, B:141:0x069e, B:143:0x06e6, B:145:0x06ec, B:147:0x06f5, B:148:0x06fa, B:150:0x0706, B:151:0x076d, B:153:0x0777, B:154:0x077e, B:156:0x0788, B:157:0x078f, B:158:0x079a, B:160:0x07a0, B:163:0x07d1, B:164:0x07e1, B:166:0x07e9, B:167:0x07ed, B:169:0x07f3, B:174:0x083f, B:176:0x0845, B:177:0x0861, B:179:0x0875, B:183:0x0806, B:185:0x082a, B:191:0x0849, B:192:0x063c, B:194:0x064e, B:196:0x0652, B:198:0x0664, B:199:0x069b, B:200:0x067e, B:202:0x0684, B:203:0x05d1, B:205:0x05d9, B:206:0x0525, B:209:0x0125, B:212:0x0137, B:214:0x014e, B:220:0x016a, B:221:0x0196, B:223:0x019c, B:225:0x01aa, B:227:0x01b2, B:228:0x01bc, B:230:0x01c7, B:233:0x01ce, B:235:0x0261, B:237:0x026b, B:240:0x02a2, B:243:0x01fb, B:245:0x0219, B:246:0x0247, B:250:0x0236, B:251:0x01b7, B:253:0x016f, B:254:0x018c), top: B:35:0x0108, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0875 A[Catch: all -> 0x08ba, TRY_LEAVE, TryCatch #2 {all -> 0x08ba, blocks: (B:36:0x0108, B:39:0x0117, B:43:0x02b1, B:45:0x02f0, B:47:0x02f5, B:48:0x030e, B:52:0x031f, B:54:0x0334, B:56:0x033b, B:57:0x0354, B:61:0x0377, B:65:0x039f, B:66:0x03b8, B:69:0x03c8, B:72:0x03eb, B:73:0x0409, B:76:0x0413, B:78:0x0421, B:80:0x042d, B:82:0x0433, B:83:0x043e, B:85:0x0446, B:87:0x0456, B:89:0x0464, B:90:0x046f, B:92:0x047b, B:93:0x0492, B:95:0x04bf, B:98:0x04cf, B:101:0x050b, B:102:0x0533, B:104:0x056d, B:105:0x0572, B:107:0x057a, B:108:0x057f, B:110:0x0587, B:111:0x058c, B:113:0x0595, B:114:0x0599, B:116:0x05a6, B:117:0x05ab, B:119:0x05b9, B:121:0x05c3, B:123:0x05cb, B:124:0x05de, B:126:0x05e6, B:127:0x05e9, B:129:0x05fe, B:131:0x0608, B:132:0x060b, B:134:0x0619, B:136:0x0623, B:138:0x0627, B:140:0x0632, B:141:0x069e, B:143:0x06e6, B:145:0x06ec, B:147:0x06f5, B:148:0x06fa, B:150:0x0706, B:151:0x076d, B:153:0x0777, B:154:0x077e, B:156:0x0788, B:157:0x078f, B:158:0x079a, B:160:0x07a0, B:163:0x07d1, B:164:0x07e1, B:166:0x07e9, B:167:0x07ed, B:169:0x07f3, B:174:0x083f, B:176:0x0845, B:177:0x0861, B:179:0x0875, B:183:0x0806, B:185:0x082a, B:191:0x0849, B:192:0x063c, B:194:0x064e, B:196:0x0652, B:198:0x0664, B:199:0x069b, B:200:0x067e, B:202:0x0684, B:203:0x05d1, B:205:0x05d9, B:206:0x0525, B:209:0x0125, B:212:0x0137, B:214:0x014e, B:220:0x016a, B:221:0x0196, B:223:0x019c, B:225:0x01aa, B:227:0x01b2, B:228:0x01bc, B:230:0x01c7, B:233:0x01ce, B:235:0x0261, B:237:0x026b, B:240:0x02a2, B:243:0x01fb, B:245:0x0219, B:246:0x0247, B:250:0x0236, B:251:0x01b7, B:253:0x016f, B:254:0x018c), top: B:35:0x0108, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:237:0x026b A[Catch: all -> 0x08ba, TryCatch #2 {all -> 0x08ba, blocks: (B:36:0x0108, B:39:0x0117, B:43:0x02b1, B:45:0x02f0, B:47:0x02f5, B:48:0x030e, B:52:0x031f, B:54:0x0334, B:56:0x033b, B:57:0x0354, B:61:0x0377, B:65:0x039f, B:66:0x03b8, B:69:0x03c8, B:72:0x03eb, B:73:0x0409, B:76:0x0413, B:78:0x0421, B:80:0x042d, B:82:0x0433, B:83:0x043e, B:85:0x0446, B:87:0x0456, B:89:0x0464, B:90:0x046f, B:92:0x047b, B:93:0x0492, B:95:0x04bf, B:98:0x04cf, B:101:0x050b, B:102:0x0533, B:104:0x056d, B:105:0x0572, B:107:0x057a, B:108:0x057f, B:110:0x0587, B:111:0x058c, B:113:0x0595, B:114:0x0599, B:116:0x05a6, B:117:0x05ab, B:119:0x05b9, B:121:0x05c3, B:123:0x05cb, B:124:0x05de, B:126:0x05e6, B:127:0x05e9, B:129:0x05fe, B:131:0x0608, B:132:0x060b, B:134:0x0619, B:136:0x0623, B:138:0x0627, B:140:0x0632, B:141:0x069e, B:143:0x06e6, B:145:0x06ec, B:147:0x06f5, B:148:0x06fa, B:150:0x0706, B:151:0x076d, B:153:0x0777, B:154:0x077e, B:156:0x0788, B:157:0x078f, B:158:0x079a, B:160:0x07a0, B:163:0x07d1, B:164:0x07e1, B:166:0x07e9, B:167:0x07ed, B:169:0x07f3, B:174:0x083f, B:176:0x0845, B:177:0x0861, B:179:0x0875, B:183:0x0806, B:185:0x082a, B:191:0x0849, B:192:0x063c, B:194:0x064e, B:196:0x0652, B:198:0x0664, B:199:0x069b, B:200:0x067e, B:202:0x0684, B:203:0x05d1, B:205:0x05d9, B:206:0x0525, B:209:0x0125, B:212:0x0137, B:214:0x014e, B:220:0x016a, B:221:0x0196, B:223:0x019c, B:225:0x01aa, B:227:0x01b2, B:228:0x01bc, B:230:0x01c7, B:233:0x01ce, B:235:0x0261, B:237:0x026b, B:240:0x02a2, B:243:0x01fb, B:245:0x0219, B:246:0x0247, B:250:0x0236, B:251:0x01b7, B:253:0x016f, B:254:0x018c), top: B:35:0x0108, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:240:0x02a2 A[Catch: all -> 0x08ba, TRY_LEAVE, TryCatch #2 {all -> 0x08ba, blocks: (B:36:0x0108, B:39:0x0117, B:43:0x02b1, B:45:0x02f0, B:47:0x02f5, B:48:0x030e, B:52:0x031f, B:54:0x0334, B:56:0x033b, B:57:0x0354, B:61:0x0377, B:65:0x039f, B:66:0x03b8, B:69:0x03c8, B:72:0x03eb, B:73:0x0409, B:76:0x0413, B:78:0x0421, B:80:0x042d, B:82:0x0433, B:83:0x043e, B:85:0x0446, B:87:0x0456, B:89:0x0464, B:90:0x046f, B:92:0x047b, B:93:0x0492, B:95:0x04bf, B:98:0x04cf, B:101:0x050b, B:102:0x0533, B:104:0x056d, B:105:0x0572, B:107:0x057a, B:108:0x057f, B:110:0x0587, B:111:0x058c, B:113:0x0595, B:114:0x0599, B:116:0x05a6, B:117:0x05ab, B:119:0x05b9, B:121:0x05c3, B:123:0x05cb, B:124:0x05de, B:126:0x05e6, B:127:0x05e9, B:129:0x05fe, B:131:0x0608, B:132:0x060b, B:134:0x0619, B:136:0x0623, B:138:0x0627, B:140:0x0632, B:141:0x069e, B:143:0x06e6, B:145:0x06ec, B:147:0x06f5, B:148:0x06fa, B:150:0x0706, B:151:0x076d, B:153:0x0777, B:154:0x077e, B:156:0x0788, B:157:0x078f, B:158:0x079a, B:160:0x07a0, B:163:0x07d1, B:164:0x07e1, B:166:0x07e9, B:167:0x07ed, B:169:0x07f3, B:174:0x083f, B:176:0x0845, B:177:0x0861, B:179:0x0875, B:183:0x0806, B:185:0x082a, B:191:0x0849, B:192:0x063c, B:194:0x064e, B:196:0x0652, B:198:0x0664, B:199:0x069b, B:200:0x067e, B:202:0x0684, B:203:0x05d1, B:205:0x05d9, B:206:0x0525, B:209:0x0125, B:212:0x0137, B:214:0x014e, B:220:0x016a, B:221:0x0196, B:223:0x019c, B:225:0x01aa, B:227:0x01b2, B:228:0x01bc, B:230:0x01c7, B:233:0x01ce, B:235:0x0261, B:237:0x026b, B:240:0x02a2, B:243:0x01fb, B:245:0x0219, B:246:0x0247, B:250:0x0236, B:251:0x01b7, B:253:0x016f, B:254:0x018c), top: B:35:0x0108, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x02f0 A[Catch: all -> 0x08ba, TryCatch #2 {all -> 0x08ba, blocks: (B:36:0x0108, B:39:0x0117, B:43:0x02b1, B:45:0x02f0, B:47:0x02f5, B:48:0x030e, B:52:0x031f, B:54:0x0334, B:56:0x033b, B:57:0x0354, B:61:0x0377, B:65:0x039f, B:66:0x03b8, B:69:0x03c8, B:72:0x03eb, B:73:0x0409, B:76:0x0413, B:78:0x0421, B:80:0x042d, B:82:0x0433, B:83:0x043e, B:85:0x0446, B:87:0x0456, B:89:0x0464, B:90:0x046f, B:92:0x047b, B:93:0x0492, B:95:0x04bf, B:98:0x04cf, B:101:0x050b, B:102:0x0533, B:104:0x056d, B:105:0x0572, B:107:0x057a, B:108:0x057f, B:110:0x0587, B:111:0x058c, B:113:0x0595, B:114:0x0599, B:116:0x05a6, B:117:0x05ab, B:119:0x05b9, B:121:0x05c3, B:123:0x05cb, B:124:0x05de, B:126:0x05e6, B:127:0x05e9, B:129:0x05fe, B:131:0x0608, B:132:0x060b, B:134:0x0619, B:136:0x0623, B:138:0x0627, B:140:0x0632, B:141:0x069e, B:143:0x06e6, B:145:0x06ec, B:147:0x06f5, B:148:0x06fa, B:150:0x0706, B:151:0x076d, B:153:0x0777, B:154:0x077e, B:156:0x0788, B:157:0x078f, B:158:0x079a, B:160:0x07a0, B:163:0x07d1, B:164:0x07e1, B:166:0x07e9, B:167:0x07ed, B:169:0x07f3, B:174:0x083f, B:176:0x0845, B:177:0x0861, B:179:0x0875, B:183:0x0806, B:185:0x082a, B:191:0x0849, B:192:0x063c, B:194:0x064e, B:196:0x0652, B:198:0x0664, B:199:0x069b, B:200:0x067e, B:202:0x0684, B:203:0x05d1, B:205:0x05d9, B:206:0x0525, B:209:0x0125, B:212:0x0137, B:214:0x014e, B:220:0x016a, B:221:0x0196, B:223:0x019c, B:225:0x01aa, B:227:0x01b2, B:228:0x01bc, B:230:0x01c7, B:233:0x01ce, B:235:0x0261, B:237:0x026b, B:240:0x02a2, B:243:0x01fb, B:245:0x0219, B:246:0x0247, B:250:0x0236, B:251:0x01b7, B:253:0x016f, B:254:0x018c), top: B:35:0x0108, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x031d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void M(com.google.android.gms.measurement.internal.zzan r28, com.google.android.gms.measurement.internal.zzm r29) {
        /*
            Method dump skipped, instructions count: 2246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzkc.M(com.google.android.gms.measurement.internal.zzan, com.google.android.gms.measurement.internal.zzm):void");
    }

    private static void N(f7 f7Var) {
        if (f7Var == null) {
            throw new IllegalStateException("Upload Component not created");
        }
        if (f7Var.s()) {
            return;
        }
        String valueOf = String.valueOf(f7Var.getClass());
        StringBuilder sb = new StringBuilder(valueOf.length() + 27);
        sb.append("Component not initialized: ");
        sb.append(valueOf);
        throw new IllegalStateException(sb.toString());
    }

    @VisibleForTesting
    private final int a(FileChannel fileChannel) {
        j0();
        if (fileChannel == null || !fileChannel.isOpen()) {
            this.f18217j.h().H().a("Bad channel to read from");
            return 0;
        }
        ByteBuffer allocate = ByteBuffer.allocate(4);
        try {
            fileChannel.position(0L);
            int read = fileChannel.read(allocate);
            if (read == 4) {
                allocate.flip();
                return allocate.getInt();
            }
            if (read != -1) {
                this.f18217j.h().K().b("Unexpected data length. Bytes read", Integer.valueOf(read));
            }
            return 0;
        } catch (IOException e2) {
            this.f18217j.h().H().b("Failed to read from channel", e2);
            return 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.google.android.gms.measurement.internal.z3 b(com.google.android.gms.measurement.internal.zzm r9, com.google.android.gms.measurement.internal.z3 r10, java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 407
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzkc.b(com.google.android.gms.measurement.internal.zzm, com.google.android.gms.measurement.internal.z3, java.lang.String):com.google.android.gms.measurement.internal.z3");
    }

    public static zzkc c(Context context) {
        Preconditions.k(context);
        Preconditions.k(context.getApplicationContext());
        if (a == null) {
            synchronized (zzkc.class) {
                if (a == null) {
                    a = new zzkc(new zzkh(context));
                }
            }
        }
        return a;
    }

    private final zzm d(Context context, String str, String str2, boolean z, boolean z2, boolean z3, long j2, String str3, String str4) {
        String str5;
        String str6;
        int i2;
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            this.f18217j.h().H().a("PackageManager is null, can not log app install information");
            return null;
        }
        try {
            str5 = packageManager.getInstallerPackageName(str);
        } catch (IllegalArgumentException unused) {
            this.f18217j.h().H().b("Error retrieving installer package name. appId", zzet.x(str));
            str5 = "Unknown";
        }
        if (str5 == null) {
            str5 = "manual_install";
        } else if ("com.android.vending".equals(str5)) {
            str5 = HttpUrl.FRAGMENT_ENCODE_SET;
        }
        String str7 = str5;
        try {
            PackageInfo e2 = Wrappers.a(context).e(str, 0);
            if (e2 != null) {
                CharSequence d2 = Wrappers.a(context).d(str);
                if (!TextUtils.isEmpty(d2)) {
                    d2.toString();
                }
                str6 = e2.versionName;
                i2 = e2.versionCode;
            } else {
                str6 = "Unknown";
                i2 = Integer.MIN_VALUE;
            }
            this.f18217j.G();
            return new zzm(str, str2, str6, i2, str7, this.f18217j.y().C(), this.f18217j.I().w(context, str), (String) null, z, false, HttpUrl.FRAGMENT_ENCODE_SET, 0L, this.f18217j.y().K(str) ? j2 : 0L, 0, z2, z3, false, str3, (Boolean) null, 0L, (List<String>) null, (zzky.b() && this.f18217j.y().B(str, zzap.N0)) ? str4 : null);
        } catch (PackageManager.NameNotFoundException unused2) {
            this.f18217j.h().H().c("Error retrieving newly installed package info. appId, appName", zzet.x(str), "Unknown");
            return null;
        }
    }

    private final zzm e(String str) {
        z3 j0 = W().j0(str);
        if (j0 == null || TextUtils.isEmpty(j0.T())) {
            this.f18217j.h().O().b("No app data available; dropping", str);
            return null;
        }
        Boolean K = K(j0);
        if (K == null || K.booleanValue()) {
            return new zzm(str, j0.A(), j0.T(), j0.V(), j0.X(), j0.Z(), j0.b0(), (String) null, j0.e0(), false, j0.M(), j0.k(), 0L, 0, j0.l(), j0.m(), false, j0.D(), j0.n(), j0.d0(), j0.o(), (zzky.b() && this.f18217j.y().B(str, zzap.N0)) ? j0.G() : null);
        }
        this.f18217j.h().H().b("App version does not match; dropping. appId", zzet.x(str));
        return null;
    }

    private final p3 h0() {
        p3 p3Var = this.f18212e;
        if (p3Var != null) {
            return p3Var;
        }
        throw new IllegalStateException("Network broadcast receiver not created");
    }

    private final zzjy i0() {
        N(this.f18213f);
        return this.f18213f;
    }

    private final void j0() {
        this.f18217j.g().d();
    }

    private final long k0() {
        long a2 = this.f18217j.j().a();
        r3 B = this.f18217j.B();
        B.p();
        B.d();
        long a3 = B.f17926j.a();
        if (a3 == 0) {
            a3 = 1 + B.l().z0().nextInt(86400000);
            B.f17926j.b(a3);
        }
        return ((((a2 + a3) / 1000) / 60) / 60) / 24;
    }

    @VisibleForTesting
    private static void l(zzbr.zzc.zza zzaVar, int i2, String str) {
        List<zzbr.zze> G = zzaVar.G();
        for (int i3 = 0; i3 < G.size(); i3++) {
            if ("_err".equals(G.get(i3).B())) {
                return;
            }
        }
        zzaVar.D((zzbr.zze) ((zzfd) zzbr.zze.T().C("_err").B(Long.valueOf(i2).longValue()).y())).D((zzbr.zze) ((zzfd) zzbr.zze.T().C("_ev").E(str).y()));
    }

    private final boolean l0() {
        j0();
        c0();
        return W().F0() || !TextUtils.isEmpty(W().y());
    }

    @VisibleForTesting
    private static void m(zzbr.zzc.zza zzaVar, String str) {
        List<zzbr.zze> G = zzaVar.G();
        for (int i2 = 0; i2 < G.size(); i2++) {
            if (str.equals(G.get(i2).B())) {
                zzaVar.I(i2);
                return;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void m0() {
        /*
            Method dump skipped, instructions count: 648
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzkc.m0():void");
    }

    private static void n(zzbr.zzg.zza zzaVar) {
        zzaVar.N(Long.MAX_VALUE).T(Long.MIN_VALUE);
        for (int i2 = 0; i2 < zzaVar.L(); i2++) {
            zzbr.zzc M = zzaVar.M(i2);
            if (M.W() < zzaVar.j0()) {
                zzaVar.N(M.W());
            }
            if (M.W() > zzaVar.n0()) {
                zzaVar.T(M.W());
            }
        }
    }

    @VisibleForTesting
    private final void o(zzbr.zzg.zza zzaVar, long j2, boolean z) {
        String str = z ? "_se" : "_lte";
        m7 o0 = W().o0(zzaVar.C0(), str);
        m7 m7Var = (o0 == null || o0.f17875e == null) ? new m7(zzaVar.C0(), "auto", str, this.f18217j.j().a(), Long.valueOf(j2)) : new m7(zzaVar.C0(), "auto", str, this.f18217j.j().a(), Long.valueOf(((Long) o0.f17875e).longValue() + j2));
        zzbr.zzk zzkVar = (zzbr.zzk) ((zzfd) zzbr.zzk.X().C(str).B(this.f18217j.j().a()).E(((Long) m7Var.f17875e).longValue()).y());
        boolean z2 = false;
        int w = zzkg.w(zzaVar, str);
        if (w >= 0) {
            zzaVar.B(w, zzkVar);
            z2 = true;
        }
        if (!z2) {
            zzaVar.G(zzkVar);
        }
        if (j2 > 0) {
            W().T(m7Var);
            this.f18217j.h().O().c("Updated engagement user property. scope, value", z ? "session-scoped" : "lifetime", m7Var.f17875e);
        }
    }

    private final void r(z3 z3Var) {
        j0();
        if (TextUtils.isEmpty(z3Var.A()) && TextUtils.isEmpty(z3Var.D())) {
            A(z3Var.t(), 204, null, null, null);
            return;
        }
        zzx y = this.f18217j.y();
        Uri.Builder builder = new Uri.Builder();
        String A = z3Var.A();
        if (TextUtils.isEmpty(A)) {
            A = z3Var.D();
        }
        c.e.a aVar = null;
        Uri.Builder encodedAuthority = builder.scheme(zzap.l.a(null)).encodedAuthority(zzap.m.a(null));
        String valueOf = String.valueOf(A);
        encodedAuthority.path(valueOf.length() != 0 ? "config/app/".concat(valueOf) : new String("config/app/")).appendQueryParameter("app_instance_id", z3Var.x()).appendQueryParameter("platform", "android").appendQueryParameter("gmp_version", String.valueOf(y.C()));
        String uri = builder.build().toString();
        try {
            URL url = new URL(uri);
            this.f18217j.h().P().b("Fetching remote configuration", z3Var.t());
            zzbo.zzb w = S().w(z3Var.t());
            String B = S().B(z3Var.t());
            if (w != null && !TextUtils.isEmpty(B)) {
                aVar = new c.e.a();
                aVar.put("If-Modified-Since", B);
            }
            this.r = true;
            zzex U = U();
            String t = z3Var.t();
            j7 j7Var = new j7(this);
            U.d();
            U.t();
            Preconditions.k(url);
            Preconditions.k(j7Var);
            U.g().C(new m3(U, t, url, null, aVar, j7Var));
        } catch (MalformedURLException unused) {
            this.f18217j.h().H().c("Failed to parse config URL. Not fetching. appId", zzet.x(z3Var.t()), uri);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void u(zzkh zzkhVar) {
        this.f18217j.g().d();
        c cVar = new c(this);
        cVar.u();
        this.f18211d = cVar;
        this.f18217j.y().q(this.f18209b);
        q7 q7Var = new q7(this);
        q7Var.u();
        this.f18214g = q7Var;
        s5 s5Var = new s5(this);
        s5Var.u();
        this.f18216i = s5Var;
        zzjy zzjyVar = new zzjy(this);
        zzjyVar.u();
        this.f18213f = zzjyVar;
        this.f18212e = new p3(this);
        if (this.p != this.q) {
            this.f18217j.h().H().c("Not all upload components initialized", Integer.valueOf(this.p), Integer.valueOf(this.q));
        }
        this.f18218k = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00b0, code lost:
    
        r6.f18217j.B().f17924h.b(r6.f18217j.j().a());
     */
    /* JADX WARN: Removed duplicated region for block: B:49:0x013a A[Catch: all -> 0x018d, TryCatch #1 {all -> 0x018d, blocks: (B:5:0x0029, B:12:0x0045, B:13:0x0179, B:23:0x0061, B:30:0x00b0, B:31:0x00c5, B:34:0x00cd, B:36:0x00d9, B:38:0x00df, B:42:0x00ec, B:47:0x0124, B:49:0x013a, B:50:0x0162, B:52:0x016c, B:54:0x0172, B:55:0x0176, B:56:0x014a, B:57:0x0103, B:59:0x010d), top: B:4:0x0029, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x014a A[Catch: all -> 0x018d, TryCatch #1 {all -> 0x018d, blocks: (B:5:0x0029, B:12:0x0045, B:13:0x0179, B:23:0x0061, B:30:0x00b0, B:31:0x00c5, B:34:0x00cd, B:36:0x00d9, B:38:0x00df, B:42:0x00ec, B:47:0x0124, B:49:0x013a, B:50:0x0162, B:52:0x016c, B:54:0x0172, B:55:0x0176, B:56:0x014a, B:57:0x0103, B:59:0x010d), top: B:4:0x0029, outer: #0 }] */
    @com.google.android.gms.common.util.VisibleForTesting
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final void A(java.lang.String r7, int r8, java.lang.Throwable r9, byte[] r10, java.util.Map<java.lang.String, java.util.List<java.lang.String>> r11) {
        /*
            Method dump skipped, instructions count: 413
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzkc.A(java.lang.String, int, java.lang.Throwable, byte[], java.util.Map):void");
    }

    final void B(boolean z) {
        m0();
    }

    @Override // com.google.android.gms.measurement.internal.s4
    public final zzw G() {
        return this.f18217j.G();
    }

    public final zzx J() {
        return this.f18217j.y();
    }

    final void O(zzkj zzkjVar, zzm zzmVar) {
        j0();
        c0();
        if (TextUtils.isEmpty(zzmVar.f18235g) && TextUtils.isEmpty(zzmVar.w)) {
            return;
        }
        if (!zzmVar.m) {
            T(zzmVar);
            return;
        }
        if (!this.f18217j.y().B(zzmVar.f18234f, zzap.k0)) {
            this.f18217j.h().O().b("Removing user property", this.f18217j.J().B(zzkjVar.f18224g));
            W().w0();
            try {
                T(zzmVar);
                W().m0(zzmVar.f18234f, zzkjVar.f18224g);
                W().w();
                this.f18217j.h().O().b("User property removed", this.f18217j.J().B(zzkjVar.f18224g));
                return;
            } finally {
            }
        }
        if ("_npa".equals(zzkjVar.f18224g) && zzmVar.x != null) {
            this.f18217j.h().O().a("Falling back to manifest metadata value for ad personalization");
            v(new zzkj("_npa", this.f18217j.j().a(), Long.valueOf(zzmVar.x.booleanValue() ? 1L : 0L), "auto"), zzmVar);
            return;
        }
        this.f18217j.h().O().b("Removing user property", this.f18217j.J().B(zzkjVar.f18224g));
        W().w0();
        try {
            T(zzmVar);
            W().m0(zzmVar.f18234f, zzkjVar.f18224g);
            W().w();
            this.f18217j.h().O().b("User property removed", this.f18217j.J().B(zzkjVar.f18224g));
        } finally {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:108|109|(2:111|(8:113|(3:115|(2:117|(1:119))(1:138)|120)(1:139)|121|(1:123)(1:137)|124|125|126|(4:128|(1:130)|131|(1:133))))|140|125|126|(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x03be, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x03bf, code lost:
    
        r21.f18217j.h().H().c("Application info is null, first open report might be inaccurate. appId", com.google.android.gms.measurement.internal.zzet.x(r22.f18234f), r0);
        r0 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:128:0x03d7 A[Catch: all -> 0x04d5, TryCatch #0 {all -> 0x04d5, blocks: (B:30:0x00b9, B:32:0x00c9, B:34:0x00d7, B:36:0x00e1, B:38:0x00e5, B:41:0x00f6, B:43:0x010e, B:45:0x0136, B:47:0x0142, B:49:0x0159, B:51:0x0181, B:53:0x01cb, B:57:0x01de, B:59:0x01f2, B:61:0x01fd, B:64:0x020c, B:66:0x0214, B:68:0x021a, B:71:0x0229, B:73:0x022c, B:74:0x0250, B:76:0x0255, B:78:0x0275, B:81:0x0289, B:83:0x02aa, B:84:0x02b8, B:86:0x02e9, B:87:0x02f1, B:89:0x02f5, B:90:0x02f8, B:92:0x0319, B:96:0x03f3, B:97:0x03f6, B:98:0x0465, B:100:0x0475, B:102:0x048d, B:103:0x0494, B:104:0x04c6, B:109:0x0332, B:111:0x035d, B:113:0x0365, B:115:0x036d, B:119:0x0381, B:121:0x038f, B:124:0x039a, B:126:0x03ac, B:128:0x03d7, B:130:0x03dd, B:131:0x03e2, B:133:0x03e8, B:136:0x03bf, B:138:0x0387, B:143:0x0345, B:147:0x040e, B:149:0x0442, B:150:0x044a, B:152:0x044e, B:153:0x0451, B:155:0x04a9, B:157:0x04ad, B:160:0x0265, B:166:0x0118, B:170:0x0122), top: B:29:0x00b9, inners: #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x022c A[Catch: all -> 0x04d5, TryCatch #0 {all -> 0x04d5, blocks: (B:30:0x00b9, B:32:0x00c9, B:34:0x00d7, B:36:0x00e1, B:38:0x00e5, B:41:0x00f6, B:43:0x010e, B:45:0x0136, B:47:0x0142, B:49:0x0159, B:51:0x0181, B:53:0x01cb, B:57:0x01de, B:59:0x01f2, B:61:0x01fd, B:64:0x020c, B:66:0x0214, B:68:0x021a, B:71:0x0229, B:73:0x022c, B:74:0x0250, B:76:0x0255, B:78:0x0275, B:81:0x0289, B:83:0x02aa, B:84:0x02b8, B:86:0x02e9, B:87:0x02f1, B:89:0x02f5, B:90:0x02f8, B:92:0x0319, B:96:0x03f3, B:97:0x03f6, B:98:0x0465, B:100:0x0475, B:102:0x048d, B:103:0x0494, B:104:0x04c6, B:109:0x0332, B:111:0x035d, B:113:0x0365, B:115:0x036d, B:119:0x0381, B:121:0x038f, B:124:0x039a, B:126:0x03ac, B:128:0x03d7, B:130:0x03dd, B:131:0x03e2, B:133:0x03e8, B:136:0x03bf, B:138:0x0387, B:143:0x0345, B:147:0x040e, B:149:0x0442, B:150:0x044a, B:152:0x044e, B:153:0x0451, B:155:0x04a9, B:157:0x04ad, B:160:0x0265, B:166:0x0118, B:170:0x0122), top: B:29:0x00b9, inners: #1, #2, #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final void P(com.google.android.gms.measurement.internal.zzm r22) {
        /*
            Method dump skipped, instructions count: 1248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzkc.P(com.google.android.gms.measurement.internal.zzm):void");
    }

    final void Q(zzv zzvVar) {
        zzm e2 = e(zzvVar.f18240f);
        if (e2 != null) {
            R(zzvVar, e2);
        }
    }

    final void R(zzv zzvVar, zzm zzmVar) {
        Preconditions.k(zzvVar);
        Preconditions.g(zzvVar.f18240f);
        Preconditions.k(zzvVar.f18242h);
        Preconditions.g(zzvVar.f18242h.f18224g);
        j0();
        c0();
        if (TextUtils.isEmpty(zzmVar.f18235g) && TextUtils.isEmpty(zzmVar.w)) {
            return;
        }
        if (!zzmVar.m) {
            T(zzmVar);
            return;
        }
        W().w0();
        try {
            T(zzmVar);
            zzv q0 = W().q0(zzvVar.f18240f, zzvVar.f18242h.f18224g);
            if (q0 != null) {
                this.f18217j.h().O().c("Removing conditional user property", zzvVar.f18240f, this.f18217j.J().B(zzvVar.f18242h.f18224g));
                W().s0(zzvVar.f18240f, zzvVar.f18242h.f18224g);
                if (q0.f18244j) {
                    W().m0(zzvVar.f18240f, zzvVar.f18242h.f18224g);
                }
                zzan zzanVar = zzvVar.p;
                if (zzanVar != null) {
                    zzam zzamVar = zzanVar.f18068g;
                    Bundle Y = zzamVar != null ? zzamVar.Y() : null;
                    zzkk I = this.f18217j.I();
                    String str = zzvVar.f18240f;
                    zzan zzanVar2 = zzvVar.p;
                    M(I.C(str, zzanVar2.f18067f, Y, q0.f18241g, zzanVar2.f18070i, true, false), zzmVar);
                }
            } else {
                this.f18217j.h().K().c("Conditional user property doesn't exist", zzet.x(zzvVar.f18240f), this.f18217j.J().B(zzvVar.f18242h.f18224g));
            }
            W().w();
        } finally {
            W().A0();
        }
    }

    public final zzfr S() {
        N(this.f18209b);
        return this.f18209b;
    }

    final z3 T(zzm zzmVar) {
        j0();
        c0();
        Preconditions.k(zzmVar);
        Preconditions.g(zzmVar.f18234f);
        z3 j0 = W().j0(zzmVar.f18234f);
        String y = this.f18217j.B().y(zzmVar.f18234f);
        if (!zzkm.b() || !zzap.V0.a(null).booleanValue()) {
            return b(zzmVar, j0, y);
        }
        if (j0 == null) {
            j0 = new z3(this.f18217j, zzmVar.f18234f);
            j0.c(this.f18217j.I().C0());
            j0.C(y);
        } else if (!y.equals(j0.J())) {
            j0.C(y);
            j0.c(this.f18217j.I().C0());
        }
        j0.r(zzmVar.f18235g);
        j0.v(zzmVar.w);
        if (zzky.b() && this.f18217j.y().B(j0.t(), zzap.N0)) {
            j0.z(zzmVar.A);
        }
        if (!TextUtils.isEmpty(zzmVar.p)) {
            j0.F(zzmVar.p);
        }
        long j2 = zzmVar.f18238j;
        if (j2 != 0) {
            j0.y(j2);
        }
        if (!TextUtils.isEmpty(zzmVar.f18236h)) {
            j0.I(zzmVar.f18236h);
        }
        j0.u(zzmVar.o);
        String str = zzmVar.f18237i;
        if (str != null) {
            j0.L(str);
        }
        j0.B(zzmVar.f18239k);
        j0.e(zzmVar.m);
        if (!TextUtils.isEmpty(zzmVar.l)) {
            j0.O(zzmVar.l);
        }
        j0.c0(zzmVar.q);
        j0.s(zzmVar.t);
        j0.w(zzmVar.u);
        if (this.f18217j.y().B(zzmVar.f18234f, zzap.k0)) {
            j0.b(zzmVar.x);
        }
        j0.E(zzmVar.y);
        if (j0.f()) {
            W().O(j0);
        }
        return j0;
    }

    public final zzex U() {
        N(this.f18210c);
        return this.f18210c;
    }

    final String V(zzm zzmVar) {
        try {
            return (String) this.f18217j.g().w(new l7(this, zzmVar)).get(30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e2) {
            this.f18217j.h().H().c("Failed to get app instance id. appId", zzet.x(zzmVar.f18234f), e2);
            return null;
        }
    }

    public final c W() {
        N(this.f18211d);
        return this.f18211d;
    }

    public final q7 X() {
        N(this.f18214g);
        return this.f18214g;
    }

    public final s5 Y() {
        N(this.f18216i);
        return this.f18216i;
    }

    public final zzkg Z() {
        N(this.f18215h);
        return this.f18215h;
    }

    public final zzer a0() {
        return this.f18217j.J();
    }

    public final zzkk b0() {
        return this.f18217j.I();
    }

    final void c0() {
        if (!this.f18218k) {
            throw new IllegalStateException("UploadController is not initialized");
        }
    }

    final void d0() {
        z3 j0;
        String str;
        j0();
        c0();
        this.t = true;
        try {
            this.f18217j.G();
            Boolean a0 = this.f18217j.R().a0();
            if (a0 == null) {
                this.f18217j.h().K().a("Upload data called on the client side before use of service was decided");
                return;
            }
            if (a0.booleanValue()) {
                this.f18217j.h().H().a("Upload called in the client side when service should be used");
                return;
            }
            if (this.n > 0) {
                m0();
                return;
            }
            j0();
            if (this.w != null) {
                this.f18217j.h().P().a("Uploading requested multiple times");
                return;
            }
            if (!U().z()) {
                this.f18217j.h().P().a("Network not connected, ignoring upload request");
                m0();
                return;
            }
            long a2 = this.f18217j.j().a();
            E(null, a2 - zzx.U());
            long a3 = this.f18217j.B().f17922f.a();
            if (a3 != 0) {
                this.f18217j.h().O().b("Uploading events. Elapsed time since last upload attempt (ms)", Long.valueOf(Math.abs(a2 - a3)));
            }
            String y = W().y();
            if (TextUtils.isEmpty(y)) {
                this.y = -1L;
                String H = W().H(a2 - zzx.U());
                if (!TextUtils.isEmpty(H) && (j0 = W().j0(H)) != null) {
                    r(j0);
                }
            } else {
                if (this.y == -1) {
                    this.y = W().Y();
                }
                List<Pair<zzbr.zzg, Long>> J = W().J(y, this.f18217j.y().t(y, zzap.n), Math.max(0, this.f18217j.y().t(y, zzap.o)));
                if (!J.isEmpty()) {
                    Iterator<Pair<zzbr.zzg, Long>> it = J.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            str = null;
                            break;
                        }
                        zzbr.zzg zzgVar = (zzbr.zzg) it.next().first;
                        if (!TextUtils.isEmpty(zzgVar.d0())) {
                            str = zzgVar.d0();
                            break;
                        }
                    }
                    if (str != null) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= J.size()) {
                                break;
                            }
                            zzbr.zzg zzgVar2 = (zzbr.zzg) J.get(i2).first;
                            if (!TextUtils.isEmpty(zzgVar2.d0()) && !zzgVar2.d0().equals(str)) {
                                J = J.subList(0, i2);
                                break;
                            }
                            i2++;
                        }
                    }
                    zzbr.zzf.zza F = zzbr.zzf.F();
                    int size = J.size();
                    ArrayList arrayList = new ArrayList(J.size());
                    boolean z = zzx.X() && this.f18217j.y().x(y);
                    for (int i3 = 0; i3 < size; i3++) {
                        zzbr.zzg.zza v = ((zzbr.zzg) J.get(i3).first).v();
                        arrayList.add((Long) J.get(i3).second);
                        zzbr.zzg.zza C = v.q0(this.f18217j.y().C()).C(a2);
                        this.f18217j.G();
                        C.Q(false);
                        if (!z) {
                            v.N0();
                        }
                        if (this.f18217j.y().B(y, zzap.q0)) {
                            v.G0(Z().x(((zzbr.zzg) ((zzfd) v.y())).j()));
                        }
                        F.w(v);
                    }
                    String D = this.f18217j.h().C(2) ? Z().D((zzbr.zzf) ((zzfd) F.y())) : null;
                    Z();
                    byte[] j2 = ((zzbr.zzf) ((zzfd) F.y())).j();
                    String a4 = zzap.x.a(null);
                    try {
                        URL url = new URL(a4);
                        Preconditions.a(!arrayList.isEmpty());
                        if (this.w != null) {
                            this.f18217j.h().H().a("Set uploading progress before finishing the previous upload");
                        } else {
                            this.w = new ArrayList(arrayList);
                        }
                        this.f18217j.B().f17923g.b(a2);
                        this.f18217j.h().P().d("Uploading data. app, uncompressed size, data", size > 0 ? F.A(0).L2() : "?", Integer.valueOf(j2.length), D);
                        this.s = true;
                        zzex U = U();
                        k7 k7Var = new k7(this, y);
                        U.d();
                        U.t();
                        Preconditions.k(url);
                        Preconditions.k(j2);
                        Preconditions.k(k7Var);
                        U.g().C(new m3(U, y, url, j2, null, k7Var));
                    } catch (MalformedURLException unused) {
                        this.f18217j.h().H().c("Failed to parse upload URL. Not uploading. appId", zzet.x(y), a4);
                    }
                }
            }
        } finally {
            this.t = false;
            F();
        }
    }

    final void e0() {
        j0();
        c0();
        if (!this.m) {
            this.m = true;
            j0();
            c0();
            if ((this.f18217j.y().r(zzap.n0) || I()) && H()) {
                int a2 = a(this.v);
                int F = this.f18217j.T().F();
                j0();
                if (a2 > F) {
                    this.f18217j.h().H().c("Panic: can't downgrade version. Previous, current version", Integer.valueOf(a2), Integer.valueOf(F));
                } else if (a2 < F) {
                    if (C(F, this.v)) {
                        this.f18217j.h().P().c("Storage version upgraded. Previous, current version", Integer.valueOf(a2), Integer.valueOf(F));
                    } else {
                        this.f18217j.h().H().c("Storage version upgrade failed. Previous, current version", Integer.valueOf(a2), Integer.valueOf(F));
                    }
                }
            }
        }
        if (this.l || this.f18217j.y().r(zzap.n0)) {
            return;
        }
        this.f18217j.h().N().a("This instance being marked as an uploader");
        this.l = true;
        m0();
    }

    @Override // com.google.android.gms.measurement.internal.s4
    public final Context f() {
        return this.f18217j.f();
    }

    final void f0() {
        this.q++;
    }

    @Override // com.google.android.gms.measurement.internal.s4
    public final zzfu g() {
        return this.f18217j.g();
    }

    final zzfx g0() {
        return this.f18217j;
    }

    @Override // com.google.android.gms.measurement.internal.s4
    public final zzet h() {
        return this.f18217j.h();
    }

    protected final void i() {
        this.f18217j.g().d();
        W().C0();
        if (this.f18217j.B().f17922f.a() == 0) {
            this.f18217j.B().f17922f.b(this.f18217j.j().a());
        }
        m0();
    }

    @Override // com.google.android.gms.measurement.internal.s4
    public final Clock j() {
        return this.f18217j.j();
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0156, code lost:
    
        r8.f18217j.B().f17924h.b(r8.f18217j.j().a());
     */
    @com.google.android.gms.common.util.VisibleForTesting
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final void k(int r9, java.lang.Throwable r10, byte[] r11, java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 388
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzkc.k(int, java.lang.Throwable, byte[], java.lang.String):void");
    }

    final void p(zzan zzanVar, zzm zzmVar) {
        List<zzv> L;
        List<zzv> L2;
        List<zzv> L3;
        List<String> list;
        zzan zzanVar2 = zzanVar;
        Preconditions.k(zzmVar);
        Preconditions.g(zzmVar.f18234f);
        j0();
        c0();
        String str = zzmVar.f18234f;
        long j2 = zzanVar2.f18070i;
        if (Z().R(zzanVar2, zzmVar)) {
            if (!zzmVar.m) {
                T(zzmVar);
                return;
            }
            if (this.f18217j.y().B(str, zzap.v0) && (list = zzmVar.z) != null) {
                if (!list.contains(zzanVar2.f18067f)) {
                    this.f18217j.h().O().d("Dropping non-safelisted event. appId, event name, origin", str, zzanVar2.f18067f, zzanVar2.f18069h);
                    return;
                } else {
                    Bundle Y = zzanVar2.f18068g.Y();
                    Y.putLong("ga_safelisted", 1L);
                    zzanVar2 = new zzan(zzanVar2.f18067f, new zzam(Y), zzanVar2.f18069h, zzanVar2.f18070i);
                }
            }
            W().w0();
            try {
                c W = W();
                Preconditions.g(str);
                W.d();
                W.t();
                if (j2 < 0) {
                    W.h().K().c("Invalid time querying timed out conditional properties", zzet.x(str), Long.valueOf(j2));
                    L = Collections.emptyList();
                } else {
                    L = W.L("active=0 and app_id=? and abs(? - creation_timestamp) > trigger_timeout", new String[]{str, String.valueOf(j2)});
                }
                for (zzv zzvVar : L) {
                    if (zzvVar != null) {
                        this.f18217j.h().O().d("User property timed out", zzvVar.f18240f, this.f18217j.J().B(zzvVar.f18242h.f18224g), zzvVar.f18242h.y());
                        if (zzvVar.l != null) {
                            M(new zzan(zzvVar.l, j2), zzmVar);
                        }
                        W().s0(str, zzvVar.f18242h.f18224g);
                    }
                }
                c W2 = W();
                Preconditions.g(str);
                W2.d();
                W2.t();
                if (j2 < 0) {
                    W2.h().K().c("Invalid time querying expired conditional properties", zzet.x(str), Long.valueOf(j2));
                    L2 = Collections.emptyList();
                } else {
                    L2 = W2.L("active<>0 and app_id=? and abs(? - triggered_timestamp) > time_to_live", new String[]{str, String.valueOf(j2)});
                }
                ArrayList arrayList = new ArrayList(L2.size());
                for (zzv zzvVar2 : L2) {
                    if (zzvVar2 != null) {
                        this.f18217j.h().O().d("User property expired", zzvVar2.f18240f, this.f18217j.J().B(zzvVar2.f18242h.f18224g), zzvVar2.f18242h.y());
                        W().m0(str, zzvVar2.f18242h.f18224g);
                        zzan zzanVar3 = zzvVar2.p;
                        if (zzanVar3 != null) {
                            arrayList.add(zzanVar3);
                        }
                        W().s0(str, zzvVar2.f18242h.f18224g);
                    }
                }
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    M(new zzan((zzan) obj, j2), zzmVar);
                }
                c W3 = W();
                String str2 = zzanVar2.f18067f;
                Preconditions.g(str);
                Preconditions.g(str2);
                W3.d();
                W3.t();
                if (j2 < 0) {
                    W3.h().K().d("Invalid time querying triggered conditional properties", zzet.x(str), W3.k().y(str2), Long.valueOf(j2));
                    L3 = Collections.emptyList();
                } else {
                    L3 = W3.L("active=0 and app_id=? and trigger_event_name=? and abs(? - creation_timestamp) <= trigger_timeout", new String[]{str, str2, String.valueOf(j2)});
                }
                ArrayList arrayList2 = new ArrayList(L3.size());
                for (zzv zzvVar3 : L3) {
                    if (zzvVar3 != null) {
                        zzkj zzkjVar = zzvVar3.f18242h;
                        m7 m7Var = new m7(zzvVar3.f18240f, zzvVar3.f18241g, zzkjVar.f18224g, j2, zzkjVar.y());
                        if (W().T(m7Var)) {
                            this.f18217j.h().O().d("User property triggered", zzvVar3.f18240f, this.f18217j.J().B(m7Var.f17873c), m7Var.f17875e);
                        } else {
                            this.f18217j.h().H().d("Too many active user properties, ignoring", zzet.x(zzvVar3.f18240f), this.f18217j.J().B(m7Var.f17873c), m7Var.f17875e);
                        }
                        zzan zzanVar4 = zzvVar3.n;
                        if (zzanVar4 != null) {
                            arrayList2.add(zzanVar4);
                        }
                        zzvVar3.f18242h = new zzkj(m7Var);
                        zzvVar3.f18244j = true;
                        W().U(zzvVar3);
                    }
                }
                M(zzanVar2, zzmVar);
                int size2 = arrayList2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    M(new zzan((zzan) obj2, j2), zzmVar);
                }
                W().w();
            } finally {
                W().A0();
            }
        }
    }

    final void q(zzan zzanVar, String str) {
        z3 j0 = W().j0(str);
        if (j0 == null || TextUtils.isEmpty(j0.T())) {
            this.f18217j.h().O().b("No app data available; dropping event", str);
            return;
        }
        Boolean K = K(j0);
        if (K == null) {
            if (!"_ui".equals(zzanVar.f18067f)) {
                this.f18217j.h().K().b("Could not find package. appId", zzet.x(str));
            }
        } else if (!K.booleanValue()) {
            this.f18217j.h().H().b("App version does not match; dropping event. appId", zzet.x(str));
            return;
        }
        p(zzanVar, new zzm(str, j0.A(), j0.T(), j0.V(), j0.X(), j0.Z(), j0.b0(), (String) null, j0.e0(), false, j0.M(), j0.k(), 0L, 0, j0.l(), j0.m(), false, j0.D(), j0.n(), j0.d0(), j0.o(), (zzky.b() && this.f18217j.y().B(j0.t(), zzap.N0)) ? j0.G() : null));
    }

    final void s(f7 f7Var) {
        this.p++;
    }

    final void v(zzkj zzkjVar, zzm zzmVar) {
        h D;
        j0();
        c0();
        if (TextUtils.isEmpty(zzmVar.f18235g) && TextUtils.isEmpty(zzmVar.w)) {
            return;
        }
        if (!zzmVar.m) {
            T(zzmVar);
            return;
        }
        int o0 = this.f18217j.I().o0(zzkjVar.f18224g);
        if (o0 != 0) {
            this.f18217j.I();
            String F = zzkk.F(zzkjVar.f18224g, 24, true);
            String str = zzkjVar.f18224g;
            this.f18217j.I().T(zzmVar.f18234f, o0, "_ev", F, str != null ? str.length() : 0);
            return;
        }
        int j0 = this.f18217j.I().j0(zzkjVar.f18224g, zzkjVar.y());
        if (j0 != 0) {
            this.f18217j.I();
            String F2 = zzkk.F(zzkjVar.f18224g, 24, true);
            Object y = zzkjVar.y();
            this.f18217j.I().T(zzmVar.f18234f, j0, "_ev", F2, (y == null || !((y instanceof String) || (y instanceof CharSequence))) ? 0 : String.valueOf(y).length());
            return;
        }
        Object p0 = this.f18217j.I().p0(zzkjVar.f18224g, zzkjVar.y());
        if (p0 == null) {
            return;
        }
        if ("_sid".equals(zzkjVar.f18224g) && this.f18217j.y().Q(zzmVar.f18234f)) {
            long j2 = zzkjVar.f18225h;
            String str2 = zzkjVar.l;
            long j3 = 0;
            m7 o02 = W().o0(zzmVar.f18234f, "_sno");
            if (o02 != null) {
                Object obj = o02.f17875e;
                if (obj instanceof Long) {
                    j3 = ((Long) obj).longValue();
                    v(new zzkj("_sno", j2, Long.valueOf(j3 + 1), str2), zzmVar);
                }
            }
            if (o02 != null) {
                this.f18217j.h().K().b("Retrieved last session number from database does not contain a valid (long) value", o02.f17875e);
            }
            if (this.f18217j.y().B(zzmVar.f18234f, zzap.d0) && (D = W().D(zzmVar.f18234f, "_s")) != null) {
                j3 = D.f17785c;
                this.f18217j.h().P().b("Backfill the session number. Last used session number", Long.valueOf(j3));
            }
            v(new zzkj("_sno", j2, Long.valueOf(j3 + 1), str2), zzmVar);
        }
        m7 m7Var = new m7(zzmVar.f18234f, zzkjVar.l, zzkjVar.f18224g, zzkjVar.f18225h, p0);
        this.f18217j.h().O().c("Setting user property", this.f18217j.J().B(m7Var.f17873c), p0);
        W().w0();
        try {
            T(zzmVar);
            boolean T = W().T(m7Var);
            W().w();
            if (T) {
                this.f18217j.h().O().c("User property set", this.f18217j.J().B(m7Var.f17873c), m7Var.f17875e);
            } else {
                this.f18217j.h().H().c("Too many unique user properties are set. Ignoring user property", this.f18217j.J().B(m7Var.f17873c), m7Var.f17875e);
                this.f18217j.I().T(zzmVar.f18234f, 9, null, null, 0);
            }
        } finally {
            W().A0();
        }
    }

    @VisibleForTesting
    final void w(zzm zzmVar) {
        if (this.w != null) {
            ArrayList arrayList = new ArrayList();
            this.x = arrayList;
            arrayList.addAll(this.w);
        }
        c W = W();
        String str = zzmVar.f18234f;
        Preconditions.g(str);
        W.d();
        W.t();
        try {
            SQLiteDatabase x = W.x();
            String[] strArr = {str};
            int delete = x.delete(DeepLinkIntentReceiver.DeepLinksTargets.APPS, "app_id=?", strArr) + 0 + x.delete("events", "app_id=?", strArr) + x.delete("user_attributes", "app_id=?", strArr) + x.delete("conditional_properties", "app_id=?", strArr) + x.delete("raw_events", "app_id=?", strArr) + x.delete("raw_events_metadata", "app_id=?", strArr) + x.delete("queue", "app_id=?", strArr) + x.delete("audience_filter_values", "app_id=?", strArr) + x.delete("main_event_params", "app_id=?", strArr);
            if (delete > 0) {
                W.h().P().c("Reset analytics data. app, records", str, Integer.valueOf(delete));
            }
        } catch (SQLiteException e2) {
            W.h().H().c("Error resetting analytics data. appId, error", zzet.x(str), e2);
        }
        if (com.google.android.gms.internal.measurement.zzkh.b() && this.f18217j.y().r(zzap.S0)) {
            if (zzmVar.m) {
                P(zzmVar);
            }
        } else {
            zzm d2 = d(this.f18217j.f(), zzmVar.f18234f, zzmVar.f18235g, zzmVar.m, zzmVar.t, zzmVar.u, zzmVar.r, zzmVar.w, zzmVar.A);
            if (zzmVar.m) {
                P(d2);
            }
        }
    }

    final void x(zzv zzvVar) {
        zzm e2 = e(zzvVar.f18240f);
        if (e2 != null) {
            y(zzvVar, e2);
        }
    }

    final void y(zzv zzvVar, zzm zzmVar) {
        boolean z;
        Preconditions.k(zzvVar);
        Preconditions.g(zzvVar.f18240f);
        Preconditions.k(zzvVar.f18241g);
        Preconditions.k(zzvVar.f18242h);
        Preconditions.g(zzvVar.f18242h.f18224g);
        j0();
        c0();
        if (TextUtils.isEmpty(zzmVar.f18235g) && TextUtils.isEmpty(zzmVar.w)) {
            return;
        }
        if (!zzmVar.m) {
            T(zzmVar);
            return;
        }
        zzv zzvVar2 = new zzv(zzvVar);
        boolean z2 = false;
        zzvVar2.f18244j = false;
        W().w0();
        try {
            zzv q0 = W().q0(zzvVar2.f18240f, zzvVar2.f18242h.f18224g);
            if (q0 != null && !q0.f18241g.equals(zzvVar2.f18241g)) {
                this.f18217j.h().K().d("Updating a conditional user property with different origin. name, origin, origin (from DB)", this.f18217j.J().B(zzvVar2.f18242h.f18224g), zzvVar2.f18241g, q0.f18241g);
            }
            if (q0 != null && (z = q0.f18244j)) {
                zzvVar2.f18241g = q0.f18241g;
                zzvVar2.f18243i = q0.f18243i;
                zzvVar2.m = q0.m;
                zzvVar2.f18245k = q0.f18245k;
                zzvVar2.n = q0.n;
                zzvVar2.f18244j = z;
                zzkj zzkjVar = zzvVar2.f18242h;
                zzvVar2.f18242h = new zzkj(zzkjVar.f18224g, q0.f18242h.f18225h, zzkjVar.y(), q0.f18242h.l);
            } else if (TextUtils.isEmpty(zzvVar2.f18245k)) {
                zzkj zzkjVar2 = zzvVar2.f18242h;
                zzvVar2.f18242h = new zzkj(zzkjVar2.f18224g, zzvVar2.f18243i, zzkjVar2.y(), zzvVar2.f18242h.l);
                zzvVar2.f18244j = true;
                z2 = true;
            }
            if (zzvVar2.f18244j) {
                zzkj zzkjVar3 = zzvVar2.f18242h;
                m7 m7Var = new m7(zzvVar2.f18240f, zzvVar2.f18241g, zzkjVar3.f18224g, zzkjVar3.f18225h, zzkjVar3.y());
                if (W().T(m7Var)) {
                    this.f18217j.h().O().d("User property updated immediately", zzvVar2.f18240f, this.f18217j.J().B(m7Var.f17873c), m7Var.f17875e);
                } else {
                    this.f18217j.h().H().d("(2)Too many active user properties, ignoring", zzet.x(zzvVar2.f18240f), this.f18217j.J().B(m7Var.f17873c), m7Var.f17875e);
                }
                if (z2 && zzvVar2.n != null) {
                    M(new zzan(zzvVar2.n, zzvVar2.f18243i), zzmVar);
                }
            }
            if (W().U(zzvVar2)) {
                this.f18217j.h().O().d("Conditional property added", zzvVar2.f18240f, this.f18217j.J().B(zzvVar2.f18242h.f18224g), zzvVar2.f18242h.y());
            } else {
                this.f18217j.h().H().d("Too many conditional properties, ignoring", zzet.x(zzvVar2.f18240f), this.f18217j.J().B(zzvVar2.f18242h.f18224g), zzvVar2.f18242h.y());
            }
            W().w();
        } finally {
            W().A0();
        }
    }

    final void z(Runnable runnable) {
        j0();
        if (this.o == null) {
            this.o = new ArrayList();
        }
        this.o.add(runnable);
    }

    private zzkc(zzkh zzkhVar, zzfx zzfxVar) {
        this.f18218k = false;
        Preconditions.k(zzkhVar);
        zzfx a2 = zzfx.a(zzkhVar.a, null);
        this.f18217j = a2;
        this.y = -1L;
        zzkg zzkgVar = new zzkg(this);
        zzkgVar.u();
        this.f18215h = zzkgVar;
        zzex zzexVar = new zzex(this);
        zzexVar.u();
        this.f18210c = zzexVar;
        zzfr zzfrVar = new zzfr(this);
        zzfrVar.u();
        this.f18209b = zzfrVar;
        a2.g().z(new i7(this, zzkhVar));
    }
}
