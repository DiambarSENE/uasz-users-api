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
import sn.uasz.api.users.exception.ImpossibleAjouterProduit;
import sn.uasz.api.users.model.AjouterPanier;
import sn.uasz.api.users.model.Ligne;
import sn.uasz.api.users.model.Panier;
import sn.uasz.api.users.model.Product;

import java.util.Set;


@Slf4j
public class ClientPanier {
    final static CloseableHttpClient httpclient = HttpClients.createDefault();

    public static void ajouterProduitDansLePanier(Integer quantity, String sessionToken, int produitId,double prixUnitaire) throws Exception {
        HttpPost requet = new HttpPost("http://localhost:8083/sn/uasz/v1/orders-api/addToCart");

        AjouterPanier panier = new AjouterPanier();
        panier.setQuantite(quantity);
        panier.setSessionToken(sessionToken);
        panier.setProduitId(produitId);
        panier.setPrix(prixUnitaire);
        log.info("panier " + panier);
        ObjectMapper mapper = new ObjectMapper();

        StringEntity json = new StringEntity(mapper.writeValueAsString(panier), ContentType.APPLICATION_JSON);

        requet.setEntity(json);
        log.info("requet " + requet);
        try(CloseableHttpResponse reponse = httpclient.execute(requet)){
            HttpEntity entity = reponse.getEntity();
            System.out.println("------------------------- "+EntityUtils.toString(entity));
            int status = reponse.getStatusLine().getStatusCode();
            log.info("status " + status);
            if (status == 200 ){
                throw new ImpossibleAjouterProduit("produit ajouter avec succes dans le panier " + status);

            }
        }catch (Exception e){
            log.warn("error server:",e );
        }
    }
    public static void addToExistingCartProductId(Integer quantity, String sessionToken, int produitId,double prixUnitaire) throws Exception {
        HttpPost requet = new HttpPost("http://localhost:8083/sn/uasz/v1/orders-api/addToExistingCart");

        AjouterPanier panier = new AjouterPanier();
        panier.setQuantite(quantity);
        panier.setSessionToken(sessionToken);
        panier.setProduitId(produitId);
        panier.setPrix(prixUnitaire);
        log.info("panier " + panier);
        ObjectMapper mapper = new ObjectMapper();

        StringEntity json = new StringEntity(mapper.writeValueAsString(panier), ContentType.APPLICATION_JSON);

        requet.setEntity(json);
        log.info("requet " + requet);
        try(CloseableHttpResponse reponse = httpclient.execute(requet)){
            HttpEntity entity = reponse.getEntity();
            System.out.println("------------------------- "+EntityUtils.toString(entity));
            int status = reponse.getStatusLine().getStatusCode();
            log.info("status " + status);
            if (status == 200 ){
                throw new ImpossibleAjouterProduit("produit ajouter avec succes dans le panier " + status);

            }
        }catch (Exception e){
            log.warn("error server:",e );
        }
    }

    public static Panier getCartBySession(String sessiontoken) throws Exception {
        String URL = String.format("http://localhost:8083/sn/uasz/v1/orders-api/getCartBySession/%s", sessiontoken);

        HttpGet requet = new HttpGet(URL);
        System.out.println("Executing request " + requet.getRequestLine());

        CloseableHttpResponse response = httpclient.execute(requet);
        HttpEntity entity = response.getEntity();
        //System.out.println(" getCartBySession------------------------- "+EntityUtils.toString(entity));
        int status = response.getStatusLine().getStatusCode();

        if (status < 200 || status > 302) {
            System.out.println("mauvais connexion  " + status);
        }
        ObjectMapper mapper = new ObjectMapper();
        Panier panier;
        mapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
        panier = mapper.readValue(EntityUtils.toString(entity), new TypeReference<Panier>() {});

        return panier;
    }
    public static void supprimerLigne(int ligneId,String sessionToken) throws Exception {
        try (CloseableHttpClient httpclient = HttpClients.createDefault()) {
            String URL = String.format("http://localhost:8083//sn/uasz/v1/orders-api/removeLigne/%d/%s", ligneId,sessionToken);
            HttpDelete httpDelete = new HttpDelete(URL);
            System.out.println("Executing request " + httpDelete.getRequestLine());

            // Create a custom response handler
            ResponseHandler< String > responseHandler = response -> {
                int status = response.getStatusLine().getStatusCode();
                log.info("supprimerPanier status----" + status);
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
    public static void supprimerPanier(String sessionToken) throws Exception {
       // String URL = String.format("http://localhost:8083//sn/uasz/v1/orders-api/supprimerPanier/%s",sessionToken);

        //HttpDelete httpget = new HttpDelete(URL);
        //System.out.println("Executing request " + httpget.getRequestLine());

        //CloseableHttpResponse response = httpclient.execute(httpget);
        //HttpEntity entity = response.getEntity();

        //System.out.println("------------------------- "+EntityUtils.toString(entity));
        //int status = response.getStatusLine().getStatusCode();
        //System.out.println("status " + status);
        //if (status < 200 || status > 302) {
           // System.out.println("mauvais connexion  " + status);
       // }
        try (CloseableHttpClient httpclient = HttpClients.createDefault()) {
            String URL = String.format("http://localhost:8083//sn/uasz/v1/orders-api/supprimerPanier/%s",sessionToken);
            HttpDelete httpDelete = new HttpDelete(URL);
            System.out.println("Executing request " + httpDelete.getRequestLine());

            // Create a custom response handler
            ResponseHandler< String > responseHandler = response -> {
            int status = response.getStatusLine().getStatusCode();
            log.info("supprimerPanier status----" + status);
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

}
