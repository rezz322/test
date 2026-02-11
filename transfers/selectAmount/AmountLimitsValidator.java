package com.fuib.android.spot.presentation.tab.transfers.selectAmount;

import kotlin.Metadata;
import kotlin.jvm.internal.LongCompanionObject;

/* compiled from: AmountLimitsValidator.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0003\u000b\f\rB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/transfers/selectAmount/AmountLimitsValidator;", "", "<init>", "()V", "", "amount", "min", "max", "", "a", "(JJJ)V", "OutOfMinLimit", "OutOfMaxLimit", "WrongLimits", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AmountLimitsValidator {

    /* compiled from: AmountLimitsValidator.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/transfers/selectAmount/AmountLimitsValidator$OutOfMaxLimit;", "Ljava/lang/Exception;", "<init>", "()V", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class OutOfMaxLimit extends Exception {
    }

    /* compiled from: AmountLimitsValidator.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/transfers/selectAmount/AmountLimitsValidator$OutOfMinLimit;", "Ljava/lang/Exception;", "<init>", "()V", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class OutOfMinLimit extends Exception {
    }

    /* compiled from: AmountLimitsValidator.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/fuib/android/spot/presentation/tab/transfers/selectAmount/AmountLimitsValidator$WrongLimits;", "Ljava/lang/Exception;", "min", "", "max", "<init>", "(JJ)V", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class WrongLimits extends Exception {
        public WrongLimits(long j11, long j12) {
            super("Limits are wrong, min: " + j11 + ", max: " + j12);
        }
    }

    public final void a(long amount, long min, long max) throws OutOfMinLimit, OutOfMaxLimit, WrongLimits {
        long j11 = max == -1 ? Long.MAX_VALUE : max;
        long j12 = min == -1 ? 0L : min;
        if (j12 < 0 || j11 < 0 || j12 > j11) {
            throw new WrongLimits(min, max);
        }
        if (0 <= amount && amount <= j12 - 1) {
            throw new OutOfMinLimit();
        }
        if (((long) Math.min(9.223372036854776E18d, j11 + 1)) <= amount && amount <= LongCompanionObject.MAX_VALUE) {
            throw new OutOfMaxLimit();
        }
    }
}