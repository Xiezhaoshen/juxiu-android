package com.tencent.qcloud.tuikit.tuichat.component.face;

import com.benben.bean.RoomMenuListBean;
import com.tencent.qcloud.tuikit.timcommon.bean.Emoji;
import com.tencent.qcloud.tuikit.timcommon.component.face.FaceManager;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public final class JuxiuEmojiPack {
    private static final String[][] BRAND_EMOJIS = {
            {"\u5f00\u5fc3", "juxiu_happy.png"},
            {"\u7728\u773c", "juxiu_wink.png"},
            {"\u5bb3\u7f9e", "juxiu_shy.png"},
            {"\u751f\u6c14", "juxiu_angry.png"},
            {"\u96be\u8fc7", "juxiu_sad.png"},
            {"\u5927\u7b11", "juxiu_laugh.png"},
            {"\u60ca\u8bb6", "juxiu_surprised.png"},
            {"\u7231\u5fc3", "juxiu_love.png"},
            {"\u52a0\u6cb9", "juxiu_cheer.png"},
            {"\u7761\u89c9", "juxiu_sleep.png"},
            {"\u7591\u60d1", "juxiu_question.png"},
            {"\u9177", "juxiu_cool.png"}
    };

    private JuxiuEmojiPack() {
    }

    public static void append(List<RoomMenuListBean> response) {
        Set<String> existingNames = new HashSet<>();
        for (RoomMenuListBean item : response) {
            if (item != null && item.getName() != null) {
                existingNames.add(item.getName());
            }
        }
        int sort = 0;
        for (String[] face : BRAND_EMOJIS) {
            if (!existingNames.contains(face[0])) {
                response.add(create(face[0], face[1], sort++));
            }
        }
        for (Emoji emoji : FaceManager.getEmojiList()) {
            String faceName = emoji.getFaceName();
            if (faceName == null || faceName.isEmpty() || existingNames.contains(faceName)) {
                continue;
            }
            RoomMenuListBean item = new RoomMenuListBean();
            item.setId("builtin_" + emoji.getFaceKey());
            item.setName(faceName);
            item.setImage("file:///android_asset/emoji/" + emoji.getFaceKey() + "@2x.png");
            item.setType(1);
            item.setSystem(true);
            item.setSort(sort++);
            response.add(item);
        }
    }

    private static RoomMenuListBean create(String name, String fileName, int sort) {
        RoomMenuListBean item = new RoomMenuListBean();
        item.setId("juxiu_" + fileName.replace(".png", ""));
        item.setName(name);
        item.setImage("file:///android_asset/juxiu_emoji/" + fileName);
        item.setType(1);
        item.setSystem(true);
        item.setSort(sort);
        return item;
    }
}
