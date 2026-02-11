package com.fuib.android.spot.presentation.tab.transfers.selectSrc;

import DP.b;
import Ib.C8463c;
import N7.q0;
import N7.s0;
import N7.u0;
import OQ.Suggestions;
import OQ.k;
import VQ.s;
import ab.C14065j;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.InterfaceC14434H;
import com.fuib.android.spot.data.db.entities.ExternalCard;
import com.fuib.android.spot.presentation.common.form.BackdropFragment;
import com.fuib.android.spot.presentation.common.util.C15987s;
import com.fuib.android.spot.presentation.common.widget.cardInput.CompositeCardInputLayout;
import com.fuib.android.spot.presentation.common.widget.h;
import com.fuib.android.spot.presentation.common.widget.t;
import com.fuib.android.spot.presentation.common.widget.u;
import com.fuib.android.spot.presentation.tab.transfers.selectSrc.TransfersSrcFragment;
import com.huawei.hms.push.constant.RemoteMessageConst;
import iQ.InterfaceC19963m;
import j8.H;
import java.lang.ref.WeakReference;
import k8.d;
import kd.C21414V;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Triple;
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

/* compiled from: TransfersSrcFragment.kt */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0019\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 Y2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002Z[B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0016\u001a\u00020\u00072\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0019\u0010\u0004J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u001aH\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010!\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0017¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0007H\u0016¢\u0006\u0004\b#\u0010\u0004J\u000f\u0010$\u001a\u00020\u0007H\u0016¢\u0006\u0004\b$\u0010\u0004J\u000f\u0010%\u001a\u00020\u0007H\u0016¢\u0006\u0004\b%\u0010\u0004J\u000f\u0010&\u001a\u00020\u0007H\u0016¢\u0006\u0004\b&\u0010\u0004J\u000f\u0010'\u001a\u00020\u0007H\u0016¢\u0006\u0004\b'\u0010\u0004J\u0011\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b)\u0010*R\"\u00102\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u0010:\u001a\u0002038\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u0018\u0010>\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010B\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010F\u001a\u00020C8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010J\u001a\u00060GR\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010N\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010R\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u001b\u0010X\u001a\u00020S8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W¨\u0006\\"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/transfers/selectSrc/TransfersSrcFragment;", "Lcom/fuib/android/spot/presentation/common/form/BackdropFragment;", "LVQ/s;", "<init>", "()V", "LOQ/h;", "state", "", "E3", "(LOQ/h;)V", "LOQ/i;", RemoteMessageConst.DATA, "K3", "(LOQ/i;)V", "LiQ/m;", "item", "y3", "(LiQ/m;)V", "Lcom/fuib/android/spot/data/db/entities/ExternalCard;", "externalCard", "", "cvv", "u3", "(Lcom/fuib/android/spot/data/db/entities/ExternalCard;[C)V", "L3", "F3", "Ljava/lang/Class;", "I1", "()Ljava/lang/Class;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "M1", "O1", "onPause", "onDestroyView", "LzP/n;", "l1", "()LzP/n;", "Lcom/fuib/android/spot/presentation/common/widget/h;", "D", "Lcom/fuib/android/spot/presentation/common/widget/h;", "r3", "()Lcom/fuib/android/spot/presentation/common/widget/h;", "setCardPromptHelper", "(Lcom/fuib/android/spot/presentation/common/widget/h;)V", "cardPromptHelper", "Lcom/fuib/android/spot/presentation/common/widget/t;", "E", "Lcom/fuib/android/spot/presentation/common/widget/t;", "t3", "()Lcom/fuib/android/spot/presentation/common/widget/t;", "setScrollOrchestrator", "(Lcom/fuib/android/spot/presentation/common/widget/t;)V", "scrollOrchestrator", "", "H", "Ljava/lang/String;", "cardPrompt", "Lab/j;", "L", "Lab/j;", "cardScanner", "LOQ/d;", "M", "LOQ/d;", "adapter", "Lcom/fuib/android/spot/presentation/tab/transfers/selectSrc/TransfersSrcFragment$a;", "Q", "Lcom/fuib/android/spot/presentation/tab/transfers/selectSrc/TransfersSrcFragment$a;", "inputCardDelegate", "Landroidx/recyclerview/widget/RecyclerView;", "V", "Landroidx/recyclerview/widget/RecyclerView;", "suggestionsList", "Landroid/widget/PopupWindow;", "W", "Landroid/widget/PopupWindow;", "popup", "Lkd/V;", "X", "Lkotlin/properties/ReadOnlyProperty;", "s3", "()Lkd/V;", "contentBinding", "Y", "a", "b", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTransfersSrcFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransfersSrcFragment.kt\ncom/fuib/android/spot/presentation/tab/transfers/selectSrc/TransfersSrcFragment\n+ 2 BackdropFragment.kt\ncom/fuib/android/spot/presentation/common/form/BackdropFragment\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 MultiLetCheckNull.kt\nio/multifunctions/MultiLetCheckNullKt\n*L\n1#1,282:1\n76#2:283\n1#3:284\n14#4,4:285\n*S KotlinDebug\n*F\n+ 1 TransfersSrcFragment.kt\ncom/fuib/android/spot/presentation/tab/transfers/selectSrc/TransfersSrcFragment\n*L\n50#1:283\n180#1:285,4\n*E\n"})
/* loaded from: classes3.dex */
public final class TransfersSrcFragment extends BackdropFragment<s> {

    /* renamed from: D, reason: collision with root package name and from kotlin metadata */
    public h cardPromptHelper;

    /* renamed from: E, reason: collision with root package name and from kotlin metadata */
    public t scrollOrchestrator;

    /* renamed from: H, reason: collision with root package name and from kotlin metadata */
    public String cardPrompt;

    /* renamed from: M, reason: collision with root package name and from kotlin metadata */
    public OQ.d adapter;

    /* renamed from: V, reason: collision with root package name and from kotlin metadata */
    public RecyclerView suggestionsList;

    /* renamed from: W, reason: collision with root package name and from kotlin metadata */
    public PopupWindow popup;

    /* renamed from: Z, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f132341Z = {Reflection.property1(new PropertyReference1Impl(TransfersSrcFragment.class, "contentBinding", "getContentBinding()Lcom/fuib/android/spot/databinding/FragmentTransferSrcCardsBinding;", 0))};

    /* renamed from: Y, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: L, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final C14065j cardScanner = new C14065j(this);

    /* renamed from: Q, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final a inputCardDelegate = new a();

    /* renamed from: X, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final ReadOnlyProperty contentBinding = l2(Reflection.getOrCreateKotlinClass(C21414V.class));

    /* compiled from: TransfersSrcFragment.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/transfers/selectSrc/TransfersSrcFragment$a;", "LOQ/k;", "Landroid/widget/LinearLayout;", "Lcom/fuib/android/spot/presentation/common/widget/cardInput/CompositeCardInputLayout;", "<init>", "(Lcom/fuib/android/spot/presentation/tab/transfers/selectSrc/TransfersSrcFragment;)V", "Landroid/view/View;", "view", "", "a", "(Landroid/view/View;)V", "", "c", "()I", "", "b", "()Z", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class a extends k<LinearLayout, CompositeCardInputLayout> {

        /* compiled from: TransfersSrcFragment.kt */
        @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J+\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/fuib/android/spot/presentation/tab/transfers/selectSrc/TransfersSrcFragment$a$a", "Lcom/fuib/android/spot/presentation/common/widget/cardInput/CompositeCardInputLayout$a;", "", "number", "exp", "cvv", "", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        /* renamed from: com.fuib.android.spot.presentation.tab.transfers.selectSrc.TransfersSrcFragment$a$a, reason: collision with other inner class name */
        public static final class C4059a implements CompositeCardInputLayout.a {

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ TransfersSrcFragment f132352a;

            public C4059a(TransfersSrcFragment transfersSrcFragment) {
                this.f132352a = transfersSrcFragment;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.fuib.android.spot.presentation.common.widget.cardInput.CompositeCardInputLayout.a
            public void a(String number, String exp, String cvv) {
                Intrinsics.checkNotNullParameter(number, "number");
                if (exp == null || cvv == null) {
                    H.c("TransfersSrcFragment", "exp or cvv is missed, exp? " + (exp == null) + ", cvv? " + (cvv == null), null, 4, null);
                    return;
                }
                CompositeCardInputLayout compositeCardInputLayoutD = this.f132352a.inputCardDelegate.d();
                if (compositeCardInputLayoutD != null) {
                    compositeCardInputLayoutD.clearFocus();
                }
                this.f132352a.h1();
                s sVar = (s) this.f132352a.H1();
                char[] charArray = exp.toCharArray();
                Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
                char[] charArray2 = cvv.toCharArray();
                Intrinsics.checkNotNullExpressionValue(charArray2, "toCharArray(...)");
                sVar.H(number, charArray, charArray2);
                k8.d.INSTANCE.r(d.b.CARD_SOURCE_PROCEED_SUCCESS);
            }
        }

        public a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean m(String str) {
            return C27846l.f187322a.f(str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static final Unit n(final TransfersSrcFragment transfersSrcFragment) {
            ((s) transfersSrcFragment.H1()).O();
            k8.d.INSTANCE.r(d.b.CARD_SCAN_TAP);
            transfersSrcFragment.cardScanner.c(new Function1() { // from class: VQ.p
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return TransfersSrcFragment.a.o(transfersSrcFragment, (C14065j.CardScanResult) obj);
                }
            });
            return Unit.INSTANCE;
        }

        public static final Unit o(TransfersSrcFragment transfersSrcFragment, C14065j.CardScanResult it) {
            Intrinsics.checkNotNullParameter(it, "it");
            CompositeCardInputLayout compositeCardInputLayoutD = transfersSrcFragment.inputCardDelegate.d();
            if (compositeCardInputLayoutD != null) {
                compositeCardInputLayoutD.setScanResult(it.getNumber(), it.getExpirationDate());
            }
            k8.d.INSTANCE.r(d.b.CARD_SCAN_SUCCESS);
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
            CompositeCardInputLayout compositeCardInputLayoutD2 = d();
            if (compositeCardInputLayoutD2 != null) {
                compositeCardInputLayoutD2.setNumberValidation(new Function1() { // from class: VQ.n
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(TransfersSrcFragment.a.m((String) obj));
                    }
                });
            }
            CompositeCardInputLayout compositeCardInputLayoutD3 = d();
            if (compositeCardInputLayoutD3 != null) {
                final TransfersSrcFragment transfersSrcFragment = TransfersSrcFragment.this;
                compositeCardInputLayoutD3.setOnScanRequestedListener(new Function0() { // from class: VQ.o
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TransfersSrcFragment.a.n(transfersSrcFragment);
                    }
                });
            }
            CompositeCardInputLayout compositeCardInputLayoutD4 = d();
            if (compositeCardInputLayoutD4 != null) {
                compositeCardInputLayoutD4.setOnProceedListener(new C4059a(TransfersSrcFragment.this));
            }
            Triple<String, String, String> tripleJ = ((s) TransfersSrcFragment.this.H1()).J();
            if (tripleJ != null) {
                String first = tripleJ.getFirst();
                String second = tripleJ.getSecond();
                String third = tripleJ.getThird();
                if (first != null && (compositeCardInputLayoutD = d()) != null) {
                    compositeCardInputLayoutD.setPredefinedCard(first, second, third);
                }
            }
            OQ.d dVar2 = TransfersSrcFragment.this.adapter;
            if (dVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                dVar2 = null;
            }
            if (dVar2.getData().a().isEmpty()) {
                OQ.d dVar3 = TransfersSrcFragment.this.adapter;
                if (dVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                } else {
                    dVar = dVar3;
                }
                if (dVar.getData().getIsSelectionAvailable()) {
                    i(TransfersSrcFragment.this.getActivity());
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // OQ.j
        public boolean b() {
            return ((s) TransfersSrcFragment.this.H1()).L();
        }

        @Override // OQ.j
        public int c() {
            return s0.item_transfers_payer_card_input_layout;
        }
    }

    /* compiled from: TransfersSrcFragment.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/transfers/selectSrc/TransfersSrcFragment$b;", "", "<init>", "()V", "Lcom/fuib/android/spot/presentation/tab/transfers/selectSrc/TransfersSrcFragment;", "a", "()Lcom/fuib/android/spot/presentation/tab/transfers/selectSrc/TransfersSrcFragment;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* renamed from: com.fuib.android.spot.presentation.tab.transfers.selectSrc.TransfersSrcFragment$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final TransfersSrcFragment a() {
            return new TransfersSrcFragment();
        }

        public Companion() {
        }
    }

    /* compiled from: TransfersSrcFragment.kt */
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

    /* compiled from: TransfersSrcFragment.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0019\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0004¨\u0006\n"}, d2 = {"com/fuib/android/spot/presentation/tab/transfers/selectSrc/TransfersSrcFragment$d", "LDP/b;", "", "onDismiss", "()V", "", "cvv", "a", "([C)V", "onCancel", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d implements b {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ExternalCard f132354b;

        public d(ExternalCard externalCard) {
            this.f132354b = externalCard;
        }

        @Override // DP.b
        public void a(char[] cvv) {
            Intrinsics.checkNotNullParameter(cvv, "cvv");
            k8.d.INSTANCE.r(d.b.FOREIGN_CVV_OK);
            TransfersSrcFragment.this.u3(this.f132354b, cvv);
        }

        @Override // DP.b
        public void onCancel() {
            TransfersSrcFragment.v3(TransfersSrcFragment.this, null, null, 3, null);
        }

        @Override // DP.b
        public void onDismiss() {
            TransfersSrcFragment.v3(TransfersSrcFragment.this, null, null, 3, null);
        }
    }

    /* compiled from: TransfersSrcFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class e extends FunctionReferenceImpl implements Function1<OQ.h, Unit> {
        public e(Object obj) {
            super(1, obj, TransfersSrcFragment.class, "setSelectableSuggestionsState", "setSelectableSuggestionsState(Lcom/fuib/android/spot/presentation/tab/transfers/SelectionSuggestionsState;)V", 0);
        }

        public final void a(OQ.h p02) {
            Intrinsics.checkNotNullParameter(p02, "p0");
            ((TransfersSrcFragment) this.receiver).E3(p02);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OQ.h hVar) {
            a(hVar);
            return Unit.INSTANCE;
        }
    }

    public static final Unit A3(TransfersSrcFragment transfersSrcFragment, InterfaceC19963m it) {
        Intrinsics.checkNotNullParameter(it, "it");
        transfersSrcFragment.y3(it);
        return Unit.INSTANCE;
    }

    public static final void B3(TransfersSrcFragment transfersSrcFragment, Boolean bool) {
        FragmentActivity activity;
        if (bool == null || (activity = transfersSrcFragment.getActivity()) == null) {
            return;
        }
        activity.onBackPressed();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void C3(TransfersSrcFragment transfersSrcFragment, C8463c c8463c) {
        Suggestions suggestions;
        if (c8463c == null || (suggestions = (Suggestions) c8463c.f22010c) == null || !c8463c.e()) {
            return;
        }
        transfersSrcFragment.K3(suggestions);
    }

    public static final void D3(TransfersSrcFragment transfersSrcFragment) {
        transfersSrcFragment.F3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E3(OQ.h state) {
        int i11 = c.$EnumSwitchMapping$0[state.ordinal()];
        int i12 = 8;
        if (i11 != 1) {
            if (i11 == 2) {
                i12 = 0;
            } else if (i11 != 3) {
                throw new NoWhenBranchMatchedException();
            }
        }
        s3().f159739e.setText(getString(u0.transfers_internal_from_summary));
        s3().f159736b.setVisibility(i12);
        s3().f159737c.setVisibility(i12);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void F3() {
        EditText numberInputView;
        EditText numberInputView2;
        CompositeCardInputLayout compositeCardInputLayoutD = this.inputCardDelegate.d();
        if (compositeCardInputLayoutD != null && (numberInputView2 = compositeCardInputLayoutD.getNumberInputView()) != null) {
            numberInputView2.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: VQ.i
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z11) {
                    TransfersSrcFragment.G3(this.f56209a, view, z11);
                }
            });
        }
        CompositeCardInputLayout compositeCardInputLayoutD2 = this.inputCardDelegate.d();
        if (compositeCardInputLayoutD2 != null && (numberInputView = compositeCardInputLayoutD2.getNumberInputView()) != null) {
            numberInputView.setOnClickListener(new View.OnClickListener() { // from class: VQ.j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TransfersSrcFragment.H3(this.f56210a, view);
                }
            });
        }
        CompositeCardInputLayout compositeCardInputLayoutD3 = this.inputCardDelegate.d();
        if (compositeCardInputLayoutD3 != null) {
            compositeCardInputLayoutD3.setOnContentChangedListener(new Function0() { // from class: VQ.k
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TransfersSrcFragment.I3(this.f56211a);
                }
            });
        }
        try {
            ((s) H1()).S().observe(D1(), new InterfaceC14434H() { // from class: VQ.l
                @Override // androidx.view.InterfaceC14434H
                public final void a(Object obj) {
                    TransfersSrcFragment.J3(this.f56212a, (String) obj);
                }
            });
        } catch (IllegalStateException e11) {
            e11.printStackTrace();
        }
    }

    public static final void G3(TransfersSrcFragment transfersSrcFragment, View view, boolean z11) {
        if (z11) {
            transfersSrcFragment.L3();
        }
    }

    public static final void H3(TransfersSrcFragment transfersSrcFragment, View view) {
        transfersSrcFragment.L3();
    }

    public static final Unit I3(TransfersSrcFragment transfersSrcFragment) {
        transfersSrcFragment.L3();
        return Unit.INSTANCE;
    }

    public static final void J3(TransfersSrcFragment transfersSrcFragment, String str) {
        transfersSrcFragment.cardPrompt = str;
        if (str != null) {
            transfersSrcFragment.L3();
        }
    }

    private final void K3(Suggestions data) {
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

    private final void L3() {
        final EditText numberInputView;
        CompositeCardInputLayout compositeCardInputLayoutD = this.inputCardDelegate.d();
        if (compositeCardInputLayoutD == null || (numberInputView = compositeCardInputLayoutD.getNumberInputView()) == null) {
            return;
        }
        numberInputView.post(new Runnable() { // from class: VQ.h
            @Override // java.lang.Runnable
            public final void run() {
                TransfersSrcFragment.M3(this.f56207a, numberInputView);
            }
        });
    }

    public static final void M3(TransfersSrcFragment transfersSrcFragment, EditText editText) {
        FragmentActivity activity = transfersSrcFragment.getActivity();
        if (activity == null || activity.isFinishing()) {
            return;
        }
        h hVarR3 = transfersSrcFragment.r3();
        LayoutInflater layoutInflater = transfersSrcFragment.getLayoutInflater();
        Intrinsics.checkNotNullExpressionValue(layoutInflater, "getLayoutInflater(...)");
        transfersSrcFragment.popup = hVarR3.c(layoutInflater, transfersSrcFragment.popup, editText, transfersSrcFragment.cardPrompt);
    }

    public static /* synthetic */ void v3(TransfersSrcFragment transfersSrcFragment, ExternalCard externalCard, char[] cArr, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            externalCard = null;
        }
        if ((i11 & 2) != 0) {
            cArr = null;
        }
        transfersSrcFragment.u3(externalCard, cArr);
    }

    public static final void w3(TransfersSrcFragment transfersSrcFragment) {
        CompositeCardInputLayout compositeCardInputLayoutD = transfersSrcFragment.inputCardDelegate.d();
        if (compositeCardInputLayoutD != null) {
            compositeCardInputLayoutD.clearFocus();
        }
        transfersSrcFragment.h1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void x3(TransfersSrcFragment transfersSrcFragment, ExternalCard externalCard, char[] cArr) {
        ((s) transfersSrcFragment.H1()).N(externalCard, cArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit z3(TransfersSrcFragment transfersSrcFragment, ExternalCard externalCard) {
        Intrinsics.checkNotNullParameter(externalCard, "externalCard");
        if (((s) transfersSrcFragment.H1()).N(externalCard, null)) {
            return Unit.INSTANCE;
        }
        C15987s.f131562a.r(transfersSrcFragment.getActivity(), externalCard.getNumber(), transfersSrcFragment.new d(externalCard));
        return Unit.INSTANCE;
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    @NotNull
    public Class<s> I1() {
        return s.class;
    }

    @Override // com.fuib.android.spot.presentation.common.form.PrimaryForm, com.fuib.android.spot.presentation.common.fragment.AbstractForm
    public void M1() {
        super.M1();
        s3().f159738d.stopNestedScroll();
        V0();
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    public void O1() {
        n1();
        super.O1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fuib.android.spot.presentation.common.fragment.a
    public FormDescriptor l1() {
        ((s) H1()).M();
        return super.l1();
    }

    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onDestroyView() {
        t3().b(u.INSTANCE.a(), this.suggestionsList);
        super.onDestroyView();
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
        L3();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment, com.fuib.android.spot.presentation.common.fragment.AbstractForm, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        RecyclerView.u recycledViewPool;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        OQ.a aVar = OQ.a.Regular;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.adapter = new OQ.d(contextRequireContext, new Function1() { // from class: VQ.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TransfersSrcFragment.A3(this.f56199a, (InterfaceC19963m) obj);
            }
        }, aVar, this.inputCardDelegate, new e(this));
        ((s) H1()).K().observe(D1(), new InterfaceC14434H() { // from class: VQ.e
            @Override // androidx.view.InterfaceC14434H
            public final void a(Object obj) {
                TransfersSrcFragment.B3(this.f56204a, (Boolean) obj);
            }
        });
        ((s) H1()).T().observe(D1(), new InterfaceC14434H() { // from class: VQ.f
            @Override // androidx.view.InterfaceC14434H
            public final void a(Object obj) {
                TransfersSrcFragment.C3(this.f56205a, (C8463c) obj);
            }
        });
        RecyclerView recyclerView = (RecyclerView) view.findViewById(q0.list_sources);
        this.suggestionsList = recyclerView;
        OQ.d dVar = null;
        if (recyclerView != null && (recycledViewPool = recyclerView.getRecycledViewPool()) != null) {
            OQ.d dVar2 = this.adapter;
            if (dVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                dVar2 = null;
            }
            recycledViewPool.m(dVar2.getWIDGET_ITEM_VIEW_TYPE(), 2);
        }
        RecyclerView recyclerView2 = this.suggestionsList;
        if (recyclerView2 != null) {
            OQ.d dVar3 = this.adapter;
            if (dVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                dVar = dVar3;
            }
            recyclerView2.setAdapter(dVar);
        }
        if (L1()) {
            t3().a(u.INSTANCE.a(), this.suggestionsList);
        }
        RecyclerView recyclerView3 = this.suggestionsList;
        if (recyclerView3 != null) {
            recyclerView3.post(new Runnable() { // from class: VQ.g
                @Override // java.lang.Runnable
                public final void run() {
                    TransfersSrcFragment.D3(this.f56206a);
                }
            });
        }
        R2(((s) H1()).z(getContext()));
    }

    @NotNull
    public final h r3() {
        h hVar = this.cardPromptHelper;
        if (hVar != null) {
            return hVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("cardPromptHelper");
        return null;
    }

    @NotNull
    public C21414V s3() {
        return (C21414V) this.contentBinding.getValue(this, f132341Z[0]);
    }

    @NotNull
    public final t t3() {
        t tVar = this.scrollOrchestrator;
        if (tVar != null) {
            return tVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("scrollOrchestrator");
        return null;
    }

    public final void u3(ExternalCard externalCard, char[] cvv) {
        Handler handler = new Handler();
        handler.post(new Runnable() { // from class: VQ.c
            @Override // java.lang.Runnable
            public final void run() {
                TransfersSrcFragment.w3(this.f56200a);
            }
        });
        Pair pair = new Pair(externalCard, cvv);
        if (pair.getFirst() == null || pair.getSecond() == null) {
            return;
        }
        Object first = pair.getFirst();
        final char[] cArr = (char[]) pair.getSecond();
        final ExternalCard externalCard2 = (ExternalCard) first;
        handler.postDelayed(new Runnable() { // from class: VQ.d
            @Override // java.lang.Runnable
            public final void run() {
                TransfersSrcFragment.x3(this.f56201a, externalCard2, cArr);
            }
        }, 100L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void y3(InterfaceC19963m item) {
        if (item.a()) {
            ((s) H1()).R(item, new Function1() { // from class: VQ.m
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return TransfersSrcFragment.z3(this.f56213a, (ExternalCard) obj);
                }
            });
            return;
        }
        InterfaceC19963m.a aVarC = item.C();
        Integer numValueOf = aVarC != null ? Integer.valueOf(aVarC.getMsgId()) : null;
        if (numValueOf != null) {
            com.fuib.android.spot.presentation.common.fragment.a.q1(this, getResources().getString(numValueOf.intValue()), null, false, null, null, 30, null);
        }
    }
}