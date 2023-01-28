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
import sn.uasz.api.users.model.Categorie;


import java.util.List;

@Slf4j
public class ClientCategorie {
    final static CloseableHttpClient httpclient = HttpClients.createDefault();

    public static void ajouterCategorie(Categorie categorie) throws Exception {
        HttpPost requet = new HttpPost("http://localhost:8081/sn/uasz/v1/product-api/createCategorie");
        ObjectMapper mapper = new ObjectMapper();
        StringEntity json = new StringEntity(mapper.writeValueAsString(categorie), ContentType.APPLICATION_JSON);
        requet.setEntity(json);
        try(CloseableHttpResponse reponse = httpclient.execute(requet)){
            int status = reponse.getStatusLine().getStatusCode();
            if (status == 200 ){
                System.out.println("categorie ajoutee avec succes");
                //throw new ImpossibleAjouterProduit("categorie n'est pas ajouter" + status);
            }
        }catch (Exception e){
            log.warn("error server:",e );
        }
    }
    public static void updateCategorie(Categorie categorie) throws Exception {
        HttpPut requet = new HttpPut("http://localhost:8081/sn/uasz/v1/product-api/updateCategorie");
        ObjectMapper mapper = new ObjectMapper();
        StringEntity json = new StringEntity(mapper.writeValueAsString(categorie), ContentType.APPLICATION_JSON);
        requet.setEntity(json);
        try(CloseableHttpResponse reponse = httpclient.execute(requet)){
            int status = reponse.getStatusLine().getStatusCode();
            if (status != 200){
                System.out.println("impossible de modifier la categorie " + status);
            }
        }catch (Exception e){
            log.warn("error server:",e );
        }
    }
    public static List<Categorie> geCategorie() throws Exception {
        HttpGet httpget = new HttpGet("http://localhost:8081/sn/uasz/v1/product-api/getAllCategorie");
        CloseableHttpResponse response = httpclient.execute(httpget);
        HttpEntity entity = response.getEntity();
        int status = response.getStatusLine().getStatusCode();
        if (status != 200) {
            System.out.println("mauvais connexion  " + status);
        }
        ObjectMapper mapper = new ObjectMapper();
        List<Categorie> categorieList;
        mapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
        categorieList = mapper.readValue(EntityUtils.toString(entity), new TypeReference<List<Categorie>>() {
        });
        return categorieList;
    }
    public static List<Categorie> geCategorieArchive() throws Exception {

        HttpGet httpget = new HttpGet("http://localhost:8081/sn/uasz/v1/product-api/getAllCategorieArchive");
        CloseableHttpResponse response = httpclient.execute(httpget);
        HttpEntity entity = response.getEntity();
        int status = response.getStatusLine().getStatusCode();
        if (status != 200) {
            System.out.println("mauvais connexion  " + status);
        }
        ObjectMapper mapper = new ObjectMapper();
        List<Categorie> categorieList;
        mapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
        categorieList = mapper.readValue(EntityUtils.toString(entity), new TypeReference<List<Categorie>>() {
        });
        return categorieList;
    }
    public static Categorie getCategorieById(int categorieId) throws Exception {
        String URL = String.format("http://localhost:8081/sn/uasz/v1/product-api/categorie/%d", categorieId);
        HttpGet httpget = new HttpGet(URL);
        CloseableHttpResponse response = httpclient.execute(httpget);
        HttpEntity entity = response.getEntity();
         int status = response.getStatusLine().getStatusCode();
        if (status != 200) {
            System.out.println("mauvais connexion  " + status);
        }
        ObjectMapper mapper = new ObjectMapper();
        Categorie categorie;
        mapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
        categorie = mapper.readValue(EntityUtils.toString(entity), new TypeReference<Categorie>() {
        });
        return categorie;
    }
    public static void supprimerCategorie(long categorieId) throws Exception {
        String URL = String.format("http://localhost:8081/sn/uasz/v1/product-api/deleteCategorieById/%d", categorieId);
        HttpDelete httpDelete = new HttpDelete(URL);
        CloseableHttpResponse response = httpclient.execute(httpDelete);
        int status = response.getStatusLine().getStatusCode();
        if (status != 200 ) {
            System.out.println("mauvais connexion  " + status);
        }

    }
}
