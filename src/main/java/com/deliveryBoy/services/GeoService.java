package com.deliveryBoy.services;

import org.springframework.stereotype.Service;

@Service
public class GeoService {

    private final WebClient webClient;

    public GeoService(WebClient.Builder builder) {
        this.webClient = builder.build();
    }

    public Mono<String> getAddress(double lat, double lon) {

        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .scheme("https")
                        .host("nominatim.openstreetmap.org")
                        .path("/reverse")
                        .queryParam("format", "json")
                        .queryParam("lat", lat)
                        .queryParam("lon", lon)
                        .build())
                .header("User-Agent", "SpringBoot-App")
                .retrieve()
                .bodyToMono(String.class);
    }
}