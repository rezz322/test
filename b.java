package com.fuib.android.spot.presentation.tab;

import DW.ReferralScreenVO;
import EQ.h0;
import N7.Q;
import Oa.InterfaceC10808a;
import WX.a;
import WX.d;
import WX.g;
import ab.InterfaceC14057b;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.view.C14465m;
import androidx.view.Z;
import androidx.view.a0;
import com.appsflyer.attribution.RequestError;
import com.fuib.android.spot.data.db.entities.PushNotificationsDbEntity;
import com.fuib.android.spot.data.db.entities.ThreeDSOperation;
import com.fuib.android.spot.data.util.D;
import com.fuib.android.spot.data.vo.PushNotificationBundle;
import com.fuib.android.spot.feature_auth.FeatureAuth;
import com.fuib.android.spot.feature_currency_exchange.FeatureCurrencyExchange;
import com.fuib.android.spot.feature_hard_push.FeatureHardPush;
import com.fuib.android.spot.feature_invite_friend.FeatureInviteFriend;
import com.fuib.android.spot.feature_products_showcase.FeatureProductShowcase;
import com.fuib.android.spot.feature_transfer.FeatureTransfer;
import com.fuib.android.spot.mobile_refill.FeatureMobileRefill;
import com.fuib.android.spot.my_templates.FeatureMyTemplates;
import com.fuib.android.spot.navigation.feature.FeatureContract$Input;
import com.fuib.android.spot.presentation.common.activity.RateUsDialogInput;
import com.fuib.android.spot.presentation.tab.a;
import com.fuib.android.spot.presentation.tab.b;
import com.twilio.video.VideoDimensions;
import eV.UserProfileVO;
import eV.UserVo;
import gR.C18800s;
import gR.D0;
import gR.InterfaceC18796p0;
import gR.O0;
import gR.k1;
import h70.C19230P;
import h70.C19244f0;
import h70.C19253k;
import h70.E0;
import h70.InterfaceC19229O;
import id.C20039a;
import j8.H;
import java.util.List;
import k70.C21151i;
import k70.InterfaceC21149g;
import k70.InterfaceC21150h;
import k8.d;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import lR.InterfaceC22160a;
import o8.C23687j;
import o8.InterfaceC23680c;
import org.jetbrains.annotations.NotNull;
import rQ.InterfaceC25717a;
import sd.AbstractC26615a;
import sd.InterfaceC26670e;
import sd.InterfaceC26671f;
import sd.InterfaceC26672g;
import u8.InterfaceC27843i;
import x8.InterfaceC29796a;
import zP.C31378o;
import zP.FormDescriptor;
import zb.C31536a;

/* compiled from: MainViewModel.kt */
@Metadata(d1 = {"\u0000ì\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u009c\u00012\u00020\u0001:\u0002\u009d\u0001BÁ\u0001\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$\u0012\u0006\u0010'\u001a\u00020&\u0012\u0006\u0010)\u001a\u00020(\u0012\u0006\u0010+\u001a\u00020*\u0012\u0006\u0010-\u001a\u00020,\u0012\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b0\u00101J\u0010\u00103\u001a\u000202H\u0082@¢\u0006\u0004\b3\u00104J\u0018\u00107\u001a\u0002022\u0006\u00106\u001a\u000205H\u0082@¢\u0006\u0004\b7\u00108J\u001f\u0010=\u001a\u0002022\u0006\u0010:\u001a\u0002092\u0006\u0010<\u001a\u00020;H\u0002¢\u0006\u0004\b=\u0010>J\u0010\u0010?\u001a\u000202H\u0082@¢\u0006\u0004\b?\u00104J\u0010\u0010A\u001a\u00020@H\u0082@¢\u0006\u0004\bA\u00104J\u000f\u0010B\u001a\u000202H\u0002¢\u0006\u0004\bB\u0010CJ\u0010\u0010D\u001a\u000202H\u0082@¢\u0006\u0004\bD\u00104J\u000f\u0010E\u001a\u000202H\u0002¢\u0006\u0004\bE\u0010CJ\u0010\u0010F\u001a\u000202H\u0082@¢\u0006\u0004\bF\u00104J\u0010\u0010G\u001a\u000202H\u0082@¢\u0006\u0004\bG\u00104J\u0010\u0010H\u001a\u000202H\u0082@¢\u0006\u0004\bH\u00104J\u0010\u0010I\u001a\u000202H\u0082@¢\u0006\u0004\bI\u00104J\u0010\u0010J\u001a\u000202H\u0082@¢\u0006\u0004\bJ\u00104J\u0010\u0010K\u001a\u000202H\u0082@¢\u0006\u0004\bK\u00104J\u0010\u0010L\u001a\u000202H\u0082@¢\u0006\u0004\bL\u00104J\u0017\u0010O\u001a\u0002022\u0006\u0010N\u001a\u00020MH\u0002¢\u0006\u0004\bO\u0010PJ\u000f\u0010Q\u001a\u000202H\u0002¢\u0006\u0004\bQ\u0010CJ\u000f\u0010R\u001a\u000202H\u0002¢\u0006\u0004\bR\u0010CJ\r\u0010S\u001a\u000202¢\u0006\u0004\bS\u0010CJ\r\u0010T\u001a\u000202¢\u0006\u0004\bT\u0010CJ\r\u0010U\u001a\u000202¢\u0006\u0004\bU\u0010CJ\u001f\u0010Z\u001a\u0002022\u0006\u0010W\u001a\u00020V2\b\u0010Y\u001a\u0004\u0018\u00010X¢\u0006\u0004\bZ\u0010[J\u0010\u0010\\\u001a\u000202H\u0086@¢\u0006\u0004\b\\\u00104J\r\u0010]\u001a\u00020;¢\u0006\u0004\b]\u0010^J\r\u0010_\u001a\u00020;¢\u0006\u0004\b_\u0010^J\u0010\u0010`\u001a\u00020;H\u0086@¢\u0006\u0004\b`\u00104J\r\u0010a\u001a\u000202¢\u0006\u0004\ba\u0010CR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010kR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010mR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010oR\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010qR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010sR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010uR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010wR\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010yR\u0014\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010{R\u0014\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b|\u0010}R\u0014\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u0016\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R\u0016\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u0016\u0010/\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u0018\u0010\u0089\u0001\u001a\u00030\u0086\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0018\u0010\u008d\u0001\u001a\u00030\u008a\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0018\u0010\u008f\u0001\u001a\u00020;8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008e\u0001\u0010?R\u001b\u0010\u0092\u0001\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001R\u0018\u0010\u0094\u0001\u001a\u00020;8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0093\u0001\u0010?R$\u0010\u009b\u0001\u001a\n\u0012\u0005\u0012\u00030\u0096\u00010\u0095\u00018\u0006¢\u0006\u0010\n\u0006\b\u0097\u0001\u0010\u0098\u0001\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001¨\u0006\u009e\u0001"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/b;", "Landroidx/lifecycle/Z;", "Landroid/content/Context;", "appContext", "Lx8/a;", "appAnalyticSpec", "Lu8/i;", "appVersionProvider", "LgR/s;", "cardsAndAccountsGateway", "LrQ/a;", "plaDataFlow", "LEQ/h0;", "serviceDetailsDataFlow", "Lsd/f;", "navigationAsyncActionsConsumer", "Lsd/g;", "navigationAsyncActionsProvider", "LzP/o;", "formDispatcher", "Lo8/c;", "featureConfig", "LgR/k1;", "threeDsGateway", "LgR/D0;", "paymentGateway", "LgR/O0;", "pushNotificationsRepository", "LN7/Q;", "notificationHandler", "Lsd/e;", "navigatorActionProducer", "LlR/a;", "refIDRepository", "Lid/a;", "openRateUs", "LOa/a;", "hapticFeedbackStorage", "LYP/v;", "sharedResourceInitializer", "LXP/c;", "dynamicLinks", "Lcom/fuib/android/spot/data/util/D;", "pushNotificationPendingStorage", "LgR/p0;", "multiOfferRepo", "Lab/b;", "authFinishedFlowWrapper", "<init>", "(Landroid/content/Context;Lx8/a;Lu8/i;LgR/s;LrQ/a;LEQ/h0;Lsd/f;Lsd/g;LzP/o;Lo8/c;LgR/k1;LgR/D0;LgR/O0;LN7/Q;Lsd/e;LlR/a;Lid/a;LOa/a;LYP/v;LXP/c;Lcom/fuib/android/spot/data/util/D;LgR/p0;Lab/b;)V", "", "d0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lu8/D;", "launchPoint", "f0", "(Lu8/D;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LeV/G2;", "authenticatedUser", "", "isReAuth", "j0", "(LeV/G2;Z)V", "Z", "Lh70/E0;", "r0", "b0", "()V", "w0", "A0", "k0", "l0", "o0", "p0", "n0", "m0", "a0", "LDW/j;", "state", "g0", "(LDW/j;)V", "c0", "x0", "v0", "u0", "s0", "Lcom/fuib/android/spot/presentation/tab/a;", "event", "Landroid/net/Uri;", "referrer", "q0", "(Lcom/fuib/android/spot/presentation/tab/a;Landroid/net/Uri;)V", "t0", "i0", "()Z", "h0", "z0", "y0", "b", "Lx8/a;", "c", "Lu8/i;", "d", "Lsd/g;", "e", "LzP/o;", "f", "Lo8/c;", "g", "LgR/k1;", "h", "LgR/D0;", "i", "LgR/O0;", "j", "LN7/Q;", "k", "Lsd/e;", "l", "LlR/a;", "m", "Lid/a;", "n", "LOa/a;", "o", "LYP/v;", "p", "LXP/c;", "q", "Lcom/fuib/android/spot/data/util/D;", "r", "LgR/p0;", "s", "Lab/b;", "LYP/g;", "t", "LYP/g;", "deepLinkPendingTargetHandler", "LYP/s;", "u", "LYP/s;", "navigationAsyncActionHandler", "v", "waitingForNewIntent", "w", "Lh70/E0;", "handleLaunchIntentJob", "x", "isInitialLaunchHandled", "Lj70/g;", "Lcom/fuib/android/spot/presentation/tab/c;", "y", "Lj70/g;", "e0", "()Lj70/g;", "effects", "z", "a", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMainViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainViewModel.kt\ncom/fuib/android/spot/presentation/tab/MainViewModel\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,734:1\n49#2:735\n51#2:739\n17#2:740\n19#2:744\n56#2:745\n59#2:749\n46#3:736\n51#3:738\n46#3:741\n51#3:743\n46#3:746\n51#3:748\n105#4:737\n105#4:742\n105#4:747\n*S KotlinDebug\n*F\n+ 1 MainViewModel.kt\ncom/fuib/android/spot/presentation/tab/MainViewModel\n*L\n401#1:735\n401#1:739\n497#1:740\n497#1:744\n499#1:745\n499#1:749\n401#1:736\n401#1:738\n497#1:741\n497#1:743\n499#1:746\n499#1:748\n401#1:737\n497#1:742\n499#1:747\n*E\n"})
/* loaded from: classes3.dex */
public final class b extends Z {

    /* renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final InterfaceC29796a appAnalyticSpec;

    /* renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final InterfaceC27843i appVersionProvider;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final InterfaceC26672g navigationAsyncActionsProvider;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final C31378o formDispatcher;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final InterfaceC23680c featureConfig;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final k1 threeDsGateway;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final D0 paymentGateway;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final O0 pushNotificationsRepository;

    /* renamed from: j, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final Q notificationHandler;

    /* renamed from: k, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final InterfaceC26670e navigatorActionProducer;

    /* renamed from: l, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final InterfaceC22160a refIDRepository;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final C20039a openRateUs;

    /* renamed from: n, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final InterfaceC10808a hapticFeedbackStorage;

    /* renamed from: o, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final YP.v sharedResourceInitializer;

    /* renamed from: p, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final XP.c dynamicLinks;

    /* renamed from: q, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final D pushNotificationPendingStorage;

    /* renamed from: r, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final InterfaceC18796p0 multiOfferRepo;

    /* renamed from: s, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final InterfaceC14057b authFinishedFlowWrapper;

    /* renamed from: t, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final YP.g deepLinkPendingTargetHandler;

    /* renamed from: u, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final YP.s navigationAsyncActionHandler;

    /* renamed from: v, reason: collision with root package name and from kotlin metadata */
    public boolean waitingForNewIntent;

    /* renamed from: w, reason: collision with root package name and from kotlin metadata */
    public E0 handleLaunchIntentJob;

    /* renamed from: x, reason: collision with root package name and from kotlin metadata */
    public boolean isInitialLaunchHandled;

    /* renamed from: y, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final j70.g<com.fuib.android.spot.presentation.tab.c> effects;

    /* compiled from: MainViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* renamed from: com.fuib.android.spot.presentation.tab.b$b, reason: collision with other inner class name */
    public /* synthetic */ class C4047b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[u8.D.values().length];
            try {
                iArr[u8.D.SHORTCUT_CURRENCY_EXCHANGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[u8.D.SHORTCUT_MOBILE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[u8.D.SHORTCUT_TEMPLATES.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[u8.D.SHORTCUT_TRANSFERS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[DW.j.values().length];
            try {
                iArr2[DW.j.RE_INVITATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[DW.j.DECLINE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[DW.j.OFFER.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[DW.j.PARTNERSHIP_REFERRAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[DW.j.RE_PARTNERSHIP.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[DW.j.PARTNERSHIP_FRIEND.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[DW.j.WELCOME_REMINDER.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[DW.j.BRANCH_ATB.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[DW.j.EMPLOYEE_REJECT.ordinal()] = 9;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[DW.j.EMPLOYEE_SELFREJECT.ordinal()] = 10;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[DW.j.EMPLOYEE_EXISTING_CLIENT.ordinal()] = 11;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[DW.j.PARTNERSHIP_EXISTING_CLIENT.ordinal()] = 12;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[DW.j.PARTNERSHIP_NEW_CLIENT.ordinal()] = 13;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr2[DW.j.EMPLOYEE_NEW_CLIENT.ordinal()] = 14;
            } catch (NoSuchFieldError unused18) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* compiled from: MainViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.fuib.android.spot.presentation.tab.MainViewModel", f = "MainViewModel.kt", i = {0, 0}, l = {387}, m = "checkIfReAuthNeeded", n = {"this", "clearBackstack"}, s = {"L$0", "Z$0"})
    public static final class c extends ContinuationImpl {

        /* renamed from: a, reason: collision with root package name */
        public Object f131853a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f131854b;

        /* renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f131855c;

        /* renamed from: e, reason: collision with root package name */
        public int f131857e;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f131855c = obj;
            this.f131857e |= IntCompanionObject.MIN_VALUE;
            return b.this.Z(this);
        }
    }

    /* compiled from: MainViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.fuib.android.spot.presentation.tab.MainViewModel", f = "MainViewModel.kt", i = {0}, l = {549}, m = "checkReferralProgramState", n = {"this"}, s = {"L$0"})
    public static final class d extends ContinuationImpl {

        /* renamed from: a, reason: collision with root package name */
        public Object f131858a;

        /* renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f131859b;

        /* renamed from: d, reason: collision with root package name */
        public int f131861d;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f131859b = obj;
            this.f131861d |= IntCompanionObject.MIN_VALUE;
            return b.this.a0(this);
        }
    }

    /* compiled from: MainViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lh70/O;", "", "<anonymous>", "(Lh70/O;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.fuib.android.spot.presentation.tab.MainViewModel$checkUnsentPushNotifications$1", f = "MainViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class e extends SuspendLambda implements Function2<InterfaceC19229O, Continuation<? super Unit>, Object> {

        /* renamed from: a, reason: collision with root package name */
        public int f131862a;

        public e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        public static final CharSequence c(PushNotificationsDbEntity pushNotificationsDbEntity) {
            return "Push ID: " + pushNotificationsDbEntity.getMessageId() + ", Sent Time: " + pushNotificationsDbEntity.getSentTime();
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b.this.new e(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC19229O interfaceC19229O, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC19229O, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f131862a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List<PushNotificationsDbEntity> listC = b.this.pushNotificationsRepository.c();
            if (listC.isEmpty()) {
                H.k("UnsentPushNotifications", "No unsent push notifications found.", null, 4, null);
            } else {
                String strJoinToString$default = CollectionsKt.joinToString$default(listC, "\n", null, null, 0, null, new Function1() { // from class: YP.o
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return b.e.c((PushNotificationsDbEntity) obj2);
                    }
                }, 30, null);
                H.k("UnsentPushNotifications", "Found " + listC.size() + " unsent push notifications:\n" + strJoinToString$default, null, 4, null);
                b.this.x0();
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: MainViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class f implements Function0<Unit> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Continuation<Unit> f131864a;

        /* JADX WARN: Multi-variable type inference failed */
        public f(Continuation<? super Unit> continuation) {
            this.f131864a = continuation;
        }

        public final void a() {
            Continuation<Unit> continuation = this.f131864a;
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m977constructorimpl(Unit.INSTANCE));
            H.h("MainVM", "Clearing session finished", null, 4, null);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    /* compiled from: MainViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.fuib.android.spot.presentation.tab.MainViewModel", f = "MainViewModel.kt", i = {0, 0, 1, 1, 1, 2, 2, 2, 2}, l = {VideoDimensions.CIF_VIDEO_HEIGHT, 289, 291, 362}, m = "handleLaunchStartPoint", n = {"this", "launchPoint", "this", "launchPoint", "user", "this", "launchPoint", "user", "onboardingUser"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"})
    public static final class g extends ContinuationImpl {

        /* renamed from: a, reason: collision with root package name */
        public Object f131865a;

        /* renamed from: b, reason: collision with root package name */
        public Object f131866b;

        /* renamed from: c, reason: collision with root package name */
        public Object f131867c;

        /* renamed from: d, reason: collision with root package name */
        public Object f131868d;

        /* renamed from: e, reason: collision with root package name */
        public /* synthetic */ Object f131869e;

        /* renamed from: g, reason: collision with root package name */
        public int f131871g;

        public g(Continuation<? super g> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f131869e = obj;
            this.f131871g |= IntCompanionObject.MIN_VALUE;
            return b.this.f0(null, this);
        }
    }

    /* compiled from: MainViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class h<T> implements InterfaceC21150h {
        public h() {
        }

        @Override // k70.InterfaceC21150h
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Object a(List<ThreeDSOperation> list, Continuation<? super Unit> continuation) {
            H.h("MainVM", "3DS active operations updated, size: " + list.size(), null, 4, null);
            if (!list.isEmpty()) {
                b.this.navigatorActionProducer.a(AbstractC26615a.m1.f183983b);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: MainViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class i<T> implements InterfaceC21150h {
        public i() {
        }

        @Override // k70.InterfaceC21150h
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Object a(wY.l lVar, Continuation<? super Unit> continuation) {
            H.h("MainVM", "dynamic links pending target: " + lVar, null, 4, null);
            b.this.deepLinkPendingTargetHandler.e(lVar);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: MainViewModel.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"LeV/E2;", "userProfile", "", "customizableHardPushType", "", "<anonymous>", "(LeV/E2;Ljava/lang/String;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.fuib.android.spot.presentation.tab.MainViewModel$listenHardPushes$2", f = "MainViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class j extends SuspendLambda implements Function3<UserProfileVO, String, Continuation<? super Unit>, Object> {

        /* renamed from: a, reason: collision with root package name */
        public int f131874a;

        /* renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f131875b;

        /* renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f131876c;

        public j(Continuation<? super j> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Object invoke(UserProfileVO userProfileVO, String str, Continuation<? super Unit> continuation) {
            j jVar = b.this.new j(continuation);
            jVar.f131875b = userProfileVO;
            jVar.f131876c = str;
            return jVar.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f131874a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            UserProfileVO userProfileVO = (UserProfileVO) this.f131875b;
            String str = (String) this.f131876c;
            d.Companion companion = WX.d.INSTANCE;
            if (companion.a().b()) {
                return Unit.INSTANCE;
            }
            InterfaceC23680c interfaceC23680c = b.this.featureConfig;
            C23687j c23687j = C23687j.f168332a;
            if (((Boolean) interfaceC23680c.f(c23687j.j0())).booleanValue() && YP.p.b(userProfileVO)) {
                companion.a().a(true);
                b.this.formDispatcher.f(new FeatureHardPush.Input.ReIdentificationDialog(userProfileVO.getReIdentificationState().getName(), userProfileVO.getVerifiedPhone()));
            } else if (((Boolean) b.this.featureConfig.f(c23687j.k0())).booleanValue() && Intrinsics.areEqual("3DS_notification", str)) {
                b.this.formDispatcher.f(FeatureHardPush.Input.Show3DSHardPushDialog.f104054a);
            } else if (((Boolean) b.this.featureConfig.f(c23687j.k0())).booleanValue()) {
                if (str != null ? !StringsKt.isBlank(str) : false) {
                    companion.a().a(true);
                    b.this.formDispatcher.f(FeatureHardPush.Input.CustomizableHardPushDialog.f104051a);
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lk70/g;", "Lk70/h;", "collector", "", "b", "(Lk70/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class k implements InterfaceC21149g<PushNotificationBundle> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ InterfaceC21149g f131878a;

        /* compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 MainViewModel.kt\ncom/fuib/android/spot/presentation/tab/MainViewModel\n*L\n1#1,49:1\n18#2:50\n19#2:52\n498#3:51\n*E\n"})
        public static final class a<T> implements InterfaceC21150h {

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ InterfaceC21150h f131879a;

            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.fuib.android.spot.presentation.tab.MainViewModel$listenNavigateToScreenConfirmation$$inlined$filter$1$2", f = "MainViewModel.kt", i = {}, l = {RequestError.RESPONSE_CODE_FAILURE}, m = "emit", n = {}, s = {})
            /* renamed from: com.fuib.android.spot.presentation.tab.b$k$a$a, reason: collision with other inner class name */
            public static final class C4048a extends ContinuationImpl {

                /* renamed from: a, reason: collision with root package name */
                public /* synthetic */ Object f131880a;

                /* renamed from: b, reason: collision with root package name */
                public int f131881b;

                public C4048a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f131880a = obj;
                    this.f131881b |= IntCompanionObject.MIN_VALUE;
                    return a.this.a(null, this);
                }
            }

            public a(InterfaceC21150h interfaceC21150h) {
                this.f131879a = interfaceC21150h;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // k70.InterfaceC21150h
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object a(java.lang.Object r6, kotlin.coroutines.Continuation r7) throws java.lang.Throwable {
                /*
                    r5 = this;
                    boolean r0 = r7 instanceof com.fuib.android.spot.presentation.tab.b.k.a.C4048a
                    if (r0 == 0) goto L13
                    r0 = r7
                    com.fuib.android.spot.presentation.tab.b$k$a$a r0 = (com.fuib.android.spot.presentation.tab.b.k.a.C4048a) r0
                    int r1 = r0.f131881b
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f131881b = r1
                    goto L18
                L13:
                    com.fuib.android.spot.presentation.tab.b$k$a$a r0 = new com.fuib.android.spot.presentation.tab.b$k$a$a
                    r0.<init>(r7)
                L18:
                    java.lang.Object r7 = r0.f131880a
                    java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r0.f131881b
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.throwOnFailure(r7)
                    goto L55
                L29:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L31:
                    kotlin.ResultKt.throwOnFailure(r7)
                    k70.h r7 = r5.f131879a
                    r2 = r6
                    com.fuib.android.spot.data.vo.PushNotificationBundle r2 = (com.fuib.android.spot.data.vo.PushNotificationBundle) r2
                    boolean r4 = r2 instanceof com.fuib.android.spot.data.vo.MultiOfferBundle
                    if (r4 == 0) goto L55
                    com.fuib.android.spot.data.vo.MultiOfferBundle r2 = (com.fuib.android.spot.data.vo.MultiOfferBundle) r2
                    java.lang.String r2 = r2.getNavigateToScreen()
                    if (r2 == 0) goto L55
                    boolean r2 = kotlin.text.StringsKt.isBlank(r2)
                    if (r2 == 0) goto L4c
                    goto L55
                L4c:
                    r0.f131881b = r3
                    java.lang.Object r6 = r7.a(r6, r0)
                    if (r6 != r1) goto L55
                    return r1
                L55:
                    kotlin.Unit r6 = kotlin.Unit.INSTANCE
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: com.fuib.android.spot.presentation.tab.b.k.a.a(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public k(InterfaceC21149g interfaceC21149g) {
            this.f131878a = interfaceC21149g;
        }

        @Override // k70.InterfaceC21149g
        public Object b(InterfaceC21150h<? super PushNotificationBundle> interfaceC21150h, Continuation continuation) {
            Object objB = this.f131878a.b(new a(interfaceC21150h), continuation);
            return objB == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objB : Unit.INSTANCE;
        }
    }

    /* compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lk70/g;", "Lk70/h;", "collector", "", "b", "(Lk70/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class l implements InterfaceC21149g<String> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ InterfaceC21149g f131883a;

        /* compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 MainViewModel.kt\ncom/fuib/android/spot/presentation/tab/MainViewModel\n*L\n1#1,49:1\n57#2:50\n58#2:52\n500#3:51\n*E\n"})
        public static final class a<T> implements InterfaceC21150h {

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ InterfaceC21150h f131884a;

            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.fuib.android.spot.presentation.tab.MainViewModel$listenNavigateToScreenConfirmation$$inlined$mapNotNull$1$2", f = "MainViewModel.kt", i = {}, l = {52}, m = "emit", n = {}, s = {})
            /* renamed from: com.fuib.android.spot.presentation.tab.b$l$a$a, reason: collision with other inner class name */
            public static final class C4049a extends ContinuationImpl {

                /* renamed from: a, reason: collision with root package name */
                public /* synthetic */ Object f131885a;

                /* renamed from: b, reason: collision with root package name */
                public int f131886b;

                public C4049a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f131885a = obj;
                    this.f131886b |= IntCompanionObject.MIN_VALUE;
                    return a.this.a(null, this);
                }
            }

            public a(InterfaceC21150h interfaceC21150h) {
                this.f131884a = interfaceC21150h;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // k70.InterfaceC21150h
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object a(java.lang.Object r6, kotlin.coroutines.Continuation r7) throws java.lang.Throwable {
                /*
                    r5 = this;
                    boolean r0 = r7 instanceof com.fuib.android.spot.presentation.tab.b.l.a.C4049a
                    if (r0 == 0) goto L13
                    r0 = r7
                    com.fuib.android.spot.presentation.tab.b$l$a$a r0 = (com.fuib.android.spot.presentation.tab.b.l.a.C4049a) r0
                    int r1 = r0.f131886b
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f131886b = r1
                    goto L18
                L13:
                    com.fuib.android.spot.presentation.tab.b$l$a$a r0 = new com.fuib.android.spot.presentation.tab.b$l$a$a
                    r0.<init>(r7)
                L18:
                    java.lang.Object r7 = r0.f131885a
                    java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r0.f131886b
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.throwOnFailure(r7)
                    goto L52
                L29:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L31:
                    kotlin.ResultKt.throwOnFailure(r7)
                    k70.h r7 = r5.f131884a
                    com.fuib.android.spot.data.vo.PushNotificationBundle r6 = (com.fuib.android.spot.data.vo.PushNotificationBundle) r6
                    boolean r2 = r6 instanceof com.fuib.android.spot.data.vo.MultiOfferBundle
                    r4 = 0
                    if (r2 == 0) goto L40
                    com.fuib.android.spot.data.vo.MultiOfferBundle r6 = (com.fuib.android.spot.data.vo.MultiOfferBundle) r6
                    goto L41
                L40:
                    r6 = r4
                L41:
                    if (r6 == 0) goto L47
                    java.lang.String r4 = r6.getEventGroupCode()
                L47:
                    if (r4 == 0) goto L52
                    r0.f131886b = r3
                    java.lang.Object r6 = r7.a(r4, r0)
                    if (r6 != r1) goto L52
                    return r1
                L52:
                    kotlin.Unit r6 = kotlin.Unit.INSTANCE
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: com.fuib.android.spot.presentation.tab.b.l.a.a(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public l(InterfaceC21149g interfaceC21149g) {
            this.f131883a = interfaceC21149g;
        }

        @Override // k70.InterfaceC21149g
        public Object b(InterfaceC21150h<? super String> interfaceC21150h, Continuation continuation) {
            Object objB = this.f131883a.b(new a(interfaceC21150h), continuation);
            return objB == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objB : Unit.INSTANCE;
        }
    }

    /* compiled from: MainViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class m<T> implements InterfaceC21150h {
        public m() {
        }

        @Override // k70.InterfaceC21150h
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Object a(String str, Continuation<? super Unit> continuation) {
            b.this.multiOfferRepo.c(str);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: MainViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class n<T> implements InterfaceC21150h {
        public n() {
        }

        @Override // k70.InterfaceC21150h
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Object a(AbstractC26615a abstractC26615a, Continuation<? super Unit> continuation) {
            b.this.navigationAsyncActionHandler.e(abstractC26615a);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: MainViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class o<T> implements InterfaceC21150h {
        public o() {
        }

        @Override // k70.InterfaceC21150h
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Object a(Unit unit, Continuation<? super Unit> continuation) {
            b.this.formDispatcher.f(RateUsDialogInput.f131436a);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: MainViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lh70/O;", "", "<anonymous>", "(Lh70/O;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.fuib.android.spot.presentation.tab.MainViewModel$onAppLaunch$1", f = "MainViewModel.kt", i = {0, 1, 2, 3, 4}, l = {226, 235, 238, 241, 256, 267, 273}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "$this$launch", "$this$launch", "$this$launch"}, s = {"L$0", "L$0", "L$0", "L$0", "L$0"})
    public static final class p extends SuspendLambda implements Function2<InterfaceC19229O, Continuation<? super Unit>, Object> {

        /* renamed from: a, reason: collision with root package name */
        public int f131891a;

        /* renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f131892b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Intent f131893c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ b f131894d;

        /* renamed from: e, reason: collision with root package name */
        public final /* synthetic */ a f131895e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ Uri f131896f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(Intent intent, b bVar, a aVar, Uri uri, Continuation<? super p> continuation) {
            super(2, continuation);
            this.f131893c = intent;
            this.f131894d = bVar;
            this.f131895e = aVar;
            this.f131896f = uri;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            p pVar = new p(this.f131893c, this.f131894d, this.f131895e, this.f131896f, continuation);
            pVar.f131892b = obj;
            return pVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC19229O interfaceC19229O, Continuation<? super Unit> continuation) {
            return ((p) create(interfaceC19229O, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Removed duplicated region for block: B:33:0x00f8 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0101  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x011b  */
        /* JADX WARN: Removed duplicated region for block: B:76:0x019d  */
        /* JADX WARN: Removed duplicated region for block: B:79:0x01cb A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:83:0x01e0 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 534
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.fuib.android.spot.presentation.tab.b.p.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: MainViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lh70/O;", "", "<anonymous>", "(Lh70/O;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.fuib.android.spot.presentation.tab.MainViewModel$onAppLaunch$intent$1", f = "MainViewModel.kt", i = {}, l = {200}, m = "invokeSuspend", n = {}, s = {})
    public static final class q extends SuspendLambda implements Function2<InterfaceC19229O, Continuation<? super Unit>, Object> {

        /* renamed from: a, reason: collision with root package name */
        public int f131897a;

        public q(Continuation<? super q> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b.this.new q(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC19229O interfaceC19229O, Continuation<? super Unit> continuation) {
            return ((q) create(interfaceC19229O, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.f131897a;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                b bVar = b.this;
                this.f131897a = 1;
                if (bVar.Z(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: MainViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lh70/O;", "", "<anonymous>", "(Lh70/O;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.fuib.android.spot.presentation.tab.MainViewModel$onAppLaunch$intent$2", f = "MainViewModel.kt", i = {}, l = {209}, m = "invokeSuspend", n = {}, s = {})
    public static final class r extends SuspendLambda implements Function2<InterfaceC19229O, Continuation<? super Unit>, Object> {

        /* renamed from: a, reason: collision with root package name */
        public int f131899a;

        public r(Continuation<? super r> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b.this.new r(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC19229O interfaceC19229O, Continuation<? super Unit> continuation) {
            return ((r) create(interfaceC19229O, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.f131899a;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                b bVar = b.this;
                this.f131899a = 1;
                if (bVar.Z(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: MainViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lh70/O;", "Lh70/E0;", "<anonymous>", "(Lh70/O;)Lh70/E0;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.fuib.android.spot.presentation.tab.MainViewModel$onAuthComplete$2", f = "MainViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class s extends SuspendLambda implements Function2<InterfaceC19229O, Continuation<? super E0>, Object> {

        /* renamed from: a, reason: collision with root package name */
        public int f131901a;

        /* renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f131902b;

        /* compiled from: MainViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lh70/O;", "", "<anonymous>", "(Lh70/O;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.fuib.android.spot.presentation.tab.MainViewModel$onAuthComplete$2$1", f = "MainViewModel.kt", i = {}, l = {419}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends SuspendLambda implements Function2<InterfaceC19229O, Continuation<? super Unit>, Object> {

            /* renamed from: a, reason: collision with root package name */
            public int f131904a;

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ b f131905b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(b bVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f131905b = bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f131905b, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC19229O interfaceC19229O, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC19229O, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = this.f131904a;
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj);
                    b bVar = this.f131905b;
                    this.f131904a = 1;
                    if (bVar.w0(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        /* compiled from: MainViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lh70/O;", "", "<anonymous>", "(Lh70/O;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.fuib.android.spot.presentation.tab.MainViewModel$onAuthComplete$2$2", f = "MainViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.fuib.android.spot.presentation.tab.b$s$b, reason: collision with other inner class name */
        public static final class C4050b extends SuspendLambda implements Function2<InterfaceC19229O, Continuation<? super Unit>, Object> {

            /* renamed from: a, reason: collision with root package name */
            public int f131906a;

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ b f131907b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C4050b(b bVar, Continuation<? super C4050b> continuation) {
                super(2, continuation);
                this.f131907b = bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C4050b(this.f131907b, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC19229O interfaceC19229O, Continuation<? super Unit> continuation) {
                return ((C4050b) create(interfaceC19229O, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f131906a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.f131907b.A0();
                return Unit.INSTANCE;
            }
        }

        /* compiled from: MainViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lh70/O;", "", "<anonymous>", "(Lh70/O;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.fuib.android.spot.presentation.tab.MainViewModel$onAuthComplete$2$3", f = "MainViewModel.kt", i = {}, l = {421}, m = "invokeSuspend", n = {}, s = {})
        public static final class c extends SuspendLambda implements Function2<InterfaceC19229O, Continuation<? super Unit>, Object> {

            /* renamed from: a, reason: collision with root package name */
            public int f131908a;

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ b f131909b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(b bVar, Continuation<? super c> continuation) {
                super(2, continuation);
                this.f131909b = bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new c(this.f131909b, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC19229O interfaceC19229O, Continuation<? super Unit> continuation) {
                return ((c) create(interfaceC19229O, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = this.f131908a;
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj);
                    b bVar = this.f131909b;
                    this.f131908a = 1;
                    if (bVar.k0(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        /* compiled from: MainViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lh70/O;", "", "<anonymous>", "(Lh70/O;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.fuib.android.spot.presentation.tab.MainViewModel$onAuthComplete$2$4", f = "MainViewModel.kt", i = {}, l = {422}, m = "invokeSuspend", n = {}, s = {})
        public static final class d extends SuspendLambda implements Function2<InterfaceC19229O, Continuation<? super Unit>, Object> {

            /* renamed from: a, reason: collision with root package name */
            public int f131910a;

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ b f131911b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(b bVar, Continuation<? super d> continuation) {
                super(2, continuation);
                this.f131911b = bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new d(this.f131911b, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC19229O interfaceC19229O, Continuation<? super Unit> continuation) {
                return ((d) create(interfaceC19229O, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = this.f131910a;
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj);
                    b bVar = this.f131911b;
                    this.f131910a = 1;
                    if (bVar.l0(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        /* compiled from: MainViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lh70/O;", "", "<anonymous>", "(Lh70/O;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.fuib.android.spot.presentation.tab.MainViewModel$onAuthComplete$2$5", f = "MainViewModel.kt", i = {}, l = {423}, m = "invokeSuspend", n = {}, s = {})
        public static final class e extends SuspendLambda implements Function2<InterfaceC19229O, Continuation<? super Unit>, Object> {

            /* renamed from: a, reason: collision with root package name */
            public int f131912a;

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ b f131913b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(b bVar, Continuation<? super e> continuation) {
                super(2, continuation);
                this.f131913b = bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new e(this.f131913b, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC19229O interfaceC19229O, Continuation<? super Unit> continuation) {
                return ((e) create(interfaceC19229O, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = this.f131912a;
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj);
                    b bVar = this.f131913b;
                    this.f131912a = 1;
                    if (bVar.o0(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        /* compiled from: MainViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lh70/O;", "", "<anonymous>", "(Lh70/O;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.fuib.android.spot.presentation.tab.MainViewModel$onAuthComplete$2$6", f = "MainViewModel.kt", i = {}, l = {424}, m = "invokeSuspend", n = {}, s = {})
        public static final class f extends SuspendLambda implements Function2<InterfaceC19229O, Continuation<? super Unit>, Object> {

            /* renamed from: a, reason: collision with root package name */
            public int f131914a;

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ b f131915b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(b bVar, Continuation<? super f> continuation) {
                super(2, continuation);
                this.f131915b = bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new f(this.f131915b, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC19229O interfaceC19229O, Continuation<? super Unit> continuation) {
                return ((f) create(interfaceC19229O, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = this.f131914a;
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj);
                    b bVar = this.f131915b;
                    this.f131914a = 1;
                    if (bVar.p0(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        /* compiled from: MainViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lh70/O;", "", "<anonymous>", "(Lh70/O;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.fuib.android.spot.presentation.tab.MainViewModel$onAuthComplete$2$7", f = "MainViewModel.kt", i = {}, l = {425}, m = "invokeSuspend", n = {}, s = {})
        public static final class g extends SuspendLambda implements Function2<InterfaceC19229O, Continuation<? super Unit>, Object> {

            /* renamed from: a, reason: collision with root package name */
            public int f131916a;

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ b f131917b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public g(b bVar, Continuation<? super g> continuation) {
                super(2, continuation);
                this.f131917b = bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new g(this.f131917b, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC19229O interfaceC19229O, Continuation<? super Unit> continuation) {
                return ((g) create(interfaceC19229O, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = this.f131916a;
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj);
                    b bVar = this.f131917b;
                    this.f131916a = 1;
                    if (bVar.m0(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        /* compiled from: MainViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lh70/O;", "", "<anonymous>", "(Lh70/O;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.fuib.android.spot.presentation.tab.MainViewModel$onAuthComplete$2$8", f = "MainViewModel.kt", i = {}, l = {426}, m = "invokeSuspend", n = {}, s = {})
        public static final class h extends SuspendLambda implements Function2<InterfaceC19229O, Continuation<? super Unit>, Object> {

            /* renamed from: a, reason: collision with root package name */
            public int f131918a;

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ b f131919b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public h(b bVar, Continuation<? super h> continuation) {
                super(2, continuation);
                this.f131919b = bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new h(this.f131919b, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC19229O interfaceC19229O, Continuation<? super Unit> continuation) {
                return ((h) create(interfaceC19229O, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = this.f131918a;
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj);
                    b bVar = this.f131919b;
                    this.f131918a = 1;
                    if (bVar.a0(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        /* compiled from: MainViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lh70/O;", "", "<anonymous>", "(Lh70/O;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.fuib.android.spot.presentation.tab.MainViewModel$onAuthComplete$2$9", f = "MainViewModel.kt", i = {}, l = {427}, m = "invokeSuspend", n = {}, s = {})
        public static final class i extends SuspendLambda implements Function2<InterfaceC19229O, Continuation<? super Unit>, Object> {

            /* renamed from: a, reason: collision with root package name */
            public int f131920a;

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ b f131921b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public i(b bVar, Continuation<? super i> continuation) {
                super(2, continuation);
                this.f131921b = bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new i(this.f131921b, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC19229O interfaceC19229O, Continuation<? super Unit> continuation) {
                return ((i) create(interfaceC19229O, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = this.f131920a;
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj);
                    b bVar = this.f131921b;
                    this.f131920a = 1;
                    if (bVar.n0(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        public s(Continuation<? super s> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            s sVar = b.this.new s(continuation);
            sVar.f131902b = obj;
            return sVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC19229O interfaceC19229O, Continuation<? super E0> continuation) {
            return ((s) create(interfaceC19229O, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f131901a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            InterfaceC19229O interfaceC19229O = (InterfaceC19229O) this.f131902b;
            b.this.b0();
            C19253k.d(interfaceC19229O, null, null, new a(b.this, null), 3, null);
            C19253k.d(interfaceC19229O, null, null, new C4050b(b.this, null), 3, null);
            C19253k.d(interfaceC19229O, null, null, new c(b.this, null), 3, null);
            C19253k.d(interfaceC19229O, null, null, new d(b.this, null), 3, null);
            C19253k.d(interfaceC19229O, null, null, new e(b.this, null), 3, null);
            C19253k.d(interfaceC19229O, null, null, new f(b.this, null), 3, null);
            C19253k.d(interfaceC19229O, null, null, new g(b.this, null), 3, null);
            C19253k.d(interfaceC19229O, null, null, new h(b.this, null), 3, null);
            return C19253k.d(interfaceC19229O, null, null, new i(b.this, null), 3, null);
        }
    }

    /* compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lk70/g;", "Lk70/h;", "collector", "", "b", "(Lk70/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class t implements InterfaceC21149g<Boolean> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ InterfaceC21149g f131922a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ b f131923b;

        /* compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 MainViewModel.kt\ncom/fuib/android/spot/presentation/tab/MainViewModel\n*L\n1#1,49:1\n50#2:50\n405#3,3:51\n*E\n"})
        public static final class a<T> implements InterfaceC21150h {

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ InterfaceC21150h f131924a;

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ b f131925b;

            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.fuib.android.spot.presentation.tab.MainViewModel$onStart$$inlined$map$1$2", f = "MainViewModel.kt", i = {}, l = {52, RequestError.RESPONSE_CODE_FAILURE}, m = "emit", n = {}, s = {})
            /* renamed from: com.fuib.android.spot.presentation.tab.b$t$a$a, reason: collision with other inner class name */
            public static final class C4051a extends ContinuationImpl {

                /* renamed from: a, reason: collision with root package name */
                public /* synthetic */ Object f131926a;

                /* renamed from: b, reason: collision with root package name */
                public int f131927b;

                /* renamed from: c, reason: collision with root package name */
                public Object f131928c;

                public C4051a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f131926a = obj;
                    this.f131927b |= IntCompanionObject.MIN_VALUE;
                    return a.this.a(null, this);
                }
            }

            public a(InterfaceC21150h interfaceC21150h, b bVar) {
                this.f131924a = interfaceC21150h;
                this.f131925b = bVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:28:0x0079 A[RETURN] */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // k70.InterfaceC21150h
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object a(java.lang.Object r7, kotlin.coroutines.Continuation r8) throws java.lang.Throwable {
                /*
                    r6 = this;
                    boolean r0 = r8 instanceof com.fuib.android.spot.presentation.tab.b.t.a.C4051a
                    if (r0 == 0) goto L13
                    r0 = r8
                    com.fuib.android.spot.presentation.tab.b$t$a$a r0 = (com.fuib.android.spot.presentation.tab.b.t.a.C4051a) r0
                    int r1 = r0.f131927b
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f131927b = r1
                    goto L18
                L13:
                    com.fuib.android.spot.presentation.tab.b$t$a$a r0 = new com.fuib.android.spot.presentation.tab.b$t$a$a
                    r0.<init>(r8)
                L18:
                    java.lang.Object r8 = r0.f131926a
                    java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r0.f131927b
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L3c
                    if (r2 == r4) goto L34
                    if (r2 != r3) goto L2c
                    kotlin.ResultKt.throwOnFailure(r8)
                    goto L7a
                L2c:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L34:
                    java.lang.Object r7 = r0.f131928c
                    k70.h r7 = (k70.InterfaceC21150h) r7
                    kotlin.ResultKt.throwOnFailure(r8)
                    goto L65
                L3c:
                    kotlin.ResultKt.throwOnFailure(r8)
                    k70.h r8 = r6.f131924a
                    java.lang.Boolean r7 = (java.lang.Boolean) r7
                    boolean r7 = r7.booleanValue()
                    if (r7 == 0) goto L69
                    com.fuib.android.spot.presentation.tab.b r7 = r6.f131925b
                    boolean r7 = com.fuib.android.spot.presentation.tab.b.N(r7)
                    if (r7 == 0) goto L69
                    WX.b$a r7 = WX.b.INSTANCE
                    WX.b r7 = r7.a()
                    r0.f131928c = r8
                    r0.f131927b = r4
                    java.lang.Object r7 = r7.f(r0)
                    if (r7 != r1) goto L62
                    return r1
                L62:
                    r5 = r8
                    r8 = r7
                    r7 = r5
                L65:
                    r5 = r8
                    r8 = r7
                    r7 = r5
                    goto L6e
                L69:
                    r7 = 0
                    java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r7)
                L6e:
                    r2 = 0
                    r0.f131928c = r2
                    r0.f131927b = r3
                    java.lang.Object r7 = r8.a(r7, r0)
                    if (r7 != r1) goto L7a
                    return r1
                L7a:
                    kotlin.Unit r7 = kotlin.Unit.INSTANCE
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: com.fuib.android.spot.presentation.tab.b.t.a.a(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public t(InterfaceC21149g interfaceC21149g, b bVar) {
            this.f131922a = interfaceC21149g;
            this.f131923b = bVar;
        }

        @Override // k70.InterfaceC21149g
        public Object b(InterfaceC21150h<? super Boolean> interfaceC21150h, Continuation continuation) {
            Object objB = this.f131922a.b(new a(interfaceC21150h, this.f131923b), continuation);
            return objB == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objB : Unit.INSTANCE;
        }
    }

    /* compiled from: MainViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "isReady", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.fuib.android.spot.presentation.tab.MainViewModel$onStart$3", f = "MainViewModel.kt", i = {}, l = {411}, m = "invokeSuspend", n = {}, s = {})
    public static final class u extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {

        /* renamed from: a, reason: collision with root package name */
        public int f131930a;

        /* renamed from: b, reason: collision with root package name */
        public /* synthetic */ boolean f131931b;

        public u(Continuation<? super u> continuation) {
            super(2, continuation);
        }

        public final Object b(boolean z11, Continuation<? super Unit> continuation) {
            return ((u) create(Boolean.valueOf(z11), continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            u uVar = b.this.new u(continuation);
            uVar.f131931b = ((Boolean) obj).booleanValue();
            return uVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
            return b(bool.booleanValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.f131930a;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.f131931b) {
                    b bVar = b.this;
                    this.f131930a = 1;
                    if (bVar.r0(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: MainViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lh70/O;", "", "<anonymous>", "(Lh70/O;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.fuib.android.spot.presentation.tab.MainViewModel$reEnterToTheApp$1", f = "MainViewModel.kt", i = {}, l = {145}, m = "invokeSuspend", n = {}, s = {})
    public static final class v extends SuspendLambda implements Function2<InterfaceC19229O, Continuation<? super Unit>, Object> {

        /* renamed from: a, reason: collision with root package name */
        public int f131933a;

        public v(Continuation<? super v> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b.this.new v(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC19229O interfaceC19229O, Continuation<? super Unit> continuation) {
            return ((v) create(interfaceC19229O, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.f131933a;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                H.h("MainVM", "reEnterToTheApp", null, 4, null);
                b bVar = b.this;
                u8.D d11 = u8.D.REGULAR;
                this.f131933a = 1;
                if (bVar.f0(d11, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: MainViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.fuib.android.spot.presentation.tab.MainViewModel", f = "MainViewModel.kt", i = {}, l = {456}, m = "refreshUserProfile", n = {}, s = {})
    public static final class w extends ContinuationImpl {

        /* renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f131935a;

        /* renamed from: c, reason: collision with root package name */
        public int f131937c;

        public w(Continuation<? super w> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f131935a = obj;
            this.f131937c |= IntCompanionObject.MIN_VALUE;
            return b.this.w0(this);
        }
    }

    /* compiled from: MainViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.fuib.android.spot.presentation.tab.MainViewModel", f = "MainViewModel.kt", i = {0}, l = {668}, m = "shouldLaunchFeatureChatSupport", n = {"isUserAuthenticated"}, s = {"I$0"})
    public static final class x extends ContinuationImpl {

        /* renamed from: a, reason: collision with root package name */
        public int f131938a;

        /* renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f131939b;

        /* renamed from: d, reason: collision with root package name */
        public int f131941d;

        public x(Continuation<? super x> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f131939b = obj;
            this.f131941d |= IntCompanionObject.MIN_VALUE;
            return b.this.z0(this);
        }
    }

    public b(@NotNull Context appContext, @NotNull InterfaceC29796a appAnalyticSpec, @NotNull InterfaceC27843i appVersionProvider, @NotNull C18800s cardsAndAccountsGateway, @NotNull InterfaceC25717a plaDataFlow, @NotNull h0 serviceDetailsDataFlow, @NotNull InterfaceC26671f navigationAsyncActionsConsumer, @NotNull InterfaceC26672g navigationAsyncActionsProvider, @NotNull C31378o formDispatcher, @NotNull InterfaceC23680c featureConfig, @NotNull k1 threeDsGateway, @NotNull D0 paymentGateway, @NotNull O0 pushNotificationsRepository, @NotNull Q notificationHandler, @NotNull InterfaceC26670e navigatorActionProducer, @NotNull InterfaceC22160a refIDRepository, @NotNull C20039a openRateUs, @NotNull InterfaceC10808a hapticFeedbackStorage, @NotNull YP.v sharedResourceInitializer, @NotNull XP.c dynamicLinks, @NotNull D pushNotificationPendingStorage, @NotNull InterfaceC18796p0 multiOfferRepo, @NotNull InterfaceC14057b authFinishedFlowWrapper) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(appAnalyticSpec, "appAnalyticSpec");
        Intrinsics.checkNotNullParameter(appVersionProvider, "appVersionProvider");
        Intrinsics.checkNotNullParameter(cardsAndAccountsGateway, "cardsAndAccountsGateway");
        Intrinsics.checkNotNullParameter(plaDataFlow, "plaDataFlow");
        Intrinsics.checkNotNullParameter(serviceDetailsDataFlow, "serviceDetailsDataFlow");
        Intrinsics.checkNotNullParameter(navigationAsyncActionsConsumer, "navigationAsyncActionsConsumer");
        Intrinsics.checkNotNullParameter(navigationAsyncActionsProvider, "navigationAsyncActionsProvider");
        Intrinsics.checkNotNullParameter(formDispatcher, "formDispatcher");
        Intrinsics.checkNotNullParameter(featureConfig, "featureConfig");
        Intrinsics.checkNotNullParameter(threeDsGateway, "threeDsGateway");
        Intrinsics.checkNotNullParameter(paymentGateway, "paymentGateway");
        Intrinsics.checkNotNullParameter(pushNotificationsRepository, "pushNotificationsRepository");
        Intrinsics.checkNotNullParameter(notificationHandler, "notificationHandler");
        Intrinsics.checkNotNullParameter(navigatorActionProducer, "navigatorActionProducer");
        Intrinsics.checkNotNullParameter(refIDRepository, "refIDRepository");
        Intrinsics.checkNotNullParameter(openRateUs, "openRateUs");
        Intrinsics.checkNotNullParameter(hapticFeedbackStorage, "hapticFeedbackStorage");
        Intrinsics.checkNotNullParameter(sharedResourceInitializer, "sharedResourceInitializer");
        Intrinsics.checkNotNullParameter(dynamicLinks, "dynamicLinks");
        Intrinsics.checkNotNullParameter(pushNotificationPendingStorage, "pushNotificationPendingStorage");
        Intrinsics.checkNotNullParameter(multiOfferRepo, "multiOfferRepo");
        Intrinsics.checkNotNullParameter(authFinishedFlowWrapper, "authFinishedFlowWrapper");
        this.appAnalyticSpec = appAnalyticSpec;
        this.appVersionProvider = appVersionProvider;
        this.navigationAsyncActionsProvider = navigationAsyncActionsProvider;
        this.formDispatcher = formDispatcher;
        this.featureConfig = featureConfig;
        this.threeDsGateway = threeDsGateway;
        this.paymentGateway = paymentGateway;
        this.pushNotificationsRepository = pushNotificationsRepository;
        this.notificationHandler = notificationHandler;
        this.navigatorActionProducer = navigatorActionProducer;
        this.refIDRepository = refIDRepository;
        this.openRateUs = openRateUs;
        this.hapticFeedbackStorage = hapticFeedbackStorage;
        this.sharedResourceInitializer = sharedResourceInitializer;
        this.dynamicLinks = dynamicLinks;
        this.pushNotificationPendingStorage = pushNotificationPendingStorage;
        this.multiOfferRepo = multiOfferRepo;
        this.authFinishedFlowWrapper = authFinishedFlowWrapper;
        this.deepLinkPendingTargetHandler = new YP.g(featureConfig, formDispatcher);
        this.navigationAsyncActionHandler = new YP.s(a0.a(this), appContext, appAnalyticSpec, featureConfig, formDispatcher, navigationAsyncActionsConsumer, plaDataFlow, serviceDetailsDataFlow, cardsAndAccountsGateway);
        this.effects = j70.j.b(Integer.MAX_VALUE, null, null, 6, null);
        c0();
    }

    public final void A0() {
        WX.n.INSTANCE.a().u();
        this.sharedResourceInitializer.g();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object Z(kotlin.coroutines.Continuation<? super kotlin.Unit> r10) throws java.lang.Throwable {
        /*
            r9 = this;
            boolean r0 = r10 instanceof com.fuib.android.spot.presentation.tab.b.c
            if (r0 == 0) goto L13
            r0 = r10
            com.fuib.android.spot.presentation.tab.b$c r0 = (com.fuib.android.spot.presentation.tab.b.c) r0
            int r1 = r0.f131857e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f131857e = r1
            goto L18
        L13:
            com.fuib.android.spot.presentation.tab.b$c r0 = new com.fuib.android.spot.presentation.tab.b$c
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f131855c
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.f131857e
            r3 = 4
            java.lang.String r4 = "MainVM"
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L3b
            if (r2 != r5) goto L33
            boolean r1 = r0.f131854b
            java.lang.Object r0 = r0.f131853a
            com.fuib.android.spot.presentation.tab.b r0 = (com.fuib.android.spot.presentation.tab.b) r0
            kotlin.ResultKt.throwOnFailure(r10)
            goto L79
        L33:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L3b:
            kotlin.ResultKt.throwOnFailure(r10)
            WX.b$a r10 = WX.b.INSTANCE
            WX.b r2 = r10.a()
            boolean r2 = r2.g()
            if (r2 == 0) goto L87
            WX.b r2 = r10.a()
            boolean r2 = r2.h()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r8 = "Token died or almost died after return to foreground - run auth, clearBackstack: "
            r7.append(r8)
            r7.append(r2)
            java.lang.String r7 = r7.toString()
            j8.H.k(r4, r7, r6, r3, r6)
            WX.b r10 = r10.a()
            r0.f131853a = r9
            r0.f131854b = r2
            r0.f131857e = r5
            java.lang.Object r10 = r10.i(r0)
            if (r10 != r1) goto L77
            return r1
        L77:
            r0 = r9
            r1 = r2
        L79:
            eV.G2 r10 = (eV.UserVo) r10
            if (r10 == 0) goto L82
            r1 = r1 ^ r5
            r0.j0(r10, r1)
            goto L87
        L82:
            java.lang.String r10 = "Skip launch Auth feature, not found authenticated user"
            j8.H.h(r4, r10, r6, r3, r6)
        L87:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fuib.android.spot.presentation.tab.b.Z(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a0(kotlin.coroutines.Continuation<? super kotlin.Unit> r14) throws java.lang.Throwable {
        /*
            r13 = this;
            boolean r0 = r14 instanceof com.fuib.android.spot.presentation.tab.b.d
            if (r0 == 0) goto L13
            r0 = r14
            com.fuib.android.spot.presentation.tab.b$d r0 = (com.fuib.android.spot.presentation.tab.b.d) r0
            int r1 = r0.f131861d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f131861d = r1
            goto L18
        L13:
            com.fuib.android.spot.presentation.tab.b$d r0 = new com.fuib.android.spot.presentation.tab.b$d
            r0.<init>(r14)
        L18:
            java.lang.Object r14 = r0.f131859b
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.f131861d
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r0 = r0.f131858a
            com.fuib.android.spot.presentation.tab.b r0 = (com.fuib.android.spot.presentation.tab.b) r0
            kotlin.ResultKt.throwOnFailure(r14)
            goto L64
        L2d:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L35:
            kotlin.ResultKt.throwOnFailure(r14)
            lR.a r14 = r13.refIDRepository
            DW.d r14 = r14.c()
            if (r14 == 0) goto L70
            java.lang.String r2 = r14.getReferralId()
            if (r2 == 0) goto L70
            boolean r2 = kotlin.text.StringsKt.isBlank(r2)
            r2 = r2 ^ r3
            if (r2 != r3) goto L70
            lR.a r2 = r13.refIDRepository
            r2.d()
            lR.a r2 = r13.refIDRepository
            k70.g r14 = r2.a(r14)
            r0.f131858a = r13
            r0.f131861d = r3
            java.lang.Object r14 = Ib.C8462b.b(r14, r0)
            if (r14 != r1) goto L63
            return r1
        L63:
            r0 = r13
        L64:
            DW.i r14 = (DW.RegistrationReferralInfoVO) r14
            if (r14 == 0) goto Le0
            DW.j r14 = r14.getState()
            r0.g0(r14)
            goto Le0
        L70:
            o8.c r14 = r13.featureConfig
            o8.j r0 = o8.C23687j.f168332a
            o8.k r1 = r0.E0()
            java.lang.Object r14 = r14.f(r1)
            java.lang.Boolean r14 = (java.lang.Boolean) r14
            boolean r14 = r14.booleanValue()
            if (r14 == 0) goto Lbb
            WX.m$a r14 = WX.m.INSTANCE
            WX.m r1 = r14.a()
            java.lang.String r1 = r1.b()
            boolean r1 = kotlin.text.StringsKt.isBlank(r1)
            if (r1 != 0) goto Lbb
            zP.o r0 = r13.formDispatcher
            com.fuib.android.spot.feature_stories.FeatureStories$Input r12 = new com.fuib.android.spot.feature_stories.FeatureStories$Input
            WX.m r1 = r14.a()
            java.lang.String r3 = r1.b()
            r10 = 241(0xf1, float:3.38E-43)
            r11 = 0
            r2 = 0
            r4 = 0
            r5 = 1
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r1 = r12
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r0.f(r12)
            WX.m r14 = r14.a()
            java.lang.String r0 = ""
            r14.a(r0)
            goto Le0
        Lbb:
            o8.c r14 = r13.featureConfig
            o8.k r0 = r0.d()
            java.lang.Object r14 = r14.f(r0)
            java.lang.Boolean r14 = (java.lang.Boolean) r14
            boolean r14 = r14.booleanValue()
            if (r14 == 0) goto Le0
            lR.a r14 = r13.refIDRepository
            boolean r14 = r14.e()
            if (r14 == 0) goto Le0
            lR.a r14 = r13.refIDRepository
            r0 = 0
            r14.b(r0)
            DW.j r14 = DW.j.WELCOME_REMINDER
            r13.g0(r14)
        Le0:
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fuib.android.spot.presentation.tab.b.a0(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void b0() {
        FeatureContract$Input startCalculatorScreen = null;
        byte b11 = 0;
        byte b12 = 0;
        byte b13 = 0;
        H.h("MainVM", "checkShortcutsNavigation", null, 4, null);
        a.Companion companion = WX.a.INSTANCE;
        int i11 = C4047b.$EnumSwitchMapping$0[companion.a().z().ordinal()];
        if (i11 != 1) {
            int i12 = 3;
            if (i11 == 2) {
                this.paymentGateway.u(vY.l.UTILITIES_MOBILE_REFILL_SEQUENCE, (58 & 2) != 0, (58 & 4) != 0 ? null : null, (58 & 8) != 0 ? false : false, (58 & 16) != 0 ? false : false, (58 & 32) != 0 ? null : null);
                startCalculatorScreen = new FeatureMobileRefill.Input.Default(b13 == true ? 1 : 0, b12 == true ? 1 : 0, i12, b11 == true ? 1 : 0);
            } else if (i11 == 3) {
                startCalculatorScreen = FeatureMyTemplates.Input.OpenTopRankedTemplates.f130786a;
            } else if (i11 == 4) {
                this.paymentGateway.u(vY.l.TRANSFERS_MAIN, (58 & 2) != 0, (58 & 4) != 0 ? null : null, (58 & 8) != 0 ? false : false, (58 & 16) != 0 ? false : false, (58 & 32) != 0 ? null : null);
                C31536a.INSTANCE.b(d.EnumC4512d.TRANSFER_FROM_MAIN);
                startCalculatorScreen = new FeatureTransfer.Input.Start(null, null, null, 7, null);
            }
        } else {
            startCalculatorScreen = new FeatureCurrencyExchange.Input.StartCalculatorScreen(null, null, false, 7, null);
        }
        if (startCalculatorScreen != null) {
            companion.a().A(u8.D.REGULAR);
            this.formDispatcher.i(FormDescriptor.SERVICES_MAIN);
            this.formDispatcher.f(startCalculatorScreen);
        }
    }

    public final void c0() {
        C19253k.d(a0.a(this), C19244f0.b(), null, new e(null), 2, null);
    }

    public final Object d0(Continuation<? super Unit> continuation) throws Throwable {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        H.h("MainVM", "Clearing session started", null, 4, null);
        WX.b.INSTANCE.a().d(new f(safeContinuation));
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? orThrow : Unit.INSTANCE;
    }

    @NotNull
    public final j70.g<com.fuib.android.spot.presentation.tab.c> e0() {
        return this.effects;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00c2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x019b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object f0(u8.D r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 414
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fuib.android.spot.presentation.tab.b.f0(u8.D, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void g0(DW.j state) {
        switch (C4047b.$EnumSwitchMapping$1[state.ordinal()]) {
            case 1:
                this.formDispatcher.f(new FeatureInviteFriend.Input(ReferralScreenVO.INSTANCE.g()));
                this.appAnalyticSpec.c2();
                return;
            case 2:
                this.formDispatcher.f(new FeatureInviteFriend.Input(ReferralScreenVO.INSTANCE.e()));
                this.appAnalyticSpec.t2();
                return;
            case 3:
                this.formDispatcher.f(new FeatureInviteFriend.Input(ReferralScreenVO.INSTANCE.i()));
                this.appAnalyticSpec.f0();
                return;
            case 4:
                if (((Boolean) this.featureConfig.f(C23687j.f168332a.a0())).booleanValue()) {
                    this.formDispatcher.f(new FeatureInviteFriend.Input(ReferralScreenVO.INSTANCE.j()));
                    return;
                }
                return;
            case 5:
                H.h("MainVM", "showReferralProgramRejectIfNeeded: RE_PARTNERSHIP not implemented", null, 4, null);
                return;
            case 6:
                H.h("MainVM", "showReferralProgramRejectIfNeeded: PARTNERSHIP_FRIEND not implemented", null, 4, null);
                return;
            case 7:
                this.formDispatcher.f(new FeatureInviteFriend.Input(ReferralScreenVO.INSTANCE.l()));
                return;
            case 8:
                this.formDispatcher.f(FeatureProductShowcase.Input.f120262a);
                return;
            case 9:
                this.formDispatcher.f(new FeatureInviteFriend.Input(ReferralScreenVO.INSTANCE.c()));
                return;
            case 10:
                this.formDispatcher.f(new FeatureInviteFriend.Input(ReferralScreenVO.INSTANCE.d()));
                return;
            case 11:
                this.formDispatcher.f(new FeatureInviteFriend.Input(ReferralScreenVO.INSTANCE.b()));
                return;
            case 12:
            case 13:
            case 14:
                H.h("MainVM", "showReferralProgramRejectIfNeeded: " + state + " ==> for bank departments", null, 4, null);
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final boolean h0() {
        return this.hapticFeedbackStorage.isEnabled();
    }

    public final boolean i0() {
        return WX.a.INSTANCE.a().f();
    }

    public final void j0(UserVo authenticatedUser, boolean isReAuth) {
        this.formDispatcher.f(new FeatureAuth.Input.Regular(authenticatedUser.getPhoneNumber(), isReAuth));
    }

    public final Object k0(Continuation<? super Unit> continuation) {
        Object objB = this.threeDsGateway.j().b(new h(), continuation);
        return objB == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objB : Unit.INSTANCE;
    }

    public final Object l0(Continuation<? super Unit> continuation) {
        Object objB = this.dynamicLinks.j().b(new i(), continuation);
        return objB == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objB : Unit.INSTANCE;
    }

    public final Object m0(Continuation<? super Unit> continuation) {
        Object objK = C21151i.k(C21151i.p(WX.a.INSTANCE.a().g(), WX.d.INSTANCE.a().c(), new j(null)), continuation);
        return objK == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objK : Unit.INSTANCE;
    }

    public final Object n0(Continuation<? super Unit> continuation) {
        if (!((Boolean) this.featureConfig.f(C23687j.f168332a.l1())).booleanValue()) {
            return Unit.INSTANCE;
        }
        Object objB = new l(new k(C14465m.a(this.pushNotificationPendingStorage.a()))).b(new m(), continuation);
        return objB == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objB : Unit.INSTANCE;
    }

    public final Object o0(Continuation<? super Unit> continuation) {
        Object objB = C21151i.F(C14465m.a(this.navigationAsyncActionsProvider.b())).b(new n(), continuation);
        return objB == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objB : Unit.INSTANCE;
    }

    public final Object p0(Continuation<? super Unit> continuation) {
        Object objB = this.openRateUs.a().b(new o(), continuation);
        return objB == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objB : Unit.INSTANCE;
    }

    public final void q0(@NotNull a event, Uri referrer) {
        Intent intent;
        Intrinsics.checkNotNullParameter(event, "event");
        H.h("MainVM", "onAppLaunch, event: " + event, null, 4, null);
        if (event instanceof a.OnCreate) {
            a.OnCreate onCreate = (a.OnCreate) event;
            if (!onCreate.getIsFromSavedState()) {
                intent = onCreate.getIntent();
                if ((intent.getFlags() & 1048576) != 0) {
                    intent = new Intent("android.intent.action.MAIN");
                }
            } else {
                if (!onCreate.getIsRecreatedDueToChangingConfigurations()) {
                    this.waitingForNewIntent = true;
                    return;
                }
                intent = new Intent("com.fuib.android.spot.CHANGING_CONFIGURATIONS");
            }
        } else if (event instanceof a.OnNewIntent) {
            if (this.waitingForNewIntent) {
                this.waitingForNewIntent = false;
            } else if (Intrinsics.areEqual(((a.OnNewIntent) event).getIntent().getAction(), "android.intent.action.MAIN")) {
                return;
            }
            intent = ((a.OnNewIntent) event).getIntent();
        } else {
            if (!(event instanceof a.d)) {
                if (!(event instanceof a.c)) {
                    throw new NoWhenBranchMatchedException();
                }
                E0 e02 = this.handleLaunchIntentJob;
                if (e02 != null ? e02.o() : true) {
                    C19253k.d(a0.a(this), null, null, new r(null), 3, null);
                    return;
                }
                return;
            }
            if (!this.waitingForNewIntent) {
                E0 e03 = this.handleLaunchIntentJob;
                if (e03 != null ? e03.o() : true) {
                    C19253k.d(a0.a(this), null, null, new q(null), 3, null);
                    return;
                }
                return;
            }
            this.waitingForNewIntent = false;
            intent = new Intent("android.intent.action.MAIN");
        }
        Intent intent2 = intent;
        E0 e04 = this.handleLaunchIntentJob;
        if (e04 != null) {
            E0.a.a(e04, null, 1, null);
        }
        this.handleLaunchIntentJob = C19253k.d(a0.a(this), null, null, new p(intent2, this, event, referrer, null), 3, null);
    }

    public final Object r0(Continuation<? super E0> continuation) {
        return C19230P.e(new s(null), continuation);
    }

    public final void s0() {
        d.Companion companion = k8.d.INSTANCE;
        String simpleName = MainActivity.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        companion.I("Splash", simpleName);
        this.appAnalyticSpec.d0(this.appVersionProvider.getVersion());
    }

    public final Object t0(@NotNull Continuation<? super Unit> continuation) {
        Object objL = C21151i.l(C21151i.v(new t(this.authFinishedFlowWrapper.a(), this)), new u(null), continuation);
        return objL == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL : Unit.INSTANCE;
    }

    public final void u0() {
        q0(a.c.f131826a, null);
    }

    public final void v0() {
        C19253k.d(a0.a(this), null, null, new v(null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object w0(kotlin.coroutines.Continuation<? super kotlin.Unit> r5) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.fuib.android.spot.presentation.tab.b.w
            if (r0 == 0) goto L13
            r0 = r5
            com.fuib.android.spot.presentation.tab.b$w r0 = (com.fuib.android.spot.presentation.tab.b.w) r0
            int r1 = r0.f131937c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f131937c = r1
            goto L18
        L13:
            com.fuib.android.spot.presentation.tab.b$w r0 = new com.fuib.android.spot.presentation.tab.b$w
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f131935a
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.f131937c
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Exception -> L29
            goto L50
        L29:
            r5 = move-exception
            goto L49
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L33:
            kotlin.ResultKt.throwOnFailure(r5)
            WX.a$a r5 = WX.a.INSTANCE     // Catch: java.lang.Exception -> L29
            WX.a r5 = r5.a()     // Catch: java.lang.Exception -> L29
            k70.g r5 = r5.b()     // Catch: java.lang.Exception -> L29
            r0.f131937c = r3     // Catch: java.lang.Exception -> L29
            java.lang.Object r5 = Ib.C8462b.a(r5, r0)     // Catch: java.lang.Exception -> L29
            if (r5 != r1) goto L50
            return r1
        L49:
            java.lang.String r0 = "MainVM"
            java.lang.String r1 = "Error refreshing user profile"
            j8.H.b(r0, r1, r5)
        L50:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fuib.android.spot.presentation.tab.b.w0(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void x0() {
        g.Companion companion = WX.g.INSTANCE;
        companion.a().a().c();
        companion.a().a().e();
    }

    public final void y0() {
        if (((Boolean) this.featureConfig.f(C23687j.f168332a.g3())).booleanValue()) {
            x0();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object z0(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.Boolean> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.fuib.android.spot.presentation.tab.b.x
            if (r0 == 0) goto L13
            r0 = r6
            com.fuib.android.spot.presentation.tab.b$x r0 = (com.fuib.android.spot.presentation.tab.b.x) r0
            int r1 = r0.f131941d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f131941d = r1
            goto L18
        L13:
            com.fuib.android.spot.presentation.tab.b$x r0 = new com.fuib.android.spot.presentation.tab.b$x
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f131939b
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.f131941d
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2c
            int r0 = r0.f131938a
            kotlin.ResultKt.throwOnFailure(r6)
            goto L68
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L34:
            kotlin.ResultKt.throwOnFailure(r6)
            WX.b$a r6 = WX.b.INSTANCE
            WX.b r2 = r6.a()
            k70.Q r2 = r2.e()
            java.lang.Object r2 = r2.getValue()
            t8.d r2 = (t8.d) r2
            java.lang.String r2 = r2.getToken()
            if (r2 == 0) goto L56
            int r2 = r2.length()
            if (r2 != 0) goto L54
            goto L56
        L54:
            r2 = 0
            goto L57
        L56:
            r2 = 1
        L57:
            r2 = r2 ^ r4
            WX.b r6 = r6.a()
            r0.f131938a = r2
            r0.f131941d = r4
            java.lang.Object r6 = r6.a(r0)
            if (r6 != r1) goto L67
            return r1
        L67:
            r0 = r2
        L68:
            if (r6 == 0) goto L6c
            r6 = 1
            goto L6d
        L6c:
            r6 = 0
        L6d:
            if (r0 != 0) goto L71
            if (r6 == 0) goto L72
        L71:
            r3 = 1
        L72:
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fuib.android.spot.presentation.tab.b.z0(kotlin.coroutines.Continuation):java.lang.Object");
    }
}