package com.fuib.android.spot.presentation.tab.transfers.selectDstCard;

import Ib.C8463c;
import N7.q0;
import N7.s0;
import N7.u0;
import OQ.Suggestions;
import OQ.k;
import UQ.o;
import ab.C14065j;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.InterfaceC14434H;
import com.fuib.android.spot.presentation.common.form.BackdropFragment;
import com.fuib.android.spot.presentation.common.widget.cardInput.CompositeCardInputLayout;
import com.fuib.android.spot.presentation.common.widget.h;
import com.fuib.android.spot.presentation.tab.transfers.selectDstCard.TransfersDstCardFragment;
import com.huawei.hms.push.constant.RemoteMessageConst;
import iQ.InterfaceC19963m;
import java.lang.ref.WeakReference;
import k8.d;
import kd.C21411S;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import u8.C27846l;
import zP.FormDescriptor;

/* compiled from: TransfersDstCardFragment.kt */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 J2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002KLB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u0004J\u0017\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u0018H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001f\u0010\u0004J\u000f\u0010 \u001a\u00020\u0007H\u0016¢\u0006\u0004\b \u0010\u0004J\u000f\u0010!\u001a\u00020\u0007H\u0016¢\u0006\u0004\b!\u0010\u0004J\u000f\u0010\"\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\"\u0010\u0004J\u000f\u0010#\u001a\u00020\u0007H\u0016¢\u0006\u0004\b#\u0010\u0004R\"\u0010+\u001a\u00020$8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00103\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00107\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u0010;\u001a\u000608R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010?\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010C\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u001b\u0010I\u001a\u00020D8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H¨\u0006M"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/transfers/selectDstCard/TransfersDstCardFragment;", "Lcom/fuib/android/spot/presentation/common/form/BackdropFragment;", "LUQ/o;", "<init>", "()V", "LiQ/m;", "item", "", "p3", "(LiQ/m;)V", "C3", "LOQ/i;", RemoteMessageConst.DATA, "B3", "(LOQ/i;)V", "LOQ/h;", "state", "v3", "(LOQ/h;)V", "w3", "Landroid/view/View;", "view", "u3", "(Landroid/view/View;)V", "Ljava/lang/Class;", "I1", "()Ljava/lang/Class;", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "G2", "onResume", "onPause", "M1", "O1", "Lcom/fuib/android/spot/presentation/common/widget/h;", "D", "Lcom/fuib/android/spot/presentation/common/widget/h;", "n3", "()Lcom/fuib/android/spot/presentation/common/widget/h;", "setCardPromptHelper", "(Lcom/fuib/android/spot/presentation/common/widget/h;)V", "cardPromptHelper", "LOQ/d;", "E", "LOQ/d;", "adapter", "Lab/j;", "H", "Lab/j;", "cardScanner", "Landroid/widget/PopupWindow;", "L", "Landroid/widget/PopupWindow;", "popup", "Lcom/fuib/android/spot/presentation/tab/transfers/selectDstCard/TransfersDstCardFragment$a;", "M", "Lcom/fuib/android/spot/presentation/tab/transfers/selectDstCard/TransfersDstCardFragment$a;", "inputCardDelegate", "Landroidx/recyclerview/widget/RecyclerView;", "Q", "Landroidx/recyclerview/widget/RecyclerView;", "destinationsList", "", "V", "Ljava/lang/String;", "cardPrompt", "Lkd/S;", "W", "Lkotlin/properties/ReadOnlyProperty;", "o3", "()Lkd/S;", "contentBinding", "X", "a", "b", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTransfersDstCardFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransfersDstCardFragment.kt\ncom/fuib/android/spot/presentation/tab/transfers/selectDstCard/TransfersDstCardFragment\n+ 2 BackdropFragment.kt\ncom/fuib/android/spot/presentation/common/form/BackdropFragment\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,216:1\n76#2:217\n1#3:218\n257#4,2:219\n*S KotlinDebug\n*F\n+ 1 TransfersDstCardFragment.kt\ncom/fuib/android/spot/presentation/tab/transfers/selectDstCard/TransfersDstCardFragment\n*L\n44#1:217\n155#1:219,2\n*E\n"})
/* loaded from: classes3.dex */
public final class TransfersDstCardFragment extends BackdropFragment<o> {

    /* renamed from: D, reason: collision with root package name and from kotlin metadata */
    public h cardPromptHelper;

    /* renamed from: E, reason: collision with root package name and from kotlin metadata */
    public OQ.d adapter;

    /* renamed from: L, reason: collision with root package name and from kotlin metadata */
    public PopupWindow popup;

    /* renamed from: Q, reason: collision with root package name and from kotlin metadata */
    public RecyclerView destinationsList;

    /* renamed from: V, reason: collision with root package name and from kotlin metadata */
    public String cardPrompt;

    /* renamed from: Y, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f132329Y = {Reflection.property1(new PropertyReference1Impl(TransfersDstCardFragment.class, "contentBinding", "getContentBinding()Lcom/fuib/android/spot/databinding/FragmentTransferDstCardsBinding;", 0))};

    /* renamed from: X, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: H, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final C14065j cardScanner = new C14065j(this);

    /* renamed from: M, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final a inputCardDelegate = new a();

    /* renamed from: W, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final ReadOnlyProperty contentBinding = l2(Reflection.getOrCreateKotlinClass(C21411S.class));

    /* compiled from: TransfersDstCardFragment.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/transfers/selectDstCard/TransfersDstCardFragment$a;", "LOQ/k;", "Landroid/widget/LinearLayout;", "Lcom/fuib/android/spot/presentation/common/widget/cardInput/CompositeCardInputLayout;", "<init>", "(Lcom/fuib/android/spot/presentation/tab/transfers/selectDstCard/TransfersDstCardFragment;)V", "Landroid/view/View;", "view", "", "a", "(Landroid/view/View;)V", "", "c", "()I", "", "b", "()Z", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class a extends k<LinearLayout, CompositeCardInputLayout> {

        /* compiled from: TransfersDstCardFragment.kt */
        @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J+\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/fuib/android/spot/presentation/tab/transfers/selectDstCard/TransfersDstCardFragment$a$a", "Lcom/fuib/android/spot/presentation/common/widget/cardInput/CompositeCardInputLayout$a;", "", "number", "exp", "cvv", "", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        /* renamed from: com.fuib.android.spot.presentation.tab.transfers.selectDstCard.TransfersDstCardFragment$a$a, reason: collision with other inner class name */
        public static final class C4058a implements CompositeCardInputLayout.a {

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ TransfersDstCardFragment f132339a;

            public C4058a(TransfersDstCardFragment transfersDstCardFragment) {
                this.f132339a = transfersDstCardFragment;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.fuib.android.spot.presentation.common.widget.cardInput.CompositeCardInputLayout.a
            public void a(String number, String exp, String cvv) {
                Intrinsics.checkNotNullParameter(number, "number");
                k8.d.INSTANCE.r(d.b.CARD_DESTINATION_PROCEED_SUCCESS);
                CompositeCardInputLayout compositeCardInputLayoutD = this.f132339a.inputCardDelegate.d();
                if (compositeCardInputLayoutD != null) {
                    compositeCardInputLayoutD.clearFocus();
                }
                this.f132339a.h1();
                ((o) this.f132339a.H1()).I(number);
            }
        }

        public a() {
        }

        public static final boolean m(String str) {
            return C27846l.f187322a.f(str);
        }

        public static final Unit n(final TransfersDstCardFragment transfersDstCardFragment) {
            transfersDstCardFragment.cardScanner.c(new Function1() { // from class: UQ.l
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return TransfersDstCardFragment.a.o(transfersDstCardFragment, (C14065j.CardScanResult) obj);
                }
            });
            return Unit.INSTANCE;
        }

        public static final Unit o(TransfersDstCardFragment transfersDstCardFragment, C14065j.CardScanResult it) {
            Intrinsics.checkNotNullParameter(it, "it");
            CompositeCardInputLayout compositeCardInputLayoutD = transfersDstCardFragment.inputCardDelegate.d();
            if (compositeCardInputLayoutD != null) {
                CompositeCardInputLayout.setScanResult$default(compositeCardInputLayoutD, it.getNumber(), null, 2, null);
            }
            return Unit.INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // OQ.j
        public void a(@NotNull View view) {
            CompositeCardInputLayout compositeCardInputLayoutD;
            Intrinsics.checkNotNullParameter(view, "view");
            CompositeCardInputLayout compositeCardInputLayout = (CompositeCardInputLayout) view.findViewById(q0.layout_card_input);
            if (compositeCardInputLayout != null) {
                g(new WeakReference(compositeCardInputLayout));
            }
            OQ.d dVar = null;
            LinearLayout linearLayout = view instanceof LinearLayout ? (LinearLayout) view : null;
            if (linearLayout != null) {
                h(new WeakReference(linearLayout));
            }
            LinearLayout linearLayoutE = e();
            if (!(linearLayoutE instanceof ViewGroup)) {
                linearLayoutE = null;
            }
            CompositeCardInputLayout compositeCardInputLayoutD2 = d();
            f(linearLayoutE, compositeCardInputLayoutD2 != null ? Integer.valueOf(compositeCardInputLayoutD2.getId()) : null);
            CompositeCardInputLayout compositeCardInputLayoutD3 = d();
            if (compositeCardInputLayoutD3 != null) {
                compositeCardInputLayoutD3.setNumberValidation(new Function1() { // from class: UQ.j
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(TransfersDstCardFragment.a.m((String) obj));
                    }
                });
            }
            CompositeCardInputLayout compositeCardInputLayoutD4 = d();
            if (compositeCardInputLayoutD4 != null) {
                final TransfersDstCardFragment transfersDstCardFragment = TransfersDstCardFragment.this;
                compositeCardInputLayoutD4.setOnScanRequestedListener(new Function0() { // from class: UQ.k
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TransfersDstCardFragment.a.n(transfersDstCardFragment);
                    }
                });
            }
            CompositeCardInputLayout compositeCardInputLayoutD5 = d();
            if (compositeCardInputLayoutD5 != null) {
                compositeCardInputLayoutD5.setOnProceedListener(new C4058a(TransfersDstCardFragment.this));
            }
            String strJ = ((o) TransfersDstCardFragment.this.H1()).J();
            if (strJ != null && (compositeCardInputLayoutD = d()) != null) {
                CompositeCardInputLayout.setPredefinedCard$default(compositeCardInputLayoutD, strJ, null, null, 6, null);
            }
            OQ.d dVar2 = TransfersDstCardFragment.this.adapter;
            if (dVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                dVar2 = null;
            }
            if (dVar2.getData().a().isEmpty()) {
                OQ.d dVar3 = TransfersDstCardFragment.this.adapter;
                if (dVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                } else {
                    dVar = dVar3;
                }
                if (dVar.getData().getIsSelectionAvailable()) {
                    i(TransfersDstCardFragment.this.getActivity());
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // OQ.j
        public boolean b() {
            return ((o) TransfersDstCardFragment.this.H1()).L();
        }

        @Override // OQ.j
        public int c() {
            return s0.item_transfers_receiver_card_input_layout;
        }
    }

    /* compiled from: TransfersDstCardFragment.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/transfers/selectDstCard/TransfersDstCardFragment$b;", "", "<init>", "()V", "Lcom/fuib/android/spot/presentation/tab/transfers/selectDstCard/TransfersDstCardFragment;", "a", "()Lcom/fuib/android/spot/presentation/tab/transfers/selectDstCard/TransfersDstCardFragment;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* renamed from: com.fuib.android.spot.presentation.tab.transfers.selectDstCard.TransfersDstCardFragment$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final TransfersDstCardFragment a() {
            return new TransfersDstCardFragment();
        }

        public Companion() {
        }
    }

    /* compiled from: TransfersDstCardFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class c {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OQ.h.values().length];
            try {
                iArr[OQ.h.AVAILABLE_EXIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OQ.h.AVAILABLE_NOT_EXIST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OQ.h.NOT_AVAILABLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: TransfersDstCardFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class d extends FunctionReferenceImpl implements Function1<OQ.h, Unit> {
        public d(Object obj) {
            super(1, obj, TransfersDstCardFragment.class, "setSelectableSuggestionsState", "setSelectableSuggestionsState(Lcom/fuib/android/spot/presentation/tab/transfers/SelectionSuggestionsState;)V", 0);
        }

        public final void a(OQ.h p02) {
            Intrinsics.checkNotNullParameter(p02, "p0");
            ((TransfersDstCardFragment) this.receiver).v3(p02);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OQ.h hVar) {
            a(hVar);
            return Unit.INSTANCE;
        }
    }

    public static final void A3(TransfersDstCardFragment transfersDstCardFragment, String str) {
        transfersDstCardFragment.cardPrompt = str;
        if (str != null) {
            transfersDstCardFragment.C3();
        }
    }

    private final void B3(Suggestions data) {
        OQ.d dVar = this.adapter;
        OQ.d dVar2 = null;
        if (dVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            dVar = null;
        }
        dVar.T(data);
        OQ.d dVar3 = this.adapter;
        if (dVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            dVar3 = null;
        }
        dVar3.n();
        I2();
        OQ.d dVar4 = this.adapter;
        if (dVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            dVar2 = dVar4;
        }
        dVar2.n();
    }

    public static final void D3(TransfersDstCardFragment transfersDstCardFragment, EditText editText) {
        FragmentActivity activity = transfersDstCardFragment.getActivity();
        if (activity == null || activity.isFinishing()) {
            return;
        }
        h hVarN3 = transfersDstCardFragment.n3();
        LayoutInflater layoutInflater = transfersDstCardFragment.getLayoutInflater();
        Intrinsics.checkNotNullExpressionValue(layoutInflater, "getLayoutInflater(...)");
        transfersDstCardFragment.popup = hVarN3.c(layoutInflater, transfersDstCardFragment.popup, editText, transfersDstCardFragment.cardPrompt);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void p3(InterfaceC19963m item) {
        if (item.a()) {
            ((o) H1()).N(item);
            return;
        }
        InterfaceC19963m.a aVarC = item.C();
        Integer numValueOf = aVarC != null ? Integer.valueOf(aVarC.getMsgId()) : null;
        if (numValueOf != null) {
            com.fuib.android.spot.presentation.common.fragment.a.q1(this, getResources().getString(numValueOf.intValue()), null, false, null, null, 30, null);
        }
    }

    public static final Unit q3(TransfersDstCardFragment transfersDstCardFragment, InterfaceC19963m it) {
        Intrinsics.checkNotNullParameter(it, "it");
        transfersDstCardFragment.p3(it);
        return Unit.INSTANCE;
    }

    public static final void r3(TransfersDstCardFragment transfersDstCardFragment, Boolean bool) {
        FragmentActivity activity;
        if (bool == null || (activity = transfersDstCardFragment.getActivity()) == null) {
            return;
        }
        activity.onBackPressed();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void s3(TransfersDstCardFragment transfersDstCardFragment, View view, C8463c c8463c) {
        Suggestions suggestions;
        if (c8463c == null || (suggestions = (Suggestions) c8463c.f22010c) == null || !c8463c.e()) {
            return;
        }
        transfersDstCardFragment.B3(suggestions);
        transfersDstCardFragment.u3(view);
    }

    public static final void t3(TransfersDstCardFragment transfersDstCardFragment) {
        transfersDstCardFragment.w3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v3(OQ.h state) {
        int i11 = c.$EnumSwitchMapping$0[state.ordinal()];
        int i12 = 8;
        if (i11 != 1) {
            if (i11 == 2) {
                i12 = 0;
            } else if (i11 != 3) {
                throw new NoWhenBranchMatchedException();
            }
        }
        o3().f159711b.setVisibility(i12);
        o3().f159712c.setVisibility(i12);
    }

    public static final void x3(TransfersDstCardFragment transfersDstCardFragment, View view, boolean z11) {
        if (z11) {
            transfersDstCardFragment.C3();
        }
    }

    public static final void y3(TransfersDstCardFragment transfersDstCardFragment, View view) {
        transfersDstCardFragment.C3();
    }

    public static final Unit z3(TransfersDstCardFragment transfersDstCardFragment) {
        transfersDstCardFragment.C3();
        return Unit.INSTANCE;
    }

    public final void C3() {
        final EditText numberInputView;
        CompositeCardInputLayout compositeCardInputLayoutD = this.inputCardDelegate.d();
        if (compositeCardInputLayoutD == null || (numberInputView = compositeCardInputLayoutD.getNumberInputView()) == null) {
            return;
        }
        numberInputView.post(new Runnable() { // from class: UQ.a
            @Override // java.lang.Runnable
            public final void run() {
                TransfersDstCardFragment.D3(this.f54216a, numberInputView);
            }
        });
    }

    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment
    public void G2() {
        b1().i(FormDescriptor.MAIN);
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    @NotNull
    public Class<o> I1() {
        return o.class;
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

    @NotNull
    public final h n3() {
        h hVar = this.cardPromptHelper;
        if (hVar != null) {
            return hVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("cardPromptHelper");
        return null;
    }

    @NotNull
    public C21411S o3() {
        return (C21411S) this.contentBinding.getValue(this, f132329Y[0]);
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onPause() {
        PopupWindow popupWindow = this.popup;
        if (popupWindow != null) {
            if (!popupWindow.isShowing()) {
                popupWindow = null;
            }
            if (popupWindow != null) {
                popupWindow.dismiss();
            }
        }
        super.onPause();
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        C3();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment, com.fuib.android.spot.presentation.common.fragment.AbstractForm, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull final View view, Bundle savedInstanceState) {
        RecyclerView.u recycledViewPool;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.adapter = new OQ.d(contextRequireContext, new Function1() { // from class: UQ.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TransfersDstCardFragment.q3(this.f54218a, (InterfaceC19963m) obj);
            }
        }, null, this.inputCardDelegate, new d(this), 4, null);
        ((o) H1()).K().observe(D1(), new InterfaceC14434H() { // from class: UQ.c
            @Override // androidx.view.InterfaceC14434H
            public final void a(Object obj) {
                TransfersDstCardFragment.r3(this.f54219a, (Boolean) obj);
            }
        });
        ((o) H1()).O().observe(D1(), new InterfaceC14434H() { // from class: UQ.d
            @Override // androidx.view.InterfaceC14434H
            public final void a(Object obj) {
                TransfersDstCardFragment.s3(this.f54220a, view, (C8463c) obj);
            }
        });
        RecyclerView recyclerView = (RecyclerView) view.findViewById(q0.list_destinations);
        this.destinationsList = recyclerView;
        OQ.d dVar = null;
        if (recyclerView != null) {
            OQ.d dVar2 = this.adapter;
            if (dVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                dVar2 = null;
            }
            recyclerView.setAdapter(dVar2);
        }
        RecyclerView recyclerView2 = this.destinationsList;
        if (recyclerView2 != null && (recycledViewPool = recyclerView2.getRecycledViewPool()) != null) {
            OQ.d dVar3 = this.adapter;
            if (dVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                dVar = dVar3;
            }
            recycledViewPool.m(dVar.getWIDGET_ITEM_VIEW_TYPE(), 2);
        }
        S2(true, getString(u0.cancel_payment_flow_msg), getString(u0._368_operation_cancel_dialog_body));
        RecyclerView recyclerView3 = this.destinationsList;
        if (recyclerView3 != null) {
            recyclerView3.post(new Runnable() { // from class: UQ.e
                @Override // java.lang.Runnable
                public final void run() {
                    TransfersDstCardFragment.t3(this.f54222a);
                }
            });
        }
        R2(((o) H1()).z(getContext()));
    }

    public final void u3(View view) {
        View viewFindViewById = view.findViewById(q0.text_label_to);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        viewFindViewById.setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void w3() {
        EditText numberInputView;
        EditText numberInputView2;
        CompositeCardInputLayout compositeCardInputLayoutD = this.inputCardDelegate.d();
        if (compositeCardInputLayoutD != null && (numberInputView2 = compositeCardInputLayoutD.getNumberInputView()) != null) {
            numberInputView2.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: UQ.f
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z11) {
                    TransfersDstCardFragment.x3(this.f54223a, view, z11);
                }
            });
        }
        CompositeCardInputLayout compositeCardInputLayoutD2 = this.inputCardDelegate.d();
        if (compositeCardInputLayoutD2 != null && (numberInputView = compositeCardInputLayoutD2.getNumberInputView()) != null) {
            numberInputView.setOnClickListener(new View.OnClickListener() { // from class: UQ.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TransfersDstCardFragment.y3(this.f54224a, view);
                }
            });
        }
        CompositeCardInputLayout compositeCardInputLayoutD3 = this.inputCardDelegate.d();
        if (compositeCardInputLayoutD3 != null) {
            compositeCardInputLayoutD3.setOnContentChangedListener(new Function0() { // from class: UQ.h
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TransfersDstCardFragment.z3(this.f54225a);
                }
            });
        }
        ((o) H1()).H().observe(D1(), new InterfaceC14434H() { // from class: UQ.i
            @Override // androidx.view.InterfaceC14434H
            public final void a(Object obj) {
                TransfersDstCardFragment.A3(this.f54226a, (String) obj);
            }
        });
    }
}