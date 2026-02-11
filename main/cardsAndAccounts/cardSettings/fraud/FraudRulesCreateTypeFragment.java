package com.fuib.android.spot.presentation.tab.main.cardsAndAccounts.cardSettings.fraud;

import N7.u0;
import android.os.Bundle;
import android.view.View;
import com.fuib.android.spot.presentation.common.form.BackdropFragment;
import com.fuib.android.spot.presentation.common.util.C15987s;
import com.fuib.android.spot.presentation.tab.main.cardsAndAccounts.cardSettings.fraud.FraudRulesCreateTypeFragment;
import eQ.C17281W;
import kd.C21449p;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* compiled from: FraudRulesCreateTypeFragment.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00172\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0004R\u001b\u0010\u0016\u001a\u00020\u00118VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/fraud/FraudRulesCreateTypeFragment;", "Lcom/fuib/android/spot/presentation/common/form/BackdropFragment;", "LeQ/W;", "<init>", "()V", "", "j3", "Ljava/lang/Class;", "I1", "()Ljava/lang/Class;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "e3", "Lkd/p;", "D", "Lkotlin/properties/ReadOnlyProperty;", "d3", "()Lkd/p;", "contentBinding", "E", "a", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFraudRulesCreateTypeFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FraudRulesCreateTypeFragment.kt\ncom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/fraud/FraudRulesCreateTypeFragment\n+ 2 BackdropFragment.kt\ncom/fuib/android/spot/presentation/common/form/BackdropFragment\n*L\n1#1,41:1\n76#2:42\n*S KotlinDebug\n*F\n+ 1 FraudRulesCreateTypeFragment.kt\ncom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/fraud/FraudRulesCreateTypeFragment\n*L\n12#1:42\n*E\n"})
/* loaded from: classes3.dex */
public final class FraudRulesCreateTypeFragment extends BackdropFragment<C17281W> {

    /* renamed from: D, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final ReadOnlyProperty contentBinding = l2(Reflection.getOrCreateKotlinClass(C21449p.class));

    /* renamed from: H, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f131993H = {Reflection.property1(new PropertyReference1Impl(FraudRulesCreateTypeFragment.class, "contentBinding", "getContentBinding()Lcom/fuib/android/spot/databinding/FragmentFraudRulesCreateSelectRuleTypeBinding;", 0))};

    /* renamed from: E, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: FraudRulesCreateTypeFragment.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/fraud/FraudRulesCreateTypeFragment$a;", "", "<init>", "()V", "Lcom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/fraud/FraudRulesCreateTypeFragment;", "a", "()Lcom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/fraud/FraudRulesCreateTypeFragment;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* renamed from: com.fuib.android.spot.presentation.tab.main.cardsAndAccounts.cardSettings.fraud.FraudRulesCreateTypeFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final FraudRulesCreateTypeFragment a() {
            return new FraudRulesCreateTypeFragment();
        }

        public Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void f3(FraudRulesCreateTypeFragment fraudRulesCreateTypeFragment, View view) {
        ((C17281W) fraudRulesCreateTypeFragment.H1()).E();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void g3(FraudRulesCreateTypeFragment fraudRulesCreateTypeFragment, View view) {
        ((C17281W) fraudRulesCreateTypeFragment.H1()).G();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void h3(FraudRulesCreateTypeFragment fraudRulesCreateTypeFragment, View view) {
        ((C17281W) fraudRulesCreateTypeFragment.H1()).F();
    }

    public static final void i3(FraudRulesCreateTypeFragment fraudRulesCreateTypeFragment, View view) {
        C15987s.f131562a.H(fraudRulesCreateTypeFragment.getActivity());
    }

    private final void j3() {
        String string = getString(u0._956_operations_abroad_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        R2(string);
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    @NotNull
    public Class<C17281W> I1() {
        return C17281W.class;
    }

    @NotNull
    public C21449p d3() {
        return (C21449p) this.contentBinding.getValue(this, f131993H[0]);
    }

    public final void e3() {
        d3().f160106h.setOnClickListener(new View.OnClickListener() { // from class: eQ.S
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FraudRulesCreateTypeFragment.f3(this.f144904a, view);
            }
        });
        d3().f160105g.setOnClickListener(new View.OnClickListener() { // from class: eQ.T
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FraudRulesCreateTypeFragment.g3(this.f144905a, view);
            }
        });
        d3().f160104f.setOnClickListener(new View.OnClickListener() { // from class: eQ.U
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FraudRulesCreateTypeFragment.h3(this.f144906a, view);
            }
        });
        d3().f160100b.setOnClickListener(new View.OnClickListener() { // from class: eQ.V
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FraudRulesCreateTypeFragment.i3(this.f144907a, view);
            }
        });
    }

    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment, com.fuib.android.spot.presentation.common.fragment.AbstractForm, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        j3();
        e3();
    }
}