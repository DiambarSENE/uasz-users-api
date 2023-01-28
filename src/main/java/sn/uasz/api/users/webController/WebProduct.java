package sn.uasz.api.users.webController;


import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import sn.uasz.api.users.client.ClientCategorie;
import sn.uasz.api.users.client.ClientPanier;
import sn.uasz.api.users.client.ClientProduct;
import sn.uasz.api.users.model.*;
import sn.uasz.api.users.service.DepartementService;
import sn.uasz.api.users.service.RoleService;
import sn.uasz.api.users.service.UfrService;
import sn.uasz.api.users.service.UserService;
import sn.uasz.spi.users.model.User;

import javax.servlet.http.HttpServletRequest;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.Principal;
import java.util.ArrayList;
import java.util.List;

import static org.springframework.http.MediaType.APPLICATION_FORM_URLENCODED_VALUE;
import static org.springframework.http.MediaType.MULTIPART_FORM_DATA_VALUE;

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
    @GetMapping("/listproduitByCategorie/{id}")
    public String listproduit(@PathVariable("id") int id,Model model,
          Pageable pageable,
          HttpServletRequest request, Principal principal) throws Exception {
        String sessionToken = (String) request.getSession(true).getAttribute("sessiontToken");

        if (principal != null) {
            String username = principal.getName();
            UserDto userEmail = userService.findByEmail(username);
            model.addAttribute("userLogin", userEmail.getPrenom());
            for (RoleDto role : userService.findByEmail(principal.getName()).getRoles()) {

                List<Product> pageProduit;
                int startOfPage = pageable.getPageNumber() * pageable.getPageSize();
                if (role.getNom().equals("chef de departement")) {
                    pageProduit = ClientProduct.getAllProductsByIdCategorie(id);

                    if (startOfPage > pageProduit.size()) {
                        Page<Product> pages = new PageImpl<>(new ArrayList<>(), pageable, 0);
                        model.addAttribute("produits", pages);
                        model.addAttribute("pages", new int[pages.getTotalPages()]);
                    }
                    int endOfPage = Math.min(startOfPage + pageable.getPageSize(), pageProduit.size());

                    Page<Product> pages = new PageImpl<>(pageProduit.subList(startOfPage, endOfPage), pageable, pageProduit.size());

                    model.addAttribute("produits", pages);
                    model.addAttribute("pages", new int[pages.getTotalPages()]);
                    model.addAttribute("currentPage", pageable.getPageNumber());
                    model.addAttribute("size", pageable.getPageSize());

                    model.addAttribute("id", id);
                    model.addAttribute("categorie",  ClientCategorie.geCategorie());
                }else {
                    pageProduit = ClientProduct.getAllProductsByIdCategorieAndArchive(id);

                    if (startOfPage > pageProduit.size()) {
                        Page<Product> pages = new PageImpl<>(new ArrayList<>(), pageable, 0);
                        model.addAttribute("produits", pages);
                        model.addAttribute("pages", new int[pages.getTotalPages()]);
                    }
                    int endOfPage = Math.min(startOfPage + pageable.getPageSize(), pageProduit.size());

                    Page<Product> pages = new PageImpl<>(pageProduit.subList(startOfPage, endOfPage), pageable, pageProduit.size());

                    model.addAttribute("produits", pages);
                    model.addAttribute("pages", new int[pages.getTotalPages()]);
                    model.addAttribute("currentPage", pageable.getPageNumber());
                    model.addAttribute("size", pageable.getPageSize());

                    model.addAttribute("id", id);
                    model.addAttribute("categorie",  ClientCategorie.geCategorieArchive());
                }
                if (sessionToken == null) {
                    model.addAttribute("panierSession", new Panier());
                } else {
                    model.addAttribute("panierSession", ClientPanier.getCartBySession(sessionToken));
                }
            }

        } else if (sessionToken == null) {

            List<Product> pageProduit =  ClientProduct.getAllProductsByIdCategorieAndArchive(id);

            int startOfPage = pageable.getPageNumber() * pageable.getPageSize();
            //log.info("----------pageable.getPageNumber()---------"+ pageable.getPageNumber());
            //log.info("----------pageable.getPageSize()-----------"+pageable.getPageSize());
            if (startOfPage > pageProduit.size()) {
                Page<Product> pages = new PageImpl<>(new ArrayList<>(), pageable, 0);
                model.addAttribute("produits", pages);
                model.addAttribute("pages", new int [pages.getTotalPages()]);
            }

            int endOfPage = Math.min(startOfPage + pageable.getPageSize(), pageProduit.size());
            //log.info("startOfPage---------------"+startOfPage);
            //log.info("endOfPage---------------"+endOfPage);
            Page<Product> pages = new PageImpl<>(pageProduit.subList(startOfPage,endOfPage), pageable, pageProduit.size());

            model.addAttribute("produits", pages);
            model.addAttribute("pages", new int [pages.getTotalPages()]);
            model.addAttribute("currentPage", pageable.getPageNumber());
            model.addAttribute("size", pageable.getPageSize());
            model.addAttribute("id", id);
            model.addAttribute("panierSession", new Panier());
            model.addAttribute("ufrs", ufrService.getAllUfr());
            model.addAttribute("departements", departementService.getAllDepartement());
            model.addAttribute("roles", roleService.getAllRole());
            model.addAttribute("user", new User());
            model.addAttribute("categorie",  ClientCategorie.geCategorieArchive());
        }else {
            model.addAttribute("panierSession", ClientPanier.getCartBySession(sessionToken));

            List<Product> pageProduit =  ClientProduct.getAllProductsByIdCategorieAndArchive(id);

            int startOfPage = pageable.getPageNumber() * pageable.getPageSize();
            //log.info("----------pageable.getPageNumber()---------"+ pageable.getPageNumber());
            //log.info("----------pageable.getPageSize()-----------"+pageable.getPageSize());
            if (startOfPage > pageProduit.size()) {
                Page<Product> pages = new PageImpl<>(new ArrayList<>(), pageable, 0);
                model.addAttribute("produits", pages);
                model.addAttribute("pages", new int [pages.getTotalPages()]);
            }

            int endOfPage = Math.min(startOfPage + pageable.getPageSize(), pageProduit.size());
            //log.info("startOfPage---------------"+startOfPage);
            //log.info("endOfPage---------------"+endOfPage);
            Page<Product> pages = new PageImpl<>(pageProduit.subList(startOfPage,endOfPage), pageable, pageProduit.size());
            model.addAttribute("panierSession",ClientPanier.getCartBySession(sessionToken));
            model.addAttribute("produits", pages);
            model.addAttribute("pages", new int [pages.getTotalPages()]);
            model.addAttribute("currentPage", pageable.getPageNumber());
            model.addAttribute("size", pageable.getPageSize());
            model.addAttribute("id", id);

            model.addAttribute("categorie",  ClientCategorie.geCategorieArchive());
            model.addAttribute("ufrs", ufrService.getAllUfr());
            model.addAttribute("departements", departementService.getAllDepartement());
            model.addAttribute("roles", roleService.getAllRole());
            model.addAttribute("user", new User());
        }
        model.addAttribute("Token", sessionToken);
        return "/listproduitByCategorie";

    }
    @GetMapping("/listproduit")
    public String listproduit(Model model,
                 Pageable pageable, HttpServletRequest request, Principal principal) throws Exception {
        String sessionToken = (String) request.getSession(true).getAttribute("sessiontToken");

        if (principal != null) {
            String username = principal.getName();
            UserDto userEmail = userService.findByEmail(username);
            model.addAttribute("userLogin", userEmail.getPrenom());

            for (RoleDto role : userService.findByEmail(principal.getName()).getRoles()) {
                if (role.getNom().equals("chef de departement")) {

                    List<Product> pageProduit = ClientProduct.getAllProducts();

                    int startOfPage = pageable.getPageNumber() * pageable.getPageSize();
                    //log.info("----------pageable.getPageNumber()---------"+ pageable.getPageNumber());
                    //log.info("----------pageable.getPageSize()-----------"+pageable.getPageSize());
                    if (startOfPage > pageProduit.size()) {
                        Page<Product> pages = new PageImpl<>(new ArrayList<>(), pageable, 0);
                        model.addAttribute("produits", pages);
                        model.addAttribute("pages", new int[pages.getTotalPages()]);
                    }

                    int endOfPage = Math.min(startOfPage + pageable.getPageSize(), pageProduit.size());
                    //log.info("startOfPage---------------"+startOfPage);
                    //log.info("endOfPage---------------"+endOfPage);
                    Page<Product> pages = new PageImpl<>(pageProduit.subList(startOfPage, endOfPage), pageable, pageProduit.size());

                    model.addAttribute("produits", pages);
                    model.addAttribute("pages", new int[pages.getTotalPages()]);
                    model.addAttribute("currentPage", pageable.getPageNumber());
                    model.addAttribute("size", pageable.getPageSize());

                    model.addAttribute("categories", ClientCategorie.geCategorie());
                    if (sessionToken == null) {
                        model.addAttribute("panierSession", new Panier());
                    } else {
                        model.addAttribute("panierSession", ClientPanier.getCartBySession(sessionToken));
                    }
                }else {
                    List<Product> pageProduit = ClientProduct.getAllProductsArchive();

                    int startOfPage = pageable.getPageNumber() * pageable.getPageSize();
                    //log.info("----------pageable.getPageNumber()---------"+ pageable.getPageNumber());
                    //log.info("----------pageable.getPageSize()-----------"+pageable.getPageSize());
                    if (startOfPage > pageProduit.size()) {
                        Page<Product> pages = new PageImpl<>(new ArrayList<>(), pageable, 0);
                        model.addAttribute("produits", pages);
                        model.addAttribute("pages", new int[pages.getTotalPages()]);
                    }

                    int endOfPage = Math.min(startOfPage + pageable.getPageSize(), pageProduit.size());
                    //log.info("startOfPage---------------"+startOfPage);
                    //log.info("endOfPage---------------"+endOfPage);
                    Page<Product> pages = new PageImpl<>(pageProduit.subList(startOfPage, endOfPage), pageable, pageProduit.size());

                    model.addAttribute("produits", pages);
                    model.addAttribute("pages", new int[pages.getTotalPages()]);
                    model.addAttribute("currentPage", pageable.getPageNumber());
                    model.addAttribute("size", pageable.getPageSize());

                    model.addAttribute("categories", ClientCategorie.geCategorieArchive());
                    if (sessionToken == null) {
                        model.addAttribute("panierSession", new Panier());
                    } else {
                        model.addAttribute("panierSession", ClientPanier.getCartBySession(sessionToken));
                    }
                }
            }

        } else if (sessionToken == null){
            List<Product> pageProduit = ClientProduct.getAllProductsArchive();

            int startOfPage = pageable.getPageNumber() * pageable.getPageSize();
            //log.info("----------pageable.getPageNumber()---------"+ pageable.getPageNumber());
            //log.info("----------pageable.getPageSize()-----------"+pageable.getPageSize());
            if (startOfPage > pageProduit.size()) {
                Page<Product> pages = new PageImpl<>(new ArrayList<>(), pageable, 0);
                model.addAttribute("produits", pages);
                model.addAttribute("pages", new int [pages.getTotalPages()]);
            }

            int endOfPage = Math.min(startOfPage + pageable.getPageSize(), pageProduit.size());
            //log.info("startOfPage---------------"+startOfPage);
            //log.info("endOfPage---------------"+endOfPage);
            Page<Product> pages = new PageImpl<>(pageProduit.subList(startOfPage,endOfPage), pageable, pageProduit.size());

            model.addAttribute("produits", pages);
            model.addAttribute("pages", new int [pages.getTotalPages()]);
            model.addAttribute("currentPage", pageable.getPageNumber());
            model.addAttribute("size", pageable.getPageSize());
            model.addAttribute("panierSession", new Panier());
            model.addAttribute("panierSession", new Panier());
            model.addAttribute("produit", pageProduit);
            model.addAttribute("categories",  ClientCategorie.geCategorieArchive());

            model.addAttribute("ufrs", ufrService.getAllUfr());
            model.addAttribute("departements", departementService.getAllDepartement());
            model.addAttribute("roles", roleService.getAllRole());
            model.addAttribute("user", new User());
        }else {
            List<Product> pageProduit = ClientProduct.getAllProductsArchive();

            int startOfPage = pageable.getPageNumber() * pageable.getPageSize();
            //log.info("----------pageable.getPageNumber()---------"+ pageable.getPageNumber());
            //log.info("----------pageable.getPageSize()-----------"+pageable.getPageSize());
            if (startOfPage > pageProduit.size()) {
                Page<Product> pages = new PageImpl<>(new ArrayList<>(), pageable, 0);
                model.addAttribute("produits", pages);
                model.addAttribute("pages", new int [pages.getTotalPages()]);
            }

            int endOfPage = Math.min(startOfPage + pageable.getPageSize(), pageProduit.size());
            //log.info("startOfPage---------------"+startOfPage);
            //log.info("endOfPage---------------"+endOfPage);
            Page<Product> pages = new PageImpl<>(pageProduit.subList(startOfPage,endOfPage), pageable, pageProduit.size());

            model.addAttribute("produits", pages);
            model.addAttribute("pages", new int [pages.getTotalPages()]);
            model.addAttribute("currentPage", pageable.getPageNumber());
            model.addAttribute("size", pageable.getPageSize());
            model.addAttribute("panierSession", ClientPanier.getCartBySession(sessionToken));


            model.addAttribute("ufrs", ufrService.getAllUfr());
            model.addAttribute("departements", departementService.getAllDepartement());
            model.addAttribute("roles", roleService.getAllRole());
            model.addAttribute("categories",  ClientCategorie.geCategorieArchive());
            model.addAttribute("user", new User());
        }

        return "/listproduit";

    }

    @GetMapping("/find-product/{id}")
    public String findProductById(@PathVariable(name = "id") int id,HttpServletRequest request,
              Pageable pageable, Model model, Principal principal) throws Exception {
        String sessionToken = (String) request.getSession(true).getAttribute("sessiontToken");

        if (principal != null) {
            String username = principal.getName();
            UserDto userEmail = userService.findByEmail(username);
            model.addAttribute("userLogin", userEmail.getPrenom());

            for (RoleDto role : userService.findByEmail(principal.getName()).getRoles()) {
                List<Product> pageProduit;
                int startOfPage = pageable.getPageNumber() * pageable.getPageSize();
                if (role.getNom().equals("chef de departement")) {

                    pageProduit = ClientProduct.getAllProducts();

                    //log.info("----------pageable.getPageNumber()---------"+ pageable.getPageNumber());
                    //log.info("----------pageable.getPageSize()-----------"+pageable.getPageSize());
                    if (startOfPage > pageProduit.size()) {
                        Page<Product> pages = new PageImpl<>(new ArrayList<>(), pageable, 0);
                        model.addAttribute("produit", pages);
                        model.addAttribute("pages", new int[pages.getTotalPages()]);
                    }

                    int endOfPage = Math.min(startOfPage + pageable.getPageSize(), pageProduit.size());
                    //log.info("startOfPage---------------"+startOfPage);
                    //log.info("endOfPage---------------"+endOfPage);
                    Page<Product> pages = new PageImpl<>(pageProduit.subList(startOfPage, endOfPage), pageable, pageProduit.size());

                    model.addAttribute("produit", pages);
                    model.addAttribute("pages", new int[pages.getTotalPages()]);
                    model.addAttribute("currentPage", pageable.getPageNumber());
                    model.addAttribute("size", pageable.getPageSize());
                    model.addAttribute("idProduit", id);


                    model.addAttribute("produitId", ClientProduct.getProductbyid(id));
                }else {

                    pageProduit = ClientProduct.getAllProductsArchive();

                    //log.info("----------pageable.getPageNumber()---------"+ pageable.getPageNumber());
                    //log.info("----------pageable.getPageSize()-----------"+pageable.getPageSize());
                    if (startOfPage > pageProduit.size()) {
                        Page<Product> pages = new PageImpl<>(new ArrayList<>(), pageable, 0);
                        model.addAttribute("produit", pages);
                        model.addAttribute("pages", new int[pages.getTotalPages()]);
                    }

                    int endOfPage = Math.min(startOfPage + pageable.getPageSize(), pageProduit.size());
                    //log.info("startOfPage---------------"+startOfPage);
                    //log.info("endOfPage---------------"+endOfPage);
                    Page<Product> pages = new PageImpl<>(pageProduit.subList(startOfPage, endOfPage), pageable, pageProduit.size());

                    model.addAttribute("produit", pages);
                    model.addAttribute("pages", new int[pages.getTotalPages()]);
                    model.addAttribute("currentPage", pageable.getPageNumber());
                    model.addAttribute("size", pageable.getPageSize());
                    model.addAttribute("idProduit", id);


                    model.addAttribute("produitId", ClientProduct.getProductbyidAndArchive(id));
                }
                if (sessionToken == null) {
                    model.addAttribute("panierSession", new Panier());
                } else {
                    model.addAttribute("panierSession", ClientPanier.getCartBySession(sessionToken));
                }
            }

        } else if (sessionToken == null){
            List<Product> pageProduit = ClientProduct.getAllProductsArchive();

            int startOfPage = pageable.getPageNumber() * pageable.getPageSize();
            //log.info("----------pageable.getPageNumber()---------"+ pageable.getPageNumber());
            //log.info("----------pageable.getPageSize()-----------"+pageable.getPageSize());
            if (startOfPage > pageProduit.size()) {
                Page<Product> pages = new PageImpl<>(new ArrayList<>(), pageable, 0);
                model.addAttribute("produit", pages);
                model.addAttribute("pages", new int [pages.getTotalPages()]);
            }

            int endOfPage = Math.min(startOfPage + pageable.getPageSize(), pageProduit.size());
            //log.info("startOfPage---------------"+startOfPage);
            //log.info("endOfPage---------------"+endOfPage);
            Page<Product> pages = new PageImpl<>(pageProduit.subList(startOfPage,endOfPage), pageable, pageProduit.size());

            model.addAttribute("produit", pages);
            model.addAttribute("pages", new int [pages.getTotalPages()]);
            model.addAttribute("currentPage", pageable.getPageNumber());
            model.addAttribute("size", pageable.getPageSize());
            model.addAttribute("idProduit", id);

            model.addAttribute("panierSession", new Panier());
           model.addAttribute("produits",pageProduit);
            model.addAttribute("produitId", ClientProduct.getProductbyidAndArchive(id));

            model.addAttribute("ufrs", ufrService.getAllUfr());
            model.addAttribute("departements", departementService.getAllDepartement());
            model.addAttribute("roles", roleService.getAllRole());
            model.addAttribute("user", new User());
        }else {
            List<Product> pageProduit = ClientProduct.getAllProductsArchive();

            int startOfPage = pageable.getPageNumber() * pageable.getPageSize();
            //log.info("----------pageable.getPageNumber()---------"+ pageable.getPageNumber());
            //log.info("----------pageable.getPageSize()-----------"+pageable.getPageSize());
            if (startOfPage > pageProduit.size()) {
                Page<Product> pages = new PageImpl<>(new ArrayList<>(), pageable, 0);
                model.addAttribute("produit", pages);
                model.addAttribute("pages", new int [pages.getTotalPages()]);
            }

            int endOfPage = Math.min(startOfPage + pageable.getPageSize(), pageProduit.size());
            //log.info("startOfPage---------------"+startOfPage);
            //log.info("endOfPage---------------"+endOfPage);
            Page<Product> pages = new PageImpl<>(pageProduit.subList(startOfPage,endOfPage), pageable, pageProduit.size());

            model.addAttribute("produit", pages);
            model.addAttribute("pages", new int [pages.getTotalPages()]);
            model.addAttribute("currentPage", pageable.getPageNumber());
            model.addAttribute("size", pageable.getPageSize());
            model.addAttribute("idProduit", id);

            model.addAttribute("panierSession", ClientPanier.getCartBySession(sessionToken));
            model.addAttribute("produitId", ClientProduct.getProductbyidAndArchive(id));

            model.addAttribute("ufrs", ufrService.getAllUfr());
            model.addAttribute("departements", departementService.getAllDepartement());
            model.addAttribute("roles", roleService.getAllRole());
            model.addAttribute("user", new User());
        }
        model.addAttribute("Token", sessionToken);

        return "/produit_details";
    }


    @PostMapping("/addProduct")
    public String addNewProduct(@ModelAttribute Product produit, @RequestParam("imgFile") MultipartFile imgFile,Model model) throws Exception {

        String imageUUID;
        if (!imgFile.isEmpty()){
            imageUUID = imgFile.getOriginalFilename();
            Path fileNameAndPath = Paths.get(uploadDir, imageUUID);
            Files.write(fileNameAndPath, imgFile.getBytes());
        }else {
            imageUUID = null;
        }

        produit.setImages(imageUUID);

        Categorie categorie = new Categorie();
        categorie.setNom(produit.getCategories());
        produit.setCategorie(categorie);
        ClientProduct.ajouterProduct(produit);

        return "redirect:/responsableMatiere/list-products";

    }
    @GetMapping("/deleteProd/{id}")
    public String supprimerProduit(@PathVariable(name = "id") int id, Model model) throws Exception {
        ClientProduct.supprimerProduit(id);
        return "redirect:/responsableMatiere/list-products";
    }

    @GetMapping("/responsableMatiere/update-product/{id}")
    @ResponseBody
    public Product editProdu(@PathVariable Integer id,Model model, Principal principal) throws Exception {
      return ClientProduct.getProductbyid(id);
    }

    @PostMapping("/editProduct")
    public String editProduct(@ModelAttribute Product produit,@RequestParam("imgFile") MultipartFile imgFile) throws Exception {
        String imageUUID;
        if (!imgFile.isEmpty()){
            imageUUID = imgFile.getOriginalFilename();
            Path fileNameAndPath = Paths.get(uploadDir, imageUUID);
            Files.write(fileNameAndPath, imgFile.getBytes());
        }else {
            imageUUID = null;
        }

        produit.setImages(imageUUID);
        ClientProduct.modifierProduit(produit);
        return "redirect:/responsableMatiere/list-products";
    }
    @GetMapping("/responsableMatiere/list-products")
    public String showList(Model model, Integer catego, Principal principal) throws Exception {
        if (principal == null){
            return "/connecter";
        }
        String username = principal.getName();
        UserDto userEmail = userService.findByEmail(username);
        model.addAttribute("nomResponsableMatiere", userEmail.getPrenom());

        model.addAttribute("produits", ClientProduct.getAllProducts());
        model.addAttribute("categories", ClientCategorie.geCategorie());
        if (catego != null){
            model.addAttribute("categories", ClientCategorie.geCategorie());
            model.addAttribute("produits", ClientProduct.getAllProductsByIdCategorie(catego));
            model.addAttribute("size", ClientProduct.getAllProductsByIdCategorie(catego).size());
        }
        model.addAttribute("size", ClientProduct.getAllProducts().size());

        return "/responsableMatiere/list-products";
    }
    @GetMapping("/responsableMatiere/add-new-image/{id}")
    @ResponseBody
    public Product addImage(@PathVariable int id, Model model, Principal principal) throws Exception {
        return ClientProduct.getProductbyid(id);
    }

    @PostMapping("/addImage")
    public String addImageToProduct(@RequestParam("product_id") Long product_id, @RequestParam("imgFile") MultipartFile imgFile) throws Exception {
        String imageUUID;
        if (!imgFile.isEmpty()){
            imageUUID = imgFile.getOriginalFilename();
            Path fileNameAndPath = Paths.get(uploadDir, imageUUID);
            Files.write(fileNameAndPath, imgFile.getBytes());
        }else {
            imageUUID = null;
        }
        Carousel carousel = new Carousel();
        carousel.setImage(imageUUID);
        carousel.setProduitId(product_id);
        ClientProduct.addImageToProduct(carousel);
        return "redirect:/responsableMatiere/list-products";
    }
    @PostMapping("/addCategory")
    public String addNewCategorie(@ModelAttribute Categorie categorie, @RequestParam("imgFile") MultipartFile imgFile) throws Exception {

        String imageUUID;
        if (!imgFile.isEmpty()){
            imageUUID = imgFile.getOriginalFilename();
            Path fileNameAndPath = Paths.get(uploadDirCategory, imageUUID);
            Files.write(fileNameAndPath, imgFile.getBytes());
        }else {
            imageUUID = null;
        }

        categorie.setImages(imageUUID);

        ClientCategorie.ajouterCategorie(categorie);
        return "redirect:/responsableMatiere/list-category";

    }
    @GetMapping("/deleteCat/{id}")
    public String supprimerPanierId(@PathVariable(name = "id") int id, Model model) throws Exception {
        ClientCategorie.supprimerCategorie(id);
        return "redirect:/responsableMatiere/list-category";
    }

    @PostMapping("/editCategory")
    public String category(@ModelAttribute Categorie categories, @RequestParam("imgFile") MultipartFile imgFile) throws Exception {
        String imageUUID;
        if (!imgFile.isEmpty()){
            imageUUID = imgFile.getOriginalFilename();
            Path fileNameAndPath = Paths.get(uploadDirCategory, imageUUID);
            Files.write(fileNameAndPath, imgFile.getBytes());
        }else {
            imageUUID = null;
        }

        categories.setImages(imageUUID);

        ClientCategorie.updateCategorie(categories);
        return "redirect:/responsableMatiere/list-category";
    }
    @GetMapping("/responsableMatiere/update-category/{id}")
    @ResponseBody
    public Categorie updateCat(@PathVariable int id,Model model, Principal principal) throws Exception {
          return ClientCategorie.getCategorieById(id);
    }
    @GetMapping("/responsableMatiere/list-category")
    public String showListproductsCategories(Model model, Principal principal) throws Exception {
        if (principal == null){
            return "/connecter";
        }
        String username = principal.getName();
        UserDto userEmail = userService.findByEmail(username);
        model.addAttribute("nomResponsableMatiere", userEmail.getPrenom());

        model.addAttribute("categories", ClientCategorie.geCategorie());
        model.addAttribute("size",ClientCategorie.geCategorie().size());
        return "/responsableMatiere/list-category";
    }





}