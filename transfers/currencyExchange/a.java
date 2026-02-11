package com.fuib.android.spot.presentation.tab.transfers.currencyExchange;

import Ka.AbstractC8903g;
import PQ.CurrencyPresentationWrapper;
import PQ.J;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import cY.C15536i;
import com.fuib.android.spot.data.api.services.utility_payment.mapper.NetworkFieldNames;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import kb.C21390a;
import kd.C21439k;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: CurrencySelectBottomSheetFragment.kt */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u0000 -2\u00020\u0001:\u0001.B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0003R\u001b\u0010\u0019\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R(\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R4\u0010,\u001a\u0014\u0012\b\u0012\u00060$j\u0002`%\u0012\u0004\u0012\u00020\u0006\u0018\u00010#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+¨\u0006/"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/transfers/currencyExchange/a;", "Lcom/google/android/material/bottomsheet/b;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onPause", "Lkd/k;", "r", "LKa/g;", "p1", "()Lkd/k;", "binding", "", "LPQ/G;", "s", "Ljava/util/List;", "q1", "()Ljava/util/List;", "u1", "(Ljava/util/List;)V", NetworkFieldNames.COUNTER_ITEM_VALUES, "Lkotlin/Function1;", "Lkb/a;", "Lcom/fuib/android/spot/data/vo/Currency;", "t", "Lkotlin/jvm/functions/Function1;", "getOnSelectedListener", "()Lkotlin/jvm/functions/Function1;", "t1", "(Lkotlin/jvm/functions/Function1;)V", "onSelectedListener", "u", "a", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCurrencySelectBottomSheetFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CurrencySelectBottomSheetFragment.kt\ncom/fuib/android/spot/presentation/tab/transfers/currencyExchange/CurrencySelectBottomSheetFragment\n+ 2 FragmentViewBindingDelegate.kt\ncom/fuib/android/spot/feature_core/FragmentViewBindingDelegateKt\n+ 3 ViewLifecycleDelegateProvider.kt\ncom/fuib/android/spot/common_android/ext/ViewLifecycleDelegateProviderKt\n+ 4 ViewLifecycleDelegateProvider.kt\ncom/fuib/android/spot/common_android/ext/LifecycleDelegate\n*L\n1#1,61:1\n23#2:62\n26#2:66\n28#3,3:63\n64#4:67\n*S KotlinDebug\n*F\n+ 1 CurrencySelectBottomSheetFragment.kt\ncom/fuib/android/spot/presentation/tab/transfers/currencyExchange/CurrencySelectBottomSheetFragment\n*L\n17#1:62\n17#1:66\n17#1:63,3\n17#1:67\n*E\n"})
/* loaded from: classes3.dex */
public final class a extends com.google.android.material.bottomsheet.b {

    /* renamed from: u, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: r, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final AbstractC8903g binding = new b(this, this);

    /* renamed from: s, reason: collision with root package name and from kotlin metadata */
    public List<CurrencyPresentationWrapper> values;

    /* renamed from: t, reason: collision with root package name and from kotlin metadata */
    public Function1<? super C21390a, Unit> onSelectedListener;

    /* compiled from: CurrencySelectBottomSheetFragment.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/transfers/currencyExchange/a$a;", "", "<init>", "()V", "", "LPQ/G;", NetworkFieldNames.COUNTER_ITEM_VALUES, "Lcom/fuib/android/spot/presentation/tab/transfers/currencyExchange/a;", "a", "(Ljava/util/List;)Lcom/fuib/android/spot/presentation/tab/transfers/currencyExchange/a;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* renamed from: com.fuib.android.spot.presentation.tab.transfers.currencyExchange.a$a, reason: collision with other inner class name and from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final a a(@NotNull List<CurrencyPresentationWrapper> values) {
            Intrinsics.checkNotNullParameter(values, "values");
            a aVar = new a();
            aVar.u1(values);
            return aVar;
        }

        public Companion() {
        }
    }

    /* compiled from: ViewLifecycleDelegateProvider.kt */
    @Metadata(d1 = {"\u0000\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u000f\u0010\u0002\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"com/fuib/android/spot/common_android/ext/ViewLifecycleDelegateProviderKt$bindToViewLifecycle$1", "LKa/g;", "b", "()Ljava/lang/Object;", "common_android_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewLifecycleDelegateProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewLifecycleDelegateProvider.kt\ncom/fuib/android/spot/common_android/ext/ViewLifecycleDelegateProviderKt$bindToViewLifecycle$1\n+ 2 FragmentViewBindingDelegate.kt\ncom/fuib/android/spot/feature_core/FragmentViewBindingDelegateKt\n*L\n1#1,29:1\n24#2,2:30\n*E\n"})
    public static final class b extends AbstractC8903g<C21439k> {

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Fragment f132264c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Fragment fragment, Fragment fragment2) {
            super(fragment);
            this.f132264c = fragment2;
        }

        @Override // Ka.AbstractC8903g
        public C21439k b() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            Object objInvoke = C21439k.class.getMethod("inflate", LayoutInflater.class).invoke(null, this.f132264c.getLayoutInflater());
            if (objInvoke != null) {
                return (C21439k) objInvoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.fuib.android.spot.databinding.FragmentCurrencySelectBinding");
        }
    }

    public static final Unit r1(a aVar, C21390a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Function1<? super C21390a, Unit> function1 = aVar.onSelectedListener;
        if (function1 != null) {
            function1.invoke(it);
        }
        aVar.S0();
        return Unit.INSTANCE;
    }

    public static final void s1(a aVar, View view) {
        aVar.S0();
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC14414m, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        f1(0, C15536i.BottomSheetDialogTheme);
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        LinearLayout linearLayoutA = p1().a();
        Intrinsics.checkNotNullExpressionValue(linearLayoutA, "getRoot(...)");
        return linearLayoutA;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        S0();
        super.onPause();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        J j11 = new J(new Function1() { // from class: PQ.K
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return com.fuib.android.spot.presentation.tab.transfers.currencyExchange.a.r1(this.f44168a, (C21390a) obj);
            }
        });
        p1().f160034c.setOnClickListener(new View.OnClickListener() { // from class: PQ.L
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                com.fuib.android.spot.presentation.tab.transfers.currencyExchange.a.s1(this.f44169a, view2);
            }
        });
        j11.N(q1());
        RecyclerView recyclerView = p1().f160035d;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        recyclerView.setAdapter(j11);
    }

    public final C21439k p1() {
        return (C21439k) this.binding.c();
    }

    @NotNull
    public final List<CurrencyPresentationWrapper> q1() {
        List<CurrencyPresentationWrapper> list = this.values;
        if (list != null) {
            return list;
        }
        Intrinsics.throwUninitializedPropertyAccessException(NetworkFieldNames.COUNTER_ITEM_VALUES);
        return null;
    }

    public final void t1(Function1<? super C21390a, Unit> function1) {
        this.onSelectedListener = function1;
    }

    public final void u1(@NotNull List<CurrencyPresentationWrapper> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.values = list;
    }
}