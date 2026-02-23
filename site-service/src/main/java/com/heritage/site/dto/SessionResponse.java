package com.heritage.site.dto;

import com.heritage.site.model.NearbyPlace;
import com.heritage.site.model.Session;
import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.List;

@Data
@AllArgsConstructor
public class SessionResponse {
    private Session session;
    private List<NearbyPlace> restaurants;
    private List<NearbyPlace> hotels;
    private List<NearbyPlace> touristSites;
}