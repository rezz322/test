package com.fuib.android.spot.presentation.tab.chat_confirm;

import Ib.C8463c;
import N7.n0;
import ZP.e;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.view.InterfaceC14434H;
import com.fuib.android.spot.data.util.v;
import com.fuib.android.spot.presentation.common.form.PrimaryForm;
import com.fuib.android.spot.presentation.common.fragment.a;
import com.fuib.android.spot.presentation.tab.chat_confirm.ChatConfirmFragment;
import com.huawei.hms.support.api.entity.core.CommonCode;
import j8.H;
import kd.C21433h;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ChatConfirmFragment.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001e2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0019\u0010\u0004R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006 "}, d2 = {"Lcom/fuib/android/spot/presentation/tab/chat_confirm/ChatConfirmFragment;", "Lcom/fuib/android/spot/presentation/common/form/PrimaryForm;", "LZP/e;", "<init>", "()V", "Landroid/content/Intent;", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "", "a2", "(Landroid/content/Intent;)V", "Ljava/lang/Class;", "I1", "()Ljava/lang/Class;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Z1", "Lkd/h;", "w", "Lkd/h;", "binding", "x", "a", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ChatConfirmFragment extends PrimaryForm<e> {

    /* renamed from: x, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: w, reason: collision with root package name and from kotlin metadata */
    public C21433h binding;

    /* compiled from: ChatConfirmFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/chat_confirm/ChatConfirmFragment$a;", "", "<init>", "()V", "Lcom/fuib/android/spot/presentation/tab/chat_confirm/ChatConfirmFragment;", "a", "()Lcom/fuib/android/spot/presentation/tab/chat_confirm/ChatConfirmFragment;", "", "TAG", "Ljava/lang/String;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* renamed from: com.fuib.android.spot.presentation.tab.chat_confirm.ChatConfirmFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ChatConfirmFragment a() {
            return new ChatConfirmFragment();
        }

        public Companion() {
        }
    }

    /* compiled from: ChatConfirmFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements InterfaceC14434H, FunctionAdapter {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function1 f131946a;

        public b(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.f131946a = function;
        }

        @Override // androidx.view.InterfaceC14434H
        public final /* synthetic */ void a(Object obj) {
            this.f131946a.invoke(obj);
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
            return this.f131946a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    private final void a2(Intent intent) {
        if (intent != null) {
            try {
                requireActivity().startActivity(intent);
            } catch (ActivityNotFoundException e11) {
                e11.printStackTrace();
                String simpleName = ChatConfirmFragment.class.getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                H.c(simpleName, "Can't start intent: " + intent, null, 4, null);
            }
        }
    }

    public static final Unit b2(ChatConfirmFragment chatConfirmFragment, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        chatConfirmFragment.Z1();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit c2(final ChatConfirmFragment chatConfirmFragment, String str, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        e eVar = (e) chatConfirmFragment.H1();
        Intrinsics.checkNotNull(str);
        eVar.F(str).observe(chatConfirmFragment.getViewLifecycleOwner(), new b(new Function1() { // from class: ZP.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ChatConfirmFragment.d2(this.f67003a, (C8463c) obj);
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit d2(ChatConfirmFragment chatConfirmFragment, C8463c c8463c) {
        Intent intent;
        C21433h c21433h = chatConfirmFragment.binding;
        C21433h c21433h2 = null;
        if (c21433h == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c21433h = null;
        }
        c21433h.f159955g.setVisibility(v.j(Boolean.valueOf(c8463c.d()), 8));
        C21433h c21433h3 = chatConfirmFragment.binding;
        if (c21433h3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c21433h3 = null;
        }
        c21433h3.f159951c.setEnabled(!c8463c.d());
        C21433h c21433h4 = chatConfirmFragment.binding;
        if (c21433h4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            c21433h2 = c21433h4;
        }
        c21433h2.f159950b.setEnabled(!c8463c.d());
        if (c8463c.f() && (intent = (Intent) c8463c.f22010c) != null) {
            chatConfirmFragment.a2(intent);
            chatConfirmFragment.Z1();
        }
        if (c8463c.c()) {
            a.q1(chatConfirmFragment, c8463c.f22009b, null, false, null, null, 30, null);
        }
        return Unit.INSTANCE;
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm
    @NotNull
    public Class<e> I1() {
        return e.class;
    }

    public final void Z1() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        C21433h c21433hInflate = C21433h.inflate(inflater, container, false);
        this.binding = c21433hInflate;
        if (c21433hInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c21433hInflate = null;
        }
        return c21433hInflate.a();
    }

    @Override // com.fuib.android.spot.presentation.common.fragment.AbstractForm, com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        X0(n0._3ds_status_bar);
        Bundle arguments = getArguments();
        C21433h c21433h = null;
        final String string = arguments != null ? arguments.getString("arg_deeplink_chat_support_messenger") : null;
        if (string == null) {
            H.c("ChatConfirmFragment", "Received null while parsing messenger for chat support. Check deeplinks", null, 4, null);
            Z1();
        }
        C21433h c21433h2 = this.binding;
        if (c21433h2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c21433h2 = null;
        }
        TextView buttonCancel = c21433h2.f159950b;
        Intrinsics.checkNotNullExpressionValue(buttonCancel, "buttonCancel");
        com.fuib.android.spot.core_ui.ext.e.b(buttonCancel, new Function1() { // from class: ZP.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ChatConfirmFragment.b2(this.f67000a, (View) obj);
            }
        });
        C21433h c21433h3 = this.binding;
        if (c21433h3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            c21433h = c21433h3;
        }
        TextView buttonConfirm = c21433h.f159951c;
        Intrinsics.checkNotNullExpressionValue(buttonConfirm, "buttonConfirm");
        com.fuib.android.spot.core_ui.ext.e.b(buttonConfirm, new Function1() { // from class: ZP.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ChatConfirmFragment.c2(this.f67001a, string, (View) obj);
            }
        });
    }
}