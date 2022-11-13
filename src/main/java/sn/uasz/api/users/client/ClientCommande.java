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
import sn.uasz.api.users.model.Commande;
import sn.uasz.api.users.model.Panier;
import sn.uasz.api.users.model.Product;
import sn.uasz.api.users.model.Status;

import java.util.List;

@Slf4j
public class ClientCommande {
    final static CloseableHttpClient httpclient = HttpClients.createDefault();

    public static void passerCommande(Commande commande) throws Exception {
        HttpPost requet = new HttpPost("http://localhost:8083//sn/uasz/v1/orders-api/passerCommande");
        log.info("commande------- " + commande.toString());
        ObjectMapper mapper = new ObjectMapper();
        StringEntity json = new StringEntity(mapper.writeValueAsString(commande), ContentType.APPLICATION_JSON);
        requet.setEntity(json);
        try (CloseableHttpResponse reponse = httpclient.execute(requet)) {
            int status = reponse.getStatusLine().getStatusCode();
            log.info("passerCommande status " + status);
            if (status < 200 || status > 303) {
                throw new ImpossibleAjouterProduit("produit ajouter avec succes" + status);

            }
        } catch (Exception e) {
            log.warn("error server:", e);
        }
    }

    public static Commande getCommandeById(Integer id) throws Exception {
        String URL = String.format("http://localhost:8083/sn/uasz/v1/orders-api/getOrderById/%d", id);

        HttpGet requet = new HttpGet(URL);
        //System.out.println("Executing request " + requet.getRequestLine());

        CloseableHttpResponse response = httpclient.execute(requet);
        HttpEntity entity = response.getEntity();
        //System.out.println(" getCartBySession------------------------- "+EntityUtils.toString(entity));
        int status = response.getStatusLine().getStatusCode();
        log.info("status----------" + status);
        if (status < 200 || status > 302) {
            System.out.println("mauvais connexion  " + status);
        }
        ObjectMapper mapper = new ObjectMapper();
        Commande commandeById;
        mapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
        commandeById = mapper.readValue(EntityUtils.toString(entity), new TypeReference<Commande>() {
        });
        log.info("commandeById-----------------commandeById--------------" + commandeById.toString());
        return commandeById;
    }

    public static List<Commande> getCommandeByUser(String userEmail) throws Exception {
        String URL = String.format("http://localhost:8083/sn/uasz/v1/orders-api/getOrder/%s", userEmail);

        HttpGet requet = new HttpGet(URL);
        //System.out.println("Executing request " + requet.getRequestLine());

        CloseableHttpResponse response = httpclient.execute(requet);
        HttpEntity entity = response.getEntity();
        //System.out.println(" getCartBySession------------------------- "+EntityUtils.toString(entity));
        int status = response.getStatusLine().getStatusCode();
        log.info("status----------" + status);
        if (status < 200 || status > 302) {
            System.out.println("mauvais connexion  " + status);
        }
        ObjectMapper mapper = new ObjectMapper();
        List<Commande> commandeByEmail;
        mapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
        commandeByEmail = mapper.readValue(EntityUtils.toString(entity), new TypeReference<List<Commande>>() {
        });
        log.info("commandeByEmail-----------------commandeByEmail--------------" + commandeByEmail.toString());
        return commandeByEmail;
    }

    public static List<Commande> getCommandes() throws Exception {
        String URL = String.format("http://localhost:8083/sn/uasz/v1/orders-api/getOrders");

        HttpGet requet = new HttpGet(URL);
        //System.out.println("Executing request " + requet.getRequestLine());

        CloseableHttpResponse response = httpclient.execute(requet);
        HttpEntity entity = response.getEntity();
        //System.out.println(" getCartBySession------------------------- "+EntityUtils.toString(entity));
        int status = response.getStatusLine().getStatusCode();
        log.info("status----------" + status);
        if (status < 200 || status > 302) {
            System.out.println("mauvais connexion  " + status);
        }
        ObjectMapper mapper = new ObjectMapper();
        List<Commande> commandes;
        mapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
        commandes = mapper.readValue(EntityUtils.toString(entity), new TypeReference<List<Commande>>() {
        });
        log.info("commande-----------------clientCommande--------------" + commandes.toString());
        return commandes;
    }

    public static void modifierCommande(Commande commande) throws Exception {
        String URL = String.format("http://localhost:8083/sn/uasz/v1/orders-api/updateOrderById");

        HttpPut httpget = new HttpPut(URL);
        //System.out.println("Executing request " + httpget.getRequestLine());
        ObjectMapper mapper = new ObjectMapper();
        StringEntity json = new StringEntity(mapper.writeValueAsString(commande), ContentType.APPLICATION_JSON);
        httpget.setEntity(json);
        try (CloseableHttpResponse reponse = httpclient.execute(httpget)) {
            int status = reponse.getStatusLine().getStatusCode();
            log.info("status" + status);
            if (status < 200 || status > 303) {
                throw new ImpossibleAjouterProduit("status commande modifier avec succes" + status);

            }
        } catch (Exception e) {
            log.warn("error server:", e);
        }
    }
    public static void supprimerCommande(Integer commandeId) throws Exception {
        try (CloseableHttpClient httpclient = HttpClients.createDefault()) {
            String URL = String.format("http://localhost:8083//sn/uasz/v1/orders-api/deleteCommandeById/%d", commandeId);
            HttpDelete httpDelete = new HttpDelete(URL);
            System.out.println("Executing request " + httpDelete.getRequestLine());

            // Create a custom response handler
            ResponseHandler<String> responseHandler = response -> {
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
            System.out.println(responseBody);
        }
    }

    public static List<Status> getAllStatus() throws Exception {
        String URL = String.format("http://localhost:8083/sn/uasz/v1/orders-api/getAllStatus");

        HttpGet requet = new HttpGet(URL);
        //System.out.println("Executing request " + requet.getRequestLine());

        CloseableHttpResponse response = httpclient.execute(requet);
        HttpEntity entity = response.getEntity();
        //System.out.println(" getCartBySession------------------------- "+EntityUtils.toString(entity));
        int status = response.getStatusLine().getStatusCode();
        log.info("status----------" + status);
        if (status < 200 || status > 302) {
            System.out.println("mauvais connexion  " + status);
        }
        ObjectMapper mapper = new ObjectMapper();
        List<Status> statusList;
        mapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
        statusList = mapper.readValue(EntityUtils.toString(entity), new TypeReference<List<Status>>() {
        });
        log.info("getAllStatus-----------------getAllStatus--------------" + statusList.toString());
        return statusList;
    }

    public static void ajouterStatus(Status status) throws Exception {
        HttpPost requet = new HttpPost("http://localhost:8083/sn/uasz/v1/orders-api/addStatus");

        ObjectMapper mapper = new ObjectMapper();
        StringEntity json = new StringEntity(mapper.writeValueAsString(status), ContentType.APPLICATION_JSON);
        requet.setEntity(json);
        try (CloseableHttpResponse reponse = httpclient.execute(requet)) {
            int stat = reponse.getStatusLine().getStatusCode();
            log.info("status" + status);
            if (stat < 200 || stat > 303) {
                throw new ImpossibleAjouterProduit("status ajouter avec succes" + status);

            }
        } catch (Exception e) {
            log.warn("error server:", e);
        }

    }

    public static void supprimerStatus(Integer id) throws Exception {
        try (CloseableHttpClient httpclient = HttpClients.createDefault()) {
            String URL = String.format("http://localhost:8083//sn/uasz/v1/orders-api/deleteStatus/%d", id);
            HttpDelete httpDelete = new HttpDelete(URL);
            System.out.println("Executing request " + httpDelete.getRequestLine());

            // Create a custom response handler
            ResponseHandler<String> responseHandler = response -> {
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
    public static Status getStatusById(Integer statusId) throws Exception {
        String URL = String.format("http://localhost:8083/sn/uasz/v1/orders-api/getStatusById/%d", statusId);

        HttpGet requet = new HttpGet(URL);
        //System.out.println("Executing request " + requet.getRequestLine());

        CloseableHttpResponse response = httpclient.execute(requet);
        HttpEntity entity = response.getEntity();
        //System.out.println(" getCartBySession------------------------- "+EntityUtils.toString(entity));
        int status = response.getStatusLine().getStatusCode();
        log.info("status----------" + status);
        if (status < 200 || status > 302) {
            System.out.println("mauvais connexion  " + status);
        }
        ObjectMapper mapper = new ObjectMapper();
        Status statusById;
        mapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
        statusById = mapper.readValue(EntityUtils.toString(entity), new TypeReference<Status>() {
        });
        log.info("statusById-----------------statusById--------------" + statusById.toString());
        return statusById;
    }
}