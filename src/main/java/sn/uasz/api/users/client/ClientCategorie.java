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
import sn.uasz.api.users.exception.ImpossibleAjouterProduit;
import sn.uasz.api.users.model.Categorie;
import sn.uasz.api.users.model.Product;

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
            log.info("status" + status);
            if (status < 200 || status > 303 ){
                throw new ImpossibleAjouterProduit("categorie ajouter avec succes" + status);

            }
        }catch (Exception e){
            log.warn("error server:",e );
        }

    }
    public static List<Categorie> geCategorie() throws Exception {

        HttpGet httpget = new HttpGet("http://localhost:8081/sn/uasz/v1/product-api/getAllCategorie");
        //System.out.println("Executing request " + httpget.getRequestLine());

        CloseableHttpResponse response = httpclient.execute(httpget);
        HttpEntity entity = response.getEntity();
        //System.out.println("------------------------- "+EntityUtils.toString(entity));
        int status = response.getStatusLine().getStatusCode();

        if (status < 200 || status > 302) {
            System.out.println("mauvais connexion  " + status);
        }
        ObjectMapper mapper = new ObjectMapper();
        List<Categorie> categorieList;
        int counter = 0;
        mapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
        categorieList = mapper.readValue(EntityUtils.toString(entity), new TypeReference<List<Categorie>>() {
        });
        counter = categorieList.size();
        System.out.println(counter + "  categories trouver");

        return categorieList;
    }
    public static Categorie getCategorieById(int categorieId) throws Exception {
        String URL = String.format("http://localhost:8081/sn/uasz/v1/product-api/categorie/%d", categorieId);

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
        Categorie categorie;
        mapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
        categorie = mapper.readValue(EntityUtils.toString(entity), new TypeReference<Categorie>() {
        });
        return categorie;
    }
    public static void supprimerCategorie(long categorieId) throws Exception {
        try (CloseableHttpClient httpclient = HttpClients.createDefault()) {
            String URL = String.format("http://localhost:8081/sn/uasz/v1/product-api/deleteCategorieById/%d", categorieId);
            HttpDelete httpDelete = new HttpDelete(URL);
            System.out.println("Executing request " + httpDelete.getRequestLine());

            // Create a custom response handler
            ResponseHandler< String > responseHandler = response -> {
                int status = response.getStatusLine().getStatusCode();
                log.info("supprimer categorie status----" + status);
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
