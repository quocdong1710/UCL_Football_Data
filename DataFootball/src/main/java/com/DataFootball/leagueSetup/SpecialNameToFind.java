package com.DataFootball.leagueSetup;

import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class SpecialNameToFind {
    private static final Map<String, String> SPECIAL_NAME_TO_SHORT = new HashMap<>();

    static {
        // Các đội bóng đặc biệt
        SPECIAL_NAME_TO_SHORT.put("Manchester City FC", "Manchester City");
        SPECIAL_NAME_TO_SHORT.put("Club Atlético de Madrid", "Atletico Madrid");
        SPECIAL_NAME_TO_SHORT.put("Paris Saint-Germain FC", "Paris Saint Germain");
        // SPECIAL_NAME_TO_SHORT.put("Olympique de Marseille", "Marseille");
        // thêm các team khác nếu cần
    }

    /* Kiểm tra xem name có nằm trong danh sách đặc biệt không */
    public static String normalize(String fullName) {
        if (fullName == null)
            return "";
        return SPECIAL_NAME_TO_SHORT.getOrDefault(fullName, fullName);
    }

    public static boolean isSpecial(String fullName) {
        return SPECIAL_NAME_TO_SHORT.containsKey(fullName);
    }

}
