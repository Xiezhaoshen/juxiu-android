package com.benben.utils;

import com.benben.bean.LrcLine;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class LrcParser {
    public List<LrcLine> parse(String lrcText) {
        List<LrcLine> lines = new ArrayList<>();
        Pattern pattern = Pattern.compile("\\[(\\d{2}):(\\d{2})\\.(\\d{2,3})](.*)");

        for (String line : lrcText.split("\n")) {
            Matcher matcher = pattern.matcher(line);
            if (matcher.find()) {
                int min = Integer.parseInt(matcher.group(1));
                int sec = Integer.parseInt(matcher.group(2));
                String msStr = matcher.group(3);
                msStr = (msStr.length() == 2) ? msStr + "0" : msStr.substring(0, 3);
                long ms = Long.parseLong(msStr);

                long timeMs = min * 60_000L + sec * 1_000L + ms;
                String text = matcher.group(4).trim();
                lines.add(new LrcLine(timeMs, text));
            }
        }
        return lines;
    }
}
