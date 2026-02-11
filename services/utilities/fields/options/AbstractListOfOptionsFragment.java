package com.fuib.android.spot.presentation.tab.services.utilities.fields.options;

import IQ.AbstractC8457a;
import IQ.Option;
import IQ.o;
import IQ.t;
import IQ.x;
import Ib.C8463c;
import N7.q0;
import N7.u0;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.InterfaceC14434H;
import cY.C15535h;
import com.fuib.android.spot.data.api.services.utility_payment.mapper.NetworkFieldNames;
import com.fuib.android.spot.presentation.common.form.BackdropFragment;
import com.fuib.android.spot.presentation.common.util.C;
import com.fuib.android.spot.presentation.tab.services.utilities.fields.options.AbstractListOfOptionsFragment;
import java.util.List;
import kd.C21397D;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: AbstractListOfOptionsFragment.kt */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000 P*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001QB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J;\u0010\r\u001a\u0006\u0012\u0002\b\u00030\f2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b0\u0006H$¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0005J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010\"\u001a\u00020\b2\b\u0010!\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\bH\u0002¢\u0006\u0004\b$\u0010\u0005R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010+\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u001a\u0010.\u001a\u0006\u0012\u0002\b\u00030\f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00106\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00109\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u001b\u0010>\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u001d\u0010A\u001a\u0004\u0018\u00010\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u0010;\u001a\u0004\b@\u0010=R\u001b\u0010E\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bB\u0010;\u001a\u0004\bC\u0010DR\u001b\u0010K\u001a\u00020F8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\u0014\u0010O\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010N¨\u0006R"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/services/utilities/fields/options/AbstractListOfOptionsFragment;", "LIQ/o;", "VM", "Lcom/fuib/android/spot/presentation/common/form/BackdropFragment;", "<init>", "()V", "Lkotlin/Function1;", "LIQ/v;", "", "onItemClicked", "", "onDataSetChangedIsEmpty", "LIQ/a;", "q3", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)LIQ/a;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "Lcom/fuib/android/spot/presentation/common/util/C$a;", "z2", "()Lcom/fuib/android/spot/presentation/common/util/C$a;", "", "text", "x3", "(Ljava/lang/String;)V", "Lcom/fuib/android/spot/presentation/common/util/C$b;", "mode", "w3", "(Lcom/fuib/android/spot/presentation/common/util/C$b;)V", "v", "v3", "(Landroid/view/View;)V", "o3", "LIQ/t;", "D", "LIQ/t;", "listPaginationDelegate", "E", "Lcom/fuib/android/spot/presentation/common/util/C$b;", "searchMode", "H", "LIQ/a;", "optionsAdapter", "Landroidx/recyclerview/widget/LinearLayoutManager;", "L", "Landroidx/recyclerview/widget/LinearLayoutManager;", "listLayoutManager", "Landroid/os/Handler;", "M", "Landroid/os/Handler;", "textChangedHandler", "Q", "Ljava/lang/String;", "filter", "V", "Lkotlin/Lazy;", "r3", "()Ljava/lang/String;", "targetId", "W", "s3", "userPrompt", "X", "t3", "()Z", "isSearchBased", "Lkd/D;", "Y", "Lkotlin/properties/ReadOnlyProperty;", "p3", "()Lkd/D;", "contentBinding", "Ljava/lang/Runnable;", "Z", "Ljava/lang/Runnable;", "onSearchUpdated", "B1", "a", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAbstractListOfOptionsFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractListOfOptionsFragment.kt\ncom/fuib/android/spot/presentation/tab/services/utilities/fields/options/AbstractListOfOptionsFragment\n+ 2 BackdropFragment.kt\ncom/fuib/android/spot/presentation/common/form/BackdropFragment\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,310:1\n76#2:311\n1#3:312\n*S KotlinDebug\n*F\n+ 1 AbstractListOfOptionsFragment.kt\ncom/fuib/android/spot/presentation/tab/services/utilities/fields/options/AbstractListOfOptionsFragment\n*L\n39#1:311\n*E\n"})
/* loaded from: classes3.dex */
public abstract class AbstractListOfOptionsFragment<VM extends o> extends BackdropFragment<VM> {

    /* renamed from: D, reason: collision with root package name and from kotlin metadata */
    public t listPaginationDelegate;

    /* renamed from: H, reason: collision with root package name and from kotlin metadata */
    public AbstractC8457a<?> optionsAdapter;

    /* renamed from: L, reason: collision with root package name and from kotlin metadata */
    public LinearLayoutManager listLayoutManager;

    /* renamed from: C1, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f132176C1 = {Reflection.property1(new PropertyReference1Impl(AbstractListOfOptionsFragment.class, "contentBinding", "getContentBinding()Lcom/fuib/android/spot/databinding/FragmentListOfOptionsBinding;", 0))};

    /* renamed from: B1, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: E, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public C.b searchMode = C.b.INACTIVE;

    /* renamed from: M, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final Handler textChangedHandler = new Handler(Looper.getMainLooper());

    /* renamed from: Q, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public String filter = "";

    /* renamed from: V, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final Lazy targetId = LazyKt.lazy(new Function0() { // from class: IQ.m
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AbstractListOfOptionsFragment.I3(this.f21887a);
        }
    });

    /* renamed from: W, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final Lazy userPrompt = LazyKt.lazy(new Function0() { // from class: IQ.n
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AbstractListOfOptionsFragment.J3(this.f21888a);
        }
    });

    /* renamed from: X, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final Lazy isSearchBased = LazyKt.lazy(new Function0() { // from class: IQ.c
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(AbstractListOfOptionsFragment.u3(this.f21876a));
        }
    });

    /* renamed from: Y, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final ReadOnlyProperty contentBinding = l2(Reflection.getOrCreateKotlinClass(C21397D.class));

    /* renamed from: Z, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final Runnable onSearchUpdated = new Runnable() { // from class: IQ.d
        @Override // java.lang.Runnable
        public final void run() {
            AbstractListOfOptionsFragment.y3(this.f21877a);
        }
    };

    /* compiled from: AbstractListOfOptionsFragment.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/services/utilities/fields/options/AbstractListOfOptionsFragment$a;", "", "<init>", "()V", "", NetworkFieldNames.ALIAS, NetworkFieldNames.NAME, "", "isShowSearchAtStart", "Landroid/os/Bundle;", "a", "(Ljava/lang/String;Ljava/lang/String;Z)Landroid/os/Bundle;", "ARG_TARGET_ID", "Ljava/lang/String;", "ARG_SHOW_SEARCH_AT_THE_START", "ARG_PROMPT_VALUE", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* renamed from: com.fuib.android.spot.presentation.tab.services.utilities.fields.options.AbstractListOfOptionsFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Bundle b(Companion companion, String str, String str2, boolean z11, int i11, Object obj) {
            if ((i11 & 4) != 0) {
                z11 = false;
            }
            return companion.a(str, str2, z11);
        }

        @NotNull
        public final Bundle a(@NotNull String alias, String name, boolean isShowSearchAtStart) {
            Intrinsics.checkNotNullParameter(alias, "alias");
            Bundle bundle = new Bundle();
            bundle.putString("list of options fragment target id", alias);
            if (name == null) {
                name = "";
            }
            bundle.putString("list of options fragment prompt", name);
            bundle.putBoolean("list of options fragment show search when the ball is started rolling", isShowSearchAtStart);
            return bundle;
        }

        public Companion() {
        }
    }

    /* compiled from: AbstractListOfOptionsFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<String, Unit> {
        public b(Object obj) {
            super(1, obj, AbstractListOfOptionsFragment.class, "onSearchTextChanged", "onSearchTextChanged(Ljava/lang/String;)V", 0);
        }

        public final void a(String p02) {
            Intrinsics.checkNotNullParameter(p02, "p0");
            ((AbstractListOfOptionsFragment) this.receiver).x3(p02);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            a(str);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: AbstractListOfOptionsFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class c extends FunctionReferenceImpl implements Function1<C.b, Unit> {
        public c(Object obj) {
            super(1, obj, AbstractListOfOptionsFragment.class, "onSearchModeChanged", "onSearchModeChanged(Lcom/fuib/android/spot/presentation/common/util/SearchConfiguration$SearchMode;)V", 0);
        }

        public final void a(C.b p02) {
            Intrinsics.checkNotNullParameter(p02, "p0");
            ((AbstractListOfOptionsFragment) this.receiver).w3(p02);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C.b bVar) {
            a(bVar);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: AbstractListOfOptionsFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class d implements InterfaceC14434H, FunctionAdapter {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function1 f132188a;

        public d(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.f132188a = function;
        }

        @Override // androidx.view.InterfaceC14434H
        public final /* synthetic */ void a(Object obj) {
            this.f132188a.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof InterfaceC14434H) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.f132188a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    public static final boolean A3(AbstractListOfOptionsFragment abstractListOfOptionsFragment) {
        return abstractListOfOptionsFragment.textChangedHandler.hasMessages(0);
    }

    public static final Unit B3(AbstractListOfOptionsFragment abstractListOfOptionsFragment, int i11) {
        abstractListOfOptionsFragment.o3();
        return Unit.INSTANCE;
    }

    public static final Unit C3(final AbstractListOfOptionsFragment abstractListOfOptionsFragment, C8463c c8463c) {
        List listEmptyList = (List) c8463c.f22010c;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        boolean zIsEmpty = listEmptyList.isEmpty();
        if (c8463c.f() && zIsEmpty && StringsKt.isBlank(abstractListOfOptionsFragment.filter)) {
            abstractListOfOptionsFragment.p3().f159389e.setVisibility(4);
            D3(abstractListOfOptionsFragment, listEmptyList);
            abstractListOfOptionsFragment.p3().f159387c.setVisibility(0);
            abstractListOfOptionsFragment.p3().f159390f.setVisibility(4);
            abstractListOfOptionsFragment.p3().f159391g.setVisibility(4);
            abstractListOfOptionsFragment.p3().f159386b.setVisibility(4);
            abstractListOfOptionsFragment.p3().f159386b.setOnClickListener(null);
        } else if (c8463c.f() && zIsEmpty && !StringsKt.isBlank(abstractListOfOptionsFragment.filter)) {
            abstractListOfOptionsFragment.p3().f159389e.setVisibility(4);
            D3(abstractListOfOptionsFragment, listEmptyList);
            abstractListOfOptionsFragment.p3().f159387c.setVisibility(0);
            abstractListOfOptionsFragment.p3().f159390f.setVisibility(4);
            abstractListOfOptionsFragment.p3().f159391g.setVisibility(4);
            abstractListOfOptionsFragment.p3().f159386b.setVisibility(4);
            abstractListOfOptionsFragment.p3().f159386b.setOnClickListener(null);
        } else if (c8463c.f() && !zIsEmpty) {
            abstractListOfOptionsFragment.p3().f159389e.setVisibility(0);
            D3(abstractListOfOptionsFragment, listEmptyList);
            abstractListOfOptionsFragment.p3().f159387c.setVisibility(4);
            abstractListOfOptionsFragment.p3().f159390f.setVisibility(4);
            abstractListOfOptionsFragment.p3().f159391g.setVisibility(4);
            abstractListOfOptionsFragment.p3().f159386b.setVisibility(4);
            abstractListOfOptionsFragment.p3().f159386b.setOnClickListener(null);
        } else if (c8463c.d() && !zIsEmpty) {
            abstractListOfOptionsFragment.p3().f159389e.setVisibility(0);
            D3(abstractListOfOptionsFragment, listEmptyList);
            abstractListOfOptionsFragment.p3().f159387c.setVisibility(4);
            abstractListOfOptionsFragment.p3().f159390f.setVisibility(0);
            abstractListOfOptionsFragment.p3().f159391g.setVisibility(4);
            abstractListOfOptionsFragment.p3().f159386b.setVisibility(4);
            abstractListOfOptionsFragment.p3().f159386b.setOnClickListener(null);
        } else if (c8463c.d() && zIsEmpty) {
            abstractListOfOptionsFragment.p3().f159389e.setVisibility(4);
            D3(abstractListOfOptionsFragment, listEmptyList);
            abstractListOfOptionsFragment.p3().f159387c.setVisibility(4);
            abstractListOfOptionsFragment.p3().f159390f.setVisibility(4);
            abstractListOfOptionsFragment.p3().f159391g.setVisibility(0);
            abstractListOfOptionsFragment.p3().f159386b.setVisibility(4);
            abstractListOfOptionsFragment.p3().f159386b.setOnClickListener(null);
        } else if (c8463c.c() && zIsEmpty) {
            abstractListOfOptionsFragment.p3().f159389e.setVisibility(4);
            D3(abstractListOfOptionsFragment, listEmptyList);
            abstractListOfOptionsFragment.p3().f159387c.setVisibility(0);
            abstractListOfOptionsFragment.p3().f159390f.setVisibility(4);
            abstractListOfOptionsFragment.p3().f159391g.setVisibility(4);
            abstractListOfOptionsFragment.p3().f159386b.setVisibility(0);
            abstractListOfOptionsFragment.p3().f159386b.setOnClickListener(new View.OnClickListener() { // from class: IQ.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f21878a.v3(view);
                }
            });
            abstractListOfOptionsFragment.s1(c8463c.f22009b);
        } else if (c8463c.c() && !zIsEmpty) {
            abstractListOfOptionsFragment.p3().f159389e.setVisibility(0);
            D3(abstractListOfOptionsFragment, listEmptyList);
            abstractListOfOptionsFragment.p3().f159387c.setVisibility(0);
            abstractListOfOptionsFragment.p3().f159390f.setVisibility(4);
            abstractListOfOptionsFragment.p3().f159391g.setVisibility(4);
            abstractListOfOptionsFragment.p3().f159386b.setVisibility(0);
            abstractListOfOptionsFragment.p3().f159386b.setOnClickListener(null);
            abstractListOfOptionsFragment.s1(c8463c.f22009b);
        }
        return Unit.INSTANCE;
    }

    public static final <VM extends o> void D3(AbstractListOfOptionsFragment<VM> abstractListOfOptionsFragment, List<Option> list) {
        AbstractC8457a<?> abstractC8457a = abstractListOfOptionsFragment.optionsAdapter;
        if (abstractC8457a == null) {
            Intrinsics.throwUninitializedPropertyAccessException("optionsAdapter");
            abstractC8457a = null;
        }
        abstractC8457a.P(list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit E3(AbstractListOfOptionsFragment abstractListOfOptionsFragment, Option it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((o) abstractListOfOptionsFragment.H1()).E(abstractListOfOptionsFragment.r3()).f(it);
        abstractListOfOptionsFragment.textChangedHandler.removeCallbacksAndMessages(null);
        abstractListOfOptionsFragment.k2();
        FragmentActivity activity = abstractListOfOptionsFragment.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
        return Unit.INSTANCE;
    }

    public static final Unit F3(View view, AbstractListOfOptionsFragment abstractListOfOptionsFragment, boolean z11) {
        ((Group) view.findViewById(q0.group_no_items)).setVisibility((!z11 || abstractListOfOptionsFragment.t3()) ? 8 : 0);
        return Unit.INSTANCE;
    }

    public static final int G3(AbstractListOfOptionsFragment abstractListOfOptionsFragment) {
        LinearLayoutManager linearLayoutManager = abstractListOfOptionsFragment.listLayoutManager;
        if (linearLayoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listLayoutManager");
            linearLayoutManager = null;
        }
        return linearLayoutManager.p2();
    }

    public static final int H3(AbstractListOfOptionsFragment abstractListOfOptionsFragment) {
        AbstractC8457a<?> abstractC8457a = abstractListOfOptionsFragment.optionsAdapter;
        if (abstractC8457a == null) {
            Intrinsics.throwUninitializedPropertyAccessException("optionsAdapter");
            abstractC8457a = null;
        }
        return abstractC8457a.h();
    }

    public static final String I3(AbstractListOfOptionsFragment abstractListOfOptionsFragment) {
        String string;
        Bundle arguments = abstractListOfOptionsFragment.getArguments();
        if (arguments == null || (string = arguments.getString("list of options fragment target id")) == null) {
            throw new IllegalArgumentException("Argument target id is required");
        }
        return string;
    }

    public static final String J3(AbstractListOfOptionsFragment abstractListOfOptionsFragment) {
        Bundle arguments = abstractListOfOptionsFragment.getArguments();
        if (arguments != null) {
            return arguments.getString("list of options fragment prompt");
        }
        return null;
    }

    public static final boolean u3(AbstractListOfOptionsFragment abstractListOfOptionsFragment) {
        Bundle arguments = abstractListOfOptionsFragment.getArguments();
        if (arguments != null) {
            return arguments.getBoolean("list of options fragment show search when the ball is started rolling");
        }
        return false;
    }

    public static final void y3(AbstractListOfOptionsFragment abstractListOfOptionsFragment) {
        AbstractC8457a<?> abstractC8457a = abstractListOfOptionsFragment.optionsAdapter;
        if (abstractC8457a == null) {
            Intrinsics.throwUninitializedPropertyAccessException("optionsAdapter");
            abstractC8457a = null;
        }
        abstractC8457a.L();
        abstractListOfOptionsFragment.o3();
    }

    public static final boolean z3(AbstractListOfOptionsFragment abstractListOfOptionsFragment) {
        return (abstractListOfOptionsFragment.C2() && abstractListOfOptionsFragment.t3()) || !abstractListOfOptionsFragment.t3();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void o3() {
        x xVarE = ((o) H1()).E(r3());
        AbstractC8457a<?> abstractC8457a = this.optionsAdapter;
        if (abstractC8457a == null) {
            Intrinsics.throwUninitializedPropertyAccessException("optionsAdapter");
            abstractC8457a = null;
        }
        xVarE.d(abstractC8457a.M(), this.filter);
    }

    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onDestroyView() {
        t tVar = this.listPaginationDelegate;
        if (tVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listPaginationDelegate");
            tVar = null;
        }
        RecyclerView optionsList = p3().f159389e;
        Intrinsics.checkNotNullExpressionValue(optionsList, "optionsList");
        tVar.d(optionsList);
        this.textChangedHandler.removeCallbacksAndMessages(null);
        super.onDestroyView();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment, com.fuib.android.spot.presentation.common.fragment.AbstractForm, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull final View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Context context = getContext();
        AbstractC8457a<?> abstractC8457a = null;
        if (context != null) {
            String string = context.getString(C15535h._85_fields_select_amount_value);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            R2(string);
            TextView textView = p3().f159393i;
            String strS3 = s3();
            if (strS3 != null) {
                if (StringsKt.isBlank(strS3)) {
                    strS3 = null;
                }
                if (strS3 != null) {
                    string = strS3;
                }
            }
            textView.setText(string);
        }
        this.optionsAdapter = q3(new Function1() { // from class: IQ.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractListOfOptionsFragment.E3(this.f21875a, (Option) obj);
            }
        }, new Function1() { // from class: IQ.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractListOfOptionsFragment.F3(view, this, ((Boolean) obj).booleanValue());
            }
        });
        this.listLayoutManager = new LinearLayoutManager(getContext());
        RecyclerView recyclerView = p3().f159389e;
        LinearLayoutManager linearLayoutManager = this.listLayoutManager;
        if (linearLayoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listLayoutManager");
            linearLayoutManager = null;
        }
        recyclerView.setLayoutManager(linearLayoutManager);
        AbstractC8457a<?> abstractC8457a2 = this.optionsAdapter;
        if (abstractC8457a2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("optionsAdapter");
        } else {
            abstractC8457a = abstractC8457a2;
        }
        recyclerView.setAdapter(abstractC8457a);
        t tVar = new t(new Function0() { // from class: IQ.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(AbstractListOfOptionsFragment.G3(this.f21881a));
            }
        }, new Function0() { // from class: IQ.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(AbstractListOfOptionsFragment.H3(this.f21882a));
            }
        }, new Function0() { // from class: IQ.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(AbstractListOfOptionsFragment.z3(this.f21883a));
            }
        }, new Function0() { // from class: IQ.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(AbstractListOfOptionsFragment.A3(this.f21884a));
            }
        }, new Function1() { // from class: IQ.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractListOfOptionsFragment.B3(this.f21885a, ((Integer) obj).intValue());
            }
        });
        this.listPaginationDelegate = tVar;
        RecyclerView optionsList = p3().f159389e;
        Intrinsics.checkNotNullExpressionValue(optionsList, "optionsList");
        tVar.f(optionsList);
        if (t3()) {
            q2();
            o3();
        }
        ((o) H1()).E(r3()).c().observe(D1(), new d(new Function1() { // from class: IQ.l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractListOfOptionsFragment.C3(this.f21886a, (C8463c) obj);
            }
        }));
    }

    @NotNull
    public C21397D p3() {
        return (C21397D) this.contentBinding.getValue(this, f132176C1[0]);
    }

    @NotNull
    public abstract AbstractC8457a<?> q3(@NotNull Function1<? super Option, Unit> onItemClicked, @NotNull Function1<? super Boolean, Unit> onDataSetChangedIsEmpty);

    public final String r3() {
        return (String) this.targetId.getValue();
    }

    public final String s3() {
        return (String) this.userPrompt.getValue();
    }

    public final boolean t3() {
        return ((Boolean) this.isSearchBased.getValue()).booleanValue();
    }

    public final void v3(View v11) {
        o3();
    }

    public final void w3(C.b mode) {
        this.searchMode = mode;
        if (mode == C.b.ACTIVE && t3()) {
            p3().f159389e.setVisibility(8);
            this.filter = "";
        } else if (mode == C.b.INACTIVE) {
            AbstractC8457a<?> abstractC8457a = this.optionsAdapter;
            if (abstractC8457a == null) {
                Intrinsics.throwUninitializedPropertyAccessException("optionsAdapter");
                abstractC8457a = null;
            }
            abstractC8457a.K("");
            p3().f159389e.setVisibility(0);
            this.textChangedHandler.removeCallbacksAndMessages(null);
            this.filter = "";
        }
    }

    public final void x3(String text) {
        this.filter = text;
        AbstractC8457a<?> abstractC8457a = this.optionsAdapter;
        AbstractC8457a<?> abstractC8457a2 = null;
        if (abstractC8457a == null) {
            Intrinsics.throwUninitializedPropertyAccessException("optionsAdapter");
            abstractC8457a = null;
        }
        abstractC8457a.K(this.filter);
        if (this.searchMode == C.b.INACTIVE) {
            return;
        }
        if (text.length() == 0 && t3()) {
            p3().f159389e.setVisibility(8);
            p3().f159387c.setVisibility(8);
            AbstractC8457a<?> abstractC8457a3 = this.optionsAdapter;
            if (abstractC8457a3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("optionsAdapter");
            } else {
                abstractC8457a2 = abstractC8457a3;
            }
            abstractC8457a2.L();
            o3();
            return;
        }
        if (text.length() == 0 && !t3()) {
            p3().f159389e.setVisibility(0);
            p3().f159387c.setVisibility(8);
        } else if (t3()) {
            p3().f159389e.setVisibility(0);
            p3().f159387c.setVisibility(8);
            this.textChangedHandler.removeCallbacksAndMessages(null);
            this.textChangedHandler.postDelayed(this.onSearchUpdated, 300L);
        }
    }

    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment
    public C.a z2() {
        C.a aVar = new C.a();
        aVar.k(new b(this));
        aVar.j(new c(this));
        String string = getString(u0._67_fields_combobox_search_placeholder);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        aVar.i(string);
        return aVar;
    }
}