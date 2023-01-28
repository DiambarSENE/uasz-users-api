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
        ObjectMapper mapper = new ObjectMapper();
        StringEntity json = new StringEntity(mapper.writeValueAsString(commande), ContentType.APPLICATION_JSON);
        requet.setEntity(json);
        try (CloseableHttpResponse reponse = httpclient.execute(requet)) {
            int status = reponse.getStatusLine().getStatusCode();
            if (status != 200) {
                System.out.println("produit ajouter avec succes" + status);

            }
        } catch (Exception e) {
            log.warn("error server:", e);
        }
    }

    public static Commande getCommandeById(Integer id) throws Exception {
        String URL = String.format("http://localhost:8083/sn/uasz/v1/orders-api/getOrderById/%d", id);
        HttpGet requet = new HttpGet(URL);
        CloseableHttpResponse response = httpclient.execute(requet);
        HttpEntity entity = response.getEntity();
        int status = response.getStatusLine().getStatusCode();
        if (status != 200 ) {
            System.out.println("mauvais connexion  " + status);
        }
        ObjectMapper mapper = new ObjectMapper();
        Commande commandeById;
        mapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
        commandeById = mapper.readValue(EntityUtils.toString(entity), new TypeReference<Commande>() {
        });

        return commandeById;
    }
    public static List<Commande> getCommandeByUser(String userEmail) throws Exception {
        String URL = String.format("http://localhost:8083/sn/uasz/v1/orders-api/getOrder/%s", userEmail);
        HttpGet requet = new HttpGet(URL);
        CloseableHttpResponse response = httpclient.execute(requet);
        HttpEntity entity = response.getEntity();
         int status = response.getStatusLine().getStatusCode();
        if (status != 200 ) {
            System.out.println("mauvais connexion  " + status);
        }
        ObjectMapper mapper = new ObjectMapper();
        List<Commande> commandeByEmail;
        mapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
        commandeByEmail = mapper.readValue(EntityUtils.toString(entity), new TypeReference<List<Commande>>() {
        });
        return commandeByEmail;
    }

    public static List<Commande> getCommandes() throws Exception {
        HttpGet requet = new HttpGet("http://localhost:8083/sn/uasz/v1/orders-api/getOrders");
        CloseableHttpResponse response = httpclient.execute(requet);
        HttpEntity entity = response.getEntity();
        int status = response.getStatusLine().getStatusCode();
        if (status != 200 ) {
            System.out.println("mauvais connexion  " + status);
        }
        ObjectMapper mapper = new ObjectMapper();
        List<Commande> commandes;
        mapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
        commandes = mapper.readValue(EntityUtils.toString(entity), new TypeReference<List<Commande>>() {
        });
        return commandes;
    }
    public static void modifierCommande(Commande commande) throws Exception {
        HttpPut httpget = new HttpPut("http://localhost:8083/sn/uasz/v1/orders-api/updateOrderById");
          ObjectMapper mapper = new ObjectMapper();
        StringEntity json = new StringEntity(mapper.writeValueAsString(commande), ContentType.APPLICATION_JSON);
        httpget.setEntity(json);
        try (CloseableHttpResponse reponse = httpclient.execute(httpget)) {
            int status = reponse.getStatusLine().getStatusCode();
            if (status != 200 ) {
                System.out.println("erreur impossible de modifier" + status);

            }
        } catch (Exception e) {
            log.warn("error server:", e);
        }
    }
    public static void supprimerCommande(Integer commandeId) throws Exception {
        String URL = String.format("http://localhost:8083//sn/uasz/v1/orders-api/deleteCommandeById/%d", commandeId);
        HttpDelete httpDelete = new HttpDelete(URL);
        CloseableHttpResponse response = httpclient.execute(httpDelete);
        int status = response.getStatusLine().getStatusCode();
        if (status != 200 ) {
            System.out.println("mauvais connexion  " + status);
        }
    }

    public static List<Status> getAllStatus() throws Exception {
        HttpGet requet = new HttpGet("http://localhost:8083/sn/uasz/v1/orders-api/getAllStatus");
        CloseableHttpResponse response = httpclient.execute(requet);
        HttpEntity entity = response.getEntity();
        int status = response.getStatusLine().getStatusCode();
        if (status != 200 ) {
            System.out.println("mauvais connexion  " + status);
        }
        ObjectMapper mapper = new ObjectMapper();
        List<Status> statusList;
        mapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
        statusList = mapper.readValue(EntityUtils.toString(entity), new TypeReference<List<Status>>() {
        });
        return statusList;
    }

    public static void ajouterStatus(Status status) throws Exception {
        HttpPost requet = new HttpPost("http://localhost:8083/sn/uasz/v1/orders-api/addStatus");
        ObjectMapper mapper = new ObjectMapper();
        StringEntity json = new StringEntity(mapper.writeValueAsString(status), ContentType.APPLICATION_JSON);
        requet.setEntity(json);
        try (CloseableHttpResponse reponse = httpclient.execute(requet)) {
            int stat = reponse.getStatusLine().getStatusCode();
            if (stat != 200) {
                System.out.println("Erreur impossible de d'ajouter le statu" + status);

            }
        } catch (Exception e) {
            log.warn("error server:", e);
        }

    }
    public static void modifierStatus(Status status) throws Exception {
        HttpPut requet = new HttpPut("http://localhost:8083/sn/uasz/v1/orders-api/updateStatusById");
        ObjectMapper mapper = new ObjectMapper();
        StringEntity json = new StringEntity(mapper.writeValueAsString(status), ContentType.APPLICATION_JSON);
        requet.setEntity(json);
        try (CloseableHttpResponse reponse = httpclient.execute(requet)) {
            int stat = reponse.getStatusLine().getStatusCode();
            if (stat != 200) {
                System.out.println("Erreur impossible de modifier le statu " + status);

            }
        } catch (Exception e) {
            log.warn("error server:", e);
        }

    }
    public static void supprimerStatus(Integer id) throws Exception {
            String URL = String.format("http://localhost:8083//sn/uasz/v1/orders-api/deleteStatus/%d", id);
            HttpDelete httpDelete = new HttpDelete(URL);
            CloseableHttpResponse response = httpclient.execute(httpDelete);
            int status = response.getStatusLine().getStatusCode();
            if (status != 200 ) {
                System.out.println("mauvais connexion  " + status);
            }


    }
    public static Status getStatusById(Integer statusId) throws Exception {
        String URL = String.format("http://localhost:8083/sn/uasz/v1/orders-api/getStatusById/%d", statusId);
        HttpGet requet = new HttpGet(URL);
        CloseableHttpResponse response = httpclient.execute(requet);
        HttpEntity entity = response.getEntity();
        int status = response.getStatusLine().getStatusCode();
        if (status != 200) {
            System.out.println("mauvais connexion  " + status);
        }
        ObjectMapper mapper = new ObjectMapper();
        Status statusById;
        mapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
        statusById = mapper.readValue(EntityUtils.toString(entity), new TypeReference<Status>() {
        });

        return statusById;
    }

    public static List<Commande> getCommandeByDepartement(String nomDepartement) throws Exception {
        String URL = String.format("http://localhost:8083/sn/uasz/v1/orders-api/getOrdersByDepartement/%s", nomDepartement);
        HttpGet requet = new HttpGet(URL);
        CloseableHttpResponse response = httpclient.execute(requet);
        HttpEntity entity = response.getEntity();
        int status = response.getStatusLine().getStatusCode();
        if (status != 200 ) {
            System.out.println("mauvais connexion  " + status);
        }
        ObjectMapper mapper = new ObjectMapper();
        List<Commande> commandeByDepartement;
        mapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
        commandeByDepartement = mapper.readValue(EntityUtils.toString(entity), new TypeReference<List<Commande>>() {
        });
        return commandeByDepartement;
    }
    public static List<Commande> getAllOrdersByUfr(Integer commandeUfr) throws Exception {

        String URL = String.format("http://localhost:8083/sn/uasz/v1/orders-api/getOrdersByUfr/%d", commandeUfr);

        HttpGet httpget = new HttpGet(URL);
        CloseableHttpResponse response = httpclient.execute(httpget);
        HttpEntity entity = response.getEntity();
        int status = response.getStatusLine().getStatusCode();

        if (status != 200 ) {
            System.out.println("mauvais connexion  " + status);
        }
        ObjectMapper mapper = new ObjectMapper();
        List<Commande> commandeListByUfrId;
        mapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
        commandeListByUfrId = mapper.readValue(EntityUtils.toString(entity), new TypeReference<List<Commande>>() {
        });
        return commandeListByUfrId;
    }
}