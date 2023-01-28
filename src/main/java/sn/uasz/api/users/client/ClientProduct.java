package sn.uasz.api.users.client;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;

import org.apache.http.HttpEntity;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.ResponseHandler;
import org.apache.http.client.methods.*;
import org.apache.http.entity.ContentType;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.springframework.web.bind.annotation.GetMapping;
import sn.uasz.api.users.exception.ImpossibleAjouterProduit;
import sn.uasz.api.users.model.Carousel;
import sn.uasz.api.users.model.Categorie;
import sn.uasz.api.users.model.Panier;
import sn.uasz.api.users.model.Product;

import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;

@Slf4j
public class ClientProduct {

    final static CloseableHttpClient httpclient = HttpClients.createDefault();

    public static List<Product> getAllProducts() throws Exception {
        HttpGet httpget = new HttpGet("http://localhost:8081/sn/uasz/v1/product-api/getAllProduit");
        CloseableHttpResponse response = httpclient.execute(httpget);
        HttpEntity entity = response.getEntity();
        int status = response.getStatusLine().getStatusCode();
        if (status != 200) {
            System.out.println("mauvais connexion  " + status);
        }
        ObjectMapper mapper = new ObjectMapper();
        List<Product> productList ;

        mapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
        productList = mapper.readValue(EntityUtils.toString(entity), new TypeReference<List<Product>>() {
        });

        return productList;
    }
    public static List<Product> getAllProductsArchive() throws Exception {
        HttpGet httpget = new HttpGet("http://localhost:8081/sn/uasz/v1/product-api/getAllProduitArchive");
        CloseableHttpResponse response = httpclient.execute(httpget);
        HttpEntity entity = response.getEntity();
        int status = response.getStatusLine().getStatusCode();
        if (status != 200) {
            System.out.println("mauvais connexion  " + status);
        }
        ObjectMapper mapper = new ObjectMapper();
        List<Product> productList;

        mapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
        productList = mapper.readValue(EntityUtils.toString(entity), new TypeReference<List<Product>>() {
        });

        return productList;
    }
    public static List<Product> getAllProductsByIdCategorie(int categorieId) throws Exception {

        String URL = String.format("http://localhost:8081/sn/uasz/v1/product-api/getAllProduit/%d", categorieId);

        HttpGet httpget = new HttpGet(URL);
        CloseableHttpResponse response = httpclient.execute(httpget);
        HttpEntity entity = response.getEntity();
        int status = response.getStatusLine().getStatusCode();

        if (status != 200 ) {
            System.out.println("mauvais connexion  " + status);
        }
        ObjectMapper mapper = new ObjectMapper();
        List<Product> productListByCategorieId;
        mapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
        productListByCategorieId = mapper.readValue(EntityUtils.toString(entity), new TypeReference<List<Product>>() {
        });
        return productListByCategorieId;
    }
    public static List<Product> getAllProductsByIdCategorieAndArchive(int categorieIdAndArchive) throws Exception {

        String URL = String.format("http://localhost:8081/sn/uasz/v1/product-api/getAllProductsByIdCategorieAndArchive/%d", categorieIdAndArchive);

        HttpGet httpget = new HttpGet(URL);
        CloseableHttpResponse response = httpclient.execute(httpget);
        HttpEntity entity = response.getEntity();
        int status = response.getStatusLine().getStatusCode();

        if (status != 200 ) {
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
        CloseableHttpResponse response = httpclient.execute(httpget);
        HttpEntity entity = response.getEntity();
        int status = response.getStatusLine().getStatusCode();

        if (status != 200) {
            System.out.println("mauvais connexion  " + status);
        }
        ObjectMapper mapper = new ObjectMapper();
        Product productList;
        mapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
        productList = mapper.readValue(EntityUtils.toString(entity), new TypeReference<Product>() {
        });
        return productList;
    }
    public static Product getProductbyidAndArchive(int productIdAndArchive) throws Exception {
        String URL = String.format("http://localhost:8081/sn/uasz/v1/product-api/getProductByIdAndArchive/%d", productIdAndArchive);

        HttpGet httpget = new HttpGet(URL);
        CloseableHttpResponse response = httpclient.execute(httpget);
        HttpEntity entity = response.getEntity();
        int status = response.getStatusLine().getStatusCode();

        if (status != 200) {
            System.out.println("mauvais connexion  " + status);
        }
        ObjectMapper mapper = new ObjectMapper();
        Product productList;
        mapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
        productList = mapper.readValue(EntityUtils.toString(entity), new TypeReference<Product>() {
        });
        return productList;
    }
    public static List<Product> getProductbyNomLike(String motCle) throws Exception {
        String URL = String.format("http://localhost:8081/sn/uasz/v1/product-api/produitNom/%s", motCle);
        HttpGet httpget = new HttpGet(URL);
        CloseableHttpResponse response = httpclient.execute(httpget);
        HttpEntity entity = response.getEntity();
        int status = response.getStatusLine().getStatusCode();

        if (status != 200 ) {
            System.out.println("mauvais connexion  " + status);
        }
        ObjectMapper mapper = new ObjectMapper();
        List<Product> productList;
        mapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
        productList = mapper.readValue(EntityUtils.toString(entity), new TypeReference<List<Product>>() {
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
            if (status != 200 ){
                throw new ImpossibleAjouterProduit("impossible d'ajouter le produit" + status);

            }
        }catch (Exception e){
            log.warn("error server:",e );
        }

    }
    public static void supprimerProduit(Integer productId) throws Exception {
            String URL = String.format("http://localhost:8081/sn/uasz/v1/product-api/deleteProductById/%d", productId);
            HttpDelete httpDelete = new HttpDelete(URL);
            CloseableHttpResponse response = httpclient.execute(httpDelete);
            int status = response.getStatusLine().getStatusCode();
            if (status != 200 ) {
                System.out.println("mauvais connexion  " + status);
            }
    }
    public static void addImageToProduct(Carousel carousel) throws Exception {
        HttpPost requet = new HttpPost("http://localhost:8081/sn/uasz/v1/product-api/addImg");

        ObjectMapper mapper = new ObjectMapper();
        StringEntity json = new StringEntity(mapper.writeValueAsString(carousel), ContentType.APPLICATION_JSON);
        requet.setEntity(json);
        try(CloseableHttpResponse reponse = httpclient.execute(requet)){
            int status = reponse.getStatusLine().getStatusCode();
            if (status != 200){
                System.out.println("image n'est pas ajouter " + status);

            }
        }catch (Exception e){
            log.warn("error server:",e );
        }

    }
    public static void modifierProduit(Product produit) throws Exception {
        HttpPut httpput = new HttpPut("http://localhost:8081/sn/uasz/v1/product-api/updateProduit");
        ObjectMapper mapper = new ObjectMapper();
        StringEntity json = new StringEntity(mapper.writeValueAsString(produit), ContentType.APPLICATION_JSON);
        httpput.setEntity(json);
        try (CloseableHttpResponse reponse = httpclient.execute(httpput)) {
            int status = reponse.getStatusLine().getStatusCode();
            if (status != 200 ) {
                throw new ImpossibleAjouterProduit("impossible de modifier le produit   " + status);

            }
        } catch (Exception e) {
            log.warn("error server:", e);
        }
    }

}