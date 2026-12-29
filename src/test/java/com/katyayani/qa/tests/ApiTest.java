package com.katyayani.qa.tests;

import org.json.JSONArray;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.HashSet;
import java.util.Set;

public class ApiTest {

    private static final String API = "https://automationexercise.com/api";
    private final HttpClient client = HttpClient.newBuilder()
            .version(HttpClient.Version.HTTP_1_1)
            .connectTimeout(Duration.ofSeconds(20)).build();

    private HttpResponse<String> send(String method, String path, String form)
            throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder(URI.create(API + path))
                .timeout(Duration.ofSeconds(30))
                .header("Content-Type", "application/x-www-form-urlencoded")
                .method(method, HttpRequest.BodyPublishers.ofString(form))
                .build();
        return client.send(request, HttpResponse.BodyHandlers.ofString());
    }

    private JSONObject body(HttpResponse<String> response) {
        return new JSONObject(response.body());
    }

    @Test(description = "TC-09 GET productsList returns products")
    public void productsListReturnsProducts() throws Exception {
        JSONObject json = body(send("GET", "/productsList", ""));
        Assert.assertEquals(json.getInt("responseCode"), 200);
        Assert.assertTrue(json.getJSONArray("products").length() > 0);
    }

    @Test(description = "TC-10 POST productsList is not supported")
    public void postProductsListIsNotSupported() throws Exception {
        Assert.assertEquals(body(send("POST", "/productsList", "")).getInt("responseCode"), 405);
    }

    @Test(description = "TC-11 Search returns matching products")
    public void searchReturnsProducts() throws Exception {
        JSONObject json = body(send("POST", "/searchProduct", "search_product=top"));
        Assert.assertEquals(json.getInt("responseCode"), 200);
        Assert.assertTrue(json.getJSONArray("products").length() > 0);
    }

    @Test(description = "TC-12 Search with no match returns an empty list")
    public void searchWithNoMatch() throws Exception {
        JSONObject json = body(send("POST", "/searchProduct", "search_product=zzzqa"));
        Assert.assertEquals(json.getJSONArray("products").length(), 0);
    }

    @Test(description = "TC-13 Search without its parameter is a bad request")
    public void searchWithoutParameter() throws Exception {
        Assert.assertEquals(body(send("POST", "/searchProduct", "")).getInt("responseCode"), 400);
    }

    @Test(description = "TC-14 DELETE verifyLogin is not supported")
    public void deleteVerifyLoginIsNotSupported() throws Exception {
        Assert.assertEquals(body(send("DELETE", "/verifyLogin", "")).getInt("responseCode"), 405);
    }

    @Test(groups = "known-defect", description = "TC-16 / BUG-02 The HTTP status must match the error in the body")
    public void httpStatusMatchesBody() throws Exception {
        HttpResponse<String> response = send("POST", "/productsList", "");
        Assert.assertEquals(response.statusCode(), body(response).getInt("responseCode"));
    }

    @Test(groups = "known-defect", description = "TC-17 / BUG-03 brandsList must not repeat brands")
    public void brandsAreNotRepeated() throws Exception {
        JSONArray brands = body(send("GET", "/brandsList", "")).getJSONArray("brands");
        Set<String> names = new HashSet<>();
        for (int i = 0; i < brands.length(); i++) {
            names.add(brands.getJSONObject(i).getString("brand"));
        }
        Assert.assertEquals(brands.length(), names.size(), "Rows compared with distinct brands");
    }
}
