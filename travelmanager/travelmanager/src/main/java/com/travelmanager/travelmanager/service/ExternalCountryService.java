
package com.travelmanager.travelmanager.service;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class ExternalCountryService {

    private final RestClient restClient;
    private final ObjectMapper objectMapper;

    public ExternalCountryService(
            @Value("${restcountries.api-key}") String apiKey,
            ObjectMapper objectMapper) {

        this.objectMapper = objectMapper;

        this.restClient = RestClient.builder()
                .baseUrl("https://api.restcountries.com")
                .defaultHeader("Authorization", "Bearer " + apiKey)
                .defaultHeader("Accept", "application/json")
                .build();
    }

    public Map<String, Object> getCountryInfo(String country) {

        try {
            String json = restClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .path("/countries/v5/names.common/{country}")
                            .queryParam("response_fields",
                                    "names.common,capitals,region,population,currencies,flag.url_png")
                            .build(country))
                    .retrieve()
                    .body(String.class);

            JsonNode result = objectMapper.readTree(json);
            JsonNode objects = result.path("data").path("objects");

            if (!objects.isArray() || objects.isEmpty()) {
                throw new RuntimeException("Pays introuvable");
            }

            // Find the requested country
            JsonNode data = null;

            for (JsonNode countryData : objects) {
                String commonName = countryData
                        .path("names")
                        .path("common")
                        .asText();

                if (commonName.equalsIgnoreCase(country)) {
                    data = countryData;
                    break;
                }
            }

            if (data == null) {
                throw new RuntimeException("Pays introuvable");
            }

            Map<String, Object> response = new LinkedHashMap<>();

            // Country name
            response.put("name",
                    data.path("names").path("common").asText());

            // Capital
            JsonNode capitals = data.path("capitals");
            String capital = "Non disponible";

            if (capitals.isArray() && !capitals.isEmpty()) {
                capital = capitals.get(0)
                        .path("name")
                        .asText("Non disponible");
            }

            response.put("capital", capital);

            // Region
            response.put("region",
                    data.path("region").asText("Non disponible"));

            // Population
            response.put("population",
                    data.path("population").asLong());

            // Currency - IMPORTANT: currencies is an ARRAY
            JsonNode currencies = data.path("currencies");

            String currencyName = "Non disponible";
            String currencySymbol = "";

            if (currencies.isArray() && !currencies.isEmpty()) {

                JsonNode currency = currencies.get(0);

                currencyName = currency.path("name")
                        .asText("Non disponible");

                currencySymbol = currency.path("symbol")
                        .asText("");
            }

            response.put("currency", currencyName);
            response.put("symbol", currencySymbol);

            // Flag
            response.put("flag",
                    data.path("flag").path("url_png").asText(""));

            return response;

        } catch (RestClientResponseException e) {

            throw new RuntimeException(
                    "REST Countries API error: HTTP "
                            + e.getStatusCode().value());

        } catch (Exception e) {

            throw new RuntimeException(
                    "Erreur lors de la lecture des données du pays: "
                            + e.getMessage());
        }
    }
}
