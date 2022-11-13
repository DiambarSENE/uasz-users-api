package sn.uasz.api.users.webController;


import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import sn.uasz.api.users.client.ClientCategorie;
import sn.uasz.api.users.client.ClientCommande;
import sn.uasz.api.users.client.ClientPanier;
import sn.uasz.api.users.client.ClientProduct;
import sn.uasz.api.users.model.*;
import sn.uasz.api.users.service.DepartementService;
import sn.uasz.api.users.service.RoleService;
import sn.uasz.api.users.service.UfrService;
import sn.uasz.api.users.service.UserService;
import sn.uasz.spi.users.model.Departement;
import sn.uasz.spi.users.model.Role;
import sn.uasz.spi.users.model.Ufr;
import sn.uasz.spi.users.model.User;

import javax.servlet.http.HttpServletRequest;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.Principal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Slf4j
@Controller
public class WebProduct {

    public static String uploadDir = System.getProperty("user.dir") + "/src/main/resources/static/assets/images/products";
    public static String uploadDirCategory = System.getProperty("user.dir") + "/src/main/resources/static/assets/images/categorie";

    @Autowired
    private UfrService ufrService;
    @Autowired
    private UserService userService;
    @Autowired
    private DepartementService departementService;
    @Autowired
    private RoleService roleService;

 //==========================     Produit   ====================================================================
    @GetMapping("/responsableMatiere/find-product/{id}")
    public String findProduitById(@PathVariable("id") int id, Model model) throws Exception {
        model.addAttribute("produitId", ClientProduct.getProductbyid(id));
        return "/responsableMatiere/product-detail";
    }
    @GetMapping({"/listproduit/{id}"})
    public String listproduit(@PathVariable("id") int id,Model model, HttpServletRequest request) throws Exception {
        String sessionToken = (String) request.getSession(true).getAttribute("sessiontToken");
        if (sessionToken == null) {
            model.addAttribute("panierSession", new Panier());
            List<Product> produits = ClientProduct.getAllProductsByIdCategorie(id);
            model.addAttribute("produit", produits);

            model.addAttribute("ufrs", ufrService.getAllUfr());
            model.addAttribute("departements", departementService.getAllDepartement());
            model.addAttribute("roles", roleService.getAllRole());
            model.addAttribute("user", new User());
        }else {
            model.addAttribute("panierSession", ClientPanier.getCartBySession(sessionToken));

            model.addAttribute("produit", ClientProduct.getAllProductsByIdCategorie(id));

            model.addAttribute("ufrs", ufrService.getAllUfr());
            model.addAttribute("departements", departementService.getAllDepartement());
            model.addAttribute("roles", roleService.getAllRole());
            model.addAttribute("user", new User());
        }
        return "/listproduit";

    }
    @GetMapping({"/listproduit"})
    public String listproduit(Model model, HttpServletRequest request) throws Exception {
        String sessionToken = (String) request.getSession(true).getAttribute("sessiontToken");
        if (sessionToken == null){
            model.addAttribute("panierSession", new Panier());

            model.addAttribute("produit", ClientProduct.getProducts());

            model.addAttribute("ufrs", ufrService.getAllUfr());
            model.addAttribute("departements", departementService.getAllDepartement());
            model.addAttribute("roles", roleService.getAllRole());
            model.addAttribute("user", new User());
        }else {
            model.addAttribute("panierSession", ClientPanier.getCartBySession(sessionToken));

            model.addAttribute("produit", ClientProduct.getProducts());

            model.addAttribute("ufrs", ufrService.getAllUfr());
            model.addAttribute("departements", departementService.getAllDepartement());
            model.addAttribute("roles", roleService.getAllRole());
            model.addAttribute("user", new User());
        }
        return "/listproduit";

    }

    @GetMapping("/find-product/{id}")
    public String findProductById(@PathVariable("id") int id,HttpServletRequest request, Model model) throws Exception {
        String sessionToken = (String) request.getSession(true).getAttribute("sessiontToken");
        if (sessionToken == null){
            model.addAttribute("panierSession", new Panier());
            model.addAttribute("produits", ClientProduct.getProducts());
            model.addAttribute("produitId", ClientProduct.getProductbyid(id));

            model.addAttribute("ufrs", ufrService.getAllUfr());
            model.addAttribute("departements", departementService.getAllDepartement());
            model.addAttribute("roles", roleService.getAllRole());
            model.addAttribute("user", new User());
        }else {
            model.addAttribute("panierSession", ClientPanier.getCartBySession(sessionToken));

            model.addAttribute("produits", ClientProduct.getProducts());
            model.addAttribute("produitId", ClientProduct.getProductbyid(id));

            model.addAttribute("ufrs", ufrService.getAllUfr());
            model.addAttribute("departements", departementService.getAllDepartement());
            model.addAttribute("roles", roleService.getAllRole());
            model.addAttribute("user", new User());
        }

        return "/produit_details";
    }
    @GetMapping("/findProduct/{nom}")
    public String findProductByNom(@PathVariable("nom") String nom,HttpServletRequest request, Model model) throws Exception {
        String sessionToken = (String) request.getSession(true).getAttribute("sessiontToken");
        if (sessionToken == null){
            model.addAttribute("panierSession", new Panier());
            model.addAttribute("produits", ClientProduct.getProducts());
            model.addAttribute("produitId", ClientProduct.getProductbyNom(nom));

            model.addAttribute("ufrs", ufrService.getAllUfr());
            model.addAttribute("departements", departementService.getAllDepartement());
            model.addAttribute("roles", roleService.getAllRole());
            model.addAttribute("user", new User());
        }else {
            model.addAttribute("panierSession", ClientPanier.getCartBySession(sessionToken));

            model.addAttribute("produits", ClientProduct.getProducts());
            model.addAttribute("produitId", ClientProduct.getProductbyNom(nom));

            model.addAttribute("ufrs", ufrService.getAllUfr());
            model.addAttribute("departements", departementService.getAllDepartement());
            model.addAttribute("roles", roleService.getAllRole());
            model.addAttribute("user", new User());
          }

        return "/produitNom_details";
    }

    @GetMapping("/responsableMatiere/add-new-product")
    public String addNewProduct(Model model) throws Exception {
        model.addAttribute("c", ClientCategorie.geCategorie());
        model.addAttribute("p", new Product());
        return "/responsableMatiere/add-new-product";
    }
    @PostMapping("/addProduct")
    public String addNewProduct(@ModelAttribute Product produit, @RequestParam("imgFile") MultipartFile imgFile,Model model) throws Exception {

        String imageUUID;
        if (!imgFile.isEmpty()){
            imageUUID = imgFile.getOriginalFilename();
            Path fileNameAndPath = Paths.get(uploadDir, imageUUID);
            Files.write(fileNameAndPath, imgFile.getBytes());
            log.info("fileNameAndPath-------------------------------------------"+fileNameAndPath);
        }else {
            imageUUID = null;
            log.info("imageUUID else -------------------------------------------"+imageUUID);
        }

        produit.setImages(imageUUID);
        log.info(" product.setImages(imageUUID);-------------------------------------------"+produit);
        Categorie categorie = new Categorie();
        categorie.setNom(produit.getCategories());
        produit.setCategorie(categorie);
        ClientProduct.ajouterProduct(produit);
        model.addAttribute("message", "produit ajouter avec succes");
        return "/responsableMatiere/add-new-product";

    }
    @GetMapping("/deleteProd/{id}")
    public String supprimerProduit(@PathVariable(name = "id") int id, Model model) throws Exception {
        ClientProduct.supprimerProduit(id);
        return "redirect:/responsableMatiere/list-products";
    }

    @GetMapping("/responsableMatiere/update-product/{id}")
    public String editProdu(@PathVariable Integer id,Model model) throws Exception {
        model.addAttribute("produit",ClientProduct.getProductbyid(id));
        model.addAttribute("produitNew", new Product());
        model.addAttribute("categories", ClientCategorie.geCategorie());
        return "/responsableMatiere/update-product";
    }

    @PostMapping("/editProduct")
    public String editProduct(@ModelAttribute Product produit,@RequestParam("imgFile") MultipartFile imgFile) throws Exception {
        String imageUUID;
        if (!imgFile.isEmpty()){
            imageUUID = imgFile.getOriginalFilename();
            Path fileNameAndPath = Paths.get(uploadDir, imageUUID);
            Files.write(fileNameAndPath, imgFile.getBytes());
            log.info("fileNameAndPath-------------------------------------------"+fileNameAndPath);
        }else {
            imageUUID = null;
            log.info("imageUUID else -------------------------------------------"+imageUUID);
        }

        produit.setImages(imageUUID);
        Categorie categorie = new Categorie();
        categorie.setNom(produit.getCategories());
        produit.setCategorie(categorie);
        ClientProduct.ajouterProduct(produit);
        return "redirect:/responsableMatiere/list-products";
    }
    @GetMapping("/responsableMatiere/list-products")
    public String showList(Model model) throws Exception {
        model.addAttribute("categories", ClientCategorie.geCategorie());
        model.addAttribute("produits", ClientProduct.getProducts());
        model.addAttribute("size", ClientProduct.getProducts().size());

        model.addAttribute("ufrs", ufrService.getAllUfr());
        model.addAttribute("departements", departementService.getAllDepartement());
        model.addAttribute("roles", roleService.getAllRole());
        model.addAttribute("user", new User());
        return "/responsableMatiere/list-products";
    }
    @GetMapping("/responsableMatiere/add-new-image")
    public String addImage(Model model) throws Exception {
        model.addAttribute("carousel", new Carousel());
        model.addAttribute("produits", ClientProduct.getProducts());
        return "/responsableMatiere/add-new-image";
    }
    @PostMapping("/addImage")
    public String addImageToProduct(@RequestParam("product_id") Long product_id, @RequestParam("imgFile") MultipartFile imgFile) throws Exception {
        String imageUUID;
        if (!imgFile.isEmpty()){
            imageUUID = imgFile.getOriginalFilename();
            Path fileNameAndPath = Paths.get(uploadDir, imageUUID);
            Files.write(fileNameAndPath, imgFile.getBytes());
            log.info("carousel-------------------------------------------"+fileNameAndPath);
        }else {
            imageUUID = null;
            log.info("carousel else -------------------------------------------"+imageUUID);
        }
        log.info("imageUUID -------------------------------------------"+imageUUID);
        log.info("product_id -------------------------------------------"+product_id);
        Carousel carousel = new Carousel();
        carousel.setImage(imageUUID);
        carousel.setProduitId(product_id);
        ClientProduct.addImageToProduct(carousel);
        return "redirect:/responsableMatiere/add-new-image";
    }
    @GetMapping("/responsableMatiere/add-new-category")
    public String addNewCategory(Model model) throws Exception {
        model.addAttribute("category", new Categorie());
        return "/responsableMatiere/add-new-category";
    }

    @PostMapping("/addCategory")
    public String addNewCategorie(@ModelAttribute Categorie categorie, @RequestParam("imgFile") MultipartFile imgFile) throws Exception {

        String imageUUID;
        if (!imgFile.isEmpty()){
            imageUUID = imgFile.getOriginalFilename();
            Path fileNameAndPath = Paths.get(uploadDirCategory, imageUUID);
            Files.write(fileNameAndPath, imgFile.getBytes());
            log.info("fileNameAndPath-------------------------------------------"+fileNameAndPath);
        }else {
            imageUUID = null;
            log.info("imageUUID else -------------------------------------------"+imageUUID);
        }

        categorie.setImages(imageUUID);

        ClientCategorie.ajouterCategorie(categorie);
        return "redirect:/responsableMatiere/add-new-category";

    }
    @GetMapping("/deleteCat/{id}")
    public String supprimerPanierId(@PathVariable(name = "id") int id, Model model) throws Exception {
        ClientCategorie.supprimerCategorie(id);
        return "redirect:/responsableMatiere/list-category";
    }

    @PostMapping("/editCategory")
    public String category(@ModelAttribute Categorie categories) throws Exception {
        ClientCategorie.ajouterCategorie(categories);
        return "redirect:/responsableMatiere/list-category";
    }
    @GetMapping("/responsableMatiere/update-category/{id}")
    public String updateCat(@PathVariable int id,Model model) throws Exception {
        model.addAttribute("categories", ClientCategorie.geCategorie());
        model.addAttribute("categorieId",ClientCategorie.getCategorieById(id));
        model.addAttribute("categorie" , new Categorie());
        return "/responsableMatiere/update-category";
    }
    @GetMapping("/responsableMatiere/list-category")
    public String showListproductsCategories(Model model) throws Exception {
        model.addAttribute("categories", ClientCategorie.geCategorie());
        model.addAttribute("size",ClientCategorie.geCategorie().size());
        return "/responsableMatiere/list-category";
    }





}