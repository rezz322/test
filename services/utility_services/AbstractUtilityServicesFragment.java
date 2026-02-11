package com.fuib.android.spot.presentation.tab.services.utility_services;

import Ib.C8463c;
import LQ.K;
import LQ.O;
import LQ.z;
import N7.q0;
import N7.u0;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.InterfaceC14434H;
import androidx.view.LiveData;
import com.fuib.android.spot.data.api.services.utility_payment.mapper.NetworkFieldNames;
import com.fuib.android.spot.data.util.t;
import com.fuib.android.spot.data.util.w;
import com.fuib.android.spot.iban_payment.FeatureIbanPayment;
import com.fuib.android.spot.presentation.common.form.BackdropFragment;
import com.fuib.android.spot.presentation.common.util.C;
import com.fuib.android.spot.presentation.tab.services.utility_services.AbstractUtilityServicesFragment;
import com.fuib.android.spot.presentation.tab.services.utility_services.send_photo.UtilityServicesPhotoTakenFragment;
import com.huawei.hms.push.constant.RemoteMessageConst;
import g.AbstractC18455c;
import g.InterfaceC18453a;
import h.g;
import h.j;
import java.util.ArrayList;
import java.util.List;
import kd.C21418Z;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import zP.C31378o;
import zP.FormDescriptor;

/* compiled from: UtilityServicesFragment.kt */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b&\u0018\u0000 b*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0002cdB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ/\u0010\u000f\u001a\u00020\u00062\u0012\u0010\f\u001a\u000e\u0018\u00010\u000bR\b\u0012\u0004\u0012\u00028\u00000\u00002\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0013J!\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001e\u0010\u0005J\u000f\u0010\u001f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001f\u0010\u0005R\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&R*\u0010.\u001a\u0016\u0012\u0012\u0012\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0*\u0018\u00010)0(8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00105\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00107\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00104R\u0016\u0010;\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010?\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010C\u001a\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\"\u0010F\u001a\u000e\u0018\u00010\u000bR\b\u0012\u0004\u0012\u00028\u00000\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\"\u0010G\u001a\u000e\u0018\u00010\u000bR\b\u0012\u0004\u0012\u00028\u00000\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010ER\"\u0010I\u001a\u000e\u0018\u00010\u000bR\b\u0012\u0004\u0012\u00028\u00000\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010ER\"\u0010N\u001a\u0010\u0012\f\u0012\n K*\u0004\u0018\u00010<0<0J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\"\u0010Q\u001a\u0010\u0012\f\u0012\n K*\u0004\u0018\u00010O0O0J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010MR\u001c\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00060R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u001c\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00060R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010TR\u0014\u0010[\u001a\u00020X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u001b\u0010a\u001a\u00020\\8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`¨\u0006e"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/services/utility_services/AbstractUtilityServicesFragment;", "LLQ/z;", "T", "Lcom/fuib/android/spot/presentation/common/form/BackdropFragment;", "<init>", "()V", "", "Q3", "", "P3", "()Z", "Lcom/fuib/android/spot/presentation/tab/services/utility_services/AbstractUtilityServicesFragment$b;", "observer", "", "offset", "R3", "(Lcom/fuib/android/spot/presentation/tab/services/utility_services/AbstractUtilityServicesFragment$b;Ljava/lang/Long;)V", "visible", "f4", "(Z)V", "g4", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/fuib/android/spot/presentation/common/util/C$a;", "z2", "()Lcom/fuib/android/spot/presentation/common/util/C$a;", "M1", "O1", "Landroidx/recyclerview/widget/RecyclerView;", "D", "Landroidx/recyclerview/widget/RecyclerView;", RemoteMessageConst.Notification.CONTENT, "LLQ/O;", "E", "LLQ/O;", "rvAdapter", "Landroidx/lifecycle/LiveData;", "LIb/c;", "", "LLQ/K;", "H", "Landroidx/lifecycle/LiveData;", "servicesData", "Landroidx/recyclerview/widget/LinearLayoutManager;", "L", "Landroidx/recyclerview/widget/LinearLayoutManager;", "contentLayoutManager", "M", "Z", "isBottomLoading", "Q", "isCentralLoading", "Lcom/fuib/android/spot/presentation/common/util/C$b;", "V", "Lcom/fuib/android/spot/presentation/common/util/C$b;", "searchMode", "", "W", "Ljava/lang/String;", "searchText", "Landroid/os/Handler;", "X", "Landroid/os/Handler;", "searchHandler", "Y", "Lcom/fuib/android/spot/presentation/tab/services/utility_services/AbstractUtilityServicesFragment$b;", "initialObserver", "bottomObserver", "B1", "searchObserver", "Lg/c;", "kotlin.jvm.PlatformType", "C1", "Lg/c;", "requestPermission", "Landroid/net/Uri;", "D1", "takePhoto", "Lkotlin/Function0;", "E1", "Lkotlin/jvm/functions/Function0;", "retryInitialCallBack", "F1", "retrySearchCallBack", "Landroidx/recyclerview/widget/RecyclerView$t;", "G1", "Landroidx/recyclerview/widget/RecyclerView$t;", "bottomReachedListener", "Lkd/Z;", "H1", "Lkotlin/properties/ReadOnlyProperty;", "G3", "()Lkd/Z;", "contentBinding", "I1", "a", "b", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nUtilityServicesFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UtilityServicesFragment.kt\ncom/fuib/android/spot/presentation/tab/services/utility_services/AbstractUtilityServicesFragment\n+ 2 BackdropFragment.kt\ncom/fuib/android/spot/presentation/common/form/BackdropFragment\n*L\n1#1,298:1\n76#2:299\n*S KotlinDebug\n*F\n+ 1 UtilityServicesFragment.kt\ncom/fuib/android/spot/presentation/tab/services/utility_services/AbstractUtilityServicesFragment\n*L\n147#1:299\n*E\n"})
/* loaded from: classes3.dex */
public abstract class AbstractUtilityServicesFragment<T extends z> extends BackdropFragment<T> {

    /* renamed from: C1, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final AbstractC18455c<String> requestPermission;

    /* renamed from: D, reason: collision with root package name and from kotlin metadata */
    public RecyclerView content;

    /* renamed from: D1, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final AbstractC18455c<Uri> takePhoto;

    /* renamed from: E, reason: collision with root package name and from kotlin metadata */
    public O rvAdapter;

    /* renamed from: E1, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public Function0<Unit> retryInitialCallBack;

    /* renamed from: F1, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public Function0<Unit> retrySearchCallBack;

    /* renamed from: G1, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final RecyclerView.t bottomReachedListener;

    /* renamed from: H, reason: collision with root package name and from kotlin metadata */
    public LiveData<C8463c<List<K>>> servicesData;

    /* renamed from: H1, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final ReadOnlyProperty contentBinding;

    /* renamed from: L, reason: collision with root package name and from kotlin metadata */
    public LinearLayoutManager contentLayoutManager;

    /* renamed from: M, reason: collision with root package name and from kotlin metadata */
    public boolean isBottomLoading;

    /* renamed from: Q, reason: collision with root package name and from kotlin metadata */
    public boolean isCentralLoading;

    /* renamed from: W, reason: collision with root package name and from kotlin metadata */
    public String searchText;

    /* renamed from: J1, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f132199J1 = {Reflection.property1(new PropertyReference1Impl(AbstractUtilityServicesFragment.class, "contentBinding", "getContentBinding()Lcom/fuib/android/spot/databinding/FragmentUtilityServicesBinding;", 0))};

    /* renamed from: V, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public C.b searchMode = C.b.INACTIVE;

    /* renamed from: X, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public Handler searchHandler = new Handler();

    /* renamed from: Y, reason: collision with root package name and from kotlin metadata */
    public AbstractUtilityServicesFragment<T>.b initialObserver = new b(new Function1() { // from class: LQ.u
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return AbstractUtilityServicesFragment.M3(this.f27991a, (List) obj);
        }
    }, new Function0() { // from class: LQ.b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AbstractUtilityServicesFragment.N3();
        }
    }, new Function1() { // from class: LQ.c
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return AbstractUtilityServicesFragment.O3(this.f27975a, (C8463c) obj);
        }
    });

    /* renamed from: Z, reason: collision with root package name and from kotlin metadata */
    public AbstractUtilityServicesFragment<T>.b bottomObserver = new b(new Function1() { // from class: LQ.d
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return AbstractUtilityServicesFragment.D3(this.f27976a, (List) obj);
        }
    }, new Function0() { // from class: LQ.e
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AbstractUtilityServicesFragment.E3(this.f27977a);
        }
    }, new Function1() { // from class: LQ.f
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return AbstractUtilityServicesFragment.F3(this.f27978a, (C8463c) obj);
        }
    });

    /* renamed from: B1, reason: collision with root package name and from kotlin metadata */
    public AbstractUtilityServicesFragment<T>.b searchObserver = new b(new Function1() { // from class: LQ.g
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return AbstractUtilityServicesFragment.c4(this.f27979a, (List) obj);
        }
    }, new Function0() { // from class: LQ.h
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AbstractUtilityServicesFragment.d4(this.f27980a);
        }
    }, new Function1() { // from class: LQ.i
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return AbstractUtilityServicesFragment.e4(this.f27981a, (C8463c) obj);
        }
    });

    /* compiled from: UtilityServicesFragment.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0004\u0018\u00002\u0016\u0012\u0012\u0012\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0018\u00010\u00020\u0001BU\u0012\u001a\u0010\u0007\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b\u0012 \u0010\n\u001a\u001c\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u000e\u001a\u00020\u00062\u0014\u0010\r\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR(\u0010\u0007\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001c\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0012R.\u0010\n\u001a\u001c\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/services/utility_services/AbstractUtilityServicesFragment$b;", "Landroidx/lifecycle/H;", "LIb/c;", "", "LLQ/K;", "Lkotlin/Function1;", "", "onShowResult", "Lkotlin/Function0;", "onHideProgress", "onError", "<init>", "(Lcom/fuib/android/spot/presentation/tab/services/utility_services/AbstractUtilityServicesFragment;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", NetworkFieldNames.VALUE, "b", "(LIb/c;)V", "a", "Lkotlin/jvm/functions/Function1;", "Lkotlin/jvm/functions/Function0;", "c", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class b implements InterfaceC14434H<C8463c<List<? extends K>>> {

        /* renamed from: a, reason: collision with root package name and from kotlin metadata */
        public final Function1<List<? extends K>, Unit> onShowResult;

        /* renamed from: b, reason: collision with root package name and from kotlin metadata */
        public final Function0<Unit> onHideProgress;

        /* renamed from: c, reason: collision with root package name and from kotlin metadata */
        public final Function1<C8463c<List<? extends K>>, Unit> onError;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Function1<? super List<? extends K>, Unit> function1, Function0<Unit> function0, Function1<? super C8463c<List<K>>, Unit> function12) {
            this.onShowResult = function1;
            this.onHideProgress = function0;
            this.onError = function12;
        }

        @Override // androidx.view.InterfaceC14434H
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(C8463c<List<K>> value) {
            Function1<List<? extends K>, Unit> function1;
            if (value == null || !value.e()) {
                return;
            }
            O o11 = AbstractUtilityServicesFragment.this.rvAdapter;
            O o12 = null;
            if (o11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvAdapter");
                o11 = null;
            }
            if (o11.getIsStubsDisplaying()) {
                O o13 = AbstractUtilityServicesFragment.this.rvAdapter;
                if (o13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rvAdapter");
                } else {
                    o12 = o13;
                }
                o12.Q();
            }
            if (value.f()) {
                Function0<Unit> function0 = this.onHideProgress;
                if (function0 != null) {
                    function0.invoke();
                }
                List<K> list = value.f22010c;
                if (list != null && (function1 = this.onShowResult) != null) {
                    function1.invoke(list);
                }
            }
            if (value.c()) {
                Function1<C8463c<List<? extends K>>, Unit> function12 = this.onError;
                if (function12 != null) {
                    function12.invoke(value);
                }
                AbstractUtilityServicesFragment.this.h1();
            }
        }
    }

    /* compiled from: UtilityServicesFragment.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/fuib/android/spot/presentation/tab/services/utility_services/AbstractUtilityServicesFragment$c", "Landroidx/recyclerview/widget/RecyclerView$t;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "dx", "dy", "", "c", "(Landroidx/recyclerview/widget/RecyclerView;II)V", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c extends RecyclerView.t {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AbstractUtilityServicesFragment<T> f132222a;

        public c(AbstractUtilityServicesFragment<T> abstractUtilityServicesFragment) {
            this.f132222a = abstractUtilityServicesFragment;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void c(RecyclerView recyclerView, int dx2, int dy2) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            O o11 = this.f132222a.rvAdapter;
            if (o11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvAdapter");
                o11 = null;
            }
            if (o11.S() && !this.f132222a.isBottomLoading && this.f132222a.P3()) {
                this.f132222a.f4(true);
                this.f132222a.Q3();
            }
        }
    }

    /* compiled from: UtilityServicesFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class d extends FunctionReferenceImpl implements Function0<Unit> {
        public d(Object obj) {
            super(0, obj, z.class, "onPayByRequisites", "onPayByRequisites()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((z) this.receiver).P();
        }
    }

    /* compiled from: UtilityServicesFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class e extends FunctionReferenceImpl implements Function0<Unit> {
        public e(Object obj) {
            super(0, obj, z.class, "requestCameraPermission", "requestCameraPermission()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((z) this.receiver).U();
        }
    }

    public AbstractUtilityServicesFragment() {
        AbstractC18455c abstractC18455cRegisterForActivityResult = registerForActivityResult(new g(), new InterfaceC18453a() { // from class: LQ.j
            @Override // g.InterfaceC18453a
            public final void a(Object obj) {
                AbstractUtilityServicesFragment.Z3(this.f27982a, (Boolean) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC18455cRegisterForActivityResult, "registerForActivityResult(...)");
        this.requestPermission = abstractC18455cRegisterForActivityResult;
        AbstractC18455c abstractC18455cRegisterForActivityResult2 = registerForActivityResult(new j(), new InterfaceC18453a() { // from class: LQ.v
            @Override // g.InterfaceC18453a
            public final void a(Object obj) {
                AbstractUtilityServicesFragment.h4(this.f27992a, (Boolean) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC18455cRegisterForActivityResult2, "registerForActivityResult(...)");
        this.takePhoto = abstractC18455cRegisterForActivityResult2;
        this.retryInitialCallBack = new Function0() { // from class: LQ.w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AbstractUtilityServicesFragment.a4(this.f27993a);
            }
        };
        this.retrySearchCallBack = new Function0() { // from class: LQ.x
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AbstractUtilityServicesFragment.b4(this.f27994a);
            }
        };
        this.bottomReachedListener = new c(this);
        this.contentBinding = l2(Reflection.getOrCreateKotlinClass(C21418Z.class));
    }

    public static final Unit D3(AbstractUtilityServicesFragment abstractUtilityServicesFragment, List items) {
        Intrinsics.checkNotNullParameter(items, "items");
        O o11 = abstractUtilityServicesFragment.rvAdapter;
        if (o11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvAdapter");
            o11 = null;
        }
        O.N(o11, items, false, false, false, null, null, null, 126, null);
        return Unit.INSTANCE;
    }

    public static final Unit E3(AbstractUtilityServicesFragment abstractUtilityServicesFragment) {
        if (abstractUtilityServicesFragment.isBottomLoading) {
            abstractUtilityServicesFragment.f4(false);
        }
        return Unit.INSTANCE;
    }

    public static final Unit F3(AbstractUtilityServicesFragment abstractUtilityServicesFragment, C8463c res) {
        Intrinsics.checkNotNullParameter(res, "res");
        if (abstractUtilityServicesFragment.isBottomLoading) {
            if (abstractUtilityServicesFragment.P3()) {
                abstractUtilityServicesFragment.Q3();
            } else {
                abstractUtilityServicesFragment.f4(false);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit H3(boolean z11) {
        return Unit.INSTANCE;
    }

    public static final Unit I3(final AbstractUtilityServicesFragment abstractUtilityServicesFragment, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        abstractUtilityServicesFragment.searchText = text;
        abstractUtilityServicesFragment.searchHandler.removeCallbacksAndMessages(null);
        if (abstractUtilityServicesFragment.searchMode == C.b.ACTIVE) {
            int length = text.length();
            abstractUtilityServicesFragment.searchHandler.postDelayed(new Runnable() { // from class: LQ.p
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractUtilityServicesFragment.J3(this.f27986a);
                }
            }, (1 > length || length >= 4) ? 500L : 1000L);
        }
        return Unit.INSTANCE;
    }

    public static final void J3(AbstractUtilityServicesFragment abstractUtilityServicesFragment) {
        abstractUtilityServicesFragment.g4(true);
        S3(abstractUtilityServicesFragment, abstractUtilityServicesFragment.searchObserver, null, 2, null);
    }

    public static final Unit K3() {
        return Unit.INSTANCE;
    }

    public static final Unit L3(AbstractUtilityServicesFragment abstractUtilityServicesFragment, C.b mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        abstractUtilityServicesFragment.searchMode = mode;
        return Unit.INSTANCE;
    }

    public static final Unit M3(AbstractUtilityServicesFragment abstractUtilityServicesFragment, List items) {
        Intrinsics.checkNotNullParameter(items, "items");
        O o11 = abstractUtilityServicesFragment.rvAdapter;
        if (o11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvAdapter");
            o11 = null;
        }
        O.N(o11, items, true, false, false, null, null, null, 124, null);
        return Unit.INSTANCE;
    }

    public static final Unit N3() {
        return Unit.INSTANCE;
    }

    public static final Unit O3(AbstractUtilityServicesFragment abstractUtilityServicesFragment, C8463c it) {
        Intrinsics.checkNotNullParameter(it, "it");
        O o11 = abstractUtilityServicesFragment.rvAdapter;
        if (o11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvAdapter");
            o11 = null;
        }
        O.N(o11, new ArrayList(), true, true, true, abstractUtilityServicesFragment.retryInitialCallBack, null, null, 96, null);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void S3(AbstractUtilityServicesFragment abstractUtilityServicesFragment, b bVar, Long l11, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadUtilityServices");
        }
        if ((i11 & 2) != 0) {
            l11 = null;
        }
        abstractUtilityServicesFragment.R3(bVar, l11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit T3(AbstractUtilityServicesFragment abstractUtilityServicesFragment, K utilityService) {
        Intrinsics.checkNotNullParameter(utilityService, "utilityService");
        ((z) abstractUtilityServicesFragment.H1()).R(utilityService);
        return Unit.INSTANCE;
    }

    public static final void U3(AbstractUtilityServicesFragment abstractUtilityServicesFragment) {
        abstractUtilityServicesFragment.q2();
    }

    public static final Unit V3(AbstractUtilityServicesFragment abstractUtilityServicesFragment, Uri it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C31378o c31378oB1 = abstractUtilityServicesFragment.b1();
        FormDescriptor formDescriptor = FormDescriptor.UTILITY_PAYMENT_SERVICES_PHOTO_TAKEN;
        UtilityServicesPhotoTakenFragment.Companion companion = UtilityServicesPhotoTakenFragment.INSTANCE;
        String simpleName = abstractUtilityServicesFragment.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        c31378oB1.j(formDescriptor, companion.a(it, simpleName, abstractUtilityServicesFragment.searchText));
        return Unit.INSTANCE;
    }

    public static final Unit W3(AbstractUtilityServicesFragment abstractUtilityServicesFragment, Uri it) {
        Intrinsics.checkNotNullParameter(it, "it");
        abstractUtilityServicesFragment.takePhoto.a(it);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit X3(AbstractUtilityServicesFragment abstractUtilityServicesFragment, Unit it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (w.b(abstractUtilityServicesFragment, "android.permission.CAMERA")) {
            ((z) abstractUtilityServicesFragment.H1()).X();
        } else if (abstractUtilityServicesFragment.shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
            abstractUtilityServicesFragment.b1().i(FormDescriptor.UTILITY_PAYMENT_SERVICES_CAMERA_PERMISSION_RATIONALE);
        } else {
            abstractUtilityServicesFragment.requestPermission.a("android.permission.CAMERA");
        }
        return Unit.INSTANCE;
    }

    public static final Unit Y3(AbstractUtilityServicesFragment abstractUtilityServicesFragment, Unit it) {
        Intrinsics.checkNotNullParameter(it, "it");
        abstractUtilityServicesFragment.b1().f(new FeatureIbanPayment.Input.Default(null, null, null, 7, null));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void Z3(AbstractUtilityServicesFragment abstractUtilityServicesFragment, Boolean it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.booleanValue()) {
            ((z) abstractUtilityServicesFragment.H1()).X();
        } else {
            if (abstractUtilityServicesFragment.shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
                return;
            }
            abstractUtilityServicesFragment.b1().i(FormDescriptor.UTILITY_PAYMENT_SERVICES_CAMERA_PERMISSION_RATIONALE);
        }
    }

    public static final Unit a4(AbstractUtilityServicesFragment abstractUtilityServicesFragment) {
        S3(abstractUtilityServicesFragment, abstractUtilityServicesFragment.initialObserver, null, 2, null);
        return Unit.INSTANCE;
    }

    public static final Unit b4(AbstractUtilityServicesFragment abstractUtilityServicesFragment) {
        S3(abstractUtilityServicesFragment, abstractUtilityServicesFragment.searchObserver, null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit c4(AbstractUtilityServicesFragment abstractUtilityServicesFragment, List items) {
        Intrinsics.checkNotNullParameter(items, "items");
        if (items.isEmpty()) {
            ((z) abstractUtilityServicesFragment.H1()).Q();
        }
        O o11 = abstractUtilityServicesFragment.rvAdapter;
        if (o11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvAdapter");
            o11 = null;
        }
        O.N(o11, items, true, false, false, null, new d(abstractUtilityServicesFragment.H1()), new e(abstractUtilityServicesFragment.H1()), 28, null);
        return Unit.INSTANCE;
    }

    public static final Unit d4(AbstractUtilityServicesFragment abstractUtilityServicesFragment) {
        if (abstractUtilityServicesFragment.isCentralLoading) {
            abstractUtilityServicesFragment.g4(false);
        }
        return Unit.INSTANCE;
    }

    public static final Unit e4(AbstractUtilityServicesFragment abstractUtilityServicesFragment, C8463c it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (abstractUtilityServicesFragment.isCentralLoading) {
            abstractUtilityServicesFragment.g4(false);
        }
        O o11 = abstractUtilityServicesFragment.rvAdapter;
        if (o11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvAdapter");
            o11 = null;
        }
        O.N(o11, new ArrayList(), true, false, true, abstractUtilityServicesFragment.retrySearchCallBack, null, null, 100, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void h4(AbstractUtilityServicesFragment abstractUtilityServicesFragment, Boolean it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.booleanValue()) {
            ((z) abstractUtilityServicesFragment.H1()).T();
        }
    }

    @NotNull
    public C21418Z G3() {
        return (C21418Z) this.contentBinding.getValue(this, f132199J1[0]);
    }

    @Override // com.fuib.android.spot.presentation.common.form.PrimaryForm, com.fuib.android.spot.presentation.common.fragment.AbstractForm
    public void M1() {
        super.M1();
        G3().f159778d.o(this.bottomReachedListener);
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    public void O1() {
        G3().f159778d.o1(this.bottomReachedListener);
        this.searchHandler.removeCallbacksAndMessages(null);
        super.O1();
    }

    public final boolean P3() {
        O o11 = this.rvAdapter;
        LinearLayoutManager linearLayoutManager = null;
        if (o11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvAdapter");
            o11 = null;
        }
        int iH2 = o11.h();
        LinearLayoutManager linearLayoutManager2 = this.contentLayoutManager;
        if (linearLayoutManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentLayoutManager");
        } else {
            linearLayoutManager = linearLayoutManager2;
        }
        return iH2 == linearLayoutManager.p2() + 1;
    }

    public final void Q3() {
        AbstractUtilityServicesFragment<T>.b bVar = this.bottomObserver;
        O o11 = this.rvAdapter;
        if (o11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvAdapter");
            o11 = null;
        }
        R3(bVar, Long.valueOf(o11.h()));
    }

    public final void R3(AbstractUtilityServicesFragment<T>.b observer, Long offset) {
        if (observer == null) {
            return;
        }
        LiveData<C8463c<List<K>>> liveData = null;
        String str = this.searchMode == C.b.ACTIVE ? this.searchText : null;
        LiveData<C8463c<List<K>>> liveData2 = this.servicesData;
        if (liveData2 != null) {
            if (liveData2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("servicesData");
                liveData2 = null;
            }
            liveData2.removeObservers(D1());
        }
        LiveData<C8463c<List<K>>> liveDataF = H1().F(offset, str);
        this.servicesData = liveDataF;
        if (liveDataF == null) {
            Intrinsics.throwUninitializedPropertyAccessException("servicesData");
        } else {
            liveData = liveDataF;
        }
        liveData.observe(D1(), observer);
    }

    public final void f4(boolean visible) {
        this.isBottomLoading = visible;
        G3().f159776b.setVisibility(visible ? 0 : 4);
    }

    public final void g4(boolean visible) {
        this.isCentralLoading = visible;
        G3().f159777c.setVisibility(visible ? 0 : 4);
        G3().f159778d.setVisibility(visible ? 4 : 0);
    }

    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment, com.fuib.android.spot.presentation.common.fragment.AbstractForm, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.contentLayoutManager = new LinearLayoutManager(getContext());
        RecyclerView recyclerView = (RecyclerView) view.findViewById(q0.rv_utility_services);
        this.content = recyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException(RemoteMessageConst.Notification.CONTENT);
            recyclerView = null;
        }
        LinearLayoutManager linearLayoutManager = this.contentLayoutManager;
        if (linearLayoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentLayoutManager");
            linearLayoutManager = null;
        }
        recyclerView.setLayoutManager(linearLayoutManager);
        RecyclerView recyclerView2 = this.content;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(RemoteMessageConst.Notification.CONTENT);
            recyclerView2 = null;
        }
        recyclerView2.setOverScrollMode(0);
        this.rvAdapter = new O(new Function1() { // from class: LQ.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractUtilityServicesFragment.T3(this.f27974a, (K) obj);
            }
        });
        RecyclerView recyclerView3 = this.content;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(RemoteMessageConst.Notification.CONTENT);
            recyclerView3 = null;
        }
        O o11 = this.rvAdapter;
        if (o11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvAdapter");
            o11 = null;
        }
        recyclerView3.setAdapter(o11);
        O o12 = this.rvAdapter;
        if (o12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvAdapter");
            o12 = null;
        }
        o12.X();
        view.post(new Runnable() { // from class: LQ.l
            @Override // java.lang.Runnable
            public final void run() {
                AbstractUtilityServicesFragment.U3(this.f27983a);
            }
        });
        H1().M().observe(D1(), new t(new Function1() { // from class: LQ.q
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractUtilityServicesFragment.V3(this.f27987a, (Uri) obj);
            }
        }));
        H1().O().observe(D1(), new t(new Function1() { // from class: LQ.r
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractUtilityServicesFragment.W3(this.f27988a, (Uri) obj);
            }
        }));
        H1().N().observe(D1(), new t(new Function1() { // from class: LQ.s
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractUtilityServicesFragment.X3(this.f27989a, (Unit) obj);
            }
        }));
        H1().K().b(D1(), new t<>(new Function1() { // from class: LQ.t
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractUtilityServicesFragment.Y3(this.f27990a, (Unit) obj);
            }
        }));
        S3(this, this.initialObserver, null, 2, null);
    }

    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment
    public C.a z2() {
        C.a aVar = new C.a();
        aVar.h(new Function1() { // from class: LQ.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractUtilityServicesFragment.H3(((Boolean) obj).booleanValue());
            }
        });
        aVar.k(new Function1() { // from class: LQ.m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractUtilityServicesFragment.I3(this.f27984a, (String) obj);
            }
        });
        aVar.g(new Function0() { // from class: LQ.n
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AbstractUtilityServicesFragment.K3();
            }
        });
        aVar.j(new Function1() { // from class: LQ.o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractUtilityServicesFragment.L3(this.f27985a, (C.b) obj);
            }
        });
        String string = getString(u0._54_services_search_by_name);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        aVar.i(string);
        return aVar;
    }
}