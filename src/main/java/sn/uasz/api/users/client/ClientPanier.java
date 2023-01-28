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
import sn.uasz.api.users.model.*;

import java.io.IOException;
import java.util.List;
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
        ObjectMapper mapper = new ObjectMapper();

        StringEntity json = new StringEntity(mapper.writeValueAsString(panier), ContentType.APPLICATION_JSON);

        requet.setEntity(json);

        try(CloseableHttpResponse reponse = httpclient.execute(requet)){
            //HttpEntity entity = reponse.getEntity();
            int status = reponse.getStatusLine().getStatusCode();
            if (status == 200 ){
               System.out.println("produit ajouter avec succes dans le panier " + status);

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
       // panier.setIdUser(idUser);
        ObjectMapper mapper = new ObjectMapper();

        StringEntity json = new StringEntity(mapper.writeValueAsString(panier), ContentType.APPLICATION_JSON);

        requet.setEntity(json);

        try(CloseableHttpResponse reponse = httpclient.execute(requet)){
           // HttpEntity entity = reponse.getEntity();
            int status = reponse.getStatusLine().getStatusCode();
            if (status != 200 ){
                System.out.println("mauvais connexion " + status);

            }
        }catch (Exception e){
            log.warn("error server:",e );
        }
    }

    public static Panier getCartBySession(String sessiontoken) throws Exception {
        String URL = String.format("http://localhost:8083/sn/uasz/v1/orders-api/getCartBySession/%s", sessiontoken);

        HttpGet requet = new HttpGet(URL);
        CloseableHttpResponse response = httpclient.execute(requet);
        HttpEntity entity = response.getEntity();
        int status = response.getStatusLine().getStatusCode();

        if (status != 200 ) {
            System.out.println("mauvais connexion  " + status);
        }
        ObjectMapper mapper = new ObjectMapper();
        Panier panier;
        mapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
        panier = mapper.readValue(EntityUtils.toString(entity), new TypeReference<Panier>() {});

        return panier;
    }
    public static void supprimerLigne(int ligneId,String sessionToken) throws Exception {
            String URL = String.format("http://localhost:8083//sn/uasz/v1/orders-api/removeLigne/%d/%s", ligneId,sessionToken);
            HttpDelete httpDelete = new HttpDelete(URL);
            CloseableHttpResponse response = httpclient.execute(httpDelete);
            int status = response.getStatusLine().getStatusCode();
            if (status != 200 ) {
                System.out.println("mauvais connexion  " + status);
            }
    }
    public static void supprimerPanier(String sessionToken) throws Exception {
            String URL = String.format("http://localhost:8083//sn/uasz/v1/orders-api/supprimerPanier/%s",sessionToken);
            HttpDelete httpDelete = new HttpDelete(URL);
            CloseableHttpResponse response = httpclient.execute(httpDelete);
            int status = response.getStatusLine().getStatusCode();
            if (status != 200 ) {
                System.out.println("mauvais connexion  " + status);
            }


    }
    public static void modifierPanier(Panier panier) throws Exception {
        HttpPut httpget = new HttpPut("http://localhost:8083/sn/uasz/v1/orders-api/updatePanierById");
        ObjectMapper mapper = new ObjectMapper();
        StringEntity json = new StringEntity(mapper.writeValueAsString(panier), ContentType.APPLICATION_JSON);
        httpget.setEntity(json);
        try (CloseableHttpResponse reponse = httpclient.execute(httpget)) {
            int status = reponse.getStatusLine().getStatusCode();
            if (status != 200 ) {
                System.out.println("impossible de modifier le panier" + status);
            }
        } catch (Exception e) {
            log.warn("error server:", e);
        }
    }
    public static List<Panier> getPanierNonValide() throws Exception {
        HttpGet requet = new HttpGet("http://localhost:8083/sn/uasz/v1/orders-api/getPanierNonValide");
        CloseableHttpResponse response = httpclient.execute(requet);
        HttpEntity entity = response.getEntity();
        int status = response.getStatusLine().getStatusCode();
        if (status != 200 ) {
            System.out.println("mauvais connexion  " + status);
        }
        ObjectMapper mapper = new ObjectMapper();
        List<Panier> paniers;
        mapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
        paniers = mapper.readValue(EntityUtils.toString(entity), new TypeReference<List<Panier>>() {
        });

        return paniers;
    }

}
