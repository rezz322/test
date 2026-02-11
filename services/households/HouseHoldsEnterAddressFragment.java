package com.fuib.android.spot.presentation.tab.services.households;

import IQ.Option;
import IQ.w;
import Ib.C8463c;
import N7.u0;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.Spanned;
import android.view.View;
import android.widget.EditText;
import androidx.view.InterfaceC14434H;
import androidx.view.LiveData;
import com.fuib.android.spot.data.api.services.house_holds.entity.entity.SettlementEntity;
import com.fuib.android.spot.data.api.services.house_holds.entity.entity.StreetEntity;
import com.fuib.android.spot.data.db.entities.services.Household;
import com.fuib.android.spot.presentation.common.form.BackdropFragment;
import com.fuib.android.spot.presentation.tab.services.households.HouseHoldsEnterAddressFragment;
import com.fuib.android.spot.uikit.household.textInput.TextInput;
import hY.InterfaceC19442d;
import j8.H;
import jY.InterfaceC20747a;
import java.util.List;
import kd.C21457t;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import wQ.C29081B;
import wQ.C29092f;
import wQ.C29093g;
import wQ.t0;

/* compiled from: HouseHoldsEnterAddressFragment.kt */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 :2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001;B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\u0004J\u0017\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u0014H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001f\u0010\u0004J\u000f\u0010 \u001a\u00020\u0005H\u0016¢\u0006\u0004\b \u0010\u0004J\u0017\u0010#\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020!H\u0014¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\nH\u0016¢\u0006\u0004\b%\u0010&R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010,\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010)R\u001b\u00102\u001a\u00020-8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001a\u00107\u001a\b\u0012\u0004\u0012\u000204038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u001a\u00109\u001a\b\u0012\u0004\u0012\u000204038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00106¨\u0006<"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/services/households/HouseHoldsEnterAddressFragment;", "Lcom/fuib/android/spot/presentation/common/form/BackdropFragment;", "LwQ/B;", "<init>", "()V", "", "B3", "z3", "u3", "t3", "", "enabled", "x3", "(Z)V", "toCollapse", "w3", "D3", "Lcom/fuib/android/spot/presentation/common/form/BackdropFragment$a;", "x2", "()Lcom/fuib/android/spot/presentation/common/form/BackdropFragment$a;", "Ljava/lang/Class;", "I1", "()Ljava/lang/Class;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "G1", "()Landroid/view/View;", "M1", "O1", "", "state", "m1", "(I)V", "Y0", "()Z", "LIQ/w;", "D", "LIQ/w;", "settlementOptionsDispatcher", "E", "streetOptionsDispatcher", "Lkd/t;", "H", "Lkotlin/properties/ReadOnlyProperty;", "p3", "()Lkd/t;", "contentBinding", "Landroidx/lifecycle/H;", "LIQ/v;", "L", "Landroidx/lifecycle/H;", "settlementOptionsResultObserver", "M", "streetOptionsResultObserver", "Q", "a", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHouseHoldsEnterAddressFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HouseHoldsEnterAddressFragment.kt\ncom/fuib/android/spot/presentation/tab/services/households/HouseHoldsEnterAddressFragment\n+ 2 BackdropFragment.kt\ncom/fuib/android/spot/presentation/common/form/BackdropFragment\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,246:1\n76#2:247\n1863#3,2:248\n1#4:250\n*S KotlinDebug\n*F\n+ 1 HouseHoldsEnterAddressFragment.kt\ncom/fuib/android/spot/presentation/tab/services/households/HouseHoldsEnterAddressFragment\n*L\n22#1:247\n161#1:248,2\n*E\n"})
/* loaded from: classes3.dex */
public final class HouseHoldsEnterAddressFragment extends BackdropFragment<C29081B> {

    /* renamed from: D, reason: collision with root package name and from kotlin metadata */
    public w settlementOptionsDispatcher;

    /* renamed from: E, reason: collision with root package name and from kotlin metadata */
    public w streetOptionsDispatcher;

    /* renamed from: H, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final ReadOnlyProperty contentBinding = l2(Reflection.getOrCreateKotlinClass(C21457t.class));

    /* renamed from: L, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final InterfaceC14434H<Option> settlementOptionsResultObserver = new InterfaceC14434H() { // from class: wQ.s
        @Override // androidx.view.InterfaceC14434H
        public final void a(Object obj) {
            HouseHoldsEnterAddressFragment.y3(this.f191366a, (Option) obj);
        }
    };

    /* renamed from: M, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final InterfaceC14434H<Option> streetOptionsResultObserver = new InterfaceC14434H() { // from class: wQ.t
        @Override // androidx.view.InterfaceC14434H
        public final void a(Object obj) {
            HouseHoldsEnterAddressFragment.M3(this.f191369a, (Option) obj);
        }
    };

    /* renamed from: V, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f132070V = {Reflection.property1(new PropertyReference1Impl(HouseHoldsEnterAddressFragment.class, "contentBinding", "getContentBinding()Lcom/fuib/android/spot/databinding/FragmentHhEnterAddressBinding;", 0))};

    /* renamed from: Q, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: HouseHoldsEnterAddressFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/services/households/HouseHoldsEnterAddressFragment$a;", "", "<init>", "()V", "Lcom/fuib/android/spot/presentation/tab/services/households/HouseHoldsEnterAddressFragment;", "a", "()Lcom/fuib/android/spot/presentation/tab/services/households/HouseHoldsEnterAddressFragment;", "", "TAG", "Ljava/lang/String;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* renamed from: com.fuib.android.spot.presentation.tab.services.households.HouseHoldsEnterAddressFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final HouseHoldsEnterAddressFragment a() {
            return new HouseHoldsEnterAddressFragment();
        }

        public Companion() {
        }
    }

    /* compiled from: HouseHoldsEnterAddressFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[t0.values().length];
            try {
                iArr[t0.SETTLEMENT_EMPTY_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[t0.STREET_EMPTY_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[t0.HOUSE_NUMBER_EMPTY_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[t0.NAME_LENGTH_ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[t0.NAME_EMPTY_ERROR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: HouseHoldsEnterAddressFragment.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JE\u0010\u000b\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"com/fuib/android/spot/presentation/tab/services/households/HouseHoldsEnterAddressFragment$c", "Landroid/text/InputFilter;", "", "source", "", "start", "end", "Landroid/text/Spanned;", "dest", "dstart", "dend", "filter", "(Ljava/lang/CharSequence;IILandroid/text/Spanned;II)Ljava/lang/CharSequence;", "Lkotlin/text/Regex;", "a", "Lkotlin/text/Regex;", "regExp", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements InputFilter {

        /* renamed from: a, reason: collision with root package name and from kotlin metadata */
        public final Regex regExp;

        /* JADX WARN: Multi-variable type inference failed */
        public c(HouseHoldsEnterAddressFragment houseHoldsEnterAddressFragment) {
            this.regExp = ((C29081B) houseHoldsEnterAddressFragment.H1()).S();
        }

        @Override // android.text.InputFilter
        public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend) {
            CharSequence charSequenceSubSequence = source != null ? source.subSequence(start, end) : null;
            if (charSequenceSubSequence == null || dest == null) {
                return null;
            }
            if (this.regExp.matches(StringsKt.replaceRange(dest, dstart, dend, charSequenceSubSequence))) {
                return null;
            }
            return "";
        }
    }

    public static final Unit A3(HouseHoldsEnterAddressFragment houseHoldsEnterAddressFragment, boolean z11) {
        if (z11) {
            InterfaceC19442d.a.a(houseHoldsEnterAddressFragment.p3().f160169d, null, 1, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit C3(HouseHoldsEnterAddressFragment houseHoldsEnterAddressFragment, boolean z11) {
        if (z11) {
            InterfaceC19442d.a.a(houseHoldsEnterAddressFragment.p3().f160170e, null, 1, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit E3(final HouseHoldsEnterAddressFragment houseHoldsEnterAddressFragment, boolean z11, final EditText inputName) {
        Intrinsics.checkNotNullParameter(inputName, "inputName");
        inputName.postDelayed(new Runnable() { // from class: wQ.m
            @Override // java.lang.Runnable
            public final void run() {
                HouseHoldsEnterAddressFragment.F3(this.f191341a, inputName);
            }
        }, 200L);
        return Unit.INSTANCE;
    }

    public static final void F3(HouseHoldsEnterAddressFragment houseHoldsEnterAddressFragment, EditText editText) {
        houseHoldsEnterAddressFragment.x1(editText);
    }

    public static final Unit G3(final HouseHoldsEnterAddressFragment houseHoldsEnterAddressFragment, boolean z11, final EditText inputName) {
        Intrinsics.checkNotNullParameter(inputName, "inputName");
        inputName.postDelayed(new Runnable() { // from class: wQ.n
            @Override // java.lang.Runnable
            public final void run() {
                HouseHoldsEnterAddressFragment.H3(this.f191345a, inputName);
            }
        }, 200L);
        return Unit.INSTANCE;
    }

    public static final void H3(HouseHoldsEnterAddressFragment houseHoldsEnterAddressFragment, EditText editText) {
        houseHoldsEnterAddressFragment.x1(editText);
    }

    public static final Unit I3(final HouseHoldsEnterAddressFragment houseHoldsEnterAddressFragment, boolean z11, final EditText inputName) {
        Intrinsics.checkNotNullParameter(inputName, "inputName");
        inputName.postDelayed(new Runnable() { // from class: wQ.o
            @Override // java.lang.Runnable
            public final void run() {
                HouseHoldsEnterAddressFragment.J3(this.f191349a, inputName);
            }
        }, 200L);
        return Unit.INSTANCE;
    }

    public static final void J3(HouseHoldsEnterAddressFragment houseHoldsEnterAddressFragment, EditText editText) {
        houseHoldsEnterAddressFragment.x1(editText);
    }

    public static final Unit K3(final HouseHoldsEnterAddressFragment houseHoldsEnterAddressFragment, boolean z11, final EditText inputName) {
        Intrinsics.checkNotNullParameter(inputName, "inputName");
        inputName.postDelayed(new Runnable() { // from class: wQ.p
            @Override // java.lang.Runnable
            public final void run() {
                HouseHoldsEnterAddressFragment.L3(this.f191355a, inputName);
            }
        }, 200L);
        return Unit.INSTANCE;
    }

    public static final void L3(HouseHoldsEnterAddressFragment houseHoldsEnterAddressFragment, EditText editText) {
        houseHoldsEnterAddressFragment.x1(editText);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void M3(HouseHoldsEnterAddressFragment houseHoldsEnterAddressFragment, Option option) {
        Intrinsics.checkNotNullParameter(option, "option");
        Object payload = option.getPayload();
        if (payload instanceof StreetEntity) {
            ((C29081B) houseHoldsEnterAddressFragment.H1()).Y(((StreetEntity) payload).getId());
            InterfaceC20747a.C4472a.b(houseHoldsEnterAddressFragment.p3().f160175j, option.getLabel(), null, null, 6, null);
            InterfaceC20747a.C4472a.a(houseHoldsEnterAddressFragment.p3().f160175j, null, 1, null);
        }
    }

    public static final void q3(HouseHoldsEnterAddressFragment houseHoldsEnterAddressFragment, View view) throws NumberFormatException {
        houseHoldsEnterAddressFragment.u3();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit r3(HouseHoldsEnterAddressFragment houseHoldsEnterAddressFragment, String str) {
        LiveData<Option> liveDataB;
        LiveData<Option> liveDataB2;
        w wVarL = ((C29081B) houseHoldsEnterAddressFragment.H1()).L(str);
        houseHoldsEnterAddressFragment.settlementOptionsDispatcher = wVarL;
        if (wVarL != null && (liveDataB2 = wVarL.b()) != null) {
            liveDataB2.removeObserver(houseHoldsEnterAddressFragment.settlementOptionsResultObserver);
        }
        w wVar = houseHoldsEnterAddressFragment.settlementOptionsDispatcher;
        if (wVar != null && (liveDataB = wVar.b()) != null) {
            liveDataB.observeForever(houseHoldsEnterAddressFragment.settlementOptionsResultObserver);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit s3(HouseHoldsEnterAddressFragment houseHoldsEnterAddressFragment, String str) {
        LiveData<Option> liveDataB;
        LiveData<Option> liveDataB2;
        w wVarM = ((C29081B) houseHoldsEnterAddressFragment.H1()).M(str);
        houseHoldsEnterAddressFragment.streetOptionsDispatcher = wVarM;
        if (wVarM != null && (liveDataB2 = wVarM.b()) != null) {
            liveDataB2.removeObserver(houseHoldsEnterAddressFragment.streetOptionsResultObserver);
        }
        w wVar = houseHoldsEnterAddressFragment.streetOptionsDispatcher;
        if (wVar != null && (liveDataB = wVar.b()) != null) {
            liveDataB.observeForever(houseHoldsEnterAddressFragment.streetOptionsResultObserver);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void v3(HouseHoldsEnterAddressFragment houseHoldsEnterAddressFragment, C8463c c8463c) {
        if (c8463c != null) {
            C8463c c8463c2 = c8463c.c() ? c8463c : null;
            if (c8463c2 != null) {
                houseHoldsEnterAddressFragment.x3(true);
                com.fuib.android.spot.presentation.common.fragment.a.q1(houseHoldsEnterAddressFragment, c8463c2.f22009b, null, false, null, null, 30, null);
                houseHoldsEnterAddressFragment.p3().f160174i.setVisibility(0);
                houseHoldsEnterAddressFragment.p3().f160174i.setEnabled(true);
                houseHoldsEnterAddressFragment.p3().f160176k.setVisibility(8);
                houseHoldsEnterAddressFragment.p3().f160172g.setVisibility(4);
            }
        }
        if (c8463c != null) {
            if ((c8463c.f() ? c8463c : null) != null) {
                if (c8463c.f22010c == 0) {
                    houseHoldsEnterAddressFragment.l1();
                }
                Household household = (Household) c8463c.f22010c;
                if (household != null) {
                    ((C29081B) houseHoldsEnterAddressFragment.H1()).W(household);
                } else {
                    H.c("HH_Enter_Address", "Impossible to open next form: HH is null", null, 4, null);
                    houseHoldsEnterAddressFragment.p3().f160174i.setVisibility(0);
                    houseHoldsEnterAddressFragment.p3().f160174i.setEnabled(true);
                }
            }
        }
        if (c8463c != null) {
            if (!c8463c.d()) {
                c8463c = null;
            }
            if (c8463c != null) {
                houseHoldsEnterAddressFragment.p3().f160174i.setVisibility(4);
                houseHoldsEnterAddressFragment.p3().f160174i.setEnabled(false);
                houseHoldsEnterAddressFragment.p3().f160176k.setVisibility(0);
                houseHoldsEnterAddressFragment.p3().f160172g.setVisibility(0);
            }
        }
    }

    private final void w3(boolean toCollapse) {
        if (toCollapse) {
            p3().f160174i.Q0();
        } else {
            p3().f160174i.S0();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void x3(boolean enabled) {
        p3().f160170e.setEnabled(enabled);
        p3().f160169d.setEnabled(enabled);
        p3().f160173h.setEnabled(enabled);
        p3().f160175j.setEnabled(enabled ? ((C29081B) H1()).U() : false);
        p3().f160168c.setEnabled(enabled);
        p3().f160167b.setEnabled(enabled);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void y3(HouseHoldsEnterAddressFragment houseHoldsEnterAddressFragment, Option option) {
        Intrinsics.checkNotNullParameter(option, "option");
        if (option.getPayload() instanceof SettlementEntity) {
            InterfaceC20747a.C4472a.b(houseHoldsEnterAddressFragment.p3().f160173h, option.getLabel(), null, null, 6, null);
            InterfaceC20747a.C4472a.a(houseHoldsEnterAddressFragment.p3().f160173h, null, 1, null);
            houseHoldsEnterAddressFragment.p3().f160175j.setEnabled(true);
            ((C29081B) houseHoldsEnterAddressFragment.H1()).Z(option.getId());
        }
    }

    public final void B3() {
        p3().f160170e.a(new Function1() { // from class: wQ.u
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HouseHoldsEnterAddressFragment.C3(this.f191370a, ((Boolean) obj).booleanValue());
            }
        });
        C29093g c29093g = new C29093g();
        TextInput inputName = p3().f160170e;
        Intrinsics.checkNotNullExpressionValue(inputName, "inputName");
        c29093g.c(inputName);
    }

    public final void D3() {
        String string = getString(u0._155_hh_new_header);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        R2(string);
        p3().f160174i.setProceedEnabled(true);
        p3().f160174i.setText(getString(u0._166_hh_new_save));
        p3().f160174i.animate().alpha(1.0f).setStartDelay(100L).start();
        InterfaceC19442d.a.c(p3().f160170e, null, getString(u0._15548_hh_new_name_input_title), null, 5, null);
        p3().f160170e.setRequestKeyboard(new Function2() { // from class: wQ.x
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return HouseHoldsEnterAddressFragment.E3(this.f191373a, ((Boolean) obj).booleanValue(), (EditText) obj2);
            }
        });
        InterfaceC20747a.C4472a.b(p3().f160173h, getString(u0._159_hh_new_settlement_name_placeholder), getString(u0._158_hh_new_settlement_name), null, 4, null);
        InterfaceC20747a.C4472a.b(p3().f160175j, getString(u0._161_hh_new_street_name_placeholder), getString(u0._160_hh_new_street_name), null, 4, null);
        p3().f160175j.setEnabled(false);
        InterfaceC19442d.a.c(p3().f160169d, null, getString(u0._162_hh_new_house), null, 5, null);
        p3().f160169d.setRequestKeyboard(new Function2() { // from class: wQ.y
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return HouseHoldsEnterAddressFragment.G3(this.f191374a, ((Boolean) obj).booleanValue(), (EditText) obj2);
            }
        });
        InterfaceC19442d.a.c(p3().f160168c, null, getString(u0._163_hh_new_building), getString(u0._3680_hh_pay_add_new_hh_mandatory_fields_description), 1, null);
        p3().f160168c.setRequestKeyboard(new Function2() { // from class: wQ.k
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return HouseHoldsEnterAddressFragment.I3(this.f191323a, ((Boolean) obj).booleanValue(), (EditText) obj2);
            }
        });
        InterfaceC19442d.a.c(p3().f160167b, null, getString(u0._164_hh_new_appartment), getString(u0._3680_hh_pay_add_new_hh_mandatory_fields_description), 1, null);
        p3().f160167b.setRequestKeyboard(new Function2() { // from class: wQ.l
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return HouseHoldsEnterAddressFragment.K3(this.f191325a, ((Boolean) obj).booleanValue(), (EditText) obj2);
            }
        });
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    public View G1() {
        return p3().f160174i.getViewForKeyboard();
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    @NotNull
    public Class<C29081B> I1() {
        return C29081B.class;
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
        ((C29081B) H1()).V();
        return super.getIsStayOnForm();
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.a
    public void m1(int state) {
        if (state == 1) {
            w3(true);
        } else {
            w3(false);
        }
    }

    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment, com.fuib.android.spot.presentation.common.fragment.AbstractForm, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        D3();
        p3().f160174i.setOnClickListener(new View.OnClickListener() { // from class: wQ.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws NumberFormatException {
                HouseHoldsEnterAddressFragment.q3(this.f191302a, view2);
            }
        });
        final String string = getString(u0._158_hh_new_settlement_name);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        final String string2 = getString(u0._160_hh_new_street_name);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        p3().f160173h.setActionDelegate(new Function0() { // from class: wQ.q
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HouseHoldsEnterAddressFragment.r3(this.f191357a, string);
            }
        });
        p3().f160175j.setActionDelegate(new Function0() { // from class: wQ.r
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HouseHoldsEnterAddressFragment.s3(this.f191360a, string2);
            }
        });
        B3();
        z3();
        p3().f160167b.l(new c(this));
    }

    @NotNull
    public C21457t p3() {
        return (C21457t) this.contentBinding.getValue(this, f132070V[0]);
    }

    public final void t3() {
        p3().f160169d.clearFocus();
        InterfaceC19442d.a.a(p3().f160169d, null, 1, null);
        p3().f160170e.clearFocus();
        InterfaceC19442d.a.a(p3().f160170e, null, 1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void u3() throws NumberFormatException {
        t3();
        x3(false);
        h1();
        List<t0> listA0 = ((C29081B) H1()).a0(p3().f160170e.getText(), p3().f160169d.getText());
        if (listA0.isEmpty()) {
            String text = p3().f160170e.getText();
            if (text == null) {
                text = "ttt";
            }
            ((C29081B) H1()).P(text, p3().f160168c.getText(), p3().f160167b.getText()).observe(D1(), new InterfaceC14434H() { // from class: wQ.v
                @Override // androidx.view.InterfaceC14434H
                public final void a(Object obj) {
                    HouseHoldsEnterAddressFragment.v3(this.f191371a, (C8463c) obj);
                }
            });
            return;
        }
        x3(true);
        for (t0 t0Var : listA0) {
            int i11 = b.$EnumSwitchMapping$0[t0Var.ordinal()];
            if (i11 == 1) {
                p3().f160173h.setError(getString(t0Var.getErrorResId()));
            } else if (i11 == 2) {
                p3().f160175j.setError(getString(t0Var.getErrorResId()));
            } else if (i11 == 3) {
                p3().f160169d.setError(getString(t0Var.getErrorResId()));
            } else {
                if (i11 != 4 && i11 != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                p3().f160170e.setError(getString(t0Var.getErrorResId()));
            }
        }
    }

    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment
    @NotNull
    public BackdropFragment.a x2() {
        return BackdropFragment.a.GRAY;
    }

    public final void z3() {
        p3().f160169d.a(new Function1() { // from class: wQ.w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HouseHoldsEnterAddressFragment.A3(this.f191372a, ((Boolean) obj).booleanValue());
            }
        });
        p3().f160168c.setInputType(524432);
        p3().f160169d.setInputType(524432);
        C29092f c29092f = new C29092f();
        TextInput inputHouse = p3().f160169d;
        Intrinsics.checkNotNullExpressionValue(inputHouse, "inputHouse");
        c29092f.b(inputHouse);
    }
}