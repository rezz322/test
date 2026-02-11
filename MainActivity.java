package com.fuib.android.spot.presentation.tab;

import Af.C6410b;
import Dk.y;
import Ea.EnumC7459b;
import Ea.InterfaceC7458a;
import Fo.C7812c;
import Gk.C8032c;
import Jd.v;
import N7.n0;
import N7.q0;
import Ta.InterfaceC11894b;
import Ux.C12264c;
import Va.InterfaceC12370a;
import Va.InterfaceC12371b;
import YP.m;
import Za.InterfaceC13609c;
import a2.C13784b;
import aK.C13916c;
import android.R;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.content.d;
import androidx.content.fragment.NavHostFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.K;
import androidx.view.AbstractC14468p;
import androidx.view.C14476x;
import androidx.view.ComponentActivity;
import androidx.view.RepeatOnLifecycleKt;
import androidx.view.b0;
import androidx.view.c0;
import androidx.view.e0;
import ce.C15565d;
import com.fuib.android.spot.common_android.security.TouchAnalysisManagerImpl;
import com.fuib.android.spot.common_android.update.InAppUpdateManagerImpl;
import com.fuib.android.spot.core_ui.V;
import com.fuib.android.spot.core_ui.W;
import com.fuib.android.spot.core_ui.o0;
import com.fuib.android.spot.feature_chat_support.FeatureChatSupport;
import com.fuib.android.spot.navigation.feature.FeatureContract$Input;
import com.fuib.android.spot.presentation.common.activity.AbstractActivity;
import com.fuib.android.spot.presentation.tab.MainActivity;
import com.fuib.android.spot.presentation.tab.a;
import com.fuib.android.spot.presentation.tab.c;
import com.fuib.android.spot.presentation.tab.d;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;
import com.huawei.hms.support.api.entity.core.CommonCode;
import es.C17625b;
import gy.C19133i;
import h70.C19253k;
import h70.InterfaceC19229O;
import j8.C20531h;
import j8.H;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import jz.q;
import k70.C21151i;
import k70.InterfaceC21149g;
import k70.InterfaceC21150h;
import k70.Q;
import kd.C21419a;
import kotlin.Deprecated;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import l2.C21841g0;
import l2.H0;
import l2.h1;
import mn.C22926g;
import o8.InterfaceC23680c;
import org.jetbrains.annotations.NotNull;
import qs.C25326i;
import rR.C25725b;
import tz.InterfaceC27722k;
import v00.C28274a;
import vP.InterfaceC28434e;
import x8.InterfaceC29796a;
import yo.C30866e;
import zP.C31378o;
import zP.FormDescriptor;

/* compiled from: MainActivity.kt */
@Metadata(d1 = {"\u0000î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 ª\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0002«\u0001B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u0007J\u000f\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0007J\u000f\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0007J\u000f\u0010\u0011\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0007J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001a\u0010\u0007J!\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u00122\b\b\u0001\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u001cH\u0014¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\n2\u0006\u0010&\u001a\u00020%H\u0014¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\nH\u0014¢\u0006\u0004\b)\u0010\u0007J\u0019\u0010+\u001a\u00020\n2\b\u0010*\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b+\u0010(J\u0017\u0010.\u001a\u00020\n2\u0006\u0010-\u001a\u00020,H\u0014¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\nH\u0014¢\u0006\u0004\b0\u0010\u0007J\u000f\u00101\u001a\u00020\nH\u0014¢\u0006\u0004\b1\u0010\u0007J\u000f\u00102\u001a\u00020\nH\u0016¢\u0006\u0004\b2\u0010\u0007J\u000f\u00103\u001a\u00020\nH\u0016¢\u0006\u0004\b3\u0010\u0007J\u0017\u00106\u001a\u00020\u00122\u0006\u00105\u001a\u000204H\u0016¢\u0006\u0004\b6\u00107J\u0015\u0010:\u001a\u00020\n2\u0006\u00109\u001a\u000208¢\u0006\u0004\b:\u0010;J\r\u0010<\u001a\u00020\n¢\u0006\u0004\b<\u0010\u0007J\r\u0010=\u001a\u00020\n¢\u0006\u0004\b=\u0010\u0007J\u000f\u0010>\u001a\u00020\u0012H\u0016¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\nH\u0017¢\u0006\u0004\b@\u0010\u0007J\u000f\u0010B\u001a\u00020AH\u0016¢\u0006\u0004\bB\u0010CJ\u000f\u0010E\u001a\u00020DH\u0016¢\u0006\u0004\bE\u0010FR\"\u0010N\u001a\u00020G8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\"\u0010U\u001a\u00020O8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bB\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\"\u0010]\u001a\u00020V8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\"\u0010e\u001a\u00020^8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR\"\u0010m\u001a\u00020f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bg\u0010h\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR\"\u0010u\u001a\u00020n8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bo\u0010p\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR\"\u0010}\u001a\u00020v8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bw\u0010x\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R(\u0010\u0085\u0001\u001a\u00020~8\u0016@\u0016X\u0096.¢\u0006\u0017\n\u0005\b\u007f\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001\"\u0006\b\u0083\u0001\u0010\u0084\u0001R+\u0010\u008a\u0001\u001a\u0016\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\n0\u0087\u00010\u0086\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R\u001a\u0010\u008e\u0001\u001a\u00030\u008b\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008d\u0001R\u001a\u0010\u0092\u0001\u001a\u00030\u008f\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001R\u0019\u0010\u0095\u0001\u001a\u00020A8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u0019\u0010\u0098\u0001\u001a\u00020D8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0097\u0001R\u0019\u0010\u009b\u0001\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001R\u001c\u0010\u009f\u0001\u001a\u0005\u0018\u00010\u009c\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001R!\u0010¥\u0001\u001a\u00030 \u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¡\u0001\u0010¢\u0001\u001a\u0006\b£\u0001\u0010¤\u0001R\u0018\u0010©\u0001\u001a\u00030¦\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b§\u0001\u0010¨\u0001¨\u0006¬\u0001"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/MainActivity;", "Lcom/fuib/android/spot/presentation/common/activity/AbstractActivity;", "LZa/c;", "LEa/a;", "LVa/a;", "LTa/b;", "<init>", "()V", "Lkd/a;", "binding", "", "W0", "(Lkd/a;)V", "Z0", "K0", "z0", "Q0", "Y0", "", "needToShow", "X0", "(Z)V", "LEa/b;", "tab", "b1", "(LEa/b;)V", "a1", "isVisible", "", "menuItemId", "T0", "(ZI)V", "Landroid/view/View;", "j", "(LEa/b;)Landroid/view/View;", "a0", "()I", "Landroid/os/Bundle;", "outState", "onSaveInstanceState", "(Landroid/os/Bundle;)V", "onDestroy", "savedInstanceState", "onCreate", "Landroid/content/Intent;", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "onNewIntent", "(Landroid/content/Intent;)V", "onResume", "onPause", "g", "l0", "Landroid/view/MotionEvent;", "ev", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "Lcom/fuib/android/spot/navigation/feature/FeatureContract$Input;", "input", "L0", "(Lcom/fuib/android/spot/navigation/feature/FeatureContract$Input;)V", "S0", "R0", "M", "()Z", "onBackPressed", "Lcom/fuib/android/spot/common_android/update/a;", "n", "()Lcom/fuib/android/spot/common_android/update/a;", "Lcom/fuib/android/spot/common_android/security/a;", "k", "()Lcom/fuib/android/spot/common_android/security/a;", "LzP/o;", "m", "LzP/o;", "G0", "()LzP/o;", "setFormDispatcher", "(LzP/o;)V", "formDispatcher", "Landroidx/lifecycle/c0$c;", "Landroidx/lifecycle/c0$c;", "J0", "()Landroidx/lifecycle/c0$c;", "V0", "(Landroidx/lifecycle/c0$c;)V", "viewModelFactory", "Lo8/c;", "o", "Lo8/c;", "E0", "()Lo8/c;", "setFeatureConfig", "(Lo8/c;)V", "featureConfig", "Lx8/a;", "p", "Lx8/a;", "A0", "()Lx8/a;", "setAppAnalyticSpec", "(Lx8/a;)V", "appAnalyticSpec", "LvP/e$a;", "q", "LvP/e$a;", "F0", "()LvP/e$a;", "setFeatureLauncherFactory", "(LvP/e$a;)V", "featureLauncherFactory", "LVa/b;", "r", "LVa/b;", "H0", "()LVa/b;", "setShakeDetector", "(LVa/b;)V", "shakeDetector", "LYP/a;", "s", "LYP/a;", "B0", "()LYP/a;", "setBenefitsBadgeProvider", "(LYP/a;)V", "benefitsBadgeProvider", "Lcom/google/android/material/bottomnavigation/BottomNavigationView;", "t", "Lcom/google/android/material/bottomnavigation/BottomNavigationView;", "C0", "()Lcom/google/android/material/bottomnavigation/BottomNavigationView;", "U0", "(Lcom/google/android/material/bottomnavigation/BottomNavigationView;)V", "bottomNavigation", "", "Lkotlin/Function1;", "u", "Ljava/util/Set;", "bottomTabListeners", "Landroid/hardware/SensorManager;", "v", "Landroid/hardware/SensorManager;", "sensorManager", "LvP/e;", "w", "LvP/e;", "featureLauncher", "x", "Lcom/fuib/android/spot/common_android/update/a;", "inAppUpdateManager", "y", "Lcom/fuib/android/spot/common_android/security/a;", "touchAnalysisManager", "z", "Z", "isBottomNavigationShown", "Lcom/fuib/android/spot/presentation/tab/d;", "A", "Lcom/fuib/android/spot/presentation/tab/d;", "splashScreen", "Lcom/fuib/android/spot/presentation/tab/b;", "B", "Lkotlin/Lazy;", "I0", "()Lcom/fuib/android/spot/presentation/tab/b;", "viewModel", "Lcom/google/android/material/navigation/NavigationBarView$c;", "C", "Lcom/google/android/material/navigation/NavigationBarView$c;", "onTabSelectedListener", "D", "a", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMainActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainActivity.kt\ncom/fuib/android/spot/presentation/tab/MainActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n+ 3 ColorDrawable.kt\nandroidx/core/graphics/drawable/ColorDrawableKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,815:1\n75#2,13:816\n28#3:829\n1863#4,2:830\n1863#4,2:832\n1863#4,2:834\n1863#4,2:836\n1863#4,2:838\n1755#4,3:846\n311#5:840\n327#5,4:841\n312#5:845\n*S KotlinDebug\n*F\n+ 1 MainActivity.kt\ncom/fuib/android/spot/presentation/tab/MainActivity\n*L\n150#1:816,13\n473#1:829\n155#1:830,2\n165#1:832,2\n175#1:834,2\n185#1:836,2\n195#1:838,2\n319#1:846,3\n296#1:840\n296#1:841,4\n296#1:845\n*E\n"})
/* loaded from: classes3.dex */
public final class MainActivity extends AbstractActivity implements InterfaceC13609c, InterfaceC7458a, InterfaceC12370a, InterfaceC11894b {

    /* renamed from: D, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: E, reason: collision with root package name */
    public static final String f131782E = MainActivity.class.getSimpleName();

    /* renamed from: A, reason: collision with root package name and from kotlin metadata */
    public com.fuib.android.spot.presentation.tab.d splashScreen;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public C31378o formDispatcher;

    /* renamed from: n, reason: collision with root package name and from kotlin metadata */
    public c0.c viewModelFactory;

    /* renamed from: o, reason: collision with root package name and from kotlin metadata */
    public InterfaceC23680c featureConfig;

    /* renamed from: p, reason: collision with root package name and from kotlin metadata */
    public InterfaceC29796a appAnalyticSpec;

    /* renamed from: q, reason: collision with root package name and from kotlin metadata */
    public InterfaceC28434e.a featureLauncherFactory;

    /* renamed from: r, reason: collision with root package name and from kotlin metadata */
    public InterfaceC12371b shakeDetector;

    /* renamed from: s, reason: collision with root package name and from kotlin metadata */
    public YP.a benefitsBadgeProvider;

    /* renamed from: t, reason: collision with root package name and from kotlin metadata */
    public BottomNavigationView bottomNavigation;

    /* renamed from: v, reason: collision with root package name and from kotlin metadata */
    public SensorManager sensorManager;

    /* renamed from: w, reason: collision with root package name and from kotlin metadata */
    public InterfaceC28434e featureLauncher;

    /* renamed from: x, reason: collision with root package name and from kotlin metadata */
    public com.fuib.android.spot.common_android.update.a inAppUpdateManager;

    /* renamed from: y, reason: collision with root package name and from kotlin metadata */
    public com.fuib.android.spot.common_android.security.a touchAnalysisManager;

    /* renamed from: z, reason: collision with root package name and from kotlin metadata */
    public boolean isBottomNavigationShown;

    /* renamed from: u, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final Set<Function1<EnumC7459b, Unit>> bottomTabListeners = new LinkedHashSet();

    /* renamed from: B, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final Lazy viewModel = new b0(Reflection.getOrCreateKotlinClass(com.fuib.android.spot.presentation.tab.b.class), new g(this), new MutablePropertyReference0Impl(this) { // from class: com.fuib.android.spot.presentation.tab.MainActivity.j
        @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
        public Object get() {
            return ((MainActivity) this.receiver).J0();
        }

        @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
        public void set(Object obj) {
            ((MainActivity) this.receiver).V0((c0.c) obj);
        }
    }, new h(null, this));

    /* renamed from: C, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final NavigationBarView.c onTabSelectedListener = new NavigationBarView.c() { // from class: YP.j
        @Override // com.google.android.material.navigation.NavigationBarView.c
        public final boolean a(MenuItem menuItem) {
            return MainActivity.P0(this.f63824a, menuItem);
        }
    };

    /* compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0006\u001a\n \u0005*\u0004\u0018\u00010\u00040\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/MainActivity$a;", "", "<init>", "()V", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "KEY_IS_CHANGING_CONFIGURATIONS", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* renamed from: com.fuib.android.spot.presentation.tab.MainActivity$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }
    }

    /* compiled from: MainActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EnumC7459b.values().length];
            try {
                iArr[EnumC7459b.MAIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC7459b.LOANS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC7459b.SAVINGS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC7459b.PAYMENTS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC7459b.OTHER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/fuib/android/spot/presentation/tab/MainActivity$c", "Landroidx/fragment/app/K;", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "Landroidx/fragment/app/Fragment;", "fragment", "", "a", "(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;)V", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements K {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ NavHostFragment f131801b;

        public c(NavHostFragment navHostFragment) {
            this.f131801b = navHostFragment;
        }

        @Override // androidx.fragment.app.K
        public void a(FragmentManager fragmentManager, Fragment fragment) {
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            MainActivity.this.K0();
            this.f131801b.getChildFragmentManager().B1(this);
        }
    }

    /* compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lh70/O;", "", "<anonymous>", "(Lh70/O;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.fuib.android.spot.presentation.tab.MainActivity$onCreate$4", f = "MainActivity.kt", i = {}, l = {431}, m = "invokeSuspend", n = {}, s = {})
    public static final class d extends SuspendLambda implements Function2<InterfaceC19229O, Continuation<? super Unit>, Object> {

        /* renamed from: a, reason: collision with root package name */
        public int f131802a;

        /* compiled from: MainActivity.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lh70/O;", "", "<anonymous>", "(Lh70/O;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.fuib.android.spot.presentation.tab.MainActivity$onCreate$4$1", f = "MainActivity.kt", i = {}, l = {432}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends SuspendLambda implements Function2<InterfaceC19229O, Continuation<? super Unit>, Object> {

            /* renamed from: a, reason: collision with root package name */
            public int f131804a;

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ MainActivity f131805b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(MainActivity mainActivity, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f131805b = mainActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f131805b, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC19229O interfaceC19229O, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC19229O, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = this.f131804a;
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj);
                    com.fuib.android.spot.presentation.tab.b bVarI0 = this.f131805b.I0();
                    this.f131804a = 1;
                    if (bVarI0.t0(this) == coroutine_suspended) {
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

        public d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainActivity.this.new d(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC19229O interfaceC19229O, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC19229O, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.f131802a;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                MainActivity mainActivity = MainActivity.this;
                AbstractC14468p.b bVar = AbstractC14468p.b.STARTED;
                a aVar = new a(mainActivity, null);
                this.f131802a = 1;
                if (RepeatOnLifecycleKt.b(mainActivity, bVar, aVar, this) == coroutine_suspended) {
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

    /* compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lh70/O;", "", "<anonymous>", "(Lh70/O;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.fuib.android.spot.presentation.tab.MainActivity$onCreate$5", f = "MainActivity.kt", i = {}, l = {437}, m = "invokeSuspend", n = {}, s = {})
    public static final class e extends SuspendLambda implements Function2<InterfaceC19229O, Continuation<? super Unit>, Object> {

        /* renamed from: a, reason: collision with root package name */
        public int f131806a;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ C21419a f131808c;

        /* compiled from: MainActivity.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lh70/O;", "", "<anonymous>", "(Lh70/O;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.fuib.android.spot.presentation.tab.MainActivity$onCreate$5$1", f = "MainActivity.kt", i = {}, l = {438}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends SuspendLambda implements Function2<InterfaceC19229O, Continuation<? super Unit>, Object> {

            /* renamed from: a, reason: collision with root package name */
            public int f131809a;

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ MainActivity f131810b;

            /* renamed from: c, reason: collision with root package name */
            public final /* synthetic */ C21419a f131811c;

            /* compiled from: MainActivity.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            /* renamed from: com.fuib.android.spot.presentation.tab.MainActivity$e$a$a, reason: collision with other inner class name */
            public static final class C4045a<T> implements InterfaceC21150h {

                /* renamed from: a, reason: collision with root package name */
                public final /* synthetic */ MainActivity f131812a;

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C21419a f131813b;

                public C4045a(MainActivity mainActivity, C21419a c21419a) {
                    this.f131812a = mainActivity;
                    this.f131813b = c21419a;
                }

                @Override // k70.InterfaceC21150h
                /* renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Object a(com.fuib.android.spot.presentation.tab.c cVar, Continuation<? super Unit> continuation) {
                    if (Intrinsics.areEqual(cVar, c.b.f131943a)) {
                        this.f131812a.Z0(this.f131813b);
                    } else {
                        if (!Intrinsics.areEqual(cVar, c.a.f131942a)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        this.f131812a.K0();
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(MainActivity mainActivity, C21419a c21419a, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f131810b = mainActivity;
                this.f131811c = c21419a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f131810b, this.f131811c, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC19229O interfaceC19229O, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC19229O, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = this.f131809a;
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj);
                    InterfaceC21149g interfaceC21149gD0 = C21151i.d0(this.f131810b.I0().e0());
                    C4045a c4045a = new C4045a(this.f131810b, this.f131811c);
                    this.f131809a = 1;
                    if (interfaceC21149gD0.b(c4045a, this) == coroutine_suspended) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C21419a c21419a, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f131808c = c21419a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainActivity.this.new e(this.f131808c, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC19229O interfaceC19229O, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC19229O, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.f131806a;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                MainActivity mainActivity = MainActivity.this;
                AbstractC14468p.b bVar = AbstractC14468p.b.STARTED;
                a aVar = new a(mainActivity, this.f131808c, null);
                this.f131806a = 1;
                if (RepeatOnLifecycleKt.b(mainActivity, bVar, aVar, this) == coroutine_suspended) {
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

    /* compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lh70/O;", "", "<anonymous>", "(Lh70/O;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.fuib.android.spot.presentation.tab.MainActivity$onDiagnosticsTriggered$1", f = "MainActivity.kt", i = {}, l = {567}, m = "invokeSuspend", n = {}, s = {})
    public static final class f extends SuspendLambda implements Function2<InterfaceC19229O, Continuation<? super Unit>, Object> {

        /* renamed from: a, reason: collision with root package name */
        public int f131814a;

        public f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainActivity.this.new f(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC19229O interfaceC19229O, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC19229O, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.f131814a;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                com.fuib.android.spot.presentation.tab.b bVarI0 = MainActivity.this.I0();
                this.f131814a = 1;
                obj = bVarI0.z0(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                MainActivity.this.Y0();
            } else {
                MainActivity.this.I0().y0();
                MainActivity.super.l0();
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: ActivityViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/Z;", "VM", "Landroidx/lifecycle/e0;", "a", "()Landroidx/lifecycle/e0;"}, k = 3, mv = {2, 1, 0})
    public static final class g extends Lambda implements Function0<e0> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ComponentActivity f131816a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(ComponentActivity componentActivity) {
            super(0);
            this.f131816a = componentActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final e0 invoke() {
            return this.f131816a.getViewModelStore();
        }
    }

    /* compiled from: ActivityViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/Z;", "VM", "LH2/a;", "a", "()LH2/a;"}, k = 3, mv = {2, 1, 0})
    public static final class h extends Lambda implements Function0<H2.a> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function0 f131817a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ComponentActivity f131818b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Function0 function0, ComponentActivity componentActivity) {
            super(0);
            this.f131817a = function0;
            this.f131818b = componentActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final H2.a invoke() {
            H2.a aVar;
            Function0 function0 = this.f131817a;
            return (function0 == null || (aVar = (H2.a) function0.invoke()) == null) ? this.f131818b.getDefaultViewModelCreationExtras() : aVar;
        }
    }

    /* compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lh70/O;", "", "<anonymous>", "(Lh70/O;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.fuib.android.spot.presentation.tab.MainActivity$updateBenefitsBadgeVisibility$1", f = "MainActivity.kt", i = {}, l = {631}, m = "invokeSuspend", n = {}, s = {})
    public static final class i extends SuspendLambda implements Function2<InterfaceC19229O, Continuation<? super Unit>, Object> {

        /* renamed from: a, reason: collision with root package name */
        public int f131819a;

        /* compiled from: MainActivity.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a<T> implements InterfaceC21150h {

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ MainActivity f131821a;

            public a(MainActivity mainActivity) {
                this.f131821a = mainActivity;
            }

            @Override // k70.InterfaceC21150h
            public /* bridge */ /* synthetic */ Object a(Object obj, Continuation continuation) {
                return b(((Boolean) obj).booleanValue(), continuation);
            }

            public final Object b(boolean z11, Continuation<? super Unit> continuation) {
                this.f131821a.T0(z11, q0.action_other);
                return Unit.INSTANCE;
            }
        }

        public i(Continuation<? super i> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainActivity.this.new i(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC19229O interfaceC19229O, Continuation<? super Unit> continuation) {
            return ((i) create(interfaceC19229O, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.f131819a;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                Q<Boolean> qA2 = MainActivity.this.B0().a();
                a aVar = new a(MainActivity.this);
                this.f131819a = 1;
                if (qA2.b(aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    public static final H0 M0(View view, FrameLayout view2, H0 insets) {
        Intrinsics.checkNotNullParameter(view2, "view");
        Intrinsics.checkNotNullParameter(insets, "insets");
        if (view != null) {
            C13784b c13784bF = insets.f(H0.m.e());
            Intrinsics.checkNotNullExpressionValue(c13784bF, "getInsets(...)");
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            layoutParams.height = c13784bF.f68159b;
            view.setLayoutParams(layoutParams);
        }
        H0 h0E0 = C21841g0.e0(view2, insets);
        Intrinsics.checkNotNullExpressionValue(h0E0, "onApplyWindowInsets(...)");
        return h0E0;
    }

    public static final void N0(MainActivity mainActivity, androidx.content.d dVar, androidx.content.d dVar2, androidx.content.h destination, Bundle bundle) {
        Intrinsics.checkNotNullParameter(dVar2, "<unused var>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        String TAG = f131782E;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        H.h(TAG, "onDestinationChanged, destination: " + destination, null, 4, null);
        if (destination.getId() == q0.dummyStartDestination) {
            return;
        }
        if (destination.getId() == q0.legacyHostFragment) {
            mainActivity.X();
        } else {
            mainActivity.W(W.colorStatusBar);
        }
        int iU2 = destination.getId();
        if (iU2 == q.mainScreen) {
            mainActivity.X0(true);
            mainActivity.b1(EnumC7459b.MAIN);
        } else if (iU2 == Uw.i.loansScreen) {
            mainActivity.X0(true);
            mainActivity.b1(EnumC7459b.LOANS);
        } else if (iU2 == C30866e.depositListScreen) {
            mainActivity.X0(true);
            mainActivity.b1(EnumC7459b.SAVINGS);
        } else if (iU2 == MD.b.paymentsScreenV2) {
            mainActivity.X0(true);
            mainActivity.b1(EnumC7459b.PAYMENTS);
        } else if (iU2 == UA.e.moreScreen) {
            mainActivity.X0(true);
            mainActivity.b1(EnumC7459b.OTHER);
        } else if (iU2 == Cu.d.installment_world || iU2 == v.instalmentAboutScreen || iU2 == v.transactionInstallmentAboutScreen || iU2 == Uw.i.loansArchiveScreen || iU2 == Uw.i.archiveDetailsScreen) {
            mainActivity.X0(!O0(dVar, C6410b.app_search_nav_graph));
            mainActivity.b1(EnumC7459b.LOANS);
        } else if (iU2 == C19133i.magicboxDetailScreen || iU2 == C19133i.magicboxHistoryScreen || iU2 == C19133i.magicboxShareScreen || iU2 == C19133i.magicboxInfoScreen || iU2 == C19133i.magicboxSettingScreen || iU2 == C19133i.moneyboxCardDetailsScreen || iU2 == C7812c.depositDetailsScreen || iU2 == C7812c.depositDetailsTransactionHistoryScreen || iU2 == C7812c.depositDetailsSettingsScreen) {
            mainActivity.X0(!O0(dVar, C6410b.app_search_nav_graph));
            mainActivity.b1(EnumC7459b.SAVINGS);
        } else if (iU2 == C22926g.currencyExchangeDestination || iU2 == C22926g.currencyPrimaryRatesScreen || iU2 == RD.d.accountListScreen || iU2 == RD.d.accountInfoScreen || iU2 == C25725b.servicePaymentsDestination || iU2 == C13916c.tariffsListScreen || iU2 == C15565d.accountInfoScreen || iU2 == C15565d.accountDocumentsScreen || iU2 == C15565d.additionalAgreementsScreen || iU2 == C15565d.credit_card_agreements || iU2 == C15565d.cardDetailsScreen || iU2 == C17625b.fuelStationsDestination || iU2 == C12264c.allConsentsGeneralScreen || iU2 == C8032c.detailsDestination || iU2 == MI.b.getSalaryScreen) {
            mainActivity.X0(!O0(dVar, C6410b.app_search_nav_graph));
        } else if (iU2 == C15565d.account_details) {
            mainActivity.X0(!O0(dVar, C6410b.app_search_nav_graph, Uw.i.loans_nav_graph));
        } else if (iU2 == v.partnersCategoriesAboutScreen) {
            mainActivity.X0(!O0(dVar, C6410b.app_search_nav_graph, C25326i.general_purpose_nav_graph));
            mainActivity.b1(EnumC7459b.LOANS);
        } else if (iU2 == v.aboutGpInstallmentScreen) {
            boolean zO0 = O0(dVar, Uw.i.loans_nav_graph);
            mainActivity.X0(zO0);
            if (zO0) {
                mainActivity.b1(EnumC7459b.LOANS);
            }
        } else {
            mainActivity.X0(false);
        }
        mainActivity.B0().b(destination.getId());
    }

    public static final boolean O0(androidx.content.d dVar, int... iArr) {
        List<androidx.content.c> value = dVar.F().getValue();
        if ((value instanceof Collection) && value.isEmpty()) {
            return false;
        }
        Iterator<T> it = value.iterator();
        while (it.hasNext()) {
            if (ArraysKt.contains(iArr, ((androidx.content.c) it.next()).getDestination().getId())) {
                return true;
            }
        }
        return false;
    }

    public static final boolean P0(MainActivity mainActivity, MenuItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        int itemId = it.getItemId();
        if (itemId == q0.action_main) {
            Iterator<T> it2 = mainActivity.bottomTabListeners.iterator();
            while (it2.hasNext()) {
                ((Function1) it2.next()).invoke(EnumC7459b.MAIN);
            }
            mainActivity.G0().i(FormDescriptor.MAIN);
            mainActivity.A0().y2();
            String TAG = f131782E;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            H.h(TAG, "main selected", null, 4, null);
            mainActivity.Q0();
            return true;
        }
        if (itemId == q0.action_loans) {
            Iterator<T> it3 = mainActivity.bottomTabListeners.iterator();
            while (it3.hasNext()) {
                ((Function1) it3.next()).invoke(EnumC7459b.LOANS);
            }
            mainActivity.G0().i(FormDescriptor.MAIN_LOANS);
            mainActivity.A0().q2();
            String TAG2 = f131782E;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            H.h(TAG2, "loans selected", null, 4, null);
            mainActivity.Q0();
            return true;
        }
        if (itemId == q0.action_deposits) {
            Iterator<T> it4 = mainActivity.bottomTabListeners.iterator();
            while (it4.hasNext()) {
                ((Function1) it4.next()).invoke(EnumC7459b.SAVINGS);
            }
            mainActivity.G0().i(FormDescriptor.MAIN_DEPOSITS);
            mainActivity.A0().b();
            String TAG3 = f131782E;
            Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
            H.h(TAG3, "deposits selected", null, 4, null);
            mainActivity.Q0();
            return true;
        }
        if (itemId == q0.action_payment) {
            Iterator<T> it5 = mainActivity.bottomTabListeners.iterator();
            while (it5.hasNext()) {
                ((Function1) it5.next()).invoke(EnumC7459b.PAYMENTS);
            }
            mainActivity.G0().i(FormDescriptor.SERVICES_MAIN);
            mainActivity.A0().Y1();
            String TAG4 = f131782E;
            Intrinsics.checkNotNullExpressionValue(TAG4, "TAG");
            H.h(TAG4, "payment selected", null, 4, null);
            mainActivity.Q0();
            return true;
        }
        if (itemId != q0.action_other) {
            throw new IllegalStateException(("Unknown item selected: " + it).toString());
        }
        Iterator<T> it6 = mainActivity.bottomTabListeners.iterator();
        while (it6.hasNext()) {
            ((Function1) it6.next()).invoke(EnumC7459b.OTHER);
        }
        mainActivity.A0().q3();
        mainActivity.G0().i(FormDescriptor.OTHER);
        String TAG5 = f131782E;
        Intrinsics.checkNotNullExpressionValue(TAG5, "TAG");
        H.h(TAG5, "other tab selected", null, 4, null);
        mainActivity.Q0();
        return true;
    }

    @NotNull
    public final InterfaceC29796a A0() {
        InterfaceC29796a interfaceC29796a = this.appAnalyticSpec;
        if (interfaceC29796a != null) {
            return interfaceC29796a;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appAnalyticSpec");
        return null;
    }

    @NotNull
    public final YP.a B0() {
        YP.a aVar = this.benefitsBadgeProvider;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("benefitsBadgeProvider");
        return null;
    }

    @Override // Ea.InterfaceC7458a
    @NotNull
    /* renamed from: C0, reason: merged with bridge method [inline-methods] */
    public BottomNavigationView c() {
        BottomNavigationView bottomNavigationView = this.bottomNavigation;
        if (bottomNavigationView != null) {
            return bottomNavigationView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bottomNavigation");
        return null;
    }

    @NotNull
    public final InterfaceC23680c E0() {
        InterfaceC23680c interfaceC23680c = this.featureConfig;
        if (interfaceC23680c != null) {
            return interfaceC23680c;
        }
        Intrinsics.throwUninitializedPropertyAccessException("featureConfig");
        return null;
    }

    @NotNull
    public final InterfaceC28434e.a F0() {
        InterfaceC28434e.a aVar = this.featureLauncherFactory;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("featureLauncherFactory");
        return null;
    }

    @NotNull
    public final C31378o G0() {
        C31378o c31378o = this.formDispatcher;
        if (c31378o != null) {
            return c31378o;
        }
        Intrinsics.throwUninitializedPropertyAccessException("formDispatcher");
        return null;
    }

    @NotNull
    public final InterfaceC12371b H0() {
        InterfaceC12371b interfaceC12371b = this.shakeDetector;
        if (interfaceC12371b != null) {
            return interfaceC12371b;
        }
        Intrinsics.throwUninitializedPropertyAccessException("shakeDetector");
        return null;
    }

    public final com.fuib.android.spot.presentation.tab.b I0() {
        return (com.fuib.android.spot.presentation.tab.b) this.viewModel.getValue();
    }

    @NotNull
    public final c0.c J0() {
        c0.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public final void K0() {
        if (this.splashScreen == null) {
            return;
        }
        String TAG = f131782E;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        H.h(TAG, "hideSplashScreen", null, 4, null);
        com.fuib.android.spot.presentation.tab.d dVar = this.splashScreen;
        if (dVar != null) {
            dVar.a();
        }
        this.splashScreen = null;
        androidx.content.d dVarM0 = m0();
        Intrinsics.checkNotNullExpressionValue(dVarM0, "requireNavController(...)");
        androidx.content.h hVarI = dVarM0.I();
        if (hVarI != null && hVarI.getId() == q0.dummyStartDestination) {
            dVarM0.e0();
        }
        getWindow().setNavigationBarColor(-16777216);
    }

    public final void L0(@NotNull FeatureContract$Input input) {
        Intrinsics.checkNotNullParameter(input, "input");
        androidx.content.d dVarM0 = m0();
        Intrinsics.checkNotNullExpressionValue(dVarM0, "requireNavController(...)");
        androidx.content.h hVarI = dVarM0.I();
        if (hVarI != null && hVarI.getId() == q0.dummyStartDestination) {
            dVarM0.e0();
        }
        InterfaceC28434e interfaceC28434e = this.featureLauncher;
        if (interfaceC28434e == null) {
            Intrinsics.throwUninitializedPropertyAccessException("featureLauncher");
            interfaceC28434e = null;
        }
        interfaceC28434e.a(input);
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public boolean M() {
        onBackPressed();
        return true;
    }

    public final void Q0() {
        if (I0().h0()) {
            C21841g0.i0(c(), 6);
        }
    }

    public final void R0() {
        I0().u0();
    }

    public final void S0() {
        I0().v0();
    }

    public final void T0(boolean isVisible, int menuItemId) {
        if (isVisible) {
            Intrinsics.checkNotNull(c().d(menuItemId));
        } else {
            c().f(menuItemId);
        }
    }

    public void U0(@NotNull BottomNavigationView bottomNavigationView) {
        Intrinsics.checkNotNullParameter(bottomNavigationView, "<set-?>");
        this.bottomNavigation = bottomNavigationView;
    }

    public final void V0(@NotNull c0.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }

    public final void W0(C21419a binding) {
        com.fuib.android.spot.presentation.tab.d aVar;
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 31) {
            aVar = new d.b(this);
        } else {
            FrameLayout frameLayoutC = binding.a();
            Intrinsics.checkNotNullExpressionValue(frameLayoutC, "getRoot(...)");
            aVar = new d.a(frameLayoutC);
        }
        this.splashScreen = aVar;
        aVar.b(false);
        getWindow().setBackgroundDrawable(new ColorDrawable(C28274a.b(this, V.bgPrimary, -1)));
        if (i11 <= 33) {
            z0();
        }
    }

    public final void X0(boolean needToShow) {
        String TAG = f131782E;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        H.h(TAG, "showBottomNavigation, needToShow: " + needToShow, null, 4, null);
        if (this.isBottomNavigationShown != needToShow) {
            this.isBottomNavigationShown = needToShow;
            if (needToShow) {
                m.k(c());
            } else {
                m.h(c());
            }
        }
    }

    public final void Y0() {
        androidx.content.h hVarI;
        C31378o c31378oG0 = G0();
        String string = getString(y._9101_chat_dialog_header);
        String string2 = getString(y._9102_chat_dialog_text);
        FeatureChatSupport.a aVar = FeatureChatSupport.a.RED;
        androidx.content.d dVarB0 = b0();
        c31378oG0.f(new FeatureChatSupport.Input(string, string2, aVar, (dVarB0 == null || (hVarI = dVarB0.I()) == null) ? null : m.j(hVarI)));
    }

    public final void Z0(C21419a binding) {
        if (this.splashScreen != null) {
            return;
        }
        String TAG = f131782E;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        H.h(TAG, "showSplashScreen", null, 4, null);
        FrameLayout frameLayoutC = binding.a();
        Intrinsics.checkNotNullExpressionValue(frameLayoutC, "getRoot(...)");
        d.a aVar = new d.a(frameLayoutC);
        aVar.b(true);
        this.splashScreen = aVar;
        m0().V(q0.dummyStartDestination);
        V(0);
        getWindow().setNavigationBarColor(0);
    }

    @Override // com.fuib.android.spot.presentation.common.activity.AbstractActivity
    public int a0() {
        return n0.black_toolbar;
    }

    public final void a1() {
        C19253k.d(C14476x.a(this), null, null, new i(null), 3, null);
    }

    public final void b1(EnumC7459b tab) {
        int i11;
        c().setOnItemSelectedListener(null);
        BottomNavigationView bottomNavigationViewC = c();
        int i12 = b.$EnumSwitchMapping$0[tab.ordinal()];
        if (i12 == 1) {
            i11 = q0.action_main;
        } else if (i12 == 2) {
            i11 = q0.action_loans;
        } else if (i12 == 3) {
            i11 = q0.action_deposits;
        } else if (i12 == 4) {
            i11 = q0.action_payment;
        } else {
            if (i12 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            i11 = q0.action_other;
        }
        bottomNavigationViewC.setSelectedItemId(i11);
        c().setOnItemSelectedListener(this.onTabSelectedListener);
    }

    @Override // com.fuib.android.spot.presentation.common.activity.AbstractActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(@NotNull MotionEvent ev2) {
        Intrinsics.checkNotNullParameter(ev2, "ev");
        com.fuib.android.spot.common_android.security.a aVar = this.touchAnalysisManager;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("touchAnalysisManager");
            aVar = null;
        }
        aVar.c(ev2);
        return super.dispatchTouchEvent(ev2);
    }

    @Override // Va.InterfaceC12370a
    public void g() {
        if (I0().i0()) {
            l0();
        }
    }

    @Override // Ea.InterfaceC7458a
    public View j(@NotNull EnumC7459b tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        int i11 = b.$EnumSwitchMapping$0[tab.ordinal()];
        if (i11 == 1) {
            return c().findViewById(q0.action_main);
        }
        if (i11 == 2) {
            return c().findViewById(q0.action_loans);
        }
        if (i11 == 3) {
            return c().findViewById(q0.action_deposits);
        }
        if (i11 == 4) {
            return c().findViewById(q0.action_payment);
        }
        if (i11 == 5) {
            return c().findViewById(q0.action_other);
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // Ta.InterfaceC11894b
    @NotNull
    public com.fuib.android.spot.common_android.security.a k() {
        com.fuib.android.spot.common_android.security.a aVar = this.touchAnalysisManager;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("touchAnalysisManager");
        return null;
    }

    @Override // com.fuib.android.spot.presentation.common.activity.AbstractActivity
    public void l0() {
        C19253k.d(C14476x.a(this), null, null, new f(null), 3, null);
    }

    @Override // Za.InterfaceC13609c
    @NotNull
    public com.fuib.android.spot.common_android.update.a n() {
        com.fuib.android.spot.common_android.update.a aVar = this.inAppUpdateManager;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("inAppUpdateManager");
        return null;
    }

    @Override // com.fuib.android.spot.presentation.common.activity.AbstractActivity, androidx.view.ComponentActivity, android.app.Activity
    @Deprecated(message = "Use androidx.activity.OnBackPressedDispatcher instead")
    public void onBackPressed() {
        FragmentManager childFragmentManager;
        List<Fragment> listF0;
        String TAG = f131782E;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        H.h(TAG, "onBackPressed", null, 4, null);
        androidx.content.d dVarM0 = m0();
        Intrinsics.checkNotNullExpressionValue(dVarM0, "requireNavController(...)");
        List<androidx.content.c> value = dVarM0.F().getValue();
        if (value.size() == 3) {
            int iU2 = value.get(1).getDestination().getId();
            if (iU2 == MD.b.payments_nav_graph || iU2 == UA.e.more_nav_graph || iU2 == Uw.i.loans_nav_graph || iU2 == C30866e.feature_deposit_graph) {
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                H.h(TAG, "onBackPressed on last screen of bottom nav", null, 4, null);
                this.f131418e.b(this);
                return;
            } else if (iU2 == q.feature_main_graph) {
                Fragment fragmentO0 = getSupportFragmentManager().o0(q0.container);
                Object obj = (fragmentO0 == null || (childFragmentManager = fragmentO0.getChildFragmentManager()) == null || (listF0 = childFragmentManager.F0()) == null) ? null : (Fragment) listF0.get(0);
                InterfaceC27722k interfaceC27722k = obj instanceof InterfaceC27722k ? (InterfaceC27722k) obj : null;
                if (interfaceC27722k != null ? interfaceC27722k.M0() : true) {
                    this.f131418e.b(this);
                    return;
                }
                super.onBackPressed();
            }
        }
        if (this.splashScreen != null) {
            this.f131418e.b(this);
        } else {
            super.onBackPressed();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        final View view;
        o0.g(this);
        Object systemService = getSystemService("sensor");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.SensorManager");
        this.sensorManager = (SensorManager) systemService;
        super.onCreate(savedInstanceState);
        this.inAppUpdateManager = new InAppUpdateManagerImpl(this, E0());
        this.touchAnalysisManager = new TouchAnalysisManagerImpl(this, 0 == true ? 1 : 0, 2, 0 == true ? 1 : 0);
        C21419a c21419aInflate = C21419a.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(c21419aInflate, "inflate(...)");
        setContentView(c21419aInflate.a());
        W0(c21419aInflate);
        Fragment fragmentO0 = getSupportFragmentManager().o0(q0.container);
        NavHostFragment navHostFragmentB = fragmentO0 instanceof NavHostFragment ? (NavHostFragment) fragmentO0 : null;
        if (navHostFragmentB == null) {
            navHostFragmentB = NavHostFragment.Companion.b(NavHostFragment.INSTANCE, F0().a(), null, 2, null);
            getSupportFragmentManager().s().z(true).b(q0.container, navHostFragmentB).y(navHostFragmentB).m();
        }
        navHostFragmentB.getChildFragmentManager().m(new c(navHostFragmentB));
        if (Build.VERSION.SDK_INT >= 35) {
            view = new View(c21419aInflate.a().getContext());
            c21419aInflate.a().addView(view, new FrameLayout.LayoutParams(-1, 0, 48));
        } else {
            view = null;
        }
        this.f131425l = view;
        FrameLayout frameLayoutC = c21419aInflate.a();
        Intrinsics.checkNotNullExpressionValue(frameLayoutC, "getRoot(...)");
        o0.e(this, frameLayoutC, new Function2() { // from class: YP.h
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return MainActivity.M0(view, (FrameLayout) obj, (H0) obj2);
            }
        });
        final androidx.content.d dVarM0 = m0();
        Intrinsics.checkNotNullExpressionValue(dVarM0, "requireNavController(...)");
        dVarM0.r(new d.c() { // from class: YP.i
            @Override // androidx.navigation.d.c
            public final void a(androidx.content.d dVar, androidx.content.h hVar, Bundle bundle) {
                MainActivity.N0(this.f63822a, dVarM0, dVar, hVar, bundle);
            }
        });
        U0(c21419aInflate.f159782b);
        c().setOnItemSelectedListener(this.onTabSelectedListener);
        this.featureLauncher = F0().b(this, dVarM0);
        C19253k.d(C14476x.a(this), null, null, new d(null), 3, null);
        C19253k.d(C14476x.a(this), null, null, new e(c21419aInflate, null), 3, null);
        a1();
        I0().s0();
        com.fuib.android.spot.presentation.tab.b bVarI0 = I0();
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        bVarI0.q0(new a.OnCreate(intent, savedInstanceState != null, C20531h.p(savedInstanceState != null ? Boolean.valueOf(savedInstanceState.getBoolean("isChangingConfigurations")) : null)), m.g(this));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        getViewModelStore().a();
        super.onDestroy();
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onNewIntent(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        setIntent(intent);
        I0().q0(new a.OnNewIntent(intent), m.g(this));
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        InterfaceC12371b interfaceC12371bH0 = H0();
        SensorManager sensorManager = this.sensorManager;
        if (sensorManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sensorManager");
            sensorManager = null;
        }
        interfaceC12371bH0.b(sensorManager);
        super.onPause();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        InterfaceC12371b interfaceC12371bH0 = H0();
        SensorManager sensorManager = this.sensorManager;
        if (sensorManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sensorManager");
            sensorManager = null;
        }
        interfaceC12371bH0.a(sensorManager, this);
        super.onResume();
        I0().q0(a.d.f131827a, null);
    }

    @Override // androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.clear();
        outState.putBoolean("isChangingConfigurations", isChangingConfigurations());
    }

    public final void z0() {
        h1 h1Var = new h1(getWindow(), getWindow().getDecorView());
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 23) {
            Resources.Theme theme = getTheme();
            Intrinsics.checkNotNullExpressionValue(theme, "getTheme(...)");
            Boolean boolC = com.fuib.android.spot.core_ui.ext.c.c(theme, R.attr.windowLightStatusBar);
            h1Var.d(boolC != null ? boolC.booleanValue() : false);
        }
        if (i11 >= 27) {
            Resources.Theme theme2 = getTheme();
            Intrinsics.checkNotNullExpressionValue(theme2, "getTheme(...)");
            Boolean boolC2 = com.fuib.android.spot.core_ui.ext.c.c(theme2, R.attr.windowLightNavigationBar);
            h1Var.c(boolC2 != null ? boolC2.booleanValue() : false);
        }
    }
}