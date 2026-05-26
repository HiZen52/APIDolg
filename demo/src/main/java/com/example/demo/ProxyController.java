package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class ProxyController {

    @GetMapping("/")
    public String getHome() {
        return "<html>" +
                "<body style='font-family: Arial, sans-serif; text-align: center; margin-top: 50px;'>" +
                "<h1>Java прокси запущен</h1>" +
                "<p>для даннных из внешнего REST API перейдите по ссылке</p>" +
                "<a href='/get-api-data' style='font-size: 20px;'>JSON данные</a>" +
                "</body>" +
                "</html>";
    }

    @GetMapping("/get-api-data")
    public String getApiData() {
        String externalUrl = "https://api.data.gov/ed/collegescorecard/v1/schools?api_key=DEMO_KEY&fields=id%2Cname%2Clocation%2Cstudent.size";
        RestTemplate restTemplate = new RestTemplate();
        String response = restTemplate.getForObject(externalUrl, String.class);

        return response;
    }
}

