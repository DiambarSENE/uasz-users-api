package sn.uasz.api.users.client;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.apache.http.HttpEntity;
import org.apache.http.client.methods.*;
import org.apache.http.entity.ContentType;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import sn.uasz.api.users.exception.ImpossibleAjouterProduit;
import sn.uasz.api.users.model.Commande;
import sn.uasz.api.users.model.Ligne;
import sn.uasz.api.users.model.Product;
import sn.uasz.api.users.model.Status;

import java.util.List;

@Slf4j
public class ClientLigne {
    final static CloseableHttpClient httpclient = HttpClients.createDefault();

    public static void modifierLigne(Ligne ligne) throws Exception {
        String URL = String.format("http://localhost:8083/sn/uasz/v1/orders-api/updateLigne");

        HttpPut httpget = new HttpPut(URL);
        //System.out.println("Executing request " + httpget.getRequestLine());
        ObjectMapper mapper = new ObjectMapper();
        StringEntity json = new StringEntity(mapper.writeValueAsString(ligne), ContentType.APPLICATION_JSON);
        httpget.setEntity(json);
        try(CloseableHttpResponse reponse = httpclient.execute(httpget)){
            int status = reponse.getStatusLine().getStatusCode();
            log.info("status" + status);
            if (status < 200 || status > 303 ){
                throw new ImpossibleAjouterProduit("status ligne commande modifier avec succes" + status);

            }
        }catch (Exception e){
            log.warn("error server:",e );
        }
    }
    public static Ligne getLignebyid(Integer ligneId) throws Exception {
        String URL = String.format("http://localhost:8083/sn/uasz/v1/orders-api/getLigneId/%d", ligneId);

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
        Ligne ligne;
        mapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
        ligne = mapper.readValue(EntityUtils.toString(entity), new TypeReference<Ligne>() {
        });
        return ligne;
    }
    /*
    public static void deleteLignebyid(Integer ligneId) throws Exception {
        String URL = String.format("http://localhost:8083/sn/uasz/v1/orders-api/deleteLigneId/%d", ligneId);

        HttpDelete httpDelete = new HttpDelete(URL);
        //System.out.println("Executing request " + httpget.getRequestLine());

        CloseableHttpResponse response = httpclient.execute(httpDelete);
        HttpEntity entity = response.getEntity();
        //System.out.println("------------------------- "+EntityUtils.toString(entity));
        int status = response.getStatusLine().getStatusCode();

        if (status < 200 || status > 302) {
            System.out.println("mauvais connexion  " + status);
        }

    }

     */

}