package com.example.demo.service;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * フロントエンドから送られてくる肌質定義
 */
@Getter
@AllArgsConstructor
public enum SkinType {
    ANCE("Ance", "ニキビ、肌荒れ"),
    DRYNESS("Dryness", "乾燥、つっぱり"),
    OILINESS("Oiliness", "皮脂、てかり"),
    REDNESS("Redness", "赤み、敏感肌");

    private final String value;
    private final String description;

    /**
     * 文字列からSkinTypeを取得します
     */
    public static SkinType fromString(String text) {
        for (SkinType b : SkinType.values()) {
            if (b.value.equalsIgnoreCase(text)) {
                return b;
            }
        }
        return null;
    }
}
