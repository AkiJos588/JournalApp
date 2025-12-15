package com.ED.journalApp.service;

import com.ED.journalApp.ApiResponse.QuotesResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class QuotesService {

    private final static String apiKey="";

    @Value("${quotesURL}")
    private String API;

    @Autowired
    private RestTemplate restTemplate;


    public QuotesResponse getQuotes(String quoteNo)
    {
     String finalAPI=API.replace("quoteNo",quoteNo);
        ResponseEntity<QuotesResponse> response = restTemplate.exchange(finalAPI, HttpMethod.GET, null, QuotesResponse.class);
        QuotesResponse quotesResponse = response.getBody();
        return quotesResponse;

    }

}
