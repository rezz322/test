package com.fuib.android.spot.presentation.tab.main.cardsAndAccounts.cardSettings.fraud;

import Da.p;
import N7.n0;
import N7.q0;
import N7.s0;
import N7.u0;
import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.C14433G;
import androidx.view.InterfaceC14434H;
import com.fuib.android.spot.core_ui.C15739m;
import com.fuib.android.spot.data.api.services.utility_payment.mapper.NetworkFieldNames;
import com.fuib.android.spot.data.db.entities.AccountKt;
import com.fuib.android.spot.data.util.v;
import com.fuib.android.spot.presentation.common.otp.OtpMainFragment;
import com.fuib.android.spot.presentation.common.util.C15987s;
import com.fuib.android.spot.presentation.tab.main.cardsAndAccounts.cardSettings.fraud.AbstractFraudRulesParamsFragment;
import com.transitionseverywhere.ChangeBounds;
import eQ.AbstractC17301i;
import eQ.C17303j;
import fQ.FraudRulePresentation;
import j8.H;
import java.util.Arrays;
import java.util.List;
import kd.A0;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import ob.EnumC23856h;
import org.jetbrains.annotations.NotNull;
import q8.EnumC24877b;

/* compiled from: AbstractFraudRulesParamsFragment.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0003:\u0002&'B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0017¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010!\u001a\u00020\u001a8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0014\u0010%\u001a\u00020\"8&X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006("}, d2 = {"Lcom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/fraud/AbstractFraudRulesParamsFragment;", "LeQ/i;", "VM", "Lcom/fuib/android/spot/presentation/common/otp/OtpMainFragment;", "Lob/h;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onActivityCreated", "(Landroid/os/Bundle;)V", "Landroid/view/ViewGroup;", "s3", "()Landroid/view/ViewGroup;", "LfQ/a$d;", "target", "LfQ/a;", "rule", "w3", "(LfQ/a$d;LfQ/a;)V", "B3", "(LfQ/a;)V", "y3", "x3", "(LfQ/a$d;)V", "LeQ/j;", "E", "LeQ/j;", "u3", "()LeQ/j;", "setDateFormatter", "(LeQ/j;)V", "dateFormatter", "Lkd/A0;", "t3", "()Lkd/A0;", "commonContentBinding", "b", "a", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public abstract class AbstractFraudRulesParamsFragment<VM extends AbstractC17301i> extends OtpMainFragment<EnumC23856h, VM> {

    /* renamed from: E, reason: collision with root package name and from kotlin metadata */
    public C17303j dateFormatter;

    /* compiled from: AbstractFraudRulesParamsFragment.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u0016\u0012\u0012\u0012\u00100\u0002R\f0\u0000R\b\u0012\u0004\u0012\u00028\u00000\u00030\u0001:\u0001/B7\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J-\u0010\u0015\u001a\u00100\u0002R\f0\u0000R\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0012J-\u0010\u001b\u001a\u00020\u001a2\u0014\u0010\u0018\u001a\u00100\u0002R\f0\u0000R\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0019\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001d\u0010\u0012J\u000f\u0010\u001e\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u001aH\u0002¢\u0006\u0004\b \u0010\u001fJ\u000f\u0010!\u001a\u00020\u001aH\u0002¢\u0006\u0004\b!\u0010\u001fR\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010*\u001a\u00020\u00108\u0002X\u0082D¢\u0006\u0006\n\u0004\b(\u0010)R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020,0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010-¨\u00060"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/fraud/AbstractFraudRulesParamsFragment$a;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/fraud/AbstractFraudRulesParamsFragment$a$a;", "Lcom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/fraud/AbstractFraudRulesParamsFragment;", "", "LfQ/a$b;", "countryPresentations", "Landroid/view/View;", "stateIcon", "Landroid/widget/TextView;", "stateHintText", "stateHintLayout", "Landroid/view/ViewGroup;", "countriesListViewParent", "<init>", "(Lcom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/fraud/AbstractFraudRulesParamsFragment;Ljava/util/List;Landroid/view/View;Landroid/widget/TextView;Landroid/view/View;Landroid/view/ViewGroup;)V", "", "U", "()I", "parent", "viewType", "W", "(Landroid/view/ViewGroup;I)Lcom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/fraud/AbstractFraudRulesParamsFragment$a$a;", "h", "holder", "position", "", "V", "(Lcom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/fraud/AbstractFraudRulesParamsFragment$a$a;I)V", "T", "X", "()V", "R", "S", "d", "Ljava/util/List;", "e", "Landroid/view/View;", "f", "Landroid/widget/TextView;", "g", "I", "minNumberVisibleCountries", "Landroidx/lifecycle/G;", "Lcom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/fraud/AbstractFraudRulesParamsFragment$b;", "Landroidx/lifecycle/G;", "state", "a", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAbstractFraudRulesParamsFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractFraudRulesParamsFragment.kt\ncom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/fraud/AbstractFraudRulesParamsFragment$CountriesAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,229:1\n1#2:230\n*E\n"})
    public final class a extends RecyclerView.h<AbstractFraudRulesParamsFragment<VM>.a.C4052a> {

        /* renamed from: d, reason: collision with root package name and from kotlin metadata */
        public final List<FraudRulePresentation.b> countryPresentations;

        /* renamed from: e, reason: collision with root package name and from kotlin metadata */
        @NotNull
        public final View stateIcon;

        /* renamed from: f, reason: collision with root package name and from kotlin metadata */
        @NotNull
        public final TextView stateHintText;

        /* renamed from: g, reason: collision with root package name and from kotlin metadata */
        public final int minNumberVisibleCountries;

        /* renamed from: h, reason: collision with root package name and from kotlin metadata */
        @NotNull
        public final C14433G<b> state;

        /* renamed from: i, reason: collision with root package name */
        public final /* synthetic */ AbstractFraudRulesParamsFragment<VM> f131965i;

        /* compiled from: AbstractFraudRulesParamsFragment.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000e\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\f\u0010\b\u001a\u0004\b\r\u0010\nR\u0017\u0010\u0014\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0017\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\b\u001a\u0004\b\u0016\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/fraud/AbstractFraudRulesParamsFragment$a$a;", "Landroidx/recyclerview/widget/RecyclerView$D;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/fraud/AbstractFraudRulesParamsFragment$a;Landroid/view/View;)V", "Landroid/widget/TextView;", "u", "Landroid/widget/TextView;", "Z", "()Landroid/widget/TextView;", NetworkFieldNames.NAME, "v", "W", "cc", "Landroid/widget/ImageView;", "w", "Landroid/widget/ImageView;", "X", "()Landroid/widget/ImageView;", "flag", "x", "Y", "letters", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        /* renamed from: com.fuib.android.spot.presentation.tab.main.cardsAndAccounts.cardSettings.fraud.AbstractFraudRulesParamsFragment$a$a, reason: collision with other inner class name */
        public final class C4052a extends RecyclerView.D {

            /* renamed from: u, reason: collision with root package name and from kotlin metadata */
            @NotNull
            public final TextView name;

            /* renamed from: v, reason: collision with root package name and from kotlin metadata */
            @NotNull
            public final TextView cc;

            /* renamed from: w, reason: collision with root package name and from kotlin metadata */
            @NotNull
            public final ImageView flag;

            /* renamed from: x, reason: collision with root package name and from kotlin metadata */
            @NotNull
            public final TextView letters;

            /* renamed from: y, reason: collision with root package name */
            public final /* synthetic */ AbstractFraudRulesParamsFragment<VM>.a f131970y;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C4052a(@NotNull a aVar, View itemView) {
                super(itemView);
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                this.f131970y = aVar;
                View viewFindViewById = itemView.findViewById(q0.text_name);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                this.name = (TextView) viewFindViewById;
                View viewFindViewById2 = itemView.findViewById(q0.text_currency);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
                this.cc = (TextView) viewFindViewById2;
                View viewFindViewById3 = itemView.findViewById(q0.image_flag);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
                this.flag = (ImageView) viewFindViewById3;
                View viewFindViewById4 = itemView.findViewById(q0.letters);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
                this.letters = (TextView) viewFindViewById4;
            }

            @NotNull
            /* renamed from: W, reason: from getter */
            public final TextView getCc() {
                return this.cc;
            }

            @NotNull
            /* renamed from: X, reason: from getter */
            public final ImageView getFlag() {
                return this.flag;
            }

            @NotNull
            /* renamed from: Y, reason: from getter */
            public final TextView getLetters() {
                return this.letters;
            }

            @NotNull
            /* renamed from: Z, reason: from getter */
            public final TextView getName() {
                return this.name;
            }
        }

        /* compiled from: AbstractFraudRulesParamsFragment.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class b {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[b.values().length];
                try {
                    iArr[b.COLLAPSED.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[b.EXPANDED.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public a(final AbstractFraudRulesParamsFragment abstractFraudRulesParamsFragment, @NotNull List<FraudRulePresentation.b> list, @NotNull View stateIcon, @NotNull TextView stateHintText, @NotNull View stateHintLayout, final ViewGroup countriesListViewParent) {
            Intrinsics.checkNotNullParameter(stateIcon, "stateIcon");
            Intrinsics.checkNotNullParameter(stateHintText, "stateHintText");
            Intrinsics.checkNotNullParameter(stateHintLayout, "stateHintLayout");
            Intrinsics.checkNotNullParameter(countriesListViewParent, "countriesListViewParent");
            this.f131965i = abstractFraudRulesParamsFragment;
            this.countryPresentations = list;
            this.stateIcon = stateIcon;
            this.stateHintText = stateHintText;
            this.minNumberVisibleCountries = 2;
            C14433G<b> c14433g = new C14433G<>();
            c14433g.setValue(b.COLLAPSED);
            this.state = c14433g;
            stateHintText.setOnClickListener(new View.OnClickListener() { // from class: eQ.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AbstractFraudRulesParamsFragment.a.N(this.f144936a, view);
                }
            });
            stateHintLayout.setOnClickListener(new View.OnClickListener() { // from class: eQ.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AbstractFraudRulesParamsFragment.a.O(this.f144938a, view);
                }
            });
            stateIcon.setOnClickListener(new View.OnClickListener() { // from class: eQ.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AbstractFraudRulesParamsFragment.a.P(this.f144939a, view);
                }
            });
            c14433g.observe(abstractFraudRulesParamsFragment.D1(), new InterfaceC14434H() { // from class: eQ.g
                @Override // androidx.view.InterfaceC14434H
                public final void a(Object obj) {
                    AbstractFraudRulesParamsFragment.a.Q(this.f144941a, abstractFraudRulesParamsFragment, countriesListViewParent, (AbstractFraudRulesParamsFragment.b) obj);
                }
            });
        }

        public static final void N(a aVar, View view) {
            aVar.X();
        }

        public static final void O(a aVar, View view) {
            aVar.X();
        }

        public static final void P(a aVar, View view) {
            aVar.X();
        }

        public static final void Q(a aVar, AbstractFraudRulesParamsFragment abstractFraudRulesParamsFragment, ViewGroup viewGroup, b bVar) {
            String str;
            Resources resources;
            int iT2 = aVar.T();
            int iU2 = aVar.U();
            AppCompatTextView appCompatTextView = abstractFraudRulesParamsFragment.t3().f159344l;
            if (iU2 > 0) {
                str = "(" + iT2 + ")";
            } else {
                str = "";
            }
            appCompatTextView.setText(str);
            com.transitionseverywhere.a.e(viewGroup, new ChangeBounds());
            Context context = abstractFraudRulesParamsFragment.getContext();
            long integer = (context == null || (resources = context.getResources()) == null) ? 1L : resources.getInteger(R.integer.config_shortAnimTime);
            int i11 = bVar == null ? -1 : b.$EnumSwitchMapping$0[bVar.ordinal()];
            if (i11 != -1) {
                if (i11 == 1) {
                    aVar.u(aVar.minNumberVisibleCountries, iU2);
                    aVar.stateIcon.animate().rotation(-90.0f).setDuration(integer).start();
                    aVar.stateHintText.setText(u0.create_rule_params_location_countries_show);
                } else {
                    if (i11 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    aVar.t(aVar.minNumberVisibleCountries, iU2);
                    aVar.stateIcon.animate().rotation(90.0f).setDuration(integer).start();
                    aVar.stateHintText.setText(u0.create_rule_params_location_countries_hide);
                }
            }
        }

        public final void R() {
            C14433G<b> c14433g = this.state;
            b value = c14433g.getValue();
            b bVar = b.COLLAPSED;
            if (value == bVar) {
                c14433g = null;
            }
            if (c14433g != null) {
                c14433g.setValue(bVar);
            }
        }

        public final void S() {
            C14433G<b> c14433g = this.state;
            b value = c14433g.getValue();
            b bVar = b.EXPANDED;
            if (value == bVar) {
                c14433g = null;
            }
            if (c14433g != null) {
                c14433g.setValue(bVar);
            }
        }

        public final int T() {
            List<FraudRulePresentation.b> list = this.countryPresentations;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        public final int U() {
            return T() - this.minNumberVisibleCountries;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        /* renamed from: V, reason: merged with bridge method [inline-methods] */
        public void x(@NotNull AbstractFraudRulesParamsFragment<VM>.a.C4052a holder, int position) {
            FraudRulePresentation.b bVar;
            Intrinsics.checkNotNullParameter(holder, "holder");
            List<FraudRulePresentation.b> list = this.countryPresentations;
            if (list == null || (bVar = list.get(position)) == null) {
                return;
            }
            AbstractFraudRulesParamsFragment<VM> abstractFraudRulesParamsFragment = this.f131965i;
            holder.getName().setText(bVar.getName());
            holder.getCc().setText(CollectionsKt.joinToString$default(bVar.b(), ", ", null, null, 0, null, null, 62, null));
            Integer numB = C15739m.b(C15739m.f83711a, bVar.getFlagId(), false, 2, null);
            Drawable drawable = numB != null ? X1.a.getDrawable(abstractFraudRulesParamsFragment.requireContext(), numB.intValue()) : null;
            holder.getLetters().setText(bVar.getCode());
            holder.getLetters().setVisibility(drawable != null ? 4 : 0);
            ImageView flag = holder.getFlag();
            if (drawable == null) {
                drawable = new ColorDrawable(X1.a.getColor(holder.getFlag().getContext(), n0.image_default_background_color));
            }
            flag.setImageDrawable(drawable);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        @NotNull
        /* renamed from: W, reason: merged with bridge method [inline-methods] */
        public AbstractFraudRulesParamsFragment<VM>.a.C4052a z(@NotNull ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(s0.item_fraud_rule_country, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new C4052a(this, viewInflate);
        }

        public final void X() {
            if (this.state.getValue() == b.COLLAPSED) {
                S();
            } else {
                R();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public int h() {
            int iT2 = T();
            return this.state.getValue() == b.EXPANDED ? iT2 : Math.min(this.minNumberVisibleCountries, iT2);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: AbstractFraudRulesParamsFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/main/cardsAndAccounts/cardSettings/fraud/AbstractFraudRulesParamsFragment$b;", "", "<init>", "(Ljava/lang/String;I)V", "COLLAPSED", "EXPANDED", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b COLLAPSED = new b("COLLAPSED", 0);
        public static final b EXPANDED = new b("EXPANDED", 1);

        private static final /* synthetic */ b[] $values() {
            return new b[]{COLLAPSED, EXPANDED};
        }

        static {
            b[] bVarArr$values = $values();
            $VALUES = bVarArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(bVarArr$values);
        }

        private b(String str, int i11) {
        }

        @NotNull
        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }

    /* compiled from: AbstractFraudRulesParamsFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class c {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FraudRulePresentation.e.values().length];
            try {
                iArr[FraudRulePresentation.e.ALL_COUNTRIES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FraudRulePresentation.e.EUROPE_CURRENCIES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FraudRulePresentation.e.COUNTRY_SET.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final void A3(AbstractFraudRulesParamsFragment abstractFraudRulesParamsFragment, View view) {
        C15987s.A(C15987s.f131562a, abstractFraudRulesParamsFragment.getActivity(), Integer.valueOf(u0._358_set_country_permission_info_alert_header), Integer.valueOf(u0.fraud_rules_params_hint_europe), null, null, false, null, 120, null);
    }

    public static final void v3(AbstractFraudRulesParamsFragment abstractFraudRulesParamsFragment, Pair pair) throws Resources.NotFoundException {
        if (pair != null) {
            abstractFraudRulesParamsFragment.B3((FraudRulePresentation) pair.getSecond());
            abstractFraudRulesParamsFragment.y3((FraudRulePresentation) pair.getSecond());
            abstractFraudRulesParamsFragment.x3((FraudRulePresentation.d) pair.getFirst());
            abstractFraudRulesParamsFragment.w3((FraudRulePresentation.d) pair.getFirst(), (FraudRulePresentation) pair.getSecond());
            return;
        }
        String simpleName = abstractFraudRulesParamsFragment.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        H.c(simpleName, abstractFraudRulesParamsFragment.getClass().getCanonicalName() + ": target-rule pair is null!", null, 4, null);
    }

    public static final void z3(AbstractFraudRulesParamsFragment abstractFraudRulesParamsFragment, View view) {
        C15987s.A(C15987s.f131562a, abstractFraudRulesParamsFragment.getActivity(), Integer.valueOf(u0._358_set_country_permission_info_alert_header), Integer.valueOf(u0.fraud_rules_params_hint_world), null, null, false, null, 120, null);
    }

    public final void B3(FraudRulePresentation rule) {
        String strA = u3().a(rule.getPeriod().getFrom());
        String strA2 = u3().a(rule.getPeriod().getTo());
        AppCompatTextView appCompatTextView = t3().f159346n;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = getString(u0.create_rule_params_period_value_delimiter);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{strA, strA2}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        appCompatTextView.setText(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fuib.android.spot.presentation.common.fragment.a, androidx.fragment.app.Fragment
    @Deprecated(message = "Use androidx.fragment.app.Fragment.onViewCreated() instead")
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        String string = getString(u0._956_operations_abroad_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        R2(string);
        ((AbstractC17301i) H1()).Y().observe(D1(), new InterfaceC14434H() { // from class: eQ.a
            @Override // androidx.view.InterfaceC14434H
            public final void a(Object obj) throws Resources.NotFoundException {
                AbstractFraudRulesParamsFragment.v3(this.f144921a, (Pair) obj);
            }
        });
    }

    @NotNull
    public abstract ViewGroup s3();

    @NotNull
    public abstract A0 t3();

    @NotNull
    public final C17303j u3() {
        C17303j c17303j = this.dateFormatter;
        if (c17303j != null) {
            return c17303j;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dateFormatter");
        return null;
    }

    public void w3(@NotNull FraudRulePresentation.d target, @NotNull FraudRulePresentation rule) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(rule, "rule");
    }

    public final void x3(FraudRulePresentation.d target) throws Resources.NotFoundException {
        try {
            t3().f159351s.M(new AP.a(), EnumC24877b.valueOf(target.getAccount().getType()), v.e(Boolean.valueOf(AccountKt.isAbleToBePayer(target.getAccount().getStatus()))), target.getAccount().getStatus(), target.getAccount().getNumber(), target.getCard().shortNumber(), target.getCard().getType(), target.getAccount().getCurrencyCode(), target.getAccount().getBalance(), target.getCard().isVirtual());
        } catch (IllegalArgumentException e11) {
            H.b("FraudRulesParams", "setupCard error", e11);
            s1(getString(p.error_desc_default));
        }
    }

    public final void y3(FraudRulePresentation rule) {
        List<FraudRulePresentation.b> listB = rule.b();
        AppCompatImageView imageLocationArrow = t3().f159335c;
        Intrinsics.checkNotNullExpressionValue(imageLocationArrow, "imageLocationArrow");
        ConstraintLayout layoutToggleListState = t3().f159341i;
        Intrinsics.checkNotNullExpressionValue(layoutToggleListState, "layoutToggleListState");
        AppCompatTextView textAllCountriesAction = t3().f159343k;
        Intrinsics.checkNotNullExpressionValue(textAllCountriesAction, "textAllCountriesAction");
        a aVar = new a(this, listB, imageLocationArrow, textAllCountriesAction, layoutToggleListState, s3());
        t3().f159342j.setAdapter(aVar);
        t3().f159342j.setLayoutManager(new LinearLayoutManager(getContext()));
        int i11 = c.$EnumSwitchMapping$0[rule.getType().ordinal()];
        if (i11 == 1) {
            t3().f159337e.setVisibility(8);
            t3().f159341i.setVisibility(8);
            t3().f159339g.setVisibility(0);
            t3().f159348p.setText(u0.create_rule_params_location_region_ww);
            t3().f159336d.setOnClickListener(new View.OnClickListener() { // from class: eQ.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AbstractFraudRulesParamsFragment.z3(this.f144922a, view);
                }
            });
            return;
        }
        if (i11 == 2) {
            t3().f159337e.setVisibility(8);
            t3().f159341i.setVisibility(8);
            t3().f159339g.setVisibility(0);
            t3().f159348p.setText(u0.create_rule_params_location_region_europe);
            t3().f159336d.setOnClickListener(new View.OnClickListener() { // from class: eQ.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AbstractFraudRulesParamsFragment.A3(this.f144934a, view);
                }
            });
            return;
        }
        if (i11 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        t3().f159337e.setVisibility(0);
        t3().f159341i.setVisibility(aVar.U() > 0 ? 0 : 8);
        t3().f159335c.setVisibility(aVar.U() <= 0 ? 8 : 0);
        t3().f159339g.setVisibility(8);
    }
}