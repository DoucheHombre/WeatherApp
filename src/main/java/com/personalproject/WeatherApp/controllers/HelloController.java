package com.personalproject.WeatherApp.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponents;
import org.springframework.web.util.UriComponentsBuilder;

import com.personalproject.WeatherApp.model.CityWeather;
import com.personalproject.WeatherApp.model.LatituteLongitude;

@RestController
@RequestMapping("/api")
public class HelloController {

	@Autowired
	private RestTemplate restTemplate;

	String latLongResourceURL = "https://geocode.maps.co/search?";
	String api_key = "";

	@GetMapping("/latlong")
	public LatituteLongitude[] getLatituteLongitude(@RequestParam("city") String city, @RequestParam("country") String country) {
		// city=London&country=United+Kingdom&api_key=
		UriComponents builder = 
				UriComponentsBuilder.fromHttpUrl(latLongResourceURL)
					.queryParam("city", city)
					.queryParam("country", country)
					.queryParam("api_key", api_key).build();
		//http://localhost:8080/api/latlong?city=Bengaluru&country=India
		//works without apiKey also till some limit
		
//		ResponseEntity<String> response
//		  = restTemplate.getForEntity(builder.toUriString(), String.class);
		
		LatituteLongitude latLongArray[]
		  = restTemplate.getForObject(builder.toUriString(), LatituteLongitude[].class);
		
		System.out.println(latLongArray);
		
		return latLongArray;
	}
}
