package com.example.demo.ApiFolder;

import java.math.BigDecimal;
import java.net.URI;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

//Classe responsável por fazer requisições à API do Yahoo Finance para obter dados financeiros de ações.

@Component
public class YahooFinanceRequest {

    private final RestTemplate restTemplate = new RestTemplate();
    //Método para puxar dados do Yahoo Finance
    
    public BigDecimal puxarDadosYahooFinance(String ticker) {
        String simbolo = ticker.trim().toUpperCase(Locale.ROOT);
        String tickerYahoo = simbolo.endsWith(".SA") ? simbolo : simbolo + ".SA";

        System.out.println("\n=================== YAHOO FINANCE ===================");
        System.out.println("Ticker: " + simbolo);

        // Puxando dados do Yahoo Finance
        try {
            URI url = UriComponentsBuilder
                    .fromUriString("https://query2.finance.yahoo.com/v8/finance/chart/{ticker}")
                    .queryParam("range", "1d")
                    .queryParam("interval", "1m")
                    .encode()
                    .buildAndExpand(tickerYahoo)
                    .toUri();

            HttpHeaders headers = new HttpHeaders();
            headers.set(HttpHeaders.USER_AGENT, "Mozilla/5.0");
            Map<String, Object> resposta = restTemplate.exchange(
                    url, HttpMethod.GET, new HttpEntity<>(headers), Map.class
            ).getBody();

            List<Map<String, Object>> results = (List<Map<String, Object>>)
                    ((Map<String, Object>) resposta.get("chart")).get("result");
            Map<String, Object> meta = (Map<String, Object>) results.get(0).get("meta");
            BigDecimal preco = new BigDecimal(meta.get("regularMarketPrice").toString());
            System.out.println("Preço: " + preco);
            return preco;
        } catch (RestClientException exception) {
            throw new IllegalStateException("Erro ao consultar o Yahoo Finance.", exception);
        } finally {
            System.out.println("======================================================\n");
        }
    }
}
