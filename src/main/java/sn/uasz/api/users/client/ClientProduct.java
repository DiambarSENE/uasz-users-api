package sn.uasz.api.users.client;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;

import org.apache.http.HttpEntity;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.ResponseHandler;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpDelete;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.ContentType;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.springframework.web.bind.annotation.GetMapping;
import sn.uasz.api.users.exception.ImpossibleAjouterProduit;
import sn.uasz.api.users.model.Carousel;
import sn.uasz.api.users.model.Categorie;
import sn.uasz.api.users.model.Product;

import java.util.ArrayList;
import java.util.List;

@Slf4j
public class ClientProduct {

    final static CloseableHttpClient httpclient = HttpClients.createDefault();

    public static List<Product> getProducts() throws Exception {
        HttpGet httpget = new HttpGet("http://localhost:8081/sn/uasz/v1/product-api/getAllProduit");
        //System.out.println("Executing request " + httpget.getRequestLine());

        CloseableHttpResponse response = httpclient.execute(httpget);
        HttpEntity entity = response.getEntity();
        //System.out.println("------------------------- "+EntityUtils.toString(entity));
        int status = response.getStatusLine().getStatusCode();
        //status >= 200 && status < 300
        if (status < 200 || status > 302) {
            System.out.println("mauvais connexion  " + status);
        }
        ObjectMapper mapper = new ObjectMapper();
        List<Product> productList = new ArrayList<Product>();
        int counter = 0;
        mapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
        productList = mapper.readValue(EntityUtils.toString(entity), new TypeReference<List<Product>>() {
        });
        counter = productList.size();
        System.out.println(counter + "  produit trouver");
        System.out.println("productList------------------" + productList);
        return productList;
    }
    public static List<Product> getAllProductsByIdCategorie(int categorieId) throws Exception {

        String URL = String.format("http://localhost:8081/sn/uasz/v1/product-api/getAllProduit/%d", categorieId);

        HttpGet httpget = new HttpGet(URL);
        //System.out.println("Executing request " + httpget.getRequestLine());

        CloseableHttpResponse response = httpclient.execute(httpget);
        HttpEntity entity = response.getEntity();
        //System.out.println("------------------------- "+EntityUtils.toString(entity));
        int status = response.getStatusLine().getStatusCode();

        if (status < 200 || status > 302) {
            System.out.println("mauvais connexion  " + status);
        }
        ObjectMapper mapper = new ObjectMapper();
        List<Product> productListByCategorieId;
        mapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
        productListByCategorieId = mapper.readValue(EntityUtils.toString(entity), new TypeReference<List<Product>>() {
        });
        return productListByCategorieId;
    }

    public static Product getProductbyid(int productId) throws Exception {
        String URL = String.format("http://localhost:8081/sn/uasz/v1/product-api/produiId/%d", productId);

        HttpGet httpget = new HttpGet(URL);
        //System.out.println("Executing request " + httpget.getRequestLine());

        CloseableHttpResponse response = httpclient.execute(httpget);
        HttpEntity entity = response.getEntity();
        //System.out.println("------------------------- "+EntityUtils.toString(entity));
        int status = response.getStatusLine().getStatusCode();

        if (status < 200 || status > 302) {
            System.out.println("mauvais connexion  " + status);
        }
        ObjectMapper mapper = new ObjectMapper();
        Product productList;
        mapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
        productList = mapper.readValue(EntityUtils.toString(entity), new TypeReference<Product>() {
        });
        return productList;
    }
    public static Product getProductbyNom(String productNom) throws Exception {
        String URL = String.format("http://localhost:8081/sn/uasz/v1/product-api/produitNom/%s", productNom);

        HttpGet httpget = new HttpGet(URL);
        //System.out.println("Executing request " + httpget.getRequestLine());

        CloseableHttpResponse response = httpclient.execute(httpget);
        HttpEntity entity = response.getEntity();
        //System.out.println("------------------------- "+EntityUtils.toString(entity));
        int status = response.getStatusLine().getStatusCode();

        if (status < 200 || status > 302) {
            System.out.println("mauvais connexion  " + status);
        }
        ObjectMapper mapper = new ObjectMapper();
        Product productList;
        mapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
        productList = mapper.readValue(EntityUtils.toString(entity), new TypeReference<Product>() {
        });
        return productList;
    }

    public static void ajouterProduct(Product product) throws Exception {
        HttpPost requet = new HttpPost("http://localhost:8081/sn/uasz/v1/product-api/createProduct");

        ObjectMapper mapper = new ObjectMapper();
        StringEntity json = new StringEntity(mapper.writeValueAsString(product), ContentType.APPLICATION_JSON);
        requet.setEntity(json);
        try(CloseableHttpResponse reponse = httpclient.execute(requet)){
            int status = reponse.getStatusLine().getStatusCode();
            log.info("status" + status);
            if (status < 200 || status > 303 ){
                throw new ImpossibleAjouterProduit("produit ajouter avec succes" + status);

            }
        }catch (Exception e){
            log.warn("error server:",e );
        }

    }
    public static void supprimerProduit(Integer productId) throws Exception {
        try (CloseableHttpClient httpclient = HttpClients.createDefault()) {
            String URL = String.format("http://localhost:8081/sn/uasz/v1/product-api/deleteProductById/%d", productId);
            HttpDelete httpDelete = new HttpDelete(URL);
            System.out.println("Executing request " + httpDelete.getRequestLine());

            // Create a custom response handler
            ResponseHandler< String > responseHandler = response -> {
                int status = response.getStatusLine().getStatusCode();
                log.info("supprimer produit status----" + status);
                if (status >= 200 && status < 300) {
                    HttpEntity entity = response.getEntity();
                    return entity != null ? EntityUtils.toString(entity) : null;
                } else {
                    throw new ClientProtocolException("Unexpected response status: " + status);
                }
            };
            String responseBody = httpclient.execute(httpDelete, responseHandler);
            System.out.println("----------------------------------------");
            System.out.println(responseBody);
        }
    }
    public static void addImageToProduct(Carousel carousel) throws Exception {
        HttpPost requet = new HttpPost("http://localhost:8081/sn/uasz/v1/product-api/addImg");

        ObjectMapper mapper = new ObjectMapper();
        StringEntity json = new StringEntity(mapper.writeValueAsString(carousel), ContentType.APPLICATION_JSON);
        requet.setEntity(json);
        try(CloseableHttpResponse reponse = httpclient.execute(requet)){
            int status = reponse.getStatusLine().getStatusCode();
            log.info("status" + status);
            if (status != 201){
                throw new ImpossibleAjouterProduit("image ajouter avec succes" + status);

            }
        }catch (Exception e){
            log.warn("error server:",e );
        }

    }

}