package sn.uasz.api.users.utils;

import java.util.HashMap;
import java.util.Map;

import com.opencsv.CSVWriter;
import sn.uasz.api.users.client.ClientCategorie;
import sn.uasz.api.users.client.ClientProduct;
import sn.uasz.api.users.model.*;

import java.io.PrintWriter;
import java.util.List;

public class CreateopenCSV{
    public static void writeDateToCsvUsingArray(PrintWriter writer, List<Commande> commandeList) {
        String[] csvHeader = {"N°", "DESIGNATION", "QUANTITE", "NATURE", "PRIX UNITAIRE", "PRIX TOTAL"};
        try (
                CSVWriter csvWriter = new CSVWriter(writer,
                        CSVWriter.DEFAULT_SEPARATOR,
                        CSVWriter.NO_QUOTE_CHARACTER,
                        CSVWriter.DEFAULT_ESCAPE_CHARACTER,
                        CSVWriter.DEFAULT_LINE_END
                );
        ){
            List<Categorie> categories = ClientCategorie.geCategorie();

            for (Categorie categorie : categories) {
                Map<Product, Integer> productQuantities = new HashMap<>();

                for (Commande commande : commandeList) {
                    for (Ligne ligne : commande.getPanier().getLignes()) {
                        Product product = ClientProduct.getProductbyid(ligne.getProd());

                        if (product.getCategorie().getId().equals(categorie.getId())) {
                            if (productQuantities.containsKey(product)) {
                                productQuantities.put(product, productQuantities.get(product) + ligne.getQuantite());
                            } else {
                                productQuantities.put(product, ligne.getQuantite());
                            }
                        }
                    }
                }

                if (!productQuantities.isEmpty()) { // Vérifie s'il y a des données à écrire
                    String[] data = { "", categorie.getNom().toUpperCase(), "", "", "", "", "",""};
                    csvWriter.writeNext(data);

                    csvWriter.writeNext(csvHeader);

                    double somme = 0.0;
                    int i = 1;
                    for (Map.Entry<Product, Integer> entry : productQuantities.entrySet()) {
                        Product product = entry.getKey();
                        Integer totalQuantity = entry.getValue();
                        String[] productData = {
                                String.valueOf(i++),
                                product.getNom(),
                                String.valueOf(totalQuantity),
                                product.getUniteStock(),
                                String.valueOf(product.getPrixUnitaire()),
                                String.valueOf(product.getPrixUnitaire() * totalQuantity)
                        };
                        csvWriter.writeNext(productData);
                        somme += product.getPrixUnitaire() * totalQuantity;
                    }

                    String[] totalProduitCategorie = {"", "TOTAL", "", "","", String.valueOf(somme)};
                    csvWriter.writeNext(totalProduitCategorie);
                }
            }
        } catch(Exception e){
            e.printStackTrace();
        }
    }
    }
