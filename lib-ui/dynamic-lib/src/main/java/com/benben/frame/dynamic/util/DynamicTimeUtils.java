package com.benben.frame.dynamic.util;

import android.text.TextUtils;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class DynamicTimeUtils {
    private static final Pattern DATE_TIME_PATTERN = Pattern.compile(
            "(\\d{4})[-/](\\d{1,2})[-/](\\d{1,2})[T ](\\d{1,2}):(\\d{2})(?::(\\d{2}))?");

    private DynamicTimeUtils() {
    }

    public static String format(String rawTime, String fallback) {
        if (!TextUtils.isEmpty(rawTime)) {
            Matcher matcher = DATE_TIME_PATTERN.matcher(rawTime);
            if (matcher.find()) {
                int second = matcher.group(6) == null ? 0 : Integer.parseInt(matcher.group(6));
                return String.format("%s-%02d-%02d %02d:%s:%02d",
                        matcher.group(1),
                        Integer.parseInt(matcher.group(2)),
                        Integer.parseInt(matcher.group(3)),
                        Integer.parseInt(matcher.group(4)),
                        matcher.group(5),
                        second);
            }
            if (rawTime.length() >= 16) {
                return rawTime;
            }
        }
        return TextUtils.isEmpty(fallback) ? "" : fallback;
    }
}
