package com.DataFootball.leagueSetup;

import java.util.EnumSet;
import java.util.Set;

/**
 * Enum chứa các mã code của các giải đấu quốc nội tham gia Champions League.
 */
public enum DomesticLeagueCode {
    PL, // Premier League (Anh)
    PD, // La Liga (Tây Ban Nha)
    BL1, // Bundesliga (Đức)
    SA, // Serie A (Ý)
    FL1, // Ligue 1 (Pháp)
    ABL, // Austrian Bundesliga (Áo)
    DED, // Eredivisie (Hà Lan)
    PPL, // Primeira Liga (Bồ Đào Nha)
    BJL, // Jupiler Pro League (Bỉ)
    PRVA, // Prva Liga (Croatia)
    CFL, // Czech First League (CH Czech) - Giả định, vì không có trong API
    SPL, // Scottish Premiership (Scotland)
    SSL, // Serbian SuperLiga (Serbia) / Swiss Super League (Thụy Sĩ) - Có thể trùng, xử
         // lý bằng area.code
    SFL, // Slovak First Football League (Slovakia) - Giả định
    SUI, // Swiss Super League (Thụy Sĩ, nếu SSL trùng)
    UPL; // Ukrainian Premier League (Ukraine)

    /**
     * Trả về Set chứa tất cả các mã code dưới dạng EnumSet.
     * 
     * @return Set<DomesticLeagueCode> chứa tất cả các giá trị enum.
     */
    public static Set<DomesticLeagueCode> getAllLeagues() {
        return EnumSet.allOf(DomesticLeagueCode.class);
    }
}