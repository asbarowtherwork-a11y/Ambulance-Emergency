
package com.ambulance.emergencywebsite.service;

import com.ambulance.emergencywebsite.model.HospitalDTO;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
public class HospitalService {

    public List<HospitalDTO> getNearbyHospitalsFromOSM(double lat, double lng) {
        String url = "https://overpass-api.de/api/interpreter?data=[out:json];" +
                     "node[\"amenity\"=\"hospital\"](around:5000," + lat + "," + lng + ");out tags;";

        RestTemplate restTemplate = new RestTemplate();
        String response = restTemplate.getForObject(url, String.class);

        List<HospitalDTO> hospitals = new ArrayList<>();

        try {
            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(response);
            JsonNode elements = root.get("elements");

            if (elements != null && elements.isArray()) {
                for (JsonNode el : elements) {
                    JsonNode tags = el.get("tags");
                    if (tags != null) {
                        HospitalDTO h = new HospitalDTO();
                        h.setName(tags.path("name").asText("Unknown Hospital"));
                        h.setAddress(tags.path("addr:street").asText("") + " " + tags.path("addr:housenumber").asText(""));
                        h.setLatitude(el.path("lat").asDouble());
                        h.setLongitude(el.path("lon").asDouble());
                        hospitals.add(h);
                    }
                }
            }

            // Sort hospitals by distance from user
            hospitals.sort(Comparator.comparingDouble(h -> distance(lat, lng, h.getLatitude(), h.getLongitude())));

        } catch (Exception e) {
            e.printStackTrace();
        }

        return hospitals;
    }

    // Haversine formula to calculate distance in km
    private double distance(double lat1, double lon1, double lat2, double lon2) {
        final int R = 6371; // km
        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);
        double a = Math.sin(dLat/2) * Math.sin(dLat/2) +
                   Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2)) *
                   Math.sin(dLon/2) * Math.sin(dLon/2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1-a));
        return R * c;
    }
}
