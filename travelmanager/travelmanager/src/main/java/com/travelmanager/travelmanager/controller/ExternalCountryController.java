
package com.travelmanager.travelmanager.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.travelmanager.travelmanager.service.ExternalCountryService;

@RestController
@RequestMapping("/api/external")
@CrossOrigin(origins = "http://localhost:4200")
public class ExternalCountryController {

    private final ExternalCountryService countryService;

    public ExternalCountryController(ExternalCountryService countryService) {
        this.countryService = countryService;
    }

    @GetMapping("/countries/{country}")
    public Map<String, Object> getCountryInfo(
            @PathVariable String country) {

        return countryService.getCountryInfo(country);
    }
}
