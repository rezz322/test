package com.fuib.android.spot.presentation.tab.services.utilities.fields._final;

import EQ.K;
import EQ.M;
import FQ.FieldsErrorDescriptor;
import FQ.b;
import GQ.e;
import IQ.w;
import N7.u0;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC14414m;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import cY.C15530c;
import com.fuib.android.spot.data.api.services.utility_payment.entity.UPItemType;
import com.fuib.android.spot.data.api.services.utility_payment.mapper.NetworkFieldNames;
import com.fuib.android.spot.presentation.common.form.BackdropFragment;
import com.fuib.android.spot.presentation.common.fragment.a;
import com.fuib.android.spot.presentation.tab.services.utilities.fields._final.FinalFieldsFragment;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.List;
import kd.C21415W;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import l2.C21841g0;
import org.jetbrains.annotations.NotNull;
import wb.X;

/* compiled from: FinalFieldsFragment.kt */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 B2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001CB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u0010H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\u0005J\u000f\u0010\u001c\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001c\u0010\u0005J\u0017\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001dH\u0014¢\u0006\u0004\b\u001f\u0010 J;\u0010(\u001a\u00020'2\u0006\u0010\"\u001a\u00020!2\b\u0010#\u001a\u0004\u0018\u00010!2\u0018\u0010&\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020!0%0$H\u0016¢\u0006\u0004\b(\u0010)J'\u0010+\u001a\u00020'2\u0006\u0010\"\u001a\u00020!2\u000e\u0010*\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010$H\u0016¢\u0006\u0004\b+\u0010,J\u001f\u00100\u001a\u00020\u00062\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020!H\u0016¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\bH\u0016¢\u0006\u0004\b2\u00103R\u0016\u00107\u001a\u0002048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u0010;\u001a\u0002088\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b9\u0010:R\u001b\u0010A\u001a\u00020<8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@¨\u0006D"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/services/utilities/fields/_final/FinalFieldsFragment;", "Lcom/fuib/android/spot/presentation/common/form/BackdropFragment;", "LGQ/e;", "LEQ/M;", "<init>", "()V", "", "k3", "", "toCollapse", "e3", "(Z)V", "f3", "Lcom/fuib/android/spot/presentation/common/form/BackdropFragment$a;", "x2", "()Lcom/fuib/android/spot/presentation/common/form/BackdropFragment$a;", "Ljava/lang/Class;", "I1", "()Ljava/lang/Class;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "G1", "()Landroid/view/View;", "M1", "O1", "", "state", "m1", "(I)V", "", NetworkFieldNames.ALIAS, NetworkFieldNames.NAME, "", "Lkotlin/Pair;", NetworkFieldNames.COUNTER_ITEM_VALUES, "LIQ/w;", "t0", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)LIQ/w;", "params", "G", "(Ljava/lang/String;Ljava/util/List;)LIQ/w;", "Landroidx/fragment/app/m;", "fragment", RemoteMessageConst.Notification.TAG, "x0", "(Landroidx/fragment/app/m;Ljava/lang/String;)V", "Y0", "()Z", "LEQ/K;", "D", "LEQ/K;", "adapterEditable", "Landroidx/recyclerview/widget/LinearLayoutManager;", "E", "Landroidx/recyclerview/widget/LinearLayoutManager;", "contentLayoutManager", "Lkd/W;", "H", "Lkotlin/properties/ReadOnlyProperty;", "d3", "()Lkd/W;", "contentBinding", "L", "a", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFinalFieldsFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FinalFieldsFragment.kt\ncom/fuib/android/spot/presentation/tab/services/utilities/fields/_final/FinalFieldsFragment\n+ 2 BackdropFragment.kt\ncom/fuib/android/spot/presentation/common/form/BackdropFragment\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,166:1\n76#2:167\n1#3:168\n*S KotlinDebug\n*F\n+ 1 FinalFieldsFragment.kt\ncom/fuib/android/spot/presentation/tab/services/utilities/fields/_final/FinalFieldsFragment\n*L\n24#1:167\n*E\n"})
/* loaded from: classes3.dex */
public final class FinalFieldsFragment extends BackdropFragment<e> implements M {

    /* renamed from: D, reason: collision with root package name and from kotlin metadata */
    public K adapterEditable;

    /* renamed from: E, reason: collision with root package name and from kotlin metadata */
    public LinearLayoutManager contentLayoutManager;

    /* renamed from: H, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final ReadOnlyProperty contentBinding = l2(Reflection.getOrCreateKotlinClass(C21415W.class));

    /* renamed from: M, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f132165M = {Reflection.property1(new PropertyReference1Impl(FinalFieldsFragment.class, "contentBinding", "getContentBinding()Lcom/fuib/android/spot/databinding/FragmentUtilityPaymentFinalFieldsBinding;", 0))};

    /* renamed from: L, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: FinalFieldsFragment.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/services/utilities/fields/_final/FinalFieldsFragment$a;", "", "<init>", "()V", "Lcom/fuib/android/spot/presentation/tab/services/utilities/fields/_final/FinalFieldsFragment;", "a", "()Lcom/fuib/android/spot/presentation/tab/services/utilities/fields/_final/FinalFieldsFragment;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* renamed from: com.fuib.android.spot.presentation.tab.services.utilities.fields._final.FinalFieldsFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final FinalFieldsFragment a() {
            return new FinalFieldsFragment();
        }

        public Companion() {
        }
    }

    private final void e3(boolean toCollapse) {
        if (toCollapse) {
            d3().f159743b.Q0();
        } else {
            d3().f159743b.S0();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void f3() throws Resources.NotFoundException {
        d3().f159743b.setVisibility(0);
        Context context = getContext();
        if (context != null) {
            this.contentLayoutManager = new LinearLayoutManager(context);
            RecyclerView rvFields = d3().f159744c;
            Intrinsics.checkNotNullExpressionValue(rvFields, "rvFields");
            K k11 = new K(rvFields, new Function2() { // from class: GQ.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FinalFieldsFragment.g3(this.f18122a, ((Boolean) obj).booleanValue(), (EditText) obj2);
                }
            }, new Function0() { // from class: GQ.b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return FinalFieldsFragment.i3(this.f18123a);
                }
            });
            this.adapterEditable = k11;
            k11.D0(this);
            K k12 = this.adapterEditable;
            K k13 = null;
            if (k12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapterEditable");
                k12 = null;
            }
            X xM2 = ((e) H1()).M();
            if (xM2 == null) {
                xM2 = new X();
            }
            k12.R(xM2);
            RecyclerView recyclerView = d3().f159744c;
            LinearLayoutManager linearLayoutManager = this.contentLayoutManager;
            if (linearLayoutManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentLayoutManager");
                linearLayoutManager = null;
            }
            recyclerView.setLayoutManager(linearLayoutManager);
            RecyclerView recyclerView2 = d3().f159744c;
            K k14 = this.adapterEditable;
            if (k14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapterEditable");
                k14 = null;
            }
            recyclerView2.setAdapter(k14);
            d3().f159744c.setItemAnimator(null);
            d3().f159744c.setNestedScrollingEnabled(false);
            C21841g0.J0(d3().f159744c, false);
            d3().f159744c.setItemViewCacheSize(50);
            d3().f159744c.getRecycledViewPool().m(UPItemType.GROUP.ordinal(), 1000);
            RecyclerView recyclerView3 = d3().f159744c;
            int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(C15530c.card_padding);
            K k15 = this.adapterEditable;
            if (k15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapterEditable");
            } else {
                k13 = k15;
            }
            recyclerView3.k(new b(dimensionPixelOffset, k13));
        }
        d3().f159743b.setProceedEnabled(true);
        d3().f159743b.setOnProceedClickListener(new Function1() { // from class: GQ.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FinalFieldsFragment.j3(this.f18124a, ((Boolean) obj).booleanValue());
            }
        });
    }

    public static final Unit g3(final FinalFieldsFragment finalFieldsFragment, boolean z11, final EditText et2) {
        Intrinsics.checkNotNullParameter(et2, "et");
        et2.postDelayed(new Runnable() { // from class: GQ.d
            @Override // java.lang.Runnable
            public final void run() {
                FinalFieldsFragment.h3(this.f18125a, et2);
            }
        }, 200L);
        return Unit.INSTANCE;
    }

    public static final void h3(FinalFieldsFragment finalFieldsFragment, EditText editText) {
        finalFieldsFragment.x1(editText);
    }

    public static final Unit i3(FinalFieldsFragment finalFieldsFragment) {
        Context context = finalFieldsFragment.getContext();
        if (context != null) {
            a.v1(finalFieldsFragment, context.getString(u0._115_fields_combobox_unable_to_select), null, 2, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit j3(FinalFieldsFragment finalFieldsFragment, boolean z11) {
        if (z11) {
            finalFieldsFragment.h1();
            K k11 = finalFieldsFragment.adapterEditable;
            K k12 = null;
            if (k11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapterEditable");
                k11 = null;
            }
            k11.E0(true);
            K k13 = finalFieldsFragment.adapterEditable;
            if (k13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapterEditable");
                k13 = null;
            }
            FieldsErrorDescriptor fieldsErrorDescriptorL0 = k13.l0();
            if (fieldsErrorDescriptorL0.getIsShowGroupAlert()) {
                a.q1(finalFieldsFragment, finalFieldsFragment.getString(u0._57_fields_group_not_selected), 5000L, false, null, null, 28, null);
            }
            Integer firstErrorItemPosition = fieldsErrorDescriptorL0.getFirstErrorItemPosition();
            if (firstErrorItemPosition != null) {
                if (firstErrorItemPosition.intValue() < 0) {
                    firstErrorItemPosition = null;
                }
                if (firstErrorItemPosition != null) {
                    int iIntValue = firstErrorItemPosition.intValue();
                    LinearLayoutManager linearLayoutManager = finalFieldsFragment.contentLayoutManager;
                    if (linearLayoutManager == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("contentLayoutManager");
                        linearLayoutManager = null;
                    }
                    if (linearLayoutManager.p2() <= iIntValue) {
                        iIntValue++;
                    }
                    finalFieldsFragment.d3().f159744c.G1(iIntValue);
                }
            }
            if (fieldsErrorDescriptorL0.b()) {
                e eVar = (e) finalFieldsFragment.H1();
                K k14 = finalFieldsFragment.adapterEditable;
                if (k14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapterEditable");
                    k14 = null;
                }
                if (eVar.Q(k14.i0())) {
                    K k15 = finalFieldsFragment.adapterEditable;
                    if (k15 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapterEditable");
                    } else {
                        k12 = k15;
                    }
                    k12.E0(false);
                } else {
                    K k16 = finalFieldsFragment.adapterEditable;
                    if (k16 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapterEditable");
                    } else {
                        k12 = k16;
                    }
                    k12.E0(true);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void k3() {
        R2(((e) H1()).z(getContext()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // EQ.M
    @NotNull
    public w G(@NotNull String alias, List<String> params) {
        Intrinsics.checkNotNullParameter(alias, "alias");
        return ((e) H1()).L(alias, params);
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    @NotNull
    public View G1() {
        return d3().f159743b.getViewForKeyboard();
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    @NotNull
    public Class<e> I1() {
        return e.class;
    }

    @Override // com.fuib.android.spot.presentation.common.form.PrimaryForm, com.fuib.android.spot.presentation.common.fragment.AbstractForm
    public void M1() {
        super.M1();
        V0();
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    public void O1() {
        n1();
        super.O1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment, com.fuib.android.spot.presentation.common.fragment.a
    /* renamed from: Y0 */
    public boolean getIsStayOnForm() {
        ((e) H1()).P();
        return super.getIsStayOnForm();
    }

    @NotNull
    public C21415W d3() {
        return (C21415W) this.contentBinding.getValue(this, f132165M[0]);
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.a
    public void m1(int state) {
        if (state == 1) {
            e3(true);
        } else {
            e3(false);
        }
    }

    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment, com.fuib.android.spot.presentation.common.fragment.AbstractForm, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        k3();
        f3();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // EQ.M
    @NotNull
    public w t0(@NotNull String alias, String name, @NotNull List<Pair<String, String>> values) {
        Intrinsics.checkNotNullParameter(alias, "alias");
        Intrinsics.checkNotNullParameter(values, "values");
        return ((e) H1()).K(alias, name, values);
    }

    @Override // EQ.M
    public void x0(@NotNull DialogInterfaceOnCancelListenerC14414m fragment, @NotNull String tag) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(tag, "tag");
        fragment.h1(getChildFragmentManager(), tag);
    }

    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment
    @NotNull
    public BackdropFragment.a x2() {
        return BackdropFragment.a.GRAY;
    }
}