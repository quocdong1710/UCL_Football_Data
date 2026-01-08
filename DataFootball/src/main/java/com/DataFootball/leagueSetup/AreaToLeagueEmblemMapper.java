package com.DataFootball.leagueSetup;

import java.util.HashMap;
import java.util.Map;

public class AreaToLeagueEmblemMapper {
    private static final Map<String, String> AREA_TO_LEAGUE_EMBLEM = new HashMap<>();
    static {
        AREA_TO_LEAGUE_EMBLEM.put("ENG", "https://crests.football-data.org/PL.png"); // Anh
        AREA_TO_LEAGUE_EMBLEM.put("ESP", "https://crests.football-data.org/PD.png"); // Tây Ban Nha
        AREA_TO_LEAGUE_EMBLEM.put("DEU", "https://crests.football-data.org/BL1.png"); // Đức
        AREA_TO_LEAGUE_EMBLEM.put("ITA", "https://crests.football-data.org/SA.png"); // Ý
        AREA_TO_LEAGUE_EMBLEM.put("FRA", "https://crests.football-data.org/FL1.png"); // Pháp
        AREA_TO_LEAGUE_EMBLEM.put("AUT", "https://crests.football-data.org/ABL.png"); // Áo
        AREA_TO_LEAGUE_EMBLEM.put("NLD", "https://crests.football-data.org/DED.png"); // Hà Lan
        AREA_TO_LEAGUE_EMBLEM.put("PRT", "https://crests.football-data.org/PPL.png"); // Bồ Đào Nha
        AREA_TO_LEAGUE_EMBLEM.put("BEL", "https://crests.football-data.org/BJL.png"); // Bỉ
        AREA_TO_LEAGUE_EMBLEM.put("HRV", "https://crests.football-data.org/PRVA.png"); // Croatia
        AREA_TO_LEAGUE_EMBLEM.put("CZE", "https://crests.football-data.org/CFL.png"); // CH Czech
        AREA_TO_LEAGUE_EMBLEM.put("SCO", "https://crests.football-data.org/SPL.png"); // Scotland
        AREA_TO_LEAGUE_EMBLEM.put("SRB", "https://crests.football-data.org/SSL.png"); // Serbia
        AREA_TO_LEAGUE_EMBLEM.put("SVK", "https://crests.football-data.org/SFL.png"); // Slovakia
        AREA_TO_LEAGUE_EMBLEM.put("CHE", "https://crests.football-data.org/SSL.png"); // Thụy Sĩ
        AREA_TO_LEAGUE_EMBLEM.put("UKR", "https://crests.football-data.org/UPL.png"); // Ukraine
        // Thêm các quốc gia khác nếu cần
    }

    /**
     * Trả về URL emblem dựa trên area code.
     * 
     * @param areaCode Mã quốc gia (area.code từ API)
     * @return URL emblem của giải đấu quốc nội, hoặc null nếu không tìm thấy
     */
    public static String getLeagueEmblemByArea(String areaCode) {
        return AREA_TO_LEAGUE_EMBLEM.get(areaCode.toUpperCase());
    }
}
