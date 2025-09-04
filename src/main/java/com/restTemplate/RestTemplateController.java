package com.restTemplate;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
//import org.springframework.web.bind.annotation.RequestParam;

@RestController
public class RestTemplateController {
	@Autowired
	RestTemplate rt;

	

	@GetMapping(value = "/getPercentage")
	public List<pojoProduct> get() {
		String url1 = "http://localhost:2626/pro/api/getObj";// (productgeturl)
		String url2 = "http://localhost:5050/gst/api/post/";// (getQueryurl)
		List<pojoProduct> a = rt
				.exchange(url1, HttpMethod.GET, null, new ParameterizedTypeReference<List<pojoProduct>>() {
				}).getBody();
		a.forEach(x -> {
			int b = rt.exchange(url2 + x.getHsncode(), HttpMethod.GET, null, Integer.class).getBody();
			x.setPrice(x.getPrice() + x.getPrice() * b / 100);
		});
		return a;
	}
}
