package com.fuib.android.spot.presentation.tab.services.households.details;

import N7.u0;
import ab.V;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.lexisnexisrisk.threatmetrix.TMXStrongAuth;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TooltipConfig.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u0013B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0013\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u000e¨\u0006\u001e"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/services/households/details/a;", "", "Lab/V;", TMXStrongAuth.AUTH_TITLE, CrashHianalyticsData.MESSAGE, "", "id", "", "gravity", "<init>", "(Lab/V;Lab/V;Ljava/lang/String;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lab/V;", "b", "()Lab/V;", "c", "Ljava/lang/String;", "getId", "d", "I", "getGravity", "e", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* renamed from: com.fuib.android.spot.presentation.tab.services.households.details.a, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class TooltipConfig {

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @NotNull
    public final V title;

    /* renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @NotNull
    public final V message;

    /* renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    @NotNull
    public final String id;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    public final int gravity;

    /* compiled from: TooltipConfig.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/services/households/details/a$a;", "", "<init>", "()V", "Lcom/fuib/android/spot/presentation/tab/services/households/details/a;", "a", "()Lcom/fuib/android/spot/presentation/tab/services/households/details/a;", "", "HH_DETAILS_MOVE_INVOICES_TOOLTIP_ID", "Ljava/lang/String;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* renamed from: com.fuib.android.spot.presentation.tab.services.households.details.a$a, reason: collision with other inner class name and from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final TooltipConfig a() {
            return new TooltipConfig(new V.StringResource(u0._19012_hh_drag_invoices_tooltip_title, null, 2, null), new V.StringResource(u0._19013_hh_drag_invoices_tooltip_subtitle, null, 2, null), "HH_DETAILS_MOVE_INVOICES_TOOLTIP_ID", 0, 8, null);
        }

        public Companion() {
        }
    }

    public TooltipConfig(@NotNull V title, @NotNull V message, @NotNull String id2, int i11) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(id2, "id");
        this.title = title;
        this.message = message;
        this.id = id2;
        this.gravity = i11;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final V getMessage() {
        return this.message;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final V getTitle() {
        return this.title;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TooltipConfig)) {
            return false;
        }
        TooltipConfig tooltipConfig = (TooltipConfig) other;
        return Intrinsics.areEqual(this.title, tooltipConfig.title) && Intrinsics.areEqual(this.message, tooltipConfig.message) && Intrinsics.areEqual(this.id, tooltipConfig.id) && this.gravity == tooltipConfig.gravity;
    }

    public int hashCode() {
        return (((((this.title.hashCode() * 31) + this.message.hashCode()) * 31) + this.id.hashCode()) * 31) + this.gravity;
    }

    @NotNull
    public String toString() {
        return "TooltipConfig(title=" + this.title + ", message=" + this.message + ", id=" + this.id + ", gravity=" + this.gravity + ")";
    }

    public /* synthetic */ TooltipConfig(V v11, V v12, String str, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(v11, v12, str, (i12 & 8) != 0 ? 48 : i11);
    }
}