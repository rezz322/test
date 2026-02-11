package com.fuib.android.spot.presentation.tab.transfers.selectDst;

import Ib.C8463c;
import N7.q0;
import N7.u0;
import OQ.Suggestions;
import SQ.a;
import SQ.r;
import SQ.t;
import ab.C14065j;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.PopupWindow;
import android.widget.RadioGroup;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.InterfaceC14434H;
import com.fuib.android.spot.presentation.common.form.BackdropFragment;
import com.fuib.android.spot.presentation.common.widget.h;
import com.fuib.android.spot.presentation.tab.transfers.DestinationInputView;
import com.fuib.android.spot.presentation.tab.transfers.selectDst.TransfersDstFragment;
import com.huawei.hms.push.constant.RemoteMessageConst;
import iQ.InterfaceC19963m;
import kd.C21410Q;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import wP.C29075b;
import zP.FormDescriptor;

/* compiled from: TransfersDstFragment.kt */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 x2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001yB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0005J\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0005J\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u0017J\u000f\u0010\u001a\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001a\u0010\u0017J\u000f\u0010\u001b\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001b\u0010\u0017J\u000f\u0010\u001c\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001c\u0010\u0017J\u000f\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u0015H\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\bH\u0002¢\u0006\u0004\b#\u0010\u0005J\u000f\u0010$\u001a\u00020\bH\u0002¢\u0006\u0004\b$\u0010\u0005J\u000f\u0010%\u001a\u00020\bH\u0002¢\u0006\u0004\b%\u0010\u0005J\u000f\u0010&\u001a\u00020\bH\u0002¢\u0006\u0004\b&\u0010\u0005J\u000f\u0010'\u001a\u00020\bH\u0002¢\u0006\u0004\b'\u0010\u0005J\u0015\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00020(H\u0014¢\u0006\u0004\b)\u0010*J!\u0010/\u001a\u00020\b2\u0006\u0010,\u001a\u00020+2\b\u0010.\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\bH\u0016¢\u0006\u0004\b1\u0010\u0005J\u000f\u00102\u001a\u00020\bH\u0016¢\u0006\u0004\b2\u0010\u0005J\u000f\u00103\u001a\u00020\bH\u0016¢\u0006\u0004\b3\u0010\u0005J\u000f\u00104\u001a\u00020\bH\u0016¢\u0006\u0004\b4\u0010\u0005J\u000f\u00105\u001a\u00020\bH\u0016¢\u0006\u0004\b5\u0010\u0005R\"\u0010=\u001a\u0002068\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u0016\u0010A\u001a\u00020>8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010E\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010I\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010L\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0018\u0010N\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010KR\u0018\u0010P\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010KR\u0018\u0010R\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010KR\u0018\u0010T\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010KR\u0018\u0010V\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010KR\u0018\u0010X\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010KR\u0014\u0010\\\u001a\u00020Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u0014\u0010`\u001a\u00020]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\u0016\u0010d\u001a\u00020a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010h\u001a\u00020e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bf\u0010gR\u0016\u0010j\u001a\u00020e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bi\u0010gR\u0016\u0010l\u001a\u00020e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bk\u0010gR\u0016\u0010n\u001a\u00020e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bm\u0010gR\u0016\u0010o\u001a\u00020e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010gR\u0016\u0010q\u001a\u00020e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bp\u0010gR\u001b\u0010w\u001a\u00020r8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bs\u0010t\u001a\u0004\bu\u0010v¨\u0006z"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/transfers/selectDst/TransfersDstFragment;", "Lcom/fuib/android/spot/presentation/common/form/BackdropFragment;", "LSQ/r;", "", "<init>", "()V", "LOQ/i;", RemoteMessageConst.DATA, "", "P3", "(LOQ/i;)V", "LOQ/h;", "state", "M3", "(LOQ/h;)V", "T3", "LiQ/m;", "item", "y3", "(LiQ/m;)V", "x3", "", "V3", "()Z", "s3", "t3", "u3", "w3", "v3", "", "r3", "()Ljava/lang/String;", "isNeedToShow", "S3", "(Z)V", "Q3", "N3", "W3", "R3", "O3", "Ljava/lang/Class;", "I1", "()Ljava/lang/Class;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "G2", "onResume", "onPause", "M1", "O1", "Lcom/fuib/android/spot/presentation/common/widget/h;", "D", "Lcom/fuib/android/spot/presentation/common/widget/h;", "p3", "()Lcom/fuib/android/spot/presentation/common/widget/h;", "setCardPromptHelper", "(Lcom/fuib/android/spot/presentation/common/widget/h;)V", "cardPromptHelper", "LOQ/d;", "E", "LOQ/d;", "adapter", "Landroid/widget/PopupWindow;", "H", "Landroid/widget/PopupWindow;", "popup", "Landroidx/recyclerview/widget/RecyclerView;", "L", "Landroidx/recyclerview/widget/RecyclerView;", "destinationsList", "M", "Ljava/lang/String;", "paymentPurpose", "Q", "outerMfo", "V", "receiverName", "W", "receiverTaxId", "X", "receiverPassport", "Y", "currentInput", "Z", "cardPrompt", "LSQ/a;", "B1", "LSQ/a;", "inputRule", "Lab/j;", "C1", "Lab/j;", "cardScanner", "LOQ/b;", "D1", "LOQ/b;", "cardAccountInputDelegate", "Landroid/animation/ObjectAnimator;", "E1", "Landroid/animation/ObjectAnimator;", "errorInputAnimator", "F1", "errorMFOAnimator", "G1", "errorReceiverNameAnimator", "H1", "errorTaxIdAnimator", "errorPassportAnimator", "J1", "errorPaymentPurposeAnimator", "Lkd/Q;", "K1", "Lkotlin/properties/ReadOnlyProperty;", "q3", "()Lkd/Q;", "contentBinding", "L1", "a", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated(message = "Remove after new payments flow being finished")
@SourceDebugExtension({"SMAP\nTransfersDstFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransfersDstFragment.kt\ncom/fuib/android/spot/presentation/tab/transfers/selectDst/TransfersDstFragment\n+ 2 BackdropFragment.kt\ncom/fuib/android/spot/presentation/common/form/BackdropFragment\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,391:1\n76#2:392\n1#3:393\n*S KotlinDebug\n*F\n+ 1 TransfersDstFragment.kt\ncom/fuib/android/spot/presentation/tab/transfers/selectDst/TransfersDstFragment\n*L\n61#1:392\n*E\n"})
/* loaded from: classes3.dex */
public final class TransfersDstFragment extends BackdropFragment<r> {

    /* renamed from: D, reason: collision with root package name and from kotlin metadata */
    public h cardPromptHelper;

    /* renamed from: D1, reason: collision with root package name and from kotlin metadata */
    public OQ.b cardAccountInputDelegate;

    /* renamed from: E, reason: collision with root package name and from kotlin metadata */
    public OQ.d adapter;

    /* renamed from: E1, reason: collision with root package name and from kotlin metadata */
    public ObjectAnimator errorInputAnimator;

    /* renamed from: F1, reason: collision with root package name and from kotlin metadata */
    public ObjectAnimator errorMFOAnimator;

    /* renamed from: G1, reason: collision with root package name and from kotlin metadata */
    public ObjectAnimator errorReceiverNameAnimator;

    /* renamed from: H, reason: collision with root package name and from kotlin metadata */
    public PopupWindow popup;

    /* renamed from: H1, reason: collision with root package name and from kotlin metadata */
    public ObjectAnimator errorTaxIdAnimator;

    /* renamed from: I1, reason: collision with root package name and from kotlin metadata */
    public ObjectAnimator errorPassportAnimator;

    /* renamed from: J1, reason: collision with root package name and from kotlin metadata */
    public ObjectAnimator errorPaymentPurposeAnimator;

    /* renamed from: L, reason: collision with root package name and from kotlin metadata */
    public RecyclerView destinationsList;

    /* renamed from: M, reason: collision with root package name and from kotlin metadata */
    public String paymentPurpose;

    /* renamed from: Q, reason: collision with root package name and from kotlin metadata */
    public String outerMfo;

    /* renamed from: V, reason: collision with root package name and from kotlin metadata */
    public String receiverName;

    /* renamed from: W, reason: collision with root package name and from kotlin metadata */
    public String receiverTaxId;

    /* renamed from: X, reason: collision with root package name and from kotlin metadata */
    public String receiverPassport;

    /* renamed from: Y, reason: collision with root package name and from kotlin metadata */
    public String currentInput;

    /* renamed from: Z, reason: collision with root package name and from kotlin metadata */
    public String cardPrompt;

    /* renamed from: M1, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f132295M1 = {Reflection.property1(new PropertyReference1Impl(TransfersDstFragment.class, "contentBinding", "getContentBinding()Lcom/fuib/android/spot/databinding/FragmentTransferDstBinding;", 0))};

    /* renamed from: L1, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: B1, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final a inputRule = new a();

    /* renamed from: C1, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final C14065j cardScanner = new C14065j(this);

    /* renamed from: K1, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final ReadOnlyProperty contentBinding = l2(Reflection.getOrCreateKotlinClass(C21410Q.class));

    /* compiled from: TransfersDstFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/transfers/selectDst/TransfersDstFragment$a;", "", "<init>", "()V", "Lcom/fuib/android/spot/presentation/tab/transfers/selectDst/TransfersDstFragment;", "a", "()Lcom/fuib/android/spot/presentation/tab/transfers/selectDst/TransfersDstFragment;", "", "DONT_HAVE_TAX_ID", "Ljava/lang/String;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* renamed from: com.fuib.android.spot.presentation.tab.transfers.selectDst.TransfersDstFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final TransfersDstFragment a() {
            return new TransfersDstFragment();
        }

        public Companion() {
        }
    }

    /* compiled from: TransfersDstFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {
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

    /* compiled from: TransfersDstFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class c extends FunctionReferenceImpl implements Function1<InterfaceC19963m, Unit> {
        public c(Object obj) {
            super(1, obj, TransfersDstFragment.class, "onDstSelected", "onDstSelected(Lcom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/itemVo/Item;)V", 0);
        }

        public final void a(InterfaceC19963m p02) {
            Intrinsics.checkNotNullParameter(p02, "p0");
            ((TransfersDstFragment) this.receiver).y3(p02);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC19963m interfaceC19963m) {
            a(interfaceC19963m);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: TransfersDstFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class d extends FunctionReferenceImpl implements Function1<OQ.h, Unit> {
        public d(Object obj) {
            super(1, obj, TransfersDstFragment.class, "setSelectableSuggestionsState", "setSelectableSuggestionsState(Lcom/fuib/android/spot/presentation/tab/transfers/SelectionSuggestionsState;)V", 0);
        }

        public final void a(OQ.h p02) {
            Intrinsics.checkNotNullParameter(p02, "p0");
            ((TransfersDstFragment) this.receiver).M3(p02);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OQ.h hVar) {
            a(hVar);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: TransfersDstFragment.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\u0010\b\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\f\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ1\u0010\u000f\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"com/fuib/android/spot/presentation/tab/transfers/selectDst/TransfersDstFragment$e", "Landroid/text/TextWatcher;", "Landroid/text/Editable;", "s", "", "afterTextChanged", "(Landroid/text/Editable;)V", "", "", "start", "count", "after", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "before", "onTextChanged", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class e implements TextWatcher {
        public e() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
            TransfersDstFragment.this.q3().f159688i.setText(String.valueOf(s11 != null ? Integer.valueOf(s11.length()) : null));
        }
    }

    /* compiled from: TransfersDstFragment.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J1\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ1\u0010\f\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\nJ\u0019\u0010\u000e\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"com/fuib/android/spot/presentation/tab/transfers/selectDst/TransfersDstFragment$f", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "(Landroid/text/Editable;)V", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class f implements TextWatcher {
        public f() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            if (StringsKt.equals$default(s11 != null ? s11.toString() : null, "0000000000", false, 2, null) && TransfersDstFragment.this.q3().f159701v.getCheckedRadioButtonId() == TransfersDstFragment.this.q3().f159674A.getId() && TransfersDstFragment.this.q3().f159685f.isShown()) {
                TransfersDstFragment.this.q3().f159684e.setVisibility(0);
                TransfersDstFragment.this.q3().f159693n.requestFocus();
                return;
            }
            TransfersDstFragment.this.q3().f159684e.setVisibility(8);
            Editable text = TransfersDstFragment.this.q3().f159693n.getText();
            if (text != null) {
                text.clear();
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    public static final void A3(TransfersDstFragment transfersDstFragment, View view) {
        transfersDstFragment.T3();
    }

    public static final Unit B3(TransfersDstFragment transfersDstFragment, boolean z11, String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        h hVarP3 = transfersDstFragment.p3();
        LayoutInflater layoutInflater = transfersDstFragment.getLayoutInflater();
        Intrinsics.checkNotNullExpressionValue(layoutInflater, "getLayoutInflater(...)");
        PopupWindow popupWindow = transfersDstFragment.popup;
        DestinationInputView inputDstNumber = transfersDstFragment.q3().f159691l;
        Intrinsics.checkNotNullExpressionValue(inputDstNumber, "inputDstNumber");
        transfersDstFragment.popup = hVarP3.c(layoutInflater, popupWindow, inputDstNumber, transfersDstFragment.cardPrompt);
        transfersDstFragment.q3().f159682c.setEnabled(z11);
        transfersDstFragment.currentInput = value;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit C3(TransfersDstFragment transfersDstFragment, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((r) transfersDstFragment.H1()).N(it);
        return Unit.INSTANCE;
    }

    public static final Unit D3(TransfersDstFragment transfersDstFragment, boolean z11, String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        transfersDstFragment.q3().f159682c.setEnabled(z11);
        transfersDstFragment.currentInput = value;
        transfersDstFragment.S3(z11);
        return Unit.INSTANCE;
    }

    public static final void E3(TransfersDstFragment transfersDstFragment, VQ.a aVar) {
        if (aVar != null) {
            OQ.b bVar = transfersDstFragment.cardAccountInputDelegate;
            if (bVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cardAccountInputDelegate");
                bVar = null;
            }
            bVar.m(aVar);
        }
    }

    public static final void F3(TransfersDstFragment transfersDstFragment, View view) {
        if (transfersDstFragment.V3()) {
            transfersDstFragment.x3();
        }
    }

    public static final void G3(TransfersDstFragment transfersDstFragment, RadioGroup radioGroup, int i11) {
        if (i11 == transfersDstFragment.q3().f159675B.getId() && transfersDstFragment.q3().f159692m.hasFocus()) {
            transfersDstFragment.q3().f159692m.clearFocus();
            Editable text = transfersDstFragment.q3().f159692m.getText();
            if (text != null) {
                text.clear();
            }
        }
        if (i11 == transfersDstFragment.q3().f159674A.getId()) {
            transfersDstFragment.q3().f159692m.requestFocus();
            AppCompatEditText inputMfoAnother = transfersDstFragment.q3().f159692m;
            Intrinsics.checkNotNullExpressionValue(inputMfoAnother, "inputMfoAnother");
            transfersDstFragment.x1(inputMfoAnother);
        }
        transfersDstFragment.N3();
        transfersDstFragment.Q3();
        transfersDstFragment.q3().f159686g.setVisibility(0);
        String string = i11 == transfersDstFragment.q3().f159674A.getId() ? transfersDstFragment.getString(u0._39_ninja_a2mfo_payment_purpose) : transfersDstFragment.getString(u0._40_ninja_a2fuid_payment_purpose);
        Intrinsics.checkNotNull(string);
        transfersDstFragment.q3().f159694o.setText(string);
    }

    public static final void H3(TransfersDstFragment transfersDstFragment, View view, boolean z11) {
        if (z11) {
            transfersDstFragment.q3().f159674A.setChecked(true);
        }
    }

    public static final void I3(TransfersDstFragment transfersDstFragment, String str) {
        transfersDstFragment.cardPrompt = str;
        if (str != null) {
            if (!transfersDstFragment.q3().f159691l.hasFocus() || transfersDstFragment.q3().f159691l.getVisibility() != 0) {
                str = null;
            }
            if (str != null) {
                h hVarP3 = transfersDstFragment.p3();
                LayoutInflater layoutInflater = transfersDstFragment.getLayoutInflater();
                Intrinsics.checkNotNullExpressionValue(layoutInflater, "getLayoutInflater(...)");
                PopupWindow popupWindow = transfersDstFragment.popup;
                DestinationInputView inputDstNumber = transfersDstFragment.q3().f159691l;
                Intrinsics.checkNotNullExpressionValue(inputDstNumber, "inputDstNumber");
                transfersDstFragment.popup = hVarP3.c(layoutInflater, popupWindow, inputDstNumber, transfersDstFragment.cardPrompt);
            }
        }
    }

    public static final void J3(TransfersDstFragment transfersDstFragment, View view, boolean z11) {
        String str = transfersDstFragment.cardPrompt;
        if (str != null) {
            if (!z11) {
                str = null;
            }
            if (str != null) {
                h hVarP3 = transfersDstFragment.p3();
                LayoutInflater layoutInflater = transfersDstFragment.getLayoutInflater();
                Intrinsics.checkNotNullExpressionValue(layoutInflater, "getLayoutInflater(...)");
                PopupWindow popupWindow = transfersDstFragment.popup;
                DestinationInputView inputDstNumber = transfersDstFragment.q3().f159691l;
                Intrinsics.checkNotNullExpressionValue(inputDstNumber, "inputDstNumber");
                transfersDstFragment.popup = hVarP3.c(layoutInflater, popupWindow, inputDstNumber, transfersDstFragment.cardPrompt);
            }
        }
    }

    public static final void K3(TransfersDstFragment transfersDstFragment, View view) {
        h hVarP3 = transfersDstFragment.p3();
        LayoutInflater layoutInflater = transfersDstFragment.getLayoutInflater();
        Intrinsics.checkNotNullExpressionValue(layoutInflater, "getLayoutInflater(...)");
        PopupWindow popupWindow = transfersDstFragment.popup;
        DestinationInputView inputDstNumber = transfersDstFragment.q3().f159691l;
        Intrinsics.checkNotNullExpressionValue(inputDstNumber, "inputDstNumber");
        transfersDstFragment.popup = hVarP3.c(layoutInflater, popupWindow, inputDstNumber, transfersDstFragment.cardPrompt);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void L3(TransfersDstFragment transfersDstFragment, C8463c c8463c) {
        Suggestions suggestions;
        if (c8463c == null || (suggestions = (Suggestions) c8463c.f22010c) == null) {
            return;
        }
        if (suggestions.a().size() != 0 || c8463c.d()) {
            transfersDstFragment.P3(suggestions);
        } else {
            transfersDstFragment.I2();
        }
    }

    private final void N3() {
        if (q3().f159701v.getCheckedRadioButtonId() == q3().f159674A.getId() && q3().f159700u.isShown()) {
            q3().f159687h.setVisibility(0);
            q3().f159685f.setVisibility(0);
        } else {
            q3().f159687h.setVisibility(8);
            q3().f159685f.setVisibility(8);
            Editable text = q3().f159696q.getText();
            if (text != null) {
                text.clear();
            }
            Editable text2 = q3().f159695p.getText();
            if (text2 != null) {
                text2.clear();
            }
        }
        W3();
    }

    private final void O3() {
        this.errorInputAnimator = C29075b.c(q3().f159691l);
        this.errorMFOAnimator = C29075b.c(q3().f159700u);
        this.errorPaymentPurposeAnimator = C29075b.c(q3().f159686g);
        this.errorReceiverNameAnimator = C29075b.c(q3().f159687h);
        this.errorTaxIdAnimator = C29075b.c(q3().f159685f);
        this.errorPassportAnimator = C29075b.c(q3().f159684e);
    }

    private final void Q3() {
        q3().f159694o.addTextChangedListener(new e());
    }

    private final void R3() {
        q3().f159695p.addTextChangedListener(new f());
    }

    public static final Unit U3(TransfersDstFragment transfersDstFragment, C14065j.CardScanResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        OQ.b bVar = transfersDstFragment.cardAccountInputDelegate;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cardAccountInputDelegate");
            bVar = null;
        }
        bVar.m(VQ.a.CARD);
        transfersDstFragment.q3().f159691l.setText(it.getNumber());
        return Unit.INSTANCE;
    }

    private final boolean V3() {
        if (!q3().f159700u.isShown() && !s3()) {
            return true;
        }
        ObjectAnimator objectAnimator = null;
        ObjectAnimator objectAnimator2 = null;
        ObjectAnimator objectAnimator3 = null;
        ObjectAnimator objectAnimator4 = null;
        ObjectAnimator objectAnimator5 = null;
        if (q3().f159701v.getCheckedRadioButtonId() == -1 || (q3().f159701v.getCheckedRadioButtonId() == q3().f159674A.getId() && StringsKt.isBlank(String.valueOf(q3().f159692m.getText())))) {
            ObjectAnimator objectAnimator6 = this.errorMFOAnimator;
            if (objectAnimator6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("errorMFOAnimator");
            } else {
                objectAnimator = objectAnimator6;
            }
            objectAnimator.start();
            return false;
        }
        if (q3().f159701v.getCheckedRadioButtonId() == q3().f159674A.getId()) {
            if (u3()) {
                ObjectAnimator objectAnimator7 = this.errorReceiverNameAnimator;
                if (objectAnimator7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("errorReceiverNameAnimator");
                } else {
                    objectAnimator2 = objectAnimator7;
                }
                objectAnimator2.start();
                q3().f159696q.requestFocus();
                return false;
            }
            if (w3() || String.valueOf(q3().f159695p.getText()).length() < 8) {
                ObjectAnimator objectAnimator8 = this.errorTaxIdAnimator;
                if (objectAnimator8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("errorTaxIdAnimator");
                } else {
                    objectAnimator4 = objectAnimator8;
                }
                objectAnimator4.start();
                q3().f159695p.requestFocus();
                return false;
            }
            if (q3().f159684e.isShown() && v3()) {
                ObjectAnimator objectAnimator9 = this.errorPassportAnimator;
                if (objectAnimator9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("errorPassportAnimator");
                } else {
                    objectAnimator3 = objectAnimator9;
                }
                objectAnimator3.start();
                q3().f159693n.requestFocus();
                return false;
            }
        }
        if (!t3()) {
            this.paymentPurpose = String.valueOf(q3().f159694o.getText());
            this.outerMfo = StringsKt.isBlank(String.valueOf(q3().f159692m.getText())) ? null : String.valueOf(q3().f159692m.getText());
            this.receiverName = StringsKt.isBlank(String.valueOf(q3().f159696q.getText())) ? null : String.valueOf(q3().f159696q.getText());
            this.receiverTaxId = StringsKt.isBlank(String.valueOf(q3().f159695p.getText())) ? null : String.valueOf(q3().f159695p.getText());
            this.receiverPassport = StringsKt.isBlank(String.valueOf(q3().f159693n.getText())) ? null : r3();
            return true;
        }
        ObjectAnimator objectAnimator10 = this.errorPaymentPurposeAnimator;
        if (objectAnimator10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorPaymentPurposeAnimator");
        } else {
            objectAnimator5 = objectAnimator10;
        }
        objectAnimator5.start();
        q3().f159694o.requestFocus();
        return false;
    }

    private final void W3() {
        if (q3().f159701v.getCheckedRadioButtonId() == q3().f159674A.getId() && q3().f159685f.isShown() && Intrinsics.areEqual(String.valueOf(q3().f159695p.getText()), "0000000000")) {
            q3().f159684e.setVisibility(0);
            return;
        }
        q3().f159684e.setVisibility(8);
        Editable text = q3().f159693n.getText();
        if (text != null) {
            text.clear();
        }
    }

    private final boolean u3() {
        return StringsKt.isBlank(String.valueOf(q3().f159696q.getText()));
    }

    private final boolean v3() {
        return StringsKt.isBlank(String.valueOf(q3().f159693n.getText()));
    }

    private final boolean w3() {
        return StringsKt.isBlank(String.valueOf(q3().f159695p.getText()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void x3() {
        Context context;
        String string;
        boolean zL2;
        String str = this.paymentPurpose;
        if (str == null || (context = getContext()) == null || (string = context.getString(u0.mfo_pumb)) == null) {
            return;
        }
        ObjectAnimator objectAnimator = null;
        if (q3().f159701v.getCheckedRadioButtonId() == q3().f159675B.getId() || Intrinsics.areEqual(this.outerMfo, string)) {
            zL2 = ((r) H1()).L(this.currentInput, str, true, string, (112 & 16) != 0 ? null : null, (112 & 32) != 0 ? null : null, (112 & 64) != 0 ? null : null);
        } else {
            String str2 = this.outerMfo;
            if (str2 == null) {
                return;
            }
            r rVar = (r) H1();
            String str3 = this.currentInput;
            String str4 = this.receiverName;
            String str5 = this.receiverTaxId;
            String str6 = this.receiverPassport;
            zL2 = rVar.L(str3, str, false, str2, str4, str5, str6 != null ? StringsKt.trim((CharSequence) str6).toString() : null);
        }
        if (zL2) {
            return;
        }
        ObjectAnimator objectAnimator2 = this.errorInputAnimator;
        if (objectAnimator2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorInputAnimator");
        } else {
            objectAnimator = objectAnimator2;
        }
        objectAnimator.start();
    }

    public static final Unit z3(TransfersDstFragment transfersDstFragment) {
        OQ.b bVar = transfersDstFragment.cardAccountInputDelegate;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cardAccountInputDelegate");
            bVar = null;
        }
        bVar.m(VQ.a.CARD);
        return Unit.INSTANCE;
    }

    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment
    public void G2() {
        b1().i(FormDescriptor.MAIN);
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    @NotNull
    public Class<r> I1() {
        return r.class;
    }

    @Override // com.fuib.android.spot.presentation.common.form.PrimaryForm, com.fuib.android.spot.presentation.common.fragment.AbstractForm
    public void M1() {
        super.M1();
        V0();
    }

    public final void M3(OQ.h state) {
        int i11 = b.$EnumSwitchMapping$0[state.ordinal()];
        int i12 = 8;
        if (i11 != 1) {
            if (i11 == 2) {
                i12 = 0;
            } else if (i11 != 3) {
                throw new NoWhenBranchMatchedException();
            }
        }
        q3().f159689j.setVisibility(i12);
        q3().f159690k.setVisibility(i12);
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    public void O1() {
        n1();
        super.O1();
    }

    public final void P3(Suggestions data) {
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

    public final void S3(boolean isNeedToShow) {
        q3().f159700u.setVisibility(isNeedToShow ? 0 : 8);
        if (isNeedToShow && q3().f159701v.getCheckedRadioButtonId() != -1) {
            q3().f159686g.setVisibility(0);
        }
        if (!isNeedToShow) {
            q3().f159686g.setVisibility(8);
        }
        N3();
    }

    public final void T3() {
        this.cardScanner.c(new Function1() { // from class: SQ.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TransfersDstFragment.U3(this.f50878a, (C14065j.CardScanResult) obj);
            }
        });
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
        h hVarP3 = p3();
        LayoutInflater layoutInflater = getLayoutInflater();
        Intrinsics.checkNotNullExpressionValue(layoutInflater, "getLayoutInflater(...)");
        PopupWindow popupWindow = this.popup;
        DestinationInputView inputDstNumber = q3().f159691l;
        Intrinsics.checkNotNullExpressionValue(inputDstNumber, "inputDstNumber");
        this.popup = hVarP3.c(layoutInflater, popupWindow, inputDstNumber, this.cardPrompt);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fuib.android.spot.presentation.common.form.BackdropFragment, com.fuib.android.spot.presentation.common.fragment.AbstractForm, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        t tVarQ = ((r) H1()).Q();
        boolean isExternalAccDstAvailable = tVarQ.getIsExternalAccDstAvailable();
        boolean isUahCurrency = tVarQ.getIsUahCurrency();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.adapter = new OQ.d(contextRequireContext, new c(this), null, null, new d(this), 12, null);
        p3().b(new Function0() { // from class: SQ.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TransfersDstFragment.z3(this.f50874a);
            }
        });
        ((r) H1()).I().observe(D1(), new InterfaceC14434H() { // from class: SQ.j
            @Override // androidx.view.InterfaceC14434H
            public final void a(Object obj) {
                TransfersDstFragment.I3(this.f50882a, (String) obj);
            }
        });
        q3().f159691l.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: SQ.k
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z11) {
                TransfersDstFragment.J3(this.f50883a, view2, z11);
            }
        });
        q3().f159691l.setOnClickListener(new View.OnClickListener() { // from class: SQ.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TransfersDstFragment.K3(this.f50884a, view2);
            }
        });
        ((r) H1()).O().observe(D1(), new InterfaceC14434H() { // from class: SQ.m
            @Override // androidx.view.InterfaceC14434H
            public final void a(Object obj) {
                TransfersDstFragment.L3(this.f50885a, (C8463c) obj);
            }
        });
        RecyclerView recyclerView = (RecyclerView) view.findViewById(q0.list_destinations);
        this.destinationsList = recyclerView;
        OQ.b bVar = null;
        if (recyclerView != null) {
            OQ.d dVar = this.adapter;
            if (dVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                dVar = null;
            }
            recyclerView.setAdapter(dVar);
        }
        O3();
        int iC2 = this.inputRule.c(isUahCurrency);
        q3().f159691l.setVisibility(iC2);
        q3().f159682c.setVisibility(iC2);
        q3().f159683d.setVisibility(iC2);
        q3().f159683d.setOnClickListener(new View.OnClickListener() { // from class: SQ.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TransfersDstFragment.A3(this.f50886a, view2);
            }
        });
        DestinationInputView inputDstNumber = q3().f159691l;
        Intrinsics.checkNotNullExpressionValue(inputDstNumber, "inputDstNumber");
        this.cardAccountInputDelegate = new OQ.b(inputDstNumber, this.inputRule.b(isUahCurrency, new Function2() { // from class: SQ.o
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return TransfersDstFragment.B3(this.f50887a, ((Boolean) obj).booleanValue(), (String) obj2);
            }
        }), new Function1() { // from class: SQ.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TransfersDstFragment.C3(this.f50875a, (String) obj);
            }
        }, this.inputRule.a(isUahCurrency, isExternalAccDstAvailable, new Function2() { // from class: SQ.d
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return TransfersDstFragment.D3(this.f50876a, ((Boolean) obj).booleanValue(), (String) obj2);
            }
        }));
        DestinationInputView destinationInputView = q3().f159691l;
        OQ.b bVar2 = this.cardAccountInputDelegate;
        if (bVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cardAccountInputDelegate");
        } else {
            bVar = bVar2;
        }
        destinationInputView.setPasteListener(bVar);
        ((r) H1()).H().observe(D1(), new InterfaceC14434H() { // from class: SQ.e
            @Override // androidx.view.InterfaceC14434H
            public final void a(Object obj) {
                TransfersDstFragment.E3(this.f50877a, (VQ.a) obj);
            }
        });
        q3().f159682c.setOnClickListener(new View.OnClickListener() { // from class: SQ.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TransfersDstFragment.F3(this.f50879a, view2);
            }
        });
        q3().f159701v.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: SQ.h
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i11) {
                TransfersDstFragment.G3(this.f50880a, radioGroup, i11);
            }
        });
        R3();
        q3().f159692m.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: SQ.i
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z11) {
                TransfersDstFragment.H3(this.f50881a, view2, z11);
            }
        });
        S2(true, getString(u0.cancel_payment_flow_msg), getString(u0._368_operation_cancel_dialog_body));
    }

    @NotNull
    public final h p3() {
        h hVar = this.cardPromptHelper;
        if (hVar != null) {
            return hVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("cardPromptHelper");
        return null;
    }

    @NotNull
    public C21410Q q3() {
        return (C21410Q) this.contentBinding.getValue(this, f132295M1[0]);
    }

    public final String r3() {
        return StringsKt.replace$default(String.valueOf(q3().f159693n.getText()), " ", "", false, 4, (Object) null);
    }

    public final boolean s3() {
        String str = this.currentInput;
        return str == null || str.length() == 0;
    }

    public final boolean t3() {
        return StringsKt.isBlank(String.valueOf(q3().f159694o.getText()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void y3(InterfaceC19963m item) {
        ((r) H1()).K(item);
    }
}